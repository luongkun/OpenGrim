package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/py
public class py implements T8 {

    private p_ b; // La/p_;
    private static int[] n; // [I
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public py(p_ arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f1b3460  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture p() {
            long v10;
            long v14;
            long v18;
            long v22;
            long v26;
            long v33;
            long v37;
            long v39;
            long v46;
            long v55;
            long v62;
            long v64;
            long v70;
            long v73;
            long v77;
            long v93;
            long v95;
            long v96;
            long v98;
            long v101;
            long v104;
            long v112;
            long v115;
            long v119;
            long v125;
            long v126;
            long v128;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v140;

        v136 = 13482;
        v138 = py.a ^ 0x1A7F69B53E71;
        v137 = py.a ^ 0x13702A41BC109878;
        if (((int)(NativeSupport.raw(22220, v132))) == 0) {
            v37 = Object.lookup();
            return null;
            v39 = new Class[3];
            v39[0] = MethodHandles.Lookup.class;
            v39[1] = String.class;
            v39[2] = MethodType.class;
            v46 = MethodType.methodType();
            return null;
            v37.findStatic();
            v55 = new Class[2];
            v55[0] = Integer.TYPE;
            v55[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v37;
            v64[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v64[2] = v62;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 22220, v70);
        }
        v10 = new Object[2];
        v14 = Integer.valueOf();
        v10[0] = v14;
        v18 = Long.valueOf();
        v10[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v136 = v22.intValue();
        v26 = new yH();
        if (v26 != 0) {
            if (v26 == 0) {
                // goto LABEL_72;
            }
            super.<init>();
            if (self.b == 0) {
                // label LABEL_72:
                return null;
            }
            v135 = self.b.K(v136);
            if (((int)(NativeSupport.raw(22225, v132))) == 0) {
                v73 = Object.lookup();
                v77 = new Class[1];
                v77[0] = Object.class;
                v140 = MethodType.methodType();
                v134 = new Class[1];
                v93 = env;
                NativeSupport.raw(a1, v134, 0);
                v126 = (int)(((int)(v134 >>> 32)) >>> 32);
                v95 = MethodType.methodType();
                v126 = 6;
                v96 = MethodHandleNatives.linkMethodHandleConstant();
                v98 = new Class[1];
                v98[0] = O5.class;
                v134 = MethodType.methodType();
                return null;
                v101 = new Class[6];
                v104 = env;
                NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
                v101[1] = String.class;
                v101[2] = MethodType.class;
                v101[3] = MethodType.class;
                v101[4] = MethodHandle.class;
                v101[5] = MethodType.class;
                v112 = MethodType.methodType();
                return null;
                v133 = v73.findStatic();
                return null;
                v128 = new Class[0];
                v115 = MethodType.methodType();
                v119 = new Object[6];
                v119[0] = v73;
                v119[1] = "apply";
                v119[2] = v115;
                v119[3] = v140;
                v119[4] = v96;
                v119[5] = v134;
                v132 = InternalUtil.invokeMethodHandle();
                v132 = InternalUtil.spreadOf();
                v125 = NewGlobalRef(v132);
                v132 = sub_46EF4360ED20(a1, 22225, v125);
            }
            new Object[0];
            v33 = InternalUtil.invokeSpread();
            if (v135 != 0) {
                v135 = v135.thenApply(v33);
                return null;
            }
            // goto LABEL_72;
        }
    }

    // native EA: 0x46ef3f1b1bf0  ((La/w3;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture e(w3 arg0) {
            long v12;
            long v16;
            long v20;
            long v24;
            long v34;
            long v38;
            long v40;
            long v47;
            long v56;
            long v63;
            long v65;
            long v71;
            long v74;
            long v78;
            long v92;
            long v94;
            long v95;
            long v97;
            long v100;
            long v103;
            long v111;
            long v114;
            long v118;
            long v124;
            long v125;
            long v127;
            long v132;
            long v133;
            long v134;
            long v136;
            long v137;
            long v139;

        v137 = 12697;
        if (((int)(NativeSupport.raw(22221, v132))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return null;
            v38.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v65[2] = v63;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 22221, v71);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v137 = v24.intValue();
        if (self.b == 0) {
            // label LABEL_70:
            return null;
        }
        v136 = self.b.K(v137);
        if (((int)(NativeSupport.raw(22223, v132))) == 0) {
            v74 = Object.lookup();
            v78 = new Class[1];
            v78[0] = Object.class;
            v139 = MethodType.methodType();
            v134 = new Class[1];
            v92 = env;
            NativeSupport.raw(a1, v134, 0);
            v125 = (int)(((int)(v134 >>> 32)) >>> 32);
            v94 = MethodType.methodType();
            return null;
            v125 = 6;
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v97 = new Class[1];
            v97[0] = O5.class;
            v134 = MethodType.methodType();
            return null;
            v100 = new Class[6];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v100[3] = MethodType.class;
            v100[4] = MethodHandle.class;
            v100[5] = MethodType.class;
            v111 = MethodType.methodType();
            return null;
            v133 = v74.findStatic();
            return null;
            v127 = new Class[0];
            v114 = MethodType.methodType();
            v118 = new Object[6];
            v118[0] = v74;
            v118[1] = "apply";
            v118[2] = v114;
            v118[3] = v139;
            v118[4] = v95;
            v118[5] = v134;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 22223, v124);
        }
        new Object[0];
        v34 = InternalUtil.invokeSpread();
        if (v136 != 0) {
            v136 = v136.thenApply(v34);
            return null;
        }
        // goto LABEL_70;
    }

    // native EA: 0x46ef3f1b4c80  ((La/wf;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture B(wf arg0) {
            long v12;
            long v16;
            long v20;
            long v24;
            long v34;
            long v38;
            long v40;
            long v47;
            long v56;
            long v63;
            long v65;
            long v71;
            long v74;
            long v78;
            long v92;
            long v94;
            long v95;
            long v97;
            long v100;
            long v103;
            long v111;
            long v114;
            long v118;
            long v124;
            long v125;
            long v127;
            long v132;
            long v133;
            long v134;
            long v136;
            long v137;
            long v139;

        v137 = 24041;
        if (((int)(NativeSupport.raw(22222, v132))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return null;
            v38.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "m";
            v65[2] = v63;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 22222, v71);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v137 = v24.intValue();
        if (self.b == 0) {
            // label LABEL_70:
            return null;
        }
        v136 = self.b.K(v137);
        if (((int)(NativeSupport.raw(22224, v132))) == 0) {
            v74 = Object.lookup();
            v78 = new Class[1];
            v78[0] = Object.class;
            v139 = MethodType.methodType();
            v134 = new Class[1];
            v92 = env;
            NativeSupport.raw(a1, v134, 0);
            v125 = (int)(((int)(v134 >>> 32)) >>> 32);
            v94 = MethodType.methodType();
            return null;
            v125 = 6;
            v95 = MethodHandleNatives.linkMethodHandleConstant();
            v97 = new Class[1];
            v97[0] = O5.class;
            v134 = MethodType.methodType();
            return null;
            v100 = new Class[6];
            v103 = env;
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v100[3] = MethodType.class;
            v100[4] = MethodHandle.class;
            v100[5] = MethodType.class;
            v111 = MethodType.methodType();
            return null;
            v133 = v74.findStatic();
            return null;
            v127 = new Class[0];
            v114 = MethodType.methodType();
            v118 = new Object[6];
            v118[0] = v74;
            v118[1] = "apply";
            v118[2] = v114;
            v118[3] = v139;
            v118[4] = v95;
            v118[5] = v134;
            v132 = InternalUtil.invokeMethodHandle();
            v132 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(a1, 22224, v124);
        }
        new Object[0];
        v34 = InternalUtil.invokeSpread();
        if (v136 != 0) {
            v136 = v136.thenApply(v34);
            return null;
        }
        // goto LABEL_70;
    }

    // native EA: 0x46ef3f1b6460  (([ILa/wf;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture g(int[] arg0, wf arg1) {
            long v14;
            long v18;
            long v22;
            long v26;
            long v36;
            long v40;
            long v42;
            long v49;
            long v58;
            long v65;
            long v67;
            long v73;
            long v76;
            long v80;
            long v94;
            long v96;
            long v97;
            long v99;
            long v102;
            long v105;
            long v113;
            long v116;
            long v120;
            long v126;
            long v127;
            long v129;
            long v134;
            long v135;
            long v136;
            long v138;
            long v139;
            long v140;
            long v141;
            long v142;

        v140 = 7045;
        v142 = py.a ^ 0x59E7CB87EF6B;
        v141 = py.a ^ 0x54F08F4248473752;
        if (((int)(NativeSupport.raw(22226, v134))) == 0) {
            v40 = Object.lookup();
            return null;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            return null;
            v40.findStatic();
            v58 = new Class[2];
            v58[0] = Integer.TYPE;
            v58[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v40;
            v67[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v67[2] = v65;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 22226, v73);
        }
        v14 = new Object[2];
        v18 = Integer.valueOf();
        v14[0] = v18;
        v22 = Long.valueOf();
        v14[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v140 = v26.intValue();
        v141 = CO.a(arg0);
        if (self.b == 0) {
            // label LABEL_70:
            return null;
        }
        v139 = self.b.K(v140);
        if (((int)(NativeSupport.raw(22227, v134))) == 0) {
            v76 = Object.lookup();
            v80 = new Class[1];
            v80[0] = Object.class;
            v138 = MethodType.methodType();
            v136 = new Class[1];
            v94 = env;
            NativeSupport.raw(a1, v136, 0);
            v127 = (int)(((int)(v136 >>> 32)) >>> 32);
            v96 = MethodType.methodType();
            return null;
            v127 = 6;
            v97 = MethodHandleNatives.linkMethodHandleConstant();
            v99 = new Class[1];
            v99[0] = O5.class;
            v136 = MethodType.methodType();
            return null;
            v102 = new Class[6];
            v105 = env;
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v102[3] = MethodType.class;
            v102[4] = MethodHandle.class;
            v102[5] = MethodType.class;
            v113 = MethodType.methodType();
            return null;
            v135 = v76.findStatic();
            return null;
            v129 = new Class[0];
            v116 = MethodType.methodType();
            v120 = new Object[6];
            v120[0] = v76;
            v120[1] = "apply";
            v120[2] = v116;
            v120[3] = v138;
            v120[4] = v97;
            v120[5] = v136;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v126 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 22227, v126);
        }
        new Object[0];
        v36 = InternalUtil.invokeSpread();
        if (v139 != 0) {
            v139 = v139.thenApply(v36);
            return null;
        }
        // goto LABEL_70;
    }

    // native EA: 0x46ef3f1b8a20  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture p(int[] arg0) {
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            int v27;
            long v37;
            long v40;
            long v42;
            long v49;
            long v58;
            long v65;
            long v67;
            long v73;
            long v76;
            long v80;
            int v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v111;
            long v117;
            long v121;
            long v127;
            long v128;
            long v130;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v141;

        v136.m256i_i64[0] = 0x208D000071E0;
        v10 = py.a ^ 0x208DE0400C29;
        v136.m256i_i64[2] = v10;
        v136.m256i_i64[1] = py.a ^ 0x65E2A3D10DF35D31;
        if (((int)(NativeSupport.raw(22229, v134))) == 0) {
            v40 = Object.lookup();
            return null;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v58 = new Class[2];
            v58[0] = Integer.TYPE;
            v58[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v40;
            v67[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v67[2] = v65;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 22229, v73);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v136.m256i_i32[0] = v24.intValue();
        v136.m256i_i64[1] = arg0;
        v136.m256i_i32[4] = 2;
        v136.m256i_i64[2] = new Object[v136.m256i_u32[4]];
        if (v136.m256i_i64[2] != 0) {
            *(v136.m256i_u64[2]) = *(v136.m256i_u64[1]);
            v27 = *(v136.m256i_u64[2]);
            v136.m256i_i64[1] = v136.m256i_i64[3];
            v136.m256i_i64[2] = v136.m256i_i64[3];
            v137 = 1;
            v136.m256i_i64[3] = v137;
            if (v136.m256i_i64[1] != 0) {
                *((v27) + 1)[0] = /*value unresolved*/ null;
                *(v136.m256i_u64[1]) = *v136.m256i_i8;
                v136.m256i_i64[0] = v136.m256i_i64[2];
                v136.m256i_i64[1] = v136.m256i_i64[2];
                v136.m256i_i64[2] = v136.m256i_i64[1];
                v136.m256i_i64[2] = Integer.valueOf(v136.m256i_u64[2]);
                v136.m256i_i32[6] = 0;
                v136.m256i_i64[2] = v136.m256i_i64[3];
                v136.m256i_i64[3] = v136.m256i_i64[2];
                if (v136.m256i_i64[1] != 0) {
                    v136.m256i_i64[1][0] = /*value unresolved*/ null;
                    v135 = self.g(v136);
                    if (((int)(NativeSupport.raw(22230, v134))) == 0) {
                        v76 = Object.lookup();
                        v80 = new Class[1];
                        v80[0] = Object.class;
                        v141 = MethodType.methodType();
                        v95 = ((long)(new Class[0])) >> 32;
                        v128 = (int)(v95 >>> 32);
                        v97 = MethodType.methodType();
                        return null;
                        v128 = 5;
                        v139 = MethodHandleNatives.linkMethodHandleConstant();
                        v99 = new Class[1];
                        v99[0] = L6.class;
                        v101 = MethodType.methodType();
                        return null;
                        v103 = new Class[6];
                        v103[0] = MethodHandles.Lookup.class;
                        v103[1] = String.class;
                        v103[2] = MethodType.class;
                        v103[3] = MethodType.class;
                        v103[4] = MethodHandle.class;
                        v103[5] = MethodType.class;
                        v111 = MethodType.methodType();
                        v138 = v76.findStatic();
                        return null;
                        v130 = new Class[0];
                        v117 = MethodType.methodType();
                        v121 = new Object[6];
                        v121[0] = v76;
                        v121[1] = "apply";
                        v121[2] = v117;
                        v121[3] = v141;
                        v121[4] = v139;
                        v121[5] = v101;
                        v134 = InternalUtil.invokeMethodHandle();
                        v134 = InternalUtil.spreadOf();
                        v127 = NewGlobalRef(v134);
                        v134 = sub_46EF4360ED20(env, 22230, v127);
                    }
                    new Object[0];
                    v37 = InternalUtil.invokeSpread();
                    v136.m256i_i64[0] = v37;
                    if (v135 != 0) {
                        v135 = v135.thenApply(v136);
                        return null;
                    }
                }
            }
        }
    }

    // native EA: 0x46ef3f1b7c50  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture A(int[] arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0x576400000D3E;
        v72.m256i_i64[2] = py.a ^ 0x57642DD9C0F8;
        v72.m256i_i64[1] = py.a ^ 0xCEC3FBF7B5FA1E1;
        if (((int)(NativeSupport.raw(22228, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 22228, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.g(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef3f1ba260  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture o(int[] arg0) {
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            int v27;
            long v37;
            long v40;
            long v42;
            long v49;
            long v58;
            long v65;
            long v67;
            long v73;
            long v76;
            long v80;
            int v91;
            long v93;
            long v94;
            long v96;
            long v99;
            long v102;
            long v110;
            long v113;
            long v117;
            long v123;
            long v124;
            long v126;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v138;

        v134.m256i_i64[0] = 0x197100001E64;
        v10 = py.a ^ 0x1971629DE93A;
        v134.m256i_i64[2] = v10;
        v134.m256i_i64[1] = py.a ^ 0x68FD64F1FF1E32B0;
        if (((int)(NativeSupport.raw(22231, v131))) == 0) {
            v40 = Object.lookup();
            return null;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v58 = new Class[2];
            v58[0] = Integer.TYPE;
            v58[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v40;
            v67[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v67[2] = v65;
            v131 = InternalUtil.invokeMethodHandle();
            v131 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(a1, 22231, v73);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v134.m256i_i32[0] = v24.intValue();
        v134.m256i_i64[1] = arg0;
        v134.m256i_i32[4] = 2;
        v134.m256i_i64[2] = new Object[v134.m256i_u32[4]];
        if (v134.m256i_i64[2] != 0) {
            *(v134.m256i_u64[2]) = *(v134.m256i_u64[1]);
            v27 = *(v134.m256i_u64[2]);
            v134.m256i_i64[1] = v134.m256i_i64[3];
            v134.m256i_i64[2] = v134.m256i_i64[3];
            v135 = 1;
            v134.m256i_i64[3] = v135;
            if (v134.m256i_i64[1] != 0) {
                *((v27) + 1)[0] = /*value unresolved*/ null;
                *(v134.m256i_u64[1]) = *v134.m256i_i8;
                v134.m256i_i64[0] = v134.m256i_i64[2];
                v134.m256i_i64[1] = v134.m256i_i64[2];
                v134.m256i_i64[2] = v134.m256i_i64[1];
                v134.m256i_i64[2] = Integer.valueOf(v134.m256i_u64[2]);
                v134.m256i_i32[6] = 0;
                v134.m256i_i64[2] = v134.m256i_i64[3];
                v134.m256i_i64[3] = v134.m256i_i64[2];
                if (v134.m256i_i64[1] != 0) {
                    v134.m256i_i64[1][0] = /*value unresolved*/ null;
                    v133 = self.g(v134);
                    if (((int)(NativeSupport.raw(22232, v131))) == 0) {
                        v76 = Object.lookup();
                        v80 = new Class[1];
                        v80[0] = Object.class;
                        v138 = MethodType.methodType();
                        v91 = ((long)(new Class[0])) >> 32;
                        v124 = (int)(v91 >>> 32);
                        v93 = MethodType.methodType();
                        return null;
                        v124 = 5;
                        v94 = MethodHandleNatives.linkMethodHandleConstant();
                        return null;
                        v96 = new Class[1];
                        v96[0] = L6.class;
                        v136 = MethodType.methodType();
                        return null;
                        v99 = new Class[6];
                        v102 = env;
                        NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
                        v99[1] = String.class;
                        v99[2] = MethodType.class;
                        v99[3] = MethodType.class;
                        v99[4] = MethodHandle.class;
                        v99[5] = MethodType.class;
                        v110 = MethodType.methodType();
                        return null;
                        v132 = v76.findStatic();
                        return null;
                        v126 = new Class[0];
                        v113 = MethodType.methodType();
                        v117 = new Object[6];
                        v117[0] = v76;
                        v117[1] = "apply";
                        v117[2] = v113;
                        v117[3] = v138;
                        v117[4] = v94;
                        v117[5] = v136;
                        v131 = InternalUtil.invokeMethodHandle();
                        v131 = InternalUtil.spreadOf();
                        v123 = NewGlobalRef(v131);
                        v131 = sub_46EF4360ED20(a1, 22232, v123);
                    }
                    new Object[0];
                    v37 = InternalUtil.invokeSpread();
                    v134.m256i_i64[0] = v37;
                    if (v133 != 0) {
                        v133 = v133.thenApply(v134);
                        return null;
                    }
                }
            }
        }
    }

    // native EA: 0x46ef3f1bba50  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture N(int[] arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0x247600006255;
        v72.m256i_i64[2] = py.a ^ 0x2476B07CB062;
        v72.m256i_i64[1] = py.a ^ 0x244C7799CF874E85;
        if (((int)(NativeSupport.raw(22233, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 22233, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.g(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef3f1bc6c0  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture w(int[] arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0xD7300005519;
        v72.m256i_i64[2] = py.a ^ 0xD7351FAFAA8;
        v72.m256i_i64[1] = py.a ^ 0x6B3B6BD302C079C4;
        if (((int)(NativeSupport.raw(22234, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 22234, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.g(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef3f1bd330  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture n(int[] arg0) {
            long v11;
            long v15;
            long v19;
            long v23;
            long v33;
            long v35;
            long v42;
            long v51;
            long v58;
            long v60;
            long v66;
            long v70;
            long v71;
            long v72;
            long v73;

        v72.m256i_i64[0] = 0xFAF00005DEE;
        v72.m256i_i64[2] = py.a ^ 0xFAFC436010B;
        v72.m256i_i64[1] = py.a ^ 0x548257D85BDD7132;
        if (((int)(NativeSupport.raw(22235, v70))) == 0) {
            v33 = Object.lookup();
            return null;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            v33.findStatic();
            v51 = new Class[2];
            v51[0] = Integer.TYPE;
            v51[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 22235, v66);
        }
        v11 = new Object[2];
        v15 = Integer.valueOf();
        v11[0] = v15;
        v19 = Long.valueOf();
        v11[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v72.m256i_i32[0] = v23.intValue();
        v72.m256i_i64[1] = arg0;
        v72.m256i_i64[2] = new Object[2];
        if (v72.m256i_i64[2] != 0) {
            *(v72.m256i_u64[2]) = *(v72.m256i_u64[1]);
            v72.m256i_i64[1] = v72.m256i_i64[3];
            v73 = 1;
            v72.m256i_i64[3] = v73;
            if (v72.m256i_i64[1] != 0) {
                v72.m256i_i64[3][0] = /*value unresolved*/ null;
                *(v72.m256i_u64[1]) = *v72.m256i_i8;
                v72.m256i_i64[0] = v72.m256i_i64[2];
                v72.m256i_i64[1] = v72.m256i_i64[2];
                v72.m256i_i64[2] = v72.m256i_i64[1];
                v72.m256i_i64[2] = Integer.valueOf(v72.m256i_u64[2]);
                v72.m256i_i32[6] = 0;
                v72.m256i_i64[2] = v72.m256i_i64[3];
                v72.m256i_i64[3] = v72.m256i_i64[2];
                if (v72.m256i_i64[1] != 0) {
                    v72.m256i_i64[1][0] = /*value unresolved*/ null;
                    v71 = self.g(v72);
                    return null;
                }
            }
        }
    }

    // native EA: 0x46ef3f1bdfa0  (([I)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture v(int[] arg0) {
            long v10;
            long v12;
            long v16;
            long v20;
            long v24;
            int v27;
            long v37;
            long v40;
            long v42;
            long v49;
            long v58;
            long v65;
            long v67;
            long v73;
            long v76;
            long v80;
            int v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v111;
            long v117;
            long v121;
            long v127;
            long v128;
            long v130;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v141;

        v136.m256i_i64[0] = 0x5C7800002DD4;
        v10 = py.a ^ 0x5C7839DBF1FC;
        v136.m256i_i64[2] = v10;
        v136.m256i_i64[1] = py.a ^ 0xFF5C2DC05CF010A;
        if (((int)(NativeSupport.raw(22236, v134))) == 0) {
            v40 = Object.lookup();
            return null;
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v49 = MethodType.methodType();
            v40.findStatic();
            v58 = new Class[2];
            v58[0] = Integer.TYPE;
            v58[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v40;
            v67[1] = "m";
            v67[2] = v65;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(env, 22236, v73);
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v136.m256i_i32[0] = v24.intValue();
        v136.m256i_i64[1] = arg0;
        v136.m256i_i32[4] = 2;
        v136.m256i_i64[2] = new Object[v136.m256i_u32[4]];
        if (v136.m256i_i64[2] != 0) {
            *(v136.m256i_u64[2]) = *(v136.m256i_u64[1]);
            v27 = *(v136.m256i_u64[2]);
            v136.m256i_i64[1] = v136.m256i_i64[3];
            v136.m256i_i64[2] = v136.m256i_i64[3];
            v137 = 1;
            v136.m256i_i64[3] = v137;
            if (v136.m256i_i64[1] != 0) {
                *((v27) + 1)[0] = /*value unresolved*/ null;
                *(v136.m256i_u64[1]) = *v136.m256i_i8;
                v136.m256i_i64[0] = v136.m256i_i64[2];
                v136.m256i_i64[1] = v136.m256i_i64[2];
                v136.m256i_i64[2] = v136.m256i_i64[1];
                v136.m256i_i64[2] = Integer.valueOf(v136.m256i_u64[2]);
                v136.m256i_i32[6] = 0;
                v136.m256i_i64[2] = v136.m256i_i64[3];
                v136.m256i_i64[3] = v136.m256i_i64[2];
                if (v136.m256i_i64[1] != 0) {
                    v136.m256i_i64[1][0] = /*value unresolved*/ null;
                    v135 = self.g(v136);
                    if (((int)(NativeSupport.raw(22237, v134))) == 0) {
                        v76 = Object.lookup();
                        v80 = new Class[1];
                        v80[0] = Object.class;
                        v141 = MethodType.methodType();
                        v95 = ((long)(new Class[0])) >> 32;
                        v128 = (int)(v95 >>> 32);
                        v97 = MethodType.methodType();
                        return null;
                        v128 = 5;
                        v139 = MethodHandleNatives.linkMethodHandleConstant();
                        v99 = new Class[1];
                        v99[0] = L6.class;
                        v101 = MethodType.methodType();
                        return null;
                        v103 = new Class[6];
                        v103[0] = MethodHandles.Lookup.class;
                        v103[1] = String.class;
                        v103[2] = MethodType.class;
                        v103[3] = MethodType.class;
                        v103[4] = MethodHandle.class;
                        v103[5] = MethodType.class;
                        v111 = MethodType.methodType();
                        v138 = v76.findStatic();
                        return null;
                        v130 = new Class[0];
                        v117 = MethodType.methodType();
                        v121 = new Object[6];
                        v121[0] = v76;
                        v121[1] = "apply";
                        v121[2] = v117;
                        v121[3] = v141;
                        v121[4] = v139;
                        v121[5] = v101;
                        v134 = InternalUtil.invokeMethodHandle();
                        v134 = InternalUtil.spreadOf();
                        v127 = NewGlobalRef(v134);
                        v134 = sub_46EF4360ED20(env, 22237, v127);
                    }
                    new Object[0];
                    v37 = InternalUtil.invokeSpread();
                    v136.m256i_i64[0] = v37;
                    if (v135 != 0) {
                        v135 = v135.thenApply(v136);
                        return null;
                    }
                }
            }
        }
    }

    // native EA: 0x46ef3f1bf7e0  (()Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    public CompletableFuture P() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v24;
            long v28;
            long v32;
            long v36;
            long v39;
            long v40;
            long v49;
            long v52;
            long v58;
            long v59;
            long v63;
            long v66;
            long v68;
            long v69;
            long v72;
            long v76;
            long v78;
            long v84;
            long v86;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v111;
            long v112;
            long v117;
            long v118;
            long v120;
            long v122;
            long v129;
            long v134;
            long v140;
            long v143;
            long v145;
            long v151;
            long v153;
            long v156;
            long v158;
            long v160;
            long v167;
            long v176;
            long v181;
            long v183;
            long v185;
            long v191;
            long v192;
            long v197;
            long v202;
            long v203;
            long v207;
            long v208;
            long v211;
            long v213;
            long v220;
            long v225;
            long v234;
            long v236;
            long v242;
            long v245;
            long v249;
            long v264;
            long v267;
            long v270;
            long v278;
            long v282;
            long v287;
            long v293;
            long v295;
            long v297;
            long v304;
            long v312;
            long v317;
            long v320;
            long v322;
            long v328;
            long v331;
            long v332;
            long v333;
            long v337;
            long v339;
            long v340;
            long v341;
            long v342;
            long v344;
            long v345;
            long v346;
            long v347;

        v8 = py.a ^ 0x1205AED1D4DE;
        if (((int)(NativeSupport.raw(22246, v339))) == 0) {
            v120 = Object.lookup();
            return null;
            v122 = new Class[3];
            v122[0] = MethodHandles.Lookup.class;
            v122[1] = String.class;
            v122[2] = MethodType.class;
            v129 = MethodType.methodType();
            v346 = v120.findStatic();
            return null;
            v134 = new Class[2];
            v140 = GetStaticObjectField(Long.class);
            v134[0] = v140;
            v134[1] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v120;
            v145[1] = "R";
            v145[2] = v143;
            v339 = InternalUtil.invokeMethodHandle();
            v339 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v339);
            v339 = sub_46EF4360ED20(a1, 22246, v151);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self == 0) {
            v153 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_180;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
        }
        if (py.class == 0) {
            // goto LABEL_179;
        }
        if (self.b == 0) {
            // goto LABEL_179;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_143;
        }
        v341 = 5312;
        v342 = py.a ^ 0x5C35A2F88B3D3815;
        if (((int)(NativeSupport.raw(22247, v339))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_143;
            }
            if (lookup == 0) {
                // goto LABEL_143;
            }
            v158 = Object.lookup();
            // goto LABEL_143;
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_299;
            }
            v160 = NativeSupport.raw(a1, 3, Class.class, 0);
            v68 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_299;
            }
            NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
            v68 = env;
            if (String.class == 0) {
                // goto LABEL_299;
            }
            NativeSupport.raw(a1, v160, 1, String.class);
            v68 = env;
            if (MethodType.class == 0) {
                // goto LABEL_299;
            }
            NativeSupport.raw(a1, v160, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_143;
            }
            v167 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            // goto LABEL_143;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_143;
            }
            v78 = env;
            if (self.findStatic == 0) {
                // goto LABEL_300;
            }
            NativeSupport.raw(a1, "a");
            v158.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (Integer.class == 0) {
                // goto LABEL_143;
            }
            v84 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_301;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v68 = env;
            if (Class.class == 0) {
                // goto LABEL_299;
            }
            v176 = NativeSupport.raw(a1, 2, Class.class, 0);
            v176[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_143;
            }
            v84 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_301;
            }
            v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v176[1] = v181;
            if (MethodType.class == 0) {
                // goto LABEL_143;
            }
            v183 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v68 = env;
            if (Object.class == 0) {
                // goto LABEL_299;
            }
            v185 = NativeSupport.raw(a1, 3, Object.class, 0, v176, v167);
            v185[0] = v158;
            v185[1] = "mJ\u88c3\u0100\u0101\u0101\u7700\u4400\u2400\uc300\u00b3\uabc3\u7a00\u5200\uc300\u00a3\u616c\u626d\u6164\u6324\u6572\u7461\u24650\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3024\u73002\u616c\u626d\u6164\u6324\u6e6f\u6966\u6d72\u6d49\u6f70\u7472\u3124\u6900\u6700\uc300\u008eS\ub6c3\u4600\u3b50\u3971\u753b\u3b52\u7668\u513bb\u5046\u71009\u5275\u6800v\u6251\u6c00\u6d61\u6462\u2461\u6572\u7266\u7365\u24680l\u616c\u626d\u6164\u6f24\u506e\u6f72\u6966\u656c\u6843\u6e61\u6567\u24640\u92c3\u0100+O\u89c3\u4d00\u3b51\u634d\u4d00Q\u634d\u6a00\u3b62\u595f\u5f3b\u3b6f\u7941\u6a00b\u595f\u5f00o\u7941\uc300\u008ay\u8cc3\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6553\u7672\u7265\u6349\u6e6f\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3124\u6c00\u6d61\u6462\u2461\u6f64\u6e77\u6f6c\u6461\u6b53\u6e69\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u5064\u6f72\u6966\u656c\u6d49\u6761\u24650\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24770\u616c\u626d\u6164\u7224\u7165\u6575\u7473\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u7270\u6665\u7465\u6863\u6557\u7362\u7469\u4665\u6972\u6e65\u7364\u3024\u6a00\u6c00\u6d61\u6462\u2461\u6566";
            v185[2] = v183;
            if (InternalUtil.class == 0) {
                // goto LABEL_143;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_143;
            }
            v339 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_143;
            }
            v339 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            v191 = NewGlobalRef(v339);
            v339 = sub_46EF4360ED20(a1, 22247, v191);
        }
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_175;
        }
        v24 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_179;
        }
        v28 = Integer.valueOf();
        v24[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_143;
        }
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        if (Long.class == 0) {
            // goto LABEL_179;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_179;
        }
        v32 = Long.valueOf();
        v24[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_143;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_179;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_179;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_179;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_143;
        }
        if (Integer.class == 0) {
            // goto LABEL_179;
        }
        if (self.intValue == 0) {
            // goto LABEL_179;
        }
        v341 = v36.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_143;
        }
        v39 = env;
        if (yH.class == 0) {
            v192 = NativeSupport.raw(a1);
            // goto LABEL_181;
        }
        v40 = NativeSupport.raw(a1, yH.class);
        if (v40 == 0) {
            // goto LABEL_179;
        }
        if (yH.class == 0) {
            // goto LABEL_179;
        }
        if (yH.class == 0) {
            // goto LABEL_179;
        }
        if (self. >= init>) {
            // goto LABEL_179;
        }
        if (v40 != 0) {
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (p_.class == 0) {
                // goto LABEL_179;
            }
            if (self.K == 0) {
                // goto LABEL_179;
            }
            if (self.b != 0) {
                v340 = self.b.K(v341);
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (((int)(NativeSupport.raw(22248, v339))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_143;
                    }
                    if (lookup == 0) {
                        // goto LABEL_143;
                    }
                    v245 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_143;
                    }
                    v68 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v249 = NativeSupport.raw(a1, 1, Class.class, 0);
                    v249[0] = Object.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_143;
                    }
                    if (MethodType.methodType == 0) {
                        // goto LABEL_143;
                    }
                    v345 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (py.class == 0) {
                        // goto LABEL_143;
                    }
                    if (MethodHandleNatives.class == 0) {
                        // goto LABEL_143;
                    }
                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                        // goto LABEL_143;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_143;
                    }
                    v68 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v344 = NativeSupport.raw(a1, 1, Class.class, 0);
                    v68 = env;
                    if (O5.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v344, 0, O5.class);
                    if (MethodType.class == 0) {
                        // goto LABEL_143;
                    }
                    v331 = (int)(((int)(v344 >>> 32)) >>> 32);
                    v264 = MethodType.methodType();
                    v78 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_300;
                    }
                    v337 = NativeSupport.raw(a1, "lambda$reset$0");
                    v331 = 6;
                    v346 = MethodHandleNatives.linkMethodHandleConstant();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v68 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v267 = NativeSupport.raw(a1, 1, Class.class, 0, v331, py.class, v337, v264);
                    v267[0] = O5.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_143;
                    }
                    v344 = MethodType.methodType();
                    // goto LABEL_143;
                    v68 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v270 = NativeSupport.raw(a1, 6, Class.class, 0, v267);
                    v68 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v270, 0, MethodHandles.Lookup.class);
                    v68 = env;
                    if (String.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v270, 1, String.class);
                    v68 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v270, 2, MethodType.class);
                    v270[3] = MethodType.class;
                    v68 = env;
                    if (MethodHandle.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v270, 4, MethodHandle.class);
                    v68 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v270, 5, MethodType.class);
                    v278 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    // goto LABEL_143;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_143;
                    }
                    v78 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_300;
                    }
                    v332 = NativeSupport.raw(a1, "metafactory");
                    v347 = v245.findStatic();
                    // goto LABEL_143;
                    v68 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v333 = NativeSupport.raw(a1, 0, Class.class, 0, v332, v278);
                    v282 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v68 = env;
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    v287 = NativeSupport.raw(a1, 6, Object.class, 0, v333);
                    v287[0] = v245;
                    v287[1] = "apply";
                    v287[2] = v282;
                    v287[3] = v345;
                    v287[4] = v346;
                    v287[5] = v344;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_143;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_143;
                    }
                    v339 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_143;
                    }
                    v339 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v293 = NewGlobalRef(v339);
                    v339 = sub_46EF4360ED20(a1, 22248, v293);
                }
                v23 = env;
                if (Object.class == 0) {
                    // goto LABEL_175;
                }
                NativeSupport.raw(a1, 0, Object.class, 0);
                if (InternalUtil.class == 0) {
                    // goto LABEL_179;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_179;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_179;
                }
                v49 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_143;
                }
                // label LABEL_179:
                v192 = NativeSupport.exceptionOccurred();
                // goto LABEL_181;
                if (v340 != 0) {
                    v340 = v340.method(v49);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (((int)(NativeSupport.raw(22267, v339))) != 0) {
                        // goto LABEL_59;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_143;
                    }
                    if (lookup == 0) {
                        // goto LABEL_143;
                    }
                    v295 = Object.lookup();
                    // goto LABEL_143;
                    v68 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v297 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v68 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v297, 0, MethodHandles.Lookup.class);
                    v68 = env;
                    if (String.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v297, 1, String.class);
                    v68 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v297, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_143;
                    }
                    v304 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    // goto LABEL_143;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_143;
                    }
                    v78 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_300;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v345 = v295.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_143;
                    }
                    v84 = env;
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v68 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v312 = NativeSupport.raw(a1, 2, Class.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_143;
                    }
                    v84 = env;
                    v317 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v312[0] = v317;
                    v312[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_143;
                    }
                    v320 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v68 = env;
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    v322 = NativeSupport.raw(a1, 3, Object.class, 0, v312, v304);
                    v322[0] = v295;
                    v322[1] = "R";
                    v322[2] = v320;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_143;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_143;
                    }
                    v339 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_143;
                    }
                    v339 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v328 = NewGlobalRef(v339);
                    v339 = sub_46EF4360ED20(a1, 22267, v328);
                    // label LABEL_59:
                    v23 = env;
                    v52 = NativeSupport.raw(a1, 2, Object.class, 0);
                    v58 = Long.valueOf();
                    v52[0] = v58;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v59 = Long.valueOf();
                    v52[1] = v59;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v63 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v341 = (int)(v63.booleanValue());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (((int)v341) != 0) {
                        return null;
                    }
                    v341 = 3;
                    v341 = new int[3];
                    if (v341 == 0) {
                        // goto LABEL_143;
                    }
                    if (((int)(NativeSupport.raw(22268, v339))) != 0) {
                        // goto LABEL_104;
                    }
                    // label LABEL_143:
                    v118 = NativeSupport.exceptionOccurred();
                    // goto LABEL_144;
                    v68 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v69 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v68 = env;
                    // label LABEL_299:
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_144;
                    NativeSupport.raw(a1, v69, 2, v72);
                    if (methodType == 0) {
                        // goto LABEL_143;
                    }
                    v76 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    // goto LABEL_143;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_143;
                    }
                    v78 = env;
                    NativeSupport.raw(a1, aBxes);
                    v345 = v66.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_143;
                    }
                    v84 = env;
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v68 = env;
                    if (Class.class == 0) {
                        // goto LABEL_299;
                    }
                    v86 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v68 = env;
                    if (Object.class == 0) {
                        // goto LABEL_299;
                    }
                    NativeSupport.raw(a1, v86, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_143;
                    }
                    v84 = env;
                    v92 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v86[1] = v92;
                    v86[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_143;
                    }
                    v95 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    v68 = env;
                    v97 = NativeSupport.raw(a1, 3, Object.class, 0, v86, v76);
                    v97[0] = v66;
                    v97[1] = "R";
                    v97[2] = v95;
                    v339 = InternalUtil.invokeMethodHandle();
                    v339 = InternalUtil.spreadOf();
                    v103 = NewGlobalRef(v339);
                    v339 = sub_46EF4360ED20(a1, 22268, v103);
                    // label LABEL_104:
                    v68 = env;
                    v105 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v105[0] = v341;
                    v111 = Long.valueOf();
                    v105[1] = v111;
                    v112 = Long.valueOf();
                    v105[2] = v112;
                    InternalUtil.invokeSpread();
                    v117 = env;
                    if (NativeSupport.hasException()) {
                        v118 = NativeSupport.raw(a1);
                        // goto LABEL_144;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return null;
                    }
                    // goto LABEL_143;
                    // goto LABEL_299;
                    // goto LABEL_143;
                    // goto LABEL_299;
                    // goto LABEL_301;
                    // label LABEL_300:
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_144;
                    // goto LABEL_179;
                    // label LABEL_175:
                    v192 = NativeSupport.raw(a1);
                    // goto LABEL_181;
                    // label LABEL_301:
                    v118 = NativeSupport.raw(a1);
                    // label LABEL_144:
                    v156 = env;
                    if ((NativeSupport.raw(a1, v118, Pl.class)) != 0) {
                        // label LABEL_184:
                        if (((int)(NativeSupport.raw(22269, v339))) == 0) {
                            v211 = Object.lookup();
                            return null;
                            v213 = new Class[3];
                            v213[0] = MethodHandles.Lookup.class;
                            v213[1] = String.class;
                            v213[2] = MethodType.class;
                            v220 = MethodType.methodType();
                            return null;
                            v211.findStatic();
                            return null;
                            v225 = new Class[3];
                            v225[0] = Object.class;
                            v225[1] = Long.TYPE;
                            v225[2] = Long.TYPE;
                            v234 = MethodType.methodType();
                            v236 = new Object[3];
                            v236[0] = v211;
                            v236[1] = "R";
                            v236[2] = v234;
                            v339 = InternalUtil.invokeMethodHandle();
                            v339 = InternalUtil.spreadOf();
                            v242 = NewGlobalRef(v339);
                            v339 = sub_46EF4360ED20(a1, 22269, v242);
                        }
                        v197 = new Object[3];
                        v197[0] = v118;
                        v202 = Long.valueOf();
                        v197[1] = v202;
                        v203 = Long.valueOf();
                        v197[2] = v203;
                        v207 = InternalUtil.invokeSpread();
                        if (v207 == 0) {
                            return null;
                        }
                        v208 = env;
                        // label LABEL_198:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // goto LABEL_197;
                    // goto LABEL_196;
                }
            }
        }
        v153 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_179;
        // label LABEL_180:
        v192 = NativeSupport.raw(a1);
        // label LABEL_181:
        v156 = env;
        if ((NativeSupport.raw(a1, v192, Pl.class)) != 0) {
            // goto LABEL_184;
        }
        // label LABEL_197:
        v208 = env;
        // goto LABEL_198;
        // label LABEL_196:
        NativeSupport.raw(a1);
        // goto LABEL_197;
    }

    // native EA: 0x46ef3f1c3590  ((Ljava/util/function/Consumer;)V)
    // lift confidence: low
    public void C(Consumer arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v28;
            long v29;
            long v33;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            long v51;
            long v55;
            long v60;
            long v61;
            long v66;
            long v68;
            long v75;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v100;
            long v103;
            long v105;
            long v106;
            long v112;
            long v113;
            long v117;
            long v119;
            long v120;
            long v122;
            long v126;
            long v128;
            long v140;
            long v144;
            long v146;
            long v148;
            long v155;
            long v157;
            long v163;
            long v164;
            long v169;
            long v171;
            long v174;
            long v175;
            long v178;
            long v183;
            long v184;
            long v188;
            long v189;
            long v192;
            long v194;
            long v201;
            long v206;
            long v215;
            long v217;
            long v223;
            long v227;
            long v229;
            long v230;
            long v232;
            long v234;
            long v238;
            long v239;
            long v246;
            long v248;
            long v254;
            long v256;
            long v261;
            long v264;
            long v266;
            long v272;
            long v273;
            long v276;
            long v281;
            long v289;
            long v297;
            long v299;
            long v303;
            long v309;
            long v311;
            long v317;
            long v321;
            long v323;
            long v330;
            long v338;
            long v350;
            long v352;
            long v358;
            long v360;
            long v361;
            long v364;
            long v370;
            long v372;
            long v373;
            long v375;
            long v376;
            long v378;
            long v381;
            long v382;

        v9 = py.a ^ 0x3B7A40EE6173;
        if (((int)(NativeSupport.raw(22238, v375))) == 0) {
            v66 = Object.lookup();
            return;
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v75 = MethodType.methodType();
            v378 = v66.findStatic();
            return;
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v66;
            v91[1] = "R";
            v91[2] = v89;
            v375 = InternalUtil.invokeMethodHandle();
            v375 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v375);
            v375 = sub_46EF4360ED20(a1, 22238, v97);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v373 = Objects.requireNonNull(arg0);
        if (self == 0) {
            v99 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_199;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
        }
        if (py.class == 0) {
            // goto LABEL_89;
        }
        if (self.b == 0) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v373 = 4;
        if (((int)(NativeSupport.raw(23115, v375))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_89;
            }
            if (lookup == 0) {
                // goto LABEL_89;
            }
            v122 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_89;
            }
            if (Void.class == 0) {
                // goto LABEL_89;
            }
            v126 = env;
            if (Void.TYPE != 0) {
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v28 = env;
                if (Class.class == 0) {
                    // goto LABEL_277;
                }
                v128 = NativeSupport.raw(a1, 1, Class.class, 0);
                v28 = env;
                if (Object.class == 0) {
                    // goto LABEL_277;
                }
                NativeSupport.raw(a1, v128, 0, Object.class);
                if (MethodType.class == 0) {
                    // goto LABEL_89;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_89;
                }
                v382 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                if (py.class == 0) {
                    // goto LABEL_89;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_89;
                }
                v126 = env;
                v381 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                v28 = env;
                if (Class.class == 0) {
                    // goto LABEL_277;
                }
                v140 = NativeSupport.raw(a1, 2, Class.class, 0);
                v28 = env;
                if (Consumer.class == 0) {
                    // goto LABEL_277;
                }
                NativeSupport.raw(a1, v140, 0, Consumer.class);
                v28 = env;
                if (O5.class == 0) {
                    // goto LABEL_277;
                }
                NativeSupport.raw(a1, v140, 1, O5.class);
                if (MethodType.class == 0) {
                    // goto LABEL_89;
                }
                v360 = (int)(((int)(v140 >>> 32)) >>> 32);
                v144 = MethodType.methodType();
                v146 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_128:
                    v100 = NativeSupport.raw(a1);
                    // goto LABEL_90;
                }
                v370 = NativeSupport.raw(a1, "lambda$onChanged$0");
                v360 = 6;
                v273 = MethodHandleNatives.linkMethodHandleConstant();
                v126 = env;
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v28 = env;
                v276 = NativeSupport.raw(a1, 1, Class.class, 0, v360, py.class, v370, v144);
                v276[0] = O5.class;
                if (MethodType.class == 0) {
                    // goto LABEL_89;
                }
                v378 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                if (CallSite.class == 0) {
                    // goto LABEL_89;
                }
                v28 = env;
                v281 = NativeSupport.raw(a1, 6, Class.class, 0, v276);
                v28 = env;
                NativeSupport.raw(a1, v281, 0, MethodHandles.Lookup.class);
                v28 = env;
                NativeSupport.raw(a1, v281, 1, String.class);
                v28 = env;
                NativeSupport.raw(a1, v281, 2, MethodType.class);
                v281[3] = MethodType.class;
                v28 = env;
                NativeSupport.raw(a1, v281, 4, MethodHandle.class);
                v28 = env;
                NativeSupport.raw(a1, v281, 5, MethodType.class);
                v289 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                if (LambdaMetafactory.class == 0) {
                    // goto LABEL_89;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_89;
                }
                v146 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_128;
                }
                v364 = NativeSupport.raw(a1, "metafactory");
                v376 = v122.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                if (Consumer.class == 0) {
                    // goto LABEL_89;
                }
                v28 = env;
                v297 = NativeSupport.raw(a1, 1, Class.class, 0, v364, v289);
                v297[0] = Consumer.class;
                if (MethodType.class == 0) {
                    // goto LABEL_89;
                }
                v299 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                v28 = env;
                v303 = NativeSupport.raw(a1, 6, Object.class, 0, v297);
                v303[0] = v122;
                v303[1] = "accept";
                v303[2] = v299;
                v303[3] = v382;
                v303[4] = v273;
                v303[5] = v378;
                if (InternalUtil.class == 0) {
                    // goto LABEL_89;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_89;
                }
                v375 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_89;
                }
                v375 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_89;
                }
                v309 = NewGlobalRef(v375);
                v375 = sub_46EF4360ED20(a1, 23115, v309);
                // goto LABEL_23;
                // label LABEL_277:
                v100 = NativeSupport.raw(a1);
                // goto LABEL_90;
        }
            v100 = NativeSupport.raw(a1);
            // goto LABEL_90;
        }
        // label LABEL_23:
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_277;
        }
        v29 = NativeSupport.raw(a1, 1, Object.class, 0);
        v29[0] = arg0;
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v33 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (p_.class == 0) {
            // goto LABEL_89;
        }
        if (self.L == 0) {
            // goto LABEL_89;
        }
        if (self.b == 0) {
            v99 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_89;
            // label LABEL_199:
            v100 = NativeSupport.raw(a1);
            // goto LABEL_90;
        }
        self.b.L(v373);
        if (NativeSupport.hasException()) {
            // label LABEL_89:
            v100 = NativeSupport.exceptionOccurred();
            // label LABEL_90:
            v103 = env;
            if (Pl.class == 0) {
                // goto LABEL_164;
            }
            if ((NativeSupport.raw(a1, v100, Pl.class)) == 0) {
                // goto LABEL_165;
            }
            // goto LABEL_92;
        }
        if (v21 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(23121, v375))) != 0) {
            // goto LABEL_35;
        }
        if (Object.class == 0) {
            // goto LABEL_208;
        }
        if (lookup == 0) {
            // goto LABEL_208;
        }
        v229 = Object.lookup();
        // goto LABEL_208;
        v238 = env;
        if (Class.class == 0) {
            // goto LABEL_249;
        }
        v239 = NativeSupport.raw(a1, 3, Class.class, 0);
        v238 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_249;
        }
        NativeSupport.raw(a1, v239, 0, MethodHandles.Lookup.class);
        v238 = env;
        if (String.class == 0) {
            // goto LABEL_249;
        }
        NativeSupport.raw(a1, v239, 1, String.class);
        v238 = env;
        if (MethodType.class == 0) {
            // goto LABEL_249;
        }
        NativeSupport.raw(a1, v239, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_208;
        }
        v246 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        // goto LABEL_208;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_208;
        }
        v248 = env;
        if (self.findStatic == 0) {
            v230 = NativeSupport.raw(a1);
            // goto LABEL_209;
        }
        NativeSupport.raw(a1, aBxes);
        v229.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        if (Boolean.class == 0) {
            // goto LABEL_208;
        }
        v254 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_320;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v238 = env;
        if (Class.class == 0) {
            // label LABEL_249:
            v230 = NativeSupport.raw(a1);
            // goto LABEL_209;
        }
        v256 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_208;
        }
        v254 = env;
        if (Long.TYPE == 0) {
            // label LABEL_320:
            v230 = NativeSupport.raw(a1);
            // label LABEL_209:
            v232 = env;
            if ((NativeSupport.raw(a1, v230, Pl.class)) == 0) {
                if ((v230 instanceof Pl) == 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_151;
            }
            // label LABEL_92:
            if (((int)(NativeSupport.raw(23126, v375))) != 0) {
                // goto LABEL_93;
            }
            if (Object.class == 0) {
                // goto LABEL_109;
            }
            if (lookup == 0) {
                // goto LABEL_109;
            }
            v119 = Object.lookup();
            // goto LABEL_109;
            v105 = env;
            if (Class.class == 0) {
                // goto LABEL_148;
            }
            v148 = NativeSupport.raw(a1, 3, Class.class, 0);
            v105 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            v105 = env;
            if (String.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v148, 1, String.class);
            v105 = env;
            if (MethodType.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v148, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_109;
            }
            v155 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            // goto LABEL_109;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_109;
            }
            v157 = env;
            if (self.findStatic == 0) {
                v120 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            v361 = NativeSupport.raw(a1, aBxes);
            v119.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v163 = env;
            v164 = NativeSupport.raw(a1, 3, Class.class, 0, v361, v155);
            v163 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_147;
            }
            v169 = env;
            if (Long.TYPE == 0) {
                v175 = NativeSupport.raw(a1);
                // goto LABEL_286;
            }
            v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[1] = v171;
            v164[2] = Long.TYPE;
            // label LABEL_147:
            // label LABEL_286:
            if ((v175 instanceof Pl) == 0) {
                v189 = env;
                // goto LABEL_166;
            }
            // goto LABEL_152;
            v163 = env;
            v311 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
            v311[0] = v119;
            v311[1] = "R";
            v311[2] = v174;
            v375 = InternalUtil.invokeMethodHandle();
            v375 = InternalUtil.spreadOf();
            v317 = NewGlobalRef(v375);
            v375 = sub_46EF4360ED20(a1, 23126, v317);
            // label LABEL_93:
            v105 = env;
            v106 = NativeSupport.raw(a1, 3, Object.class, 0);
            v106[0] = v175;
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            if (Long.class == 0) {
                // goto LABEL_109;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_109;
            }
            v112 = Long.valueOf();
            v106[1] = v112;
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            v113 = Long.valueOf();
            v106[2] = v113;
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_109;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_109;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_109;
            }
            v117 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_109;
            }
            if (v117 != 0) {
                Throw();
                // label LABEL_109:
                v120 = NativeSupport.exceptionOccurred();
                // goto LABEL_149;
            }
            v227 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_109;
            v120 = NativeSupport.raw(a1);
            // label LABEL_149:
            v103 = env;
            if ((NativeSupport.raw(a1, v120, Pl.class)) != 0) {
                // label LABEL_151:
                // label LABEL_152:
                if (((int)(NativeSupport.raw(23130, v375))) == 0) {
                    v192 = Object.lookup();
                    return;
                    v194 = new Class[3];
                    v194[0] = MethodHandles.Lookup.class;
                    v194[1] = String.class;
                    v194[2] = MethodType.class;
                    v201 = MethodType.methodType();
                    return;
                    v192.findStatic();
                    return;
                    v206 = new Class[3];
                    v206[0] = Object.class;
                    v206[1] = Long.TYPE;
                    v206[2] = Long.TYPE;
                    v215 = MethodType.methodType();
                    v217 = new Object[3];
                    v217[0] = v192;
                    v217[1] = "R";
                    v217[2] = v215;
                    v375 = InternalUtil.invokeMethodHandle();
                    v375 = InternalUtil.spreadOf();
                    v223 = NewGlobalRef(v375);
                    v375 = sub_46EF4360ED20(a1, 23130, v223);
                }
                v178 = new Object[3];
                v178[0] = v120;
                v183 = Long.valueOf();
                v178[1] = v183;
                v184 = Long.valueOf();
                v178[2] = v184;
                v188 = InternalUtil.invokeSpread();
                if (v188 == 0) {
                    return;
                }
                v189 = env;
                // label LABEL_166:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_165:
            v189 = env;
            // goto LABEL_166;
            // label LABEL_164:
            NativeSupport.raw(a1);
            // goto LABEL_165;
            // label LABEL_148:
            v120 = NativeSupport.raw(a1);
            // goto LABEL_149;
            // goto LABEL_147;
            v175 = NativeSupport.raw(a1);
            // goto LABEL_286;
            NativeSupport.exceptionOccurred();
            // label LABEL_222:
            // goto LABEL_165;
            // goto LABEL_221;
        }
        v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v256[0] = v261;
        v256[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_208;
        }
        v264 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        v238 = env;
        if (Object.class == 0) {
            // goto LABEL_249;
        }
        v266 = NativeSupport.raw(a1, 3, Object.class, 0, v256, v246);
        v266[0] = v229;
        v266[1] = "R";
        v266[2] = v264;
        if (InternalUtil.class == 0) {
            // goto LABEL_208;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_208;
        }
        v375 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_208;
        }
        v375 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        v272 = NewGlobalRef(v375);
        v375 = sub_46EF4360ED20(a1, 23121, v272);
        // label LABEL_35:
        v36 = env;
        if (Object.class == 0) {
            v234 = NativeSupport.raw(a1);
            // label LABEL_217:
            v232 = env;
            if ((NativeSupport.raw(a1, v234, Pl.class)) == 0) {
                if ((v234 instanceof Pl) == 0) {
                    // goto LABEL_165;
                }
                // goto LABEL_151;
            }
            // goto LABEL_92;
            // label LABEL_221:
            NativeSupport.raw(a1);
            // goto LABEL_222;
        }
        v37 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_215;
        }
        if (Long.class == 0) {
            // goto LABEL_215;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_215;
        }
        v43 = Long.valueOf();
        v37[0] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        v44 = Long.valueOf();
        v37[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_215;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_215;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_215;
        }
        v48 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_208:
            v230 = NativeSupport.exceptionOccurred();
            // goto LABEL_209;
        }
        // label LABEL_215:
        v234 = NativeSupport.exceptionOccurred();
        // goto LABEL_217;
        v372 = (int)(v48.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_208;
        }
        v372 = v372 == 0;
        if (((int)(NativeSupport.raw(23131, v375))) == 0) {
            v321 = Object.lookup();
            return;
            v323 = new Class[3];
            v323[0] = MethodHandles.Lookup.class;
            v323[1] = String.class;
            v323[2] = MethodType.class;
            v330 = MethodType.methodType();
            return;
            v321.findStatic();
            v338 = new Class[3];
            v338[0] = Boolean.TYPE;
            v338[1] = Long.TYPE;
            v338[2] = Long.TYPE;
            v350 = MethodType.methodType();
            v352 = new Object[3];
            v352[0] = v321;
            v352[1] = "R";
            v352[2] = v350;
            v375 = InternalUtil.invokeMethodHandle();
            v375 = InternalUtil.spreadOf();
            v358 = NewGlobalRef(v375);
            v375 = sub_46EF4360ED20(a1, 23131, v358);
        }
        v51 = new Object[3];
        v55 = Boolean.valueOf();
        v51[0] = v55;
        v60 = Long.valueOf();
        v51[1] = v60;
        v61 = Long.valueOf();
        v51[2] = v61;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3f1c74a0  (([Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: low
    private CompletableFuture g(Object[] arg0) {
            byte v8;
            byte v13;
            long v22;
            long v30;
            long v34;
            long v48;
            long v50;
            long v51;
            long v53;
            long v56;
            long v59;
            long v67;
            long v70;
            long v74;
            long v80;
            long v81;
            long v83;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v95;

        if (self == 0) {
        }
        v92 = 0;
        if (arg0 == 0) {
            // goto LABEL_38;
        }
        if ((((int)v92) >= arg0.length) || (((int)v92) < 0)) {
            // label LABEL_39:
            // goto LABEL_40;
        }
        v91 = arg0[v92];
        v8 = v91 instanceof Integer;
        if (v8 == 0) {
            // label LABEL_43:
            // label LABEL_40:
            return null;
        }
        if (v91 == 0) {
            // label LABEL_38:
            // goto LABEL_40;
        }
        v91 = v91.intValue();
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_39;
        }
        v13 = arg0[1] instanceof int[];
        if (v13 == 0) {
            // goto LABEL_43;
        }
        v92 = CO.C(arg0[1]);
        if (self.b == 0) {
            // goto LABEL_38;
        }
        v90 = self.b.K(v91);
        if (((int)(NativeSupport.raw(22239, v89))) == 0) {
            v30 = Object.lookup();
            v34 = new Class[1];
            v34[0] = Object.class;
            v95 = MethodType.methodType();
            v88 = new Class[1];
            v48 = env;
            NativeSupport.raw(a1, v88, 0);
            v81 = (int)(((int)(v88 >>> 32)) >>> 32);
            v50 = MethodType.methodType();
            return null;
            v81 = 6;
            v51 = MethodHandleNatives.linkMethodHandleConstant();
            v53 = new Class[1];
            v53[0] = O5.class;
            v88 = MethodType.methodType();
            return null;
            v56 = new Class[6];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v56[3] = MethodType.class;
            v56[4] = MethodHandle.class;
            v56[5] = MethodType.class;
            v67 = MethodType.methodType();
            return null;
            v87 = v30.findStatic();
            return null;
            v83 = new Class[0];
            v70 = MethodType.methodType();
            v74 = new Object[6];
            v74[0] = v30;
            v74[1] = "apply";
            v74[2] = v70;
            v74[3] = v95;
            v74[4] = v51;
            v74[5] = v88;
            v89 = InternalUtil.invokeMethodHandle();
            v89 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(a1, 22239, v80);
        }
        new Object[0];
        v22 = InternalUtil.invokeSpread();
        if (v90 != 0) {
            v90 = v90.thenApply(v22);
            return null;
        }
        // goto LABEL_38;
    }

    // native EA: 0x46ef3f1c8490  ((Ljava/util/function/Consumer;La/O5;)V)
    // lift confidence: high
    private static void lambda$onChanged$0(Consumer arg0, O5 arg1) {
        if (arg0 != 0) {
            arg0.accept(CO.p(arg1));
        }
    }

    // native EA: 0x46ef3f1c8600  ((La/O5;)Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$reset$0(O5 arg0) {
            long v12;

        v12 = CO.o(arg0);
        if (v12 != 0) {
            v12 = (int)(v12.aZ());
            v12 = Boolean.valueOf(v12);
        }
            return v12 = Boolean.valueOf(v12);
    }

    // native EA: 0x46ef3f1c8810  ((La/O5;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$list$0(O5 arg0) {
        return null;
    }

    public static void Z(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3f1c8820  (()[I)
    // lift confidence: high
    public static int[] c() {
            return py.n;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f1c88c0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f1c88d0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x235A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (py.d == 0) {
            // goto LABEL_206;
        }
        v158 = py.d.get(v9);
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
        if (py.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= py.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(py.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(py.c, v40, 2);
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
        if (py.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = py.e.get(v158);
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
            if (((int)(NativeSupport.raw(22240, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 22240, v119);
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
            if (((int)(NativeSupport.raw(22241, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 22241, v125);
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
                        if (((int)(NativeSupport.raw(22242, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x790070002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 22242, v155);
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
            if (py.class == 0) {
                // goto LABEL_185;
            }
            if (py.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (py.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, py.class, py.e);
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
        if (py.d == 0) {
            // goto LABEL_206;
        }
        v158 = py.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3f1cabe0  ((IJIIJ)I)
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

    // native EA: 0x46ef3f1cacb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = py.a(v73);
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

    // native EA: 0x46ef3f1cb8b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (py.class == 0) {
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
        if (((int)(NativeSupport.raw(22243, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 22243, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(22244, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 22244, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(22245, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 22245, v86);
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

    // native EA: 0x46ef3f1ccb20  ((JJ)I)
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
        if (py.class == 0) {
            // goto LABEL_138;
        }
        if (py.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (py.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= py.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (py.g[0] != 0) {
            // goto LABEL_7;
        }
        if (py.class == 0) {
            // goto LABEL_138;
        }
        if (py.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (py.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= py.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((py.f[0] != 0) && ((py.f[0] instanceof String) != 0)) {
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
                    v62 = ((-54) + ((v5 >> 35) & 0x7F)) + ((((-54) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = py.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (py.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = py.f[0].toCharArray();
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
                        if (py.class == 0) {
                            break;
                        }
                        if (py.g == 0) {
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
                        if (py.g == 0) {
                            // goto LABEL_135;
                        }
                        py.g[(int)v6] = v50;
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

    // native EA: 0x46ef3f1cd9e0  (()V)
    // lift confidence: low
    private static void a() {
            long v33;
            long v35;
            long v37;
            long v39;
            long v40;
            long v42;
            long v43;
            long v45;
            long v46;
            long v48;
            long v49;
            long v51;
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
            long v77;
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
            Object[] v92 = new Object[15];
            Object[] v96 = new Object[3];
            Object[] v98 = new Object[4];
            Object[] v100 = new Object[5];
            Object[] v103 = new Object[8];
            Object[] v106 = new Object[4];
            Object[] v107 = new Object[8];
            Object[] v109 = new Object[8];
            Object[] v111 = new Object[6];
            Object[] v112 = new Object[11];

        if (((int)(NativeSupport.raw(22249, v90))) != 0) {
            if (py.f == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v33 = NativeSupport.newString(&0x65007C00410009);
            v90 = v33.intern();
            v35 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 22249, v35);
            if (py.f == 0) {
                // goto LABEL_65;
            }
        }
        py.f[0] = v90;
        if (((int)(NativeSupport.raw(22250, v89))) != 0) {
        } else {
            __rdtsc();
            v37 = NativeSupport.newString(stack);
            v89 = v37.intern();
            v39 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(env, 22250, v39);
        }
        py.f[1] = v89;
        if (((int)(NativeSupport.raw(22251, v88))) != 0) {
        } else {
            __rdtsc();
            v40 = NativeSupport.newString(&0x48002B00130018);
            v88 = v40.intern();
            v42 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 22251, v42);
        }
        py.f[2] = v88;
        if (((int)(NativeSupport.raw(22252, v87))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&0x4F005C00510042);
            v87 = v43.intern();
            v45 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(env, 22252, v45);
        }
        py.f[3] = v87;
        py.f[4] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(22253, v86))) != 0) {
            if (py.g == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v46 = NativeSupport.newString(stack);
            v86 = v46.intern();
            v48 = NewGlobalRef(v86);
            v86 = sub_46EF4360ED20(env, 22253, v48);
            if (py.g == 0) {
                // goto LABEL_65;
            }
        }
        py.g[4] = v86;
        if (((int)(NativeSupport.raw(22254, v85))) != 0) {
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&6750306);
            v85 = v49.intern();
            v51 = NewGlobalRef(v85);
            v85 = sub_46EF4360ED20(env, 22254, v51);
        }
        py.f[5] = v85;
        py.f[6] = Void.TYPE;
        if (((int)(NativeSupport.raw(22255, v84))) != 0) {
            if (py.g != 0) {
                // goto LABEL_39;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v52 = NativeSupport.newString(stack);
            v84 = v52.intern();
            v54 = NewGlobalRef(v84);
            v84 = sub_46EF4360ED20(env, 22255, v54);
            if (py.g != 0) {
                // label LABEL_39:
                py.g[6] = v84;
                if (((int)(NativeSupport.raw(22256, v83))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v83 = v55.intern();
                    v57 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 22256, v57);
                }
                py.f[7] = v83;
                if (((int)(NativeSupport.raw(22257, v82))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v58 = NativeSupport.newString(stack);
                    v82 = v58.intern();
                    v60 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 22257, v60);
                }
                py.f[8] = v82;
                if (((int)(NativeSupport.raw(22258, v81))) != 0) {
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
                    v61 = NativeSupport.newString(stack);
                    v81 = v61.intern();
                    v63 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 22258, v63);
                }
                py.f[9] = v81;
                if (((int)(NativeSupport.raw(22259, v80))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v80 = v64.intern();
                    v66 = NewGlobalRef(v80);
                    v80 = sub_46EF4360ED20(env, 22259, v66);
                }
                py.f[10] = v80;
                if (((int)(NativeSupport.raw(22260, v79))) != 0) {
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
                    v67 = NativeSupport.newString(stack);
                    v79 = v67.intern();
                    v69 = NewGlobalRef(v79);
                    v79 = sub_46EF4360ED20(env, 22260, v69);
                }
                py.f[11] = v79;
                if (((int)(NativeSupport.raw(22261, v78))) != 0) {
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
                    v70 = NativeSupport.newString(stack);
                    v78 = v70.intern();
                    v72 = NewGlobalRef(v78);
                    v78 = sub_46EF4360ED20(env, 22261, v72);
                }
                py.f[12] = v78;
                if (((int)(NativeSupport.raw(22262, v77))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v73 = NativeSupport.newString(stack);
                    v77 = v73.intern();
                    v75 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 22262, v75);
                }
                py.f[13] = v77;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3f1cf260  ((JJ)Ljava/lang/Class;)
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

        v53 = py.a(arg0);
        v54 = v53;
        if (py.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= py.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((py.f[0] == 0) || (v15 = py.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((py.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (py.class == 0) {
            // goto LABEL_41;
        }
        if (py.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (py.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, py.class, py.g);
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
        if (py.class == 0) {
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
        if (py.class == 0) {
            // goto LABEL_41;
        }
        if (py.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, py.class, py.f);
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

    // native EA: 0x46ef3f1cfa40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3f1cfec0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (py.class == 0) {
            // goto LABEL_4;
        }
        if (py.a == 0) {
            // goto LABEL_4;
        }
        v30 = py.a(arg0);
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
                if (py.class == 0) {
                    // goto LABEL_4;
                }
                if (py.b == 0) {
                    // goto LABEL_4;
                }
                v30 = py.b(v30);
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

    // native EA: 0x46ef3f1d02a0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (py.class == 0) {
            // goto LABEL_4;
        }
        if (py.a == 0) {
            // goto LABEL_4;
        }
        v150 = py.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (py.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (py.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= py.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (py.f[0] != 0) {
            v16 = py.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (py.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (py.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < py.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (py.g[0] != 0) {
                        v150 = py.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (py.g[0] != 0) {
                            v150 = py.g[0].substring(v151);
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
                            if (py.class == 0) {
                                // goto LABEL_4;
                            }
                            if (py.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = py.b(v150);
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
                            if (py.g[0] != 0) {
                                v150 = py.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (py.g[0] != 0) {
                                    v150 = py.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (py.g[0] != 0) {
                                        v150 = py.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = py.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (py.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = py.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (py.f == 0) {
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
                                                if (py.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                py.f[(int)v151] = v124;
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
                                                        if (py.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (py.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = py.b(v150);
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
                                            if (py.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = py.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(22263, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 22263, v94);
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
                                                if (((int)(NativeSupport.raw(22264, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 22264, v148);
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
                                            if (py.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = py.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = py.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (py.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (py.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = py.b(&0x1E9B6CA2A4939);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = py.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (py.class == 0) {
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
        v108 = py.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (py.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = py.f[0].getKey();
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

    // native EA: 0x46ef3f1d2280  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3f1d2a00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (py.class == 0) {
            // goto LABEL_4;
        }
        if (py.a == 0) {
            // goto LABEL_4;
        }
        v37 = py.a(arg0);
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
                if (py.class == 0) {
                    // goto LABEL_4;
                }
                if (py.b == 0) {
                    // goto LABEL_4;
                }
                v37 = py.b(v37);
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

    // native EA: 0x46ef3f1d2e60  ((JJ)Ljava/lang/reflect/Method;)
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

        if (py.class == 0) {
            // goto LABEL_4;
        }
        if (py.a == 0) {
            // goto LABEL_4;
        }
        v315 = py.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (py.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (py.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= py.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((py.f[0] == 0) || (v16 = py.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = py.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (py.f[0] != 0) {
                v315 = py.f[0].getKey();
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
        if (py.class == 0) {
            // goto LABEL_4;
        }
        if (py.b == 0) {
            // goto LABEL_4;
        }
        v315 = py.b(v315);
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
                if (py.class == 0) {
                    // goto LABEL_4;
                }
                if (py.b == 0) {
                    // goto LABEL_4;
                }
                v315 = py.b(v315);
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
        if (py.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (py.a == 0) {
                // goto LABEL_4;
            }
            v315 = py.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(22265, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 22265, v105);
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
                v315 = py.b(&0x1E9B6CA2A4939);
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
                            if (py.class == 0) {
                                // goto LABEL_4;
                            }
                            if (py.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = py.b(v315);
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
                        if (py.f == 0) {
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
                        if (py.f == 0) {
                            // goto LABEL_289;
                        }
                        py.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(22266, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 22266, v172);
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
                        if (((int)(NativeSupport.raw(22286, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 22286, v197);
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
                        if (py.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = py.f[0].getName();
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
                        if (py.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = py.f[0].getName();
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
                                if (((int)(NativeSupport.raw(22290, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 22290, v223);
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
                        if (py.class == 0) {
                            // goto LABEL_4;
                        }
                        if (py.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = py.b(&0x1E9B6CA2A4939);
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
            if (py.class == 0) {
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

    // native EA: 0x46ef3f1d6380  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 198) {
            if ((((int)v138) != 66) && (((int)v138) != 119)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 237) || (((int)v138) == 199)) {
            // label LABEL_11:
            if (py.class == 0) {
                // goto LABEL_22;
            }
            if (py.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (py.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, py.class, py.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (py.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, py.class, py.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (py.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, py.class, py.a, arg4);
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
                        case 66:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 199:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 237:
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
        if (py.class == 0) {
            // goto LABEL_22;
        }
        if (py.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, py.class, py.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (py.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, py.class, py.f);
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
        if (py.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, py.class, py.a, arg4);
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
                                if (v138 == 82) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 186) {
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
        if (((int)(NativeSupport.raw(22270, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 22270, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(22271, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 22271, v110);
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
        if (((int)(NativeSupport.raw(22272, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 22272, v113);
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

    // native EA: 0x46ef3f1d81a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = py.a(arg0);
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

    // native EA: 0x46ef3f1d8820  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (py.class == 0) {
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
        if (py.class == 0) {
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
        if (((int)(NativeSupport.raw(22273, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 22273, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(22274, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 22274, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(22275, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 22275, v79);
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
            super.<init>(v86, py.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f1d99d0  (()V)
    // lift confidence: low
    private static void _17619252490f5305305e887d59ffa19e() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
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
            int v105;
            long v112;
            long v117;
            long v119;
            long v120;
            long v122;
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
            long v218;
            long v220;
            long v223;
            long v224;
            long v226;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            int v246;
            int v247;
            long v256;
            long v264;
            long v265;
            long v266;
            long v267;
            long v270;
            long v281;
            long v283;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            int v320;
            Object[] v321 = new Object[2];
            Object[] v323 = new Object[2];
            Object[] v325 = new Object[4];
            Object[] v327 = new Object[4];
            Object[] v328 = new Object[29];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v264 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v264 == 0) {
            // goto LABEL_272;
        }
        v264 = v264.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Lv == 0) {
            // goto LABEL_4;
        }
        v264 = odd.Lv(v264);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (py.class == 0) {
            // goto LABEL_4;
        }
        if (py.a == 0) {
            // goto LABEL_4;
        }
        py.a = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = py.a ^ 0x30DA2F27A7A9;
        v264 = (int)(((py.a ^ 0x30DA2F27A7A9) >> 32) >>> 32);
        v264 = 14;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v264 = new Object[(int)v264];
        if (v264 == 0) {
            // goto LABEL_4;
        }
        if (py.f == 0) {
            // goto LABEL_4;
        }
        py.f = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v264 = 14;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v264 = new String[(int)v264];
        if (v264 == 0) {
            // goto LABEL_4;
        }
        if (py.g == 0) {
            // goto LABEL_4;
        }
        py.g = v264;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (py.a == 0) {
            // goto LABEL_4;
        }
        py.a();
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
        v266.m256i_i64[0] = v25;
        v266.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v266.m256i_i64[0] == 0) {
            // goto LABEL_272;
        }
        super.<init>(v266.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (py.class == 0) {
            // goto LABEL_4;
        }
        if (py.e == 0) {
            // goto LABEL_4;
        }
        py.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v266.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(22276, v285))) == 0) {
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
            v88[1] = "R";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v285 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v285 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v285);
            v285 = sub_46EF4360ED20(a1, 22276, v94);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(22277, v291))) != 0) {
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
            v291 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v291);
            v41 = sub_46EF4360ED20(a1, 22277, v97);
        }
        v264 = Cipher.getInstance(v41);
        v265 = (int)(((int)(v264 >>> 32)) >>> 32);
        v265 = 2;
        if (((int)(NativeSupport.raw(22278, v290))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v290 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v290);
            v46 = sub_46EF4360ED20(a1, 22278, v100);
        }
        v266.m256i_i64[0] = v46;
        v266.m256i_i64[0] = SecretKeyFactory.getInstance(v266);
        v266.m256i_i32[2] = 8;
        v50 = new byte[8];
        v266.m256i_i64[1] = v50;
        if (v50 != 0) {
            v266.m256i_i64[2] = v50;
            v266.m256i_i32[6] = 0;
            v52 = HIBYTE(py.a);
            v267 = (int)(((int)(v52 >>> 32)) >>> 32);
            v267 = (byte)v52;
            if ((v266.m256i_i32[6] >= v50.length) || (v266.m256i_i32[6] < 0)) {
                // label LABEL_260:
                // goto LABEL_273;
            }
            NativeSupport.setByteArrayRegion(v50, v266.m256i_u32[6], 1, v267);
            do {
                v266.m256i_i64[2] = v266.m256i_i64[1];
                v266.m256i_i32[6] = 1;
                v267 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v266.m256i_i64[1] == 0) {
                    // goto LABEL_272;
                }
                v105 = v266.m256i_i64[1].length;
                if ((v266.m256i_i32[6] >= v105) || (v266.m256i_i32[6] < 0)) {
                    // goto LABEL_260;
                }
                NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                if (0 >= 0xFF) {
                    v320 = *v266.m256i_i8;
                    *v266.m256i_i8 = v320;
                } else {
                    v102 = 0 + 1;
                }
                v266.m256i_i32[4] = ++v55;
                v266.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v266.m256i_i64[2] = new DESKeySpec();
            if (v266.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v266.m256i_u64[2]) = *(v266.m256i_u64[1]);
            v266.m256i_i64[1] = v266.m256i_i64[3];
            v266.m256i_i64[2] = v266.m256i_i64[3];
            v266.m256i_i64[3] = v266.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v266.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v266.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v266.m256i_i64[0] == 0) {
                // goto LABEL_272;
            }
            v266.m256i_i64[0] = v266.m256i_i64[0].generateSecret(v266.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v112 = new IvParameterSpec();
            v266.m256i_i64[1] = v112;
            if (v112 == 0) {
                // goto LABEL_4;
            }
            v266.m256i_i64[2] = v112;
            v266.m256i_i32[6] = 8;
            v266.m256i_i64[3] = new byte[8];
            if (v266.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v266.m256i_i64[2] == 0) {
                // goto LABEL_272;
            }
            super.<init>(v266.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v264 == 0) {
                // label LABEL_272:
                // label LABEL_273:
                // goto LABEL_4;
            }
            v264.init(v265);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v264 = 12;
            v117 = new long[12];
            if (v117 == 0) {
                // goto LABEL_4;
            }
            v264 = 0;
            if (((int)(NativeSupport.raw(22279, v289))) != 0) {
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
                v120 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v289 = v120.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v122 = NewGlobalRef(v289);
                v119 = sub_46EF4360ED20(a1, 22279, v122);
            }
            v264 = sub_46EF4360F510(a1, v119);
            v265 = 0;
            v266.m256i_i32[0] = 8;
            // label LABEL_133:
            v270 = v264;
            v283 = 8;
            if (v119 == 0) {
                // goto LABEL_272;
            }
            v264 = v119.substring(v265);
            if (((int)(NativeSupport.raw(22280, v288))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v131 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v288 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v133 = NewGlobalRef(v288);
                v130 = sub_46EF4360ED20(a1, 22280, v133);
            }
            if (v264 != 0) {
                v264 = v264.getBytes(v130);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v265 = 0;
                v266.m256i_i64[0] = v264;
                v266.m256i_i32[2] = 0;
                if (v264 != 0) {
                    if ((v266.m256i_i32[2] < v264.length) && (v266.m256i_i32[2] >= 0)) {
                        v137 = GetPrimitiveArrayCritical(v264, 0);
                        v266.m256i_i32[0] = *(v137 + v266.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v264, v137, 2);
                        v266.m256i_i64[0] = ((long)v266.m256i_u32[0]) << 56;
                        v266.m256i_i64[1] = v264;
                        v266.m256i_i32[4] = 1;
                        if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                            v139 = GetPrimitiveArrayCritical(v264, 0);
                            v266.m256i_i32[2] = *(v139 + v266.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v264, v139, 2);
                            v266.m256i_i64[2] = 2;
                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 48;
                            v266.m256i_i64[1] = v264;
                            if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                v141 = GetPrimitiveArrayCritical(v264, 0);
                                v266.m256i_i32[2] = *(v141 + v266.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v264, v141, 2);
                                v266.m256i_i64[2] = 3;
                                v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 40;
                                v266.m256i_i64[1] = v264;
                                if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                    v143 = GetPrimitiveArrayCritical(v264, 0);
                                    v266.m256i_i32[2] = *(v143 + v266.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v264, v143, 2);
                                    v266.m256i_i64[2] = 4;
                                    v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 32;
                                    v266.m256i_i64[1] = v264;
                                    if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                        v145 = GetPrimitiveArrayCritical(v264, 0);
                                        v266.m256i_i32[2] = *(v145 + v266.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v264, v145, 2);
                                        v266.m256i_i64[2] = 5;
                                        v266.m256i_i64[0] = (int)(v266.m256i_i32[2] << 24);
                                        v266.m256i_i64[1] = v264;
                                        if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                            v147 = GetPrimitiveArrayCritical(v264, 0);
                                            v266.m256i_i32[2] = *(v147 + v266.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v264, v147, 2);
                                            v266.m256i_i64[2] = 6;
                                            v266.m256i_i64[0] = v266.m256i_u8[8] << 16;
                                            v266.m256i_i64[1] = v264;
                                            if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                                v149 = GetPrimitiveArrayCritical(v264, 0);
                                                v266.m256i_i32[2] = *(v149 + v266.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v264, v149, 2);
                                                v266.m256i_i64[2] = 7;
                                                v266.m256i_i64[0] = (int)(v266.m256i_i16[4] << 8);
                                                v266.m256i_i64[1] = v264;
                                                if ((v266.m256i_i32[4] < v264.length) && (v266.m256i_i32[4] >= 0)) {
                                                    v151 = GetPrimitiveArrayCritical(v264, 0);
                                                    v266.m256i_i32[2] = *(v151 + v266.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v264, v151, 2);
                                                    v266.m256i_i64[0] = v266.m256i_u8[8];
                                                    v266.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v266.m256i_u64[1]) = *v266.m256i_i8;
                                                    v266.m256i_i64[0] = v266.m256i_i64[2];
                                                    v266.m256i_i32[2] = 8;
                                                    v153 = new byte[8];
                                                    v266.m256i_i64[1] = v153;
                                                    if (v153 != 0) {
                                                        v154 = 0 + 1;
                                                        while (1) {
                                                            v281 = v283;
                                                            v270 = v270;
                                                            v266.m256i_i64[2] = v153;
                                                            v266.m256i_i32[6] = 0;
                                                            v267 = (int)(SHIBYTE(v266.m256i_i64[1]));
                                                            v168 = jni_558(a1);
                                                            if (v266.m256i_i32[6] >= v168) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v153, v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 1;
                                                            v267 = (int)(SBYTE6(v266.m256i_i64[1]));
                                                            v170 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v170) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 2;
                                                            v267 = (int)(SBYTE5(v266.m256i_i64[1]));
                                                            v172 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v172) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 3;
                                                            v174 = (int)(v266.m256i_i64[1] >>> 32);
                                                            v174 = SBYTE4(v266.m256i_i64[1]);
                                                            v175 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v175) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v174);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 4;
                                                            v177 = v266.m256i_i64[1] >> 24;
                                                            v177 = SBYTE3(v266.m256i_i64[1]);
                                                            v178 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v178) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v177);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 5;
                                                            v180 = v266.m256i_i64[1] >> 16;
                                                            v180 = SBYTE2(v266.m256i_i64[1]);
                                                            v181 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v181) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v180);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 6;
                                                            v183 = v266.m256i_i64[1] >> 8;
                                                            v183 = SBYTE1(v266.m256i_i64[1]);
                                                            v184 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v184) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v183);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 7;
                                                            v267 = (int)(((int)(v266.m256i_i64[1] >>> 32)) >>> 32);
                                                            v267 = (byte)v266.m256i_i64[1];
                                                            v186 = v266.m256i_i64[1].length;
                                                            if ((v266.m256i_i32[6] >= v186) || (v266.m256i_i32[6] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v266.m256i_i64[1], v266.m256i_u32[6], 1, v267);
                                                            v266.m256i_i64[1] = v264;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v266.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v266.m256i_i64[1] = v266.m256i_i64[1].doFinal(v266.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v266.m256i_i32[4] = 0;
                                                            if (v266.m256i_i64[1] == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v190 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[4] >= v190) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[2] = *(v191 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v191, 2);
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u32[2]) << 56;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v266.m256i_i32[6] = 1;
                                                            v192 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v192) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v193 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v193, 2);
                                                            v266.m256i_i64[3] = 2;
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u8[16]) << 48;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v194 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v194) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v195 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v195, 2);
                                                            v266.m256i_i64[3] = 3;
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u8[16]) << 40;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v196 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v196) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v197 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v197, 2);
                                                            v266.m256i_i64[3] = 4;
                                                            v266.m256i_i64[1] = ((long)v266.m256i_u8[16]) << 32;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v198 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v198) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v199 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v199, 2);
                                                            v266.m256i_i64[3] = 5;
                                                            v266.m256i_i64[1] = (int)(v266.m256i_i32[4] << 24);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v200 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v200) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v201 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v201, 2);
                                                            v266.m256i_i64[3] = 6;
                                                            v266.m256i_i64[1] = v266.m256i_u8[16] << 16;
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v202 = v266.m256i_i64[1].length;
                                                            if (v266.m256i_i32[6] >= v202) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[6] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v203 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v203, 2);
                                                            v266.m256i_i64[3] = 7;
                                                            v266.m256i_i64[1] = (int)(v266.m256i_i16[8] << 8);
                                                            v266.m256i_i64[2] = v266.m256i_i64[1];
                                                            v204 = v266.m256i_i64[1].length;
                                                            if ((v266.m256i_i32[6] >= v204) || (v266.m256i_i32[6] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v266.m256i_i64[1], 0);
                                                            v266.m256i_i32[4] = *(v205 + v266.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v266.m256i_i64[1], v205, 2);
                                                            v266.m256i_i64[3] = 255;
                                                            v266.m256i_i64[1] = v266.m256i_u8[16];
                                                            *(v266.m256i_u64[1]) = *v266.m256i_i8;
                                                            v266.m256i_i64[0] = v266.m256i_i64[2];
                                                            if (v102 >= 0xFF) {
                                                            } else {
                                                                v206 = v102 + 1;
                                                            }
                                                            if (v266.m256i_i32[2] != 0) {
                                                                if (v117 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v265) >= v117.length) || ((v265 & 0x80000000) != 0)) {
                                                                    // goto LABEL_260;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v265, 1, v266.m256i_i64[0]);
                                                                v264 = v281;
                                                                v265 = v270;
                                                                if (((int)v281) < ((int)v270)) {
                                                                    if (v206 == 255) {
                                                                    } else {
                                                                        v246 = v206 + 1;
                                                                    }
                                                                    v265 = v281;
                                                                    v247 = v281 + 8;
                                                                    v266.m256i_i32[0] = v281 + 8;
                                                                    // goto LABEL_133;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(22281, v287))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v218 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v287 = v218.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v220 = NewGlobalRef(v287);
                                                                    v213 = sub_46EF4360ED20(a1, 22281, v220);
                                                                }
                                                                v264 = sub_46EF4360F510(a1, v213);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v264 == 0) {
                                                                    // goto LABEL_272;
                                                                }
                                                                if ((((int)v213) >= v264.length) || ((v213 & 0x80000000) != 0)) {
                                                                    // goto LABEL_260;
                                                                }
                                                                SetLongArrayRegion(v117, (int)v213, 1, v266.m256i_i64[0]);
                                                                v264 = v281;
                                                                v265 = v270;
                                                                if (((int)v281) >= ((int)v270)) {
                                                                    py.c = v117;
                                                                    v256 = new ConcurrentHashMap();
                                                                    if (v256 != 0) {
                                                                        if (v256 == 0) {
                                                                            // goto LABEL_272;
                                                                        }
                                                                        super.<init>();
                                                                        py.d = v256;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v206 == 255) {
                                                                    // goto LABEL_224;
                                                                }
                                                                ++v206;
                                                            }
                                                            // label LABEL_224:
                                                            v281 = 0;
                                                            v270 = v270;
                                                            v265 = v281;
                                                            v162 = v281 + 8;
                                                            v266.m256i_i32[0] = v281 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v119 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v264 = v119.substring(v265);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(22282, v286))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v224 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v286 = v224.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v226 = NewGlobalRef(v286);
                                                                v223 = sub_46EF4360ED20(a1, 22282, v226);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v264 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            v264 = v264.getBytes(v223);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v265 = v154;
                                                            v266.m256i_i64[0] = v264;
                                                            v266.m256i_i32[2] = 0;
                                                            if (v264 == 0) {
                                                                // goto LABEL_272;
                                                            }
                                                            if (v266.m256i_i32[2] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[2] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v229 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[0] = *(v229 + v266.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v264, v229, 2);
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u32[0]) << 56;
                                                            v266.m256i_i64[1] = v264;
                                                            v266.m256i_i32[4] = 1;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v231 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v231 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v231, 2);
                                                            v266.m256i_i64[2] = 2;
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 48;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v233 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v233 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v233, 2);
                                                            v266.m256i_i64[2] = 3;
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 40;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v235 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v235 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v235, 2);
                                                            v266.m256i_i64[2] = 4;
                                                            v266.m256i_i64[0] = ((long)v266.m256i_u8[8]) << 32;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v237 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v237 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v237, 2);
                                                            v266.m256i_i64[2] = 5;
                                                            v266.m256i_i64[0] = (int)(v266.m256i_i32[2] << 24);
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v239 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v239, 2);
                                                            v266.m256i_i64[2] = 6;
                                                            v266.m256i_i64[0] = v266.m256i_u8[8] << 16;
                                                            v266.m256i_i64[1] = v264;
                                                            if (v266.m256i_i32[4] >= v264.length) {
                                                                // goto LABEL_260;
                                                            }
                                                            if (v266.m256i_i32[4] < 0) {
                                                                // goto LABEL_260;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v241 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v241, 2);
                                                            v266.m256i_i64[2] = 7;
                                                            v266.m256i_i64[0] = (int)(v266.m256i_i16[4] << 8);
                                                            v266.m256i_i64[1] = v264;
                                                            if ((v266.m256i_i32[4] >= v264.length) || (v266.m256i_i32[4] < 0)) {
                                                                // goto LABEL_260;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v264, 0);
                                                            v266.m256i_i32[2] = *(v243 + v266.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v264, v243, 2);
                                                            *v266.m256i_i8 = v266.m256i_u8[8] | ((int)v266.m256i_u64[0]);
                                                            *(v266.m256i_u64[1]) = *v266.m256i_i8;
                                                            v266.m256i_i64[0] = v266.m256i_i64[2];
                                                            v266.m256i_i32[2] = 8;
                                                            v266.m256i_i64[1] = new byte[8];
                                                            v154 = v154 + 1;
                                                            if (v266.m256i_i64[1] == 0) {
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
                    // goto LABEL_260;
                }
            }
            // goto LABEL_272;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
