package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hw
public abstract class hw extends xC {

    protected bZ q; // La/bZ;
    protected ri I; // La/ri;
    protected ri G; // La/ri;
    protected AQ b; // La/AQ;
    protected bJ V; // La/bJ;
    protected AQ o; // La/AQ;
    protected bJ R; // La/bJ;
    protected AI r; // La/AI;
    protected bJ Z; // La/bJ;
    protected bu F; // La/bu;
    protected rR u; // La/rR;
    protected rR J; // La/rR;
    protected rR s; // La/rR;
    protected AI v; // La/AI;
    protected AQ L; // La/AQ;
    protected bZ c; // La/bZ;
    protected ri z; // La/ri;
    protected ri w; // La/ri;
    protected bZ g; // La/bZ;
    protected ri A; // La/ri;
    protected ri h; // La/ri;
    protected bJ d; // La/bJ;
    protected AQ f; // La/AQ;
    protected bN l; // La/bN;
    protected AI N; // La/AI;
    protected boolean X; // Z
    protected bu M; // La/bu;
    protected rR n; // La/rR;
    protected rR U; // La/rR;
    protected aZ a; // La/aZ;
    protected boolean p; // Z
    private static boolean O; // Z
    private static long cb; // J
    private static String[] fb; // [Ljava/lang/String;
    private static ConcurrentMap gb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map hb; // Ljava/util/Map;
    private static long[] ib; // [J
    private static ConcurrentMap kb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map lb; // Ljava/util/Map;
    private static Object[] wb; // [Ljava/lang/Object;
    private static String[] xb; // [Ljava/lang/String;

    public hw(eu arg0, boolean arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ad86e00  (()V)
    // lift confidence: high
    public void W() {
        if (self != 0) {
            super.W();
            self.B();
        }
    }

    // native EA: 0x46ef3ad86fc0  ((La/YY;)V)
    // lift confidence: low
    public void G(YY arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallVoidMethodA x2, ExceptionCheck x210, ExceptionClear x177, ExceptionOccurred x206, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x175, IsSameObject x2, NewGlobalRef x20, NewObjectArray x79, NewStringUTF x40, SetBooleanField x1, SetObjectArrayElement x223, Throw x10, ThrowNew x12
        return;
    }

    // native EA: 0x46ef3ad96890  ((Ljava/util/function/Supplier;Ljava/util/function/BooleanSupplier;Ljava/util/function/Consumer;La/Priority;JZ)V)
    // lift confidence: low
    protected void e(Supplier arg0, BooleanSupplier arg1, Consumer arg2, Priority arg3, long arg4, boolean arg5) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x15, CallStaticObjectMethodA x5, ExceptionCheck x400, ExceptionClear x189, ExceptionOccurred x230, GetBooleanField x1, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x99, IsInstanceOf x185, IsSameObject x1, NewGlobalRef x34, NewObjectArray x152, NewStringUTF x73, PopLocalFrame x1, SetObjectArrayElement x450, Throw x15, ThrowNew x24
        return;
    }

    // native EA: 0x46ef3adb32b0  (()Z)
    // lift confidence: low
    protected boolean y() {
        // assembly fallback; JNI calls observed: ExceptionCheck x454, ExceptionClear x75, ExceptionOccurred x223, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x104, IsInstanceOf x82, NewGlobalRef x45, NewObjectArray x177, NewStringUTF x90, SetObjectArrayElement x517, Throw x17, ThrowNew x24
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3adce4c0  (()Z)
    // lift confidence: low
    protected boolean F() {
        // assembly fallback; JNI calls observed: ExceptionCheck x161, ExceptionClear x191, ExceptionOccurred x224, GetStaticLongField x1, GetStaticObjectField x35, IsInstanceOf x186, IsSameObject x1, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x182, Throw x6, ThrowNew x5
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3addb8d0  (()V)
    // lift confidence: medium
    protected void B() {
            long v7;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v34;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v71;
            long v73;
            long v80;
            long v86;
            long v92;
            long v95;
            long v97;
            long v101;
            long v105;
            long v106;

        v7 = hw.cb ^ 0x7CFBB2BB09B0;
        if (self == 0) {
            // goto LABEL_39;
        }
        self.k();
        if (self == 0) {
            // goto LABEL_39;
        }
        self.X();
        if (((int)(NativeSupport.raw(35781, v105))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v106 = v38.findStatic();
            return;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "S";
            v63[2] = v61;
            v105 = InternalUtil.invokeMethodHandle();
            v105 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 35781, v69);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            // label LABEL_39:
            return;
        }
        v21.l(self);
        if (((int)(NativeSupport.raw(35783, v105))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            v106 = v71.findStatic();
            return;
            v86 = new Class[2];
            v92 = GetStaticObjectField(Long.class);
            v86[0] = v92;
            v86[1] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v71;
            v97[1] = "S";
            v97[2] = v95;
            v105 = InternalUtil.invokeMethodHandle();
            v105 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 35783, v101);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 != 0) {
            v34.i(self);
            return;
        }
        // goto LABEL_39;
    }

    // native EA: 0x46ef3addcbb0  (()V)
    // lift confidence: high
    protected void k() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v34;
            long v43;
            long v50;
            long v52;
            long v58;
            Object[] v62 = new Object[10];

        if (((int)(NativeSupport.raw(35784, stack))) == 0) {
            v25 = Object.lookup();
            return;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v43 = new Class[2];
            v43[0] = Integer.TYPE;
            v43[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v52[2] = v50;
            v58 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.p = v22;
    }

    // native EA: 0x46ef3addd630  (()V)
    // lift confidence: medium
    protected void X() {
            long v10;
            long v12;
            long v17;
            long v18;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v39;
            long v45;
            long v54;
            long v57;
            long v65;
            long v67;
            long v73;
            long v75;
            long v77;
            long v80;
            long v85;
            long v91;
            long v97;
            long v100;
            long v102;
            long v106;
            long v112;
            long v114;

        v10 = hw.cb ^ 0x64B5CDC8457;
        if (((int)(NativeSupport.raw(35786, v112))) == 0) {
            v37 = Object.lookup();
            return;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v45 = MethodType.methodType();
            v37.findStatic();
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, Object.class);
            v54[1] = Long.TYPE;
            v54[2] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v37;
            v67[1] = "\u00f6";
            v67[2] = v65;
            v112 = InternalUtil.invokeMethodHandle();
            v112 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(a1, 35786, v73);
        }
        v12 = new Object[3];
        v12[0] = self.a;
        v17 = Long.valueOf();
        v12[1] = v17;
        v18 = Long.valueOf();
        v12[2] = v18;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(35787, v112))) == 0) {
            v75 = Object.lookup();
            return;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v85 = MethodType.methodType();
            v114 = v75.findStatic();
            return;
            v91 = new Class[2];
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v75;
            v102[1] = "S";
            v102[2] = v100;
            v112 = InternalUtil.invokeMethodHandle();
            v112 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(a1, 35787, v106);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v33 != 0) {
            v33.j(self);
        }
    }

    // native EA: 0x46ef3adde970  ((La/IR;Ljava/util/function/BooleanSupplier;)V)
    // lift confidence: low
    protected void P(IR arg0, BooleanSupplier arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v29;
            long v30;
            long v31;
            long v33;
            long v35;
            long v36;
            long v42;
            long v43;
            long v47;
            long v49;
            long v51;
            long v54;
            long v59;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v85;
            long v86;
            long v89;
            long v90;
            long v96;
            long v97;
            long v101;
            long v104;
            long v105;
            long v111;
            long v112;
            long v116;
            long v120;
            long v121;
            long v127;
            long v128;
            long v132;
            long v134;
            long v140;
            long v141;
            long v145;
            long v147;
            long v150;
            long v161;
            int v164;
            long v166;
            long v168;
            long v169;
            long v171;
            long v173;
            long v174;
            long v177;
            long v178;
            long v181;
            long v185;
            long v187;
            long v193;
            long v194;
            long v199;
            long v201;
            long v204;
            long v205;
            long v206;
            long v208;
            long v209;
            long v211;
            long v214;
            long v221;
            long v223;
            long v229;
            long v230;
            long v235;
            long v237;
            long v240;
            long v241;
            long v245;
            long v250;
            long v251;
            long v255;
            long v256;
            long v259;
            long v261;
            long v268;
            long v273;
            long v282;
            long v284;
            long v290;
            long v296;
            long v298;
            long v299;
            long v305;
            long v307;
            long v313;
            long v315;
            long v316;
            long v321;
            long v325;
            long v327;
            long v333;
            long v335;
            long v337;
            long v340;
            long v346;
            long v350;
            long v356;
            long v360;
            long v362;
            long v369;
            long v374;
            long v380;
            long v383;
            long v385;
            long v391;
            long v393;
            long v395;
            long v402;
            long v407;
            long v412;
            long v415;
            long v417;
            long v423;
            long v425;
            long v427;
            long v429;
            long v437;
            long v443;
            long v446;
            long v452;
            long v455;
            long v460;
            long v462;
            long v469;
            long v474;
            long v483;
            long v485;
            long v494;
            long v495;
            long v497;
            long v501;
            long v502;
            long v503;
            long v504;
            long v508;
            long v510;
            long v511;
            long v512;
            long v516;
            long v518;
            long v519;

        v11 = hw.cb ^ 0x3DF0E0B587F5;
        if (((int)(NativeSupport.raw(35792, v510))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v49.findStatic();
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v49;
            v77[1] = "S";
            v77[2] = v75;
            v510 = InternalUtil.invokeMethodHandle();
            v510 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v510);
            v510 = sub_46EF4360ED20(a1, 35792, v83);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v511 = (int)(v23.booleanValue());
        v29 = env;
        if (IR.N == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_22;
        }
        v512 = NativeSupport.raw(a1, IR.class, IR.N);
        if (arg0 != v512) {
            return;
        }
        if (self == 0) {
            v208 = env;
            if (NullPointerException.class == 0) {
                v206 = NativeSupport.raw(a1);
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
        }
        if (hw.class == 0) {
            // goto LABEL_181;
        }
        if (self.G == 0) {
            // goto LABEL_181;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_184;
        }
        if (((int)(NativeSupport.raw(35794, v510))) != 0) {
            // label LABEL_93:
            v104 = env;
            v105 = NativeSupport.raw(a1, 3, Object.class, 0);
            v105[0] = self.G;
            v111 = Long.valueOf();
            v105[1] = v111;
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            v112 = Long.valueOf();
            v105[2] = v112;
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            v116 = InternalUtil.invokeSpread();
            v511 = (int)(v116.booleanValue());
            v512 = v511;
            if (v511 != 0) {
                if (((int)v511) == 0) {
                    return;
                }
                if (BooleanSupplier.class == 0) {
                    // goto LABEL_158;
                }
                if (self.getAsBoolean == 0) {
                    // goto LABEL_158;
                }
                if (arg1 == 0) {
                    // label LABEL_297:
                    v337 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_158;
                    v174 = NativeSupport.raw(a1);
                    // label LABEL_210:
                    v33 = env;
                    if ((NativeSupport.raw(a1, v174, Pl.class)) != 0) {
                        // label LABEL_213:
                        if (((int)(NativeSupport.raw(35802, v510))) != 0) {
                            // goto LABEL_214;
                        }
                        v259 = Object.lookup();
                        return;
                        v261 = new Class[3];
                        v261[0] = MethodHandles.Lookup.class;
                        v261[1] = String.class;
                        v261[2] = MethodType.class;
                        v268 = MethodType.methodType();
                        return;
                        v259.findStatic();
                        return;
                        v273 = new Class[3];
                        v273[0] = Object.class;
                        v273[1] = Long.TYPE;
                        v273[2] = Long.TYPE;
                        v282 = MethodType.methodType();
                        v284 = new Object[3];
                        v284[0] = v259;
                        v284[1] = "S";
                        v284[2] = v282;
                        v510 = InternalUtil.invokeMethodHandle();
                        v510 = InternalUtil.spreadOf();
                        v290 = NewGlobalRef(v510);
                        // goto LABEL_253;
                    }
                    // label LABEL_451:
                    v256 = env;
                    // goto LABEL_452;
                    // goto LABEL_450;
                }
                v511 = (int)(v174.getAsBoolean());
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
            }
            if (((int)v511) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(35804, v510))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                if (lookup == 0) {
                    // goto LABEL_331;
                }
                v360 = Object.lookup();
                // goto LABEL_331;
                v120 = env;
                if (Class.class == 0) {
                    // goto LABEL_418;
                }
                v362 = NativeSupport.raw(a1, 3, Class.class, 0);
                v120 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, v362, 0, MethodHandles.Lookup.class);
                v120 = env;
                if (String.class == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, v362, 1, String.class);
                v120 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, v362, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_331;
                }
                v369 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                v168 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_453;
                }
                v501 = NativeSupport.raw(a1, "f");
                v360.findStatic();
                // goto LABEL_331;
                v120 = env;
                if (Class.class == 0) {
                    // goto LABEL_418;
                }
                v374 = NativeSupport.raw(a1, 2, Class.class, 0, v501, v369);
                if (Long.class == 0) {
                    // goto LABEL_331;
                }
                v150 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_154;
                }
                v380 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v374[0] = v380;
                v374[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_331;
                }
                v383 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v120 = env;
                if (Object.class == 0) {
                    // goto LABEL_418;
                }
                v385 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
                v385[0] = v360;
                v385[1] = "S";
                v385[2] = v383;
                if (InternalUtil.class == 0) {
                    // goto LABEL_331;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_331;
                }
                v510 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_331;
                }
                v510 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v391 = NewGlobalRef(v510);
                v510 = sub_46EF4360ED20(a1, 35804, v391);
            }
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            v121 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_331;
            }
            v127 = Long.valueOf();
            v121[0] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v128 = Long.valueOf();
            v121[1] = v128;
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_331;
            }
            v132 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (((int)(NativeSupport.raw(35806, v510))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                if (lookup == 0) {
                    // goto LABEL_331;
                }
                v393 = Object.lookup();
                // goto LABEL_331;
                v120 = env;
                if (Class.class == 0) {
                    // goto LABEL_418;
                }
                v395 = NativeSupport.raw(a1, 3, Class.class, 0);
                v120 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, v395, 0, MethodHandles.Lookup.class);
                v120 = env;
                if (String.class == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, v395, 1, String.class);
                v120 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_418;
                }
                NativeSupport.raw(a1, v395, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_331;
                }
                v402 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                v168 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_453;
                }
                v502 = NativeSupport.raw(a1, "f");
                v393.findStatic();
                // goto LABEL_331;
                v120 = env;
                if (Class.class == 0) {
                    // goto LABEL_418;
                }
                v407 = NativeSupport.raw(a1, 2, Class.class, 0, v502, v402);
                if (Long.class == 0) {
                    // goto LABEL_331;
                }
                v150 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_154;
                }
                v412 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v407[0] = v412;
                v407[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_331;
                }
                v415 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v120 = env;
                if (Object.class == 0) {
                    // goto LABEL_418;
                }
                v417 = NativeSupport.raw(a1, 3, Object.class, 0, v407);
                v417[0] = v393;
                v417[1] = "I";
                v417[2] = v415;
                if (InternalUtil.class == 0) {
                    // goto LABEL_331;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_331;
                }
                v510 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_331;
                }
                v510 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v423 = NewGlobalRef(v510);
                v510 = sub_46EF4360ED20(a1, 35806, v423);
            }
            v120 = env;
            if (Object.class == 0) {
                // goto LABEL_418;
            }
            v134 = NativeSupport.raw(a1, 2, Object.class, 0, v121);
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.class == 0) {
                // goto LABEL_331;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_331;
            }
            v140 = Long.valueOf();
            v134[0] = v140;
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v141 = Long.valueOf();
            v134[1] = v141;
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_331;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_331;
            }
            v145 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (((int)(NativeSupport.raw(35809, v510))) != 0) {
                // goto LABEL_409;
            }
            // label LABEL_331:
            v161 = env;
            // goto LABEL_332;
            v150 = env;
            if (TYPE == 0) {
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, v147, TYPE);
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_331;
            }
            v519 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            if (hw.class == 0) {
                // goto LABEL_331;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_331;
            }
            v161 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // label LABEL_332:
                v171 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            NativeSupport.raw(a1, v147, TYPE);
            v120 = env;
            if (Class.class == 0) {
                // label LABEL_418:
                v171 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            v164 = ((long)(NativeSupport.raw(a1, 0, Class.class, 0))) >> 32;
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            v494 = (int)(v164 >>> 32);
            v166 = MethodType.methodType();
            v168 = env;
            v508 = NativeSupport.raw(a1, "lambda$keepMovementPausedForNextSilentAction$0");
            v494 = 6;
            v169 = MethodHandleNatives.linkMethodHandleConstant();
            v150 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_154:
                v171 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            NativeSupport.raw(a1, v147, TYPE);
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v425 = NativeSupport.raw(a1, 0, Class.class, 0, v494, hw.class, v508, v166);
            if (MethodType.class == 0) {
                // goto LABEL_331;
            }
            v427 = MethodType.methodType();
            // goto LABEL_331;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_418;
            }
            v429 = NativeSupport.raw(a1, 6, Class.class, 0, v425);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v429, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v429, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v429, 2, MethodType.class);
            v429[3] = MethodType.class;
            v120 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v429, 4, MethodHandle.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_418;
            }
            NativeSupport.raw(a1, v429, 5, MethodType.class);
            v437 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            // goto LABEL_331;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_331;
            }
            v168 = env;
            v503 = NativeSupport.raw(a1, "metafactory");
            v518.findStatic();
            // goto LABEL_331;
            v120 = env;
            v504 = NativeSupport.raw(a1, 0, Class.class, 0, v503, v437);
            v443 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_331;
            }
            v120 = env;
            v446 = NativeSupport.raw(a1, 6, Object.class, 0, v504);
            v446[0] = v518;
            v446[1] = "getAsBoolean";
            v446[2] = v443;
            v446[3] = v519;
            v446[4] = v169;
            v446[5] = v427;
            v510 = InternalUtil.invokeMethodHandle();
            v510 = InternalUtil.spreadOf();
            v452 = NewGlobalRef(v510);
            v510 = sub_46EF4360ED20(a1, 35809, v452);
            // label LABEL_409:
            v120 = env;
            NativeSupport.raw(a1, 0, Object.class, 0, v134);
            v455 = InternalUtil.invokeSpread();
            if (v132 != 0) {
                v132.Z(self);
                return;
            } else {
                v150 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_154;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_331;
            // goto LABEL_418;
            // goto LABEL_331;
            // goto LABEL_418;
            // label LABEL_453:
            v171 = NativeSupport.raw(a1);
            // label LABEL_419:
            v33 = env;
            if ((NativeSupport.raw(a1, v171, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(35813, v510))) != 0) {
                    // label LABEL_214:
                    v245 = new Object[3];
                    v245[0] = v171;
                    v250 = Long.valueOf();
                    v245[1] = v250;
                    v251 = Long.valueOf();
                    v245[2] = v251;
                    v255 = InternalUtil.invokeSpread();
                    if (v255 == 0) {
                        return;
                    }
                    v256 = env;
                    // label LABEL_452:
                    NativeSupport.raw(a1);
                    return;
                }
                v460 = Object.lookup();
                return;
                v462 = new Class[3];
                v462[0] = MethodHandles.Lookup.class;
                v462[1] = String.class;
                v462[2] = MethodType.class;
                v469 = MethodType.methodType();
                return;
                v460.findStatic();
                return;
                v474 = new Class[3];
                v474[0] = Object.class;
                v474[1] = Long.TYPE;
                v474[2] = Long.TYPE;
                v483 = MethodType.methodType();
                v485 = new Object[3];
                v485[0] = v460;
                v485[1] = "S";
                v485[2] = v483;
                v510 = InternalUtil.invokeMethodHandle();
                v510 = InternalUtil.spreadOf();
                v290 = NewGlobalRef(v510);
                // label LABEL_253:
                v510 = sub_46EF4360ED20(a1, 35813, v290);
                // goto LABEL_214;
            }
            // goto LABEL_451;
            // label LABEL_450:
            NativeSupport.raw(a1);
            // goto LABEL_451;
            // goto LABEL_184;
            // goto LABEL_181;
            // label LABEL_184:
            v209 = NativeSupport.exceptionOccurred();
            // goto LABEL_185;
            // label LABEL_181:
            v206 = NativeSupport.exceptionOccurred();
            // goto LABEL_255;
            v206 = NativeSupport.raw(a1);
            // label LABEL_255:
            v211 = env;
            if ((NativeSupport.raw(a1, v206, Pl.class)) == 0) {
                if ((v206 instanceof Pl) == 0) {
                    // goto LABEL_451;
                }
                // goto LABEL_71;
            }
            // label LABEL_24:
            if (((int)(NativeSupport.raw(35797, v510))) != 0) {
                // label LABEL_25:
                v35 = env;
                v36 = NativeSupport.raw(a1, 3, Object.class, 0);
                v36[0] = v206;
                v42 = Long.valueOf();
                v36[1] = v42;
                v43 = Long.valueOf();
                v36[2] = v43;
                v47 = InternalUtil.invokeSpread();
                if (v47 != 0) {
                    Throw();
                } else {
                    v335 = env;
                    if (NullPointerException.class == 0) {
                        v86 = NativeSupport.raw(a1);
                        // goto LABEL_69;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_68;
                v31 = NativeSupport.raw(a1);
                v33 = env;
                if (Pl.class == 0) {
                    // goto LABEL_450;
                }
                if ((NativeSupport.raw(a1, v31, Pl.class)) == 0) {
                    // goto LABEL_451;
                }
                // label LABEL_71:
                // goto LABEL_72;
            }
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v85 = Object.lookup();
            // goto LABEL_68;
            v177 = env;
            if (Class.class == 0) {
                // goto LABEL_189;
            }
            v178 = NativeSupport.raw(a1, 3, Class.class, 0);
            v177 = env;
            // label LABEL_189:
            v86 = NativeSupport.raw(a1);
            // goto LABEL_69;
            NativeSupport.raw(a1, v178, 2, v181);
            if (methodType == 0) {
                // goto LABEL_68;
            }
            v185 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            // goto LABEL_68;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v187 = env;
            if (self.findStatic == 0) {
                v86 = NativeSupport.raw(a1);
                // goto LABEL_69;
            }
            v495 = NativeSupport.raw(a1, "f");
            v85.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_68:
                v86 = NativeSupport.exceptionOccurred();
                // label LABEL_69:
                v33 = env;
                if (Pl.class == 0) {
                    // goto LABEL_450;
                }
                if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
                    // goto LABEL_451;
                }
                // goto LABEL_71;
            }
            if (Pl.class == 0) {
                // label LABEL_296:
                NativeSupport.exceptionOccurred();
                // goto LABEL_260;
            }
            v193 = env;
            v194 = NativeSupport.raw(a1, 3, Class.class, 0, v495, v185);
            v193 = env;
            NativeSupport.raw(a1, v194, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_180;
            }
            v199 = env;
            if (Long.TYPE == 0) {
                v205 = NativeSupport.raw(a1);
                // goto LABEL_314;
            }
            v201 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v194[1] = v201;
            v194[2] = Long.TYPE;
            // label LABEL_180:
            // label LABEL_314:
            if ((v205 instanceof Pl) == 0) {
                // goto LABEL_326;
            }
            // label LABEL_72:
            if (((int)(NativeSupport.raw(35799, v510))) != 0) {
                // goto LABEL_73;
            }
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            if (lookup == 0) {
                // goto LABEL_158;
            }
            v173 = Object.lookup();
            // goto LABEL_158;
            v89 = env;
            if (Class.class == 0) {
                // goto LABEL_209;
            }
            v214 = NativeSupport.raw(a1, 3, Class.class, 0);
            v89 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
            v89 = env;
            if (String.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v214, 1, String.class);
            v89 = env;
            if (MethodType.class == 0) {
                // goto LABEL_209;
            }
            NativeSupport.raw(a1, v214, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_158;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_158;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            v223 = env;
            if (self.findStatic == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_210;
            }
            v497 = NativeSupport.raw(a1, "f");
            v173.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v229 = env;
            v230 = NativeSupport.raw(a1, 3, Class.class, 0, v497, v221);
            v229 = env;
            NativeSupport.raw(a1, v230, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_208:
                v241 = NativeSupport.exceptionOccurred();
                // goto LABEL_324;
            }
            v235 = env;
            if (Long.TYPE == 0) {
                v241 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            v237 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v230[1] = v237;
            v230[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_208;
            }
            v240 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            v229 = env;
            v350 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
            v350[0] = v173;
            v350[1] = "S";
            v350[2] = v240;
            v510 = InternalUtil.invokeMethodHandle();
            v510 = InternalUtil.spreadOf();
            v356 = NewGlobalRef(v510);
            v510 = sub_46EF4360ED20(a1, 35799, v356);
            // label LABEL_73:
            v89 = env;
            v90 = NativeSupport.raw(a1, 3, Object.class, 0);
            v90[0] = v205;
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.class == 0) {
                // goto LABEL_158;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_158;
            }
            v96 = Long.valueOf();
            v90[1] = v96;
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            v97 = Long.valueOf();
            v90[2] = v97;
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_158;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_158;
            }
            v101 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            if (v101 != 0) {
                Throw();
                // label LABEL_158:
                v174 = NativeSupport.exceptionOccurred();
                // goto LABEL_210;
            }
            // goto LABEL_297;
            // label LABEL_209:
            v174 = NativeSupport.raw(a1);
            // goto LABEL_210;
            // goto LABEL_208;
            v241 = NativeSupport.raw(a1);
            // label LABEL_324:
            if ((v241 instanceof Pl) != 0) {
                // goto LABEL_213;
            }
            // label LABEL_326:
            v256 = env;
            // goto LABEL_452;
            // goto LABEL_296;
            v193 = env;
            v340 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
            v340[0] = v85;
            v340[1] = "S";
            v340[2] = v204;
            v510 = InternalUtil.invokeMethodHandle();
            v510 = InternalUtil.spreadOf();
            v346 = NewGlobalRef(v510);
            v510 = sub_46EF4360ED20(a1, 35797, v346);
            // goto LABEL_25;
            // goto LABEL_180;
            v205 = NativeSupport.raw(a1);
            // goto LABEL_314;
            // label LABEL_259:
            NativeSupport.raw(a1);
            // label LABEL_260:
            // goto LABEL_451;
        }
        if (Object.class == 0) {
            // goto LABEL_184;
        }
        if (lookup == 0) {
            // goto LABEL_184;
        }
        v296 = Object.lookup();
        // goto LABEL_184;
        v298 = env;
        if (Class.class == 0) {
            // goto LABEL_291;
        }
        v299 = NativeSupport.raw(a1, 3, Class.class, 0);
        v298 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_291;
        }
        NativeSupport.raw(a1, v299, 0, MethodHandles.Lookup.class);
        v298 = env;
        if (String.class == 0) {
            // goto LABEL_291;
        }
        NativeSupport.raw(a1, v299, 1, String.class);
        v298 = env;
        if (MethodType.class == 0) {
            // goto LABEL_291;
        }
        NativeSupport.raw(a1, v299, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_184;
        }
        v305 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_184;
        }
        // goto LABEL_184;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_184;
        }
        v307 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "f");
            v296.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            if (Boolean.class == 0) {
                // goto LABEL_184;
            }
            v313 = env;
            v516 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v298 = env;
            // label LABEL_291:
            v209 = NativeSupport.raw(a1);
            // goto LABEL_185;
            NativeSupport.raw(a1, v315, 0, v316);
            if (Long.class == 0) {
                // goto LABEL_184;
            }
            v313 = env;
            v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v315[1] = v321;
            v315[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_184;
            }
            v325 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            v298 = env;
            v327 = NativeSupport.raw(a1, 3, Object.class, 0, v315, v305);
            v327[0] = v296;
            v327[1] = "\u00f6";
            v327[2] = v325;
            if (InternalUtil.class == 0) {
                // goto LABEL_184;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_184;
            }
            v510 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_184;
            }
            v510 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            v333 = NewGlobalRef(v510);
            v510 = sub_46EF4360ED20(a1, 35794, v333);
            // goto LABEL_93;
            // goto LABEL_291;
            v209 = NativeSupport.raw(a1);
        } else {
            v209 = NativeSupport.raw(a1);
        }
        // label LABEL_185:
        v211 = env;
        if ((NativeSupport.raw(a1, v209, Pl.class)) == 0) {
            if ((v209 instanceof Pl) == 0) {
                // goto LABEL_451;
            }
            // goto LABEL_71;
        }
        // goto LABEL_24;
        // goto LABEL_259;
        v30 = NativeSupport.exceptionOccurred();
        // label LABEL_22:
        v33 = env;
        if (Pl.class == 0) {
            // goto LABEL_450;
        }
        if ((NativeSupport.raw(a1, v30, Pl.class)) == 0) {
            // goto LABEL_451;
        }
        // goto LABEL_24;
    }

    protected List b(Predicate arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    protected boolean H(C0c arg0, int arg1, Predicate arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3ade4140  (()Z)
    // lift confidence: low
    protected boolean C() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            byte v23;
            long v25;
            long v26;
            long v28;
            long v30;
            long v36;
            long v37;
            long v41;
            long v44;
            long v46;
            long v53;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v83;
            long v86;
            long v87;
            long v93;
            long v94;
            long v98;
            long v100;
            long v101;
            long v103;
            long v104;
            byte v108;
            long v110;
            long v112;
            long v114;
            long v117;
            long v120;
            long v122;
            long v129;
            long v135;
            long v139;
            long v141;
            long v147;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v168;
            long v176;
            long v178;
            long v184;
            long v188;
            long v191;
            long v195;
            long v197;
            long v202;
            long v203;
            long v208;
            long v210;
            long v214;
            long v215;
            long v229;
            long v266;
            long v268;
            long v274;
            long v279;
            long v286;
            long v288;

        if (((int)(NativeSupport.raw(35805, v286))) == 0) {
            v44 = Object.lookup();
            return false;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v53 = MethodType.methodType();
            v44.findStatic();
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v44;
            v72[1] = "S";
            v72[2] = v70;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 35805, v78);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 == 0) {
            // label LABEL_23:
            if (self == 0) {
                v25 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_126;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
            }
            if (hw.class == 0) {
                // goto LABEL_90;
            }
            v25 = env;
            v26 = NativeSupport.raw(a1, self, self.U);
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (((int)(NativeSupport.raw(35814, v286))) != 0) {
                // goto LABEL_28;
            }
            // label LABEL_90:
            v103 = NativeSupport.exceptionOccurred();
            // goto LABEL_127;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_224;
            }
            v114 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            // label LABEL_224:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_127;
            NativeSupport.raw(a1, v114, 2, v117);
            if (methodType == 0) {
                // goto LABEL_90;
            }
            v120 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            // goto LABEL_90;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_90;
            }
            v122 = env;
            if (self.findStatic == 0) {
                v103 = NativeSupport.raw(a1);
                // label LABEL_127:
                v149 = env;
                if ((NativeSupport.raw(a1, v103, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(35817, v286))) != 0) {
                        // goto LABEL_182;
                    }
                    v151 = Object.lookup();
                    return false;
                    v153 = new Class[3];
                    v153[0] = MethodHandles.Lookup.class;
                    v153[1] = String.class;
                    v153[2] = MethodType.class;
                    v160 = MethodType.methodType();
                    return false;
                    v151.findStatic();
                    return false;
                    v165 = new Class[3];
                    v168 = env;
                    NativeSupport.raw(a1, v165, 0, Object.class);
                    v165[1] = Long.TYPE;
                    v165[2] = Long.TYPE;
                    v176 = MethodType.methodType();
                    v178 = new Object[3];
                    v178[0] = v151;
                    v178[1] = "S";
                    v178[2] = v176;
                    v286 = InternalUtil.invokeMethodHandle();
                    v286 = InternalUtil.spreadOf();
                    v184 = NewGlobalRef(v286);
                    // goto LABEL_223;
                }
                // goto LABEL_194;
                // label LABEL_193:
                NativeSupport.raw(a1);
                // goto LABEL_194;
            }
            NativeSupport.raw(a1, "f");
            v112.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (Boolean.class == 0) {
                // goto LABEL_90;
            }
            v25 = env;
            v288 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_224;
            }
            v129 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_224;
            }
            NativeSupport.raw(a1, v129, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_90;
            }
            v25 = env;
            v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v129[1] = v135;
            v129[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_90;
            }
            v139 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            v28 = env;
            v141 = NativeSupport.raw(a1, 3, Object.class, 0, v129, v120);
            v141[0] = v112;
            v141[1] = "\u00f6";
            v141[2] = v139;
            v286 = InternalUtil.invokeMethodHandle();
            v286 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v286);
            v286 = sub_46EF4360ED20(a1, 35814, v147);
            // label LABEL_28:
            v28 = env;
            v30 = NativeSupport.raw(a1, 3, Object.class, 0);
            v30[0] = v26;
            v36 = Long.valueOf();
            v30[1] = v36;
            v37 = Long.valueOf();
            v30[2] = v37;
            v41 = InternalUtil.invokeSpread();
            v41.booleanValue();
            return false;
            // goto LABEL_90;
            // goto LABEL_224;
            // goto LABEL_90;
            // goto LABEL_224;
            // label LABEL_126:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        // goto LABEL_19;
        v22 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_72;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.X);
        if (v23 != 0) {
            return false;
        }
        // goto LABEL_23;
        // goto LABEL_71;
        // label LABEL_72:
        v80 = NativeSupport.raw(a1);
        // label LABEL_73:
        v83 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_194;
        }
        if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
            v104 = env;
            // label LABEL_92:
            v108 = NativeSupport.raw(a1, v80, Pl.class);
            // goto LABEL_180;
        }
        if (((int)(NativeSupport.raw(35808, v286))) != 0) {
            // goto LABEL_76;
        }
        if (Object.class == 0) {
            // goto LABEL_96;
        }
        if (lookup == 0) {
            // goto LABEL_96;
        }
        v110 = Object.lookup();
        // goto LABEL_96;
        v86 = env;
        if (Class.class == 0) {
            // goto LABEL_177;
        }
        v188 = NativeSupport.raw(a1, 3, Class.class, 0);
        v86 = env;
        // label LABEL_177:
        v101 = NativeSupport.raw(a1);
        // goto LABEL_178;
        NativeSupport.raw(a1, v188, 2, v191);
        if (methodType == 0) {
            // goto LABEL_96;
        }
        v195 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        // goto LABEL_96;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        v197 = env;
        if (self.findStatic == 0) {
            v101 = NativeSupport.raw(a1);
            // goto LABEL_178;
        }
        v279 = NativeSupport.raw(a1, "f");
        v110.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (Pl.class == 0) {
            v229 = NativeSupport.exceptionOccurred();
            // goto LABEL_192;
        }
        v202 = env;
        v203 = NativeSupport.raw(a1, 3, Class.class, 0, v279, v195, MethodHandles.Lookup.class, v286);
        v202 = env;
        NativeSupport.raw(a1, v203, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_176;
        }
        v208 = env;
        if (Long.TYPE == 0) {
            v215 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v210 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v203[1] = v210;
        v203[2] = Long.TYPE;
        // label LABEL_176:
        // label LABEL_245:
        v104 = env;
        // goto LABEL_92;
        v202 = env;
        v268 = NativeSupport.raw(a1, 3, Object.class, 0, v203);
        v268[0] = v110;
        v268[1] = "S";
        v268[2] = v214;
        v286 = InternalUtil.invokeMethodHandle();
        v286 = InternalUtil.spreadOf();
        v274 = NewGlobalRef(v286);
        v286 = sub_46EF4360ED20(a1, 35808, v274);
        // label LABEL_76:
        v86 = env;
        v87 = NativeSupport.raw(a1, 3, Object.class, 0);
        v87[0] = v215;
        v93 = Long.valueOf();
        v87[1] = v93;
        v94 = Long.valueOf();
        v87[2] = v94;
        v98 = InternalUtil.invokeSpread();
        v100 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v98 != 0) {
                Throw(v98);
            } else {
                v266 = env;
                if (NullPointerException.class == 0) {
                    v101 = NativeSupport.raw(a1);
                    // goto LABEL_178;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_96:
        v101 = NativeSupport.exceptionOccurred();
        // goto LABEL_178;
        // goto LABEL_177;
        // goto LABEL_176;
        v215 = NativeSupport.raw(a1);
        // goto LABEL_245;
        // label LABEL_71:
        v80 = NativeSupport.exceptionOccurred();
        // goto LABEL_73;
    }

    // native EA: 0x46ef3ade7050  (()V)
    // lift confidence: low
    protected void h() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            byte v23;
            long v28;
            long v33;
            long v34;
            long v39;
            long v41;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v106;
            long v108;
            long v115;
            long v120;
            long v123;
            long v131;
            long v133;
            long v139;
            long v239;

        if (((int)(NativeSupport.raw(35815, v239))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "S";
            v67[2] = v65;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 35815, v73);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 == 0) {
            // goto LABEL_23;
        }
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_67;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
        }
        if (hw.class == 0) {
            // label LABEL_66:
            v75 = NativeSupport.exceptionOccurred();
            // goto LABEL_68;
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.X);
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (v23 != 0) {
            return;
        }
        // label LABEL_23:
        if (((int)(NativeSupport.raw(35825, v239))) == 0) {
            v106 = Object.lookup();
            return;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v115 = MethodType.methodType();
            return;
            v106.findStatic();
            return;
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v106;
            v133[1] = "\u00f6";
            v133[2] = v131;
            v239 = InternalUtil.invokeMethodHandle();
            v239 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v239);
            v239 = sub_46EF4360ED20(a1, 35825, v139);
        }
        v28 = new Object[3];
        v28[0] = self.U;
        v33 = Long.valueOf();
        v28[1] = v33;
        v34 = Long.valueOf();
        v28[2] = v34;
        InternalUtil.invokeSpread();
    }

    private List m(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ade9730  (([Ljava/lang/Object;)La/mh;)
    // lift confidence: low
    private mh n(Object[] arg0) {
            byte v11;
            byte v16;
            byte v18;
            long v23;
            long v28;
            long v29;
            long v33;
            byte v35;
            long v40;
            long v45;
            long v46;
            long v50;
            byte v52;
            long v57;
            long v58;
            long v61;
            long v63;
            long v69;
            long v70;
            long v74;
            long v78;
            long v81;
            long v86;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v114;
            long v115;
            long v118;
            long v124;
            long v125;
            long v129;
            long v135;
            long v137;
            long v144;
            long v149;
            long v152;
            long v160;
            long v162;
            long v168;
            long v170;
            long v172;
            long v179;
            long v184;
            long v187;
            long v195;
            long v197;
            long v203;
            long v205;
            long v207;
            long v214;
            long v221;
            long v222;
            long v228;
            long v231;
            long v232;
            long v238;
            long v249;
            long v250;

        if (arg0 == 0) {
            // goto LABEL_122;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_123;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_75;
        }
        if (arg0[1] == 0) {
            // goto LABEL_122;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v16 = arg0[0] instanceof Boolean;
        if (v16 == 0) {
            // goto LABEL_75;
        }
        if (arg0[0] == 0) {
            // label LABEL_122:
            // label LABEL_123:
            // goto LABEL_124;
        }
        v18 = arg0[0].booleanValue();
        if (((int)(NativeSupport.raw(35816, v249))) == 0) {
            v250 = Object.lookup();
            return null;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            v250.findStatic();
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v250;
            v104[1] = "S";
            v104[2] = v102;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 35816, v110);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33.booleanValue();
        if (v35 != 0) {
            if (v18 != 0) {
                if (self == 0) {
                }
                if (((int)(NativeSupport.raw(35823, v249))) == 0) {
                    v205 = Object.lookup();
                    return null;
                    v207 = new Class[3];
                    v207[0] = MethodHandles.Lookup.class;
                    v207[1] = String.class;
                    v207[2] = MethodType.class;
                    v214 = MethodType.methodType();
                    return null;
                    v205.findStatic();
                    v221 = new Class[3];
                    v222 = env;
                    NativeSupport.raw(a1, v221, 0, Object.class);
                    v228 = GetStaticObjectField(Long.class);
                    v221[1] = v228;
                    v221[2] = Long.TYPE;
                    v231 = MethodType.methodType();
                    v232 = new Object[3];
                    v232[0] = v205;
                    v232[1] = "\u00f6";
                    v232[2] = v231;
                    v249 = InternalUtil.invokeMethodHandle();
                    v249 = InternalUtil.spreadOf();
                    v238 = NewGlobalRef(v249);
                    v249 = sub_46EF4360ED20(a1, 35823, v238);
                }
                v40 = new Object[3];
                v40[0] = self.b;
                v45 = Long.valueOf();
                v40[1] = v45;
                v46 = Long.valueOf();
                v40[2] = v46;
                v50 = InternalUtil.invokeSpread();
                v52 = v50 instanceof Boolean;
                if (v52 != 0) {
                    if (v50 != 0) {
                        v18 = v50.booleanValue();
                        // goto LABEL_54;
                    }
                    // goto LABEL_122;
                }
                // label LABEL_75:
                // goto LABEL_123;
            }
            v114 = env;
            if (mh.x == 0) {
                v115 = NativeSupport.raw(a1);
                // goto LABEL_108;
            }
            NativeSupport.raw(a1, mh.class, mh.x);
            return null;
            v115 = NativeSupport.exceptionOccurred();
            // label LABEL_108:
            v61 = env;
            if (Pl.class == 0) {
                // goto LABEL_126;
            }
            if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                // goto LABEL_127;
            }
            if (((int)(NativeSupport.raw(35820, v249))) == 0) {
                v170 = Object.lookup();
                return null;
                v172 = new Class[3];
                v172[0] = MethodHandles.Lookup.class;
                v172[1] = String.class;
                v172[2] = MethodType.class;
                v179 = MethodType.methodType();
                return null;
                v170.findStatic();
                return null;
                v184 = new Class[3];
                v187 = env;
                NativeSupport.raw(a1, v184, 0, Object.class);
                v184[1] = Long.TYPE;
                v184[2] = Long.TYPE;
                v195 = MethodType.methodType();
                v197 = new Object[3];
                v197[0] = v170;
                v197[1] = "S";
                v197[2] = v195;
                v249 = InternalUtil.invokeMethodHandle();
                v249 = InternalUtil.spreadOf();
                v203 = NewGlobalRef(v249);
                v249 = sub_46EF4360ED20(a1, 35820, v203);
            }
            v118 = new Object[3];
            v118[0] = v115;
            v124 = Long.valueOf();
            v118[1] = v124;
            v125 = Long.valueOf();
            v118[2] = v125;
            v74 = InternalUtil.invokeSpread();
            if (v74 != 0) {
                // label LABEL_121:
                v129 = env;
                // label LABEL_128:
                NativeSupport.raw(a1, v74);
                return null;
            }
            // goto LABEL_122;
        }
        // label LABEL_54:
        if (v18 == 0) {
            return null;
        }
        if (mh.class == 0) {
            // goto LABEL_59;
        }
        if (mh.class == 0) {
            // goto LABEL_59;
        }
        v57 = env;
        NativeSupport.raw(a1, mh.class, mh.V);
        return null;
        // label LABEL_59:
        v58 = NativeSupport.exceptionOccurred();
        // goto LABEL_60;
        v58 = NativeSupport.raw(a1);
        // label LABEL_60:
        v61 = env;
        if (Pl.class == 0) {
            // label LABEL_126:
            NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        if ((NativeSupport.raw(a1, v58, Pl.class)) == 0) {
            // label LABEL_127:
            v129 = env;
            // goto LABEL_128;
        }
        if (((int)(NativeSupport.raw(35826, v249))) == 0) {
            v135 = Object.lookup();
            return null;
            v137 = new Class[3];
            v137[0] = MethodHandles.Lookup.class;
            v137[1] = String.class;
            v137[2] = MethodType.class;
            v144 = MethodType.methodType();
            return null;
            v135.findStatic();
            return null;
            v149 = new Class[3];
            v152 = env;
            NativeSupport.raw(a1, v149, 0, Object.class);
            v149[1] = Long.TYPE;
            v149[2] = Long.TYPE;
            v160 = MethodType.methodType();
            v162 = new Object[3];
            v162[0] = v135;
            v162[1] = "S";
            v162[2] = v160;
            v249 = InternalUtil.invokeMethodHandle();
            v249 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v249);
            v249 = sub_46EF4360ED20(a1, 35826, v168);
        }
        v63 = new Object[3];
        v63[0] = v58;
        v69 = Long.valueOf();
        v63[1] = v69;
        v70 = Long.valueOf();
        v63[2] = v70;
        v74 = InternalUtil.invokeSpread();
        if (v74 == 0) {
            // label LABEL_124:
            return null;
        }
        // goto LABEL_121;
    }

    // native EA: 0x46ef3adec110  (([Ljava/lang/Object;)La/CJZ;)
    // lift confidence: low
    private CJZ h(Object[] arg0) {
            byte v11;
            byte v14;
            byte v17;
            byte v21;
            byte v23;
            long v28;
            long v33;
            long v34;
            long v38;
            byte v40;
            long v46;
            long v47;
            long v50;
            long v52;
            long v58;
            long v59;
            long v63;
            long v70;
            long v73;
            long v78;
            long v93;
            long v95;
            long v100;
            long v105;
            long v110;
            long v111;
            long v115;
            byte v117;
            byte v120;
            long v125;
            long v126;
            long v129;
            long v134;
            long v135;
            long v142;
            long v143;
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
            long v191;
            long v198;
            long v203;
            long v206;
            long v214;
            long v216;
            long v222;
            long v224;
            long v231;
            long v236;
            long v239;
            long v247;
            long v249;
            long v255;
            long v257;
            long v259;
            long v266;
            long v273;
            long v274;
            long v280;
            long v283;
            long v284;
            long v290;
            long v303;
            long v304;
            long v306;

        if (arg0 == 0) {
            // goto LABEL_146;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_147;
        }
        v11 = arg0[1] instanceof Boolean;
        if (v11 == 0) {
            // goto LABEL_62;
        }
        if (arg0[1] == 0) {
            // goto LABEL_146;
        }
        v14 = arg0[1].booleanValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v17 = arg0[0] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_62;
        }
        if (arg0[0] == 0) {
            // goto LABEL_146;
        }
        arg0[0].longValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v21 = arg0[2] instanceof Boolean;
        if (v21 == 0) {
            // label LABEL_62:
            // goto LABEL_147;
        }
        if (arg0[2] == 0) {
            // label LABEL_146:
            // label LABEL_147:
            // goto LABEL_148;
        }
        v23 = arg0[2].booleanValue();
        if (((int)(NativeSupport.raw(35821, v303))) == 0) {
            v304 = Object.lookup();
            return null;
            v70 = new Class[3];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v78 = MethodType.methodType();
            v304.findStatic();
            v306 = new Class[2];
            v306[0] = Long.TYPE;
            v306[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v304;
            v95[1] = "S";
            v95[2] = v93;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 35821, v100);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        v40 = v38.booleanValue();
        if (v40 != 0) {
            // label LABEL_40:
            if (v23 == 0) {
                return null;
            }
            v46 = env;
            if (CJZ.R == 0) {
                v47 = NativeSupport.raw(a1);
                // label LABEL_46:
                v50 = env;
                if ((NativeSupport.raw(a1, v47, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(35834, v303))) == 0) {
                        v151 = Object.lookup();
                        return null;
                        v224 = new Class[3];
                        v224[0] = MethodHandles.Lookup.class;
                        v224[1] = String.class;
                        v224[2] = MethodType.class;
                        v231 = MethodType.methodType();
                        return null;
                        v151.findStatic();
                        return null;
                        v236 = new Class[3];
                        v239 = env;
                        NativeSupport.raw(a1, v236, 0, Object.class);
                        v236[1] = Long.TYPE;
                        v236[2] = Long.TYPE;
                        v247 = MethodType.methodType();
                        v249 = new Object[3];
                        v249[0] = v151;
                        v249[1] = "S";
                        v249[2] = v247;
                        v303 = InternalUtil.invokeMethodHandle();
                        v303 = InternalUtil.spreadOf();
                        v255 = NewGlobalRef(v303);
                        v303 = sub_46EF4360ED20(a1, 35834, v255);
                    }
                    v52 = new Object[3];
                    v52[0] = v47;
                    v58 = Long.valueOf();
                    v52[1] = v58;
                    v59 = Long.valueOf();
                    v52[2] = v59;
                    v63 = InternalUtil.invokeSpread();
                    if (v63 == 0) {
                        // label LABEL_59:
                        // goto LABEL_60;
                    }
                    // goto LABEL_145;
                    return null;
                }
                // label LABEL_151:
                v147 = env;
                // goto LABEL_152;
                // label LABEL_150:
                NativeSupport.raw(a1);
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, CJZ.class, CJZ.R);
            return null;
            v47 = NativeSupport.exceptionOccurred();
            // goto LABEL_46;
        }
        if (v23 == 0) {
            v125 = env;
            if (CJZ.n == 0) {
                v126 = NativeSupport.raw(a1);
                // goto LABEL_121;
            }
            NativeSupport.raw(a1, CJZ.class, CJZ.n);
            return null;
            v126 = NativeSupport.exceptionOccurred();
            // label LABEL_121:
            v50 = env;
            if (Pl.class == 0) {
                // goto LABEL_150;
            }
            if ((NativeSupport.raw(a1, v126, Pl.class)) == 0) {
                // goto LABEL_151;
            }
            if (((int)(NativeSupport.raw(35827, v303))) == 0) {
                v154 = Object.lookup();
                return null;
                v156 = new Class[3];
                v156[0] = MethodHandles.Lookup.class;
                v156[1] = String.class;
                v156[2] = MethodType.class;
                v163 = MethodType.methodType();
                return null;
                v154.findStatic();
                return null;
                v168 = new Class[3];
                v171 = env;
                NativeSupport.raw(a1, v168, 0, Object.class);
                v168[1] = Long.TYPE;
                v168[2] = Long.TYPE;
                v179 = MethodType.methodType();
                v181 = new Object[3];
                v181[0] = v154;
                v181[1] = "S";
                v181[2] = v179;
                v303 = InternalUtil.invokeMethodHandle();
                v303 = InternalUtil.spreadOf();
                v187 = NewGlobalRef(v303);
                v303 = sub_46EF4360ED20(a1, 35827, v187);
            }
            v129 = new Object[3];
            v129[0] = v126;
            // goto LABEL_137;
        }
        if (v14 == 0) {
            v134 = env;
            if (CJZ.J == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_132;
            }
            NativeSupport.raw(a1, CJZ.class, CJZ.J);
            return null;
            v135 = NativeSupport.exceptionOccurred();
            // label LABEL_132:
            v50 = env;
            if (Pl.class == 0) {
                // goto LABEL_150;
            }
            if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
                // goto LABEL_151;
            }
            if (((int)(NativeSupport.raw(35831, v303))) == 0) {
                v189 = Object.lookup();
                return null;
                v191 = new Class[3];
                v191[0] = MethodHandles.Lookup.class;
                v191[1] = String.class;
                v191[2] = MethodType.class;
                v198 = MethodType.methodType();
                return null;
                v189.findStatic();
                return null;
                v203 = new Class[3];
                v206 = env;
                NativeSupport.raw(a1, v203, 0, Object.class);
                v203[1] = Long.TYPE;
                v203[2] = Long.TYPE;
                v214 = MethodType.methodType();
                v216 = new Object[3];
                v216[0] = v189;
                v216[1] = "S";
                v216[2] = v214;
                v303 = InternalUtil.invokeMethodHandle();
                v303 = InternalUtil.spreadOf();
                v222 = NewGlobalRef(v303);
                v303 = sub_46EF4360ED20(a1, 35831, v222);
            }
            v129 = new Object[3];
            v129[0] = v135;
            // label LABEL_137:
            v142 = Long.valueOf();
            v129[1] = v142;
            v143 = Long.valueOf();
            v129[2] = v143;
            v63 = InternalUtil.invokeSpread();
            if (v63 != 0) {
                // label LABEL_145:
                v147 = env;
                // label LABEL_152:
                NativeSupport.raw(a1, v63);
                return null;
            }
            // goto LABEL_146;
        }
        if (((int)(NativeSupport.raw(35833, v303))) == 0) {
            v257 = Object.lookup();
            return null;
            v259 = new Class[3];
            v259[0] = MethodHandles.Lookup.class;
            v259[1] = String.class;
            v259[2] = MethodType.class;
            v266 = MethodType.methodType();
            return null;
            v257.findStatic();
            v273 = new Class[3];
            v274 = env;
            NativeSupport.raw(a1, v273, 0, Object.class);
            v280 = GetStaticObjectField(Long.class);
            v273[1] = v280;
            v273[2] = Long.TYPE;
            v283 = MethodType.methodType();
            v284 = new Object[3];
            v284[0] = v257;
            v284[1] = "\u00f6";
            v284[2] = v283;
            v303 = InternalUtil.invokeMethodHandle();
            v303 = InternalUtil.spreadOf();
            v290 = NewGlobalRef(v303);
            v303 = sub_46EF4360ED20(a1, 35833, v290);
        }
        v105 = new Object[3];
        v105[0] = self.o;
        v110 = Long.valueOf();
        v105[1] = v110;
        v111 = Long.valueOf();
        v105[2] = v111;
        v115 = InternalUtil.invokeSpread();
        v117 = v115 instanceof Boolean;
        if (v117 == 0) {
            // label LABEL_60:
            // label LABEL_148:
            return null;
        }
        if (v115 == 0) {
            // goto LABEL_59;
        }
        v120 = v115.booleanValue();
        // goto LABEL_40;
    }

    // native EA: 0x46ef3adef470  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean A(Object[] arg0) {
            byte v11;
            byte v14;
            byte v17;
            long v23;
            long v28;
            long v29;
            long v33;
            byte v35;
            long v37;
            long v38;
            long v40;
            long v42;
            long v48;
            long v49;
            long v53;
            long v57;
            long v60;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v94;
            long v99;
            long v100;
            long v104;
            long v107;
            long v110;
            long v112;
            long v115;
            long v119;
            long v121;
            long v128;
            long v134;
            long v138;
            long v140;
            long v146;
            long v203;
            long v205;
            long v212;
            long v220;
            long v223;
            long v232;
            long v234;
            long v240;
            long v250;
            long v252;

        if (arg0 == 0) {
            // goto LABEL_148;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_149;
        }
        v11 = arg0[1] instanceof Boolean;
        if (v11 == 0) {
            // goto LABEL_53;
        }
        if (arg0[1] == 0) {
            // label LABEL_148:
            // label LABEL_149:
            return false;
        }
        v14 = arg0[1].booleanValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v17 = arg0[0] instanceof Long;
        if (v17 == 0) {
            // label LABEL_53:
            // goto LABEL_149;
        }
        if (arg0[0] == 0) {
            // goto LABEL_148;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(35828, v250))) == 0) {
            v252 = Object.lookup();
            return false;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v252.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v252;
            v83[1] = "S";
            v83[2] = v81;
            v250 = InternalUtil.invokeMethodHandle();
            v250 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v250);
            v250 = sub_46EF4360ED20(a1, 35828, v89);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33.booleanValue();
        if (v14 != 0) {
            if (self == 0) {
                v37 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_133;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
            }
            if (hw.class == 0) {
                // goto LABEL_100;
            }
            v37 = env;
            v38 = NativeSupport.raw(a1, self, self.I);
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (((int)(NativeSupport.raw(35832, v250))) != 0) {
                // goto LABEL_39;
            }
            // label LABEL_100:
            v107 = NativeSupport.exceptionOccurred();
            // goto LABEL_134;
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v112 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            // label LABEL_212:
            v107 = NativeSupport.raw(a1);
            // goto LABEL_134;
            NativeSupport.raw(a1, v112, 2, v115);
            if (methodType == 0) {
                // goto LABEL_100;
            }
            v119 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            // goto LABEL_100;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_100;
            }
            v121 = env;
            NativeSupport.raw(a1, "f");
            v110.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            if (Boolean.class == 0) {
                // goto LABEL_100;
            }
            v37 = env;
            v252 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_212;
            }
            v128 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_212;
            }
            NativeSupport.raw(a1, v128, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_100;
            }
            v37 = env;
            v134 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v128[1] = v134;
            v128[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_100;
            }
            v138 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_100;
            }
            v40 = env;
            v140 = NativeSupport.raw(a1, 3, Object.class, 0, v128, v119);
            v140[0] = v110;
            v140[1] = "\u00f6";
            v140[2] = v138;
            v250 = InternalUtil.invokeMethodHandle();
            v250 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v250);
            v250 = sub_46EF4360ED20(a1, 35832, v146);
            // label LABEL_39:
            v40 = env;
            v42 = NativeSupport.raw(a1, 3, Object.class, 0);
            v42[0] = v38;
            v48 = Long.valueOf();
            v42[1] = v48;
            v49 = Long.valueOf();
            v42[2] = v49;
            v53 = InternalUtil.invokeSpread();
            v53.booleanValue();
            return false;
            // goto LABEL_100;
            // goto LABEL_212;
            // goto LABEL_100;
            // goto LABEL_212;
            // label LABEL_133:
            v107 = NativeSupport.raw(a1);
            // goto LABEL_134;
        }
        if (((int)(NativeSupport.raw(35837, v250))) == 0) {
            v203 = Object.lookup();
            return false;
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v212 = MethodType.methodType();
            return false;
            v203.findStatic();
            v220 = new Class[3];
            v223 = env;
            NativeSupport.raw(a1, v220, 0, Object.class);
            v220[1] = Long.TYPE;
            v220[2] = Long.TYPE;
            v232 = MethodType.methodType();
            v234 = new Object[3];
            v234[0] = v203;
            v234[1] = "\u00f6";
            v234[2] = v232;
            v250 = InternalUtil.invokeMethodHandle();
            v250 = InternalUtil.spreadOf();
            v240 = NewGlobalRef(v250);
            v250 = sub_46EF4360ED20(a1, 35837, v240);
        }
        v94 = new Object[3];
        v94[0] = self.G;
        v99 = Long.valueOf();
        v94[1] = v99;
        v100 = Long.valueOf();
        v94[2] = v100;
        v104 = InternalUtil.invokeSpread();
        v104.booleanValue();
    }

    // native EA: 0x46ef3adf1df0  (([Ljava/lang/Object;)La/CPu;)
    // lift confidence: low
    private CPu G(Object[] arg0) {
            byte v8;
            byte v15;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            byte v37;
            int v41;
            long v44;
            long v45;
            long v51;
            long v52;
            long v53;
            long v58;
            long v60;
            long v63;
            long v68;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            byte v109;
            long v114;
            long v115;
            long v118;
            long v120;
            long v121;
            long v127;
            long v128;
            long v132;
            long v134;
            long v135;
            long v137;
            long v138;
            long v142;
            long v147;
            long v148;
            long v152;
            long v154;
            long v155;
            long v159;
            long v164;
            long v165;
            long v169;
            long v171;
            long v173;
            long v180;
            long v185;
            long v194;
            long v196;
            long v202;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v235;
            long v237;
            long v244;
            long v246;
            long v252;
            long v253;
            long v258;
            long v260;
            long v263;
            long v265;
            long v271;
            long v274;
            long v279;
            long v280;
            long v284;
            long v285;
            long v288;
            long v290;
            long v297;
            long v302;
            long v311;
            long v313;
            long v319;
            long v321;
            long v322;
            long v324;
            long v327;
            long v329;
            long v336;
            long v338;
            long v343;
            long v349;
            long v352;
            long v355;
            long v361;
            long v365;
            long v366;
            long v373;
            long v375;
            long v381;
            long v383;
            long v384;
            long v389;
            long v392;
            long v394;
            long v400;
            long v408;
            long v415;
            long v417;
            long v419;
            long v421;
            long v422;
            long v428;
            long v429;
            long v433;
            int v436;
            long v444;
            long v445;
            long v447;
            long v454;
            long v456;
            long v462;
            long v464;
            long v470;
            long v473;
            long v475;
            long v481;
            long v485;
            long v490;
            long v491;
            long v495;
            long v497;
            long v499;
            long v506;
            long v511;
            long v520;
            long v522;
            long v528;
            long v532;
            long v534;
            long v541;
            long v546;
            long v555;
            long v557;
            long v563;
            long v567;
            long v570;
            long v578;
            long v579;
            long v580;
            long v581;
            long v583;
            long v585;

        v580.m256i_i64[0] = arg0;
        v580.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_441;
        }
        if (arg0.length <= 0) {
            // goto LABEL_63;
        }
        v580.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_64;
        }
        if (v580.m256i_i64[0] == 0) {
            // goto LABEL_441;
        }
        v580.m256i_i64[0] = v580.m256i_i64[0].longValue();
        v580.m256i_i64[0] = arg0;
        v580.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_441;
        }
        if ((v580.m256i_i32[2] >= arg0.length) || (v580.m256i_i32[2] < 0)) {
            // goto LABEL_63;
        }
        v580.m256i_i64[0] = arg0[length];
        v15 = v580.m256i_i64[0] instanceof Boolean;
        if (v15 == 0) {
            // label LABEL_64:
            // label LABEL_65:
            // goto LABEL_442;
        }
        if (v580.m256i_i64[0] == 0) {
            // label LABEL_441:
            // label LABEL_442:
            return null;
        }
        v580.m256i_i32[0] = (int)(v580.m256i_i64[0].booleanValue());
        v21 = hw.cb ^ v580.m256i_i64[0];
        v580.m256i_i64[1] = 0xE2B6235D151;
        v580.m256i_i64[0] = v21;
        if (((int)(NativeSupport.raw(35835, v578))) == 0) {
            v58 = Object.lookup();
            return null;
            v60 = new Class[3];
            v63 = env;
            NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v68 = MethodType.methodType();
            v58.findStatic();
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v58;
            v86[1] = "S";
            v86[2] = v84;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 35835, v92);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v579 = (int)(v33.booleanValue());
        v580.m256i_i64[0] = arg0;
        v580.m256i_i32[2] = 2;
        if ((v580.m256i_i32[2] >= arg0.length) || (v580.m256i_i32[2] < 0)) {
            // label LABEL_63:
            // goto LABEL_442;
        }
        v580.m256i_i64[0] = arg0[length];
        v37 = v580.m256i_i64[0] instanceof Supplier;
        if (v37 == 0) {
            // goto LABEL_64;
        }
        if (v580.m256i_i64[0] == 0) {
            // goto LABEL_441;
        }
        v580.m256i_i64[0] = v580.m256i_i64[0].get();
        if ((v580.m256i_i64[0] instanceof yW) == 0) {
            // goto LABEL_65;
        }
        if (v580.m256i_i64[0] == 0) {
            return null;
        }
        *v580.m256i_i8 = (long)v21;
        if (v21 <= 0) {
            v41 = -(v21 != 0);
        }
        v580.m256i_i32[0] = v41;
        if ((v21 <= 0) || (v580.m256i_i32[0] = v579, ((int)v579) != 0)) {
            if (v580.m256i_i32[0] != 0) {
                // goto LABEL_49;
            }
            // label LABEL_118:
            if (v580.m256i_i64[0] != 0) {
                v579 = v580.m256i_i64[0].I();
                return null;
            } else {
                v154 = env;
                if (NullPointerException.class == 0) {
                    v155 = NativeSupport.raw(a1);
                    // goto LABEL_166;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v155 = NativeSupport.exceptionOccurred();
            // label LABEL_166:
            v118 = env;
            if (Pl.class == 0) {
                // goto LABEL_553;
            }
            if ((NativeSupport.raw(a1, v155, Pl.class)) != 0) {
                v580.m256i_i64[0] = 0x6DD0EA478C77D68A;
                v580.m256i_i64[1] = v21;
                if (((int)(NativeSupport.raw(35850, v578))) == 0) {
                    v171 = Object.lookup();
                    return null;
                    v173 = new Class[3];
                    v173[0] = MethodHandles.Lookup.class;
                    v173[1] = String.class;
                    v173[2] = MethodType.class;
                    v180 = MethodType.methodType();
                    return null;
                    v171.findStatic();
                    return null;
                    v185 = new Class[3];
                    v185[0] = Object.class;
                    v185[1] = Long.TYPE;
                    v185[2] = Long.TYPE;
                    v194 = MethodType.methodType();
                    v196 = new Object[3];
                    v196[0] = v171;
                    v196[1] = "S";
                    v196[2] = v194;
                    v578 = InternalUtil.invokeMethodHandle();
                    v578 = InternalUtil.spreadOf();
                    v202 = NewGlobalRef(v578);
                    v578 = sub_46EF4360ED20(a1, 35850, v202);
                }
                v159 = new Object[3];
                v159[0] = v155;
                // label LABEL_171:
                v164 = Long.valueOf();
                v159[1] = v164;
                v165 = Long.valueOf();
                v159[2] = v165;
                v169 = InternalUtil.invokeSpread();
                // goto LABEL_275;
            }
            // goto LABEL_554;
        }
        if (v580.m256i_i32[0] == 0) {
            // goto LABEL_118;
        }
        v580.m256i_i64[0] = 0;
        v580.m256i_i64[1] = v21;
        if (self == 0) {
            v137 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_404;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
        }
        if (hw.class == 0) {
            // goto LABEL_149;
        }
        if (self.L == 0) {
            // goto LABEL_149;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v580.m256i_i64[0] = 0x6DDE754AACC7A82A;
        v580.m256i_i64[1] = v21;
        if (((int)(NativeSupport.raw(35845, v578))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_149;
            }
            if (lookup == 0) {
                // goto LABEL_149;
            }
            v327 = Object.lookup();
            // goto LABEL_149;
            v95 = env;
            if (Class.class == 0) {
                // goto LABEL_346;
            }
            v329 = NativeSupport.raw(a1, 3, Class.class, 0);
            v95 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v329, 0, MethodHandles.Lookup.class);
            v95 = env;
            if (String.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v329, 1, String.class);
            v95 = env;
            if (MethodType.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v329, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_149;
            }
            v336 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
            // goto LABEL_149;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_149;
            }
            v338 = env;
            if (self.findStatic == 0) {
                v138 = NativeSupport.raw(a1);
                // goto LABEL_150;
            }
            v570 = NativeSupport.raw(a1, "f");
            v585 = v327.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
            if (Object.class == 0) {
                // goto LABEL_149;
            }
            v95 = env;
            if (Class.class == 0) {
                // goto LABEL_346;
            }
            v343 = NativeSupport.raw(a1, 3, Class.class, 0, v570, v336, MethodHandles.Lookup.class, v578);
            v343[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_149;
            }
            v137 = env;
            if (Long.TYPE == 0) {
                // label LABEL_404:
                v138 = NativeSupport.raw(a1);
                // goto LABEL_150;
            }
            v349 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v343[1] = v349;
            v343[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_149;
            }
            v352 = MethodType.methodType();
            v95 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_347:
                v138 = NativeSupport.raw(a1);
                // goto LABEL_150;
            }
            v355 = NativeSupport.raw(a1, 3, Object.class, 0, v343);
            v355[0] = v327;
            v355[1] = "\u00f6";
            v355[2] = v352;
            if (InternalUtil.class == 0) {
                // goto LABEL_149;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_149;
            }
            v578 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_149;
            }
            v578 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_149;
            }
            v361 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 35845, v361);
        }
        v95 = env;
        if (Object.class == 0) {
            // label LABEL_346:
            // goto LABEL_347;
        }
        v96 = NativeSupport.raw(a1, 3, Object.class, 0);
        v96[0] = self.L;
        if (Long.class == 0) {
            // goto LABEL_149;
        }
        if (Long.class == 0) {
            // goto LABEL_149;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_149;
        }
        v102 = Long.valueOf();
        v96[1] = v102;
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        v103 = Long.valueOf();
        v96[2] = v103;
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_149;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_149;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_149;
        }
        v107 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (Boolean.class == 0) {
            // goto LABEL_149;
        }
        v109 = v107 instanceof Boolean;
        if (v109 == 0) {
            // goto LABEL_402;
        }
        if (Boolean.class == 0) {
            // goto LABEL_149;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_149;
        }
        if (v107 == 0) {
            // label LABEL_402:
            v137 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_149;
            // goto LABEL_404;
        }
        v579 = (int)(v107.booleanValue());
        if (NativeSupport.hasException()) {
            // label LABEL_149:
            v138 = NativeSupport.exceptionOccurred();
            // label LABEL_150:
            v118 = env;
            if (Pl.class == 0) {
                // goto LABEL_553;
            }
            if ((NativeSupport.raw(a1, v138, Pl.class)) != 0) {
                v580.m256i_i64[0] = 0x6DD0EA478C77D68A;
                v580.m256i_i64[1] = v21;
                if (((int)(NativeSupport.raw(35848, v578))) == 0) {
                    v204 = Object.lookup();
                    return null;
                    v206 = new Class[3];
                    v206[0] = MethodHandles.Lookup.class;
                    v206[1] = String.class;
                    v206[2] = MethodType.class;
                    v213 = MethodType.methodType();
                    return null;
                    v204.findStatic();
                    return null;
                    v218 = new Class[3];
                    v218[0] = Object.class;
                    v218[1] = Long.TYPE;
                    v218[2] = Long.TYPE;
                    v227 = MethodType.methodType();
                    v229 = new Object[3];
                    v229[0] = v204;
                    v229[1] = "S";
                    v229[2] = v227;
                    v578 = InternalUtil.invokeMethodHandle();
                    v578 = InternalUtil.spreadOf();
                    v235 = NewGlobalRef(v578);
                    v578 = sub_46EF4360ED20(a1, 35848, v235);
                }
                v142 = new Object[3];
                v142[0] = v138;
                v147 = Long.valueOf();
                v142[1] = v147;
                v148 = Long.valueOf();
                v142[2] = v148;
                v152 = InternalUtil.invokeSpread();
                // goto LABEL_275;
            }
            // label LABEL_554:
            v285 = env;
            // goto LABEL_555;
        }
        if (((int)v152) == 0) {
            // goto LABEL_118;
        }
        // label LABEL_49:
        if (self == 0) {
            v114 = env;
            if (NullPointerException.class == 0) {
                v115 = NativeSupport.raw(a1);
                // label LABEL_126:
                v118 = env;
                if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                    // goto LABEL_554;
                }
                // goto LABEL_128;
                // label LABEL_553:
                NativeSupport.raw(a1);
                // goto LABEL_554;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_125;
            }
        }
        // label LABEL_125:
        v115 = NativeSupport.exceptionOccurred();
        // goto LABEL_126;
        if ((v21 <= 0) || (v579 != 0)) {
            // goto LABEL_414;
        }
        v580.m256i_i64[0] = 0x6DDB695D25DA0C22;
        v580.m256i_i64[1] = v21;
        if (((int)(NativeSupport.raw(35852, v578))) != 0) {
            // goto LABEL_56;
        }
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        if (lookup == 0) {
            // goto LABEL_308;
        }
        v321 = Object.lookup();
        // goto LABEL_308;
        v365 = env;
        if (Class.class == 0) {
            // goto LABEL_374;
        }
        v366 = NativeSupport.raw(a1, 3, Class.class, 0);
        v365 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_374;
        }
        NativeSupport.raw(a1, v366, 0, MethodHandles.Lookup.class);
        v365 = env;
        if (String.class == 0) {
            // goto LABEL_374;
        }
        NativeSupport.raw(a1, v366, 1, String.class);
        v365 = env;
        if (MethodType.class == 0) {
            // goto LABEL_374;
        }
        NativeSupport.raw(a1, v366, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_308;
        }
        v373 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        // goto LABEL_308;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_308;
        }
        v375 = env;
        if (self.findStatic == 0) {
            v322 = NativeSupport.raw(a1);
            // goto LABEL_309;
        }
        NativeSupport.raw(a1, "f");
        v583 = v321.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        if (Boolean.class == 0) {
            // goto LABEL_308;
        }
        v381 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_399:
            v322 = NativeSupport.raw(a1);
            // label LABEL_309:
            v324 = env;
            if (Pl.class == 0) {
                // goto LABEL_344;
            }
            if ((NativeSupport.raw(a1, v322, Pl.class)) == 0) {
                if ((v322 instanceof Pl) != 0) {
                    // goto LABEL_264;
                }
                // goto LABEL_554;
            }
            // label LABEL_128:
            v580.m256i_i64[0] = 0x6DD0EA478C77D68A;
            v580.m256i_i64[1] = v21;
            if (((int)(NativeSupport.raw(35856, v578))) != 0) {
                // goto LABEL_129;
            }
            if (Object.class == 0) {
                // goto LABEL_145;
            }
            if (lookup == 0) {
                // goto LABEL_145;
            }
            v134 = Object.lookup();
            // goto LABEL_145;
            v120 = env;
            if (Class.class == 0) {
                // goto LABEL_261;
            }
            v237 = NativeSupport.raw(a1, 3, Class.class, 0);
            v120 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
            v120 = env;
            if (String.class == 0) {
                // goto LABEL_261;
            }
            NativeSupport.raw(a1, v237, 1, String.class);
            v120 = env;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            NativeSupport.raw(a1, v237, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_145;
            }
            v244 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            // goto LABEL_145;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_145;
            }
            v246 = env;
            if (self.findStatic == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_262;
            }
            v567 = NativeSupport.raw(a1, "f");
            v134.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v252 = env;
            v253 = NativeSupport.raw(a1, 3, Class.class, 0, v567, v244, MethodHandles.Lookup.class);
            v252 = env;
            NativeSupport.raw(a1, v253, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_260;
            }
            v258 = env;
            if (Long.TYPE == 0) {
                v271 = NativeSupport.raw(a1);
                // goto LABEL_392;
            }
            v260 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v253[1] = v260;
            v253[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_260;
            }
            v263 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            v252 = env;
            v265 = NativeSupport.raw(a1, 3, Object.class, 0, v253);
            v265[0] = v134;
            v265[1] = "S";
            v265[2] = v263;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v415 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 35856, v415);
            // label LABEL_129:
            v120 = env;
            v121 = NativeSupport.raw(a1, 3, Object.class, 0);
            v121[0] = v322;
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_145;
            }
            v127 = Long.valueOf();
            v121[1] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            v128 = Long.valueOf();
            v121[2] = v128;
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_145;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_145;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_145;
            }
            v132 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
            if (v132 == 0) {
                // goto LABEL_389;
            }
            Throw();
            // label LABEL_145:
            v135 = NativeSupport.exceptionOccurred();
            // goto LABEL_262;
            // label LABEL_261:
            v135 = NativeSupport.raw(a1);
            // goto LABEL_262;
            // label LABEL_260:
            v271 = NativeSupport.exceptionOccurred();
            // label LABEL_392:
            if ((v271 instanceof Pl) == 0) {
                v285 = env;
                // goto LABEL_555;
            }
            // goto LABEL_265;
            v271 = NativeSupport.raw(a1);
            // goto LABEL_392;
            NativeSupport.exceptionOccurred();
            // label LABEL_345:
            // goto LABEL_554;
        }
        v585 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v365 = env;
        // label LABEL_374:
        v322 = NativeSupport.raw(a1);
        // goto LABEL_309;
        NativeSupport.raw(a1, v383, 0, v384);
        if (Long.class == 0) {
            // label LABEL_308:
            v322 = NativeSupport.exceptionOccurred();
            // goto LABEL_309;
        }
        v381 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_399;
        }
        v389 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v383[1] = v389;
        v383[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_308;
        }
        v392 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_308;
        }
        v365 = env;
        if (Object.class == 0) {
            // goto LABEL_374;
        }
        v394 = NativeSupport.raw(a1, 3, Object.class, 0, v383, v373);
        v394[0] = v321;
        v394[1] = "\u00f6";
        v394[2] = v392;
        if (InternalUtil.class == 0) {
            // goto LABEL_308;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_62;
        }
        v578 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_62;
        }
        v578 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        v400 = NewGlobalRef(v578);
        v578 = sub_46EF4360ED20(a1, 35852, v400);
        // label LABEL_56:
        v44 = env;
        if (Object.class == 0) {
            v53 = NativeSupport.raw(a1);
            // label LABEL_340:
            v324 = env;
            if ((NativeSupport.raw(a1, v53, Pl.class)) == 0) {
                if ((v53 instanceof Pl) != 0) {
                    // goto LABEL_264;
                }
                // goto LABEL_554;
            }
            // goto LABEL_128;
            // label LABEL_344:
            NativeSupport.raw(a1);
            // goto LABEL_345;
        }
        v45 = NativeSupport.raw(a1, 3, Object.class, 0);
        v45[0] = v271;
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_62;
        }
        v51 = Long.valueOf();
        v45[1] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        v52 = Long.valueOf();
        v45[2] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        // label LABEL_62:
        v53 = NativeSupport.exceptionOccurred();
        // goto LABEL_340;
        if (((int)v271) == 0) {
            v580.m256i_i32[0] = 0;
            // goto LABEL_559;
            v417 = env;
            if (NullPointerException.class == 0) {
                v419 = NativeSupport.raw(a1);
                // goto LABEL_519;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_559:
            // label LABEL_414:
            v580.m256i_i64[0] = 0x6DDB695D25DA0C22;
            v580.m256i_i64[1] = v21;
            if (((int)(NativeSupport.raw(35869, v578))) != 0) {
                // goto LABEL_415;
            }
            v444 = Object.lookup();
            v421 = env;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v447 = NativeSupport.raw(a1, 3, Class.class, 0);
            v421 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, v447, 0, MethodHandles.Lookup.class);
            v421 = env;
            if (String.class == 0) {
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, v447, 1, String.class);
            v421 = env;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, v447, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_448;
            }
            v454 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            // goto LABEL_448;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_448;
            }
            v456 = env;
            if (self.findStatic == 0) {
                v445 = NativeSupport.raw(a1);
                // goto LABEL_476;
            }
            NativeSupport.raw(a1, "f");
            v444.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_448;
            }
            if (Boolean.class == 0) {
                // goto LABEL_448;
            }
            v462 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_556;
            }
            v583 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v421 = env;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v464 = NativeSupport.raw(a1, 3, Class.class, 0);
            v421 = env;
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, v464, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_448;
            }
            v462 = env;
            if (Long.TYPE == 0) {
                // label LABEL_556:
                v445 = NativeSupport.raw(a1);
                // goto LABEL_476;
            }
            v470 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v464[1] = v470;
            v464[2] = Long.TYPE;
            v473 = MethodType.methodType();
            v421 = env;
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            v475 = NativeSupport.raw(a1, 3, Object.class, 0, v464, v454);
            v475[0] = v444;
            v475[1] = "\u00f6";
            v475[2] = v473;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v481 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 35869, v481);
            // label LABEL_415:
            v421 = env;
            v422 = NativeSupport.raw(a1, 3, Object.class, 0);
            v422[0] = self.z;
            v428 = Long.valueOf();
            v422[1] = v428;
            v429 = Long.valueOf();
            v422[2] = v429;
            v433 = InternalUtil.invokeSpread();
            v579 = (int)(v433.booleanValue());
            if (((int)v579) == 0) {
                return null;
            }
            v580.m256i_i64[0] = v21 ^ 0xE2B6235D151;
            v580.m256i_i64[1] = v580.m256i_i64[0];
            v580.m256i_i32[4] = 2;
            v580.m256i_i64[2] = new Object[v580.m256i_u32[4]];
            if (v580.m256i_i64[2] == 0) {
                return null;
            }
            *(v580.m256i_u64[2]) = *(v580.m256i_u64[1]);
            v436 = *(v580.m256i_u64[2]);
            v580.m256i_i64[1] = v580.m256i_i64[3];
            v580.m256i_i64[2] = v580.m256i_i64[3];
            v581 = 1;
            v580.m256i_i64[3] = v581;
            if (v580.m256i_i64[1] != 0) {
                *((v436) + 1)[0] = /*value unresolved*/ null;
                *(v580.m256i_u64[1]) = *v580.m256i_i8;
                v580.m256i_i64[0] = v580.m256i_i64[2];
                *(v580.m256i_u64[2]) = *(v580.m256i_u64[1]);
                v580.m256i_i64[1] = v580.m256i_i64[3];
                v580.m256i_i64[2] = Long.valueOf(v580.m256i_u64[2]);
                v580.m256i_i32[6] = 0;
                v580.m256i_i64[2] = v580.m256i_i64[3];
                v580.m256i_i64[3] = v580.m256i_i64[2];
                v580.m256i_i64[1][0] = /*value unresolved*/ null;
                v579 = self.F(v580);
                return null;
            }
            // goto LABEL_441;
            // goto LABEL_448;
            // label LABEL_475:
            v445 = NativeSupport.raw(a1);
            // goto LABEL_476;
            // label LABEL_448:
            v445 = NativeSupport.exceptionOccurred();
            // label LABEL_476:
            v118 = env;
            if (Pl.class == 0) {
                // goto LABEL_553;
            }
            if ((NativeSupport.raw(a1, v445, Pl.class)) == 0) {
                // goto LABEL_554;
            }
            v580.m256i_i64[0] = 0x6DD0EA478C77D68A;
            v580.m256i_i64[1] = v21;
            if (((int)(NativeSupport.raw(35871, v578))) == 0) {
                v497 = Object.lookup();
                return null;
                v499 = new Class[3];
                v499[0] = MethodHandles.Lookup.class;
                v499[1] = String.class;
                v499[2] = MethodType.class;
                v506 = MethodType.methodType();
                return null;
                v497.findStatic();
                return null;
                v511 = new Class[3];
                v511[0] = Object.class;
                v511[1] = Long.TYPE;
                v511[2] = Long.TYPE;
                v520 = MethodType.methodType();
                v522 = new Object[3];
                v522[0] = v497;
                v522[1] = "S";
                v522[2] = v520;
                v578 = InternalUtil.invokeMethodHandle();
                v578 = InternalUtil.spreadOf();
                v528 = NewGlobalRef(v578);
                v578 = sub_46EF4360ED20(a1, 35871, v528);
            }
            v485 = new Object[3];
            v485[0] = v445;
            v490 = Long.valueOf();
            v485[1] = v490;
            v491 = Long.valueOf();
            v485[2] = v491;
            v495 = InternalUtil.invokeSpread();
            // label LABEL_275:
            if (v495 != 0) {
                v285 = env;
                // label LABEL_555:
                NativeSupport.raw(a1);
                return null;
            }
            // goto LABEL_441;
            v419 = NativeSupport.exceptionOccurred();
            // label LABEL_519:
            v118 = env;
            if (Pl.class == 0) {
                // goto LABEL_553;
            }
            if ((NativeSupport.raw(a1, v419, Pl.class)) == 0) {
                // goto LABEL_554;
            }
            v580.m256i_i64[0] = 0x6DD0EA478C77D68A;
            v580.m256i_i64[1] = v21;
            if (((int)(NativeSupport.raw(35866, v578))) == 0) {
                v532 = Object.lookup();
                return null;
                v534 = new Class[3];
                v534[0] = MethodHandles.Lookup.class;
                v534[1] = String.class;
                v534[2] = MethodType.class;
                v541 = MethodType.methodType();
                return null;
                v532.findStatic();
                return null;
                v546 = new Class[3];
                v546[0] = Object.class;
                v546[1] = Long.TYPE;
                v546[2] = Long.TYPE;
                v555 = MethodType.methodType();
                v557 = new Object[3];
                v557[0] = v532;
                v557[1] = "S";
                v557[2] = v555;
                v578 = InternalUtil.invokeMethodHandle();
                v578 = InternalUtil.spreadOf();
                v563 = NewGlobalRef(v578);
                v578 = sub_46EF4360ED20(a1, 35866, v563);
            }
            v159 = new Object[3];
            v159[0] = v419;
            // goto LABEL_171;
        }
        if (yW.class == 0) {
            // goto LABEL_145;
        }
        if (self.I == 0) {
            // goto LABEL_145;
        }
        if (v580.m256i_i64[0] != 0) {
            v579 = v580.m256i_i64[0].I();
            return null;
            // goto LABEL_145;
        }
        // label LABEL_389:
        v408 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_145;
        v135 = NativeSupport.raw(a1);
        // label LABEL_262:
        v118 = env;
        if (Pl.class == 0) {
            // goto LABEL_553;
        }
        if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
            // goto LABEL_554;
        }
        // label LABEL_264:
        // label LABEL_265:
        v580.m256i_i64[0] = 0x6DD0EA478C77D68A;
        v580.m256i_i64[1] = v21;
        if (((int)(NativeSupport.raw(35862, v578))) == 0) {
            v288 = Object.lookup();
            return null;
            v290 = new Class[3];
            v290[0] = MethodHandles.Lookup.class;
            v290[1] = String.class;
            v290[2] = MethodType.class;
            v297 = MethodType.methodType();
            return null;
            v288.findStatic();
            return null;
            v302 = new Class[3];
            v302[0] = Object.class;
            v302[1] = Long.TYPE;
            v302[2] = Long.TYPE;
            v311 = MethodType.methodType();
            v313 = new Object[3];
            v313[0] = v288;
            v313[1] = "S";
            v313[2] = v311;
            v578 = InternalUtil.invokeMethodHandle();
            v578 = InternalUtil.spreadOf();
            v319 = NewGlobalRef(v578);
            v578 = sub_46EF4360ED20(a1, 35862, v319);
        }
        v274 = new Object[3];
        v274[0] = v135;
        v279 = Long.valueOf();
        v274[1] = v279;
        v280 = Long.valueOf();
        v274[2] = v280;
        v284 = InternalUtil.invokeSpread();
        // goto LABEL_275;
    }

    // native EA: 0x46ef3adf8710  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean n(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x267, ExceptionClear x38, ExceptionOccurred x70, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x5, GetStaticLongField x1, GetStaticObjectField x55, IsInstanceOf x38, IsSameObject x1, NewGlobalRef x25, NewObjectArray x99, NewStringUTF x50, SetObjectArrayElement x285, Throw x4, ThrowNew x13
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3ae07b90  (([Ljava/lang/Object;)La/CPu;)
    // lift confidence: low
    private CPu F(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, ExceptionCheck x154, ExceptionClear x129, ExceptionOccurred x140, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x33, IsInstanceOf x127, IsSameObject x1, NewGlobalRef x15, NewObjectArray x60, NewStringUTF x30, SetObjectArrayElement x172, Throw x4, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    private static boolean lambda$sourceSlotMatches$1(long arg0, int arg1, char arg2, C01 arg3) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static boolean lambda$sourceSlotMatches$0(long arg0, int arg1, C0y arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3ae132b0  (()Z)
    // lift confidence: medium
    private static boolean lambda$keepMovementPausedForNextSilentAction$0() {
        return false;
    }

    // native EA: 0x46ef3ae132c0  ((Ljava/util/function/Consumer;La/IR;)V)
    // lift confidence: medium
    private void lambda$submitInventorySwap$4(Consumer arg0, IR arg1) {
        self.X();
        arg0.accept(arg1);
        return;
        // goto LABEL_9;
    }

    // native EA: 0x46ef3ae13430  ((ZLjava/util/function/Supplier;JLjava/util/concurrent/atomic/AtomicBoolean;)La/CPu;)
    // lift confidence: low
    private CPu lambda$submitInventorySwap$3(boolean arg0, Supplier arg1, long arg2, AtomicBoolean arg3) {
            long v13;
            long v15;
            long v20;
            long v21;
            long v25;
            long v33;
            long v37;
            long v41;
            long v44;
            long v50;
            long v52;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v81;
            long v83;
            long v88;
            long v89;
            long v93;
            long v94;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v129;
            long v134;
            long v135;
            long v136;
            long v138;

        v13 = hw.cb ^ arg2;
        if (((int)(NativeSupport.raw(35876, v134))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v50 = env;
            NativeSupport.raw(a1, v44, 2, MethodType.class);
            v52 = MethodType.methodType();
            v41.findStatic();
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v41;
            v69[1] = "S";
            v69[2] = v67;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 35876, v75);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v135 = (int)(v25.booleanValue());
        return null;
        v138 = 2;
        if (arg1 == 0) {
            // goto LABEL_85;
        }
        arg1[0] = /*value unresolved*/ null;
        v33 = Boolean.valueOf(arg0);
        if (arg0 == 0) {
            // goto LABEL_85;
        }
        arg0[0] = /*value unresolved*/ null;
        v37 = Long.valueOf(v13 ^ 0x6504F6B4BFFF);
        // [invalid target] v13 ^ 0x6504F6B4BFFF[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_85;
        }
        v136 = self.G(v13 ^ 0x6504F6B4BFFF);
        v136 = 1;
        if (arg3 != 0) {
            arg3.set(v136);
            return null;
        } else {
            v77 = env;
            if (NullPointerException.class == 0) {
                v78 = NativeSupport.raw(a1);
                // label LABEL_71:
                v81 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v78, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(35884, v134))) == 0) {
                            v98 = Object.lookup();
                            return null;
                            v100 = new Class[3];
                            v100[0] = MethodHandles.Lookup.class;
                            v100[1] = String.class;
                            v100[2] = MethodType.class;
                            v107 = MethodType.methodType();
                            return null;
                            v98.findStatic();
                            return null;
                            v112 = new Class[3];
                            v112[0] = Object.class;
                            v112[1] = Long.TYPE;
                            v112[2] = Long.TYPE;
                            v121 = MethodType.methodType();
                            v123 = new Object[3];
                            v123[0] = v98;
                            v123[1] = "S";
                            v123[2] = v121;
                            v134 = InternalUtil.invokeMethodHandle();
                            v134 = InternalUtil.spreadOf();
                            v129 = NewGlobalRef(v134);
                            v134 = sub_46EF4360ED20(a1, 35884, v129);
                        }
                        v83 = new Object[3];
                        v83[0] = v78;
                        v88 = Long.valueOf();
                        v83[1] = v88;
                        v89 = Long.valueOf();
                        v83[2] = v89;
                        v93 = InternalUtil.invokeSpread();
                        if (v93 != 0) {
                            v94 = env;
                            // label LABEL_89:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_85:
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v94 = env;
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v78 = NativeSupport.exceptionOccurred();
        // goto LABEL_71;
    }

    // native EA: 0x46ef3ae14bc0  ((JZLa/CP3;)Z)
    // lift confidence: low
    private boolean lambda$submitInventorySwap$2(long arg0, boolean arg1, CP3 arg2) {
            long v12;
            long v14;
            long v20;
            long v21;
            long v25;
            long v31;
            long v32;
            long v33;
            long v36;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v56;
            long v64;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            byte v90;
            long v92;
            long v93;
            long v95;
            long v98;
            long v102;
            long v104;
            long v109;
            long v110;
            long v115;
            long v117;
            long v120;
            long v121;
            long v123;
            long v125;
            long v130;
            long v131;
            long v135;
            long v136;
            long v139;
            long v141;
            long v148;
            long v153;
            long v162;
            long v164;
            long v170;
            long v175;
            long v178;
            long v180;
            long v186;
            long v189;
            long v194;
            long v196;
            Object[] v197 = new Object[5];

        v12 = hw.cb ^ arg0;
        if (((int)(NativeSupport.raw(35883, v194))) == 0) {
            v53 = Object.lookup();
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v64 = MethodType.methodType();
            v53.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v53;
            v83[1] = "S";
            v83[2] = v81;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 35883, v89);
        }
        v14 = new Object[2];
        v20 = Long.valueOf();
        v14[0] = v20;
        v21 = Long.valueOf();
        v14[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v196 = (int)(v25.booleanValue());
        return false;
        if (Object.class == 0) {
            // goto LABEL_26;
        }
        // goto LABEL_26;
        if (Long.class == 0) {
            // goto LABEL_26;
        }
        if (Long.class == 0) {
            // goto LABEL_26;
        }
        v31 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_26;
            }
            v32 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v12 ^ 0x77BB97606B98[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_26;
            }
            arg2[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_26;
            }
            if (hw.class == 0) {
                // goto LABEL_26;
            }
            if (self.n == 0) {
                // goto LABEL_26;
            }
            v196 = self.n(arg2);
            return false;
            // goto LABEL_26;
            v175 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_26:
            v33 = NativeSupport.exceptionOccurred();
            // goto LABEL_27;
            v33 = NativeSupport.raw(a1);
        } else {
            v33 = NativeSupport.raw(a1);
        }
        // label LABEL_27:
        v36 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                v90 = v33 instanceof Pl;
                // label LABEL_102:
                if (v90 != 0) {
                    // label LABEL_104:
                    if (((int)(NativeSupport.raw(35891, v194))) == 0) {
                        v139 = Object.lookup();
                        return false;
                        v141 = new Class[3];
                        v141[0] = MethodHandles.Lookup.class;
                        v141[1] = String.class;
                        v141[2] = MethodType.class;
                        v148 = MethodType.methodType();
                        return false;
                        v139.findStatic();
                        return false;
                        v153 = new Class[3];
                        v153[0] = Object.class;
                        v153[1] = Long.TYPE;
                        v153[2] = Long.TYPE;
                        v162 = MethodType.methodType();
                        v164 = new Object[3];
                        v164[0] = v139;
                        v164[1] = "S";
                        v164[2] = v162;
                        v194 = InternalUtil.invokeMethodHandle();
                        v194 = InternalUtil.spreadOf();
                        v170 = NewGlobalRef(v194);
                        v194 = sub_46EF4360ED20(a1, 35891, v170);
                    }
                    v125 = new Object[3];
                    v125[0] = v33;
                    v130 = Long.valueOf();
                    v125[1] = v130;
                    v131 = Long.valueOf();
                    v125[2] = v131;
                    v135 = InternalUtil.invokeSpread();
                    if (v135 == 0) {
                        return false;
                    }
                    v136 = env;
                    // label LABEL_146:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_145:
                v136 = env;
                // goto LABEL_146;
            }
            if (((int)(NativeSupport.raw(35890, v194))) != 0) {
                // label LABEL_30:
                v39 = env;
                v40 = NativeSupport.raw(a1, 3, Object.class, 0);
                v40[0] = v33;
                v46 = Long.valueOf();
                v40[1] = v46;
                v47 = Long.valueOf();
                v40[2] = v47;
                v51 = InternalUtil.invokeSpread();
                if (v51 != 0) {
                    Throw();
                } else {
                    v178 = env;
                    if (NullPointerException.class == 0) {
                        v93 = NativeSupport.raw(a1);
                        // goto LABEL_100;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_78;
                // goto LABEL_99;
            }
            // label LABEL_78:
            v93 = NativeSupport.exceptionOccurred();
            // label LABEL_100:
            v123 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_145;
            }
            v90 = NativeSupport.raw(a1, v93, Pl.class);
            // goto LABEL_102;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_99;
            }
            v95 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            // label LABEL_99:
            v93 = NativeSupport.raw(a1);
            // goto LABEL_100;
            NativeSupport.raw(a1, v95, 2, v98);
            if (methodType == 0) {
                // goto LABEL_78;
            }
            v102 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            // goto LABEL_78;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_78;
            }
            v104 = env;
            if (self.findStatic == 0) {
                v93 = NativeSupport.raw(a1);
                // goto LABEL_100;
            }
            v189 = NativeSupport.raw(a1, "f");
            v92.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            v109 = env;
            v110 = NativeSupport.raw(a1, 3, Class.class, 0, v189, v102);
            v109 = env;
            NativeSupport.raw(a1, v110, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            v115 = env;
            if (Long.TYPE == 0) {
                v121 = NativeSupport.raw(a1);
                // goto LABEL_173;
            }
            v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v110[1] = v117;
            v110[2] = Long.TYPE;
            // label LABEL_98:
            // label LABEL_173:
            if ((v121 instanceof Pl) == 0) {
                v136 = env;
                // goto LABEL_146;
            }
            // goto LABEL_104;
            v109 = env;
            v180 = NativeSupport.raw(a1, 3, Object.class, 0, v110);
            v180[0] = v92;
            v180[1] = "S";
            v180[2] = v120;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v186 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 35890, v186);
            // goto LABEL_30;
            // goto LABEL_98;
            v121 = NativeSupport.raw(a1);
            // goto LABEL_173;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_145;
    }

    // native EA: 0x46ef3ae16be0  ((JZ)Z)
    // lift confidence: medium
    private boolean lambda$submitInventorySwap$1(long arg0, boolean arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            byte v23;
            long v25;
            long v28;
            long v34;
            long v36;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v62;
            long v63;
            long v194;

        if (((int)(NativeSupport.raw(35887, v194))) == 0) {
            v25 = Object.lookup();
            v28 = new Class[3];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v34 = env;
            NativeSupport.raw(a1, v28, 2, MethodType.class);
            v36 = MethodType.methodType();
            v25.findStatic();
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v25;
            v53[1] = "S";
            v53[2] = v51;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 35887, v59);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.booleanValue();
        if (self != 0) {
            self.y();
            return false;
        } else {
            v62 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v63 = NativeSupport.exceptionOccurred();
        // goto LABEL_55;
    }

    // native EA: 0x46ef3ae18990  ((ZLjava/util/function/BooleanSupplier;Ljava/util/concurrent/atomic/AtomicBoolean;JLjava/util/function/Supplier;)Z)
    // lift confidence: low
    private boolean lambda$submitInventorySwap$0(boolean arg0, BooleanSupplier arg1, AtomicBoolean arg2, long arg3, Supplier arg4) {
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v34;
            long v35;
            long v38;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v54;
            long v57;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            int v99;
            long v101;
            long v108;
            long v110;
            long v116;
            long v117;
            long v122;
            long v124;
            long v127;
            long v128;
            long v132;
            long v137;
            long v138;
            long v142;
            long v143;
            long v146;
            long v148;
            long v155;
            long v160;
            long v169;
            long v171;
            long v177;
            long v181;
            long v185;
            long v189;
            long v195;
            long v199;
            long v200;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v236;
            long v237;
            long v240;
            long v243;
            long v244;
            long v250;
            long v251;
            long v255;
            long v257;
            long v258;
            long v260;
            long v263;
            long v267;
            long v269;
            long v275;
            long v276;
            long v281;
            long v283;
            long v286;
            long v288;
            long v294;
            long v297;
            long v302;
            long v303;
            long v307;
            long v309;
            long v311;
            long v318;
            long v323;
            long v332;
            long v334;
            long v340;
            long v342;
            long v345;
            long v347;
            long v351;
            long v356;
            long v357;
            long v358;
            long v359;

        v14 = hw.cb ^ arg3;
        v358.m256i_i64[1] = 0xD6DF4A88DE9;
        v358.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(35895, v356))) == 0) {
            v54 = Object.lookup();
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v54.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v54;
            v83[1] = "S";
            v83[2] = v81;
            v356 = InternalUtil.invokeMethodHandle();
            v356 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v356);
            v356 = sub_46EF4360ED20(a1, 35895, v89);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v357 = (int)(v26.booleanValue());
        v358.m256i_i64[0] = v14 ^ 0xD6DF4A88DE9;
        v358.m256i_i32[2] = arg0;
        v358.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v358.m256i_i64[2] = new Object[v358.m256i_u32[4]];
        if (v358.m256i_i64[2] == 0) {
            // goto LABEL_23;
        }
        *(v358.m256i_u64[2]) = *(v358.m256i_u64[1]);
        v358.m256i_i64[1] = v358.m256i_i64[3];
        v358.m256i_i64[2] = v358.m256i_i64[3];
        v358.m256i_i64[3] = v358.m256i_i64[2];
        if (Boolean.class == 0) {
            // goto LABEL_23;
        }
        if (Boolean.class == 0) {
            // goto LABEL_23;
        }
        v34 = env;
        v358.m256i_i64[3] = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, v358.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // label LABEL_23:
            v35 = NativeSupport.exceptionOccurred();
            // goto LABEL_24;
        }
        v359 = 1;
        v358.m256i_i64[3] = v359;
        if (v358.m256i_i64[2] == 0) {
            // label LABEL_156:
            v181 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            v35 = NativeSupport.raw(a1);
            // label LABEL_24:
            v38 = env;
            if (Pl.class == 0) {
                // goto LABEL_297;
            }
            if ((NativeSupport.raw(a1, v35, Pl.class)) == 0) {
                // goto LABEL_298;
            }
            v358.m256i_i64[0] = 0x3CB87BD152FB891;
            v358.m256i_i64[1] = v14;
            if (((int)(NativeSupport.raw(35898, v356))) != 0) {
                // label LABEL_27:
                v40 = env;
                v41 = NativeSupport.raw(a1, 3, Object.class, 0);
                v41[0] = v35;
                if (Long.class == 0) {
                    // goto LABEL_70;
                }
                if (Long.class == 0) {
                    // goto LABEL_70;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_70;
                }
                v47 = Long.valueOf();
                v41[1] = v47;
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                v48 = Long.valueOf();
                v41[2] = v48;
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_70;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_70;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_70;
                }
                v52 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
                if (v52 != 0) {
                    Throw();
                    // label LABEL_70:
                    v92 = NativeSupport.exceptionOccurred();
                    // goto LABEL_112;
                }
                // goto LABEL_168;
                // label LABEL_111:
                v92 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            if (Object.class == 0) {
                // goto LABEL_70;
            }
            if (lookup == 0) {
                // goto LABEL_70;
            }
            v91 = Object.lookup();
            // goto LABEL_70;
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_111;
            }
            v101 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_111;
            }
            NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
            v40 = env;
            if (String.class == 0) {
                // goto LABEL_111;
            }
            NativeSupport.raw(a1, v101, 1, String.class);
            v40 = env;
            if (MethodType.class == 0) {
                // goto LABEL_111;
            }
            NativeSupport.raw(a1, v101, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_70;
            }
            v108 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            // goto LABEL_70;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_70;
            }
            v110 = env;
            if (self.findStatic == 0) {
                v92 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            v347 = NativeSupport.raw(a1, "f");
            v91.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v116 = env;
            v117 = NativeSupport.raw(a1, 3, Class.class, 0, v347, v108, MethodHandles.Lookup.class, v356);
            v116 = env;
            NativeSupport.raw(a1, v117, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_110:
                v128 = NativeSupport.exceptionOccurred();
                // goto LABEL_191;
            }
            v122 = env;
            if (Long.TYPE == 0) {
                v128 = NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v117[1] = v124;
            v117[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v116 = env;
            v189 = NativeSupport.raw(a1, 3, Object.class, 0, v117);
            v189[0] = v91;
            v189[1] = "S";
            v189[2] = v127;
            v356 = InternalUtil.invokeMethodHandle();
            v356 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v356);
            v356 = sub_46EF4360ED20(a1, 35898, v195);
            // goto LABEL_27;
            // goto LABEL_110;
            v128 = NativeSupport.raw(a1);
            // label LABEL_191:
            if ((v128 instanceof Pl) != 0) {
                // goto LABEL_115;
            }
            // label LABEL_337:
            v143 = env;
            // goto LABEL_299;
            // goto LABEL_280;
        }
        v358.m256i_i64[2][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        *(v358.m256i_u64[1]) = *v358.m256i_i8;
        v358.m256i_i64[0] = v358.m256i_i64[2];
        *(v358.m256i_u64[2]) = *(v358.m256i_u64[1]);
        v358.m256i_i64[1] = v358.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v34 = env;
        v358.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v358.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v358.m256i_i32[6] = 0;
        v358.m256i_i64[2] = v358.m256i_i64[3];
        v358.m256i_i64[3] = v358.m256i_i64[2];
        v358.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (hw.class == 0) {
            // goto LABEL_23;
        }
        if (self.A == 0) {
            // goto LABEL_23;
        }
        if (v128 != 0) {
            v357 = v128.A(v358);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v358.m256i_i32[0] = v357;
            if (v357 == 0) {
                if (((int)v357) == 0) {
                    return false;
                }
                if (BooleanSupplier.class == 0) {
                    // goto LABEL_70;
                }
                if (self.getAsBoolean == 0) {
                    // goto LABEL_70;
                }
                if (arg1 == 0) {
                    // label LABEL_168:
                    v185 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_70;
                    v92 = NativeSupport.raw(a1);
                    // label LABEL_112:
                    v38 = env;
                    if ((NativeSupport.raw(a1, v92, Pl.class)) != 0) {
                        // label LABEL_115:
                        v358.m256i_i64[0] = 0x3CB87BD152FB891;
                        v358.m256i_i64[1] = v14;
                        if (((int)(NativeSupport.raw(35901, v356))) != 0) {
                            // goto LABEL_116;
                        }
                        v146 = Object.lookup();
                        return false;
                        v148 = new Class[3];
                        v148[0] = MethodHandles.Lookup.class;
                        v148[1] = String.class;
                        v148[2] = MethodType.class;
                        v155 = MethodType.methodType();
                        return false;
                        v146.findStatic();
                        return false;
                        v160 = new Class[3];
                        v160[0] = Object.class;
                        v160[1] = Long.TYPE;
                        v160[2] = Long.TYPE;
                        v169 = MethodType.methodType();
                        v171 = new Object[3];
                        v171[0] = v146;
                        v171[1] = "S";
                        v171[2] = v169;
                        v356 = InternalUtil.invokeMethodHandle();
                        v356 = InternalUtil.spreadOf();
                        v177 = NewGlobalRef(v356);
                        // goto LABEL_155;
                    }
                    // label LABEL_298:
                    v143 = env;
                    // goto LABEL_299;
                    // goto LABEL_297;
                }
                v357 = (int)(v92.getAsBoolean());
                if (NativeSupport.hasException()) {
                    // goto LABEL_70;
                }
            }
            v358.m256i_i32[0] = v357;
            v358.m256i_i64[1] = v14;
            v358.m256i_i64[2] = 1;
            if (v14 < 2) {
                v99 = -(v14 != 1);
            }
            v358.m256i_i32[2] = v99;
            if (v14 <= 0) {
                // label LABEL_88:
                if ((v357 != 0) || (((int)v357) != 0)) {
                    return false;
                }
                if (arg4 != 0) {
                    v357 = arg4.get();
                    return false;
                } else {
                    v236 = env;
                    if (NullPointerException.class == 0) {
                        v237 = NativeSupport.raw(a1);
                        // label LABEL_230:
                        v240 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // label LABEL_281:
                            // goto LABEL_298;
                        }
                        if ((NativeSupport.raw(a1, v237, Pl.class)) == 0) {
                            if ((v237 instanceof Pl) == 0) {
                                // goto LABEL_298;
                            }
                            // label LABEL_285:
                            // goto LABEL_286;
                        }
                        v358.m256i_i64[0] = 0x3CB87BD152FB891;
                        v358.m256i_i64[1] = v14;
                        if (((int)(NativeSupport.raw(35914, v356))) != 0) {
                            // label LABEL_233:
                            v243 = env;
                            v244 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v244[0] = v237;
                            v250 = Long.valueOf();
                            v244[1] = v250;
                            v251 = Long.valueOf();
                            v244[2] = v251;
                            v255 = InternalUtil.invokeSpread();
                            if (v255 != 0) {
                                Throw();
                            } else {
                                v342 = env;
                                if (NullPointerException.class == 0) {
                                    v258 = NativeSupport.raw(a1);
                                    // goto LABEL_283;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // goto LABEL_252;
                            // goto LABEL_282;
                        }
                        // label LABEL_252:
                        v258 = NativeSupport.exceptionOccurred();
                        // label LABEL_283:
                        v38 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_297;
                        }
                        if ((NativeSupport.raw(a1, v258, Pl.class)) == 0) {
                            // goto LABEL_298;
                        }
                        // goto LABEL_285;
                        v243 = env;
                        if (Class.class == 0) {
                            // goto LABEL_282;
                        }
                        v260 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v243 = env;
                        // label LABEL_282:
                        v258 = NativeSupport.raw(a1);
                        // goto LABEL_283;
                        NativeSupport.raw(a1, v260, 2, v263);
                        if (methodType == 0) {
                            // goto LABEL_252;
                        }
                        v267 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_252;
                        }
                        // goto LABEL_252;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_252;
                        }
                        v269 = env;
                        if (self.findStatic == 0) {
                            v258 = NativeSupport.raw(a1);
                            // goto LABEL_283;
                        }
                        v351 = NativeSupport.raw(a1, "f");
                        v257.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_252;
                        }
                        if (Pl.class == 0) {
                            // label LABEL_280:
                            NativeSupport.exceptionOccurred();
                            // goto LABEL_281;
                        }
                        v275 = env;
                        v276 = NativeSupport.raw(a1, 3, Class.class, 0, v351, v267, MethodHandles.Lookup.class, v356);
                        v275 = env;
                        NativeSupport.raw(a1, v276, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_279;
                        }
                        v281 = env;
                        if (Long.TYPE == 0) {
                            v294 = NativeSupport.raw(a1);
                            // goto LABEL_335;
                        }
                        v283 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v276[1] = v283;
                        v276[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_279;
                        }
                        v286 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_279;
                        }
                        v275 = env;
                        v288 = NativeSupport.raw(a1, 3, Object.class, 0, v276);
                        v288[0] = v257;
                        v288[1] = "S";
                        v288[2] = v286;
                        v356 = InternalUtil.invokeMethodHandle();
                        v356 = InternalUtil.spreadOf();
                        v345 = NewGlobalRef(v356);
                        v356 = sub_46EF4360ED20(a1, 35914, v345);
                        // goto LABEL_233;
                        // label LABEL_279:
                        v294 = NativeSupport.exceptionOccurred();
                        // label LABEL_335:
                        if ((v294 instanceof Pl) == 0) {
                            // goto LABEL_337;
                        }
                        // label LABEL_286:
                        v358.m256i_i64[0] = 0x3CB87BD152FB891;
                        v358.m256i_i64[1] = v14;
                        if (((int)(NativeSupport.raw(35919, v356))) == 0) {
                            v309 = Object.lookup();
                            return false;
                            v311 = new Class[3];
                            v311[0] = MethodHandles.Lookup.class;
                            v311[1] = String.class;
                            v311[2] = MethodType.class;
                            v318 = MethodType.methodType();
                            return false;
                            v309.findStatic();
                            return false;
                            v323 = new Class[3];
                            v323[0] = Object.class;
                            v323[1] = Long.TYPE;
                            v323[2] = Long.TYPE;
                            v332 = MethodType.methodType();
                            v334 = new Object[3];
                            v334[0] = v309;
                            v334[1] = "S";
                            v334[2] = v332;
                            v356 = InternalUtil.invokeMethodHandle();
                            v356 = InternalUtil.spreadOf();
                            v340 = NewGlobalRef(v356);
                            v356 = sub_46EF4360ED20(a1, 35919, v340);
                        }
                        v297 = new Object[3];
                        v297[0] = v294;
                        v302 = Long.valueOf();
                        v297[1] = v302;
                        v303 = Long.valueOf();
                        v297[2] = v303;
                        v307 = InternalUtil.invokeSpread();
                        if (v307 != 0) {
                            // goto LABEL_126;
                        }
                        // goto LABEL_161;
                        v294 = NativeSupport.raw(a1);
                        // goto LABEL_335;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v237 = NativeSupport.exceptionOccurred();
                // goto LABEL_230;
            }
            if (v357 != 0) {
                // label LABEL_87:
                v358.m256i_i32[0] = v357;
                // goto LABEL_88;
            }
            if (((int)v307) == 0) {
                return false;
            }
            if (arg2 != 0) {
                v357 = (int)(arg2.get());
                // goto LABEL_87;
            } else {
                v199 = env;
                if (NullPointerException.class == 0) {
                    v200 = NativeSupport.raw(a1);
                    // label LABEL_196:
                    v38 = env;
                    if ((NativeSupport.raw(a1, v200, Pl.class)) != 0) {
                        v358.m256i_i64[0] = 0x3CB87BD152FB891;
                        v358.m256i_i64[1] = v14;
                        if (((int)(NativeSupport.raw(35906, v356))) != 0) {
                            // label LABEL_116:
                            v132 = new Object[3];
                            v132[0] = v200;
                            v137 = Long.valueOf();
                            v132[1] = v137;
                            v138 = Long.valueOf();
                            v132[2] = v138;
                            v142 = InternalUtil.invokeSpread();
                            if (v142 != 0) {
                                // label LABEL_126:
                                v143 = env;
                                // label LABEL_299:
                                NativeSupport.raw(a1);
                                return false;
                            }
                            // label LABEL_161:
                            return false;
                        }
                        v204 = Object.lookup();
                        return false;
                        v206 = new Class[3];
                        v206[0] = MethodHandles.Lookup.class;
                        v206[1] = String.class;
                        v206[2] = MethodType.class;
                        v213 = MethodType.methodType();
                        return false;
                        v204.findStatic();
                        return false;
                        v218 = new Class[3];
                        v218[0] = Object.class;
                        v218[1] = Long.TYPE;
                        v218[2] = Long.TYPE;
                        v227 = MethodType.methodType();
                        v229 = new Object[3];
                        v229[0] = v204;
                        v229[1] = "S";
                        v229[2] = v227;
                        v356 = InternalUtil.invokeMethodHandle();
                        v356 = InternalUtil.spreadOf();
                        v177 = NewGlobalRef(v356);
                        // label LABEL_155:
                        v356 = sub_46EF4360ED20(a1, 35906, v177);
                        // goto LABEL_116;
                    }
                    // goto LABEL_298;
                    // label LABEL_297:
                    NativeSupport.raw(a1);
                    // goto LABEL_298;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v200 = NativeSupport.exceptionOccurred();
            // goto LABEL_196;
        }
        // goto LABEL_156;
        v35 = NativeSupport.raw(a1);
        // goto LABEL_24;
    }

    // native EA: 0x46ef3ae1c760  ((J)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$1(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            byte v25;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v45;
            long v47;
            long v54;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v80;
            long v82;
            long v83;
            long v89;
            long v90;
            long v94;
            int v96;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v112;
            long v117;
            long v118;
            long v121;
            long v123;
            long v128;
            long v129;
            long v133;
            long v134;
            long v137;
            long v138;
            long v141;
            long v144;
            long v146;
            long v153;
            long v158;
            long v167;
            long v169;
            long v175;
            long v179;
            long v180;
            long v186;
            long v187;
            long v191;
            long v193;
            long v194;
            byte v195;
            long v197;
            long v199;
            long v200;
            long v207;
            long v209;
            long v215;
            long v217;
            long v218;
            long v223;
            long v227;
            long v229;
            long v235;
            long v237;
            long v240;
            long v244;
            long v246;
            long v251;
            long v252;
            long v257;
            long v259;
            long v262;
            long v263;
            long v266;
            long v272;
            long v273;
            long v277;
            long v279;
            long v280;
            long v285;
            long v292;
            long v294;
            long v299;
            long v300;
            long v305;
            long v307;
            long v310;
            long v311;
            long v313;
            long v314;
            long v318;
            long v323;
            long v324;
            long v328;
            long v330;
            long v332;
            long v339;
            long v344;
            long v353;
            long v355;
            long v361;
            long v363;
            long v365;
            long v372;
            long v374;
            long v381;
            long v387;
            long v390;
            long v392;
            long v398;
            long v401;
            long v403;
            long v406;
            long v412;
            long v416;
            long v422;
            long v426;
            long v428;
            long v435;
            long v442;
            long v443;
            long v448;
            long v451;
            long v454;
            long v460;
            long v465;
            long v467;
            long v474;
            long v479;
            long v488;
            long v490;
            long v496;
            long v501;
            long v503;
            long v506;
            long v514;
            long v515;
            long v517;
            long v518;
            long v520;

        v9 = hw.cb ^ arg0;
        if (((int)(NativeSupport.raw(35897, v517))) == 0) {
            v45 = Object.lookup();
            return null;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "S";
            v73[2] = v71;
            v517 = InternalUtil.invokeMethodHandle();
            v517 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v517);
            v517 = sub_46EF4360ED20(a1, 35897, v79);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v514 = (int)(v21.booleanValue());
        v515 = v514;
        v518 = v514;
        if (v514 == 0) {
            if (self == 0) {
                v137 = env;
                if (NullPointerException.class == 0) {
                    v112 = NativeSupport.raw(a1);
                    // goto LABEL_169;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
            }
            // label LABEL_113:
            v112 = NativeSupport.exceptionOccurred();
            // goto LABEL_169;
            v514 = NativeSupport.getField(self, v80);
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            if (((int)(NativeSupport.raw(35899, v517))) != 0) {
                // label LABEL_79:
                v82 = env;
                v83 = NativeSupport.raw(a1, 3, Object.class, 0);
                v83[0] = v514;
                v89 = Long.valueOf();
                v83[1] = v89;
                v90 = Long.valueOf();
                v83[2] = v90;
                v94 = InternalUtil.invokeSpread();
                v514 = (int)(v94.booleanValue());
                if (((int)v514) == 0) {
                    // goto LABEL_264;
                }
                if (v9 > 0) {
                    v96 = -(v9 != 1);
                }
                v515 = v96;
                if (v9 <= 0) {
                    // goto LABEL_26;
                }
                v515 = 0;
                if (self == 0) {
                    v403 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_472;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_263;
                    }
                }
                if (hw.class == 0) {
                    // goto LABEL_263;
                }
                if (self.L == 0) {
                    // goto LABEL_263;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                if (((int)(NativeSupport.raw(35915, v517))) != 0) {
                    // goto LABEL_101;
                }
                // label LABEL_263:
                v280 = NativeSupport.exceptionOccurred();
                // label LABEL_433:
                v121 = env;
                if (Pl.class == 0) {
                    // goto LABEL_440;
                }
                if ((NativeSupport.raw(a1, v280, Pl.class)) == 0) {
                    // goto LABEL_441;
                }
                // goto LABEL_436;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_431;
                }
                v428 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v428, 0, MethodHandles.Lookup.class);
                v99 = env;
                if (String.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v428, 1, String.class);
                v99 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v428, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_263;
                }
                v435 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                // goto LABEL_263;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_263;
                }
                v294 = env;
                v506 = NativeSupport.raw(a1, "f");
                v520 = v426.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                v99 = env;
                v442 = NativeSupport.raw(a1, 3, Class.class, 0, v506, v435);
                v443 = env;
                NativeSupport.raw(a1, v442, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_263;
                }
                v403 = env;
                v448 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v442[1] = v448;
                v442[2] = Long.TYPE;
                v451 = MethodType.methodType();
                v99 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_432:
                    v280 = NativeSupport.raw(a1);
                    // goto LABEL_433;
                }
                v454 = NativeSupport.raw(a1, 3, Object.class, 0, v442);
                v454[0] = v426;
                v454[1] = "\u00f6";
                v454[2] = v451;
                v517 = InternalUtil.invokeMethodHandle();
                v517 = InternalUtil.spreadOf();
                v460 = NewGlobalRef(v517);
                v517 = sub_46EF4360ED20(a1, 35915, v460);
                // label LABEL_101:
                v99 = env;
                v100 = NativeSupport.raw(a1, 3, Object.class, 0);
                v100[0] = v280;
                v106 = Long.valueOf();
                v100[1] = v106;
                v107 = Long.valueOf();
                v100[2] = v107;
                v111 = InternalUtil.invokeSpread();
                // goto LABEL_18;
                // goto LABEL_263;
                // goto LABEL_431;
                // goto LABEL_263;
                // label LABEL_472:
                v280 = NativeSupport.raw(a1);
                // goto LABEL_433;
                // goto LABEL_431;
                // label LABEL_471:
                v280 = NativeSupport.raw(a1);
                // goto LABEL_433;
                // goto LABEL_134;
                // goto LABEL_113;
                v112 = NativeSupport.raw(a1);
                // label LABEL_169:
                v141 = env;
                if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                    v195 = v112 instanceof Pl;
                    // label LABEL_244:
                    if (v195 == 0) {
                        // goto LABEL_441;
                    }
                    // goto LABEL_245;
                }
                // label LABEL_171:
                if (((int)(NativeSupport.raw(35904, v517))) != 0) {
                    // goto LABEL_172;
                }
                // label LABEL_190:
                v194 = NativeSupport.exceptionOccurred();
                // label LABEL_242:
                v121 = env;
                if (Pl.class == 0) {
                    // goto LABEL_440;
                }
                v195 = NativeSupport.raw(a1, v194, Pl.class);
                // goto LABEL_244;
                v179 = env;
                if (Class.class == 0) {
                    // goto LABEL_241;
                }
                v237 = NativeSupport.raw(a1, 3, Class.class, 0);
                v179 = env;
                // label LABEL_241:
                v194 = NativeSupport.raw(a1);
                // goto LABEL_242;
                NativeSupport.raw(a1, v237, 2, v240);
                if (methodType == 0) {
                    // goto LABEL_190;
                }
                v244 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                // goto LABEL_190;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                v246 = env;
                if (self.findStatic == 0) {
                    v194 = NativeSupport.raw(a1);
                    // goto LABEL_242;
                }
                v501 = NativeSupport.raw(a1, "f");
                v193.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
                if (Pl.class == 0) {
                    // label LABEL_371:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_186;
                }
                v251 = env;
                v252 = NativeSupport.raw(a1, 3, Class.class, 0, v501, v244);
                v251 = env;
                NativeSupport.raw(a1, v252, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_240;
                }
                v257 = env;
                if (Long.TYPE == 0) {
                    v263 = NativeSupport.raw(a1);
                    // goto LABEL_391;
                }
                v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v252[1] = v259;
                v252[2] = Long.TYPE;
                // label LABEL_240:
                // label LABEL_391:
                if ((v263 instanceof Pl) == 0) {
                    // goto LABEL_403;
                }
                // label LABEL_246:
                if (((int)(NativeSupport.raw(35909, v517))) != 0) {
                    // goto LABEL_247;
                }
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                if (lookup == 0) {
                    // goto LABEL_263;
                }
                v279 = Object.lookup();
                // goto LABEL_263;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_431;
                }
                v285 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
                v99 = env;
                if (String.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v285, 1, String.class);
                v99 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_431;
                }
                NativeSupport.raw(a1, v285, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_263;
                }
                v292 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                // goto LABEL_263;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_263;
                }
                v294 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_471;
                }
                v503 = NativeSupport.raw(a1, "f");
                v279.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                v299 = env;
                v300 = NativeSupport.raw(a1, 3, Class.class, 0, v503, v292);
                v299 = env;
                NativeSupport.raw(a1, v300, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_286:
                    v311 = NativeSupport.exceptionOccurred();
                    // goto LABEL_401;
                }
                v305 = env;
                if (Long.TYPE == 0) {
                    v311 = NativeSupport.raw(a1);
                    // goto LABEL_401;
                }
                v307 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v300[1] = v307;
                v300[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_286;
                }
                v310 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_286;
                }
                v299 = env;
                v416 = NativeSupport.raw(a1, 3, Object.class, 0, v300);
                v416[0] = v279;
                v416[1] = "S";
                v416[2] = v310;
                v517 = InternalUtil.invokeMethodHandle();
                v517 = InternalUtil.spreadOf();
                v422 = NewGlobalRef(v517);
                v517 = sub_46EF4360ED20(a1, 35909, v422);
                // label LABEL_247:
                v99 = env;
                v266 = NativeSupport.raw(a1, 3, Object.class, 0);
                v266[0] = v263;
                if (Long.class == 0) {
                    // goto LABEL_263;
                }
                if (Long.class == 0) {
                    // goto LABEL_263;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_263;
                }
                v272 = Long.valueOf();
                v266[1] = v272;
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                v273 = Long.valueOf();
                v266[2] = v273;
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_263;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_263;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_263;
                }
                v277 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                if (v277 != 0) {
                    Throw();
                    // goto LABEL_263;
                }
                v403 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_263;
                // goto LABEL_472;
                // label LABEL_431:
                // goto LABEL_432;
                // goto LABEL_286;
                v311 = NativeSupport.raw(a1);
                // label LABEL_401:
                if ((v311 instanceof Pl) != 0) {
                    // label LABEL_436:
                    if (((int)(NativeSupport.raw(35917, v517))) == 0) {
                        v465 = Object.lookup();
                        return null;
                        v467 = new Class[3];
                        v467[0] = MethodHandles.Lookup.class;
                        v467[1] = String.class;
                        v467[2] = MethodType.class;
                        v474 = MethodType.methodType();
                        return null;
                        v465.findStatic();
                        return null;
                        v479 = new Class[3];
                        v479[0] = Object.class;
                        v479[1] = Long.TYPE;
                        v479[2] = Long.TYPE;
                        v488 = MethodType.methodType();
                        v490 = new Object[3];
                        v490[0] = v465;
                        v490[1] = "S";
                        v490[2] = v488;
                        v517 = InternalUtil.invokeMethodHandle();
                        v517 = InternalUtil.spreadOf();
                        v496 = NewGlobalRef(v517);
                        v517 = sub_46EF4360ED20(a1, 35917, v496);
                    }
                    v123 = new Object[3];
                    v123[0] = v311;
                    // goto LABEL_123;
                }
                // label LABEL_403:
                v134 = env;
                // goto LABEL_442;
                // goto LABEL_371;
                v251 = env;
                v406 = NativeSupport.raw(a1, 3, Object.class, 0, v252);
                v406[0] = v193;
                v406[1] = "S";
                v406[2] = v262;
                v517 = InternalUtil.invokeMethodHandle();
                v517 = InternalUtil.spreadOf();
                v412 = NewGlobalRef(v517);
                v517 = sub_46EF4360ED20(a1, 35904, v412);
                // label LABEL_172:
                v179 = env;
                v180 = NativeSupport.raw(a1, 3, Object.class, 0);
                v180[0] = v311;
                v186 = Long.valueOf();
                v180[1] = v186;
                v187 = Long.valueOf();
                v180[2] = v187;
                v191 = InternalUtil.invokeSpread();
                if (v191 != 0) {
                    Throw();
                } else {
                    v401 = env;
                    if (NullPointerException.class == 0) {
                        v194 = NativeSupport.raw(a1);
                        // goto LABEL_242;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_190;
                // goto LABEL_241;
                // goto LABEL_240;
                v263 = NativeSupport.raw(a1);
                // goto LABEL_391;
                // label LABEL_185:
                NativeSupport.raw(a1);
                // label LABEL_186:
                // goto LABEL_441;
            }
            // label LABEL_134:
            v138 = NativeSupport.exceptionOccurred();
            // goto LABEL_135;
            v199 = env;
            if (Class.class == 0) {
                // goto LABEL_332;
            }
            v200 = NativeSupport.raw(a1, 3, Class.class, 0);
            v199 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            v199 = env;
            if (String.class == 0) {
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, v200, 1, String.class);
            v199 = env;
            if (MethodType.class == 0) {
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, v200, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_134;
            }
            v207 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_134;
            }
            // goto LABEL_134;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_134;
            }
            v209 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "f");
                v197.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_134;
                }
                v215 = env;
                v520 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v199 = env;
                // label LABEL_332:
                v138 = NativeSupport.raw(a1);
                // goto LABEL_135;
                NativeSupport.raw(a1, v217, 0, v218);
                if (Long.class == 0) {
                    // goto LABEL_134;
                }
                v215 = env;
                v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v217[1] = v223;
                v217[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_134;
                }
                v227 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                v199 = env;
                v229 = NativeSupport.raw(a1, 3, Object.class, 0, v217, v207);
                v229[0] = v197;
                v229[1] = "\u00f6";
                v229[2] = v227;
                v517 = InternalUtil.invokeMethodHandle();
                v517 = InternalUtil.spreadOf();
                v235 = NewGlobalRef(v517);
                v517 = sub_46EF4360ED20(a1, 35899, v235);
                // goto LABEL_79;
                // goto LABEL_134;
                // goto LABEL_332;
                v138 = NativeSupport.raw(a1);
            } else {
                v138 = NativeSupport.raw(a1);
            }
            // label LABEL_135:
            v141 = env;
            if ((NativeSupport.raw(a1, v138, Pl.class)) == 0) {
                if ((v138 instanceof Pl) == 0) {
                    // goto LABEL_441;
                }
                // label LABEL_245:
                // goto LABEL_246;
            }
            // goto LABEL_171;
            // goto LABEL_185;
        }
        // label LABEL_18:
        if (Boolean.class == 0) {
            // goto LABEL_117;
        }
        v25 = v138 instanceof Boolean;
        if (v25 == 0) {
            // label LABEL_115:
            v117 = env;
            if (ClassCastException.class == 0) {
                v118 = NativeSupport.raw(a1);
                // goto LABEL_118;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_117:
            v118 = NativeSupport.exceptionOccurred();
            // label LABEL_118:
            v121 = env;
            if (Pl.class == 0) {
                // goto LABEL_440;
            }
            if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                // goto LABEL_441;
            }
            if (((int)(NativeSupport.raw(35918, v517))) == 0) {
                v144 = Object.lookup();
                return null;
                v146 = new Class[3];
                v146[0] = MethodHandles.Lookup.class;
                v146[1] = String.class;
                v146[2] = MethodType.class;
                v153 = MethodType.methodType();
                return null;
                v144.findStatic();
                return null;
                v158 = new Class[3];
                v158[0] = Object.class;
                v158[1] = Long.TYPE;
                v158[2] = Long.TYPE;
                v167 = MethodType.methodType();
                v169 = new Object[3];
                v169[0] = v144;
                v169[1] = "S";
                v169[2] = v167;
                v517 = InternalUtil.invokeMethodHandle();
                v517 = InternalUtil.spreadOf();
                v175 = NewGlobalRef(v517);
                v517 = sub_46EF4360ED20(a1, 35918, v175);
            }
            v123 = new Object[3];
            v123[0] = v118;
            // label LABEL_123:
            v128 = Long.valueOf();
            v123[1] = v128;
            v129 = Long.valueOf();
            v123[2] = v129;
            v133 = InternalUtil.invokeSpread();
            if (v133 == 0) {
                // goto LABEL_365;
            }
            // goto LABEL_131;
        }
        if (Boolean.class == 0) {
            // goto LABEL_117;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_117;
        }
        if (v133 == 0) {
            // goto LABEL_115;
        }
        v514 = (int)(v133.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_117;
        }
        if (((int)v514) == 0) {
            // goto LABEL_264;
        }
        // label LABEL_26:
        if (self == 0) {
            v313 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_362;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_290;
            }
        }
        if (hw.class == 0) {
            // goto LABEL_290;
        }
        if (self.w == 0) {
            // goto LABEL_290;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        if (((int)(NativeSupport.raw(35920, v517))) != 0) {
            // goto LABEL_31;
        }
        if (Object.class == 0) {
            // goto LABEL_290;
        }
        if (lookup == 0) {
            // goto LABEL_290;
        }
        v363 = Object.lookup();
        // goto LABEL_290;
        v30 = env;
        if (Class.class == 0) {
            // goto LABEL_363;
        }
        v365 = NativeSupport.raw(a1, 3, Class.class, 0);
        v30 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_363;
        }
        NativeSupport.raw(a1, v365, 0, MethodHandles.Lookup.class);
        v30 = env;
        if (String.class == 0) {
            // goto LABEL_363;
        }
        NativeSupport.raw(a1, v365, 1, String.class);
        v30 = env;
        if (MethodType.class == 0) {
            // goto LABEL_363;
        }
        NativeSupport.raw(a1, v365, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_290;
        }
        v372 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        // goto LABEL_290;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_290;
        }
        v374 = env;
        if (self.findStatic == 0) {
            v314 = NativeSupport.raw(a1);
            // label LABEL_291:
            v121 = env;
            if ((NativeSupport.raw(a1, v314, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(35924, v517))) == 0) {
                    v330 = Object.lookup();
                    return null;
                    v332 = new Class[3];
                    v332[0] = MethodHandles.Lookup.class;
                    v332[1] = String.class;
                    v332[2] = MethodType.class;
                    v339 = MethodType.methodType();
                    return null;
                    v330.findStatic();
                    return null;
                    v344 = new Class[3];
                    v344[0] = Object.class;
                    v344[1] = Long.TYPE;
                    v344[2] = Long.TYPE;
                    v353 = MethodType.methodType();
                    v355 = new Object[3];
                    v355[0] = v330;
                    v355[1] = "S";
                    v355[2] = v353;
                    v517 = InternalUtil.invokeMethodHandle();
                    v517 = InternalUtil.spreadOf();
                    v361 = NewGlobalRef(v517);
                    v517 = sub_46EF4360ED20(a1, 35924, v361);
                }
                v318 = new Object[3];
                v318[0] = v314;
                v323 = Long.valueOf();
                v318[1] = v323;
                v324 = Long.valueOf();
                v318[2] = v324;
                v328 = InternalUtil.invokeSpread();
                if (v328 == 0) {
                    // label LABEL_365:
                    return null;
                }
                // label LABEL_131:
                v134 = env;
                // label LABEL_442:
                NativeSupport.raw(a1);
                return null;
            }
            // label LABEL_441:
            v134 = env;
            // goto LABEL_442;
            // label LABEL_440:
            NativeSupport.raw(a1);
            // goto LABEL_441;
        }
        NativeSupport.raw(a1, "f");
        v363.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        if (Boolean.class == 0) {
            // goto LABEL_290;
        }
        v313 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_362:
            v314 = NativeSupport.raw(a1);
            // goto LABEL_291;
        }
        v520 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v30 = env;
        if (Class.class == 0) {
            // goto LABEL_363;
        }
        v381 = NativeSupport.raw(a1, 3, Class.class, 0);
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_363;
        }
        NativeSupport.raw(a1, v381, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_290:
            v314 = NativeSupport.exceptionOccurred();
            // goto LABEL_291;
        }
        v313 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_362;
        }
        v387 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v381[1] = v387;
        v381[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_290;
        }
        v390 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_363;
        }
        v392 = NativeSupport.raw(a1, 3, Object.class, 0, v381, v372);
        v392[0] = v363;
        v392[1] = "\u00f6";
        v392[2] = v390;
        if (InternalUtil.class == 0) {
            // goto LABEL_290;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_290;
        }
        v517 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_290;
        }
        v517 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        v398 = NewGlobalRef(v517);
        v517 = sub_46EF4360ED20(a1, 35920, v398);
        // label LABEL_31:
        v30 = env;
        if (Object.class == 0) {
            // label LABEL_363:
            v314 = NativeSupport.raw(a1);
            // goto LABEL_291;
        }
        v31 = NativeSupport.raw(a1, 3, Object.class, 0);
        v31[0] = v328;
        if (Long.class == 0) {
            // goto LABEL_290;
        }
        if (Long.class == 0) {
            // goto LABEL_290;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_290;
        }
        v37 = Long.valueOf();
        v31[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        v38 = Long.valueOf();
        v31[2] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_290;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_290;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_290;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        if (Boolean.class == 0) {
            // goto LABEL_290;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_290;
        }
        v514 = (int)(v42.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_290;
        }
        v515 = Pl.class;
        if (Pl.class == 0) {
            if (((int)v514) != 0) {
                v514 = 1;
                // goto LABEL_265;
            }
            // label LABEL_264:
            v514 = 0;
        }
        // label LABEL_265:
        v514 = Boolean.valueOf(v514);
    }

    // native EA: 0x46ef3ae22090  ((J)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$0(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v42;
            long v43;
            long v49;
            long v50;
            long v54;
            byte v56;
            long v60;
            long v62;
            long v69;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v96;
            long v97;
            long v98;
            long v100;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v116;
            long v118;
            long v119;
            long v121;
            long v128;
            long v130;
            long v135;
            long v136;
            long v141;
            long v143;
            long v146;
            long v147;
            long v152;
            long v153;
            long v156;
            long v158;
            long v165;
            long v170;
            long v179;
            long v181;
            long v187;
            long v191;
            long v197;
            long v199;
            long v205;
            long v207;
            long v213;
            long v217;
            long v219;
            long v225;
            long v227;
            long v233;
            long v236;
            long v242;
            long v245;
            long v249;
            long v251;
            long v258;
            long v265;
            long v266;
            long v272;
            long v275;
            long v279;
            long v284;
            long v285;
            long v289;
            long v291;
            long v293;
            long v300;
            long v305;
            long v314;
            long v316;
            long v323;
            long v329;
            long v331;
            long v335;
            long v342;
            long v343;
            long v345;
            long v348;

        v9 = hw.cb ^ arg0;
        if (((int)(NativeSupport.raw(35921, v345))) == 0) {
            v60 = Object.lookup();
            return null;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v69 = MethodType.methodType();
            v60.findStatic();
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v60;
            v88[1] = "S";
            v88[2] = v86;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v345);
            v345 = sub_46EF4360ED20(a1, 35921, v94);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v342 = (int)(v21.booleanValue());
        if (self == 0) {
            v96 = env;
            if (NullPointerException.class == 0) {
                v97 = NativeSupport.raw(a1);
                // goto LABEL_92;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_91;
            }
        }
        // label LABEL_91:
        v97 = NativeSupport.exceptionOccurred();
        // label LABEL_92:
        v100 = env;
        if (Pl.class == 0) {
            // goto LABEL_266;
        }
        if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
            // goto LABEL_267;
        }
        // goto LABEL_94;
        v343 = v342;
        if (v342 == 0) {
            // goto LABEL_53;
        }
        if (((int)(NativeSupport.raw(35922, v345))) != 0) {
            // label LABEL_23:
            v26 = env;
            v27 = NativeSupport.raw(a1, 3, Object.class, 0);
            v27[0] = self;
            v33 = Long.valueOf();
            v27[1] = v33;
            v34 = Long.valueOf();
            v27[2] = v34;
            v38 = InternalUtil.invokeSpread();
            v342 = (int)(v38.booleanValue());
            if (((int)v342) == 0) {
                // goto LABEL_206;
            }
            if (self == 0) {
                v233 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_301;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
            }
            if (hw.class == 0) {
                // goto LABEL_111;
            }
            if (self.L == 0) {
                // goto LABEL_111;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (((int)(NativeSupport.raw(35928, v345))) != 0) {
                // goto LABEL_42;
            }
            if (Object.class == 0) {
                // goto LABEL_111;
            }
            if (lookup == 0) {
                // goto LABEL_111;
            }
            v249 = Object.lookup();
            // goto LABEL_111;
            v42 = env;
            if (Class.class == 0) {
                // goto LABEL_250;
            }
            v251 = NativeSupport.raw(a1, 3, Class.class, 0);
            v42 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
            v42 = env;
            if (String.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v251, 1, String.class);
            v42 = env;
            if (MethodType.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v251, 2, MethodType.class);
            // label LABEL_111:
            v116 = NativeSupport.exceptionOccurred();
            // label LABEL_251:
            v100 = env;
            if (Pl.class == 0) {
                // goto LABEL_266;
            }
            if ((NativeSupport.raw(a1, v116, Pl.class)) == 0) {
                // goto LABEL_267;
            }
            // goto LABEL_253;
            v130 = env;
            v335 = NativeSupport.raw(a1, "f");
            v249.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (Object.class == 0) {
                // goto LABEL_111;
            }
            v42 = env;
            if (Class.class == 0) {
                // goto LABEL_250;
            }
            v265 = NativeSupport.raw(a1, 3, Class.class, 0, v335, v258);
            v266 = env;
            NativeSupport.raw(a1, v265, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_111;
            }
            v233 = env;
            v272 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v265[1] = v272;
            v265[2] = Long.TYPE;
            v275 = MethodType.class.method();
            v42 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_250;
            }
            v323 = NativeSupport.raw(a1, 3, Object.class, 0, v265);
            v323[0] = v249;
            v323[1] = "\u00f6";
            v323[2] = v275;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v329 = NewGlobalRef(v345);
            v345 = sub_46EF4360ED20(a1, 35928, v329);
            // label LABEL_42:
            v42 = env;
            v43 = NativeSupport.raw(a1, 3, Object.class, 0);
            v43[0] = self.L;
            v49 = Long.valueOf();
            v43[1] = v49;
            v50 = Long.valueOf();
            v43[2] = v50;
            v54 = InternalUtil.invokeSpread();
            // label LABEL_53:
            v56 = v54 instanceof Boolean;
            if (v56 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_139;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_139;
                }
                if (v54 != 0) {
                    v342 = (int)(v54.booleanValue());
                    v343 = v342;
                    if (v342 != 0) {
                        if (((int)v342) != 0) {
                            v342 = 1;
                            // goto LABEL_207;
                        }
                        // label LABEL_206:
                        v342 = 0;
                    }
                    // label LABEL_207:
                    v342 = Boolean.valueOf(v342);
                    return null;
                    // goto LABEL_139;
                }
        }
            v152 = env;
            if (ClassCastException.class == 0) {
                v153 = NativeSupport.raw(a1);
                // label LABEL_140:
                v100 = env;
                if ((NativeSupport.raw(a1, v153, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(35934, v345))) == 0) {
                        v156 = Object.lookup();
                        return null;
                        v158 = new Class[3];
                        v158[0] = MethodHandles.Lookup.class;
                        v158[1] = String.class;
                        v158[2] = MethodType.class;
                        v165 = MethodType.methodType();
                        return null;
                        v156.findStatic();
                        return null;
                        v170 = new Class[3];
                        v170[0] = Object.class;
                        v170[1] = Long.TYPE;
                        v170[2] = Long.TYPE;
                        v179 = MethodType.methodType();
                        v181 = new Object[3];
                        v181[0] = v156;
                        v181[1] = "S";
                        v181[2] = v179;
                        v345 = InternalUtil.invokeMethodHandle();
                        v345 = InternalUtil.spreadOf();
                        v187 = NewGlobalRef(v345);
                        // label LABEL_297:
                        v345 = sub_46EF4360ED20(a1, 35934, v187);
                        // goto LABEL_255;
                    }
                    // goto LABEL_255;
                }
                // label LABEL_267:
                v245 = env;
                // goto LABEL_268;
                // label LABEL_266:
                NativeSupport.raw(a1);
                // goto LABEL_267;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_139:
            v153 = NativeSupport.exceptionOccurred();
            // goto LABEL_140;
            // goto LABEL_111;
            // label LABEL_250:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_251;
            // goto LABEL_111;
            // label LABEL_301:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_251;
            // label LABEL_298:
            v116 = NativeSupport.raw(a1);
            // goto LABEL_251;
            // goto LABEL_116;
            // label LABEL_197:
            v119 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v118 = Object.lookup();
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_197;
        }
        v191 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v191, 0, MethodHandles.Lookup.class);
        v26 = env;
        if (String.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v191, 1, String.class);
        v26 = env;
        if (MethodType.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v191, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_116;
        }
        v197 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        // goto LABEL_116;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_116;
        }
        v199 = env;
        if (self.findStatic == 0) {
            v119 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, "f");
        v118.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (Boolean.class == 0) {
            // goto LABEL_116;
        }
        v205 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_215;
        }
        v348 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_197;
        }
        v207 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v207, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_116;
        }
        v205 = env;
        if (Long.TYPE == 0) {
            // label LABEL_215:
            v119 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v207[1] = v213;
        v207[2] = Long.TYPE;
        v217 = MethodType.methodType();
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        v219 = NativeSupport.raw(a1, 3, Object.class, 0, v207, v197);
        v219[0] = v118;
        v219[1] = "\u00f6";
        v219[2] = v217;
        v345 = InternalUtil.invokeMethodHandle();
        v345 = InternalUtil.spreadOf();
        v225 = NewGlobalRef(v345);
        v345 = sub_46EF4360ED20(a1, 35922, v225);
        // goto LABEL_23;
        // label LABEL_116:
        v119 = NativeSupport.exceptionOccurred();
        // label LABEL_198:
        v227 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_203:
            // goto LABEL_267;
        }
        if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
            if ((v119 instanceof Pl) == 0) {
                // goto LABEL_267;
            }
            // label LABEL_253:
            // goto LABEL_254;
        }
        // label LABEL_94:
        if (((int)(NativeSupport.raw(35925, v345))) != 0) {
            // label LABEL_95:
            v42 = env;
            if (Object.class == 0) {
                // goto LABEL_250;
            }
            v102 = NativeSupport.raw(a1, 3, Object.class, 0);
            v102[0] = v119;
            if (Long.class == 0) {
                // goto LABEL_111;
            }
            if (Long.class == 0) {
                // goto LABEL_111;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_111;
            }
            v108 = Long.valueOf();
            v102[1] = v108;
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v109 = Long.valueOf();
            v102[2] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_111;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_111;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_111;
            }
            v113 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (v113 != 0) {
                Throw();
                // goto LABEL_111;
            }
            v233 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_111;
            // goto LABEL_301;
        }
        if (Object.class == 0) {
            // goto LABEL_111;
        }
        if (lookup == 0) {
            // goto LABEL_111;
        }
        v115 = Object.lookup();
        // goto LABEL_111;
        v42 = env;
        if (Class.class == 0) {
            // goto LABEL_250;
        }
        v121 = NativeSupport.raw(a1, 3, Class.class, 0);
        v42 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
        v42 = env;
        if (String.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v121, 1, String.class);
        v42 = env;
        if (MethodType.class == 0) {
            // goto LABEL_250;
        }
        NativeSupport.raw(a1, v121, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_111;
        }
        v128 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        // goto LABEL_111;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_111;
        }
        v130 = env;
        if (self.findStatic == 0) {
            // goto LABEL_298;
        }
        v331 = NativeSupport.raw(a1, "f");
        v115.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (Pl.class == 0) {
            v98 = NativeSupport.exceptionOccurred();
            // goto LABEL_203;
        }
        v135 = env;
        if (Class.class == 0) {
            // goto LABEL_226;
        }
        v136 = NativeSupport.raw(a1, 3, Class.class, 0, v331, v128);
        v135 = env;
        if (Object.class == 0) {
            // goto LABEL_226;
        }
        NativeSupport.raw(a1, v136, 0, Object.class);
        v141 = env;
        if (Long.TYPE == 0) {
            v147 = NativeSupport.raw(a1);
            // goto LABEL_227;
        }
        v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v136[1] = v143;
        v136[2] = Long.TYPE;
        v146 = MethodType.methodType();
        v135 = env;
        v236 = NativeSupport.raw(a1, 3, Object.class, 0, v136);
        v236[0] = v115;
        v236[1] = "S";
        v236[2] = v146;
        v345 = InternalUtil.invokeMethodHandle();
        v345 = InternalUtil.spreadOf();
        v242 = NewGlobalRef(v345);
        v345 = sub_46EF4360ED20(a1, 35925, v242);
        // goto LABEL_95;
        // goto LABEL_135;
        // label LABEL_226:
        v147 = NativeSupport.raw(a1);
        // goto LABEL_227;
        // label LABEL_135:
        v147 = NativeSupport.exceptionOccurred();
        // label LABEL_227:
        if ((v147 instanceof Pl) == 0) {
            v245 = env;
            // label LABEL_268:
            NativeSupport.raw(a1, v147);
            return null;
        }
        // label LABEL_254:
        if (((int)(NativeSupport.raw(35932, v345))) == 0) {
            v291 = Object.lookup();
            return null;
            v293 = new Class[3];
            v293[0] = MethodHandles.Lookup.class;
            v293[1] = String.class;
            v293[2] = MethodType.class;
            v300 = MethodType.methodType();
            return null;
            v291.findStatic();
            return null;
            v305 = new Class[3];
            v305[0] = Object.class;
            v305[1] = Long.TYPE;
            v305[2] = Long.TYPE;
            v314 = MethodType.methodType();
            v316 = new Object[3];
            v316[0] = v291;
            v316[1] = "S";
            v316[2] = v314;
            v345 = InternalUtil.invokeMethodHandle();
            v345 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v345);
            // goto LABEL_297;
        }
        // label LABEL_255:
        v279 = new Object[3];
        v279[0] = v147;
        v284 = Long.valueOf();
        v279[1] = v284;
        v285 = Long.valueOf();
        v279[2] = v285;
        v289 = InternalUtil.invokeSpread();
        if (v289 != 0) {
            v245 = env;
            // goto LABEL_268;
        }
    }

    public static void x(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3ae25b10  (()Z)
    // lift confidence: high
    public static boolean f() {
            return (hw.O != 0);
    }

    public static boolean o() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ae25bb0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl e(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ae25bc0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3ae26350  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3438;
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
        if (hw.class == 0) {
            // goto LABEL_186;
        }
        if (hw.gb == 0) {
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
        if (hw.gb == 0) {
            // goto LABEL_183;
        }
        v129 = hw.gb.get(v9);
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
        if (hw.class == 0) {
            // goto LABEL_23;
        }
        if (hw.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (hw.hb == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, hw.class, hw.hb);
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
        if (((int)(NativeSupport.raw(35926, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 35926, v84);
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
        if (((int)(NativeSupport.raw(35927, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 35927, v108);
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
                    v129 = NativeSupport.raw(a1, hw.class, hw.hb);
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
                                    if (hw.fb == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= hw.fb.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(35935, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 35935, v112);
                                    }
                                    if (hw.fb[0] == 0) {
                                        break;
                                    }
                                    v129 = hw.fb[0].getBytes(v106);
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
                                    v129 = hw.a(v129);
                                    if (hw.gb == 0) {
                                        break;
                                    }
                                    v129 = hw.gb.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(35931, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x770068002F0061);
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
                v30 = sub_46EF4360ED20(a1, 35931, v58);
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

    // native EA: 0x46ef3ae28050  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3ae28120  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = hw.a(v67);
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

    // native EA: 0x46ef3ae28c60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hw.class == 0) {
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
        if (hw.class == 0) {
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
        if (((int)(NativeSupport.raw(35929, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 35929, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(35930, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 35930, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(35933, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 35933, v82);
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
            super.<init>(v89, hw.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    private static int b(int arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    // native EA: 0x46ef3ae29e10  ((IJIIJ)I)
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

    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ae29ee0  ((JJ)I)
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
        if (hw.class == 0) {
            // goto LABEL_138;
        }
        if (hw.xb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hw.xb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hw.xb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hw.xb[0] != 0) {
            // goto LABEL_7;
        }
        if (hw.class == 0) {
            // goto LABEL_138;
        }
        if (hw.wb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hw.wb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hw.wb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hw.wb[0] != 0) && ((hw.wb[0] instanceof String) != 0)) {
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
                    v62 = ((-51) + ((v5 >> 35) & 0x7F)) + ((((-51) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hw.wb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hw.wb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hw.wb[0].toCharArray();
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
                        if (hw.class == 0) {
                            break;
                        }
                        if (hw.xb == 0) {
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
                        if (hw.xb == 0) {
                            // goto LABEL_135;
                        }
                        hw.xb[(int)v6] = v50;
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

    // native EA: 0x46ef3ae2ada0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x254, GetStaticObjectField x11, NewGlobalRef x119, NewString x119, SetObjectArrayElement x124, ThrowNew x6
        return;
    }

    private static Class b(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ae37030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    private static Field b(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ae374b0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hw.class == 0) {
            // goto LABEL_4;
        }
        if (hw.a == 0) {
            // goto LABEL_4;
        }
        v150 = hw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hw.wb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hw.wb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hw.wb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hw.wb[0] != 0) {
            v16 = hw.wb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hw.xb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hw.xb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hw.xb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hw.xb[0] != 0) {
                        v150 = hw.xb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hw.xb[0] != 0) {
                            v150 = hw.xb[0].substring(v151);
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
                            if (hw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hw.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hw.b(v150);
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
                            if (hw.xb[0] != 0) {
                                v150 = hw.xb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hw.xb[0] != 0) {
                                    v150 = hw.xb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hw.xb[0] != 0) {
                                        v150 = hw.xb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hw.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hw.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hw.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hw.wb == 0) {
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
                                                if (hw.wb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hw.wb[(int)v151] = v124;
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
                                                        if (hw.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hw.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hw.b(v150);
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
                                            if (hw.xb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hw.xb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(35951, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 35951, v94);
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
                                                if (((int)(NativeSupport.raw(35956, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 35956, v148);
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
                                            if (hw.xb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hw.xb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hw.xb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hw.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hw.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hw.b(&0x1F9634534D064);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hw.xb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hw.class == 0) {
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
        v108 = hw.wb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hw.wb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hw.wb[0].getKey();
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

    // native EA: 0x46ef3ae39490  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ae39c10  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hw.class == 0) {
            // goto LABEL_4;
        }
        if (hw.a == 0) {
            // goto LABEL_4;
        }
        v315 = hw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hw.wb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hw.wb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hw.wb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hw.wb[0] == 0) || (v16 = hw.wb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hw.wb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hw.wb[0] != 0) {
                v315 = hw.wb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.xb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.xb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.xb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.xb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.xb[0].substring(v316);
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
        if (hw.class == 0) {
            // goto LABEL_4;
        }
        if (hw.b == 0) {
            // goto LABEL_4;
        }
        v315 = hw.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.xb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.xb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.xb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.xb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.xb[0].substring(v316);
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
                if (hw.class == 0) {
                    // goto LABEL_4;
                }
                if (hw.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hw.b(v315);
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
        if (hw.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hw.a == 0) {
                // goto LABEL_4;
            }
            v315 = hw.a(&AbstractMap.SimpleImmutableEntry.xb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.xb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(35964, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 35964, v105);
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
            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.xb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hw.b(&0x1F9634534D064);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.xb[0].getInterfaces();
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
                            if (hw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hw.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hw.b(v315);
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
                        if (hw.wb == 0) {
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
                        if (hw.wb == 0) {
                            // goto LABEL_289;
                        }
                        hw.wb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(35968, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 35968, v172);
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
                        if (((int)(NativeSupport.raw(35973, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 35973, v197);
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
                        if (hw.wb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hw.wb[0].getName();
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
                        if (hw.wb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hw.wb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.xb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.xb[0][0];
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
                                if (((int)(NativeSupport.raw(35980, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 35980, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.xb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.xb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.xb[0].toString();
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
                        if (hw.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hw.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hw.b(&0x1F9634534D064);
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
            if (hw.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.wb == 0) {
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
        if (Class.wb == 0) {
            // goto LABEL_289;
        }
        Class.wb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ae3d130  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 217) {
            if ((((int)v138) != 73) && (((int)v138) != 101)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 229) || (((int)v138) == 218)) {
            // label LABEL_11:
            if (hw.class == 0) {
                // goto LABEL_22;
            }
            if (hw.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (hw.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, hw.class, hw.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (hw.wb == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, hw.class, hw.wb);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (hw.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, hw.class, hw.a, arg4);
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
                        case 73:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 101:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 229:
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
        if (hw.class == 0) {
            // goto LABEL_22;
        }
        if (hw.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hw.class, hw.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (hw.wb == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, hw.class, hw.wb);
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
        if (hw.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, hw.class, hw.a, arg4);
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
                                if (v138 == 83) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 246) {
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
        if (((int)(NativeSupport.raw(35992, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 35992, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(35993, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 35993, v110);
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
        if (((int)(NativeSupport.raw(35995, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 35995, v113);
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

    // native EA: 0x46ef3ae3ef50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hw.a(arg0);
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

    // native EA: 0x46ef3ae3f5d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite f(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hw.class == 0) {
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
        if (hw.class == 0) {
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
        if (((int)(NativeSupport.raw(35996, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 35996, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(35998, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 35998, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(35999, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 35999, v79);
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
            super.<init>(v86, hw.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ae40780  (()V)
    // lift confidence: low
    private static void _300cbb09c0b3e507dfbab37d0dd7e234() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v60;
            long v64;
            long v66;
            long v69;
            long v74;
            long v82;
            long v87;
            long v96;
            long v98;
            long v104;
            long v105;
            long v107;
            long v108;
            long v110;
            int v112;
            int v115;
            long v122;
            long v129;
            long v131;
            long v132;
            long v134;
            int v138;
            int v140;
            long v141;
            long v144;
            long v145;
            long v147;
            int v162;
            int v164;
            int v167;
            long v174;
            long v181;
            long v186;
            long v187;
            long v189;
            long v194;
            long v195;
            long v197;
            long v201;
            long v205;
            int v206;
            int v207;
            long v213;
            int v214;
            long v224;
            long v229;
            long v231;
            long v232;
            long v234;
            long v246;
            long v247;
            long v249;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            int v285;
            int v287;
            long v289;
            int v290;
            long v292;
            int v293;
            long v295;
            int v296;
            long v298;
            int v299;
            int v301;
            int v305;
            long v306;
            int v307;
            long v308;
            int v309;
            long v310;
            int v311;
            long v312;
            int v313;
            long v314;
            int v315;
            long v316;
            int v317;
            long v318;
            int v319;
            long v320;
            int v321;
            long v332;
            long v338;
            long v340;
            long v342;
            long v343;
            long v345;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
            long v362;
            int v369;
            int v372;
            long v381;
            long v390;
            long v391;
            long v392;
            long v393;
            long v397;
            long v398;
            long v399;
            long v400;
            long v402;
            long v415;
            int v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;
            int v490;
            int v493;
            Object[] v494 = new Object[2];
            Object[] v496 = new Object[2];
            Object[] v498 = new Object[2];
            Object[] v500 = new Object[4];
            Object[] v502 = new Object[4];
            Object[] v503 = new Object[8];
            Object[] v505 = new Object[6];
            Object[] v506 = new Object[125];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v390 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v390 == 0) {
            // goto LABEL_392;
        }
        v390 = v390.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.xz == 0) {
            // goto LABEL_4;
        }
        v390 = odd.xz(v390);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hw.class == 0) {
            // goto LABEL_4;
        }
        if (hw.cb == 0) {
            // goto LABEL_4;
        }
        hw.cb = v390;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = hw.cb ^ 0x2A36D261F198;
        v390 = (int)(((hw.cb ^ 0x2A36D261F198) >> 32) >>> 32);
        v390 = 119;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v390 = new Object[(int)v390];
        if (v390 == 0) {
            // goto LABEL_4;
        }
        if (hw.wb == 0) {
            // goto LABEL_4;
        }
        hw.wb = v390;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v390 = 119;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v390 = new String[(int)v390];
        if (v390 == 0) {
            // goto LABEL_4;
        }
        if (hw.xb == 0) {
            // goto LABEL_4;
        }
        hw.xb = v390;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hw.a == 0) {
            // goto LABEL_4;
        }
        hw.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v390 = 1;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v392.m256i_i64[0] = v25;
        v392.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v392.m256i_i64[0] == 0) {
            // goto LABEL_392;
        }
        super.<init>(v392.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hw.class == 0) {
            // goto LABEL_4;
        }
        if (hw.hb == 0) {
            // goto LABEL_4;
        }
        hw.hb = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v392.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(36008, v417))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v64.findStatic();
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
            v82 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v87 = env;
            NativeSupport.raw(a1, v82, 0, Boolean.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v82[1] = Long.TYPE;
            v82[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v98 = new Object[3];
            v98[0] = v64;
            v98[1] = "S";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v417 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v417 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v417);
            v417 = sub_46EF4360ED20(a1, 36008, v104);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36010, v427))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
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
            v427 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v427);
            v45 = sub_46EF4360ED20(a1, 36010, v107);
        }
        v390 = Cipher.getInstance(v45);
        v391 = (int)(((int)(v390 >>> 32)) >>> 32);
        v391 = 2;
        if (((int)(NativeSupport.raw(36011, v426))) != 0) {
        } else {
            __rdtsc();
            v108 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v426 = v108.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v110 = NewGlobalRef(v426);
            v50 = sub_46EF4360ED20(a1, 36011, v110);
        }
        v392.m256i_i64[0] = v50;
        v392.m256i_i64[0] = SecretKeyFactory.getInstance(v392);
        v392.m256i_i32[2] = 8;
        v54 = new byte[8];
        v392.m256i_i64[1] = v54;
        if (v54 != 0) {
            v392.m256i_i64[2] = v54;
            v392.m256i_i32[6] = 0;
            v56 = HIBYTE(hw.cb);
            v393 = (int)(((int)(v56 >>> 32)) >>> 32);
            v400 = (byte)v56;
            v393 = (byte)v56;
            if ((v392.m256i_i32[6] >= v54.length) || (v392.m256i_i32[6] < 0)) {
                // goto LABEL_380;
            }
            NativeSupport.setByteArrayRegion(v54, v392.m256i_u32[6], 1, v393);
            do {
                v392.m256i_i64[2] = v392.m256i_i64[1];
                v392.m256i_i32[6] = 1;
                v393 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v392.m256i_i64[1] == 0) {
                    // goto LABEL_392;
                }
                v115 = v392.m256i_i64[1].length;
                if ((v392.m256i_i32[6] >= v115) || (v392.m256i_i32[6] < 0)) {
                    // goto LABEL_380;
                }
                NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                if (0 < 0xFF) {
                    v112 = 0 + 1;
                } else {
                    v493 = *v392.m256i_i8;
                    *v392.m256i_i8 = v493;
                }
                v392.m256i_i32[4] = ++v60;
                v392.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = new DESKeySpec();
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v392.m256i_u64[2]) = *(v392.m256i_u64[1]);
            v392.m256i_i64[1] = v392.m256i_i64[3];
            v392.m256i_i64[2] = v392.m256i_i64[3];
            v392.m256i_i64[3] = v392.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_392;
            }
            super.<init>(v392.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[0] == 0) {
                // goto LABEL_392;
            }
            v392.m256i_i64[0] = v392.m256i_i64[0].generateSecret(v392.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v122 = new IvParameterSpec();
            v392.m256i_i64[1] = v122;
            if (v122 == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = v122;
            v392.m256i_i32[6] = 8;
            v392.m256i_i64[3] = new byte[8];
            if (v392.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_392;
            }
            super.<init>(v392.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v390 == 0) {
                // goto LABEL_392;
            }
            v390.init(v391);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v390 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v129 = new String[(int)v390];
            if (v129 == 0) {
                // goto LABEL_4;
            }
            v390 = 0;
            if (((int)(NativeSupport.raw(36012, v425))) != 0) {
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
                v132 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v425 = v132.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v134 = NewGlobalRef(v425);
                v131 = sub_46EF4360ED20(a1, 36012, v134);
            }
            v390 = sub_46EF4360F510(a1, v131);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v415 = v390;
            while (1) {
                v398 = 0;
                v402 = 0;
                v140 = (-1) + 1;
                v391 = v140;
                v141 = (int)(((int)(v391 >>> 32)) >>> 32);
                v392.m256i_i32[2] = 16;
                v141 = 16 + v140;
                v392.m256i_i64[0] = v141;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v131 == 0) {
                    // goto LABEL_392;
                }
                v390 = v131.substring(v391);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v391 = -1;
                if (((int)(NativeSupport.raw(36014, v424))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v145 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v424 = v145.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v147 = NewGlobalRef(v424);
                    v144 = sub_46EF4360ED20(a1, 36014, v147);
                }
                v392.m256i_i64[0] = v144;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v390 == 0) {
                    // goto LABEL_392;
                }
                v391 = v390.getBytes(v392);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v392.m256i_i64[0] = v391;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v390 == 0) {
                    // goto LABEL_392;
                }
                v391 = v390.doFinal(v392);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (hw.class == 0) {
                    // goto LABEL_4;
                }
                if (hw.a == 0) {
                    // goto LABEL_4;
                }
                v391 = hw.a(v391);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v391 == 0) {
                    // goto LABEL_392;
                }
                v391 = v391.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v398) < 0xFF) {
                    v162 = v398 + 1;
        }
                v397 = 0;
                v392.m256i_i32[0] = v402;
                v392.m256i_i64[0] = v391;
                if (v129 == 0) {
                    // goto LABEL_392;
                }
                v129[(int)v402] = v391;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v390 = 16 + v140;
                v164 = 16 + v140;
                v391 = __PAIR64__((int)(v390 >>> 32), v415);
                if ((16 + v140) >= ((int)v415)) {
                    break;
                }
                v391 = v164;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v131 == 0) {
                    // goto LABEL_392;
                }
                v390 = v131.charAt(v391);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v397) == 255) {
                } else {
                    v167 = v397 + 1;
                }
                v138 = v402 + 1;
            }
            if (hw.class == 0) {
                // goto LABEL_4;
            }
            if (hw.fb == 0) {
                // goto LABEL_4;
            }
            hw.fb = v129;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v174 = new ConcurrentHashMap();
            if (v174 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v174 == 0) {
                // goto LABEL_392;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hw.class == 0) {
                // goto LABEL_4;
            }
            if (hw.gb == 0) {
                // goto LABEL_4;
            }
            hw.gb = v174;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v181 = new HashMap();
            if (v181 == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v181 == 0) {
                // goto LABEL_392;
            }
            super.<init>(v392);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hw.class == 0) {
                // goto LABEL_4;
            }
            if (hw.lb == 0) {
                // goto LABEL_4;
            }
            hw.lb = v181;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(36016, v423))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v187 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v423 = v187.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v189 = NewGlobalRef(v423);
                v186 = sub_46EF4360ED20(a1, 36016, v189);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v390 = Cipher.getInstance(v186);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v391 = (int)(((int)(v390 >>> 32)) >>> 32);
            v391 = 2;
            if (((int)(NativeSupport.raw(36018, v422))) != 0) {
            } else {
                __rdtsc();
                v195 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v422 = v195.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v197 = NewGlobalRef(v422);
                v194 = sub_46EF4360ED20(a1, 36018, v197);
            }
            v392.m256i_i64[0] = v194;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[0] = SecretKeyFactory.getInstance(v392);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v392.m256i_i32[2] = 8;
            v201 = new byte[8];
            v392.m256i_i64[1] = v201;
            if (v201 == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = v201;
            v392.m256i_i32[6] = 0;
            v393 = __PAIR64__((int)(v56 >>> 32), v400);
            if ((v392.m256i_i32[6] >= v201.length) || (v392.m256i_i32[6] < 0)) {
                // label LABEL_380:
                // goto LABEL_393;
            }
            NativeSupport.setByteArrayRegion(v201, v392.m256i_u32[6], 1, v393);
            do {
                v392.m256i_i64[2] = v392.m256i_i64[1];
                v397 = 1;
                v392.m256i_i32[6] = 1;
                v213 = ((long)(v14 << 8)) >> 56;
                v393 = (int)(((int)(v213 >>> 32)) >>> 32);
                v393 = (byte)v213;
                if (v392.m256i_i64[1] == 0) {
                    // goto LABEL_392;
                }
                v214 = v392.m256i_i64[1].length;
                if ((v392.m256i_i32[6] >= v214) || (v392.m256i_i32[6] < 0)) {
                    // goto LABEL_380;
                }
                NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                if (v397 >= 0xFF) {
                    v490 = *v392.m256i_i8;
                    *v392.m256i_i8 = v490;
                } else {
                    ++v207;
                }
                v206 = v397 + 1;
                v392.m256i_i32[4] = v397 + 1;
                v392.m256i_i32[6] = 8;
                v205 = 8 + 8;
            } while (v205 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = new DESKeySpec();
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v392.m256i_u64[2]) = *(v392.m256i_u64[1]);
            v392.m256i_i64[1] = v392.m256i_i64[3];
            v392.m256i_i64[2] = v392.m256i_i64[3];
            v392.m256i_i64[3] = v392.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_392;
            }
            super.<init>(v392.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[0] == 0) {
                // goto LABEL_392;
            }
            v392.m256i_i64[0] = v392.m256i_i64[0].generateSecret(v392.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v224 = new IvParameterSpec();
            v392.m256i_i64[1] = v224;
            if (v224 == 0) {
                // goto LABEL_4;
            }
            v392.m256i_i64[2] = v224;
            v392.m256i_i32[6] = 8;
            v392.m256i_i64[3] = new byte[8];
            if (v392.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v392.m256i_i64[2] == 0) {
                // goto LABEL_392;
            }
            super.<init>(v392.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v390 == 0) {
                // goto LABEL_392;
            }
            v390.init(v391);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v390 = 60;
            v229 = new long[60];
            if (v229 == 0) {
                // goto LABEL_4;
            }
            v390 = 0;
            if (((int)(NativeSupport.raw(36021, v421))) != 0) {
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
                v232 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v421 = v232.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v234 = NewGlobalRef(v421);
                v231 = sub_46EF4360ED20(a1, 36021, v234);
            }
            v390 = sub_46EF4360F510(a1, v231);
            v391 = 0;
            v392.m256i_i32[0] = 8;
            // label LABEL_253:
            v399 = v390;
            v397 = 8;
            if (v231 == 0) {
                // goto LABEL_392;
            }
            v390 = v231.substring(v391);
            if (((int)(NativeSupport.raw(36039, v420))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v247 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v420 = v247.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v249 = NewGlobalRef(v420);
                v246 = sub_46EF4360ED20(a1, 36039, v249);
            }
            if (v390 != 0) {
                v390 = v390.getBytes(v246);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v391 = 0;
                v392.m256i_i64[0] = v390;
                v392.m256i_i32[2] = 0;
                if (v390 != 0) {
                    if ((v392.m256i_i32[2] < v390.length) && (v392.m256i_i32[2] >= 0)) {
                        v253 = GetPrimitiveArrayCritical(v390, 0);
                        v392.m256i_i32[0] = *(v253 + v392.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v390, v253, 2);
                        v392.m256i_i64[0] = ((long)v392.m256i_u32[0]) << 56;
                        v392.m256i_i64[1] = v390;
                        v392.m256i_i32[4] = 1;
                        if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                            v255 = GetPrimitiveArrayCritical(v390, 0);
                            v392.m256i_i32[2] = *(v255 + v392.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v390, v255, 2);
                            v392.m256i_i64[2] = 2;
                            v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 48;
                            v392.m256i_i64[1] = v390;
                            if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                v257 = GetPrimitiveArrayCritical(v390, 0);
                                v392.m256i_i32[2] = *(v257 + v392.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v390, v257, 2);
                                v392.m256i_i64[2] = 3;
                                v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 40;
                                v392.m256i_i64[1] = v390;
                                if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                    v259 = GetPrimitiveArrayCritical(v390, 0);
                                    v392.m256i_i32[2] = *(v259 + v392.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v390, v259, 2);
                                    v392.m256i_i64[2] = 4;
                                    v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 32;
                                    v392.m256i_i64[1] = v390;
                                    if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                        v261 = GetPrimitiveArrayCritical(v390, 0);
                                        v392.m256i_i32[2] = *(v261 + v392.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v390, v261, 2);
                                        v392.m256i_i64[2] = 5;
                                        v392.m256i_i64[0] = (int)(v392.m256i_i32[2] << 24);
                                        v392.m256i_i64[1] = v390;
                                        if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                            v263 = GetPrimitiveArrayCritical(v390, 0);
                                            v392.m256i_i32[2] = *(v263 + v392.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v390, v263, 2);
                                            v392.m256i_i64[2] = 6;
                                            v392.m256i_i64[0] = v392.m256i_u8[8] << 16;
                                            v392.m256i_i64[1] = v390;
                                            if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                                v265 = GetPrimitiveArrayCritical(v390, 0);
                                                v392.m256i_i32[2] = *(v265 + v392.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v390, v265, 2);
                                                v392.m256i_i64[2] = 7;
                                                v392.m256i_i64[0] = (int)(v392.m256i_i16[4] << 8);
                                                v392.m256i_i64[1] = v390;
                                                if ((v392.m256i_i32[4] < v390.length) && (v392.m256i_i32[4] >= 0)) {
                                                    v267 = GetPrimitiveArrayCritical(v390, 0);
                                                    v392.m256i_i32[2] = *(v267 + v392.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v390, v267, 2);
                                                    v392.m256i_i64[0] = v392.m256i_u8[8];
                                                    v392.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v392.m256i_u64[1]) = *v392.m256i_i8;
                                                    v392.m256i_i64[0] = v392.m256i_i64[2];
                                                    v392.m256i_i32[2] = 8;
                                                    v269 = new byte[8];
                                                    v392.m256i_i64[1] = v269;
                                                    if (v269 != 0) {
                                                        v416 = 0 + 1;
                                                        while (1) {
                                                            v400 = v397;
                                                            v399 = v399;
                                                            v392.m256i_i64[2] = v269;
                                                            v392.m256i_i32[6] = 0;
                                                            v393 = (int)(SHIBYTE(v392.m256i_i64[1]));
                                                            if (v392.m256i_i32[6] >= v269.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v269, v392.m256i_u32[6], 1, v393);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 1;
                                                            v393 = (int)(SBYTE6(v392.m256i_i64[1]));
                                                            v285 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v285) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 2;
                                                            v393 = (int)(SBYTE5(v392.m256i_i64[1]));
                                                            v287 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v287) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 3;
                                                            v289 = (int)(v392.m256i_i64[1] >>> 32);
                                                            v289 = SBYTE4(v392.m256i_i64[1]);
                                                            v290 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v290) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v289);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 4;
                                                            v292 = v392.m256i_i64[1] >> 24;
                                                            v292 = SBYTE3(v392.m256i_i64[1]);
                                                            v293 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v293) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v292);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 5;
                                                            v295 = v392.m256i_i64[1] >> 16;
                                                            v295 = SBYTE2(v392.m256i_i64[1]);
                                                            v296 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v296) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v295);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 6;
                                                            v298 = v392.m256i_i64[1] >> 8;
                                                            v298 = SBYTE1(v392.m256i_i64[1]);
                                                            v299 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v299) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v298);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 7;
                                                            v393 = (int)(((int)(v392.m256i_i64[1] >>> 32)) >>> 32);
                                                            v393 = (byte)v392.m256i_i64[1];
                                                            v301 = v392.m256i_i64[1].length;
                                                            if ((v392.m256i_i32[6] >= v301) || (v392.m256i_i32[6] < 0)) {
                                                                // goto LABEL_380;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v392.m256i_i64[1], v392.m256i_u32[6], 1, v393);
                                                            v392.m256i_i64[1] = v390;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v392.m256i_i64[1] == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            v392.m256i_i64[1] = v392.m256i_i64[1].doFinal(v392.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v392.m256i_i32[4] = 0;
                                                            if (v392.m256i_i64[1] == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            v305 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[4] >= v305) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v306 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[2] = *(v306 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v306, 2);
                                                            v392.m256i_i64[1] = ((long)v392.m256i_u32[2]) << 56;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v392.m256i_i32[6] = 1;
                                                            v307 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v307) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v308 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v308 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v308, 2);
                                                            v392.m256i_i64[3] = 2;
                                                            v392.m256i_i64[1] = ((long)v392.m256i_u8[16]) << 48;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v309 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v309) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v310 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v310 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v310, 2);
                                                            v392.m256i_i64[3] = 3;
                                                            v392.m256i_i64[1] = ((long)v392.m256i_u8[16]) << 40;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v311 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v311) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v312 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v312 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v312, 2);
                                                            v392.m256i_i64[3] = 4;
                                                            v392.m256i_i64[1] = ((long)v392.m256i_u8[16]) << 32;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v313 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v313) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v314 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v314 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v314, 2);
                                                            v392.m256i_i64[3] = 5;
                                                            v392.m256i_i64[1] = (int)(v392.m256i_i32[4] << 24);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v315 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v315) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v316 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v316 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v316, 2);
                                                            v392.m256i_i64[3] = 6;
                                                            v392.m256i_i64[1] = v392.m256i_u8[16] << 16;
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v317 = v392.m256i_i64[1].length;
                                                            if (v392.m256i_i32[6] >= v317) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[6] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v318 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v318 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v318, 2);
                                                            v392.m256i_i64[3] = 7;
                                                            v392.m256i_i64[1] = (int)(v392.m256i_i16[8] << 8);
                                                            v392.m256i_i64[2] = v392.m256i_i64[1];
                                                            v319 = v392.m256i_i64[1].length;
                                                            if ((v392.m256i_i32[6] >= v319) || (v392.m256i_i32[6] < 0)) {
                                                                // goto LABEL_380;
                                                            }
                                                            v320 = GetPrimitiveArrayCritical(v392.m256i_i64[1], 0);
                                                            v392.m256i_i32[4] = *(v320 + v392.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v392.m256i_i64[1], v320, 2);
                                                            v392.m256i_i64[3] = 255;
                                                            v392.m256i_i64[1] = v392.m256i_u8[16];
                                                            *(v392.m256i_u64[1]) = *v392.m256i_i8;
                                                            v392.m256i_i64[0] = v392.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v321 = 0 + 1;
                                                            }
                                                            if (v392.m256i_i32[2] != 0) {
                                                                if (v229 == 0) {
                                                                    // goto LABEL_392;
                                                                }
                                                                if ((((int)v391) >= v229.length) || (((int)v391) < 0)) {
                                                                    // goto LABEL_380;
                                                                }
                                                                SetLongArrayRegion(v229, (int)v391, 1, v392.m256i_i64[0]);
                                                                v390 = v400;
                                                                v391 = v399;
                                                                if (((int)v400) < ((int)v399)) {
                                                                    if (v321 == 255) {
                                                                    } else {
                                                                        v369 = v321 + 1;
                                                                    }
                                                                    v391 = v400;
                                                                    v372 = v400 + 8;
                                                                    v392.m256i_i32[0] = v400 + 8;
                                                                    // goto LABEL_253;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(36041, v419))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v338 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v419 = v338.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v340 = NewGlobalRef(v419);
                                                                    v332 = sub_46EF4360ED20(a1, 36041, v340);
                                                                }
                                                                v390 = sub_46EF4360F510(a1, v332);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v390 == 0) {
                                                                    // goto LABEL_392;
                                                                }
                                                                if ((((int)v332) >= v390.length) || (((int)v332) < 0)) {
                                                                    // goto LABEL_380;
                                                                }
                                                                SetLongArrayRegion(v229, (int)v332, 1, v392.m256i_i64[0]);
                                                                v390 = v400;
                                                                v391 = v399;
                                                                if (((int)v400) >= ((int)v399)) {
                                                                    hw.ib = v229;
                                                                    v381 = new ConcurrentHashMap();
                                                                    if (v381 != 0) {
                                                                        if (v381 == 0) {
                                                                            // goto LABEL_392;
                                                                        }
                                                                        super.<init>();
                                                                        hw.kb = v381;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v321 == 255) {
                                                                    // goto LABEL_344;
                                                                }
                                                                ++v321;
                                                            }
                                                            // label LABEL_344:
                                                            v398 = 0;
                                                            v399 = v399;
                                                            v391 = v400;
                                                            v402 = v400 + 8;
                                                            v392.m256i_i32[0] = v400 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v231 == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            v390 = v231.substring(v391);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(36045, v418))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v343 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v418 = v343.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v345 = NewGlobalRef(v418);
                                                                v342 = sub_46EF4360ED20(a1, 36045, v345);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v390 == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            v390 = v390.getBytes(v342);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v391 = v416;
                                                            v392.m256i_i64[0] = v390;
                                                            v392.m256i_i32[2] = 0;
                                                            if (v390 == 0) {
                                                                // goto LABEL_392;
                                                            }
                                                            if (v392.m256i_i32[2] >= v390.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[2] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v348 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[0] = *(v348 + v392.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v390, v348, 2);
                                                            v392.m256i_i64[0] = ((long)v392.m256i_u32[0]) << 56;
                                                            v392.m256i_i64[1] = v390;
                                                            v392.m256i_i32[4] = 1;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v350 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v350 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v350, 2);
                                                            v392.m256i_i64[2] = 2;
                                                            v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 48;
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v352 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v352 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v352, 2);
                                                            v392.m256i_i64[2] = 3;
                                                            v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 40;
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v354 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v354 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v354, 2);
                                                            v392.m256i_i64[2] = 4;
                                                            v392.m256i_i64[0] = ((long)v392.m256i_u8[8]) << 32;
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v356 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v356 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v356, 2);
                                                            v392.m256i_i64[2] = 5;
                                                            v392.m256i_i64[0] = (int)(v392.m256i_i32[2] << 24);
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v358 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v358 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v358, 2);
                                                            v392.m256i_i64[2] = 6;
                                                            v392.m256i_i64[0] = v392.m256i_u8[8] << 16;
                                                            v392.m256i_i64[1] = v390;
                                                            if (v392.m256i_i32[4] >= v390.length) {
                                                                // goto LABEL_380;
                                                            }
                                                            if (v392.m256i_i32[4] < 0) {
                                                                // goto LABEL_380;
                                                            }
                                                            v360 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v360 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v360, 2);
                                                            v392.m256i_i64[2] = 7;
                                                            v392.m256i_i64[0] = (int)(v392.m256i_i16[4] << 8);
                                                            v392.m256i_i64[1] = v390;
                                                            if ((v392.m256i_i32[4] >= v390.length) || (v392.m256i_i32[4] < 0)) {
                                                                // goto LABEL_380;
                                                            }
                                                            v362 = GetPrimitiveArrayCritical(v390, 0);
                                                            v392.m256i_i32[2] = *(v362 + v392.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v390, v362, 2);
                                                            *v392.m256i_i8 = v392.m256i_u8[8] | ((int)v392.m256i_u64[0]);
                                                            *(v392.m256i_u64[1]) = *v392.m256i_i8;
                                                            v392.m256i_i64[0] = v392.m256i_i64[2];
                                                            v392.m256i_i32[2] = 8;
                                                            v392.m256i_i64[1] = new byte[8];
                                                            ++v416;
                                                            if (v392.m256i_i64[1] == 0) {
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
                    // goto LABEL_380;
                }
            }
            // label LABEL_392:
            // label LABEL_393:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
