package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hj  (readable: AirStuck)
// module: Air Stuck
public class hj extends xC {

    private aZ U; // La/aZ;
    private static long a; // J
    private static long b; // J
    private static long c; // J
    private static Object[] d; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public hj() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a1535e0  ((La/Yr;)V)
    // lift confidence: high
    public void j(Yr arg0) {
        if (self != 0) {
            self.m(0);
        }
    }

    // native EA: 0x46ef3a1536c0  ((La/JV;)V)
    // lift confidence: low
    public void c(JV arg0) {
            long v9;
            long v11;
            long v12;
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
            long v52;
            long v53;
            long v55;
            long v62;
            long v64;
            long v68;
            long v73;
            long v74;
            long v78;
            long v80;
            long v86;
            long v88;
            long v90;
            long v97;
            long v102;
            long v108;
            long v111;
            long v113;
            long v119;
            long v121;
            long v123;
            long v130;
            long v135;
            long v140;
            long v144;
            long v146;
            long v152;
            long v155;
            long v157;
            long v162;
            long v163;
            long v167;
            long v168;
            long v171;
            long v173;
            long v180;
            long v185;
            long v194;
            long v196;
            long v202;
            long v207;
            long v209;
            long v210;
            long v214;
            long v216;
            long v219;

        v9 = hj.a ^ 0xCAE0257D33C;
        if (((int)(NativeSupport.raw(38744, v214))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_49;
            }
            if (lookup == 0) {
                // goto LABEL_49;
            }
            v52 = Object.lookup();
            // goto LABEL_49;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_130;
            }
            v55 = NativeSupport.raw(a1, 3, Class.class, 0);
            v11 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v11 = env;
            if (String.class == 0) {
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, v55, 1, String.class);
            v11 = env;
            if (MethodType.class == 0) {
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, v55, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_49;
            }
            v62 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_49;
            }
            // goto LABEL_49;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_49;
            }
            v64 = env;
            if (self.findStatic == 0) {
                // goto LABEL_177;
            }
            v207 = NativeSupport.raw(a1, "a");
            v52.findStatic();
            // goto LABEL_49;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_130;
            }
            v68 = NativeSupport.raw(a1, 3, Class.class, 0, v207, v62, MethodHandles.Lookup.class);
            v11 = env;
            if (Object.class == 0) {
                // goto LABEL_130;
            }
            NativeSupport.raw(a1, v68, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_49;
            }
            v73 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_182;
            }
            v74 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v68[1] = v74;
            v68[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_49;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_49;
            }
            v11 = env;
            if (Object.class == 0) {
                // goto LABEL_130;
            }
            v80 = NativeSupport.raw(a1, 3, Object.class, 0, v68);
            v80[0] = v52;
            v80[1] = "I";
            v80[2] = v78;
            if (InternalUtil.class == 0) {
                // goto LABEL_49;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_49;
            }
            v214 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_49;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_49;
            }
            v214 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_49;
            }
            v86 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 38744, v86);
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        v12 = NativeSupport.raw(a1, 3, Object.class, 0);
        v12[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_49;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        v19 = Long.valueOf();
        v12[2] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_49;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_49;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_49;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (((int)(NativeSupport.raw(38748, v214))) != 0) {
            // goto LABEL_17;
        }
        if (Object.class == 0) {
            // goto LABEL_49;
        }
        if (lookup == 0) {
            // goto LABEL_49;
        }
        v88 = Object.lookup();
        // goto LABEL_49;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v90 = NativeSupport.raw(a1, 3, Class.class, 0);
        v11 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v90, 0, MethodHandles.Lookup.class);
        v11 = env;
        if (String.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v90, 1, String.class);
        v11 = env;
        if (MethodType.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v90, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_49;
        }
        v97 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        // goto LABEL_49;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_49;
        }
        v64 = env;
        if (self.findStatic == 0) {
            // goto LABEL_177;
        }
        v209 = NativeSupport.raw(a1, "a");
        v219 = v88.findStatic();
        // goto LABEL_49;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v102 = NativeSupport.raw(a1, 2, Class.class, 0, v209, v97, MethodHandles.Lookup.class, v214);
        if (Long.class == 0) {
            // label LABEL_49:
            v53 = NativeSupport.exceptionOccurred();
            // goto LABEL_131;
        }
        v73 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_182;
        }
        v108 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v102[0] = v108;
        v102[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_49;
        }
        v111 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        v113 = NativeSupport.raw(a1, 3, Object.class, 0, v102);
        v113[0] = v88;
        v113[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
        v113[2] = v111;
        if (InternalUtil.class == 0) {
            // goto LABEL_49;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_49;
        }
        v214 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_49;
        }
        v214 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        v119 = NewGlobalRef(v214);
        v214 = sub_46EF4360ED20(a1, 38748, v119);
        // label LABEL_17:
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        v25 = NativeSupport.raw(a1, 2, Object.class, 0, v12);
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_49;
        }
        v31 = Long.valueOf();
        v25[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        v32 = Long.valueOf();
        v25[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_49;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_49;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_49;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (((int)(NativeSupport.raw(38751, v214))) != 0) {
            // goto LABEL_29;
        }
        if (Object.class == 0) {
            // goto LABEL_49;
        }
        if (lookup == 0) {
            // goto LABEL_49;
        }
        v121 = Object.lookup();
        // goto LABEL_49;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v123 = NativeSupport.raw(a1, 3, Class.class, 0);
        v11 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v123, 0, MethodHandles.Lookup.class);
        v11 = env;
        if (String.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v123, 1, String.class);
        v11 = env;
        if (MethodType.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v123, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_49;
        }
        v130 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        // goto LABEL_49;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_49;
        }
        v64 = env;
        if (self.findStatic == 0) {
            // label LABEL_177:
            v53 = NativeSupport.raw(a1);
            // goto LABEL_131;
        }
        v210 = NativeSupport.raw(a1, "a");
        v121.findStatic();
        // goto LABEL_49;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_130;
        }
        v135 = NativeSupport.raw(a1, 3, Class.class, 0, v210, v130, MethodHandles.Lookup.class);
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        NativeSupport.raw(a1, v135, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        v73 = env;
        v140 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v135[1] = v140;
        v135[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_49;
        }
        v144 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_130;
        }
        v146 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
        v146[0] = v121;
        v146[1] = "I";
        v146[2] = v144;
        if (InternalUtil.class == 0) {
            // goto LABEL_49;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_49;
        }
        v214 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_49;
        }
        v214 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        v152 = NewGlobalRef(v214);
        v214 = sub_46EF4360ED20(a1, 38751, v152);
        // label LABEL_29:
        v11 = env;
        v38 = NativeSupport.raw(a1, 3, Object.class, 0, v25);
        v38[0] = v36;
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        if (Long.class == 0) {
            // goto LABEL_49;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_49;
        }
        v44 = Long.valueOf();
        v38[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        v45 = Long.valueOf();
        v38[2] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_49;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_49;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_49;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_49;
        }
        if (v23 != v49) {
            return;
        }
        v216 = 0;
        if (hj.class == 0) {
            // goto LABEL_49;
        }
        if (self.m == 0) {
            // goto LABEL_49;
        }
        self.m(v216);
        return;
        // goto LABEL_49;
        v73 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_49;
        // goto LABEL_182;
        // label LABEL_130:
        v53 = NativeSupport.raw(a1);
        // goto LABEL_131;
        // label LABEL_182:
        v53 = NativeSupport.raw(a1);
        // label LABEL_131:
        v155 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_146;
        }
        if ((NativeSupport.raw(a1, v53, Pl.class)) == 0) {
            // label LABEL_146:
            v168 = env;
            // goto LABEL_147;
        }
        if (((int)(NativeSupport.raw(38754, v214))) == 0) {
            v171 = Object.lookup();
            return;
            v173 = new Class[3];
            v173[0] = MethodHandles.Lookup.class;
            v173[1] = String.class;
            v173[2] = MethodType.class;
            v180 = MethodType.methodType();
            return;
            v171.findStatic();
            return;
            v185 = new Class[3];
            v185[0] = Object.class;
            v185[1] = Long.TYPE;
            v185[2] = Long.TYPE;
            v194 = MethodType.methodType();
            v196 = new Object[3];
            v196[0] = v171;
            v196[1] = "\u00f4";
            v196[2] = v194;
            v214 = InternalUtil.invokeMethodHandle();
            v214 = InternalUtil.spreadOf();
            v202 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 38754, v202);
        }
        v157 = new Object[3];
        v157[0] = v53;
        v162 = Long.valueOf();
        v157[1] = v162;
        v163 = Long.valueOf();
        v157[2] = v163;
        v167 = InternalUtil.invokeSpread();
        if (v167 != 0) {
            v168 = env;
            // label LABEL_147:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef3a155c40  ((La/YE;)V)
    // lift confidence: low
    public void b(YE arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v32;
            long v34;
            long v35;
            long v39;
            long v42;
            long v47;
            long v48;
            long v52;
            long v60;
            long v62;
            long v69;
            long v77;
            long v86;
            long v88;
            long v94;
            long v96;
            long v101;
            long v102;
            long v107;
            long v111;
            long v116;
            long v117;
            long v122;
            long v124;
            long v131;
            long v136;
            long v142;
            long v145;
            long v147;
            long v153;
            long v155;
            long v156;
            long v158;
            long v162;
            long v163;
            long v167;
            long v171;
            long v172;
            long v173;
            long v175;
            long v178;
            byte v180;
            long v184;
            long v185;
            long v191;
            long v192;
            long v196;
            long v198;
            long v199;
            long v201;
            long v202;
            long v209;
            long v211;
            long v217;
            long v219;
            long v225;
            long v229;
            long v231;
            long v237;
            long v239;
            long v242;
            long v246;
            long v248;
            long v254;
            long v255;
            long v260;
            long v262;
            long v265;
            long v266;
            long v268;
            long v270;
            long v275;
            long v276;
            long v280;
            long v282;
            long v284;
            long v291;
            long v296;
            long v305;
            long v307;
            long v313;
            long v315;
            long v317;
            long v324;
            long v332;
            long v335;
            long v341;
            long v346;
            long v348;
            long v354;
            long v357;
            long v359;
            long v361;
            long v368;
            long v374;
            long v380;
            long v383;
            long v385;
            long v389;
            long v391;
            long v397;
            long v401;
            long v403;
            long v410;
            long v418;
            long v431;
            long v433;
            long v439;
            long v445;
            long v455;
            long v456;
            long v457;
            long v460;

        v9 = hj.a ^ 0x76B4894A609;
        if (((int)(NativeSupport.raw(38758, v455))) == 0) {
            v122 = Object.lookup();
            return;
            v124 = new Class[3];
            v124[0] = MethodHandles.Lookup.class;
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v131 = MethodType.methodType();
            v460 = v122.findStatic();
            return;
            v136 = new Class[2];
            v142 = GetStaticObjectField(Long.class);
            v136[0] = v142;
            v136[1] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v122;
            v147[1] = "\u00f4";
            v147[2] = v145;
            v455 = InternalUtil.invokeMethodHandle();
            v455 = InternalUtil.spreadOf();
            v153 = NewGlobalRef(v455);
            v455 = sub_46EF4360ED20(a1, 38758, v153);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 == 0) {
            if (((int)(NativeSupport.raw(38760, v455))) != 0) {
                // label LABEL_136:
                v155 = env;
                if (Object.class == 0) {
                    v173 = NativeSupport.raw(a1);
                    v178 = env;
                    if ((NativeSupport.raw(a1, v173, Pl.class)) == 0) {
                        if ((v173 instanceof Pl) == 0) {
                            // goto LABEL_166;
                        }
                        // goto LABEL_241;
                    }
                    // label LABEL_169:
                    if (((int)(NativeSupport.raw(38764, v455))) != 0) {
                        // goto LABEL_170;
                    }
                    // label LABEL_186:
                    v199 = NativeSupport.exceptionOccurred();
                    // label LABEL_238:
                    v268 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_166;
                    }
                    v180 = NativeSupport.raw(a1, v199, Pl.class);
                    // label LABEL_240:
                    if (v180 == 0) {
                        // goto LABEL_166;
                    }
                    // label LABEL_241:
                    // label LABEL_242:
                    if (((int)(NativeSupport.raw(38767, v455))) == 0) {
                        v282 = Object.lookup();
                        return;
                        v284 = new Class[3];
                        v284[0] = MethodHandles.Lookup.class;
                        v284[1] = String.class;
                        v284[2] = MethodType.class;
                        v291 = MethodType.methodType();
                        return;
                        v282.findStatic();
                        return;
                        v296 = new Class[3];
                        v296[0] = Object.class;
                        v296[1] = Long.TYPE;
                        v296[2] = Long.TYPE;
                        v305 = MethodType.methodType();
                        v307 = new Object[3];
                        v307[0] = v282;
                        v307[1] = "\u00f4";
                        v307[2] = v305;
                        v455 = InternalUtil.invokeMethodHandle();
                        v455 = InternalUtil.spreadOf();
                        v313 = NewGlobalRef(v455);
                        v455 = sub_46EF4360ED20(a1, 38767, v313);
                    }
                    v270 = new Object[3];
                    v270[0] = v199;
                    v275 = Long.valueOf();
                    v270[1] = v275;
                    v276 = Long.valueOf();
                    v270[2] = v276;
                    v280 = InternalUtil.invokeSpread();
                    if (v280 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_313;
                    v184 = env;
                    if (Class.class == 0) {
                        // goto LABEL_237;
                    }
                    v239 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v184 = env;
                    // label LABEL_237:
                    v199 = NativeSupport.raw(a1);
                    // goto LABEL_238;
                    NativeSupport.raw(a1, v239, 2, v242);
                    if (methodType == 0) {
                        // goto LABEL_186;
                    }
                    v246 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_186;
                    }
                    // goto LABEL_186;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_186;
                    }
                    v248 = env;
                    if (self.findStatic == 0) {
                        v199 = NativeSupport.raw(a1);
                        // goto LABEL_238;
                    }
                    v445 = NativeSupport.raw(a1, "a");
                    v198.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_186;
                    }
                    v254 = env;
                    v255 = NativeSupport.raw(a1, 3, Class.class, 0, v445, v246, MethodHandles.Lookup.class);
                    v254 = env;
                    NativeSupport.raw(a1, v255, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_236;
                    }
                    v260 = env;
                    if (Long.TYPE == 0) {
                        v266 = NativeSupport.raw(a1);
                        // goto LABEL_356;
                    }
                    v262 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v255[1] = v262;
                    v255[2] = Long.TYPE;
                    // label LABEL_236:
                    // label LABEL_356:
                    if ((v266 instanceof Pl) == 0) {
                        Throw(v266);
                        return;
                    }
                    // goto LABEL_242;
                    v254 = env;
                    v391 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
                    v391[0] = v198;
                    v391[1] = "\u00f4";
                    v391[2] = v265;
                    v455 = InternalUtil.invokeMethodHandle();
                    v455 = InternalUtil.spreadOf();
                    v397 = NewGlobalRef(v455);
                    v455 = sub_46EF4360ED20(a1, 38764, v397);
                    // label LABEL_170:
                    v184 = env;
                    v185 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v185[0] = v266;
                    v191 = Long.valueOf();
                    v185[1] = v191;
                    v192 = Long.valueOf();
                    v185[2] = v192;
                    v196 = InternalUtil.invokeSpread();
                    if (v196 != 0) {
                        Throw();
                    } else {
                        v357 = env;
                        if (NullPointerException.class == 0) {
                            v199 = NativeSupport.raw(a1);
                            // goto LABEL_238;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_186;
                    // goto LABEL_237;
                    // goto LABEL_236;
                    v266 = NativeSupport.raw(a1);
                    // goto LABEL_356;
                    v173 = NativeSupport.exceptionOccurred();
                    // goto LABEL_188;
                    // label LABEL_187:
                    NativeSupport.raw(a1);
                    // label LABEL_188:
                    // goto LABEL_166;
                }
                v156 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                v156[0] = v196;
                // label LABEL_162:
                v173 = NativeSupport.exceptionOccurred();
                v178 = env;
                if ((NativeSupport.raw(a1, v173, Pl.class)) == 0) {
                    v180 = v173 instanceof Pl;
                    // goto LABEL_240;
                }
                // goto LABEL_169;
                // goto LABEL_187;
                v162 = v158.method();
                v156[1] = v162;
                v163 = InternalUtil.class.method();
                v156[2] = v163;
                if (InternalUtil.class == 0) {
                    // goto LABEL_162;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_162;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_162;
                }
                v167 = InternalUtil.invokeSpread();
                v456 = (int)(v167.booleanValue());
                if (((int)v456) == 0) {
                    return;
                }
                // goto LABEL_17;
                // goto LABEL_151;
                // goto LABEL_157;
                // goto LABEL_162;
                // label LABEL_157:
                v172 = NativeSupport.exceptionOccurred();
                // label LABEL_158:
                v175 = env;
                if ((NativeSupport.raw(a1, v172, Pl.class)) == 0) {
                    if ((v172 instanceof Pl) == 0) {
                        // goto LABEL_166;
                    }
                    // goto LABEL_241;
                }
                // goto LABEL_169;
            }
            if (Object.class == 0) {
                // goto LABEL_157;
            }
            if (lookup == 0) {
                // goto LABEL_157;
            }
            v171 = Object.lookup();
            // goto LABEL_157;
            v201 = env;
            v202 = NativeSupport.raw(a1, 3, Class.class, 0);
            v201 = env;
            NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
            v201 = env;
            NativeSupport.raw(a1, v202, 1, String.class);
            v201 = env;
            NativeSupport.raw(a1, v202, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_157;
            }
            v209 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            // goto LABEL_157;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_157;
            }
            v211 = env;
            if (self.findStatic == 0) {
                v172 = NativeSupport.raw(a1);
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, "a");
            v171.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if (Boolean.class == 0) {
                // goto LABEL_157;
            }
            v217 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_318;
            }
            v460 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v201 = env;
            if (Class.class == 0) {
                // goto LABEL_217;
            }
            v219 = NativeSupport.raw(a1, 3, Class.class, 0);
            v201 = env;
            if (Object.class == 0) {
                // goto LABEL_217;
            }
            NativeSupport.raw(a1, v219, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_157;
            }
            v217 = env;
            if (Long.TYPE == 0) {
                // label LABEL_318:
                v172 = NativeSupport.raw(a1);
                // goto LABEL_158;
            }
            v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v219[1] = v225;
            v219[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_157;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            v201 = env;
            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v219, v209);
            v231[0] = v171;
            v231[1] = "I";
            v231[2] = v229;
            if (InternalUtil.class == 0) {
                // goto LABEL_157;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_157;
            }
            v455 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_157;
            }
            v455 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_157;
            }
            v237 = NewGlobalRef(v455);
            v455 = sub_46EF4360ED20(a1, 38760, v237);
            // goto LABEL_136;
            // label LABEL_217:
            v172 = NativeSupport.raw(a1);
            // goto LABEL_158;
        }
        if (self == 0) {
            // label LABEL_151:
        }
        // label LABEL_17:
        if (((int)(NativeSupport.raw(38769, v455))) == 0) {
            v315 = Object.lookup();
            return;
            v317 = new Class[3];
            v317[0] = MethodHandles.Lookup.class;
            v317[1] = String.class;
            v317[2] = MethodType.class;
            v324 = MethodType.methodType();
            v315.findStatic();
            v332 = new Class[4];
            v335 = env;
            NativeSupport.raw(a1, v332, 0, Object.class);
            v341 = GetStaticObjectField(Long.class);
            v332[1] = v341;
            v332[2] = Long.TYPE;
            v332[3] = Long.TYPE;
            v346 = MethodType.methodType();
            v348 = new Object[3];
            v348[0] = v315;
            v348[1] = "I";
            v348[2] = v346;
            v455 = InternalUtil.invokeMethodHandle();
            v455 = InternalUtil.spreadOf();
            v354 = NewGlobalRef(v455);
            v455 = sub_46EF4360ED20(a1, 38769, v354);
        }
        v27 = new Object[4];
        v27[0] = self.U;
        v32 = Long.valueOf();
        v27[1] = v32;
        v34 = Long.valueOf();
        v27[2] = v34;
        v35 = Long.valueOf();
        v27[3] = v35;
        v39 = InternalUtil.invokeSpread();
        v456 = (int)(v39.booleanValue());
        if (((int)v456) != 0) {
            if (((int)(NativeSupport.raw(38770, v455))) == 0) {
                v359 = Object.lookup();
                return;
                v361 = new Class[3];
                v361[0] = MethodHandles.Lookup.class;
                v361[1] = String.class;
                v361[2] = MethodType.class;
                v368 = MethodType.methodType();
                v460 = v359.findStatic();
                return;
                v374 = new Class[2];
                v380 = GetStaticObjectField(Long.class);
                v374[0] = v380;
                v374[1] = Long.TYPE;
                v383 = MethodType.methodType();
                v385 = new Object[3];
                v385[0] = v359;
                v385[1] = "\u00f4";
                v385[2] = v383;
                v455 = InternalUtil.invokeMethodHandle();
                v455 = InternalUtil.spreadOf();
                v389 = NewGlobalRef(v455);
                v455 = sub_46EF4360ED20(a1, 38770, v389);
            }
            v42 = new Object[2];
            v47 = Long.valueOf();
            v42[0] = v47;
            v48 = Long.valueOf();
            v42[1] = v48;
            v52 = InternalUtil.invokeSpread();
            if (v52 != 0) {
                v456 = v52.y();
                F7.A(self);
                if (self == 0) {
                }
                if (((int)(NativeSupport.raw(38779, v455))) == 0) {
                    v60 = Object.lookup();
                    return;
                    v62 = new Class[3];
                    v62[0] = MethodHandles.Lookup.class;
                    v62[1] = String.class;
                    v62[2] = MethodType.class;
                    v69 = MethodType.methodType();
                    return;
                    v460 = v60.findStatic();
                    v77 = new Class[3];
                    v77[0] = Object.class;
                    v77[1] = Long.TYPE;
                    v77[2] = Long.TYPE;
                    v86 = MethodType.methodType();
                    v88 = new Object[3];
                    v88[0] = v60;
                    v88[1] = "I";
                    v88[2] = v86;
                    v455 = InternalUtil.invokeMethodHandle();
                    v455 = InternalUtil.spreadOf();
                    v94 = NewGlobalRef(v455);
                    v455 = sub_46EF4360ED20(a1, 38779, v94);
                }
                v96 = new Object[3];
                v96[0] = self.U;
                v101 = Long.valueOf();
                v96[1] = v101;
                v102 = Long.valueOf();
                v96[2] = v102;
                InternalUtil.invokeSpread();
                // goto LABEL_96;
            }
            // label LABEL_313:
            return;
        }
        // label LABEL_96:
        v457 = 1;
        if (((int)(NativeSupport.raw(38781, v455))) == 0) {
            v401 = Object.lookup();
            return;
            v403 = new Class[3];
            v403[0] = MethodHandles.Lookup.class;
            v403[1] = String.class;
            v403[2] = MethodType.class;
            v410 = MethodType.methodType();
            return;
            v401.findStatic();
            v418 = new Class[4];
            v418[0] = Object.class;
            v418[1] = Boolean.TYPE;
            v418[2] = Long.TYPE;
            v418[3] = Long.TYPE;
            v431 = MethodType.methodType();
            v433 = new Object[3];
            v433[0] = v401;
            v433[1] = "I";
            v433[2] = v431;
            v455 = InternalUtil.invokeMethodHandle();
            v455 = InternalUtil.spreadOf();
            v439 = NewGlobalRef(v455);
            v455 = sub_46EF4360ED20(a1, 38781, v439);
        }
        v107 = new Object[4];
        v107[0] = arg0;
        v111 = Boolean.valueOf();
        v107[1] = v111;
        v116 = Long.valueOf();
        v107[2] = v116;
        v117 = Long.valueOf();
        v107[3] = v117;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a15ab70  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a15ab80  ((JJ)I)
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
        if (hj.class == 0) {
            // goto LABEL_138;
        }
        if (hj.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hj.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hj.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hj.f[0] != 0) {
            // goto LABEL_7;
        }
        if (hj.class == 0) {
            // goto LABEL_138;
        }
        if (hj.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hj.d == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hj.d.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hj.d[0] != 0) && ((hj.d[0] instanceof String) != 0)) {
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
                    v62 = ((-17) + ((v5 >> 35) & 0x7F)) + ((((-17) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hj.d[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hj.d[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hj.d[0].toCharArray();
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
                        if (hj.class == 0) {
                            break;
                        }
                        if (hj.f == 0) {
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
                        if (hj.f == 0) {
                            // goto LABEL_135;
                        }
                        hj.f[(int)v6] = v50;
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

    // native EA: 0x46ef3a15bba0  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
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
            long v76;
            long v78;
            long v80;
            long v82;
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
            long v141;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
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
            Object[] v168 = new Object[29];
            Object[] v181 = new Object[3];
            Object[] v183 = new Object[3];
            Object[] v185 = new Object[4];
            Object[] v187 = new Object[5];
            Object[] v190 = new Object[5];
            Object[] v193 = new Object[5];
            Object[] v202 = new Object[8];
            Object[] v205 = new Object[8];
            Object[] v208 = new Object[4];
            Object[] v209 = new Object[8];
            Object[] v211 = new Object[6];
            Object[] v212 = new Object[6];
            Object[] v213 = new Object[6];
            Object[] v214 = new Object[11];

        if (((int)(NativeSupport.raw(38810, v167))) != 0) {
            if (hj.d == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0xF0012005B007E);
            v167 = v38.intern();
            v40 = NewGlobalRef(v167);
            v167 = sub_46EF4360ED20(env, 38810, v40);
            if (hj.d == 0) {
                // goto LABEL_65;
            }
        }
        hj.d[0] = v167;
        if (((int)(NativeSupport.raw(38812, v166))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x12006C005C0059);
            v166 = v42.intern();
            v44 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(env, 38812, v44);
        }
        hj.d[1] = v166;
        if (((int)(NativeSupport.raw(38816, v165))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x72001A00110057);
            v165 = v45.intern();
            v47 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(env, 38816, v47);
        }
        hj.d[2] = v165;
        hj.d[3] = Long.TYPE;
        if (((int)(NativeSupport.raw(38817, v164))) != 0) {
            if (hj.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v164 = v48.intern();
            v50 = NewGlobalRef(v164);
            v164 = sub_46EF4360ED20(env, 38817, v50);
            if (hj.f == 0) {
                // goto LABEL_65;
            }
        }
        hj.f[3] = v164;
        hj.d[4] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(38818, v163))) != 0) {
            if (hj.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v163 = v51.intern();
            v53 = NewGlobalRef(v163);
            v163 = sub_46EF4360ED20(env, 38818, v53);
            if (hj.f == 0) {
                // goto LABEL_65;
            }
        }
        hj.f[4] = v163;
        if (((int)(NativeSupport.raw(38820, v162))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x10005C007B0000);
            v162 = v54.intern();
            v56 = NewGlobalRef(v162);
            v162 = sub_46EF4360ED20(env, 38820, v56);
        }
        hj.d[5] = v162;
        hj.d[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(38821, v161))) != 0) {
            if (hj.f != 0) {
                // goto LABEL_46;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v161 = v57.intern();
            v59 = NewGlobalRef(v161);
            v161 = sub_46EF4360ED20(env, 38821, v59);
            if (hj.f != 0) {
                // label LABEL_46:
                hj.f[6] = v161;
                if (((int)(NativeSupport.raw(38822, v160))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x50004100230040);
                    v160 = v60.intern();
                    v62 = NewGlobalRef(v160);
                    v160 = sub_46EF4360ED20(env, 38822, v62);
                }
                hj.d[7] = v160;
                if (((int)(NativeSupport.raw(38823, v159))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v159 = v63.intern();
                    v65 = NewGlobalRef(v159);
                    v159 = sub_46EF4360ED20(env, 38823, v65);
                }
                hj.d[8] = v159;
                if (((int)(NativeSupport.raw(38825, v158))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x6800220008003C);
                    v158 = v66.intern();
                    v68 = NewGlobalRef(v158);
                    v158 = sub_46EF4360ED20(env, 38825, v68);
                }
                hj.d[9] = v158;
                if (((int)(NativeSupport.raw(38826, v157))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&0x14006E00550044);
                    v157 = v69.intern();
                    v71 = NewGlobalRef(v157);
                    v157 = sub_46EF4360ED20(env, 38826, v71);
                }
                hj.d[10] = v157;
                if (((int)(NativeSupport.raw(38827, v156))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&0x640039005F000A);
                    v156 = v72.intern();
                    v74 = NewGlobalRef(v156);
                    v156 = sub_46EF4360ED20(env, 38827, v74);
                }
                hj.d[11] = v156;
                if (((int)(NativeSupport.raw(38829, v155))) != 0) {
                } else {
                    __rdtsc();
                    v76 = NativeSupport.newString(&0x900530005005A);
                    v155 = v76.intern();
                    v78 = NewGlobalRef(v155);
                    v155 = sub_46EF4360ED20(env, 38829, v78);
                }
                hj.d[12] = v155;
                if (((int)(NativeSupport.raw(38830, v154))) != 0) {
                } else {
                    __rdtsc();
                    v80 = NativeSupport.newString(&0xE004C003D0032);
                    v154 = v80.intern();
                    v82 = NewGlobalRef(v154);
                    v154 = sub_46EF4360ED20(env, 38830, v82);
                }
                hj.d[13] = v154;
                if (((int)(NativeSupport.raw(38831, v153))) != 0) {
                } else {
                    __rdtsc();
                    v84 = NativeSupport.newString(&0x5B005A00090043);
                    v153 = v84.intern();
                    v86 = NewGlobalRef(v153);
                    v153 = sub_46EF4360ED20(env, 38831, v86);
                }
                hj.d[14] = v153;
                if (((int)(NativeSupport.raw(38833, v152))) != 0) {
                } else {
                    __rdtsc();
                    v88 = NativeSupport.newString(&0x5100010057004B);
                    v152 = v88.intern();
                    v90 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(env, 38833, v90);
                }
                hj.d[15] = v152;
                if (((int)(NativeSupport.raw(38834, v151))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v151 = v92.intern();
                    v94 = NewGlobalRef(v151);
                    v151 = sub_46EF4360ED20(env, 38834, v94);
                }
                hj.d[16] = v151;
                if (((int)(NativeSupport.raw(38836, v150))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v150 = v96.intern();
                    v98 = NewGlobalRef(v150);
                    v150 = sub_46EF4360ED20(env, 38836, v98);
                }
                hj.d[17] = v150;
                if (((int)(NativeSupport.raw(38838, v149))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v100 = NativeSupport.newString(stack);
                    v149 = v100.intern();
                    v102 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 38838, v102);
                }
                hj.d[18] = v149;
                if (((int)(NativeSupport.raw(38841, v148))) != 0) {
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
                    v104 = NativeSupport.newString(stack);
                    v148 = v104.intern();
                    v106 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 38841, v106);
                }
                hj.d[19] = v148;
                if (((int)(NativeSupport.raw(38843, v147))) != 0) {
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
                    v108 = NativeSupport.newString(stack);
                    v147 = v108.intern();
                    v110 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 38843, v110);
                }
                hj.d[20] = v147;
                if (((int)(NativeSupport.raw(38847, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v112 = NativeSupport.newString(stack);
                    v146 = v112.intern();
                    v114 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 38847, v114);
                }
                hj.d[21] = v146;
                if (((int)(NativeSupport.raw(38849, v145))) != 0) {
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
                    v145 = v116.intern();
                    v118 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 38849, v118);
                }
                hj.d[22] = v145;
                if (((int)(NativeSupport.raw(38850, v144))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v120 = NativeSupport.newString(stack);
                    v144 = v120.intern();
                    v122 = NewGlobalRef(v144);
                    v144 = sub_46EF4360ED20(env, 38850, v122);
                }
                hj.d[23] = v144;
                if (((int)(NativeSupport.raw(38852, v143))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v124 = NativeSupport.newString(stack);
                    v143 = v124.intern();
                    v126 = NewGlobalRef(v143);
                    v143 = sub_46EF4360ED20(env, 38852, v126);
                }
                hj.d[24] = v143;
                if (((int)(NativeSupport.raw(38854, v142))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v128 = NativeSupport.newString(stack);
                    v142 = v128.intern();
                    v130 = NewGlobalRef(v142);
                    v142 = sub_46EF4360ED20(env, 38854, v130);
                }
                hj.d[25] = v142;
                if (((int)(NativeSupport.raw(38856, v141))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v132 = NativeSupport.newString(stack);
                    v141 = v132.intern();
                    v134 = NewGlobalRef(v141);
                    v141 = sub_46EF4360ED20(env, 38856, v134);
                }
                hj.d[26] = v141;
                if (((int)(NativeSupport.raw(38859, v140))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v136 = NativeSupport.newString(&0x13005E00540060);
                    v140 = v136.intern();
                    v138 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 38859, v138);
                }
                hj.d[27] = v140;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3a15e930  ((JJ)Ljava/lang/Class;)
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

        v53 = hj.a(arg0);
        v54 = v53;
        if (hj.d == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hj.d.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hj.d[0] == 0) || (v15 = hj.d[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hj.d[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hj.class == 0) {
            // goto LABEL_41;
        }
        if (hj.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hj.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hj.class, hj.f);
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
        if (hj.class == 0) {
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
        if (hj.class == 0) {
            // goto LABEL_41;
        }
        if (hj.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hj.class, hj.d);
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

    // native EA: 0x46ef3a15f110  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a15f590  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hj.class == 0) {
            // goto LABEL_4;
        }
        if (hj.a == 0) {
            // goto LABEL_4;
        }
        v30 = hj.a(arg0);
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
                if (hj.class == 0) {
                    // goto LABEL_4;
                }
                if (hj.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hj.b(v30);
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

    // native EA: 0x46ef3a15f970  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hj.class == 0) {
            // goto LABEL_4;
        }
        if (hj.a == 0) {
            // goto LABEL_4;
        }
        v150 = hj.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hj.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hj.d == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hj.d.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hj.d[0] != 0) {
            v16 = hj.d[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hj.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hj.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hj.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hj.f[0] != 0) {
                        v150 = hj.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hj.f[0] != 0) {
                            v150 = hj.f[0].substring(v151);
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
                            if (hj.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hj.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hj.b(v150);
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
                            if (hj.f[0] != 0) {
                                v150 = hj.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hj.f[0] != 0) {
                                    v150 = hj.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hj.f[0] != 0) {
                                        v150 = hj.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hj.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hj.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hj.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hj.d == 0) {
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
                                                if (hj.d == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hj.d[(int)v151] = v124;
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
                                                        if (hj.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hj.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hj.b(v150);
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
                                            if (hj.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hj.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(38842, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 38842, v94);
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
                                                if (((int)(NativeSupport.raw(38845, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 38845, v148);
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
                                            if (hj.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hj.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hj.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hj.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hj.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hj.b(&0x4105A78377A8D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hj.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hj.class == 0) {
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
        v108 = hj.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hj.d[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hj.d[0].getKey();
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

    // native EA: 0x46ef3a161980  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a162100  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hj.class == 0) {
            // goto LABEL_4;
        }
        if (hj.a == 0) {
            // goto LABEL_4;
        }
        v37 = hj.a(arg0);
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
                if (hj.class == 0) {
                    // goto LABEL_4;
                }
                if (hj.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hj.b(v37);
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

    // native EA: 0x46ef3a162560  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hj.class == 0) {
            // goto LABEL_4;
        }
        if (hj.a == 0) {
            // goto LABEL_4;
        }
        v315 = hj.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hj.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hj.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hj.d.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hj.d[0] == 0) || (v16 = hj.d[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hj.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hj.d[0] != 0) {
                v315 = hj.d[0].getKey();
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
        if (hj.class == 0) {
            // goto LABEL_4;
        }
        if (hj.b == 0) {
            // goto LABEL_4;
        }
        v315 = hj.b(v315);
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
                if (hj.class == 0) {
                    // goto LABEL_4;
                }
                if (hj.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hj.b(v315);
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
        if (hj.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hj.a == 0) {
                // goto LABEL_4;
            }
            v315 = hj.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(38862, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 38862, v105);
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
                v315 = hj.b(&0x4105A78377A8D);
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
                            if (hj.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hj.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hj.b(v315);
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
                        if (hj.d == 0) {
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
                        if (hj.d == 0) {
                            // goto LABEL_289;
                        }
                        hj.d[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(38865, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 38865, v172);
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
                        if (((int)(NativeSupport.raw(38867, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 38867, v197);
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
                        if (hj.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hj.d[0].getName();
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
                        if (hj.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hj.d[0].getName();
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
                                if (((int)(NativeSupport.raw(38868, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 38868, v223);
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
                        if (hj.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hj.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hj.b(&0x4105A78377A8D);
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
            if (hj.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.d == 0) {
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
        if (Class.d == 0) {
            // goto LABEL_289;
        }
        Class.d[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a165a80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 209) {
            if ((((int)v138) != 109) && (((int)v138) != 121)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 230) || (((int)v138) == 210)) {
            // label LABEL_11:
            if (hj.class == 0) {
                // goto LABEL_22;
            }
            if (hj.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (hj.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, hj.class, hj.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (hj.d == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, hj.class, hj.d);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (hj.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, hj.class, hj.a, arg4);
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
                        case 109:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 121:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 230:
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
        if (hj.class == 0) {
            // goto LABEL_22;
        }
        if (hj.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, hj.class, hj.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (hj.d == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, hj.class, hj.d);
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
        if (hj.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, hj.class, hj.a, arg4);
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
                                if (v138 == 244) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 73) {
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
        if (((int)(NativeSupport.raw(38871, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 38871, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(38872, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 38872, v110);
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
        if (((int)(NativeSupport.raw(38874, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 38874, v113);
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

    // native EA: 0x46ef3a1678d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hj.a(arg0);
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

    // native EA: 0x46ef3a167f80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hj.class == 0) {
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
        if (hj.class == 0) {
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
        if (((int)(NativeSupport.raw(38875, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 38875, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(38876, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 38876, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(38878, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 38878, v79);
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
            super.<init>(v86, hj.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a169130  (()V)
    // lift confidence: low
    private static void _8844098cedff58f300ce67ad23330c3d() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            long v59;
            long v65;
            long v73;
            long v76;
            long v79;
            long v82;
            long v88;
            int v89;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            long v110;
            long v111;
            long v113;
            long v117;
            long v118;
            long v119;
            long v121;
            long v125;
            long v128;
            long v132;
            long v141;
            long v147;
            long v155;
            long v158;
            long v161;
            long v164;
            long v170;
            int v171;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v196;
            byte v204;
            byte v205;
            byte v206;
            byte v214;
            byte v215;
            byte v216;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v240;
            int v241;
            long v243;
            int v244;
            Object[] v245 = new Object[4];
            Object[] v247 = new Object[4];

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
            // goto LABEL_214;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.kA == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hj.class == 0) {
            // goto LABEL_4;
        }
        if (hj.a == 0) {
            // goto LABEL_4;
        }
        hj.a = odd.kA(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (hj.d == 0) {
            // goto LABEL_4;
        }
        hj.d = new Object[(int)28];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (hj.f == 0) {
            // goto LABEL_4;
        }
        hj.f = new String[(int)28];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hj.a == 0) {
            // goto LABEL_4;
        }
        hj.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hj.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = hj.a ^ 0x47EE4C1F38F0;
        if (((int)(NativeSupport.raw(38882, v224))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v224 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v224);
            v24 = sub_46EF4360ED20(env, 38882, v44);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(38883, v223))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v223 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v223);
            v29 = sub_46EF4360ED20(env, 38883, v47);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(hj.a);
            v196 = (int)(((int)(v35 >>> 32)) >>> 32);
            v226 = (byte)v35;
            v196 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_217:
                // label LABEL_215:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v196);
            while (1) {
                v196 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_217;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v196);
                if (0 >= 0xFF) {
                    v243 = Cipher.getInstance(v24);
                    v244 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v244;
                } else {
                    v49 = 0 + 1;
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
                    v59 = new IvParameterSpec();
                    if (v59 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v59 == 0) {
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
                    if (v243 == 0) {
                        break;
                    }
                    v243.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v59);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v65 = new byte[8];
                    if (v65 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_217;
                    }
                    v216 = (int)(SHIBYTE(0xABB6FEA706AB63F2));
                    NativeSupport.setByteArrayRegion(v65, (int)0, 1, v216, Cipher.class);
                    if (((int)1) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_217;
                    }
                    v215 = (int)(SBYTE6(0xABB6FEA706AB63F2));
                    NativeSupport.setByteArrayRegion(v65, (int)1, 1, v215);
                    if (((int)2) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_217;
                    }
                    v214 = (int)(SBYTE5(0xABB6FEA706AB63F2));
                    NativeSupport.setByteArrayRegion(v65, (int)2, 1, v214);
                    v73 = (int)(0xABB6FEA706AB63F2 >>> 32);
                    v73 = SBYTE4(0xABB6FEA706AB63F2);
                    if (((int)3) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)3, 1, v73);
                    v76 = 0xABB6FEA706AB63F2 >> 24;
                    v76 = SBYTE3(0xABB6FEA706AB63F2);
                    if (((int)4) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)4, 1, v76);
                    v79 = 0xABB6FEA706AB63F2 >> 16;
                    v79 = SBYTE2(0xABB6FEA706AB63F2);
                    if (((int)5) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)5, 1, v79);
                    v82 = 0xABB6FEA706AB63F2 >> 8;
                    v82 = SBYTE1(0xABB6FEA706AB63F2);
                    if (((int)6) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)6, 1, v82);
                    if ((((int)7) >= v65.length) || (((int)7) < 0)) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)7, 1, &0xABB6FEA706AB63F2);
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
                    v88 = v28.doFinal(v65);
                    if ((v28.doFinal(v65)) == 0) {
                        break;
                    }
                    v89 = v28.doFinal(v65).length;
                    if (((int)0) >= v89) {
                        // goto LABEL_217;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_217;
                    }
                    v90 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v90, 2);
                    if (((int)1) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_217;
                    }
                    v92 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v92, 2);
                    if (((int)2) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_217;
                    }
                    v94 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v94, 2);
                    if (((int)3) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_217;
                    }
                    v96 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v96, 2);
                    if (((int)4) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_217;
                    }
                    v98 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v98, 2);
                    if (((int)5) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_217;
                    }
                    v100 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v100, 2);
                    if (((int)6) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_217;
                    }
                    v102 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v102, 2);
                    if ((((int)7) >= v88.length) || (((int)7) < 0)) {
                        // goto LABEL_217;
                    }
                    v104 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v104, 2);
                    if (v49 == 255) {
                    } else {
                        v105 = v49 + 1;
                    }
                    if (hj.class == 0) {
                        // goto LABEL_4;
                    }
                    if (hj.b == 0) {
                        // goto LABEL_4;
                    }
                    hj.b = 0xABB6FEA706AB63F2;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(38888, v222))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v111 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v222 = v111.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v113 = NewGlobalRef(v222);
                        v110 = sub_46EF4360ED20(env, 38888, v113);
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Cipher.getInstance == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v117 = Cipher.getInstance(v110);
                    if (((int)(NativeSupport.raw(38889, v221))) != 0) {
                    } else {
                        __rdtsc();
                        v119 = NativeSupport.newString(&4522052);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v221 = v119.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v121 = NewGlobalRef(v221);
                        v118 = sub_46EF4360ED20(env, 38889, v121);
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.getInstance == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v125 = new byte[8];
                    if (v125 == 0) {
                        // goto LABEL_4;
                    }
                    v196 = __PAIR64__((int)(v35 >>> 32), v226);
                    if ((((int)0) >= v125.length) || (((int)0) < 0)) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v125, (int)0, 1, v196);
                    while (1) {
                        v132 = ((long)(v23 << 8)) >> 56;
                        v196 = (int)(((int)(v132 >>> 32)) >>> 32);
                        v196 = (byte)v132;
                        if (v125 == 0) {
                            // goto LABEL_214;
                        }
                        if ((((int)1) >= v125.length) || (((int)1) < 0)) {
                            // goto LABEL_217;
                        }
                        NativeSupport.setByteArrayRegion(v125, (int)1, 1, v196);
                        if (v105 >= 0xFF) {
                            v240 = Cipher.getInstance(v110);
                            v241 = SecretKeyFactory.getInstance(v118);
                            SecretKeyFactory.getInstance(v118) = v241;
                        } else {
                            ++v105;
                        }
                        v128 = 8 + 8;
                        v225 = 0;
                        if (v128 == 64) {
                            if (DESKeySpec.class == 0) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v125 == 0) {
                                // goto LABEL_214;
                            }
                            super.<init>(v125);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (SecretKeyFactory.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.generateSecret == 0) {
                                // goto LABEL_4;
                            }
                            if ((SecretKeyFactory.getInstance(v118)) == 0) {
                                // goto LABEL_214;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v141 = new IvParameterSpec();
                            if (v141 == 0) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v141 == 0) {
                                // goto LABEL_214;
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
                            if (v240 == 0) {
                                // goto LABEL_214;
                            }
                            v240.init(2, SecretKeyFactory.getInstance(v118).generateSecret(v125), v141);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v147 = new byte[8];
                            if (v147 == 0) {
                                // goto LABEL_4;
                            }
                            if (((int)0) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_217;
                            }
                            v206 = (int)(SHIBYTE(0x876EC90B2869FFCC));
                            NativeSupport.setByteArrayRegion(v147, (int)0, 1, v206, Cipher.class);
                            if (((int)1) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_217;
                            }
                            v205 = (int)(SBYTE6(0x876EC90B2869FFCC));
                            NativeSupport.setByteArrayRegion(v147, (int)1, 1, v205);
                            if (((int)2) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_217;
                            }
                            v204 = (int)(SBYTE5(0x876EC90B2869FFCC));
                            NativeSupport.setByteArrayRegion(v147, (int)2, 1, v204);
                            v155 = (int)(0x876EC90B2869FFCC >>> 32);
                            v155 = SBYTE4(0x876EC90B2869FFCC);
                            if (((int)3) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)3, 1, v155);
                            v158 = 0x876EC90B2869FFCC >> 24;
                            v158 = SBYTE3(0x876EC90B2869FFCC);
                            if (((int)4) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)4, 1, v158);
                            v161 = 0x876EC90B2869FFCC >> 16;
                            v161 = SBYTE2(0x876EC90B2869FFCC);
                            if (((int)5) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)5, 1, v161);
                            v164 = 0x876EC90B2869FFCC >> 8;
                            v164 = SBYTE1(0x876EC90B2869FFCC);
                            if (((int)6) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)6, 1, v164);
                            if ((((int)7) >= v147.length) || (((int)7) < 0)) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)7, 1, &0x876EC90B2869FFCC);
                            if (Cipher.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.doFinal == 0) {
                                // goto LABEL_4;
                            }
                            if (v117 == 0) {
                                // goto LABEL_214;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v170 = v117.doFinal(v147);
                            if ((v117.doFinal(v147)) == 0) {
                                // goto LABEL_214;
                            }
                            v171 = v117.doFinal(v147).length;
                            if ((((int)0) < v171) && (((int)0) >= 0)) {
                                v172 = GetPrimitiveArrayCritical(v170, 0);
                                ReleasePrimitiveArrayCritical(v170, v172, 2);
                                if ((((int)1) < v170.length) && (((int)1) >= 0)) {
                                    v174 = GetPrimitiveArrayCritical(v170, 0);
                                    ReleasePrimitiveArrayCritical(v170, v174, 2);
                                    if ((((int)2) < v170.length) && (((int)2) >= 0)) {
                                        v176 = GetPrimitiveArrayCritical(v170, 0);
                                        ReleasePrimitiveArrayCritical(v170, v176, 2);
                                        if ((((int)3) < v170.length) && (((int)3) >= 0)) {
                                            v178 = GetPrimitiveArrayCritical(v170, 0);
                                            ReleasePrimitiveArrayCritical(v170, v178, 2);
                                            if ((((int)4) < v170.length) && (((int)4) >= 0)) {
                                                v180 = GetPrimitiveArrayCritical(v170, 0);
                                                ReleasePrimitiveArrayCritical(v170, v180, 2);
                                                if ((((int)5) < v170.length) && (((int)5) >= 0)) {
                                                    v182 = GetPrimitiveArrayCritical(v170, 0);
                                                    ReleasePrimitiveArrayCritical(v170, v182, 2);
                                                    if ((((int)6) < v170.length) && (((int)6) >= 0)) {
                                                        v184 = GetPrimitiveArrayCritical(v170, 0);
                                                        ReleasePrimitiveArrayCritical(v170, v184, 2);
                                                        if ((((int)7) < v170.length) && (((int)7) >= 0)) {
                                                            v186 = GetPrimitiveArrayCritical(v170, 0);
                                                            ReleasePrimitiveArrayCritical(v170, v186, 2);
                                                            if (((int)(v225 - 255)) <= 0xFFFFFEFF) {
                                                            }
                                                            hj.c = 0x876EC90B2869FFCC;
                                                            // goto LABEL_4;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_217;
                        }
                    }
                }
            }
            // label LABEL_214:
            // goto LABEL_215;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
