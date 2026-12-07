package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/mw
public class mw {

    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public mw() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ce66e60  ((La/KR;)I)
    // lift confidence: low
    public static int b(KR arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v28;
            long v29;
            long v33;
            int v38;
            long v47;
            long v49;
            long v56;
            long v63;
            long v72;
            long v74;
            long v80;
            long v82;
            long v87;
            long v88;
            long v92;
            int v94;
            long v97;
            long v99;
            long v106;
            long v110;
            long v119;
            long v121;
            long v127;
            long v129;
            long v134;
            long v135;
            long v139;
            int v143;
            long v150;
            long v152;
            long v159;
            long v167;
            long v175;
            long v177;
            long v183;
            long v185;
            long v187;
            long v194;
            long v199;
            long v202;
            long v210;
            long v212;
            long v216;
            long v222;
            long v227;
            long v228;
            long v232;
            long v237;
            long v238;
            long v244;
            long v245;
            long v249;
            long v252;
            long v256;
            long v261;
            long v262;
            long v271;
            long v272;
            long v273;
            long v275;
            long v277;
            long v278;
            long v284;
            long v285;
            long v289;
            long v291;
            long v293;
            long v300;
            long v305;
            long v314;
            long v316;
            long v322;
            long v324;
            long v327;
            long v329;
            long v330;
            long v337;
            long v339;
            long v345;
            long v347;
            long v352;
            long v355;
            long v357;
            long v363;
            long v365;
            long v368;
            long v372;
            long v374;
            long v379;
            long v380;
            long v385;
            long v387;
            long v390;
            long v392;
            long v398;
            long v399;
            long v401;
            long v404;
            long v409;
            long v410;
            long v414;
            long v416;
            long v418;
            long v425;
            long v430;
            long v439;
            long v441;
            long v447;
            long v449;
            long v451;
            long v458;
            long v466;
            long v478;
            long v480;
            long v486;
            long v489;
            long v496;
            long v504;
            long v505;
            long v506;
            long v507;
            long v520;

        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = mw.a ^ 0x764C8BBF4A5C;
        if (((int)(NativeSupport.raw(29619, v504))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v150 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v152 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v152[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v152[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v152[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v159 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v150.findStatic();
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
            v167 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v167[0] = Long.TYPE;
            v167[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v175 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v177 = new Object[3];
            v177[0] = v150;
            v177[1] = "\u00f5";
            v177[2] = v175;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v504 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v504 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v183 = NewGlobalRef(v504);
            v504 = sub_46EF4360ED20(a1, 29619, v183);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v10 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v10[0] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v20 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v505 = (int)(v20.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(29620, v504))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v185 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v187 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v187[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v187[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v187[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v194 = MethodType.methodType();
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
            v185.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v199 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v202 = env;
            NativeSupport.raw(a1, v199, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v199[1] = Long.TYPE;
            v199[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v210 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v212 = new Object[3];
            v212[0] = v185;
            v212[1] = "T";
            v212[2] = v210;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v504 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v504 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v216 = NewGlobalRef(v504);
            v504 = sub_46EF4360ED20(a1, 29620, v216);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v23 = new Object[3];
        v23[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v28 = Long.valueOf();
        v23[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = Long.valueOf();
        v23[2] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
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
        if (v33 == 0) {
            // goto LABEL_371;
        }
        v506 = v33.iterator();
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
            if (v506 == 0) {
                // goto LABEL_371;
            }
            v505 = (int)(v506.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v505) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v506 == 0) {
                // goto LABEL_239;
            }
            v505 = v506.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CuF.class == 0) {
                // goto LABEL_4;
            }
            if ((v505 instanceof CuF) == 0) {
                // label LABEL_239:
                if (ClassCastException.class == 0) {
                    // goto LABEL_4;
                }
                // label LABEL_240:
                // goto LABEL_4;
            }
            if (mw.class == 0) {
                // goto LABEL_4;
            }
            if (mw.b == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v505 = mw.b * 1;
            if (((int)(NativeSupport.raw(29621, v504))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v47 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v49 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v49[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v49[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v49[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v56 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v520 = v47.findStatic();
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
                v63 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v63[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v63[1] = Long.TYPE;
                v63[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v72 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v74 = new Object[3];
                v74[0] = v47;
                v74[1] = "T";
                v74[2] = v72;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v504 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v504 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v80 = NewGlobalRef(v504);
                v504 = sub_46EF4360ED20(a1, 29621, v80);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v82 = new Object[3];
            v82[0] = v505;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v87 = Long.valueOf();
            v82[1] = v87;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v88 = Long.valueOf();
            v82[2] = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v92 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v506 = v92.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v507 = v505;
            if (v505 != 0) {
                // goto LABEL_206;
            }
            v94 = v505 + v506;
            v505 = 0;
            if (mw.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v506 = mw.b * v94;
            if (((int)(NativeSupport.raw(29622, v504))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v97 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v99 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v99[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v99[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v99[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v106 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v97.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v110 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v110[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v110[1] = Long.TYPE;
                v110[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v119 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v121 = new Object[3];
                v121[0] = v97;
                v121[1] = "T";
                v121[2] = v119;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v504 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v504 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v127 = NewGlobalRef(v504);
                v504 = sub_46EF4360ED20(a1, 29622, v127);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v129 = new Object[3];
            v129[0] = v505;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v134 = Long.valueOf();
            v129[1] = v134;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v135 = Long.valueOf();
            v129[2] = v135;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v139 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (mw.class == 0) {
                // goto LABEL_4;
            }
            if (mw.E == 0) {
                // goto LABEL_4;
            }
            v507 = mw.E(v139);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v38 = v506 + v507;
            v506 = v506 + v507;
            if (((int)v505) != 0) {
                break;
            }
            if (0 >= 0xFF) {
            } else {
                v143 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v505 = mw.b * v38;
        if (((int)(NativeSupport.raw(29623, v504))) == 0) {
            v291 = Object.lookup();
            v293 = new Class[3];
            v293[0] = MethodHandles.Lookup.class;
            v293[1] = String.class;
            v293[2] = MethodType.class;
            v300 = MethodType.methodType();
            v291.findStatic();
            v305 = new Class[3];
            v305[0] = Object.class;
            v305[1] = Long.TYPE;
            v305[2] = Long.TYPE;
            v314 = MethodType.methodType();
            v316 = new Object[3];
            v316[0] = v291;
            v316[1] = "T";
            v316[2] = v314;
            v504 = InternalUtil.invokeMethodHandle();
            v504 = InternalUtil.spreadOf();
            v322 = NewGlobalRef(v504);
            v504 = sub_46EF4360ED20(a1, 29623, v322);
            // goto LABEL_194;
            // goto LABEL_4;
        }
        // label LABEL_194:
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v222 = new Object[3];
        v222[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v227 = Long.valueOf();
        v222[1] = v227;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v228 = Long.valueOf();
        v222[2] = v228;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v232 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.E == 0) {
            // goto LABEL_4;
        }
        v506 = mw.E(v232);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        // label LABEL_206:
        v505 = v506 + v505;
        if (((int)(NativeSupport.raw(29624, v504))) != 0) {
            // goto LABEL_207;
        }
        if (Object.class == 0) {
            // goto LABEL_244;
        }
        if (lookup == 0) {
            // goto LABEL_244;
        }
        v271 = Object.lookup();
        // goto LABEL_244;
        v329 = env;
        if (Class.class == 0) {
            // goto LABEL_324;
        }
        v330 = NativeSupport.raw(a1, 3, Class.class, 0);
        v329 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v330, 0, MethodHandles.Lookup.class);
        v329 = env;
        if (String.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v330, 1, String.class);
        v329 = env;
        if (MethodType.class == 0) {
            // goto LABEL_324;
        }
        NativeSupport.raw(a1, v330, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_244;
        }
        v337 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        // goto LABEL_244;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_244;
        }
        v339 = env;
        if (self.findStatic == 0) {
            v272 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        NativeSupport.raw(a1, "a");
        v271.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (Boolean.class == 0) {
            // goto LABEL_244;
        }
        v345 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_433;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v329 = env;
        if (Class.class == 0) {
            // label LABEL_324:
            v272 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v347 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_244:
            v272 = NativeSupport.exceptionOccurred();
            // label LABEL_245:
            v275 = env;
            if (Pl.class == 0) {
                // goto LABEL_294;
            }
            if ((NativeSupport.raw(a1, v272, Pl.class)) == 0) {
                // goto LABEL_295;
            }
            // label LABEL_247:
            if (((int)(NativeSupport.raw(29625, v504))) != 0) {
                // goto LABEL_248;
            }
            if (Object.class == 0) {
                // goto LABEL_355;
            }
            if (lookup == 0) {
                // goto LABEL_355;
            }
            v324 = Object.lookup();
            // goto LABEL_355;
            v277 = env;
            if (Class.class == 0) {
                // goto LABEL_350;
            }
            v365 = NativeSupport.raw(a1, 3, Class.class, 0);
            v277 = env;
            // label LABEL_350:
            v399 = NativeSupport.raw(a1);
            // goto LABEL_356;
            NativeSupport.raw(a1, v365, 2, v368);
            if (methodType == 0) {
                // goto LABEL_355;
            }
            v372 = Object.methodType();
            // goto LABEL_355;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_355;
            }
            v374 = env;
            if (self.findStatic == 0) {
                v399 = NativeSupport.raw(a1);
                // goto LABEL_356;
            }
            v496 = NativeSupport.raw(a1, "a");
            v324.findStatic();
            if (Pl.class == 0) {
                v273 = NativeSupport.exceptionOccurred();
                // goto LABEL_295;
            }
            v379 = env;
            v380 = NativeSupport.raw(a1, 3, Class.class, 0, v496, v372, MethodHandles.Lookup.class);
            v379 = env;
            NativeSupport.raw(a1, v380, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_349;
            }
            v385 = env;
            if (Long.TYPE == 0) {
                v398 = NativeSupport.raw(a1);
                // goto LABEL_436;
            }
            v387 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v380[1] = v387;
            v380[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_349;
            }
            v390 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_349;
            }
            v379 = env;
            v392 = NativeSupport.raw(a1, 3, Object.class, 0, v380);
            v392[0] = v324;
            v392[1] = "\u00f5";
            v392[2] = v390;
            v504 = InternalUtil.invokeMethodHandle();
            v504 = InternalUtil.spreadOf();
            v489 = NewGlobalRef(v504);
            v504 = sub_46EF4360ED20(a1, 29625, v489);
            // label LABEL_248:
            v277 = env;
            v278 = NativeSupport.raw(a1, 3, Object.class, 0);
            v278[0] = v272;
            v284 = Long.valueOf();
            v278[1] = v284;
            v285 = Long.valueOf();
            v278[2] = v285;
            v289 = InternalUtil.invokeSpread();
            if (v289 != 0) {
                Throw();
            } else {
                v401 = env;
                if (NullPointerException.class == 0) {
                    v399 = NativeSupport.raw(a1);
                    // label LABEL_356:
                    v327 = env;
                    if ((NativeSupport.raw(a1, v399, Pl.class)) != 0) {
                        // goto LABEL_358;
                    }
                    // goto LABEL_295;
                    // label LABEL_373:
                    NativeSupport.raw(a1);
                    // goto LABEL_295;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_355:
            v399 = NativeSupport.exceptionOccurred();
            // goto LABEL_356;
            // goto LABEL_350;
            // label LABEL_349:
            v398 = NativeSupport.exceptionOccurred();
            // label LABEL_436:
            if ((v398 instanceof Pl) == 0) {
                Throw(v398);
                // goto LABEL_4;
            }
            // goto LABEL_359;
            v398 = NativeSupport.raw(a1);
            // goto LABEL_436;
            v273 = NativeSupport.exceptionOccurred();
            v275 = env;
            if ((NativeSupport.raw(a1, v273, Pl.class)) != 0) {
                // label LABEL_358:
                // label LABEL_359:
                if (((int)(NativeSupport.raw(29626, v504))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v416 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v418 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v418[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v418[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v418[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v425 = MethodType.methodType();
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
                    v416.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v430 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v430[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v430[1] = Long.TYPE;
                    v430[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v439 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v441 = new Object[3];
                    v441[0] = v416;
                    v441[1] = "\u00f5";
                    v441[2] = v439;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v504 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v504 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v447 = NewGlobalRef(v504);
                    v504 = sub_46EF4360ED20(a1, 29626, v447);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v404 = new Object[3];
                v404[0] = v273;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v409 = Long.valueOf();
                v404[1] = v409;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v410 = Long.valueOf();
                v404[2] = v410;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v414 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v414 != 0) {
                    Throw();
                    // goto LABEL_4;
                }
                // label LABEL_371:
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_240;
            }
            // label LABEL_295:
            Throw(v273);
            // goto LABEL_4;
            // label LABEL_294:
            NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        v345 = env;
        if (Long.TYPE == 0) {
            // label LABEL_433:
            v272 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v352 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v347[0] = v352;
        v347[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_244;
        }
        v355 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        v329 = env;
        if (Object.class == 0) {
            // goto LABEL_324;
        }
        v357 = NativeSupport.raw(a1, 3, Object.class, 0, v347, v337);
        v357[0] = v271;
        v357[1] = "\u00f5";
        v357[2] = v355;
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_244;
        }
        v504 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_244;
        }
        v504 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        v363 = NewGlobalRef(v504);
        v504 = sub_46EF4360ED20(a1, 29624, v363);
        // label LABEL_207:
        v237 = env;
        if (Object.class == 0) {
            v273 = NativeSupport.raw(a1);
            v327 = env;
            if (Pl.class == 0) {
                // goto LABEL_373;
            }
            if ((NativeSupport.raw(a1, v273, Pl.class)) == 0) {
                // goto LABEL_295;
            }
            // goto LABEL_247;
        }
        v238 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_244;
        }
        if (Long.class == 0) {
            // goto LABEL_244;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_244;
        }
        v244 = Long.valueOf();
        v238[0] = v244;
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        v245 = Long.valueOf();
        v238[1] = v245;
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_244;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_244;
        }
        v249 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (Boolean.class == 0) {
            // goto LABEL_244;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_244;
        }
        v506 = (int)(v249.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_244;
        }
        if (((int)v506) != 0) {
            v506 = v505 == 0;
            if (((int)(NativeSupport.raw(29627, v504))) != 0) {
                // label LABEL_222:
                v252 = new Object[3];
                v256 = Boolean.valueOf();
                v252[0] = v256;
                v261 = Long.valueOf();
                v252[1] = v261;
                v262 = Long.valueOf();
                v252[2] = v262;
                InternalUtil.invokeSpread();
                // goto LABEL_234;
            } else {
                v449 = Object.lookup();
                v451 = new Class[3];
                v451[0] = MethodHandles.Lookup.class;
                v451[1] = String.class;
                v451[2] = MethodType.class;
                v458 = MethodType.methodType();
                v449.findStatic();
                v466 = new Class[3];
                v466[0] = Boolean.TYPE;
                v466[1] = Long.TYPE;
                v466[2] = Long.TYPE;
                v478 = MethodType.methodType();
                v480 = new Object[3];
                v480[0] = v449;
                v480[1] = "\u00f5";
                v480[2] = v478;
                v504 = InternalUtil.invokeMethodHandle();
                v504 = InternalUtil.spreadOf();
                v486 = NewGlobalRef(v504);
                v504 = sub_46EF4360ED20(a1, 29627, v486);
                // goto LABEL_222;
            }
            // label LABEL_4:
            if (0 != 0) {
                PopLocalFrame(0);
            }
        } else {
            // label LABEL_234:
            if (0 != 0) {
                PopLocalFrame(0);
            }
        }
            return PopLocalFrame(0);
    }

    // native EA: 0x46ef3ce6c8d0  (()I)
    // lift confidence: low
    public static int g() {
            long v5;
            long v7;
            long v12;
            long v13;
            long v17;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v61;
            long v62;
            long v66;
            int v70;
            int v71;
            long v82;
            long v84;
            long v91;
            long v99;
            long v107;
            long v109;
            long v115;
            long v117;
            long v119;
            long v126;
            long v131;
            long v137;
            long v140;
            long v142;
            long v146;
            long v148;
            long v150;
            long v157;
            long v162;
            long v165;
            long v173;
            long v175;
            long v179;
            long v181;
            long v183;
            long v190;
            long v195;
            long v198;
            long v206;
            long v208;
            long v212;
            long v214;
            long v216;
            long v223;
            long v228;
            long v237;
            long v239;
            long v243;
            long v259;
            long v260;
            long v261;
            long v262;

        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v5 = mw.a ^ 0x37215E86EA48;
        if (((int)(NativeSupport.raw(29628, v259))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v82 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v84 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v84[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v84[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v84[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v82.findStatic();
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
            v99 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v99[0] = Long.TYPE;
            v99[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v109 = new Object[3];
            v109[0] = v82;
            v109[1] = "\u00f5";
            v109[2] = v107;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v115 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 29628, v115);
        }
        v7 = new Object[2];
        v12 = Long.valueOf();
        v7[0] = v12;
        v13 = Long.valueOf();
        v7[1] = v13;
        v17 = InternalUtil.invokeSpread();
        v261 = (int)(v17.booleanValue());
        if (((int)(NativeSupport.raw(29629, v259))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v117 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v119 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v119[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v119[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v119[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v126 = MethodType.methodType();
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
            v260 = v117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v131 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v137 = GetStaticObjectField(Long.class);
            v131[0] = v137;
            v131[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v140 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v142 = new Object[3];
            v142[0] = v117;
            v142[1] = "H";
            v142[2] = v140;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v146 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 29629, v146);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(29630, v259))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v148 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v150 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v150[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v150[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v150[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v157 = MethodType.methodType();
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
            v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v162 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v165 = env;
            NativeSupport.raw(a1, v162, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v162[1] = Long.TYPE;
            v162[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v173 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v175 = new Object[3];
            v175[0] = v148;
            v175[1] = "T";
            v175[2] = v173;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v179 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 29630, v179);
        }
        v32 = new Object[3];
        v32[0] = v30;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(29631, v259))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v181 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v183 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v183[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v183[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v183[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v190 = MethodType.methodType();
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
            v181.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v195 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v198 = env;
            NativeSupport.raw(a1, v195, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v195[1] = Long.TYPE;
            v195[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v206 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v208 = new Object[3];
            v208[0] = v181;
            v208[1] = "T";
            v208[2] = v206;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v212 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 29631, v212);
        }
        v44 = new Object[3];
        v44[0] = v42;
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(29632, v259))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v214 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v216 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v216[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v216[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v216[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v223 = MethodType.methodType();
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
            v260 = v214.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v228 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v228[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v228[1] = Long.TYPE;
            v228[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v237 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v239 = new Object[3];
            v239[0] = v214;
            v239[1] = "T";
            v239[2] = v237;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v259 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v243 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 29632, v243);
        }
        v56 = new Object[3];
        v56[0] = v54;
        v61 = Long.valueOf();
        v56[1] = v61;
        v62 = Long.valueOf();
        v56[2] = v62;
        v66 = InternalUtil.invokeSpread();
        if (v66 != 0) {
            v262 = v66.iterator();
            while (1) {
                if (self.hasNext == 0) {
                    break;
                }
                if (v262 == 0) {
                    // goto LABEL_222;
                }
                v261 = (int)(v262.hasNext());
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v261) == 0) {
                    v261 = 1;
                    // label LABEL_220:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return 0;
                }
                if (self.next == 0) {
                    break;
                }
                if (v262 == 0) {
                    // goto LABEL_222;
                }
                v261 = v262.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Pg.class == 0) {
                    break;
                }
                if ((v261 instanceof Pg) == 0) {
                    // goto LABEL_224;
                }
                if (mw.class == 0) {
                    break;
                }
                if (mw.b == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                v261 = mw.b * 1;
                v262 = v261;
                if (v261 != 0) {
                    // goto LABEL_220;
                }
                v262 = mw.E(v261);
                v71 = v261 + v262;
                v261 = 0;
                if (0 >= 0xFF) {
                } else {
                    ++v70;
                }
                continue;
                break;
            }
        } else {
            // label LABEL_222:
            // label LABEL_224:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ce6f760  ((La/Pg;)I)
    // lift confidence: low
    public static int E(Pg arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            byte v21;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            int v37;
            long v40;
            long v42;
            long v49;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v77;
            long v79;
            long v85;
            long v87;
            long v93;
            long v95;
            long v101;
            long v105;
            long v107;
            long v113;
            long v222;
            long v227;
            long v228;
            long v232;
            long v235;
            long v240;
            long v241;
            long v245;
            long v247;
            long v250;
            long v256;
            long v259;
            long v262;
            long v270;
            long v272;
            long v278;
            long v290;
            long v293;
            long v298;
            long v304;
            long v307;
            long v316;
            long v318;
            long v322;
            long v326;
            long v329;
            long v335;
            long v342;
            long v345;
            long v354;
            long v356;
            long v360;
            long v363;
            long v368;
            long v369;
            long v373;
            long v378;
            long v384;
            long v393;
            long v402;
            long v404;
            long v410;
            long v412;
            long v417;
            long v418;
            long v422;
            long v427;
            long v433;
            long v442;
            long v451;
            long v453;
            long v459;
            long v461;
            long v466;
            long v467;
            long v471;
            long v475;
            long v477;
            long v483;
            long v488;
            long v497;
            long v499;
            long v505;
            long v507;
            long v513;
            long v514;
            long v518;
            long v520;
            long v527;
            long v532;
            long v541;
            long v543;
            long v547;
            long v550;
            long v555;
            long v556;
            long v560;
            long v584;
            long v585;
            long v587;
            long v588;
            long v589;
            long v590;
            long v592;
            long v594;
            long v595;

        if (((int)(NativeSupport.raw(29633, v584))) == 0) {
            v40 = Object.lookup();
            return 0;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v57 = new Class[2];
            v63 = GetStaticObjectField(Long.class);
            v57[0] = v63;
            v57[1] = Long.TYPE;
            v66 = MethodType.methodType();
            v68 = new Object[3];
            v68[0] = v40;
            v68[1] = "\u00f5";
            v68[2] = v66;
            v584 = InternalUtil.invokeMethodHandle();
            v584 = InternalUtil.spreadOf();
            v74 = NewGlobalRef(v584);
            v584 = sub_46EF4360ED20(a1, 29633, v74);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v21 = v19.booleanValue();
        return 0;
        if (((int)(NativeSupport.raw(29635, v584))) != 0) {
            // goto LABEL_20;
        }
        if (Object.class == 0) {
            // goto LABEL_66;
        }
        if (lookup == 0) {
            // goto LABEL_66;
        }
        v76 = Object.lookup();
        // goto LABEL_66;
        v23 = env;
        if (Class.class == 0) {
            // goto LABEL_93;
        }
        v79 = NativeSupport.raw(a1, 3, Class.class, 0);
        v23 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_93;
        }
        NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
        v23 = env;
        if (String.class == 0) {
            // goto LABEL_93;
        }
        NativeSupport.raw(a1, v79, 1, String.class);
        v23 = env;
        if (MethodType.class == 0) {
            // goto LABEL_93;
        }
        NativeSupport.raw(a1, v79, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_66;
        }
        v85 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        // goto LABEL_66;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_66;
        }
        v87 = env;
        if (self.findStatic == 0) {
            v77 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        NativeSupport.raw(a1, "a");
        v76.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (Boolean.class == 0) {
            // goto LABEL_66;
        }
        v93 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_206;
        }
        v590 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v23 = env;
        if (Class.class == 0) {
            // goto LABEL_93;
        }
        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_93;
        }
        NativeSupport.raw(a1, v95, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_66:
            v77 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v93 = env;
        v101 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v95[1] = v101;
        v95[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_66;
        }
        v105 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_93;
        }
        v107 = NativeSupport.raw(a1, 3, Object.class, 0, v95, v85);
        v107[0] = v76;
        v107[1] = "T";
        v107[2] = v105;
        if (InternalUtil.class == 0) {
            // goto LABEL_66;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_66;
        }
        v584 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_66;
        }
        v584 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        v113 = NewGlobalRef(v584);
        v584 = sub_46EF4360ED20(a1, 29635, v113);
        // label LABEL_20:
        v23 = env;
        if (Object.class == 0) {
            // label LABEL_93:
            v77 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v24 = NativeSupport.raw(a1, 3, Object.class, 0);
        v24[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_66;
        }
        if (Long.class == 0) {
            // goto LABEL_66;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_66;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        v31 = Long.valueOf();
        v24[2] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_66;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_66;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_66;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (Boolean.class == 0) {
            // goto LABEL_66;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_66;
        }
        v37 = v35.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_66;
        }
        if (v21 != 0) {
            if (v37 != 0) {
                return 0;
            }
        }
        if (((int)(NativeSupport.raw(29638, v584))) == 0) {
            v245 = Object.lookup();
            return 0;
            v247 = new Class[3];
            v250 = env;
            NativeSupport.raw(a1, v247, 0, MethodHandles.Lookup.class);
            v247[1] = String.class;
            v247[2] = MethodType.class;
            v256 = MethodType.methodType();
            v245.findStatic();
            return 0;
            v259 = new Class[3];
            v262 = env;
            NativeSupport.raw(a1, v259, 0, Object.class);
            v259[1] = Long.TYPE;
            v259[2] = Long.TYPE;
            v270 = MethodType.methodType();
            v272 = new Object[3];
            v272[0] = v245;
            v272[1] = "T";
            v272[2] = v270;
            v584 = InternalUtil.invokeMethodHandle();
            v584 = InternalUtil.spreadOf();
            v278 = NewGlobalRef(v584);
            v584 = sub_46EF4360ED20(a1, 29638, v278);
        }
        v222 = new Object[3];
        v222[0] = arg0;
        v227 = Long.valueOf();
        v222[1] = v227;
        v228 = Long.valueOf();
        v222[2] = v228;
        v232 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(29639, v584))) == 0) {
            v585 = Object.lookup();
            return 0;
            v290 = new Class[3];
            v293 = env;
            NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
            v290[1] = String.class;
            v290[2] = MethodType.class;
            v298 = MethodType.methodType();
            v588 = v585.findStatic();
            v304 = new Class[3];
            v307 = env;
            NativeSupport.raw(a1, v304, 0, Object.class);
            v304[1] = Long.TYPE;
            v304[2] = Long.TYPE;
            v316 = MethodType.methodType();
            v318 = new Object[3];
            v318[0] = v585;
            v318[1] = "T";
            v318[2] = v316;
            v584 = InternalUtil.invokeMethodHandle();
            v584 = InternalUtil.spreadOf();
            v322 = NewGlobalRef(v584);
            v584 = sub_46EF4360ED20(a1, 29639, v322);
        }
        v235 = new Object[3];
        v235[0] = v232;
        v240 = Long.valueOf();
        v235[1] = v240;
        v241 = Long.valueOf();
        v235[2] = v241;
        v326 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(29640, v584))) == 0) {
            v585 = Object.lookup();
            v329 = new Class[3];
            v329[0] = MethodHandles.Lookup.class;
            v329[1] = String.class;
            v329[2] = MethodType.class;
            v335 = MethodType.methodType();
            v587 = v585.findStatic();
            v342 = new Class[3];
            v345 = env;
            NativeSupport.raw(a1, v342, 0, Object.class);
            v342[1] = Long.TYPE;
            v342[2] = Long.TYPE;
            v354 = MethodType.methodType();
            v356 = new Object[3];
            v356[0] = v585;
            v356[1] = "T";
            v356[2] = v354;
            v584 = InternalUtil.invokeMethodHandle();
            v584 = InternalUtil.spreadOf();
            v360 = NewGlobalRef(v584);
            v584 = sub_46EF4360ED20(a1, 29640, v360);
        }
        v363 = new Object[3];
        v363[0] = v326;
        v368 = Long.valueOf();
        v363[1] = v368;
        v369 = Long.valueOf();
        v363[2] = v369;
        v373 = InternalUtil.invokeSpread();
        v587 = v373.intValue();
        if (((int)(NativeSupport.raw(29641, v584))) == 0) {
            v585 = Object.lookup();
            return 0;
            v378 = new Class[3];
            v378[0] = MethodHandles.Lookup.class;
            v378[1] = String.class;
            v378[2] = MethodType.class;
            v384 = MethodType.methodType();
            v585 = v585.findStatic();
            v393 = new Class[3];
            v393[0] = Object.class;
            v393[1] = Long.TYPE;
            v393[2] = Long.TYPE;
            v402 = MethodType.methodType();
            v404 = new Object[3];
            v404[0] = v585;
            v404[1] = "T";
            v404[2] = v402;
            v584 = InternalUtil.invokeMethodHandle();
            v584 = InternalUtil.spreadOf();
            v410 = NewGlobalRef(v584);
            v584 = sub_46EF4360ED20(a1, 29641, v410);
        }
        v412 = new Object[3];
        v412[0] = arg0;
        v417 = Long.valueOf();
        v412[1] = v417;
        v418 = Long.valueOf();
        v412[2] = v418;
        v422 = InternalUtil.invokeSpread();
        v589 = v422.intValue();
        if (((int)(NativeSupport.raw(29642, v584))) == 0) {
            v585 = Object.lookup();
            return 0;
            v427 = new Class[3];
            v427[0] = MethodHandles.Lookup.class;
            v427[1] = String.class;
            v427[2] = MethodType.class;
            v433 = MethodType.methodType();
            v585 = v585.findStatic();
            v442 = new Class[3];
            v442[0] = Object.class;
            v442[1] = Long.TYPE;
            v442[2] = Long.TYPE;
            v451 = MethodType.methodType();
            v453 = new Object[3];
            v453[0] = v585;
            v453[1] = "T";
            v453[2] = v451;
            v584 = InternalUtil.invokeMethodHandle();
            v584 = InternalUtil.spreadOf();
            v459 = NewGlobalRef(v584);
            v584 = sub_46EF4360ED20(a1, 29642, v459);
        }
        v461 = new Object[3];
        v461[0] = arg0;
        v466 = Long.valueOf();
        v461[1] = v466;
        v467 = Long.valueOf();
        v461[2] = v467;
        v471 = InternalUtil.invokeSpread();
        v594 = v471.intValue();
        if (((int)(NativeSupport.raw(29643, v584))) == 0) {
            v475 = Object.lookup();
            return 0;
            v477 = new Class[3];
            v477[0] = MethodHandles.Lookup.class;
            v477[1] = String.class;
            v477[2] = MethodType.class;
            v483 = MethodType.methodType();
            v585 = v475.findStatic();
            return 0;
            v488 = new Class[3];
            v488[0] = Object.class;
            v488[1] = Long.TYPE;
            v488[2] = Long.TYPE;
            v497 = MethodType.methodType();
            v499 = new Object[3];
            v499[0] = v475;
            v499[1] = "T";
            v499[2] = v497;
            v584 = InternalUtil.invokeMethodHandle();
            v584 = InternalUtil.spreadOf();
            v505 = NewGlobalRef(v584);
            v584 = sub_46EF4360ED20(a1, 29643, v505);
        }
        v507 = new Object[3];
        v507[0] = arg0;
        v513 = Long.valueOf();
        v507[1] = v513;
        v514 = Long.valueOf();
        v507[2] = v514;
        v592 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(29644, v584))) == 0) {
            v518 = Object.lookup();
            return 0;
            v520 = new Class[3];
            v520[0] = MethodHandles.Lookup.class;
            v520[1] = String.class;
            v520[2] = MethodType.class;
            v527 = MethodType.methodType();
            return 0;
            v595 = v518.findStatic();
            return 0;
            v532 = new Class[3];
            v532[0] = Object.class;
            v532[1] = Long.TYPE;
            v532[2] = Long.TYPE;
            v541 = MethodType.methodType();
            v543 = new Object[3];
            v543[0] = v518;
            v543[1] = "T";
            v543[2] = v541;
            v584 = InternalUtil.invokeMethodHandle();
            v584 = InternalUtil.spreadOf();
            v547 = NewGlobalRef(v584);
            v584 = sub_46EF4360ED20(a1, 29644, v547);
        }
        v550 = new Object[3];
        v550[0] = v592;
        v555 = Long.valueOf();
        v550[1] = v555;
        v556 = Long.valueOf();
        v550[2] = v556;
        v560 = InternalUtil.invokeSpread();
        if (v560 != 0) {
            v560.hashCode();
            return 0;
        }
        // goto LABEL_482;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ce75d80  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ce75d90  ((JJ)I)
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
        if (mw.class == 0) {
            // goto LABEL_138;
        }
        if (mw.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mw.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= mw.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (mw.d[0] != 0) {
            // goto LABEL_7;
        }
        if (mw.class == 0) {
            // goto LABEL_138;
        }
        if (mw.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (mw.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= mw.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((mw.c[0] != 0) && ((mw.c[0] instanceof String) != 0)) {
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
                    v62 = ((-12) + ((v5 >> 35) & 0x7F)) + ((((-12) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = mw.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (mw.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = mw.c[0].toCharArray();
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
                        if (mw.class == 0) {
                            break;
                        }
                        if (mw.d == 0) {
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
                        if (mw.d == 0) {
                            // goto LABEL_135;
                        }
                        mw.d[(int)v6] = v50;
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

    // native EA: 0x46ef3ce76db0  (()V)
    // lift confidence: low
    private static void a() {
            long v40;
            long v42;
            long v44;
            long v46;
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
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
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
            long v193;
            long v194;
            long v195;
            long v196;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            Object[] v291 = new Object[3];
            Object[] v293 = new Object[3];
            Object[] v295 = new Object[4];
            Object[] v297 = new Object[4];
            Object[] v299 = new Object[5];
            Object[] v302 = new Object[5];
            Object[] v304 = new Object[7];
            Object[] v307 = new Object[8];
            Object[] v310 = new Object[8];
            Object[] v313 = new Object[4];
            Object[] v314 = new Object[4];
            Object[] v315 = new Object[6];
            Object[] v316 = new Object[6];
            Object[] v317 = new Object[6];
            Object[] v318 = new Object[6];
            Object[] v319 = new Object[6];
            Object[] v320 = new Object[6];
            Object[] v321 = new Object[6];
            Object[] v322 = new Object[6];
            Object[] v323 = new Object[6];
            Object[] v324 = new Object[6];
            Object[] v325 = new Object[6];
            Object[] v326 = new Object[6];
            Object[] v327 = new Object[6];
            Object[] v328 = new Object[6];
            Object[] v329 = new Object[6];
            Object[] v330 = new Object[11];

        if (((int)(NativeSupport.raw(29645, v232))) != 0) {
            if (mw.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x7500000045001B);
            v232 = v44.intern();
            v46 = NewGlobalRef(v232);
            v232 = sub_46EF4360ED20(env, 29645, v46);
            if (mw.c != 0) {
                // label LABEL_7:
                mw.c[0] = v232;
                if (((int)(NativeSupport.raw(29646, v231))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x32003000240041);
                    v231 = v48.intern();
                    v50 = NewGlobalRef(v231);
                    v231 = sub_46EF4360ED20(env, 29646, v50);
                }
                mw.c[1] = v231;
                if (((int)(NativeSupport.raw(29647, v230))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x790019005B0042);
                    v230 = v51.intern();
                    v53 = NewGlobalRef(v230);
                    v230 = sub_46EF4360ED20(env, 29647, v53);
                }
                mw.c[2] = v230;
                if (((int)(NativeSupport.raw(29648, v229))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x1F001B00280012);
                    v229 = v54.intern();
                    v56 = NewGlobalRef(v229);
                    v229 = sub_46EF4360ED20(env, 29648, v56);
                }
                mw.c[3] = v229;
                if (((int)(NativeSupport.raw(29649, v228))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v228 = v57.intern();
                    v59 = NewGlobalRef(v228);
                    v228 = sub_46EF4360ED20(env, 29649, v59);
                }
                mw.c[4] = v228;
                if (((int)(NativeSupport.raw(29650, v227))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x5A000A00190053);
                    v227 = v60.intern();
                    v62 = NewGlobalRef(v227);
                    v227 = sub_46EF4360ED20(env, 29650, v62);
                }
                mw.c[5] = v227;
                mw.c[6] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(29651, v226))) != 0) {
                    if (mw.d != 0) {
                        // goto LABEL_32;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v226 = v63.intern();
                    v65 = NewGlobalRef(v226);
                    v226 = sub_46EF4360ED20(env, 29651, v65);
                    if (mw.d != 0) {
                        // label LABEL_32:
                        mw.d[6] = v226;
                        if (((int)(NativeSupport.raw(29652, v225))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x66006B00020047);
                            v225 = v66.intern();
                            v68 = NewGlobalRef(v225);
                            v225 = sub_46EF4360ED20(env, 29652, v68);
                        }
                        mw.c[7] = v225;
                        if (((int)(NativeSupport.raw(29653, v224))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x450009006B002C);
                            v224 = v69.intern();
                            v71 = NewGlobalRef(v224);
                            v224 = sub_46EF4360ED20(env, 29653, v71);
                        }
                        mw.c[8] = v224;
                        if (((int)(NativeSupport.raw(29654, v223))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x4C006E00030042);
                            v223 = v72.intern();
                            v74 = NewGlobalRef(v223);
                            v223 = sub_46EF4360ED20(env, 29654, v74);
                        }
                        mw.c[9] = v223;
                        if (((int)(NativeSupport.raw(29655, v222))) != 0) {
                        } else {
                            __rdtsc();
                            v75 = NativeSupport.newString(&0x1A00000007004B);
                            v222 = v75.intern();
                            v77 = NewGlobalRef(v222);
                            v222 = sub_46EF4360ED20(env, 29655, v77);
                        }
                        mw.c[10] = v222;
                        if (((int)(NativeSupport.raw(29656, v221))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v78 = NativeSupport.newString(&0x6E00360005005F);
                            v221 = v78.intern();
                            v80 = NewGlobalRef(v221);
                            v221 = sub_46EF4360ED20(env, 29656, v80);
                        }
                        mw.c[11] = v221;
                        mw.c[12] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(29657, v220))) != 0) {
                            if (mw.d != 0) {
                                // label LABEL_57:
                                mw.d[12] = v220;
                                mw.c[13] = Void.TYPE;
                                if (((int)(NativeSupport.raw(29658, v219))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v40 = NativeSupport.newString(stack);
                                    v219 = v40.intern();
                                    v42 = NewGlobalRef(v219);
                                    v219 = sub_46EF4360ED20(env, 29658, v42);
                                }
                                if (mw.d != 0) {
                                    mw.d[13] = v219;
                                    if (((int)(NativeSupport.raw(29659, v218))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x61006D0079005A);
                                        v218 = v84.intern();
                                        v86 = NewGlobalRef(v218);
                                        v218 = sub_46EF4360ED20(env, 29659, v86);
                                    }
                                    mw.c[14] = v218;
                                    if (((int)(NativeSupport.raw(29660, v217))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x47002100220045);
                                        v217 = v88.intern();
                                        v90 = NewGlobalRef(v217);
                                        v217 = sub_46EF4360ED20(env, 29660, v90);
                                    }
                                    mw.c[15] = v217;
                                    if (((int)(NativeSupport.raw(29661, v216))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x7300310033000E);
                                        v216 = v92.intern();
                                        v94 = NewGlobalRef(v216);
                                        v216 = sub_46EF4360ED20(env, 29661, v94);
                                    }
                                    mw.c[16] = v216;
                                    if (((int)(NativeSupport.raw(29662, v215))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x5E001E0073004D);
                                        v215 = v96.intern();
                                        v98 = NewGlobalRef(v215);
                                        v215 = sub_46EF4360ED20(env, 29662, v98);
                                    }
                                    mw.c[17] = v215;
                                    if (((int)(NativeSupport.raw(29663, v214))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v214 = v100.intern();
                                        v102 = NewGlobalRef(v214);
                                        v214 = sub_46EF4360ED20(env, 29663, v102);
                                    }
                                    mw.c[18] = v214;
                                    if (((int)(NativeSupport.raw(29664, v213))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v213 = v104.intern();
                                        v106 = NewGlobalRef(v213);
                                        v213 = sub_46EF4360ED20(env, 29664, v106);
                                    }
                                    mw.c[19] = v213;
                                    if (((int)(NativeSupport.raw(29666, v212))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v212 = v108.intern();
                                        v110 = NewGlobalRef(v212);
                                        v212 = sub_46EF4360ED20(env, 29666, v110);
                                    }
                                    mw.c[20] = v212;
                                    if (((int)(NativeSupport.raw(29667, v211))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v211 = v112.intern();
                                        v114 = NewGlobalRef(v211);
                                        v211 = sub_46EF4360ED20(env, 29667, v114);
                                    }
                                    mw.c[21] = v211;
                                    if (((int)(NativeSupport.raw(29668, v210))) != 0) {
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
                                        v116 = NativeSupport.newString(stack);
                                        v210 = v116.intern();
                                        v118 = NewGlobalRef(v210);
                                        v210 = sub_46EF4360ED20(env, 29668, v118);
                                    }
                                    mw.c[22] = v210;
                                    if (((int)(NativeSupport.raw(29670, v209))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v209 = v120.intern();
                                        v122 = NewGlobalRef(v209);
                                        v209 = sub_46EF4360ED20(env, 29670, v122);
                                    }
                                    mw.c[23] = v209;
                                    if (((int)(NativeSupport.raw(29671, v208))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v208 = v124.intern();
                                        v126 = NewGlobalRef(v208);
                                        v208 = sub_46EF4360ED20(env, 29671, v126);
                                    }
                                    mw.c[24] = v208;
                                    if (((int)(NativeSupport.raw(29672, v207))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v207 = v128.intern();
                                        v130 = NewGlobalRef(v207);
                                        v207 = sub_46EF4360ED20(env, 29672, v130);
                                    }
                                    mw.c[25] = v207;
                                    if (((int)(NativeSupport.raw(29673, v206))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v206 = v132.intern();
                                        v134 = NewGlobalRef(v206);
                                        v206 = sub_46EF4360ED20(env, 29673, v134);
                                    }
                                    mw.c[26] = v206;
                                    if (((int)(NativeSupport.raw(29674, v205))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v205 = v136.intern();
                                        v138 = NewGlobalRef(v205);
                                        v205 = sub_46EF4360ED20(env, 29674, v138);
                                    }
                                    mw.c[27] = v205;
                                    if (((int)(NativeSupport.raw(29675, v204))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v204 = v140.intern();
                                        v142 = NewGlobalRef(v204);
                                        v204 = sub_46EF4360ED20(env, 29675, v142);
                                    }
                                    mw.c[28] = v204;
                                    if (((int)(NativeSupport.raw(29676, v203))) != 0) {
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
                                        v144 = NativeSupport.newString(stack);
                                        v203 = v144.intern();
                                        v146 = NewGlobalRef(v203);
                                        v203 = sub_46EF4360ED20(env, 29676, v146);
                                    }
                                    mw.c[29] = v203;
                                    if (((int)(NativeSupport.raw(29681, v202))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v202 = v148.intern();
                                        v150 = NewGlobalRef(v202);
                                        v202 = sub_46EF4360ED20(env, 29681, v150);
                                    }
                                    mw.c[30] = v202;
                                    if (((int)(NativeSupport.raw(29682, v201))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v201 = v152.intern();
                                        v154 = NewGlobalRef(v201);
                                        v201 = sub_46EF4360ED20(env, 29682, v154);
                                    }
                                    mw.c[31] = v201;
                                    if (((int)(NativeSupport.raw(29683, v200))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v200 = v156.intern();
                                        v158 = NewGlobalRef(v200);
                                        v200 = sub_46EF4360ED20(env, 29683, v158);
                                    }
                                    mw.c[32] = v200;
                                    if (((int)(NativeSupport.raw(29684, v199))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v199 = v160.intern();
                                        v162 = NewGlobalRef(v199);
                                        v199 = sub_46EF4360ED20(env, 29684, v162);
                                    }
                                    mw.c[33] = v199;
                                    if (((int)(NativeSupport.raw(29685, v198))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v198 = v164.intern();
                                        v166 = NewGlobalRef(v198);
                                        v198 = sub_46EF4360ED20(env, 29685, v166);
                                    }
                                    mw.c[34] = v198;
                                    if (((int)(NativeSupport.raw(29688, v197))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v197 = v168.intern();
                                        v170 = NewGlobalRef(v197);
                                        v197 = sub_46EF4360ED20(env, 29688, v170);
                                    }
                                    mw.c[35] = v197;
                                    if (((int)(NativeSupport.raw(29690, v196))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v196 = v172.intern();
                                        v174 = NewGlobalRef(v196);
                                        v196 = sub_46EF4360ED20(env, 29690, v174);
                                    }
                                    mw.c[36] = v196;
                                    if (((int)(NativeSupport.raw(29691, v195))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v195 = v176.intern();
                                        v178 = NewGlobalRef(v195);
                                        v195 = sub_46EF4360ED20(env, 29691, v178);
                                    }
                                    mw.c[37] = v195;
                                    if (((int)(NativeSupport.raw(29692, v194))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v194 = v180.intern();
                                        v182 = NewGlobalRef(v194);
                                        v194 = sub_46EF4360ED20(env, 29692, v182);
                                    }
                                    mw.c[38] = v194;
                                    if (((int)(NativeSupport.raw(29694, v193))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v184 = NativeSupport.newString(stack);
                                        v193 = v184.intern();
                                        v186 = NewGlobalRef(v193);
                                        v193 = sub_46EF4360ED20(env, 29694, v186);
                                    }
                                    mw.c[39] = v193;
                                    if (((int)(NativeSupport.raw(29697, v192))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v188 = NativeSupport.newString(stack);
                                        v192 = v188.intern();
                                        v190 = NewGlobalRef(v192);
                                        v192 = sub_46EF4360ED20(env, 29697, v190);
                                    }
                                    mw.c[40] = v192;
                                    return;
                                }
                                // label LABEL_133:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v81 = NativeSupport.newString(stack);
                            v220 = v81.intern();
                            v83 = NewGlobalRef(v220);
                            v220 = sub_46EF4360ED20(env, 29657, v83);
                            if (mw.d != 0) {
                                // goto LABEL_57;
                            }
                        }
                        // goto LABEL_133;
                    }
                }
                // goto LABEL_133;
            }
        }
        // goto LABEL_133;
    }

    // native EA: 0x46ef3ce7b0e0  ((JJ)Ljava/lang/Class;)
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

        v53 = mw.a(arg0);
        v54 = v53;
        if (mw.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= mw.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((mw.c[0] == 0) || (v15 = mw.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((mw.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (mw.class == 0) {
            // goto LABEL_41;
        }
        if (mw.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (mw.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, mw.class, mw.d);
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
        if (mw.class == 0) {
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
        if (mw.class == 0) {
            // goto LABEL_41;
        }
        if (mw.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, mw.class, mw.c);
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

    // native EA: 0x46ef3ce7b8c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ce7bd40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.a == 0) {
            // goto LABEL_4;
        }
        v30 = mw.a(arg0);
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
                if (mw.class == 0) {
                    // goto LABEL_4;
                }
                if (mw.b == 0) {
                    // goto LABEL_4;
                }
                v30 = mw.b(v30);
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

    // native EA: 0x46ef3ce7c120  ((JJ)Ljava/lang/reflect/Field;)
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

        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.a == 0) {
            // goto LABEL_4;
        }
        v150 = mw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mw.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (mw.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= mw.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (mw.c[0] != 0) {
            v16 = mw.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (mw.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (mw.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < mw.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (mw.d[0] != 0) {
                        v150 = mw.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (mw.d[0] != 0) {
                            v150 = mw.d[0].substring(v151);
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
                            if (mw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mw.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = mw.b(v150);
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
                            if (mw.d[0] != 0) {
                                v150 = mw.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (mw.d[0] != 0) {
                                    v150 = mw.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (mw.d[0] != 0) {
                                        v150 = mw.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = mw.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (mw.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = mw.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (mw.c == 0) {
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
                                                if (mw.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                mw.c[(int)v151] = v124;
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
                                                        if (mw.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (mw.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = mw.b(v150);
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
                                            if (mw.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mw.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(29665, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 29665, v94);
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
                                                if (((int)(NativeSupport.raw(29669, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 29669, v148);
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
                                            if (mw.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = mw.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = mw.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (mw.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (mw.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = mw.b(&0x4FBA5FE16B39E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = mw.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (mw.class == 0) {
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
        v108 = mw.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (mw.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = mw.c[0].getKey();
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

    // native EA: 0x46ef3ce7e130  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ce7e8b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.a == 0) {
            // goto LABEL_4;
        }
        v37 = mw.a(arg0);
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
                if (mw.class == 0) {
                    // goto LABEL_4;
                }
                if (mw.b == 0) {
                    // goto LABEL_4;
                }
                v37 = mw.b(v37);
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

    // native EA: 0x46ef3ce7ed10  ((JJ)Ljava/lang/reflect/Method;)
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

        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.a == 0) {
            // goto LABEL_4;
        }
        v315 = mw.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mw.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (mw.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= mw.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((mw.c[0] == 0) || (v16 = mw.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = mw.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (mw.c[0] != 0) {
                v315 = mw.c[0].getKey();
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
        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.b == 0) {
            // goto LABEL_4;
        }
        v315 = mw.b(v315);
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
                if (mw.class == 0) {
                    // goto LABEL_4;
                }
                if (mw.b == 0) {
                    // goto LABEL_4;
                }
                v315 = mw.b(v315);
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
        if (mw.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (mw.a == 0) {
                // goto LABEL_4;
            }
            v315 = mw.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(29677, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 29677, v105);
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
                v315 = mw.b(&0x4FBA5FE16B39E);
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
                            if (mw.class == 0) {
                                // goto LABEL_4;
                            }
                            if (mw.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = mw.b(v315);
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
                        if (mw.c == 0) {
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
                        if (mw.c == 0) {
                            // goto LABEL_289;
                        }
                        mw.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(29678, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 29678, v172);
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
                        if (((int)(NativeSupport.raw(29679, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 29679, v197);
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
                        if (mw.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mw.c[0].getName();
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
                        if (mw.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = mw.c[0].getName();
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
                                if (((int)(NativeSupport.raw(29680, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 29680, v223);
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
                        if (mw.class == 0) {
                            // goto LABEL_4;
                        }
                        if (mw.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = mw.b(&0x4FBA5FE16B39E);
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
            if (mw.class == 0) {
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

    // native EA: 0x46ef3ce82230  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 234) {
            if ((((int)v138) != 72) && (((int)v138) != 88)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 254) || (((int)v138) == 235)) {
            // label LABEL_11:
            if (mw.class == 0) {
                // goto LABEL_22;
            }
            if (mw.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (mw.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, mw.class, mw.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (mw.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, mw.class, mw.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (mw.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, mw.class, mw.a, arg4);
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
                        case 72:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 88:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 254:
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
        if (mw.class == 0) {
            // goto LABEL_22;
        }
        if (mw.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, mw.class, mw.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (mw.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, mw.class, mw.c);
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
        if (mw.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, mw.class, mw.a, arg4);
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
                                if (v138 == 245) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 84) {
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
        if (((int)(NativeSupport.raw(29686, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 29686, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(29687, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 29687, v110);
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
        if (((int)(NativeSupport.raw(29689, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 29689, v113);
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

    // native EA: 0x46ef3ce84050  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = mw.a(arg0);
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

    // native EA: 0x46ef3ce84700  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (mw.class == 0) {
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
        if (mw.class == 0) {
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
        if (((int)(NativeSupport.raw(29693, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 29693, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(29695, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 29695, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(29696, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 29696, v79);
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
            super.<init>(v86, mw.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ce858b0  (()V)
    // lift confidence: low
    private static void _33c72c7685f2b7839e98298839a4285f() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v64;
            long v72;
            long v75;
            long v78;
            long v81;
            long v87;
            int v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v113;
            byte v121;
            byte v122;
            byte v123;
            long v127;
            long v128;
            long v134;
            int v135;
            Object[] v137 = new Object[4];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ae == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mw.class == 0) {
            // goto LABEL_4;
        }
        if (mw.a == 0) {
            // goto LABEL_4;
        }
        mw.a = odd.Ae(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (mw.c == 0) {
            // goto LABEL_4;
        }
        mw.c = new Object[(int)41];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (mw.d == 0) {
            // goto LABEL_4;
        }
        mw.d = new String[(int)41];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mw.a == 0) {
            // goto LABEL_4;
        }
        mw.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (mw.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = mw.a ^ 0x7B3F6C851CCD;
        if (((int)(NativeSupport.raw(29698, v128))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v41 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v128 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v128);
            v24 = sub_46EF4360ED20(env, 29698, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(29699, v127))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v127 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v127);
            v29 = sub_46EF4360ED20(env, 29699, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(mw.a);
            v113 = (int)(((int)(v35 >>> 32)) >>> 32);
            v113 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_124:
                // label LABEL_122:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v113);
            while (1) {
                v113 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_124;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v113);
                if (0 >= 0xFF) {
                    v134 = Cipher.getInstance(v24);
                    v135 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v135;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v58 == 0) {
                        break;
                    }
                    super.<init>(new byte[8]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v134 == 0) {
                        break;
                    }
                    v134.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v64 = new byte[8];
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_124;
                    }
                    v123 = (int)(SHIBYTE(0xC55FA9639C4F1094));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0xC55FA9639C4F1094));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0xC55FA9639C4F1094));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0xC55FA9639C4F1094 >>> 32);
                    v72 = SBYTE4(0xC55FA9639C4F1094);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0xC55FA9639C4F1094 >> 24;
                    v75 = SBYTE3(0xC55FA9639C4F1094);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0xC55FA9639C4F1094 >> 16;
                    v78 = SBYTE2(0xC55FA9639C4F1094);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0xC55FA9639C4F1094 >> 8;
                    v81 = SBYTE1(0xC55FA9639C4F1094);
                    if (((int)6) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                    if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0xC55FA9639C4F1094);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v28 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v87 = v28.doFinal(v64);
                    if ((v28.doFinal(v64)) == 0) {
                        break;
                    }
                    v88 = v28.doFinal(v64).length;
                    if ((((int)0) < v88) && (((int)0) >= 0)) {
                        v89 = GetPrimitiveArrayCritical(v87, 0);
                        ReleasePrimitiveArrayCritical(v87, v89, 2);
                        if ((((int)1) < v87.length) && (((int)1) >= 0)) {
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if ((((int)2) < v87.length) && (((int)2) >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v87, 0);
                                ReleasePrimitiveArrayCritical(v87, v93, 2);
                                if ((((int)3) < v87.length) && (((int)3) >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v87, 0);
                                    ReleasePrimitiveArrayCritical(v87, v95, 2);
                                    if ((((int)4) < v87.length) && (((int)4) >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v87, 0);
                                        ReleasePrimitiveArrayCritical(v87, v97, 2);
                                        if ((((int)5) < v87.length) && (((int)5) >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v87, 0);
                                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                                            if ((((int)6) < v87.length) && (((int)6) >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v87, 0);
                                                ReleasePrimitiveArrayCritical(v87, v101, 2);
                                                if ((((int)7) < v87.length) && (((int)7) >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v87, 0);
                                                    ReleasePrimitiveArrayCritical(v87, v103, 2);
                                                    if ((v48 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    mw.b = 0xC55FA9639C4F1094;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_124;
                }
            }
            // label LABEL_121:
            // goto LABEL_122;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
