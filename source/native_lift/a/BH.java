package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/BH
public class BH implements AutoCloseable {

    public static String G; // Ljava/lang/String;
    public static String v; // Ljava/lang/String;
    public static String Z; // Ljava/lang/String;
    public static String U; // Ljava/lang/String;
    public static String h; // Ljava/lang/String;
    public static String q; // Ljava/lang/String;
    private AtomicBoolean K; // Ljava/util/concurrent/atomic/AtomicBoolean;
    private CEx u; // La/CEx;
    private iN k; // La/iN;
    private CF4 X; // La/CF4;
    private mY f; // La/mY;
    private cr s; // La/cr;
    private static String[] d; // [Ljava/lang/String;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] g; // [Ljava/lang/Object;
    private static String[] i; // [Ljava/lang/String;

    public BH(CEx arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef362808d0  (()V)
    // lift confidence: low
    public void m() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v24;
            long v29;
            long v30;
            long v35;
            long v37;
            long v44;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v68;
            long v69;
            long v72;
            long v75;
            long v76;
            long v82;
            long v83;
            long v87;
            long v89;
            long v91;
            long v98;
            long v106;
            long v115;
            long v117;
            long v123;
            byte v124;
            long v126;
            long v127;
            long v129;
            long v136;
            long v138;
            long v142;
            long v147;
            long v149;
            long v153;
            long v155;
            long v161;
            long v163;
            long v165;
            long v170;
            long v171;
            long v175;
            long v177;
            long v179;
            long v186;
            long v191;
            long v200;
            long v202;
            long v208;
            long v214;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;

        v7 = BH.a ^ 0x228688013789;
        if (((int)(NativeSupport.raw(95819, v219))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v44 = MethodType.methodType();
            v223 = v35.findStatic();
            return;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "G";
            v60[2] = v58;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 95819, v66);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // goto LABEL_26;
        }
        if (self == 0) {
            v68 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_64:
                v69 = NativeSupport.exceptionOccurred();
                // goto LABEL_65;
            }
        }
        if (BH.class == 0) {
            // goto LABEL_64;
        }
        if (self.K == 0) {
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v221 = 0;
        v222 = 1;
        if (AtomicBoolean.class == 0) {
            // goto LABEL_64;
        }
        if (self.compareAndSet == 0) {
            // goto LABEL_64;
        }
        if (self.K != 0) {
            v220 = self.K.compareAndSet(v221);
            if (((int)v220) == 0) {
                return;
            }
            // label LABEL_26:
            if (((int)(NativeSupport.raw(95822, v219))) == 0) {
                v89 = Object.lookup();
                return;
                v91 = new Class[3];
                v91[0] = MethodHandles.Lookup.class;
                v91[1] = String.class;
                v91[2] = MethodType.class;
                v98 = MethodType.methodType();
                return;
                v89.findStatic();
                v106 = new Class[3];
                v106[0] = Object.class;
                v106[1] = Long.TYPE;
                v106[2] = Long.TYPE;
                v115 = MethodType.methodType();
                v117 = new Object[3];
                v117[0] = v89;
                v117[1] = "G";
                v117[2] = v115;
                v219 = InternalUtil.invokeMethodHandle();
                v219 = InternalUtil.spreadOf();
                v123 = NewGlobalRef(v219);
                v219 = sub_46EF4360ED20(a1, 95822, v123);
            }
            v24 = new Object[3];
            v24[0] = self;
            v29 = Long.valueOf();
            v24[1] = v29;
            v30 = Long.valueOf();
            v24[2] = v30;
            InternalUtil.invokeSpread();
            return;
            // goto LABEL_64;
        }
        v68 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_64;
        // label LABEL_189:
        v69 = NativeSupport.raw(a1);
        // label LABEL_65:
        v72 = env;
        if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
            v124 = v69 instanceof Pl;
            // goto LABEL_144;
        }
        if (((int)(NativeSupport.raw(95820, v219))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            if (lookup == 0) {
                // goto LABEL_115;
            }
            v126 = Object.lookup();
            // goto LABEL_115;
            v75 = env;
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v129 = NativeSupport.raw(a1, 3, Class.class, 0);
            v75 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
            v75 = env;
            if (String.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v129, 1, String.class);
            v75 = env;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v129, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_115;
            }
            v136 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            // goto LABEL_115;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            v138 = env;
            if (self.findStatic == 0) {
                v127 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v214 = NativeSupport.raw(a1, aBxes);
            v126.findStatic();
            // goto LABEL_115;
            v75 = env;
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v142 = NativeSupport.raw(a1, 3, Class.class, 0, v214, v136, MethodHandles.Lookup.class, v219);
            v75 = env;
            if (Object.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v142, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_115;
            }
            v147 = env;
            if (Long.TYPE == 0) {
                // label LABEL_195:
                v127 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v149 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v142[1] = v149;
            v142[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v75 = env;
            if (Object.class == 0) {
                // label LABEL_141:
                v127 = NativeSupport.raw(a1);
                // goto LABEL_142;
            }
            v155 = NativeSupport.raw(a1, 3, Object.class, 0, v142);
            v155[0] = v126;
            v155[1] = "G";
            v155[2] = v153;
            if (InternalUtil.class == 0) {
                // goto LABEL_115;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_115;
            }
            v219 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_115;
            }
            v219 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_115;
            }
            v161 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 95820, v161);
        }
        v75 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        v76 = NativeSupport.raw(a1, 3, Object.class, 0, v9);
        v76[0] = v69;
        if (Long.class == 0) {
            // goto LABEL_115;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_115;
        }
        v82 = Long.valueOf();
        v76[1] = v82;
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        v83 = Long.valueOf();
        v76[2] = v83;
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_115;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_115;
        }
        v87 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if (v87 == 0) {
            v147 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_115;
            // goto LABEL_195;
        }
        Throw();
        // label LABEL_115:
        v127 = NativeSupport.exceptionOccurred();
        // label LABEL_142:
        v163 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_186;
        }
        v124 = NativeSupport.raw(a1, v127, Pl.class);
        // label LABEL_144:
        if (v124 == 0) {
            // goto LABEL_186;
        }
        if (((int)(NativeSupport.raw(95821, v219))) == 0) {
            v177 = Object.lookup();
            return;
            v179 = new Class[3];
            v179[0] = MethodHandles.Lookup.class;
            v179[1] = String.class;
            v179[2] = MethodType.class;
            v186 = MethodType.methodType();
            return;
            v177.findStatic();
            return;
            v191 = new Class[3];
            v191[0] = Object.class;
            v191[1] = Long.TYPE;
            v191[2] = Long.TYPE;
            v200 = MethodType.methodType();
            v202 = new Object[3];
            v202[0] = v177;
            v202[1] = "G";
            v202[2] = v200;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v208 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 95821, v208);
        }
        v165 = new Object[3];
        v165[0] = v127;
        v170 = Long.valueOf();
        v165[1] = v170;
        v171 = Long.valueOf();
        v165[2] = v171;
        v175 = InternalUtil.invokeSpread();
        if (v175 != 0) {
            Throw();
        }
    }

    // native EA: 0x46ef36282f80  (()V)
    // lift confidence: low
    public void F() {
            long v12;
            long v17;
            long v18;

        v12 = Long.valueOf(BH.a ^ 0x37501793E3C6);
        // [invalid target] BH.a ^ 0x37501793E3C6[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_18:
            return;
        }
        v18 = self.v(BH.a ^ 0x37501793E3C6);
        v17 = self.K(v18);
        return;
        // goto LABEL_18;
    }

    // native EA: 0x46ef36283340  ((La/Yl;)V)
    // lift confidence: low
    public void u(Yl arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v37;
            long v40;
            long v46;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v68;
            long v70;
            long v73;
            long v78;
            long v92;
            long v94;
            long v98;
            long v100;
            long v101;
            long v104;
            long v109;
            long v112;
            long v113;
            long v117;
            long v120;
            long v122;
            long v127;
            long v128;
            long v132;
            long v133;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v167;
            long v176;
            long v177;
            long v178;
            long v180;
            long v181;

        v8 = BH.a ^ 0x5B11C1BF1B77;
        if (((int)(NativeSupport.raw(95823, v176))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v40 = env;
            NativeSupport.raw(a1, v37, 0, MethodHandles.Lookup.class);
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v46 = MethodType.methodType();
            v177 = v35.findStatic();
            return;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v35;
            v60[1] = "G";
            v60[2] = v58;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 95823, v66);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95824, v176))) == 0) {
            v68 = Object.lookup();
            return;
            v70 = new Class[3];
            v73 = env;
            NativeSupport.raw(a1, v70, 0, MethodHandles.Lookup.class);
            v70[1] = String.class;
            v70[2] = MethodType.class;
            v78 = MethodType.methodType();
            v180 = v68.findStatic();
            return;
            v181 = new Class[2];
            v181[0] = Long.TYPE;
            v181[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v68;
            v94[1] = "G";
            v94[2] = v92;
            v176 = InternalUtil.invokeMethodHandle();
            v176 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v176);
            v176 = sub_46EF4360ED20(a1, 95824, v98);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        return;
        if (v32 == 0) {
            // goto LABEL_89;
        }
        if (v32 != 0) {
            v178 = v32.W();
            // label LABEL_89:
            return;
            v109 = Long.valueOf(BH.a ^ 0x37501793E3C6);
        // [invalid target] BH.a ^ 0x37501793E3C6[0] = /*value unresolved*/ null;
            return;
            v112 = self.v(BH.a ^ 0x37501793E3C6);
            v113 = self.v(BH.a ^ 0x37501793E3C6);
        // [invalid target] if ((self.v(BH.a ^ 0x37501793E3C6)) != 0) {
                v113[0] = /*value unresolved*/ null;
                v117 = Long.valueOf(self.v(BH.a ^ 0x37501793E3C6));
        // [invalid target] self.v(BH.a ^ 0x37501793E3C6)[0] = /*value unresolved*/ null;
                self.C(self.v(BH.a ^ 0x37501793E3C6));
                return;
            }
            // goto LABEL_158;
        } else {
            v100 = env;
            if (NullPointerException.class == 0) {
                v101 = NativeSupport.raw(a1);
                // label LABEL_87:
                v104 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v101, Pl.class)) != 0) {
                        // goto LABEL_89;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v120 = env;
                if (VJ.class != 0) {
                    if ((NativeSupport.raw(a1, v101, VJ.class)) != 0) {
                        if (((int)(NativeSupport.raw(95826, v176))) == 0) {
                            v136 = Object.lookup();
                            return;
                            v138 = new Class[3];
                            v138[0] = MethodHandles.Lookup.class;
                            v138[1] = String.class;
                            v138[2] = MethodType.class;
                            v145 = MethodType.methodType();
                            return;
                            v136.findStatic();
                            return;
                            v150 = new Class[3];
                            v150[0] = Object.class;
                            v150[1] = Long.TYPE;
                            v150[2] = Long.TYPE;
                            v159 = MethodType.methodType();
                            v161 = new Object[3];
                            v161[0] = v136;
                            v161[1] = "G";
                            v161[2] = v159;
                            v176 = InternalUtil.invokeMethodHandle();
                            v176 = InternalUtil.spreadOf();
                            v167 = NewGlobalRef(v176);
                            v176 = sub_46EF4360ED20(a1, 95826, v167);
                        }
                        v122 = new Object[3];
                        v122[0] = v101;
                        v127 = Long.valueOf();
                        v122[1] = v127;
                        v128 = Long.valueOf();
                        v122[2] = v128;
                        v132 = InternalUtil.invokeSpread();
                        if (v132 == 0) {
                            // label LABEL_158:
                            return;
                        }
                        v133 = env;
                        // label LABEL_128:
                        NativeSupport.raw(a1);
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v133 = env;
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v101 = NativeSupport.exceptionOccurred();
        // goto LABEL_87;
    }

    // native EA: 0x46ef36285340  (()V)
    // lift confidence: low
    public void c() {
            long v8;
            long v13;
            int v19;
            int v22;
            long v26;

        v8 = BH.a ^ 0x244E8412D680;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_37;
        }
        self.y(v8);
        return;
        v19 = BH.a ^ 0x37501793E3C6;
        v19[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_37;
        }
        return;
        v22 = self.v(BH.a ^ 0x37501793E3C6);
        // [invalid target] if ((self.v(BH.a ^ 0x37501793E3C6)) == 0) {
            // label LABEL_37:
            return;
        }
        *((v22) + 1)[0] = /*value unresolved*/ null;
        v26 = Long.valueOf(self.v(BH.a ^ 0x37501793E3C6));
        // [invalid target] self.v(BH.a ^ 0x37501793E3C6)[0] = /*value unresolved*/ null;
        self.C(self.v(BH.a ^ 0x37501793E3C6));
        return;
        // goto LABEL_37;
    }

    // native EA: 0x46ef36286a70  ((La/Yr;)V)
    // lift confidence: low
    public void v(Yr arg0) {
            long v8;
            long v10;
            long v14;
            long v18;
            long v22;
            long v28;
            long v31;
            long v33;
            long v40;
            long v46;
            long v56;
            long v58;
            long v64;
            long v68;
            long v70;
            long v73;

        v8 = BH.a ^ 0x244E8412D680;
        if (((int)(NativeSupport.raw(95828, v68))) == 0) {
            v31 = Object.lookup();
            return;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            v73 = v31.findStatic();
            return;
            v46 = new Class[2];
            v46[0] = Integer.TYPE;
            v46[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v31;
            v58[1] = "u";
            v58[2] = v56;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(env, 95828, v64);
        }
        v10 = new Object[2];
        v14 = Integer.valueOf();
        v10[0] = v14;
        v18 = Long.valueOf();
        v10[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v70 = self.K(v22);
        return;
        v28 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        self.y(v8);
        return;
    }

    // native EA: 0x46ef36285a90  ((Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture K(String arg0) {
            long v9;
            long v15;
            long v24;
            long v29;
            long v33;
            long v47;
            long v49;
            long v50;
            long v52;
            long v55;
            long v58;
            long v66;
            long v69;
            long v73;
            long v79;
            long v80;
            long v82;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v93;

        v9 = BH.a ^ 0x698CAA117096;
        v90 = BH.a ^ 0x698CAA117096;
        v15 = Long.valueOf(v9);
        v9[0] = /*value unresolved*/ null;
        if (self.u == 0) {
            // label LABEL_34:
            return null;
        }
        v89 = self.u.a(arg0);
        if (((int)(NativeSupport.raw(95827, v88))) == 0) {
            v29 = Object.lookup();
            v33 = new Class[1];
            v33[0] = Object.class;
            v93 = MethodType.methodType();
            v87 = new Class[1];
            v47 = env;
            NativeSupport.raw(a1, v87, 0);
            v80 = (int)(((int)(v87 >>> 32)) >>> 32);
            v49 = MethodType.methodType();
            v80 = 6;
            v50 = MethodHandleNatives.linkMethodHandleConstant();
            v52 = new Class[1];
            v52[0] = Throwable.class;
            v87 = MethodType.methodType();
            return null;
            v55 = new Class[6];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v55[3] = MethodType.class;
            v55[4] = MethodHandle.class;
            v55[5] = MethodType.class;
            v66 = MethodType.methodType();
            return null;
            v86 = v29.findStatic();
            return null;
            v82 = new Class[0];
            v69 = MethodType.methodType();
            v73 = new Object[6];
            v73[0] = v29;
            v73[1] = "apply";
            v73[2] = v69;
            v73[3] = v93;
            v73[4] = v50;
            v73[5] = v87;
            v88 = InternalUtil.invokeMethodHandle();
            v88 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(a1, 95827, v79);
        }
        new Object[0];
        v24 = InternalUtil.invokeSpread();
        if (v89 != 0) {
            v89 = v89.exceptionally(v24);
            return null;
        }
        // goto LABEL_34;
    }

    // native EA: 0x46ef362876f0  (()V)
    // lift confidence: low
    public void A() {
            long v12;
            long v15;
            long v16;
            long v20;

        v12 = Long.valueOf(BH.a ^ 0x37501793E3C6);
        // [invalid target] BH.a ^ 0x37501793E3C6[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_27;
        }
        return;
        v15 = self.v(BH.a ^ 0x37501793E3C6);
        v16 = self.v(BH.a ^ 0x37501793E3C6);
        // [invalid target] if ((self.v(BH.a ^ 0x37501793E3C6)) == 0) {
            // label LABEL_27:
            return;
        }
        v16[0] = /*value unresolved*/ null;
        v20 = Long.valueOf(self.v(BH.a ^ 0x37501793E3C6));
        // [invalid target] self.v(BH.a ^ 0x37501793E3C6)[0] = /*value unresolved*/ null;
        self.A(self.v(BH.a ^ 0x37501793E3C6));
        return;
        // goto LABEL_27;
    }

    // native EA: 0x46ef36287c30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void C(Object[] arg0) {
            byte v8;
            long v19;
            long v22;
            long v26;
            long v31;
            long v32;
            long v36;
            long v51;
            long v62;
            long v77;
            long v78;
            long v83;
            long v87;
            long v95;
            long v102;
            long v116;
            long v120;
            long v126;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            int v136;
            int v138;
            long v140;
            long v141;

        v135 = 0;
        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 0) {
            // goto LABEL_40;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_40:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_42;
        }
        v134 = arg0[0].longValue();
        v135 = 1;
        if (arg0 == 0) {
            // goto LABEL_42;
        }
        if ((((int)v135) >= arg0.length) || (((int)v135) < 0)) {
            // goto LABEL_43;
        }
        v134 = arg0[v135];
        if ((v134 instanceof String) == 0) {
            // label LABEL_43:
            return;
        }
        v19 = BH.a ^ v134;
        v135 = (((int)v19) ^ 0x4FB9ECC2) & 0xFFFFFF;
        if (self == 0) {
            // label LABEL_42:
            // goto LABEL_43;
        }
        v133 = self.K(v134);
        v135 = v19 >> 56;
        v136 = (v19 ^ 0x22F34FB9ECC2) >> 24;
        v138 = (v19 ^ 0x4FB9ECC2) & 0xFFFFFF;
        if (((int)(NativeSupport.raw(95829, v131))) == 0) {
            v132 = Object.lookup();
            v51 = new Class[2];
            v51[0] = Object.class;
            v51[1] = Object.class;
            v141 = MethodType.methodType();
            v62 = new Class[6];
            v62[0] = Byte.TYPE;
            v62[1] = Integer.TYPE;
            v62[2] = String.class;
            v62[3] = Integer.TYPE;
            v62[4] = Void.class;
            v62[5] = Throwable.class;
            v77 = MethodType.methodType();
            v78 = MethodHandleNatives.linkMethodHandleConstant();
            v83 = new Class[2];
            v83[0] = Void.class;
            v83[1] = Throwable.class;
            v140 = MethodType.methodType();
            return;
            v87 = new Class[6];
            v87[0] = MethodHandles.Lookup.class;
            v87[1] = String.class;
            v87[2] = MethodType.class;
            v87[3] = MethodType.class;
            v87[4] = MethodHandle.class;
            v87[5] = MethodType.class;
            v95 = MethodType.methodType();
            v132.findStatic();
            v102 = new Class[5];
            v102[0] = BH.class;
            v102[1] = Byte.TYPE;
            v102[2] = Integer.TYPE;
            v102[3] = String.class;
            v102[4] = Integer.TYPE;
            v116 = MethodType.methodType();
            v120 = new Object[6];
            v120[0] = v132;
            v120[1] = "accept";
            v120[2] = v116;
            v120[3] = v141;
            v120[4] = v78;
            v120[5] = v140;
            v131 = InternalUtil.invokeMethodHandle();
            v131 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 95829, v126);
        }
        v22 = new Object[5];
        v22[0] = self;
        v26 = Byte.valueOf();
        v22[1] = v26;
        v31 = Integer.valueOf();
        v22[2] = v31;
        v22[3] = v134;
        v32 = Integer.valueOf();
        v22[4] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v133 != 0) {
            v133 = v133.whenComplete(v36);
            return;
        }
        // goto LABEL_42;
    }

    // native EA: 0x46ef36289250  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void A(Object[] arg0) {
            byte v7;
            long v10;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v47;
            long v48;
            long v52;
            long v54;
            long v60;
            long v61;
            long v62;
            long v66;
            long v72;
            long v74;
            long v77;
            long v83;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v106;
            long v109;
            long v114;
            long v117;
            long v123;
            long v126;
            long v128;
            long v132;
            long v135;
            long v138;
            long v143;
            long v146;
            long v149;
            long v157;
            long v159;
            long v163;
            long v166;
            long v169;
            long v174;
            long v177;
            long v182;
            long v184;
            long v186;
            long v190;
            long v194;
            long v196;
            long v202;
            long v208;
            long v217;
            long v219;
            long v225;
            long v227;
            long v232;
            long v233;
            long v236;
            long v238;
            long v240;
            long v246;
            long v251;
            long v260;
            long v262;
            long v266;
            long v268;
            long v273;
            long v274;
            long v277;
            long v279;
            long v281;
            long v287;
            long v292;
            long v301;
            long v303;
            long v307;
            long v309;
            long v314;
            long v315;
            long v319;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v350;
            long v352;

        v352 = 0;
        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v7 = arg0[0] instanceof Long;
                if (v7 != 0) {
                    if (arg0[0] != 0) {
                        v10 = arg0[0].longValue();
                        v15 = v10 ^ BH.a;
                        if (((int)(NativeSupport.raw(95833, v343))) == 0) {
                            v72 = Object.lookup();
                            return;
                            v74 = new Class[3];
                            v77 = env;
                            NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
                            v74[1] = String.class;
                            v74[2] = MethodType.class;
                            v83 = MethodType.methodType();
                            v346 = v72.findStatic();
                            return;
                            v86 = new Class[2];
                            v92 = GetStaticObjectField(Long.class);
                            v86[0] = v92;
                            v86[1] = Long.TYPE;
                            v95 = MethodType.methodType();
                            v97 = new Object[3];
                            v97[0] = v72;
                            v97[1] = "G";
                            v97[2] = v95;
                            v343 = InternalUtil.invokeMethodHandle();
                            v343 = InternalUtil.spreadOf();
                            v103 = NewGlobalRef(v343);
                            v343 = sub_46EF4360ED20(a1, 95833, v103);
                        }
                        v17 = new Object[2];
                        v22 = Long.valueOf();
                        v17[0] = v22;
                        v23 = Long.valueOf();
                        v17[1] = v23;
                        v27 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(95834, v343))) == 0) {
                            v346 = Object.lookup();
                            return;
                            v106 = new Class[3];
                            v109 = env;
                            NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
                            v106[1] = String.class;
                            v106[2] = MethodType.class;
                            v114 = MethodType.methodType();
                            return;
                            v345 = v346.findStatic();
                            v117 = new Class[2];
                            v123 = GetStaticObjectField(Long.class);
                            v117[0] = v123;
                            v117[1] = Long.TYPE;
                            v126 = MethodType.methodType();
                            v128 = new Object[3];
                            v128[0] = v346;
                            v128[1] = "r";
                            v128[2] = v126;
                            v343 = InternalUtil.invokeMethodHandle();
                            v343 = InternalUtil.spreadOf();
                            v132 = NewGlobalRef(v343);
                            v343 = sub_46EF4360ED20(a1, 95834, v132);
                        }
                        v30 = new Object[2];
                        v35 = Long.valueOf();
                        v30[0] = v35;
                        v36 = Long.valueOf();
                        v30[1] = v36;
                        v40 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(95835, v343))) == 0) {
                            v346 = Object.lookup();
                            v135 = new Class[3];
                            v138 = env;
                            NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
                            v135[1] = String.class;
                            v135[2] = MethodType.class;
                            v143 = MethodType.methodType();
                            v345 = v346.findStatic();
                            v146 = new Class[3];
                            v149 = env;
                            NativeSupport.raw(a1, v146, 0, Object.class);
                            v146[1] = Long.TYPE;
                            v146[2] = Long.TYPE;
                            v157 = MethodType.methodType();
                            v159 = new Object[3];
                            v159[0] = v346;
                            v159[1] = "d";
                            v159[2] = v157;
                            v343 = InternalUtil.invokeMethodHandle();
                            v343 = InternalUtil.spreadOf();
                            v163 = NewGlobalRef(v343);
                            v343 = sub_46EF4360ED20(a1, 95835, v163);
                        }
                        v42 = new Object[3];
                        v42[0] = v40;
                        v47 = Long.valueOf();
                        v42[1] = v47;
                        v48 = Long.valueOf();
                        v42[2] = v48;
                        v52 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(95836, v343))) == 0) {
                            v346 = Object.lookup();
                            v166 = new Class[3];
                            v169 = env;
                            NativeSupport.raw(a1, v166, 0, MethodHandles.Lookup.class);
                            v166[1] = String.class;
                            v166[2] = MethodType.class;
                            v174 = MethodType.methodType();
                            v345 = v346.findStatic();
                            v177 = new Class[2];
                            v177[0] = Long.TYPE;
                            v182 = env;
                            NativeSupport.raw(a1, v177, 1, Long.TYPE);
                            v184 = MethodType.methodType();
                            v186 = new Object[3];
                            v186[0] = v346;
                            v186[1] = "G";
                            v186[2] = v184;
                            v343 = InternalUtil.invokeMethodHandle();
                            v343 = InternalUtil.spreadOf();
                            v190 = NewGlobalRef(v343);
                            v343 = sub_46EF4360ED20(a1, 95836, v190);
                        }
                        v54 = new Object[2];
                        v60 = Long.valueOf();
                        v61 = env;
                        NativeSupport.raw(a1, v54, 0, v60);
                        v62 = Long.valueOf();
                        v54[1] = v62;
                        v66 = InternalUtil.invokeSpread();
                        return;
                        if (v15 > 0) {
                            if ((v27 != 0) && (v66 == 0)) {
                                return;
                            }
                            if (arg0.length <= 1) {
                                return;
                            }
                        }
                        if ((arg0[1] instanceof String) == 0) {
                            // label LABEL_289:
                            return;
                        }
                        if (((int)(NativeSupport.raw(95840, v343))) == 0) {
                            v194 = Object.lookup();
                            return;
                            v196 = new Class[3];
                            v196[0] = MethodHandles.Lookup.class;
                            v196[1] = String.class;
                            v196[2] = MethodType.class;
                            v202 = MethodType.methodType();
                            return;
                            v344 = v194.findStatic();
                            return;
                            v208 = new Class[3];
                            v208[0] = Object.class;
                            v208[1] = Long.TYPE;
                            v208[2] = Long.TYPE;
                            v217 = MethodType.methodType();
                            v219 = new Object[3];
                            v219[0] = v194;
                            v219[1] = "d";
                            v219[2] = v217;
                            v343 = InternalUtil.invokeMethodHandle();
                            v343 = InternalUtil.spreadOf();
                            v225 = NewGlobalRef(v343);
                            v343 = sub_46EF4360ED20(a1, 95840, v225);
                        }
                        v227 = new Object[3];
                        v227[0] = v52;
                        v232 = Long.valueOf();
                        v227[1] = v232;
                        v233 = Long.valueOf();
                        v227[2] = v233;
                        v236 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(95841, v343))) == 0) {
                            v238 = Object.lookup();
                            return;
                            v240 = new Class[3];
                            v240[0] = MethodHandles.Lookup.class;
                            v240[1] = String.class;
                            v240[2] = MethodType.class;
                            v246 = MethodType.methodType();
                            return;
                            v345 = v238.findStatic();
                            return;
                            v251 = new Class[3];
                            v251[0] = Object.class;
                            v251[1] = Long.TYPE;
                            v251[2] = Long.TYPE;
                            v260 = MethodType.methodType();
                            v262 = new Object[3];
                            v262[0] = v238;
                            v262[1] = "d";
                            v262[2] = v260;
                            v343 = InternalUtil.invokeMethodHandle();
                            v343 = InternalUtil.spreadOf();
                            v266 = NewGlobalRef(v343);
                            v343 = sub_46EF4360ED20(a1, 95841, v266);
                        }
                        v268 = new Object[3];
                        v268[0] = v52;
                        v273 = Long.valueOf();
                        v268[1] = v273;
                        v274 = Long.valueOf();
                        v268[2] = v274;
                        v277 = InternalUtil.invokeSpread();
                        if (((int)(NativeSupport.raw(95843, v343))) == 0) {
                            v279 = Object.lookup();
                            return;
                            v281 = new Class[3];
                            v281[0] = MethodHandles.Lookup.class;
                            v281[1] = String.class;
                            v281[2] = MethodType.class;
                            v287 = MethodType.methodType();
                            return;
                            v347 = v279.findStatic();
                            return;
                            v292 = new Class[3];
                            v292[0] = Object.class;
                            v292[1] = Long.TYPE;
                            v292[2] = Long.TYPE;
                            v301 = MethodType.methodType();
                            v303 = new Object[3];
                            v303[0] = v279;
                            v303[1] = "d";
                            v303[2] = v301;
                            v343 = InternalUtil.invokeMethodHandle();
                            v343 = InternalUtil.spreadOf();
                            v307 = NewGlobalRef(v343);
                            v343 = sub_46EF4360ED20(a1, 95843, v307);
                        }
                        v309 = new Object[3];
                        v309[0] = v277;
                        v314 = Long.valueOf();
                        v309[1] = v314;
                        v315 = Long.valueOf();
                        v309[2] = v315;
                        v319 = InternalUtil.invokeSpread();
                        if (v66 != 0) {
                            v350 = v66.n(arg0[1]);
                            return;
                        }
                    }
                    // goto LABEL_289;
                }
            }
        }
    }

    // native EA: 0x46ef3628d090  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void y(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v43;
            long v45;
            long v52;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v85;
            long v91;
            long v97;
            long v100;
            long v102;
            long v106;
            long v111;
            long v112;

        if (arg0 == 0) {
            // goto LABEL_41;
        }
        if (arg0.length <= 0) {
            // goto LABEL_41;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_41:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_43:
            return;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(95830, v111))) == 0) {
            v43 = Object.lookup();
            return;
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v52 = MethodType.methodType();
            v112 = v43.findStatic();
            return;
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v43;
            v68[1] = "G";
            v68[2] = v66;
            v111 = InternalUtil.invokeMethodHandle();
            v111 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 95830, v74);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95831, v111))) == 0) {
            v76 = Object.lookup();
            return;
            v78 = new Class[3];
            v78[0] = MethodHandles.Lookup.class;
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v85 = MethodType.methodType();
            v112 = v76.findStatic();
            return;
            v91 = new Class[2];
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v76;
            v102[1] = "G";
            v102[2] = v100;
            v111 = InternalUtil.invokeMethodHandle();
            v111 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(env, 95831, v106);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v36 != 0) {
            v36.o();
            return;
        }
        // goto LABEL_43;
    }

    // native EA: 0x46ef3628e370  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String v(Object[] arg0) {
            byte v7;
            long v10;
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            long v31;
            byte v33;
            long v34;
            long v36;
            long v42;
            long v44;
            long v51;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v76;
            long v78;
            long v81;
            long v82;
            long v88;
            long v89;
            long v93;
            long v95;
            long v96;
            long v98;
            byte v99;
            long v101;
            long v102;
            long v104;
            long v107;
            long v108;
            long v112;
            long v114;
            long v115;
            long v117;
            long v119;
            long v121;
            long v128;
            long v130;
            long v134;
            long v139;
            long v140;
            long v144;
            long v146;
            long v152;
            long v154;
            long v156;
            long v162;
            long v163;
            long v167;
            long v168;
            long v173;
            long v175;
            long v182;
            long v187;
            long v190;
            long v198;
            long v200;
            long v206;
            long v207;
            long v210;
            long v211;
            long v217;
            long v218;
            long v222;
            long v224;
            long v225;
            long v227;
            long v229;
            long v230;
            long v237;
            long v239;
            long v243;
            long v247;
            long v249;
            long v252;
            long v254;
            long v260;
            long v262;
            long v269;
            long v271;
            long v275;
            long v280;
            long v281;
            long v285;
            long v287;
            long v293;
            long v343;
            long v344;
            long v350;
            long v351;
            long v355;
            long v357;
            long v358;
            long v360;
            long v362;
            long v363;
            long v369;
            long v370;
            long v374;
            long v375;
            long v377;
            long v379;
            long v380;
            long v384;
            long v390;
            long v392;
            long v396;
            long v401;
            long v403;
            long v407;
            long v409;
            long v415;
            byte v418;
            long v420;
            long v421;
            long v428;
            long v430;
            long v436;
            long v438;
            long v444;
            long v447;
            long v449;
            long v455;
            long v457;
            long v459;
            long v465;
            long v470;
            long v478;
            long v480;
            long v486;
            long v488;
            long v493;
            long v494;
            int v499;
            long v501;
            long v503;
            long v510;
            long v512;
            long v516;
            long v520;
            long v521;
            long v525;
            long v527;
            long v529;
            long v535;
            long v537;
            long v541;
            long v545;
            long v550;
            long v598;
            long v600;
            long v601;
            long v608;
            long v610;
            long v614;
            long v618;
            long v619;
            long v623;
            long v625;
            long v627;
            long v633;
            long v635;
            long v639;
            long v643;
            long v648;
            long v649;
            long v652;
            long v654;
            long v661;
            long v665;
            long v675;
            long v677;
            long v683;
            long v685;
            long v689;
            long v693;
            long v700;
            long v704;
            long v705;
            long v710;
            long v713;
            long v715;
            long v719;
            long v720;
            long v721;

        if (arg0 == 0) {
            // goto LABEL_148;
        }
        if (arg0.length <= 0) {
            // goto LABEL_149;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_149;
        }
        if (arg0[0] == 0) {
            // label LABEL_148:
            // label LABEL_149:
            return null;
        }
        v10 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(95838, v719))) == 0) {
            v42 = Object.lookup();
            return null;
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v51 = MethodType.methodType();
            v720 = v42.findStatic();
            return null;
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v42;
            v67[1] = "G";
            v67[2] = v65;
            v719 = InternalUtil.invokeMethodHandle();
            v719 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v719);
            v719 = sub_46EF4360ED20(a1, 95838, v73);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = v10 ^ BH.a;
        v23 = Long.valueOf();
        v16[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v31 = Qo.h();
        return null;
        if (String.class == 0) {
            // goto LABEL_65;
        }
        if (self.isBlank == 0) {
            // goto LABEL_65;
        }
        if (v31 == 0) {
            v75 = env;
            if (NullPointerException.class == 0) {
                v76 = NativeSupport.raw(a1);
                // label LABEL_66:
                v78 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_510;
                }
                if ((NativeSupport.raw(a1, v76, Pl.class)) == 0) {
                    v99 = v76 instanceof Pl;
                    // goto LABEL_135;
                }
                // label LABEL_68:
                if (((int)(NativeSupport.raw(95842, v719))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_84;
                    }
                    if (lookup == 0) {
                        // goto LABEL_84;
                    }
                    v98 = Object.lookup();
                    // goto LABEL_84;
                    v81 = env;
                    if (Class.class == 0) {
                        // goto LABEL_132;
                    }
                    v121 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v81 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_132;
                    }
                    NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
                    v81 = env;
                    if (String.class == 0) {
                        // goto LABEL_132;
                    }
                    NativeSupport.raw(a1, v121, 1, String.class);
                    v81 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_132;
                    }
                    NativeSupport.raw(a1, v121, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_84;
                    }
                    v128 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_84;
                    }
                    // goto LABEL_84;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_84;
                    }
                    v130 = env;
                    if (self.findStatic == 0) {
                        v96 = NativeSupport.raw(a1);
                        // goto LABEL_133;
                    }
                    v700 = NativeSupport.raw(a1, aBxes);
                    v98.findStatic();
                    // goto LABEL_84;
                    v81 = env;
                    if (Class.class == 0) {
                        // goto LABEL_132;
                    }
                    v134 = NativeSupport.raw(a1, 3, Class.class, 0, v700, v128, MethodHandles.Lookup.class, v719);
                    v81 = env;
                    if (Object.class == 0) {
                        // goto LABEL_132;
                    }
                    NativeSupport.raw(a1, v134, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_84:
                        v96 = NativeSupport.exceptionOccurred();
                        // goto LABEL_133;
                    }
                    v139 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_315;
                    }
                    v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v134[1] = v140;
                    v134[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_84;
                    }
                    v144 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_84;
                    }
                    v81 = env;
                    if (Object.class == 0) {
                        // label LABEL_132:
                        v96 = NativeSupport.raw(a1);
                        // goto LABEL_133;
                    }
                    v146 = NativeSupport.raw(a1, 3, Object.class, 0, v134);
                    v146[0] = v98;
                    v146[1] = "G";
                    v146[2] = v144;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_84;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_84;
                    }
                    v719 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_84;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_84;
                    }
                    v719 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_84;
                    }
                    v152 = NewGlobalRef(v719);
                    v719 = sub_46EF4360ED20(a1, 95842, v152);
                }
                v81 = env;
                v82 = NativeSupport.raw(a1, 3, Object.class, 0);
                v82[0] = v76;
                if (Long.class == 0) {
                    // goto LABEL_84;
                }
                if (Long.class == 0) {
                    // goto LABEL_84;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_84;
                }
                v88 = Long.valueOf();
                v82[1] = v88;
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                v89 = Long.valueOf();
                v82[2] = v89;
                if (NativeSupport.hasException()) {
                    // goto LABEL_84;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_84;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_84;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_84;
                }
                v93 = InternalUtil.invokeSpread();
                v95 = env;
                if (NativeSupport.hasException()) {
                    v96 = NativeSupport.raw(a1);
                    // goto LABEL_133;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_84;
                }
                if (v93 != 0) {
                    Throw(v93);
                    // goto LABEL_84;
                }
                v139 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_84;
                // label LABEL_315:
                v96 = NativeSupport.raw(a1);
                // label LABEL_133:
                v154 = env;
                v99 = NativeSupport.raw(a1, v96, Pl.class);
                // label LABEL_135:
                if (v99 != 0) {
                    // label LABEL_136:
                    if (((int)(NativeSupport.raw(95845, v719))) == 0) {
                        v173 = Object.lookup();
                        return null;
                        v175 = new Class[3];
                        v175[0] = MethodHandles.Lookup.class;
                        v175[1] = String.class;
                        v175[2] = MethodType.class;
                        v182 = MethodType.methodType();
                        return null;
                        v173.findStatic();
                        return null;
                        v187 = new Class[3];
                        v190 = env;
                        NativeSupport.raw(a1, v187, 0, Object.class);
                        v187[1] = Long.TYPE;
                        v187[2] = Long.TYPE;
                        v198 = MethodType.methodType();
                        v200 = new Object[3];
                        v200[0] = v173;
                        v200[1] = "G";
                        v200[2] = v198;
                        v719 = InternalUtil.invokeMethodHandle();
                        v719 = InternalUtil.spreadOf();
                        v206 = NewGlobalRef(v719);
                        v719 = sub_46EF4360ED20(a1, 95845, v206);
                    }
                    v156 = new Object[3];
                    v156[0] = v96;
                    v162 = Long.valueOf();
                    v156[1] = v162;
                    v163 = Long.valueOf();
                    v156[2] = v163;
                    v167 = InternalUtil.invokeSpread();
                    // goto LABEL_146;
                    return null;
                }
                // label LABEL_510:
                v168 = env;
                // goto LABEL_511;
                // label LABEL_509:
                NativeSupport.raw(a1);
                // goto LABEL_510;
                // goto LABEL_132;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_65:
            v76 = NativeSupport.exceptionOccurred();
            // goto LABEL_66;
        }
        v33 = v31.isBlank();
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                if ((v34 instanceof Pl) == 0) {
                    // goto LABEL_377;
                }
                // goto LABEL_136;
            }
            // goto LABEL_68;
            // goto LABEL_376;
        }
        if (v33 == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(95847, v719))) != 0) {
            // goto LABEL_88;
        }
        if (Object.class == 0) {
            // goto LABEL_103;
        }
        if (lookup == 0) {
            // goto LABEL_103;
        }
        v117 = Object.lookup();
        // goto LABEL_103;
        v229 = env;
        if (Class.class == 0) {
            // goto LABEL_224;
        }
        v230 = NativeSupport.raw(a1, 3, Class.class, 0);
        v229 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v230, 0, MethodHandles.Lookup.class);
        v229 = env;
        if (String.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v230, 1, String.class);
        v229 = env;
        if (MethodType.class == 0) {
            // goto LABEL_224;
        }
        NativeSupport.raw(a1, v230, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_103;
        }
        v237 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        // goto LABEL_103;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_103;
        }
        v239 = env;
        if (self.findStatic == 0) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_104;
        }
        v704 = NativeSupport.raw(a1, aBxes);
        v720 = v117.findStatic();
        // goto LABEL_103;
        v229 = env;
        if (Class.class == 0) {
            // label LABEL_224:
            v115 = NativeSupport.raw(a1);
            // goto LABEL_104;
        }
        v243 = NativeSupport.raw(a1, 2, Class.class, 0, v704, v237, MethodHandles.Lookup.class, v719);
        if (Long.class == 0) {
            // goto LABEL_103;
        }
        v247 = env;
        if (Long.TYPE == 0) {
            v115 = NativeSupport.raw(a1);
            // label LABEL_104:
            v119 = env;
            if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
                // goto LABEL_377;
            }
            // goto LABEL_184;
            // label LABEL_642:
            NativeSupport.raw(a1);
            // goto LABEL_377;
        }
        v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v243[0] = v249;
        v243[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_103;
        }
        v252 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v229 = env;
        if (Object.class == 0) {
            // goto LABEL_224;
        }
        v254 = NativeSupport.raw(a1, 3, Object.class, 0, v243);
        v254[0] = v117;
        v254[1] = "r";
        v254[2] = v252;
        if (InternalUtil.class == 0) {
            // goto LABEL_103;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_103;
        }
        v719 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_103;
        }
        v719 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v260 = NewGlobalRef(v719);
        v719 = sub_46EF4360ED20(a1, 95847, v260);
        // label LABEL_88:
        v101 = env;
        if (Object.class == 0) {
            v207 = NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        v102 = NativeSupport.raw(a1, 2, Object.class, 0);
        // label LABEL_180:
        v207 = NativeSupport.exceptionOccurred();
        // label LABEL_182:
        v154 = env;
        if (Pl.class == 0) {
            // goto LABEL_509;
        }
        if ((NativeSupport.raw(a1, v207, Pl.class)) == 0) {
            // goto LABEL_510;
        }
        // goto LABEL_184;
        v107 = v104.method();
        v102[0] = v107;
        if ((NativeSupport.hasException()) || (v108 = InternalUtil.class.method(), v102[1] = v108, NativeSupport.hasException())) {
            // label LABEL_103:
            v115 = NativeSupport.exceptionOccurred();
            // goto LABEL_104;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_180;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_180;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_180;
        }
        v112 = InternalUtil.invokeSpread();
        v114 = env;
        if (NativeSupport.hasException()) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_104;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_103;
        }
        if (v22 > 0) {
            if (((int)(NativeSupport.raw(95849, v719))) != 0) {
                // goto LABEL_299;
            }
            // label LABEL_333:
            v358 = NativeSupport.exceptionOccurred();
            // goto LABEL_371;
            v343 = env;
            v384 = NativeSupport.raw(a1, 3, Class.class, 0);
            v343 = env;
            NativeSupport.raw(a1, v384, 0, MethodHandles.Lookup.class);
            v343 = env;
            NativeSupport.raw(a1, v384, 1, String.class);
            v343 = env;
            NativeSupport.raw(a1, v384, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_333;
            }
            v390 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_333;
            }
            // goto LABEL_333;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_333;
            }
            v392 = env;
            if (self.findStatic != 0) {
                v710 = NativeSupport.raw(a1, aBxes);
                v721 = v377.findStatic();
                // goto LABEL_333;
                v343 = env;
                if (Class.class == 0) {
                    // goto LABEL_370;
                }
                v396 = NativeSupport.raw(a1, 3, Class.class, 0, v710, v390, MethodHandles.Lookup.class);
                v343 = env;
                if (Object.class == 0) {
                    // goto LABEL_370;
                }
                NativeSupport.raw(a1, v396, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_333;
                }
                v401 = env;
                v403 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v396[1] = v403;
                v396[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_333;
                }
                v407 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_333;
                }
                v343 = env;
                v409 = NativeSupport.raw(a1, 3, Object.class, 0, v396);
                v409[0] = v377;
                v409[1] = "d";
                v409[2] = v407;
                v719 = InternalUtil.invokeMethodHandle();
                v719 = InternalUtil.spreadOf();
                v415 = NewGlobalRef(v719);
                v719 = sub_46EF4360ED20(a1, 95849, v415);
                // label LABEL_299:
                v343 = env;
                v344 = NativeSupport.raw(a1, 3, Object.class, 0, v102);
                v344[0] = v112;
                v350 = Long.valueOf();
                v344[1] = v350;
                v351 = Long.valueOf();
                v344[2] = v351;
                v355 = InternalUtil.invokeSpread();
                v357 = env;
                if (NativeSupport.hasException()) {
                    v358 = NativeSupport.raw(a1);
                    // goto LABEL_371;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v355 != 0) {
                        if (((int)(NativeSupport.raw(95859, v719))) == 0) {
                            v457 = Object.lookup();
                            return null;
                            v459 = new Class[3];
                            v459[0] = MethodHandles.Lookup.class;
                            v459[1] = String.class;
                            v459[2] = MethodType.class;
                            v465 = MethodType.methodType();
                            return null;
                            v720 = v457.findStatic();
                            return null;
                            v470 = new Class[2];
                            v470[0] = Long.TYPE;
                            v470[1] = Long.TYPE;
                            v478 = MethodType.methodType();
                            v480 = new Object[3];
                            v480[0] = v457;
                            v480[1] = "r";
                            v480[2] = v478;
                            v719 = InternalUtil.invokeMethodHandle();
                            v719 = InternalUtil.spreadOf();
                            v486 = NewGlobalRef(v719);
                            v719 = sub_46EF4360ED20(a1, 95859, v486);
                        }
                        v488 = new Object[2];
                        v493 = Long.valueOf();
                        v488[0] = v493;
                        v494 = Long.valueOf();
                        v488[1] = v494;
                        v360 = InternalUtil.invokeSpread();
                        // goto LABEL_318;
                    }
                    if (((int)(NativeSupport.raw(95854, v719))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_639;
                        }
                        if (lookup == 0) {
                            // goto LABEL_639;
                        }
                        v598 = Object.lookup();
                        // goto LABEL_639;
                        v600 = env;
                        if (Class.class == 0) {
                            // goto LABEL_586;
                        }
                        v601 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v600 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_586;
                        }
                        NativeSupport.raw(a1, v601, 0, MethodHandles.Lookup.class);
                        v600 = env;
                        if (String.class == 0) {
                            // goto LABEL_586;
                        }
                        NativeSupport.raw(a1, v601, 1, String.class);
                        v600 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_586;
                        }
                        NativeSupport.raw(a1, v601, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_639;
                        }
                        v608 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_639;
                        }
                        // goto LABEL_639;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_639;
                        }
                        v610 = env;
                        if (self.findStatic == 0) {
                            v649 = NativeSupport.raw(a1);
                            // goto LABEL_640;
                        }
                        v715 = NativeSupport.raw(a1, "a");
                        v598.findStatic();
                        // goto LABEL_639;
                        v600 = env;
                        if (Class.class == 0) {
                            // goto LABEL_586;
                        }
                        v614 = NativeSupport.raw(a1, 2, Class.class, 0, v715, v608, MethodHandles.Lookup.class);
                        if (Integer.class == 0) {
                            // goto LABEL_639;
                        }
                        v618 = env;
                        if (Integer.TYPE == 0) {
                            // goto LABEL_637;
                        }
                        v619 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v614[0] = v619;
                        if (Long.class == 0) {
                            // goto LABEL_639;
                        }
                        v618 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_637:
                            v649 = NativeSupport.raw(a1);
                            // goto LABEL_640;
                        }
                        v623 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v614[1] = v623;
                        if (MethodType.class == 0) {
                            // goto LABEL_639;
                        }
                        v625 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_639;
                        }
                        v600 = env;
                        if (Object.class == 0) {
                            // label LABEL_586:
                            v649 = NativeSupport.raw(a1);
                            // goto LABEL_640;
                        }
                        v627 = NativeSupport.raw(a1, 3, Object.class, 0, v614);
                        v627[0] = v598;
                        v627[1] = "u";
                        v627[2] = v625;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_639;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_639;
                        }
                        v719 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_639;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_639;
                        }
                        v719 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_639;
                        }
                        v633 = NewGlobalRef(v719);
                        v719 = sub_46EF4360ED20(a1, 95854, v633);
                    }
                    v600 = env;
                    v635 = NativeSupport.raw(a1, 2, Object.class, 0, v344);
                    v639 = Integer.valueOf();
                    v635[0] = v639;
                    v643 = Long.valueOf();
                    v635[1] = v643;
                    InternalUtil.invokeSpread();
                    v648 = env;
                    if ((NativeSupport.raw(a1)) == 0) {
                        return null;
                    }
                    // label LABEL_639:
                    v649 = NativeSupport.exceptionOccurred();
                    // goto LABEL_640;
                    // goto LABEL_586;
                }
                // goto LABEL_333;
                // goto LABEL_370;
                // goto LABEL_333;
                // goto LABEL_370;
                v358 = NativeSupport.raw(a1);
            } else {
                v358 = NativeSupport.raw(a1);
            }
            // label LABEL_371:
            v36 = env;
            if ((NativeSupport.raw(a1, v358, Pl.class)) == 0) {
                v418 = v358 instanceof Pl;
                // goto LABEL_374;
            }
            // label LABEL_184:
            if (((int)(NativeSupport.raw(95852, v719))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_199;
                }
                if (lookup == 0) {
                    // goto LABEL_199;
                }
                v227 = Object.lookup();
                // goto LABEL_199;
                v210 = env;
                if (Class.class == 0) {
                    // goto LABEL_250;
                }
                v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                v210 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
                v210 = env;
                if (String.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v262, 1, String.class);
                v210 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v262, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_199;
                }
                v269 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                // goto LABEL_199;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_199;
                }
                v271 = env;
                if (self.findStatic == 0) {
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_251;
                }
                v705 = NativeSupport.raw(a1, aBxes);
                v227.findStatic();
                // goto LABEL_199;
                v210 = env;
                if (Class.class == 0) {
                    // goto LABEL_250;
                }
                v275 = NativeSupport.raw(a1, 3, Class.class, 0, v705, v269, MethodHandles.Lookup.class);
                v210 = env;
                if (Object.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v275, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_199;
                }
                v280 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_344;
                }
                v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v275[1] = v281;
                v275[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_199;
                }
                v285 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v210 = env;
                if (Object.class == 0) {
                    // label LABEL_250:
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_251;
                }
                v287 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
                v287[0] = v227;
                v287[1] = "G";
                v287[2] = v285;
                if (InternalUtil.class == 0) {
                    // goto LABEL_199;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_199;
                }
                v719 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_199;
                }
                v719 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v293 = NewGlobalRef(v719);
                v719 = sub_46EF4360ED20(a1, 95852, v293);
            }
            v210 = env;
            v211 = NativeSupport.raw(a1, 3, Object.class, 0);
            v211[0] = v358;
            v217 = Long.valueOf();
            v211[1] = v217;
            v218 = Long.valueOf();
            v211[2] = v218;
            v222 = InternalUtil.invokeSpread();
            v224 = env;
            if (NativeSupport.hasException()) {
                v225 = NativeSupport.raw(a1);
                // label LABEL_251:
                v154 = env;
                if (Pl.class == 0) {
                    // goto LABEL_509;
                }
                if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
                    // goto LABEL_510;
                }
                // goto LABEL_253;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v222 != 0) {
                    Throw(v222);
                    // goto LABEL_199;
                }
                v280 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_199;
                // label LABEL_344:
                v225 = NativeSupport.raw(a1);
                // goto LABEL_251;
            }
            // label LABEL_199:
            v225 = NativeSupport.exceptionOccurred();
            // goto LABEL_251;
            // goto LABEL_250;
            // label LABEL_370:
            v358 = NativeSupport.raw(a1);
            // goto LABEL_371;
        }
        // label LABEL_318:
        if (((int)(NativeSupport.raw(95860, v719))) != 0) {
            // goto LABEL_319;
        }
        if (Object.class == 0) {
            // goto LABEL_338;
        }
        if (lookup == 0) {
            // goto LABEL_338;
        }
        v379 = Object.lookup();
        // goto LABEL_338;
        v420 = env;
        if (Class.class == 0) {
            // goto LABEL_405;
        }
        v421 = NativeSupport.raw(a1, 3, Class.class, 0);
        v420 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v421, 0, MethodHandles.Lookup.class);
        v420 = env;
        if (String.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v421, 1, String.class);
        v420 = env;
        if (MethodType.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v421, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_338;
        }
        v428 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        // goto LABEL_338;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_338;
        }
        v430 = env;
        if (self.findStatic == 0) {
            v380 = NativeSupport.raw(a1);
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, aBxes);
        v720 = v379.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        if (Boolean.class == 0) {
            // goto LABEL_338;
        }
        v436 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_588:
            v380 = NativeSupport.raw(a1);
            // goto LABEL_339;
        }
        v721 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v420 = env;
        if (Class.class == 0) {
            // goto LABEL_405;
        }
        v438 = NativeSupport.raw(a1, 3, Class.class, 0);
        v420 = env;
        if (Object.class == 0) {
            // goto LABEL_405;
        }
        NativeSupport.raw(a1, v438, 0, Object.class);
        v436 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_588;
        }
        v444 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v438[1] = v444;
        v438[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_338;
        }
        v447 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        v420 = env;
        if (Object.class == 0) {
            // label LABEL_405:
            v380 = NativeSupport.raw(a1);
            // goto LABEL_339;
        }
        v449 = NativeSupport.raw(a1, 3, Object.class, 0, v438, v428);
        v449[0] = v379;
        v449[1] = "d";
        v449[2] = v447;
        if (InternalUtil.class == 0) {
            // goto LABEL_338;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_338;
        }
        v719 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_338;
        }
        v719 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        v455 = NewGlobalRef(v719);
        v719 = sub_46EF4360ED20(a1, 95860, v455);
        // label LABEL_319:
        v362 = env;
        if (Object.class == 0) {
            // goto LABEL_495;
        }
        v363 = NativeSupport.raw(a1, 3, Object.class, 0);
        v363[0] = v112;
        if (Long.class == 0) {
            // goto LABEL_329;
        }
        if (Long.class == 0) {
            // goto LABEL_329;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_329;
        }
        v369 = Long.valueOf();
        v363[1] = v369;
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        v370 = Long.valueOf();
        v363[2] = v370;
        if (NativeSupport.hasException()) {
            // goto LABEL_338;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_329;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_329;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_329;
        }
        v374 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (Boolean.class == 0) {
            // goto LABEL_329;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_329;
        }
        v499 = v374.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_329;
        }
        if (v22 < 0) {
        } else {
            if (v499 != 0) {
                if (((int)(NativeSupport.raw(95862, v719))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_329;
                    }
                    if (lookup == 0) {
                        // goto LABEL_329;
                    }
                    v501 = Object.lookup();
                    // goto LABEL_329;
                    v362 = env;
                    if (Class.class == 0) {
                        // goto LABEL_495;
                    }
                    v503 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v362 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_495;
                    }
                    NativeSupport.raw(a1, v503, 0, MethodHandles.Lookup.class);
                    v362 = env;
                    if (String.class == 0) {
                        // goto LABEL_495;
                    }
                    NativeSupport.raw(a1, v503, 1, String.class);
                    v362 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_495;
                    }
                    NativeSupport.raw(a1, v503, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_329;
                    }
                    v510 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_329;
                    }
                    // goto LABEL_329;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_329;
                    }
                    v512 = env;
                    if (self.findStatic == 0) {
                        v375 = NativeSupport.raw(a1);
                        // goto LABEL_496;
                    }
                    v713 = NativeSupport.raw(a1, "a");
                    v501.findStatic();
                    // goto LABEL_329;
                    v362 = env;
                    if (Class.class == 0) {
                        // goto LABEL_495;
                    }
                    v516 = NativeSupport.raw(a1, 2, Class.class, 0, v713, v510, MethodHandles.Lookup.class);
                    if (Integer.class == 0) {
                        // goto LABEL_329;
                    }
                    v520 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_633;
                    }
                    v521 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v516[0] = v521;
                    if (Long.class == 0) {
                        // goto LABEL_329;
                    }
                    v520 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_633:
                        v375 = NativeSupport.raw(a1);
                        // goto LABEL_496;
                    }
                    v525 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v516[1] = v525;
                    if (MethodType.class == 0) {
                        // goto LABEL_329;
                    }
                    v527 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_329;
                    }
                    v362 = env;
                    if (Object.class == 0) {
                        // label LABEL_495:
                        v375 = NativeSupport.raw(a1);
                        // goto LABEL_496;
                    }
                    v529 = NativeSupport.raw(a1, 3, Object.class, 0, v516);
                    v529[0] = v501;
                    v529[1] = "u";
                    v529[2] = v527;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_329;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_329;
                    }
                    v719 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_329;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_329;
                    }
                    v719 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_329;
                    }
                    v535 = NewGlobalRef(v719);
                    v719 = sub_46EF4360ED20(a1, 95862, v535);
                }
                v362 = env;
                v537 = NativeSupport.raw(a1, 2, Object.class, 0);
                v541 = Integer.valueOf();
                v537[0] = v541;
                v545 = Long.valueOf();
                v537[1] = v545;
                InternalUtil.invokeSpread();
                v550 = env;
                if (NativeSupport.hasException()) {
                    v375 = NativeSupport.raw(a1);
                    // goto LABEL_496;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return null;
                }
                // label LABEL_329:
                v375 = NativeSupport.exceptionOccurred();
                // label LABEL_496:
                v154 = env;
                if (Pl.class == 0) {
                    // goto LABEL_509;
                }
                if ((NativeSupport.raw(a1, v375, Pl.class)) == 0) {
                    // goto LABEL_510;
                }
                // goto LABEL_498;
                // goto LABEL_495;
            }
        }
        v720 = 11869;
        if (((int)(NativeSupport.raw(95866, v719))) == 0) {
            v652 = Object.lookup();
            return null;
            v654 = new Class[3];
            v654[0] = MethodHandles.Lookup.class;
            v654[1] = String.class;
            v654[2] = MethodType.class;
            v661 = MethodType.methodType();
            return null;
            v652.findStatic();
            return null;
            v665 = new Class[2];
            v665[0] = Integer.TYPE;
            v665[1] = Long.TYPE;
            v675 = MethodType.methodType();
            v677 = new Object[3];
            v677[0] = v652;
            v677[1] = "u";
            v677[2] = v675;
            v719 = InternalUtil.invokeMethodHandle();
            v719 = InternalUtil.spreadOf();
            v683 = NewGlobalRef(v719);
            v719 = sub_46EF4360ED20(a1, 95866, v683);
        }
        v685 = new Object[2];
        v689 = Integer.valueOf();
        v685[0] = v689;
        v693 = Long.valueOf();
        v685[1] = v693;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef36295e10  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private static String q(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v27;
            long v33;
            long v34;
            long v38;
            long v40;
            long v42;
            long v48;
            long v50;
            long v57;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v90;
            long v92;
            long v96;
            long v100;
            long v103;
            long v106;
            long v108;
            long v114;
            long v117;
            long v123;
            long v124;
            long v128;
            long v131;
            long v133;
            long v136;
            long v139;
            long v144;
            long v149;
            long v153;
            long v155;
            long v161;
            long v164;
            long v165;
            long v167;
            long v170;
            long v175;
            long v176;
            long v179;
            long v180;
            long v181;
            long v182;

        if (arg0 == 0) {
            // label LABEL_34:
            // goto LABEL_37;
        }
        if (arg0.length <= 0) {
            // goto LABEL_37;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_37:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_34;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(95844, v179))) == 0) {
            v48 = Object.lookup();
            return null;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v180 = v48.findStatic();
            return null;
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v48;
            v73[1] = "G";
            v73[2] = v71;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 95844, v79);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95846, v179))) != 0) {
            // goto LABEL_23;
        }
        if (Object.class == 0) {
            // goto LABEL_69;
        }
        if (lookup == 0) {
            // goto LABEL_69;
        }
        v81 = Object.lookup();
        // goto LABEL_69;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_139;
        }
        v83 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_139;
        }
        NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
        v26 = env;
        if (String.class == 0) {
            // goto LABEL_139;
        }
        NativeSupport.raw(a1, v83, 1, String.class);
        v26 = env;
        if (MethodType.class == 0) {
            // goto LABEL_139;
        }
        NativeSupport.raw(a1, v83, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_69;
        }
        v90 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        // goto LABEL_69;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_69;
        }
        v92 = env;
        if (self.findStatic == 0) {
            // goto LABEL_151;
        }
        v175 = NativeSupport.raw(a1, aBxes);
        v180 = v81.findStatic();
        // goto LABEL_69;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_139;
        }
        v96 = NativeSupport.raw(a1, 2, Class.class, 0, v175, v90);
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        v100 = env;
        v103 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v96[0] = v103;
        v96[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_69;
        }
        v106 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        v108 = NativeSupport.raw(a1, 3, Object.class, 0, v96);
        v108[0] = v81;
        v108[1] = "r";
        v108[2] = v106;
        if (InternalUtil.class == 0) {
            // goto LABEL_69;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_69;
        }
        v179 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_69;
        }
        v179 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v114 = NewGlobalRef(v179);
        v179 = sub_46EF4360ED20(a1, 95846, v114);
        // label LABEL_23:
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        v27 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_69;
        }
        v33 = Long.valueOf();
        v27[0] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v34 = Long.valueOf();
        v27[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_69;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_69;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_69;
        }
        v38 = InternalUtil.invokeSpread();
        v40 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_33:
            v42 = NativeSupport.raw(a1);
            // goto LABEL_140;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_69;
        }
        if (((int)(NativeSupport.raw(95848, v179))) != 0) {
            // label LABEL_96:
            v26 = env;
            v117 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
            v117[0] = v38;
            v123 = Long.valueOf();
            v117[1] = v123;
            v124 = Long.valueOf();
            v117[2] = v124;
            v128 = InternalUtil.invokeSpread();
            v40 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_33;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (((v24 == 0) || (v128 != 0)) || (((int)(NativeSupport.raw(95851, v182))) != 0)) {
                    return null;
                }
                v170 = NativeSupport.newString(0);
                v182 = v170.intern();
                v167 = NewGlobalRef(v182);
                // goto LABEL_150;
            }
            // goto LABEL_69;
            // goto LABEL_139;
        }
        // label LABEL_69:
        v42 = NativeSupport.exceptionOccurred();
        // goto LABEL_140;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_139;
        }
        v133 = NativeSupport.raw(a1, 3, Class.class, 0);
        v26 = env;
        // label LABEL_139:
        v42 = NativeSupport.raw(a1);
        // goto LABEL_140;
        NativeSupport.raw(a1, v133, 2, v136);
        if (methodType == 0) {
            // goto LABEL_69;
        }
        v139 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        // goto LABEL_69;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_69;
        }
        v92 = env;
        v176 = NativeSupport.raw(a1, aBxes);
        v131.findStatic();
        // goto LABEL_69;
        v26 = env;
        if (Class.class == 0) {
            // goto LABEL_139;
        }
        v144 = NativeSupport.raw(a1, 3, Class.class, 0, v176, v139);
        v26 = env;
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        NativeSupport.raw(a1, v144, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_69;
        }
        v100 = env;
        v149 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v144[1] = v149;
        v144[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_69;
        }
        v153 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_69;
        }
        v26 = env;
        v155 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
        v155[0] = v131;
        v155[1] = "d";
        v155[2] = v153;
        v179 = InternalUtil.invokeMethodHandle();
        v179 = InternalUtil.spreadOf();
        v161 = NewGlobalRef(v179);
        v179 = sub_46EF4360ED20(a1, 95848, v161);
        // goto LABEL_96;
        // goto LABEL_69;
        // goto LABEL_139;
        // goto LABEL_152;
        // label LABEL_151:
        v42 = NativeSupport.raw(a1);
        // goto LABEL_140;
        // label LABEL_152:
        v42 = NativeSupport.raw(a1);
        // label LABEL_140:
        v164 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_145;
        }
        if ((NativeSupport.raw(a1, v42, Exception.class)) == 0) {
            // label LABEL_145:
            Throw(v42);
            return null;
        }
        if (((int)(NativeSupport.raw(95853, v181))) == 0) {
            v165 = NativeSupport.newString(0);
            v181 = v165.intern();
            v167 = NewGlobalRef(v181);
            // label LABEL_150:
            sub_46EF4360ED20(a1, 95853, v167);
        }
    }

    public static String t(String arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static String d(String arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef36297bb0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean Z(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v37;
            long v41;
            long v45;
            long v49;
            long v52;
            long v53;
            long v57;
            long v61;
            long v65;
            long v68;
            long v70;
            long v71;
            long v77;
            long v79;
            long v83;
            long v87;
            long v88;
            long v92;
            long v94;
            long v96;
            long v102;
            long v104;
            long v108;
            long v112;
            long v116;
            long v119;
            long v121;
            long v122;
            long v129;
            long v131;
            long v135;
            long v139;
            long v140;
            long v144;
            long v146;
            long v148;
            long v154;
            long v156;
            long v160;
            long v164;
            long v168;
            long v171;
            long v173;
            long v180;
            long v185;
            long v191;
            long v194;
            long v196;
            long v202;
            long v204;
            long v205;
            long v207;
            long v214;
            long v216;
            long v220;
            long v224;
            long v225;
            long v229;
            long v231;
            long v233;
            long v239;
            long v242;
            long v244;
            long v245;
            long v251;
            long v252;
            long v256;
            long v258;
            long v259;
            long v261;
            long v268;
            long v270;
            long v274;
            long v279;
            long v281;
            long v284;
            long v286;
            long v292;
            long v296;
            long v297;
            long v303;
            long v304;
            long v308;
            long v310;
            long v311;
            long v313;
            long v320;
            long v322;
            long v326;
            long v331;
            long v333;
            long v336;
            long v338;
            long v344;
            long v347;
            long v348;
            long v354;
            long v355;
            long v359;
            long v361;
            long v362;
            long v364;
            long v371;
            long v373;
            long v377;
            long v382;
            long v384;
            long v387;
            long v389;
            long v395;
            long v399;
            long v400;
            long v406;
            long v407;
            long v411;
            long v413;
            long v414;
            long v416;
            long v423;
            long v425;
            long v429;
            long v434;
            long v436;
            long v439;
            long v441;
            long v447;
            long v450;
            long v451;
            long v457;
            long v458;
            long v462;
            long v464;
            long v465;
            long v467;
            long v474;
            long v476;
            long v480;
            long v485;
            long v487;
            long v490;
            long v492;
            long v498;
            long v502;
            long v503;
            long v509;
            long v510;
            long v514;
            long v516;
            long v517;
            long v519;
            long v526;
            long v528;
            long v532;
            long v537;
            long v539;
            long v542;
            long v544;
            long v550;
            long v553;
            long v558;
            long v559;
            long v563;
            long v564;
            long v568;
            long v570;
            long v577;
            long v582;
            long v591;
            long v593;
            long v599;
            long v607;
            long v608;
            long v611;
            long v617;
            long v619;
            long v623;
            long v627;
            long v628;
            long v632;
            long v634;
            long v636;
            long v642;
            long v644;
            long v646;
            long v651;
            long v656;
            long v657;
            long v659;
            long v660;
            long v661;
            long v662;
            long v663;
            long v664;
            long v665;
            long v667;
            long v670;
            long v671;
            long v672;
            long v674;
            long v676;
            long v677;

        v672 = 1;
        if (arg0 == 0) {
            // goto LABEL_517;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_518;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_168:
            // goto LABEL_518;
        }
        if (arg0[1] == 0) {
            // goto LABEL_517;
        }
        v671 = arg0[1].longValue();
        v672 = 0;
        if ((((int)v672) >= arg0.length) || (((int)v672) < 0)) {
            // goto LABEL_3;
        }
        v671 = arg0[v672];
        if ((v671 instanceof String) == 0) {
            // goto LABEL_168;
        }
        v21 = BH.a ^ v671;
        if (((int)(NativeSupport.raw(95855, v674))) == 0) {
            v171 = Object.lookup();
            return false;
            v173 = new Class[3];
            v173[0] = MethodHandles.Lookup.class;
            v173[1] = String.class;
            v173[2] = MethodType.class;
            v180 = MethodType.methodType();
            v171.findStatic();
            return false;
            v185 = new Class[2];
            v191 = GetStaticObjectField(Long.class);
            v185[0] = v191;
            v185[1] = Long.TYPE;
            v194 = MethodType.methodType();
            v196 = new Object[3];
            v196[0] = v171;
            v196[1] = "G";
            v196[2] = v194;
            v674 = InternalUtil.invokeMethodHandle();
            v674 = InternalUtil.spreadOf();
            v202 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 95855, v202);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v670 = 2391;
        v671 = v21 ^ 0xD6BCB49D3CFFE7F;
        if (((int)(NativeSupport.raw(95856, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_199;
            }
            if (lookup == 0) {
                // goto LABEL_199;
            }
            v204 = Object.lookup();
            // goto LABEL_199;
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v207 = NativeSupport.raw(a1, 3, Class.class, 0);
            v36 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
            v36 = env;
            if (String.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v207, 1, String.class);
            v36 = env;
            if (MethodType.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v207, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_199;
            }
            v214 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            // goto LABEL_199;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_199;
            }
            v216 = env;
            if (self.findStatic == 0) {
                v205 = NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            v659 = NativeSupport.raw(a1, "a");
            v676 = v204.findStatic();
            // goto LABEL_199;
            v36 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v220 = NativeSupport.raw(a1, 2, Class.class, 0, v659, v214);
            if (Integer.class == 0) {
                // goto LABEL_199;
            }
            v224 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_563;
            }
            v225 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v220[0] = v225;
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            v224 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_563;
            }
            v229 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v220[1] = v229;
            if (MethodType.class == 0) {
                // goto LABEL_199;
            }
            v231 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            v36 = env;
            if (Object.class == 0) {
                // label LABEL_226:
                v205 = NativeSupport.raw(a1);
                // goto LABEL_227;
            }
            v233 = NativeSupport.raw(a1, 3, Object.class, 0, v220);
            v233[0] = v204;
            v233[1] = "u";
            v233[2] = v231;
            if (InternalUtil.class == 0) {
                // goto LABEL_199;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_199;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_199;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            v239 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 95856, v239);
        }
        v36 = env;
        if (Object.class == 0) {
            // goto LABEL_226;
        }
        v37 = NativeSupport.raw(a1, 2, Object.class, 0, v23);
        if (Integer.class == 0) {
            // goto LABEL_199;
        }
        if (Integer.class == 0) {
            // goto LABEL_199;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_199;
        }
        v41 = Integer.valueOf();
        v37[0] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (Long.class == 0) {
            // goto LABEL_199;
        }
        if (Long.class == 0) {
            // goto LABEL_199;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_199;
        }
        v45 = Long.valueOf();
        v37[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_199;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_199;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_199;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (String.class == 0) {
            // goto LABEL_199;
        }
        if (self.equals == 0) {
            // goto LABEL_199;
        }
        if (v49 == 0) {
            v224 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_199;
            // label LABEL_563:
            v205 = NativeSupport.raw(a1);
            // label LABEL_227:
            v242 = env;
            if (Pl.class == 0) {
                // goto LABEL_521;
            }
            if ((NativeSupport.raw(a1, v205, Pl.class)) == 0) {
                // goto LABEL_522;
            }
            if (((int)(NativeSupport.raw(95858, v674))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_246;
                }
                if (lookup == 0) {
                    // goto LABEL_246;
                }
                v258 = Object.lookup();
                // goto LABEL_246;
                v244 = env;
                if (Class.class == 0) {
                    // goto LABEL_272;
                }
                v261 = NativeSupport.raw(a1, 3, Class.class, 0);
                v244 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_272;
                }
                NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
                v244 = env;
                if (String.class == 0) {
                    // goto LABEL_272;
                }
                NativeSupport.raw(a1, v261, 1, String.class);
                v244 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_272;
                }
                NativeSupport.raw(a1, v261, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_246;
                }
                v268 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                // goto LABEL_246;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_246;
                }
                v270 = env;
                if (self.findStatic == 0) {
                    v259 = NativeSupport.raw(a1);
                    // goto LABEL_273;
                }
                v660 = NativeSupport.raw(a1, aBxes);
                v258.findStatic();
                // goto LABEL_246;
                v244 = env;
                if (Class.class == 0) {
                    // goto LABEL_272;
                }
                v274 = NativeSupport.raw(a1, 3, Class.class, 0, v660, v268);
                v244 = env;
                if (Object.class == 0) {
                    // goto LABEL_272;
                }
                NativeSupport.raw(a1, v274, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_246;
                }
                v279 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_557;
                }
                v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v274[1] = v281;
                v274[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_246;
                }
                v284 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                v244 = env;
                if (Object.class == 0) {
                    // label LABEL_272:
                    v259 = NativeSupport.raw(a1);
                    // goto LABEL_273;
                }
                v286 = NativeSupport.raw(a1, 3, Object.class, 0, v274);
                v286[0] = v258;
                v286[1] = "G";
                v286[2] = v284;
                if (InternalUtil.class == 0) {
                    // goto LABEL_246;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_246;
                }
                v674 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_246;
                }
                v674 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_246;
                }
                v292 = NewGlobalRef(v674);
                v674 = sub_46EF4360ED20(a1, 95858, v292);
            }
            v244 = env;
            v245 = NativeSupport.raw(a1, 3, Object.class, 0);
            v245[0] = v205;
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_246;
            }
            v251 = Long.valueOf();
            v245[1] = v251;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v252 = Long.valueOf();
            v245[2] = v252;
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
            v256 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (v256 != 0) {
                Throw();
                // label LABEL_246:
                v259 = NativeSupport.exceptionOccurred();
                // label LABEL_273:
                v242 = env;
                if (Pl.class == 0) {
                    // goto LABEL_521;
                }
                if ((NativeSupport.raw(a1, v259, Pl.class)) == 0) {
                    // goto LABEL_522;
                }
                // goto LABEL_275;
            }
            v279 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_246;
            // label LABEL_557:
            v259 = NativeSupport.raw(a1);
            // goto LABEL_273;
            // goto LABEL_272;
        }
        v670 = v256.equals(&0xA981E50FF9E7041D);
        if (NativeSupport.hasException()) {
            // label LABEL_199:
            v205 = NativeSupport.exceptionOccurred();
            // goto LABEL_227;
        }
        if ((v33 == 0) || (((int)v670) != 0)) {
            return false;
        }
        v670 = 14983;
        v671 = v21 ^ 0x34989734C23CCDAE;
        if (((int)(NativeSupport.raw(95861, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_578;
            }
            if (lookup == 0) {
                // goto LABEL_578;
            }
            v607 = Object.lookup();
            // goto LABEL_578;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_610;
            }
            v611 = NativeSupport.raw(a1, 3, Class.class, 0);
            v52 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_610;
            }
            NativeSupport.raw(a1, v611, 0, MethodHandles.Lookup.class);
            v52 = env;
            if (String.class == 0) {
                // goto LABEL_610;
            }
            NativeSupport.raw(a1, v611, 1, String.class);
            v52 = env;
            if (MethodType.class == 0) {
                // goto LABEL_610;
            }
            NativeSupport.raw(a1, v611, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_578;
            }
            v617 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_578;
            }
            // goto LABEL_578;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_578;
            }
            v619 = env;
            if (self.findStatic == 0) {
                v608 = NativeSupport.raw(a1);
                // label LABEL_611:
                v644 = env;
                if (Pl.class == 0) {
                    // goto LABEL_639;
                }
                if ((NativeSupport.raw(a1, v608, Pl.class)) == 0) {
                    if ((v608 instanceof Pl) == 0) {
                        // goto LABEL_522;
                    }
                    // goto LABEL_321;
                }
                // label LABEL_275:
                if (((int)(NativeSupport.raw(95863, v674))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_292;
                    }
                    if (lookup == 0) {
                        // goto LABEL_292;
                    }
                    v310 = Object.lookup();
                    // goto LABEL_292;
                    v296 = env;
                    if (Class.class == 0) {
                        // goto LABEL_318;
                    }
                    v313 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v296 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_318;
                    }
                    NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
                    v296 = env;
                    if (String.class == 0) {
                        // goto LABEL_318;
                    }
                    NativeSupport.raw(a1, v313, 1, String.class);
                    v296 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_318;
                    }
                    NativeSupport.raw(a1, v313, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_292;
                    }
                    v320 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_292;
                    }
                    // goto LABEL_292;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_292;
                    }
                    v322 = env;
                    if (self.findStatic == 0) {
                        v311 = NativeSupport.raw(a1);
                        // goto LABEL_319;
                    }
                    v661 = NativeSupport.raw(a1, aBxes);
                    v310.findStatic();
                    // goto LABEL_292;
                    v296 = env;
                    if (Class.class == 0) {
                        // goto LABEL_318;
                    }
                    v326 = NativeSupport.raw(a1, 3, Class.class, 0, v661, v320);
                    v296 = env;
                    if (Object.class == 0) {
                        // goto LABEL_318;
                    }
                    NativeSupport.raw(a1, v326, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_292;
                    }
                    v331 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_564;
                    }
                    v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v326[1] = v333;
                    v326[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_292;
                    }
                    v336 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_292;
                    }
                    v296 = env;
                    if (Object.class == 0) {
                        // label LABEL_318:
                        v311 = NativeSupport.raw(a1);
                        // goto LABEL_319;
                    }
                    v338 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
                    v338[0] = v310;
                    v338[1] = "G";
                    v338[2] = v336;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_292;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_292;
                    }
                    v674 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_292;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_292;
                    }
                    v674 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_292;
                    }
                    v344 = NewGlobalRef(v674);
                    v674 = sub_46EF4360ED20(a1, 95863, v344);
                }
                v296 = env;
                v297 = NativeSupport.raw(a1, 3, Object.class, 0);
                v297[0] = v608;
                if (Long.class == 0) {
                    // goto LABEL_292;
                }
                if (Long.class == 0) {
                    // goto LABEL_292;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_292;
                }
                v303 = Long.valueOf();
                v297[1] = v303;
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                v304 = Long.valueOf();
                v297[2] = v304;
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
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
                v308 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_292;
                }
                if (v308 != 0) {
                    Throw();
                    // label LABEL_292:
                    v311 = NativeSupport.exceptionOccurred();
                    // label LABEL_319:
                    v242 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_521;
                    }
                    if ((NativeSupport.raw(a1, v311, Pl.class)) == 0) {
                        // goto LABEL_522;
                    }
                    // label LABEL_321:
                    if (((int)(NativeSupport.raw(95865, v674))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_338;
                        }
                        if (lookup == 0) {
                            // goto LABEL_338;
                        }
                        v361 = Object.lookup();
                        // goto LABEL_338;
                        v347 = env;
                        if (Class.class == 0) {
                            // goto LABEL_364;
                        }
                        v364 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v347 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_364;
                        }
                        NativeSupport.raw(a1, v364, 0, MethodHandles.Lookup.class);
                        v347 = env;
                        if (String.class == 0) {
                            // goto LABEL_364;
                        }
                        NativeSupport.raw(a1, v364, 1, String.class);
                        v347 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_364;
                        }
                        NativeSupport.raw(a1, v364, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_338;
                        }
                        v371 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_338;
                        }
                        // goto LABEL_338;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_338;
                        }
                        v373 = env;
                        if (self.findStatic == 0) {
                            v362 = NativeSupport.raw(a1);
                            // goto LABEL_365;
                        }
                        v662 = NativeSupport.raw(a1, aBxes);
                        v361.findStatic();
                        // goto LABEL_338;
                        v347 = env;
                        if (Class.class == 0) {
                            // goto LABEL_364;
                        }
                        v377 = NativeSupport.raw(a1, 3, Class.class, 0, v662, v371);
                        v347 = env;
                        if (Object.class == 0) {
                            // goto LABEL_364;
                        }
                        NativeSupport.raw(a1, v377, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_338;
                        }
                        v382 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_568;
                        }
                        v384 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v377[1] = v384;
                        v377[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_338;
                        }
                        v387 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_338;
                        }
                        v347 = env;
                        if (Object.class == 0) {
                            // label LABEL_364:
                            v362 = NativeSupport.raw(a1);
                            // goto LABEL_365;
                        }
                        v389 = NativeSupport.raw(a1, 3, Object.class, 0, v377);
                        v389[0] = v361;
                        v389[1] = "G";
                        v389[2] = v387;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_338;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_338;
                        }
                        v674 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_338;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_338;
                        }
                        v674 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_338;
                        }
                        v395 = NewGlobalRef(v674);
                        v674 = sub_46EF4360ED20(a1, 95865, v395);
                    }
                    v347 = env;
                    v348 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v348[0] = v311;
                    if (Long.class == 0) {
                        // goto LABEL_338;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_338;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_338;
                    }
                    v354 = Long.valueOf();
                    v348[1] = v354;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_338;
                    }
                    v355 = Long.valueOf();
                    v348[2] = v355;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_338;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_338;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_338;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_338;
                    }
                    v359 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_338;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_338;
                    }
                    if (v359 != 0) {
                        Throw();
                        // label LABEL_338:
                        v362 = NativeSupport.exceptionOccurred();
                        // label LABEL_365:
                        v242 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_521;
                        }
                        if ((NativeSupport.raw(a1, v362, Pl.class)) == 0) {
                            // goto LABEL_522;
                        }
                        // goto LABEL_367;
                    }
                    v382 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_338;
                    // label LABEL_568:
                    v362 = NativeSupport.raw(a1);
                    // goto LABEL_365;
                    // goto LABEL_364;
                }
                v331 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_292;
                // label LABEL_564:
                v311 = NativeSupport.raw(a1);
                // goto LABEL_319;
                // goto LABEL_318;
            }
            v667 = NativeSupport.raw(a1, "a");
            v677 = v607.findStatic();
            // goto LABEL_578;
            v52 = env;
            if (Class.class == 0) {
                // goto LABEL_610;
            }
            v623 = NativeSupport.raw(a1, 2, Class.class, 0, v667, v617);
            if (Integer.class == 0) {
                // goto LABEL_578;
            }
            v627 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_618;
            }
            v628 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v623[0] = v628;
            if (Long.class == 0) {
                // goto LABEL_578;
            }
            v627 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_618;
            }
            v632 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v623[1] = v632;
            if (MethodType.class == 0) {
                // goto LABEL_578;
            }
            v634 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_578;
            }
            v52 = env;
            if (Object.class == 0) {
                // label LABEL_610:
                v608 = NativeSupport.raw(a1);
                // goto LABEL_611;
            }
            v636 = NativeSupport.raw(a1, 3, Object.class, 0, v623);
            v636[0] = v607;
            v636[1] = "u";
            v636[2] = v634;
            if (InternalUtil.class == 0) {
                // goto LABEL_578;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_578;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_578;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_578;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_578;
            }
            v642 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 95861, v642);
        }
        v52 = env;
        if (Object.class == 0) {
            // goto LABEL_610;
        }
        v53 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_578;
        }
        if (Integer.class == 0) {
            // goto LABEL_578;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_578;
        }
        v57 = Integer.valueOf();
        v53[0] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_578;
        }
        if (Long.class == 0) {
            // goto LABEL_578;
        }
        if (Long.class == 0) {
            // goto LABEL_578;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_578;
        }
        v61 = Long.valueOf();
        v53[1] = v61;
        if (NativeSupport.hasException()) {
            // goto LABEL_578;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_578;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_578;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_578;
        }
        v65 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_578;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_578;
        }
        if (String.class == 0) {
            // goto LABEL_578;
        }
        if (self.equals == 0) {
            // goto LABEL_578;
        }
        if (v65 == 0) {
            v627 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_578;
            // label LABEL_618:
            v608 = NativeSupport.raw(a1);
            // goto LABEL_611;
        }
        v670 = v65.equals(v671);
        if (NativeSupport.hasException()) {
            // label LABEL_578:
            v608 = NativeSupport.exceptionOccurred();
            // goto LABEL_611;
        }
        if (((int)v670) != 0) {
            return false;
        }
        v670 = 11869;
        v671 = v21 ^ 0x132E93B519DFD972;
        if (((int)(NativeSupport.raw(95867, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_622;
            }
            if (lookup == 0) {
                // goto LABEL_622;
            }
            v68 = Object.lookup();
            // goto LABEL_622;
            v70 = env;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v71 = NativeSupport.raw(a1, 3, Class.class, 0);
            v70 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            NativeSupport.raw(a1, v71, 0, MethodHandles.Lookup.class);
            v70 = env;
            if (String.class == 0) {
                // goto LABEL_615;
            }
            NativeSupport.raw(a1, v71, 1, String.class);
            v70 = env;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            NativeSupport.raw(a1, v71, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_622;
            }
            v77 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_622;
            }
            // goto LABEL_622;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_622;
            }
            v79 = env;
            if (self.findStatic == 0) {
                v646 = NativeSupport.raw(a1);
                // goto LABEL_623;
            }
            v656 = NativeSupport.raw(a1, "a");
            v676 = v68.findStatic();
            // goto LABEL_622;
            v70 = env;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v83 = NativeSupport.raw(a1, 2, Class.class, 0, v656, v77);
            if (Integer.class == 0) {
                // goto LABEL_622;
            }
            v87 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_633;
            }
            v88 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v83[0] = v88;
            if (Long.class == 0) {
                // label LABEL_622:
                v646 = NativeSupport.exceptionOccurred();
                // goto LABEL_623;
            }
            v87 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_633;
            }
            v92 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v83[1] = v92;
            if (MethodType.class == 0) {
                // goto LABEL_622;
            }
            v94 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_622;
            }
            v70 = env;
            if (Object.class == 0) {
                // label LABEL_615:
                v646 = NativeSupport.raw(a1);
                // goto LABEL_623;
            }
            v96 = NativeSupport.raw(a1, 3, Object.class, 0, v83);
            v96[0] = v68;
            v96[1] = "u";
            v96[2] = v94;
            if (InternalUtil.class == 0) {
                // goto LABEL_622;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_622;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_622;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_622;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_622;
            }
            v102 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 95867, v102);
        }
        v70 = env;
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v104 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_622;
        }
        if (Integer.class == 0) {
            // goto LABEL_622;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_622;
        }
        v108 = Integer.valueOf();
        v104[0] = v108;
        if (NativeSupport.hasException()) {
            // goto LABEL_622;
        }
        if (Long.class == 0) {
            // goto LABEL_622;
        }
        if (Long.class == 0) {
            // goto LABEL_622;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_622;
        }
        v112 = Long.valueOf();
        v104[1] = v112;
        if (NativeSupport.hasException()) {
            // goto LABEL_622;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_622;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_622;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_622;
        }
        v116 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_622;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_622;
        }
        if (String.class == 0) {
            // goto LABEL_622;
        }
        if (self.equals == 0) {
            // goto LABEL_622;
        }
        if (v116 == 0) {
            v87 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_622;
            // label LABEL_633:
            v646 = NativeSupport.raw(a1);
            // label LABEL_623:
            v644 = env;
            if ((NativeSupport.raw(a1, v646, Pl.class)) == 0) {
                if ((v646 instanceof Pl) == 0) {
                    // goto LABEL_522;
                }
                // goto LABEL_413;
            }
            // label LABEL_367:
            if (((int)(NativeSupport.raw(95870, v674))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_384;
                }
                if (lookup == 0) {
                    // goto LABEL_384;
                }
                v413 = Object.lookup();
                // goto LABEL_384;
                v399 = env;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v416 = NativeSupport.raw(a1, 3, Class.class, 0);
                v399 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v416, 0, MethodHandles.Lookup.class);
                v399 = env;
                if (String.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v416, 1, String.class);
                v399 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v416, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_384;
                }
                v423 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_384;
                }
                // goto LABEL_384;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_384;
                }
                v425 = env;
                if (self.findStatic == 0) {
                    v414 = NativeSupport.raw(a1);
                    // goto LABEL_411;
                }
                v663 = NativeSupport.raw(a1, aBxes);
                v413.findStatic();
                // goto LABEL_384;
                v399 = env;
                if (Class.class == 0) {
                    // goto LABEL_410;
                }
                v429 = NativeSupport.raw(a1, 3, Class.class, 0, v663, v423);
                v399 = env;
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                NativeSupport.raw(a1, v429, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_384;
                }
                v434 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_572;
                }
                v436 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v429[1] = v436;
                v429[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_384;
                }
                v439 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_384;
                }
                v399 = env;
                if (Object.class == 0) {
                    // label LABEL_410:
                    v414 = NativeSupport.raw(a1);
                    // goto LABEL_411;
                }
                v441 = NativeSupport.raw(a1, 3, Object.class, 0, v429);
                v441[0] = v413;
                v441[1] = "G";
                v441[2] = v439;
                if (InternalUtil.class == 0) {
                    // goto LABEL_384;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_384;
                }
                v674 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_384;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_384;
                }
                v674 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_384;
                }
                v447 = NewGlobalRef(v674);
                v674 = sub_46EF4360ED20(a1, 95870, v447);
            }
            v399 = env;
            v400 = NativeSupport.raw(a1, 3, Object.class, 0);
            v400[0] = v646;
            if (Long.class == 0) {
                // goto LABEL_384;
            }
            if (Long.class == 0) {
                // goto LABEL_384;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_384;
            }
            v406 = Long.valueOf();
            v400[1] = v406;
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            v407 = Long.valueOf();
            v400[2] = v407;
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_384;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_384;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_384;
            }
            v411 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_384;
            }
            if (v411 != 0) {
                Throw();
                // label LABEL_384:
                v414 = NativeSupport.exceptionOccurred();
                // label LABEL_411:
                v242 = env;
                if (Pl.class == 0) {
                    // goto LABEL_521;
                }
                if ((NativeSupport.raw(a1, v414, Pl.class)) == 0) {
                    // goto LABEL_522;
                }
                // label LABEL_413:
                if (((int)(NativeSupport.raw(95872, v674))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_430;
                    }
                    if (lookup == 0) {
                        // goto LABEL_430;
                    }
                    v464 = Object.lookup();
                    // goto LABEL_430;
                    v450 = env;
                    if (Class.class == 0) {
                        // goto LABEL_456;
                    }
                    v467 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v450 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_456;
                    }
                    NativeSupport.raw(a1, v467, 0, MethodHandles.Lookup.class);
                    v450 = env;
                    if (String.class == 0) {
                        // goto LABEL_456;
                    }
                    NativeSupport.raw(a1, v467, 1, String.class);
                    v450 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_456;
                    }
                    NativeSupport.raw(a1, v467, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_430;
                    }
                    v474 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_430;
                    }
                    // goto LABEL_430;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_430;
                    }
                    v476 = env;
                    if (self.findStatic == 0) {
                        v465 = NativeSupport.raw(a1);
                        // goto LABEL_457;
                    }
                    v664 = NativeSupport.raw(a1, aBxes);
                    v464.findStatic();
                    // goto LABEL_430;
                    v450 = env;
                    if (Class.class == 0) {
                        // goto LABEL_456;
                    }
                    v480 = NativeSupport.raw(a1, 3, Class.class, 0, v664, v474);
                    v450 = env;
                    if (Object.class == 0) {
                        // goto LABEL_456;
                    }
                    NativeSupport.raw(a1, v480, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_430;
                    }
                    v485 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_580:
                        v465 = NativeSupport.raw(a1);
                        // label LABEL_457:
                        v242 = env;
                        if ((NativeSupport.raw(a1, v465, Pl.class)) != 0) {
                            // goto LABEL_459;
                        }
                        // label LABEL_522:
                        v564 = env;
                        // goto LABEL_523;
                        // label LABEL_521:
                        NativeSupport.raw(a1);
                        // goto LABEL_522;
                    }
                    v487 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v480[1] = v487;
                    v480[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_430;
                    }
                    v490 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_430;
                    }
                    v450 = env;
                    if (Object.class == 0) {
                        // label LABEL_456:
                        v465 = NativeSupport.raw(a1);
                        // goto LABEL_457;
                    }
                    v492 = NativeSupport.raw(a1, 3, Object.class, 0, v480);
                    v492[0] = v464;
                    v492[1] = "G";
                    v492[2] = v490;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_430;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_430;
                    }
                    v674 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_430;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_430;
                    }
                    v674 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_430;
                    }
                    v498 = NewGlobalRef(v674);
                    v674 = sub_46EF4360ED20(a1, 95872, v498);
                }
                v450 = env;
                v451 = NativeSupport.raw(a1, 3, Object.class, 0);
                v451[0] = v414;
                if (Long.class == 0) {
                    // goto LABEL_430;
                }
                if (Long.class == 0) {
                    // goto LABEL_430;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_430;
                }
                v457 = Long.valueOf();
                v451[1] = v457;
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                v458 = Long.valueOf();
                v451[2] = v458;
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_430;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_430;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_430;
                }
                v462 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_430;
                }
                if (v462 != 0) {
                    Throw();
                    // label LABEL_430:
                    v465 = NativeSupport.exceptionOccurred();
                    // goto LABEL_457;
                }
                v485 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_430;
                // goto LABEL_580;
                // goto LABEL_456;
            }
            v434 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_384;
            // label LABEL_572:
            v414 = NativeSupport.raw(a1);
            // goto LABEL_411;
            // goto LABEL_410;
            // label LABEL_639:
            NativeSupport.raw(a1);
            // goto LABEL_522;
        }
        v670 = v462.equals(&0xA981E50FF9E7041D);
        if (NativeSupport.hasException()) {
            // goto LABEL_622;
        }
        if (((int)v670) != 0) {
            return false;
        }
        v671 = 16460;
        v672 = v21 ^ 0x39665B3DA024376E;
        if (((int)(NativeSupport.raw(95873, v674))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_631;
            }
            if (lookup == 0) {
                // goto LABEL_631;
            }
            v119 = Object.lookup();
            // goto LABEL_631;
            v121 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v122 = NativeSupport.raw(a1, 3, Class.class, 0);
            v121 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v122, 0, MethodHandles.Lookup.class);
            v121 = env;
            if (String.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v122, 1, String.class);
            v121 = env;
            if (MethodType.class == 0) {
                // goto LABEL_628;
            }
            NativeSupport.raw(a1, v122, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_631;
            }
            v129 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            // goto LABEL_631;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_631;
            }
            v131 = env;
            if (self.findStatic == 0) {
                v651 = NativeSupport.raw(a1);
                // goto LABEL_635;
            }
            v657 = NativeSupport.raw(a1, "a");
            v119.findStatic();
            // goto LABEL_631;
            v121 = env;
            if (Class.class == 0) {
                // goto LABEL_628;
            }
            v135 = NativeSupport.raw(a1, 2, Class.class, 0, v657, v129);
            if (Integer.class == 0) {
                // goto LABEL_631;
            }
            v139 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_634;
            }
            v140 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v135[0] = v140;
            if (Long.class == 0) {
                // label LABEL_631:
                v651 = NativeSupport.exceptionOccurred();
                // goto LABEL_635;
            }
            v139 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_634;
            }
            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v135[1] = v144;
            if (MethodType.class == 0) {
                // goto LABEL_631;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            v121 = env;
            if (Object.class == 0) {
                // label LABEL_628:
                v651 = NativeSupport.raw(a1);
                // goto LABEL_635;
            }
            v148 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
            v148[0] = v119;
            v148[1] = "u";
            v148[2] = v146;
            if (InternalUtil.class == 0) {
                // goto LABEL_631;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_631;
            }
            v674 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_631;
            }
            v674 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_631;
            }
            v154 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 95873, v154);
        }
        v121 = env;
        if (Object.class == 0) {
            // goto LABEL_628;
        }
        v156 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_631;
        }
        if (Integer.class == 0) {
            // goto LABEL_631;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_631;
        }
        v160 = Integer.valueOf();
        v156[0] = v160;
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (Long.class == 0) {
            // goto LABEL_631;
        }
        if (Long.class == 0) {
            // goto LABEL_631;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_631;
        }
        v164 = Long.valueOf();
        v156[1] = v164;
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_631;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_631;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_631;
        }
        v168 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_631;
        }
        if (String.class == 0) {
            // goto LABEL_631;
        }
        if (self.startsWith == 0) {
            // goto LABEL_631;
        }
        if (v671 != 0) {
            v670 = v671.startsWith(v168);
            return false;
            // goto LABEL_631;
        }
        v139 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_631;
        // label LABEL_634:
        v651 = NativeSupport.raw(a1);
        // label LABEL_635:
        v644 = env;
        if (Pl.class == 0) {
            // goto LABEL_639;
        }
        if ((NativeSupport.raw(a1, v651, Pl.class)) == 0) {
            if ((v651 instanceof Pl) == 0) {
                // goto LABEL_522;
            }
            // goto LABEL_505;
        }
        // label LABEL_459:
        if (((int)(NativeSupport.raw(95875, v674))) != 0) {
            // label LABEL_460:
            v502 = env;
            v503 = NativeSupport.raw(a1, 3, Object.class, 0);
            v503[0] = v651;
            if (Long.class == 0) {
                // goto LABEL_476;
            }
            if (Long.class == 0) {
                // goto LABEL_476;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_476;
            }
            v509 = Long.valueOf();
            v503[1] = v509;
            if (NativeSupport.hasException()) {
                // goto LABEL_476;
            }
            v510 = Long.valueOf();
            v503[2] = v510;
            if (NativeSupport.hasException()) {
                // goto LABEL_476;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_476;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_476;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_476;
            }
            v514 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_476;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_476;
            }
            if (v514 != 0) {
                Throw();
                // label LABEL_476:
                v517 = NativeSupport.exceptionOccurred();
                // goto LABEL_503;
            }
            v537 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_476;
            // goto LABEL_583;
            // label LABEL_502:
            v517 = NativeSupport.raw(a1);
            // goto LABEL_503;
        }
        if (Object.class == 0) {
            // goto LABEL_476;
        }
        if (lookup == 0) {
            // goto LABEL_476;
        }
        v516 = Object.lookup();
        // goto LABEL_476;
        v502 = env;
        if (Class.class == 0) {
            // goto LABEL_502;
        }
        v519 = NativeSupport.raw(a1, 3, Class.class, 0);
        v502 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v519, 0, MethodHandles.Lookup.class);
        v502 = env;
        if (String.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v519, 1, String.class);
        v502 = env;
        if (MethodType.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v519, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_476;
        }
        v526 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_476;
        }
        // goto LABEL_476;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_476;
        }
        v528 = env;
        if (self.findStatic == 0) {
            v517 = NativeSupport.raw(a1);
            // goto LABEL_503;
        }
        v665 = NativeSupport.raw(a1, aBxes);
        v516.findStatic();
        // goto LABEL_476;
        v502 = env;
        if (Class.class == 0) {
            // goto LABEL_502;
        }
        v532 = NativeSupport.raw(a1, 3, Class.class, 0, v665, v526);
        v502 = env;
        if (Object.class == 0) {
            // goto LABEL_502;
        }
        NativeSupport.raw(a1, v532, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_476;
        }
        v537 = env;
        v539 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v532[1] = v539;
        v532[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_476;
        }
        v542 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_476;
        }
        v502 = env;
        if (Object.class == 0) {
            // goto LABEL_502;
        }
        v544 = NativeSupport.raw(a1, 3, Object.class, 0, v532);
        v544[0] = v516;
        v544[1] = "G";
        v544[2] = v542;
        if (InternalUtil.class == 0) {
            // goto LABEL_476;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_476;
        }
        v674 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_476;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_476;
        }
        v674 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_476;
        }
        v550 = NewGlobalRef(v674);
        v674 = sub_46EF4360ED20(a1, 95875, v550);
        // goto LABEL_460;
        // label LABEL_583:
        v517 = NativeSupport.raw(a1);
        // label LABEL_503:
        v242 = env;
        if (Pl.class == 0) {
            // goto LABEL_521;
        }
        if ((NativeSupport.raw(a1, v517, Pl.class)) == 0) {
            // goto LABEL_522;
        }
        // label LABEL_505:
        if (((int)(NativeSupport.raw(95876, v674))) == 0) {
            v568 = Object.lookup();
            return false;
            v570 = new Class[3];
            v570[0] = MethodHandles.Lookup.class;
            v570[1] = String.class;
            v570[2] = MethodType.class;
            v577 = MethodType.methodType();
            return false;
            v568.findStatic();
            return false;
            v582 = new Class[3];
            v582[0] = Object.class;
            v582[1] = Long.TYPE;
            v582[2] = Long.TYPE;
            v591 = MethodType.methodType();
            v593 = new Object[3];
            v593[0] = v568;
            v593[1] = "G";
            v593[2] = v591;
            v674 = InternalUtil.invokeMethodHandle();
            v674 = InternalUtil.spreadOf();
            v599 = NewGlobalRef(v674);
            v674 = sub_46EF4360ED20(a1, 95876, v599);
        }
        v553 = new Object[3];
        v553[0] = v517;
        v558 = Long.valueOf();
        v553[1] = v558;
        v559 = Long.valueOf();
        v553[2] = v559;
        v563 = InternalUtil.invokeSpread();
        if (v563 != 0) {
            v564 = env;
            // label LABEL_523:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_517;
    }

    // native EA: 0x46ef3629f450  (()V)
    // lift confidence: low
    public void close() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v26;
            long v32;
            long v33;
            long v38;
            long v39;
            long v41;
            long v43;
            long v50;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v75;
            long v78;
            long v81;
            long v87;
            long v88;
            long v92;
            long v94;
            long v96;
            long v103;
            long v105;
            long v109;
            long v114;
            long v116;
            long v119;
            long v121;
            long v127;
            long v130;
            long v132;
            long v135;
            long v138;
            long v146;
            long v152;
            long v156;
            long v158;
            long v164;
            long v166;
            long v168;
            long v173;
            long v174;
            long v178;
            long v180;
            long v182;
            long v189;
            long v194;
            long v203;
            long v205;
            long v211;
            long v219;
            long v228;
            long v233;
            long v234;
            long v236;
            long v239;

        v8 = BH.a ^ 0x4E3DF2C5D27A;
        if (((int)(NativeSupport.raw(95868, v233))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            v236 = v41.findStatic();
            return;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "G";
            v66[2] = v64;
            v233 = InternalUtil.invokeMethodHandle();
            v233 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 95868, v72);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (v20 == 0) {
            // goto LABEL_215;
        }
        if (self == 0) {
            v74 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_116;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_65;
            }
        }
        if (BH.class == 0) {
            // goto LABEL_65;
        }
        if (self.K == 0) {
            // goto LABEL_65;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_65;
        }
        if (AtomicBoolean.class == 0) {
            // goto LABEL_65;
        }
        if (self.getAndSet == 0) {
            // goto LABEL_65;
        }
        if (self.K == 0) {
            v74 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_65;
            // label LABEL_116:
            v75 = NativeSupport.raw(a1);
            // label LABEL_66:
            v78 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_190;
            }
            if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
                if ((v75 instanceof Pl) != 0) {
                    // label LABEL_149:
                    if (((int)(NativeSupport.raw(95874, v233))) == 0) {
                        v180 = Object.lookup();
                        return;
                        v182 = new Class[3];
                        v182[0] = MethodHandles.Lookup.class;
                        v182[1] = String.class;
                        v182[2] = MethodType.class;
                        v189 = MethodType.methodType();
                        return;
                        v180.findStatic();
                        return;
                        v194 = new Class[3];
                        v194[0] = Object.class;
                        v194[1] = Long.TYPE;
                        v194[2] = Long.TYPE;
                        v203 = MethodType.methodType();
                        v205 = new Object[3];
                        v205[0] = v180;
                        v205[1] = "G";
                        v205[2] = v203;
                        v233 = InternalUtil.invokeMethodHandle();
                        v233 = InternalUtil.spreadOf();
                        v211 = NewGlobalRef(v233);
                        v233 = sub_46EF4360ED20(a1, 95874, v211);
                    }
                    v168 = new Object[3];
                    v168[0] = v75;
                    v173 = Long.valueOf();
                    v168[1] = v173;
                    v174 = Long.valueOf();
                    v168[2] = v174;
                    v178 = InternalUtil.invokeSpread();
                    if (v178 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_226;
                }
                // label LABEL_190:
                Throw(v75);
                return;
            }
            if (((int)(NativeSupport.raw(95869, v233))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_88;
                }
                if (lookup == 0) {
                    // goto LABEL_88;
                }
                v94 = Object.lookup();
                // goto LABEL_88;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_146;
                }
                v96 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_146;
                }
                NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_146;
                }
                NativeSupport.raw(a1, v96, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_146;
                }
                NativeSupport.raw(a1, v96, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_88;
                }
                v103 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                // goto LABEL_88;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_88;
                }
                v105 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_191;
                }
                v228 = NativeSupport.raw(a1, aBxes);
                v94.findStatic();
                // goto LABEL_88;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_146;
                }
                v109 = NativeSupport.raw(a1, 3, Class.class, 0, v228, v103, MethodHandles.Lookup.class, v233);
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_146;
                }
                NativeSupport.raw(a1, v109, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_88;
                }
                v114 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_194:
                    v39 = NativeSupport.raw(a1);
                    // label LABEL_147:
                    v166 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v39, Pl.class)) != 0) {
                            // goto LABEL_149;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_190;
                }
                v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v109[1] = v116;
                v109[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_88;
                }
                v119 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_146;
                }
                v121 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
                v121[0] = v94;
                v121[1] = "G";
                v121[2] = v119;
                if (InternalUtil.class == 0) {
                    // goto LABEL_88;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_88;
                }
                v233 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_88;
                }
                v233 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_88;
                }
                v127 = NewGlobalRef(v233);
                v233 = sub_46EF4360ED20(a1, 95869, v127);
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_146;
            }
            v81 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
            v81[0] = v75;
            if (Long.class == 0) {
                // goto LABEL_88;
            }
            if (Long.class == 0) {
                // goto LABEL_88;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_88;
            }
            v87 = Long.valueOf();
            v81[1] = v87;
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            v88 = Long.valueOf();
            v81[2] = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_88;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_88;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_88;
            }
            v92 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            if (v92 != 0) {
                Throw();
                // goto LABEL_88;
            }
            v114 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_88;
            // goto LABEL_194;
        }
        v234 = v92.getAndSet(0x25D3E30B740B884F);
        if (NativeSupport.hasException()) {
            // label LABEL_65:
            v75 = NativeSupport.exceptionOccurred();
            // goto LABEL_66;
        }
        if (((int)v234) != 0) {
            if (((int)(NativeSupport.raw(95871, v233))) != 0) {
                // goto LABEL_26;
            }
            // label LABEL_88:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_147;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_146;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            // label LABEL_146:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_147;
            NativeSupport.raw(a1, v132, 2, v135);
            if (methodType == 0) {
                // goto LABEL_88;
            }
            v138 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            // goto LABEL_88;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_88;
            }
            v105 = env;
            NativeSupport.raw(a1, aBxes);
            v130.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            if (Void.class == 0) {
                // goto LABEL_88;
            }
            v114 = env;
            v239 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_146;
            }
            v146 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_146;
            }
            NativeSupport.raw(a1, v146, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_88;
            }
            v114 = env;
            v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v146[1] = v152;
            v146[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_88;
            }
            v156 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
            v25 = env;
            v158 = NativeSupport.raw(a1, 3, Object.class, 0, v146, v138);
            v158[0] = v130;
            v158[1] = "G";
            v158[2] = v156;
            v233 = InternalUtil.invokeMethodHandle();
            v233 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v233);
            v233 = sub_46EF4360ED20(a1, 95871, v164);
            // label LABEL_26:
            v25 = env;
            v26 = NativeSupport.raw(a1, 3, Object.class, 0);
            v26[0] = self;
            v32 = Long.valueOf();
            v26[1] = v32;
            v33 = Long.valueOf();
            v26[2] = v33;
            InternalUtil.invokeSpread();
            v38 = env;
            if (NativeSupport.hasException()) {
                v39 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_196;
            }
            // goto LABEL_88;
            // goto LABEL_146;
            // goto LABEL_88;
            // goto LABEL_146;
            // goto LABEL_194;
            // label LABEL_191:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_147;
        }
        // label LABEL_196:
        if (self == 0) {
        }
        if (self.f == 0) {
            // goto LABEL_226;
        }
        self.f.y();
        return;
        v219 = Long.valueOf(BH.a ^ 0x244E8412D680);
        // [invalid target] BH.a ^ 0x244E8412D680[0] = /*value unresolved*/ null;
        self.y(BH.a ^ 0x244E8412D680);
        // label LABEL_215:
        if (self.k != 0) {
            self.k.close();
            return;
        }
        // goto LABEL_226;
    }

    // native EA: 0x46ef362a2050  (()La/iN;)
    // lift confidence: high
    public iN Q() {
            return self.k;
    }

    // native EA: 0x46ef362a2150  (()La/CF4;)
    // lift confidence: high
    public CF4 R() {
            return self.X;
    }

    // native EA: 0x46ef362a2250  (()La/mY;)
    // lift confidence: high
    public mY Q() {
            return self.f;
    }

    // native EA: 0x46ef362a2350  ((BILjava/lang/String;ILjava/lang/Void;Ljava/lang/Throwable;)V)
    // lift confidence: low
    private void lambda$syncProfileAndCosmetics$0(byte arg0, int arg1, String arg2, int arg3, Void arg4, Throwable arg5) {
            long v24;
            long v25;

        v24.m256i_i64[0] = ((((((long)arg0) << 56) | (((long)arg1) << 24)) | (arg3 & 0xFFFFFF)) ^ BH.a) ^ 0x27D185FFB758;
        v24.m256i_i64[1] = arg2;
        v24.m256i_i64[2] = new Object[2];
        if (v24.m256i_i64[2] != 0) {
            *(v24.m256i_u64[2]) = *(v24.m256i_u64[1]);
            v24.m256i_i64[1] = v24.m256i_i64[3];
            v25 = 1;
            v24.m256i_i64[3] = v25;
            if (v24.m256i_i64[1] == 0) {
                // label LABEL_17:
                return;
            }
            v24.m256i_i64[3][0] = /*value unresolved*/ null;
            *(v24.m256i_u64[1]) = *v24.m256i_i8;
            v24.m256i_i64[0] = v24.m256i_i64[2];
            *(v24.m256i_u64[2]) = *(v24.m256i_u64[1]);
            v24.m256i_i64[1] = v24.m256i_i64[3];
            v24.m256i_i64[2] = Long.valueOf(v24.m256i_u64[2]);
            v24.m256i_i32[6] = 0;
            v24.m256i_i64[2] = v24.m256i_i64[3];
            v24.m256i_i64[3] = v24.m256i_i64[2];
            v24.m256i_i64[1][0] = /*value unresolved*/ null;
            self.A(v24);
            return;
            // goto LABEL_17;
        }
    }

    // native EA: 0x46ef362a26b0  ((Ljava/lang/Throwable;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$syncCurrentLoadedProfile$0(Throwable arg0) {
        return null;
    }

    public static void e(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] U() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef362a26c0  ((Ljava/lang/Exception;)Ljava/lang/Exception;)
    // lift confidence: high
    private static Exception a(Exception arg0) {
        return arg0;
    }

    // native EA: 0x46ef362a26d0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef362a2e60  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5EA8;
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
        if (BH.class == 0) {
            // goto LABEL_186;
        }
        if (BH.c == 0) {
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
        if (BH.c == 0) {
            // goto LABEL_183;
        }
        v129 = BH.c.get(v9);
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
        if (BH.class == 0) {
            // goto LABEL_23;
        }
        if (BH.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (BH.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, BH.class, BH.e);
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
        if (((int)(NativeSupport.raw(95877, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 95877, v84);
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
        if (((int)(NativeSupport.raw(95878, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 95878, v108);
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
                    v129 = NativeSupport.raw(a1, BH.class, BH.e);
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
                                    if (BH.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= BH.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(95883, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 95883, v112);
                                    }
                                    if (BH.b[0] == 0) {
                                        break;
                                    }
                                    v129 = BH.b[0].getBytes(v106);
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
                                    v129 = BH.a(v129);
                                    if (BH.c == 0) {
                                        break;
                                    }
                                    v129 = BH.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(95879, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x480042002F0061);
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
                v30 = sub_46EF4360ED20(a1, 95879, v58);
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

    // native EA: 0x46ef362a4b60  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef362a4c60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = BH.a(v67);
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

    // native EA: 0x46ef362a57d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (BH.class == 0) {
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
        if (BH.class == 0) {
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
        if (((int)(NativeSupport.raw(95880, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 95880, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(95881, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 95881, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(95882, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 95882, v82);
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
            super.<init>(v89, BH.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef362a6980  ((JJ)I)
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
        if (BH.class == 0) {
            // goto LABEL_138;
        }
        if (BH.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (BH.i == 0) {
            // goto LABEL_135;
        }
        if (v6 >= BH.i.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (BH.i[0] != 0) {
            // goto LABEL_7;
        }
        if (BH.class == 0) {
            // goto LABEL_138;
        }
        if (BH.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (BH.g == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= BH.g.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((BH.g[0] != 0) && ((BH.g[0] instanceof String) != 0)) {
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
                        v26 = BH.g[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (BH.g[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = BH.g[0].toCharArray();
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
                        if (BH.class == 0) {
                            break;
                        }
                        if (BH.i == 0) {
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
                        if (BH.i == 0) {
                            // goto LABEL_135;
                        }
                        BH.i[(int)v6] = v50;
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

    // native EA: 0x46ef362a7840  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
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
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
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
            long v158;
            long v159;
            long v160;
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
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
            long v189;
            long v190;
            Object[] v236 = new Object[4];
            Object[] v239 = new Object[4];
            Object[] v242 = new Object[4];
            Object[] v245 = new Object[3];
            Object[] v247 = new Object[3];
            Object[] v249 = new Object[4];
            Object[] v251 = new Object[5];
            Object[] v254 = new Object[5];
            Object[] v257 = new Object[8];
            Object[] v260 = new Object[8];
            Object[] v263 = new Object[8];
            Object[] v266 = new Object[4];
            Object[] v267 = new Object[4];
            Object[] v268 = new Object[8];
            Object[] v270 = new Object[8];
            Object[] v272 = new Object[6];
            Object[] v273 = new Object[6];
            Object[] v274 = new Object[6];
            Object[] v275 = new Object[6];
            Object[] v276 = new Object[6];
            Object[] v277 = new Object[6];
            Object[] v278 = new Object[6];
            Object[] v279 = new Object[6];
            Object[] v280 = new Object[11];

        if (((int)(NativeSupport.raw(95884, v190))) != 0) {
            if (BH.g != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x7E004D00320015);
            v190 = v39.intern();
            v41 = NewGlobalRef(v190);
            v190 = sub_46EF4360ED20(env, 95884, v41);
            if (BH.g != 0) {
                // label LABEL_7:
                BH.g[0] = v190;
                if (((int)(NativeSupport.raw(95885, v189))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v189 = v43.intern();
                    v45 = NewGlobalRef(v189);
                    v189 = sub_46EF4360ED20(env, 95885, v45);
                }
                BH.g[1] = v189;
                if (((int)(NativeSupport.raw(95886, v188))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x46003600070020);
                    v188 = v46.intern();
                    v48 = NewGlobalRef(v188);
                    v188 = sub_46EF4360ED20(env, 95886, v48);
                }
                BH.g[2] = v188;
                if (((int)(NativeSupport.raw(95887, v187))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x66003E00530071);
                    v187 = v49.intern();
                    v51 = NewGlobalRef(v187);
                    v187 = sub_46EF4360ED20(env, 95887, v51);
                }
                BH.g[3] = v187;
                if (((int)(NativeSupport.raw(95888, v186))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v186 = v52.intern();
                    v54 = NewGlobalRef(v186);
                    v186 = sub_46EF4360ED20(env, 95888, v54);
                }
                BH.g[4] = v186;
                if (((int)(NativeSupport.raw(95889, v185))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x3200530063003E);
                    v185 = v55.intern();
                    v57 = NewGlobalRef(v185);
                    v185 = sub_46EF4360ED20(env, 95889, v57);
                }
                BH.g[5] = v185;
                if (((int)(NativeSupport.raw(95890, v184))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x35000E00230029);
                    v184 = v58.intern();
                    v60 = NewGlobalRef(v184);
                    v184 = sub_46EF4360ED20(env, 95890, v60);
                }
                BH.g[6] = v184;
                if (((int)(NativeSupport.raw(95891, v183))) != 0) {
                } else {
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x6B002800610004);
                    v183 = v61.intern();
                    v63 = NewGlobalRef(v183);
                    v183 = sub_46EF4360ED20(env, 95891, v63);
                }
                BH.g[7] = v183;
                if (((int)(NativeSupport.raw(95892, v182))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v182 = v64.intern();
                    v66 = NewGlobalRef(v182);
                    v182 = sub_46EF4360ED20(env, 95892, v66);
                }
                BH.g[8] = v182;
                if (((int)(NativeSupport.raw(95893, v181))) != 0) {
                } else {
                    __rdtsc();
                    v67 = NativeSupport.newString(&0x1B003E0046000C);
                    v181 = v67.intern();
                    v69 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(env, 95893, v69);
                }
                BH.g[9] = v181;
                if (((int)(NativeSupport.raw(95894, v180))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v70 = NativeSupport.newString(stack);
                    v180 = v70.intern();
                    v72 = NewGlobalRef(v180);
                    v180 = sub_46EF4360ED20(env, 95894, v72);
                }
                BH.g[10] = v180;
                if (((int)(NativeSupport.raw(95895, v179))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v73 = NativeSupport.newString(&0x570037001B000D);
                    v179 = v73.intern();
                    v75 = NewGlobalRef(v179);
                    v179 = sub_46EF4360ED20(env, 95895, v75);
                }
                BH.g[11] = v179;
                BH.g[12] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(95896, v178))) != 0) {
                    if (BH.i != 0) {
                        // label LABEL_50:
                        BH.i[12] = v178;
                        if (((int)(NativeSupport.raw(95897, v177))) != 0) {
                        } else {
                            __rdtsc();
                            v79 = NativeSupport.newString(&0x720025003C0057);
                            v177 = v79.intern();
                            v81 = NewGlobalRef(v177);
                            v177 = sub_46EF4360ED20(env, 95897, v81);
                        }
                        BH.g[13] = v177;
                        if (((int)(NativeSupport.raw(95898, v176))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v82 = NativeSupport.newString(stack);
                            v176 = v82.intern();
                            v84 = NewGlobalRef(v176);
                            v176 = sub_46EF4360ED20(env, 95898, v84);
                        }
                        BH.g[14] = v176;
                        BH.g[15] = Void.TYPE;
                        if (((int)(NativeSupport.raw(95899, v175))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v35 = NativeSupport.newString(stack);
                            v175 = v35.intern();
                            v37 = NewGlobalRef(v175);
                            v175 = sub_46EF4360ED20(env, 95899, v37);
                        }
                        if (BH.i != 0) {
                            BH.i[15] = v175;
                            if (((int)(NativeSupport.raw(95900, v174))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v85 = NativeSupport.newString(stack);
                                v174 = v85.intern();
                                v87 = NewGlobalRef(v174);
                                v174 = sub_46EF4360ED20(env, 95900, v87);
                            }
                            BH.g[16] = v174;
                            if (((int)(NativeSupport.raw(95901, v173))) != 0) {
                            } else {
                                __rdtsc();
                                v89 = NativeSupport.newString(&0x6D00310076);
                                v173 = v89.intern();
                                v91 = NewGlobalRef(v173);
                                v173 = sub_46EF4360ED20(env, 95901, v91);
                            }
                            BH.g[17] = v173;
                            if (((int)(NativeSupport.raw(95902, v172))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v93 = NativeSupport.newString(stack);
                                v172 = v93.intern();
                                v95 = NewGlobalRef(v172);
                                v172 = sub_46EF4360ED20(env, 95902, v95);
                            }
                            BH.g[18] = v172;
                            if (((int)(NativeSupport.raw(95903, v171))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v97 = NativeSupport.newString(stack);
                                v171 = v97.intern();
                                v99 = NewGlobalRef(v171);
                                v171 = sub_46EF4360ED20(env, 95903, v99);
                            }
                            BH.g[19] = v171;
                            if (((int)(NativeSupport.raw(95904, v170))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v101 = NativeSupport.newString(stack);
                                v170 = v101.intern();
                                v103 = NewGlobalRef(v170);
                                v170 = sub_46EF4360ED20(env, 95904, v103);
                            }
                            BH.g[20] = v170;
                            if (((int)(NativeSupport.raw(95905, v169))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v105 = NativeSupport.newString(stack);
                                v169 = v105.intern();
                                v107 = NewGlobalRef(v169);
                                v169 = sub_46EF4360ED20(env, 95905, v107);
                            }
                            BH.g[21] = v169;
                            if (((int)(NativeSupport.raw(95907, v168))) != 0) {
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
                                v109 = NativeSupport.newString(stack);
                                v168 = v109.intern();
                                v111 = NewGlobalRef(v168);
                                v168 = sub_46EF4360ED20(env, 95907, v111);
                            }
                            BH.g[22] = v168;
                            if (((int)(NativeSupport.raw(95909, v167))) != 0) {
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
                                v113 = NativeSupport.newString(stack);
                                v167 = v113.intern();
                                v115 = NewGlobalRef(v167);
                                v167 = sub_46EF4360ED20(env, 95909, v115);
                            }
                            BH.g[23] = v167;
                            if (((int)(NativeSupport.raw(95910, v166))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v117 = NativeSupport.newString(stack);
                                v166 = v117.intern();
                                v119 = NewGlobalRef(v166);
                                v166 = sub_46EF4360ED20(env, 95910, v119);
                            }
                            BH.g[24] = v166;
                            if (((int)(NativeSupport.raw(95911, v165))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v121 = NativeSupport.newString(stack);
                                v165 = v121.intern();
                                v123 = NewGlobalRef(v165);
                                v165 = sub_46EF4360ED20(env, 95911, v123);
                            }
                            BH.g[25] = v165;
                            if (((int)(NativeSupport.raw(95912, v164))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v125 = NativeSupport.newString(stack);
                                v164 = v125.intern();
                                v127 = NewGlobalRef(v164);
                                v164 = sub_46EF4360ED20(env, 95912, v127);
                            }
                            BH.g[26] = v164;
                            if (((int)(NativeSupport.raw(95913, v163))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v129 = NativeSupport.newString(stack);
                                v163 = v129.intern();
                                v131 = NewGlobalRef(v163);
                                v163 = sub_46EF4360ED20(env, 95913, v131);
                            }
                            BH.g[27] = v163;
                            if (((int)(NativeSupport.raw(95914, v162))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v133 = NativeSupport.newString(stack);
                                v162 = v133.intern();
                                v135 = NewGlobalRef(v162);
                                v162 = sub_46EF4360ED20(env, 95914, v135);
                            }
                            BH.g[28] = v162;
                            if (((int)(NativeSupport.raw(95915, v161))) != 0) {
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
                                v137 = NativeSupport.newString(stack);
                                v161 = v137.intern();
                                v139 = NewGlobalRef(v161);
                                v161 = sub_46EF4360ED20(env, 95915, v139);
                            }
                            BH.g[29] = v161;
                            if (((int)(NativeSupport.raw(95916, v160))) != 0) {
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
                                v141 = NativeSupport.newString(stack);
                                v160 = v141.intern();
                                v143 = NewGlobalRef(v160);
                                v160 = sub_46EF4360ED20(env, 95916, v143);
                            }
                            BH.g[30] = v160;
                            if (((int)(NativeSupport.raw(95917, v159))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v145 = NativeSupport.newString(stack);
                                v159 = v145.intern();
                                v147 = NewGlobalRef(v159);
                                v159 = sub_46EF4360ED20(env, 95917, v147);
                            }
                            BH.g[31] = v159;
                            if (((int)(NativeSupport.raw(95918, v158))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v149 = NativeSupport.newString(stack);
                                v158 = v149.intern();
                                v151 = NewGlobalRef(v158);
                                v158 = sub_46EF4360ED20(env, 95918, v151);
                            }
                            BH.g[32] = v158;
                            if (((int)(NativeSupport.raw(95919, v157))) != 0) {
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
                                v153 = NativeSupport.newString(stack);
                                v157 = v153.intern();
                                v155 = NewGlobalRef(v157);
                                v157 = sub_46EF4360ED20(env, 95919, v155);
                            }
                            BH.g[33] = v157;
                            return;
                        }
                        // label LABEL_138:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v178 = v76.intern();
                    v78 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 95896, v78);
                    if (BH.i != 0) {
                        // goto LABEL_50;
                    }
                }
                // goto LABEL_138;
            }
        }
        // goto LABEL_138;
    }

    // native EA: 0x46ef362ab040  ((JJ)Ljava/lang/Class;)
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

        v53 = BH.a(arg0);
        v54 = v53;
        if (BH.g == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= BH.g.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((BH.g[0] == 0) || (v15 = BH.g[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((BH.g[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (BH.class == 0) {
            // goto LABEL_41;
        }
        if (BH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (BH.i == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, BH.class, BH.i);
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
        if (BH.class == 0) {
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
        if (BH.class == 0) {
            // goto LABEL_41;
        }
        if (BH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, BH.class, BH.g);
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

    // native EA: 0x46ef362ab820  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef362abca0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (BH.class == 0) {
            // goto LABEL_4;
        }
        if (BH.a == 0) {
            // goto LABEL_4;
        }
        v30 = BH.a(arg0);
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
                if (BH.class == 0) {
                    // goto LABEL_4;
                }
                if (BH.b == 0) {
                    // goto LABEL_4;
                }
                v30 = BH.b(v30);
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

    // native EA: 0x46ef362ac080  ((JJ)Ljava/lang/reflect/Field;)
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

        if (BH.class == 0) {
            // goto LABEL_4;
        }
        if (BH.a == 0) {
            // goto LABEL_4;
        }
        v150 = BH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BH.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (BH.g == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= BH.g.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (BH.g[0] != 0) {
            v16 = BH.g[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (BH.i == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (BH.i == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < BH.i.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (BH.i[0] != 0) {
                        v150 = BH.i[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (BH.i[0] != 0) {
                            v150 = BH.i[0].substring(v151);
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
                            if (BH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (BH.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = BH.b(v150);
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
                            if (BH.i[0] != 0) {
                                v150 = BH.i[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (BH.i[0] != 0) {
                                    v150 = BH.i[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (BH.i[0] != 0) {
                                        v150 = BH.i[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = BH.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (BH.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = BH.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (BH.g == 0) {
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
                                                if (BH.g == 0) {
                                                    // goto LABEL_182;
                                                }
                                                BH.g[(int)v151] = v124;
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
                                                        if (BH.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (BH.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = BH.b(v150);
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
                                            if (BH.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = BH.i[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(95906, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 95906, v94);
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
                                                if (((int)(NativeSupport.raw(95908, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 95908, v148);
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
                                            if (BH.i[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = BH.i[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = BH.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (BH.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (BH.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = BH.b(&0x3ACAA5C541F45);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = BH.i[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (BH.class == 0) {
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
        v108 = BH.g[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (BH.g[0] == 0) {
            // goto LABEL_182;
        }
        v150 = BH.g[0].getKey();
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

    // native EA: 0x46ef362ae060  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef362ae7e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (BH.class == 0) {
            // goto LABEL_4;
        }
        if (BH.a == 0) {
            // goto LABEL_4;
        }
        v37 = BH.a(arg0);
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
                if (BH.class == 0) {
                    // goto LABEL_4;
                }
                if (BH.b == 0) {
                    // goto LABEL_4;
                }
                v37 = BH.b(v37);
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

    private static Method d(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef362aec40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 114)) > 7) || (, !(_bittest(&131, (int)(v139 - 114))))) {
            if (((int)v139) != 238) {
                if (BH.class == 0) {
                    // goto LABEL_19;
                }
                if (BH.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (BH.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, BH.class, BH.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (BH.g == 0) {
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
                v139 = NativeSupport.raw(a1, BH.class, BH.g);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (BH.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, BH.class, BH.a, arg4);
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
                                    if (v139 == 71) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 100) {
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
        if (BH.class == 0) {
            // goto LABEL_19;
        }
        if (BH.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, BH.class, BH.c, arg4);
        v20 = env;
        if (BH.g == 0) {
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
        v139 = NativeSupport.raw(a1, BH.class, BH.g);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (BH.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, BH.class, BH.a, arg4);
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
                            case 'r':
                                // [stmt char_literal] 'r'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'y':
                                // [stmt char_literal] 'y'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 's':
                                // [stmt char_literal] 's'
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
        if (((int)(NativeSupport.raw(95920, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 95920, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(95922, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 95922, v111);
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
        if (((int)(NativeSupport.raw(95924, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 95924, v114);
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

    // native EA: 0x46ef362b0a50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = BH.a(arg0);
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

    // native EA: 0x46ef362b10d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (BH.class == 0) {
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
        if (BH.class == 0) {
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
        if (((int)(NativeSupport.raw(95921, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 95921, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(95923, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 95923, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(95925, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 95925, v79);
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
            super.<init>(v86, BH.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef362b2280  (()V)
    // lift confidence: low
    private static void _104aabac2451554d9caafce66246eef2() {
            long v13;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            int v55;
            long v59;
            long v61;
            long v68;
            long v76;
            long v79;
            long v88;
            long v90;
            long v96;
            long v97;
            long v99;
            long v100;
            long v102;
            int v104;
            int v106;
            long v116;
            long v123;
            long v125;
            long v126;
            long v128;
            int v133;
            int v136;
            int v138;
            int v142;
            long v143;
            long v155;
            long v156;
            long v158;
            long v167;
            int v169;
            int v173;
            long v174;
            int v175;
            int v181;
            long v182;
            long v184;
            int v188;
            long v189;
            int v194;
            long v201;
            long v207;
            long v209;
            long v216;
            long v221;
            long v231;
            long v233;
            long v239;
            long v241;
            long v245;
            long v249;
            long v253;
            long v258;
            long v260;
            long v267;
            long v272;
            long v282;
            long v284;
            long v290;
            long v292;
            long v296;
            long v300;
            long v304;
            long v309;
            long v311;
            long v318;
            long v323;
            long v333;
            long v335;
            long v341;
            long v343;
            long v347;
            long v351;
            long v355;
            long v360;
            long v362;
            long v369;
            long v374;
            long v384;
            long v386;
            long v392;
            long v394;
            long v398;
            long v402;
            long v406;
            long v411;
            long v413;
            long v420;
            long v425;
            long v435;
            long v437;
            long v443;
            long v445;
            long v449;
            long v453;
            long v457;
            long v462;
            long v464;
            long v471;
            long v476;
            long v486;
            long v488;
            long v494;
            long v496;
            long v500;
            long v504;
            long v508;
            long v522;
            long v523;
            long v524;
            long v525;
            long v526;
            long v533;
            long v538;
            long v539;
            long v540;
            long v541;
            long v542;
            int v566;
            Object[] v567 = new Object[2];
            Object[] v569 = new Object[6];
            Object[] v570 = new Object[10];
            Object[] v572 = new Object[80];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v523 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v523 == 0) {
            // goto LABEL_466;
        }
        v523 = v523.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Zu == 0) {
            // goto LABEL_4;
        }
        v523 = odd.Zu(v523);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BH.class == 0) {
            // goto LABEL_4;
        }
        if (BH.a == 0) {
            // goto LABEL_4;
        }
        BH.a = v523;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v13 = BH.a ^ 0x621E10A80B68;
        v523 = (int)(((BH.a ^ 0x621E10A80B68) >> 32) >>> 32);
        v523 = 34;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v523 = new Object[(int)v523];
        if (v523 == 0) {
            // goto LABEL_4;
        }
        if (BH.g == 0) {
            // goto LABEL_4;
        }
        BH.g = v523;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v523 = 34;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v523 = new String[(int)v523];
        if (v523 == 0) {
            // goto LABEL_4;
        }
        if (BH.i == 0) {
            // goto LABEL_4;
        }
        BH.i = v523;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BH.a == 0) {
            // goto LABEL_4;
        }
        BH.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v523 = 3;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v523 = new String[(int)v523];
        if (v523 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v525.m256i_i64[0] = v25;
        v525.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v525.m256i_i64[0] == 0) {
            // goto LABEL_466;
        }
        super.<init>(v525.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BH.class == 0) {
            // goto LABEL_4;
        }
        if (BH.e == 0) {
            // goto LABEL_4;
        }
        BH.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v525.m256i_i64[0] = v13;
        if (((int)(NativeSupport.raw(95974, v522))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v61[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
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
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v79 = env;
            NativeSupport.raw(a1, v76, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v76[1] = Long.TYPE;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v88 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v90 = new Object[3];
            v90[0] = v59;
            v90[1] = "G";
            v90[2] = v88;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v522 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v522 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v96 = NewGlobalRef(v522);
            v522 = sub_46EF4360ED20(a1, 95974, v96);
        }
        v31 = new Object[3];
        v31[0] = v523;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(95975, v542))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v97 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v542 = v97.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v542);
            v41 = sub_46EF4360ED20(a1, 95975, v99);
        }
        v523 = Cipher.getInstance(v41);
        v524 = (int)(((int)(v523 >>> 32)) >>> 32);
        v524 = 2;
        if (((int)(NativeSupport.raw(95977, v541))) != 0) {
        } else {
            __rdtsc();
            v100 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v541 = v100.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v102 = NewGlobalRef(v541);
            v46 = sub_46EF4360ED20(a1, 95977, v102);
        }
        v525.m256i_i64[0] = v46;
        v525.m256i_i64[0] = SecretKeyFactory.getInstance(v525);
        v525.m256i_i32[2] = 8;
        v50 = new byte[8];
        v525.m256i_i64[1] = v50;
        if (v50 != 0) {
            v525.m256i_i64[2] = v50;
            v525.m256i_i32[6] = 0;
            v526 = (int)(SHIBYTE(BH.a));
            if ((v525.m256i_i32[6] >= v50.length) || (v525.m256i_i32[6] < 0)) {
                // label LABEL_105:
                // goto LABEL_467;
            }
            NativeSupport.setByteArrayRegion(v50, v525.m256i_u32[6], 1, v526);
            while (1) {
                v525.m256i_i64[2] = v525.m256i_i64[1];
                v525.m256i_i32[6] = 1;
                v526 = (int)((byte)(((long)(v13 << 8)) >> 56));
                if (v525.m256i_i64[1] == 0) {
                    break;
                }
                v106 = v525.m256i_i64[1].length;
                if ((v525.m256i_i32[6] >= v106) || (v525.m256i_i32[6] < 0)) {
                    // goto LABEL_105;
                }
                NativeSupport.setByteArrayRegion(v525.m256i_i64[1], v525.m256i_u32[6], 1, v526);
                if (0 >= 0xFF) {
                    v566 = *v525.m256i_i8;
                    *v525.m256i_i8 = v566;
                } else {
                    v104 = 0 + 1;
                }
                v525.m256i_i32[4] = ++v55;
                v525.m256i_i32[6] = 8;
                if (8 == 64) {
                    v525.m256i_i64[2] = new DESKeySpec();
                    if (v525.m256i_i64[2] != 0) {
                        *(v525.m256i_u64[2]) = *(v525.m256i_u64[1]);
                        v525.m256i_i64[1] = v525.m256i_i64[3];
                        v525.m256i_i64[2] = v525.m256i_i64[3];
                        v525.m256i_i64[3] = v525.m256i_i64[2];
                        if (v525.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v525.m256i_u64[3]);
                        if (v525.m256i_i64[0] == 0) {
                            break;
                        }
                        v525.m256i_i64[0] = v525.m256i_i64[0].generateSecret(v525.m256i_u64[1]);
                        v116 = new IvParameterSpec();
                        v525.m256i_i64[1] = v116;
                        if (v116 != 0) {
                            v525.m256i_i64[2] = v116;
                            v525.m256i_i32[6] = 8;
                            v525.m256i_i64[3] = new byte[8];
                            if (v525.m256i_i64[3] != 0) {
                                if (v525.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v525.m256i_u64[3]);
                                if (v523 == 0) {
                                    break;
                                }
                                v523.init(v524);
                                v523 = 14;
                                v123 = new String[(int)v523];
                                if (v123 != 0) {
                                    v523 = 0;
                                    if (((int)(NativeSupport.raw(95980, v540))) != 0) {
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
                                        v126 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v540 = v126.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v128 = NewGlobalRef(v540);
                                        v125 = sub_46EF4360ED20(a1, 95980, v128);
                                    }
                                    v523 = sub_46EF4360F510(a1, v125);
                                    // label LABEL_135:
                                    v533 = v104;
                                    v142 = (-1) + 1;
                                    v524 = (-1) + 1;
                                    v143 = (int)(((int)(v524 >>> 32)) >>> 32);
                                    v525.m256i_i32[2] = 24;
                                    v143 = (24 + (-1)) + 1;
                                    v525.m256i_i64[0] = v143;
                                    if (v125 == 0) {
                                        break;
                                    }
                                    v523 = v125.substring(v524);
                                    while (1) {
                                        v533 = v523;
                                        v524 = -1;
                                        if (((int)(NativeSupport.raw(95993, v538))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v156 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v538 = v156.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v158 = NewGlobalRef(v538);
                                            v155 = sub_46EF4360ED20(a1, 95993, v158);
                                        }
                                        v525.m256i_i64[0] = v155;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v523 == 0) {
                                            // goto LABEL_466;
                                        }
                                        v524 = v523.getBytes(v525);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v525.m256i_i64[0] = v524;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v523 == 0) {
                                            // goto LABEL_466;
                                        }
                                        v524 = v523.doFinal(v525);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (BH.class == 0) {
                                            break;
                                        }
                                        if (BH.a == 0) {
                                            break;
                                        }
                                        v524 = BH.a(v524);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v524 == 0) {
                                            // goto LABEL_466;
                                        }
                                        v524 = v524.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (v533 >= 0xFF) {
                                            v167 = v524;
                                        } else {
                                            v169 = v533 + 1;
                                        }
                                        v525.m256i_i32[0] = 0;
                                        v525.m256i_i64[0] = v524;
                                        if (((int)v167) != 0) {
                                            if (v123 == 0) {
                                                // goto LABEL_466;
                                            }
                                            v123[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v523 = v142 + 24;
                                            v173 = v142 + 24;
                                            v524 = __PAIR64__((int)(v523 >>> 32), v533);
                                            if ((v142 + 24) < ((int)v533)) {
                                                v524 = v173;
                                                if (v125 == 0) {
                                                    // goto LABEL_466;
                                                }
                                                v523 = v125.charAt(v524);
                                                v194 = 0 + 1;
                                                v133 = v169 + 1;
                                                v136 = 0 + 1;
                                                if (v169 == 255) {
                                                }
                                                // goto LABEL_135;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(95983, v539))) != 0) {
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
                                                v182 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v539 = v182.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v184 = NewGlobalRef(v539);
                                                v174 = sub_46EF4360ED20(a1, 95983, v184);
                                            }
                                            v523 = sub_46EF4360F510(a1, v174);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v123 == 0) {
                                                // goto LABEL_466;
                                            }
                                            v123[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v523 = v142 + 24;
                                            v175 = v142 + 24;
                                            v524 = __PAIR64__((int)(v523 >>> 32), v533);
                                            if ((v142 + 24) >= ((int)v533)) {
                                                BH.b = v123;
                                                v201 = new ConcurrentHashMap();
                                                if (v201 != 0) {
                                                    if (v201 == 0) {
                                                        // goto LABEL_466;
                                                    }
                                                    super.<init>();
                                                    BH.c = v201;
                                                    v523 = 7491;
                                                    v525.m256i_i64[0] = v13;
                                                    v524 = BH.a ^ 0x4A091E87F7AD3448;
                                                    if (((int)(NativeSupport.raw(95984, v522))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v207 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v209 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v209[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v209[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v209[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v216 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v207.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v221 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v221[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v221[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v231 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v233 = new Object[3];
                                                        v233[0] = v207;
                                                        v233[1] = "u";
                                                        v233[2] = v231;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v239 = NewGlobalRef(v522);
                                                        v522 = sub_46EF4360ED20(a1, 95984, v239);
                                                    }
                                                    v241 = new Object[2];
                                                    v245 = Integer.valueOf();
                                                    v241[0] = v245;
                                                    v249 = Long.valueOf();
                                                    v241[1] = v249;
                                                    v253 = InternalUtil.invokeSpread();
                                                    BH.h = v253;
                                                    v523 = 7805;
                                                    v525.m256i_i64[0] = v13;
                                                    v524 = BH.a ^ 0x4CC776055E473773;
                                                    if (((int)(NativeSupport.raw(95985, v522))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v258 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v260 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v260[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v260[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v260[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v267 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v258.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v272 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v272[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v272[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v282 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v284 = new Object[3];
                                                        v284[0] = v258;
                                                        v284[1] = "u";
                                                        v284[2] = v282;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v290 = NewGlobalRef(v522);
                                                        v522 = sub_46EF4360ED20(a1, 95985, v290);
                                                    }
                                                    v292 = new Object[2];
                                                    v296 = Integer.valueOf();
                                                    v292[0] = v296;
                                                    v300 = Long.valueOf();
                                                    v292[1] = v300;
                                                    v304 = InternalUtil.invokeSpread();
                                                    BH.v = v304;
                                                    v523 = 18643;
                                                    v525.m256i_i64[0] = v13;
                                                    v524 = BH.a ^ 0x42F971A7FCE561DF;
                                                    if (((int)(NativeSupport.raw(95986, v522))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v309 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v311 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v311[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v311[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v311[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v318 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v309.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v323 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v323[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v323[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v333 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v335 = new Object[3];
                                                        v335[0] = v309;
                                                        v335[1] = "u";
                                                        v335[2] = v333;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v341 = NewGlobalRef(v522);
                                                        v522 = sub_46EF4360ED20(a1, 95986, v341);
                                                    }
                                                    v343 = new Object[2];
                                                    v347 = Integer.valueOf();
                                                    v343[0] = v347;
                                                    v351 = Long.valueOf();
                                                    v343[1] = v351;
                                                    v355 = InternalUtil.invokeSpread();
                                                    BH.Z = v355;
                                                    v523 = 10743;
                                                    v525.m256i_i64[0] = v13;
                                                    v524 = BH.a ^ 0x4AD33CA8A8DD80F5;
                                                    if (((int)(NativeSupport.raw(95988, v522))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v360 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v362 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v362[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v362[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v362[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v369 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v360.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v374 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v374[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v374[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v384 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v386 = new Object[3];
                                                        v386[0] = v360;
                                                        v386[1] = "u";
                                                        v386[2] = v384;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v392 = NewGlobalRef(v522);
                                                        v522 = sub_46EF4360ED20(a1, 95988, v392);
                                                    }
                                                    v394 = new Object[2];
                                                    v398 = Integer.valueOf();
                                                    v394[0] = v398;
                                                    v402 = Long.valueOf();
                                                    v394[1] = v402;
                                                    v406 = InternalUtil.invokeSpread();
                                                    BH.U = v406;
                                                    v523 = 28867;
                                                    v525.m256i_i64[0] = v13;
                                                    v524 = BH.a ^ 0x309C608F7D60D9C5;
                                                    if (((int)(NativeSupport.raw(95989, v522))) == 0) {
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
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v413 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v413[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v413[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v413[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v420 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v411.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v425 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v425[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v425[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v435 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v437 = new Object[3];
                                                        v437[0] = v411;
                                                        v437[1] = "u";
                                                        v437[2] = v435;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v443 = NewGlobalRef(v522);
                                                        v522 = sub_46EF4360ED20(a1, 95989, v443);
                                                    }
                                                    v445 = new Object[2];
                                                    v449 = Integer.valueOf();
                                                    v445[0] = v449;
                                                    v453 = Long.valueOf();
                                                    v445[1] = v453;
                                                    v457 = InternalUtil.invokeSpread();
                                                    BH.G = v457;
                                                    v523 = 16342;
                                                    v525.m256i_i64[0] = v13;
                                                    v524 = BH.a ^ 0x7E347BF6394816D5;
                                                    if (((int)(NativeSupport.raw(95991, v522))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v462 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v464 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v464[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v464[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v464[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v471 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v462.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v476 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v476[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v476[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v486 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v488 = new Object[3];
                                                        v488[0] = v462;
                                                        v488[1] = "u";
                                                        v488[2] = v486;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v522 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v494 = NewGlobalRef(v522);
                                                        v522 = sub_46EF4360ED20(a1, 95991, v494);
                                                    }
                                                    v496 = new Object[2];
                                                    v500 = Integer.valueOf();
                                                    v496[0] = v500;
                                                    v504 = Long.valueOf();
                                                    v496[1] = v504;
                                                    v508 = InternalUtil.invokeSpread();
                                                    BH.q = v508;
                                                }
                                                // goto LABEL_4;
                                            }
                                            v524 = v175;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v125 == 0) {
                                                // goto LABEL_466;
                                            }
                                            v523 = v125.charAt(v524);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v169 == 255) {
                                            } else {
                                                v181 = v169 + 1;
                                            }
                                        }
                                        v533 = v181;
                                        v188 = v508 + 1;
                                        v524 = v188;
                                        v189 = (int)(((int)(v524 >>> 32)) >>> 32);
                                        v525.m256i_i32[2] = v523;
                                        v189 = v523 + v188;
                                        v525.m256i_i64[0] = v189;
                                        if (v125 == 0) {
                                            // goto LABEL_466;
                                        }
                                        v523 = v125.substring(v524);
                                        v138 = 0 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_466:
            // label LABEL_467:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
