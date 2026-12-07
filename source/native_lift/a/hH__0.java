package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hH  (readable: WTap)
// module: W-Tap
public class hH extends xC {

    private bZ r; // La/bZ;
    private ri s; // La/ri;
    private ri n; // La/ri;
    private ri f; // La/ri;
    private AQ z; // La/AQ;
    private bJ F; // La/bJ;
    private bJ X; // La/bJ;
    private bN d; // La/bN;
    private boolean S; // Z
    private boolean b; // Z
    private long N; // J
    private static long a; // J
    private static String c; // Ljava/lang/String;
    private static long[] g; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map j; // Ljava/util/Map;
    private static long k; // J
    private static Object[] l; // [Ljava/lang/Object;
    private static String[] o; // [Ljava/lang/String;

    public hH() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a03dfd0  (()V)
    // lift confidence: medium
    public void R() {
            long v11;
            long v15;
            long v19;
            long v23;
            int v25;
            long v28;
            long v32;
            long v36;
            long v40;
            int v42;
            long v50;
            long v52;
            long v59;
            long v68;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v94;
            long v103;
            long v110;
            long v112;
            long v118;
            long v122;

        if (self != 0) {
            super.R();
            if (((int)(NativeSupport.raw(45665, v122))) == 0) {
                v50 = Object.lookup();
                return;
                v52 = new Class[3];
                v52[0] = MethodHandles.Lookup.class;
                v52[1] = String.class;
                v52[2] = MethodType.class;
                v59 = MethodType.methodType();
                return;
                v50.findStatic();
                v68 = new Class[2];
                v68[0] = Integer.TYPE;
                v68[1] = Long.TYPE;
                v75 = MethodType.methodType();
                v77 = new Object[3];
                v77[0] = v50;
                v77[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v77[2] = v75;
                v122 = InternalUtil.invokeMethodHandle();
                v122 = InternalUtil.spreadOf();
                v83 = NewGlobalRef(v122);
                v122 = sub_46EF4360ED20(env, 45665, v83);
            }
            v11 = new Object[2];
            v15 = Integer.valueOf();
            v11[0] = v15;
            v19 = Long.valueOf();
            v11[1] = v19;
            v23 = InternalUtil.invokeSpread();
            v25 = v23.intValue();
            self.S = v25;
            if (((int)(NativeSupport.raw(45668, v122))) == 0) {
                v85 = Object.lookup();
                return;
                v87 = new Class[3];
                v87[0] = MethodHandles.Lookup.class;
                v87[1] = String.class;
                v87[2] = MethodType.class;
                v94 = MethodType.methodType();
                return;
                v85.findStatic();
                v103 = new Class[2];
                v103[0] = Integer.TYPE;
                v103[1] = Long.TYPE;
                v110 = MethodType.methodType();
                v112 = new Object[3];
                v112[0] = v85;
                v112[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
                v112[2] = v110;
                v122 = InternalUtil.invokeMethodHandle();
                v122 = InternalUtil.spreadOf();
                v118 = NewGlobalRef(v122);
                v122 = sub_46EF4360ED20(env, 45668, v118);
            }
            v28 = new Object[2];
            v32 = Integer.valueOf();
            v28[0] = v32;
            v36 = Long.valueOf();
            v28[1] = v36;
            v40 = InternalUtil.invokeSpread();
            v42 = v40.intValue();
            self.b = v42;
            self.N = hH.k;
        }
    }

    // native EA: 0x46ef3a03f610  (()V)
    // lift confidence: medium
    public void W() {
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v30;
            long v31;
            long v35;
            long v37;
            long v39;
            long v43;
            long v47;
            long v51;
            long v55;
            long v59;
            long v63;
            long v67;
            long v73;
            long v75;
            long v82;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v106;
            long v108;
            long v111;
            long v116;
            long v122;
            long v128;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v147;
            long v156;
            long v158;
            long v165;
            long v167;
            long v171;
            long v174;
            long v176;
            long v183;
            long v192;
            long v199;
            long v201;
            long v207;
            long v213;
            long v214;
            long v215;
            long v217;
            long v221;

        super.W();
        v221 = hH.a ^ 0x4A04CBB47B50;
        v217 = hH.a ^ 0x4A04CBB47B50;
        if (((int)(NativeSupport.raw(45670, v213))) == 0) {
            v73 = Object.lookup();
            return;
            v75 = new Class[3];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v82 = MethodType.methodType();
            return;
            v214 = v73.findStatic();
            return;
            v87 = new Class[2];
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v73;
            v98[1] = "\u00ea";
            v98[2] = v96;
            v213 = InternalUtil.invokeMethodHandle();
            v213 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v213);
            v213 = sub_46EF4360ED20(a1, 45670, v104);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 == 0) {
            // goto LABEL_133;
        }
        v22.x(self);
        if (((int)(NativeSupport.raw(45672, v213))) == 0) {
            v106 = Object.lookup();
            return;
            v108 = new Class[3];
            v111 = env;
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v116 = MethodType.methodType();
            v215 = v106.findStatic();
            return;
            v122 = new Class[2];
            v128 = GetStaticObjectField(Long.class);
            v122[0] = v128;
            v122[1] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v106;
            v133[1] = "\u00ea";
            v133[2] = v131;
            v213 = InternalUtil.invokeMethodHandle();
            v213 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v213);
            v213 = sub_46EF4360ED20(a1, 45672, v137);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (v35 == 0) {
            // label LABEL_133:
            return;
        }
        v35.O(self);
        v217 = 22975;
        v37 = hH.a ^ 0x1F7083FCD46038F;
        if (((int)(NativeSupport.raw(45673, v213))) == 0) {
            v139 = Object.lookup();
            return;
            v141 = new Class[3];
            v141[0] = MethodHandles.Lookup.class;
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v147 = MethodType.methodType();
            return;
            v139.findStatic();
            v156 = new Class[2];
            v158 = env;
            NativeSupport.raw(a1, v156, 0, Integer.TYPE);
            v156[1] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v139;
            v167[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v167[2] = v165;
            v213 = InternalUtil.invokeMethodHandle();
            v213 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v213);
            v213 = sub_46EF4360ED20(a1, 45673, v171);
        }
        v39 = new Object[2];
        v43 = Integer.valueOf();
        v39[0] = v43;
        v47 = Long.valueOf();
        v39[1] = v47;
        v51 = InternalUtil.invokeSpread();
        v217 = v51.intValue();
        self.S = (int)v217;
        v217 = 22975;
        if (((int)(NativeSupport.raw(45675, v213))) == 0) {
            v174 = Object.lookup();
            return;
            v176 = new Class[3];
            v176[0] = MethodHandles.Lookup.class;
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v183 = MethodType.methodType();
            return;
            v174.findStatic();
            v192 = new Class[2];
            v192[0] = Integer.TYPE;
            v192[1] = Long.TYPE;
            v199 = MethodType.methodType();
            v201 = new Object[3];
            v201[0] = v174;
            v201[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v201[2] = v199;
            v213 = InternalUtil.invokeMethodHandle();
            v213 = InternalUtil.spreadOf();
            v207 = NewGlobalRef(v213);
            v213 = sub_46EF4360ED20(a1, 45675, v207);
        }
        v55 = new Object[2];
        v59 = Integer.valueOf();
        v55[0] = v59;
        v63 = Long.valueOf();
        v55[1] = v63;
        v67 = InternalUtil.invokeSpread();
        v217 = v67.intValue();
        self.b = (int)v217;
    }

    // native EA: 0x46ef3a041dd0  ((La/JL;)V)
    // lift confidence: low
    public void x(JL arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, PopLocalFrame, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement
        return env;
    }

    // native EA: 0x46ef3a061480  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void l(Object[] arg0) {
            byte v11;
            byte v18;
            byte v25;
            byte v31;
            long v41;
            long v46;
            long v47;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v65;
            long v67;
            long v73;
            long v78;
            long v86;
            long v88;
            long v92;
            long v94;
            long v99;
            long v100;
            long v103;
            long v120;
            long v130;
            long v136;
            long v139;
            long v147;
            long v152;
            long v162;
            long v167;
            long v171;
            long v173;
            long v177;
            long v181;
            long v184;
            long v204;
            long v210;
            long v216;
            long v219;
            long v227;
            long v232;
            long v238;
            long v243;
            long v247;
            long v249;
            long v253;
            long v257;
            long v267;
            long v269;
            long v276;
            long v281;
            long v287;
            long v290;
            long v292;
            long v298;
            long v300;
            long v302;
            long v308;
            long v313;
            long v322;
            long v324;
            long v328;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v356;

        v345 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_252;
        }
        v344 = arg0[1].intValue();
        v345 = 3;
        if (arg0 == 0) {
            // goto LABEL_252;
        }
        if ((((int)v345) >= arg0.length) || (((int)v345) < 0)) {
            // goto LABEL_256;
        }
        v344 = arg0[v345];
        v18 = v344 instanceof Boolean;
        if (v18 == 0) {
            // label LABEL_257:
            // label LABEL_253:
            return;
        }
        if (v344 == 0) {
            // goto LABEL_252;
        }
        v344 = (int)(v344.booleanValue());
        v345 = 2;
        if (arg0 == 0) {
            // goto LABEL_252;
        }
        v349 = v344;
        if ((((int)v345) >= arg0.length) || (((int)v345) < 0)) {
            // label LABEL_256:
            // goto LABEL_253;
        }
        v344 = arg0[v345];
        v25 = v344 instanceof Long;
        if (v25 == 0) {
            // goto LABEL_257;
        }
        if (v344 == 0) {
            // goto LABEL_252;
        }
        v344 = v344.longValue();
        v345 = 0;
        if (arg0 == 0) {
            // goto LABEL_252;
        }
        if ((((int)v345) >= arg0.length) || (((int)v345) < 0)) {
            // goto LABEL_256;
        }
        v344 = arg0[v345];
        v31 = v344 instanceof Integer;
        if (v31 == 0) {
            // goto LABEL_257;
        }
        if (v344 == 0) {
            // goto LABEL_252;
        }
        v344 = v344.intValue();
        v354 = v344;
        v352 = hH.a ^ v344;
        v353 = (hH.a ^ v344) ^ 0x37D46058F865;
        v344 = System.currentTimeMillis();
        self.N = v344;
        if (((int)(NativeSupport.raw(45760, v342))) == 0) {
            v267 = Object.lookup();
            return;
            v269 = new Class[3];
            v269[0] = MethodHandles.Lookup.class;
            v269[1] = String.class;
            v269[2] = MethodType.class;
            v276 = MethodType.methodType();
            return;
            v348 = v267.findStatic();
            return;
            v281 = new Class[2];
            v287 = GetStaticObjectField(Long.class);
            v281[0] = v287;
            v281[1] = Long.TYPE;
            v290 = MethodType.methodType();
            v292 = new Object[3];
            v292[0] = v267;
            v292[1] = "\u00ea";
            v292[2] = v290;
            v342 = InternalUtil.invokeMethodHandle();
            v342 = InternalUtil.spreadOf();
            v298 = NewGlobalRef(v342);
            v342 = sub_46EF4360ED20(env, 45760, v298);
        }
        v41 = new Object[2];
        v46 = Long.valueOf();
        v41[0] = v46;
        v47 = Long.valueOf();
        v41[1] = v47;
        v51 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45761, v342))) == 0) {
            v300 = Object.lookup();
            return;
            v302 = new Class[3];
            v302[0] = MethodHandles.Lookup.class;
            v302[1] = String.class;
            v302[2] = MethodType.class;
            v308 = MethodType.methodType();
            return;
            v351 = v300.findStatic();
            return;
            v313 = new Class[3];
            v313[0] = Object.class;
            v313[1] = Long.TYPE;
            v313[2] = Long.TYPE;
            v322 = MethodType.methodType();
            v324 = new Object[3];
            v324[0] = v300;
            v324[1] = "\u00ea";
            v324[2] = v322;
            v342 = InternalUtil.invokeMethodHandle();
            v342 = InternalUtil.spreadOf();
            v328 = NewGlobalRef(v342);
            v342 = sub_46EF4360ED20(env, 45761, v328);
        }
        v53 = new Object[3];
        v53[0] = self;
        v58 = Long.valueOf();
        v53[1] = v58;
        v59 = Long.valueOf();
        v53[2] = v59;
        v63 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45762, v342))) == 0) {
            v65 = Object.lookup();
            return;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v73 = MethodType.methodType();
            return;
            v348 = v65.findStatic();
            return;
            v78 = new Class[2];
            v78[0] = Long.TYPE;
            v78[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v65;
            v88[1] = "\u00fe";
            v88[2] = v86;
            v342 = InternalUtil.invokeMethodHandle();
            v342 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v342);
            v342 = sub_46EF4360ED20(env, 45762, v92);
        }
        v94 = new Object[2];
        v99 = Long.valueOf();
        v94[0] = v99;
        v100 = Long.valueOf();
        v94[1] = v100;
        v103 = InternalUtil.invokeSpread();
        if (v63 != 0) {
            v344 = v63.c(v103);
            v345 = (int)v354;
            if (v344 != 0) {
                v344 = v344.v(v345);
                v346 = v349;
                if (((int)(NativeSupport.raw(45763, v342))) == 0) {
                    v351 = Object.lookup();
                    new Class[0];
                    v353 = MethodType.methodType();
                    v120 = new Class[2];
                    v120[0] = Boolean.TYPE;
                    v120[1] = Long.TYPE;
                    v130 = MethodType.methodType();
                    v350 = MethodHandleNatives.linkMethodHandleConstant();
                    v136 = new Class[0];
                    v356 = MethodType.methodType();
                    return;
                    v139 = new Class[6];
                    v139[0] = MethodHandles.Lookup.class;
                    v139[1] = String.class;
                    v139[2] = MethodType.class;
                    v139[3] = MethodType.class;
                    v139[4] = MethodHandle.class;
                    v139[5] = MethodType.class;
                    v147 = MethodType.methodType();
                    return;
                    v351 = v351.findStatic();
                    return;
                    v152 = new Class[3];
                    v152[0] = hH.class;
                    v152[1] = Boolean.TYPE;
                    v152[2] = Long.TYPE;
                    v162 = MethodType.methodType();
                    v167 = new Object[6];
                    v167[0] = v351;
                    v167[1] = "run";
                    v167[2] = v162;
                    v167[3] = v353;
                    v167[4] = v350;
                    v167[5] = v356;
                    v342 = InternalUtil.invokeMethodHandle();
                    v342 = InternalUtil.spreadOf();
                    v171 = NewGlobalRef(v342);
                    v342 = sub_46EF4360ED20(env, 45763, v171);
                }
                v173 = new Object[3];
                v173[0] = self;
                v177 = Boolean.valueOf();
                v173[1] = v177;
                v181 = Long.valueOf();
                v173[2] = v181;
                v184 = InternalUtil.invokeSpread();
                if (v344 != 0) {
                    v344 = v344.c(v184);
                    v345 = 0;
                    v347 = v354;
                    v346 = v344 - v354;
                    v345 = NativeSupport.raw(env, 0, (int)(v344 - v354));
                    v345 = (int)v345;
                    if (v344 != 0) {
                        v344 = v344.v(v345);
                        v346 = v352 ^ 0x5F6242E08147;
                        if (((int)(NativeSupport.raw(45765, v342))) == 0) {
                            v352 = Object.lookup();
                            new Class[0];
                            v354 = MethodType.methodType();
                            v204 = new Class[1];
                            v204[0] = Long.TYPE;
                            v210 = MethodType.methodType();
                            v353 = MethodHandleNatives.linkMethodHandleConstant();
                            v216 = new Class[0];
                            v348 = MethodType.methodType();
                            return;
                            v219 = new Class[6];
                            v219[0] = MethodHandles.Lookup.class;
                            v219[1] = String.class;
                            v219[2] = MethodType.class;
                            v219[3] = MethodType.class;
                            v219[4] = MethodHandle.class;
                            v219[5] = MethodType.class;
                            v227 = MethodType.methodType();
                            return;
                            v352.findStatic();
                            return;
                            v232 = new Class[2];
                            v232[0] = hH.class;
                            v232[1] = Long.TYPE;
                            v238 = MethodType.methodType();
                            v243 = new Object[6];
                            v243[0] = v352;
                            v243[1] = "run";
                            v243[2] = v238;
                            v243[3] = v354;
                            v243[4] = v353;
                            v243[5] = v348;
                            v342 = InternalUtil.invokeMethodHandle();
                            v342 = InternalUtil.spreadOf();
                            v247 = NewGlobalRef(v342);
                            v342 = sub_46EF4360ED20(env, 45765, v247);
                        }
                        v249 = new Object[2];
                        v249[0] = self;
                        v253 = Long.valueOf();
                        v249[1] = v253;
                        v257 = InternalUtil.invokeSpread();
                        if (v344 != 0) {
                            v344 = v344.X(v257);
                            if (v344 != 0) {
                                v344 = v344.n();
                                if (v51 != 0) {
                                    v343 = v51.b(v344);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        // label LABEL_252:
        // goto LABEL_253;
    }

    // native EA: 0x46ef3a065550  ((La/Yh;)V)
    // lift confidence: low
    public void y(Yh arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v34;
            long v36;
            byte v38;
            long v40;
            long v45;
            long v46;
            long v50;
            long v52;
            byte v53;
            long v55;
            long v56;
            long v62;
            long v63;
            long v67;
            long v69;
            long v70;
            long v72;
            long v74;
            long v77;
            long v82;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v109;
            long v110;
            long v112;
            long v113;
            long v115;
            long v117;
            long v123;
            long v124;
            long v128;
            long v130;
            long v132;
            long v139;
            long v144;
            long v147;
            long v155;
            long v157;
            long v163;
            long v167;
            long v168;
            long v174;
            long v178;
            long v183;
            long v185;
            long v190;
            long v194;
            long v196;
            long v202;
            long v205;
            long v207;
            long v210;
            long v215;
            long v221;
            long v224;
            long v232;
            long v234;
            long v240;
            long v242;
            byte v243;
            long v245;
            long v246;
            long v252;
            long v253;
            long v257;
            long v259;
            long v260;
            long v262;
            long v263;
            long v265;
            long v267;
            long v271;
            long v272;
            long v278;
            long v279;
            long v283;
            long v285;
            long v286;
            long v288;
            long v289;
            byte v291;
            long v292;
            long v296;
            byte v300;
            long v304;
            long v305;
            long v311;
            long v312;
            long v316;
            long v318;
            long v319;
            long v321;
            long v323;
            long v325;
            long v328;
            long v332;
            long v334;
            long v339;
            long v340;
            long v345;
            long v347;
            long v350;
            long v352;
            long v358;
            long v360;
            long v362;
            long v365;
            long v369;
            long v371;
            long v376;
            long v377;
            long v378;
            long v382;
            long v384;
            long v387;
            long v389;
            long v390;
            long v396;
            long v399;
            long v400;
            long v406;
            long v407;
            long v411;
            long v413;
            long v414;
            long v416;
            long v419;
            long v421;
            long v428;
            long v434;
            long v443;
            long v445;
            long v453;
            long v454;
            long v457;
            long v461;
            long v463;
            long v468;
            long v469;
            long v470;
            long v474;
            long v476;
            long v479;
            long v481;
            long v482;
            long v488;
            long v490;
            long v497;
            long v501;
            long v504;
            long v508;
            long v510;
            long v513;
            long v515;
            long v521;
            long v524;
            long v529;
            long v535;
            long v539;
            long v542;
            long v546;
            long v548;
            long v551;
            long v553;
            long v559;
            byte v562;
            byte v563;
            long v565;
            byte v612;
            long v616;
            long v617;
            long v623;
            long v627;
            long v630;
            long v633;
            long v635;
            long v640;
            long v645;
            long v648;
            long v650;
            long v656;
            long v658;
            long v662;
            long v668;
            long v669;
            long v674;
            long v675;
            long v676;
            long v678;
            long v679;
            long v682;
            long v683;
            long v685;
            long v689;
            long v691;
            long v693;
            long v695;
            long v697;
            long v698;
            long v704;
            long v708;
            long v711;
            long v713;
            long v718;
            long v723;
            long v726;
            long v728;
            long v734;
            long v736;
            long v741;
            long v747;
            long v748;
            long v753;
            long v763;
            long v765;
            long v768;
            long v770;
            long v772;
            long v779;
            long v780;
            long v781;
            long v783;

        if (((int)(NativeSupport.raw(45721, v779))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v77 = env;
            NativeSupport.raw(a1, v74, 0, MethodHandles.Lookup.class);
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v82 = MethodType.methodType();
            v72.findStatic();
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v72;
            v100[1] = "\u00ea";
            v100[2] = v98;
            v779 = InternalUtil.invokeMethodHandle();
            v779 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v779);
            v779 = sub_46EF4360ED20(a1, 45721, v106);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        if (((int)(NativeSupport.raw(45722, v779))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_90;
        }
        if (lookup == 0) {
            // goto LABEL_90;
        }
        v108 = Object.lookup();
        // goto LABEL_90;
        v167 = env;
        v168 = NativeSupport.raw(a1, 3, Class.class, 0);
        v167 = env;
        NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
        v167 = env;
        NativeSupport.raw(a1, v168, 1, String.class);
        v167 = env;
        NativeSupport.raw(a1, v168, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_90;
        }
        v174 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (hH.class == 0) {
            // goto LABEL_90;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_90;
        }
        v178 = env;
        if (self.findStatic == 0) {
            v109 = NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, aBxes);
        v108.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (Boolean.class == 0) {
            // goto LABEL_90;
        }
        v183 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_197;
        }
        v781 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v167 = env;
        if (Class.class == 0) {
            // goto LABEL_165;
        }
        v185 = NativeSupport.raw(a1, 3, Class.class, 0);
        v167 = env;
        if (Object.class == 0) {
            // goto LABEL_165;
        }
        NativeSupport.raw(a1, v185, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_90;
        }
        v183 = env;
        if (Long.TYPE == 0) {
            // label LABEL_197:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v185[1] = v190;
        v185[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_90;
        }
        v194 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        v167 = env;
        v196 = NativeSupport.raw(a1, 3, Object.class, 0, v185, v174);
        v196[0] = v108;
        v196[1] = "r";
        v196[2] = v194;
        if (InternalUtil.class == 0) {
            // goto LABEL_90;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_90;
        }
        v779 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_90;
        }
        v779 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        v202 = NewGlobalRef(v779);
        v779 = sub_46EF4360ED20(a1, 45722, v202);
        // label LABEL_18:
        v24 = env;
        if (Object.class == 0) {
            v113 = NativeSupport.raw(a1);
            // goto LABEL_96;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = self;
        if (Long.class == 0) {
            // goto LABEL_94;
        }
        if (Long.class == 0) {
            // goto LABEL_94;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_94;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        // label LABEL_94:
        v113 = NativeSupport.exceptionOccurred();
        // label LABEL_96:
        v115 = env;
        if (Pl.class == 0) {
            // goto LABEL_507;
        }
        if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
            // goto LABEL_676;
        }
        // label LABEL_98:
        if (((int)(NativeSupport.raw(45723, v779))) != 0) {
            // label LABEL_99:
            v117 = new Object[3];
            v117[0] = v113;
            v123 = Long.valueOf();
            v117[1] = v123;
            v124 = Long.valueOf();
            v117[2] = v124;
            v128 = InternalUtil.invokeSpread();
            if (v128 == 0) {
                // goto LABEL_168;
            }
            // label LABEL_109:
            Throw(v128);
            return;
        }
        v130 = Object.lookup();
        return;
        v132 = new Class[3];
        v132[0] = MethodHandles.Lookup.class;
        v132[1] = String.class;
        v132[2] = MethodType.class;
        v139 = MethodType.methodType();
        return;
        v130.findStatic();
        return;
        v144 = new Class[3];
        v147 = env;
        NativeSupport.raw(a1, v144, 0, Object.class);
        v144[1] = Long.TYPE;
        v144[2] = Long.TYPE;
        v155 = MethodType.methodType();
        v157 = new Object[3];
        v157[0] = v130;
        v157[1] = "\u00ea";
        v157[2] = v155;
        v779 = InternalUtil.invokeMethodHandle();
        v779 = InternalUtil.spreadOf();
        v163 = NewGlobalRef(v779);
        // label LABEL_138:
        v779 = sub_46EF4360ED20(a1, 45723, v163);
        // goto LABEL_99;
        v36 = v34.method();
        v38 = v36.booleanValue();
        if (v38 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(45724, v779))) == 0) {
            v205 = Object.lookup();
            return;
            v207 = new Class[3];
            v210 = env;
            NativeSupport.raw(a1, v207, 0, MethodHandles.Lookup.class);
            v207[1] = String.class;
            v207[2] = MethodType.class;
            v215 = MethodType.methodType();
            v205.findStatic();
            return;
            v221 = new Class[3];
            v224 = env;
            NativeSupport.raw(a1, v221, 0, Object.class);
            v221[1] = Long.TYPE;
            v221[2] = Long.TYPE;
            v232 = MethodType.methodType();
            v234 = new Object[3];
            v234[0] = v205;
            v234[1] = "r";
            v234[2] = v232;
            v779 = InternalUtil.invokeMethodHandle();
            v779 = InternalUtil.spreadOf();
            v240 = NewGlobalRef(v779);
            v779 = sub_46EF4360ED20(a1, 45724, v240);
        }
        v40 = new Object[3];
        v40[0] = arg0;
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        if (v22 != 0) {
            // label LABEL_43:
            // goto LABEL_684;
            v262 = env;
            if (NullPointerException.class == 0) {
                v110 = NativeSupport.raw(a1);
                v115 = env;
                if (Pl.class == 0) {
                    // goto LABEL_507;
                }
                if ((NativeSupport.raw(a1, v110, Pl.class)) != 0) {
                    // label LABEL_227:
                    if (((int)(NativeSupport.raw(45731, v779))) != 0) {
                        // goto LABEL_228;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_491;
                    }
                    if (lookup == 0) {
                        // goto LABEL_491;
                    }
                    v288 = Object.lookup();
                    // goto LABEL_491;
                    v271 = env;
                    if (Class.class == 0) {
                        // goto LABEL_302;
                    }
                    v325 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v271 = env;
                    // label LABEL_302:
                    v286 = NativeSupport.raw(a1);
                    // goto LABEL_492;
                    NativeSupport.raw(a1, v325, 2, v328);
                    if (methodType == 0) {
                        // goto LABEL_491;
                    }
                    v332 = Object.methodType();
                    // goto LABEL_491;
                    v334 = env;
                    v763 = NativeSupport.raw(a1, aBxes);
                    v781 = v288.findStatic();
                    if (Pl.class == 0) {
                        v676 = NativeSupport.exceptionOccurred();
                        Throw(v676);
                        return;
                    }
                    v339 = env;
                    v340 = NativeSupport.raw(a1, 3, Class.class, 0, v763, v332);
                    v339 = env;
                    NativeSupport.raw(a1, v340, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_301;
                    }
                    v345 = env;
                    if (Long.TYPE == 0) {
                        v358 = NativeSupport.raw(a1);
                        // goto LABEL_589;
                    }
                    v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v340[1] = v347;
                    v340[2] = Long.TYPE;
                    // label LABEL_301:
                    // label LABEL_589:
                    v524 = env;
                    // goto LABEL_442;
                    v339 = env;
                    v352 = NativeSupport.raw(a1, 3, Object.class, 0, v340);
                    v352[0] = v288;
                    v352[1] = "\u00ea";
                    v352[2] = v350;
                    v779 = InternalUtil.invokeMethodHandle();
                    v779 = InternalUtil.spreadOf();
                    v678 = NewGlobalRef(v779);
                    v779 = sub_46EF4360ED20(a1, 45731, v678);
                    // label LABEL_228:
                    v271 = env;
                    v272 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v272[0] = v358;
                    v278 = Long.valueOf();
                    v272[1] = v278;
                    v279 = Long.valueOf();
                    v272[2] = v279;
                    v283 = InternalUtil.invokeSpread();
                    v285 = env;
                    if (NativeSupport.hasException()) {
                        v286 = NativeSupport.raw(a1);
                        // goto LABEL_492;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v283 != 0) {
                            Throw(v283);
                        } else {
                            v565 = env;
                            if (NullPointerException.class == 0) {
                                v286 = NativeSupport.raw(a1);
                                // label LABEL_492:
                                v115 = env;
                                if ((NativeSupport.raw(a1, v286, Pl.class)) == 0) {
                                    // goto LABEL_676;
                                }
                                // goto LABEL_494;
                                // label LABEL_507:
                                NativeSupport.raw(a1);
                                // goto LABEL_676;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_491:
                    v286 = NativeSupport.exceptionOccurred();
                    // goto LABEL_492;
                    // goto LABEL_302;
                    // goto LABEL_301;
                    v358 = NativeSupport.raw(a1);
                    // goto LABEL_589;
                    // goto LABEL_242;
                    // goto LABEL_666;
                    // goto LABEL_242;
                }
                // label LABEL_676:
                Throw(v286);
                return;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_684:
            v52 = env;
            if (self.b == 0) {
                v263 = NativeSupport.raw(a1);
                // label LABEL_225:
                v112 = env;
                if ((NativeSupport.raw(a1, v263, Pl.class)) != 0) {
                    // goto LABEL_227;
                }
                // goto LABEL_676;
                // label LABEL_675:
                NativeSupport.raw(a1);
                // goto LABEL_676;
            }
            v53 = NativeSupport.raw(a1, self, self.b);
            if (v53 == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(45730, v779))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_276;
                }
                if (lookup == 0) {
                    // goto LABEL_276;
                }
                v323 = Object.lookup();
                // goto LABEL_276;
                v55 = env;
                if (Class.class == 0) {
                    // goto LABEL_438;
                }
                v490 = NativeSupport.raw(a1, 3, Class.class, 0);
                v55 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_438;
                }
                NativeSupport.raw(a1, v490, 0, MethodHandles.Lookup.class);
                v55 = env;
                if (String.class == 0) {
                    // goto LABEL_438;
                }
                NativeSupport.raw(a1, v490, 1, String.class);
                v55 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_438;
                }
                NativeSupport.raw(a1, v490, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_276;
                }
                v497 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                if (hH.class == 0) {
                    // goto LABEL_276;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_276;
                }
                v501 = env;
                v770 = NativeSupport.raw(a1, aBxes);
                v780 = v323.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                if (fS.class == 0) {
                    // goto LABEL_276;
                }
                v55 = env;
                if (Class.class == 0) {
                    // goto LABEL_438;
                }
                v504 = NativeSupport.raw(a1, 2, Class.class, 0, v770, v497);
                if (Long.class == 0) {
                    // goto LABEL_276;
                }
                v508 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_486:
                    v70 = NativeSupport.raw(a1);
                    // goto LABEL_439;
                }
                v510 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v504[0] = v510;
                v504[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_276;
                }
                v513 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                v55 = env;
                if (Object.class == 0) {
                    // label LABEL_438:
                    v70 = NativeSupport.raw(a1);
                    // goto LABEL_439;
                }
                v515 = NativeSupport.raw(a1, 3, Object.class, 0, v504);
                v515[0] = v323;
                v515[1] = "\u00fe";
                v515[2] = v513;
                if (InternalUtil.class == 0) {
                    // goto LABEL_276;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_276;
                }
                v779 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_276;
                }
                v779 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_276;
                }
                v521 = NewGlobalRef(v779);
                v779 = sub_46EF4360ED20(a1, 45730, v521);
            }
            v55 = env;
            v56 = NativeSupport.raw(a1, 2, Object.class, 0);
            v62 = Long.valueOf();
            v56[0] = v62;
            v63 = Long.valueOf();
            v56[1] = v63;
            v67 = InternalUtil.invokeSpread();
            v69 = env;
            if (NativeSupport.hasException()) {
                v70 = NativeSupport.raw(a1);
                // goto LABEL_439;
            }
            v563 = NativeSupport.raw(a1);
            v508 = env;
            if (v563 != 0) {
                // goto LABEL_486;
            }
            if ((NativeSupport.raw(a1, v50, v67)) == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(45732, v779))) != 0) {
                // goto LABEL_651;
            }
            if (Object.class == 0) {
                // goto LABEL_242;
            }
            if (lookup == 0) {
                // goto LABEL_242;
            }
            v695 = Object.lookup();
            // goto LABEL_242;
            v697 = env;
            v698 = NativeSupport.raw(a1, 3, Class.class, 0);
            v697 = env;
            NativeSupport.raw(a1, v698, 0, MethodHandles.Lookup.class);
            v697 = env;
            NativeSupport.raw(a1, v698, 1, String.class);
            v697 = env;
            NativeSupport.raw(a1, v698, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_242;
            }
            v704 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            // goto LABEL_242;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_242;
            }
            v334 = env;
            if (self.findStatic == 0) {
                // label LABEL_666:
                v289 = NativeSupport.raw(a1);
                // goto LABEL_243;
            }
            NativeSupport.raw(a1, aBxes);
            v780 = v695.findStatic();
            // label LABEL_242:
            v289 = NativeSupport.exceptionOccurred();
            // goto LABEL_243;
            v711 = env;
            if (TYPE == 0) {
                // goto LABEL_679;
            }
            NativeSupport.raw(a1, v708, TYPE);
            v697 = env;
            if (Class.class == 0) {
                // goto LABEL_680;
            }
            v713 = NativeSupport.raw(a1, 4, Class.class, 0);
            v697 = env;
            if (Object.class == 0) {
                // goto LABEL_680;
            }
            NativeSupport.raw(a1, v713, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_242;
            }
            v711 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_679;
            }
            v718 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v713[1] = v718;
            if (Long.class == 0) {
                // goto LABEL_242;
            }
            v711 = env;
            if (Long.TYPE == 0) {
                // label LABEL_679:
                v289 = NativeSupport.raw(a1);
                // goto LABEL_243;
            }
            v723 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v713[2] = v723;
            v713[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_242;
            }
            v726 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            v697 = env;
            v728 = NativeSupport.raw(a1, 3, Object.class, 0, v713, v704);
            v728[0] = v695;
            v728[1] = "r";
            v728[2] = v726;
            if (InternalUtil.class == 0) {
                // goto LABEL_242;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_242;
            }
            v779 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_242;
            }
            v779 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_242;
            }
            v734 = NewGlobalRef(v779);
            v779 = sub_46EF4360ED20(a1, 45732, v734);
            // label LABEL_651:
            v697 = env;
            v736 = NativeSupport.raw(a1, 4, Object.class, 0, v56);
            v736[0] = arg0;
            v741 = Boolean.valueOf();
            v736[1] = v741;
            v747 = Long.valueOf();
            v736[2] = v747;
            v748 = Long.valueOf();
            v736[3] = v748;
            InternalUtil.invokeSpread();
            v753 = env;
            if (NativeSupport.hasException()) {
                v289 = NativeSupport.raw(a1);
                // goto LABEL_243;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // goto LABEL_242;
            // label LABEL_680:
            v289 = NativeSupport.raw(a1);
            // label LABEL_243:
            v112 = env;
            v291 = NativeSupport.raw(a1, v289, Pl.class);
            // goto LABEL_443;
            // goto LABEL_675;
            // label LABEL_276:
            v70 = NativeSupport.exceptionOccurred();
            // goto LABEL_439;
            // goto LABEL_438;
            v263 = NativeSupport.exceptionOccurred();
            // goto LABEL_225;
        }
        if (self == 0) {
            v265 = env;
            if (NullPointerException.class == 0) {
                v110 = NativeSupport.raw(a1);
                v267 = env;
                if (Pl.class == 0) {
                    // goto LABEL_268;
                }
                if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                    if ((v110 instanceof Pl) == 0) {
                        // goto LABEL_676;
                    }
                    // goto LABEL_338;
                }
                // goto LABEL_256;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_220:
                v110 = NativeSupport.exceptionOccurred();
                v267 = env;
                if (Pl.class == 0) {
                    // goto LABEL_268;
                }
                if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                    if ((v110 instanceof Pl) == 0) {
                        // goto LABEL_676;
                    }
                    // goto LABEL_338;
                }
                // goto LABEL_256;
            }
        }
        if (hH.class != 0) {
            v242 = env;
            v243 = NativeSupport.raw(a1, self, self.S);
            if (v243 == 0) {
                // goto LABEL_43;
            }
            if (((int)(NativeSupport.raw(45726, v779))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_308;
                }
                if (lookup == 0) {
                    // goto LABEL_308;
                }
                v360 = Object.lookup();
                // goto LABEL_308;
                v245 = env;
                if (Class.class == 0) {
                    // goto LABEL_469;
                }
                v529 = NativeSupport.raw(a1, 3, Class.class, 0);
                v245 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, v529, 0, MethodHandles.Lookup.class);
                v245 = env;
                if (String.class == 0) {
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, v529, 1, String.class);
                v245 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, v529, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_308;
                }
                v535 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                if (hH.class == 0) {
                    // goto LABEL_308;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_308;
                }
                v539 = env;
                if (self.findStatic == 0) {
                    v260 = NativeSupport.raw(a1);
                    // goto LABEL_470;
                }
                v772 = NativeSupport.raw(a1, aBxes);
                v781 = v360.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                if (fS.class == 0) {
                    // goto LABEL_308;
                }
                v245 = env;
                if (Class.class == 0) {
                    // goto LABEL_469;
                }
                v542 = NativeSupport.raw(a1, 2, Class.class, 0, v772, v535);
                if (Long.class == 0) {
                    // goto LABEL_308;
                }
                v546 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_613:
                    v260 = NativeSupport.raw(a1);
                    // label LABEL_470:
                    v267 = env;
                    if ((NativeSupport.raw(a1, v260, Pl.class)) == 0) {
                        v562 = v260 instanceof Pl;
                        // label LABEL_473:
                        if (v562 == 0) {
                            // goto LABEL_676;
                        }
                        // goto LABEL_356;
                    }
                    // label LABEL_338:
                    if (((int)(NativeSupport.raw(45727, v779))) != 0) {
                        // goto LABEL_339;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_353;
                    }
                    if (lookup == 0) {
                        // goto LABEL_353;
                    }
                    v416 = Object.lookup();
                    // goto LABEL_353;
                    v453 = env;
                    if (Class.class == 0) {
                        // goto LABEL_413;
                    }
                    v454 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v453 = env;
                    // label LABEL_413:
                    v414 = NativeSupport.raw(a1);
                    // goto LABEL_354;
                    NativeSupport.raw(a1, v454, 2, v457);
                    if (methodType == 0) {
                        // goto LABEL_353;
                    }
                    v461 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_353;
                    }
                    // goto LABEL_353;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_353;
                    }
                    v463 = env;
                    if (self.findStatic == 0) {
                        v414 = NativeSupport.raw(a1);
                        // goto LABEL_354;
                    }
                    v768 = NativeSupport.raw(a1, aBxes);
                    v781 = v416.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_353;
                    }
                    v468 = env;
                    NativeSupport.raw(a1, v469, 0, v470);
                    if (Long.class != 0) {
                        v474 = env;
                        v476 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v469[1] = v476;
                        v469[2] = Long.TYPE;
                        v479 = Object.methodType();
                        v481 = env;
                        if (Object.class == 0) {
                            v488 = NativeSupport.raw(a1);
                            // goto LABEL_605;
                        }
                        v482 = NativeSupport.raw(a1, 3, Object.class, 0, v469);
                        v482[0] = v416;
                        v482[1] = "\u00ea";
                        v482[2] = v479;
                        v779 = InternalUtil.invokeMethodHandle();
                        v779 = InternalUtil.spreadOf();
                        v689 = NewGlobalRef(v779);
                        v779 = sub_46EF4360ED20(a1, 45727, v689);
                        // label LABEL_339:
                        v399 = env;
                        if (Object.class == 0) {
                            v110 = NativeSupport.raw(a1);
                            v115 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_507;
                            }
                            if ((NativeSupport.raw(a1, v110, Pl.class)) == 0) {
                                // goto LABEL_676;
                            }
                            // goto LABEL_356;
                        }
                        v400 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v400[0] = v110;
                        v406 = Long.valueOf();
                        v400[1] = v406;
                        v407 = Long.valueOf();
                        v400[2] = v407;
                        v411 = InternalUtil.invokeSpread();
                        v413 = env;
                        if (NativeSupport.hasException()) {
                            v414 = NativeSupport.raw(a1);
                            // label LABEL_354:
                            v115 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_507;
                            }
                            if ((NativeSupport.raw(a1, v414, Pl.class)) == 0) {
                                // goto LABEL_676;
                            }
                            // goto LABEL_356;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v411 != 0) {
                                Throw(v411);
                            } else {
                                v693 = env;
                                if (NullPointerException.class == 0) {
                                    v414 = NativeSupport.raw(a1);
                                    // goto LABEL_354;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_353:
                        v414 = NativeSupport.exceptionOccurred();
                        // goto LABEL_354;
                        v488 = NativeSupport.exceptionOccurred();
                        // label LABEL_605:
                        v685 = env;
                        // label LABEL_606:
                        if ((NativeSupport.raw(a1, v488, Pl.class)) == 0) {
                            // goto LABEL_676;
                        }
                        // label LABEL_356:
                        if (((int)(NativeSupport.raw(45729, v779))) != 0) {
                            // goto LABEL_99;
                        }
                        v419 = Object.lookup();
                        return;
                        v421 = new Class[3];
                        v421[0] = MethodHandles.Lookup.class;
                        v421[1] = String.class;
                        v421[2] = MethodType.class;
                        v428 = MethodType.methodType();
                        return;
                        v780 = v419.findStatic();
                        return;
                        v434 = new Class[3];
                        v434[0] = Object.class;
                        v434[1] = Long.TYPE;
                        v434[2] = Long.TYPE;
                        v443 = MethodType.methodType();
                        v445 = new Object[3];
                        v445[0] = v419;
                        v445[1] = "\u00ea";
                        v445[2] = v443;
                        v779 = InternalUtil.invokeMethodHandle();
                        v779 = InternalUtil.spreadOf();
                        v163 = NewGlobalRef(v779);
                        // goto LABEL_138;
                        v683 = NativeSupport.raw(a1);
                    } else {
                        v683 = NativeSupport.exceptionOccurred();
                    }
                    v685 = env;
                    // goto LABEL_606;
                    // label LABEL_599:
                    v128 = NativeSupport.exceptionOccurred();
                    // goto LABEL_109;
                    // label LABEL_268:
                    NativeSupport.raw(a1);
                    // goto LABEL_676;
                }
                v548 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v542[0] = v548;
                v542[1] = Long.TYPE;
                // label LABEL_308:
                v260 = NativeSupport.exceptionOccurred();
                // goto LABEL_470;
                v245 = env;
                if (Object.class == 0) {
                    // label LABEL_469:
                    v260 = NativeSupport.raw(a1);
                    // goto LABEL_470;
                }
                v553 = NativeSupport.raw(a1, 3, Object.class, 0, v542);
                v553[0] = v360;
                v553[1] = "\u00fe";
                v553[2] = v551;
                if (InternalUtil.class == 0) {
                    // goto LABEL_308;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_308;
                }
                v779 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_308;
                }
                v779 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                v559 = NewGlobalRef(v779);
                v779 = sub_46EF4360ED20(a1, 45726, v559);
            }
            v245 = env;
            v246 = NativeSupport.raw(a1, 2, Object.class, 0);
            v252 = Long.valueOf();
            v246[0] = v252;
            v253 = Long.valueOf();
            v246[1] = v253;
            v257 = InternalUtil.invokeSpread();
            v259 = env;
            if (NativeSupport.hasException()) {
                v260 = NativeSupport.raw(a1);
                // goto LABEL_470;
            }
            v612 = NativeSupport.raw(a1);
            v546 = env;
            if (v612 == 0) {
                if ((NativeSupport.raw(a1, v50, v257)) == 0) {
                    // goto LABEL_43;
                }
                if (((int)(NativeSupport.raw(45728, v779))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_672;
                    }
                    if (lookup == 0) {
                        // goto LABEL_672;
                    }
                    v780 = Object.lookup();
                    // goto LABEL_672;
                    v616 = env;
                    if (Class.class == 0) {
                        // goto LABEL_670;
                    }
                    v617 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v616 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_670;
                    }
                    NativeSupport.raw(a1, v617, 0, MethodHandles.Lookup.class);
                    v616 = env;
                    if (String.class == 0) {
                        // goto LABEL_670;
                    }
                    NativeSupport.raw(a1, v617, 1, String.class);
                    v616 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_670;
                    }
                    NativeSupport.raw(a1, v617, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_672;
                    }
                    v623 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_672;
                    }
                    if (hH.class == 0) {
                        // goto LABEL_672;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_672;
                    }
                    v627 = env;
                    if (self.findStatic == 0) {
                        v675 = NativeSupport.raw(a1);
                        // goto LABEL_673;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v780 = v780.findStatic();
                    // label LABEL_672:
                    v675 = NativeSupport.exceptionOccurred();
                    // goto LABEL_673;
                    v633 = env;
                    if (TYPE == 0) {
                        // goto LABEL_669;
                    }
                    v783 = NativeSupport.raw(a1, v630, TYPE);
                    v616 = env;
                    if (Class.class == 0) {
                        // goto LABEL_670;
                    }
                    v635 = NativeSupport.raw(a1, 4, Class.class, 0);
                    v616 = env;
                    if (Object.class == 0) {
                        // goto LABEL_670;
                    }
                    NativeSupport.raw(a1, v635, 0, Object.class);
                    if (Boolean.class == 0) {
                        // goto LABEL_672;
                    }
                    v633 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_669;
                    }
                    v640 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v635[1] = v640;
                    if (Long.class == 0) {
                        // goto LABEL_672;
                    }
                    v633 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_669:
                        v675 = NativeSupport.raw(a1);
                        // goto LABEL_673;
                    }
                    v645 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v635[2] = v645;
                    v635[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_672;
                    }
                    v648 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_672;
                    }
                    v616 = env;
                    if (Object.class == 0) {
                        // label LABEL_670:
                        v675 = NativeSupport.raw(a1);
                        // goto LABEL_673;
                    }
                    v650 = NativeSupport.raw(a1, 3, Object.class, 0, v635, v623);
                    v650[0] = v780;
                    v650[1] = "r";
                    v650[2] = v648;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_672;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_672;
                    }
                    v779 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_672;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_672;
                    }
                    v779 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_672;
                    }
                    v656 = NewGlobalRef(v779);
                    v779 = sub_46EF4360ED20(a1, 45728, v656);
                }
                v616 = env;
                v658 = NativeSupport.raw(a1, 4, Object.class, 0, v246);
                v658[0] = arg0;
                v662 = Boolean.valueOf();
                v658[1] = v662;
                v668 = Long.valueOf();
                v658[2] = v668;
                v669 = Long.valueOf();
                v658[3] = v669;
                InternalUtil.invokeSpread();
                v674 = env;
                if (NativeSupport.hasException()) {
                    v675 = NativeSupport.raw(a1);
                    // label LABEL_673:
                    v112 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_675;
                    }
                    v562 = NativeSupport.raw(a1, v675, Pl.class);
                    // goto LABEL_473;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    // goto LABEL_43;
                }
                // goto LABEL_672;
                // goto LABEL_670;
            }
            // goto LABEL_613;
            // goto LABEL_308;
            // goto LABEL_469;
            // goto LABEL_220;
            v292 = NativeSupport.raw(a1);
        } else {
            v292 = NativeSupport.exceptionOccurred();
        }
        v267 = env;
        if (Pl.class == 0) {
            // goto LABEL_268;
        }
        if ((NativeSupport.raw(a1, v292, Pl.class)) == 0) {
            v296 = env;
            // label LABEL_253:
            v300 = NativeSupport.raw(a1, v292, Pl.class);
            // label LABEL_337:
            if (v300 == 0) {
                // goto LABEL_676;
            }
            // goto LABEL_338;
        }
        // label LABEL_256:
        if (((int)(NativeSupport.raw(45725, v779))) != 0) {
            // goto LABEL_257;
        }
        if (Object.class == 0) {
            // goto LABEL_272;
        }
        if (lookup == 0) {
            // goto LABEL_272;
        }
        v321 = Object.lookup();
        // goto LABEL_272;
        v304 = env;
        if (Class.class == 0) {
            // goto LABEL_334;
        }
        v362 = NativeSupport.raw(a1, 3, Class.class, 0);
        v304 = env;
        // label LABEL_334:
        v319 = NativeSupport.raw(a1);
        // goto LABEL_335;
        NativeSupport.raw(a1, v362, 2, v365);
        if (methodType == 0) {
            // goto LABEL_272;
        }
        v369 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_272;
        }
        // goto LABEL_272;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_272;
        }
        v371 = env;
        if (self.findStatic == 0) {
            v319 = NativeSupport.raw(a1);
            // goto LABEL_335;
        }
        v765 = NativeSupport.raw(a1, aBxes);
        v781 = v321.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_272;
        }
        if (Pl.class == 0) {
            // goto LABEL_599;
        }
        v376 = env;
        NativeSupport.raw(a1, v377, 0, v378);
        if (Long.class != 0) {
            v382 = env;
            v384 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v377[1] = v384;
            v377[2] = Long.TYPE;
            v387 = Object.methodType();
            v389 = env;
            if (Object.class == 0) {
                v396 = NativeSupport.raw(a1);
                // goto LABEL_596;
            }
            v390 = NativeSupport.raw(a1, 3, Object.class, 0, v377);
            v390[0] = v321;
            v390[1] = "\u00ea";
            v390[2] = v387;
            v779 = InternalUtil.invokeMethodHandle();
            v779 = InternalUtil.spreadOf();
            v682 = NewGlobalRef(v779);
            v779 = sub_46EF4360ED20(a1, 45725, v682);
            // label LABEL_257:
            v304 = env;
            v305 = NativeSupport.raw(a1, 3, Object.class, 0, v40);
            v305[0] = v292;
            v311 = Long.valueOf();
            v305[1] = v311;
            v312 = Long.valueOf();
            v305[2] = v312;
            v316 = InternalUtil.invokeSpread();
            v318 = env;
            if (NativeSupport.hasException()) {
                v319 = NativeSupport.raw(a1);
                // label LABEL_335:
                v115 = env;
                if (Pl.class == 0) {
                    // goto LABEL_507;
                }
                v300 = NativeSupport.raw(a1, v319, Pl.class);
                // goto LABEL_337;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v316 != 0) {
                    Throw(v316);
                } else {
                    v691 = env;
                    if (NullPointerException.class == 0) {
                        v319 = NativeSupport.raw(a1);
                        // goto LABEL_335;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_272:
            v319 = NativeSupport.exceptionOccurred();
            // goto LABEL_335;
            // goto LABEL_334;
            v396 = NativeSupport.exceptionOccurred();
            // label LABEL_596:
            v296 = env;
            // goto LABEL_597;
            v679 = NativeSupport.raw(a1);
        } else {
            v679 = NativeSupport.exceptionOccurred();
        }
        v296 = env;
        // label LABEL_597:
        // goto LABEL_253;
        // goto LABEL_90;
        // goto LABEL_94;
        // label LABEL_90:
        v109 = NativeSupport.exceptionOccurred();
        // label LABEL_91:
        v112 = env;
        if (Pl.class == 0) {
            // goto LABEL_675;
        }
        if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
            // goto LABEL_676;
        }
        // goto LABEL_98;
        // label LABEL_165:
        v109 = NativeSupport.raw(a1);
        // goto LABEL_91;
    }

    // native EA: 0x46ef3a06d470  ((J)V)
    // lift confidence: low
    private void lambda$submitMovementTap$1(long arg0) {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v29;
            long v33;
            long v37;
            int v39;
            long v42;
            long v47;
            long v48;
            long v52;
            long v54;
            long v59;
            long v60;
            long v65;
            long v71;
            long v81;
            long v91;
            long v93;
            long v97;
            long v101;
            long v106;
            long v107;
            long v112;
            long v118;
            long v124;
            long v132;
            long v134;
            long v138;
            long v140;
            long v145;
            long v146;
            long v150;
            long v152;
            long v158;
            long v163;
            long v171;
            long v173;
            long v177;
            long v179;
            long v184;
            long v185;
            long v189;
            long v191;
            long v197;
            long v205;
            long v215;
            long v217;
            long v221;
            long v225;
            long v231;
            long v232;
            long v237;
            long v239;
            long v242;
            long v247;
            long v255;
            long v262;
            long v264;
            long v270;
            long v273;
            long v275;
            long v281;
            long v290;
            long v298;
            long v300;
            long v306;
            long v309;
            long v311;
            long v318;
            long v323;
            long v329;
            long v332;
            long v334;
            long v340;
            long v343;
            long v346;
            long v351;
            long v355;
            long v362;
            long v364;
            long v368;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;

        if (((int)(NativeSupport.raw(45734, v388))) == 0) {
            v237 = Object.lookup();
            return;
            v239 = new Class[3];
            v242 = env;
            NativeSupport.raw(a1, v239, 0, MethodHandles.Lookup.class);
            v239[1] = String.class;
            v239[2] = MethodType.class;
            v247 = MethodType.methodType();
            v390 = v237.findStatic();
            v255 = new Class[2];
            v255[0] = Integer.TYPE;
            v255[1] = Long.TYPE;
            v262 = MethodType.methodType();
            v264 = new Object[3];
            v264[0] = v237;
            v264[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v264[2] = v262;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v270 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 45734, v270);
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.S = v22;
        if (((int)(NativeSupport.raw(45735, v388))) == 0) {
            v273 = Object.lookup();
            return;
            v275 = new Class[3];
            v275[0] = MethodHandles.Lookup.class;
            v275[1] = String.class;
            v275[2] = MethodType.class;
            v281 = MethodType.methodType();
            return;
            v273.findStatic();
            v290 = new Class[2];
            v290[0] = Integer.TYPE;
            v290[1] = Long.TYPE;
            v298 = MethodType.methodType();
            v300 = new Object[3];
            v300[0] = v273;
            v300[1] = "pK\u7572nc\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u696c\u7473\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f6c\u6461\u6f43\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6824\u7265\u4365\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6f72\u6174\u6574\u6f43\u6d6d\u6e61\u24640\u616c\u626d\u6164\u6d24\u7269\u6f72\u4372\u6d6f\u616d\u646e\u3024\u6c00\u6d61\u6462\u2461\u6e75\u6f6c\u6461\u6f43\u6d6d\u6e61\u24640v\ubdc3\uc300\u00aa\u616c\u626d\u6164\u6c24\u616f\u4364\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u7573\u6767\u7365\u6974\u6e6f\u24730\u6574\u7473\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24641\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3224\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24643\u616c\u626d\u6164\u6324\u6d6f\u616d\u646e\u3424\u6c00\u6d61\u6462\u2461\u6f63\u6d6d\u6e61\u24645P\u6567tn\u3664\u583b\u3b45\u4664\u64006\u4558\u6400F\u85c3\u6c00\u6d61\u6462\u2461\u6873\u776f\u3024\u4c00N\u7061\u6c70\u4179\u4973\u746e";
            v300[2] = v298;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v306 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 45735, v306);
        }
        v25 = new Object[2];
        v29 = Integer.valueOf();
        v25[0] = v29;
        v33 = Long.valueOf();
        v25[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        self.b = v39;
        if (((int)(NativeSupport.raw(45736, v388))) == 0) {
            v309 = Object.lookup();
            return;
            v311 = new Class[3];
            v311[0] = MethodHandles.Lookup.class;
            v311[1] = String.class;
            v311[2] = MethodType.class;
            v318 = MethodType.methodType();
            return;
            v389 = v309.findStatic();
            return;
            v323 = new Class[2];
            v329 = GetStaticObjectField(Long.class);
            v323[0] = v329;
            v323[1] = Long.TYPE;
            v332 = MethodType.methodType();
            v334 = new Object[3];
            v334[0] = v309;
            v334[1] = "\u00ea";
            v334[2] = v332;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v340 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 45736, v340);
        }
        v42 = new Object[2];
        v47 = Long.valueOf();
        v42[0] = v47;
        v48 = Long.valueOf();
        v42[1] = v48;
        v52 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45737, v388))) == 0) {
            v389 = Object.lookup();
            return;
            v343 = new Class[3];
            v346 = env;
            NativeSupport.raw(a1, v343, 0, MethodHandles.Lookup.class);
            v343[1] = String.class;
            v343[2] = MethodType.class;
            v351 = MethodType.methodType();
            v389 = v389.findStatic();
            v355 = new Class[2];
            v355[0] = Long.TYPE;
            v355[1] = Long.TYPE;
            v362 = MethodType.methodType();
            v364 = new Object[3];
            v364[0] = v389;
            v364[1] = "\u00fe";
            v364[2] = v362;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v368 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 45737, v368);
        }
        v54 = new Object[2];
        v59 = Long.valueOf();
        v54[0] = v59;
        v60 = Long.valueOf();
        v54[1] = v60;
        v391 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45738, v388))) == 0) {
            v390 = Object.lookup();
            return;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v71 = MethodType.methodType();
            v390 = v390.findStatic();
            v81 = new Class[5];
            v81[0] = Object.class;
            v81[1] = Object.class;
            v81[2] = Object.class;
            v81[3] = Long.TYPE;
            v81[4] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v390;
            v93[1] = "r";
            v93[2] = v91;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 45738, v97);
        }
        v101 = new Object[5];
        v101[0] = v52;
        v101[1] = self;
        v101[2] = v391;
        v106 = Long.valueOf();
        v101[3] = v106;
        v107 = Long.valueOf();
        v101[4] = v107;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45739, v388))) == 0) {
            v391 = Object.lookup();
            return;
            v112 = new Class[3];
            v112[0] = MethodHandles.Lookup.class;
            v112[1] = String.class;
            v112[2] = MethodType.class;
            v118 = MethodType.methodType();
            return;
            v391 = v391.findStatic();
            return;
            v124 = new Class[2];
            v124[0] = Long.TYPE;
            v124[1] = Long.TYPE;
            v132 = MethodType.methodType();
            v134 = new Object[3];
            v134[0] = v391;
            v134[1] = "\u00ea";
            v134[2] = v132;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v138 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 45739, v138);
        }
        v140 = new Object[2];
        v145 = Long.valueOf();
        v140[0] = v145;
        v146 = Long.valueOf();
        v140[1] = v146;
        v391 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45740, v388))) == 0) {
            v150 = Object.lookup();
            return;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v158 = MethodType.methodType();
            return;
            v390 = v150.findStatic();
            return;
            v163 = new Class[2];
            v163[0] = Long.TYPE;
            v163[1] = Long.TYPE;
            v171 = MethodType.methodType();
            v173 = new Object[3];
            v173[0] = v150;
            v173[1] = "\u00fe";
            v173[2] = v171;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v177 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 45740, v177);
        }
        v179 = new Object[2];
        v184 = Long.valueOf();
        v179[0] = v184;
        v185 = Long.valueOf();
        v179[1] = v185;
        v390 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45741, v388))) == 0) {
            v189 = Object.lookup();
            return;
            v191 = new Class[3];
            v191[0] = MethodHandles.Lookup.class;
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v197 = MethodType.methodType();
            return;
            v392 = v189.findStatic();
            v205 = new Class[5];
            v205[0] = Object.class;
            v205[1] = Object.class;
            v205[2] = Object.class;
            v205[3] = Long.TYPE;
            v205[4] = Long.TYPE;
            v215 = MethodType.methodType();
            v217 = new Object[3];
            v217[0] = v189;
            v217[1] = "r";
            v217[2] = v215;
            v388 = InternalUtil.invokeMethodHandle();
            v388 = InternalUtil.spreadOf();
            v221 = NewGlobalRef(v388);
            v388 = sub_46EF4360ED20(a1, 45741, v221);
        }
        v225 = new Object[5];
        v225[0] = v391;
        v225[1] = self;
        v225[2] = v390;
        v231 = Long.valueOf();
        v225[3] = v231;
        v232 = Long.valueOf();
        v225[4] = v232;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a071ae0  ((ZJ)V)
    // lift confidence: low
    private void lambda$submitMovementTap$0(boolean arg0, long arg1) {
            long v12;
            long v17;
            long v18;
            long v19;
            long v23;
            int v25;
            long v27;
            long v28;
            long v30;
            long v32;
            long v35;
            long v40;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v66;
            long v68;
            long v69;
            long v75;
            long v76;
            long v80;
            long v82;
            long v83;
            long v85;
            long v86;
            long v88;
            long v91;
            long v92;
            long v94;
            long v97;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v112;
            long v113;
            byte v117;
            long v119;
            long v123;
            long v137;
            long v143;
            long v146;
            long v150;
            long v152;
            long v157;
            long v158;
            long v163;
            long v165;
            long v169;
            long v170;
            long v173;
            long v179;
            long v180;
            long v184;
            long v186;
            long v188;
            long v195;
            long v200;
            long v203;
            long v211;
            long v213;
            long v219;
            long v221;
            long v223;
            long v229;
            long v231;
            long v234;
            long v238;
            long v241;
            long v244;
            long v246;
            long v252;
            long v284;
            long v286;
            long v287;
            long v293;
            long v294;
            long v298;
            long v300;
            long v302;
            long v307;
            long v309;
            long v315;
            long v327;
            long v333;
            long v335;
            long v338;
            long v342;
            long v345;
            long v348;
            long v350;
            long v356;
            long v358;
            long v364;
            long v365;
            long v372;
            long v378;
            long v388;
            long v394;
            long v400;
            long v403;
            long v405;
            long v411;
            long v414;
            long v419;
            long v426;
            long v427;
            long v433;
            long v439;
            long v440;
            long v446;
            long v451;
            long v452;
            long v456;
            long v458;
            long v463;
            long v464;
            long v468;
            long v471;
            long v477;
            long v484;
            long v487;
            long v501;
            long v503;
            long v507;
            long v509;
            long v513;
            long v518;
            long v519;
            long v524;
            long v525;
            long v528;
            long v535;
            long v537;
            long v541;
            long v542;
            long v546;
            long v548;
            long v551;
            long v553;
            long v559;
            long v612;
            long v614;
            long v621;
            long v625;
            long v631;
            long v634;
            long v636;
            long v642;
            long v644;
            long v646;
            long v649;
            long v654;
            long v657;
            long v665;
            long v667;
            long v671;
            long v673;
            long v675;
            long v681;
            long v687;
            long v692;
            long v695;
            long v697;
            long v703;
            long v709;
            long v713;
            long v717;
            long v723;
            long v729;
            long v735;
            long v736;
            long v738;
            long v741;

        if (((int)(NativeSupport.raw(45742, v735))) == 0) {
            v30 = Object.lookup();
            return;
            v32 = new Class[3];
            v35 = env;
            NativeSupport.raw(a1, v32, 0, MethodHandles.Lookup.class);
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v40 = MethodType.methodType();
            v30.findStatic();
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v30;
            v58[1] = "\u00ea";
            v58[2] = v56;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 45742, v64);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = arg1 ^ hH.a;
        v19 = Long.valueOf();
        v12[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = v23.intValue();
        if (v25 != 0) {
            // goto LABEL_19;
            v85 = env;
            if (NullPointerException.class == 0) {
                v86 = NativeSupport.raw(a1);
                // goto LABEL_80;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_19:
            v28 = env;
            LOBYTE(v27) = 1;
            NativeSupport.raw(a1, self, self.S, v27);
            LOBYTE(v23) = arg0 == 0;
            // goto LABEL_51;
            // goto LABEL_70;
            v86 = NativeSupport.raw(a1);
            // label LABEL_80:
            v94 = env;
            if (Pl.class == 0) {
                // goto LABEL_619;
            }
            if ((NativeSupport.raw(a1, v86, Pl.class)) == 0) {
                v113 = env;
                // label LABEL_95:
                v117 = NativeSupport.raw(a1, v86, Pl.class);
                // label LABEL_142:
                if (v117 == 0) {
                    // label LABEL_620:
                    Throw(v86);
                    return;
                }
                if (((int)(NativeSupport.raw(45744, v735))) == 0) {
                    v186 = Object.lookup();
                    return;
                    v188 = new Class[3];
                    v188[0] = MethodHandles.Lookup.class;
                    v188[1] = String.class;
                    v188[2] = MethodType.class;
                    v195 = MethodType.methodType();
                    return;
                    v186.findStatic();
                    return;
                    v200 = new Class[3];
                    v203 = env;
                    NativeSupport.raw(a1, v200, 0, Object.class);
                    v200[1] = Long.TYPE;
                    v200[2] = Long.TYPE;
                    v211 = MethodType.methodType();
                    v213 = new Object[3];
                    v213[0] = v186;
                    v213[1] = "\u00ea";
                    v213[2] = v211;
                    v735 = InternalUtil.invokeMethodHandle();
                    v735 = InternalUtil.spreadOf();
                    v219 = NewGlobalRef(v735);
                    v735 = sub_46EF4360ED20(a1, 45744, v219);
                }
                v173 = new Object[3];
                v173[0] = v86;
                v179 = Long.valueOf();
                v173[1] = v179;
                v180 = Long.valueOf();
                v173[2] = v180;
                v184 = InternalUtil.invokeSpread();
                if (v184 == 0) {
                    // goto LABEL_237;
                }
                // label LABEL_154:
                Throw(v184);
                return;
            }
            if (((int)(NativeSupport.raw(45743, v735))) != 0) {
                // goto LABEL_83;
            }
            if (Object.class == 0) {
                // goto LABEL_99;
            }
            if (lookup == 0) {
                // goto LABEL_99;
            }
            v119 = Object.lookup();
            // goto LABEL_99;
            v97 = env;
            if (Class.class == 0) {
                // goto LABEL_139;
            }
            v143 = NativeSupport.raw(a1, 3, Class.class, 0);
            v97 = env;
            // label LABEL_139:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_140;
            NativeSupport.raw(a1, v143, 2, v146);
            if (methodType == 0) {
                // goto LABEL_99;
            }
            v150 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            // goto LABEL_99;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_99;
            }
            v152 = env;
            if (self.findStatic == 0) {
                v112 = NativeSupport.raw(a1);
                // goto LABEL_140;
            }
            v709 = NativeSupport.raw(a1, aBxes);
            v119.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_99;
            }
            if (Pl.class == 0) {
                v184 = NativeSupport.exceptionOccurred();
                // goto LABEL_154;
            }
            v157 = env;
            v158 = NativeSupport.raw(a1, 3, Class.class, 0, v709, v150);
            v157 = env;
            NativeSupport.raw(a1, v158, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_138;
            }
            v163 = env;
            if (Long.TYPE == 0) {
                v170 = NativeSupport.raw(a1);
                // goto LABEL_277;
            }
            v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v158[1] = v165;
            v158[2] = Long.TYPE;
            // label LABEL_138:
            // label LABEL_277:
            v113 = env;
            // goto LABEL_95;
            v157 = env;
            v309 = NativeSupport.raw(a1, 3, Object.class, 0, v158);
            v309[0] = v119;
            v309[1] = "\u00ea";
            v309[2] = v169;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v315 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 45743, v315);
            // label LABEL_83:
            v97 = env;
            v98 = NativeSupport.raw(a1, 3, Object.class, 0);
            v98[0] = v170;
            v104 = Long.valueOf();
            v98[1] = v104;
            v105 = Long.valueOf();
            v98[2] = v105;
            v109 = InternalUtil.invokeSpread();
            v111 = env;
            if (NativeSupport.hasException()) {
                v112 = NativeSupport.raw(a1);
                // label LABEL_140:
                v91 = env;
                if (Pl.class == 0) {
                    // label LABEL_458:
                    NativeSupport.raw(a1);
                    // goto LABEL_620;
                }
                v117 = NativeSupport.raw(a1, v112, Pl.class);
                // goto LABEL_142;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v109 != 0) {
                    Throw(v109);
                } else {
                    v284 = env;
                    if (NullPointerException.class == 0) {
                        v112 = NativeSupport.raw(a1);
                        // goto LABEL_140;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_99:
            v112 = NativeSupport.exceptionOccurred();
            // goto LABEL_140;
            // goto LABEL_139;
            // goto LABEL_138;
            v170 = NativeSupport.raw(a1);
            // goto LABEL_277;
            // label LABEL_70:
            v86 = NativeSupport.exceptionOccurred();
            // goto LABEL_80;
        }
        LOBYTE(v23) = 1;
        // label LABEL_51:
        if (Pl.class == 0) {
            v88 = env;
            if (NullPointerException.class == 0) {
                v92 = NativeSupport.raw(a1);
                // goto LABEL_102;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
        }
        v66 = env;
        if (self.b == 0) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_102;
        }
        NativeSupport.raw(a1, Pl.class, self.b, (int)v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (v18 > 0) {
            if (((int)(NativeSupport.raw(45745, v735))) != 0) {
                // goto LABEL_57;
            }
            // label LABEL_73:
            v83 = NativeSupport.exceptionOccurred();
            // goto LABEL_74;
            v68 = env;
            v223 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            NativeSupport.raw(a1, v223, 0, MethodHandles.Lookup.class);
            v68 = env;
            NativeSupport.raw(a1, v223, 1, String.class);
            v68 = env;
            NativeSupport.raw(a1, v223, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_73;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_73;
            }
            // goto LABEL_73;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_73;
            }
            v231 = env;
            if (self.findStatic != 0) {
                v713 = NativeSupport.raw(a1, aBxes);
                v738 = v221.findStatic();
                // goto LABEL_73;
                v68 = env;
                if (Class.class == 0) {
                    // goto LABEL_229;
                }
                v234 = NativeSupport.raw(a1, 2, Class.class, 0, v713, v229);
                if (Long.class == 0) {
                    // goto LABEL_73;
                }
                v238 = env;
                v241 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v234[0] = v241;
                v234[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_73;
                }
                v244 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_73;
                }
                v68 = env;
                v246 = NativeSupport.raw(a1, 3, Object.class, 0, v234);
                v246[0] = v221;
                v246[1] = "\u00ea";
                v246[2] = v244;
                v735 = InternalUtil.invokeMethodHandle();
                v735 = InternalUtil.spreadOf();
                v252 = NewGlobalRef(v735);
                v735 = sub_46EF4360ED20(a1, 45745, v252);
                // label LABEL_57:
                v68 = env;
                v69 = NativeSupport.raw(a1, 2, Object.class, 0);
                v75 = Long.valueOf();
                v69[0] = v75;
                v76 = Long.valueOf();
                v69[1] = v76;
                v80 = InternalUtil.invokeSpread();
                v82 = env;
                if (NativeSupport.hasException()) {
                    v83 = NativeSupport.raw(a1);
                    // goto LABEL_74;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v25 == 0) {
                        // goto LABEL_387;
                    }
                    if (((int)(NativeSupport.raw(45746, v735))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_266;
                        }
                        if (lookup == 0) {
                            // goto LABEL_266;
                        }
                        v307 = Object.lookup();
                        // goto LABEL_266;
                        v286 = env;
                        if (Class.class == 0) {
                            // goto LABEL_614;
                        }
                        v327 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v286 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_614;
                        }
                        NativeSupport.raw(a1, v327, 0, MethodHandles.Lookup.class);
                        v286 = env;
                        if (String.class == 0) {
                            // goto LABEL_614;
                        }
                        NativeSupport.raw(a1, v327, 1, String.class);
                        v286 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_614;
                        }
                        NativeSupport.raw(a1, v327, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_266;
                        }
                        v333 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_266;
                        }
                        // goto LABEL_266;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_266;
                        }
                        v335 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_621;
                        }
                        v717 = NativeSupport.raw(a1, aBxes);
                        v738 = v307.findStatic();
                        // goto LABEL_266;
                        v286 = env;
                        if (Class.class == 0) {
                            // goto LABEL_614;
                        }
                        v338 = NativeSupport.raw(a1, 2, Class.class, 0, v717, v333);
                        if (Long.class == 0) {
                            // goto LABEL_266;
                        }
                        v342 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_622;
                        }
                        v345 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v338[0] = v345;
                        v338[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_266;
                        }
                        v348 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_266;
                        }
                        v286 = env;
                        if (Object.class == 0) {
                            // goto LABEL_614;
                        }
                        v350 = NativeSupport.raw(a1, 3, Object.class, 0, v338);
                        v350[0] = v307;
                        v350[1] = "\u00fe";
                        v350[2] = v348;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_266;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_266;
                        }
                        v735 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_266;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_266;
                        }
                        v735 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_266;
                        }
                        v356 = NewGlobalRef(v735);
                        v735 = sub_46EF4360ED20(a1, 45746, v356);
                    }
                    v286 = env;
                    if (Object.class == 0) {
                        // goto LABEL_614;
                    }
                    v287 = NativeSupport.raw(a1, 2, Object.class, 0, v69);
                    if (Long.class == 0) {
                        // goto LABEL_266;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_266;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_266;
                    }
                    v293 = Long.valueOf();
                    v287[0] = v293;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    v294 = Long.valueOf();
                    v287[1] = v294;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_266;
                    }
                    v298 = InternalUtil.invokeSpread();
                    v300 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_255:
                        v302 = NativeSupport.raw(a1);
                        // goto LABEL_615;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_266;
                    }
                    if (((int)(NativeSupport.raw(45747, v735))) != 0) {
                        // goto LABEL_315;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_266;
                    }
                    if (lookup == 0) {
                        // goto LABEL_266;
                    }
                    v673 = Object.lookup();
                    // goto LABEL_266;
                    v286 = env;
                    if (Class.class == 0) {
                        // goto LABEL_614;
                    }
                    v675 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v286 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_614;
                    }
                    NativeSupport.raw(a1, v675, 0, MethodHandles.Lookup.class);
                    v286 = env;
                    if (String.class == 0) {
                        // goto LABEL_614;
                    }
                    NativeSupport.raw(a1, v675, 1, String.class);
                    v286 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_614;
                    }
                    NativeSupport.raw(a1, v675, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_266;
                    }
                    v681 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    if (hH.class == 0) {
                        // goto LABEL_266;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_266;
                    }
                    v335 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_621;
                    }
                    v729 = NativeSupport.raw(a1, aBxes);
                    v738 = v673.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    if (Priority.class == 0) {
                        // goto LABEL_266;
                    }
                    v286 = env;
                    if (Class.class == 0) {
                        // goto LABEL_614;
                    }
                    v687 = NativeSupport.raw(a1, 2, Class.class, 0, v729, v681);
                    if (Long.class == 0) {
                        // goto LABEL_266;
                    }
                    v342 = env;
                    v692 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v687[0] = v692;
                    v687[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_266;
                    }
                    v695 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    v286 = env;
                    if (Object.class == 0) {
                        // goto LABEL_614;
                    }
                    v697 = NativeSupport.raw(a1, 3, Object.class, 0, v687);
                    v697[0] = v673;
                    v697[1] = "\u00fe";
                    v697[2] = v695;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_266;
                    }
                    v735 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_266;
                    }
                    v735 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    v703 = NewGlobalRef(v735);
                    v735 = sub_46EF4360ED20(a1, 45747, v703);
                    // label LABEL_315:
                    v286 = env;
                    if (Object.class == 0) {
                        // goto LABEL_614;
                    }
                    v358 = NativeSupport.raw(a1, 2, Object.class, 0, v287);
                    if (Long.class == 0) {
                        // goto LABEL_266;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_266;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_266;
                    }
                    v364 = Long.valueOf();
                    v358[0] = v364;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    v365 = Long.valueOf();
                    v358[1] = v365;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_266;
                    }
                    v736 = InternalUtil.invokeSpread();
                    v300 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_255;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_266;
                    }
                    if (((int)(NativeSupport.raw(45748, v735))) != 0) {
                        // goto LABEL_359;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_266;
                    }
                    if (lookup == 0) {
                        // goto LABEL_266;
                    }
                    v738 = Object.lookup();
                    // goto LABEL_266;
                    v286 = env;
                    if (Class.class == 0) {
                        // goto LABEL_614;
                    }
                    v372 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v286 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_614;
                    }
                    NativeSupport.raw(a1, v372, 0, MethodHandles.Lookup.class);
                    v286 = env;
                    if (String.class == 0) {
                        // goto LABEL_614;
                    }
                    NativeSupport.raw(a1, v372, 1, String.class);
                    v286 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_614;
                    }
                    NativeSupport.raw(a1, v372, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_266;
                    }
                    v378 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    if (hH.class == 0) {
                        // goto LABEL_266;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_266;
                    }
                    v335 = env;
                    NativeSupport.raw(a1, aBxes);
                    v738 = v738.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_266;
                    }
                    v342 = env;
                    v741 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v286 = env;
                    if (Class.class == 0) {
                        // goto LABEL_614;
                    }
                    v388 = NativeSupport.raw(a1, 7, Class.class, 0);
                    v286 = env;
                    if (Object.class == 0) {
                        // goto LABEL_614;
                    }
                    NativeSupport.raw(a1, v388, 0, Object.class);
                    v388[1] = Object.class;
                    v388[2] = Object.class;
                    if (Boolean.class == 0) {
                        // goto LABEL_266;
                    }
                    v342 = env;
                    v394 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v388[3] = v394;
                    v286 = env;
                    if (Object.class == 0) {
                        // goto LABEL_614;
                    }
                    NativeSupport.raw(a1, v388, 4, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_266;
                    }
                    v342 = env;
                    v400 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v388[5] = v400;
                    v388[6] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_266;
                    }
                    v403 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    v286 = env;
                    if (Object.class == 0) {
                        // goto LABEL_614;
                    }
                    v405 = NativeSupport.raw(a1, 3, Object.class, 0, v388, v378);
                    v405[0] = v738;
                    v405[1] = "r";
                    v405[2] = v403;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_266;
                    }
                    v735 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_266;
                    }
                    v735 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_266;
                    }
                    v411 = NewGlobalRef(v735);
                    v735 = sub_46EF4360ED20(a1, 45748, v411);
                    // label LABEL_359:
                    v286 = env;
                    v414 = NativeSupport.raw(a1, 7, Object.class, 0, v358);
                    v414[0] = v80;
                    v414[1] = Pl.class;
                    v414[2] = v298;
                    v419 = Boolean.valueOf();
                    v414[3] = v419;
                    v286 = env;
                    NativeSupport.raw(a1, v414, 4, v736);
                    v426 = Long.valueOf();
                    v414[5] = v426;
                    v427 = Long.valueOf();
                    v414[6] = v427;
                    InternalUtil.invokeSpread();
                    v300 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_255;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        // goto LABEL_374;
                    }
                    // goto LABEL_266;
                    // goto LABEL_614;
                    // label LABEL_266:
                    v302 = NativeSupport.exceptionOccurred();
                    // goto LABEL_615;
                    // label LABEL_614:
                    v302 = NativeSupport.raw(a1);
                    // goto LABEL_615;
                    // goto LABEL_622;
                    // label LABEL_621:
                    v302 = NativeSupport.raw(a1);
                    // goto LABEL_615;
                    // label LABEL_622:
                    v302 = NativeSupport.raw(a1);
                    // label LABEL_615:
                    v94 = env;
                    if ((NativeSupport.raw(a1, v302, Pl.class)) == 0) {
                        if ((v302 instanceof Pl) == 0) {
                            // goto LABEL_620;
                        }
                        // goto LABEL_486;
                    }
                    // goto LABEL_104;
                    // label LABEL_619:
                    NativeSupport.raw(a1);
                    // goto LABEL_620;
                }
                // goto LABEL_73;
                // goto LABEL_229;
                // goto LABEL_73;
                // goto LABEL_229;
                v83 = NativeSupport.raw(a1);
            } else {
                v83 = NativeSupport.raw(a1);
            }
            // label LABEL_74:
            v91 = env;
            if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
                // goto LABEL_620;
            }
            // goto LABEL_104;
            // goto LABEL_458;
            // label LABEL_229:
            v83 = NativeSupport.raw(a1);
            // goto LABEL_74;
        }
        // label LABEL_374:
        if (((int)(NativeSupport.raw(45750, v735))) != 0) {
            // goto LABEL_376;
        }
        if (Object.class == 0) {
            // goto LABEL_119;
        }
        if (lookup == 0) {
            // goto LABEL_119;
        }
        v524 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        // goto LABEL_119;
        v123 = env;
        if (Class.class == 0) {
            // goto LABEL_483;
        }
        v528 = NativeSupport.raw(a1, 3, Class.class, 0);
        v123 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_483;
        }
        NativeSupport.raw(a1, v528, 0, MethodHandles.Lookup.class);
        v123 = env;
        if (String.class == 0) {
            // goto LABEL_483;
        }
        NativeSupport.raw(a1, v528, 1, String.class);
        v123 = env;
        if (MethodType.class == 0) {
            // goto LABEL_483;
        }
        NativeSupport.raw(a1, v528, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_119;
        }
        v535 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        // goto LABEL_119;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_119;
        }
        v537 = env;
        if (self.findStatic == 0) {
            v525 = NativeSupport.raw(a1);
            // goto LABEL_455;
        }
        v723 = NativeSupport.raw(a1, aBxes);
        v736 = v524.findStatic();
        // goto LABEL_454;
        v541 = env;
        if (Class.class == 0) {
            // goto LABEL_559;
        }
        v542 = NativeSupport.raw(a1, 2, Class.class, 0, v723, v535);
        if (Long.class == 0) {
            // label LABEL_454:
            v525 = NativeSupport.exceptionOccurred();
            // goto LABEL_455;
        }
        v546 = env;
        if (Long.TYPE == 0) {
            v525 = NativeSupport.raw(a1);
            // label LABEL_455:
            v91 = env;
            if ((NativeSupport.raw(a1, v525, Pl.class)) == 0) {
                // goto LABEL_620;
            }
            // goto LABEL_486;
            // goto LABEL_458;
        }
        v548 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v542[0] = v548;
        v542[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_454;
        }
        v551 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        v541 = env;
        if (Object.class == 0) {
            // label LABEL_559:
            v525 = NativeSupport.raw(a1);
            // goto LABEL_455;
        }
        v553 = NativeSupport.raw(a1, 3, Object.class, 0, v542);
        v553[0] = v524;
        v553[1] = "\u00ea";
        v553[2] = v551;
        if (InternalUtil.class == 0) {
            // goto LABEL_454;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_454;
        }
        v735 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_454;
        }
        v735 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_454;
        }
        v559 = NewGlobalRef(v735);
        v735 = sub_46EF4360ED20(a1, 45750, v559);
        // label LABEL_376:
        v123 = env;
        if (Object.class == 0) {
            // goto LABEL_483;
        }
        v433 = NativeSupport.raw(a1, 2, Object.class, 0, v414);
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_119;
        }
        v439 = Long.valueOf();
        v433[0] = v439;
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        v440 = Long.valueOf();
        v433[1] = v440;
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
        v80 = InternalUtil.invokeSpread();
        v137 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_115;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_119;
        }
        // label LABEL_387:
        if (((int)(NativeSupport.raw(45752, v735))) == 0) {
            v612 = Object.lookup();
            return;
            v614 = new Class[3];
            v614[0] = MethodHandles.Lookup.class;
            v614[1] = String.class;
            v614[2] = MethodType.class;
            v621 = MethodType.methodType();
            return;
            v736 = v612.findStatic();
            return;
            v625 = new Class[2];
            v631 = GetStaticObjectField(Long.class);
            v625[0] = v631;
            v625[1] = Long.TYPE;
            v634 = MethodType.methodType();
            v636 = new Object[3];
            v636[0] = v612;
            v636[1] = "\u00fe";
            v636[2] = v634;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v642 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 45752, v642);
        }
        v446 = new Object[2];
        v451 = Long.valueOf();
        v446[0] = v451;
        v452 = Long.valueOf();
        v446[1] = v452;
        v456 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45753, v735))) == 0) {
            v644 = Object.lookup();
            return;
            v646 = new Class[3];
            v649 = env;
            NativeSupport.raw(a1, v646, 0, MethodHandles.Lookup.class);
            v646[1] = String.class;
            v646[2] = MethodType.class;
            v654 = MethodType.methodType();
            return;
            v738 = v644.findStatic();
            v657 = new Class[2];
            v657[0] = Long.TYPE;
            v657[1] = Long.TYPE;
            v665 = MethodType.methodType();
            v667 = new Object[3];
            v667[0] = v644;
            v667[1] = "\u00fe";
            v667[2] = v665;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v671 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 45753, v671);
        }
        v458 = new Object[2];
        v463 = Long.valueOf();
        v458[0] = v463;
        v464 = Long.valueOf();
        v458[1] = v464;
        v468 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45754, v735))) == 0) {
            v736 = Object.lookup();
            v471 = new Class[3];
            v471[0] = MethodHandles.Lookup.class;
            v471[1] = String.class;
            v471[2] = MethodType.class;
            v477 = MethodType.methodType();
            v738 = v736.findStatic();
            v484 = new Class[7];
            v484[0] = Object.class;
            v484[1] = Object.class;
            v487 = env;
            NativeSupport.raw(a1, v484, 2, Object.class);
            v484[3] = Boolean.TYPE;
            v484[4] = Object.class;
            v484[5] = Long.TYPE;
            v484[6] = Long.TYPE;
            v501 = MethodType.methodType();
            v503 = new Object[3];
            v503[0] = v736;
            v503[1] = "r";
            v503[2] = v501;
            v735 = InternalUtil.invokeMethodHandle();
            v735 = InternalUtil.spreadOf();
            v507 = NewGlobalRef(v735);
            v735 = sub_46EF4360ED20(a1, 45754, v507);
        }
        v509 = new Object[7];
        v509[0] = v80;
        v509[1] = Pl.class;
        v509[2] = v456;
        v513 = Boolean.valueOf();
        v509[3] = v513;
        v509[4] = v468;
        v518 = Long.valueOf();
        v509[5] = v518;
        v519 = Long.valueOf();
        v509[6] = v519;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a0795e0  ((IIC)V)
    // lift confidence: medium
    private void lambda$onAttack$1(int arg0, int arg1, char arg2) {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v33;
            long v39;
            long v40;
            long v46;
            long v49;
            long v54;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v82;
            long v87;
            long v93;
            long v99;
            long v102;
            long v104;
            long v108;
            long v111;
            long v114;
            long v119;
            long v125;
            long v128;
            long v137;
            long v139;
            long v143;
            long v151;
            long v152;
            long v153;
            long v154;

        if (((int)(NativeSupport.raw(45755, v151))) == 0) {
            v153 = Object.lookup();
            return;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v153 = v153.findStatic();
            return;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v153;
            v69[1] = "\u00ea";
            v69[2] = v67;
            v151 = InternalUtil.invokeMethodHandle();
            v151 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(a1, 45755, v75);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45756, v151))) == 0) {
            v77 = Object.lookup();
            return;
            v79 = new Class[3];
            v82 = env;
            NativeSupport.raw(a1, v79, 0, MethodHandles.Lookup.class);
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v87 = MethodType.methodType();
            v152 = v77.findStatic();
            return;
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v77;
            v104[1] = "\u00fe";
            v104[2] = v102;
            v151 = InternalUtil.invokeMethodHandle();
            v151 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(a1, 45756, v108);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45757, v151))) == 0) {
            v153 = Object.lookup();
            return;
            v111 = new Class[3];
            v114 = env;
            NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v119 = MethodType.methodType();
            return;
            v154 = v153.findStatic();
            v125 = new Class[5];
            v125[0] = Object.class;
            v125[1] = Object.class;
            v128 = env;
            NativeSupport.raw(a1, v125, 2, Object.class);
            v125[3] = Long.TYPE;
            v125[4] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v153;
            v139[1] = "r";
            v139[2] = v137;
            v151 = InternalUtil.invokeMethodHandle();
            v151 = InternalUtil.spreadOf();
            v143 = NewGlobalRef(v151);
            v151 = sub_46EF4360ED20(a1, 45757, v143);
        }
        v33 = new Object[5];
        v33[0] = v18;
        v33[1] = self;
        v33[2] = v30;
        v39 = Long.valueOf();
        v33[3] = v39;
        v40 = Long.valueOf();
        v33[4] = v40;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3a07afc0  ((J)V)
    // lift confidence: medium
    private void lambda$onAttack$0(long arg0) {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v45;
            long v50;
            long v55;
            long v56;
            long v61;
            long v63;
            long v66;
            long v72;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v94;
            long v96;
            long v99;
            long v104;
            long v110;
            long v116;
            long v119;
            long v121;
            long v125;
            long v128;
            long v131;
            long v136;
            long v139;
            long v145;
            long v148;
            long v150;
            long v154;
            long v157;
            long v160;
            long v165;
            long v171;
            long v173;
            long v186;
            long v188;
            long v192;
            long v203;
            long v204;
            long v205;
            long v206;

        if (((int)(NativeSupport.raw(45758, v203))) == 0) {
            v61 = Object.lookup();
            return;
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v72 = MethodType.methodType();
            v205 = v61.findStatic();
            return;
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "\u00ea";
            v86[2] = v84;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 45758, v92);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45759, v203))) == 0) {
            v94 = Object.lookup();
            return;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
            v96[1] = String.class;
            v96[2] = MethodType.class;
            v104 = MethodType.methodType();
            v204 = v94.findStatic();
            return;
            v110 = new Class[2];
            v116 = GetStaticObjectField(Long.class);
            v110[0] = v116;
            v110[1] = Long.TYPE;
            v119 = MethodType.methodType();
            v121 = new Object[3];
            v121[0] = v94;
            v121[1] = "\u00fe";
            v121[2] = v119;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 45759, v125);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45778, v203))) == 0) {
            v205 = Object.lookup();
            return;
            v128 = new Class[3];
            v131 = env;
            NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
            v128[1] = String.class;
            v128[2] = MethodType.class;
            v136 = MethodType.methodType();
            return;
            v206 = v205.findStatic();
            v139 = new Class[2];
            v145 = GetStaticObjectField(Long.class);
            v139[0] = v145;
            v139[1] = Long.TYPE;
            v148 = MethodType.methodType();
            v150 = new Object[3];
            v150[0] = v205;
            v150[1] = "\u00fe";
            v150[2] = v148;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 45778, v154);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = Long.valueOf();
        v32[1] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45786, v203))) == 0) {
            v205 = Object.lookup();
            v157 = new Class[3];
            v160 = env;
            NativeSupport.raw(a1, v157, 0, MethodHandles.Lookup.class);
            v157[1] = String.class;
            v157[2] = MethodType.class;
            v165 = MethodType.methodType();
            v206 = v205.findStatic();
            v171 = new Class[7];
            v171[0] = Object.class;
            v171[1] = Object.class;
            v173 = env;
            NativeSupport.raw(a1, v171, 2, Object.class);
            v171[3] = Boolean.TYPE;
            v171[4] = Object.class;
            v171[5] = Long.TYPE;
            v171[6] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v205;
            v188[1] = "r";
            v188[2] = v186;
            v203 = InternalUtil.invokeMethodHandle();
            v203 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v203);
            v203 = sub_46EF4360ED20(a1, 45786, v192);
        }
        v45 = new Object[7];
        v45[0] = v18;
        v45[1] = self;
        v45[2] = v30;
        v50 = Boolean.valueOf();
        v45[3] = v50;
        v45[4] = v42;
        v55 = Long.valueOf();
        v45[5] = v55;
        v56 = Long.valueOf();
        v45[6] = v56;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a07afb0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a07d300  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3a07da90  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x43C8;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hH.h == 0) {
            // goto LABEL_206;
        }
        v158 = hH.h.get(v9);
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
        if (hH.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hH.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hH.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hH.g, v40, 2);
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
        if (hH.j == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hH.j.get(v158);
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
            if (((int)(NativeSupport.raw(45764, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 45764, v119);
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
            if (((int)(NativeSupport.raw(45766, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 45766, v125);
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
                        if (((int)(NativeSupport.raw(45770, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x480068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 45770, v155);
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
            if (hH.class == 0) {
                // goto LABEL_185;
            }
            if (hH.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hH.j == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hH.class, hH.j);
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
        if (hH.h == 0) {
            // goto LABEL_206;
        }
        v158 = hH.h.putIfAbsent(v9);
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

    // native EA: 0x46ef3a07fd70  ((IJIIJ)I)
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

    // native EA: 0x46ef3a07fe40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hH.a(v73);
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

    // native EA: 0x46ef3a080a40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hH.class == 0) {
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
        if (((int)(NativeSupport.raw(45767, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 45767, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(45768, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 45768, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(45769, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 45769, v86);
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

    // native EA: 0x46ef3a081cb0  ((JJ)I)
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
        if (hH.class == 0) {
            // goto LABEL_138;
        }
        if (hH.o == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hH.o == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hH.o.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hH.o[0] != 0) {
            // goto LABEL_7;
        }
        if (hH.class == 0) {
            // goto LABEL_138;
        }
        if (hH.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hH.l == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hH.l.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hH.l[0] != 0) && ((hH.l[0] instanceof String) != 0)) {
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
                    v62 = ((-39) + ((v5 >> 35) & 0x7F)) + ((((-39) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hH.l[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hH.l[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hH.l[0].toCharArray();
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
                        if (hH.class == 0) {
                            break;
                        }
                        if (hH.o == 0) {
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
                        if (hH.o == 0) {
                            // goto LABEL_135;
                        }
                        hH.o[(int)v6] = v50;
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

    // native EA: 0x46ef3a082b70  (()V)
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
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v328;
            long v329;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            Object[] v500 = new Object[2];
            Object[] v502 = new Object[3];
            Object[] v504 = new Object[4];
            Object[] v506 = new Object[4];
            Object[] v508 = new Object[5];
            Object[] v511 = new Object[5];
            Object[] v514 = new Object[5];
            Object[] v517 = new Object[6];
            Object[] v520 = new Object[6];
            Object[] v523 = new Object[6];
            Object[] v526 = new Object[8];
            Object[] v529 = new Object[8];
            Object[] v532 = new Object[8];
            Object[] v555 = new Object[8];
            Object[] v558 = new Object[8];
            Object[] v561 = new Object[4];
            Object[] v562 = new Object[4];
            Object[] v563 = new Object[4];
            Object[] v564 = new Object[7];
            Object[] v566 = new Object[6];
            Object[] v568 = new Object[8];
            Object[] v570 = new Object[8];
            Object[] v572 = new Object[8];
            Object[] v574 = new Object[8];
            Object[] v576 = new Object[8];
            Object[] v578 = new Object[6];
            Object[] v579 = new Object[6];
            Object[] v580 = new Object[6];
            Object[] v581 = new Object[6];
            Object[] v582 = new Object[6];
            Object[] v583 = new Object[6];
            Object[] v584 = new Object[6];
            Object[] v585 = new Object[6];
            Object[] v586 = new Object[6];
            Object[] v587 = new Object[6];
            Object[] v588 = new Object[6];
            Object[] v589 = new Object[6];
            Object[] v590 = new Object[6];
            Object[] v591 = new Object[6];
            Object[] v592 = new Object[8];
            Object[] v593 = new Object[10];
            Object[] v595 = new Object[11];
            Object[] v597 = new Object[8];
            Object[] v598 = new Object[8];
            Object[] v599 = new Object[8];
            Object[] v600 = new Object[21];

        if (((int)(NativeSupport.raw(45771, v399))) != 0) {
            if (hH.l != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&0x61007A00390044);
            v399 = v44.intern();
            v46 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(env, 45771, v46);
            if (hH.l != 0) {
                // label LABEL_7:
                hH.l[0] = v399;
                hH.l[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(45772, v398))) != 0) {
                    if (hH.o != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v398 = v48.intern();
                    v50 = NewGlobalRef(v398);
                    v398 = sub_46EF4360ED20(env, 45772, v50);
                    if (hH.o != 0) {
                        // label LABEL_17:
                        hH.o[1] = v398;
                        if (((int)(NativeSupport.raw(45773, v397))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0xA004300220030);
                            v397 = v51.intern();
                            v53 = NewGlobalRef(v397);
                            v397 = sub_46EF4360ED20(env, 45773, v53);
                        }
                        hH.l[2] = v397;
                        if (((int)(NativeSupport.raw(45774, v396))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x12003C004A0069);
                            v396 = v54.intern();
                            v56 = NewGlobalRef(v396);
                            v396 = sub_46EF4360ED20(env, 45774, v56);
                        }
                        hH.l[3] = v396;
                        if (((int)(NativeSupport.raw(45775, v395))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v395 = v57.intern();
                            v59 = NewGlobalRef(v395);
                            v395 = sub_46EF4360ED20(env, 45775, v59);
                        }
                        hH.l[4] = v395;
                        if (((int)(NativeSupport.raw(45776, v394))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x40007003B0072);
                            v394 = v60.intern();
                            v62 = NewGlobalRef(v394);
                            v394 = sub_46EF4360ED20(env, 45776, v62);
                        }
                        hH.l[5] = v394;
                        if (((int)(NativeSupport.raw(45777, v393))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v63 = NativeSupport.newString(stack);
                            v393 = v63.intern();
                            v65 = NewGlobalRef(v393);
                            v393 = sub_46EF4360ED20(env, 45777, v65);
                        }
                        hH.l[6] = v393;
                        if (((int)(NativeSupport.raw(45779, v392))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x1005B0014004D);
                            v392 = v66.intern();
                            v68 = NewGlobalRef(v392);
                            v392 = sub_46EF4360ED20(env, 45779, v68);
                        }
                        hH.l[7] = v392;
                        if (((int)(NativeSupport.raw(45780, v391))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&6946866);
                            v391 = v69.intern();
                            v71 = NewGlobalRef(v391);
                            v391 = sub_46EF4360ED20(env, 45780, v71);
                        }
                        hH.l[8] = v391;
                        if (((int)(NativeSupport.raw(45781, v390))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x7B000C0007006D);
                            v390 = v72.intern();
                            v74 = NewGlobalRef(v390);
                            v390 = sub_46EF4360ED20(env, 45781, v74);
                        }
                        hH.l[9] = v390;
                        if (((int)(NativeSupport.raw(45782, v389))) != 0) {
                        } else {
                            __rdtsc();
                            v75 = NativeSupport.newString(&0x3D002F00390047);
                            v389 = v75.intern();
                            v77 = NewGlobalRef(v389);
                            v389 = sub_46EF4360ED20(env, 45782, v77);
                        }
                        hH.l[10] = v389;
                        hH.l[11] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(45783, v388))) != 0) {
                            if (hH.o != 0) {
                                // label LABEL_54:
                                hH.o[11] = v388;
                                if (((int)(NativeSupport.raw(45784, v387))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v387 = v81.intern();
                                    v83 = NewGlobalRef(v387);
                                    v387 = sub_46EF4360ED20(env, 45784, v83);
                                }
                                hH.l[12] = v387;
                                hH.l[13] = Void.TYPE;
                                if (((int)(NativeSupport.raw(45785, v386))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v40 = NativeSupport.newString(stack);
                                    v386 = v40.intern();
                                    v42 = NewGlobalRef(v386);
                                    v386 = sub_46EF4360ED20(env, 45785, v42);
                                }
                                if (hH.o != 0) {
                                    hH.o[13] = v386;
                                    if (((int)(NativeSupport.raw(45787, v385))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v84 = NativeSupport.newString(&0x46006A00470017);
                                        v385 = v84.intern();
                                        v86 = NewGlobalRef(v385);
                                        v385 = sub_46EF4360ED20(env, 45787, v86);
                                    }
                                    hH.l[14] = v385;
                                    if (((int)(NativeSupport.raw(45788, v384))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0x72004D007A0074);
                                        v384 = v88.intern();
                                        v90 = NewGlobalRef(v384);
                                        v384 = sub_46EF4360ED20(env, 45788, v90);
                                    }
                                    hH.l[15] = v384;
                                    if (((int)(NativeSupport.raw(45789, v383))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x35005100640019);
                                        v383 = v92.intern();
                                        v94 = NewGlobalRef(v383);
                                        v383 = sub_46EF4360ED20(env, 45789, v94);
                                    }
                                    hH.l[16] = v383;
                                    if (((int)(NativeSupport.raw(45790, v382))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x220015001A001B);
                                        v382 = v96.intern();
                                        v98 = NewGlobalRef(v382);
                                        v382 = sub_46EF4360ED20(env, 45790, v98);
                                    }
                                    hH.l[17] = v382;
                                    if (((int)(NativeSupport.raw(45791, v381))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0xE00470029000F);
                                        v381 = v100.intern();
                                        v102 = NewGlobalRef(v381);
                                        v381 = sub_46EF4360ED20(env, 45791, v102);
                                    }
                                    hH.l[18] = v381;
                                    if (((int)(NativeSupport.raw(45792, v380))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x2A005300230055);
                                        v380 = v104.intern();
                                        v106 = NewGlobalRef(v380);
                                        v380 = sub_46EF4360ED20(env, 45792, v106);
                                    }
                                    hH.l[19] = v380;
                                    if (((int)(NativeSupport.raw(45793, v379))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x18004F005D0030);
                                        v379 = v108.intern();
                                        v110 = NewGlobalRef(v379);
                                        v379 = sub_46EF4360ED20(env, 45793, v110);
                                    }
                                    hH.l[20] = v379;
                                    if (((int)(NativeSupport.raw(45794, v378))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x17005200190064);
                                        v378 = v112.intern();
                                        v114 = NewGlobalRef(v378);
                                        v378 = sub_46EF4360ED20(env, 45794, v114);
                                    }
                                    hH.l[21] = v378;
                                    if (((int)(NativeSupport.raw(45795, v377))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x1D001D003E0027);
                                        v377 = v116.intern();
                                        v118 = NewGlobalRef(v377);
                                        v377 = sub_46EF4360ED20(env, 45795, v118);
                                    }
                                    hH.l[22] = v377;
                                    hH.l[23] = Integer.TYPE;
                                    if (((int)(NativeSupport.raw(45796, v376))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v127 = NativeSupport.newString(stack);
                                        v376 = v127.intern();
                                        v129 = NewGlobalRef(v376);
                                        v376 = sub_46EF4360ED20(env, 45796, v129);
                                    }
                                    if (hH.o != 0) {
                                        hH.o[23] = v376;
                                        if (((int)(NativeSupport.raw(45798, v375))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x36006300300037);
                                            v375 = v131.intern();
                                            v133 = NewGlobalRef(v375);
                                            v375 = sub_46EF4360ED20(env, 45798, v133);
                                        }
                                        hH.l[24] = v375;
                                        if (((int)(NativeSupport.raw(45799, v374))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&0x5B000800110065);
                                            v374 = v135.intern();
                                            v137 = NewGlobalRef(v374);
                                            v374 = sub_46EF4360ED20(env, 45799, v137);
                                        }
                                        hH.l[25] = v374;
                                        if (((int)(NativeSupport.raw(45800, v373))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x75000F00410006);
                                            v373 = v139.intern();
                                            v141 = NewGlobalRef(v373);
                                            v373 = sub_46EF4360ED20(env, 45800, v141);
                                        }
                                        hH.l[26] = v373;
                                        if (((int)(NativeSupport.raw(45801, v372))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x3B007D00350028);
                                            v372 = v143.intern();
                                            v145 = NewGlobalRef(v372);
                                            v372 = sub_46EF4360ED20(env, 45801, v145);
                                        }
                                        hH.l[27] = v372;
                                        if (((int)(NativeSupport.raw(45806, v371))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x69004B000B003B);
                                            v371 = v147.intern();
                                            v149 = NewGlobalRef(v371);
                                            v371 = sub_46EF4360ED20(env, 45806, v149);
                                        }
                                        hH.l[28] = v371;
                                        if (((int)(NativeSupport.raw(45807, v370))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0x3F00690005001C);
                                            v370 = v151.intern();
                                            v153 = NewGlobalRef(v370);
                                            v370 = sub_46EF4360ED20(env, 45807, v153);
                                        }
                                        hH.l[29] = v370;
                                        if (((int)(NativeSupport.raw(45808, v369))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x49000A00020021);
                                            v369 = v155.intern();
                                            v157 = NewGlobalRef(v369);
                                            v369 = sub_46EF4360ED20(env, 45808, v157);
                                        }
                                        hH.l[30] = v369;
                                        if (((int)(NativeSupport.raw(45809, v368))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x7B0071002F0037);
                                            v368 = v159.intern();
                                            v161 = NewGlobalRef(v368);
                                            v368 = sub_46EF4360ED20(env, 45809, v161);
                                        }
                                        hH.l[31] = v368;
                                        if (((int)(NativeSupport.raw(45810, v367))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v367 = v163.intern();
                                            v165 = NewGlobalRef(v367);
                                            v367 = sub_46EF4360ED20(env, 45810, v165);
                                        }
                                        hH.l[32] = v367;
                                        if (((int)(NativeSupport.raw(45812, v366))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v366 = v167.intern();
                                            v169 = NewGlobalRef(v366);
                                            v366 = sub_46EF4360ED20(env, 45812, v169);
                                        }
                                        hH.l[33] = v366;
                                        if (((int)(NativeSupport.raw(45813, v365))) != 0) {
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
                                            v171 = NativeSupport.newString(stack);
                                            v365 = v171.intern();
                                            v173 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 45813, v173);
                                        }
                                        hH.l[34] = v365;
                                        if (((int)(NativeSupport.raw(45814, v364))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v364 = v175.intern();
                                            v177 = NewGlobalRef(v364);
                                            v364 = sub_46EF4360ED20(env, 45814, v177);
                                        }
                                        hH.l[35] = v364;
                                        if (((int)(NativeSupport.raw(45815, v363))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v363 = v179.intern();
                                            v181 = NewGlobalRef(v363);
                                            v363 = sub_46EF4360ED20(env, 45815, v181);
                                        }
                                        hH.l[36] = v363;
                                        if (((int)(NativeSupport.raw(45816, v362))) != 0) {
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
                                            v183 = NativeSupport.newString(stack);
                                            v362 = v183.intern();
                                            v185 = NewGlobalRef(v362);
                                            v362 = sub_46EF4360ED20(env, 45816, v185);
                                        }
                                        hH.l[37] = v362;
                                        if (((int)(NativeSupport.raw(45818, v361))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v361 = v187.intern();
                                            v189 = NewGlobalRef(v361);
                                            v361 = sub_46EF4360ED20(env, 45818, v189);
                                        }
                                        hH.l[38] = v361;
                                        if (((int)(NativeSupport.raw(45820, v360))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v360 = v191.intern();
                                            v193 = NewGlobalRef(v360);
                                            v360 = sub_46EF4360ED20(env, 45820, v193);
                                        }
                                        hH.l[39] = v360;
                                        if (((int)(NativeSupport.raw(45822, v359))) != 0) {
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
                                            v195 = NativeSupport.newString(stack);
                                            v359 = v195.intern();
                                            v197 = NewGlobalRef(v359);
                                            v359 = sub_46EF4360ED20(env, 45822, v197);
                                        }
                                        hH.l[40] = v359;
                                        if (((int)(NativeSupport.raw(45823, v358))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v358 = v199.intern();
                                            v201 = NewGlobalRef(v358);
                                            v358 = sub_46EF4360ED20(env, 45823, v201);
                                        }
                                        hH.l[41] = v358;
                                        if (((int)(NativeSupport.raw(45826, v357))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v357 = v203.intern();
                                            v205 = NewGlobalRef(v357);
                                            v357 = sub_46EF4360ED20(env, 45826, v205);
                                        }
                                        hH.l[42] = v357;
                                        if (((int)(NativeSupport.raw(45828, v356))) != 0) {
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
                                            v207 = NativeSupport.newString(stack);
                                            v356 = v207.intern();
                                            v209 = NewGlobalRef(v356);
                                            v356 = sub_46EF4360ED20(env, 45828, v209);
                                        }
                                        hH.l[43] = v356;
                                        if (((int)(NativeSupport.raw(45831, v355))) != 0) {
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
                                            v211 = NativeSupport.newString(&0x620068004F0060);
                                            v355 = v211.intern();
                                            v213 = NewGlobalRef(v355);
                                            v355 = sub_46EF4360ED20(env, 45831, v213);
                                        }
                                        hH.l[44] = v355;
                                        if (((int)(NativeSupport.raw(45834, v354))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v354 = v215.intern();
                                            v217 = NewGlobalRef(v354);
                                            v354 = sub_46EF4360ED20(env, 45834, v217);
                                        }
                                        hH.l[45] = v354;
                                        if (((int)(NativeSupport.raw(45835, v353))) != 0) {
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
                                            v219 = NativeSupport.newString(&0x7C006B0038006B);
                                            v353 = v219.intern();
                                            v221 = NewGlobalRef(v353);
                                            v353 = sub_46EF4360ED20(env, 45835, v221);
                                        }
                                        hH.l[46] = v353;
                                        if (((int)(NativeSupport.raw(45836, v352))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v223 = NativeSupport.newString(stack);
                                            v352 = v223.intern();
                                            v225 = NewGlobalRef(v352);
                                            v352 = sub_46EF4360ED20(env, 45836, v225);
                                        }
                                        hH.l[47] = v352;
                                        if (((int)(NativeSupport.raw(45837, v351))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v227 = NativeSupport.newString(stack);
                                            v351 = v227.intern();
                                            v229 = NewGlobalRef(v351);
                                            v351 = sub_46EF4360ED20(env, 45837, v229);
                                        }
                                        hH.l[48] = v351;
                                        if (((int)(NativeSupport.raw(45838, v350))) != 0) {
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
                                            v231 = NativeSupport.newString(stack);
                                            v350 = v231.intern();
                                            v233 = NewGlobalRef(v350);
                                            v350 = sub_46EF4360ED20(env, 45838, v233);
                                        }
                                        hH.l[49] = v350;
                                        if (((int)(NativeSupport.raw(45839, v349))) != 0) {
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
                                            v235 = NativeSupport.newString(stack);
                                            v349 = v235.intern();
                                            v237 = NewGlobalRef(v349);
                                            v349 = sub_46EF4360ED20(env, 45839, v237);
                                        }
                                        hH.l[50] = v349;
                                        if (((int)(NativeSupport.raw(45840, v348))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v239 = NativeSupport.newString(stack);
                                            v348 = v239.intern();
                                            v241 = NewGlobalRef(v348);
                                            v348 = sub_46EF4360ED20(env, 45840, v241);
                                        }
                                        hH.l[51] = v348;
                                        if (((int)(NativeSupport.raw(45841, v347))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v243 = NativeSupport.newString(stack);
                                            v347 = v243.intern();
                                            v245 = NewGlobalRef(v347);
                                            v347 = sub_46EF4360ED20(env, 45841, v245);
                                        }
                                        hH.l[52] = v347;
                                        if (((int)(NativeSupport.raw(45842, v346))) != 0) {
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
                                            v247 = NativeSupport.newString(stack);
                                            v346 = v247.intern();
                                            v249 = NewGlobalRef(v346);
                                            v346 = sub_46EF4360ED20(env, 45842, v249);
                                        }
                                        hH.l[53] = v346;
                                        if (((int)(NativeSupport.raw(45844, v345))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v251 = NativeSupport.newString(stack);
                                            v345 = v251.intern();
                                            v253 = NewGlobalRef(v345);
                                            v345 = sub_46EF4360ED20(env, 45844, v253);
                                        }
                                        hH.l[54] = v345;
                                        if (((int)(NativeSupport.raw(45846, v344))) != 0) {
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
                                            v255 = NativeSupport.newString(stack);
                                            v344 = v255.intern();
                                            v257 = NewGlobalRef(v344);
                                            v344 = sub_46EF4360ED20(env, 45846, v257);
                                        }
                                        hH.l[55] = v344;
                                        if (((int)(NativeSupport.raw(45848, v343))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v259 = NativeSupport.newString(stack);
                                            v343 = v259.intern();
                                            v261 = NewGlobalRef(v343);
                                            v343 = sub_46EF4360ED20(env, 45848, v261);
                                        }
                                        hH.l[56] = v343;
                                        if (((int)(NativeSupport.raw(45851, v342))) != 0) {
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
                                            v263 = NativeSupport.newString(stack);
                                            v342 = v263.intern();
                                            v265 = NewGlobalRef(v342);
                                            v342 = sub_46EF4360ED20(env, 45851, v265);
                                        }
                                        hH.l[57] = v342;
                                        if (((int)(NativeSupport.raw(45854, v341))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v267 = NativeSupport.newString(stack);
                                            v341 = v267.intern();
                                            v269 = NewGlobalRef(v341);
                                            v341 = sub_46EF4360ED20(env, 45854, v269);
                                        }
                                        hH.l[58] = v341;
                                        if (((int)(NativeSupport.raw(45856, v340))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v271 = NativeSupport.newString(stack);
                                            v340 = v271.intern();
                                            v273 = NewGlobalRef(v340);
                                            v340 = sub_46EF4360ED20(env, 45856, v273);
                                        }
                                        hH.l[59] = v340;
                                        if (((int)(NativeSupport.raw(45858, v339))) != 0) {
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
                                            v275 = NativeSupport.newString(stack);
                                            v339 = v275.intern();
                                            v277 = NewGlobalRef(v339);
                                            v339 = sub_46EF4360ED20(env, 45858, v277);
                                        }
                                        hH.l[60] = v339;
                                        if (((int)(NativeSupport.raw(45861, v338))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v279 = NativeSupport.newString(stack);
                                            v338 = v279.intern();
                                            v281 = NewGlobalRef(v338);
                                            v338 = sub_46EF4360ED20(env, 45861, v281);
                                        }
                                        hH.l[61] = v338;
                                        if (((int)(NativeSupport.raw(45862, v337))) != 0) {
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
                                            v283 = NativeSupport.newString(stack);
                                            v337 = v283.intern();
                                            v285 = NewGlobalRef(v337);
                                            v337 = sub_46EF4360ED20(env, 45862, v285);
                                        }
                                        hH.l[62] = v337;
                                        if (((int)(NativeSupport.raw(45864, v336))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v287 = NativeSupport.newString(stack);
                                            v336 = v287.intern();
                                            v289 = NewGlobalRef(v336);
                                            v336 = sub_46EF4360ED20(env, 45864, v289);
                                        }
                                        hH.l[63] = v336;
                                        if (((int)(NativeSupport.raw(45865, v335))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v291 = NativeSupport.newString(stack);
                                            v335 = v291.intern();
                                            v293 = NewGlobalRef(v335);
                                            v335 = sub_46EF4360ED20(env, 45865, v293);
                                        }
                                        hH.l[64] = v335;
                                        if (((int)(NativeSupport.raw(45866, v334))) != 0) {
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
                                            v295 = NativeSupport.newString(stack);
                                            v334 = v295.intern();
                                            v297 = NewGlobalRef(v334);
                                            v334 = sub_46EF4360ED20(env, 45866, v297);
                                        }
                                        hH.l[65] = v334;
                                        if (((int)(NativeSupport.raw(45868, v333))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v299 = NativeSupport.newString(stack);
                                            v333 = v299.intern();
                                            v301 = NewGlobalRef(v333);
                                            v333 = sub_46EF4360ED20(env, 45868, v301);
                                        }
                                        hH.l[66] = v333;
                                        if (((int)(NativeSupport.raw(45870, v332))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v303 = NativeSupport.newString(stack);
                                            v332 = v303.intern();
                                            v305 = NewGlobalRef(v332);
                                            v332 = sub_46EF4360ED20(env, 45870, v305);
                                        }
                                        hH.l[67] = v332;
                                        if (((int)(NativeSupport.raw(45871, v331))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v307 = NativeSupport.newString(stack);
                                            v331 = v307.intern();
                                            v309 = NewGlobalRef(v331);
                                            v331 = sub_46EF4360ED20(env, 45871, v309);
                                        }
                                        hH.l[68] = v331;
                                        if (((int)(NativeSupport.raw(45873, v330))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v311 = NativeSupport.newString(stack);
                                            v330 = v311.intern();
                                            v313 = NewGlobalRef(v330);
                                            v330 = sub_46EF4360ED20(env, 45873, v313);
                                        }
                                        hH.l[69] = v330;
                                        if (((int)(NativeSupport.raw(45875, v329))) != 0) {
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
                                            v315 = NativeSupport.newString(stack);
                                            v329 = v315.intern();
                                            v317 = NewGlobalRef(v329);
                                            v329 = sub_46EF4360ED20(env, 45875, v317);
                                        }
                                        hH.l[70] = v329;
                                        if (((int)(NativeSupport.raw(45876, v328))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v319 = NativeSupport.newString(stack);
                                            v328 = v319.intern();
                                            v321 = NewGlobalRef(v328);
                                            v328 = sub_46EF4360ED20(env, 45876, v321);
                                        }
                                        hH.l[71] = v328;
                                        if (((int)(NativeSupport.raw(45877, v327))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v323 = NativeSupport.newString(stack);
                                            v327 = v323.intern();
                                            v325 = NewGlobalRef(v327);
                                            v327 = sub_46EF4360ED20(env, 45877, v325);
                                        }
                                        hH.l[72] = v327;
                                        return;
                                    }
        }
                                // label LABEL_212:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v78 = NativeSupport.newString(stack);
                            v388 = v78.intern();
                            v80 = NewGlobalRef(v388);
                            v388 = sub_46EF4360ED20(env, 45783, v80);
                            if (hH.o != 0) {
                                // goto LABEL_54;
                            }
                        }
                        // goto LABEL_212;
                    }
                }
                // goto LABEL_212;
            }
        }
        // goto LABEL_212;
    }

    // native EA: 0x46ef3a094480  ((JJ)Ljava/lang/Class;)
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

        v53 = hH.a(arg0);
        v54 = v53;
        if (hH.l == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hH.l.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hH.l[0] == 0) || (v15 = hH.l[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hH.l[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hH.class == 0) {
            // goto LABEL_41;
        }
        if (hH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hH.o == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hH.class, hH.o);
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
        if (hH.class == 0) {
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
        if (hH.class == 0) {
            // goto LABEL_41;
        }
        if (hH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hH.class, hH.l);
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

    // native EA: 0x46ef3a08a500  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a08a980  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hH.class == 0) {
            // goto LABEL_4;
        }
        if (hH.a == 0) {
            // goto LABEL_4;
        }
        v30 = hH.a(arg0);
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
                if (hH.class == 0) {
                    // goto LABEL_4;
                }
                if (hH.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hH.b(v30);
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

    // native EA: 0x46ef3a08ad60  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hH.class == 0) {
            // goto LABEL_4;
        }
        if (hH.a == 0) {
            // goto LABEL_4;
        }
        v150 = hH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hH.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hH.l == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hH.l.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hH.l[0] != 0) {
            v16 = hH.l[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hH.o == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hH.o == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hH.o.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hH.o[0] != 0) {
                        v150 = hH.o[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hH.o[0] != 0) {
                            v150 = hH.o[0].substring(v151);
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
                            if (hH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hH.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hH.b(v150);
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
                            if (hH.o[0] != 0) {
                                v150 = hH.o[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hH.o[0] != 0) {
                                    v150 = hH.o[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hH.o[0] != 0) {
                                        v150 = hH.o[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hH.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hH.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hH.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hH.l == 0) {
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
                                                if (hH.l == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hH.l[(int)v151] = v124;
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
                                                        if (hH.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hH.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hH.b(v150);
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
                                            if (hH.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hH.o[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(45797, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 45797, v94);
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
                                                if (((int)(NativeSupport.raw(45802, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 45802, v148);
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
                                            if (hH.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hH.o[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hH.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hH.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hH.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hH.b(&0x13CF84549F750);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hH.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hH.class == 0) {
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
        v108 = hH.l[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hH.l[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hH.l[0].getKey();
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

    // native EA: 0x46ef3a08cd40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a08d4c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hH.class == 0) {
            // goto LABEL_4;
        }
        if (hH.a == 0) {
            // goto LABEL_4;
        }
        v37 = hH.a(arg0);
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
                if (hH.class == 0) {
                    // goto LABEL_4;
                }
                if (hH.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hH.b(v37);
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

    // native EA: 0x46ef3a08d920  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hH.class == 0) {
            // goto LABEL_4;
        }
        if (hH.a == 0) {
            // goto LABEL_4;
        }
        v315 = hH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hH.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hH.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hH.l.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hH.l[0] == 0) || (v16 = hH.l[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hH.l[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hH.l[0] != 0) {
                v315 = hH.l[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.o.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
        if (hH.class == 0) {
            // goto LABEL_4;
        }
        if (hH.b == 0) {
            // goto LABEL_4;
        }
        v315 = hH.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
                if (hH.class == 0) {
                    // goto LABEL_4;
                }
                if (hH.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hH.b(v315);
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
        if (hH.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hH.a == 0) {
                // goto LABEL_4;
            }
            v315 = hH.a(&AbstractMap.SimpleImmutableEntry.o[0]);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(45803, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 45803, v105);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hH.b(&0x13CF84549F750);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.o[0].getInterfaces();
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
                            if (hH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hH.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hH.b(v315);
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
                        if (hH.l == 0) {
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
                        if (hH.l == 0) {
                            // goto LABEL_289;
                        }
                        hH.l[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(45804, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 45804, v172);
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
                        if (((int)(NativeSupport.raw(45805, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 45805, v197);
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
                        if (hH.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hH.l[0].getName();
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
                        if (hH.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hH.l[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.o[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.o[0][0];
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
                                if (((int)(NativeSupport.raw(45811, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 45811, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.o[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.o[0].toString();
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
                        if (hH.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hH.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hH.b(&0x13CF84549F750);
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
            if (hH.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.l == 0) {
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
        if (Class.l == 0) {
            // goto LABEL_289;
        }
        Class.l[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a090e40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 65)) > 7) || (, !(_bittest(&133, (int)(v139 - 65))))) {
            if (((int)v139) != 254) {
                if (hH.class == 0) {
                    // goto LABEL_19;
                }
                if (hH.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hH.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hH.class, hH.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hH.l == 0) {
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
                v139 = NativeSupport.raw(a1, hH.class, hH.l);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hH.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hH.class, hH.a, arg4);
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
                                    if (v139 == 234) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 114) {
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
        if (hH.class == 0) {
            // goto LABEL_19;
        }
        if (hH.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hH.class, hH.c, arg4);
        v20 = env;
        if (hH.l == 0) {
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
        v139 = NativeSupport.raw(a1, hH.class, hH.l);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hH.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hH.class, hH.a, arg4);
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
                            case 254:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 72:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 67:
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
        if (((int)(NativeSupport.raw(45817, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 45817, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(45819, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 45819, v111);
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
        if (((int)(NativeSupport.raw(45821, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 45821, v114);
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

    // native EA: 0x46ef3a092c50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hH.a(arg0);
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

    // native EA: 0x46ef3a0932d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hH.class == 0) {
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
        if (hH.class == 0) {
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
        if (((int)(NativeSupport.raw(45852, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 45852, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(45853, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 45853, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(45855, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 45855, v79);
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
            super.<init>(v86, hH.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a094c60  (()V)
    // lift confidence: low
    private static void _20377d094c74c60d371668c3fb3704b9() {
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
            long v64;
            long v65;
            long v67;
            long v69;
            int v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v87;
            long v92;
            long v93;
            long v95;
            long v99;
            long v100;
            long v101;
            long v103;
            long v107;
            long v111;
            long v116;
            long v125;
            long v130;
            long v132;
            long v133;
            long v135;
            int v136;
            long v147;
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
            long v169;
            long v170;
            int v171;
            long v172;
            int v181;
            int v186;
            long v192;
            long v195;
            long v198;
            long v201;
            long v207;
            int v208;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            int v224;
            long v235;
            int v236;
            int v242;
            int v243;
            long v244;
            long v246;
            long v249;
            long v250;
            long v252;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v270;
            int v275;
            int v278;
            long v284;
            long v289;
            long v290;
            long v292;
            long v296;
            long v297;
            long v298;
            long v300;
            long v304;
            long v308;
            int v309;
            int v321;
            long v333;
            long v339;
            long v347;
            long v350;
            long v353;
            long v356;
            long v362;
            int v363;
            long v364;
            long v366;
            long v368;
            long v370;
            long v372;
            long v374;
            long v376;
            long v378;
            long v388;
            long v391;
            long v394;
            byte v400;
            byte v401;
            byte v402;
            long v417;
            long v419;
            long v420;
            long v422;
            long v423;
            long v424;
            long v425;
            long v426;
            long v427;
            long v428;
            long v429;
            long v430;
            long v431;
            long v432;
            long v433;
            long v444;
            long v453;
            long v454;
            long v475;
            int v476;
            long v494;
            int v495;
            long v497;
            int v498;
            Object[] v499 = new Object[2];
            Object[] v501 = new Object[2];
            Object[] v503 = new Object[2];
            Object[] v505 = new Object[2];
            Object[] v506 = new Object[4];
            Object[] v508 = new Object[4];
            Object[] v510 = new Object[4];
            Object[] v511 = new Object[6];
            Object[] v513 = new Object[77];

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
            // goto LABEL_407;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.az == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hH.class == 0) {
            // goto LABEL_4;
        }
        if (hH.a == 0) {
            // goto LABEL_4;
        }
        hH.a = odd.az(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (hH.l == 0) {
            // goto LABEL_4;
        }
        hH.l = new Object[(int)73];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (hH.o == 0) {
            // goto LABEL_4;
        }
        hH.o = new String[(int)73];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hH.a == 0) {
            // goto LABEL_4;
        }
        hH.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hH.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = hH.a ^ 0x36DDFF46CECB;
        if (((int)(NativeSupport.raw(45824, v433))) != 0) {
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
            v433 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v433);
            v24 = sub_46EF4360ED20(env, 45824, v44);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(45825, v432))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v432 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v432);
            v29 = sub_46EF4360ED20(env, 45825, v47);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(hH.a);
            v388 = (int)(((int)(v35 >>> 32)) >>> 32);
            v420 = (byte)v35;
            v388 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_410:
                // label LABEL_408:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v388);
            while (1) {
                v388 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_410;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v388);
                if (0 >= 0xFF) {
                    v497 = Cipher.getInstance(v24);
                    v498 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v498;
                } else {
                    v49 = 0 + 1;
                }
                if (8 == 64) {
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    v59 = new IvParameterSpec();
                    if (v59 != 0) {
                        if (v59 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v497 == 0) {
                            break;
                        }
                        v497.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v59);
                        if (((int)(NativeSupport.raw(45827, v431))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v76 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v431 = v76.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v78 = NewGlobalRef(v431);
                            v64 = sub_46EF4360ED20(env, 45827, v78);
                        }
                        if (((int)(NativeSupport.raw(45829, v430))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v79 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v430 = v79.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v81 = NewGlobalRef(v430);
                            v65 = sub_46EF4360ED20(env, 45829, v81);
                        }
                        if (v64 == 0) {
                            break;
                        }
                        v67 = v64.getBytes(v65);
                        if (v28 == 0) {
                            break;
                        }
                        v69 = v28.doFinal(v67);
                        if ((hH.a(v28.doFinal(v67))) == 0) {
                            break;
                        }
                        if (v49 == 255) {
                            v444 = *((&(-1)) + 1);
                        } else {
                            v75 = v49 + 1;
                        }
                        hH.c = v444;
                        v87 = new HashMap();
                        if (v87 != 0) {
                            if (v87 == 0) {
                                break;
                            }
                            super.<init>(13);
                            hH.j = v87;
                            if (((int)(NativeSupport.raw(45830, v429))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v93 = NativeSupport.newString(stack);
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v429 = v93.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v95 = NewGlobalRef(v429);
                                v92 = sub_46EF4360ED20(env, 45830, v95);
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
                            v99 = Cipher.getInstance(v92);
                            if (((int)(NativeSupport.raw(45832, v428))) != 0) {
                            } else {
                                __rdtsc();
                                v101 = NativeSupport.newString(&4522052);
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.intern == 0) {
                                    // goto LABEL_4;
                                }
                                v428 = v101.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v103 = NewGlobalRef(v428);
                                v100 = sub_46EF4360ED20(env, 45832, v103);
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
                            v107 = new byte[8];
                            if (v107 == 0) {
                                // goto LABEL_4;
                            }
                            v388 = __PAIR64__((int)(v35 >>> 32), v420);
                            if ((((int)0) >= v107.length) || (((int)0) < 0)) {
                                // goto LABEL_410;
                            }
                            NativeSupport.setByteArrayRegion(v107, (int)0, 1, v388);
                            while (1) {
                                v116 = ((long)(v23 << 8)) >> 56;
                                v388 = (int)(((int)(v116 >>> 32)) >>> 32);
                                v388 = (byte)v116;
                                if (v107 == 0) {
                                    // goto LABEL_407;
                                }
                                if ((((int)1) >= v107.length) || (((int)1) < 0)) {
                                    // goto LABEL_410;
                                }
                                NativeSupport.setByteArrayRegion(v107, (int)1, 1, v388);
                                if (v75 >= 0xFF) {
                                    v494 = Cipher.getInstance(v92);
                                    v495 = SecretKeyFactory.getInstance(v100);
                                    SecretKeyFactory.getInstance(v100) = v495;
                                } else {
                                    ++v75;
                                }
                                v111 = 8 + 8;
                                v394 = 0;
                                if (v111 == 64) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v107 == 0) {
                                        // goto LABEL_407;
                                    }
                                    super.<init>(v107);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.generateSecret == 0) {
                                        // goto LABEL_4;
                                    }
                                    if ((SecretKeyFactory.getInstance(v100)) == 0) {
                                        // goto LABEL_407;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v125 = new IvParameterSpec();
                                    if (v125 == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v125 == 0) {
                                        // goto LABEL_407;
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
                                    if (v494 == 0) {
                                        // goto LABEL_407;
                                    }
                                    v494.init(2, SecretKeyFactory.getInstance(v100).generateSecret(v107), v125);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v130 = new long[36];
                                    if (v130 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(45833, v427))) != 0) {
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
                                        v133 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v427 = v133.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v135 = NewGlobalRef(v427);
                                        v132 = sub_46EF4360ED20(env, 45833, v135);
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v136 = sub_46EF4360F510(env, v132);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_178:
                                    v391 = v136;
                                    v394 = 8;
                                    if (self.substring == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v132 == 0) {
                                        // goto LABEL_407;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(45843, v426))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v426 = v148.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v150 = NewGlobalRef(v426);
                                        v147 = sub_46EF4360ED20(env, 45843, v150);
                                    }
                                    if (self.getBytes == 0) {
                                        // goto LABEL_4;
                                    }
                                    if ((v132.substring(0, 8)) != 0) {
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v152 = v132.substring(0, 8).getBytes(v147);
                                        if (v152 != 0) {
                                            if ((((int)0) < v152.length) && (((int)0) >= 0)) {
                                                v154 = GetPrimitiveArrayCritical(v152, 0);
                                                ReleasePrimitiveArrayCritical(v152, v154, 2);
                                                if ((((int)1) < v152.length) && (((int)1) >= 0)) {
                                                    v156 = GetPrimitiveArrayCritical(v152, 0);
                                                    ReleasePrimitiveArrayCritical(v152, v156, 2);
                                                    if ((((int)2) < v152.length) && (((int)2) >= 0)) {
                                                        v158 = GetPrimitiveArrayCritical(v152, 0);
                                                        ReleasePrimitiveArrayCritical(v152, v158, 2);
                                                        if ((((int)3) < v152.length) && (((int)3) >= 0)) {
                                                            v160 = GetPrimitiveArrayCritical(v152, 0);
                                                            ReleasePrimitiveArrayCritical(v152, v160, 2);
                                                            if ((((int)4) < v152.length) && (((int)4) >= 0)) {
                                                                v162 = GetPrimitiveArrayCritical(v152, 0);
                                                                ReleasePrimitiveArrayCritical(v152, v162, 2);
                                                                if ((((int)5) < v152.length) && (((int)5) >= 0)) {
                                                                    v164 = GetPrimitiveArrayCritical(v152, 0);
                                                                    ReleasePrimitiveArrayCritical(v152, v164, 2);
                                                                    if ((((int)6) < v152.length) && (((int)6) >= 0)) {
                                                                        v166 = GetPrimitiveArrayCritical(v152, 0);
                                                                        ReleasePrimitiveArrayCritical(v152, v166, 2);
                                                                        if ((((int)7) < v152.length) && (((int)7) >= 0)) {
                                                                            v168 = GetPrimitiveArrayCritical(v152, 0);
                                                                            ReleasePrimitiveArrayCritical(v152, v168, 2);
                                                                            v169 = LOBYTE(*(v168 + ((int)7)));
                                                                            v170 = new byte[8];
                                                                            if (v170 == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v171 = 0 + 1;
                                                                            while (1) {
                                                                                v419 = v394;
                                                                                v417 = v391;
                                                                                v394 = v394;
                                                                                v388 = (int)(SHIBYTE(v169));
                                                                                v186 = jni_558(env);
                                                                                if (((int)0) >= v186) {
                                                                                    break;
                                                                                }
                                                                                if (((int)0) < 0) {
                                                                                    break;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v170, (int)0, 1, v388, String.class);
                                                                                v388 = (int)(SBYTE6(v169));
                                                                                if (((int)1) >= v170.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)1) < 0) {
                                                                                    break;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v170, (int)1, 1, v388);
                                                                                v388 = (int)(SBYTE5(v169));
                                                                                if (((int)2) >= v170.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)2) < 0) {
                                                                                    break;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v170, (int)2, 1, v388);
                                                                                v192 = (int)(v169 >>> 32);
                                                                                v192 = SBYTE4(v169);
                                                                                if (((int)3) >= v170.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)3) < 0) {
                                                                                    break;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v170, (int)3, 1, v192);
                                                                                v195 = v169 >> 24;
                                                                                v195 = SBYTE3(v169);
                                                                                if (((int)4) >= v170.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)4) < 0) {
                                                                                    break;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v170, (int)4, 1, v195);
                                                                                v198 = v169 >> 16;
                                                                                v198 = SBYTE2(v169);
                                                                                if (((int)5) >= v170.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)5) < 0) {
                                                                                    break;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v170, (int)5, 1, v198);
                                                                                v201 = v169 >> 8;
                                                                                v201 = SBYTE1(v169);
                                                                                if (((int)6) >= v170.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)6) < 0) {
                                                                                    break;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v170, (int)6, 1, v201);
                                                                                v388 = (int)(((int)(v169 >>> 32)) >>> 32);
                                                                                v388 = (byte)v169;
                                                                                if ((((int)7) >= v170.length) || (((int)7) < 0)) {
                                                                                    break;
                                                                                }
                                                                                NativeSupport.setByteArrayRegion(v170, (int)7, 1, v388);
                                                                                if (Cipher.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.doFinal == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v99 == 0) {
                                                                                    // goto LABEL_407;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v207 = v99.doFinal(v170);
                                                                                if ((v99.doFinal(v170)) == 0) {
                                                                                    // goto LABEL_407;
                                                                                }
                                                                                v208 = v99.doFinal(v170).length;
                                                                                if (((int)0) >= v208) {
                                                                                    break;
                                                                                }
                                                                                if (((int)0) < 0) {
                                                                                    break;
                                                                                }
                                                                                v209 = GetPrimitiveArrayCritical(v207, 0);
                                                                                ReleasePrimitiveArrayCritical(v207, v209, 2);
                                                                                if (((int)1) >= v207.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)1) < 0) {
                                                                                    break;
                                                                                }
                                                                                v211 = GetPrimitiveArrayCritical(v207, 0);
                                                                                ReleasePrimitiveArrayCritical(v207, v211, 2);
                                                                                if (((int)2) >= v207.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)2) < 0) {
                                                                                    break;
                                                                                }
                                                                                v213 = GetPrimitiveArrayCritical(v207, 0);
                                                                                ReleasePrimitiveArrayCritical(v207, v213, 2);
                                                                                if (((int)3) >= v207.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)3) < 0) {
                                                                                    break;
                                                                                }
                                                                                v215 = GetPrimitiveArrayCritical(v207, 0);
                                                                                ReleasePrimitiveArrayCritical(v207, v215, 2);
                                                                                if (((int)4) >= v207.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)4) < 0) {
                                                                                    break;
                                                                                }
                                                                                v217 = GetPrimitiveArrayCritical(v207, 0);
                                                                                ReleasePrimitiveArrayCritical(v207, v217, 2);
                                                                                if (((int)5) >= v207.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)5) < 0) {
                                                                                    break;
                                                                                }
                                                                                v219 = GetPrimitiveArrayCritical(v207, 0);
                                                                                ReleasePrimitiveArrayCritical(v207, v219, 2);
                                                                                if (((int)6) >= v207.length) {
                                                                                    break;
                                                                                }
                                                                                if (((int)6) < 0) {
                                                                                    break;
                                                                                }
                                                                                v221 = GetPrimitiveArrayCritical(v207, 0);
                                                                                ReleasePrimitiveArrayCritical(v207, v221, 2);
                                                                                if ((((int)7) >= v207.length) || (((int)7) < 0)) {
                                                                                    break;
                                                                                }
                                                                                v223 = GetPrimitiveArrayCritical(v207, 0);
                                                                                ReleasePrimitiveArrayCritical(v207, v223, 2);
                                                                                if (((int)v394) >= 0xFF) {
                                                                                } else {
                                                                                    v224 = v394 + 1;
                                                                                }
                                                                                v394 = v224;
                                                                                if (((int)(LOBYTE(*(v168 + ((int)7))))) != 0) {
                                                                                    if (v130 == 0) {
                                                                                        // goto LABEL_407;
                                                                                    }
                                                                                    if ((((int)0) >= v130.length) || (((int)0) < 0)) {
                                                                                        // goto LABEL_410;
                                                                                    }
                                                                                    v454 = LOBYTE(*(v168 + ((int)7)));
                                                                                    SetLongArrayRegion(v130, (int)0, 1, v454, Cipher.class);
                                                                                    if (((int)v419) < ((int)v417)) {
                                                                                        if (((int)v394) == 255) {
                                                                                        } else {
                                                                                            v275 = v394 + 1;
                                                                                        }
                                                                                        v278 = v419 + 8;
                                                                                        // goto LABEL_178;
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    if (((int)(NativeSupport.raw(45845, v425))) != 0) {
                                                                                    } else {
                                                                                        __rdtsc();
                                                                                        __rdtsc();
                                                                                        __rdtsc();
                                                                                        __rdtsc();
                                                                                        v244 = NativeSupport.newString(stack);
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.intern == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v425 = v244.intern();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v246 = NewGlobalRef(v425);
                                                                                        v235 = sub_46EF4360ED20(env, 45845, v246);
                                                                                    }
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v242 = sub_46EF4360F510(env, v235);
                                                                                } else {
                                                                                    if ((sub_46EF4360F510(env, v235)) == 0) {
                                                                                        // goto LABEL_407;
                                                                                    }
                                                                                    v236 = sub_46EF4360F510(env, v235).length;
                                                                                    if ((((int)v235) >= v236) || (((int)v235) < 0)) {
                                                                                        // goto LABEL_410;
                                                                                    }
                                                                                    v453 = v419 + 8;
                                                                                    SetLongArrayRegion(v130, (int)v235, 1, v453, String.class);
                                                                                    if (((int)v419) >= ((int)v417)) {
                                                                                        if (hH.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (hH.g == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        hH.g = v69;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (ConcurrentHashMap.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v284 = new ConcurrentHashMap();
                                                                                        if (v284 == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self. >= init>) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v284 == 0) {
                                                                                            // goto LABEL_407;
                                                                                        }
                                                                                        super.<init>();
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (hH.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (hH.h == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        hH.h = v284;
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(45849, v423))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v290 = NativeSupport.newString(stack);
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v423 = v290.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v292 = NewGlobalRef(v423);
                                                                                            v289 = sub_46EF4360ED20(env, 45849, v292);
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
                                                                                        v296 = Cipher.getInstance(v289);
                                                                                        if (((int)(NativeSupport.raw(45850, v422))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            v298 = NativeSupport.newString(&4522052);
                                                                                            if (String.class == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v422 = v298.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v300 = NewGlobalRef(v422);
                                                                                            v297 = sub_46EF4360ED20(env, 45850, v300);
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
                                                                                        v304 = new byte[8];
                                                                                        if (v304 == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v388 = __PAIR64__((int)(v35 >>> 32), v420);
                                                                                        if ((((int)0) >= v304.length) || (((int)0) < 0)) {
                                                                                            // goto LABEL_410;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v304, (int)0, 1, v388);
                                                                                        while (1) {
                                                                                            v417 = 1;
                                                                                            v388 = (int)((byte)(((long)(v23 << 8)) >> 56));
                                                                                            if (v304 == 0) {
                                                                                                // goto LABEL_407;
                                                                                            }
                                                                                            if ((((int)1) >= v304.length) || (((int)1) < 0)) {
                                                                                                // goto LABEL_410;
                                                                                            }
                                                                                            NativeSupport.setByteArrayRegion(v304, (int)1, 1, v388);
                                                                                            if (v394 >= 0xFF) {
                                                                                                v475 = Cipher.getInstance(v289);
                                                                                                v476 = SecretKeyFactory.getInstance(v297);
                                                                                                SecretKeyFactory.getInstance(v297) = v476;
                                                                                            } else {
                                                                                                v321 = v394 + 1;
                                                                                            }
                                                                                            v309 = v417 + 1;
                                                                                            v308 = 8 + 8;
                                                                                            if (v308 == 64) {
                                                                                                if (DESKeySpec.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (self. >= init>) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v304 == 0) {
                                                                                                    // goto LABEL_407;
                                                                                                }
                                                                                                super.<init>(v304);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (SecretKeyFactory.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.generateSecret == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if ((SecretKeyFactory.getInstance(v297)) == 0) {
                                                                                                    // goto LABEL_407;
                                                                                                }
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (IvParameterSpec.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v333 = new IvParameterSpec();
                                                                                                if (v333 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                // goto LABEL_4;
                                                                                                if (IvParameterSpec.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self. >= init>) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v333 == 0) {
                                                                                                    // goto LABEL_407;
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
                                                                                                if (v475 == 0) {
                                                                                                    // goto LABEL_407;
                                                                                                }
                                                                                                v475.init(2, SecretKeyFactory.getInstance(v297).generateSecret(v304), v333);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v339 = new byte[8];
                                                                                                if (v339 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)0) >= v339.length) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                if (((int)0) < 0) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                v402 = (int)(SHIBYTE(0xDFFBB287B7606B20));
                                                                                                NativeSupport.setByteArrayRegion(v339, (int)0, 1, v402, Cipher.class);
                                                                                                if (((int)1) >= v339.length) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                if (((int)1) < 0) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                v401 = (int)(SBYTE6(0xDFFBB287B7606B20));
                                                                                                NativeSupport.setByteArrayRegion(v339, (int)1, 1, v401);
                                                                                                if (((int)2) >= v339.length) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                if (((int)2) < 0) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                v400 = (int)(SBYTE5(0xDFFBB287B7606B20));
                                                                                                NativeSupport.setByteArrayRegion(v339, (int)2, 1, v400);
                                                                                                v347 = (int)(0xDFFBB287B7606B20 >>> 32);
                                                                                                v347 = SBYTE4(0xDFFBB287B7606B20);
                                                                                                if (((int)3) >= v339.length) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                if (((int)3) < 0) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v339, (int)3, 1, v347);
                                                                                                v350 = 0xDFFBB287B7606B20 >> 24;
                                                                                                v350 = SBYTE3(0xDFFBB287B7606B20);
                                                                                                if (((int)4) >= v339.length) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                if (((int)4) < 0) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v339, (int)4, 1, v350);
                                                                                                v353 = 0xDFFBB287B7606B20 >> 16;
                                                                                                v353 = SBYTE2(0xDFFBB287B7606B20);
                                                                                                if (((int)5) >= v339.length) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                if (((int)5) < 0) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v339, (int)5, 1, v353);
                                                                                                v356 = 0xDFFBB287B7606B20 >> 8;
                                                                                                v356 = SBYTE1(0xDFFBB287B7606B20);
                                                                                                if (((int)6) >= v339.length) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                if (((int)6) < 0) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v339, (int)6, 1, v356);
                                                                                                if ((((int)7) >= v339.length) || (((int)7) < 0)) {
                                                                                                    // goto LABEL_410;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v339, (int)7, 1, &0xDFFBB287B7606B20);
                                                                                                if (Cipher.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.doFinal == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v296 == 0) {
                                                                                                    // goto LABEL_407;
                                                                                                }
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v362 = v296.doFinal(v339);
                                                                                                if ((v296.doFinal(v339)) == 0) {
                                                                                                    // goto LABEL_407;
                                                                                                }
                                                                                                v363 = v296.doFinal(v339).length;
                                                                                                if ((((int)0) < v363) && (((int)0) >= 0)) {
                                                                                                    v364 = GetPrimitiveArrayCritical(v362, 0);
                                                                                                    ReleasePrimitiveArrayCritical(v362, v364, 2);
                                                                                                    if ((((int)1) < v362.length) && (((int)1) >= 0)) {
                                                                                                        v366 = GetPrimitiveArrayCritical(v362, 0);
                                                                                                        ReleasePrimitiveArrayCritical(v362, v366, 2);
                                                                                                        if ((((int)2) < v362.length) && (((int)2) >= 0)) {
                                                                                                            v368 = GetPrimitiveArrayCritical(v362, 0);
                                                                                                            ReleasePrimitiveArrayCritical(v362, v368, 2);
                                                                                                            if ((((int)3) < v362.length) && (((int)3) >= 0)) {
                                                                                                                v370 = GetPrimitiveArrayCritical(v362, 0);
                                                                                                                ReleasePrimitiveArrayCritical(v362, v370, 2);
                                                                                                                if ((((int)4) < v362.length) && (((int)4) >= 0)) {
                                                                                                                    v372 = GetPrimitiveArrayCritical(v362, 0);
                                                                                                                    ReleasePrimitiveArrayCritical(v362, v372, 2);
                                                                                                                    if ((((int)5) < v362.length) && (((int)5) >= 0)) {
                                                                                                                        v374 = GetPrimitiveArrayCritical(v362, 0);
                                                                                                                        ReleasePrimitiveArrayCritical(v362, v374, 2);
                                                                                                                        if ((((int)6) < v362.length) && (((int)6) >= 0)) {
                                                                                                                            v376 = GetPrimitiveArrayCritical(v362, 0);
                                                                                                                            ReleasePrimitiveArrayCritical(v362, v376, 2);
                                                                                                                            if ((((int)7) < v362.length) && (((int)7) >= 0)) {
                                                                                                                                v378 = GetPrimitiveArrayCritical(v362, 0);
                                                                                                                                ReleasePrimitiveArrayCritical(v362, v378, 2);
                                                                                                                                if ((v321 - 255) <= 0xFFFFFEFF) {
                                                                                                                                }
                                                                                                                                hH.k = 0xDFFBB287B7606B20;
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                // goto LABEL_410;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (((int)v99) == 255) {
                                                                                    } else {
                                                                                        v243 = v99 + 1;
                                                                                    }
                                                                                }
                                                                                v417 = v243;
                                                                                v391 = v69;
                                                                                v181 = v28 + 8;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.substring == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (v132 == 0) {
                                                                                    // goto LABEL_407;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (((int)(NativeSupport.raw(45847, v424))) != 0) {
                                                                                } else {
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    __rdtsc();
                                                                                    v250 = NativeSupport.newString(stack);
                                                                                    if (self.intern == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v424 = v250.intern();
                                                                                    if (NativeSupport.hasException()) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v252 = NewGlobalRef(v424);
                                                                                    v249 = sub_46EF4360ED20(env, 45847, v252);
                                                                                }
                                                                                if (self.getBytes == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if ((v132.substring(v28, v181)) == 0) {
                                                                                    // goto LABEL_407;
                                                                                }
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v152 = v132.substring(v28, v181).getBytes(v249);
                                                                                if (v152 == 0) {
                                                                                    // goto LABEL_407;
                                                                                }
                                                                                if (((int)0) >= v152.length) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                if (((int)0) < 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v255 = GetPrimitiveArrayCritical(v152, 0);
                                                                                ReleasePrimitiveArrayCritical(v152, v255, 2);
                                                                                if (((int)1) >= v152.length) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                if (((int)1) < 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v257 = GetPrimitiveArrayCritical(v152, 0);
                                                                                ReleasePrimitiveArrayCritical(v152, v257, 2);
                                                                                if (((int)2) >= v152.length) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                if (((int)2) < 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v259 = GetPrimitiveArrayCritical(v152, 0);
                                                                                ReleasePrimitiveArrayCritical(v152, v259, 2);
                                                                                if (((int)3) >= v152.length) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                if (((int)3) < 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v261 = GetPrimitiveArrayCritical(v152, 0);
                                                                                ReleasePrimitiveArrayCritical(v152, v261, 2);
                                                                                if (((int)4) >= v152.length) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                if (((int)4) < 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v263 = GetPrimitiveArrayCritical(v152, 0);
                                                                                ReleasePrimitiveArrayCritical(v152, v263, 2);
                                                                                if (((int)5) >= v152.length) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                if (((int)5) < 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v265 = GetPrimitiveArrayCritical(v152, 0);
                                                                                ReleasePrimitiveArrayCritical(v152, v265, 2);
                                                                                if (((int)6) >= v152.length) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                if (((int)6) < 0) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v267 = GetPrimitiveArrayCritical(v152, 0);
                                                                                ReleasePrimitiveArrayCritical(v152, v267, 2);
                                                                                if ((((int)7) >= v152.length) || (((int)7) < 0)) {
                                                                                    // goto LABEL_410;
                                                                                }
                                                                                v269 = GetPrimitiveArrayCritical(v152, 0);
                                                                                ReleasePrimitiveArrayCritical(v152, v269, 2);
        // [invalid target] (int)((LOWORD(*(v267 + ((int)6)))) << 8) = (LOBYTE(*(v269 + ((int)7)))) | ((int)((int)((LOWORD(*(v267 + ((int)6)))) << 8)));
                                                                                v270 = (int)((LOWORD(*(v267 + ((int)6)))) << 8);
                                                                                v172 = new byte[8];
                                                                                v171 = v321 + 1;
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
                                            // goto LABEL_410;
                                        }
                                    }
                                    // goto LABEL_407;
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_407:
            // goto LABEL_408;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
