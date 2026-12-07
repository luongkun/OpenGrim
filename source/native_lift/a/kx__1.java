package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/kx
public class kx {

    public static int j; // I
    private j4 S; // La/j4;
    private jB h; // La/jB;
    private jB l; // La/jB;
    private boolean d; // Z
    private int k; // I
    private int n; // I
    private static String[] J; // [Ljava/lang/String;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public kx() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bc1cf10  ((IILa/CFP;)V)
    // lift confidence: low
    public void Z(int arg0, int arg1, CFP arg2) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticBooleanMethodA x1, CallVoidMethodA x1, ExceptionCheck x332, ExceptionClear x35, ExceptionOccurred x64, GetBooleanField x2, GetIntField x2, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x85, IsInstanceOf x26, NewGlobalRef x30, NewObjectArray x122, NewStringUTF x61, PopLocalFrame x1, SetBooleanField x1, SetIntField x2, SetObjectArrayElement x348, SetO
        return;
    }

    // native EA: 0x46ef3bc30ac0  ((La/yV;)La/Vl;)
    // lift confidence: low
    public Vl w(yV arg0) {
        // assembly fallback; JNI calls observed: AllocObject x2, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x2, CallStaticBooleanMethodA x3, ExceptionCheck x344, ExceptionClear x39, ExceptionOccurred x62, GetBooleanField x1, GetIntField x2, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x91, IsInstanceOf x25, NewGlobalRef x32, NewObjectArray x129, NewStringUTF x64, PopLocalFrame x2, SetObjectArrayElement x380, Throw x17, Th
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3bc45240  (()V)
    // lift confidence: medium
    public void n() {
            long v10;
            long v15;
            long v16;
            long v23;
            long v28;
            long v29;
            long v37;
            long v42;
            long v43;
            long v48;
            long v52;
            long v56;
            long v60;
            int v62;
            long v67;
            long v69;
            long v75;
            long v83;
            long v86;
            long v95;
            long v97;
            long v103;
            long v106;
            long v108;
            long v111;
            long v116;
            long v125;
            long v128;
            long v136;
            long v138;
            long v144;
            long v148;
            long v151;
            long v156;
            long v162;
            long v165;
            long v174;
            long v176;
            long v182;
            long v184;
            long v186;
            long v194;
            long v204;
            long v211;
            long v213;
            long v217;
            long v226;
            long v227;
            long v229;

        if (((int)(NativeSupport.raw(31593, v226))) == 0) {
            v67 = Object.lookup();
            return;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v75 = MethodType.methodType();
            return;
            v67.findStatic();
            v83 = new Class[3];
            v86 = env;
            NativeSupport.raw(a1, v83, 0, Object.class);
            v83[1] = Long.TYPE;
            v83[2] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v67;
            v97[1] = "G";
            v97[2] = v95;
            v226 = InternalUtil.invokeMethodHandle();
            v226 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v226);
            v226 = sub_46EF4360ED20(a1, 31593, v103);
        }
        v10 = new Object[3];
        v10[0] = self.S;
        v15 = Long.valueOf();
        v10[1] = v15;
        v16 = Long.valueOf();
        v10[2] = v16;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31595, v226))) == 0) {
            v106 = Object.lookup();
            return;
            v108 = new Class[3];
            v111 = env;
            NativeSupport.raw(a1, v108, 0, MethodHandles.Lookup.class);
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v116 = MethodType.methodType();
            v106.findStatic();
            v125 = new Class[3];
            v128 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            v125[1] = Long.TYPE;
            v125[2] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v106;
            v138[1] = "G";
            v138[2] = v136;
            v226 = InternalUtil.invokeMethodHandle();
            v226 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v226);
            v226 = sub_46EF4360ED20(a1, 31595, v144);
        }
        v23 = new Object[3];
        v23[0] = self.h;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31596, v226))) == 0) {
            v227 = Object.lookup();
            return;
            v148 = new Class[3];
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            v148[1] = String.class;
            v148[2] = MethodType.class;
            v156 = MethodType.methodType();
            return;
            v229 = v227.findStatic();
            v162 = new Class[3];
            v165 = env;
            NativeSupport.raw(a1, v162, 0, Object.class);
            v162[1] = Long.TYPE;
            v162[2] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v227;
            v176[1] = "G";
            v176[2] = v174;
            v226 = InternalUtil.invokeMethodHandle();
            v226 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v226);
            v226 = sub_46EF4360ED20(a1, 31596, v182);
        }
        v37 = new Object[3];
        v37[0] = self.l;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31598, v226))) == 0) {
            v184 = Object.lookup();
            return;
            v186 = new Class[3];
            v186[0] = MethodHandles.Lookup.class;
            v186[1] = String.class;
            v186[2] = MethodType.class;
            v194 = MethodType.methodType();
            v227 = v184.findStatic();
            v204 = new Class[2];
            v204[0] = Integer.TYPE;
            v204[1] = Long.TYPE;
            v211 = MethodType.methodType();
            v213 = new Object[3];
            v213[0] = v184;
            v213[1] = "u";
            v213[2] = v211;
            v226 = InternalUtil.invokeMethodHandle();
            v226 = InternalUtil.spreadOf();
            v217 = NewGlobalRef(v226);
            v226 = sub_46EF4360ED20(a1, 31598, v217);
        }
        v48 = new Object[2];
        v52 = Integer.valueOf();
        v48[0] = v52;
        v56 = Long.valueOf();
        v48[1] = v56;
        v60 = InternalUtil.invokeSpread();
        v62 = v60.intValue();
        self.d = v62;
    }

    // native EA: 0x46ef3bc479a0  ((JLa/yV;)V)
    // lift confidence: low
    private void o(long arg0, yV arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v27;
            long v29;
            long v35;
            long v37;
            long v39;
            long v42;
            long v45;
            long v50;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v74;
            long v76;
            long v78;
            long v84;
            long v85;
            long v86;
            long v91;
            long v92;
            long v98;
            long v123;
            long v147;
            long v154;
            long v156;
            long v162;
            long v164;
            long v170;
            long v171;
            long v176;
            long v181;
            long v184;
            long v190;
            long v198;
            long v199;
            long v204;
            long v209;
            long v211;
            long v217;
            long v219;
            long v268;
            long v269;
            long v274;
            long v294;
            long v300;
            long v304;
            long v306;
            long v312;
            long v313;
            long v314;

        if (((int)(NativeSupport.raw(31600, v312))) == 0) {
            v313 = Object.lookup();
            return;
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v313 = v313.findStatic();
            return;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v313;
            v65[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v65[2] = v63;
            v312 = InternalUtil.invokeMethodHandle();
            v312 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v312);
            v312 = sub_46EF4360ED20(a1, 31600, v71);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self == 0) {
            v24 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_174;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_118;
            }
        }
        if (kx.class == 0) {
            // goto LABEL_118;
        }
        v24 = env;
        if (self.S == 0) {
            // label LABEL_174:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_175;
        }
        v25 = NativeSupport.raw(a1, self, self.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (((int)(NativeSupport.raw(31613, v312))) != 0) {
            // label LABEL_22:
            v27 = env;
            v29 = NativeSupport.raw(a1, 5, Object.class, 0);
            v29[0] = v25;
            v35 = Long.valueOf();
            v29[1] = v35;
            v37 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_27:
                v39 = NativeSupport.raw(a1);
                // goto LABEL_175;
            }
            NativeSupport.raw(a1, v29, 2, arg1);
            v268 = Long.valueOf();
            v29[3] = v268;
            v269 = Long.valueOf();
            v29[4] = v269;
            InternalUtil.invokeSpread();
            v274 = env;
            if (NativeSupport.hasException()) {
                v39 = NativeSupport.raw(a1);
                // goto LABEL_175;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return;
            }
            // label LABEL_118:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_175;
            // label LABEL_219:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_175;
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        if (lookup == 0) {
            // goto LABEL_118;
        }
        v147 = Object.lookup();
        // goto LABEL_118;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_219;
        }
        v184 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v184, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_219;
        }
        NativeSupport.raw(a1, v184, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_118;
        }
        v190 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (kx.class == 0) {
            // goto LABEL_118;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_118;
        }
        v123 = env;
        v306 = NativeSupport.raw(a1, aBxes);
        v314 = v147.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (Object.class == 0) {
            // goto LABEL_118;
        }
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_219;
        }
        v198 = NativeSupport.raw(a1, 5, Class.class, 0, v306, v190);
        v199 = env;
        NativeSupport.raw(a1, v198, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_118;
        }
        v24 = env;
        v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v198[1] = v204;
        v198[2] = Object.class;
        v198[3] = Long.TYPE;
        v198[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_118;
        }
        v209 = MethodType.methodType();
        v37 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_27;
        }
        v211 = NativeSupport.raw(a1, 3, Object.class, 0, v198);
        v211[0] = v147;
        v211[1] = "G";
        v211[2] = v209;
        if (InternalUtil.class == 0) {
            // goto LABEL_118;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_118;
        }
        v312 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_118;
        }
        v312 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_118;
        }
        v217 = NewGlobalRef(v312);
        v312 = sub_46EF4360ED20(a1, 31613, v217);
        // goto LABEL_22;
        // goto LABEL_174;
        // label LABEL_237:
        v39 = NativeSupport.raw(a1);
        // label LABEL_175:
        v219 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v39, Pl.class)) != 0) {
                // goto LABEL_177;
            }
        } else {
            NativeSupport.raw(a1);
        }
        // label LABEL_190:
        Throw(v39);
        return;
        if (kx.class == 0) {
            // goto LABEL_76;
        }
        v73 = env;
        v74 = NativeSupport.raw(a1, self, self.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (((int)(NativeSupport.raw(31606, v312))) != 0) {
            // goto LABEL_59;
        }
        if (Object.class == 0) {
            // goto LABEL_76;
        }
        if (lookup == 0) {
            // goto LABEL_76;
        }
        v154 = Object.lookup();
        // goto LABEL_76;
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_148;
        }
        v156 = NativeSupport.raw(a1, 3, Class.class, 0);
        v76 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_148;
        }
        NativeSupport.raw(a1, v156, 0, MethodHandles.Lookup.class);
        v76 = env;
        if (String.class == 0) {
            // goto LABEL_148;
        }
        NativeSupport.raw(a1, v156, 1, String.class);
        v76 = env;
        if (MethodType.class == 0) {
            // goto LABEL_148;
        }
        NativeSupport.raw(a1, v156, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_76;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        // goto LABEL_76;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_76;
        }
        v164 = env;
        if (self.findStatic == 0) {
            v92 = NativeSupport.raw(a1);
            // label LABEL_77:
            v98 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_190;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                if ((v92 instanceof Pl) == 0) {
                    // goto LABEL_190;
                }
                // goto LABEL_177;
            }
            // goto LABEL_79;
        }
        v304 = NativeSupport.raw(a1, aBxes);
        v314 = v154.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (Object.class == 0) {
            // goto LABEL_76;
        }
        v76 = env;
        if (Class.class == 0) {
            // goto LABEL_148;
        }
        v170 = NativeSupport.raw(a1, 4, Class.class, 0, v304, v162);
        v171 = env;
        NativeSupport.raw(a1, v170, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        v73 = env;
        v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v170[1] = v176;
        v170[2] = Long.TYPE;
        v170[3] = Long.TYPE;
        v181 = MethodType.methodType();
        v76 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_148:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_77;
        }
        v294 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
        v294[0] = v154;
        v294[1] = "G";
        v294[2] = v181;
        v312 = InternalUtil.invokeMethodHandle();
        v312 = InternalUtil.spreadOf();
        v300 = NewGlobalRef(v312);
        v312 = sub_46EF4360ED20(a1, 31606, v300);
        // label LABEL_59:
        v76 = env;
        v78 = NativeSupport.raw(a1, 4, Object.class, 0);
        v78[0] = v74;
        v84 = Long.valueOf();
        v78[1] = v84;
        v85 = Long.valueOf();
        v78[2] = v85;
        v86 = Long.valueOf();
        v78[3] = v86;
        InternalUtil.invokeSpread();
        v91 = env;
        if (NativeSupport.hasException()) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_77;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return;
        }
        // goto LABEL_76;
        // goto LABEL_148;
        // label LABEL_76:
        v92 = NativeSupport.exceptionOccurred();
        // goto LABEL_77;
        v92 = NativeSupport.raw(a1);
        // goto LABEL_77;
    }

    // native EA: 0x46ef3bc4ab10  ((La/yV;)Z)
    // lift confidence: low
    private static boolean s(yV arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x144, ExceptionClear x158, ExceptionOccurred x155, GetStaticLongField x1, GetStaticObjectField x38, IsInstanceOf x275, NewGlobalRef x14, NewObjectArray x56, NewStringUTF x28, PopLocalFrame x1, SetObjectArrayElement x166, Throw x4, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3bc571a0  ((La/jB;JLa/yV;)Z)
    // lift confidence: low
    private static boolean lambda$moved$0(jB arg0, long arg1, yV arg2) {
            long v9;
            long v14;
            long v15;
            long v20;
            long v21;
            long v27;
            long v28;
            long v29;
            long v33;
            long v36;
            long v39;
            long v47;
            long v51;
            long v57;
            long v60;
            long v62;
            long v68;
            long v70;
            long v71;
            long v73;
            long v79;
            long v83;
            long v88;
            long v90;
            long v97;
            long v102;
            long v104;
            long v110;
            long v113;
            long v115;
            long v121;
            long v122;
            long v126;
            long v127;
            long v131;
            long v133;
            long v140;
            long v145;
            long v148;
            long v156;
            long v158;
            long v164;
            long v172;
            long v174;

        if (((int)(NativeSupport.raw(31633, v172))) == 0) {
            v36 = Object.lookup();
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v47 = MethodType.methodType();
            v174 = v36.findStatic();
            return false;
            v51 = new Class[2];
            v57 = GetStaticObjectField(Long.class);
            v51[0] = v57;
            v51[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v36;
            v62[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v62[2] = v60;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 31633, v68);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31635, v172))) != 0) {
            // label LABEL_16:
            v20 = env;
            v21 = NativeSupport.raw(a1, 4, Object.class, 0, v9);
            v21[0] = arg0;
            v27 = Long.valueOf();
            v21[1] = v27;
            v28 = Long.valueOf();
            v21[2] = v28;
            v29 = Long.valueOf();
            v21[3] = v29;
            v33 = InternalUtil.invokeSpread();
            v33.booleanValue();
            return false;
            // goto LABEL_60;
            // goto LABEL_87;
        }
        // label LABEL_60:
        v71 = NativeSupport.exceptionOccurred();
        // goto LABEL_88;
        v20 = env;
        v73 = NativeSupport.raw(a1, 3, Class.class, 0);
        v20 = env;
        NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
        v20 = env;
        NativeSupport.raw(a1, v73, 1, String.class);
        v20 = env;
        NativeSupport.raw(a1, v73, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_60;
        }
        v79 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_60;
        }
        if (kx.class == 0) {
            // goto LABEL_60;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_60;
        }
        v83 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v70.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            if (Boolean.class == 0) {
                // goto LABEL_60;
            }
            v88 = env;
            v174 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v20 = env;
            if (Class.class == 0) {
                // goto LABEL_87;
            }
            v90 = NativeSupport.raw(a1, 4, Class.class, 0);
            v20 = env;
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v90, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_60;
            }
            v88 = env;
            v97 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v90[1] = v97;
            v90[2] = Long.TYPE;
            v90[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_60;
            }
            v102 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_60;
            }
            v20 = env;
            v104 = NativeSupport.raw(a1, 3, Object.class, 0, v90, v79);
            v104[0] = v70;
            v104[1] = "G";
            v104[2] = v102;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 31635, v110);
            // goto LABEL_16;
            // goto LABEL_60;
            // goto LABEL_87;
            v71 = NativeSupport.raw(a1);
        } else {
            v71 = NativeSupport.raw(a1);
        }
        // label LABEL_88:
        v113 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v71, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(31637, v172))) == 0) {
                    v131 = Object.lookup();
                    return false;
                    v133 = new Class[3];
                    v133[0] = MethodHandles.Lookup.class;
                    v133[1] = String.class;
                    v133[2] = MethodType.class;
                    v140 = MethodType.methodType();
                    return false;
                    v131.findStatic();
                    return false;
                    v145 = new Class[3];
                    v148 = env;
                    NativeSupport.raw(a1, v145, 0, Object.class);
                    v145[1] = Long.TYPE;
                    v145[2] = Long.TYPE;
                    v156 = MethodType.methodType();
                    v158 = new Object[3];
                    v158[0] = v131;
                    v158[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
                    v158[2] = v156;
                    v172 = InternalUtil.invokeMethodHandle();
                    v172 = InternalUtil.spreadOf();
                    v164 = NewGlobalRef(v172);
                    v172 = sub_46EF4360ED20(a1, 31637, v164);
                }
                v115 = new Object[3];
                v115[0] = v71;
                v121 = Long.valueOf();
                v115[1] = v121;
                v122 = Long.valueOf();
                v115[2] = v122;
                v126 = InternalUtil.invokeSpread();
                if (v126 == 0) {
                    return false;
                }
                v127 = env;
                // label LABEL_104:
                NativeSupport.raw(a1, v126);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v127 = env;
        // goto LABEL_104;
        // label LABEL_87:
        v71 = NativeSupport.raw(a1);
        // goto LABEL_88;
    }

    // native EA: 0x46ef3bc58db0  (([Ljava/lang/String;)V)
    // lift confidence: high
    public static void c(String[] arg0) {
        kx.J = arg0;
    }

    public static String[] W() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bc58e40  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bc58e50  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x587D;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (kx.c == 0) {
            // goto LABEL_206;
        }
        v158 = kx.c.get(v9);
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
        if (kx.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= kx.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(kx.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(kx.b, v40, 2);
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
        if (kx.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = kx.e.get(v158);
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
            if (((int)(NativeSupport.raw(31638, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 31638, v119);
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
            if (((int)(NativeSupport.raw(31639, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 31639, v125);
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
                        if (((int)(NativeSupport.raw(31643, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x78006B002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 31643, v155);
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
            if (kx.class == 0) {
                // goto LABEL_185;
            }
            if (kx.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (kx.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, kx.class, kx.e);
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
        if (kx.c == 0) {
            // goto LABEL_206;
        }
        v158 = kx.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3bc5b130  ((IJIIJ)I)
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

    // native EA: 0x46ef3bc5b230  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = kx.a(v73);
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

    // native EA: 0x46ef3bc5be30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (kx.class == 0) {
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
        if (((int)(NativeSupport.raw(31640, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 31640, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(31641, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 31641, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(31642, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 31642, v86);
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

    // native EA: 0x46ef3bc5d0a0  ((JJ)I)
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
        if (kx.class == 0) {
            // goto LABEL_138;
        }
        if (kx.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kx.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= kx.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (kx.g[0] != 0) {
            // goto LABEL_7;
        }
        if (kx.class == 0) {
            // goto LABEL_138;
        }
        if (kx.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kx.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= kx.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((kx.f[0] != 0) && ((kx.f[0] instanceof String) != 0)) {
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
                    v62 = ((-34) + ((v5 >> 35) & 0x7F)) + ((((-34) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = kx.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (kx.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = kx.f[0].toCharArray();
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
                        if (kx.class == 0) {
                            break;
                        }
                        if (kx.g == 0) {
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
                        if (kx.g == 0) {
                            // goto LABEL_135;
                        }
                        kx.g[(int)v6] = v50;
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

    // native EA: 0x46ef3bc5df60  (()V)
    // lift confidence: low
    private static void a() {
            long v44;
            long v46;
            long v48;
            long v50;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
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
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;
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
            Object[] v270 = new Object[4];
            Object[] v273 = new Object[4];
            Object[] v276 = new Object[3];
            Object[] v278 = new Object[3];
            Object[] v280 = new Object[4];
            Object[] v282 = new Object[4];
            Object[] v284 = new Object[5];
            Object[] v287 = new Object[6];
            Object[] v289 = new Object[6];
            Object[] v291 = new Object[8];
            Object[] v294 = new Object[8];
            Object[] v297 = new Object[8];
            Object[] v300 = new Object[4];
            Object[] v301 = new Object[8];
            Object[] v303 = new Object[8];
            Object[] v305 = new Object[8];
            Object[] v307 = new Object[8];
            Object[] v309 = new Object[6];
            Object[] v310 = new Object[6];
            Object[] v311 = new Object[6];
            Object[] v312 = new Object[6];
            Object[] v313 = new Object[6];
            Object[] v314 = new Object[6];
            Object[] v315 = new Object[11];
            Object[] v317 = new Object[14];
            Object[] v319 = new Object[15];

        if (((int)(NativeSupport.raw(31644, v219))) != 0) {
            if (kx.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x3D000E007B0058);
            v219 = v48.intern();
            v50 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(env, 31644, v50);
            if (kx.f != 0) {
                // label LABEL_7:
                kx.f[0] = v219;
                kx.f[1] = Long.TYPE;
                if (((int)(NativeSupport.raw(31645, v218))) != 0) {
                    if (kx.g != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v52 = NativeSupport.newString(stack);
                    v218 = v52.intern();
                    v54 = NewGlobalRef(v218);
                    v218 = sub_46EF4360ED20(env, 31645, v54);
                    if (kx.g != 0) {
                        // label LABEL_17:
                        kx.g[1] = v218;
                        if (((int)(NativeSupport.raw(31646, v217))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v55 = NativeSupport.newString(stack);
                            v217 = v55.intern();
                            v57 = NewGlobalRef(v217);
                            v217 = sub_46EF4360ED20(env, 31646, v57);
                        }
                        kx.f[2] = v217;
                        if (((int)(NativeSupport.raw(31647, v216))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x7A00330043002A);
                            v216 = v58.intern();
                            v60 = NewGlobalRef(v216);
                            v216 = sub_46EF4360ED20(env, 31647, v60);
                        }
                        kx.f[3] = v216;
                        if (((int)(NativeSupport.raw(31648, v215))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v61 = NativeSupport.newString(stack);
                            v215 = v61.intern();
                            v63 = NewGlobalRef(v215);
                            v215 = sub_46EF4360ED20(env, 31648, v63);
                        }
                        kx.f[4] = v215;
                        if (((int)(NativeSupport.raw(31649, v214))) != 0) {
                        } else {
                            __rdtsc();
                            v64 = NativeSupport.newString(&0x2E0058005D0037);
                            v214 = v64.intern();
                            v66 = NewGlobalRef(v214);
                            v214 = sub_46EF4360ED20(env, 31649, v66);
                        }
                        kx.f[5] = v214;
                        if (((int)(NativeSupport.raw(31650, v213))) != 0) {
                        } else {
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x3C004C0069004E);
                            v213 = v67.intern();
                            v69 = NewGlobalRef(v213);
                            v213 = sub_46EF4360ED20(env, 31650, v69);
                        }
                        kx.f[6] = v213;
                        kx.f[7] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(31651, v212))) != 0) {
                            if (kx.g != 0) {
                                // goto LABEL_42;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v70 = NativeSupport.newString(stack);
                            v212 = v70.intern();
                            v72 = NewGlobalRef(v212);
                            v212 = sub_46EF4360ED20(env, 31651, v72);
                            if (kx.g != 0) {
                                // label LABEL_42:
                                kx.g[7] = v212;
                                kx.f[8] = Void.TYPE;
                                if (((int)(NativeSupport.raw(31652, v211))) != 0) {
                                    if (kx.g != 0) {
                                        // label LABEL_52:
                                        kx.g[8] = v211;
                                        if (((int)(NativeSupport.raw(31653, v210))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&8192063);
                                            v210 = v76.intern();
                                            v78 = NewGlobalRef(v210);
                                            v210 = sub_46EF4360ED20(env, 31653, v78);
                                        }
                                        kx.f[9] = v210;
                                        kx.f[10] = Integer.TYPE;
                                        if (((int)(NativeSupport.raw(31654, v209))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v44 = NativeSupport.newString(stack);
                                            v209 = v44.intern();
                                            v46 = NewGlobalRef(v209);
                                            v209 = sub_46EF4360ED20(env, 31654, v46);
                                        }
                                        if (kx.g != 0) {
                                            kx.g[10] = v209;
                                            if (((int)(NativeSupport.raw(31655, v208))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v79 = NativeSupport.newString(&0x30002E00250014);
                                                v208 = v79.intern();
                                                v81 = NewGlobalRef(v208);
                                                v208 = sub_46EF4360ED20(env, 31655, v81);
                                            }
                                            kx.f[11] = v208;
                                            if (((int)(NativeSupport.raw(31656, v207))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0xB006E000C0068);
                                                v207 = v83.intern();
                                                v85 = NewGlobalRef(v207);
                                                v207 = sub_46EF4360ED20(env, 31656, v85);
                                            }
                                            kx.f[12] = v207;
                                            if (((int)(NativeSupport.raw(31657, v206))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x1B00520020003C);
                                                v206 = v87.intern();
                                                v89 = NewGlobalRef(v206);
                                                v206 = sub_46EF4360ED20(env, 31657, v89);
                                            }
                                            kx.f[13] = v206;
                                            if (((int)(NativeSupport.raw(31658, v205))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x52001A002D0065);
                                                v205 = v91.intern();
                                                v93 = NewGlobalRef(v205);
                                                v205 = sub_46EF4360ED20(env, 31658, v93);
                                            }
                                            kx.f[14] = v205;
                                            if (((int)(NativeSupport.raw(31659, v204))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x73006700020001);
                                                v204 = v95.intern();
                                                v97 = NewGlobalRef(v204);
                                                v204 = sub_46EF4360ED20(env, 31659, v97);
                                            }
                                            kx.f[15] = v204;
                                            if (((int)(NativeSupport.raw(31660, v203))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v99 = NativeSupport.newString(stack);
                                                v203 = v99.intern();
                                                v101 = NewGlobalRef(v203);
                                                v203 = sub_46EF4360ED20(env, 31660, v101);
                                            }
                                            kx.f[16] = v203;
                                            if (((int)(NativeSupport.raw(31661, v202))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x27007500040009);
                                                v202 = v103.intern();
                                                v105 = NewGlobalRef(v202);
                                                v202 = sub_46EF4360ED20(env, 31661, v105);
                                            }
                                            kx.f[17] = v202;
                                            if (((int)(NativeSupport.raw(31662, v201))) != 0) {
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
                                                v107 = NativeSupport.newString(stack);
                                                v201 = v107.intern();
                                                v109 = NewGlobalRef(v201);
                                                v201 = sub_46EF4360ED20(env, 31662, v109);
                                            }
                                            kx.f[18] = v201;
                                            if (((int)(NativeSupport.raw(31664, v200))) != 0) {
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
                                                v111 = NativeSupport.newString(stack);
                                                v200 = v111.intern();
                                                v113 = NewGlobalRef(v200);
                                                v200 = sub_46EF4360ED20(env, 31664, v113);
                                            }
                                            kx.f[19] = v200;
                                            if (((int)(NativeSupport.raw(31666, v199))) != 0) {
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
                                                v115 = NativeSupport.newString(stack);
                                                v199 = v115.intern();
                                                v117 = NewGlobalRef(v199);
                                                v199 = sub_46EF4360ED20(env, 31666, v117);
                                            }
                                            kx.f[20] = v199;
                                            if (((int)(NativeSupport.raw(31667, v198))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v198 = v119.intern();
                                                v121 = NewGlobalRef(v198);
                                                v198 = sub_46EF4360ED20(env, 31667, v121);
                                            }
                                            kx.f[21] = v198;
                                            if (((int)(NativeSupport.raw(31668, v197))) != 0) {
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
                                                v123 = NativeSupport.newString(stack);
                                                v197 = v123.intern();
                                                v125 = NewGlobalRef(v197);
                                                v197 = sub_46EF4360ED20(env, 31668, v125);
                                            }
                                            kx.f[22] = v197;
                                            if (((int)(NativeSupport.raw(31669, v196))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v196 = v127.intern();
                                                v129 = NewGlobalRef(v196);
                                                v196 = sub_46EF4360ED20(env, 31669, v129);
                                            }
                                            kx.f[23] = v196;
                                            if (((int)(NativeSupport.raw(31670, v195))) != 0) {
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
                                                v195 = v131.intern();
                                                v133 = NewGlobalRef(v195);
                                                v195 = sub_46EF4360ED20(env, 31670, v133);
                                            }
                                            kx.f[24] = v195;
                                            if (((int)(NativeSupport.raw(31671, v194))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v194 = v135.intern();
                                                v137 = NewGlobalRef(v194);
                                                v194 = sub_46EF4360ED20(env, 31671, v137);
                                            }
                                            kx.f[25] = v194;
                                            if (((int)(NativeSupport.raw(31672, v193))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v193 = v139.intern();
                                                v141 = NewGlobalRef(v193);
                                                v193 = sub_46EF4360ED20(env, 31672, v141);
                                            }
                                            kx.f[26] = v193;
                                            if (((int)(NativeSupport.raw(31673, v192))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v143 = NativeSupport.newString(stack);
                                                v192 = v143.intern();
                                                v145 = NewGlobalRef(v192);
                                                v192 = sub_46EF4360ED20(env, 31673, v145);
                                            }
                                            kx.f[27] = v192;
                                            if (((int)(NativeSupport.raw(31674, v191))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v191 = v147.intern();
                                                v149 = NewGlobalRef(v191);
                                                v191 = sub_46EF4360ED20(env, 31674, v149);
                                            }
                                            kx.f[28] = v191;
                                            if (((int)(NativeSupport.raw(31675, v190))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v190 = v151.intern();
                                                v153 = NewGlobalRef(v190);
                                                v190 = sub_46EF4360ED20(env, 31675, v153);
                                            }
                                            kx.f[29] = v190;
                                            if (((int)(NativeSupport.raw(31676, v189))) != 0) {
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
                                                v189 = v155.intern();
                                                v157 = NewGlobalRef(v189);
                                                v189 = sub_46EF4360ED20(env, 31676, v157);
                                            }
                                            kx.f[30] = v189;
                                            if (((int)(NativeSupport.raw(31678, v188))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v188 = v159.intern();
                                                v161 = NewGlobalRef(v188);
                                                v188 = sub_46EF4360ED20(env, 31678, v161);
                                            }
                                            kx.f[31] = v188;
                                            if (((int)(NativeSupport.raw(31680, v187))) != 0) {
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
                                                v163 = NativeSupport.newString(stack);
                                                v187 = v163.intern();
                                                v165 = NewGlobalRef(v187);
                                                v187 = sub_46EF4360ED20(env, 31680, v165);
                                            }
                                            kx.f[32] = v187;
                                            if (((int)(NativeSupport.raw(31682, v186))) != 0) {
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
                                                v167 = NativeSupport.newString(stack);
                                                v186 = v167.intern();
                                                v169 = NewGlobalRef(v186);
                                                v186 = sub_46EF4360ED20(env, 31682, v169);
                                            }
                                            kx.f[33] = v186;
                                            if (((int)(NativeSupport.raw(31684, v185))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v185 = v171.intern();
                                                v173 = NewGlobalRef(v185);
                                                v185 = sub_46EF4360ED20(env, 31684, v173);
                                            }
                                            kx.f[34] = v185;
                                            if (((int)(NativeSupport.raw(31685, v184))) != 0) {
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
                                                v184 = v175.intern();
                                                v177 = NewGlobalRef(v184);
                                                v184 = sub_46EF4360ED20(env, 31685, v177);
                                            }
                                            kx.f[35] = v184;
                                            if (((int)(NativeSupport.raw(31686, v183))) != 0) {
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
                                                v179 = NativeSupport.newString(stack);
                                                v183 = v179.intern();
                                                v181 = NewGlobalRef(v183);
                                                v183 = sub_46EF4360ED20(env, 31686, v181);
                                            }
                                            kx.f[36] = v183;
                                            return;
                                        }
                                        // label LABEL_121:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v211 = v73.intern();
                                    v75 = NewGlobalRef(v211);
                                    v211 = sub_46EF4360ED20(env, 31652, v75);
                                    if (kx.g != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_121;
                            }
                        }
                        // goto LABEL_121;
                    }
                }
                // goto LABEL_121;
            }
        }
        // goto LABEL_121;
    }

    // native EA: 0x46ef3bc62120  ((JJ)Ljava/lang/Class;)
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

        v53 = kx.a(arg0);
        v54 = v53;
        if (kx.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= kx.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((kx.f[0] == 0) || (v15 = kx.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((kx.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (kx.class == 0) {
            // goto LABEL_41;
        }
        if (kx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (kx.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, kx.class, kx.g);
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
        if (kx.class == 0) {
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
        if (kx.class == 0) {
            // goto LABEL_41;
        }
        if (kx.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, kx.class, kx.f);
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

    // native EA: 0x46ef3bc62900  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bc62d80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (kx.class == 0) {
            // goto LABEL_4;
        }
        if (kx.a == 0) {
            // goto LABEL_4;
        }
        v30 = kx.a(arg0);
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
                if (kx.class == 0) {
                    // goto LABEL_4;
                }
                if (kx.b == 0) {
                    // goto LABEL_4;
                }
                v30 = kx.b(v30);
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

    // native EA: 0x46ef3bc63160  ((JJ)Ljava/lang/reflect/Field;)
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

        if (kx.class == 0) {
            // goto LABEL_4;
        }
        if (kx.a == 0) {
            // goto LABEL_4;
        }
        v150 = kx.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kx.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (kx.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= kx.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (kx.f[0] != 0) {
            v16 = kx.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (kx.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (kx.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < kx.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (kx.g[0] != 0) {
                        v150 = kx.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (kx.g[0] != 0) {
                            v150 = kx.g[0].substring(v151);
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
                            if (kx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kx.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = kx.b(v150);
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
                            if (kx.g[0] != 0) {
                                v150 = kx.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (kx.g[0] != 0) {
                                    v150 = kx.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (kx.g[0] != 0) {
                                        v150 = kx.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = kx.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (kx.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = kx.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (kx.f == 0) {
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
                                                if (kx.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                kx.f[(int)v151] = v124;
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
                                                        if (kx.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (kx.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = kx.b(v150);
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
                                            if (kx.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kx.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(31663, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 31663, v94);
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
                                                if (((int)(NativeSupport.raw(31665, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 31665, v148);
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
                                            if (kx.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kx.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = kx.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (kx.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (kx.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = kx.b(&0xA7FC48BAA61B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = kx.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (kx.class == 0) {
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
        v108 = kx.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (kx.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = kx.f[0].getKey();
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

    // native EA: 0x46ef3bc65140  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bc658c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (kx.class == 0) {
            // goto LABEL_4;
        }
        if (kx.a == 0) {
            // goto LABEL_4;
        }
        v37 = kx.a(arg0);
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
                if (kx.class == 0) {
                    // goto LABEL_4;
                }
                if (kx.b == 0) {
                    // goto LABEL_4;
                }
                v37 = kx.b(v37);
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

    // native EA: 0x46ef3bc65d20  ((JJ)Ljava/lang/reflect/Method;)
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

        if (kx.class == 0) {
            // goto LABEL_4;
        }
        if (kx.a == 0) {
            // goto LABEL_4;
        }
        v315 = kx.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kx.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (kx.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= kx.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((kx.f[0] == 0) || (v16 = kx.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = kx.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (kx.f[0] != 0) {
                v315 = kx.f[0].getKey();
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
        if (kx.class == 0) {
            // goto LABEL_4;
        }
        if (kx.b == 0) {
            // goto LABEL_4;
        }
        v315 = kx.b(v315);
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
                if (kx.class == 0) {
                    // goto LABEL_4;
                }
                if (kx.b == 0) {
                    // goto LABEL_4;
                }
                v315 = kx.b(v315);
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
        if (kx.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (kx.a == 0) {
                // goto LABEL_4;
            }
            v315 = kx.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(31677, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 31677, v105);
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
                v315 = kx.b(&0xA7FC48BAA61B);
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
                            if (kx.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kx.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = kx.b(v315);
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
                        if (kx.f == 0) {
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
                        if (kx.f == 0) {
                            // goto LABEL_289;
                        }
                        kx.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(31679, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 31679, v172);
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
                        if (((int)(NativeSupport.raw(31681, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 31681, v197);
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
                        if (kx.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kx.f[0].getName();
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
                        if (kx.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kx.f[0].getName();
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
                                if (((int)(NativeSupport.raw(31683, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 31683, v223);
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
                        if (kx.class == 0) {
                            // goto LABEL_4;
                        }
                        if (kx.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = kx.b(&0xA7FC48BAA61B);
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
            if (kx.class == 0) {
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

    // native EA: 0x46ef3bc69240  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 198)) > 0x2A) || (, !(_bittest64(&0x40800000001, (int)(v139 + 58))))) {
            if (((int)v139) != 89) {
                if (kx.class == 0) {
                    // goto LABEL_19;
                }
                if (kx.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (kx.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, kx.class, kx.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (kx.f == 0) {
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
                v139 = NativeSupport.raw(a1, kx.class, kx.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (kx.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, kx.class, kx.a, arg4);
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
                                    if (v139 == 122) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 71) {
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
        if (kx.class == 0) {
            // goto LABEL_19;
        }
        if (kx.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, kx.class, kx.c, arg4);
        v20 = env;
        if (kx.f == 0) {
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
        v139 = NativeSupport.raw(a1, kx.class, kx.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (kx.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, kx.class, kx.a, arg4);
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
                            case 89:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 233:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 198:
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
        if (((int)(NativeSupport.raw(31690, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 31690, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(31691, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 31691, v111);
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
        if (((int)(NativeSupport.raw(31692, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 31692, v114);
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

    // native EA: 0x46ef3bc6b050  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = kx.a(arg0);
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

    // native EA: 0x46ef3bc6b6d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (kx.class == 0) {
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
        if (kx.class == 0) {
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
        if (((int)(NativeSupport.raw(31687, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 31687, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(31688, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 31688, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(31689, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 31689, v79);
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
            super.<init>(v86, kx.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bc6c880  (()V)
    // lift confidence: low
    private static void _41680c18a5cef0dac2b0681c1ae6a52d() {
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
            long v83;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            long v105;
            int v106;
            long v113;
            long v118;
            long v120;
            long v121;
            long v123;
            long v130;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            int v154;
            int v162;
            int v168;
            int v170;
            int v172;
            long v174;
            int v175;
            long v177;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            int v186;
            int v190;
            long v191;
            int v192;
            long v193;
            int v194;
            long v195;
            int v196;
            long v197;
            int v198;
            long v199;
            int v200;
            long v201;
            int v202;
            long v203;
            int v204;
            long v205;
            int v206;
            long v213;
            int v218;
            long v219;
            long v221;
            long v224;
            long v225;
            long v227;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            int v247;
            long v256;
            long v262;
            long v264;
            long v271;
            long v280;
            long v287;
            long v289;
            long v295;
            long v297;
            long v301;
            long v305;
            long v309;
            long v318;
            long v319;
            long v320;
            long v321;
            long v324;
            long v335;
            long v336;
            long v338;
            long v339;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            int v375;
            Object[] v376 = new Object[2];
            Object[] v378 = new Object[2];
            Object[] v380 = new Object[4];
            Object[] v382 = new Object[4];
            Object[] v383 = new Object[39];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v318 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v318 == 0) {
            // goto LABEL_315;
        }
        v318 = v318.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.kh == 0) {
            // goto LABEL_4;
        }
        v318 = odd.kh(v318);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kx.class == 0) {
            // goto LABEL_4;
        }
        if (kx.a == 0) {
            // goto LABEL_4;
        }
        kx.a = v318;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = kx.a ^ 0x5DCA1E5219D6;
        v318 = (int)(((kx.a ^ 0x5DCA1E5219D6) >> 32) >>> 32);
        v318 = 37;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v318 = new Object[(int)v318];
        if (v318 == 0) {
            // goto LABEL_4;
        }
        if (kx.f == 0) {
            // goto LABEL_4;
        }
        kx.f = v318;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v318 = 37;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v318 = new String[(int)v318];
        if (v318 == 0) {
            // goto LABEL_4;
        }
        if (kx.g == 0) {
            // goto LABEL_4;
        }
        kx.g = v318;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kx.a == 0) {
            // goto LABEL_4;
        }
        kx.a();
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
        v320.m256i_i64[0] = v25;
        v320.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v320.m256i_i64[0] == 0) {
            // goto LABEL_315;
        }
        super.<init>(v320.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kx.class == 0) {
            // goto LABEL_4;
        }
        if (kx.e == 0) {
            // goto LABEL_4;
        }
        kx.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v320.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(31693, v336))) == 0) {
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
            v59.findStatic();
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
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "zR\ua3c3\u6c00\u6d61\u6462\u2461\u7263\u6165\u6574\u3024\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24740\u3273\u6c00\u6d61\u6462\u2461\u6f63\u666e\u7269\u496d\u706d\u726f\u24741ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u2477";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v336 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v336 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 31693, v94);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(31694, v346))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v346 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v346);
            v41 = sub_46EF4360ED20(a1, 31694, v97);
        }
        v318 = Cipher.getInstance(v41);
        v319 = (int)(((int)(v318 >>> 32)) >>> 32);
        v319 = 2;
        if (((int)(NativeSupport.raw(31695, v345))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v345 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v345);
            v46 = sub_46EF4360ED20(a1, 31695, v100);
        }
        v320.m256i_i64[0] = v46;
        v320.m256i_i64[0] = SecretKeyFactory.getInstance(v320);
        v320.m256i_i32[2] = 8;
        v50 = new byte[8];
        v320.m256i_i64[1] = v50;
        if (v50 != 0) {
            v320.m256i_i64[2] = v50;
            v320.m256i_i32[6] = 0;
            v321 = (int)(SHIBYTE(kx.a));
            if ((v320.m256i_i32[6] >= v50.length) || (v320.m256i_i32[6] < 0)) {
                // label LABEL_259:
                // goto LABEL_316;
            }
            NativeSupport.setByteArrayRegion(v50, v320.m256i_u32[6], 1, v321);
            while (1) {
                v320.m256i_i64[2] = v320.m256i_i64[1];
                v320.m256i_i32[6] = 1;
                v105 = ((long)(v14 << 8)) >> 56;
                v321 = (int)(((int)(v105 >>> 32)) >>> 32);
                v321 = (byte)v105;
                if (v320.m256i_i64[1] == 0) {
                    break;
                }
                v106 = v320.m256i_i64[1].length;
                if ((v320.m256i_i32[6] >= v106) || (v320.m256i_i32[6] < 0)) {
                    // goto LABEL_259;
                }
                NativeSupport.setByteArrayRegion(v320.m256i_i64[1], v320.m256i_u32[6], 1, v321);
                if (0 >= 0xFF) {
                    v375 = *v320.m256i_i8;
                    *v320.m256i_i8 = v375;
                } else {
                    v102 = 0 + 1;
                }
                v320.m256i_i32[4] = ++v55;
                v320.m256i_i32[6] = 8;
                v54 = 8 + 8;
                if (8 == 56) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v320.m256i_i64[2] = new DESKeySpec();
                    if (v320.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v320.m256i_u64[2]) = *(v320.m256i_u64[1]);
                    v320.m256i_i64[1] = v320.m256i_i64[3];
                    v320.m256i_i64[2] = v320.m256i_i64[3];
                    v320.m256i_i64[3] = v320.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v320.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v320.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v320.m256i_i64[0] == 0) {
                        break;
                    }
                    v320.m256i_i64[0] = v320.m256i_i64[0].generateSecret(v320.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v113 = new IvParameterSpec();
                    v320.m256i_i64[1] = v113;
                    if (v113 == 0) {
                        // goto LABEL_4;
                    }
                    v320.m256i_i64[2] = v113;
                    v320.m256i_i32[6] = 8;
                    v320.m256i_i64[3] = new byte[8];
                    if (v320.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v320.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v320.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v318 == 0) {
                        break;
                    }
                    v318.init(v319);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v318 = 17;
                    v118 = new long[17];
                    if (v118 == 0) {
                        // goto LABEL_4;
                    }
                    v318 = 0;
                    if (((int)(NativeSupport.raw(31696, v344))) != 0) {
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
                        v121 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v344 = v121.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v123 = NewGlobalRef(v344);
                        v120 = sub_46EF4360ED20(a1, 31696, v123);
                    }
                    v318 = sub_46EF4360F510(a1, v120);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v319 = 0;
                    v320.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_133:
                    v324 = v318;
                    v338 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v120 == 0) {
                        break;
                    }
                    v318 = v120.substring(v319);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(31697, v343))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v131 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v343 = v131.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v133 = NewGlobalRef(v343);
                        v130 = sub_46EF4360ED20(a1, 31697, v133);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v318 != 0) {
                        v318 = v318.getBytes(v130);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v319 = 0;
                        v320.m256i_i64[0] = v318;
                        v320.m256i_i32[2] = 0;
                        if (v318 != 0) {
                            if ((v320.m256i_i32[2] < v318.length) && (v320.m256i_i32[2] >= 0)) {
                                v137 = GetPrimitiveArrayCritical(v318, 0);
                                v320.m256i_i32[0] = *(v137 + v320.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v318, v137, 2);
                                v320.m256i_i64[0] = ((long)v320.m256i_u32[0]) << 56;
                                v320.m256i_i64[1] = v318;
                                v320.m256i_i32[4] = 1;
                                if ((v320.m256i_i32[4] < v318.length) && (v320.m256i_i32[4] >= 0)) {
                                    v139 = GetPrimitiveArrayCritical(v318, 0);
                                    v320.m256i_i32[2] = *(v139 + v320.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v318, v139, 2);
                                    v320.m256i_i64[2] = 2;
                                    v320.m256i_i64[0] = ((long)v320.m256i_u8[8]) << 48;
                                    v320.m256i_i64[1] = v318;
                                    if ((v320.m256i_i32[4] < v318.length) && (v320.m256i_i32[4] >= 0)) {
                                        v141 = GetPrimitiveArrayCritical(v318, 0);
                                        v320.m256i_i32[2] = *(v141 + v320.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v318, v141, 2);
                                        v320.m256i_i64[2] = 3;
                                        v320.m256i_i64[0] = ((long)v320.m256i_u8[8]) << 40;
                                        v320.m256i_i64[1] = v318;
                                        if ((v320.m256i_i32[4] < v318.length) && (v320.m256i_i32[4] >= 0)) {
                                            v143 = GetPrimitiveArrayCritical(v318, 0);
                                            v320.m256i_i32[2] = *(v143 + v320.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v318, v143, 2);
                                            v320.m256i_i64[2] = 4;
                                            v320.m256i_i64[0] = ((long)v320.m256i_u8[8]) << 32;
                                            v320.m256i_i64[1] = v318;
                                            if ((v320.m256i_i32[4] < v318.length) && (v320.m256i_i32[4] >= 0)) {
                                                v145 = GetPrimitiveArrayCritical(v318, 0);
                                                v320.m256i_i32[2] = *(v145 + v320.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v318, v145, 2);
                                                v320.m256i_i64[2] = 5;
                                                v320.m256i_i64[0] = (int)(v320.m256i_i32[2] << 24);
                                                v320.m256i_i64[1] = v318;
                                                if ((v320.m256i_i32[4] < v318.length) && (v320.m256i_i32[4] >= 0)) {
                                                    v147 = GetPrimitiveArrayCritical(v318, 0);
                                                    v320.m256i_i32[2] = *(v147 + v320.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v318, v147, 2);
                                                    v320.m256i_i64[2] = 6;
                                                    v320.m256i_i64[0] = v320.m256i_u8[8] << 16;
                                                    v320.m256i_i64[1] = v318;
                                                    if ((v320.m256i_i32[4] < v318.length) && (v320.m256i_i32[4] >= 0)) {
                                                        v149 = GetPrimitiveArrayCritical(v318, 0);
                                                        v320.m256i_i32[2] = *(v149 + v320.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v318, v149, 2);
                                                        v320.m256i_i64[2] = 7;
                                                        v320.m256i_i64[0] = (int)(v320.m256i_i16[4] << 8);
                                                        v320.m256i_i64[1] = v318;
                                                        if ((v320.m256i_i32[4] < v318.length) && (v320.m256i_i32[4] >= 0)) {
                                                            v151 = GetPrimitiveArrayCritical(v318, 0);
                                                            v320.m256i_i32[2] = *(v151 + v320.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v318, v151, 2);
                                                            v320.m256i_i64[0] = v320.m256i_u8[8];
                                                            v320.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v320.m256i_u64[1]) = *v320.m256i_i8;
                                                            v320.m256i_i64[0] = v320.m256i_i64[2];
                                                            v320.m256i_i32[2] = 8;
                                                            v153 = new byte[8];
                                                            v320.m256i_i64[1] = v153;
                                                            if (v153 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v154 = 0 + 1;
                                                            while (1) {
                                                                v335 = v338;
                                                                v324 = v324;
                                                                v320.m256i_i64[2] = v153;
                                                                v320.m256i_i32[6] = 0;
                                                                v321 = (int)(SHIBYTE(v320.m256i_i64[1]));
                                                                v168 = jni_558(a1);
                                                                if (v320.m256i_i32[6] >= v168) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v153, v320.m256i_u32[6], 1, v321);
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v320.m256i_i32[6] = 1;
                                                                v321 = (int)(SBYTE6(v320.m256i_i64[1]));
                                                                v170 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v170) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v320.m256i_i64[1], v320.m256i_u32[6], 1, v321);
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v320.m256i_i32[6] = 2;
                                                                v321 = (int)(SBYTE5(v320.m256i_i64[1]));
                                                                v172 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v172) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v320.m256i_i64[1], v320.m256i_u32[6], 1, v321);
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v320.m256i_i32[6] = 3;
                                                                v174 = (int)(v320.m256i_i64[1] >>> 32);
                                                                v174 = SBYTE4(v320.m256i_i64[1]);
                                                                v175 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v175) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v320.m256i_i64[1], v320.m256i_u32[6], 1, v174);
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v320.m256i_i32[6] = 4;
                                                                v177 = v320.m256i_i64[1] >> 24;
                                                                v177 = SBYTE3(v320.m256i_i64[1]);
                                                                v178 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v178) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v320.m256i_i64[1], v320.m256i_u32[6], 1, v177);
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v320.m256i_i32[6] = 5;
                                                                v180 = v320.m256i_i64[1] >> 16;
                                                                v180 = SBYTE2(v320.m256i_i64[1]);
                                                                v181 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v181) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v320.m256i_i64[1], v320.m256i_u32[6], 1, v180);
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v320.m256i_i32[6] = 6;
                                                                v183 = v320.m256i_i64[1] >> 8;
                                                                v183 = SBYTE1(v320.m256i_i64[1]);
                                                                v184 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v184) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v320.m256i_i64[1], v320.m256i_u32[6], 1, v183);
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v320.m256i_i32[6] = 7;
                                                                v321 = (int)(((int)(v320.m256i_i64[1] >>> 32)) >>> 32);
                                                                v321 = (byte)v320.m256i_i64[1];
                                                                v186 = v320.m256i_i64[1].length;
                                                                if ((v320.m256i_i32[6] >= v186) || (v320.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v320.m256i_i64[1], v320.m256i_u32[6], 1, v321);
                                                                v320.m256i_i64[1] = v318;
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v320.m256i_i64[1] == 0) {
                                                                    // goto LABEL_315;
                                                                }
                                                                v320.m256i_i64[1] = v320.m256i_i64[1].doFinal(v320.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v320.m256i_i32[4] = 0;
                                                                if (v320.m256i_i64[1] == 0) {
                                                                    // goto LABEL_315;
                                                                }
                                                                v190 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[4] >= v190) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v191 = GetPrimitiveArrayCritical(v320.m256i_i64[1], 0);
                                                                v320.m256i_i32[2] = *(v191 + v320.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v320.m256i_i64[1], v191, 2);
                                                                v320.m256i_i64[1] = ((long)v320.m256i_u32[2]) << 56;
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v320.m256i_i32[6] = 1;
                                                                v192 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v192) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v193 = GetPrimitiveArrayCritical(v320.m256i_i64[1], 0);
                                                                v320.m256i_i32[4] = *(v193 + v320.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v320.m256i_i64[1], v193, 2);
                                                                v320.m256i_i64[3] = 2;
                                                                v320.m256i_i64[1] = ((long)v320.m256i_u8[16]) << 48;
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v194 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v194) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v195 = GetPrimitiveArrayCritical(v320.m256i_i64[1], 0);
                                                                v320.m256i_i32[4] = *(v195 + v320.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v320.m256i_i64[1], v195, 2);
                                                                v320.m256i_i64[3] = 3;
                                                                v320.m256i_i64[1] = ((long)v320.m256i_u8[16]) << 40;
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v196 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v196) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v197 = GetPrimitiveArrayCritical(v320.m256i_i64[1], 0);
                                                                v320.m256i_i32[4] = *(v197 + v320.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v320.m256i_i64[1], v197, 2);
                                                                v320.m256i_i64[3] = 4;
                                                                v320.m256i_i64[1] = ((long)v320.m256i_u8[16]) << 32;
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v198 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v198) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v199 = GetPrimitiveArrayCritical(v320.m256i_i64[1], 0);
                                                                v320.m256i_i32[4] = *(v199 + v320.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v320.m256i_i64[1], v199, 2);
                                                                v320.m256i_i64[3] = 5;
                                                                v320.m256i_i64[1] = (int)(v320.m256i_i32[4] << 24);
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v200 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v200) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v201 = GetPrimitiveArrayCritical(v320.m256i_i64[1], 0);
                                                                v320.m256i_i32[4] = *(v201 + v320.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v320.m256i_i64[1], v201, 2);
                                                                v320.m256i_i64[3] = 6;
                                                                v320.m256i_i64[1] = v320.m256i_u8[16] << 16;
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v202 = v320.m256i_i64[1].length;
                                                                if (v320.m256i_i32[6] >= v202) {
                                                                    break;
                                                                }
                                                                if (v320.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v203 = GetPrimitiveArrayCritical(v320.m256i_i64[1], 0);
                                                                v320.m256i_i32[4] = *(v203 + v320.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v320.m256i_i64[1], v203, 2);
                                                                v320.m256i_i64[3] = 7;
                                                                v320.m256i_i64[1] = (int)(v320.m256i_i16[8] << 8);
                                                                v320.m256i_i64[2] = v320.m256i_i64[1];
                                                                v204 = v320.m256i_i64[1].length;
                                                                if ((v320.m256i_i32[6] >= v204) || (v320.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v205 = GetPrimitiveArrayCritical(v320.m256i_i64[1], 0);
                                                                v320.m256i_i32[4] = *(v205 + v320.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v320.m256i_i64[1], v205, 2);
                                                                v320.m256i_i64[3] = 255;
                                                                v320.m256i_i64[1] = v320.m256i_u8[16];
                                                                *(v320.m256i_u64[1]) = *v320.m256i_i8;
                                                                v320.m256i_i64[0] = v320.m256i_i64[2];
                                                                if (v102 >= 0xFF) {
                                                                } else {
                                                                    v206 = v102 + 1;
                                                                }
                                                                v339 = v206;
                                                                if (v320.m256i_i32[2] != 0) {
                                                                    if (v118 == 0) {
                                                                        // goto LABEL_315;
                                                                    }
                                                                    if ((((int)v319) >= v118.length) || (((int)v319) < 0)) {
                                                                        // goto LABEL_259;
                                                                    }
                                                                    SetLongArrayRegion(v118, (int)v319, 1, v320.m256i_i64[0]);
                                                                    v318 = v335;
                                                                    v319 = v324;
                                                                    if (((int)v335) < ((int)v324)) {
                                                                        if (((int)v339) == 255) {
                                                                        } else {
                                                                            v102 = v339 + 1;
                                                                        }
                                                                        v319 = v335;
                                                                        v247 = v335 + 8;
                                                                        v320.m256i_i32[0] = v335 + 8;
                                                                        // goto LABEL_133;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(31698, v342))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v219 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v342 = v219.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v221 = NewGlobalRef(v342);
                                                                        v213 = sub_46EF4360ED20(a1, 31698, v221);
                                                                    }
                                                                    v318 = sub_46EF4360F510(a1, v213);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v318 == 0) {
                                                                        // goto LABEL_315;
                                                                    }
                                                                    if ((((int)v213) >= v318.length) || (((int)v213) < 0)) {
                                                                        // goto LABEL_259;
                                                                    }
                                                                    SetLongArrayRegion(v118, (int)v213, 1, v320.m256i_i64[0]);
                                                                    v318 = v335;
                                                                    v319 = v324;
                                                                    if (((int)v335) >= ((int)v324)) {
                                                                        kx.b = v118;
                                                                        v256 = new ConcurrentHashMap();
                                                                        if (v256 != 0) {
                                                                            if (v256 == 0) {
                                                                                // goto LABEL_315;
                                                                            }
                                                                            super.<init>();
                                                                            kx.c = v256;
                                                                            v318 = 26774;
                                                                            v320.m256i_i64[0] = 0x34737736753828F3;
                                                                            v319 = kx.a ^ 0x34732AFC6B6A3125;
                                                                            if (((int)(NativeSupport.raw(31703, v336))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v262 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v264[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v271 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v262.findStatic();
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
                                                                                v280 = new Class[2];
                                                                                v280[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v280[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v287 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v289 = new Object[3];
                                                                                v289[0] = v262;
                                                                                v289[1] = "u";
                                                                                v289[2] = v287;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v336 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v336 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v295 = NewGlobalRef(v336);
                                                                                v336 = sub_46EF4360ED20(a1, 31703, v295);
                                                                            }
                                                                            v297 = new Object[2];
                                                                            v301 = Integer.valueOf();
                                                                            v297[0] = v301;
                                                                            v305 = Long.valueOf();
                                                                            v297[1] = v305;
                                                                            v309 = InternalUtil.invokeSpread();
                                                                            v318 = v309.intValue();
                                                                            kx.j = (int)v318;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v339) == 255) {
                                                                    } else {
                                                                        v218 = v339 + 1;
                                                                    }
                                                                }
                                                                v338 = v218;
                                                                v324 = v324;
                                                                v319 = v335;
                                                                v162 = v335 + 8;
                                                                v320.m256i_i32[0] = v162;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v120 == 0) {
                                                                    // goto LABEL_315;
                                                                }
                                                                v318 = v120.substring(v319);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(31700, v341))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v225 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v341 = v225.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v227 = NewGlobalRef(v341);
                                                                    v224 = sub_46EF4360ED20(a1, 31700, v227);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v318 == 0) {
                                                                    // goto LABEL_315;
                                                                }
                                                                v318 = v318.getBytes(v224);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v319 = v154;
                                                                v320.m256i_i64[0] = v318;
                                                                v320.m256i_i32[2] = 0;
                                                                if (v318 == 0) {
                                                                    // goto LABEL_315;
                                                                }
                                                                if (v320.m256i_i32[2] >= v318.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v320.m256i_i32[2] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v230 = GetPrimitiveArrayCritical(v318, 0);
                                                                v320.m256i_i32[0] = *(v230 + v320.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v318, v230, 2);
                                                                v320.m256i_i64[0] = ((long)v320.m256i_u32[0]) << 56;
                                                                v320.m256i_i64[1] = v318;
                                                                v320.m256i_i32[4] = 1;
                                                                if (v320.m256i_i32[4] >= v318.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v320.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v232 = GetPrimitiveArrayCritical(v318, 0);
                                                                v320.m256i_i32[2] = *(v232 + v320.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v318, v232, 2);
                                                                v320.m256i_i64[2] = 2;
                                                                v320.m256i_i64[0] = ((long)v320.m256i_u8[8]) << 48;
                                                                v320.m256i_i64[1] = v318;
                                                                if (v320.m256i_i32[4] >= v318.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v320.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v234 = GetPrimitiveArrayCritical(v318, 0);
                                                                v320.m256i_i32[2] = *(v234 + v320.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v318, v234, 2);
                                                                v320.m256i_i64[2] = 3;
                                                                v320.m256i_i64[0] = ((long)v320.m256i_u8[8]) << 40;
                                                                v320.m256i_i64[1] = v318;
                                                                if (v320.m256i_i32[4] >= v318.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v320.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v236 = GetPrimitiveArrayCritical(v318, 0);
                                                                v320.m256i_i32[2] = *(v236 + v320.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v318, v236, 2);
                                                                v320.m256i_i64[2] = 4;
                                                                v320.m256i_i64[0] = ((long)v320.m256i_u8[8]) << 32;
                                                                v320.m256i_i64[1] = v318;
                                                                if (v320.m256i_i32[4] >= v318.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v320.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v238 = GetPrimitiveArrayCritical(v318, 0);
                                                                v320.m256i_i32[2] = *(v238 + v320.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v318, v238, 2);
                                                                v320.m256i_i64[2] = 5;
                                                                v320.m256i_i64[0] = (int)(v320.m256i_i32[2] << 24);
                                                                v320.m256i_i64[1] = v318;
                                                                if (v320.m256i_i32[4] >= v318.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v320.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v240 = GetPrimitiveArrayCritical(v318, 0);
                                                                v320.m256i_i32[2] = *(v240 + v320.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v318, v240, 2);
                                                                v320.m256i_i64[2] = 6;
                                                                v320.m256i_i64[0] = v320.m256i_u8[8] << 16;
                                                                v320.m256i_i64[1] = v318;
                                                                if (v320.m256i_i32[4] >= v318.length) {
                                                                    // goto LABEL_259;
                                                                }
                                                                if (v320.m256i_i32[4] < 0) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v242 = GetPrimitiveArrayCritical(v318, 0);
                                                                v320.m256i_i32[2] = *(v242 + v320.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v318, v242, 2);
                                                                v320.m256i_i64[2] = 7;
                                                                v320.m256i_i64[0] = (int)(v320.m256i_i16[4] << 8);
                                                                v320.m256i_i64[1] = v318;
                                                                if ((v320.m256i_i32[4] >= v318.length) || (v320.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_259;
                                                                }
                                                                v244 = GetPrimitiveArrayCritical(v318, 0);
                                                                v320.m256i_i32[2] = *(v244 + v320.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v318, v244, 2);
                                                                *v320.m256i_i8 = v320.m256i_u8[8] | ((int)v320.m256i_u64[0]);
                                                                *(v320.m256i_u64[1]) = *v320.m256i_i8;
                                                                v320.m256i_i64[0] = v320.m256i_i64[2];
                                                                v320.m256i_i32[2] = 8;
                                                                v320.m256i_i64[1] = new byte[8];
                                                                v154 = v154 + 1;
                                                                if (v320.m256i_i64[1] == 0) {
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
                            // goto LABEL_259;
                        }
                    }
                    break;
                }
            }
            // label LABEL_315:
            // label LABEL_316:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
