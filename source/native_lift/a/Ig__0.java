package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Ig
public class Ig extends ID {

    private static float dH; // F
    public fh dD; // La/fh;
    private static long ab; // J
    private static Object[] pb; // [Ljava/lang/Object;
    private static String[] rb; // [Ljava/lang/String;

    public Ig() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b302c30  ((La/CFe;)V)
    // lift confidence: low
    protected void t(CFe arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x374, ExceptionClear x49, ExceptionOccurred x129, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x82, IsInstanceOf x47, IsSameObject x8, NewGlobalRef x37, NewObjectArray x148, NewStringUTF x74, SetObjectArrayElement x428, Throw x19, ThrowNew x14
        return;
    }

    // native EA: 0x46ef3b318dc0  ((La/CFR;)V)
    // lift confidence: low
    protected void f(CFR arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x3, ExceptionCheck x186, ExceptionClear x22, ExceptionOccurred x51, GetStaticLongField x1, GetStaticObjectField x42, IsInstanceOf x17, IsSameObject x2, NewGlobalRef x18, NewObjectArray x73, NewStringUTF x36, SetObjectArrayElement x213, Throw x9, ThrowNew x6
        return;
    }

    // native EA: 0x46ef3b323b30  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean M(Object[] arg0) {
            long v8;
            byte v10;
            long v13;
            byte v19;
            long v24;
            long v29;
            long v30;
            long v31;
            long v35;
            long v45;
            long v47;
            long v49;
            long v55;
            long v60;
            long v69;
            long v71;
            long v72;
            long v77;
            long v79;
            long v84;
            long v85;
            long v89;
            int v102;
            long v105;
            long v108;
            long v113;
            long v117;
            long v123;
            long v126;
            long v128;
            long v134;
            long v135;
            long v137;
            long v140;
            long v141;
            long v147;
            long v148;
            long v152;
            long v154;
            long v155;
            long v156;
            long v161;
            long v163;
            long v166;
            long v170;
            long v172;
            long v177;
            long v178;
            long v183;
            long v185;
            long v189;
            long v190;
            long v192;
            long v194;
            long v200;
            long v201;
            long v205;
            long v208;
            long v210;
            long v217;
            long v222;
            long v225;
            long v233;
            long v235;
            long v241;
            long v243;
            long v245;
            long v251;
            long v254;
            long v255;
            long v257;
            long v259;
            long v262;
            long v264;
            long v266;
            long v279;

        if (arg0 == 0) {
            // goto LABEL_169;
        }
        if (arg0.length <= 0) {
            // goto LABEL_10;
        }
        if (Long.class == 0) {
            // goto LABEL_172;
        }
        v10 = arg0[0] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_84;
        }
        if (Long.class == 0) {
            // goto LABEL_172;
        }
        if (self.longValue == 0) {
            // goto LABEL_172;
        }
        if (arg0[0] == 0) {
            // goto LABEL_169;
        }
        v13 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (arg0.length <= 1) {
            // label LABEL_10:
            // goto LABEL_170;
        }
        if (OB.class == 0) {
            // goto LABEL_172;
        }
        v19 = arg0[1] instanceof OB;
        if (v19 == 0) {
            // label LABEL_84:
            // goto LABEL_170;
        }
        if (Ig.class == 0) {
            // goto LABEL_172;
        }
        if (Ig.ab == 0) {
            // goto LABEL_172;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (((int)(NativeSupport.raw(80193, v262))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_172;
            }
            if (lookup == 0) {
                // goto LABEL_172;
            }
            v264 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            // goto LABEL_172;
            if (Class.class == 0) {
                // goto LABEL_172;
            }
            v105 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_172;
            }
            v108 = env;
            NativeSupport.raw(a1, v105, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_172;
            }
            v105[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_172;
            }
            v105[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_172;
            }
            v113 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_172;
            }
            if (self.findStatic == 0) {
                // goto LABEL_172;
            }
            v255 = &aBxes[2];
            v264 = v264.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            // goto LABEL_172;
            if (Class.class == 0) {
                // goto LABEL_172;
            }
            v117 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_172;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_172;
            }
            v123 = GetStaticObjectField(Long.class);
            v117[0] = v123;
            v117[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_172;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (Object.class == 0) {
                // goto LABEL_172;
            }
            v128 = new Object[3];
            v128[0] = v264;
            v128[1] = "\u00d4";
            v128[2] = v126;
            if (InternalUtil.class == 0) {
                // goto LABEL_172;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_172;
            }
            v262 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_172;
            }
            v262 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            v134 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 80193, v134);
        }
        if (Object.class == 0) {
            // goto LABEL_172;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_172;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_172;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        v30 = v13 ^ Ig.ab;
        v31 = Long.valueOf();
        v24[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_172;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_172;
        }
        v35 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_172;
        }
        // label LABEL_27:
        while (1) {
            v266 = 0;
            if (arg0[1] == 0) {
                // goto LABEL_34;
            }
            if ((v30 <= 0xEA0851BED86F098) && (v35 != 0)) {
                if (arg0[1] == self) {
                    // label LABEL_34:
                    v8 = (int)v266;
                    // goto LABEL_78;
                }
            } else {
                if (v35 == 0) {
                    v8 = (int)v266;
                    while (1) {
                        if (0 != 0) {
                            // goto LABEL_82;
                        }
                        // label LABEL_78:
                        if (v30 < 0x4DCC57985E16EEFD) {
                            break;
                        }
                        v8 = (int)(v8 + 1);
                        if (((int)v8) >= 0x100) {
                        }
                    }
                    if (0 != 0) {
                        // goto LABEL_173;
                    }
                    return false;
                }
            }
            v45 = env;
            if (IA.class == 0) {
                break;
            }
            if ((NativeSupport.raw(a1, arg0[1], IA.class)) != 0) {
                // goto LABEL_172;
            }
            if (((int)(NativeSupport.raw(80200, v262))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_172;
                }
                if (lookup == 0) {
                    // goto LABEL_172;
                }
                v47 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_172;
                }
                // goto LABEL_172;
                if (Class.class == 0) {
                    // goto LABEL_172;
                }
                v49 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_172;
                }
                v49[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_172;
                }
                v49[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_172;
                }
                v49[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_172;
                }
                v55 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_172;
                }
                // goto LABEL_172;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_172;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_172;
                }
                v254 = &aBxes[2];
                v279 = v47.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_172;
                }
                // goto LABEL_172;
                if (Class.class == 0) {
                    // goto LABEL_172;
                }
                v60 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_172;
                }
                v60[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_172;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_172;
                }
                v60[1] = Long.TYPE;
                v60[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_172;
                }
                v69 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_172;
                }
                if (Object.class == 0) {
                    // goto LABEL_172;
                }
                v71 = new Object[3];
                v71[0] = v47;
                v72 = &aBxes[3];
                v71[1] = v72;
                v71[2] = v69;
                if (InternalUtil.class == 0) {
                    // goto LABEL_172;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_172;
                }
                v262 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_172;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_172;
                }
                v262 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_172;
                }
                v77 = NewGlobalRef(v262);
                v262 = sub_46EF4360ED20(a1, 80200, v77);
            }
            if (Object.class == 0) {
                // goto LABEL_172;
            }
            v79 = new Object[3];
            v79[0] = arg0[1];
            if (Long.class == 0) {
                // goto LABEL_172;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_172;
            }
            v84 = Long.valueOf();
            v79[1] = v84;
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            v85 = Long.valueOf();
            v79[2] = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_172;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_172;
            }
            v89 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            // label LABEL_82:
            v102 = v266 + 1;
            if (v102 >= 0x100) {
                // goto LABEL_27;
            }
        }
        v135 = NativeSupport.raw(a1);
        v137 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
            v156 = env;
            // goto LABEL_129;
        }
        if (((int)(NativeSupport.raw(80197, v262))) != 0) {
            // goto LABEL_116;
        }
        if (Object.class == 0) {
            // goto LABEL_134;
        }
        if (lookup == 0) {
            // goto LABEL_134;
        }
        v161 = Object.lookup();
        // goto LABEL_134;
        v140 = env;
        if (Class.class == 0) {
            // goto LABEL_154;
        }
        v163 = NativeSupport.raw(a1, 3, Class.class, 0);
        v140 = env;
        // label LABEL_154:
        v155 = NativeSupport.raw(a1);
        // goto LABEL_155;
        NativeSupport.raw(a1, v163, 2, v166);
        // label LABEL_134:
        v155 = NativeSupport.exceptionOccurred();
        // goto LABEL_155;
        v172 = env;
        if (self.findStatic == 0) {
            v155 = NativeSupport.raw(a1);
            // goto LABEL_155;
        }
        v257 = NativeSupport.raw(a1, &aBxes[2]);
        v161.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (Pl.class == 0) {
            v205 = NativeSupport.exceptionOccurred();
            // label LABEL_168:
            Throw(v205);
            // goto LABEL_172;
        }
        v177 = env;
        if (Class.class == 0) {
            // goto LABEL_221;
        }
        v178 = NativeSupport.raw(a1, 3, Class.class, 0, v257, v170);
        v177 = env;
        if (Object.class == 0) {
            // goto LABEL_221;
        }
        NativeSupport.raw(a1, v178, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_153;
        }
        v183 = env;
        if (Long.TYPE == 0) {
            v190 = NativeSupport.raw(a1);
            // label LABEL_222:
            v156 = env;
            // label LABEL_129:
            if ((NativeSupport.raw(a1, v190, Pl.class)) != 0) {
                // goto LABEL_157;
            }
            // goto LABEL_204;
        }
        v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v178[1] = v185;
        v178[2] = Long.TYPE;
        // label LABEL_153:
        // goto LABEL_222;
        v177 = env;
        if (Object.class == 0) {
            // label LABEL_221:
            v190 = NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v245 = NativeSupport.raw(a1, 3, Object.class, 0, v178);
        v245[0] = v161;
        v245[1] = "\u00d4";
        v245[2] = v189;
        if (InternalUtil.class == 0) {
            // goto LABEL_153;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_153;
        }
        v262 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_153;
        }
        v262 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        v251 = NewGlobalRef(v262);
        v262 = sub_46EF4360ED20(a1, 80197, v251);
        // label LABEL_116:
        v140 = env;
        if (Object.class == 0) {
            // goto LABEL_154;
        }
        v141 = NativeSupport.raw(a1, 3, Object.class, 0);
        v141[0] = v190;
        if (Long.class == 0) {
            // goto LABEL_134;
        }
        if (Long.class == 0) {
            // goto LABEL_134;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_134;
        }
        v147 = Long.valueOf();
        v141[1] = v147;
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        v148 = Long.valueOf();
        v141[2] = v148;
        if (NativeSupport.hasException()) {
            // goto LABEL_134;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_134;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_134;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_134;
        }
        v152 = InternalUtil.invokeSpread();
        v154 = env;
        if (NativeSupport.hasException()) {
            v155 = NativeSupport.raw(a1);
            // goto LABEL_155;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_134;
        }
        if (v152 != 0) {
            Throw(v152);
            // goto LABEL_134;
        }
        v243 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_134;
        v155 = NativeSupport.raw(a1);
        // label LABEL_155:
        v192 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_204;
        }
        if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
            // label LABEL_204:
            Throw(v155);
            // goto LABEL_172;
        }
        // label LABEL_157:
        if (((int)(NativeSupport.raw(80198, v262))) != 0) {
            // label LABEL_158:
            v194 = new Object[3];
            v194[0] = v155;
            v200 = Long.valueOf();
            v194[1] = v200;
            v201 = Long.valueOf();
            v194[2] = v201;
            v205 = InternalUtil.invokeSpread();
            if (v205 != 0) {
                // goto LABEL_168;
            }
            // label LABEL_169:
            // label LABEL_170:
        } else {
            v208 = Object.lookup();
            v210 = new Class[3];
            v210[0] = MethodHandles.Lookup.class;
            v210[1] = String.class;
            v210[2] = MethodType.class;
            v217 = MethodType.methodType();
            v259 = &aBxes[2];
            v208.findStatic();
            v222 = new Class[3];
            v225 = env;
            NativeSupport.raw(a1, v222, 0, Object.class);
            v222[1] = Long.TYPE;
            v222[2] = Long.TYPE;
            v233 = MethodType.methodType();
            v235 = new Object[3];
            v235[0] = v208;
            v235[1] = "\u00d4";
            v235[2] = v233;
            v262 = InternalUtil.invokeMethodHandle();
            v262 = InternalUtil.spreadOf();
            v241 = NewGlobalRef(v262);
            v262 = sub_46EF4360ED20(a1, 80198, v241);
            // goto LABEL_158;
        }
        // label LABEL_172:
        if (0 != 0) {
            // label LABEL_173:
            PopLocalFrame(0, 0, self);
        }
    }

    // native EA: 0x46ef3b326440  (([Ljava/lang/Object;)La/Il;)
    // lift confidence: low
    private static Il W(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            int v32;
            int v35;
            long v37;
            long v39;
            long v46;
            long v54;
            long v63;
            long v65;
            long v66;
            long v71;
            long v73;
            long v78;
            long v79;
            long v83;
            long v86;
            long v88;
            long v95;
            long v101;
            long v114;
            long v116;
            long v117;
            long v120;
            long v122;
            long v126;
            long v131;
            long v132;
            long v136;
            int v140;
            int v149;
            long v153;
            long v156;
            long v161;
            long v165;
            long v171;
            long v174;
            long v176;
            long v182;
            long v183;
            long v185;
            long v187;
            long v189;
            long v194;
            long v195;
            long v199;
            long v203;
            long v205;
            long v212;
            long v217;
            long v226;
            long v228;
            long v234;
            long v237;
            long v240;
            long v241;
            long v244;
            long v245;
            long v246;
            long v247;
            long v250;
            long v251;
            long v255;
            long v256;

        v245.m256i_i64[0] = arg0;
        v245.m256i_i64[1] = arg0;
        v245.m256i_i32[4] = 1;
        if (arg0 == 0) {
            // goto LABEL_184;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        v245.m256i_i64[1] = arg0[1];
        if (OB.class == 0) {
            // goto LABEL_187;
        }
        if ((arg0[1] instanceof OB) == 0) {
            // goto LABEL_194;
        }
        v245.m256i_i64[1] = arg0;
        v245.m256i_i32[4] = 0;
        if (arg0.length <= 0) {
            // label LABEL_3:
            // goto LABEL_185;
        }
        v245.m256i_i64[1] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_187;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_195;
        }
        // label LABEL_187:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        if (v245.m256i_i64[1] == 0) {
            // label LABEL_184:
            // goto LABEL_185;
        }
        v245.m256i_i64[1] = v245.m256i_i64[1].method();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        if (Ig.class == 0) {
            // goto LABEL_187;
        }
        if (Ig.ab == 0) {
            // goto LABEL_187;
        }
        v245.m256i_i64[0] = Ig.ab;
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v19 = v245.m256i_i64[0] ^ v245.m256i_i64[1];
        v245.m256i_i64[2] = 0x639F61179ED6;
        v245.m256i_i64[0] = 0x392C01C13B5F47C2;
        v245.m256i_i64[1] = v19;
        if (((int)(NativeSupport.raw(80199, v244))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            if (lookup == 0) {
                // goto LABEL_187;
            }
            v247 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            // goto LABEL_187;
            if (Class.class == 0) {
                // goto LABEL_187;
            }
            v153 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_187;
            }
            v156 = env;
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_187;
            }
            v153[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_187;
            }
            v153[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_187;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_187;
            }
            if (self.findStatic == 0) {
                // goto LABEL_187;
            }
            v240 = &aBxes[2];
            v247 = v247.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            // goto LABEL_187;
            if (Class.class == 0) {
                // goto LABEL_187;
            }
            v165 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_187;
            }
            v171 = GetStaticObjectField(Long.class);
            v165[0] = v171;
            v165[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_187;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            v176 = new Object[3];
            v176[0] = v247;
            v176[1] = "\u00d4";
            v176[2] = v174;
            if (InternalUtil.class == 0) {
                // goto LABEL_187;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_187;
            }
            v244 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_187;
            }
            v244 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v182 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 80199, v182);
        }
        if (Object.class == 0) {
            // goto LABEL_187;
        }
        v21 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_187;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_187;
        }
        v26 = Long.valueOf();
        v21[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_187;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_187;
        }
        v31 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v245.m256i_i64[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_187;
        }
        v256 = v19 ^ 0x639F61179ED6;
        v32 = -(v19 != 0);
        if (v19 > 0) {
        }
        // label LABEL_29:
        while (1) {
            v250 = 0;
            v245.m256i_i32[0] = 0;
            v245.m256i_i64[1] = arg0[1];
            v245.m256i_i64[2] = 0x392118870500A14F;
            v245.m256i_i64[3] = v19;
            if (((int)(NativeSupport.raw(80201, v244))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_187;
                }
                if (lookup == 0) {
                    // goto LABEL_187;
                }
                v37 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                // goto LABEL_187;
                if (Class.class == 0) {
                    // goto LABEL_187;
                }
                v39 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_187;
                }
                v39[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_187;
                }
                v39[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_187;
                }
                v39[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_187;
                }
                v46 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                // goto LABEL_187;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_187;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_187;
                }
                &aBxes[2];
                v251 = v37.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (Integer.class == 0) {
                    // goto LABEL_187;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_187;
                }
                if (Class.class == 0) {
                    // goto LABEL_187;
                }
                v54 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_187;
                }
                v54[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_187;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_187;
                }
                v54[1] = Long.TYPE;
                v54[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_187;
                }
                v63 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (Object.class == 0) {
                    // goto LABEL_187;
                }
                v65 = new Object[3];
                v65[0] = v37;
                v66 = &aBxes[3];
                v65[1] = v66;
                v65[2] = v63;
                if (InternalUtil.class == 0) {
                    // goto LABEL_187;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_187;
                }
                v244 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_187;
                }
                v244 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                v71 = NewGlobalRef(v244);
                v244 = sub_46EF4360ED20(a1, 80201, v71);
            }
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            v73 = new Object[3];
            v73[0] = v245.m256i_i64[1];
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_187;
            }
            v78 = Long.valueOf();
            v73[1] = v78;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v79 = Long.valueOf();
            v73[2] = v79;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_187;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_187;
            }
            v83 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (Integer.class == 0) {
                // goto LABEL_187;
            }
            if (self.intValue == 0) {
                // goto LABEL_187;
            }
            v245.m256i_i32[2] = v83.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (v245.m256i_i32[0] >= v245.m256i_i32[2]) {
                // label LABEL_167:
                v245.m256i_i64[0] = 0;
                if (0 == 0) {
                    return null;
                }
                v183 = env;
                // goto LABEL_169;
            }
            v245.m256i_i64[0] = arg0[1];
            v245.m256i_i32[2] = v250;
            v245.m256i_i64[2] = 0x39204DFFC5CA8D8D;
            v245.m256i_i64[3] = v19;
            if (((int)(NativeSupport.raw(80202, v244))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_187;
                }
                if (lookup == 0) {
                    // goto LABEL_187;
                }
                v86 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                // goto LABEL_187;
                if (Class.class == 0) {
                    // goto LABEL_187;
                }
                v88 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_187;
                }
                v88[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_187;
                }
                v88[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_187;
                }
                v88[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_187;
                }
                v95 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                // goto LABEL_187;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_187;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_187;
                }
                v237 = &aBxes[2];
                v255 = v86.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                // goto LABEL_187;
                if (Class.class == 0) {
                    // goto LABEL_187;
                }
                v101 = new Class[4];
                if (Object.class == 0) {
                    // goto LABEL_187;
                }
                v101[0] = Object.class;
                if (Integer.class == 0) {
                    // goto LABEL_187;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_187;
                }
                v101[1] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_187;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_187;
                }
                v101[2] = Long.TYPE;
                v101[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_187;
                }
                v114 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (Object.class == 0) {
                    // goto LABEL_187;
                }
                v116 = new Object[3];
                v116[0] = v86;
                v117 = &aBxes[3];
                v116[1] = v117;
                v116[2] = v114;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_187;
                }
                v244 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_187;
                }
                v244 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_187;
                }
                v120 = NewGlobalRef(v244);
                v244 = sub_46EF4360ED20(a1, 80202, v120);
            }
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            v122 = new Object[4];
            v122[0] = v245.m256i_i64[0];
            if (Integer.class == 0) {
                // goto LABEL_187;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_187;
            }
            v126 = Integer.valueOf();
            v122[1] = v126;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_187;
            }
            v131 = Long.valueOf();
            v122[2] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v132 = Long.valueOf();
            v122[3] = v132;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_187;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_187;
            }
            v136 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v245.m256i_i64[0] = v136;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v245.m256i_i64[1] = v245.m256i_i64[0];
            if (v245.m256i_i64[0] == 0) {
                // goto LABEL_119;
            }
            if (Il.class == 0) {
                v185 = NativeSupport.exceptionOccurred();
                v187 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v185, Pl.class)) != 0) {
                        v245.m256i_i64[0] = v185;
                        v245.m256i_i64[1] = 0x3921C6B8AECF8069;
                        v245.m256i_i64[2] = v19;
                        if (((int)(NativeSupport.raw(80203, v244))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_187;
                            }
                            if (lookup == 0) {
                                // goto LABEL_187;
                            }
                            v203 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            // goto LABEL_187;
                            if (Class.class == 0) {
                                // goto LABEL_187;
                            }
                            v205 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_187;
                            }
                            v205[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_187;
                            }
                            v205[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_187;
                            }
                            v205[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_187;
                            }
                            v212 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            // goto LABEL_187;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_187;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_187;
                            }
                            v241 = &aBxes[2];
                            v203.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            // goto LABEL_187;
                            if (Class.class == 0) {
                                // goto LABEL_187;
                            }
                            v217 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_187;
                            }
                            v217[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_187;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_187;
                            }
                            v217[1] = Long.TYPE;
                            v217[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_187;
                            }
                            v226 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_187;
                            }
                            v228 = new Object[3];
                            v228[0] = v203;
                            v228[1] = "\u00d4";
                            v228[2] = v226;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_187;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_187;
                            }
                            v244 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_187;
                            }
                            v244 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            v234 = NewGlobalRef(v244);
                            v244 = sub_46EF4360ED20(a1, 80203, v234);
                        }
                        v189 = new Object[3];
                        v189[0] = v245.m256i_i64[0];
                        v194 = Long.valueOf();
                        v189[1] = v194;
                        v195 = Long.valueOf();
                        v189[2] = v195;
                        v199 = InternalUtil.invokeSpread();
                        v245.m256i_i64[0] = v199;
                        if (v245.m256i_i64[0] == 0) {
                            // goto LABEL_184;
                        }
                        Throw();
                        // goto LABEL_187;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v185);
                // goto LABEL_187;
            }
            if ((v245.m256i_i64[0] != 0) && ((v245.m256i_i64[0] instanceof Il) != 0)) {
                v245.m256i_i64[0] = v245.m256i_i64[0];
                if (Il.class == 0) {
                    // goto LABEL_187;
                }
                if ((v245.m256i_i64[0] instanceof Il) != 0) {
                    if (0 == 0) {
                        return null;
                    }
                    // label LABEL_197:
                    v183 = env;
                    // label LABEL_169:
                    NativeSupport.raw(a1, v245.m256i_i64[0]);
                    return null;
                }
                // label LABEL_194:
                // label LABEL_195:
                // label LABEL_185:
                // goto LABEL_187;
            }
            v245.m256i_i64[0] = v245.m256i_i64[0];
            // label LABEL_119:
            v245.m256i_i64[1] = v256;
            *(v245.m256i_u64[1]) = *v245.m256i_i8;
            v245.m256i_i64[0] = v245.m256i_i64[2];
            v245.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            v245.m256i_i64[2] = new Object[v245.m256i_u32[4]];
            if (v245.m256i_i64[2] == 0) {
                // goto LABEL_187;
            }
            *(v245.m256i_u64[2]) = *(v245.m256i_u64[1]);
            v140 = *(v245.m256i_u64[2]);
            v245.m256i_i64[1] = v245.m256i_i64[3];
            v245.m256i_i64[2] = v245.m256i_i64[3];
            v246 = 1;
            v245.m256i_i64[3] = v246;
            if (v245.m256i_i64[1] == 0) {
                // goto LABEL_184;
            }
            *((v140) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            *(v245.m256i_u64[1]) = *v245.m256i_i8;
            v245.m256i_i64[0] = v245.m256i_i64[2];
            *(v245.m256i_u64[2]) = *(v245.m256i_u64[1]);
            v245.m256i_i64[1] = v245.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_187;
            }
            v245.m256i_i64[2] = Long.valueOf(v245.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v245.m256i_i32[6] = 0;
            v245.m256i_i64[2] = v245.m256i_i64[3];
            v245.m256i_i64[3] = v245.m256i_i64[2];
            v245.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (Ig.class == 0) {
                // goto LABEL_187;
            }
            if (Ig.W == 0) {
                // goto LABEL_187;
            }
            v245.m256i_i64[0] = Ig.W(v245);
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v245.m256i_i64[0] = v245.m256i_i64[0];
            *(v245.m256i_u64[1]) = __PAIR64__((int)(v19 >>> 32), 1);
            if (v19 <= 0) {
                // goto LABEL_137;
            }
            if (v245.m256i_i64[0] == 0) {
                // goto LABEL_136;
            }
            if (v245.m256i_i64[0] != 0) {
                break;
            }
            v149 = v250 + 1;
            // label LABEL_136:
            v245.m256i_i64[0] = v245.m256i_i64[0];
            // label LABEL_137:
            if (v245.m256i_i64[0] == 0) {
                // goto LABEL_167;
            }
            v35 = 0 + 1;
            if (0 >= 0xFF) {
                v245.m256i_i64[0] = v245.m256i_i64[0];
                // goto LABEL_29;
            }
        }
        v245.m256i_i64[0] = v245.m256i_i64[0];
        if (0 != 0) {
            // goto LABEL_197;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b3290c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b3290d0  ((JJ)I)
    // lift confidence: low
    private static int q(long arg0, long arg1) {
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
        if (Ig.class == 0) {
            // goto LABEL_138;
        }
        if (Ig.rb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Ig.rb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Ig.rb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Ig.rb[0] != 0) {
            // goto LABEL_7;
        }
        if (Ig.class == 0) {
            // goto LABEL_138;
        }
        if (Ig.pb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Ig.pb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Ig.pb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Ig.pb[0] != 0) && ((Ig.pb[0] instanceof String) != 0)) {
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
                    v62 = ((-31) + ((v5 >> 35) & 0x7F)) + ((((-31) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Ig.pb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Ig.pb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Ig.pb[0].toCharArray();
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
                        if (Ig.class == 0) {
                            break;
                        }
                        if (Ig.rb == 0) {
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
                        if (Ig.rb == 0) {
                            // goto LABEL_135;
                        }
                        Ig.rb[(int)v6] = v50;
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

    // native EA: 0x46ef3b32cfe0  (()V)
    // lift confidence: low
    private static void r() {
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
            long v111;
            long v113;
            long v115;
            long v117;
            long v119;
            long v121;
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
            long v211;
            long v213;
            long v215;
            long v217;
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
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            Object[] v326 = new Object[3];
            Object[] v329 = new Object[4];
            Object[] v332 = new Object[3];
            Object[] v334 = new Object[4];
            Object[] v336 = new Object[4];
            Object[] v338 = new Object[5];
            Object[] v341 = new Object[5];
            Object[] v344 = new Object[5];
            Object[] v347 = new Object[5];
            Object[] v350 = new Object[5];
            Object[] v353 = new Object[5];
            Object[] v356 = new Object[5];
            Object[] v359 = new Object[5];
            Object[] v362 = new Object[5];
            Object[] v365 = new Object[5];
            Object[] v368 = new Object[8];
            Object[] v371 = new Object[8];
            Object[] v384 = new Object[8];
            Object[] v387 = new Object[4];
            Object[] v388 = new Object[8];
            Object[] v390 = new Object[7];
            Object[] v392 = new Object[6];
            Object[] v393 = new Object[6];
            Object[] v394 = new Object[6];
            Object[] v395 = new Object[6];
            Object[] v396 = new Object[6];
            Object[] v397 = new Object[6];
            Object[] v398 = new Object[6];
            Object[] v399 = new Object[6];
            Object[] v400 = new Object[6];
            Object[] v401 = new Object[6];
            Object[] v402 = new Object[8];
            Object[] v403 = new Object[13];

        if (((int)(NativeSupport.raw(80207, v264))) != 0) {
            if (Ig.pb != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(&0x49001B00400019);
            v264 = v38.intern();
            v40 = NewGlobalRef(v264);
            v264 = sub_46EF4360ED20(env, 80207, v40);
            if (Ig.pb != 0) {
                // label LABEL_7:
                Ig.pb[0] = v264;
                if (((int)(NativeSupport.raw(80208, v263))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x7A002C005B002E);
                    v263 = v42.intern();
                    v44 = NewGlobalRef(v263);
                    v263 = sub_46EF4360ED20(env, 80208, v44);
                }
                Ig.pb[1] = v263;
                if (((int)(NativeSupport.raw(80209, v262))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x6300640040005D);
                    v262 = v45.intern();
                    v47 = NewGlobalRef(v262);
                    v262 = sub_46EF4360ED20(env, 80209, v47);
                }
                Ig.pb[2] = v262;
                if (((int)(NativeSupport.raw(80210, v261))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x38006D006C0069);
                    v261 = v48.intern();
                    v50 = NewGlobalRef(v261);
                    v261 = sub_46EF4360ED20(env, 80210, v50);
                }
                Ig.pb[3] = v261;
                Ig.pb[4] = Integer.TYPE;
                if (((int)(NativeSupport.raw(80212, v260))) != 0) {
                    if (Ig.rb != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v260 = v51.intern();
                    v53 = NewGlobalRef(v260);
                    v260 = sub_46EF4360ED20(env, 80212, v53);
                    if (Ig.rb != 0) {
                        // label LABEL_26:
                        Ig.rb[4] = v260;
                        Ig.pb[5] = Void.TYPE;
                        if (((int)(NativeSupport.raw(80213, v259))) != 0) {
                            if (Ig.rb != 0) {
                                // goto LABEL_36;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v259 = v54.intern();
                            v56 = NewGlobalRef(v259);
                            v259 = sub_46EF4360ED20(env, 80213, v56);
                            if (Ig.rb != 0) {
                                // label LABEL_36:
                                Ig.rb[5] = v259;
                                if (((int)(NativeSupport.raw(80214, v258))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x67003C007E007B);
                                    v258 = v57.intern();
                                    v59 = NewGlobalRef(v258);
                                    v258 = sub_46EF4360ED20(env, 80214, v59);
                                }
                                Ig.pb[6] = v258;
                                if (((int)(NativeSupport.raw(80215, v257))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x620077003A0073);
                                    v257 = v60.intern();
                                    v62 = NewGlobalRef(v257);
                                    v257 = sub_46EF4360ED20(env, 80215, v62);
                                }
                                Ig.pb[7] = v257;
                                Ig.pb[8] = Float.TYPE;
                                if (((int)(NativeSupport.raw(80216, v256))) != 0) {
                                    if (Ig.rb != 0) {
                                        // label LABEL_52:
                                        Ig.rb[8] = v256;
                                        if (((int)(NativeSupport.raw(80217, v255))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x5C0009006F005F);
                                            v255 = v66.intern();
                                            v68 = NewGlobalRef(v255);
                                            v255 = sub_46EF4360ED20(env, 80217, v68);
                                        }
                                        Ig.pb[9] = v255;
                                        if (((int)(NativeSupport.raw(80218, v254))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x18003300370015);
                                            v254 = v69.intern();
                                            v71 = NewGlobalRef(v254);
                                            v254 = sub_46EF4360ED20(env, 80218, v71);
                                        }
                                        Ig.pb[10] = v254;
                                        if (((int)(NativeSupport.raw(80219, v253))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x62007E001A000E);
                                            v253 = v72.intern();
                                            v74 = NewGlobalRef(v253);
                                            v253 = sub_46EF4360ED20(env, 80219, v74);
                                        }
                                        Ig.pb[11] = v253;
                                        Ig.pb[12] = Boolean.TYPE;
                                        if (((int)(NativeSupport.raw(80220, v252))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v83 = NativeSupport.newString(stack);
                                            v252 = v83.intern();
                                            v85 = NewGlobalRef(v252);
                                            v252 = sub_46EF4360ED20(env, 80220, v85);
                                        }
                                        if (Ig.rb != 0) {
                                            Ig.rb[12] = v252;
                                            if (((int)(NativeSupport.raw(80221, v251))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x4B005B004F0068);
                                                v251 = v87.intern();
                                                v89 = NewGlobalRef(v251);
                                                v251 = sub_46EF4360ED20(env, 80221, v89);
                                            }
                                            Ig.pb[13] = v251;
                                            if (((int)(NativeSupport.raw(80222, v250))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(stack);
                                                v250 = v91.intern();
                                                v93 = NewGlobalRef(v250);
                                                v250 = sub_46EF4360ED20(env, 80222, v93);
                                            }
                                            Ig.pb[14] = v250;
                                            if (((int)(NativeSupport.raw(80223, v249))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x6C003100060046);
                                                v249 = v95.intern();
                                                v97 = NewGlobalRef(v249);
                                                v249 = sub_46EF4360ED20(env, 80223, v97);
                                            }
                                            Ig.pb[15] = v249;
                                            if (((int)(NativeSupport.raw(80224, v248))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x50026002D002C);
                                                v248 = v99.intern();
                                                v101 = NewGlobalRef(v248);
                                                v248 = sub_46EF4360ED20(env, 80224, v101);
                                            }
                                            Ig.pb[16] = v248;
                                            if (((int)(NativeSupport.raw(80225, v247))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v103 = NativeSupport.newString(stack);
                                                v247 = v103.intern();
                                                v105 = NewGlobalRef(v247);
                                                v247 = sub_46EF4360ED20(env, 80225, v105);
                                            }
                                            Ig.pb[17] = v247;
                                            if (((int)(NativeSupport.raw(80226, v246))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v246 = v107.intern();
                                                v109 = NewGlobalRef(v246);
                                                v246 = sub_46EF4360ED20(env, 80226, v109);
                                            }
                                            Ig.pb[18] = v246;
                                            if (((int)(NativeSupport.raw(80227, v245))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v245 = v111.intern();
                                                v113 = NewGlobalRef(v245);
                                                v245 = sub_46EF4360ED20(env, 80227, v113);
                                            }
                                            Ig.pb[19] = v245;
                                            if (((int)(NativeSupport.raw(80228, v244))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v244 = v115.intern();
                                                v117 = NewGlobalRef(v244);
                                                v244 = sub_46EF4360ED20(env, 80228, v117);
                                            }
                                            Ig.pb[20] = v244;
                                            if (((int)(NativeSupport.raw(80229, v243))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v243 = v119.intern();
                                                v121 = NewGlobalRef(v243);
                                                v243 = sub_46EF4360ED20(env, 80229, v121);
                                            }
                                            Ig.pb[21] = v243;
                                            if (((int)(NativeSupport.raw(80230, v242))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v242 = v123.intern();
                                                v125 = NewGlobalRef(v242);
                                                v242 = sub_46EF4360ED20(env, 80230, v125);
                                            }
                                            Ig.pb[22] = v242;
                                            if (((int)(NativeSupport.raw(80231, v241))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v241 = v127.intern();
                                                v129 = NewGlobalRef(v241);
                                                v241 = sub_46EF4360ED20(env, 80231, v129);
                                            }
                                            Ig.pb[23] = v241;
                                            if (((int)(NativeSupport.raw(80232, v240))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v240 = v131.intern();
                                                v133 = NewGlobalRef(v240);
                                                v240 = sub_46EF4360ED20(env, 80232, v133);
                                            }
                                            Ig.pb[24] = v240;
                                            if (((int)(NativeSupport.raw(80233, v239))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v239 = v135.intern();
                                                v137 = NewGlobalRef(v239);
                                                v239 = sub_46EF4360ED20(env, 80233, v137);
                                            }
                                            Ig.pb[25] = v239;
                                            if (((int)(NativeSupport.raw(80234, v238))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v238 = v139.intern();
                                                v141 = NewGlobalRef(v238);
                                                v238 = sub_46EF4360ED20(env, 80234, v141);
                                            }
                                            Ig.pb[26] = v238;
                                            if (((int)(NativeSupport.raw(80235, v237))) != 0) {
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
                                                v143 = NativeSupport.newString(stack);
                                                v237 = v143.intern();
                                                v145 = NewGlobalRef(v237);
                                                v237 = sub_46EF4360ED20(env, 80235, v145);
                                            }
                                            Ig.pb[27] = v237;
                                            if (((int)(NativeSupport.raw(80236, v236))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v236 = v147.intern();
                                                v149 = NewGlobalRef(v236);
                                                v236 = sub_46EF4360ED20(env, 80236, v149);
                                            }
                                            Ig.pb[28] = v236;
                                            if (((int)(NativeSupport.raw(80238, v235))) != 0) {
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
                                                v151 = NativeSupport.newString(&0x7B002B00550078);
                                                v235 = v151.intern();
                                                v153 = NewGlobalRef(v235);
                                                v235 = sub_46EF4360ED20(env, 80238, v153);
                                            }
                                            Ig.pb[29] = v235;
                                            if (((int)(NativeSupport.raw(80240, v234))) != 0) {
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
                                                v155 = NativeSupport.newString(stack);
                                                v234 = v155.intern();
                                                v157 = NewGlobalRef(v234);
                                                v234 = sub_46EF4360ED20(env, 80240, v157);
                                            }
                                            Ig.pb[30] = v234;
                                            if (((int)(NativeSupport.raw(80242, v233))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v233 = v159.intern();
                                                v161 = NewGlobalRef(v233);
                                                v233 = sub_46EF4360ED20(env, 80242, v161);
                                            }
                                            Ig.pb[31] = v233;
                                            if (((int)(NativeSupport.raw(80244, v232))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v232 = v163.intern();
                                                v165 = NewGlobalRef(v232);
                                                v232 = sub_46EF4360ED20(env, 80244, v165);
                                            }
                                            Ig.pb[32] = v232;
                                            if (((int)(NativeSupport.raw(80245, v231))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v231 = v167.intern();
                                                v169 = NewGlobalRef(v231);
                                                v231 = sub_46EF4360ED20(env, 80245, v169);
                                            }
                                            Ig.pb[33] = v231;
                                            if (((int)(NativeSupport.raw(80246, v230))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v230 = v171.intern();
                                                v173 = NewGlobalRef(v230);
                                                v230 = sub_46EF4360ED20(env, 80246, v173);
                                            }
                                            Ig.pb[34] = v230;
                                            if (((int)(NativeSupport.raw(80247, v229))) != 0) {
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
                                                v175 = NativeSupport.newString(stack);
                                                v229 = v175.intern();
                                                v177 = NewGlobalRef(v229);
                                                v229 = sub_46EF4360ED20(env, 80247, v177);
                                            }
                                            Ig.pb[35] = v229;
                                            if (((int)(NativeSupport.raw(80248, v228))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v228 = v179.intern();
                                                v181 = NewGlobalRef(v228);
                                                v228 = sub_46EF4360ED20(env, 80248, v181);
                                            }
                                            Ig.pb[36] = v228;
                                            if (((int)(NativeSupport.raw(80249, v227))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v227 = v183.intern();
                                                v185 = NewGlobalRef(v227);
                                                v227 = sub_46EF4360ED20(env, 80249, v185);
                                            }
                                            Ig.pb[37] = v227;
                                            if (((int)(NativeSupport.raw(80250, v226))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v226 = v187.intern();
                                                v189 = NewGlobalRef(v226);
                                                v226 = sub_46EF4360ED20(env, 80250, v189);
                                            }
                                            Ig.pb[38] = v226;
                                            if (((int)(NativeSupport.raw(80251, v225))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v191 = NativeSupport.newString(stack);
                                                v225 = v191.intern();
                                                v193 = NewGlobalRef(v225);
                                                v225 = sub_46EF4360ED20(env, 80251, v193);
                                            }
                                            Ig.pb[39] = v225;
                                            if (((int)(NativeSupport.raw(80252, v224))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v224 = v195.intern();
                                                v197 = NewGlobalRef(v224);
                                                v224 = sub_46EF4360ED20(env, 80252, v197);
                                            }
                                            Ig.pb[40] = v224;
                                            if (((int)(NativeSupport.raw(80253, v223))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v223 = v199.intern();
                                                v201 = NewGlobalRef(v223);
                                                v223 = sub_46EF4360ED20(env, 80253, v201);
                                            }
                                            Ig.pb[41] = v223;
                                            if (((int)(NativeSupport.raw(80254, v222))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v203 = NativeSupport.newString(stack);
                                                v222 = v203.intern();
                                                v205 = NewGlobalRef(v222);
                                                v222 = sub_46EF4360ED20(env, 80254, v205);
                                            }
                                            Ig.pb[42] = v222;
                                            if (((int)(NativeSupport.raw(80255, v221))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v221 = v207.intern();
                                                v209 = NewGlobalRef(v221);
                                                v221 = sub_46EF4360ED20(env, 80255, v209);
                                            }
                                            Ig.pb[43] = v221;
                                            if (((int)(NativeSupport.raw(80324, v220))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v211 = NativeSupport.newString(stack);
                                                v220 = v211.intern();
                                                v213 = NewGlobalRef(v220);
                                                v220 = sub_46EF4360ED20(env, 80324, v213);
                                            }
                                            Ig.pb[44] = v220;
                                            if (((int)(NativeSupport.raw(80326, v219))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v215 = NativeSupport.newString(stack);
                                                v219 = v215.intern();
                                                v217 = NewGlobalRef(v219);
                                                v219 = sub_46EF4360ED20(env, 80326, v217);
                                            }
                                            Ig.pb[45] = v219;
                                            return;
                                        }
                                        // label LABEL_135:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v256 = v63.intern();
                                    v65 = NewGlobalRef(v256);
                                    v256 = sub_46EF4360ED20(env, 80216, v65);
                                    if (Ig.rb != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_135;
                            }
                        }
                        // goto LABEL_135;
                    }
                }
                // goto LABEL_135;
            }
        }
        // goto LABEL_135;
    }

    // native EA: 0x46ef3b329f90  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class r(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = Ig.q(arg0);
        v54 = v53;
        if (Ig.pb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Ig.pb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Ig.pb[0] == 0) || (v15 = Ig.pb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Ig.pb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Ig.class == 0) {
            // goto LABEL_41;
        }
        if (Ig.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Ig.rb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Ig.class, Ig.rb);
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
        if (Ig.class == 0) {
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
        if (Ig.class == 0) {
            // goto LABEL_41;
        }
        if (Ig.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Ig.class, Ig.pb);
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

    // native EA: 0x46ef3b32a770  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field i(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3b32abf0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field j(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Ig.class == 0) {
            // goto LABEL_4;
        }
        if (Ig.i == 0) {
            // goto LABEL_4;
        }
        v30 = Ig.i(arg0);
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
                if (Ig.class == 0) {
                    // goto LABEL_4;
                }
                if (Ig.j == 0) {
                    // goto LABEL_4;
                }
                v30 = Ig.j(v30);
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

    // native EA: 0x46ef3b32afd0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field s(long arg0, long arg1) {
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

        if (Ig.class == 0) {
            // goto LABEL_4;
        }
        if (Ig.q == 0) {
            // goto LABEL_4;
        }
        v150 = Ig.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ig.pb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Ig.pb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Ig.pb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Ig.pb[0] != 0) {
            v16 = Ig.pb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Ig.rb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Ig.rb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Ig.rb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Ig.rb[0] != 0) {
                        v150 = Ig.rb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Ig.rb[0] != 0) {
                            v150 = Ig.rb[0].substring(v151);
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
                            if (Ig.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Ig.r == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Ig.r(v150);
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
                            if (Ig.rb[0] != 0) {
                                v150 = Ig.rb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Ig.rb[0] != 0) {
                                    v150 = Ig.rb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Ig.rb[0] != 0) {
                                        v150 = Ig.rb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Ig.r(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Ig.i == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Ig.i(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Ig.pb == 0) {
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
                                                if (Ig.pb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Ig.pb[(int)v151] = v124;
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
                                                        if (Ig.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Ig.j == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Ig.j(v150);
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
                                            if (Ig.rb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Ig.rb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(80206, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 80206, v94);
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
                                                if (((int)(NativeSupport.raw(80211, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 80211, v148);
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
                                            if (Ig.rb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Ig.rb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Ig.rb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Ig.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Ig.r == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Ig.r(&0x478C21D213ECA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Ig.rb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Ig.class == 0) {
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
        v108 = Ig.pb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Ig.pb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Ig.pb[0].getKey();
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

    // native EA: 0x46ef3b331ec0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method i(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3b332640  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method j(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Ig.class == 0) {
            // goto LABEL_4;
        }
        if (Ig.i == 0) {
            // goto LABEL_4;
        }
        v37 = Ig.i(arg0);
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
                if (Ig.class == 0) {
                    // goto LABEL_4;
                }
                if (Ig.j == 0) {
                    // goto LABEL_4;
                }
                v37 = Ig.j(v37);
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

    // native EA: 0x46ef3b332aa0  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method t(long arg0, long arg1) {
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

        if (Ig.class == 0) {
            // goto LABEL_4;
        }
        if (Ig.q == 0) {
            // goto LABEL_4;
        }
        v315 = Ig.q(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Ig.pb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Ig.pb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Ig.pb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Ig.pb[0] == 0) || (v16 = Ig.pb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Ig.pb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Ig.pb[0] != 0) {
                v315 = Ig.pb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.rb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.rb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.rb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.rb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.rb[0].substring(v316);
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
        if (Ig.class == 0) {
            // goto LABEL_4;
        }
        if (Ig.r == 0) {
            // goto LABEL_4;
        }
        v315 = Ig.r(v315);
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
        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.rb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.rb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.rb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.rb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.rb[0].substring(v316);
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
                if (Ig.class == 0) {
                    // goto LABEL_4;
                }
                if (Ig.r == 0) {
                    // goto LABEL_4;
                }
                v315 = Ig.r(v315);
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
        if (Ig.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Ig.i == 0) {
                // goto LABEL_4;
            }
            v315 = Ig.i(&AbstractMap.SimpleImmutableEntry.rb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.rb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(80237, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 80237, v105);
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
            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.rb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Ig.r(&0x478C21D213ECA);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.rb[0].getInterfaces();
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
                            if (Ig.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Ig.j == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Ig.j(v315);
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
                        if (Ig.pb == 0) {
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
                        if (Ig.pb == 0) {
                            // goto LABEL_289;
                        }
                        Ig.pb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(80239, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 80239, v172);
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
                        if (((int)(NativeSupport.raw(80241, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 80241, v197);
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
                        if (Ig.pb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Ig.pb[0].getName();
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
                        if (Ig.pb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Ig.pb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.rb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.rb[0][0];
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
                                if (((int)(NativeSupport.raw(80243, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 80243, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.rb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.rb[0].toString();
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
                        if (Ig.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Ig.r == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Ig.r(&0x478C21D213ECA);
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
            if (Ig.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.pb == 0) {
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
        if (Class.pb == 0) {
            // goto LABEL_289;
        }
        Class.pb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3b335fc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 199)) > 0x34) || (, !(_bittest64(&0x18000000000001, (int)(v139 + 57))))) {
            if (((int)v139) != 66) {
                if (Ig.class == 0) {
                    // goto LABEL_19;
                }
                if (Ig.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Ig.t == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Ig.class, Ig.t, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Ig.pb == 0) {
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
                v139 = NativeSupport.raw(a1, Ig.class, Ig.pb);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Ig.q == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Ig.class, Ig.q, arg4);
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
                                    if (v139 == 212) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 115) {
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
        if (Ig.class == 0) {
            // goto LABEL_19;
        }
        if (Ig.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Ig.class, Ig.s, arg4);
        v20 = env;
        if (Ig.pb == 0) {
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
        v139 = NativeSupport.raw(a1, Ig.class, Ig.pb);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Ig.q == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Ig.class, Ig.q, arg4);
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
                            case 250:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 199:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 66:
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
        if (((int)(NativeSupport.raw(80256, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 80256, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(80257, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 80257, v111);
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
        if (((int)(NativeSupport.raw(80258, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 80258, v114);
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

    // native EA: 0x46ef3b337dd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object e(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = Ig.e(arg0);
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

    // native EA: 0x46ef3b338450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite e(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (Ig.class == 0) {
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
        if (Ig.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, &aBxes[2]);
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
        if (((int)(NativeSupport.raw(80259, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 80259, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(80260, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 80260, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(80261, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 80261, v79);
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
            super.<init>(v86, Ig.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b339600  (()V)
    // lift confidence: high
    private static void _d6afd02ad37f7932276890c986988f06() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Ig.ab = odd.rJ(v5.lookupClass());
            Ig.pb = new Object[(int)46];
            Ig.rb = new String[(int)46];
            Ig.r();
        }
    }

}
