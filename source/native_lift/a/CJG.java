package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJG
public class CJG extends CJQ implements Iterable {

    private List l; // Ljava/util/List;
    private static boolean w; // Z
    private static long a; // J
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public CJG() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef375dcdd0  (()La/CJG;)
    // lift confidence: low
    public CJG E() {
            long v7;
            long v9;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            int v29;
            long v40;
            long v42;
            long v45;
            long v51;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v74;
            long v75;
            long v78;
            long v80;
            long v85;
            long v86;
            long v90;
            long v96;
            long v98;
            long v105;
            long v110;
            long v119;
            long v121;
            long v127;
            long v131;
            long v132;
            long v134;

        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        if (CJG.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = CJG.a ^ 0x2D6BFA7D467D;
        v9 = new CJG();
        if (v9 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v9 == 0) {
            // goto LABEL_100;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(89275, v131))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v40 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v42 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v42[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v42[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v51 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v134 = v40.findStatic();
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
            v65[0] = v40;
            v65[1] = "\u00b5";
            v65[2] = v63;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v131 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v131 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v71 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(a1, 89275, v71);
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
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (self == 0) {
            // label LABEL_100:
            // goto LABEL_101;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v27 = self.method();
        v132 = self.method();
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v132 == 0) {
                // goto LABEL_100;
            }
            v132 = (int)(v132.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v132) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v27 == 0) {
                // goto LABEL_100;
            }
            v132 = v27.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CJQ.class == 0) {
                // goto LABEL_4;
            }
            if ((v132 instanceof CJQ) == 0) {
                // label LABEL_101:
                // goto LABEL_4;
            }
            if (v23 != 0) {
                // goto LABEL_134;
            }
            if (CJQ.class == 0) {
                // goto LABEL_85;
            }
            if (self.x == 0) {
                // goto LABEL_85;
            }
            if (v132 == 0) {
                // goto LABEL_83;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (CJG.class == 0) {
                // goto LABEL_85;
            }
            if (self.e == 0) {
                // goto LABEL_85;
            }
            if (v9 == 0) {
                // label LABEL_83:
                v74 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_85:
                    v75 = NativeSupport.exceptionOccurred();
                } else {
                    v75 = NativeSupport.raw(a1);
                }
                v78 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v75, IllegalStateException.class)) != 0) {
                        if (((int)(NativeSupport.raw(89276, v131))) != 0) {
                            // goto LABEL_89;
                        }
                        v96 = Object.lookup();
                        v98 = new Class[3];
                        v98[0] = MethodHandles.Lookup.class;
                        v98[1] = String.class;
                        v98[2] = MethodType.class;
                        v105 = MethodType.methodType();
                        v96.findStatic();
                        v110 = new Class[3];
                        v110[0] = Object.class;
                        v110[1] = Long.TYPE;
                        v110[2] = Long.TYPE;
                        v119 = MethodType.methodType();
                        v121 = new Object[3];
                        v121[0] = v96;
                        v121[1] = "\u00b5";
                        v121[2] = v119;
                        v131 = InternalUtil.invokeMethodHandle();
                        v131 = InternalUtil.spreadOf();
                        v127 = NewGlobalRef(v131);
                        v131 = sub_46EF4360ED20(a1, 89276, v127);
                        // label LABEL_89:
                        v80 = new Object[3];
                        v80[0] = v75;
                        v85 = Long.valueOf();
                        v80[1] = v85;
                        v86 = Long.valueOf();
                        v80[2] = v86;
                        v90 = InternalUtil.invokeSpread();
                        if (v90 == 0) {
                            // goto LABEL_100;
                        }
                        Throw();
                        // goto LABEL_4;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v75);
                // goto LABEL_4;
            }
            v90.e(0x16269D4C45E2716);
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (0 >= 0xFF) {
            } else {
                ++v29;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        // label LABEL_134:
        if (0 != 0) {
            PopLocalFrame(v9);
        }
    }

    // native EA: 0x46ef375de6e0  ((La/CJQ;)V)
    // lift confidence: low
    public void e(CJQ arg0) {
            long v6;
            long v9;
            long v11;
            long v12;
            long v13;
            long v17;
            long v25;
            long v27;
            long v28;

        if (self == 0) {
            v11 = env;
            if (NullPointerException.class == 0) {
                v12 = NativeSupport.raw(a1);
                // label LABEL_16:
                v17 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v12, IllegalStateException.class)) != 0) {
                        // goto LABEL_18;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v12);
                return;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_11;
            }
        }
        if (CJG.class == 0) {
            // label LABEL_11:
            v12 = NativeSupport.exceptionOccurred();
            // goto LABEL_16;
        }
        if (self.l == 0) {
            // goto LABEL_5;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_5;
        }
        if (arg0 == 0) {
            if (CJO.class == 0) {
                // goto LABEL_5;
            }
            if (CJO.class == 0) {
                // goto LABEL_5;
            }
            v25 = env;
            if (CJO.i == 0) {
                v6 = NativeSupport.raw(a1);
                // goto LABEL_6;
            }
            v28 = NativeSupport.raw(a1, CJO.class, CJO.i);
            if (NativeSupport.hasException()) {
                // label LABEL_5:
                v6 = NativeSupport.exceptionOccurred();
                // label LABEL_6:
                v9 = env;
                if ((NativeSupport.raw(a1, v6, IllegalStateException.class)) == 0) {
                    // goto LABEL_13;
                }
                // label LABEL_18:
                v27 = CJG.a(v6);
                if (v27 != 0) {
                    v13 = env;
                    // goto LABEL_14;
                }
                // label LABEL_35:
                return;
                return;
            }
        }
        if (v27 != 0) {
            v27 = v27.add(v28);
            return;
        }
        // goto LABEL_35;
    }

    // native EA: 0x46ef375deb30  ((Ljava/lang/String;)V)
    // lift confidence: low
    public void R(String arg0) {
            long v7;

        if (arg0 != 0) {
            v7 = new C0N();
            if (v7 == 0) {
                return;
            }
            if (v7 == 0) {
                // label LABEL_13:
                return;
            }
            super.<init>(arg0);
        }
        self.e(&0);
        return;
        // goto LABEL_13;
    }

    // native EA: 0x46ef375ded00  ((Ljava/lang/Number;)V)
    // lift confidence: low
    public void L(Number arg0) {
            long v7;

        if (arg0 != 0) {
            v7 = new C0N();
            if (v7 == 0) {
                return;
            }
            if (v7 == 0) {
                // label LABEL_13:
                return;
            }
            super.<init>(arg0);
        }
        self.e(&0);
        return;
        // goto LABEL_13;
    }

    // native EA: 0x46ef375deed0  ((Ljava/lang/Boolean;)V)
    // lift confidence: low
    public void m(Boolean arg0) {
            long v7;

        if (arg0 != 0) {
            v7 = new C0N();
            if (v7 == 0) {
                return;
            }
            if (v7 == 0) {
                // label LABEL_13:
                return;
            }
            super.<init>(arg0);
        }
        self.e(&0);
        return;
        // goto LABEL_13;
    }

    // native EA: 0x46ef375df0a0  ((I)La/CJQ;)
    // lift confidence: high
    public CJQ F(int arg0) {
            long v16;

        if (self.l != 0) {
            v16 = self.l.get(arg0);
            if ((CJQ.class == 0) || ((v16 instanceof CJQ) != 0)) {
                return null;
            }
        }
    }

    // native EA: 0x46ef375df2d0  (()I)
    // lift confidence: high
    public int G() {
        if (self.l != 0) {
            self.l.size();
        }
            return self.l.size();
    }

    // native EA: 0x46ef375df4c0  (()Z)
    // lift confidence: high
    public boolean t() {
        if (self.l != 0) {
            self.l.isEmpty();
        }
            return (self.l.isEmpty() != 0);
    }

    // native EA: 0x46ef375df680  (()Ljava/util/List;)
    // lift confidence: high
    public List T() {
            long v9;

            return v9 = Collections.unmodifiableList(self.l);
    }

    // native EA: 0x46ef375df810  (()Ljava/util/Iterator;)
    // lift confidence: medium
    public Iterator iterator() {
            long v5;

        v5 = self.T();
        if (v5 != 0) {
            v5.iterator();
            return null;
        }
        // goto LABEL_9;
    }

    // native EA: 0x46ef375df980  (()Z)
    // lift confidence: low
    public boolean i() {
            long v12;
            long v17;

        v12 = Long.valueOf(CJG.a ^ 0x6294403B950C);
        // [invalid target] CJG.a ^ 0x6294403B950C[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_19:
            return false;
        }
        v17 = self.M(CJG.a ^ 0x6294403B950C);
        if (v17 != 0) {
            v17 = (int)(v17.i());
            return false;
        }
        // goto LABEL_19;
    }

    // native EA: 0x46ef375dfe50  (()Ljava/lang/Number;)
    // lift confidence: low
    public Number S() {
            long v12;
            long v17;

        v12 = Long.valueOf(CJG.a ^ 0x6294403B950C);
        // [invalid target] CJG.a ^ 0x6294403B950C[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_19:
            return null;
        }
        v17 = self.M(CJG.a ^ 0x6294403B950C);
        if (v17 != 0) {
            v17 = v17.S();
            return null;
        }
        // goto LABEL_19;
    }

    // native EA: 0x46ef375e01c0  (()Ljava/lang/String;)
    // lift confidence: low
    public String s() {
            long v12;
            long v17;

        v12 = Long.valueOf(CJG.a ^ 0x6294403B950C);
        // [invalid target] CJG.a ^ 0x6294403B950C[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_19:
            return null;
        }
        v17 = self.M(CJG.a ^ 0x6294403B950C);
        if (v17 != 0) {
            v17 = v17.s();
            return null;
        }
        // goto LABEL_19;
    }

    // native EA: 0x46ef375e0530  (()D)
    // lift confidence: low
    public double b() {
            long v12;
            long v17;

        v12 = Long.valueOf(CJG.a ^ 0x6294403B950C);
        // [invalid target] CJG.a ^ 0x6294403B950C[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_19:
            return 0.0;
        }
        v17 = self.M(CJG.a ^ 0x6294403B950C);
        if (v17 != 0) {
            v17 = v17.b();
            return 0.0;
        }
        // goto LABEL_19;
    }

    // native EA: 0x46ef375e08d0  (()F)
    // lift confidence: low
    public float C() {
            long v12;
            long v17;

        v12 = Long.valueOf(CJG.a ^ 0x6294403B950C);
        // [invalid target] CJG.a ^ 0x6294403B950C[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_19:
            return 0.0f;
        }
        v17 = self.M(CJG.a ^ 0x6294403B950C);
        if (v17 != 0) {
            v17 = v17.C();
            return 0.0f;
        }
        // goto LABEL_19;
    }

    // native EA: 0x46ef375e0c70  (()J)
    // lift confidence: low
    public long g() {
            long v12;
            long v17;

        v12 = Long.valueOf(CJG.a ^ 0x6294403B950C);
        // [invalid target] CJG.a ^ 0x6294403B950C[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_19:
            return 0L;
        }
        v17 = self.M(CJG.a ^ 0x6294403B950C);
        if (v17 != 0) {
            v17 = v17.g();
            return 0L;
        }
        // goto LABEL_19;
    }

    // native EA: 0x46ef375e1010  (()I)
    // lift confidence: low
    public int Q() {
            long v12;
            long v17;

        v12 = Long.valueOf(CJG.a ^ 0x6294403B950C);
        // [invalid target] CJG.a ^ 0x6294403B950C[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_19:
            return 0;
        }
        v17 = self.M(CJG.a ^ 0x6294403B950C);
        if (v17 != 0) {
            v17 = v17.Q();
            return 0;
        }
        // goto LABEL_19;
    }

    // native EA: 0x46ef375e1380  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v29;
            long v32;
            long v40;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v69;
            long v70;
            long v73;
            long v75;
            long v80;
            long v81;
            long v85;
            long v86;
            long v88;
            long v90;
            long v93;
            long v94;
            long v100;
            long v101;
            long v105;
            long v107;
            long v109;
            long v116;
            long v121;
            long v130;
            long v132;
            long v138;
            byte v141;
            long v143;
            long v144;
            long v147;
            long v150;
            long v154;
            long v156;
            long v161;
            long v162;
            long v167;
            long v169;
            long v173;
            long v174;
            long v177;
            long v179;
            long v186;
            long v191;
            long v200;
            long v202;
            long v210;
            long v212;
            long v218;
            long v224;
            long v228;
            long v229;
            long v233;

        v9 = CJG.a ^ 0x4B65B1A2D4F1;
        if (((int)(NativeSupport.raw(89277, v228))) == 0) {
            v29 = Object.lookup();
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v40 = MethodType.methodType();
            v233 = v29.findStatic();
            return false;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v29;
            v56[1] = "\u00b5";
            v56[2] = v54;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 89277, v62);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // label LABEL_17:
            if ((arg0 instanceof CJG) == 0) {
                // goto LABEL_59;
            }
            if (arg0 == 0) {
                v69 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_195;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_67:
                    v70 = NativeSupport.exceptionOccurred();
                    // goto LABEL_68;
                }
            }
            if (CJG.class == 0) {
                // goto LABEL_67;
            }
            if (self.l == 0) {
                // goto LABEL_67;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            if (self == 0) {
                v69 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_195;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_67;
                }
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            if (List.class == 0) {
                // goto LABEL_67;
            }
            if (self.equals == 0) {
                // goto LABEL_67;
            }
            if (arg0.l != 0) {
                v229 = arg0.l.equals(self.l);
                return false;
                // goto LABEL_67;
            }
            v69 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_67;
            // label LABEL_195:
            v70 = NativeSupport.raw(a1);
            // label LABEL_68:
            v73 = env;
            if ((NativeSupport.raw(a1, v70, IllegalStateException.class)) != 0) {
                if (((int)(NativeSupport.raw(89284, v228))) != 0) {
                    // goto LABEL_71;
                }
                v107 = Object.lookup();
                return false;
                v109 = new Class[3];
                v109[0] = MethodHandles.Lookup.class;
                v109[1] = String.class;
                v109[2] = MethodType.class;
                v116 = MethodType.methodType();
                return false;
                v107.findStatic();
                return false;
                v121 = new Class[3];
                v121[0] = Object.class;
                v121[1] = Long.TYPE;
                v121[2] = Long.TYPE;
                v130 = MethodType.methodType();
                v132 = new Object[3];
                v132[0] = v107;
                v132[1] = "\u00b5";
                v132[2] = v130;
                v228 = InternalUtil.invokeMethodHandle();
                v228 = InternalUtil.spreadOf();
                v138 = NewGlobalRef(v228);
                // goto LABEL_126;
            }
            // label LABEL_191:
            v86 = env;
            // goto LABEL_192;
            // label LABEL_190:
            NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        if (arg0 == self) {
            return false;
        }
        // goto LABEL_17;
        v88 = NativeSupport.exceptionOccurred();
        v90 = env;
        if (IllegalStateException.class != 0) {
            if ((NativeSupport.raw(a1, v88, IllegalStateException.class)) == 0) {
                v141 = v88 instanceof IllegalStateException;
                // label LABEL_159:
                if (v141 == 0) {
                    // goto LABEL_191;
                }
                // label LABEL_161:
                if (((int)(NativeSupport.raw(89283, v228))) != 0) {
                    // label LABEL_71:
                    v75 = new Object[3];
                    v75[0] = v88;
                    v80 = Long.valueOf();
                    v75[1] = v80;
                    v81 = Long.valueOf();
                    v75[2] = v81;
                    v85 = InternalUtil.invokeSpread();
                    if (v85 != 0) {
                        v86 = env;
                        // label LABEL_192:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_59:
                    return false;
                }
                v177 = Object.lookup();
                return false;
                v179 = new Class[3];
                v179[0] = MethodHandles.Lookup.class;
                v179[1] = String.class;
                v179[2] = MethodType.class;
                v186 = MethodType.methodType();
                return false;
                v177.findStatic();
                return false;
                v191 = new Class[3];
                v191[0] = Object.class;
                v191[1] = Long.TYPE;
                v191[2] = Long.TYPE;
                v200 = MethodType.methodType();
                v202 = new Object[3];
                v202[0] = v177;
                v202[1] = "\u00b5";
                v202[2] = v200;
                v228 = InternalUtil.invokeMethodHandle();
                v228 = InternalUtil.spreadOf();
                v138 = NewGlobalRef(v228);
                // label LABEL_126:
                v228 = sub_46EF4360ED20(a1, 89283, v138);
                // goto LABEL_71;
            }
            if (((int)(NativeSupport.raw(89282, v228))) != 0) {
                // label LABEL_85:
                v93 = env;
                v94 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                v94[0] = v88;
                v100 = Long.valueOf();
                v94[1] = v100;
                v101 = Long.valueOf();
                v94[2] = v101;
                v105 = InternalUtil.invokeSpread();
                if (v105 != 0) {
                    Throw();
                } else {
                    v210 = env;
                    if (NullPointerException.class == 0) {
                        v144 = NativeSupport.raw(a1);
                        // goto LABEL_157;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_133;
                // goto LABEL_156;
            }
            // label LABEL_133:
            v144 = NativeSupport.exceptionOccurred();
            // label LABEL_157:
            v73 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_190;
            }
            v141 = NativeSupport.raw(a1, v144, IllegalStateException.class);
            // goto LABEL_159;
            v93 = env;
            if (Class.class == 0) {
                // goto LABEL_156;
            }
            v147 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            // label LABEL_156:
            v144 = NativeSupport.raw(a1);
            // goto LABEL_157;
            NativeSupport.raw(a1, v147, 2, v150);
            if (methodType == 0) {
                // goto LABEL_133;
            }
            v154 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            // goto LABEL_133;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v156 = env;
            if (self.findStatic == 0) {
                v144 = NativeSupport.raw(a1);
                // goto LABEL_157;
            }
            v224 = NativeSupport.raw(a1, aBxes);
            v143.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v161 = env;
            v162 = NativeSupport.raw(a1, 3, Class.class, 0, v224, v154, MethodHandles.Lookup.class, v228);
            v161 = env;
            NativeSupport.raw(a1, v162, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_155;
            }
            v167 = env;
            if (Long.TYPE == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_212;
            }
            v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v162[1] = v169;
            v162[2] = Long.TYPE;
            // label LABEL_155:
            // label LABEL_212:
            if ((v174 instanceof IllegalStateException) == 0) {
                v86 = env;
                // goto LABEL_192;
            }
            // goto LABEL_161;
            v161 = env;
            v212 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
            v212[0] = v143;
            v212[1] = "\u00b5";
            v212[2] = v173;
            v228 = InternalUtil.invokeMethodHandle();
            v228 = InternalUtil.spreadOf();
            v218 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 89282, v218);
            // goto LABEL_85;
            // goto LABEL_155;
            v174 = NativeSupport.raw(a1);
            // goto LABEL_212;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_191;
    }

    // native EA: 0x46ef375e3a00  (()I)
    // lift confidence: high
    public int hashCode() {
        if (self.l != 0) {
            self.l.hashCode();
        }
            return self.l.hashCode();
    }

    // native EA: 0x46ef375e3bc0  (([Ljava/lang/Object;)La/CJQ;)
    // lift confidence: low
    private CJQ M(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v35;
            long v42;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v71;
            long v72;
            long v75;
            long v78;
            long v79;
            long v85;
            long v86;
            long v90;
            byte v91;
            long v93;
            long v94;
            long v96;
            long v103;
            long v105;
            long v110;
            long v111;
            long v116;
            long v118;
            long v121;
            long v122;
            long v124;
            long v126;
            long v131;
            long v132;
            long v136;
            long v137;
            long v140;
            long v142;
            long v149;
            long v154;
            long v163;
            long v165;
            long v171;
            long v174;
            long v182;
            long v189;
            long v195;
            long v200;
            long v204;
            long v205;
            long v207;
            long v208;

        if (arg0 == 0) {
            // goto LABEL_183;
        }
        if (arg0.length <= 0) {
            // goto LABEL_184;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_184;
        }
        if (arg0[0] == 0) {
            // label LABEL_183:
            // label LABEL_184:
            return null;
        }
        v205 = arg0[0].longValue();
        v15 = CJG.a ^ v205;
        if (((int)(NativeSupport.raw(89279, v207))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v208 = v33.findStatic();
            return null;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "\u00b5";
            v58[2] = v56;
            v207 = InternalUtil.invokeMethodHandle();
            v207 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v207);
            v207 = sub_46EF4360ED20(a1, 89279, v64);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 != 0) {
            return null;
        }
        if (self == 0) {
            v71 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_167;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
        }
        if (CJG.class == 0) {
            // goto LABEL_74;
        }
        if (self.l == 0) {
            // goto LABEL_74;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (List.class == 0) {
            // goto LABEL_74;
        }
        if (self.size == 0) {
            // goto LABEL_74;
        }
        if (self.l == 0) {
            v71 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_74;
            // label LABEL_167:
            v72 = NativeSupport.raw(a1);
            // label LABEL_75:
            v75 = env;
            if (IllegalStateException.class != 0) {
                if ((NativeSupport.raw(a1, v72, IllegalStateException.class)) == 0) {
                    v91 = v72 instanceof IllegalStateException;
                    // label LABEL_120:
                    if (v91 != 0) {
                        // goto LABEL_122;
                    }
                    // label LABEL_163:
                    v137 = env;
                    // goto LABEL_164;
                }
                if (((int)(NativeSupport.raw(89281, v207))) != 0) {
                    // label LABEL_78:
                    v78 = env;
                    v79 = NativeSupport.raw(a1, 3, Object.class, 0, v17);
                    v79[0] = v72;
                    if (Long.class == 0) {
                        // goto LABEL_97;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_97;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_97;
                    }
                    v85 = Long.valueOf();
                    v79[1] = v85;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_97;
                    }
                    v86 = Long.valueOf();
                    v79[2] = v86;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_97;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_97;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_97;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_97;
                    }
                    v90 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_97;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_97;
                    }
                    if (v90 == 0) {
                        // goto LABEL_193;
                    }
                    Throw();
                    // goto LABEL_97;
                    // label LABEL_117:
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_118;
                }
                if (Object.class == 0) {
                    // goto LABEL_97;
                }
                if (lookup == 0) {
                    // goto LABEL_97;
                }
                v93 = Object.lookup();
                // goto LABEL_97;
                v78 = env;
                if (Class.class == 0) {
                    // goto LABEL_117;
                }
                v96 = NativeSupport.raw(a1, 3, Class.class, 0);
                v78 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_117;
                }
                NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
                v78 = env;
                if (String.class == 0) {
                    // goto LABEL_117;
                }
                NativeSupport.raw(a1, v96, 1, String.class);
                v78 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_117;
                }
                NativeSupport.raw(a1, v96, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_97;
                }
                v103 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_97;
                }
                // goto LABEL_97;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_97;
                }
                v105 = env;
                if (self.findStatic == 0) {
                    v94 = NativeSupport.raw(a1);
                    // goto LABEL_118;
                }
                v200 = NativeSupport.raw(a1, aBxes);
                v93.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_97;
                }
                v110 = env;
                v111 = NativeSupport.raw(a1, 3, Class.class, 0, v200, v103);
                v110 = env;
                NativeSupport.raw(a1, v111, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                v116 = env;
                if (Long.TYPE == 0) {
                    v122 = NativeSupport.raw(a1);
                    // goto LABEL_209;
                }
                v118 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v111[1] = v118;
                v111[2] = Long.TYPE;
                // label LABEL_116:
                // label LABEL_209:
                if ((v122 instanceof IllegalStateException) == 0) {
                    v137 = env;
                    // goto LABEL_164;
                }
                // label LABEL_122:
                if (((int)(NativeSupport.raw(89285, v207))) == 0) {
                    v140 = Object.lookup();
                    return null;
                    v142 = new Class[3];
                    v142[0] = MethodHandles.Lookup.class;
                    v142[1] = String.class;
                    v142[2] = MethodType.class;
                    v149 = MethodType.methodType();
                    return null;
                    v140.findStatic();
                    return null;
                    v154 = new Class[3];
                    v154[0] = Object.class;
                    v154[1] = Long.TYPE;
                    v154[2] = Long.TYPE;
                    v163 = MethodType.methodType();
                    v165 = new Object[3];
                    v165[0] = v140;
                    v165[1] = "\u00b5";
                    v165[2] = v163;
                    v207 = InternalUtil.invokeMethodHandle();
                    v207 = InternalUtil.spreadOf();
                    v171 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(a1, 89285, v171);
                }
                v126 = new Object[3];
                v126[0] = v122;
                v131 = Long.valueOf();
                v126[1] = v131;
                v132 = Long.valueOf();
                v126[2] = v132;
                v136 = InternalUtil.invokeSpread();
                if (v136 != 0) {
                    // goto LABEL_133;
                }
                // goto LABEL_183;
                v110 = env;
                v189 = NativeSupport.raw(a1, 3, Object.class, 0, v111);
                v189[0] = v93;
                v189[1] = "\u00b5";
                v189[2] = v121;
                v207 = InternalUtil.invokeMethodHandle();
                v207 = InternalUtil.spreadOf();
                v195 = NewGlobalRef(v207);
                v207 = sub_46EF4360ED20(a1, 89281, v195);
                // goto LABEL_78;
                // goto LABEL_116;
                v122 = NativeSupport.raw(a1);
                // goto LABEL_209;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_163;
        }
        v204 = v136.size();
        if (NativeSupport.hasException()) {
            // label LABEL_74:
            v72 = NativeSupport.exceptionOccurred();
            // goto LABEL_75;
        }
        v205 = 1;
        if (((int)v204) == 1) {
            if (self == 0) {
                v182 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_196;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_97:
                    v94 = NativeSupport.exceptionOccurred();
                    // label LABEL_118:
                    v124 = env;
                    if (IllegalStateException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_163;
                    }
                    v91 = NativeSupport.raw(a1, v94, IllegalStateException.class);
                    // goto LABEL_120;
                }
            }
            if (CJG.class == 0) {
                // goto LABEL_97;
            }
            if (self.l == 0) {
                // goto LABEL_97;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_97;
            }
            if (List.class == 0) {
                // goto LABEL_97;
            }
            if (self.getFirst == 0) {
                // goto LABEL_97;
            }
            if (self.l != 0) {
                v204 = self.l.getFirst();
                if (NativeSupport.hasException()) {
                    // goto LABEL_97;
                }
                if (CJQ.class == 0) {
                    // goto LABEL_97;
                }
                if ((v204 instanceof CJQ) != 0) {
                    return null;
                }
                // label LABEL_194:
                v182 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_97;
                // label LABEL_196:
                v94 = NativeSupport.raw(a1);
                // goto LABEL_118;
            }
            // label LABEL_193:
            // goto LABEL_194;
        }
        v174 = new IllegalStateException();
        if (v174 != 0) {
            if (self.l != 0) {
                if (v174 != 0) {
                    super.<init>(0);
                    // label LABEL_133:
                    v137 = env;
                    // label LABEL_164:
                    NativeSupport.raw(a1);
                    return null;
                }
            }
            // goto LABEL_183;
        }
    }

    // native EA: 0x46ef375e5fb0  (()La/CJQ;)
    // lift confidence: high
    public CJQ x() {
        if (self != 0) {
            self.E();
        }
            return self.E();
    }

    public static void r(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean H() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean w() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef375e6090  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef375e60a0  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (CJG.class == 0) {
            // goto LABEL_138;
        }
        if (CJG.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJG.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CJG.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CJG.f[0] != 0) {
            // goto LABEL_7;
        }
        if (CJG.class == 0) {
            // goto LABEL_138;
        }
        if (CJG.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJG.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CJG.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CJG.e[0] != 0) && ((CJG.e[0] instanceof String) != 0)) {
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
                    v62 = ((-50) + ((v5 >> 35) & 0x7F)) + ((((-50) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CJG.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CJG.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CJG.e[0].toCharArray();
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
                        if (CJG.class == 0) {
                            break;
                        }
                        if (CJG.f == 0) {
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
                        if (CJG.f == 0) {
                            // goto LABEL_135;
                        }
                        CJG.f[(int)v6] = v50;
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

    // native EA: 0x46ef375e6f60  (()V)
    // lift confidence: low
    private static void d() {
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
            Object[] v91 = new Object[3];
            Object[] v93 = new Object[4];
            Object[] v95 = new Object[5];
            Object[] v98 = new Object[7];
            Object[] v101 = new Object[4];
            Object[] v102 = new Object[4];
            Object[] v103 = new Object[8];
            Object[] v105 = new Object[6];
            Object[] v106 = new Object[13];

        if (((int)(NativeSupport.raw(89286, v75))) != 0) {
            if (CJG.e == 0) {
                // goto LABEL_56;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v30 = NativeSupport.newString(&0x6000150020007C);
            v75 = v30.intern();
            v32 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(env, 89286, v32);
            if (CJG.e == 0) {
                // goto LABEL_56;
            }
        }
        CJG.e[0] = v75;
        if (((int)(NativeSupport.raw(89287, v74))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v34 = NativeSupport.newString(stack);
            v74 = v34.intern();
            v36 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(env, 89287, v36);
        }
        CJG.e[1] = v74;
        if (((int)(NativeSupport.raw(89288, v73))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v37 = NativeSupport.newString(&0x7E0029001F0040);
            v73 = v37.intern();
            v39 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(env, 89288, v39);
        }
        CJG.e[2] = v73;
        if (((int)(NativeSupport.raw(89289, v72))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            v72 = v40.intern();
            v42 = NewGlobalRef(v72);
            v72 = sub_46EF4360ED20(env, 89289, v42);
        }
        CJG.e[3] = v72;
        CJG.e[4] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(89290, v71))) != 0) {
            if (CJG.f == 0) {
                // goto LABEL_56;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v43 = NativeSupport.newString(stack);
            v71 = v43.intern();
            v45 = NewGlobalRef(v71);
            v71 = sub_46EF4360ED20(env, 89290, v45);
            if (CJG.f == 0) {
                // goto LABEL_56;
            }
        }
        CJG.f[4] = v71;
        CJG.e[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(89291, v70))) != 0) {
            if (CJG.f != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v70 = v46.intern();
            v48 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 89291, v48);
            if (CJG.f != 0) {
                // label LABEL_36:
                CJG.f[5] = v70;
                if (((int)(NativeSupport.raw(89292, v69))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v69 = v49.intern();
                    v51 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 89292, v51);
                }
                CJG.e[6] = v69;
                if (((int)(NativeSupport.raw(89293, v68))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v68 = v52.intern();
                    v54 = NewGlobalRef(v68);
                    v68 = sub_46EF4360ED20(env, 89293, v54);
                }
                CJG.e[7] = v68;
                if (((int)(NativeSupport.raw(89294, v67))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v67 = v55.intern();
                    v57 = NewGlobalRef(v67);
                    v67 = sub_46EF4360ED20(env, 89294, v57);
                }
                CJG.e[8] = v67;
                if (((int)(NativeSupport.raw(89295, v66))) != 0) {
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
                    v66 = sub_46EF4360ED20(env, 89295, v60);
                }
                CJG.e[9] = v66;
                if (((int)(NativeSupport.raw(89297, v65))) != 0) {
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
                    v65 = sub_46EF4360ED20(env, 89297, v63);
                }
                CJG.e[10] = v65;
                return;
            }
        }
        // label LABEL_56:
    }

    // native EA: 0x46ef375e83f0  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = CJG.e(arg0);
        v54 = v53;
        if (CJG.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CJG.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CJG.e[0] == 0) || (v15 = CJG.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CJG.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CJG.class == 0) {
            // goto LABEL_41;
        }
        if (CJG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CJG.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CJG.class, CJG.f);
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
        if (CJG.class == 0) {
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
        if (CJG.class == 0) {
            // goto LABEL_41;
        }
        if (CJG.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CJG.class, CJG.e);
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

    // native EA: 0x46ef375e8bd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef375e9050  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        if (CJG.c == 0) {
            // goto LABEL_4;
        }
        v30 = CJG.c(arg0);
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
                if (CJG.class == 0) {
                    // goto LABEL_4;
                }
                if (CJG.d == 0) {
                    // goto LABEL_4;
                }
                v30 = CJG.d(v30);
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

    // native EA: 0x46ef375e9430  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        if (CJG.e == 0) {
            // goto LABEL_4;
        }
        v150 = CJG.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJG.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CJG.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CJG.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CJG.e[0] != 0) {
            v16 = CJG.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CJG.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CJG.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CJG.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CJG.f[0] != 0) {
                        v150 = CJG.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CJG.f[0] != 0) {
                            v150 = CJG.f[0].substring(v151);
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
                            if (CJG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJG.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CJG.f(v150);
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
                            if (CJG.f[0] != 0) {
                                v150 = CJG.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CJG.f[0] != 0) {
                                    v150 = CJG.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CJG.f[0] != 0) {
                                        v150 = CJG.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CJG.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CJG.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CJG.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CJG.e == 0) {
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
                                                if (CJG.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CJG.e[(int)v151] = v124;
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
                                                        if (CJG.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CJG.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CJG.d(v150);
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
                                            if (CJG.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJG.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(89296, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 89296, v94);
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
                                                if (((int)(NativeSupport.raw(89298, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 89298, v148);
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
                                            if (CJG.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJG.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CJG.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CJG.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CJG.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CJG.f(&0x19CA82A61A7CD);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CJG.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CJG.class == 0) {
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
        v108 = CJG.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CJG.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CJG.e[0].getKey();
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

    // native EA: 0x46ef375eb410  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef375ebb90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        if (CJG.c == 0) {
            // goto LABEL_4;
        }
        v37 = CJG.c(arg0);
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
                if (CJG.class == 0) {
                    // goto LABEL_4;
                }
                if (CJG.d == 0) {
                    // goto LABEL_4;
                }
                v37 = CJG.d(v37);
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

    // native EA: 0x46ef375ebff0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        if (CJG.e == 0) {
            // goto LABEL_4;
        }
        v315 = CJG.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJG.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CJG.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CJG.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CJG.e[0] == 0) || (v16 = CJG.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CJG.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CJG.e[0] != 0) {
                v315 = CJG.e[0].getKey();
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
        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        if (CJG.f == 0) {
            // goto LABEL_4;
        }
        v315 = CJG.f(v315);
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
                if (CJG.class == 0) {
                    // goto LABEL_4;
                }
                if (CJG.f == 0) {
                    // goto LABEL_4;
                }
                v315 = CJG.f(v315);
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
        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CJG.c == 0) {
                // goto LABEL_4;
            }
            v315 = CJG.c(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(89299, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 89299, v105);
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
                v315 = CJG.f(&0x19CA82A61A7CD);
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
                            if (CJG.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJG.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CJG.d(v315);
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
                        if (CJG.e == 0) {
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
                        if (CJG.e == 0) {
                            // goto LABEL_289;
                        }
                        CJG.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(89300, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 89300, v172);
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
                        if (((int)(NativeSupport.raw(89301, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 89301, v197);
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
                        if (CJG.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJG.e[0].getName();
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
                        if (CJG.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJG.e[0].getName();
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
                                if (((int)(NativeSupport.raw(89302, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 89302, v223);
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
                        if (CJG.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CJG.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CJG.f(&0x19CA82A61A7CD);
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
            if (CJG.class == 0) {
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

    // native EA: 0x46ef375ef510  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 197)) > 0x3A) || (, !(_bittest64(&0x402000000000001, (int)(v139 + 59))))) {
            if (((int)v139) != 110) {
                if (CJG.class == 0) {
                    // goto LABEL_19;
                }
                if (CJG.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CJG.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CJG.class, CJG.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CJG.e == 0) {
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
                v139 = NativeSupport.raw(a1, CJG.class, CJG.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CJG.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CJG.class, CJG.e, arg4);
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
                                    if (v139 == 181) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 223) {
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
        if (CJG.class == 0) {
            // goto LABEL_19;
        }
        if (CJG.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CJG.class, CJG.g, arg4);
        v20 = env;
        if (CJG.e == 0) {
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
        v139 = NativeSupport.raw(a1, CJG.class, CJG.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CJG.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CJG.class, CJG.e, arg4);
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
                            case 110:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 255:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 246:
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
        if (((int)(NativeSupport.raw(89303, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 89303, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(89304, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 89304, v111);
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
        if (((int)(NativeSupport.raw(89305, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 89305, v114);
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

    // native EA: 0x46ef375f1330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = CJG.b(arg0);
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

    // native EA: 0x46ef375f19b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CJG.class == 0) {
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
        if (CJG.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(89307, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4A0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 89307, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(89308, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 89308, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(89310, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 89310, v79);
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
            super.<init>(v86, CJG.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef375f2b70  (()V)
    // lift confidence: medium
    private static void _5cb3e5b6219bbc427aeb55e1191cf3ef() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v40;
            long v45;
            long v46;
            long v52;
            long v54;
            long v61;
            long v69;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v96;
            long v104;
            long v109;
            long v118;
            long v120;
            long v124;
            long v129;
            long v130;

        v130 = Object.lookup();
        if (v130 != 0) {
            v130 = v130.lookupClass();
            v130 = odd.zm(v130);
            CJG.a = v130;
            v13 = CJG.a ^ 0x1DC88511E55F;
            v130 = (int)(((CJG.a ^ 0x1DC88511E55F) >> 32) >>> 32);
            v130 = 11;
            v130 = new Object[(int)v130];
            if (v130 != 0) {
                CJG.e = v130;
                v130 = 11;
                v130 = new String[(int)v130];
                if (v130 != 0) {
                    CJG.f = v130;
                    CJG.d();
                    if (((int)(NativeSupport.raw(89306, v129))) == 0) {
                        v52 = Object.lookup();
                        return;
                        v54 = new Class[3];
                        v54[0] = MethodHandles.Lookup.class;
                        v54[1] = String.class;
                        v54[2] = MethodType.class;
                        v61 = MethodType.methodType();
                        v52.findStatic();
                        v69 = new Class[2];
                        v69[0] = Long.TYPE;
                        v69[1] = Long.TYPE;
                        v77 = MethodType.methodType();
                        v79 = new Object[3];
                        v79[0] = v52;
                        v79[1] = "\u00b5";
                        v79[2] = v77;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v85 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 89306, v85);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v130 = (int)(v33.booleanValue());
                    v130 = 1;
                    if (((int)(NativeSupport.raw(89309, v129))) == 0) {
                        v87 = Object.lookup();
                        return;
                        v89 = new Class[3];
                        v89[0] = MethodHandles.Lookup.class;
                        v89[1] = String.class;
                        v89[2] = MethodType.class;
                        v96 = MethodType.methodType();
                        return;
                        v87.findStatic();
                        v104 = new Class[3];
                        v109 = env;
                        NativeSupport.raw(a1, v104, 0, Boolean.TYPE);
                        v104[1] = Long.TYPE;
                        v104[2] = Long.TYPE;
                        v118 = MethodType.methodType();
                        v120 = new Object[3];
                        v120[0] = v87;
                        v120[1] = "\u00b5";
                        v120[2] = v118;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v124 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 89309, v124);
                    }
                    v36 = new Object[3];
                    v40 = Boolean.valueOf();
                    v36[0] = v40;
                    v45 = Long.valueOf();
                    v36[1] = v45;
                    v46 = Long.valueOf();
                    v36[2] = v46;
                    InternalUtil.invokeSpread();
                }
            }
        }
    }

}
