package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CEp
public class CEp {

    private CNI G; // La/CNI;
    private lQ r; // La/lQ;
    private zr C; // La/zr;
    private boolean W; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public CEp() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37079c20  ((La/Yr;)V)
    // lift confidence: medium
    public void I(Yr arg0) {
            long v9;
            long v11;
            long v15;
            long v19;
            long v23;
            int v25;
            long v28;
            long v33;
            long v34;
            long v38;
            long v42;
            long v44;
            long v50;
            long v59;
            long v67;
            long v69;
            long v75;
            long v78;
            long v80;
            long v87;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v116;
            long v117;

        self.C = 0;
        v9 = CEp.a ^ 0x54CE8D97734C;
        if (((int)(NativeSupport.raw(91293, v116))) == 0) {
            v42 = Object.lookup();
            return;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v50 = MethodType.methodType();
            return;
            v42.findStatic();
            v59 = new Class[2];
            v59[0] = Integer.TYPE;
            v59[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v42;
            v69[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v69[2] = v67;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 91293, v75);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = v23.intValue();
        self.W = v25;
        if (((int)(NativeSupport.raw(91295, v116))) == 0) {
            v78 = Object.lookup();
            return;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v87 = MethodType.methodType();
            v117 = v78.findStatic();
            return;
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v78;
            v104[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v104[2] = v102;
            v116 = InternalUtil.invokeMethodHandle();
            v116 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v116);
            v116 = sub_46EF4360ED20(env, 91295, v110);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if (v38 != 0) {
            v38.O(self);
        }
    }

    // native EA: 0x46ef3707b140  ((La/Yw;)V)
    // lift confidence: high
    public void I(Yw arg0) {
        self.C = 0;
    }

    // native EA: 0x46ef3707b230  ((La/Ye;)V)
    // lift confidence: low
    public void D(Ye arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x239, ExceptionClear x21, ExceptionOccurred x31, GetBooleanField x1, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x14, NewGlobalRef x22, NewObjectArray x88, NewStringUTF x44, SetBooleanField x2, SetObjectArrayElement x254, SetObjectField x2, Throw x7, T
        return;
    }

    // native EA: 0x46ef37088270  ((La/CJA;)Z)
    // lift confidence: low
    public boolean R(CJA arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v29;
            long v37;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v62;
            long v65;
            long v67;
            long v72;
            long v73;
            long v77;
            long v78;
            long v81;
            long v83;
            long v90;
            long v95;
            long v104;
            long v106;
            long v112;
            int v117;
            long v118;
            long v120;
            long v125;
            int v129;
            long v139;
            long v143;
            long v148;
            long v149;
            long v153;
            long v154;
            long v160;
            long v161;
            long v165;
            long v167;
            long v168;
            byte v169;
            long v171;
            long v178;
            long v180;
            long v186;
            long v187;
            long v192;
            long v194;
            long v197;
            long v198;
            long v201;
            long v203;
            long v210;
            long v215;
            long v224;
            long v226;
            long v233;
            long v235;
            long v241;
            long v245;
            long v246;
            long v250;
            long v251;
            long v257;
            long v258;
            long v262;
            long v264;
            long v266;
            long v269;
            long v273;
            long v275;
            long v281;
            long v282;
            long v287;
            long v289;
            long v292;
            long v294;
            long v300;
            byte v301;
            long v302;
            long v306;
            long v308;
            long v309;
            long v315;
            long v317;
            long v322;
            long v326;
            long v328;
            long v331;
            long v333;
            long v339;
            long v341;
            long v347;
            long v348;
            long v352;
            long v356;
            long v357;
            long v359;
            long v363;
            long v365;
            long v372;
            long v377;
            long v386;
            long v388;
            long v394;
            long v398;
            long v403;
            long v405;
            long v412;
            long v417;
            long v426;
            long v428;
            long v434;
            long v439;
            long v441;
            long v448;
            long v453;
            long v462;
            long v464;
            long v473;
            long v475;
            long v476;
            long v482;
            long v484;
            long v488;
            long v492;
            long v494;
            long v497;
            long v499;
            long v505;
            long v507;
            long v513;
            long v514;
            long v518;
            long v521;
            long v524;
            long v526;
            long v527;
            long v532;
            long v534;
            long v535;
            long v538;
            long v542;
            long v544;
            long v550;
            long v551;
            long v556;
            long v558;
            long v561;
            long v563;
            long v569;
            long v573;
            long v575;
            long v582;
            long v587;
            long v596;
            long v598;
            long v605;
            long v610;
            long v611;
            long v615;
            long v616;
            long v620;
            long v622;
            long v629;
            long v634;
            long v643;
            long v645;
            long v651;
            long v653;
            long v658;
            long v659;
            long v663;
            long v664;
            long v666;
            long v672;
            long v673;
            long v677;
            long v683;
            long v686;
            long v688;
            long v693;
            long v694;
            long v699;
            long v700;
            long v701;
            long v702;
            long v704;
            long v705;
            long v709;

        v10 = CEp.a ^ 0x1E70664398DF;
        v701.m256i_i64[1] = 0x2227B0DC5AA6;
        v701.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(91306, v699))) == 0) {
            v26 = Object.lookup();
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v37 = MethodType.methodType();
            v705 = v26.findStatic();
            return false;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v26;
            v53[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v53[2] = v51;
            v699 = InternalUtil.invokeMethodHandle();
            v699 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v699);
            v699 = sub_46EF4360ED20(a1, 91306, v59);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v701.m256i_i64[0] = arg0;
        if (self != 0) {
            v700 = self.z(v701);
            v701.m256i_i64[0] = v22;
            if (v22 != 0) {
                return false;
            }
            if (((int)v700) == 0) {
                return false;
            }
            if (arg0 == 0) {
                // goto LABEL_151;
            }
            v700 = arg0._d();
            v701.m256i_i64[0] = CEp.a ^ 0x74377EDC729;
            v701.m256i_i64[1] = arg0;
            v701.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_155;
            }
            v701.m256i_i64[2] = new Object[v701.m256i_u32[4]];
            if (v701.m256i_i64[2] == 0) {
                // goto LABEL_155;
            }
            *(v701.m256i_u64[2]) = *(v701.m256i_u64[1]);
            v117 = *(v701.m256i_u64[2]);
            v701.m256i_i64[1] = v701.m256i_i64[3];
            v701.m256i_i64[2] = v701.m256i_i64[3];
            v702 = 1;
            v701.m256i_i64[3] = v702;
            if (v701.m256i_i64[1] != 0) {
                *((v117) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                *(v701.m256i_u64[1]) = *v701.m256i_i8;
                v701.m256i_i64[0] = v701.m256i_i64[2];
                *(v701.m256i_u64[2]) = *(v701.m256i_u64[1]);
                v701.m256i_i64[1] = v701.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_155;
                }
                if (Long.class == 0) {
                    // goto LABEL_155;
                }
                v125 = env;
                if (Long.valueOf == 0) {
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_156;
                }
                v701.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v701.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                v701.m256i_i32[6] = 0;
                v701.m256i_i64[2] = v701.m256i_i64[3];
                v701.m256i_i64[3] = v701.m256i_i64[2];
                v701.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                if (CEp.class == 0) {
                    // goto LABEL_155;
                }
                if (self.V == 0) {
                    // goto LABEL_155;
                }
                v700 = self.V(v701);
                if (((int)v700) != 0) {
                    return false;
                }
                v701.m256i_i64[0] = CEp.a ^ 0x3C57D69FC279;
                v701.m256i_i64[1] = arg0;
                v701.m256i_i32[4] = 2;
                v701.m256i_i64[2] = new Object[v701.m256i_u32[4]];
                if (v701.m256i_i64[2] == 0) {
                    return false;
                }
                *(v701.m256i_u64[2]) = *(v701.m256i_u64[1]);
                v129 = *(v701.m256i_u64[2]);
                v701.m256i_i64[1] = v701.m256i_i64[3];
                v701.m256i_i64[2] = v701.m256i_i64[3];
                v702 = 1;
                v701.m256i_i64[3] = v702;
                if (v701.m256i_i64[1] != 0) {
                    *((v129) + 1)[0] = /*value unresolved*/ null;
                    *(v701.m256i_u64[1]) = *v701.m256i_i8;
                    v701.m256i_i64[0] = v701.m256i_i64[2];
                    *(v701.m256i_u64[2]) = *(v701.m256i_u64[1]);
                    v701.m256i_i64[1] = v701.m256i_i64[3];
                    v701.m256i_i64[2] = Long.valueOf(v701.m256i_u64[2]);
                    v701.m256i_i32[6] = 0;
                    v701.m256i_i64[2] = v701.m256i_i64[3];
                    v701.m256i_i64[3] = v701.m256i_i64[2];
                    v701.m256i_i64[1][0] = /*value unresolved*/ null;
                    v700 = self.E(v701);
                    v705 = v700;
                    if (((int)v700) == 0) {
                        // goto LABEL_143;
                    }
                    v701.m256i_i64[0] = CEp.a ^ 0x6F19AC7B18A3;
                    v701.m256i_i32[2] = 1;
                    v701.m256i_i64[1] = new Object[v701.m256i_u32[2]];
                    if (v701.m256i_i64[1] != 0) {
                        *(v701.m256i_u64[1]) = *v701.m256i_i8;
                        v701.m256i_i64[0] = v701.m256i_i64[2];
                        *(v701.m256i_u64[2]) = *(v701.m256i_u64[1]);
                        v701.m256i_i64[1] = v701.m256i_i64[3];
                        v139 = env;
                        if (Long.valueOf == 0) {
                            v302 = NativeSupport.raw(a1);
                            // label LABEL_364:
                            v65 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_693;
                            }
                            if ((NativeSupport.raw(a1, v302, Pl.class)) == 0) {
                                // goto LABEL_694;
                            }
                            v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
                            v701.m256i_i64[1] = v10;
                            if (((int)(NativeSupport.raw(91325, v699))) != 0) {
                                // goto LABEL_612;
                            }
                            v363 = Object.lookup();
                            return false;
                            v365 = new Class[3];
                            v365[0] = MethodHandles.Lookup.class;
                            v365[1] = String.class;
                            v365[2] = MethodType.class;
                            v372 = MethodType.methodType();
                            return false;
                            v363.findStatic();
                            return false;
                            v377 = new Class[3];
                            v377[0] = Object.class;
                            v377[1] = Long.TYPE;
                            v377[2] = Long.TYPE;
                            v386 = MethodType.methodType();
                            v388 = new Object[3];
                            v388[0] = v363;
                            v388[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                            v388[2] = v386;
                            v699 = InternalUtil.invokeMethodHandle();
                            v699 = InternalUtil.spreadOf();
                            v394 = NewGlobalRef(v699);
                            // goto LABEL_611;
                        }
                        v701.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v701.m256i_u64[2]);
                        v701.m256i_i32[6] = 0;
                        v701.m256i_i64[2] = v701.m256i_i64[3];
                        v701.m256i_i64[3] = v701.m256i_i64[2];
                        v701.m256i_i64[1][0] = /*value unresolved*/ null;
                        if (v302 != 0) {
                            v700 = v302.f(v701);
                            if (((int)v700) != 0) {
                                return false;
                            }
                            // label LABEL_143:
                            v701.m256i_i64[0] = 0;
                            v700 = arg0.Jy();
                            if (NativeSupport.hasException()) {
                                v143 = NativeSupport.exceptionOccurred();
                                v120 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_266;
                                }
                                if ((NativeSupport.raw(a1, v143, Pl.class)) == 0) {
                                    if ((v143 instanceof Pl) == 0) {
                                        // goto LABEL_694;
                                    }
                                    // label LABEL_401:
                                    // label LABEL_406:
                                    v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
                                    v701.m256i_i64[1] = v10;
                                    if (((int)(NativeSupport.raw(91336, v699))) != 0) {
                                        // label LABEL_612:
                                        v605 = new Object[3];
                                        v605[0] = v143;
                                        v610 = Long.valueOf();
                                        v605[1] = v610;
                                        v611 = Long.valueOf();
                                        v605[2] = v611;
                                        v615 = InternalUtil.invokeSpread();
                                        if (v615 != 0) {
                                            // goto LABEL_63;
                                        }
                                        // goto LABEL_622;
                                    }
                                    v403 = Object.lookup();
                                    return false;
                                    v405 = new Class[3];
                                    v405[0] = MethodHandles.Lookup.class;
                                    v405[1] = String.class;
                                    v405[2] = MethodType.class;
                                    v412 = MethodType.methodType();
                                    return false;
                                    v403.findStatic();
                                    return false;
                                    v417 = new Class[3];
                                    v417[0] = Object.class;
                                    v417[1] = Long.TYPE;
                                    v417[2] = Long.TYPE;
                                    v426 = MethodType.methodType();
                                    v428 = new Object[3];
                                    v428[0] = v403;
                                    v428[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                    v428[2] = v426;
                                    v699 = InternalUtil.invokeMethodHandle();
                                    v699 = InternalUtil.spreadOf();
                                    v394 = NewGlobalRef(v699);
                                    // label LABEL_611:
                                    v699 = sub_46EF4360ED20(a1, 91336, v394);
                                    // goto LABEL_612;
                                }
                                // goto LABEL_252;
                            }
                            if (v615 != 0) {
                                if (arg0 == 0) {
                                    // goto LABEL_622;
                                }
                                v700 = arg0.Jy();
                            }
                            v701.m256i_i64[0] = v10;
                            if (((int)(NativeSupport.raw(91338, v699))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_439;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_439;
                                }
                                v306 = Object.lookup();
                                // goto LABEL_439;
                                v308 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_358;
                                }
                                v309 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v308 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_358;
                                }
                                NativeSupport.raw(a1, v309, 0, MethodHandles.Lookup.class);
                                v308 = env;
                                if (String.class == 0) {
                                    // goto LABEL_358;
                                }
                                NativeSupport.raw(a1, v309, 1, String.class);
                                v308 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_358;
                                }
                                NativeSupport.raw(a1, v309, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_439;
                                }
                                v315 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_439;
                                }
                                // goto LABEL_439;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_439;
                                }
                                v317 = env;
                                if (self.findStatic == 0) {
                                    v357 = NativeSupport.raw(a1);
                                    // goto LABEL_440;
                                }
                                v688 = NativeSupport.raw(a1, aBxes);
                                v709 = v306.findStatic();
                                // goto LABEL_439;
                                v308 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_358;
                                }
                                v322 = NativeSupport.raw(a1, 2, Class.class, 0, v688, v315, MethodHandles.Lookup.class, v699);
                                if (Long.class == 0) {
                                    // label LABEL_439:
                                    v357 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_440;
                                }
                                v326 = env;
                                if (Long.TYPE == 0) {
                                    // label LABEL_471:
                                    v357 = NativeSupport.raw(a1);
                                    // goto LABEL_440;
                                }
                                v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v322[0] = v328;
                                v322[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_439;
                                }
                                v331 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_439;
                                }
                                v308 = env;
                                if (Object.class == 0) {
                                    // label LABEL_358:
                                    v357 = NativeSupport.raw(a1);
                                    // label LABEL_440:
                                    v65 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_693;
                                    }
                                    if ((NativeSupport.raw(a1, v357, Pl.class)) == 0) {
                                        // goto LABEL_694;
                                    }
                                    v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
                                    v701.m256i_i64[1] = v10;
                                    if (((int)(NativeSupport.raw(91359, v699))) != 0) {
                                        // goto LABEL_612;
                                    }
                                    v439 = Object.lookup();
                                    return false;
                                    v441 = new Class[3];
                                    v441[0] = MethodHandles.Lookup.class;
                                    v441[1] = String.class;
                                    v441[2] = MethodType.class;
                                    v448 = MethodType.methodType();
                                    return false;
                                    v439.findStatic();
                                    return false;
                                    v453 = new Class[3];
                                    v453[0] = Object.class;
                                    v453[1] = Long.TYPE;
                                    v453[2] = Long.TYPE;
                                    v462 = MethodType.methodType();
                                    v464 = new Object[3];
                                    v464[0] = v439;
                                    v464[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                    v464[2] = v462;
                                    v699 = InternalUtil.invokeMethodHandle();
                                    v699 = InternalUtil.spreadOf();
                                    v394 = NewGlobalRef(v699);
                                    // goto LABEL_611;
                                }
                                v333 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
                                v333[0] = v306;
                                v333[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                v333[2] = v331;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_439;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_439;
                                }
                                v699 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_439;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_439;
                                }
                                v699 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_439;
                                }
                                v339 = NewGlobalRef(v699);
                                v699 = sub_46EF4360ED20(a1, 91338, v339);
                            }
                            v308 = env;
                            v341 = NativeSupport.raw(a1, 2, Object.class, 0);
                            if (Long.class == 0) {
                                // goto LABEL_439;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_439;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_439;
                            }
                            v347 = Long.valueOf();
                            v341[0] = v347;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_439;
                            }
                            v348 = Long.valueOf();
                            v341[1] = v348;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_439;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_439;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_439;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_439;
                            }
                            v352 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_439;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_439;
                            }
                            v701.m256i_i64[0] = v700;
                            v701.m256i_i64[1] = arg0;
                            if (CJA.class == 0) {
                                // goto LABEL_439;
                            }
                            if (self.HN == 0) {
                                // goto LABEL_439;
                            }
                            if (v701.m256i_i64[1] != 0) {
                                v701.m256i_i64[1] = v701.m256i_i64[1].HN();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_439;
                                }
                                if (wJ.class == 0) {
                                    // goto LABEL_439;
                                }
                                if (self.C == 0) {
                                    // goto LABEL_439;
                                }
                                if (v352 != 0) {
                                    v352.C(v701);
                                    if (((int)v705) != 0) {
                                        v701.m256i_i64[0] = v700;
                                        v701.m256i_i64[1] = v700;
                                        v700 = self.Z(v701);
                                        // label LABEL_480:
                                        v704 = v700;
                                        v701.m256i_i64[0] = v10;
                                        if (((int)(NativeSupport.raw(91368, v699))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_544;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_544;
                                            }
                                            v473 = Object.lookup();
                                            // goto LABEL_544;
                                            v475 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_535;
                                            }
                                            v476 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v475 = env;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_535;
                                            }
                                            NativeSupport.raw(a1, v476, 0, MethodHandles.Lookup.class);
                                            v475 = env;
                                            if (String.class == 0) {
                                                // goto LABEL_535;
                                            }
                                            NativeSupport.raw(a1, v476, 1, String.class);
                                            v475 = env;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_535;
                                            }
                                            NativeSupport.raw(a1, v476, 2, MethodType.class);
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_544;
                                            }
                                            v482 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_544;
                                            }
                                            // goto LABEL_544;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_544;
                                            }
                                            v484 = env;
                                            if (self.findStatic == 0) {
                                                v524 = NativeSupport.raw(a1);
                                                // goto LABEL_545;
                                            }
                                            v693 = NativeSupport.raw(a1, aBxes);
                                            v705 = v473.findStatic();
                                            // goto LABEL_544;
                                            v475 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_535;
                                            }
                                            v488 = NativeSupport.raw(a1, 2, Class.class, 0, v693, v482, MethodHandles.Lookup.class);
                                            if (Long.class == 0) {
                                                // label LABEL_544:
                                                v524 = NativeSupport.exceptionOccurred();
                                                // goto LABEL_545;
                                            }
                                            v492 = env;
                                            if (Long.TYPE == 0) {
                                                // label LABEL_578:
                                                v524 = NativeSupport.raw(a1);
                                                // label LABEL_545:
                                                v65 = env;
                                                if (Pl.class == 0) {
                                                    // goto LABEL_693;
                                                }
                                                if ((NativeSupport.raw(a1, v524, Pl.class)) == 0) {
                                                    // goto LABEL_694;
                                                }
                                                v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
                                                v701.m256i_i64[1] = v10;
                                                if (((int)(NativeSupport.raw(91373, v699))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_688;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_688;
                                                    }
                                                    v532 = Object.lookup();
                                                    // goto LABEL_688;
                                                    v534 = env;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_685;
                                                    }
                                                    v535 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                    v534 = env;
                                                    // label LABEL_685:
                                                    v616 = NativeSupport.raw(a1);
                                                    // goto LABEL_690;
                                                    NativeSupport.raw(a1, v535, 2, v538);
                                                    if (methodType == 0) {
                                                        // goto LABEL_688;
                                                    }
                                                    v542 = Object.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_688;
                                                    }
                                                    // goto LABEL_688;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_688;
                                                    }
                                                    v544 = env;
                                                    if (self.findStatic == 0) {
                                                        v616 = NativeSupport.raw(a1);
                                                        // label LABEL_690:
                                                        v65 = env;
                                                        if (Pl.class == 0) {
                                                            // goto LABEL_693;
                                                        }
                                                        if ((NativeSupport.raw(a1, v616, Pl.class)) == 0) {
                                                            // goto LABEL_694;
                                                        }
                                                        // label LABEL_628:
                                                        v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
                                                        v701.m256i_i64[1] = v10;
                                                        if (((int)(NativeSupport.raw(91377, v699))) == 0) {
                                                            v620 = Object.lookup();
                                                            return false;
                                                            v622 = new Class[3];
                                                            v622[0] = MethodHandles.Lookup.class;
                                                            v622[1] = String.class;
                                                            v622[2] = MethodType.class;
                                                            v629 = MethodType.methodType();
                                                            return false;
                                                            v620.findStatic();
                                                            return false;
                                                            v634 = new Class[3];
                                                            v634[0] = Object.class;
                                                            v634[1] = Long.TYPE;
                                                            v634[2] = Long.TYPE;
                                                            v643 = MethodType.methodType();
                                                            v645 = new Object[3];
                                                            v645[0] = v620;
                                                            v645[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                            v645[2] = v643;
                                                            v699 = InternalUtil.invokeMethodHandle();
                                                            v699 = InternalUtil.spreadOf();
                                                            v651 = NewGlobalRef(v699);
                                                            v699 = sub_46EF4360ED20(a1, 91377, v651);
                                                        }
                                                        v653 = new Object[3];
                                                        v653[0] = v616;
                                                        v658 = Long.valueOf();
                                                        v653[1] = v658;
                                                        v659 = Long.valueOf();
                                                        v653[2] = v659;
                                                        v663 = InternalUtil.invokeSpread();
                                                        if (v663 != 0) {
                                                            // goto LABEL_63;
                                                        }
                                                        // label LABEL_152:
                                                        return false;
                                                    }
                                                    v694 = NativeSupport.raw(a1, aBxes);
                                                    v532.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_688;
                                                    }
                                                    if (Pl.class == 0) {
                                                        // goto LABEL_576;
                                                    }
                                                    v550 = env;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_577;
                                                    }
                                                    v551 = NativeSupport.raw(a1, 3, Class.class, 0, v694, v542, InternalUtil.class);
                                                    v550 = env;
                                                    if (Object.class == 0) {
                                                        // goto LABEL_577;
                                                    }
                                                    NativeSupport.raw(a1, v551, 0, Object.class);
                                                    if (Long.class == 0) {
                                                        // goto LABEL_575;
                                                    }
                                                    v556 = env;
                                                    if (Long.TYPE == 0) {
                                                        v569 = NativeSupport.raw(a1);
                                                        // goto LABEL_626;
                                                    }
                                                    v558 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                    v551[1] = v558;
                                                    v551[2] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_575;
                                                    }
                                                    v561 = Object.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_575;
                                                    }
                                                    v550 = env;
                                                    if (Object.class == 0) {
                                                        // label LABEL_577:
                                                        v569 = NativeSupport.raw(a1);
                                                        // goto LABEL_626;
                                                    }
                                                    v563 = NativeSupport.raw(a1, 3, Object.class, 0, v551);
                                                    v563[0] = v532;
                                                    v563[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                                    v563[2] = v561;
                                                    // label LABEL_575:
                                                    v569 = NativeSupport.exceptionOccurred();
                                                    // label LABEL_626:
                                                    if ((v569 instanceof Pl) == 0) {
                                                        // goto LABEL_669;
                                                    }
                                                    // goto LABEL_628;
                                                    v664 = NewGlobalRef(v699);
                                                    v699 = sub_46EF4360ED20(a1, 91373, v664);
                                                }
                                                v534 = env;
                                                v666 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                v666[0] = v569;
                                                if (Long.class == 0) {
                                                    // goto LABEL_688;
                                                }
                                                if (Long.class == 0) {
                                                    // goto LABEL_688;
                                                }
                                                if (Long.valueOf == 0) {
                                                    // goto LABEL_688;
                                                }
                                                v672 = Long.valueOf();
                                                v666[1] = v672;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_688;
                                                }
                                                v673 = Long.valueOf();
                                                v666[2] = v673;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_688;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_688;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_688;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    // goto LABEL_688;
                                                }
                                                v677 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_688;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_688;
                                                }
                                                if (v677 == 0) {
                                                    // goto LABEL_686;
                                                }
                                                Throw();
                                                // goto LABEL_688;
                                                // goto LABEL_685;
                                            }
                                            v494 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v488[0] = v494;
                                            v488[1] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_544;
                                            }
                                            v497 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_544;
                                            }
                                            v475 = env;
                                            if (Object.class == 0) {
                                                // label LABEL_535:
                                                v524 = NativeSupport.raw(a1);
                                                // goto LABEL_545;
                                            }
                                            v499 = NativeSupport.raw(a1, 3, Object.class, 0, v488);
                                            v499[0] = v473;
                                            v499[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                            v499[2] = v497;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_544;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_544;
                                            }
                                            v699 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_544;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_544;
                                            }
                                            v699 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_544;
                                            }
                                            v505 = NewGlobalRef(v699);
                                            v699 = sub_46EF4360ED20(a1, 91368, v505);
                                        }
                                        v475 = env;
                                        v507 = NativeSupport.raw(a1, 2, Object.class, 0);
                                        if (Long.class == 0) {
                                            // goto LABEL_544;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_544;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_544;
                                        }
                                        v513 = Long.valueOf();
                                        v507[0] = v513;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_544;
                                        }
                                        v514 = Long.valueOf();
                                        v507[1] = v514;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_544;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_544;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_544;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_544;
                                        }
                                        v518 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_544;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_544;
                                        }
                                        v701.m256i_i64[0] = v700;
                                        if (wJ.class == 0) {
                                            // goto LABEL_544;
                                        }
                                        if (self.B == 0) {
                                            // goto LABEL_544;
                                        }
                                        if (v518 != 0) {
                                            v518.B(v701);
                                            v701.m256i_i64[0] = 0;
                                            if (((int)v704) == 0) {
                                                return false;
                                            }
                                            if (self == 0) {
                                                v521 = env;
                                                if (NullPointerException.class == 0) {
                                                    // goto LABEL_689;
                                                }
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                if (NativeSupport.hasException()) {
                                                    // label LABEL_688:
                                                    v616 = NativeSupport.exceptionOccurred();
                                                    // goto LABEL_690;
                                                }
                                            }
                                            if (CEp.class == 0) {
                                                // goto LABEL_688;
                                            }
                                            if (self.r == 0) {
                                                // goto LABEL_688;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_688;
                                            }
                                            if (lQ.class == 0) {
                                                // goto LABEL_688;
                                            }
                                            if (self.Z == 0) {
                                                // goto LABEL_688;
                                            }
                                            if (self.r != 0) {
                                                self.r.Z();
                                                return false;
                                                // goto LABEL_688;
                                            }
                                            // label LABEL_686:
                                            v521 = env;
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // goto LABEL_688;
                                            // label LABEL_689:
                                            v616 = NativeSupport.raw(a1);
                                            // goto LABEL_690;
                                            // goto LABEL_544;
                                        }
                                        v492 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_544;
                                        // goto LABEL_578;
                                        // goto LABEL_535;
                                        // label LABEL_622:
                                        // goto LABEL_152;
                                    }
                                    v701.m256i_i64[0] = arg0;
                                    if (CJA.class == 0) {
                                        // goto LABEL_540;
                                    }
                                    if (self.Jy == 0) {
                                        // goto LABEL_540;
                                    }
                                    if (v701.m256i_i64[0] != 0) {
                                        v701.m256i_i64[0] = v701.m256i_i64[0].Jy();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_540;
                                        }
                                        v701.m256i_i64[1] = v704;
                                        if (CEp.class == 0) {
                                            // goto LABEL_540;
                                        }
                                        if (self.y == 0) {
                                            // goto LABEL_540;
                                        }
                                        if (self.r != 0) {
                                            v700 = self.r.y(v701);
                                            // goto LABEL_480;
                                            // goto LABEL_540;
                                        }
                                    }
                                    v526 = env;
                                    if (NullPointerException.class == 0) {
                                        v527 = NativeSupport.raw(a1);
                                        // goto LABEL_580;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_540:
                                    v527 = NativeSupport.exceptionOccurred();
                                    // label LABEL_580:
                                    v65 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_693;
                                    }
                                    if ((NativeSupport.raw(a1, v527, Pl.class)) == 0) {
                                        // goto LABEL_694;
                                    }
                                    v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
                                    v701.m256i_i64[1] = v10;
                                    if (((int)(NativeSupport.raw(91363, v699))) != 0) {
                                        // goto LABEL_612;
                                    }
                                    v573 = Object.lookup();
                                    return false;
                                    v575 = new Class[3];
                                    v575[0] = MethodHandles.Lookup.class;
                                    v575[1] = String.class;
                                    v575[2] = MethodType.class;
                                    v582 = MethodType.methodType();
                                    return false;
                                    v573.findStatic();
                                    return false;
                                    v587 = new Class[3];
                                    v587[0] = Object.class;
                                    v587[1] = Long.TYPE;
                                    v587[2] = Long.TYPE;
                                    v596 = MethodType.methodType();
                                    v598 = new Object[3];
                                    v598[0] = v573;
                                    v598[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                    v598[2] = v596;
                                    v699 = InternalUtil.invokeMethodHandle();
                                    v699 = InternalUtil.spreadOf();
                                    v394 = NewGlobalRef(v699);
                                    // goto LABEL_611;
                                    // goto LABEL_439;
                                }
                            }
                            v326 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_439;
                            // goto LABEL_471;
                            // goto LABEL_358;
                            v245 = env;
                            if (NullPointerException.class == 0) {
                                v246 = NativeSupport.raw(a1);
                                // label LABEL_250:
                                v120 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_266;
                                }
                                if ((NativeSupport.raw(a1, v246, Pl.class)) == 0) {
                                    v301 = v246 instanceof Pl;
                                    // label LABEL_400:
                                    if (v301 == 0) {
                                        // goto LABEL_694;
                                    }
                                    // goto LABEL_401;
                                }
                                // label LABEL_252:
                                v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
                                v701.m256i_i64[1] = v10;
                                if (((int)(NativeSupport.raw(91332, v699))) != 0) {
                                    // goto LABEL_253;
                                }
                                // label LABEL_397:
                                v356 = NativeSupport.exceptionOccurred();
                                // goto LABEL_398;
                                v250 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_357;
                                }
                                v266 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v250 = env;
                                // label LABEL_357:
                                v356 = NativeSupport.raw(a1);
                                // label LABEL_398:
                                v65 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_693;
                                }
                                v301 = NativeSupport.raw(a1, v356, Pl.class);
                                // goto LABEL_400;
                                NativeSupport.raw(a1, v266, 2, v269);
                                if (methodType == 0) {
                                    // goto LABEL_397;
                                }
                                v273 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_397;
                                }
                                // goto LABEL_397;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_397;
                                }
                                v275 = env;
                                if (self.findStatic == 0) {
                                    v356 = NativeSupport.raw(a1);
                                    // goto LABEL_398;
                                }
                                v686 = NativeSupport.raw(a1, aBxes);
                                v264.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_397;
                                }
                                v281 = env;
                                v282 = NativeSupport.raw(a1, 3, Class.class, 0, v686, v273, MethodHandles.Lookup.class, v699);
                                v281 = env;
                                NativeSupport.raw(a1, v282, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_295;
                                }
                                v287 = env;
                                if (Long.TYPE == 0) {
                                    v300 = NativeSupport.raw(a1);
                                    // goto LABEL_404;
                                }
                                v289 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v282[1] = v289;
                                v282[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_295;
                                }
                                v292 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_295;
                                }
                                v281 = env;
                                v294 = NativeSupport.raw(a1, 3, Object.class, 0, v282);
                                v294[0] = v264;
                                v294[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                v294[2] = v292;
                                v699 = InternalUtil.invokeMethodHandle();
                                v699 = InternalUtil.spreadOf();
                                v434 = NewGlobalRef(v699);
                                v699 = sub_46EF4360ED20(a1, 91332, v434);
                                // label LABEL_253:
                                v250 = env;
                                v251 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v251[0] = v246;
                                v257 = Long.valueOf();
                                v251[1] = v257;
                                v258 = Long.valueOf();
                                v251[2] = v258;
                                v262 = InternalUtil.invokeSpread();
                                if (v262 != 0) {
                                    Throw();
                                } else {
                                    v398 = env;
                                    if (NullPointerException.class == 0) {
                                        v356 = NativeSupport.raw(a1);
                                        // goto LABEL_398;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // goto LABEL_397;
                                // goto LABEL_357;
                                // label LABEL_295:
                                v300 = NativeSupport.exceptionOccurred();
                                // label LABEL_404:
                                if ((v300 instanceof Pl) == 0) {
                                    // goto LABEL_669;
                                }
                                // goto LABEL_406;
                                v300 = NativeSupport.raw(a1);
                                // goto LABEL_404;
                                // label LABEL_576:
                                NativeSupport.exceptionOccurred();
                                // goto LABEL_267;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            v246 = NativeSupport.exceptionOccurred();
                            // goto LABEL_250;
                        } else {
                            v359 = env;
                            if (NullPointerException.class == 0) {
                                v302 = NativeSupport.raw(a1);
                                // goto LABEL_364;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    v302 = NativeSupport.exceptionOccurred();
                    // goto LABEL_364;
                }
                // label LABEL_151:
                // goto LABEL_152;
                // label LABEL_103:
                v118 = NativeSupport.exceptionOccurred();
                v120 = env;
                if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                    if ((v118 instanceof Pl) == 0) {
                        // goto LABEL_694;
                    }
                    // goto LABEL_201;
                }
                // goto LABEL_158;
                // goto LABEL_266;
            }
            v148 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_155:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_156;
            v149 = NativeSupport.raw(a1);
            // label LABEL_156:
            v120 = env;
            if ((NativeSupport.raw(a1, v149, Pl.class)) == 0) {
                v169 = v149 instanceof Pl;
                // goto LABEL_200;
            }
            // label LABEL_158:
            v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
            v701.m256i_i64[1] = v10;
            if (((int)(NativeSupport.raw(91313, v699))) != 0) {
                // goto LABEL_159;
            }
            if (Object.class == 0) {
                // goto LABEL_175;
            }
            if (lookup == 0) {
                // goto LABEL_175;
            }
            v167 = Object.lookup();
            // goto LABEL_175;
            v153 = env;
            if (Class.class == 0) {
                // goto LABEL_197;
            }
            v171 = NativeSupport.raw(a1, 3, Class.class, 0);
            v153 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_197;
            }
            NativeSupport.raw(a1, v171, 0, MethodHandles.Lookup.class);
            v153 = env;
            if (String.class == 0) {
                // goto LABEL_197;
            }
            NativeSupport.raw(a1, v171, 1, String.class);
            v153 = env;
            if (MethodType.class == 0) {
                // goto LABEL_197;
            }
            NativeSupport.raw(a1, v171, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_175;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            // goto LABEL_175;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_175;
            }
            v180 = env;
            if (self.findStatic == 0) {
                v168 = NativeSupport.raw(a1);
                // goto LABEL_198;
            }
            v683 = NativeSupport.raw(a1, aBxes);
            v167.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            v186 = env;
            v187 = NativeSupport.raw(a1, 3, Class.class, 0, v683, v178, MethodHandles.Lookup.class, v699);
            v186 = env;
            NativeSupport.raw(a1, v187, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_196:
                v198 = NativeSupport.exceptionOccurred();
                // goto LABEL_245;
            }
            v192 = env;
            if (Long.TYPE == 0) {
                v198 = NativeSupport.raw(a1);
                // goto LABEL_245;
            }
            v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v187[1] = v194;
            v187[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_196;
            }
            v197 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            v186 = env;
            v235 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
            v235[0] = v167;
            v235[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v235[2] = v197;
            v699 = InternalUtil.invokeMethodHandle();
            v699 = InternalUtil.spreadOf();
            v241 = NewGlobalRef(v699);
            v699 = sub_46EF4360ED20(a1, 91313, v241);
            // label LABEL_159:
            v153 = env;
            v154 = NativeSupport.raw(a1, 3, Object.class, 0);
            v154[0] = v149;
            if (Long.class == 0) {
                // goto LABEL_175;
            }
            if (Long.class == 0) {
                // goto LABEL_175;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_175;
            }
            v160 = Long.valueOf();
            v154[1] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            v161 = Long.valueOf();
            v154[2] = v161;
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_175;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_175;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_175;
            }
            v165 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
            if (v165 != 0) {
                Throw();
                // label LABEL_175:
                v168 = NativeSupport.exceptionOccurred();
                // goto LABEL_198;
            }
            v233 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_175;
            v168 = NativeSupport.raw(a1);
            // label LABEL_198:
            v65 = env;
            v169 = NativeSupport.raw(a1, v168, Pl.class);
            // label LABEL_200:
            if (v169 != 0) {
                // label LABEL_201:
                // label LABEL_202:
                v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
                v701.m256i_i64[1] = v10;
                if (((int)(NativeSupport.raw(91317, v699))) != 0) {
                    // goto LABEL_53;
                }
                v201 = Object.lookup();
                return false;
                v203 = new Class[3];
                v203[0] = MethodHandles.Lookup.class;
                v203[1] = String.class;
                v203[2] = MethodType.class;
                v210 = MethodType.methodType();
                return false;
                v201.findStatic();
                return false;
                v215 = new Class[3];
                v215[0] = Object.class;
                v215[1] = Long.TYPE;
                v215[2] = Long.TYPE;
                v224 = MethodType.methodType();
                v226 = new Object[3];
                v226[0] = v201;
                v226[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v226[2] = v224;
                v699 = InternalUtil.invokeMethodHandle();
                v699 = InternalUtil.spreadOf();
                v112 = NewGlobalRef(v699);
                // goto LABEL_92;
            }
            // label LABEL_694:
            v78 = env;
            // goto LABEL_695;
            // label LABEL_693:
            NativeSupport.raw(a1);
            // goto LABEL_694;
            // label LABEL_197:
            v168 = NativeSupport.raw(a1);
            // goto LABEL_198;
            // goto LABEL_196;
            v198 = NativeSupport.raw(a1);
            // label LABEL_245:
            if ((v198 instanceof Pl) != 0) {
                // goto LABEL_202;
            }
            // label LABEL_669:
            v78 = env;
            // goto LABEL_695;
            // goto LABEL_576;
            // label LABEL_266:
            NativeSupport.raw(a1);
            // label LABEL_267:
            // goto LABEL_694;
        } else {
            v61 = env;
            if (NullPointerException.class == 0) {
                v62 = NativeSupport.raw(a1);
                // label LABEL_50:
                v65 = env;
                if ((NativeSupport.raw(a1, v62, Pl.class)) != 0) {
                    v701.m256i_i64[0] = 0x7BF2B580FF02A5FD;
                    v701.m256i_i64[1] = v10;
                    if (((int)(NativeSupport.raw(91311, v699))) != 0) {
                        // label LABEL_53:
                        v67 = new Object[3];
                        v67[0] = v62;
                        v72 = Long.valueOf();
                        v67[1] = v72;
                        v73 = Long.valueOf();
                        v67[2] = v73;
                        v77 = InternalUtil.invokeSpread();
                        if (v77 != 0) {
                            // label LABEL_63:
                            v78 = env;
                            // label LABEL_695:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // goto LABEL_151;
                    }
                    v81 = Object.lookup();
                    return false;
                    v83 = new Class[3];
                    v83[0] = MethodHandles.Lookup.class;
                    v83[1] = String.class;
                    v83[2] = MethodType.class;
                    v90 = MethodType.methodType();
                    return false;
                    v81.findStatic();
                    return false;
                    v95 = new Class[3];
                    v95[0] = Object.class;
                    v95[1] = Long.TYPE;
                    v95[2] = Long.TYPE;
                    v104 = MethodType.methodType();
                    v106 = new Object[3];
                    v106[0] = v81;
                    v106[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v106[2] = v104;
                    v699 = InternalUtil.invokeMethodHandle();
                    v699 = InternalUtil.spreadOf();
                    v112 = NewGlobalRef(v699);
                    // label LABEL_92:
                    v699 = sub_46EF4360ED20(a1, 91311, v112);
                    // goto LABEL_53;
                }
                // goto LABEL_694;
                // goto LABEL_693;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v62 = NativeSupport.exceptionOccurred();
        // goto LABEL_50;
    }

    // native EA: 0x46ef37090400  ((Ljava/lang/Object;La/zr;)Z)
    // lift confidence: low
    public boolean Z(Object arg0, zr arg1) {
            long v11;
            long v13;
            long v19;
            long v20;
            long v24;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v46;
            long v47;
            long v51;
            long v54;
            long v57;
            long v65;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v91;
            long v97;
            long v101;
            long v104;
            long v108;
            long v111;
            long v114;
            long v116;
            long v122;
            long v124;
            long v126;
            long v133;
            long v139;
            long v145;
            long v148;
            long v150;
            long v156;
            long v159;
            long v161;
            long v162;
            long v168;
            long v169;
            long v173;
            long v175;
            long v176;
            long v178;
            long v185;
            long v187;
            long v192;
            long v193;
            long v198;
            long v200;
            long v204;
            long v205;
            long v209;
            long v214;
            long v215;
            long v219;
            long v220;
            long v223;
            long v225;
            long v232;
            long v237;
            long v246;
            long v248;
            long v254;
            long v256;
            long v259;
            long v265;
            long v274;
            long v275;
            long v276;
            long v280;
            long v281;
            long v286;
            long v287;

        v11 = CEp.a ^ 0x2526323E6657;
        if (((int)(NativeSupport.raw(91302, v280))) == 0) {
            v54 = Object.lookup();
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v287 = v54.findStatic();
            return false;
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v54;
            v80[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v80[2] = v78;
            v280 = InternalUtil.invokeMethodHandle();
            v280 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v280);
            v280 = sub_46EF4360ED20(a1, 91302, v86);
        }
        v13 = new Object[2];
        v19 = Long.valueOf();
        v13[0] = v19;
        v20 = Long.valueOf();
        v13[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91303, v280))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_74;
            }
            if (lookup == 0) {
                // goto LABEL_74;
            }
            v88 = Object.lookup();
            // goto LABEL_74;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v91 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v91, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, v91, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_74;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (CEp.class == 0) {
                // goto LABEL_74;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_74;
            }
            v101 = env;
            if (self.findStatic == 0) {
                // goto LABEL_213;
            }
            v274 = NativeSupport.raw(a1, aBxes);
            v287 = v88.findStatic();
            // goto LABEL_74;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_126;
            }
            v104 = NativeSupport.raw(a1, 2, Class.class, 0, v274, v97, MethodHandles.Lookup.class, v280);
            if (Long.class == 0) {
                // label LABEL_74:
                v89 = NativeSupport.exceptionOccurred();
                // goto LABEL_127;
            }
            v108 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_235;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v104[0] = v111;
            v104[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_74;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            v116 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
            v116[0] = v88;
            v116[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v116[2] = v114;
            if (InternalUtil.class == 0) {
                // goto LABEL_74;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_74;
            }
            v280 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_74;
            }
            v280 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v122 = NewGlobalRef(v280);
            v280 = sub_46EF4360ED20(a1, 91303, v122);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        v27 = NativeSupport.raw(a1, 2, Object.class, 0, v13);
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_74;
        }
        v33 = Long.valueOf();
        v27[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        v34 = Long.valueOf();
        v27[1] = v34;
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
        v38 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (((int)(NativeSupport.raw(91305, v280))) != 0) {
            // label LABEL_28:
            v26 = env;
            v40 = NativeSupport.raw(a1, 2, Object.class, 0, v27);
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_74;
            }
            v46 = Long.valueOf();
            v40[0] = v46;
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v47 = Long.valueOf();
            v40[1] = v47;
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
            v51 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (L1.class == 0) {
                // goto LABEL_74;
            }
            if (self.t == 0) {
                // goto LABEL_74;
            }
            if (v38 != 0) {
                v281 = v38.t(arg0);
                if ((v24 == 0) && (((int)v281) != 0)) {
                    self.C = arg1;
                }
                return false;
                // goto LABEL_74;
            }
            v108 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_74;
            // goto LABEL_235;
            // label LABEL_126:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        if (Object.class == 0) {
            // goto LABEL_74;
        }
        if (lookup == 0) {
            // goto LABEL_74;
        }
        v124 = Object.lookup();
        // goto LABEL_74;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_126;
        }
        v126 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_126;
        }
        NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
        v26 = env;
        if (String.class == 0) {
            // goto LABEL_126;
        }
        NativeSupport.raw(a1, v126, 1, String.class);
        v26 = env;
        if (MethodType.class == 0) {
            // goto LABEL_126;
        }
        NativeSupport.raw(a1, v126, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_74;
        }
        v133 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (CEp.class == 0) {
            // goto LABEL_74;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_74;
        }
        v101 = env;
        if (self.findStatic == 0) {
            // label LABEL_213:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        v275 = NativeSupport.raw(a1, aBxes);
        v286 = v124.findStatic();
        // goto LABEL_74;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_126;
        }
        v139 = NativeSupport.raw(a1, 2, Class.class, 0, v275, v133, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        v108 = env;
        v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v139[0] = v145;
        v139[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_74;
        }
        v148 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        v150 = NativeSupport.raw(a1, 3, Object.class, 0, v139);
        v150[0] = v124;
        v150[1] = "n";
        v150[2] = v148;
        if (InternalUtil.class == 0) {
            // goto LABEL_74;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_74;
        }
        v280 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_74;
        }
        v280 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        v156 = NewGlobalRef(v280);
        v280 = sub_46EF4360ED20(a1, 91305, v156);
        // goto LABEL_28;
        // label LABEL_235:
        v89 = NativeSupport.raw(a1);
        // label LABEL_127:
        v159 = env;
        if (Pl.class == 0) {
            // goto LABEL_182;
        }
        if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
            // goto LABEL_183;
        }
        if (((int)(NativeSupport.raw(91315, v280))) != 0) {
            // label LABEL_130:
            v161 = env;
            v162 = NativeSupport.raw(a1, 3, Object.class, 0);
            v162[0] = v89;
            if (Long.class == 0) {
                // goto LABEL_146;
            }
            if (Long.class == 0) {
                // goto LABEL_146;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_146;
            }
            v168 = Long.valueOf();
            v162[1] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            v169 = Long.valueOf();
            v162[2] = v169;
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_146;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_146;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_146;
            }
            v173 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            if (v173 != 0) {
                Throw();
                // label LABEL_146:
                v176 = NativeSupport.exceptionOccurred();
                // goto LABEL_167;
            }
            v256 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_146;
            v176 = NativeSupport.raw(a1);
            // label LABEL_167:
            v159 = env;
            if ((NativeSupport.raw(a1, v176, Pl.class)) != 0) {
                // goto LABEL_170;
            }
            // label LABEL_183:
            v220 = env;
            // goto LABEL_184;
            // label LABEL_182:
            NativeSupport.raw(a1);
            // goto LABEL_183;
            // label LABEL_166:
            v176 = NativeSupport.raw(a1);
            // goto LABEL_167;
        }
        if (Object.class == 0) {
            // goto LABEL_146;
        }
        if (lookup == 0) {
            // goto LABEL_146;
        }
        v175 = Object.lookup();
        // goto LABEL_146;
        v161 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v178 = NativeSupport.raw(a1, 3, Class.class, 0);
        v161 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v178, 0, MethodHandles.Lookup.class);
        v161 = env;
        if (String.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v178, 1, String.class);
        v161 = env;
        if (MethodType.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v178, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_146;
        }
        v185 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        // goto LABEL_146;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_146;
        }
        v187 = env;
        if (self.findStatic == 0) {
            v176 = NativeSupport.raw(a1);
            // goto LABEL_167;
        }
        v276 = NativeSupport.raw(a1, aBxes);
        v175.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_146;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_183;
        }
        v192 = env;
        if (Class.class == 0) {
            // goto LABEL_229;
        }
        v193 = NativeSupport.raw(a1, 3, Class.class, 0, v276, v185, MethodHandles.Lookup.class);
        v192 = env;
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        NativeSupport.raw(a1, v193, 0, Object.class);
        v198 = env;
        if (Long.TYPE == 0) {
            v205 = NativeSupport.raw(a1);
            // goto LABEL_230;
        }
        v200 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v193[1] = v200;
        v193[2] = Long.TYPE;
        v204 = MethodType.methodType();
        v192 = env;
        v259 = NativeSupport.raw(a1, 3, Object.class, 0, v193);
        v259[0] = v175;
        v259[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
        v259[2] = v204;
        v280 = InternalUtil.invokeMethodHandle();
        v280 = InternalUtil.spreadOf();
        v265 = NewGlobalRef(v280);
        v280 = sub_46EF4360ED20(a1, 91315, v265);
        // goto LABEL_130;
        // goto LABEL_165;
        // label LABEL_229:
        v205 = NativeSupport.raw(a1);
        // goto LABEL_230;
        // label LABEL_165:
        v205 = NativeSupport.exceptionOccurred();
        // label LABEL_230:
        if ((v205 instanceof Pl) == 0) {
            v220 = env;
            // goto LABEL_184;
        }
        // label LABEL_170:
        if (((int)(NativeSupport.raw(91318, v280))) == 0) {
            v223 = Object.lookup();
            return false;
            v225 = new Class[3];
            v225[0] = MethodHandles.Lookup.class;
            v225[1] = String.class;
            v225[2] = MethodType.class;
            v232 = MethodType.methodType();
            return false;
            v223.findStatic();
            return false;
            v237 = new Class[3];
            v237[0] = Object.class;
            v237[1] = Long.TYPE;
            v237[2] = Long.TYPE;
            v246 = MethodType.methodType();
            v248 = new Object[3];
            v248[0] = v223;
            v248[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v248[2] = v246;
            v280 = InternalUtil.invokeMethodHandle();
            v280 = InternalUtil.spreadOf();
            v254 = NewGlobalRef(v280);
            v280 = sub_46EF4360ED20(a1, 91318, v254);
        }
        v209 = new Object[3];
        v209[0] = v205;
        v214 = Long.valueOf();
        v209[1] = v214;
        v215 = Long.valueOf();
        v209[2] = v215;
        v219 = InternalUtil.invokeSpread();
        if (v219 != 0) {
            v220 = env;
            // label LABEL_184:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef37093380  ((La/CJA;)Z)
    // lift confidence: low
    public boolean D(CJA arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticObjectMethodA x1, ExceptionCheck x169, ExceptionClear x177, ExceptionOccurred x207, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x33, IsInstanceOf x180, IsSameObject x1, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetBooleanField x1, SetObjectArrayElement x178, Throw x7, ThrowNew x12
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef370a09a0  ((Ljava/lang/Object;La/SI;)Z)
    // lift confidence: low
    public boolean y(Object arg0, SI arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v28;
            long v32;
            long v36;
            long v40;
            int v45;
            long v47;
            long v51;
            long v53;
            long v56;
            long v64;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v88;
            long v90;
            long v96;
            long v100;
            long v105;
            long v108;
            long v114;
            long v116;
            long v118;
            long v124;
            long v127;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v146;
            long v153;
            long v155;
            long v160;
            long v161;
            long v166;
            long v168;
            long v171;
            long v172;
            long v176;
            long v181;
            long v182;
            long v186;
            long v187;
            long v190;
            long v192;
            long v199;
            long v204;
            long v213;
            long v215;
            long v221;
            long v223;
            long v226;
            long v232;
            long v236;
            long v241;
            long v242;
            long v246;
            long v248;
            long v253;
            long v254;
            long v258;
            long v261;
            long v267;
            long v274;
            long v283;
            long v285;
            long v289;
            long v291;
            long v296;
            long v297;
            long v300;
            long v302;
            long v304;
            long v310;
            long v316;
            long v324;
            long v326;
            long v330;
            long v332;
            long v337;
            long v338;
            long v341;
            long v343;
            long v345;
            long v351;
            long v360;
            long v370;
            long v372;
            long v376;
            long v378;
            long v383;
            long v384;
            long v388;
            long v391;
            long v393;
            long v395;
            long v401;
            long v406;
            long v412;
            long v415;
            long v417;
            long v423;
            long v440;
            long v447;
            long v448;
            long v453;
            long v456;
            long v464;
            long v470;
            long v477;
            long v481;
            long v487;
            long v491;
            long v493;
            long v497;
            long v502;
            long v503;
            long v507;
            long v510;
            long v512;
            long v519;
            long v528;
            long v540;
            long v542;
            long v546;
            long v548;
            long v550;
            long v553;
            long v558;
            long v564;
            long v573;
            long v575;
            long v579;
            long v583;
            long v603;
            long v604;
            long v605;
            long v606;
            long v607;
            long v608;
            long v609;
            long v611;

        v12 = CEp.a ^ 0x51F5F6A7E46;
        if (((int)(NativeSupport.raw(91344, v603))) == 0) {
            v53 = Object.lookup();
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v64 = MethodType.methodType();
            v605 = v53.findStatic();
            return false;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v53;
            v79[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v79[2] = v77;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 91344, v85);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v608 = 5402;
        v609 = CEp.a ^ 0x1E3D9E33FEE76A79;
        if (((int)(NativeSupport.raw(91346, v603))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_75;
            }
            if (lookup == 0) {
                // goto LABEL_75;
            }
            v87 = Object.lookup();
            // goto LABEL_75;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_101;
            }
            v90 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_101;
            }
            NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
            v27 = env;
            if (String.class == 0) {
                // goto LABEL_101;
            }
            NativeSupport.raw(a1, v90, 1, String.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_101;
            }
            NativeSupport.raw(a1, v90, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_75;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (CEp.class == 0) {
                // goto LABEL_75;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_75;
            }
            v100 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "a");
                v87.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_75;
                }
                if (Integer.class == 0) {
                    // goto LABEL_75;
                }
                v105 = env;
                v605 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v27 = env;
                if (Class.class == 0) {
                    // goto LABEL_101;
                }
                v108 = NativeSupport.raw(a1, 2, Class.class, 0);
                v108[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_75;
                }
                v105 = env;
                v114 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v108[1] = v114;
                if (MethodType.class == 0) {
                    // goto LABEL_75;
                }
                v116 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_75;
                }
                v27 = env;
                v118 = NativeSupport.raw(a1, 3, Object.class, 0, v108, v96);
                v118[0] = v87;
                v118[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v118[2] = v116;
                if (InternalUtil.class == 0) {
                    // goto LABEL_75;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_75;
                }
                v603 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_75;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_75;
                }
                v603 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_75;
                }
                v124 = NewGlobalRef(v603);
                v603 = sub_46EF4360ED20(a1, 91346, v124);
                // goto LABEL_16;
                // label LABEL_101:
                v88 = NativeSupport.raw(a1);
                // goto LABEL_102;
                v88 = NativeSupport.raw(a1);
            } else {
                v88 = NativeSupport.raw(a1);
            }
            // label LABEL_102:
            v127 = env;
            if (Pl.class == 0) {
                // goto LABEL_157;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                // goto LABEL_158;
            }
            if (((int)(NativeSupport.raw(91348, v603))) != 0) {
                // label LABEL_105:
                v129 = env;
                v130 = NativeSupport.raw(a1, 3, Object.class, 0);
                v130[0] = v88;
                if (Long.class == 0) {
                    // goto LABEL_121;
                }
                if (Long.class == 0) {
                    // goto LABEL_121;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_121;
                }
                v136 = Long.valueOf();
                v130[1] = v136;
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v137 = Long.valueOf();
                v130[2] = v137;
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_121;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_121;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_121;
                }
                v141 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (v141 != 0) {
                    Throw();
                    // label LABEL_121:
                    v144 = NativeSupport.exceptionOccurred();
                    // goto LABEL_142;
                }
                v223 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_121;
                v144 = NativeSupport.raw(a1);
                // label LABEL_142:
                v127 = env;
                if ((NativeSupport.raw(a1, v144, Pl.class)) != 0) {
                    // label LABEL_145:
                    if (((int)(NativeSupport.raw(91350, v603))) == 0) {
                        v190 = Object.lookup();
                        return false;
                        v192 = new Class[3];
                        v192[0] = MethodHandles.Lookup.class;
                        v192[1] = String.class;
                        v192[2] = MethodType.class;
                        v199 = MethodType.methodType();
                        return false;
                        v190.findStatic();
                        return false;
                        v204 = new Class[3];
                        v204[0] = Object.class;
                        v204[1] = Long.TYPE;
                        v204[2] = Long.TYPE;
                        v213 = MethodType.methodType();
                        v215 = new Object[3];
                        v215[0] = v190;
                        v215[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                        v215[2] = v213;
                        v603 = InternalUtil.invokeMethodHandle();
                        v603 = InternalUtil.spreadOf();
                        v221 = NewGlobalRef(v603);
                        v603 = sub_46EF4360ED20(a1, 91350, v221);
                    }
                    v176 = new Object[3];
                    v176[0] = v144;
                    v181 = Long.valueOf();
                    v176[1] = v181;
                    v182 = Long.valueOf();
                    v176[2] = v182;
                    v186 = InternalUtil.invokeSpread();
                    if (v186 == 0) {
                        return false;
                    }
                    v187 = env;
                    // label LABEL_159:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_158:
                v187 = env;
                // goto LABEL_159;
                // label LABEL_157:
                NativeSupport.raw(a1);
                // goto LABEL_158;
                // label LABEL_141:
                v144 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            if (Object.class == 0) {
                // goto LABEL_121;
            }
            if (lookup == 0) {
                // goto LABEL_121;
            }
            v143 = Object.lookup();
            // goto LABEL_121;
            v129 = env;
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v146 = NativeSupport.raw(a1, 3, Class.class, 0);
            v129 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
            v129 = env;
            if (String.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v146, 1, String.class);
            v129 = env;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v146, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_121;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            // goto LABEL_121;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_121;
            }
            v155 = env;
            if (self.findStatic == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v583 = NativeSupport.raw(a1, aBxes);
            v143.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_158;
            }
            v160 = env;
            v161 = NativeSupport.raw(a1, 3, Class.class, 0, v583, v153);
            v160 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_140;
            }
            v166 = env;
            if (Long.TYPE == 0) {
                v172 = NativeSupport.raw(a1);
                // goto LABEL_206;
            }
            v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v161[1] = v168;
            v161[2] = Long.TYPE;
            // label LABEL_140:
            // label LABEL_206:
            if ((v172 instanceof Pl) == 0) {
                v187 = env;
                // goto LABEL_159;
            }
            // goto LABEL_145;
            v160 = env;
            v226 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
            v226[0] = v143;
            v226[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v226[2] = v171;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v232 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 91348, v232);
            // goto LABEL_105;
            // goto LABEL_140;
            v172 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        // label LABEL_16:
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_101;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
        if (Integer.class == 0) {
            // goto LABEL_75;
        }
        if (Integer.class == 0) {
            // goto LABEL_75;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_75;
        }
        v32 = Integer.valueOf();
        v28[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (Long.class == 0) {
            // goto LABEL_75;
        }
        if (Long.class == 0) {
            // goto LABEL_75;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_75;
        }
        v36 = Long.valueOf();
        v28[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_75;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_75;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_75;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (Integer.class == 0) {
            // goto LABEL_75;
        }
        if (self.intValue == 0) {
            // goto LABEL_75;
        }
        v608 = v40.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        v609 = 0;
        v609 = new int[0];
        if (v609 == 0) {
            // goto LABEL_75;
        }
        if (CP1.class == 0) {
            // goto LABEL_75;
        }
        if (CP1.class == 0) {
            // goto LABEL_75;
        }
        v27 = env;
        if (CP1.y == 0) {
            // goto LABEL_101;
        }
        v607 = NativeSupport.raw(a1, CP1.class, CP1.y, v172);
        if (NativeSupport.hasException()) {
            // label LABEL_75:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_102;
        }
        if (v607 <= 0) {
            v45 = -(v607 != 0);
        }
        if (v24 == 0) {
            if (v45 == 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(91352, v603))) == 0) {
                v393 = Object.lookup();
                return false;
                v395 = new Class[3];
                v395[0] = MethodHandles.Lookup.class;
                v395[1] = String.class;
                v395[2] = MethodType.class;
                v401 = MethodType.methodType();
                return false;
                v605 = v393.findStatic();
                return false;
                v406 = new Class[2];
                v412 = GetStaticObjectField(Long.class);
                v406[0] = v412;
                v406[1] = Long.TYPE;
                v415 = MethodType.methodType();
                v417 = new Object[3];
                v417[0] = v393;
                v417[1] = "n";
                v417[2] = v415;
                v603 = InternalUtil.invokeMethodHandle();
                v603 = InternalUtil.spreadOf();
                v423 = NewGlobalRef(v603);
                v603 = sub_46EF4360ED20(a1, 91352, v423);
            }
            v236 = new Object[2];
            v241 = Long.valueOf();
            v236[0] = v241;
            v242 = Long.valueOf();
            v236[1] = v242;
            v246 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(91354, v603))) == 0) {
                v548 = Object.lookup();
                return false;
                v550 = new Class[3];
                v553 = env;
                NativeSupport.raw(a1, v550, 0, MethodHandles.Lookup.class);
                v550[1] = String.class;
                v550[2] = MethodType.class;
                v558 = MethodType.methodType();
                v605 = v548.findStatic();
                v564 = new Class[3];
                v564[0] = Object.class;
                v564[1] = Long.TYPE;
                v564[2] = Long.TYPE;
                v573 = MethodType.methodType();
                v575 = new Object[3];
                v575[0] = v548;
                v575[1] = "\u00c1";
                v575[2] = v573;
                v603 = InternalUtil.invokeMethodHandle();
                v603 = InternalUtil.spreadOf();
                v579 = NewGlobalRef(v603);
                v603 = sub_46EF4360ED20(a1, 91354, v579);
            }
            v248 = new Object[3];
            v248[0] = v246;
            v253 = Long.valueOf();
            v248[1] = v253;
            v254 = Long.valueOf();
            v248[2] = v254;
            v258 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(91355, v603))) == 0) {
                v604 = Object.lookup();
                return false;
                v261 = new Class[3];
                v261[0] = MethodHandles.Lookup.class;
                v261[1] = String.class;
                v261[2] = MethodType.class;
                v267 = MethodType.methodType();
                v604 = v604.findStatic();
                v274 = new Class[3];
                v274[0] = Object.class;
                v274[1] = Long.TYPE;
                v274[2] = Long.TYPE;
                v283 = MethodType.methodType();
                v285 = new Object[3];
                v285[0] = v604;
                v285[1] = "\u00c1";
                v285[2] = v283;
                v603 = InternalUtil.invokeMethodHandle();
                v603 = InternalUtil.spreadOf();
                v289 = NewGlobalRef(v603);
                v603 = sub_46EF4360ED20(a1, 91355, v289);
            }
            v291 = new Object[3];
            v291[0] = v258;
            v296 = Long.valueOf();
            v291[1] = v296;
            v297 = Long.valueOf();
            v291[2] = v297;
            v300 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(91356, v603))) == 0) {
                v302 = Object.lookup();
                return false;
                v304 = new Class[3];
                v304[0] = MethodHandles.Lookup.class;
                v304[1] = String.class;
                v304[2] = MethodType.class;
                v310 = MethodType.methodType();
                return false;
                v605 = v302.findStatic();
                return false;
                v316 = new Class[2];
                v316[0] = Long.TYPE;
                v316[1] = Long.TYPE;
                v324 = MethodType.methodType();
                v326 = new Object[3];
                v326[0] = v302;
                v326[1] = "n";
                v326[2] = v324;
                v603 = InternalUtil.invokeMethodHandle();
                v603 = InternalUtil.spreadOf();
                v330 = NewGlobalRef(v603);
                v603 = sub_46EF4360ED20(a1, 91356, v330);
            }
            v332 = new Object[2];
            v337 = Long.valueOf();
            v332[0] = v337;
            v338 = Long.valueOf();
            v332[1] = v338;
            v341 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(91358, v603))) == 0) {
                v343 = Object.lookup();
                return false;
                v345 = new Class[3];
                v345[0] = MethodHandles.Lookup.class;
                v345[1] = String.class;
                v345[2] = MethodType.class;
                v351 = MethodType.methodType();
                return false;
                v605 = v343.findStatic();
                v360 = new Class[4];
                v360[0] = Object.class;
                v360[1] = Object.class;
                v360[2] = Long.TYPE;
                v360[3] = Long.TYPE;
                v370 = MethodType.methodType();
                v372 = new Object[3];
                v372[0] = v343;
                v372[1] = "\u00c1";
                v372[2] = v370;
                v603 = InternalUtil.invokeMethodHandle();
                v603 = InternalUtil.spreadOf();
                v376 = NewGlobalRef(v603);
                v603 = sub_46EF4360ED20(a1, 91358, v376);
            }
            v378 = new Object[4];
            v378[0] = v300;
            v378[1] = v341;
            v383 = Long.valueOf();
            v378[2] = v383;
            v384 = Long.valueOf();
            v378[3] = v384;
            v388 = InternalUtil.invokeSpread();
            v607 = (int)(v388.booleanValue());
        }
        v609 = v607;
        v611 = Pl.class ^ 0x619FE8226B5D;
        if (((int)(NativeSupport.raw(91360, v603))) == 0) {
            v391 = Object.lookup();
            new Class[0];
            v606 = MethodType.methodType();
            v440 = new Class[2];
            v440[0] = Long.TYPE;
            v440[1] = SI.class;
            v447 = MethodType.methodType();
            v448 = MethodHandleNatives.linkMethodHandleConstant();
            v453 = new Class[0];
            v604 = MethodType.methodType();
            return false;
            v456 = new Class[6];
            v456[0] = MethodHandles.Lookup.class;
            v456[1] = String.class;
            v456[2] = MethodType.class;
            v456[3] = MethodType.class;
            v456[4] = MethodHandle.class;
            v456[5] = MethodType.class;
            v464 = MethodType.methodType();
            return false;
            v605 = v391.findStatic();
            return false;
            v470 = new Class[3];
            v470[0] = CEp.class;
            v470[1] = Long.TYPE;
            v470[2] = SI.class;
            v477 = MethodType.methodType();
            v481 = new Object[6];
            v481[0] = v391;
            v481[1] = "getAsBoolean";
            v481[2] = v477;
            v481[3] = v606;
            v481[4] = v448;
            v481[5] = v604;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v487 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 91360, v487);
        }
        v47 = new Object[3];
        v47[0] = self;
        v51 = Long.valueOf();
        v47[1] = v51;
        v47[2] = arg1;
        v491 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91361, v603))) == 0) {
            v510 = Object.lookup();
            return false;
            v512 = new Class[3];
            v512[0] = MethodHandles.Lookup.class;
            v512[1] = String.class;
            v512[2] = MethodType.class;
            v519 = MethodType.methodType();
            return false;
            v510.findStatic();
            v528 = new Class[6];
            v528[0] = Object.class;
            v528[1] = Object.class;
            v528[2] = Boolean.TYPE;
            v528[3] = Object.class;
            v528[4] = Long.TYPE;
            v528[5] = Long.TYPE;
            v540 = MethodType.methodType();
            v542 = new Object[3];
            v542[0] = v510;
            v542[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v542[2] = v540;
            v603 = InternalUtil.invokeMethodHandle();
            v603 = InternalUtil.spreadOf();
            v546 = NewGlobalRef(v603);
            v603 = sub_46EF4360ED20(a1, 91361, v546);
        }
        v493 = new Object[6];
        v493[0] = arg0;
        v493[1] = arg1;
        v497 = Boolean.valueOf();
        v493[2] = v497;
        v493[3] = v491;
        v502 = Long.valueOf();
        v493[4] = v502;
        v503 = Long.valueOf();
        v493[5] = v503;
        v507 = InternalUtil.invokeSpread();
        v607 = (int)(v507.booleanValue());
    }

    // native EA: 0x46ef370a7430  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean W(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x372, ExceptionClear x29, ExceptionOccurred x75, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x81, IsInstanceOf x26, IsSameObject x1, NewGlobalRef x37, NewObjectArray x148, NewStringUTF x74, SetObjectArrayElement x430, Throw x5, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef370bbf70  (()Z)
    // lift confidence: low
    public boolean b() {
        // assembly fallback; JNI calls observed: CallStaticLongMethodA x1, ExceptionCheck x282, ExceptionClear x175, ExceptionOccurred x198, GetStaticLongField x1, GetStaticObjectField x61, IsInstanceOf x271, IsSameObject x1, NewGlobalRef x28, NewIntArray x1, NewObjectArray x112, NewStringUTF x56, SetObjectArrayElement x324, Throw x5, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef370cfd30  ((La/CJA;)Z)
    // lift confidence: low
    public boolean z(CJA arg0) {
            long v10;
            long v12;
            long v18;
            long v19;
            long v23;
            int v26;
            long v30;
            long v34;
            long v37;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v70;
            long v71;
            long v74;
            long v76;
            long v78;
            long v85;
            long v90;
            long v99;
            long v101;
            long v107;
            long v111;
            long v112;
            long v115;
            long v118;
            long v119;
            long v125;
            long v126;
            long v130;
            byte v131;
            long v133;
            long v134;
            long v136;
            long v139;
            long v143;
            long v145;
            long v150;
            long v151;
            long v156;
            long v158;
            long v161;
            long v162;
            long v165;
            long v170;
            long v171;
            long v175;
            long v176;
            long v179;
            long v181;
            long v188;
            long v193;
            long v202;
            long v204;
            long v212;
            long v214;
            long v220;
            long v226;
            long v230;
            long v231;
            long v232;
            long v233;
            long v235;

        v10 = CEp.a ^ 0x6A2AB290DDD0;
        v232.m256i_i64[1] = 0x7DE178975A90;
        v232.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(91383, v230))) == 0) {
            v34 = Object.lookup();
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v45 = MethodType.methodType();
            v235 = v34.findStatic();
            return false;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v34;
            v61[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v61[2] = v59;
            v230 = InternalUtil.invokeMethodHandle();
            v230 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v230);
            v230 = sub_46EF4360ED20(a1, 91383, v67);
        }
        v12 = new Object[2];
        v18 = Long.valueOf();
        v12[0] = v18;
        v19 = Long.valueOf();
        v12[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 != 0) {
            // label LABEL_16:
            v232.m256i_i64[0] = CEp.a ^ 0x17CBCA078740;
            v232.m256i_i64[1] = arg0;
            v232.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_64;
            }
            v232.m256i_i64[2] = new Object[v232.m256i_u32[4]];
            if (v232.m256i_i64[2] == 0) {
                // goto LABEL_64;
            }
            *(v232.m256i_u64[2]) = *(v232.m256i_u64[1]);
            v26 = *(v232.m256i_u64[2]);
            v232.m256i_i64[1] = v232.m256i_i64[3];
            v232.m256i_i64[2] = v232.m256i_i64[3];
            v233 = 1;
            v232.m256i_i64[3] = v233;
            if (v232.m256i_i64[1] != 0) {
                *((v26) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_64;
                }
                *(v232.m256i_u64[1]) = *v232.m256i_i8;
                v232.m256i_i64[0] = v232.m256i_i64[2];
                *(v232.m256i_u64[2]) = *(v232.m256i_u64[1]);
                v232.m256i_i64[1] = v232.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_64;
                }
                if (Long.class == 0) {
                    // goto LABEL_64;
                }
                v30 = env;
                if (Long.valueOf == 0) {
                    v71 = NativeSupport.raw(a1);
                    // goto LABEL_65;
                }
                v232.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v232.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_64;
                }
                v232.m256i_i32[6] = 0;
                v232.m256i_i64[2] = v232.m256i_i64[3];
                v232.m256i_i64[3] = v232.m256i_i64[2];
                v232.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_64;
                }
                if (CEp.class == 0) {
                    // goto LABEL_64;
                }
                if (self.U == 0) {
                    // goto LABEL_64;
                }
                v231 = self.U(v232);
                return false;
                // goto LABEL_64;
            }
            v70 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_64:
            v71 = NativeSupport.exceptionOccurred();
            // goto LABEL_65;
            v71 = NativeSupport.raw(a1);
            // label LABEL_65:
            v74 = env;
            if ((NativeSupport.raw(a1, v71, Pl.class)) != 0) {
                v232.m256i_i64[0] = 0x3EFDC1DA2BD1E0F2;
                v232.m256i_i64[1] = v10;
                if (((int)(NativeSupport.raw(91389, v230))) != 0) {
                    // goto LABEL_149;
                }
                v76 = Object.lookup();
                return false;
                v78 = new Class[3];
                v78[0] = MethodHandles.Lookup.class;
                v78[1] = String.class;
                v78[2] = MethodType.class;
                v85 = MethodType.methodType();
                return false;
                v76.findStatic();
                return false;
                v90 = new Class[3];
                v90[0] = Object.class;
                v90[1] = Long.TYPE;
                v90[2] = Long.TYPE;
                v99 = MethodType.methodType();
                v101 = new Object[3];
                v101[0] = v76;
                v101[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v101[2] = v99;
                v230 = InternalUtil.invokeMethodHandle();
                v230 = InternalUtil.spreadOf();
                v107 = NewGlobalRef(v230);
                // goto LABEL_191;
            }
            // label LABEL_161:
            v176 = env;
            // goto LABEL_162;
            // label LABEL_160:
            NativeSupport.raw(a1);
            // goto LABEL_161;
        }
        v232.m256i_i64[0] = arg0;
        if (v71 != 0) {
            v231 = v71.e(v232);
            if (((int)v231) == 0) {
                return false;
            }
            // goto LABEL_16;
        } else {
            v111 = env;
            if (NullPointerException.class == 0) {
                v112 = NativeSupport.raw(a1);
                // label LABEL_99:
                v115 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                        v131 = v112 instanceof Pl;
                        // label LABEL_146:
                        if (v131 == 0) {
                            // goto LABEL_161;
                        }
                        // label LABEL_148:
                        v232.m256i_i64[0] = 0x3EFDC1DA2BD1E0F2;
                        v232.m256i_i64[1] = v10;
                        if (((int)(NativeSupport.raw(91387, v230))) == 0) {
                            v179 = Object.lookup();
                            return false;
                            v181 = new Class[3];
                            v181[0] = MethodHandles.Lookup.class;
                            v181[1] = String.class;
                            v181[2] = MethodType.class;
                            v188 = MethodType.methodType();
                            return false;
                            v179.findStatic();
                            return false;
                            v193 = new Class[3];
                            v193[0] = Object.class;
                            v193[1] = Long.TYPE;
                            v193[2] = Long.TYPE;
                            v202 = MethodType.methodType();
                            v204 = new Object[3];
                            v204[0] = v179;
                            v204[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                            v204[2] = v202;
                            v230 = InternalUtil.invokeMethodHandle();
                            v230 = InternalUtil.spreadOf();
                            v107 = NewGlobalRef(v230);
                            // label LABEL_191:
                            v230 = sub_46EF4360ED20(a1, 91387, v107);
                        }
                        // label LABEL_149:
                        v165 = new Object[3];
                        v165[0] = v112;
                        v170 = Long.valueOf();
                        v165[1] = v170;
                        v171 = Long.valueOf();
                        v165[2] = v171;
                        v175 = InternalUtil.invokeSpread();
                        if (v175 == 0) {
                            return false;
                        }
                        v176 = env;
                        // label LABEL_162:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    v232.m256i_i64[0] = 0x3EFDC1DA2BD1E0F2;
                    v232.m256i_i64[1] = v10;
                    if (((int)(NativeSupport.raw(91386, v230))) != 0) {
                        // label LABEL_102:
                        v118 = env;
                        v119 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
                        v119[0] = v112;
                        v125 = Long.valueOf();
                        v119[1] = v125;
                        v126 = Long.valueOf();
                        v119[2] = v126;
                        v130 = InternalUtil.invokeSpread();
                        if (v130 != 0) {
                            Throw();
                        } else {
                            v212 = env;
                            if (NullPointerException.class == 0) {
                                v134 = NativeSupport.raw(a1);
                                // goto LABEL_144;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_121;
                        // goto LABEL_143;
                    }
                    // label LABEL_121:
                    v134 = NativeSupport.exceptionOccurred();
                    // label LABEL_144:
                    v74 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_160;
                    }
                    v131 = NativeSupport.raw(a1, v134, Pl.class);
                    // goto LABEL_146;
                    v118 = env;
                    if (Class.class == 0) {
                        // goto LABEL_143;
                    }
                    v136 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v118 = env;
                    // label LABEL_143:
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_144;
                    NativeSupport.raw(a1, v136, 2, v139);
                    if (methodType == 0) {
                        // goto LABEL_121;
                    }
                    v143 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_121;
                    }
                    // goto LABEL_121;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_121;
                    }
                    v145 = env;
                    if (self.findStatic == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_144;
                    }
                    v226 = NativeSupport.raw(a1, aBxes);
                    v133.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_121;
                    }
                    v150 = env;
                    v151 = NativeSupport.raw(a1, 3, Class.class, 0, v226, v143, MethodHandles.Lookup.class, v230);
                    v150 = env;
                    NativeSupport.raw(a1, v151, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_142;
                    }
                    v156 = env;
                    if (Long.TYPE == 0) {
                        v162 = NativeSupport.raw(a1);
                        // goto LABEL_210;
                    }
                    v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v151[1] = v158;
                    v151[2] = Long.TYPE;
                    // label LABEL_142:
                    // label LABEL_210:
                    if ((v162 instanceof Pl) == 0) {
                        v176 = env;
                        // goto LABEL_162;
                    }
                    // goto LABEL_148;
                    v150 = env;
                    v214 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
                    v214[0] = v133;
                    v214[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v214[2] = v161;
                    v230 = InternalUtil.invokeMethodHandle();
                    v230 = InternalUtil.spreadOf();
                    v220 = NewGlobalRef(v230);
                    v230 = sub_46EF4360ED20(a1, 91386, v220);
                    // goto LABEL_102;
                    // goto LABEL_142;
                    v162 = NativeSupport.raw(a1);
                    // goto LABEL_210;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_161;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v112 = NativeSupport.exceptionOccurred();
        // goto LABEL_99;
    }

    // native EA: 0x46ef370d2490  ((La/CJA;)Z)
    // lift confidence: low
    public boolean e(CJA arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v43;
            long v44;
            long v47;
            long v49;
            long v50;
            long v56;
            long v57;
            long v61;
            long v63;
            long v66;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v99;
            long v100;
            long v103;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v118;
            long v120;
            long v122;
            long v125;
            long v128;
            long v132;
            long v134;
            long v140;
            long v141;
            long v146;
            long v148;
            long v151;
            long v152;
            long v155;
            long v156;
            long v162;
            long v163;
            long v167;
            long v169;
            long v170;
            long v172;
            long v175;
            long v179;
            long v181;
            long v187;
            long v188;
            long v193;
            long v195;
            long v198;
            long v199;
            long v202;
            long v207;
            long v208;
            long v212;
            long v213;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v247;
            long v250;
            long v252;
            long v253;
            long v259;
            long v263;
            long v269;
            long v270;
            long v274;
            long v276;
            long v282;
            long v284;
            long v287;
            long v289;
            long v293;
            long v299;
            long v303;
            long v305;
            long v306;
            long v308;
            long v314;
            long v320;
            long v321;
            long v325;
            long v326;
            long v332;
            long v333;
            long v337;
            long v340;
            long v347;
            long v349;
            long v355;
            long v356;
            long v361;
            long v363;
            long v366;
            long v368;
            long v374;
            int v380;
            long v389;
            long v391;
            long v398;
            long v403;
            long v412;
            long v414;
            long v421;
            long v423;
            long v425;
            long v431;
            long v433;
            long v435;
            long v439;
            long v442;
            long v444;
            long v446;
            long v448;
            long v454;
            long v459;
            long v461;
            long v463;
            long v466;
            long v468;
            long v471;
            long v474;
            long v475;
            long v476;
            long v477;
            long v478;
            long v479;
            long v480;
            long v482;

        v10 = CEp.a ^ 0x6F1AECCD55E3;
        v475.m256i_i64[1] = 0x75C2A502A89B;
        v475.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(91391, v477))) == 0) {
            v63 = Object.lookup();
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v74 = MethodType.methodType();
            v478 = v63.findStatic();
            return false;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v63;
            v90[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v90[2] = v88;
            v477 = InternalUtil.invokeMethodHandle();
            v477 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v477);
            v477 = sub_46EF4360ED20(a1, 91391, v96);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v475.m256i_i64[0] = v22;
        if ((arg0 | v22) == 0) {
            return false;
        }
        if (arg0 != 0) {
            v474 = arg0._d();
            if (v474 == 0) {
                return false;
            }
            v475.m256i_i64[0] = v10;
            if (((int)(NativeSupport.raw(91394, v477))) != 0) {
                // label LABEL_22:
                v26 = env;
                if (Object.class == 0) {
                    v250 = NativeSupport.raw(a1);
                    // goto LABEL_263;
                }
                v27 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_262;
                }
                if (Long.class == 0) {
                    // goto LABEL_262;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_262;
                }
                v33 = Long.valueOf();
                v27[0] = v33;
                v34 = Long.valueOf();
                v27[1] = v34;
                if (InternalUtil.class == 0) {
                    // goto LABEL_262;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_262;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_262;
                }
                v38 = InternalUtil.invokeSpread();
                v475.m256i_i64[0] = arg0;
                if (v475.m256i_i64[0] != 0) {
                    v475.m256i_i64[0] = v475.m256i_i64[0].Jy();
                    v475.m256i_i64[1] = v22;
                    if (v22 != 0) {
                        // label LABEL_38:
                        if (CEb.class == 0) {
                            // goto LABEL_42;
                        }
                        if (CEb.class == 0) {
                            // goto LABEL_42;
                        }
                        v43 = env;
                        v475.m256i_i64[1] = NativeSupport.raw(a1, CEb.class, CEb.a);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_42;
                        }
                        if (dh.class == 0) {
                            // goto LABEL_42;
                        }
                        if (self.w == 0) {
                            // goto LABEL_42;
                        }
                        if (v38 != 0) {
                            v474 = v38.w(v475);
                            if ((v22 != 0) || (((int)v474) == 0)) {
                                return false;
                            }
                            v475.m256i_i64[0] = CEp.a ^ 0x1AD849CFFD78;
                            v475.m256i_i64[1] = arg0;
                            v475.m256i_i32[4] = 2;
                            if (Object.class == 0) {
                                // goto LABEL_302;
                            }
                            v475.m256i_i64[2] = new Object[v475.m256i_u32[4]];
                            if (v475.m256i_i64[2] == 0) {
                                // goto LABEL_302;
                            }
                            *(v475.m256i_u64[2]) = *(v475.m256i_u64[1]);
                            v380 = *(v475.m256i_u64[2]);
                            v475.m256i_i64[1] = v475.m256i_i64[3];
                            v475.m256i_i64[2] = v475.m256i_i64[3];
                            v476 = 1;
                            v475.m256i_i64[3] = v476;
                            if (v475.m256i_i64[1] == 0) {
                                // label LABEL_421:
                                v423 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_302;
                                v321 = NativeSupport.raw(a1);
                                // label LABEL_385:
                                v47 = env;
                                if ((NativeSupport.raw(a1, v321, Pl.class)) != 0) {
                                    // label LABEL_388:
                                    v475.m256i_i64[0] = 0xB6CEC4EA758C68C1;
                                    v475.m256i_i64[1] = v10;
                                    if (((int)(NativeSupport.raw(91408, v477))) != 0) {
                                        // label LABEL_182:
                                        v202 = new Object[3];
                                        v202[0] = v321;
                                        v207 = Long.valueOf();
                                        v202[1] = v207;
                                        v208 = Long.valueOf();
                                        v202[2] = v208;
                                        v212 = InternalUtil.invokeSpread();
                                        if (v212 == 0) {
                                            return false;
                                        }
                                        v213 = env;
                                        // label LABEL_453:
                                        NativeSupport.raw(a1);
                                        return false;
                                    }
                                    v389 = Object.lookup();
                                    return false;
                                    v391 = new Class[3];
                                    v391[0] = MethodHandles.Lookup.class;
                                    v391[1] = String.class;
                                    v391[2] = MethodType.class;
                                    v398 = MethodType.methodType();
                                    return false;
                                    v389.findStatic();
                                    return false;
                                    v403 = new Class[3];
                                    v403[0] = Object.class;
                                    v403[1] = Long.TYPE;
                                    v403[2] = Long.TYPE;
                                    v412 = MethodType.methodType();
                                    v414 = new Object[3];
                                    v414[0] = v389;
                                    v414[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                                    v414[2] = v412;
                                    v477 = InternalUtil.invokeMethodHandle();
                                    v477 = InternalUtil.spreadOf();
                                    v247 = NewGlobalRef(v477);
                                    // label LABEL_221:
                                    v477 = sub_46EF4360ED20(a1, 91408, v247);
                                    // goto LABEL_182;
                                }
                                // label LABEL_452:
                                v213 = env;
                                // goto LABEL_453;
                                // label LABEL_451:
                                NativeSupport.raw(a1);
                                // goto LABEL_452;
                            }
                            *((v380) + 1)[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_302;
                            }
                            *(v475.m256i_u64[1]) = *v475.m256i_i8;
                            v475.m256i_i64[0] = v475.m256i_i64[2];
                            *(v475.m256i_u64[2]) = *(v475.m256i_u64[1]);
                            v475.m256i_i64[1] = v475.m256i_i64[3];
                            if (Long.class == 0) {
                                // goto LABEL_302;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_302;
                            }
                            v49 = env;
                            v475.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v475.m256i_u64[2]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_302;
                            }
                            v475.m256i_i32[6] = 0;
                            v475.m256i_i64[2] = v475.m256i_i64[3];
                            v475.m256i_i64[3] = v475.m256i_i64[2];
                            v475.m256i_i64[1][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_302;
                            }
                            if (CEp.class == 0) {
                                // goto LABEL_302;
                            }
                            if (self.I == 0) {
                                // goto LABEL_302;
                            }
                            if (v212 != 0) {
                                v474 = v212.I(v475);
                                return false;
                                // goto LABEL_302;
                            }
                            // goto LABEL_421;
                            // label LABEL_384:
                            v321 = NativeSupport.raw(a1);
                            // goto LABEL_385;
                            // goto LABEL_42;
                        }
                        v43 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_42:
                        v44 = NativeSupport.exceptionOccurred();
                        // goto LABEL_43;
                        v44 = NativeSupport.raw(a1);
                        // label LABEL_43:
                        v47 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_451;
                        }
                        if ((NativeSupport.raw(a1, v44, Pl.class)) == 0) {
                            // goto LABEL_452;
                        }
                        v475.m256i_i64[0] = 0xB6CEC4EA758C68C1;
                        v475.m256i_i64[1] = v10;
                        if (((int)(NativeSupport.raw(91405, v477))) != 0) {
                            // goto LABEL_46;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_302;
                        }
                        if (lookup == 0) {
                            // goto LABEL_302;
                        }
                        v320 = Object.lookup();
                        // goto LABEL_302;
                        v49 = env;
                        if (Class.class == 0) {
                            // goto LABEL_384;
                        }
                        v340 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v49 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v340, 0, MethodHandles.Lookup.class);
                        v49 = env;
                        if (String.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v340, 1, String.class);
                        v49 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_384;
                        }
                        NativeSupport.raw(a1, v340, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_302;
                        }
                        v347 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_302;
                        }
                        // goto LABEL_302;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_302;
                        }
                        v349 = env;
                        if (self.findStatic == 0) {
                            v321 = NativeSupport.raw(a1);
                            // goto LABEL_385;
                        }
                        v468 = NativeSupport.raw(a1, aBxes);
                        v320.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_302;
                        }
                        v355 = env;
                        v356 = NativeSupport.raw(a1, 3, Class.class, 0, v468, v347);
                        v355 = env;
                        NativeSupport.raw(a1, v356, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_355;
                        }
                        v361 = env;
                        if (Long.TYPE == 0) {
                            v374 = NativeSupport.raw(a1);
                            // label LABEL_457:
                            if ((v374 instanceof Pl) != 0) {
                                // goto LABEL_388;
                            }
                            // label LABEL_459:
                            v213 = env;
                            // goto LABEL_453;
                        }
                        v363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v356[1] = v363;
                        v356[2] = Long.TYPE;
                        // label LABEL_355:
                        // goto LABEL_457;
                        v355 = env;
                        v368 = NativeSupport.raw(a1, 3, Object.class, 0, v356);
                        v368[0] = v320;
                        v368[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                        v368[2] = v366;
                        v477 = InternalUtil.invokeMethodHandle();
                        v477 = InternalUtil.spreadOf();
                        v459 = NewGlobalRef(v477);
                        v477 = sub_46EF4360ED20(a1, 91405, v459);
                        // label LABEL_46:
                        v49 = env;
                        if (Object.class == 0) {
                            // goto LABEL_384;
                        }
                        v50 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v50[0] = v374;
                        if (Long.class == 0) {
                            // goto LABEL_302;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_302;
                        }
                        v56 = Long.valueOf();
                        v50[1] = v56;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_302;
                        }
                        v57 = Long.valueOf();
                        v50[2] = v57;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_302;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_302;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_302;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_302;
                        }
                        v61 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_302;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_302;
                        }
                        if (v61 == 0) {
                            // goto LABEL_421;
                        }
                        Throw();
                        // label LABEL_302:
                        v321 = NativeSupport.exceptionOccurred();
                        // goto LABEL_385;
                        // goto LABEL_355;
                        v374 = NativeSupport.raw(a1);
                        // goto LABEL_457;
                        // goto LABEL_356;
                    }
                    v100 = NativeSupport.exceptionOccurred();
                    v122 = env;
                    if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
                        if ((v100 instanceof Pl) == 0) {
                            // goto LABEL_452;
                        }
                        // goto LABEL_180;
                    }
                    // goto LABEL_139;
                    // goto LABEL_367;
                    v305 = env;
                    v475.m256i_i64[1] = NativeSupport.raw(a1, v303, InternalUtil.y);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_284;
                    }
                    if (dh.class == 0) {
                        // goto LABEL_284;
                    }
                    if (self.w == 0) {
                        // goto LABEL_284;
                    }
                    if (v61 != 0) {
                        v474 = v61.w(v475);
                        if (((int)v474) == 0) {
                            return false;
                        }
                        v475.m256i_i64[0] = v10;
                        if (((int)(NativeSupport.raw(91401, v477))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_420;
                            }
                            if (lookup == 0) {
                                // goto LABEL_420;
                            }
                            v480 = Object.lookup();
                            // goto LABEL_420;
                            v325 = env;
                            if (Class.class == 0) {
                                // goto LABEL_447;
                            }
                            v425 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v325 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_447;
                            }
                            NativeSupport.raw(a1, v425, 0, MethodHandles.Lookup.class);
                            v325 = env;
                            if (String.class == 0) {
                                // goto LABEL_447;
                            }
                            NativeSupport.raw(a1, v425, 1, String.class);
                            v325 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_447;
                            }
                            NativeSupport.raw(a1, v425, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_420;
                            }
                            v431 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_420;
                            }
                            // goto LABEL_420;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_420;
                            }
                            v433 = env;
                            if (self.findStatic == 0) {
                                v421 = NativeSupport.raw(a1);
                                // goto LABEL_448;
                            }
                            v471 = NativeSupport.raw(a1, aBxes);
                            v479 = v480.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_420;
                            }
                            if (dh.class == 0) {
                                // goto LABEL_420;
                            }
                            v325 = env;
                            if (Class.class == 0) {
                                // goto LABEL_447;
                            }
                            v435 = NativeSupport.raw(a1, 2, Class.class, 0, v471, v431);
                            if (Long.class == 0) {
                                // label LABEL_420:
                                v421 = NativeSupport.exceptionOccurred();
                                // label LABEL_448:
                                v47 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_451;
                                }
                                if ((NativeSupport.raw(a1, v421, Pl.class)) == 0) {
                                    // goto LABEL_452;
                                }
                                // goto LABEL_180;
                            }
                            v439 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_463:
                                v421 = NativeSupport.raw(a1);
                                // goto LABEL_448;
                            }
                            v442 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v435[0] = v442;
                            v444 = env;
                            NativeSupport.raw(a1, v435, 1, Long.TYPE);
                            if (MethodType.class == 0) {
                                // goto LABEL_420;
                            }
                            v446 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_420;
                            }
                            v325 = env;
                            if (Object.class == 0) {
                                // label LABEL_447:
                                v421 = NativeSupport.raw(a1);
                                // goto LABEL_448;
                            }
                            v448 = NativeSupport.raw(a1, 3, Object.class, 0, v435);
                            v448[0] = v480;
                            v448[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                            v448[2] = v446;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_420;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_420;
                            }
                            v477 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_420;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_420;
                            }
                            v477 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_420;
                            }
                            v454 = NewGlobalRef(v477);
                            v477 = sub_46EF4360ED20(a1, 91401, v454);
                        }
                        v325 = env;
                        v326 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_420;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_420;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_420;
                        }
                        v332 = Long.valueOf();
                        v326[0] = v332;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_420;
                        }
                        v333 = Long.valueOf();
                        v326[1] = v333;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_420;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_420;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_420;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_420;
                        }
                        v337 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_420;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_420;
                        }
                        v475.m256i_i64[0] = arg0;
                        if (CJA.class == 0) {
                            // goto LABEL_420;
                        }
                        if (self.Jy == 0) {
                            // goto LABEL_420;
                        }
                        if (v475.m256i_i64[0] != 0) {
                            v475.m256i_i64[0] = v475.m256i_i64[0].Jy();
                            // goto LABEL_38;
                            // goto LABEL_420;
                        }
                        v439 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_420;
                        // goto LABEL_463;
                        // goto LABEL_447;
                        // goto LABEL_284;
                    }
                    v305 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_284:
                    v306 = NativeSupport.exceptionOccurred();
                    // goto LABEL_363;
                    v306 = NativeSupport.raw(a1);
                    // label LABEL_363:
                    v122 = env;
                    if ((NativeSupport.raw(a1, v306, Pl.class)) == 0) {
                        if ((v306 instanceof Pl) == 0) {
                            // goto LABEL_452;
                        }
                        // label LABEL_180:
                        // goto LABEL_181;
                    }
                    // goto LABEL_139;
                    // label LABEL_367:
                    NativeSupport.raw(a1);
                    // goto LABEL_368;
                    // goto LABEL_112;
                }
                v289 = env;
                if (NullPointerException.class == 0) {
                    v250 = NativeSupport.raw(a1);
                    // label LABEL_263:
                    v122 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_367;
                    }
                    if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
                        if ((v250 instanceof Pl) == 0) {
                            // goto LABEL_452;
                        }
                        // label LABEL_139:
                        // goto LABEL_140;
                    }
                    // label LABEL_90:
                    v475.m256i_i64[0] = 0xB6CEC4EA758C68C1;
                    v475.m256i_i64[1] = v10;
                    if (((int)(NativeSupport.raw(91396, v477))) != 0) {
                        // goto LABEL_91;
                    }
                    // label LABEL_107:
                    v118 = NativeSupport.exceptionOccurred();
                    // label LABEL_137:
                    v47 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_451;
                    }
                    if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_139;
                    v103 = env;
                    if (Class.class == 0) {
                        // goto LABEL_136;
                    }
                    v125 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v103 = env;
                    // label LABEL_136:
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_137;
                    NativeSupport.raw(a1, v125, 2, v128);
                    if (methodType == 0) {
                        // goto LABEL_107;
                    }
                    v132 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    // goto LABEL_107;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_107;
                    }
                    v134 = env;
                    if (self.findStatic == 0) {
                        v118 = NativeSupport.raw(a1);
                        // goto LABEL_137;
                    }
                    v461 = NativeSupport.raw(a1, aBxes);
                    v117.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_107;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_356;
                    }
                    v140 = env;
                    v141 = NativeSupport.raw(a1, 3, Class.class, 0, v461, v132);
                    v140 = env;
                    NativeSupport.raw(a1, v141, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_135;
                    }
                    v146 = env;
                    if (Long.TYPE == 0) {
                        v152 = NativeSupport.raw(a1);
                        // goto LABEL_276;
                    }
                    v148 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v141[1] = v148;
                    v141[2] = Long.TYPE;
                    // label LABEL_135:
                    // label LABEL_276:
                    if ((v152 instanceof Pl) == 0) {
                        // goto LABEL_459;
                    }
                    // label LABEL_140:
                    v475.m256i_i64[0] = 0xB6CEC4EA758C68C1;
                    v475.m256i_i64[1] = v10;
                    if (((int)(NativeSupport.raw(91399, v477))) != 0) {
                        // goto LABEL_141;
                    }
                    // label LABEL_157:
                    v170 = NativeSupport.exceptionOccurred();
                    // label LABEL_178:
                    v47 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_451;
                    }
                    if ((NativeSupport.raw(a1, v170, Pl.class)) == 0) {
                        // goto LABEL_452;
                    }
                    // goto LABEL_180;
                    v155 = env;
                    if (Class.class == 0) {
                        // goto LABEL_177;
                    }
                    v172 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v155 = env;
                    // label LABEL_177:
                    v170 = NativeSupport.raw(a1);
                    // goto LABEL_178;
                    NativeSupport.raw(a1, v172, 2, v175);
                    if (methodType == 0) {
                        // goto LABEL_157;
                    }
                    v179 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_157;
                    }
                    // goto LABEL_157;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_157;
                    }
                    v181 = env;
                    if (self.findStatic == 0) {
                        v170 = NativeSupport.raw(a1);
                        // goto LABEL_178;
                    }
                    v463 = NativeSupport.raw(a1, aBxes);
                    v169.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_157;
                    }
                    v187 = env;
                    v188 = NativeSupport.raw(a1, 3, Class.class, 0, v463, v179);
                    v187 = env;
                    NativeSupport.raw(a1, v188, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_176;
                    }
                    v193 = env;
                    if (Long.TYPE == 0) {
                        v199 = NativeSupport.raw(a1);
                        // goto LABEL_293;
                    }
                    v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v188[1] = v195;
                    v188[2] = Long.TYPE;
                    // label LABEL_176:
                    // label LABEL_293:
                    if ((v199 instanceof Pl) == 0) {
                        // goto LABEL_459;
                    }
                    // label LABEL_181:
                    v475.m256i_i64[0] = 0xB6CEC4EA758C68C1;
                    v475.m256i_i64[1] = v10;
                    if (((int)(NativeSupport.raw(91403, v477))) != 0) {
                        // goto LABEL_182;
                    }
                    v216 = Object.lookup();
                    return false;
                    v218 = new Class[3];
                    v218[0] = MethodHandles.Lookup.class;
                    v218[1] = String.class;
                    v218[2] = MethodType.class;
                    v225 = MethodType.methodType();
                    return false;
                    v216.findStatic();
                    return false;
                    v230 = new Class[3];
                    v230[0] = Object.class;
                    v230[1] = Long.TYPE;
                    v230[2] = Long.TYPE;
                    v239 = MethodType.methodType();
                    v241 = new Object[3];
                    v241[0] = v216;
                    v241[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v241[2] = v239;
                    v477 = InternalUtil.invokeMethodHandle();
                    v477 = InternalUtil.spreadOf();
                    v247 = NewGlobalRef(v477);
                    // goto LABEL_221;
                    v187 = env;
                    v308 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
                    v308[0] = v169;
                    v308[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v308[2] = v198;
                    v477 = InternalUtil.invokeMethodHandle();
                    v477 = InternalUtil.spreadOf();
                    v314 = NewGlobalRef(v477);
                    v477 = sub_46EF4360ED20(a1, 91399, v314);
                    // label LABEL_141:
                    v155 = env;
                    v156 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v156[0] = v199;
                    v162 = Long.valueOf();
                    v156[1] = v162;
                    v163 = Long.valueOf();
                    v156[2] = v163;
                    v167 = InternalUtil.invokeSpread();
                    if (v167 != 0) {
                        Throw();
                    } else {
                        v287 = env;
                        if (NullPointerException.class == 0) {
                            v170 = NativeSupport.raw(a1);
                            // goto LABEL_178;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_157;
                    // goto LABEL_177;
                    // goto LABEL_176;
                    v199 = NativeSupport.raw(a1);
                    // goto LABEL_293;
                    // label LABEL_356:
                    NativeSupport.exceptionOccurred();
                    // label LABEL_368:
                    // goto LABEL_452;
                    v140 = env;
                    v293 = NativeSupport.raw(a1, 3, Object.class, 0, v141);
                    v293[0] = v117;
                    v293[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v293[2] = v151;
                    v477 = InternalUtil.invokeMethodHandle();
                    v477 = InternalUtil.spreadOf();
                    v299 = NewGlobalRef(v477);
                    v477 = sub_46EF4360ED20(a1, 91396, v299);
                    // label LABEL_91:
                    v103 = env;
                    v104 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v104[0] = v167;
                    v110 = Long.valueOf();
                    v104[1] = v110;
                    v111 = Long.valueOf();
                    v104[2] = v111;
                    v115 = InternalUtil.invokeSpread();
                    if (v115 != 0) {
                        Throw();
                    } else {
                        v284 = env;
                        if (NullPointerException.class == 0) {
                            v118 = NativeSupport.raw(a1);
                            // goto LABEL_137;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_107;
                    // goto LABEL_136;
                    // goto LABEL_135;
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_276;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_262:
                v250 = NativeSupport.exceptionOccurred();
                // goto LABEL_263;
                // label LABEL_112:
                v120 = NativeSupport.exceptionOccurred();
                // goto LABEL_113;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            if (lookup == 0) {
                // goto LABEL_112;
            }
            v480 = Object.lookup();
            // goto LABEL_112;
            v252 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v253 = NativeSupport.raw(a1, 3, Class.class, 0);
            v252 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
            v252 = env;
            if (String.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v253, 1, String.class);
            v252 = env;
            if (MethodType.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v253, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_112;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (CEp.class == 0) {
                // goto LABEL_112;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v263 = env;
            if (self.findStatic != 0) {
                v466 = NativeSupport.raw(a1, aBxes);
                v479 = v480.findStatic();
                // goto LABEL_112;
                v252 = env;
                if (Class.class == 0) {
                    // label LABEL_247:
                    v120 = NativeSupport.raw(a1);
                    // goto LABEL_113;
                }
                v482 = NativeSupport.raw(a1, 2, Class.class, 0, v466, v259);
                if (Long.class == 0) {
                    // goto LABEL_112;
                }
                v269 = env;
                v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v482[0] = v270;
                v482[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_112;
                }
                v274 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v252 = env;
                v276 = NativeSupport.raw(a1, 3, Object.class, 0, v482);
                v276[0] = v480;
                v276[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v276[2] = v274;
                if (InternalUtil.class == 0) {
                    // goto LABEL_112;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_112;
                }
                v477 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_112;
                }
                v477 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v282 = NewGlobalRef(v477);
                v477 = sub_46EF4360ED20(a1, 91394, v282);
                // goto LABEL_22;
                // goto LABEL_247;
                v120 = NativeSupport.raw(a1);
            } else {
                v120 = NativeSupport.raw(a1);
            }
            // label LABEL_113:
            v122 = env;
            if (Pl.class == 0) {
                // goto LABEL_367;
            }
            if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
                if ((v120 instanceof Pl) == 0) {
                    // goto LABEL_452;
                }
                // goto LABEL_139;
            }
            // goto LABEL_90;
        } else {
            v98 = env;
            if (NullPointerException.class == 0) {
                v99 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v99 = NativeSupport.exceptionOccurred();
        // label LABEL_88:
        v47 = env;
        if (Pl.class == 0) {
            // goto LABEL_451;
        }
        if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
            // goto LABEL_452;
        }
        // goto LABEL_90;
    }

    // native EA: 0x46ef370d7930  ((La/CJA;)I)
    // lift confidence: low
    public int E(CJA arg0) {
            int v17;
            long v26;
            long v27;
            long v28;
            long v29;

        v27 = arg0.Sv();
        v28.m256i_i64[0] = arg0;
        v28.m256i_i32[0] = arg0.Wu();
        v28.m256i_i64[1] = arg0;
        v28.m256i_i32[2] = arg0.OF();
        if (self.r != 0) {
            v26 = self.r.w(v27);
            v28.m256i_i64[0] = CEp.a ^ 0x4EA5A8C0CC5D;
            v28.m256i_i64[1] = arg0;
            v28.m256i_i32[4] = 2;
            v28.m256i_i64[2] = new Object[v28.m256i_u32[4]];
            if (v28.m256i_i64[2] == 0) {
                return 0;
            }
            *(v28.m256i_u64[2]) = *(v28.m256i_u64[1]);
            v17 = *(v28.m256i_u64[2]);
            v28.m256i_i64[1] = v28.m256i_i64[3];
            v28.m256i_i64[2] = v28.m256i_i64[3];
            v29 = 1;
            v28.m256i_i64[3] = v29;
            if (v28.m256i_i64[1] != 0) {
                *((v17) + 1)[0] = /*value unresolved*/ null;
                *(v28.m256i_u64[1]) = *v28.m256i_i8;
                v28.m256i_i64[0] = v28.m256i_i64[2];
                *(v28.m256i_u64[2]) = *(v28.m256i_u64[1]);
                v28.m256i_i64[1] = v28.m256i_i64[3];
                v28.m256i_i64[2] = Long.valueOf(v28.m256i_u64[2]);
                v28.m256i_i32[6] = 0;
                v28.m256i_i64[2] = v28.m256i_i64[3];
                v28.m256i_i64[3] = v28.m256i_i64[2];
                v28.m256i_i64[1][0] = /*value unresolved*/ null;
                v27 = self.D(v28);
                v26 = NativeSupport.raw(env, (int)v26, (int)v27);
                return 0;
            }
        }
    }

    // native EA: 0x46ef370d7fb0  (()La/CNI;)
    // lift confidence: high
    public CNI v() {
            return self.G;
    }

    // native EA: 0x46ef370d80b0  (()La/lQ;)
    // lift confidence: high
    public lQ M() {
            return self.r;
    }

    // native EA: 0x46ef370d81b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean U(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x2, ExceptionCheck x167, ExceptionClear x7, ExceptionOccurred x14, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x39, IsInstanceOf x7, NewGlobalRef x15, NewObjectArray x63, NewStringUTF x31, SetObjectArrayElement x191, Throw x2, ThrowNew x3
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef370e1860  (([Ljava/lang/Object;)La/lz;)
    // lift confidence: low
    private lz t(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v45;
            long v46;
            long v52;
            long v54;
            long v61;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v90;
            long v95;
            long v101;
            long v104;
            long v112;
            long v114;
            long v118;
            long v121;
            long v124;
            long v129;
            long v132;
            long v135;
            long v143;
            long v145;
            long v149;
            long v153;
            long v155;
            long v160;
            long v161;
            long v165;
            long v169;
            long v175;
            long v179;
            long v182;
            long v191;
            long v193;
            long v197;
            long v200;
            long v205;
            long v206;
            long v211;
            long v217;
            long v224;
            long v232;
            long v234;
            long v238;
            long v240;
            long v245;
            long v246;
            long v250;
            long v252;
            long v258;
            long v263;
            long v272;
            long v274;
            long v278;
            long v281;
            long v286;
            long v287;
            long v291;
            long v293;
            long v299;
            long v308;
            long v317;
            long v319;
            long v323;
            long v326;
            long v331;
            long v332;
            long v335;
            long v338;
            long v340;
            long v346;
            long v350;
            long v363;
            long v365;
            long v369;
            long v372;
            long v373;
            long v377;
            long v382;
            long v383;
            long v387;
            long v389;
            long v395;
            long v401;
            long v411;
            long v413;
            long v417;
            long v421;
            long v426;
            long v427;
            long v431;
            long v433;
            long v440;
            long v448;
            long v457;
            long v459;
            long v463;
            long v465;
            long v470;
            long v471;
            long v474;
            long v477;
            long v479;
            long v486;
            long v494;
            long v503;
            long v506;
            long v509;
            long v514;
            long v517;
            long v524;
            long v526;
            long v530;
            long v532;
            long v536;
            long v538;
            long v543;
            long v544;
            long v547;
            long v550;
            long v552;
            long v559;
            long v567;
            long v576;
            long v578;
            long v582;
            long v584;
            long v589;
            long v590;
            long v593;
            long v596;
            long v598;
            long v605;
            long v610;
            long v626;
            long v628;
            long v632;
            long v634;
            long v639;
            long v641;
            long v642;
            long v647;
            long v648;
            long v652;
            long v654;
            long v661;
            long v666;
            long v675;
            long v677;
            long v681;
            long v684;
            long v685;
            long v690;
            long v691;
            long v695;
            long v697;
            long v704;
            long v709;
            long v719;
            long v721;
            long v725;
            long v729;
            long v734;
            long v735;
            long v776;
            long v777;
            long v778;
            long v779;
            long v780;
            long v781;

        if (arg0 == 0) {
            // label LABEL_39:
            // goto LABEL_42;
        }
        if (arg0.length <= 0) {
            // goto LABEL_42;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_42:
            // goto LABEL_43;
        }
        if (arg0[0] == 0) {
            // goto LABEL_39;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(91432, v776))) == 0) {
            v52 = Object.lookup();
            return null;
            v54 = new Class[3];
            v54[0] = MethodHandles.Lookup.class;
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v61 = MethodType.methodType();
            v777 = v52.findStatic();
            return null;
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v52;
            v77[1] = "n";
            v77[2] = v75;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91432, v83);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91433, v776))) == 0) {
            v85 = Object.lookup();
            return null;
            v87 = new Class[3];
            v90 = env;
            NativeSupport.raw(a1, v87, 0, MethodHandles.Lookup.class);
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v95 = MethodType.methodType();
            v85.findStatic();
            return null;
            v101 = new Class[3];
            v104 = env;
            NativeSupport.raw(a1, v101, 0, Object.class);
            v101[1] = Long.TYPE;
            v101[2] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v85;
            v114[1] = "\u00c1";
            v114[2] = v112;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v118 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91433, v118);
        }
        v27 = new Object[3];
        v27[0] = v24;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91434, v776))) == 0) {
            v777 = Object.lookup();
            return null;
            v121 = new Class[3];
            v124 = env;
            NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v129 = MethodType.methodType();
            return null;
            v778 = v777.findStatic();
            return null;
            v132 = new Class[3];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, Object.class);
            v132[1] = Long.TYPE;
            v132[2] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v777;
            v145[1] = "\u00c1";
            v145[2] = v143;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91434, v149);
        }
        v40 = new Object[3];
        v40[0] = v37;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v153 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91435, v776))) == 0) {
            v777 = Object.lookup();
            return null;
            v506 = new Class[3];
            v509 = env;
            NativeSupport.raw(a1, v506, 0, MethodHandles.Lookup.class);
            v506[1] = String.class;
            v506[2] = MethodType.class;
            v514 = MethodType.methodType();
            return null;
            v778 = v777.findStatic();
            v517 = new Class[2];
            v517[0] = Long.TYPE;
            v517[1] = Long.TYPE;
            v524 = MethodType.methodType();
            v526 = new Object[3];
            v526[0] = v777;
            v526[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v526[2] = v524;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v530 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91435, v530);
        }
        v155 = new Object[2];
        v160 = Long.valueOf();
        v155[0] = v160;
        v161 = Long.valueOf();
        v155[1] = v161;
        v165 = InternalUtil.invokeSpread();
        if (v165 == 0) {
            // label LABEL_43:
            return null;
        }
        v777 = v165.y();
        if (((int)(NativeSupport.raw(91436, v776))) == 0) {
            v779 = Object.lookup();
            v169 = new Class[3];
            v169[0] = MethodHandles.Lookup.class;
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v175 = MethodType.methodType();
            v778 = v779.findStatic();
            v179 = new Class[3];
            v182 = env;
            NativeSupport.raw(a1, v179, 0, Object.class);
            v179[1] = Long.TYPE;
            v179[2] = Long.TYPE;
            v191 = MethodType.methodType();
            v193 = new Object[3];
            v193[0] = v779;
            v193[1] = "\u00c1";
            v193[2] = v191;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91436, v197);
        }
        v200 = new Object[3];
        v200[0] = v777;
        v205 = Long.valueOf();
        v200[1] = v205;
        v206 = Long.valueOf();
        v200[2] = v206;
        v779 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91437, v776))) == 0) {
            v778 = Object.lookup();
            return null;
            v211 = new Class[3];
            v211[0] = MethodHandles.Lookup.class;
            v211[1] = String.class;
            v211[2] = MethodType.class;
            v217 = MethodType.methodType();
            v778 = v778.findStatic();
            v224 = new Class[2];
            v224[0] = Long.TYPE;
            v224[1] = Long.TYPE;
            v232 = MethodType.methodType();
            v234 = new Object[3];
            v234[0] = v778;
            v234[1] = "n";
            v234[2] = v232;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v238 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91437, v238);
        }
        v240 = new Object[2];
        v245 = Long.valueOf();
        v240[0] = v245;
        v246 = Long.valueOf();
        v240[1] = v246;
        v778 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91438, v776))) == 0) {
            v250 = Object.lookup();
            return null;
            v252 = new Class[3];
            v252[0] = MethodHandles.Lookup.class;
            v252[1] = String.class;
            v252[2] = MethodType.class;
            v258 = MethodType.methodType();
            return null;
            v780 = v250.findStatic();
            return null;
            v263 = new Class[3];
            v263[0] = Object.class;
            v263[1] = Long.TYPE;
            v263[2] = Long.TYPE;
            v272 = MethodType.methodType();
            v274 = new Object[3];
            v274[0] = v250;
            v274[1] = "\u00c1";
            v274[2] = v272;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v278 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91438, v278);
        }
        v281 = new Object[3];
        v281[0] = v778;
        v286 = Long.valueOf();
        v281[1] = v286;
        v287 = Long.valueOf();
        v281[2] = v287;
        v778 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91439, v776))) == 0) {
            v291 = Object.lookup();
            return null;
            v293 = new Class[3];
            v293[0] = MethodHandles.Lookup.class;
            v293[1] = String.class;
            v293[2] = MethodType.class;
            v299 = MethodType.methodType();
            return null;
            v780 = v291.findStatic();
            v308 = new Class[3];
            v308[0] = Object.class;
            v308[1] = Long.TYPE;
            v308[2] = Long.TYPE;
            v317 = MethodType.methodType();
            v319 = new Object[3];
            v319[0] = v291;
            v319[1] = "\u00c1";
            v319[2] = v317;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v323 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91439, v323);
        }
        v326 = new Object[3];
        v326[0] = v778;
        v331 = Long.valueOf();
        v326[1] = v331;
        v332 = Long.valueOf();
        v326[2] = v332;
        v335 = InternalUtil.invokeSpread();
        v335.doubleValue();
        if (((int)(NativeSupport.raw(91441, v776))) == 0) {
            v338 = Object.lookup();
            return null;
            v340 = new Class[3];
            v340[0] = MethodHandles.Lookup.class;
            v340[1] = String.class;
            v340[2] = MethodType.class;
            v346 = MethodType.methodType();
            return null;
            v778 = v338.findStatic();
            return null;
            v350 = new Class[4];
            v350[0] = Object.class;
            v350[1] = Double.TYPE;
            v350[2] = Long.TYPE;
            v350[3] = Long.TYPE;
            v363 = MethodType.methodType();
            v365 = new Object[3];
            v365[0] = v338;
            v365[1] = "\u00c1";
            v365[2] = v363;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v369 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91441, v369);
        }
        v372 = new Object[4];
        v373 = env;
        NativeSupport.raw(a1, v372, 0, v779);
        v377 = Double.valueOf();
        v372[1] = v377;
        v382 = Long.valueOf();
        v372[2] = v382;
        v383 = Long.valueOf();
        v372[3] = v383;
        v778 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91443, v776))) == 0) {
            v387 = Object.lookup();
            return null;
            v389 = new Class[3];
            v389[0] = MethodHandles.Lookup.class;
            v389[1] = String.class;
            v389[2] = MethodType.class;
            v395 = MethodType.methodType();
            return null;
            v780 = v387.findStatic();
            return null;
            v401 = new Class[4];
            v401[0] = Object.class;
            v401[1] = Object.class;
            v401[2] = Long.TYPE;
            v401[3] = Long.TYPE;
            v411 = MethodType.methodType();
            v413 = new Object[3];
            v413[0] = v387;
            v413[1] = "\u00c1";
            v413[2] = v411;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v417 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91443, v417);
        }
        v421 = new Object[4];
        v421[0] = v153;
        v421[1] = v778;
        v426 = Long.valueOf();
        v421[2] = v426;
        v427 = Long.valueOf();
        v421[3] = v427;
        v778 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91444, v776))) == 0) {
            v431 = Object.lookup();
            return null;
            v433 = new Class[3];
            v433[0] = MethodHandles.Lookup.class;
            v433[1] = String.class;
            v433[2] = MethodType.class;
            v440 = MethodType.methodType();
            return null;
            v780 = v431.findStatic();
            v448 = new Class[3];
            v448[0] = Object.class;
            v448[1] = Long.TYPE;
            v448[2] = Long.TYPE;
            v457 = MethodType.methodType();
            v459 = new Object[3];
            v459[0] = v431;
            v459[1] = "\u00d9";
            v459[2] = v457;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v463 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91444, v463);
        }
        v465 = new Object[3];
        v465[0] = v779;
        v470 = Long.valueOf();
        v465[1] = v470;
        v471 = Long.valueOf();
        v465[2] = v471;
        v474 = InternalUtil.invokeSpread();
        v474.doubleValue();
        if (((int)(NativeSupport.raw(91445, v776))) == 0) {
            v477 = Object.lookup();
            return null;
            v479 = new Class[3];
            v479[0] = MethodHandles.Lookup.class;
            v479[1] = String.class;
            v479[2] = MethodType.class;
            v486 = MethodType.methodType();
            return null;
            v780 = v477.findStatic();
            v494 = new Class[3];
            v494[0] = Object.class;
            v494[1] = Long.TYPE;
            v494[2] = Long.TYPE;
            v503 = MethodType.methodType();
            v532 = new Object[3];
            v532[0] = v477;
            v532[1] = "\u00d9";
            v532[2] = v503;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v536 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91445, v536);
        }
        v538 = new Object[3];
        v538[0] = v779;
        v543 = Long.valueOf();
        v538[1] = v543;
        v544 = Long.valueOf();
        v538[2] = v544;
        v547 = InternalUtil.invokeSpread();
        v547.doubleValue();
        if (((int)(NativeSupport.raw(91447, v776))) == 0) {
            v550 = Object.lookup();
            return null;
            v552 = new Class[3];
            v552[0] = MethodHandles.Lookup.class;
            v552[1] = String.class;
            v552[2] = MethodType.class;
            v559 = MethodType.methodType();
            return null;
            v780 = v550.findStatic();
            v567 = new Class[3];
            v567[0] = Object.class;
            v567[1] = Long.TYPE;
            v567[2] = Long.TYPE;
            v576 = MethodType.methodType();
            v578 = new Object[3];
            v578[0] = v550;
            v578[1] = "\u00d9";
            v578[2] = v576;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v582 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91447, v582);
        }
        v584 = new Object[3];
        v584[0] = v779;
        v589 = Long.valueOf();
        v584[1] = v589;
        v590 = Long.valueOf();
        v584[2] = v590;
        v593 = InternalUtil.invokeSpread();
        v593.doubleValue();
        if (((int)(NativeSupport.raw(91449, v776))) == 0) {
            v596 = Object.lookup();
            return null;
            v598 = new Class[3];
            v598[0] = MethodHandles.Lookup.class;
            v598[1] = String.class;
            v598[2] = MethodType.class;
            v605 = MethodType.methodType();
            return null;
            v779 = v596.findStatic();
            return null;
            v610 = new Class[5];
            v610[0] = Double.TYPE;
            v610[1] = Double.TYPE;
            v610[2] = Double.TYPE;
            v610[3] = Long.TYPE;
            v610[4] = Long.TYPE;
            v626 = MethodType.methodType();
            v628 = new Object[3];
            v628[0] = v596;
            v628[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v628[2] = v626;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v632 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91449, v632);
        }
        v634 = new Object[5];
        v639 = Double.valueOf();
        v634[0] = v639;
        v641 = Double.valueOf();
        v634[1] = v641;
        v642 = Double.valueOf();
        v634[2] = v642;
        v647 = Long.valueOf();
        v634[3] = v647;
        v648 = Long.valueOf();
        v634[4] = v648;
        v779 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91451, v776))) == 0) {
            v652 = Object.lookup();
            return null;
            v654 = new Class[3];
            v654[0] = MethodHandles.Lookup.class;
            v654[1] = String.class;
            v654[2] = MethodType.class;
            v661 = MethodType.methodType();
            return null;
            v780 = v652.findStatic();
            return null;
            v666 = new Class[3];
            v666[0] = Object.class;
            v666[1] = Long.TYPE;
            v666[2] = Long.TYPE;
            v675 = MethodType.methodType();
            v677 = new Object[3];
            v677[0] = v652;
            v677[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v677[2] = v675;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v681 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91451, v681);
        }
        v684 = new Object[3];
        v685 = env;
        NativeSupport.raw(a1, v684, 0, v778);
        v690 = Long.valueOf();
        v684[1] = v690;
        v691 = Long.valueOf();
        v684[2] = v691;
        v780 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91453, v776))) == 0) {
            v695 = Object.lookup();
            return null;
            v697 = new Class[3];
            v697[0] = MethodHandles.Lookup.class;
            v697[1] = String.class;
            v697[2] = MethodType.class;
            v704 = MethodType.methodType();
            return null;
            v781 = v695.findStatic();
            return null;
            v709 = new Class[5];
            v709[0] = Object.class;
            v709[1] = Object.class;
            v709[2] = Object.class;
            v709[3] = Long.TYPE;
            v709[4] = Long.TYPE;
            v719 = MethodType.methodType();
            v721 = new Object[3];
            v721[0] = v695;
            v721[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v721[2] = v719;
            v776 = InternalUtil.invokeMethodHandle();
            v776 = InternalUtil.spreadOf();
            v725 = NewGlobalRef(v776);
            v776 = sub_46EF4360ED20(a1, 91453, v725);
        }
        v729 = new Object[5];
        v729[0] = v778;
        v729[1] = v779;
        v729[2] = v780;
        v734 = Long.valueOf();
        v729[3] = v734;
        v735 = Long.valueOf();
        v729[4] = v735;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef370ea670  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean E(Object[] arg0) {
            byte v7;
            long v17;
            long v18;
            byte v24;
            byte v27;
            long v28;
            long v30;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            long v47;
            long v48;
            long v50;
            long v52;
            long v59;
            long v61;
            long v66;
            long v67;
            long v72;
            long v74;
            long v78;
            long v79;
            long v82;
            long v88;
            long v89;
            long v93;
            long v96;
            long v98;
            long v105;
            long v110;
            long v113;
            long v121;
            long v123;
            long v129;
            long v131;
            long v132;
            long v138;
            long v139;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v156;
            long v161;
            long v162;
            long v169;
            long v171;
            long v175;
            long v179;
            long v181;
            long v184;
            long v186;
            long v192;
            long v194;
            long v197;
            long v203;
            long v204;
            long v208;
            long v211;
            long v213;
            long v219;
            long v220;
            long v224;
            long v226;
            long v227;
            long v229;
            long v231;
            long v234;
            long v238;
            long v243;
            long v248;
            long v252;
            long v254;
            long v260;
            long v262;
            long v268;
            long v271;
            long v273;
            long v280;
            long v282;
            long v286;
            long v291;
            long v292;
            long v296;
            long v298;
            long v304;
            long v306;
            long v312;
            long v313;
            long v315;
            long v317;
            long v319;
            long v320;
            long v322;
            long v324;
            long v327;
            long v330;
            long v335;
            long v340;
            long v343;
            long v345;
            long v351;
            byte v354;
            long v355;
            long v356;
            long v361;
            long v364;
            long v366;
            long v368;
            long v370;
            long v371;

        if (arg0 == 0) {
            // goto LABEL_83;
        }
        if (arg0.length <= 0) {
            // goto LABEL_84;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_84;
        }
        if (arg0[0] == 0) {
            // label LABEL_83:
            // label LABEL_84:
            return false;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_14;
        }
        v17 = env;
        if (CJA.class == 0) {
            // goto LABEL_28;
        }
        v24 = NativeSupport.raw(a1, arg0[1], CJA.class);
        if (v24 == 0) {
            // goto LABEL_14;
        }
        if (CJA.class == 0) {
            // goto LABEL_16;
        }
        if (self.wM == 0) {
            // goto LABEL_16;
        }
        if (arg0[1] == 0) {
            // label LABEL_14:
            v17 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_16:
            v18 = NativeSupport.exceptionOccurred();
            // goto LABEL_29;
            // label LABEL_28:
            v18 = NativeSupport.raw(a1);
            // label LABEL_29:
            v30 = env;
            if ((NativeSupport.raw(a1, v18, Pl.class)) == 0) {
                // goto LABEL_88;
            }
            // goto LABEL_31;
            // label LABEL_87:
            NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        v27 = arg0[1].wM();
        if (v27 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(91454, v370))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            if (lookup == 0) {
                // goto LABEL_133;
            }
            v149 = Object.lookup();
            // goto LABEL_133;
            v161 = env;
            if (Class.class == 0) {
                // goto LABEL_231;
            }
            v162 = NativeSupport.raw(a1, 3, Class.class, 0);
            v161 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
            v161 = env;
            if (String.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v162, 1, String.class);
            v161 = env;
            if (MethodType.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v162, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_133;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v171 = env;
            if (self.findStatic == 0) {
                // goto LABEL_232;
            }
            v361 = NativeSupport.raw(a1, aBxes);
            v371 = v149.findStatic();
            // goto LABEL_133;
            v161 = env;
            if (Class.class == 0) {
                // goto LABEL_231;
            }
            v175 = NativeSupport.raw(a1, 2, Class.class, 0, v361, v169);
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            v179 = env;
            if (Long.TYPE == 0) {
                // label LABEL_242:
                v147 = NativeSupport.raw(a1);
                // label LABEL_134:
                v151 = env;
                if ((NativeSupport.raw(a1, v147, Pl.class)) != 0) {
                    // goto LABEL_31;
                }
                // label LABEL_136:
                if ((v147 instanceof Pl) != 0) {
                    // goto LABEL_71;
                }
                // label LABEL_88:
                Throw(v147);
                return false;
                // goto LABEL_321;
            }
            v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v175[0] = v181;
            v175[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_133;
            }
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v161 = env;
            if (Object.class == 0) {
                // goto LABEL_231;
            }
            v186 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
            v186[0] = v149;
            v186[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v186[2] = v184;
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_133;
            }
            v370 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_133;
            }
            v370 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v192 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 91454, v192);
        }
        v131 = env;
        if (Object.class != 0) {
            v132 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_133;
            }
            v138 = Long.valueOf();
            v132[0] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v139 = Long.valueOf();
            v132[1] = v139;
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_133;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_133;
            }
            v143 = InternalUtil.invokeSpread();
            v145 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_129:
                v147 = NativeSupport.raw(a1);
                // goto LABEL_134;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_133;
            }
            if (((int)(NativeSupport.raw(91455, v370))) != 0) {
                // goto LABEL_179;
            }
            // label LABEL_133:
            v147 = NativeSupport.exceptionOccurred();
            // goto LABEL_134;
            v161 = env;
            if (Class.class == 0) {
                // goto LABEL_231;
            }
            v231 = NativeSupport.raw(a1, 3, Class.class, 0);
            v161 = env;
            // label LABEL_231:
            v147 = NativeSupport.raw(a1);
            // goto LABEL_134;
            NativeSupport.raw(a1, v231, 2, v234);
            if (methodType == 0) {
                // goto LABEL_133;
            }
            v238 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v171 = env;
            v364 = NativeSupport.raw(a1, aBxes);
            v229.findStatic();
            // goto LABEL_133;
            v161 = env;
            if (Class.class == 0) {
                // goto LABEL_231;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0, v364, v238);
            v161 = env;
            if (Object.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v243, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            v179 = env;
            v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v243[1] = v248;
            v243[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_133;
            }
            v252 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v161 = env;
            v254 = NativeSupport.raw(a1, 3, Object.class, 0, v243);
            v254[0] = v229;
            v254[1] = "\u00c1";
            v254[2] = v252;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v260 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 91455, v260);
            // label LABEL_179:
            v161 = env;
            v197 = NativeSupport.raw(a1, 3, Object.class, 0, v132);
            v197[0] = v143;
            v203 = Long.valueOf();
            v197[1] = v203;
            v204 = Long.valueOf();
            v197[2] = v204;
            v208 = InternalUtil.invokeSpread();
            v145 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (((int)(NativeSupport.raw(91456, v370))) != 0) {
                    // goto LABEL_191;
                }
                if (lookup == 0) {
                    // goto LABEL_246;
                }
                v271 = Object.lookup();
                // goto LABEL_246;
                v211 = env;
                if (Class.class == 0) {
                    // goto LABEL_312;
                }
                v273 = NativeSupport.raw(a1, 3, Class.class, 0);
                v211 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_312;
                }
                NativeSupport.raw(a1, v273, 0, MethodHandles.Lookup.class);
                v211 = env;
                if (String.class == 0) {
                    // goto LABEL_312;
                }
                NativeSupport.raw(a1, v273, 1, String.class);
                v211 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_312;
                }
                NativeSupport.raw(a1, v273, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_246;
                }
                v280 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                // goto LABEL_246;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_246;
                }
                v282 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_316;
                }
                v366 = NativeSupport.raw(a1, aBxes);
                v271.findStatic();
                // goto LABEL_246;
                v211 = env;
                if (Class.class == 0) {
                    // goto LABEL_312;
                }
                v286 = NativeSupport.raw(a1, 3, Class.class, 0, v366, v280);
                v211 = env;
                if (Object.class == 0) {
                    // goto LABEL_312;
                }
                NativeSupport.raw(a1, v286, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_246;
                }
                v291 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_322:
                    v227 = NativeSupport.raw(a1);
                    // label LABEL_313:
                    v151 = env;
                    if ((NativeSupport.raw(a1, v227, Pl.class)) != 0) {
                        // goto LABEL_31;
                    }
                    // goto LABEL_136;
                    // label LABEL_321:
                    NativeSupport.raw(a1);
                    // goto LABEL_88;
                }
                v292 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v286[1] = v292;
                v286[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_246;
                }
                v296 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                v211 = env;
                if (Object.class == 0) {
                    // goto LABEL_312;
                }
                v298 = NativeSupport.raw(a1, 3, Object.class, 0, v286);
                v298[0] = v271;
                v298[1] = "\u00c1";
                v298[2] = v296;
                if (InternalUtil.class == 0) {
                    // goto LABEL_246;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_246;
                }
                v370 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_246;
                }
                v370 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                v304 = NewGlobalRef(v370);
                v370 = sub_46EF4360ED20(a1, 91456, v304);
                // label LABEL_191:
                v211 = env;
                if (Object.class == 0) {
                    // goto LABEL_312;
                }
                v213 = NativeSupport.raw(a1, 3, Object.class, 0, v197);
                v213[0] = v208;
                if (Long.class == 0) {
                    // goto LABEL_246;
                }
                if (Long.class == 0) {
                    // goto LABEL_246;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_246;
                }
                v219 = Long.valueOf();
                v213[1] = v219;
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                v220 = Long.valueOf();
                v213[2] = v220;
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_246;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_246;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_246;
                }
                v224 = InternalUtil.invokeSpread();
                v226 = env;
                if (NativeSupport.hasException()) {
                    v227 = NativeSupport.raw(a1);
                    // goto LABEL_313;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_246;
                }
                if (((int)(NativeSupport.raw(91457, v370))) != 0) {
                    // goto LABEL_274;
                }
                // label LABEL_246:
                v227 = NativeSupport.exceptionOccurred();
                // goto LABEL_313;
                v211 = env;
                if (Class.class == 0) {
                    // goto LABEL_312;
                }
                v324 = NativeSupport.raw(a1, 3, Class.class, 0);
                v211 = env;
                // label LABEL_312:
                v227 = NativeSupport.raw(a1);
                // goto LABEL_313;
                NativeSupport.raw(a1, v324, 2, v327);
                if (methodType == 0) {
                    // goto LABEL_246;
                }
                v330 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                // goto LABEL_246;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_246;
                }
                v282 = env;
                v368 = NativeSupport.raw(a1, aBxes);
                v371 = v322.findStatic();
                // goto LABEL_246;
                v211 = env;
                if (Class.class == 0) {
                    // goto LABEL_312;
                }
                v335 = NativeSupport.raw(a1, 2, Class.class, 0, v368, v330);
                if (Long.class == 0) {
                    // goto LABEL_246;
                }
                v291 = env;
                v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v335[0] = v340;
                v335[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_246;
                }
                v343 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                v211 = env;
                v345 = NativeSupport.raw(a1, 3, Object.class, 0, v335);
                v345[0] = v322;
                v345[1] = "n";
                v345[2] = v343;
                v370 = InternalUtil.invokeMethodHandle();
                v370 = InternalUtil.spreadOf();
                v351 = NewGlobalRef(v370);
                v370 = sub_46EF4360ED20(a1, 91457, v351);
                // label LABEL_274:
                v211 = env;
                v306 = NativeSupport.raw(a1, 2, Object.class, 0, v213);
                if (Long.class == 0) {
                    // goto LABEL_317;
                }
                if (Long.class == 0) {
                    // goto LABEL_317;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_317;
                }
                v312 = Long.valueOf();
                v306[0] = v312;
                if (NativeSupport.hasException()) {
                    // goto LABEL_317;
                }
                v313 = Long.valueOf();
                v306[1] = v313;
                v317 = v315.method();
                v319 = env;
                if (NativeSupport.hasException()) {
                    v320 = NativeSupport.raw(a1);
                } else {
                    v354 = NativeSupport.raw(a1);
                    v355 = env;
                    if (v354 == 0) {
                        NativeSupport.raw(a1, v224, v317);
                        return false;
                    }
                    v320 = NativeSupport.raw(a1);
                }
                v151 = env;
                if ((NativeSupport.raw(a1, v320, Pl.class)) != 0) {
                    // goto LABEL_31;
                }
                // goto LABEL_136;
                // goto LABEL_321;
                // goto LABEL_312;
                // goto LABEL_246;
                // goto LABEL_312;
                // goto LABEL_322;
                // label LABEL_316:
                v227 = NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            // goto LABEL_133;
            // goto LABEL_231;
            // goto LABEL_133;
            // goto LABEL_231;
            // goto LABEL_242;
            // label LABEL_232:
            v147 = NativeSupport.raw(a1);
            // goto LABEL_134;
            v153 = NativeSupport.exceptionOccurred();
        } else {
            v153 = NativeSupport.raw(a1);
        }
        v151 = env;
        if ((NativeSupport.raw(a1, v153, Pl.class)) == 0) {
            v156 = env;
            // goto LABEL_143;
        }
        // goto LABEL_31;
        // goto LABEL_321;
        v28 = NativeSupport.exceptionOccurred();
        v30 = env;
        if (Pl.class == 0) {
            // goto LABEL_87;
        }
        if ((NativeSupport.raw(a1, v28, Pl.class)) == 0) {
            // goto LABEL_88;
        }
        // label LABEL_31:
        if (((int)(NativeSupport.raw(91459, v370))) != 0) {
            // goto LABEL_32;
        }
        if (Object.class == 0) {
            // goto LABEL_46;
        }
        if (lookup == 0) {
            // goto LABEL_46;
        }
        v50 = Object.lookup();
        // goto LABEL_46;
        v33 = env;
        if (Class.class == 0) {
            // goto LABEL_68;
        }
        v52 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_68;
        }
        NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
        v33 = env;
        if (String.class == 0) {
            // goto LABEL_68;
        }
        NativeSupport.raw(a1, v52, 1, String.class);
        v33 = env;
        if (MethodType.class == 0) {
            // goto LABEL_68;
        }
        NativeSupport.raw(a1, v52, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_46;
        }
        v59 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        // goto LABEL_46;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_46;
        }
        v61 = env;
        if (self.findStatic == 0) {
            v48 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        v356 = NativeSupport.raw(a1, aBxes);
        v50.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_46:
            v48 = NativeSupport.exceptionOccurred();
            // goto LABEL_69;
        }
        if (Pl.class == 0) {
            v93 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
        }
        v66 = env;
        if (Class.class == 0) {
            // goto LABEL_240;
        }
        v67 = NativeSupport.raw(a1, 3, Class.class, 0, v356, v59);
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_240;
        }
        NativeSupport.raw(a1, v67, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_67;
        }
        v72 = env;
        if (Long.TYPE == 0) {
            v79 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        v74 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v67[1] = v74;
        v67[2] = Long.TYPE;
        // label LABEL_67:
        // label LABEL_241:
        v156 = env;
        // label LABEL_143:
        if ((NativeSupport.raw(a1, v79, Pl.class)) != 0) {
            // goto LABEL_71;
        }
        // goto LABEL_88;
        v66 = env;
        if (Object.class == 0) {
            // label LABEL_240:
            v79 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        v262 = NativeSupport.raw(a1, 3, Object.class, 0, v67);
        v262[0] = v50;
        v262[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
        v262[2] = v78;
        if (InternalUtil.class == 0) {
            // goto LABEL_67;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_67;
        }
        v370 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_67;
        }
        v370 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        v268 = NewGlobalRef(v370);
        v370 = sub_46EF4360ED20(a1, 91459, v268);
        // label LABEL_32:
        v33 = env;
        if (Object.class == 0) {
            // label LABEL_68:
            v48 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        v34 = NativeSupport.raw(a1, 3, Object.class, 0);
        v34[0] = v79;
        if (Long.class == 0) {
            // goto LABEL_46;
        }
        if (Long.class == 0) {
            // goto LABEL_46;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_46;
        }
        v40 = Long.valueOf();
        v34[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        v41 = Long.valueOf();
        v34[2] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_46;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_46;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_46;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_46;
        }
        v45 = InternalUtil.invokeSpread();
        v47 = env;
        if (NativeSupport.hasException()) {
            v48 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_46;
        }
        if (v45 != 0) {
            Throw(v45);
            // goto LABEL_46;
        }
        v194 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_46;
        v48 = NativeSupport.raw(a1);
        // label LABEL_69:
        v30 = env;
        if (Pl.class == 0) {
            // goto LABEL_87;
        }
        if ((NativeSupport.raw(a1, v48, Pl.class)) == 0) {
            // goto LABEL_88;
        }
        // label LABEL_71:
        if (((int)(NativeSupport.raw(91462, v370))) == 0) {
            v96 = Object.lookup();
            return false;
            v98 = new Class[3];
            v98[0] = MethodHandles.Lookup.class;
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v105 = MethodType.methodType();
            return false;
            v96.findStatic();
            return false;
            v110 = new Class[3];
            v113 = env;
            NativeSupport.raw(a1, v110, 0, Object.class);
            v110[1] = Long.TYPE;
            v110[2] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v96;
            v123[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v123[2] = v121;
            v370 = InternalUtil.invokeMethodHandle();
            v370 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v370);
            v370 = sub_46EF4360ED20(a1, 91462, v129);
        }
        v82 = new Object[3];
        v82[0] = v48;
        v88 = Long.valueOf();
        v82[1] = v88;
        v89 = Long.valueOf();
        v82[2] = v89;
        v93 = InternalUtil.invokeSpread();
        if (v93 != 0) {
            // label LABEL_82:
            Throw(v93);
            return false;
        }
        // goto LABEL_83;
    }

    // native EA: 0x46ef370ee1c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean f(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v40;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v87;
            long v89;
            long v93;
            long v97;
            long v100;
            long v103;
            long v105;
            long v111;
            long v114;
            long v120;
            long v121;
            long v125;
            long v128;
            long v130;
            long v133;
            long v136;
            long v144;
            long v150;
            long v154;
            long v156;
            long v162;
            long v165;
            long v167;
            long v173;
            long v174;
            long v178;
            long v179;
            long v184;
            long v186;
            long v193;
            long v198;
            long v201;
            long v209;
            long v211;
            long v217;
            long v221;
            long v227;
            long v228;
            long v229;

        if (arg0 == 0) {
            // goto LABEL_150;
        }
        if (arg0.length <= 0) {
            // goto LABEL_151;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_151;
        }
        if (arg0[0] == 0) {
            // label LABEL_150:
            // label LABEL_151:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(91463, v227))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v228 = v45.findStatic();
            return false;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v70[2] = v68;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 91463, v76);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91464, v227))) != 0) {
            // goto LABEL_23;
        }
        if (Object.class == 0) {
            // goto LABEL_65;
        }
        if (lookup == 0) {
            // goto LABEL_65;
        }
        v78 = Object.lookup();
        // goto LABEL_65;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v80 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
        v25 = env;
        if (String.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v80, 1, String.class);
        v25 = env;
        if (MethodType.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v80, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_65;
        }
        v87 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        // goto LABEL_65;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_65;
        }
        v89 = env;
        if (self.findStatic == 0) {
            // goto LABEL_185;
        }
        v221 = NativeSupport.raw(a1, aBxes);
        v228 = v78.findStatic();
        // goto LABEL_65;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v93 = NativeSupport.raw(a1, 2, Class.class, 0, v221, v87, MethodHandles.Lookup.class, v227);
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        v97 = env;
        v100 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v93[0] = v100;
        v93[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_65;
        }
        v103 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v105 = NativeSupport.raw(a1, 3, Object.class, 0, v93);
        v105[0] = v78;
        v105[1] = "n";
        v105[2] = v103;
        if (InternalUtil.class == 0) {
            // goto LABEL_65;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_65;
        }
        v227 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_65;
        }
        v227 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v111 = NewGlobalRef(v227);
        v227 = sub_46EF4360ED20(a1, 91464, v111);
        // label LABEL_23:
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v26 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_65;
        }
        v32 = Long.valueOf();
        v26[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v33 = Long.valueOf();
        v26[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_65;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_65;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_65;
        }
        v37 = InternalUtil.invokeSpread();
        v39 = env;
        if (NativeSupport.hasException()) {
            v40 = NativeSupport.raw(a1);
            // goto LABEL_136;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_65;
        }
        if (((int)(NativeSupport.raw(91466, v227))) != 0) {
            // label LABEL_92:
            v25 = env;
            v114 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
            v114[0] = v37;
            v120 = Long.valueOf();
            v114[1] = v120;
            v121 = Long.valueOf();
            v114[2] = v121;
            v125 = InternalUtil.invokeSpread();
            v125.intValue();
            return false;
            // goto LABEL_65;
            // goto LABEL_135;
        }
        // label LABEL_65:
        v40 = NativeSupport.exceptionOccurred();
        // goto LABEL_136;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v130 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        // label LABEL_135:
        v40 = NativeSupport.raw(a1);
        // goto LABEL_136;
        NativeSupport.raw(a1, v130, 2, v133);
        if (methodType == 0) {
            // goto LABEL_65;
        }
        v136 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        // goto LABEL_65;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_65;
        }
        v89 = env;
        NativeSupport.raw(a1, aBxes);
        v128.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (Integer.class == 0) {
            // goto LABEL_65;
        }
        v97 = env;
        v229 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v144 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v144, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_65;
        }
        v97 = env;
        v150 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v150;
        v144[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_65;
        }
        v154 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        v25 = env;
        v156 = NativeSupport.raw(a1, 3, Object.class, 0, v144, v136);
        v156[0] = v128;
        v156[1] = "\u00c1";
        v156[2] = v154;
        v227 = InternalUtil.invokeMethodHandle();
        v227 = InternalUtil.spreadOf();
        v162 = NewGlobalRef(v227);
        v227 = sub_46EF4360ED20(a1, 91466, v162);
        // goto LABEL_92;
        // goto LABEL_65;
        // goto LABEL_135;
        // goto LABEL_186;
        // label LABEL_185:
        v40 = NativeSupport.raw(a1);
        // goto LABEL_136;
        // label LABEL_186:
        v40 = NativeSupport.raw(a1);
        // label LABEL_136:
        v165 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_155;
        }
        if ((NativeSupport.raw(a1, v40, Pl.class)) == 0) {
            // label LABEL_155:
            v179 = env;
            // goto LABEL_156;
        }
        if (((int)(NativeSupport.raw(91467, v227))) == 0) {
            v184 = Object.lookup();
            return false;
            v186 = new Class[3];
            v186[0] = MethodHandles.Lookup.class;
            v186[1] = String.class;
            v186[2] = MethodType.class;
            v193 = MethodType.methodType();
            return false;
            v184.findStatic();
            return false;
            v198 = new Class[3];
            v201 = env;
            NativeSupport.raw(a1, v198, 0, Object.class);
            v198[1] = Long.TYPE;
            v198[2] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v184;
            v211[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v211[2] = v209;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 91467, v217);
        }
        v167 = new Object[3];
        v167[0] = v40;
        v173 = Long.valueOf();
        v167[1] = v173;
        v174 = Long.valueOf();
        v167[2] = v174;
        v178 = InternalUtil.invokeSpread();
        if (v178 != 0) {
            v179 = env;
            // label LABEL_156:
            NativeSupport.raw(a1, v178);
            return false;
        }
        // goto LABEL_150;
    }

    // native EA: 0x46ef370f06b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean I(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v43;
            long v45;
            long v48;
            long v54;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            int v76;
            long v80;
            int v84;
            long v88;
            long v93;
            long v94;
            long v97;
            long v100;
            long v101;
            long v107;
            long v108;
            long v112;
            long v114;
            long v115;
            long v117;
            long v120;
            long v124;
            long v126;
            long v132;
            long v133;
            long v138;
            long v140;
            long v143;
            long v144;
            long v146;
            long v148;
            long v153;
            long v154;
            long v158;
            long v159;
            long v163;
            long v165;
            long v172;
            long v177;
            long v186;
            long v188;
            long v194;
            long v198;
            long v200;
            long v201;
            long v206;
            long v207;
            long v213;
            long v214;
            long v218;
            long v220;
            long v221;
            long v224;
            long v231;
            long v233;
            long v239;
            long v240;
            long v245;
            long v247;
            long v250;
            long v252;
            long v258;
            long v261;
            long v263;
            long v270;
            long v275;
            long v284;
            long v286;
            long v293;
            long v299;
            long v303;
            long v306;
            long v309;
            long v312;
            long v316;
            long v317;
            long v318;
            long v319;
            long v321;

        v317.m256i_i64[0] = arg0;
        v317.m256i_i32[2] = 1;
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_176;
        }
        v317.m256i_i64[0] = arg0[1];
        if ((arg0[1] instanceof CJA) == 0) {
            // label LABEL_54:
            // goto LABEL_176;
        }
        v317.m256i_i64[0] = arg0;
        v317.m256i_i32[2] = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v317.m256i_i64[0] = arg0[0];
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_54;
        }
        if (v317.m256i_i64[0] == 0) {
            // goto LABEL_175;
        }
        v317.m256i_i64[0] = v317.m256i_i64[0].longValue();
        v20 = CEp.a ^ v317.m256i_i64[0];
        v317.m256i_i64[1] = 0x3AD92EACED99;
        v317.m256i_i64[0] = v20;
        if (((int)(NativeSupport.raw(91465, v319))) == 0) {
            v43 = Object.lookup();
            return false;
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, MethodHandles.Lookup.class);
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v54 = MethodType.methodType();
            v321 = v43.findStatic();
            return false;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v68[2] = v66;
            v319 = InternalUtil.invokeMethodHandle();
            v319 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 91465, v74);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (v32 == 0) {
            v317.m256i_i64[0] = v20 ^ 0x3AD92EACED99;
            v317.m256i_i64[1] = arg0[1];
            v317.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_116;
            }
            v317.m256i_i64[2] = new Object[v317.m256i_u32[4]];
            if (v317.m256i_i64[2] == 0) {
                // goto LABEL_116;
            }
            *(v317.m256i_u64[2]) = *(v317.m256i_u64[1]);
            v76 = *(v317.m256i_u64[2]);
            v317.m256i_i64[1] = v317.m256i_i64[3];
            v317.m256i_i64[2] = v317.m256i_i64[3];
            v318 = 1;
            v317.m256i_i64[3] = v318;
            if (v317.m256i_i64[1] != 0) {
                *((v76) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                *(v317.m256i_u64[1]) = *v317.m256i_i8;
                v317.m256i_i64[0] = v317.m256i_i64[2];
                *(v317.m256i_u64[2]) = *(v317.m256i_u64[1]);
                v317.m256i_i64[1] = v317.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                v80 = env;
                if (Long.valueOf == 0) {
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_117;
                }
                v317.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v317.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v317.m256i_i32[6] = 0;
                v317.m256i_i64[2] = v317.m256i_i64[3];
                v317.m256i_i64[3] = v317.m256i_i64[2];
                v317.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                if (CEp.class == 0) {
                    // goto LABEL_116;
                }
                if (self.m == 0) {
                    // goto LABEL_116;
                }
                v316 = self.m(v317);
                if (((int)v316) != 0) {
                    return false;
                }
                v317.m256i_i64[0] = v20 ^ 0x5F8451ADD210;
                v317.m256i_i64[1] = arg0[1];
                v317.m256i_i32[4] = 2;
                if (Object.class == 0) {
                    // goto LABEL_215;
                }
                v317.m256i_i64[2] = new Object[v317.m256i_u32[4]];
                if (v317.m256i_i64[2] == 0) {
                    // goto LABEL_215;
                }
                *(v317.m256i_u64[2]) = *(v317.m256i_u64[1]);
                v84 = *(v317.m256i_u64[2]);
                v317.m256i_i64[1] = v317.m256i_i64[3];
                v317.m256i_i64[2] = v317.m256i_i64[3];
                v318 = 1;
                v317.m256i_i64[3] = v318;
                if (v317.m256i_i64[1] != 0) {
                    *((v84) + 1)[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_215;
                    }
                    *(v317.m256i_u64[1]) = *v317.m256i_i8;
                    v317.m256i_i64[0] = v317.m256i_i64[2];
                    *(v317.m256i_u64[2]) = *(v317.m256i_u64[1]);
                    v317.m256i_i64[1] = v317.m256i_i64[3];
                    if (Long.class == 0) {
                        // goto LABEL_215;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_215;
                    }
                    v88 = env;
                    if (Long.valueOf == 0) {
                        v201 = NativeSupport.raw(a1);
                        // goto LABEL_216;
                    }
                    v317.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v317.m256i_u64[2]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_215;
                    }
                    v317.m256i_i32[6] = 0;
                    v317.m256i_i64[2] = v317.m256i_i64[3];
                    v317.m256i_i64[3] = v317.m256i_i64[2];
                    v317.m256i_i64[1][0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_215;
                    }
                    if (CEp.class == 0) {
                        // goto LABEL_215;
                    }
                    if (self.D == 0) {
                        // goto LABEL_215;
                    }
                    v316 = self.D(v317);
                    if (((int)v316) > 0) {
                        return false;
                    }
                    // goto LABEL_28;
                    // goto LABEL_111;
                    // goto LABEL_215;
                }
                v200 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_215:
                v201 = NativeSupport.exceptionOccurred();
                // goto LABEL_216;
                v201 = NativeSupport.raw(a1);
                // label LABEL_216:
                v97 = env;
                if ((NativeSupport.raw(a1, v201, Pl.class)) == 0) {
                    if ((v201 instanceof Pl) != 0) {
                        // label LABEL_274:
                        // label LABEL_275:
                        v317.m256i_i64[0] = 0xFD60BAD1602C236F;
                        v317.m256i_i64[1] = v20;
                        if (((int)(NativeSupport.raw(91474, v319))) != 0) {
                            // label LABEL_164:
                            v148 = new Object[3];
                            v148[0] = v201;
                            v153 = Long.valueOf();
                            v148[1] = v153;
                            v154 = Long.valueOf();
                            v148[2] = v154;
                            v158 = InternalUtil.invokeSpread();
                            if (v158 == 0) {
                                // goto LABEL_175;
                            }
                            v159 = env;
                            // label LABEL_306:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        v261 = Object.lookup();
                        return false;
                        v263 = new Class[3];
                        v263[0] = MethodHandles.Lookup.class;
                        v263[1] = String.class;
                        v263[2] = MethodType.class;
                        v270 = MethodType.methodType();
                        return false;
                        v261.findStatic();
                        return false;
                        v275 = new Class[3];
                        v275[0] = Object.class;
                        v275[1] = Long.TYPE;
                        v275[2] = Long.TYPE;
                        v284 = MethodType.methodType();
                        v286 = new Object[3];
                        v286[0] = v261;
                        v286[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                        v286[2] = v284;
                        v319 = InternalUtil.invokeMethodHandle();
                        v319 = InternalUtil.spreadOf();
                        v194 = NewGlobalRef(v319);
                        // label LABEL_207:
                        v319 = sub_46EF4360ED20(a1, 91474, v194);
                        // goto LABEL_164;
                    }
                    // label LABEL_305:
                    v159 = env;
                    // goto LABEL_306;
                }
                v317.m256i_i64[0] = 0xFD60BAD1602C236F;
                v317.m256i_i64[1] = v20;
                if (((int)(NativeSupport.raw(91472, v319))) != 0) {
                    // label LABEL_219:
                    v206 = env;
                    v207 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v207[0] = v201;
                    if (Long.class == 0) {
                        // goto LABEL_239;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_239;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_239;
                    }
                    v213 = Long.valueOf();
                    v207[1] = v213;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    v214 = Long.valueOf();
                    v207[2] = v214;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_239;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_239;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_239;
                    }
                    v218 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    if (v218 != 0) {
                        Throw();
                        // label LABEL_239:
                        v221 = NativeSupport.exceptionOccurred();
                        // goto LABEL_272;
                    }
                    v303 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_239;
                    v221 = NativeSupport.raw(a1);
                    // label LABEL_272:
                    v146 = env;
                    if ((NativeSupport.raw(a1, v221, Pl.class)) != 0) {
                        // goto LABEL_274;
                    }
                    // goto LABEL_305;
                    // label LABEL_304:
                    NativeSupport.raw(a1);
                    // goto LABEL_305;
                    // label LABEL_271:
                    v221 = NativeSupport.raw(a1);
                    // goto LABEL_272;
                }
                if (Object.class == 0) {
                    // goto LABEL_239;
                }
                if (lookup == 0) {
                    // goto LABEL_239;
                }
                v220 = Object.lookup();
                // goto LABEL_239;
                v206 = env;
                if (Class.class == 0) {
                    // goto LABEL_271;
                }
                v224 = NativeSupport.raw(a1, 3, Class.class, 0);
                v206 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, v224, 0, MethodHandles.Lookup.class);
                v206 = env;
                if (String.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, v224, 1, String.class);
                v206 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_271;
                }
                NativeSupport.raw(a1, v224, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_239;
                }
                v231 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                // goto LABEL_239;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_239;
                }
                v233 = env;
                if (self.findStatic == 0) {
                    v221 = NativeSupport.raw(a1);
                    // goto LABEL_272;
                }
                v312 = NativeSupport.raw(a1, aBxes);
                v220.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                v239 = env;
                v240 = NativeSupport.raw(a1, 3, Class.class, 0, v312, v231);
                v239 = env;
                NativeSupport.raw(a1, v240, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_269;
                }
                v245 = env;
                if (Long.TYPE == 0) {
                    v258 = NativeSupport.raw(a1);
                    // label LABEL_324:
                    if ((v258 instanceof Pl) != 0) {
                        // goto LABEL_275;
                    }
                    // label LABEL_326:
                    v159 = env;
                    // goto LABEL_306;
                }
                v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v240[1] = v247;
                v240[2] = Long.TYPE;
                // label LABEL_269:
                // goto LABEL_324;
                v239 = env;
                v252 = NativeSupport.raw(a1, 3, Object.class, 0, v240);
                v252[0] = v220;
                v252[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v252[2] = v250;
                v319 = InternalUtil.invokeMethodHandle();
                v319 = InternalUtil.spreadOf();
                v306 = NewGlobalRef(v319);
                v319 = sub_46EF4360ED20(a1, 91472, v306);
                // goto LABEL_219;
                // goto LABEL_269;
                v258 = NativeSupport.raw(a1);
                // goto LABEL_324;
                // goto LABEL_270;
                // label LABEL_232:
                NativeSupport.raw(a1);
                // label LABEL_233:
                // goto LABEL_305;
                // goto LABEL_116;
            }
            v93 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_116:
            v94 = NativeSupport.exceptionOccurred();
            // goto LABEL_117;
            v94 = NativeSupport.raw(a1);
            // label LABEL_117:
            v97 = env;
            if (Pl.class == 0) {
                // goto LABEL_232;
            }
            if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                if ((v94 instanceof Pl) == 0) {
                    // goto LABEL_305;
                }
                // label LABEL_162:
                // goto LABEL_163;
            }
            v317.m256i_i64[0] = 0xFD60BAD1602C236F;
            v317.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(91468, v319))) != 0) {
                // label LABEL_120:
                v100 = env;
                v101 = NativeSupport.raw(a1, 3, Object.class, 0);
                v101[0] = v94;
                v107 = Long.valueOf();
                v101[1] = v107;
                v108 = Long.valueOf();
                v101[2] = v108;
                v112 = InternalUtil.invokeSpread();
                if (v112 != 0) {
                    Throw();
                } else {
                    v198 = env;
                    if (NullPointerException.class == 0) {
                        v115 = NativeSupport.raw(a1);
                        // goto LABEL_160;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_138;
                // goto LABEL_159;
            }
            // label LABEL_138:
            v115 = NativeSupport.exceptionOccurred();
            // label LABEL_160:
            v146 = env;
            if (Pl.class == 0) {
                // goto LABEL_304;
            }
            if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                // goto LABEL_305;
            }
            // goto LABEL_162;
            v100 = env;
            if (Class.class == 0) {
                // goto LABEL_159;
            }
            v117 = NativeSupport.raw(a1, 3, Class.class, 0);
            v100 = env;
            // label LABEL_159:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_160;
            NativeSupport.raw(a1, v117, 2, v120);
            if (methodType == 0) {
                // goto LABEL_138;
            }
            v124 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            // goto LABEL_138;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_138;
            }
            v126 = env;
            if (self.findStatic == 0) {
                v115 = NativeSupport.raw(a1);
                // goto LABEL_160;
            }
            v309 = NativeSupport.raw(a1, aBxes);
            v114.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_138;
            }
            if (Pl.class == 0) {
                // label LABEL_270:
                NativeSupport.exceptionOccurred();
                // goto LABEL_233;
            }
            v132 = env;
            v133 = NativeSupport.raw(a1, 3, Class.class, 0, v309, v124);
            v132 = env;
            NativeSupport.raw(a1, v133, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            v138 = env;
            if (Long.TYPE == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_316;
            }
            v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v133[1] = v140;
            v133[2] = Long.TYPE;
            // label LABEL_158:
            // label LABEL_316:
            if ((v144 instanceof Pl) == 0) {
                // goto LABEL_326;
            }
            // label LABEL_163:
            v317.m256i_i64[0] = 0xFD60BAD1602C236F;
            v317.m256i_i64[1] = v20;
            if (((int)(NativeSupport.raw(91470, v319))) != 0) {
                // goto LABEL_164;
            }
            v163 = Object.lookup();
            return false;
            v165 = new Class[3];
            v165[0] = MethodHandles.Lookup.class;
            v165[1] = String.class;
            v165[2] = MethodType.class;
            v172 = MethodType.methodType();
            return false;
            v163.findStatic();
            return false;
            v177 = new Class[3];
            v177[0] = Object.class;
            v177[1] = Long.TYPE;
            v177[2] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v163;
            v188[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v188[2] = v186;
            v319 = InternalUtil.invokeMethodHandle();
            v319 = InternalUtil.spreadOf();
            v194 = NewGlobalRef(v319);
            // goto LABEL_207;
            v132 = env;
            v293 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
            v293[0] = v114;
            v293[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v293[2] = v143;
            v319 = InternalUtil.invokeMethodHandle();
            v319 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 91468, v299);
            // goto LABEL_120;
            // goto LABEL_158;
            v144 = NativeSupport.raw(a1);
            // goto LABEL_316;
        }
        v317.m256i_i64[0] = v32;
        if (self == 0) {
            // label LABEL_111:
        }
        // label LABEL_28:
        v317.m256i_i64[0] = arg0[1];
        if (v317.m256i_i64[0] == 0) {
            // goto LABEL_175;
        }
        v317.m256i_i64[0] = v317.m256i_i64[0].Sv();
        v317.m256i_i64[1] = arg0[1];
        if (v317.m256i_i64[1] == 0) {
            // goto LABEL_175;
        }
        v317.m256i_i32[2] = v317.m256i_i64[1].Wu();
        v317.m256i_i64[2] = arg0[1];
        if (v317.m256i_i64[2] == 0) {
            // goto LABEL_175;
        }
        v317.m256i_i32[4] = v317.m256i_i64[2].OF();
        if (v144.r == 0) {
            // goto LABEL_175;
        }
        v316 = v144.r.n(v317);
        v317.m256i_i64[0] = arg0[1];
        v317.m256i_i32[2] = v316;
        if (self.G != 0) {
            v316 = self.G.E(v317);
            return false;
        }
        // label LABEL_177:
    }

    // native EA: 0x46ef370f40c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean m(Object[] arg0) {
            byte v8;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v41;
            long v43;
            long v46;
            long v52;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v75;
            long v78;
            long v80;
            long v85;
            long v86;
            long v90;
            long v91;
            long v95;
            long v97;
            long v104;
            long v109;
            long v118;
            long v120;
            long v126;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;

        v135 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_46;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_48:
            // goto LABEL_94;
        }
        if (arg0[0] == 0) {
            // goto LABEL_93;
        }
        v134 = arg0[0].longValue();
        v135 = 1;
        if (arg0 == 0) {
            // goto LABEL_93;
        }
        if ((((int)v135) >= arg0.length) || (((int)v135) < 0)) {
            // label LABEL_46:
            // goto LABEL_94;
        }
        v134 = arg0[v135];
        if ((v134 instanceof CJA) == 0) {
            // goto LABEL_48;
        }
        v19 = CEp.a ^ v134;
        if (((int)(NativeSupport.raw(91469, v132))) == 0) {
            v41 = Object.lookup();
            return false;
            v43 = new Class[3];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v52 = MethodType.methodType();
            v137 = v41.findStatic();
            return false;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v66[2] = v64;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 91469, v72);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (self == 0) {
            v74 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_78:
                v75 = NativeSupport.exceptionOccurred();
                // goto LABEL_79;
            }
        }
        if (CEp.class == 0) {
            // goto LABEL_78;
        }
        if (self.r == 0) {
            // goto LABEL_78;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (CJA.class == 0) {
            // goto LABEL_78;
        }
        if (self.Sv == 0) {
            // goto LABEL_78;
        }
        if (v134 != 0) {
            v134 = v134.Sv();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (self.Wu == 0) {
                // goto LABEL_78;
            }
            if (v134 != 0) {
                v135 = v134.Wu();
                if (NativeSupport.hasException()) {
                    // goto LABEL_78;
                }
                if (self.OF == 0) {
                    // goto LABEL_78;
                }
                if (v134 != 0) {
                    v136 = v134.OF();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_78;
                    }
                    if (lQ.class == 0) {
                        // goto LABEL_78;
                    }
                    if (self.G == 0) {
                        // goto LABEL_78;
                    }
                    if (self.r != 0) {
                        v133 = self.r.G(v134);
                        return false;
                        // goto LABEL_78;
                    }
                }
            }
        }
        v74 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_78;
        // label LABEL_130:
        v75 = NativeSupport.raw(a1);
        // label LABEL_79:
        v78 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
            // label LABEL_98:
            v91 = env;
            // goto LABEL_99;
        }
        if (((int)(NativeSupport.raw(91471, v132))) == 0) {
            v95 = Object.lookup();
            return false;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            return false;
            v95.findStatic();
            return false;
            v109 = new Class[3];
            v109[0] = Object.class;
            v109[1] = Long.TYPE;
            v109[2] = Long.TYPE;
            v118 = MethodType.methodType();
            v120 = new Object[3];
            v120[0] = v95;
            v120[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v120[2] = v118;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 91471, v126);
        }
        v80 = new Object[3];
        v80[0] = v75;
        v85 = Long.valueOf();
        v80[1] = v85;
        v86 = Long.valueOf();
        v80[2] = v86;
        v90 = InternalUtil.invokeSpread();
        if (v90 != 0) {
            v91 = env;
            // label LABEL_99:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_93;
    }

    // native EA: 0x46ef370f5810  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int D(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v34;
            long v39;
            long v40;
            long v44;
            long v48;
            long v51;
            long v56;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            byte v79;
            long v81;
            long v82;
            long v112;
            long v114;
            long v121;
            long v129;
            long v132;
            long v141;
            long v143;
            long v149;
            long v253;
            long v254;

        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_168;
        }
        if ((arg0[1] instanceof CJA) == 0) {
            // label LABEL_44:
            // goto LABEL_168;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_44;
        }
        if (arg0[0] == 0) {
            // goto LABEL_167;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(91473, v253))) == 0) {
            v254 = Object.lookup();
            return 0;
            v48 = new Class[3];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v56 = MethodType.methodType();
            v254 = v254.findStatic();
            return 0;
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v254;
            v71[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v71[2] = v69;
            v253 = InternalUtil.invokeMethodHandle();
            v253 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v253);
            v253 = sub_46EF4360ED20(a1, 91473, v77);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        if (v29 == 0) {
            if (arg0[1] != 0) {
                v79 = arg0[1].w3();
                if (v79 == 0) {
                    return 0;
                }
                // goto LABEL_27;
            } else {
                v81 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v82 = NativeSupport.exceptionOccurred();
            // goto LABEL_81;
        }
        // label LABEL_27:
        if (arg0[1] == 0) {
            // goto LABEL_167;
        }
        v31 = arg0[1]._d();
        if (((int)(NativeSupport.raw(91477, v253))) == 0) {
            v112 = Object.lookup();
            return 0;
            v114 = new Class[3];
            v114[0] = MethodHandles.Lookup.class;
            v114[1] = String.class;
            v114[2] = MethodType.class;
            v121 = MethodType.methodType();
            return 0;
            v112.findStatic();
            v129 = new Class[3];
            v132 = env;
            NativeSupport.raw(a1, v129, 0, Object.class);
            v129[1] = Long.TYPE;
            v129[2] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v112;
            v143[1] = "\u00c1";
            v143[2] = v141;
            v253 = InternalUtil.invokeMethodHandle();
            v253 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v253);
            v253 = sub_46EF4360ED20(a1, 91477, v149);
        }
        v34 = new Object[3];
        v34[0] = v31;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        v44.intValue();
    }

    // native EA: 0x46ef370f80d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean V(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallVoidMethodA x1, ExceptionCheck x114, ExceptionClear x165, ExceptionOccurred x179, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x23, IsInstanceOf x254, NewGlobalRef x11, NewObjectArray x44, NewStringUTF x22, SetObjectArrayElement x122, Throw x5, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef37102ad0  ((La/zr;JLa/SI;)Z)
    // lift confidence: high
    private static boolean lambda$canReachTarget$0(zr arg0, long arg1, SI arg2) {
            return arg2 == arg0;
    }

    // native EA: 0x46ef37102b80  ((JLa/SI;)Z)
    // lift confidence: low
    private boolean lambda$attack$0(long arg0, SI arg1) {
            long v21;
            long v22;
            long v23;

        v22.m256i_i64[0] = (arg0 ^ CEp.a) ^ 0x658D2D1F48D4;
        v22.m256i_i64[1] = arg1;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_17:
                return false;
            }
            v22.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v22.m256i_u64[1]) = *v22.m256i_i8;
            v22.m256i_i64[0] = v22.m256i_i64[2];
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v22.m256i_i64[2] = Long.valueOf(v22.m256i_u64[2]);
            v22.m256i_i32[6] = 0;
            v22.m256i_i64[2] = v22.m256i_i64[3];
            v22.m256i_i64[3] = v22.m256i_i64[2];
            v22.m256i_i64[1][0] = /*value unresolved*/ null;
            v21 = self.W(v22);
            return false;
            // goto LABEL_17;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37102ed0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37102ee0  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1C54;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CEp.c == 0) {
            // goto LABEL_206;
        }
        v158 = CEp.c.get(v9);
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
        if (CEp.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CEp.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CEp.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CEp.b, v40, 2);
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
        if (CEp.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CEp.d.get(v158);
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
            if (((int)(NativeSupport.raw(91486, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 91486, v119);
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
            if (((int)(NativeSupport.raw(91491, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 91491, v125);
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
                        if (((int)(NativeSupport.raw(91498, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x450043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 91498, v155);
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
            if (CEp.class == 0) {
                // goto LABEL_185;
            }
            if (CEp.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CEp.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CEp.class, CEp.d);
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
        if (CEp.c == 0) {
            // goto LABEL_206;
        }
        v158 = CEp.c.putIfAbsent(v9);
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

    // native EA: 0x46ef371051d0  ((IJIIJ)I)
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

    // native EA: 0x46ef371052d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CEp.a(v73);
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

    // native EA: 0x46ef37105ed0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CEp.class == 0) {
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
        if (((int)(NativeSupport.raw(91502, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x450043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 91502, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(91503, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 91503, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(91505, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 91505, v86);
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

    // native EA: 0x46ef37107140  ((JJ)I)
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
        if (CEp.class == 0) {
            // goto LABEL_138;
        }
        if (CEp.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CEp.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CEp.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CEp.f[0] != 0) {
            // goto LABEL_7;
        }
        if (CEp.class == 0) {
            // goto LABEL_138;
        }
        if (CEp.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CEp.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CEp.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CEp.e[0] != 0) && ((CEp.e[0] instanceof String) != 0)) {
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
                    v62 = ((-30) + ((v5 >> 35) & 0x7F)) + ((((-30) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CEp.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CEp.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CEp.e[0].toCharArray();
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
                        if (CEp.class == 0) {
                            break;
                        }
                        if (CEp.f == 0) {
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
                        if (CEp.f == 0) {
                            // goto LABEL_135;
                        }
                        CEp.f[(int)v6] = v50;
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

    // native EA: 0x46ef37108000  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x234, GetStaticObjectField x11, NewGlobalRef x109, NewString x109, SetObjectArrayElement x114, ThrowNew x6
        return;
    }

    // native EA: 0x46ef37113290  ((JJ)Ljava/lang/Class;)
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

        v53 = CEp.a(arg0);
        v54 = v53;
        if (CEp.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CEp.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CEp.e[0] == 0) || (v15 = CEp.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CEp.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CEp.class == 0) {
            // goto LABEL_41;
        }
        if (CEp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CEp.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CEp.class, CEp.f);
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
        if (CEp.class == 0) {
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
        if (CEp.class == 0) {
            // goto LABEL_41;
        }
        if (CEp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CEp.class, CEp.e);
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

    // native EA: 0x46ef37113a70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37113ef0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CEp.class == 0) {
            // goto LABEL_4;
        }
        if (CEp.a == 0) {
            // goto LABEL_4;
        }
        v30 = CEp.a(arg0);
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
                if (CEp.class == 0) {
                    // goto LABEL_4;
                }
                if (CEp.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CEp.b(v30);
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

    // native EA: 0x46ef371142d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CEp.class == 0) {
            // goto LABEL_4;
        }
        if (CEp.a == 0) {
            // goto LABEL_4;
        }
        v150 = CEp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEp.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CEp.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CEp.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CEp.e[0] != 0) {
            v16 = CEp.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CEp.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CEp.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CEp.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CEp.f[0] != 0) {
                        v150 = CEp.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CEp.f[0] != 0) {
                            v150 = CEp.f[0].substring(v151);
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
                            if (CEp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CEp.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CEp.b(v150);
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
                            if (CEp.f[0] != 0) {
                                v150 = CEp.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CEp.f[0] != 0) {
                                    v150 = CEp.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CEp.f[0] != 0) {
                                        v150 = CEp.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CEp.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CEp.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CEp.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CEp.e == 0) {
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
                                                if (CEp.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CEp.e[(int)v151] = v124;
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
                                                        if (CEp.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CEp.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CEp.b(v150);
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
                                            if (CEp.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CEp.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(91536, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 91536, v94);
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
                                                if (((int)(NativeSupport.raw(91541, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 91541, v148);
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
                                            if (CEp.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CEp.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CEp.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CEp.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CEp.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CEp.b(&0xFCD23B9625F7);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CEp.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CEp.class == 0) {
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
        v108 = CEp.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CEp.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CEp.e[0].getKey();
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

    // native EA: 0x46ef371162b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37116a30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CEp.class == 0) {
            // goto LABEL_4;
        }
        if (CEp.a == 0) {
            // goto LABEL_4;
        }
        v37 = CEp.a(arg0);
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
                if (CEp.class == 0) {
                    // goto LABEL_4;
                }
                if (CEp.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CEp.b(v37);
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

    // native EA: 0x46ef37116e90  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CEp.class == 0) {
            // goto LABEL_4;
        }
        if (CEp.a == 0) {
            // goto LABEL_4;
        }
        v315 = CEp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEp.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CEp.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CEp.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CEp.e[0] == 0) || (v16 = CEp.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CEp.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CEp.e[0] != 0) {
                v315 = CEp.e[0].getKey();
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
        if (CEp.class == 0) {
            // goto LABEL_4;
        }
        if (CEp.b == 0) {
            // goto LABEL_4;
        }
        v315 = CEp.b(v315);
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
                if (CEp.class == 0) {
                    // goto LABEL_4;
                }
                if (CEp.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CEp.b(v315);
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
        if (CEp.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CEp.a == 0) {
                // goto LABEL_4;
            }
            v315 = CEp.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(91591, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 91591, v105);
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
                v315 = CEp.b(&0xFCD23B9625F7);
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
                            if (CEp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CEp.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CEp.b(v315);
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
                        if (CEp.e == 0) {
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
                        if (CEp.e == 0) {
                            // goto LABEL_289;
                        }
                        CEp.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(91594, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 91594, v172);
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
                        if (((int)(NativeSupport.raw(91598, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 91598, v197);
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
                        if (CEp.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CEp.e[0].getName();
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
                        if (CEp.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CEp.e[0].getName();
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
                                if (((int)(NativeSupport.raw(91602, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 91602, v223);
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
                        if (CEp.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CEp.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CEp.b(&0xFCD23B9625F7);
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
            if (CEp.class == 0) {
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

    // native EA: 0x46ef3711a3b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 73)) > 0x25) || (, !(_bittest64(&0x2100000001, (int)(v139 - 73))))) {
            if (((int)v139) != 217) {
                if (CEp.class == 0) {
                    // goto LABEL_19;
                }
                if (CEp.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CEp.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CEp.class, CEp.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CEp.e == 0) {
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
                v139 = NativeSupport.raw(a1, CEp.class, CEp.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CEp.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CEp.class, CEp.a, arg4);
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
                                    if (v139 == 112) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 193) {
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
        if (CEp.class == 0) {
            // goto LABEL_19;
        }
        if (CEp.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CEp.class, CEp.c, arg4);
        v20 = env;
        if (CEp.e == 0) {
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
        v139 = NativeSupport.raw(a1, CEp.class, CEp.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CEp.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CEp.class, CEp.a, arg4);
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
                            case 73:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 110:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 217:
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
        if (((int)(NativeSupport.raw(91585, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 91585, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(91587, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 91587, v111);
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
        if (((int)(NativeSupport.raw(91588, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 91588, v114);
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

    // native EA: 0x46ef3711c1c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CEp.a(arg0);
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

    // native EA: 0x46ef3711c840  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CEp.class == 0) {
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
        if (CEp.class == 0) {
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
        if (((int)(NativeSupport.raw(91596, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x450043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 91596, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(91597, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 91597, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(91599, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 91599, v79);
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
            super.<init>(v86, CEp.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3711da00  (()V)
    // lift confidence: low
    private static void _766f7203409d9410bb6fe77bbe48ef13() {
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
            int v78;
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
            int v110;
            int v112;
            long v114;
            int v115;
            long v117;
            int v118;
            long v120;
            int v121;
            long v123;
            int v124;
            int v126;
            int v130;
            long v131;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            int v154;
            int v156;
            long v165;
            long v172;
            long v173;
            long v174;
            long v175;
            long v192;
            long v193;
            long v194;
            long v195;
            int v217;
            Object[] v218 = new Object[2];
            Object[] v220 = new Object[4];
            Object[] v222 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v172 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v172 == 0) {
            // goto LABEL_186;
        }
        v172 = v172.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Of == 0) {
            // goto LABEL_4;
        }
        v172 = odd.Of(v172);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEp.class == 0) {
            // goto LABEL_4;
        }
        if (CEp.a == 0) {
            // goto LABEL_4;
        }
        CEp.a = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 109;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v172 = new Object[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (CEp.e == 0) {
            // goto LABEL_4;
        }
        CEp.e = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v172 = 109;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v172 = new String[(int)v172];
        if (v172 == 0) {
            // goto LABEL_4;
        }
        if (CEp.f == 0) {
            // goto LABEL_4;
        }
        CEp.f = v172;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEp.a == 0) {
            // goto LABEL_4;
        }
        CEp.a();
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
        v174.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_186;
        }
        super.<init>(v174);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEp.class == 0) {
            // goto LABEL_4;
        }
        if (CEp.d == 0) {
            // goto LABEL_4;
        }
        CEp.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CEp.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = CEp.a ^ 0x5A190E2EF349;
        if (((int)(NativeSupport.raw(91608, v195))) != 0) {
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
            v195 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v195);
            v31 = sub_46EF4360ED20(env, 91608, v51);
        }
        v172 = Cipher.getInstance(v31);
        v173 = (int)(((int)(v172 >>> 32)) >>> 32);
        v173 = 2;
        if (((int)(NativeSupport.raw(91609, v194))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v194 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v194);
            v36 = sub_46EF4360ED20(env, 91609, v54);
        }
        v174.m256i_i64[0] = v36;
        v174.m256i_i64[0] = SecretKeyFactory.getInstance(v174);
        v174.m256i_i32[2] = 8;
        v40 = new byte[8];
        v174.m256i_i64[1] = v40;
        if (v40 != 0) {
            v174.m256i_i64[2] = v40;
            v174.m256i_i32[6] = 0;
            v42 = HIBYTE(CEp.a);
            v175 = (int)(((int)(v42 >>> 32)) >>> 32);
            v175 = (byte)v42;
            if ((v174.m256i_i32[6] >= v40.length) || (v174.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_187;
            }
            NativeSupport.setByteArrayRegion(v40, v174.m256i_u32[6], 1, v175);
            while (1) {
                v174.m256i_i64[2] = v174.m256i_i64[1];
                v174.m256i_i32[6] = 1;
                v175 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v174.m256i_i64[1] == 0) {
                    break;
                }
                v59 = v174.m256i_i64[1].length;
                if ((v174.m256i_i32[6] >= v59) || (v174.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                if (0 >= 0xFF) {
                    v217 = *v174.m256i_i8;
                    *v174.m256i_i8 = v217;
                } else {
                    v56 = 0 + 1;
                }
                v174.m256i_i32[4] = ++v46;
                v174.m256i_i32[6] = 8;
                if (8 == 64) {
                    v174.m256i_i64[2] = new DESKeySpec();
                    if (v174.m256i_i64[2] != 0) {
                        *(v174.m256i_u64[2]) = *(v174.m256i_u64[1]);
                        v174.m256i_i64[1] = v174.m256i_i64[3];
                        v174.m256i_i64[2] = v174.m256i_i64[3];
                        v174.m256i_i64[3] = v174.m256i_i64[2];
                        if (v174.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v174.m256i_u64[3]);
                        if (v174.m256i_i64[0] == 0) {
                            break;
                        }
                        v174.m256i_i64[0] = v174.m256i_i64[0].generateSecret(v174.m256i_u64[1]);
                        v66 = new IvParameterSpec();
                        v174.m256i_i64[1] = v66;
                        if (v66 != 0) {
                            v174.m256i_i64[2] = v66;
                            v174.m256i_i32[6] = 8;
                            v174.m256i_i64[3] = new byte[8];
                            if (v174.m256i_i64[3] != 0) {
                                if (v174.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v174.m256i_u64[3]);
                                if (v172 == 0) {
                                    break;
                                }
                                v172.init(v173);
                                v172 = 3;
                                v71 = new long[3];
                                if (v71 != 0) {
                                    v172 = 0;
                                    if (((int)(NativeSupport.raw(91611, v193))) != 0) {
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
                                        v193 = v74.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v76 = NewGlobalRef(v193);
                                        v73 = sub_46EF4360ED20(env, 91611, v76);
                                    }
                                    v172 = sub_46EF4360F510(env, v73);
                                    v173 = 0;
                                    v174.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v73 == 0) {
                                            // goto LABEL_186;
                                        }
                                        v172 = v73.substring(v173);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(91613, v192))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v192 = v84.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v86 = NewGlobalRef(v192);
                                            v83 = sub_46EF4360ED20(env, 91613, v86);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v172 == 0) {
                                            // goto LABEL_186;
                                        }
                                        v172 = v172.getBytes(v83);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v173 = 0;
                                        v174.m256i_i64[0] = v172;
                                        v174.m256i_i32[2] = 0;
                                        if (v172 == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (v174.m256i_i32[2] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[0] = *(v90 + v174.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v172, v90, 2);
                                        v174.m256i_i64[0] = ((long)v174.m256i_u32[0]) << 56;
                                        v174.m256i_i64[1] = v172;
                                        v174.m256i_i32[4] = 1;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v92 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v92, 2);
                                        v174.m256i_i64[2] = 2;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 48;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v94 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v94, 2);
                                        v174.m256i_i64[2] = 3;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 40;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v96 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v96, 2);
                                        v174.m256i_i64[2] = 4;
                                        v174.m256i_i64[0] = ((long)v174.m256i_u8[8]) << 32;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v98 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v98, 2);
                                        v174.m256i_i64[2] = 5;
                                        v174.m256i_i64[0] = (int)(v174.m256i_i32[2] << 24);
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v100 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v100, 2);
                                        v174.m256i_i64[2] = 6;
                                        v174.m256i_i64[0] = v174.m256i_u8[8] << 16;
                                        v174.m256i_i64[1] = v172;
                                        if (v174.m256i_i32[4] >= v172.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v102 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v102, 2);
                                        v174.m256i_i64[2] = 7;
                                        v174.m256i_i64[0] = (int)(v174.m256i_i16[4] << 8);
                                        v174.m256i_i64[1] = v172;
                                        if ((v174.m256i_i32[4] >= v172.length) || (v174.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v104 = GetPrimitiveArrayCritical(v172, 0);
                                        v174.m256i_i32[2] = *(v104 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v172, v104, 2);
                                        v174.m256i_i64[0] = v174.m256i_u8[8];
                                        v174.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v174.m256i_u64[1]) = *v174.m256i_i8;
                                        v174.m256i_i64[0] = v174.m256i_i64[2];
                                        v174.m256i_i32[2] = 8;
                                        v106 = new byte[8];
                                        v174.m256i_i64[1] = v106;
                                        if (v106 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v174.m256i_i64[2] = v106;
                                        v174.m256i_i32[6] = 0;
                                        v175 = (int)(SHIBYTE(v174.m256i_u64[1]));
                                        if (v174.m256i_i32[6] >= v106.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v106, v174.m256i_u32[6], 1, v175, String.class);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 1;
                                        v175 = (int)(SBYTE6(v174.m256i_u64[1]));
                                        v110 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 2;
                                        v175 = (int)(SBYTE5(v174.m256i_u64[1]));
                                        v112 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v112) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 3;
                                        v114 = (int)(v174.m256i_u64[1] >>> 32);
                                        v114 = SBYTE4(v174.m256i_u64[1]);
                                        v115 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v115) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v114);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 4;
                                        v117 = v174.m256i_u64[1] >> 24;
                                        v117 = SBYTE3(v174.m256i_u64[1]);
                                        v118 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v118) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v117);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 5;
                                        v120 = v174.m256i_u64[1] >> 16;
                                        v120 = SBYTE2(v174.m256i_u64[1]);
                                        v121 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v121) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v120);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 6;
                                        v123 = v174.m256i_u64[1] >> 8;
                                        v123 = SBYTE1(v174.m256i_u64[1]);
                                        v124 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v124) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v123);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 7;
                                        v175 = (int)(((int)(v174.m256i_u64[1] >>> 32)) >>> 32);
                                        v175 = (byte)v174.m256i_u64[1];
                                        v126 = v174.m256i_i64[1].length;
                                        if ((v174.m256i_i32[6] >= v126) || (v174.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v174.m256i_i64[1], v174.m256i_u32[6], 1, v175);
                                        v174.m256i_i64[1] = v172;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v174.m256i_i64[1] == 0) {
                                            // goto LABEL_186;
                                        }
                                        v174.m256i_i64[1] = v174.m256i_i64[1].doFinal(v174.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v174.m256i_i32[4] = 0;
                                        if (v174.m256i_i64[1] == 0) {
                                            // goto LABEL_186;
                                        }
                                        v130 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[4] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[2] = *(v131 + v174.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v131, 2);
                                        v174.m256i_i64[1] = ((long)v174.m256i_u32[2]) << 56;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v174.m256i_i32[6] = 1;
                                        v132 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v133 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v133, 2);
                                        v174.m256i_i64[3] = 2;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 48;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v134 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v135 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v135, 2);
                                        v174.m256i_i64[3] = 3;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 40;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v136 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v137 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v137, 2);
                                        v174.m256i_i64[3] = 4;
                                        v174.m256i_i64[1] = ((long)v174.m256i_u8[16]) << 32;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v138 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v139 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v139, 2);
                                        v174.m256i_i64[3] = 5;
                                        v174.m256i_i64[1] = (int)(v174.m256i_i32[4] << 24);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v140 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v141 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v141, 2);
                                        v174.m256i_i64[3] = 6;
                                        v174.m256i_i64[1] = v174.m256i_u8[16] << 16;
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v142 = v174.m256i_i64[1].length;
                                        if (v174.m256i_i32[6] >= v142) {
                                            // goto LABEL_174;
                                        }
                                        if (v174.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v143 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v143, 2);
                                        v174.m256i_i64[3] = 7;
                                        v174.m256i_i64[1] = (int)(v174.m256i_i16[8] << 8);
                                        v174.m256i_i64[2] = v174.m256i_i64[1];
                                        v144 = v174.m256i_i64[1].length;
                                        if ((v174.m256i_i32[6] >= v144) || (v174.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v174.m256i_i64[1], 0);
                                        v174.m256i_i32[4] = *(v145 + v174.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v174.m256i_i64[1], v145, 2);
                                        v174.m256i_i64[3] = 255;
                                        v174.m256i_i64[1] = v174.m256i_u8[16];
                                        *(v174.m256i_u64[1]) = *v174.m256i_i8;
                                        v174.m256i_i64[0] = v174.m256i_i64[2];
                                        v146 = v56 + 1;
                                        if ((v56 + 1) < 0x100) {
        }
                                        if (v71 == 0) {
                                            // goto LABEL_186;
                                        }
                                        if ((((int)v173) >= v71.length) || (((int)v173) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v71, (int)v173, 1, v174.m256i_i64[0], Cipher.class);
                                        v172 = 8;
                                        v173 = v172;
                                        if (8 >= v172) {
                                            CEp.b = v71;
                                            v165 = new ConcurrentHashMap();
                                            if (v165 != 0) {
                                                if (v165 == 0) {
                                                    // goto LABEL_186;
                                                }
                                                super.<init>();
                                                CEp.c = v165;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v154 = 0 + 1;
                                        }
                                        v173 = 8;
                                        v156 = 8 + 8;
                                        v174.m256i_i32[0] = 8 + 8;
                                        v78 = 0 + 1;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_186:
            // label LABEL_187:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
