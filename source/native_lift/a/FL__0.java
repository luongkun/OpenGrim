package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/FL
public class FL {

    private static dv[] M; // [La/dv;
    private Dh g; // La/Dh;
    private Map U; // Ljava/util/Map;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public FL() {
        // non-native constructor; body in original jar
    }

    public static dv R(RX arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef389ccd90  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture X() {
            long v8;
            long v10;
            long v12;
            long v16;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v33;
            long v37;
            long v40;
            long v44;
            long v47;
            long v48;
            long v51;
            long v53;
            long v60;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v98;
            long v102;
            long v104;
            long v116;
            long v120;
            long v135;
            long v140;
            long v148;
            long v154;
            long v156;
            long v160;
            long v164;
            long v166;
            long v171;
            long v176;
            long v184;
            long v187;
            long v188;
            long v193;
            long v195;
            long v198;
            long v202;
            long v204;
            long v205;
            long v206;
            long v208;
            long v209;
            long v210;
            long v214;
            long v215;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v223;

        v8 = FL.a ^ 0x3394A7872B65;
        v215 = FL.a ^ 0x3394A7872B65;
        v10 = env;
        if (HashMap.class == 0) {
            // goto LABEL_98;
        }
        v12 = NativeSupport.raw(a1, HashMap.class);
        if (v12 == 0) {
            // goto LABEL_50;
        }
        if (self. >= init>) {
            // goto LABEL_50;
        }
        if (v12 == 0) {
            // goto LABEL_48;
        }
        super.<init>();
        if (self == 0) {
            v47 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
        }
        if (FL.class == 0) {
            // goto LABEL_50;
        }
        if (self.U == 0) {
            // goto LABEL_50;
        }
        self.U = v12;
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        v215 = FL.a ^ 0x7FB0AB44F45B;
        if (((int)(NativeSupport.raw(82921, v217))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_50;
            }
            if (lookup == 0) {
                // goto LABEL_50;
            }
            v51 = Object.lookup();
            // goto LABEL_50;
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_184;
            }
            v53 = NativeSupport.raw(a1, 3, Class.class, 0);
            v16 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v53, 0, MethodHandles.Lookup.class);
            v16 = env;
            if (String.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v53, 1, String.class);
            v16 = env;
            if (MethodType.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v53, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_50;
            }
            v60 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            // goto LABEL_50;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_50;
            }
            v10 = env;
            if (self.findStatic == 0) {
                // goto LABEL_98;
            }
            v204 = NativeSupport.raw(a1, "a");
            v221 = v51.findStatic();
            // goto LABEL_50;
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_184;
            }
            v65 = NativeSupport.raw(a1, 2, Class.class, 0, v204, v60);
            if (Long.class == 0) {
                // goto LABEL_50;
            }
            v47 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_183;
            }
            v71 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_50;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            v16 = env;
            if (Object.class == 0) {
                // goto LABEL_184;
            }
            v76 = NativeSupport.raw(a1, 3, Object.class, 0, v65);
            v76[0] = v51;
            v76[1] = "\u00cb";
            v76[2] = v74;
            if (InternalUtil.class == 0) {
                // goto LABEL_50;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_50;
            }
            v217 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_50;
            }
            v217 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            v82 = NewGlobalRef(v217);
            v217 = sub_46EF4360ED20(a1, 82921, v82);
        }
        v16 = env;
        if (Object.class == 0) {
            // goto LABEL_184;
        }
        v17 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_50;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_50;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_50;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_50;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (((int)(NativeSupport.raw(82923, v217))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_50;
            }
            if (lookup == 0) {
                // goto LABEL_50;
            }
            v221 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (Void.class == 0) {
                // goto LABEL_50;
            }
            v47 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_50;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_50;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (FL.class == 0) {
                // goto LABEL_50;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_50;
            }
            v47 = env;
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_184;
            }
            v98 = NativeSupport.raw(a1, 1, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_50;
            }
            v47 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_183;
            }
            v102 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v98[0] = v102;
            if (MethodType.class == 0) {
                // goto LABEL_50;
            }
            v104 = MethodType.methodType();
            v10 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v210 = NativeSupport.raw(a1, "F");
            v166 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (Void.class == 0) {
                // goto LABEL_50;
            }
            v47 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_184;
            }
            v171 = NativeSupport.raw(a1, 0, Class.class, 0);
            if (MethodType.class == 0) {
                // goto LABEL_50;
            }
            v220 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (CallSite.class == 0) {
                // goto LABEL_50;
            }
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_184;
            }
            v176 = NativeSupport.raw(a1, 6, Class.class, 0, v171, FL.class, v210, v104);
            v16 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v16 = env;
            if (String.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v176, 1, String.class);
            v16 = env;
            if (MethodType.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v176, 2, MethodType.class);
            v176[3] = MethodType.class;
            v16 = env;
            if (MethodHandle.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v176, 4, MethodHandle.class);
            v16 = env;
            if (MethodType.class == 0) {
                // goto LABEL_184;
            }
            NativeSupport.raw(a1, v176, 5, MethodType.class);
            v184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            // goto LABEL_50;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_50;
            }
            v10 = env;
            if (self.findStatic == 0) {
                // goto LABEL_98;
            }
            v208 = NativeSupport.raw(a1, "metafactory");
            v218 = v221.findStatic();
            // goto LABEL_50;
            v16 = env;
            if (Class.class == 0) {
                // goto LABEL_184;
            }
            v187 = NativeSupport.raw(a1, 2, Class.class, 0, v208, v184);
            v188 = env;
            NativeSupport.raw(a1, v187, 0, FL.class);
            if (Long.class == 0) {
                // goto LABEL_50;
            }
            v47 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_183;
            }
            v193 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v187[1] = v193;
            if (MethodType.class == 0) {
                // goto LABEL_50;
            }
            v195 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            v16 = env;
            if (Object.class == 0) {
                // goto LABEL_184;
            }
            v198 = NativeSupport.raw(a1, 6, Object.class, 0, v187);
            v198[0] = v221;
            v198[1] = "run";
            v198[2] = v195;
            v198[3] = v223;
            v198[4] = v166;
            v198[5] = v220;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_50;
            }
            v217 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_50;
            }
            v217 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            v202 = NewGlobalRef(v217);
            v217 = sub_46EF4360ED20(a1, 82923, v202);
        }
        v16 = env;
        if (Object.class == 0) {
            // goto LABEL_184;
        }
        v29 = NativeSupport.raw(a1, 2, Object.class, 0, v17);
        v29[0] = self;
        if (Long.class == 0) {
            // goto LABEL_50;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_50;
        }
        v33 = Long.valueOf();
        v29[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_50;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_50;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (Minecraft.class == 0) {
            // goto LABEL_50;
        }
        if (self.submit == 0) {
            // goto LABEL_50;
        }
        if (v27 == 0) {
            // goto LABEL_48;
        }
        v214 = v27.submit(v37);
        if (((int)(NativeSupport.raw(82927, v217))) != 0) {
            // label LABEL_38:
            v16 = env;
            v40 = NativeSupport.raw(a1, 1, Object.class, 0);
            v40[0] = self;
            if (InternalUtil.class == 0) {
                // goto LABEL_50;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_50;
            }
            v44 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_50;
            }
            if (CompletableFuture.class == 0) {
                // goto LABEL_50;
            }
            if (self.exceptionally == 0) {
                // goto LABEL_50;
            }
            if (v214 != 0) {
                v214 = v214.exceptionally(v44);
                return null;
                // goto LABEL_50;
            }
            // label LABEL_48:
            v47 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_50;
            // label LABEL_183:
            v48 = NativeSupport.raw(a1);
            // goto LABEL_99;
            // label LABEL_184:
            v48 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        if (Object.class == 0) {
            // goto LABEL_50;
        }
        if (lookup == 0) {
            // goto LABEL_50;
        }
        v116 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (Object.class == 0) {
            // goto LABEL_50;
        }
        v16 = env;
        if (Class.class == 0) {
            // goto LABEL_184;
        }
        v120 = NativeSupport.raw(a1, 1, Class.class, 0);
        v120[0] = Object.class;
        if (MethodType.class == 0) {
            // goto LABEL_50;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_50;
        }
        v221 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (FL.class == 0) {
            // goto LABEL_50;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_50;
        }
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_50;
        }
        if (Void.class == 0) {
            // goto LABEL_50;
        }
        v16 = env;
        if (Class.class == 0) {
            // goto LABEL_184;
        }
        v218 = NativeSupport.raw(a1, 1, Class.class, 0);
        v16 = env;
        if (Throwable.class == 0) {
            // goto LABEL_184;
        }
        NativeSupport.raw(a1, v218, 0, Throwable.class);
        if (MethodType.class == 0) {
            // goto LABEL_50;
        }
        v205 = (int)(((int)(v218 >>> 32)) >>> 32);
        v220 = MethodType.methodType();
        v10 = env;
        v209 = NativeSupport.raw(a1, "lambda$initialize$0");
        v205 = 5;
        v223 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        v16 = env;
        if (Class.class == 0) {
            // goto LABEL_184;
        }
        v135 = NativeSupport.raw(a1, 1, Class.class, 0, v205, FL.class, v209, v220);
        v135[0] = Throwable.class;
        if (MethodType.class == 0) {
            // goto LABEL_50;
        }
        v218 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (CallSite.class == 0) {
            // goto LABEL_50;
        }
        v16 = env;
        if (Class.class == 0) {
            // goto LABEL_184;
        }
        v140 = NativeSupport.raw(a1, 6, Class.class, 0, v135);
        v16 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_184;
        }
        NativeSupport.raw(a1, v140, 0, MethodHandles.Lookup.class);
        v16 = env;
        if (String.class == 0) {
            // goto LABEL_184;
        }
        NativeSupport.raw(a1, v140, 1, String.class);
        v16 = env;
        if (MethodType.class == 0) {
            // goto LABEL_184;
        }
        NativeSupport.raw(a1, v140, 2, MethodType.class);
        v140[3] = MethodType.class;
        v16 = env;
        if (MethodHandle.class == 0) {
            // goto LABEL_184;
        }
        NativeSupport.raw(a1, v140, 4, MethodHandle.class);
        v16 = env;
        if (MethodType.class == 0) {
            // goto LABEL_184;
        }
        NativeSupport.raw(a1, v140, 5, MethodType.class);
        v148 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (LambdaMetafactory.class == 0) {
            // goto LABEL_50;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_50;
        }
        v10 = env;
        v206 = NativeSupport.raw(a1, "metafactory");
        v219 = v116.findStatic();
        // goto LABEL_50;
        v16 = env;
        if (Class.class == 0) {
            // goto LABEL_184;
        }
        v154 = NativeSupport.raw(a1, 1, Class.class, 0, v206, v148);
        v154[0] = FL.class;
        if (MethodType.class == 0) {
            // goto LABEL_50;
        }
        v156 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        v16 = env;
        if (Object.class == 0) {
            // goto LABEL_184;
        }
        v160 = NativeSupport.raw(a1, 6, Object.class, 0, v154);
        v160[0] = v116;
        v160[1] = "apply";
        v160[2] = v156;
        v160[3] = v221;
        v160[4] = v223;
        v160[5] = v218;
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_50;
        }
        v217 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_50;
        }
        v217 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_50;
        }
        v164 = NewGlobalRef(v217);
        v217 = sub_46EF4360ED20(a1, 82927, v164);
        // goto LABEL_38;
        // label LABEL_98:
        v48 = NativeSupport.raw(a1);
        // goto LABEL_99;
        // label LABEL_50:
        v48 = NativeSupport.exceptionOccurred();
        // label LABEL_99:
        if (self != 0) {
            self.i();
            v214 = 4;
            v214 = H9.x(v214);
            v214 = CompletableFuture.failedFuture(v214);
        }
    }

    // native EA: 0x46ef389cf5f0  ((J)V)
    // lift confidence: low
    private void F(long arg0) {
            long v9;
            long v18;
            long v23;
            long v24;
            long v28;
            long v34;
            long v39;
            long v40;
            long v44;
            int v46;
            int v50;
            int v52;
            long v53;
            int v58;
            int v60;
            long v64;
            long v67;
            long v69;
            long v70;
            long v73;
            long v77;
            long v79;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v117;
            long v124;
            long v129;
            long v135;
            long v138;
            long v140;
            long v146;
            long v148;
            long v154;
            long v155;
            long v159;
            int v161;
            int v162;
            long v170;
            long v172;
            long v179;
            long v187;
            long v193;
            long v196;
            long v198;
            long v204;
            long v206;
            long v208;
            long v215;
            long v221;
            long v227;
            long v230;
            long v232;
            long v238;
            long v239;
            long v243;
            long v245;
            long v250;
            long v251;
            long v255;
            long v257;
            long v259;
            long v266;
            long v271;
            long v280;
            long v282;
            long v288;
            long v294;
            long v299;
            long v300;
            long v305;
            long v310;
            long v311;
            long v326;
            long v328;
            long v335;
            long v343;
            long v350;
            long v352;
            long v358;
            long v360;
            long v362;
            long v368;
            long v376;
            long v384;
            long v386;
            long v390;
            long v392;
            long v394;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            long v412;
            long v413;

        if (FL.class == 0) {
            // goto LABEL_4;
        }
        if (FL.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v406.m512i_i64[1] = 0x2EF334F28942;
        v409 = FL.a ^ arg0;
        v9 = (FL.a ^ arg0) ^ 0x2EF334F28942;
        v406.m512i_i64[0] = v9;
        if (Dh.class == 0) {
            // goto LABEL_4;
        }
        if (Dh.i == 0) {
            // goto LABEL_4;
        }
        v406.m512i_i64[0] = Dh.i();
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
        if (FL.class == 0) {
            // goto LABEL_4;
        }
        if (self.g == 0) {
            // goto LABEL_4;
        }
        self.g = v406.m512i_i64[0];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (c0.class == 0) {
            // goto LABEL_4;
        }
        if (c0.J == 0) {
            // goto LABEL_4;
        }
        c0.J();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v406.m512i_i64[0] = v409;
        if (((int)(NativeSupport.raw(82930, v404))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v170 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v172 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v172[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v172[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v172[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v179 = MethodType.methodType();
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
            v170.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v187 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v193 = GetStaticObjectField(Long.class);
            v187[0] = v193;
            v187[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v196 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v198 = new Object[3];
            v198[0] = v170;
            v198[1] = "F";
            v198[2] = v196;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v404 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v404 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v204 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 82930, v204);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v18 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v23 = Long.valueOf();
        v18[0] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v24 = Long.valueOf();
        v18[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v28 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v405 = (int)(v28.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v406.m512i_i32[0] = 1;
        if (c0.class == 0) {
            // goto LABEL_4;
        }
        if (c0.f == 0) {
            // goto LABEL_4;
        }
        c0.f(v406);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v406.m512i_i64[0] = 0x2B668C321B1BAA08;
        v406.m512i_i64[1] = v409;
        if (((int)(NativeSupport.raw(82931, v404))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v206 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v208 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v208[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v208[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v208[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v215 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (FL.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v408 = v206.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v221 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v227 = GetStaticObjectField(Long.class);
            v221[0] = v227;
            v221[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v230 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v232 = new Object[3];
            v232[0] = v206;
            v232[1] = "F";
            v232[2] = v230;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v404 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v404 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v238 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 82931, v238);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v34 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v39 = Long.valueOf();
        v34[0] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v40 = Long.valueOf();
        v34[1] = v40;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v44 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v406.m512i_i64[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v408 = v405;
        if (v406.m512i_i64[0] == 0) {
            // label LABEL_310:
            // label LABEL_311:
            // goto LABEL_312;
            // goto LABEL_4;
        }
        v412 = v406.m512i_i64[0].length;
        if (((int)v412) <= 0) {
            // label LABEL_277:
            v406.m512i_i64[0] = v409;
            if (((int)(NativeSupport.raw(82935, v404))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v326 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v328 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v328[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v328[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v328[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v335 = MethodType.methodType();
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
                v326.findStatic();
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
                v343 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v343[0] = Long.TYPE;
                v343[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v350 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v352 = new Object[3];
                v352[0] = v326;
                v352[1] = "F";
                v352[2] = v350;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v404 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v404 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v358 = NewGlobalRef(v404);
                v404 = sub_46EF4360ED20(a1, 82935, v358);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v294 = new Object[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v299 = Long.valueOf();
            v294[0] = v299;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v300 = Long.valueOf();
            v294[1] = v300;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_4;
            }
            v406.m512i_i64[0] = v409;
            if (((int)(NativeSupport.raw(82936, v404))) == 0) {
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
                v368 = MethodType.methodType();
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
                v408 = v360.findStatic();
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
                v376 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v376[0] = Long.TYPE;
                v376[1] = Long.TYPE;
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
                v386[1] = "F";
                v386[2] = v384;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v404 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v404 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v390 = NewGlobalRef(v404);
                v404 = sub_46EF4360ED20(a1, 82936, v390);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v305 = new Object[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v310 = Long.valueOf();
            v305[0] = v310;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v311 = Long.valueOf();
            v305[1] = v311;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Ks.class == 0) {
                // goto LABEL_4;
            }
            if (Ks.d == 0) {
                // goto LABEL_4;
            }
            Ks.d();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v406.m512i_i64[0] = v409 ^ 0x506B0C75BE43;
            v406.m512i_i32[2] = 1;
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v406.m512i_i64[1] = new Object[v406.m512i_u32[2]];
            if (v406.m512i_i64[1] == 0) {
                // goto LABEL_4;
            }
            *(v406.m512i_u64[1]) = *v406.m512i_i8;
            v406.m512i_i64[0] = v406.m512i_i64[2];
            *(v406.m512i_u64[2]) = *(v406.m512i_u64[1]);
            v406.m512i_i64[1] = v406.m512i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v406.m512i_i64[2] = Long.valueOf(v406.m512i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v406.m512i_i32[6] = 0;
            v406.m512i_i64[2] = v406.m512i_i64[3];
            v406.m512i_i64[3] = v406.m512i_i64[2];
            v406.m512i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (FL.class == 0) {
                // goto LABEL_4;
            }
            if (self.k == 0) {
                // goto LABEL_4;
            }
            self.k(v406);
            // goto LABEL_4;
            // goto LABEL_310;
        }
        v46 = -(v409 != 1);
        if (v409 <= 0) {
        }
        while (1) {
            v406.m512i_i32[0] = 0;
            if (v406.m512i_i64[0] == 0) {
                // goto LABEL_310;
            }
            v52 = v406.m512i_i64[0].length;
            if ((v406.m512i_i32[0] >= v52) || (v406.m512i_i32[0] < 0)) {
                // goto LABEL_311;
            }
            v53 = v406.m512i_i64[0][0];
            v406.m512i_i64[0] = v409;
            if (v409 > 0) {
                // goto LABEL_58;
            }
            // label LABEL_51:
            v405 = v408;
            if (((int)v408) != 0) {
                break;
            }
            if ((0 + 1) >= 0x100) {
            } else {
                v60 = 0 + 1;
            }
            v405 = 0;
            v406.m512i_i32[0] = v360;
            if (0 >= ((int)v360)) {
                // goto LABEL_277;
            }
        }
        v406.m512i_i64[0] = v409;
        if (1 < 0) {
            // goto LABEL_277;
        }
        v58 = v60 + 1;
        if (((int)(v60 + 1)) >= 0x100) {
        }
        // label LABEL_58:
        v405 = v408;
        if (FL.class == 0) {
            // goto LABEL_229;
        }
        if (FL.class == 0) {
            // goto LABEL_229;
        }
        v64 = env;
        if (FL.M == 0) {
            // goto LABEL_274;
        }
        v406.m512i_i64[0] = NativeSupport.raw(a1, FL.class, FL.M);
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v406.m512i_i64[1] = v53;
        if (RX.class == 0) {
            // goto LABEL_229;
        }
        if (self.ordinal == 0) {
            // goto LABEL_229;
        }
        if (v406.m512i_i64[1] == 0) {
            // goto LABEL_227;
        }
        v406.m512i_i32[2] = v406.m512i_i64[1].ordinal();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v406.m512i_i64[2] = self;
        v406.m512i_i64[3] = v53;
        v406.m512i_i64[4] = 0x2B61B1CA20606FC2;
        v406.m512i_i64[5] = v409;
        if (((int)(NativeSupport.raw(82932, v404))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            if (lookup == 0) {
                // goto LABEL_229;
            }
            v67 = Object.lookup();
            // goto LABEL_229;
            v69 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v70 = NativeSupport.raw(a1, 3, Class.class, 0);
            v69 = env;
            // label LABEL_226:
            v239 = NativeSupport.raw(a1);
            // goto LABEL_230;
            NativeSupport.raw(a1, v70, 2, v73);
            if (methodType == 0) {
                // goto LABEL_229;
            }
            v77 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            v79 = env;
            if (self.findStatic == 0) {
                // goto LABEL_341;
            }
            v392 = NativeSupport.raw(a1, "a");
            v413 = v67.findStatic();
            // goto LABEL_229;
            v69 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v83 = NativeSupport.raw(a1, 3, Class.class, 0, v392, v77, MethodHandles.Lookup.class);
            v69 = env;
            if (Object.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v83, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            v64 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_274;
            }
            v89 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v83[1] = v89;
            v83[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v92 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v69 = env;
            if (Object.class == 0) {
                // goto LABEL_226;
            }
            v94 = NativeSupport.raw(a1, 3, Object.class, 0, v83);
            v94[0] = v67;
            v94[1] = "\u00f2";
            v94[2] = v92;
            if (InternalUtil.class == 0) {
                // goto LABEL_229;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_229;
            }
            v404 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_229;
            }
            v404 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v100 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 82932, v100);
        }
        v69 = env;
        if (Object.class == 0) {
            // goto LABEL_226;
        }
        v102 = NativeSupport.raw(a1, 3, Object.class, 0);
        v102[0] = v406.m512i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_229;
        }
        v108 = Long.valueOf();
        v102[1] = v108;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v109 = Long.valueOf();
        v102[2] = v109;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_229;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_229;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_229;
        }
        v113 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v406.m512i_i64[3] = v113;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v406.m512i_i64[4] = v9;
        *(v406.m512i_u64[4]) = *(v406.m512i_u64[3]);
        v406.m512i_i64[3] = v406.m512i_i64[5];
        v406.m512i_i64[5] = v53;
        v406.m512i_i64[6] = 0x2B6118A992F50521;
        v406.m512i_i64[7] = v409;
        if (((int)(NativeSupport.raw(82933, v404))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            if (lookup == 0) {
                // goto LABEL_229;
            }
            v115 = Object.lookup();
            // goto LABEL_229;
            v69 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v117 = NativeSupport.raw(a1, 3, Class.class, 0);
            v69 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            v69 = env;
            if (String.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v117, 1, String.class);
            v69 = env;
            if (MethodType.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v117, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_229;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            v79 = env;
            if (self.findStatic == 0) {
                // label LABEL_341:
                v239 = NativeSupport.raw(a1);
                // goto LABEL_230;
            }
            v394 = NativeSupport.raw(a1, "a");
            v413 = v115.findStatic();
            // goto LABEL_229;
            v69 = env;
            if (Class.class == 0) {
                // goto LABEL_226;
            }
            v129 = NativeSupport.raw(a1, 3, Class.class, 0, v394, v124, MethodHandles.Lookup.class);
            v69 = env;
            if (Object.class == 0) {
                // goto LABEL_226;
            }
            NativeSupport.raw(a1, v129, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            v64 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_274;
            }
            v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v129[1] = v135;
            v129[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v69 = env;
            if (Object.class == 0) {
                // goto LABEL_226;
            }
            v140 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
            v140[0] = v115;
            v140[1] = "\u00f2";
            v140[2] = v138;
            if (InternalUtil.class == 0) {
                // goto LABEL_229;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_229;
            }
            v404 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_229;
            }
            v404 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v146 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 82933, v146);
        }
        v69 = env;
        if (Object.class == 0) {
            // goto LABEL_226;
        }
        v148 = NativeSupport.raw(a1, 3, Object.class, 0, v102);
        v148[0] = v406.m512i_i64[5];
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_229;
        }
        v154 = Long.valueOf();
        v148[1] = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v155 = Long.valueOf();
        v148[2] = v155;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_229;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_229;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_229;
        }
        v159 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v406.m512i_i64[5] = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v406.m512i_i32[12] = 3;
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        v406.m512i_i64[6] = new Object[v406.m512i_u32[12]];
        if (v406.m512i_i64[6] == 0) {
            // goto LABEL_229;
        }
        *(v406.m512i_u64[6]) = *(v406.m512i_u64[5]);
        v161 = *(v406.m512i_u64[6]);
        v406.m512i_i64[5] = v406.m512i_i64[7];
        v406.m512i_i64[6] = v406.m512i_i64[7];
        v407 = 2;
        v406.m512i_i64[7] = v407;
        if (v406.m512i_i64[5] == 0) {
            // goto LABEL_227;
        }
        *((v161) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        *(v406.m512i_u64[5]) = *(v406.m512i_u64[4]);
        v162 = *(v406.m512i_u64[5]);
        v406.m512i_i64[4] = v406.m512i_i64[6];
        v406.m512i_i64[5] = v406.m512i_i64[6];
        v406.m512i_i32[14] = 1;
        v406.m512i_i64[6] = v406.m512i_i64[7];
        v406.m512i_i64[7] = v162;
        if (v406.m512i_i64[4] == 0) {
            // goto LABEL_227;
        }
        *((v162) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        *(v406.m512i_u64[4]) = *(v406.m512i_u64[3]);
        v406.m512i_i64[3] = v406.m512i_i64[5];
        *(v406.m512i_u64[5]) = *(v406.m512i_u64[4]);
        v406.m512i_i64[4] = v406.m512i_i64[6];
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        v69 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_226;
        }
        v406.m512i_i64[5] = NativeSupport.raw(a1, Long.class, Long.valueOf, v406.m512i_u64[5]);
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v406.m512i_i32[12] = 0;
        v406.m512i_i64[5] = v406.m512i_i64[6];
        v406.m512i_i64[6] = v406.m512i_i64[5];
        v406.m512i_i64[4][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (FL.class == 0) {
            // goto LABEL_229;
        }
        if (self.H == 0) {
            // goto LABEL_229;
        }
        if (v406.m512i_i64[2] == 0) {
            // goto LABEL_227;
        }
        v406.m512i_i64[2] = v406.m512i_i64[2].H(v406.m512i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (v406.m512i_i64[0] != 0) {
            v406.m512i_i64[0][v406.m512i_u32[2]] = v406.m512i_i64[2];
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (((int)v405) != 0) {
                // goto LABEL_4;
            }
            v50 = 0 + 1;
            // goto LABEL_51;
        }
        // label LABEL_227:
        v64 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_229:
            v239 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_274:
            v239 = NativeSupport.raw(a1);
        }
        // label LABEL_230:
        v243 = env;
        if (CompletionException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        if ((NativeSupport.raw(a1, v239, CompletionException.class)) == 0) {
            // label LABEL_245:
            Throw(v239);
            // goto LABEL_4;
        }
        v406.m512i_i64[0] = 0x2B66582E66778434;
        v406.m512i_i64[1] = v409;
        if (((int)(NativeSupport.raw(82934, v404))) != 0) {
            // label LABEL_233:
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v245 = new Object[3];
            v245[0] = v239;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v250 = Long.valueOf();
            v245[1] = v250;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v251 = Long.valueOf();
            v245[2] = v251;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v255 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v255 != 0) {
                Throw();
                // goto LABEL_4;
            }
            // label LABEL_312:
        } else {
            v257 = Object.lookup();
            v259 = new Class[3];
            v259[0] = MethodHandles.Lookup.class;
            v259[1] = String.class;
            v259[2] = MethodType.class;
            v266 = MethodType.methodType();
            v257.findStatic();
            v271 = new Class[3];
            v271[0] = Object.class;
            v271[1] = Long.TYPE;
            v271[2] = Long.TYPE;
            v280 = MethodType.methodType();
            v282 = new Object[3];
            v282[0] = v257;
            v282[1] = "F";
            v282[2] = v280;
            v404 = InternalUtil.invokeMethodHandle();
            v404 = InternalUtil.spreadOf();
            v288 = NewGlobalRef(v404);
            v404 = sub_46EF4360ED20(a1, 82934, v288);
            // goto LABEL_233;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef389d4380  (([Ljava/lang/Object;)La/dv;)
    // lift confidence: low
    private dv H(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v16;
            byte v19;
            long v24;
            long v32;
            long v33;
            long v36;
            long v37;
            long v41;
            long v45;
            long v51;
            long v52;
            long v60;
            long v70;
            long v72;

        if (arg0 == 0) {
            // goto LABEL_76;
        }
        if (arg0.length <= 0) {
            // goto LABEL_77;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_78;
        }
        if (arg0[0] == 0) {
            // goto LABEL_76;
        }
        v11 = arg0[0].longValue();
        v15 = FL.a ^ v11;
        v16 = v15 ^ 0xD042E5AB979;
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_77;
        }
        v19 = arg0[2] instanceof N9;
        if (v19 == 0) {
            // label LABEL_78:
            // label LABEL_79:
            // label LABEL_80:
            return null;
        }
        if (arg0[2] == 0) {
            // goto LABEL_76;
        }
        v70 = arg0[2].toString();
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_77:
            // goto LABEL_80;
        }
        if ((arg0[1] instanceof N9) == 0) {
            // goto LABEL_79;
        }
        if (arg0[1] == 0) {
            // goto LABEL_76;
        }
        v24 = v15 ^ 0x45D6C060E5EB;
        return null;
        v32 = Map.of();
        v33 = Map.of();
        if ((Map.of()) == 0) {
            // goto LABEL_76;
        }
        v33[0] = /*value unresolved*/ null;
        if (ShaderType.VERTEX == 0) {
            // goto LABEL_76;
        }
        ShaderType.VERTEX[0] = /*value unresolved*/ null;
        v36 = arg0[1].toString();
        v37 = arg0[1].toString();
        if ((arg0[1].toString()) == 0) {
            // goto LABEL_76;
        }
        v37[0] = /*value unresolved*/ null;
        v41 = Long.valueOf(arg0[1].toString());
        arg0[1].toString()[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_76;
        }
        v70 = self.h(arg0[1].toString());
        v45 = new dv();
        if (v45 == 0) {
            return null;
        }
        if (v70 == 0) {
            // goto LABEL_76;
        }
        v51 = v70.ff();
        v52 = v70.ff();
        v72 = 3;
        if ((v70.ff()) == 0) {
            // goto LABEL_76;
        }
        v52[0] = /*value unresolved*/ null;
        if (ShaderType.FRAGMENT == 0) {
            // goto LABEL_76;
        }
        ShaderType.FRAGMENT[0] = /*value unresolved*/ null;
        if (v70 == 0) {
            // goto LABEL_76;
        }
        v70[0] = /*value unresolved*/ null;
        v60 = Long.valueOf(v24);
        v24[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_76:
            // goto LABEL_80;
        }
        if (v45 != 0) {
            super.<init>(v70, v70, self.h(v24), v16);
            return null;
        }
        // goto LABEL_76;
    }

    // native EA: 0x46ef389d51d0  (([Ljava/lang/Object;)La/s0;)
    // lift confidence: low
    private s0 h(Object[] arg0) {
            byte v8;
            long v23;
            long v26;
            long v29;
            long v34;
            long v35;
            long v39;
            long v64;
            long v66;
            long v69;
            long v74;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v111;

        v107 = 0;
        if (arg0 == 0) {
            // goto LABEL_79;
        }
        if (arg0.length <= 0) {
            // goto LABEL_80;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_82:
            // label LABEL_83:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_79;
        }
        v106 = arg0[0].longValue();
        v107 = 2;
        if (arg0 == 0) {
            // goto LABEL_79;
        }
        if ((((int)v107) >= arg0.length) || (((int)v107) < 0)) {
            // goto LABEL_80;
        }
        v106 = arg0[v107];
        if ((v106 instanceof ShaderType) == 0) {
            // goto LABEL_86;
        }
        v107 = 1;
        if (arg0 == 0) {
            // goto LABEL_79;
        }
        if ((((int)v107) >= arg0.length) || (((int)v107) < 0)) {
            // goto LABEL_80;
        }
        v106 = arg0[v107];
        if ((v106 instanceof String) == 0) {
            // label LABEL_86:
            // goto LABEL_82;
        }
        v23 = FL.a ^ v106;
        v26 = new gy();
        if (v26 == 0) {
            return null;
        }
        if (v26 == 0) {
            // goto LABEL_79;
        }
        super.<init>(v106);
        if (((int)(NativeSupport.raw(82937, v111))) == 0) {
            v64 = Object.lookup();
            return null;
            v66 = new Class[3];
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v74 = MethodType.methodType();
            v64.findStatic();
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v64;
            v94[1] = "F";
            v94[2] = v92;
            v111 = InternalUtil.invokeMethodHandle();
            v111 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v111);
            v111 = sub_46EF4360ED20(a1, 82937, v100);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v105 = (int)(v39.booleanValue());
        if (self.U == 0) {
            // goto LABEL_79;
        }
        v106 = self.U.get(v26);
        if ((v106 instanceof s0) != 0) {
            if (((int)v105) != 0) {
                return null;
            }
            if (v106 != 0) {
                return null;
            }
            v105 = c0.w(v106);
            v109 = 3;
            if ((((int)v109) < arg0.length) && (((int)v109) >= 0)) {
                v108 = arg0[v109];
                if ((v108 instanceof Map) != 0) {
                    if (self == 0) {
                    }
                    if (self.g != 0) {
                        v109 = self.g.V(v105);
                        v105 = s0.A(v106);
                        if (self.U != 0) {
                            v105 = self.U.put(v26);
                            return null;
                        }
                        // goto LABEL_79;
                        return null;
                    }
                    // label LABEL_79:
                    // goto LABEL_83;
                }
                // goto LABEL_86;
            }
            // label LABEL_80:
            // goto LABEL_83;
        }
        // goto LABEL_86;
    }

    // native EA: 0x46ef389d6670  (()V)
    // lift confidence: low
    public void i() {
            long v12;
            long v21;

        v12 = Long.valueOf(FL.a ^ 0x79F7E2BDC452);
        // [invalid target] FL.a ^ 0x79F7E2BDC452[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_28:
            return;
        }
        self.C(FL.a ^ 0x79F7E2BDC452);
        Ks.K();
        v21 = Long.valueOf(FL.a ^ 0x1AD85DDD2AE3);
        // [invalid target] FL.a ^ 0x1AD85DDD2AE3[0] = /*value unresolved*/ null;
        self.k(FL.a ^ 0x1AD85DDD2AE3);
        return;
        // goto LABEL_28;
    }

    // native EA: 0x46ef389d6bc0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void C(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            long v50;
            long v52;
            long v53;
            long v54;
            int v55;
            int v56;
            int v57;
            long v62;
            long v65;
            int v69;
            long v76;
            long v79;
            long v84;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v109;
            long v110;
            long v112;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            long v128;
            long v129;
            long v131;
            long v133;
            long v134;
            long v137;
            long v141;
            long v143;
            long v148;
            long v149;
            long v154;
            long v156;
            long v160;
            long v161;
            long v167;
            long v168;
            long v170;
            long v172;
            byte v176;
            long v183;
            long v189;
            long v190;
            long v194;
            long v197;
            long v199;
            long v206;
            long v211;
            long v214;
            long v222;
            long v224;
            long v230;
            long v232;
            long v238;
            long v241;
            long v247;
            long v248;

        if (arg0 == 0) {
            // goto LABEL_170;
        }
        if (arg0.length <= 0) {
            // goto LABEL_171;
        }
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_171;
        }
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        if (self.longValue == 0) {
            // goto LABEL_173;
        }
        if (arg0[0] == 0) {
            // label LABEL_170:
            // label LABEL_171:
            // goto LABEL_173;
        }
        v11 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (FL.class == 0) {
            // goto LABEL_173;
        }
        if (FL.a == 0) {
            // goto LABEL_173;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (((int)(NativeSupport.raw(82939, v248))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_173;
            }
            if (lookup == 0) {
                // goto LABEL_173;
            }
            v247 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            // goto LABEL_173;
            if (Class.class == 0) {
                // goto LABEL_173;
            }
            v76 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_173;
            }
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_173;
            }
            v76[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_173;
            }
            v76[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_173;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_173;
            }
            if (self.findStatic == 0) {
                // goto LABEL_173;
            }
            v247.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Boolean.class == 0) {
                // goto LABEL_173;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_173;
            }
            if (Class.class == 0) {
                // goto LABEL_173;
            }
            v91 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_173;
            }
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_173;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Object.class == 0) {
                // goto LABEL_173;
            }
            v102 = new Object[3];
            v102[0] = v247;
            v102[1] = "F";
            v102[2] = v100;
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_173;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_173;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v108 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 82939, v108);
        }
        if (Object.class == 0) {
            // goto LABEL_173;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_173;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_173;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v23 = v11 ^ FL.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_173;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_173;
        }
        v28 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (Boolean.class == 0) {
            // goto LABEL_173;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_173;
        }
        LOBYTE(Boolean.TYPE) = v28.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (FL.class == 0) {
            // goto LABEL_173;
        }
        while (1) {
            if (FL.M == 0) {
                // goto LABEL_173;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (FL.M == 0) {
                // goto LABEL_170;
            }
            if (0 >= FL.M.length) {
                // label LABEL_39:
                if (v23 >= 0) {
                    // goto LABEL_173;
                }
                v57 = 0 + 1;
                if (v57 >= 0x100) {
        }
            }
            // label LABEL_95:
            v109 = NativeSupport.exceptionOccurred();
            // label LABEL_97:
            v112 = env;
            if (CompletionException.class == 0) {
                // goto LABEL_176;
            }
            if ((NativeSupport.raw(a1, v109, CompletionException.class)) != 0) {
                // goto LABEL_99;
            }
            // goto LABEL_177;
            v52 = env;
            if (FL.M == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_97;
            }
            v53 = NativeSupport.raw(a1, v50, FL.M);
            if (NativeSupport.hasException()) {
                // goto LABEL_95;
            }
            if (((int)Boolean.TYPE) != 0) {
                // goto LABEL_35;
            }
            if (v53 == 0) {
                // goto LABEL_138;
            }
            if ((0 < 0) || (0 >= v53.length)) {
                break;
            }
            if (v53[0] == 0) {
                v56 = 0 + 1;
                // goto LABEL_61;
            }
            if (FL.class == 0) {
                // goto LABEL_154;
            }
            if (FL.class == 0) {
                // goto LABEL_154;
            }
            v62 = env;
            if (FL.M == 0) {
                // goto LABEL_206;
            }
            v65 = NativeSupport.raw(a1, FL.class, FL.M);
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (v65 == 0) {
                // goto LABEL_151;
            }
            if (0 >= v65.length) {
                // goto LABEL_152;
            }
            if (dv.class == 0) {
                // goto LABEL_154;
            }
            if (self.close == 0) {
                // goto LABEL_154;
            }
            if (v65[0] == 0) {
                // goto LABEL_151;
            }
            v65[0].close();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            v62 = env;
            if (FL.class == 0) {
                // goto LABEL_206;
            }
            v54 = NativeSupport.raw(a1, FL.class, FL.M);
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            // label LABEL_35:
            if (v54 == 0) {
                // goto LABEL_170;
            }
            v54[0] = 0;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v55 = 0 + 1;
            if (((int)Boolean.TYPE) != 0) {
                // goto LABEL_39;
            }
            // label LABEL_61:
            v69 = v57 + 1;
            if (v69 >= 0x100) {
        }
            if (FL.class == 0) {
                // goto LABEL_173;
            }
        }
        // label LABEL_138:
        v167 = env;
        if (ArrayIndexOutOfBoundsException.class != 0) {
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            v168 = NativeSupport.exceptionOccurred();
        } else {
            v168 = NativeSupport.raw(a1);
        }
        v170 = env;
        if (CompletionException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        if ((NativeSupport.raw(a1, v168, CompletionException.class)) == 0) {
            v172 = env;
            // goto LABEL_144;
        }
        // label LABEL_99:
        if (((int)(NativeSupport.raw(82941, v248))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_154;
            }
            if (lookup == 0) {
                // goto LABEL_154;
            }
            v131 = Object.lookup();
            // goto LABEL_154;
            v133 = env;
            if (Class.class == 0) {
                // goto LABEL_147;
            }
            v134 = NativeSupport.raw(a1, 3, Class.class, 0);
            v133 = env;
            // label LABEL_147:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_155;
            NativeSupport.raw(a1, v134, 2, v137);
            if (methodType == 0) {
                // goto LABEL_154;
            }
            v141 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            // goto LABEL_154;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_154;
            }
            v143 = env;
            if (self.findStatic == 0) {
                v129 = NativeSupport.raw(a1);
                // goto LABEL_155;
            }
            v241 = NativeSupport.raw(a1, "a");
            v131.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (CompletionException.class == 0) {
                v194 = NativeSupport.exceptionOccurred();
                // label LABEL_169:
                Throw(v194);
                // goto LABEL_173;
            }
            v148 = env;
            v149 = NativeSupport.raw(a1, 3, Class.class, 0, v241, v141, MethodHandles.Lookup.class);
            v148 = env;
            NativeSupport.raw(a1, v149, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_132:
                v161 = NativeSupport.exceptionOccurred();
                // goto LABEL_218;
            }
            v154 = env;
            if (Long.TYPE == 0) {
                v161 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v149[1] = v156;
            v149[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_132;
            }
            v160 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_132;
            }
            v148 = env;
            v232 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
            v232[0] = v131;
            v232[1] = "F";
            v232[2] = v160;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v238 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 82941, v238);
            // goto LABEL_100;
            // goto LABEL_132;
            v161 = NativeSupport.raw(a1);
            // label LABEL_218:
            v172 = env;
            // label LABEL_144:
            v176 = NativeSupport.raw(a1, v161, CompletionException.class);
            // label LABEL_157:
            if (v176 == 0) {
                // goto LABEL_177;
            }
            // goto LABEL_158;
        }
        // label LABEL_100:
        v114 = env;
        v115 = NativeSupport.raw(a1, 3, Object.class, 0);
        v115[0] = v161;
        v121 = Long.valueOf();
        v115[1] = v121;
        v122 = Long.valueOf();
        v115[2] = v122;
        v126 = InternalUtil.invokeSpread();
        v128 = env;
        if (NativeSupport.hasException()) {
            v129 = NativeSupport.raw(a1);
            // goto LABEL_155;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v126 != 0) {
                Throw(v126);
                // goto LABEL_154;
            }
            // label LABEL_151:
            // label LABEL_152:
            v62 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_154;
            // label LABEL_206:
            v129 = NativeSupport.raw(a1);
            // label LABEL_155:
            v112 = env;
            v176 = NativeSupport.raw(a1, v129, CompletionException.class);
            // goto LABEL_157;
            // label LABEL_176:
            NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        // label LABEL_154:
        v129 = NativeSupport.exceptionOccurred();
        // goto LABEL_155;
        v110 = NativeSupport.raw(a1);
        v112 = env;
        if (CompletionException.class == 0) {
            // goto LABEL_176;
        }
        if ((NativeSupport.raw(a1, v110, CompletionException.class)) == 0) {
            // label LABEL_177:
            Throw(v110);
            // goto LABEL_173;
        }
        // label LABEL_158:
        if (((int)(NativeSupport.raw(82943, v248))) != 0) {
            // label LABEL_159:
            v183 = new Object[3];
            v183[0] = v110;
            v189 = Long.valueOf();
            v183[1] = v189;
            v190 = Long.valueOf();
            v183[2] = v190;
            v194 = InternalUtil.invokeSpread();
            if (v194 == 0) {
                // goto LABEL_170;
            }
            // goto LABEL_169;
        } else {
            v197 = Object.lookup();
            v199 = new Class[3];
            v199[0] = MethodHandles.Lookup.class;
            v199[1] = String.class;
            v199[2] = MethodType.class;
            v206 = MethodType.methodType();
            v197.findStatic();
            v211 = new Class[3];
            v214 = env;
            NativeSupport.raw(a1, v211, 0, Object.class);
            v211[1] = Long.TYPE;
            v211[2] = Long.TYPE;
            v222 = MethodType.methodType();
            v224 = new Object[3];
            v224[0] = v197;
            v224[1] = "F";
            v224[2] = v222;
            v248 = InternalUtil.invokeMethodHandle();
            v248 = InternalUtil.spreadOf();
            v230 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 82943, v230);
            // goto LABEL_159;
        }
        // label LABEL_173:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef389d8ff0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void k(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            long v35;
            long v37;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v56;
            long v58;
            long v65;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v93;
            long v94;
            long v97;
            long v102;
            long v103;
            long v107;
            long v112;
            long v118;
            long v120;
            long v127;
            long v132;
            long v141;
            long v143;
            long v149;
            long v152;
            long v153;
            long v160;
            long v162;
            long v167;
            long v168;
            long v173;
            long v175;
            long v178;
            long v179;
            long v181;
            long v182;
            long v184;
            long v188;
            long v191;
            long v197;
            long v202;
            long v206;
            long v207;
            long v208;
            long v209;

        v208 = 0;
        if (arg0 == 0) {
            // goto LABEL_52;
        }
        if (arg0.length <= 0) {
            // goto LABEL_52;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_52:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_103:
            return;
        }
        v207 = arg0[0].longValue();
        v15 = FL.a ^ v207;
        if (((int)(NativeSupport.raw(82940, v209))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v56.findStatic();
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v56;
            v84[1] = "F";
            v84[2] = v82;
            v209 = InternalUtil.invokeMethodHandle();
            v209 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v209);
            v209 = sub_46EF4360ED20(a1, 82940, v90);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v206 = (int)(v27.booleanValue());
        self.g = 0;
        OU.B();
        v206 = 0;
        v112 = env;
        if (c0.f == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_33;
        }
        NativeSupport.raw(a1, c0.class, c0.f, v206);
        v207 = v206;
        if (v206 == 0) {
            // label LABEL_125:
            self.U = 0;
            return;
        }
        // goto LABEL_112;
        v181 = env;
        if (NullPointerException.class == 0) {
            v182 = NativeSupport.raw(a1);
            // goto LABEL_186;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_112:
        if (self.U == 0) {
            return;
        }
        if (self == 0) {
            v188 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_202:
                v94 = NativeSupport.raw(a1);
                // label LABEL_88:
                v37 = env;
                if ((NativeSupport.raw(a1, v94, CompletionException.class)) != 0) {
                    // label LABEL_90:
                    // label LABEL_91:
                    if (((int)(NativeSupport.raw(82944, v209))) == 0) {
                        v118 = Object.lookup();
                        return;
                        v120 = new Class[3];
                        v120[0] = MethodHandles.Lookup.class;
                        v120[1] = String.class;
                        v120[2] = MethodType.class;
                        v127 = MethodType.methodType();
                        return;
                        v118.findStatic();
                        return;
                        v132 = new Class[3];
                        v132[0] = Object.class;
                        v132[1] = Long.TYPE;
                        v132[2] = Long.TYPE;
                        v141 = MethodType.methodType();
                        v143 = new Object[3];
                        v143[0] = v118;
                        v143[1] = "F";
                        v143[2] = v141;
                        v209 = InternalUtil.invokeMethodHandle();
                        v209 = InternalUtil.spreadOf();
                        v149 = NewGlobalRef(v209);
                        v209 = sub_46EF4360ED20(a1, 82944, v149);
                    }
                    v97 = new Object[3];
                    v97[0] = v94;
                    v102 = Long.valueOf();
                    v97[1] = v102;
                    v103 = Long.valueOf();
                    v97[2] = v103;
                    v107 = InternalUtil.invokeSpread();
                    if (v107 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_103;
                }
                // label LABEL_161:
                Throw(v94);
                return;
                // goto LABEL_160;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_87:
                v94 = NativeSupport.exceptionOccurred();
                // goto LABEL_88;
            }
        }
        if (FL.class == 0) {
            // goto LABEL_87;
        }
        if (self.U == 0) {
            // goto LABEL_87;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (Map.class == 0) {
            // goto LABEL_87;
        }
        if (self.clear == 0) {
            // goto LABEL_87;
        }
        if (v107.U != 0) {
            v107.U.clear();
            // goto LABEL_125;
            // goto LABEL_87;
        }
        // label LABEL_200:
        v188 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_87;
        // goto LABEL_202;
        v182 = NativeSupport.exceptionOccurred();
        // label LABEL_186:
        v184 = env;
        if (CompletionException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        if ((NativeSupport.raw(a1, v182, CompletionException.class)) == 0) {
            if ((v182 instanceof CompletionException) != 0) {
                // goto LABEL_90;
            }
            // goto LABEL_161;
        }
        // label LABEL_35:
        if (((int)(NativeSupport.raw(82942, v209))) != 0) {
            // label LABEL_36:
            v39 = env;
            if (Object.class == 0) {
                v35 = NativeSupport.raw(a1);
                v37 = env;
                if ((NativeSupport.raw(a1, v35, CompletionException.class)) != 0) {
                    // goto LABEL_90;
                }
                // goto LABEL_161;
                // label LABEL_160:
                NativeSupport.raw(a1);
                // goto LABEL_161;
            }
            v40 = NativeSupport.raw(a1, 3, Object.class, 0);
            v40[0] = v182;
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_87;
            }
            v46 = Long.valueOf();
            v40[1] = v46;
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v47 = Long.valueOf();
            v40[2] = v47;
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
            v51 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (v51 == 0) {
                // goto LABEL_200;
            }
            Throw();
            // goto LABEL_87;
        }
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        if (lookup == 0) {
            // goto LABEL_87;
        }
        v93 = Object.lookup();
        // goto LABEL_87;
        v152 = env;
        v153 = NativeSupport.raw(a1, 3, Class.class, 0);
        v152 = env;
        NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
        v152 = env;
        NativeSupport.raw(a1, v153, 1, String.class);
        v152 = env;
        NativeSupport.raw(a1, v153, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_87;
        }
        v160 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        // goto LABEL_87;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_87;
        }
        v162 = env;
        if (self.findStatic == 0) {
            v94 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        v202 = NativeSupport.raw(a1, "a");
        v93.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v167 = env;
        v168 = NativeSupport.raw(a1, 3, Class.class, 0, v202, v160);
        v167 = env;
        NativeSupport.raw(a1, v168, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_180;
        }
        v173 = env;
        if (Long.TYPE == 0) {
            v179 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v168[1] = v175;
        v168[2] = Long.TYPE;
        // label LABEL_180:
        // label LABEL_213:
        if ((v179 instanceof CompletionException) == 0) {
            Throw(v179);
            return;
        }
        // goto LABEL_91;
        v167 = env;
        v191 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
        v191[0] = v93;
        v191[1] = "F";
        v191[2] = v178;
        v209 = InternalUtil.invokeMethodHandle();
        v209 = InternalUtil.spreadOf();
        v197 = NewGlobalRef(v209);
        v209 = sub_46EF4360ED20(a1, 82942, v197);
        // goto LABEL_36;
        // goto LABEL_180;
        v179 = NativeSupport.raw(a1);
        // goto LABEL_213;
        v35 = NativeSupport.exceptionOccurred();
        // label LABEL_191:
        // goto LABEL_161;
        v94 = NativeSupport.raw(a1);
        // goto LABEL_88;
        v34 = NativeSupport.exceptionOccurred();
        // label LABEL_33:
        v37 = env;
        if (CompletionException.class == 0) {
            // goto LABEL_160;
        }
        if ((NativeSupport.raw(a1, v34, CompletionException.class)) == 0) {
            // goto LABEL_161;
        }
        // goto LABEL_35;
    }

    // native EA: 0x46ef389db510  ((Ljava/lang/Throwable;)Ljava/lang/Void;)
    // lift confidence: low
    private Void lambda$initialize$0(Throwable arg0) {
            long v8;

        self.i();
        v8 = new CompletionException();
        if (v8 == 0) {
            return null;
        }
        if (v8 != 0) {
            super.<init>(H9.x(4, arg0));
            Throw(v8);
            return null;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef389db780  ((Ljava/util/concurrent/CompletionException;)Ljava/util/concurrent/CompletionException;)
    // lift confidence: high
    private static CompletionException a(CompletionException arg0) {
        return arg0;
    }

    // native EA: 0x46ef389db790  ((JJ)I)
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
        if (FL.class == 0) {
            // goto LABEL_138;
        }
        if (FL.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (FL.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= FL.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (FL.c[0] != 0) {
            // goto LABEL_7;
        }
        if (FL.class == 0) {
            // goto LABEL_138;
        }
        if (FL.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (FL.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= FL.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((FL.b[0] != 0) && ((FL.b[0] instanceof String) != 0)) {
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
                        v26 = FL.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (FL.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = FL.b[0].toCharArray();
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
                        if (FL.class == 0) {
                            break;
                        }
                        if (FL.c == 0) {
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
                        if (FL.c == 0) {
                            // goto LABEL_135;
                        }
                        FL.c[(int)v6] = v50;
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

    // native EA: 0x46ef389dc650  (()V)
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
            long v107;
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
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            Object[] v164 = new Object[3];
            Object[] v166 = new Object[4];
            Object[] v168 = new Object[5];
            Object[] v171 = new Object[4];
            Object[] v172 = new Object[7];
            Object[] v174 = new Object[7];
            Object[] v176 = new Object[8];
            Object[] v178 = new Object[6];
            Object[] v179 = new Object[6];
            Object[] v180 = new Object[6];
            Object[] v181 = new Object[6];
            Object[] v182 = new Object[6];
            Object[] v183 = new Object[6];
            Object[] v184 = new Object[15];

        if (((int)(NativeSupport.raw(82945, v130))) != 0) {
            if (FL.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0xF005500510021);
            v130 = v35.intern();
            v37 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 82945, v37);
            if (FL.b == 0) {
                // goto LABEL_70;
            }
        }
        FL.b[0] = v130;
        if (((int)(NativeSupport.raw(82946, v129))) != 0) {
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
            v39 = NativeSupport.newString(stack);
            v129 = v39.intern();
            v41 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 82946, v41);
        }
        FL.b[1] = v129;
        if (((int)(NativeSupport.raw(82947, v128))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x520053006C0023);
            v128 = v42.intern();
            v44 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 82947, v44);
        }
        FL.b[2] = v128;
        FL.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(82948, v127))) != 0) {
            if (FL.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v127 = v45.intern();
            v47 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 82948, v47);
            if (FL.c == 0) {
                // goto LABEL_70;
            }
        }
        FL.c[3] = v127;
        if (((int)(NativeSupport.raw(82949, v126))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x410014007E0059);
            v126 = v48.intern();
            v50 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 82949, v50);
        }
        FL.b[4] = v126;
        if (((int)(NativeSupport.raw(82950, v125))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x7400690002000C);
            v125 = v51.intern();
            v53 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(env, 82950, v53);
        }
        FL.b[5] = v125;
        if (((int)(NativeSupport.raw(82951, v124))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(&0x6D000A000C004E);
            v124 = v54.intern();
            v56 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(env, 82951, v56);
        }
        FL.b[6] = v124;
        FL.b[7] = Void.TYPE;
        if (((int)(NativeSupport.raw(82952, v123))) != 0) {
            if (FL.c != 0) {
                // goto LABEL_42;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v123 = v57.intern();
            v59 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(env, 82952, v59);
            if (FL.c != 0) {
                // label LABEL_42:
                FL.c[7] = v123;
                if (((int)(NativeSupport.raw(82953, v122))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x3C00130054006A);
                    v122 = v60.intern();
                    v62 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 82953, v62);
                }
                FL.b[8] = v122;
                if (((int)(NativeSupport.raw(82954, v121))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x25007A005B007F);
                    v121 = v63.intern();
                    v65 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 82954, v65);
                }
                FL.b[9] = v121;
                if (((int)(NativeSupport.raw(82955, v120))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0xB001B0004007A);
                    v120 = v66.intern();
                    v68 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 82955, v68);
                }
                FL.b[10] = v120;
                if (((int)(NativeSupport.raw(82956, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v119 = v69.intern();
                    v71 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 82956, v71);
                }
                FL.b[11] = v119;
                if (((int)(NativeSupport.raw(82958, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v118 = v72.intern();
                    v74 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 82958, v74);
                }
                FL.b[12] = v118;
                if (((int)(NativeSupport.raw(82960, v117))) != 0) {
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
                    v117 = v75.intern();
                    v77 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 82960, v77);
                }
                FL.b[13] = v117;
                if (((int)(NativeSupport.raw(82961, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v116 = v78.intern();
                    v80 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 82961, v80);
                }
                FL.b[14] = v116;
                if (((int)(NativeSupport.raw(82962, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v115 = v81.intern();
                    v83 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 82962, v83);
                }
                FL.b[15] = v115;
                if (((int)(NativeSupport.raw(82963, v114))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v114 = v85.intern();
                    v87 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 82963, v87);
                }
                FL.b[16] = v114;
                if (((int)(NativeSupport.raw(82964, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v113 = v89.intern();
                    v91 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 82964, v91);
                }
                FL.b[17] = v113;
                if (((int)(NativeSupport.raw(82965, v112))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v112 = v93.intern();
                    v95 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 82965, v95);
                }
                FL.b[18] = v112;
                if (((int)(NativeSupport.raw(82966, v111))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v97 = NativeSupport.newString(stack);
                    v111 = v97.intern();
                    v99 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 82966, v99);
                }
                FL.b[19] = v111;
                if (((int)(NativeSupport.raw(82967, v110))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v110 = v101.intern();
                    v103 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 82967, v103);
                }
                FL.b[20] = v110;
                if (((int)(NativeSupport.raw(82968, v109))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v109 = v105.intern();
                    v107 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 82968, v107);
                }
                FL.b[21] = v109;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef389deb20  ((JJ)Ljava/lang/Class;)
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

        v53 = FL.a(arg0);
        v54 = v53;
        if (FL.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= FL.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((FL.b[0] == 0) || (v15 = FL.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((FL.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (FL.class == 0) {
            // goto LABEL_41;
        }
        if (FL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (FL.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, FL.class, FL.c);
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
        if (FL.class == 0) {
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
        if (FL.class == 0) {
            // goto LABEL_41;
        }
        if (FL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, FL.class, FL.b);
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

    // native EA: 0x46ef389df300  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef389df780  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (FL.class == 0) {
            // goto LABEL_4;
        }
        if (FL.a == 0) {
            // goto LABEL_4;
        }
        v30 = FL.a(arg0);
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
                if (FL.class == 0) {
                    // goto LABEL_4;
                }
                if (FL.b == 0) {
                    // goto LABEL_4;
                }
                v30 = FL.b(v30);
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

    // native EA: 0x46ef389dfb60  ((JJ)Ljava/lang/reflect/Field;)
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

        if (FL.class == 0) {
            // goto LABEL_4;
        }
        if (FL.a == 0) {
            // goto LABEL_4;
        }
        v150 = FL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (FL.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (FL.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= FL.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (FL.b[0] != 0) {
            v16 = FL.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (FL.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (FL.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < FL.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (FL.c[0] != 0) {
                        v150 = FL.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (FL.c[0] != 0) {
                            v150 = FL.c[0].substring(v151);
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
                            if (FL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (FL.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = FL.b(v150);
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
                            if (FL.c[0] != 0) {
                                v150 = FL.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (FL.c[0] != 0) {
                                    v150 = FL.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (FL.c[0] != 0) {
                                        v150 = FL.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = FL.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (FL.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = FL.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (FL.b == 0) {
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
                                                if (FL.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                FL.b[(int)v151] = v124;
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
                                                        if (FL.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (FL.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = FL.b(v150);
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
                                            if (FL.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = FL.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(82957, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 82957, v94);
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
                                                if (((int)(NativeSupport.raw(82959, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 82959, v148);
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
                                            if (FL.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = FL.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = FL.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (FL.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (FL.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = FL.b(&0x33A40118F2126);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = FL.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (FL.class == 0) {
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
        v108 = FL.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (FL.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = FL.b[0].getKey();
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

    // native EA: 0x46ef389e1b40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef389e22c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (FL.class == 0) {
            // goto LABEL_4;
        }
        if (FL.a == 0) {
            // goto LABEL_4;
        }
        v37 = FL.a(arg0);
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
                if (FL.class == 0) {
                    // goto LABEL_4;
                }
                if (FL.b == 0) {
                    // goto LABEL_4;
                }
                v37 = FL.b(v37);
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

    // native EA: 0x46ef389e2720  ((JJ)Ljava/lang/reflect/Method;)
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

        if (FL.class == 0) {
            // goto LABEL_4;
        }
        if (FL.a == 0) {
            // goto LABEL_4;
        }
        v315 = FL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (FL.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (FL.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= FL.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((FL.b[0] == 0) || (v16 = FL.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = FL.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (FL.b[0] != 0) {
                v315 = FL.b[0].getKey();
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
        if (FL.class == 0) {
            // goto LABEL_4;
        }
        if (FL.b == 0) {
            // goto LABEL_4;
        }
        v315 = FL.b(v315);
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
                if (FL.class == 0) {
                    // goto LABEL_4;
                }
                if (FL.b == 0) {
                    // goto LABEL_4;
                }
                v315 = FL.b(v315);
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
        if (FL.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (FL.a == 0) {
                // goto LABEL_4;
            }
            v315 = FL.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(82969, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 82969, v105);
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
                v315 = FL.b(&0x33A40118F2126);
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
                            if (FL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (FL.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = FL.b(v315);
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
                        if (FL.b == 0) {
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
                        if (FL.b == 0) {
                            // goto LABEL_289;
                        }
                        FL.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(82970, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 82970, v172);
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
                        if (((int)(NativeSupport.raw(82971, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 82971, v197);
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
                        if (FL.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = FL.b[0].getName();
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
                        if (FL.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = FL.b[0].getName();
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
                                if (((int)(NativeSupport.raw(82972, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 82972, v223);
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
                        if (FL.class == 0) {
                            // goto LABEL_4;
                        }
                        if (FL.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = FL.b(&0x33A40118F2126);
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
            if (FL.class == 0) {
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

    // native EA: 0x46ef389e5c40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 198)) > 0x24) || (, !(_bittest64(&0x1000000021, (int)(v139 + 58))))) {
            if (((int)v139) != 106) {
                if (FL.class == 0) {
                    // goto LABEL_19;
                }
                if (FL.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (FL.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, FL.class, FL.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (FL.b == 0) {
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
                v139 = NativeSupport.raw(a1, FL.class, FL.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (FL.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, FL.class, FL.a, arg4);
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
                                    if (v139 == 70) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 242) {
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
        if (FL.class == 0) {
            // goto LABEL_19;
        }
        if (FL.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, FL.class, FL.c, arg4);
        v20 = env;
        if (FL.b == 0) {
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
        v139 = NativeSupport.raw(a1, FL.class, FL.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (FL.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, FL.class, FL.a, arg4);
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
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 203:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 106:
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
        if (((int)(NativeSupport.raw(82973, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 82973, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(82974, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 82974, v111);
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
        if (((int)(NativeSupport.raw(82975, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 82975, v114);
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

    // native EA: 0x46ef389e7a50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = FL.a(arg0);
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

    // native EA: 0x46ef389e80d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (FL.class == 0) {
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
        if (FL.class == 0) {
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
        if (((int)(NativeSupport.raw(82977, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 82977, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(82978, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 82978, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(82979, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 82979, v79);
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
            super.<init>(v86, FL.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef389e9280  (()V)
    // lift confidence: medium
    private static void _d56cebe6ebb3abc9988ccff8aeeb8b6d() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v41;
            long v43;
            long v50;
            long v55;
            long v63;
            long v65;
            long v71;
            Object[] v77 = new Object[5];
            long v78;
            long v79;

        v79 = Object.lookup();
        if (v79 == 0) {
            // goto LABEL_43;
        }
        v79 = v79.lookupClass();
        v79 = odd.ot(v79);
        FL.a = v79;
        v13 = FL.a ^ 0x32D47550A0CF;
        v79 = (int)(((FL.a ^ 0x32D47550A0CF) >> 32) >>> 32);
        v79 = 22;
        v79 = new Object[(int)v79];
        if (v79 == 0) {
            return;
        }
        FL.b = v79;
        v79 = 22;
        v79 = new String[(int)v79];
        if (v79 == 0) {
            return;
        }
        FL.c = v79;
        FL.a();
        if (((int)(NativeSupport.raw(82976, v78))) == 0) {
            v41 = Object.lookup();
            return;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            return;
            v55 = new Class[2];
            v55[0] = Long.TYPE;
            v55[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v41;
            v65[1] = "F";
            v65[2] = v63;
            v78 = InternalUtil.invokeMethodHandle();
            v78 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 82976, v71);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v33 != 0) {
            v79 = jni_558(env);
            if (((int)v79) < 0) {
                sub_46EF43746ED0(stack, (int)v79);
                if (v77[3] >= 0x10) {
                }
                NativeSupport.raw(stack);
            } else {
                v79 = new dv[(int)v79];
                if (v79 != 0) {
                    FL.M = v79;
                }
            }
        } else {
            // label LABEL_43:
        }
    }

}
