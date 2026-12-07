package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Tb
public class Tb implements m_ {

    private static double h; // D
    private tt Q; // La/tt;
    private mz r; // La/mz;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long e; // J
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public Tb(tt arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef4063bfe0  (()La/tt;)
    // lift confidence: high
    public tt X() {
            return self.Q;
    }

    // native EA: 0x46ef4063c0e0  ((La/mz;)V)
    // lift confidence: high
    public void J(mz arg0) {
        self.r = arg0;
    }

    // native EA: 0x46ef4063c1d0  (()La/cI;)
    // lift confidence: low
    public cI l() {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, ExceptionCheck x155, ExceptionClear x162, ExceptionOccurred x172, GetObjectField x5, GetStaticLongField x1, GetStaticObjectField x41, IsInstanceOf x159, NewGlobalRef x14, NewObjectArray x56, NewStringUTF x28, SetObjectArrayElement x164, Throw x2, ThrowNew x8
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef40648860  ((La/x;)F)
    // lift confidence: low
    public float G(x arg0) {
            long v10;
            long v11;
            long v17;
            long v18;
            long v22;
            long v24;
            long v25;
            long v27;
            long v29;
            long v36;
            long v40;
            long v43;
            long v47;
            long v50;
            long v53;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v73;
            long v77;
            long v78;
            long v82;
            long v84;
            long v91;
            long v96;
            long v99;
            long v107;
            long v109;
            long v115;
            byte v116;
            long v118;
            long v120;
            long v125;
            long v129;
            long v130;

        if (((int)(NativeSupport.raw(62697, v129))) != 0) {
            // goto LABEL_5;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (lookup == 0) {
            // goto LABEL_19;
        }
        v27 = Object.lookup();
        // goto LABEL_19;
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_44;
        }
        v29 = NativeSupport.raw(a1, 3, Class.class, 0);
        v10 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v29, 0, MethodHandles.Lookup.class);
        v10 = env;
        if (String.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v29, 1, String.class);
        v10 = env;
        if (MethodType.class == 0) {
            // goto LABEL_44;
        }
        NativeSupport.raw(a1, v29, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v36 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Tb.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v40 = env;
        v125 = NativeSupport.raw(a1, aBxes);
        v130 = v27.findStatic();
        // goto LABEL_19;
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_44;
        }
        v43 = NativeSupport.raw(a1, 2, Class.class, 0, v125, v36);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v47 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_92;
        }
        v50 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v43[0] = v50;
        v43[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        v53 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v10 = env;
        if (Object.class == 0) {
            // label LABEL_44:
            v25 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        v55 = NativeSupport.raw(a1, 3, Object.class, 0, v43);
        v55[0] = v27;
        v55[1] = "i";
        v55[2] = v53;
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_19;
        }
        v129 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_19;
        }
        v129 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v61 = NewGlobalRef(v129);
        v129 = sub_46EF4360ED20(a1, 62697, v61);
        // label LABEL_5:
        v10 = env;
        v11 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v17 = Long.valueOf();
        v11[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v18 = Long.valueOf();
        v11[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_19;
        }
        v22 = InternalUtil.invokeSpread();
        v24 = env;
        if (NativeSupport.hasException()) {
            v25 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        v116 = NativeSupport.raw(a1);
        v47 = env;
        if (v116 != 0) {
            // goto LABEL_92;
        }
        if ((NativeSupport.raw(a1, arg0, v22)) == 0) {
            return 0.0f;
        }
        // goto LABEL_118;
        v47 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_92;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_118:
        v47 = env;
        v118 = NativeSupport.raw(a1, self, self.Q);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (tt.class == 0) {
            // goto LABEL_19;
        }
        if (self.B == 0) {
            // goto LABEL_19;
        }
        if (v118 != 0) {
            v120 = v118.B();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (_J.class == 0) {
                // goto LABEL_19;
            }
            if (self.ordinal == 0) {
                // goto LABEL_19;
            }
            if (v120 != 0) {
                v120.ordinal();
                return 0.0f;
                // goto LABEL_19;
            }
        }
        v47 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_19;
        // label LABEL_92:
        v25 = NativeSupport.raw(a1);
        // goto LABEL_45;
        // label LABEL_19:
        v25 = NativeSupport.exceptionOccurred();
        // goto LABEL_45;
        // goto LABEL_44;
        v25 = NativeSupport.raw(a1);
        // label LABEL_45:
        v64 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        if ((NativeSupport.raw(a1, v25, MatchException.class)) == 0) {
            // label LABEL_60:
            v78 = env;
            // goto LABEL_61;
        }
        if (((int)(NativeSupport.raw(62699, v129))) == 0) {
            v82 = Object.lookup();
            return 0.0f;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            return 0.0f;
            v82.findStatic();
            return 0.0f;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, Object.class);
            v96[1] = Long.TYPE;
            v96[2] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v82;
            v109[1] = "\u00fe";
            v109[2] = v107;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(a1, 62699, v115);
        }
        v66 = new Object[3];
        v66[0] = v25;
        v72 = Long.valueOf();
        v66[1] = v72;
        v73 = Long.valueOf();
        v66[2] = v73;
        v77 = InternalUtil.invokeSpread();
        if (v77 != 0) {
            v78 = env;
            // label LABEL_61:
            NativeSupport.raw(a1, v77);
            return 0.0f;
        }
    }

    // native EA: 0x46ef40649d20  ((La/G2;La/x;)Z)
    // lift confidence: low
    public boolean p(G2 arg0, x arg1) {
            long v11;
            long v12;
            long v18;
            long v19;
            long v23;
            long v25;
            long v26;
            long v28;
            long v30;
            long v37;
            long v41;
            long v44;
            long v48;
            long v51;
            long v54;
            long v56;
            long v62;
            long v65;
            long v67;
            long v68;
            long v74;
            long v75;
            long v79;
            long v81;
            long v82;
            long v84;
            long v86;
            long v93;
            long v95;
            long v100;
            long v101;
            long v106;
            long v108;
            long v112;
            long v113;
            byte v115;
            long v117;
            long v123;
            long v124;
            long v128;
            long v129;
            long v133;
            long v135;
            long v142;
            long v147;
            long v150;
            long v158;
            long v160;
            long v166;
            byte v167;
            long v169;
            long v170;
            long v176;
            long v177;
            long v181;
            long v183;
            long v184;
            long v186;
            long v189;
            long v191;
            long v198;
            long v200;
            long v204;
            long v208;
            long v211;
            long v214;
            long v216;
            long v222;
            long v224;
            long v227;
            long v233;
            byte v235;
            long v237;
            long v238;
            long v242;
            long v244;
            long v245;

        if (((int)(NativeSupport.raw(62701, v244))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v28 = Object.lookup();
            // goto LABEL_19;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_44;
            }
            v30 = NativeSupport.raw(a1, 3, Class.class, 0);
            v11 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_44;
            }
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v11 = env;
            if (String.class == 0) {
                // goto LABEL_44;
            }
            NativeSupport.raw(a1, v30, 1, String.class);
            v11 = env;
            if (MethodType.class == 0) {
                // goto LABEL_44;
            }
            NativeSupport.raw(a1, v30, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v37 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (Tb.class == 0) {
                // goto LABEL_19;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v41 = env;
            if (self.findStatic == 0) {
                v26 = NativeSupport.raw(a1);
                // goto LABEL_45;
            }
            v237 = NativeSupport.raw(a1, aBxes);
            v245 = v28.findStatic();
            // goto LABEL_19;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_44;
            }
            v44 = NativeSupport.raw(a1, 2, Class.class, 0, v237, v37);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v48 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_131;
            }
            v51 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v44[0] = v51;
            v44[1] = Long.TYPE;
            // label LABEL_19:
            v26 = NativeSupport.exceptionOccurred();
            // goto LABEL_45;
            v11 = env;
            if (Object.class == 0) {
                // label LABEL_44:
                v26 = NativeSupport.raw(a1);
                // goto LABEL_45;
            }
            v56 = NativeSupport.raw(a1, 3, Object.class, 0, v44);
            v56[0] = v28;
            v56[1] = "i";
            v56[2] = v54;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v244 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v244 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v62 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 62701, v62);
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_44;
        }
        v12 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v18 = Long.valueOf();
        v12[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v19 = Long.valueOf();
        v12[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_19;
        }
        v23 = InternalUtil.invokeSpread();
        v25 = env;
        if (NativeSupport.hasException()) {
            v26 = NativeSupport.raw(a1);
            // label LABEL_45:
            v65 = env;
            if (MatchException.class == 0) {
                // goto LABEL_98;
            }
            if ((NativeSupport.raw(a1, v26, MatchException.class)) == 0) {
                // label LABEL_99:
                v129 = env;
                // goto LABEL_100;
            }
            // goto LABEL_47;
        }
        v167 = NativeSupport.raw(a1);
        v48 = env;
        if (v167 != 0) {
            // label LABEL_131:
            v26 = NativeSupport.raw(a1);
            // goto LABEL_45;
        }
        if ((NativeSupport.raw(a1, arg0, v23)) != 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(62703, v244))) != 0) {
            // goto LABEL_137;
        }
        if (Object.class == 0) {
            // goto LABEL_153;
        }
        if (lookup == 0) {
            // goto LABEL_153;
        }
        v186 = Object.lookup();
        // goto LABEL_153;
        v169 = env;
        if (Class.class == 0) {
            // goto LABEL_185;
        }
        v191 = NativeSupport.raw(a1, 3, Class.class, 0);
        v169 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_185;
        }
        NativeSupport.raw(a1, v191, 0, MethodHandles.Lookup.class);
        v169 = env;
        if (String.class == 0) {
            // goto LABEL_185;
        }
        NativeSupport.raw(a1, v191, 1, String.class);
        v169 = env;
        if (MethodType.class == 0) {
            // goto LABEL_185;
        }
        NativeSupport.raw(a1, v191, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_153;
        }
        v198 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        // goto LABEL_153;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_153;
        }
        v200 = env;
        v242 = NativeSupport.raw(a1, aBxes);
        v245 = v186.findStatic();
        // goto LABEL_153;
        v169 = env;
        if (Class.class == 0) {
            // goto LABEL_185;
        }
        v204 = NativeSupport.raw(a1, 2, Class.class, 0, v242, v198);
        if (Long.class == 0) {
            // goto LABEL_153;
        }
        v208 = env;
        if (Long.TYPE == 0) {
            // label LABEL_201:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_186;
        }
        v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v204[0] = v211;
        v204[1] = Long.TYPE;
        // label LABEL_153:
        v184 = NativeSupport.exceptionOccurred();
        // goto LABEL_186;
        v169 = env;
        if (Object.class == 0) {
            // label LABEL_185:
            v184 = NativeSupport.raw(a1);
            // goto LABEL_186;
        }
        v216 = NativeSupport.raw(a1, 3, Object.class, 0, v204);
        v216[0] = v186;
        v216[1] = "i";
        v216[2] = v214;
        if (InternalUtil.class == 0) {
            // goto LABEL_153;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_153;
        }
        v244 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_153;
        }
        v244 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_153;
        }
        v222 = NewGlobalRef(v244);
        v244 = sub_46EF4360ED20(a1, 62703, v222);
        // label LABEL_137:
        v169 = env;
        v170 = NativeSupport.raw(a1, 2, Object.class, 0, v12);
        v176 = Long.valueOf();
        v170[0] = v176;
        v177 = Long.valueOf();
        v170[1] = v177;
        v181 = InternalUtil.invokeSpread();
        v183 = env;
        if (NativeSupport.hasException()) {
            v184 = NativeSupport.raw(a1);
            // goto LABEL_186;
        }
        v235 = NativeSupport.raw(a1);
        v208 = env;
        if (v235 == 0) {
            NativeSupport.raw(a1, arg1, v181);
            return false;
        }
        // goto LABEL_201;
        // goto LABEL_153;
        // goto LABEL_185;
        v184 = NativeSupport.raw(a1);
        // label LABEL_186:
        v224 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        if ((NativeSupport.raw(a1, v184, MatchException.class)) == 0) {
            v115 = v184 instanceof MatchException;
            // goto LABEL_85;
        }
        // label LABEL_47:
        if (((int)(NativeSupport.raw(62705, v244))) != 0) {
            // goto LABEL_48;
        }
        if (Object.class == 0) {
            // goto LABEL_62;
        }
        if (lookup == 0) {
            // goto LABEL_62;
        }
        v84 = Object.lookup();
        // goto LABEL_62;
        v67 = env;
        if (Class.class == 0) {
            // goto LABEL_82;
        }
        v86 = NativeSupport.raw(a1, 3, Class.class, 0);
        v67 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_82;
        }
        NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
        v67 = env;
        if (String.class == 0) {
            // goto LABEL_82;
        }
        NativeSupport.raw(a1, v86, 1, String.class);
        v67 = env;
        if (MethodType.class == 0) {
            // goto LABEL_82;
        }
        NativeSupport.raw(a1, v86, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_62;
        }
        v93 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        // goto LABEL_62;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_62;
        }
        v95 = env;
        if (self.findStatic == 0) {
            v82 = NativeSupport.raw(a1);
            // goto LABEL_83;
        }
        v238 = NativeSupport.raw(a1, aBxes);
        v84.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_62:
            v82 = NativeSupport.exceptionOccurred();
            // goto LABEL_83;
        }
        if (MatchException.class == 0) {
            v128 = NativeSupport.exceptionOccurred();
            // goto LABEL_97;
        }
        v100 = env;
        if (Class.class == 0) {
            // goto LABEL_198;
        }
        v101 = NativeSupport.raw(a1, 3, Class.class, 0, v238, v93);
        v100 = env;
        if (Object.class == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, v101, 0, Object.class);
        v106 = env;
        if (Long.TYPE == 0) {
            v113 = NativeSupport.raw(a1);
            // goto LABEL_199;
        }
        v108 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v101[1] = v108;
        v101[2] = Long.TYPE;
        v112 = MethodType.methodType();
        v100 = env;
        v227 = NativeSupport.raw(a1, 3, Object.class, 0, v101);
        v227[0] = v84;
        v227[1] = "\u00fe";
        v227[2] = v112;
        v244 = InternalUtil.invokeMethodHandle();
        v244 = InternalUtil.spreadOf();
        v233 = NewGlobalRef(v244);
        v244 = sub_46EF4360ED20(a1, 62705, v233);
        // label LABEL_48:
        v67 = env;
        v68 = NativeSupport.raw(a1, 3, Object.class, 0);
        v68[0] = v184;
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_62;
        }
        v74 = Long.valueOf();
        v68[1] = v74;
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        v75 = Long.valueOf();
        v68[2] = v75;
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_62;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_62;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_62;
        }
        v79 = InternalUtil.invokeSpread();
        v81 = env;
        if (NativeSupport.hasException()) {
            v82 = NativeSupport.raw(a1);
            // goto LABEL_83;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_62;
        }
        if (v79 != 0) {
            Throw(v79);
            // goto LABEL_62;
        }
        v189 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_62;
        v82 = NativeSupport.raw(a1);
        // label LABEL_83:
        v65 = env;
        v115 = NativeSupport.raw(a1, v82, MatchException.class);
        // goto LABEL_85;
        // label LABEL_98:
        NativeSupport.raw(a1);
        // goto LABEL_99;
        // label LABEL_82:
        v82 = NativeSupport.raw(a1);
        // goto LABEL_83;
        // goto LABEL_81;
        // label LABEL_198:
        v113 = NativeSupport.raw(a1);
        // goto LABEL_199;
        // label LABEL_81:
        v113 = NativeSupport.exceptionOccurred();
        // label LABEL_199:
        v115 = v113 instanceof MatchException;
        // label LABEL_85:
        if (v115 == 0) {
            // goto LABEL_99;
        }
        if (((int)(NativeSupport.raw(62707, v244))) == 0) {
            v133 = Object.lookup();
            return false;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v142 = MethodType.methodType();
            return false;
            v133.findStatic();
            return false;
            v147 = new Class[3];
            v150 = env;
            NativeSupport.raw(a1, v147, 0, Object.class);
            v147[1] = Long.TYPE;
            v147[2] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v133;
            v160[1] = "\u00fe";
            v160[2] = v158;
            v244 = InternalUtil.invokeMethodHandle();
            v244 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v244);
            v244 = sub_46EF4360ED20(a1, 62707, v166);
        }
        v117 = new Object[3];
        v117[0] = v113;
        v123 = Long.valueOf();
        v117[1] = v123;
        v124 = Long.valueOf();
        v117[2] = v124;
        v128 = InternalUtil.invokeSpread();
        if (v128 != 0) {
            // label LABEL_97:
            v129 = env;
            // label LABEL_100:
            NativeSupport.raw(a1, v128);
            return false;
        }
    }

    // native EA: 0x46ef4064c2b0  ((La/G2;La/x;)D)
    // lift confidence: low
    public double L(G2 arg0, x arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v28;
            long v34;
            long v35;
            long v41;
            long v42;
            long v48;
            long v49;
            long v53;
            long v58;
            long v61;
            long v69;
            long v76;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v96;
            long v98;
            long v105;
            long v109;
            long v112;
            long v116;
            long v119;
            long v122;
            long v124;
            long v130;
            long v133;
            long v135;
            long v136;
            long v142;
            long v143;
            long v147;
            long v149;
            long v150;
            long v152;
            long v159;
            long v161;
            long v167;
            long v168;
            long v173;
            long v175;
            long v178;
            long v179;
            long v182;
            long v187;
            long v188;
            long v192;
            long v193;
            long v196;
            long v198;
            long v205;
            long v210;
            long v219;
            long v221;
            long v227;
            long v236;
            long v237;
            long v241;
            long v242;
            long v248;
            long v249;
            long v253;
            long v255;
            long v256;
            long v259;
            long v262;
            long v269;
            long v271;
            long v275;
            long v279;
            long v281;
            long v284;
            long v286;
            long v292;
            long v294;
            long v297;
            long v303;
            long v307;
            long v308;
            long v312;
            long v314;
            long v317;
            long v321;
            long v323;
            long v329;
            long v330;
            long v335;
            long v337;
            long v340;
            long v342;
            long v348;
            long v352;
            long v354;
            long v361;
            long v366;
            long v375;
            long v377;
            long v389;
            long v391;
            long v398;
            long v406;
            long v415;
            long v417;
            long v423;
            long v427;
            long v432;
            long v433;
            long v437;
            long v440;
            long v445;
            long v446;
            long v451;
            long v452;
            long v455;
            long v457;
            long v464;
            long v472;
            long v481;
            long v483;
            long v489;
            long v491;
            long v493;
            long v500;
            long v508;
            long v517;
            long v519;
            long v525;
            long v527;
            long v531;
            long v532;
            long v533;
            long v534;
            long v536;
            long v537;
            long v540;
            long v541;
            long v549;
            long v550;
            long v551;
            int v552;
            long v554;

        v11 = Tb.a ^ 0x3954BCBDF2AB;
        if (((int)(NativeSupport.raw(62709, v549))) == 0) {
            v58 = Object.lookup();
            v61 = new Class[3];
            v61[0] = MethodHandles.Lookup.class;
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v69 = MethodType.methodType();
            v58.findStatic();
            v76 = new Class[2];
            v82 = GetStaticObjectField(Long.class);
            v76[0] = v82;
            v76[1] = Long.TYPE;
            v85 = MethodType.methodType();
            v87 = new Object[3];
            v87[0] = v58;
            v87[1] = "\u00fe";
            v87[2] = v85;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 62709, v93);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v550 = v23.intValue();
        v552 = v11;
        if (((int)(NativeSupport.raw(62711, v549))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_86;
            }
            if (lookup == 0) {
                // goto LABEL_86;
            }
            v95 = Object.lookup();
            // goto LABEL_86;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_111;
            }
            v98 = NativeSupport.raw(a1, 3, Class.class, 0);
            v27 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_111;
            }
            NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
            v27 = env;
            if (String.class == 0) {
                // goto LABEL_111;
            }
            NativeSupport.raw(a1, v98, 1, String.class);
            v27 = env;
            if (MethodType.class == 0) {
                // goto LABEL_111;
            }
            NativeSupport.raw(a1, v98, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_86;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (Tb.class == 0) {
                // goto LABEL_86;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_86;
            }
            v109 = env;
            if (self.findStatic == 0) {
                v96 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            v536 = NativeSupport.raw(a1, aBxes);
            v554 = v95.findStatic();
            // goto LABEL_86;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_111;
            }
            v112 = NativeSupport.raw(a1, 2, Class.class, 0, v536, v105, MethodHandles.Lookup.class, v549);
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            v116 = env;
            if (Long.TYPE == 0) {
                v96 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v112[0] = v119;
            v112[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_86;
            }
            v122 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v27 = env;
            if (Object.class == 0) {
                // label LABEL_111:
                v96 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            v124 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
            v124[0] = v95;
            v124[1] = "i";
            v124[2] = v122;
            if (InternalUtil.class == 0) {
                // goto LABEL_86;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_86;
            }
            v549 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_86;
            }
            v549 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v130 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 62711, v130);
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_111;
        }
        v28 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_86;
        }
        if (Long.class == 0) {
            // goto LABEL_86;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_86;
        }
        v34 = Long.valueOf();
        v28[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        v35 = Long.valueOf();
        v28[1] = v35;
        // label LABEL_86:
        v96 = NativeSupport.exceptionOccurred();
        // label LABEL_112:
        v133 = env;
        if (MatchException.class == 0) {
            // goto LABEL_356;
        }
        if ((NativeSupport.raw(a1, v96, MatchException.class)) == 0) {
            // goto LABEL_357;
        }
        // label LABEL_114:
        v552 = v11;
        if (((int)(NativeSupport.raw(62715, v549))) != 0) {
            // goto LABEL_115;
        }
        if (Object.class == 0) {
            // goto LABEL_131;
        }
        if (lookup == 0) {
            // goto LABEL_131;
        }
        v149 = Object.lookup();
        // goto LABEL_131;
        v135 = env;
        if (Class.class == 0) {
            // goto LABEL_151;
        }
        v152 = NativeSupport.raw(a1, 3, Class.class, 0);
        v135 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
        v135 = env;
        if (String.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v152, 1, String.class);
        v135 = env;
        if (MethodType.class == 0) {
            // goto LABEL_151;
        }
        NativeSupport.raw(a1, v152, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_131;
        }
        v159 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        // goto LABEL_131;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_131;
        }
        v161 = env;
        if (self.findStatic == 0) {
            v150 = NativeSupport.raw(a1);
            // goto LABEL_152;
        }
        v537 = NativeSupport.raw(a1, aBxes);
        v149.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        v167 = env;
        v168 = NativeSupport.raw(a1, 3, Class.class, 0, v537, v159, MethodHandles.Lookup.class);
        v167 = env;
        NativeSupport.raw(a1, v168, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_150:
            v179 = NativeSupport.exceptionOccurred();
            // goto LABEL_279;
        }
        v173 = env;
        if (Long.TYPE == 0) {
            v179 = NativeSupport.raw(a1);
            // goto LABEL_279;
        }
        v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v168[1] = v175;
        v168[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_150;
        }
        v178 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_150;
        }
        v167 = env;
        v297 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
        v297[0] = v149;
        v297[1] = "\u00fe";
        v297[2] = v178;
        v549 = InternalUtil.invokeMethodHandle();
        v549 = InternalUtil.spreadOf();
        v303 = NewGlobalRef(v549);
        v549 = sub_46EF4360ED20(a1, 62715, v303);
        // label LABEL_115:
        v135 = env;
        v136 = NativeSupport.raw(a1, 3, Object.class, 0);
        v136[0] = v96;
        if (Long.class == 0) {
            // goto LABEL_131;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_131;
        }
        v142 = Long.valueOf();
        v136[1] = v142;
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        v143 = Long.valueOf();
        v136[2] = v143;
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_131;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_131;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_131;
        }
        v147 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        if (v147 == 0) {
            // goto LABEL_234;
        }
        Throw();
        // label LABEL_131:
        v150 = NativeSupport.exceptionOccurred();
        // goto LABEL_152;
        // label LABEL_151:
        v150 = NativeSupport.raw(a1);
        // goto LABEL_152;
        // goto LABEL_150;
        v179 = NativeSupport.raw(a1);
        // label LABEL_279:
        if ((v179 instanceof MatchException) != 0) {
            // goto LABEL_155;
        }
        // label LABEL_499:
        v193 = env;
        // goto LABEL_358;
        // goto LABEL_320;
        if (v179 == 0xF92E951DF281521B) {
            v552 = v11;
            if (((int)(NativeSupport.raw(62712, v549))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_230;
                }
                if (lookup == 0) {
                    // goto LABEL_230;
                }
                v255 = Object.lookup();
                // goto LABEL_230;
                v41 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                v41 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
                v41 = env;
                if (String.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v262, 1, String.class);
                v41 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v262, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_230;
                }
                v269 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                // goto LABEL_230;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_230;
                }
                v271 = env;
                if (self.findStatic == 0) {
                    v256 = NativeSupport.raw(a1);
                    // goto LABEL_264;
                }
                v540 = NativeSupport.raw(a1, aBxes);
                v554 = v255.findStatic();
                // goto LABEL_230;
                v41 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v275 = NativeSupport.raw(a1, 2, Class.class, 0, v540, v269, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_230;
                }
                v279 = env;
                if (Long.TYPE == 0) {
                    v256 = NativeSupport.raw(a1);
                    // goto LABEL_264;
                }
                v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v275[0] = v281;
                v275[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_230;
                }
                v284 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_230;
                }
                v41 = env;
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                v286 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
                v286[0] = v255;
                v286[1] = "i";
                v286[2] = v284;
                // label LABEL_230:
                v256 = NativeSupport.exceptionOccurred();
                // label LABEL_264:
                v294 = env;
                if (MatchException.class == 0) {
                    NativeSupport.raw(a1);
                    // label LABEL_322:
                    // goto LABEL_357;
                }
                if ((NativeSupport.raw(a1, v256, MatchException.class)) == 0) {
                    if ((v256 instanceof MatchException) != 0) {
                        // goto LABEL_154;
                    }
                    // goto LABEL_357;
                }
                // goto LABEL_114;
                v292 = NewGlobalRef(v549);
                v549 = sub_46EF4360ED20(a1, 62712, v292);
            }
            v41 = env;
            v42 = NativeSupport.raw(a1, 2, Object.class, 0, v534);
            v48 = Long.valueOf();
            v42[0] = v48;
            v49 = Long.valueOf();
            v42[1] = v49;
            v53 = InternalUtil.invokeSpread();
            if (arg1 != v53) {
                return 0.0;
            }
            if (self == 0) {
                v259 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_366:
                    v150 = NativeSupport.raw(a1);
                    // label LABEL_152:
                    v133 = env;
                    if ((NativeSupport.raw(a1, v150, MatchException.class)) != 0) {
                        // label LABEL_154:
                        // label LABEL_155:
                        v552 = v11;
                        if (((int)(NativeSupport.raw(62717, v549))) != 0) {
                            // label LABEL_156:
                            v182 = new Object[3];
                            v182[0] = v150;
                            v187 = Long.valueOf();
                            v182[1] = v187;
                            v188 = Long.valueOf();
                            v182[2] = v188;
                            v192 = InternalUtil.invokeSpread();
                            if (v192 != 0) {
                                v193 = env;
                                // label LABEL_358:
                                NativeSupport.raw(a1);
                                return 0.0;
                            }
                            // label LABEL_232:
                            return 0.0;
                        }
                        v196 = Object.lookup();
                        return 0.0;
                        v198 = new Class[3];
                        v198[0] = MethodHandles.Lookup.class;
                        v198[1] = String.class;
                        v198[2] = MethodType.class;
                        v205 = MethodType.methodType();
                        return 0.0;
                        v196.findStatic();
                        return 0.0;
                        v210 = new Class[3];
                        v210[0] = Object.class;
                        v210[1] = Long.TYPE;
                        v210[2] = Long.TYPE;
                        v219 = MethodType.methodType();
                        v221 = new Object[3];
                        v221[0] = v196;
                        v221[1] = "\u00fe";
                        v221[2] = v219;
                        v549 = InternalUtil.invokeMethodHandle();
                        v549 = InternalUtil.spreadOf();
                        v227 = NewGlobalRef(v549);
                        // label LABEL_196:
                        v549 = sub_46EF4360ED20(a1, 62717, v227);
                        // goto LABEL_156;
                    }
                    // label LABEL_357:
                    v193 = env;
                    // goto LABEL_358;
                    // label LABEL_356:
                    NativeSupport.raw(a1);
                    // goto LABEL_357;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_131;
                }
            }
            if (Tb.class == 0) {
                // goto LABEL_131;
            }
            if (self.Q == 0) {
                // goto LABEL_131;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_131;
            }
            if (tt.class == 0) {
                // goto LABEL_131;
            }
            if (self.B == 0) {
                // goto LABEL_131;
            }
            if (v192.Q != 0) {
                v550 = v192.Q.B();
                if (NativeSupport.hasException()) {
                    // goto LABEL_131;
                }
                if (_J.class == 0) {
                    // goto LABEL_131;
                }
                if (self.ordinal == 0) {
                    // goto LABEL_131;
                }
                if (v550 != 0) {
                    v550 = v550.ordinal();
                    return 0.0;
                    // goto LABEL_131;
                }
            }
            // label LABEL_234:
            v259 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_131;
            // goto LABEL_366;
            // goto LABEL_230;
            // label LABEL_263:
            v256 = NativeSupport.raw(a1);
            // goto LABEL_264;
        }
        if (self.Q == 0) {
            // goto LABEL_232;
        }
        v550 = self.Q.w();
        if (Hk.class == 0) {
            // goto LABEL_210;
        }
        if (Hk.class == 0) {
            // goto LABEL_210;
        }
        v236 = env;
        v550 = NativeSupport.raw(a1, Hk.class, Hk.w);
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (x.class == 0) {
            // goto LABEL_210;
        }
        if (self.ordinal == 0) {
            // goto LABEL_210;
        }
        if (arg1 == 0) {
            // goto LABEL_359;
        }
        v551 = arg1.ordinal();
        if (NativeSupport.hasException()) {
            // label LABEL_210:
            v237 = NativeSupport.exceptionOccurred();
            // goto LABEL_211;
        }
        if (v550 != 0) {
            if ((((int)v551) < v550.length) && ((v551 & 0x80000000) == 0)) {
                v312 = GetPrimitiveArrayCritical(v550, 0);
                v550 = *(v312 + (4 * ((int)v551)));
                ReleasePrimitiveArrayCritical(v550, v312, 2);
                v551 = v550;
                if (v550 != 0) {
                    return 0.0;
                }
                switch ((int)v550) {
                    case 1:
                        v552 = v11;
                        if (((int)(NativeSupport.raw(62722, v549))) == 0) {
                            v455 = Object.lookup();
                            return 0.0;
                            v457 = new Class[3];
                            v457[0] = MethodHandles.Lookup.class;
                            v457[1] = String.class;
                            v457[2] = MethodType.class;
                            v464 = MethodType.methodType();
                            return 0.0;
                            v455.findStatic();
                            v472 = new Class[3];
                            v472[0] = Object.class;
                            v472[1] = Long.TYPE;
                            v472[2] = Long.TYPE;
                            v481 = MethodType.methodType();
                            v483 = new Object[3];
                            v483[0] = v455;
                            v483[1] = "P";
                            v483[2] = v481;
                            v549 = InternalUtil.invokeMethodHandle();
                            v549 = InternalUtil.spreadOf();
                            v489 = NewGlobalRef(v549);
                            v549 = sub_46EF4360ED20(a1, 62722, v489);
                        }
                        v427 = new Object[3];
                        v427[0] = v550;
                        v432 = Long.valueOf();
                        v427[1] = v432;
                        v433 = Long.valueOf();
                        v427[2] = v433;
                        v437 = InternalUtil.invokeSpread();
                        // label LABEL_425:
                        v550 = v437.intValue();
                        return 0.0;
                    case 2:
                        v552 = v11;
                        if (((int)(NativeSupport.raw(62723, v549))) == 0) {
                            v491 = Object.lookup();
                            return 0.0;
                            v493 = new Class[3];
                            v493[0] = MethodHandles.Lookup.class;
                            v493[1] = String.class;
                            v493[2] = MethodType.class;
                            v500 = MethodType.methodType();
                            return 0.0;
                            v491.findStatic();
                            v508 = new Class[3];
                            v508[0] = Object.class;
                            v508[1] = Long.TYPE;
                            v508[2] = Long.TYPE;
                            v517 = MethodType.methodType();
                            v519 = new Object[3];
                            v519[0] = v491;
                            v519[1] = "P";
                            v519[2] = v517;
                            v549 = InternalUtil.invokeMethodHandle();
                            v549 = InternalUtil.spreadOf();
                            v423 = NewGlobalRef(v549);
                            // goto LABEL_490;
                        }
                        // label LABEL_415:
                        v440 = new Object[3];
                        v440[0] = v550;
                        v445 = Long.valueOf();
                        v440[1] = v445;
                        v446 = Long.valueOf();
                        v440[2] = v446;
                        v437 = InternalUtil.invokeSpread();
                        // goto LABEL_425;
                    case 3:
                        v552 = v11;
                        if (((int)(NativeSupport.raw(62724, v549))) == 0) {
                            v389 = Object.lookup();
                            return 0.0;
                            v391 = new Class[3];
                            v391[0] = MethodHandles.Lookup.class;
                            v391[1] = String.class;
                            v391[2] = MethodType.class;
                            v398 = MethodType.methodType();
                            return 0.0;
                            v389.findStatic();
                            v406 = new Class[3];
                            v406[0] = Object.class;
                            v406[1] = Long.TYPE;
                            v406[2] = Long.TYPE;
                            v415 = MethodType.methodType();
                            v417 = new Object[3];
                            v417[0] = v389;
                            v417[1] = "P";
                            v417[2] = v415;
                            v549 = InternalUtil.invokeMethodHandle();
                            v549 = InternalUtil.spreadOf();
                            v423 = NewGlobalRef(v549);
                            // label LABEL_490:
                            v549 = sub_46EF4360ED20(a1, 62724, v423);
                            // goto LABEL_415;
                        }
                        // goto LABEL_415;
                    default:
                        break;
                }
                v451 = env;
                if (MatchException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_321;
                }
                v452 = NativeSupport.raw(a1, MatchException.class);
                if (v452 != 0) {
                    if (v452 != 0) {
                        super.<init>(&0);
                        Throw(v452);
                    } else {
                        v531 = env;
                        if (NullPointerException.class == 0) {
                            v532 = NativeSupport.raw(a1);
                            // goto LABEL_503;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v532 = NativeSupport.exceptionOccurred();
                    // label LABEL_503:
                    v533 = env;
                    if (MatchException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_357;
                    }
                    if ((NativeSupport.raw(a1, v532)) == 0) {
                        // goto LABEL_357;
                    }
                    // label LABEL_326:
                    // goto LABEL_327;
                }
                // goto LABEL_493;
            }
        } else {
            // label LABEL_359:
        }
        v236 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_210;
        v237 = NativeSupport.raw(a1);
        // label LABEL_211:
        v133 = env;
        if (MatchException.class == 0) {
            // goto LABEL_356;
        }
        if ((NativeSupport.raw(a1, v237, MatchException.class)) == 0) {
            // goto LABEL_357;
        }
        0 = v11;
        if (((int)(NativeSupport.raw(62718, v549))) == 0) {
            // label LABEL_284:
            v308 = NativeSupport.exceptionOccurred();
            // label LABEL_324:
            v133 = env;
            if (MatchException.class == 0) {
                // goto LABEL_356;
            }
            if ((NativeSupport.raw(a1, v308, MatchException.class)) == 0) {
                // goto LABEL_357;
            }
            // goto LABEL_326;
            v241 = env;
            if (Class.class == 0) {
                // goto LABEL_323;
            }
            v314 = NativeSupport.raw(a1, 3, Class.class, 0);
            v241 = env;
            // label LABEL_323:
            v308 = NativeSupport.raw(a1);
            // goto LABEL_324;
            NativeSupport.raw(a1, v314, 2, v317);
            if (methodType == 0) {
                // goto LABEL_284;
            }
            v321 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_284;
            }
            // goto LABEL_284;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_284;
            }
            v323 = env;
            if (self.findStatic == 0) {
                v308 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            v541 = NativeSupport.raw(a1, aBxes);
            v307.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_284;
            }
            if (MatchException.class == 0) {
                // label LABEL_320:
                NativeSupport.exceptionOccurred();
                // label LABEL_321:
                // goto LABEL_322;
            }
            v329 = env;
            if (Class.class == 0) {
                // goto LABEL_496;
            }
            v330 = NativeSupport.raw(a1, 3, Class.class, 0, v541, v321, MethodHandles.Lookup.class);
            v329 = env;
            if (Object.class == 0) {
                // goto LABEL_496;
            }
            NativeSupport.raw(a1, v330, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_493;
            }
            v335 = env;
            if (Long.TYPE == 0) {
                v525 = NativeSupport.raw(a1);
                // goto LABEL_497;
            }
            v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v330[1] = v337;
            v330[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_493;
            }
            v340 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_493;
            }
            v329 = env;
            if (Object.class == 0) {
                // label LABEL_496:
                v525 = NativeSupport.raw(a1);
                // goto LABEL_497;
            }
            v342 = NativeSupport.raw(a1, 3, Object.class, 0, v330);
            v342[0] = v307;
            v342[1] = "\u00fe";
            v342[2] = v340;
            // label LABEL_493:
            v525 = NativeSupport.exceptionOccurred();
            // label LABEL_497:
            if ((v525 instanceof MatchException) == 0) {
                // goto LABEL_499;
            }
            // label LABEL_327:
            0 = v11;
            if (((int)(NativeSupport.raw(62720, v549))) != 0) {
                // goto LABEL_156;
            }
            v352 = Object.lookup();
            return 0.0;
            v354 = new Class[3];
            v354[0] = MethodHandles.Lookup.class;
            v354[1] = String.class;
            v354[2] = MethodType.class;
            v361 = MethodType.methodType();
            return 0.0;
            v352.findStatic();
            return 0.0;
            v366 = new Class[3];
            v366[0] = Object.class;
            v366[1] = Long.TYPE;
            v366[2] = Long.TYPE;
            v375 = MethodType.methodType();
            v377 = new Object[3];
            v377[0] = v352;
            v377[1] = "\u00fe";
            v377[2] = v375;
            v549 = InternalUtil.invokeMethodHandle();
            v549 = InternalUtil.spreadOf();
            v227 = NewGlobalRef(v549);
            // goto LABEL_196;
            v348 = NewGlobalRef(v549);
            v549 = sub_46EF4360ED20(a1, 62718, v348);
        }
        v241 = env;
        v242 = NativeSupport.raw(a1, 3, Object.class, 0);
        v242[0] = v525;
        v248 = Long.valueOf();
        v242[1] = v248;
        v249 = Long.valueOf();
        v242[2] = v249;
        v253 = InternalUtil.invokeSpread();
        if (v253 != 0) {
            Throw();
        } else {
            v527 = env;
            if (NullPointerException.class == 0) {
                v308 = NativeSupport.raw(a1);
                // goto LABEL_324;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_284;
        // goto LABEL_323;
    }

    // native EA: 0x46ef406522b0  ((La/G2;La/x;D)V)
    // lift confidence: low
    public void k(G2 arg0, x arg1, double arg2) {
            long v13;
            long v15;
            long v16;
            long v22;
            long v23;
            long v25;
            long v27;
            long v29;
            long v30;
            long v36;
            long v37;
            long v41;
            long v47;
            int v48;
            long v52;
            long v58;
            long v59;
            long v62;
            long v63;
            long v65;
            long v67;
            long v68;
            long v74;
            long v75;
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v92;
            long v93;
            long v96;
            long v97;
            long v99;
            long v100;
            long v104;
            long v105;
            long v108;
            long v113;
            long v114;
            long v118;
            long v120;
            long v122;
            long v129;
            long v134;
            long v143;
            long v145;
            long v151;
            long v156;
            long v159;
            long v160;
            long v164;
            long v167;
            long v170;
            long v172;
            long v178;
            long v180;
            long v186;
            long v187;
            long v192;
            long v194;
            long v197;
            long v198;
            int v202;
            long v207;
            long v209;
            int v210;
            long v211;
            long v214;
            long v216;
            long v221;
            long v222;
            long v226;
            long v229;
            long v234;
            long v235;
            long v239;
            long v247;
            long v248;
            long v249;
            long v251;
            long v253;
            long v255;
            long v258;
            long v262;
            long v266;
            long v269;
            long v273;
            long v276;
            long v279;
            long v281;
            long v287;
            long v289;
            long v292;
            long v298;
            long v304;
            long v305;
            long v311;
            long v314;
            long v319;
            long v320;
            long v325;
            long v327;
            long v334;
            long v339;
            long v348;
            long v350;
            long v356;
            long v358;
            long v360;
            long v365;
            long v366;
            long v370;
            long v373;
            long v378;
            long v379;
            long v383;
            long v387;
            long v389;
            long v394;
            long v395;
            long v399;
            long v402;
            long v407;
            long v408;
            long v412;
            long v417;
            long v419;
            long v422;
            long v424;
            long v431;
            long v439;
            long v442;
            long v451;
            long v453;
            long v459;
            long v461;
            long v463;
            long v470;
            long v478;
            long v481;
            long v490;
            long v492;
            long v498;
            long v500;
            long v502;
            long v509;
            long v517;
            long v520;
            long v529;
            long v531;
            long v537;
            long v539;
            long v540;
            long v541;
            long v544;
            long v546;
            long v552;
            long v560;
            long v569;
            long v571;
            long v575;
            long v577;
            long v579;
            long v585;
            long v593;
            long v602;
            long v604;
            long v608;
            long v610;
            long v612;
            long v618;
            long v626;
            long v635;
            long v637;
            long v641;
            long v644;
            long v645;
            long v647;
            long v659;
            long v660;
            double v661;
            Object[] v662 = new Object[5];
            long v665;

        v661 = COERCE_DOUBLE(Tb.a);
        v13 = v661 ^ 0x1A01A94B5B83;
        if (((int)(NativeSupport.raw(62728, v660))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_58;
            }
            if (lookup == 0) {
                // goto LABEL_58;
            }
            v58 = Object.lookup();
            // goto LABEL_58;
            v84 = env;
            v85 = NativeSupport.raw(a1, 3, Class.class, 0);
            v84 = env;
            NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
            v84 = env;
            NativeSupport.raw(a1, v85, 1, String.class);
            v84 = env;
            NativeSupport.raw(a1, v85, 2, MethodType.class);
            v92 = MethodType.methodType();
            v156 = env;
            if (self.findStatic == 0) {
                v93 = NativeSupport.raw(a1);
                // goto LABEL_93;
            }
            v644 = NativeSupport.raw(a1, aBxes);
            v665 = v58.findStatic();
            v159 = env;
            if (Class.class == 0) {
                // label LABEL_260:
                v93 = NativeSupport.raw(a1);
                // goto LABEL_93;
            }
            v160 = NativeSupport.raw(a1, 2, Class.class, 0, v644, v92);
            v164 = env;
            if (Long.TYPE == 0) {
                v93 = NativeSupport.raw(a1);
                // label LABEL_93:
                v62 = env;
                if ((NativeSupport.raw(a1, v93, MatchException.class)) != 0) {
                    // label LABEL_95:
                    // goto LABEL_67;
                }
                // label LABEL_319:
                Throw(v93);
                return;
                // goto LABEL_318;
            }
            v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v160[0] = v167;
            v160[1] = Long.TYPE;
            v170 = MethodType.methodType();
            v159 = env;
            v172 = NativeSupport.raw(a1, 3, Object.class, 0, v160);
            v172[0] = v58;
            v172[1] = "i";
            v172[2] = v170;
            v660 = InternalUtil.invokeMethodHandle();
            v660 = InternalUtil.spreadOf();
            v178 = NewGlobalRef(v660);
            v660 = sub_46EF4360ED20(a1, 62728, v178);
            // goto LABEL_5;
            // goto LABEL_92;
            // goto LABEL_260;
            // label LABEL_92:
            v93 = NativeSupport.exceptionOccurred();
            // goto LABEL_93;
            v59 = NativeSupport.raw(a1);
            // goto LABEL_59;
        }
        // label LABEL_5:
        v15 = env;
        if (Object.class == 0) {
            v63 = NativeSupport.raw(a1);
            // goto LABEL_64;
        }
        v16 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.class == 0) {
            // goto LABEL_62;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_62;
        }
        v22 = Long.valueOf();
        v16[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        v23 = Long.valueOf();
        v16[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_58;
        }
        // label LABEL_62:
        v63 = NativeSupport.exceptionOccurred();
        // label LABEL_64:
        v65 = env;
        if (MatchException.class == 0) {
            // goto LABEL_255;
        }
        if ((NativeSupport.raw(a1, v63, MatchException.class)) == 0) {
            // goto LABEL_256;
        }
        // goto LABEL_66;
        v27 = v25.method();
        if ((NativeSupport.hasException()) || (, NativeSupport.hasException())) {
            // label LABEL_58:
            // label LABEL_59:
            v62 = env;
            if (MatchException.class == 0) {
                // goto LABEL_318;
            }
            if ((NativeSupport.raw(a1, v59, MatchException.class)) == 0) {
                // goto LABEL_319;
            }
            // label LABEL_66:
            // label LABEL_67:
            if (((int)(NativeSupport.raw(62732, v660))) != 0) {
                // goto LABEL_68;
            }
            // label LABEL_84:
            v82 = NativeSupport.exceptionOccurred();
            // goto LABEL_106;
            v67 = env;
            // label LABEL_105:
            v82 = NativeSupport.raw(a1);
            // label LABEL_106:
            v65 = env;
            if ((NativeSupport.raw(a1, v82, MatchException.class)) != 0) {
                // goto LABEL_109;
            }
            // label LABEL_256:
            Throw(v82);
            return;
            // goto LABEL_255;
            NativeSupport.raw(a1, v96, 0, v97);
            v99 = env;
            v105 = NativeSupport.raw(a1);
            // label LABEL_151:
            v65 = env;
            // label LABEL_153:
            if ((NativeSupport.raw(a1, v105, MatchException.class)) != 0) {
                // goto LABEL_109;
            }
            // goto LABEL_256;
            // label LABEL_255:
            NativeSupport.raw(a1);
            // goto LABEL_256;
            NativeSupport.raw(a1, v96, 2, v100);
            // label LABEL_104:
            // goto LABEL_151;
            // goto LABEL_253;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            v180 = env;
            if (self.findStatic == 0) {
                v249 = NativeSupport.raw(a1);
                // goto LABEL_254;
            }
            v645 = NativeSupport.raw(a1, aBxes);
            v81.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v186 = env;
            v187 = NativeSupport.raw(a1, 3, Class.class, 0, v645, v104);
            v186 = env;
            NativeSupport.raw(a1, v187, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_183:
                v198 = NativeSupport.exceptionOccurred();
                // goto LABEL_304;
            }
            v192 = env;
            if (Long.TYPE == 0) {
                v198 = NativeSupport.raw(a1);
                // goto LABEL_304;
            }
            v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v187[1] = v194;
            v187[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_183;
            }
            v197 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            v186 = env;
            v292 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
            v292[0] = v81;
            v292[1] = "\u00fe";
            v292[2] = v197;
            v660 = InternalUtil.invokeMethodHandle();
            v660 = InternalUtil.spreadOf();
            v298 = NewGlobalRef(v660);
            v660 = sub_46EF4360ED20(a1, 62732, v298);
            // label LABEL_68:
            v67 = env;
            v68 = NativeSupport.raw(a1, 3, Object.class, 0);
            v68[0] = COERCE_DOUBLE(v59);
            v74 = Long.valueOf();
            v68[1] = v74;
            v75 = Long.valueOf();
            v68[2] = v75;
            v79 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (v79 == 0.0) {
                v251 = env;
                if (NullPointerException.class == 0) {
                    v249 = NativeSupport.raw(a1);
                    // label LABEL_254:
                    v65 = env;
                    if (MatchException.class == 0) {
                        // goto LABEL_255;
                    }
                    // goto LABEL_153;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            } else {
                Throw();
            }
            // label LABEL_253:
            v249 = NativeSupport.exceptionOccurred();
            // goto LABEL_254;
            // goto LABEL_104;
            // goto LABEL_84;
            // goto LABEL_105;
            // goto LABEL_183;
            v198 = NativeSupport.raw(a1);
            // label LABEL_304:
            if ((v198 instanceof MatchException) != 0) {
                // goto LABEL_110;
            }
            // label LABEL_445:
            Throw(v198);
            return;
            v253 = NativeSupport.exceptionOccurred();
            // label LABEL_262:
            // goto LABEL_256;
        }
        if (COERCE_DOUBLE(v198) != 0x5006B648E777FB33) {
            if (self == 0.0) {
            }
            v661 = COERCE_DOUBLE(COERCE_DOUBLE(self).Q);
            if (v661 == 0.0) {
                // goto LABEL_434;
            }
            v661 = COERCE_DOUBLE(v661.w());
            v661 = arg2 + 0.5;
            v661 = double(a1);
            if (isnan(v661)) {
            } else {
                if (v661 < 2147483647.0) {
                    v202 = (int)(fmax(-2147483648.0, v661));
                }
            }
            v665 = v202;
            if (self != 0.0) {
                // goto LABEL_633;
            }
            v207 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_633:
            if (Tb.class == 0) {
                // goto LABEL_325;
            }
            if (self.Q == 0) {
                // goto LABEL_325;
            }
            v661 = COERCE_DOUBLE(COERCE_DOUBLE(self).Q);
            if (Hk.class == 0) {
                // goto LABEL_325;
            }
            if (Hk.class == 0) {
                // goto LABEL_325;
            }
            v207 = env;
            if (Hk.w == 0) {
                // goto LABEL_326;
            }
            if (x.class == 0) {
                // goto LABEL_325;
            }
            if (self.ordinal == 0) {
                // goto LABEL_325;
            }
            if (arg1 == 0) {
                // goto LABEL_322;
            }
            v209 = NativeSupport.raw(a1, Hk.class, Hk.w);
            if ((NativeSupport.raw(a1, Hk.class, Hk.w)) != 0) {
                v210 = NativeSupport.raw(a1, Hk.class, Hk.w).length;
                if ((((int)(arg1.ordinal())) < v210) && (((int)(arg1.ordinal())) >= 0)) {
                    v211 = GetPrimitiveArrayCritical(v209, 0);
                    ReleasePrimitiveArrayCritical(v209, v211, 2);
                    switch ((int)(*(v211 + (4 * ((int)(arg1.ordinal())))))) {
                        case 1:
                            v358 = new wX();
                            if (v358 == 0) {
                                return;
                            }
                            v662 = v661;
                            if (((int)(NativeSupport.raw(62741, v660))) == 0) {
                                v461 = Object.lookup();
                                return;
                                v463 = new Class[3];
                                v463[0] = MethodHandles.Lookup.class;
                                v463[1] = String.class;
                                v463[2] = MethodType.class;
                                v470 = MethodType.methodType();
                                return;
                                v461.findStatic();
                                v478 = new Class[3];
                                v481 = env;
                                NativeSupport.raw(a1, v478, 0, Object.class);
                                v478[1] = Long.TYPE;
                                v478[2] = Long.TYPE;
                                v490 = MethodType.methodType();
                                v492 = new Object[3];
                                v492[0] = v461;
                                v492[1] = "P";
                                v492[2] = v490;
                                v660 = InternalUtil.invokeMethodHandle();
                                v660 = InternalUtil.spreadOf();
                                v498 = NewGlobalRef(v660);
                                v660 = sub_46EF4360ED20(a1, 62741, v498);
                            }
                            v360 = new Object[3];
                            v360[0] = v662[3];
                            v365 = Long.valueOf();
                            v360[1] = v365;
                            v366 = Long.valueOf();
                            v360[2] = v366;
                            v370 = InternalUtil.invokeSpread();
                            v662 = v661;
                            if (((int)(NativeSupport.raw(62742, v660))) == 0) {
                                v577 = Object.lookup();
                                return;
                                v579 = new Class[3];
                                v579[0] = MethodHandles.Lookup.class;
                                v579[1] = String.class;
                                v579[2] = MethodType.class;
                                v585 = MethodType.methodType();
                                return;
                                v659 = v577.findStatic();
                                v593 = new Class[3];
                                v593[0] = Object.class;
                                v593[1] = Long.TYPE;
                                v593[2] = Long.TYPE;
                                v602 = MethodType.methodType();
                                v604 = new Object[3];
                                v604[0] = v577;
                                v604[1] = "P";
                                v604[2] = v602;
                                v660 = InternalUtil.invokeMethodHandle();
                                v660 = InternalUtil.spreadOf();
                                v608 = NewGlobalRef(v660);
                                v660 = sub_46EF4360ED20(a1, 62742, v608);
                            }
                            v373 = new Object[3];
                            v373[0] = 0x5005C2FEEA125857;
                            v378 = Long.valueOf();
                            v373[1] = v378;
                            v379 = Long.valueOf();
                            v373[2] = v379;
                            v383 = InternalUtil.invokeSpread();
                            if (v358 == 0) {
                                // goto LABEL_434;
                            }
                            // goto LABEL_429;
                        case 2:
                            v387 = new wX();
                            if (v387 == 0) {
                                return;
                            }
                            v662 = v661;
                            if (((int)(NativeSupport.raw(62748, v660))) == 0) {
                                v500 = Object.lookup();
                                return;
                                v502 = new Class[3];
                                v502[0] = MethodHandles.Lookup.class;
                                v502[1] = String.class;
                                v502[2] = MethodType.class;
                                v509 = MethodType.methodType();
                                return;
                                v500.findStatic();
                                v517 = new Class[3];
                                v520 = env;
                                NativeSupport.raw(a1, v517, 0, Object.class);
                                v517[1] = Long.TYPE;
                                v517[2] = Long.TYPE;
                                v529 = MethodType.methodType();
                                v531 = new Object[3];
                                v531[0] = v500;
                                v531[1] = "P";
                                v531[2] = v529;
                                v660 = InternalUtil.invokeMethodHandle();
                                v660 = InternalUtil.spreadOf();
                                v537 = NewGlobalRef(v660);
                                v660 = sub_46EF4360ED20(a1, 62748, v537);
                            }
                            v389 = new Object[3];
                            v389[0] = v665;
                            v394 = Long.valueOf();
                            v389[1] = v394;
                            v395 = Long.valueOf();
                            v389[2] = v395;
                            v399 = InternalUtil.invokeSpread();
                            v662 = v661;
                            if (((int)(NativeSupport.raw(62750, v660))) == 0) {
                                v610 = Object.lookup();
                                return;
                                v612 = new Class[3];
                                v612[0] = MethodHandles.Lookup.class;
                                v612[1] = String.class;
                                v612[2] = MethodType.class;
                                v618 = MethodType.methodType();
                                return;
                                v659 = v610.findStatic();
                                v626 = new Class[3];
                                v626[0] = Object.class;
                                v626[1] = Long.TYPE;
                                v626[2] = Long.TYPE;
                                v635 = MethodType.methodType();
                                v637 = new Object[3];
                                v637[0] = v610;
                                v637[1] = "P";
                                v637[2] = v635;
                                v660 = InternalUtil.invokeMethodHandle();
                                v660 = InternalUtil.spreadOf();
                                v641 = NewGlobalRef(v660);
                                v660 = sub_46EF4360ED20(a1, 62750, v641);
                            }
                            v402 = new Object[3];
                            v402[0] = v659;
                            v407 = Long.valueOf();
                            v402[1] = v407;
                            v408 = Long.valueOf();
                            v402[2] = v408;
                            v412 = InternalUtil.invokeSpread();
                            if (v387 == 0) {
                                // goto LABEL_435;
                                return;
                            }
                            // goto LABEL_429;
                        case 3:
                            v214 = new wX();
                            if (v214 == 0) {
                                return;
                            }
                            v662 = v661;
                            if (((int)(NativeSupport.raw(62752, v660))) == 0) {
                                v422 = Object.lookup();
                                return;
                                v424 = new Class[3];
                                v424[0] = MethodHandles.Lookup.class;
                                v424[1] = String.class;
                                v424[2] = MethodType.class;
                                v431 = MethodType.methodType();
                                return;
                                v422.findStatic();
                                v439 = new Class[3];
                                v442 = env;
                                NativeSupport.raw(a1, v439, 0, Object.class);
                                v439[1] = Long.TYPE;
                                v439[2] = Long.TYPE;
                                v451 = MethodType.methodType();
                                v453 = new Object[3];
                                v453[0] = v422;
                                v453[1] = "P";
                                v453[2] = v451;
                                v660 = InternalUtil.invokeMethodHandle();
                                v660 = InternalUtil.spreadOf();
                                v459 = NewGlobalRef(v660);
                                v660 = sub_46EF4360ED20(a1, 62752, v459);
                            }
                            v216 = new Object[3];
                            v216[0] = v399.intValue();
                            v221 = Long.valueOf();
                            v216[1] = v221;
                            v222 = Long.valueOf();
                            v216[2] = v222;
                            v226 = InternalUtil.invokeSpread();
                            v662 = v661;
                            if (((int)(NativeSupport.raw(62754, v660))) == 0) {
                                v544 = Object.lookup();
                                return;
                                v546 = new Class[3];
                                v546[0] = MethodHandles.Lookup.class;
                                v546[1] = String.class;
                                v546[2] = MethodType.class;
                                v552 = MethodType.methodType();
                                return;
                                v659 = v544.findStatic();
                                v560 = new Class[3];
                                v560[0] = Object.class;
                                v560[1] = Long.TYPE;
                                v560[2] = Long.TYPE;
                                v569 = MethodType.methodType();
                                v571 = new Object[3];
                                v571[0] = v544;
                                v571[1] = "P";
                                v571[2] = v569;
                                v660 = InternalUtil.invokeMethodHandle();
                                v660 = InternalUtil.spreadOf();
                                v575 = NewGlobalRef(v660);
                                v660 = sub_46EF4360ED20(a1, 62754, v575);
                            }
                            v229 = new Object[3];
                            v229[0] = 0x5007B997C9FEFA09;
                            v234 = Long.valueOf();
                            v229[1] = v234;
                            v235 = Long.valueOf();
                            v229[2] = v235;
                            v239 = InternalUtil.invokeSpread();
                            if (v214 == 0) {
                                // label LABEL_435:
                                return;
                            }
                            // label LABEL_429:
                            super.<init>(v226.intValue(), v239.intValue(), MethodType.methodType);
                            if (v661 != 0.0) {
                                COERCE_DOUBLE(v661).i(v214);
                                return;
                            }
                            // goto LABEL_434;
                        default:
                            break;
                    }
                    v417 = env;
                    if (MatchException.class == 0) {
                        v253 = NativeSupport.raw(a1);
                        // goto LABEL_262;
                    }
                    v419 = NativeSupport.raw(a1, MatchException.class);
                    if (v419 == 0) {
                        v198 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                        if ((v198 instanceof MatchException) == 0) {
                            // goto LABEL_445;
                        }
                        // label LABEL_330:
                        if (((int)(NativeSupport.raw(62739, v660))) == 0) {
                            v325 = Object.lookup();
                            return;
                            v327 = new Class[3];
                            v327[0] = MethodHandles.Lookup.class;
                            v327[1] = String.class;
                            v327[2] = MethodType.class;
                            v334 = MethodType.methodType();
                            return;
                            v325.findStatic();
                            return;
                            v339 = new Class[3];
                            v339[0] = Object.class;
                            v339[1] = Long.TYPE;
                            v339[2] = Long.TYPE;
                            v348 = MethodType.methodType();
                            v350 = new Object[3];
                            v350[0] = v325;
                            v350[1] = "\u00fe";
                            v350[2] = v348;
                            v660 = InternalUtil.invokeMethodHandle();
                            v660 = InternalUtil.spreadOf();
                            v356 = NewGlobalRef(v660);
                            v660 = sub_46EF4360ED20(a1, 62739, v356);
                        }
                        v314 = new Object[3];
                        v314[0] = COERCE_DOUBLE(v198);
                        v319 = Long.valueOf();
                        v314[1] = v319;
                        v320 = Long.valueOf();
                        v314[2] = v320;
                        v118 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        // goto LABEL_119;
                    }
                    v226.intValue() = 0;
                    if (v419 != 0) {
                        super.<init>(v226.intValue(), v239.intValue());
                        Throw(0x5006B648E777FB33);
                    } else {
                        v539 = env;
                        if (NullPointerException.class == 0) {
                            v540 = NativeSupport.raw(a1);
                            // goto LABEL_536;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v540 = NativeSupport.exceptionOccurred();
                    // label LABEL_536:
                    v541 = env;
                    if (MatchException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_256;
                    }
                    if ((NativeSupport.raw(a1, v540)) == 0) {
                        // goto LABEL_256;
                    }
                    // goto LABEL_329;
                }
                // label LABEL_323:
                v207 = env;
                NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                // label LABEL_325:
                v311 = NativeSupport.exceptionOccurred();
                // label LABEL_327:
                v65 = env;
                if (MatchException.class == 0) {
                    // goto LABEL_255;
                }
                if ((NativeSupport.raw(a1, v311, MatchException.class)) == 0) {
                    // goto LABEL_256;
                }
                // goto LABEL_329;
                // label LABEL_326:
                v311 = NativeSupport.raw(a1);
                // goto LABEL_327;
            }
            // label LABEL_322:
            // goto LABEL_323;
            v311 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            v62 = env;
            if ((NativeSupport.raw(a1, v311, MatchException.class)) == 0) {
                // goto LABEL_319;
            }
            // label LABEL_329:
            // goto LABEL_330;
            // label LABEL_318:
            NativeSupport.raw(a1);
            // goto LABEL_319;
        }
        if (((int)(NativeSupport.raw(62730, v660))) != 0) {
            // goto LABEL_18;
        }
        // label LABEL_249:
        v248 = NativeSupport.exceptionOccurred();
        // goto LABEL_289;
        v29 = env;
        if (Class.class == 0) {
            // goto LABEL_288;
        }
        v255 = NativeSupport.raw(a1, 3, Class.class, 0);
        v29 = env;
        // label LABEL_288:
        v248 = NativeSupport.raw(a1);
        // goto LABEL_289;
        NativeSupport.raw(a1, v255, 2, v258);
        if (methodType == 0) {
            // goto LABEL_249;
        }
        v262 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_249;
        }
        if (Tb.class == 0) {
            // goto LABEL_249;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_249;
        }
        v266 = env;
        if (self.findStatic != 0) {
            v647 = NativeSupport.raw(a1, aBxes);
            v665 = v247.findStatic();
            // goto LABEL_249;
            v29 = env;
            if (Class.class == 0) {
                // goto LABEL_288;
            }
            v269 = NativeSupport.raw(a1, 2, Class.class, 0, v647, v262);
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            v273 = env;
            v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v269[0] = v276;
            v269[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_249;
            }
            v279 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_249;
            }
            v29 = env;
            v281 = NativeSupport.raw(a1, 3, Object.class, 0, v269);
            v281[0] = v247;
            v281[1] = "i";
            v281[2] = v279;
            v660 = InternalUtil.invokeMethodHandle();
            v660 = InternalUtil.spreadOf();
            v287 = NewGlobalRef(v660);
            v660 = sub_46EF4360ED20(a1, 62730, v287);
            // label LABEL_18:
            v29 = env;
            v30 = NativeSupport.raw(a1, 2, Object.class, 0, v16);
            v36 = Long.valueOf();
            v30[0] = v36;
            v37 = Long.valueOf();
            v30[1] = v37;
            v41 = InternalUtil.invokeSpread();
            if (COERCE_DOUBLE(arg1) != v41) {
                return;
            }
            if (self == 0.0) {
                v304 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_544;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_314:
                    v305 = NativeSupport.exceptionOccurred();
                    // goto LABEL_315;
                }
            }
            if (Tb.class == 0) {
                // goto LABEL_314;
            }
            if (self.Q == 0) {
                // goto LABEL_314;
            }
            v661 = COERCE_DOUBLE(COERCE_DOUBLE(self).Q);
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v41 = arg2;
            if (Object.class == 0) {
                // goto LABEL_314;
            }
            // goto LABEL_314;
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            if (Long.class == 0) {
                // goto LABEL_314;
            }
            v47 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v48 = v661 ^ 0x16F00AF1B35E;
            v48[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (Double.class == 0) {
                // goto LABEL_314;
            }
            if (Double.class == 0) {
                // goto LABEL_314;
            }
            v47 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            v52 = NativeSupport.raw(a1, Double.class, Double.valueOf, stack+2);
            v41[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (Tb.class == 0) {
                // goto LABEL_314;
            }
            if (Tb.class == 0) {
                // goto LABEL_314;
            }
            v47 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_314;
            }
            if (tt.class == 0) {
                // goto LABEL_314;
            }
            if (self.e == 0) {
                // goto LABEL_314;
            }
            if (v661 != 0.0) {
                COERCE_DOUBLE(v661).e(NativeSupport.raw(a1, Tb.class, Tb.g, stack));
                return;
                // goto LABEL_314;
            }
            v304 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_314;
            // label LABEL_544:
            v305 = NativeSupport.raw(a1);
            // label LABEL_315:
            v62 = env;
            if ((NativeSupport.raw(a1, v305, MatchException.class)) == 0) {
                // goto LABEL_319;
            }
            // goto LABEL_109;
            // goto LABEL_318;
            v305 = NativeSupport.raw(a1);
            // goto LABEL_315;
            // goto LABEL_249;
            // goto LABEL_288;
            // goto LABEL_249;
            // goto LABEL_288;
            v248 = NativeSupport.raw(a1);
        } else {
            v248 = NativeSupport.raw(a1);
        }
        // label LABEL_289:
        v289 = env;
        if (MatchException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_319;
        }
        if ((NativeSupport.raw(a1, v248, MatchException.class)) != 0) {
            // goto LABEL_95;
        }
        if ((v248 instanceof MatchException) == 0) {
            // goto LABEL_319;
        }
        // label LABEL_109:
        // label LABEL_110:
        if (((int)(NativeSupport.raw(62736, v660))) == 0) {
            v120 = Object.lookup();
            return;
            v122 = new Class[3];
            v122[0] = MethodHandles.Lookup.class;
            v122[1] = String.class;
            v122[2] = MethodType.class;
            v129 = MethodType.methodType();
            return;
            v120.findStatic();
            return;
            v134 = new Class[3];
            v134[0] = Object.class;
            v134[1] = Long.TYPE;
            v134[2] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v120;
            v145[1] = "\u00fe";
            v145[2] = v143;
            v660 = InternalUtil.invokeMethodHandle();
            v660 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v660);
            v660 = sub_46EF4360ED20(a1, 62736, v151);
        }
        v108 = new Object[3];
        v108[0] = COERCE_DOUBLE(v248);
        v113 = Long.valueOf();
        v108[1] = v113;
        v114 = Long.valueOf();
        v108[2] = v114;
        v118 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        // label LABEL_119:
        if (v118 != 0.0) {
            Throw();
            return;
        }
        // label LABEL_434:
        // goto LABEL_435;
    }

    // native EA: 0x46ef40659c70  ((La/G2;La/n0;)V)
    // lift confidence: low
    public void x(G2 arg0, n0 arg1) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x4, ExceptionCheck x244, ExceptionClear x13, ExceptionOccurred x22, GetObjectField x2, GetStaticLongField x2, GetStaticObjectField x49, IsInstanceOf x8, IsSameObject x1, NewGlobalRef x23, NewObjectArray x93, NewStringUTF x47, SetObjectArrayElement x284, Throw x5, ThrowNew x5
        return;
    }

    // native EA: 0x46ef40667370  (([Ljava/lang/Object;)La/_J;)
    // lift confidence: low
    private static _J g(Object[] arg0) {
            byte v10;
            int v15;
            byte v17;
            long v23;
            int v24;
            long v26;
            long v31;
            long v32;
            long v36;
            int v40;
            long v42;
            long v47;
            long v48;
            long v52;
            int v54;
            long v57;
            long v59;
            long v66;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v90;
            long v92;
            long v99;
            long v104;
            long v112;
            long v114;
            long v120;
            long v124;
            double v125;
            long v126;
            long v127;
            long v128;

        v127 = 1;
        if (arg0 == 0.0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_55;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_58;
        }
        if (arg0[1] == 0.0) {
            // goto LABEL_54;
        }
        arg0[1] = COERCE_DOUBLE(arg0[1].longValue());
        arg0[1] = arg0;
        v127 = 0;
        if (arg0 == 0.0) {
            // label LABEL_54:
            // goto LABEL_55;
        }
        v15 = COERCE_DOUBLE(arg0).length;
        if ((((int)v127) >= v15) || (((int)v127) < 0)) {
            // goto LABEL_3;
        }
        arg0[1] = COERCE_DOUBLE(COERCE_DOUBLE(arg0)[0]);
        v17 = arg0[1] instanceof Double;
        if (v17 == 0) {
            // label LABEL_58:
            // label LABEL_55:
            return null;
        }
        if (arg0[1] == 0.0) {
            // goto LABEL_54;
        }
        arg0[1] = arg0[1].doubleValue();
        v125 = COERCE_DOUBLE(Tb.a);
        v23 = v125 ^ arg0[1];
        arg0[1] = 0.5;
        v125 = (arg0[1] / 90.0) + 0.5;
        v125 = double(env);
        if (!(isnan(v125))) {
            if (v125 < 2147483647.0) {
                v24 = (int)(fmax(-2147483648.0, v125));
            }
        }
        v125 = v24;
        arg0[1] = -2.252304604994671e-61;
        if (((int)(NativeSupport.raw(62759, v124))) == 0) {
            v57 = Object.lookup();
            return null;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            v128 = v57.findStatic();
            return null;
            v71 = new Class[2];
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            v80 = MethodType.methodType();
            v82 = new Object[3];
            v82[0] = v57;
            v82[1] = "\u00fe";
            v82[2] = v80;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v88 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(env, 62759, v88);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v36 == 0.0) {
            // goto LABEL_54;
        }
        v126 = jni_558(env);
        v125 = Math.floorMod(v125);
        v40 = (int)v125;
        v125 = -2.252304604994671e-61;
        if (((int)(NativeSupport.raw(62762, v124))) == 0) {
            v90 = Object.lookup();
            return null;
            v92 = new Class[3];
            v92[0] = MethodHandles.Lookup.class;
            v92[1] = String.class;
            v92[2] = MethodType.class;
            v99 = MethodType.methodType();
            return null;
            v128 = v90.findStatic();
            return null;
            v104 = new Class[2];
            v104[0] = Long.TYPE;
            v104[1] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v90;
            v114[1] = "\u00fe";
            v114[2] = v112;
            v124 = InternalUtil.invokeMethodHandle();
            v124 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(env, 62762, v120);
        }
        v42 = new Object[2];
        v47 = Long.valueOf();
        v42[0] = v47;
        v48 = Long.valueOf();
        v42[1] = v48;
        v52 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        v126 = v40;
        if (v52 != 0.0) {
            v54 = COERCE_DOUBLE(v52).length;
            if ((((int)v126) < v54) && (((int)v126) >= 0)) {
                COERCE_DOUBLE(v52)[0];
                return null;
            }
            // goto LABEL_3;
        }
        // goto LABEL_54;
    }

    // native EA: 0x46ef406688d0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: low
    private String z(Object[] arg0) {
            byte v8;
            long v17;
            long v21;
            long v22;
            long v23;
            long v26;
            long v28;
            long v34;
            long v35;
            long v39;
            long v40;
            long v49;
            long v51;
            long v58;
            long v63;
            long v66;
            long v74;
            long v76;
            long v82;
            int v84;
            long v86;
            int v87;
            long v93;
            long v97;
            long v101;
            long v105;
            long v107;
            long v110;
            long v113;
            long v115;
            long v122;
            long v127;
            long v137;
            long v139;
            long v145;
            long v150;
            long v153;
            long v154;

        if (arg0 == 0) {
            // goto LABEL_38;
        }
        if (arg0.length <= 0) {
            // goto LABEL_41;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_41:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_38;
        }
        arg0[0].longValue();
        if (self == 0) {
        }
        if (self.Q == 0) {
            // label LABEL_38:
            // goto LABEL_41;
        }
        v17 = self.Q.t();
        if (Hk.class == 0) {
            // goto LABEL_23;
        }
        if (Hk.class == 0) {
            // goto LABEL_23;
        }
        v21 = env;
        if (Hk.M == 0) {
            // goto LABEL_92;
        }
        v22 = NativeSupport.raw(a1, Hk.class, Hk.M);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (NN.class == 0) {
            // goto LABEL_23;
        }
        if (self.ordinal == 0) {
            // goto LABEL_23;
        }
        if (v17 == 0) {
            // goto LABEL_89;
        }
        v84 = v17.ordinal();
        if (NativeSupport.hasException()) {
            // label LABEL_23:
            v23 = NativeSupport.exceptionOccurred();
            // goto LABEL_24;
        }
        if (v22 == 0) {
            // label LABEL_89:
            // goto LABEL_90;
        }
        if ((v84 < 0) || (v84 >= v22.length)) {
            // label LABEL_90:
            v21 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // label LABEL_92:
            v23 = NativeSupport.raw(a1);
            // label LABEL_24:
            v26 = env;
            if (MatchException.class != 0) {
                if ((NativeSupport.raw(a1, v23, MatchException.class)) != 0) {
                    if (((int)(NativeSupport.raw(62765, v150))) == 0) {
                        v49 = Object.lookup();
                        return null;
                        v51 = new Class[3];
                        v51[0] = MethodHandles.Lookup.class;
                        v51[1] = String.class;
                        v51[2] = MethodType.class;
                        v58 = MethodType.methodType();
                        return null;
                        v49.findStatic();
                        return null;
                        v63 = new Class[3];
                        v66 = env;
                        NativeSupport.raw(a1, v63, 0, Object.class);
                        v63[1] = Long.TYPE;
                        v63[2] = Long.TYPE;
                        v74 = MethodType.methodType();
                        v76 = new Object[3];
                        v76[0] = v49;
                        v76[1] = "\u00fe";
                        v76[2] = v74;
                        v150 = InternalUtil.invokeMethodHandle();
                        v150 = InternalUtil.spreadOf();
                        v82 = NewGlobalRef(v150);
                        v150 = sub_46EF4360ED20(a1, 62765, v82);
                    }
                    v28 = new Object[3];
                    v28[0] = v23;
                    v34 = Long.valueOf();
                    v28[1] = v34;
                    v35 = Long.valueOf();
                    v28[2] = v35;
                    v39 = InternalUtil.invokeSpread();
                    if (v39 != 0) {
                        v40 = env;
                        // label LABEL_49:
                        NativeSupport.raw(a1, v39);
                        return null;
                    }
                    // goto LABEL_38;
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v40 = env;
            // goto LABEL_49;
        }
        v86 = GetPrimitiveArrayCritical(v22, 0);
        v87 = *(v86 + (4 * ((int)v84)));
        ReleasePrimitiveArrayCritical(v22, v86, 2);
        if (v87 == 2) {
            if (((int)(NativeSupport.raw(62766, v153))) == 0) {
                __rdtsc();
                v110 = NativeSupport.newString(&88);
                v153 = v110.intern();
                v107 = NewGlobalRef(v153);
                // goto LABEL_116;
            }
            return null;
        }
        if (v87 == 1) {
            if (((int)(NativeSupport.raw(62763, v154))) != 0) {
                return null;
            }
            __rdtsc();
            v105 = NativeSupport.newString(&90);
            v154 = v105.intern();
            v107 = NewGlobalRef(v154);
            // label LABEL_116:
            sub_46EF4360ED20(a1, 62763, v107);
            return null;
            // goto LABEL_23;
        }
        if (((int)(NativeSupport.raw(62768, v150))) == 0) {
            v113 = Object.lookup();
            return null;
            v115 = new Class[3];
            v115[0] = MethodHandles.Lookup.class;
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v122 = MethodType.methodType();
            return null;
            v113.findStatic();
            return null;
            v127 = new Class[2];
            v127[0] = Integer.TYPE;
            v127[1] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v113;
            v139[1] = aBxes;
            v139[2] = v137;
            v150 = InternalUtil.invokeMethodHandle();
            v150 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(a1, 62768, v145);
        }
        v93 = new Object[2];
        v97 = Integer.valueOf();
        v93[0] = v97;
        v101 = Long.valueOf();
        v93[1] = v101;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef4066a210  ((Ljava/lang/MatchException;)Ljava/lang/MatchException;)
    // lift confidence: high
    private static MatchException a(MatchException arg0) {
        return arg0;
    }

    // native EA: 0x46ef4066a220  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef4066a9b0  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1D31;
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
        if (Tb.class == 0) {
            // goto LABEL_186;
        }
        if (Tb.c == 0) {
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
        if (Tb.c == 0) {
            // goto LABEL_183;
        }
        v129 = Tb.c.get(v9);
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
        if (Tb.class == 0) {
            // goto LABEL_23;
        }
        if (Tb.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (Tb.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, Tb.class, Tb.d);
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
        if (((int)(NativeSupport.raw(62764, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 62764, v84);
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
        if (((int)(NativeSupport.raw(62767, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 62767, v108);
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
                    v129 = NativeSupport.raw(a1, Tb.class, Tb.d);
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
                                    if (Tb.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= Tb.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(62770, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 62770, v112);
                                    }
                                    if (Tb.b[0] == 0) {
                                        break;
                                    }
                                    v129 = Tb.b[0].getBytes(v106);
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
                                    v129 = Tb.a(v129);
                                    if (Tb.c == 0) {
                                        break;
                                    }
                                    v129 = Tb.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(62769, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x620054002F0061);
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
                v30 = sub_46EF4360ED20(a1, 62769, v58);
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

    // native EA: 0x46ef4066c6b0  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef4066c7b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = Tb.a(v67);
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

    // native EA: 0x46ef4066d2f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Tb.class == 0) {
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
        if (Tb.class == 0) {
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
        if (((int)(NativeSupport.raw(62771, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 62771, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(62772, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 62772, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(62773, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 62773, v82);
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
            super.<init>(v89, Tb.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef4066e4a0  ((JJ)I)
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
        if (Tb.class == 0) {
            // goto LABEL_138;
        }
        if (Tb.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Tb.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Tb.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Tb.g[0] != 0) {
            // goto LABEL_7;
        }
        if (Tb.class == 0) {
            // goto LABEL_138;
        }
        if (Tb.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Tb.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Tb.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Tb.f[0] != 0) && ((Tb.f[0] instanceof String) != 0)) {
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
                    v62 = ((-48) + ((v5 >> 35) & 0x7F)) + ((((-48) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Tb.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Tb.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Tb.f[0].toCharArray();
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
                        if (Tb.class == 0) {
                            break;
                        }
                        if (Tb.g == 0) {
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
                        if (Tb.g == 0) {
                            // goto LABEL_135;
                        }
                        Tb.g[(int)v6] = v50;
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

    // native EA: 0x46ef4066f360  (()V)
    // lift confidence: low
    private static void a() {
            long v41;
            long v43;
            long v52;
            long v54;
            long v56;
            long v58;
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
            long v87;
            long v89;
            long v90;
            long v92;
            long v93;
            long v95;
            long v96;
            long v98;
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
            Object[] v314 = new Object[3];
            Object[] v316 = new Object[4];
            Object[] v318 = new Object[4];
            Object[] v320 = new Object[5];
            Object[] v323 = new Object[5];
            Object[] v326 = new Object[5];
            Object[] v329 = new Object[5];
            Object[] v332 = new Object[5];
            Object[] v335 = new Object[5];
            Object[] v338 = new Object[5];
            Object[] v341 = new Object[5];
            Object[] v344 = new Object[5];
            Object[] v357 = new Object[8];
            Object[] v360 = new Object[4];
            Object[] v361 = new Object[4];
            Object[] v362 = new Object[4];
            Object[] v363 = new Object[7];
            Object[] v365 = new Object[6];
            Object[] v366 = new Object[6];
            Object[] v367 = new Object[6];
            Object[] v368 = new Object[6];
            Object[] v369 = new Object[6];
            Object[] v370 = new Object[6];
            Object[] v371 = new Object[6];
            Object[] v372 = new Object[6];
            Object[] v373 = new Object[6];
            Object[] v374 = new Object[6];
            Object[] v375 = new Object[6];
            Object[] v376 = new Object[11];
            Object[] v378 = new Object[8];
            Object[] v379 = new Object[14];

        if (((int)(NativeSupport.raw(62774, v254))) != 0) {
            if (Tb.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v56 = NativeSupport.newString(&0x7A007D007B007B);
            v254 = v56.intern();
            v58 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(env, 62774, v58);
            if (Tb.f != 0) {
                // label LABEL_7:
                Tb.f[0] = v254;
                if (((int)(NativeSupport.raw(62775, v253))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v253 = v60.intern();
                    v62 = NewGlobalRef(v253);
                    v253 = sub_46EF4360ED20(env, 62775, v62);
                }
                Tb.f[1] = v253;
                if (((int)(NativeSupport.raw(62776, v252))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x5D003000570072);
                    v252 = v63.intern();
                    v65 = NewGlobalRef(v252);
                    v252 = sub_46EF4360ED20(env, 62776, v65);
                }
                Tb.f[2] = v252;
                Tb.f[3] = Integer.TYPE;
                if (((int)(NativeSupport.raw(62777, v251))) != 0) {
                    if (Tb.g != 0) {
                        // goto LABEL_23;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v251 = v66.intern();
                    v68 = NewGlobalRef(v251);
                    v251 = sub_46EF4360ED20(env, 62777, v68);
                    if (Tb.g != 0) {
                        // label LABEL_23:
                        Tb.g[3] = v251;
                        if (((int)(NativeSupport.raw(62778, v250))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0xD0015006B0038);
                            v250 = v69.intern();
                            v71 = NewGlobalRef(v250);
                            v250 = sub_46EF4360ED20(env, 62778, v71);
                        }
                        Tb.f[4] = v250;
                        if (((int)(NativeSupport.raw(62779, v249))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x1B0015002B004D);
                            v249 = v72.intern();
                            v74 = NewGlobalRef(v249);
                            v249 = sub_46EF4360ED20(env, 62779, v74);
                        }
                        Tb.f[5] = v249;
                        if (((int)(NativeSupport.raw(62780, v248))) != 0) {
                        } else {
                            __rdtsc();
                            v75 = NativeSupport.newString(&1966080);
                            v248 = v75.intern();
                            v77 = NewGlobalRef(v248);
                            v248 = sub_46EF4360ED20(env, 62780, v77);
                        }
                        Tb.f[6] = v248;
                        if (((int)(NativeSupport.raw(62781, v247))) != 0) {
                        } else {
                            __rdtsc();
                            v78 = NativeSupport.newString(&0x13005C00210004);
                            v247 = v78.intern();
                            v80 = NewGlobalRef(v247);
                            v247 = sub_46EF4360ED20(env, 62781, v80);
                        }
                        Tb.f[7] = v247;
                        if (((int)(NativeSupport.raw(62782, v246))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v81 = NativeSupport.newString(stack);
                            v246 = v81.intern();
                            v83 = NewGlobalRef(v246);
                            v246 = sub_46EF4360ED20(env, 62782, v83);
                        }
                        Tb.f[8] = v246;
                        if (((int)(NativeSupport.raw(62783, v245))) != 0) {
                        } else {
                            __rdtsc();
                            v84 = NativeSupport.newString(&0x3500470003007A);
                            v245 = v84.intern();
                            v86 = NewGlobalRef(v245);
                            v245 = sub_46EF4360ED20(env, 62783, v86);
                        }
                        Tb.f[9] = v245;
                        if (((int)(NativeSupport.raw(62784, v244))) != 0) {
                        } else {
                            __rdtsc();
                            v87 = NativeSupport.newString(&0x60004C000F002A);
                            v244 = v87.intern();
                            v89 = NewGlobalRef(v244);
                            v244 = sub_46EF4360ED20(env, 62784, v89);
                        }
                        Tb.f[10] = v244;
                        if (((int)(NativeSupport.raw(62785, v243))) != 0) {
                        } else {
                            __rdtsc();
                            v90 = NativeSupport.newString(&0x15006D00190058);
                            v243 = v90.intern();
                            v92 = NewGlobalRef(v243);
                            v243 = sub_46EF4360ED20(env, 62785, v92);
                        }
                        Tb.f[11] = v243;
                        if (((int)(NativeSupport.raw(62786, v242))) != 0) {
                        } else {
                            __rdtsc();
                            v93 = NativeSupport.newString(&0x6D000A001C0079);
                            v242 = v93.intern();
                            v95 = NewGlobalRef(v242);
                            v242 = sub_46EF4360ED20(env, 62786, v95);
                        }
                        Tb.f[12] = v242;
                        Tb.f[13] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(62787, v241))) != 0) {
                            if (Tb.g != 0) {
                                // label LABEL_60:
                                Tb.g[13] = v241;
                                Tb.f[14] = Void.TYPE;
                                if (((int)(NativeSupport.raw(62789, v240))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v240 = v41.intern();
                                    v43 = NewGlobalRef(v240);
                                    v240 = sub_46EF4360ED20(env, 62789, v43);
                                }
                                if (Tb.g != 0) {
                                    Tb.g[14] = v240;
                                    Tb.f[15] = Double.TYPE;
                                    if (((int)(NativeSupport.raw(62791, v239))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v52 = NativeSupport.newString(stack);
                                        v239 = v52.intern();
                                        v54 = NewGlobalRef(v239);
                                        v239 = sub_46EF4360ED20(env, 62791, v54);
                                    }
                                    if (Tb.g != 0) {
                                        Tb.g[15] = v239;
                                        if (((int)(NativeSupport.raw(62792, v238))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x78003300690077);
                                            v238 = v99.intern();
                                            v101 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 62792, v101);
                                        }
                                        Tb.f[16] = v238;
                                        if (((int)(NativeSupport.raw(62793, v237))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(&0x2500490004000F);
                                            v237 = v103.intern();
                                            v105 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 62793, v105);
                                        }
                                        Tb.f[17] = v237;
                                        if (((int)(NativeSupport.raw(62794, v236))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v107 = NativeSupport.newString(stack);
                                            v236 = v107.intern();
                                            v109 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 62794, v109);
                                        }
                                        Tb.f[18] = v236;
                                        if (((int)(NativeSupport.raw(62795, v235))) != 0) {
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
                                            v235 = v111.intern();
                                            v113 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 62795, v113);
                                        }
                                        Tb.f[19] = v235;
                                        if (((int)(NativeSupport.raw(62796, v234))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v115 = NativeSupport.newString(stack);
                                            v234 = v115.intern();
                                            v117 = NewGlobalRef(v234);
                                            v234 = sub_46EF4360ED20(env, 62796, v117);
                                        }
                                        Tb.f[20] = v234;
                                        if (((int)(NativeSupport.raw(62797, v233))) != 0) {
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
                                            v119 = NativeSupport.newString(stack);
                                            v233 = v119.intern();
                                            v121 = NewGlobalRef(v233);
                                            v233 = sub_46EF4360ED20(env, 62797, v121);
                                        }
                                        Tb.f[21] = v233;
                                        if (((int)(NativeSupport.raw(62798, v232))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v232 = v123.intern();
                                            v125 = NewGlobalRef(v232);
                                            v232 = sub_46EF4360ED20(env, 62798, v125);
                                        }
                                        Tb.f[22] = v232;
                                        if (((int)(NativeSupport.raw(62799, v231))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v231 = v127.intern();
                                            v129 = NewGlobalRef(v231);
                                            v231 = sub_46EF4360ED20(env, 62799, v129);
                                        }
                                        Tb.f[23] = v231;
                                        if (((int)(NativeSupport.raw(62800, v230))) != 0) {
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
                                            v131 = NativeSupport.newString(&0x100200000007C);
                                            v230 = v131.intern();
                                            v133 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 62800, v133);
                                        }
                                        Tb.f[24] = v230;
                                        if (((int)(NativeSupport.raw(62801, v229))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v229 = v135.intern();
                                            v137 = NewGlobalRef(v229);
                                            v229 = sub_46EF4360ED20(env, 62801, v137);
                                        }
                                        Tb.f[25] = v229;
                                        if (((int)(NativeSupport.raw(62802, v228))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(stack);
                                            v228 = v139.intern();
                                            v141 = NewGlobalRef(v228);
                                            v228 = sub_46EF4360ED20(env, 62802, v141);
                                        }
                                        Tb.f[26] = v228;
                                        if (((int)(NativeSupport.raw(62803, v227))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v227 = v143.intern();
                                            v145 = NewGlobalRef(v227);
                                            v227 = sub_46EF4360ED20(env, 62803, v145);
                                        }
                                        Tb.f[27] = v227;
                                        if (((int)(NativeSupport.raw(62804, v226))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v226 = v147.intern();
                                            v149 = NewGlobalRef(v226);
                                            v226 = sub_46EF4360ED20(env, 62804, v149);
                                        }
                                        Tb.f[28] = v226;
                                        if (((int)(NativeSupport.raw(62806, v225))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v225 = v151.intern();
                                            v153 = NewGlobalRef(v225);
                                            v225 = sub_46EF4360ED20(env, 62806, v153);
                                        }
                                        Tb.f[29] = v225;
                                        if (((int)(NativeSupport.raw(62807, v224))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v224 = v155.intern();
                                            v157 = NewGlobalRef(v224);
                                            v224 = sub_46EF4360ED20(env, 62807, v157);
                                        }
                                        Tb.f[30] = v224;
                                        if (((int)(NativeSupport.raw(62809, v223))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v223 = v159.intern();
                                            v161 = NewGlobalRef(v223);
                                            v223 = sub_46EF4360ED20(env, 62809, v161);
                                        }
                                        Tb.f[31] = v223;
                                        if (((int)(NativeSupport.raw(62811, v222))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v222 = v163.intern();
                                            v165 = NewGlobalRef(v222);
                                            v222 = sub_46EF4360ED20(env, 62811, v165);
                                        }
                                        Tb.f[32] = v222;
                                        if (((int)(NativeSupport.raw(62812, v221))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v221 = v167.intern();
                                            v169 = NewGlobalRef(v221);
                                            v221 = sub_46EF4360ED20(env, 62812, v169);
                                        }
                                        Tb.f[33] = v221;
                                        if (((int)(NativeSupport.raw(62814, v220))) != 0) {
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
                                            v171 = NativeSupport.newString(stack);
                                            v220 = v171.intern();
                                            v173 = NewGlobalRef(v220);
                                            v220 = sub_46EF4360ED20(env, 62814, v173);
                                        }
                                        Tb.f[34] = v220;
                                        if (((int)(NativeSupport.raw(62815, v219))) != 0) {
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
                                            v175 = NativeSupport.newString(stack);
                                            v219 = v175.intern();
                                            v177 = NewGlobalRef(v219);
                                            v219 = sub_46EF4360ED20(env, 62815, v177);
                                        }
                                        Tb.f[35] = v219;
                                        if (((int)(NativeSupport.raw(62816, v218))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v218 = v179.intern();
                                            v181 = NewGlobalRef(v218);
                                            v218 = sub_46EF4360ED20(env, 62816, v181);
                                        }
                                        Tb.f[36] = v218;
                                        if (((int)(NativeSupport.raw(62817, v217))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v217 = v183.intern();
                                            v185 = NewGlobalRef(v217);
                                            v217 = sub_46EF4360ED20(env, 62817, v185);
                                        }
                                        Tb.f[37] = v217;
                                        if (((int)(NativeSupport.raw(62818, v216))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v216 = v187.intern();
                                            v189 = NewGlobalRef(v216);
                                            v216 = sub_46EF4360ED20(env, 62818, v189);
                                        }
                                        Tb.f[38] = v216;
                                        if (((int)(NativeSupport.raw(62819, v215))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v215 = v191.intern();
                                            v193 = NewGlobalRef(v215);
                                            v215 = sub_46EF4360ED20(env, 62819, v193);
                                        }
                                        Tb.f[39] = v215;
                                        if (((int)(NativeSupport.raw(62820, v214))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v214 = v195.intern();
                                            v197 = NewGlobalRef(v214);
                                            v214 = sub_46EF4360ED20(env, 62820, v197);
                                        }
                                        Tb.f[40] = v214;
                                        if (((int)(NativeSupport.raw(62821, v213))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v213 = v199.intern();
                                            v201 = NewGlobalRef(v213);
                                            v213 = sub_46EF4360ED20(env, 62821, v201);
                                        }
                                        Tb.f[41] = v213;
                                        if (((int)(NativeSupport.raw(62822, v212))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v212 = v203.intern();
                                            v205 = NewGlobalRef(v212);
                                            v212 = sub_46EF4360ED20(env, 62822, v205);
                                        }
                                        Tb.f[42] = v212;
                                        if (((int)(NativeSupport.raw(62823, v211))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v211 = v207.intern();
                                            v209 = NewGlobalRef(v211);
                                            v211 = sub_46EF4360ED20(env, 62823, v209);
                                        }
                                        Tb.f[43] = v211;
                                        return;
                                    }
        }
                                // label LABEL_156:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v96 = NativeSupport.newString(stack);
                            v241 = v96.intern();
                            v98 = NewGlobalRef(v241);
                            v241 = sub_46EF4360ED20(env, 62787, v98);
                            if (Tb.g != 0) {
                                // goto LABEL_60;
                            }
                        }
                        // goto LABEL_156;
                    }
                }
                // goto LABEL_156;
            }
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef40673f30  ((JJ)Ljava/lang/Class;)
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

        v53 = Tb.a(arg0);
        v54 = v53;
        if (Tb.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Tb.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Tb.f[0] == 0) || (v15 = Tb.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Tb.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Tb.class == 0) {
            // goto LABEL_41;
        }
        if (Tb.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Tb.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Tb.class, Tb.g);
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
        if (Tb.class == 0) {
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
        if (Tb.class == 0) {
            // goto LABEL_41;
        }
        if (Tb.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Tb.class, Tb.f);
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

    // native EA: 0x46ef40674710  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef40674b90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Tb.class == 0) {
            // goto LABEL_4;
        }
        if (Tb.a == 0) {
            // goto LABEL_4;
        }
        v30 = Tb.a(arg0);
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
                if (Tb.class == 0) {
                    // goto LABEL_4;
                }
                if (Tb.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Tb.b(v30);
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

    // native EA: 0x46ef40674f70  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Tb.class == 0) {
            // goto LABEL_4;
        }
        if (Tb.a == 0) {
            // goto LABEL_4;
        }
        v150 = Tb.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tb.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Tb.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Tb.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Tb.f[0] != 0) {
            v16 = Tb.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Tb.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Tb.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Tb.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Tb.g[0] != 0) {
                        v150 = Tb.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Tb.g[0] != 0) {
                            v150 = Tb.g[0].substring(v151);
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
                            if (Tb.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Tb.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Tb.b(v150);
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
                            if (Tb.g[0] != 0) {
                                v150 = Tb.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Tb.g[0] != 0) {
                                    v150 = Tb.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Tb.g[0] != 0) {
                                        v150 = Tb.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Tb.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Tb.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Tb.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Tb.f == 0) {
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
                                                if (Tb.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Tb.f[(int)v151] = v124;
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
                                                        if (Tb.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Tb.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Tb.b(v150);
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
                                            if (Tb.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Tb.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(62788, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 62788, v94);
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
                                                if (((int)(NativeSupport.raw(62790, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 62790, v148);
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
                                            if (Tb.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Tb.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Tb.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Tb.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Tb.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Tb.b(&0x49E25185AC72F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Tb.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Tb.class == 0) {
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
        v108 = Tb.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Tb.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Tb.f[0].getKey();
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

    // native EA: 0x46ef40676f50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef406776d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Tb.class == 0) {
            // goto LABEL_4;
        }
        if (Tb.a == 0) {
            // goto LABEL_4;
        }
        v37 = Tb.a(arg0);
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
                if (Tb.class == 0) {
                    // goto LABEL_4;
                }
                if (Tb.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Tb.b(v37);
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

    // native EA: 0x46ef40677b30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Tb.class == 0) {
            // goto LABEL_4;
        }
        if (Tb.a == 0) {
            // goto LABEL_4;
        }
        v315 = Tb.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tb.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Tb.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Tb.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Tb.f[0] == 0) || (v16 = Tb.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Tb.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Tb.f[0] != 0) {
                v315 = Tb.f[0].getKey();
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
        if (Tb.class == 0) {
            // goto LABEL_4;
        }
        if (Tb.b == 0) {
            // goto LABEL_4;
        }
        v315 = Tb.b(v315);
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
                if (Tb.class == 0) {
                    // goto LABEL_4;
                }
                if (Tb.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Tb.b(v315);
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
        if (Tb.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Tb.a == 0) {
                // goto LABEL_4;
            }
            v315 = Tb.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(62805, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 62805, v105);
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
                v315 = Tb.b(&0x49E25185AC72F);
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
                            if (Tb.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Tb.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Tb.b(v315);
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
                        if (Tb.f == 0) {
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
                        if (Tb.f == 0) {
                            // goto LABEL_289;
                        }
                        Tb.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(62808, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 62808, v172);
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
                        if (((int)(NativeSupport.raw(62810, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 62810, v197);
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
                        if (Tb.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Tb.f[0].getName();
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
                        if (Tb.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Tb.f[0].getName();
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
                                if (((int)(NativeSupport.raw(62813, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 62813, v223);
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
                        if (Tb.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Tb.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Tb.b(&0x49E25185AC72F);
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
            if (Tb.class == 0) {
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

    // native EA: 0x46ef4067b050  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 196)) > 0x37) || (, !(_bittest64(&0x80000000000401, (int)(v139 + 60))))) {
            if (((int)v139) != 105) {
                if (Tb.class == 0) {
                    // goto LABEL_19;
                }
                if (Tb.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Tb.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Tb.class, Tb.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Tb.f == 0) {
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
                v139 = NativeSupport.raw(a1, Tb.class, Tb.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Tb.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Tb.class, Tb.a, arg4);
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
                                    if (v139 == 254) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 80) {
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
        if (Tb.class == 0) {
            // goto LABEL_19;
        }
        if (Tb.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Tb.class, Tb.c, arg4);
        v20 = env;
        if (Tb.f == 0) {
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
        v139 = NativeSupport.raw(a1, Tb.class, Tb.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Tb.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Tb.class, Tb.a, arg4);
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
                            case 105:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 196:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 206:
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
        if (((int)(NativeSupport.raw(62824, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 62824, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(62825, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 62825, v111);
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
        if (((int)(NativeSupport.raw(62826, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 62826, v114);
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

    // native EA: 0x46ef4067ce60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Tb.a(arg0);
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

    // native EA: 0x46ef4067d4e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Tb.class == 0) {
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
        if (Tb.class == 0) {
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
        if (((int)(NativeSupport.raw(62827, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 62827, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(62828, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 62828, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(62829, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 62829, v79);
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
            super.<init>(v86, Tb.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef4067e690  (()V)
    // lift confidence: low
    private static void _c3cfb1dca1004a33f385bb170765dfa1() {
            long v22;
            long v30;
            long v31;
            long v35;
            long v36;
            long v40;
            long v42;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v78;
            int v82;
            int v84;
            int v85;
            int v86;
            int v90;
            long v91;
            long v101;
            long v102;
            long v103;
            long v105;
            long v107;
            long v109;
            long v114;
            long v115;
            int v116;
            int v119;
            long v120;
            int v121;
            int v124;
            int v128;
            int v129;
            int v130;
            long v131;
            long v133;
            int v135;
            long v136;
            int v139;
            int v141;
            int v142;
            long v148;
            long v153;
            long v154;
            long v156;
            long v160;
            long v161;
            long v162;
            long v164;
            long v168;
            long v171;
            int v172;
            int v173;
            long v180;
            long v190;
            long v196;
            long v204;
            long v207;
            long v210;
            long v213;
            long v219;
            int v220;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v245;
            long v248;
            long v249;
            byte v256;
            byte v257;
            byte v258;
            long v263;
            long v267;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v306;
            int v307;
            long v309;
            int v310;
            Object[] v311 = new Object[2];
            Object[] v313 = new Object[4];
            Object[] v315 = new Object[8];
            Object[] v317 = new Object[6];
            Object[] v318 = new Object[10];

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
            // goto LABEL_260;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Lk == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tb.class == 0) {
            // goto LABEL_4;
        }
        if (Tb.a == 0) {
            // goto LABEL_4;
        }
        Tb.a = odd.Lk(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Tb.f == 0) {
            // goto LABEL_4;
        }
        Tb.f = new Object[(int)44];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Tb.g == 0) {
            // goto LABEL_4;
        }
        Tb.g = new String[(int)44];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tb.a == 0) {
            // goto LABEL_4;
        }
        Tb.a();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_260;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tb.class == 0) {
            // goto LABEL_4;
        }
        if (Tb.d == 0) {
            // goto LABEL_4;
        }
        Tb.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Tb.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = Tb.a ^ 0x16EDBB7CD0BE;
        if (((int)(NativeSupport.raw(62830, v275))) != 0) {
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
            v275 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v275);
            v31 = sub_46EF4360ED20(env, 62830, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(62831, v274))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v274 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v274);
            v36 = sub_46EF4360ED20(env, 62831, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(Tb.a);
            v245 = (int)(((int)(v42 >>> 32)) >>> 32);
            v267 = (byte)v42;
            v245 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_263:
                // label LABEL_261:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v245);
            while (1) {
                v245 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_263;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v245);
                if (0 >= 0xFF) {
                    v309 = Cipher.getInstance(v31);
                    v310 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v310;
                } else {
                    v56 = 0 + 1;
                }
                if (8 == 64) {
                    if (v40 == 0) {
                        break;
                    }
                    super.<init>(v40);
                    if ((SecretKeyFactory.getInstance(v36)) == 0) {
                        break;
                    }
                    v65 = new IvParameterSpec();
                    if (v65 != 0) {
                        if (v65 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v309 == 0) {
                            break;
                        }
                        v309.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v65);
                        v72 = new String[(int)4];
                        if (v72 != 0) {
                            if (((int)(NativeSupport.raw(62832, v273))) != 0) {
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
                                v75 = NativeSupport.newString(stack);
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v273 = v75.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v77 = NewGlobalRef(v273);
                                v74 = sub_46EF4360ED20(env, 62832, v77);
                            }
                            v78 = sub_46EF4360F510(env, v74);
                            // label LABEL_95:
                            v248 = v56;
                            v90 = (-1) + 1;
                            v91 = (int)(((int)(((-1) + 1) >>> 32)) >>> 32);
                            v91 = (16 + (-1)) + 1;
                            if (v74 == 0) {
                                break;
                            }
                            while (1) {
                                v263 = v248;
                                v101 = v74.substring((-1) + 1, v91);
                                if (((int)(NativeSupport.raw(62834, v271))) != 0) {
                                } else {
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
                                    v271 = v103.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v105 = NewGlobalRef(v271);
                                    v102 = sub_46EF4360ED20(env, 62834, v105);
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.getBytes == 0) {
                                    break;
                                }
                                if (v101 == 0) {
                                    // goto LABEL_260;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v107 = v101.getBytes(v102);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v35 == 0) {
                                    // goto LABEL_260;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v109 = v35.doFinal(v107);
                                if (Tb.class == 0) {
                                    break;
                                }
                                if (Tb.a == 0) {
                                    break;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (String.class == 0) {
                                    break;
                                }
                                if (self.intern == 0) {
                                    break;
                                }
                                if ((Tb.a(v35.doFinal(v107))) == 0) {
                                    // goto LABEL_260;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v115 = Tb.a(v35.doFinal(v107)).intern();
                                if (((int)v263) >= 0xFF) {
                                    v114 = -1;
                                } else {
                                    v116 = v263 + 1;
                                }
                                if (((int)v114) != 0) {
                                    if (v72 == 0) {
                                        // goto LABEL_260;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v119 = v90 + 16;
                                    if ((v90 + 16) < v78) {
                                        v139 = v90 + 16;
                                        if (v74 == 0) {
                                            // goto LABEL_260;
                                        }
                                        v141 = 0 + 1;
                                        v142 = v74.charAt(v119);
                                        v82 = v116 + 1;
                                        v84 = v74.charAt(v119);
                                        v85 = 0 + 1;
                                        if (v116 == 255) {
                                        }
                                        // goto LABEL_95;
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(62833, v272))) != 0) {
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
                                        v131 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v272 = v131.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v133 = NewGlobalRef(v272);
                                        v120 = sub_46EF4360ED20(env, 62833, v133);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v129 = sub_46EF4360F510(env, v120);
                                } else {
                                    if (v72 == 0) {
                                        // goto LABEL_260;
                                    }
                                    v72[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v121 = v90 + 16;
                                    if ((v90 + 16) >= v78) {
                                        if (Tb.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Tb.b == 0) {
                                            // goto LABEL_4;
                                        }
                                        Tb.b = v72;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (ConcurrentHashMap.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v148 = new ConcurrentHashMap();
                                        if (v148 == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self. >= init>) {
                                            // goto LABEL_4;
                                        }
                                        if (v148 == 0) {
                                            // goto LABEL_260;
                                        }
                                        super.<init>();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Tb.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Tb.c == 0) {
                                            // goto LABEL_4;
                                        }
                                        Tb.c = v148;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)(NativeSupport.raw(62835, v270))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v154 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v270 = v154.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v156 = NewGlobalRef(v270);
                                            v153 = sub_46EF4360ED20(env, 62835, v156);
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
                                        v160 = Cipher.getInstance(v153);
                                        if (((int)(NativeSupport.raw(62836, v269))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v162 = NativeSupport.newString(&4522052);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v269 = v162.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v164 = NewGlobalRef(v269);
                                            v161 = sub_46EF4360ED20(env, 62836, v164);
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
                                        v168 = new byte[8];
                                        if (v168 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v245 = __PAIR64__((int)(v42 >>> 32), v267);
                                        if ((((int)0) >= v168.length) || (((int)0) < 0)) {
                                            // goto LABEL_263;
                                        }
                                        NativeSupport.setByteArrayRegion(v168, (int)0, 1, v245);
                                        while (1) {
                                            v249 = 1;
                                            v180 = ((long)(v30 << 8)) >> 56;
                                            v245 = (int)(((int)(v180 >>> 32)) >>> 32);
                                            v245 = (byte)v180;
                                            if (v168 == 0) {
                                                // goto LABEL_260;
                                            }
                                            if ((((int)1) >= v168.length) || (((int)1) < 0)) {
                                                // goto LABEL_263;
                                            }
                                            NativeSupport.setByteArrayRegion(v168, (int)1, 1, v245);
                                            if (v116 >= 0xFF) {
                                                v306 = Cipher.getInstance(v153);
                                                v307 = SecretKeyFactory.getInstance(v161);
                                                SecretKeyFactory.getInstance(v161) = v307;
                                            } else {
                                                ++v173;
                                            }
                                            v172 = v249 + 1;
                                            v171 = 8 + 8;
                                            v263 = 0;
                                            if (v171 == 64) {
                                                if (DESKeySpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v168 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                super.<init>(v168);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (SecretKeyFactory.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.generateSecret == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if ((SecretKeyFactory.getInstance(v161)) == 0) {
                                                    // goto LABEL_260;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v190 = new IvParameterSpec();
                                                if (v190 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (IvParameterSpec.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v190 == 0) {
                                                    // goto LABEL_260;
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
                                                if (v306 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                v306.init(2, SecretKeyFactory.getInstance(v161).generateSecret(v168), v190);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v196 = new byte[8];
                                                if (v196 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)0) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)0) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                v258 = (int)(SHIBYTE(0x73A1CE4B4BD57650));
                                                NativeSupport.setByteArrayRegion(v196, (int)0, 1, v258, Cipher.class);
                                                if (((int)1) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)1) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                v257 = (int)(SBYTE6(0x73A1CE4B4BD57650));
                                                NativeSupport.setByteArrayRegion(v196, (int)1, 1, v257);
                                                if (((int)2) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)2) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                v256 = (int)(SBYTE5(0x73A1CE4B4BD57650));
                                                NativeSupport.setByteArrayRegion(v196, (int)2, 1, v256);
                                                v204 = (int)(0x73A1CE4B4BD57650 >>> 32);
                                                v204 = SBYTE4(0x73A1CE4B4BD57650);
                                                if (((int)3) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)3) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)3, 1, v204);
                                                v207 = 0x73A1CE4B4BD57650 >> 24;
                                                v207 = SBYTE3(0x73A1CE4B4BD57650);
                                                if (((int)4) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)4) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)4, 1, v207);
                                                v210 = 0x73A1CE4B4BD57650 >> 16;
                                                v210 = SBYTE2(0x73A1CE4B4BD57650);
                                                if (((int)5) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)5) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)5, 1, v210);
                                                v213 = 0x73A1CE4B4BD57650 >> 8;
                                                v213 = SBYTE1(0x73A1CE4B4BD57650);
                                                if (((int)6) >= v196.length) {
                                                    // goto LABEL_263;
                                                }
                                                if (((int)6) < 0) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)6, 1, v213);
                                                if ((((int)7) >= v196.length) || (((int)7) < 0)) {
                                                    // goto LABEL_263;
                                                }
                                                NativeSupport.setByteArrayRegion(v196, (int)7, 1, &0x73A1CE4B4BD57650);
                                                if (Cipher.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.doFinal == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v160 == 0) {
                                                    // goto LABEL_260;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v219 = v160.doFinal(v196);
                                                if ((v160.doFinal(v196)) == 0) {
                                                    // goto LABEL_260;
                                                }
                                                v220 = v160.doFinal(v196).length;
                                                if ((((int)0) < v220) && (((int)0) >= 0)) {
                                                    v221 = GetPrimitiveArrayCritical(v219, 0);
                                                    ReleasePrimitiveArrayCritical(v219, v221, 2);
                                                    if ((((int)1) < v219.length) && (((int)1) >= 0)) {
                                                        v223 = GetPrimitiveArrayCritical(v219, 0);
                                                        ReleasePrimitiveArrayCritical(v219, v223, 2);
                                                        if ((((int)2) < v219.length) && (((int)2) >= 0)) {
                                                            v225 = GetPrimitiveArrayCritical(v219, 0);
                                                            ReleasePrimitiveArrayCritical(v219, v225, 2);
                                                            if ((((int)3) < v219.length) && (((int)3) >= 0)) {
                                                                v227 = GetPrimitiveArrayCritical(v219, 0);
                                                                ReleasePrimitiveArrayCritical(v219, v227, 2);
                                                                if ((((int)4) < v219.length) && (((int)4) >= 0)) {
                                                                    v229 = GetPrimitiveArrayCritical(v219, 0);
                                                                    ReleasePrimitiveArrayCritical(v219, v229, 2);
                                                                    if ((((int)5) < v219.length) && (((int)5) >= 0)) {
                                                                        v231 = GetPrimitiveArrayCritical(v219, 0);
                                                                        ReleasePrimitiveArrayCritical(v219, v231, 2);
                                                                        if ((((int)6) < v219.length) && (((int)6) >= 0)) {
                                                                            v233 = GetPrimitiveArrayCritical(v219, 0);
                                                                            ReleasePrimitiveArrayCritical(v219, v233, 2);
                                                                            if ((((int)7) < v219.length) && (((int)7) >= 0)) {
                                                                                v235 = GetPrimitiveArrayCritical(v219, 0);
                                                                                ReleasePrimitiveArrayCritical(v219, v235, 2);
                                                                                if (((int)(v263 - 255)) <= 0xFFFFFEFF) {
                                                                                }
                                                                                Tb.e = 0x73A1CE4B4BD57650;
                                                                                // goto LABEL_4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                // goto LABEL_263;
                                            }
                                        }
                                    }
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.charAt == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v35 == 0) {
                                        // goto LABEL_260;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v124 = v35.charAt(v121);
                                    if (v116 == 255) {
                                    } else {
                                        v130 = v116 + 1;
                                        v128 = v35.charAt(v121);
                                    }
                                }
                                v248 = v130;
                                v135 = 0x73A1CE4B4BD57650 + 1;
                                v136 = (int)(((int)((0x73A1CE4B4BD57650 + 1) >>> 32)) >>> 32);
                                v136 = (v128 + 0x73A1CE4B4BD57650) + 1;
                                if (v35 == 0) {
                                    // goto LABEL_260;
                                }
                                v86 = 0 + 1;
                                continue;
                                // goto LABEL_4;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_260:
            // goto LABEL_261;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
