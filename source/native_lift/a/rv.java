package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/rv
public class rv {

     HO Y; // La/HO;
    public HO n; // La/HO;
    public SW f; // La/SW;
    public y5 X; // La/y5;
    private Runnable j; // Ljava/lang/Runnable;
    private AG W; // La/AG;
    private static String[] i; // [Ljava/lang/String;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public rv(Uj arg0, Oz arg1, Runnable arg2) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ff78120  ((La/AG;Z)V)
    // lift confidence: low
    public void V(AG arg0, boolean arg1) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            int v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v51;
            long v52;
            long v57;
            long v58;
            long v61;
            long v64;
            long v69;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v93;
            long v94;
            long v95;
            long v97;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v114;
            long v117;
            long v122;
            long v123;
            long v127;
            long v129;
            long v131;
            long v133;
            long v140;
            long v145;
            long v154;
            long v156;
            long v162;
            long v165;
            long v166;
            long v173;
            long v175;
            long v181;
            long v182;
            long v187;
            long v189;
            long v192;
            long v193;
            long v195;
            long v198;
            long v201;
            long v207;
            long v212;
            long v214;
            long v222;
            long v226;
            long v231;
            long v233;
            long v238;
            long v243;
            long v246;
            long v248;
            long v254;
            long v256;
            long v261;
            long v263;
            long v269;
            long v278;
            long v284;
            long v287;
            long v289;
            long v295;
            long v297;
            long v303;
            long v304;
            long v308;
            long v312;
            long v316;
            long v321;
            long v322;
            long v329;
            long v331;
            long v338;
            long v343;
            long v352;
            long v354;
            long v360;
            long v362;
            long v367;
            long v368;
            long v372;
            long v375;
            long v377;
            long v383;
            long v392;
            long v405;
            long v407;
            long v413;
            long v416;
            long v423;
            long v425;
            long v426;
            long v427;
            long v428;
            long v430;

        v12 = rv.a ^ 0x1E174AAFF6E7;
        v425.m256i_i64[1] = 0x65154ED56272;
        v425.m256i_i64[0] = v12;
        if (((int)(NativeSupport.raw(20394, v423))) == 0) {
            v427 = Object.lookup();
            return;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v69 = MethodType.methodType();
            v427 = v427.findStatic();
            return;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v427;
            v84[1] = "\u00fb";
            v84[2] = v82;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 20394, v90);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v425.m256i_i64[0] = self;
        v425.m256i_i64[1] = arg0;
        if (self == 0) {
        }
        v425.m256i_i64[0].W = v425.m256i_i64[1];
        if (self == 0) {
            v93 = env;
            if (NullPointerException.class == 0) {
                v95 = NativeSupport.raw(a1);
                v129 = env;
                if (Pl.class == 0) {
                    // goto LABEL_168;
                }
                if ((NativeSupport.raw(a1, v95, Pl.class)) == 0) {
                    // goto LABEL_169;
                }
                // goto LABEL_99;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
        }
        if (rv.class == 0) {
            // goto LABEL_96;
        }
        if (self.f == 0) {
            // goto LABEL_96;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (SW.class == 0) {
            // goto LABEL_96;
        }
        if (self.r == 0) {
            // goto LABEL_96;
        }
        if (self.f == 0) {
            // goto LABEL_189;
        }
        self.f.r();
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (self == 0) {
            v195 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_216;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
        }
        if (rv.class == 0) {
            // goto LABEL_96;
        }
        if (self.X == 0) {
            // goto LABEL_96;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        v425.m256i_i64[0] = rv.a ^ 0x7B02047A9495;
        v425.m256i_i64[1] = arg0;
        v425.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_96;
        }
        v425.m256i_i64[2] = new Object[v425.m256i_u32[4]];
        if (v425.m256i_i64[2] == 0) {
            // goto LABEL_96;
        }
        *(v425.m256i_u64[2]) = *(v425.m256i_u64[1]);
        v31 = *(v425.m256i_u64[2]);
        v425.m256i_i64[1] = v425.m256i_i64[3];
        v425.m256i_i64[2] = v425.m256i_i64[3];
        v426 = 1;
        v425.m256i_i64[3] = v426;
        if (v425.m256i_i64[1] == 0) {
            // goto LABEL_189;
        }
        *((v31) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        *(v425.m256i_u64[1]) = *v425.m256i_i8;
        v425.m256i_i64[0] = v425.m256i_i64[2];
        *(v425.m256i_u64[2]) = *(v425.m256i_u64[1]);
        v425.m256i_i64[1] = v425.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        if (Long.class == 0) {
            // goto LABEL_96;
        }
        v35 = env;
        if (Long.valueOf == 0) {
            v94 = NativeSupport.raw(a1);
            // goto LABEL_97;
        }
        v425.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v425.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        v425.m256i_i32[6] = 0;
        v425.m256i_i64[2] = v425.m256i_i64[3];
        v425.m256i_i64[3] = v425.m256i_i64[2];
        v425.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (y5.class == 0) {
            // goto LABEL_96;
        }
        if (self.B == 0) {
            // goto LABEL_96;
        }
        if (self.X == 0) {
            // label LABEL_189:
            v195 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_96;
            // goto LABEL_216;
        }
        self.X.B(v425);
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        if (self == 0) {
            v195 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_45;
            // label LABEL_96:
            v94 = NativeSupport.exceptionOccurred();
            // label LABEL_97:
            v97 = env;
            if (Pl.class == 0) {
                // goto LABEL_132;
            }
            if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                // goto LABEL_169;
            }
            // goto LABEL_99;
            // label LABEL_216:
            v94 = NativeSupport.raw(a1);
            // goto LABEL_97;
        }
        // label LABEL_45:
        if (rv.class == 0) {
            // goto LABEL_96;
        }
        if (self.n == 0) {
            // goto LABEL_96;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_96;
        }
        v425.m256i_i32[0] = arg1;
        if (v24 == 0) {
            // goto LABEL_309;
        }
        v425.m256i_i64[1] = 0x6C19E864DFE79947;
        v425.m256i_i64[2] = v12;
        if (((int)(NativeSupport.raw(20395, v423))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_220;
            }
            if (lookup == 0) {
                // goto LABEL_220;
            }
            v212 = Object.lookup();
            // goto LABEL_220;
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_249;
            }
            v214 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, v214, 0, MethodHandles.Lookup.class);
            v40 = env;
            if (String.class == 0) {
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, v214, 1, String.class);
            v40 = env;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, v214, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_220;
            }
            v222 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (rv.class == 0) {
                // goto LABEL_220;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_220;
            }
            v226 = env;
            if (self.findStatic == 0) {
                v58 = NativeSupport.raw(a1);
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, "a");
            v427 = v212.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (Void.class == 0) {
                // goto LABEL_220;
            }
            v231 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_404;
            }
            v430 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_249;
            }
            v233 = NativeSupport.raw(a1, 4, Class.class, 0);
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_249;
            }
            NativeSupport.raw(a1, v233, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_220;
            }
            v231 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_404;
            }
            v238 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v233[1] = v238;
            if (Long.class == 0) {
                // goto LABEL_220;
            }
            v231 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_404;
            }
            v243 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v233[2] = v243;
            v233[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_220;
            }
            v246 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            v40 = env;
            if (Object.class == 0) {
                // label LABEL_249:
                v58 = NativeSupport.raw(a1);
                // goto LABEL_250;
            }
            v248 = NativeSupport.raw(a1, 3, Object.class, 0, v233, v222);
            v248[0] = v212;
            v248[1] = "\u00f5";
            v248[2] = v246;
            if (InternalUtil.class == 0) {
                // goto LABEL_220;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_220;
            }
            v423 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_220;
            }
            v423 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_220;
            }
            v254 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 20395, v254);
        }
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_249;
        }
        v41 = NativeSupport.raw(a1, 4, Object.class, 0);
        v41[0] = self.n;
        if (Boolean.class == 0) {
            // goto LABEL_220;
        }
        if (Boolean.class == 0) {
            // goto LABEL_220;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_220;
        }
        v45 = Boolean.valueOf();
        v41[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_220;
        }
        v51 = Long.valueOf();
        v41[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        v52 = Long.valueOf();
        v41[3] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_220;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_220;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_220;
        }
        InternalUtil.invokeSpread();
        v57 = env;
        if (NativeSupport.hasException()) {
            v58 = NativeSupport.raw(a1);
            // label LABEL_250:
            v256 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_199;
            }
            if ((NativeSupport.raw(a1, v58, Pl.class)) == 0) {
                if ((v58 instanceof Pl) == 0) {
                    // goto LABEL_169;
                }
                // goto LABEL_119;
            }
            // label LABEL_99:
            v425.m256i_i64[0] = 0x6C18342E02C35809;
            v425.m256i_i64[1] = v12;
            if (((int)(NativeSupport.raw(20399, v423))) != 0) {
                // label LABEL_100:
                v99 = env;
                v100 = NativeSupport.raw(a1, 3, Object.class, 0);
                v100[0] = v58;
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_116;
                }
                v106 = Long.valueOf();
                v100[1] = v106;
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v107 = Long.valueOf();
                v100[2] = v107;
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_116;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_116;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_116;
                }
                v111 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                if (v111 != 0) {
                    Throw();
                    // label LABEL_116:
                    v114 = NativeSupport.exceptionOccurred();
                    // goto LABEL_117;
                }
                v198 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_116;
                // goto LABEL_372;
                v95 = NativeSupport.raw(a1);
                v129 = env;
                if ((NativeSupport.raw(a1, v95, Pl.class)) != 0) {
                    // goto LABEL_119;
                }
                // goto LABEL_169;
                // label LABEL_168:
                NativeSupport.raw(a1);
                // goto LABEL_169;
            }
            if (Object.class == 0) {
                // goto LABEL_116;
            }
            if (lookup == 0) {
                // goto LABEL_116;
            }
            v113 = Object.lookup();
            // goto LABEL_116;
            v165 = env;
            v166 = NativeSupport.raw(a1, 3, Class.class, 0);
            v165 = env;
            NativeSupport.raw(a1, v166, 0, MethodHandles.Lookup.class);
            v165 = env;
            NativeSupport.raw(a1, v166, 1, String.class);
            v165 = env;
            NativeSupport.raw(a1, v166, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_116;
            }
            v173 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            // goto LABEL_116;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v175 = env;
            v416 = NativeSupport.raw(a1, "a");
            v113.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v181 = env;
            v182 = NativeSupport.raw(a1, 3, Class.class, 0, v416, v173, MethodHandles.Lookup.class);
            v181 = env;
            NativeSupport.raw(a1, v182, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_188;
            }
            v187 = env;
            if (Long.TYPE == 0) {
                v193 = NativeSupport.raw(a1);
                // goto LABEL_210;
            }
            v189 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v182[1] = v189;
            v182[2] = Long.TYPE;
            // label LABEL_188:
            // label LABEL_210:
            if ((v193 instanceof Pl) == 0) {
                Throw(v193);
                return;
            }
            // label LABEL_120:
            v425.m256i_i64[0] = 0x6C18342E02C35809;
            v425.m256i_i64[1] = v12;
            if (((int)(NativeSupport.raw(20402, v423))) == 0) {
                v131 = Object.lookup();
                return;
                v133 = new Class[3];
                v133[0] = MethodHandles.Lookup.class;
                v133[1] = String.class;
                v133[2] = MethodType.class;
                v140 = MethodType.methodType();
                return;
                v131.findStatic();
                return;
                v145 = new Class[3];
                v145[0] = Object.class;
                v145[1] = Long.TYPE;
                v145[2] = Long.TYPE;
                v154 = MethodType.methodType();
                v156 = new Object[3];
                v156[0] = v131;
                v156[1] = "\u00fb";
                v156[2] = v154;
                v423 = InternalUtil.invokeMethodHandle();
                v423 = InternalUtil.spreadOf();
                v162 = NewGlobalRef(v423);
                v423 = sub_46EF4360ED20(a1, 20402, v162);
            }
            v117 = new Object[3];
            v117[0] = v193;
            v122 = Long.valueOf();
            v117[1] = v122;
            v123 = Long.valueOf();
            v117[2] = v123;
            v127 = InternalUtil.invokeSpread();
            if (v127 != 0) {
                Throw();
                return;
            }
            // goto LABEL_407;
            return;
            v181 = env;
            v201 = NativeSupport.raw(a1, 3, Object.class, 0, v182);
            v201[0] = v113;
            v201[1] = "\u00fb";
            v201[2] = v192;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 20399, v207);
            // goto LABEL_100;
            // goto LABEL_188;
            v193 = NativeSupport.raw(a1);
            // goto LABEL_210;
            v95 = NativeSupport.exceptionOccurred();
            // label LABEL_199:
            // goto LABEL_169;
            // label LABEL_371:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_117;
            // goto LABEL_370;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_220;
        }
        if (self == 0) {
            v231 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_259;
            // label LABEL_220:
            v58 = NativeSupport.exceptionOccurred();
            // goto LABEL_250;
            // label LABEL_404:
            v58 = NativeSupport.raw(a1);
            // goto LABEL_250;
        }
        // label LABEL_259:
        if (rv.class == 0) {
            // goto LABEL_220;
        }
        if (self.Y == 0) {
            // goto LABEL_220;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (arg1 == 0) {
            // goto LABEL_307;
        }
        v425.m256i_i64[0] = arg0;
        v425.m256i_i64[1] = 0x6C1E2CBDABF1CE29;
        v425.m256i_i64[2] = v12;
        if (((int)(NativeSupport.raw(20400, v423))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_116;
            }
            if (lookup == 0) {
                // goto LABEL_116;
            }
            v261 = Object.lookup();
            // goto LABEL_116;
            v165 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v263 = NativeSupport.raw(a1, 3, Class.class, 0);
            v165 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
            v165 = env;
            if (String.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v263, 1, String.class);
            v165 = env;
            if (MethodType.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v263, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_116;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            // goto LABEL_116;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v175 = env;
            if (self.findStatic == 0) {
                // goto LABEL_371;
            }
            NativeSupport.raw(a1, "a");
            v428 = v261.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (Boolean.class == 0) {
                // goto LABEL_116;
            }
            v198 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_372;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v165 = env;
            if (Class.class == 0) {
                // goto LABEL_370;
            }
            v278 = NativeSupport.raw(a1, 3, Class.class, 0);
            v165 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            NativeSupport.raw(a1, v278, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            v198 = env;
            if (Long.TYPE == 0) {
                // label LABEL_372:
                v114 = NativeSupport.raw(a1);
                // label LABEL_117:
                v97 = env;
                if ((NativeSupport.raw(a1, v114, Pl.class)) != 0) {
                    // label LABEL_119:
                    // goto LABEL_120;
                }
                // label LABEL_169:
                Throw(v114);
                return;
                // label LABEL_132:
                NativeSupport.raw(a1);
                // goto LABEL_169;
            }
            v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v278[1] = v284;
            v278[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_116;
            }
            v287 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v165 = env;
            if (Object.class == 0) {
                // goto LABEL_370;
            }
            v289 = NativeSupport.raw(a1, 3, Object.class, 0, v278, v269);
            v289[0] = v261;
            v289[1] = "\u00f5";
            v289[2] = v287;
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_116;
            }
            v423 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_116;
            }
            v423 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v295 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 20400, v295);
        }
        v165 = env;
        if (Object.class == 0) {
            // label LABEL_370:
            v114 = NativeSupport.raw(a1);
            // goto LABEL_117;
        }
        v297 = NativeSupport.raw(a1, 3, Object.class, 0);
        v297[0] = v425.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_116;
        }
        if (Long.class == 0) {
            // goto LABEL_116;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_116;
        }
        v303 = Long.valueOf();
        v297[1] = v303;
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        v304 = Long.valueOf();
        v297[2] = v304;
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_116;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_116;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_116;
        }
        v308 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (Boolean.class == 0) {
            // goto LABEL_116;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_116;
        }
        v425.m256i_i32[0] = (int)(v308.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_116;
        }
        if (v425.m256i_i32[0] == 0) {
            // label LABEL_307:
        }
        v425.m256i_i32[0] = 0;
        // label LABEL_309:
        v425.m256i_i64[1] = 0x6C19E864DFE79947;
        v425.m256i_i64[2] = v12;
        if (((int)(NativeSupport.raw(20407, v423))) == 0) {
            v375 = Object.lookup();
            return;
            v377 = new Class[3];
            v377[0] = MethodHandles.Lookup.class;
            v377[1] = String.class;
            v377[2] = MethodType.class;
            v383 = MethodType.methodType();
            return;
            v428 = v375.findStatic();
            v392 = new Class[4];
            v392[0] = Object.class;
            v392[1] = Boolean.TYPE;
            v392[2] = Long.TYPE;
            v392[3] = Long.TYPE;
            v405 = MethodType.methodType();
            v407 = new Object[3];
            v407[0] = v375;
            v407[1] = "\u00f5";
            v407[2] = v405;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v413 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 20407, v413);
        }
        v312 = new Object[4];
        v312[0] = v114;
        v316 = Boolean.valueOf();
        v312[1] = v316;
        v321 = Long.valueOf();
        v312[2] = v321;
        v322 = Long.valueOf();
        v312[3] = v322;
        InternalUtil.invokeSpread();
        v425.m256i_i64[0] = arg0;
        v425.m256i_i64[1] = 0x6C1FEF3A0902523D;
        v425.m256i_i64[2] = v12;
        if (((int)(NativeSupport.raw(20408, v423))) == 0) {
            v329 = Object.lookup();
            return;
            v331 = new Class[3];
            v331[0] = MethodHandles.Lookup.class;
            v331[1] = String.class;
            v331[2] = MethodType.class;
            v338 = MethodType.methodType();
            return;
            v329.findStatic();
            return;
            v343 = new Class[3];
            v343[0] = Object.class;
            v343[1] = Long.TYPE;
            v343[2] = Long.TYPE;
            v352 = MethodType.methodType();
            v354 = new Object[3];
            v354[0] = v329;
            v354[1] = "\u00f5";
            v354[2] = v352;
            v423 = InternalUtil.invokeMethodHandle();
            v423 = InternalUtil.spreadOf();
            v360 = NewGlobalRef(v423);
            v423 = sub_46EF4360ED20(a1, 20408, v360);
        }
        v362 = new Object[3];
        v362[0] = v425.m256i_i64[0];
        v367 = Long.valueOf();
        v362[1] = v367;
        v368 = Long.valueOf();
        v362[2] = v368;
        v372 = InternalUtil.invokeSpread();
        v425.m256i_i64[0] = v372;
        if (self.f != 0) {
            self.f.t(v425);
            return;
        }
        // label LABEL_407:
    }

    // native EA: 0x46ef3ff7d1b0  (()V)
    // lift confidence: low
    public void l() {
            long v8;
            long v17;

        v8 = rv.a ^ 0x79A0DED78513;
        if (self.f == 0) {
            // goto LABEL_33;
        }
        self.f.r();
        if (self == 0) {
        }
        return;
        v17 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self.X != 0) {
            self.X.W(v8);
            self.W = 0;
        } else {
            // label LABEL_33:
        }
    }

    // native EA: 0x46ef3ff7d7c0  (()V)
    // lift confidence: low
    public void T() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v27;
            long v32;
            long v33;
            long v43;
            long v44;
            long v46;
            long v49;
            long v50;
            long v54;
            long v60;
            long v61;
            long v65;
            long v67;
            long v72;
            long v74;
            long v80;
            long v82;
            long v86;
            long v87;
            long v92;
            long v94;
            long v97;
            long v99;
            long v105;
            long v107;
            long v113;
            long v114;
            long v118;
            long v123;
            long v125;
            long v132;
            long v137;
            long v143;
            long v146;
            long v148;
            long v154;
            long v157;
            long v159;
            long v166;
            long v174;
            long v185;
            long v188;
            long v190;
            long v196;
            long v198;
            long v199;
            long v201;
            long v202;
            long v205;
            long v207;
            long v213;
            long v214;
            long v218;
            long v220;
            long v221;
            long v223;
            long v230;
            long v232;
            long v238;
            long v239;
            long v244;
            long v246;
            long v249;
            long v250;
            long v253;
            long v258;
            long v259;
            long v263;
            long v264;
            long v267;
            long v269;
            long v276;
            long v281;
            long v290;
            long v292;
            long v298;
            long v301;
            long v303;
            long v305;
            long v308;
            long v311;
            long v314;
            long v320;
            long v325;
            long v327;
            long v333;
            long v338;
            long v343;
            long v348;
            long v351;
            long v353;
            long v359;
            long v361;
            long v363;
            long v366;
            long v369;
            long v370;
            Object[] v371 = new Object[4];
            long v372;

        v8 = rv.a ^ 0x104218CF3476;
        if (((int)(NativeSupport.raw(20403, v369))) == 0) {
            v123 = Object.lookup();
            return;
            v125 = new Class[3];
            v125[0] = MethodHandles.Lookup.class;
            v125[1] = String.class;
            v125[2] = MethodType.class;
            v132 = MethodType.methodType();
            v372 = v123.findStatic();
            return;
            v137 = new Class[2];
            v143 = GetStaticObjectField(Long.class);
            v137[0] = v143;
            v137[1] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v123;
            v148[1] = "\u00fb";
            v148[2] = v146;
            v369 = InternalUtil.invokeMethodHandle();
            v369 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v369);
            v369 = sub_46EF4360ED20(a1, 20403, v154);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(20406, v369))) == 0) {
            v157 = Object.lookup();
            return;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            return;
            v157.findStatic();
            v174 = new Class[4];
            v174[0] = Object.class;
            v174[1] = Boolean.TYPE;
            v185 = GetStaticObjectField(Long.class);
            v174[2] = v185;
            v174[3] = Long.TYPE;
            v188 = MethodType.methodType();
            v190 = new Object[3];
            v190[0] = v157;
            v190[1] = "\u00f5";
            v190[2] = v188;
            v369 = InternalUtil.invokeMethodHandle();
            v369 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v369);
            v369 = sub_46EF4360ED20(a1, 20406, v196);
        }
        v23 = new Object[4];
        v23[0] = self.Y;
        v27 = Boolean.valueOf();
        v23[1] = v27;
        v32 = Long.valueOf();
        v23[2] = v32;
        v33 = Long.valueOf();
        v23[3] = v33;
        InternalUtil.invokeSpread();
        if (self == 0) {
            v198 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_205;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_198;
            }
        }
        if (rv.class == 0) {
            // goto LABEL_204;
        }
        if (self.X == 0) {
            // goto LABEL_204;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_198:
            v199 = NativeSupport.exceptionOccurred();
            v201 = env;
            if (Pl.class == 0) {
                // goto LABEL_320;
            }
            if ((NativeSupport.raw(a1, v199, Pl.class)) == 0) {
                // goto LABEL_321;
            }
            // goto LABEL_208;
        }
        if (Object.class == 0) {
            // goto LABEL_204;
        }
        // goto LABEL_204;
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        if (Long.class == 0) {
            // goto LABEL_204;
        }
        v43 = env;
        if (Long.valueOf == 0) {
            v202 = NativeSupport.raw(a1);
            // label LABEL_206:
            v205 = env;
            if (Pl.class == 0) {
                // goto LABEL_261;
            }
            if ((NativeSupport.raw(a1, v202, Pl.class)) == 0) {
                // goto LABEL_262;
            }
            // goto LABEL_208;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_198;
        }
        v44 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] rv.a ^ 0x79A0DED78513[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_198;
        }
        // label LABEL_204:
        v202 = NativeSupport.exceptionOccurred();
        // goto LABEL_206;
        if (self.X == 0) {
            v198 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_204;
            // label LABEL_205:
            v202 = NativeSupport.raw(a1);
            // goto LABEL_206;
        }
        self.X.method(rv.a ^ 0x79A0DED78513, rv.a ^ 0x79A0DED78513, 0, v44);
        if (NativeSupport.hasException()) {
            // goto LABEL_198;
        }
        if (v20 == 0) {
            return;
        }
        if (self == 0) {
            v303 = env;
            if (NullPointerException.class == 0) {
                v301 = NativeSupport.raw(a1);
                // goto LABEL_306;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_300:
                v199 = NativeSupport.exceptionOccurred();
                v305 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_321;
                }
                if ((NativeSupport.raw(a1, v199, Pl.class)) == 0) {
                    if ((v199 instanceof Pl) != 0) {
                        // goto LABEL_248;
                    }
                    // label LABEL_321:
                    Throw(v199);
                    return;
                }
                // goto LABEL_208;
            }
        }
        v301 = NativeSupport.exceptionOccurred();
        // label LABEL_306:
        v308 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_311;
        }
        if ((NativeSupport.raw(a1, v301, Pl.class)) == 0) {
            if ((v301 instanceof Pl) != 0) {
                // goto LABEL_248;
            }
            // goto LABEL_262;
        }
        // label LABEL_208:
        if (((int)(NativeSupport.raw(20409, v369))) != 0) {
            // goto LABEL_209;
        }
        if (Object.class == 0) {
            // goto LABEL_225;
        }
        if (lookup == 0) {
            // goto LABEL_225;
        }
        v220 = Object.lookup();
        // goto LABEL_225;
        v49 = env;
        if (Class.class == 0) {
            // goto LABEL_245;
        }
        v223 = NativeSupport.raw(a1, 3, Class.class, 0);
        v49 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_245;
        }
        NativeSupport.raw(a1, v223, 0, MethodHandles.Lookup.class);
        v49 = env;
        if (String.class == 0) {
            // goto LABEL_245;
        }
        NativeSupport.raw(a1, v223, 1, String.class);
        v49 = env;
        if (MethodType.class == 0) {
            // goto LABEL_245;
        }
        NativeSupport.raw(a1, v223, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_225;
        }
        v230 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        // goto LABEL_225;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_225;
        }
        v232 = env;
        if (self.findStatic == 0) {
            v221 = NativeSupport.raw(a1);
            // goto LABEL_246;
        }
        v363 = NativeSupport.raw(a1, "a");
        v220.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v238 = env;
        v239 = NativeSupport.raw(a1, 3, Class.class, 0, v363, v230, MethodHandles.Lookup.class, v369);
        v238 = env;
        NativeSupport.raw(a1, v239, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_244;
        }
        v244 = env;
        if (Long.TYPE == 0) {
            v250 = NativeSupport.raw(a1);
            // goto LABEL_331;
        }
        v246 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v239[1] = v246;
        v239[2] = Long.TYPE;
        // label LABEL_244:
        // label LABEL_331:
        if ((v250 instanceof Pl) == 0) {
            v264 = env;
            // goto LABEL_263;
        }
        // goto LABEL_249;
        v238 = env;
        v314 = NativeSupport.raw(a1, 3, Object.class, 0, v239);
        v314[0] = v220;
        v314[1] = "\u00fb";
        v314[2] = v249;
        v369 = InternalUtil.invokeMethodHandle();
        v369 = InternalUtil.spreadOf();
        v320 = NewGlobalRef(v369);
        v369 = sub_46EF4360ED20(a1, 20409, v320);
        // label LABEL_209:
        v49 = env;
        v207 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
        v207[0] = v250;
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_225;
        }
        v213 = Long.valueOf();
        v207[1] = v213;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v214 = Long.valueOf();
        v207[2] = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_225;
        }
        v218 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (v218 != 0) {
            Throw();
            // goto LABEL_225;
        }
        // goto LABEL_295;
        // goto LABEL_245;
        // goto LABEL_244;
        v250 = NativeSupport.raw(a1);
        // goto LABEL_331;
        NativeSupport.exceptionOccurred();
        // label LABEL_311:
        // goto LABEL_262;
        v370 = NativeSupport.getField(v218, v46);
        if (NativeSupport.hasException()) {
            // goto LABEL_300;
        }
        if (v370 == 0) {
            // goto LABEL_128;
        }
        if (self == 0) {
            v67 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
        }
        if (rv.class == 0) {
            // goto LABEL_225;
        }
        if (self.W == 0) {
            // goto LABEL_225;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (((int)(NativeSupport.raw(20412, v369))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_316;
            }
            if (lookup == 0) {
                // goto LABEL_316;
            }
            v325 = Object.lookup();
            // goto LABEL_316;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_369;
            }
            v327 = NativeSupport.raw(a1, 3, Class.class, 0);
            v86 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, v327, 0, MethodHandles.Lookup.class);
            v86 = env;
            if (String.class == 0) {
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, v327, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, v327, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_316;
            }
            v333 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            // goto LABEL_316;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_316;
            }
            v82 = env;
            if (self.findStatic == 0) {
                // goto LABEL_367;
            }
            v366 = NativeSupport.raw(a1, "a");
            v372 = v325.findStatic();
            // goto LABEL_316;
            v86 = env;
            if (Class.class == 0) {
                // goto LABEL_369;
            }
            v338 = NativeSupport.raw(a1, 4, Class.class, 0, v366, v333, MethodHandles.Lookup.class, v369);
            v86 = env;
            if (Object.class == 0) {
                // goto LABEL_369;
            }
            NativeSupport.raw(a1, v338, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_316;
            }
            v92 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_368;
            }
            v343 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v338[1] = v343;
            if (Long.class == 0) {
                // goto LABEL_316;
            }
            v92 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_368;
            }
            v348 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v338[2] = v348;
            v338[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_316;
            }
            v351 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            v86 = env;
            if (Object.class == 0) {
                // label LABEL_369:
                v311 = NativeSupport.raw(a1);
                // label LABEL_317:
                v201 = env;
                if ((NativeSupport.raw(a1, v311, Pl.class)) != 0) {
                    // goto LABEL_248;
                }
                // goto LABEL_321;
                // label LABEL_320:
                NativeSupport.raw(a1);
                // goto LABEL_321;
            }
            v353 = NativeSupport.raw(a1, 3, Object.class, 0, v338);
            v353[0] = v325;
            v353[1] = "\u00f5";
            v353[2] = v351;
            if (InternalUtil.class == 0) {
                // goto LABEL_316;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_316;
            }
            v369 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_316;
            }
            v369 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
            v359 = NewGlobalRef(v369);
            v369 = sub_46EF4360ED20(a1, 20412, v359);
        }
        v49 = env;
        if (Object.class == 0) {
            // label LABEL_245:
            v221 = NativeSupport.raw(a1);
            // goto LABEL_246;
        }
        v50 = NativeSupport.raw(a1, 4, Object.class, 0);
        v50[0] = self.W;
        if (Boolean.class == 0) {
            // goto LABEL_225;
        }
        if (Boolean.class == 0) {
            // goto LABEL_225;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_225;
        }
        v54 = Boolean.valueOf();
        v50[1] = v54;
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_225;
        }
        v60 = Long.valueOf();
        v50[2] = v60;
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        v61 = Long.valueOf();
        v50[3] = v61;
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_225;
        }
        v65 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (self == 0) {
            v67 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_322;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_316;
            }
        }
        if (rv.class == 0) {
            // goto LABEL_225;
        }
        if (self.f == 0) {
            // goto LABEL_225;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        // goto LABEL_82;
        v67 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_322:
            v221 = NativeSupport.raw(a1);
            // label LABEL_246:
            v205 = env;
            if ((NativeSupport.raw(a1, v221, Pl.class)) != 0) {
                // label LABEL_248:
                // label LABEL_249:
                if (((int)(NativeSupport.raw(20415, v369))) == 0) {
                    v267 = Object.lookup();
                    return;
                    v269 = new Class[3];
                    v269[0] = MethodHandles.Lookup.class;
                    v269[1] = String.class;
                    v269[2] = MethodType.class;
                    v276 = MethodType.methodType();
                    return;
                    v267.findStatic();
                    return;
                    v281 = new Class[3];
                    v281[0] = Object.class;
                    v281[1] = Long.TYPE;
                    v281[2] = Long.TYPE;
                    v290 = MethodType.methodType();
                    v292 = new Object[3];
                    v292[0] = v267;
                    v292[1] = "\u00fb";
                    v292[2] = v290;
                    v369 = InternalUtil.invokeMethodHandle();
                    v369 = InternalUtil.spreadOf();
                    v298 = NewGlobalRef(v369);
                    v369 = sub_46EF4360ED20(a1, 20415, v298);
                }
                v253 = new Object[3];
                v253[0] = v221;
                v258 = Long.valueOf();
                v253[1] = v258;
                v259 = Long.valueOf();
                v253[2] = v259;
                v263 = InternalUtil.invokeSpread();
                if (v263 == 0) {
                    // label LABEL_293:
                    return;
                }
                v264 = env;
                // label LABEL_263:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_262:
            v264 = env;
            // goto LABEL_263;
            // label LABEL_261:
            NativeSupport.raw(a1);
            // goto LABEL_262;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        // label LABEL_82:
        if (self.W == 0) {
            // goto LABEL_225;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (((int)(NativeSupport.raw(20414, v369))) != 0) {
            // goto LABEL_113;
        }
        if (Object.class == 0) {
            // goto LABEL_225;
        }
        if (lookup == 0) {
            // goto LABEL_225;
        }
        v72 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        // goto LABEL_225;
        v49 = env;
        if (Class.class == 0) {
            // goto LABEL_245;
        }
        v74 = NativeSupport.raw(a1, 3, Class.class, 0);
        v49 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_245;
        }
        NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
        v49 = env;
        if (String.class == 0) {
            // goto LABEL_245;
        }
        NativeSupport.raw(a1, v74, 1, String.class);
        v49 = env;
        if (MethodType.class == 0) {
            // goto LABEL_245;
        }
        NativeSupport.raw(a1, v74, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // label LABEL_225:
            v221 = NativeSupport.exceptionOccurred();
            // goto LABEL_246;
        }
        v80 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // label LABEL_316:
            v311 = NativeSupport.exceptionOccurred();
            // goto LABEL_317;
        }
        // goto LABEL_225;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_316;
        }
        v82 = env;
        if (self.findStatic == 0) {
            // label LABEL_367:
            v311 = NativeSupport.raw(a1);
            // goto LABEL_317;
        }
        v361 = NativeSupport.raw(a1, "a");
        v372 = v72.findStatic();
        // goto LABEL_316;
        v86 = env;
        if (Class.class == 0) {
            // goto LABEL_369;
        }
        v87 = NativeSupport.raw(a1, 3, Class.class, 0, v361, v80, MethodHandles.Lookup.class);
        v86 = env;
        if (Object.class == 0) {
            // goto LABEL_369;
        }
        NativeSupport.raw(a1, v87, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_316;
        }
        v92 = env;
        if (Long.TYPE == 0) {
            // label LABEL_368:
            v311 = NativeSupport.raw(a1);
            // goto LABEL_317;
        }
        v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v87[1] = v94;
        v87[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_316;
        }
        v97 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        v86 = env;
        if (Object.class == 0) {
            // goto LABEL_369;
        }
        v99 = NativeSupport.raw(a1, 3, Object.class, 0, v87);
        v99[0] = v72;
        v99[1] = "\u00f5";
        v99[2] = v97;
        if (InternalUtil.class == 0) {
            // goto LABEL_316;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_316;
        }
        v369 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_316;
        }
        v369 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_316;
        }
        v105 = NewGlobalRef(v369);
        v369 = sub_46EF4360ED20(a1, 20414, v105);
        // label LABEL_113:
        v49 = env;
        if (Object.class == 0) {
            // goto LABEL_245;
        }
        v107 = NativeSupport.raw(a1, 3, Object.class, 0);
        v107[0] = 0xAE893A7B50A39A98.W;
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.class == 0) {
            // goto LABEL_225;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_225;
        }
        v113 = Long.valueOf();
        v107[1] = v113;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        v114 = Long.valueOf();
        v107[2] = v114;
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_225;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_225;
        }
        v118 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        if (SW.class == 0) {
            // goto LABEL_225;
        }
        if (self.t == 0) {
            // goto LABEL_225;
        }
        if (v263 == 0) {
            // label LABEL_295:
            v67 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_225;
            // goto LABEL_322;
        }
        v263.t(v118);
        if (NativeSupport.hasException()) {
            // goto LABEL_225;
        }
        // label LABEL_128:
        if (self.j != 0) {
            self.j.run();
            return;
        }
        // goto LABEL_293;
    }

    // native EA: 0x46ef3ff81cf0  (()V)
    // lift confidence: low
    public void s() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v40;
            long v41;
            long v45;
            long v51;
            long v52;
            long v57;
            long v58;
            long v60;
            long v62;
            long v69;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v92;
            long v94;
            long v95;
            long v96;
            long v98;
            long v103;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v118;
            byte v119;
            long v121;
            long v123;
            long v124;
            long v131;
            long v133;
            long v139;
            long v141;
            long v147;
            long v151;
            long v153;
            long v159;
            long v161;
            long v164;
            long v168;
            long v170;
            long v176;
            long v177;
            long v182;
            long v184;
            long v187;
            long v188;
            long v190;
            long v192;
            long v197;
            long v198;
            long v202;
            long v204;
            long v206;
            long v213;
            long v218;
            long v227;
            long v229;
            long v235;
            long v238;
            long v240;
            long v243;
            long v248;
            long v249;
            long v253;
            long v255;
            long v257;
            long v264;
            long v269;
            long v278;
            long v280;
            long v286;
            long v288;
            long v294;
            long v298;
            long v300;
            long v307;
            long v309;
            long v316;
            long v321;
            long v327;
            long v330;
            long v332;
            long v338;
            long v345;
            long v346;
            long v350;
            long v356;
            long v357;
            long v361;
            long v365;
            long v371;
            long v372;
            long v376;
            int v378;
            long v387;
            long v388;
            long v393;
            long v395;
            long v396;
            long v403;
            long v405;
            long v409;
            long v414;
            long v415;
            long v419;
            long v423;
            long v425;
            long v431;
            long v433;
            long v436;
            long v438;
            long v445;
            long v447;
            long v451;
            long v457;
            long v460;
            long v462;
            long v468;
            long v473;
            long v475;
            long v480;
            long v481;
            long v485;
            long v487;
            long v489;
            long v496;
            long v501;
            long v510;
            long v512;
            long v518;
            long v521;
            long v526;
            long v528;
            long v533;
            long v534;
            long v535;
            long v536;
            long v537;

        v8 = rv.a ^ 0x7309D72D2733;
        v535.m256i_i64[1] = 0x4D931666A711;
        v535.m256i_i64[0] = v8;
        if (((int)(NativeSupport.raw(20411, v533))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v69 = MethodType.methodType();
            v537 = v60.findStatic();
            return;
            v74 = new Class[2];
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v60;
            v85[1] = "\u00fb";
            v85[2] = v83;
            v533 = InternalUtil.invokeMethodHandle();
            v533 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 20411, v91);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v535.m256i_i64[0] = v20;
        if (v20 == 0) {
            // goto LABEL_316;
        }
        if (self == 0) {
            v94 = env;
            if (NullPointerException.class == 0) {
                v92 = NativeSupport.raw(a1);
                // goto LABEL_90;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
        }
        if (rv.class == 0) {
            // goto LABEL_81;
        }
        if (self.n == 0) {
            // goto LABEL_81;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_84:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_85;
        }
        v535.m256i_i64[0] = 0xBDCB401FD699B882;
        v535.m256i_i64[1] = v8;
        if (((int)(NativeSupport.raw(20413, v533))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_84;
            }
            if (lookup == 0) {
                // goto LABEL_84;
            }
            v121 = Object.lookup();
            // goto LABEL_84;
            v123 = env;
            v124 = NativeSupport.raw(a1, 3, Class.class, 0);
            v123 = env;
            NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
            v123 = env;
            NativeSupport.raw(a1, v124, 1, String.class);
            v123 = env;
            NativeSupport.raw(a1, v124, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_84;
            }
            v131 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            // goto LABEL_84;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_84;
            }
            v133 = env;
            if (self.findStatic == 0) {
                v95 = NativeSupport.raw(a1);
                // goto LABEL_85;
            }
            NativeSupport.raw(a1, "a");
            v121.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (Boolean.class == 0) {
                // goto LABEL_84;
            }
            v139 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_216:
                v95 = NativeSupport.raw(a1);
                // label LABEL_85:
                v98 = env;
                if ((NativeSupport.raw(a1, v95, Pl.class)) == 0) {
                    if ((v95 instanceof Pl) == 0) {
                        // goto LABEL_486;
                    }
                    // goto LABEL_165;
                }
                // label LABEL_92:
                v535.m256i_i64[0] = 0xBDCC59309F4189DD;
                v535.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(20432, v533))) != 0) {
                    // goto LABEL_93;
                }
                // label LABEL_111:
                v118 = NativeSupport.exceptionOccurred();
                // label LABEL_162:
                v190 = env;
                if (Pl.class == 0) {
                    // goto LABEL_385;
                }
                v119 = NativeSupport.raw(a1, v118, Pl.class);
                // goto LABEL_164;
                v103 = env;
                if (Class.class == 0) {
                    // goto LABEL_161;
                }
                v161 = NativeSupport.raw(a1, 3, Class.class, 0);
                v103 = env;
                // label LABEL_161:
                v118 = NativeSupport.raw(a1);
                // goto LABEL_162;
                NativeSupport.raw(a1, v161, 2, v164);
                if (methodType == 0) {
                    // goto LABEL_111;
                }
                v168 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                // goto LABEL_111;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_111;
                }
                v170 = env;
                if (self.findStatic == 0) {
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_162;
                }
                v521 = NativeSupport.raw(a1, "a");
                v117.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_111;
                }
                v176 = env;
                v177 = NativeSupport.raw(a1, 3, Class.class, 0, v521, v168, MethodHandles.Lookup.class);
                v176 = env;
                NativeSupport.raw(a1, v177, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_160;
                }
                v182 = env;
                if (Long.TYPE == 0) {
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_270;
                }
                v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v177[1] = v184;
                v177[2] = Long.TYPE;
                // label LABEL_160:
                // label LABEL_270:
                if ((v188 instanceof Pl) == 0) {
                    Throw(v188);
                    return;
                }
                // goto LABEL_166;
                v176 = env;
                v288 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
                v288[0] = v117;
                v288[1] = "\u00fb";
                v288[2] = v187;
                v533 = InternalUtil.invokeMethodHandle();
                v533 = InternalUtil.spreadOf();
                v294 = NewGlobalRef(v533);
                v533 = sub_46EF4360ED20(a1, 20432, v294);
                // label LABEL_93:
                v103 = env;
                v104 = NativeSupport.raw(a1, 3, Object.class, 0);
                v104[0] = v188;
                v110 = Long.valueOf();
                v104[1] = v110;
                v111 = Long.valueOf();
                v104[2] = v111;
                v115 = InternalUtil.invokeSpread();
                if (v115 != 0) {
                    Throw();
                } else {
                    v238 = env;
                    if (NullPointerException.class == 0) {
                        v118 = NativeSupport.raw(a1);
                        // goto LABEL_162;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_111;
                // goto LABEL_161;
                // goto LABEL_160;
                v188 = NativeSupport.raw(a1);
                // goto LABEL_270;
                v96 = NativeSupport.exceptionOccurred();
                // label LABEL_107:
                // goto LABEL_486;
                // goto LABEL_106;
            }
            v537 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v123 = env;
            v141 = NativeSupport.raw(a1, 3, Class.class, 0);
            v123 = env;
            NativeSupport.raw(a1, v141, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            v139 = env;
            v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v141[1] = v147;
            v141[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_84;
            }
            v151 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v123 = env;
            v153 = NativeSupport.raw(a1, 3, Object.class, 0, v141, v131);
            v153[0] = v121;
            v153[1] = "\u00f5";
            v153[2] = v151;
            if (InternalUtil.class == 0) {
                // goto LABEL_84;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_84;
            }
            v533 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_84;
            }
            v533 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v159 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 20413, v159);
            // goto LABEL_21;
            // goto LABEL_207;
            // goto LABEL_216;
            // label LABEL_207:
            v95 = NativeSupport.raw(a1);
            // goto LABEL_85;
        }
        // label LABEL_21:
        v24 = env;
        if (Object.class == 0) {
            v92 = NativeSupport.raw(a1);
            // label LABEL_90:
            v98 = env;
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                v119 = v92 instanceof Pl;
                // label LABEL_164:
                if (v119 == 0) {
                    // goto LABEL_486;
                }
                // label LABEL_165:
                // label LABEL_166:
                v535.m256i_i64[0] = 0xBDCC59309F4189DD;
                v535.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(20433, v533))) == 0) {
                    v204 = Object.lookup();
                    return;
                    v206 = new Class[3];
                    v206[0] = MethodHandles.Lookup.class;
                    v206[1] = String.class;
                    v206[2] = MethodType.class;
                    v213 = MethodType.methodType();
                    return;
                    v204.findStatic();
                    return;
                    v218 = new Class[3];
                    v218[0] = Object.class;
                    v218[1] = Long.TYPE;
                    v218[2] = Long.TYPE;
                    v227 = MethodType.methodType();
                    v229 = new Object[3];
                    v229[0] = v204;
                    v229[1] = "\u00fb";
                    v229[2] = v227;
                    v533 = InternalUtil.invokeMethodHandle();
                    v533 = InternalUtil.spreadOf();
                    v235 = NewGlobalRef(v533);
                    v533 = sub_46EF4360ED20(a1, 20433, v235);
                }
                v192 = new Object[3];
                v192[0] = v92;
                v197 = Long.valueOf();
                v192[1] = v197;
                v198 = Long.valueOf();
                v192[2] = v198;
                v202 = InternalUtil.invokeSpread();
                // goto LABEL_176;
            }
            // goto LABEL_92;
            // label LABEL_106:
            NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = v202;
        if (Long.class == 0) {
            // goto LABEL_81;
        }
        if (Long.class == 0) {
            // goto LABEL_81;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_81;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_81;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_81;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_81;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        // label LABEL_81:
        v92 = NativeSupport.exceptionOccurred();
        // goto LABEL_90;
        v534 = (int)(v36.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (((int)v534) == 0) {
            return;
        }
        if (self == 0) {
            v240 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_467;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_219:
                v58 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
        }
        if (rv.class == 0) {
            // goto LABEL_219;
        }
        if (self.Y == 0) {
            // goto LABEL_219;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        v535.m256i_i32[0] = 1;
        v535.m256i_i64[1] = 0xBDCD857A42654893;
        v535.m256i_i64[2] = v8;
        if (((int)(NativeSupport.raw(20434, v533))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_219;
            }
            if (lookup == 0) {
                // goto LABEL_219;
            }
            v298 = Object.lookup();
            // goto LABEL_219;
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v300 = NativeSupport.raw(a1, 3, Class.class, 0);
            v40 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v300, 0, MethodHandles.Lookup.class);
            v40 = env;
            if (String.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v300, 1, String.class);
            v40 = env;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v300, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_219;
            }
            v307 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            // goto LABEL_219;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_219;
            }
            v309 = env;
            if (self.findStatic == 0) {
                v58 = NativeSupport.raw(a1);
                // goto LABEL_220;
            }
            NativeSupport.raw(a1, "a");
            v298.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (Void.class == 0) {
                // goto LABEL_219;
            }
            v240 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_467;
            }
            v537 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v40 = env;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v316 = NativeSupport.raw(a1, 4, Class.class, 0);
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_304;
            }
            NativeSupport.raw(a1, v316, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_219;
            }
            v240 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_467;
            }
            v321 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v316[1] = v321;
            if (Long.class == 0) {
                // goto LABEL_219;
            }
            v240 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_467;
            }
            v327 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v316[2] = v327;
            v316[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_219;
            }
            v330 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            v40 = env;
            if (Object.class == 0) {
                // label LABEL_304:
                v58 = NativeSupport.raw(a1);
                // goto LABEL_220;
            }
            v332 = NativeSupport.raw(a1, 3, Object.class, 0, v316, v307);
            v332[0] = v298;
            v332[1] = "\u00f5";
            v332[2] = v330;
            if (InternalUtil.class == 0) {
                // goto LABEL_219;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_219;
            }
            v533 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_219;
            }
            v533 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_219;
            }
            v338 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 20434, v338);
        }
        v40 = env;
        if (Object.class == 0) {
            // goto LABEL_304;
        }
        v41 = NativeSupport.raw(a1, 4, Object.class, 0);
        v41[0] = self.Y;
        if (Boolean.class == 0) {
            // goto LABEL_219;
        }
        if (Boolean.class == 0) {
            // goto LABEL_219;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_219;
        }
        v45 = Boolean.valueOf();
        v41[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        if (Long.class == 0) {
            // goto LABEL_219;
        }
        if (Long.class == 0) {
            // goto LABEL_219;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_219;
        }
        v51 = Long.valueOf();
        v41[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        v52 = Long.valueOf();
        v41[3] = v52;
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_219;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_219;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_219;
        }
        InternalUtil.invokeSpread();
        v57 = env;
        if (NativeSupport.hasException()) {
            v58 = NativeSupport.raw(a1);
            // goto LABEL_220;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_219;
        }
        // goto LABEL_308;
        v240 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_467:
            v58 = NativeSupport.raw(a1);
            // label LABEL_220:
            v190 = env;
            if ((NativeSupport.raw(a1, v58, Pl.class)) != 0) {
                v535.m256i_i64[0] = 0xBDCC59309F4189DD;
                v535.m256i_i64[1] = v8;
                if (((int)(NativeSupport.raw(20435, v533))) == 0) {
                    v255 = Object.lookup();
                    return;
                    v257 = new Class[3];
                    v257[0] = MethodHandles.Lookup.class;
                    v257[1] = String.class;
                    v257[2] = MethodType.class;
                    v264 = MethodType.methodType();
                    return;
                    v255.findStatic();
                    return;
                    v269 = new Class[3];
                    v269[0] = Object.class;
                    v269[1] = Long.TYPE;
                    v269[2] = Long.TYPE;
                    v278 = MethodType.methodType();
                    v280 = new Object[3];
                    v280[0] = v255;
                    v280[1] = "\u00fb";
                    v280[2] = v278;
                    v533 = InternalUtil.invokeMethodHandle();
                    v533 = InternalUtil.spreadOf();
                    v286 = NewGlobalRef(v533);
                    v533 = sub_46EF4360ED20(a1, 20435, v286);
                }
                v243 = new Object[3];
                v243[0] = v58;
                v248 = Long.valueOf();
                v243[1] = v248;
                v249 = Long.valueOf();
                v243[2] = v249;
                v253 = InternalUtil.invokeSpread();
                // label LABEL_176:
                if (v253 != 0) {
                    // goto LABEL_177;
                }
                // label LABEL_516:
                return;
            }
            // goto LABEL_486;
            // label LABEL_385:
            NativeSupport.raw(a1);
            // goto LABEL_486;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        // label LABEL_308:
        if (rv.class == 0) {
            // goto LABEL_219;
        }
        if (self.f == 0) {
            // goto LABEL_219;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        if (SW.class == 0) {
            // goto LABEL_219;
        }
        if (self.r == 0) {
            // goto LABEL_219;
        }
        if (v253.f == 0) {
            v240 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_219;
            // goto LABEL_467;
        }
        v253.f.r();
        if (NativeSupport.hasException()) {
            // goto LABEL_219;
        }
        // label LABEL_316:
        if (self == 0) {
            v387 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_381;
            }
        }
        if (rv.class == 0) {
            // goto LABEL_427;
        }
        if (self.W == 0) {
            // goto LABEL_427;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        if (self.W == 0) {
            // goto LABEL_371;
        }
        if (self == 0) {
            v387 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_381;
            }
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        v535.m256i_i32[0] = 1;
        v535.m256i_i64[1] = 0xBDCC80D2D506C4C4;
        v535.m256i_i64[2] = v8;
        if (((int)(NativeSupport.raw(20436, v533))) != 0) {
            // goto LABEL_324;
        }
        if (Object.class == 0) {
            // goto LABEL_381;
        }
        if (lookup == 0) {
            // goto LABEL_381;
        }
        v393 = Object.lookup();
        // goto LABEL_381;
        v395 = env;
        if (Class.class == 0) {
            // goto LABEL_423;
        }
        v396 = NativeSupport.raw(a1, 3, Class.class, 0);
        v395 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_423;
        }
        NativeSupport.raw(a1, v396, 0, MethodHandles.Lookup.class);
        v395 = env;
        if (String.class == 0) {
            // goto LABEL_423;
        }
        NativeSupport.raw(a1, v396, 1, String.class);
        v395 = env;
        if (MethodType.class == 0) {
            // goto LABEL_423;
        }
        NativeSupport.raw(a1, v396, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_381;
        }
        v403 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        // goto LABEL_381;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_381;
        }
        v405 = env;
        if (self.findStatic == 0) {
            v388 = NativeSupport.raw(a1);
            // goto LABEL_382;
        }
        v526 = NativeSupport.raw(a1, "a");
        v393.findStatic();
        // goto LABEL_381;
        v395 = env;
        if (Class.class == 0) {
            // goto LABEL_423;
        }
        v409 = NativeSupport.raw(a1, 4, Class.class, 0, v526, v403, MethodHandles.Lookup.class, v533);
        v395 = env;
        if (Object.class == 0) {
            // goto LABEL_423;
        }
        NativeSupport.raw(a1, v409, 0, Object.class);
        if (Boolean.class == 0) {
            // goto LABEL_381;
        }
        v414 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_428:
            v388 = NativeSupport.raw(a1);
            // goto LABEL_382;
        }
        v415 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v409[1] = v415;
        if (Long.class == 0) {
            // label LABEL_381:
            v388 = NativeSupport.exceptionOccurred();
            // label LABEL_382:
            v190 = env;
            if (Pl.class == 0) {
                // goto LABEL_385;
            }
            if ((NativeSupport.raw(a1, v388, Pl.class)) == 0) {
                // goto LABEL_486;
            }
            // goto LABEL_473;
        }
        v414 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_428;
        }
        v419 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v409[2] = v419;
        v409[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_381;
        }
        v423 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        v395 = env;
        if (Object.class == 0) {
            // label LABEL_423:
            v388 = NativeSupport.raw(a1);
            // goto LABEL_382;
        }
        v425 = NativeSupport.raw(a1, 3, Object.class, 0, v409);
        v425[0] = v393;
        v425[1] = "\u00f5";
        v425[2] = v423;
        if (InternalUtil.class == 0) {
            // goto LABEL_381;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_381;
        }
        v533 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_381;
        }
        v533 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        v431 = NewGlobalRef(v533);
        v533 = sub_46EF4360ED20(a1, 20436, v431);
        // label LABEL_324:
        v345 = env;
        if (Object.class == 0) {
            // goto LABEL_460;
        }
        v346 = NativeSupport.raw(a1, 4, Object.class, 0);
        v346[0] = self.W;
        if (Boolean.class == 0) {
            // goto LABEL_427;
        }
        if (Boolean.class == 0) {
            // goto LABEL_427;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_427;
        }
        v350 = Boolean.valueOf();
        v346[1] = v350;
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_427;
        }
        v356 = Long.valueOf();
        v346[2] = v356;
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        v357 = Long.valueOf();
        v346[3] = v357;
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_427;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_427;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_427;
        }
        v361 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_381;
        }
        if (self == 0) {
            v387 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
        }
        if (rv.class == 0) {
            // goto LABEL_427;
        }
        if (self.X == 0) {
            // goto LABEL_427;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v535.m256i_i64[0] = self;
        // goto LABEL_344;
        v387 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_470:
            v433 = NativeSupport.raw(a1);
            // label LABEL_471:
            v473 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_486;
            }
            if ((NativeSupport.raw(a1, v433, Pl.class)) == 0) {
                // label LABEL_486:
                Throw(v433);
                return;
            }
            // label LABEL_473:
            v535.m256i_i64[0] = 0xBDCC59309F4189DD;
            v535.m256i_i64[1] = v8;
            if (((int)(NativeSupport.raw(20438, v533))) == 0) {
                v487 = Object.lookup();
                return;
                v489 = new Class[3];
                v489[0] = MethodHandles.Lookup.class;
                v489[1] = String.class;
                v489[2] = MethodType.class;
                v496 = MethodType.methodType();
                return;
                v487.findStatic();
                return;
                v501 = new Class[3];
                v501[0] = Object.class;
                v501[1] = Long.TYPE;
                v501[2] = Long.TYPE;
                v510 = MethodType.methodType();
                v512 = new Object[3];
                v512[0] = v487;
                v512[1] = "\u00fb";
                v512[2] = v510;
                v533 = InternalUtil.invokeMethodHandle();
                v533 = InternalUtil.spreadOf();
                v518 = NewGlobalRef(v533);
                v533 = sub_46EF4360ED20(a1, 20438, v518);
            }
            v475 = new Object[3];
            v475[0] = v433;
            v480 = Long.valueOf();
            v475[1] = v480;
            v481 = Long.valueOf();
            v475[2] = v481;
            v485 = InternalUtil.invokeSpread();
            if (v485 != 0) {
                // label LABEL_177:
                Throw();
                return;
            }
            // goto LABEL_515;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        // label LABEL_344:
        if (self.W == 0) {
            // goto LABEL_427;
        }
        v535.m256i_i64[0] = v535.m256i_i64[0].W;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v535.m256i_i64[1] = 0xBDCB8224948083E9;
        v535.m256i_i64[2] = v8;
        if (((int)(NativeSupport.raw(20437, v533))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_427;
            }
            if (lookup == 0) {
                // goto LABEL_427;
            }
            v436 = Object.lookup();
            // goto LABEL_427;
            v345 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v438 = NativeSupport.raw(a1, 3, Class.class, 0);
            v345 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v438, 0, MethodHandles.Lookup.class);
            v345 = env;
            if (String.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v438, 1, String.class);
            v345 = env;
            if (MethodType.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v438, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_427;
            }
            v445 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            // goto LABEL_427;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_427;
            }
            v447 = env;
            if (self.findStatic == 0) {
                v433 = NativeSupport.raw(a1);
                // goto LABEL_471;
            }
            v528 = NativeSupport.raw(a1, "a");
            v537 = v436.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            if (od.class == 0) {
                // goto LABEL_427;
            }
            v345 = env;
            if (Class.class == 0) {
                // goto LABEL_460;
            }
            v451 = NativeSupport.raw(a1, 3, Class.class, 0, v528, v445, MethodHandles.Lookup.class);
            v345 = env;
            if (Object.class == 0) {
                // goto LABEL_460;
            }
            NativeSupport.raw(a1, v451, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_427;
            }
            v387 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_470;
            }
            v457 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v451[1] = v457;
            v451[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_427;
            }
            v460 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            v345 = env;
            if (Object.class == 0) {
                // goto LABEL_460;
            }
            v462 = NativeSupport.raw(a1, 3, Object.class, 0, v451);
            v462[0] = v436;
            v462[1] = "\u00f5";
            v462[2] = v460;
            if (InternalUtil.class == 0) {
                // goto LABEL_427;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_427;
            }
            v533 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_427;
            }
            v533 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            v468 = NewGlobalRef(v533);
            v533 = sub_46EF4360ED20(a1, 20437, v468);
        }
        v345 = env;
        if (Object.class == 0) {
            // goto LABEL_460;
        }
        v365 = NativeSupport.raw(a1, 3, Object.class, 0);
        v365[0] = v535.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_427;
        }
        v371 = Long.valueOf();
        v365[1] = v371;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v372 = Long.valueOf();
        v365[2] = v372;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_427;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_427;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_427;
        }
        v376 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v535.m256i_i64[0] = v376;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v535.m256i_i64[1] = rv.a ^ 0x3E9AC14B8022;
        *(v535.m256i_u64[1]) = *v535.m256i_i8;
        v535.m256i_i64[0] = v535.m256i_i64[2];
        v535.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_427;
        }
        v535.m256i_i64[2] = new Object[v535.m256i_u32[4]];
        if (v535.m256i_i64[2] == 0) {
            // goto LABEL_427;
        }
        v378 = *(v535.m256i_u64[1]);
        v535.m256i_i64[1] = v535.m256i_i64[2];
        v535.m256i_i64[2] = *((v378) + 1);
        v536 = 1;
        v535.m256i_i64[3] = v536;
        if ((*((v378) + 1)) == 0) {
            // goto LABEL_468;
        }
        *((v378) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        *(v535.m256i_u64[1]) = *v535.m256i_i8;
        v535.m256i_i64[0] = v535.m256i_i64[2];
        *(v535.m256i_u64[2]) = *(v535.m256i_u64[1]);
        v535.m256i_i64[1] = v535.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        if (Long.class == 0) {
            // goto LABEL_427;
        }
        v345 = env;
        if (Long.valueOf == 0) {
            // label LABEL_460:
            v433 = NativeSupport.raw(a1);
            // goto LABEL_471;
        }
        v535.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v535.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        v535.m256i_i32[6] = 0;
        v535.m256i_i64[2] = v535.m256i_i64[3];
        v535.m256i_i64[3] = v535.m256i_i64[2];
        v535.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_427;
        }
        if (y5.class == 0) {
            // goto LABEL_427;
        }
        if (self.E == 0) {
            // goto LABEL_427;
        }
        if (v485 == 0) {
            // label LABEL_468:
            v387 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_427;
            // goto LABEL_470;
        }
        v485.E(v535);
        if (NativeSupport.hasException()) {
            // label LABEL_427:
            v433 = NativeSupport.exceptionOccurred();
            // goto LABEL_471;
        }
        // label LABEL_371:
        if (self.j != 0) {
            self.j.run();
            return;
        }
        // label LABEL_515:
        // goto LABEL_516;
    }

    private void B(short arg0, short arg1, int arg2, od arg3) {
        // non-native method; body present in original jar bytecode
    }

    public static void j(String[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String[] N() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ff87f50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ff87f60  ((JJ)I)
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
        if (rv.class == 0) {
            // goto LABEL_138;
        }
        if (rv.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rv.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= rv.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (rv.c[0] != 0) {
            // goto LABEL_7;
        }
        if (rv.class == 0) {
            // goto LABEL_138;
        }
        if (rv.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (rv.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= rv.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((rv.b[0] != 0) && ((rv.b[0] instanceof String) != 0)) {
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
                    v62 = ((-47) + ((v5 >> 35) & 0x7F)) + ((((-47) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = rv.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (rv.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = rv.b[0].toCharArray();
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
                        if (rv.class == 0) {
                            break;
                        }
                        if (rv.c == 0) {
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
                        if (rv.c == 0) {
                            // goto LABEL_135;
                        }
                        rv.c[(int)v6] = v50;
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

    // native EA: 0x46ef3ff88e20  (()V)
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
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            Object[] v153 = new Object[4];
            Object[] v156 = new Object[4];
            Object[] v159 = new Object[3];
            Object[] v161 = new Object[4];
            Object[] v163 = new Object[5];
            Object[] v186 = new Object[8];
            Object[] v189 = new Object[8];
            Object[] v192 = new Object[4];
            Object[] v193 = new Object[8];
            Object[] v195 = new Object[8];
            Object[] v197 = new Object[6];
            Object[] v198 = new Object[6];
            Object[] v199 = new Object[11];

        if (((int)(NativeSupport.raw(20439, v125))) != 0) {
            if (rv.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x650028000F0054);
            v125 = v35.intern();
            v37 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(env, 20439, v37);
            if (rv.b == 0) {
                // goto LABEL_70;
            }
        }
        rv.b[0] = v125;
        if (((int)(NativeSupport.raw(20440, v124))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x1A0027004B0039);
            v124 = v39.intern();
            v41 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(env, 20440, v41);
        }
        rv.b[1] = v124;
        if (((int)(NativeSupport.raw(20441, v123))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v123 = v42.intern();
            v44 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(env, 20441, v44);
        }
        rv.b[2] = v123;
        if (((int)(NativeSupport.raw(20442, v122))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x2E001F006D0027);
            v122 = v45.intern();
            v47 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(env, 20442, v47);
        }
        rv.b[3] = v122;
        if (((int)(NativeSupport.raw(20443, v121))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x4C0023003E001C);
            v121 = v48.intern();
            v50 = NewGlobalRef(v121);
            v121 = sub_46EF4360ED20(env, 20443, v50);
        }
        rv.b[4] = v121;
        if (((int)(NativeSupport.raw(20444, v120))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x22003A004A0003);
            v120 = v51.intern();
            v53 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(env, 20444, v53);
        }
        rv.b[5] = v120;
        rv.b[6] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(20445, v119))) != 0) {
            if (rv.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(stack);
            v119 = v54.intern();
            v56 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(env, 20445, v56);
            if (rv.c == 0) {
                // goto LABEL_70;
            }
        }
        rv.c[6] = v119;
        if (((int)(NativeSupport.raw(20446, v118))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x6800350040000B);
            v118 = v57.intern();
            v59 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(env, 20446, v59);
        }
        rv.b[7] = v118;
        rv.b[8] = Void.TYPE;
        if (((int)(NativeSupport.raw(20447, v117))) != 0) {
            if (rv.c != 0) {
                // goto LABEL_45;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v117 = v60.intern();
            v62 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(env, 20447, v62);
            if (rv.c != 0) {
                // label LABEL_45:
                rv.c[8] = v117;
                if (((int)(NativeSupport.raw(20448, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v116 = v63.intern();
                    v65 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 20448, v65);
                }
                rv.b[9] = v116;
                if (((int)(NativeSupport.raw(20449, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v115 = v66.intern();
                    v68 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 20449, v68);
                }
                rv.b[10] = v115;
                if (((int)(NativeSupport.raw(20450, v114))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v114 = v69.intern();
                    v71 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 20450, v71);
                }
                rv.b[11] = v114;
                if (((int)(NativeSupport.raw(20451, v113))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v113 = v72.intern();
                    v74 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 20451, v74);
                }
                rv.b[12] = v113;
                if (((int)(NativeSupport.raw(20452, v112))) != 0) {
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
                    v112 = v75.intern();
                    v77 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 20452, v77);
                }
                rv.b[13] = v112;
                if (((int)(NativeSupport.raw(20453, v111))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v111 = v78.intern();
                    v80 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 20453, v80);
                }
                rv.b[14] = v111;
                if (((int)(NativeSupport.raw(20454, v110))) != 0) {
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
                    v81 = NativeSupport.newString(&0x20004700550047);
                    v110 = v81.intern();
                    v83 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 20454, v83);
                }
                rv.b[15] = v110;
                if (((int)(NativeSupport.raw(20455, v109))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v109 = v85.intern();
                    v87 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 20455, v87);
                }
                rv.b[16] = v109;
                if (((int)(NativeSupport.raw(20456, v108))) != 0) {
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
                    v89 = NativeSupport.newString(stack);
                    v108 = v89.intern();
                    v91 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 20456, v91);
                }
                rv.b[17] = v108;
                if (((int)(NativeSupport.raw(20457, v107))) != 0) {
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
                    v93 = NativeSupport.newString(&0x67002800670030);
                    v107 = v93.intern();
                    v95 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 20457, v95);
                }
                rv.b[18] = v107;
                if (((int)(NativeSupport.raw(20458, v106))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v106 = v97.intern();
                    v99 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 20458, v99);
                }
                rv.b[19] = v106;
                if (((int)(NativeSupport.raw(20459, v105))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v105 = v101.intern();
                    v103 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 20459, v103);
                }
                rv.b[20] = v105;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3ff8b240  ((JJ)Ljava/lang/Class;)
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

        v53 = rv.a(arg0);
        v54 = v53;
        if (rv.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= rv.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((rv.b[0] == 0) || (v15 = rv.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((rv.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (rv.class == 0) {
            // goto LABEL_41;
        }
        if (rv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (rv.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, rv.class, rv.c);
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
        if (rv.class == 0) {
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
        if (rv.class == 0) {
            // goto LABEL_41;
        }
        if (rv.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, rv.class, rv.b);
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

    // native EA: 0x46ef3ff8ba20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ff8bea0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (rv.class == 0) {
            // goto LABEL_4;
        }
        if (rv.a == 0) {
            // goto LABEL_4;
        }
        v30 = rv.a(arg0);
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
                if (rv.class == 0) {
                    // goto LABEL_4;
                }
                if (rv.b == 0) {
                    // goto LABEL_4;
                }
                v30 = rv.b(v30);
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

    // native EA: 0x46ef3ff8c280  ((JJ)Ljava/lang/reflect/Field;)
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

        if (rv.class == 0) {
            // goto LABEL_4;
        }
        if (rv.a == 0) {
            // goto LABEL_4;
        }
        v150 = rv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rv.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (rv.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= rv.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (rv.b[0] != 0) {
            v16 = rv.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (rv.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (rv.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < rv.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (rv.c[0] != 0) {
                        v150 = rv.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (rv.c[0] != 0) {
                            v150 = rv.c[0].substring(v151);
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
                            if (rv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rv.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = rv.b(v150);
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
                            if (rv.c[0] != 0) {
                                v150 = rv.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (rv.c[0] != 0) {
                                    v150 = rv.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (rv.c[0] != 0) {
                                        v150 = rv.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = rv.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (rv.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = rv.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (rv.b == 0) {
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
                                                if (rv.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                rv.b[(int)v151] = v124;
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
                                                        if (rv.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (rv.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = rv.b(v150);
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
                                            if (rv.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rv.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(20460, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 20460, v94);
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
                                                if (((int)(NativeSupport.raw(20461, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 20461, v148);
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
                                            if (rv.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = rv.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = rv.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (rv.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (rv.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = rv.b(&0x29B0333A104A8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = rv.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (rv.class == 0) {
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
        v108 = rv.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (rv.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = rv.b[0].getKey();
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

    // native EA: 0x46ef3ff8e290  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ff8ea10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (rv.class == 0) {
            // goto LABEL_4;
        }
        if (rv.a == 0) {
            // goto LABEL_4;
        }
        v37 = rv.a(arg0);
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
                if (rv.class == 0) {
                    // goto LABEL_4;
                }
                if (rv.b == 0) {
                    // goto LABEL_4;
                }
                v37 = rv.b(v37);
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

    // native EA: 0x46ef3ff8ee70  ((JJ)Ljava/lang/reflect/Method;)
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

        if (rv.class == 0) {
            // goto LABEL_4;
        }
        if (rv.a == 0) {
            // goto LABEL_4;
        }
        v315 = rv.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (rv.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (rv.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= rv.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((rv.b[0] == 0) || (v16 = rv.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = rv.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (rv.b[0] != 0) {
                v315 = rv.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (rv.class == 0) {
            // goto LABEL_4;
        }
        if (rv.b == 0) {
            // goto LABEL_4;
        }
        v315 = rv.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (rv.class == 0) {
                    // goto LABEL_4;
                }
                if (rv.b == 0) {
                    // goto LABEL_4;
                }
                v315 = rv.b(v315);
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
        if (rv.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (rv.a == 0) {
                // goto LABEL_4;
            }
            v315 = rv.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(20462, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 20462, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = rv.b(&0x29B0333A104A8);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (rv.class == 0) {
                                // goto LABEL_4;
                            }
                            if (rv.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = rv.b(v315);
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
                        if (rv.b == 0) {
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
                        if (rv.b == 0) {
                            // goto LABEL_289;
                        }
                        rv.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(20463, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 20463, v172);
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
                        if (((int)(NativeSupport.raw(20464, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 20464, v197);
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
                        if (rv.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rv.b[0].getName();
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
                        if (rv.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = rv.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(20468, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 20468, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (rv.class == 0) {
                            // goto LABEL_4;
                        }
                        if (rv.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = rv.b(&0x29B0333A104A8);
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
            if (rv.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ff92390  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 195)) > 0x37) || (, !(_bittest64(&0x80000000008001, (int)(v139 + 61))))) {
            if (((int)v139) != 98) {
                if (rv.class == 0) {
                    // goto LABEL_19;
                }
                if (rv.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (rv.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, rv.class, rv.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (rv.b == 0) {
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
                v139 = NativeSupport.raw(a1, rv.class, rv.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (rv.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, rv.class, rv.a, arg4);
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
                                    if (v139 == 251) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 245) {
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
        if (rv.class == 0) {
            // goto LABEL_19;
        }
        if (rv.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, rv.class, rv.c, arg4);
        v20 = env;
        if (rv.b == 0) {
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
        v139 = NativeSupport.raw(a1, rv.class, rv.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (rv.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, rv.class, rv.a, arg4);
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
                            case 98:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 195:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 250:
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
        if (((int)(NativeSupport.raw(20471, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 20471, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(20473, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 20473, v111);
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
        if (((int)(NativeSupport.raw(20474, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 20474, v114);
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

    // native EA: 0x46ef3ff941e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = rv.a(arg0);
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

    // native EA: 0x46ef3ff94890  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (rv.class == 0) {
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
        if (rv.class == 0) {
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
        if (((int)(NativeSupport.raw(20465, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 20465, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(20466, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 20466, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(20467, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 20467, v79);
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
            super.<init>(v86, rv.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ff95a40  (()V)
    // lift confidence: medium
    private static void _0183ed0f1566be5b56b6ed6ef52d575d() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v42;
            long v43;
            long v49;
            long v51;
            long v58;
            long v63;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v89;
            long v97;
            long v106;
            long v108;
            long v114;
            long v119;
            long v120;
            long v123;

        v120 = Object.lookup();
        if (v120 != 0) {
            v120 = v120.lookupClass();
            v120 = odd.eL(v120);
            rv.a = v120;
            v13 = rv.a ^ 0x78B2D61C92C9;
            v120 = (int)(((rv.a ^ 0x78B2D61C92C9) >> 32) >>> 32);
            v120 = 21;
            v120 = new Object[(int)v120];
            if (v120 != 0) {
                rv.b = v120;
                v120 = 21;
                v120 = new String[(int)v120];
                if (v120 != 0) {
                    rv.c = v120;
                    rv.a();
                    if (((int)(NativeSupport.raw(20469, v119))) == 0) {
                        v49 = Object.lookup();
                        return;
                        v51 = new Class[3];
                        v51[0] = MethodHandles.Lookup.class;
                        v51[1] = String.class;
                        v51[2] = MethodType.class;
                        v58 = MethodType.methodType();
                        v123 = v49.findStatic();
                        return;
                        v63 = new Class[2];
                        v63[0] = Long.TYPE;
                        v63[1] = Long.TYPE;
                        v71 = MethodType.methodType();
                        v73 = new Object[3];
                        v73[0] = v49;
                        v73[1] = "\u00fb";
                        v73[2] = v71;
                        v119 = InternalUtil.invokeMethodHandle();
                        v119 = InternalUtil.spreadOf();
                        v79 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(env, 20469, v79);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v120 = 5;
                    v120 = new String[(int)v120];
                    if (v120 != 0) {
                        if (((int)(NativeSupport.raw(20472, v119))) == 0) {
                            v81 = Object.lookup();
                            return;
                            v83 = new Class[3];
                            v83[0] = MethodHandles.Lookup.class;
                            v83[1] = String.class;
                            v83[2] = MethodType.class;
                            v89 = MethodType.methodType();
                            return;
                            v81.findStatic();
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v81;
                            v108[1] = "\u00fb";
                            v108[2] = v106;
                            v119 = InternalUtil.invokeMethodHandle();
                            v119 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v119);
                            v119 = sub_46EF4360ED20(env, 20472, v114);
                        }
                        v37 = new Object[3];
                        v37[0] = v120;
                        v42 = Long.valueOf();
                        v37[1] = v42;
                        v43 = Long.valueOf();
                        v37[2] = v43;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
