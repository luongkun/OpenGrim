package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/P
public class P {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public P() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f3b3040  ((La/Pg;Ljava/util/List;)I)
    // lift confidence: low
    public static int Y(Pg arg0, List arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v30;
            long v31;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v54;
            long v55;
            long v59;
            long v61;
            long v66;
            long v67;
            long v71;
            long v73;
            int v74;
            long v79;
            long v80;
            long v83;
            long v84;
            long v89;
            long v91;
            long v98;
            long v106;
            long v112;
            long v115;
            long v117;
            long v123;
            long v125;
            long v127;
            long v133;
            long v138;
            long v141;
            long v149;
            long v151;
            long v155;
            long v157;
            long v159;
            long v165;
            long v170;
            long v173;
            long v181;
            long v183;
            long v187;
            long v189;
            long v191;
            long v197;
            long v202;
            long v205;
            long v213;
            long v215;
            long v219;
            long v221;
            long v223;
            long v229;
            long v234;
            long v243;
            long v245;
            long v249;
            long v251;
            long v252;
            long v256;
            long v258;
            long v269;
            long v274;
            long v275;
            long v278;
            long v279;
            int v283;
            long v287;
            long v289;
            long v291;
            long v293;
            long v300;
            long v305;
            long v314;
            long v316;
            long v322;
            long v329;
            long v330;
            long v333;
            long v335;
            long v336;
            long v339;
            long v343;
            long v345;
            long v351;
            long v352;
            long v357;
            long v359;
            long v362;
            long v364;
            long v370;
            long v371;
            long v374;
            long v376;
            long v382;
            long v383;
            long v387;
            long v389;
            long v392;
            long v394;
            long v401;
            long v406;
            long v415;
            long v417;
            long v424;
            long v429;
            long v430;
            long v434;
            long v447;
            long v452;
            Object[] v453 = new Object[6];
            long v454;
            long v456;

        if (P.class == 0) {
            // goto LABEL_4;
        }
        if (P.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = P.a ^ 0x15100420C314;
        if (((int)(NativeSupport.raw(70597, v452))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v89 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v91 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v91[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v91[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v91[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v98 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v89.findStatic();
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
            v117[0] = v89;
            v117[1] = "\u00aa";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v123 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 70597, v123);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(70598, v452))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v125 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v127 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v127[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v127[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v127[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v133 = MethodType.methodType();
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
            v125.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v138 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v141 = env;
            NativeSupport.raw(a1, v138, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v138[1] = Long.TYPE;
            v138[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v149 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v151 = new Object[3];
            v151[0] = v125;
            v151[1] = "\u00fb";
            v151[2] = v149;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v155 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 70598, v155);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v25 = new Object[3];
        v25[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v30 = Long.valueOf();
        v25[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v31 = Long.valueOf();
        v25[2] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(70600, v452))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v157 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v159 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v159[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v159[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v159[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v165 = MethodType.methodType();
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
            v157.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v170 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v173 = env;
            NativeSupport.raw(a1, v170, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v170[1] = Long.TYPE;
            v170[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v181 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v183 = new Object[3];
            v183[0] = v157;
            v183[1] = "\u00fb";
            v183[2] = v181;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v187 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 70600, v187);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v37 = new Object[3];
        v37[0] = v35;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v42 = Long.valueOf();
        v37[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v43 = Long.valueOf();
        v37[2] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v47 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(70601, v452))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v189 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v191 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v191[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v191[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v191[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v197 = MethodType.methodType();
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
            v189.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v202 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v205 = env;
            NativeSupport.raw(a1, v202, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v202[1] = Long.TYPE;
            v202[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v213 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v215 = new Object[3];
            v215[0] = v189;
            v215[1] = "\u00aa";
            v215[2] = v213;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v219 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 70601, v219);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v49 = new Object[3];
        v49[0] = v47;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v54 = Long.valueOf();
        v49[1] = v54;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v55 = Long.valueOf();
        v49[2] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v59 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(70604, v452))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v221 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v223 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v223[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v223[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v223[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v229 = MethodType.methodType();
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
            v456 = v221.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v234 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v234[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v234[1] = Long.TYPE;
            v234[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v243 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v245 = new Object[3];
            v245[0] = v221;
            v245[1] = "\u00aa";
            v245[2] = v243;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v452 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v249 = NewGlobalRef(v452);
            v452 = sub_46EF4360ED20(a1, 70604, v249);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v61 = new Object[3];
        v61[0] = v59;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v66 = Long.valueOf();
        v61[1] = v66;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v67 = Long.valueOf();
        v61[2] = v67;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v71 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.toLowerCase == 0) {
            // goto LABEL_4;
        }
        if (v71 == 0) {
            // goto LABEL_405;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v73 = v71.toLowerCase();
        v74 = (int)(v22.booleanValue());
        v454 = P.a ^ 0x38BA0D1B1DA0;
        if (Object.class == 0) {
            // goto LABEL_220;
        }
        // goto LABEL_220;
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        if (Long.class == 0) {
            // goto LABEL_220;
        }
        v79 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_221;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        v80 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
        // [invalid target] P.a ^ 0x38BA0D1B1DA0[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (arg1 == 0) {
            // goto LABEL_218;
        }
        arg1[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_220:
            v252 = NativeSupport.exceptionOccurred();
            // goto LABEL_262;
        }
        v83 = v71.toLowerCase();
        v84 = v71.toLowerCase();
        if ((v71.toLowerCase()) == 0) {
            // label LABEL_218:
            v251 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_220;
            v252 = NativeSupport.raw(a1);
            // label LABEL_262:
            v289 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v252, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(70609, v452))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v291 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v293 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v293[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v293[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v293[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v300 = MethodType.methodType();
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
                        v291.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v305 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v305[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v305[1] = Long.TYPE;
                        v305[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v314 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v316 = new Object[3];
                        v316[0] = v291;
                        v316[1] = "\u00aa";
                        v316[2] = v314;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v452 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v452 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v322 = NewGlobalRef(v452);
                        // label LABEL_393:
                        v452 = sub_46EF4360ED20(a1, 70609, v322);
                    }
                    // label LABEL_394:
                    v424 = new Object[3];
                    v424[0] = v252;
                    v429 = Long.valueOf();
                    v424[1] = v429;
                    v430 = Long.valueOf();
                    v424[2] = v430;
                    v434 = InternalUtil.invokeSpread();
                    if (v434 != 0) {
                        Throw();
                        // goto LABEL_4;
                    }
                    // goto LABEL_405;
                    // label LABEL_4:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return 0;
                }
            } else {
                // label LABEL_408:
                NativeSupport.raw(a1);
            }
            // label LABEL_409:
            Throw(v252);
            // goto LABEL_4;
        }
        v84[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (P.class == 0) {
            // goto LABEL_220;
        }
        if (P.class == 0) {
            // goto LABEL_220;
        }
        v79 = env;
        if (P.f == 0) {
            // label LABEL_221:
            v252 = NativeSupport.raw(a1);
            // goto LABEL_262;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_220;
        }
        if (v74 != 0) {
            // goto LABEL_81;
        }
        if (((int)(NativeSupport.raw(a1, P.class, P.f, stack))) == 0) {
            if (xM.class == 0) {
                // goto LABEL_4;
            }
            if (xM.d == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v256 = xM.d(arg0);
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (self.iterator == 0) {
                // goto LABEL_4;
            }
            if ((xM.d(arg0)) != 0) {
                v258 = xM.d(arg0).iterator();
                while (1) {
                    if (self.hasNext == 0) {
                        // goto LABEL_4;
                    }
                    if ((xM.d(arg0).iterator()) == 0) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)((int)(xM.d(arg0).iterator().hasNext()))) == 0) {
                        if (0 != 0) {
                            // goto LABEL_301;
                        }
                        return 0;
                    }
                    if (self.next == 0) {
                        // goto LABEL_4;
                    }
                    if (v258 == 0) {
                        // goto LABEL_405;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((v258.next() instanceof String) == 0) {
                        // goto LABEL_406;
                    }
                    v269 = v258.next();
                    if (Object.class == 0) {
                        // goto LABEL_298;
                    }
                    // goto LABEL_298;
                    if (Long.class == 0) {
                        // goto LABEL_298;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_298;
                    }
                    v274 = env;
                    if (Long.valueOf == 0) {
                        // goto LABEL_299;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_298;
                    }
                    v275 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                    v454[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_298;
                    }
                    if (arg1 == 0) {
                        break;
                    }
                    arg1[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_298;
                    }
                    v278 = v258.next();
                    v279 = v258.next();
                    if ((v258.next()) == 0) {
                        break;
                    }
                    v279[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_298;
                    }
                    if (P.class == 0) {
                        // goto LABEL_298;
                    }
                    if (P.class == 0) {
                        // goto LABEL_298;
                    }
                    v274 = env;
                    if (P.f == 0) {
                        // label LABEL_299:
                        v330 = NativeSupport.raw(a1);
                        // goto LABEL_303;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_298;
                    }
                    if (((int)(NativeSupport.raw(a1, P.class, P.f, stack))) != 0) {
                        if (0 == 0) {
                            return 0;
                        }
                        // goto LABEL_301;
                    }
                    if (0 >= 0xFF) {
                    } else {
                        v283 = 0 + 1;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_4;
                    }
                }
                v329 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_298:
                    v330 = NativeSupport.exceptionOccurred();
                } else {
                    v330 = NativeSupport.raw(a1);
                }
                // label LABEL_303:
                v289 = env;
                if (Pl.class == 0) {
                    // goto LABEL_408;
                }
                if ((NativeSupport.raw(a1, v330, Pl.class)) == 0) {
                    // goto LABEL_409;
                }
                if (((int)(NativeSupport.raw(70622, v452))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_359;
                    }
                    if (lookup == 0) {
                        // goto LABEL_359;
                    }
                    v333 = Object.lookup();
                    // goto LABEL_359;
                    v335 = env;
                    if (Class.class == 0) {
                        // goto LABEL_356;
                    }
                    v336 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v335 = env;
                    // label LABEL_356:
                    v371 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                    NativeSupport.raw(a1, v336, 2, v339);
                    if (methodType == 0) {
                        // goto LABEL_359;
                    }
                    v343 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_359;
                    }
                    // goto LABEL_359;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_359;
                    }
                    v345 = env;
                    if (self.findStatic == 0) {
                        v371 = NativeSupport.raw(a1);
                        // label LABEL_361:
                        v289 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_408;
                        }
                        if ((NativeSupport.raw(a1, v371, Pl.class)) == 0) {
                            // goto LABEL_409;
                        }
                        // goto LABEL_364;
                    }
                    v447 = NativeSupport.raw(a1, "a");
                    v333.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_359:
                        v371 = NativeSupport.exceptionOccurred();
                        // goto LABEL_361;
                    }
                    if (Pl.class == 0) {
                        v287 = NativeSupport.exceptionOccurred();
                        // goto LABEL_409;
                    }
                    v351 = env;
                    if (Class.class == 0) {
                        // goto LABEL_338;
                    }
                    v352 = NativeSupport.raw(a1, 3, Class.class, 0, v447, v343, MethodHandles.Lookup.class);
                    v351 = env;
                    if (Object.class == 0) {
                        // goto LABEL_338;
                    }
                    NativeSupport.raw(a1, v352, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_333;
                    }
                    v357 = env;
                    if (Long.TYPE == 0) {
                        v370 = NativeSupport.raw(a1);
                        // goto LABEL_339;
                    }
                    v359 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v352[1] = v359;
                    v352[2] = Long.TYPE;
                    // label LABEL_333:
                    // label LABEL_339:
                    if ((v370 instanceof Pl) == 0) {
                        Throw(v370);
                        // goto LABEL_4;
                    }
                    // label LABEL_364:
                    if (((int)(NativeSupport.raw(70625, v452))) != 0) {
                        // goto LABEL_394;
                    }
                    v392 = Object.lookup();
                    v394 = new Class[3];
                    v394[0] = MethodHandles.Lookup.class;
                    v394[1] = String.class;
                    v394[2] = MethodType.class;
                    v401 = MethodType.methodType();
                    v392.findStatic();
                    v406 = new Class[3];
                    v406[0] = Object.class;
                    v406[1] = Long.TYPE;
                    v406[2] = Long.TYPE;
                    v415 = MethodType.methodType();
                    v417 = new Object[3];
                    v417[0] = v392;
                    v417[1] = "\u00aa";
                    v417[2] = v415;
                    v452 = InternalUtil.invokeMethodHandle();
                    v452 = InternalUtil.spreadOf();
                    v322 = NewGlobalRef(v452);
                    // goto LABEL_393;
                    // goto LABEL_4;
                    v351 = env;
                    if (Object.class == 0) {
                        // label LABEL_338:
                        v370 = NativeSupport.raw(a1);
                        // goto LABEL_339;
                    }
                    v364 = NativeSupport.raw(a1, 3, Object.class, 0, v352);
                    v364[0] = v333;
                    v364[1] = "\u00aa";
                    v364[2] = v362;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_333;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_333;
                    }
                    v452 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_333;
                    }
                    v452 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_333;
                    }
                    v374 = NewGlobalRef(v452);
                    v452 = sub_46EF4360ED20(a1, 70622, v374);
                }
                v335 = env;
                v376 = NativeSupport.raw(a1, 3, Object.class, 0);
                v376[0] = v370;
                v382 = Long.valueOf();
                v376[1] = v382;
                v383 = Long.valueOf();
                v376[2] = v383;
                v387 = InternalUtil.invokeSpread();
                if (v387 != 0) {
                    Throw();
                } else {
                    v389 = env;
                    if (NullPointerException.class == 0) {
                        v371 = NativeSupport.raw(a1);
                        // goto LABEL_361;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_359;
                // goto LABEL_356;
                // goto LABEL_4;
            }
            // label LABEL_405:
            // label LABEL_406:
            // goto LABEL_4;
        }
        // label LABEL_81:
        if (0 != 0) {
            // label LABEL_301:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f3b8390  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean f(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            byte v37;
            int v40;
            int v50;
            long v52;
            long v54;
            long v57;
            long v62;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v90;
            long v92;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v109;
            long v111;
            long v118;
            long v120;
            long v125;
            long v126;
            long v131;
            long v133;
            long v136;
            long v137;
            long v140;
            long v145;
            long v146;
            long v150;
            long v153;
            long v155;
            long v162;
            long v167;
            long v176;
            long v178;
            long v184;
            long v186;
            long v188;
            long v194;
            long v197;
            long v202;
            long v204;
            long v205;
            long v206;

        v206 = 0;
        if (arg0 == 0) {
            // label LABEL_159:
            // label LABEL_160:
            // goto LABEL_162;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_160;
        }
        if (String.class == 0) {
            // goto LABEL_162;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_64:
            // label LABEL_65:
            // goto LABEL_160;
        }
        v206 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_66;
        }
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (self.longValue == 0) {
            // goto LABEL_162;
        }
        if (arg0[2] == 0) {
            // goto LABEL_159;
        }
        v205 = arg0[2].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (P.class == 0) {
            // goto LABEL_162;
        }
        if (P.a == 0) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v20 = P.a ^ v205;
        if (((int)(NativeSupport.raw(70596, v202))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            if (lookup == 0) {
                // goto LABEL_162;
            }
            v52 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            // goto LABEL_162;
            if (Class.class == 0) {
                // goto LABEL_162;
            }
            v54 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_162;
            }
            v54[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v54[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_162;
            }
            v62 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            if (self.findStatic == 0) {
                // goto LABEL_162;
            }
            v52.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (Boolean.class == 0) {
                // goto LABEL_162;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_162;
            }
            if (Class.class == 0) {
                // goto LABEL_162;
            }
            v69 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_162;
            }
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            v80 = new Object[3];
            v80[0] = v52;
            v80[1] = "\u00aa";
            v80[2] = v78;
            if (InternalUtil.class == 0) {
                // goto LABEL_162;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_162;
            }
            v202 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_162;
            }
            v202 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v86 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 70596, v86);
        }
        if (Object.class == 0) {
            // goto LABEL_162;
        }
        v22 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_162;
        }
        v27 = Long.valueOf();
        v22[0] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v28 = Long.valueOf();
        v22[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_162;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (Boolean.class == 0) {
            // goto LABEL_162;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_162;
        }
        v204 = (int)(v32.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (arg0[0] == 0) {
            v204 = 0;
            if (0 != 0) {
                // label LABEL_95:
                PopLocalFrame(0);
            }
            return false;
        }
        v205 = 1;
        if ((((int)v205) >= arg0.length) || (((int)v205) < 0)) {
            // goto LABEL_6;
        }
        v204 = arg0[v205];
        if (List.class == 0) {
            // goto LABEL_162;
        }
        v37 = v204 instanceof List;
        if (v37 == 0) {
            // label LABEL_66:
            // goto LABEL_65;
        }
        if (List.class == 0) {
            // goto LABEL_162;
        }
        if (self.iterator == 0) {
            // goto LABEL_162;
        }
        if (v204 == 0) {
            // goto LABEL_159;
        }
        v204 = v204.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (Iterator.class == 0) {
            // goto LABEL_162;
        }
        if (v20 <= 0) {
            v40 = -(v20 != 0);
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_162;
            }
            if (v204 == 0) {
                // goto LABEL_159;
            }
            v204 = (int)(v204.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (((int)v204) == 0) {
                v204 = 0;
                // goto LABEL_117;
            }
            if (self.next == 0) {
                // goto LABEL_162;
            }
            if (v204 == 0) {
                // goto LABEL_159;
            }
            v204 = v204.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (String.class == 0) {
                // goto LABEL_162;
            }
            if ((v204 instanceof String) == 0) {
                // goto LABEL_64;
            }
            if (String.class == 0) {
                // goto LABEL_99;
            }
            if (self.contains == 0) {
                // goto LABEL_99;
            }
            if (arg0[0] == 0) {
                break;
            }
            v204 = arg0[0].contains(v204);
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            v205 = v204;
            v206 = __PAIR64__((int)(v20 >>> 32), v40);
            if (v20 < 0) {
                if (v204 != 0) {
                    // goto LABEL_117;
                }
            } else {
                if (v204 != 0) {
                    // goto LABEL_117;
                }
                v205 = 0;
            }
            if (((int)v204) != 0) {
                v204 = 1;
                // label LABEL_117:
                if (0 != 0) {
                    // goto LABEL_95;
                }
                return false;
            }
            v204 = 0;
            if (0 >= 0xFF) {
            } else {
                v50 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_162;
            }
        }
        v88 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_99:
            v89 = NativeSupport.exceptionOccurred();
        } else {
            v89 = NativeSupport.raw(a1);
        }
        v92 = env;
        if (Pl.class == 0) {
            // goto LABEL_165;
        }
        if ((NativeSupport.raw(a1, v89, Pl.class)) == 0) {
            // goto LABEL_166;
        }
        if (((int)(NativeSupport.raw(70606, v202))) != 0) {
            // goto LABEL_103;
        }
        if (Object.class == 0) {
            // goto LABEL_122;
        }
        if (lookup == 0) {
            // goto LABEL_122;
        }
        v108 = Object.lookup();
        // goto LABEL_122;
        v94 = env;
        if (Class.class == 0) {
            // goto LABEL_143;
        }
        v111 = NativeSupport.raw(a1, 3, Class.class, 0);
        v94 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
        v94 = env;
        if (String.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v111, 1, String.class);
        v94 = env;
        if (MethodType.class == 0) {
            // goto LABEL_143;
        }
        NativeSupport.raw(a1, v111, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_122;
        }
        v118 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        // goto LABEL_122;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_122;
        }
        v120 = env;
        if (self.findStatic == 0) {
            v109 = NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        v197 = NativeSupport.raw(a1, "a");
        v108.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_122;
        }
        if (Pl.class == 0) {
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_166;
        }
        v125 = env;
        if (Class.class == 0) {
            // goto LABEL_208;
        }
        v126 = NativeSupport.raw(a1, 3, Class.class, 0, v197, v118);
        v125 = env;
        if (Object.class == 0) {
            // goto LABEL_208;
        }
        NativeSupport.raw(a1, v126, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_142;
        }
        v131 = env;
        if (Long.TYPE != 0) {
            v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v126[1] = v133;
            v126[2] = Long.TYPE;
            // label LABEL_142:
            // goto LABEL_209;
            v125 = env;
            v188 = NativeSupport.raw(a1, 3, Object.class, 0, v126);
            v188[0] = v108;
            v188[1] = "\u00aa";
            v188[2] = v136;
            if (InternalUtil.class == 0) {
                // goto LABEL_142;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_142;
            }
            v202 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_142;
            }
            v202 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_142;
            }
            v194 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 70606, v194);
            // label LABEL_103:
            v94 = env;
            v95 = NativeSupport.raw(a1, 3, Object.class, 0);
            v95[0] = v89;
            v101 = Long.valueOf();
            v95[1] = v101;
            v102 = Long.valueOf();
            v95[2] = v102;
            v106 = InternalUtil.invokeSpread();
            if (v106 != 0) {
                Throw();
                // goto LABEL_122;
            }
            v186 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_122;
            v109 = NativeSupport.raw(a1);
            // label LABEL_144:
            v92 = env;
            if ((NativeSupport.raw(a1, v109, Pl.class)) != 0) {
                // goto LABEL_147;
            }
            // label LABEL_166:
            Throw(v109);
            // goto LABEL_162;
            // label LABEL_165:
            NativeSupport.raw(a1);
            // goto LABEL_166;
            // label LABEL_122:
            v109 = NativeSupport.exceptionOccurred();
            // goto LABEL_144;
            // label LABEL_143:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_144;
            // label LABEL_208:
            v137 = NativeSupport.raw(a1);
        } else {
            v137 = NativeSupport.raw(a1);
        }
        // label LABEL_209:
        if ((v137 instanceof Pl) == 0) {
            Throw(v137);
            // goto LABEL_162;
        }
        // label LABEL_147:
        if (((int)(NativeSupport.raw(70607, v202))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            if (lookup == 0) {
                // goto LABEL_162;
            }
            v153 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            // goto LABEL_162;
            if (Class.class == 0) {
                // goto LABEL_162;
            }
            v155 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            v155[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_162;
            }
            v155[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v155[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_162;
            }
            v162 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            // goto LABEL_162;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            if (self.findStatic == 0) {
                // goto LABEL_162;
            }
            v153.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            // goto LABEL_162;
            if (Class.class == 0) {
                // goto LABEL_162;
            }
            v167 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            v167[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_162;
            }
            v167[1] = Long.TYPE;
            v167[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v176 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            v178 = new Object[3];
            v178[0] = v153;
            v178[1] = "\u00aa";
            v178[2] = v176;
            if (InternalUtil.class == 0) {
                // goto LABEL_162;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_162;
            }
            v202 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_162;
            }
            v202 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v184 = NewGlobalRef(v202);
            v202 = sub_46EF4360ED20(a1, 70607, v184);
        }
        v140 = new Object[3];
        v140[0] = v137;
        v145 = Long.valueOf();
        v140[1] = v145;
        v146 = Long.valueOf();
        v140[2] = v146;
        v150 = InternalUtil.invokeSpread();
        if (v150 == 0) {
            // goto LABEL_159;
        }
        Throw();
        // label LABEL_162:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f3ba7a0  ((Ljava/lang/String;Ljava/util/List;)I)
    // lift confidence: low
    public static int m(String arg0, List arg1) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v36;
            int v37;
            long v40;
            long v42;
            long v45;
            long v50;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v79;
            long v80;
            long v83;
            long v85;
            long v90;
            long v91;
            long v95;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v129;
            long v133;
            long v134;
            long v135;

        if (P.class == 0) {
            // goto LABEL_4;
        }
        if (P.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = P.a ^ 0x4CE769A81C87;
        if (((int)(NativeSupport.raw(70599, v133))) == 0) {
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
            v50 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v40.findStatic();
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
            v57 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00aa";
            v68[2] = v66;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v133 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v133 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v74 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(a1, 70599, v74);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v135 = (int)(v22.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg1 == 0) {
            // label LABEL_95:
            // label LABEL_96:
            // goto LABEL_4;
        }
        v135 = arg1.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v134 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v135 == 0) {
                // goto LABEL_95;
            }
            v135 = (int)(v135.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v135) == 0) {
                v135 = 0;
                // label LABEL_74:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return 0;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v135 == 0) {
                // goto LABEL_95;
            }
            v135 = v135.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if ((v135 instanceof String) == 0) {
                // goto LABEL_96;
            }
            if (String.class == 0) {
                // goto LABEL_80;
            }
            if (self.contains == 0) {
                // goto LABEL_80;
            }
            if (arg0 == 0) {
                break;
            }
            v135 = arg0.contains(v135);
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (v135 != 0) {
                // goto LABEL_74;
            }
            v36 = 0 + 2;
            if (((int)v135) == 0) {
            }
            v135 = 0;
            if (((int)v134) > 0xFE) {
            } else {
                v37 = v134 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v79 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_80:
            v80 = NativeSupport.exceptionOccurred();
        } else {
            v80 = NativeSupport.raw(a1);
        }
        v83 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
            // label LABEL_99:
            Throw(v80);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(70603, v133))) != 0) {
            // goto LABEL_84;
        }
        v98 = Object.lookup();
        v100 = new Class[3];
        v100[0] = MethodHandles.Lookup.class;
        v100[1] = String.class;
        v100[2] = MethodType.class;
        v107 = MethodType.methodType();
        v98.findStatic();
        v112 = new Class[3];
        v112[0] = Object.class;
        v112[1] = Long.TYPE;
        v112[2] = Long.TYPE;
        v121 = MethodType.methodType();
        v123 = new Object[3];
        v123[0] = v98;
        v123[1] = "\u00aa";
        v123[2] = v121;
        v133 = InternalUtil.invokeMethodHandle();
        v133 = InternalUtil.spreadOf();
        v129 = NewGlobalRef(v133);
        v133 = sub_46EF4360ED20(a1, 70603, v129);
        // label LABEL_84:
        v85 = new Object[3];
        v85[0] = v80;
        v90 = Long.valueOf();
        v85[1] = v90;
        v91 = Long.valueOf();
        v85[2] = v91;
        v95 = InternalUtil.invokeSpread();
        if (v95 == 0) {
            // goto LABEL_95;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f3bbec0  ((Ljava/lang/String;Ljava/util/List;)I)
    // lift confidence: low
    public static int S(String arg0, List arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v36;
            long v43;
            long v44;
            int v50;
            int v51;
            long v57;
            long v60;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v113;
            long v115;
            long v122;
            long v127;
            long v136;
            long v138;
            long v144;
            long v149;
            Object[] v150 = new Object[5];
            long v151;
            long v152;
            long v153;
            long v155;

        if (P.class == 0) {
            // goto LABEL_4;
        }
        if (P.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = P.a ^ 0x40D620AF9B1C;
        if (((int)(NativeSupport.raw(70605, v149))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v152 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v57 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v57[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v57[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v152.findStatic();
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
            v72 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v83 = new Object[3];
            v83[0] = v152;
            v83[1] = "\u00aa";
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v149 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v149 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v89 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(a1, 70605, v89);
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
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg1 == 0) {
            // label LABEL_101:
            // goto LABEL_102;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v26 = arg1.iterator();
        v153 = (int)(v23.booleanValue());
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v155 = P.a ^ 0x5AA82C89414B;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if ((arg1.iterator()) == 0) {
                // goto LABEL_101;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)((int)(arg1.iterator().hasNext()))) == 0) {
                // label LABEL_136:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return 0;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v26 == 0) {
                // goto LABEL_101;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if ((v26.next() instanceof String) == 0) {
                // label LABEL_102:
                // goto LABEL_4;
            }
            v36 = v26.next();
            if (Object.class == 0) {
                // goto LABEL_86;
            }
            // goto LABEL_86;
            v151 = 2;
            if (v36 == 0) {
                break;
            }
            v36[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            v43 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_134;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v44 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            v155[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (arg0 == 0) {
                break;
            }
            arg0[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (P.class == 0) {
                // goto LABEL_86;
            }
            if (P.class == 0) {
                // goto LABEL_86;
            }
            v43 = env;
            if (P.T == 0) {
                // label LABEL_134:
                v92 = NativeSupport.raw(a1);
                // goto LABEL_87;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (((int)v153) != 0) {
                // goto LABEL_136;
            }
            v50 = 0 + 2;
            if (((int)(NativeSupport.raw(a1, P.class, P.T, stack))) == 0) {
            }
            if (0 > 0xFE) {
            } else {
                v51 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v91 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_86:
            v92 = NativeSupport.exceptionOccurred();
        } else {
            v92 = NativeSupport.raw(a1);
        }
        // label LABEL_87:
        v95 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
            // label LABEL_105:
            Throw(v92);
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(70608, v149))) != 0) {
            // goto LABEL_90;
        }
        v113 = Object.lookup();
        v115 = new Class[3];
        v115[0] = MethodHandles.Lookup.class;
        v115[1] = String.class;
        v115[2] = MethodType.class;
        v122 = MethodType.methodType();
        v113.findStatic();
        v127 = new Class[3];
        v127[0] = Object.class;
        v127[1] = Long.TYPE;
        v127[2] = Long.TYPE;
        v136 = MethodType.methodType();
        v138 = new Object[3];
        v138[0] = v113;
        v138[1] = "\u00aa";
        v138[2] = v136;
        v149 = InternalUtil.invokeMethodHandle();
        v149 = InternalUtil.spreadOf();
        v144 = NewGlobalRef(v149);
        v149 = sub_46EF4360ED20(a1, 70608, v144);
        // label LABEL_90:
        v97 = new Object[3];
        v97[0] = v92;
        v102 = Long.valueOf();
        v97[1] = v102;
        v103 = Long.valueOf();
        v97[2] = v103;
        v107 = InternalUtil.invokeSpread();
        if (v107 == 0) {
            // goto LABEL_101;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f3bd8e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean T(Object[] arg0) {
            byte v13;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            int v37;
            int v39;
            long v40;
            long v44;
            long v47;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v79;
            long v80;
            long v82;
            long v85;
            long v86;
            long v92;
            long v93;
            long v97;
            byte v98;
            long v100;
            long v101;
            int v104;
            int v110;
            long v112;
            long v116;
            long v117;
            long v123;
            long v132;
            long v133;
            long v139;
            int v144;
            int v145;
            long v149;
            long v152;
            long v156;
            long v158;
            long v164;
            long v165;
            long v170;
            long v172;
            long v175;
            long v176;
            long v178;
            long v180;
            long v185;
            long v186;
            long v190;
            long v193;
            long v195;
            long v202;
            long v207;
            long v216;
            long v218;
            long v224;
            long v229;
            long v231;
            long v235;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v250;
            byte v251;
            long v254;
            long v256;
            byte v259;
            long v261;
            long v268;
            long v270;
            long v276;
            long v277;
            long v282;
            long v284;
            long v287;
            long v288;
            long v291;
            long v292;
            long v298;
            long v299;
            long v303;
            long v305;
            long v306;
            long v308;
            long v315;
            long v317;
            long v323;
            long v324;
            long v329;
            long v331;
            long v334;
            long v336;
            long v342;
            long v345;
            long v346;
            long v352;
            long v353;
            long v357;
            long v359;
            long v360;
            long v362;
            long v365;
            long v367;
            long v374;
            long v379;
            long v388;
            long v390;
            long v397;
            long v398;
            long v401;
            long v405;
            long v407;
            long v413;
            long v414;
            long v419;
            long v421;
            long v424;
            long v426;
            long v432;
            long v434;
            long v436;
            long v442;
            long v446;
            long v448;
            long v450;
            long v454;
            long v460;
            long v462;
            long v463;
            long v465;
            long v468;
            long v470;
            long v473;
            Object[] v477 = new Object[5];
            long v478;
            long v479;
            long v483;
            long v485;

        if (arg0 == 0) {
            // goto LABEL_210;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_211;
        }
        if (String.class == 0) {
            // goto LABEL_213;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_51:
            // label LABEL_52:
            // goto LABEL_211;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if (Long.class == 0) {
            // goto LABEL_213;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_52;
        }
        if (Long.class == 0) {
            // goto LABEL_213;
        }
        if (self.longValue == 0) {
            // goto LABEL_213;
        }
        if (arg0[1] == 0) {
            // goto LABEL_210;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if (arg0 == 0) {
            // goto LABEL_210;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_6;
        }
        if ((arg0[2] instanceof String) == 0) {
            // goto LABEL_51;
        }
        if (P.class == 0) {
            // goto LABEL_213;
        }
        if (P.a == 0) {
            // goto LABEL_213;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        v23 = P.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(70612, v479))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_213;
            }
            if (lookup == 0) {
                // goto LABEL_213;
            }
            v483 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            // goto LABEL_213;
            if (Class.class == 0) {
                // goto LABEL_213;
            }
            v44 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_213;
            }
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_213;
            }
            v44[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_213;
            }
            v44[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_213;
            }
            v52 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_213;
            }
            if (self.findStatic == 0) {
                // goto LABEL_213;
            }
            v483.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (Boolean.class == 0) {
                // goto LABEL_213;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_213;
            }
            if (Class.class == 0) {
                // goto LABEL_213;
            }
            v59 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_213;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_213;
            }
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_213;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (Object.class == 0) {
                // goto LABEL_213;
            }
            v70 = new Object[3];
            v70[0] = v483;
            v70[1] = "\u00aa";
            v70[2] = v68;
            if (InternalUtil.class == 0) {
                // goto LABEL_213;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_213;
            }
            v479 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_213;
            }
            v479 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_213;
            }
            v76 = NewGlobalRef(v479);
            v479 = sub_46EF4360ED20(a1, 70612, v76);
        }
        if (Object.class == 0) {
            // goto LABEL_213;
        }
        v25 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_213;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_213;
        }
        v30 = Long.valueOf();
        v25[0] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_213;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_213;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        if (Boolean.class == 0) {
            // goto LABEL_213;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_213;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_213;
        }
        v37 = (int)(v35.booleanValue());
        if (v37 != 0) {
            if (arg0[0] == 0) {
                // goto LABEL_49;
            }
        }
        if (v23 < 2) {
            v39 = -(v23 != 1);
        }
        if (v23 > 0) {
            if (v37 != 0) {
                if (arg0[2] == 0) {
                    // goto LABEL_49;
                }
            }
        }
        if (v37 == 0) {
            // goto LABEL_111;
        }
        if (String.class == 0) {
            // goto LABEL_83;
        }
        if (self.isBlank == 0) {
            // goto LABEL_83;
        }
        if (arg0[2] == 0) {
            v78 = env;
            if (NullPointerException.class == 0) {
                v79 = NativeSupport.raw(a1);
                // label LABEL_84:
                v82 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                        v98 = v79 instanceof Pl;
                        // label LABEL_196:
                        if (v98 != 0) {
                            // goto LABEL_198;
                        }
                        // label LABEL_416:
                        Throw(v79);
                        // goto LABEL_213;
                    }
                    if (((int)(NativeSupport.raw(70616, v479))) != 0) {
                        // label LABEL_87:
                        v85 = env;
                        v86 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v86[0] = v79;
                        v92 = Long.valueOf();
                        v86[1] = v92;
                        v93 = Long.valueOf();
                        v86[2] = v93;
                        v97 = InternalUtil.invokeSpread();
                        if (v97 != 0) {
                            Throw();
                        } else {
                            v434 = env;
                            if (NullPointerException.class == 0) {
                                v101 = NativeSupport.raw(a1);
                                // goto LABEL_194;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_104;
                        // goto LABEL_193;
                    }
                    // label LABEL_104:
                    v101 = NativeSupport.exceptionOccurred();
                    // label LABEL_194:
                    v178 = env;
                    if (Pl.class == 0) {
                        // label LABEL_415:
                        NativeSupport.raw(a1);
                        // goto LABEL_416;
                    }
                    v98 = NativeSupport.raw(a1, v101, Pl.class);
                    // goto LABEL_196;
                    v85 = env;
                    if (Class.class == 0) {
                        // goto LABEL_193;
                    }
                    v149 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v85 = env;
                    // label LABEL_193:
                    v101 = NativeSupport.raw(a1);
                    // goto LABEL_194;
                    NativeSupport.raw(a1, v149, 2, v152);
                    if (methodType == 0) {
                        // goto LABEL_104;
                    }
                    v156 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_104;
                    }
                    // goto LABEL_104;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_104;
                    }
                    v158 = env;
                    if (self.findStatic == 0) {
                        v101 = NativeSupport.raw(a1);
                        // goto LABEL_194;
                    }
                    v465 = NativeSupport.raw(a1, "a");
                    v100.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_104;
                    }
                    v164 = env;
                    v165 = NativeSupport.raw(a1, 3, Class.class, 0, v465, v156);
                    v164 = env;
                    NativeSupport.raw(a1, v165, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_192;
                    }
                    v170 = env;
                    if (Long.TYPE == 0) {
                        v176 = NativeSupport.raw(a1);
                        // goto LABEL_462;
                    }
                    v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v165[1] = v172;
                    v165[2] = Long.TYPE;
                    // label LABEL_192:
                    // label LABEL_462:
                    if ((v176 instanceof Pl) == 0) {
                        // label LABEL_493:
                        Throw(v176);
                        // goto LABEL_213;
                    }
                    // label LABEL_198:
                    if (((int)(NativeSupport.raw(70618, v479))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_213;
                        }
                        if (lookup == 0) {
                            // goto LABEL_213;
                        }
                        v193 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        // goto LABEL_213;
                        if (Class.class == 0) {
                            // goto LABEL_213;
                        }
                        v195 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_213;
                        }
                        v195[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_213;
                        }
                        v195[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_213;
                        }
                        v195[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_213;
                        }
                        v202 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        // goto LABEL_213;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_213;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_213;
                        }
                        v193.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        // goto LABEL_213;
                        if (Class.class == 0) {
                            // goto LABEL_213;
                        }
                        v207 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_213;
                        }
                        v207[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_213;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_213;
                        }
                        v207[1] = Long.TYPE;
                        v207[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_213;
                        }
                        v216 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_213;
                        }
                        v218 = new Object[3];
                        v218[0] = v193;
                        v218[1] = "\u00aa";
                        v218[2] = v216;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_213;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_213;
                        }
                        v479 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_213;
                        }
                        v479 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        v224 = NewGlobalRef(v479);
                        // label LABEL_414:
                        v479 = sub_46EF4360ED20(a1, 70618, v224);
                    }
                    // label LABEL_199:
                    v180 = new Object[3];
                    v180[0] = v176;
                    v185 = Long.valueOf();
                    v180[1] = v185;
                    v186 = Long.valueOf();
                    v180[2] = v186;
                    v190 = InternalUtil.invokeSpread();
                    if (v190 != 0) {
                        Throw();
                        // goto LABEL_213;
                    }
                    // goto LABEL_210;
                    // goto LABEL_213;
                    v164 = env;
                    v436 = NativeSupport.raw(a1, 3, Object.class, 0, v165);
                    v436[0] = v100;
                    v436[1] = "\u00aa";
                    v436[2] = v175;
                    v479 = InternalUtil.invokeMethodHandle();
                    v479 = InternalUtil.spreadOf();
                    v442 = NewGlobalRef(v479);
                    v479 = sub_46EF4360ED20(a1, 70616, v442);
                    // goto LABEL_87;
                    // goto LABEL_192;
                    v176 = NativeSupport.raw(a1);
                    // goto LABEL_462;
                    // label LABEL_449:
                    v80 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_285:
                    NativeSupport.raw(a1);
                }
                // goto LABEL_416;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_83:
            v79 = NativeSupport.exceptionOccurred();
            // goto LABEL_84;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (((int)((int)(v190.isBlank()))) == 0) {
            if (String.class == 0) {
                // goto LABEL_213;
            }
            if (self.toLowerCase == 0) {
                // goto LABEL_213;
            }
            if (arg0[2] != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_213;
                }
                v40 = arg0[2].toLowerCase();
                // label LABEL_111:
                if (String.class == 0) {
                    // goto LABEL_213;
                }
                if (self.indexOf == 0) {
                    // goto LABEL_213;
                }
                if (arg0[0] != 0) {
                    v104 = arg0[0].indexOf(v40);
                    if (((int)(arg0[0].indexOf(v40))) < 0) {
                        // label LABEL_170:
                        // label LABEL_171:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return false;
                    }
                    v485 = v23 ^ 0x765D15DA9DBD;
                    while (1) {
                        v483 = 0;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_213;
                        }
                        v110 = ((int)v104) + ((int)(sub_46EF4360F510(a1, v40)));
                        if (v37 == 0) {
                            // goto LABEL_171;
                        }
                        if (v23 <= 0) {
                        } else {
                            if (Object.class == 0) {
                                // goto LABEL_244;
                            }
                            // goto LABEL_251;
                            v112 = v104 - 1;
                            if (Integer.class == 0) {
                                // goto LABEL_251;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_251;
                            }
                            v116 = env;
                            if (Integer.valueOf == 0) {
                                // goto LABEL_248;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_244;
                            }
                            v478 = 2;
                            v117 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
                            if ((v104 - 1) == 0) {
                                // goto LABEL_249;
                            }
                            v104 - 1[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_244;
                            }
                            if (arg0[0] == 0) {
                                // label LABEL_249:
                                v231 = env;
                                if (NullPointerException.class != 0) {
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_251:
                                    v229 = NativeSupport.exceptionOccurred();
                                } else {
                                    v229 = NativeSupport.raw(a1);
                                }
                                // label LABEL_252:
                                v82 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_285;
                                }
                                if ((NativeSupport.raw(a1, v229, Pl.class)) == 0) {
                                    v251 = v229 instanceof Pl;
                                    // goto LABEL_309;
                                }
                                // label LABEL_254:
                                if (((int)(NativeSupport.raw(70620, v479))) != 0) {
                                    // goto LABEL_255;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_271;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_271;
                                }
                                v249 = Object.lookup();
                                // goto LABEL_271;
                                v235 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_306;
                                }
                                v261 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v235 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_306;
                                }
                                NativeSupport.raw(a1, v261, 0, MethodHandles.Lookup.class);
                                v235 = env;
                                if (String.class == 0) {
                                    // goto LABEL_306;
                                }
                                NativeSupport.raw(a1, v261, 1, String.class);
                                v235 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_306;
                                }
                                NativeSupport.raw(a1, v261, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_271;
                                }
                                v268 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_271;
                                }
                                // goto LABEL_271;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_271;
                                }
                                v270 = env;
                                if (self.findStatic == 0) {
                                    v250 = NativeSupport.raw(a1);
                                    // goto LABEL_307;
                                }
                                v468 = NativeSupport.raw(a1, "a");
                                v249.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_271;
                                }
                                if (Pl.class == 0) {
                                    // goto LABEL_449;
                                }
                                v276 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_490;
                                }
                                v277 = NativeSupport.raw(a1, 3, Class.class, 0, v468, v268);
                                v276 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_490;
                                }
                                NativeSupport.raw(a1, v277, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_305;
                                }
                                v282 = env;
                                if (Long.TYPE != 0) {
                                    v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v277[1] = v284;
                                    v277[2] = Long.TYPE;
                                    // label LABEL_305:
                                    // goto LABEL_491;
                                    v276 = env;
                                    v454 = NativeSupport.raw(a1, 3, Object.class, 0, v277);
                                    v454[0] = v249;
                                    v454[1] = "\u00aa";
                                    v454[2] = v287;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_305;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_305;
                                    }
                                    v479 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_305;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_305;
                                    }
                                    v479 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_305;
                                    }
                                    v460 = NewGlobalRef(v479);
                                    v479 = sub_46EF4360ED20(a1, 70620, v460);
                                    // label LABEL_255:
                                    v235 = env;
                                    v236 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v236[0] = v229;
                                    v242 = Long.valueOf();
                                    v236[1] = v242;
                                    v243 = Long.valueOf();
                                    v236[2] = v243;
                                    v247 = InternalUtil.invokeSpread();
                                    if (v247 != 0) {
                                        Throw();
                                        // goto LABEL_271;
                                    }
                                    v446 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_271;
                                    v250 = NativeSupport.raw(a1);
                                    // label LABEL_307:
                                    v178 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_415;
                                    }
                                    v251 = NativeSupport.raw(a1, v250, Pl.class);
                                    // label LABEL_309:
                                    if (v251 == 0) {
                                        // goto LABEL_416;
                                    }
                                    // label LABEL_310:
                                    // label LABEL_311:
                                    if (((int)(NativeSupport.raw(70623, v479))) != 0) {
                                        // label LABEL_312:
                                        v291 = env;
                                        v292 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v292[0] = v250;
                                        v298 = Long.valueOf();
                                        v292[1] = v298;
                                        v299 = Long.valueOf();
                                        v292[2] = v299;
                                        v303 = InternalUtil.invokeSpread();
                                        if (v303 != 0) {
                                            Throw();
                                            // goto LABEL_328;
                                        }
                                        v448 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_328;
                                        v306 = NativeSupport.raw(a1);
                                        // label LABEL_355:
                                        v178 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_415;
                                        }
                                        if ((NativeSupport.raw(a1, v306, Pl.class)) == 0) {
                                            // goto LABEL_416;
                                        }
                                        // label LABEL_357:
                                        // label LABEL_358:
                                        if (((int)(NativeSupport.raw(70626, v479))) != 0) {
                                            // label LABEL_359:
                                            v345 = env;
                                            if (Object.class != 0) {
                                                v346 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                v346[0] = v306;
                                                v352 = Long.valueOf();
                                                v346[1] = v352;
                                                v353 = Long.valueOf();
                                                v346[2] = v353;
                                                v357 = InternalUtil.invokeSpread();
                                                if (v357 != 0) {
                                                    Throw();
                                                    // goto LABEL_375;
                                                }
                                                v450 = env;
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                // goto LABEL_375;
                                                v360 = NativeSupport.raw(a1);
                                                // label LABEL_376:
                                                v178 = env;
                                                if (Pl.class == 0) {
                                                    // goto LABEL_415;
                                                }
                                                v259 = NativeSupport.raw(a1, v360, Pl.class);
                                                // label LABEL_378:
                                                if (v259 == 0) {
                                                    // goto LABEL_416;
                                                }
                                                // label LABEL_384:
                                                // label LABEL_385:
                                                if (((int)(NativeSupport.raw(70631, v479))) != 0) {
                                                    // goto LABEL_199;
                                                }
                                                v365 = Object.lookup();
                                                v367 = new Class[3];
                                                v367[0] = MethodHandles.Lookup.class;
                                                v367[1] = String.class;
                                                v367[2] = MethodType.class;
                                                v374 = MethodType.methodType();
                                                v365.findStatic();
                                                v379 = new Class[3];
                                                v379[0] = Object.class;
                                                v379[1] = Long.TYPE;
                                                v379[2] = Long.TYPE;
                                                v388 = MethodType.methodType();
                                                v390 = new Object[3];
                                                v390[0] = v365;
                                                v390[1] = "\u00aa";
                                                v390[2] = v388;
                                                v479 = InternalUtil.invokeMethodHandle();
                                                v479 = InternalUtil.spreadOf();
                                                v224 = NewGlobalRef(v479);
                                                // goto LABEL_414;
                                                // goto LABEL_213;
                                                // label LABEL_375:
                                                v360 = NativeSupport.exceptionOccurred();
                                                // goto LABEL_376;
                                                v362 = NativeSupport.exceptionOccurred();
                                            } else {
                                                v362 = NativeSupport.raw(a1);
                                            }
                                            v178 = env;
                                            if (Pl.class == 0) {
                                                // goto LABEL_415;
                                            }
                                            if ((NativeSupport.raw(a1, v362, Pl.class)) == 0) {
                                                // goto LABEL_416;
                                            }
                                            // goto LABEL_384;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_375;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_375;
                                        }
                                        v359 = Object.lookup();
                                        // goto LABEL_375;
                                        v397 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_445;
                                        }
                                        v398 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v397 = env;
                                        // label LABEL_445:
                                        v360 = NativeSupport.raw(a1);
                                        // goto LABEL_376;
                                        NativeSupport.raw(a1, v398, 2, v401);
                                        if (methodType == 0) {
                                            // goto LABEL_375;
                                        }
                                        v405 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_375;
                                        }
                                        // goto LABEL_375;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_375;
                                        }
                                        v407 = env;
                                        if (self.findStatic == 0) {
                                            v360 = NativeSupport.raw(a1);
                                            // goto LABEL_376;
                                        }
                                        v473 = NativeSupport.raw(a1, "a");
                                        v359.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_375;
                                        }
                                        if (Pl.class == 0) {
                                            // goto LABEL_449;
                                        }
                                        v413 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_476;
                                        }
                                        v414 = NativeSupport.raw(a1, 3, Class.class, 0, v473, v405);
                                        v413 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_476;
                                        }
                                        NativeSupport.raw(a1, v414, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_441;
                                        }
                                        v419 = env;
                                        if (Long.TYPE == 0) {
                                            v432 = NativeSupport.raw(a1);
                                            // goto LABEL_477;
                                        }
                                        v421 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v414[1] = v421;
                                        v414[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_441;
                                        }
                                        v424 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_441;
                                        }
                                        v413 = env;
                                        if (Object.class != 0) {
                                            v426 = NativeSupport.raw(a1, 3, Object.class, 0, v414);
                                            v426[0] = v359;
                                            v426[1] = "\u00aa";
                                            v426[2] = v424;
                                            v479 = InternalUtil.invokeMethodHandle();
                                            v479 = InternalUtil.spreadOf();
                                            v463 = NewGlobalRef(v479);
                                            v479 = sub_46EF4360ED20(a1, 70626, v463);
                                            // goto LABEL_359;
                                            // label LABEL_441:
                                            v432 = NativeSupport.exceptionOccurred();
                                        } else {
                                            // label LABEL_476:
                                            v432 = NativeSupport.raw(a1);
                                        }
                                        // label LABEL_477:
                                        if ((v432 instanceof Pl) == 0) {
                                            // goto LABEL_493;
                                        }
                                        // goto LABEL_385;
                                        // label LABEL_328:
                                        v306 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_355;
                                        // label LABEL_354:
                                        v306 = NativeSupport.raw(a1);
                                        // goto LABEL_355;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_328;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_328;
                                    }
                                    v305 = Object.lookup();
                                    // goto LABEL_328;
                                    v291 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_354;
                                    }
                                    v308 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v291 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_354;
                                    }
                                    NativeSupport.raw(a1, v308, 0, MethodHandles.Lookup.class);
                                    v291 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_354;
                                    }
                                    NativeSupport.raw(a1, v308, 1, String.class);
                                    v291 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_354;
                                    }
                                    NativeSupport.raw(a1, v308, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_328;
                                    }
                                    v315 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_328;
                                    }
                                    // goto LABEL_328;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_328;
                                    }
                                    v317 = env;
                                    if (self.findStatic == 0) {
                                        v306 = NativeSupport.raw(a1);
                                        // goto LABEL_355;
                                    }
                                    v470 = NativeSupport.raw(a1, "a");
                                    v305.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_328;
                                    }
                                    if (Pl.class == 0) {
                                        // goto LABEL_449;
                                    }
                                    v323 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_472;
                                    }
                                    v324 = NativeSupport.raw(a1, 3, Class.class, 0, v470, v315);
                                    v323 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_472;
                                    }
                                    NativeSupport.raw(a1, v324, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v329 = env;
                                    if (Long.TYPE == 0) {
                                        v342 = NativeSupport.raw(a1);
                                        // goto LABEL_473;
                                    }
                                    v331 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v324[1] = v331;
                                    v324[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_353;
                                    }
                                    v334 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_353;
                                    }
                                    v323 = env;
                                    if (Object.class != 0) {
                                        v336 = NativeSupport.raw(a1, 3, Object.class, 0, v324);
                                        v336[0] = v305;
                                        v336[1] = "\u00aa";
                                        v336[2] = v334;
                                        v479 = InternalUtil.invokeMethodHandle();
                                        v479 = InternalUtil.spreadOf();
                                        v462 = NewGlobalRef(v479);
                                        v479 = sub_46EF4360ED20(a1, 70623, v462);
                                        // goto LABEL_312;
                                        // label LABEL_353:
                                        v342 = NativeSupport.exceptionOccurred();
                                    } else {
                                        // label LABEL_472:
                                        v342 = NativeSupport.raw(a1);
                                    }
                                    // label LABEL_473:
                                    if ((v342 instanceof Pl) == 0) {
                                        // goto LABEL_493;
                                    }
                                    // goto LABEL_358;
                                    // label LABEL_271:
                                    v250 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_307;
                                    // label LABEL_306:
                                    v250 = NativeSupport.raw(a1);
                                    // goto LABEL_307;
                                    // label LABEL_490:
                                    v288 = NativeSupport.raw(a1);
                                } else {
                                    v288 = NativeSupport.raw(a1);
                                }
                                // label LABEL_491:
                                if ((v288 instanceof Pl) == 0) {
                                    // goto LABEL_493;
                                }
                                // goto LABEL_311;
                            }
                            arg0[0][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_244;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_251;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_251;
                            }
                            v116 = env;
                            if (Long.valueOf == 0) {
                                // goto LABEL_248;
                            }
                            if ((NativeSupport.hasException()) || (, v123 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , v288[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
                                // label LABEL_244:
                                v82 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_285;
                                }
                                if ((NativeSupport.raw(a1, v80, Pl.class)) != 0) {
                                    // goto LABEL_254;
                                }
                                if ((v80 instanceof Pl) == 0) {
                                    // goto LABEL_416;
                                }
                                // goto LABEL_310;
                            }
                            if (P.class == 0) {
                                // goto LABEL_251;
                            }
                            if (P.class == 0) {
                                // goto LABEL_251;
                            }
                            v116 = env;
                            if (P.d == 0) {
                                // label LABEL_248:
                                v229 = NativeSupport.raw(a1);
                                // goto LABEL_252;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_244;
                            }
                            if (((int)(NativeSupport.raw(a1, P.class, P.d, stack))) != 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_281;
                                }
                                // goto LABEL_281;
                                if (Integer.class == 0) {
                                    // goto LABEL_281;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_281;
                                }
                                v132 = env;
                                if (Integer.valueOf == 0) {
                                    // goto LABEL_277;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_273;
                                }
                                v478 = 2;
                                v133 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
                                if (arg0[0] == 0) {
                                    // goto LABEL_279;
                                }
                                arg0[0][0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_273;
                                }
                                if (arg0[0] == 0) {
                                    // label LABEL_279:
                                    v256 = env;
                                    if (NullPointerException.class != 0) {
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // label LABEL_281:
                                        v254 = NativeSupport.exceptionOccurred();
                                    } else {
                                        v254 = NativeSupport.raw(a1);
                                    }
                                    // goto LABEL_282;
                                }
                                arg0[0][0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_273;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_281;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_281;
                                }
                                v132 = env;
                                if (Long.valueOf == 0) {
                                    // goto LABEL_277;
                                }
                                if ((NativeSupport.hasException()) || (, v139 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , v485[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
                                    // label LABEL_273:
                                    v82 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_285;
                                    }
                                    if ((NativeSupport.raw(a1, v80, Pl.class)) != 0) {
                                        // goto LABEL_357;
                                    }
                                    if ((v80 instanceof Pl) == 0) {
                                        // goto LABEL_416;
                                    }
                                    // goto LABEL_384;
                                }
                                if (P.class == 0) {
                                    // goto LABEL_281;
                                }
                                if (P.class == 0) {
                                    // goto LABEL_281;
                                }
                                v132 = env;
                                if (P.d == 0) {
                                    // label LABEL_277:
                                    v254 = NativeSupport.raw(a1);
                                    // label LABEL_282:
                                    v82 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_285;
                                    }
                                    if ((NativeSupport.raw(a1, v254, Pl.class)) != 0) {
                                        // goto LABEL_357;
                                    }
                                    v259 = v254 instanceof Pl;
                                    // goto LABEL_378;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_281;
                                }
                                if (((int)(NativeSupport.raw(a1, P.class, P.d, stack))) != 0) {
                                    if (0 != 0) {
                                        // goto LABEL_50;
                                    }
                                    return false;
                                }
                            }
                            if (String.class == 0) {
                                // goto LABEL_213;
                            }
                            if (self.indexOf == 0) {
                                // goto LABEL_213;
                            }
                            if (arg0[0] == 0) {
                                // goto LABEL_210;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_213;
                            }
                            v144 = arg0[0].indexOf(v40, v104 + 1);
                        }
                        if (((int)v483) >= 0xFF) {
                        } else {
                            v145 = v483 + 1;
                        }
                        if (v144 < 0) {
                            // goto LABEL_170;
                        }
                    }
                    // goto LABEL_213;
                }
            }
            // label LABEL_210:
            // label LABEL_211:
            // goto LABEL_213;
        }
        // label LABEL_49:
        if (0 != 0) {
            // label LABEL_50:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3f3c2d60  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean d(Object[] arg0) {
            byte v7;
            byte v18;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v41;
            long v44;
            long v45;
            long v51;
            long v52;
            long v56;
            long v61;
            long v63;
            long v70;
            long v77;
            long v85;
            long v87;
            long v93;
            long v96;
            long v98;
            long v99;
            long v103;
            long v104;
            long v106;
            long v107;
            long v111;
            long v114;
            long v118;
            long v120;
            long v125;
            long v126;
            long v131;
            long v133;
            long v136;
            long v137;
            long v139;
            long v141;
            long v142;
            long v148;
            long v149;
            long v153;
            long v155;
            long v156;
            long v158;
            long v161;
            long v165;
            long v167;
            long v172;
            long v173;
            long v178;
            long v180;
            long v183;
            long v184;
            long v187;
            long v188;
            long v194;
            long v195;
            long v199;
            long v201;
            long v202;
            long v204;
            long v211;
            long v213;
            long v218;
            long v219;
            long v224;
            long v226;
            long v229;
            long v230;
            long v233;
            long v238;
            long v239;
            long v243;
            long v244;
            long v248;
            long v250;
            long v257;
            long v262;
            long v271;
            long v273;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v293;
            long v297;
            long v303;
            long v307;
            long v313;
            long v316;
            long v318;
            long v320;
            long v326;
            long v327;
            long v328;
            long v329;

        v328 = 0;
        if (arg0 == 0) {
            // goto LABEL_237;
        }
        if (arg0.length <= 0) {
            // goto LABEL_57;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_58:
            // label LABEL_59:
            // goto LABEL_238;
        }
        if (arg0[0] == 0) {
            // goto LABEL_237;
        }
        v327 = arg0[0].longValue();
        v328 = 1;
        if (arg0 == 0) {
            // goto LABEL_237;
        }
        if ((((int)v328) >= arg0.length) || (((int)v328) < 0)) {
            // goto LABEL_57;
        }
        v327 = arg0[v328];
        if ((v327 instanceof String) == 0) {
            // goto LABEL_59;
        }
        v328 = 2;
        if (arg0 == 0) {
            // goto LABEL_237;
        }
        if ((((int)v328) >= arg0.length) || (((int)v328) < 0)) {
            // label LABEL_57:
            // goto LABEL_238;
        }
        v327 = arg0[v328];
        v18 = v327 instanceof Integer;
        if (v18 == 0) {
            // goto LABEL_58;
        }
        if (v327 == 0) {
            // label LABEL_237:
            // label LABEL_238:
            return false;
        }
        v327 = v327.intValue();
        v24 = P.a ^ v327;
        if (((int)(NativeSupport.raw(70610, v329))) == 0) {
            v61 = Object.lookup();
            return false;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v61.findStatic();
            v77 = new Class[2];
            v77[0] = Long.TYPE;
            v77[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v61;
            v87[1] = "\u00aa";
            v87[2] = v85;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 70610, v93);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v326 = (int)(v36.booleanValue());
        if ((((int)v326) == 0) || (v327 < 0)) {
            return false;
        }
        v326 = v327;
        v327 = sub_46EF4360F510(a1, v327);
        if (NativeSupport.hasException()) {
            v39 = NativeSupport.exceptionOccurred();
            v41 = env;
            if ((NativeSupport.raw(a1, v39, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(70617, v329))) != 0) {
                    // goto LABEL_44;
                }
                // label LABEL_109:
                v104 = NativeSupport.exceptionOccurred();
                // label LABEL_139:
                v139 = env;
                if (Pl.class == 0) {
                    // goto LABEL_241;
                }
                if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                    // goto LABEL_242;
                }
                // goto LABEL_141;
                v44 = env;
                if (Class.class == 0) {
                    // goto LABEL_138;
                }
                v111 = NativeSupport.raw(a1, 3, Class.class, 0);
                v44 = env;
                // label LABEL_138:
                v104 = NativeSupport.raw(a1);
                // goto LABEL_139;
                NativeSupport.raw(a1, v111, 2, v114);
                if (methodType == 0) {
                    // goto LABEL_109;
                }
                v118 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                // goto LABEL_109;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_109;
                }
                v120 = env;
                if (self.findStatic == 0) {
                    v104 = NativeSupport.raw(a1);
                    // goto LABEL_139;
                }
                v316 = NativeSupport.raw(a1, "a");
                v103.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_109;
                }
                if (Pl.class == 0) {
                    // goto LABEL_276;
                }
                v125 = env;
                v126 = NativeSupport.raw(a1, 3, Class.class, 0, v316, v118, MethodHandles.Lookup.class);
                v125 = env;
                NativeSupport.raw(a1, v126, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_137;
                }
                v131 = env;
                if (Long.TYPE == 0) {
                    v137 = NativeSupport.raw(a1);
                    // goto LABEL_308;
                }
                v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v126[1] = v133;
                v126[2] = Long.TYPE;
                // label LABEL_137:
                // label LABEL_308:
                if ((v137 instanceof Pl) == 0) {
                    // goto LABEL_320;
                }
                // label LABEL_142:
                if (((int)(NativeSupport.raw(70619, v329))) != 0) {
                    // goto LABEL_143;
                }
                // label LABEL_159:
                v156 = NativeSupport.exceptionOccurred();
                // label LABEL_180:
                v139 = env;
                if (Pl.class == 0) {
                    // goto LABEL_241;
                }
                if ((NativeSupport.raw(a1, v156, Pl.class)) == 0) {
                    // goto LABEL_242;
                }
                // goto LABEL_182;
                v141 = env;
                if (Class.class == 0) {
                    // goto LABEL_179;
                }
                v158 = NativeSupport.raw(a1, 3, Class.class, 0);
                v141 = env;
                // label LABEL_179:
                v156 = NativeSupport.raw(a1);
                // goto LABEL_180;
                NativeSupport.raw(a1, v158, 2, v161);
                if (methodType == 0) {
                    // goto LABEL_159;
                }
                v165 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                // goto LABEL_159;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_159;
                }
                v167 = env;
                if (self.findStatic == 0) {
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_180;
                }
                v318 = NativeSupport.raw(a1, "a");
                v155.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                v172 = env;
                v173 = NativeSupport.raw(a1, 3, Class.class, 0, v318, v165, MethodHandles.Lookup.class);
                v172 = env;
                NativeSupport.raw(a1, v173, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_178;
                }
                v178 = env;
                if (Long.TYPE == 0) {
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_298;
                }
                v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v173[1] = v180;
                v173[2] = Long.TYPE;
                // label LABEL_178:
                // label LABEL_298:
                if ((v184 instanceof Pl) == 0) {
                    // goto LABEL_320;
                }
                // label LABEL_183:
                if (((int)(NativeSupport.raw(70621, v329))) != 0) {
                    // goto LABEL_184;
                }
                if (Object.class == 0) {
                    // goto LABEL_200;
                }
                if (lookup == 0) {
                    // goto LABEL_200;
                }
                v201 = Object.lookup();
                // goto LABEL_200;
                v187 = env;
                if (Class.class == 0) {
                    // goto LABEL_221;
                }
                v204 = NativeSupport.raw(a1, 3, Class.class, 0);
                v187 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_221;
                }
                NativeSupport.raw(a1, v204, 0, MethodHandles.Lookup.class);
                v187 = env;
                if (String.class == 0) {
                    // goto LABEL_221;
                }
                NativeSupport.raw(a1, v204, 1, String.class);
                v187 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_221;
                }
                NativeSupport.raw(a1, v204, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_200;
                }
                v211 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                // goto LABEL_200;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_200;
                }
                v213 = env;
                if (self.findStatic == 0) {
                    v202 = NativeSupport.raw(a1);
                    // goto LABEL_222;
                }
                v320 = NativeSupport.raw(a1, "a");
                v201.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                v218 = env;
                v219 = NativeSupport.raw(a1, 3, Class.class, 0, v320, v211, MethodHandles.Lookup.class);
                v218 = env;
                NativeSupport.raw(a1, v219, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_220:
                    v230 = NativeSupport.exceptionOccurred();
                    // goto LABEL_318;
                }
                v224 = env;
                if (Long.TYPE == 0) {
                    v230 = NativeSupport.raw(a1);
                    // goto LABEL_318;
                }
                v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v219[1] = v226;
                v219[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_220;
                }
                v229 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                v218 = env;
                v307 = NativeSupport.raw(a1, 3, Object.class, 0, v219);
                v307[0] = v201;
                v307[1] = "\u00aa";
                v307[2] = v229;
                v329 = InternalUtil.invokeMethodHandle();
                v329 = InternalUtil.spreadOf();
                v313 = NewGlobalRef(v329);
                v329 = sub_46EF4360ED20(a1, 70621, v313);
                // label LABEL_184:
                v187 = env;
                v188 = NativeSupport.raw(a1, 3, Object.class, 0);
                v188[0] = v184;
                if (Long.class == 0) {
                    // goto LABEL_200;
                }
                if (Long.class == 0) {
                    // goto LABEL_200;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_200;
                }
                v194 = Long.valueOf();
                v188[1] = v194;
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                v195 = Long.valueOf();
                v188[2] = v195;
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_200;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_200;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_200;
                }
                v199 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                if (v199 != 0) {
                    Throw();
                    // label LABEL_200:
                    v202 = NativeSupport.exceptionOccurred();
                    // goto LABEL_222;
                }
                v285 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_200;
                v202 = NativeSupport.raw(a1);
                // label LABEL_222:
                v139 = env;
                if ((NativeSupport.raw(a1, v202, Pl.class)) != 0) {
                    // goto LABEL_224;
                }
                // label LABEL_242:
                v244 = env;
                // goto LABEL_243;
                // label LABEL_241:
                NativeSupport.raw(a1);
                // goto LABEL_242;
                // label LABEL_221:
                v202 = NativeSupport.raw(a1);
                // goto LABEL_222;
                // goto LABEL_220;
                v230 = NativeSupport.raw(a1);
                // label LABEL_318:
                if ((v230 instanceof Pl) != 0) {
                    // goto LABEL_225;
                }
                // label LABEL_320:
                v244 = env;
                // goto LABEL_243;
                // goto LABEL_276;
                v172 = env;
                v287 = NativeSupport.raw(a1, 3, Object.class, 0, v173);
                v287[0] = v155;
                v287[1] = "\u00aa";
                v287[2] = v183;
                v329 = InternalUtil.invokeMethodHandle();
                v329 = InternalUtil.spreadOf();
                v293 = NewGlobalRef(v329);
                v329 = sub_46EF4360ED20(a1, 70619, v293);
                // label LABEL_143:
                v141 = env;
                v142 = NativeSupport.raw(a1, 3, Object.class, 0);
                v142[0] = v230;
                v148 = Long.valueOf();
                v142[1] = v148;
                v149 = Long.valueOf();
                v142[2] = v149;
                v153 = InternalUtil.invokeSpread();
                if (v153 != 0) {
                    Throw();
                } else {
                    v281 = env;
                    if (NullPointerException.class == 0) {
                        v156 = NativeSupport.raw(a1);
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_159;
                // goto LABEL_179;
                // goto LABEL_178;
                v184 = NativeSupport.raw(a1);
                // goto LABEL_298;
                // label LABEL_276:
                NativeSupport.exceptionOccurred();
                // goto LABEL_118;
                v125 = env;
                v297 = NativeSupport.raw(a1, 3, Object.class, 0, v126);
                v297[0] = v103;
                v297[1] = "\u00aa";
                v297[2] = v136;
                v329 = InternalUtil.invokeMethodHandle();
                v329 = InternalUtil.spreadOf();
                v303 = NewGlobalRef(v329);
                v329 = sub_46EF4360ED20(a1, 70617, v303);
                // label LABEL_44:
                v44 = env;
                v45 = NativeSupport.raw(a1, 3, Object.class, 0);
                v45[0] = v153;
                v51 = Long.valueOf();
                v45[1] = v51;
                v52 = Long.valueOf();
                v45[2] = v52;
                v56 = InternalUtil.invokeSpread();
                if (v56 != 0) {
                    Throw();
                } else {
                    v283 = env;
                    if (NullPointerException.class == 0) {
                        v104 = NativeSupport.raw(a1);
                        // goto LABEL_139;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_109;
                // goto LABEL_138;
                // goto LABEL_137;
                v137 = NativeSupport.raw(a1);
                // goto LABEL_308;
            }
            if ((v202 instanceof Pl) == 0) {
                // goto LABEL_242;
            }
            // label LABEL_141:
            // goto LABEL_142;
            // label LABEL_117:
            NativeSupport.raw(a1);
            // label LABEL_118:
            // goto LABEL_242;
        }
        if (((int)v202) >= 0xD5BD3392DA608A9F) {
            return false;
        }
        v327 = v327;
        if (String.class == 0) {
            // goto LABEL_112;
        }
        if (self.charAt == 0) {
            // goto LABEL_112;
        }
        if (v327 == 0) {
            v106 = env;
            if (NullPointerException.class == 0) {
                v107 = NativeSupport.raw(a1);
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_112:
            v107 = NativeSupport.exceptionOccurred();
            // label LABEL_113:
            v41 = env;
            if (Pl.class == 0) {
                // goto LABEL_117;
            }
            if ((NativeSupport.raw(a1, v107, Pl.class)) != 0) {
                // goto LABEL_141;
            }
            if ((v107 instanceof Pl) == 0) {
                // goto LABEL_242;
            }
            // goto LABEL_182;
        }
        v326 = v327.charAt(v327);
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        v327 = v326;
        // label LABEL_99:
        v99 = NativeSupport.exceptionOccurred();
        // goto LABEL_100;
        v98 = env;
        v326 = NativeSupport.raw(a1, v96, String.isLetterOrDigit, v326);
        return false;
        // goto LABEL_99;
        v99 = NativeSupport.raw(a1);
        // label LABEL_100:
        v41 = env;
        if (Pl.class == 0) {
            // goto LABEL_117;
        }
        if ((NativeSupport.raw(a1, v99, Pl.class)) != 0) {
            // label LABEL_182:
            // goto LABEL_183;
        }
        if ((v99 instanceof Pl) == 0) {
            // goto LABEL_242;
        }
        // label LABEL_224:
        // label LABEL_225:
        if (((int)(NativeSupport.raw(70624, v329))) == 0) {
            v248 = Object.lookup();
            return false;
            v250 = new Class[3];
            v250[0] = MethodHandles.Lookup.class;
            v250[1] = String.class;
            v250[2] = MethodType.class;
            v257 = MethodType.methodType();
            return false;
            v248.findStatic();
            return false;
            v262 = new Class[3];
            v262[0] = Object.class;
            v262[1] = Long.TYPE;
            v262[2] = Long.TYPE;
            v271 = MethodType.methodType();
            v273 = new Object[3];
            v273[0] = v248;
            v273[1] = "\u00aa";
            v273[2] = v271;
            v329 = InternalUtil.invokeMethodHandle();
            v329 = InternalUtil.spreadOf();
            v279 = NewGlobalRef(v329);
            v329 = sub_46EF4360ED20(a1, 70624, v279);
        }
        v233 = new Object[3];
        v233[0] = v99;
        v238 = Long.valueOf();
        v233[1] = v238;
        v239 = Long.valueOf();
        v233[2] = v239;
        v243 = InternalUtil.invokeSpread();
        if (v243 != 0) {
            v244 = env;
            // label LABEL_243:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_237;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f3c64c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f3c7ef0  ((JJ)I)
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
        if (P.class == 0) {
            // goto LABEL_138;
        }
        if (P.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (P.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= P.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (P.c[0] != 0) {
            // goto LABEL_7;
        }
        if (P.class == 0) {
            // goto LABEL_138;
        }
        if (P.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (P.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= P.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((P.b[0] != 0) && ((P.b[0] instanceof String) != 0)) {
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
                        v26 = P.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (P.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = P.b[0].toCharArray();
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
                        if (P.class == 0) {
                            break;
                        }
                        if (P.c == 0) {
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
                        if (P.c == 0) {
                            // goto LABEL_135;
                        }
                        P.c[(int)v6] = v50;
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

    // native EA: 0x46ef3f3c64d0  (()V)
    // lift confidence: low
    private static void a() {
            long v28;
            long v30;
            long v32;
            long v34;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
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
            long v78;
            long v79;
            long v80;
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            Object[] v117 = new Object[4];
            Object[] v119 = new Object[8];
            Object[] v122 = new Object[8];
            Object[] v125 = new Object[4];
            Object[] v126 = new Object[4];
            Object[] v127 = new Object[6];
            Object[] v128 = new Object[6];
            Object[] v129 = new Object[6];
            Object[] v130 = new Object[6];
            Object[] v131 = new Object[13];

        if (((int)(NativeSupport.raw(70627, v93))) != 0) {
            if (P.b == 0) {
                // goto LABEL_64;
            }
        } else {
            __rdtsc();
            v28 = NativeSupport.newString(&1900553);
            v93 = v28.intern();
            v30 = NewGlobalRef(v93);
            v93 = sub_46EF4360ED20(env, 70627, v30);
            if (P.b == 0) {
                // goto LABEL_64;
            }
        }
        P.b[0] = v93;
        if (((int)(NativeSupport.raw(70628, v92))) != 0) {
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&0x5B006900460024);
            v92 = v32.intern();
            v34 = NewGlobalRef(v92);
            v92 = sub_46EF4360ED20(env, 70628, v34);
        }
        P.b[1] = v92;
        if (((int)(NativeSupport.raw(70629, v91))) != 0) {
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x800370034);
            v91 = v35.intern();
            v37 = NewGlobalRef(v91);
            v91 = sub_46EF4360ED20(env, 70629, v37);
        }
        P.b[2] = v91;
        P.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(70630, v90))) != 0) {
            if (P.c != 0) {
                // goto LABEL_23;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(stack);
            v90 = v38.intern();
            v40 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 70630, v40);
            if (P.c != 0) {
                // label LABEL_23:
                P.c[3] = v90;
                if (((int)(NativeSupport.raw(70632, v89))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&0x47002B0003006F);
                    v89 = v41.intern();
                    v43 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 70632, v43);
                }
                P.b[4] = v89;
                if (((int)(NativeSupport.raw(70633, v88))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v44 = NativeSupport.newString(stack);
                    v88 = v44.intern();
                    v46 = NewGlobalRef(v88);
                    v88 = sub_46EF4360ED20(env, 70633, v46);
                }
                P.b[5] = v88;
                if (((int)(NativeSupport.raw(70634, v87))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x7100080026004A);
                    v87 = v47.intern();
                    v49 = NewGlobalRef(v87);
                    v87 = sub_46EF4360ED20(env, 70634, v49);
                }
                P.b[6] = v87;
                if (((int)(NativeSupport.raw(70635, v86))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x42003400650033);
                    v86 = v50.intern();
                    v52 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 70635, v52);
                }
                P.b[7] = v86;
                if (((int)(NativeSupport.raw(70636, v85))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v85 = v53.intern();
                    v55 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 70636, v55);
                }
                P.b[8] = v85;
                if (((int)(NativeSupport.raw(70637, v84))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v84 = v56.intern();
                    v58 = NewGlobalRef(v84);
                    v84 = sub_46EF4360ED20(env, 70637, v58);
                }
                P.b[9] = v84;
                if (((int)(NativeSupport.raw(70638, v83))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v83 = v59.intern();
                    v61 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 70638, v61);
                }
                P.b[10] = v83;
                if (((int)(NativeSupport.raw(70639, v82))) != 0) {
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
                    v62 = NativeSupport.newString(stack);
                    v82 = v62.intern();
                    v64 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 70639, v64);
                }
                P.b[11] = v82;
                if (((int)(NativeSupport.raw(70640, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v81 = v65.intern();
                    v67 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 70640, v67);
                }
                P.b[12] = v81;
                if (((int)(NativeSupport.raw(70641, v80))) != 0) {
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
                    v68 = NativeSupport.newString(stack);
                    v80 = v68.intern();
                    v70 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 70641, v70);
                }
                P.b[13] = v80;
                if (((int)(NativeSupport.raw(70642, v79))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v79 = v71.intern();
                    v73 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 70642, v73);
                }
                P.b[14] = v79;
                if (((int)(NativeSupport.raw(70643, v78))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v74 = NativeSupport.newString(stack);
                    v78 = v74.intern();
                    v76 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 70643, v76);
                }
                P.b[15] = v78;
                return;
            }
        }
        // label LABEL_64:
    }

    // native EA: 0x46ef3f3cb240  ((JJ)Ljava/lang/Class;)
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

        v53 = P.a(arg0);
        v54 = v53;
        if (P.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= P.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((P.b[0] == 0) || (v15 = P.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((P.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (P.class == 0) {
            // goto LABEL_41;
        }
        if (P.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (P.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, P.class, P.c);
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
        if (P.class == 0) {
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
        if (P.class == 0) {
            // goto LABEL_41;
        }
        if (P.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, P.class, P.b);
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

    // native EA: 0x46ef3f3c8db0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f3cba20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (P.class == 0) {
            // goto LABEL_4;
        }
        if (P.a == 0) {
            // goto LABEL_4;
        }
        v30 = P.a(arg0);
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
                if (P.class == 0) {
                    // goto LABEL_4;
                }
                if (P.b == 0) {
                    // goto LABEL_4;
                }
                v30 = P.b(v30);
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

    // native EA: 0x46ef3f3c9230  ((JJ)Ljava/lang/reflect/Field;)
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

        if (P.class == 0) {
            // goto LABEL_4;
        }
        if (P.a == 0) {
            // goto LABEL_4;
        }
        v150 = P.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (P.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= P.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (P.b[0] != 0) {
            v16 = P.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (P.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (P.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < P.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (P.c[0] != 0) {
                        v150 = P.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (P.c[0] != 0) {
                            v150 = P.c[0].substring(v151);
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
                            if (P.class == 0) {
                                // goto LABEL_4;
                            }
                            if (P.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = P.b(v150);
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
                            if (P.c[0] != 0) {
                                v150 = P.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (P.c[0] != 0) {
                                    v150 = P.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (P.c[0] != 0) {
                                        v150 = P.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = P.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (P.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = P.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (P.b == 0) {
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
                                                if (P.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                P.b[(int)v151] = v124;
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
                                                        if (P.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (P.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = P.b(v150);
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
                                            if (P.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = P.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(70644, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 70644, v94);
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
                                                if (((int)(NativeSupport.raw(70645, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 70645, v148);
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
                                            if (P.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = P.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = P.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (P.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (P.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = P.b(&0x206556AFA209F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = P.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (P.class == 0) {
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
        v108 = P.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (P.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = P.b[0].getKey();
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

    // native EA: 0x46ef3f3cbe00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f3cc580  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (P.class == 0) {
            // goto LABEL_4;
        }
        if (P.a == 0) {
            // goto LABEL_4;
        }
        v37 = P.a(arg0);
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
                if (P.class == 0) {
                    // goto LABEL_4;
                }
                if (P.b == 0) {
                    // goto LABEL_4;
                }
                v37 = P.b(v37);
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

    // native EA: 0x46ef3f3cc9e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (P.class == 0) {
            // goto LABEL_4;
        }
        if (P.a == 0) {
            // goto LABEL_4;
        }
        v315 = P.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (P.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (P.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= P.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((P.b[0] == 0) || (v16 = P.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = P.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (P.b[0] != 0) {
                v315 = P.b[0].getKey();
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
        if (P.class == 0) {
            // goto LABEL_4;
        }
        if (P.b == 0) {
            // goto LABEL_4;
        }
        v315 = P.b(v315);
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
                if (P.class == 0) {
                    // goto LABEL_4;
                }
                if (P.b == 0) {
                    // goto LABEL_4;
                }
                v315 = P.b(v315);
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
        if (P.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (P.a == 0) {
                // goto LABEL_4;
            }
            v315 = P.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(70654, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 70654, v105);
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
                v315 = P.b(&0x206556AFA209F);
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
                            if (P.class == 0) {
                                // goto LABEL_4;
                            }
                            if (P.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = P.b(v315);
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
                        if (P.b == 0) {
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
                        if (P.b == 0) {
                            // goto LABEL_289;
                        }
                        P.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(70657, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 70657, v172);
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
                        if (((int)(NativeSupport.raw(70658, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 70658, v197);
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
                        if (P.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = P.b[0].getName();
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
                        if (P.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = P.b[0].getName();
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
                                if (((int)(NativeSupport.raw(70660, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 70660, v223);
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
                        if (P.class == 0) {
                            // goto LABEL_4;
                        }
                        if (P.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = P.b(&0x206556AFA209F);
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
            if (P.class == 0) {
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

    // native EA: 0x46ef3f3cff00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 71)) > 0x2B) || (, !(_bittest64(&0x80000002001, (int)(v139 - 71))))) {
            if (((int)v139) != 210) {
                if (P.class == 0) {
                    // goto LABEL_19;
                }
                if (P.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (P.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, P.class, P.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (P.b == 0) {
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
                v139 = NativeSupport.raw(a1, P.class, P.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (P.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, P.class, P.a, arg4);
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
                                    if (v139 == 170) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 251) {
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
        if (P.class == 0) {
            // goto LABEL_19;
        }
        if (P.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, P.class, P.c, arg4);
        v20 = env;
        if (P.b == 0) {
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
        v139 = NativeSupport.raw(a1, P.class, P.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (P.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, P.class, P.a, arg4);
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
                            case 210:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 114:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 71:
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
        if (((int)(NativeSupport.raw(70649, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 70649, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(70650, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 70650, v111);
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
        if (((int)(NativeSupport.raw(70651, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 70651, v114);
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

    // native EA: 0x46ef3f3d1d10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = P.a(arg0);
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

    // native EA: 0x46ef3f3d2390  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (P.class == 0) {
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
        if (P.class == 0) {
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
        if (((int)(NativeSupport.raw(70646, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(&3080289);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 70646, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(70647, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 70647, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(70648, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 70648, v79);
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
            super.<init>(v86, P.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f3d3550  (()V)
    // lift confidence: high
    private static void _f8d7abdefe18f42220be4d320e06c90e() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            P.a = odd.Fe(v5.lookupClass());
            P.b = new Object[(int)16];
            P.c = new String[(int)16];
            P.a();
        }
    }

}
