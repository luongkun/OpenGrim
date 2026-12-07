package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/UY
public class UY extends xr {

    private static UY w; // La/UY;
    private PY I; // La/PY;
    private C9 W; // La/C9;
    private CPI B; // La/CPI;
    private nc L; // La/nc;
    private n1 e; // La/n1;
    private lm i; // La/lm;
    private vf v; // La/vf;
    private boolean R; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public UY(int arg0, int arg1, int arg2) {
        // non-native constructor; body in original jar
    }

    public static UY l() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef41b50ad0  (()V)
    // lift confidence: medium
    public void f() {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v32;
            long v34;
            long v38;
            long v42;
            long v47;
            long v50;
            long v55;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v79;
            long v82;
            long v87;
            long v90;
            long v96;
            long v99;
            long v101;
            long v105;
            long v111;
            long v121;
            long v127;
            long v134;
            long v139;
            long v142;
            long v149;
            long v155;
            long v161;
            long v165;
            long v171;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v191;
            long v192;

        v191 = UY.a ^ 0x1AF2A84FC83D;
        if (((int)(NativeSupport.raw(62100, v183))) == 0) {
            v186 = Object.lookup();
            return;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, MethodHandles.Lookup.class);
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v55 = MethodType.methodType();
            v186 = v186.findStatic();
            return;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v186;
            v70[1] = "n";
            v70[2] = v68;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 62100, v76);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v192 = UY.a ^ 0x1AF2A84FC83D;
        if (((int)(NativeSupport.raw(62101, v183))) == 0) {
            v186 = Object.lookup();
            return;
            v79 = new Class[3];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v87 = MethodType.methodType();
            return;
            v185 = v186.findStatic();
            v90 = new Class[2];
            v96 = GetStaticObjectField(Long.class);
            v90[0] = v96;
            v90[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v186;
            v101[1] = "n";
            v101[2] = v99;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 62101, v105);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v32 = UY.a ^ 0x667D02D6D6B3;
        if (((int)(NativeSupport.raw(62104, v183))) == 0) {
            v186 = Object.lookup();
            v111 = env;
            NativeSupport.raw(a1, Void.class);
            new Class[0];
            v185 = MethodType.methodType();
            v121 = new Class[1];
            v121[0] = Long.TYPE;
            v127 = MethodType.methodType();
            v184 = MethodHandleNatives.linkMethodHandleConstant();
            v134 = new Class[0];
            v188 = MethodType.methodType();
            v139 = new Class[6];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v139[3] = MethodType.class;
            v139[4] = MethodHandle.class;
            v139[5] = MethodType.class;
            v149 = MethodType.methodType();
            v187 = v186.findStatic();
            return;
            v155 = new Class[2];
            v155[0] = UY.class;
            v155[1] = Long.TYPE;
            v161 = MethodType.methodType();
            v165 = new Object[6];
            v165[0] = v186;
            v165[1] = "run";
            v165[2] = v161;
            v165[3] = v185;
            v165[4] = v184;
            v165[5] = v188;
            v183 = InternalUtil.invokeMethodHandle();
            v183 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v183);
            v183 = sub_46EF4360ED20(a1, 62104, v171);
        }
        v34 = new Object[2];
        v34[0] = self;
        v38 = Long.valueOf();
        v34[1] = v38;
        v42 = InternalUtil.invokeSpread();
        v31.B(v42);
        if (self != 0) {
            self.p(v32);
        }
    }

    // native EA: 0x46ef41b52ae0  ((La/fS;)Z)
    // lift confidence: low
    public boolean W(fS arg0) {
            long v21;
            long v22;
            long v23;

        v22.m256i_i64[0] = UY.a ^ 0x554E07D99E58;
        v22.m256i_i64[1] = arg0;
        v22.m256i_i64[2] = new Object[2];
        if (v22.m256i_i64[2] != 0) {
            *(v22.m256i_u64[2]) = *(v22.m256i_u64[1]);
            v22.m256i_i64[1] = v22.m256i_i64[3];
            v23 = 1;
            v22.m256i_i64[3] = v23;
            if (v22.m256i_i64[1] == 0) {
                // label LABEL_23:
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
            if (self.i != 0) {
                v21 = self.i.B(v22);
                return false;
            }
            // goto LABEL_23;
        }
    }

    // native EA: 0x46ef41b53040  (()La/iZ;)
    // lift confidence: low
    public iZ O() {
            long v13;
            long v18;

        v13 = Long.valueOf(UY.a ^ 0x63B120B2E058);
        // [invalid target] UY.a ^ 0x63B120B2E058[0] = /*value unresolved*/ null;
        if (self.i != 0) {
            v18 = self.i.i(UY.a ^ 0x63B120B2E058);
        }
            return v18 = self.i.i(UY.a ^ 0x63B120B2E058);
    }

    // native EA: 0x46ef41b533e0  (()Z)
    // lift confidence: low
    public boolean x() {
            long v13;
            long v18;

        v13 = Long.valueOf(UY.a ^ 0xB5799C55A07);
        // [invalid target] UY.a ^ 0xB5799C55A07[0] = /*value unresolved*/ null;
        if (self.e != 0) {
            v18 = self.e.r(UY.a ^ 0xB5799C55A07);
        }
            return (v18 = self.e.r(UY.a ^ 0xB5799C55A07) != 0);
    }

    // native EA: 0x46ef41b53770  (()La/zl;)
    // lift confidence: low
    public zl o() {
            long v13;
            long v18;

        v13 = Long.valueOf(UY.a ^ 0x1FCF6EC5BF71);
        // [invalid target] UY.a ^ 0x1FCF6EC5BF71[0] = /*value unresolved*/ null;
        if (self.e != 0) {
            v18 = self.e.F(UY.a ^ 0x1FCF6EC5BF71);
        }
            return v18 = self.e.F(UY.a ^ 0x1FCF6EC5BF71);
    }

    public du z() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef41b53b10  (()F)
    // lift confidence: low
    public float a() {
            long v13;
            long v18;

        v13 = Long.valueOf(UY.a ^ 0x107EA0AC3B7C);
        // [invalid target] UY.a ^ 0x107EA0AC3B7C[0] = /*value unresolved*/ null;
        if (self.e != 0) {
            v18 = self.e.U(UY.a ^ 0x107EA0AC3B7C);
        }
            return v18 = self.e.U(UY.a ^ 0x107EA0AC3B7C);
    }

    // native EA: 0x46ef41b53ea0  (()V)
    // lift confidence: high
    public void R() {
        if (self.v != 0) {
            self.v.D();
        }
    }

    // native EA: 0x46ef41b54080  ((J)V)
    // lift confidence: low
    private void p(long arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallStaticObjectMethodA x18, CallVoidMethodA x10, ExceptionCheck x194, ExceptionClear x19, ExceptionOccurred x28, GetObjectField x10, GetStaticLongField x1, GetStaticObjectField x24, IsInstanceOf x10, NewGlobalRef x10, NewObjectArray x50, NewStringUTF x20, SetBooleanField x3, SetObjectArrayElement x132, Throw x7, ThrowNew x20
        return;
    }

    // native EA: 0x46ef41b5d560  ((J)V)
    // lift confidence: low
    private void A(long arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v40;
            long v42;
            long v49;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v72;
            long v74;
            long v75;
            long v77;
            long v79;
            long v81;
            long v86;
            long v87;
            long v91;
            long v92;
            long v95;
            long v97;
            long v104;
            long v109;
            long v118;
            long v120;
            long v126;
            long v130;
            long v132;
            long v139;
            long v145;
            long v151;
            long v154;
            long v156;
            long v162;
            long v167;
            long v171;
            long v172;
            long v174;
            long v177;
            long v178;
            long v184;
            long v185;
            long v189;
            long v191;
            long v193;
            long v200;
            long v202;
            long v207;
            long v208;
            long v213;
            long v215;
            long v218;
            long v220;
            long v226;
            byte v227;
            long v229;
            long v234;
            int v238;
            long v245;
            long v254;
            long v263;
            long v272;
            long v282;
            long v291;
            long v300;
            long v306;
            long v310;
            long v314;
            long v320;
            long v330;
            long v337;
            long v339;
            long v345;
            long v347;
            long v352;
            long v353;
            long v357;
            long v366;
            long v375;
            long v380;
            long v383;
            long v385;
            long v392;
            long v397;
            long v406;
            long v408;
            long v416;
            long v422;
            long v426;
            long v431;
            double v432;
            long v434;
            long v435;
            long v436;

        v9 = UY.a ^ arg0;
        if (((int)(NativeSupport.raw(62117, v434))) == 0) {
            v40 = Object.lookup();
            return;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v435 = v40.findStatic();
            return;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v40;
            v65[1] = "n";
            v65[2] = v63;
            v434 = InternalUtil.invokeMethodHandle();
            v434 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v434);
            v434 = sub_46EF4360ED20(a1, 62117, v71);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self == 0.0) {
            v74 = env;
            if (NullPointerException.class == 0) {
                v72 = NativeSupport.raw(a1);
                // goto LABEL_72;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
        }
        v72 = NativeSupport.exceptionOccurred();
        // label LABEL_72:
        v79 = env;
        if (Pl.class == 0) {
            // goto LABEL_513;
        }
        if ((NativeSupport.raw(a1, v72, Pl.class)) == 0) {
            // goto LABEL_514;
        }
        // goto LABEL_74;
        v431 = NativeSupport.getField(self, v23);
        if (NativeSupport.hasException()) {
            // label LABEL_68:
            v75 = NativeSupport.exceptionOccurred();
            v77 = env;
            if (Pl.class == 0) {
                // label LABEL_224:
                NativeSupport.raw(a1);
                // goto LABEL_225;
            }
            if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
                // goto LABEL_225;
            }
            // label LABEL_74:
            v432 = 4.110532410423182e-194;
            if (((int)(NativeSupport.raw(62118, v434))) != 0) {
                // label LABEL_75:
                v81 = new Object[3];
                v81[0] = v75;
                v86 = Long.valueOf();
                v81[1] = v86;
                v87 = Long.valueOf();
                v81[2] = v87;
                v91 = InternalUtil.invokeSpread();
                if (v91 != 0) {
                    v92 = env;
                    // label LABEL_515:
                    NativeSupport.raw(a1);
                    return;
                }
                // goto LABEL_527;
            }
            v95 = Object.lookup();
            return;
            v97 = new Class[3];
            v97[0] = MethodHandles.Lookup.class;
            v97[1] = String.class;
            v97[2] = MethodType.class;
            v104 = MethodType.methodType();
            return;
            v95.findStatic();
            return;
            v109 = new Class[3];
            v109[0] = Object.class;
            v109[1] = Long.TYPE;
            v109[2] = Long.TYPE;
            v118 = MethodType.methodType();
            v120 = new Object[3];
            v120[0] = v95;
            v120[1] = "n";
            v120[2] = v118;
            v434 = InternalUtil.invokeMethodHandle();
            v434 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v434);
            // label LABEL_114:
            v434 = sub_46EF4360ED20(a1, 62118, v126);
            // goto LABEL_75;
        }
        if (((int)v91) != 0) {
            return;
        }
        if (((int)(NativeSupport.raw(62119, v434))) == 0) {
            v130 = Object.lookup();
            return;
            v132 = new Class[3];
            v132[0] = MethodHandles.Lookup.class;
            v132[1] = String.class;
            v132[2] = MethodType.class;
            v139 = MethodType.methodType();
            v435 = v130.findStatic();
            return;
            v145 = new Class[2];
            v151 = GetStaticObjectField(Long.class);
            v145[0] = v151;
            v145[1] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v130;
            v156[1] = "n";
            v156[2] = v154;
            v434 = InternalUtil.invokeMethodHandle();
            v434 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v434);
            v434 = sub_46EF4360ED20(a1, 62119, v162);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if ((v35 | v21) == 0) {
            return;
        }
        if (v35 == 0) {
            // goto LABEL_527;
        }
        v431 = v35.B();
        if (v9 < 0) {
            if (v21 != 0.0) {
                // goto LABEL_143;
            }
        } else {
            if (v21 != 0.0) {
                // goto LABEL_143;
            }
            if (v431 == 0) {
                // goto LABEL_214;
            }
            v432 = 0.0;
        }
        if (fr.class == 0) {
            // goto LABEL_164;
        }
        if (self.R == 0) {
            // goto LABEL_164;
        }
        if (v431 == 0) {
            v171 = env;
            if (NullPointerException.class == 0) {
                v172 = NativeSupport.raw(a1);
                // goto LABEL_165;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_164:
            v172 = NativeSupport.exceptionOccurred();
            // label LABEL_165:
            v174 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_182;
            }
            if ((NativeSupport.raw(a1, v172, Pl.class)) == 0) {
                v227 = v172 instanceof Pl;
                // goto LABEL_482;
            }
            // goto LABEL_167;
        }
        v431 = v431.R();
        if (NativeSupport.hasException()) {
            v75 = NativeSupport.exceptionOccurred();
            v167 = env;
            if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
                if ((v75 instanceof Pl) == 0) {
                    // goto LABEL_225;
                }
                // goto LABEL_483;
            }
            // label LABEL_167:
            v432 = 4.110532410423182e-194;
            if (((int)(NativeSupport.raw(62122, v434))) != 0) {
                // goto LABEL_168;
            }
            if (Object.class == 0) {
                // goto LABEL_479;
            }
            if (lookup == 0) {
                // goto LABEL_479;
            }
            v191 = Object.lookup();
            // goto LABEL_479;
            v177 = env;
            if (Class.class == 0) {
                // goto LABEL_227;
            }
            v193 = NativeSupport.raw(a1, 3, Class.class, 0);
            v177 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, v193, 0, MethodHandles.Lookup.class);
            v177 = env;
            if (String.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, v193, 1, String.class);
            v177 = env;
            if (MethodType.class == 0) {
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, v193, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_479;
            }
            v200 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_479;
            }
            // goto LABEL_479;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_479;
            }
            v202 = env;
            v426 = NativeSupport.raw(a1, aBxes);
            v191.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_479;
            }
            v207 = env;
            v208 = NativeSupport.raw(a1, 3, Class.class, 0, v426, v200);
            v207 = env;
            NativeSupport.raw(a1, v208, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_210;
            }
            v213 = env;
            if (Long.TYPE == 0) {
                v226 = NativeSupport.raw(a1);
                // goto LABEL_533;
            }
            v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v208[1] = v215;
            v208[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_210;
            }
            v218 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
            v207 = env;
            v220 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
            v220[0] = v191;
            v220[1] = "n";
            v220[2] = v218;
            v434 = InternalUtil.invokeMethodHandle();
            v434 = InternalUtil.spreadOf();
            v422 = NewGlobalRef(v434);
            v434 = sub_46EF4360ED20(a1, 62122, v422);
            // label LABEL_168:
            v177 = env;
            v178 = NativeSupport.raw(a1, 3, Object.class, 0);
            v178[0] = v75;
            if (Long.class == 0) {
                // goto LABEL_479;
            }
            if (Long.class == 0) {
                // goto LABEL_479;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_479;
            }
            v184 = Long.valueOf();
            v178[1] = v184;
            if (NativeSupport.hasException()) {
                // goto LABEL_479;
            }
            v185 = Long.valueOf();
            v178[2] = v185;
            if (NativeSupport.hasException()) {
                // goto LABEL_479;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_479;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_479;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_479;
            }
            v189 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_479;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_479;
            }
            if (v189 != 0) {
                Throw();
                // goto LABEL_479;
            }
            // label LABEL_477:
            v380 = env;
            if (NullPointerException.class == 0) {
                v234 = NativeSupport.raw(a1);
                // label LABEL_480:
                v79 = env;
                v227 = NativeSupport.raw(a1, v234, Pl.class);
                // label LABEL_482:
                if (v227 != 0) {
                    // label LABEL_483:
                    // label LABEL_484:
                    v432 = 4.110532410423182e-194;
                    if (((int)(NativeSupport.raw(62123, v434))) != 0) {
                        // goto LABEL_75;
                    }
                    v383 = Object.lookup();
                    return;
                    v385 = new Class[3];
                    v385[0] = MethodHandles.Lookup.class;
                    v385[1] = String.class;
                    v385[2] = MethodType.class;
                    v392 = MethodType.methodType();
                    return;
                    v383.findStatic();
                    return;
                    v397 = new Class[3];
                    v397[0] = Object.class;
                    v397[1] = Long.TYPE;
                    v397[2] = Long.TYPE;
                    v406 = MethodType.methodType();
                    v408 = new Object[3];
                    v408[0] = v383;
                    v408[1] = "n";
                    v408[2] = v406;
                    v434 = InternalUtil.invokeMethodHandle();
                    v434 = InternalUtil.spreadOf();
                    v126 = NewGlobalRef(v434);
                    // goto LABEL_114;
                }
                // label LABEL_514:
                v92 = env;
                // goto LABEL_515;
                // label LABEL_513:
                NativeSupport.raw(a1);
                // goto LABEL_514;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_479:
            v234 = NativeSupport.exceptionOccurred();
            // goto LABEL_480;
            // label LABEL_227:
            v234 = NativeSupport.raw(a1);
            // goto LABEL_480;
            // label LABEL_210:
            v226 = NativeSupport.exceptionOccurred();
            // label LABEL_533:
            if ((v226 instanceof Pl) == 0) {
                v92 = env;
                // goto LABEL_515;
            }
            // goto LABEL_484;
            v226 = NativeSupport.raw(a1);
            // goto LABEL_533;
            NativeSupport.exceptionOccurred();
            // label LABEL_182:
            // goto LABEL_514;
            // label LABEL_226:
            v234 = NativeSupport.raw(a1);
            // goto LABEL_480;
            NativeSupport.raw(a1);
            // label LABEL_225:
            Throw(v234);
            return;
        }
        if (v226 != 0) {
            // label LABEL_143:
            if (v431 != 0) {
                v431 = v431.R();
                if (v431 != 0) {
                    v431 = v431.M();
                    // goto LABEL_230;
                }
            }
            // goto LABEL_161;
        }
        // label LABEL_214:
        v202 = env;
        if (OK.class == 0) {
            // goto LABEL_226;
        }
        v229 = COERCE_DOUBLE(NativeSupport.raw(a1, OK.class));
        if (v229 == 0.0) {
            // goto LABEL_479;
        }
        if (OK.class == 0) {
            // goto LABEL_479;
        }
        if (OK.class == 0) {
            // goto LABEL_479;
        }
        if (self. >= init>) {
            // goto LABEL_479;
        }
        if (v229 == 0.0) {
            // goto LABEL_477;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            v75 = NativeSupport.exceptionOccurred();
            v77 = env;
            if ((NativeSupport.raw(a1, v75, Pl.class)) == 0) {
                // goto LABEL_225;
            }
            // goto LABEL_483;
            // goto LABEL_224;
        }
        // label LABEL_230:
        if (v229 == 0.0) {
            // goto LABEL_527;
        }
        v432 = COERCE_DOUBLE(v229.w());
        v432 = 1;
        if (v9 > 0) {
            v238 = -(v9 != 1);
        }
        v432 = v238;
        if (v9 <= 0) {
            // goto LABEL_473;
        }
        if (v432 == 0.0) {
            v416 = COERCE_DOUBLE(new CJm());
            if (v416 == 0.0) {
                return;
            }
            if (v416 == 0.0) {
                // goto LABEL_527;
            }
            super.<init>();
            if (v229 == 0) {
                // goto LABEL_527;
            }
            v431 = v229.S(v416);
        }
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(self).I);
        v245 = Long.valueOf(v9 ^ 0x43D2EB6D91E6);
        // [invalid target] v9 ^ 0x43D2EB6D91E6[0] = /*value unresolved*/ null;
        if (v432 == 0.0) {
            // goto LABEL_527;
        }
        v432 = COERCE_DOUBLE(v432).a(v9 ^ 0x43D2EB6D91E6);
        if (v416 == 0) {
            // goto LABEL_527;
        }
        v431 = v416.P(v432);
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(self).W);
        v254 = Long.valueOf(v9 ^ 0x21C1AFC1765C);
        // [invalid target] v9 ^ 0x21C1AFC1765C[0] = /*value unresolved*/ null;
        if (v432 == 0.0) {
            // goto LABEL_527;
        }
        v432 = COERCE_DOUBLE(v432).J(v9 ^ 0x21C1AFC1765C);
        if (v431 == 0) {
            // goto LABEL_527;
        }
        v431 = v431.j(v432);
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(self).B);
        v263 = Long.valueOf(v9 ^ 0x71FA189A57A1);
        // [invalid target] v9 ^ 0x71FA189A57A1[0] = /*value unresolved*/ null;
        if (v432 == 0.0) {
            // goto LABEL_527;
        }
        v432 = COERCE_DOUBLE(v432).n(v9 ^ 0x71FA189A57A1);
        if (v431 == 0) {
            // goto LABEL_527;
        }
        v431 = v431.R(v432);
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(self).L);
        v272 = Long.valueOf(v9 ^ 0x753066AE7E54);
        // [invalid target] v9 ^ 0x753066AE7E54[0] = /*value unresolved*/ null;
        if (v432 == 0.0) {
            // goto LABEL_527;
        }
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(v432).X(v9 ^ 0x753066AE7E54));
        if (v431 == 0) {
            // goto LABEL_527;
        }
        v431 = v431.B(v432);
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(self).e);
        v282 = Long.valueOf(v9 ^ 0x12E36590E98F);
        // [invalid target] v9 ^ 0x12E36590E98F[0] = /*value unresolved*/ null;
        if (v432 == 0.0) {
            // goto LABEL_527;
        }
        v432 = COERCE_DOUBLE(v432).r(v9 ^ 0x12E36590E98F);
        if (v431 == 0) {
            // goto LABEL_527;
        }
        v431 = v431.G(v432);
        if (self == 0.0) {
        }
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(self).e);
        return;
        v291 = Long.valueOf(v9 ^ 0x67B92900CF9);
        // [invalid target] v9 ^ 0x67B92900CF9[0] = /*value unresolved*/ null;
        if (v432 == 0.0) {
            // goto LABEL_527;
        }
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(v432).F(v9 ^ 0x67B92900CF9));
        if (v431 == 0) {
            // goto LABEL_527;
        }
        v431 = v431.l(v432);
        if (self == 0.0) {
        }
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(self).e);
        return;
        v300 = Long.valueOf(v9 ^ 0x9CA5CF988F4);
        // [invalid target] v9 ^ 0x9CA5CF988F4[0] = /*value unresolved*/ null;
        if (v432 == 0.0) {
            // goto LABEL_527;
        }
        v432 = COERCE_DOUBLE(v432).U(v9 ^ 0x9CA5CF988F4);
        if (v431 == 0) {
            // goto LABEL_527;
        }
        v431 = v431.f(v432);
        v306 = env;
        v432 = COERCE_DOUBLE(NativeSupport.raw(a1, COERCE_DOUBLE(self)));
        v310 = Long.valueOf(v9 ^ 0x183CF24FA91D);
        // [invalid target] v9 ^ 0x183CF24FA91D[0] = /*value unresolved*/ null;
        if (v432 == 0.0) {
            // goto LABEL_527;
        }
        v432 = COERCE_DOUBLE(COERCE_DOUBLE(v432).x(v9 ^ 0x183CF24FA91D));
        if (((int)(NativeSupport.raw(62125, v434))) == 0) {
            v436 = Object.lookup();
            return;
            v314 = new Class[3];
            v314[0] = MethodHandles.Lookup.class;
            v314[1] = String.class;
            v314[2] = MethodType.class;
            v320 = MethodType.methodType();
            v436 = v436.findStatic();
            v330 = new Class[3];
            v330[0] = Object.class;
            v330[1] = Long.TYPE;
            v330[2] = Long.TYPE;
            v337 = MethodType.methodType();
            v339 = new Object[3];
            v339[0] = v436;
            v339[1] = "\u00c8";
            v339[2] = v337;
            v434 = InternalUtil.invokeMethodHandle();
            v434 = InternalUtil.spreadOf();
            v345 = NewGlobalRef(v434);
            v434 = sub_46EF4360ED20(a1, 62125, v345);
        }
        v347 = new Object[3];
        v347[0] = COERCE_DOUBLE(v432);
        v352 = Long.valueOf();
        v347[1] = v352;
        v353 = Long.valueOf();
        v347[2] = v353;
        v357 = InternalUtil.invokeSpread();
        v432 = v357.intValue();
        if (v431 != 0) {
            v431 = v431.I(v432);
            if (self == 0.0) {
            }
            v432 = COERCE_DOUBLE(COERCE_DOUBLE(self).i);
            return;
            v366 = Long.valueOf(v9 ^ 0x7A05DCE753D0);
        // [invalid target] v9 ^ 0x7A05DCE753D0[0] = /*value unresolved*/ null;
            if (v432 != 0.0) {
                v432 = COERCE_DOUBLE(COERCE_DOUBLE(v432).i(v9 ^ 0x7A05DCE753D0));
                if (v431 != 0) {
                    v431 = v431.k(v432);
                    if (self == 0.0) {
                    }
                    v432 = COERCE_DOUBLE(COERCE_DOUBLE(self).i);
                    return;
                    v375 = Long.valueOf(v9 ^ 0x132B5EF1EEE);
        // [invalid target] v9 ^ 0x132B5EF1EEE[0] = /*value unresolved*/ null;
                    if (v432 != 0.0) {
                        v432 = COERCE_DOUBLE(v432).n(v9 ^ 0x132B5EF1EEE);
                        if (v431 != 0) {
                            v431 = v431.c(v432);
                            // label LABEL_473:
                            if (v35 != 0) {
                                v431 = v35.o(v229);
                                return;
                            }
                        }
                    }
                }
            }
        }
        // label LABEL_527:
        // label LABEL_161:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41b63570  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41b63580  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x265C;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (UY.c == 0) {
            // goto LABEL_206;
        }
        v158 = UY.c.get(v9);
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
        if (UY.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= UY.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(UY.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(UY.b, v40, 2);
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
        if (UY.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = UY.d.get(v158);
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
            if (((int)(NativeSupport.raw(62126, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 62126, v119);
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
            if (((int)(NativeSupport.raw(62127, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 62127, v125);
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
                        if (((int)(NativeSupport.raw(62131, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x590055002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 62131, v155);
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
            if (UY.class == 0) {
                // goto LABEL_185;
            }
            if (UY.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (UY.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, UY.class, UY.d);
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
        if (UY.c == 0) {
            // goto LABEL_206;
        }
        v158 = UY.c.putIfAbsent(v9);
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

    // native EA: 0x46ef41b65890  ((IJIIJ)I)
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

    // native EA: 0x46ef41b65960  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = UY.a(v73);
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

    // native EA: 0x46ef41b66560  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (UY.class == 0) {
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
        if (((int)(NativeSupport.raw(62128, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 62128, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(62129, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 62129, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(62130, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 62130, v86);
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

    // native EA: 0x46ef41b677d0  ((JJ)I)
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
        if (UY.class == 0) {
            // goto LABEL_138;
        }
        if (UY.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (UY.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= UY.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (UY.g[0] != 0) {
            // goto LABEL_7;
        }
        if (UY.class == 0) {
            // goto LABEL_138;
        }
        if (UY.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (UY.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= UY.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((UY.f[0] != 0) && ((UY.f[0] instanceof String) != 0)) {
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
                    v62 = ((-23) + ((v5 >> 35) & 0x7F)) + ((((-23) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = UY.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (UY.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = UY.f[0].toCharArray();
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
                        if (UY.class == 0) {
                            break;
                        }
                        if (UY.g == 0) {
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
                        if (UY.g == 0) {
                            // goto LABEL_135;
                        }
                        UY.g[(int)v6] = v50;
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

    // native EA: 0x46ef41b68690  (()V)
    // lift confidence: low
    private static void b() {
            long v26;
            long v28;
            long v30;
            long v32;
            long v33;
            long v35;
            long v36;
            long v38;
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
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            Object[] v107 = new Object[4];
            Object[] v109 = new Object[5];
            Object[] v112 = new Object[8];
            Object[] v125 = new Object[4];
            Object[] v126 = new Object[6];
            Object[] v127 = new Object[11];

        if (((int)(NativeSupport.raw(62132, v83))) != 0) {
            if (UY.f == 0) {
                // goto LABEL_58;
            }
        } else {
            __rdtsc();
            v26 = NativeSupport.newString(&0x4F0044003F0026);
            v83 = v26.intern();
            v28 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 62132, v28);
            if (UY.f == 0) {
                // goto LABEL_58;
            }
        }
        UY.f[0] = v83;
        if (((int)(NativeSupport.raw(62133, v82))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v30 = NativeSupport.newString(&0x68005C00160018);
            v82 = v30.intern();
            v32 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 62133, v32);
        }
        UY.f[1] = v82;
        if (((int)(NativeSupport.raw(62134, v81))) != 0) {
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&0x79002B00130071);
            v81 = v33.intern();
            v35 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(env, 62134, v35);
        }
        UY.f[2] = v81;
        if (((int)(NativeSupport.raw(62135, v80))) != 0) {
        } else {
            __rdtsc();
            v36 = NativeSupport.newString(&0x54000C0067007A);
            v80 = v36.intern();
            v38 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 62135, v38);
        }
        UY.f[3] = v80;
        if (((int)(NativeSupport.raw(62136, v79))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x28006E007E005C);
            v79 = v39.intern();
            v41 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 62136, v41);
        }
        UY.f[4] = v79;
        UY.f[5] = Integer.TYPE;
        if (((int)(NativeSupport.raw(62137, v78))) != 0) {
            if (UY.g != 0) {
                // goto LABEL_29;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v78 = v42.intern();
            v44 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 62137, v44);
            if (UY.g != 0) {
                // label LABEL_29:
                UY.g[5] = v78;
                if (((int)(NativeSupport.raw(62138, v77))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x310026003F006D);
                    v77 = v45.intern();
                    v47 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 62138, v47);
                }
                UY.f[6] = v77;
                if (((int)(NativeSupport.raw(62139, v76))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x5E007F001D0034);
                    v76 = v48.intern();
                    v50 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 62139, v50);
                }
                UY.f[7] = v76;
                if (((int)(NativeSupport.raw(62140, v75))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v75 = v51.intern();
                    v53 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 62140, v53);
                }
                UY.f[8] = v75;
                if (((int)(NativeSupport.raw(62141, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v74 = v54.intern();
                    v56 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 62141, v56);
                }
                UY.f[9] = v74;
                if (((int)(NativeSupport.raw(62142, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v73 = v57.intern();
                    v59 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 62142, v59);
                }
                UY.f[10] = v73;
                if (((int)(NativeSupport.raw(62143, v72))) != 0) {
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
                    v60 = NativeSupport.newString(&0xE004C004A0043);
                    v72 = v60.intern();
                    v62 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 62143, v62);
                }
                UY.f[11] = v72;
                if (((int)(NativeSupport.raw(62144, v71))) != 0) {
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
                    v63 = NativeSupport.newString(stack);
                    v71 = v63.intern();
                    v65 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 62144, v65);
                }
                UY.f[12] = v71;
                if (((int)(NativeSupport.raw(62146, v70))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v70 = v66.intern();
                    v68 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 62146, v68);
                }
                UY.f[13] = v70;
                return;
            }
        }
        // label LABEL_58:
    }

    // native EA: 0x46ef41b69d10  ((JJ)Ljava/lang/Class;)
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

        v53 = UY.a(arg0);
        v54 = v53;
        if (UY.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= UY.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((UY.f[0] == 0) || (v15 = UY.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((UY.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (UY.class == 0) {
            // goto LABEL_41;
        }
        if (UY.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (UY.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, UY.class, UY.g);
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
        if (UY.class == 0) {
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
        if (UY.class == 0) {
            // goto LABEL_41;
        }
        if (UY.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, UY.class, UY.f);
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

    // native EA: 0x46ef41b6a4f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41b6a970  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (UY.class == 0) {
            // goto LABEL_4;
        }
        if (UY.a == 0) {
            // goto LABEL_4;
        }
        v30 = UY.a(arg0);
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
                if (UY.class == 0) {
                    // goto LABEL_4;
                }
                if (UY.b == 0) {
                    // goto LABEL_4;
                }
                v30 = UY.b(v30);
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

    // native EA: 0x46ef41b6ad50  ((JJ)Ljava/lang/reflect/Field;)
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

        if (UY.class == 0) {
            // goto LABEL_4;
        }
        if (UY.a == 0) {
            // goto LABEL_4;
        }
        v150 = UY.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UY.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (UY.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= UY.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (UY.f[0] != 0) {
            v16 = UY.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (UY.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (UY.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < UY.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (UY.g[0] != 0) {
                        v150 = UY.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (UY.g[0] != 0) {
                            v150 = UY.g[0].substring(v151);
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
                            if (UY.class == 0) {
                                // goto LABEL_4;
                            }
                            if (UY.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = UY.b(v150);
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
                            if (UY.g[0] != 0) {
                                v150 = UY.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (UY.g[0] != 0) {
                                    v150 = UY.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (UY.g[0] != 0) {
                                        v150 = UY.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = UY.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (UY.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = UY.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (UY.f == 0) {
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
                                                if (UY.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                UY.f[(int)v151] = v124;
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
                                                        if (UY.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (UY.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = UY.b(v150);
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
                                            if (UY.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = UY.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(62145, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 62145, v94);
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
                                                if (((int)(NativeSupport.raw(62147, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 62147, v148);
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
                                            if (UY.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = UY.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = UY.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (UY.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (UY.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = UY.b(&0x216193267AB07);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = UY.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (UY.class == 0) {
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
        v108 = UY.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (UY.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = UY.f[0].getKey();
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

    // native EA: 0x46ef41b6cd30  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41b6d4b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (UY.class == 0) {
            // goto LABEL_4;
        }
        if (UY.a == 0) {
            // goto LABEL_4;
        }
        v37 = UY.a(arg0);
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
                if (UY.class == 0) {
                    // goto LABEL_4;
                }
                if (UY.b == 0) {
                    // goto LABEL_4;
                }
                v37 = UY.b(v37);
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

    // native EA: 0x46ef41b6d910  ((JJ)Ljava/lang/reflect/Method;)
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

        if (UY.class == 0) {
            // goto LABEL_4;
        }
        if (UY.a == 0) {
            // goto LABEL_4;
        }
        v315 = UY.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UY.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (UY.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= UY.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((UY.f[0] == 0) || (v16 = UY.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = UY.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (UY.f[0] != 0) {
                v315 = UY.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (UY.class == 0) {
            // goto LABEL_4;
        }
        if (UY.b == 0) {
            // goto LABEL_4;
        }
        v315 = UY.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (UY.class == 0) {
                    // goto LABEL_4;
                }
                if (UY.b == 0) {
                    // goto LABEL_4;
                }
                v315 = UY.b(v315);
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
        if (UY.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (UY.a == 0) {
                // goto LABEL_4;
            }
            v315 = UY.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(62148, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 62148, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = UY.b(&0x216193267AB07);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (UY.class == 0) {
                                // goto LABEL_4;
                            }
                            if (UY.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = UY.b(v315);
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
                        if (UY.f == 0) {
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
                        if (UY.f == 0) {
                            // goto LABEL_289;
                        }
                        UY.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(62149, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 62149, v172);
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
                        if (((int)(NativeSupport.raw(62150, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 62150, v197);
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
                        if (UY.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = UY.f[0].getName();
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
                        if (UY.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = UY.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(62151, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 62151, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (UY.class == 0) {
                            // goto LABEL_4;
                        }
                        if (UY.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = UY.b(&0x216193267AB07);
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
            if (UY.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef41b70e30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 202) {
            if ((((int)v138) != 118) && (((int)v138) != 120)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 234) || (((int)v138) == 203)) {
            // label LABEL_11:
            if (UY.class == 0) {
                // goto LABEL_22;
            }
            if (UY.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (UY.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, UY.class, UY.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (UY.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, UY.class, UY.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (UY.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, UY.class, UY.a, arg4);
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
                        case 118:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 234:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 203:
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
        if (UY.class == 0) {
            // goto LABEL_22;
        }
        if (UY.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, UY.class, UY.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (UY.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, UY.class, UY.f);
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
        if (UY.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, UY.class, UY.a, arg4);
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
                                if (v138 == 110) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 200) {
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
        if (((int)(NativeSupport.raw(62152, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 62152, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(62153, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 62153, v110);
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
        if (((int)(NativeSupport.raw(62154, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 62154, v113);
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

    // native EA: 0x46ef41b72c50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = UY.a(arg0);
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

    // native EA: 0x46ef41b732d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (UY.class == 0) {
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
        if (UY.class == 0) {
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
        if (((int)(NativeSupport.raw(62155, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 62155, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(62156, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 62156, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(62157, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 62157, v79);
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
            super.<init>(v86, UY.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41b74480  (()V)
    // lift confidence: low
    private static void _8b76a9d5e47957c418cad840b410a904() {
            long v14;
            long v15;
            int v16;
            long v27;
            long v32;
            long v37;
            long v41;
            long v43;
            long v46;
            int v47;
            long v50;
            long v52;
            long v53;
            long v55;
            int v57;
            long v60;
            int v61;
            long v68;
            long v73;
            long v75;
            long v76;
            long v78;
            int v80;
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
            int v151;
            int v154;
            int v155;
            long v164;
            long v171;
            long v177;
            long v178;
            long v179;
            long v180;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            int v203;
            int v204;
            int v225;
            Object[] v226 = new Object[2];
            Object[] v228 = new Object[4];
            Object[] v230 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v177 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v177 == 0) {
            // goto LABEL_192;
        }
        v177 = v177.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.oE == 0) {
            // goto LABEL_4;
        }
        v177 = odd.oE(v177);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UY.class == 0) {
            // goto LABEL_4;
        }
        if (UY.a == 0) {
            // goto LABEL_4;
        }
        UY.a = v177;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = UY.a ^ 0x26D7B5712A2E;
        v177 = (int)(((UY.a ^ 0x26D7B5712A2E) >> 32) >>> 32);
        v15 = UY.a ^ 0x43E2049D47B9;
        v178 = UY.a ^ 0x43E2049D47B9;
        v179.m256i_i32[2] = 48;
        v16 = ((int)UY.a) ^ 0x47B9;
        v179.m256i_i64[0] = ((int)UY.a) ^ 0x47B9;
        v177 = 14;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v177 = new Object[(int)v177];
        if (v177 == 0) {
            // goto LABEL_4;
        }
        if (UY.f == 0) {
            // goto LABEL_4;
        }
        UY.f = v177;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v177 = 14;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v177 = new String[(int)v177];
        if (v177 == 0) {
            // goto LABEL_4;
        }
        if (UY.g == 0) {
            // goto LABEL_4;
        }
        UY.g = v177;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UY.b == 0) {
            // goto LABEL_4;
        }
        UY.b();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v27 = new HashMap();
        if (v27 == 0) {
            // goto LABEL_4;
        }
        v179.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v27 == 0) {
            // goto LABEL_192;
        }
        super.<init>(v179);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (UY.class == 0) {
            // goto LABEL_4;
        }
        if (UY.d == 0) {
            // goto LABEL_4;
        }
        UY.d = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(62158, v200))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v50 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v200 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v200);
            v32 = sub_46EF4360ED20(env, 62158, v52);
        }
        v177 = Cipher.getInstance(v32);
        v178 = (int)(((int)(v177 >>> 32)) >>> 32);
        v178 = 2;
        if (((int)(NativeSupport.raw(62159, v199))) != 0) {
        } else {
            __rdtsc();
            v53 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v199 = v53.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v55 = NewGlobalRef(v199);
            v37 = sub_46EF4360ED20(env, 62159, v55);
        }
        v179.m256i_i64[0] = v37;
        v179.m256i_i64[0] = SecretKeyFactory.getInstance(v179);
        v179.m256i_i32[2] = 8;
        v41 = new byte[8];
        v179.m256i_i64[1] = v41;
        if (v41 != 0) {
            v179.m256i_i64[2] = v41;
            v179.m256i_i32[6] = 0;
            v43 = HIBYTE(UY.a);
            v180 = (int)(((int)(v43 >>> 32)) >>> 32);
            v180 = (byte)v43;
            if ((v179.m256i_i32[6] >= v41.length) || (v179.m256i_i32[6] < 0)) {
                // label LABEL_173:
                // goto LABEL_193;
            }
            v204 = (int)(v15 >>> 32);
            v203 = WORD1(v15);
            NativeSupport.setByteArrayRegion(v41, v179.m256i_u32[6], 1, v180);
            while (1) {
                v179.m256i_i64[2] = v179.m256i_i64[1];
                v179.m256i_i32[6] = 1;
                v60 = ((long)(v14 << 8)) >> 56;
                v180 = (int)(((int)(v60 >>> 32)) >>> 32);
                v180 = (byte)v60;
                if (v179.m256i_i64[1] == 0) {
                    break;
                }
                v61 = v179.m256i_i64[1].length;
                if ((v179.m256i_i32[6] >= v61) || (v179.m256i_i32[6] < 0)) {
                    // goto LABEL_173;
                }
                NativeSupport.setByteArrayRegion(v179.m256i_i64[1], v179.m256i_u32[6], 1, v180);
                if (0 < 0xFF) {
                    v57 = 0 + 1;
                } else {
                    v225 = *v179.m256i_i8;
                    *v179.m256i_i8 = v225;
                }
                v179.m256i_i32[4] = ++v47;
                v179.m256i_i32[6] = 8;
                v46 = 8 + 8;
                if (8 == 56) {
                    v179.m256i_i64[2] = new DESKeySpec();
                    if (v179.m256i_i64[2] != 0) {
                        *(v179.m256i_u64[2]) = *(v179.m256i_u64[1]);
                        v179.m256i_i64[1] = v179.m256i_i64[3];
                        v179.m256i_i64[2] = v179.m256i_i64[3];
                        v179.m256i_i64[3] = v179.m256i_i64[2];
                        if (v179.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v179.m256i_u64[3]);
                        if (v179.m256i_i64[0] == 0) {
                            break;
                        }
                        v179.m256i_i64[0] = v179.m256i_i64[0].generateSecret(v179.m256i_u64[1]);
                        v68 = new IvParameterSpec();
                        v179.m256i_i64[1] = v68;
                        if (v68 != 0) {
                            v179.m256i_i64[2] = v68;
                            v179.m256i_i32[6] = 8;
                            v179.m256i_i64[3] = new byte[8];
                            if (v179.m256i_i64[3] != 0) {
                                if (v179.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v179.m256i_u64[3]);
                                if (v177 == 0) {
                                    break;
                                }
                                v177.init(v178);
                                v177 = 2;
                                v73 = new long[2];
                                if (v73 != 0) {
                                    v177 = 0;
                                    if (((int)(NativeSupport.raw(62160, v198))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v76 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v198 = v76.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v78 = NewGlobalRef(v198);
                                        v75 = sub_46EF4360ED20(env, 62160, v78);
                                    }
                                    v177 = sub_46EF4360F510(env, v75);
                                    v178 = 0;
                                    v179.m256i_i32[0] = 8;
                                    while (1) {
                                        v201 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v75 == 0) {
                                            // goto LABEL_192;
                                        }
                                        v177 = v75.substring(v178);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(62161, v197))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v197 = v84.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v86 = NewGlobalRef(v197);
                                            v83 = sub_46EF4360ED20(env, 62161, v86);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v177 == 0) {
                                            // goto LABEL_192;
                                        }
                                        v177 = v177.getBytes(v83);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v178 = 0;
                                        v179.m256i_i64[0] = v177;
                                        v179.m256i_i32[2] = 0;
                                        if (v177 == 0) {
                                            // goto LABEL_192;
                                        }
                                        if (v179.m256i_i32[2] >= v177.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[2] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v177, 0);
                                        v179.m256i_i32[0] = *(v90 + v179.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v177, v90, 2);
                                        v179.m256i_i64[0] = ((long)v179.m256i_u32[0]) << 56;
                                        v179.m256i_i64[1] = v177;
                                        v179.m256i_i32[4] = 1;
                                        if (v179.m256i_i32[4] >= v177.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v177, 0);
                                        v179.m256i_i32[2] = *(v92 + v179.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v177, v92, 2);
                                        v179.m256i_i64[2] = 2;
                                        v179.m256i_i64[0] = ((long)v179.m256i_u8[8]) << 48;
                                        v179.m256i_i64[1] = v177;
                                        if (v179.m256i_i32[4] >= v177.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v177, 0);
                                        v179.m256i_i32[2] = *(v94 + v179.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v177, v94, 2);
                                        v179.m256i_i64[2] = 3;
                                        v179.m256i_i64[0] = ((long)v179.m256i_u8[8]) << 40;
                                        v179.m256i_i64[1] = v177;
                                        if (v179.m256i_i32[4] >= v177.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v177, 0);
                                        v179.m256i_i32[2] = *(v96 + v179.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v177, v96, 2);
                                        v179.m256i_i64[2] = 4;
                                        v179.m256i_i64[0] = ((long)v179.m256i_u8[8]) << 32;
                                        v179.m256i_i64[1] = v177;
                                        if (v179.m256i_i32[4] >= v177.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v177, 0);
                                        v179.m256i_i32[2] = *(v98 + v179.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v177, v98, 2);
                                        v179.m256i_i64[2] = 5;
                                        v179.m256i_i64[0] = (int)(v179.m256i_i32[2] << 24);
                                        v179.m256i_i64[1] = v177;
                                        if (v179.m256i_i32[4] >= v177.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v177, 0);
                                        v179.m256i_i32[2] = *(v100 + v179.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v177, v100, 2);
                                        v179.m256i_i64[2] = 6;
                                        v179.m256i_i64[0] = v179.m256i_u8[8] << 16;
                                        v179.m256i_i64[1] = v177;
                                        if (v179.m256i_i32[4] >= v177.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v177, 0);
                                        v179.m256i_i32[2] = *(v102 + v179.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v177, v102, 2);
                                        v179.m256i_i64[2] = 7;
                                        v179.m256i_i64[0] = (int)(v179.m256i_i16[4] << 8);
                                        v179.m256i_i64[1] = v177;
                                        if ((v179.m256i_i32[4] >= v177.length) || (v179.m256i_i32[4] < 0)) {
                                            // goto LABEL_173;
                                        }
                                        v104 = GetPrimitiveArrayCritical(v177, 0);
                                        v179.m256i_i32[2] = *(v104 + v179.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v177, v104, 2);
                                        v179.m256i_i64[0] = v179.m256i_u8[8];
                                        v179.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v179.m256i_u64[1]) = *v179.m256i_i8;
                                        v179.m256i_i64[0] = v179.m256i_i64[2];
                                        v179.m256i_i32[2] = 8;
                                        v106 = new byte[8];
                                        v179.m256i_i64[1] = v106;
                                        if (v106 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v179.m256i_i64[2] = v106;
                                        v179.m256i_i32[6] = 0;
                                        v180 = (int)(SHIBYTE(v179.m256i_u64[1]));
                                        if (v179.m256i_i32[6] >= v106.length) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v106, v179.m256i_u32[6], 1, v180, String.class);
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v179.m256i_i32[6] = 1;
                                        v180 = (int)(SBYTE6(v179.m256i_u64[1]));
                                        v110 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v110) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v179.m256i_i64[1], v179.m256i_u32[6], 1, v180);
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v179.m256i_i32[6] = 2;
                                        v180 = (int)(SBYTE5(v179.m256i_u64[1]));
                                        v112 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v112) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v179.m256i_i64[1], v179.m256i_u32[6], 1, v180);
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v179.m256i_i32[6] = 3;
                                        v114 = (int)(v179.m256i_u64[1] >>> 32);
                                        v114 = SBYTE4(v179.m256i_u64[1]);
                                        v115 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v115) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v179.m256i_i64[1], v179.m256i_u32[6], 1, v114);
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v179.m256i_i32[6] = 4;
                                        v117 = v179.m256i_u64[1] >> 24;
                                        v117 = SBYTE3(v179.m256i_u64[1]);
                                        v118 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v118) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v179.m256i_i64[1], v179.m256i_u32[6], 1, v117);
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v179.m256i_i32[6] = 5;
                                        v120 = v179.m256i_u64[1] >> 16;
                                        v120 = SBYTE2(v179.m256i_u64[1]);
                                        v121 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v121) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v179.m256i_i64[1], v179.m256i_u32[6], 1, v120);
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v179.m256i_i32[6] = 6;
                                        v123 = v179.m256i_u64[1] >> 8;
                                        v123 = SBYTE1(v179.m256i_u64[1]);
                                        v124 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v124) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v179.m256i_i64[1], v179.m256i_u32[6], 1, v123);
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v179.m256i_i32[6] = 7;
                                        v180 = (int)(((int)(v179.m256i_u64[1] >>> 32)) >>> 32);
                                        v180 = (byte)v179.m256i_u64[1];
                                        v126 = v179.m256i_i64[1].length;
                                        if ((v179.m256i_i32[6] >= v126) || (v179.m256i_i32[6] < 0)) {
                                            // goto LABEL_173;
                                        }
                                        NativeSupport.setByteArrayRegion(v179.m256i_i64[1], v179.m256i_u32[6], 1, v180);
                                        v179.m256i_i64[1] = v177;
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v179.m256i_i64[1] == 0) {
                                            // goto LABEL_192;
                                        }
                                        v179.m256i_i64[1] = v179.m256i_i64[1].doFinal(v179.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v179.m256i_i32[4] = 0;
                                        if (v179.m256i_i64[1] == 0) {
                                            // goto LABEL_192;
                                        }
                                        v130 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[4] >= v130) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[4] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v179.m256i_i64[1], 0);
                                        v179.m256i_i32[2] = *(v131 + v179.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v179.m256i_i64[1], v131, 2);
                                        v179.m256i_i64[1] = ((long)v179.m256i_u32[2]) << 56;
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v179.m256i_i32[6] = 1;
                                        v132 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v132) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v179.m256i_i64[1], 0);
                                        v179.m256i_i32[4] = *(v133 + v179.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v179.m256i_i64[1], v133, 2);
                                        v179.m256i_i64[3] = 2;
                                        v179.m256i_i64[1] = ((long)v179.m256i_u8[16]) << 48;
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v134 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v134) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v179.m256i_i64[1], 0);
                                        v179.m256i_i32[4] = *(v135 + v179.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v179.m256i_i64[1], v135, 2);
                                        v179.m256i_i64[3] = 3;
                                        v179.m256i_i64[1] = ((long)v179.m256i_u8[16]) << 40;
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v136 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v136) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v179.m256i_i64[1], 0);
                                        v179.m256i_i32[4] = *(v137 + v179.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v179.m256i_i64[1], v137, 2);
                                        v179.m256i_i64[3] = 4;
                                        v179.m256i_i64[1] = ((long)v179.m256i_u8[16]) << 32;
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v138 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v138) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v179.m256i_i64[1], 0);
                                        v179.m256i_i32[4] = *(v139 + v179.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v179.m256i_i64[1], v139, 2);
                                        v179.m256i_i64[3] = 5;
                                        v179.m256i_i64[1] = (int)(v179.m256i_i32[4] << 24);
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v140 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v140) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v179.m256i_i64[1], 0);
                                        v179.m256i_i32[4] = *(v141 + v179.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v179.m256i_i64[1], v141, 2);
                                        v179.m256i_i64[3] = 6;
                                        v179.m256i_i64[1] = v179.m256i_u8[16] << 16;
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v142 = v179.m256i_i64[1].length;
                                        if (v179.m256i_i32[6] >= v142) {
                                            // goto LABEL_173;
                                        }
                                        if (v179.m256i_i32[6] < 0) {
                                            // goto LABEL_173;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v179.m256i_i64[1], 0);
                                        v179.m256i_i32[4] = *(v143 + v179.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v179.m256i_i64[1], v143, 2);
                                        v179.m256i_i64[3] = 7;
                                        v179.m256i_i64[1] = (int)(v179.m256i_i16[8] << 8);
                                        v179.m256i_i64[2] = v179.m256i_i64[1];
                                        v144 = v179.m256i_i64[1].length;
                                        if ((v179.m256i_i32[6] >= v144) || (v179.m256i_i32[6] < 0)) {
                                            // goto LABEL_173;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v179.m256i_i64[1], 0);
                                        v179.m256i_i32[4] = *(v145 + v179.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v179.m256i_i64[1], v145, 2);
                                        v179.m256i_i64[3] = 255;
                                        v179.m256i_i64[1] = v179.m256i_u8[16];
                                        *(v179.m256i_u64[1]) = *v179.m256i_i8;
                                        v179.m256i_i64[0] = v179.m256i_i64[2];
                                        if (((int)(v201 + 1)) < 0x100) {
                                            v151 = v201 + 1;
        }
                                        if (v73 == 0) {
                                            // goto LABEL_192;
                                        }
                                        if ((((int)v178) >= v73.length) || (((int)v178) < 0)) {
                                            // goto LABEL_173;
                                        }
                                        SetLongArrayRegion(v73, (int)v178, 1, v179.m256i_i64[0], Cipher.class);
                                        v177 = 8;
                                        v178 = v177;
                                        if (8 >= v177) {
                                            UY.b = v73;
                                            v164 = new ConcurrentHashMap();
                                            if (v164 != 0) {
                                                if (v164 == 0) {
                                                    // goto LABEL_192;
                                                }
                                                super.<init>();
                                                UY.c = v164;
                                                v171 = new UY();
                                                if (v171 != 0) {
                                                    v179.m256i_i32[0] = v204;
                                                    v179.m256i_i32[2] = v203;
                                                    v179.m256i_i32[4] = v16;
                                                    if (v171 == 0) {
                                                        // goto LABEL_192;
                                                    }
                                                    super.<init>(v179);
                                                    UY.w = v171;
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v154 = 0 + 1;
                                        }
                                        v178 = 8;
                                        v155 = 8 + 8;
                                        v179.m256i_i32[0] = 8 + 8;
                                        v80 = 0 + 1;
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
            // label LABEL_192:
            // label LABEL_193:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
