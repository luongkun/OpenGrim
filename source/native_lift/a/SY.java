package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/SY
public class SY {

    private static String d; // Ljava/lang/String;
    private static String C; // Ljava/lang/String;
    private static int a; // I
    private int b; // I
    private int k; // I
    private int h; // I
    private int G; // I
    private int F; // I
    private static String Y; // Ljava/lang/String;
    private static long c; // J
    private static String[] e; // [Ljava/lang/String;
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long[] i; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map l; // Ljava/util/Map;
    private static Object[] m; // [Ljava/lang/Object;
    private static String[] n; // [Ljava/lang/String;

    public SY() {
        // non-native constructor; body in original jar
    }

     boolean T(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public void W(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public void B() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef40304a10  (()V)
    // lift confidence: low
    public void X() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v28;
            long v30;
            long v34;
            long v38;
            long v42;
            long v46;
            long v50;
            long v54;
            long v58;
            long v62;
            long v64;
            long v71;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v94;
            long v96;
            long v97;
            long v99;
            long v101;
            long v103;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v118;
            long v124;
            long v126;
            long v130;
            long v134;
            long v138;
            long v141;
            long v143;
            long v150;
            long v152;
            long v156;
            long v161;
            long v163;
            long v166;
            long v168;
            long v174;
            long v177;
            long v182;
            long v183;
            long v187;
            long v189;
            long v191;
            long v198;
            long v203;
            long v212;
            long v214;
            long v220;
            long v224;
            long v225;
            long v228;
            long v233;
            long v234;
            long v238;
            long v244;
            long v246;
            long v247;
            long v250;
            long v252;
            long v259;
            long v264;
            long v273;
            long v275;
            long v281;
            long v283;
            long v285;
            long v292;
            long v301;
            long v308;
            long v310;
            long v316;
            long v317;
            long v319;
            long v322;
            long v324;
            long v327;
            long v333;
            long v334;
            long v338;
            long v341;
            long v343;
            long v350;
            long v355;
            long v364;
            long v366;
            byte v372;
            long v374;
            long v375;
            long v378;
            long v380;
            long v387;
            long v392;
            long v401;
            long v403;
            long v412;
            long v419;
            long v421;
            long v425;
            long v430;
            long v432;
            long v435;
            long v437;
            long v443;
            long v446;
            long v448;
            long v454;
            long v458;
            long v465;
            long v467;
            long v472;
            long v474;
            long v476;
            long v482;
            long v484;
            long v486;
            long v492;
            long v496;
            long v503;
            long v505;
            long v510;
            long v512;
            long v514;
            long v520;
            long v529;
            long v534;
            long v537;
            long v538;
            long v539;
            long v540;
            long v542;
            long v543;

        v8 = SY.c ^ 0x40838A9B6F62;
        if (((int)(NativeSupport.raw(63466, v537))) == 0) {
            v62 = Object.lookup();
            return;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v71 = MethodType.methodType();
            v542 = v62.findStatic();
            return;
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v62;
            v87[1] = "Y";
            v87[2] = v85;
            v537 = InternalUtil.invokeMethodHandle();
            v537 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v537);
            v537 = sub_46EF4360ED20(a1, 63466, v93);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self == 0) {
            v96 = env;
            if (NullPointerException.class == 0) {
                v94 = NativeSupport.raw(a1);
                // goto LABEL_100;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
        }
        v94 = NativeSupport.exceptionOccurred();
        // label LABEL_100:
        v101 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_372;
        }
        if ((NativeSupport.raw(a1, v94, RuntimeException.class)) == 0) {
            // goto LABEL_373;
        }
        // label LABEL_102:
        if (((int)(NativeSupport.raw(63470, v537))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_119;
            }
            if (lookup == 0) {
                // goto LABEL_119;
            }
            v117 = Object.lookup();
            // goto LABEL_119;
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_178;
            }
            v143 = NativeSupport.raw(a1, 3, Class.class, 0);
            v103 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_178;
            }
            NativeSupport.raw(a1, v143, 0, MethodHandles.Lookup.class);
            v103 = env;
            if (String.class == 0) {
                // goto LABEL_178;
            }
            NativeSupport.raw(a1, v143, 1, String.class);
            v103 = env;
            if (MethodType.class == 0) {
                // goto LABEL_178;
            }
            NativeSupport.raw(a1, v143, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_119;
            }
            v150 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            // goto LABEL_119;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_119;
            }
            v152 = env;
            if (self.findStatic == 0) {
                v118 = NativeSupport.raw(a1);
                // goto LABEL_179;
            }
            v529 = NativeSupport.raw(a1, "c");
            v117.findStatic();
            // goto LABEL_119;
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_178;
            }
            v156 = NativeSupport.raw(a1, 3, Class.class, 0, v529, v150, MethodHandles.Lookup.class, v537);
            v103 = env;
            if (Object.class == 0) {
                // goto LABEL_178;
            }
            NativeSupport.raw(a1, v156, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            v161 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_510;
            }
            v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v156[1] = v163;
            v156[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_119;
            }
            v166 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v103 = env;
            if (Object.class == 0) {
                // label LABEL_178:
                v118 = NativeSupport.raw(a1);
                // goto LABEL_179;
            }
            v168 = NativeSupport.raw(a1, 3, Object.class, 0, v156);
            v168[0] = v117;
            v168[1] = "Y";
            v168[2] = v166;
            if (InternalUtil.class == 0) {
                // goto LABEL_119;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_119;
            }
            v537 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_119;
            }
            v537 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            v174 = NewGlobalRef(v537);
            v537 = sub_46EF4360ED20(a1, 63470, v174);
        }
        v103 = env;
        v104 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
        v104[0] = v94;
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_119;
        }
        v110 = Long.valueOf();
        v104[1] = v110;
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        v111 = Long.valueOf();
        v104[2] = v111;
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_119;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_119;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_119;
        }
        v115 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (v115 != 0) {
            Throw();
            // label LABEL_119:
            v118 = NativeSupport.exceptionOccurred();
            // label LABEL_179:
            v101 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_372;
            }
            if ((NativeSupport.raw(a1, v118, RuntimeException.class)) == 0) {
                // goto LABEL_373;
            }
            // label LABEL_181:
            if (((int)(NativeSupport.raw(63481, v537))) != 0) {
                // goto LABEL_182;
            }
            v189 = Object.lookup();
            return;
            v191 = new Class[3];
            v191[0] = MethodHandles.Lookup.class;
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v198 = MethodType.methodType();
            return;
            v189.findStatic();
            return;
            v203 = new Class[3];
            v203[0] = Object.class;
            v203[1] = Long.TYPE;
            v203[2] = Long.TYPE;
            v212 = MethodType.methodType();
            v214 = new Object[3];
            v214[0] = v189;
            v214[1] = "Y";
            v214[2] = v212;
            v537 = InternalUtil.invokeMethodHandle();
            v537 = InternalUtil.spreadOf();
            v220 = NewGlobalRef(v537);
            // goto LABEL_221;
        }
        v161 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_119;
        // label LABEL_510:
        v118 = NativeSupport.raw(a1);
        // goto LABEL_179;
        // goto LABEL_178;
        v538 = NativeSupport.getField(v118, v22);
        if (NativeSupport.hasException()) {
            // label LABEL_96:
            v97 = NativeSupport.exceptionOccurred();
            v99 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_411;
            }
            if ((NativeSupport.raw(a1, v97, RuntimeException.class)) == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_102;
        }
        if (v20 != 0) {
            // goto LABEL_20;
        }
        v539 = -1;
        if (((int)v538) != (-1)) {
            if (self == 0) {
                v246 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_529;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
            }
            if (SY.class == 0) {
                // goto LABEL_255;
            }
            if (self.h == 0) {
                // goto LABEL_255;
            }
            v538 = self.h;
            if (NativeSupport.hasException()) {
                // goto LABEL_255;
            }
            if (GL33C.class == 0) {
                // goto LABEL_255;
            }
            if (GL33C.class == 0) {
                // goto LABEL_255;
            }
            v124 = env;
            if (GL33C.glDeleteSamplers == 0) {
                // goto LABEL_504;
            }
            NativeSupport.raw(a1, GL33C.class, GL33C.glDeleteSamplers, v538);
            if (NativeSupport.hasException()) {
                // goto LABEL_255;
            }
            v539 = 10307;
            v540 = SY.c ^ 0x28CA74039BC919AB;
            if (((int)(NativeSupport.raw(63477, v537))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_255;
                }
                if (lookup == 0) {
                    // goto LABEL_255;
                }
                v484 = Object.lookup();
                // goto LABEL_255;
                v124 = env;
                if (Class.class == 0) {
                    // goto LABEL_504;
                }
                v486 = NativeSupport.raw(a1, 3, Class.class, 0);
                v124 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_504;
                }
                NativeSupport.raw(a1, v486, 0, MethodHandles.Lookup.class);
                v124 = env;
                if (String.class == 0) {
                    // goto LABEL_504;
                }
                NativeSupport.raw(a1, v486, 1, String.class);
                v124 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_504;
                }
                NativeSupport.raw(a1, v486, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_255;
                }
                v492 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                if (SY.class == 0) {
                    // goto LABEL_255;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_255;
                }
                v496 = env;
                if (self.findStatic == 0) {
                    v247 = NativeSupport.raw(a1);
                    // goto LABEL_256;
                }
                NativeSupport.raw(a1, aBxes);
                v484.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                if (Integer.class == 0) {
                    // goto LABEL_255;
                }
                v246 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_529;
                }
                v543 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v124 = env;
                if (Class.class == 0) {
                    // goto LABEL_504;
                }
                v503 = NativeSupport.raw(a1, 2, Class.class, 0);
                v505 = env;
                NativeSupport.raw(a1, v503, 0, Integer.TYPE);
                if (Long.class == 0) {
                    // goto LABEL_255;
                }
                v246 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_529;
                }
                v510 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v503[1] = v510;
                if (MethodType.class == 0) {
                    // goto LABEL_255;
                }
                v512 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                v124 = env;
                if (Object.class == 0) {
                    // label LABEL_504:
                    v247 = NativeSupport.raw(a1);
                    // goto LABEL_256;
                }
                v514 = NativeSupport.raw(a1, 3, Object.class, 0, v503, v492);
                v514[0] = v484;
                v514[1] = "g";
                v514[2] = v512;
                if (InternalUtil.class == 0) {
                    // goto LABEL_255;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_255;
                }
                v537 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_255;
                }
                v537 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_255;
                }
                v520 = NewGlobalRef(v537);
                v537 = sub_46EF4360ED20(a1, 63477, v520);
            }
            v124 = env;
            v126 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_255;
            }
            if (Integer.class == 0) {
                // goto LABEL_255;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_255;
            }
            v130 = Integer.valueOf();
            v126[0] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_255;
            }
            if (Long.class == 0) {
                // goto LABEL_255;
            }
            if (Long.class == 0) {
                // goto LABEL_255;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_255;
            }
            v134 = Long.valueOf();
            v126[1] = v134;
            if (NativeSupport.hasException()) {
                // goto LABEL_255;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_255;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_255;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_255;
            }
            v138 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_255;
            }
            if (Integer.class == 0) {
                // goto LABEL_255;
            }
            if (self.intValue == 0) {
                // goto LABEL_255;
            }
            v539 = v138.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_255;
            }
            // goto LABEL_147;
            v246 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_147:
            self.h = (int)v539;
            // goto LABEL_148;
            // label LABEL_255:
            v247 = NativeSupport.exceptionOccurred();
            // label LABEL_256:
            v99 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_411;
            }
            if ((NativeSupport.raw(a1, v247, RuntimeException.class)) == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_181;
            // label LABEL_529:
            v247 = NativeSupport.raw(a1);
            // goto LABEL_256;
            // goto LABEL_504;
        }
        // label LABEL_148:
        if (self == 0) {
            v319 = env;
            if (NullPointerException.class == 0) {
                v317 = NativeSupport.raw(a1);
                // label LABEL_341:
                v101 = env;
                if ((NativeSupport.raw(a1, v317, RuntimeException.class)) == 0) {
                    // goto LABEL_373;
                }
                // goto LABEL_343;
                // label LABEL_372:
                NativeSupport.raw(a1);
                // goto LABEL_373;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_318;
            }
        }
        v317 = NativeSupport.exceptionOccurred();
        // goto LABEL_341;
        v538 = NativeSupport.getField(self, v141);
        if (NativeSupport.hasException()) {
            // label LABEL_318:
            v97 = NativeSupport.exceptionOccurred();
            v99 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_411;
            }
            if ((NativeSupport.raw(a1, v97, RuntimeException.class)) == 0) {
                // goto LABEL_373;
            }
            // label LABEL_343:
            if (((int)(NativeSupport.raw(63483, v537))) == 0) {
                v341 = Object.lookup();
                return;
                v343 = new Class[3];
                v343[0] = MethodHandles.Lookup.class;
                v343[1] = String.class;
                v343[2] = MethodType.class;
                v350 = MethodType.methodType();
                return;
                v341.findStatic();
                return;
                v355 = new Class[3];
                v355[0] = Object.class;
                v355[1] = Long.TYPE;
                v355[2] = Long.TYPE;
                v364 = MethodType.methodType();
                v366 = new Object[3];
                v366[0] = v341;
                v366[1] = "Y";
                v366[2] = v364;
                v537 = InternalUtil.invokeMethodHandle();
                v537 = InternalUtil.spreadOf();
                v220 = NewGlobalRef(v537);
                // goto LABEL_221;
            }
            // label LABEL_182:
            v177 = new Object[3];
            v177[0] = v97;
            v182 = Long.valueOf();
            v177[1] = v182;
            v183 = Long.valueOf();
            v177[2] = v183;
            v187 = InternalUtil.invokeSpread();
            if (v187 != 0) {
                // goto LABEL_192;
            }
            // goto LABEL_507;
        }
        // label LABEL_20:
        v539 = -1;
        if (((int)v187) == (-1)) {
            // goto LABEL_48;
        }
        if (self == 0) {
            v224 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_525;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
        }
        if (SY.class == 0) {
            // goto LABEL_224;
        }
        if (self.F == 0) {
            // goto LABEL_224;
        }
        v538 = self.F;
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        if (GL15C.class == 0) {
            // goto LABEL_224;
        }
        if (GL15C.class == 0) {
            // goto LABEL_224;
        }
        v28 = env;
        if (GL15C.glDeleteBuffers == 0) {
            // goto LABEL_475;
        }
        NativeSupport.raw(a1, GL15C.class, GL15C.glDeleteBuffers, v538);
        if (NativeSupport.hasException()) {
            // label LABEL_224:
            v225 = NativeSupport.exceptionOccurred();
            // goto LABEL_225;
        }
        v539 = 10307;
        v540 = SY.c ^ 0x28CA74039BC919AB;
        if (((int)(NativeSupport.raw(63491, v537))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_224;
            }
            if (lookup == 0) {
                // goto LABEL_224;
            }
            v446 = Object.lookup();
            // goto LABEL_224;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v448 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, v448, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, v448, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, v448, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_224;
            }
            v454 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (SY.class == 0) {
                // goto LABEL_224;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_224;
            }
            v458 = env;
            if (self.findStatic == 0) {
                v225 = NativeSupport.raw(a1);
                // goto LABEL_225;
            }
            NativeSupport.raw(a1, aBxes);
            v446.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (Integer.class == 0) {
                // goto LABEL_224;
            }
            v224 = env;
            v543 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_475;
            }
            v465 = NativeSupport.raw(a1, 2, Class.class, 0);
            v467 = env;
            NativeSupport.raw(a1, v465, 0, Integer.TYPE);
            if (Long.class == 0) {
                // goto LABEL_224;
            }
            v224 = env;
            v472 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v465[1] = v472;
            if (MethodType.class == 0) {
                // goto LABEL_224;
            }
            v474 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_475;
            }
            v476 = NativeSupport.raw(a1, 3, Object.class, 0, v465, v454);
            v476[0] = v446;
            v476[1] = "g";
            v476[2] = v474;
            if (InternalUtil.class == 0) {
                // goto LABEL_224;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_224;
            }
            v537 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_224;
            }
            v537 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            v482 = NewGlobalRef(v537);
            v537 = sub_46EF4360ED20(a1, 63491, v482);
            // goto LABEL_30;
            // label LABEL_525:
            v225 = NativeSupport.raw(a1);
            // label LABEL_225:
            v99 = env;
            if ((NativeSupport.raw(a1, v225, RuntimeException.class)) != 0) {
                if (((int)(NativeSupport.raw(63492, v537))) == 0) {
                    v250 = Object.lookup();
                    return;
                    v252 = new Class[3];
                    v252[0] = MethodHandles.Lookup.class;
                    v252[1] = String.class;
                    v252[2] = MethodType.class;
                    v259 = MethodType.methodType();
                    return;
                    v250.findStatic();
                    return;
                    v264 = new Class[3];
                    v264[0] = Object.class;
                    v264[1] = Long.TYPE;
                    v264[2] = Long.TYPE;
                    v273 = MethodType.methodType();
                    v275 = new Object[3];
                    v275[0] = v250;
                    v275[1] = "Y";
                    v275[2] = v273;
                    v537 = InternalUtil.invokeMethodHandle();
                    v537 = InternalUtil.spreadOf();
                    v281 = NewGlobalRef(v537);
                    v537 = sub_46EF4360ED20(a1, 63492, v281);
                }
                v228 = new Object[3];
                v228[0] = v225;
                v233 = Long.valueOf();
                v228[1] = v233;
                v234 = Long.valueOf();
                v228[2] = v234;
                v238 = InternalUtil.invokeSpread();
                if (v238 != 0) {
                    // label LABEL_192:
                    Throw();
                    return;
                }
                // label LABEL_507:
                return;
            }
            // goto LABEL_373;
            // goto LABEL_411;
        }
        // label LABEL_30:
        v28 = env;
        if (Object.class == 0) {
            // label LABEL_475:
            v225 = NativeSupport.raw(a1);
            // goto LABEL_225;
        }
        v30 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_224;
        }
        if (Integer.class == 0) {
            // goto LABEL_224;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_224;
        }
        v34 = Integer.valueOf();
        v30[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        if (Long.class == 0) {
            // goto LABEL_224;
        }
        if (Long.class == 0) {
            // goto LABEL_224;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_224;
        }
        v38 = Long.valueOf();
        v30[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_224;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_224;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_224;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        if (Integer.class == 0) {
            // goto LABEL_224;
        }
        if (self.intValue == 0) {
            // goto LABEL_224;
        }
        v539 = v42.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        if (v238 == 0) {
            v224 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_525;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
        }
        v238.F = (int)v539;
        if (NativeSupport.hasException()) {
            // goto LABEL_224;
        }
        // label LABEL_48:
        if (v20 == 0) {
            // goto LABEL_240;
            v322 = env;
            if (NullPointerException.class == 0) {
                v97 = NativeSupport.raw(a1);
                v324 = env;
                if ((NativeSupport.raw(a1, v97, RuntimeException.class)) == 0) {
                    if ((v97 instanceof RuntimeException) != 0) {
                        // label LABEL_382:
                        if (((int)(NativeSupport.raw(63494, v537))) == 0) {
                            v378 = Object.lookup();
                            return;
                            v380 = new Class[3];
                            v380[0] = MethodHandles.Lookup.class;
                            v380[1] = String.class;
                            v380[2] = MethodType.class;
                            v387 = MethodType.methodType();
                            return;
                            v378.findStatic();
                            return;
                            v392 = new Class[3];
                            v392[0] = Object.class;
                            v392[1] = Long.TYPE;
                            v392[2] = Long.TYPE;
                            v401 = MethodType.methodType();
                            v403 = new Object[3];
                            v403[0] = v378;
                            v403[1] = "Y";
                            v403[2] = v401;
                            v537 = InternalUtil.invokeMethodHandle();
                            v537 = InternalUtil.spreadOf();
                            v220 = NewGlobalRef(v537);
                            // label LABEL_221:
                            v537 = sub_46EF4360ED20(a1, 63494, v220);
                            // goto LABEL_182;
                        }
                        // goto LABEL_182;
                    }
                    // label LABEL_373:
                    Throw(v97);
                    return;
                }
                // goto LABEL_325;
                // label LABEL_417:
                NativeSupport.raw(a1);
                // goto LABEL_373;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_240:
            v538 = v97.G;
            v539 = -1;
            if (((int)v538) == (-1)) {
                return;
            }
            // label LABEL_245:
            v538 = self.G;
            v244 = env;
            NativeSupport.raw(a1, GL30C.class, GL30C.glDeleteVertexArrays, v538);
            // goto LABEL_49;
            // goto LABEL_378;
            // goto LABEL_443;
            // label LABEL_378:
            v375 = NativeSupport.exceptionOccurred();
            // goto LABEL_379;
            v430 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            // goto LABEL_245;
            // goto LABEL_519;
            v97 = NativeSupport.exceptionOccurred();
            v324 = env;
            if ((NativeSupport.raw(a1, v97, RuntimeException.class)) == 0) {
                v372 = v97 instanceof RuntimeException;
                // goto LABEL_381;
            }
            // label LABEL_325:
            if (((int)(NativeSupport.raw(63493, v537))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_378;
                }
                if (lookup == 0) {
                    // goto LABEL_378;
                }
                v374 = Object.lookup();
                // goto LABEL_378;
                v244 = env;
                if (Class.class == 0) {
                    // goto LABEL_443;
                }
                v412 = NativeSupport.raw(a1, 3, Class.class, 0);
                v244 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_443;
                }
                NativeSupport.raw(a1, v412, 0, MethodHandles.Lookup.class);
                v244 = env;
                if (String.class == 0) {
                    // goto LABEL_443;
                }
                NativeSupport.raw(a1, v412, 1, String.class);
                v244 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_443;
                }
                NativeSupport.raw(a1, v412, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_378;
                }
                v419 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                // goto LABEL_378;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_378;
                }
                v421 = env;
                if (self.findStatic == 0) {
                    v375 = NativeSupport.raw(a1);
                    // goto LABEL_379;
                }
                v534 = NativeSupport.raw(a1, "c");
                v374.findStatic();
                // goto LABEL_378;
                v244 = env;
                if (Class.class == 0) {
                    // goto LABEL_443;
                }
                v425 = NativeSupport.raw(a1, 3, Class.class, 0, v534, v419, MethodHandles.Lookup.class, v537);
                v244 = env;
                if (Object.class == 0) {
                    // goto LABEL_443;
                }
                NativeSupport.raw(a1, v425, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_378;
                }
                v430 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_519:
                    v375 = NativeSupport.raw(a1);
                    // label LABEL_379:
                    v99 = env;
                    v372 = NativeSupport.raw(a1, v375, RuntimeException.class);
                    // label LABEL_381:
                    if (v372 != 0) {
                        // goto LABEL_382;
                    }
                    // goto LABEL_373;
                    // label LABEL_411:
                    NativeSupport.raw(a1);
                    // goto LABEL_373;
                }
                v432 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v425[1] = v432;
                v425[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_378;
                }
                v435 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v244 = env;
                if (Object.class == 0) {
                    // label LABEL_443:
                    v375 = NativeSupport.raw(a1);
                    // goto LABEL_379;
                }
                v437 = NativeSupport.raw(a1, 3, Object.class, 0, v425);
                v437[0] = v374;
                v437[1] = "Y";
                v437[2] = v435;
                if (InternalUtil.class == 0) {
                    // goto LABEL_378;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_378;
                }
                v537 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_378;
                }
                v537 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_378;
                }
                v443 = NewGlobalRef(v537);
                v537 = sub_46EF4360ED20(a1, 63493, v443);
            }
            v244 = env;
            v327 = NativeSupport.raw(a1, 3, Object.class, 0);
            v327[0] = v97;
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            if (Long.class == 0) {
                // goto LABEL_378;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_378;
            }
            v333 = Long.valueOf();
            v327[1] = v333;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            v334 = Long.valueOf();
            v327[2] = v334;
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_378;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_378;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_378;
            }
            v338 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_378;
            }
            if (v338 != 0) {
                Throw();
                // goto LABEL_378;
            }
            v430 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_378;
            // goto LABEL_519;
            // goto LABEL_443;
            // goto LABEL_417;
        }
        // label LABEL_49:
        v539 = 10307;
        v540 = SY.c ^ 0x28CA74039BC919AB;
        if (((int)(NativeSupport.raw(63495, v537))) == 0) {
            v283 = Object.lookup();
            return;
            v285 = new Class[3];
            v285[0] = MethodHandles.Lookup.class;
            v285[1] = String.class;
            v285[2] = MethodType.class;
            v292 = MethodType.methodType();
            return;
            v283.findStatic();
            v301 = new Class[2];
            v301[0] = Integer.TYPE;
            v301[1] = Long.TYPE;
            v308 = MethodType.methodType();
            v310 = new Object[3];
            v310[0] = v283;
            v310[1] = "g";
            v310[2] = v308;
            v537 = InternalUtil.invokeMethodHandle();
            v537 = InternalUtil.spreadOf();
            v316 = NewGlobalRef(v537);
            v537 = sub_46EF4360ED20(a1, 63495, v316);
        }
        v46 = new Object[2];
        v50 = Integer.valueOf();
        v46[0] = v50;
        v54 = Long.valueOf();
        v46[1] = v54;
        v58 = InternalUtil.invokeSpread();
        v539 = v58.intValue();
        v338.G = (int)v539;
    }

    // native EA: 0x46ef4030b040  (()V)
    // lift confidence: low
    public void b() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v27;
            long v29;
            long v32;
            long v38;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v60;
            int v61;
            long v62;
            long v65;
            long v68;
            long v69;
            long v75;
            long v76;
            long v80;
            long v82;
            long v83;
            long v84;
            long v89;
            long v91;
            long v97;
            long v99;
            long v103;
            long v108;
            long v109;
            long v113;
            long v115;
            long v121;
            long v123;
            long v125;
            long v131;
            long v132;
            long v136;
            long v139;
            long v141;
            long v147;
            long v152;
            long v155;
            long v163;
            long v165;
            long v171;
            long v174;
            long v179;
            long v180;
            long v181;
            long v182;

        v8 = SY.c ^ 0x3C83AA470D69;
        if (((int)(NativeSupport.raw(63496, v179))) == 0) {
            v27 = Object.lookup();
            return;
            v29 = new Class[3];
            v32 = env;
            NativeSupport.raw(a1, v29, 0, MethodHandles.Lookup.class);
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v38 = MethodType.methodType();
            v180 = v27.findStatic();
            return;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v27;
            v52[1] = "Y";
            v52[2] = v50;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 63496, v58);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self == 0) {
            // goto LABEL_122;
        }
        self.X();
        if (v20 != 0) {
            // label LABEL_20:
            v181 = self.b;
            GL20C.glDeleteProgram(v181);
            return;
        }
        if (SY.class == 0) {
            // goto LABEL_55;
        }
        v60 = env;
        v61 = NativeSupport.raw(a1, self, self.b);
        v182 = -1;
        if (v61 == (-1)) {
            return;
        }
        // goto LABEL_20;
        // label LABEL_55:
        v62 = NativeSupport.exceptionOccurred();
        // goto LABEL_57;
        v62 = NativeSupport.raw(a1);
        // label LABEL_57:
        v65 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_72;
        }
        if ((NativeSupport.raw(a1, v62, RuntimeException.class)) == 0) {
            if ((v62 instanceof RuntimeException) != 0) {
                // goto LABEL_110;
            }
            // label LABEL_72:
            v84 = env;
            // label LABEL_154:
            NativeSupport.raw(a1, v62);
            return;
        }
        if (((int)(NativeSupport.raw(63497, v179))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_78;
            }
            if (lookup == 0) {
                // goto LABEL_78;
            }
            v89 = Object.lookup();
            // goto LABEL_78;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_106;
            }
            v91 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_106;
            }
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v68 = env;
            if (String.class == 0) {
                // goto LABEL_106;
            }
            NativeSupport.raw(a1, v91, 1, String.class);
            v68 = env;
            if (MethodType.class == 0) {
                // goto LABEL_106;
            }
            NativeSupport.raw(a1, v91, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_78;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            // goto LABEL_78;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_78;
            }
            v99 = env;
            if (self.findStatic == 0) {
                v83 = NativeSupport.raw(a1);
                // goto LABEL_107;
            }
            v174 = NativeSupport.raw(a1, "c");
            v89.findStatic();
            // goto LABEL_78;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_106;
            }
            v103 = NativeSupport.raw(a1, 3, Class.class, 0, v174, v97);
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_106;
            }
            NativeSupport.raw(a1, v103, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_78:
                v83 = NativeSupport.exceptionOccurred();
                // goto LABEL_107;
            }
            v108 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_161;
            }
            v109 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v103[1] = v109;
            v103[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_78;
            }
            v113 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            v68 = env;
            if (Object.class == 0) {
                // label LABEL_106:
                v83 = NativeSupport.raw(a1);
                // goto LABEL_107;
            }
            v115 = NativeSupport.raw(a1, 3, Object.class, 0, v103);
            v115[0] = v89;
            v115[1] = "Y";
            v115[2] = v113;
            if (InternalUtil.class == 0) {
                // goto LABEL_78;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_78;
            }
            v179 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_78;
            }
            v179 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            v121 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 63497, v121);
        }
        v68 = env;
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        v69 = NativeSupport.raw(a1, 3, Object.class, 0);
        v69[0] = v62;
        if (Long.class == 0) {
            // goto LABEL_78;
        }
        if (Long.class == 0) {
            // goto LABEL_78;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_78;
        }
        v75 = Long.valueOf();
        v69[1] = v75;
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        v76 = Long.valueOf();
        v69[2] = v76;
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
        v80 = InternalUtil.invokeSpread();
        v82 = env;
        if (NativeSupport.hasException()) {
            v83 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_78;
        }
        if (v80 != 0) {
            Throw(v80);
            // goto LABEL_78;
        }
        v108 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_78;
        // label LABEL_161:
        v83 = NativeSupport.raw(a1);
        // label LABEL_107:
        v123 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_153;
        }
        if ((NativeSupport.raw(a1, v83, RuntimeException.class)) == 0) {
            // label LABEL_153:
            v84 = env;
            // goto LABEL_154;
        }
        // label LABEL_110:
        if (((int)(NativeSupport.raw(63498, v179))) == 0) {
            v139 = Object.lookup();
            return;
            v141 = new Class[3];
            v141[0] = MethodHandles.Lookup.class;
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v147 = MethodType.methodType();
            return;
            v139.findStatic();
            return;
            v152 = new Class[3];
            v155 = env;
            NativeSupport.raw(a1, v152, 0, Object.class);
            v152[1] = Long.TYPE;
            v152[2] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v139;
            v165[1] = "Y";
            v165[2] = v163;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 63498, v171);
        }
        v125 = new Object[3];
        v125[0] = v83;
        v131 = Long.valueOf();
        v125[1] = v131;
        v132 = Long.valueOf();
        v125[2] = v132;
        v136 = InternalUtil.invokeSpread();
        if (v136 != 0) {
            v84 = env;
            // goto LABEL_154;
        }
        // label LABEL_122:
    }

    // native EA: 0x46ef4030ceb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void G(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x1, CallStaticVoidMethodA x7, ExceptionCheck x185, ExceptionClear x5, ExceptionOccurred x7, GetArrayLength x14, GetIntField x3, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x45, IsInstanceOf x4, NewFloatArray x1, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetFloatArrayRegion x12, SetIntField x2, SetObjectArrayEleme
        return;
    }

    // native EA: 0x46ef40317a40  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void t(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v35;
            long v39;
            long v43;
            long v46;
            long v50;
            long v54;
            long v58;
            long v67;
            long v69;
            long v76;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v107;
            long v111;
            long v115;
            long v119;
            long v122;
            long v126;
            long v130;
            long v134;
            long v140;
            long v142;
            byte v144;
            long v146;
            long v152;
            long v153;
            long v159;
            long v160;
            long v164;
            long v166;
            long v167;
            long v169;
            long v171;
            long v178;
            long v187;
            long v194;
            long v196;
            long v202;
            long v204;
            long v211;
            long v213;
            long v217;
            long v222;
            long v224;
            long v228;
            long v230;
            long v236;
            long v238;
            long v240;
            long v245;
            long v246;
            long v250;
            long v253;
            long v255;
            long v262;
            long v267;
            long v276;
            long v278;
            long v284;
            long v286;
            long v288;
            long v295;
            long v304;
            long v311;
            long v313;
            long v319;
            long v324;
            long v326;
            long v333;
            long v342;
            long v349;
            long v351;
            long v355;
            long v357;
            long v359;
            long v365;
            long v374;
            long v381;
            long v383;
            long v387;
            long v390;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v405;
            long v406;

        v402 = 0;
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 0) {
            // goto LABEL_61;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_61:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_242;
        }
        v401 = arg0[0].longValue();
        v15 = SY.c ^ v401;
        if (((int)(NativeSupport.raw(63515, v399))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            v405 = v67.findStatic();
            return;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v67;
            v92[1] = "Y";
            v92[2] = v90;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 63515, v98);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 == 0) {
            if (self == 0) {
                v146 = env;
                if (NullPointerException.class == 0) {
                    v140 = NativeSupport.raw(a1);
                    v142 = env;
                    if (RuntimeException.class == 0) {
                        // goto LABEL_198;
                    }
                    if ((NativeSupport.raw(a1, v140, RuntimeException.class)) == 0) {
                        if ((v140 instanceof RuntimeException) == 0) {
                            // goto LABEL_274;
                        }
                        // goto LABEL_230;
                    }
                    // goto LABEL_151;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
            }
            v400 = self.h;
            if (v15 > 0) {
                v401 = -1;
                if (((int)v400) != (-1)) {
                    return;
                }
                v401 = GL33C.glGenSamplers();
                if (self == 0) {
                }
                self.h = (int)v401;
                if (self == 0) {
                }
                v400 = self.h;
            }
            v401 = 9342;
            v402 = v15 ^ 0x78E4A3BB533A26C1;
            if (((int)(NativeSupport.raw(63518, v399))) == 0) {
                v286 = Object.lookup();
                return;
                v288 = new Class[3];
                v288[0] = MethodHandles.Lookup.class;
                v288[1] = String.class;
                v288[2] = MethodType.class;
                v295 = MethodType.methodType();
                return;
                v286.findStatic();
                v304 = new Class[2];
                v304[0] = Integer.TYPE;
                v304[1] = Long.TYPE;
                v311 = MethodType.methodType();
                v313 = new Object[3];
                v313[0] = v286;
                v313[1] = "g";
                v313[2] = v311;
                v399 = InternalUtil.invokeMethodHandle();
                v399 = InternalUtil.spreadOf();
                v319 = NewGlobalRef(v399);
                v399 = sub_46EF4360ED20(a1, 63518, v319);
            }
            v107 = new Object[2];
            v111 = Integer.valueOf();
            v107[0] = v111;
            v115 = Long.valueOf();
            v107[1] = v115;
            v119 = InternalUtil.invokeSpread();
            v401 = v119.intValue();
            v402 = 18592;
            v403 = v15 ^ 0x689805917747CA1E;
            if (((int)(NativeSupport.raw(63519, v399))) == 0) {
                v357 = Object.lookup();
                return;
                v359 = new Class[3];
                v359[0] = MethodHandles.Lookup.class;
                v359[1] = String.class;
                v359[2] = MethodType.class;
                v365 = MethodType.methodType();
                return;
                v406 = v357.findStatic();
                v374 = new Class[2];
                v374[0] = Integer.TYPE;
                v374[1] = Long.TYPE;
                v381 = MethodType.methodType();
                v383 = new Object[3];
                v383[0] = v357;
                v383[1] = "g";
                v383[2] = v381;
                v399 = InternalUtil.invokeMethodHandle();
                v399 = InternalUtil.spreadOf();
                v387 = NewGlobalRef(v399);
                v399 = sub_46EF4360ED20(a1, 63519, v387);
            }
            v122 = new Object[2];
            v126 = Integer.valueOf();
            v122[0] = v126;
            v130 = Long.valueOf();
            v122[1] = v130;
            v134 = InternalUtil.invokeSpread();
            v402 = v134.intValue();
            GL33C.glSamplerParameteri(v400);
            // goto LABEL_24;
            // goto LABEL_136;
            // label LABEL_144:
            v140 = NativeSupport.exceptionOccurred();
            v142 = env;
            if ((NativeSupport.raw(a1, v140, RuntimeException.class)) == 0) {
                if ((v140 instanceof RuntimeException) == 0) {
                    // goto LABEL_274;
                }
                // goto LABEL_230;
            }
            // goto LABEL_151;
            // label LABEL_198:
            NativeSupport.raw(a1);
            // goto LABEL_274;
            v140 = NativeSupport.exceptionOccurred();
            v142 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_198;
            }
            if ((NativeSupport.raw(a1, v140, RuntimeException.class)) == 0) {
                v144 = v140 instanceof RuntimeException;
                // label LABEL_229:
                if (v144 != 0) {
                    // label LABEL_230:
                    if (((int)(NativeSupport.raw(63517, v399))) == 0) {
                        v253 = Object.lookup();
                        return;
                        v255 = new Class[3];
                        v255[0] = MethodHandles.Lookup.class;
                        v255[1] = String.class;
                        v255[2] = MethodType.class;
                        v262 = MethodType.methodType();
                        return;
                        v253.findStatic();
                        return;
                        v267 = new Class[3];
                        v267[0] = Object.class;
                        v267[1] = Long.TYPE;
                        v267[2] = Long.TYPE;
                        v276 = MethodType.methodType();
                        v278 = new Object[3];
                        v278[0] = v253;
                        v278[1] = "Y";
                        v278[2] = v276;
                        v399 = InternalUtil.invokeMethodHandle();
                        v399 = InternalUtil.spreadOf();
                        v284 = NewGlobalRef(v399);
                        v399 = sub_46EF4360ED20(a1, 63517, v284);
                    }
                    v240 = new Object[3];
                    v240[0] = v140;
                    v245 = Long.valueOf();
                    v240[1] = v245;
                    v246 = Long.valueOf();
                    v240[2] = v246;
                    v250 = InternalUtil.invokeSpread();
                    if (v250 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_242:
                    return;
                }
                // label LABEL_274:
                Throw(v140);
                return;
            }
            // label LABEL_151:
            if (((int)(NativeSupport.raw(63516, v399))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_168;
                }
                if (lookup == 0) {
                    // goto LABEL_168;
                }
                v166 = Object.lookup();
                // goto LABEL_168;
                v152 = env;
                if (Class.class == 0) {
                    // goto LABEL_226;
                }
                v204 = NativeSupport.raw(a1, 3, Class.class, 0);
                v152 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_226;
                }
                NativeSupport.raw(a1, v204, 0, MethodHandles.Lookup.class);
                v152 = env;
                if (String.class == 0) {
                    // goto LABEL_226;
                }
                NativeSupport.raw(a1, v204, 1, String.class);
                v152 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_226;
                }
                NativeSupport.raw(a1, v204, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_168;
                }
                v211 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                // goto LABEL_168;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_168;
                }
                v213 = env;
                if (self.findStatic == 0) {
                    v167 = NativeSupport.raw(a1);
                    // goto LABEL_227;
                }
                v390 = NativeSupport.raw(a1, "c");
                v166.findStatic();
                // goto LABEL_168;
                v152 = env;
                if (Class.class == 0) {
                    // goto LABEL_226;
                }
                v217 = NativeSupport.raw(a1, 3, Class.class, 0, v390, v211, MethodHandles.Lookup.class, v399);
                v152 = env;
                if (Object.class == 0) {
                    // goto LABEL_226;
                }
                NativeSupport.raw(a1, v217, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_168;
                }
                v222 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_312;
                }
                v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v217[1] = v224;
                v217[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_168;
                }
                v228 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                v152 = env;
                if (Object.class == 0) {
                    // label LABEL_226:
                    v167 = NativeSupport.raw(a1);
                    // goto LABEL_227;
                }
                v230 = NativeSupport.raw(a1, 3, Object.class, 0, v217);
                v230[0] = v166;
                v230[1] = "Y";
                v230[2] = v228;
                if (InternalUtil.class == 0) {
                    // goto LABEL_168;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_168;
                }
                v399 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_168;
                }
                v399 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_168;
                }
                v236 = NewGlobalRef(v399);
                v399 = sub_46EF4360ED20(a1, 63516, v236);
            }
            v152 = env;
            v153 = NativeSupport.raw(a1, 3, Object.class, 0, v17);
            v153[0] = v140;
            if (Long.class == 0) {
                // goto LABEL_168;
            }
            if (Long.class == 0) {
                // goto LABEL_168;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_168;
            }
            v159 = Long.valueOf();
            v153[1] = v159;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v160 = Long.valueOf();
            v153[2] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_168;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_168;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_168;
            }
            v164 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (v164 != 0) {
                Throw();
                // label LABEL_168:
                v167 = NativeSupport.exceptionOccurred();
                // label LABEL_227:
                v238 = env;
                if (RuntimeException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_274;
                }
                v144 = NativeSupport.raw(a1, v167, RuntimeException.class);
                // goto LABEL_229;
            }
            v222 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_168;
            // label LABEL_312:
            v167 = NativeSupport.raw(a1);
            // goto LABEL_227;
            // goto LABEL_226;
        }
        if (self == 0) {
            // label LABEL_136:
        }
        // label LABEL_24:
        v400 = v164.h;
        v401 = 7721;
        v402 = v15 ^ 0x377732B6108D1C9A;
        if (((int)(NativeSupport.raw(63520, v399))) == 0) {
            v169 = Object.lookup();
            return;
            v171 = new Class[3];
            v171[0] = MethodHandles.Lookup.class;
            v171[1] = String.class;
            v171[2] = MethodType.class;
            v178 = MethodType.methodType();
            return;
            v169.findStatic();
            v187 = new Class[2];
            v187[0] = Integer.TYPE;
            v187[1] = Long.TYPE;
            v194 = MethodType.methodType();
            v196 = new Object[3];
            v196[0] = v169;
            v196[1] = "g";
            v196[2] = v194;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v202 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 63520, v202);
        }
        v31 = new Object[2];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v39 = Long.valueOf();
        v31[1] = v39;
        v43 = InternalUtil.invokeSpread();
        v401 = v43.intValue();
        v402 = 18592;
        v403 = v15 ^ 0x689805917747CA1E;
        if (((int)(NativeSupport.raw(63521, v399))) == 0) {
            v324 = Object.lookup();
            return;
            v326 = new Class[3];
            v326[0] = MethodHandles.Lookup.class;
            v326[1] = String.class;
            v326[2] = MethodType.class;
            v333 = MethodType.methodType();
            return;
            v324.findStatic();
            v342 = new Class[2];
            v342[0] = Integer.TYPE;
            v342[1] = Long.TYPE;
            v349 = MethodType.methodType();
            v351 = new Object[3];
            v351[0] = v324;
            v351[1] = "g";
            v351[2] = v349;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v355 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 63521, v355);
        }
        v46 = new Object[2];
        v50 = Integer.valueOf();
        v46[0] = v50;
        v54 = Long.valueOf();
        v46[1] = v54;
        v58 = InternalUtil.invokeSpread();
        v402 = v58.intValue();
        GL33C.glSamplerParameteri(v400);
    }

    // native EA: 0x46ef4031c2a0  (([Ljava/lang/Object;)La/tP;)
    // lift confidence: low
    private static tP Q(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x3, CallNonvirtualVoidMethodA x3, CallStaticIntMethodA x2, CallStaticObjectMethodA x5, CallStaticVoidMethodA x2, ExceptionCheck x100, ExceptionClear x493, ExceptionOccurred x260, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x22, IsInstanceOf x566, IsSameObject x2, NewGlobalRef x8, NewObjectArray x33, NewStringUTF x16, SetObjectArrayElement x8
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef4032c3b0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    static String l(Object[] arg0) {
            byte v12;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            boolean v33;
            long v35;
            long v37;
            long v44;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v69;
            long v70;
            long v74;
            long v78;
            long v82;
            long v84;
            long v86;
            long v89;
            long v93;
            long v95;
            long v99;
            long v103;
            long v104;
            long v108;
            long v110;
            long v112;
            long v118;
            long v120;
            long v121;
            long v124;
            long v127;
            long v133;
            long v134;
            long v138;
            long v140;
            long v141;
            long v147;
            long v151;
            long v155;
            long v159;
            long v163;
            long v170;
            long v175;
            long v181;
            long v185;
            long v187;
            long v193;
            long v195;
            long v197;
            long v202;
            long v203;
            long v207;
            long v208;
            long v212;
            long v214;
            long v221;
            long v226;
            long v235;
            long v237;
            long v243;
            long v245;
            long v247;
            long v254;
            long v259;
            long v269;
            long v271;
            long v277;
            long v280;
            long v282;
            long v283;
            long v290;
            long v292;
            long v296;
            long v300;
            long v301;
            long v305;
            long v307;
            long v309;
            long v315;
            long v317;
            long v321;
            long v325;
            long v329;
            long v330;
            long v334;
            long v336;
            long v343;
            long v348;
            long v357;
            long v359;
            long v365;
            long v367;
            long v372;
            long v373;
            long v377;
            long v380;
            long v381;
            long v385;
            long v388;
            long v389;
            long v390;
            long v391;
            long v394;

        v391 = 0;
        if (arg0 == 0) {
            // goto LABEL_203;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_204;
        }
        if ((arg0[0] instanceof String) == 0) {
            // label LABEL_8:
            // goto LABEL_204;
        }
        v391 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // goto LABEL_203;
        }
        v390 = arg0[1].longValue();
        v19 = SY.c ^ v390;
        if (((int)(NativeSupport.raw(63535, v388))) != 0) {
            // label LABEL_19:
            v22 = new Object[2];
            v27 = Long.valueOf();
            v22[0] = v27;
            v28 = Long.valueOf();
            v22[1] = v28;
            v32 = InternalUtil.invokeSpread();
            v33 = v32 == 0;
            if (!v33) {
                return null;
            }
            if (arg0[0] == 0) {
                // label LABEL_63:
                v389 = 7073;
                v390 = v19 ^ 0x48BAFB190C3446FB;
                if (((int)(NativeSupport.raw(63549, v388))) != 0) {
                    // goto LABEL_64;
                }
                // label LABEL_133:
                v141 = NativeSupport.exceptionOccurred();
                // goto LABEL_189;
                v69 = env;
                if (Class.class == 0) {
                    // goto LABEL_188;
                }
                v86 = NativeSupport.raw(a1, 3, Class.class, 0);
                v69 = env;
                // label LABEL_188:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
                NativeSupport.raw(a1, v86, 2, v89);
                if (methodType == 0) {
                    // goto LABEL_133;
                }
                v93 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                // goto LABEL_133;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_133;
                }
                v95 = env;
                v380 = NativeSupport.raw(a1, "a");
                v84.findStatic();
                // goto LABEL_133;
                v69 = env;
                if (Class.class == 0) {
                    // goto LABEL_188;
                }
                v99 = NativeSupport.raw(a1, 2, Class.class, 0, v380, v93, MethodHandles.Lookup.class, v388);
                if (Integer.class == 0) {
                    // goto LABEL_133;
                }
                v103 = env;
                v104 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v99[0] = v104;
                if (Long.class == 0) {
                    // goto LABEL_133;
                }
                v103 = env;
                v108 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v99[1] = v108;
                if (MethodType.class == 0) {
                    // goto LABEL_133;
                }
                v110 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                v69 = env;
                v112 = NativeSupport.raw(a1, 3, Object.class, 0, v99);
                v112[0] = v84;
                v112[1] = "g";
                v112[2] = v110;
                v388 = InternalUtil.invokeMethodHandle();
                v388 = InternalUtil.spreadOf();
                v118 = NewGlobalRef(v388);
                v388 = sub_46EF4360ED20(a1, 63549, v118);
                // label LABEL_64:
                v69 = env;
                v70 = NativeSupport.raw(a1, 2, Object.class, 0, v22);
                v74 = Integer.valueOf();
                v70[0] = v74;
                v78 = Long.valueOf();
                v70[1] = v78;
                v82 = InternalUtil.invokeSpread();
                return null;
                // goto LABEL_133;
                // goto LABEL_188;
                // goto LABEL_133;
                // goto LABEL_188;
                // goto LABEL_267;
                // label LABEL_235:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            if (v82 != 0) {
                v389 = (int)(v82.isBlank());
                if (((int)v389) != 0) {
                    // goto LABEL_63;
                }
                v389 = e0.i(arg0[0]);
                if (v389 != 0) {
                    v389 = v389.e();
                    v390 = 11844;
                    v391 = v19 ^ 0xA5874D78CDC731B;
                    if (((int)(NativeSupport.raw(63560, v388))) == 0) {
                        v245 = Object.lookup();
                        return null;
                        v247 = new Class[3];
                        v247[0] = MethodHandles.Lookup.class;
                        v247[1] = String.class;
                        v247[2] = MethodType.class;
                        v254 = MethodType.methodType();
                        return null;
                        v245.findStatic();
                        return null;
                        v259 = new Class[2];
                        v259[0] = Integer.TYPE;
                        v259[1] = Long.TYPE;
                        v269 = MethodType.methodType();
                        v271 = new Object[3];
                        v271[0] = v245;
                        v271[1] = "g";
                        v271[2] = v269;
                        v388 = InternalUtil.invokeMethodHandle();
                        v388 = InternalUtil.spreadOf();
                        v277 = NewGlobalRef(v388);
                        v388 = sub_46EF4360ED20(a1, 63560, v277);
                    }
                    v147 = new Object[2];
                    v151 = Integer.valueOf();
                    v147[0] = v151;
                    v155 = Long.valueOf();
                    v147[1] = v155;
                    v159 = InternalUtil.invokeSpread();
                    if (v389 != 0) {
                        v389 = v389.Q(v159);
                        if (v389 != 0) {
                            if (v389 != 0) {
                                v389 = v389.toString();
                                return null;
                            }
                            // goto LABEL_203;
                        }
                        v389 = 7073;
                        v390 = v19 ^ 0x48BAFB190C3446FB;
                        if (((int)(NativeSupport.raw(63563, v388))) != 0) {
                            // label LABEL_298:
                            v282 = env;
                            v317 = NativeSupport.raw(a1, 2, Object.class, 0);
                            v321 = Integer.valueOf();
                            v317[0] = v321;
                            v325 = Long.valueOf();
                            v317[1] = v325;
                            v329 = InternalUtil.invokeSpread();
                            return null;
                            // goto LABEL_312;
                            // goto LABEL_313;
                        }
                        // label LABEL_312:
                        v330 = NativeSupport.exceptionOccurred();
                        // goto LABEL_316;
                        v282 = env;
                        v283 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v282 = env;
                        NativeSupport.raw(a1, v283, 0, MethodHandles.Lookup.class);
                        v282 = env;
                        NativeSupport.raw(a1, v283, 1, String.class);
                        v282 = env;
                        NativeSupport.raw(a1, v283, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_312;
                        }
                        v290 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_312;
                        }
                        // goto LABEL_312;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_312;
                        }
                        v292 = env;
                        if (self.findStatic != 0) {
                            v385 = NativeSupport.raw(a1, "a");
                            v280.findStatic();
                            // goto LABEL_312;
                            v282 = env;
                            if (Class.class == 0) {
                                // goto LABEL_313;
                            }
                            v296 = NativeSupport.raw(a1, 2, Class.class, 0, v385, v290, MethodHandles.Lookup.class);
                            if (Integer.class == 0) {
                                // goto LABEL_312;
                            }
                            v300 = env;
                            v301 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v296[0] = v301;
                            if (Long.class == 0) {
                                // goto LABEL_312;
                            }
                            v300 = env;
                            v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v296[1] = v305;
                            if (MethodType.class == 0) {
                                // goto LABEL_312;
                            }
                            v307 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_312;
                            }
                            v282 = env;
                            v309 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
                            v309[0] = v280;
                            v309[1] = "g";
                            v309[2] = v307;
                            v388 = InternalUtil.invokeMethodHandle();
                            v388 = InternalUtil.spreadOf();
                            v315 = NewGlobalRef(v388);
                            v388 = sub_46EF4360ED20(a1, 63563, v315);
                            // goto LABEL_298;
                            // goto LABEL_312;
                            // goto LABEL_313;
                            v330 = NativeSupport.raw(a1);
                        } else {
                            v330 = NativeSupport.raw(a1);
                        }
                        // label LABEL_316:
                        v195 = env;
                        if ((NativeSupport.raw(a1, v330, RuntimeException.class)) != 0) {
                            if (((int)(NativeSupport.raw(63564, v388))) == 0) {
                                v334 = Object.lookup();
                                return null;
                                v336 = new Class[3];
                                v336[0] = MethodHandles.Lookup.class;
                                v336[1] = String.class;
                                v336[2] = MethodType.class;
                                v343 = MethodType.methodType();
                                return null;
                                v334.findStatic();
                                return null;
                                v348 = new Class[3];
                                v348[0] = Object.class;
                                v348[1] = Long.TYPE;
                                v348[2] = Long.TYPE;
                                v357 = MethodType.methodType();
                                v359 = new Object[3];
                                v359[0] = v334;
                                v359[1] = "Y";
                                v359[2] = v357;
                                v388 = InternalUtil.invokeMethodHandle();
                                v388 = InternalUtil.spreadOf();
                                v365 = NewGlobalRef(v388);
                                v388 = sub_46EF4360ED20(a1, 63564, v365);
                            }
                            v367 = new Object[3];
                            v367[0] = v330;
                            v372 = Long.valueOf();
                            v367[1] = v372;
                            v373 = Long.valueOf();
                            v367[2] = v373;
                            v377 = InternalUtil.invokeSpread();
                            // label LABEL_201:
                            if (v377 != 0) {
                                v208 = env;
                                // label LABEL_359:
                                NativeSupport.raw(a1);
                                return null;
                            }
                            // goto LABEL_203;
                        }
                        // goto LABEL_358;
                        // goto LABEL_357;
                        // label LABEL_313:
                        v330 = NativeSupport.raw(a1);
                        // goto LABEL_316;
                    }
                }
                // label LABEL_203:
                // label LABEL_204:
                return null;
            } else {
                v120 = env;
                if (NullPointerException.class == 0) {
                    v121 = NativeSupport.raw(a1);
                    // label LABEL_111:
                    v124 = env;
                    if (RuntimeException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_358;
                    }
                    if ((NativeSupport.raw(a1, v121, RuntimeException.class)) == 0) {
                        if ((v121 instanceof RuntimeException) != 0) {
                            // label LABEL_191:
                            if (((int)(NativeSupport.raw(63550, v388))) == 0) {
                                v212 = Object.lookup();
                                return null;
                                v214 = new Class[3];
                                v214[0] = MethodHandles.Lookup.class;
                                v214[1] = String.class;
                                v214[2] = MethodType.class;
                                v221 = MethodType.methodType();
                                return null;
                                v212.findStatic();
                                return null;
                                v226 = new Class[3];
                                v226[0] = Object.class;
                                v226[1] = Long.TYPE;
                                v226[2] = Long.TYPE;
                                v235 = MethodType.methodType();
                                v237 = new Object[3];
                                v237[0] = v212;
                                v237[1] = "Y";
                                v237[2] = v235;
                                v388 = InternalUtil.invokeMethodHandle();
                                v388 = InternalUtil.spreadOf();
                                v243 = NewGlobalRef(v388);
                                v388 = sub_46EF4360ED20(a1, 63550, v243);
                            }
                            v197 = new Object[3];
                            v197[0] = v121;
                            v202 = Long.valueOf();
                            v197[1] = v202;
                            v203 = Long.valueOf();
                            v197[2] = v203;
                            v207 = InternalUtil.invokeSpread();
                            // goto LABEL_201;
                        }
                        // label LABEL_358:
                        v208 = env;
                        // goto LABEL_359;
                    }
                    if (((int)(NativeSupport.raw(63548, v388))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_133;
                        }
                        if (lookup == 0) {
                            // goto LABEL_133;
                        }
                        v140 = Object.lookup();
                        // goto LABEL_133;
                        v69 = env;
                        if (Class.class == 0) {
                            // goto LABEL_188;
                        }
                        v163 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v69 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_188;
                        }
                        NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
                        v69 = env;
                        if (String.class == 0) {
                            // goto LABEL_188;
                        }
                        NativeSupport.raw(a1, v163, 1, String.class);
                        v69 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_188;
                        }
                        NativeSupport.raw(a1, v163, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_133;
                        }
                        v170 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_133;
                        }
                        // goto LABEL_133;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_133;
                        }
                        v95 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_235;
                        }
                        v381 = NativeSupport.raw(a1, "c");
                        v140.findStatic();
                        // goto LABEL_133;
                        v69 = env;
                        if (Class.class == 0) {
                            // goto LABEL_188;
                        }
                        v175 = NativeSupport.raw(a1, 3, Class.class, 0, v381, v170, MethodHandles.Lookup.class, v388);
                        v69 = env;
                        if (Object.class == 0) {
                            // goto LABEL_188;
                        }
                        NativeSupport.raw(a1, v175, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_133;
                        }
                        v103 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_267:
                            v141 = NativeSupport.raw(a1);
                            // label LABEL_189:
                            v195 = env;
                            if ((NativeSupport.raw(a1, v141, RuntimeException.class)) != 0) {
                                // goto LABEL_191;
                            }
                            // goto LABEL_358;
                            // label LABEL_357:
                            NativeSupport.raw(a1);
                            // goto LABEL_358;
                        }
                        v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v175[1] = v181;
                        v175[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_133;
                        }
                        v185 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_133;
                        }
                        v69 = env;
                        if (Object.class == 0) {
                            // goto LABEL_188;
                        }
                        v187 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
                        v187[0] = v140;
                        v187[1] = "Y";
                        v187[2] = v185;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_133;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_133;
                        }
                        v388 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_133;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_133;
                        }
                        v388 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_133;
                        }
                        v193 = NewGlobalRef(v388);
                        v388 = sub_46EF4360ED20(a1, 63548, v193);
                    }
                    v69 = env;
                    if (Object.class == 0) {
                        // goto LABEL_188;
                    }
                    v127 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
                    v127[0] = v121;
                    if (Long.class == 0) {
                        // goto LABEL_133;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_133;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_133;
                    }
                    v133 = Long.valueOf();
                    v127[1] = v133;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    v134 = Long.valueOf();
                    v127[2] = v134;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_133;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_133;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_133;
                    }
                    v138 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    if (v138 != 0) {
                        Throw();
                        // goto LABEL_133;
                    }
                    v103 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_133;
                    // goto LABEL_267;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v121 = NativeSupport.exceptionOccurred();
            // goto LABEL_111;
        }
        v35 = Object.lookup();
        v37 = new Class[3];
        v37[0] = MethodHandles.Lookup.class;
        v37[1] = String.class;
        v37[2] = MethodType.class;
        v44 = MethodType.methodType();
        v394 = v35.findStatic();
        v49 = new Class[2];
        v55 = GetStaticObjectField(Long.class);
        v49[0] = v55;
        v49[1] = Long.TYPE;
        v58 = MethodType.methodType();
        v60 = new Object[3];
        v60[0] = v35;
        v60[1] = "Y";
        v60[2] = v58;
        v388 = InternalUtil.invokeMethodHandle();
        v388 = InternalUtil.spreadOf();
        v66 = NewGlobalRef(v388);
        v388 = sub_46EF4360ED20(a1, 63535, v66);
        // goto LABEL_19;
    }

    public static void K(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String N() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef403309c0  ((Ljava/lang/Exception;)Ljava/lang/Exception;)
    // lift confidence: high
    private static Exception a(Exception arg0) {
        return arg0;
    }

    // native EA: 0x46ef403309d0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef40331160  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3E86;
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
        if (SY.class == 0) {
            // goto LABEL_186;
        }
        if (SY.f == 0) {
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
        if (SY.f == 0) {
            // goto LABEL_183;
        }
        v129 = SY.f.get(v9);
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
        if (SY.class == 0) {
            // goto LABEL_23;
        }
        if (SY.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (SY.g == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, SY.class, SY.g);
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
        if (((int)(NativeSupport.raw(63551, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 63551, v84);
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
        if (((int)(NativeSupport.raw(63552, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 63552, v108);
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
                    v129 = NativeSupport.raw(a1, SY.class, SY.g);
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
                                    if (SY.e == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= SY.e.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(63554, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 63554, v112);
                                    }
                                    if (SY.e[0] == 0) {
                                        break;
                                    }
                                    v129 = SY.e[0].getBytes(v106);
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
                                    v129 = SY.a(v129);
                                    if (SY.f == 0) {
                                        break;
                                    }
                                    v129 = SY.f.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(63553, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x590053002F0061);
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
                v30 = sub_46EF4360ED20(a1, 63553, v58);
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

    // native EA: 0x46ef40332e60  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef40332f60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = SY.a(v67);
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

    // native EA: 0x46ef40333aa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SY.class == 0) {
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
        if (SY.class == 0) {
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
        if (((int)(NativeSupport.raw(63555, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 63555, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(63556, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 63556, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(63557, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 63557, v82);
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
            super.<init>(v89, SY.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef40334c50  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x534A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (SY.j == 0) {
            // goto LABEL_206;
        }
        v158 = SY.j.get(v9);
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
        if (SY.i == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= SY.i.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(SY.i, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(SY.i, v40, 2);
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
        if (SY.l == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = SY.l.get(v158);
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
            if (((int)(NativeSupport.raw(63558, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 63558, v119);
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
            if (((int)(NativeSupport.raw(63559, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 63559, v125);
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
                        if (((int)(NativeSupport.raw(63562, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x590053002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 63562, v155);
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
            if (SY.class == 0) {
                // goto LABEL_185;
            }
            if (SY.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (SY.l == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, SY.class, SY.l);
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
        if (SY.j == 0) {
            // goto LABEL_206;
        }
        v158 = SY.j.putIfAbsent(v9);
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

    // native EA: 0x46ef40336f30  ((IJIIJ)I)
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

    // native EA: 0x46ef40337000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = SY.b(v73);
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

    // native EA: 0x46ef40337c00  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SY.class == 0) {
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
        if (((int)(NativeSupport.raw(63565, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 63565, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(63566, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 63566, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(63567, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 63567, v86);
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

    // native EA: 0x46ef40338e70  ((JJ)I)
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
        if (SY.class == 0) {
            // goto LABEL_138;
        }
        if (SY.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SY.n == 0) {
            // goto LABEL_135;
        }
        if (v6 >= SY.n.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (SY.n[0] != 0) {
            // goto LABEL_7;
        }
        if (SY.class == 0) {
            // goto LABEL_138;
        }
        if (SY.m == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (SY.m == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= SY.m.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((SY.m[0] != 0) && ((SY.m[0] instanceof String) != 0)) {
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
                    v62 = ((-33) + ((v5 >> 35) & 0x7F)) + ((((-33) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = SY.m[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (SY.m[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = SY.m[0].toCharArray();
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
                        if (SY.class == 0) {
                            break;
                        }
                        if (SY.n == 0) {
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
                        if (SY.n == 0) {
                            // goto LABEL_135;
                        }
                        SY.n[(int)v6] = v50;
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

    // native EA: 0x46ef40339d30  (()V)
    // lift confidence: low
    private static void a() {
            long v32;
            long v34;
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
            long v69;
            long v71;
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
            long v84;
            long v85;
            Object[] v101 = new Object[4];
            Object[] v104 = new Object[3];
            Object[] v106 = new Object[4];
            Object[] v108 = new Object[5];
            Object[] v111 = new Object[5];
            Object[] v113 = new Object[8];
            Object[] v116 = new Object[4];
            Object[] v117 = new Object[4];
            Object[] v118 = new Object[8];
            Object[] v120 = new Object[8];
            Object[] v122 = new Object[11];

        if (((int)(NativeSupport.raw(63568, v85))) != 0) {
            if (SY.m == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            v32 = NativeSupport.newString(&0x400760015003E);
            v85 = v32.intern();
            v34 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 63568, v34);
            if (SY.m == 0) {
                // goto LABEL_62;
            }
        }
        SY.m[0] = v85;
        if (((int)(NativeSupport.raw(63569, v84))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v36 = NativeSupport.newString(stack);
            v84 = v36.intern();
            v38 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 63569, v38);
        }
        SY.m[1] = v84;
        if (((int)(NativeSupport.raw(63570, v83))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v83 = v39.intern();
            v41 = NewGlobalRef(v83);
            v83 = sub_46EF4360ED20(env, 63570, v41);
        }
        SY.m[2] = v83;
        if (((int)(NativeSupport.raw(63571, v82))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x36001700360078);
            v82 = v42.intern();
            v44 = NewGlobalRef(v82);
            v82 = sub_46EF4360ED20(env, 63571, v44);
        }
        SY.m[3] = v82;
        SY.m[4] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(63572, v81))) != 0) {
            if (SY.n == 0) {
                // goto LABEL_62;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v81 = v45.intern();
            v47 = NewGlobalRef(v81);
            v81 = sub_46EF4360ED20(env, 63572, v47);
            if (SY.n == 0) {
                // goto LABEL_62;
            }
        }
        SY.n[4] = v81;
        SY.m[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(63573, v80))) != 0) {
            if (SY.n != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v80 = v48.intern();
            v50 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 63573, v50);
            if (SY.n != 0) {
                // label LABEL_36:
                SY.n[5] = v80;
                if (((int)(NativeSupport.raw(63574, v79))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v79 = v51.intern();
                    v53 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 63574, v53);
                }
                SY.m[6] = v79;
                if (((int)(NativeSupport.raw(63575, v78))) != 0) {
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
                    v54 = NativeSupport.newString(stack);
                    v78 = v54.intern();
                    v56 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 63575, v56);
                }
                SY.m[7] = v78;
                if (((int)(NativeSupport.raw(63576, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v77 = v57.intern();
                    v59 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 63576, v59);
                }
                SY.m[8] = v77;
                if (((int)(NativeSupport.raw(63577, v76))) != 0) {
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
                    v60 = NativeSupport.newString(stack);
                    v76 = v60.intern();
                    v62 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 63577, v62);
                }
                SY.m[9] = v76;
                if (((int)(NativeSupport.raw(63578, v75))) != 0) {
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
                    v75 = v63.intern();
                    v65 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 63578, v65);
                }
                SY.m[10] = v75;
                if (((int)(NativeSupport.raw(63579, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v74 = v66.intern();
                    v68 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 63579, v68);
                }
                SY.m[11] = v74;
                if (((int)(NativeSupport.raw(63580, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v73 = v69.intern();
                    v71 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 63580, v71);
                }
                SY.m[12] = v73;
                return;
            }
        }
        // label LABEL_62:
    }

    // native EA: 0x46ef4033b4f0  ((JJ)Ljava/lang/Class;)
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

        v53 = SY.a(arg0);
        v54 = v53;
        if (SY.m == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= SY.m.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((SY.m[0] == 0) || (v15 = SY.m[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((SY.m[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (SY.class == 0) {
            // goto LABEL_41;
        }
        if (SY.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (SY.n == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, SY.class, SY.n);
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
        if (SY.class == 0) {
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
        if (SY.class == 0) {
            // goto LABEL_41;
        }
        if (SY.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, SY.class, SY.m);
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

    // native EA: 0x46ef4033bcd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef4033c150  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (SY.class == 0) {
            // goto LABEL_4;
        }
        if (SY.a == 0) {
            // goto LABEL_4;
        }
        v30 = SY.a(arg0);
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
                if (SY.class == 0) {
                    // goto LABEL_4;
                }
                if (SY.b == 0) {
                    // goto LABEL_4;
                }
                v30 = SY.b(v30);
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

    // native EA: 0x46ef4033c530  ((JJ)Ljava/lang/reflect/Field;)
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

        if (SY.class == 0) {
            // goto LABEL_4;
        }
        if (SY.a == 0) {
            // goto LABEL_4;
        }
        v150 = SY.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SY.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (SY.m == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= SY.m.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (SY.m[0] != 0) {
            v16 = SY.m[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (SY.n == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (SY.n == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < SY.n.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (SY.n[0] != 0) {
                        v150 = SY.n[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (SY.n[0] != 0) {
                            v150 = SY.n[0].substring(v151);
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
                            if (SY.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SY.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = SY.b(v150);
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
                            if (SY.n[0] != 0) {
                                v150 = SY.n[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (SY.n[0] != 0) {
                                    v150 = SY.n[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (SY.n[0] != 0) {
                                        v150 = SY.n[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = SY.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (SY.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = SY.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (SY.m == 0) {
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
                                                if (SY.m == 0) {
                                                    // goto LABEL_182;
                                                }
                                                SY.m[(int)v151] = v124;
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
                                                        if (SY.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SY.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = SY.b(v150);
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
                                            if (SY.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SY.n[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(63581, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 63581, v94);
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
                                                if (((int)(NativeSupport.raw(63582, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 63582, v148);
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
                                            if (SY.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = SY.n[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = SY.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (SY.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (SY.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = SY.b(&0x1AAEDAB52D06E);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = SY.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (SY.class == 0) {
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
        v108 = SY.m[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (SY.m[0] == 0) {
            // goto LABEL_182;
        }
        v150 = SY.m[0].getKey();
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

    // native EA: 0x46ef4033e510  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef4033ec90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (SY.class == 0) {
            // goto LABEL_4;
        }
        if (SY.a == 0) {
            // goto LABEL_4;
        }
        v37 = SY.a(arg0);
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
                if (SY.class == 0) {
                    // goto LABEL_4;
                }
                if (SY.b == 0) {
                    // goto LABEL_4;
                }
                v37 = SY.b(v37);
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

    // native EA: 0x46ef4033f0f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (SY.class == 0) {
            // goto LABEL_4;
        }
        if (SY.a == 0) {
            // goto LABEL_4;
        }
        v315 = SY.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SY.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (SY.m == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= SY.m.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((SY.m[0] == 0) || (v16 = SY.m[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = SY.m[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (SY.m[0] != 0) {
                v315 = SY.m[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.n == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.n.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
        if (SY.class == 0) {
            // goto LABEL_4;
        }
        if (SY.b == 0) {
            // goto LABEL_4;
        }
        v315 = SY.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
                if (SY.class == 0) {
                    // goto LABEL_4;
                }
                if (SY.b == 0) {
                    // goto LABEL_4;
                }
                v315 = SY.b(v315);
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
        if (SY.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (SY.a == 0) {
                // goto LABEL_4;
            }
            v315 = SY.a(&AbstractMap.SimpleImmutableEntry.n[0]);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(63583, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 63583, v105);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = SY.b(&0x1AAEDAB52D06E);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.n[0].getInterfaces();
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
                            if (SY.class == 0) {
                                // goto LABEL_4;
                            }
                            if (SY.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = SY.b(v315);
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
                        if (SY.m == 0) {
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
                        if (SY.m == 0) {
                            // goto LABEL_289;
                        }
                        SY.m[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(63584, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 63584, v172);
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
                        if (((int)(NativeSupport.raw(63585, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 63585, v197);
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
                        if (SY.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SY.m[0].getName();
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
                        if (SY.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = SY.m[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.n[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.n[0][0];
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
                                if (((int)(NativeSupport.raw(63586, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 63586, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.n[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.n[0].toString();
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
                        if (SY.class == 0) {
                            // goto LABEL_4;
                        }
                        if (SY.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = SY.b(&0x1AAEDAB52D06E);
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
            if (SY.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.m == 0) {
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
        if (Class.m == 0) {
            // goto LABEL_289;
        }
        Class.m[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef40342610  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 164) {
            if ((((int)v138) != 86) && (((int)v138) != 119)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 252) || (((int)v138) == 165)) {
            // label LABEL_11:
            if (SY.class == 0) {
                // goto LABEL_22;
            }
            if (SY.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (SY.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, SY.class, SY.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (SY.m == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, SY.class, SY.m);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (SY.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, SY.class, SY.a, arg4);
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
                        case 165:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 119:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 86:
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
        if (SY.class == 0) {
            // goto LABEL_22;
        }
        if (SY.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, SY.class, SY.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (SY.m == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, SY.class, SY.m);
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
        if (SY.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, SY.class, SY.a, arg4);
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
                                if (v138 == 89) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 203) {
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
        if (((int)(NativeSupport.raw(63587, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 63587, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(63588, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 63588, v110);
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
        if (((int)(NativeSupport.raw(63589, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 63589, v113);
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

    // native EA: 0x46ef40344430  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = SY.a(arg0);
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

    // native EA: 0x46ef40344ab0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (SY.class == 0) {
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
        if (SY.class == 0) {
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
        if (((int)(NativeSupport.raw(63590, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 63590, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(63591, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 63591, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(63592, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 63592, v79);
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
            super.<init>(v86, SY.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef40345c60  (()V)
    // lift confidence: low
    private static void _4a31c2d27e979805de26d0920f8c2562() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v54;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v85;
            long v87;
            long v93;
            long v94;
            long v96;
            long v97;
            long v99;
            int v101;
            long v104;
            int v105;
            long v112;
            long v119;
            long v120;
            long v122;
            int v127;
            int v130;
            int v134;
            long v135;
            int v139;
            long v145;
            long v146;
            long v148;
            long v157;
            int v159;
            int v162;
            long v163;
            int v172;
            long v173;
            long v175;
            int v179;
            long v180;
            int v184;
            long v191;
            long v198;
            long v204;
            long v210;
            long v220;
            long v222;
            long v228;
            long v230;
            long v234;
            long v238;
            long v242;
            long v248;
            long v254;
            long v260;
            long v270;
            long v272;
            long v278;
            long v280;
            long v284;
            long v288;
            long v292;
            long v298;
            long v303;
            long v304;
            long v306;
            long v311;
            long v312;
            long v314;
            long v318;
            long v322;
            int v323;
            int v324;
            long v331;
            int v333;
            long v345;
            long v350;
            long v352;
            long v353;
            long v355;
            long v366;
            long v367;
            long v369;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            int v404;
            int v406;
            long v408;
            int v409;
            long v411;
            int v412;
            long v414;
            int v415;
            long v417;
            int v418;
            int v420;
            int v424;
            long v425;
            int v426;
            long v427;
            int v428;
            long v429;
            int v430;
            long v431;
            int v432;
            long v433;
            int v434;
            long v435;
            int v436;
            long v437;
            int v438;
            long v439;
            int v440;
            long v452;
            int v459;
            long v460;
            long v462;
            long v464;
            long v465;
            long v467;
            long v470;
            long v472;
            long v474;
            long v476;
            long v478;
            long v480;
            long v482;
            long v484;
            int v491;
            int v494;
            long v503;
            long v509;
            long v511;
            long v518;
            long v527;
            long v534;
            long v536;
            long v542;
            long v544;
            long v548;
            long v552;
            long v556;
            long v567;
            long v568;
            long v569;
            long v570;
            long v573;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v580;
            long v581;
            long v582;
            long v583;
            long v596;
            long v597;
            long v598;
            long v599;
            long v600;
            long v601;
            long v602;
            long v603;
            long v604;
            long v605;
            long v606;
            long v607;
            int v674;
            int v677;
            Object[] v678 = new Object[2];
            Object[] v680 = new Object[2];
            Object[] v682 = new Object[2];
            Object[] v684 = new Object[4];
            Object[] v686 = new Object[4];
            Object[] v687 = new Object[6];
            Object[] v688 = new Object[12];
            Object[] v690 = new Object[34];
            Object[] v693 = new Object[49];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v567 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v567 == 0) {
            // goto LABEL_540;
        }
        v567 = v567.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.mv == 0) {
            // goto LABEL_4;
        }
        v567 = odd.mv(v567);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SY.class == 0) {
            // goto LABEL_4;
        }
        if (SY.c == 0) {
            // goto LABEL_4;
        }
        SY.c = v567;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = SY.c ^ 0x13725DC55EA8;
        v567 = (int)(((SY.c ^ 0x13725DC55EA8) >> 32) >>> 32);
        v567 = 13;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v567 = new Object[(int)v567];
        if (v567 == 0) {
            // goto LABEL_4;
        }
        if (SY.m == 0) {
            // goto LABEL_4;
        }
        SY.m = v567;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v567 = 13;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v567 = new String[(int)v567];
        if (v567 == 0) {
            // goto LABEL_4;
        }
        if (SY.n == 0) {
            // goto LABEL_4;
        }
        SY.n = v567;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SY.a == 0) {
            // goto LABEL_4;
        }
        SY.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v569.m256i_i64[0] = v25;
        v569.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v569.m256i_i64[0] == 0) {
            // goto LABEL_540;
        }
        super.<init>(v569.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SY.class == 0) {
            // goto LABEL_4;
        }
        if (SY.g == 0) {
            // goto LABEL_4;
        }
        SY.g = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v569.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(63594, v577))) == 0) {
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
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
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
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v578 = v59.findStatic();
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
            v76[0] = Object.class;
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
            v85 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v87 = new Object[3];
            v87[0] = v59;
            v87[1] = "Y";
            v87[2] = v85;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v577 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v577 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v93 = NewGlobalRef(v577);
            v577 = sub_46EF4360ED20(a1, 63594, v93);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(63595, v607))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v94 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v607 = v94.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v96 = NewGlobalRef(v607);
            v41 = sub_46EF4360ED20(a1, 63595, v96);
        }
        v567 = Cipher.getInstance(v41);
        v568 = (int)(((int)(v567 >>> 32)) >>> 32);
        v568 = 2;
        if (((int)(NativeSupport.raw(63596, v606))) != 0) {
        } else {
            __rdtsc();
            v97 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v606 = v97.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v606);
            v46 = sub_46EF4360ED20(a1, 63596, v99);
        }
        v569.m256i_i64[0] = v46;
        v569.m256i_i64[0] = SecretKeyFactory.getInstance(v569);
        v569.m256i_i32[2] = 8;
        v50 = new byte[8];
        v569.m256i_i64[1] = v50;
        if (v50 != 0) {
            v569.m256i_i64[2] = v50;
            v569.m256i_i32[6] = 0;
            v581 = HIBYTE(SY.c);
            v578 = SHIBYTE(SY.c);
            v570 = (int)(SHIBYTE(SY.c));
            if ((v569.m256i_i32[6] >= v50.length) || (v569.m256i_i32[6] < 0)) {
                // label LABEL_484:
                // goto LABEL_541;
            }
            NativeSupport.setByteArrayRegion(v50, v569.m256i_u32[6], 1, v570);
            while (1) {
                v569.m256i_i64[2] = v569.m256i_i64[1];
                v569.m256i_i32[6] = 1;
                v104 = ((long)(v14 << 8)) >> 56;
                v570 = (int)(((int)(v104 >>> 32)) >>> 32);
                v570 = (byte)v104;
                if (v569.m256i_i64[1] == 0) {
                    break;
                }
                v105 = v569.m256i_i64[1].length;
                if ((v569.m256i_i32[6] >= v105) || (v569.m256i_i32[6] < 0)) {
                    // goto LABEL_484;
                }
                NativeSupport.setByteArrayRegion(v569.m256i_i64[1], v569.m256i_u32[6], 1, v570);
                if (0 >= 0xFF) {
                    v677 = *v569.m256i_i8;
                    *v569.m256i_i8 = v677;
                } else {
                    v101 = 0 + 1;
                }
                v569.m256i_i32[4] = ++v55;
                v569.m256i_i32[6] = 8;
                v54 = 8 + 8;
                if (8 == 56) {
                    v569.m256i_i64[2] = new DESKeySpec();
                    if (v569.m256i_i64[2] != 0) {
                        *(v569.m256i_u64[2]) = *(v569.m256i_u64[1]);
                        v569.m256i_i64[1] = v569.m256i_i64[3];
                        v569.m256i_i64[2] = v569.m256i_i64[3];
                        v569.m256i_i64[3] = v569.m256i_i64[2];
                        if (v569.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v569.m256i_u64[3]);
                        if (v569.m256i_i64[0] == 0) {
                            break;
                        }
                        v569.m256i_i64[0] = v569.m256i_i64[0].generateSecret(v569.m256i_u64[1]);
                        v112 = new IvParameterSpec();
                        v569.m256i_i64[1] = v112;
                        if (v112 != 0) {
                            v569.m256i_i64[2] = v112;
                            v569.m256i_i32[6] = 8;
                            v569.m256i_i64[3] = new byte[8];
                            if (v569.m256i_i64[3] != 0) {
                                if (v569.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v569.m256i_u64[3]);
                                if (v567 == 0) {
                                    break;
                                }
                                v567.init(v568);
                                v567 = 6;
                                v567 = new String[(int)v567];
                                if (v567 != 0) {
                                    v567 = 0;
                                    if (((int)(NativeSupport.raw(63597, v605))) != 0) {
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
                                        v120 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v605 = v120.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v122 = NewGlobalRef(v605);
                                        v119 = sub_46EF4360ED20(a1, 63597, v122);
                                    }
                                    v567 = sub_46EF4360F510(a1, v119);
                                    // label LABEL_132:
                                    v573 = v101;
                                    v576 = 0;
                                    v134 = (-1) + 1;
                                    v568 = (-1) + 1;
                                    v135 = (int)(((int)(v568 >>> 32)) >>> 32);
                                    v569.m256i_i32[2] = 48;
                                    v135 = (48 + (-1)) + 1;
                                    v569.m256i_i64[0] = v135;
                                    if (v119 == 0) {
                                        break;
                                    }
                                    v567 = v119.substring(v568);
                                    while (1) {
                                        v575 = v573;
                                        v582 = v576;
                                        v576 = v567;
                                        v596 = 48;
                                        v568 = -1;
                                        if (((int)(NativeSupport.raw(63603, v603))) != 0) {
                                        } else {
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
                                            v603 = v146.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v148 = NewGlobalRef(v603);
                                            v145 = sub_46EF4360ED20(a1, 63603, v148);
                                        }
                                        v569.m256i_i64[0] = v145;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v567 == 0) {
                                            // goto LABEL_540;
                                        }
                                        v568 = v567.getBytes(v569);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v569.m256i_i64[0] = v568;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v567 == 0) {
                                            // goto LABEL_540;
                                        }
                                        v568 = v567.doFinal(v569);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (SY.class == 0) {
                                            break;
                                        }
                                        if (SY.a == 0) {
                                            break;
                                        }
                                        v568 = SY.a(v568);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v568 == 0) {
                                            // goto LABEL_540;
                                        }
                                        v568 = v568.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v575) >= 0xFF) {
                                            v157 = v568;
                                        } else {
                                            v159 = v575 + 1;
                                        }
                                        v580 = v159;
                                        v569.m256i_i32[0] = v582;
                                        v569.m256i_i64[0] = v568;
                                        if (((int)v157) != 0) {
                                            if (v567 == 0) {
                                                // goto LABEL_540;
                                            }
                                            v567[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v567 = v134 + v596;
                                            v162 = v134 + v596;
                                            v568 = __PAIR64__((int)(v567 >>> 32), v576);
                                            if ((v134 + ((int)v596)) < ((int)v576)) {
                                                v596 = v134 + v596;
                                                v568 = v162;
                                                if (v119 == 0) {
                                                    // goto LABEL_540;
                                                }
                                                v567 = v119.charAt(v568);
                                                v184 = v582 + 1;
                                                v127 = v580 + 1;
                                                v130 = v582 + 1;
                                                if (((int)v580) == 255) {
                                                }
                                                // goto LABEL_132;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(63598, v604))) != 0) {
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
                                                v173 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v604 = v173.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v175 = NewGlobalRef(v604);
                                                v163 = sub_46EF4360ED20(a1, 63598, v175);
                                            }
                                            v567 = sub_46EF4360F510(a1, v163);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v567 == 0) {
                                                // goto LABEL_540;
                                            }
                                            v567[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v567 = v134 + v596;
                                            v568 = __PAIR64__((int)(v567 >>> 32), v576);
                                            if ((v134 + ((int)v596)) >= ((int)v576)) {
                                                SY.e = v567;
                                                v191 = new ConcurrentHashMap();
                                                if (v191 != 0) {
                                                    if (v191 == 0) {
                                                        // goto LABEL_540;
                                                    }
                                                    super.<init>();
                                                    SY.f = v191;
                                                    v567 = 27272;
                                                    v569.m256i_i64[0] = v14;
                                                    v568 = SY.c ^ 0x12C5C9E34F04B6A4;
                                                    if (((int)(NativeSupport.raw(63599, v577))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v582 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v198 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v198[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v198[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v198[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v204 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v582.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v210 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v210[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v210[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v220 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v222 = new Object[3];
                                                        v222[0] = v582;
                                                        v222[1] = "g";
                                                        v222[2] = v220;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v577 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v577 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v228 = NewGlobalRef(v577);
                                                        v577 = sub_46EF4360ED20(a1, 63599, v228);
                                                    }
                                                    v230 = new Object[2];
                                                    v234 = Integer.valueOf();
                                                    v230[0] = v234;
                                                    v238 = Long.valueOf();
                                                    v230[1] = v238;
                                                    v242 = InternalUtil.invokeSpread();
                                                    SY.d = v242;
                                                    v567 = 10391;
                                                    v569.m256i_i64[0] = v14;
                                                    v568 = SY.c ^ 0x74DFA7BECF31F4B9;
                                                    if (((int)(NativeSupport.raw(63601, v577))) == 0) {
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (lookup == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v582 = Object.lookup();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v248 = new Class[3];
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v248[0] = MethodHandles.Lookup.class;
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v248[1] = String.class;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v248[2] = MethodType.class;
                                                        if (MethodType.methodType == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v254 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (MethodHandles.Lookup.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.findStatic == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v582.findStatic();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        // goto LABEL_4;
                                                        if (Class.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v260 = new Class[2];
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Integer.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v260[0] = Integer.TYPE;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Long.TYPE == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v260[1] = Long.TYPE;
                                                        if (MethodType.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v270 = MethodType.methodType();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Object.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v272 = new Object[3];
                                                        v272[0] = v582;
                                                        v272[1] = "g";
                                                        v272[2] = v270;
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v577 = InternalUtil.invokeMethodHandle();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (InternalUtil.spreadOf == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v577 = InternalUtil.spreadOf();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v278 = NewGlobalRef(v577);
                                                        v577 = sub_46EF4360ED20(a1, 63601, v278);
                                                    }
                                                    v280 = new Object[2];
                                                    v284 = Integer.valueOf();
                                                    v280[0] = v284;
                                                    v288 = Long.valueOf();
                                                    v280[1] = v288;
                                                    v292 = InternalUtil.invokeSpread();
                                                    SY.C = v292;
                                                    v298 = new HashMap();
                                                    if (v298 != 0) {
                                                        v569.m256i_i32[0] = 13;
                                                        if (v298 == 0) {
                                                            // goto LABEL_540;
                                                        }
                                                        super.<init>(v569);
                                                        SY.l = v298;
                                                        if (((int)(NativeSupport.raw(63606, v602))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            __rdtsc();
                                                            v304 = NativeSupport.newString(stack);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v602 = v304.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v306 = NewGlobalRef(v602);
                                                            v303 = sub_46EF4360ED20(a1, 63606, v306);
                                                        }
                                                        if (Cipher.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Cipher.getInstance == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v567 = Cipher.getInstance(v303);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v568 = (int)(((int)(v567 >>> 32)) >>> 32);
                                                        v568 = 2;
                                                        if (((int)(NativeSupport.raw(63608, v601))) != 0) {
                                                        } else {
                                                            __rdtsc();
                                                            v312 = NativeSupport.newString(&4522052);
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.intern == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v601 = v312.intern();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v314 = NewGlobalRef(v601);
                                                            v311 = sub_46EF4360ED20(a1, 63608, v314);
                                                        }
                                                        v569.m256i_i64[0] = v311;
                                                        if (SecretKeyFactory.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (SecretKeyFactory.getInstance == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v569.m256i_i64[0] = SecretKeyFactory.getInstance(v569);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v569.m256i_i32[2] = 8;
                                                        v318 = new byte[8];
                                                        v569.m256i_i64[1] = v318;
                                                        if (v318 == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v569.m256i_i64[2] = v318;
                                                        v569.m256i_i32[6] = 0;
                                                        v570 = __PAIR64__((int)(v581 >>> 32), v578);
                                                        if ((v569.m256i_i32[6] >= v318.length) || (v569.m256i_i32[6] < 0)) {
                                                            // goto LABEL_484;
                                                        }
                                                        NativeSupport.setByteArrayRegion(v318, v569.m256i_u32[6], 1, v570);
                                                        while (1) {
                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                            v575 = 1;
                                                            v569.m256i_i32[6] = 1;
                                                            v331 = ((long)(v14 << 8)) >> 56;
                                                            v570 = (int)(((int)(v331 >>> 32)) >>> 32);
                                                            v570 = (byte)v331;
                                                            if (v569.m256i_i64[1] == 0) {
                                                                // goto LABEL_540;
                                                            }
                                                            v333 = v569.m256i_i64[1].length;
                                                            if ((v569.m256i_i32[6] >= v333) || (v569.m256i_i32[6] < 0)) {
                                                                // goto LABEL_484;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v569.m256i_i64[1], v569.m256i_u32[6], 1, v570);
                                                            if (v580 >= 0xFF) {
                                                                v674 = *v569.m256i_i8;
                                                                *v569.m256i_i8 = v674;
                                                            } else {
                                                                ++v324;
                                                            }
                                                            v323 = v575 + 1;
                                                            v569.m256i_i32[4] = v575 + 1;
                                                            v569.m256i_i32[6] = 8;
                                                            v322 = 8 + 8;
                                                            v575 = 0;
                                                            if (v322 == 64) {
                                                                if (DESKeySpec.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v569.m256i_i64[2] = new DESKeySpec();
                                                                if (v569.m256i_i64[2] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                *(v569.m256i_u64[2]) = *(v569.m256i_u64[1]);
                                                                v569.m256i_i64[1] = v569.m256i_i64[3];
                                                                v569.m256i_i64[2] = v569.m256i_i64[3];
                                                                v569.m256i_i64[3] = v569.m256i_i64[2];
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v569.m256i_i64[2] == 0) {
                                                                    // goto LABEL_540;
                                                                }
                                                                super.<init>(v569.m256i_u64[3]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (SecretKeyFactory.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.generateSecret == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v569.m256i_i64[0] == 0) {
                                                                    // goto LABEL_540;
                                                                }
                                                                v569.m256i_i64[0] = v569.m256i_i64[0].generateSecret(v569.m256i_u64[1]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (IvParameterSpec.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v345 = new IvParameterSpec();
                                                                v569.m256i_i64[1] = v345;
                                                                if (v345 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v569.m256i_i64[2] = v345;
                                                                v569.m256i_i32[6] = 8;
                                                                v569.m256i_i64[3] = new byte[8];
                                                                if (v569.m256i_i64[3] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (IvParameterSpec.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self. >= init>) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v569.m256i_i64[2] == 0) {
                                                                    // goto LABEL_540;
                                                                }
                                                                super.<init>(v569.m256i_u64[3]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.init == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v567 == 0) {
                                                                    // goto LABEL_540;
                                                                }
                                                                v567.init(v568);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v567 = 22;
                                                                v350 = new long[22];
                                                                if (v350 == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v567 = 0;
                                                                if (((int)(NativeSupport.raw(63610, v600))) != 0) {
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
                                                                    v353 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v600 = v353.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v355 = NewGlobalRef(v600);
                                                                    v352 = sub_46EF4360ED20(a1, 63610, v355);
                                                                }
                                                                v567 = sub_46EF4360F510(a1, v352);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v568 = 0;
                                                                v569.m256i_i32[0] = 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                // label LABEL_358:
                                                                v573 = v567;
                                                                v574 = 8;
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v352 == 0) {
                                                                    // goto LABEL_540;
                                                                }
                                                                v567 = v352.substring(v568);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(63616, v599))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v367 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v599 = v367.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v369 = NewGlobalRef(v599);
                                                                    v366 = sub_46EF4360ED20(a1, 63616, v369);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v567 != 0) {
                                                                    v567 = v567.getBytes(v366);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v568 = 0;
                                                                    v569.m256i_i64[0] = v567;
                                                                    v569.m256i_i32[2] = 0;
                                                                    if (v567 != 0) {
                                                                        if ((v569.m256i_i32[2] < v567.length) && (v569.m256i_i32[2] >= 0)) {
                                                                            v373 = GetPrimitiveArrayCritical(v567, 0);
                                                                            v569.m256i_i32[0] = *(v373 + v569.m256i_i32[2]);
                                                                            ReleasePrimitiveArrayCritical(v567, v373, 2);
                                                                            v569.m256i_i64[0] = ((long)v569.m256i_u32[0]) << 56;
                                                                            v569.m256i_i64[1] = v567;
                                                                            v569.m256i_i32[4] = 1;
                                                                            if ((v569.m256i_i32[4] < v567.length) && (v569.m256i_i32[4] >= 0)) {
                                                                                v375 = GetPrimitiveArrayCritical(v567, 0);
                                                                                v569.m256i_i32[2] = *(v375 + v569.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v567, v375, 2);
                                                                                v569.m256i_i64[2] = 2;
                                                                                v569.m256i_i64[0] = ((long)v569.m256i_u8[8]) << 48;
                                                                                v569.m256i_i64[1] = v567;
                                                                                if ((v569.m256i_i32[4] < v567.length) && (v569.m256i_i32[4] >= 0)) {
                                                                                    v377 = GetPrimitiveArrayCritical(v567, 0);
                                                                                    v569.m256i_i32[2] = *(v377 + v569.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v567, v377, 2);
                                                                                    v569.m256i_i64[2] = 3;
                                                                                    v569.m256i_i64[0] = ((long)v569.m256i_u8[8]) << 40;
                                                                                    v569.m256i_i64[1] = v567;
                                                                                    if ((v569.m256i_i32[4] < v567.length) && (v569.m256i_i32[4] >= 0)) {
                                                                                        v379 = GetPrimitiveArrayCritical(v567, 0);
                                                                                        v569.m256i_i32[2] = *(v379 + v569.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v567, v379, 2);
                                                                                        v569.m256i_i64[2] = 4;
                                                                                        v569.m256i_i64[0] = ((long)v569.m256i_u8[8]) << 32;
                                                                                        v569.m256i_i64[1] = v567;
                                                                                        if ((v569.m256i_i32[4] < v567.length) && (v569.m256i_i32[4] >= 0)) {
                                                                                            v381 = GetPrimitiveArrayCritical(v567, 0);
                                                                                            v569.m256i_i32[2] = *(v381 + v569.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v567, v381, 2);
                                                                                            v569.m256i_i64[2] = 5;
                                                                                            v569.m256i_i64[0] = (int)(v569.m256i_i32[2] << 24);
                                                                                            v569.m256i_i64[1] = v567;
                                                                                            if ((v569.m256i_i32[4] < v567.length) && (v569.m256i_i32[4] >= 0)) {
                                                                                                v383 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                v569.m256i_i32[2] = *(v383 + v569.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v567, v383, 2);
                                                                                                v569.m256i_i64[2] = 6;
                                                                                                v569.m256i_i64[0] = v569.m256i_u8[8] << 16;
                                                                                                v569.m256i_i64[1] = v567;
                                                                                                if ((v569.m256i_i32[4] < v567.length) && (v569.m256i_i32[4] >= 0)) {
                                                                                                    v385 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                    v569.m256i_i32[2] = *(v385 + v569.m256i_i32[4]);
                                                                                                    ReleasePrimitiveArrayCritical(v567, v385, 2);
                                                                                                    v569.m256i_i64[2] = 7;
                                                                                                    v569.m256i_i64[0] = (int)(v569.m256i_i16[4] << 8);
                                                                                                    v569.m256i_i64[1] = v567;
                                                                                                    if ((v569.m256i_i32[4] < v567.length) && (v569.m256i_i32[4] >= 0)) {
                                                                                                        v387 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                        v569.m256i_i32[2] = *(v387 + v569.m256i_i32[4]);
                                                                                                        ReleasePrimitiveArrayCritical(v567, v387, 2);
                                                                                                        v569.m256i_i64[0] = v569.m256i_u8[8];
                                                                                                        v569.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                        *(v569.m256i_u64[1]) = *v569.m256i_i8;
                                                                                                        v569.m256i_i64[0] = v569.m256i_i64[2];
                                                                                                        v569.m256i_i32[2] = 8;
                                                                                                        v389 = new byte[8];
                                                                                                        v569.m256i_i64[1] = v389;
                                                                                                        if (v389 == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v582 = 0 + 1;
                                                                                                        while (1) {
                                                                                                            v581 = v574;
                                                                                                            v573 = v573;
                                                                                                            v569.m256i_i64[2] = v389;
                                                                                                            v569.m256i_i32[6] = 0;
                                                                                                            v570 = (int)(SHIBYTE(v569.m256i_i64[1]));
                                                                                                            if (v569.m256i_i32[6] >= v389.length) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v389, v569.m256i_u32[6], 1, v570);
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v569.m256i_i32[6] = 1;
                                                                                                            v570 = (int)(SBYTE6(v569.m256i_i64[1]));
                                                                                                            v404 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v404) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v569.m256i_i64[1], v569.m256i_u32[6], 1, v570);
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v569.m256i_i32[6] = 2;
                                                                                                            v570 = (int)(SBYTE5(v569.m256i_i64[1]));
                                                                                                            v406 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v406) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v569.m256i_i64[1], v569.m256i_u32[6], 1, v570);
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v569.m256i_i32[6] = 3;
                                                                                                            v408 = (int)(v569.m256i_i64[1] >>> 32);
                                                                                                            v408 = SBYTE4(v569.m256i_i64[1]);
                                                                                                            v409 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v409) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v569.m256i_i64[1], v569.m256i_u32[6], 1, v408);
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v569.m256i_i32[6] = 4;
                                                                                                            v411 = v569.m256i_i64[1] >> 24;
                                                                                                            v411 = SBYTE3(v569.m256i_i64[1]);
                                                                                                            v412 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v412) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v569.m256i_i64[1], v569.m256i_u32[6], 1, v411);
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v569.m256i_i32[6] = 5;
                                                                                                            v414 = v569.m256i_i64[1] >> 16;
                                                                                                            v414 = SBYTE2(v569.m256i_i64[1]);
                                                                                                            v415 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v415) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v569.m256i_i64[1], v569.m256i_u32[6], 1, v414);
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v569.m256i_i32[6] = 6;
                                                                                                            v417 = v569.m256i_i64[1] >> 8;
                                                                                                            v417 = SBYTE1(v569.m256i_i64[1]);
                                                                                                            v418 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v418) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v569.m256i_i64[1], v569.m256i_u32[6], 1, v417);
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v569.m256i_i32[6] = 7;
                                                                                                            v570 = (int)(((int)(v569.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                            v570 = (byte)v569.m256i_i64[1];
                                                                                                            v420 = v569.m256i_i64[1].length;
                                                                                                            if ((v569.m256i_i32[6] >= v420) || (v569.m256i_i32[6] < 0)) {
                                                                                                                break;
                                                                                                            }
                                                                                                            NativeSupport.setByteArrayRegion(v569.m256i_i64[1], v569.m256i_u32[6], 1, v570);
                                                                                                            v569.m256i_i64[1] = v567;
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            if (Cipher.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.doFinal == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v569.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_540;
                                                                                                            }
                                                                                                            v569.m256i_i64[1] = v569.m256i_i64[1].doFinal(v569.m256i_u64[2]);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v569.m256i_i32[4] = 0;
                                                                                                            if (v569.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_540;
                                                                                                            }
                                                                                                            v424 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[4] >= v424) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[4] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v425 = GetPrimitiveArrayCritical(v569.m256i_i64[1], 0);
                                                                                                            v569.m256i_i32[2] = *(v425 + v569.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v569.m256i_i64[1], v425, 2);
                                                                                                            v569.m256i_i64[1] = ((long)v569.m256i_u32[2]) << 56;
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v569.m256i_i32[6] = 1;
                                                                                                            v426 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v426) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v427 = GetPrimitiveArrayCritical(v569.m256i_i64[1], 0);
                                                                                                            v569.m256i_i32[4] = *(v427 + v569.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v569.m256i_i64[1], v427, 2);
                                                                                                            v569.m256i_i64[3] = 2;
                                                                                                            v569.m256i_i64[1] = ((long)v569.m256i_u8[16]) << 48;
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v428 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v428) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v429 = GetPrimitiveArrayCritical(v569.m256i_i64[1], 0);
                                                                                                            v569.m256i_i32[4] = *(v429 + v569.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v569.m256i_i64[1], v429, 2);
                                                                                                            v569.m256i_i64[3] = 3;
                                                                                                            v569.m256i_i64[1] = ((long)v569.m256i_u8[16]) << 40;
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v430 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v430) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v431 = GetPrimitiveArrayCritical(v569.m256i_i64[1], 0);
                                                                                                            v569.m256i_i32[4] = *(v431 + v569.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v569.m256i_i64[1], v431, 2);
                                                                                                            v569.m256i_i64[3] = 4;
                                                                                                            v569.m256i_i64[1] = ((long)v569.m256i_u8[16]) << 32;
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v432 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v432) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v433 = GetPrimitiveArrayCritical(v569.m256i_i64[1], 0);
                                                                                                            v569.m256i_i32[4] = *(v433 + v569.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v569.m256i_i64[1], v433, 2);
                                                                                                            v569.m256i_i64[3] = 5;
                                                                                                            v569.m256i_i64[1] = (int)(v569.m256i_i32[4] << 24);
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v434 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v434) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v435 = GetPrimitiveArrayCritical(v569.m256i_i64[1], 0);
                                                                                                            v569.m256i_i32[4] = *(v435 + v569.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v569.m256i_i64[1], v435, 2);
                                                                                                            v569.m256i_i64[3] = 6;
                                                                                                            v569.m256i_i64[1] = v569.m256i_u8[16] << 16;
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v436 = v569.m256i_i64[1].length;
                                                                                                            if (v569.m256i_i32[6] >= v436) {
                                                                                                                break;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[6] < 0) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v437 = GetPrimitiveArrayCritical(v569.m256i_i64[1], 0);
                                                                                                            v569.m256i_i32[4] = *(v437 + v569.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v569.m256i_i64[1], v437, 2);
                                                                                                            v569.m256i_i64[3] = 7;
                                                                                                            v569.m256i_i64[1] = (int)(v569.m256i_i16[8] << 8);
                                                                                                            v569.m256i_i64[2] = v569.m256i_i64[1];
                                                                                                            v438 = v569.m256i_i64[1].length;
                                                                                                            if ((v569.m256i_i32[6] >= v438) || (v569.m256i_i32[6] < 0)) {
                                                                                                                break;
                                                                                                            }
                                                                                                            v439 = GetPrimitiveArrayCritical(v569.m256i_i64[1], 0);
                                                                                                            v569.m256i_i32[4] = *(v439 + v569.m256i_i32[6]);
                                                                                                            ReleasePrimitiveArrayCritical(v569.m256i_i64[1], v439, 2);
                                                                                                            v569.m256i_i64[3] = 255;
                                                                                                            v569.m256i_i64[1] = v569.m256i_u8[16];
                                                                                                            *(v569.m256i_u64[1]) = *v569.m256i_i8;
                                                                                                            v569.m256i_i64[0] = v569.m256i_i64[2];
                                                                                                            if (v575 >= 0xFF) {
                                                                                                            } else {
                                                                                                                v440 = v575 + 1;
                                                                                                            }
                                                                                                            v583 = v440;
                                                                                                            if (v569.m256i_i32[2] != 0) {
                                                                                                                if (v350 == 0) {
                                                                                                                    // goto LABEL_540;
                                                                                                                }
                                                                                                                if ((((int)v568) >= v350.length) || (((int)v568) < 0)) {
                                                                                                                    // goto LABEL_484;
                                                                                                                }
                                                                                                                SetLongArrayRegion(v350, (int)v568, 1, v569.m256i_i64[0]);
                                                                                                                v567 = v581;
                                                                                                                v568 = v573;
                                                                                                                if (((int)v581) < ((int)v573)) {
                                                                                                                    if (((int)v583) == 255) {
                                                                                                                    } else {
                                                                                                                        v491 = v583 + 1;
                                                                                                                    }
                                                                                                                    v568 = v581;
                                                                                                                    v494 = v581 + 8;
                                                                                                                    v569.m256i_i32[0] = v581 + 8;
                                                                                                                    // goto LABEL_358;
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (((int)(NativeSupport.raw(63619, v598))) != 0) {
                                                                                                                } else {
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    __rdtsc();
                                                                                                                    v460 = NativeSupport.newString(stack);
                                                                                                                    if (String.class == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    if (self.intern == 0) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v598 = v460.intern();
                                                                                                                    if (NativeSupport.hasException()) {
                                                                                                                        // goto LABEL_4;
                                                                                                                    }
                                                                                                                    v462 = NewGlobalRef(v598);
                                                                                                                    v452 = sub_46EF4360ED20(a1, 63619, v462);
                                                                                                                }
                                                                                                                v567 = sub_46EF4360F510(a1, v452);
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                            } else {
                                                                                                                if (v567 == 0) {
                                                                                                                    // goto LABEL_540;
                                                                                                                }
                                                                                                                if ((((int)v452) >= v567.length) || (((int)v452) < 0)) {
                                                                                                                    // goto LABEL_484;
                                                                                                                }
                                                                                                                SetLongArrayRegion(v350, (int)v452, 1, v569.m256i_i64[0]);
                                                                                                                v567 = v581;
                                                                                                                v568 = v573;
                                                                                                                if (((int)v581) >= ((int)v573)) {
                                                                                                                    SY.i = v350;
                                                                                                                    v503 = new ConcurrentHashMap();
                                                                                                                    if (v503 != 0) {
                                                                                                                        if (v503 == 0) {
                                                                                                                            // goto LABEL_540;
                                                                                                                        }
                                                                                                                        super.<init>();
                                                                                                                        SY.j = v503;
                                                                                                                        v567 = 26627;
                                                                                                                        v569.m256i_i64[0] = 0x3F3F9DF73295874F;
                                                                                                                        v568 = SY.c ^ 0x3F3F8E856F50D9E7;
                                                                                                                        if (((int)(NativeSupport.raw(63623, v577))) == 0) {
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (lookup == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v509 = Object.lookup();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            // goto LABEL_4;
                                                                                                                            if (Class.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v511 = new Class[3];
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v511[0] = MethodHandles.Lookup.class;
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v511[1] = String.class;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v511[2] = MethodType.class;
                                                                                                                            if (MethodType.methodType == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v518 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.findStatic == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v509.findStatic();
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
                                                                                                                            v527 = new Class[2];
                                                                                                                            v527[0] = Integer.TYPE;
                                                                                                                            if (Long.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Long.TYPE == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v527[1] = Long.TYPE;
                                                                                                                            if (MethodType.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v534 = MethodType.methodType();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (Object.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v536 = new Object[3];
                                                                                                                            v536[0] = v509;
                                                                                                                            v536[1] = "g";
                                                                                                                            v536[2] = v534;
                                                                                                                            if (InternalUtil.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v577 = InternalUtil.invokeMethodHandle();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v577 = InternalUtil.spreadOf();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v542 = NewGlobalRef(v577);
                                                                                                                            v577 = sub_46EF4360ED20(a1, 63623, v542);
                                                                                                                        }
                                                                                                                        v544 = new Object[2];
                                                                                                                        v548 = Integer.valueOf();
                                                                                                                        v544[0] = v548;
                                                                                                                        v552 = Long.valueOf();
                                                                                                                        v544[1] = v552;
                                                                                                                        v556 = InternalUtil.invokeSpread();
                                                                                                                        v567 = v556.intValue();
                                                                                                                        SY.a = (int)v567;
                                                                                                                    }
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (((int)v583) == 255) {
                                                                                                                } else {
                                                                                                                    v459 = v583 + 1;
                                                                                                                }
                                                                                                            }
                                                                                                            v580 = v459;
                                                                                                            v581 = v573;
                                                                                                            v568 = v581;
                                                                                                            v583 = v581 + 8;
                                                                                                            v569.m256i_i32[0] = v581 + 8;
                                                                                                            if (String.class == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (self.substring == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v352 == 0) {
                                                                                                                // goto LABEL_540;
                                                                                                            }
                                                                                                            v567 = v352.substring(v568);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (((int)(NativeSupport.raw(63621, v597))) != 0) {
                                                                                                            } else {
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                __rdtsc();
                                                                                                                v465 = NativeSupport.newString(stack);
                                                                                                                if (self.intern == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v597 = v465.intern();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v467 = NewGlobalRef(v597);
                                                                                                                v464 = sub_46EF4360ED20(a1, 63621, v467);
                                                                                                            }
                                                                                                            if (self.getBytes == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            if (v567 == 0) {
                                                                                                                // goto LABEL_540;
                                                                                                            }
                                                                                                            v567 = v567.getBytes(v464);
                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                            v568 = v582;
                                                                                                            v569.m256i_i64[0] = v567;
                                                                                                            v569.m256i_i32[2] = 0;
                                                                                                            if (v567 == 0) {
                                                                                                                // goto LABEL_540;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[2] >= v567.length) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[2] < 0) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            v470 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                            v569.m256i_i32[0] = *(v470 + v569.m256i_i32[2]);
                                                                                                            ReleasePrimitiveArrayCritical(v567, v470, 2);
                                                                                                            v569.m256i_i64[0] = ((long)v569.m256i_u32[0]) << 56;
                                                                                                            v569.m256i_i64[1] = v567;
                                                                                                            v569.m256i_i32[4] = 1;
                                                                                                            if (v569.m256i_i32[4] >= v567.length) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            v472 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                            v569.m256i_i32[2] = *(v472 + v569.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v567, v472, 2);
                                                                                                            v569.m256i_i64[2] = 2;
                                                                                                            v569.m256i_i64[0] = ((long)v569.m256i_u8[8]) << 48;
                                                                                                            v569.m256i_i64[1] = v567;
                                                                                                            if (v569.m256i_i32[4] >= v567.length) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            v474 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                            v569.m256i_i32[2] = *(v474 + v569.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v567, v474, 2);
                                                                                                            v569.m256i_i64[2] = 3;
                                                                                                            v569.m256i_i64[0] = ((long)v569.m256i_u8[8]) << 40;
                                                                                                            v569.m256i_i64[1] = v567;
                                                                                                            if (v569.m256i_i32[4] >= v567.length) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            v476 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                            v569.m256i_i32[2] = *(v476 + v569.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v567, v476, 2);
                                                                                                            v569.m256i_i64[2] = 4;
                                                                                                            v569.m256i_i64[0] = ((long)v569.m256i_u8[8]) << 32;
                                                                                                            v569.m256i_i64[1] = v567;
                                                                                                            if (v569.m256i_i32[4] >= v567.length) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            v478 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                            v569.m256i_i32[2] = *(v478 + v569.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v567, v478, 2);
                                                                                                            v569.m256i_i64[2] = 5;
                                                                                                            v569.m256i_i64[0] = (int)(v569.m256i_i32[2] << 24);
                                                                                                            v569.m256i_i64[1] = v567;
                                                                                                            if (v569.m256i_i32[4] >= v567.length) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            v480 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                            v569.m256i_i32[2] = *(v480 + v569.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v567, v480, 2);
                                                                                                            v569.m256i_i64[2] = 6;
                                                                                                            v569.m256i_i64[0] = v569.m256i_u8[8] << 16;
                                                                                                            v569.m256i_i64[1] = v567;
                                                                                                            if (v569.m256i_i32[4] >= v567.length) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            if (v569.m256i_i32[4] < 0) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            v482 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                            v569.m256i_i32[2] = *(v482 + v569.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v567, v482, 2);
                                                                                                            v569.m256i_i64[2] = 7;
                                                                                                            v569.m256i_i64[0] = (int)(v569.m256i_i16[4] << 8);
                                                                                                            v569.m256i_i64[1] = v567;
                                                                                                            if ((v569.m256i_i32[4] >= v567.length) || (v569.m256i_i32[4] < 0)) {
                                                                                                                // goto LABEL_484;
                                                                                                            }
                                                                                                            v484 = GetPrimitiveArrayCritical(v567, 0);
                                                                                                            v569.m256i_i32[2] = *(v484 + v569.m256i_i32[4]);
                                                                                                            ReleasePrimitiveArrayCritical(v567, v484, 2);
                                                                                                            *v569.m256i_i8 = v569.m256i_u8[8] | ((int)v569.m256i_u64[0]);
                                                                                                            *(v569.m256i_u64[1]) = *v569.m256i_i8;
                                                                                                            v569.m256i_i64[0] = v569.m256i_i64[2];
                                                                                                            v569.m256i_i32[2] = 8;
                                                                                                            v569.m256i_i64[1] = new byte[8];
                                                                                                            v582 = v582 + 1;
                                                                                                            if (v569.m256i_i64[1] == 0) {
                                                                                                                // goto LABEL_4;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        // goto LABEL_484;
                                                                    }
                                                                }
                                                                // goto LABEL_540;
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_4;
                                            }
                                            v568 = v134 + v569.m256i_i64[1];
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v568 == 0) {
                                                // goto LABEL_540;
                                            }
                                            v567 = v568.charAt(v568);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v580) == 255) {
                                            } else {
                                                v172 = v580 + 1;
                                            }
                                        }
                                        v573 = v172;
                                        v179 = v350 + 1;
                                        v568 = v350 + 1;
                                        v180 = (int)(((int)(v568 >>> 32)) >>> 32);
                                        v569.m256i_i32[2] = v567;
                                        v180 = (v567 + v350) + 1;
                                        v569.m256i_i64[0] = v180;
                                        if (v568 == 0) {
                                            // goto LABEL_540;
                                        }
                                        v567 = v568.substring(v568);
                                        v139 = v582 + 1;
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
            // label LABEL_540:
            // label LABEL_541:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
