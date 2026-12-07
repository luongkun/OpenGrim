package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/po
public class po {

    private static int u; // I
    private C0i O; // La/C0i;
    private ev I; // La/ev;
    private ja o; // La/ja;
    private tt r; // La/tt;
    private Tb m; // La/Tb;
    private boolean l; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public po() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3efa0330  (()La/tt;)
    // lift confidence: high
    public tt j() {
            return self.r;
    }

    // native EA: 0x46ef3efa0430  (()La/Tb;)
    // lift confidence: high
    public Tb u() {
            return self.m;
    }

    // native EA: 0x46ef3efa0530  (()La/C0i;)
    // lift confidence: high
    public C0i q() {
            return self.O;
    }

    public ja g() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3efa0630  (()Z)
    // lift confidence: low
    public boolean G() {
            long v5;
            long v7;
            long v10;
            long v14;
            long v17;

        if (self == 0) {
            v5 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_9;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_8;
            }
        }
        if (po.class == 0) {
            // label LABEL_8:
            v7 = NativeSupport.exceptionOccurred();
            // goto LABEL_10;
        }
        v5 = env;
        NativeSupport.raw(a1, self, self.r);
        return false;
        // goto LABEL_8;
        // label LABEL_9:
        v7 = NativeSupport.raw(a1);
        // label LABEL_10:
        v10 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_18;
        }
        if ((NativeSupport.raw(a1, v7, Pl.class)) == 0) {
            // label LABEL_18:
            v14 = env;
            // goto LABEL_19;
        }
        v17 = po.a(v7);
        if (v17 != 0) {
            v14 = env;
            // label LABEL_19:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef3efa0890  ((Ljava/lang/String;Ljava/util/function/Consumer;)V)
    // lift confidence: medium
    public void U(String arg0, Consumer arg1) {
            long v11;
            long v13;
            long v17;
            long v22;
            long v26;
            long v30;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v45;
            long v50;
            long v51;
            long v55;
            long v71;
            long v72;
            long v74;
            long v79;
            long v82;
            long v89;
            long v95;
            long v98;
            long v101;
            long v107;
            long v109;
            long v115;
            long v129;
            long v138;
            long v140;
            long v145;
            long v150;
            long v158;
            long v163;
            long v170;
            long v174;
            long v180;
            long v182;
            long v184;
            long v191;
            long v196;
            long v202;
            long v205;
            long v207;
            long v211;
            long v213;
            long v215;
            long v222;
            long v227;
            long v230;
            long v239;
            long v241;
            long v245;
            long v249;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v271;
            long v274;

        v11 = po.a ^ 0x43E109819F04;
        v269 = po.a ^ 0x43E109819F04;
        if (((int)(NativeSupport.raw(22426, v263))) == 0) {
            v267 = Object.lookup();
            return;
            new Class[0];
            v265 = MethodType.methodType();
            v264 = new Class[1];
            v264[0] = String.class;
            v249 = (int)(((int)(v264 >>> 32)) >>> 32);
            v71 = MethodType.methodType();
            v249 = 6;
            v72 = MethodHandleNatives.linkMethodHandleConstant();
            v74 = new Class[0];
            v274 = MethodType.methodType();
            v79 = new Class[6];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v79[3] = MethodType.class;
            v79[4] = MethodHandle.class;
            v79[5] = MethodType.class;
            v89 = MethodType.methodType();
            v264 = v267.findStatic();
            return;
            v95 = new Class[1];
            v95[0] = String.class;
            v98 = MethodType.methodType();
            v101 = new Object[6];
            v101[0] = v267;
            v101[1] = "get";
            v101[2] = v98;
            v101[3] = v265;
            v101[4] = v72;
            v101[5] = v274;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 22426, v107);
        }
        v13 = new Object[1];
        v13[0] = arg0;
        v17 = InternalUtil.invokeSpread();
        v268 = CompletableFuture.supplyAsync(v17);
        if (((int)(NativeSupport.raw(22427, v263))) == 0) {
            v109 = Object.lookup();
            v115 = new Class[2];
            v115[0] = Object.class;
            v115[1] = Object.class;
            v267 = MethodType.methodType();
            v129 = new Class[4];
            v129[0] = Long.TYPE;
            v129[1] = Consumer.class;
            v129[2] = Nh.class;
            v129[3] = Throwable.class;
            v138 = MethodType.methodType();
            v140 = MethodHandleNatives.linkMethodHandleConstant();
            v145 = new Class[2];
            v145[0] = Nh.class;
            v145[1] = Throwable.class;
            v265 = MethodType.methodType();
            return;
            v150 = new Class[6];
            v150[0] = MethodHandles.Lookup.class;
            v150[1] = String.class;
            v150[2] = MethodType.class;
            v150[3] = MethodType.class;
            v150[4] = MethodHandle.class;
            v150[5] = MethodType.class;
            v158 = MethodType.methodType();
            return;
            v109.findStatic();
            return;
            v163 = new Class[3];
            v163[0] = po.class;
            v163[1] = Long.TYPE;
            v163[2] = Consumer.class;
            v170 = MethodType.methodType();
            v174 = new Object[6];
            v174[0] = v109;
            v174[1] = "accept";
            v174[2] = v170;
            v174[3] = v267;
            v174[4] = v140;
            v174[5] = v265;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 22427, v180);
        }
        v22 = new Object[3];
        v22[0] = self;
        v26 = Long.valueOf();
        v22[1] = v26;
        v22[2] = arg1;
        v30 = InternalUtil.invokeSpread();
        v31 = po.a ^ 0x611059D201DD;
        v271 = po.a ^ 0x611059D201DD;
        if (((int)(NativeSupport.raw(22428, v263))) == 0) {
            v182 = Object.lookup();
            return;
            v184 = new Class[3];
            v184[0] = MethodHandles.Lookup.class;
            v184[1] = String.class;
            v184[2] = MethodType.class;
            v191 = MethodType.methodType();
            return;
            v266 = v182.findStatic();
            return;
            v196 = new Class[2];
            v202 = GetStaticObjectField(Long.class);
            v196[0] = v202;
            v196[1] = Long.TYPE;
            v205 = MethodType.methodType();
            v207 = new Object[3];
            v207[0] = v182;
            v207[1] = "d";
            v207[2] = v205;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v211 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 22428, v211);
        }
        v33 = new Object[2];
        v38 = Long.valueOf();
        v33[0] = v38;
        v39 = Long.valueOf();
        v33[1] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(22429, v263))) == 0) {
            v213 = Object.lookup();
            return;
            v215 = new Class[3];
            v215[0] = MethodHandles.Lookup.class;
            v215[1] = String.class;
            v215[2] = MethodType.class;
            v222 = MethodType.methodType();
            return;
            v213.findStatic();
            return;
            v227 = new Class[3];
            v230 = env;
            NativeSupport.raw(a1, v227, 0, Object.class);
            v227[1] = Long.TYPE;
            v227[2] = Long.TYPE;
            v239 = MethodType.methodType();
            v241 = new Object[3];
            v241[0] = v213;
            v241[1] = "\u00d4";
            v241[2] = v239;
            v263 = InternalUtil.invokeMethodHandle();
            v263 = InternalUtil.spreadOf();
            v245 = NewGlobalRef(v263);
            v263 = sub_46EF4360ED20(a1, 22429, v245);
        }
        v45 = new Object[3];
        v45[0] = v43;
        v50 = Long.valueOf();
        v45[1] = v50;
        v51 = Long.valueOf();
        v45[2] = v51;
        v55 = InternalUtil.invokeSpread();
        if (v268 != 0) {
            v268 = v268.whenCompleteAsync(v30);
        }
    }

    // native EA: 0x46ef3efa3570  ((La/Nh;La/wX;)V)
    // lift confidence: low
    public void N(Nh arg0, wX arg1) {
            long v10;
            long v15;

        v10 = new tt();
        if (v10 == 0) {
            return;
        }
        if (v10 == 0) {
            // goto LABEL_29;
        }
        super.<init>(arg0, arg1);
        if (self == 0) {
        }
        self.r = v10;
        v15 = new Tb();
        if (v15 == 0) {
            return;
        }
        if (self == 0) {
        }
        if (v15 == 0) {
            // label LABEL_29:
            return;
        }
        super.<init>(self.r);
        self.m = v15;
        if (self.O != 0) {
            self.O.D();
            return;
        }
        // goto LABEL_29;
    }

    // native EA: 0x46ef3efa3b60  (()V)
    // lift confidence: high
    public void O() {
        self.r = 0;
        self.m = 0;
        if (self.O != 0) {
            self.O.D();
        }
    }

    // native EA: 0x46ef3efa3e80  ((La/wX;)V)
    // lift confidence: low
    public void H(wX arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v29;
            long v32;
            long v37;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v67;
            long v68;
            long v71;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            byte v87;
            long v89;
            long v90;
            long v92;
            long v94;
            long v99;
            long v100;
            long v104;
            long v105;
            long v108;
            long v110;
            long v117;
            long v122;
            long v131;
            long v133;
            long v139;
            long v141;
            long v148;
            long v150;
            long v155;
            long v156;
            long v161;
            long v163;
            long v166;
            long v167;
            long v170;
            long v173;
            long v179;
            long v183;
            long v187;
            long v189;
            long v190;

        v9 = po.a ^ 0x14006C43820C;
        if (((int)(NativeSupport.raw(22430, v187))) == 0) {
            v27 = Object.lookup();
            return;
            v29 = new Class[3];
            v32 = env;
            NativeSupport.raw(a1, v29, 0, MethodHandles.Lookup.class);
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v37 = MethodType.methodType();
            v27.findStatic();
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v27;
            v55[1] = "d";
            v55[2] = v53;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 22430, v61);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v189 = v21.intValue();
        v190 = v189;
        if (v189 != 0) {
            // goto LABEL_19;
            // goto LABEL_67;
        }
        // goto LABEL_54;
        v67 = env;
        if (NullPointerException.class == 0) {
            v68 = NativeSupport.raw(a1);
            // label LABEL_73:
            v71 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
                    v87 = v68 instanceof Pl;
                    // label LABEL_98:
                    if (v87 != 0) {
                        // label LABEL_100:
                        if (((int)(NativeSupport.raw(22432, v187))) == 0) {
                            v108 = Object.lookup();
                            return;
                            v110 = new Class[3];
                            v110[0] = MethodHandles.Lookup.class;
                            v110[1] = String.class;
                            v110[2] = MethodType.class;
                            v117 = MethodType.methodType();
                            return;
                            v108.findStatic();
                            return;
                            v122 = new Class[3];
                            v122[0] = Object.class;
                            v122[1] = Long.TYPE;
                            v122[2] = Long.TYPE;
                            v131 = MethodType.methodType();
                            v133 = new Object[3];
                            v133[0] = v108;
                            v133[1] = "d";
                            v133[2] = v131;
                            v187 = InternalUtil.invokeMethodHandle();
                            v187 = InternalUtil.spreadOf();
                            v139 = NewGlobalRef(v187);
                            v187 = sub_46EF4360ED20(a1, 22432, v139);
                        }
                        v94 = new Object[3];
                        v94[0] = v68;
                        v99 = Long.valueOf();
                        v94[1] = v99;
                        v100 = Long.valueOf();
                        v94[2] = v100;
                        v104 = InternalUtil.invokeSpread();
                        if (v104 == 0) {
                            // label LABEL_164:
                            return;
                        }
                        v105 = env;
                        // label LABEL_114:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_113:
                    v105 = env;
                    // goto LABEL_114;
                }
                if (((int)(NativeSupport.raw(22431, v187))) != 0) {
                    // label LABEL_76:
                    v74 = env;
                    v75 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v75[0] = v68;
                    if (Long.class == 0) {
                        // goto LABEL_95;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_95;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_95;
                    }
                    v81 = Long.valueOf();
                    v75[1] = v81;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    v82 = Long.valueOf();
                    v75[2] = v82;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_95;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_95;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_95;
                    }
                    v86 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    if (v86 == 0) {
                        // goto LABEL_169;
                    }
                    Throw();
                    // goto LABEL_95;
                    // label LABEL_163:
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_96;
                }
                if (Object.class == 0) {
                    // goto LABEL_95;
                }
                if (lookup == 0) {
                    // goto LABEL_95;
                }
                v89 = Object.lookup();
                // goto LABEL_95;
                v74 = env;
                if (Class.class == 0) {
                    // goto LABEL_163;
                }
                v141 = NativeSupport.raw(a1, 3, Class.class, 0);
                v74 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
                v74 = env;
                if (String.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v141, 1, String.class);
                v74 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v141, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_95;
                }
                v148 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
                // goto LABEL_95;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_95;
                }
                v150 = env;
                if (self.findStatic == 0) {
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_96;
                }
                v183 = NativeSupport.raw(a1, aBxes);
                v89.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
                v155 = env;
                v156 = NativeSupport.raw(a1, 3, Class.class, 0, v183, v148);
                v155 = env;
                NativeSupport.raw(a1, v156, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_162;
                }
                v161 = env;
                if (Long.TYPE == 0) {
                    v167 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v156[1] = v163;
                v156[2] = Long.TYPE;
                // label LABEL_162:
                // label LABEL_183:
                if ((v167 instanceof Pl) == 0) {
                    v105 = env;
                    // goto LABEL_114;
                }
                // goto LABEL_100;
                v155 = env;
                v173 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
                v173[0] = v89;
                v173[1] = "d";
                v173[2] = v166;
                v187 = InternalUtil.invokeMethodHandle();
                v187 = InternalUtil.spreadOf();
                v179 = NewGlobalRef(v187);
                v187 = sub_46EF4360ED20(a1, 22431, v179);
                // goto LABEL_76;
                // goto LABEL_162;
                v167 = NativeSupport.raw(a1);
                // goto LABEL_183;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_113;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_54:
        if (v167.r == 0) {
            return;
        }
        if (self == 0) {
            v170 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_95:
                v90 = NativeSupport.exceptionOccurred();
                // label LABEL_96:
                v92 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_113;
                }
                v87 = NativeSupport.raw(a1, v90, Pl.class);
                // goto LABEL_98;
            }
        }
        if (po.class == 0) {
            // goto LABEL_95;
        }
        if (self.r == 0) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (tt.class == 0) {
            // goto LABEL_95;
        }
        if (self.i == 0) {
            // goto LABEL_95;
        }
        if (self.r != 0) {
            self.r.i(arg0);
            // label LABEL_19:
            if (self.O != 0) {
                self.O.D();
                return;
            }
            // goto LABEL_164;
            // label LABEL_67:
            // goto LABEL_19;
            // goto LABEL_95;
        }
        // label LABEL_169:
        v170 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_95;
        // label LABEL_171:
        v90 = NativeSupport.raw(a1);
        // goto LABEL_96;
        v68 = NativeSupport.exceptionOccurred();
        // goto LABEL_73;
    }

    // native EA: 0x46ef3efa5fd0  ((La/_J;)V)
    // lift confidence: low
    public void m(_J arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v30;
            long v32;
            long v35;
            long v40;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            long v67;
            long v70;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            byte v87;
            long v89;
            long v90;
            long v92;
            long v94;
            long v99;
            long v100;
            long v104;
            long v105;
            long v108;
            long v110;
            long v117;
            long v122;
            long v131;
            long v133;
            long v139;
            long v141;
            long v148;
            long v150;
            long v155;
            long v156;
            long v161;
            long v163;
            long v166;
            long v167;
            long v169;
            long v173;
            long v179;
            long v183;
            long v187;
            long v189;
            long v190;

        v9 = po.a ^ 0x42FACE56E4B2;
        if (((int)(NativeSupport.raw(22433, v187))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v40 = MethodType.methodType();
            v30.findStatic();
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v30;
            v58[1] = "d";
            v58[2] = v56;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 22433, v64);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v189 = v21.intValue();
        v190 = v189;
        if (v189 != 0) {
            // goto LABEL_19;
            v66 = env;
            if (NullPointerException.class == 0) {
                v67 = NativeSupport.raw(a1);
                // label LABEL_70:
                v70 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
                        v87 = v67 instanceof Pl;
                        // label LABEL_98:
                        if (v87 != 0) {
                            // label LABEL_100:
                            if (((int)(NativeSupport.raw(22435, v187))) == 0) {
                                v108 = Object.lookup();
                                return;
                                v110 = new Class[3];
                                v110[0] = MethodHandles.Lookup.class;
                                v110[1] = String.class;
                                v110[2] = MethodType.class;
                                v117 = MethodType.methodType();
                                return;
                                v108.findStatic();
                                return;
                                v122 = new Class[3];
                                v122[0] = Object.class;
                                v122[1] = Long.TYPE;
                                v122[2] = Long.TYPE;
                                v131 = MethodType.methodType();
                                v133 = new Object[3];
                                v133[0] = v108;
                                v133[1] = "d";
                                v133[2] = v131;
                                v187 = InternalUtil.invokeMethodHandle();
                                v187 = InternalUtil.spreadOf();
                                v139 = NewGlobalRef(v187);
                                v187 = sub_46EF4360ED20(a1, 22435, v139);
                            }
                            v94 = new Object[3];
                            v94[0] = v67;
                            v99 = Long.valueOf();
                            v94[1] = v99;
                            v100 = Long.valueOf();
                            v94[2] = v100;
                            v104 = InternalUtil.invokeSpread();
                            if (v104 == 0) {
                                // label LABEL_167:
                                return;
                            }
                            v105 = env;
                            // label LABEL_114:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_113:
                        v105 = env;
                        // goto LABEL_114;
                    }
                    if (((int)(NativeSupport.raw(22434, v187))) != 0) {
                        // label LABEL_73:
                        v73 = env;
                        v74 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v74[0] = v67;
                        if (Long.class == 0) {
                            // goto LABEL_95;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_95;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_95;
                        }
                        v80 = Long.valueOf();
                        v74[1] = v80;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_95;
                        }
                        v81 = Long.valueOf();
                        v74[2] = v81;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_95;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_95;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_95;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_95;
                        }
                        v85 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_95;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_95;
                        }
                        if (v85 == 0) {
                            // goto LABEL_169;
                        }
                        Throw();
                        // goto LABEL_95;
                        // label LABEL_163:
                        v90 = NativeSupport.raw(a1);
                        // goto LABEL_96;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_95;
                    }
                    if (lookup == 0) {
                        // goto LABEL_95;
                    }
                    v89 = Object.lookup();
                    // goto LABEL_95;
                    v73 = env;
                    if (Class.class == 0) {
                        // goto LABEL_163;
                    }
                    v141 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v73 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_163;
                    }
                    NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
                    v73 = env;
                    if (String.class == 0) {
                        // goto LABEL_163;
                    }
                    NativeSupport.raw(a1, v141, 1, String.class);
                    v73 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_163;
                    }
                    NativeSupport.raw(a1, v141, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_95;
                    }
                    v148 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    // goto LABEL_95;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_95;
                    }
                    v150 = env;
                    if (self.findStatic == 0) {
                        v90 = NativeSupport.raw(a1);
                        // goto LABEL_96;
                    }
                    v183 = NativeSupport.raw(a1, aBxes);
                    v89.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    v155 = env;
                    v156 = NativeSupport.raw(a1, 3, Class.class, 0, v183, v148);
                    v155 = env;
                    NativeSupport.raw(a1, v156, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_162;
                    }
                    v161 = env;
                    if (Long.TYPE == 0) {
                        v167 = NativeSupport.raw(a1);
                        // goto LABEL_183;
                    }
                    v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v156[1] = v163;
                    v156[2] = Long.TYPE;
                    // label LABEL_162:
                    // label LABEL_183:
                    if ((v167 instanceof Pl) == 0) {
                        v105 = env;
                        // goto LABEL_114;
                    }
                    // goto LABEL_100;
                    v155 = env;
                    v173 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
                    v173[0] = v89;
                    v173[1] = "d";
                    v173[2] = v166;
                    v187 = InternalUtil.invokeMethodHandle();
                    v187 = InternalUtil.spreadOf();
                    v179 = NewGlobalRef(v187);
                    v187 = sub_46EF4360ED20(a1, 22434, v179);
                    // goto LABEL_73;
                    // goto LABEL_162;
                    v167 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_19:
            if (v167.r == 0) {
                return;
            }
            if (self == 0) {
                v169 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_171;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_95:
                    v90 = NativeSupport.exceptionOccurred();
                    // label LABEL_96:
                    v92 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_113;
                    }
                    v87 = NativeSupport.raw(a1, v90, Pl.class);
                    // goto LABEL_98;
                }
            }
            if (po.class == 0) {
                // goto LABEL_95;
            }
            if (self.r == 0) {
                // goto LABEL_95;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (tt.class == 0) {
                // goto LABEL_95;
            }
            if (self.e == 0) {
                // goto LABEL_95;
            }
            if (self.r != 0) {
                self.r.e(arg0);
                // goto LABEL_32;
                // goto LABEL_95;
            }
            // label LABEL_169:
            v169 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_95;
            // label LABEL_171:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_96;
            v67 = NativeSupport.exceptionOccurred();
            // goto LABEL_70;
        }
        // label LABEL_32:
        if (self.O != 0) {
            self.O.D();
            return;
        }
        // goto LABEL_167;
    }

    // native EA: 0x46ef3efa80e0  ((La/NN;)V)
    // lift confidence: low
    public void k(NN arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v29;
            long v32;
            long v37;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v67;
            long v68;
            long v71;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            byte v87;
            long v89;
            long v90;
            long v92;
            long v94;
            long v99;
            long v100;
            long v104;
            long v105;
            long v108;
            long v110;
            long v117;
            long v122;
            long v131;
            long v133;
            long v139;
            long v141;
            long v148;
            long v150;
            long v155;
            long v156;
            long v161;
            long v163;
            long v166;
            long v167;
            long v170;
            long v173;
            long v179;
            long v183;
            long v187;
            long v189;
            long v190;

        v9 = po.a ^ 0x5EFA298CC7EA;
        if (((int)(NativeSupport.raw(22436, v187))) == 0) {
            v27 = Object.lookup();
            return;
            v29 = new Class[3];
            v32 = env;
            NativeSupport.raw(a1, v29, 0, MethodHandles.Lookup.class);
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v37 = MethodType.methodType();
            v27.findStatic();
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v27;
            v55[1] = "d";
            v55[2] = v53;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 22436, v61);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v189 = v21.intValue();
        v190 = v189;
        if (v189 != 0) {
            // goto LABEL_19;
            // goto LABEL_67;
        }
        // goto LABEL_54;
        v67 = env;
        if (NullPointerException.class == 0) {
            v68 = NativeSupport.raw(a1);
            // label LABEL_73:
            v71 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
                    v87 = v68 instanceof Pl;
                    // label LABEL_98:
                    if (v87 != 0) {
                        // label LABEL_100:
                        if (((int)(NativeSupport.raw(22438, v187))) == 0) {
                            v108 = Object.lookup();
                            return;
                            v110 = new Class[3];
                            v110[0] = MethodHandles.Lookup.class;
                            v110[1] = String.class;
                            v110[2] = MethodType.class;
                            v117 = MethodType.methodType();
                            return;
                            v108.findStatic();
                            return;
                            v122 = new Class[3];
                            v122[0] = Object.class;
                            v122[1] = Long.TYPE;
                            v122[2] = Long.TYPE;
                            v131 = MethodType.methodType();
                            v133 = new Object[3];
                            v133[0] = v108;
                            v133[1] = "d";
                            v133[2] = v131;
                            v187 = InternalUtil.invokeMethodHandle();
                            v187 = InternalUtil.spreadOf();
                            v139 = NewGlobalRef(v187);
                            v187 = sub_46EF4360ED20(a1, 22438, v139);
                        }
                        v94 = new Object[3];
                        v94[0] = v68;
                        v99 = Long.valueOf();
                        v94[1] = v99;
                        v100 = Long.valueOf();
                        v94[2] = v100;
                        v104 = InternalUtil.invokeSpread();
                        if (v104 == 0) {
                            // label LABEL_164:
                            return;
                        }
                        v105 = env;
                        // label LABEL_114:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_113:
                    v105 = env;
                    // goto LABEL_114;
                }
                if (((int)(NativeSupport.raw(22437, v187))) != 0) {
                    // label LABEL_76:
                    v74 = env;
                    v75 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v75[0] = v68;
                    if (Long.class == 0) {
                        // goto LABEL_95;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_95;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_95;
                    }
                    v81 = Long.valueOf();
                    v75[1] = v81;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    v82 = Long.valueOf();
                    v75[2] = v82;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_95;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_95;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_95;
                    }
                    v86 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_95;
                    }
                    if (v86 == 0) {
                        // goto LABEL_169;
                    }
                    Throw();
                    // goto LABEL_95;
                    // label LABEL_163:
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_96;
                }
                if (Object.class == 0) {
                    // goto LABEL_95;
                }
                if (lookup == 0) {
                    // goto LABEL_95;
                }
                v89 = Object.lookup();
                // goto LABEL_95;
                v74 = env;
                if (Class.class == 0) {
                    // goto LABEL_163;
                }
                v141 = NativeSupport.raw(a1, 3, Class.class, 0);
                v74 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
                v74 = env;
                if (String.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v141, 1, String.class);
                v74 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v141, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_95;
                }
                v148 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
                // goto LABEL_95;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_95;
                }
                v150 = env;
                if (self.findStatic == 0) {
                    v90 = NativeSupport.raw(a1);
                    // goto LABEL_96;
                }
                v183 = NativeSupport.raw(a1, aBxes);
                v89.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_95;
                }
                v155 = env;
                v156 = NativeSupport.raw(a1, 3, Class.class, 0, v183, v148);
                v155 = env;
                NativeSupport.raw(a1, v156, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_162;
                }
                v161 = env;
                if (Long.TYPE == 0) {
                    v167 = NativeSupport.raw(a1);
                    // goto LABEL_183;
                }
                v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v156[1] = v163;
                v156[2] = Long.TYPE;
                // label LABEL_162:
                // label LABEL_183:
                if ((v167 instanceof Pl) == 0) {
                    v105 = env;
                    // goto LABEL_114;
                }
                // goto LABEL_100;
                v155 = env;
                v173 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
                v173[0] = v89;
                v173[1] = "d";
                v173[2] = v166;
                v187 = InternalUtil.invokeMethodHandle();
                v187 = InternalUtil.spreadOf();
                v179 = NewGlobalRef(v187);
                v187 = sub_46EF4360ED20(a1, 22437, v179);
                // goto LABEL_76;
                // goto LABEL_162;
                v167 = NativeSupport.raw(a1);
                // goto LABEL_183;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_113;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_54:
        if (v167.r == 0) {
            return;
        }
        if (self == 0) {
            v170 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_95:
                v90 = NativeSupport.exceptionOccurred();
                // label LABEL_96:
                v92 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_113;
                }
                v87 = NativeSupport.raw(a1, v90, Pl.class);
                // goto LABEL_98;
            }
        }
        if (po.class == 0) {
            // goto LABEL_95;
        }
        if (self.r == 0) {
            // goto LABEL_95;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_95;
        }
        if (tt.class == 0) {
            // goto LABEL_95;
        }
        if (self.J == 0) {
            // goto LABEL_95;
        }
        if (self.r != 0) {
            self.r.J(arg0);
            // label LABEL_19:
            if (self.O != 0) {
                self.O.D();
                return;
            }
            // goto LABEL_164;
            // label LABEL_67:
            // goto LABEL_19;
            // goto LABEL_95;
        }
        // label LABEL_169:
        v170 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_95;
        // label LABEL_171:
        v90 = NativeSupport.raw(a1);
        // goto LABEL_96;
        v68 = NativeSupport.exceptionOccurred();
        // goto LABEL_73;
    }

    // native EA: 0x46ef3efaa200  (()V)
    // lift confidence: low
    public void Z() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            int v24;
            long v27;
            long v29;
            long v36;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v63;
            byte v64;
            long v66;
            long v69;
            long v72;
            long v73;
            long v79;
            long v82;
            long v84;
            long v86;
            long v87;
            long v88;
            byte v92;
            long v94;
            long v97;
            long v100;
            long v104;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v123;
            long v124;
            long v126;
            long v128;
            long v134;
            long v135;
            long v139;
            long v141;
            long v143;
            long v150;
            long v155;
            long v158;
            long v166;
            long v168;
            long v174;
            long v177;
            long v179;
            long v185;
            long v187;
            long v193;

        if (((int)(NativeSupport.raw(22439, v193))) == 0) {
            v27 = Object.lookup();
            return;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            v27.findStatic();
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v27;
            v55[1] = "d";
            v55[2] = v53;
            v193 = InternalUtil.invokeMethodHandle();
            v193 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 22439, v61);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 != 0) {
            // goto LABEL_18;
        }
        // goto LABEL_53;
        v63 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_61;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_53:
        v63 = env;
        v64 = NativeSupport.raw(a1, self, self.l);
        if (v64 != 0) {
            return;
        }
        // label LABEL_18:
        v24 = yu.v();
        self.l = v24;
        return;
        // goto LABEL_60;
        // label LABEL_61:
        v66 = NativeSupport.raw(a1);
        // goto LABEL_62;
        // label LABEL_60:
        v66 = NativeSupport.exceptionOccurred();
        // label LABEL_62:
        v69 = env;
        if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
            v88 = env;
            // label LABEL_78:
            v92 = NativeSupport.raw(a1, v66, Pl.class);
            // goto LABEL_108;
        }
        if (((int)(NativeSupport.raw(22440, v193))) != 0) {
            // goto LABEL_65;
        }
        if (Object.class == 0) {
            // goto LABEL_82;
        }
        if (lookup == 0) {
            // goto LABEL_82;
        }
        v94 = Object.lookup();
        // goto LABEL_82;
        v72 = env;
        if (Class.class == 0) {
            // goto LABEL_105;
        }
        v97 = NativeSupport.raw(a1, 3, Class.class, 0);
        v72 = env;
        // label LABEL_105:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_106;
        NativeSupport.raw(a1, v97, 2, v100);
        if (methodType == 0) {
            // goto LABEL_82;
        }
        v104 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        // goto LABEL_82;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_82;
        }
        v106 = env;
        if (self.findStatic == 0) {
            v87 = NativeSupport.raw(a1);
            // goto LABEL_106;
        }
        v187 = NativeSupport.raw(a1, aBxes);
        v94.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if (Pl.class == 0) {
            v139 = NativeSupport.exceptionOccurred();
            // goto LABEL_120;
        }
        v111 = env;
        if (Class.class == 0) {
            // goto LABEL_169;
        }
        v112 = NativeSupport.raw(a1, 3, Class.class, 0, v187, v104);
        v111 = env;
        if (Object.class == 0) {
            // goto LABEL_169;
        }
        NativeSupport.raw(a1, v112, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_104;
        }
        v117 = env;
        if (Long.TYPE == 0) {
            v124 = NativeSupport.raw(a1);
            // goto LABEL_170;
        }
        v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v112[1] = v119;
        v112[2] = Long.TYPE;
        // label LABEL_104:
        // label LABEL_170:
        v88 = env;
        // goto LABEL_78;
        v111 = env;
        if (Object.class == 0) {
            // label LABEL_169:
            v124 = NativeSupport.raw(a1);
            // goto LABEL_170;
        }
        v179 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
        v179[0] = v94;
        v179[1] = "d";
        v179[2] = v123;
        if (InternalUtil.class == 0) {
            // goto LABEL_104;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_104;
        }
        v193 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_104;
        }
        v193 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        v185 = NewGlobalRef(v193);
        v193 = sub_46EF4360ED20(a1, 22440, v185);
        // label LABEL_65:
        v72 = env;
        if (Object.class == 0) {
            // goto LABEL_105;
        }
        v73 = NativeSupport.raw(a1, 3, Object.class, 0);
        v73[0] = v124;
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.class == 0) {
            // goto LABEL_82;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_82;
        }
        v79 = Long.valueOf();
        v73[1] = v79;
        // label LABEL_82:
        v87 = NativeSupport.exceptionOccurred();
        // goto LABEL_106;
        v84 = v82.method();
        v86 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v84 != 0) {
                Throw(v84);
            } else {
                v177 = env;
                if (NullPointerException.class == 0) {
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_106;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_82;
        v87 = NativeSupport.raw(a1);
        // label LABEL_106:
        v126 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_150;
        }
        v92 = NativeSupport.raw(a1, v87, Pl.class);
        // label LABEL_108:
        if (v92 == 0) {
            // goto LABEL_150;
        }
        if (((int)(NativeSupport.raw(22441, v193))) == 0) {
            v141 = Object.lookup();
            return;
            v143 = new Class[3];
            v143[0] = MethodHandles.Lookup.class;
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v150 = MethodType.methodType();
            return;
            v141.findStatic();
            return;
            v155 = new Class[3];
            v158 = env;
            NativeSupport.raw(a1, v155, 0, Object.class);
            v155[1] = Long.TYPE;
            v155[2] = Long.TYPE;
            v166 = MethodType.methodType();
            v168 = new Object[3];
            v168[0] = v141;
            v168[1] = "d";
            v168[2] = v166;
            v193 = InternalUtil.invokeMethodHandle();
            v193 = InternalUtil.spreadOf();
            v174 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 22441, v174);
        }
        v128 = new Object[3];
        v128[0] = v87;
        v134 = Long.valueOf();
        v128[1] = v134;
        v135 = Long.valueOf();
        v128[2] = v135;
        v139 = InternalUtil.invokeSpread();
        if (v139 != 0) {
            // label LABEL_120:
            Throw(v139);
            return;
        }
    }

    // native EA: 0x46ef3efac130  (()V)
    // lift confidence: high
    public void v() {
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

        if (((int)(NativeSupport.raw(22442, stack))) == 0) {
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
            v52[1] = "r";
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
        self.l = v22;
    }

    // native EA: 0x46ef3efacbb0  (()Z)
    // lift confidence: high
    public boolean M() {
            return (self.l != 0);
    }

    public ev h() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public void p(float arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3efaccb0  ((La/Y5;)V)
    // lift confidence: low
    public void u(Y5 arg0) {
        // assembly fallback; JNI calls observed: CallVoidMethodA x1, ExceptionCheck x247, ExceptionClear x135, ExceptionOccurred x176, GetBooleanField x1, GetObjectField x5, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x132, NewGlobalRef x23, NewObjectArray x92, NewStringUTF x46, SetObjectArrayElement x268, Throw x8, ThrowNew x13
        return;
    }

    // native EA: 0x46ef3efbd290  ((La/Yj;)V)
    // lift confidence: low
    public void f(Yj arg0) {
            long v10;
            long v11;
            long v13;
            long v15;
            long v21;
            long v22;
            long v26;
            byte v28;
            long v30;
            long v35;
            long v41;
            long v42;
            long v47;
            long v48;
            long v51;
            long v53;
            long v60;
            long v64;
            long v70;
            long v75;
            long v79;
            long v81;
            long v87;
            long v89;
            long v91;
            long v94;
            long v98;
            long v106;
            long v111;
            long v117;
            long v120;
            long v122;
            long v128;
            long v131;
            long v133;
            long v139;
            long v140;
            long v144;
            long v145;
            long v149;
            long v151;
            long v158;
            long v163;
            long v166;
            long v174;
            long v176;
            long v182;
            long v189;
            long v190;

        if (self == 0) {
            v10 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_102;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_41;
            }
        }
        if (po.class == 0) {
            // goto LABEL_41;
        }
        v10 = env;
        if (self.I == 0) {
            // label LABEL_102:
            v48 = NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v11 = NativeSupport.raw(a1, self, self.I);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (((int)(NativeSupport.raw(22450, v189))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_41;
            }
            if (lookup == 0) {
                // goto LABEL_41;
            }
            v51 = Object.lookup();
            // goto LABEL_41;
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_149;
            }
            v53 = NativeSupport.raw(a1, 3, Class.class, 0);
            v13 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_149;
            }
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v13 = env;
            if (String.class == 0) {
                // goto LABEL_149;
            }
            NativeSupport.raw(a1, v53, 1, String.class);
            v13 = env;
            if (MethodType.class == 0) {
                // goto LABEL_149;
            }
            NativeSupport.raw(a1, v53, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_41;
            }
            v60 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_41;
            }
            if (po.class == 0) {
                // goto LABEL_41;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_41;
            }
            v64 = env;
            if (self.findStatic == 0) {
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, aBxes);
            v51.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_41;
            }
            if (Boolean.class == 0) {
                // goto LABEL_41;
            }
            v10 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_102;
            }
            v190 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_149;
            }
            v70 = NativeSupport.raw(a1, 3, Class.class, 0);
            v13 = env;
            if (Object.class == 0) {
                // goto LABEL_149;
            }
            NativeSupport.raw(a1, v70, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_41;
            }
            v10 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_102;
            }
            v75 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v70[1] = v75;
            v70[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_41;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_41;
            }
            v13 = env;
            if (Object.class == 0) {
                // goto LABEL_149;
            }
            v81 = NativeSupport.raw(a1, 3, Object.class, 0, v70, v60);
            v81[0] = v51;
            v81[1] = "\u00d4";
            v81[2] = v79;
            if (InternalUtil.class == 0) {
                // goto LABEL_41;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_41;
            }
            v189 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_41;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_41;
            }
            v189 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_41;
            }
            v87 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 22450, v87);
        }
        v13 = env;
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        v15 = NativeSupport.raw(a1, 3, Object.class, 0);
        v15[0] = v11;
        if (Long.class == 0) {
            // goto LABEL_41;
        }
        if (Long.class == 0) {
            // goto LABEL_41;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_41;
        }
        v21 = Long.valueOf();
        v15[1] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v22 = Long.valueOf();
        v15[2] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_41;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_41;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_41;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (Boolean.class == 0) {
            // goto LABEL_41;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_41;
        }
        v28 = v26.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (v28 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(22451, v189))) != 0) {
            // label LABEL_24:
            v13 = env;
            v30 = NativeSupport.raw(a1, 4, Object.class, 0);
            v30[0] = arg0;
            v35 = Boolean.valueOf();
            v30[1] = v35;
            v41 = Long.valueOf();
            v30[2] = v41;
            v42 = Long.valueOf();
            v30[3] = v42;
            InternalUtil.invokeSpread();
            v47 = env;
            if (NativeSupport.hasException()) {
                v48 = NativeSupport.raw(a1);
                // goto LABEL_103;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_41;
            // goto LABEL_149;
        }
        // label LABEL_41:
        v48 = NativeSupport.exceptionOccurred();
        // goto LABEL_103;
        v13 = env;
        if (Class.class == 0) {
            // goto LABEL_149;
        }
        v91 = NativeSupport.raw(a1, 3, Class.class, 0);
        v13 = env;
        // label LABEL_149:
        v48 = NativeSupport.raw(a1);
        // goto LABEL_103;
        NativeSupport.raw(a1, v91, 2, v94);
        if (methodType == 0) {
            // goto LABEL_41;
        }
        v98 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        // goto LABEL_41;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_41;
        }
        v64 = env;
        NativeSupport.raw(a1, aBxes);
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (Void.class == 0) {
            // goto LABEL_41;
        }
        v10 = env;
        v190 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v13 = env;
        if (Class.class == 0) {
            // goto LABEL_149;
        }
        v106 = NativeSupport.raw(a1, 4, Class.class, 0);
        v13 = env;
        if (Object.class == 0) {
            // goto LABEL_149;
        }
        NativeSupport.raw(a1, v106, 0, Object.class);
        if (Boolean.class == 0) {
            // goto LABEL_41;
        }
        v10 = env;
        v111 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v106[1] = v111;
        if (Long.class == 0) {
            // goto LABEL_41;
        }
        v10 = env;
        v117 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v106[2] = v117;
        v106[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_41;
        }
        v120 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v13 = env;
        v122 = NativeSupport.raw(a1, 3, Object.class, 0, v106, v98);
        v122[0] = v89;
        v122[1] = "\u00d4";
        v122[2] = v120;
        v189 = InternalUtil.invokeMethodHandle();
        v189 = InternalUtil.spreadOf();
        v128 = NewGlobalRef(v189);
        v189 = sub_46EF4360ED20(a1, 22451, v128);
        // goto LABEL_24;
        // goto LABEL_41;
        // goto LABEL_149;
        // goto LABEL_102;
        // label LABEL_152:
        v48 = NativeSupport.raw(a1);
        // label LABEL_103:
        v131 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_118;
        }
        if ((NativeSupport.raw(a1, v48, Pl.class)) == 0) {
            // label LABEL_118:
            v145 = env;
            // goto LABEL_119;
        }
        if (((int)(NativeSupport.raw(22452, v189))) == 0) {
            v149 = Object.lookup();
            return;
            v151 = new Class[3];
            v151[0] = MethodHandles.Lookup.class;
            v151[1] = String.class;
            v151[2] = MethodType.class;
            v158 = MethodType.methodType();
            return;
            v149.findStatic();
            return;
            v163 = new Class[3];
            v166 = env;
            NativeSupport.raw(a1, v163, 0, Object.class);
            v163[1] = Long.TYPE;
            v163[2] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v149;
            v176[1] = "d";
            v176[2] = v174;
            v189 = InternalUtil.invokeMethodHandle();
            v189 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v189);
            v189 = sub_46EF4360ED20(a1, 22452, v182);
        }
        v133 = new Object[3];
        v133[0] = v48;
        v139 = Long.valueOf();
        v133[1] = v139;
        v140 = Long.valueOf();
        v133[2] = v140;
        v144 = InternalUtil.invokeSpread();
        if (v144 != 0) {
            v145 = env;
            // label LABEL_119:
            NativeSupport.raw(a1, v144);
            return;
        }
    }

    public void o(YA arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3efbf180  ((La/Ya;)V)
    // lift confidence: high
    public void B(Ya arg0) {
        if (self != 0) {
            self.O();
            self.v();
        }
    }

    // native EA: 0x46ef3efbf2a0  ((La/Yr;)V)
    // lift confidence: high
    public void N(Yr arg0) {
        if (self != 0) {
            self.O();
            self.v();
        }
    }

    // native EA: 0x46ef3efbf3c0  (([Ljava/lang/Object;)La/wX;)
    // lift confidence: low
    private static wX m(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, ExceptionCheck x221, ExceptionClear x4, ExceptionOccurred x6, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x52, IsInstanceOf x4, NewGlobalRef x21, NewObjectArray x84, NewStringUTF x42, SetObjectArrayElement x246, Throw x2, ThrowNew x1
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3efcb560  ((JLjava/util/function/Consumer;La/Nh;Ljava/lang/Throwable;)V)
    // lift confidence: low
    private void lambda$load$1(long arg0, Consumer arg1, Nh arg2, Throwable arg3) {
            long v13;
            int v15;
            long v27;
            long v28;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v45;
            long v47;
            long v54;
            long v59;
            long v68;
            long v70;
            long v76;
            long v80;
            long v83;
            long v84;

        v13 = po.a ^ arg0;
        v83.m256i_i64[0] = 0x2DD2EC3AA494;
        if ((arg3 == 0) && (arg2 != 0)) {
            v83.m256i_i64[0] = v13 ^ 0x2DD2EC3AA494;
            v83.m256i_i64[1] = arg2;
            v83.m256i_i32[4] = 2;
            v83.m256i_i64[2] = new Object[v83.m256i_u32[4]];
            if (v83.m256i_i64[2] == 0) {
                return;
            }
            *(v83.m256i_u64[2]) = *(v83.m256i_u64[1]);
            v15 = *(v83.m256i_u64[2]);
            v83.m256i_i64[1] = v83.m256i_i64[3];
            v83.m256i_i64[2] = v83.m256i_i64[3];
            v84 = 1;
            v83.m256i_i64[3] = v84;
            if (v83.m256i_i64[1] != 0) {
                *((v15) + 1)[0] = /*value unresolved*/ null;
                *(v83.m256i_u64[1]) = *v83.m256i_i8;
                v83.m256i_i64[0] = v83.m256i_i64[2];
                *(v83.m256i_u64[2]) = *(v83.m256i_u64[1]);
                v83.m256i_i64[1] = v83.m256i_i64[3];
                v83.m256i_i64[2] = Long.valueOf(v83.m256i_u64[2]);
                v83.m256i_i32[6] = 0;
                v83.m256i_i64[2] = v83.m256i_i64[3];
                v83.m256i_i64[3] = v83.m256i_i64[2];
                v83.m256i_i64[1][0] = /*value unresolved*/ null;
                v83.m256i_i64[0] = po.m(v83);
                self.N(arg2);
                arg1.accept(arg2);
                return;
            }
            // goto LABEL_77;
        }
        if (arg1 != 0) {
            arg1.accept(&0);
            return;
        } else {
            v27 = env;
            if (NullPointerException.class == 0) {
                v28 = NativeSupport.raw(a1);
                // label LABEL_33:
                v31 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v28, Pl.class)) != 0) {
                        v83.m256i_i64[0] = v13;
                        if (((int)(NativeSupport.raw(22475, v80))) == 0) {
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
                            v59[0] = Object.class;
                            v59[1] = Long.TYPE;
                            v59[2] = Long.TYPE;
                            v68 = MethodType.methodType();
                            v70 = new Object[3];
                            v70[0] = v45;
                            v70[1] = "d";
                            v70[2] = v68;
                            v80 = InternalUtil.invokeMethodHandle();
                            v80 = InternalUtil.spreadOf();
                            v76 = NewGlobalRef(v80);
                            v80 = sub_46EF4360ED20(a1, 22475, v76);
                        }
                        v33 = new Object[3];
                        v33[0] = v28;
                        v38 = Long.valueOf();
                        v33[1] = v38;
                        v39 = Long.valueOf();
                        v33[2] = v39;
                        v43 = InternalUtil.invokeSpread();
                        if (v43 != 0) {
                            Throw();
                            return;
                        }
                        // label LABEL_77:
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v28);
                return;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v28 = NativeSupport.exceptionOccurred();
        // goto LABEL_33;
    }

    // native EA: 0x46ef3efcc540  ((Ljava/lang/String;)La/Nh;)
    // lift confidence: high
    private static Nh lambda$load$0(String arg0) {
            long v7;

            return v7 = rt.w(arg0);
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3efcc5f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3efcc600  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x26;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (po.c == 0) {
            // goto LABEL_206;
        }
        v158 = po.c.get(v9);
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
        if (po.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= po.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(po.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(po.b, v40, 2);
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
        if (po.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = po.d.get(v158);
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
            if (((int)(NativeSupport.raw(22476, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 22476, v119);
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
            if (((int)(NativeSupport.raw(22477, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 22477, v125);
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
                        if (((int)(NativeSupport.raw(22478, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x6F0070002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 22478, v155);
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
            if (po.class == 0) {
                // goto LABEL_185;
            }
            if (po.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (po.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, po.class, po.d);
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
        if (po.c == 0) {
            // goto LABEL_206;
        }
        v158 = po.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3efce8e0  ((IJIIJ)I)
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

    // native EA: 0x46ef3efce9e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = po.a(v73);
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

    // native EA: 0x46ef3efcf5e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (po.class == 0) {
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
        if (((int)(NativeSupport.raw(22479, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 22479, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(22480, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 22480, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(22481, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 22481, v86);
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

    // native EA: 0x46ef3efd0850  ((JJ)I)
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
        if (po.class == 0) {
            // goto LABEL_138;
        }
        if (po.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (po.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= po.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (po.f[0] != 0) {
            // goto LABEL_7;
        }
        if (po.class == 0) {
            // goto LABEL_138;
        }
        if (po.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (po.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= po.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((po.e[0] != 0) && ((po.e[0] instanceof String) != 0)) {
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
                    v62 = ((-8) + ((v5 >> 35) & 0x7F)) + ((((-8) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = po.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (po.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = po.e[0].toCharArray();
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
                        if (po.class == 0) {
                            break;
                        }
                        if (po.f == 0) {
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
                        if (po.f == 0) {
                            // goto LABEL_135;
                        }
                        po.f[(int)v6] = v50;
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

    // native EA: 0x46ef3efd1710  (()V)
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
            long v315;
            long v316;
            Object[] v397 = new Object[3];
            Object[] v400 = new Object[3];
            Object[] v402 = new Object[4];
            Object[] v404 = new Object[4];
            Object[] v406 = new Object[5];
            Object[] v409 = new Object[5];
            Object[] v412 = new Object[8];
            Object[] v425 = new Object[8];
            Object[] v428 = new Object[8];
            Object[] v431 = new Object[4];
            Object[] v432 = new Object[4];
            Object[] v433 = new Object[8];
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
            Object[] v447 = new Object[6];
            Object[] v448 = new Object[6];
            Object[] v449 = new Object[6];
            Object[] v450 = new Object[6];
            Object[] v451 = new Object[6];
            Object[] v452 = new Object[6];
            Object[] v453 = new Object[11];
            Object[] v455 = new Object[11];
            Object[] v457 = new Object[14];

        if (((int)(NativeSupport.raw(22482, v316))) != 0) {
            if (po.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x620016001A0049);
            v316 = v49.intern();
            v51 = NewGlobalRef(v316);
            v316 = sub_46EF4360ED20(env, 22482, v51);
            if (po.e != 0) {
                // label LABEL_7:
                po.e[0] = v316;
                if (((int)(NativeSupport.raw(22483, v315))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x540040001B001F);
                    v315 = v53.intern();
                    v55 = NewGlobalRef(v315);
                    v315 = sub_46EF4360ED20(env, 22483, v55);
                }
                po.e[1] = v315;
                if (((int)(NativeSupport.raw(22484, v314))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x56000500380040);
                    v314 = v56.intern();
                    v58 = NewGlobalRef(v314);
                    v314 = sub_46EF4360ED20(env, 22484, v58);
                }
                po.e[2] = v314;
                po.e[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(22485, v313))) != 0) {
                    if (po.f != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v313 = v59.intern();
                    v61 = NewGlobalRef(v313);
                    v313 = sub_46EF4360ED20(env, 22485, v61);
                    if (po.f != 0) {
                        // label LABEL_23:
                        po.f[3] = v313;
                        if (((int)(NativeSupport.raw(22486, v312))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x2005E003C0042);
                            v312 = v62.intern();
                            v64 = NewGlobalRef(v312);
                            v312 = sub_46EF4360ED20(env, 22486, v64);
                        }
                        po.e[4] = v312;
                        po.e[5] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(22487, v311))) != 0) {
                            if (po.f != 0) {
                                // goto LABEL_36;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v65 = NativeSupport.newString(stack);
                            v311 = v65.intern();
                            v67 = NewGlobalRef(v311);
                            v311 = sub_46EF4360ED20(env, 22487, v67);
                            if (po.f != 0) {
                                // label LABEL_36:
                                po.f[5] = v311;
                                po.e[6] = Void.TYPE;
                                if (((int)(NativeSupport.raw(22488, v310))) != 0) {
                                    if (po.f != 0) {
                                        // label LABEL_46:
                                        po.f[6] = v310;
                                        if (((int)(NativeSupport.raw(22489, v309))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v71 = NativeSupport.newString(&0x65007500540041);
                                            v309 = v71.intern();
                                            v73 = NewGlobalRef(v309);
                                            v309 = sub_46EF4360ED20(env, 22489, v73);
                                        }
                                        po.e[7] = v309;
                                        if (((int)(NativeSupport.raw(22490, v308))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v74 = NativeSupport.newString(&0x1C0027007F0057);
                                            v308 = v74.intern();
                                            v76 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 22490, v76);
                                        }
                                        po.e[8] = v308;
                                        if (((int)(NativeSupport.raw(22491, v307))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v77 = NativeSupport.newString(&0x6F00040067001B);
                                            v307 = v77.intern();
                                            v79 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 22491, v79);
                                        }
                                        po.e[9] = v307;
                                        if (((int)(NativeSupport.raw(22492, v306))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(stack);
                                            v306 = v80.intern();
                                            v82 = NewGlobalRef(v306);
                                            v306 = sub_46EF4360ED20(env, 22492, v82);
                                        }
                                        po.e[10] = v306;
                                        po.e[11] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(22493, v305))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v45 = NativeSupport.newString(stack);
                                            v305 = v45.intern();
                                            v47 = NewGlobalRef(v305);
                                            v305 = sub_46EF4360ED20(env, 22493, v47);
                                        }
                                        if (po.f != 0) {
                                            po.f[11] = v305;
                                            if (((int)(NativeSupport.raw(22494, v304))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x9004500470001);
                                                v304 = v83.intern();
                                                v85 = NewGlobalRef(v304);
                                                v304 = sub_46EF4360ED20(env, 22494, v85);
                                            }
                                            po.e[12] = v304;
                                            if (((int)(NativeSupport.raw(22495, v303))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x4F003A0074002E);
                                                v303 = v87.intern();
                                                v89 = NewGlobalRef(v303);
                                                v303 = sub_46EF4360ED20(env, 22495, v89);
                                            }
                                            po.e[13] = v303;
                                            if (((int)(NativeSupport.raw(22496, v302))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x4B00420068004A);
                                                v302 = v91.intern();
                                                v93 = NewGlobalRef(v302);
                                                v302 = sub_46EF4360ED20(env, 22496, v93);
                                            }
                                            po.e[14] = v302;
                                            if (((int)(NativeSupport.raw(22497, v301))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x100008007F002A);
                                                v301 = v95.intern();
                                                v97 = NewGlobalRef(v301);
                                                v301 = sub_46EF4360ED20(env, 22497, v97);
                                            }
                                            po.e[15] = v301;
                                            if (((int)(NativeSupport.raw(22498, v300))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x1D003A00060031);
                                                v300 = v99.intern();
                                                v101 = NewGlobalRef(v300);
                                                v300 = sub_46EF4360ED20(env, 22498, v101);
                                            }
                                            po.e[16] = v300;
                                            if (((int)(NativeSupport.raw(22499, v299))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x5B0032000F006B);
                                                v299 = v103.intern();
                                                v105 = NewGlobalRef(v299);
                                                v299 = sub_46EF4360ED20(env, 22499, v105);
                                            }
                                            po.e[17] = v299;
                                            if (((int)(NativeSupport.raw(22500, v298))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x77007200500011);
                                                v298 = v107.intern();
                                                v109 = NewGlobalRef(v298);
                                                v298 = sub_46EF4360ED20(env, 22500, v109);
                                            }
                                            po.e[18] = v298;
                                            if (((int)(NativeSupport.raw(22501, v297))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x2B00030015005D);
                                                v297 = v111.intern();
                                                v113 = NewGlobalRef(v297);
                                                v297 = sub_46EF4360ED20(env, 22501, v113);
                                            }
                                            po.e[19] = v297;
                                            if (((int)(NativeSupport.raw(22502, v296))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(&0x19004B00290052);
                                                v296 = v115.intern();
                                                v117 = NewGlobalRef(v296);
                                                v296 = sub_46EF4360ED20(env, 22502, v117);
                                            }
                                            po.e[20] = v296;
                                            if (((int)(NativeSupport.raw(22503, v295))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v119 = NativeSupport.newString(&0x4E0018007A005A);
                                                v295 = v119.intern();
                                                v121 = NewGlobalRef(v295);
                                                v295 = sub_46EF4360ED20(env, 22503, v121);
                                            }
                                            po.e[21] = v295;
                                            if (((int)(NativeSupport.raw(22504, v294))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v123 = NativeSupport.newString(&0x55001200520038);
                                                v294 = v123.intern();
                                                v125 = NewGlobalRef(v294);
                                                v294 = sub_46EF4360ED20(env, 22504, v125);
                                            }
                                            po.e[22] = v294;
                                            if (((int)(NativeSupport.raw(22505, v293))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v127 = NativeSupport.newString(&0x3E00790079002C);
                                                v293 = v127.intern();
                                                v129 = NewGlobalRef(v293);
                                                v293 = sub_46EF4360ED20(env, 22505, v129);
                                            }
                                            po.e[23] = v293;
                                            if (((int)(NativeSupport.raw(22506, v292))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v131 = NativeSupport.newString(&0x7800120049003B);
                                                v292 = v131.intern();
                                                v133 = NewGlobalRef(v292);
                                                v292 = sub_46EF4360ED20(env, 22506, v133);
                                            }
                                            po.e[24] = v292;
                                            if (((int)(NativeSupport.raw(22507, v291))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v135 = NativeSupport.newString(&0x6E002E00740031);
                                                v291 = v135.intern();
                                                v137 = NewGlobalRef(v291);
                                                v291 = sub_46EF4360ED20(env, 22507, v137);
                                            }
                                            po.e[25] = v291;
                                            po.e[26] = Double.TYPE;
                                            if (((int)(NativeSupport.raw(22508, v290))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v146 = NativeSupport.newString(stack);
                                                v290 = v146.intern();
                                                v148 = NewGlobalRef(v290);
                                                v290 = sub_46EF4360ED20(env, 22508, v148);
                                            }
                                            if (po.f != 0) {
                                                po.f[26] = v290;
                                                if (((int)(NativeSupport.raw(22509, v289))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v150 = NativeSupport.newString(stack);
                                                    v289 = v150.intern();
                                                    v152 = NewGlobalRef(v289);
                                                    v289 = sub_46EF4360ED20(env, 22509, v152);
                                                }
                                                po.e[27] = v289;
                                                if (((int)(NativeSupport.raw(22510, v288))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v154 = NativeSupport.newString(stack);
                                                    v288 = v154.intern();
                                                    v156 = NewGlobalRef(v288);
                                                    v288 = sub_46EF4360ED20(env, 22510, v156);
                                                }
                                                po.e[28] = v288;
                                                if (((int)(NativeSupport.raw(22511, v287))) != 0) {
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
                                                    v158 = NativeSupport.newString(stack);
                                                    v287 = v158.intern();
                                                    v160 = NewGlobalRef(v287);
                                                    v287 = sub_46EF4360ED20(env, 22511, v160);
                                                }
                                                po.e[29] = v287;
                                                if (((int)(NativeSupport.raw(22512, v286))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v162 = NativeSupport.newString(stack);
                                                    v286 = v162.intern();
                                                    v164 = NewGlobalRef(v286);
                                                    v286 = sub_46EF4360ED20(env, 22512, v164);
                                                }
                                                po.e[30] = v286;
                                                if (((int)(NativeSupport.raw(22513, v285))) != 0) {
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
                                                    v166 = NativeSupport.newString(stack);
                                                    v285 = v166.intern();
                                                    v168 = NewGlobalRef(v285);
                                                    v285 = sub_46EF4360ED20(env, 22513, v168);
                                                }
                                                po.e[31] = v285;
                                                if (((int)(NativeSupport.raw(22514, v284))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v170 = NativeSupport.newString(stack);
                                                    v284 = v170.intern();
                                                    v172 = NewGlobalRef(v284);
                                                    v284 = sub_46EF4360ED20(env, 22514, v172);
                                                }
                                                po.e[32] = v284;
                                                if (((int)(NativeSupport.raw(22515, v283))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v174 = NativeSupport.newString(stack);
                                                    v283 = v174.intern();
                                                    v176 = NewGlobalRef(v283);
                                                    v283 = sub_46EF4360ED20(env, 22515, v176);
                                                }
                                                po.e[33] = v283;
                                                if (((int)(NativeSupport.raw(22516, v282))) != 0) {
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
                                                    v178 = NativeSupport.newString(stack);
                                                    v282 = v178.intern();
                                                    v180 = NewGlobalRef(v282);
                                                    v282 = sub_46EF4360ED20(env, 22516, v180);
                                                }
                                                po.e[34] = v282;
                                                if (((int)(NativeSupport.raw(22517, v281))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v182 = NativeSupport.newString(stack);
                                                    v281 = v182.intern();
                                                    v184 = NewGlobalRef(v281);
                                                    v281 = sub_46EF4360ED20(env, 22517, v184);
                                                }
                                                po.e[35] = v281;
                                                if (((int)(NativeSupport.raw(22518, v280))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v186 = NativeSupport.newString(stack);
                                                    v280 = v186.intern();
                                                    v188 = NewGlobalRef(v280);
                                                    v280 = sub_46EF4360ED20(env, 22518, v188);
                                                }
                                                po.e[36] = v280;
                                                if (((int)(NativeSupport.raw(22519, v279))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v190 = NativeSupport.newString(stack);
                                                    v279 = v190.intern();
                                                    v192 = NewGlobalRef(v279);
                                                    v279 = sub_46EF4360ED20(env, 22519, v192);
                                                }
                                                po.e[37] = v279;
                                                if (((int)(NativeSupport.raw(22520, v278))) != 0) {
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
                                                    v194 = NativeSupport.newString(&0x150079007F0000);
                                                    v278 = v194.intern();
                                                    v196 = NewGlobalRef(v278);
                                                    v278 = sub_46EF4360ED20(env, 22520, v196);
                                                }
                                                po.e[38] = v278;
                                                if (((int)(NativeSupport.raw(22521, v277))) != 0) {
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
                                                    v198 = NativeSupport.newString(stack);
                                                    v277 = v198.intern();
                                                    v200 = NewGlobalRef(v277);
                                                    v277 = sub_46EF4360ED20(env, 22521, v200);
                                                }
                                                po.e[39] = v277;
                                                if (((int)(NativeSupport.raw(22522, v276))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v202 = NativeSupport.newString(stack);
                                                    v276 = v202.intern();
                                                    v204 = NewGlobalRef(v276);
                                                    v276 = sub_46EF4360ED20(env, 22522, v204);
                                                }
                                                po.e[40] = v276;
                                                if (((int)(NativeSupport.raw(22523, v275))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v206 = NativeSupport.newString(stack);
                                                    v275 = v206.intern();
                                                    v208 = NewGlobalRef(v275);
                                                    v275 = sub_46EF4360ED20(env, 22523, v208);
                                                }
                                                po.e[41] = v275;
                                                if (((int)(NativeSupport.raw(22524, v274))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v210 = NativeSupport.newString(stack);
                                                    v274 = v210.intern();
                                                    v212 = NewGlobalRef(v274);
                                                    v274 = sub_46EF4360ED20(env, 22524, v212);
                                                }
                                                po.e[42] = v274;
                                                if (((int)(NativeSupport.raw(22525, v273))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v214 = NativeSupport.newString(stack);
                                                    v273 = v214.intern();
                                                    v216 = NewGlobalRef(v273);
                                                    v273 = sub_46EF4360ED20(env, 22525, v216);
                                                }
                                                po.e[43] = v273;
                                                if (((int)(NativeSupport.raw(22526, v272))) != 0) {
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
                                                    v218 = NativeSupport.newString(stack);
                                                    v272 = v218.intern();
                                                    v220 = NewGlobalRef(v272);
                                                    v272 = sub_46EF4360ED20(env, 22526, v220);
                                                }
                                                po.e[44] = v272;
                                                if (((int)(NativeSupport.raw(22527, v271))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v222 = NativeSupport.newString(stack);
                                                    v271 = v222.intern();
                                                    v224 = NewGlobalRef(v271);
                                                    v271 = sub_46EF4360ED20(env, 22527, v224);
                                                }
                                                po.e[45] = v271;
                                                if (((int)(NativeSupport.raw(22528, v270))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v226 = NativeSupport.newString(stack);
                                                    v270 = v226.intern();
                                                    v228 = NewGlobalRef(v270);
                                                    v270 = sub_46EF4360ED20(env, 22528, v228);
                                                }
                                                po.e[46] = v270;
                                                if (((int)(NativeSupport.raw(22529, v269))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v230 = NativeSupport.newString(stack);
                                                    v269 = v230.intern();
                                                    v232 = NewGlobalRef(v269);
                                                    v269 = sub_46EF4360ED20(env, 22529, v232);
                                                }
                                                po.e[47] = v269;
                                                if (((int)(NativeSupport.raw(22530, v268))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v234 = NativeSupport.newString(stack);
                                                    v268 = v234.intern();
                                                    v236 = NewGlobalRef(v268);
                                                    v268 = sub_46EF4360ED20(env, 22530, v236);
                                                }
                                                po.e[48] = v268;
                                                if (((int)(NativeSupport.raw(22531, v267))) != 0) {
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
                                                    v238 = NativeSupport.newString(stack);
                                                    v267 = v238.intern();
                                                    v240 = NewGlobalRef(v267);
                                                    v267 = sub_46EF4360ED20(env, 22531, v240);
                                                }
                                                po.e[49] = v267;
                                                if (((int)(NativeSupport.raw(22532, v266))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v242 = NativeSupport.newString(stack);
                                                    v266 = v242.intern();
                                                    v244 = NewGlobalRef(v266);
                                                    v266 = sub_46EF4360ED20(env, 22532, v244);
                                                }
                                                po.e[50] = v266;
                                                if (((int)(NativeSupport.raw(22534, v265))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v246 = NativeSupport.newString(stack);
                                                    v265 = v246.intern();
                                                    v248 = NewGlobalRef(v265);
                                                    v265 = sub_46EF4360ED20(env, 22534, v248);
                                                }
                                                po.e[51] = v265;
                                                if (((int)(NativeSupport.raw(22535, v264))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v250 = NativeSupport.newString(stack);
                                                    v264 = v250.intern();
                                                    v252 = NewGlobalRef(v264);
                                                    v264 = sub_46EF4360ED20(env, 22535, v252);
                                                }
                                                po.e[52] = v264;
                                                if (((int)(NativeSupport.raw(22537, v263))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v254 = NativeSupport.newString(stack);
                                                    v263 = v254.intern();
                                                    v256 = NewGlobalRef(v263);
                                                    v263 = sub_46EF4360ED20(env, 22537, v256);
                                                }
                                                po.e[53] = v263;
                                                if (((int)(NativeSupport.raw(22539, v262))) != 0) {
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
                                                    v258 = NativeSupport.newString(stack);
                                                    v262 = v258.intern();
                                                    v260 = NewGlobalRef(v262);
                                                    v262 = sub_46EF4360ED20(env, 22539, v260);
                                                }
                                                po.e[54] = v262;
                                                return;
                                            }
        }
                                        // label LABEL_242:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v68 = NativeSupport.newString(stack);
                                    v310 = v68.intern();
                                    v70 = NewGlobalRef(v310);
                                    v310 = sub_46EF4360ED20(env, 22488, v70);
                                    if (po.f != 0) {
                                        // goto LABEL_46;
                                    }
                                }
                                // goto LABEL_242;
                            }
                        }
                        // goto LABEL_242;
                    }
                }
                // goto LABEL_242;
            }
        }
        // goto LABEL_242;
    }

    // native EA: 0x46ef3efd73d0  ((JJ)Ljava/lang/Class;)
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

        v53 = po.a(arg0);
        v54 = v53;
        if (po.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= po.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((po.e[0] == 0) || (v15 = po.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((po.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (po.class == 0) {
            // goto LABEL_41;
        }
        if (po.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (po.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, po.class, po.f);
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
        if (po.class == 0) {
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
        if (po.class == 0) {
            // goto LABEL_41;
        }
        if (po.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, po.class, po.e);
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

    // native EA: 0x46ef3efd7bb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3efd8030  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (po.class == 0) {
            // goto LABEL_4;
        }
        if (po.a == 0) {
            // goto LABEL_4;
        }
        v30 = po.a(arg0);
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
                if (po.class == 0) {
                    // goto LABEL_4;
                }
                if (po.b == 0) {
                    // goto LABEL_4;
                }
                v30 = po.b(v30);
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

    // native EA: 0x46ef3efd8410  ((JJ)Ljava/lang/reflect/Field;)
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

        if (po.class == 0) {
            // goto LABEL_4;
        }
        if (po.a == 0) {
            // goto LABEL_4;
        }
        v150 = po.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (po.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (po.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= po.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (po.e[0] != 0) {
            v16 = po.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (po.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (po.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < po.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (po.f[0] != 0) {
                        v150 = po.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (po.f[0] != 0) {
                            v150 = po.f[0].substring(v151);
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
                            if (po.class == 0) {
                                // goto LABEL_4;
                            }
                            if (po.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = po.b(v150);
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
                            if (po.f[0] != 0) {
                                v150 = po.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (po.f[0] != 0) {
                                    v150 = po.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (po.f[0] != 0) {
                                        v150 = po.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = po.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (po.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = po.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (po.e == 0) {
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
                                                if (po.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                po.e[(int)v151] = v124;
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
                                                        if (po.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (po.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = po.b(v150);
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
                                            if (po.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = po.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(22551, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 22551, v94);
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
                                                if (((int)(NativeSupport.raw(22553, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 22553, v148);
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
                                            if (po.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = po.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = po.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (po.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (po.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = po.b(&0x2A1A79BCBD808);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = po.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (po.class == 0) {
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
        v108 = po.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (po.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = po.e[0].getKey();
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

    // native EA: 0x46ef3efda3f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3efdab70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (po.class == 0) {
            // goto LABEL_4;
        }
        if (po.a == 0) {
            // goto LABEL_4;
        }
        v37 = po.a(arg0);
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
                if (po.class == 0) {
                    // goto LABEL_4;
                }
                if (po.b == 0) {
                    // goto LABEL_4;
                }
                v37 = po.b(v37);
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

    // native EA: 0x46ef3efdafd0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (po.class == 0) {
            // goto LABEL_4;
        }
        if (po.a == 0) {
            // goto LABEL_4;
        }
        v315 = po.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (po.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (po.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= po.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((po.e[0] == 0) || (v16 = po.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = po.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (po.e[0] != 0) {
                v315 = po.e[0].getKey();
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
        if (po.class == 0) {
            // goto LABEL_4;
        }
        if (po.b == 0) {
            // goto LABEL_4;
        }
        v315 = po.b(v315);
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
                if (po.class == 0) {
                    // goto LABEL_4;
                }
                if (po.b == 0) {
                    // goto LABEL_4;
                }
                v315 = po.b(v315);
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
        if (po.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (po.a == 0) {
                // goto LABEL_4;
            }
            v315 = po.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(22555, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 22555, v105);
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
                v315 = po.b(&0x2A1A79BCBD808);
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
                            if (po.class == 0) {
                                // goto LABEL_4;
                            }
                            if (po.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = po.b(v315);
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
                        if (po.e == 0) {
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
                        if (po.e == 0) {
                            // goto LABEL_289;
                        }
                        po.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(22556, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 22556, v172);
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
                        if (((int)(NativeSupport.raw(22557, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 22557, v197);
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
                        if (po.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = po.e[0].getName();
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
                        if (po.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = po.e[0].getName();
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
                                if (((int)(NativeSupport.raw(22558, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 22558, v223);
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
                        if (po.class == 0) {
                            // goto LABEL_4;
                        }
                        if (po.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = po.b(&0x2A1A79BCBD808);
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
            if (po.class == 0) {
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

    // native EA: 0x46ef3efde4f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 194) {
            if ((((int)v138) != 84) && (((int)v138) != 86)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 219) || (((int)v138) == 195)) {
            // label LABEL_11:
            if (po.class == 0) {
                // goto LABEL_22;
            }
            if (po.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (po.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, po.class, po.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (po.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, po.class, po.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (po.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, po.class, po.a, arg4);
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
                        case 195:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 86:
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
        if (po.class == 0) {
            // goto LABEL_22;
        }
        if (po.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, po.class, po.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (po.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, po.class, po.e);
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
        if (po.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, po.class, po.a, arg4);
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
                                if (v138 == 100) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 212) {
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
        if (((int)(NativeSupport.raw(22559, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 22559, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(22560, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 22560, v110);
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
        if (((int)(NativeSupport.raw(22562, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 22562, v113);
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

    // native EA: 0x46ef3efe0310  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = po.a(arg0);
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

    // native EA: 0x46ef3efe0990  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (po.class == 0) {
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
        if (po.class == 0) {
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
        if (((int)(NativeSupport.raw(22561, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 22561, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(22563, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 22563, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(22564, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 22564, v79);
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
            super.<init>(v86, po.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3efe1b40  (()V)
    // lift confidence: low
    private static void _811eba86aff3c855526c1ab49fd9d0bc() {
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
            int v76;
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
            int v108;
            int v110;
            long v112;
            int v113;
            long v115;
            int v116;
            long v118;
            int v119;
            long v121;
            int v122;
            int v124;
            int v128;
            long v129;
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
            int v152;
            int v154;
            long v163;
            long v169;
            long v171;
            long v178;
            long v187;
            long v194;
            long v196;
            long v202;
            long v204;
            long v208;
            long v212;
            long v216;
            long v224;
            long v225;
            long v226;
            long v227;
            long v241;
            long v245;
            long v246;
            long v247;
            long v248;
            int v271;
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v224 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v224 == 0) {
            // goto LABEL_230;
        }
        v224 = v224.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ek == 0) {
            // goto LABEL_4;
        }
        v224 = odd.Ek(v224);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (po.class == 0) {
            // goto LABEL_4;
        }
        if (po.a == 0) {
            // goto LABEL_4;
        }
        po.a = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224 = 55;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v224 = new Object[(int)v224];
        if (v224 == 0) {
            // goto LABEL_4;
        }
        if (po.e == 0) {
            // goto LABEL_4;
        }
        po.e = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v224 = 55;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v224 = new String[(int)v224];
        if (v224 == 0) {
            // goto LABEL_4;
        }
        if (po.f == 0) {
            // goto LABEL_4;
        }
        po.f = v224;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (po.a == 0) {
            // goto LABEL_4;
        }
        po.a();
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
        v226.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_230;
        }
        super.<init>(v226);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (po.class == 0) {
            // goto LABEL_4;
        }
        if (po.d == 0) {
            // goto LABEL_4;
        }
        po.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (po.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = po.a ^ 0x2FCD02B5D9F8;
        if (((int)(NativeSupport.raw(22565, v248))) != 0) {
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
            v248 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v248);
            v30 = sub_46EF4360ED20(env, 22565, v49);
        }
        v224 = Cipher.getInstance(v30);
        v225 = (int)(((int)(v224 >>> 32)) >>> 32);
        v225 = 2;
        if (((int)(NativeSupport.raw(22566, v247))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v247 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v247);
            v35 = sub_46EF4360ED20(env, 22566, v52);
        }
        v226.m256i_i64[0] = v35;
        v226.m256i_i64[0] = SecretKeyFactory.getInstance(v226);
        v226.m256i_i32[2] = 8;
        v39 = new byte[8];
        v226.m256i_i64[1] = v39;
        if (v39 != 0) {
            v226.m256i_i64[2] = v39;
            v226.m256i_i32[6] = 0;
            v227 = (int)(SHIBYTE(po.a));
            if ((v226.m256i_i32[6] >= v39.length) || (v226.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_231;
            }
            NativeSupport.setByteArrayRegion(v39, v226.m256i_u32[6], 1, v227);
            while (1) {
                v226.m256i_i64[2] = v226.m256i_i64[1];
                v226.m256i_i32[6] = 1;
                v227 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v226.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v226.m256i_i64[1].length;
                if ((v226.m256i_i32[6] >= v57) || (v226.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                if (0 >= 0xFF) {
                    v271 = *v226.m256i_i8;
                    *v226.m256i_i8 = v271;
                } else {
                    v54 = 0 + 1;
                }
                v226.m256i_i32[4] = ++v44;
                v226.m256i_i32[6] = 8;
                if (8 == 64) {
                    v226.m256i_i64[2] = new DESKeySpec();
                    if (v226.m256i_i64[2] != 0) {
                        *(v226.m256i_u64[2]) = *(v226.m256i_u64[1]);
                        v226.m256i_i64[1] = v226.m256i_i64[3];
                        v226.m256i_i64[2] = v226.m256i_i64[3];
                        v226.m256i_i64[3] = v226.m256i_i64[2];
                        if (v226.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v226.m256i_u64[3]);
                        if (v226.m256i_i64[0] == 0) {
                            break;
                        }
                        v226.m256i_i64[0] = v226.m256i_i64[0].generateSecret(v226.m256i_u64[1]);
                        v64 = new IvParameterSpec();
                        v226.m256i_i64[1] = v64;
                        if (v64 != 0) {
                            v226.m256i_i64[2] = v64;
                            v226.m256i_i32[6] = 8;
                            v226.m256i_i64[3] = new byte[8];
                            if (v226.m256i_i64[3] != 0) {
                                if (v226.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v226.m256i_u64[3]);
                                if (v224 == 0) {
                                    break;
                                }
                                v224.init(v225);
                                v224 = 3;
                                v69 = new long[3];
                                if (v69 != 0) {
                                    v224 = 0;
                                    if (((int)(NativeSupport.raw(22567, v246))) != 0) {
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
                                        v246 = v72.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v74 = NewGlobalRef(v246);
                                        v71 = sub_46EF4360ED20(env, 22567, v74);
                                    }
                                    v224 = sub_46EF4360F510(env, v71);
                                    v225 = 0;
                                    v226.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v71 == 0) {
                                            // goto LABEL_230;
                                        }
                                        v224 = v71.substring(v225);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(22568, v245))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v82 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v245 = v82.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v84 = NewGlobalRef(v245);
                                            v81 = sub_46EF4360ED20(env, 22568, v84);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v224 == 0) {
                                            // goto LABEL_230;
                                        }
                                        v224 = v224.getBytes(v81);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v225 = 0;
                                        v226.m256i_i64[0] = v224;
                                        v226.m256i_i32[2] = 0;
                                        if (v224 == 0) {
                                            // goto LABEL_230;
                                        }
                                        if (v226.m256i_i32[2] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v88 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[0] = *(v88 + v226.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v224, v88, 2);
                                        v226.m256i_i64[0] = ((long)v226.m256i_u32[0]) << 56;
                                        v226.m256i_i64[1] = v224;
                                        v226.m256i_i32[4] = 1;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v90 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v90, 2);
                                        v226.m256i_i64[2] = 2;
                                        v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 48;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v92 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v92, 2);
                                        v226.m256i_i64[2] = 3;
                                        v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 40;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v94 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v94, 2);
                                        v226.m256i_i64[2] = 4;
                                        v226.m256i_i64[0] = ((long)v226.m256i_u8[8]) << 32;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v96 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v96, 2);
                                        v226.m256i_i64[2] = 5;
                                        v226.m256i_i64[0] = (int)(v226.m256i_i32[2] << 24);
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v98 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v98, 2);
                                        v226.m256i_i64[2] = 6;
                                        v226.m256i_i64[0] = v226.m256i_u8[8] << 16;
                                        v226.m256i_i64[1] = v224;
                                        if (v226.m256i_i32[4] >= v224.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v100 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v100, 2);
                                        v226.m256i_i64[2] = 7;
                                        v226.m256i_i64[0] = (int)(v226.m256i_i16[4] << 8);
                                        v226.m256i_i64[1] = v224;
                                        if ((v226.m256i_i32[4] >= v224.length) || (v226.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v224, 0);
                                        v226.m256i_i32[2] = *(v102 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v224, v102, 2);
                                        v226.m256i_i64[0] = v226.m256i_u8[8];
                                        v226.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v226.m256i_u64[1]) = *v226.m256i_i8;
                                        v226.m256i_i64[0] = v226.m256i_i64[2];
                                        v226.m256i_i32[2] = 8;
                                        v104 = new byte[8];
                                        v226.m256i_i64[1] = v104;
                                        if (v104 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v226.m256i_i64[2] = v104;
                                        v226.m256i_i32[6] = 0;
                                        v227 = (int)(SHIBYTE(v226.m256i_u64[1]));
                                        if (v226.m256i_i32[6] >= v104.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v104, v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 1;
                                        v227 = (int)(SBYTE6(v226.m256i_u64[1]));
                                        v108 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v108) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 2;
                                        v227 = (int)(SBYTE5(v226.m256i_u64[1]));
                                        v110 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 3;
                                        v112 = (int)(v226.m256i_u64[1] >>> 32);
                                        v112 = SBYTE4(v226.m256i_u64[1]);
                                        v113 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v113) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v112);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 4;
                                        v115 = v226.m256i_u64[1] >> 24;
                                        v115 = SBYTE3(v226.m256i_u64[1]);
                                        v116 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v116) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v115);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 5;
                                        v118 = v226.m256i_u64[1] >> 16;
                                        v118 = SBYTE2(v226.m256i_u64[1]);
                                        v119 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v119) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v118);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 6;
                                        v121 = v226.m256i_u64[1] >> 8;
                                        v121 = SBYTE1(v226.m256i_u64[1]);
                                        v122 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v122) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v121);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 7;
                                        v227 = (int)(((int)(v226.m256i_u64[1] >>> 32)) >>> 32);
                                        v227 = (byte)v226.m256i_u64[1];
                                        v124 = v226.m256i_i64[1].length;
                                        if ((v226.m256i_i32[6] >= v124) || (v226.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v226.m256i_i64[1], v226.m256i_u32[6], 1, v227);
                                        v226.m256i_i64[1] = v224;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v226.m256i_i64[1] == 0) {
                                            // goto LABEL_230;
                                        }
                                        v226.m256i_i64[1] = v226.m256i_i64[1].doFinal(v226.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v226.m256i_i32[4] = 0;
                                        if (v226.m256i_i64[1] == 0) {
                                            // goto LABEL_230;
                                        }
                                        v128 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[4] >= v128) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v129 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[2] = *(v129 + v226.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v129, 2);
                                        v226.m256i_i64[1] = ((long)v226.m256i_u32[2]) << 56;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v226.m256i_i32[6] = 1;
                                        v130 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v131 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v131, 2);
                                        v226.m256i_i64[3] = 2;
                                        v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 48;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v132 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v133 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v133, 2);
                                        v226.m256i_i64[3] = 3;
                                        v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 40;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v134 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v135 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v135, 2);
                                        v226.m256i_i64[3] = 4;
                                        v226.m256i_i64[1] = ((long)v226.m256i_u8[16]) << 32;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v136 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v137 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v137, 2);
                                        v226.m256i_i64[3] = 5;
                                        v226.m256i_i64[1] = (int)(v226.m256i_i32[4] << 24);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v138 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v139 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v139, 2);
                                        v226.m256i_i64[3] = 6;
                                        v226.m256i_i64[1] = v226.m256i_u8[16] << 16;
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v140 = v226.m256i_i64[1].length;
                                        if (v226.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v226.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v141 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v141, 2);
                                        v226.m256i_i64[3] = 7;
                                        v226.m256i_i64[1] = (int)(v226.m256i_i16[8] << 8);
                                        v226.m256i_i64[2] = v226.m256i_i64[1];
                                        v142 = v226.m256i_i64[1].length;
                                        if ((v226.m256i_i32[6] >= v142) || (v226.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v226.m256i_i64[1], 0);
                                        v226.m256i_i32[4] = *(v143 + v226.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v226.m256i_i64[1], v143, 2);
                                        v226.m256i_i64[3] = 255;
                                        v226.m256i_i64[1] = v226.m256i_u8[16];
                                        *(v226.m256i_u64[1]) = *v226.m256i_i8;
                                        v226.m256i_i64[0] = v226.m256i_i64[2];
                                        v144 = v54 + 1;
                                        if ((v54 + 1) < 0x100) {
        }
                                        if (v69 == 0) {
                                            // goto LABEL_230;
                                        }
                                        if ((((int)v225) >= v69.length) || (((int)v225) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v69, (int)v225, 1, v226.m256i_i64[0]);
                                        v224 = 8;
                                        v225 = v224;
                                        if (8 >= v224) {
                                            po.b = v69;
                                            v163 = new ConcurrentHashMap();
                                            if (v163 != 0) {
                                                if (v163 == 0) {
                                                    // goto LABEL_230;
                                                }
                                                super.<init>();
                                                po.c = v163;
                                                v224 = 11052;
                                                v226.m256i_i64[0] = 0x3EAE1371F106B749;
                                                v225 = po.a ^ 0x3EAE3CBCF3B36EB1;
                                                if (((int)(NativeSupport.raw(22569, v241))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v171[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v178 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v169.findStatic();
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
                                                    v187 = new Class[2];
                                                    v187[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v187[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v194 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v196 = new Object[3];
                                                    v196[0] = v169;
                                                    v196[1] = "r";
                                                    v196[2] = v194;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v241 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v241 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v202 = NewGlobalRef(v241);
                                                    v241 = sub_46EF4360ED20(env, 22569, v202);
                                                }
                                                v204 = new Object[2];
                                                v208 = Integer.valueOf();
                                                v204[0] = v208;
                                                v212 = Long.valueOf();
                                                v204[1] = v212;
                                                v216 = InternalUtil.invokeSpread();
                                                v224 = v216.intValue();
                                                po.u = (int)v224;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v152 = 0 + 1;
                                        }
                                        v225 = 8;
                                        v154 = 8 + 8;
                                        v226.m256i_i32[0] = 8 + 8;
                                        v76 = 0 + 1;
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
            // label LABEL_230:
            // label LABEL_231:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
