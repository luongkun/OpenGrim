package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hi  (readable: AutoTrap)
// module: Auto Trap
public class hi extends hS {

    private bZ _c; // La/bZ;
    private ri _9; // La/ri;
    private ri s; // La/ri;
    private ri _m; // La/ri;
    private bA _J; // La/bA;
    private AQ _w; // La/AQ;
    private bA _D; // La/bA;
    private bu _T; // La/bu;
    private rR _N; // La/rR;
    private rR _L; // La/rR;
    private bZ _0; // La/bZ;
    private ri _v; // La/ri;
    private ri _4; // La/ri;
    private bN _i; // La/bN;
    private Predicate _t; // Ljava/util/function/Predicate;
    private Predicate _j; // Ljava/util/function/Predicate;
    private Comparator n; // Ljava/util/Comparator;
    private static long cb; // J
    private static long[] db; // [J
    private static ConcurrentMap ib; // Ljava/util/concurrent/ConcurrentMap;
    private static Map nb; // Ljava/util/Map;
    private static Object[] ob; // [Ljava/lang/Object;
    private static String[] pb; // [Ljava/lang/String;

    public hi() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a09a6f0  (()La/Priority;)
    // lift confidence: high
    protected Priority Q() {
            long v6;
            long v11;
            long v12;
            long v17;
            long v19;
            long v26;
            long v31;
            long v39;
            long v41;
            long v47;
            Object[] v50 = new Object[10];

        if (((int)(NativeSupport.raw(38880, stack))) == 0) {
            v17 = Object.lookup();
            return null;
            v19 = new Class[3];
            v19[0] = MethodHandles.Lookup.class;
            v19[1] = String.class;
            v19[2] = MethodType.class;
            v26 = MethodType.methodType();
            return null;
            v31 = new Class[2];
            v31[0] = Long.TYPE;
            v31[1] = Long.TYPE;
            v39 = MethodType.methodType();
            v41 = new Object[3];
            v41[0] = v17;
            v41[1] = "\u00f8";
            v41[2] = v39;
            v47 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a09aff0  (()Z)
    // lift confidence: medium
    protected boolean V() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v42;
            long v45;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(38884, v66))) == 0) {
            v25 = Object.lookup();
            return false;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return false;
            v25.findStatic();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v25;
            v56[1] = "\u00dc";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 38884, v62);
        }
        v11 = new Object[3];
        v11[0] = self._4;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.booleanValue();
    }

    // native EA: 0x46ef3a09bac0  (()Z)
    // lift confidence: low
    protected boolean v() {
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
        if (hi.class == 0) {
            // label LABEL_8:
            v7 = NativeSupport.exceptionOccurred();
            // goto LABEL_10;
        }
        v5 = env;
        NativeSupport.raw(a1, self, self.p);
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
        v17 = hi.a(v7);
        if (v17 != 0) {
            v14 = env;
            // label LABEL_19:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef3a09bd20  (()Z)
    // lift confidence: low
    protected boolean D() {
            long v7;
            long v10;
            long v11;
            long v17;
            long v18;
            long v22;
            long v33;
            long v34;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v50;
            long v53;
            long v55;
            long v62;
            long v67;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v95;
            long v97;
            long v101;
            long v107;
            long v110;
            long v112;
            long v118;
            long v123;
            long v126;
            Object[] v128 = new Object[10];

        v7 = hi.cb ^ 0x5FC32096D4D3;
        if (hi.class == 0) {
            // goto LABEL_39;
        }
        if (self.j == 0) {
            // goto LABEL_39;
        }
        if (self == 0) {
            // label LABEL_36:
            // goto LABEL_37;
        }
        v126 = self.j();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (((int)(NativeSupport.raw(38892, stack))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_39;
            }
            if (lookup == 0) {
                // goto LABEL_39;
            }
            v86 = Object.lookup();
            // goto LABEL_39;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v88 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v88, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v88, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_39;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            // goto LABEL_39;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_39;
            }
            v97 = env;
            if (self.findStatic == 0) {
                v34 = NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            v123 = NativeSupport.raw(a1, "f");
            // goto LABEL_39;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v101 = NativeSupport.raw(a1, 2, Class.class, 0, v123, v95);
            if (Long.class == 0) {
                // goto LABEL_39;
            }
            v33 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_124;
            }
            v107 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v101[0] = v107;
            v101[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_39;
            }
            v110 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v10 = env;
            if (Object.class == 0) {
                // label LABEL_113:
                v34 = NativeSupport.raw(a1);
                // goto LABEL_40;
            }
            v112 = NativeSupport.raw(a1, 3, Object.class, 0, v101);
            v112[0] = v86;
            v112[1] = "\u00f8";
            v112[2] = v110;
            if (InternalUtil.class == 0) {
                // goto LABEL_39;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_39;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_39;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v118 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_113;
        }
        v11 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_39;
        }
        if (Long.class == 0) {
            // goto LABEL_39;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_39;
        }
        v17 = Long.valueOf();
        v11[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        v18 = Long.valueOf();
        v11[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_39;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_39;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_39;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (eC.class == 0) {
            // goto LABEL_39;
        }
        if (self.L == 0) {
            // goto LABEL_39;
        }
        if (v126 == 0) {
            // goto LABEL_36;
        }
        v126 = v126.L(v22);
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (self.N == 0) {
            // goto LABEL_39;
        }
        if (v126 == 0) {
            // goto LABEL_36;
        }
        v126 = v126.N();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (CEs.class == 0) {
            // goto LABEL_39;
        }
        if ((v126 instanceof CEs) == 0) {
            // label LABEL_37:
            v33 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_39;
            // goto LABEL_124;
        }
        // goto LABEL_30;
        v33 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        // label LABEL_30:
        if (hi.class == 0) {
            // goto LABEL_39;
        }
        if (self.p == 0) {
            // goto LABEL_39;
        }
        self.p = v126;
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        // goto LABEL_34;
        v33 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_34:
        return false;
        // label LABEL_39:
        v34 = NativeSupport.exceptionOccurred();
        // goto LABEL_40;
        // label LABEL_124:
        v34 = NativeSupport.raw(a1);
        // label LABEL_40:
        v37 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_55;
        }
        if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
            // label LABEL_55:
            v50 = env;
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(38896, stack))) == 0) {
            v53 = Object.lookup();
            return false;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            return false;
            v53.findStatic();
            return false;
            v67 = new Class[3];
            v67[0] = Object.class;
            v67[1] = Long.TYPE;
            v67[2] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "\u00ba";
            v78[2] = v76;
            v84 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v39 = new Object[3];
        v39[0] = v34;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        if (v49 != 0) {
            v50 = env;
            // label LABEL_56:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef3a09d360  (()Z)
    // lift confidence: medium
    protected boolean E() {
        return false;
    }

    // native EA: 0x46ef3a09d370  ((La/Pg;)Z)
    // lift confidence: low
    protected boolean W(Pg arg0) {
            long v10;
            long v12;
            long v18;
            long v19;
            long v23;
            long v28;
            long v33;
            long v34;
            long v38;
            long v41;
            long v44;
            long v52;
            long v60;
            long v66;
            long v69;
            long v71;
            long v77;
            long v82;
            long v83;
            long v84;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            byte v104;
            long v106;
            long v107;
            long v109;
            long v111;
            long v118;
            long v126;
            long v136;
            long v138;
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
            long v174;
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
            boolean v223;
            long v226;
            long v228;
            long v231;
            long v237;
            long v240;
            long v246;
            long v247;
            Object[] v248 = new Object[4];

        v10 = hi.cb ^ 0x13014CF87742;
        if (((int)(NativeSupport.raw(38895, v246))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v41.findStatic();
            v60 = new Class[2];
            v66 = GetStaticObjectField(Long.class);
            v60[0] = v66;
            v60[1] = Long.TYPE;
            v69 = MethodType.methodType();
            v71 = new Object[3];
            v71[0] = v41;
            v71[1] = "\u00ba";
            v71[2] = v69;
            v246 = InternalUtil.invokeMethodHandle();
            v246 = InternalUtil.spreadOf();
            v77 = NewGlobalRef(v246);
            v246 = sub_46EF4360ED20(a1, 38895, v77);
        }
        v12 = new Object[2];
        v18 = Long.valueOf();
        v12[0] = v18;
        v19 = Long.valueOf();
        v12[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v247 = v23.intValue();
        if (v247 != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_68;
        }
        // goto LABEL_68;
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        v82 = env;
        if (Long.valueOf == 0) {
            v84 = NativeSupport.raw(a1);
            // goto LABEL_69;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v83 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hi.cb ^ 0x75DDC037E47F[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (hi.class == 0) {
            // goto LABEL_68;
        }
        if (self.p == 0) {
            // goto LABEL_68;
        }
        if (self == 0) {
            v226 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_68;
            v84 = NativeSupport.raw(a1);
            // label LABEL_69:
            v87 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                    v104 = v84 instanceof Pl;
                    // label LABEL_147:
                    if (v104 != 0) {
                        // label LABEL_149:
                        if (((int)(NativeSupport.raw(38899, v246))) == 0) {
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
                            v215[1] = "\u00ba";
                            v215[2] = v213;
                            v246 = InternalUtil.invokeMethodHandle();
                            v246 = InternalUtil.spreadOf();
                            v221 = NewGlobalRef(v246);
                            v246 = sub_46EF4360ED20(a1, 38899, v221);
                        }
                        v176 = new Object[3];
                        v176[0] = v84;
                        v181 = Long.valueOf();
                        v176[1] = v181;
                        v182 = Long.valueOf();
                        v176[2] = v182;
                        v186 = InternalUtil.invokeSpread();
                        if (v186 == 0) {
                            return false;
                        }
                        v187 = env;
                        // label LABEL_191:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_190:
                    v187 = env;
                    // goto LABEL_191;
                }
                if (((int)(NativeSupport.raw(38897, v246))) != 0) {
                    // label LABEL_72:
                    v90 = env;
                    v91 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v91[0] = v84;
                    v97 = Long.valueOf();
                    v91[1] = v97;
                    v98 = Long.valueOf();
                    v91[2] = v98;
                    v102 = InternalUtil.invokeSpread();
                    if (v102 == 0) {
                        // goto LABEL_205;
                    }
                    Throw();
                    // label LABEL_94:
                    v107 = NativeSupport.exceptionOccurred();
                    // label LABEL_145:
                    v174 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_190;
                    }
                    v104 = NativeSupport.raw(a1, v107, Pl.class);
                    // goto LABEL_147;
                    // label LABEL_144:
                    v107 = NativeSupport.raw(a1);
                    // goto LABEL_145;
                }
                if (Object.class == 0) {
                    // goto LABEL_94;
                }
                if (lookup == 0) {
                    // goto LABEL_94;
                }
                v106 = Object.lookup();
                // goto LABEL_94;
                v90 = env;
                if (Class.class == 0) {
                    // goto LABEL_144;
                }
                v146 = NativeSupport.raw(a1, 3, Class.class, 0);
                v90 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
                v90 = env;
                if (String.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v146, 1, String.class);
                v90 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, v146, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_94;
                }
                v153 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                // goto LABEL_94;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_94;
                }
                v155 = env;
                if (self.findStatic == 0) {
                    v107 = NativeSupport.raw(a1);
                    // goto LABEL_145;
                }
                v240 = NativeSupport.raw(a1, "f");
                v106.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                v160 = env;
                v161 = NativeSupport.raw(a1, 3, Class.class, 0, v240, v153, MethodHandles.Lookup.class, v246);
                v160 = env;
                NativeSupport.raw(a1, v161, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_143;
                }
                v166 = env;
                if (Long.TYPE == 0) {
                    v172 = NativeSupport.raw(a1);
                    // goto LABEL_221;
                }
                v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v161[1] = v168;
                v161[2] = Long.TYPE;
                // label LABEL_143:
                // label LABEL_221:
                if ((v172 instanceof Pl) == 0) {
                    v187 = env;
                    // goto LABEL_191;
                }
                // goto LABEL_149;
                v160 = env;
                v231 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
                v231[0] = v106;
                v231[1] = "\u00ba";
                v231[2] = v171;
                v246 = InternalUtil.invokeMethodHandle();
                v246 = InternalUtil.spreadOf();
                v237 = NewGlobalRef(v246);
                v246 = sub_46EF4360ED20(a1, 38897, v237);
                // goto LABEL_72;
                // goto LABEL_143;
                v172 = NativeSupport.raw(a1);
                // goto LABEL_221;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_190;
        }
        v247 = v172.p(0x5E0AC7A3D7E42373);
        if (NativeSupport.hasException()) {
            // label LABEL_68:
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_69;
        }
        v223 = ((int)v247) == 0;
        if (!v223) {
            v247 = self.n(hi.cb ^ 0x502C9CFD28B8, arg0);
            return false;
            // goto LABEL_94;
            // label LABEL_205:
            v228 = env;
            if (NullPointerException.class == 0) {
                v107 = NativeSupport.raw(a1);
                // goto LABEL_145;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_94;
            // goto LABEL_94;
        }
        // label LABEL_18:
        if (((int)(NativeSupport.raw(38900, v246))) == 0) {
            v109 = Object.lookup();
            return false;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v118 = MethodType.methodType();
            return false;
            v109.findStatic();
            v126 = new Class[4];
            v126[0] = Object.class;
            v126[1] = Object.class;
            v126[2] = Long.TYPE;
            v126[3] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v109;
            v138[1] = "\u00dc";
            v138[2] = v136;
            v246 = InternalUtil.invokeMethodHandle();
            v246 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v246);
            v246 = sub_46EF4360ED20(a1, 38900, v144);
        }
        v28 = new Object[4];
        v28[0] = v247._J;
        v28[1] = arg0;
        v33 = Long.valueOf();
        v28[2] = v33;
        v34 = Long.valueOf();
        v28[3] = v34;
        v38 = InternalUtil.invokeSpread();
        v247 = (int)(v38.booleanValue());
    }

    // native EA: 0x46ef3a09ffd0  (()La/C01;)
    // lift confidence: low
    protected C01 D() {
            long v8;
            long v9;
            long v14;
            long v15;
            long v16;
            long v18;
            long v19;
            boolean v21;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v37;
            long v41;
            long v42;
            long v44;
            long v46;
            long v48;
            long v53;
            long v54;
            long v58;
            long v59;
            long v62;
            long v64;
            long v71;
            long v76;
            long v85;
            long v87;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v111;
            long v115;
            long v117;
            long v122;
            long v123;
            long v127;
            long v131;
            long v132;
            long v135;
            long v137;
            long v144;
            long v149;
            long v155;
            long v158;
            long v160;
            long v166;
            long v168;
            long v175;
            long v177;
            long v181;
            long v185;
            long v188;
            long v191;
            long v193;
            long v199;
            long v202;
            long v208;
            long v220;
            long v224;
            long v227;
            long v232;
            long v234;
            long v240;
            long v241;
            long v245;
            long v248;
            long v254;
            long v266;
            long v269;
            long v271;
            long v273;
            long v275;
            long v278;
            long v281;
            long v289;
            long v293;
            long v295;
            long v301;
            long v307;
            long v309;
            long v311;
            long v318;
            long v323;
            long v330;
            long v333;
            long v335;
            long v341;
            long v343;
            long v345;
            long v352;
            long v357;
            long v365;
            long v368;
            long v370;
            long v374;
            long v375;
            long v380;
            long v383;
            long v391;
            long v397;
            long v401;
            long v403;
            long v407;
            long v413;
            long v420;
            long v422;
            long v424;
            long v426;
            long v430;
            long v435;
            long v436;
            Object[] v437 = new Object[4];
            long v439;
            long v440;

        v8 = hi.cb ^ 0x11077F9D0EBF;
        v9 = hi.cb ^ 0x75DDC037E47F;
        if (Object.class == 0) {
            // goto LABEL_42;
        }
        // goto LABEL_42;
        if (Long.class == 0) {
            // goto LABEL_42;
        }
        if (Long.class == 0) {
            // goto LABEL_42;
        }
        v14 = env;
        if (Long.valueOf == 0) {
            v19 = NativeSupport.raw(a1);
            // goto LABEL_43;
        }
        if ((NativeSupport.hasException()) || (, v15 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , v9[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_12:
            v18 = env;
            if ((NativeSupport.raw(a1, v16, Pl.class)) == 0) {
                // goto LABEL_365;
            }
            // goto LABEL_45;
            // goto LABEL_364;
        }
        if (hi.class == 0) {
            // goto LABEL_42;
        }
        if (self.p == 0) {
            // goto LABEL_42;
        }
        if (self == 0) {
            v44 = env;
            if (NullPointerException.class == 0) {
                v19 = NativeSupport.raw(a1);
                // label LABEL_43:
                v46 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v19, Pl.class)) != 0) {
                        // label LABEL_45:
                        // label LABEL_46:
                        if (((int)(NativeSupport.raw(38907, v435))) == 0) {
                            v62 = Object.lookup();
                            return null;
                            v64 = new Class[3];
                            v64[0] = MethodHandles.Lookup.class;
                            v64[1] = String.class;
                            v64[2] = MethodType.class;
                            v71 = MethodType.methodType();
                            return null;
                            v62.findStatic();
                            return null;
                            v76 = new Class[3];
                            v76[0] = Object.class;
                            v76[1] = Long.TYPE;
                            v76[2] = Long.TYPE;
                            v85 = MethodType.methodType();
                            v87 = new Object[3];
                            v87[0] = v62;
                            v87[1] = "\u00ba";
                            v87[2] = v85;
                            v435 = InternalUtil.invokeMethodHandle();
                            v435 = InternalUtil.spreadOf();
                            v93 = NewGlobalRef(v435);
                            v435 = sub_46EF4360ED20(a1, 38907, v93);
                        }
                        v48 = new Object[3];
                        v48[0] = v19;
                        v53 = Long.valueOf();
                        v48[1] = v53;
                        v54 = Long.valueOf();
                        v48[2] = v54;
                        v58 = InternalUtil.invokeSpread();
                        if (v58 != 0) {
                            v59 = env;
                            // label LABEL_60:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_161:
                        return null;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v59 = env;
                // goto LABEL_60;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_42:
            v19 = NativeSupport.exceptionOccurred();
            // goto LABEL_43;
        }
        v436 = v58.p(0x27F7C5A5E4815A8E);
        if (NativeSupport.hasException()) {
            // goto LABEL_12;
        }
        v21 = ((int)v436) == 0;
        if (!v21) {
            if (((int)(NativeSupport.raw(38898, v435))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_131;
                }
                if (lookup == 0) {
                    // goto LABEL_131;
                }
                v131 = Object.lookup();
                // goto LABEL_131;
                v23 = env;
                if (Class.class == 0) {
                    // goto LABEL_360;
                }
                v168 = NativeSupport.raw(a1, 3, Class.class, 0);
                v23 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
                v23 = env;
                if (String.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v168, 1, String.class);
                v23 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v168, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_131;
                }
                v175 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_131;
                }
                // goto LABEL_131;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_131;
                }
                v177 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_208;
                }
                v420 = NativeSupport.raw(a1, "f");
                v440 = v131.findStatic();
                // goto LABEL_131;
                v23 = env;
                if (Class.class == 0) {
                    // goto LABEL_360;
                }
                v181 = NativeSupport.raw(a1, 2, Class.class, 0, v420, v175);
                if (Long.class == 0) {
                    // goto LABEL_131;
                }
                v185 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_368;
                }
                v188 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v181[0] = v188;
                v181[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_131;
                }
                v191 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_131;
                }
                v23 = env;
                if (Object.class == 0) {
                    // goto LABEL_360;
                }
                v193 = NativeSupport.raw(a1, 3, Object.class, 0, v181);
                v193[0] = v131;
                v193[1] = "\u00ba";
                v193[2] = v191;
                if (InternalUtil.class == 0) {
                    // goto LABEL_131;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_131;
                }
                v435 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_131;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_131;
                }
                v435 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_131;
                }
                v199 = NewGlobalRef(v435);
                v435 = sub_46EF4360ED20(a1, 38898, v199);
            }
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_360;
            }
            v24 = NativeSupport.raw(a1, 2, Object.class, 0);
            v30 = Long.valueOf();
            v24[0] = v30;
            v31 = Long.valueOf();
            v24[1] = v31;
            v35 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38901, v435))) != 0) {
                // label LABEL_34:
                v23 = env;
                if (Object.class == 0) {
                    // goto LABEL_360;
                }
                v37 = NativeSupport.raw(a1, 2, Object.class, 0, v24);
                v37[0] = self;
                if (Long.class == 0) {
                    // goto LABEL_39;
                }
                if (Long.class == 0) {
                    // goto LABEL_39;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_39;
                }
                v41 = Long.valueOf();
                v37[1] = v41;
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_39;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_39;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_39;
                }
                v232 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                if (((int)(NativeSupport.raw(38905, v435))) != 0) {
                    // goto LABEL_215;
                }
                if (Object.class == 0) {
                    // goto LABEL_39;
                }
                if (lookup == 0) {
                    // goto LABEL_39;
                }
                v309 = Object.lookup();
                // goto LABEL_39;
                v23 = env;
                if (Class.class == 0) {
                    // goto LABEL_360;
                }
                v311 = NativeSupport.raw(a1, 3, Class.class, 0);
                v23 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v311, 0, MethodHandles.Lookup.class);
                v23 = env;
                if (String.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v311, 1, String.class);
                v23 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v311, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_39;
                }
                v318 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                // goto LABEL_39;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_39;
                }
                v177 = env;
                v424 = NativeSupport.raw(a1, "f");
                v309.findStatic();
                // goto LABEL_39;
                v23 = env;
                if (Class.class == 0) {
                    // goto LABEL_360;
                }
                v323 = NativeSupport.raw(a1, 4, Class.class, 0, v424, v318);
                v23 = env;
                if (Object.class == 0) {
                    // goto LABEL_360;
                }
                NativeSupport.raw(a1, v323, 0, Object.class);
                v323[1] = Object.class;
                v185 = env;
                v330 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v323[2] = v330;
                v323[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_39;
                }
                v333 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                v23 = env;
                if (Object.class == 0) {
                    // goto LABEL_360;
                }
                v335 = NativeSupport.raw(a1, 3, Object.class, 0, v323);
                v335[0] = v309;
                v335[1] = "\u00dc";
                v335[2] = v333;
                if (InternalUtil.class == 0) {
                    // goto LABEL_39;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_39;
                }
                v435 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_39;
                }
                v435 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                v341 = NewGlobalRef(v435);
                v435 = sub_46EF4360ED20(a1, 38905, v341);
                // label LABEL_215:
                v23 = env;
                v234 = NativeSupport.raw(a1, 4, Object.class, 0, v37);
                v234[0] = v35;
                v234[1] = v232;
                if (Long.class == 0) {
                    // goto LABEL_39;
                }
                if (Long.class == 0) {
                    // goto LABEL_39;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_39;
                }
                v240 = Long.valueOf();
                v234[2] = v240;
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                v241 = Long.valueOf();
                v234[3] = v241;
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_39;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_39;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_39;
                }
                v245 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_39;
                }
                if (C01.class == 0) {
                    // goto LABEL_39;
                }
                if ((v245 instanceof C01) != 0) {
                    return null;
                }
                v185 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_39;
                // goto LABEL_368;
                // label LABEL_360:
                v42 = NativeSupport.raw(a1);
                // goto LABEL_361;
                // label LABEL_368:
                v42 = NativeSupport.raw(a1);
                // label LABEL_361:
                v18 = env;
                if ((NativeSupport.raw(a1, v42, Pl.class)) != 0) {
                    // goto LABEL_46;
                }
                // label LABEL_365:
                Throw(v42);
                return null;
                // label LABEL_364:
                NativeSupport.raw(a1);
                // goto LABEL_365;
                // label LABEL_39:
                v42 = NativeSupport.exceptionOccurred();
                // goto LABEL_361;
                // label LABEL_208:
                v42 = NativeSupport.raw(a1);
                // goto LABEL_361;
            }
            v202 = Object.lookup();
            v185 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v208 = NativeSupport.raw(a1, 1, Class.class, 0);
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v208, 0, Object.class);
            v440 = MethodType.methodType();
            v132 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_132;
            }
            v439 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v220 = NativeSupport.raw(a1, 2, Class.class, 0);
            v185 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_368;
            }
            v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v220[0] = v224;
            v23 = env;
            if (Pg.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v220, 1, Pg.class);
            v227 = MethodType.methodType();
            v177 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_208;
            }
            v430 = NativeSupport.raw(a1, "n");
            v375 = MethodHandleNatives.linkMethodHandleConstant();
            v185 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_368;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v380 = NativeSupport.raw(a1, 1, Class.class, 0);
            v380[0] = Pg.class;
            v439 = MethodType.methodType();
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v383 = NativeSupport.raw(a1, 6, Class.class, 0, v380, hi.class, v430, v227);
            v23 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v383, 0, MethodHandles.Lookup.class);
            v23 = env;
            if (String.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v383, 1, String.class);
            v23 = env;
            if (MethodType.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v383, 2, MethodType.class);
            v383[3] = MethodType.class;
            v23 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v383, 4, MethodHandle.class);
            v23 = env;
            if (MethodType.class == 0) {
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, v383, 5, MethodType.class);
            v391 = MethodType.methodType();
            v177 = env;
            if (self.findStatic == 0) {
                // goto LABEL_208;
            }
            v426 = NativeSupport.raw(a1, "metafactory");
            v202.findStatic();
            // goto LABEL_39;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_360;
            }
            v397 = NativeSupport.raw(a1, 2, Class.class, 0, v426, v391);
            v397[0] = hi.class;
            if (Long.class == 0) {
                // goto LABEL_39;
            }
            v185 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_368;
            }
            v401 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v397[1] = v401;
            if (MethodType.class == 0) {
                // goto LABEL_39;
            }
            v403 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_360;
            }
            v407 = NativeSupport.raw(a1, 6, Object.class, 0, v397);
            v407[0] = v202;
            v407[1] = "test";
            v407[2] = v403;
            v407[3] = v440;
            v407[4] = v375;
            v407[5] = v439;
            if (InternalUtil.class == 0) {
                // goto LABEL_39;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_39;
            }
            v435 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_39;
            }
            v435 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            v413 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 38901, v413);
            // goto LABEL_34;
            // label LABEL_131:
            v132 = env;
            // label LABEL_132:
            v42 = NativeSupport.raw(a1);
            // goto LABEL_361;
        }
        if (((int)(NativeSupport.raw(38909, v435))) == 0) {
            v135 = Object.lookup();
            return null;
            v137 = new Class[3];
            v137[0] = MethodHandles.Lookup.class;
            v137[1] = String.class;
            v137[2] = MethodType.class;
            v144 = MethodType.methodType();
            return null;
            v440 = v135.findStatic();
            return null;
            v149 = new Class[2];
            v155 = GetStaticObjectField(Long.class);
            v149[0] = v155;
            v149[1] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v135;
            v160[1] = "\u00ba";
            v160[2] = v158;
            v435 = InternalUtil.invokeMethodHandle();
            v435 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 38909, v166);
        }
        v95 = new Object[2];
        v100 = Long.valueOf();
        v95[0] = v100;
        v101 = Long.valueOf();
        v95[1] = v101;
        v105 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(38913, v435))) == 0) {
            v248 = Object.lookup();
            v254 = new Class[1];
            v254[0] = Object.class;
            v440 = MethodType.methodType();
            v266 = new Class[1];
            v269 = env;
            NativeSupport.raw(a1, v266, 0);
            v422 = (int)(((int)(v266 >>> 32)) >>> 32);
            v271 = MethodType.methodType();
            return null;
            v422 = 5;
            v273 = MethodHandleNatives.linkMethodHandleConstant();
            v275 = new Class[1];
            v275[0] = Pg.class;
            v439 = MethodType.methodType();
            return null;
            v278 = new Class[6];
            v281 = env;
            NativeSupport.raw(a1, v278, 0, MethodHandles.Lookup.class);
            v278[1] = String.class;
            v278[2] = MethodType.class;
            v278[3] = MethodType.class;
            v278[4] = MethodHandle.class;
            v278[5] = MethodType.class;
            v289 = MethodType.methodType();
            return null;
            v248.findStatic();
            return null;
            v293 = new Class[1];
            v293[0] = bA.class;
            v295 = MethodType.methodType();
            v301 = new Object[6];
            v301[0] = v248;
            v301[1] = "test";
            v301[2] = v295;
            v301[3] = v440;
            v301[4] = v273;
            v301[5] = v439;
            v435 = InternalUtil.invokeMethodHandle();
            v435 = InternalUtil.spreadOf();
            v307 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 38913, v307);
        }
        v111 = new Object[1];
        v111[0] = self._J;
        v115 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(38914, v435))) == 0) {
            v343 = Object.lookup();
            return null;
            v345 = new Class[3];
            v345[0] = MethodHandles.Lookup.class;
            v345[1] = String.class;
            v345[2] = MethodType.class;
            v352 = MethodType.methodType();
            return null;
            v343.findStatic();
            return null;
            v357 = new Class[4];
            v357[0] = Object.class;
            v357[1] = Object.class;
            v365 = GetStaticObjectField(Long.class);
            v357[2] = v365;
            v357[3] = Long.TYPE;
            v368 = MethodType.methodType();
            v370 = new Object[3];
            v370[0] = v343;
            v370[1] = "\u00dc";
            v370[2] = v368;
            v435 = InternalUtil.invokeMethodHandle();
            v435 = InternalUtil.spreadOf();
            v374 = NewGlobalRef(v435);
            v435 = sub_46EF4360ED20(a1, 38914, v374);
        }
        v117 = new Object[4];
        v117[0] = v105;
        v117[1] = v115;
        v122 = Long.valueOf();
        v117[2] = v122;
        v123 = Long.valueOf();
        v117[3] = v123;
        v127 = InternalUtil.invokeSpread();
        if ((v127 instanceof C01) != 0) {
            return null;
        }
        // goto LABEL_161;
    }

    // native EA: 0x46ef3a0a4c10  ((La/F_;)Z)
    // lift confidence: low
    protected boolean i(F_ arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, PopLocalFrame, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, GetObjectField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck
        return (env != 0);
    }

    protected mK Z(F_ arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3a0b62b0  ((La/F_;)Z)
    // lift confidence: low
    protected boolean o(F_ arg0) {
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v45;
            long v46;
            long v50;
            long v54;
            long v58;
            long v61;
            long v64;
            long v70;
            long v76;
            long v79;
            long v87;
            long v89;
            long v95;
            long v98;
            long v101;
            long v106;
            long v109;
            long v112;
            long v120;
            long v122;
            long v126;
            long v129;
            long v132;
            long v137;
            long v140;
            long v143;
            long v152;
            long v154;
            long v158;
            long v162;
            long v165;
            long v170;
            long v173;
            long v176;
            long v189;
            long v191;
            long v195;
            long v200;
            long v201;
            long v205;
            long v208;
            long v210;
            long v216;
            long v222;
            long v232;
            long v234;
            long v240;
            long v244;
            long v249;
            long v250;
            long v255;
            long v257;
            long v263;
            long v267;
            long v277;
            long v279;
            long v283;
            long v287;
            long v292;
            long v293;
            long v299;
            long v301;
            long v308;
            long v312;
            long v321;
            long v323;
            long v329;
            long v332;
            long v337;
            long v338;
            long v342;
            long v344;
            long v351;
            long v356;
            long v366;
            long v368;
            long v372;
            long v376;
            long v381;
            long v382;
            long v386;
            long v388;
            long v395;
            long v403;
            long v412;
            long v414;
            long v418;
            long v421;
            long v426;
            long v427;
            long v431;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;

        if (((int)(NativeSupport.raw(38917, v453))) == 0) {
            v61 = Object.lookup();
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v70 = MethodType.methodType();
            v61.findStatic();
            return false;
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, Object.class);
            v76[1] = Long.TYPE;
            v76[2] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v61;
            v89[1] = "\u00dc";
            v89[2] = v87;
            v453 = InternalUtil.invokeMethodHandle();
            v453 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v453);
            v453 = sub_46EF4360ED20(a1, 38917, v95);
        }
        v13 = new Object[3];
        v13[0] = self.S;
        v18 = Long.valueOf();
        v13[1] = v18;
        v19 = Long.valueOf();
        v13[2] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(38919, v453))) == 0) {
            v454 = Object.lookup();
            return false;
            v98 = new Class[3];
            v101 = env;
            NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
            v98[1] = String.class;
            v98[2] = MethodType.class;
            v106 = MethodType.methodType();
            return false;
            v456 = v454.findStatic();
            return false;
            v109 = new Class[3];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, Object.class);
            v109[1] = Long.TYPE;
            v109[2] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v454;
            v122[1] = "\u00ba";
            v122[2] = v120;
            v453 = InternalUtil.invokeMethodHandle();
            v453 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v453);
            v453 = sub_46EF4360ED20(a1, 38919, v126);
        }
        v26 = new Object[3];
        v26[0] = v23;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(38920, v453))) == 0) {
            v454 = Object.lookup();
            return false;
            v129 = new Class[3];
            v132 = env;
            NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v137 = MethodType.methodType();
            return false;
            v456 = v454.findStatic();
            v140 = new Class[4];
            v140[0] = Object.class;
            v143 = env;
            NativeSupport.raw(a1, v140, 1, Object.class);
            v140[2] = Long.TYPE;
            v140[3] = Long.TYPE;
            v152 = MethodType.methodType();
            v154 = new Object[3];
            v154[0] = v454;
            v154[1] = "\u00dc";
            v154[2] = v152;
            v453 = InternalUtil.invokeMethodHandle();
            v453 = InternalUtil.spreadOf();
            v158 = NewGlobalRef(v453);
            v453 = sub_46EF4360ED20(a1, 38920, v158);
        }
        v39 = new Object[4];
        v39[0] = v36;
        v39[1] = arg0;
        v45 = Long.valueOf();
        v39[2] = v45;
        v46 = Long.valueOf();
        v39[3] = v46;
        v50 = InternalUtil.invokeSpread();
        if (self != 0) {
            self.E();
            if (((int)(NativeSupport.raw(38921, v453))) == 0) {
                v454 = Object.lookup();
                return false;
                v162 = new Class[3];
                v165 = env;
                NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
                v162[1] = String.class;
                v162[2] = MethodType.class;
                v170 = MethodType.methodType();
                return false;
                v456 = v454.findStatic();
                v173 = new Class[4];
                v176 = env;
                NativeSupport.raw(a1, v173, 0, Object.class);
                v173[1] = Boolean.TYPE;
                v173[2] = Long.TYPE;
                v173[3] = Long.TYPE;
                v189 = MethodType.methodType();
                v191 = new Object[3];
                v191[0] = v454;
                v191[1] = "\u00dc";
                v191[2] = v189;
                v453 = InternalUtil.invokeMethodHandle();
                v453 = InternalUtil.spreadOf();
                v195 = NewGlobalRef(v453);
                v453 = sub_46EF4360ED20(a1, 38921, v195);
            }
            v54 = new Object[4];
            v54[0] = v50;
            v58 = Boolean.valueOf();
            v54[1] = v58;
            v200 = Long.valueOf();
            v54[2] = v200;
            v201 = Long.valueOf();
            v54[3] = v201;
            v205 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38924, v453))) == 0) {
                v208 = Object.lookup();
                return false;
                v210 = new Class[3];
                v210[0] = MethodHandles.Lookup.class;
                v210[1] = String.class;
                v210[2] = MethodType.class;
                v216 = MethodType.methodType();
                return false;
                v455 = v208.findStatic();
                return false;
                v222 = new Class[4];
                v222[0] = Object.class;
                v222[1] = Object.class;
                v222[2] = Long.TYPE;
                v222[3] = Long.TYPE;
                v232 = MethodType.methodType();
                v234 = new Object[3];
                v234[0] = v208;
                v234[1] = "\u00dc";
                v234[2] = v232;
                v453 = InternalUtil.invokeMethodHandle();
                v453 = InternalUtil.spreadOf();
                v240 = NewGlobalRef(v453);
                v453 = sub_46EF4360ED20(a1, 38924, v240);
            }
            v244 = new Object[4];
            v244[0] = v205;
            v244[1] = self._j;
            v249 = Long.valueOf();
            v244[2] = v249;
            v250 = Long.valueOf();
            v244[3] = v250;
            v455 = InternalUtil.invokeSpread();
            v456 = self.Y();
            if (((int)(NativeSupport.raw(38925, v453))) == 0) {
                v255 = Object.lookup();
                return false;
                v257 = new Class[3];
                v257[0] = MethodHandles.Lookup.class;
                v257[1] = String.class;
                v257[2] = MethodType.class;
                v263 = MethodType.methodType();
                return false;
                v457 = v255.findStatic();
                return false;
                v267 = new Class[4];
                v267[0] = Object.class;
                v267[1] = Object.class;
                v267[2] = Long.TYPE;
                v267[3] = Long.TYPE;
                v277 = MethodType.methodType();
                v279 = new Object[3];
                v279[0] = v255;
                v279[1] = "\u00dc";
                v279[2] = v277;
                v453 = InternalUtil.invokeMethodHandle();
                v453 = InternalUtil.spreadOf();
                v283 = NewGlobalRef(v453);
                v453 = sub_46EF4360ED20(a1, 38925, v283);
            }
            v287 = new Object[4];
            v287[0] = v455;
            v287[1] = v456;
            v292 = Long.valueOf();
            v287[2] = v292;
            v293 = Long.valueOf();
            v287[3] = v293;
            v455 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38926, v453))) == 0) {
                v299 = Object.lookup();
                return false;
                v301 = new Class[3];
                v301[0] = MethodHandles.Lookup.class;
                v301[1] = String.class;
                v301[2] = MethodType.class;
                v308 = MethodType.methodType();
                return false;
                v456 = v299.findStatic();
                return false;
                v312 = new Class[3];
                v312[0] = Object.class;
                v312[1] = Long.TYPE;
                v312[2] = Long.TYPE;
                v321 = MethodType.methodType();
                v323 = new Object[3];
                v323[0] = v299;
                v323[1] = "\u00dc";
                v323[2] = v321;
                v453 = InternalUtil.invokeMethodHandle();
                v453 = InternalUtil.spreadOf();
                v329 = NewGlobalRef(v453);
                v453 = sub_46EF4360ED20(a1, 38926, v329);
            }
            v332 = new Object[3];
            v332[0] = self.S;
            v337 = Long.valueOf();
            v332[1] = v337;
            v338 = Long.valueOf();
            v332[2] = v338;
            v456 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38927, v453))) == 0) {
                v342 = Object.lookup();
                return false;
                v344 = new Class[3];
                v344[0] = MethodHandles.Lookup.class;
                v344[1] = String.class;
                v344[2] = MethodType.class;
                v351 = MethodType.methodType();
                return false;
                v457 = v342.findStatic();
                return false;
                v356 = new Class[4];
                v356[0] = Object.class;
                v356[1] = Object.class;
                v356[2] = Long.TYPE;
                v356[3] = Long.TYPE;
                v366 = MethodType.methodType();
                v368 = new Object[3];
                v368[0] = v342;
                v368[1] = "\u00dc";
                v368[2] = v366;
                v453 = InternalUtil.invokeMethodHandle();
                v453 = InternalUtil.spreadOf();
                v372 = NewGlobalRef(v453);
                v453 = sub_46EF4360ED20(a1, 38927, v372);
            }
            v376 = new Object[4];
            v376[0] = v455;
            v376[1] = v456;
            v381 = Long.valueOf();
            v376[2] = v381;
            v382 = Long.valueOf();
            v376[3] = v382;
            v455 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38930, v453))) == 0) {
                v386 = Object.lookup();
                return false;
                v388 = new Class[3];
                v388[0] = MethodHandles.Lookup.class;
                v388[1] = String.class;
                v388[2] = MethodType.class;
                v395 = MethodType.methodType();
                return false;
                v456 = v386.findStatic();
                v403 = new Class[3];
                v403[0] = Object.class;
                v403[1] = Long.TYPE;
                v403[2] = Long.TYPE;
                v412 = MethodType.methodType();
                v414 = new Object[3];
                v414[0] = v386;
                v414[1] = "\u00dc";
                v414[2] = v412;
                v453 = InternalUtil.invokeMethodHandle();
                v453 = InternalUtil.spreadOf();
                v418 = NewGlobalRef(v453);
                v453 = sub_46EF4360ED20(a1, 38930, v418);
            }
            v421 = new Object[3];
            v421[0] = v455;
            v426 = Long.valueOf();
            v421[1] = v426;
            v427 = Long.valueOf();
            v421[2] = v427;
            v431 = InternalUtil.invokeSpread();
            v431.booleanValue();
        }
    }

    // native EA: 0x46ef3a0bb450  ((La/F_;)V)
    // lift confidence: low
    protected void j(F_ arg0) {
            long v15;
            long v20;
            long v21;
            long v25;
            long v28;
            long v33;
            long v34;
            long v38;
            long v41;
            long v47;
            long v48;
            long v52;
            long v56;
            long v60;
            long v65;
            long v66;
            long v72;
            long v74;
            long v80;
            long v84;
            long v94;
            long v96;
            long v102;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v125;
            long v129;
            long v139;
            long v141;
            long v145;
            long v149;
            long v154;
            long v155;
            long v161;
            long v163;
            long v169;
            long v174;
            long v183;
            long v185;
            long v191;
            long v194;
            long v199;
            long v200;
            long v204;
            long v206;
            long v212;
            long v218;
            long v228;
            long v230;
            long v234;
            long v238;
            long v243;
            long v244;
            long v248;
            long v250;
            long v256;
            long v262;
            long v271;
            long v273;
            long v277;
            long v280;
            long v285;
            long v286;
            long v290;
            long v292;
            long v298;
            long v307;
            long v317;
            long v319;
            long v323;
            long v327;
            long v332;
            long v333;
            long v341;
            long v344;
            long v349;
            long v352;
            long v355;
            long v363;
            long v365;
            long v371;
            long v374;
            long v377;
            long v382;
            long v385;
            long v388;
            long v396;
            long v398;
            long v402;
            long v405;
            long v408;
            long v413;
            long v416;
            long v418;
            long v426;
            long v428;
            long v432;
            long v436;
            long v439;
            long v444;
            long v447;
            long v450;
            long v462;
            long v464;
            long v468;
            long v494;
            long v495;
            long v496;
            long v497;
            long v498;

        if (((int)(NativeSupport.raw(38932, v494))) == 0) {
            v496 = Object.lookup();
            return;
            v341 = new Class[3];
            v344 = env;
            NativeSupport.raw(a1, v341, 0, MethodHandles.Lookup.class);
            v341[1] = String.class;
            v341[2] = MethodType.class;
            v349 = MethodType.methodType();
            return;
            v495 = v496.findStatic();
            return;
            v352 = new Class[3];
            v355 = env;
            NativeSupport.raw(a1, v352, 0, Object.class);
            v352[1] = Long.TYPE;
            v352[2] = Long.TYPE;
            v363 = MethodType.methodType();
            v365 = new Object[3];
            v365[0] = v496;
            v365[1] = "\u00dc";
            v365[2] = v363;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v371 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 38932, v371);
        }
        v15 = new Object[3];
        v15[0] = self.S;
        v20 = Long.valueOf();
        v15[1] = v20;
        v21 = Long.valueOf();
        v15[2] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(38934, v494))) == 0) {
            v496 = Object.lookup();
            v374 = new Class[3];
            v377 = env;
            NativeSupport.raw(a1, v374, 0, MethodHandles.Lookup.class);
            v374[1] = String.class;
            v374[2] = MethodType.class;
            v382 = MethodType.methodType();
            v495 = v496.findStatic();
            v385 = new Class[3];
            v388 = env;
            NativeSupport.raw(a1, v385, 0, Object.class);
            v385[1] = Long.TYPE;
            v385[2] = Long.TYPE;
            v396 = MethodType.methodType();
            v398 = new Object[3];
            v398[0] = v496;
            v398[1] = "\u00ba";
            v398[2] = v396;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v402 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 38934, v402);
        }
        v28 = new Object[3];
        v28[0] = v25;
        v33 = Long.valueOf();
        v28[1] = v33;
        v34 = Long.valueOf();
        v28[2] = v34;
        v38 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(38937, v494))) == 0) {
            v496 = Object.lookup();
            v405 = new Class[3];
            v408 = env;
            NativeSupport.raw(a1, v405, 0, MethodHandles.Lookup.class);
            v405[1] = String.class;
            v405[2] = MethodType.class;
            v413 = MethodType.methodType();
            v495 = v496.findStatic();
            v416 = new Class[4];
            v416[0] = Object.class;
            v418 = env;
            NativeSupport.raw(a1, v416, 1, Object.class);
            v416[2] = Long.TYPE;
            v416[3] = Long.TYPE;
            v426 = MethodType.methodType();
            v428 = new Object[3];
            v428[0] = v496;
            v428[1] = "\u00dc";
            v428[2] = v426;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v432 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 38937, v432);
        }
        v41 = new Object[4];
        v41[0] = v38;
        v41[1] = arg0;
        v47 = Long.valueOf();
        v41[2] = v47;
        v48 = Long.valueOf();
        v41[3] = v48;
        v52 = InternalUtil.invokeSpread();
        if (self != 0) {
            self.E();
            if (((int)(NativeSupport.raw(38938, v494))) == 0) {
                v496 = Object.lookup();
                v436 = new Class[3];
                v439 = env;
                NativeSupport.raw(a1, v436, 0, MethodHandles.Lookup.class);
                v436[1] = String.class;
                v436[2] = MethodType.class;
                v444 = MethodType.methodType();
                v495 = v496.findStatic();
                v447 = new Class[4];
                v450 = env;
                NativeSupport.raw(a1, v447, 0, Object.class);
                v447[1] = Boolean.TYPE;
                v447[2] = Long.TYPE;
                v447[3] = Long.TYPE;
                v462 = MethodType.methodType();
                v464 = new Object[3];
                v464[0] = v496;
                v464[1] = "\u00dc";
                v464[2] = v462;
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v468 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 38938, v468);
            }
            v56 = new Object[4];
            v56[0] = v52;
            v60 = Boolean.valueOf();
            v56[1] = v60;
            v65 = Long.valueOf();
            v56[2] = v65;
            v66 = Long.valueOf();
            v56[3] = v66;
            v496 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38940, v494))) == 0) {
                v72 = Object.lookup();
                return;
                v74 = new Class[3];
                v74[0] = MethodHandles.Lookup.class;
                v74[1] = String.class;
                v74[2] = MethodType.class;
                v80 = MethodType.methodType();
                return;
                v495 = v72.findStatic();
                return;
                v84 = new Class[4];
                v84[0] = Object.class;
                v84[1] = Object.class;
                v84[2] = Long.TYPE;
                v84[3] = Long.TYPE;
                v94 = MethodType.methodType();
                v96 = new Object[3];
                v96[0] = v72;
                v96[1] = "\u00dc";
                v96[2] = v94;
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v102 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 38940, v102);
            }
            v106 = new Object[4];
            v106[0] = v496;
            v106[1] = self._j;
            v111 = Long.valueOf();
            v106[2] = v111;
            v112 = Long.valueOf();
            v106[3] = v112;
            v498 = InternalUtil.invokeSpread();
            v495 = self.Y();
            if (((int)(NativeSupport.raw(38943, v494))) == 0) {
                v117 = Object.lookup();
                return;
                v119 = new Class[3];
                v119[0] = MethodHandles.Lookup.class;
                v119[1] = String.class;
                v119[2] = MethodType.class;
                v125 = MethodType.methodType();
                return;
                v497 = v117.findStatic();
                return;
                v129 = new Class[4];
                v129[0] = Object.class;
                v129[1] = Object.class;
                v129[2] = Long.TYPE;
                v129[3] = Long.TYPE;
                v139 = MethodType.methodType();
                v141 = new Object[3];
                v141[0] = v117;
                v141[1] = "\u00dc";
                v141[2] = v139;
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 38943, v145);
            }
            v149 = new Object[4];
            v149[0] = v498;
            v149[1] = v495;
            v154 = Long.valueOf();
            v149[2] = v154;
            v155 = Long.valueOf();
            v149[3] = v155;
            v498 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38945, v494))) == 0) {
                v161 = Object.lookup();
                return;
                v163 = new Class[3];
                v163[0] = MethodHandles.Lookup.class;
                v163[1] = String.class;
                v163[2] = MethodType.class;
                v169 = MethodType.methodType();
                return;
                v495 = v161.findStatic();
                return;
                v174 = new Class[3];
                v174[0] = Object.class;
                v174[1] = Long.TYPE;
                v174[2] = Long.TYPE;
                v183 = MethodType.methodType();
                v185 = new Object[3];
                v185[0] = v161;
                v185[1] = "\u00dc";
                v185[2] = v183;
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v191 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 38945, v191);
            }
            v194 = new Object[3];
            v194[0] = self.S;
            v199 = Long.valueOf();
            v194[1] = v199;
            v200 = Long.valueOf();
            v194[2] = v200;
            v495 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38947, v494))) == 0) {
                v204 = Object.lookup();
                return;
                v206 = new Class[3];
                v206[0] = MethodHandles.Lookup.class;
                v206[1] = String.class;
                v206[2] = MethodType.class;
                v212 = MethodType.methodType();
                return;
                v497 = v204.findStatic();
                return;
                v218 = new Class[4];
                v218[0] = Object.class;
                v218[1] = Object.class;
                v218[2] = Long.TYPE;
                v218[3] = Long.TYPE;
                v228 = MethodType.methodType();
                v230 = new Object[3];
                v230[0] = v204;
                v230[1] = "\u00dc";
                v230[2] = v228;
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v234 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 38947, v234);
            }
            v238 = new Object[4];
            v238[0] = v498;
            v238[1] = v495;
            v243 = Long.valueOf();
            v238[2] = v243;
            v244 = Long.valueOf();
            v238[3] = v244;
            v498 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38949, v494))) == 0) {
                v248 = Object.lookup();
                return;
                v250 = new Class[3];
                v250[0] = MethodHandles.Lookup.class;
                v250[1] = String.class;
                v250[2] = MethodType.class;
                v256 = MethodType.methodType();
                return;
                v495 = v248.findStatic();
                return;
                v262 = new Class[3];
                v262[0] = Object.class;
                v262[1] = Long.TYPE;
                v262[2] = Long.TYPE;
                v271 = MethodType.methodType();
                v273 = new Object[3];
                v273[0] = v248;
                v273[1] = "\u00dc";
                v273[2] = v271;
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v277 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 38949, v277);
            }
            v280 = new Object[3];
            v280[0] = v498;
            v285 = Long.valueOf();
            v280[1] = v285;
            v286 = Long.valueOf();
            v280[2] = v286;
            v498 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(38951, v494))) == 0) {
                v290 = Object.lookup();
                return;
                v292 = new Class[3];
                v292[0] = MethodHandles.Lookup.class;
                v292[1] = String.class;
                v292[2] = MethodType.class;
                v298 = MethodType.methodType();
                return;
                v495 = v290.findStatic();
                v307 = new Class[4];
                v307[0] = Object.class;
                v307[1] = Object.class;
                v307[2] = Long.TYPE;
                v307[3] = Long.TYPE;
                v317 = MethodType.methodType();
                v319 = new Object[3];
                v319[0] = v290;
                v319[1] = "\u00dc";
                v319[2] = v317;
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v323 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 38951, v323);
            }
            v327 = new Object[4];
            v327[0] = self.S;
            v327[1] = v498;
            v332 = Long.valueOf();
            v327[2] = v332;
            v333 = Long.valueOf();
            v327[3] = v333;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3a0c0ec0  (()Ljava/util/List;)
    // lift confidence: low
    protected List V() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v29;
            long v33;
            long v36;
            long v37;
            long v41;
            long v43;
            long v46;
            long v54;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v83;
            long v84;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            byte v103;
            long v105;
            long v107;
            long v110;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v132;
            long v133;
            long v134;
            long v139;
            long v141;
            long v146;
            long v147;
            long v151;
            long v152;
            long v155;
            long v157;
            long v164;
            long v169;
            long v178;
            long v180;
            long v186;
            long v189;
            long v191;
            long v198;
            long v203;
            long v211;
            long v214;
            long v216;
            long v222;
            long v224;
            long v226;
            long v232;
            long v236;
            long v242;
            long v244;

        v8 = hi.cb ^ 0x4F6EFA92D751;
        if (((int)(NativeSupport.raw(38953, v242))) == 0) {
            v43 = Object.lookup();
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v43.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v43;
            v73[1] = "\u00ba";
            v73[2] = v71;
            v242 = InternalUtil.invokeMethodHandle();
            v242 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v242);
            v242 = sub_46EF4360ED20(a1, 38953, v79);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v244 = v20.intValue();
        if (v244 == 0) {
            // goto LABEL_67;
            v83 = env;
            if (NullPointerException.class == 0) {
                v84 = NativeSupport.raw(a1);
                // label LABEL_78:
                v87 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                        v103 = v84 instanceof Pl;
                        // label LABEL_128:
                        if (v103 != 0) {
                            // label LABEL_130:
                            if (((int)(NativeSupport.raw(38958, v242))) == 0) {
                                v155 = Object.lookup();
                                return null;
                                v157 = new Class[3];
                                v157[0] = MethodHandles.Lookup.class;
                                v157[1] = String.class;
                                v157[2] = MethodType.class;
                                v164 = MethodType.methodType();
                                return null;
                                v155.findStatic();
                                return null;
                                v169 = new Class[3];
                                v169[0] = Object.class;
                                v169[1] = Long.TYPE;
                                v169[2] = Long.TYPE;
                                v178 = MethodType.methodType();
                                v180 = new Object[3];
                                v180[0] = v155;
                                v180[1] = "\u00ba";
                                v180[2] = v178;
                                v242 = InternalUtil.invokeMethodHandle();
                                v242 = InternalUtil.spreadOf();
                                v186 = NewGlobalRef(v242);
                                v242 = sub_46EF4360ED20(a1, 38958, v186);
                            }
                            v141 = new Object[3];
                            v141[0] = v84;
                            v146 = Long.valueOf();
                            v141[1] = v146;
                            v147 = Long.valueOf();
                            v141[2] = v147;
                            v151 = InternalUtil.invokeSpread();
                            if (v151 == 0) {
                                // label LABEL_174:
                                return null;
                            }
                            v152 = env;
                            // label LABEL_144:
                            NativeSupport.raw(a1);
                            return null;
                        }
                        // label LABEL_143:
                        v152 = env;
                        // goto LABEL_144;
                    }
                    if (((int)(NativeSupport.raw(38955, v242))) != 0) {
                        // label LABEL_81:
                        v90 = env;
                        v91 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v91[0] = v84;
                        v97 = Long.valueOf();
                        v91[1] = v97;
                        v98 = Long.valueOf();
                        v91[2] = v98;
                        v102 = InternalUtil.invokeSpread();
                        if (v102 != 0) {
                            Throw();
                        } else {
                            v224 = env;
                            if (NullPointerException.class == 0) {
                                v134 = NativeSupport.raw(a1);
                                // goto LABEL_126;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_125;
                        // goto LABEL_120;
                    }
                    // label LABEL_125:
                    v134 = NativeSupport.exceptionOccurred();
                    // goto LABEL_126;
                    v90 = env;
                    if (Class.class == 0) {
                        // goto LABEL_120;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v90 = env;
                    // label LABEL_120:
                    v134 = NativeSupport.raw(a1);
                    // label LABEL_126:
                    v139 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_143;
                    }
                    v103 = NativeSupport.raw(a1, v134, Pl.class);
                    // goto LABEL_128;
                    NativeSupport.raw(a1, v107, 2, v110);
                    if (methodType == 0) {
                        // goto LABEL_125;
                    }
                    v114 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    // goto LABEL_125;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_125;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_126;
                    }
                    v236 = NativeSupport.raw(a1, "f");
                    v105.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    v121 = env;
                    v122 = NativeSupport.raw(a1, 3, Class.class, 0, v236, v114);
                    v121 = env;
                    NativeSupport.raw(a1, v122, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_118;
                    }
                    v127 = env;
                    if (Long.TYPE == 0) {
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_218;
                    }
                    v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v122[1] = v129;
                    v122[2] = Long.TYPE;
                    // label LABEL_118:
                    // label LABEL_218:
                    if ((v133 instanceof Pl) == 0) {
                        v152 = env;
                        // goto LABEL_144;
                    }
                    // goto LABEL_130;
                    v121 = env;
                    v226 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                    v226[0] = v105;
                    v226[1] = "\u00ba";
                    v226[2] = v132;
                    v242 = InternalUtil.invokeMethodHandle();
                    v242 = InternalUtil.spreadOf();
                    v232 = NewGlobalRef(v242);
                    v242 = sub_46EF4360ED20(a1, 38955, v232);
                    // goto LABEL_81;
                    // goto LABEL_118;
                    v133 = NativeSupport.raw(a1);
                    // goto LABEL_218;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_143;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_67:
            if (v133.p != 0) {
                // goto LABEL_18;
            }
            v244 = List.of();
            return null;
            // goto LABEL_125;
            v84 = NativeSupport.exceptionOccurred();
            // goto LABEL_78;
        }
        // label LABEL_18:
        if (self == 0) {
        }
        return null;
        v29 = Long.valueOf(hi.cb ^ 0x7E5D84B740F5);
        // [invalid target] hi.cb ^ 0x7E5D84B740F5[0] = /*value unresolved*/ null;
        if (self.p == 0) {
            // goto LABEL_174;
        }
        self.p[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(38960, v242))) == 0) {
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
            v203 = new Class[4];
            v203[0] = Object.class;
            v203[1] = Object.class;
            v211 = GetStaticObjectField(Long.class);
            v203[2] = v211;
            v203[3] = Long.TYPE;
            v214 = MethodType.methodType();
            v216 = new Object[3];
            v216[0] = v189;
            v216[1] = "\u00dc";
            v216[2] = v214;
            v242 = InternalUtil.invokeMethodHandle();
            v242 = InternalUtil.spreadOf();
            v222 = NewGlobalRef(v242);
            v242 = sub_46EF4360ED20(a1, 38960, v222);
        }
        v33 = new Object[4];
        v33[0] = v244;
        v33[1] = self.p;
        v36 = Long.valueOf();
        v33[2] = v36;
        v37 = Long.valueOf();
        v33[3] = v37;
        v41 = InternalUtil.invokeSpread();
    }

    private List X(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3a0c3900  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean p(Object[] arg0) {
            byte v8;
            long v15;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v33;
            long v34;
            long v40;
            long v41;
            long v45;
            byte v47;
            long v54;
            long v56;
            long v63;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v90;
            long v91;
            long v94;
            long v96;
            long v97;
            long v103;
            long v104;
            long v108;
            long v110;
            long v111;
            long v113;
            long v115;
            long v122;
            long v126;
            long v131;
            long v132;
            long v137;
            long v140;
            long v143;
            long v149;
            long v151;
            long v154;
            long v158;
            long v160;
            long v165;
            long v166;
            long v171;
            long v173;
            long v176;
            long v177;
            long v181;
            long v182;
            long v188;
            long v189;
            long v193;
            long v195;
            long v196;
            long v198;
            long v201;
            long v205;
            long v207;
            long v213;
            long v214;
            long v219;
            long v221;
            long v224;
            long v225;
            long v229;
            long v230;
            long v236;
            long v237;
            long v241;
            long v243;
            long v244;
            long v246;
            long v249;
            long v253;
            long v255;
            long v261;
            long v262;
            long v267;
            long v269;
            long v272;
            long v273;
            long v276;
            long v281;
            long v282;
            long v286;
            long v287;
            long v290;
            long v292;
            long v299;
            long v304;
            long v313;
            long v315;
            long v321;
            long v323;
            long v325;
            long v331;
            long v333;
            long v339;
            long v344;
            long v345;
            long v351;
            long v352;
            long v356;
            long v359;
            long v365;
            long v369;
            long v375;
            long v381;
            long v383;
            long v390;
            long v395;
            long v404;
            long v406;
            long v412;
            long v414;
            long v419;
            long v420;
            long v424;
            int v426;
            long v434;
            long v435;
            long v437;
            long v440;
            long v441;
            long v446;
            long v447;
            long v453;
            long v454;
            long v458;
            byte v459;
            long v461;
            long v462;
            long v464;
            long v466;
            long v469;
            long v472;
            long v474;
            long v481;
            long v487;
            long v490;
            long v492;
            long v498;
            long v500;
            long v507;
            long v509;
            long v515;
            long v516;
            long v521;
            long v523;
            long v526;
            long v528;
            long v534;
            long v537;
            long v542;
            long v543;
            long v547;
            long v549;
            long v551;
            long v558;
            long v563;
            long v572;
            long v574;
            long v580;
            long v583;
            long v586;
            long v588;
            long v589;
            long v591;
            long v593;
            long v598;
            long v604;
            long v605;
            long v606;
            long v607;
            long v608;

        v606.m256i_i64[0] = arg0;
        v606.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_408;
        }
        if (arg0.length <= 0) {
            // goto LABEL_409;
        }
        v606.m256i_i64[0] = arg0[0];
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_409;
        }
        if (v606.m256i_i64[0] == 0) {
            // label LABEL_408:
            // label LABEL_409:
            return false;
        }
        v606.m256i_i64[0] = v606.m256i_i64[0].longValue();
        v15 = hi.cb ^ v606.m256i_i64[0];
        v16 = (hi.cb ^ v606.m256i_i64[0]) ^ 0x6BD3830A99DE;
        v606.m256i_i32[4] = 48;
        v606.m256i_i64[1] = (int)v16;
        v606.m256i_i64[0] = v15;
        if (((int)(NativeSupport.raw(38964, v604))) == 0) {
            v54 = Object.lookup();
            return false;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v54.findStatic();
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v54;
            v82[1] = "\u00ba";
            v82[2] = v80;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 38964, v88);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v605 = v28.intValue();
        if (self == 0) {
            v90 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_285:
                v91 = NativeSupport.raw(a1);
                // label LABEL_80:
                v94 = env;
                if (Pl.class == 0) {
                    // goto LABEL_519;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    // goto LABEL_520;
                }
                v606.m256i_i64[0] = 0xE464C03FB537991D;
                v606.m256i_i64[1] = v15;
                if (((int)(NativeSupport.raw(38970, v604))) != 0) {
                    // label LABEL_83:
                    v96 = env;
                    v97 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v97[0] = v91;
                    v103 = Long.valueOf();
                    v97[1] = v103;
                    v104 = Long.valueOf();
                    v97[2] = v104;
                    v108 = InternalUtil.invokeSpread();
                    if (v108 != 0) {
                        Throw();
                    } else {
                        v323 = env;
                        if (NullPointerException.class == 0) {
                            v111 = NativeSupport.raw(a1);
                            // goto LABEL_146;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_99;
                    // goto LABEL_145;
                }
                // label LABEL_99:
                v111 = NativeSupport.exceptionOccurred();
                // label LABEL_146:
                v94 = env;
                if (Pl.class == 0) {
                    // goto LABEL_519;
                }
                if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                    // goto LABEL_520;
                }
                // goto LABEL_149;
                v96 = env;
                if (Class.class == 0) {
                    // goto LABEL_145;
                }
                v151 = NativeSupport.raw(a1, 3, Class.class, 0);
                v96 = env;
                // label LABEL_145:
                v111 = NativeSupport.raw(a1);
                // goto LABEL_146;
                NativeSupport.raw(a1, v151, 2, v154);
                if (methodType == 0) {
                    // goto LABEL_99;
                }
                v158 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                // goto LABEL_99;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_99;
                }
                v160 = env;
                if (self.findStatic == 0) {
                    v111 = NativeSupport.raw(a1);
                    // goto LABEL_146;
                }
                v589 = NativeSupport.raw(a1, "f");
                v110.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                if (Pl.class == 0) {
                    // goto LABEL_501;
                }
                v165 = env;
                v166 = NativeSupport.raw(a1, 3, Class.class, 0, v589, v158, MethodHandles.Lookup.class);
                v165 = env;
                NativeSupport.raw(a1, v166, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_144;
                }
                v171 = env;
                if (Long.TYPE == 0) {
                    v177 = NativeSupport.raw(a1);
                    // goto LABEL_300;
                }
                v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v166[1] = v173;
                v166[2] = Long.TYPE;
                // label LABEL_144:
                // label LABEL_300:
                if ((v177 instanceof Pl) == 0) {
                    // goto LABEL_561;
                }
                // label LABEL_149:
                v606.m256i_i64[0] = 0xE464C03FB537991D;
                v606.m256i_i64[1] = v15;
                if (((int)(NativeSupport.raw(39031, v604))) != 0) {
                    // goto LABEL_150;
                }
                // label LABEL_166:
                v196 = NativeSupport.exceptionOccurred();
                // label LABEL_189:
                v94 = env;
                if (Pl.class == 0) {
                    // goto LABEL_519;
                }
                if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
                    // goto LABEL_520;
                }
                // label LABEL_191:
                // goto LABEL_192;
                v181 = env;
                if (Class.class == 0) {
                    // goto LABEL_188;
                }
                v198 = NativeSupport.raw(a1, 3, Class.class, 0);
                v181 = env;
                // label LABEL_188:
                v196 = NativeSupport.raw(a1);
                // goto LABEL_189;
                NativeSupport.raw(a1, v198, 2, v201);
                if (methodType == 0) {
                    // goto LABEL_166;
                }
                v205 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                // goto LABEL_166;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_166;
                }
                v207 = env;
                if (self.findStatic == 0) {
                    v196 = NativeSupport.raw(a1);
                    // goto LABEL_189;
                }
                v591 = NativeSupport.raw(a1, "f");
                v195.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_166;
                }
                if (Pl.class == 0) {
                    // goto LABEL_501;
                }
                v213 = env;
                v214 = NativeSupport.raw(a1, 3, Class.class, 0, v591, v205, MethodHandles.Lookup.class);
                v213 = env;
                NativeSupport.raw(a1, v214, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_187;
                }
                v219 = env;
                if (Long.TYPE == 0) {
                    v225 = NativeSupport.raw(a1);
                    // goto LABEL_333;
                }
                v221 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v214[1] = v221;
                v214[2] = Long.TYPE;
                // label LABEL_187:
                // label LABEL_333:
                if ((v225 instanceof Pl) == 0) {
                    // goto LABEL_561;
                }
                // label LABEL_192:
                v606.m256i_i64[0] = 0xE464C03FB537991D;
                v606.m256i_i64[1] = v15;
                if (((int)(NativeSupport.raw(39059, v604))) != 0) {
                    // goto LABEL_193;
                }
                // label LABEL_209:
                v244 = NativeSupport.exceptionOccurred();
                // label LABEL_230:
                v94 = env;
                if (Pl.class == 0) {
                    // goto LABEL_519;
                }
                if ((NativeSupport.raw(a1, v244, Pl.class)) == 0) {
                    // goto LABEL_520;
                }
                // goto LABEL_232;
                v229 = env;
                if (Class.class == 0) {
                    // goto LABEL_229;
                }
                v246 = NativeSupport.raw(a1, 3, Class.class, 0);
                v229 = env;
                // label LABEL_229:
                v244 = NativeSupport.raw(a1);
                // goto LABEL_230;
                NativeSupport.raw(a1, v246, 2, v249);
                if (methodType == 0) {
                    // goto LABEL_209;
                }
                v253 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                // goto LABEL_209;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_209;
                }
                v255 = env;
                if (self.findStatic == 0) {
                    v244 = NativeSupport.raw(a1);
                    // goto LABEL_230;
                }
                v593 = NativeSupport.raw(a1, "f");
                v243.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                v261 = env;
                v262 = NativeSupport.raw(a1, 3, Class.class, 0, v593, v253, MethodHandles.Lookup.class);
                v261 = env;
                NativeSupport.raw(a1, v262, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_228;
                }
                v267 = env;
                if (Long.TYPE == 0) {
                    v273 = NativeSupport.raw(a1);
                    // goto LABEL_344;
                }
                v269 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v262[1] = v269;
                v262[2] = Long.TYPE;
                // label LABEL_228:
                // label LABEL_344:
                if ((v273 instanceof Pl) == 0) {
                    // goto LABEL_561;
                }
                // label LABEL_233:
                v606.m256i_i64[0] = 0xE464C03FB537991D;
                v606.m256i_i64[1] = v15;
                if (((int)(NativeSupport.raw(39061, v604))) == 0) {
                    v290 = Object.lookup();
                    return false;
                    v292 = new Class[3];
                    v292[0] = MethodHandles.Lookup.class;
                    v292[1] = String.class;
                    v292[2] = MethodType.class;
                    v299 = MethodType.methodType();
                    return false;
                    v290.findStatic();
                    return false;
                    v304 = new Class[3];
                    v304[0] = Object.class;
                    v304[1] = Long.TYPE;
                    v304[2] = Long.TYPE;
                    v313 = MethodType.methodType();
                    v315 = new Object[3];
                    v315[0] = v290;
                    v315[1] = "\u00ba";
                    v315[2] = v313;
                    v604 = InternalUtil.invokeMethodHandle();
                    v604 = InternalUtil.spreadOf();
                    v321 = NewGlobalRef(v604);
                    v604 = sub_46EF4360ED20(a1, 39061, v321);
                }
                v276 = new Object[3];
                v276[0] = v273;
                v281 = Long.valueOf();
                v276[1] = v281;
                v282 = Long.valueOf();
                v276[2] = v282;
                v286 = InternalUtil.invokeSpread();
                // goto LABEL_243;
                v261 = env;
                v369 = NativeSupport.raw(a1, 3, Object.class, 0, v262);
                v369[0] = v243;
                v369[1] = "\u00ba";
                v369[2] = v272;
                v604 = InternalUtil.invokeMethodHandle();
                v604 = InternalUtil.spreadOf();
                v375 = NewGlobalRef(v604);
                v604 = sub_46EF4360ED20(a1, 39059, v375);
                // label LABEL_193:
                v229 = env;
                v230 = NativeSupport.raw(a1, 3, Object.class, 0);
                v230[0] = v286;
                v236 = Long.valueOf();
                v230[1] = v236;
                v237 = Long.valueOf();
                v230[2] = v237;
                v241 = InternalUtil.invokeSpread();
                if (v241 != 0) {
                    Throw();
                } else {
                    v331 = env;
                    if (NullPointerException.class == 0) {
                        v244 = NativeSupport.raw(a1);
                        // goto LABEL_230;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_209;
                // goto LABEL_229;
                // goto LABEL_228;
                v273 = NativeSupport.raw(a1);
                // goto LABEL_344;
                // label LABEL_501:
                NativeSupport.exceptionOccurred();
                // goto LABEL_502;
                v213 = env;
                v359 = NativeSupport.raw(a1, 3, Object.class, 0, v214);
                v359[0] = v195;
                v359[1] = "\u00ba";
                v359[2] = v224;
                v604 = InternalUtil.invokeMethodHandle();
                v604 = InternalUtil.spreadOf();
                v365 = NewGlobalRef(v604);
                v604 = sub_46EF4360ED20(a1, 39031, v365);
                // label LABEL_150:
                v181 = env;
                v182 = NativeSupport.raw(a1, 3, Object.class, 0);
                v182[0] = v241;
                v188 = Long.valueOf();
                v182[1] = v188;
                v189 = Long.valueOf();
                v182[2] = v189;
                v193 = InternalUtil.invokeSpread();
                if (v193 != 0) {
                    Throw();
                } else {
                    v325 = env;
                    if (NullPointerException.class == 0) {
                        v196 = NativeSupport.raw(a1);
                        // goto LABEL_189;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_166;
                // goto LABEL_188;
                // goto LABEL_187;
                v225 = NativeSupport.raw(a1);
                // goto LABEL_333;
                v165 = env;
                v333 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
                v333[0] = v110;
                v333[1] = "\u00ba";
                v333[2] = v176;
                v604 = InternalUtil.invokeMethodHandle();
                v604 = InternalUtil.spreadOf();
                v339 = NewGlobalRef(v604);
                v604 = sub_46EF4360ED20(a1, 38970, v339);
                // goto LABEL_83;
                // goto LABEL_144;
                v177 = NativeSupport.raw(a1);
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
        }
        if (hi.class == 0) {
            // goto LABEL_79;
        }
        if (self._w == 0) {
            // goto LABEL_79;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        v606.m256i_i64[0] = 0xE45EE9B4E224230D;
        v606.m256i_i64[1] = v15;
        if (((int)(NativeSupport.raw(38967, v604))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            if (lookup == 0) {
                // goto LABEL_79;
            }
            v113 = Object.lookup();
            // goto LABEL_79;
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_167;
            }
            v115 = NativeSupport.raw(a1, 3, Class.class, 0);
            v33 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
            v33 = env;
            if (String.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, v115, 1, String.class);
            v33 = env;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, v115, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_79;
            }
            v122 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (hi.class == 0) {
                // goto LABEL_79;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_79;
            }
            v126 = env;
            if (self.findStatic == 0) {
                v91 = NativeSupport.raw(a1);
                // goto LABEL_80;
            }
            v588 = NativeSupport.raw(a1, "f");
            v608 = v113.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_167;
            }
            v131 = NativeSupport.raw(a1, 3, Class.class, 0, v588, v122, MethodHandles.Lookup.class, v604);
            v132 = env;
            NativeSupport.raw(a1, v131, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v90 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_285;
            }
            v137 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v131[1] = v137;
            v131[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_79;
            }
            v140 = MethodType.methodType();
            v33 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_168:
                v91 = NativeSupport.raw(a1);
                // goto LABEL_80;
            }
            v143 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
            v143[0] = v113;
            v143[1] = "\u00dc";
            v143[2] = v140;
            if (InternalUtil.class == 0) {
                // goto LABEL_79;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_79;
            }
            v604 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_79;
            }
            v604 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v149 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 38967, v149);
        }
        v33 = env;
        if (Object.class == 0) {
            // label LABEL_167:
            // goto LABEL_168;
        }
        v34 = NativeSupport.raw(a1, 3, Object.class, 0);
        v34[0] = v193._w;
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_79;
        }
        v40 = Long.valueOf();
        v34[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        v41 = Long.valueOf();
        v34[2] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_79;
        }
        v45 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Boolean.class == 0) {
            // goto LABEL_79;
        }
        v47 = v45 instanceof Boolean;
        if (v47 == 0) {
            // goto LABEL_283;
        }
        if (Boolean.class == 0) {
            // goto LABEL_79;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_79;
        }
        if (v45 == 0) {
            // label LABEL_283:
            v90 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_79;
            // goto LABEL_285;
        }
        v605 = (int)(v45.booleanValue());
        if (NativeSupport.hasException()) {
            // label LABEL_79:
            v91 = NativeSupport.exceptionOccurred();
            // goto LABEL_80;
        }
        if ((v605 != 0) || (((int)v605) == 0)) {
            return false;
        }
        v606.m256i_i32[1] = (int)(v15 >>> 32);
        v606.m256i_i64[1] = 0;
        v606.m256i_i32[0] = 0;
        if (v15 > 0) {
            if (self == 0) {
                v434 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_473;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_414;
                }
            }
            if (hi.class == 0) {
                // goto LABEL_414;
            }
            if (self.S == 0) {
                // goto LABEL_414;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_414;
            }
            v606.m256i_i64[0] = 0xE45F68239B07BBFF;
            v606.m256i_i64[1] = v15;
            if (((int)(NativeSupport.raw(39054, v604))) != 0) {
                // goto LABEL_310;
            }
            // label LABEL_414:
            v435 = NativeSupport.exceptionOccurred();
            // goto LABEL_415;
            v344 = env;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v466 = NativeSupport.raw(a1, 3, Class.class, 0);
            v344 = env;
            // label LABEL_475:
            v435 = NativeSupport.raw(a1);
            // goto LABEL_415;
            NativeSupport.raw(a1, v466, 2, v469);
            if (methodType == 0) {
                // goto LABEL_414;
            }
            v472 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_414;
            }
            // goto LABEL_414;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_414;
            }
            v474 = env;
            if (self.findStatic == 0) {
                v435 = NativeSupport.raw(a1);
                // label LABEL_415:
                v437 = env;
                if (Pl.class == 0) {
                    // goto LABEL_438;
                }
                if ((NativeSupport.raw(a1, v435, Pl.class)) == 0) {
                    if ((v435 instanceof Pl) == 0) {
                        // goto LABEL_520;
                    }
                    // label LABEL_232:
                    // goto LABEL_233;
                }
                // goto LABEL_191;
            }
            NativeSupport.raw(a1, "f");
            v608 = v464.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_414;
            }
            if (Boolean.class == 0) {
                // goto LABEL_414;
            }
            v434 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v344 = env;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v481 = NativeSupport.raw(a1, 3, Class.class, 0);
            v344 = env;
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, v481, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_414;
            }
            v434 = env;
            v487 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v481[1] = v487;
            v481[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_414;
            }
            v490 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_414;
            }
            v344 = env;
            v492 = NativeSupport.raw(a1, 3, Object.class, 0, v481, v472);
            v492[0] = v464;
            v492[1] = "\u00dc";
            v492[2] = v490;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v498 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 39054, v498);
            // label LABEL_310:
            v344 = env;
            v345 = NativeSupport.raw(a1, 3, Object.class, 0);
            v345[0] = v435;
            v351 = Long.valueOf();
            v345[1] = v351;
            v352 = Long.valueOf();
            v345[2] = v352;
            v356 = InternalUtil.invokeSpread();
            v605 = (int)(v356.booleanValue());
            if (((int)v605) == 0) {
                return false;
            }
            *(v606.m256i_u64[1]) = (long)v15;
            // goto LABEL_348;
            // goto LABEL_414;
            // goto LABEL_475;
            // goto LABEL_414;
            // goto LABEL_475;
            // label LABEL_473:
            v435 = NativeSupport.raw(a1);
            // goto LABEL_415;
        }
        *(v606.m256i_u64[1]) = (long)v15;
        if (v15 == 0) {
            // label LABEL_348:
            v606.m256i_i32[0] = (int)(v16 >>> 32);
        }
        v606.m256i_i32[2] = WORD1(v16);
        v606.m256i_i32[4] = (int)v16;
        if (hi.class == 0) {
            // goto LABEL_421;
        }
        if (self.d == 0) {
            // goto LABEL_421;
        }
        if (self == 0) {
            v440 = env;
            if (NullPointerException.class == 0) {
                v441 = NativeSupport.raw(a1);
                // label LABEL_422:
                v437 = env;
                if ((NativeSupport.raw(a1, v441, Pl.class)) == 0) {
                    v459 = v441 instanceof Pl;
                    // goto LABEL_506;
                }
                v606.m256i_i64[0] = 0xE464C03FB537991D;
                v606.m256i_i64[1] = v15;
                if (((int)(NativeSupport.raw(39063, v604))) != 0) {
                    // label LABEL_425:
                    v446 = env;
                    v447 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v447[0] = v441;
                    if (Long.class == 0) {
                        // goto LABEL_443;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_443;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_443;
                    }
                    v453 = Long.valueOf();
                    v447[1] = v453;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_443;
                    }
                    v454 = Long.valueOf();
                    v447[2] = v454;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_443;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_443;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_443;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_443;
                    }
                    v458 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_443;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_443;
                    }
                    if (v458 != 0) {
                        Throw();
                        // label LABEL_443:
                        v462 = NativeSupport.exceptionOccurred();
                        // goto LABEL_504;
                    }
                    v583 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_443;
                    v462 = NativeSupport.raw(a1);
                    // label LABEL_504:
                    v94 = env;
                    v459 = NativeSupport.raw(a1, v462, Pl.class);
                    // label LABEL_506:
                    if (v459 != 0) {
                        // label LABEL_508:
                        v606.m256i_i64[0] = 0xE464C03FB537991D;
                        v606.m256i_i64[1] = v15;
                        if (((int)(NativeSupport.raw(39065, v604))) == 0) {
                            v549 = Object.lookup();
                            return false;
                            v551 = new Class[3];
                            v551[0] = MethodHandles.Lookup.class;
                            v551[1] = String.class;
                            v551[2] = MethodType.class;
                            v558 = MethodType.methodType();
                            return false;
                            v549.findStatic();
                            return false;
                            v563 = new Class[3];
                            v563[0] = Object.class;
                            v563[1] = Long.TYPE;
                            v563[2] = Long.TYPE;
                            v572 = MethodType.methodType();
                            v574 = new Object[3];
                            v574[0] = v549;
                            v574[1] = "\u00ba";
                            v574[2] = v572;
                            v604 = InternalUtil.invokeMethodHandle();
                            v604 = InternalUtil.spreadOf();
                            v580 = NewGlobalRef(v604);
                            v604 = sub_46EF4360ED20(a1, 39065, v580);
                        }
                        v537 = new Object[3];
                        v537[0] = v462;
                        v542 = Long.valueOf();
                        v537[1] = v542;
                        v543 = Long.valueOf();
                        v537[2] = v543;
                        v547 = InternalUtil.invokeSpread();
                        // label LABEL_243:
                        if (v547 == 0) {
                            // goto LABEL_408;
                        }
                        v287 = env;
                        // label LABEL_521:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_520:
                    v287 = env;
                    // goto LABEL_521;
                    // label LABEL_519:
                    NativeSupport.raw(a1);
                    // goto LABEL_520;
                    // label LABEL_503:
                    v462 = NativeSupport.raw(a1);
                    // goto LABEL_504;
                }
                if (Object.class == 0) {
                    // goto LABEL_443;
                }
                if (lookup == 0) {
                    // goto LABEL_443;
                }
                v461 = Object.lookup();
                // goto LABEL_443;
                v446 = env;
                if (Class.class == 0) {
                    // goto LABEL_503;
                }
                v500 = NativeSupport.raw(a1, 3, Class.class, 0);
                v446 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_503;
                }
                NativeSupport.raw(a1, v500, 0, MethodHandles.Lookup.class);
                v446 = env;
                if (String.class == 0) {
                    // goto LABEL_503;
                }
                NativeSupport.raw(a1, v500, 1, String.class);
                v446 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_503;
                }
                NativeSupport.raw(a1, v500, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_443;
                }
                v507 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_443;
                }
                // goto LABEL_443;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_443;
                }
                v509 = env;
                if (self.findStatic == 0) {
                    v462 = NativeSupport.raw(a1);
                    // goto LABEL_504;
                }
                v598 = NativeSupport.raw(a1, "f");
                v461.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_443;
                }
                v515 = env;
                v516 = NativeSupport.raw(a1, 3, Class.class, 0, v598, v507, MethodHandles.Lookup.class);
                v515 = env;
                NativeSupport.raw(a1, v516, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_500;
                }
                v521 = env;
                if (Long.TYPE == 0) {
                    v534 = NativeSupport.raw(a1);
                    // goto LABEL_559;
                }
                v523 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v516[1] = v523;
                v516[2] = Long.TYPE;
                // label LABEL_500:
                // goto LABEL_559;
                v515 = env;
                v528 = NativeSupport.raw(a1, 3, Object.class, 0, v516);
                v528[0] = v461;
                v528[1] = "\u00ba";
                v528[2] = v526;
                v604 = InternalUtil.invokeMethodHandle();
                v604 = InternalUtil.spreadOf();
                v586 = NewGlobalRef(v604);
                v604 = sub_46EF4360ED20(a1, 39063, v586);
                // goto LABEL_425;
                // goto LABEL_500;
                v534 = NativeSupport.raw(a1);
                // label LABEL_559:
                if ((v534 instanceof Pl) != 0) {
                    // goto LABEL_508;
                }
                // label LABEL_561:
                v287 = env;
                // goto LABEL_521;
                // goto LABEL_501;
                // label LABEL_438:
                NativeSupport.raw(a1);
                // label LABEL_502:
                // goto LABEL_520;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_421:
            v441 = NativeSupport.exceptionOccurred();
            // goto LABEL_422;
        }
        v605 = v534.d(v606);
        if (NativeSupport.hasException()) {
            // goto LABEL_421;
        }
        if (((int)v605) == 0) {
            return false;
        }
        v606.m256i_i64[0] = self;
        if (self == 0) {
        }
        v606.m256i_i64[0] = v606.m256i_i64[0].S;
        v606.m256i_i64[1] = 0xE462A9C4BB46C0BF;
        v606.m256i_i64[2] = v15;
        if (((int)(NativeSupport.raw(39066, v604))) == 0) {
            v381 = Object.lookup();
            return false;
            v383 = new Class[3];
            v383[0] = MethodHandles.Lookup.class;
            v383[1] = String.class;
            v383[2] = MethodType.class;
            v390 = MethodType.methodType();
            return false;
            v608 = v381.findStatic();
            return false;
            v395 = new Class[3];
            v395[0] = Object.class;
            v395[1] = Long.TYPE;
            v395[2] = Long.TYPE;
            v404 = MethodType.methodType();
            v406 = new Object[3];
            v406[0] = v381;
            v406[1] = "\u00dc";
            v406[2] = v404;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v412 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 39066, v412);
        }
        v414 = new Object[3];
        v414[0] = v606.m256i_i64[0];
        v419 = Long.valueOf();
        v414[1] = v419;
        v420 = Long.valueOf();
        v414[2] = v420;
        v424 = InternalUtil.invokeSpread();
        v606.m256i_i64[0] = v424;
        v606.m256i_i64[1] = v15 ^ 0x143A59F9A952;
        *(v606.m256i_u64[1]) = *v606.m256i_i8;
        v606.m256i_i64[0] = v606.m256i_i64[2];
        v606.m256i_i32[4] = 2;
        v606.m256i_i64[2] = new Object[v606.m256i_u32[4]];
        if (v606.m256i_i64[2] == 0) {
            return false;
        }
        *(v606.m256i_u64[2]) = *(v606.m256i_u64[1]);
        v426 = *(v606.m256i_u64[2]);
        v606.m256i_i64[1] = v606.m256i_i64[3];
        v606.m256i_i64[2] = v606.m256i_i64[3];
        v607 = 1;
        v606.m256i_i64[3] = v607;
        if (v606.m256i_i64[1] == 0) {
            // goto LABEL_408;
        }
        *((v426) + 1)[0] = /*value unresolved*/ null;
        *(v606.m256i_u64[1]) = *v606.m256i_i8;
        v606.m256i_i64[0] = v606.m256i_i64[2];
        *(v606.m256i_u64[2]) = *(v606.m256i_u64[1]);
        v606.m256i_i64[1] = v606.m256i_i64[3];
        v606.m256i_i64[2] = Long.valueOf(v606.m256i_u64[2]);
        v606.m256i_i32[6] = 0;
        v606.m256i_i64[2] = v606.m256i_i64[3];
        v606.m256i_i64[3] = v606.m256i_i64[2];
        v606.m256i_i64[1][0] = /*value unresolved*/ null;
        v605 = self.u(v606);
        return false;
        // goto LABEL_408;
    }

    // native EA: 0x46ef3a0ca1a0  ((IIS)Z)
    // lift confidence: low
    private boolean d(int arg0, int arg1, short arg2) {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v23;
            long v25;
            long v26;
            long v31;
            long v32;
            long v36;
            byte v38;
            long v40;
            long v43;
            long v49;
            long v51;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v80;
            long v83;
            long v86;
            long v90;
            long v96;
            long v101;
            long v105;
            long v107;
            long v113;
            long v274;
            long v275;
            long v277;
            long v279;
            long v285;
            long v286;
            long v290;
            long v293;
            long v312;
            long v317;
            long v319;
            long v325;
            long v327;
            long v334;
            long v340;
            long v344;
            long v346;
            long v352;
            long v354;
            long v369;
            long v370;

        if (((int)(NativeSupport.raw(38980, v369))) == 0) {
            v40 = Object.lookup();
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v49 = env;
            NativeSupport.raw(a1, v43, 2, MethodType.class);
            v51 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00ba";
            v68[2] = v66;
            v369 = InternalUtil.invokeMethodHandle();
            v369 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v369);
            v369 = sub_46EF4360ED20(a1, 38980, v74);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_97;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
        }
        if (hi.class == 0) {
            // goto LABEL_67;
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.R);
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (((int)(NativeSupport.raw(38981, v369))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_67:
        v76 = NativeSupport.exceptionOccurred();
        // goto LABEL_98;
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_156;
        }
        v80 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        // label LABEL_156:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_98;
        NativeSupport.raw(a1, MethodType.methodType, 2, v83);
        if (methodType == 0) {
            // goto LABEL_67;
        }
        v86 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (hi.class == 0) {
            // goto LABEL_67;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_67;
        }
        v90 = env;
        NativeSupport.raw(a1, "f");
        v78.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (Boolean.class == 0) {
            // goto LABEL_67;
        }
        v22 = env;
        v370 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v25 = env;
        if (Class.class == 0) {
            // goto LABEL_156;
        }
        v96 = NativeSupport.raw(a1, 3, Class.class, 0);
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_156;
        }
        NativeSupport.raw(a1, v96, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_67;
        }
        v22 = env;
        v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v96[1] = v101;
        v96[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_67;
        }
        v105 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        v25 = env;
        v107 = NativeSupport.raw(a1, 3, Object.class, 0, v96, v86);
        v107[0] = v78;
        v107[1] = "\u00dc";
        v107[2] = v105;
        v369 = InternalUtil.invokeMethodHandle();
        v369 = InternalUtil.spreadOf();
        v113 = NewGlobalRef(v369);
        v369 = sub_46EF4360ED20(a1, 38981, v113);
        // label LABEL_22:
        v25 = env;
        v26 = NativeSupport.raw(a1, 3, Object.class, 0);
        v26[0] = v23;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v38 = v36.booleanValue();
        if ((v20 == 0) || (v38 != 0)) {
            return false;
        }
        if (self == 0) {
            v274 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_316;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_264;
            }
        }
        if (hi.class == 0) {
            // goto LABEL_264;
        }
        v274 = env;
        v275 = NativeSupport.raw(a1, self, self.X);
        if (NativeSupport.hasException()) {
            // goto LABEL_264;
        }
        if (((int)(NativeSupport.raw(38985, v369))) != 0) {
            // goto LABEL_247;
        }
        // label LABEL_264:
        v293 = NativeSupport.exceptionOccurred();
        // label LABEL_317:
        v354 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_194;
        }
        if ((NativeSupport.raw(a1, v293, Pl.class)) == 0) {
            v312 = env;
            // label LABEL_285:
            if ((NativeSupport.raw(a1, v293, Pl.class)) == 0) {
                // goto LABEL_194;
            }
            // goto LABEL_180;
        }
        // goto LABEL_118;
        v277 = env;
        if (Class.class == 0) {
            // goto LABEL_321;
        }
        v319 = NativeSupport.raw(a1, 3, Class.class, 0);
        v277 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v319, 0, MethodHandles.Lookup.class);
        v277 = env;
        if (String.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v319, 1, String.class);
        v277 = env;
        if (MethodType.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v319, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_264;
        }
        v325 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_264;
        }
        // goto LABEL_264;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_264;
        }
        v327 = env;
        if (self.findStatic == 0) {
            v293 = NativeSupport.raw(a1);
            // goto LABEL_317;
        }
        NativeSupport.raw(a1, "f");
        v317.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_264;
        }
        if (Boolean.class == 0) {
            // goto LABEL_264;
        }
        v274 = env;
        v370 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v277 = env;
        if (Class.class == 0) {
            // goto LABEL_321;
        }
        v334 = NativeSupport.raw(a1, 3, Class.class, 0);
        v277 = env;
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v334, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_264;
        }
        v274 = env;
        v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v334[1] = v340;
        v334[2] = Long.TYPE;
        v344 = MethodType.methodType();
        v277 = env;
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v346 = NativeSupport.raw(a1, 3, Object.class, 0, v334, v325);
        v346[0] = v317;
        v346[1] = "\u00dc";
        v346[2] = v344;
        v369 = InternalUtil.invokeMethodHandle();
        v369 = InternalUtil.spreadOf();
        v352 = NewGlobalRef(v369);
        v369 = sub_46EF4360ED20(a1, 38985, v352);
        // label LABEL_247:
        v277 = env;
        v279 = NativeSupport.raw(a1, 3, Object.class, 0);
        v279[0] = v275;
        v285 = Long.valueOf();
        v279[1] = v285;
        v286 = Long.valueOf();
        v279[2] = v286;
        v290 = InternalUtil.invokeSpread();
        v290.booleanValue();
        return false;
        // goto LABEL_264;
        // label LABEL_321:
        v293 = NativeSupport.raw(a1);
        // goto LABEL_317;
        // goto LABEL_264;
        // label LABEL_316:
        v293 = NativeSupport.raw(a1);
        // goto LABEL_317;
        // goto LABEL_67;
        // goto LABEL_156;
        // goto LABEL_67;
        // goto LABEL_156;
        // label LABEL_97:
        v76 = NativeSupport.raw(a1);
        // goto LABEL_98;
    }

    // native EA: 0x46ef3a0cde70  ((JLa/Pg;)Z)
    // lift confidence: low
    private boolean n(long arg0, Pg arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            long v25;
            long v26;
            long v28;
            long v30;
            long v36;
            long v37;
            long v41;
            byte v43;
            long v45;
            long v46;
            long v52;
            long v53;
            long v57;
            long v59;
            long v60;
            long v62;
            long v65;
            long v71;
            long v73;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v100;
            long v102;
            long v105;
            long v108;
            long v112;
            long v119;
            long v122;
            long v127;
            long v131;
            long v133;
            long v139;
            long v142;
            byte v163;
            long v174;
            long v249;
            long v251;
            long v258;
            long v263;
            long v267;
            long v270;
            long v273;
            long v275;
            long v281;
            long v293;
            long v299;
            long v300;
            long v304;
            long v307;
            long v309;
            long v312;
            long v315;
            long v323;
            long v330;
            long v333;
            long v335;
            long v341;
            long v349;
            long v354;
            long v355;
            long v356;
            long v357;

        if (((int)(NativeSupport.raw(38988, v354))) == 0) {
            v62 = Object.lookup();
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v71 = env;
            NativeSupport.raw(a1, v65, 2, MethodType.class);
            v73 = MethodType.methodType();
            v62.findStatic();
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v62;
            v90[1] = "\u00ba";
            v90[2] = v88;
            v354 = InternalUtil.invokeMethodHandle();
            v354 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v354);
            v354 = sub_46EF4360ED20(a1, 38988, v96);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v23 = v21.intValue();
        if (self == 0) {
            v25 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_108;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
        }
        if (hi.class == 0) {
            // goto LABEL_78;
        }
        v25 = env;
        v26 = NativeSupport.raw(a1, self, self._D);
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (((int)(NativeSupport.raw(38989, v354))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_78:
        v98 = NativeSupport.exceptionOccurred();
        // goto LABEL_109;
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_151;
        }
        v102 = NativeSupport.raw(a1, 3, Class.class, 0);
        v28 = env;
        // label LABEL_151:
        v98 = NativeSupport.raw(a1);
        // goto LABEL_109;
        NativeSupport.raw(a1, MethodType.methodType, 2, v105);
        if (methodType == 0) {
            // goto LABEL_78;
        }
        v108 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (hi.class == 0) {
            // goto LABEL_78;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_78;
        }
        v112 = env;
        NativeSupport.raw(a1, "f");
        v356 = v100.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (Boolean.class == 0) {
            // goto LABEL_78;
        }
        v25 = env;
        v357 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_151;
        }
        v119 = NativeSupport.raw(a1, 4, Class.class, 0);
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v119, 0, Object.class);
        v122 = env;
        NativeSupport.raw(a1, v119, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_78;
        }
        v25 = env;
        v127 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v119[2] = v127;
        v119[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_78;
        }
        v131 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        v28 = env;
        v133 = NativeSupport.raw(a1, 3, Object.class, 0, v119, v108);
        v133[0] = v100;
        v133[1] = "\u00dc";
        v133[2] = v131;
        v354 = InternalUtil.invokeMethodHandle();
        v354 = InternalUtil.spreadOf();
        v139 = NewGlobalRef(v354);
        v354 = sub_46EF4360ED20(a1, 38989, v139);
        // label LABEL_22:
        v28 = env;
        v30 = NativeSupport.raw(a1, 4, Object.class, 0);
        v30[0] = v26;
        v30[1] = arg1;
        v36 = Long.valueOf();
        v30[2] = v36;
        v37 = Long.valueOf();
        v30[3] = v37;
        v41 = InternalUtil.invokeSpread();
        v43 = v41.booleanValue();
        if ((v23 == 0) || (v43 == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(38992, v354))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_126;
            }
            if (lookup == 0) {
                // goto LABEL_126;
            }
            v249 = Object.lookup();
            // goto LABEL_126;
            v45 = env;
            if (Class.class == 0) {
                // goto LABEL_291;
            }
            v251 = NativeSupport.raw(a1, 3, Class.class, 0);
            v45 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
            v45 = env;
            if (String.class == 0) {
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, v251, 1, String.class);
            v45 = env;
            if (MethodType.class == 0) {
                // goto LABEL_291;
            }
            NativeSupport.raw(a1, v251, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_126;
            }
            v258 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v174 = env;
            if (self.findStatic == 0) {
                // goto LABEL_292;
            }
            v349 = NativeSupport.raw(a1, "f");
            v355 = v249.findStatic();
            // goto LABEL_126;
            v45 = env;
            if (Class.class == 0) {
                // goto LABEL_291;
            }
            v263 = NativeSupport.raw(a1, 2, Class.class, 0, v349, v258);
            if (Long.class == 0) {
                // goto LABEL_126;
            }
            v267 = env;
            if (Long.TYPE == 0) {
                // label LABEL_293:
                v60 = NativeSupport.raw(a1);
                // label LABEL_127:
                v142 = env;
                v163 = NativeSupport.raw(a1, v60, Pl.class);
                // goto LABEL_129;
                // goto LABEL_172;
            }
            v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v263[0] = v270;
            v263[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_126;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v45 = env;
            if (Object.class == 0) {
                // goto LABEL_291;
            }
            v275 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
            v275[0] = v249;
            v275[1] = "\u00f8";
            v275[2] = v273;
            if (InternalUtil.class == 0) {
                // goto LABEL_126;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_126;
            }
            v354 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_126;
            }
            v354 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v281 = NewGlobalRef(v354);
            v354 = sub_46EF4360ED20(a1, 38992, v281);
        }
        v45 = env;
        if (Object.class == 0) {
            // goto LABEL_291;
        }
        v46 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_126;
        }
        v52 = Long.valueOf();
        v46[0] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v53 = Long.valueOf();
        v46[1] = v53;
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_126;
        }
        v57 = InternalUtil.invokeSpread();
        v59 = env;
        if (NativeSupport.hasException()) {
            v60 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_126;
        }
        if (((int)(NativeSupport.raw(38995, v354))) != 0) {
            // label LABEL_248:
            v45 = env;
            v293 = NativeSupport.raw(a1, 4, Object.class, 0, v46);
            v293[0] = arg1;
            v293[1] = v57;
            v299 = Long.valueOf();
            v293[2] = v299;
            v300 = Long.valueOf();
            v293[3] = v300;
            v304 = InternalUtil.invokeSpread();
            v304.booleanValue();
            return false;
            // goto LABEL_126;
            // goto LABEL_291;
        }
        // label LABEL_126:
        v60 = NativeSupport.exceptionOccurred();
        // goto LABEL_127;
        v45 = env;
        if (Class.class == 0) {
            // goto LABEL_291;
        }
        v309 = NativeSupport.raw(a1, 3, Class.class, 0);
        v45 = env;
        // label LABEL_291:
        v60 = NativeSupport.raw(a1);
        // goto LABEL_127;
        NativeSupport.raw(a1, v309, 2, v312);
        if (methodType == 0) {
            // goto LABEL_126;
        }
        v315 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        // goto LABEL_126;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_126;
        }
        v174 = env;
        NativeSupport.raw(a1, "f");
        v356 = v307.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (Boolean.class == 0) {
            // goto LABEL_126;
        }
        v267 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v45 = env;
        if (Class.class == 0) {
            // goto LABEL_291;
        }
        v323 = NativeSupport.raw(a1, 4, Class.class, 0);
        v45 = env;
        if (Object.class == 0) {
            // goto LABEL_291;
        }
        NativeSupport.raw(a1, v323, 0, Object.class);
        v323[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v267 = env;
        v330 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v323[2] = v330;
        v323[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_126;
        }
        v333 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v45 = env;
        v335 = NativeSupport.raw(a1, 3, Object.class, 0, v323, v315);
        v335[0] = v307;
        v335[1] = "\u00dc";
        v335[2] = v333;
        v354 = InternalUtil.invokeMethodHandle();
        v354 = InternalUtil.spreadOf();
        v341 = NewGlobalRef(v354);
        v354 = sub_46EF4360ED20(a1, 38995, v341);
        // goto LABEL_248;
        // goto LABEL_126;
        // goto LABEL_291;
        // goto LABEL_293;
        // label LABEL_292:
        v60 = NativeSupport.raw(a1);
        // goto LABEL_127;
        // goto LABEL_78;
        // goto LABEL_151;
        // goto LABEL_78;
        // goto LABEL_151;
        // label LABEL_108:
        v98 = NativeSupport.raw(a1);
        // goto LABEL_109;
    }

    // native EA: 0x46ef3a0d1880  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean u(Object[] arg0) {
            byte v13;
            long v16;
            long v22;
            long v27;
            long v28;
            long v29;
            long v33;
            int v35;
            long v37;
            long v42;
            long v43;
            long v48;
            long v53;
            long v54;
            long v58;
            long v61;
            long v66;
            long v67;
            long v73;
            long v79;
            long v83;
            long v86;
            long v95;
            long v97;
            long v101;
            long v104;
            long v109;
            long v110;
            long v115;
            long v121;
            long v128;
            long v137;
            long v139;
            long v143;
            long v145;
            long v151;
            long v152;
            long v156;
            long v158;
            long v164;
            long v170;
            long v178;
            long v180;
            long v184;
            long v186;
            long v191;
            long v192;
            long v196;
            long v198;
            long v204;
            long v210;
            long v218;
            long v220;
            long v224;
            long v226;
            long v231;
            long v232;
            long v236;
            long v238;
            long v244;
            long v250;
            long v258;
            long v260;
            long v264;
            long v266;
            long v271;
            long v272;
            long v276;
            long v278;
            long v284;
            long v290;
            long v299;
            long v301;
            long v305;
            long v308;
            long v313;
            long v314;
            long v318;
            long v320;
            long v326;
            long v332;
            long v342;
            long v344;
            long v348;
            long v353;
            long v358;
            long v359;
            long v363;
            long v365;
            long v371;
            long v377;
            long v385;
            long v387;
            long v391;
            long v393;
            long v398;
            long v399;
            long v403;
            long v405;
            long v411;
            long v416;
            long v425;
            long v427;
            long v431;
            long v434;
            long v439;
            long v440;
            long v444;
            long v446;
            long v452;
            long v457;
            long v467;
            long v469;
            long v473;
            long v477;
            long v482;
            long v483;
            long v487;
            long v490;
            long v495;
            long v502;
            long v508;
            long v511;
            long v513;
            long v519;
            long v521;
            long v523;
            long v529;
            long v534;
            long v537;
            long v545;
            long v547;
            long v553;
            long v555;
            long v557;
            long v560;
            long v565;
            long v572;
            long v578;
            long v581;
            long v583;
            long v587;
            long v590;
            long v593;
            long v598;
            long v601;
            long v604;
            long v612;
            long v614;
            long v618;
            long v622;
            long v624;
            long v626;
            long v627;
            long v633;
            long v635;
            long v639;
            long v644;
            long v646;
            long v649;
            long v651;
            long v657;
            long v659;
            long v665;
            long v666;
            long v671;
            long v674;
            long v676;
            long v682;
            long v687;
            long v692;
            long v695;
            long v697;
            long v703;
            long v705;
            long v711;
            long v712;
            long v716;
            long v718;
            byte v719;
            long v722;
            long v725;
            long v727;
            long v728;
            long v731;
            long v735;
            long v737;
            long v742;
            long v743;
            long v748;
            long v750;
            long v753;
            long v755;
            long v761;
            long v763;
            long v765;
            long v766;
            long v772;
            long v774;
            long v778;
            long v783;
            long v785;
            long v788;
            long v790;
            long v796;
            long v798;
            long v804;
            long v805;
            long v810;
            long v813;
            long v815;
            long v821;
            long v826;
            long v832;
            long v835;
            long v837;
            long v843;
            long v846;
            long v852;
            long v853;
            long v858;
            long v859;
            long v860;
            byte v862;
            long v863;
            long v865;
            long v871;
            long v872;
            long v876;
            long v878;
            long v880;
            long v882;
            long v885;
            long v888;
            long v896;
            long v903;
            long v906;
            long v908;
            long v914;
            long v918;
            long v924;
            long v925;
            long v929;
            long v932;
            long v934;
            long v936;
            long v943;
            long v948;
            long v957;
            long v959;
            long v965;
            long v967;
            long v972;
            long v973;
            long v978;
            long v981;
            long v983;
            long v990;
            long v995;
            long v1004;
            long v1006;
            long v1012;
            long v1014;
            long v1019;
            long v1020;
            long v1024;
            long v1061;
            long v1063;
            long v1064;
            long v1066;
            long v1068;
            long v1077;
            long v1078;
            long v1079;
            long v1080;
            long v1081;
            long v1082;
            long v1083;
            long v1084;
            long v1085;

        if (arg0 == 0) {
            // label LABEL_423:
            // goto LABEL_424;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_424;
        }
        if ((arg0[1] instanceof mK) != 0) {
            if (arg0.length <= 0) {
                // goto LABEL_3;
            }
            v13 = arg0[0] instanceof Long;
            if (v13 != 0) {
                if (arg0[0] != 0) {
                    v16 = arg0[0].longValue();
                    if (((int)(NativeSupport.raw(38993, v1077))) == 0) {
                        v1083 = Object.lookup();
                        return false;
                        v487 = new Class[3];
                        v490 = env;
                        NativeSupport.raw(a1, v487, 0, MethodHandles.Lookup.class);
                        v487[1] = String.class;
                        v487[2] = MethodType.class;
                        v495 = MethodType.methodType();
                        v1083.findStatic();
                        v502 = new Class[2];
                        v508 = GetStaticObjectField(Long.class);
                        v502[0] = v508;
                        v502[1] = Long.TYPE;
                        v511 = MethodType.methodType();
                        v513 = new Object[3];
                        v513[0] = v1083;
                        v513[1] = "\u00ba";
                        v513[2] = v511;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v519 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 38993, v519);
                    }
                    v22 = new Object[2];
                    v27 = Long.valueOf();
                    v22[0] = v27;
                    v28 = v16 ^ hi.cb;
                    v29 = Long.valueOf();
                    v22[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v35 = v33.intValue();
                    return false;
                    if (((int)(NativeSupport.raw(38998, v1077))) == 0) {
                        v521 = Object.lookup();
                        return false;
                        v523 = new Class[3];
                        v523[0] = MethodHandles.Lookup.class;
                        v523[1] = String.class;
                        v523[2] = MethodType.class;
                        v529 = MethodType.methodType();
                        return false;
                        v521.findStatic();
                        return false;
                        v534 = new Class[3];
                        v537 = env;
                        NativeSupport.raw(a1, v534, 0, Object.class);
                        v534[1] = Long.TYPE;
                        v534[2] = Long.TYPE;
                        v545 = MethodType.methodType();
                        v547 = new Object[3];
                        v547[0] = v521;
                        v547[1] = "\u00dc";
                        v547[2] = v545;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v553 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 38998, v553);
                    }
                    v37 = new Object[3];
                    v37[0] = arg0[1];
                    v42 = Long.valueOf();
                    v37[1] = v42;
                    v43 = Long.valueOf();
                    v37[2] = v43;
                    v1083 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39000, v1077))) == 0) {
                        v555 = Object.lookup();
                        return false;
                        v557 = new Class[3];
                        v560 = env;
                        NativeSupport.raw(a1, v557, 0, MethodHandles.Lookup.class);
                        v557[1] = String.class;
                        v557[2] = MethodType.class;
                        v565 = MethodType.methodType();
                        v1080 = v555.findStatic();
                        v572 = new Class[2];
                        v578 = GetStaticObjectField(Long.class);
                        v572[0] = v578;
                        v572[1] = Long.TYPE;
                        v581 = MethodType.methodType();
                        v583 = new Object[3];
                        v583[0] = v555;
                        v583[1] = "\u00f8";
                        v583[2] = v581;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v587 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39000, v587);
                    }
                    v48 = new Object[2];
                    v53 = Long.valueOf();
                    v48[0] = v53;
                    v54 = Long.valueOf();
                    v48[1] = v54;
                    v58 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39001, v1077))) == 0) {
                        v1078 = Object.lookup();
                        v590 = new Class[3];
                        v593 = env;
                        NativeSupport.raw(a1, v590, 0, MethodHandles.Lookup.class);
                        v590[1] = String.class;
                        v590[2] = MethodType.class;
                        v598 = MethodType.methodType();
                        v1081 = v1078.findStatic();
                        v601 = new Class[3];
                        v604 = env;
                        NativeSupport.raw(a1, v601, 0, Object.class);
                        v601[1] = Long.TYPE;
                        v601[2] = Long.TYPE;
                        v612 = MethodType.methodType();
                        v614 = new Object[3];
                        v614[0] = v1078;
                        v614[1] = "\u00dc";
                        v614[2] = v612;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v618 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39001, v618);
                    }
                    v61 = new Object[3];
                    v61[0] = v58;
                    v66 = Long.valueOf();
                    v61[1] = v66;
                    v67 = Long.valueOf();
                    v61[2] = v67;
                    v1078 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39002, v1077))) == 0) {
                        v1080 = Object.lookup();
                        v73 = new Class[3];
                        v73[0] = MethodHandles.Lookup.class;
                        v73[1] = String.class;
                        v73[2] = MethodType.class;
                        v79 = MethodType.methodType();
                        v1079 = v1080.findStatic();
                        v83 = new Class[3];
                        v86 = env;
                        NativeSupport.raw(a1, v83, 0, Object.class);
                        v83[1] = Long.TYPE;
                        v83[2] = Long.TYPE;
                        v95 = MethodType.methodType();
                        v97 = new Object[3];
                        v97[0] = v1080;
                        v97[1] = "\u00dc";
                        v97[2] = v95;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v101 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39002, v101);
                    }
                    v104 = new Object[3];
                    v104[0] = v1078;
                    v109 = Long.valueOf();
                    v104[1] = v109;
                    v110 = Long.valueOf();
                    v104[2] = v110;
                    v1080 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39003, v1077))) == 0) {
                        v1079 = Object.lookup();
                        return false;
                        v115 = new Class[3];
                        v115[0] = MethodHandles.Lookup.class;
                        v115[1] = String.class;
                        v115[2] = MethodType.class;
                        v121 = MethodType.methodType();
                        v1079 = v1079.findStatic();
                        v128 = new Class[3];
                        v128[0] = Object.class;
                        v128[1] = Long.TYPE;
                        v128[2] = Long.TYPE;
                        v137 = MethodType.methodType();
                        v139 = new Object[3];
                        v139[0] = v1079;
                        v139[1] = "\u00dc";
                        v139[2] = v137;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v143 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39003, v143);
                    }
                    v145 = new Object[3];
                    v145[0] = arg0[1];
                    v151 = Long.valueOf();
                    v145[1] = v151;
                    v152 = Long.valueOf();
                    v145[2] = v152;
                    v1079 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39005, v1077))) == 0) {
                        v156 = Object.lookup();
                        return false;
                        v158 = new Class[3];
                        v158[0] = MethodHandles.Lookup.class;
                        v158[1] = String.class;
                        v158[2] = MethodType.class;
                        v164 = MethodType.methodType();
                        return false;
                        v1081 = v156.findStatic();
                        return false;
                        v170 = new Class[2];
                        v170[0] = Long.TYPE;
                        v170[1] = Long.TYPE;
                        v178 = MethodType.methodType();
                        v180 = new Object[3];
                        v180[0] = v156;
                        v180[1] = "\u00f8";
                        v180[2] = v178;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v184 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39005, v184);
                    }
                    v186 = new Object[2];
                    v191 = Long.valueOf();
                    v186[0] = v191;
                    v192 = Long.valueOf();
                    v186[1] = v192;
                    v1081 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39007, v1077))) == 0) {
                        v196 = Object.lookup();
                        return false;
                        v198 = new Class[3];
                        v198[0] = MethodHandles.Lookup.class;
                        v198[1] = String.class;
                        v198[2] = MethodType.class;
                        v204 = MethodType.methodType();
                        return false;
                        v1082 = v196.findStatic();
                        return false;
                        v210 = new Class[2];
                        v210[0] = Long.TYPE;
                        v210[1] = Long.TYPE;
                        v218 = MethodType.methodType();
                        v220 = new Object[3];
                        v220[0] = v196;
                        v220[1] = "\u00f8";
                        v220[2] = v218;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v224 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39007, v224);
                    }
                    v226 = new Object[2];
                    v231 = Long.valueOf();
                    v226[0] = v231;
                    v232 = Long.valueOf();
                    v226[1] = v232;
                    v1082 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39008, v1077))) == 0) {
                        v236 = Object.lookup();
                        return false;
                        v238 = new Class[3];
                        v238[0] = MethodHandles.Lookup.class;
                        v238[1] = String.class;
                        v238[2] = MethodType.class;
                        v244 = MethodType.methodType();
                        return false;
                        v1084 = v236.findStatic();
                        return false;
                        v250 = new Class[2];
                        v250[0] = Long.TYPE;
                        v250[1] = Long.TYPE;
                        v258 = MethodType.methodType();
                        v260 = new Object[3];
                        v260[0] = v236;
                        v260[1] = "\u00f8";
                        v260[2] = v258;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v264 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39008, v264);
                    }
                    v266 = new Object[2];
                    v271 = Long.valueOf();
                    v266[0] = v271;
                    v272 = Long.valueOf();
                    v266[1] = v272;
                    v1084 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39009, v1077))) == 0) {
                        v276 = Object.lookup();
                        return false;
                        v278 = new Class[3];
                        v278[0] = MethodHandles.Lookup.class;
                        v278[1] = String.class;
                        v278[2] = MethodType.class;
                        v284 = MethodType.methodType();
                        return false;
                        v1085 = v276.findStatic();
                        return false;
                        v290 = new Class[3];
                        v290[0] = Object.class;
                        v290[1] = Long.TYPE;
                        v290[2] = Long.TYPE;
                        v299 = MethodType.methodType();
                        v301 = new Object[3];
                        v301[0] = v276;
                        v301[1] = "\u00dc";
                        v301[2] = v299;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v305 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39009, v305);
                    }
                    v308 = new Object[3];
                    v308[0] = v1084;
                    v313 = Long.valueOf();
                    v308[1] = v313;
                    v314 = Long.valueOf();
                    v308[2] = v314;
                    v1084 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39010, v1077))) == 0) {
                        v318 = Object.lookup();
                        return false;
                        v320 = new Class[3];
                        v320[0] = MethodHandles.Lookup.class;
                        v320[1] = String.class;
                        v320[2] = MethodType.class;
                        v326 = MethodType.methodType();
                        return false;
                        v1085 = v318.findStatic();
                        return false;
                        v332 = new Class[7];
                        v332[0] = Object.class;
                        v332[1] = Object.class;
                        v332[2] = Object.class;
                        v332[3] = Object.class;
                        v332[4] = Object.class;
                        v332[5] = Long.TYPE;
                        v332[6] = Long.TYPE;
                        v342 = MethodType.methodType();
                        v344 = new Object[3];
                        v344[0] = v318;
                        v344[1] = "\u00ba";
                        v344[2] = v342;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v348 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39010, v348);
                    }
                    v353 = new Object[7];
                    v353[0] = v1080;
                    v353[1] = v1079;
                    v353[2] = v1081;
                    v353[3] = v1082;
                    v353[4] = v1084;
                    v358 = Long.valueOf();
                    v353[5] = v358;
                    v359 = Long.valueOf();
                    v353[6] = v359;
                    v1080 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39011, v1077))) == 0) {
                        v363 = Object.lookup();
                        return false;
                        v365 = new Class[3];
                        v365[0] = MethodHandles.Lookup.class;
                        v365[1] = String.class;
                        v365[2] = MethodType.class;
                        v371 = MethodType.methodType();
                        return false;
                        v1079 = v363.findStatic();
                        return false;
                        v377 = new Class[2];
                        v377[0] = Long.TYPE;
                        v377[1] = Long.TYPE;
                        v385 = MethodType.methodType();
                        v387 = new Object[3];
                        v387[0] = v363;
                        v387[1] = "\u00f8";
                        v387[2] = v385;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v391 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39011, v391);
                    }
                    v393 = new Object[2];
                    v398 = Long.valueOf();
                    v393[0] = v398;
                    v399 = Long.valueOf();
                    v393[1] = v399;
                    v1079 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39013, v1077))) == 0) {
                        v403 = Object.lookup();
                        return false;
                        v405 = new Class[3];
                        v405[0] = MethodHandles.Lookup.class;
                        v405[1] = String.class;
                        v405[2] = MethodType.class;
                        v411 = MethodType.methodType();
                        return false;
                        v1081 = v403.findStatic();
                        return false;
                        v416 = new Class[3];
                        v416[0] = Object.class;
                        v416[1] = Long.TYPE;
                        v416[2] = Long.TYPE;
                        v425 = MethodType.methodType();
                        v427 = new Object[3];
                        v427[0] = v403;
                        v427[1] = "\u00dc";
                        v427[2] = v425;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v431 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39013, v431);
                    }
                    v434 = new Object[3];
                    v434[0] = v1079;
                    v439 = Long.valueOf();
                    v434[1] = v439;
                    v440 = Long.valueOf();
                    v434[2] = v440;
                    v1079 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(39014, v1077))) == 0) {
                        v444 = Object.lookup();
                        return false;
                        v446 = new Class[3];
                        v446[0] = MethodHandles.Lookup.class;
                        v446[1] = String.class;
                        v446[2] = MethodType.class;
                        v452 = MethodType.methodType();
                        return false;
                        v1081 = v444.findStatic();
                        return false;
                        v457 = new Class[4];
                        v457[0] = Object.class;
                        v457[1] = Object.class;
                        v457[2] = Long.TYPE;
                        v457[3] = Long.TYPE;
                        v467 = MethodType.methodType();
                        v469 = new Object[3];
                        v469[0] = v444;
                        v469[1] = "\u00dc";
                        v469[2] = v467;
                        v1077 = InternalUtil.invokeMethodHandle();
                        v1077 = InternalUtil.spreadOf();
                        v473 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39014, v473);
                    }
                    v477 = new Object[4];
                    v477[0] = v1079;
                    v477[1] = v1080;
                    v482 = Long.valueOf();
                    v477[2] = v482;
                    v483 = Long.valueOf();
                    v477[3] = v483;
                    v622 = InternalUtil.invokeSpread();
                    if ((v28 <= 0) || (v35 == 0)) {
                        // goto LABEL_661;
                    }
                    if (((int)(NativeSupport.raw(39016, v1077))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_626;
                        }
                        if (lookup == 0) {
                            // goto LABEL_626;
                        }
                        v624 = Object.lookup();
                        // goto LABEL_626;
                        v626 = env;
                        if (Class.class == 0) {
                            // goto LABEL_625;
                        }
                        v627 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v626 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_625;
                        }
                        NativeSupport.raw(a1, v627, 0, MethodHandles.Lookup.class);
                        v626 = env;
                        if (String.class == 0) {
                            // goto LABEL_625;
                        }
                        NativeSupport.raw(a1, v627, 1, String.class);
                        v626 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_625;
                        }
                        NativeSupport.raw(a1, v627, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_626;
                        }
                        v633 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_626;
                        }
                        // goto LABEL_626;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_626;
                        }
                        v635 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_624;
                        }
                        v1061 = NativeSupport.raw(a1, "f");
                        v1080 = v624.findStatic();
                        // goto LABEL_626;
                        v626 = env;
                        if (Class.class == 0) {
                            // goto LABEL_625;
                        }
                        v639 = NativeSupport.raw(a1, 3, Class.class, 0, v1061, v633);
                        v626 = env;
                        if (Object.class == 0) {
                            // goto LABEL_625;
                        }
                        NativeSupport.raw(a1, v639, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_626;
                        }
                        v644 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_628;
                        }
                        v646 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v639[1] = v646;
                        v639[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_626;
                        }
                        v649 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_626;
                        }
                        v626 = env;
                        if (Object.class == 0) {
                            // goto LABEL_625;
                        }
                        v651 = NativeSupport.raw(a1, 3, Object.class, 0, v639);
                        v651[0] = v624;
                        v651[1] = "\u00dc";
                        v651[2] = v649;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_626;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_626;
                        }
                        v1077 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_626;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_626;
                        }
                        v1077 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_626;
                        }
                        v657 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39016, v657);
                    }
                    v626 = env;
                    if (Object.class == 0) {
                        // goto LABEL_625;
                    }
                    v659 = NativeSupport.raw(a1, 3, Object.class, 0, v477);
                    v659[0] = v622;
                    if (Long.class == 0) {
                        // goto LABEL_626;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_626;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_626;
                    }
                    v665 = Long.valueOf();
                    v659[1] = v665;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_626;
                    }
                    v666 = Long.valueOf();
                    v659[2] = v666;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_626;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_626;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_626;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_626;
                    }
                    v1080 = InternalUtil.invokeSpread();
                    v671 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_623:
                        v718 = NativeSupport.raw(a1);
                        // goto LABEL_629;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_626;
                    }
                    if (((int)(NativeSupport.raw(39017, v1077))) != 0) {
                        // goto LABEL_613;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_626;
                    }
                    if (lookup == 0) {
                        // goto LABEL_626;
                    }
                    v674 = Object.lookup();
                    // goto LABEL_626;
                    v626 = env;
                    if (Class.class == 0) {
                        // goto LABEL_625;
                    }
                    v676 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v626 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_625;
                    }
                    NativeSupport.raw(a1, v676, 0, MethodHandles.Lookup.class);
                    v626 = env;
                    if (String.class == 0) {
                        // goto LABEL_625;
                    }
                    NativeSupport.raw(a1, v676, 1, String.class);
                    v626 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_625;
                    }
                    NativeSupport.raw(a1, v676, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_626;
                    }
                    v682 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_626;
                    }
                    // goto LABEL_626;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_626;
                    }
                    v635 = env;
                    v1063 = NativeSupport.raw(a1, "f");
                    v1079 = v674.findStatic();
                    // goto LABEL_626;
                    v626 = env;
                    if (Class.class == 0) {
                        // goto LABEL_625;
                    }
                    v687 = NativeSupport.raw(a1, 2, Class.class, 0, v1063, v682);
                    if (Long.class == 0) {
                        // goto LABEL_626;
                    }
                    v644 = env;
                    v692 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v687[0] = v692;
                    v687[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_626;
                    }
                    v695 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_626;
                    }
                    v626 = env;
                    if (Object.class == 0) {
                        // goto LABEL_625;
                    }
                    v697 = NativeSupport.raw(a1, 3, Object.class, 0, v687);
                    v697[0] = v674;
                    v697[1] = "\u00f8";
                    v697[2] = v695;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_626;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_626;
                    }
                    v1077 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_626;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_626;
                    }
                    v1077 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_626;
                    }
                    v703 = NewGlobalRef(v1077);
                    v1077 = sub_46EF4360ED20(a1, 39017, v703);
                    // label LABEL_613:
                    v626 = env;
                    v705 = NativeSupport.raw(a1, 2, Object.class, 0, v659);
                    v711 = Long.valueOf();
                    v705[0] = v711;
                    v712 = Long.valueOf();
                    v705[1] = v712;
                    v716 = InternalUtil.invokeSpread();
                    v671 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_623;
                    }
                    v719 = NativeSupport.raw(a1);
                    v644 = env;
                    if (v719 != 0) {
                        // goto LABEL_628;
                    }
                    if ((NativeSupport.raw(a1, v1080, v716)) == 0) {
                        return false;
                    }
                    // label LABEL_661:
                    if (((int)(NativeSupport.raw(39025, v1077))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_805;
                        }
                        if (lookup == 0) {
                            // goto LABEL_805;
                        }
                        v763 = Object.lookup();
                        // goto LABEL_805;
                        v765 = env;
                        if (Class.class == 0) {
                            // goto LABEL_808;
                        }
                        v766 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v765 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_808;
                        }
                        NativeSupport.raw(a1, v766, 0, MethodHandles.Lookup.class);
                        v765 = env;
                        if (String.class == 0) {
                            // goto LABEL_808;
                        }
                        NativeSupport.raw(a1, v766, 1, String.class);
                        v765 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_808;
                        }
                        NativeSupport.raw(a1, v766, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_805;
                        }
                        v772 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_805;
                        }
                        // goto LABEL_805;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_805;
                        }
                        v774 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_806;
                        }
                        v1066 = NativeSupport.raw(a1, "f");
                        v1080 = v763.findStatic();
                        // goto LABEL_805;
                        v765 = env;
                        if (Class.class == 0) {
                            // goto LABEL_808;
                        }
                        v778 = NativeSupport.raw(a1, 3, Class.class, 0, v1066, v772);
                        v765 = env;
                        if (Object.class == 0) {
                            // goto LABEL_808;
                        }
                        NativeSupport.raw(a1, v778, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_805;
                        }
                        v783 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_807;
                        }
                        v785 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v778[1] = v785;
                        v778[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_805;
                        }
                        v788 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_805;
                        }
                        v765 = env;
                        if (Object.class == 0) {
                            // goto LABEL_808;
                        }
                        v790 = NativeSupport.raw(a1, 3, Object.class, 0, v778);
                        v790[0] = v763;
                        v790[1] = "\u00dc";
                        v790[2] = v788;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_805;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_805;
                        }
                        v1077 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_805;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_805;
                        }
                        v1077 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_805;
                        }
                        v796 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39025, v796);
                    }
                    v765 = env;
                    if (Object.class == 0) {
                        // goto LABEL_808;
                    }
                    v798 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v798[0] = v622;
                    if (Long.class == 0) {
                        // goto LABEL_805;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_805;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_805;
                    }
                    v804 = Long.valueOf();
                    v798[1] = v804;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_805;
                    }
                    v805 = Long.valueOf();
                    v798[2] = v805;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_805;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_805;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_805;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_805;
                    }
                    v1078 = InternalUtil.invokeSpread();
                    v810 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_740:
                        v858 = NativeSupport.raw(a1);
                        // goto LABEL_809;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_805;
                    }
                    if (((int)(NativeSupport.raw(39029, v1077))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_805;
                        }
                        if (lookup == 0) {
                            // goto LABEL_805;
                        }
                        v813 = Object.lookup();
                        // goto LABEL_805;
                        v765 = env;
                        if (Class.class == 0) {
                            // goto LABEL_808;
                        }
                        v815 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v765 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_808;
                        }
                        NativeSupport.raw(a1, v815, 0, MethodHandles.Lookup.class);
                        v765 = env;
                        if (String.class == 0) {
                            // goto LABEL_808;
                        }
                        NativeSupport.raw(a1, v815, 1, String.class);
                        v765 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_808;
                        }
                        NativeSupport.raw(a1, v815, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_805;
                        }
                        v821 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_805;
                        }
                        // goto LABEL_805;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_805;
                        }
                        v774 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_806;
                        }
                        v1068 = NativeSupport.raw(a1, "f");
                        v1080 = v813.findStatic();
                        // goto LABEL_805;
                        v765 = env;
                        if (Class.class == 0) {
                            // goto LABEL_808;
                        }
                        v826 = NativeSupport.raw(a1, 3, Class.class, 0, v1068, v821);
                        v765 = env;
                        if (Object.class == 0) {
                            // goto LABEL_808;
                        }
                        NativeSupport.raw(a1, v826, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_805;
                        }
                        v783 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_807;
                        }
                        v832 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v826[1] = v832;
                        v826[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_805;
                        }
                        v835 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_805;
                        }
                        v765 = env;
                        if (Object.class == 0) {
                            // goto LABEL_808;
                        }
                        v837 = NativeSupport.raw(a1, 3, Object.class, 0, v826);
                        v837[0] = v813;
                        v837[1] = "\u00dc";
                        v837[2] = v835;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_805;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_805;
                        }
                        v1077 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_805;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_805;
                        }
                        v1077 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_805;
                        }
                        v843 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39029, v843);
                    }
                    v765 = env;
                    if (Object.class == 0) {
                        // goto LABEL_808;
                    }
                    v846 = NativeSupport.raw(a1, 3, Object.class, 0, v798);
                    v846[0] = v1083;
                    if (Long.class == 0) {
                        // goto LABEL_805;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_805;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_805;
                    }
                    v852 = Long.valueOf();
                    v846[1] = v852;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_805;
                    }
                    v853 = Long.valueOf();
                    v846[2] = v853;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_805;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_805;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_805;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_805;
                    }
                    v1083 = InternalUtil.invokeSpread();
                    v810 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_740;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_805;
                    }
                    if (((int)(NativeSupport.raw(39030, v1077))) != 0) {
                        // label LABEL_792:
                        v765 = env;
                        v918 = NativeSupport.raw(a1, 4, Object.class, 0, v846);
                        v918[0] = v1078;
                        v918[1] = v1083;
                        v924 = Long.valueOf();
                        v918[2] = v924;
                        v925 = Long.valueOf();
                        v918[3] = v925;
                        v929 = InternalUtil.invokeSpread();
                        v929.booleanValue();
                        return false;
                        // goto LABEL_805;
                        // goto LABEL_808;
                    }
                    // label LABEL_805:
                    v858 = NativeSupport.exceptionOccurred();
                    // goto LABEL_809;
                    v765 = env;
                    if (Class.class == 0) {
                        // goto LABEL_808;
                    }
                    v882 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v765 = env;
                    // label LABEL_808:
                    v858 = NativeSupport.raw(a1);
                    // label LABEL_809:
                    v932 = env;
                    if ((NativeSupport.raw(a1, v858, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(39032, v1077))) == 0) {
                            v934 = Object.lookup();
                            return false;
                            v936 = new Class[3];
                            v936[0] = MethodHandles.Lookup.class;
                            v936[1] = String.class;
                            v936[2] = MethodType.class;
                            v943 = MethodType.methodType();
                            return false;
                            v1078 = v934.findStatic();
                            return false;
                            v948 = new Class[3];
                            v948[0] = Object.class;
                            v948[1] = Long.TYPE;
                            v948[2] = Long.TYPE;
                            v957 = MethodType.methodType();
                            v959 = new Object[3];
                            v959[0] = v934;
                            v959[1] = "\u00ba";
                            v959[2] = v957;
                            v1077 = InternalUtil.invokeMethodHandle();
                            v1077 = InternalUtil.spreadOf();
                            v965 = NewGlobalRef(v1077);
                            v1077 = sub_46EF4360ED20(a1, 39032, v965);
                        }
                        v967 = new Object[3];
                        v967[0] = v858;
                        v972 = Long.valueOf();
                        v967[1] = v972;
                        v973 = Long.valueOf();
                        v967[2] = v973;
                        v860 = InternalUtil.invokeSpread();
                        if (v860 == 0) {
                            // goto LABEL_908;
                            return false;
                        }
                        // goto LABEL_903;
                    }
                    // goto LABEL_905;
                    // goto LABEL_904;
                    NativeSupport.raw(a1, v882, 2, v885);
                    if (methodType == 0) {
                        // goto LABEL_805;
                    }
                    v888 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_805;
                    }
                    // goto LABEL_805;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_805;
                    }
                    v774 = env;
                    NativeSupport.raw(a1, "f");
                    v1080 = v880.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_805;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_805;
                    }
                    v783 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v765 = env;
                    if (Class.class == 0) {
                        // goto LABEL_808;
                    }
                    v896 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v765 = env;
                    if (Object.class == 0) {
                        // goto LABEL_808;
                    }
                    NativeSupport.raw(a1, v896, 0, Object.class);
                    v896[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_805;
                    }
                    v783 = env;
                    v903 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v896[2] = v903;
                    v896[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_805;
                    }
                    v906 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_805;
                    }
                    v765 = env;
                    v908 = NativeSupport.raw(a1, 3, Object.class, 0, v896, v888);
                    v908[0] = v880;
                    v908[1] = "\u00dc";
                    v908[2] = v906;
                    v1077 = InternalUtil.invokeMethodHandle();
                    v1077 = InternalUtil.spreadOf();
                    v914 = NewGlobalRef(v1077);
                    v1077 = sub_46EF4360ED20(a1, 39030, v914);
                    // goto LABEL_792;
                    // goto LABEL_805;
                    // goto LABEL_808;
                    // label LABEL_807:
                    v858 = NativeSupport.raw(a1);
                    // goto LABEL_809;
                    // label LABEL_806:
                    v858 = NativeSupport.raw(a1);
                    // goto LABEL_809;
                    // label LABEL_626:
                    v718 = NativeSupport.exceptionOccurred();
                    // goto LABEL_629;
                    // label LABEL_625:
                    v718 = NativeSupport.raw(a1);
                    // goto LABEL_629;
                    // label LABEL_628:
                    v718 = NativeSupport.raw(a1);
                    // label LABEL_629:
                    v722 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v718, Pl.class)) == 0) {
                        if ((v718 instanceof Pl) != 0) {
                            // label LABEL_864:
                            if (((int)(NativeSupport.raw(39022, v1077))) == 0) {
                                v981 = Object.lookup();
                                return false;
                                v983 = new Class[3];
                                v983[0] = MethodHandles.Lookup.class;
                                v983[1] = String.class;
                                v983[2] = MethodType.class;
                                v990 = MethodType.methodType();
                                return false;
                                v1078 = v981.findStatic();
                                return false;
                                v995 = new Class[3];
                                v995[0] = Object.class;
                                v995[1] = Long.TYPE;
                                v995[2] = Long.TYPE;
                                v1004 = MethodType.methodType();
                                v1006 = new Object[3];
                                v1006[0] = v981;
                                v1006[1] = "\u00ba";
                                v1006[2] = v1004;
                                v1077 = InternalUtil.invokeMethodHandle();
                                v1077 = InternalUtil.spreadOf();
                                v1012 = NewGlobalRef(v1077);
                                v1077 = sub_46EF4360ED20(a1, 39022, v1012);
                            }
                            v1014 = new Object[3];
                            v1014[0] = v718;
                            v1019 = Long.valueOf();
                            v1014[1] = v1019;
                            v1020 = Long.valueOf();
                            v1014[2] = v1020;
                            v860 = InternalUtil.invokeSpread();
                            if (v860 == 0) {
                                // goto LABEL_908;
                            }
                            // goto LABEL_903;
                        }
                        // label LABEL_905:
                        v1024 = env;
                        // goto LABEL_906;
                    }
                    if (((int)(NativeSupport.raw(39020, v1077))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_859;
                        }
                        if (lookup == 0) {
                            // goto LABEL_859;
                        }
                        v725 = Object.lookup();
                        // goto LABEL_859;
                        v727 = env;
                        if (Class.class == 0) {
                            // goto LABEL_852;
                        }
                        v728 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v727 = env;
                        // label LABEL_852:
                        v859 = NativeSupport.raw(a1);
                        // goto LABEL_861;
                        NativeSupport.raw(a1, v728, 2, v731);
                        if (methodType == 0) {
                            // goto LABEL_859;
                        }
                        v735 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_859;
                        }
                        // goto LABEL_859;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_859;
                        }
                        v737 = env;
                        if (self.findStatic == 0) {
                            v859 = NativeSupport.raw(a1);
                            // goto LABEL_861;
                        }
                        v1064 = NativeSupport.raw(a1, "f");
                        v1078 = v725.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_859;
                        }
                        if (Pl.class == 0) {
                            v860 = NativeSupport.exceptionOccurred();
                            // label LABEL_903:
                            v1024 = env;
                            // label LABEL_906:
                            NativeSupport.raw(a1, v860);
                            return false;
                        }
                        v742 = env;
                        if (Class.class == 0) {
                            // goto LABEL_747;
                        }
                        v743 = NativeSupport.raw(a1, 3, Class.class, 0, v1064, v735);
                        v742 = env;
                        if (Object.class == 0) {
                            // goto LABEL_747;
                        }
                        NativeSupport.raw(a1, v743, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        v748 = env;
                        if (Long.TYPE == 0) {
                            v761 = NativeSupport.raw(a1);
                            // goto LABEL_748;
                        }
                        v750 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v743[1] = v750;
                        v743[2] = Long.TYPE;
                        // label LABEL_659:
                        // label LABEL_748:
                        v862 = v761 instanceof Pl;
                        // goto LABEL_863;
                        v742 = env;
                        if (Object.class == 0) {
                            // label LABEL_747:
                            v761 = NativeSupport.raw(a1);
                            // goto LABEL_748;
                        }
                        v755 = NativeSupport.raw(a1, 3, Object.class, 0, v743);
                        v755[0] = v725;
                        v755[1] = "\u00ba";
                        v755[2] = v753;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_659;
                        }
                        v1077 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_659;
                        }
                        v1077 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        v863 = NewGlobalRef(v1077);
                        v1077 = sub_46EF4360ED20(a1, 39020, v863);
                    }
                    v727 = env;
                    v865 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v865[0] = v718;
                    v871 = Long.valueOf();
                    v865[1] = v871;
                    v872 = Long.valueOf();
                    v865[2] = v872;
                    v876 = InternalUtil.invokeSpread();
                    v878 = env;
                    if (NativeSupport.hasException()) {
                        v859 = NativeSupport.raw(a1);
                        // goto LABEL_861;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v876 != 0) {
                            Throw(v876);
                        } else {
                            v978 = env;
                            if (NullPointerException.class == 0) {
                                v859 = NativeSupport.raw(a1);
                                // label LABEL_861:
                                v932 = env;
                                v862 = NativeSupport.raw(a1, v859, Pl.class);
                                // label LABEL_863:
                                if (v862 != 0) {
                                    // goto LABEL_864;
                                }
                                // goto LABEL_905;
                                // label LABEL_904:
                                NativeSupport.raw(a1);
                                // goto LABEL_905;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_859:
                    v859 = NativeSupport.exceptionOccurred();
                    // goto LABEL_861;
                    // goto LABEL_852;
                    // label LABEL_624:
                    v718 = NativeSupport.raw(a1);
                    // goto LABEL_629;
                }
                // goto LABEL_423;
            }
        }
        // label LABEL_424:
        // label LABEL_908:
    }

    // native EA: 0x46ef3a0dd800  (([Ljava/lang/Object;)Ljava/util/Set;)
    // lift confidence: low
    private static Set p(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v53;
            long v55;
            long v62;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v103;
            long v111;
            long v113;
            long v117;
            long v123;
            long v124;
            long v125;
            long v127;

        if (arg0 == 0) {
            // goto LABEL_45;
        }
        if (arg0.length <= 0) {
            // goto LABEL_48;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_48:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_45;
        }
        v125 = arg0[0].longValue();
        v14 = hi.cb ^ v125;
        v16 = new LinkedHashSet();
        if (v16 == 0) {
            return null;
        }
        if (v16 == 0) {
            // label LABEL_45:
            // goto LABEL_48;
        }
        super.<init>(CFi.X);
        if (((int)(NativeSupport.raw(39004, v123))) == 0) {
            v53 = Object.lookup();
            return null;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            return null;
            v127 = v53.findStatic();
            return null;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "\u00f8";
            v78[2] = v76;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 39004, v84);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39006, v123))) == 0) {
            v86 = Object.lookup();
            return null;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v95 = MethodType.methodType();
            return null;
            v86.findStatic();
            return null;
            v100 = new Class[3];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, Object.class);
            v100[1] = Long.TYPE;
            v100[2] = Long.TYPE;
            v111 = MethodType.methodType();
            v113 = new Object[3];
            v113[0] = v86;
            v113[1] = "\u00ba";
            v113[2] = v111;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 39006, v117);
        }
        v36 = new Object[3];
        v36[0] = v34;
        v41 = Long.valueOf();
        v36[1] = v41;
        v42 = Long.valueOf();
        v36[2] = v42;
        v46 = InternalUtil.invokeSpread();
        if (v16 != 0) {
            v124 = v16.remove(v46);
            return null;
        }
        // goto LABEL_45;
    }

    private List R(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3a0ded10  (()La/bZ;)
    // lift confidence: high
    public bZ s() {
            return self._c;
    }

    // native EA: 0x46ef3a0dee10  (()La/ri;)
    // lift confidence: high
    public ri n() {
            return self._9;
    }

    // native EA: 0x46ef3a0def10  (()La/ri;)
    // lift confidence: high
    public ri h() {
            return self.s;
    }

    // native EA: 0x46ef3a0df010  (()La/ri;)
    // lift confidence: high
    public ri L() {
            return self._m;
    }

    // native EA: 0x46ef3a0df110  (()La/bA;)
    // lift confidence: high
    public bA w() {
            return self._J;
    }

    // native EA: 0x46ef3a0df210  (()La/AQ;)
    // lift confidence: high
    public AQ U() {
            return self._w;
    }

    // native EA: 0x46ef3a0df310  (()La/bA;)
    // lift confidence: high
    public bA m() {
            return self._D;
    }

    // native EA: 0x46ef3a0df410  (()La/bu;)
    // lift confidence: high
    public bu y() {
            return self._T;
    }

    // native EA: 0x46ef3a0df510  (()La/rR;)
    // lift confidence: high
    public rR S() {
            return self._N;
    }

    // native EA: 0x46ef3a0df610  (()La/rR;)
    // lift confidence: high
    public rR j() {
            return self._L;
    }

    // native EA: 0x46ef3a0df710  (()La/bZ;)
    // lift confidence: high
    public bZ N() {
            return self._0;
    }

    // native EA: 0x46ef3a0df810  (()La/ri;)
    // lift confidence: high
    public ri w() {
            return self._v;
    }

    // native EA: 0x46ef3a0df910  (()La/ri;)
    // lift confidence: high
    public ri D() {
            return self._4;
    }

    // native EA: 0x46ef3a0dfa10  (()La/bN;)
    // lift confidence: high
    public bN L() {
            return self._i;
    }

    // native EA: 0x46ef3a0dfb10  (()Ljava/util/function/Predicate;)
    // lift confidence: high
    public Predicate T() {
            return self._t;
    }

    // native EA: 0x46ef3a0dfc10  (()Ljava/util/function/Predicate;)
    // lift confidence: high
    public Predicate s() {
            return self._j;
    }

    // native EA: 0x46ef3a0dfd10  (()Ljava/util/Comparator;)
    // lift confidence: high
    public Comparator A() {
            return self.n;
    }

    private static boolean lambda$addHelpers$0(char arg0, long arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private boolean lambda$getBlocks$9(long arg0, wX arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private static wX lambda$getBlocks$8(int arg0, byte arg1, int arg2, wX arg3) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static wX lambda$getBlocks$7(long arg0, int arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static wX lambda$getBlocks$6(int arg0, long arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static void lambda$getBlocks$5(long arg0, List arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
    }

    private static wX lambda$getBlocks$4(int arg0, int arg1, int arg2, int arg3, wX arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static void lambda$getBlocks$3(List arg0, long arg1, int arg2, wX arg3) {
        // non-native method; body present in original jar bytecode
    }

    private static wX lambda$getBlocks$2(int arg0, long arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static void lambda$getBlocks$1(List arg0, byte arg1, int arg2, int arg3, wX arg4) {
        // non-native method; body present in original jar bytecode
    }

    private static wX lambda$getBlocks$0(long arg0, int arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private boolean lambda$findNewBlock$1(long arg0, mK arg1) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    private mK lambda$findNewBlock$0(long arg0, F_ arg1, wX arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3a0dfe10  ((J)Ljava/lang/Boolean;)
    // lift confidence: low
    private Boolean lambda$new$3(long arg0) {
            long v9;
            int v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            byte v41;
            long v46;
            long v49;
            long v57;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v85;
            long v88;
            long v91;
            long v92;
            long v98;
            long v99;
            long v103;
            long v105;
            long v106;
            long v108;
            long v109;
            long v112;
            long v114;
            long v116;
            long v123;
            long v128;
            long v137;
            long v139;
            long v145;
            long v149;
            long v151;
            long v157;
            long v161;
            long v166;
            long v167;
            long v172;
            long v175;
            long v178;
            long v184;
            long v186;
            long v189;
            long v193;
            long v195;
            long v200;
            long v201;
            long v206;
            long v208;
            long v211;
            long v212;
            long v215;
            long v220;
            long v221;
            long v225;
            long v226;
            long v229;
            long v231;
            long v238;
            long v243;
            long v252;
            long v254;
            long v265;
            long v271;
            long v277;
            long v282;
            long v283;
            long v288;
            long v289;
            long v290;
            long v291;
            int v292;
            long v294;

        v9 = hi.cb ^ arg0;
        v10 = v9 ^ 0x1FE1B8F;
        v291 = ((int)v9) ^ 0x1B8F;
        if (((int)(NativeSupport.raw(39012, v288))) == 0) {
            v46 = Object.lookup();
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v46.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v46;
            v76[1] = "\u00ba";
            v76[2] = v74;
            v288 = InternalUtil.invokeMethodHandle();
            v288 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v288);
            v288 = sub_46EF4360ED20(a1, 39012, v82);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v289 = v22.intValue();
        v290 = v289;
        if (v289 == 0) {
            // goto LABEL_42;
        }
        if (self == 0) {
            v84 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_248;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
        }
        if (hi.class == 0) {
            // goto LABEL_78;
        }
        if (self._w == 0) {
            // goto LABEL_78;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (((int)(NativeSupport.raw(39015, v288))) != 0) {
            // label LABEL_23:
            v27 = env;
            v28 = NativeSupport.raw(a1, 3, Object.class, 0);
            v28[0] = self._w;
            if (Long.class == 0) {
                // goto LABEL_78;
            }
            if (Long.class == 0) {
                // goto LABEL_78;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_78;
            }
            v34 = Long.valueOf();
            v28[1] = v34;
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            v35 = Long.valueOf();
            v28[2] = v35;
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_78;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_78;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_78;
            }
            v39 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (Boolean.class == 0) {
                // goto LABEL_78;
            }
            v41 = v39 instanceof Boolean;
            if (v41 != 0) {
                if (Boolean.class == 0) {
                    // goto LABEL_78;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_78;
                }
                if (v39 != 0) {
                    v289 = (int)(v39.booleanValue());
                    if (((int)v289) == 0) {
                        // goto LABEL_233;
                    }
                    // label LABEL_42:
                    v290 = (v9 ^ 0x1A7B01FE1B8F) >> 32;
                    v291 = HIWORD(v10);
                    v292 = (int)v10;
                    if (self != 0) {
                        v289 = self.d(v290);
                        v290 = v289;
                        if (v289 != 0) {
                            if (((int)v289) != 0) {
                                v289 = 1;
                                // goto LABEL_234;
                            }
                            // label LABEL_233:
                            v289 = 0;
                        }
                        // label LABEL_234:
                        v289 = Boolean.valueOf(v289);
                        return null;
                    } else {
                        v108 = env;
                        if (NullPointerException.class == 0) {
                            v109 = NativeSupport.raw(a1);
                            // label LABEL_106:
                            v112 = env;
                            if ((NativeSupport.raw(a1, v109, Pl.class)) != 0) {
                                if (((int)(NativeSupport.raw(39021, v288))) == 0) {
                                    v114 = Object.lookup();
                                    return null;
                                    v116 = new Class[3];
                                    v116[0] = MethodHandles.Lookup.class;
                                    v116[1] = String.class;
                                    v116[2] = MethodType.class;
                                    v123 = MethodType.methodType();
                                    return null;
                                    v114.findStatic();
                                    return null;
                                    v128 = new Class[3];
                                    v128[0] = Object.class;
                                    v128[1] = Long.TYPE;
                                    v128[2] = Long.TYPE;
                                    v137 = MethodType.methodType();
                                    v139 = new Object[3];
                                    v139[0] = v114;
                                    v139[1] = "\u00ba";
                                    v139[2] = v137;
                                    v288 = InternalUtil.invokeMethodHandle();
                                    v288 = InternalUtil.spreadOf();
                                    v145 = NewGlobalRef(v288);
                                    // label LABEL_230:
                                    v288 = sub_46EF4360ED20(a1, 39021, v145);
                                    // goto LABEL_188;
                                }
                                // goto LABEL_188;
                            }
                            // label LABEL_200:
                            v226 = env;
                            // goto LABEL_201;
                            // label LABEL_199:
                            NativeSupport.raw(a1);
                            // goto LABEL_200;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v109 = NativeSupport.exceptionOccurred();
                    // goto LABEL_106;
                    // goto LABEL_78;
                }
        }
            v84 = env;
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // goto LABEL_78;
            // goto LABEL_248;
            // goto LABEL_231;
        }
        if (Object.class == 0) {
            // goto LABEL_78;
        }
        if (lookup == 0) {
            // goto LABEL_78;
        }
        v149 = Object.lookup();
        // goto LABEL_78;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_231;
        }
        v151 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v151, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v151, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v151, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_78;
        }
        v157 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (hi.class == 0) {
            // goto LABEL_78;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_78;
        }
        v161 = env;
        if (self.findStatic == 0) {
            v85 = NativeSupport.raw(a1);
            // goto LABEL_79;
        }
        v282 = NativeSupport.raw(a1, "f");
        v294 = v149.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (Object.class == 0) {
            // goto LABEL_78;
        }
        v27 = env;
        if (Class.class == 0) {
            // label LABEL_231:
            // goto LABEL_232;
        }
        v166 = NativeSupport.raw(a1, 3, Class.class, 0, v282, v157, MethodHandles.Lookup.class, v288);
        v167 = env;
        NativeSupport.raw(a1, v166, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_78:
            v85 = NativeSupport.exceptionOccurred();
            // goto LABEL_79;
        }
        v84 = env;
        v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v166[1] = v172;
        v166[2] = Long.TYPE;
        v175 = MethodType.methodType();
        v27 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_232:
            v85 = NativeSupport.raw(a1);
            // goto LABEL_79;
        }
        v178 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
        v178[0] = v149;
        v178[1] = "\u00dc";
        v178[2] = v175;
        if (InternalUtil.class == 0) {
            // goto LABEL_78;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_78;
        }
        v288 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_78;
        }
        v288 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        v184 = NewGlobalRef(v288);
        v288 = sub_46EF4360ED20(a1, 39015, v184);
        // goto LABEL_23;
        // goto LABEL_78;
        // label LABEL_248:
        v85 = NativeSupport.raw(a1);
        // label LABEL_79:
        v88 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_96:
            // goto LABEL_200;
        }
        if ((NativeSupport.raw(a1, v85, Pl.class)) == 0) {
            if ((v85 instanceof Pl) == 0) {
                // goto LABEL_200;
            }
            // label LABEL_186:
            // goto LABEL_187;
        }
        if (((int)(NativeSupport.raw(39018, v288))) != 0) {
            // label LABEL_82:
            v91 = env;
            v92 = NativeSupport.raw(a1, 3, Object.class, 0);
            v92[0] = v85;
            v98 = Long.valueOf();
            v92[1] = v98;
            v99 = Long.valueOf();
            v92[2] = v99;
            v103 = InternalUtil.invokeSpread();
            if (v103 != 0) {
                Throw();
            } else {
                v265 = env;
                if (NullPointerException.class == 0) {
                    v106 = NativeSupport.raw(a1);
                    // goto LABEL_184;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_102;
            // goto LABEL_183;
        }
        // label LABEL_102:
        v106 = NativeSupport.exceptionOccurred();
        // label LABEL_184:
        v112 = env;
        if (Pl.class == 0) {
            // goto LABEL_199;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            // goto LABEL_200;
        }
        // goto LABEL_186;
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_183;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v91 = env;
        // label LABEL_183:
        v106 = NativeSupport.raw(a1);
        // goto LABEL_184;
        NativeSupport.raw(a1, v186, 2, v189);
        if (methodType == 0) {
            // goto LABEL_102;
        }
        v193 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        // goto LABEL_102;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_102;
        }
        v195 = env;
        if (self.findStatic == 0) {
            v106 = NativeSupport.raw(a1);
            // goto LABEL_184;
        }
        v283 = NativeSupport.raw(a1, "f");
        v105.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_102;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_96;
        }
        v200 = env;
        if (Class.class == 0) {
            // goto LABEL_258;
        }
        v201 = NativeSupport.raw(a1, 3, Class.class, 0, v283, v193, MethodHandles.Lookup.class);
        v200 = env;
        if (Object.class == 0) {
            // goto LABEL_258;
        }
        NativeSupport.raw(a1, v201, 0, Object.class);
        v206 = env;
        if (Long.TYPE == 0) {
            v212 = NativeSupport.raw(a1);
            // goto LABEL_259;
        }
        v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v201[1] = v208;
        v201[2] = Long.TYPE;
        v211 = Object.methodType();
        v200 = env;
        v271 = NativeSupport.raw(a1, 3, Object.class, 0, v201);
        v271[0] = v105;
        v271[1] = "\u00ba";
        v271[2] = v211;
        v288 = InternalUtil.invokeMethodHandle();
        v288 = InternalUtil.spreadOf();
        v277 = NewGlobalRef(v288);
        v288 = sub_46EF4360ED20(a1, 39018, v277);
        // goto LABEL_82;
        // goto LABEL_182;
        // label LABEL_258:
        v212 = NativeSupport.raw(a1);
        // goto LABEL_259;
        // label LABEL_182:
        v212 = NativeSupport.exceptionOccurred();
        // label LABEL_259:
        if ((v212 instanceof Pl) == 0) {
            v226 = env;
            // goto LABEL_201;
        }
        // label LABEL_187:
        if (((int)(NativeSupport.raw(39019, v288))) == 0) {
            v229 = Object.lookup();
            return null;
            v231 = new Class[3];
            v231[0] = MethodHandles.Lookup.class;
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v238 = MethodType.methodType();
            return null;
            v229.findStatic();
            return null;
            v243 = new Class[3];
            v243[0] = Object.class;
            v243[1] = Long.TYPE;
            v243[2] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v229;
            v254[1] = "\u00ba";
            v254[2] = v252;
            v288 = InternalUtil.invokeMethodHandle();
            v288 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v288);
            // goto LABEL_230;
        }
        // label LABEL_188:
        v215 = new Object[3];
        v215[0] = v212;
        v220 = Long.valueOf();
        v215[1] = v220;
        v221 = Long.valueOf();
        v215[2] = v221;
        v225 = InternalUtil.invokeSpread();
        if (v225 != 0) {
            v226 = env;
            // label LABEL_201:
            NativeSupport.raw(a1);
            return null;
        }
    }

    // native EA: 0x46ef3a0e2f20  ((JLa/wX;)Ljava/lang/Double;)
    // lift confidence: medium
    private static Double lambda$new$2(long arg0, wX arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v64;
            long v69;
            long v70;
            long v74;
            long v79;
            long v82;
            long v90;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v114;
            long v117;
            long v122;
            long v125;
            long v128;
            long v136;
            long v138;
            long v142;
            long v145;
            long v148;
            long v153;
            long v156;
            long v159;
            long v167;
            long v169;
            long v173;
            long v176;
            long v179;
            long v184;
            long v187;
            long v190;
            long v198;
            long v200;
            long v204;
            long v207;
            long v210;
            long v215;
            long v222;
            long v225;
            long v234;
            long v236;
            long v240;
            long v255;
            long v256;
            long v257;
            long v258;
            long v261;

        v11 = arg0 ^ hi.cb;
        if (((int)(NativeSupport.raw(39023, v255))) == 0) {
            v79 = Object.lookup();
            v82 = new Class[3];
            v82[0] = MethodHandles.Lookup.class;
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v90 = MethodType.methodType();
            v257 = v79.findStatic();
            return null;
            v94 = new Class[2];
            v100 = GetStaticObjectField(Long.class);
            v94[0] = v100;
            v94[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v79;
            v105[1] = "\u00f8";
            v105[2] = v103;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 39023, v111);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39024, v255))) == 0) {
            v258 = Object.lookup();
            return null;
            v114 = new Class[3];
            v117 = env;
            NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
            v114[1] = String.class;
            v114[2] = MethodType.class;
            v122 = MethodType.methodType();
            return null;
            v256 = v258.findStatic();
            return null;
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            v125[1] = Long.TYPE;
            v125[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v258;
            v138[1] = "\u00dc";
            v138[2] = v136;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v142 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 39024, v142);
        }
        v25 = new Object[3];
        v25[0] = v23;
        v31 = Long.valueOf();
        v25[1] = v31;
        v32 = Long.valueOf();
        v25[2] = v32;
        v36 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39026, v255))) == 0) {
            v258 = Object.lookup();
            return null;
            v145 = new Class[3];
            v148 = env;
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v145[1] = String.class;
            v145[2] = MethodType.class;
            v153 = MethodType.methodType();
            return null;
            v256 = v258.findStatic();
            return null;
            v156 = new Class[3];
            v159 = env;
            NativeSupport.raw(a1, v156, 0, Object.class);
            v156[1] = Long.TYPE;
            v156[2] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v258;
            v169[1] = "\u00dc";
            v169[2] = v167;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 39026, v173);
        }
        v38 = new Object[3];
        v38[0] = v36;
        v44 = Long.valueOf();
        v38[1] = v44;
        v45 = Long.valueOf();
        v38[2] = v45;
        v49 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39027, v255))) == 0) {
            v258 = Object.lookup();
            return null;
            v176 = new Class[3];
            v179 = env;
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v184 = MethodType.methodType();
            return null;
            v256 = v258.findStatic();
            return null;
            v187 = new Class[3];
            v190 = env;
            NativeSupport.raw(a1, v187, 0, Object.class);
            v187[1] = Long.TYPE;
            v187[2] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v258;
            v200[1] = "\u00ba";
            v200[2] = v198;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v204 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 39027, v204);
        }
        v51 = new Object[3];
        v51[0] = arg1;
        v57 = Long.valueOf();
        v51[1] = v57;
        v58 = Long.valueOf();
        v51[2] = v58;
        v62 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39028, v255))) == 0) {
            v258 = Object.lookup();
            return null;
            v207 = new Class[3];
            v210 = env;
            NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
            v207[1] = String.class;
            v207[2] = MethodType.class;
            v215 = MethodType.methodType();
            v256 = v258.findStatic();
            v222 = new Class[4];
            v222[0] = Object.class;
            v225 = env;
            NativeSupport.raw(a1, v222, 1, Object.class);
            v222[2] = Long.TYPE;
            v222[3] = Long.TYPE;
            v234 = MethodType.methodType();
            v236 = new Object[3];
            v236[0] = v258;
            v236[1] = "\u00ba";
            v236[2] = v234;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v240 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 39028, v240);
        }
        v64 = new Object[4];
        v64[0] = v49;
        v64[1] = v62;
        v69 = Long.valueOf();
        v64[2] = v69;
        v70 = Long.valueOf();
        v64[3] = v70;
        v74 = InternalUtil.invokeSpread();
        v261 = v74.doubleValue();
        v261 = Double.valueOf(v261);
    }

    // native EA: 0x46ef3a0e5ba0  ((JLa/i9;)Z)
    // lift confidence: low
    private boolean lambda$new$1(long arg0, i9 arg1) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, SetObjectArrayElement
        return false;
    }

    // native EA: 0x46ef3a0fac90  ((JLa/wX;)Z)
    // lift confidence: medium
    private boolean lambda$new$0(long arg0, wX arg1) {
            long v11;
            long v17;
            long v18;
            long v22;
            long v26;
            long v31;
            long v32;
            long v36;
            long v40;
            long v44;
            long v49;
            long v50;
            long v54;
            long v57;
            long v60;
            long v66;
            long v68;
            long v71;
            long v74;
            long v82;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v109;
            long v112;
            long v121;
            long v123;
            long v129;
            long v131;
            long v133;
            long v139;
            long v147;
            long v158;
            long v161;
            long v163;
            long v167;
            long v175;

        if (((int)(NativeSupport.raw(39033, v175))) == 0) {
            v57 = Object.lookup();
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v66 = env;
            NativeSupport.raw(a1, v60, 2, MethodType.class);
            v68 = MethodType.methodType();
            v57.findStatic();
            return false;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, Object.class);
            v71[1] = Long.TYPE;
            v71[2] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v57;
            v84[1] = "\u00ba";
            v84[2] = v82;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 39033, v90);
        }
        v11 = new Object[3];
        v11[0] = arg1;
        v17 = Long.valueOf();
        v11[1] = v17;
        v18 = Long.valueOf();
        v11[2] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(39035, v175))) == 0) {
            v93 = Object.lookup();
            return false;
            v95 = new Class[3];
            v95[0] = MethodHandles.Lookup.class;
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v101 = MethodType.methodType();
            return false;
            v93.findStatic();
            v109 = new Class[3];
            v112 = env;
            NativeSupport.raw(a1, v109, 0, Object.class);
            v109[1] = Long.TYPE;
            v109[2] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v93;
            v123[1] = "\u00dc";
            v123[2] = v121;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 39035, v129);
        }
        v26 = new Object[3];
        v26[0] = self.a;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        v36 = InternalUtil.invokeSpread();
        v36.floatValue();
        if (((int)(NativeSupport.raw(39038, v175))) == 0) {
            v131 = Object.lookup();
            return false;
            v133 = new Class[3];
            v133[0] = MethodHandles.Lookup.class;
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v139 = MethodType.methodType();
            return false;
            v131.findStatic();
            v147 = new Class[4];
            v147[0] = Object.class;
            v147[1] = Float.TYPE;
            v158 = GetStaticObjectField(Long.class);
            v147[2] = v158;
            v147[3] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v131;
            v163[1] = "\u00ba";
            v163[2] = v161;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 39038, v167);
        }
        v40 = new Object[4];
        v40[0] = v22;
        v44 = Float.valueOf();
        v40[1] = v44;
        v49 = Long.valueOf();
        v40[2] = v49;
        v50 = Long.valueOf();
        v40[3] = v50;
        v54 = InternalUtil.invokeSpread();
        v54.booleanValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a0fca10  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a0fca20  ((IJ)I)
    // lift confidence: low
    private static int c(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6035;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hi.ib == 0) {
            // goto LABEL_206;
        }
        v158 = hi.ib.get(v9);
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
        if (hi.db == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hi.db.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hi.db, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hi.db, v40, 2);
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
        if (hi.nb == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hi.nb.get(v158);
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
            if (((int)(NativeSupport.raw(39044, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 39044, v119);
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
            if (((int)(NativeSupport.raw(39046, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 39046, v125);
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
                        if (((int)(NativeSupport.raw(39049, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x690068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 39049, v155);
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
            if (hi.class == 0) {
                // goto LABEL_185;
            }
            if (hi.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hi.nb == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hi.class, hi.nb);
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
        if (hi.ib == 0) {
            // goto LABEL_206;
        }
        v158 = hi.ib.putIfAbsent(v9);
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

    // native EA: 0x46ef3a0fed00  ((IJIIJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1, int arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3a0fee00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = hi.c(v73);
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

    // native EA: 0x46ef3a0ffa00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite c(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hi.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(39055, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 39055, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(39056, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 39056, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(39057, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 39057, v86);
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

    // native EA: 0x46ef3a100c70  ((JJ)I)
    // lift confidence: low
    private static int m(long arg0, long arg1) {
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
        if (hi.class == 0) {
            // goto LABEL_138;
        }
        if (hi.pb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hi.pb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hi.pb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hi.pb[0] != 0) {
            // goto LABEL_7;
        }
        if (hi.class == 0) {
            // goto LABEL_138;
        }
        if (hi.ob == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hi.ob == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hi.ob.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hi.ob[0] != 0) && ((hi.ob[0] instanceof String) != 0)) {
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
                        v26 = hi.ob[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hi.ob[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hi.ob[0].toCharArray();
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
                        if (hi.class == 0) {
                            break;
                        }
                        if (hi.pb == 0) {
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
                        if (hi.pb == 0) {
                            // goto LABEL_135;
                        }
                        hi.pb[(int)v6] = v50;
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

    // native EA: 0x46ef3a101b30  (()V)
    // lift confidence: low
    private static void F() {
        // assembly fallback; JNI calls observed: GetStaticObjectField, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, GetStaticObjectField, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, GetStaticObjectField, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, GetStaticObjectField, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, GetStaticObjectField, ExceptionCheck
        return;
    }

    // native EA: 0x46ef3a112dd0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class n(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = hi.m(arg0);
        v54 = v53;
        if (hi.ob == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hi.ob.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hi.ob[0] == 0) || (v15 = hi.ob[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hi.ob[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hi.class == 0) {
            // goto LABEL_41;
        }
        if (hi.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hi.pb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hi.class, hi.pb);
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
        if (hi.class == 0) {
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
        if (hi.class == 0) {
            // goto LABEL_41;
        }
        if (hi.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hi.class, hi.ob);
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

    // native EA: 0x46ef3a1135b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3a113a30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field h(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hi.class == 0) {
            // goto LABEL_4;
        }
        if (hi.g == 0) {
            // goto LABEL_4;
        }
        v30 = hi.g(arg0);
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
                if (hi.class == 0) {
                    // goto LABEL_4;
                }
                if (hi.h == 0) {
                    // goto LABEL_4;
                }
                v30 = hi.h(v30);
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

    // native EA: 0x46ef3a113e10  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field o(long arg0, long arg1) {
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

        if (hi.class == 0) {
            // goto LABEL_4;
        }
        if (hi.m == 0) {
            // goto LABEL_4;
        }
        v150 = hi.m(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hi.ob == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hi.ob == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hi.ob.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hi.ob[0] != 0) {
            v16 = hi.ob[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hi.pb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hi.pb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hi.pb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hi.pb[0] != 0) {
                        v150 = hi.pb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hi.pb[0] != 0) {
                            v150 = hi.pb[0].substring(v151);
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
                            if (hi.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hi.n == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hi.n(v150);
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
                            if (hi.pb[0] != 0) {
                                v150 = hi.pb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hi.pb[0] != 0) {
                                    v150 = hi.pb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hi.pb[0] != 0) {
                                        v150 = hi.pb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hi.n(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hi.g == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hi.g(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hi.ob == 0) {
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
                                                if (hi.ob == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hi.ob[(int)v151] = v124;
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
                                                        if (hi.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hi.h == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hi.h(v150);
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
                                            if (hi.pb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hi.pb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(39093, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 39093, v94);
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
                                                if (((int)(NativeSupport.raw(39096, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 39096, v148);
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
                                            if (hi.pb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hi.pb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hi.pb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hi.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hi.n == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hi.n(&0x29B070296FCFC);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hi.pb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hi.class == 0) {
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
        v108 = hi.ob[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hi.ob[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hi.ob[0].getKey();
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

    // native EA: 0x46ef3a115df0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method g(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3a116570  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hi.class == 0) {
            // goto LABEL_4;
        }
        if (hi.g == 0) {
            // goto LABEL_4;
        }
        v37 = hi.g(arg0);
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
                if (hi.class == 0) {
                    // goto LABEL_4;
                }
                if (hi.h == 0) {
                    // goto LABEL_4;
                }
                v37 = hi.h(v37);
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

    // native EA: 0x46ef3a1169d0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method p(long arg0, long arg1) {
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

        if (hi.class == 0) {
            // goto LABEL_4;
        }
        if (hi.m == 0) {
            // goto LABEL_4;
        }
        v315 = hi.m(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hi.ob == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hi.ob == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hi.ob.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hi.ob[0] == 0) || (v16 = hi.ob[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hi.ob[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hi.ob[0] != 0) {
                v315 = hi.ob[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.pb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.pb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.pb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.pb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.pb[0].substring(v316);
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
        if (hi.class == 0) {
            // goto LABEL_4;
        }
        if (hi.n == 0) {
            // goto LABEL_4;
        }
        v315 = hi.n(v315);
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
        if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.pb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.pb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.pb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.pb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.pb[0].substring(v316);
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
                if (hi.class == 0) {
                    // goto LABEL_4;
                }
                if (hi.n == 0) {
                    // goto LABEL_4;
                }
                v315 = hi.n(v315);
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
        if (hi.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hi.g == 0) {
                // goto LABEL_4;
            }
            v315 = hi.g(&AbstractMap.SimpleImmutableEntry.pb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.pb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(39110, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 39110, v105);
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
            if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.pb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hi.n(&0x29B070296FCFC);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.pb[0].getInterfaces();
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
                            if (hi.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hi.h == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hi.h(v315);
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
                        if (hi.ob == 0) {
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
                        if (hi.ob == 0) {
                            // goto LABEL_289;
                        }
                        hi.ob[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(39114, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 39114, v172);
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
                        if (((int)(NativeSupport.raw(39116, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 39116, v197);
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
                        if (hi.ob[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hi.ob[0].getName();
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
                        if (hi.ob[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hi.ob[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.pb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.pb[0][0];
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
                                if (((int)(NativeSupport.raw(39121, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 39121, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.pb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.pb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.pb[0].toString();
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
                        if (hi.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hi.n == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hi.n(&0x29B070296FCFC);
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
            if (hi.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.ob == 0) {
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
        if (Class.ob == 0) {
            // goto LABEL_289;
        }
        Class.ob[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a119ef0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle d(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((((int)(v138 - 248)) >= 2) && (((int)v138) != 113)) && (((int)v138) != 36)) {
            if (hi.class == 0) {
                // goto LABEL_19;
            }
            if (hi.class == 0) {
                // goto LABEL_19;
            }
            v15 = env;
            if (hi.p == 0) {
                // goto LABEL_45;
            }
            v138 = NativeSupport.raw(a1, hi.class, hi.p, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v45 = env;
            if (hi.ob == 0) {
                // label LABEL_219:
                v46 = NativeSupport.raw(a1);
                // label LABEL_220:
                v27 = env;
                if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                    // goto LABEL_24;
                }
                // goto LABEL_224;
                // goto LABEL_223;
            }
            v138 = NativeSupport.raw(a1, hi.class, hi.ob);
            if (NativeSupport.hasException()) {
                // label LABEL_48:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
            v66 = env;
            if (hi.m == 0) {
                // goto LABEL_106;
            }
            v139 = NativeSupport.raw(a1, hi.class, hi.m, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (v138 == 0) {
                // goto LABEL_216;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_217;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_48;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                if (self.getValue == 0) {
                    // goto LABEL_48;
                }
                if (v138 == 0) {
                    // goto LABEL_216;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (Class.class == 0) {
                    // goto LABEL_48;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_48;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_48;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_48;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_48;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (v138 == 186) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_48;
                                    }
                                } else {
                                    if (v138 == 220) {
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
                                v138 = arg0.findSpecial(v138);
                                // goto LABEL_176;
                                // goto LABEL_48;
                                // goto LABEL_216;
                                // label LABEL_106:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_220;
                            }
                        }
                    }
                    // label LABEL_216:
                    // label LABEL_217:
                    v45 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_48;
                    // goto LABEL_219;
                }
        }
            // goto LABEL_217;
        }
        if (hi.class == 0) {
            // goto LABEL_19;
        }
        if (hi.class == 0) {
            // goto LABEL_19;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hi.class, hi.o, arg4);
        v19 = env;
        if (hi.ob == 0) {
            // label LABEL_197:
            v20 = NativeSupport.raw(a1);
            // label LABEL_198:
            v27 = env;
            if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v105 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v20);
            return null;
            // goto LABEL_223;
        }
        v138 = NativeSupport.raw(a1, hi.class, hi.ob);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v49 = env;
        if (hi.m == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v139 = NativeSupport.raw(a1, hi.class, hi.m, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v138 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
            // goto LABEL_195;
        }
        v138 = v138[v139];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
        if (v53 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v138 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v138 = v138.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v138 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v138 != 0) {
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v138 != 0) {
                        v138 = v138.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v138) {
                            case 36:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 248:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 113:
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
                        v138 = arg0.findStaticSetter(v138);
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
                            v139 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v139 = v139 - 2;
                            v140 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v119 = new Class[(int)v140];
                            if (v119 == 0) {
                                // goto LABEL_203;
                            }
                            v142 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v123 = env;
                            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v119[(int)v142] = v143;
                            v142 = 1;
                            v119[(int)v142] = Long.TYPE;
                            v129 = env;
                            v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                            return null;
                            // goto LABEL_203;
                            v133 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v27 = env;
                            if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v133 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v123 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v24 = NativeSupport.raw(a1);
        // label LABEL_20:
        v27 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(39126, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 39126, v92);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(39128, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 39128, v110);
                }
                // goto LABEL_129;
            }
        }
        if (v93 == 0) {
            // goto LABEL_156;
        }
        v139 = v93.toString();
        // label LABEL_129:
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(39130, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 39130, v113);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_156;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef3a11bd00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object d(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = hi.d(arg0);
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

    // native EA: 0x46ef3a11c380  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hi.class == 0) {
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
        if (hi.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "d");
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
        if (((int)(NativeSupport.raw(39134, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 39134, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(39135, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 39135, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(39138, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 39138, v79);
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
            super.<init>(v86, hi.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a11d530  (()V)
    // lift confidence: low
    private static void _40e4337564b9831954fb0e85fba73d71() {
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
            long v85;
            long v86;
            long v88;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            int v109;
            int v116;
            int v120;
            int v122;
            int v124;
            long v126;
            int v127;
            long v129;
            int v130;
            long v132;
            int v133;
            long v135;
            int v136;
            int v138;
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
            long v157;
            int v158;
            long v165;
            long v170;
            long v172;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v197;
            int v199;
            long v208;
            long v215;
            long v216;
            long v217;
            long v218;
            long v234;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            int v270;
            Object[] v271 = new Object[2];
            Object[] v273 = new Object[2];
            Object[] v275 = new Object[4];
            Object[] v277 = new Object[4];
            Object[] v278 = new Object[127];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v215 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v215 == 0) {
            // goto LABEL_235;
        }
        v215 = v215.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.bA == 0) {
            // goto LABEL_4;
        }
        v215 = odd.bA(v215);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hi.class == 0) {
            // goto LABEL_4;
        }
        if (hi.cb == 0) {
            // goto LABEL_4;
        }
        hi.cb = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 169;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v215 = new Object[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (hi.ob == 0) {
            // goto LABEL_4;
        }
        hi.ob = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v215 = 169;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v215 = new String[(int)v215];
        if (v215 == 0) {
            // goto LABEL_4;
        }
        if (hi.pb == 0) {
            // goto LABEL_4;
        }
        hi.pb = v215;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hi.F == 0) {
            // goto LABEL_4;
        }
        hi.F();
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
        v217.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v217);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hi.class == 0) {
            // goto LABEL_4;
        }
        if (hi.nb == 0) {
            // goto LABEL_4;
        }
        hi.nb = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hi.cb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hi.cb ^ 0x7F1315809837;
        if (((int)(NativeSupport.raw(39149, v241))) != 0) {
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
            v241 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v241);
            v31 = sub_46EF4360ED20(env, 39149, v51);
        }
        v215 = Cipher.getInstance(v31);
        v216 = (int)(((int)(v215 >>> 32)) >>> 32);
        v216 = 2;
        if (((int)(NativeSupport.raw(39151, v240))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v240 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v240);
            v36 = sub_46EF4360ED20(env, 39151, v54);
        }
        v217.m256i_i64[0] = v36;
        v217.m256i_i64[0] = SecretKeyFactory.getInstance(v217);
        v217.m256i_i32[2] = 8;
        v40 = new byte[8];
        v217.m256i_i64[1] = v40;
        if (v40 != 0) {
            v217.m256i_i64[2] = v40;
            v217.m256i_i32[6] = 0;
            v42 = HIBYTE(hi.cb);
            v218 = (int)(((int)(v42 >>> 32)) >>> 32);
            v218 = (byte)v42;
            if ((v217.m256i_i32[6] >= v40.length) || (v217.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v217.m256i_u32[6], 1, v218);
            do {
                v217.m256i_i64[2] = v217.m256i_i64[1];
                v217.m256i_i32[6] = 1;
                v218 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v217.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v217.m256i_i64[1].length;
                if ((v217.m256i_i32[6] >= v59) || (v217.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                if (0 >= 0xFF) {
                    v270 = *v217.m256i_i8;
                    *v217.m256i_i8 = v270;
                } else {
                    v56 = 0 + 1;
                }
                v217.m256i_i32[4] = ++v46;
                v217.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v217.m256i_i64[2] = new DESKeySpec();
            if (v217.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v217.m256i_u64[2]) = *(v217.m256i_u64[1]);
            v217.m256i_i64[1] = v217.m256i_i64[3];
            v217.m256i_i64[2] = v217.m256i_i64[3];
            v217.m256i_i64[3] = v217.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v217.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v217.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v217.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v217.m256i_i64[0] = v217.m256i_i64[0].generateSecret(v217.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v217.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v217.m256i_i64[2] = v66;
            v217.m256i_i32[6] = 8;
            v217.m256i_i64[3] = new byte[8];
            if (v217.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v217.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v217.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v215 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v215.init(v216);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v215 = 61;
            v71 = new long[61];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v215 = 0;
            if (((int)(NativeSupport.raw(39156, v239))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v239 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v239);
                v73 = sub_46EF4360ED20(env, 39156, v76);
            }
            v215 = sub_46EF4360F510(env, v73);
            v216 = 0;
            v217.m256i_i32[0] = 8;
            // label LABEL_96:
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v215 = v73.substring(v216);
            if (((int)(NativeSupport.raw(39177, v238))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v86 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v238 = v86.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v88 = NewGlobalRef(v238);
                v85 = sub_46EF4360ED20(env, 39177, v88);
            }
            if (v215 != 0) {
                v215 = v215.getBytes(v85);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v216 = 0;
                v217.m256i_i64[0] = v215;
                v217.m256i_i32[2] = 0;
                if (v215 != 0) {
                    if ((v217.m256i_i32[2] < v215.length) && (v217.m256i_i32[2] >= 0)) {
                        v92 = GetPrimitiveArrayCritical(v215, 0);
                        v217.m256i_i32[0] = *(v92 + v217.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v215, v92, 2);
                        v217.m256i_i64[0] = ((long)v217.m256i_u32[0]) << 56;
                        v217.m256i_i64[1] = v215;
                        v217.m256i_i32[4] = 1;
                        if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                            v94 = GetPrimitiveArrayCritical(v215, 0);
                            v217.m256i_i32[2] = *(v94 + v217.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v215, v94, 2);
                            v217.m256i_i64[2] = 2;
                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 48;
                            v217.m256i_i64[1] = v215;
                            if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                v96 = GetPrimitiveArrayCritical(v215, 0);
                                v217.m256i_i32[2] = *(v96 + v217.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v215, v96, 2);
                                v217.m256i_i64[2] = 3;
                                v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 40;
                                v217.m256i_i64[1] = v215;
                                if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                    v98 = GetPrimitiveArrayCritical(v215, 0);
                                    v217.m256i_i32[2] = *(v98 + v217.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v215, v98, 2);
                                    v217.m256i_i64[2] = 4;
                                    v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 32;
                                    v217.m256i_i64[1] = v215;
                                    if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                        v100 = GetPrimitiveArrayCritical(v215, 0);
                                        v217.m256i_i32[2] = *(v100 + v217.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v215, v100, 2);
                                        v217.m256i_i64[2] = 5;
                                        v217.m256i_i64[0] = (int)(v217.m256i_i32[2] << 24);
                                        v217.m256i_i64[1] = v215;
                                        if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                            v102 = GetPrimitiveArrayCritical(v215, 0);
                                            v217.m256i_i32[2] = *(v102 + v217.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v215, v102, 2);
                                            v217.m256i_i64[2] = 6;
                                            v217.m256i_i64[0] = v217.m256i_u8[8] << 16;
                                            v217.m256i_i64[1] = v215;
                                            if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                                v104 = GetPrimitiveArrayCritical(v215, 0);
                                                v217.m256i_i32[2] = *(v104 + v217.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v215, v104, 2);
                                                v217.m256i_i64[2] = 7;
                                                v217.m256i_i64[0] = (int)(v217.m256i_i16[4] << 8);
                                                v217.m256i_i64[1] = v215;
                                                if ((v217.m256i_i32[4] < v215.length) && (v217.m256i_i32[4] >= 0)) {
                                                    v106 = GetPrimitiveArrayCritical(v215, 0);
                                                    v217.m256i_i32[2] = *(v106 + v217.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v215, v106, 2);
                                                    v217.m256i_i64[0] = v217.m256i_u8[8];
                                                    v217.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v217.m256i_u64[1]) = *v217.m256i_i8;
                                                    v217.m256i_i64[0] = v217.m256i_i64[2];
                                                    v217.m256i_i32[2] = 8;
                                                    v108 = new byte[8];
                                                    v217.m256i_i64[1] = v108;
                                                    if (v108 != 0) {
                                                        v109 = 0 + 1;
                                                        while (1) {
                                                            v234 = v215;
                                                            v217.m256i_i64[2] = v108;
                                                            v217.m256i_i32[6] = 0;
                                                            v218 = (int)(SHIBYTE(v217.m256i_u64[1]));
                                                            v120 = jni_558(env);
                                                            if (v217.m256i_i32[6] >= v120) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v108, v217.m256i_u32[6], 1, v218, String.class);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 1;
                                                            v218 = (int)(SBYTE6(v217.m256i_u64[1]));
                                                            v122 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v122) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 2;
                                                            v218 = (int)(SBYTE5(v217.m256i_u64[1]));
                                                            v124 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v124) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 3;
                                                            v126 = (int)(v217.m256i_u64[1] >>> 32);
                                                            v126 = SBYTE4(v217.m256i_u64[1]);
                                                            v127 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v127) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v126);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 4;
                                                            v129 = v217.m256i_u64[1] >> 24;
                                                            v129 = SBYTE3(v217.m256i_u64[1]);
                                                            v130 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v130) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v129);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 5;
                                                            v132 = v217.m256i_u64[1] >> 16;
                                                            v132 = SBYTE2(v217.m256i_u64[1]);
                                                            v133 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v133) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v132);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 6;
                                                            v135 = v217.m256i_u64[1] >> 8;
                                                            v135 = SBYTE1(v217.m256i_u64[1]);
                                                            v136 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v136) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v135);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 7;
                                                            v218 = (int)(((int)(v217.m256i_u64[1] >>> 32)) >>> 32);
                                                            v218 = (byte)v217.m256i_u64[1];
                                                            v138 = v217.m256i_i64[1].length;
                                                            if ((v217.m256i_i32[6] >= v138) || (v217.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v217.m256i_i64[1], v217.m256i_u32[6], 1, v218);
                                                            v217.m256i_i64[1] = v215;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v217.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v217.m256i_i64[1] = v217.m256i_i64[1].doFinal(v217.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v217.m256i_i32[4] = 0;
                                                            if (v217.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v142 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[4] >= v142) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v143 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[2] = *(v143 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v143, 2);
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u32[2]) << 56;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v217.m256i_i32[6] = 1;
                                                            v144 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v144) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v145 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v145 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v145, 2);
                                                            v217.m256i_i64[3] = 2;
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u8[16]) << 48;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v146 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v146) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v147 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v147 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v147, 2);
                                                            v217.m256i_i64[3] = 3;
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u8[16]) << 40;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v148 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v148) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v149 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v149 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v149, 2);
                                                            v217.m256i_i64[3] = 4;
                                                            v217.m256i_i64[1] = ((long)v217.m256i_u8[16]) << 32;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v150 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v150) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v151 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v151 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v151, 2);
                                                            v217.m256i_i64[3] = 5;
                                                            v217.m256i_i64[1] = (int)(v217.m256i_i32[4] << 24);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v152 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v152) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v153 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v153 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v153, 2);
                                                            v217.m256i_i64[3] = 6;
                                                            v217.m256i_i64[1] = v217.m256i_u8[16] << 16;
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v154 = v217.m256i_i64[1].length;
                                                            if (v217.m256i_i32[6] >= v154) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v155 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v155 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v155, 2);
                                                            v217.m256i_i64[3] = 7;
                                                            v217.m256i_i64[1] = (int)(v217.m256i_i16[8] << 8);
                                                            v217.m256i_i64[2] = v217.m256i_i64[1];
                                                            v156 = v217.m256i_i64[1].length;
                                                            if ((v217.m256i_i32[6] >= v156) || (v217.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v157 = GetPrimitiveArrayCritical(v217.m256i_i64[1], 0);
                                                            v217.m256i_i32[4] = *(v157 + v217.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v217.m256i_i64[1], v157, 2);
                                                            v217.m256i_i64[3] = 255;
                                                            v217.m256i_i64[1] = v217.m256i_u8[16];
                                                            *(v217.m256i_u64[1]) = *v217.m256i_i8;
                                                            v217.m256i_i64[0] = v217.m256i_i64[2];
                                                            if (v56 >= 0xFF) {
                                                            } else {
                                                                v158 = v56 + 1;
                                                            }
                                                            if (v217.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v216) >= v71.length) || (((int)v216) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v216, 1, v217.m256i_i64[0], Cipher.class);
                                                                v215 = 8;
                                                                v216 = v234;
                                                                if (8 < ((int)v234)) {
                                                                    if (v158 == 255) {
                                                                    } else {
                                                                        v197 = v158 + 1;
                                                                    }
                                                                    v216 = 8;
                                                                    v199 = 8 + 8;
                                                                    v217.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(39181, v237))) != 0) {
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
                                                                    v237 = v170.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v172 = NewGlobalRef(v237);
                                                                    v165 = sub_46EF4360ED20(env, 39181, v172);
                                                                }
                                                                v215 = sub_46EF4360F510(env, v165);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v215 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v165) >= v215.length) || (((int)v165) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v165, 1, v217.m256i_i64[0], String.class);
                                                                v215 = 8;
                                                                v216 = v234;
                                                                if (8 >= ((int)v234)) {
                                                                    hi.db = v71;
                                                                    v208 = new ConcurrentHashMap();
                                                                    if (v208 != 0) {
                                                                        if (v208 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        hi.ib = v208;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v158 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v158;
                                                            }
                                                            // label LABEL_187:
                                                            v216 = 8;
                                                            v116 = 8 + 8;
                                                            v217.m256i_i32[0] = v116;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v165 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v215 = v165.substring(v216);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(39183, v236))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v236 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v236);
                                                                v175 = sub_46EF4360ED20(env, 39183, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v215 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v215 = v215.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v216 = v109;
                                                            v217.m256i_i64[0] = v215;
                                                            v217.m256i_i32[2] = 0;
                                                            if (v215 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v217.m256i_i32[2] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[0] = *(v181 + v217.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v215, v181, 2);
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u32[0]) << 56;
                                                            v217.m256i_i64[1] = v215;
                                                            v217.m256i_i32[4] = 1;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v183 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v183, 2);
                                                            v217.m256i_i64[2] = 2;
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 48;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v185 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v185, 2);
                                                            v217.m256i_i64[2] = 3;
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 40;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v187 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v187, 2);
                                                            v217.m256i_i64[2] = 4;
                                                            v217.m256i_i64[0] = ((long)v217.m256i_u8[8]) << 32;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v189 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v189, 2);
                                                            v217.m256i_i64[2] = 5;
                                                            v217.m256i_i64[0] = (int)(v217.m256i_i32[2] << 24);
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v191 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v191, 2);
                                                            v217.m256i_i64[2] = 6;
                                                            v217.m256i_i64[0] = v217.m256i_u8[8] << 16;
                                                            v217.m256i_i64[1] = v215;
                                                            if (v217.m256i_i32[4] >= v215.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v217.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v193 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v193, 2);
                                                            v217.m256i_i64[2] = 7;
                                                            v217.m256i_i64[0] = (int)(v217.m256i_i16[4] << 8);
                                                            v217.m256i_i64[1] = v215;
                                                            if ((v217.m256i_i32[4] >= v215.length) || (v217.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v215, 0);
                                                            v217.m256i_i32[2] = *(v195 + v217.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v215, v195, 2);
                                                            *v217.m256i_i8 = v217.m256i_u8[8] | ((int)v217.m256i_u64[0]);
                                                            *(v217.m256i_u64[1]) = *v217.m256i_i8;
                                                            v217.m256i_i64[0] = v217.m256i_i64[2];
                                                            v217.m256i_i32[2] = 8;
                                                            v217.m256i_i64[1] = new byte[8];
                                                            v109 = v109 + 1;
                                                            if (v217.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
