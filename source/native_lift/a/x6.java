package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/x6  (readable: AimAssist)
// module: Aim Assist
public class x6 extends xC implements F5 {

    private bZ A; // La/bZ;
    private ri a; // La/ri;
    private ri j; // La/ri;
    private ri z; // La/ri;
    private bN Z; // La/bN;
    private bv M; // La/bv;
    private bN D; // La/bN;
    private AV J; // La/AV;
    private bt p; // La/bt;
    private b2 b; // La/b2;
    private AQ k; // La/AQ;
    private A5 R; // La/A5;
    private bu s; // La/bu;
    private rR u; // La/rR;
    private rR c; // La/rR;
    private rR n; // La/rR;
    private AL I; // La/AL;
    private Ae O; // La/Ae;
    private d3 r; // La/d3;
    private Fc S; // La/Fc;
    private zr N; // La/zr;
    private float v; // F
    private static long d; // J
    private static String[] f; // [Ljava/lang/String;
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static long[] l; // [J
    private static ConcurrentMap o; // Ljava/util/concurrent/ConcurrentMap;
    private static Map q; // Ljava/util/Map;
    private static Object[] w; // [Ljava/lang/Object;
    private static String[] E; // [Ljava/lang/String;

    public x6() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4264cd00  (()V)
    // lift confidence: low
    public void W() {
            long v15;

        super.W();
        v15 = Long.valueOf(x6.d ^ 0x26E6B889875C);
        // [invalid target] x6.d ^ 0x26E6B889875C[0] = /*value unresolved*/ null;
        self.r(x6.d ^ 0x26E6B889875C);
        return;
        // goto LABEL_19;
    }

    public oD f(cC arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public void x(cC arg0, J arg1, Dw arg2) {
        // non-native method; body present in original jar bytecode
    }

    public void x(YT arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef4264d1e0  ((La/Yw;)V)
    // lift confidence: high
    public void I(Yw arg0) {
        self.v = arg0;
    }

    // native EA: 0x46ef4264d2d0  ((La/Ya;)V)
    // lift confidence: low
    public void k(Ya arg0) {
            long v12;

        v12 = Long.valueOf(x6.d ^ 0x26E6B889875C);
        // [invalid target] x6.d ^ 0x26E6B889875C[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.r(x6.d ^ 0x26E6B889875C);
        }
    }

    private TU R(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef4264d590  (([Ljava/lang/Object;)La/zr;)
    // lift confidence: low
    private zr a(Object[] arg0) {
            byte v8;
            long v15;
            long v24;
            long v29;
            long v30;
            long v34;
            long v39;
            long v44;
            long v45;
            long v49;
            long v55;
            long v57;
            long v63;
            long v71;
            long v80;
            long v82;
            long v88;
            long v90;
            long v95;
            long v96;
            long v100;
            long v116;
            long v118;
            long v124;
            long v132;
            long v141;
            long v143;
            long v149;
            long v151;
            long v156;
            long v157;
            long v161;
            long v166;
            long v168;
            long v174;
            long v179;
            long v188;
            long v190;
            long v196;
            long v198;
            long v203;
            long v204;
            long v208;
            long v224;
            long v226;
            long v232;
            long v240;
            long v243;
            long v252;
            long v254;
            long v260;
            long v263;
            long v265;
            long v271;
            long v279;
            long v289;
            long v291;
            long v297;
            long v305;
            long v306;
            long v307;
            long v308;
            long v312;
            long v313;

        v308 = 0;
        if (arg0 == 0) {
            // goto LABEL_255;
        }
        if (arg0.length <= 0) {
            // goto LABEL_258;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_258:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_255;
        }
        v307 = arg0[0].longValue();
        v15 = x6.d ^ v307;
        v306 = NY.F();
        if (self == 0) {
        }
        if (v306 == 0) {
            // goto LABEL_255;
        }
        v306 = v306.C(self.M);
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(6853, v305))) == 0) {
            v224 = Object.lookup();
            return null;
            v226 = new Class[3];
            v226[0] = MethodHandles.Lookup.class;
            v226[1] = String.class;
            v226[2] = MethodType.class;
            v232 = MethodType.methodType();
            return null;
            v224.findStatic();
            v240 = new Class[3];
            v243 = env;
            NativeSupport.raw(a1, v240, 0, Object.class);
            v240[1] = Long.TYPE;
            v240[2] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v224;
            v254[1] = "P";
            v254[2] = v252;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v260 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 6853, v260);
        }
        v24 = new Object[3];
        v24[0] = self.n;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        v307 = (int)(v34.booleanValue());
        if (v306 == 0) {
            // goto LABEL_255;
        }
        v306 = v306.x(v307);
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(6854, v305))) == 0) {
            v263 = Object.lookup();
            return null;
            v265 = new Class[3];
            v265[0] = MethodHandles.Lookup.class;
            v265[1] = String.class;
            v265[2] = MethodType.class;
            v271 = MethodType.methodType();
            return null;
            v312 = v263.findStatic();
            v279 = new Class[3];
            v279[0] = Object.class;
            v279[1] = Long.TYPE;
            v279[2] = Long.TYPE;
            v289 = MethodType.methodType();
            v291 = new Object[3];
            v291[0] = v263;
            v291[1] = "P";
            v291[2] = v289;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v297 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 6854, v297);
        }
        v39 = new Object[3];
        v39[0] = self.u;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        v307 = (int)(v49.booleanValue());
        if (v306 == 0) {
            // goto LABEL_255;
        }
        v306 = v306.h(v307);
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(6856, v305))) == 0) {
            v55 = Object.lookup();
            return null;
            v57 = new Class[3];
            v57[0] = MethodHandles.Lookup.class;
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v63 = MethodType.methodType();
            return null;
            v313 = v55.findStatic();
            v71 = new Class[3];
            v71[0] = Object.class;
            v71[1] = Long.TYPE;
            v71[2] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v55;
            v82[1] = "P";
            v82[2] = v80;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 6856, v88);
        }
        v90 = new Object[3];
        v90[0] = self.c;
        v95 = Long.valueOf();
        v90[1] = v95;
        v96 = Long.valueOf();
        v90[2] = v96;
        v100 = InternalUtil.invokeSpread();
        v307 = (int)(v100.booleanValue());
        if (v306 == 0) {
            // goto LABEL_255;
        }
        v306 = v306.J(v307);
        if (self == 0) {
        }
        if (v306 == 0) {
            // goto LABEL_255;
        }
        v306 = v306.l(self.R);
        if (v306 == 0) {
            // goto LABEL_255;
        }
        v306 = v306.W();
        if (self == 0) {
        }
        if (self.S == 0) {
            // goto LABEL_255;
        }
        self.S.A();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(6857, v305))) == 0) {
            v116 = Object.lookup();
            return null;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v124 = MethodType.methodType();
            return null;
            v312 = v116.findStatic();
            v132 = new Class[3];
            v132[0] = Object.class;
            v132[1] = Long.TYPE;
            v132[2] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v116;
            v143[1] = "P";
            v143[2] = v141;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 6857, v149);
        }
        v151 = new Object[3];
        v151[0] = self.D;
        v156 = Long.valueOf();
        v151[1] = v156;
        v157 = Long.valueOf();
        v151[2] = v157;
        v161 = InternalUtil.invokeSpread();
        v307 = v161.floatValue();
        if (((int)(NativeSupport.raw(6859, v305))) == 0) {
            v166 = Object.lookup();
            return null;
            v168 = new Class[3];
            v168[0] = MethodHandles.Lookup.class;
            v168[1] = String.class;
            v168[2] = MethodType.class;
            v174 = MethodType.methodType();
            return null;
            v312 = v166.findStatic();
            return null;
            v179 = new Class[3];
            v179[0] = Object.class;
            v179[1] = Long.TYPE;
            v179[2] = Long.TYPE;
            v188 = MethodType.methodType();
            v190 = new Object[3];
            v190[0] = v166;
            v190[1] = "P";
            v190[2] = v188;
            v305 = InternalUtil.invokeMethodHandle();
            v305 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v305);
            v305 = sub_46EF4360ED20(a1, 6859, v196);
        }
        v198 = new Object[3];
        v198[0] = self.b;
        v203 = Long.valueOf();
        v198[1] = v203;
        v204 = Long.valueOf();
        v198[2] = v204;
        v208 = InternalUtil.invokeSpread();
        if (self.S != 0) {
            self.S.g(v307);
            if (self == 0) {
            }
            if (self.S != 0) {
                self.S.u(v306);
                if (self == 0) {
                }
                if (self.S != 0) {
                    v306 = self.S.g();
                    return null;
                }
                // goto LABEL_255;
                return null;
            }
        }
        // label LABEL_255:
        // goto LABEL_258;
    }

    // native EA: 0x46ef42651680  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void r(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v27;
            long v38;
            long v40;
            long v43;
            long v49;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v75;
            long v76;
            long v78;

        if (arg0 == 0) {
            // goto LABEL_44;
        }
        if (arg0.length <= 0) {
            // goto LABEL_44;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_44:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_46;
        }
        v11 = arg0[0].longValue();
        v78 = v11 ^ x6.d;
        if (((int)(NativeSupport.raw(6861, v76))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v49 = MethodType.methodType();
            v75 = v38.findStatic();
            return;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "\u00da";
            v63[2] = v61;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 6861, v69);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 == 0) {
            // goto LABEL_46;
        }
        v27.c(self);
        if (self == 0) {
        }
        if (self.S != 0) {
            self.S.A();
            self.N = 0;
            v78 = 0;
            self.v = arg0;
        } else {
            // label LABEL_46:
        }
    }

    // native EA: 0x46ef426524e0  (()La/bZ;)
    // lift confidence: high
    public bZ D() {
            return self.A;
    }

    // native EA: 0x46ef426525e0  (()La/ri;)
    // lift confidence: high
    public ri Y() {
            return self.a;
    }

    // native EA: 0x46ef426526e0  (()La/ri;)
    // lift confidence: high
    public ri C() {
            return self.j;
    }

    // native EA: 0x46ef426527e0  (()La/ri;)
    // lift confidence: high
    public ri A() {
            return self.z;
    }

    // native EA: 0x46ef426528e0  (()La/bN;)
    // lift confidence: high
    public bN u() {
            return self.Z;
    }

    // native EA: 0x46ef426529e0  (()La/bv;)
    // lift confidence: high
    public bv Q() {
            return self.M;
    }

    // native EA: 0x46ef42652ae0  (()La/bN;)
    // lift confidence: high
    public bN k() {
            return self.D;
    }

    // native EA: 0x46ef42652be0  (()La/AV;)
    // lift confidence: high
    public AV w() {
            return self.J;
    }

    public bt x() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef42652ce0  (()La/b2;)
    // lift confidence: high
    public b2 C() {
            return self.b;
    }

    // native EA: 0x46ef42652de0  (()La/AQ;)
    // lift confidence: high
    public AQ s() {
            return self.k;
    }

    // native EA: 0x46ef42652ee0  (()La/A5;)
    // lift confidence: high
    public A5 g() {
            return self.R;
    }

    // native EA: 0x46ef42652fe0  (()La/bu;)
    // lift confidence: high
    public bu C() {
            return self.s;
    }

    // native EA: 0x46ef426530e0  (()La/rR;)
    // lift confidence: high
    public rR o() {
            return self.u;
    }

    // native EA: 0x46ef426531e0  (()La/rR;)
    // lift confidence: high
    public rR G() {
            return self.c;
    }

    // native EA: 0x46ef426532e0  (()La/rR;)
    // lift confidence: high
    public rR b() {
            return self.n;
    }

    // native EA: 0x46ef426533e0  (()La/AL;)
    // lift confidence: high
    public AL I() {
            return self.I;
    }

    // native EA: 0x46ef426534e0  (()La/Ae;)
    // lift confidence: high
    public Ae w() {
            return self.O;
    }

    // native EA: 0x46ef426535e0  (()La/d3;)
    // lift confidence: high
    public d3 o() {
            return self.r;
    }

    // native EA: 0x46ef426536e0  (()La/Fc;)
    // lift confidence: high
    public Fc V() {
            return self.S;
    }

    // native EA: 0x46ef426537e0  (()La/zr;)
    // lift confidence: high
    public zr t() {
            return self.N;
    }

    // native EA: 0x46ef426538e0  (()F)
    // lift confidence: high
    public float w() {
            return self.v;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef426539f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42653a00  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef42654190  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x65D9;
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
        if (x6.class == 0) {
            // goto LABEL_186;
        }
        if (x6.g == 0) {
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
        if (x6.g == 0) {
            // goto LABEL_183;
        }
        v129 = x6.g.get(v9);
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
        if (x6.class == 0) {
            // goto LABEL_23;
        }
        if (x6.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (x6.h == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, x6.class, x6.h);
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
        if (((int)(NativeSupport.raw(6865, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 6865, v84);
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
        if (((int)(NativeSupport.raw(6866, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 6866, v108);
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
                    v129 = NativeSupport.raw(a1, x6.class, x6.h);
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
                                    if (x6.f == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= x6.f.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(6870, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 6870, v112);
                                    }
                                    if (x6.f[0] == 0) {
                                        break;
                                    }
                                    v129 = x6.f[0].getBytes(v106);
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
                                    v129 = x6.a(v129);
                                    if (x6.g == 0) {
                                        break;
                                    }
                                    v129 = x6.g.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(6867, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x360078002F0061);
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
                v30 = sub_46EF4360ED20(a1, 6867, v58);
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

    // native EA: 0x46ef42655e90  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef42655f60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = x6.a(v67);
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

    // native EA: 0x46ef42656ad0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (x6.class == 0) {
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
        if (x6.class == 0) {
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
        if (((int)(NativeSupport.raw(6868, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 6868, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(6869, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 6869, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(6871, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 6871, v82);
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
            super.<init>(v89, x6.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef42657c80  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x30ED;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (x6.o == 0) {
            // goto LABEL_206;
        }
        v158 = x6.o.get(v9);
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
        if (x6.l == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= x6.l.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(x6.l, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(x6.l, v40, 2);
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
        if (x6.q == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = x6.q.get(v158);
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
            if (((int)(NativeSupport.raw(6872, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 6872, v119);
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
            if (((int)(NativeSupport.raw(6876, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 6876, v125);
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
                        if (((int)(NativeSupport.raw(6880, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x360078002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 6880, v155);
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
            if (x6.class == 0) {
                // goto LABEL_185;
            }
            if (x6.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (x6.q == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, x6.class, x6.q);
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
        if (x6.o == 0) {
            // goto LABEL_206;
        }
        v158 = x6.o.putIfAbsent(v9);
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

    // native EA: 0x46ef42659f60  ((IJIIJ)I)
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

    // native EA: 0x46ef4265a030  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = x6.b(v73);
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

    // native EA: 0x46ef4265ac30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (x6.class == 0) {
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
        if (((int)(NativeSupport.raw(6873, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 6873, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(6874, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 6874, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(6875, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 6875, v86);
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

    // native EA: 0x46ef4265bea0  ((JJ)I)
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
        if (x6.class == 0) {
            // goto LABEL_138;
        }
        if (x6.E == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (x6.E == 0) {
            // goto LABEL_135;
        }
        if (v6 >= x6.E.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (x6.E[0] != 0) {
            // goto LABEL_7;
        }
        if (x6.class == 0) {
            // goto LABEL_138;
        }
        if (x6.w == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (x6.w == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= x6.w.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((x6.w[0] != 0) && ((x6.w[0] instanceof String) != 0)) {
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
                    v62 = ((-22) + ((v5 >> 35) & 0x7F)) + ((((-22) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = x6.w[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (x6.w[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = x6.w[0].toCharArray();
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
                        if (x6.class == 0) {
                            break;
                        }
                        if (x6.E == 0) {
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
                        if (x6.E == 0) {
                            // goto LABEL_135;
                        }
                        x6.E[(int)v6] = v50;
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

    // native EA: 0x46ef4265cd60  (()V)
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
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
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
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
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
            long v270;
            long v272;
            long v274;
            long v276;
            long v278;
            long v280;
            long v282;
            long v284;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v320;
            long v322;
            long v324;
            long v326;
            long v328;
            long v330;
            long v332;
            long v334;
            long v336;
            long v338;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
            long v362;
            long v364;
            long v366;
            long v368;
            long v370;
            long v372;
            long v374;
            long v376;
            long v378;
            long v380;
            long v382;
            long v384;
            long v386;
            long v388;
            long v390;
            long v392;
            long v394;
            long v396;
            long v398;
            long v400;
            long v402;
            long v404;
            long v406;
            long v408;
            long v410;
            long v412;
            long v414;
            long v416;
            long v418;
            long v420;
            long v422;
            long v424;
            long v426;
            long v428;
            long v430;
            long v432;
            long v434;
            long v436;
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
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v456;
            long v457;
            long v458;
            long v459;
            long v460;
            long v461;
            long v462;
            long v463;
            long v464;
            long v465;
            long v466;
            long v467;
            long v468;
            long v469;
            long v470;
            long v471;
            long v472;
            long v473;
            long v474;
            long v475;
            long v476;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;
            long v491;
            long v492;
            long v493;
            long v494;
            long v495;
            long v496;
            long v497;
            long v498;
            long v499;
            long v500;
            long v501;
            long v502;
            long v503;
            long v504;
            long v505;
            long v506;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;
            long v512;
            long v513;
            long v514;
            long v515;
            long v516;
            long v517;
            long v518;
            long v519;
            long v520;
            long v521;
            long v522;
            long v523;
            long v524;
            long v525;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            long v536;
            Object[] v677 = new Object[2];
            Object[] v679 = new Object[3];
            Object[] v682 = new Object[4];
            Object[] v685 = new Object[3];
            Object[] v687 = new Object[4];
            Object[] v689 = new Object[4];
            Object[] v691 = new Object[5];
            Object[] v694 = new Object[5];
            Object[] v697 = new Object[5];
            Object[] v700 = new Object[5];
            Object[] v703 = new Object[5];
            Object[] v706 = new Object[5];
            Object[] v709 = new Object[5];
            Object[] v712 = new Object[5];
            Object[] v715 = new Object[6];
            Object[] v718 = new Object[8];
            Object[] v721 = new Object[8];
            Object[] v724 = new Object[8];
            Object[] v727 = new Object[8];
            Object[] v730 = new Object[8];
            Object[] v733 = new Object[8];
            Object[] v756 = new Object[4];
            Object[] v757 = new Object[4];
            Object[] v758 = new Object[4];
            Object[] v759 = new Object[8];
            Object[] v761 = new Object[8];
            Object[] v763 = new Object[6];
            Object[] v764 = new Object[6];
            Object[] v765 = new Object[6];
            Object[] v766 = new Object[6];
            Object[] v767 = new Object[6];
            Object[] v768 = new Object[6];
            Object[] v769 = new Object[6];
            Object[] v770 = new Object[6];
            Object[] v771 = new Object[6];
            Object[] v772 = new Object[6];
            Object[] v773 = new Object[6];
            Object[] v774 = new Object[6];
            Object[] v775 = new Object[6];
            Object[] v776 = new Object[6];
            Object[] v777 = new Object[6];
            Object[] v778 = new Object[6];
            Object[] v779 = new Object[6];
            Object[] v780 = new Object[6];
            Object[] v781 = new Object[6];
            Object[] v782 = new Object[6];
            Object[] v783 = new Object[6];
            Object[] v784 = new Object[6];
            Object[] v785 = new Object[6];
            Object[] v786 = new Object[8];
            Object[] v787 = new Object[8];
            Object[] v788 = new Object[11];
            Object[] v790 = new Object[8];
            Object[] v791 = new Object[8];
            Object[] v792 = new Object[8];
            Object[] v793 = new Object[8];
            Object[] v794 = new Object[15];

        if (((int)(NativeSupport.raw(6877, v536))) != 0) {
            if (x6.w != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x55001800190003);
            v536 = v35.intern();
            v37 = NewGlobalRef(v536);
            v536 = sub_46EF4360ED20(env, 6877, v37);
            if (x6.w != 0) {
                // label LABEL_7:
                x6.w[0] = v536;
                x6.w[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(6878, v535))) != 0) {
                    if (x6.E != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v535 = v39.intern();
                    v41 = NewGlobalRef(v535);
                    v535 = sub_46EF4360ED20(env, 6878, v41);
                    if (x6.E != 0) {
                        // label LABEL_17:
                        x6.E[1] = v535;
                        if (((int)(NativeSupport.raw(6879, v534))) != 0) {
                        } else {
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x4C0076003D005E);
                            v534 = v42.intern();
                            v44 = NewGlobalRef(v534);
                            v534 = sub_46EF4360ED20(env, 6879, v44);
                        }
                        x6.w[2] = v534;
                        if (((int)(NativeSupport.raw(6881, v533))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v533 = v45.intern();
                            v47 = NewGlobalRef(v533);
                            v533 = sub_46EF4360ED20(env, 6881, v47);
                        }
                        x6.w[3] = v533;
                        if (((int)(NativeSupport.raw(6882, v532))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x280016006D0026);
                            v532 = v48.intern();
                            v50 = NewGlobalRef(v532);
                            v532 = sub_46EF4360ED20(env, 6882, v50);
                        }
                        x6.w[4] = v532;
                        if (((int)(NativeSupport.raw(6883, v531))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x17002A0060001C);
                            v531 = v51.intern();
                            v53 = NewGlobalRef(v531);
                            v531 = sub_46EF4360ED20(env, 6883, v53);
                        }
                        x6.w[5] = v531;
                        if (((int)(NativeSupport.raw(6884, v530))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x4E007600160022);
                            v530 = v54.intern();
                            v56 = NewGlobalRef(v530);
                            v530 = sub_46EF4360ED20(env, 6884, v56);
                        }
                        x6.w[6] = v530;
                        if (((int)(NativeSupport.raw(6885, v529))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x2A001B001C0027);
                            v529 = v57.intern();
                            v59 = NewGlobalRef(v529);
                            v529 = sub_46EF4360ED20(env, 6885, v59);
                        }
                        x6.w[7] = v529;
                        if (((int)(NativeSupport.raw(6886, v528))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x3B0061006B0054);
                            v528 = v60.intern();
                            v62 = NewGlobalRef(v528);
                            v528 = sub_46EF4360ED20(env, 6886, v62);
                        }
                        x6.w[8] = v528;
                        if (((int)(NativeSupport.raw(6887, v527))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v527 = v63.intern();
                            v65 = NewGlobalRef(v527);
                            v527 = sub_46EF4360ED20(env, 6887, v65);
                        }
                        x6.w[9] = v527;
                        if (((int)(NativeSupport.raw(6888, v526))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x1A004D004E0064);
                            v526 = v66.intern();
                            v68 = NewGlobalRef(v526);
                            v526 = sub_46EF4360ED20(env, 6888, v68);
                        }
                        x6.w[10] = v526;
                        if (((int)(NativeSupport.raw(6889, v525))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&7667808);
                            v525 = v69.intern();
                            v71 = NewGlobalRef(v525);
                            v525 = sub_46EF4360ED20(env, 6889, v71);
                        }
                        x6.w[11] = v525;
                        if (((int)(NativeSupport.raw(6890, v524))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x2400700052000A);
                            v524 = v72.intern();
                            v74 = NewGlobalRef(v524);
                            v524 = sub_46EF4360ED20(env, 6890, v74);
                        }
                        x6.w[12] = v524;
                        x6.w[13] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(6891, v523))) != 0) {
                            if (x6.E != 0) {
                                // label LABEL_60:
                                x6.E[13] = v523;
                                if (((int)(NativeSupport.raw(6892, v522))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x2A00320053000B);
                                    v522 = v78.intern();
                                    v80 = NewGlobalRef(v522);
                                    v522 = sub_46EF4360ED20(env, 6892, v80);
                                }
                                x6.w[14] = v522;
                                if (((int)(NativeSupport.raw(6893, v521))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x5B0030007E000C);
                                    v521 = v81.intern();
                                    v83 = NewGlobalRef(v521);
                                    v521 = sub_46EF4360ED20(env, 6893, v83);
                                }
                                x6.w[15] = v521;
                                if (((int)(NativeSupport.raw(6894, v520))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x43004D001E0065);
                                    v520 = v85.intern();
                                    v87 = NewGlobalRef(v520);
                                    v520 = sub_46EF4360ED20(env, 6894, v87);
                                }
                                x6.w[16] = v520;
                                if (((int)(NativeSupport.raw(6895, v519))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x5000440027002A);
                                    v519 = v89.intern();
                                    v91 = NewGlobalRef(v519);
                                    v519 = sub_46EF4360ED20(env, 6895, v91);
                                }
                                x6.w[17] = v519;
                                x6.w[18] = Void.TYPE;
                                if (((int)(NativeSupport.raw(6896, v518))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v100 = NativeSupport.newString(stack);
                                    v518 = v100.intern();
                                    v102 = NewGlobalRef(v518);
                                    v518 = sub_46EF4360ED20(env, 6896, v102);
                                }
                                if (x6.E != 0) {
                                    x6.E[18] = v518;
                                    if (((int)(NativeSupport.raw(6897, v517))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x29001F000B0077);
                                        v517 = v104.intern();
                                        v106 = NewGlobalRef(v517);
                                        v517 = sub_46EF4360ED20(env, 6897, v106);
                                    }
                                    x6.w[19] = v517;
                                    if (((int)(NativeSupport.raw(6898, v516))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x3C002D00420026);
                                        v516 = v108.intern();
                                        v110 = NewGlobalRef(v516);
                                        v516 = sub_46EF4360ED20(env, 6898, v110);
                                    }
                                    x6.w[20] = v516;
                                    if (((int)(NativeSupport.raw(6900, v515))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x1A003F003D0024);
                                        v515 = v112.intern();
                                        v114 = NewGlobalRef(v515);
                                        v515 = sub_46EF4360ED20(env, 6900, v114);
                                    }
                                    x6.w[21] = v515;
                                    x6.w[22] = Float.TYPE;
                                    if (((int)(NativeSupport.raw(6901, v514))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v123 = NativeSupport.newString(stack);
                                        v514 = v123.intern();
                                        v125 = NewGlobalRef(v514);
                                        v514 = sub_46EF4360ED20(env, 6901, v125);
                                    }
                                    if (x6.E != 0) {
                                        x6.E[22] = v514;
                                        if (((int)(NativeSupport.raw(6902, v513))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x63002100750031);
                                            v513 = v127.intern();
                                            v129 = NewGlobalRef(v513);
                                            v513 = sub_46EF4360ED20(env, 6902, v129);
                                        }
                                        x6.w[23] = v513;
                                        if (((int)(NativeSupport.raw(6904, v512))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x3E0067003B004F);
                                            v512 = v131.intern();
                                            v133 = NewGlobalRef(v512);
                                            v512 = sub_46EF4360ED20(env, 6904, v133);
                                        }
                                        x6.w[24] = v512;
                                        if (((int)(NativeSupport.raw(6905, v511))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x2E006B001B0015);
                                            v511 = v135.intern();
                                            v137 = NewGlobalRef(v511);
                                            v511 = sub_46EF4360ED20(env, 6905, v137);
                                        }
                                        x6.w[25] = v511;
                                        if (((int)(NativeSupport.raw(6906, v510))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x4A00700057004C);
                                            v510 = v139.intern();
                                            v141 = NewGlobalRef(v510);
                                            v510 = sub_46EF4360ED20(env, 6906, v141);
                                        }
                                        x6.w[26] = v510;
                                        if (((int)(NativeSupport.raw(6907, v509))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x3E00180062006D);
                                            v509 = v143.intern();
                                            v145 = NewGlobalRef(v509);
                                            v509 = sub_46EF4360ED20(env, 6907, v145);
                                        }
                                        x6.w[27] = v509;
                                        if (((int)(NativeSupport.raw(6908, v508))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x20006500080009);
                                            v508 = v147.intern();
                                            v149 = NewGlobalRef(v508);
                                            v508 = sub_46EF4360ED20(env, 6908, v149);
                                        }
                                        x6.w[28] = v508;
                                        if (((int)(NativeSupport.raw(6909, v507))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0x16007600290003);
                                            v507 = v151.intern();
                                            v153 = NewGlobalRef(v507);
                                            v507 = sub_46EF4360ED20(env, 6909, v153);
                                        }
                                        x6.w[29] = v507;
                                        if (((int)(NativeSupport.raw(6910, v506))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x7A0009005E000B);
                                            v506 = v155.intern();
                                            v157 = NewGlobalRef(v506);
                                            v506 = sub_46EF4360ED20(env, 6910, v157);
                                        }
                                        x6.w[30] = v506;
                                        if (((int)(NativeSupport.raw(6911, v505))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x1B007000670047);
                                            v505 = v159.intern();
                                            v161 = NewGlobalRef(v505);
                                            v505 = sub_46EF4360ED20(env, 6911, v161);
                                        }
                                        x6.w[31] = v505;
                                        if (((int)(NativeSupport.raw(6912, v504))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v163 = NativeSupport.newString(&0x470066003D0015);
                                            v504 = v163.intern();
                                            v165 = NewGlobalRef(v504);
                                            v504 = sub_46EF4360ED20(env, 6912, v165);
                                        }
                                        x6.w[32] = v504;
                                        if (((int)(NativeSupport.raw(6913, v503))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v167 = NativeSupport.newString(&0x67001800200047);
                                            v503 = v167.intern();
                                            v169 = NewGlobalRef(v503);
                                            v503 = sub_46EF4360ED20(env, 6913, v169);
                                        }
                                        x6.w[33] = v503;
                                        if (((int)(NativeSupport.raw(6914, v502))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v171 = NativeSupport.newString(&0x1E007D004F005F);
                                            v502 = v171.intern();
                                            v173 = NewGlobalRef(v502);
                                            v502 = sub_46EF4360ED20(env, 6914, v173);
                                        }
                                        x6.w[34] = v502;
                                        if (((int)(NativeSupport.raw(6915, v501))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v501 = v175.intern();
                                            v177 = NewGlobalRef(v501);
                                            v501 = sub_46EF4360ED20(env, 6915, v177);
                                        }
                                        x6.w[35] = v501;
                                        if (((int)(NativeSupport.raw(6917, v500))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v179 = NativeSupport.newString(&0x480074005B0060);
                                            v500 = v179.intern();
                                            v181 = NewGlobalRef(v500);
                                            v500 = sub_46EF4360ED20(env, 6917, v181);
                                        }
                                        x6.w[36] = v500;
                                        if (((int)(NativeSupport.raw(6918, v499))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v183 = NativeSupport.newString(&0x7F003D0062000A);
                                            v499 = v183.intern();
                                            v185 = NewGlobalRef(v499);
                                            v499 = sub_46EF4360ED20(env, 6918, v185);
                                        }
                                        x6.w[37] = v499;
                                        if (((int)(NativeSupport.raw(6919, v498))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v187 = NativeSupport.newString(&0x3C004F0047002C);
                                            v498 = v187.intern();
                                            v189 = NewGlobalRef(v498);
                                            v498 = sub_46EF4360ED20(env, 6919, v189);
                                        }
                                        x6.w[38] = v498;
                                        if (((int)(NativeSupport.raw(6920, v497))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v497 = v191.intern();
                                            v193 = NewGlobalRef(v497);
                                            v497 = sub_46EF4360ED20(env, 6920, v193);
                                        }
                                        x6.w[39] = v497;
                                        if (((int)(NativeSupport.raw(6921, v496))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v195 = NativeSupport.newString(&0x4F003400670011);
                                            v496 = v195.intern();
                                            v197 = NewGlobalRef(v496);
                                            v496 = sub_46EF4360ED20(env, 6921, v197);
                                        }
                                        x6.w[40] = v496;
                                        if (((int)(NativeSupport.raw(6923, v495))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v199 = NativeSupport.newString(&0x2A003800750067);
                                            v495 = v199.intern();
                                            v201 = NewGlobalRef(v495);
                                            v495 = sub_46EF4360ED20(env, 6923, v201);
                                        }
                                        x6.w[41] = v495;
                                        if (((int)(NativeSupport.raw(6924, v494))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v203 = NativeSupport.newString(&0x35000F000D0051);
                                            v494 = v203.intern();
                                            v205 = NewGlobalRef(v494);
                                            v494 = sub_46EF4360ED20(env, 6924, v205);
                                        }
                                        x6.w[42] = v494;
                                        if (((int)(NativeSupport.raw(6925, v493))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v207 = NativeSupport.newString(&0x530062002B0013);
                                            v493 = v207.intern();
                                            v209 = NewGlobalRef(v493);
                                            v493 = sub_46EF4360ED20(env, 6925, v209);
                                        }
                                        x6.w[43] = v493;
                                        x6.w[44] = Integer.TYPE;
                                        if (((int)(NativeSupport.raw(6926, v492))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v218 = NativeSupport.newString(stack);
                                            v492 = v218.intern();
                                            v220 = NewGlobalRef(v492);
                                            v492 = sub_46EF4360ED20(env, 6926, v220);
                                        }
                                        if (x6.E != 0) {
                                            x6.E[44] = v492;
                                            if (((int)(NativeSupport.raw(6928, v491))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v222 = NativeSupport.newString(&0x680060001B0020);
                                                v491 = v222.intern();
                                                v224 = NewGlobalRef(v491);
                                                v491 = sub_46EF4360ED20(env, 6928, v224);
                                            }
                                            x6.w[45] = v491;
                                            if (((int)(NativeSupport.raw(6929, v490))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v226 = NativeSupport.newString(&0x5E005F006F0065);
                                                v490 = v226.intern();
                                                v228 = NewGlobalRef(v490);
                                                v490 = sub_46EF4360ED20(env, 6929, v228);
                                            }
                                            x6.w[46] = v490;
                                            if (((int)(NativeSupport.raw(6930, v489))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v230 = NativeSupport.newString(&0x71000000730003);
                                                v489 = v230.intern();
                                                v232 = NewGlobalRef(v489);
                                                v489 = sub_46EF4360ED20(env, 6930, v232);
                                            }
                                            x6.w[47] = v489;
                                            if (((int)(NativeSupport.raw(6931, v488))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v234 = NativeSupport.newString(stack);
                                                v488 = v234.intern();
                                                v236 = NewGlobalRef(v488);
                                                v488 = sub_46EF4360ED20(env, 6931, v236);
                                            }
                                            x6.w[48] = v488;
                                            if (((int)(NativeSupport.raw(6932, v487))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v238 = NativeSupport.newString(&0x5E0011007A0053);
                                                v487 = v238.intern();
                                                v240 = NewGlobalRef(v487);
                                                v487 = sub_46EF4360ED20(env, 6932, v240);
                                            }
                                            x6.w[49] = v487;
                                            if (((int)(NativeSupport.raw(6934, v486))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v242 = NativeSupport.newString(stack);
                                                v486 = v242.intern();
                                                v244 = NewGlobalRef(v486);
                                                v486 = sub_46EF4360ED20(env, 6934, v244);
                                            }
                                            x6.w[50] = v486;
                                            if (((int)(NativeSupport.raw(6935, v485))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v246 = NativeSupport.newString(stack);
                                                v485 = v246.intern();
                                                v248 = NewGlobalRef(v485);
                                                v485 = sub_46EF4360ED20(env, 6935, v248);
                                            }
                                            x6.w[51] = v485;
                                            if (((int)(NativeSupport.raw(6937, v484))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v250 = NativeSupport.newString(stack);
                                                v484 = v250.intern();
                                                v252 = NewGlobalRef(v484);
                                                v484 = sub_46EF4360ED20(env, 6937, v252);
                                            }
                                            x6.w[52] = v484;
                                            if (((int)(NativeSupport.raw(6940, v483))) != 0) {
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
                                                v254 = NativeSupport.newString(stack);
                                                v483 = v254.intern();
                                                v256 = NewGlobalRef(v483);
                                                v483 = sub_46EF4360ED20(env, 6940, v256);
                                            }
                                            x6.w[53] = v483;
                                            if (((int)(NativeSupport.raw(6941, v482))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v258 = NativeSupport.newString(stack);
                                                v482 = v258.intern();
                                                v260 = NewGlobalRef(v482);
                                                v482 = sub_46EF4360ED20(env, 6941, v260);
                                            }
                                            x6.w[54] = v482;
                                            if (((int)(NativeSupport.raw(6942, v481))) != 0) {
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
                                                v262 = NativeSupport.newString(stack);
                                                v481 = v262.intern();
                                                v264 = NewGlobalRef(v481);
                                                v481 = sub_46EF4360ED20(env, 6942, v264);
                                            }
                                            x6.w[55] = v481;
                                            if (((int)(NativeSupport.raw(6945, v480))) != 0) {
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
                                                v266 = NativeSupport.newString(&0x590002006F007F);
                                                v480 = v266.intern();
                                                v268 = NewGlobalRef(v480);
                                                v480 = sub_46EF4360ED20(env, 6945, v268);
                                            }
                                            x6.w[56] = v480;
                                            if (((int)(NativeSupport.raw(6947, v479))) != 0) {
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
                                                v270 = NativeSupport.newString(&0xB000D003A0071);
                                                v479 = v270.intern();
                                                v272 = NewGlobalRef(v479);
                                                v479 = sub_46EF4360ED20(env, 6947, v272);
                                            }
                                            x6.w[57] = v479;
                                            if (((int)(NativeSupport.raw(6948, v478))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v274 = NativeSupport.newString(stack);
                                                v478 = v274.intern();
                                                v276 = NewGlobalRef(v478);
                                                v478 = sub_46EF4360ED20(env, 6948, v276);
                                            }
                                            x6.w[58] = v478;
                                            if (((int)(NativeSupport.raw(6949, v477))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v278 = NativeSupport.newString(stack);
                                                v477 = v278.intern();
                                                v280 = NewGlobalRef(v477);
                                                v477 = sub_46EF4360ED20(env, 6949, v280);
                                            }
                                            x6.w[59] = v477;
                                            if (((int)(NativeSupport.raw(6953, v476))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v282 = NativeSupport.newString(stack);
                                                v476 = v282.intern();
                                                v284 = NewGlobalRef(v476);
                                                v476 = sub_46EF4360ED20(env, 6953, v284);
                                            }
                                            x6.w[60] = v476;
                                            if (((int)(NativeSupport.raw(6955, v475))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v286 = NativeSupport.newString(stack);
                                                v475 = v286.intern();
                                                v288 = NewGlobalRef(v475);
                                                v475 = sub_46EF4360ED20(env, 6955, v288);
                                            }
                                            x6.w[61] = v475;
                                            if (((int)(NativeSupport.raw(6958, v474))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v290 = NativeSupport.newString(stack);
                                                v474 = v290.intern();
                                                v292 = NewGlobalRef(v474);
                                                v474 = sub_46EF4360ED20(env, 6958, v292);
                                            }
                                            x6.w[62] = v474;
                                            if (((int)(NativeSupport.raw(6960, v473))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v294 = NativeSupport.newString(stack);
                                                v473 = v294.intern();
                                                v296 = NewGlobalRef(v473);
                                                v473 = sub_46EF4360ED20(env, 6960, v296);
                                            }
                                            x6.w[63] = v473;
                                            if (((int)(NativeSupport.raw(6963, v472))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v298 = NativeSupport.newString(stack);
                                                v472 = v298.intern();
                                                v300 = NewGlobalRef(v472);
                                                v472 = sub_46EF4360ED20(env, 6963, v300);
                                            }
                                            x6.w[64] = v472;
                                            if (((int)(NativeSupport.raw(6965, v471))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v302 = NativeSupport.newString(stack);
                                                v471 = v302.intern();
                                                v304 = NewGlobalRef(v471);
                                                v471 = sub_46EF4360ED20(env, 6965, v304);
                                            }
                                            x6.w[65] = v471;
                                            if (((int)(NativeSupport.raw(6967, v470))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v306 = NativeSupport.newString(stack);
                                                v470 = v306.intern();
                                                v308 = NewGlobalRef(v470);
                                                v470 = sub_46EF4360ED20(env, 6967, v308);
                                            }
                                            x6.w[66] = v470;
                                            if (((int)(NativeSupport.raw(6970, v469))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v310 = NativeSupport.newString(stack);
                                                v469 = v310.intern();
                                                v312 = NewGlobalRef(v469);
                                                v469 = sub_46EF4360ED20(env, 6970, v312);
                                            }
                                            x6.w[67] = v469;
                                            if (((int)(NativeSupport.raw(6973, v468))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v314 = NativeSupport.newString(stack);
                                                v468 = v314.intern();
                                                v316 = NewGlobalRef(v468);
                                                v468 = sub_46EF4360ED20(env, 6973, v316);
                                            }
                                            x6.w[68] = v468;
                                            if (((int)(NativeSupport.raw(6975, v467))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v318 = NativeSupport.newString(stack);
                                                v467 = v318.intern();
                                                v320 = NewGlobalRef(v467);
                                                v467 = sub_46EF4360ED20(env, 6975, v320);
                                            }
                                            x6.w[69] = v467;
                                            if (((int)(NativeSupport.raw(6978, v466))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v322 = NativeSupport.newString(stack);
                                                v466 = v322.intern();
                                                v324 = NewGlobalRef(v466);
                                                v466 = sub_46EF4360ED20(env, 6978, v324);
                                            }
                                            x6.w[70] = v466;
                                            if (((int)(NativeSupport.raw(6979, v465))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v326 = NativeSupport.newString(stack);
                                                v465 = v326.intern();
                                                v328 = NewGlobalRef(v465);
                                                v465 = sub_46EF4360ED20(env, 6979, v328);
                                            }
                                            x6.w[71] = v465;
                                            if (((int)(NativeSupport.raw(6980, v464))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v330 = NativeSupport.newString(stack);
                                                v464 = v330.intern();
                                                v332 = NewGlobalRef(v464);
                                                v464 = sub_46EF4360ED20(env, 6980, v332);
                                            }
                                            x6.w[72] = v464;
                                            if (((int)(NativeSupport.raw(6983, v463))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v334 = NativeSupport.newString(stack);
                                                v463 = v334.intern();
                                                v336 = NewGlobalRef(v463);
                                                v463 = sub_46EF4360ED20(env, 6983, v336);
                                            }
                                            x6.w[73] = v463;
                                            if (((int)(NativeSupport.raw(6985, v462))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v338 = NativeSupport.newString(stack);
                                                v462 = v338.intern();
                                                v340 = NewGlobalRef(v462);
                                                v462 = sub_46EF4360ED20(env, 6985, v340);
                                            }
                                            x6.w[74] = v462;
                                            if (((int)(NativeSupport.raw(6987, v461))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v342 = NativeSupport.newString(stack);
                                                v461 = v342.intern();
                                                v344 = NewGlobalRef(v461);
                                                v461 = sub_46EF4360ED20(env, 6987, v344);
                                            }
                                            x6.w[75] = v461;
                                            if (((int)(NativeSupport.raw(6991, v460))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v346 = NativeSupport.newString(stack);
                                                v460 = v346.intern();
                                                v348 = NewGlobalRef(v460);
                                                v460 = sub_46EF4360ED20(env, 6991, v348);
                                            }
                                            x6.w[76] = v460;
                                            if (((int)(NativeSupport.raw(6994, v459))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v350 = NativeSupport.newString(stack);
                                                v459 = v350.intern();
                                                v352 = NewGlobalRef(v459);
                                                v459 = sub_46EF4360ED20(env, 6994, v352);
                                            }
                                            x6.w[77] = v459;
                                            if (((int)(NativeSupport.raw(6997, v458))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v354 = NativeSupport.newString(stack);
                                                v458 = v354.intern();
                                                v356 = NewGlobalRef(v458);
                                                v458 = sub_46EF4360ED20(env, 6997, v356);
                                            }
                                            x6.w[78] = v458;
                                            if (((int)(NativeSupport.raw(7000, v457))) != 0) {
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
                                                v358 = NativeSupport.newString(stack);
                                                v457 = v358.intern();
                                                v360 = NewGlobalRef(v457);
                                                v457 = sub_46EF4360ED20(env, 7000, v360);
                                            }
                                            x6.w[79] = v457;
                                            if (((int)(NativeSupport.raw(7003, v456))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v362 = NativeSupport.newString(stack);
                                                v456 = v362.intern();
                                                v364 = NewGlobalRef(v456);
                                                v456 = sub_46EF4360ED20(env, 7003, v364);
                                            }
                                            x6.w[80] = v456;
                                            if (((int)(NativeSupport.raw(7005, v455))) != 0) {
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
                                                v366 = NativeSupport.newString(stack);
                                                v455 = v366.intern();
                                                v368 = NewGlobalRef(v455);
                                                v455 = sub_46EF4360ED20(env, 7005, v368);
                                            }
                                            x6.w[81] = v455;
                                            if (((int)(NativeSupport.raw(7007, v454))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v370 = NativeSupport.newString(stack);
                                                v454 = v370.intern();
                                                v372 = NewGlobalRef(v454);
                                                v454 = sub_46EF4360ED20(env, 7007, v372);
                                            }
                                            x6.w[82] = v454;
                                            if (((int)(NativeSupport.raw(7009, v453))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v374 = NativeSupport.newString(stack);
                                                v453 = v374.intern();
                                                v376 = NewGlobalRef(v453);
                                                v453 = sub_46EF4360ED20(env, 7009, v376);
                                            }
                                            x6.w[83] = v453;
                                            if (((int)(NativeSupport.raw(7011, v452))) != 0) {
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
                                                v378 = NativeSupport.newString(stack);
                                                v452 = v378.intern();
                                                v380 = NewGlobalRef(v452);
                                                v452 = sub_46EF4360ED20(env, 7011, v380);
                                            }
                                            x6.w[84] = v452;
                                            if (((int)(NativeSupport.raw(7012, v451))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v382 = NativeSupport.newString(stack);
                                                v451 = v382.intern();
                                                v384 = NewGlobalRef(v451);
                                                v451 = sub_46EF4360ED20(env, 7012, v384);
                                            }
                                            x6.w[85] = v451;
                                            if (((int)(NativeSupport.raw(7014, v450))) != 0) {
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
                                                v386 = NativeSupport.newString(stack);
                                                v450 = v386.intern();
                                                v388 = NewGlobalRef(v450);
                                                v450 = sub_46EF4360ED20(env, 7014, v388);
                                            }
                                            x6.w[86] = v450;
                                            if (((int)(NativeSupport.raw(7016, v449))) != 0) {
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
                                                v390 = NativeSupport.newString(stack);
                                                v449 = v390.intern();
                                                v392 = NewGlobalRef(v449);
                                                v449 = sub_46EF4360ED20(env, 7016, v392);
                                            }
                                            x6.w[87] = v449;
                                            if (((int)(NativeSupport.raw(7023, v448))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v394 = NativeSupport.newString(stack);
                                                v448 = v394.intern();
                                                v396 = NewGlobalRef(v448);
                                                v448 = sub_46EF4360ED20(env, 7023, v396);
                                            }
                                            x6.w[88] = v448;
                                            if (((int)(NativeSupport.raw(7025, v447))) != 0) {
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
                                                v398 = NativeSupport.newString(stack);
                                                v447 = v398.intern();
                                                v400 = NewGlobalRef(v447);
                                                v447 = sub_46EF4360ED20(env, 7025, v400);
                                            }
                                            x6.w[89] = v447;
                                            if (((int)(NativeSupport.raw(7029, v446))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v402 = NativeSupport.newString(stack);
                                                v446 = v402.intern();
                                                v404 = NewGlobalRef(v446);
                                                v446 = sub_46EF4360ED20(env, 7029, v404);
                                            }
                                            x6.w[90] = v446;
                                            if (((int)(NativeSupport.raw(7030, v445))) != 0) {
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
                                                v406 = NativeSupport.newString(stack);
                                                v445 = v406.intern();
                                                v408 = NewGlobalRef(v445);
                                                v445 = sub_46EF4360ED20(env, 7030, v408);
                                            }
                                            x6.w[91] = v445;
                                            if (((int)(NativeSupport.raw(7032, v444))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v410 = NativeSupport.newString(stack);
                                                v444 = v410.intern();
                                                v412 = NewGlobalRef(v444);
                                                v444 = sub_46EF4360ED20(env, 7032, v412);
                                            }
                                            x6.w[92] = v444;
                                            if (((int)(NativeSupport.raw(7033, v443))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v414 = NativeSupport.newString(stack);
                                                v443 = v414.intern();
                                                v416 = NewGlobalRef(v443);
                                                v443 = sub_46EF4360ED20(env, 7033, v416);
                                            }
                                            x6.w[93] = v443;
                                            if (((int)(NativeSupport.raw(7035, v442))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v418 = NativeSupport.newString(stack);
                                                v442 = v418.intern();
                                                v420 = NewGlobalRef(v442);
                                                v442 = sub_46EF4360ED20(env, 7035, v420);
                                            }
                                            x6.w[94] = v442;
                                            if (((int)(NativeSupport.raw(7036, v441))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v422 = NativeSupport.newString(stack);
                                                v441 = v422.intern();
                                                v424 = NewGlobalRef(v441);
                                                v441 = sub_46EF4360ED20(env, 7036, v424);
                                            }
                                            x6.w[95] = v441;
                                            if (((int)(NativeSupport.raw(7039, v440))) != 0) {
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
                                                v426 = NativeSupport.newString(stack);
                                                v440 = v426.intern();
                                                v428 = NewGlobalRef(v440);
                                                v440 = sub_46EF4360ED20(env, 7039, v428);
                                            }
                                            x6.w[96] = v440;
                                            if (((int)(NativeSupport.raw(7042, v439))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v430 = NativeSupport.newString(stack);
                                                v439 = v430.intern();
                                                v432 = NewGlobalRef(v439);
                                                v439 = sub_46EF4360ED20(env, 7042, v432);
                                            }
                                            x6.w[97] = v439;
                                            if (((int)(NativeSupport.raw(7044, v438))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v434 = NativeSupport.newString(stack);
                                                v438 = v434.intern();
                                                v436 = NewGlobalRef(v438);
                                                v438 = sub_46EF4360ED20(env, 7044, v436);
                                            }
                                            x6.w[98] = v438;
                                            return;
                                        }
        }
        }
                                // label LABEL_368:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v75 = NativeSupport.newString(stack);
                            v523 = v75.intern();
                            v77 = NewGlobalRef(v523);
                            v523 = sub_46EF4360ED20(env, 6891, v77);
                            if (x6.E != 0) {
                                // goto LABEL_60;
                            }
                        }
                        // goto LABEL_368;
                    }
                }
                // goto LABEL_368;
            }
        }
        // goto LABEL_368;
    }

    // native EA: 0x46ef42666bf0  ((JJ)Ljava/lang/Class;)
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

        v53 = x6.a(arg0);
        v54 = v53;
        if (x6.w == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= x6.w.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((x6.w[0] == 0) || (v15 = x6.w[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((x6.w[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (x6.class == 0) {
            // goto LABEL_41;
        }
        if (x6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (x6.E == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, x6.class, x6.E);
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
        if (x6.class == 0) {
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
        if (x6.class == 0) {
            // goto LABEL_41;
        }
        if (x6.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, x6.class, x6.w);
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

    // native EA: 0x46ef426673d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42667850  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (x6.class == 0) {
            // goto LABEL_4;
        }
        if (x6.a == 0) {
            // goto LABEL_4;
        }
        v30 = x6.a(arg0);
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
                if (x6.class == 0) {
                    // goto LABEL_4;
                }
                if (x6.b == 0) {
                    // goto LABEL_4;
                }
                v30 = x6.b(v30);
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

    // native EA: 0x46ef42667c30  ((JJ)Ljava/lang/reflect/Field;)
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

        if (x6.class == 0) {
            // goto LABEL_4;
        }
        if (x6.a == 0) {
            // goto LABEL_4;
        }
        v150 = x6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x6.w == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (x6.w == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= x6.w.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (x6.w[0] != 0) {
            v16 = x6.w[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (x6.E == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (x6.E == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < x6.E.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (x6.E[0] != 0) {
                        v150 = x6.E[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (x6.E[0] != 0) {
                            v150 = x6.E[0].substring(v151);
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
                            if (x6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (x6.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = x6.b(v150);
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
                            if (x6.E[0] != 0) {
                                v150 = x6.E[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (x6.E[0] != 0) {
                                    v150 = x6.E[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (x6.E[0] != 0) {
                                        v150 = x6.E[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = x6.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (x6.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = x6.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (x6.w == 0) {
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
                                                if (x6.w == 0) {
                                                    // goto LABEL_182;
                                                }
                                                x6.w[(int)v151] = v124;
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
                                                        if (x6.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (x6.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = x6.b(v150);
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
                                            if (x6.E[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = x6.E[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(6899, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 6899, v94);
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
                                                if (((int)(NativeSupport.raw(6903, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 6903, v148);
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
                                            if (x6.E[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = x6.E[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = x6.E[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (x6.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (x6.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = x6.b(&0x8EA55798C9B60);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = x6.E[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (x6.class == 0) {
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
        v108 = x6.w[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (x6.w[0] == 0) {
            // goto LABEL_182;
        }
        v150 = x6.w[0].getKey();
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

    // native EA: 0x46ef42669c10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4266a390  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (x6.class == 0) {
            // goto LABEL_4;
        }
        if (x6.a == 0) {
            // goto LABEL_4;
        }
        v37 = x6.a(arg0);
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
                if (x6.class == 0) {
                    // goto LABEL_4;
                }
                if (x6.b == 0) {
                    // goto LABEL_4;
                }
                v37 = x6.b(v37);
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

    // native EA: 0x46ef4266a7f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (x6.class == 0) {
            // goto LABEL_4;
        }
        if (x6.a == 0) {
            // goto LABEL_4;
        }
        v315 = x6.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x6.w == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (x6.w == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= x6.w.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((x6.w[0] == 0) || (v16 = x6.w[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = x6.w[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (x6.w[0] != 0) {
                v315 = x6.w[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.E == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.E == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.E.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.E[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.E[0].substring(v316);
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
        if (x6.class == 0) {
            // goto LABEL_4;
        }
        if (x6.b == 0) {
            // goto LABEL_4;
        }
        v315 = x6.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.E[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.E[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.E[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.E[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.E[0].substring(v316);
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
                if (x6.class == 0) {
                    // goto LABEL_4;
                }
                if (x6.b == 0) {
                    // goto LABEL_4;
                }
                v315 = x6.b(v315);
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
        if (x6.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (x6.a == 0) {
                // goto LABEL_4;
            }
            v315 = x6.a(&AbstractMap.SimpleImmutableEntry.E[0]);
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
            if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.E[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(6916, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 6916, v105);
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
            if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.E[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = x6.b(&0x8EA55798C9B60);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.E[0].getInterfaces();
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
                            if (x6.class == 0) {
                                // goto LABEL_4;
                            }
                            if (x6.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = x6.b(v315);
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
                        if (x6.w == 0) {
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
                        if (x6.w == 0) {
                            // goto LABEL_289;
                        }
                        x6.w[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(6922, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 6922, v172);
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
                        if (((int)(NativeSupport.raw(6927, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 6927, v197);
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
                        if (x6.w[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = x6.w[0].getName();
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
                        if (x6.w[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = x6.w[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.E[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.E[0][0];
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
                                if (((int)(NativeSupport.raw(6933, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 6933, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.E[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.E[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.E[0].toString();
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
                        if (x6.class == 0) {
                            // goto LABEL_4;
                        }
                        if (x6.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = x6.b(&0x8EA55798C9B60);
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
            if (x6.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.w == 0) {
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
        if (Class.w == 0) {
            // goto LABEL_289;
        }
        Class.w[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef4266dd10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 225) {
            if ((((int)v138) != 87) && (((int)v138) != 115)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 228) || (((int)v138) == 226)) {
            // label LABEL_11:
            if (x6.class == 0) {
                // goto LABEL_22;
            }
            if (x6.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (x6.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, x6.class, x6.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (x6.w == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, x6.class, x6.w);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (x6.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, x6.class, x6.a, arg4);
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
                        case 87:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 115:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 228:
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
        if (x6.class == 0) {
            // goto LABEL_22;
        }
        if (x6.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, x6.class, x6.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (x6.w == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, x6.class, x6.w);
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
        if (x6.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, x6.class, x6.a, arg4);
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
                                if (v138 == 218) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 80) {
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
        if (((int)(NativeSupport.raw(6936, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 6936, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(6938, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 6938, v110);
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
        if (((int)(NativeSupport.raw(6939, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 6939, v113);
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

    // native EA: 0x46ef4266fb30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = x6.a(arg0);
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

    // native EA: 0x46ef426701b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (x6.class == 0) {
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
        if (x6.class == 0) {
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
        if (((int)(NativeSupport.raw(6943, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 6943, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(6944, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 6944, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(6946, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 6946, v79);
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
            super.<init>(v86, x6.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42671360  (()V)
    // lift confidence: low
    private static void _3e9636cbb01260ea501cf795c5e4403b() {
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
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v147;
            int v148;
            int v149;
            long v156;
            int v157;
            long v167;
            long v172;
            long v174;
            long v175;
            long v177;
            long v191;
            long v192;
            long v194;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            int v230;
            int v232;
            long v234;
            int v235;
            long v237;
            int v238;
            long v240;
            int v241;
            long v243;
            int v244;
            int v246;
            int v250;
            long v251;
            int v252;
            long v253;
            int v254;
            long v255;
            int v256;
            long v257;
            int v258;
            long v259;
            int v260;
            long v261;
            int v262;
            long v263;
            int v264;
            long v265;
            int v266;
            int v275;
            long v279;
            long v286;
            long v288;
            long v290;
            long v291;
            long v293;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            int v317;
            int v321;
            long v330;
            long v337;
            long v338;
            long v339;
            long v340;
            long v344;
            long v345;
            long v347;
            long v348;
            long v349;
            long v362;
            int v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            int v435;
            int v438;
            Object[] v439 = new Object[2];
            Object[] v441 = new Object[2];
            Object[] v443 = new Object[2];
            Object[] v445 = new Object[4];
            Object[] v447 = new Object[4];
            Object[] v448 = new Object[8];
            Object[] v450 = new Object[6];
            Object[] v451 = new Object[99];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v337 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v337 == 0) {
            // goto LABEL_351;
        }
        v337 = v337.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.wy == 0) {
            // goto LABEL_4;
        }
        v337 = odd.wy(v337);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x6.class == 0) {
            // goto LABEL_4;
        }
        if (x6.d == 0) {
            // goto LABEL_4;
        }
        x6.d = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v337 = 99;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v337 = new Object[(int)v337];
        if (v337 == 0) {
            // goto LABEL_4;
        }
        if (x6.w == 0) {
            // goto LABEL_4;
        }
        x6.w = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v337 = 99;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v337 = new String[(int)v337];
        if (v337 == 0) {
            // goto LABEL_4;
        }
        if (x6.E == 0) {
            // goto LABEL_4;
        }
        x6.E = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x6.a == 0) {
            // goto LABEL_4;
        }
        x6.a();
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
        v339.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v339);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x6.class == 0) {
            // goto LABEL_4;
        }
        if (x6.h == 0) {
            // goto LABEL_4;
        }
        x6.h = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (x6.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = x6.d ^ 0x78BFA8CCE337;
        if (((int)(NativeSupport.raw(6951, v373))) != 0) {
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
            v373 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v373);
            v31 = sub_46EF4360ED20(env, 6951, v51);
        }
        v337 = Cipher.getInstance(v31);
        v338 = (int)(((int)(v337 >>> 32)) >>> 32);
        v338 = 2;
        if (((int)(NativeSupport.raw(6954, v372))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v372 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v372);
            v36 = sub_46EF4360ED20(env, 6954, v54);
        }
        v339.m256i_i64[0] = v36;
        v339.m256i_i64[0] = SecretKeyFactory.getInstance(v339);
        v339.m256i_i32[2] = 8;
        v40 = new byte[8];
        v339.m256i_i64[1] = v40;
        if (v40 != 0) {
            v339.m256i_i64[2] = v40;
            v339.m256i_i32[6] = 0;
            v42 = HIBYTE(x6.d);
            v340 = (int)(((int)(v42 >>> 32)) >>> 32);
            v349 = (byte)v42;
            v340 = (byte)v42;
            if ((v339.m256i_i32[6] >= v40.length) || (v339.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v339.m256i_u32[6], 1, v340);
            do {
                v339.m256i_i64[2] = v339.m256i_i64[1];
                v339.m256i_i32[6] = 1;
                v340 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v339.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v339.m256i_i64[1].length;
                if ((v339.m256i_i32[6] >= v58) || (v339.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                if (0 >= 0xFF) {
                    v438 = *v339.m256i_i8;
                    *v339.m256i_i8 = v438;
                } else {
                    v56 = 0 + 1;
                }
                v339.m256i_i32[4] = ++v46;
                v339.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = new DESKeySpec();
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v339.m256i_u64[2]) = *(v339.m256i_u64[1]);
            v339.m256i_i64[1] = v339.m256i_i64[3];
            v339.m256i_i64[2] = v339.m256i_i64[3];
            v339.m256i_i64[3] = v339.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v339.m256i_i64[0] = v339.m256i_i64[0].generateSecret(v339.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v339.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = v65;
            v339.m256i_i32[6] = 8;
            v339.m256i_i64[3] = new byte[8];
            if (v339.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v337 == 0) {
                // goto LABEL_351;
            }
            v337.init(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v337];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v337 = 0;
            if (((int)(NativeSupport.raw(6957, v371))) != 0) {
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
                v75 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v371 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v371);
                v74 = sub_46EF4360ED20(env, 6957, v77);
            }
            v337 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v362 = v337;
            while (1) {
                v345 = v56;
                v347 = 0;
                v83 = (-1) + 1;
                v338 = (-1) + 1;
                v84 = (int)(((int)(v338 >>> 32)) >>> 32);
                v339.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v339.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v337 = v74.substring(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338 = -1;
                if (((int)(NativeSupport.raw(6962, v370))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v370 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v370);
                    v87 = sub_46EF4360ED20(env, 6962, v90);
                }
                v339.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v338 = v337.getBytes(v339);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v339.m256i_i64[0] = v338;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v338 = v337.doFinal(v339);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (x6.class == 0) {
                    // goto LABEL_4;
                }
                if (x6.a == 0) {
                    // goto LABEL_4;
                }
                v338 = x6.a(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v338 == 0) {
                    // goto LABEL_351;
                }
                v338 = v338.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v345) < 0xFF) {
                    v104 = v345 + 1;
        }
                v344 = 0;
                v339.m256i_i32[0] = v347;
                v339.m256i_i64[0] = v338;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v347] = v338;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = 16 + v83;
                v338 = __PAIR64__((int)(v337 >>> 32), v362);
                if ((16 + v83) >= ((int)v362)) {
                    break;
                }
                v338 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v337 = v74.charAt(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v344) == 255) {
                } else {
                    v109 = v344 + 1;
                }
                v81 = v347 + 1;
            }
            if (x6.class == 0) {
                // goto LABEL_4;
            }
            if (x6.f == 0) {
                // goto LABEL_4;
            }
            x6.f = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (x6.class == 0) {
                // goto LABEL_4;
            }
            if (x6.g == 0) {
                // goto LABEL_4;
            }
            x6.g = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (x6.class == 0) {
                // goto LABEL_4;
            }
            if (x6.q == 0) {
                // goto LABEL_4;
            }
            x6.q = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(6966, v369))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v129 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v369 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v369);
                v128 = sub_46EF4360ED20(env, 6966, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v337 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v338 = (int)(((int)(v337 >>> 32)) >>> 32);
            v338 = 2;
            if (((int)(NativeSupport.raw(6969, v368))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v368 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v368);
                v136 = sub_46EF4360ED20(env, 6969, v139);
            }
            v339.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[0] = SecretKeyFactory.getInstance(v339);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v339.m256i_i32[2] = 8;
            v143 = new byte[8];
            v339.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = v143;
            v339.m256i_i32[6] = 0;
            v340 = __PAIR64__((int)(v42 >>> 32), v349);
            if ((v339.m256i_i32[6] >= v143.length) || (v339.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v339.m256i_u32[6], 1, v340);
            do {
                v339.m256i_i64[2] = v339.m256i_i64[1];
                v344 = 1;
                v339.m256i_i32[6] = 1;
                v156 = ((long)(v30 << 8)) >> 56;
                v340 = (int)(((int)(v156 >>> 32)) >>> 32);
                v340 = (byte)v156;
                if (v339.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v157 = v339.m256i_i64[1].length;
                if ((v339.m256i_i32[6] >= v157) || (v339.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                if (v344 >= 0xFF) {
                    v435 = *v339.m256i_i8;
                    *v339.m256i_i8 = v435;
                } else {
                    ++v149;
                }
                v148 = v344 + 1;
                v339.m256i_i32[4] = v344 + 1;
                v339.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = new DESKeySpec();
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v339.m256i_u64[2]) = *(v339.m256i_u64[1]);
            v339.m256i_i64[1] = v339.m256i_i64[3];
            v339.m256i_i64[2] = v339.m256i_i64[3];
            v339.m256i_i64[3] = v339.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v339.m256i_i64[0] = v339.m256i_i64[0].generateSecret(v339.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v167 = new IvParameterSpec();
            v339.m256i_i64[1] = v167;
            if (v167 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = v167;
            v339.m256i_i32[6] = 8;
            v339.m256i_i64[3] = new byte[8];
            if (v339.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v337 == 0) {
                // goto LABEL_351;
            }
            v337.init(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = 47;
            v172 = new long[47];
            if (v172 == 0) {
                // goto LABEL_4;
            }
            v337 = 0;
            if (((int)(NativeSupport.raw(6971, v367))) != 0) {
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
                v175 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v367 = v175.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v177 = NewGlobalRef(v367);
                v174 = sub_46EF4360ED20(env, 6971, v177);
            }
            v337 = sub_46EF4360F510(env, v174);
            v338 = 0;
            v339.m256i_i32[0] = 8;
            // label LABEL_212:
            v348 = v337;
            v344 = 8;
            if (v174 == 0) {
                // goto LABEL_351;
            }
            v337 = v174.substring(v338);
            if (((int)(NativeSupport.raw(6993, v366))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v192 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v366 = v192.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v194 = NewGlobalRef(v366);
                v191 = sub_46EF4360ED20(env, 6993, v194);
            }
            if (v337 != 0) {
                v337 = v337.getBytes(v191);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338 = 0;
                v339.m256i_i64[0] = v337;
                v339.m256i_i32[2] = 0;
                if (v337 != 0) {
                    if ((v339.m256i_i32[2] < v337.length) && (v339.m256i_i32[2] >= 0)) {
                        v198 = GetPrimitiveArrayCritical(v337, 0);
                        v339.m256i_i32[0] = *(v198 + v339.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v337, v198, 2);
                        v339.m256i_i64[0] = ((long)v339.m256i_u32[0]) << 56;
                        v339.m256i_i64[1] = v337;
                        v339.m256i_i32[4] = 1;
                        if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                            v200 = GetPrimitiveArrayCritical(v337, 0);
                            v339.m256i_i32[2] = *(v200 + v339.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v337, v200, 2);
                            v339.m256i_i64[2] = 2;
                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 48;
                            v339.m256i_i64[1] = v337;
                            if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                v202 = GetPrimitiveArrayCritical(v337, 0);
                                v339.m256i_i32[2] = *(v202 + v339.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v337, v202, 2);
                                v339.m256i_i64[2] = 3;
                                v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 40;
                                v339.m256i_i64[1] = v337;
                                if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                    v204 = GetPrimitiveArrayCritical(v337, 0);
                                    v339.m256i_i32[2] = *(v204 + v339.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v337, v204, 2);
                                    v339.m256i_i64[2] = 4;
                                    v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 32;
                                    v339.m256i_i64[1] = v337;
                                    if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                        v206 = GetPrimitiveArrayCritical(v337, 0);
                                        v339.m256i_i32[2] = *(v206 + v339.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v337, v206, 2);
                                        v339.m256i_i64[2] = 5;
                                        v339.m256i_i64[0] = (int)(v339.m256i_i32[2] << 24);
                                        v339.m256i_i64[1] = v337;
                                        if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                            v208 = GetPrimitiveArrayCritical(v337, 0);
                                            v339.m256i_i32[2] = *(v208 + v339.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v337, v208, 2);
                                            v339.m256i_i64[2] = 6;
                                            v339.m256i_i64[0] = v339.m256i_u8[8] << 16;
                                            v339.m256i_i64[1] = v337;
                                            if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                                v210 = GetPrimitiveArrayCritical(v337, 0);
                                                v339.m256i_i32[2] = *(v210 + v339.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v337, v210, 2);
                                                v339.m256i_i64[2] = 7;
                                                v339.m256i_i64[0] = (int)(v339.m256i_i16[4] << 8);
                                                v339.m256i_i64[1] = v337;
                                                if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                                    v212 = GetPrimitiveArrayCritical(v337, 0);
                                                    v339.m256i_i32[2] = *(v212 + v339.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v337, v212, 2);
                                                    v339.m256i_i64[0] = v339.m256i_u8[8];
                                                    v339.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                    v339.m256i_i64[0] = v339.m256i_i64[2];
                                                    v339.m256i_i32[2] = 8;
                                                    v214 = new byte[8];
                                                    v339.m256i_i64[1] = v214;
                                                    if (v214 != 0) {
                                                        v363 = 0 + 1;
                                                        while (1) {
                                                            v349 = v344;
                                                            v348 = v348;
                                                            v339.m256i_i64[2] = v214;
                                                            v339.m256i_i32[6] = 0;
                                                            v340 = (int)(SHIBYTE(v339.m256i_i64[1]));
                                                            if (v339.m256i_i32[6] >= v214.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, v339.m256i_u32[6], 1, v340, String.class);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 1;
                                                            v340 = (int)(SBYTE6(v339.m256i_i64[1]));
                                                            v230 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v230) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 2;
                                                            v340 = (int)(SBYTE5(v339.m256i_i64[1]));
                                                            v232 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v232) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 3;
                                                            v234 = (int)(v339.m256i_i64[1] >>> 32);
                                                            v234 = SBYTE4(v339.m256i_i64[1]);
                                                            v235 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v235) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v234);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 4;
                                                            v237 = v339.m256i_i64[1] >> 24;
                                                            v237 = SBYTE3(v339.m256i_i64[1]);
                                                            v238 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v238) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v237);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 5;
                                                            v240 = v339.m256i_i64[1] >> 16;
                                                            v240 = SBYTE2(v339.m256i_i64[1]);
                                                            v241 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v241) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v240);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 6;
                                                            v243 = v339.m256i_i64[1] >> 8;
                                                            v243 = SBYTE1(v339.m256i_i64[1]);
                                                            v244 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v244) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v243);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 7;
                                                            v340 = (int)(((int)(v339.m256i_i64[1] >>> 32)) >>> 32);
                                                            v340 = (byte)v339.m256i_i64[1];
                                                            v246 = v339.m256i_i64[1].length;
                                                            if ((v339.m256i_i32[6] >= v246) || (v339.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                            v339.m256i_i64[1] = v337;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v339.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v339.m256i_i64[1] = v339.m256i_i64[1].doFinal(v339.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v339.m256i_i32[4] = 0;
                                                            if (v339.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v250 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[4] >= v250) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v251 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[2] = *(v251 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v251, 2);
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u32[2]) << 56;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 1;
                                                            v252 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v252) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v253 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v253, 2);
                                                            v339.m256i_i64[3] = 2;
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 48;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v254 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v254) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v255 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v255, 2);
                                                            v339.m256i_i64[3] = 3;
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 40;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v256 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v256) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v257 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v257, 2);
                                                            v339.m256i_i64[3] = 4;
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 32;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v258 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v258) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v259 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v259, 2);
                                                            v339.m256i_i64[3] = 5;
                                                            v339.m256i_i64[1] = (int)(v339.m256i_i32[4] << 24);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v260 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v260) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v261 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v261, 2);
                                                            v339.m256i_i64[3] = 6;
                                                            v339.m256i_i64[1] = v339.m256i_u8[16] << 16;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v262 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v262) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v263 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v263, 2);
                                                            v339.m256i_i64[3] = 7;
                                                            v339.m256i_i64[1] = (int)(v339.m256i_i16[8] << 8);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v264 = v339.m256i_i64[1].length;
                                                            if ((v339.m256i_i32[6] >= v264) || (v339.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v265 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v265, 2);
                                                            v339.m256i_i64[3] = 255;
                                                            v339.m256i_i64[1] = v339.m256i_u8[16];
                                                            *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                            v339.m256i_i64[0] = v339.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v266 = 0 + 1;
                                                            }
                                                            if (v339.m256i_i32[2] != 0) {
                                                                if (v172 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v338) >= v172.length) || (((int)v338) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v172, (int)v338, 1, v339.m256i_i64[0], Cipher.class);
                                                                v337 = v349;
                                                                v338 = v348;
                                                                if (((int)v349) < ((int)v348)) {
                                                                    if (v266 == 255) {
                                                                    } else {
                                                                        v317 = v266 + 1;
                                                                    }
                                                                    v338 = v349;
                                                                    v321 = v349 + 8;
                                                                    v339.m256i_i32[0] = v349 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(6998, v365))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v286 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v365 = v286.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v288 = NewGlobalRef(v365);
                                                                    v279 = sub_46EF4360ED20(env, 6998, v288);
                                                                }
                                                                v337 = sub_46EF4360F510(env, v279);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v337 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v279) >= v337.length) || (((int)v279) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v172, (int)v279, 1, v339.m256i_i64[0], String.class);
                                                                v337 = v349;
                                                                v338 = v348;
                                                                if (((int)v349) >= ((int)v348)) {
                                                                    x6.l = v172;
                                                                    v330 = new ConcurrentHashMap();
                                                                    if (v330 != 0) {
                                                                        if (v330 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        x6.o = v330;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v266 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v275;
                                                            }
                                                            // label LABEL_303:
                                                            v345 = 0;
                                                            v349 = v348;
                                                            v338 = v349;
                                                            v347 = v349 + 8;
                                                            v339.m256i_i32[0] = v349 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v174 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v337 = v174.substring(v338);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(7001, v364))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v291 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v364 = v291.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v293 = NewGlobalRef(v364);
                                                                v290 = sub_46EF4360ED20(env, 7001, v293);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v337 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v337 = v337.getBytes(v290);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v338 = v363;
                                                            v339.m256i_i64[0] = v337;
                                                            v339.m256i_i32[2] = 0;
                                                            if (v337 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v339.m256i_i32[2] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v296 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[0] = *(v296 + v339.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v337, v296, 2);
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u32[0]) << 56;
                                                            v339.m256i_i64[1] = v337;
                                                            v339.m256i_i32[4] = 1;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v298 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v298 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v298, 2);
                                                            v339.m256i_i64[2] = 2;
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 48;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v300 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v300 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v300, 2);
                                                            v339.m256i_i64[2] = 3;
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 40;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v302 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v302 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v302, 2);
                                                            v339.m256i_i64[2] = 4;
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 32;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v304 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v304 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v304, 2);
                                                            v339.m256i_i64[2] = 5;
                                                            v339.m256i_i64[0] = (int)(v339.m256i_i32[2] << 24);
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v306 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v306 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v306, 2);
                                                            v339.m256i_i64[2] = 6;
                                                            v339.m256i_i64[0] = v339.m256i_u8[8] << 16;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v308 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v308 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v308, 2);
                                                            v339.m256i_i64[2] = 7;
                                                            v339.m256i_i64[0] = (int)(v339.m256i_i16[4] << 8);
                                                            v339.m256i_i64[1] = v337;
                                                            if ((v339.m256i_i32[4] >= v337.length) || (v339.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v310 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v310 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v310, 2);
                                                            *v339.m256i_i8 = v339.m256i_u8[8] | ((int)v339.m256i_u64[0]);
                                                            *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                            v339.m256i_i64[0] = v339.m256i_i64[2];
                                                            v339.m256i_i32[2] = 8;
                                                            v339.m256i_i64[1] = new byte[8];
                                                            ++v363;
                                                            if (v339.m256i_i64[1] == 0) {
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
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
