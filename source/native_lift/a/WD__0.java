package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/WD
public class WD {

    private Map m; // Ljava/util/Map;
    private static AY[] M; // [La/AY;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public WD() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41ed5e80  ((La/xC;)La/IR;)
    // lift confidence: low
    public IR z(xC arg0) {
            long v14;
            long v19;
            long v25;

        v14 = Long.valueOf(WD.a ^ 0xCF009D3BC23);
        // [invalid target] WD.a ^ 0xCF009D3BC23[0] = /*value unresolved*/ null;
        v19 = Boolean.valueOf(0x5A400000001);
        if (0x5A400000001 == 0) {
            // goto LABEL_22;
        }
        0x5A400000001[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_22;
        }
        arg0[0] = /*value unresolved*/ null;
        v25 = self.f(arg0);
        return null;
        // label LABEL_22:
    }

    // native EA: 0x46ef41ed6450  ((La/xC;)La/IR;)
    // lift confidence: low
    public IR y(xC arg0) {
            long v14;
            long v19;
            long v25;

        v14 = Long.valueOf(WD.a ^ 0xCF009D3BC23);
        // [invalid target] WD.a ^ 0xCF009D3BC23[0] = /*value unresolved*/ null;
        v19 = Boolean.valueOf(0x7BC00000000);
        if (0x7BC00000000 == 0) {
            // goto LABEL_22;
        }
        0x7BC00000000[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_22;
        }
        arg0[0] = /*value unresolved*/ null;
        v25 = self.f(arg0);
        return null;
        // label LABEL_22:
    }

    // native EA: 0x46ef41ed68c0  ((La/xC;)V)
    // lift confidence: medium
    public void Q(xC arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            boolean v25;
            long v27;
            long v32;
            long v33;
            long v38;
            long v40;
            long v47;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v74;
            long v76;
            long v83;
            long v91;
            long v100;
            long v102;
            long v108;
            long v112;
            long v113;
            long v115;

        v9 = WD.a ^ 0x28D9A30E7E05;
        if (((int)(NativeSupport.raw(61417, v112))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v113 = v38.findStatic();
            return;
            v50 = new Class[2];
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            v59 = MethodType.methodType();
            v61 = new Object[3];
            v61[0] = v38;
            v61[1] = "J";
            v61[2] = v59;
            v112 = InternalUtil.invokeMethodHandle();
            v112 = InternalUtil.spreadOf();
            v67 = NewGlobalRef(v112);
            v112 = sub_46EF4360ED20(env, 61417, v67);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self.m != 0) {
            v115 = self.m.remove(arg0);
            if ((v115 instanceof NG) != 0) {
                v25 = v21 == 0;
                if (v25 || (v115 != 0)) {
                    if (((int)(NativeSupport.raw(61421, v112))) == 0) {
                        v74 = Object.lookup();
                        return;
                        v76 = new Class[3];
                        v76[0] = MethodHandles.Lookup.class;
                        v76[1] = String.class;
                        v76[2] = MethodType.class;
                        v83 = MethodType.methodType();
                        return;
                        v74.findStatic();
                        v91 = new Class[3];
                        v91[0] = Object.class;
                        v91[1] = Long.TYPE;
                        v91[2] = Long.TYPE;
                        v100 = MethodType.methodType();
                        v102 = new Object[3];
                        v102[0] = v74;
                        v102[1] = "\u00dd";
                        v102[2] = v100;
                        v112 = InternalUtil.invokeMethodHandle();
                        v112 = InternalUtil.spreadOf();
                        v108 = NewGlobalRef(v112);
                        v112 = sub_46EF4360ED20(env, 61421, v108);
                    }
                    v27 = new Object[3];
                    v27[0] = v115;
                    v32 = Long.valueOf();
                    v27[1] = v32;
                    v33 = Long.valueOf();
                    v27[2] = v33;
                    InternalUtil.invokeSpread();
                }
                return;
            }
        }
    }

    // native EA: 0x46ef41ed7ce0  ((La/Yr;)V)
    // lift confidence: low
    public void q(Yr arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v26;
            byte v29;
            long v31;
            long v34;
            long v36;
            long v38;
            long v39;
            long v46;
            long v48;
            long v53;
            long v55;
            long v56;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v80;
            long v83;
            long v86;
            int v87;
            long v92;
            long v94;
            long v97;
            long v103;
            long v106;
            long v112;
            long v115;
            long v117;
            long v123;
            long v125;
            long v128;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v145;
            long v152;
            long v157;
            long v160;
            long v168;
            long v170;
            long v176;
            long v190;
            long v191;
            long v192;
            long v197;

        if (WD.class == 0) {
            // goto LABEL_4;
        }
        if (WD.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(61425, v190))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v92 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v94 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v97 = env;
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v94[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v94[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v103 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v191 = v92.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v106 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v112 = GetStaticObjectField(Long.class);
            v106[0] = v112;
            v106[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v117 = new Object[3];
            v117[0] = v92;
            v117[1] = "J";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v190 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v190 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v123 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(a1, 61425, v123);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self.m != 0) {
            v24 = self.m.values();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Collection.class == 0) {
                // goto LABEL_4;
            }
            if (self.iterator == 0) {
                // goto LABEL_4;
            }
            if (v24 != 0) {
                v26 = v24.iterator();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
                while (1) {
                    v192 = 0;
                    if (self.hasNext == 0) {
                        // goto LABEL_4;
                    }
                    if (v26 == 0) {
                        // goto LABEL_169;
                    }
                    v29 = v26.hasNext();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v29 == 0) {
                        break;
                    }
                    if (self.next == 0) {
                        // goto LABEL_4;
                    }
                    v31 = v26.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NG.class == 0) {
                        // goto LABEL_4;
                    }
                    v34 = env;
                    if ((NativeSupport.raw(a1, v31, NG.class)) == 0) {
                        // label LABEL_170:
                        // goto LABEL_4;
                    }
                    if (v20 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(61427, v190))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_115;
                        }
                        if (lookup == 0) {
                            // goto LABEL_115;
                        }
                        v36 = Object.lookup();
                        // goto LABEL_115;
                        v38 = env;
                        if (Class.class == 0) {
                            // goto LABEL_116;
                        }
                        v39 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v38 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_116;
                        }
                        NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
                        v38 = env;
                        if (String.class == 0) {
                            // goto LABEL_116;
                        }
                        NativeSupport.raw(a1, v39, 1, String.class);
                        v38 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_116;
                        }
                        NativeSupport.raw(a1, v39, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_115;
                        }
                        v46 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_115;
                        }
                        // goto LABEL_115;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_115;
                        }
                        v48 = env;
                        if (self.findStatic == 0) {
                            v125 = NativeSupport.raw(a1);
                            // label LABEL_117:
                            v128 = env;
                            if (Pl.class != 0) {
                                if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
                                    if (((int)(NativeSupport.raw(61429, v190))) != 0) {
                                        // goto LABEL_120;
                                    }
                                    v143 = Object.lookup();
                                    v145 = new Class[3];
                                    v145[0] = MethodHandles.Lookup.class;
                                    v145[1] = String.class;
                                    v145[2] = MethodType.class;
                                    v152 = MethodType.methodType();
                                    v143.findStatic();
                                    v157 = new Class[3];
                                    v160 = env;
                                    NativeSupport.raw(a1, v157, 0, Object.class);
                                    v157[1] = Long.TYPE;
                                    v157[2] = Long.TYPE;
                                    v168 = MethodType.methodType();
                                    v170 = new Object[3];
                                    v170[0] = v143;
                                    v170[1] = "J";
                                    v170[2] = v168;
                                    v190 = InternalUtil.invokeMethodHandle();
                                    v190 = InternalUtil.spreadOf();
                                    v176 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(a1, 61429, v176);
                                    // label LABEL_120:
                                    v130 = new Object[3];
                                    v130[0] = v125;
                                    v136 = Long.valueOf();
                                    v130[1] = v136;
                                    v137 = Long.valueOf();
                                    v130[2] = v137;
                                    v141 = InternalUtil.invokeSpread();
                                    if (v141 == 0) {
                                        // goto LABEL_169;
                                    }
                                    Throw(v141);
                                    // goto LABEL_4;
                                }
                            } else {
                                NativeSupport.raw(a1);
                            }
                            Throw(v125);
                            // goto LABEL_4;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v197 = v36.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_115;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_115;
                        }
                        v53 = env;
                        if (Void.TYPE == 0) {
                            // goto LABEL_173;
                        }
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v38 = env;
                        // label LABEL_116:
                        v125 = NativeSupport.raw(a1);
                        // goto LABEL_117;
                        NativeSupport.raw(a1, v55, 0, v56);
                        if (Long.class == 0) {
                            // goto LABEL_115;
                        }
                        v53 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_173:
                            v125 = NativeSupport.raw(a1);
                            // goto LABEL_117;
                        }
                        v61 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v55[1] = v61;
                        v55[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_115;
                        }
                        v64 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_115;
                        }
                        v38 = env;
                        if (Object.class == 0) {
                            // goto LABEL_116;
                        }
                        v66 = NativeSupport.raw(a1, 3, Object.class, 0, v55, v46);
                        v66[0] = v36;
                        v66[1] = "\u00dd";
                        v66[2] = v64;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_115;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_115;
                        }
                        v190 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_115;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_115;
                        }
                        v190 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_115;
                        }
                        v72 = NewGlobalRef(v190);
                        v190 = sub_46EF4360ED20(a1, 61427, v72);
                    }
                    v38 = env;
                    if (Object.class == 0) {
                        // goto LABEL_116;
                    }
                    v74 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v74[0] = v31;
                    if (Long.class == 0) {
                        // goto LABEL_115;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_115;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_115;
                    }
                    v80 = Long.valueOf();
                    v74[1] = v80;
                    // label LABEL_115:
                    v125 = NativeSupport.exceptionOccurred();
                    // goto LABEL_117;
                    v83.method();
                    v86 = env;
                    if (NativeSupport.hasException()) {
                        v125 = NativeSupport.raw(a1);
                        // goto LABEL_117;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_115;
                    }
                    if (Long.TYPE >= 0xFF) {
                    } else {
                        v87 = Long.TYPE + 1;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_4;
                    }
                }
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                if (WD.class == 0) {
                    // goto LABEL_4;
                }
                if (self.m == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Map.class == 0) {
                    // goto LABEL_4;
                }
                if (self.clear == 0) {
                    // goto LABEL_4;
                }
                if (self.m != 0) {
                    self.m.clear();
                    // goto LABEL_4;
                }
            }
        }
        // label LABEL_169:
        // goto LABEL_170;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef41ed9e60  (([Ljava/lang/Object;)La/IR;)
    // lift confidence: low
    private IR f(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallObjectMethodA x10, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x512, ExceptionClear x51, ExceptionOccurred x104, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x118, IsInstanceOf x45, IsSameObject x2, NewGlobalRef x48, NewObjectArray x196, NewStringUTF x98, PopLocalFrame x2, SetObjectArrayEle
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef41ef7b60  ((ZJ)La/o9;)
    // lift confidence: low
    private static o9 lambda$changeElytra$0(boolean arg0, long arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v47;
            long v48;
            long v52;
            long v55;
            long v61;
            long v62;
            long v66;
            long v68;
            long v70;
            long v77;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v102;
            long v104;
            long v111;
            long v113;
            long v117;
            long v121;
            long v124;
            long v127;
            long v129;
            long v135;
            long v137;
            long v139;
            long v146;
            long v154;
            long v162;
            long v165;
            long v167;
            long v173;
            long v175;
            long v180;
            long v181;
            long v185;
            long v193;
            long v195;
            long v196;
            long v203;
            long v205;
            long v209;
            long v213;
            long v215;
            long v218;
            long v220;
            long v226;
            long v228;
            long v234;
            long v235;
            long v239;
            long v241;
            long v243;
            long v246;
            long v250;
            long v255;
            long v262;
            long v265;
            long v267;
            long v273;
            long v275;
            long v281;
            long v282;
            long v286;
            long v287;
            long v289;
            long v291;
            long v294;
            long v298;
            long v303;
            long v308;
            long v311;
            long v313;
            long v319;
            long v322;
            long v324;
            long v329;
            long v330;
            long v334;
            long v335;
            long v338;
            long v340;
            long v347;
            long v352;
            long v361;
            long v363;
            long v369;
            long v372;
            long v374;
            long v381;
            long v386;
            long v394;
            long v396;
            long v402;
            long v407;
            long v409;
            long v421;
            long v425;
            long v427;
            long v429;
            long v431;
            long v439;
            long v445;
            long v449;
            long v455;
            long v457;
            long v461;
            long v463;
            long v465;
            long v472;
            long v477;
            long v487;
            long v489;
            long v493;
            long v495;
            long v500;
            long v501;
            long v505;
            long v513;
            long v515;
            long v522;
            long v527;
            long v536;
            long v538;
            long v544;
            long v546;
            long v551;
            long v552;
            long v556;
            long v559;
            long v560;
            long v562;
            long v563;
            long v566;
            long v568;
            long v575;
            long v576;
            long v577;
            long v580;
            long v582;
            long v584;
            long v585;
            long v586;

        v10 = WD.a ^ arg1;
        if (((int)(NativeSupport.raw(61448, v575))) == 0) {
            v68 = Object.lookup();
            return null;
            v70 = new Class[3];
            v70[0] = MethodHandles.Lookup.class;
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v77 = MethodType.methodType();
            v582 = v68.findStatic();
            return null;
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v68;
            v93[1] = "J";
            v93[2] = v91;
            v575 = InternalUtil.invokeMethodHandle();
            v575 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 61448, v99);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v577 = H5.M();
        if (((int)(NativeSupport.raw(61450, v575))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v101 = Object.lookup();
            // goto LABEL_87;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_272;
            }
            v104 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v27 = env;
            if (String.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v104, 1, String.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v104, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v111 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v113 = env;
            if (self.findStatic == 0) {
                // goto LABEL_315;
            }
            v559 = NativeSupport.raw(a1, aBxes);
            v580 = v101.findStatic();
            // goto LABEL_87;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_272;
            }
            v117 = NativeSupport.raw(a1, 2, Class.class, 0, v559, v111);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v121 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_318;
            }
            v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v117[0] = v124;
            v117[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v27 = env;
            if (Object.class == 0) {
                // goto LABEL_272;
            }
            v129 = NativeSupport.raw(a1, 3, Object.class, 0, v117);
            v129[0] = v101;
            v129[1] = "\u00e5";
            v129[2] = v127;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v575 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v575 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v135 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 61450, v135);
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_272;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v34 = Long.valueOf();
        v28[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v35 = Long.valueOf();
        v28[1] = v35;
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
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (((int)(NativeSupport.raw(61455, v575))) != 0) {
            // goto LABEL_31;
        }
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        if (lookup == 0) {
            // goto LABEL_87;
        }
        v137 = Object.lookup();
        // goto LABEL_87;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_272;
        }
        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v139, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v139, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_87;
        }
        v146 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        // goto LABEL_87;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_87;
        }
        v113 = env;
        if (self.findStatic == 0) {
            // goto LABEL_315;
        }
        NativeSupport.raw(a1, aBxes);
        v137.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (Boolean.class == 0) {
            // goto LABEL_87;
        }
        v121 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_318;
        }
        v580 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_272;
        }
        v154 = NativeSupport.raw(a1, 4, Class.class, 0);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_272;
        }
        NativeSupport.raw(a1, v154, 0, Object.class);
        v154[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        v121 = env;
        if (Long.TYPE == 0) {
            // label LABEL_318:
            v102 = NativeSupport.raw(a1);
            // label LABEL_273:
            v322 = env;
            if ((NativeSupport.raw(a1, v102, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(61459, v575))) == 0) {
                    v338 = Object.lookup();
                    return null;
                    v340 = new Class[3];
                    v340[0] = MethodHandles.Lookup.class;
                    v340[1] = String.class;
                    v340[2] = MethodType.class;
                    v347 = MethodType.methodType();
                    return null;
                    v338.findStatic();
                    return null;
                    v352 = new Class[3];
                    v352[0] = Object.class;
                    v352[1] = Long.TYPE;
                    v352[2] = Long.TYPE;
                    v361 = MethodType.methodType();
                    v363 = new Object[3];
                    v363[0] = v338;
                    v363[1] = "J";
                    v363[2] = v361;
                    v575 = InternalUtil.invokeMethodHandle();
                    v575 = InternalUtil.spreadOf();
                    v369 = NewGlobalRef(v575);
                    v575 = sub_46EF4360ED20(a1, 61459, v369);
                }
                v324 = new Object[3];
                v324[0] = v102;
                v329 = Long.valueOf();
                v324[1] = v329;
                v330 = Long.valueOf();
                v324[2] = v330;
                v334 = InternalUtil.invokeSpread();
                if (v334 != 0) {
                    // label LABEL_286:
                    v335 = env;
                    // label LABEL_489:
                    NativeSupport.raw(a1);
                    return null;
                }
                // goto LABEL_316;
            }
            // label LABEL_488:
            v335 = env;
            // goto LABEL_489;
            // label LABEL_487:
            NativeSupport.raw(a1);
            // goto LABEL_488;
        }
        v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v154[2] = v162;
        v154[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_87;
        }
        v165 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_272;
        }
        v167 = NativeSupport.raw(a1, 3, Object.class, 0, v154, v146);
        v167[0] = v137;
        v167[1] = "\u00dd";
        v167[2] = v165;
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_87;
        }
        v575 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_87;
        }
        v575 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v173 = NewGlobalRef(v575);
        v575 = sub_46EF4360ED20(a1, 61455, v173);
        // label LABEL_31:
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_272;
        }
        v41 = NativeSupport.raw(a1, 4, Object.class, 0, v28);
        v41[0] = v334;
        v41[1] = 0xCC2812BF4DE2F5E7;
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v47 = Long.valueOf();
        v41[2] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v48 = Long.valueOf();
        v41[3] = v48;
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
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (Boolean.class == 0) {
            // goto LABEL_87;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_87;
        }
        v576 = (int)(v52.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (((int)v576) == arg0) {
            if (((int)(NativeSupport.raw(61456, v575))) != 0) {
                // goto LABEL_46;
            }
            // label LABEL_87:
            v102 = NativeSupport.exceptionOccurred();
            // goto LABEL_273;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_272;
            }
            v291 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            // label LABEL_272:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_273;
            NativeSupport.raw(a1, v291, 2, v294);
            if (methodType == 0) {
                // goto LABEL_87;
            }
            v298 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v113 = env;
            v563 = NativeSupport.raw(a1, aBxes);
            v582 = v289.findStatic();
            // goto LABEL_87;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_272;
            }
            v303 = NativeSupport.raw(a1, 2, Class.class, 0, v563, v298);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v121 = env;
            v308 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v303[0] = v308;
            v303[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v311 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v27 = env;
            v313 = NativeSupport.raw(a1, 3, Object.class, 0, v303);
            v313[0] = v289;
            v313[1] = "J";
            v313[2] = v311;
            v575 = InternalUtil.invokeMethodHandle();
            v575 = InternalUtil.spreadOf();
            v319 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 61456, v319);
            // label LABEL_46:
            v27 = env;
            v55 = NativeSupport.raw(a1, 2, Object.class, 0);
            v61 = Long.valueOf();
            v55[0] = v61;
            v62 = Long.valueOf();
            v55[1] = v62;
            v66 = InternalUtil.invokeSpread();
            return null;
            // goto LABEL_87;
            // goto LABEL_272;
            // goto LABEL_87;
            // goto LABEL_272;
            // goto LABEL_318;
            // label LABEL_315:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_273;
        }
        if (((int)(NativeSupport.raw(61460, v575))) == 0) {
            v372 = Object.lookup();
            return null;
            v374 = new Class[3];
            v374[0] = MethodHandles.Lookup.class;
            v374[1] = String.class;
            v374[2] = MethodType.class;
            v381 = MethodType.methodType();
            return null;
            v580 = v372.findStatic();
            v386 = new Class[2];
            v386[0] = Long.TYPE;
            v386[1] = Long.TYPE;
            v394 = MethodType.methodType();
            v396 = new Object[3];
            v396[0] = v372;
            v396[1] = "J";
            v396[2] = v394;
            v575 = InternalUtil.invokeMethodHandle();
            v575 = InternalUtil.spreadOf();
            v402 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 61460, v402);
        }
        v175 = new Object[2];
        v180 = Long.valueOf();
        v175[0] = v180;
        v181 = Long.valueOf();
        v175[1] = v181;
        v185 = InternalUtil.invokeSpread();
        v577 = zP.V();
        if (v185 == 0) {
            // goto LABEL_316;
        }
        v576 = v185.M(v577);
        v577 = zP.g();
        if (v576 == 0) {
            // label LABEL_316:
            // goto LABEL_317;
        }
        v576 = v576.M(v577);
        if (arg0 == 0) {
            if (((int)(NativeSupport.raw(61471, v575))) == 0) {
                v586 = Object.lookup();
                v407 = env;
                NativeSupport.raw(a1, Boolean.class);
                v409 = new Class[1];
                v409[0] = Object.class;
                v585 = MethodType.methodType();
                v421 = new Class[1];
                v421[0] = Pg.class;
                v566 = (int)(((int)(v421 >>> 32)) >>> 32);
                v425 = MethodType.methodType();
                return null;
                v566 = 6;
                v584 = MethodHandleNatives.linkMethodHandleConstant();
                v427 = new Class[1];
                v427[0] = Pg.class;
                v429 = MethodType.methodType();
                return null;
                v431 = new Class[6];
                v431[0] = MethodHandles.Lookup.class;
                v431[1] = String.class;
                v431[2] = MethodType.class;
                v431[3] = MethodType.class;
                v431[4] = MethodHandle.class;
                v431[5] = MethodType.class;
                v439 = MethodType.methodType();
                return null;
                v586.findStatic();
                return null;
                v568 = new Class[0];
                v445 = MethodType.methodType();
                v449 = new Object[6];
                v449[0] = v586;
                v449[1] = "test";
                v449[2] = v445;
                v449[3] = v585;
                v449[4] = v584;
                v449[5] = v429;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v455 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(a1, 61471, v455);
            }
            v457 = new Object[0];
            v461 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(61474, v575))) == 0) {
                v463 = Object.lookup();
                return null;
                v465 = new Class[3];
                v465[0] = MethodHandles.Lookup.class;
                v465[1] = String.class;
                v465[2] = MethodType.class;
                v472 = MethodType.methodType();
                return null;
                v580 = v463.findStatic();
                return null;
                v477 = new Class[4];
                v477[0] = Object.class;
                v477[1] = Object.class;
                v477[2] = Long.TYPE;
                v477[3] = Long.TYPE;
                v487 = MethodType.methodType();
                v489 = new Object[3];
                v489[0] = v463;
                v489[1] = "\u00dd";
                v489[2] = v487;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v493 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(a1, 61474, v493);
            }
            v495 = new Object[4];
            v495[0] = v576;
            v495[1] = v461;
            v500 = Long.valueOf();
            v495[2] = v500;
            v501 = Long.valueOf();
            v495[3] = v501;
            v505 = InternalUtil.invokeSpread();
            // goto LABEL_435;
        }
        if (((int)(NativeSupport.raw(61466, v575))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_244;
            }
            if (lookup == 0) {
                // goto LABEL_244;
            }
            v193 = Object.lookup();
            // goto LABEL_244;
            v195 = env;
            if (Class.class == 0) {
                // goto LABEL_346;
            }
            v196 = NativeSupport.raw(a1, 3, Class.class, 0);
            v195 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v196, 0, MethodHandles.Lookup.class);
            v195 = env;
            if (String.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v196, 1, String.class);
            v195 = env;
            if (MethodType.class == 0) {
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, v196, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_244;
            }
            v203 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_244;
            }
            // goto LABEL_244;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_244;
            }
            v205 = env;
            if (self.findStatic == 0) {
                // goto LABEL_347;
            }
            v560 = NativeSupport.raw(a1, aBxes);
            v580 = v193.findStatic();
            // goto LABEL_244;
            v195 = env;
            if (Class.class == 0) {
                // goto LABEL_346;
            }
            v209 = NativeSupport.raw(a1, 2, Class.class, 0, v560, v203);
            if (Long.class == 0) {
                // goto LABEL_244;
            }
            v213 = env;
            if (Long.TYPE == 0) {
                // label LABEL_443:
                v287 = NativeSupport.raw(a1);
                // goto LABEL_444;
            }
            v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v209[0] = v215;
            v209[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_244;
            }
            v218 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_244;
            }
            v195 = env;
            if (Object.class == 0) {
                // goto LABEL_346;
            }
            v220 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
            v220[0] = v193;
            v220[1] = "\u00e5";
            v220[2] = v218;
            if (InternalUtil.class == 0) {
                // goto LABEL_244;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_244;
            }
            v575 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_244;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_244;
            }
            v575 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_244;
            }
            v226 = NewGlobalRef(v575);
            v575 = sub_46EF4360ED20(a1, 61466, v226);
        }
        v195 = env;
        if (Object.class == 0) {
            // goto LABEL_346;
        }
        v228 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_244;
        }
        if (Long.class == 0) {
            // goto LABEL_244;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_244;
        }
        v234 = Long.valueOf();
        v228[0] = v234;
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        v235 = Long.valueOf();
        v228[1] = v235;
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_244;
        }
        v239 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (((int)(NativeSupport.raw(61468, v575))) != 0) {
            // goto LABEL_233;
        }
        if (Object.class == 0) {
            // goto LABEL_244;
        }
        if (lookup == 0) {
            // goto LABEL_244;
        }
        v241 = Object.lookup();
        // goto LABEL_244;
        v195 = env;
        if (Class.class == 0) {
            // goto LABEL_346;
        }
        v243 = NativeSupport.raw(a1, 3, Class.class, 0);
        v195 = env;
        // label LABEL_346:
        v287 = NativeSupport.raw(a1);
        // goto LABEL_444;
        NativeSupport.raw(a1, v243, 2, v246);
        if (methodType == 0) {
            // goto LABEL_244;
        }
        v250 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        // goto LABEL_244;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_244;
        }
        v205 = env;
        if (self.findStatic == 0) {
            // label LABEL_347:
            v287 = NativeSupport.raw(a1);
            // goto LABEL_444;
        }
        v562 = NativeSupport.raw(a1, aBxes);
        v580 = v241.findStatic();
        // goto LABEL_244;
        v195 = env;
        if (Class.class == 0) {
            // goto LABEL_346;
        }
        v255 = NativeSupport.raw(a1, 4, Class.class, 0, v562, v250);
        v195 = env;
        if (Object.class == 0) {
            // goto LABEL_346;
        }
        NativeSupport.raw(a1, v255, 0, Object.class);
        v255[1] = Object.class;
        if (Long.class == 0) {
            // label LABEL_244:
            v287 = NativeSupport.exceptionOccurred();
            // label LABEL_444:
            v322 = env;
            if (Pl.class == 0) {
                // goto LABEL_487;
            }
            if ((NativeSupport.raw(a1, v287, Pl.class)) == 0) {
                // goto LABEL_488;
            }
            if (((int)(NativeSupport.raw(61470, v575))) == 0) {
                v513 = Object.lookup();
                return null;
                v515 = new Class[3];
                v515[0] = MethodHandles.Lookup.class;
                v515[1] = String.class;
                v515[2] = MethodType.class;
                v522 = MethodType.methodType();
                return null;
                v513.findStatic();
                return null;
                v527 = new Class[3];
                v527[0] = Object.class;
                v527[1] = Long.TYPE;
                v527[2] = Long.TYPE;
                v536 = MethodType.methodType();
                v538 = new Object[3];
                v538[0] = v513;
                v538[1] = "J";
                v538[2] = v536;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v544 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(a1, 61470, v544);
            }
            v546 = new Object[3];
            v546[0] = v287;
            v551 = Long.valueOf();
            v546[1] = v551;
            v552 = Long.valueOf();
            v546[2] = v552;
            v556 = InternalUtil.invokeSpread();
            if (v556 != 0) {
                // goto LABEL_286;
            }
            // label LABEL_485:
            // label LABEL_317:
            return null;
        }
        v213 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_443;
        }
        v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v255[2] = v262;
        v255[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_244;
        }
        v265 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        v195 = env;
        if (Object.class == 0) {
            // goto LABEL_346;
        }
        v267 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
        v267[0] = v241;
        v267[1] = "\u00dd";
        v267[2] = v265;
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_244;
        }
        v575 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_244;
        }
        v575 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        v273 = NewGlobalRef(v575);
        v575 = sub_46EF4360ED20(a1, 61468, v273);
        // label LABEL_233:
        v195 = env;
        if (Object.class == 0) {
            // goto LABEL_346;
        }
        v275 = NativeSupport.raw(a1, 4, Object.class, 0, v228);
        v275[0] = v556;
        v275[1] = 0xCC2812BF4DE2F5E7;
        if (Long.class == 0) {
            // goto LABEL_244;
        }
        if (Long.class == 0) {
            // goto LABEL_244;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_244;
        }
        v281 = Long.valueOf();
        v275[2] = v281;
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        v282 = Long.valueOf();
        v275[3] = v282;
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_244;
        }
        v286 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        // label LABEL_435:
        if ((v22 == 0) || (v286 != 0)) {
            v576 = CPu.W(v286);
            if (v576 != 0) {
                v576 = v576.n();
                return null;
            }
            // goto LABEL_485;
        }
    }

    public static void v(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] g() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41efe310  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41efe320  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2446;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (WD.c == 0) {
            // goto LABEL_206;
        }
        v158 = WD.c.get(v9);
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
        if (WD.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= WD.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(WD.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(WD.b, v40, 2);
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
        if (WD.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = WD.d.get(v158);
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
            if (((int)(NativeSupport.raw(61451, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 61451, v119);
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
            if (((int)(NativeSupport.raw(61454, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 61454, v125);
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
                        if (((int)(NativeSupport.raw(61458, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x440057002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 61458, v155);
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
            if (WD.class == 0) {
                // goto LABEL_185;
            }
            if (WD.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (WD.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, WD.class, WD.d);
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
        if (WD.c == 0) {
            // goto LABEL_206;
        }
        v158 = WD.c.putIfAbsent(v9);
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

    // native EA: 0x46ef41f00600  ((IJIIJ)I)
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

    // native EA: 0x46ef41f00700  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = WD.a(v73);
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

    // native EA: 0x46ef41f01300  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WD.class == 0) {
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
        if (((int)(NativeSupport.raw(61463, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 61463, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(61464, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 61464, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(61467, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 61467, v86);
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

    // native EA: 0x46ef41f02570  ((JJ)I)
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
        if (WD.class == 0) {
            // goto LABEL_138;
        }
        if (WD.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WD.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= WD.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (WD.f[0] != 0) {
            // goto LABEL_7;
        }
        if (WD.class == 0) {
            // goto LABEL_138;
        }
        if (WD.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (WD.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= WD.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((WD.e[0] != 0) && ((WD.e[0] instanceof String) != 0)) {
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
                    v62 = ((-26) + ((v5 >> 35) & 0x7F)) + ((((-26) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = WD.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (WD.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = WD.e[0].toCharArray();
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
                        if (WD.class == 0) {
                            break;
                        }
                        if (WD.f == 0) {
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
                        if (WD.f == 0) {
                            // goto LABEL_135;
                        }
                        WD.f[(int)v6] = v50;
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

    // native EA: 0x46ef41f03430  (()V)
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
            long v95;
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
            Object[] v385 = new Object[2];
            Object[] v387 = new Object[3];
            Object[] v389 = new Object[4];
            Object[] v391 = new Object[4];
            Object[] v393 = new Object[5];
            Object[] v396 = new Object[5];
            Object[] v399 = new Object[5];
            Object[] v402 = new Object[5];
            Object[] v405 = new Object[8];
            Object[] v408 = new Object[8];
            Object[] v411 = new Object[8];
            Object[] v414 = new Object[8];
            Object[] v417 = new Object[8];
            Object[] v420 = new Object[8];
            Object[] v423 = new Object[4];
            Object[] v424 = new Object[7];
            Object[] v426 = new Object[8];
            Object[] v428 = new Object[8];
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
            Object[] v441 = new Object[11];

        if (((int)(NativeSupport.raw(61477, v297))) != 0) {
            if (WD.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x77005E00110020);
            v297 = v35.intern();
            v37 = NewGlobalRef(v297);
            v297 = sub_46EF4360ED20(env, 61477, v37);
            if (WD.e != 0) {
                // label LABEL_7:
                WD.e[0] = v297;
                if (((int)(NativeSupport.raw(61478, v296))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x14005100390028);
                    v296 = v39.intern();
                    v41 = NewGlobalRef(v296);
                    v296 = sub_46EF4360ED20(env, 61478, v41);
                }
                WD.e[1] = v296;
                WD.e[2] = Void.TYPE;
                if (((int)(NativeSupport.raw(61479, v295))) != 0) {
                    if (WD.f != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v295 = v42.intern();
                    v44 = NewGlobalRef(v295);
                    v295 = sub_46EF4360ED20(env, 61479, v44);
                    if (WD.f != 0) {
                        // label LABEL_20:
                        WD.f[2] = v295;
                        if (((int)(NativeSupport.raw(61482, v294))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x6D007B0066001F);
                            v294 = v45.intern();
                            v47 = NewGlobalRef(v294);
                            v294 = sub_46EF4360ED20(env, 61482, v47);
                        }
                        WD.e[3] = v294;
                        if (((int)(NativeSupport.raw(61483, v293))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x22006F000E006B);
                            v293 = v48.intern();
                            v50 = NewGlobalRef(v293);
                            v293 = sub_46EF4360ED20(env, 61483, v50);
                        }
                        WD.e[4] = v293;
                        if (((int)(NativeSupport.raw(61484, v292))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x120025006C0034);
                            v292 = v51.intern();
                            v53 = NewGlobalRef(v292);
                            v292 = sub_46EF4360ED20(env, 61484, v53);
                        }
                        WD.e[5] = v292;
                        if (((int)(NativeSupport.raw(61485, v291))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x3600610004006D);
                            v291 = v54.intern();
                            v56 = NewGlobalRef(v291);
                            v291 = sub_46EF4360ED20(env, 61485, v56);
                        }
                        WD.e[6] = v291;
                        if (((int)(NativeSupport.raw(61486, v290))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x22006A0065003C);
                            v290 = v57.intern();
                            v59 = NewGlobalRef(v290);
                            v290 = sub_46EF4360ED20(env, 61486, v59);
                        }
                        WD.e[7] = v290;
                        WD.e[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(61487, v289))) != 0) {
                            if (WD.f != 0) {
                                // label LABEL_45:
                                WD.f[8] = v289;
                                if (((int)(NativeSupport.raw(61489, v288))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x31004E000F003B);
                                    v288 = v63.intern();
                                    v65 = NewGlobalRef(v288);
                                    v288 = sub_46EF4360ED20(env, 61489, v65);
                                }
                                WD.e[9] = v288;
                                if (((int)(NativeSupport.raw(61490, v287))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x40001002C007C);
                                    v287 = v66.intern();
                                    v68 = NewGlobalRef(v287);
                                    v287 = sub_46EF4360ED20(env, 61490, v68);
                                }
                                WD.e[10] = v287;
                                if (((int)(NativeSupport.raw(61491, v286))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x57004000220031);
                                    v286 = v69.intern();
                                    v71 = NewGlobalRef(v286);
                                    v286 = sub_46EF4360ED20(env, 61491, v71);
                                }
                                WD.e[11] = v286;
                                if (((int)(NativeSupport.raw(61493, v285))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x2C003B00420060);
                                    v285 = v72.intern();
                                    v74 = NewGlobalRef(v285);
                                    v285 = sub_46EF4360ED20(env, 61493, v74);
                                }
                                WD.e[12] = v285;
                                if (((int)(NativeSupport.raw(61494, v284))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v75 = NativeSupport.newString(stack);
                                    v284 = v75.intern();
                                    v77 = NewGlobalRef(v284);
                                    v284 = sub_46EF4360ED20(env, 61494, v77);
                                }
                                WD.e[13] = v284;
                                if (((int)(NativeSupport.raw(61495, v283))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x2C0037007F0072);
                                    v283 = v78.intern();
                                    v80 = NewGlobalRef(v283);
                                    v283 = sub_46EF4360ED20(env, 61495, v80);
                                }
                                WD.e[14] = v283;
                                if (((int)(NativeSupport.raw(61496, v282))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x71003E00690055);
                                    v282 = v81.intern();
                                    v83 = NewGlobalRef(v282);
                                    v282 = sub_46EF4360ED20(env, 61496, v83);
                                }
                                WD.e[15] = v282;
                                if (((int)(NativeSupport.raw(61497, v281))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x1A00600073003B);
                                    v281 = v85.intern();
                                    v87 = NewGlobalRef(v281);
                                    v281 = sub_46EF4360ED20(env, 61497, v87);
                                }
                                WD.e[16] = v281;
                                if (((int)(NativeSupport.raw(61499, v280))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x6F003D0069005B);
                                    v280 = v89.intern();
                                    v91 = NewGlobalRef(v280);
                                    v280 = sub_46EF4360ED20(env, 61499, v91);
                                }
                                WD.e[17] = v280;
                                if (((int)(NativeSupport.raw(61500, v279))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x52004F000A0075);
                                    v279 = v93.intern();
                                    v95 = NewGlobalRef(v279);
                                    v279 = sub_46EF4360ED20(env, 61500, v95);
                                }
                                WD.e[18] = v279;
                                WD.e[19] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(61503, v278))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v104 = NativeSupport.newString(stack);
                                    v278 = v104.intern();
                                    v106 = NewGlobalRef(v278);
                                    v278 = sub_46EF4360ED20(env, 61503, v106);
                                }
                                if (WD.f != 0) {
                                    WD.f[19] = v278;
                                    if (((int)(NativeSupport.raw(61505, v277))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x1F0070000D000F);
                                        v277 = v108.intern();
                                        v110 = NewGlobalRef(v277);
                                        v277 = sub_46EF4360ED20(env, 61505, v110);
                                    }
                                    WD.e[20] = v277;
                                    if (((int)(NativeSupport.raw(61507, v276))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v276 = v112.intern();
                                        v114 = NewGlobalRef(v276);
                                        v276 = sub_46EF4360ED20(env, 61507, v114);
                                    }
                                    WD.e[21] = v276;
                                    if (((int)(NativeSupport.raw(61508, v275))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x5B0077006B001B);
                                        v275 = v116.intern();
                                        v118 = NewGlobalRef(v275);
                                        v275 = sub_46EF4360ED20(env, 61508, v118);
                                    }
                                    WD.e[22] = v275;
                                    if (((int)(NativeSupport.raw(61510, v274))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x7800690001007B);
                                        v274 = v120.intern();
                                        v122 = NewGlobalRef(v274);
                                        v274 = sub_46EF4360ED20(env, 61510, v122);
                                    }
                                    WD.e[23] = v274;
                                    if (((int)(NativeSupport.raw(61511, v273))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x5B0056003E004E);
                                        v273 = v124.intern();
                                        v126 = NewGlobalRef(v273);
                                        v273 = sub_46EF4360ED20(env, 61511, v126);
                                    }
                                    WD.e[24] = v273;
                                    if (((int)(NativeSupport.raw(61512, v272))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x23000B0051002B);
                                        v272 = v128.intern();
                                        v130 = NewGlobalRef(v272);
                                        v272 = sub_46EF4360ED20(env, 61512, v130);
                                    }
                                    WD.e[25] = v272;
                                    if (((int)(NativeSupport.raw(61513, v271))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v271 = v132.intern();
                                        v134 = NewGlobalRef(v271);
                                        v271 = sub_46EF4360ED20(env, 61513, v134);
                                    }
                                    WD.e[26] = v271;
                                    if (((int)(NativeSupport.raw(61515, v270))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v136 = NativeSupport.newString(&0x30029002D0009);
                                        v270 = v136.intern();
                                        v138 = NewGlobalRef(v270);
                                        v270 = sub_46EF4360ED20(env, 61515, v138);
                                    }
                                    WD.e[27] = v270;
                                    if (((int)(NativeSupport.raw(61516, v269))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v140 = NativeSupport.newString(&0x16002C002C0053);
                                        v269 = v140.intern();
                                        v142 = NewGlobalRef(v269);
                                        v269 = sub_46EF4360ED20(env, 61516, v142);
                                    }
                                    WD.e[28] = v269;
                                    if (((int)(NativeSupport.raw(61517, v268))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v144 = NativeSupport.newString(&0x5B005B00190034);
                                        v268 = v144.intern();
                                        v146 = NewGlobalRef(v268);
                                        v268 = sub_46EF4360ED20(env, 61517, v146);
                                    }
                                    WD.e[29] = v268;
                                    if (((int)(NativeSupport.raw(61518, v267))) != 0) {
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
                                        v267 = v148.intern();
                                        v150 = NewGlobalRef(v267);
                                        v267 = sub_46EF4360ED20(env, 61518, v150);
                                    }
                                    WD.e[30] = v267;
                                    if (((int)(NativeSupport.raw(61520, v266))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v266 = v152.intern();
                                        v154 = NewGlobalRef(v266);
                                        v266 = sub_46EF4360ED20(env, 61520, v154);
                                    }
                                    WD.e[31] = v266;
                                    if (((int)(NativeSupport.raw(61522, v265))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v265 = v156.intern();
                                        v158 = NewGlobalRef(v265);
                                        v265 = sub_46EF4360ED20(env, 61522, v158);
                                    }
                                    WD.e[32] = v265;
                                    if (((int)(NativeSupport.raw(61524, v264))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v264 = v160.intern();
                                        v162 = NewGlobalRef(v264);
                                        v264 = sub_46EF4360ED20(env, 61524, v162);
                                    }
                                    WD.e[33] = v264;
                                    if (((int)(NativeSupport.raw(61525, v263))) != 0) {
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
                                        v164 = NativeSupport.newString(stack);
                                        v263 = v164.intern();
                                        v166 = NewGlobalRef(v263);
                                        v263 = sub_46EF4360ED20(env, 61525, v166);
                                    }
                                    WD.e[34] = v263;
                                    if (((int)(NativeSupport.raw(61527, v262))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v262 = v168.intern();
                                        v170 = NewGlobalRef(v262);
                                        v262 = sub_46EF4360ED20(env, 61527, v170);
                                    }
                                    WD.e[35] = v262;
                                    if (((int)(NativeSupport.raw(61529, v261))) != 0) {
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
                                        v172 = NativeSupport.newString(stack);
                                        v261 = v172.intern();
                                        v174 = NewGlobalRef(v261);
                                        v261 = sub_46EF4360ED20(env, 61529, v174);
                                    }
                                    WD.e[36] = v261;
                                    if (((int)(NativeSupport.raw(61533, v260))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v260 = v176.intern();
                                        v178 = NewGlobalRef(v260);
                                        v260 = sub_46EF4360ED20(env, 61533, v178);
                                    }
                                    WD.e[37] = v260;
                                    if (((int)(NativeSupport.raw(61536, v259))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v259 = v180.intern();
                                        v182 = NewGlobalRef(v259);
                                        v259 = sub_46EF4360ED20(env, 61536, v182);
                                    }
                                    WD.e[38] = v259;
                                    if (((int)(NativeSupport.raw(61538, v258))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v184 = NativeSupport.newString(stack);
                                        v258 = v184.intern();
                                        v186 = NewGlobalRef(v258);
                                        v258 = sub_46EF4360ED20(env, 61538, v186);
                                    }
                                    WD.e[39] = v258;
                                    if (((int)(NativeSupport.raw(61561, v257))) != 0) {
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
                                        v257 = v188.intern();
                                        v190 = NewGlobalRef(v257);
                                        v257 = sub_46EF4360ED20(env, 61561, v190);
                                    }
                                    WD.e[40] = v257;
                                    if (((int)(NativeSupport.raw(61565, v256))) != 0) {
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
                                        v192 = NativeSupport.newString(stack);
                                        v256 = v192.intern();
                                        v194 = NewGlobalRef(v256);
                                        v256 = sub_46EF4360ED20(env, 61565, v194);
                                    }
                                    WD.e[41] = v256;
                                    if (((int)(NativeSupport.raw(61566, v255))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v196 = NativeSupport.newString(stack);
                                        v255 = v196.intern();
                                        v198 = NewGlobalRef(v255);
                                        v255 = sub_46EF4360ED20(env, 61566, v198);
                                    }
                                    WD.e[42] = v255;
                                    if (((int)(NativeSupport.raw(61570, v254))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v254 = v200.intern();
                                        v202 = NewGlobalRef(v254);
                                        v254 = sub_46EF4360ED20(env, 61570, v202);
                                    }
                                    WD.e[43] = v254;
                                    if (((int)(NativeSupport.raw(61574, v253))) != 0) {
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
                                        v204 = NativeSupport.newString(stack);
                                        v253 = v204.intern();
                                        v206 = NewGlobalRef(v253);
                                        v253 = sub_46EF4360ED20(env, 61574, v206);
                                    }
                                    WD.e[44] = v253;
                                    if (((int)(NativeSupport.raw(61577, v252))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v252 = v208.intern();
                                        v210 = NewGlobalRef(v252);
                                        v252 = sub_46EF4360ED20(env, 61577, v210);
                                    }
                                    WD.e[45] = v252;
                                    if (((int)(NativeSupport.raw(61578, v251))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v212 = NativeSupport.newString(stack);
                                        v251 = v212.intern();
                                        v214 = NewGlobalRef(v251);
                                        v251 = sub_46EF4360ED20(env, 61578, v214);
                                    }
                                    WD.e[46] = v251;
                                    if (((int)(NativeSupport.raw(61580, v250))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v216 = NativeSupport.newString(stack);
                                        v250 = v216.intern();
                                        v218 = NewGlobalRef(v250);
                                        v250 = sub_46EF4360ED20(env, 61580, v218);
                                    }
                                    WD.e[47] = v250;
                                    if (((int)(NativeSupport.raw(61582, v249))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v220 = NativeSupport.newString(stack);
                                        v249 = v220.intern();
                                        v222 = NewGlobalRef(v249);
                                        v249 = sub_46EF4360ED20(env, 61582, v222);
                                    }
                                    WD.e[48] = v249;
                                    if (((int)(NativeSupport.raw(61585, v248))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        v248 = v224.intern();
                                        v226 = NewGlobalRef(v248);
                                        v248 = sub_46EF4360ED20(env, 61585, v226);
                                    }
                                    WD.e[49] = v248;
                                    if (((int)(NativeSupport.raw(61586, v247))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v228 = NativeSupport.newString(stack);
                                        v247 = v228.intern();
                                        v230 = NewGlobalRef(v247);
                                        v247 = sub_46EF4360ED20(env, 61586, v230);
                                    }
                                    WD.e[50] = v247;
                                    if (((int)(NativeSupport.raw(61587, v246))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v232 = NativeSupport.newString(stack);
                                        v246 = v232.intern();
                                        v234 = NewGlobalRef(v246);
                                        v246 = sub_46EF4360ED20(env, 61587, v234);
                                    }
                                    WD.e[51] = v246;
                                    if (((int)(NativeSupport.raw(61588, v245))) != 0) {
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
                                        v236 = NativeSupport.newString(stack);
                                        v245 = v236.intern();
                                        v238 = NewGlobalRef(v245);
                                        v245 = sub_46EF4360ED20(env, 61588, v238);
                                    }
                                    WD.e[52] = v245;
                                    if (((int)(NativeSupport.raw(61589, v244))) != 0) {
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
                                        v240 = NativeSupport.newString(stack);
                                        v244 = v240.intern();
                                        v242 = NewGlobalRef(v244);
                                        v244 = sub_46EF4360ED20(env, 61589, v242);
                                    }
                                    WD.e[53] = v244;
                                    return;
                                }
                                // label LABEL_175:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(stack);
                            v289 = v60.intern();
                            v62 = NewGlobalRef(v289);
                            v289 = sub_46EF4360ED20(env, 61487, v62);
                            if (WD.f != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_175;
                    }
                }
                // goto LABEL_175;
            }
        }
        // goto LABEL_175;
    }

    // native EA: 0x46ef41f08ac0  ((JJ)Ljava/lang/Class;)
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

        v53 = WD.a(arg0);
        v54 = v53;
        if (WD.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= WD.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((WD.e[0] == 0) || (v15 = WD.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((WD.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (WD.class == 0) {
            // goto LABEL_41;
        }
        if (WD.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (WD.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, WD.class, WD.f);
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
        if (WD.class == 0) {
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
        if (WD.class == 0) {
            // goto LABEL_41;
        }
        if (WD.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, WD.class, WD.e);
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

    // native EA: 0x46ef41f092a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41f09720  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (WD.class == 0) {
            // goto LABEL_4;
        }
        if (WD.a == 0) {
            // goto LABEL_4;
        }
        v30 = WD.a(arg0);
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
                if (WD.class == 0) {
                    // goto LABEL_4;
                }
                if (WD.b == 0) {
                    // goto LABEL_4;
                }
                v30 = WD.b(v30);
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

    // native EA: 0x46ef41f09b00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (WD.class == 0) {
            // goto LABEL_4;
        }
        if (WD.a == 0) {
            // goto LABEL_4;
        }
        v150 = WD.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WD.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (WD.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= WD.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (WD.e[0] != 0) {
            v16 = WD.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (WD.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (WD.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < WD.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (WD.f[0] != 0) {
                        v150 = WD.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (WD.f[0] != 0) {
                            v150 = WD.f[0].substring(v151);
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
                            if (WD.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WD.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = WD.b(v150);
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
                            if (WD.f[0] != 0) {
                                v150 = WD.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (WD.f[0] != 0) {
                                    v150 = WD.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (WD.f[0] != 0) {
                                        v150 = WD.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = WD.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (WD.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = WD.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (WD.e == 0) {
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
                                                if (WD.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                WD.e[(int)v151] = v124;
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
                                                        if (WD.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (WD.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = WD.b(v150);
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
                                            if (WD.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WD.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(61502, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 61502, v94);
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
                                                if (((int)(NativeSupport.raw(61506, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 61506, v148);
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
                                            if (WD.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = WD.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = WD.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (WD.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (WD.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = WD.b(&0x3732F1C0B5D47);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = WD.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (WD.class == 0) {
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
        v108 = WD.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (WD.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = WD.e[0].getKey();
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

    // native EA: 0x46ef41f0bae0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41f0c260  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (WD.class == 0) {
            // goto LABEL_4;
        }
        if (WD.a == 0) {
            // goto LABEL_4;
        }
        v37 = WD.a(arg0);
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
                if (WD.class == 0) {
                    // goto LABEL_4;
                }
                if (WD.b == 0) {
                    // goto LABEL_4;
                }
                v37 = WD.b(v37);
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

    // native EA: 0x46ef41f0c6c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (WD.class == 0) {
            // goto LABEL_4;
        }
        if (WD.a == 0) {
            // goto LABEL_4;
        }
        v315 = WD.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WD.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (WD.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= WD.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((WD.e[0] == 0) || (v16 = WD.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = WD.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (WD.e[0] != 0) {
                v315 = WD.e[0].getKey();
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
        if (WD.class == 0) {
            // goto LABEL_4;
        }
        if (WD.b == 0) {
            // goto LABEL_4;
        }
        v315 = WD.b(v315);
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
                if (WD.class == 0) {
                    // goto LABEL_4;
                }
                if (WD.b == 0) {
                    // goto LABEL_4;
                }
                v315 = WD.b(v315);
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
        if (WD.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (WD.a == 0) {
                // goto LABEL_4;
            }
            v315 = WD.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(61528, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 61528, v105);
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
                v315 = WD.b(&0x3732F1C0B5D47);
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
                            if (WD.class == 0) {
                                // goto LABEL_4;
                            }
                            if (WD.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = WD.b(v315);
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
                        if (WD.e == 0) {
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
                        if (WD.e == 0) {
                            // goto LABEL_289;
                        }
                        WD.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(61532, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 61532, v172);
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
                        if (((int)(NativeSupport.raw(61535, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 61535, v197);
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
                        if (WD.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WD.e[0].getName();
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
                        if (WD.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = WD.e[0].getName();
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
                                if (((int)(NativeSupport.raw(61539, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 61539, v223);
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
                        if (WD.class == 0) {
                            // goto LABEL_4;
                        }
                        if (WD.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = WD.b(&0x3732F1C0B5D47);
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
            if (WD.class == 0) {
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

    // native EA: 0x46ef41f0fbe0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 216)) > 0x23) || (, !(_bittest64(&0x800002001, (int)(v139 + 40))))) {
            if (((int)v139) != 75) {
                if (WD.class == 0) {
                    // goto LABEL_19;
                }
                if (WD.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (WD.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, WD.class, WD.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (WD.e == 0) {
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
                v139 = NativeSupport.raw(a1, WD.class, WD.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (WD.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, WD.class, WD.a, arg4);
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
                                    if (v139 == 74) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 221) {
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
        if (WD.class == 0) {
            // goto LABEL_19;
        }
        if (WD.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, WD.class, WD.c, arg4);
        v20 = env;
        if (WD.e == 0) {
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
        v139 = NativeSupport.raw(a1, WD.class, WD.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (WD.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, WD.class, WD.a, arg4);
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
                            case 229:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 216:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 75:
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
        if (((int)(NativeSupport.raw(61550, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 61550, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(61551, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 61551, v111);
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
        if (((int)(NativeSupport.raw(61552, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 61552, v114);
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

    // native EA: 0x46ef41f119f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = WD.a(arg0);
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

    // native EA: 0x46ef41f12070  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (WD.class == 0) {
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
        if (WD.class == 0) {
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
        if (((int)(NativeSupport.raw(61556, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 61556, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(61558, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 61558, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(61560, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 61560, v79);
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
            super.<init>(v86, WD.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41f13220  (()V)
    // lift confidence: low
    private static void _14bd288a52ccdc9f5dcaa410f82b5d5f() {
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
            long v77;
            long v84;
            long v87;
            long v89;
            long v95;
            long v96;
            long v98;
            long v99;
            long v101;
            int v103;
            int v105;
            long v112;
            long v117;
            long v119;
            long v120;
            long v122;
            long v130;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            int v154;
            int v162;
            int v168;
            int v170;
            int v172;
            long v174;
            int v175;
            long v177;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            int v186;
            int v190;
            long v191;
            int v192;
            long v193;
            int v194;
            long v195;
            int v196;
            long v197;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v205;
            int v206;
            long v213;
            long v218;
            long v220;
            long v223;
            long v224;
            long v226;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            int v246;
            int v247;
            long v256;
            long v264;
            long v265;
            long v266;
            long v267;
            long v270;
            long v281;
            long v283;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            int v320;
            Object[] v321 = new Object[2];
            Object[] v323 = new Object[2];
            Object[] v325 = new Object[4];
            Object[] v327 = new Object[4];
            Object[] v328 = new Object[17];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v264 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v264 == 0) {
            // goto LABEL_274;
        }
        v264 = v264.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.pi == 0) {
            // goto LABEL_4;
        }
        v264 = odd.pi(v264);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WD.class == 0) {
            // goto LABEL_4;
        }
        if (WD.a == 0) {
            // goto LABEL_4;
        }
        WD.a = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = WD.a ^ 0xC3902B577F0;
        v264 = (int)(((WD.a ^ 0xC3902B577F0) >> 32) >>> 32);
        v264 = 54;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v264 = new Object[(int)v264];
        if (v264 == 0) {
            // goto LABEL_4;
        }
        if (WD.e == 0) {
            // goto LABEL_4;
        }
        WD.e = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v264 = 54;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v264 = new String[(int)v264];
        if (v264 == 0) {
            // goto LABEL_4;
        }
        if (WD.f == 0) {
            // goto LABEL_4;
        }
        WD.f = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WD.a == 0) {
            // goto LABEL_4;
        }
        WD.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v264 = 4;
        if (AY.class == 0) {
            // goto LABEL_4;
        }
        v264 = new AY[(int)v264];
        if (v264 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v266.m256i_i64[0] = v26;
        v266.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v266.m256i_i64[0] == 0) {
            // goto LABEL_274;
        }
        super.<init>(v266.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (WD.class == 0) {
            // goto LABEL_4;
        }
        if (WD.d == 0) {
            // goto LABEL_4;
        }
        WD.d = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v266.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(61567, v285))) == 0) {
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
            v77 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v77[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v84 = GetStaticObjectField(Long.class);
            v77[1] = v84;
            v77[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v87 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v89 = new Object[3];
            v89[0] = v60;
            v89[1] = "J";
            v89[2] = v87;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v285 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v285 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v95 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 61567, v95);
        }
        v32 = new Object[3];
        v32[0] = v264;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(61569, v291))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v96 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v291 = v96.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v98 = NewGlobalRef(v291);
            v42 = sub_46EF4360ED20(a1, 61569, v98);
        }
        v264 = Cipher.getInstance(v42);
        v265 = (int)(((int)(v264 >>> 32)) >>> 32);
        v265 = 2;
        if (((int)(NativeSupport.raw(61573, v290))) != 0) {
        } else {
            __rdtsc();
            v99 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v290 = v99.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v290);
            v47 = sub_46EF4360ED20(a1, 61573, v101);
        }
        v266.m256i_i64[0] = v47;
        v266.m256i_i64[0] = SecretKeyFactory.getInstance(v266);
        v266.m256i_i32[2] = 8;
        v51 = new byte[8];
        v266.m256i_i64[1] = v51;
        if (v51 != 0) {
            v266.m256i_i64[2] = v51;
            v266.m256i_i32[6] = 0;
            v53 = HIBYTE(WD.a);
            v267 = (int)(((int)(v53 >>> 32)) >>> 32);
            v267 = (byte)v53;
            if ((v266.m256i_i32[6] >= v51.length) || (v266.m256i_i32[6] < 0)) {
                // label LABEL_262:
                // goto LABEL_275;
            }
            NativeSupport.setByteArrayRegion(v51, v266.m256i_u32[6], 1, v267);
            do {
                v266.m256i_i64[2] = v266.m256i_i64[1];
                v266.m256i_i32[6] = 1;
                v267 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v266.m256i_i64[1] == 0) {
                    // goto LABEL_274;
                }
                v105 = v266.m256i_i64[1].length;
                if ((v266.m256i_i32[6] >= v105) || (v266.m256i_i32[6] < 0)) {
                    // goto LABEL_262;
                }
                NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                if (0 >= 0xFF) {
                    v320 = *v266.m256i_i8;
                    *v266.m256i_i8 = v320;
                } else {
                    v103 = 0 + 1;
                }
                v266.m256i_i32[4] = ++v56;
                v266.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v266.m256i_i64[2] = new DESKeySpec();
            if (v266.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v266.m256i_u64[2]) = *(v266.m256i_u64[1]);
            v266.m256i_i64[1] = v266.m256i_i64[3];
            v266.m256i_i64[2] = v266.m256i_i64[3];
            v266.m256i_i64[3] = v266.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v266.m256i_i64[2] == 0) {
                // goto LABEL_274;
            }
            super.<init>(v266.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v266.m256i_i64[0] == 0) {
                // goto LABEL_274;
            }
            v266.m256i_i64[0] = v266.m256i_i64[0].generateSecret(v266.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v112 = new IvParameterSpec();
            v266.m256i_i64[1] = v112;
            if (v112 == 0) {
                // goto LABEL_4;
            }
            v266.m256i_i64[2] = v112;
            v266.m256i_i32[6] = 8;
            v266.m256i_i64[3] = new byte[8];
            if (v266.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v266.m256i_i64[2] == 0) {
                // goto LABEL_274;
            }
            super.<init>(v266.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v264 == 0) {
                // label LABEL_274:
                // label LABEL_275:
                // goto LABEL_4;
            }
            v264.init(v265);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v264 = 6;
            v117 = new long[6];
            if (v117 == 0) {
                // goto LABEL_4;
            }
            v264 = 0;
            if (((int)(NativeSupport.raw(61576, v289))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v120 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v289 = v120.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v122 = NewGlobalRef(v289);
                v119 = sub_46EF4360ED20(a1, 61576, v122);
            }
            v264 = sub_46EF4360F510(a1, v119);
            v265 = 0;
            v266.m256i_i32[0] = 8;
            // label LABEL_135:
            v270 = v264;
            v283 = 8;
            if (v119 == 0) {
                // goto LABEL_274;
            }
            v264 = v119.substring(v265);
            if (((int)(NativeSupport.raw(61579, v288))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v131 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v288 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v133 = NewGlobalRef(v288);
                v130 = sub_46EF4360ED20(a1, 61579, v133);
            }
            if (v264 != 0) {
                v264 = v264.getBytes(v130);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v265 = 0;
                v266.m256i_i64[0] = v264;
                v266.m256i_i32[2] = 0;
                if (v264 != 0) {
                    if ((v266.m256i_i32[2] < v264.length) && (v266.m256i_i32[2] >= 0)) {
                        v137 = GetPrimitiveArrayCritical(v264, 0);
                        v266.m256i_i32[0] = *(v137 + v266.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v264, v137, 2);
                        v266.m256i_i64[0] = ((long)v266.m256i_u32[0]) << 56;
                        v266.m256i_i64[1] = v264;
                        v266.m256i_i32[4] = 1;
                        if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                            v139 = GetPrimitiveArrayCritical(v264, 0);
                            v266.m256i_i32[2] = *(v139 + v266.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v264, v139, 2);
                            v266.m256i_i64[2] = 2;
                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 48;
                            v266.m256i_i64[1] = v264;
                            if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                v141 = GetPrimitiveArrayCritical(v264, 0);
                                v266.m256i_i32[2] = *(v141 + v266.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v264, v141, 2);
                                v266.m256i_i64[2] = 3;
                                v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 40;
                                v266.m256i_i64[1] = v264;
                                if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                    v143 = GetPrimitiveArrayCritical(v264, 0);
                                    v266.m256i_i32[2] = *(v143 + v266.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v264, v143, 2);
                                    v266.m256i_i64[2] = 4;
                                    v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 32;
                                    v266.m256i_i64[1] = v264;
                                    if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                        v145 = GetPrimitiveArrayCritical(v264, 0);
                                        v266.m256i_i32[2] = *(v145 + v266.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v264, v145, 2);
                                        v266.m256i_i64[2] = 5;
                                        v266.m256i_i64[0] = (int)(v266.m256i_i32[2] << 24);
                                        v266.m256i_i64[1] = v264;
                                        if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                            v147 = GetPrimitiveArrayCritical(v264, 0);
                                            v266.m256i_i32[2] = *(v147 + v266.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v264, v147, 2);
                                            v266.m256i_i64[2] = 6;
                                            v266.m256i_i64[0] = v266.m256i_u8[8] << 16;
                                            v266.m256i_i64[1] = v264;
                                            if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                                v149 = GetPrimitiveArrayCritical(v264, 0);
                                                v266.m256i_i32[2] = *(v149 + v266.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v264, v149, 2);
                                                v266.m256i_i64[2] = 7;
                                                v266.m256i_i64[0] = (int)(v266.m256i_i16[4] << 8);
                                                v266.m256i_i64[1] = v264;
                                                if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                                    v151 = GetPrimitiveArrayCritical(v264, 0);
                                                    v266.m256i_i32[2] = *(v151 + v266.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v264, v151, 2);
                                                    v266.m256i_i64[0] = v266.m256i_u8[8];
                                                    v266.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v266.m256i_u64[1]) = *v266.m256i_i8;
                                                    v266.m256i_i64[0] = v266.m256i_i64[2];
                                                    v266.m256i_i32[2] = 8;
                                                    v153 = new byte[8];
                                                    v266.m256i_i64[1] = v153;
                                                    if (v153 != 0) {
                                                        v154 = 0 + 1;
                                                        while (1) {
                                                            v281 = v283;
                                                            v270 = v270;
                                                            v266.m256i_i64[2] = v153;
                                                            v266.m256i_i32[6] = 0;
                                                            v267 = (int)(SHIBYTE(v266.m256i_i64[1]));
                                                            v168 = jni_558(a1);
                                                            if (v266.m256i_i32[6] >= v168) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v153, v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 1;
                                                            v267 = (int)(SBYTE6(v266.m256i_i64[1]));
                                                            v170 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v170) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 2;
                                                            v267 = (int)(SBYTE5(v266.m256i_i64[1]));
                                                            v172 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v172) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 3;
                                                            v174 = (int)(v266.m256i_i64[1] >>> 32);
                                                            v174 = SBYTE4(v266.m256i_i64[1]);
                                                            v175 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v175) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v174);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 4;
                                                            v177 = v266.m256i_i64[1] >> 24;
                                                            v177 = SBYTE3(v266.m256i_i64[1]);
                                                            v178 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v178) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v177);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 5;
                                                            v180 = v266.m256i_i64[1] >> 16;
                                                            v180 = SBYTE2(v266.m256i_i64[1]);
                                                            v181 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v181) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v180);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 6;
                                                            v183 = v266.m256i_i64[1] >> 8;
                                                            v183 = SBYTE1(v266.m256i_i64[1]);
                                                            v184 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v184) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v183);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 7;
                                                            v267 = (int)(((int)(v266.m256i_i64[1] >>> 32)) >>> 32);
                                                            v267 = (byte)v266.m256i_i64[1];
                                                            v186 = v266.m256i_i64[1].length;
                                                            if ((v266.m256i_i32[6] >= v186) || (v266.m256i_i32[6] < 0)) {
                                                                // goto LABEL_262;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[1] = v264;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v266.m256i_i64[1] == 0) {
                                                                // goto LABEL_274;
                                                            }
                                                            v266.m256i_i64[1] = v266.m256i_i64[1].doFinal(v266.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v266.m256i_i32[4] = 0;
                                                            if (v266.m256i_i64[1] == 0) {
                                                                // goto LABEL_274;
                                                            }
                                                            v190 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[4] >= v190) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[2] = *(v191 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v191, 2);
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u32[2]) << 56;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 1;
                                                            v192 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v192) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v193 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v193, 2);
                                                            v266.m256i_i64[3] = 2;
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u8[16]) << 48;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v194 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v194) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v195 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v195, 2);
                                                            v266.m256i_i64[3] = 3;
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u8[16]) << 40;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v196 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v196) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v197 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v197, 2);
                                                            v266.m256i_i64[3] = 4;
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u8[16]) << 32;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v198 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v198) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v199 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v199, 2);
                                                            v266.m256i_i64[3] = 5;
                                                            v266.m256i_i64[1] = (int)(v266.m256i_i32[4] << 24);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v200 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v200) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v201 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v201, 2);
                                                            v266.m256i_i64[3] = 6;
                                                            v266.m256i_i64[1] = v266.m256i_u8[16] << 16;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v202 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v202) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v203 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v203, 2);
                                                            v266.m256i_i64[3] = 7;
                                                            v266.m256i_i64[1] = (int)(v266.m256i_i16[8] << 8);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v204 = v266.m256i_i64[1].length;
                                                            if ((v266.m256i_i32[6] >= v204) || (v266.m256i_i32[6] < 0)) {
                                                                // goto LABEL_262;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v205 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v205, 2);
                                                            v266.m256i_i64[3] = 255;
                                                            v266.m256i_i64[1] = v266.m256i_u8[16];
                                                            *(v266.m256i_u64[1]) = *v266.m256i_i8;
                                                            v266.m256i_i64[0] = v266.m256i_i64[2];
                                                            if (v103 >= 0xFF) {
                                                            } else {
                                                                v206 = v103 + 1;
                                                            }
                                                            if (v266.m256i_i32[2] != 0) {
                                                                if (v117 == 0) {
                                                                    // goto LABEL_274;
                                                                }
                                                                if ((((int)v265) >= v117.length) || ((v265 & 0x80000000) != 0)) {
                                                                    // goto LABEL_262;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v265, 1, v266.m256i_i64[0]);
                                                                v264 = v281;
                                                                v265 = v270;
                                                                if (((int)v281) < ((int)v270)) {
                                                                    if (v206 == 255) {
                                                                    } else {
                                                                        v246 = v206 + 1;
                                                                    }
                                                                    v265 = v281;
                                                                    v247 = v281 + 8;
                                                                    v266.m256i_i32[0] = v281 + 8;
                                                                    // goto LABEL_135;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(61581, v287))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v218 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v287 = v218.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v220 = NewGlobalRef(v287);
                                                                    v213 = sub_46EF4360ED20(a1, 61581, v220);
                                                                }
                                                                v264 = sub_46EF4360F510(a1, v213);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v264 == 0) {
                                                                    // goto LABEL_274;
                                                                }
                                                                if ((((int)v213) >= v264.length) || ((v213 & 0x80000000) != 0)) {
                                                                    // goto LABEL_262;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v213, 1, v266.m256i_i64[0]);
                                                                v264 = v281;
                                                                v265 = v270;
                                                                if (((int)v281) >= ((int)v270)) {
                                                                    WD.b = v117;
                                                                    v256 = new ConcurrentHashMap();
                                                                    if (v256 != 0) {
                                                                        if (v256 == 0) {
                                                                            // goto LABEL_274;
                                                                        }
                                                                        super.<init>();
                                                                        WD.c = v256;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v206 == 255) {
                                                                    // goto LABEL_226;
                                                                }
                                                                ++v206;
                                                            }
                                                            // label LABEL_226:
                                                            v281 = 0;
                                                            v270 = v270;
                                                            v265 = v281;
                                                            v162 = v281 + 8;
                                                            v266.m256i_i32[0] = v281 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v119 == 0) {
                                                                // goto LABEL_274;
                                                            }
                                                            v264 = v119.substring(v265);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(61583, v286))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v224 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v286 = v224.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v226 = NewGlobalRef(v286);
                                                                v223 = sub_46EF4360ED20(a1, 61583, v226);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v264 == 0) {
                                                                // goto LABEL_274;
                                                            }
                                                            v264 = v264.getBytes(v223);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v265 = v154;
                                                            v266.m256i_i64[0] = v264;
                                                            v266.m256i_i32[2] = 0;
                                                            if (v264 == 0) {
                                                                // goto LABEL_274;
                                                            }
                                                            if (v266.m256i_i32[2] >= v264.length) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[2] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v229 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[0] = *(v229 + v266.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v264, v229, 2);
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u32[0]) << 56;
                                                            v266.m256i_i64[1] = v264;
                                                            v266.m256i_i32[4] = 1;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v231 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v231 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v231, 2);
                                                            v266.m256i_i64[2] = 2;
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 48;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v233 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v233 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v233, 2);
                                                            v266.m256i_i64[2] = 3;
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 40;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v235 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v235 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v235, 2);
                                                            v266.m256i_i64[2] = 4;
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 32;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v237 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v237 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v237, 2);
                                                            v266.m256i_i64[2] = 5;
                                                            v266.m256i_i64[0] = (int)(v266.m256i_i32[2] << 24);
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v239 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v239, 2);
                                                            v266.m256i_i64[2] = 6;
                                                            v266.m256i_i64[0] = v266.m256i_u8[8] << 16;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_262;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_262;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v241 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v241, 2);
                                                            v266.m256i_i64[2] = 7;
                                                            v266.m256i_i64[0] = (int)(v266.m256i_i16[4] << 8);
                                                            v266.m256i_i64[1] = v264;
                                                            if ((v266.m256i_i32[4] >= v264.length) || (v266.m256i_i32[4] < 0)) {
                                                                // goto LABEL_262;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v243 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v243, 2);
                                                            *v266.m256i_i8 = v266.m256i_u8[8] | ((int)v266.m256i_u64[0]);
                                                            *(v266.m256i_u64[1]) = *v266.m256i_i8;
                                                            v266.m256i_i64[0] = v266.m256i_i64[2];
                                                            v266.m256i_i32[2] = 8;
                                                            v266.m256i_i64[1] = new byte[8];
                                                            v154 = v154 + 1;
                                                            if (v266.m256i_i64[1] == 0) {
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
                    // goto LABEL_262;
                }
            }
            // goto LABEL_274;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
