package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/j0
public class j0 {

    private Map B; // Ljava/util/Map;
    private Map e; // Ljava/util/Map;
    private AtomicInteger J; // Ljava/util/concurrent/atomic/AtomicInteger;
    private static String D; // Ljava/lang/String;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public j0() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b59f470  ((Ljava/lang/String;Ljava/util/function/Supplier;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture c(String arg0, Supplier arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v35;
            long v38;
            long v44;
            long v46;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v71;
            long v72;
            long v75;
            long v77;
            long v82;
            long v83;
            long v87;
            long v88;
            long v97;
            long v102;
            long v104;
            long v111;
            long v116;
            long v125;
            long v127;
            long v133;
            long v142;
            long v145;
            long v149;
            long v152;
            long v158;
            long v170;
            long v178;
            long v183;
            long v187;
            long v189;
            long v197;
            long v204;
            long v210;
            long v215;
            long v221;
            long v225;
            long v235;
            long v236;
            long v238;
            long v240;
            long v242;
            long v243;

        v12 = j0.a ^ 0x65528A54C9DE;
        if (((int)(NativeSupport.raw(33594, v235))) == 0) {
            v35 = Object.lookup();
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v44 = env;
            NativeSupport.raw(a1, v38, 2, MethodType.class);
            v46 = MethodType.methodType();
            v240 = v35.findStatic();
            return null;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "\u00a5";
            v60[2] = v58;
            v235 = InternalUtil.invokeMethodHandle();
            v235 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v235);
            v235 = sub_46EF4360ED20(a1, 33594, v66);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (self.e == 0) {
            // goto LABEL_165;
        }
        v28 = self.e.get(arg0);
        v236 = self.e.get(arg0);
        if (v24 != 0) {
            // label LABEL_24:
            if ((v236 instanceof CompletableFuture) == 0) {
                // goto LABEL_88;
            }
            if (v24 == 0) {
                if (v236 != 0) {
                    return null;
                }
                v97 = new CompletableFuture();
                if (v97 == 0) {
                    return null;
                }
                if (v97 == 0) {
                    // goto LABEL_165;
                }
                super.<init>();
            }
            if (self == 0) {
            }
            if (self.B != 0) {
                if ((self.B.putIfAbsent(arg0, v97) instanceof CompletableFuture) != 0) {
                    if (v24 != 0) {
                        return null;
                    }
                    if ((self.B.putIfAbsent(arg0, v97)) != 0) {
                        return null;
                    }
                    return null;
                    v238 = 2;
                    arg1[0] = /*value unresolved*/ null;
                    arg0[0] = /*value unresolved*/ null;
                    v142 = Long.valueOf(j0.a ^ 0x65C5379576C2);
        // [invalid target] j0.a ^ 0x65C5379576C2[0] = /*value unresolved*/ null;
                    v236 = self.o(j0.a ^ 0x65C5379576C2);
                    if (((int)(NativeSupport.raw(33617, v235))) == 0) {
                        v152 = Object.lookup();
                        v158 = new Class[2];
                        v158[0] = Object.class;
                        v158[1] = Object.class;
                        v242 = MethodType.methodType();
                        v170 = new Class[5];
                        v170[0] = CompletableFuture.class;
                        v170[1] = Long.TYPE;
                        v170[2] = String.class;
                        v170[3] = Object.class;
                        v170[4] = Throwable.class;
                        v178 = MethodType.methodType();
                        v240 = MethodHandleNatives.linkMethodHandleConstant();
                        v183 = new Class[2];
                        v183[0] = Object.class;
                        v183[1] = Throwable.class;
                        v187 = MethodType.methodType();
                        return null;
                        v189 = new Class[6];
                        v189[0] = MethodHandles.Lookup.class;
                        v189[1] = String.class;
                        v189[2] = MethodType.class;
                        v189[3] = MethodType.class;
                        v189[4] = MethodHandle.class;
                        v189[5] = MethodType.class;
                        v197 = MethodType.methodType();
                        return null;
                        v243 = v152.findStatic();
                        return null;
                        v204 = new Class[4];
                        v204[0] = j0.class;
                        v204[1] = CompletableFuture.class;
                        v204[2] = Long.TYPE;
                        v204[3] = String.class;
                        v210 = MethodType.methodType();
                        v215 = new Object[6];
                        v215[0] = v152;
                        v215[1] = "accept";
                        v215[2] = v210;
                        v215[3] = v242;
                        v215[4] = v240;
                        v215[5] = v187;
                        v235 = InternalUtil.invokeMethodHandle();
                        v235 = InternalUtil.spreadOf();
                        v221 = NewGlobalRef(v235);
                        v235 = sub_46EF4360ED20(a1, 33617, v221);
                    }
                    v145 = new Object[4];
                    v145[0] = self;
                    v145[1] = v97;
                    v149 = Long.valueOf();
                    v145[2] = v149;
                    v145[3] = arg0;
                    v225 = InternalUtil.invokeSpread();
                    if (v236 != 0) {
                        v236 = v236.whenComplete(v225);
                        return null;
                    }
                    // label LABEL_167:
                    return null;
                    // goto LABEL_165;
                }
                // label LABEL_88:
                // goto LABEL_166;
            }
            // label LABEL_165:
            // label LABEL_166:
            // goto LABEL_167;
        }
        if (v28 == 0) {
            if (self == 0) {
            }
            if (self.B == 0) {
                // goto LABEL_165;
            }
            v236 = self.B.get(arg0);
            // goto LABEL_24;
        }
        v71 = env;
        if (CompletableFuture.completedFuture == 0) {
            v72 = NativeSupport.raw(a1);
            // label LABEL_74:
            v75 = env;
            if (MI.class != 0) {
                if ((NativeSupport.raw(a1, v72, MI.class)) != 0) {
                    if (((int)(NativeSupport.raw(33605, v235))) == 0) {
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
                        v116[0] = Object.class;
                        v116[1] = Long.TYPE;
                        v116[2] = Long.TYPE;
                        v125 = MethodType.methodType();
                        v127 = new Object[3];
                        v127[0] = v102;
                        v127[1] = "\u00a5";
                        v127[2] = v125;
                        v235 = InternalUtil.invokeMethodHandle();
                        v235 = InternalUtil.spreadOf();
                        v133 = NewGlobalRef(v235);
                        v235 = sub_46EF4360ED20(a1, 33605, v133);
                    }
                    v77 = new Object[3];
                    v77[0] = v72;
                    v82 = Long.valueOf();
                    v77[1] = v82;
                    v83 = Long.valueOf();
                    v77[2] = v83;
                    v87 = InternalUtil.invokeSpread();
                    if (v87 == 0) {
                        // goto LABEL_165;
                    }
                    v88 = env;
                    // label LABEL_107:
                    NativeSupport.raw(a1);
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v88 = env;
            // goto LABEL_107;
        }
        v236 = NativeSupport.raw(a1, CompletableFuture.class, CompletableFuture.completedFuture, v87);
        return null;
        v72 = NativeSupport.exceptionOccurred();
        // goto LABEL_74;
    }

    // native EA: 0x46ef3b5a2390  ((Ljava/util/Collection;Ljava/util/function/Function;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture x(Collection arg0, Function arg1) {
            long v9;
            long v13;
            long v19;
            byte v22;
            long v32;
            long v36;
            long v41;
            long v54;
            long v56;
            long v57;
            long v59;
            long v64;
            long v67;
            long v74;
            long v82;
            long v84;
            long v88;
            long v94;
            long v96;
            long v98;
            long v103;
            long v104;
            long v114;
            long v117;
            long v119;
            long v123;
            long v126;
            long v134;
            long v138;
            long v141;
            long v145;
            long v146;
            long v148;
            long v150;
            long v155;
            long v156;
            long v157;
            long v158;
            long v160;

        if (arg0 == 0) {
            // goto LABEL_30;
        }
        v160 = arg0.stream();
        if (((int)(NativeSupport.raw(33604, v156))) == 0) {
            v32 = Object.lookup();
            v36 = new Class[1];
            v36[0] = Object.class;
            v41 = MethodType.methodType();
            v155 = new Class[2];
            v155[0] = Function.class;
            v54 = env;
            NativeSupport.raw(a1, v155, 1);
            v146 = (int)(((int)(v155 >>> 32)) >>> 32);
            v56 = MethodType.methodType();
            v146 = 5;
            v57 = MethodHandleNatives.linkMethodHandleConstant();
            v59 = new Class[1];
            v59[0] = String.class;
            v155 = MethodType.methodType();
            v64 = new Class[6];
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v64[3] = MethodType.class;
            v64[4] = MethodHandle.class;
            v64[5] = MethodType.class;
            v74 = MethodType.methodType();
            v32.findStatic();
            v82 = new Class[2];
            v82[0] = j0.class;
            v82[1] = Function.class;
            v84 = MethodType.methodType();
            v88 = new Object[6];
            v88[0] = v32;
            v88[1] = "apply";
            v88[2] = v84;
            v88[3] = v41;
            v88[4] = v57;
            v88[5] = v155;
            v156 = InternalUtil.invokeMethodHandle();
            v156 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(a1, 33604, v94);
        }
        v9 = new Object[2];
        v9[0] = self;
        v9[1] = arg1;
        v13 = InternalUtil.invokeSpread();
        if (v160 == 0) {
            // goto LABEL_30;
        }
        v160 = v160.map(v13);
        if (((int)(NativeSupport.raw(33607, v156))) == 0) {
            v96 = Object.lookup();
            return null;
            v98 = new Class[1];
            v103 = env;
            v104 = NativeSupport.raw(a1, Integer.class);
            v98[0] = v104;
            v157 = MethodType.methodType();
            v114 = new Class[1];
            v114[0] = Integer.TYPE;
            v148 = (int)(((int)(v114 >>> 32)) >>> 32);
            v117 = MethodType.methodType();
            v148 = 6;
            v158 = MethodHandleNatives.linkMethodHandleConstant();
            v119 = new Class[1];
            v119[0] = Integer.TYPE;
            v155 = MethodType.methodType();
            return null;
            v123 = new Class[6];
            v126 = env;
            NativeSupport.raw(a1, v123, 0, MethodHandles.Lookup.class);
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v123[3] = MethodType.class;
            v123[4] = MethodHandle.class;
            v123[5] = MethodType.class;
            v134 = MethodType.methodType();
            return null;
            v96.findStatic();
            return null;
            v150 = new Class[0];
            v138 = MethodType.methodType();
            v141 = new Object[6];
            v141[0] = v96;
            v141[1] = "apply";
            v141[2] = v138;
            v141[3] = v157;
            v141[4] = v158;
            v141[5] = v155;
            v156 = InternalUtil.invokeMethodHandle();
            v156 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(a1, 33607, v145);
        }
        new Object[0];
        v19 = InternalUtil.invokeSpread();
        if (v160 != 0) {
            v160 = v160.toArray(v19);
            v22 = v160 instanceof CompletableFuture[];
            if (v22 != 0) {
                v160 = CompletableFuture.allOf(v160);
                return null;
            }
        } else {
            // label LABEL_30:
        }
    }

    // native EA: 0x46ef3b5a3d90  ((Ljava/lang/String;)Ljava/lang/Object;)
    // lift confidence: high
    public Object G(String arg0) {
            long v12;

        if (self.e != 0) {
            v12 = self.e.get(arg0);
        }
            return v12 = self.e.get(arg0);
    }

    // native EA: 0x46ef3b5a3f70  (()I)
    // lift confidence: high
    public int k() {
        if (self.J != 0) {
            self.J.get();
        }
            return self.J.get();
    }

    // native EA: 0x46ef3b5a4160  ((Ljava/lang/String;Ljava/lang/Object;)V)
    // lift confidence: low
    public void J(String arg0, Object arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            boolean v24;
            long v30;
            long v33;
            long v38;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v64;
            long v65;
            long v68;
            long v70;
            long v75;
            long v76;
            long v80;
            long v81;
            long v84;
            long v86;
            long v93;
            long v98;
            long v107;
            long v109;
            long v115;
            long v122;
            long v123;
            long v127;

        v11 = j0.a ^ 0x37E064D493D7;
        if (((int)(NativeSupport.raw(33609, v122))) == 0) {
            v127 = Object.lookup();
            return;
            v30 = new Class[3];
            v33 = env;
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v38 = MethodType.methodType();
            v127 = v127.findStatic();
            return;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v127;
            v53[1] = "\u00a5";
            v53[2] = v51;
            v122 = InternalUtil.invokeMethodHandle();
            v122 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(a1, 33609, v59);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v24 = v23 == 0;
        if (v24) {
            if (self == 0) {
                v64 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_116;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_66:
                    v65 = NativeSupport.exceptionOccurred();
                    // goto LABEL_67;
                }
            }
            if (j0.class == 0) {
                // goto LABEL_66;
            }
            if (self.e == 0) {
                // goto LABEL_66;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_66;
            }
            if (Map.class == 0) {
                // goto LABEL_66;
            }
            if (self.put == 0) {
                // goto LABEL_66;
            }
            if (self.e != 0) {
                v123 = self.e.put(arg0);
                // goto LABEL_16;
                // goto LABEL_66;
            }
            v64 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_66;
            // label LABEL_116:
            v65 = NativeSupport.raw(a1);
            // label LABEL_67:
            v68 = env;
            if (MI.class != 0) {
                if ((NativeSupport.raw(a1, v65, MI.class)) != 0) {
                    if (((int)(NativeSupport.raw(33615, v122))) == 0) {
                        v84 = Object.lookup();
                        return;
                        v86 = new Class[3];
                        v86[0] = MethodHandles.Lookup.class;
                        v86[1] = String.class;
                        v86[2] = MethodType.class;
                        v93 = MethodType.methodType();
                        return;
                        v84.findStatic();
                        return;
                        v98 = new Class[3];
                        v98[0] = Object.class;
                        v98[1] = Long.TYPE;
                        v98[2] = Long.TYPE;
                        v107 = MethodType.methodType();
                        v109 = new Object[3];
                        v109[0] = v84;
                        v109[1] = "\u00a5";
                        v109[2] = v107;
                        v122 = InternalUtil.invokeMethodHandle();
                        v122 = InternalUtil.spreadOf();
                        v115 = NewGlobalRef(v122);
                        v122 = sub_46EF4360ED20(a1, 33615, v115);
                    }
                    v70 = new Object[3];
                    v70[0] = v65;
                    v75 = Long.valueOf();
                    v70[1] = v75;
                    v76 = Long.valueOf();
                    v70[2] = v76;
                    v80 = InternalUtil.invokeSpread();
                    if (v80 == 0) {
                        // label LABEL_112:
                        return;
                    }
                    v81 = env;
                    // label LABEL_83:
                    NativeSupport.raw(a1);
                    return;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v81 = env;
            // goto LABEL_83;
        }
        // label LABEL_16:
        if (v123 != arg1) {
            if (self.J != 0) {
                v123 = self.J.incrementAndGet();
                return;
            }
            // goto LABEL_112;
        }
    }

    // native EA: 0x46ef3b5a5710  ((Ljava/util/function/Consumer;)V)
    // lift confidence: low
    public void O(Consumer arg0) {
            long v9;
            long v13;
            long v18;
            long v19;
            long v23;
            int v30;
            long v39;
            long v41;
            long v48;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            long v92;
            long v94;
            long v100;
            long v101;
            long v106;
            long v107;
            long v109;
            long v110;
            long v113;
            long v115;
            long v120;
            long v121;
            long v125;
            long v128;
            long v129;
            long v132;
            long v134;
            long v141;
            long v146;
            long v155;
            long v157;
            long v163;
            long v166;
            long v167;
            long v174;
            long v176;
            long v182;
            long v184;
            long v189;
            long v192;
            long v194;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v215;
            long v217;
            long v223;
            long v225;
            long v231;
            long v234;
            long v236;
            long v242;
            long v244;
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
            long v291;
            long v298;
            long v299;
            long v300;
            long v302;
            long v304;

        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (j0.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = j0.a ^ 0x8EC02B0A7CD;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (self.B == 0) {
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
        if (self.B == 0) {
            // goto LABEL_274;
        }
        self.B.clear();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(33614, v298))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v39 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v41 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v41[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v41[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v41[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v48 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (j0.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v302 = v39.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v54 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Object[3];
            v65[0] = v39;
            v65[1] = "\u00a5";
            v65[2] = v63;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v298 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v298 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v71 = NewGlobalRef(v298);
            v298 = sub_46EF4360ED20(a1, 33614, v71);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v13 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v13[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v13[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (self.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Map.class == 0) {
            // goto LABEL_4;
        }
        if (self.values == 0) {
            // goto LABEL_4;
        }
        if (self.e == 0) {
            // goto LABEL_274;
        }
        v300 = self.e.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v300 == 0) {
            // goto LABEL_274;
        }
        v300 = v300.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v300 == 0) {
                // goto LABEL_274;
            }
            v299 = (int)(v300.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v299) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v300 == 0) {
                // goto LABEL_151;
            }
            v299 = v300.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v23 != 0) {
                // goto LABEL_105;
            }
            if (v299 != 0) {
                if (Consumer.class == 0) {
                    // goto LABEL_136;
                }
                if (self.accept == 0) {
                    // goto LABEL_136;
                }
                if (arg0 == 0) {
                    v109 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_136:
                        v110 = NativeSupport.exceptionOccurred();
                    } else {
                        v110 = NativeSupport.raw(a1);
                    }
                    v113 = env;
                    if ((NativeSupport.raw(a1, v110, MI.class)) != 0) {
                        if (((int)(NativeSupport.raw(33621, v298))) != 0) {
                            // label LABEL_140:
                            v115 = new Object[3];
                            v115[0] = v110;
                            v120 = Long.valueOf();
                            v115[1] = v120;
                            v121 = Long.valueOf();
                            v115[2] = v121;
                            v125 = InternalUtil.invokeSpread();
                            if (v125 != 0) {
                                Throw();
                                // goto LABEL_4;
                            }
                            // label LABEL_151:
                            if (NullPointerException.class == 0) {
                                // goto LABEL_4;
                            }
                            // label LABEL_152:
                        } else {
                            v132 = Object.lookup();
                            v134 = new Class[3];
                            v134[0] = MethodHandles.Lookup.class;
                            v134[1] = String.class;
                            v134[2] = MethodType.class;
                            v141 = MethodType.methodType();
                            v132.findStatic();
                            v146 = new Class[3];
                            v146[0] = Object.class;
                            v146[1] = Long.TYPE;
                            v146[2] = Long.TYPE;
                            v155 = MethodType.methodType();
                            v157 = new Object[3];
                            v157[0] = v132;
                            v157[1] = "\u00a5";
                            v157[2] = v155;
                            v298 = InternalUtil.invokeMethodHandle();
                            v298 = InternalUtil.spreadOf();
                            v163 = NewGlobalRef(v298);
                            v298 = sub_46EF4360ED20(a1, 33621, v163);
                            // goto LABEL_140;
                        }
                        // goto LABEL_4;
                    }
                    // label LABEL_161:
                    Throw(v110);
                    // goto LABEL_4;
                    // label LABEL_160:
                    NativeSupport.raw(a1);
                    // goto LABEL_161;
                }
                v125.accept(&0x3DB4B11F3BF89F1D);
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
            }
            if (0 >= 0xFF) {
            } else {
                ++v30;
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
        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (self.e == 0) {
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
        if (self.e == 0) {
            // goto LABEL_274;
        }
        self.e.clear();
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
        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (self.J == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (AtomicInteger.class == 0) {
            // goto LABEL_4;
        }
        if (self.incrementAndGet == 0) {
            // goto LABEL_4;
        }
        if (self.J == 0) {
            // goto LABEL_274;
        }
        v299 = self.J.incrementAndGet();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_105:
        if (((int)(NativeSupport.raw(33623, v298))) != 0) {
            // goto LABEL_106;
        }
        if (Object.class == 0) {
            // goto LABEL_232;
        }
        if (lookup == 0) {
            // goto LABEL_156;
        }
        v128 = Object.lookup();
        // goto LABEL_156;
        v166 = env;
        if (Class.class == 0) {
            // goto LABEL_219;
        }
        v167 = NativeSupport.raw(a1, 3, Class.class, 0);
        v166 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
        v166 = env;
        if (String.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v167, 1, String.class);
        v166 = env;
        if (MethodType.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v167, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_156;
        }
        v174 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        // goto LABEL_156;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_156;
        }
        v176 = env;
        if (self.findStatic == 0) {
            v129 = NativeSupport.raw(a1);
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, "a");
        v128.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_156;
        }
        if (Boolean.class == 0) {
            // goto LABEL_156;
        }
        v182 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_228;
        }
        v302 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v166 = env;
        if (Class.class == 0) {
            // goto LABEL_219;
        }
        v184 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_156;
        }
        v182 = env;
        if (Long.TYPE == 0) {
            // label LABEL_228:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_157;
        }
        v189 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v184[0] = v189;
        v184[1] = Long.TYPE;
        v192 = MethodType.methodType();
        v166 = env;
        v194 = NativeSupport.raw(a1, 3, Object.class, 0, v184, v174);
        v194[0] = v128;
        v194[1] = "\u00a5";
        v194[2] = v192;
        v298 = InternalUtil.invokeMethodHandle();
        v298 = InternalUtil.spreadOf();
        v200 = NewGlobalRef(v298);
        v298 = sub_46EF4360ED20(a1, 33623, v200);
        // label LABEL_106:
        v78 = env;
        v79 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_232;
        }
        v85 = Long.valueOf();
        v79[0] = v85;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v86 = Long.valueOf();
        v79[1] = v86;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_232;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_232;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_232;
        }
        v90 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (Boolean.class == 0) {
            // goto LABEL_232;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_232;
        }
        v299 = (int)(v90.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (((int)v299) == 0) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(33625, v304))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v202 = NativeSupport.newString(&0x46005000330053);
            if (String.class == 0) {
                // goto LABEL_232;
            }
            if (self.intern == 0) {
                // goto LABEL_232;
            }
            v304 = v202.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v204 = NewGlobalRef(v304);
            v92 = sub_46EF4360ED20(a1, 33625, v204);
        }
        if (((int)(NativeSupport.raw(33627, v298))) != 0) {
            // goto LABEL_123;
        }
        // label LABEL_232:
        v107 = NativeSupport.exceptionOccurred();
        // goto LABEL_260;
        v78 = env;
        v208 = NativeSupport.raw(a1, 3, Class.class, 0);
        v78 = env;
        NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
        v78 = env;
        NativeSupport.raw(a1, v208, 1, String.class);
        v78 = env;
        NativeSupport.raw(a1, v208, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_232;
        }
        v215 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        // goto LABEL_232;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_232;
        }
        v217 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "a");
            v302 = v206.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (Void.class == 0) {
                // goto LABEL_232;
            }
            v223 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v78 = env;
            if (Class.class == 0) {
                // goto LABEL_259;
            }
            v225 = NativeSupport.raw(a1, 3, Class.class, 0);
            v78 = env;
            if (Object.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v225, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_232;
            }
            v223 = env;
            v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v225[1] = v231;
            v225[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            v234 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v78 = env;
            v236 = NativeSupport.raw(a1, 3, Object.class, 0, v225, v215);
            v236[0] = v206;
            v236[1] = "\u00a5";
            v236[2] = v234;
            v298 = InternalUtil.invokeMethodHandle();
            v298 = InternalUtil.spreadOf();
            v242 = NewGlobalRef(v298);
            v298 = sub_46EF4360ED20(a1, 33627, v242);
            // label LABEL_123:
            v78 = env;
            v94 = NativeSupport.raw(a1, 3, Object.class, 0);
            v94[0] = v92;
            v100 = Long.valueOf();
            v94[1] = v100;
            v101 = Long.valueOf();
            v94[2] = v101;
            InternalUtil.invokeSpread();
            v106 = env;
            if (NativeSupport.hasException()) {
                v107 = NativeSupport.raw(a1);
                // goto LABEL_260;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_232;
            // goto LABEL_259;
            // goto LABEL_232;
            // goto LABEL_259;
            v107 = NativeSupport.raw(a1);
        } else {
            v107 = NativeSupport.raw(a1);
        }
        // label LABEL_260:
        v244 = env;
        if (MI.class != 0) {
            if ((NativeSupport.raw(a1, v107, MI.class)) != 0) {
                // goto LABEL_262;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v257 = env;
        // goto LABEL_278;
        // label LABEL_259:
        v107 = NativeSupport.raw(a1);
        // goto LABEL_260;
        // goto LABEL_156;
        // label LABEL_219:
        v129 = NativeSupport.raw(a1);
        // goto LABEL_157;
        // label LABEL_156:
        v129 = NativeSupport.exceptionOccurred();
        // label LABEL_157:
        v113 = env;
        if (MI.class == 0) {
            // goto LABEL_160;
        }
        if ((NativeSupport.raw(a1, v129, MI.class)) == 0) {
            // goto LABEL_161;
        }
        // label LABEL_262:
        if (((int)(NativeSupport.raw(33630, v298))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v260 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v262 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v262[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v262[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v262[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v269 = MethodType.methodType();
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
            v260.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v274 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v274[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v274[1] = Long.TYPE;
            v274[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v283 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v285 = new Object[3];
            v285[0] = v260;
            v285[1] = "\u00a5";
            v285[2] = v283;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v298 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v298 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v291 = NewGlobalRef(v298);
            v298 = sub_46EF4360ED20(a1, 33630, v291);
        }
        v246 = new Object[3];
        v246[0] = v129;
        v251 = Long.valueOf();
        v246[1] = v251;
        v252 = Long.valueOf();
        v246[2] = v252;
        v256 = InternalUtil.invokeSpread();
        if (v256 != 0) {
            v257 = env;
            // label LABEL_278:
            NativeSupport.raw(a1);
            // goto LABEL_4;
        }
        // label LABEL_274:
        // goto LABEL_152;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b5a9030  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture o(Object[] arg0) {
            byte v13;
            long v20;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            byte v37;
            long v44;
            long v47;
            long v52;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v77;
            long v78;
            long v85;
            long v89;
            long v94;
            long v95;
            long v99;
            long v102;
            long v114;
            long v120;
            long v127;
            long v134;
            long v145;
            long v150;
            long v151;
            long v156;
            long v161;
            long v169;
            long v175;
            long v189;
            long v193;
            long v199;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            int v210;
            int v211;
            int v212;
            long v213;

        v209 = 1;
        if (arg0 == 0) {
            // goto LABEL_109;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_110;
        }
        if ((arg0[1] instanceof String) == 0) {
            // label LABEL_38:
            // goto LABEL_110;
        }
        v209 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_38;
        }
        if (arg0[0] == 0) {
            // goto LABEL_109;
        }
        v208 = arg0[0].longValue();
        v20 = j0.a ^ v208;
        v21 = v20 ^ 0x3EE4E9A38EB0;
        v209 = ((int)v20) ^ 0x8EB0;
        if (((int)(NativeSupport.raw(33619, v206))) == 0) {
            v213 = Object.lookup();
            return null;
            v44 = new Class[3];
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v213 = v213.findStatic();
            return null;
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v213;
            v67[1] = "\u00a5";
            v67[2] = v65;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 33619, v73);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v208 = 2;
        if ((((int)v208) >= arg0.length) || (((int)v208) < 0)) {
        } else {
            v207 = arg0[v208];
            if (Supplier.class == 0) {
                // goto LABEL_69;
            }
            v37 = v207 instanceof Supplier;
            if (v37 != 0) {
                if (Supplier.class == 0) {
                    // goto LABEL_69;
                }
                if (self.get == 0) {
                    // goto LABEL_69;
                }
                if (v207 == 0) {
                    // goto LABEL_67;
                }
                v207 = v207.get();
                if (NativeSupport.hasException()) {
                    // goto LABEL_69;
                }
                if (CompletableFuture.class == 0) {
                    // goto LABEL_69;
                }
                if ((v207 instanceof CompletableFuture) != 0) {
                    // goto LABEL_74;
                }
        }
        }
        // label LABEL_67:
        v77 = env;
        if (ClassCastException.class == 0) {
            v78 = NativeSupport.raw(a1);
            // goto LABEL_71;
        }
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // label LABEL_69:
        v78 = NativeSupport.exceptionOccurred();
        // label LABEL_71:
        v207 = CompletableFuture.failedFuture(v78);
        // label LABEL_74:
        if (v33 != 0) {
            return null;
        }
        if (v207 == 0) {
            v102 = new MI();
            if (v102 == 0) {
                return null;
            }
            if (v102 != 0) {
                super.<init>(&j0.b);
                v207 = CompletableFuture.failedFuture(v102);
                // goto LABEL_76;
            }
            // label LABEL_109:
            // label LABEL_110:
            return null;
        }
        // label LABEL_76:
        v210 = (int)(v21 >>> 32);
        v211 = ((int)v21) >> 16;
        v212 = (int)v21;
        if (((int)(NativeSupport.raw(33628, v206))) == 0) {
            v114 = Object.lookup();
            v120 = new Class[2];
            v120[0] = Object.class;
            v120[1] = Object.class;
            v127 = MethodType.methodType();
            v134 = new Class[6];
            v134[0] = String.class;
            v134[1] = Integer.TYPE;
            v145 = GetStaticObjectField(Short.class);
            v134[2] = v145;
            v134[3] = Short.TYPE;
            v134[4] = Object.class;
            v134[5] = Throwable.class;
            v150 = MethodType.methodType();
            v151 = MethodHandleNatives.linkMethodHandleConstant();
            v156 = new Class[2];
            v156[0] = Object.class;
            v156[1] = Throwable.class;
            v213 = MethodType.methodType();
            v161 = new Class[6];
            v161[0] = MethodHandles.Lookup.class;
            v161[1] = String.class;
            v161[2] = MethodType.class;
            v161[3] = MethodType.class;
            v161[4] = MethodHandle.class;
            v161[5] = MethodType.class;
            v169 = MethodType.methodType();
            v205 = v114.findStatic();
            return null;
            v175 = new Class[5];
            v175[0] = j0.class;
            v175[1] = String.class;
            v175[2] = Integer.TYPE;
            v175[3] = Short.TYPE;
            v175[4] = Short.TYPE;
            v189 = MethodType.methodType();
            v193 = new Object[6];
            v193[0] = v114;
            v193[1] = "accept";
            v193[2] = v189;
            v193[3] = v127;
            v193[4] = v151;
            v193[5] = v213;
            v206 = InternalUtil.invokeMethodHandle();
            v206 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v206);
            v206 = sub_46EF4360ED20(a1, 33628, v199);
        }
        v85 = new Object[5];
        v85[0] = self;
        v85[1] = arg0[1];
        v89 = Integer.valueOf();
        v85[2] = v89;
        v94 = Short.valueOf();
        v85[3] = v94;
        v95 = Short.valueOf();
        v85[4] = v95;
        v99 = InternalUtil.invokeSpread();
        if (v207 != 0) {
            v207 = v207.whenComplete(v99);
            return null;
        }
        // goto LABEL_109;
    }

    // native EA: 0x46ef3b5ab2c0  ((Ljava/lang/String;ISSLjava/lang/Object;Ljava/lang/Throwable;)V)
    // lift confidence: medium
    private void lambda$startLoad$0(String arg0, int arg1, short arg2, short arg3, Object arg4, Throwable arg5) {
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v30;
            long v32;
            long v39;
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
            long v118;
            long v119;
            long v120;
            long v122;

        v122 = 48;
        v120 = (arg3 | (((long)arg1) << 32)) | ((int)(arg2 << 16));
        v14 = v120 ^ j0.a;
        if (((int)(NativeSupport.raw(33622, v118))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            v119 = v30.findStatic();
            return;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v30;
            v53[1] = "\u00a5";
            v53[2] = v51;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 33622, v59);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (v26 != 0) {
        } else {
            return;
        }
        if (self != 0) {
            self.J(arg0);
            return;
        } else {
            v61 = env;
            if (NullPointerException.class == 0) {
                v62 = NativeSupport.raw(a1);
                // label LABEL_54:
                v65 = env;
                if (MI.class != 0) {
                    if ((NativeSupport.raw(a1, v62, MI.class)) != 0) {
                        if (((int)(NativeSupport.raw(33626, v118))) == 0) {
                            v81 = Object.lookup();
                            return;
                            v83 = new Class[3];
                            v83[0] = MethodHandles.Lookup.class;
                            v83[1] = String.class;
                            v83[2] = MethodType.class;
                            v90 = MethodType.methodType();
                            return;
                            v81.findStatic();
                            return;
                            v95 = new Class[3];
                            v95[0] = Object.class;
                            v95[1] = Long.TYPE;
                            v95[2] = Long.TYPE;
                            v104 = MethodType.methodType();
                            v106 = new Object[3];
                            v106[0] = v81;
                            v106[1] = "\u00a5";
                            v106[2] = v104;
                            v118 = InternalUtil.invokeMethodHandle();
                            v118 = InternalUtil.spreadOf();
                            v112 = NewGlobalRef(v118);
                            v118 = sub_46EF4360ED20(a1, 33626, v112);
                        }
                        v67 = new Object[3];
                        v67[0] = v62;
                        v72 = Long.valueOf();
                        v67[1] = v72;
                        v73 = Long.valueOf();
                        v67[2] = v73;
                        v77 = InternalUtil.invokeSpread();
                        if (v77 == 0) {
                            return;
                        }
                        v78 = env;
                        // label LABEL_70:
                        NativeSupport.raw(a1);
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v78 = env;
                // goto LABEL_70;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v62 = NativeSupport.exceptionOccurred();
        // goto LABEL_54;
    }

    // native EA: 0x46ef3b5ac620  ((I)[Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    private static CompletableFuture[] lambda$preload$2(int arg0) {
            String v9;
            long v10;
            int v11;
            long v13;
            String v14;
            Object v15;
            Object v16;
            long v17;
            long v18;
            byte v19;

        if (arg0 < 0) {
            v9 = v19;
            v11 = -arg0;
            do {
                *v9 = (v11 - (10 * 0xA)) | 0x30;
                v13 = 1 + 1;
                v14 = --v9;
                ++v10;
            } while (v11 > 9);
            *v14 = 45;
            if (v13 != 0) {
                v15 = &0;
                sub_46EF43749FB0(&0, v14, v13, 1);
                if ((*((&0) + 1)) >= 0x10) {
                }
            } else {
                *((&0) + 1) = 15;
                LOBYTE(0) = 0;
                v16 = &0;
            }
            if ((*((&0) + 1)) >= 0x10) {
                if (((long)((*((&0) + 1)) + 1)) < 0x1000) {
                    v18 = (*((&0) + 1)) + 1;
                } else {
                    v17 = *(0 - 8);
                    if (((long)((0 - 8) - v17)) >= 0x20) {
                        sub_46EF43B3873C(0, 0, 0, 0);
                        __debugbreak();
                    }
                    v18 = (*((&0) + 1)) + 40;
                }
                NativeSupport.raw(v17, v18);
            }
            *((&0) + 1) = 15;
        } else {
            new CompletableFuture[(int)arg0];
        }
            return new CompletableFuture[(int)arg0];
    }

    // native EA: 0x46ef3b5ac7f0  ((Ljava/util/function/Function;Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    private CompletableFuture lambda$preload$0(Function arg0, String arg1) {
            long v9;
            long v13;
            long v16;
            long v22;
            long v33;
            long v35;
            long v38;
            long v41;
            long v47;
            long v53;
            long v57;
            long v63;
            long v65;
            long v71;
            long v72;
            long v74;
            long v76;
            long v77;

        if (((int)(NativeSupport.raw(33629, v74))) == 0) {
            v16 = Object.lookup();
            return null;
            new Class[0];
            v22 = MethodType.methodType();
            v71 = new Class[2];
            v71[0] = Function.class;
            v71[1] = String.class;
            v65 = (int)(((int)(v71 >>> 32)) >>> 32);
            v72 = MethodType.methodType();
            v65 = 6;
            v33 = MethodHandleNatives.linkMethodHandleConstant();
            v35 = new Class[0];
            v76 = MethodType.methodType();
            v38 = new Class[6];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v38[3] = MethodType.class;
            v38[4] = MethodHandle.class;
            v38[5] = MethodType.class;
            v47 = MethodType.methodType();
            v16.findStatic();
            return null;
            v72 = new Class[2];
            v72[0] = Function.class;
            v72[1] = String.class;
            v53 = MethodType.methodType();
            v57 = new Object[6];
            v57[0] = v16;
            v57[1] = "get";
            v57[2] = v53;
            v57[3] = v22;
            v57[4] = v33;
            v57[5] = v76;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(a1, 33629, v63);
        }
        v9 = new Object[2];
        v9[0] = arg0;
        v9[1] = arg1;
        v13 = InternalUtil.invokeSpread();
        if (self != 0) {
            v77 = self.c(arg1);
        }
    }

    // native EA: 0x46ef3b5ad520  ((Ljava/util/function/Function;Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: high
    private static CompletableFuture lambda$preload$1(Function arg0, String arg1) {
            long v12;

        if (arg0 != 0) {
            v12 = arg0.apply(arg1);
            if ((CompletableFuture.class == 0) || ((v12 instanceof CompletableFuture) != 0)) {
                return null;
            }
        }
    }

    // native EA: 0x46ef3b5ad660  ((Ljava/util/concurrent/CompletableFuture;JLjava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V)
    // lift confidence: low
    private void lambda$get$0(CompletableFuture arg0, long arg1, String arg2, Object arg3, Throwable arg4) {
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            int v29;
            long v34;
            long v36;
            long v39;
            long v45;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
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
            long v91;
            long v98;
            long v100;
            long v104;
            long v109;
            long v111;
            long v115;
            long v117;
            long v123;
            long v125;
            long v127;
            long v129;
            long v134;
            long v135;
            long v139;
            long v141;
            long v143;
            long v150;
            long v155;
            long v164;
            long v166;
            long v172;
            long v177;
            long v181;
            long v182;
            long v183;
            long v185;

        v14 = j0.a ^ arg1;
        if (((int)(NativeSupport.raw(33631, v181))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v39 = env;
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v45 = MethodType.methodType();
            v185 = v34.findStatic();
            return;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "\u00a5";
            v59[2] = v57;
            v181 = InternalUtil.invokeMethodHandle();
            v181 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v181);
            v181 = sub_46EF4360ED20(a1, 33631, v65);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        if (arg4 == 0) {
            // label LABEL_24:
            if (CompletableFuture.class == 0) {
                // goto LABEL_113;
            }
            if (self.complete == 0) {
                // goto LABEL_113;
            }
            v182 = arg0.complete(arg3);
            // goto LABEL_28;
            // goto LABEL_113;
            // label LABEL_111:
            v109 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_113;
            // label LABEL_161:
            v125 = NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        if (CompletableFuture.class == 0) {
            // goto LABEL_64;
        }
        if (self.completeExceptionally == 0) {
            // goto LABEL_64;
        }
        if (arg0 == 0) {
            v67 = env;
            if (NullPointerException.class == 0) {
                v68 = NativeSupport.raw(a1);
                // label LABEL_65:
                v71 = env;
                if (MI.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_130;
                }
                if ((NativeSupport.raw(a1, v68, MI.class)) == 0) {
                    v87 = v68 instanceof MI;
                    // label LABEL_116:
                    if (v87 != 0) {
                        if (((int)(NativeSupport.raw(33633, v181))) == 0) {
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
                            v155[0] = Object.class;
                            v155[1] = Long.TYPE;
                            v155[2] = Long.TYPE;
                            v164 = MethodType.methodType();
                            v166 = new Object[3];
                            v166[0] = v141;
                            v166[1] = "\u00a5";
                            v166[2] = v164;
                            v181 = InternalUtil.invokeMethodHandle();
                            v181 = InternalUtil.spreadOf();
                            v172 = NewGlobalRef(v181);
                            v181 = sub_46EF4360ED20(a1, 33633, v172);
                        }
                        v129 = new Object[3];
                        v129[0] = v68;
                        v134 = Long.valueOf();
                        v129[1] = v134;
                        v135 = Long.valueOf();
                        v129[2] = v135;
                        v139 = InternalUtil.invokeSpread();
                        if (v139 != 0) {
                            Throw();
                            return;
                        }
                        // label LABEL_165:
                        return;
                    }
                    // label LABEL_130:
                    Throw(v68);
                    return;
                }
                if (((int)(NativeSupport.raw(33632, v181))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_113;
                    }
                    if (lookup == 0) {
                        // goto LABEL_113;
                    }
                    v89 = Object.lookup();
                    // goto LABEL_113;
                    v74 = env;
                    if (Class.class == 0) {
                        // goto LABEL_159;
                    }
                    v91 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v74 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_159;
                    }
                    NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
                    v74 = env;
                    if (String.class == 0) {
                        // goto LABEL_159;
                    }
                    NativeSupport.raw(a1, v91, 1, String.class);
                    v74 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_159;
                    }
                    NativeSupport.raw(a1, v91, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_113;
                    }
                    v98 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_113;
                    }
                    // goto LABEL_113;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_113;
                    }
                    v100 = env;
                    if (self.findStatic == 0) {
                        v125 = NativeSupport.raw(a1);
                        // goto LABEL_114;
                    }
                    v177 = NativeSupport.raw(a1, "a");
                    v89.findStatic();
                    // goto LABEL_113;
                    v74 = env;
                    if (Class.class == 0) {
                        // goto LABEL_159;
                    }
                    v104 = NativeSupport.raw(a1, 3, Class.class, 0, v177, v98, MethodHandles.Lookup.class, v181);
                    v74 = env;
                    if (Object.class == 0) {
                        // goto LABEL_159;
                    }
                    NativeSupport.raw(a1, v104, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_113;
                    }
                    v109 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_161;
                    }
                    v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v104[1] = v111;
                    v104[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_113;
                    }
                    v115 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_113;
                    }
                    v74 = env;
                    if (Object.class == 0) {
                        // label LABEL_159:
                        v125 = NativeSupport.raw(a1);
                        // goto LABEL_114;
                    }
                    v117 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
                    v117[0] = v89;
                    v117[1] = "\u00a5";
                    v117[2] = v115;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_113;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_113;
                    }
                    v181 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_113;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_113;
                    }
                    v181 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_113;
                    }
                    v123 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(a1, 33632, v123);
                }
                v74 = env;
                v75 = NativeSupport.raw(a1, 3, Object.class, 0, v16);
                v75[0] = v68;
                if (Long.class == 0) {
                    // goto LABEL_113;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_113;
                }
                v81 = Long.valueOf();
                v75[1] = v81;
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                v82 = Long.valueOf();
                v75[2] = v82;
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_113;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_113;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_113;
                }
                v86 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_113;
                }
                if (v86 == 0) {
                    // goto LABEL_111;
                }
                Throw();
                // label LABEL_113:
                v125 = NativeSupport.exceptionOccurred();
                // label LABEL_114:
                v127 = env;
                if (MI.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_130;
                }
                v87 = NativeSupport.raw(a1, v125, MI.class);
                // goto LABEL_116;
                // goto LABEL_159;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_64:
            v68 = NativeSupport.exceptionOccurred();
            // goto LABEL_65;
        }
        v182 = v86.completeExceptionally(&0xDB06E59F178F79AF);
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        if (v14 <= 0) {
            v29 = -(v14 != 0);
        }
        v183 = v29;
        if (v14 <= 0) {
            return;
        }
        if (v182 != 0) {
            // goto LABEL_24;
        }
        // label LABEL_28:
        if (self.B != 0) {
            v182 = self.B.remove(arg2);
            return;
        }
        // goto LABEL_165;
    }

    public static void n(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String U() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b5af5b0  ((Ljava/lang/Throwable;)Ljava/lang/Throwable;)
    // lift confidence: high
    private static Throwable a(Throwable arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b5af5c0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3b5afd50  ((JJ)I)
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
        if (j0.class == 0) {
            // goto LABEL_138;
        }
        if (j0.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (j0.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= j0.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (j0.d[0] != 0) {
            // goto LABEL_7;
        }
        if (j0.class == 0) {
            // goto LABEL_138;
        }
        if (j0.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (j0.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= j0.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((j0.c[0] != 0) && ((j0.c[0] instanceof String) != 0)) {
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
                    v62 = ((-15) + ((v5 >> 35) & 0x7F)) + ((((-15) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = j0.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (j0.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = j0.c[0].toCharArray();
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
                        if (j0.class == 0) {
                            break;
                        }
                        if (j0.d == 0) {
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
                        if (j0.d == 0) {
                            // goto LABEL_135;
                        }
                        j0.d[(int)v6] = v50;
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

    // native EA: 0x46ef3b5b0c10  (()V)
    // lift confidence: low
    private static void a() {
            long v30;
            long v32;
            long v34;
            long v36;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v65;
            long v66;
            long v67;
            long v68;
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            Object[] v89 = new Object[4];
            Object[] v92 = new Object[3];
            Object[] v94 = new Object[4];
            Object[] v96 = new Object[5];
            Object[] v98 = new Object[4];
            Object[] v99 = new Object[4];
            Object[] v100 = new Object[8];
            Object[] v102 = new Object[8];
            Object[] v104 = new Object[11];

        if (((int)(NativeSupport.raw(33634, v75))) != 0) {
            if (j0.c == 0) {
                // goto LABEL_56;
            }
        } else {
            __rdtsc();
            v30 = NativeSupport.newString(&0x7500370018005F);
            v75 = v30.intern();
            v32 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 33634, v32);
            if (j0.c == 0) {
                // goto LABEL_56;
            }
        }
        j0.c[0] = v75;
        if (((int)(NativeSupport.raw(33635, v74))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(stack);
            v74 = v34.intern();
            v36 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 33635, v36);
        }
        j0.c[1] = v74;
        if (((int)(NativeSupport.raw(33636, v73))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v37 = NativeSupport.newString(stack);
            v73 = v37.intern();
            v39 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(env, 33636, v39);
        }
        j0.c[2] = v73;
        j0.c[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(33637, v72))) != 0) {
            if (j0.d == 0) {
                // goto LABEL_56;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            v72 = v40.intern();
            v42 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(env, 33637, v42);
            if (j0.d == 0) {
                // goto LABEL_56;
            }
        }
        j0.d[3] = v72;
        if (((int)(NativeSupport.raw(33638, v71))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x2A00390034001B);
            v71 = v43.intern();
            v45 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(env, 33638, v45);
        }
        j0.c[4] = v71;
        j0.c[5] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(33639, v70))) != 0) {
            if (j0.d != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v70 = v46.intern();
            v48 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 33639, v48);
            if (j0.d != 0) {
                // label LABEL_36:
                j0.d[5] = v70;
                if (((int)(NativeSupport.raw(33640, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v69 = v49.intern();
                    v51 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 33640, v51);
                }
                j0.c[6] = v69;
                if (((int)(NativeSupport.raw(33641, v68))) != 0) {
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
                    v52 = NativeSupport.newString(stack);
                    v68 = v52.intern();
                    v54 = NewGlobalRef(v68);
                    v68 = sub_46EF4360ED20(env, 33641, v54);
                }
                j0.c[7] = v68;
                if (((int)(NativeSupport.raw(33642, v67))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v67 = v55.intern();
                    v57 = NewGlobalRef(v67);
                    v67 = sub_46EF4360ED20(env, 33642, v57);
                }
                j0.c[8] = v67;
                if (((int)(NativeSupport.raw(33643, v66))) != 0) {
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
                    v58 = NativeSupport.newString(stack);
                    v66 = v58.intern();
                    v60 = NewGlobalRef(v66);
                    v66 = sub_46EF4360ED20(env, 33643, v60);
                }
                j0.c[9] = v66;
                if (((int)(NativeSupport.raw(33644, v65))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(stack);
                    v65 = v61.intern();
                    v63 = NewGlobalRef(v65);
                    v65 = sub_46EF4360ED20(env, 33644, v63);
                }
                j0.c[10] = v65;
                return;
            }
        }
        // label LABEL_56:
    }

    // native EA: 0x46ef3b5b2050  ((JJ)Ljava/lang/Class;)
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

        v53 = j0.a(arg0);
        v54 = v53;
        if (j0.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= j0.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((j0.c[0] == 0) || (v15 = j0.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((j0.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (j0.class == 0) {
            // goto LABEL_41;
        }
        if (j0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (j0.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, j0.class, j0.d);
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
        if (j0.class == 0) {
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
        if (j0.class == 0) {
            // goto LABEL_41;
        }
        if (j0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, j0.class, j0.c);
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

    // native EA: 0x46ef3b5b2830  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b5b2cb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (j0.a == 0) {
            // goto LABEL_4;
        }
        v30 = j0.a(arg0);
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
                if (j0.class == 0) {
                    // goto LABEL_4;
                }
                if (j0.b == 0) {
                    // goto LABEL_4;
                }
                v30 = j0.b(v30);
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

    // native EA: 0x46ef3b5b3090  ((JJ)Ljava/lang/reflect/Field;)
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

        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (j0.a == 0) {
            // goto LABEL_4;
        }
        v150 = j0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (j0.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (j0.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= j0.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (j0.c[0] != 0) {
            v16 = j0.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (j0.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (j0.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < j0.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (j0.d[0] != 0) {
                        v150 = j0.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (j0.d[0] != 0) {
                            v150 = j0.d[0].substring(v151);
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
                            if (j0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (j0.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = j0.b(v150);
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
                            if (j0.d[0] != 0) {
                                v150 = j0.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (j0.d[0] != 0) {
                                    v150 = j0.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (j0.d[0] != 0) {
                                        v150 = j0.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = j0.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (j0.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = j0.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (j0.c == 0) {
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
                                                if (j0.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                j0.c[(int)v151] = v124;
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
                                                        if (j0.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (j0.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = j0.b(v150);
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
                                            if (j0.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = j0.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(33645, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 33645, v94);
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
                                                if (((int)(NativeSupport.raw(33646, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 33646, v148);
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
                                            if (j0.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = j0.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = j0.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (j0.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (j0.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = j0.b(&0x1A1E9710A88D3);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = j0.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (j0.class == 0) {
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
        v108 = j0.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (j0.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = j0.c[0].getKey();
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

    // native EA: 0x46ef3b5b5070  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b5b57f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (j0.a == 0) {
            // goto LABEL_4;
        }
        v37 = j0.a(arg0);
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
                if (j0.class == 0) {
                    // goto LABEL_4;
                }
                if (j0.b == 0) {
                    // goto LABEL_4;
                }
                v37 = j0.b(v37);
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

    // native EA: 0x46ef3b5b5c50  ((JJ)Ljava/lang/reflect/Method;)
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

        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (j0.a == 0) {
            // goto LABEL_4;
        }
        v315 = j0.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (j0.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (j0.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= j0.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((j0.c[0] == 0) || (v16 = j0.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = j0.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (j0.c[0] != 0) {
                v315 = j0.c[0].getKey();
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
        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (j0.b == 0) {
            // goto LABEL_4;
        }
        v315 = j0.b(v315);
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
                if (j0.class == 0) {
                    // goto LABEL_4;
                }
                if (j0.b == 0) {
                    // goto LABEL_4;
                }
                v315 = j0.b(v315);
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
        if (j0.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (j0.a == 0) {
                // goto LABEL_4;
            }
            v315 = j0.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(33647, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 33647, v105);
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
                v315 = j0.b(&0x1A1E9710A88D3);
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
                            if (j0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (j0.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = j0.b(v315);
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
                        if (j0.c == 0) {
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
                        if (j0.c == 0) {
                            // goto LABEL_289;
                        }
                        j0.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(33651, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 33651, v172);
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
                        if (((int)(NativeSupport.raw(33652, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 33652, v197);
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
                        if (j0.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = j0.c[0].getName();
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
                        if (j0.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = j0.c[0].getName();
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
                                if (((int)(NativeSupport.raw(33658, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 33658, v223);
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
                        if (j0.class == 0) {
                            // goto LABEL_4;
                        }
                        if (j0.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = j0.b(&0x1A1E9710A88D3);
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
            if (j0.class == 0) {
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

    // native EA: 0x46ef3b5b9170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 229) {
            if ((((int)v138) != 65) && (((int)v138) != 88)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 234) || (((int)v138) == 230)) {
            // label LABEL_11:
            if (j0.class == 0) {
                // goto LABEL_22;
            }
            if (j0.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (j0.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, j0.class, j0.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (j0.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, j0.class, j0.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (j0.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, j0.class, j0.a, arg4);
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
                        case 88:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 230:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 234:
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
        if (j0.class == 0) {
            // goto LABEL_22;
        }
        if (j0.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, j0.class, j0.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (j0.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, j0.class, j0.c);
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
        if (j0.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, j0.class, j0.a, arg4);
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
                                if (v138 == 165) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 73) {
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
        if (((int)(NativeSupport.raw(33661, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 33661, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(33662, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 33662, v110);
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
        if (((int)(NativeSupport.raw(33663, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 33663, v113);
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

    // native EA: 0x46ef3b5baf90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = j0.a(arg0);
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

    // native EA: 0x46ef3b5bb610  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (j0.class == 0) {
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
        if (j0.class == 0) {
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
        if (((int)(NativeSupport.raw(33648, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 33648, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(33649, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 33649, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(33650, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 33650, v79);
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
            super.<init>(v86, j0.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b5bc7c0  (()V)
    // lift confidence: low
    private static void _3149cce60ab9b26ab17841070a5fae8d() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v52;
            long v56;
            long v58;
            int v62;
            long v66;
            long v68;
            long v75;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v98;
            long v100;
            long v101;
            long v103;
            long v105;
            long v107;
            long v113;
            long v121;
            long v124;
            long v133;
            long v135;
            long v139;
            long v140;
            long v142;
            int v144;
            int v147;
            long v157;
            long v162;
            long v163;
            long v165;
            long v166;
            long v167;
            long v169;
            long v191;
            long v192;
            long v193;
            long v194;
            long v195;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            int v218;
            Object[] v221 = new Object[2];
            Object[] v223 = new Object[6];
            Object[] v224 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v192 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v192 == 0) {
            // goto LABEL_191;
        }
        v192 = v192.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qu == 0) {
            // goto LABEL_4;
        }
        v192 = odd.qu(v192);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (j0.class == 0) {
            // goto LABEL_4;
        }
        if (j0.a == 0) {
            // goto LABEL_4;
        }
        j0.a = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = j0.a ^ 0x45EE4D54BA29;
        v192 = (int)(((j0.a ^ 0x45EE4D54BA29) >> 32) >>> 32);
        v192 = 11;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v192 = new Object[(int)v192];
        if (v192 == 0) {
            // goto LABEL_4;
        }
        if (j0.c == 0) {
            // goto LABEL_4;
        }
        j0.c = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v192 = 11;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v192 = new String[(int)v192];
        if (v192 == 0) {
            // goto LABEL_4;
        }
        if (j0.d == 0) {
            // goto LABEL_4;
        }
        j0.d = v192;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (j0.a == 0) {
            // goto LABEL_4;
        }
        j0.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(33653, v191))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v66 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v68[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v68[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v204 = v66.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v80 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "\u00a5";
            v91[2] = v89;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v191 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v191 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 33653, v97);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 == 0) {
            // goto LABEL_51;
        }
        if (((int)(NativeSupport.raw(33654, v203))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v98 = NativeSupport.newString(&0x620073004E0069);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v203 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v203);
            v35 = sub_46EF4360ED20(a1, 33654, v100);
        }
        v194.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(33655, v191))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v105 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v107 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v107[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v107[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v107[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v113 = MethodType.methodType();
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
            v105.findStatic();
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
            v121 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v124 = env;
            NativeSupport.raw(a1, v121, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v121[1] = Long.TYPE;
            v121[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v135 = new Object[3];
            v135[0] = v105;
            v135[1] = "\u00a5";
            v135[2] = v133;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v191 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v191 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v139 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 33655, v139);
        }
        v37 = new Object[3];
        v37[0] = v35;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        InternalUtil.invokeSpread();
        // label LABEL_51:
        if (((int)(NativeSupport.raw(33656, v202))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v101 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v202 = v101.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v103 = NewGlobalRef(v202);
            v47 = sub_46EF4360ED20(a1, 33656, v103);
        }
        v192 = Cipher.getInstance(v47);
        v193 = (int)(((int)(v192 >>> 32)) >>> 32);
        v193 = 2;
        if (((int)(NativeSupport.raw(33657, v201))) != 0) {
        } else {
            __rdtsc();
            v140 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v201 = v140.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v142 = NewGlobalRef(v201);
            v52 = sub_46EF4360ED20(a1, 33657, v142);
        }
        v194.m256i_i64[0] = v52;
        v194.m256i_i64[0] = SecretKeyFactory.getInstance(v194);
        v194.m256i_i32[2] = 8;
        v56 = new byte[8];
        v194.m256i_i64[1] = v56;
        if (v56 != 0) {
            v194.m256i_i64[2] = v56;
            v194.m256i_i32[6] = 0;
            v58 = HIBYTE(j0.a);
            v195 = (int)(((int)(v58 >>> 32)) >>> 32);
            v195 = (byte)v58;
            if ((v194.m256i_i32[6] >= v56.length) || (v194.m256i_i32[6] < 0)) {
                // label LABEL_138:
                // goto LABEL_192;
            }
            NativeSupport.setByteArrayRegion(v56, v194.m256i_u32[6], 1, v195);
            while (1) {
                v194.m256i_i64[2] = v194.m256i_i64[1];
                v194.m256i_i32[6] = 1;
                v195 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v194.m256i_i64[1] == 0) {
                    break;
                }
                v147 = v194.m256i_i64[1].length;
                if ((v194.m256i_i32[6] >= v147) || (v194.m256i_i32[6] < 0)) {
                    // goto LABEL_138;
                }
                NativeSupport.setByteArrayRegion(v194.m256i_i64[1], v194.m256i_u32[6], 1, v195);
                if (0 >= 0xFF) {
                    v218 = *v194.m256i_i8;
                    *v194.m256i_i8 = v218;
                } else {
                    v144 = 0 + 1;
                }
                v194.m256i_i32[4] = ++v62;
                v194.m256i_i32[6] = 8;
                if (8 == 64) {
                    v194.m256i_i64[2] = new DESKeySpec();
                    if (v194.m256i_i64[2] != 0) {
                        *(v194.m256i_u64[2]) = *(v194.m256i_u64[1]);
                        v194.m256i_i64[1] = v194.m256i_i64[3];
                        v194.m256i_i64[2] = v194.m256i_i64[3];
                        v194.m256i_i64[3] = v194.m256i_i64[2];
                        if (v194.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v194.m256i_u64[3]);
                        if (v194.m256i_i64[0] == 0) {
                            break;
                        }
                        v194.m256i_i64[0] = v194.m256i_i64[0].generateSecret(v194.m256i_u64[1]);
                        v157 = new IvParameterSpec();
                        v194.m256i_i64[1] = v157;
                        if (v157 != 0) {
                            v194.m256i_i64[2] = v157;
                            v194.m256i_i32[6] = 8;
                            v194.m256i_i64[3] = new byte[8];
                            if (v194.m256i_i64[3] != 0) {
                                if (v194.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v194.m256i_u64[3]);
                                if (v192 == 0) {
                                    break;
                                }
                                v192.init(v193);
                                if (((int)(NativeSupport.raw(33659, v200))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v163 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v200 = v163.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v165 = NewGlobalRef(v200);
                                    v162 = sub_46EF4360ED20(a1, 33659, v165);
                                }
                                v193 = -1;
                                if (((int)(NativeSupport.raw(33660, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v167 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v199 = v167.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v169 = NewGlobalRef(v199);
                                    v166 = sub_46EF4360ED20(a1, 33660, v169);
                                }
                                v194.m256i_i64[0] = v166;
                                if (v162 == 0) {
                                    break;
                                }
                                v193 = v162.getBytes(v194);
                                v194.m256i_i64[0] = v193;
                                if (v192 == 0) {
                                    break;
                                }
                                v193 = v192.doFinal(v194);
                                v193 = j0.a(v193);
                                if (v193 == 0) {
                                    break;
                                }
                                v193 = v193.intern();
                                if ((v144 - 255) <= 0xFFFFFEFF) {
                                }
                                j0.b = v193;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_191:
            // label LABEL_192:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
