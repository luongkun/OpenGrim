package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/MO
public class MO {

    private Ak u; // La/Ak;
    private fr s; // La/fr;
    private bE a; // La/bE;
    private bE B; // La/bE;
    private bZ V; // La/bZ;
    private bZ N; // La/bZ;
    private bZ t; // La/bZ;
    private bZ K; // La/bZ;
    private bZ Z; // La/bZ;
    private bZ R; // La/bZ;
    private bZ S; // La/bZ;
    private CopyOnWriteArrayList O; // Ljava/util/concurrent/CopyOnWriteArrayList;
    private boolean U; // Z
    private boolean j; // Z
    private static String[] W; // [Ljava/lang/String;
    private static long b; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] f; // [J
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public MO(Ak arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3c97bb10  ((Ljava/lang/Runnable;)V)
    // lift confidence: high
    public void B(Runnable arg0) {
            long v12;

        if (self.O != 0) {
            v12 = self.O.add(arg0);
        }
    }

    // native EA: 0x46ef3c97bce0  (()Z)
    // lift confidence: low
    public boolean j() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v30;
            long v33;
            long v41;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v66;
            long v67;
            long v70;
            long v72;
            long v77;
            long v78;
            long v82;
            long v83;
            long v87;
            long v89;
            long v96;
            long v101;
            long v110;
            long v112;
            long v118;
            long v123;
            long v124;
            long v125;
            long v128;

        v8 = MO.b ^ 0xD4AA3E7FCDC;
        if (((int)(NativeSupport.raw(74908, v123))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v128 = v30.findStatic();
            return false;
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v30;
            v57[1] = "u";
            v57[2] = v55;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 74908, v63);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        return false;
        v25 = Long.valueOf(MO.b ^ 0x6596A4C02E08);
        // [invalid target] MO.b ^ 0x6596A4C02E08[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_76;
        }
        v125 = self.e(MO.b ^ 0x6596A4C02E08);
        if ((v20 != 0) && (v125 == 0)) {
            return false;
        }
        if (v125 != 0) {
            v124 = (int)(v125.w());
            return false;
        } else {
            v66 = env;
            if (NullPointerException.class == 0) {
                v67 = NativeSupport.raw(a1);
                // label LABEL_62:
                v70 = env;
                if (MatchException.class != 0) {
                    if ((NativeSupport.raw(a1, v67, MatchException.class)) != 0) {
                        if (((int)(NativeSupport.raw(74910, v123))) == 0) {
                            v87 = Object.lookup();
                            return false;
                            v89 = new Class[3];
                            v89[0] = MethodHandles.Lookup.class;
                            v89[1] = String.class;
                            v89[2] = MethodType.class;
                            v96 = MethodType.methodType();
                            return false;
                            v87.findStatic();
                            return false;
                            v101 = new Class[3];
                            v101[0] = Object.class;
                            v101[1] = Long.TYPE;
                            v101[2] = Long.TYPE;
                            v110 = MethodType.methodType();
                            v112 = new Object[3];
                            v112[0] = v87;
                            v112[1] = "u";
                            v112[2] = v110;
                            v123 = InternalUtil.invokeMethodHandle();
                            v123 = InternalUtil.spreadOf();
                            v118 = NewGlobalRef(v123);
                            v123 = sub_46EF4360ED20(a1, 74910, v118);
                        }
                        v72 = new Object[3];
                        v72[0] = v67;
                        v77 = Long.valueOf();
                        v72[1] = v77;
                        v78 = Long.valueOf();
                        v72[2] = v78;
                        v82 = InternalUtil.invokeSpread();
                        if (v82 != 0) {
                            v83 = env;
                            // label LABEL_80:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_76:
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v83 = env;
                // goto LABEL_80;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_62;
    }

    public int J() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef3c97d400  (([Ljava/lang/Object;)La/iZ;)
    // lift confidence: low
    private iZ l(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v32;
            long v40;
            long v41;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v61;
            long v63;
            long v66;
            long v72;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v96;
            long v98;
            long v105;
            long v110;
            long v119;
            long v121;
            long v127;
            long v132;
            long v133;
            long v134;
            long v135;

        if (arg0 == 0) {
            // goto LABEL_86;
        }
        if (arg0.length <= 0) {
            // goto LABEL_87;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_87;
        }
        if (arg0[0] == 0) {
            // goto LABEL_86;
        }
        v135 = arg0[0].longValue();
        v15 = MO.b ^ v135;
        if (((int)(NativeSupport.raw(74911, v132))) == 0) {
            v61 = Object.lookup();
            return null;
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v72 = MethodType.methodType();
            v133 = v61.findStatic();
            return null;
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "u";
            v86[2] = v84;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 74911, v92);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        return null;
        v32 = Long.valueOf(v15 ^ 0x3ED1CAC86AA8);
        // [invalid target] v15 ^ 0x3ED1CAC86AA8[0] = /*value unresolved*/ null;
        v135 = self.e(v15 ^ 0x3ED1CAC86AA8);
        if ((v27 == 0) || (v135 != 0)) {
            if (v135 != 0) {
                v134 = v135.a();
                return null;
            }
            // goto LABEL_86;
            return null;
        }
        if (iZ.class == 0) {
            // goto LABEL_38;
        }
        if (iZ.class == 0) {
            // goto LABEL_38;
        }
        v40 = env;
        v134 = NativeSupport.raw(a1, iZ.class, iZ.a);
        // label LABEL_38:
        v41 = NativeSupport.exceptionOccurred();
        // goto LABEL_39;
        v41 = NativeSupport.raw(a1);
        // label LABEL_39:
        v44 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        if ((NativeSupport.raw(a1, v41, MatchException.class)) == 0) {
            // label LABEL_91:
            Throw(v41);
            return null;
        }
        if (((int)(NativeSupport.raw(74913, v132))) == 0) {
            v96 = Object.lookup();
            return null;
            v98 = new Class[3];
            v98[0] = MethodHandles.Lookup.class;
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v105 = MethodType.methodType();
            return null;
            v96.findStatic();
            return null;
            v110 = new Class[3];
            v110[0] = Object.class;
            v110[1] = Long.TYPE;
            v110[2] = Long.TYPE;
            v119 = MethodType.methodType();
            v121 = new Object[3];
            v121[0] = v96;
            v121[1] = "u";
            v121[2] = v119;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 74913, v127);
        }
        v46 = new Object[3];
        v46[0] = v41;
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        if (v56 != 0) {
            Throw();
            return null;
        }
        // goto LABEL_86;
    }

    // native EA: 0x46ef3c97eb30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void k(Object[] arg0) {
            byte v11;
            long v18;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v41;
            long v46;
            long v47;
            long v57;
            long v59;
            long v66;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v90;
            long v92;
            long v99;
            long v107;
            long v115;
            long v117;
            long v123;
            long v128;
            long v130;
            long v132;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // label LABEL_54:
            // goto LABEL_55;
        }
        v130 = arg0[1].longValue();
        v18 = MO.b ^ v130;
        if ((((int)0x64CB00000000) >= arg0.length) || (((int)0x64CB00000000) < 0)) {
            // goto LABEL_55;
        }
        v130 = arg0[0x64CB00000000];
        if ((v130 instanceof fr) == 0) {
            // label LABEL_55:
            return;
        }
        if (self == 0) {
        }
        self.s = v130;
        if (((int)(NativeSupport.raw(74914, v128))) == 0) {
            v57 = Object.lookup();
            return;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            return;
            v132 = v57.findStatic();
            return;
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v57;
            v82[1] = "u";
            v82[2] = v80;
            v128 = InternalUtil.invokeMethodHandle();
            v128 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 74914, v88);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        return;
        v38 = Long.valueOf(v18 ^ 0x64CBBFAAC61F);
        // [invalid target] v18 ^ 0x64CBBFAAC61F[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_54;
        }
        v130 = self.l(v18 ^ 0x64CBBFAAC61F);
        if (((int)(NativeSupport.raw(74915, v128))) == 0) {
            v90 = Object.lookup();
            return;
            v92 = new Class[3];
            v92[0] = MethodHandles.Lookup.class;
            v92[1] = String.class;
            v92[2] = MethodType.class;
            v99 = MethodType.methodType();
            return;
            v90.findStatic();
            v107 = new Class[4];
            v107[0] = Object.class;
            v107[1] = Object.class;
            v107[2] = Long.TYPE;
            v107[3] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v90;
            v117[1] = "U";
            v117[2] = v115;
            v128 = InternalUtil.invokeMethodHandle();
            v128 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 74915, v123);
        }
        v41 = new Object[4];
        v41[0] = v33;
        v41[1] = v130;
        v46 = Long.valueOf();
        v41[2] = v46;
        v47 = Long.valueOf();
        v41[3] = v47;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3c980230  (([Ljava/lang/Object;)La/CJm;)
    // lift confidence: low
    private CJm e(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v29;
            long v36;
            long v38;
            long v41;
            long v47;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v71;
            long v72;

        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (arg0.length <= 0) {
            // goto LABEL_39;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_39:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_36;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(74916, v72))) == 0) {
            v36 = Object.lookup();
            return null;
            v38 = new Class[3];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v47 = MethodType.methodType();
            v71 = v36.findStatic();
            return null;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "u";
            v61[2] = v59;
            v72 = InternalUtil.invokeMethodHandle();
            v72 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(a1, 74916, v67);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (self.s != 0) {
            v29 = self.s.R();
            if (v29 != 0) {
                v29.w();
                return null;
            }
            // goto LABEL_36;
            return null;
        }
        // label LABEL_36:
        // goto LABEL_39;
    }

    // native EA: 0x46ef3c980e70  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void n(Object[] arg0) {
            long v10;
            long v14;
            long v20;
            long v36;
            long v38;
            long v41;
            long v44;
            long v52;
            long v55;
            long v59;
            long v65;
            long v67;
            long v69;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;

        if (((int)(NativeSupport.raw(74919, v75))) == 0) {
            v14 = Object.lookup();
            v20 = new Class[1];
            v20[0] = Object.class;
            v78 = MethodType.methodType();
            v76 = new Class[0];
            v67 = (int)(((int)(v76 >>> 32)) >>> 32);
            v74 = MethodType.methodType();
            v67 = 9;
            v36 = MethodHandleNatives.linkMethodHandleConstant();
            v38 = new Class[1];
            v38[0] = Runnable.class;
            v77 = MethodType.methodType();
            return;
            v41 = new Class[6];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v41[3] = MethodType.class;
            v41[4] = MethodHandle.class;
            v41[5] = MethodType.class;
            v52 = MethodType.methodType();
            return;
            v74 = v14.findStatic();
            return;
            v69 = new Class[0];
            v55 = MethodType.methodType();
            v59 = new Object[6];
            v59[0] = v14;
            v59[1] = "accept";
            v59[2] = v55;
            v59[3] = v78;
            v59[4] = v36;
            v59[5] = v77;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 74919, v65);
        }
        new Object[0];
        v10 = InternalUtil.invokeSpread();
        if (self.O != 0) {
            self.O.forEach(v10);
        }
    }

    // native EA: 0x46ef3c981b60  ((JLa/CEr;)V)
    // lift confidence: low
    private void I(long arg0, CEr arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v28;
            long v29;
            long v30;
            long v32;
            long v34;
            long v35;
            long v41;
            long v42;
            long v46;
            long v48;
            long v50;
            long v57;
            long v61;
            long v69;
            long v71;
            long v77;
            long v79;
            long v80;
            long v85;
            long v86;
            long v87;
            long v90;
            long v93;
            long v96;
            long v100;
            long v102;
            long v108;
            long v109;
            long v114;
            long v116;
            long v119;
            long v120;
            long v123;
            long v124;
            long v130;
            long v131;
            long v135;
            long v137;
            long v138;
            long v144;
            long v151;
            long v153;
            long v159;
            long v160;
            long v165;
            long v167;
            long v170;
            long v171;
            long v174;
            long v179;
            long v180;
            long v184;
            long v185;
            long v188;
            long v190;
            long v197;
            long v202;
            long v211;
            long v213;
            long v219;
            long v221;
            long v224;
            long v227;
            long v231;
            long v232;
            long v236;
            long v241;
            long v242;
            long v243;
            long v244;
            long v250;
            long v257;
            long v258;
            long v259;
            long v260;
            long v267;
            long v268;
            long v269;
            long v276;
            long v277;
            long v278;
            long v286;
            long v288;
            long v292;
            long v293;
            long v296;
            long v302;
            long v306;
            long v312;
            long v316;
            long v319;
            long v321;
            long v325;
            Object[] v326 = new Object[5];
            long v327;
            long v330;

        v11 = MO.b ^ arg0;
        if (((int)(NativeSupport.raw(74920, v327))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v330 = v48.findStatic();
            return;
            v61 = new Class[2];
            v61[0] = Long.TYPE;
            v61[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v48;
            v71[1] = "u";
            v71[2] = v69;
            v327 = InternalUtil.invokeMethodHandle();
            v327 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v327);
            v327 = sub_46EF4360ED20(a1, 74920, v77);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (CNF.class == 0) {
            // goto LABEL_19;
        }
        if (CNF.class == 0) {
            // goto LABEL_19;
        }
        v28 = env;
        v325 = NativeSupport.raw(a1, CNF.class, CNF.V);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (CEr.class == 0) {
            // goto LABEL_19;
        }
        if (self.ox == 0) {
            // goto LABEL_19;
        }
        if (arg1 == 0) {
            // goto LABEL_129;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Y.class == 0) {
            // goto LABEL_19;
        }
        if (self.ordinal == 0) {
            // goto LABEL_19;
        }
        if ((arg1.ox()) == 0) {
            // goto LABEL_129;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v29 = NativeSupport.exceptionOccurred();
            // label LABEL_20:
            v32 = env;
            if (MatchException.class == 0) {
                // goto LABEL_337;
            }
            if ((NativeSupport.raw(a1, v29, MatchException.class)) == 0) {
                // goto LABEL_338;
            }
            // goto LABEL_22;
        }
        if (v325 != 0) {
            if ((((int)(arg1.ox().ordinal())) < v325.length) && (((int)(arg1.ox().ordinal())) >= 0)) {
                v85 = v11 ^ 0x6F3153018E00;
                v86 = v11 ^ 0x212269F85EB4;
                v87 = GetPrimitiveArrayCritical(v325, 0);
                v325 = *(v87 + (4 * ((int)(arg1.ox().ordinal()))));
                ReleasePrimitiveArrayCritical(v325, v87, 2);
                switch ((int)v325) {
                    case 1:
                        if (CEr.class == 0) {
                            // goto LABEL_224;
                        }
                        if (self.im == 0) {
                            // goto LABEL_224;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_84;
                        }
                        if (MO.class == 0) {
                            // goto LABEL_224;
                        }
                        if (self.P == 0) {
                            // goto LABEL_224;
                        }
                        self.P(arg1.im());
                        if (NativeSupport.hasException()) {
                            // label LABEL_84:
                            v30 = NativeSupport.exceptionOccurred();
                            v90 = env;
                            if ((NativeSupport.raw(a1, v30, MatchException.class)) == 0) {
                                if ((v30 instanceof MatchException) == 0) {
                                    // goto LABEL_338;
                                }
                                // goto LABEL_110;
                            }
                            // goto LABEL_22;
                            // goto LABEL_329;
                        }
                        if (v23 != 0) {
                            return;
                        }
                        // goto LABEL_213;
                        v231 = env;
                        if (NullPointerException.class == 0) {
                            v232 = NativeSupport.raw(a1);
                            // label LABEL_225:
                            v90 = env;
                            if ((NativeSupport.raw(a1, v232, MatchException.class)) == 0) {
                                if ((v232 instanceof MatchException) == 0) {
                                    // goto LABEL_338;
                                }
                                // label LABEL_110:
                                // goto LABEL_111;
                            }
                            // label LABEL_22:
                            if (((int)(NativeSupport.raw(74921, v327))) != 0) {
                                // goto LABEL_23;
                            }
                            // label LABEL_65:
                            v80 = NativeSupport.exceptionOccurred();
                            // label LABEL_108:
                            v32 = env;
                            if (MatchException.class == 0) {
                                // goto LABEL_337;
                            }
                            if ((NativeSupport.raw(a1, v80, MatchException.class)) == 0) {
                                // goto LABEL_338;
                            }
                            // goto LABEL_110;
                            v34 = env;
                            if (Class.class == 0) {
                                // goto LABEL_107;
                            }
                            v93 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v34 = env;
                            // label LABEL_107:
                            v80 = NativeSupport.raw(a1);
                            // goto LABEL_108;
                            NativeSupport.raw(a1, v93, 2, v96);
                            if (methodType == 0) {
                                // goto LABEL_65;
                            }
                            v100 = Object.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_65;
                            }
                            // goto LABEL_65;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_65;
                            }
                            v102 = env;
                            if (self.findStatic == 0) {
                                v80 = NativeSupport.raw(a1);
                                // goto LABEL_108;
                            }
                            v319 = NativeSupport.raw(a1, "c");
                            v79.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_65;
                            }
                            if (MatchException.class == 0) {
                                // label LABEL_201:
                                NativeSupport.exceptionOccurred();
                                // label LABEL_330:
                                // goto LABEL_338;
                            }
                            v108 = env;
                            v109 = NativeSupport.raw(a1, 3, Class.class, 0, v319, v100);
                            v108 = env;
                            NativeSupport.raw(a1, v109, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_106;
                            }
                            v114 = env;
                            if (Long.TYPE == 0) {
                                v120 = NativeSupport.raw(a1);
                                // goto LABEL_353;
                            }
                            v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v109[1] = v116;
                            v109[2] = Long.TYPE;
                            // label LABEL_106:
                            // label LABEL_353:
                            if ((v120 instanceof MatchException) == 0) {
                                // goto LABEL_365;
                            }
                            // label LABEL_111:
                            if (((int)(NativeSupport.raw(74922, v327))) != 0) {
                                // goto LABEL_112;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_128;
                            }
                            if (lookup == 0) {
                                // goto LABEL_128;
                            }
                            v137 = Object.lookup();
                            // goto LABEL_128;
                            v123 = env;
                            if (Class.class == 0) {
                                // goto LABEL_152;
                            }
                            v144 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v123 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_152;
                            }
                            NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
                            v123 = env;
                            if (String.class == 0) {
                                // goto LABEL_152;
                            }
                            NativeSupport.raw(a1, v144, 1, String.class);
                            v123 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_152;
                            }
                            NativeSupport.raw(a1, v144, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_128;
                            }
                            v151 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_128;
                            }
                            // goto LABEL_128;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_128;
                            }
                            v153 = env;
                            if (self.findStatic == 0) {
                                v138 = NativeSupport.raw(a1);
                                // goto LABEL_153;
                            }
                            v321 = NativeSupport.raw(a1, "c");
                            v137.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_128;
                            }
                            v159 = env;
                            v160 = NativeSupport.raw(a1, 3, Class.class, 0, v321, v151);
                            v159 = env;
                            NativeSupport.raw(a1, v160, 0, Object.class);
                            if (Long.class == 0) {
                                // label LABEL_151:
                                v171 = NativeSupport.exceptionOccurred();
                                // goto LABEL_363;
                            }
                            v165 = env;
                            if (Long.TYPE == 0) {
                                v171 = NativeSupport.raw(a1);
                                // goto LABEL_363;
                            }
                            v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v160[1] = v167;
                            v160[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_151;
                            }
                            v170 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_151;
                            }
                            v159 = env;
                            v306 = NativeSupport.raw(a1, 3, Object.class, 0, v160);
                            v306[0] = v137;
                            v306[1] = "u";
                            v306[2] = v170;
                            v327 = InternalUtil.invokeMethodHandle();
                            v327 = InternalUtil.spreadOf();
                            v312 = NewGlobalRef(v327);
                            v327 = sub_46EF4360ED20(a1, 74922, v312);
                            // label LABEL_112:
                            v123 = env;
                            v124 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v124[0] = v120;
                            if (Long.class == 0) {
                                // goto LABEL_128;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_128;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_128;
                            }
                            v130 = Long.valueOf();
                            v124[1] = v130;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_128;
                            }
                            v131 = Long.valueOf();
                            v124[2] = v131;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_128;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_128;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_128;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_128;
                            }
                            v135 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_128;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_128;
                            }
                            if (v135 != 0) {
                                Throw();
                                // label LABEL_128:
                                v138 = NativeSupport.exceptionOccurred();
                                // goto LABEL_153;
                            }
                            v224 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_128;
                            v138 = NativeSupport.raw(a1);
                            // label LABEL_153:
                            v32 = env;
                            if ((NativeSupport.raw(a1, v138, MatchException.class)) != 0) {
                                // label LABEL_155:
                                // label LABEL_156:
                                if (((int)(NativeSupport.raw(74923, v327))) == 0) {
                                    v188 = Object.lookup();
                                    return;
                                    v190 = new Class[3];
                                    v190[0] = MethodHandles.Lookup.class;
                                    v190[1] = String.class;
                                    v190[2] = MethodType.class;
                                    v197 = MethodType.methodType();
                                    return;
                                    v188.findStatic();
                                    return;
                                    v202 = new Class[3];
                                    v202[0] = Object.class;
                                    v202[1] = Long.TYPE;
                                    v202[2] = Long.TYPE;
                                    v211 = MethodType.methodType();
                                    v213 = new Object[3];
                                    v213[0] = v188;
                                    v213[1] = "u";
                                    v213[2] = v211;
                                    v327 = InternalUtil.invokeMethodHandle();
                                    v327 = InternalUtil.spreadOf();
                                    v219 = NewGlobalRef(v327);
                                    v327 = sub_46EF4360ED20(a1, 74923, v219);
                                }
                                v174 = new Object[3];
                                v174[0] = v138;
                                v179 = Long.valueOf();
                                v174[1] = v179;
                                v180 = Long.valueOf();
                                v174[2] = v180;
                                v184 = InternalUtil.invokeSpread();
                                if (v184 == 0) {
                                    return;
                                }
                                v185 = env;
                                // label LABEL_339:
                                NativeSupport.raw(a1);
                                return;
                            }
                            // label LABEL_338:
                            v185 = env;
                            // goto LABEL_339;
                            // label LABEL_337:
                            NativeSupport.raw(a1);
                            // goto LABEL_338;
                            // label LABEL_152:
                            v138 = NativeSupport.raw(a1);
                            // goto LABEL_153;
                            // goto LABEL_151;
                            v171 = NativeSupport.raw(a1);
                            // label LABEL_363:
                            if ((v171 instanceof MatchException) != 0) {
                                // goto LABEL_156;
                            }
                            // label LABEL_365:
                            v185 = env;
                            // goto LABEL_339;
                            // goto LABEL_201;
                            v108 = env;
                            v296 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
                            v296[0] = v79;
                            v296[1] = "u";
                            v296[2] = v119;
                            v327 = InternalUtil.invokeMethodHandle();
                            v327 = InternalUtil.spreadOf();
                            v302 = NewGlobalRef(v327);
                            v327 = sub_46EF4360ED20(a1, 74921, v302);
                            // label LABEL_23:
                            v34 = env;
                            v35 = NativeSupport.raw(a1, 3, Object.class, 0, v13);
                            v35[0] = v171;
                            v41 = Long.valueOf();
                            v35[1] = v41;
                            v42 = Long.valueOf();
                            v35[2] = v42;
                            v46 = InternalUtil.invokeSpread();
                            if (v46 != 0) {
                                Throw();
                            } else {
                                v221 = env;
                                if (NullPointerException.class == 0) {
                                    v80 = NativeSupport.raw(a1);
                                    // goto LABEL_108;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_65;
                            // goto LABEL_107;
                            // goto LABEL_106;
                            v120 = NativeSupport.raw(a1);
                            // goto LABEL_353;
                            // label LABEL_329:
                            NativeSupport.raw(a1);
                            // goto LABEL_330;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_224:
                        v232 = NativeSupport.exceptionOccurred();
                        // goto LABEL_225;
                    case 2:
                        // label LABEL_213:
                        if (arg1 != 0) {
                            if (NativeSupport.hasException()) {
                                // label LABEL_217:
                                v227 = NativeSupport.exceptionOccurred();
                                // goto LABEL_218;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_217;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_217;
                            }
                            v241 = env;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_217;
                            }
                            v242 = NativeSupport.raw(a1, Long.class, Long.valueOf);
                            v85[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_217;
                            }
                            v243 = arg1.im();
                            v244 = arg1.im();
                            if ((arg1.im()) == 0) {
                                // goto LABEL_368;
                            }
                            v244[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_217;
                            }
                            if (MO.class == 0) {
                                // goto LABEL_217;
                            }
                            if (self.k == 0) {
                                // goto LABEL_217;
                            }
                            if (self == 0) {
                                // label LABEL_368:
                                v316 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_217;
                                v227 = NativeSupport.raw(a1);
                                // label LABEL_218:
                                v90 = env;
                                if ((NativeSupport.raw(a1, v227, MatchException.class)) == 0) {
                                    if ((v227 instanceof MatchException) == 0) {
                                        // goto LABEL_338;
                                    }
                                    // goto LABEL_155;
                                }
                                // goto LABEL_110;
                                // goto LABEL_329;
                            }
                            self.k(arg1.im());
                            if (NativeSupport.hasException()) {
                                // goto LABEL_217;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_217;
                            }
                            // goto LABEL_217;
                            if (Long.class == 0) {
                                // goto LABEL_217;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_217;
                            }
                            v241 = env;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_217;
                            }
                            v250 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                            v86[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_217;
                            }
                            if (MO.class == 0) {
                                // goto LABEL_217;
                            }
                            if (self.C == 0) {
                                // goto LABEL_217;
                            }
                            self.C(v86);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_217;
                            }
                            if (v23 != 0) {
                                return;
                            }
                            // label LABEL_256:
                            if (CEr.class == 0) {
                                // goto LABEL_333;
                            }
                            if (self.im == 0) {
                                // goto LABEL_333;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_333;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_333;
                            }
                            // goto LABEL_333;
                            if (Long.class == 0) {
                                // goto LABEL_333;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_333;
                            }
                            v257 = env;
                            if (Long.valueOf == 0) {
                                // goto LABEL_367;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_333;
                            }
                            v258 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                            v85[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_333;
                            }
                            v259 = arg1.im();
                            v260 = arg1.im();
                            if ((arg1.im()) != 0) {
                                v260[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_333;
                                }
                                if (MO.class == 0) {
                                    // goto LABEL_333;
                                }
                                if (self.k == 0) {
                                    // goto LABEL_333;
                                }
                                self.k(arg1.im());
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_333;
                                }
                                if (CEr.class == 0) {
                                    // goto LABEL_333;
                                }
                                if (self.im == 0) {
                                    // goto LABEL_333;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_333;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_333;
                                }
                                // goto LABEL_333;
                                if (Long.class == 0) {
                                    // goto LABEL_333;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_333;
                                }
                                v257 = env;
                                if (Long.valueOf == 0) {
                                    // goto LABEL_367;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_333;
                                }
                                v267 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v11 ^ 0x5224CF552F5B[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_333;
                                }
                                v268 = arg1.im();
                                v269 = arg1.im();
                                if ((arg1.im()) != 0) {
                                    v269[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_333;
                                    }
                                    if (MO.class == 0) {
                                        // goto LABEL_333;
                                    }
                                    if (self.B == 0) {
                                        // goto LABEL_333;
                                    }
                                    self.B(arg1.im());
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_333;
                                    }
                                    if (CEr.class == 0) {
                                        // goto LABEL_333;
                                    }
                                    if (self.im == 0) {
                                        // goto LABEL_333;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_333;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_333;
                                    }
                                    // goto LABEL_333;
                                    if (Long.class == 0) {
                                        // goto LABEL_333;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_333;
                                    }
                                    v257 = env;
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_367;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_333;
                                    }
                                    v276 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v11 ^ 0x4A5B86F4126E[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_333;
                                    }
                                    v277 = arg1.im();
                                    v278 = arg1.im();
                                    if ((arg1.im()) != 0) {
                                        v278[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_333;
                                        }
                                        if (MO.class == 0) {
                                            // goto LABEL_333;
                                        }
                                        if (self.J == 0) {
                                            // goto LABEL_333;
                                        }
                                        self.J(arg1.im());
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_333;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_333;
                                        }
                                        // goto LABEL_333;
                                        if (self.n == 0) {
                                            // goto LABEL_333;
                                        }
                                        self.n(new Object[(int)0]);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_333;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_333;
                                        }
                                        // goto LABEL_333;
                                        if (Long.class == 0) {
                                            // goto LABEL_333;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_333;
                                        }
                                        v257 = env;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_333;
                                        }
                                        v286 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                                        v86[0] = /*value unresolved*/ null;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_333;
                                        }
                                        if (MO.class == 0) {
                                            // goto LABEL_333;
                                        }
                                        if (self.C == 0) {
                                            // goto LABEL_333;
                                        }
                                        self.C(v86);
                                        return;
                                        // goto LABEL_333;
                                        // goto LABEL_331;
                                        // label LABEL_367:
                                        v293 = NativeSupport.raw(a1);
                                        // goto LABEL_334;
                                    }
                                }
                            }
                            // label LABEL_331:
                            v292 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_333:
                            v293 = NativeSupport.exceptionOccurred();
                            // goto LABEL_334;
                            v293 = NativeSupport.raw(a1);
                            // label LABEL_334:
                            v32 = env;
                            if ((NativeSupport.raw(a1, v293, MatchException.class)) == 0) {
                                // goto LABEL_338;
                            }
                            // goto LABEL_155;
                            // goto LABEL_337;
                            // goto LABEL_368;
                            v227 = NativeSupport.raw(a1);
                            // goto LABEL_218;
                        } else {
                            v236 = env;
                            if (NullPointerException.class == 0) {
                                v288 = NativeSupport.raw(a1);
                                // label LABEL_325:
                                v90 = env;
                                if ((NativeSupport.raw(a1, v288, MatchException.class)) == 0) {
                                    if ((v288 instanceof MatchException) == 0) {
                                        // goto LABEL_338;
                                    }
                                    // goto LABEL_155;
                                }
                                // goto LABEL_110;
                                // goto LABEL_329;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        v288 = NativeSupport.exceptionOccurred();
                        // goto LABEL_325;
                    case 3:
                        // goto LABEL_256;
                    default:
                        return;
                }
            }
        } else {
            // label LABEL_129:
        }
        v28 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_19;
        v29 = NativeSupport.raw(a1);
        // goto LABEL_20;
    }

    // native EA: 0x46ef3c985b20  ((La/fr;)V)
    // lift confidence: low
    public void P(fr arg0) {
            long v10;
            long v15;
            long v22;
            long v30;
            long v40;
            long v46;

        v10 = MO.b ^ 0x3F8CD1A282BF;
        v15 = Long.valueOf(v10);
        v10[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_67;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_67;
        }
        self.k(arg0);
        return;
        v22 = Long.valueOf(MO.b ^ 0x2994DF623E4);
        // [invalid target] MO.b ^ 0x2994DF623E4[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_67;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_67;
        }
        self.B(arg0);
        return;
        v30 = Long.valueOf(MO.b ^ 0x1AE604571ED1);
        // [invalid target] MO.b ^ 0x1AE604571ED1[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_67;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_67;
        }
        self.J(arg0);
        return;
        if (self == 0) {
            // goto LABEL_67;
        }
        self.n(new Object[(int)0]);
        return;
        v40 = Long.valueOf(MO.b ^ 0x719FEB5B520B);
        // [invalid target] MO.b ^ 0x719FEB5B520B[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_67:
            return;
        }
        self.C(MO.b ^ 0x719FEB5B520B);
        v46 = Long.valueOf(MO.b ^ 0x26B0D8E8C2DA);
        // [invalid target] MO.b ^ 0x26B0D8E8C2DA[0] = /*value unresolved*/ null;
        self.r(MO.b ^ 0x26B0D8E8C2DA);
        return;
        // goto LABEL_67;
    }

    // native EA: 0x46ef3c9867e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void r(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v56;
            long v59;
            long v64;
            long v65;
            long v69;
            int v72;
            int v79;
            long v87;
            long v88;
            long v94;
            long v107;
            long v109;
            long v116;
            long v121;
            long v127;
            long v130;
            long v132;
            long v138;
            long v140;
            long v142;
            long v149;
            long v155;
            long v161;
            long v164;
            long v166;
            long v170;
            long v172;
            long v174;
            long v181;
            long v192;
            long v195;
            long v197;
            long v201;
            long v204;
            long v210;
            long v214;
            long v217;
            long v226;
            long v228;
            long v234;
            int v236;
            long v238;
            long v240;
            long v247;
            long v252;
            long v261;
            long v263;
            long v269;
            long v271;
            long v276;
            long v277;
            long v281;
            int v283;
            long v317;
            long v318;
            int v324;
            int v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v355;
            long v360;
            long v369;
            long v371;
            long v377;
            long v379;
            long v384;
            long v385;
            long v389;
            int v394;
            long v411;
            long v420;
            long v423;
            long v425;
            long v432;
            long v437;
            long v446;
            long v448;
            long v454;
            long v456;
            long v461;
            long v462;
            long v466;
            long v474;
            long v476;
            long v483;
            long v488;
            long v497;
            long v499;
            long v505;
            long v507;
            long v512;
            long v513;
            long v517;
            long v518;
            long v546;
            long v547;
            long v548;
            Object[] v549 = new Object[6];
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v556;
            long v560;

        if (arg0 == 0) {
            // goto LABEL_109;
        }
        if (arg0.length <= 0) {
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_109;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_106;
        }
        if (Long.class == 0) {
            // goto LABEL_109;
        }
        if (self.longValue == 0) {
            // goto LABEL_109;
        }
        if (arg0[0] == 0) {
            // goto LABEL_512;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        v11 = arg0[0].longValue();
        if (MO.class == 0) {
            // goto LABEL_109;
        }
        if (MO.b == 0) {
            // goto LABEL_109;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_109;
        }
        v15 = MO.b ^ v11;
        if (((int)(NativeSupport.raw(74925, v546))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v107 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v109 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v109[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_109;
            }
            v109[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v109[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            if (self.findStatic == 0) {
                // goto LABEL_109;
            }
            v547 = v107.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v121 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_109;
            }
            v127 = GetStaticObjectField(Long.class);
            v121[0] = v127;
            v121[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v130 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            v132 = new Object[3];
            v132[0] = v107;
            v132[1] = "u";
            v132[2] = v130;
            if (InternalUtil.class == 0) {
                // goto LABEL_109;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_109;
            }
            v546 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_109;
            }
            v546 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v138 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 74925, v138);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(74926, v546))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v140 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v142 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v142[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_109;
            }
            v142[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v142[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (MO.class == 0) {
                // goto LABEL_109;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            if (self.findStatic == 0) {
                // goto LABEL_109;
            }
            v547 = v140.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v155 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_109;
            }
            v161 = GetStaticObjectField(Long.class);
            v155[0] = v161;
            v155[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            v166 = new Object[3];
            v166[0] = v140;
            v166[1] = "u";
            v166[2] = v164;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_109;
            }
            v546 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_109;
            }
            v546 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v170 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 74926, v170);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(74928, v546))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v172 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v174 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v174[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_109;
            }
            v174[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v174[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            if (self.findStatic == 0) {
                // goto LABEL_109;
            }
            v552 = v172.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (Class.class == 0) {
                // goto LABEL_109;
            }
            v553 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_109;
            }
            v192 = GetStaticObjectField(Long.class);
            v553[0] = v192;
            v553[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_109;
            }
            v195 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            v197 = new Object[3];
            v197[0] = v172;
            v197[1] = "u";
            v197[2] = v195;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_109;
            }
            v546 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_109;
            }
            v546 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v201 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 74928, v201);
        }
        v41 = new Object[2];
        v46 = Long.valueOf();
        v41[0] = v46;
        v47 = Long.valueOf();
        v41[1] = v47;
        v51 = InternalUtil.invokeSpread();
        if (v39 != 0) {
            if (v51 != 0) {
                v56 = new ArrayList();
                if (v56 != 0) {
                    if (v56 == 0) {
                        // goto LABEL_512;
                    }
                    super.<init>();
                    if (((int)(NativeSupport.raw(74933, v546))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_109;
                        }
                        if (lookup == 0) {
                            // goto LABEL_109;
                        }
                        v552 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        // goto LABEL_109;
                        if (Class.class == 0) {
                            // goto LABEL_109;
                        }
                        v204 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_109;
                        }
                        v204[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_109;
                        }
                        v204[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_109;
                        }
                        v204[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_109;
                        }
                        v210 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (MO.class == 0) {
                            // goto LABEL_109;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_109;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_109;
                        }
                        v554 = v552.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (List.class == 0) {
                            // goto LABEL_109;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_109;
                        }
                        v214 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_109;
                        }
                        v217 = env;
                        NativeSupport.raw(a1, v214, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_109;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_109;
                        }
                        v214[1] = Long.TYPE;
                        v214[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_109;
                        }
                        v226 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_109;
                        }
                        v228 = new Object[3];
                        v228[0] = v552;
                        v228[1] = "U";
                        v228[2] = v226;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_109;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_109;
                        }
                        v546 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_109;
                        }
                        v546 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        v234 = NewGlobalRef(v546);
                        v546 = sub_46EF4360ED20(a1, 74933, v234);
                    }
                    v59 = new Object[3];
                    v59[0] = v51;
                    v64 = Long.valueOf();
                    v59[1] = v64;
                    v65 = Long.valueOf();
                    v59[2] = v65;
                    v69 = InternalUtil.invokeSpread();
                    if (v69 == 0) {
                        // goto LABEL_512;
                    }
                    v548 = v69.iterator();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_109;
                    }
                    v560 = v15 ^ 0x41777E9E3123;
                    if (v15 >= 0) {
                        v72 = -(v15 != 0);
                    }
                    while (1) {
                        v556 = 0;
                        if (self.hasNext == 0) {
                            // goto LABEL_109;
                        }
                        if (v548 == 0) {
                            // goto LABEL_512;
                        }
                        v548 = (int)(v548.hasNext());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (((int)v548) == 0) {
                            break;
                        }
                        if (v72 < 0) {
                            if (v27 == 0) {
                                // goto LABEL_265;
                            }
                            if (self.next == 0) {
                                // goto LABEL_109;
                            }
                            if (v548 == 0) {
                                // goto LABEL_483;
                            }
                            v548 = v548.next();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_109;
                            }
                        }
                        if (sI.class == 0) {
                            // goto LABEL_109;
                        }
                        if ((v548 instanceof sI) == 0) {
                            // label LABEL_304:
                            // goto LABEL_484;
                        }
                        if (sI.class == 0) {
                            // goto LABEL_109;
                        }
                        if (self.k == 0) {
                            // goto LABEL_109;
                        }
                        if (v548 == 0) {
                            // goto LABEL_483;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_109;
                        }
                        // goto LABEL_109;
                        v87 = v548.k();
                        v88 = v548.k();
                        v550 = 2;
                        if ((v548.k()) == 0) {
                            // goto LABEL_483;
                        }
                        v88[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (v56 == 0) {
                            // goto LABEL_483;
                        }
                        v56[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_109;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_109;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        v94 = Long.valueOf(v560);
                        v560[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (MO.class == 0) {
                            // goto LABEL_109;
                        }
                        if (self.N == 0) {
                            // goto LABEL_109;
                        }
                        if (self == 0) {
                            // goto LABEL_483;
                        }
                        self.N(v560);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (v27 == 0) {
                            break;
                        }
                        if (((int)v556) >= 0xFF) {
                        } else {
                            v79 = v556 + 1;
                        }
                        if (Iterator.class == 0) {
                            // goto LABEL_109;
                        }
                    }
                    if (v15 > 0) {
                        v236 = -(v15 != 1);
                    }
                    if (v15 <= 0) {
                        // goto LABEL_314;
                    }
                    if (((int)(NativeSupport.raw(74935, v546))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_109;
                        }
                        if (lookup == 0) {
                            // goto LABEL_109;
                        }
                        v238 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        // goto LABEL_109;
                        if (Class.class == 0) {
                            // goto LABEL_109;
                        }
                        v240 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_109;
                        }
                        v240[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_109;
                        }
                        v240[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_109;
                        }
                        v240[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_109;
                        }
                        v247 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        // goto LABEL_109;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_109;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_109;
                        }
                        v238.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        // goto LABEL_109;
                        if (Class.class == 0) {
                            // goto LABEL_109;
                        }
                        v252 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_109;
                        }
                        v252[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_109;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_109;
                        }
                        v252[1] = Long.TYPE;
                        v252[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_109;
                        }
                        v261 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_109;
                        }
                        v263 = new Object[3];
                        v263[0] = v238;
                        v263[1] = "U";
                        v263[2] = v261;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_109;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_109;
                        }
                        v546 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_109;
                        }
                        v546 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_109;
                        }
                        v269 = NewGlobalRef(v546);
                        v546 = sub_46EF4360ED20(a1, 74935, v269);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_109;
                    }
                    v271 = new Object[3];
                    v271[0] = v51;
                    if (Long.class == 0) {
                        // goto LABEL_109;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_109;
                    }
                    v276 = Long.valueOf();
                    v271[1] = v276;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    v277 = Long.valueOf();
                    v271[2] = v277;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_109;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_109;
                    }
                    v281 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    if (List.class == 0) {
                        // goto LABEL_109;
                    }
                    if (self.iterator == 0) {
                        // goto LABEL_109;
                    }
                    if (v281 == 0) {
                        // goto LABEL_483;
                    }
                    v548 = v281.iterator();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_109;
                    }
                    // label LABEL_265:
                    if (Iterator.class == 0) {
                        // goto LABEL_109;
                    }
                    if (v15 <= 0x2069653701E617AC) {
                        v283 = -(v15 != 0x2069653701E617AC);
                    }
                    do {
                        if (self.hasNext == 0) {
                            break;
                        }
                        if (v548 == 0) {
                            // goto LABEL_483;
                        }
                        v548 = (int)(v548.hasNext());
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (((int)v548) == 0) {
                            // goto LABEL_313;
                        }
                        if (self.next == 0) {
                            break;
                        }
                        if (v548 == 0) {
                            // goto LABEL_483;
                        }
                        v548 = v548.next();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (int[].class == 0) {
                            break;
                        }
                        if ((v548 instanceof int[]) == 0) {
                            // goto LABEL_304;
                        }
                        if (v15 < 0) {
                            // goto LABEL_295;
                        }
                        while (1) {
                            v551 = v556;
                            if (v39 == 0) {
                                // goto LABEL_488;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_311;
                            }
                            // goto LABEL_311;
                            if (v548 == 0) {
                                // goto LABEL_309;
                            }
                            v548[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_311;
                            }
                            if (v56 == 0) {
                                // goto LABEL_309;
                            }
                            v56[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_311;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_311;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_311;
                            }
                            v317 = env;
                            if (Long.valueOf == 0) {
                                v342 = NativeSupport.raw(a1);
                                // goto LABEL_390;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_311;
                            }
                            v318 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                            v560[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_311;
                            }
                            if (MO.class == 0) {
                                // goto LABEL_311;
                            }
                            if (self.N == 0) {
                                // goto LABEL_311;
                            }
                            if (self == 0) {
                                // label LABEL_309:
                                v344 = env;
                                if (NullPointerException.class != 0) {
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_311:
                                    v342 = NativeSupport.exceptionOccurred();
                                } else {
                                    v342 = NativeSupport.raw(a1);
                                }
                                // label LABEL_390:
                                v420 = env;
                                if (MatchException.class == 0) {
                                    NativeSupport.raw(a1);
                                } else {
                                    if ((NativeSupport.raw(a1, v342, MatchException.class)) != 0) {
                                        if (((int)(NativeSupport.raw(74937, v546))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_109;
                                            }
                                            v474 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            // goto LABEL_109;
                                            if (Class.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            v476 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            v476[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            v476[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            v476[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_109;
                                            }
                                            v483 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            // goto LABEL_109;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            if (self.findStatic == 0) {
                                                // goto LABEL_109;
                                            }
                                            v474.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            // goto LABEL_109;
                                            if (Class.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            v488 = new Class[3];
                                            if (Object.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            v488[0] = Object.class;
                                            if (Long.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_109;
                                            }
                                            v488[1] = Long.TYPE;
                                            v488[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            v497 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            v499 = new Object[3];
                                            v499[0] = v474;
                                            v499[1] = "u";
                                            v499[2] = v497;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_109;
                                            }
                                            v546 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_109;
                                            }
                                            v546 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            v505 = NewGlobalRef(v546);
                                            v546 = sub_46EF4360ED20(a1, 74937, v505);
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_109;
                                        }
                                        v507 = new Object[3];
                                        v507[0] = v342;
                                        if (Long.class == 0) {
                                            // goto LABEL_109;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_109;
                                        }
                                        v512 = Long.valueOf();
                                        v507[1] = v512;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_109;
                                        }
                                        v513 = Long.valueOf();
                                        v507[2] = v513;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_109;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_109;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_109;
                                        }
                                        v517 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_109;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_109;
                                        }
                                        if (v517 != 0) {
                                            v518 = env;
                                            // label LABEL_487:
                                            NativeSupport.raw(a1);
                                            // goto LABEL_109;
                                        }
                                        // label LABEL_483:
                                        // label LABEL_484:
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_109;
                                        }
                                        // goto LABEL_108;
                                    }
                                }
                                v518 = env;
                                // goto LABEL_487;
                            }
                            v517.N(0xC2D6EA99848A2E90);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_311;
                            }
                            // label LABEL_295:
                            if (v39 != 0) {
                                break;
                            }
                            v548 = __PAIR64__((int)(v15 >>> 32), v283);
                            if (v283 < 0) {
                                // label LABEL_313:
                                // label LABEL_314:
                                v554 = v551;
                                if (((int)(NativeSupport.raw(74938, v546))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_109;
                                    }
                                    v346 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    // goto LABEL_109;
                                    if (Class.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    v348 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    v348[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    v348[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    v348[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_109;
                                    }
                                    v355 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    // goto LABEL_109;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_109;
                                    }
                                    v346.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    // goto LABEL_109;
                                    if (Class.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    v360 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    v360[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_109;
                                    }
                                    v360[1] = Long.TYPE;
                                    v360[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    v369 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    v371 = new Object[3];
                                    v371[0] = v346;
                                    v371[1] = "U";
                                    v371[2] = v369;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_109;
                                    }
                                    v546 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_109;
                                    }
                                    v546 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    v377 = NewGlobalRef(v546);
                                    v546 = sub_46EF4360ED20(a1, 74938, v377);
                                }
                                v379 = new Object[3];
                                v379[0] = v51;
                                v384 = Long.valueOf();
                                v379[1] = v384;
                                v385 = Long.valueOf();
                                v379[2] = v385;
                                v389 = InternalUtil.invokeSpread();
                                if (v389 == 0) {
                                    // goto LABEL_512;
                                }
                                v548 = v389.iterator();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_109;
                                }
                                if (Iterator.class == 0) {
                                    // goto LABEL_109;
                                }
                                while (1) {
                                    v556 = v554;
                                    if (self.hasNext == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (v548 == 0) {
                                        // goto LABEL_512;
                                    }
                                    v548 = (int)(v548.hasNext());
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    if (((int)v548) == 0) {
                                        // goto LABEL_393;
                                    }
                                    if (self.next == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (v548 == 0) {
                                        // goto LABEL_512;
                                    }
                                    v548 = v548.next();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    if (int[].class == 0) {
                                        // goto LABEL_109;
                                    }
                                    if ((v548 instanceof int[]) == 0) {
                                        break;
                                    }
                                    if (0 == 0) {
                                        do {
                                            // label LABEL_488:
                                            v547 = v556;
                                            if (j9.class == 0) {
                                                break;
                                            }
                                            if ((v548 instanceof j9) == 0) {
                                                // goto LABEL_501;
                                            }
                                            if (j9.class == 0) {
                                                break;
                                            }
                                            if (self.B == 0) {
                                                break;
                                            }
                                            if (v548 == 0) {
                                                // goto LABEL_512;
                                            }
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            if (C2.class == 0) {
                                                break;
                                            }
                                            if (self.H == 0) {
                                                break;
                                            }
                                            if (v39 == 0) {
                                                // goto LABEL_512;
                                            }
                                            break;
                                            if (((int)(v547 + 1)) < 0x100) {
                                                v340 = v547 + 1;
        }
                                            // label LABEL_503:
                                            if (Iterator.class == 0) {
                                                break;
                                            }
                                            if (self.hasNext == 0) {
                                                break;
                                            }
                                            if (v548 == 0) {
                                                // goto LABEL_512;
                                            }
                                            v548 = (int)(v548.hasNext());
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            if (((int)v548) == 0) {
                                                break;
                                            }
                                            if (self.next == 0) {
                                                break;
                                            }
                                            if (v548 == 0) {
                                                // goto LABEL_512;
                                            }
                                            v548 = v548.next();
                                        } while (!(NativeSupport.hasException()));
                                        // goto LABEL_109;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    // goto LABEL_109;
                                    v550 = 2;
                                    if (v548 == 0) {
                                        // goto LABEL_512;
                                    }
                                    v548[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    if (v547 == 0) {
                                        // goto LABEL_512;
                                    }
                                    v547[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    v411 = Long.valueOf(v560);
                                    v560[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    if (MO.class == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (self.N == 0) {
                                        // goto LABEL_109;
                                    }
                                    if (self == 0) {
                                        // goto LABEL_512;
                                    }
                                    self.N(v560);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_109;
                                    }
                                    if (0 == 0) {
                                        // label LABEL_393:
                                        if (C2.class == 0) {
                                            // goto LABEL_109;
                                        }
                                        if (self.D == 0) {
                                            // goto LABEL_109;
                                        }
                                        if (v39 != 0) {
                                            v548 = v39.D(v547);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            if (arg0 < 2) {
                                                // goto LABEL_441;
                                            }
                                            if (((int)(NativeSupport.raw(74939, v546))) == 0) {
                                                v423 = Object.lookup();
                                                v425 = new Class[3];
                                                v425[0] = MethodHandles.Lookup.class;
                                                v425[1] = String.class;
                                                v425[2] = MethodType.class;
                                                v432 = MethodType.methodType();
                                                v423.findStatic();
                                                v437 = new Class[3];
                                                v437[0] = Object.class;
                                                v437[1] = Long.TYPE;
                                                v437[2] = Long.TYPE;
                                                v446 = MethodType.methodType();
                                                v448 = new Object[3];
                                                v448[0] = v423;
                                                v448[1] = "U";
                                                v448[2] = v446;
                                                v546 = InternalUtil.invokeMethodHandle();
                                                v546 = InternalUtil.spreadOf();
                                                v454 = NewGlobalRef(v546);
                                                v546 = sub_46EF4360ED20(a1, 74939, v454);
                                                // goto LABEL_427;
                                                // goto LABEL_109;
                                            }
                                            // label LABEL_427:
                                            if (Object.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            v456 = new Object[3];
                                            v456[0] = v51;
                                            if (Long.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            if (Long.valueOf == 0) {
                                                // goto LABEL_109;
                                            }
                                            v461 = Long.valueOf();
                                            v456[1] = v461;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            v462 = Long.valueOf();
                                            v456[2] = v462;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            if (InternalUtil.invokeSpread == 0) {
                                                // goto LABEL_109;
                                            }
                                            v466 = InternalUtil.invokeSpread();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_109;
                                            }
                                            if (List.class == 0) {
                                                // goto LABEL_109;
                                            }
                                            if (self.iterator == 0) {
                                                // goto LABEL_109;
                                            }
                                            if (v466 != 0) {
                                                v548 = v466.iterator();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_109;
                                                }
                                                // label LABEL_441:
                                                // goto LABEL_503;
                                            }
                                        }
                                        // label LABEL_512:
                                        // label LABEL_107:
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_109;
                                        }
                                        // label LABEL_108:
                                        // goto LABEL_109;
                                    }
                                    if (((int)v556) >= 0xFF) {
                                    } else {
                                        v394 = v556 + 1;
                                    }
                                    if (Iterator.class == 0) {
                                        // goto LABEL_109;
                                    }
                                }
                                // label LABEL_501:
                                // label LABEL_106:
                                // goto LABEL_107;
                                // goto LABEL_109;
                            }
                            if (v551 <= 0xFE) {
                                v340 = v551 + 1;
                                // goto LABEL_488;
                            }
                        }
                        v324 = v551 + 1;
                        if (v324 >= 0x100) {
        }
                    } while (Iterator.class != 0);
                }
            }
        }
        // label LABEL_109:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3c98cdc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void N(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v36;
            long v37;
            long v38;
            long v40;
            long v42;
            long v43;
            long v49;
            long v50;
            long v54;
            long v56;
            long v58;
            long v61;
            long v67;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v91;
            long v98;
            long v100;
            long v105;
            long v106;
            long v111;
            long v113;
            long v116;
            long v117;
            long v124;
            long v129;
            long v132;
            long v137;
            long v138;
            long v142;
            long v145;
            long v147;
            long v154;
            long v159;
            long v168;
            long v170;
            long v176;
            long v178;
            long v184;
            long v189;
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;

        v197 = 2;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[2] instanceof int[]) == 0) {
            // label LABEL_51:
            // label LABEL_5:
            return;
        }
        v197 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_51;
        }
        if (arg0[0] != 0) {
            v196 = arg0[0].longValue();
            v19 = MO.b ^ v196;
            if (((int)(NativeSupport.raw(74927, v194))) == 0) {
                v56 = Object.lookup();
                return;
                v58 = new Class[3];
                v61 = env;
                NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
                v58[1] = String.class;
                v58[2] = MethodType.class;
                v67 = MethodType.methodType();
                v193 = v56.findStatic();
                return;
                v70 = new Class[2];
                v76 = GetStaticObjectField(Long.class);
                v70[0] = v76;
                v70[1] = Long.TYPE;
                v79 = MethodType.methodType();
                v81 = new Object[3];
                v81[0] = v56;
                v81[1] = "u";
                v81[2] = v79;
                v194 = InternalUtil.invokeMethodHandle();
                v194 = InternalUtil.spreadOf();
                v87 = NewGlobalRef(v194);
                v194 = sub_46EF4360ED20(a1, 74927, v87);
            }
            v21 = new Object[2];
            v26 = Long.valueOf();
            v21[0] = v26;
            v27 = Long.valueOf();
            v21[1] = v27;
            v31 = InternalUtil.invokeSpread();
            v36 = env;
            if (Pb.S == 0) {
                v37 = NativeSupport.raw(a1);
                // label LABEL_34:
                v40 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_140;
                }
                if ((NativeSupport.raw(a1, v37, MatchException.class)) == 0) {
                    // goto LABEL_141;
                }
                if (((int)(NativeSupport.raw(74929, v194))) != 0) {
                    // label LABEL_37:
                    v42 = env;
                    v43 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
                    v43[0] = v37;
                    if (Long.class == 0) {
                        // goto LABEL_121;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_121;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_121;
                    }
                    v49 = Long.valueOf();
                    v43[1] = v49;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_121;
                    }
                    v50 = Long.valueOf();
                    v43[2] = v50;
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
                    v54 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_121;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_121;
                    }
                    if (v54 != 0) {
                        Throw();
                        // label LABEL_121:
                        v124 = NativeSupport.exceptionOccurred();
                        // goto LABEL_122;
                    }
                    // goto LABEL_172;
                    // goto LABEL_117;
                }
                if (Object.class == 0) {
                    // goto LABEL_121;
                }
                if (lookup == 0) {
                    // goto LABEL_121;
                }
                v89 = Object.lookup();
                // goto LABEL_121;
                v42 = env;
                if (Class.class == 0) {
                    // goto LABEL_117;
                }
                v91 = NativeSupport.raw(a1, 3, Class.class, 0);
                v42 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_117;
                }
                NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
                v42 = env;
                if (String.class == 0) {
                    // goto LABEL_117;
                }
                NativeSupport.raw(a1, v91, 1, String.class);
                v42 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_117;
                }
                NativeSupport.raw(a1, v91, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_121;
                }
                v98 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                // goto LABEL_121;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_121;
                }
                v100 = env;
                if (self.findStatic == 0) {
                    v124 = NativeSupport.raw(a1);
                    // goto LABEL_122;
                }
                v189 = NativeSupport.raw(a1, "c");
                v89.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (MatchException.class == 0) {
                    v38 = NativeSupport.exceptionOccurred();
                    // goto LABEL_141;
                }
                v105 = env;
                v106 = NativeSupport.raw(a1, 3, Class.class, 0, v189, v98);
                v105 = env;
                NativeSupport.raw(a1, v106, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_100;
                }
                v111 = env;
                if (Long.TYPE == 0) {
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_184;
                }
                v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v106[1] = v113;
                v106[2] = Long.TYPE;
                // label LABEL_100:
                // label LABEL_184:
                if ((v117 instanceof MatchException) == 0) {
                    Throw(v117);
                    return;
                }
                // goto LABEL_125;
                v105 = env;
                v178 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                v178[0] = v89;
                v178[1] = "u";
                v178[2] = v116;
                v194 = InternalUtil.invokeMethodHandle();
                v194 = InternalUtil.spreadOf();
                v184 = NewGlobalRef(v194);
                v194 = sub_46EF4360ED20(a1, 74929, v184);
                // goto LABEL_37;
                // goto LABEL_100;
                v117 = NativeSupport.raw(a1);
                // goto LABEL_184;
            }
            v195 = NativeSupport.raw(a1, Pb.class, Pb.S, v117);
            if ((v31 == 0) || (((int)v195) != 0)) {
                return;
            }
            v196 = 1;
            if ((((int)v196) >= arg0.length) || (((int)v196) < 0)) {
            } else {
                v195 = arg0[v196];
                if (List.class == 0) {
                    // goto LABEL_121;
                }
                if ((v195 instanceof List) != 0) {
                    if (Pb.class == 0) {
                        // goto LABEL_121;
                    }
                    if (Pb.class == 0) {
                        // goto LABEL_121;
                    }
                    v42 = env;
                    v196 = NativeSupport.raw(a1, Pb.class, Pb.Z, arg0[2]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_121;
                    }
                    if (List.class == 0) {
                        // goto LABEL_121;
                    }
                    if (self.add == 0) {
                        // goto LABEL_121;
                    }
                    if (v195 != 0) {
                        v195 = v195.add(v196);
                        return;
                        // goto LABEL_121;
                    }
                    // label LABEL_172:
                    // goto LABEL_119;
                    // label LABEL_117:
                    v124 = NativeSupport.raw(a1);
                    // goto LABEL_122;
                }
            }
            // label LABEL_119:
            v129 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_121;
            v124 = NativeSupport.raw(a1);
            // label LABEL_122:
            v40 = env;
            if ((NativeSupport.raw(a1, v124, MatchException.class)) != 0) {
                // label LABEL_125:
                if (((int)(NativeSupport.raw(74932, v194))) == 0) {
                    v145 = Object.lookup();
                    return;
                    v147 = new Class[3];
                    v147[0] = MethodHandles.Lookup.class;
                    v147[1] = String.class;
                    v147[2] = MethodType.class;
                    v154 = MethodType.methodType();
                    return;
                    v145.findStatic();
                    return;
                    v159 = new Class[3];
                    v159[0] = Object.class;
                    v159[1] = Long.TYPE;
                    v159[2] = Long.TYPE;
                    v168 = MethodType.methodType();
                    v170 = new Object[3];
                    v170[0] = v145;
                    v170[1] = "u";
                    v170[2] = v168;
                    v194 = InternalUtil.invokeMethodHandle();
                    v194 = InternalUtil.spreadOf();
                    v176 = NewGlobalRef(v194);
                    v194 = sub_46EF4360ED20(a1, 74932, v176);
                }
                v132 = new Object[3];
                v132[0] = v124;
                v137 = Long.valueOf();
                v132[1] = v137;
                v138 = Long.valueOf();
                v132[2] = v138;
                v142 = InternalUtil.invokeSpread();
                if (v142 != 0) {
                    Throw();
                    return;
                }
                // goto LABEL_137;
            }
            // label LABEL_141:
            Throw(v124);
            return;
            // label LABEL_140:
            NativeSupport.raw(a1);
            // goto LABEL_141;
            v37 = NativeSupport.exceptionOccurred();
            // goto LABEL_34;
        }
        // label LABEL_137:
    }

    // native EA: 0x46ef3c98ef10  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture C() {
            long v7;
            long v11;
            long v17;
            long v22;
            long v26;
            long v31;
            long v43;
            long v45;
            long v46;
            long v48;
            long v53;
            long v56;
            long v63;
            long v69;
            long v71;
            long v75;
            long v81;
            long v83;
            long v87;
            long v102;
            long v104;
            long v105;
            long v107;
            long v112;
            long v115;
            long v122;
            long v128;
            long v133;
            long v137;
            long v138;
            long v140;
            long v142;
            long v147;
            long v148;
            long v149;
            long v150;
            long v152;

        if (self.u == 0) {
            // goto LABEL_32;
        }
        v152 = self.u.Q();
        if (((int)(NativeSupport.raw(74934, v148))) == 0) {
            v22 = Object.lookup();
            v26 = new Class[1];
            v26[0] = Object.class;
            v31 = MethodType.methodType();
            v150 = new Class[1];
            v43 = env;
            NativeSupport.raw(a1, v150, 0);
            v138 = (int)(((int)(v150 >>> 32)) >>> 32);
            v45 = MethodType.methodType();
            v138 = 5;
            v46 = MethodHandleNatives.linkMethodHandleConstant();
            v48 = new Class[1];
            v48[0] = Void.class;
            v150 = MethodType.methodType();
            v53 = new Class[6];
            v56 = env;
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v53[3] = MethodType.class;
            v53[4] = MethodHandle.class;
            v53[5] = MethodType.class;
            v63 = MethodType.methodType();
            v22.findStatic();
            return null;
            v69 = new Class[1];
            v69[0] = MO.class;
            v71 = MethodType.methodType();
            v75 = new Object[6];
            v75[0] = v22;
            v75[1] = "apply";
            v75[2] = v71;
            v75[3] = v31;
            v75[4] = v46;
            v75[5] = v150;
            v148 = InternalUtil.invokeMethodHandle();
            v148 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(a1, 74934, v81);
        }
        v7 = new Object[1];
        v7[0] = self;
        v11 = InternalUtil.invokeSpread();
        if (v152 == 0) {
            // label LABEL_32:
            return null;
        }
        v152 = v152.thenApply(v11);
        if (((int)(NativeSupport.raw(74936, v148))) == 0) {
            v83 = Object.lookup();
            v87 = new Class[1];
            v87[0] = Object.class;
            v150 = MethodType.methodType();
            v147 = new Class[1];
            v102 = env;
            NativeSupport.raw(a1, v147, 0);
            v140 = (int)(((int)(v147 >>> 32)) >>> 32);
            v104 = MethodType.methodType();
            v140 = 6;
            v105 = MethodHandleNatives.linkMethodHandleConstant();
            v107 = new Class[1];
            v107[0] = Throwable.class;
            v149 = MethodType.methodType();
            v112 = new Class[6];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v112[3] = MethodType.class;
            v112[4] = MethodHandle.class;
            v112[5] = MethodType.class;
            v122 = MethodType.methodType();
            v83.findStatic();
            return null;
            v142 = new Class[0];
            v128 = MethodType.methodType();
            v133 = new Object[6];
            v133[0] = v83;
            v133[1] = "apply";
            v133[2] = v128;
            v133[3] = v150;
            v133[4] = v105;
            v133[5] = v149;
            v148 = InternalUtil.invokeMethodHandle();
            v148 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(a1, 74936, v137);
        }
        new Object[0];
        v17 = InternalUtil.invokeSpread();
        if (v152 != 0) {
            v152 = v152.exceptionally(v17);
            return null;
        }
        // goto LABEL_32;
    }

    // native EA: 0x46ef3c990830  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture R(String arg0) {
            long v19;

        if (self.u == 0) {
            // label LABEL_22:
            return null;
        }
        v19 = self.u.A(arg0);
        if (v19 != 0) {
            v19 = v19.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3c990bd0  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture L(String arg0) {
            long v19;

        if (self.u == 0) {
            // label LABEL_22:
            return null;
        }
        v19 = self.u.R(arg0);
        if (v19 != 0) {
            v19 = v19.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3c990f70  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture Z(String arg0) {
            long v19;

        if (self.u == 0) {
            // label LABEL_22:
            return null;
        }
        v19 = self.u.O(arg0);
        if (v19 != 0) {
            v19 = v19.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3c991310  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture z(String arg0) {
            long v9;
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v29;
            long v33;
            long v37;
            long v41;
            long v45;
            long v48;
            long v49;
            long v55;
            long v56;
            long v60;
            long v64;
            long v66;
            long v67;
            long v70;
            long v74;
            long v76;
            long v82;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v109;
            long v110;
            long v115;
            long v116;
            long v118;
            long v121;
            long v129;
            long v134;
            long v140;
            long v143;
            long v145;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v190;
            long v194;
            long v197;
            long v201;
            long v205;
            long v209;
            long v213;
            long v218;
            long v223;
            long v227;
            long v228;
            long v232;
            long v238;
            long v240;
            long v243;
            long v251;
            long v256;
            long v257;
            long v261;
            long v262;
            long v266;
            long v268;
            long v275;
            long v280;
            long v289;
            long v291;
            long v298;
            long v300;
            long v304;
            long v311;
            long v314;
            long v318;
            long v322;
            long v327;
            long v329;
            long v333;
            long v339;
            long v341;
            long v342;
            long v345;
            long v347;
            long v354;
            long v362;
            long v367;
            long v370;
            long v372;
            long v378;
            long v381;
            long v383;
            long v387;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            int v396;
            long v399;
            long v400;
            long v402;

        v9 = MO.b ^ 0x67D7F4F3A8E8;
        v10 = MO.b ^ 0x7EE016283295;
        v394 = 48;
        v393 = ((int)MO.b) ^ 0x3295;
        if (((int)(NativeSupport.raw(74940, v390))) == 0) {
            v118 = Object.lookup();
            v121 = new Class[3];
            v121[0] = MethodHandles.Lookup.class;
            v121[1] = String.class;
            v121[2] = MethodType.class;
            v129 = MethodType.methodType();
            v399 = v118.findStatic();
            return null;
            v134 = new Class[2];
            v140 = GetStaticObjectField(Long.class);
            v134[0] = v140;
            v134[1] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v118;
            v145[1] = "u";
            v145[2] = v143;
            v390 = InternalUtil.invokeMethodHandle();
            v390 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v390);
            v390 = sub_46EF4360ED20(a1, 74940, v151);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if ((v22 == 0) || (arg0 != 0)) {
            if (arg0 == 0) {
                // goto LABEL_257;
            }
            v391 = arg0.trim();
        } else {
            if (((int)(NativeSupport.raw(74942, v402))) != 0) {
            } else {
                v153 = NativeSupport.newString(0);
                v155 = NativeSupport.exceptionOccurred();
                v157 = env;
                if ((NativeSupport.raw(a1, v155, MatchException.class)) != 0) {
                    if (((int)(NativeSupport.raw(74943, v390))) != 0) {
                        // label LABEL_246:
                        v251 = new Object[3];
                        v251[0] = v155;
                        v256 = Long.valueOf();
                        v251[1] = v256;
                        v257 = Long.valueOf();
                        v251[2] = v257;
                        v261 = InternalUtil.invokeSpread();
                        if (v261 != 0) {
                            v262 = env;
                            // label LABEL_295:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_257:
                        return null;
                    }
                    v159 = Object.lookup();
                    return null;
                    v161 = new Class[3];
                    v161[0] = MethodHandles.Lookup.class;
                    v161[1] = String.class;
                    v161[2] = MethodType.class;
                    v168 = MethodType.methodType();
                    return null;
                    v159.findStatic();
                    return null;
                    v173 = new Class[3];
                    v173[0] = Object.class;
                    v173[1] = Long.TYPE;
                    v173[2] = Long.TYPE;
                    v182 = MethodType.methodType();
                    v184 = new Object[3];
                    v184[0] = v159;
                    v184[1] = "u";
                    v184[2] = v182;
                    v390 = InternalUtil.invokeMethodHandle();
                    v390 = InternalUtil.spreadOf();
                    v190 = NewGlobalRef(v390);
                    // label LABEL_287:
                    v390 = sub_46EF4360ED20(a1, 74943, v190);
                    // goto LABEL_246;
                }
                // goto LABEL_294;
                // goto LABEL_293;
                v201 = NewGlobalRef(v402);
                v402 = sub_46EF4360ED20(a1, 74942, v201);
            }
        }
        if (self == 0) {
            v194 = env;
            if (NullPointerException.class == 0) {
                v197 = NativeSupport.raw(a1);
                v157 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_293;
                }
                if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                    // goto LABEL_294;
                }
                // goto LABEL_244;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_175;
            }
        }
        if (MO.class != 0) {
            if (self.u != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_175;
                }
                if (Ak.class != 0) {
                    if (self.X != 0) {
                        if (self.u != 0) {
                            v391 = self.u.X(arg0);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_175;
                            }
                            v393 = (int)(v10 >>> 32);
                            v394 = WORD1(v10);
                            v396 = (int)v10;
                            if (((int)(NativeSupport.raw(74944, v390))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_175;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_175;
                                }
                                v209 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_175;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_175;
                                }
                                v66 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_374;
                                }
                                v213 = NativeSupport.raw(a1, 2, Class.class, 0);
                                v213[0] = Object.class;
                                v213[1] = Object.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_175;
                                }
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_175;
                                }
                                v218 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_175;
                                }
                                if (MO.class == 0) {
                                    // goto LABEL_175;
                                }
                                if (MethodHandleNatives.class == 0) {
                                    // goto LABEL_175;
                                }
                                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                    // goto LABEL_175;
                                }
                                if (Boolean.class == 0) {
                                    // goto LABEL_175;
                                }
                                v66 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_374;
                                }
                                v223 = NativeSupport.raw(a1, 6, Class.class, 0);
                                if (Integer.class == 0) {
                                    // goto LABEL_175;
                                }
                                v82 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_375;
                                }
                                v227 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v228 = env;
                                NativeSupport.raw(a1, v223, 0, v227);
                                if (Character.class == 0) {
                                    // goto LABEL_175;
                                }
                                v82 = env;
                                if (Character.TYPE == 0) {
                                    // goto LABEL_375;
                                }
                                v232 = NativeSupport.raw(a1, Character.class, Character.TYPE);
                                v223[1] = v232;
                                v66 = env;
                                if (String.class == 0) {
                                    // goto LABEL_374;
                                }
                                NativeSupport.raw(a1, v223, 2, String.class);
                                if (Short.class == 0) {
                                    // goto LABEL_175;
                                }
                                v82 = env;
                                if (Short.TYPE == 0) {
                                    // goto LABEL_375;
                                }
                                v238 = NativeSupport.raw(a1, Short.class, Short.TYPE);
                                v223[3] = v238;
                                v240 = env;
                                NativeSupport.raw(a1, v223, 4, Boolean.class);
                                v66 = env;
                                if (Throwable.class == 0) {
                                    // goto LABEL_374;
                                }
                                NativeSupport.raw(a1, v223, 5, Throwable.class);
                                if (MethodType.class == 0) {
                                    // goto LABEL_175;
                                }
                                v381 = (int)(((int)(v223 >>> 32)) >>> 32);
                                v243 = MethodType.methodType();
                                v76 = env;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_225;
                                }
                                v387 = NativeSupport.raw(a1, "lambda$sendWebsiteFriendRequest$0");
                                v381 = 5;
                                v298 = MethodHandleNatives.linkMethodHandleConstant();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_175;
                                }
                                v66 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_374;
                                }
                                v300 = NativeSupport.raw(a1, 2, Class.class, 0, v381, MO.class, v387, v243);
                                v300[0] = Boolean.class;
                                v66 = env;
                                if (Throwable.class == 0) {
                                    // goto LABEL_374;
                                }
                                NativeSupport.raw(a1, v300, 1, Throwable.class);
                                if (MethodType.class == 0) {
                                    // goto LABEL_175;
                                }
                                v400 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_175;
                                }
                                if (CallSite.class == 0) {
                                    // goto LABEL_175;
                                }
                                v66 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_374;
                                }
                                v304 = NativeSupport.raw(a1, 6, Class.class, 0, v300);
                                v66 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_374;
                                }
                                NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
                                v66 = env;
                                if (String.class == 0) {
                                    // goto LABEL_374;
                                }
                                NativeSupport.raw(a1, v304, 1, String.class);
                                v66 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_374;
                                }
                                NativeSupport.raw(a1, v304, 2, MethodType.class);
                                v304[3] = MethodType.class;
                                v66 = env;
                                if (MethodHandle.class == 0) {
                                    // goto LABEL_374;
                                }
                                NativeSupport.raw(a1, v304, 4, MethodHandle.class);
                                v66 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_374;
                                }
                                NativeSupport.raw(a1, v304, 5, MethodType.class);
                                v311 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_175;
                                }
                                if (LambdaMetafactory.class == 0) {
                                    // goto LABEL_175;
                                }
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_175;
                                }
                                v76 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_225;
                                }
                                v383 = NativeSupport.raw(a1, "metafactory");
                                v399 = v209.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_175;
                                }
                                if (BiFunction.class == 0) {
                                    // goto LABEL_175;
                                }
                                v66 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_374;
                                }
                                v314 = NativeSupport.raw(a1, 5, Class.class, 0, v383, v311);
                                v314[0] = MO.class;
                                if (Integer.class == 0) {
                                    // goto LABEL_175;
                                }
                                v82 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_375;
                                }
                                v318 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v314[1] = v318;
                                if (Character.class == 0) {
                                    // goto LABEL_175;
                                }
                                v82 = env;
                                if (Character.TYPE == 0) {
                                    // goto LABEL_375;
                                }
                                v322 = NativeSupport.raw(a1, Character.class, Character.TYPE);
                                v314[2] = v322;
                                v66 = env;
                                if (String.class == 0) {
                                    // goto LABEL_374;
                                }
                                NativeSupport.raw(a1, v314, 3, String.class);
                                if (Short.class == 0) {
                                    // goto LABEL_175;
                                }
                                v82 = env;
                                if (Short.TYPE == 0) {
                                    // goto LABEL_375;
                                }
                                v327 = NativeSupport.raw(a1, Short.class, Short.TYPE);
                                v314[4] = v327;
                                if (MethodType.class == 0) {
                                    // goto LABEL_175;
                                }
                                v329 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_175;
                                }
                                v66 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_374;
                                }
                                v333 = NativeSupport.raw(a1, 6, Object.class, 0, v314);
                                v333[0] = v209;
                                v333[1] = "apply";
                                v333[2] = v329;
                                v333[3] = v218;
                                v333[4] = v298;
                                v333[5] = v400;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_175;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_175;
                                }
                                v390 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_175;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_175;
                                }
                                v390 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_175;
                                }
                                v339 = NewGlobalRef(v390);
                                v390 = sub_46EF4360ED20(a1, 74944, v339);
                            }
                            v28 = env;
                            if (Object.class != 0) {
                                v29 = NativeSupport.raw(a1, 5, Object.class, 0);
                                v29[0] = self;
                                if (Integer.class != 0) {
                                    if (Integer.class != 0) {
                                        if (Integer.valueOf != 0) {
                                            v33 = Integer.valueOf();
                                            v29[1] = v33;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_175;
                                            }
                                            if (Character.class != 0) {
                                                if (Character.class != 0) {
                                                    if (Character.valueOf != 0) {
                                                        v37 = Character.valueOf();
                                                        v29[2] = v37;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_175;
                                                        }
                                                        v29[3] = v402;
                                                        if (Short.class != 0) {
                                                            if (Short.class != 0) {
                                                                if (Short.valueOf != 0) {
                                                                    v41 = Short.valueOf();
                                                                    v29[4] = v41;
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_175;
                                                                    }
                                                                    if (InternalUtil.class != 0) {
                                                                        if (InternalUtil.class != 0) {
                                                                            if (InternalUtil.invokeSpread != 0) {
                                                                                v45 = InternalUtil.invokeSpread();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_175;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_175;
                                                                                }
                                                                                if (v391 != 0) {
                                                                                    v391 = v391.handle(v45);
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_175;
                                                                                    }
                                                                                    if (((int)(NativeSupport.raw(74945, v390))) == 0) {
                                                                                        if (Object.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        if (lookup == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v345 = Object.lookup();
                                                                                        // goto LABEL_175;
                                                                                        v66 = env;
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v347 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                                        v66 = env;
                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        NativeSupport.raw(a1, v347, 0, MethodHandles.Lookup.class);
                                                                                        v66 = env;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        NativeSupport.raw(a1, v347, 1, String.class);
                                                                                        v66 = env;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        NativeSupport.raw(a1, v347, 2, MethodType.class);
                                                                                        if (MethodType.methodType == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v354 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        // goto LABEL_175;
                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v76 = env;
                                                                                        if (self.findStatic == 0) {
                                                                                            // goto LABEL_225;
                                                                                        }
                                                                                        NativeSupport.raw(a1, "c");
                                                                                        v345.findStatic();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        if (Boolean.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v82 = env;
                                                                                        if (Boolean.TYPE == 0) {
                                                                                            // goto LABEL_375;
                                                                                        }
                                                                                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                                                                        v66 = env;
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v362 = NativeSupport.raw(a1, 2, Class.class, 0);
                                                                                        if (Long.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v82 = env;
                                                                                        if (Long.TYPE == 0) {
                                                                                            // goto LABEL_375;
                                                                                        }
                                                                                        v367 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                                        v362[0] = v367;
                                                                                        v362[1] = Long.TYPE;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v370 = MethodType.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v66 = env;
                                                                                        if (Object.class == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v372 = NativeSupport.raw(a1, 3, Object.class, 0, v362, v354);
                                                                                        v372[0] = v345;
                                                                                        v372[1] = "u";
                                                                                        v372[2] = v370;
                                                                                        if (InternalUtil.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v390 = InternalUtil.invokeMethodHandle();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v390 = InternalUtil.spreadOf();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v378 = NewGlobalRef(v390);
                                                                                        v390 = sub_46EF4360ED20(a1, 74945, v378);
                                                                                    }
                                                                                    v48 = env;
                                                                                    v49 = NativeSupport.raw(a1, 2, Object.class, 0);
                                                                                    v55 = Long.valueOf();
                                                                                    v49[0] = v55;
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_175;
                                                                                    }
                                                                                    v56 = Long.valueOf();
                                                                                    v49[1] = v56;
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_175;
                                                                                    }
                                                                                    v60 = InternalUtil.invokeSpread();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_175;
                                                                                    }
                                                                                    v392 = (int)(v60.booleanValue());
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_175;
                                                                                    }
                                                                                    if (((int)v392) == 0) {
                                                                                        return null;
                                                                                    }
                                                                                    v392 = 2;
                                                                                    v392 = new String[(int)v392];
                                                                                    if (v392 != 0) {
                                                                                        if (((int)(NativeSupport.raw(74946, v390))) != 0) {
                                                                                            // goto LABEL_97;
                                                                                        }
                                                                                        // label LABEL_175:
                                                                                        v116 = NativeSupport.exceptionOccurred();
                                                                                        // goto LABEL_176;
                                                                                        v66 = env;
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v67 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                                        v66 = env;
                                                                                        // label LABEL_374:
                                                                                        v116 = NativeSupport.raw(a1);
                                                                                        // goto LABEL_176;
                                                                                        NativeSupport.raw(a1, v67, 2, v70);
                                                                                        if (methodType == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v74 = Object.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        // goto LABEL_175;
                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v76 = env;
                                                                                        NativeSupport.raw(a1, "c");
                                                                                        v64.findStatic();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        if (Void.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v82 = env;
                                                                                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                                                                                        v66 = env;
                                                                                        if (Class.class == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        v84 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                                                        v66 = env;
                                                                                        if (Object.class == 0) {
                                                                                            // goto LABEL_374;
                                                                                        }
                                                                                        NativeSupport.raw(a1, v84, 0, Object.class);
                                                                                        if (Long.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v82 = env;
                                                                                        v90 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                                        v84[1] = v90;
                                                                                        v84[2] = Long.TYPE;
                                                                                        if (MethodType.class == 0) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v93 = Object.methodType();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_175;
                                                                                        }
                                                                                        v66 = env;
                                                                                        v95 = NativeSupport.raw(a1, 3, Object.class, 0, v84, v74);
                                                                                        v95[0] = v64;
                                                                                        v95[1] = "u";
                                                                                        v95[2] = v93;
                                                                                        v390 = InternalUtil.invokeMethodHandle();
                                                                                        v390 = InternalUtil.spreadOf();
                                                                                        v101 = NewGlobalRef(v390);
                                                                                        v390 = sub_46EF4360ED20(a1, 74946, v101);
                                                                                        // label LABEL_97:
                                                                                        v66 = env;
                                                                                        v103 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                                                        v103[0] = v392;
                                                                                        v109 = Long.valueOf();
                                                                                        v103[1] = v109;
                                                                                        v110 = Long.valueOf();
                                                                                        v103[2] = v110;
                                                                                        InternalUtil.invokeSpread();
                                                                                        v115 = env;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            v116 = NativeSupport.raw(a1);
                                                                                            // goto LABEL_176;
                                                                                        }
                                                                                        if ((NativeSupport.raw(a1)) == 0) {
                                                                                            return null;
                                                                                        }
                                                                                        // goto LABEL_175;
                                                                                        // goto LABEL_374;
                                                                                        // goto LABEL_175;
                                                                                        // goto LABEL_374;
                                                                                        // label LABEL_375:
                                                                                        v116 = NativeSupport.raw(a1);
                                                                                        // label LABEL_176:
                                                                                        v157 = env;
                                                                                        if ((NativeSupport.raw(a1, v116, MatchException.class)) != 0) {
                                                                                            // label LABEL_178:
                                                                                            // label LABEL_245:
                                                                                            if (((int)(NativeSupport.raw(74948, v390))) != 0) {
                                                                                                // goto LABEL_246;
                                                                                            }
                                                                                            v266 = Object.lookup();
                                                                                            return null;
                                                                                            v268 = new Class[3];
                                                                                            v268[0] = MethodHandles.Lookup.class;
                                                                                            v268[1] = String.class;
                                                                                            v268[2] = MethodType.class;
                                                                                            v275 = MethodType.methodType();
                                                                                            return null;
                                                                                            v266.findStatic();
                                                                                            return null;
                                                                                            v280 = new Class[3];
                                                                                            v280[0] = Object.class;
                                                                                            v280[1] = Long.TYPE;
                                                                                            v280[2] = Long.TYPE;
                                                                                            v289 = MethodType.methodType();
                                                                                            v291 = new Object[3];
                                                                                            v291[0] = v266;
                                                                                            v291[1] = "u";
                                                                                            v291[2] = v289;
                                                                                            v390 = InternalUtil.invokeMethodHandle();
                                                                                            v390 = InternalUtil.spreadOf();
                                                                                            v190 = NewGlobalRef(v390);
                                                                                            // goto LABEL_287;
                                                                                        }
                                                                                        // label LABEL_294:
                                                                                        v262 = env;
                                                                                        // goto LABEL_295;
                                                                                        // goto LABEL_293;
                                                                                        // label LABEL_225:
                                                                                        v116 = NativeSupport.raw(a1);
                                                                                        // goto LABEL_176;
                                                                                    }
                                                                                    // goto LABEL_341;
                                                                                    v342 = NativeSupport.raw(a1);
                                                                                    // label LABEL_342:
                                                                                    v157 = env;
                                                                                    if ((NativeSupport.raw(a1, v342, MatchException.class)) != 0) {
                                                                                        // goto LABEL_178;
                                                                                    }
                                                                                    // goto LABEL_294;
                                                                                    // label LABEL_293:
                                                                                    NativeSupport.raw(a1);
                                                                                    // goto LABEL_294;
                                                                                }
                                                                                v341 = env;
                                                                                if (NullPointerException.class == 0) {
                                                                                    v342 = NativeSupport.raw(a1);
                                                                                    // goto LABEL_342;
                                                                                }
                                                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                                // label LABEL_341:
                                                                                v342 = NativeSupport.exceptionOccurred();
                                                                                // goto LABEL_342;
                                                                                v197 = NativeSupport.exceptionOccurred();
                                                                                v157 = env;
                                                                                if (MatchException.class == 0) {
                                                                                    // goto LABEL_293;
                                                                                }
                                                                            } else {
                                                                                v197 = NativeSupport.exceptionOccurred();
                                                                                v157 = env;
                                                                                if (MatchException.class == 0) {
                                                                                    // goto LABEL_293;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            v197 = NativeSupport.exceptionOccurred();
                                                                            v157 = env;
                                                                            if (MatchException.class == 0) {
                                                                                // goto LABEL_293;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v197 = NativeSupport.exceptionOccurred();
                                                                        v157 = env;
                                                                        if (MatchException.class == 0) {
                                                                            // goto LABEL_293;
                                                                        }
                                                                    }
                                                                } else {
                                                                    v197 = NativeSupport.exceptionOccurred();
                                                                    v157 = env;
                                                                    if (MatchException.class == 0) {
                                                                        // goto LABEL_293;
                                                                    }
                                                                }
                                                            } else {
                                                                v197 = NativeSupport.exceptionOccurred();
                                                                v157 = env;
                                                                if (MatchException.class == 0) {
                                                                    // goto LABEL_293;
                                                                }
                                                            }
                                                        } else {
                                                            v197 = NativeSupport.exceptionOccurred();
                                                            v157 = env;
                                                            if (MatchException.class == 0) {
                                                                // goto LABEL_293;
                                                            }
                                                        }
                                                    } else {
                                                        v197 = NativeSupport.exceptionOccurred();
                                                        v157 = env;
                                                        if (MatchException.class == 0) {
                                                            // goto LABEL_293;
                                                        }
                                                    }
                                                } else {
                                                    v197 = NativeSupport.exceptionOccurred();
                                                    v157 = env;
                                                    if (MatchException.class == 0) {
                                                        // goto LABEL_293;
                                                    }
                                                }
                                            } else {
                                                v197 = NativeSupport.exceptionOccurred();
                                                v157 = env;
                                                if (MatchException.class == 0) {
                                                    // goto LABEL_293;
                                                }
                                            }
                                            if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                                                // goto LABEL_294;
                                            }
                                        } else {
                                            v197 = NativeSupport.exceptionOccurred();
                                            v157 = env;
                                            if (MatchException.class == 0) {
                                                // goto LABEL_293;
                                            }
                                            if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                                                // goto LABEL_294;
                                            }
                                        }
                                    } else {
                                        v197 = NativeSupport.exceptionOccurred();
                                        v157 = env;
                                        if (MatchException.class == 0) {
                                            // goto LABEL_293;
                                        }
                                        if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                                            // goto LABEL_294;
                                        }
                                    }
                                } else {
                                    v197 = NativeSupport.exceptionOccurred();
                                    v157 = env;
                                    if (MatchException.class == 0) {
                                        // goto LABEL_293;
                                    }
                                    if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                                        // goto LABEL_294;
                                    }
                                }
                            } else {
                                v197 = NativeSupport.raw(a1);
                                v157 = env;
                                if (MatchException.class == 0) {
                                    // goto LABEL_293;
                                }
                                if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                                    // goto LABEL_294;
                                }
                            }
                        } else {
                            v205 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                v197 = NativeSupport.exceptionOccurred();
                                v157 = env;
                                if (MatchException.class == 0) {
                                    // goto LABEL_293;
                                }
                                if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                                    // goto LABEL_294;
                                }
                            } else {
                                v197 = NativeSupport.raw(a1);
                                v157 = env;
                                if (MatchException.class == 0) {
                                    // goto LABEL_293;
                                }
                                if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                                    // goto LABEL_294;
                                }
                            }
                        }
                    } else {
                        v197 = NativeSupport.exceptionOccurred();
                        v157 = env;
                        if (MatchException.class == 0) {
                            // goto LABEL_293;
                        }
                        if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                            // goto LABEL_294;
                        }
                    }
                } else {
                    v197 = NativeSupport.exceptionOccurred();
                    v157 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_293;
                    }
                    if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                        // goto LABEL_294;
                    }
                }
            } else {
                v197 = NativeSupport.exceptionOccurred();
                v157 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_293;
                }
                if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                    // goto LABEL_294;
                }
            }
        } else {
            v197 = NativeSupport.exceptionOccurred();
            v157 = env;
            if (MatchException.class == 0) {
                // goto LABEL_293;
            }
            if ((NativeSupport.raw(a1, v197, MatchException.class)) == 0) {
                // goto LABEL_294;
            }
        }
        // label LABEL_244:
        // goto LABEL_245;
    }

    // native EA: 0x46ef3c995d90  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture w(String arg0) {
            long v19;

        if (self.u == 0) {
            // label LABEL_22:
            return null;
        }
        v19 = self.u.F(arg0);
        if (v19 != 0) {
            v19 = v19.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3c996130  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture h(String arg0) {
            long v19;

        if (self.u == 0) {
            // label LABEL_22:
            return null;
        }
        v19 = self.u.B(arg0);
        if (v19 != 0) {
            v19 = v19.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3c9964d0  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture W(String arg0) {
            long v19;

        if (self.u == 0) {
            // label LABEL_22:
            return null;
        }
        v19 = self.u.Q(arg0);
        if (v19 != 0) {
            v19 = v19.exceptionally(ol.y(Boolean.valueOf(0)));
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3c996870  ((La/OK;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture o(OK arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v30;
            long v33;
            long v35;
            long v42;
            long v47;
            long v57;
            long v59;
            long v65;
            long v69;
            long v70;
            long v72;

        if (((int)(NativeSupport.raw(74947, v69))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            return null;
            v47 = new Class[2];
            v47[0] = Integer.TYPE;
            v47[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v33;
            v59[1] = "t";
            v59[2] = v57;
            v69 = InternalUtil.invokeMethodHandle();
            v69 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(env, 74947, v65);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72 = 2;
        if (v23 != 0) {
            v23[0] = /*value unresolved*/ null;
            arg0[0] = /*value unresolved*/ null;
            v30 = Long.valueOf(MO.b ^ 0x96827A6595C);
        // [invalid target] MO.b ^ 0x96827A6595C[0] = /*value unresolved*/ null;
            v70 = self.B(MO.b ^ 0x96827A6595C);
            return null;
        }
    }

    // native EA: 0x46ef3c997500  ((Ljava/util/List;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture S(List arg0) {
            long v11;
            long v16;
            long v20;
            long v34;
            long v35;
            long v37;
            long v38;
            long v40;
            long v43;
            long v46;
            long v54;
            long v57;
            long v61;
            long v67;
            long v68;
            long v70;
            long v73;
            long v74;
            long v75;
            long v76;
            long v79;

        if (self.u == 0) {
            // label LABEL_22:
            return null;
        }
        v76 = self.u.i(arg0);
        if (((int)(NativeSupport.raw(74949, v74))) == 0) {
            v16 = Object.lookup();
            v20 = new Class[1];
            v20[0] = Object.class;
            v79 = MethodType.methodType();
            v34 = new Class[1];
            v35 = env;
            NativeSupport.raw(a1, v34, 0, bl.class);
            v68 = (int)(((int)(v34 >>> 32)) >>> 32);
            v37 = MethodType.methodType();
            v68 = 6;
            v38 = MethodHandleNatives.linkMethodHandleConstant();
            v40 = new Class[1];
            v40[0] = bl.class;
            v75 = MethodType.methodType();
            return null;
            v43 = new Class[6];
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v43[3] = MethodType.class;
            v43[4] = MethodHandle.class;
            v43[5] = MethodType.class;
            v54 = MethodType.methodType();
            return null;
            v73 = v16.findStatic();
            return null;
            v70 = new Class[0];
            v57 = MethodType.methodType();
            v61 = new Object[6];
            v61[0] = v16;
            v61[1] = "apply";
            v61[2] = v57;
            v61[3] = v79;
            v61[4] = v38;
            v61[5] = v75;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(a1, 74949, v67);
        }
        new Object[0];
        v11 = InternalUtil.invokeSpread();
        if (v76 != 0) {
            v76 = v76.thenApply(v11);
            return null;
        }
        // goto LABEL_22;
    }

    // native EA: 0x46ef3c998250  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void x(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x5, CallStaticObjectMethodA x1, CallStaticVoidMethodA x7, ExceptionCheck x4316, ExceptionClear x12483, ExceptionOccurred x6259, GetArrayLength x208, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x1248, IsInstanceOf x6246, NewGlobalRef x430, NewIntArray x9, NewObjectArray x1720, NewStringUTF x860, PopLocalFrame x1, SetIntArrayRegion x205, SetObjectArrayEle
        return;
    }

    // native EA: 0x46ef3cb91ba0  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture B(Object[] arg0) {
            byte v8;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v38;
            long v39;
            long v48;
            long v51;
            long v56;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v83;
            long v87;
            long v91;
            long v93;
            long v96;
            long v99;
            long v101;
            long v106;
            long v107;
            long v111;
            long v112;
            long v116;
            long v118;
            long v125;
            long v130;
            long v139;
            long v141;
            long v147;
            long v149;
            long v153;
            long v158;
            long v170;
            long v171;
            long v175;
            long v177;
            long v180;
            long v188;
            long v193;
            long v197;
            long v202;
            long v208;
            long v212;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;

        v221 = 0;
        if (arg0 == 0) {
            // goto LABEL_118;
        }
        if (arg0.length <= 0) {
            // goto LABEL_42;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_44:
            // goto LABEL_119;
        }
        if (arg0[0] == 0) {
            // goto LABEL_118;
        }
        v220 = arg0[0].longValue();
        v221 = 1;
        if (arg0 == 0) {
            // goto LABEL_118;
        }
        if ((((int)v221) >= arg0.length) || (((int)v221) < 0)) {
            // goto LABEL_42;
        }
        v220 = arg0[v221];
        if ((v220 instanceof OK) == 0) {
            // label LABEL_45:
            // goto LABEL_44;
        }
        v221 = 2;
        if (arg0 == 0) {
            // goto LABEL_118;
        }
        if ((((int)v221) >= arg0.length) || (((int)v221) < 0)) {
            // label LABEL_42:
            // goto LABEL_119;
        }
        v220 = arg0[v221];
        if ((v220 instanceof String) == 0) {
            // goto LABEL_45;
        }
        v23 = MO.b ^ v220;
        if (((int)(NativeSupport.raw(74950, v217))) == 0) {
            v222 = Object.lookup();
            return null;
            v48 = new Class[3];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v56 = MethodType.methodType();
            v222 = v222.findStatic();
            return null;
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v222;
            v71[1] = "u";
            v71[2] = v69;
            v217 = InternalUtil.invokeMethodHandle();
            v217 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v217);
            v217 = sub_46EF4360ED20(a1, 74950, v77);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if ((v35 != 0) && (v220 == 0)) {
            v38 = env;
            if (OK.class == 0) {
                v93 = NativeSupport.raw(a1, 0);
                // goto LABEL_104;
            }
            v39 = NativeSupport.raw(a1, OK.class);
            if (v39 != 0) {
                if (v39 != 0) {
                    super.<init>();
                    // goto LABEL_76;
                } else {
                    v96 = env;
                    if (NullPointerException.class == 0) {
                        v93 = NativeSupport.raw(a1);
                        // label LABEL_104:
                        v99 = env;
                        if (MatchException.class != 0) {
                            if ((NativeSupport.raw(a1, v93, MatchException.class)) != 0) {
                                if (((int)(NativeSupport.raw(74952, v217))) == 0) {
                                    v116 = Object.lookup();
                                    return null;
                                    v118 = new Class[3];
                                    v118[0] = MethodHandles.Lookup.class;
                                    v118[1] = String.class;
                                    v118[2] = MethodType.class;
                                    v125 = MethodType.methodType();
                                    return null;
                                    v116.findStatic();
                                    return null;
                                    v130 = new Class[3];
                                    v130[0] = Object.class;
                                    v130[1] = Long.TYPE;
                                    v130[2] = Long.TYPE;
                                    v139 = MethodType.methodType();
                                    v141 = new Object[3];
                                    v141[0] = v116;
                                    v141[1] = "u";
                                    v141[2] = v139;
                                    v217 = InternalUtil.invokeMethodHandle();
                                    v217 = InternalUtil.spreadOf();
                                    v147 = NewGlobalRef(v217);
                                    v217 = sub_46EF4360ED20(a1, 74952, v147);
                                }
                                v101 = new Object[3];
                                v101[0] = v93;
                                v106 = Long.valueOf();
                                v101[1] = v106;
                                v107 = Long.valueOf();
                                v101[2] = v107;
                                v111 = InternalUtil.invokeSpread();
                                if (v111 == 0) {
                                    // goto LABEL_118;
                                }
                                v112 = env;
                                // label LABEL_124:
                                NativeSupport.raw(a1);
                                return null;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        v112 = env;
                        // goto LABEL_124;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            v93 = NativeSupport.exceptionOccurred();
            // goto LABEL_104;
        }
        if (v111 == 0) {
            // goto LABEL_118;
        }
        v219 = v111.M();
        // label LABEL_76:
        if (self == 0) {
        }
        if (self.u == 0) {
            // label LABEL_118:
            // label LABEL_119:
            return null;
        }
        v219 = self.u.H(v219);
        v220 = v23 ^ 0x23E9D1D9A2D1;
        if (((int)(NativeSupport.raw(74953, v217))) == 0) {
            v149 = Object.lookup();
            v153 = new Class[1];
            v153[0] = Object.class;
            v158 = MethodType.methodType();
            v218 = new Class[3];
            v170 = env;
            v171 = NativeSupport.raw(a1, Long.class);
            v218[0] = v171;
            v218[1] = String.class;
            v218[2] = bl.class;
            v212 = (int)(((int)(v218 >>> 32)) >>> 32);
            v175 = MethodType.methodType();
            v212 = 6;
            v222 = MethodHandleNatives.linkMethodHandleConstant();
            v177 = new Class[1];
            v177[0] = bl.class;
            v218 = MethodType.methodType();
            return null;
            v180 = new Class[6];
            v180[0] = MethodHandles.Lookup.class;
            v180[1] = String.class;
            v180[2] = MethodType.class;
            v180[3] = MethodType.class;
            v180[4] = MethodHandle.class;
            v180[5] = MethodType.class;
            v188 = MethodType.methodType();
            return null;
            v223 = v149.findStatic();
            return null;
            v193 = new Class[2];
            v193[0] = Long.TYPE;
            v193[1] = String.class;
            v197 = MethodType.methodType();
            v202 = new Object[6];
            v202[0] = v149;
            v202[1] = "apply";
            v202[2] = v197;
            v202[3] = v158;
            v202[4] = v222;
            v202[5] = v218;
            v217 = InternalUtil.invokeMethodHandle();
            v217 = InternalUtil.spreadOf();
            v208 = NewGlobalRef(v217);
            v217 = sub_46EF4360ED20(a1, 74953, v208);
        }
        v83 = new Object[2];
        v87 = Long.valueOf();
        v83[0] = v87;
        v83[1] = v220;
        v91 = InternalUtil.invokeSpread();
        if (v219 != 0) {
            v219 = v219.thenApply(v91);
            return null;
        }
        // goto LABEL_118;
    }

    // native EA: 0x46ef3cb941c0  ((JB)V)
    // lift confidence: low
    private void B(long arg0, byte arg1) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x3, CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, ExceptionCheck x566, ExceptionClear x1812, ExceptionOccurred x1809, GetArrayLength x25, GetBooleanField x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x157, IsInstanceOf x1782, NewGlobalRef x55, NewIntArray x1, NewObjectArray x220, NewStringUTF x110, SetIntArrayRegion x25, SetObjectArrayElement x566, Th
        return;
    }

    // native EA: 0x46ef3cbe0320  ((J)V)
    // lift confidence: low
    private void R(long arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x3, CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, ExceptionCheck x523, ExceptionClear x1783, ExceptionOccurred x1782, GetArrayLength x25, GetBooleanField x1, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x147, IsInstanceOf x1762, NewGlobalRef x51, NewIntArray x1, NewObjectArray x205, NewStringUTF x102, SetIntArrayRegion x25, SetObjectArrayElement x519, Th
        return;
    }

    // native EA: 0x46ef3cc31400  ((J)V)
    // lift confidence: low
    private void F(long arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x3, CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, ExceptionCheck x558, ExceptionClear x1810, ExceptionOccurred x1814, GetArrayLength x25, GetBooleanField x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x157, IsInstanceOf x1786, NewGlobalRef x54, NewIntArray x1, NewObjectArray x219, NewStringUTF x109, SetIntArrayRegion x25, SetObjectArrayElement x564, Th
        return;
    }

    // native EA: 0x46ef3cc855c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void B(Object[] arg0) {
            byte v11;
            byte v19;
            long v22;
            long v24;
            long v26;
            long v27;
            long v31;
            long v35;
            long v39;
            int v41;
            long v44;
            long v45;
            long v48;
            long v52;
            long v57;
            long v58;
            long v63;
            long v64;
            long v69;
            long v71;
            long v77;
            long v79;
            long v87;
            long v93;
            long v95;
            long v97;
            long v103;
            long v109;
            long v115;
            long v118;
            long v122;
            long v123;
            long v128;
            long v132;
            long v134;
            long v140;
            long v143;
            long v149;
            long v153;
            long v156;
            long v161;
            long v165;
            long v167;
            long v171;
            long v175;
            long v180;
            long v181;
            long v190;
            long v192;
            long v198;
            long v204;
            long v208;
            long v213;
            long v216;
            long v218;
            long v224;
            long v226;
            long v230;
            long v235;
            long v236;
            long v241;
            long v243;
            long v246;
            long v249;
            long v255;
            long v262;
            long v265;
            long v267;
            long v271;
            long v275;
            long v280;
            long v281;
            long v287;
            long v289;
            long v296;
            long v305;
            long v312;
            long v314;
            long v320;
            long v322;
            long v326;
            long v330;
            long v334;
            int v336;
            long v339;
            long v341;
            long v345;
            long v349;
            long v353;
            int v355;
            long v359;
            long v361;
            long v367;
            long v376;
            long v384;
            long v386;
            long v392;
            long v396;
            long v398;
            long v400;
            long v402;
            long v410;
            long v411;
            long v412;
            long v413;
            long v414;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_329;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_330;
        }
        v19 = arg0[0] instanceof fr;
        if (v19 == 0) {
            // goto LABEL_330;
        }
        if (arg0[0] == 0) {
            // goto LABEL_329;
        }
        v22 = arg0[0].R();
        if (v22 == 0) {
            // label LABEL_329:
            // label LABEL_330:
            return;
        }
        v24 = v22.w();
        if (((int)(NativeSupport.raw(75116, v410))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_71;
            }
            if (lookup == 0) {
                // goto LABEL_71;
            }
            v69 = Object.lookup();
            // goto LABEL_71;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_308;
            }
            v71 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v71, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v71, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_71;
            }
            v77 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            // goto LABEL_71;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_71;
            }
            v79 = env;
            if (self.findStatic == 0) {
                // goto LABEL_361;
            }
            NativeSupport.raw(a1, aBxes);
            v69.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (Integer.class == 0) {
                // goto LABEL_71;
            }
            v44 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_362;
            }
            v411 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_308;
            }
            v87 = NativeSupport.raw(a1, 2, Class.class, 0);
            v87[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            v44 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_362;
            }
            v93 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v87[1] = v93;
            if (MethodType.class == 0) {
                // goto LABEL_71;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_308;
            }
            v97 = NativeSupport.raw(a1, 3, Object.class, 0, v87, v77);
            v97[0] = v69;
            v97[1] = "n";
            v97[2] = v95;
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_71;
            }
            v410 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_71;
            }
            v410 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v103 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 75116, v103);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        v27 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_71;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_71;
        }
        v31 = Integer.valueOf();
        v27[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_71;
        }
        v35 = Long.valueOf();
        v27[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_71;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_71;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (Integer.class == 0) {
            // goto LABEL_71;
        }
        if (self.intValue == 0) {
            // goto LABEL_71;
        }
        v41 = v39.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (self == 0) {
            v44 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
        }
        if (MO.class == 0) {
            // goto LABEL_71;
        }
        if (self.U == 0) {
            // goto LABEL_71;
        }
        self.U = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (self == 0) {
            v44 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
        }
        v44 = env;
        v45 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (CJm.class == 0) {
            // goto LABEL_71;
        }
        if (self.B == 0) {
            // goto LABEL_71;
        }
        if (v24 == 0) {
            v44 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_71;
            // goto LABEL_362;
        }
        v24.B();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(75117, v410))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_71;
            }
            if (lookup == 0) {
                // goto LABEL_71;
            }
            v413 = Object.lookup();
            // goto LABEL_71;
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_308;
            }
            v109 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v109, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v109, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_71;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            // goto LABEL_71;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_71;
            }
            v79 = env;
            if (self.findStatic == 0) {
                // goto LABEL_361;
            }
            v396 = NativeSupport.raw(a1, "c");
            v412 = v413.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (fS.class == 0) {
                // goto LABEL_71;
            }
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_308;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0, v396, v115);
            if (Integer.class == 0) {
                // goto LABEL_71;
            }
            v44 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_362;
            }
            v122 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v123 = env;
            NativeSupport.raw(a1, v118, 0, v122);
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            v44 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_362;
            }
            v128 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v118[1] = v128;
            v118[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_71;
            }
            v132 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_308;
            }
            v134 = NativeSupport.raw(a1, 3, Object.class, 0, v118);
            v134[0] = v413;
            v134[1] = "u";
            v134[2] = v132;
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_71;
            }
            v410 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_71;
            }
            v410 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v140 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 75117, v140);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        v48 = NativeSupport.raw(a1, 3, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_71;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_71;
        }
        v52 = Integer.valueOf();
        v48[0] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_71;
        }
        v57 = Long.valueOf();
        v48[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v58 = Long.valueOf();
        v48[2] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_71;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_71;
        }
        v413 = InternalUtil.invokeSpread();
        v63 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_64:
            // goto LABEL_309;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(75118, v410))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_71;
            }
            if (lookup == 0) {
                // goto LABEL_71;
            }
            v411 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (CallSite.class == 0) {
                // goto LABEL_71;
            }
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_308;
            }
            v143 = NativeSupport.raw(a1, 3, Class.class, 0);
            v26 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v26 = env;
            if (String.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v143, 1, String.class);
            v26 = env;
            if (MethodType.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v143, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_71;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (MO.class == 0) {
                // goto LABEL_71;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_71;
            }
            v79 = env;
            if (self.findStatic == 0) {
                // goto LABEL_361;
            }
            v398 = NativeSupport.raw(a1, "c");
            v412 = v411.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (bE.class == 0) {
                // goto LABEL_71;
            }
            v26 = env;
            if (Class.class == 0) {
                // goto LABEL_308;
            }
            v153 = NativeSupport.raw(a1, 4, Class.class, 0, v398, v149);
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, v153, 0, Object.class);
            v156 = env;
            NativeSupport.raw(a1, v153, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            v44 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_362;
            }
            v161 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v153[2] = v161;
            v153[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_71;
            }
            v165 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v26 = env;
            if (Object.class == 0) {
                // goto LABEL_308;
            }
            v167 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
            v167[0] = v411;
            v167[1] = "U";
            v167[2] = v165;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_71;
            }
            v410 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_71;
            }
            v410 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v171 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 75118, v171);
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        v175 = NativeSupport.raw(a1, 4, Object.class, 0, v48);
        v175[0] = v45;
        v175[1] = v413;
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_71;
        }
        v180 = Long.valueOf();
        v175[2] = v180;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v181 = Long.valueOf();
        v175[3] = v181;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_71;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_71;
        }
        InternalUtil.invokeSpread();
        v63 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_71;
        }
        if (self == 0) {
            v44 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
        }
        if (MO.class == 0) {
            // goto LABEL_71;
        }
        v44 = env;
        v411 = NativeSupport.raw(a1, self, self.B);
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (CJm.class == 0) {
            // goto LABEL_71;
        }
        if (self.c == 0) {
            // goto LABEL_71;
        }
        v413 = v24.c();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(75119, v410))) != 0) {
            // goto LABEL_211;
        }
        if (Object.class == 0) {
            // goto LABEL_71;
        }
        if (lookup == 0) {
            // goto LABEL_71;
        }
        v190 = Object.lookup();
        // goto LABEL_71;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_308;
        }
        v192 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, v192, 0, MethodHandles.Lookup.class);
        v26 = env;
        if (String.class == 0) {
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, v192, 1, String.class);
        v26 = env;
        if (MethodType.class == 0) {
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, v192, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_71;
        }
        v198 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        // goto LABEL_71;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_71;
        }
        v79 = env;
        if (self.findStatic == 0) {
            // goto LABEL_361;
        }
        v400 = NativeSupport.raw(a1, "c");
        v412 = v190.findStatic();
        // goto LABEL_71;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_308;
        }
        v204 = NativeSupport.raw(a1, 3, Class.class, 0, v400, v198);
        if (Integer.class == 0) {
            // goto LABEL_71;
        }
        v44 = env;
        v208 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v204[0] = v208;
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        v44 = env;
        v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v204[1] = v213;
        v204[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_71;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        v218 = NativeSupport.raw(a1, 3, Object.class, 0, v204);
        v218[0] = v190;
        v218[1] = "u";
        v218[2] = v216;
        if (InternalUtil.class == 0) {
            // goto LABEL_71;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_71;
        }
        v410 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_71;
        }
        v410 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v224 = NewGlobalRef(v410);
        v410 = sub_46EF4360ED20(a1, 75119, v224);
        // label LABEL_211:
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        v226 = NativeSupport.raw(a1, 3, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_71;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_71;
        }
        v230 = Integer.valueOf();
        v226[0] = v230;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_71;
        }
        v235 = Long.valueOf();
        v226[1] = v235;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v236 = Long.valueOf();
        v226[2] = v236;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_71;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_71;
        }
        v412 = InternalUtil.invokeSpread();
        v63 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(75120, v410))) != 0) {
            // label LABEL_251:
            v26 = env;
            v275 = NativeSupport.raw(a1, 4, Object.class, 0, v226);
            v275[0] = v411;
            v275[1] = v412;
            v280 = Long.valueOf();
            v275[2] = v280;
            v281 = Long.valueOf();
            v275[3] = v281;
            InternalUtil.invokeSpread();
            v63 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (((int)(NativeSupport.raw(75121, v410))) == 0) {
                    v287 = Object.lookup();
                    return;
                    v289 = new Class[3];
                    v289[0] = MethodHandles.Lookup.class;
                    v289[1] = String.class;
                    v289[2] = MethodType.class;
                    v296 = MethodType.methodType();
                    return;
                    v413 = v287.findStatic();
                    v305 = new Class[2];
                    v305[0] = Integer.TYPE;
                    v305[1] = Long.TYPE;
                    v312 = MethodType.methodType();
                    v314 = new Object[3];
                    v314[0] = v287;
                    v314[1] = "n";
                    v314[2] = v312;
                    v410 = InternalUtil.invokeMethodHandle();
                    v410 = InternalUtil.spreadOf();
                    v320 = NewGlobalRef(v410);
                    v410 = sub_46EF4360ED20(a1, 75121, v320);
                }
                v322 = new Object[2];
                v326 = Integer.valueOf();
                v322[0] = v326;
                v330 = Long.valueOf();
                v322[1] = v330;
                v334 = InternalUtil.invokeSpread();
                v336 = v334.intValue();
                self.U = v336;
                return;
            }
            // goto LABEL_71;
            // goto LABEL_308;
        }
        // label LABEL_71:
        v64 = env;
        // goto LABEL_309;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_308;
        }
        v243 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        // label LABEL_308:
        // goto LABEL_309;
        NativeSupport.raw(a1, v243, 2, v246);
        if (methodType == 0) {
            // goto LABEL_71;
        }
        v249 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        // goto LABEL_71;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_71;
        }
        v79 = env;
        v402 = NativeSupport.raw(a1, "c");
        v414 = v241.findStatic();
        // goto LABEL_71;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_308;
        }
        v255 = NativeSupport.raw(a1, 4, Class.class, 0, v402, v249);
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, v255, 0, Object.class);
        v255[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_71;
        }
        v44 = env;
        v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v255[2] = v262;
        v255[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_71;
        }
        v265 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v26 = env;
        v267 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
        v267[0] = v241;
        v267[1] = "U";
        v267[2] = v265;
        v410 = Object.invokeMethodHandle();
        v410 = Object.spreadOf();
        v271 = NewGlobalRef(v410);
        v410 = sub_46EF4360ED20(a1, 75120, v271);
        // goto LABEL_251;
        // goto LABEL_71;
        // goto LABEL_308;
        // goto LABEL_362;
        // label LABEL_361:
        // goto LABEL_309;
        // label LABEL_362:
        // label LABEL_309:
        v339 = NativeSupport.raw(a1);
        if (((int)(NativeSupport.raw(75122, v410))) == 0) {
            v359 = Object.lookup();
            return;
            v361 = new Class[3];
            v361[0] = MethodHandles.Lookup.class;
            v361[1] = String.class;
            v361[2] = MethodType.class;
            v367 = MethodType.methodType();
            return;
            v359.findStatic();
            v376 = new Class[2];
            v376[0] = Integer.TYPE;
            v376[1] = Long.TYPE;
            v384 = MethodType.methodType();
            v386 = new Object[3];
            v386[0] = v359;
            v386[1] = "n";
            v386[2] = v384;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v392 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 75122, v392);
        }
        v341 = new Object[2];
        v345 = Integer.valueOf();
        v341[0] = v345;
        v349 = Long.valueOf();
        v341[1] = v349;
        v353 = InternalUtil.invokeSpread();
        v355 = v353.intValue();
        self.U = v355;
        if (v339 != 0) {
            Throw(v339);
            return;
        }
        // goto LABEL_329;
    }

    private void J(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3cc89ef0  (([Ljava/lang/Object;)La/Qz;)
    // lift confidence: low
    private Qz s(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            int v22;
            int v26;
            int v31;
            int v35;
            int v40;
            int v44;
            int v50;
            int v54;
            int v60;
            int v64;
            int v70;
            int v74;
            long v85;
            long v86;
            long v87;
            long v88;

        v87.m256i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_143;
        }
        if (arg0.length <= 0) {
            // goto LABEL_146;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_146:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_143;
        }
        v86 = arg0[0].longValue();
        v15 = MO.b ^ v86;
        v87.m256i_i64[0] = 0x732E92F768B3;
        v86 = v15 ^ 0x732E92F768B3;
        v18 = new Qz();
        if (v18 == 0) {
            return null;
        }
        if (v18 == 0) {
            // goto LABEL_143;
        }
        super.<init>();
        v87.m256i_i64[0] = self;
        if (self == 0) {
        }
        v87.m256i_i64[0] = v87.m256i_i64[0].V;
        v87.m256i_i64[1] = v15 ^ 0x7669808AA3A7;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        v87.m256i_i32[4] = 2;
        v87.m256i_i64[2] = new Object[v87.m256i_u32[4]];
        if (v87.m256i_i64[2] == 0) {
            return null;
        }
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v22 = *(v87.m256i_u64[2]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v88 = 1;
        v87.m256i_i64[3] = v88;
        if (v87.m256i_i64[1] == 0) {
            // goto LABEL_143;
        }
        *((v22) + 1)[0] = /*value unresolved*/ null;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = Long.valueOf(v87.m256i_u64[2]);
        v87.m256i_i32[6] = 0;
        v26 = *(v87.m256i_u64[1]);
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v87.m256i_i64[3] = *((v26) + 1);
        v26[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_143;
        }
        v86 = self.t(v87);
        if (v18 == 0) {
            // goto LABEL_143;
        }
        v85 = v18.l(v86);
        v87.m256i_i64[0] = self;
        if (self == 0) {
        }
        v87.m256i_i64[0] = v87.m256i_i64[0].N;
        v87.m256i_i64[1] = v15 ^ 0x7669808AA3A7;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        v87.m256i_i32[4] = 2;
        v87.m256i_i64[2] = new Object[v87.m256i_u32[4]];
        if (v87.m256i_i64[2] == 0) {
            return null;
        }
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v31 = *(v87.m256i_u64[2]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v88 = 1;
        v87.m256i_i64[3] = v88;
        if (v87.m256i_i64[1] == 0) {
            // goto LABEL_143;
        }
        *((v31) + 1)[0] = /*value unresolved*/ null;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = Long.valueOf(v87.m256i_u64[2]);
        v87.m256i_i32[6] = 0;
        v35 = *(v87.m256i_u64[1]);
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v87.m256i_i64[3] = *((v35) + 1);
        v35[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_143;
        }
        v86 = self.t(v87);
        if (v85 == 0) {
            // goto LABEL_143;
        }
        v85 = v85.x(v86);
        v87.m256i_i64[0] = self;
        if (self == 0) {
        }
        v87.m256i_i64[0] = v87.m256i_i64[0].t;
        v87.m256i_i64[1] = v15 ^ 0x732E92F768B3;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        v87.m256i_i32[4] = 2;
        v87.m256i_i64[2] = new Object[v87.m256i_u32[4]];
        if (v87.m256i_i64[2] == 0) {
            return null;
        }
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v40 = *(v87.m256i_u64[2]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v88 = 1;
        v87.m256i_i64[3] = v88;
        if (v87.m256i_i64[1] == 0) {
            // goto LABEL_143;
        }
        *((v40) + 1)[0] = /*value unresolved*/ null;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = Long.valueOf(v87.m256i_u64[2]);
        v87.m256i_i32[6] = 0;
        v44 = *(v87.m256i_u64[1]);
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v87.m256i_i64[3] = *((v44) + 1);
        v44[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_143;
        }
        v86 = self.A(v87);
        if (v85 == 0) {
            // goto LABEL_143;
        }
        v85 = v85.z(v86);
        v87.m256i_i64[0] = self;
        if (self == 0) {
        }
        v87.m256i_i64[0] = v87.m256i_i64[0].K;
        v87.m256i_i64[1] = v15 ^ 0x732E92F768B3;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        v87.m256i_i32[4] = 2;
        v87.m256i_i64[2] = new Object[v87.m256i_u32[4]];
        if (v87.m256i_i64[2] == 0) {
            return null;
        }
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v50 = *(v87.m256i_u64[2]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v88 = 1;
        v87.m256i_i64[3] = v88;
        if (v87.m256i_i64[1] == 0) {
            // goto LABEL_143;
        }
        *((v50) + 1)[0] = /*value unresolved*/ null;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = Long.valueOf(v87.m256i_u64[2]);
        v87.m256i_i32[6] = 0;
        v54 = *(v87.m256i_u64[1]);
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v87.m256i_i64[3] = *((v54) + 1);
        v54[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_143;
        }
        v86 = self.A(v87);
        if (v85 == 0) {
            // goto LABEL_143;
        }
        v85 = v85.R(v86);
        v87.m256i_i64[0] = self;
        if (self == 0) {
        }
        v87.m256i_i64[0] = v87.m256i_i64[0].Z;
        v87.m256i_i64[1] = v15 ^ 0x732E92F768B3;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        v87.m256i_i32[4] = 2;
        v87.m256i_i64[2] = new Object[v87.m256i_u32[4]];
        if (v87.m256i_i64[2] == 0) {
            return null;
        }
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v60 = *(v87.m256i_u64[2]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v88 = 1;
        v87.m256i_i64[3] = v88;
        if (v87.m256i_i64[1] == 0) {
            // goto LABEL_143;
        }
        *((v60) + 1)[0] = /*value unresolved*/ null;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = Long.valueOf(v87.m256i_u64[2]);
        v87.m256i_i32[6] = 0;
        v64 = *(v87.m256i_u64[1]);
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v87.m256i_i64[3] = *((v64) + 1);
        v64[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_143;
        }
        v86 = self.A(v87);
        if (v85 == 0) {
            // goto LABEL_143;
        }
        v85 = v85.g(v86);
        v87.m256i_i64[0] = self;
        if (self == 0) {
        }
        v87.m256i_i64[0] = v87.m256i_i64[0].R;
        v87.m256i_i64[1] = v15 ^ 0x1AF91E692CAD;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        v87.m256i_i32[4] = 2;
        v87.m256i_i64[2] = new Object[v87.m256i_u32[4]];
        if (v87.m256i_i64[2] == 0) {
            return null;
        }
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v70 = *(v87.m256i_u64[2]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v88 = 1;
        v87.m256i_i64[3] = v88;
        if (v87.m256i_i64[1] == 0) {
            // goto LABEL_143;
        }
        *((v70) + 1)[0] = /*value unresolved*/ null;
        *(v87.m256i_u64[1]) = *v87.m256i_i8;
        v87.m256i_i64[0] = v87.m256i_i64[2];
        *(v87.m256i_u64[2]) = *(v87.m256i_u64[1]);
        v87.m256i_i64[1] = v87.m256i_i64[3];
        v87.m256i_i64[2] = Long.valueOf(v87.m256i_u64[2]);
        v87.m256i_i32[6] = 0;
        v74 = *(v87.m256i_u64[1]);
        v87.m256i_i64[2] = v87.m256i_i64[3];
        v87.m256i_i64[3] = *((v74) + 1);
        v74[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_143:
            // goto LABEL_146;
        }
        v86 = self.J(v87);
        if (v85 != 0) {
            v85 = v85.H(v86);
            return null;
        }
        // goto LABEL_143;
    }

    // native EA: 0x46ef3cc8ba00  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void z(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v7;
            long v18;
            long v22;
            long v23;
            long v24;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v47;
            long v49;
            long v56;
            long v61;
            long v70;
            long v72;
            long v78;
            byte v81;
            int v85;
            long v86;
            long v93;
            long v97;
            long v102;
            long v103;
            long v108;
            long v110;
            long v117;
            long v125;
            long v138;
            long v140;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v155;
            long v156;
            long v160;
            long v162;
            long v163;
            Object[] v164 = new Object[6];

        v163 = 0;
        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 0) {
            // goto LABEL_40;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_40:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_42;
        }
        v162 = arg0[0].longValue();
        v163 = 1;
        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if ((((int)v163) >= arg0.length) || (((int)v163) < 0)) {
            // goto LABEL_43;
        }
        v162 = arg0[v163];
        if ((v162 instanceof bZ) == 0) {
            // label LABEL_43:
            return;
        }
        v18 = MO.b ^ v162;
        if (CNF.class == 0) {
            // goto LABEL_21;
        }
        if (CNF.class == 0) {
            // goto LABEL_21;
        }
        v22 = env;
        if (CNF.A == 0) {
            // goto LABEL_96;
        }
        v162 = NativeSupport.raw(a1, CNF.class, CNF.A);
        if (NativeSupport.hasException()) {
            // label LABEL_21:
            v23 = NativeSupport.exceptionOccurred();
            // goto LABEL_22;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_93;
        }
        if (dt.class == 0) {
            // goto LABEL_21;
        }
        v81 = arg0[2] instanceof dt;
        if (v81 == 0) {
            // goto LABEL_94;
        }
        if (dt.class == 0) {
            // goto LABEL_21;
        }
        if (self.ordinal == 0) {
            // goto LABEL_21;
        }
        if (arg0[2] == 0) {
            // goto LABEL_98;
        }
        v163 = arg0[2].ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        if (v162 == 0) {
            // label LABEL_98:
            // label LABEL_94:
            v22 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_21;
            // label LABEL_96:
            v23 = NativeSupport.raw(a1);
            // label LABEL_22:
            v26 = env;
            if (MatchException.class != 0) {
                if ((NativeSupport.raw(a1, v23, MatchException.class)) != 0) {
                    // label LABEL_24:
                    // label LABEL_25:
                    if (((int)(NativeSupport.raw(75125, v160))) == 0) {
                        v47 = Object.lookup();
                        return;
                        v49 = new Class[3];
                        v49[0] = MethodHandles.Lookup.class;
                        v49[1] = String.class;
                        v49[2] = MethodType.class;
                        v56 = MethodType.methodType();
                        return;
                        v47.findStatic();
                        return;
                        v61 = new Class[3];
                        v61[0] = Object.class;
                        v61[1] = Long.TYPE;
                        v61[2] = Long.TYPE;
                        v70 = MethodType.methodType();
                        v72 = new Object[3];
                        v72[0] = v47;
                        v72[1] = "u";
                        v72[2] = v70;
                        v160 = InternalUtil.invokeMethodHandle();
                        v160 = InternalUtil.spreadOf();
                        v78 = NewGlobalRef(v160);
                        v160 = sub_46EF4360ED20(a1, 75125, v78);
                    }
                    v28 = new Object[3];
                    v28[0] = v23;
                    v33 = Long.valueOf();
                    v28[1] = v33;
                    v34 = Long.valueOf();
                    v28[2] = v34;
                    v38 = InternalUtil.invokeSpread();
                    if (v38 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_42:
                    // goto LABEL_43;
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_49:
            Throw(v23);
            return;
        }
        v85 = 0xFE3AA029BCA4127C.length;
        if ((((int)v18) >= v85) || (((int)v18) < 0)) {
            // label LABEL_93:
            // goto LABEL_94;
        }
        v86 = GetPrimitiveArrayCritical(v162, 0);
        v162 = *(v86 + (4 * ((int)v18)));
        ReleasePrimitiveArrayCritical(v162, v86, 2);
        if (((int)v162) != 1) {
            if (((int)v162) == 2) {
                // goto LABEL_100;
            }
            if (((int)v162) == 3) {
                // goto LABEL_100;
            }
            v148 = env;
            if (MatchException.class == 0) {
                v24 = NativeSupport.raw(a1);
                // goto LABEL_49;
            }
            v150 = NativeSupport.raw(a1, MatchException.class);
            if (v150 == 0) {
                v152 = NativeSupport.exceptionOccurred();
                if ((v152 instanceof MatchException) == 0) {
                    Throw(v152);
                    return;
                }
                // goto LABEL_25;
            }
            if (v150 != 0) {
                super.<init>(0, stack[1]);
                Throw(v150);
            } else {
                v154 = env;
                if (NullPointerException.class == 0) {
                    v155 = NativeSupport.raw(a1);
                    // label LABEL_156:
                    v156 = env;
                    if (MatchException.class != 0) {
                        if ((NativeSupport.raw(a1, v155)) != 0) {
                            // goto LABEL_24;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_49;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v155 = NativeSupport.exceptionOccurred();
            // goto LABEL_156;
        }
        // label LABEL_100:
        v162 = 2;
        v164 = v18;
        if (((int)(NativeSupport.raw(75126, v160))) == 0) {
            v108 = Object.lookup();
            return;
            v110 = new Class[3];
            v110[0] = MethodHandles.Lookup.class;
            v110[1] = String.class;
            v110[2] = MethodType.class;
            v117 = MethodType.methodType();
            return;
            v108.findStatic();
            v125 = new Class[4];
            v125[0] = Object.class;
            v125[1] = Integer.TYPE;
            v125[2] = Long.TYPE;
            v125[3] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v108;
            v140[1] = "U";
            v140[2] = v138;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 75126, v146);
        }
        v93 = new Object[4];
        v93[0] = v152;
        v97 = Integer.valueOf();
        v93[1] = v97;
        v102 = Long.valueOf();
        v93[2] = v102;
        v103 = Long.valueOf();
        v93[3] = v103;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3cc8d500  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void G(Object[] arg0) {
            byte v13;
            long v22;
            long v23;
            long v25;
            long v29;
            long v31;
            long v37;
            long v38;
            long v42;
            long v45;
            long v47;
            long v54;
            long v59;
            long v62;
            long v70;
            long v72;
            long v78;
            long v80;
            long v85;
            long v90;
            long v91;
            long v96;
            long v98;
            long v104;
            long v112;
            long v123;
            long v126;
            long v128;
            long v134;
            long v139;

        if (arg0 == 0) {
            // goto LABEL_27;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_27;
        }
        if ((arg0[0] instanceof bZ) == 0) {
            // goto LABEL_25;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if ((arg0[1] instanceof dt) == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // label LABEL_27:
            return;
        }
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_26;
        }
        if (arg0[2] == 0) {
            // goto LABEL_45;
        }
        arg0[2].longValue();
        v25 = NativeSupport.exceptionOccurred();
        // label LABEL_31:
        v29 = env;
        if (MatchException.class != 0) {
            if ((NativeSupport.raw(a1, v25, MatchException.class)) != 0) {
                if (((int)(NativeSupport.raw(75123, v139))) == 0) {
                    v45 = Object.lookup();
                    return;
                    v47 = new Class[3];
                    v47[0] = MethodHandles.Lookup.class;
                    v47[1] = String.class;
                    v47[2] = MethodType.class;
                    v54 = MethodType.methodType();
                    return;
                    v45.findStatic();
                    return;
                    v59 = new Class[3];
                    v62 = env;
                    NativeSupport.raw(a1, v59, 0, Object.class);
                    v59[1] = Long.TYPE;
                    v59[2] = Long.TYPE;
                    v70 = MethodType.methodType();
                    v72 = new Object[3];
                    v72[0] = v45;
                    v72[1] = "u";
                    v72[2] = v70;
                    v139 = InternalUtil.invokeMethodHandle();
                    v139 = InternalUtil.spreadOf();
                    v78 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(a1, 75123, v78);
                }
                v31 = new Object[3];
                v31[0] = v25;
                v37 = Long.valueOf();
                v31[1] = v37;
                v38 = Long.valueOf();
                v31[2] = v38;
                v42 = InternalUtil.invokeSpread();
                if (v42 != 0) {
                    Throw(v42);
                    return;
                }
                // label LABEL_45:
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v25);
        return;
        v22 = env;
        // goto LABEL_31;
        NativeSupport.raw(a1, arg0[1], v23);
        if (((int)(NativeSupport.raw(75124, v139))) == 0) {
            v96 = Object.lookup();
            return;
            v98 = new Class[3];
            v98[0] = MethodHandles.Lookup.class;
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v104 = MethodType.methodType();
            return;
            v96.findStatic();
            v112 = new Class[4];
            v112[0] = Object.class;
            v112[1] = Integer.TYPE;
            v123 = GetStaticObjectField(Long.class);
            v112[2] = v123;
            v112[3] = Long.TYPE;
            v126 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v96;
            v128[1] = "U";
            v128[2] = v126;
            v139 = InternalUtil.invokeMethodHandle();
            v139 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(a1, 75124, v134);
        }
        v80 = new Object[4];
        v80[0] = arg0[0];
        v85 = Integer.valueOf();
        v80[1] = v85;
        v90 = Long.valueOf();
        v80[2] = v90;
        v91 = Long.valueOf();
        v80[3] = v91;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3cc8ec00  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Q(Object[] arg0) {
            byte v10;
            byte v20;
            long v28;
            long v29;
            long v31;
            long v34;
            long v36;
            long v42;
            long v43;
            long v47;
            long v50;
            long v52;
            long v59;
            long v64;
            long v67;
            long v75;
            long v77;
            long v83;
            long v85;
            long v90;
            long v95;
            long v96;
            long v101;
            long v103;
            long v109;
            long v117;
            long v128;
            long v131;
            long v133;
            long v139;
            long v144;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_47;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        if ((arg0[0] instanceof bZ) == 0) {
            // label LABEL_20:
            // goto LABEL_48;
        }
        if (arg0.length <= 2) {
            // label LABEL_17:
            // goto LABEL_48;
        }
        v20 = arg0[2] instanceof CEm;
        if (v20 == 0) {
            // goto LABEL_20;
        }
        v31 = NativeSupport.exceptionOccurred();
        // label LABEL_33:
        v34 = env;
        if (MatchException.class != 0) {
            if ((NativeSupport.raw(a1, v31, MatchException.class)) != 0) {
                if (((int)(NativeSupport.raw(75127, v144))) == 0) {
                    v50 = Object.lookup();
                    return;
                    v52 = new Class[3];
                    v52[0] = MethodHandles.Lookup.class;
                    v52[1] = String.class;
                    v52[2] = MethodType.class;
                    v59 = MethodType.methodType();
                    return;
                    v50.findStatic();
                    return;
                    v64 = new Class[3];
                    v67 = env;
                    NativeSupport.raw(a1, v64, 0, Object.class);
                    v64[1] = Long.TYPE;
                    v64[2] = Long.TYPE;
                    v75 = MethodType.methodType();
                    v77 = new Object[3];
                    v77[0] = v50;
                    v77[1] = "u";
                    v77[2] = v75;
                    v144 = InternalUtil.invokeMethodHandle();
                    v144 = InternalUtil.spreadOf();
                    v83 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(a1, 75127, v83);
                }
                v36 = new Object[3];
                v36[0] = v31;
                v42 = Long.valueOf();
                v36[1] = v42;
                v43 = Long.valueOf();
                v36[2] = v43;
                v47 = InternalUtil.invokeSpread();
                if (v47 != 0) {
                    Throw(v47);
                    return;
                }
                // label LABEL_47:
                // label LABEL_48:
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v31);
        return;
        v28 = env;
        // goto LABEL_33;
        NativeSupport.raw(a1, arg0[2], v29);
        if (((int)(NativeSupport.raw(75128, v144))) == 0) {
            v101 = Object.lookup();
            return;
            v103 = new Class[3];
            v103[0] = MethodHandles.Lookup.class;
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v109 = MethodType.methodType();
            return;
            v101.findStatic();
            v117 = new Class[4];
            v117[0] = Object.class;
            v117[1] = Integer.TYPE;
            v128 = GetStaticObjectField(Long.class);
            v117[2] = v128;
            v117[3] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v101;
            v133[1] = "U";
            v133[2] = v131;
            v144 = InternalUtil.invokeMethodHandle();
            v144 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v144);
            v144 = sub_46EF4360ED20(a1, 75128, v139);
        }
        v85 = new Object[4];
        v85[0] = arg0[0];
        v90 = Integer.valueOf();
        v85[1] = v90;
        v95 = Long.valueOf();
        v85[2] = v95;
        v96 = Long.valueOf();
        v85[3] = v96;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3cc90320  (([Ljava/lang/Object;)La/dt;)
    // lift confidence: low
    private dt t(Object[] arg0) {
            byte v7;
            long v17;
            long v18;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            int v39;
            long v44;
            long v46;
            long v49;
            long v53;
            long v55;
            long v62;
            long v68;
            long v72;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v92;
            long v96;
            long v97;
            long v102;
            long v104;
            long v111;
            long v116;
            long v119;
            long v127;
            long v129;
            long v135;
            long v142;
            long v144;

        if (arg0 == 0) {
            // goto LABEL_87;
        }
        if (arg0.length <= 0) {
            // goto LABEL_88;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_88;
        }
        if (arg0[0] == 0) {
            // label LABEL_87:
            // label LABEL_88:
            return null;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_14;
        }
        v17 = env;
        if (bZ.class == 0) {
            // goto LABEL_72;
        }
        if ((NativeSupport.raw(a1, arg0[1], bZ.class)) == 0) {
            // label LABEL_14:
            v17 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_16:
            v18 = NativeSupport.exceptionOccurred();
            // goto LABEL_73;
            // goto LABEL_72;
        }
        if (((int)(NativeSupport.raw(75129, v142))) != 0) {
            // label LABEL_22:
            v25 = env;
            v26 = NativeSupport.raw(a1, 3, Object.class, 0);
            v26[0] = arg0[1];
            if (Long.class == 0) {
                // goto LABEL_16;
            }
            if (Long.class == 0) {
                // goto LABEL_16;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_16;
            }
            v32 = Long.valueOf();
            v26[1] = v32;
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            v33 = Long.valueOf();
            v26[2] = v33;
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_16;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_16;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_16;
            }
            v37 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            if (Integer.class == 0) {
                // goto LABEL_16;
            }
            if (self.intValue == 0) {
                // goto LABEL_16;
            }
            v39 = v37.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_16;
            }
            if (v39 == 1) {
            } else {
                if (v39 == 0) {
                    if (dt.class == 0) {
                        // goto LABEL_16;
                    }
                    if (dt.class == 0) {
                        // goto LABEL_16;
                    }
                    v17 = env;
                    NativeSupport.raw(a1, dt.class, dt.i);
                    return null;
                    // goto LABEL_16;
                    // goto LABEL_72;
                }
            }
            return null;
            // goto LABEL_122;
        }
        if (Object.class == 0) {
            // goto LABEL_16;
        }
        if (lookup == 0) {
            // goto LABEL_16;
        }
        v44 = Object.lookup();
        // goto LABEL_16;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_122;
        }
        v46 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        // label LABEL_122:
        v18 = NativeSupport.raw(a1);
        // goto LABEL_73;
        NativeSupport.raw(a1, v46, 2, v49);
        if (methodType == 0) {
            // goto LABEL_16;
        }
        v53 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        // goto LABEL_16;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_16;
        }
        v55 = env;
        NativeSupport.raw(a1, "c");
        v44.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if (Integer.class == 0) {
            // goto LABEL_16;
        }
        v17 = env;
        v144 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v25 = env;
        v62 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        NativeSupport.raw(a1, v62, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_16;
        }
        v17 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_72;
        }
        v68 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v62[1] = v68;
        v62[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_16;
        }
        v72 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        v25 = env;
        v74 = NativeSupport.raw(a1, 3, Object.class, 0, v62, v53);
        v74[0] = v44;
        v74[1] = "U";
        v74[2] = v72;
        if (InternalUtil.class == 0) {
            // goto LABEL_16;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_16;
        }
        v142 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_16;
        }
        v142 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        v80 = NewGlobalRef(v142);
        v142 = sub_46EF4360ED20(a1, 75129, v80);
        // goto LABEL_22;
        // goto LABEL_122;
        // label LABEL_72:
        v18 = NativeSupport.raw(a1);
        // goto LABEL_73;
        v18 = NativeSupport.raw(a1);
        // label LABEL_73:
        v83 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_92;
        }
        if ((NativeSupport.raw(a1, v18, MatchException.class)) == 0) {
            // label LABEL_92:
            v97 = env;
            // goto LABEL_93;
        }
        if (((int)(NativeSupport.raw(75131, v142))) == 0) {
            v102 = Object.lookup();
            return null;
            v104 = new Class[3];
            v104[0] = MethodHandles.Lookup.class;
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v111 = MethodType.methodType();
            return null;
            v102.findStatic();
            return null;
            v116 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v116, 0, Object.class);
            v116[1] = Long.TYPE;
            v116[2] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v102;
            v129[1] = "u";
            v129[2] = v127;
            v142 = InternalUtil.invokeMethodHandle();
            v142 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(a1, 75131, v135);
        }
        v85 = new Object[3];
        v85[0] = v18;
        v91 = Long.valueOf();
        v85[1] = v91;
        v92 = Long.valueOf();
        v85[2] = v92;
        v96 = InternalUtil.invokeSpread();
        if (v96 != 0) {
            v97 = env;
            // label LABEL_93:
            NativeSupport.raw(a1, v96);
            return null;
        }
        // goto LABEL_87;
    }

    // native EA: 0x46ef3cc91a20  (([Ljava/lang/Object;)La/dt;)
    // lift confidence: low
    private dt A(Object[] arg0) {
            byte v7;
            long v17;
            long v18;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            int v39;
            long v44;
            long v46;
            long v53;
            long v55;
            long v62;
            long v68;
            long v72;
            long v74;
            long v80;
            long v84;
            long v86;
            long v92;
            long v93;
            long v97;
            long v98;
            long v103;
            long v105;
            long v112;
            long v117;
            long v120;
            long v128;
            long v130;
            long v136;
            long v142;
            long v144;

        if (arg0 == 0) {
            // goto LABEL_91;
        }
        if (arg0.length <= 0) {
            // goto LABEL_92;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_92;
        }
        if (arg0[0] == 0) {
            // label LABEL_91:
            // label LABEL_92:
            return null;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_14;
        }
        v17 = env;
        if ((NativeSupport.raw(a1, arg0[1], bZ.class)) == 0) {
            // label LABEL_14:
            v17 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_16:
            v18 = NativeSupport.exceptionOccurred();
            // goto LABEL_77;
            // goto LABEL_76;
        }
        if (((int)(NativeSupport.raw(75130, v142))) != 0) {
            // goto LABEL_22;
        }
        if (Object.class == 0) {
            // goto LABEL_16;
        }
        if (lookup == 0) {
            // goto LABEL_16;
        }
        v44 = Object.lookup();
        // goto LABEL_16;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_69;
        }
        v46 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
        v25 = env;
        if (String.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, v46, 1, String.class);
        v25 = env;
        if (MethodType.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, v46, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_16;
        }
        v53 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        // goto LABEL_16;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_16;
        }
        v55 = env;
        if (self.findStatic == 0) {
            v18 = NativeSupport.raw(a1);
            // goto LABEL_77;
        }
        NativeSupport.raw(a1, "c");
        v44.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if (Integer.class == 0) {
            // goto LABEL_16;
        }
        v17 = env;
        v144 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_69;
        }
        v62 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_69;
        }
        NativeSupport.raw(a1, v62, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_16;
        }
        v17 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_76;
        }
        v68 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v62[1] = v68;
        v62[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_16;
        }
        v72 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_69;
        }
        v74 = NativeSupport.raw(a1, 3, Object.class, 0, v62, v53);
        v74[0] = v44;
        v74[1] = "U";
        v74[2] = v72;
        if (InternalUtil.class == 0) {
            // goto LABEL_16;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_16;
        }
        v142 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_16;
        }
        v142 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        v80 = NewGlobalRef(v142);
        v142 = sub_46EF4360ED20(a1, 75130, v80);
        // label LABEL_22:
        v25 = env;
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_16;
        }
        if (Long.class == 0) {
            // goto LABEL_16;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_16;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        v33 = Long.valueOf();
        v26[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_16;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_16;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_16;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if (Integer.class == 0) {
            // goto LABEL_16;
        }
        if (self.intValue == 0) {
            // goto LABEL_16;
        }
        v39 = v37.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_16;
        }
        if (v39 != 0) {
            return null;
        }
        if (dt.class == 0) {
            // goto LABEL_16;
        }
        if (dt.class == 0) {
            // goto LABEL_16;
        }
        v17 = env;
        NativeSupport.raw(a1, dt.class, dt.F);
        return null;
        // goto LABEL_16;
        // goto LABEL_76;
        // label LABEL_69:
        v18 = NativeSupport.raw(a1);
        // goto LABEL_77;
        // label LABEL_76:
        v18 = NativeSupport.raw(a1);
        // label LABEL_77:
        v84 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        if ((NativeSupport.raw(a1, v18, MatchException.class)) == 0) {
            // label LABEL_96:
            v98 = env;
            // goto LABEL_97;
        }
        if (((int)(NativeSupport.raw(75132, v142))) == 0) {
            v103 = Object.lookup();
            return null;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v112 = MethodType.methodType();
            return null;
            v103.findStatic();
            return null;
            v117 = new Class[3];
            v120 = env;
            NativeSupport.raw(a1, v117, 0, Object.class);
            v117[1] = Long.TYPE;
            v117[2] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v103;
            v130[1] = "u";
            v130[2] = v128;
            v142 = InternalUtil.invokeMethodHandle();
            v142 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(a1, 75132, v136);
        }
        v86 = new Object[3];
        v86[0] = v18;
        v92 = Long.valueOf();
        v86[1] = v92;
        v93 = Long.valueOf();
        v86[2] = v93;
        v97 = InternalUtil.invokeSpread();
        if (v97 != 0) {
            v98 = env;
            // label LABEL_97:
            NativeSupport.raw(a1, v97);
            return null;
        }
        // goto LABEL_91;
    }

    private CEm J(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3cc930e0  (([Ljava/lang/Object;)La/bZ;)
    // lift confidence: low
    private static bZ Q(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x4, CallNonvirtualVoidMethodA x4, ExceptionCheck x367, ExceptionClear x158, ExceptionOccurred x170, GetArrayLength x24, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x99, IsInstanceOf x156, NewGlobalRef x36, NewIntArray x3, NewObjectArray x144, NewStringUTF x72, SetIntArrayRegion x21, SetObjectArrayElement x376, Throw x2, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ccad660  (([Ljava/lang/Object;)La/bZ;)
    // lift confidence: low
    private static bZ c(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallNonvirtualVoidMethodA x3, ExceptionCheck x525, GetArrayLength x33, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x153, IsInstanceOf x1, NewGlobalRef x52, NewIntArray x3, NewObjectArray x208, NewStringUTF x104, SetIntArrayRegion x32, SetObjectArrayElement x526, ThrowNew x42
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ccd0550  (([Ljava/lang/Object;)La/bZ;)
    // lift confidence: low
    private static bZ Z(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallNonvirtualVoidMethodA x3, ExceptionCheck x445, GetArrayLength x29, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x129, IsInstanceOf x1, NewGlobalRef x44, NewIntArray x3, NewObjectArray x176, NewStringUTF x88, SetIntArrayRegion x28, SetObjectArrayElement x446, ThrowNew x38
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3ccee050  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void C(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v31;
            long v33;
            long v40;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            Object[] v65 = new Object[10];

        if (arg0 == 0) {
            // goto LABEL_29;
        }
        if (arg0.length <= 0) {
            // goto LABEL_29;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_29:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_31:
            return;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(75226, stack))) == 0) {
            v31 = Object.lookup();
            return;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            return;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v31;
            v56[1] = "u";
            v56[2] = v54;
            v62 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 != 0) {
            v24.F();
            return;
        }
        // goto LABEL_31;
    }

    // native EA: 0x46ef3cceeb50  (()La/Ak;)
    // lift confidence: high
    public Ak j() {
            return self.u;
    }

    // native EA: 0x46ef3cceec50  (()La/fr;)
    // lift confidence: high
    public fr B() {
            return self.s;
    }

    // native EA: 0x46ef3cceed50  (()La/bE;)
    // lift confidence: high
    public bE L() {
            return self.a;
    }

    // native EA: 0x46ef3cceee50  (()La/bE;)
    // lift confidence: high
    public bE F() {
            return self.B;
    }

    // native EA: 0x46ef3cceef50  (()La/bZ;)
    // lift confidence: high
    public bZ z() {
            return self.V;
    }

    // native EA: 0x46ef3ccef050  (()La/bZ;)
    // lift confidence: high
    public bZ u() {
            return self.N;
    }

    // native EA: 0x46ef3ccef150  (()La/bZ;)
    // lift confidence: high
    public bZ D() {
            return self.t;
    }

    // native EA: 0x46ef3ccef250  (()La/bZ;)
    // lift confidence: high
    public bZ O() {
            return self.K;
    }

    // native EA: 0x46ef3ccef350  (()La/bZ;)
    // lift confidence: high
    public bZ Q() {
            return self.Z;
    }

    // native EA: 0x46ef3ccef450  (()La/bZ;)
    // lift confidence: high
    public bZ o() {
            return self.R;
    }

    // native EA: 0x46ef3ccef550  (()La/bZ;)
    // lift confidence: high
    public bZ v() {
            return self.S;
    }

    // native EA: 0x46ef3ccef650  (()Ljava/util/concurrent/CopyOnWriteArrayList;)
    // lift confidence: high
    public CopyOnWriteArrayList Q() {
            return self.O;
    }

    // native EA: 0x46ef3ccef750  (()Z)
    // lift confidence: high
    public boolean t() {
            return (self.U != 0);
    }

    // native EA: 0x46ef3ccef850  (()Z)
    // lift confidence: high
    public boolean r() {
            return (self.j != 0);
    }

    // native EA: 0x46ef3ccef950  ((JLjava/lang/Boolean;)V)
    // lift confidence: low
    private void lambda$saveFriendInvites$0(long arg0, Boolean arg1) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x1, CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x619, ExceptionClear x40, ExceptionOccurred x20, GetArrayLength x31, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x179, IsInstanceOf x20, NewGlobalRef x61, NewIntArray x1, NewObjectArray x245, NewStringUTF x122, SetIntArrayRegion x31, SetObjectArrayElement x618, Throw x22, ThrowNew x38
        return;
    }

    // native EA: 0x46ef3cd15cf0  ((JLjava/lang/String;La/bl;)La/bl;)
    // lift confidence: low
    private static bl lambda$saveProfileSettings$0(long arg0, String arg1, bl arg2) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x3, ExceptionCheck x518, ExceptionClear x1952, ExceptionOccurred x1953, GetArrayLength x26, GetPrimitiveArrayCritical x1, GetStaticLongField x1, GetStaticObjectField x148, IsInstanceOf x1972, NewGlobalRef x51, NewIntArray x1, NewObjectArray x204, NewStringUTF x102, ReleasePrimitiveArrayCritical x1, SetIntArrayRegion x25, SetObjectArrayElement x520, Throw x4, ThrowNew x29
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3cd631c0  ((La/bl;)La/bl;)
    // lift confidence: high
    private static bl lambda$updateStaticWaypoints$0(bl arg0) {
        if (arg0 != 0) {
            ol.v(arg0.Rb());
        }
            return arg0.Rb();
    }

    // native EA: 0x46ef3cd63330  ((ICLjava/lang/String;SLjava/lang/Boolean;Ljava/lang/Throwable;)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$sendWebsiteFriendRequest$0(int arg0, char arg1, String arg2, short arg3, Boolean arg4, Throwable arg5) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x2, CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x739, ExceptionClear x5, ExceptionOccurred x6, GetArrayLength x35, GetStaticLongField x1, GetStaticObjectField x210, IsInstanceOf x3, NewGlobalRef x73, NewIntArray x2, NewObjectArray x293, NewStringUTF x146, SetIntArrayRegion x35, SetObjectArrayElement x753, Throw x2, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3cd92f90  ((Ljava/lang/Throwable;)La/fr;)
    // lift confidence: high
    private static fr lambda$refreshProfile$1(Throwable arg0) {
        ol.W();
            return null;
    }

    // native EA: 0x46ef3cd93050  ((Ljava/lang/Void;)La/fr;)
    // lift confidence: high
    private fr lambda$refreshProfile$0(Void arg0) {
            return self.s;
    }

    public static void X(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] V() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3cd93150  ((Ljava/lang/MatchException;)Ljava/lang/MatchException;)
    // lift confidence: high
    private static MatchException a(MatchException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3cd93160  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3cd938f0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6109;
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
        if (MO.class == 0) {
            // goto LABEL_186;
        }
        if (MO.d == 0) {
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
        if (MO.d == 0) {
            // goto LABEL_183;
        }
        v129 = MO.d.get(v9);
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
        if (MO.class == 0) {
            // goto LABEL_23;
        }
        if (MO.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (MO.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, MO.class, MO.e);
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
        if (((int)(NativeSupport.raw(75470, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 75470, v84);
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
        if (((int)(NativeSupport.raw(75474, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 75474, v108);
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
                    v129 = NativeSupport.raw(a1, MO.class, MO.e);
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
                                    if (MO.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= MO.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(75483, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 75483, v112);
                                    }
                                    if (MO.c[0] == 0) {
                                        break;
                                    }
                                    v129 = MO.c[0].getBytes(v106);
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
                                    v129 = MO.a(v129);
                                    if (MO.d == 0) {
                                        break;
                                    }
                                    v129 = MO.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(75479, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x4F004D002F0061);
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
                v30 = sub_46EF4360ED20(a1, 75479, v58);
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

    // native EA: 0x46ef3cd955f0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3cd956c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = MO.a(v67);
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

    // native EA: 0x46ef3cd96200  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (MO.class == 0) {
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
        if (MO.class == 0) {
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
        if (((int)(NativeSupport.raw(75495, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 75495, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(75496, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 75496, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(75498, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 75498, v82);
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
            super.<init>(v89, MO.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3cd973b0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xF9C;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (MO.g == 0) {
            // goto LABEL_206;
        }
        v158 = MO.g.get(v9);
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
        if (MO.f == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= MO.f.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(MO.f, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(MO.f, v40, 2);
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
        if (MO.h == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = MO.h.get(v158);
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
            if (((int)(NativeSupport.raw(75512, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 75512, v119);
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
            if (((int)(NativeSupport.raw(75517, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 75517, v125);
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
                        if (((int)(NativeSupport.raw(75523, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4F004D002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 75523, v155);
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
            if (MO.class == 0) {
                // goto LABEL_185;
            }
            if (MO.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (MO.h == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, MO.class, MO.h);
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
        if (MO.g == 0) {
            // goto LABEL_206;
        }
        v158 = MO.g.putIfAbsent(v9);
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

    // native EA: 0x46ef3cd99690  ((IJIIJ)I)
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

    // native EA: 0x46ef3cd99760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = MO.b(v73);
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

    // native EA: 0x46ef3cd9a360  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (MO.class == 0) {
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
        if (((int)(NativeSupport.raw(75540, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 75540, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(75542, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 75542, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(75544, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 75544, v86);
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

    // native EA: 0x46ef3cd9b5d0  ((JJ)I)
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
        if (MO.class == 0) {
            // goto LABEL_138;
        }
        if (MO.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (MO.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= MO.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (MO.k[0] != 0) {
            // goto LABEL_7;
        }
        if (MO.class == 0) {
            // goto LABEL_138;
        }
        if (MO.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (MO.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= MO.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((MO.i[0] != 0) && ((MO.i[0] instanceof String) != 0)) {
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
                    v62 = ((-2) + ((v5 >> 35) & 0x7F)) + ((((-2) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = MO.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (MO.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = MO.i[0].toCharArray();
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
                        if (MO.class == 0) {
                            break;
                        }
                        if (MO.k == 0) {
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
                        if (MO.k == 0) {
                            // goto LABEL_135;
                        }
                        MO.k[(int)v6] = v50;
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

    // native EA: 0x46ef3cd9c490  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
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
            long v76;
            long v78;
            long v80;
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
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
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
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            Object[] v330 = new Object[61];
            Object[] v345 = new Object[4];
            Object[] v348 = new Object[4];
            Object[] v351 = new Object[3];
            Object[] v353 = new Object[3];
            Object[] v355 = new Object[4];
            Object[] v357 = new Object[4];
            Object[] v359 = new Object[5];
            Object[] v362 = new Object[6];
            Object[] v365 = new Object[4];
            Object[] v367 = new Object[5];
            Object[] v369 = new Object[8];
            Object[] v392 = new Object[8];
            Object[] v395 = new Object[8];
            Object[] v418 = new Object[8];
            Object[] v431 = new Object[8];
            Object[] v444 = new Object[4];
            Object[] v445 = new Object[4];
            Object[] v446 = new Object[6];
            Object[] v448 = new Object[8];
            Object[] v450 = new Object[6];
            Object[] v451 = new Object[6];
            Object[] v452 = new Object[6];
            Object[] v453 = new Object[6];
            Object[] v454 = new Object[6];
            Object[] v455 = new Object[6];
            Object[] v456 = new Object[6];
            Object[] v457 = new Object[6];
            Object[] v458 = new Object[6];
            Object[] v459 = new Object[6];
            Object[] v460 = new Object[6];
            Object[] v461 = new Object[6];
            Object[] v462 = new Object[6];
            Object[] v463 = new Object[6];
            Object[] v464 = new Object[6];
            Object[] v465 = new Object[6];
            Object[] v466 = new Object[6];
            Object[] v467 = new Object[13];

        if (((int)(NativeSupport.raw(75550, v327))) != 0) {
            if (MO.i != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x440043005D0019);
            v327 = v38.intern();
            v40 = NewGlobalRef(v327);
            v327 = sub_46EF4360ED20(env, 75550, v40);
            if (MO.i != 0) {
                // label LABEL_7:
                MO.i[0] = v327;
                if (((int)(NativeSupport.raw(75551, v326))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v326 = v42.intern();
                    v44 = NewGlobalRef(v326);
                    v326 = sub_46EF4360ED20(env, 75551, v44);
                }
                MO.i[1] = v326;
                if (((int)(NativeSupport.raw(75554, v325))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x80033005E0004);
                    v325 = v45.intern();
                    v47 = NewGlobalRef(v325);
                    v325 = sub_46EF4360ED20(env, 75554, v47);
                }
                MO.i[2] = v325;
                MO.i[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(75556, v324))) != 0) {
                    if (MO.k != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v324 = v48.intern();
                    v50 = NewGlobalRef(v324);
                    v324 = sub_46EF4360ED20(env, 75556, v50);
                    if (MO.k != 0) {
                        // label LABEL_23:
                        MO.k[3] = v324;
                        MO.i[4] = Void.TYPE;
                        if (((int)(NativeSupport.raw(75559, v323))) != 0) {
                            if (MO.k != 0) {
                                // label LABEL_33:
                                MO.k[4] = v323;
                                if (((int)(NativeSupport.raw(75560, v322))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v54 = NativeSupport.newString(stack);
                                    v322 = v54.intern();
                                    v56 = NewGlobalRef(v322);
                                    v322 = sub_46EF4360ED20(env, 75560, v56);
                                }
                                MO.i[5] = v322;
                                if (((int)(NativeSupport.raw(75563, v321))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v321 = v57.intern();
                                    v59 = NewGlobalRef(v321);
                                    v321 = sub_46EF4360ED20(env, 75563, v59);
                                }
                                MO.i[6] = v321;
                                if (((int)(NativeSupport.raw(75565, v320))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x13001B00020070);
                                    v320 = v60.intern();
                                    v62 = NewGlobalRef(v320);
                                    v320 = sub_46EF4360ED20(env, 75565, v62);
                                }
                                MO.i[7] = v320;
                                if (((int)(NativeSupport.raw(75566, v319))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v319 = v63.intern();
                                    v65 = NewGlobalRef(v319);
                                    v319 = sub_46EF4360ED20(env, 75566, v65);
                                }
                                MO.i[8] = v319;
                                if (((int)(NativeSupport.raw(75567, v318))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x79000000310041);
                                    v318 = v66.intern();
                                    v68 = NewGlobalRef(v318);
                                    v318 = sub_46EF4360ED20(env, 75567, v68);
                                }
                                MO.i[9] = v318;
                                MO.i[10] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(75569, v317))) != 0) {
                                    if (MO.k != 0) {
                                        // goto LABEL_58;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v69 = NativeSupport.newString(stack);
                                    v317 = v69.intern();
                                    v71 = NewGlobalRef(v317);
                                    v317 = sub_46EF4360ED20(env, 75569, v71);
                                    if (MO.k != 0) {
                                        // label LABEL_58:
                                        MO.k[10] = v317;
                                        if (((int)(NativeSupport.raw(75571, v316))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x3C005000060051);
                                            v316 = v72.intern();
                                            v74 = NewGlobalRef(v316);
                                            v316 = sub_46EF4360ED20(env, 75571, v74);
                                        }
                                        MO.i[11] = v316;
                                        if (((int)(NativeSupport.raw(75573, v315))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v315 = v76.intern();
                                            v78 = NewGlobalRef(v315);
                                            v315 = sub_46EF4360ED20(env, 75573, v78);
                                        }
                                        MO.i[12] = v315;
                                        if (((int)(NativeSupport.raw(75575, v314))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x540058000F0064);
                                            v314 = v80.intern();
                                            v82 = NewGlobalRef(v314);
                                            v314 = sub_46EF4360ED20(env, 75575, v82);
                                        }
                                        MO.i[13] = v314;
                                        if (((int)(NativeSupport.raw(75576, v313))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0xF00770024000A);
                                            v313 = v84.intern();
                                            v86 = NewGlobalRef(v313);
                                            v313 = sub_46EF4360ED20(env, 75576, v86);
                                        }
                                        MO.i[14] = v313;
                                        if (((int)(NativeSupport.raw(75577, v312))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v88 = NativeSupport.newString(stack);
                                            v312 = v88.intern();
                                            v90 = NewGlobalRef(v312);
                                            v312 = sub_46EF4360ED20(env, 75577, v90);
                                        }
                                        MO.i[15] = v312;
                                        if (((int)(NativeSupport.raw(75579, v311))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x65007400620068);
                                            v311 = v92.intern();
                                            v94 = NewGlobalRef(v311);
                                            v311 = sub_46EF4360ED20(env, 75579, v94);
                                        }
                                        MO.i[16] = v311;
                                        if (((int)(NativeSupport.raw(75581, v310))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x42004B00310046);
                                            v310 = v96.intern();
                                            v98 = NewGlobalRef(v310);
                                            v310 = sub_46EF4360ED20(env, 75581, v98);
                                        }
                                        MO.i[17] = v310;
                                        if (((int)(NativeSupport.raw(75582, v309))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x7E002300560060);
                                            v309 = v100.intern();
                                            v102 = NewGlobalRef(v309);
                                            v309 = sub_46EF4360ED20(env, 75582, v102);
                                        }
                                        MO.i[18] = v309;
                                        if (((int)(NativeSupport.raw(75584, v308))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(stack);
                                            v308 = v104.intern();
                                            v106 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 75584, v106);
                                        }
                                        MO.i[19] = v308;
                                        if (((int)(NativeSupport.raw(75586, v307))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v108 = NativeSupport.newString(&4259888);
                                            v307 = v108.intern();
                                            v110 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 75586, v110);
                                        }
                                        MO.i[20] = v307;
                                        if (((int)(NativeSupport.raw(75587, v306))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&7143513);
                                            v306 = v112.intern();
                                            v114 = NewGlobalRef(v306);
                                            v306 = sub_46EF4360ED20(env, 75587, v114);
                                        }
                                        MO.i[21] = v306;
                                        if (((int)(NativeSupport.raw(75589, v305))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v116 = NativeSupport.newString(stack);
                                            v305 = v116.intern();
                                            v118 = NewGlobalRef(v305);
                                            v305 = sub_46EF4360ED20(env, 75589, v118);
                                        }
                                        MO.i[22] = v305;
                                        if (((int)(NativeSupport.raw(75591, v304))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v120 = NativeSupport.newString(&0x4D002E00530015);
                                            v304 = v120.intern();
                                            v122 = NewGlobalRef(v304);
                                            v304 = sub_46EF4360ED20(env, 75591, v122);
                                        }
                                        MO.i[23] = v304;
                                        if (((int)(NativeSupport.raw(75594, v303))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v124 = NativeSupport.newString(&0x26004D005D0021);
                                            v303 = v124.intern();
                                            v126 = NewGlobalRef(v303);
                                            v303 = sub_46EF4360ED20(env, 75594, v126);
                                        }
                                        MO.i[24] = v303;
                                        if (((int)(NativeSupport.raw(75595, v302))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v128 = NativeSupport.newString(&0x290071000D001F);
                                            v302 = v128.intern();
                                            v130 = NewGlobalRef(v302);
                                            v302 = sub_46EF4360ED20(env, 75595, v130);
                                        }
                                        MO.i[25] = v302;
                                        if (((int)(NativeSupport.raw(75596, v301))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v132 = NativeSupport.newString(&0x9003B00550024);
                                            v301 = v132.intern();
                                            v134 = NewGlobalRef(v301);
                                            v301 = sub_46EF4360ED20(env, 75596, v134);
                                        }
                                        MO.i[26] = v301;
                                        if (((int)(NativeSupport.raw(75598, v300))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v136 = NativeSupport.newString(stack);
                                            v300 = v136.intern();
                                            v138 = NewGlobalRef(v300);
                                            v300 = sub_46EF4360ED20(env, 75598, v138);
                                        }
                                        MO.i[27] = v300;
                                        if (((int)(NativeSupport.raw(75601, v299))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v140 = NativeSupport.newString(stack);
                                            v299 = v140.intern();
                                            v142 = NewGlobalRef(v299);
                                            v299 = sub_46EF4360ED20(env, 75601, v142);
                                        }
                                        MO.i[28] = v299;
                                        if (((int)(NativeSupport.raw(75603, v298))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v144 = NativeSupport.newString(stack);
                                            v298 = v144.intern();
                                            v146 = NewGlobalRef(v298);
                                            v298 = sub_46EF4360ED20(env, 75603, v146);
                                        }
                                        MO.i[29] = v298;
                                        if (((int)(NativeSupport.raw(75606, v297))) != 0) {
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
                                            v148 = NativeSupport.newString(&0x5E000500340036);
                                            v297 = v148.intern();
                                            v150 = NewGlobalRef(v297);
                                            v297 = sub_46EF4360ED20(env, 75606, v150);
                                        }
                                        MO.i[30] = v297;
                                        if (((int)(NativeSupport.raw(75609, v296))) != 0) {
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
                                            v152 = NativeSupport.newString(stack);
                                            v296 = v152.intern();
                                            v154 = NewGlobalRef(v296);
                                            v296 = sub_46EF4360ED20(env, 75609, v154);
                                        }
                                        MO.i[31] = v296;
                                        if (((int)(NativeSupport.raw(75612, v295))) != 0) {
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
                                            v156 = NativeSupport.newString(stack);
                                            v295 = v156.intern();
                                            v158 = NewGlobalRef(v295);
                                            v295 = sub_46EF4360ED20(env, 75612, v158);
                                        }
                                        MO.i[32] = v295;
                                        if (((int)(NativeSupport.raw(75615, v294))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v160 = NativeSupport.newString(stack);
                                            v294 = v160.intern();
                                            v162 = NewGlobalRef(v294);
                                            v294 = sub_46EF4360ED20(env, 75615, v162);
                                        }
                                        MO.i[33] = v294;
                                        if (((int)(NativeSupport.raw(75618, v293))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v164 = NativeSupport.newString(stack);
                                            v293 = v164.intern();
                                            v166 = NewGlobalRef(v293);
                                            v293 = sub_46EF4360ED20(env, 75618, v166);
                                        }
                                        MO.i[34] = v293;
                                        if (((int)(NativeSupport.raw(75620, v292))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v168 = NativeSupport.newString(stack);
                                            v292 = v168.intern();
                                            v170 = NewGlobalRef(v292);
                                            v292 = sub_46EF4360ED20(env, 75620, v170);
                                        }
                                        MO.i[35] = v292;
                                        if (((int)(NativeSupport.raw(75622, v291))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v172 = NativeSupport.newString(stack);
                                            v291 = v172.intern();
                                            v174 = NewGlobalRef(v291);
                                            v291 = sub_46EF4360ED20(env, 75622, v174);
                                        }
                                        MO.i[36] = v291;
                                        if (((int)(NativeSupport.raw(75625, v290))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v176 = NativeSupport.newString(stack);
                                            v290 = v176.intern();
                                            v178 = NewGlobalRef(v290);
                                            v290 = sub_46EF4360ED20(env, 75625, v178);
                                        }
                                        MO.i[37] = v290;
                                        if (((int)(NativeSupport.raw(75627, v289))) != 0) {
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
                                            v180 = NativeSupport.newString(&0x2800120000004B);
                                            v289 = v180.intern();
                                            v182 = NewGlobalRef(v289);
                                            v289 = sub_46EF4360ED20(env, 75627, v182);
                                        }
                                        MO.i[38] = v289;
                                        if (((int)(NativeSupport.raw(75631, v288))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v184 = NativeSupport.newString(stack);
                                            v288 = v184.intern();
                                            v186 = NewGlobalRef(v288);
                                            v288 = sub_46EF4360ED20(env, 75631, v186);
                                        }
                                        MO.i[39] = v288;
                                        if (((int)(NativeSupport.raw(75634, v287))) != 0) {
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
                                            v188 = NativeSupport.newString(stack);
                                            v287 = v188.intern();
                                            v190 = NewGlobalRef(v287);
                                            v287 = sub_46EF4360ED20(env, 75634, v190);
                                        }
                                        MO.i[40] = v287;
                                        if (((int)(NativeSupport.raw(75638, v286))) != 0) {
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
                                            v192 = NativeSupport.newString(&0x1A0036000B004A);
                                            v286 = v192.intern();
                                            v194 = NewGlobalRef(v286);
                                            v286 = sub_46EF4360ED20(env, 75638, v194);
                                        }
                                        MO.i[41] = v286;
                                        if (((int)(NativeSupport.raw(75640, v285))) != 0) {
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
                                            v196 = NativeSupport.newString(&0x4E0013006D006D);
                                            v285 = v196.intern();
                                            v198 = NewGlobalRef(v285);
                                            v285 = sub_46EF4360ED20(env, 75640, v198);
                                        }
                                        MO.i[42] = v285;
                                        if (((int)(NativeSupport.raw(75644, v284))) != 0) {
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
                                            v200 = NativeSupport.newString(stack);
                                            v284 = v200.intern();
                                            v202 = NewGlobalRef(v284);
                                            v284 = sub_46EF4360ED20(env, 75644, v202);
                                        }
                                        MO.i[43] = v284;
                                        if (((int)(NativeSupport.raw(75646, v283))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v204 = NativeSupport.newString(stack);
                                            v283 = v204.intern();
                                            v206 = NewGlobalRef(v283);
                                            v283 = sub_46EF4360ED20(env, 75646, v206);
                                        }
                                        MO.i[44] = v283;
                                        if (((int)(NativeSupport.raw(75649, v282))) != 0) {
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
                                            v208 = NativeSupport.newString(stack);
                                            v282 = v208.intern();
                                            v210 = NewGlobalRef(v282);
                                            v282 = sub_46EF4360ED20(env, 75649, v210);
                                        }
                                        MO.i[45] = v282;
                                        if (((int)(NativeSupport.raw(75651, v281))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v212 = NativeSupport.newString(stack);
                                            v281 = v212.intern();
                                            v214 = NewGlobalRef(v281);
                                            v281 = sub_46EF4360ED20(env, 75651, v214);
                                        }
                                        MO.i[46] = v281;
                                        if (((int)(NativeSupport.raw(75654, v280))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v216 = NativeSupport.newString(stack);
                                            v280 = v216.intern();
                                            v218 = NewGlobalRef(v280);
                                            v280 = sub_46EF4360ED20(env, 75654, v218);
                                        }
                                        MO.i[47] = v280;
                                        if (((int)(NativeSupport.raw(75656, v279))) != 0) {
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
                                            v220 = NativeSupport.newString(&0x7D0013003E006F);
                                            v279 = v220.intern();
                                            v222 = NewGlobalRef(v279);
                                            v279 = sub_46EF4360ED20(env, 75656, v222);
                                        }
                                        MO.i[48] = v279;
                                        if (((int)(NativeSupport.raw(75659, v278))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v224 = NativeSupport.newString(stack);
                                            v278 = v224.intern();
                                            v226 = NewGlobalRef(v278);
                                            v278 = sub_46EF4360ED20(env, 75659, v226);
                                        }
                                        MO.i[49] = v278;
                                        if (((int)(NativeSupport.raw(75661, v277))) != 0) {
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
                                            v228 = NativeSupport.newString(&0x4D006100210004);
                                            v277 = v228.intern();
                                            v230 = NewGlobalRef(v277);
                                            v277 = sub_46EF4360ED20(env, 75661, v230);
                                        }
                                        MO.i[50] = v277;
                                        if (((int)(NativeSupport.raw(75664, v276))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v232 = NativeSupport.newString(stack);
                                            v276 = v232.intern();
                                            v234 = NewGlobalRef(v276);
                                            v276 = sub_46EF4360ED20(env, 75664, v234);
                                        }
                                        MO.i[51] = v276;
                                        if (((int)(NativeSupport.raw(75667, v275))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v236 = NativeSupport.newString(stack);
                                            v275 = v236.intern();
                                            v238 = NewGlobalRef(v275);
                                            v275 = sub_46EF4360ED20(env, 75667, v238);
                                        }
                                        MO.i[52] = v275;
                                        if (((int)(NativeSupport.raw(75672, v274))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v240 = NativeSupport.newString(stack);
                                            v274 = v240.intern();
                                            v242 = NewGlobalRef(v274);
                                            v274 = sub_46EF4360ED20(env, 75672, v242);
                                        }
                                        MO.i[53] = v274;
                                        if (((int)(NativeSupport.raw(75674, v273))) != 0) {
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
                                            v244 = NativeSupport.newString(stack);
                                            v273 = v244.intern();
                                            v246 = NewGlobalRef(v273);
                                            v273 = sub_46EF4360ED20(env, 75674, v246);
                                        }
                                        MO.i[54] = v273;
                                        if (((int)(NativeSupport.raw(75676, v272))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v248 = NativeSupport.newString(stack);
                                            v272 = v248.intern();
                                            v250 = NewGlobalRef(v272);
                                            v272 = sub_46EF4360ED20(env, 75676, v250);
                                        }
                                        MO.i[55] = v272;
                                        if (((int)(NativeSupport.raw(75678, v271))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v252 = NativeSupport.newString(stack);
                                            v271 = v252.intern();
                                            v254 = NewGlobalRef(v271);
                                            v271 = sub_46EF4360ED20(env, 75678, v254);
                                        }
                                        MO.i[56] = v271;
                                        if (((int)(NativeSupport.raw(75680, v270))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v256 = NativeSupport.newString(stack);
                                            v270 = v256.intern();
                                            v258 = NewGlobalRef(v270);
                                            v270 = sub_46EF4360ED20(env, 75680, v258);
                                        }
                                        MO.i[57] = v270;
                                        if (((int)(NativeSupport.raw(75683, v269))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v260 = NativeSupport.newString(stack);
                                            v269 = v260.intern();
                                            v262 = NewGlobalRef(v269);
                                            v269 = sub_46EF4360ED20(env, 75683, v262);
                                        }
                                        MO.i[58] = v269;
                                        if (((int)(NativeSupport.raw(75687, v268))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v264 = NativeSupport.newString(stack);
                                            v268 = v264.intern();
                                            v266 = NewGlobalRef(v268);
                                            v268 = sub_46EF4360ED20(env, 75687, v266);
                                        }
                                        MO.i[59] = v268;
                                        return;
                                    }
                                }
                                // label LABEL_112:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v323 = v51.intern();
                            v53 = NewGlobalRef(v323);
                            v323 = sub_46EF4360ED20(env, 75559, v53);
                            if (MO.k != 0) {
                                // goto LABEL_33;
                            }
                        }
                        // goto LABEL_112;
                    }
                }
                // goto LABEL_112;
            }
        }
        // goto LABEL_112;
    }

    // native EA: 0x46ef3cda2780  ((JJ)Ljava/lang/Class;)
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

        v53 = MO.a(arg0);
        v54 = v53;
        if (MO.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= MO.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((MO.i[0] == 0) || (v15 = MO.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((MO.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (MO.class == 0) {
            // goto LABEL_41;
        }
        if (MO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (MO.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, MO.class, MO.k);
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
        if (MO.class == 0) {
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
        if (MO.class == 0) {
            // goto LABEL_41;
        }
        if (MO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, MO.class, MO.i);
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

    // native EA: 0x46ef3cda2f60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3cda33e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (MO.class == 0) {
            // goto LABEL_4;
        }
        if (MO.a == 0) {
            // goto LABEL_4;
        }
        v30 = MO.a(arg0);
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
                if (MO.class == 0) {
                    // goto LABEL_4;
                }
                if (MO.b == 0) {
                    // goto LABEL_4;
                }
                v30 = MO.b(v30);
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

    // native EA: 0x46ef3cda37c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (MO.class == 0) {
            // goto LABEL_4;
        }
        if (MO.a == 0) {
            // goto LABEL_4;
        }
        v150 = MO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MO.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (MO.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= MO.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (MO.i[0] != 0) {
            v16 = MO.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (MO.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (MO.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < MO.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (MO.k[0] != 0) {
                        v150 = MO.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (MO.k[0] != 0) {
                            v150 = MO.k[0].substring(v151);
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
                            if (MO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (MO.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = MO.b(v150);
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
                            if (MO.k[0] != 0) {
                                v150 = MO.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (MO.k[0] != 0) {
                                    v150 = MO.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (MO.k[0] != 0) {
                                        v150 = MO.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = MO.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (MO.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = MO.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (MO.i == 0) {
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
                                                if (MO.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                MO.i[(int)v151] = v124;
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
                                                        if (MO.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MO.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = MO.b(v150);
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
                                            if (MO.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = MO.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(75592, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 75592, v94);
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
                                                if (((int)(NativeSupport.raw(75599, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 75599, v148);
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
                                            if (MO.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = MO.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = MO.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (MO.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (MO.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = MO.b(&0x6FE4DD13710DD);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = MO.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (MO.class == 0) {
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
        v108 = MO.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (MO.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = MO.i[0].getKey();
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

    // native EA: 0x46ef3cda57a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3cda5f20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (MO.class == 0) {
            // goto LABEL_4;
        }
        if (MO.a == 0) {
            // goto LABEL_4;
        }
        v37 = MO.a(arg0);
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
                if (MO.class == 0) {
                    // goto LABEL_4;
                }
                if (MO.b == 0) {
                    // goto LABEL_4;
                }
                v37 = MO.b(v37);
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

    // native EA: 0x46ef3cda6380  ((JJ)Ljava/lang/reflect/Method;)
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

        if (MO.class == 0) {
            // goto LABEL_4;
        }
        if (MO.a == 0) {
            // goto LABEL_4;
        }
        v315 = MO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MO.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (MO.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= MO.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((MO.i[0] == 0) || (v16 = MO.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = MO.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (MO.i[0] != 0) {
                v315 = MO.i[0].getKey();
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
        if (MO.class == 0) {
            // goto LABEL_4;
        }
        if (MO.b == 0) {
            // goto LABEL_4;
        }
        v315 = MO.b(v315);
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
                if (MO.class == 0) {
                    // goto LABEL_4;
                }
                if (MO.b == 0) {
                    // goto LABEL_4;
                }
                v315 = MO.b(v315);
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
        if (MO.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (MO.a == 0) {
                // goto LABEL_4;
            }
            v315 = MO.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (((int)(NativeSupport.raw(75628, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 75628, v105);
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
                v315 = MO.b(&0x6FE4DD13710DD);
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
                            if (MO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (MO.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = MO.b(v315);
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
                        if (MO.i == 0) {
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
                        if (MO.i == 0) {
                            // goto LABEL_289;
                        }
                        MO.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(75633, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 75633, v172);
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
                        if (((int)(NativeSupport.raw(75636, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 75636, v197);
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
                        if (MO.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = MO.i[0].getName();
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
                        if (MO.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = MO.i[0].getName();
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
                                if (((int)(NativeSupport.raw(75641, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 75641, v223);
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
                        if (MO.class == 0) {
                            // goto LABEL_4;
                        }
                        if (MO.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = MO.b(&0x6FE4DD13710DD);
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
            if (MO.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3cda98a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 215) {
            if ((((int)v138) != 75) && (((int)v138) != 111)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 227) || (((int)v138) == 216)) {
            // label LABEL_11:
            if (MO.class == 0) {
                // goto LABEL_22;
            }
            if (MO.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (MO.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, MO.class, MO.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (MO.i == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, MO.class, MO.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (MO.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, MO.class, MO.a, arg4);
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
                        case 111:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 227:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 216:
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
        if (MO.class == 0) {
            // goto LABEL_22;
        }
        if (MO.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, MO.class, MO.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (MO.i == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, MO.class, MO.i);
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
        if (MO.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, MO.class, MO.a, arg4);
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
                                if (v138 == 117) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 85) {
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
        if (((int)(NativeSupport.raw(75666, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 75666, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(75669, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 75669, v110);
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
        if (((int)(NativeSupport.raw(75670, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 75670, v113);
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

    // native EA: 0x46ef3cdab6c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = MO.a(arg0);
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

    // native EA: 0x46ef3cdabd40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (MO.class == 0) {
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
        if (MO.class == 0) {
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
        if (((int)(NativeSupport.raw(75684, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 75684, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(75686, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 75686, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(75688, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 75688, v79);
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
            super.<init>(v86, MO.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3cdacef0  (()V)
    // lift confidence: low
    private static void _37e78d3af43aebe55a4c3cabd8dedf42() {
            long v14;
            long v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v47;
            long v51;
            long v53;
            int v56;
            long v60;
            long v62;
            long v65;
            long v70;
            long v78;
            long v81;
            long v90;
            long v92;
            long v98;
            long v99;
            long v101;
            long v102;
            long v104;
            int v106;
            int v109;
            long v116;
            long v123;
            long v125;
            long v126;
            long v128;
            int v132;
            int v135;
            int v136;
            int v139;
            long v140;
            long v149;
            long v150;
            long v152;
            long v161;
            int v163;
            int v166;
            long v167;
            int v168;
            int v177;
            long v178;
            long v180;
            int v183;
            long v184;
            int v189;
            long v196;
            long v203;
            long v208;
            long v209;
            long v211;
            long v216;
            long v217;
            long v219;
            long v223;
            long v227;
            int v228;
            int v229;
            long v236;
            int v237;
            long v246;
            long v251;
            long v253;
            long v254;
            long v256;
            long v268;
            long v269;
            long v271;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            int v307;
            int v309;
            long v311;
            int v312;
            long v314;
            int v315;
            long v317;
            int v318;
            long v320;
            int v321;
            int v323;
            int v327;
            long v328;
            int v329;
            long v330;
            int v331;
            long v332;
            int v333;
            long v334;
            int v335;
            long v336;
            int v337;
            long v338;
            int v339;
            long v340;
            int v341;
            long v342;
            int v343;
            long v353;
            long v360;
            long v362;
            long v364;
            long v365;
            long v367;
            long v370;
            long v372;
            long v374;
            long v376;
            long v378;
            long v380;
            long v382;
            long v384;
            int v391;
            int v393;
            long v402;
            long v411;
            long v412;
            long v413;
            long v414;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v423;
            long v424;
            long v437;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v444;
            long v445;
            long v446;
            long v447;
            long v448;
            long v449;
            long v450;
            int v517;
            int v520;
            Object[] v521 = new Object[2];
            Object[] v523 = new Object[2];
            Object[] v525 = new Object[2];
            Object[] v527 = new Object[4];
            Object[] v529 = new Object[4];
            Object[] v530 = new Object[6];
            Object[] v531 = new Object[18];
            Object[] v533 = new Object[122];
            Object[] v535 = new Object[169];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v411 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v411 == 0) {
            // goto LABEL_413;
        }
        v411 = v411.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.nw == 0) {
            // goto LABEL_4;
        }
        v411 = odd.nw(v411);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MO.class == 0) {
            // goto LABEL_4;
        }
        if (MO.b == 0) {
            // goto LABEL_4;
        }
        MO.b = v411;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = MO.b ^ 0x2381BF26BA76;
        v411 = (int)(((MO.b ^ 0x2381BF26BA76) >> 32) >>> 32);
        v411 = 60;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v411 = new Object[(int)v411];
        if (v411 == 0) {
            // goto LABEL_4;
        }
        if (MO.i == 0) {
            // goto LABEL_4;
        }
        MO.i = v411;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v411 = 60;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v411 = new String[(int)v411];
        if (v411 == 0) {
            // goto LABEL_4;
        }
        if (MO.k == 0) {
            // goto LABEL_4;
        }
        MO.k = v411;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MO.a == 0) {
            // goto LABEL_4;
        }
        MO.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v411 = 5;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v411 = new String[(int)v411];
        if (v411 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v413.m256i_i64[0] = v26;
        v413.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v413.m256i_i64[0] == 0) {
            // goto LABEL_413;
        }
        super.<init>(v413.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MO.class == 0) {
            // goto LABEL_4;
        }
        if (MO.e == 0) {
            // goto LABEL_4;
        }
        MO.e = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v413.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(75709, v439))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v60 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v62 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v62[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v62[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v70 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v60.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Void.class == 0) {
                // goto LABEL_4;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v78 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v81 = env;
            NativeSupport.raw(a1, v78, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v78[1] = Long.TYPE;
            v78[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v90 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v92 = new Object[3];
            v92[0] = v60;
            v92[1] = "u";
            v92[2] = v90;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v439 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v439 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v439);
            v439 = sub_46EF4360ED20(a1, 75709, v98);
        }
        v32 = new Object[3];
        v32[0] = v411;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(75713, v450))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v99 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v450 = v99.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v450);
            v42 = sub_46EF4360ED20(a1, 75713, v101);
        }
        v411 = Cipher.getInstance(v42);
        v412 = (int)(((int)(v411 >>> 32)) >>> 32);
        v412 = 2;
        if (((int)(NativeSupport.raw(75755, v449))) != 0) {
        } else {
            __rdtsc();
            v102 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v449 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v449);
            v47 = sub_46EF4360ED20(a1, 75755, v104);
        }
        v413.m256i_i64[0] = v47;
        v413.m256i_i64[0] = SecretKeyFactory.getInstance(v413);
        v413.m256i_i32[2] = 8;
        v51 = new byte[8];
        v413.m256i_i64[1] = v51;
        if (v51 != 0) {
            v413.m256i_i64[2] = v51;
            v413.m256i_i32[6] = 0;
            v53 = HIBYTE(MO.b);
            v414 = (int)(((int)(v53 >>> 32)) >>> 32);
            v423 = (byte)v53;
            v414 = (byte)v53;
            if ((v413.m256i_i32[6] >= v51.length) || (v413.m256i_i32[6] < 0)) {
                // goto LABEL_401;
            }
            NativeSupport.setByteArrayRegion(v51, v413.m256i_u32[6], 1, v414);
            do {
                v413.m256i_i64[2] = v413.m256i_i64[1];
                v413.m256i_i32[6] = 1;
                v414 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v413.m256i_i64[1] == 0) {
                    // goto LABEL_413;
                }
                v109 = v413.m256i_i64[1].length;
                if ((v413.m256i_i32[6] >= v109) || (v413.m256i_i32[6] < 0)) {
                    // goto LABEL_401;
                }
                NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v414);
                if (0 >= 0xFF) {
                    v520 = *v413.m256i_i8;
                    *v413.m256i_i8 = v520;
                } else {
                    v106 = 0 + 1;
                }
                v413.m256i_i32[4] = ++v56;
                v413.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v413.m256i_i64[2] = new DESKeySpec();
            if (v413.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v413.m256i_u64[2]) = *(v413.m256i_u64[1]);
            v413.m256i_i64[1] = v413.m256i_i64[3];
            v413.m256i_i64[2] = v413.m256i_i64[3];
            v413.m256i_i64[3] = v413.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v413.m256i_i64[2] == 0) {
                // goto LABEL_413;
            }
            super.<init>(v413.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v413.m256i_i64[0] == 0) {
                // goto LABEL_413;
            }
            v413.m256i_i64[0] = v413.m256i_i64[0].generateSecret(v413.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v116 = new IvParameterSpec();
            v413.m256i_i64[1] = v116;
            if (v116 == 0) {
                // goto LABEL_4;
            }
            v413.m256i_i64[2] = v116;
            v413.m256i_i32[6] = 8;
            v413.m256i_i64[3] = new byte[8];
            if (v413.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v413.m256i_i64[2] == 0) {
                // goto LABEL_413;
            }
            super.<init>(v413.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v411 == 0) {
                // goto LABEL_413;
            }
            v411.init(v412);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v411 = 13;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v123 = new String[(int)v411];
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v411 = 0;
            if (((int)(NativeSupport.raw(75772, v448))) != 0) {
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
                v126 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v448 = v126.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v128 = NewGlobalRef(v448);
                v125 = sub_46EF4360ED20(a1, 75772, v128);
            }
            v411 = sub_46EF4360F510(a1, v125);
            // label LABEL_134:
            v417 = v106;
            v139 = (-1) + 1;
            v412 = (-1) + 1;
            v140 = (int)(((int)(v412 >>> 32)) >>> 32);
            v413.m256i_i32[2] = 64;
            v140 = (64 + (-1)) + 1;
            v413.m256i_i64[0] = v140;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v125 == 0) {
                // goto LABEL_413;
            }
            v411 = v125.substring(v412);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v419 = v417;
                v438 = 0;
                v421 = v411;
                v412 = -1;
                if (((int)(NativeSupport.raw(75802, v446))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v150 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v446 = v150.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v152 = NewGlobalRef(v446);
                    v149 = sub_46EF4360ED20(a1, 75802, v152);
                }
                v413.m256i_i64[0] = v149;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v411 == 0) {
                    // goto LABEL_413;
                }
                v412 = v411.getBytes(v413);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v413.m256i_i64[0] = v412;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v411 == 0) {
                    // goto LABEL_413;
                }
                v412 = v411.doFinal(v413);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (MO.class == 0) {
                    // goto LABEL_4;
                }
                if (MO.a == 0) {
                    // goto LABEL_4;
                }
                v412 = MO.a(v412);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v412 == 0) {
                    // goto LABEL_413;
                }
                v412 = v412.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v419) >= 0xFF) {
                    v161 = v412;
                } else {
                    v163 = v419 + 1;
                }
                v424 = v163;
                v413.m256i_i32[0] = v438;
                v413.m256i_i64[0] = v412;
                if (((int)v161) == 0) {
                    break;
                }
                if (v123 == 0) {
                    // goto LABEL_413;
                }
                v123[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v411 = v139 + 64;
                v166 = v139 + 64;
                v412 = __PAIR64__((int)(v411 >>> 32), v421);
                if ((v139 + 64) < ((int)v421)) {
                    v412 = v166;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v125 == 0) {
                        // goto LABEL_413;
                    }
                    v411 = v125.charAt(v412);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v189 = v438 + 1;
                    v132 = v424 + 1;
                    v135 = v438 + 1;
                    if (((int)v424) == 255) {
                    }
                    // goto LABEL_134;
                }
                if (((int)(NativeSupport.raw(75798, v447))) != 0) {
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
                    v178 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v447 = v178.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v180 = NewGlobalRef(v447);
                    v167 = sub_46EF4360ED20(a1, 75798, v180);
                }
                v411 = sub_46EF4360F510(a1, v167);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_185:
                v417 = v424;
                v183 = (-1) + 1;
                v412 = v183;
                v184 = (int)(((int)(v412 >>> 32)) >>> 32);
                v413.m256i_i32[2] = 40;
                v184 = 40 + v183;
                v413.m256i_i64[0] = v184;
                if (v167 == 0) {
                    // goto LABEL_413;
                }
                v411 = v167.substring(v412);
                v136 = v438 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v417 == 0) {
                // goto LABEL_413;
            }
            v417[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v411 = v139 + 40;
            v168 = v139 + 40;
            v412 = __PAIR64__((int)(v411 >>> 32), v421);
            if ((v139 + 40) < ((int)v421)) {
                v412 = v168;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v411 == 0) {
                    // goto LABEL_413;
                }
                v411 = v411.charAt(v412);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v424) == 255) {
                } else {
                    v177 = v424 + 1;
                }
                // goto LABEL_185;
            }
            MO.c = v417;
            v196 = new ConcurrentHashMap();
            if (v196 != 0) {
                if (v196 == 0) {
                    // goto LABEL_413;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (MO.class == 0) {
                    // goto LABEL_4;
                }
                if (MO.d == 0) {
                    // goto LABEL_4;
                }
                MO.d = v196;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v203 = new HashMap();
                if (v203 == 0) {
                    // goto LABEL_4;
                }
                v413.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v203 == 0) {
                    // goto LABEL_413;
                }
                super.<init>(v413);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (MO.class == 0) {
                    // goto LABEL_4;
                }
                if (MO.h == 0) {
                    // goto LABEL_4;
                }
                MO.h = v203;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(75804, v445))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v209 = NativeSupport.newString(stack);
                    v445 = v209.intern();
                    v211 = NewGlobalRef(v445);
                    v208 = sub_46EF4360ED20(a1, 75804, v211);
                    // goto LABEL_221;
                    // goto LABEL_4;
                }
                // label LABEL_221:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v411 = Cipher.getInstance(v208);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v412 = (int)(((int)(v411 >>> 32)) >>> 32);
                v412 = 2;
                if (((int)(NativeSupport.raw(75806, v444))) == 0) {
                    __rdtsc();
                    v217 = NativeSupport.newString(&4522052);
                    v444 = v217.intern();
                    v219 = NewGlobalRef(v444);
                    v216 = sub_46EF4360ED20(a1, 75806, v219);
                    // goto LABEL_230;
                    // goto LABEL_4;
                }
                // label LABEL_230:
                v413.m256i_i64[0] = v216;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v413.m256i_i64[0] = SecretKeyFactory.getInstance(v413);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v413.m256i_i32[2] = 8;
                v223 = new byte[8];
                v413.m256i_i64[1] = v223;
                if (v223 == 0) {
                    // goto LABEL_4;
                }
                v413.m256i_i64[2] = v223;
                v413.m256i_i32[6] = 0;
                v414 = __PAIR64__((int)(v53 >>> 32), v423);
                if ((v413.m256i_i32[6] < v223.length) && (v413.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v223, v413.m256i_u32[6], 1, v414);
                    do {
                        v413.m256i_i64[2] = v413.m256i_i64[1];
                        v418 = 1;
                        v413.m256i_i32[6] = 1;
                        v236 = ((long)(v14 << 8)) >> 56;
                        v414 = (int)(((int)(v236 >>> 32)) >>> 32);
                        v414 = (byte)v236;
                        if (v413.m256i_i64[1] == 0) {
                            // goto LABEL_413;
                        }
                        v237 = v413.m256i_i64[1].length;
                        if ((v413.m256i_i32[6] >= v237) || (v413.m256i_i32[6] < 0)) {
                            // goto LABEL_401;
                        }
                        NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v414);
                        if (v424 >= 0xFF) {
                            v517 = *v413.m256i_i8;
                            *v413.m256i_i8 = v517;
                        } else {
                            ++v229;
                        }
                        v228 = v418 + 1;
                        v413.m256i_i32[4] = v418 + 1;
                        v413.m256i_i32[6] = 8;
                        v227 = 8 + 8;
                        v421 = 0;
                    } while (v227 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v413.m256i_i64[2] = new DESKeySpec();
                    if (v413.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v413.m256i_u64[2]) = *(v413.m256i_u64[1]);
                    v413.m256i_i64[1] = v413.m256i_i64[3];
                    v413.m256i_i64[2] = v413.m256i_i64[3];
                    v413.m256i_i64[3] = v413.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v413.m256i_i64[2] != 0) {
                        super.<init>(v413.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v413.m256i_i64[0] != 0) {
                            v413.m256i_i64[0] = v413.m256i_i64[0].generateSecret(v413.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v246 = new IvParameterSpec();
                            v413.m256i_i64[1] = v246;
                            if (v246 == 0) {
                                // goto LABEL_4;
                            }
                            v413.m256i_i64[2] = v246;
                            v413.m256i_i32[6] = 8;
                            v413.m256i_i64[3] = new byte[8];
                            if (v413.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v413.m256i_i64[2] != 0) {
                                super.<init>(v413.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v411 != 0) {
                                    v411.init(v412);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v411 = 82;
                                    v251 = new long[82];
                                    if (v251 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v411 = 0;
                                    if (((int)(NativeSupport.raw(75809, v443))) != 0) {
                                        // goto LABEL_271;
                                    }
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
                                    v254 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v443 = v254.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v256 = NewGlobalRef(v443);
                                    v253 = sub_46EF4360ED20(a1, 75809, v256);
                                    // label LABEL_271:
                                    v411 = sub_46EF4360F510(a1, v253);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v412 = 0;
                                    v413.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_274:
                                    v420 = v411;
                                    v418 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v253 != 0) {
                                        v411 = v253.substring(v412);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(75828, v442))) != 0) {
                                            // goto LABEL_282;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v269 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v442 = v269.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v271 = NewGlobalRef(v442);
                                        v268 = sub_46EF4360ED20(a1, 75828, v271);
                                        // label LABEL_282:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v411 != 0) {
                                            v411 = v411.getBytes(v268);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v412 = 0;
                                            v413.m256i_i64[0] = v411;
                                            v413.m256i_i32[2] = 0;
                                            if (v411 != 0) {
                                                if ((v413.m256i_i32[2] < v411.length) && (v413.m256i_i32[2] >= 0)) {
                                                    v275 = GetPrimitiveArrayCritical(v411, 0);
                                                    v413.m256i_i32[0] = *(v275 + v413.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v411, v275, 2);
                                                    v413.m256i_i64[0] = ((long)v413.m256i_u32[0]) << 56;
                                                    v413.m256i_i64[1] = v411;
                                                    v413.m256i_i32[4] = 1;
                                                    if ((v413.m256i_i32[4] < v411.length) && (v413.m256i_i32[4] >= 0)) {
                                                        v277 = GetPrimitiveArrayCritical(v411, 0);
                                                        v413.m256i_i32[2] = *(v277 + v413.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v411, v277, 2);
                                                        v413.m256i_i64[2] = 2;
                                                        v413.m256i_i64[0] = ((long)v413.m256i_u8[8]) << 48;
                                                        v413.m256i_i64[1] = v411;
                                                        if ((v413.m256i_i32[4] < v411.length) && (v413.m256i_i32[4] >= 0)) {
                                                            v279 = GetPrimitiveArrayCritical(v411, 0);
                                                            v413.m256i_i32[2] = *(v279 + v413.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v411, v279, 2);
                                                            v413.m256i_i64[2] = 3;
                                                            v413.m256i_i64[0] = ((long)v413.m256i_u8[8]) << 40;
                                                            v413.m256i_i64[1] = v411;
                                                            if ((v413.m256i_i32[4] < v411.length) && (v413.m256i_i32[4] >= 0)) {
                                                                v281 = GetPrimitiveArrayCritical(v411, 0);
                                                                v413.m256i_i32[2] = *(v281 + v413.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v411, v281, 2);
                                                                v413.m256i_i64[2] = 4;
                                                                v413.m256i_i64[0] = ((long)v413.m256i_u8[8]) << 32;
                                                                v413.m256i_i64[1] = v411;
                                                                if ((v413.m256i_i32[4] < v411.length) && (v413.m256i_i32[4] >= 0)) {
                                                                    v283 = GetPrimitiveArrayCritical(v411, 0);
                                                                    v413.m256i_i32[2] = *(v283 + v413.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v411, v283, 2);
                                                                    v413.m256i_i64[2] = 5;
                                                                    v413.m256i_i64[0] = (int)(v413.m256i_i32[2] << 24);
                                                                    v413.m256i_i64[1] = v411;
                                                                    if ((v413.m256i_i32[4] < v411.length) && (v413.m256i_i32[4] >= 0)) {
                                                                        v285 = GetPrimitiveArrayCritical(v411, 0);
                                                                        v413.m256i_i32[2] = *(v285 + v413.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v411, v285, 2);
                                                                        v413.m256i_i64[2] = 6;
                                                                        v413.m256i_i64[0] = v413.m256i_u8[8] << 16;
                                                                        v413.m256i_i64[1] = v411;
                                                                        if ((v413.m256i_i32[4] < v411.length) && (v413.m256i_i32[4] >= 0)) {
                                                                            v287 = GetPrimitiveArrayCritical(v411, 0);
                                                                            v413.m256i_i32[2] = *(v287 + v413.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v411, v287, 2);
                                                                            v413.m256i_i64[2] = 7;
                                                                            v413.m256i_i64[0] = (int)(v413.m256i_i16[4] << 8);
                                                                            v413.m256i_i64[1] = v411;
                                                                            if ((v413.m256i_i32[4] < v411.length) && (v413.m256i_i32[4] >= 0)) {
                                                                                v289 = GetPrimitiveArrayCritical(v411, 0);
                                                                                v413.m256i_i32[2] = *(v289 + v413.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v411, v289, 2);
                                                                                v413.m256i_i64[0] = v413.m256i_u8[8];
                                                                                v413.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v413.m256i_u64[1]) = *v413.m256i_i8;
                                                                                v413.m256i_i64[0] = v413.m256i_i64[2];
                                                                                v413.m256i_i32[2] = 8;
                                                                                v291 = new byte[8];
                                                                                v413.m256i_i64[1] = v291;
                                                                                if (v291 != 0) {
                                                                                    v437 = 0 + 1;
                                                                                    while (1) {
                                                                                        v423 = v418;
                                                                                        v420 = v420;
                                                                                        v413.m256i_i64[2] = v291;
                                                                                        v413.m256i_i32[6] = 0;
                                                                                        v414 = (int)(SHIBYTE(v413.m256i_i64[1]));
                                                                                        if (v413.m256i_i32[6] >= v291.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v291, v413.m256i_u32[6], 1, v414);
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v413.m256i_i32[6] = 1;
                                                                                        v414 = (int)(SBYTE6(v413.m256i_i64[1]));
                                                                                        v307 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v307) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v414);
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v413.m256i_i32[6] = 2;
                                                                                        v414 = (int)(SBYTE5(v413.m256i_i64[1]));
                                                                                        v309 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v309) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v414);
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v413.m256i_i32[6] = 3;
                                                                                        v311 = (int)(v413.m256i_i64[1] >>> 32);
                                                                                        v311 = SBYTE4(v413.m256i_i64[1]);
                                                                                        v312 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v312) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v311);
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v413.m256i_i32[6] = 4;
                                                                                        v314 = v413.m256i_i64[1] >> 24;
                                                                                        v314 = SBYTE3(v413.m256i_i64[1]);
                                                                                        v315 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v315) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v314);
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v413.m256i_i32[6] = 5;
                                                                                        v317 = v413.m256i_i64[1] >> 16;
                                                                                        v317 = SBYTE2(v413.m256i_i64[1]);
                                                                                        v318 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v318) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v317);
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v413.m256i_i32[6] = 6;
                                                                                        v320 = v413.m256i_i64[1] >> 8;
                                                                                        v320 = SBYTE1(v413.m256i_i64[1]);
                                                                                        v321 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v321) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v320);
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v413.m256i_i32[6] = 7;
                                                                                        v414 = (int)(((int)(v413.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v414 = (byte)v413.m256i_i64[1];
                                                                                        v323 = v413.m256i_i64[1].length;
                                                                                        if ((v413.m256i_i32[6] >= v323) || (v413.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v413.m256i_i64[1], v413.m256i_u32[6], 1, v414);
                                                                                        v413.m256i_i64[1] = v411;
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v413.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v413.m256i_i64[1] = v413.m256i_i64[1].doFinal(v413.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v413.m256i_i32[4] = 0;
                                                                                        if (v413.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v327 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[4] >= v327) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v328 = GetPrimitiveArrayCritical(v413.m256i_i64[1], 0);
                                                                                        v413.m256i_i32[2] = *(v328 + v413.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v413.m256i_i64[1], v328, 2);
                                                                                        v413.m256i_i64[1] = ((long)v413.m256i_u32[2]) << 56;
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v413.m256i_i32[6] = 1;
                                                                                        v329 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v329) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v330 = GetPrimitiveArrayCritical(v413.m256i_i64[1], 0);
                                                                                        v413.m256i_i32[4] = *(v330 + v413.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v413.m256i_i64[1], v330, 2);
                                                                                        v413.m256i_i64[3] = 2;
                                                                                        v413.m256i_i64[1] = ((long)v413.m256i_u8[16]) << 48;
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v331 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v331) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v332 = GetPrimitiveArrayCritical(v413.m256i_i64[1], 0);
                                                                                        v413.m256i_i32[4] = *(v332 + v413.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v413.m256i_i64[1], v332, 2);
                                                                                        v413.m256i_i64[3] = 3;
                                                                                        v413.m256i_i64[1] = ((long)v413.m256i_u8[16]) << 40;
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v333 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v333) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v334 = GetPrimitiveArrayCritical(v413.m256i_i64[1], 0);
                                                                                        v413.m256i_i32[4] = *(v334 + v413.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v413.m256i_i64[1], v334, 2);
                                                                                        v413.m256i_i64[3] = 4;
                                                                                        v413.m256i_i64[1] = ((long)v413.m256i_u8[16]) << 32;
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v335 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v335) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v336 = GetPrimitiveArrayCritical(v413.m256i_i64[1], 0);
                                                                                        v413.m256i_i32[4] = *(v336 + v413.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v413.m256i_i64[1], v336, 2);
                                                                                        v413.m256i_i64[3] = 5;
                                                                                        v413.m256i_i64[1] = (int)(v413.m256i_i32[4] << 24);
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v337 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v337) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v338 = GetPrimitiveArrayCritical(v413.m256i_i64[1], 0);
                                                                                        v413.m256i_i32[4] = *(v338 + v413.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v413.m256i_i64[1], v338, 2);
                                                                                        v413.m256i_i64[3] = 6;
                                                                                        v413.m256i_i64[1] = v413.m256i_u8[16] << 16;
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v339 = v413.m256i_i64[1].length;
                                                                                        if (v413.m256i_i32[6] >= v339) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v340 = GetPrimitiveArrayCritical(v413.m256i_i64[1], 0);
                                                                                        v413.m256i_i32[4] = *(v340 + v413.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v413.m256i_i64[1], v340, 2);
                                                                                        v413.m256i_i64[3] = 7;
                                                                                        v413.m256i_i64[1] = (int)(v413.m256i_i16[8] << 8);
                                                                                        v413.m256i_i64[2] = v413.m256i_i64[1];
                                                                                        v341 = v413.m256i_i64[1].length;
                                                                                        if ((v413.m256i_i32[6] >= v341) || (v413.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v342 = GetPrimitiveArrayCritical(v413.m256i_i64[1], 0);
                                                                                        v413.m256i_i32[4] = *(v342 + v413.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v413.m256i_i64[1], v342, 2);
                                                                                        v413.m256i_i64[3] = 255;
                                                                                        v413.m256i_i64[1] = v413.m256i_u8[16];
                                                                                        *(v413.m256i_u64[1]) = *v413.m256i_i8;
                                                                                        v413.m256i_i64[0] = v413.m256i_i64[2];
                                                                                        if (v421 >= 0xFF) {
                                                                                        } else {
                                                                                            v343 = v421 + 1;
                                                                                        }
                                                                                        if (v413.m256i_i32[2] != 0) {
                                                                                            if (v251 == 0) {
                                                                                                // goto LABEL_413;
                                                                                            }
                                                                                            if ((((int)v412) >= v251.length) || (((int)v412) < 0)) {
                                                                                                // goto LABEL_401;
                                                                                            }
                                                                                            SetLongArrayRegion(v251, (int)v412, 1, v413.m256i_i64[0]);
                                                                                            v411 = v423;
                                                                                            v412 = v420;
                                                                                            if (((int)v423) < ((int)v420)) {
                                                                                                if (v343 == 255) {
                                                                                                } else {
                                                                                                    v391 = v343 + 1;
                                                                                                }
                                                                                                v412 = v423;
                                                                                                v393 = v423 + 8;
                                                                                                v413.m256i_i32[0] = v423 + 8;
                                                                                                // goto LABEL_274;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(75831, v441))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v360 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v441 = v360.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v362 = NewGlobalRef(v441);
                                                                                                v353 = sub_46EF4360ED20(a1, 75831, v362);
                                                                                            }
                                                                                            v411 = sub_46EF4360F510(a1, v353);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v411 == 0) {
                                                                                                // goto LABEL_413;
                                                                                            }
                                                                                            if ((((int)v353) >= v411.length) || (((int)v353) < 0)) {
                                                                                                // goto LABEL_401;
                                                                                            }
                                                                                            SetLongArrayRegion(v251, (int)v353, 1, v413.m256i_i64[0]);
                                                                                            v411 = v423;
                                                                                            v412 = v420;
                                                                                            if (((int)v423) >= ((int)v420)) {
                                                                                                MO.f = v251;
                                                                                                v402 = new ConcurrentHashMap();
                                                                                                if (v402 != 0) {
                                                                                                    if (v402 == 0) {
                                                                                                        // goto LABEL_413;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    MO.g = v402;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v343 == 255) {
                                                                                                // goto LABEL_365;
                                                                                            }
                                                                                            ++v343;
                                                                                        }
                                                                                        // label LABEL_365:
                                                                                        v419 = 0;
                                                                                        v420 = v420;
                                                                                        v412 = v423;
                                                                                        v421 = v423 + 8;
                                                                                        v413.m256i_i32[0] = v423 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v253 == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v411 = v253.substring(v412);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(75832, v440))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v365 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v440 = v365.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v367 = NewGlobalRef(v440);
                                                                                            v364 = sub_46EF4360ED20(a1, 75832, v367);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v411 == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        v411 = v411.getBytes(v364);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v412 = v437;
                                                                                        v413.m256i_i64[0] = v411;
                                                                                        v413.m256i_i32[2] = 0;
                                                                                        if (v411 == 0) {
                                                                                            // goto LABEL_413;
                                                                                        }
                                                                                        if (v413.m256i_i32[2] >= v411.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v370 = GetPrimitiveArrayCritical(v411, 0);
                                                                                        v413.m256i_i32[0] = *(v370 + v413.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v411, v370, 2);
                                                                                        v413.m256i_i64[0] = ((long)v413.m256i_u32[0]) << 56;
                                                                                        v413.m256i_i64[1] = v411;
                                                                                        v413.m256i_i32[4] = 1;
                                                                                        if (v413.m256i_i32[4] >= v411.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v372 = GetPrimitiveArrayCritical(v411, 0);
                                                                                        v413.m256i_i32[2] = *(v372 + v413.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v411, v372, 2);
                                                                                        v413.m256i_i64[2] = 2;
                                                                                        v413.m256i_i64[0] = ((long)v413.m256i_u8[8]) << 48;
                                                                                        v413.m256i_i64[1] = v411;
                                                                                        if (v413.m256i_i32[4] >= v411.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v374 = GetPrimitiveArrayCritical(v411, 0);
                                                                                        v413.m256i_i32[2] = *(v374 + v413.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v411, v374, 2);
                                                                                        v413.m256i_i64[2] = 3;
                                                                                        v413.m256i_i64[0] = ((long)v413.m256i_u8[8]) << 40;
                                                                                        v413.m256i_i64[1] = v411;
                                                                                        if (v413.m256i_i32[4] >= v411.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v376 = GetPrimitiveArrayCritical(v411, 0);
                                                                                        v413.m256i_i32[2] = *(v376 + v413.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v411, v376, 2);
                                                                                        v413.m256i_i64[2] = 4;
                                                                                        v413.m256i_i64[0] = ((long)v413.m256i_u8[8]) << 32;
                                                                                        v413.m256i_i64[1] = v411;
                                                                                        if (v413.m256i_i32[4] >= v411.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v378 = GetPrimitiveArrayCritical(v411, 0);
                                                                                        v413.m256i_i32[2] = *(v378 + v413.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v411, v378, 2);
                                                                                        v413.m256i_i64[2] = 5;
                                                                                        v413.m256i_i64[0] = (int)(v413.m256i_i32[2] << 24);
                                                                                        v413.m256i_i64[1] = v411;
                                                                                        if (v413.m256i_i32[4] >= v411.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v380 = GetPrimitiveArrayCritical(v411, 0);
                                                                                        v413.m256i_i32[2] = *(v380 + v413.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v411, v380, 2);
                                                                                        v413.m256i_i64[2] = 6;
                                                                                        v413.m256i_i64[0] = v413.m256i_u8[8] << 16;
                                                                                        v413.m256i_i64[1] = v411;
                                                                                        if (v413.m256i_i32[4] >= v411.length) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        if (v413.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v382 = GetPrimitiveArrayCritical(v411, 0);
                                                                                        v413.m256i_i32[2] = *(v382 + v413.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v411, v382, 2);
                                                                                        v413.m256i_i64[2] = 7;
                                                                                        v413.m256i_i64[0] = (int)(v413.m256i_i16[4] << 8);
                                                                                        v413.m256i_i64[1] = v411;
                                                                                        if ((v413.m256i_i32[4] >= v411.length) || (v413.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_401;
                                                                                        }
                                                                                        v384 = GetPrimitiveArrayCritical(v411, 0);
                                                                                        v413.m256i_i32[2] = *(v384 + v413.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v411, v384, 2);
                                                                                        *v413.m256i_i8 = v413.m256i_u8[8] | ((int)v413.m256i_u64[0]);
                                                                                        *(v413.m256i_u64[1]) = *v413.m256i_i8;
                                                                                        v413.m256i_i64[0] = v413.m256i_i64[2];
                                                                                        v413.m256i_i32[2] = 8;
                                                                                        v413.m256i_i64[1] = new byte[8];
                                                                                        v437 = v437 + 1;
                                                                                        if (v413.m256i_i64[1] == 0) {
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
                                                // goto LABEL_401;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_413:
                    // label LABEL_414:
                    // goto LABEL_4;
                }
                // label LABEL_401:
                // goto LABEL_414;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
