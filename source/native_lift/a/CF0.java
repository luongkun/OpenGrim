package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CF0
public class CF0 implements K8 {

    private boolean Q; // Z
    private String v; // Ljava/lang/String;
    private sj d; // La/sj;
    private PP i; // La/PP;
    private List o; // Ljava/util/List;
    private Ii I; // La/Ii;
    private List O; // Ljava/util/List;
    private long t; // J
    private long p; // J
    private boolean f; // Z
    private static boolean j; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static long[] g; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map l; // Ljava/util/Map;
    private static Object[] m; // [Ljava/lang/Object;
    private static String[] n; // [Ljava/lang/String;

    // native EA: 0x46ef371a5880  ((La/C0E;)V)
    // lift confidence: low
    public void f(C0E arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x5, CallStaticObjectMethodA x3, ExceptionCheck x253, ExceptionClear x366, ExceptionOccurred x189, GetStaticLongField x1, GetStaticObjectField x43, IsInstanceOf x191, NewGlobalRef x21, NewObjectArray x99, NewStringUTF x47, SetBooleanField x2, SetLongField x2, SetObjectArrayElement x228, SetObjectField x6, Throw x192, ThrowNew x24
        return;
    }

    // native EA: 0x46ef371b8b00  (()La/C0E;)
    // lift confidence: low
    public C0E Z() {
        // assembly fallback; JNI calls observed: AllocObject x1, CallObjectMethodA x2, CallStaticObjectMethodA x2, CallVoidMethodA x8, ExceptionCheck x241, ExceptionClear x32, ExceptionOccurred x73, GetLongField x2, GetObjectField x12, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x34, NewGlobalRef x20, NewObjectArray x80, NewStringUTF x40, SetObjectArrayElement x220, Throw x7, ThrowNew x25
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef371c6290  (()Z)
    // lift confidence: low
    public boolean W() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            long v23;
            long v25;
            long v26;
            long v29;
            long v31;
            long v38;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v65;
            long v68;
            long v71;
            long v72;
            long v78;
            long v79;
            long v83;
            long v85;
            long v86;
            long v88;
            long v89;
            byte v93;
            long v95;
            long v97;
            long v100;
            long v104;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v123;
            long v124;
            long v126;
            long v128;
            long v130;
            long v137;
            long v142;
            long v145;
            long v153;
            long v155;
            long v161;
            long v167;
            long v173;
            long v174;
            long v178;
            long v179;
            long v183;
            long v185;
            long v192;
            long v197;
            long v200;
            long v208;
            long v210;
            long v218;
            long v220;
            long v226;
            long v228;
            long v236;

        if (((int)(NativeSupport.raw(90983, v236))) == 0) {
            v29 = Object.lookup();
            return false;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            v29.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v29;
            v57[1] = "\u00e1";
            v57[2] = v55;
            v236 = InternalUtil.invokeMethodHandle();
            v236 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v236);
            v236 = sub_46EF4360ED20(a1, 90983, v63);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 == 0) {
            // goto LABEL_23;
        }
        // goto LABEL_19;
        v22 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_62;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_19:
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.I);
        if (v23 == 0) {
            return false;
        }
        // label LABEL_23:
        // goto LABEL_24;
        v25 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_141;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_24:
        v25 = env;
        v26 = NativeSupport.raw(a1, self, self.I);
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        if (Ii.class == 0) {
            // goto LABEL_80;
        }
        if (self.n == 0) {
            // goto LABEL_80;
        }
        if (v26 != 0) {
            v26.n();
            return false;
            // goto LABEL_80;
        }
        v25 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_80;
        // label LABEL_141:
        v88 = NativeSupport.raw(a1);
        // label LABEL_142:
        v126 = env;
        if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(90991, v236))) == 0) {
                v183 = Object.lookup();
                return false;
                v185 = new Class[3];
                v185[0] = MethodHandles.Lookup.class;
                v185[1] = String.class;
                v185[2] = MethodType.class;
                v192 = MethodType.methodType();
                return false;
                v183.findStatic();
                return false;
                v197 = new Class[3];
                v200 = env;
                NativeSupport.raw(a1, v197, 0, Object.class);
                v197[1] = Long.TYPE;
                v197[2] = Long.TYPE;
                v208 = MethodType.methodType();
                v210 = new Object[3];
                v210[0] = v183;
                v210[1] = "\u00e1";
                v210[2] = v208;
                v236 = InternalUtil.invokeMethodHandle();
                v236 = InternalUtil.spreadOf();
                v161 = NewGlobalRef(v236);
                // label LABEL_187:
                v236 = sub_46EF4360ED20(a1, 90991, v161);
            }
            // label LABEL_145:
            v167 = new Object[3];
            v167[0] = v88;
            v173 = Long.valueOf();
            v167[1] = v173;
            v174 = Long.valueOf();
            v167[2] = v174;
            v178 = InternalUtil.invokeSpread();
            if (v178 == 0) {
                return false;
            }
            // goto LABEL_155;
        }
        // goto LABEL_157;
        // label LABEL_156:
        NativeSupport.raw(a1);
        // goto LABEL_157;
        // label LABEL_80:
        v88 = NativeSupport.exceptionOccurred();
        // goto LABEL_142;
        // goto LABEL_61;
        // label LABEL_62:
        v65 = NativeSupport.raw(a1);
        // label LABEL_63:
        v68 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_157;
        }
        if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
            v89 = env;
            // label LABEL_82:
            v93 = NativeSupport.raw(a1, v65, Pl.class);
            // goto LABEL_109;
        }
        if (((int)(NativeSupport.raw(90984, v236))) != 0) {
            // goto LABEL_66;
        }
        if (Object.class == 0) {
            // goto LABEL_86;
        }
        if (lookup == 0) {
            // goto LABEL_86;
        }
        v95 = Object.lookup();
        // goto LABEL_86;
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_106;
        }
        v97 = NativeSupport.raw(a1, 3, Class.class, 0);
        v71 = env;
        // label LABEL_106:
        v86 = NativeSupport.raw(a1);
        // goto LABEL_107;
        NativeSupport.raw(a1, v97, 2, v100);
        if (methodType == 0) {
            // goto LABEL_86;
        }
        v104 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        // goto LABEL_86;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_86;
        }
        v106 = env;
        if (self.findStatic == 0) {
            v86 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v228 = NativeSupport.raw(a1, "d");
        v95.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        if (Pl.class == 0) {
            v178 = NativeSupport.exceptionOccurred();
            // label LABEL_155:
            v179 = env;
            // label LABEL_158:
            NativeSupport.raw(a1, v178);
            return false;
        }
        v111 = env;
        v112 = NativeSupport.raw(a1, 3, Class.class, 0, v228, v104);
        v111 = env;
        NativeSupport.raw(a1, v112, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_105;
        }
        v117 = env;
        if (Long.TYPE == 0) {
            v124 = NativeSupport.raw(a1);
            // goto LABEL_207;
        }
        v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v112[1] = v119;
        v112[2] = Long.TYPE;
        // label LABEL_105:
        // label LABEL_207:
        v89 = env;
        // goto LABEL_82;
        v111 = env;
        v220 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
        v220[0] = v95;
        v220[1] = "\u00e1";
        v220[2] = v123;
        v236 = InternalUtil.invokeMethodHandle();
        v236 = InternalUtil.spreadOf();
        v226 = NewGlobalRef(v236);
        v236 = sub_46EF4360ED20(a1, 90984, v226);
        // label LABEL_66:
        v71 = env;
        v72 = NativeSupport.raw(a1, 3, Object.class, 0);
        v72[0] = v124;
        v78 = Long.valueOf();
        v72[1] = v78;
        v79 = Long.valueOf();
        v72[2] = v79;
        v83 = InternalUtil.invokeSpread();
        v85 = env;
        if (NativeSupport.hasException()) {
            v86 = NativeSupport.raw(a1);
            // label LABEL_107:
            v126 = env;
            if (Pl.class == 0) {
                // goto LABEL_156;
            }
            v93 = NativeSupport.raw(a1, v86, Pl.class);
            // label LABEL_109:
            if (v93 != 0) {
                if (((int)(NativeSupport.raw(90985, v236))) != 0) {
                    // goto LABEL_145;
                }
                v128 = Object.lookup();
                return false;
                v130 = new Class[3];
                v130[0] = MethodHandles.Lookup.class;
                v130[1] = String.class;
                v130[2] = MethodType.class;
                v137 = MethodType.methodType();
                return false;
                v128.findStatic();
                return false;
                v142 = new Class[3];
                v145 = env;
                NativeSupport.raw(a1, v142, 0, Object.class);
                v142[1] = Long.TYPE;
                v142[2] = Long.TYPE;
                v153 = MethodType.methodType();
                v155 = new Object[3];
                v155[0] = v128;
                v155[1] = "\u00e1";
                v155[2] = v153;
                v236 = InternalUtil.invokeMethodHandle();
                v236 = InternalUtil.spreadOf();
                v161 = NewGlobalRef(v236);
                // goto LABEL_187;
            }
            // label LABEL_157:
            v179 = env;
            // goto LABEL_158;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v83 != 0) {
                Throw(v83);
            } else {
                v218 = env;
                if (NullPointerException.class == 0) {
                    v86 = NativeSupport.raw(a1);
                    // goto LABEL_107;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_86:
        v86 = NativeSupport.exceptionOccurred();
        // goto LABEL_107;
        // goto LABEL_106;
        // goto LABEL_105;
        v124 = NativeSupport.raw(a1);
        // goto LABEL_207;
        // label LABEL_61:
        v65 = NativeSupport.exceptionOccurred();
        // goto LABEL_63;
    }

    // native EA: 0x46ef371c88c0  (()Z)
    // lift confidence: low
    public boolean j() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            byte v22;
            long v24;
            long v25;
            long v26;
            long v28;
            long v30;
            long v37;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v64;
            long v65;
            long v222;
            long v224;
            long v259;

        if (((int)(NativeSupport.raw(90993, v259))) == 0) {
            v28 = Object.lookup();
            return false;
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v37 = MethodType.methodType();
            v28.findStatic();
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v28;
            v56[1] = "\u00e1";
            v56[2] = v54;
            v259 = InternalUtil.invokeMethodHandle();
            v259 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v259);
            v259 = sub_46EF4360ED20(a1, 90993, v62);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (self != 0) {
            v22 = self.W();
            if ((v20 != 0) || (v22 == 0)) {
                return false;
            }
            if (CF0.class == 0) {
                // goto LABEL_26;
            }
            v24 = env;
            v25 = NativeSupport.raw(a1, self, self.I);
            if (NativeSupport.hasException()) {
                // goto LABEL_26;
            }
            if (Ii.class == 0) {
                // goto LABEL_26;
            }
            if (self.Z == 0) {
                // goto LABEL_26;
            }
            if (v25 != 0) {
                v25.Z();
                return false;
                // goto LABEL_26;
            }
            v24 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_26:
            v26 = NativeSupport.exceptionOccurred();
            // label LABEL_188:
            v222 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_150;
            }
            if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
                v224 = env;
                // goto LABEL_191;
            }
            // goto LABEL_98;
            v26 = NativeSupport.raw(a1);
            // goto LABEL_188;
        } else {
            v64 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v65 = NativeSupport.exceptionOccurred();
        // goto LABEL_57;
    }

    // native EA: 0x46ef371cb1e0  ((I)Z)
    // lift confidence: low
    public boolean D(int arg0) {
            long v10;
            long v12;
            long v18;
            long v19;
            long v23;
            long v30;
            long v31;
            long v35;
            long v39;
            long v43;
            long v47;
            long v51;
            long v55;
            long v59;
            long v62;
            long v65;
            long v68;
            long v76;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v105;
            long v106;
            long v109;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v129;
            long v132;
            long v136;
            long v138;
            long v143;
            long v144;
            long v149;
            long v151;
            long v154;
            long v155;
            long v157;
            long v159;
            long v164;
            long v165;
            long v169;
            long v170;
            long v173;
            long v175;
            long v182;
            long v187;
            long v196;
            long v198;
            long v204;
            long v209;
            long v210;
            long v214;
            long v215;
            long v221;
            long v222;
            long v226;
            long v228;
            byte v232;
            long v234;
            long v236;
            long v242;
            long v244;
            long v252;
            long v257;
            long v259;
            long v261;
            long v267;
            long v269;
            long v272;
            long v276;
            long v278;
            long v283;
            long v284;
            long v289;
            long v291;
            long v294;
            long v295;
            long v296;
            long v298;
            long v300;
            long v306;
            long v310;
            long v313;
            long v319;
            long v320;
            long v324;
            long v326;
            long v327;
            long v329;
            long v336;
            long v342;
            long v343;
            long v348;
            long v350;
            long v353;
            long v354;
            long v357;
            long v363;
            long v367;
            long v373;
            long v378;
            long v380;
            long v387;
            long v396;
            long v401;
            long v403;
            long v405;
            long v411;
            long v415;
            long v417;
            long v424;
            long v429;
            long v438;
            long v440;
            long v446;
            long v450;
            long v452;
            long v458;
            long v459;
            long v460;
            long v461;
            long v463;
            long v464;

        v10 = CF0.a ^ 0x4910F543CDDC;
        if (((int)(NativeSupport.raw(91002, v458))) == 0) {
            v65 = Object.lookup();
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v76 = MethodType.methodType();
            v65.findStatic();
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v65;
            v95[1] = "\u00e1";
            v95[2] = v93;
            v458 = InternalUtil.invokeMethodHandle();
            v458 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 91002, v101);
        }
        v12 = new Object[2];
        v18 = Long.valueOf();
        v12[0] = v18;
        v19 = Long.valueOf();
        v12[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v459 = (int)(v23.booleanValue());
        v460 = v459;
        if (v459 != 0) {
            // label LABEL_19:
            v460 = arg0;
            if (self.I == 0) {
                // goto LABEL_204;
            }
            v459 = self.I.t(v460);
            v463 = v459;
            v460 = v459;
            if ((v459 != 0) || (((int)v463) == 0)) {
                return false;
            }
            // goto LABEL_29;
            v209 = env;
            if (NullPointerException.class == 0) {
                v210 = NativeSupport.raw(a1);
                v109 = env;
                if ((NativeSupport.raw(a1, v210, Pl.class)) == 0) {
                    v232 = v210 instanceof Pl;
                    // label LABEL_306:
                    if (v232 == 0) {
                        // goto LABEL_437;
                    }
                    // goto LABEL_307;
                }
                // goto LABEL_210;
                // label LABEL_235:
                NativeSupport.raw(a1);
                // label LABEL_236:
                // goto LABEL_437;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_29:
            v459 = self.Q;
            if (((int)v459) == 0) {
                return false;
            }
            v460 = 9415;
            v461 = CF0.a ^ 0x2C66256B06D23909;
            if (((int)(NativeSupport.raw(91013, v458))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_325;
                }
                if (lookup == 0) {
                    // goto LABEL_325;
                }
                v234 = Object.lookup();
                // goto LABEL_325;
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_403;
                }
                v236 = NativeSupport.raw(a1, 3, Class.class, 0);
                v30 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_403;
                }
                NativeSupport.raw(a1, v236, 0, MethodHandles.Lookup.class);
                v30 = env;
                if (String.class == 0) {
                    // goto LABEL_403;
                }
                NativeSupport.raw(a1, v236, 1, String.class);
                v30 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_403;
                }
                NativeSupport.raw(a1, v236, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_325;
                }
                v242 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                // goto LABEL_325;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_325;
                }
                v244 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_439;
                }
                NativeSupport.raw(a1, aBxes);
                v464 = v234.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (Integer.class == 0) {
                    // goto LABEL_325;
                }
                v62 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_403;
                }
                v252 = NativeSupport.raw(a1, 2, Class.class, 0);
                v252[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_325;
                }
                v62 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_440;
                }
                v257 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v252[1] = v257;
                if (MethodType.class == 0) {
                    // goto LABEL_325;
                }
                v259 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_403;
                }
                v261 = NativeSupport.raw(a1, 3, Object.class, 0, v252, v242);
                v261[0] = v234;
                v261[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v261[2] = v259;
                if (InternalUtil.class == 0) {
                    // goto LABEL_325;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_325;
                }
                v458 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_325;
                }
                v458 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                v267 = NewGlobalRef(v458);
                v458 = sub_46EF4360ED20(a1, 91013, v267);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_403;
            }
            v31 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_325;
            }
            if (Integer.class == 0) {
                // goto LABEL_325;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_325;
            }
            v35 = Integer.valueOf();
            v31[0] = v35;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_325;
            }
            v39 = Long.valueOf();
            v31[1] = v39;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_325;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_325;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_325;
            }
            v43 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (Integer.class == 0) {
                // goto LABEL_325;
            }
            if (self.intValue == 0) {
                // goto LABEL_325;
            }
            v460 = v43.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (self == 0) {
                v62 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_440;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
            }
            if (CF0.class == 0) {
                // goto LABEL_325;
            }
            if (self.Q == 0) {
                // goto LABEL_325;
            }
            self.Q = (int)v460;
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            v460 = 27559;
            v461 = CF0.a ^ 0x467C8AC8B7D1F672;
            if (((int)(NativeSupport.raw(91014, v458))) != 0) {
                // label LABEL_55:
                v30 = env;
                v47 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_325;
                }
                if (Integer.class == 0) {
                    // goto LABEL_325;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_325;
                }
                v51 = Integer.valueOf();
                v47[0] = v51;
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (Long.class == 0) {
                    // goto LABEL_325;
                }
                if (Long.class == 0) {
                    // goto LABEL_325;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_325;
                }
                v55 = Long.valueOf();
                v47[1] = v55;
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_325;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_325;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_325;
                }
                v59 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (Integer.class == 0) {
                    // goto LABEL_325;
                }
                if (self.intValue == 0) {
                    // goto LABEL_325;
                }
                v460 = v59.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                // label LABEL_74:
                self.f = (int)v460;
                return false;
                // goto LABEL_325;
                v62 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_74;
                // label LABEL_325:
                v327 = NativeSupport.exceptionOccurred();
                // goto LABEL_404;
                // goto LABEL_440;
                // label LABEL_403:
                v327 = NativeSupport.raw(a1);
                // goto LABEL_404;
            }
            if (Object.class == 0) {
                // goto LABEL_325;
            }
            if (lookup == 0) {
                // goto LABEL_325;
            }
            v378 = Object.lookup();
            // goto LABEL_325;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_403;
            }
            v380 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_403;
            }
            NativeSupport.raw(a1, v380, 0, MethodHandles.Lookup.class);
            v30 = env;
            if (String.class == 0) {
                // goto LABEL_403;
            }
            NativeSupport.raw(a1, v380, 1, String.class);
            v30 = env;
            if (MethodType.class == 0) {
                // goto LABEL_403;
            }
            NativeSupport.raw(a1, v380, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_325;
            }
            v387 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            // goto LABEL_325;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_325;
            }
            v244 = env;
            NativeSupport.raw(a1, aBxes);
            v378.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (Integer.class == 0) {
                // goto LABEL_325;
            }
            v62 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_403;
            }
            v396 = NativeSupport.raw(a1, 2, Class.class, 0);
            v396[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_325;
            }
            v62 = env;
            v401 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v396[1] = v401;
            if (MethodType.class == 0) {
                // goto LABEL_325;
            }
            v403 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_403;
            }
            v405 = NativeSupport.raw(a1, 3, Object.class, 0, v396, v387);
            v405[0] = v378;
            v405[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v405[2] = v403;
            if (InternalUtil.class == 0) {
                // goto LABEL_325;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_325;
            }
            v458 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_325;
            }
            v458 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            v411 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 91014, v411);
            // goto LABEL_55;
            // label LABEL_440:
            v327 = NativeSupport.raw(a1);
            // label LABEL_404:
            v157 = env;
            if ((NativeSupport.raw(a1, v327, Pl.class)) != 0) {
                // goto LABEL_407;
            }
            // label LABEL_437:
            v170 = env;
            // goto LABEL_438;
            // label LABEL_436:
            NativeSupport.raw(a1);
            // goto LABEL_437;
            // label LABEL_439:
            v327 = NativeSupport.raw(a1);
            // goto LABEL_404;
            v210 = NativeSupport.exceptionOccurred();
            v109 = env;
            if ((NativeSupport.raw(a1, v210, Pl.class)) == 0) {
                if ((v210 instanceof Pl) == 0) {
                    // goto LABEL_437;
                }
                // label LABEL_307:
                // goto LABEL_308;
            }
            // label LABEL_210:
            if (((int)(NativeSupport.raw(91009, v458))) != 0) {
                // goto LABEL_211;
            }
            if (Object.class == 0) {
                // goto LABEL_303;
            }
            if (lookup == 0) {
                // goto LABEL_303;
            }
            v228 = Object.lookup();
            if (NativeSupport.hasException()) {
                // label LABEL_229:
                v210 = NativeSupport.exceptionOccurred();
                v157 = env;
                if (Pl.class == 0) {
                    // goto LABEL_436;
                }
                if ((NativeSupport.raw(a1, v210, Pl.class)) == 0) {
                    // goto LABEL_437;
                }
                // goto LABEL_307;
            }
            // goto LABEL_303;
            v214 = env;
            if (Class.class == 0) {
                // goto LABEL_284;
            }
            v269 = NativeSupport.raw(a1, 3, Class.class, 0);
            v214 = env;
            // label LABEL_284:
            v296 = NativeSupport.raw(a1);
            // label LABEL_304:
            v157 = env;
            if (Pl.class == 0) {
                // goto LABEL_436;
            }
            v232 = NativeSupport.raw(a1, v296, Pl.class);
            // goto LABEL_306;
            NativeSupport.raw(a1, v269, 2, v272);
            if (methodType == 0) {
                // goto LABEL_303;
            }
            v276 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // goto LABEL_303;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_303;
            }
            v278 = env;
            if (self.findStatic == 0) {
                v296 = NativeSupport.raw(a1);
                // goto LABEL_304;
            }
            v450 = NativeSupport.raw(a1, "d");
            v228.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_303:
                v296 = NativeSupport.exceptionOccurred();
                // goto LABEL_304;
            }
            v283 = env;
            v284 = NativeSupport.raw(a1, 3, Class.class, 0, v450, v276, MethodHandles.Lookup.class, v458);
            v283 = env;
            NativeSupport.raw(a1, v284, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_283;
            }
            v289 = env;
            if (Long.TYPE == 0) {
                v295 = NativeSupport.raw(a1);
                // goto LABEL_359;
            }
            v291 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v284[1] = v291;
            v284[2] = Long.TYPE;
            // label LABEL_283:
            // label LABEL_359:
            if ((v295 instanceof Pl) == 0) {
                // goto LABEL_371;
            }
            // label LABEL_308:
            if (((int)(NativeSupport.raw(91011, v458))) != 0) {
                // label LABEL_309:
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_403;
                }
                v313 = NativeSupport.raw(a1, 3, Object.class, 0);
                v313[0] = v295;
                if (Long.class == 0) {
                    // goto LABEL_325;
                }
                if (Long.class == 0) {
                    // goto LABEL_325;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_325;
                }
                v319 = Long.valueOf();
                v313[1] = v319;
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                v320 = Long.valueOf();
                v313[2] = v320;
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_325;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_325;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_325;
                }
                v324 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_325;
                }
                if (v324 != 0) {
                    Throw();
                    // goto LABEL_325;
                }
                v62 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_325;
                // goto LABEL_440;
            }
            if (Object.class == 0) {
                // goto LABEL_325;
            }
            if (lookup == 0) {
                // goto LABEL_325;
            }
            v326 = Object.lookup();
            // goto LABEL_325;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_403;
            }
            v329 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_403;
            }
            NativeSupport.raw(a1, v329, 0, MethodHandles.Lookup.class);
            v30 = env;
            if (String.class == 0) {
                // goto LABEL_403;
            }
            NativeSupport.raw(a1, v329, 1, String.class);
            v30 = env;
            if (MethodType.class == 0) {
                // goto LABEL_403;
            }
            NativeSupport.raw(a1, v329, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_325;
            }
            v336 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            // goto LABEL_325;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_325;
            }
            v244 = env;
            if (self.findStatic == 0) {
                // goto LABEL_439;
            }
            v452 = NativeSupport.raw(a1, "d");
            v326.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_325;
            }
            v342 = env;
            v343 = NativeSupport.raw(a1, 3, Class.class, 0, v452, v336, MethodHandles.Lookup.class);
            v342 = env;
            NativeSupport.raw(a1, v343, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_344:
                v354 = NativeSupport.exceptionOccurred();
                // goto LABEL_369;
            }
            v348 = env;
            if (Long.TYPE == 0) {
                v354 = NativeSupport.raw(a1);
                // goto LABEL_369;
            }
            v350 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v343[1] = v350;
            v343[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            v353 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_344;
            }
            v342 = env;
            v367 = NativeSupport.raw(a1, 3, Object.class, 0, v343);
            v367[0] = v326;
            v367[1] = "\u00e1";
            v367[2] = v353;
            v458 = InternalUtil.invokeMethodHandle();
            v458 = InternalUtil.spreadOf();
            v373 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 91011, v373);
            // goto LABEL_309;
            // goto LABEL_344;
            v354 = NativeSupport.raw(a1);
            // label LABEL_369:
            if ((v354 instanceof Pl) != 0) {
                // label LABEL_407:
                if (((int)(NativeSupport.raw(91016, v458))) != 0) {
                    // goto LABEL_164;
                }
                v415 = Object.lookup();
                return false;
                v417 = new Class[3];
                v417[0] = MethodHandles.Lookup.class;
                v417[1] = String.class;
                v417[2] = MethodType.class;
                v424 = MethodType.methodType();
                return false;
                v415.findStatic();
                return false;
                v429 = new Class[3];
                v429[0] = Object.class;
                v429[1] = Long.TYPE;
                v429[2] = Long.TYPE;
                v438 = MethodType.methodType();
                v440 = new Object[3];
                v440[0] = v415;
                v440[1] = "\u00e1";
                v440[2] = v438;
                v458 = InternalUtil.invokeMethodHandle();
                v458 = InternalUtil.spreadOf();
                v204 = NewGlobalRef(v458);
                // goto LABEL_203;
            }
            // label LABEL_371:
            v170 = env;
            // goto LABEL_438;
            // goto LABEL_345;
            v283 = env;
            v357 = NativeSupport.raw(a1, 3, Object.class, 0, v284);
            v357[0] = v228;
            v357[1] = "\u00e1";
            v357[2] = v294;
            v458 = InternalUtil.invokeMethodHandle();
            v458 = InternalUtil.spreadOf();
            v363 = NewGlobalRef(v458);
            v458 = sub_46EF4360ED20(a1, 91009, v363);
            // label LABEL_211:
            v214 = env;
            v215 = NativeSupport.raw(a1, 3, Object.class, 0);
            v215[0] = v354;
            v221 = Long.valueOf();
            v215[1] = v221;
            v222 = Long.valueOf();
            v215[2] = v222;
            v226 = InternalUtil.invokeSpread();
            if (v226 != 0) {
                Throw();
            } else {
                v310 = env;
                if (NullPointerException.class == 0) {
                    v296 = NativeSupport.raw(a1);
                    // goto LABEL_304;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_303;
            // goto LABEL_284;
            // goto LABEL_283;
            v295 = NativeSupport.raw(a1);
            // goto LABEL_359;
            // label LABEL_345:
            NativeSupport.exceptionOccurred();
            // goto LABEL_236;
            // goto LABEL_235;
            // label LABEL_111:
            // goto LABEL_19;
        }
        if (v226 != 0) {
            v459 = (int)(v226.W());
            if (((int)v459) == 0) {
                return false;
            }
            // goto LABEL_19;
            // goto LABEL_111;
        } else {
            v105 = env;
            if (NullPointerException.class == 0) {
                v106 = NativeSupport.raw(a1);
                // label LABEL_117:
                v109 = env;
                if (Pl.class == 0) {
                    // goto LABEL_235;
                }
                if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                    if ((v106 instanceof Pl) == 0) {
                        // goto LABEL_437;
                    }
                    // label LABEL_162:
                    // goto LABEL_163;
                }
                if (((int)(NativeSupport.raw(91003, v458))) != 0) {
                    // label LABEL_120:
                    v112 = env;
                    v113 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v113[0] = v106;
                    v119 = Long.valueOf();
                    v113[1] = v119;
                    v120 = Long.valueOf();
                    v113[2] = v120;
                    v124 = InternalUtil.invokeSpread();
                    if (v124 != 0) {
                        Throw();
                    } else {
                        v298 = env;
                        if (NullPointerException.class == 0) {
                            v127 = NativeSupport.raw(a1);
                            // goto LABEL_160;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_138;
                    // goto LABEL_159;
                }
                // label LABEL_138:
                v127 = NativeSupport.exceptionOccurred();
                // label LABEL_160:
                v157 = env;
                if (Pl.class == 0) {
                    // goto LABEL_436;
                }
                if ((NativeSupport.raw(a1, v127, Pl.class)) == 0) {
                    // goto LABEL_437;
                }
                // goto LABEL_162;
                v112 = env;
                if (Class.class == 0) {
                    // goto LABEL_159;
                }
                v129 = NativeSupport.raw(a1, 3, Class.class, 0);
                v112 = env;
                // label LABEL_159:
                v127 = NativeSupport.raw(a1);
                // goto LABEL_160;
                NativeSupport.raw(a1, v129, 2, v132);
                if (methodType == 0) {
                    // goto LABEL_138;
                }
                v136 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_138;
                }
                // goto LABEL_138;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_138;
                }
                v138 = env;
                if (self.findStatic == 0) {
                    v127 = NativeSupport.raw(a1);
                    // goto LABEL_160;
                }
                v446 = NativeSupport.raw(a1, "d");
                v126.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_138;
                }
                if (Pl.class == 0) {
                    // goto LABEL_345;
                }
                v143 = env;
                v144 = NativeSupport.raw(a1, 3, Class.class, 0, v446, v136, MethodHandles.Lookup.class, v458);
                v143 = env;
                NativeSupport.raw(a1, v144, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_158;
                }
                v149 = env;
                if (Long.TYPE == 0) {
                    v155 = NativeSupport.raw(a1);
                    // goto LABEL_298;
                }
                v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v144[1] = v151;
                v144[2] = Long.TYPE;
                // label LABEL_158:
                // label LABEL_298:
                if ((v155 instanceof Pl) == 0) {
                    // goto LABEL_371;
                }
                // label LABEL_163:
                if (((int)(NativeSupport.raw(91006, v458))) != 0) {
                    // label LABEL_164:
                    v159 = new Object[3];
                    v159[0] = v155;
                    v164 = Long.valueOf();
                    v159[1] = v164;
                    v165 = Long.valueOf();
                    v159[2] = v165;
                    v169 = InternalUtil.invokeSpread();
                    if (v169 != 0) {
                        v170 = env;
                        // label LABEL_438:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_204:
                    return false;
                }
                v173 = Object.lookup();
                return false;
                v175 = new Class[3];
                v175[0] = MethodHandles.Lookup.class;
                v175[1] = String.class;
                v175[2] = MethodType.class;
                v182 = MethodType.methodType();
                return false;
                v173.findStatic();
                return false;
                v187 = new Class[3];
                v187[0] = Object.class;
                v187[1] = Long.TYPE;
                v187[2] = Long.TYPE;
                v196 = MethodType.methodType();
                v198 = new Object[3];
                v198[0] = v173;
                v198[1] = "\u00e1";
                v198[2] = v196;
                v458 = InternalUtil.invokeMethodHandle();
                v458 = InternalUtil.spreadOf();
                v204 = NewGlobalRef(v458);
                // label LABEL_203:
                v458 = sub_46EF4360ED20(a1, 91006, v204);
                // goto LABEL_164;
                v143 = env;
                v300 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
                v300[0] = v126;
                v300[1] = "\u00e1";
                v300[2] = v154;
                v458 = InternalUtil.invokeMethodHandle();
                v458 = InternalUtil.spreadOf();
                v306 = NewGlobalRef(v458);
                v458 = sub_46EF4360ED20(a1, 91003, v306);
                // goto LABEL_120;
                // goto LABEL_158;
                v155 = NativeSupport.raw(a1);
                // goto LABEL_298;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v106 = NativeSupport.exceptionOccurred();
        // goto LABEL_117;
    }

    // native EA: 0x46ef371d0390  (()V)
    // lift confidence: low
    public void g() {
            long v8;
            long v13;
            long v14;
            long v18;
            byte v20;
            long v22;
            long v26;
            long v30;
            long v34;
            int v36;
            long v39;
            long v41;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v82;
            byte v83;
            long v85;
            long v86;
            long v90;
            long v94;
            long v98;
            int v100;
            long v103;
            long v105;
            long v112;
            long v121;
            long v128;
            long v130;
            long v136;
            long v139;
            long v141;
            byte v143;
            long v144;
            long v147;
            long v154;
            long v155;
            long v161;
            long v162;
            long v166;
            long v168;
            long v169;
            long v171;
            long v173;
            long v180;
            long v182;
            long v187;
            long v188;
            long v193;
            long v195;
            long v199;
            long v200;
            long v203;
            long v204;
            long v208;
            long v214;
            long v215;
            long v219;
            long v221;
            long v222;
            byte v223;
            long v225;
            long v227;
            long v234;
            long v236;
            long v241;
            long v242;
            long v247;
            long v249;
            long v253;
            long v254;
            long v257;
            long v262;
            long v265;
            long v278;
            long v315;
            long v321;
            long v328;
            long v331;
            long v337;
            long v339;
            long v341;
            long v347;
            long v350;
            long v356;
            long v357;
            long v363;
            long v365;
            long v372;
            long v377;
            long v380;
            long v388;
            long v390;
            long v396;
            long v400;
            long v406;
            long v409;
            long v415;
            long v418;
            long v420;
            long v431;
            long v433;

        if (((int)(NativeSupport.raw(91010, v431))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "\u00e1";
            v67[2] = v65;
            v431 = InternalUtil.invokeMethodHandle();
            v431 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 91010, v73);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.booleanValue();
        if (v20 == 0) {
            if (CF0.class != 0) {
                v75 = env;
                v76 = NativeSupport.raw(a1, self, self.I);
                if (v76 == 0) {
                    // goto LABEL_76;
                }
                // goto LABEL_398;
                v78 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_242;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_398:
                v78 = env;
                if (self.I == 0) {
                    // goto LABEL_242;
                }
                v79 = NativeSupport.raw(a1, self, self.I);
                if (NativeSupport.hasException()) {
                    // goto LABEL_159;
                }
                if (Ii.class == 0) {
                    // goto LABEL_159;
                }
                if (self.P == 0) {
                    // goto LABEL_159;
                }
                if (v79 != 0) {
                    v79.P();
                    // label LABEL_76:
                    // goto LABEL_399;
                    v203 = env;
                    if (NullPointerException.class == 0) {
                        v139 = NativeSupport.raw(a1);
                        v141 = env;
                        if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
                            v257 = env;
                            // label LABEL_231:
                            v223 = NativeSupport.raw(a1, v139, Pl.class);
                            // goto LABEL_314;
                        }
                        // label LABEL_193:
                        if (((int)(NativeSupport.raw(91017, v431))) != 0) {
                            // label LABEL_194:
                            v85 = env;
                            if (Object.class == 0) {
                                // goto LABEL_311;
                            }
                            v208 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v208[0] = v139;
                            if (Long.class == 0) {
                                // goto LABEL_236;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_236;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_236;
                            }
                            v214 = Long.valueOf();
                            v208[1] = v214;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_236;
                            }
                            v215 = Long.valueOf();
                            v208[2] = v215;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_236;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_236;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_236;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_236;
                            }
                            v219 = InternalUtil.invokeSpread();
                            v221 = env;
                            if (NativeSupport.hasException()) {
                                v222 = NativeSupport.raw(a1);
                                // goto LABEL_312;
                            }
                            if ((NativeSupport.raw(a1)) != 0) {
                                // goto LABEL_236;
                            }
                            if (v219 != 0) {
                                Throw(v219);
                                // goto LABEL_236;
                            }
                            v328 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_236;
                            // goto LABEL_395;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_236;
                        }
                        if (lookup == 0) {
                            // goto LABEL_236;
                        }
                        v225 = Object.lookup();
                        // goto LABEL_236;
                        v85 = env;
                        if (Class.class == 0) {
                            // goto LABEL_311;
                        }
                        v227 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v85 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_311;
                        }
                        NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
                        v85 = env;
                        if (String.class == 0) {
                            // goto LABEL_311;
                        }
                        NativeSupport.raw(a1, v227, 1, String.class);
                        v85 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_311;
                        }
                        NativeSupport.raw(a1, v227, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_236;
                        }
                        v234 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        // goto LABEL_236;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_236;
                        }
                        v236 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_369;
                        }
                        v420 = NativeSupport.raw(a1, "d");
                        v225.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        v241 = env;
                        v242 = NativeSupport.raw(a1, 3, Class.class, 0, v420, v234);
                        v241 = env;
                        NativeSupport.raw(a1, v242, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_227;
                        }
                        v247 = env;
                        if (Long.TYPE == 0) {
                            v254 = NativeSupport.raw(a1);
                            // goto LABEL_391;
                        }
                        v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v242[1] = v249;
                        v242[2] = Long.TYPE;
                        // label LABEL_227:
                        // label LABEL_391:
                        v257 = env;
                        // goto LABEL_231;
                        v241 = env;
                        v409 = NativeSupport.raw(a1, 3, Object.class, 0, v242);
                        v409[0] = v225;
                        v409[1] = "\u00e1";
                        v409[2] = v253;
                        v431 = InternalUtil.invokeMethodHandle();
                        v431 = InternalUtil.spreadOf();
                        v415 = NewGlobalRef(v431);
                        v431 = sub_46EF4360ED20(a1, 91017, v415);
                        // goto LABEL_194;
                        // goto LABEL_227;
                        v254 = NativeSupport.raw(a1);
                        // goto LABEL_391;
                        // label LABEL_364:
                        v278 = NativeSupport.exceptionOccurred();
                        // goto LABEL_257;
                        // label LABEL_160:
                        NativeSupport.raw(a1);
                        // goto LABEL_161;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_399:
                    v82 = env;
                    if (self.f == 0) {
                        v204 = NativeSupport.raw(a1);
                        // label LABEL_191:
                        v141 = env;
                        if ((NativeSupport.raw(a1, v204, Pl.class)) == 0) {
                            v223 = v204 instanceof Pl;
                            // goto LABEL_314;
                        }
                        // goto LABEL_193;
                        // goto LABEL_160;
                    }
                    v83 = NativeSupport.raw(a1, self, self.f);
                    if (v83 == 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(91018, v431))) != 0) {
                        // label LABEL_82:
                        v85 = env;
                        v86 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_236;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_236;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_236;
                        }
                        v90 = Integer.valueOf();
                        v86[0] = v90;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_236;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_236;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_236;
                        }
                        v94 = Long.valueOf();
                        v86[1] = v94;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_236;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_236;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_236;
                        }
                        v98 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_236;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_236;
                        }
                        v100 = v98.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_236;
                        }
                        // label LABEL_99:
                        self.Q = v100;
                        // goto LABEL_18;
                        // goto LABEL_236;
                        v328 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_99;
                        // label LABEL_236:
                        v222 = NativeSupport.exceptionOccurred();
                        // goto LABEL_312;
                        // goto LABEL_395;
                        // label LABEL_311:
                        v222 = NativeSupport.raw(a1);
                        // goto LABEL_312;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_236;
                    }
                    if (lookup == 0) {
                        // goto LABEL_236;
                    }
                    v262 = Object.lookup();
                    // goto LABEL_236;
                    v85 = env;
                    if (Class.class == 0) {
                        // goto LABEL_311;
                    }
                    v315 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v85 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_311;
                    }
                    NativeSupport.raw(a1, v315, 0, MethodHandles.Lookup.class);
                    v85 = env;
                    if (String.class == 0) {
                        // goto LABEL_311;
                    }
                    NativeSupport.raw(a1, v315, 1, String.class);
                    v85 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_311;
                    }
                    NativeSupport.raw(a1, v315, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_236;
                    }
                    v321 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    // goto LABEL_236;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_236;
                    }
                    v236 = env;
                    NativeSupport.raw(a1, aBxes);
                    v262.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_236;
                    }
                    v328 = env;
                    v433 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v85 = env;
                    if (Class.class == 0) {
                        // goto LABEL_311;
                    }
                    v331 = NativeSupport.raw(a1, 2, Class.class, 0);
                    v331[0] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_236;
                    }
                    v328 = env;
                    v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v331[1] = v337;
                    if (MethodType.class == 0) {
                        // goto LABEL_236;
                    }
                    v339 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    v85 = env;
                    if (Object.class == 0) {
                        // goto LABEL_311;
                    }
                    v341 = NativeSupport.raw(a1, 3, Object.class, 0, v331, v321);
                    v341[0] = v262;
                    v341[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                    v341[2] = v339;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_236;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_236;
                    }
                    v431 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_236;
                    }
                    v431 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_236;
                    }
                    v347 = NewGlobalRef(v431);
                    v431 = sub_46EF4360ED20(a1, 91018, v347);
                    // goto LABEL_82;
                    // label LABEL_395:
                    v222 = NativeSupport.raw(a1);
                    // label LABEL_312:
                    v265 = env;
                    v223 = NativeSupport.raw(a1, v222, Pl.class);
                    // label LABEL_314:
                    if (v223 != 0) {
                        if (((int)(NativeSupport.raw(91019, v431))) == 0) {
                            v363 = Object.lookup();
                            return;
                            v365 = new Class[3];
                            v365[0] = MethodHandles.Lookup.class;
                            v365[1] = String.class;
                            v365[2] = MethodType.class;
                            v372 = MethodType.methodType();
                            return;
                            v363.findStatic();
                            return;
                            v377 = new Class[3];
                            v380 = env;
                            NativeSupport.raw(a1, v377, 0, Object.class);
                            v377[1] = Long.TYPE;
                            v377[2] = Long.TYPE;
                            v388 = MethodType.methodType();
                            v390 = new Object[3];
                            v390[0] = v363;
                            v390[1] = "\u00e1";
                            v390[2] = v388;
                            v431 = InternalUtil.invokeMethodHandle();
                            v431 = InternalUtil.spreadOf();
                            v396 = NewGlobalRef(v431);
                            v431 = sub_46EF4360ED20(a1, 91019, v396);
                        }
                        v350 = new Object[3];
                        v350[0] = v222;
                        v356 = Long.valueOf();
                        v350[1] = v356;
                        v357 = Long.valueOf();
                        v350[2] = v357;
                        v278 = InternalUtil.invokeSpread();
                        if (v278 == 0) {
                            // goto LABEL_327;
                        }
                        // goto LABEL_257;
                    }
                    // label LABEL_161:
                    Throw(v222);
                    return;
                    // label LABEL_328:
                    NativeSupport.raw(a1);
                    // goto LABEL_161;
                    // label LABEL_369:
                    v222 = NativeSupport.raw(a1);
                    // goto LABEL_312;
                    v204 = NativeSupport.exceptionOccurred();
                    // goto LABEL_191;
                    // goto LABEL_159;
                }
                // label LABEL_240:
                v78 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_159;
                // label LABEL_242:
                v169 = NativeSupport.raw(a1);
                // goto LABEL_243;
                // goto LABEL_159;
                // label LABEL_133:
                v139 = NativeSupport.exceptionOccurred();
                v141 = env;
                if (Pl.class == 0) {
                    // goto LABEL_160;
                }
                if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
                    v143 = v139 instanceof Pl;
                    // goto LABEL_245;
                }
                // goto LABEL_144;
                v144 = NativeSupport.raw(a1);
            } else {
                v144 = NativeSupport.exceptionOccurred();
            }
            v141 = env;
            if (Pl.class == 0) {
                // goto LABEL_160;
            }
            if ((NativeSupport.raw(a1, v144, Pl.class)) == 0) {
                v147 = env;
                // label LABEL_141:
                v143 = NativeSupport.raw(a1, v144, Pl.class);
                // label LABEL_245:
                if (v143 == 0) {
                    // goto LABEL_161;
                }
                // goto LABEL_246;
            }
            // label LABEL_144:
            if (((int)(NativeSupport.raw(91012, v431))) != 0) {
                // goto LABEL_145;
            }
            if (Object.class == 0) {
                // goto LABEL_159;
            }
            if (lookup == 0) {
                // goto LABEL_159;
            }
            v171 = Object.lookup();
            // goto LABEL_159;
            v154 = env;
            if (Class.class == 0) {
                // goto LABEL_183;
            }
            v173 = NativeSupport.raw(a1, 3, Class.class, 0);
            v154 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v173, 0, MethodHandles.Lookup.class);
            v154 = env;
            if (String.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v173, 1, String.class);
            v154 = env;
            if (MethodType.class == 0) {
                // goto LABEL_183;
            }
            NativeSupport.raw(a1, v173, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_159;
            }
            v180 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            // goto LABEL_159;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_159;
            }
            v182 = env;
            if (self.findStatic == 0) {
                v169 = NativeSupport.raw(a1);
                // goto LABEL_243;
            }
            v418 = NativeSupport.raw(a1, "d");
            v171.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            if (Pl.class == 0) {
                // goto LABEL_364;
            }
            v187 = env;
            v188 = NativeSupport.raw(a1, 3, Class.class, 0, v418, v180);
            v187 = env;
            NativeSupport.raw(a1, v188, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            v193 = env;
            if (Long.TYPE == 0) {
                v200 = NativeSupport.raw(a1);
                // goto LABEL_381;
            }
            v195 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v188[1] = v195;
            v188[2] = Long.TYPE;
            // label LABEL_182:
            // label LABEL_381:
            v147 = env;
            // goto LABEL_141;
            v187 = env;
            v400 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
            v400[0] = v171;
            v400[1] = "\u00e1";
            v400[2] = v199;
            v431 = InternalUtil.invokeMethodHandle();
            v431 = InternalUtil.spreadOf();
            v406 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 91012, v406);
            // label LABEL_145:
            v154 = env;
            v155 = NativeSupport.raw(a1, 3, Object.class, 0);
            v155[0] = v200;
            v161 = Long.valueOf();
            v155[1] = v161;
            v162 = Long.valueOf();
            v155[2] = v162;
            v166 = InternalUtil.invokeSpread();
            v168 = env;
            if (NativeSupport.hasException()) {
                v169 = NativeSupport.raw(a1);
                // label LABEL_243:
                v265 = env;
                if (Pl.class == 0) {
                    // goto LABEL_328;
                }
                v143 = NativeSupport.raw(a1, v169, Pl.class);
                // goto LABEL_245;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v166 == 0) {
                    // goto LABEL_240;
                }
                Throw(v166);
            }
            // label LABEL_159:
            v169 = NativeSupport.exceptionOccurred();
            // goto LABEL_243;
            // label LABEL_183:
            v169 = NativeSupport.raw(a1);
            // goto LABEL_243;
            // goto LABEL_182;
            v200 = NativeSupport.raw(a1);
            // goto LABEL_381;
        }
        // label LABEL_18:
        if (((int)(NativeSupport.raw(91020, v431))) == 0) {
            v103 = Object.lookup();
            return;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v112 = MethodType.methodType();
            return;
            v103.findStatic();
            v121 = new Class[2];
            v121[0] = Integer.TYPE;
            v121[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v103;
            v130[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v130[2] = v128;
            v431 = InternalUtil.invokeMethodHandle();
            v431 = InternalUtil.spreadOf();
            v136 = NewGlobalRef(v431);
            v431 = sub_46EF4360ED20(a1, 91020, v136);
        }
        v22 = new Object[2];
        v26 = Integer.valueOf();
        v22[0] = v26;
        v30 = Long.valueOf();
        v22[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v36 = v34.intValue();
        self.f = v36;
    }

    // native EA: 0x46ef371d4cd0  ((La/oV;)Z)
    // lift confidence: low
    public boolean N(oV arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x5, CallStaticObjectMethodA x1, ExceptionCheck x332, ExceptionClear x53, ExceptionOccurred x102, GetLongField x2, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x71, IsInstanceOf x47, NewGlobalRef x31, NewObjectArray x122, NewStringUTF x62, PopLocalFrame x3, SetObjectArrayElement x350, Throw x20, ThrowNew x26
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef371e89d0  ((La/Pg;)Z)
    // lift confidence: low
    public boolean n(Pg arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x5, CallStaticObjectMethodA x1, ExceptionCheck x273, ExceptionClear x39, ExceptionOccurred x65, GetLongField x1, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x58, IsInstanceOf x30, NewGlobalRef x25, NewObjectArray x101, NewStringUTF x50, PopLocalFrame x2, SetObjectArrayElement x286, Throw x17, ThrowNew x19
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef371f8800  (()I)
    // lift confidence: low
    public int G() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v23;
            long v28;
            long v29;
            long v30;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v46;
            long v49;
            long v51;
            long v58;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v89;
            long v90;
            long v92;
            long v95;
            long v96;
            long v98;
            long v102;
            long v103;
            long v104;
            long v106;
            long v108;
            long v109;
            byte v113;
            long v116;
            long v117;
            long v123;
            long v124;
            long v128;
            long v130;
            long v131;
            long v133;
            long v140;
            long v145;
            long v154;
            long v156;
            long v162;
            long v169;
            long v170;
            long v171;
            long v176;
            long v177;
            long v183;
            long v184;
            long v188;
            long v190;
            long v191;
            long v194;
            long v198;
            long v200;
            long v206;
            long v207;
            long v212;
            long v214;
            long v217;
            long v218;
            long v220;
            long v221;
            int v226;
            int v231;
            long v234;
            long v238;
            long v242;
            long v246;
            int v252;
            long v255;
            long v257;
            long v264;
            long v273;
            long v278;
            long v280;
            long v286;
            long v288;
            long v292;
            long v296;
            long v300;
            long v303;
            long v306;
            long v310;
            long v312;
            long v318;
            long v319;
            long v324;
            long v326;
            long v329;
            long v330;
            long v333;
            long v334;
            long v340;
            long v341;
            long v345;
            long v347;
            long v348;
            long v350;
            long v353;
            long v357;
            long v359;
            long v365;
            long v366;
            long v371;
            long v373;
            long v376;
            long v377;
            long v380;
            long v382;
            long v389;
            long v394;
            long v403;
            long v405;
            long v412;
            long v413;
            long v417;
            long v419;
            long v421;
            long v424;
            long v428;
            long v430;
            long v436;
            long v437;
            long v442;
            long v444;
            long v447;
            long v448;
            long v451;
            long v453;
            long v460;
            long v465;
            long v474;
            long v476;
            long v486;
            long v488;
            long v490;
            long v492;
            long v494;
            long v496;
            long v502;
            long v506;
            long v512;
            long v517;
            long v520;
            long v525;
            long v531;
            long v533;
            long v535;
            long v540;
            long v542;
            long v548;
            long v550;
            long v556;
            long v560;
            long v566;
            long v571;
            long v573;
            long v575;
            long v578;
            long v586;
            long v587;
            Object[] v588 = new Object[5];
            long v591;
            long v592;
            long v594;

        v8 = CF0.a ^ 0x38D25467D668;
        if (((int)(NativeSupport.raw(91085, v586))) == 0) {
            v49 = Object.lookup();
            return 0;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            v49.findStatic();
            v66 = new Class[2];
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            v75 = MethodType.methodType();
            v77 = new Object[3];
            v77[0] = v49;
            v77[1] = "\u00e1";
            v77[2] = v75;
            v586 = InternalUtil.invokeMethodHandle();
            v586 = InternalUtil.spreadOf();
            v83 = NewGlobalRef(v586);
            v586 = sub_46EF4360ED20(a1, 91085, v83);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v587 = (int)(v20.booleanValue());
        if (v587 == 0) {
            // goto LABEL_68;
            v89 = env;
            if (NullPointerException.class == 0) {
                v90 = NativeSupport.raw(a1);
                v92 = env;
                if (Pl.class == 0) {
                    // goto LABEL_212;
                }
                if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                    v113 = v90 instanceof Pl;
                    // label LABEL_115:
                    if (v113 == 0) {
                        // goto LABEL_460;
                    }
                    // goto LABEL_116;
                }
                // label LABEL_87:
                if (((int)(NativeSupport.raw(91086, v586))) != 0) {
                    // label LABEL_88:
                    v95 = env;
                    if (Object.class == 0) {
                        v104 = NativeSupport.raw(a1);
                        // goto LABEL_113;
                    }
                    v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v96[0] = v90;
                    // label LABEL_94:
                    v104 = NativeSupport.exceptionOccurred();
                    // label LABEL_113:
                    v33 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_459;
                    }
                    v113 = NativeSupport.raw(a1, v104, Pl.class);
                    // goto LABEL_115;
                    v102 = v98.method();
                    v96[1] = v102;
                    v103 = Boolean.class.method();
                    v96[2] = v103;
                    v417 = InternalUtil.invokeSpread();
                    if (v417 != 0) {
                        Throw();
                    } else {
                        v488 = env;
                        if (NullPointerException.class == 0) {
                            v104 = NativeSupport.raw(a1);
                            // goto LABEL_113;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_94;
                    // goto LABEL_104;
                }
                if (Object.class == 0) {
                    // goto LABEL_104;
                }
                if (lookup == 0) {
                    // goto LABEL_104;
                }
                v108 = Object.lookup();
                // goto LABEL_104;
                v190 = env;
                if (Class.class == 0) {
                    // goto LABEL_337;
                }
                v191 = NativeSupport.raw(a1, 3, Class.class, 0);
                v190 = env;
                // label LABEL_337:
                v109 = NativeSupport.raw(a1);
                // goto LABEL_105;
                NativeSupport.raw(a1, v191, 2, v194);
                if (methodType == 0) {
                    // goto LABEL_104;
                }
                v198 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_104;
                }
                // goto LABEL_104;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_104;
                }
                v200 = env;
                if (self.findStatic == 0) {
                    v109 = NativeSupport.raw(a1);
                    // goto LABEL_105;
                }
                v571 = NativeSupport.raw(a1, "d");
                v108.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_104:
                    v109 = NativeSupport.exceptionOccurred();
                    // label LABEL_105:
                    v33 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_459;
                    }
                    if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                        // goto LABEL_460;
                    }
                    // goto LABEL_116;
                }
                if (Pl.class == 0) {
                    // goto LABEL_480;
                }
                v206 = env;
                v207 = NativeSupport.raw(a1, 3, Class.class, 0, v571, v198, MethodHandles.Lookup.class, v586);
                v206 = env;
                NativeSupport.raw(a1, v207, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_204;
                }
                v212 = env;
                if (Long.TYPE == 0) {
                    v218 = NativeSupport.raw(a1);
                    // goto LABEL_503;
                }
                v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v207[1] = v214;
                v207[2] = Long.TYPE;
                // label LABEL_204:
                // label LABEL_503:
                if ((v218 instanceof Pl) == 0) {
                    // goto LABEL_565;
                }
                // label LABEL_117:
                if (((int)(NativeSupport.raw(91087, v586))) != 0) {
                    // goto LABEL_118;
                }
                // label LABEL_134:
                v131 = NativeSupport.exceptionOccurred();
                // label LABEL_316:
                v33 = env;
                if (Pl.class == 0) {
                    // goto LABEL_459;
                }
                if ((NativeSupport.raw(a1, v131, Pl.class)) == 0) {
                    // goto LABEL_460;
                }
                // label LABEL_318:
                // goto LABEL_319;
                v116 = env;
                if (Class.class == 0) {
                    // goto LABEL_315;
                }
                v303 = NativeSupport.raw(a1, 3, Class.class, 0);
                v116 = env;
                // label LABEL_315:
                v131 = NativeSupport.raw(a1);
                // goto LABEL_316;
                NativeSupport.raw(a1, v303, 2, v306);
                if (methodType == 0) {
                    // goto LABEL_134;
                }
                v310 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                // goto LABEL_134;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_134;
                }
                v312 = env;
                if (self.findStatic == 0) {
                    v131 = NativeSupport.raw(a1);
                    // goto LABEL_316;
                }
                v573 = NativeSupport.raw(a1, "d");
                v130.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (Pl.class == 0) {
                    // goto LABEL_480;
                }
                v318 = env;
                v319 = NativeSupport.raw(a1, 3, Class.class, 0, v573, v310, MethodHandles.Lookup.class);
                v318 = env;
                NativeSupport.raw(a1, v319, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_314;
                }
                v324 = env;
                if (Long.TYPE == 0) {
                    v330 = NativeSupport.raw(a1);
                    // goto LABEL_514;
                }
                v326 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v319[1] = v326;
                v319[2] = Long.TYPE;
                // label LABEL_314:
                // label LABEL_514:
                if ((v330 instanceof Pl) == 0) {
                    // goto LABEL_565;
                }
                // label LABEL_319:
                if (((int)(NativeSupport.raw(91088, v586))) != 0) {
                    // goto LABEL_320;
                }
                // label LABEL_336:
                v348 = NativeSupport.exceptionOccurred();
                // label LABEL_358:
                v33 = env;
                if (Pl.class == 0) {
                    // goto LABEL_459;
                }
                if ((NativeSupport.raw(a1, v348, Pl.class)) == 0) {
                    // goto LABEL_460;
                }
                // goto LABEL_360;
                v333 = env;
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v350 = NativeSupport.raw(a1, 3, Class.class, 0);
                v333 = env;
                // label LABEL_357:
                v348 = NativeSupport.raw(a1);
                // goto LABEL_358;
                NativeSupport.raw(a1, v350, 2, v353);
                if (methodType == 0) {
                    // goto LABEL_336;
                }
                v357 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                // goto LABEL_336;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_336;
                }
                v359 = env;
                if (self.findStatic == 0) {
                    v348 = NativeSupport.raw(a1);
                    // goto LABEL_358;
                }
                v575 = NativeSupport.raw(a1, "d");
                v347.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_336;
                }
                v365 = env;
                v366 = NativeSupport.raw(a1, 3, Class.class, 0, v575, v357, MethodHandles.Lookup.class);
                v365 = env;
                NativeSupport.raw(a1, v366, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_356;
                }
                v371 = env;
                if (Long.TYPE == 0) {
                    v377 = NativeSupport.raw(a1);
                    // goto LABEL_552;
                }
                v373 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v366[1] = v373;
                v366[2] = Long.TYPE;
                // label LABEL_356:
                // label LABEL_552:
                if ((v377 instanceof Pl) == 0) {
                    // goto LABEL_565;
                }
                // label LABEL_361:
                if (((int)(NativeSupport.raw(91089, v586))) == 0) {
                    v380 = Object.lookup();
                    return 0;
                    v382 = new Class[3];
                    v382[0] = MethodHandles.Lookup.class;
                    v382[1] = String.class;
                    v382[2] = MethodType.class;
                    v389 = MethodType.methodType();
                    return 0;
                    v380.findStatic();
                    return 0;
                    v394 = new Class[3];
                    v394[0] = Object.class;
                    v394[1] = Long.TYPE;
                    v394[2] = Long.TYPE;
                    v403 = MethodType.methodType();
                    v405 = new Object[3];
                    v405[0] = v380;
                    v405[1] = "\u00e1";
                    v405[2] = v403;
                    v586 = InternalUtil.invokeMethodHandle();
                    v586 = InternalUtil.spreadOf();
                    v162 = NewGlobalRef(v586);
                    // goto LABEL_160;
                }
                // label LABEL_29:
                v35 = new Object[3];
                v35[0] = v377;
                v40 = Long.valueOf();
                v35[1] = v40;
                v41 = Long.valueOf();
                v35[2] = v41;
                v45 = InternalUtil.invokeSpread();
                if (v45 == 0) {
                    // goto LABEL_472;
                }
                v46 = env;
                // label LABEL_461:
                NativeSupport.raw(a1);
                return 0;
                v365 = env;
                v550 = NativeSupport.raw(a1, 3, Object.class, 0, v366);
                v550[0] = v347;
                v550[1] = "\u00e1";
                v550[2] = v376;
                v586 = InternalUtil.invokeMethodHandle();
                v586 = InternalUtil.spreadOf();
                v556 = NewGlobalRef(v586);
                v586 = sub_46EF4360ED20(a1, 91088, v556);
                // label LABEL_320:
                v333 = env;
                v334 = NativeSupport.raw(a1, 3, Object.class, 0);
                v334[0] = v45;
                v340 = Long.valueOf();
                v334[1] = v340;
                v341 = Long.valueOf();
                v334[2] = v341;
                v345 = InternalUtil.invokeSpread();
                if (v345 != 0) {
                    Throw();
                } else {
                    v492 = env;
                    if (NullPointerException.class == 0) {
                        v348 = NativeSupport.raw(a1);
                        // goto LABEL_358;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_336;
                // goto LABEL_357;
                // goto LABEL_356;
                v377 = NativeSupport.raw(a1);
                // goto LABEL_552;
                // label LABEL_480:
                NativeSupport.exceptionOccurred();
                // goto LABEL_213;
                v318 = env;
                v506 = NativeSupport.raw(a1, 3, Object.class, 0, v319);
                v506[0] = v130;
                v506[1] = "\u00e1";
                v506[2] = v329;
                v586 = InternalUtil.invokeMethodHandle();
                v586 = InternalUtil.spreadOf();
                v512 = NewGlobalRef(v586);
                v586 = sub_46EF4360ED20(a1, 91087, v512);
                // label LABEL_118:
                v116 = env;
                v117 = NativeSupport.raw(a1, 3, Object.class, 0);
                v117[0] = v345;
                v123 = Long.valueOf();
                v117[1] = v123;
                v124 = Long.valueOf();
                v117[2] = v124;
                v128 = InternalUtil.invokeSpread();
                if (v128 != 0) {
                    Throw();
                } else {
                    v490 = env;
                    if (NullPointerException.class == 0) {
                        v131 = NativeSupport.raw(a1);
                        // goto LABEL_316;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_134;
                // goto LABEL_315;
                // goto LABEL_314;
                v330 = NativeSupport.raw(a1);
                // goto LABEL_514;
                v206 = env;
                v496 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
                v496[0] = v108;
                v496[1] = "\u00e1";
                v496[2] = v217;
                v586 = InternalUtil.invokeMethodHandle();
                v586 = InternalUtil.spreadOf();
                v502 = NewGlobalRef(v586);
                v586 = sub_46EF4360ED20(a1, 91086, v502);
                // goto LABEL_88;
                // goto LABEL_204;
                v218 = NativeSupport.raw(a1);
                // goto LABEL_503;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_68:
            if (v128.v == 0) {
                // goto LABEL_162;
            }
            if (self == 0) {
                v220 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_464;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_207:
                    v221 = NativeSupport.exceptionOccurred();
                    // goto LABEL_208;
                }
            }
            if (CF0.class == 0) {
                // goto LABEL_207;
            }
            if (self.v == 0) {
                // goto LABEL_207;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (String.class == 0) {
                // goto LABEL_207;
            }
            if (self.isBlank == 0) {
                // goto LABEL_207;
            }
            if (self.v != 0) {
                v587 = (int)(self.v.isBlank());
                if (((int)v587) != 0) {
                }
                // label LABEL_162:
                if (Object.class == 0) {
                    // goto LABEL_169;
                }
                // goto LABEL_169;
                if (Long.class == 0) {
                    // goto LABEL_169;
                }
                if (Long.class == 0) {
                    // goto LABEL_169;
                }
                v169 = env;
                if (Long.valueOf != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    v170 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] CF0.a ^ 0x2DC36462CD65[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_169;
                    }
                    if (CF0.class == 0) {
                        // goto LABEL_169;
                    }
                    if (self.i == 0) {
                        // goto LABEL_169;
                    }
                    v587 = self.i(CF0.a ^ 0x2DC36462CD65);
                    v23 = 0 + 250;
                    if (((int)v587) == 0) {
                    }
                    // goto LABEL_18;
                    // goto LABEL_169;
                    v486 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_169:
                    v171 = NativeSupport.exceptionOccurred();
                    // goto LABEL_170;
                    v171 = NativeSupport.raw(a1);
                } else {
                    v171 = NativeSupport.raw(a1);
                }
                // label LABEL_170:
                v92 = env;
                if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                    if ((v171 instanceof Pl) == 0) {
                        // goto LABEL_460;
                    }
                    // label LABEL_429:
                    // goto LABEL_430;
                }
                if (((int)(NativeSupport.raw(91090, v586))) != 0) {
                    // label LABEL_173:
                    v176 = env;
                    v177 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v177[0] = v171;
                    v183 = Long.valueOf();
                    v177[1] = v183;
                    v184 = Long.valueOf();
                    v177[2] = v184;
                    v188 = InternalUtil.invokeSpread();
                    if (v188 != 0) {
                        Throw();
                    } else {
                        v494 = env;
                        if (NullPointerException.class == 0) {
                            v413 = NativeSupport.raw(a1);
                            // goto LABEL_427;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_395;
                    // goto LABEL_426;
                }
                // label LABEL_395:
                v413 = NativeSupport.exceptionOccurred();
                // label LABEL_427:
                v33 = env;
                if (Pl.class == 0) {
                    // goto LABEL_459;
                }
                if ((NativeSupport.raw(a1, v413, Pl.class)) == 0) {
                    // goto LABEL_460;
                }
                // goto LABEL_429;
                v176 = env;
                if (Class.class == 0) {
                    // goto LABEL_426;
                }
                v421 = NativeSupport.raw(a1, 3, Class.class, 0);
                v176 = env;
                // label LABEL_426:
                v413 = NativeSupport.raw(a1);
                // goto LABEL_427;
                NativeSupport.raw(a1, v421, 2, v424);
                if (methodType == 0) {
                    // goto LABEL_395;
                }
                v428 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_395;
                }
                // goto LABEL_395;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_395;
                }
                v430 = env;
                if (self.findStatic == 0) {
                    v413 = NativeSupport.raw(a1);
                    // goto LABEL_427;
                }
                v578 = NativeSupport.raw(a1, "d");
                v412.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_395;
                }
                v436 = env;
                v437 = NativeSupport.raw(a1, 3, Class.class, 0, v578, v428, MethodHandles.Lookup.class, v586);
                v436 = env;
                NativeSupport.raw(a1, v437, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_425:
                    v448 = NativeSupport.exceptionOccurred();
                    // goto LABEL_563;
                }
                v442 = env;
                if (Long.TYPE == 0) {
                    v448 = NativeSupport.raw(a1);
                    // goto LABEL_563;
                }
                v444 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v437[1] = v444;
                v437[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_425;
                }
                v447 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                v436 = env;
                v560 = NativeSupport.raw(a1, 3, Object.class, 0, v437);
                v560[0] = v412;
                v560[1] = "\u00e1";
                v560[2] = v447;
                v586 = InternalUtil.invokeMethodHandle();
                v586 = InternalUtil.spreadOf();
                v566 = NewGlobalRef(v586);
                v586 = sub_46EF4360ED20(a1, 91090, v566);
                // goto LABEL_173;
                // goto LABEL_425;
                v448 = NativeSupport.raw(a1);
                // label LABEL_563:
                if ((v448 instanceof Pl) != 0) {
                    // label LABEL_430:
                    if (((int)(NativeSupport.raw(91091, v586))) == 0) {
                        v451 = Object.lookup();
                        return 0;
                        v453 = new Class[3];
                        v453[0] = MethodHandles.Lookup.class;
                        v453[1] = String.class;
                        v453[2] = MethodType.class;
                        v460 = MethodType.methodType();
                        return 0;
                        v451.findStatic();
                        return 0;
                        v465 = new Class[3];
                        v465[0] = Object.class;
                        v465[1] = Long.TYPE;
                        v465[2] = Long.TYPE;
                        v474 = MethodType.methodType();
                        v476 = new Object[3];
                        v476[0] = v451;
                        v476[1] = "\u00e1";
                        v476[2] = v474;
                        v586 = InternalUtil.invokeMethodHandle();
                        v586 = InternalUtil.spreadOf();
                        v162 = NewGlobalRef(v586);
                        // label LABEL_160:
                        v586 = sub_46EF4360ED20(a1, 91091, v162);
                        // goto LABEL_29;
                    }
                    // goto LABEL_29;
                }
                // label LABEL_565:
                v46 = env;
                // goto LABEL_461;
                // goto LABEL_480;
                // label LABEL_212:
                NativeSupport.raw(a1);
                // label LABEL_213:
                // goto LABEL_460;
                // goto LABEL_207;
            }
            v220 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_207;
            // label LABEL_464:
            v221 = NativeSupport.raw(a1);
            // label LABEL_208:
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_212;
            }
            if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
                if ((v221 instanceof Pl) == 0) {
                    // goto LABEL_460;
                }
                // label LABEL_360:
                // goto LABEL_361;
            }
            // goto LABEL_318;
            v90 = NativeSupport.exceptionOccurred();
            v92 = env;
            if (Pl.class == 0) {
                // goto LABEL_212;
            }
            if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                if ((v90 instanceof Pl) == 0) {
                    // goto LABEL_460;
                }
                // label LABEL_116:
                // goto LABEL_117;
            }
            // goto LABEL_87;
        }
        // label LABEL_18:
        if (Object.class == 0) {
            // goto LABEL_25;
        }
        // goto LABEL_25;
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        if (Long.class == 0) {
            // goto LABEL_25;
        }
        v28 = env;
        if (Long.valueOf == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_26;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        v29 = NativeSupport.raw(a1, Long.class, Long.valueOf);
        // [invalid target] CF0.a ^ 0x51BC51A1565D[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_25;
        }
        if (CF0.class == 0) {
            // goto LABEL_25;
        }
        if (self.B == 0) {
            // goto LABEL_25;
        }
        if (v90 == 0) {
            v419 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_25;
            v30 = NativeSupport.raw(a1);
            // label LABEL_26:
            v33 = env;
            if ((NativeSupport.raw(a1, v30, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(91092, v586))) != 0) {
                    // goto LABEL_29;
                }
                v106 = Object.lookup();
                return 0;
                v133 = new Class[3];
                v133[0] = MethodHandles.Lookup.class;
                v133[1] = String.class;
                v133[2] = MethodType.class;
                v140 = MethodType.methodType();
                return 0;
                v106.findStatic();
                return 0;
                v145 = new Class[3];
                v145[0] = Object.class;
                v145[1] = Long.TYPE;
                v145[2] = Long.TYPE;
                v154 = MethodType.methodType();
                v156 = new Object[3];
                v156[0] = v106;
                v156[1] = "\u00e1";
                v156[2] = v154;
                v586 = InternalUtil.invokeMethodHandle();
                v586 = InternalUtil.spreadOf();
                v162 = NewGlobalRef(v586);
                // goto LABEL_160;
            }
            // label LABEL_460:
            v46 = env;
            // goto LABEL_461;
            // label LABEL_459:
            NativeSupport.raw(a1);
            // goto LABEL_460;
        }
        v587 = v30.B(0xFA310103681EA343);
        if (NativeSupport.hasException()) {
            // label LABEL_25:
            v30 = NativeSupport.exceptionOccurred();
            // goto LABEL_26;
        }
        if (v587 != 0) {
            return 0;
        }
        v226 = 0 + 1000;
        if (((int)v587) == 0) {
        }
        v587 = 0;
        return 0;
        v231 = CF0.a ^ 0x6BACF158AF88;
        v231[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_472;
        }
        if (((int)(NativeSupport.raw(91093, v586))) == 0) {
            v592 = Object.lookup();
            v517 = new Class[3];
            v520 = env;
            NativeSupport.raw(a1, v517, 0, MethodHandles.Lookup.class);
            v517[1] = String.class;
            v517[2] = MethodType.class;
            v525 = MethodType.methodType();
            v591 = v592.findStatic();
            v531 = env;
            v594 = NativeSupport.raw(a1, Integer.class);
            v533 = new Class[2];
            v535 = env;
            NativeSupport.raw(a1, v533, 0, Integer.TYPE);
            v533[1] = Long.TYPE;
            v540 = MethodType.methodType();
            v542 = new Object[3];
            v542[0] = v592;
            v542[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v542[2] = v540;
            v586 = InternalUtil.invokeMethodHandle();
            v586 = InternalUtil.spreadOf();
            v548 = NewGlobalRef(v586);
            v586 = sub_46EF4360ED20(a1, 91093, v548);
        }
        v234 = new Object[2];
        v238 = Integer.valueOf();
        v234[0] = v238;
        v242 = Long.valueOf();
        v234[1] = v242;
        v246 = InternalUtil.invokeSpread();
        v587 = (((int)(self.T(CF0.a ^ 0x6BACF158AF88))) * ((int)(v246.intValue()))) + v587;
        v252 = CF0.a ^ 0x472E90138C;
        v252[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(91095, v586))) == 0) {
            v255 = Object.lookup();
            return 0;
            v257 = new Class[3];
            v257[0] = MethodHandles.Lookup.class;
            v257[1] = String.class;
            v257[2] = MethodType.class;
            v264 = MethodType.methodType();
            return 0;
            v255.findStatic();
            v273 = new Class[2];
            v273[0] = Integer.TYPE;
            v273[1] = Long.TYPE;
            v278 = MethodType.methodType();
            v280 = new Object[3];
            v280[0] = v255;
            v280[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v280[2] = v278;
            v586 = InternalUtil.invokeMethodHandle();
            v586 = InternalUtil.spreadOf();
            v286 = NewGlobalRef(v586);
            v586 = sub_46EF4360ED20(a1, 91095, v286);
        }
        v288 = new Object[2];
        v292 = Integer.valueOf();
        v288[0] = v292;
        v296 = Long.valueOf();
        v288[1] = v296;
        v300 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef371ff1b0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean G(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            int v36;
            int v37;
            int v51;
            int v54;
            byte v64;
            boolean v67;
            long v69;
            long v71;
            long v78;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v107;
            long v109;
            byte v111;
            long v113;
            long v117;
            long v120;
            long v121;
            long v127;
            long v128;
            long v132;
            long v134;
            long v135;
            long v137;
            long v138;
            byte v140;
            long v142;
            long v147;
            long v148;
            long v152;
            long v155;
            long v157;
            long v164;
            long v169;
            long v178;
            long v180;
            long v186;
            long v188;
            long v189;
            long v192;
            long v196;
            long v198;
            long v204;
            long v205;
            long v210;
            long v212;
            long v215;
            long v216;
            long v218;
            long v225;
            long v229;
            long v230;
            long v236;
            long v237;
            long v241;
            long v243;
            long v244;
            byte v245;
            long v247;
            long v250;
            long v254;
            long v256;
            long v262;
            long v263;
            long v268;
            long v270;
            long v273;
            long v274;
            long v277;
            long v282;
            long v283;
            long v287;
            long v289;
            long v291;
            long v298;
            long v303;
            long v312;
            long v314;
            long v320;
            long v323;
            long v325;
            long v326;
            long v329;
            long v330;
            long v336;
            long v337;
            long v341;
            long v343;
            long v344;
            long v346;
            long v353;
            long v355;
            long v360;
            long v361;
            long v367;
            long v369;
            long v372;
            long v374;
            long v380;
            long v383;
            long v388;
            long v389;
            long v393;
            long v395;
            long v397;
            long v404;
            long v409;
            long v418;
            long v420;
            long v426;
            long v428;
            long v430;
            long v436;
            long v440;
            long v446;
            long v449;
            long v451;
            long v454;
            long v456;
            long v459;
            long v463;
            long v464;
            long v465;
            long v466;
            int v473;

        v465 = 1;
        if (arg0 == 0) {
            // goto LABEL_204;
        }
        if (arg0.length <= 1) {
            // goto LABEL_205;
        }
        if (Long.class == 0) {
            // goto LABEL_207;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_205;
        }
        if (Long.class == 0) {
            // goto LABEL_207;
        }
        if (self.longValue == 0) {
            // goto LABEL_207;
        }
        if (arg0[1] == 0) {
            // label LABEL_204:
            // label LABEL_205:
            if (NullPointerException.class == 0) {
                // goto LABEL_207;
            }
            // label LABEL_206:
            // goto LABEL_207;
        }
        v464 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (CF0.class == 0) {
            // goto LABEL_207;
        }
        if (CF0.a == 0) {
            // goto LABEL_207;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        v18 = CF0.a ^ v464;
        if (((int)(NativeSupport.raw(91103, v466))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_207;
            }
            if (lookup == 0) {
                // goto LABEL_207;
            }
            v69 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            // goto LABEL_207;
            if (Class.class == 0) {
                // goto LABEL_207;
            }
            v71 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            v71[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_207;
            }
            v71[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_207;
            }
            v71[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_207;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            if (self.findStatic == 0) {
                // goto LABEL_207;
            }
            v69.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (Boolean.class == 0) {
                // goto LABEL_207;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_207;
            }
            if (Class.class == 0) {
                // goto LABEL_207;
            }
            v86 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_207;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_207;
            }
            v92 = GetStaticObjectField(Long.class);
            v86[0] = v92;
            v86[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_207;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (Object.class == 0) {
                // goto LABEL_207;
            }
            v97 = new Object[3];
            v97[0] = v69;
            v97[1] = "\u00e1";
            v97[2] = v95;
            if (InternalUtil.class == 0) {
                // goto LABEL_207;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_207;
            }
            v466 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_207;
            }
            v466 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            v103 = NewGlobalRef(v466);
            v466 = sub_46EF4360ED20(a1, 91103, v103);
        }
        if (Object.class == 0) {
            // goto LABEL_207;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_207;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_207;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_207;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_207;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (Boolean.class == 0) {
            // goto LABEL_207;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_207;
        }
        v463 = (int)(v30.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        v464 = v463;
        if (v463 == 0) {
            if (self == 0) {
                v113 = env;
                if (NullPointerException.class == 0) {
                    v107 = NativeSupport.raw(a1);
                    v117 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_441;
                    }
                    if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                        v140 = v107 instanceof Pl;
                        // goto LABEL_190;
                    }
                    // goto LABEL_161;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_155;
                }
            }
            if (self.o == 0) {
                // goto LABEL_148;
            }
            v464 = 0;
            if (self == 0) {
                v218 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_270;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_260;
                }
            }
            if (CF0.class == 0) {
                // goto LABEL_269;
            }
            if (self.o == 0) {
                // goto LABEL_269;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_260;
            }
            if (List.class == 0) {
                // goto LABEL_269;
            }
            if (self.isEmpty == 0) {
                // goto LABEL_269;
            }
            if (self.o != 0) {
                v463 = (int)(self.o.isEmpty());
                if (((int)v463) != 0) {
                    // goto LABEL_148;
                }
                // goto LABEL_27;
                // goto LABEL_361;
                // label LABEL_260:
                v107 = NativeSupport.exceptionOccurred();
                v109 = env;
                if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                    if ((v107 instanceof Pl) == 0) {
                        // goto LABEL_441;
                    }
                    // label LABEL_317:
                    // goto LABEL_318;
                }
                // goto LABEL_273;
                // goto LABEL_287;
            }
            v218 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_269:
            v225 = NativeSupport.exceptionOccurred();
            // goto LABEL_271;
            // label LABEL_270:
            v225 = NativeSupport.raw(a1);
            // label LABEL_271:
            v109 = env;
            if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
                v245 = v225 instanceof Pl;
                // label LABEL_316:
                if (v245 == 0) {
                    // goto LABEL_441;
                }
                // goto LABEL_317;
            }
            // label LABEL_273:
            if (((int)(NativeSupport.raw(91110, v466))) != 0) {
                // goto LABEL_274;
            }
            // label LABEL_292:
            v244 = NativeSupport.exceptionOccurred();
            // label LABEL_314:
            v137 = env;
            if (Pl.class == 0) {
                // goto LABEL_440;
            }
            v245 = NativeSupport.raw(a1, v244, Pl.class);
            // goto LABEL_316;
            v229 = env;
            if (Class.class == 0) {
                // goto LABEL_313;
            }
            v247 = NativeSupport.raw(a1, 3, Class.class, 0);
            v229 = env;
            // label LABEL_313:
            v244 = NativeSupport.raw(a1);
            // goto LABEL_314;
            NativeSupport.raw(a1, v247, 2, v250);
            if (methodType == 0) {
                // goto LABEL_292;
            }
            v254 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_292;
            }
            // goto LABEL_292;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_292;
            }
            v256 = env;
            if (self.findStatic == 0) {
                v244 = NativeSupport.raw(a1);
                // goto LABEL_314;
            }
            v456 = NativeSupport.raw(a1, "d");
            v243.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_292;
            }
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            v262 = env;
            v263 = NativeSupport.raw(a1, 3, Class.class, 0, v456, v254);
            v262 = env;
            NativeSupport.raw(a1, v263, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_312;
            }
            v268 = env;
            if (Long.TYPE == 0) {
                v274 = NativeSupport.raw(a1);
                // goto LABEL_493;
            }
            v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v263[1] = v270;
            v263[2] = Long.TYPE;
            // label LABEL_312:
            // label LABEL_493:
            if ((v274 instanceof Pl) == 0) {
                // goto LABEL_501;
            }
            // label LABEL_318:
            if (((int)(NativeSupport.raw(91112, v466))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_207;
                }
                if (lookup == 0) {
                    // goto LABEL_207;
                }
                v289 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                // goto LABEL_207;
                if (Class.class == 0) {
                    // goto LABEL_207;
                }
                v291 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_207;
                }
                v291[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_207;
                }
                v291[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_207;
                }
                v291[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_207;
                }
                v298 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                // goto LABEL_207;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_207;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_207;
                }
                v289.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                // goto LABEL_207;
                if (Class.class == 0) {
                    // goto LABEL_207;
                }
                v303 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_207;
                }
                v303[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_207;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_207;
                }
                v303[1] = Long.TYPE;
                v303[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_207;
                }
                v312 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                if (Object.class == 0) {
                    // goto LABEL_207;
                }
                v314 = new Object[3];
                v314[0] = v289;
                v314[1] = "\u00e1";
                v314[2] = v312;
                if (InternalUtil.class == 0) {
                    // goto LABEL_207;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_207;
                }
                v466 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_207;
                }
                v466 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                v320 = NewGlobalRef(v466);
                v466 = sub_46EF4360ED20(a1, 91112, v320);
            }
            if (Object.class == 0) {
                // goto LABEL_207;
            }
            v277 = new Object[3];
            v277[0] = v274;
            if (Long.class == 0) {
                // goto LABEL_207;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_207;
            }
            v282 = Long.valueOf();
            v277[1] = v282;
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            v283 = Long.valueOf();
            v277[2] = v283;
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_207;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_207;
            }
            v287 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            // goto LABEL_328;
            v262 = env;
            v440 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
            v440[0] = v243;
            v440[1] = "\u00e1";
            v440[2] = v273;
            v466 = InternalUtil.invokeMethodHandle();
            v466 = InternalUtil.spreadOf();
            v446 = NewGlobalRef(v466);
            v466 = sub_46EF4360ED20(a1, 91110, v446);
            // label LABEL_274:
            v229 = env;
            v230 = NativeSupport.raw(a1, 3, Object.class, 0);
            v230[0] = v287;
            v236 = Long.valueOf();
            v230[1] = v236;
            v237 = Long.valueOf();
            v230[2] = v237;
            v241 = InternalUtil.invokeSpread();
            if (v241 != 0) {
                Throw();
            } else {
                v428 = env;
                if (NullPointerException.class == 0) {
                    v244 = NativeSupport.raw(a1);
                    // goto LABEL_314;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_292;
            // goto LABEL_313;
            // goto LABEL_312;
            v274 = NativeSupport.raw(a1);
            // goto LABEL_493;
            // label LABEL_287:
            NativeSupport.raw(a1);
            // goto LABEL_288;
            // label LABEL_155:
            v107 = NativeSupport.exceptionOccurred();
            v109 = env;
            if (Pl.class == 0) {
                // goto LABEL_287;
            }
            if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                if ((v107 instanceof Pl) == 0) {
                    // goto LABEL_441;
                }
                // goto LABEL_191;
            }
            // goto LABEL_161;
            v107 = NativeSupport.exceptionOccurred();
            v109 = env;
            if (Pl.class == 0) {
                // goto LABEL_287;
            }
            if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                v111 = v107 instanceof Pl;
                // label LABEL_181:
                if (v111 == 0) {
                    // goto LABEL_441;
                }
                // goto LABEL_191;
            }
            // label LABEL_161:
            if (((int)(NativeSupport.raw(91104, v466))) != 0) {
                // label LABEL_162:
                v120 = env;
                if (Object.class != 0) {
                    v121 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v121[0] = v107;
                    v127 = Long.valueOf();
                    v121[1] = v127;
                    v128 = Long.valueOf();
                    v121[2] = v128;
                    v132 = InternalUtil.invokeSpread();
                    if (v132 != 0) {
                        Throw();
                    } else {
                        v323 = env;
                        if (NullPointerException.class == 0) {
                            v135 = NativeSupport.raw(a1);
                            // goto LABEL_179;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_178;
                    v138 = NativeSupport.exceptionOccurred();
                } else {
                    v138 = NativeSupport.raw(a1);
                }
                v137 = env;
                if (Pl.class == 0) {
                    // goto LABEL_440;
                }
                v140 = NativeSupport.raw(a1, v138, Pl.class);
                // label LABEL_190:
                if (v140 == 0) {
                    // goto LABEL_441;
                }
                // label LABEL_191:
                // label LABEL_192:
                if (((int)(NativeSupport.raw(91107, v466))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_207;
                    }
                    if (lookup == 0) {
                        // goto LABEL_207;
                    }
                    v155 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    // goto LABEL_207;
                    if (Class.class == 0) {
                        // goto LABEL_207;
                    }
                    v157 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_207;
                    }
                    v157[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_207;
                    }
                    v157[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_207;
                    }
                    v157[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_207;
                    }
                    v164 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    // goto LABEL_207;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_207;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_207;
                    }
                    v155.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    // goto LABEL_207;
                    if (Class.class == 0) {
                        // goto LABEL_207;
                    }
                    v169 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_207;
                    }
                    v169[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_207;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_207;
                    }
                    v169[1] = Long.TYPE;
                    v169[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_207;
                    }
                    v178 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_207;
                    }
                    v180 = new Object[3];
                    v180[0] = v155;
                    v180[1] = "\u00e1";
                    v180[2] = v178;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_207;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_207;
                    }
                    v466 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_207;
                    }
                    v466 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    v186 = NewGlobalRef(v466);
                    v466 = sub_46EF4360ED20(a1, 91107, v186);
                }
                if (Object.class == 0) {
                    // goto LABEL_207;
                }
                v142 = new Object[3];
                v142[0] = v138;
                if (Long.class == 0) {
                    // goto LABEL_207;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_207;
                }
                v147 = Long.valueOf();
                v142[1] = v147;
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                v148 = Long.valueOf();
                v142[2] = v148;
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_207;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_207;
                }
                v152 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                if (v152 != 0) {
                    // goto LABEL_203;
                }
                // goto LABEL_204;
            }
            if (Object.class == 0) {
                // goto LABEL_178;
            }
            if (lookup == 0) {
                // goto LABEL_178;
            }
            v134 = Object.lookup();
            // goto LABEL_178;
            v188 = env;
            if (Class.class == 0) {
                // goto LABEL_265;
            }
            v189 = NativeSupport.raw(a1, 3, Class.class, 0);
            v188 = env;
            // label LABEL_265:
            v135 = NativeSupport.raw(a1);
            // goto LABEL_179;
            NativeSupport.raw(a1, v189, 2, v192);
            if (methodType == 0) {
                // goto LABEL_178;
            }
            v196 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            // goto LABEL_178;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_178;
            }
            v198 = env;
            if (self.findStatic == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_179;
            }
            v454 = NativeSupport.raw(a1, "d");
            v134.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_178:
                v135 = NativeSupport.exceptionOccurred();
                // label LABEL_179:
                v137 = env;
                if (Pl.class == 0) {
                    // goto LABEL_440;
                }
                v111 = NativeSupport.raw(a1, v135, Pl.class);
                // goto LABEL_181;
            }
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            v204 = env;
            v205 = NativeSupport.raw(a1, 3, Class.class, 0, v454, v196);
            v204 = env;
            NativeSupport.raw(a1, v205, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_257;
            }
            v210 = env;
            if (Long.TYPE == 0) {
                v216 = NativeSupport.raw(a1);
                // goto LABEL_482;
            }
            v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v205[1] = v212;
            v205[2] = Long.TYPE;
            // label LABEL_257:
            // label LABEL_482:
            if ((v216 instanceof Pl) == 0) {
                // goto LABEL_501;
            }
            // goto LABEL_192;
            v204 = env;
            v430 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
            v430[0] = v134;
            v430[1] = "\u00e1";
            v430[2] = v215;
            v466 = InternalUtil.invokeMethodHandle();
            v466 = InternalUtil.spreadOf();
            v436 = NewGlobalRef(v466);
            v466 = sub_46EF4360ED20(a1, 91104, v436);
            // goto LABEL_162;
            // goto LABEL_257;
            v216 = NativeSupport.raw(a1);
            // goto LABEL_482;
        }
        if (self == 0) {
            // label LABEL_361:
            if (NullPointerException.class == 0) {
                // goto LABEL_207;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
        }
        // label LABEL_27:
        if (CF0.class == 0) {
            // goto LABEL_207;
        }
        if (self.o == 0) {
            // goto LABEL_207;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (List.class == 0) {
            // goto LABEL_207;
        }
        if (self.iterator == 0) {
            // goto LABEL_207;
        }
        if (v216.o == 0) {
            // goto LABEL_329;
        }
        v463 = v216.o.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (Iterator.class == 0) {
            // goto LABEL_207;
        }
        v473 = -(v18 != 0);
        if (v18 <= 0) {
            v36 = -(v18 != 0);
        }
        v37 = -(v18 != 1);
        if (v18 <= 0) {
        }
        do {
            if (self.hasNext == 0) {
                break;
            }
            if (v463 == 0) {
                // goto LABEL_329;
            }
            v463 = (int)(v463.hasNext());
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v463) == 0) {
                v463 = __PAIR64__((int)(v18 >>> 32), v36);
                if (v18 <= 0) {
                    // label LABEL_61:
                    if (0 >= 0xFF) {
                        // goto LABEL_64;
                    }
                    v54 = 0 + 1;
                    // goto LABEL_65;
                }
                // label LABEL_148:
                v463 = 1;
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_149;
            }
            while (1) {
                if (Iterator.class == 0) {
                    // goto LABEL_207;
                }
                if (self.next == 0) {
                    // goto LABEL_207;
                }
                if (v463 == 0) {
                    // goto LABEL_329;
                }
                v463 = v463.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_207;
                }
                if (PP.class == 0) {
                    // goto LABEL_207;
                }
                if ((v463 instanceof PP) == 0) {
                    // goto LABEL_330;
                }
                v464 = v463;
                if (v463 != 0) {
                    // goto LABEL_69;
                }
                if (v463 != 0) {
                    // label LABEL_69:
                    if (PP.class == 0) {
                        // goto LABEL_207;
                    }
                    if (self.V == 0) {
                        // goto LABEL_207;
                    }
                    if (v463 == 0) {
                        // goto LABEL_329;
                    }
                    v463 = v463.V();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_207;
                    }
                    if (v18 > 0) {
                        v464 = v463;
                        if ((v463 == 0) && (v463 == 0)) {
                            v54 = 0 + 1;
                            if (v54 >= 0x100) {
                                v463 = *((&0) + 1);
                                // goto LABEL_64;
                            }
                            // goto LABEL_104;
                        }
                    }
                    if (String.class == 0) {
                        // goto LABEL_369;
                    }
                    if (self.isBlank == 0) {
                        // goto LABEL_369;
                    }
                    if (v463 != 0) {
                        v463 = (int)(v463.isBlank());
                        if (v18 <= 0) {
                            v464 = v463;
                            if (v463 == 0) {
                                // goto LABEL_102;
                            }
                        } else {
                            if (v463 == 0) {
                                if (((int)v463) != 0) {
                                    v463 = 0;
                                    v464 = 1;
                                    v54 = 0 + 1;
                                    if (v54 >= 0x100) {
                                        // goto LABEL_64;
                                    }
                                    // goto LABEL_104;
                                }
                                v465 = 0;
                                if (arg0 == 0) {
                                    // goto LABEL_394;
                                }
                                if ((((int)v465) >= arg0.length) || (((int)v465) < 0)) {
                                } else {
                                    v464 = arg0[v465];
                                    if (Pg.class == 0) {
                                        // goto LABEL_207;
                                    }
                                    v64 = v464 instanceof Pg;
                                    if (v64 != 0) {
                                        if (PP.class == 0) {
                                            // goto LABEL_207;
                                        }
                                        if (self.H == 0) {
                                            // goto LABEL_207;
                                        }
                                        if (v463 != 0) {
                                            v463 = v463.H(v464);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_207;
                                            }
                                            v464 = 0;
                                            // label LABEL_102:
                                            v67 = ((int)v463) == 0;
                                            v463 = 0;
                                            if (v67) {
                                                v54 = 0 + 1;
                                                if (v54 >= 0x100) {
                                                    // goto LABEL_64;
                                                }
                                                // label LABEL_104:
                                                // goto LABEL_65;
                                            }
                                            // goto LABEL_391;
                                        }
                                        // label LABEL_394:
        }
                                }
                                // label LABEL_330:
                                if (ClassCastException.class == 0) {
                                    // goto LABEL_207;
                                }
                                // goto LABEL_206;
                            }
                            v464 = v463;
                        }
                        // label LABEL_391:
                        if (0 == 0) {
                            return false;
                        }
                        // label LABEL_149:
                        PopLocalFrame(0);
                        return false;
                        // label LABEL_369:
                        v326 = NativeSupport.exceptionOccurred();
                    } else {
                        v325 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_369;
                        v326 = NativeSupport.raw(a1);
                    }
                    v137 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_440;
                    }
                    if ((NativeSupport.raw(a1, v326, Pl.class)) == 0) {
                        // goto LABEL_441;
                    }
                    if (((int)(NativeSupport.raw(91122, v466))) != 0) {
                        // goto LABEL_373;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_389;
                    }
                    if (lookup == 0) {
                        // goto LABEL_389;
                    }
                    v343 = Object.lookup();
                    // goto LABEL_389;
                    v329 = env;
                    if (Class.class == 0) {
                        // goto LABEL_425;
                    }
                    v346 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v329 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_425;
                    }
                    NativeSupport.raw(a1, v346, 0, MethodHandles.Lookup.class);
                    v329 = env;
                    if (String.class == 0) {
                        // goto LABEL_425;
                    }
                    NativeSupport.raw(a1, v346, 1, String.class);
                    v329 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_425;
                    }
                    NativeSupport.raw(a1, v346, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_389;
                    }
                    v353 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_389;
                    }
                    // goto LABEL_389;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_389;
                    }
                    v355 = env;
                    if (self.findStatic == 0) {
                        v344 = NativeSupport.raw(a1);
                        // goto LABEL_426;
                    }
                    v459 = NativeSupport.raw(a1, "d");
                    v343.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_389;
                    }
                    v360 = env;
                    if (Class.class == 0) {
                        // goto LABEL_498;
                    }
                    v361 = NativeSupport.raw(a1, 3, Class.class, 0, v459, v353);
                    v360 = env;
                    if (Object.class == 0) {
                        // goto LABEL_498;
                    }
                    NativeSupport.raw(a1, v361, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_423;
                    }
                    v367 = env;
                    if (Long.TYPE != 0) {
                        v369 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v361[1] = v369;
                        v361[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (v372 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_423:
                            v380 = NativeSupport.exceptionOccurred();
                        } else {
                            v360 = env;
                            v374 = NativeSupport.raw(a1, 3, Object.class, 0, v361);
                            v374[0] = v343;
                            v374[1] = "\u00e1";
                            v374[2] = v372;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_423;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_423;
                            }
                            v466 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_423;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_423;
                            }
                            v466 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_423;
                            }
                            v451 = NewGlobalRef(v466);
                            v466 = sub_46EF4360ED20(a1, 91122, v451);
                            // label LABEL_373:
                            v329 = env;
                            v330 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v330[0] = v326;
                            v336 = Long.valueOf();
                            v330[1] = v336;
                            v337 = Long.valueOf();
                            v330[2] = v337;
                            v341 = InternalUtil.invokeSpread();
                            if (v341 != 0) {
                                Throw();
                                // goto LABEL_389;
                            }
                            v449 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_389;
                            v344 = NativeSupport.raw(a1);
                            // label LABEL_426:
                            v137 = env;
                            if ((NativeSupport.raw(a1, v344, Pl.class)) != 0) {
                                // goto LABEL_429;
                            }
                            // label LABEL_441:
                            Throw(v344);
                            // goto LABEL_207;
                            // label LABEL_440:
                            NativeSupport.raw(a1);
                            // goto LABEL_441;
                            // label LABEL_389:
                            v344 = NativeSupport.exceptionOccurred();
                            // goto LABEL_426;
                            // label LABEL_425:
                            v344 = NativeSupport.raw(a1);
                            // goto LABEL_426;
                            // label LABEL_498:
                            v380 = NativeSupport.raw(a1);
                        }
                    } else {
                        v380 = NativeSupport.raw(a1);
                    }
                    if ((v380 instanceof Pl) != 0) {
                        // label LABEL_429:
                        if (((int)(NativeSupport.raw(91124, v466))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_207;
                            }
                            if (lookup == 0) {
                                // goto LABEL_207;
                            }
                            v395 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_207;
                            }
                            // goto LABEL_207;
                            if (Class.class == 0) {
                                // goto LABEL_207;
                            }
                            v397 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_207;
                            }
                            v397[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_207;
                            }
                            v397[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_207;
                            }
                            v397[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_207;
                            }
                            v404 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_207;
                            }
                            // goto LABEL_207;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_207;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_207;
                            }
                            v395.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_207;
                            }
                            // goto LABEL_207;
                            if (Class.class == 0) {
                                // goto LABEL_207;
                            }
                            v409 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_207;
                            }
                            v409[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_207;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_207;
                            }
                            v409[1] = Long.TYPE;
                            v409[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_207;
                            }
                            v418 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_207;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_207;
                            }
                            v420 = new Object[3];
                            v420[0] = v395;
                            v420[1] = "\u00e1";
                            v420[2] = v418;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_207;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_207;
                            }
                            v466 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_207;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_207;
                            }
                            v466 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_207;
                            }
                            v426 = NewGlobalRef(v466);
                            v466 = sub_46EF4360ED20(a1, 91124, v426);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_207;
                        }
                        v383 = new Object[3];
                        v383[0] = v380;
                        if (Long.class == 0) {
                            // goto LABEL_207;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_207;
                        }
                        v388 = Long.valueOf();
                        v383[1] = v388;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_207;
                        }
                        v389 = Long.valueOf();
                        v383[2] = v389;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_207;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_207;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_207;
                        }
                        v393 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_207;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_207;
                        }
                        // label LABEL_328:
                        if (v393 == 0) {
                            // label LABEL_329:
                            // goto LABEL_330;
                        }
                        // label LABEL_203:
                        Throw();
                        // goto LABEL_207;
                    }
                    // label LABEL_501:
                    Throw(v380);
                    // goto LABEL_207;
                    // label LABEL_424:
                    v107 = NativeSupport.exceptionOccurred();
                    // label LABEL_288:
                    // goto LABEL_441;
                }
                v463 = 0;
                if (v18 > 0) {
                    break;
                }
                if (0 < 0xFF) {
                    v51 = 0 + 1;
                    // label LABEL_60:
                    v463 = __PAIR64__((int)(v18 >>> 32), v473);
                    // goto LABEL_61;
                }
                if (((int)v463) == 0) {
                    // goto LABEL_60;
                }
            }
            if (v51 < 0xFF) {
                v54 = v51 + 1;
                // goto LABEL_65;
            }
            // label LABEL_64:
            // label LABEL_65:
        } while (Iterator.class != 0);
        // label LABEL_207:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef372046c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean i(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            byte v27;
            long v29;
            long v30;
            long v32;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v46;
            long v48;
            long v51;
            long v57;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v85;
            long v88;
            long v89;
            long v95;
            long v98;
            long v100;
            long v102;
            long v103;
            long v105;
            long v106;
            byte v110;
            long v112;
            long v114;
            long v117;
            long v121;
            long v123;
            long v128;
            long v129;
            long v134;
            long v136;
            long v140;
            long v141;
            long v143;
            long v145;
            long v147;
            long v154;
            long v159;
            long v162;
            long v170;
            long v172;
            long v178;
            long v182;
            long v186;
            long v192;
            long v193;
            long v197;
            long v198;
            long v203;
            long v205;
            long v212;
            long v217;
            long v220;
            long v228;
            long v230;
            long v240;
            long v241;
            long v247;
            long v248;
            long v252;
            long v254;
            long v255;
            long v257;
            long v259;
            long v262;
            long v266;
            long v268;
            long v273;
            long v274;
            long v279;
            long v281;
            long v285;
            long v286;
            long v289;
            long v291;
            long v298;
            long v303;
            long v306;
            long v314;
            long v316;
            long v323;
            long v325;
            long v327;
            long v333;
            long v336;
            long v342;
            long v344;
            long v350;
            long v357;

        if (arg0 == 0) {
            // goto LABEL_180;
        }
        if (arg0.length <= 0) {
            // goto LABEL_181;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_181;
        }
        if (arg0[0] == 0) {
            // label LABEL_180:
            // label LABEL_181:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(91099, v357))) == 0) {
            v46 = Object.lookup();
            return false;
            v48 = new Class[3];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v57 = MethodType.methodType();
            v46.findStatic();
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v46;
            v74[1] = "\u00e1";
            v74[2] = v72;
            v357 = InternalUtil.invokeMethodHandle();
            v357 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v357);
            v357 = sub_46EF4360ED20(a1, 91099, v80);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.booleanValue();
        if (v27 == 0) {
            // goto LABEL_39;
        }
        // goto LABEL_26;
        v29 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_84;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_26:
        v29 = env;
        v30 = NativeSupport.raw(a1, self, self.d);
        if (v30 == 0) {
            return false;
        }
        // goto LABEL_31;
        v32 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_31:
        v32 = env;
        v33 = NativeSupport.raw(a1, self, self.d);
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (sj.class == 0) {
            // goto LABEL_162;
        }
        if (self.g == 0) {
            // goto LABEL_162;
        }
        if (v33 != 0) {
            v35 = v33.g();
            if (v35 == 0) {
                return false;
            }
            // label LABEL_39:
            // goto LABEL_40;
            v37 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_165;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_40:
            v37 = env;
            v38 = NativeSupport.raw(a1, self, self.d);
            if (NativeSupport.hasException()) {
                // goto LABEL_101;
            }
            if (sj.class == 0) {
                // goto LABEL_101;
            }
            if (self.g == 0) {
                // goto LABEL_101;
            }
            if (v38 != 0) {
                v40 = v38.g();
                if (NativeSupport.hasException()) {
                    // goto LABEL_101;
                }
                if (String.class == 0) {
                    // goto LABEL_101;
                }
                if (self.isBlank == 0) {
                    // goto LABEL_101;
                }
                if (v40 != 0) {
                    v40.isBlank();
                    return false;
                    // goto LABEL_101;
                }
            }
            v37 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_101;
            // label LABEL_165:
            v105 = NativeSupport.raw(a1);
            // label LABEL_166:
            v143 = env;
            if ((NativeSupport.raw(a1, v105, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(91111, v357))) != 0) {
                    // goto LABEL_169;
                }
                v203 = Object.lookup();
                return false;
                v205 = new Class[3];
                v205[0] = MethodHandles.Lookup.class;
                v205[1] = String.class;
                v205[2] = MethodType.class;
                v212 = MethodType.methodType();
                return false;
                v203.findStatic();
                return false;
                v217 = new Class[3];
                v220 = env;
                NativeSupport.raw(a1, v217, 0, Object.class);
                v217[1] = Long.TYPE;
                v217[2] = Long.TYPE;
                v228 = MethodType.methodType();
                v230 = new Object[3];
                v230[0] = v203;
                v230[1] = "\u00e1";
                v230[2] = v228;
                v357 = InternalUtil.invokeMethodHandle();
                v357 = InternalUtil.spreadOf();
                v178 = NewGlobalRef(v357);
                // label LABEL_212:
                v357 = sub_46EF4360ED20(a1, 91111, v178);
                // goto LABEL_169;
            }
            // label LABEL_289:
            v198 = env;
            // goto LABEL_290;
            // label LABEL_288:
            NativeSupport.raw(a1);
            // goto LABEL_289;
            // label LABEL_101:
            v105 = NativeSupport.exceptionOccurred();
            // goto LABEL_166;
            // goto LABEL_162;
        }
        v32 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_162;
        // label LABEL_215:
        v182 = NativeSupport.raw(a1);
        // label LABEL_216:
        v85 = env;
        if ((NativeSupport.raw(a1, v182, Pl.class)) == 0) {
            if ((v182 instanceof Pl) == 0) {
                // goto LABEL_289;
            }
            // goto LABEL_259;
        }
        if (((int)(NativeSupport.raw(91105, v357))) != 0) {
            // label LABEL_219:
            v240 = env;
            v241 = NativeSupport.raw(a1, 3, Object.class, 0);
            v241[0] = v182;
            v247 = Long.valueOf();
            v241[1] = v247;
            v248 = Long.valueOf();
            v241[2] = v248;
            v252 = InternalUtil.invokeSpread();
            v254 = env;
            if (NativeSupport.hasException()) {
                v255 = NativeSupport.raw(a1);
                // label LABEL_257:
                v143 = env;
                if (Pl.class == 0) {
                    // goto LABEL_288;
                }
                if ((NativeSupport.raw(a1, v255, Pl.class)) == 0) {
                    // goto LABEL_289;
                }
                // label LABEL_259:
                if (((int)(NativeSupport.raw(91108, v357))) != 0) {
                    // goto LABEL_169;
                }
                v289 = Object.lookup();
                return false;
                v291 = new Class[3];
                v291[0] = MethodHandles.Lookup.class;
                v291[1] = String.class;
                v291[2] = MethodType.class;
                v298 = MethodType.methodType();
                return false;
                v289.findStatic();
                return false;
                v303 = new Class[3];
                v306 = env;
                NativeSupport.raw(a1, v303, 0, Object.class);
                v303[1] = Long.TYPE;
                v303[2] = Long.TYPE;
                v314 = MethodType.methodType();
                v316 = new Object[3];
                v316[0] = v289;
                v316[1] = "\u00e1";
                v316[2] = v314;
                v357 = InternalUtil.invokeMethodHandle();
                v357 = InternalUtil.spreadOf();
                v178 = NewGlobalRef(v357);
                // goto LABEL_212;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v252 != 0) {
                    Throw(v252);
                } else {
                    v325 = env;
                    if (NullPointerException.class == 0) {
                        v255 = NativeSupport.raw(a1);
                        // goto LABEL_257;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_236:
            v255 = NativeSupport.exceptionOccurred();
            // goto LABEL_257;
            // goto LABEL_256;
        }
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        if (lookup == 0) {
            // goto LABEL_236;
        }
        v257 = Object.lookup();
        // goto LABEL_236;
        v240 = env;
        if (Class.class == 0) {
            // goto LABEL_256;
        }
        v259 = NativeSupport.raw(a1, 3, Class.class, 0);
        v240 = env;
        // label LABEL_256:
        v255 = NativeSupport.raw(a1);
        // goto LABEL_257;
        NativeSupport.raw(a1, v259, 2, v262);
        if (methodType == 0) {
            // goto LABEL_236;
        }
        v266 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        // goto LABEL_236;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_236;
        }
        v268 = env;
        if (self.findStatic == 0) {
            v255 = NativeSupport.raw(a1);
            // goto LABEL_257;
        }
        v350 = NativeSupport.raw(a1, "d");
        v257.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_236;
        }
        v273 = env;
        v274 = NativeSupport.raw(a1, 3, Class.class, 0, v350, v266);
        v273 = env;
        NativeSupport.raw(a1, v274, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_255:
            v286 = NativeSupport.exceptionOccurred();
            // goto LABEL_325;
        }
        v279 = env;
        if (Long.TYPE == 0) {
            v286 = NativeSupport.raw(a1);
            // goto LABEL_325;
        }
        v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v274[1] = v281;
        v274[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_255;
        }
        v285 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_255;
        }
        v273 = env;
        v336 = NativeSupport.raw(a1, 3, Object.class, 0, v274);
        v336[0] = v257;
        v336[1] = "\u00e1";
        v336[2] = v285;
        v357 = InternalUtil.invokeMethodHandle();
        v357 = InternalUtil.spreadOf();
        v342 = NewGlobalRef(v357);
        v357 = sub_46EF4360ED20(a1, 91105, v342);
        // goto LABEL_219;
        // goto LABEL_255;
        v286 = NativeSupport.raw(a1);
        // label LABEL_325:
        if ((v286 instanceof Pl) == 0) {
            // goto LABEL_289;
        }
        // goto LABEL_259;
        // label LABEL_300:
        v197 = NativeSupport.exceptionOccurred();
        // goto LABEL_179;
        // label LABEL_230:
        NativeSupport.raw(a1);
        // goto LABEL_289;
        // label LABEL_162:
        v182 = NativeSupport.exceptionOccurred();
        // goto LABEL_216;
        // goto LABEL_83;
        // label LABEL_84:
        v82 = NativeSupport.raw(a1);
        // goto LABEL_85;
        // label LABEL_83:
        v82 = NativeSupport.exceptionOccurred();
        // label LABEL_85:
        v85 = env;
        if (Pl.class == 0) {
            // goto LABEL_230;
        }
        if ((NativeSupport.raw(a1, v82, Pl.class)) == 0) {
            v106 = env;
            // label LABEL_103:
            v110 = NativeSupport.raw(a1, v82, Pl.class);
            // goto LABEL_130;
        }
        if (((int)(NativeSupport.raw(91100, v357))) != 0) {
            // goto LABEL_88;
        }
        if (Object.class == 0) {
            // goto LABEL_107;
        }
        if (lookup == 0) {
            // goto LABEL_107;
        }
        v112 = Object.lookup();
        // goto LABEL_107;
        v88 = env;
        if (Class.class == 0) {
            // goto LABEL_127;
        }
        v114 = NativeSupport.raw(a1, 3, Class.class, 0);
        v88 = env;
        // label LABEL_127:
        v103 = NativeSupport.raw(a1);
        // goto LABEL_128;
        NativeSupport.raw(a1, v114, 2, v117);
        if (methodType == 0) {
            // goto LABEL_107;
        }
        v121 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        // goto LABEL_107;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_107;
        }
        v123 = env;
        if (self.findStatic == 0) {
            v103 = NativeSupport.raw(a1);
            // goto LABEL_128;
        }
        v344 = NativeSupport.raw(a1, "d");
        v112.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (Pl.class == 0) {
            // goto LABEL_300;
        }
        v128 = env;
        if (Class.class == 0) {
            // goto LABEL_314;
        }
        v129 = NativeSupport.raw(a1, 3, Class.class, 0, v344, v121);
        v128 = env;
        if (Object.class == 0) {
            // goto LABEL_314;
        }
        NativeSupport.raw(a1, v129, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_126;
        }
        v134 = env;
        if (Long.TYPE == 0) {
            v141 = NativeSupport.raw(a1);
            // goto LABEL_315;
        }
        v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v129[1] = v136;
        v129[2] = Long.TYPE;
        // label LABEL_126:
        // label LABEL_315:
        v106 = env;
        // goto LABEL_103;
        v128 = env;
        if (Object.class == 0) {
            // label LABEL_314:
            v141 = NativeSupport.raw(a1);
            // goto LABEL_315;
        }
        v327 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
        v327[0] = v112;
        v327[1] = "\u00e1";
        v327[2] = v140;
        if (InternalUtil.class == 0) {
            // goto LABEL_126;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_126;
        }
        v357 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_126;
        }
        v357 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v333 = NewGlobalRef(v357);
        v357 = sub_46EF4360ED20(a1, 91100, v333);
        // label LABEL_88:
        v88 = env;
        if (Object.class == 0) {
            // goto LABEL_127;
        }
        v89 = NativeSupport.raw(a1, 3, Object.class, 0);
        v89[0] = v141;
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_107;
        }
        v95 = Long.valueOf();
        v89[1] = v95;
        // label LABEL_107:
        v103 = NativeSupport.exceptionOccurred();
        // goto LABEL_128;
        v100 = v98.method();
        v102 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v100 != 0) {
                Throw(v100);
            } else {
                v323 = env;
                if (NullPointerException.class == 0) {
                    v103 = NativeSupport.raw(a1);
                    // goto LABEL_128;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_107;
        v103 = NativeSupport.raw(a1);
        // label LABEL_128:
        v143 = env;
        if (Pl.class == 0) {
            // goto LABEL_288;
        }
        v110 = NativeSupport.raw(a1, v103, Pl.class);
        // label LABEL_130:
        if (v110 == 0) {
            // goto LABEL_289;
        }
        if (((int)(NativeSupport.raw(91102, v357))) == 0) {
            v145 = Object.lookup();
            return false;
            v147 = new Class[3];
            v147[0] = MethodHandles.Lookup.class;
            v147[1] = String.class;
            v147[2] = MethodType.class;
            v154 = MethodType.methodType();
            return false;
            v145.findStatic();
            return false;
            v159 = new Class[3];
            v162 = env;
            NativeSupport.raw(a1, v159, 0, Object.class);
            v159[1] = Long.TYPE;
            v159[2] = Long.TYPE;
            v170 = MethodType.methodType();
            v172 = new Object[3];
            v172[0] = v145;
            v172[1] = "\u00e1";
            v172[2] = v170;
            v357 = InternalUtil.invokeMethodHandle();
            v357 = InternalUtil.spreadOf();
            v178 = NewGlobalRef(v357);
            // goto LABEL_212;
        }
        // label LABEL_169:
        v186 = new Object[3];
        v186[0] = v103;
        v192 = Long.valueOf();
        v186[1] = v192;
        v193 = Long.valueOf();
        v186[2] = v193;
        v197 = InternalUtil.invokeSpread();
        if (v197 != 0) {
            // label LABEL_179:
            v198 = env;
            // label LABEL_290:
            NativeSupport.raw(a1, v197);
            return false;
        }
        // goto LABEL_180;
    }

    // native EA: 0x46ef37208140  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean B(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            byte v27;
            long v29;
            long v30;
            long v36;
            long v38;
            long v41;
            long v47;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v80;
            long v81;
            long v83;
            byte v85;
            long v87;
            long v89;
            long v90;
            long v91;
            long v93;
            long v120;
            byte v123;
            long v157;
            long v163;
            long v164;
            long v168;
            long v170;
            long v172;
            long v179;
            long v184;
            long v187;
            long v195;
            long v197;
            long v203;
            long v205;
            long v210;
            long v211;
            long v217;
            long v218;
            long v222;
            long v224;
            long v225;
            long v226;
            byte v230;
            long v232;
            long v234;
            long v237;
            long v241;
            long v243;
            long v248;
            long v249;
            long v254;
            long v256;
            long v260;
            long v261;
            long v360;
            long v376;
            long v419;
            long v432;
            long v433;
            long v441;
            long v447;
            long v462;
            long v473;

        if (arg0 == 0) {
            // goto LABEL_342;
        }
        if (arg0.length <= 0) {
            // goto LABEL_343;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_343;
        }
        if (arg0[0] == 0) {
            // label LABEL_342:
            // label LABEL_343:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(91098, v473))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v47 = MethodType.methodType();
            v36.findStatic();
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v36;
            v64[1] = "\u00e1";
            v64[2] = v62;
            v473 = InternalUtil.invokeMethodHandle();
            v473 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v473);
            v473 = sub_46EF4360ED20(a1, 91098, v70);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = v25.booleanValue();
        if (v27 == 0) {
            // goto LABEL_442;
            v89 = env;
            if (NullPointerException.class == 0) {
                v91 = NativeSupport.raw(a1);
                v93 = env;
                if (Pl.class == 0) {
                    // goto LABEL_414;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    v123 = v91 instanceof Pl;
                    // label LABEL_329:
                    if (v123 == 0) {
                        // goto LABEL_415;
                    }
                    // goto LABEL_330;
                }
                // goto LABEL_100;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_442:
            v72 = env;
            v73 = NativeSupport.raw(a1, self, self.i);
            if (v73 == 0) {
                return false;
            }
            // goto LABEL_69;
            v75 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_196;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_69:
            v75 = env;
            v76 = NativeSupport.raw(a1, self, self.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_192;
            }
            if (PP.class == 0) {
                // goto LABEL_192;
            }
            if (self.V == 0) {
                // goto LABEL_192;
            }
            if (v76 != 0) {
                v78 = v76.V();
                if (v78 == 0) {
                    // goto LABEL_25;
                }
                // goto LABEL_78;
                v80 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_386;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_78:
                v80 = env;
                v81 = NativeSupport.raw(a1, self, self.i);
                if (NativeSupport.hasException()) {
                    // goto LABEL_322;
                }
                if (PP.class == 0) {
                    // goto LABEL_322;
                }
                if (self.V == 0) {
                    // goto LABEL_322;
                }
                if (v81 != 0) {
                    v83 = v81.V();
                    if (v83 != 0) {
                        v85 = v83.isBlank();
                        if (v85 == 0) {
                            return false;
                        }
                        // goto LABEL_25;
                    } else {
                        v432 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v433 = NativeSupport.exceptionOccurred();
                    // goto LABEL_411;
                    // goto LABEL_322;
                }
                v80 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_322;
                // label LABEL_386:
                v360 = NativeSupport.raw(a1);
                // label LABEL_387:
                v93 = env;
                if ((NativeSupport.raw(a1, v360, Pl.class)) == 0) {
                    if ((v360 instanceof Pl) == 0) {
                        // goto LABEL_415;
                    }
                    // goto LABEL_278;
                }
                // goto LABEL_240;
                // label LABEL_414:
                NativeSupport.raw(a1);
                // goto LABEL_415;
                // label LABEL_322:
                v360 = NativeSupport.exceptionOccurred();
                // goto LABEL_387;
                // goto LABEL_192;
            }
            v75 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_192;
            // label LABEL_196:
            v205 = NativeSupport.raw(a1);
            // label LABEL_197:
            v93 = env;
            if (Pl.class == 0) {
                // goto LABEL_414;
            }
            if ((NativeSupport.raw(a1, v205, Pl.class)) == 0) {
                v226 = env;
                // label LABEL_212:
                v230 = NativeSupport.raw(a1, v205, Pl.class);
                // label LABEL_239:
                if (v230 == 0) {
                    // goto LABEL_415;
                }
                // goto LABEL_240;
            }
            if (((int)(NativeSupport.raw(91109, v473))) != 0) {
                // goto LABEL_200;
            }
            if (Object.class == 0) {
                // goto LABEL_216;
            }
            if (lookup == 0) {
                // goto LABEL_216;
            }
            v232 = Object.lookup();
            // goto LABEL_216;
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_236;
            }
            v234 = NativeSupport.raw(a1, 3, Class.class, 0);
            v210 = env;
            // label LABEL_236:
            v225 = NativeSupport.raw(a1);
            // goto LABEL_237;
            NativeSupport.raw(a1, v234, 2, v237);
            if (methodType == 0) {
                // goto LABEL_216;
            }
            v241 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            // goto LABEL_216;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_216;
            }
            v243 = env;
            if (self.findStatic == 0) {
                v225 = NativeSupport.raw(a1);
                // goto LABEL_237;
            }
            v462 = NativeSupport.raw(a1, "d");
            v232.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (Pl.class == 0) {
                // goto LABEL_378;
            }
            v248 = env;
            v249 = NativeSupport.raw(a1, 3, Class.class, 0, v462, v241);
            v248 = env;
            NativeSupport.raw(a1, v249, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            v254 = env;
            if (Long.TYPE == 0) {
                v261 = NativeSupport.raw(a1);
                // goto LABEL_428;
            }
            v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v249[1] = v256;
            v249[2] = Long.TYPE;
            // label LABEL_235:
            // label LABEL_428:
            v226 = env;
            // goto LABEL_212;
            v248 = env;
            v441 = NativeSupport.raw(a1, 3, Object.class, 0, v249);
            v441[0] = v232;
            v441[1] = "\u00e1";
            v441[2] = v260;
            v473 = InternalUtil.invokeMethodHandle();
            v473 = InternalUtil.spreadOf();
            v447 = NewGlobalRef(v473);
            v473 = sub_46EF4360ED20(a1, 91109, v447);
            // label LABEL_200:
            v210 = env;
            v211 = NativeSupport.raw(a1, 3, Object.class, 0);
            v211[0] = v261;
            v217 = Long.valueOf();
            v211[1] = v217;
            v218 = Long.valueOf();
            v211[2] = v218;
            v222 = InternalUtil.invokeSpread();
            v224 = env;
            if (NativeSupport.hasException()) {
                v225 = NativeSupport.raw(a1);
                // label LABEL_237:
                v120 = env;
                if (Pl.class == 0) {
                    // goto LABEL_346;
                }
                v230 = NativeSupport.raw(a1, v225, Pl.class);
                // goto LABEL_239;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v222 != 0) {
                    Throw(v222);
                } else {
                    v419 = env;
                    if (NullPointerException.class == 0) {
                        v225 = NativeSupport.raw(a1);
                        // goto LABEL_237;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_216:
            v225 = NativeSupport.exceptionOccurred();
            // goto LABEL_237;
            // goto LABEL_236;
            // goto LABEL_235;
            v261 = NativeSupport.raw(a1);
            // goto LABEL_428;
            // label LABEL_192:
            v205 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_98;
        }
        // label LABEL_25:
        if (self == 0) {
            v29 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
        }
        if (CF0.class == 0) {
            // label LABEL_93:
            v87 = NativeSupport.exceptionOccurred();
            // goto LABEL_149;
        }
        v29 = env;
        v30 = NativeSupport.raw(a1, self, self.i);
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (PP.class == 0) {
            // goto LABEL_93;
        }
        if (self.i == 0) {
            // goto LABEL_93;
        }
        if (v30 != 0) {
            v30.i();
            return false;
            // goto LABEL_93;
        }
        v29 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_93;
        // label LABEL_148:
        v87 = NativeSupport.raw(a1);
        // label LABEL_149:
        v120 = env;
        if (Pl.class == 0) {
            // goto LABEL_346;
        }
        if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
            // label LABEL_415:
            v376 = env;
            // goto LABEL_416;
        }
        if (((int)(NativeSupport.raw(91120, v473))) == 0) {
            v170 = Object.lookup();
            return false;
            v172 = new Class[3];
            v172[0] = MethodHandles.Lookup.class;
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v179 = MethodType.methodType();
            return false;
            v170.findStatic();
            return false;
            v184 = new Class[3];
            v187 = env;
            NativeSupport.raw(a1, v184, 0, Object.class);
            v184[1] = Long.TYPE;
            v184[2] = Long.TYPE;
            v195 = MethodType.methodType();
            v197 = new Object[3];
            v197[0] = v170;
            v197[1] = "\u00e1";
            v197[2] = v195;
            v473 = InternalUtil.invokeMethodHandle();
            v473 = InternalUtil.spreadOf();
            v203 = NewGlobalRef(v473);
            v473 = sub_46EF4360ED20(a1, 91120, v203);
        }
        v157 = new Object[3];
        v157[0] = v87;
        v163 = Long.valueOf();
        v157[1] = v163;
        v164 = Long.valueOf();
        v157[2] = v164;
        v168 = InternalUtil.invokeSpread();
        // goto LABEL_340;
    }

    // native EA: 0x46ef3720cd70  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int T(Object[] arg0) {
            long v8;
            byte v9;
            long v12;
            long v18;
            long v23;
            long v24;
            long v25;
            long v29;
            byte v31;
            long v33;
            long v34;
            long v36;
            long v37;
            int v39;
            long v43;
            byte v47;
            int v49;
            long v52;
            int v57;
            long v60;
            byte v62;
            int v64;
            int v69;
            int v74;
            long v83;
            long v86;
            long v91;
            long v98;
            long v104;
            long v107;
            long v109;
            long v115;
            long v117;
            long v118;
            long v120;
            long v123;
            long v124;
            long v130;
            long v131;
            long v135;
            long v137;
            long v138;
            long v141;
            long v142;
            byte v146;
            long v148;
            long v150;
            long v153;
            long v157;
            long v159;
            long v164;
            long v165;
            long v170;
            long v172;
            long v176;
            long v177;
            long v180;
            long v186;
            long v187;
            long v191;
            long v193;
            long v195;
            long v202;
            long v207;
            long v210;
            long v218;
            long v220;
            long v226;
            long v228;
            long v230;
            long v232;
            long v233;
            long v239;
            long v240;
            long v244;
            long v246;
            long v247;
            long v249;
            long v251;
            long v258;
            long v260;
            long v265;
            long v266;
            long v271;
            long v273;
            long v277;
            long v278;
            long v281;
            long v287;
            long v288;
            long v293;
            long v295;
            long v302;
            long v307;
            long v310;
            long v318;
            long v320;
            long v326;
            long v330;
            long v332;
            long v334;
            long v340;
            long v343;
            long v349;
            long v352;
            long v353;
            long v356;
            long v362;
            long v363;
            long v368;
            long v370;
            long v376;
            long v381;
            long v390;
            long v392;
            long v398;
            long v400;
            long v404;
            long v411;
            long v412;
            int v415;
            long v416;

        if (arg0 == 0) {
            // goto LABEL_370;
        }
        if (arg0.length <= 0) {
            // goto LABEL_371;
        }
        if (Long.class == 0) {
            // goto LABEL_373;
        }
        v9 = arg0[0] instanceof Long;
        if (v9 == 0) {
            // label LABEL_102:
            // label LABEL_371:
            if (ClassCastException.class == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_372;
        }
        if (Long.class == 0) {
            // goto LABEL_373;
        }
        if (self.longValue == 0) {
            // goto LABEL_373;
        }
        if (arg0[0] == 0) {
            // goto LABEL_370;
        }
        v12 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (CF0.class == 0) {
            // goto LABEL_373;
        }
        if (CF0.a == 0) {
            // goto LABEL_373;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (((int)(NativeSupport.raw(91115, v412))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_373;
            }
            if (lookup == 0) {
                // goto LABEL_373;
            }
            v411 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            // goto LABEL_373;
            if (Class.class == 0) {
                // goto LABEL_373;
            }
            v83 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_373;
            }
            v86 = env;
            NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_373;
            }
            v83[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_373;
            }
            v83[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_373;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_373;
            }
            if (self.findStatic == 0) {
                // goto LABEL_373;
            }
            v411.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (Boolean.class == 0) {
                // goto LABEL_373;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_373;
            }
            if (Class.class == 0) {
                // goto LABEL_373;
            }
            v98 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_373;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_373;
            }
            v104 = GetStaticObjectField(Long.class);
            v98[0] = v104;
            v98[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_373;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (Object.class == 0) {
                // goto LABEL_373;
            }
            v109 = new Object[3];
            v109[0] = v411;
            v109[1] = "\u00e1";
            v109[2] = v107;
            if (InternalUtil.class == 0) {
                // goto LABEL_373;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_373;
            }
            v412 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_373;
            }
            v412 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            v115 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 91115, v115);
        }
        if (Object.class == 0) {
            // goto LABEL_373;
        }
        v18 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_373;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_373;
        }
        v23 = Long.valueOf();
        v18[0] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        v24 = v12 ^ CF0.a;
        v25 = Long.valueOf();
        v18[1] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_373;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_373;
        }
        v29 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (Boolean.class == 0) {
            // goto LABEL_373;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_373;
        }
        v31 = v29.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (v31 != 0) {
            // goto LABEL_26;
            v33 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_26:
            v33 = env;
            v34 = NativeSupport.raw(a1, self, self.O);
            if (v34 == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_30;
            // goto LABEL_132;
            // label LABEL_133:
            v117 = NativeSupport.raw(a1);
            // label LABEL_134:
            v120 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_196;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                v142 = env;
                // label LABEL_155:
                v146 = NativeSupport.raw(a1, v117, Pl.class);
                // goto LABEL_182;
            }
            if (((int)(NativeSupport.raw(91117, v412))) != 0) {
                // goto LABEL_137;
            }
            if (Object.class == 0) {
                // goto LABEL_159;
            }
            if (lookup == 0) {
                // goto LABEL_159;
            }
            v148 = Object.lookup();
            // goto LABEL_159;
            v123 = env;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v150 = NativeSupport.raw(a1, 3, Class.class, 0);
            v123 = env;
            // label LABEL_179:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_180;
            NativeSupport.raw(a1, v150, 2, v153);
            if (methodType == 0) {
                // goto LABEL_159;
            }
            v157 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            // goto LABEL_159;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_159;
            }
            v159 = env;
            if (self.findStatic == 0) {
                v138 = NativeSupport.raw(a1);
                // goto LABEL_180;
            }
            v400 = NativeSupport.raw(a1, "d");
            v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            if (Pl.class == 0) {
                // goto LABEL_326;
            }
            v164 = env;
            v165 = NativeSupport.raw(a1, 3, Class.class, 0, v400, v157);
            v164 = env;
            NativeSupport.raw(a1, v165, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_178;
            }
            v170 = env;
            if (Long.TYPE == 0) {
                v177 = NativeSupport.raw(a1);
                // goto LABEL_341;
            }
            v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v165[1] = v172;
            v165[2] = Long.TYPE;
            // label LABEL_178:
            // label LABEL_341:
            v142 = env;
            // goto LABEL_155;
            v164 = env;
            v334 = NativeSupport.raw(a1, 3, Object.class, 0, v165);
            v334[0] = v148;
            v334[1] = "\u00e1";
            v334[2] = v176;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v340 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 91117, v340);
            // label LABEL_137:
            v123 = env;
            v124 = NativeSupport.raw(a1, 3, Object.class, 0);
            v124[0] = v177;
            v130 = Long.valueOf();
            v124[1] = v130;
            v131 = Long.valueOf();
            v124[2] = v131;
            v135 = InternalUtil.invokeSpread();
            v137 = env;
            if (NativeSupport.hasException()) {
                v138 = NativeSupport.raw(a1);
                // label LABEL_180:
                v141 = env;
                if (Pl.class == 0) {
                    // goto LABEL_195;
                }
                v146 = NativeSupport.raw(a1, v138, Pl.class);
                // label LABEL_182:
                if (v146 == 0) {
                    // goto LABEL_196;
                }
                if (((int)(NativeSupport.raw(91121, v412))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_373;
                    }
                    if (lookup == 0) {
                        // goto LABEL_373;
                    }
                    v193 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    // goto LABEL_373;
                    if (Class.class == 0) {
                        // goto LABEL_373;
                    }
                    v195 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_373;
                    }
                    v195[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_373;
                    }
                    v195[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_373;
                    }
                    v195[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_373;
                    }
                    v202 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    // goto LABEL_373;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_373;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_373;
                    }
                    v193.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    // goto LABEL_373;
                    if (Class.class == 0) {
                        // goto LABEL_373;
                    }
                    v207 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_373;
                    }
                    v210 = env;
                    NativeSupport.raw(a1, v207, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_373;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_373;
                    }
                    v207[1] = Long.TYPE;
                    v207[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_373;
                    }
                    v218 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_373;
                    }
                    v220 = new Object[3];
                    v220[0] = v193;
                    v220[1] = "\u00e1";
                    v220[2] = v218;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_373;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_373;
                    }
                    v412 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_373;
                    }
                    v412 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    v226 = NewGlobalRef(v412);
                    v412 = sub_46EF4360ED20(a1, 91121, v226);
                }
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                v180 = new Object[3];
                v180[0] = v138;
                if (Long.class == 0) {
                    // goto LABEL_373;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_373;
                }
                v186 = Long.valueOf();
                v180[1] = v186;
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                v187 = Long.valueOf();
                v180[2] = v187;
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_373;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_373;
                }
                v191 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_373;
                }
                if (v191 == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_373;
                    }
                    // label LABEL_372:
                    // goto LABEL_373;
                }
                // label LABEL_194:
                Throw(v191);
                // goto LABEL_373;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v135 != 0) {
                    Throw(v135);
                } else {
                    v330 = env;
                    if (NullPointerException.class == 0) {
                        v138 = NativeSupport.raw(a1);
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_159:
            v138 = NativeSupport.exceptionOccurred();
            // goto LABEL_180;
            // goto LABEL_179;
            // goto LABEL_178;
            v177 = NativeSupport.raw(a1);
            // goto LABEL_341;
            // label LABEL_132:
            v117 = NativeSupport.exceptionOccurred();
            // goto LABEL_134;
        }
        // label LABEL_30:
        if (self == 0) {
            v36 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_151:
                v118 = NativeSupport.exceptionOccurred();
                v141 = env;
                if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                    // goto LABEL_196;
                }
                // goto LABEL_231;
                // label LABEL_195:
                NativeSupport.raw(a1);
                // goto LABEL_196;
            }
        }
        if (CF0.class == 0) {
            // label LABEL_227:
            v228 = NativeSupport.exceptionOccurred();
            // label LABEL_229:
            v230 = env;
            if (Pl.class == 0) {
                // goto LABEL_376;
            }
            if ((NativeSupport.raw(a1, v228, Pl.class)) == 0) {
                // goto LABEL_196;
            }
            // label LABEL_231:
            if (((int)(NativeSupport.raw(91123, v412))) != 0) {
                // goto LABEL_232;
            }
            if (Object.class == 0) {
                // goto LABEL_246;
            }
            if (lookup == 0) {
                // goto LABEL_246;
            }
            v249 = Object.lookup();
            // goto LABEL_246;
            v232 = env;
            if (Class.class == 0) {
                // goto LABEL_266;
            }
            v251 = NativeSupport.raw(a1, 3, Class.class, 0);
            v232 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
            v232 = env;
            if (String.class == 0) {
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, v251, 1, String.class);
            v232 = env;
            if (MethodType.class == 0) {
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, v251, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_246;
            }
            v258 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            // goto LABEL_246;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_246;
            }
            v260 = env;
            if (self.findStatic == 0) {
                v247 = NativeSupport.raw(a1);
                // goto LABEL_267;
            }
            v404 = NativeSupport.raw(a1, "d");
            v249.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_246:
                v247 = NativeSupport.exceptionOccurred();
                // goto LABEL_267;
            }
            v265 = env;
            v266 = NativeSupport.raw(a1, 3, Class.class, 0, v404, v258);
            v265 = env;
            NativeSupport.raw(a1, v266, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_265:
                v278 = NativeSupport.exceptionOccurred();
                // goto LABEL_350;
            }
            v271 = env;
            if (Long.TYPE == 0) {
                v278 = NativeSupport.raw(a1);
                // goto LABEL_350;
            }
            v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v266[1] = v273;
            v266[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_265;
            }
            v277 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            v265 = env;
            v343 = NativeSupport.raw(a1, 3, Object.class, 0, v266);
            v343[0] = v249;
            v343[1] = "\u00e1";
            v343[2] = v277;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 91123, v349);
            // label LABEL_232:
            v232 = env;
            v233 = NativeSupport.raw(a1, 3, Object.class, 0);
            v233[0] = v228;
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_246;
            }
            v239 = Long.valueOf();
            v233[1] = v239;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v240 = Long.valueOf();
            v233[2] = v240;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_246;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_246;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_246;
            }
            v244 = InternalUtil.invokeSpread();
            v246 = env;
            if (NativeSupport.hasException()) {
                v247 = NativeSupport.raw(a1);
                // goto LABEL_267;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_246;
            }
            if (v244 != 0) {
                Throw(v244);
                // goto LABEL_246;
            }
            v332 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_246;
            v247 = NativeSupport.raw(a1);
            // label LABEL_267:
            v230 = env;
            if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
                // goto LABEL_196;
            }
            // goto LABEL_269;
            // label LABEL_376:
            NativeSupport.raw(a1);
            // goto LABEL_196;
            // label LABEL_266:
            v247 = NativeSupport.raw(a1);
            // goto LABEL_267;
            // goto LABEL_265;
            v278 = NativeSupport.raw(a1);
            // label LABEL_350:
            if ((v278 instanceof Pl) == 0) {
                // goto LABEL_196;
            }
            // label LABEL_269:
            if (((int)(NativeSupport.raw(91127, v412))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                if (lookup == 0) {
                    // goto LABEL_373;
                }
                v293 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                // goto LABEL_373;
                if (Class.class == 0) {
                    // goto LABEL_373;
                }
                v295 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_373;
                }
                v295[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_373;
                }
                v295[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_373;
                }
                v295[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_373;
                }
                v302 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                // goto LABEL_373;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_373;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_373;
                }
                v293.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                // goto LABEL_373;
                if (Class.class == 0) {
                    // goto LABEL_373;
                }
                v307 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                v310 = env;
                NativeSupport.raw(a1, v307, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_373;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_373;
                }
                v307[1] = Long.TYPE;
                v307[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_373;
                }
                v318 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                v320 = new Object[3];
                v320[0] = v293;
                v320[1] = "\u00e1";
                v320[2] = v318;
                if (InternalUtil.class == 0) {
                    // goto LABEL_373;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_373;
                }
                v412 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_373;
                }
                v412 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                v326 = NewGlobalRef(v412);
                v412 = sub_46EF4360ED20(a1, 91127, v326);
            }
            if (Object.class == 0) {
                // goto LABEL_373;
            }
            v281 = new Object[3];
            v281[0] = v278;
            if (Long.class == 0) {
                // goto LABEL_373;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_373;
            }
            v287 = Long.valueOf();
            v281[1] = v287;
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            v288 = Long.valueOf();
            v281[2] = v288;
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_373;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_373;
            }
            v191 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_373;
            }
            if (v191 != 0) {
                // goto LABEL_194;
            }
            // label LABEL_370:
            // goto LABEL_371;
            // label LABEL_326:
            v191 = NativeSupport.exceptionOccurred();
            // goto LABEL_194;
        }
        v36 = env;
        if (self.O == 0) {
            // label LABEL_228:
            v228 = NativeSupport.raw(a1);
            // goto LABEL_229;
        }
        v37 = NativeSupport.raw(a1, self, self.O);
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (List.class == 0) {
            // goto LABEL_227;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_227;
        }
        if (v37 == 0) {
            v36 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_227;
            // goto LABEL_228;
        }
        v39 = v37.isEmpty();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if ((v31 != 0) && (v39 != 0)) {
            // goto LABEL_373;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_373;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
        }
        if (CF0.class == 0) {
            // goto LABEL_373;
        }
        if (self.O == 0) {
            // goto LABEL_373;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (List.class == 0) {
            // goto LABEL_373;
        }
        if (self.iterator == 0) {
            // goto LABEL_373;
        }
        if (self.O == 0) {
            // goto LABEL_370;
        }
        v43 = self.O.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (Iterator.class == 0) {
            // goto LABEL_373;
        }
        v415 = ~((v31 == 0) || (v24 < 2));
        do {
            v8 = 0;
            // label LABEL_51:
            v416 = v8;
            if (self.hasNext == 0) {
                break;
            }
            if (v43 == 0) {
                // goto LABEL_370;
            }
            v47 = v43.hasNext();
            if (NativeSupport.hasException()) {
                break;
            }
            if (v47 != 0) {
                if (Iterator.class == 0) {
                    break;
                }
                while (1) {
                    if (self.next == 0) {
                        // goto LABEL_373;
                    }
                    if (v43 == 0) {
                        // goto LABEL_370;
                    }
                    v52 = v43.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    if (tF.class == 0) {
                        // goto LABEL_373;
                    }
                    if ((v52 instanceof tF) == 0) {
                        // goto LABEL_102;
                    }
                    if ((v31 == 0) || (v52 != 0)) {
                        break;
                    }
                    if (v24 >= 0) {
                        if (((int)v416) >= 0xFF) {
                        } else {
                            v57 = v416 + 1;
                        }
                        // goto LABEL_51;
                        // goto LABEL_373;
                    }
                    if (v416 >= 0xFF) {
                    } else {
                        ++v49;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_373;
                    }
                }
                if (tF.class == 0) {
                    break;
                }
                if (self.d == 0) {
                    break;
                }
                if (v52 == 0) {
                    // goto LABEL_370;
                }
                v60 = v52.d();
                if (NativeSupport.hasException()) {
                    break;
                }
                if ((v60 == 0) v415) {
                    // label LABEL_89:
                    v69 = 0 + 1;
                    if (v69 < 0x100) {
                        // goto LABEL_98;
                    }
                    // goto LABEL_97;
                }
                if (v60 != 0) {
                    v62 = v60.method();
                    if (v24 > 0xA70F60F470C5540B) {
                    }
                    v64 = ((v62 == 0) && (v24 > 0xA70F60F470C5540B)) + v39;
                    if (v31 == 0) {
                        // goto LABEL_92;
                    }
                    // goto LABEL_89;
                    // goto LABEL_356;
                }
                v352 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_356;
                v353 = NativeSupport.raw(a1);
                v230 = env;
                if (Pl.class == 0) {
                    // goto LABEL_376;
                }
                if ((NativeSupport.raw(a1, v353, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(91134, v412))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v368 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v370 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v370[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v370[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v370[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v376 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        if (self.findStatic == 0) {
                            break;
                        }
                        v411 = v368.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v381 = new Class[3];
                        if (Object.class == 0) {
                            break;
                        }
                        v381[0] = Object.class;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v381[1] = Long.TYPE;
                        v381[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v390 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v392 = new Object[3];
                        v392[0] = v368;
                        v392[1] = "\u00e1";
                        v392[2] = v390;
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v412 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v412 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v398 = NewGlobalRef(v412);
                        v412 = sub_46EF4360ED20(a1, 91134, v398);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v356 = new Object[3];
                    v356[0] = v353;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v362 = Long.valueOf();
                    v356[1] = v362;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v363 = Long.valueOf();
                    v356[2] = v363;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v191 = InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        break;
                    }
                    if (v191 != 0) {
                        // goto LABEL_194;
                    }
                    // goto LABEL_370;
                }
                // label LABEL_196:
                Throw(v353);
                break;
            }
            // label LABEL_92:
            if (v24 > 1) {
                if (0 == 0) {
                    return 0;
                }
                // goto LABEL_374;
            }
            v74 = v416 + 1;
            if (v74 >= 0x100) {
                // label LABEL_97:
        }
            // label LABEL_98:
            v411 = v39;
        } while (Iterator.class != 0);
        // label LABEL_373:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_374:
        PopLocalFrame(0, self);
    }

    // native EA: 0x46ef372112b0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int x(Object[] arg0) {
            long v8;
            byte v9;
            long v12;
            long v18;
            long v23;
            long v24;
            long v25;
            long v29;
            byte v31;
            long v33;
            long v34;
            long v36;
            long v37;
            int v39;
            long v43;
            byte v47;
            int v49;
            long v52;
            int v57;
            long v60;
            byte v62;
            int v64;
            int v69;
            int v74;
            long v83;
            long v86;
            long v91;
            long v98;
            long v104;
            long v107;
            long v109;
            long v115;
            long v117;
            long v118;
            long v120;
            long v123;
            long v124;
            long v130;
            long v131;
            long v135;
            long v137;
            long v138;
            long v141;
            long v142;
            byte v146;
            long v148;
            long v150;
            long v153;
            long v157;
            long v159;
            long v164;
            long v165;
            long v170;
            long v172;
            long v176;
            long v177;
            long v180;
            long v186;
            long v187;
            long v191;
            long v193;
            long v195;
            long v202;
            long v207;
            long v210;
            long v218;
            long v220;
            long v226;
            long v228;
            long v230;
            long v232;
            long v233;
            long v239;
            long v240;
            long v244;
            long v246;
            long v247;
            long v249;
            long v251;
            long v258;
            long v260;
            long v265;
            long v266;
            long v271;
            long v273;
            long v277;
            long v278;
            long v281;
            long v287;
            long v288;
            long v293;
            long v295;
            long v302;
            long v307;
            long v310;
            long v318;
            long v320;
            long v326;
            long v330;
            long v332;
            long v334;
            long v340;
            long v343;
            long v349;
            long v352;
            long v353;
            long v356;
            long v362;
            long v363;
            long v368;
            long v370;
            long v376;
            long v381;
            long v390;
            long v392;
            long v398;
            long v400;
            long v404;
            long v411;
            long v412;
            int v415;
            long v416;

        if (arg0 == 0) {
            // goto LABEL_370;
        }
        if (arg0.length <= 0) {
            // goto LABEL_371;
        }
        if (Long.class == 0) {
            // goto LABEL_373;
        }
        v9 = arg0[0] instanceof Long;
        if (v9 == 0) {
            // label LABEL_102:
            // label LABEL_371:
            if (ClassCastException.class == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_372;
        }
        if (Long.class == 0) {
            // goto LABEL_373;
        }
        if (self.longValue == 0) {
            // goto LABEL_373;
        }
        if (arg0[0] == 0) {
            // goto LABEL_370;
        }
        v12 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (CF0.class == 0) {
            // goto LABEL_373;
        }
        if (CF0.a == 0) {
            // goto LABEL_373;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (((int)(NativeSupport.raw(91125, v412))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_373;
            }
            if (lookup == 0) {
                // goto LABEL_373;
            }
            v411 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            // goto LABEL_373;
            if (Class.class == 0) {
                // goto LABEL_373;
            }
            v83 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_373;
            }
            v86 = env;
            NativeSupport.raw(a1, v83, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_373;
            }
            v83[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_373;
            }
            v83[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_373;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_373;
            }
            if (self.findStatic == 0) {
                // goto LABEL_373;
            }
            v411.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (Boolean.class == 0) {
                // goto LABEL_373;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_373;
            }
            if (Class.class == 0) {
                // goto LABEL_373;
            }
            v98 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_373;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_373;
            }
            v104 = GetStaticObjectField(Long.class);
            v98[0] = v104;
            v98[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_373;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (Object.class == 0) {
                // goto LABEL_373;
            }
            v109 = new Object[3];
            v109[0] = v411;
            v109[1] = "\u00e1";
            v109[2] = v107;
            if (InternalUtil.class == 0) {
                // goto LABEL_373;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_373;
            }
            v412 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_373;
            }
            v412 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            v115 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 91125, v115);
        }
        if (Object.class == 0) {
            // goto LABEL_373;
        }
        v18 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_373;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_373;
        }
        v23 = Long.valueOf();
        v18[0] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        v24 = v12 ^ CF0.a;
        v25 = Long.valueOf();
        v18[1] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_373;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_373;
        }
        v29 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (Boolean.class == 0) {
            // goto LABEL_373;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_373;
        }
        v31 = v29.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (v31 != 0) {
            // goto LABEL_26;
            v33 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_133;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_26:
            v33 = env;
            v34 = NativeSupport.raw(a1, self, self.o);
            if (v34 == 0) {
                // goto LABEL_373;
            }
            // goto LABEL_30;
            // goto LABEL_132;
            // label LABEL_133:
            v117 = NativeSupport.raw(a1);
            // label LABEL_134:
            v120 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_196;
            }
            if ((NativeSupport.raw(a1, v117, Pl.class)) == 0) {
                v142 = env;
                // label LABEL_155:
                v146 = NativeSupport.raw(a1, v117, Pl.class);
                // goto LABEL_182;
            }
            if (((int)(NativeSupport.raw(91129, v412))) != 0) {
                // goto LABEL_137;
            }
            if (Object.class == 0) {
                // goto LABEL_159;
            }
            if (lookup == 0) {
                // goto LABEL_159;
            }
            v148 = Object.lookup();
            // goto LABEL_159;
            v123 = env;
            if (Class.class == 0) {
                // goto LABEL_179;
            }
            v150 = NativeSupport.raw(a1, 3, Class.class, 0);
            v123 = env;
            // label LABEL_179:
            v138 = NativeSupport.raw(a1);
            // goto LABEL_180;
            NativeSupport.raw(a1, v150, 2, v153);
            if (methodType == 0) {
                // goto LABEL_159;
            }
            v157 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            // goto LABEL_159;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_159;
            }
            v159 = env;
            if (self.findStatic == 0) {
                v138 = NativeSupport.raw(a1);
                // goto LABEL_180;
            }
            v400 = NativeSupport.raw(a1, "d");
            v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_159;
            }
            if (Pl.class == 0) {
                // goto LABEL_326;
            }
            v164 = env;
            v165 = NativeSupport.raw(a1, 3, Class.class, 0, v400, v157);
            v164 = env;
            NativeSupport.raw(a1, v165, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_178;
            }
            v170 = env;
            if (Long.TYPE == 0) {
                v177 = NativeSupport.raw(a1);
                // goto LABEL_341;
            }
            v172 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v165[1] = v172;
            v165[2] = Long.TYPE;
            // label LABEL_178:
            // label LABEL_341:
            v142 = env;
            // goto LABEL_155;
            v164 = env;
            v334 = NativeSupport.raw(a1, 3, Object.class, 0, v165);
            v334[0] = v148;
            v334[1] = "\u00e1";
            v334[2] = v176;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v340 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 91129, v340);
            // label LABEL_137:
            v123 = env;
            v124 = NativeSupport.raw(a1, 3, Object.class, 0);
            v124[0] = v177;
            v130 = Long.valueOf();
            v124[1] = v130;
            v131 = Long.valueOf();
            v124[2] = v131;
            v135 = InternalUtil.invokeSpread();
            v137 = env;
            if (NativeSupport.hasException()) {
                v138 = NativeSupport.raw(a1);
                // label LABEL_180:
                v141 = env;
                if (Pl.class == 0) {
                    // goto LABEL_195;
                }
                v146 = NativeSupport.raw(a1, v138, Pl.class);
                // label LABEL_182:
                if (v146 == 0) {
                    // goto LABEL_196;
                }
                if (((int)(NativeSupport.raw(91131, v412))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_373;
                    }
                    if (lookup == 0) {
                        // goto LABEL_373;
                    }
                    v193 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    // goto LABEL_373;
                    if (Class.class == 0) {
                        // goto LABEL_373;
                    }
                    v195 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_373;
                    }
                    v195[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_373;
                    }
                    v195[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_373;
                    }
                    v195[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_373;
                    }
                    v202 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    // goto LABEL_373;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_373;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_373;
                    }
                    v193.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    // goto LABEL_373;
                    if (Class.class == 0) {
                        // goto LABEL_373;
                    }
                    v207 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_373;
                    }
                    v210 = env;
                    NativeSupport.raw(a1, v207, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_373;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_373;
                    }
                    v207[1] = Long.TYPE;
                    v207[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_373;
                    }
                    v218 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_373;
                    }
                    v220 = new Object[3];
                    v220[0] = v193;
                    v220[1] = "\u00e1";
                    v220[2] = v218;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_373;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_373;
                    }
                    v412 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_373;
                    }
                    v412 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    v226 = NewGlobalRef(v412);
                    v412 = sub_46EF4360ED20(a1, 91131, v226);
                }
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                v180 = new Object[3];
                v180[0] = v138;
                if (Long.class == 0) {
                    // goto LABEL_373;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_373;
                }
                v186 = Long.valueOf();
                v180[1] = v186;
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                v187 = Long.valueOf();
                v180[2] = v187;
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_373;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_373;
                }
                v191 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_373;
                }
                if (v191 == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_373;
                    }
                    // label LABEL_372:
                    // goto LABEL_373;
                }
                // label LABEL_194:
                Throw(v191);
                // goto LABEL_373;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v135 != 0) {
                    Throw(v135);
                } else {
                    v330 = env;
                    if (NullPointerException.class == 0) {
                        v138 = NativeSupport.raw(a1);
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_159:
            v138 = NativeSupport.exceptionOccurred();
            // goto LABEL_180;
            // goto LABEL_179;
            // goto LABEL_178;
            v177 = NativeSupport.raw(a1);
            // goto LABEL_341;
            // label LABEL_132:
            v117 = NativeSupport.exceptionOccurred();
            // goto LABEL_134;
        }
        // label LABEL_30:
        if (self == 0) {
            v36 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_228;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_151:
                v118 = NativeSupport.exceptionOccurred();
                v141 = env;
                if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                    // goto LABEL_196;
                }
                // goto LABEL_231;
                // label LABEL_195:
                NativeSupport.raw(a1);
                // goto LABEL_196;
            }
        }
        if (CF0.class == 0) {
            // label LABEL_227:
            v228 = NativeSupport.exceptionOccurred();
            // label LABEL_229:
            v230 = env;
            if (Pl.class == 0) {
                // goto LABEL_376;
            }
            if ((NativeSupport.raw(a1, v228, Pl.class)) == 0) {
                // goto LABEL_196;
            }
            // label LABEL_231:
            if (((int)(NativeSupport.raw(91133, v412))) != 0) {
                // goto LABEL_232;
            }
            if (Object.class == 0) {
                // goto LABEL_246;
            }
            if (lookup == 0) {
                // goto LABEL_246;
            }
            v249 = Object.lookup();
            // goto LABEL_246;
            v232 = env;
            if (Class.class == 0) {
                // goto LABEL_266;
            }
            v251 = NativeSupport.raw(a1, 3, Class.class, 0);
            v232 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
            v232 = env;
            if (String.class == 0) {
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, v251, 1, String.class);
            v232 = env;
            if (MethodType.class == 0) {
                // goto LABEL_266;
            }
            NativeSupport.raw(a1, v251, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_246;
            }
            v258 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            // goto LABEL_246;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_246;
            }
            v260 = env;
            if (self.findStatic == 0) {
                v247 = NativeSupport.raw(a1);
                // goto LABEL_267;
            }
            v404 = NativeSupport.raw(a1, "d");
            v249.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_246:
                v247 = NativeSupport.exceptionOccurred();
                // goto LABEL_267;
            }
            v265 = env;
            v266 = NativeSupport.raw(a1, 3, Class.class, 0, v404, v258);
            v265 = env;
            NativeSupport.raw(a1, v266, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_265:
                v278 = NativeSupport.exceptionOccurred();
                // goto LABEL_350;
            }
            v271 = env;
            if (Long.TYPE == 0) {
                v278 = NativeSupport.raw(a1);
                // goto LABEL_350;
            }
            v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v266[1] = v273;
            v266[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_265;
            }
            v277 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            v265 = env;
            v343 = NativeSupport.raw(a1, 3, Object.class, 0, v266);
            v343[0] = v249;
            v343[1] = "\u00e1";
            v343[2] = v277;
            v412 = InternalUtil.invokeMethodHandle();
            v412 = InternalUtil.spreadOf();
            v349 = NewGlobalRef(v412);
            v412 = sub_46EF4360ED20(a1, 91133, v349);
            // label LABEL_232:
            v232 = env;
            v233 = NativeSupport.raw(a1, 3, Object.class, 0);
            v233[0] = v228;
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_246;
            }
            v239 = Long.valueOf();
            v233[1] = v239;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v240 = Long.valueOf();
            v233[2] = v240;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_246;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_246;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_246;
            }
            v244 = InternalUtil.invokeSpread();
            v246 = env;
            if (NativeSupport.hasException()) {
                v247 = NativeSupport.raw(a1);
                // goto LABEL_267;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_246;
            }
            if (v244 != 0) {
                Throw(v244);
                // goto LABEL_246;
            }
            v332 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_246;
            v247 = NativeSupport.raw(a1);
            // label LABEL_267:
            v230 = env;
            if ((NativeSupport.raw(a1, v247, Pl.class)) == 0) {
                // goto LABEL_196;
            }
            // goto LABEL_269;
            // label LABEL_376:
            NativeSupport.raw(a1);
            // goto LABEL_196;
            // label LABEL_266:
            v247 = NativeSupport.raw(a1);
            // goto LABEL_267;
            // goto LABEL_265;
            v278 = NativeSupport.raw(a1);
            // label LABEL_350:
            if ((v278 instanceof Pl) == 0) {
                // goto LABEL_196;
            }
            // label LABEL_269:
            if (((int)(NativeSupport.raw(91135, v412))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                if (lookup == 0) {
                    // goto LABEL_373;
                }
                v293 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                // goto LABEL_373;
                if (Class.class == 0) {
                    // goto LABEL_373;
                }
                v295 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_373;
                }
                v295[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_373;
                }
                v295[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_373;
                }
                v295[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_373;
                }
                v302 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                // goto LABEL_373;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_373;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_373;
                }
                v293.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                // goto LABEL_373;
                if (Class.class == 0) {
                    // goto LABEL_373;
                }
                v307 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                v310 = env;
                NativeSupport.raw(a1, v307, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_373;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_373;
                }
                v307[1] = Long.TYPE;
                v307[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_373;
                }
                v318 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                v320 = new Object[3];
                v320[0] = v293;
                v320[1] = "\u00e1";
                v320[2] = v318;
                if (InternalUtil.class == 0) {
                    // goto LABEL_373;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_373;
                }
                v412 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_373;
                }
                v412 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                v326 = NewGlobalRef(v412);
                v412 = sub_46EF4360ED20(a1, 91135, v326);
            }
            if (Object.class == 0) {
                // goto LABEL_373;
            }
            v281 = new Object[3];
            v281[0] = v278;
            if (Long.class == 0) {
                // goto LABEL_373;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_373;
            }
            v287 = Long.valueOf();
            v281[1] = v287;
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            v288 = Long.valueOf();
            v281[2] = v288;
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_373;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_373;
            }
            v191 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_373;
            }
            if (v191 != 0) {
                // goto LABEL_194;
            }
            // label LABEL_370:
            // goto LABEL_371;
            // label LABEL_326:
            v191 = NativeSupport.exceptionOccurred();
            // goto LABEL_194;
        }
        v36 = env;
        if (self.o == 0) {
            // label LABEL_228:
            v228 = NativeSupport.raw(a1);
            // goto LABEL_229;
        }
        v37 = NativeSupport.raw(a1, self, self.o);
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if (List.class == 0) {
            // goto LABEL_227;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_227;
        }
        if (v37 == 0) {
            v36 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_227;
            // goto LABEL_228;
        }
        v39 = v37.isEmpty();
        if (NativeSupport.hasException()) {
            // goto LABEL_151;
        }
        if ((v31 != 0) && (v39 != 0)) {
            // goto LABEL_373;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_373;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
        }
        if (CF0.class == 0) {
            // goto LABEL_373;
        }
        if (self.o == 0) {
            // goto LABEL_373;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (List.class == 0) {
            // goto LABEL_373;
        }
        if (self.iterator == 0) {
            // goto LABEL_373;
        }
        if (self.o == 0) {
            // goto LABEL_370;
        }
        v43 = self.o.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_373;
        }
        if (Iterator.class == 0) {
            // goto LABEL_373;
        }
        v415 = ~((v31 == 0) || (v24 < 2));
        do {
            v8 = 0;
            // label LABEL_51:
            v416 = v8;
            if (self.hasNext == 0) {
                break;
            }
            if (v43 == 0) {
                // goto LABEL_370;
            }
            v47 = v43.hasNext();
            if (NativeSupport.hasException()) {
                break;
            }
            if (v47 != 0) {
                if (Iterator.class == 0) {
                    break;
                }
                while (1) {
                    if (self.next == 0) {
                        // goto LABEL_373;
                    }
                    if (v43 == 0) {
                        // goto LABEL_370;
                    }
                    v52 = v43.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_373;
                    }
                    if (PP.class == 0) {
                        // goto LABEL_373;
                    }
                    if ((v52 instanceof PP) == 0) {
                        // goto LABEL_102;
                    }
                    if ((v31 == 0) || (v52 != 0)) {
                        break;
                    }
                    if (v24 >= 0) {
                        if (((int)v416) >= 0xFF) {
                        } else {
                            v57 = v416 + 1;
                        }
                        // goto LABEL_51;
                        // goto LABEL_373;
                    }
                    if (v416 >= 0xFF) {
                    } else {
                        ++v49;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_373;
                    }
                }
                if (PP.class == 0) {
                    break;
                }
                if (self.V == 0) {
                    break;
                }
                if (v52 == 0) {
                    // goto LABEL_370;
                }
                v60 = v52.V();
                if (NativeSupport.hasException()) {
                    break;
                }
                if ((v60 == 0) v415) {
                    // label LABEL_89:
                    v69 = 0 + 1;
                    if (v69 < 0x100) {
                        // goto LABEL_98;
                    }
                    // goto LABEL_97;
                }
                if (v60 != 0) {
                    v62 = v60.method();
                    if (v24 > 0) {
                    }
                    v64 = ((v62 == 0) && (v24 > 0)) + v39;
                    if (v31 == 0) {
                        // goto LABEL_92;
                    }
                    // goto LABEL_89;
                    // goto LABEL_356;
                }
                v352 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_356;
                v353 = NativeSupport.raw(a1);
                v230 = env;
                if (Pl.class == 0) {
                    // goto LABEL_376;
                }
                if ((NativeSupport.raw(a1, v353, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(91141, v412))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v368 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v370 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v370[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v370[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v370[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v376 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        if (self.findStatic == 0) {
                            break;
                        }
                        v411 = v368.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v381 = new Class[3];
                        if (Object.class == 0) {
                            break;
                        }
                        v381[0] = Object.class;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v381[1] = Long.TYPE;
                        v381[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v390 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v392 = new Object[3];
                        v392[0] = v368;
                        v392[1] = "\u00e1";
                        v392[2] = v390;
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v412 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v412 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v398 = NewGlobalRef(v412);
                        v412 = sub_46EF4360ED20(a1, 91141, v398);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v356 = new Object[3];
                    v356[0] = v353;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v362 = Long.valueOf();
                    v356[1] = v362;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v363 = Long.valueOf();
                    v356[2] = v363;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v191 = InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        break;
                    }
                    if (v191 != 0) {
                        // goto LABEL_194;
                    }
                    // goto LABEL_370;
                }
                // label LABEL_196:
                Throw(v353);
                break;
            }
            // label LABEL_92:
            if (v24 < 0x2E9E1CB3BCE7D5C1) {
                if (0 == 0) {
                    return 0;
                }
                // goto LABEL_374;
            }
            v74 = v416 + 1;
            if (v74 >= 0x100) {
                // label LABEL_97:
        }
            // label LABEL_98:
            v411 = v39;
        } while (Iterator.class != 0);
        // label LABEL_373:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_374:
        PopLocalFrame(0, self);
    }

    // native EA: 0x46ef372157f0  (()Z)
    // lift confidence: high
    public boolean P() {
            return (self.Q != 0);
    }

    // native EA: 0x46ef372158f0  (()Ljava/lang/String;)
    // lift confidence: high
    public String q() {
            return self.v;
    }

    // native EA: 0x46ef372159f0  (()La/sj;)
    // lift confidence: high
    public sj C() {
            return self.d;
    }

    // native EA: 0x46ef37215af0  (()La/PP;)
    // lift confidence: high
    public PP Y() {
            return self.i;
    }

    // native EA: 0x46ef37215bf0  (()Ljava/util/List;)
    // lift confidence: high
    public List X() {
            return self.o;
    }

    // native EA: 0x46ef37215cf0  (()La/Ii;)
    // lift confidence: high
    public Ii J() {
            return self.I;
    }

    // native EA: 0x46ef37215df0  (()Ljava/util/List;)
    // lift confidence: high
    public List Y() {
            return self.O;
    }

    // native EA: 0x46ef37215ef0  (()J)
    // lift confidence: high
    public long h() {
            return self.t;
    }

    // native EA: 0x46ef37215ff0  (()J)
    // lift confidence: high
    public long u() {
            return self.p;
    }

    // native EA: 0x46ef372160f0  (()Z)
    // lift confidence: high
    public boolean r() {
            return (self.f != 0);
    }

    // native EA: 0x46ef372161f0  ((Z)V)
    // lift confidence: high
    public void c(boolean arg0) {
        self.Q = arg0;
    }

    // native EA: 0x46ef372162e0  ((Ljava/lang/String;)V)
    // lift confidence: high
    public void F(String arg0) {
        self.v = arg0;
    }

    // native EA: 0x46ef372163d0  ((La/sj;)V)
    // lift confidence: high
    public void K(sj arg0) {
        self.d = arg0;
    }

    // native EA: 0x46ef372164c0  ((La/PP;)V)
    // lift confidence: high
    public void q(PP arg0) {
        self.i = arg0;
    }

    // native EA: 0x46ef372165b0  ((Ljava/util/List;)V)
    // lift confidence: high
    public void V(List arg0) {
        self.o = arg0;
    }

    // native EA: 0x46ef372166a0  ((La/Ii;)V)
    // lift confidence: high
    public void d(Ii arg0) {
        self.I = arg0;
    }

    // native EA: 0x46ef37216790  ((Ljava/util/List;)V)
    // lift confidence: high
    public void o(List arg0) {
        self.O = arg0;
    }

    // native EA: 0x46ef37216880  ((J)V)
    // lift confidence: high
    public void p(long arg0) {
        self.t = arg0;
    }

    // native EA: 0x46ef37216970  ((J)V)
    // lift confidence: high
    public void V(long arg0) {
        self.p = arg0;
    }

    // native EA: 0x46ef37216a60  ((Z)V)
    // lift confidence: high
    public void y(boolean arg0) {
        self.f = arg0;
    }

    // native EA: 0x46ef37216b50  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x7, ExceptionCheck x217, ExceptionClear x26, ExceptionOccurred x44, GetStaticLongField x1, GetStaticObjectField x48, IsInstanceOf x20, IsSameObject x1, NewGlobalRef x20, NewObjectArray x79, NewStringUTF x40, PopLocalFrame x2, SetObjectArrayElement x222, Throw x12, ThrowNew x12
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef37223730  ((Ljava/lang/Object;)Z)
    // lift confidence: high
    protected boolean Y(Object arg0) {
        if ((arg0 != 0) && (CF0.class != 0)) {
            arg0 instanceof CF0;
        }
            return arg0 instanceof CF0;
    }

    // native EA: 0x46ef37223790  (()I)
    // lift confidence: low
    public int hashCode() {
        // assembly fallback; JNI calls observed: ExceptionCheck x340, ExceptionClear x46, ExceptionOccurred x123, GetStaticLongField x1, GetStaticObjectField x89, IsInstanceOf x38, NewGlobalRef x34, NewObjectArray x132, NewStringUTF x68, SetObjectArrayElement x358, Throw x9, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef37238640  (()Ljava/lang/String;)
    // lift confidence: low
    public String toString() {
            long v27;
            long v31;
            long v35;
            long v39;
            long v41;
            long v43;
            long v49;
            long v54;
            long v64;
            long v66;
            long v70;
            long v72;
            long v76;
            long v80;
            long v83;
            long v85;
            long v87;
            long v94;
            long v99;
            long v109;
            long v111;
            long v115;
            long v117;
            long v121;
            long v125;
            long v129;
            long v131;
            long v133;
            long v140;
            long v145;
            long v155;
            long v157;
            long v161;
            long v163;
            long v167;
            long v171;
            long v175;
            long v177;
            long v179;
            long v186;
            long v191;
            long v201;
            long v203;
            long v207;
            long v209;
            long v213;
            long v217;
            long v221;
            long v223;
            long v225;
            long v232;
            long v237;
            long v247;
            long v249;
            long v253;
            long v255;
            long v259;
            long v263;
            long v267;
            long v269;
            long v271;
            long v278;
            long v283;
            long v293;
            long v295;
            long v299;
            long v301;
            long v305;
            long v309;
            long v313;
            long v315;
            long v317;
            long v324;
            long v329;
            long v339;
            long v341;
            long v345;
            long v347;
            long v351;
            long v355;
            long v359;
            long v361;
            long v363;
            long v370;
            long v375;
            long v385;
            long v387;
            long v391;
            long v393;
            long v397;
            long v401;
            long v405;
            long v407;
            long v409;
            long v416;
            long v421;
            long v431;
            long v433;
            long v437;
            long v439;
            long v443;
            long v447;
            long v451;
            long v452;
            long v455;
            long v457;
            long v462;
            long v467;
            long v477;
            long v479;
            long v485;
            long v486;
            long v488;
            long v490;
            long v492;
            long v502;
            long v508;
            long v524;
            long v527;
            long v531;
            long v533;
            long v537;
            long v542;
            long v543;
            long v547;
            long v551;
            long v575;
            long v576;
            long v579;
            long v580;
            long v581;
            long v582;
            long v583;
            long v584;
            long v585;
            long v586;
            long v587;
            long v588;
            long v589;
            long v590;
            long v591;
            long v592;
            long v593;
            long v594;
            long v595;
            long v596;
            long v597;
            long v598;
            long v600;
            long v601;
            long v602;
            long v603;
            long v604;
            long v605;
            long v606;
            long v607;

        if (self == 0) {
            // goto LABEL_425;
        }
        v579 = (int)(self.P());
        if (self == 0) {
            // goto LABEL_425;
        }
        v580 = self.q();
        if (self == 0) {
            // goto LABEL_425;
        }
        v581 = self.C();
        v581 = String.valueOf(v581);
        if (self == 0) {
            // goto LABEL_425;
        }
        v582 = self.Y();
        v582 = String.valueOf(v582);
        if (self == 0) {
            // goto LABEL_425;
        }
        v583 = self.X();
        v583 = String.valueOf(v583);
        if (self == 0) {
            // goto LABEL_425;
        }
        v584 = self.J();
        v584 = String.valueOf(v584);
        if (self == 0) {
            // goto LABEL_425;
        }
        v585 = self.Y();
        v585 = String.valueOf(v585);
        if (self == 0) {
            // goto LABEL_425;
        }
        v586 = self.h();
        if (self == 0) {
            // goto LABEL_425;
        }
        v587 = self.u();
        if (self != 0) {
            v588 = (int)(self.r());
            v607 = v588;
            v579 = 14211;
            v576 = CF0.a ^ 0x7226839DE8DB;
            v581 = CF0.a ^ 0x7226839DE8DB;
            v580 = CF0.a ^ 0x6E752E2FD4623083;
            if (((int)(NativeSupport.raw(91145, v575))) == 0) {
                v455 = Object.lookup();
                return null;
                v457 = new Class[3];
                v457[0] = MethodHandles.Lookup.class;
                v457[1] = String.class;
                v457[2] = MethodType.class;
                v462 = MethodType.methodType();
                return null;
                v455.findStatic();
                v467 = new Class[2];
                v467[0] = Integer.TYPE;
                v467[1] = Long.TYPE;
                v477 = MethodType.methodType();
                v479 = new Object[3];
                v479[0] = v455;
                v479[1] = aWd;
                v479[2] = v477;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v485 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91145, v485);
            }
            v27 = new Object[2];
            v31 = Integer.valueOf();
            v27[0] = v31;
            v35 = Long.valueOf();
            v27[1] = v35;
            v39 = InternalUtil.invokeSpread();
            v580 = v579;
            v581 = 23342;
            v582 = CF0.a ^ 0x4A03F99CD430DC23;
            if (((int)(NativeSupport.raw(91147, v575))) == 0) {
                v41 = Object.lookup();
                return null;
                v43 = new Class[3];
                v43[0] = MethodHandles.Lookup.class;
                v43[1] = String.class;
                v43[2] = MethodType.class;
                v49 = MethodType.methodType();
                return null;
                v41.findStatic();
                return null;
                v54 = new Class[2];
                v54[0] = Integer.TYPE;
                v54[1] = Long.TYPE;
                v64 = MethodType.methodType();
                v66 = new Object[3];
                v66[0] = v41;
                v66[1] = aWd;
                v66[2] = v64;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v70 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91147, v70);
            }
            v72 = new Object[2];
            v76 = Integer.valueOf();
            v72[0] = v76;
            v80 = Long.valueOf();
            v72[1] = v80;
            v83 = InternalUtil.invokeSpread();
            v583 = 15734;
            v584 = CF0.a ^ 0xB50F000EFE3BA7D;
            if (((int)(NativeSupport.raw(91149, v575))) == 0) {
                v85 = Object.lookup();
                return null;
                v87 = new Class[3];
                v87[0] = MethodHandles.Lookup.class;
                v87[1] = String.class;
                v87[2] = MethodType.class;
                v94 = MethodType.methodType();
                return null;
                v85.findStatic();
                return null;
                v99 = new Class[2];
                v99[0] = Integer.TYPE;
                v99[1] = Long.TYPE;
                v109 = MethodType.methodType();
                v111 = new Object[3];
                v111[0] = v85;
                v111[1] = aWd;
                v111[2] = v109;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v115 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91149, v115);
            }
            v117 = new Object[2];
            v121 = Integer.valueOf();
            v117[0] = v121;
            v125 = Long.valueOf();
            v117[1] = v125;
            v129 = InternalUtil.invokeSpread();
            v585 = 4569;
            v586 = CF0.a ^ 0x3EB2AFA5186816DF;
            if (((int)(NativeSupport.raw(91150, v575))) == 0) {
                v131 = Object.lookup();
                return null;
                v133 = new Class[3];
                v133[0] = MethodHandles.Lookup.class;
                v133[1] = String.class;
                v133[2] = MethodType.class;
                v140 = MethodType.methodType();
                return null;
                v601 = v131.findStatic();
                return null;
                v145 = new Class[2];
                v145[0] = Integer.TYPE;
                v145[1] = Long.TYPE;
                v155 = MethodType.methodType();
                v157 = new Object[3];
                v157[0] = v131;
                v157[1] = aWd;
                v157[2] = v155;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v161 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91150, v161);
            }
            v163 = new Object[2];
            v167 = Integer.valueOf();
            v163[0] = v167;
            v171 = Long.valueOf();
            v163[1] = v171;
            v175 = InternalUtil.invokeSpread();
            v587 = 31815;
            v588 = CF0.a ^ 0x707394CB49DC7B42;
            if (((int)(NativeSupport.raw(91151, v575))) == 0) {
                v177 = Object.lookup();
                return null;
                v179 = new Class[3];
                v179[0] = MethodHandles.Lookup.class;
                v179[1] = String.class;
                v179[2] = MethodType.class;
                v186 = MethodType.methodType();
                return null;
                v602 = v177.findStatic();
                return null;
                v191 = new Class[2];
                v191[0] = Integer.TYPE;
                v191[1] = Long.TYPE;
                v201 = MethodType.methodType();
                v203 = new Object[3];
                v203[0] = v177;
                v203[1] = aWd;
                v203[2] = v201;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v207 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91151, v207);
            }
            v209 = new Object[2];
            v213 = Integer.valueOf();
            v209[0] = v213;
            v217 = Long.valueOf();
            v209[1] = v217;
            v221 = InternalUtil.invokeSpread();
            v589 = 21896;
            v590 = CF0.a ^ 0x6CD79ADDCB62528B;
            if (((int)(NativeSupport.raw(91153, v575))) == 0) {
                v223 = Object.lookup();
                return null;
                v225 = new Class[3];
                v225[0] = MethodHandles.Lookup.class;
                v225[1] = String.class;
                v225[2] = MethodType.class;
                v232 = MethodType.methodType();
                return null;
                v603 = v223.findStatic();
                return null;
                v237 = new Class[2];
                v237[0] = Integer.TYPE;
                v237[1] = Long.TYPE;
                v247 = MethodType.methodType();
                v249 = new Object[3];
                v249[0] = v223;
                v249[1] = aWd;
                v249[2] = v247;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v253 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91153, v253);
            }
            v255 = new Object[2];
            v259 = Integer.valueOf();
            v255[0] = v259;
            v263 = Long.valueOf();
            v255[1] = v263;
            v267 = InternalUtil.invokeSpread();
            v591 = 32249;
            v592 = CF0.a ^ 0x2FBEB8D1642AFAF7;
            if (((int)(NativeSupport.raw(91154, v575))) == 0) {
                v269 = Object.lookup();
                return null;
                v271 = new Class[3];
                v271[0] = MethodHandles.Lookup.class;
                v271[1] = String.class;
                v271[2] = MethodType.class;
                v278 = MethodType.methodType();
                return null;
                v604 = v269.findStatic();
                return null;
                v283 = new Class[2];
                v283[0] = Integer.TYPE;
                v283[1] = Long.TYPE;
                v293 = MethodType.methodType();
                v295 = new Object[3];
                v295[0] = v269;
                v295[1] = aWd;
                v295[2] = v293;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v299 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91154, v299);
            }
            v301 = new Object[2];
            v305 = Integer.valueOf();
            v301[0] = v305;
            v309 = Long.valueOf();
            v301[1] = v309;
            v313 = InternalUtil.invokeSpread();
            v593 = 29672;
            v594 = CF0.a ^ 0x39E9F1726F9874EC;
            if (((int)(NativeSupport.raw(91155, v575))) == 0) {
                v315 = Object.lookup();
                return null;
                v317 = new Class[3];
                v317[0] = MethodHandles.Lookup.class;
                v317[1] = String.class;
                v317[2] = MethodType.class;
                v324 = MethodType.methodType();
                return null;
                v605 = v315.findStatic();
                return null;
                v329 = new Class[2];
                v329[0] = Integer.TYPE;
                v329[1] = Long.TYPE;
                v339 = MethodType.methodType();
                v341 = new Object[3];
                v341[0] = v315;
                v341[1] = aWd;
                v341[2] = v339;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v345 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91155, v345);
            }
            v347 = new Object[2];
            v351 = Integer.valueOf();
            v347[0] = v351;
            v355 = Long.valueOf();
            v347[1] = v355;
            v359 = InternalUtil.invokeSpread();
            v595 = 27526;
            v596 = CF0.a ^ 0x1AA1C3C2918CEC8C;
            if (((int)(NativeSupport.raw(91157, v575))) == 0) {
                v361 = Object.lookup();
                return null;
                v363 = new Class[3];
                v363[0] = MethodHandles.Lookup.class;
                v363[1] = String.class;
                v363[2] = MethodType.class;
                v370 = MethodType.methodType();
                return null;
                v606 = v361.findStatic();
                return null;
                v375 = new Class[2];
                v375[0] = Integer.TYPE;
                v375[1] = Long.TYPE;
                v385 = MethodType.methodType();
                v387 = new Object[3];
                v387[0] = v361;
                v387[1] = aWd;
                v387[2] = v385;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v391 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91157, v391);
            }
            v393 = new Object[2];
            v397 = Integer.valueOf();
            v393[0] = v397;
            v401 = Long.valueOf();
            v393[1] = v401;
            v405 = InternalUtil.invokeSpread();
            v597 = 357;
            v598 = CF0.a ^ 0x20C394CE623C8664;
            if (((int)(NativeSupport.raw(91158, v575))) == 0) {
                v407 = Object.lookup();
                return null;
                v409 = new Class[3];
                v409[0] = MethodHandles.Lookup.class;
                v409[1] = String.class;
                v409[2] = MethodType.class;
                v416 = MethodType.methodType();
                return null;
                v407.findStatic();
                return null;
                v421 = new Class[2];
                v421[0] = Integer.TYPE;
                v421[1] = Long.TYPE;
                v431 = MethodType.methodType();
                v433 = new Object[3];
                v433[0] = v407;
                v433[1] = aWd;
                v433[2] = v431;
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v437 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91158, v437);
            }
            v439 = new Object[2];
            v443 = Integer.valueOf();
            v439[0] = v443;
            v447 = Long.valueOf();
            v439[1] = v447;
            v451 = InternalUtil.invokeSpread();
            v598 = v607;
            if (((int)(NativeSupport.raw(91159, v600))) != 0) {
            } else {
                __rdtsc();
                v486 = NativeSupport.newString(&41);
                v600 = v486.intern();
                v488 = NewGlobalRef(v600);
                v452 = sub_46EF4360ED20(env, 91159, v488);
            }
            if (((int)(NativeSupport.raw(91161, v575))) == 0) {
                v490 = Object.lookup();
                return null;
                v492 = new Class[5];
                v492[0] = MethodHandles.Lookup.class;
                v492[1] = String.class;
                v492[2] = MethodType.class;
                v492[3] = String.class;
                v492[4] = Object[].class;
                v502 = MethodType.methodType();
                return null;
                v607 = v490.findStatic();
                v508 = new Class[21];
                v508[0] = String.class;
                v508[1] = Boolean.TYPE;
                v508[2] = String.class;
                v508[3] = String.class;
                v508[4] = String.class;
                v508[5] = String.class;
                v508[6] = String.class;
                v508[7] = String.class;
                v508[8] = String.class;
                v508[9] = String.class;
                v508[10] = String.class;
                v508[11] = String.class;
                v508[12] = String.class;
                v508[13] = String.class;
                v508[14] = String.class;
                v508[15] = Long.TYPE;
                v508[16] = String.class;
                v508[17] = Long.TYPE;
                v508[18] = String.class;
                v508[19] = Boolean.TYPE;
                v508[20] = String.class;
                v524 = MethodType.methodType();
                v527 = new Object[4];
                v527[0] = v490;
                v527[1] = "makeConcatWithConstants";
                v527[2] = v524;
                v527[3] = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001";
                v575 = InternalUtil.invokeMethodHandle();
                v575 = InternalUtil.spreadOf();
                v531 = NewGlobalRef(v575);
                v575 = sub_46EF4360ED20(env, 91161, v531);
            }
            v533 = new Object[21];
            v533[0] = v39;
            v537 = Boolean.valueOf();
            v533[1] = v537;
            v533[2] = v83;
            v533[3] = v580;
            v533[4] = v129;
            v533[5] = v581;
            v533[6] = v175;
            v533[7] = v582;
            v533[8] = v221;
            v533[9] = v583;
            v533[10] = v267;
            v533[11] = v584;
            v533[12] = v313;
            v533[13] = v585;
            v533[14] = v359;
            v542 = Long.valueOf();
            v533[15] = v542;
            v533[16] = v405;
            v543 = Long.valueOf();
            v533[17] = v543;
            v533[18] = v451;
            v547 = Boolean.valueOf();
            v533[19] = v547;
            v533[20] = v452;
            v551 = InternalUtil.invokeSpread();
        } else {
            // label LABEL_425:
        }
    }

    public CF0() {
        // non-native constructor; body in original jar
    }

    public static void L(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean t() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean O() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3723f820  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3723f830  (([B)Ljava/lang/String;)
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
            sub_46EF43749FB0(&0, stack, (stack) - (stack), stack);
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

    // native EA: 0x46ef3723ffc0  ((IJ)Ljava/lang/String;)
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
            Object[] v133 = new Object[3];
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v157 = new Object[2];
            Object[] v159 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2B5F;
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
        if (CF0.class == 0) {
            // goto LABEL_186;
        }
        if (CF0.c == 0) {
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
        if (CF0.c == 0) {
            // goto LABEL_183;
        }
        v129 = CF0.c.get(v9);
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
        if (CF0.class == 0) {
            // goto LABEL_23;
        }
        if (CF0.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (CF0.e == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, CF0.class, CF0.e);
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
        if (((int)(NativeSupport.raw(91168, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 91168, v84);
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
        if (((int)(NativeSupport.raw(91170, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 91170, v108);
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
            // goto LABEL_23;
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
                super.<init>(stack, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, CF0.class, CF0.e);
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
                                    if ((((int)2) >= v129.length) || (((int)2) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v129[2] instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (CF0.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= CF0.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(91174, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 91174, v112);
                                    }
                                    if (CF0.b[0] == 0) {
                                        break;
                                    }
                                    v129 = CF0.b[0].getBytes(v106);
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
                                    v129 = CF0.a(v129);
                                    if (CF0.c == 0) {
                                        break;
                                    }
                                    v129 = CF0.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(91172, v140))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v56 = NativeSupport.newString(&0x460043002F0061);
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
                v30 = sub_46EF4360ED20(a1, 91172, v58);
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

    // native EA: 0x46ef37241cd0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef37241da0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = CF0.a(v67);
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

    // native EA: 0x46ef372428e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (CF0.class == 0) {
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
        if (CF0.class == 0) {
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
        if (((int)(NativeSupport.raw(91182, v96))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x460043002F0061);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 91182, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(91184, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 91184, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(91185, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 91185, v82);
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
            super.<init>(v89, CF0.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef37243aa0  ((IJ)I)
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
            Object[] v191 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3198;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CF0.h == 0) {
            // goto LABEL_206;
        }
        v158 = CF0.h.get(v9);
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
        if (CF0.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CF0.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CF0.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CF0.g, v40, 2);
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
        if (CF0.l == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CF0.l.get(v158);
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
            if (((int)(NativeSupport.raw(91191, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 91191, v119);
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
            if (((int)(NativeSupport.raw(91192, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 91192, v125);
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
                        if (((int)(NativeSupport.raw(91195, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 91195, v155);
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
            if (CF0.class == 0) {
                // goto LABEL_185;
            }
            if (CF0.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CF0.l == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CF0.class, CF0.l);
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
        if (CF0.h == 0) {
            // goto LABEL_206;
        }
        v158 = CF0.h.putIfAbsent(v9);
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

    // native EA: 0x46ef37245d90  ((IJIIJ)I)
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

    // native EA: 0x46ef37245e60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CF0.b(v73);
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

    // native EA: 0x46ef37246a60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CF0.class == 0) {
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
        if (((int)(NativeSupport.raw(91199, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x460043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 91199, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(91200, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 91200, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(91201, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 91201, v86);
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

    // native EA: 0x46ef37247cd0  ((JJ)I)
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
        if (CF0.class == 0) {
            // goto LABEL_138;
        }
        if (CF0.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CF0.n == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CF0.n.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CF0.n[0] != 0) {
            // goto LABEL_7;
        }
        if (CF0.class == 0) {
            // goto LABEL_138;
        }
        if (CF0.m == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CF0.m == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CF0.m.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CF0.m[0] != 0) && ((CF0.m[0] instanceof String) != 0)) {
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
                    v62 = ((-41) + ((v5 >> 35) & 0x7F)) + ((((-41) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CF0.m[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CF0.m[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CF0.m[0].toCharArray();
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
                        if (CF0.class == 0) {
                            break;
                        }
                        if (CF0.n == 0) {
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
                        if (CF0.n == 0) {
                            // goto LABEL_135;
                        }
                        CF0.n[(int)v6] = v50;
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

    // native EA: 0x46ef37248b90  (()V)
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
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v175 = new Object[3];
            Object[] v177 = new Object[4];
            Object[] v179 = new Object[4];
            Object[] v181 = new Object[5];
            Object[] v184 = new Object[5];
            Object[] v187 = new Object[8];
            Object[] v190 = new Object[8];
            Object[] v193 = new Object[4];
            Object[] v194 = new Object[4];
            Object[] v195 = new Object[8];
            Object[] v197 = new Object[8];
            Object[] v199 = new Object[6];
            Object[] v200 = new Object[6];
            Object[] v201 = new Object[6];
            Object[] v202 = new Object[6];
            Object[] v203 = new Object[11];

        if (((int)(NativeSupport.raw(91202, v142))) != 0) {
            if (CF0.m == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(&0x1800360010004E);
            v142 = v38.intern();
            v40 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(env, 91202, v40);
            if (CF0.m == 0) {
                // goto LABEL_65;
            }
        }
        CF0.m[0] = v142;
        CF0.m[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(91203, v141))) != 0) {
            if (CF0.n == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v141 = v42.intern();
            v44 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(env, 91203, v44);
            if (CF0.n == 0) {
                // goto LABEL_65;
            }
        }
        CF0.n[1] = v141;
        if (((int)(NativeSupport.raw(91204, v140))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0xE00170040003A);
            v140 = v45.intern();
            v47 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 91204, v47);
        }
        CF0.m[2] = v140;
        if (((int)(NativeSupport.raw(91205, v139))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x33002500010010);
            v139 = v48.intern();
            v50 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 91205, v50);
        }
        CF0.m[3] = v139;
        CF0.m[4] = Void.TYPE;
        if (((int)(NativeSupport.raw(91206, v138))) != 0) {
            if (CF0.n == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v138 = v51.intern();
            v53 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 91206, v53);
            if (CF0.n == 0) {
                // goto LABEL_65;
            }
        }
        CF0.n[4] = v138;
        if (((int)(NativeSupport.raw(91207, v137))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x57007400620032);
            v137 = v54.intern();
            v56 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 91207, v56);
        }
        CF0.m[5] = v137;
        if (((int)(NativeSupport.raw(91208, v136))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&0x32000400550059);
            v136 = v57.intern();
            v59 = NewGlobalRef(v136);
            v136 = sub_46EF4360ED20(env, 91208, v59);
        }
        CF0.m[6] = v136;
        if (((int)(NativeSupport.raw(91209, v135))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(&0x650042003C005A);
            v135 = v60.intern();
            v62 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(env, 91209, v62);
        }
        CF0.m[7] = v135;
        if (((int)(NativeSupport.raw(91210, v134))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v134 = v63.intern();
            v65 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 91210, v65);
        }
        CF0.m[8] = v134;
        if (((int)(NativeSupport.raw(91211, v133))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x6B001F007E005A);
            v133 = v66.intern();
            v68 = NewGlobalRef(v133);
            v133 = sub_46EF4360ED20(env, 91211, v68);
        }
        CF0.m[9] = v133;
        CF0.m[10] = Integer.TYPE;
        if (((int)(NativeSupport.raw(91212, v132))) != 0) {
            if (CF0.n != 0) {
                // goto LABEL_58;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v69 = NativeSupport.newString(stack);
            v132 = v69.intern();
            v71 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 91212, v71);
            if (CF0.n != 0) {
                // label LABEL_58:
                CF0.n[10] = v132;
                if (((int)(NativeSupport.raw(91213, v131))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v131 = v72.intern();
                    v74 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 91213, v74);
                }
                CF0.m[11] = v131;
                if (((int)(NativeSupport.raw(91214, v130))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v130 = v76.intern();
                    v78 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 91214, v78);
                }
                CF0.m[12] = v130;
                if (((int)(NativeSupport.raw(91215, v129))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v129 = v80.intern();
                    v82 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 91215, v82);
                }
                CF0.m[13] = v129;
                if (((int)(NativeSupport.raw(91216, v128))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v84 = NativeSupport.newString(stack);
                    v128 = v84.intern();
                    v86 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 91216, v86);
                }
                CF0.m[14] = v128;
                if (((int)(NativeSupport.raw(91218, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v127 = v88.intern();
                    v90 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 91218, v90);
                }
                CF0.m[15] = v127;
                if (((int)(NativeSupport.raw(91219, v126))) != 0) {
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
                    v92 = NativeSupport.newString(stack);
                    v126 = v92.intern();
                    v94 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 91219, v94);
                }
                CF0.m[16] = v126;
                if (((int)(NativeSupport.raw(91221, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v125 = v96.intern();
                    v98 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 91221, v98);
                }
                CF0.m[17] = v125;
                if (((int)(NativeSupport.raw(91222, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v100 = NativeSupport.newString(stack);
                    v124 = v100.intern();
                    v102 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 91222, v102);
                }
                CF0.m[18] = v124;
                if (((int)(NativeSupport.raw(91223, v123))) != 0) {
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
                    v123 = v104.intern();
                    v106 = NewGlobalRef(v123);
                    v123 = sub_46EF4360ED20(env, 91223, v106);
                }
                CF0.m[19] = v123;
                if (((int)(NativeSupport.raw(91224, v122))) != 0) {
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
                    v122 = v108.intern();
                    v110 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 91224, v110);
                }
                CF0.m[20] = v122;
                if (((int)(NativeSupport.raw(91225, v121))) != 0) {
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
                    v112 = NativeSupport.newString(stack);
                    v121 = v112.intern();
                    v114 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 91225, v114);
                }
                CF0.m[21] = v121;
                if (((int)(NativeSupport.raw(91226, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v116 = NativeSupport.newString(stack);
                    v120 = v116.intern();
                    v118 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 91226, v118);
                }
                CF0.m[22] = v120;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3724b380  ((JJ)Ljava/lang/Class;)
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

        v53 = CF0.e(arg0);
        v54 = v53;
        if (CF0.m == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CF0.m.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CF0.m[0] == 0) || (v15 = CF0.m[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CF0.m[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CF0.class == 0) {
            // goto LABEL_41;
        }
        if (CF0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CF0.n == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CF0.class, CF0.n);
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
        if (CF0.class == 0) {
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
        if (CF0.class == 0) {
            // goto LABEL_41;
        }
        if (CF0.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CF0.class, CF0.m);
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

    // native EA: 0x46ef3724bb60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3724bfe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CF0.class == 0) {
            // goto LABEL_4;
        }
        if (CF0.c == 0) {
            // goto LABEL_4;
        }
        v30 = CF0.c(arg0);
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
                if (CF0.class == 0) {
                    // goto LABEL_4;
                }
                if (CF0.d == 0) {
                    // goto LABEL_4;
                }
                v30 = CF0.d(v30);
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

    // native EA: 0x46ef3724c3c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CF0.class == 0) {
            // goto LABEL_4;
        }
        if (CF0.e == 0) {
            // goto LABEL_4;
        }
        v150 = CF0.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CF0.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CF0.m == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CF0.m.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CF0.m[0] != 0) {
            v16 = CF0.m[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CF0.n == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CF0.n == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CF0.n.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CF0.n[0] != 0) {
                        v150 = CF0.n[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CF0.n[0] != 0) {
                            v150 = CF0.n[0].substring(v151);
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
                            if (CF0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CF0.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CF0.f(v150);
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
                            if (CF0.n[0] != 0) {
                                v150 = CF0.n[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CF0.n[0] != 0) {
                                    v150 = CF0.n[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CF0.n[0] != 0) {
                                        v150 = CF0.n[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CF0.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CF0.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CF0.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CF0.m == 0) {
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
                                                if (CF0.m == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CF0.m[(int)v151] = v124;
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
                                                        if (CF0.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CF0.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CF0.d(v150);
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
                                            if (CF0.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CF0.n[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(91217, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 91217, v94);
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
                                                if (((int)(NativeSupport.raw(91220, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 91220, v148);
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
                                            if (CF0.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CF0.n[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CF0.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CF0.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CF0.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CF0.f(&0x2C187508C62B5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CF0.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CF0.class == 0) {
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
        v108 = CF0.m[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CF0.m[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CF0.m[0].getKey();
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

    // native EA: 0x46ef3724e3a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3724eb20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CF0.class == 0) {
            // goto LABEL_4;
        }
        if (CF0.c == 0) {
            // goto LABEL_4;
        }
        v37 = CF0.c(arg0);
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
                if (CF0.class == 0) {
                    // goto LABEL_4;
                }
                if (CF0.d == 0) {
                    // goto LABEL_4;
                }
                v37 = CF0.d(v37);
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

    // native EA: 0x46ef3724ef80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CF0.class == 0) {
            // goto LABEL_4;
        }
        if (CF0.e == 0) {
            // goto LABEL_4;
        }
        v315 = CF0.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CF0.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CF0.m == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CF0.m.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CF0.m[0] == 0) || (v16 = CF0.m[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CF0.m[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CF0.m[0] != 0) {
                v315 = CF0.m[0].getKey();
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
        if (CF0.class == 0) {
            // goto LABEL_4;
        }
        if (CF0.f == 0) {
            // goto LABEL_4;
        }
        v315 = CF0.f(v315);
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
                if (CF0.class == 0) {
                    // goto LABEL_4;
                }
                if (CF0.f == 0) {
                    // goto LABEL_4;
                }
                v315 = CF0.f(v315);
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
        if (CF0.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CF0.c == 0) {
                // goto LABEL_4;
            }
            v315 = CF0.c(&AbstractMap.SimpleImmutableEntry.n[0]);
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
            if (((int)(NativeSupport.raw(91227, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 91227, v105);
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
                v315 = CF0.f(&0x2C187508C62B5);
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
                            if (CF0.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CF0.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CF0.d(v315);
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
                        if (CF0.m == 0) {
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
                        if (CF0.m == 0) {
                            // goto LABEL_289;
                        }
                        CF0.m[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(91228, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 91228, v172);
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
                        if (((int)(NativeSupport.raw(91230, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 91230, v197);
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
                        if (CF0.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CF0.m[0].getName();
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
                        if (CF0.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CF0.m[0].getName();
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
                                if (((int)(NativeSupport.raw(91231, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 91231, v223);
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
                        if (CF0.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CF0.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CF0.f(&0x2C187508C62B5);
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
            if (CF0.class == 0) {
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

    // native EA: 0x46ef372524a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 99)) > 0x17) || (, !(_bittest(&8912897, (int)(v139 - 99))))) {
            if (((int)v139) != 250) {
                if (CF0.class == 0) {
                    // goto LABEL_19;
                }
                if (CF0.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CF0.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CF0.class, CF0.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CF0.m == 0) {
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
                v139 = NativeSupport.raw(a1, CF0.class, CF0.m);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CF0.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CF0.class, CF0.e, arg4);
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
                                    if (v139 == 225) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 74) {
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
        if (CF0.class == 0) {
            // goto LABEL_19;
        }
        if (CF0.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CF0.class, CF0.g, arg4);
        v20 = env;
        if (CF0.m == 0) {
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
        v139 = NativeSupport.raw(a1, CF0.class, CF0.m);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CF0.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CF0.class, CF0.e, arg4);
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
                            case 99:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 122:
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
        if (((int)(NativeSupport.raw(91244, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 91244, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(91246, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 91246, v111);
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
        if (((int)(NativeSupport.raw(91247, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 91247, v114);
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

    // native EA: 0x46ef372542b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CF0.b(arg0);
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

    // native EA: 0x46ef37254930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (CF0.class == 0) {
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
        if (CF0.class == 0) {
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
        if (((int)(NativeSupport.raw(91249, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x460043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 91249, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(91250, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 91250, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(91251, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 91251, v79);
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
            super.<init>(v86, CF0.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37255af0  (()V)
    // lift confidence: low
    private static void _1e71a8ad1d491cde193c29ae4a637dc8() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
            int v60;
            long v64;
            long v66;
            long v69;
            long v74;
            long v82;
            long v87;
            long v96;
            long v98;
            long v104;
            long v105;
            long v107;
            long v108;
            long v110;
            int v112;
            int v115;
            long v122;
            long v129;
            long v131;
            long v132;
            long v134;
            int v139;
            int v142;
            int v147;
            long v148;
            int v152;
            long v158;
            long v159;
            long v161;
            long v170;
            int v172;
            int v175;
            long v176;
            int v177;
            int v185;
            long v186;
            long v188;
            int v192;
            long v193;
            int v198;
            long v205;
            long v212;
            long v217;
            long v218;
            long v220;
            long v225;
            long v226;
            long v228;
            long v232;
            long v235;
            int v236;
            long v244;
            int v247;
            int v248;
            long v258;
            long v263;
            long v265;
            long v266;
            long v268;
            long v279;
            long v280;
            long v282;
            long v286;
            long v288;
            long v290;
            long v292;
            long v294;
            long v296;
            long v298;
            long v300;
            long v302;
            int v318;
            int v320;
            long v322;
            int v323;
            long v325;
            int v326;
            long v328;
            int v329;
            long v331;
            int v332;
            int v334;
            int v338;
            long v339;
            int v340;
            long v341;
            int v342;
            long v343;
            int v344;
            long v345;
            int v346;
            long v347;
            int v348;
            long v349;
            int v350;
            long v351;
            int v352;
            long v353;
            int v354;
            int v362;
            long v366;
            long v373;
            long v375;
            long v377;
            long v378;
            long v380;
            long v383;
            long v385;
            long v387;
            long v389;
            long v391;
            long v393;
            long v395;
            long v397;
            int v404;
            int v409;
            long v418;
            long v427;
            long v428;
            long v429;
            long v430;
            long v433;
            long v434;
            long v435;
            long v436;
            long v438;
            long v439;
            long v440;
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
            int v533;
            int v536;
            Object[] v537 = new Object[2];
            Object[] v539 = new Object[2];
            Object[] v541 = new Object[2];
            Object[] v543 = new Object[4];
            Object[] v545 = new Object[4];
            Object[] v546 = new Object[6];
            Object[] v547 = new Object[14];
            Object[] v549 = new Object[46];
            Object[] v550 = new Object[139];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v427 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v427 == 0) {
            // goto LABEL_415;
        }
        v427 = v427.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.cf == 0) {
            // goto LABEL_4;
        }
        v427 = odd.cf(v427);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CF0.class == 0) {
            // goto LABEL_4;
        }
        if (CF0.a == 0) {
            // goto LABEL_4;
        }
        CF0.a = v427;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CF0.a ^ 0x2679C9A6F7EC;
        v427 = (int)(((CF0.a ^ 0x2679C9A6F7EC) >> 32) >>> 32);
        v427 = 23;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v427 = new Object[(int)v427];
        if (v427 == 0) {
            // goto LABEL_4;
        }
        if (CF0.m == 0) {
            // goto LABEL_4;
        }
        CF0.m = v427;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v427 = 23;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v427 = new String[(int)v427];
        if (v427 == 0) {
            // goto LABEL_4;
        }
        if (CF0.n == 0) {
            // goto LABEL_4;
        }
        CF0.n = v427;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CF0.a == 0) {
            // goto LABEL_4;
        }
        CF0.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v427 = 0;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v429.m256i_i64[0] = v25;
        v429.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v429.m256i_i64[0] == 0) {
            // goto LABEL_415;
        }
        super.<init>(v429.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CF0.class == 0) {
            // goto LABEL_4;
        }
        if (CF0.e == 0) {
            // goto LABEL_4;
        }
        CF0.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v429.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(91276, v455))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v69 = env;
            NativeSupport.raw(a1, v66, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v64.findStatic();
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
            v82 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v87 = env;
            NativeSupport.raw(a1, v82, 0, Boolean.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v82[1] = Long.TYPE;
            v82[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v98 = new Object[3];
            v98[0] = v64;
            v98[1] = "\u00e1";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v455 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v455 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v455);
            v455 = sub_46EF4360ED20(a1, 91276, v104);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(91278, v466))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v105 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v466 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v466);
            v45 = sub_46EF4360ED20(a1, 91278, v107);
        }
        v427 = Cipher.getInstance(v45);
        v428 = (int)(((int)(v427 >>> 32)) >>> 32);
        v428 = 2;
        if (((int)(NativeSupport.raw(91280, v465))) != 0) {
        } else {
            __rdtsc();
            v108 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v465 = v108.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v110 = NewGlobalRef(v465);
            v50 = sub_46EF4360ED20(a1, 91280, v110);
        }
        v429.m256i_i64[0] = v50;
        v429.m256i_i64[0] = SecretKeyFactory.getInstance(v429);
        v429.m256i_i32[2] = 8;
        v54 = new byte[8];
        v429.m256i_i64[1] = v54;
        if (v54 != 0) {
            v429.m256i_i64[2] = v54;
            v429.m256i_i32[6] = 0;
            v56 = HIBYTE(CF0.a);
            v430 = (int)(((int)(v56 >>> 32)) >>> 32);
            v438 = (byte)v56;
            v430 = (byte)v56;
            if ((v429.m256i_i32[6] >= v54.length) || (v429.m256i_i32[6] < 0)) {
                // goto LABEL_403;
            }
            NativeSupport.setByteArrayRegion(v54, v429.m256i_u32[6], 1, v430);
            do {
                v429.m256i_i64[2] = v429.m256i_i64[1];
                v429.m256i_i32[6] = 1;
                v430 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v429.m256i_i64[1] == 0) {
                    // goto LABEL_415;
                }
                v115 = v429.m256i_i64[1].length;
                if ((v429.m256i_i32[6] >= v115) || (v429.m256i_i32[6] < 0)) {
                    // goto LABEL_403;
                }
                NativeSupport.setByteArrayRegion(v429.m256i_i64[1], v429.m256i_u32[6], 1, v430);
                if (0 < 0xFF) {
                    v112 = 0 + 1;
                } else {
                    v536 = *v429.m256i_i8;
                    *v429.m256i_i8 = v536;
                }
                v429.m256i_i32[4] = ++v60;
                v429.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v429.m256i_i64[2] = new DESKeySpec();
            if (v429.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v429.m256i_u64[2]) = *(v429.m256i_u64[1]);
            v429.m256i_i64[1] = v429.m256i_i64[3];
            v429.m256i_i64[2] = v429.m256i_i64[3];
            v429.m256i_i64[3] = v429.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v429.m256i_i64[2] == 0) {
                // goto LABEL_415;
            }
            super.<init>(v429.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v429.m256i_i64[0] == 0) {
                // goto LABEL_415;
            }
            v429.m256i_i64[0] = v429.m256i_i64[0].generateSecret(v429.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v122 = new IvParameterSpec();
            v429.m256i_i64[1] = v122;
            if (v122 == 0) {
                // goto LABEL_4;
            }
            v429.m256i_i64[2] = v122;
            v429.m256i_i32[6] = 8;
            v429.m256i_i64[3] = new byte[8];
            if (v429.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v429.m256i_i64[2] == 0) {
                // goto LABEL_415;
            }
            super.<init>(v429.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v427 == 0) {
                // goto LABEL_415;
            }
            v427.init(v428);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v427 = 18;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v129 = new String[(int)v427];
            if (v129 == 0) {
                // goto LABEL_4;
            }
            v427 = 0;
            if (((int)(NativeSupport.raw(91282, v464))) != 0) {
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
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v132 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v464 = v132.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v134 = NewGlobalRef(v464);
                v131 = sub_46EF4360ED20(a1, 91282, v134);
            }
            v427 = sub_46EF4360F510(a1, v131);
            // label LABEL_136:
            v433 = 0;
            v147 = (-1) + 1;
            v428 = (-1) + 1;
            v148 = (int)(((int)(v428 >>> 32)) >>> 32);
            v429.m256i_i32[2] = 24;
            v148 = (24 + (-1)) + 1;
            v429.m256i_i64[0] = v148;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.substring == 0) {
                // goto LABEL_4;
            }
            if (v131 == 0) {
                // goto LABEL_415;
            }
            v427 = v131.substring(v428);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            while (1) {
                v435 = v433;
                v453 = 0;
                v439 = v427;
                v428 = -1;
                if (((int)(NativeSupport.raw(91291, v462))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v159 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v462 = v159.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v161 = NewGlobalRef(v462);
                    v158 = sub_46EF4360ED20(a1, 91291, v161);
                }
                v429.m256i_i64[0] = v158;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v427 == 0) {
                    // goto LABEL_415;
                }
                v428 = v427.getBytes(v429);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v429.m256i_i64[0] = v428;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v427 == 0) {
                    // goto LABEL_415;
                }
                v428 = v427.doFinal(v429);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CF0.class == 0) {
                    // goto LABEL_4;
                }
                if (CF0.a == 0) {
                    // goto LABEL_4;
                }
                v428 = CF0.a(v428);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v428 == 0) {
                    // goto LABEL_415;
                }
                v428 = v428.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v435) >= 0xFF) {
                    v170 = v428;
                } else {
                    v172 = v435 + 1;
                }
                v440 = v172;
                v429.m256i_i32[0] = v453;
                v429.m256i_i64[0] = v428;
                if (((int)v170) == 0) {
                    break;
                }
                if (v129 == 0) {
                    // goto LABEL_415;
                }
                v129[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v427 = v147 + 24;
                v175 = v147 + 24;
                v428 = __PAIR64__((int)(v427 >>> 32), v439);
                if ((v147 + 24) < ((int)v439)) {
                    v428 = v175;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v131 == 0) {
                        // goto LABEL_415;
                    }
                    v427 = v131.charAt(v428);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v198 = v453 + 1;
                    v139 = v440 + 1;
                    v142 = v453 + 1;
                    if (((int)v440) == 255) {
                    }
                    // goto LABEL_136;
                }
                if (((int)(NativeSupport.raw(91290, v463))) != 0) {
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
                    v186 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v463 = v186.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v188 = NewGlobalRef(v463);
                    v176 = sub_46EF4360ED20(a1, 91290, v188);
                }
                v427 = sub_46EF4360F510(a1, v176);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_187:
                v433 = v440;
                v192 = (-1) + 1;
                v428 = v192;
                v193 = (int)(((int)(v428 >>> 32)) >>> 32);
                v429.m256i_i32[2] = 24;
                v193 = 24 + v192;
                v429.m256i_i64[0] = v193;
                if (v176 == 0) {
                    // goto LABEL_415;
                }
                v427 = v176.substring(v428);
                v152 = v453 + 1;
                continue;
                // goto LABEL_4;
            }
            if (v433 == 0) {
                // goto LABEL_415;
            }
            v433[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v427 = v147 + 24;
            v177 = v147 + 24;
            v428 = __PAIR64__((int)(v427 >>> 32), v439);
            if ((v147 + 24) < ((int)v439)) {
                v428 = v177;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v427 == 0) {
                    // goto LABEL_415;
                }
                v427 = v427.charAt(v428);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v440) == 255) {
                } else {
                    v185 = v440 + 1;
                }
                // goto LABEL_187;
            }
            CF0.b = v433;
            v205 = new ConcurrentHashMap();
            if (v205 != 0) {
                if (v205 == 0) {
                    // goto LABEL_415;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CF0.class == 0) {
                    // goto LABEL_4;
                }
                if (CF0.c == 0) {
                    // goto LABEL_4;
                }
                CF0.c = v205;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (HashMap.class == 0) {
                    // goto LABEL_4;
                }
                v212 = new HashMap();
                if (v212 == 0) {
                    // goto LABEL_4;
                }
                v429.m256i_i32[0] = 13;
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v212 == 0) {
                    // goto LABEL_415;
                }
                super.<init>(v429);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CF0.class == 0) {
                    // goto LABEL_4;
                }
                if (CF0.l == 0) {
                    // goto LABEL_4;
                }
                CF0.l = v212;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(91292, v461))) == 0) {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v218 = NativeSupport.newString(stack);
                    v461 = v218.intern();
                    v220 = NewGlobalRef(v461);
                    v217 = sub_46EF4360ED20(a1, 91292, v220);
                    // goto LABEL_223;
                    // goto LABEL_4;
                }
                // label LABEL_223:
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (Cipher.getInstance == 0) {
                    // goto LABEL_4;
                }
                v427 = Cipher.getInstance(v217);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v428 = (int)(((int)(v427 >>> 32)) >>> 32);
                v428 = 2;
                if (((int)(NativeSupport.raw(91294, v460))) == 0) {
                    __rdtsc();
                    v226 = NativeSupport.newString(&4522052);
                    v460 = v226.intern();
                    v228 = NewGlobalRef(v460);
                    v225 = sub_46EF4360ED20(a1, 91294, v228);
                    // goto LABEL_232;
                    // goto LABEL_4;
                }
                // label LABEL_232:
                v429.m256i_i64[0] = v225;
                if (SecretKeyFactory.class == 0) {
                    // goto LABEL_4;
                }
                if (SecretKeyFactory.getInstance == 0) {
                    // goto LABEL_4;
                }
                v429.m256i_i64[0] = SecretKeyFactory.getInstance(v429);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v429.m256i_i32[2] = 8;
                v232 = new byte[8];
                v429.m256i_i64[1] = v232;
                if (v232 == 0) {
                    // goto LABEL_4;
                }
                v429.m256i_i64[2] = v232;
                v429.m256i_i32[6] = 0;
                v430 = __PAIR64__((int)(v56 >>> 32), v438);
                if ((v429.m256i_i32[6] < v232.length) && (v429.m256i_i32[6] >= 0)) {
                    NativeSupport.setByteArrayRegion(v232, v429.m256i_u32[6], 1, v430);
                    do {
                        v429.m256i_i64[2] = v429.m256i_i64[1];
                        v434 = 1;
                        v429.m256i_i32[6] = 1;
                        v244 = ((long)(v14 << 8)) >> 56;
                        v430 = (int)(((int)(v244 >>> 32)) >>> 32);
                        v430 = (byte)v244;
                        if (v429.m256i_i64[1] == 0) {
                            // goto LABEL_415;
                        }
                        v247 = v429.m256i_i64[1].length;
                        if ((v429.m256i_i32[6] >= v247) || (v429.m256i_i32[6] < 0)) {
                            // goto LABEL_403;
                        }
                        NativeSupport.setByteArrayRegion(v429.m256i_i64[1], v429.m256i_u32[6], 1, v430);
                        if (v440 >= 0xFF) {
                            v533 = *v429.m256i_i8;
                            *v429.m256i_i8 = v533;
                        } else {
                            v248 = v440 + 1;
                        }
                        v236 = v434 + 1;
                        v429.m256i_i32[4] = v434 + 1;
                        v429.m256i_i32[6] = 8;
                        v235 = 8 + 8;
                        v434 = v248;
                    } while (v235 != 64);
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v429.m256i_i64[2] = new DESKeySpec();
                    if (v429.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v429.m256i_u64[2]) = *(v429.m256i_u64[1]);
                    v429.m256i_i64[1] = v429.m256i_i64[3];
                    v429.m256i_i64[2] = v429.m256i_i64[3];
                    v429.m256i_i64[3] = v429.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v429.m256i_i64[2] != 0) {
                        super.<init>(v429.m256i_u64[3]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (SecretKeyFactory.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.generateSecret == 0) {
                            // goto LABEL_4;
                        }
                        if (v429.m256i_i64[0] != 0) {
                            v429.m256i_i64[0] = v429.m256i_i64[0].generateSecret(v429.m256i_u64[1]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v258 = new IvParameterSpec();
                            v429.m256i_i64[1] = v258;
                            if (v258 == 0) {
                                // goto LABEL_4;
                            }
                            v429.m256i_i64[2] = v258;
                            v429.m256i_i32[6] = 8;
                            v429.m256i_i64[3] = new byte[8];
                            if (v429.m256i_i64[3] == 0) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v429.m256i_i64[2] != 0) {
                                super.<init>(v429.m256i_u64[3]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Cipher.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.init == 0) {
                                    // goto LABEL_4;
                                }
                                if (v427 != 0) {
                                    v427.init(v428);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v427 = 25;
                                    v263 = new long[25];
                                    if (v263 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v427 = 0;
                                    if (((int)(NativeSupport.raw(91296, v459))) != 0) {
                                        // goto LABEL_273;
                                    }
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v266 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v459 = v266.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v268 = NewGlobalRef(v459);
                                    v265 = sub_46EF4360ED20(a1, 91296, v268);
                                    // label LABEL_273:
                                    v427 = sub_46EF4360F510(a1, v265);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v428 = 0;
                                    v429.m256i_i32[0] = 8;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_276:
                                    v436 = v427;
                                    v434 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v265 != 0) {
                                        v427 = v265.substring(v428);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(91297, v458))) != 0) {
                                            // goto LABEL_284;
                                        }
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v280 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v458 = v280.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v282 = NewGlobalRef(v458);
                                        v279 = sub_46EF4360ED20(a1, 91297, v282);
                                        // label LABEL_284:
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v427 != 0) {
                                            v427 = v427.getBytes(v279);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v428 = 0;
                                            v429.m256i_i64[0] = v427;
                                            v429.m256i_i32[2] = 0;
                                            if (v427 != 0) {
                                                if ((v429.m256i_i32[2] < v427.length) && (v429.m256i_i32[2] >= 0)) {
                                                    v286 = GetPrimitiveArrayCritical(v427, 0);
                                                    v429.m256i_i32[0] = *(v286 + v429.m256i_i32[2]);
                                                    ReleasePrimitiveArrayCritical(v427, v286, 2);
                                                    v429.m256i_i64[0] = ((long)v429.m256i_u32[0]) << 56;
                                                    v429.m256i_i64[1] = v427;
                                                    v429.m256i_i32[4] = 1;
                                                    if ((v429.m256i_i32[4] < v427.length) && (v429.m256i_i32[4] >= 0)) {
                                                        v288 = GetPrimitiveArrayCritical(v427, 0);
                                                        v429.m256i_i32[2] = *(v288 + v429.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v427, v288, 2);
                                                        v429.m256i_i64[2] = 2;
                                                        v429.m256i_i64[0] = ((long)v429.m256i_u8[8]) << 48;
                                                        v429.m256i_i64[1] = v427;
                                                        if ((v429.m256i_i32[4] < v427.length) && (v429.m256i_i32[4] >= 0)) {
                                                            v290 = GetPrimitiveArrayCritical(v427, 0);
                                                            v429.m256i_i32[2] = *(v290 + v429.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v427, v290, 2);
                                                            v429.m256i_i64[2] = 3;
                                                            v429.m256i_i64[0] = ((long)v429.m256i_u8[8]) << 40;
                                                            v429.m256i_i64[1] = v427;
                                                            if ((v429.m256i_i32[4] < v427.length) && (v429.m256i_i32[4] >= 0)) {
                                                                v292 = GetPrimitiveArrayCritical(v427, 0);
                                                                v429.m256i_i32[2] = *(v292 + v429.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v427, v292, 2);
                                                                v429.m256i_i64[2] = 4;
                                                                v429.m256i_i64[0] = ((long)v429.m256i_u8[8]) << 32;
                                                                v429.m256i_i64[1] = v427;
                                                                if ((v429.m256i_i32[4] < v427.length) && (v429.m256i_i32[4] >= 0)) {
                                                                    v294 = GetPrimitiveArrayCritical(v427, 0);
                                                                    v429.m256i_i32[2] = *(v294 + v429.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v427, v294, 2);
                                                                    v429.m256i_i64[2] = 5;
                                                                    v429.m256i_i64[0] = (int)(v429.m256i_i32[2] << 24);
                                                                    v429.m256i_i64[1] = v427;
                                                                    if ((v429.m256i_i32[4] < v427.length) && (v429.m256i_i32[4] >= 0)) {
                                                                        v296 = GetPrimitiveArrayCritical(v427, 0);
                                                                        v429.m256i_i32[2] = *(v296 + v429.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v427, v296, 2);
                                                                        v429.m256i_i64[2] = 6;
                                                                        v429.m256i_i64[0] = v429.m256i_u8[8] << 16;
                                                                        v429.m256i_i64[1] = v427;
                                                                        if ((v429.m256i_i32[4] < v427.length) && (v429.m256i_i32[4] >= 0)) {
                                                                            v298 = GetPrimitiveArrayCritical(v427, 0);
                                                                            v429.m256i_i32[2] = *(v298 + v429.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v427, v298, 2);
                                                                            v429.m256i_i64[2] = 7;
                                                                            v429.m256i_i64[0] = (int)(v429.m256i_i16[4] << 8);
                                                                            v429.m256i_i64[1] = v427;
                                                                            if ((v429.m256i_i32[4] < v427.length) && (v429.m256i_i32[4] >= 0)) {
                                                                                v300 = GetPrimitiveArrayCritical(v427, 0);
                                                                                v429.m256i_i32[2] = *(v300 + v429.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v427, v300, 2);
                                                                                v429.m256i_i64[0] = v429.m256i_u8[8];
                                                                                v429.m256i_i64[1] = 0xFFFFFFFF;
                                                                                *(v429.m256i_u64[1]) = *v429.m256i_i8;
                                                                                v429.m256i_i64[0] = v429.m256i_i64[2];
                                                                                v429.m256i_i32[2] = 8;
                                                                                v302 = new byte[8];
                                                                                v429.m256i_i64[1] = v302;
                                                                                if (v302 != 0) {
                                                                                    v454 = 0 + 1;
                                                                                    while (1) {
                                                                                        v438 = v434;
                                                                                        v436 = v436;
                                                                                        v429.m256i_i64[2] = v302;
                                                                                        v429.m256i_i32[6] = 0;
                                                                                        v430 = (int)(SHIBYTE(v429.m256i_i64[1]));
                                                                                        if (v429.m256i_i32[6] >= v302.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v302, v429.m256i_u32[6], 1, v430);
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v429.m256i_i32[6] = 1;
                                                                                        v430 = (int)(SBYTE6(v429.m256i_i64[1]));
                                                                                        v318 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v318) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v429.m256i_i64[1], v429.m256i_u32[6], 1, v430);
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v429.m256i_i32[6] = 2;
                                                                                        v430 = (int)(SBYTE5(v429.m256i_i64[1]));
                                                                                        v320 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v320) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v429.m256i_i64[1], v429.m256i_u32[6], 1, v430);
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v429.m256i_i32[6] = 3;
                                                                                        v322 = (int)(v429.m256i_i64[1] >>> 32);
                                                                                        v322 = SBYTE4(v429.m256i_i64[1]);
                                                                                        v323 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v323) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v429.m256i_i64[1], v429.m256i_u32[6], 1, v322);
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v429.m256i_i32[6] = 4;
                                                                                        v325 = v429.m256i_i64[1] >> 24;
                                                                                        v325 = SBYTE3(v429.m256i_i64[1]);
                                                                                        v326 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v326) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v429.m256i_i64[1], v429.m256i_u32[6], 1, v325);
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v429.m256i_i32[6] = 5;
                                                                                        v328 = v429.m256i_i64[1] >> 16;
                                                                                        v328 = SBYTE2(v429.m256i_i64[1]);
                                                                                        v329 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v329) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v429.m256i_i64[1], v429.m256i_u32[6], 1, v328);
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v429.m256i_i32[6] = 6;
                                                                                        v331 = v429.m256i_i64[1] >> 8;
                                                                                        v331 = SBYTE1(v429.m256i_i64[1]);
                                                                                        v332 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v332) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v429.m256i_i64[1], v429.m256i_u32[6], 1, v331);
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v429.m256i_i32[6] = 7;
                                                                                        v430 = (int)(((int)(v429.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v430 = (byte)v429.m256i_i64[1];
                                                                                        v334 = v429.m256i_i64[1].length;
                                                                                        if ((v429.m256i_i32[6] >= v334) || (v429.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v429.m256i_i64[1], v429.m256i_u32[6], 1, v430);
                                                                                        v429.m256i_i64[1] = v427;
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v429.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v429.m256i_i64[1] = v429.m256i_i64[1].doFinal(v429.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v429.m256i_i32[4] = 0;
                                                                                        if (v429.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v338 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[4] >= v338) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v339 = GetPrimitiveArrayCritical(v429.m256i_i64[1], 0);
                                                                                        v429.m256i_i32[2] = *(v339 + v429.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v429.m256i_i64[1], v339, 2);
                                                                                        v429.m256i_i64[1] = ((long)v429.m256i_u32[2]) << 56;
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v429.m256i_i32[6] = 1;
                                                                                        v340 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v340) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v341 = GetPrimitiveArrayCritical(v429.m256i_i64[1], 0);
                                                                                        v429.m256i_i32[4] = *(v341 + v429.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v429.m256i_i64[1], v341, 2);
                                                                                        v429.m256i_i64[3] = 2;
                                                                                        v429.m256i_i64[1] = ((long)v429.m256i_u8[16]) << 48;
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v342 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v342) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v343 = GetPrimitiveArrayCritical(v429.m256i_i64[1], 0);
                                                                                        v429.m256i_i32[4] = *(v343 + v429.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v429.m256i_i64[1], v343, 2);
                                                                                        v429.m256i_i64[3] = 3;
                                                                                        v429.m256i_i64[1] = ((long)v429.m256i_u8[16]) << 40;
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v344 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v344) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v345 = GetPrimitiveArrayCritical(v429.m256i_i64[1], 0);
                                                                                        v429.m256i_i32[4] = *(v345 + v429.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v429.m256i_i64[1], v345, 2);
                                                                                        v429.m256i_i64[3] = 4;
                                                                                        v429.m256i_i64[1] = ((long)v429.m256i_u8[16]) << 32;
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v346 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v346) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v347 = GetPrimitiveArrayCritical(v429.m256i_i64[1], 0);
                                                                                        v429.m256i_i32[4] = *(v347 + v429.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v429.m256i_i64[1], v347, 2);
                                                                                        v429.m256i_i64[3] = 5;
                                                                                        v429.m256i_i64[1] = (int)(v429.m256i_i32[4] << 24);
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v348 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v348) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v349 = GetPrimitiveArrayCritical(v429.m256i_i64[1], 0);
                                                                                        v429.m256i_i32[4] = *(v349 + v429.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v429.m256i_i64[1], v349, 2);
                                                                                        v429.m256i_i64[3] = 6;
                                                                                        v429.m256i_i64[1] = v429.m256i_u8[16] << 16;
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v350 = v429.m256i_i64[1].length;
                                                                                        if (v429.m256i_i32[6] >= v350) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[6] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v351 = GetPrimitiveArrayCritical(v429.m256i_i64[1], 0);
                                                                                        v429.m256i_i32[4] = *(v351 + v429.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v429.m256i_i64[1], v351, 2);
                                                                                        v429.m256i_i64[3] = 7;
                                                                                        v429.m256i_i64[1] = (int)(v429.m256i_i16[8] << 8);
                                                                                        v429.m256i_i64[2] = v429.m256i_i64[1];
                                                                                        v352 = v429.m256i_i64[1].length;
                                                                                        if ((v429.m256i_i32[6] >= v352) || (v429.m256i_i32[6] < 0)) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v353 = GetPrimitiveArrayCritical(v429.m256i_i64[1], 0);
                                                                                        v429.m256i_i32[4] = *(v353 + v429.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v429.m256i_i64[1], v353, 2);
                                                                                        v429.m256i_i64[3] = 255;
                                                                                        v429.m256i_i64[1] = v429.m256i_u8[16];
                                                                                        *(v429.m256i_u64[1]) = *v429.m256i_i8;
                                                                                        v429.m256i_i64[0] = v429.m256i_i64[2];
                                                                                        if (v434 >= 0xFF) {
                                                                                        } else {
                                                                                            v354 = v434 + 1;
                                                                                        }
                                                                                        if (v429.m256i_i32[2] != 0) {
                                                                                            if (v263 == 0) {
                                                                                                // goto LABEL_415;
                                                                                            }
                                                                                            if ((((int)v428) >= v263.length) || (((int)v428) < 0)) {
                                                                                                // goto LABEL_403;
                                                                                            }
                                                                                            SetLongArrayRegion(v263, (int)v428, 1, v429.m256i_i64[0]);
                                                                                            v427 = v438;
                                                                                            v428 = v436;
                                                                                            if (((int)v438) < ((int)v436)) {
                                                                                                if (v354 == 255) {
                                                                                                } else {
                                                                                                    v404 = v354 + 1;
                                                                                                }
                                                                                                v428 = v438;
                                                                                                v409 = v438 + 8;
                                                                                                v429.m256i_i32[0] = v438 + 8;
                                                                                                // goto LABEL_276;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(91298, v457))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v373 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v457 = v373.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v375 = NewGlobalRef(v457);
                                                                                                v366 = sub_46EF4360ED20(a1, 91298, v375);
                                                                                            }
                                                                                            v427 = sub_46EF4360F510(a1, v366);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v427 == 0) {
                                                                                                // goto LABEL_415;
                                                                                            }
                                                                                            if ((((int)v366) >= v427.length) || (((int)v366) < 0)) {
                                                                                                // goto LABEL_403;
                                                                                            }
                                                                                            SetLongArrayRegion(v263, (int)v366, 1, v429.m256i_i64[0]);
                                                                                            v427 = v438;
                                                                                            v428 = v436;
                                                                                            if (((int)v438) >= ((int)v436)) {
                                                                                                CF0.g = v263;
                                                                                                v418 = new ConcurrentHashMap();
                                                                                                if (v418 != 0) {
                                                                                                    if (v418 == 0) {
                                                                                                        // goto LABEL_415;
                                                                                                    }
                                                                                                    super.<init>();
                                                                                                    CF0.h = v418;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (v354 == 255) {
                                                                                                // goto LABEL_367;
                                                                                            }
                                                                                            ++v362;
                                                                                        }
                                                                                        // label LABEL_367:
                                                                                        v439 = 0;
                                                                                        v436 = v436;
                                                                                        v428 = v438;
                                                                                        v440 = v438 + 8;
                                                                                        v429.m256i_i32[0] = v438 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v265 == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v427 = v265.substring(v428);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(91299, v456))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v378 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v456 = v378.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v380 = NewGlobalRef(v456);
                                                                                            v377 = sub_46EF4360ED20(a1, 91299, v380);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v427 == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        v427 = v427.getBytes(v377);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v428 = v454;
                                                                                        v429.m256i_i64[0] = v427;
                                                                                        v429.m256i_i32[2] = 0;
                                                                                        if (v427 == 0) {
                                                                                            // goto LABEL_415;
                                                                                        }
                                                                                        if (v429.m256i_i32[2] >= v427.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v383 = GetPrimitiveArrayCritical(v427, 0);
                                                                                        v429.m256i_i32[0] = *(v383 + v429.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v427, v383, 2);
                                                                                        v429.m256i_i64[0] = ((long)v429.m256i_u32[0]) << 56;
                                                                                        v429.m256i_i64[1] = v427;
                                                                                        v429.m256i_i32[4] = 1;
                                                                                        if (v429.m256i_i32[4] >= v427.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v385 = GetPrimitiveArrayCritical(v427, 0);
                                                                                        v429.m256i_i32[2] = *(v385 + v429.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v427, v385, 2);
                                                                                        v429.m256i_i64[2] = 2;
                                                                                        v429.m256i_i64[0] = ((long)v429.m256i_u8[8]) << 48;
                                                                                        v429.m256i_i64[1] = v427;
                                                                                        if (v429.m256i_i32[4] >= v427.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v387 = GetPrimitiveArrayCritical(v427, 0);
                                                                                        v429.m256i_i32[2] = *(v387 + v429.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v427, v387, 2);
                                                                                        v429.m256i_i64[2] = 3;
                                                                                        v429.m256i_i64[0] = ((long)v429.m256i_u8[8]) << 40;
                                                                                        v429.m256i_i64[1] = v427;
                                                                                        if (v429.m256i_i32[4] >= v427.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v389 = GetPrimitiveArrayCritical(v427, 0);
                                                                                        v429.m256i_i32[2] = *(v389 + v429.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v427, v389, 2);
                                                                                        v429.m256i_i64[2] = 4;
                                                                                        v429.m256i_i64[0] = ((long)v429.m256i_u8[8]) << 32;
                                                                                        v429.m256i_i64[1] = v427;
                                                                                        if (v429.m256i_i32[4] >= v427.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v391 = GetPrimitiveArrayCritical(v427, 0);
                                                                                        v429.m256i_i32[2] = *(v391 + v429.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v427, v391, 2);
                                                                                        v429.m256i_i64[2] = 5;
                                                                                        v429.m256i_i64[0] = (int)(v429.m256i_i32[2] << 24);
                                                                                        v429.m256i_i64[1] = v427;
                                                                                        if (v429.m256i_i32[4] >= v427.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v393 = GetPrimitiveArrayCritical(v427, 0);
                                                                                        v429.m256i_i32[2] = *(v393 + v429.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v427, v393, 2);
                                                                                        v429.m256i_i64[2] = 6;
                                                                                        v429.m256i_i64[0] = v429.m256i_u8[8] << 16;
                                                                                        v429.m256i_i64[1] = v427;
                                                                                        if (v429.m256i_i32[4] >= v427.length) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        if (v429.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v395 = GetPrimitiveArrayCritical(v427, 0);
                                                                                        v429.m256i_i32[2] = *(v395 + v429.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v427, v395, 2);
                                                                                        v429.m256i_i64[2] = 7;
                                                                                        v429.m256i_i64[0] = (int)(v429.m256i_i16[4] << 8);
                                                                                        v429.m256i_i64[1] = v427;
                                                                                        if ((v429.m256i_i32[4] >= v427.length) || (v429.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_403;
                                                                                        }
                                                                                        v397 = GetPrimitiveArrayCritical(v427, 0);
                                                                                        v429.m256i_i32[2] = *(v397 + v429.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v427, v397, 2);
                                                                                        *v429.m256i_i8 = v429.m256i_u8[8] | ((int)v429.m256i_u64[0]);
                                                                                        *(v429.m256i_u64[1]) = *v429.m256i_i8;
                                                                                        v429.m256i_i64[0] = v429.m256i_i64[2];
                                                                                        v429.m256i_i32[2] = 8;
                                                                                        v429.m256i_i64[1] = new byte[8];
                                                                                        v454 = v454 + 1;
                                                                                        if (v429.m256i_i64[1] == 0) {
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
                                                // goto LABEL_403;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // label LABEL_415:
                    // label LABEL_416:
                    // goto LABEL_4;
                }
                // label LABEL_403:
                // goto LABEL_416;
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
