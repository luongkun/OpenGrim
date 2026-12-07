package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/AH
public class AH implements CEx {

    private p_ C; // La/p_;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;

    public AH(p_ arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef35d9e6f0  ((Ljava/lang/String;Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;)
    // lift confidence: medium
    public CompletableFuture a(String arg0, String arg1) {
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
            long v96;
            long v98;
            long v99;
            long v101;
            long v104;
            long v107;
            long v115;
            long v118;
            long v122;
            long v128;
            long v129;
            long v131;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v142;

        v140 = 16178;
        v142 = AH.a ^ 0x1A0F3E6A83BD;
        v141 = AH.a ^ 0x7A2A349A0367BC14;
        if (((int)(NativeSupport.raw(96390, v135))) == 0) {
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
            v67[1] = "t";
            v67[2] = v65;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96390, v73);
        }
        v14 = new Object[2];
        v18 = Integer.valueOf();
        v14[0] = v18;
        v22 = Long.valueOf();
        v14[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v140 = v26.intValue();
        v141 = g.X(arg0);
        if (self.C == 0) {
            // label LABEL_70:
            return null;
        }
        v139 = self.C.K(v140);
        if (((int)(NativeSupport.raw(96395, v135))) == 0) {
            v76 = Object.lookup();
            v80 = new Class[1];
            v80[0] = Object.class;
            v138 = MethodType.methodType();
            v137 = new Class[1];
            v96 = env;
            NativeSupport.raw(a1, v137, 0);
            v129 = (int)(((int)(v137 >>> 32)) >>> 32);
            v98 = MethodType.methodType();
            v129 = 6;
            v99 = MethodHandleNatives.linkMethodHandleConstant();
            v101 = new Class[1];
            v101[0] = O5.class;
            v137 = MethodType.methodType();
            return null;
            v104 = new Class[6];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v104[3] = MethodType.class;
            v104[4] = MethodHandle.class;
            v104[5] = MethodType.class;
            v115 = MethodType.methodType();
            return null;
            v136 = v76.findStatic();
            return null;
            v131 = new Class[0];
            v118 = MethodType.methodType();
            v122 = new Object[6];
            v122[0] = v76;
            v122[1] = "apply";
            v122[2] = v118;
            v122[3] = v138;
            v122[4] = v99;
            v122[5] = v137;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v128 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96395, v128);
        }
        new Object[0];
        v36 = InternalUtil.invokeSpread();
        if (v139 != 0) {
            v139 = v139.thenApply(v36);
            return null;
        }
        // goto LABEL_70;
    }

    // native EA: 0x46ef35d9ff70  ((Ljava/lang/String;Ljava/util/UUID;[I)V)
    // lift confidence: medium
    public void t(String arg0, UUID arg1, int[] arg2) {
            long v15;
            long v19;
            long v23;
            long v27;
            long v35;
            long v37;
            long v43;
            long v52;
            long v60;
            long v62;
            long v68;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;

        v77 = AH.a ^ 0x5FBEA39C5EEA;
        v76 = AH.a ^ 0x3F937A206F541CFC;
        if (((int)(NativeSupport.raw(96396, v73))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v43 = MethodType.methodType();
            return;
            v35.findStatic();
            v52 = new Class[2];
            v52[0] = Integer.TYPE;
            v52[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v35;
            v62[1] = "t";
            v62[2] = v60;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(env, 96396, v68);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v75 = v27.intValue();
        v76 = g.o(arg0);
        if (self.C != 0) {
            v74 = self.C.K(v75);
        }
    }

    // native EA: 0x46ef35da0bc0  ((La/wk;Ljava/lang/Integer;La/mz;)V)
    // lift confidence: medium
    public void d(wk arg0, Integer arg1, mz arg2) {
            long v15;
            long v19;
            long v23;
            long v27;
            long v35;
            long v37;
            long v43;
            long v52;
            long v60;
            long v62;
            long v68;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;

        v77 = AH.a ^ 0x651F5E7A820E;
        v76 = AH.a ^ 0x278AACDC7F6A715F;
        if (((int)(NativeSupport.raw(96398, v73))) == 0) {
            v35 = Object.lookup();
            return;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v43 = MethodType.methodType();
            return;
            v35.findStatic();
            v52 = new Class[2];
            v52[0] = Integer.TYPE;
            v52[1] = Long.TYPE;
            v60 = MethodType.methodType();
            v62 = new Object[3];
            v62[0] = v35;
            v62[1] = "t";
            v62[2] = v60;
            v73 = InternalUtil.invokeMethodHandle();
            v73 = InternalUtil.spreadOf();
            v68 = NewGlobalRef(v73);
            v73 = sub_46EF4360ED20(env, 96398, v68);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v75 = v27.intValue();
        v76 = g.u(arg0);
        if (self.C != 0) {
            v74 = self.C.K(v75);
        }
    }

    // native EA: 0x46ef35da1800  ((La/wk;)V)
    // lift confidence: high
    public void q(wk arg0) {
            long v12;
            long v16;
            long v20;
            long v24;
            long v32;
            long v34;
            long v41;
            long v50;
            long v57;
            long v59;
            long v65;
            Object[] v69 = new Object[2];
            long v70;
            long v71;

        if (((int)(NativeSupport.raw(96399, stack))) == 0) {
            v32 = Object.lookup();
            return;
            v34 = new Class[3];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = MethodType.class;
            v41 = MethodType.methodType();
            return;
            v32.findStatic();
            v50 = new Class[2];
            v50[0] = Integer.TYPE;
            v50[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v32;
            v59[1] = "t";
            v59[2] = v57;
            v65 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v12 = new Object[2];
        v16 = Integer.valueOf();
        v12[0] = v16;
        v20 = Long.valueOf();
        v12[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v71 = v24.intValue();
        if (self.C != 0) {
            v70 = self.C.K(v71);
        }
    }

    // native EA: 0x46ef35da2420  ((Ljava/util/function/Consumer;)V)
    // lift confidence: medium
    public void O(Consumer arg0) {
            long v15;
            long v19;
            long v23;
            long v27;
            long v30;
            long v34;
            long v38;
            long v40;
            long v47;
            long v56;
            long v63;
            long v65;
            long v71;
            long v73;
            long v79;
            long v89;
            long v93;
            long v95;
            long v96;
            long v98;
            long v101;
            long v109;
            long v115;
            long v117;
            long v121;
            long v125;
            long v127;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v144;

        v138 = Objects.requireNonNull(arg0);
        v139 = 3537;
        v141 = AH.a ^ 0x4CD971D03F19;
        v140 = AH.a ^ 0x687EDE6E55D48EFE;
        if (((int)(NativeSupport.raw(96401, v135))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return;
            v38.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "t";
            v65[2] = v63;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96401, v71);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v139 = v27.intValue();
        if (((int)(NativeSupport.raw(96402, v135))) == 0) {
            v73 = Object.lookup();
            v79 = new Class[1];
            v79[0] = Object.class;
            v144 = MethodType.methodType();
            v89 = new Class[2];
            v89[0] = Consumer.class;
            v93 = env;
            NativeSupport.raw(a1, v89, 1);
            v127 = (int)(((int)(v89 >>> 32)) >>> 32);
            v95 = MethodType.methodType();
            v127 = 6;
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = new Class[1];
            v98[0] = O5.class;
            v137 = MethodType.methodType();
            return;
            v101 = new Class[6];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v101[3] = MethodType.class;
            v101[4] = MethodHandle.class;
            v101[5] = MethodType.class;
            v109 = MethodType.methodType();
            return;
            v136 = v73.findStatic();
            v115 = new Class[1];
            v115[0] = Consumer.class;
            v117 = MethodType.methodType();
            v121 = new Object[6];
            v121[0] = v73;
            v121[1] = "accept";
            v121[2] = v117;
            v121[3] = v144;
            v121[4] = v96;
            v121[5] = v137;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96402, v125);
        }
        v30 = new Object[1];
        v30[0] = arg0;
        v34 = InternalUtil.invokeSpread();
        if (self.C != 0) {
            self.C.L(v139);
        }
    }

    // native EA: 0x46ef35da3bf0  ((Ljava/util/function/Consumer;)V)
    // lift confidence: medium
    public void d(Consumer arg0) {
            long v15;
            long v19;
            long v23;
            long v27;
            long v30;
            long v34;
            long v38;
            long v40;
            long v47;
            long v56;
            long v63;
            long v65;
            long v71;
            long v73;
            long v79;
            long v89;
            long v93;
            long v95;
            long v96;
            long v98;
            long v101;
            long v109;
            long v115;
            long v117;
            long v121;
            long v125;
            long v127;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v144;

        v138 = Objects.requireNonNull(arg0);
        v139 = 18982;
        v141 = AH.a ^ 0x4AF35E0B3D8;
        v140 = AH.a ^ 0x2FE50407E81CC90B;
        if (((int)(NativeSupport.raw(96404, v135))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return;
            v38.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "t";
            v65[2] = v63;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96404, v71);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v139 = v27.intValue();
        if (((int)(NativeSupport.raw(96405, v135))) == 0) {
            v73 = Object.lookup();
            v79 = new Class[1];
            v79[0] = Object.class;
            v144 = MethodType.methodType();
            v89 = new Class[2];
            v89[0] = Consumer.class;
            v93 = env;
            NativeSupport.raw(a1, v89, 1);
            v127 = (int)(((int)(v89 >>> 32)) >>> 32);
            v95 = MethodType.methodType();
            v127 = 6;
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = new Class[1];
            v98[0] = O5.class;
            v137 = MethodType.methodType();
            return;
            v101 = new Class[6];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v101[3] = MethodType.class;
            v101[4] = MethodHandle.class;
            v101[5] = MethodType.class;
            v109 = MethodType.methodType();
            return;
            v136 = v73.findStatic();
            v115 = new Class[1];
            v115[0] = Consumer.class;
            v117 = MethodType.methodType();
            v121 = new Object[6];
            v121[0] = v73;
            v121[1] = "accept";
            v121[2] = v117;
            v121[3] = v144;
            v121[4] = v96;
            v121[5] = v137;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96405, v125);
        }
        v30 = new Object[1];
        v30[0] = arg0;
        v34 = InternalUtil.invokeSpread();
        if (self.C != 0) {
            self.C.L(v139);
        }
    }

    // native EA: 0x46ef35da53c0  ((Ljava/util/function/Consumer;)V)
    // lift confidence: medium
    public void h(Consumer arg0) {
            long v15;
            long v19;
            long v23;
            long v27;
            long v30;
            long v34;
            long v38;
            long v40;
            long v47;
            long v56;
            long v63;
            long v65;
            long v71;
            long v73;
            long v79;
            long v89;
            long v93;
            long v95;
            long v96;
            long v98;
            long v101;
            long v109;
            long v115;
            long v117;
            long v121;
            long v125;
            long v127;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v144;

        v138 = Objects.requireNonNull(arg0);
        v139 = 25461;
        v141 = AH.a ^ 0x64949B83A4B6;
        v140 = AH.a ^ 0x528A054F48CBE05E;
        if (((int)(NativeSupport.raw(96407, v135))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return;
            v38.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "t";
            v65[2] = v63;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96407, v71);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v139 = v27.intValue();
        if (((int)(NativeSupport.raw(96408, v135))) == 0) {
            v73 = Object.lookup();
            v79 = new Class[1];
            v79[0] = Object.class;
            v144 = MethodType.methodType();
            v89 = new Class[2];
            v89[0] = Consumer.class;
            v93 = env;
            NativeSupport.raw(a1, v89, 1);
            v127 = (int)(((int)(v89 >>> 32)) >>> 32);
            v95 = MethodType.methodType();
            v127 = 6;
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = new Class[1];
            v98[0] = O5.class;
            v137 = MethodType.methodType();
            return;
            v101 = new Class[6];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v101[3] = MethodType.class;
            v101[4] = MethodHandle.class;
            v101[5] = MethodType.class;
            v109 = MethodType.methodType();
            return;
            v136 = v73.findStatic();
            v115 = new Class[1];
            v115[0] = Consumer.class;
            v117 = MethodType.methodType();
            v121 = new Object[6];
            v121[0] = v73;
            v121[1] = "accept";
            v121[2] = v117;
            v121[3] = v144;
            v121[4] = v96;
            v121[5] = v137;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96408, v125);
        }
        v30 = new Object[1];
        v30[0] = arg0;
        v34 = InternalUtil.invokeSpread();
        if (self.C != 0) {
            self.C.L(v139);
        }
    }

    // native EA: 0x46ef35da6b90  ((Ljava/util/function/Consumer;)V)
    // lift confidence: medium
    public void z(Consumer arg0) {
            long v15;
            long v19;
            long v23;
            long v27;
            long v30;
            long v34;
            long v38;
            long v40;
            long v47;
            long v56;
            long v63;
            long v65;
            long v71;
            long v73;
            long v79;
            long v89;
            long v93;
            long v95;
            long v96;
            long v98;
            long v101;
            long v109;
            long v115;
            long v117;
            long v121;
            long v125;
            long v127;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v144;

        v138 = Objects.requireNonNull(arg0);
        v139 = 18872;
        v141 = AH.a ^ 0x2642A414B0B5;
        v140 = AH.a ^ 0x39C16ACB9C0A4A92;
        if (((int)(NativeSupport.raw(96410, v135))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return;
            v38.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "t";
            v65[2] = v63;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96410, v71);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v139 = v27.intValue();
        if (((int)(NativeSupport.raw(96411, v135))) == 0) {
            v73 = Object.lookup();
            v79 = new Class[1];
            v79[0] = Object.class;
            v144 = MethodType.methodType();
            v89 = new Class[2];
            v89[0] = Consumer.class;
            v93 = env;
            NativeSupport.raw(a1, v89, 1);
            v127 = (int)(((int)(v89 >>> 32)) >>> 32);
            v95 = MethodType.methodType();
            v127 = 6;
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = new Class[1];
            v98[0] = O5.class;
            v137 = MethodType.methodType();
            return;
            v101 = new Class[6];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v101[3] = MethodType.class;
            v101[4] = MethodHandle.class;
            v101[5] = MethodType.class;
            v109 = MethodType.methodType();
            return;
            v136 = v73.findStatic();
            v115 = new Class[1];
            v115[0] = Consumer.class;
            v117 = MethodType.methodType();
            v121 = new Object[6];
            v121[0] = v73;
            v121[1] = "accept";
            v121[2] = v117;
            v121[3] = v144;
            v121[4] = v96;
            v121[5] = v137;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96411, v125);
        }
        v30 = new Object[1];
        v30[0] = arg0;
        v34 = InternalUtil.invokeSpread();
        if (self.C != 0) {
            self.C.L(v139);
        }
    }

    // native EA: 0x46ef35da8360  ((Ljava/util/function/Consumer;)V)
    // lift confidence: medium
    public void e(Consumer arg0) {
            long v15;
            long v19;
            long v23;
            long v27;
            long v30;
            long v34;
            long v38;
            long v40;
            long v47;
            long v56;
            long v63;
            long v65;
            long v71;
            long v73;
            long v79;
            long v89;
            long v93;
            long v95;
            long v96;
            long v98;
            long v101;
            long v109;
            long v115;
            long v117;
            long v121;
            long v125;
            long v127;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v144;

        v138 = Objects.requireNonNull(arg0);
        v139 = 1351;
        v141 = AH.a ^ 0x609C7C1FABE;
        v140 = AH.a ^ 0x79CC7D09F095866E;
        if (((int)(NativeSupport.raw(96413, v135))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            return;
            v38.findStatic();
            v56 = new Class[2];
            v56[0] = Integer.TYPE;
            v56[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v38;
            v65[1] = "t";
            v65[2] = v63;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96413, v71);
        }
        v15 = new Object[2];
        v19 = Integer.valueOf();
        v15[0] = v19;
        v23 = Long.valueOf();
        v15[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v139 = v27.intValue();
        if (((int)(NativeSupport.raw(96414, v135))) == 0) {
            v73 = Object.lookup();
            v79 = new Class[1];
            v79[0] = Object.class;
            v144 = MethodType.methodType();
            v89 = new Class[2];
            v89[0] = Consumer.class;
            v93 = env;
            NativeSupport.raw(a1, v89, 1);
            v127 = (int)(((int)(v89 >>> 32)) >>> 32);
            v95 = MethodType.methodType();
            v127 = 6;
            v96 = MethodHandleNatives.linkMethodHandleConstant();
            v98 = new Class[1];
            v98[0] = O5.class;
            v137 = MethodType.methodType();
            return;
            v101 = new Class[6];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v101[3] = MethodType.class;
            v101[4] = MethodHandle.class;
            v101[5] = MethodType.class;
            v109 = MethodType.methodType();
            return;
            v136 = v73.findStatic();
            v115 = new Class[1];
            v115[0] = Consumer.class;
            v117 = MethodType.methodType();
            v121 = new Object[6];
            v121[0] = v73;
            v121[1] = "accept";
            v121[2] = v117;
            v121[3] = v144;
            v121[4] = v96;
            v121[5] = v137;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v125 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 96414, v125);
        }
        v30 = new Object[1];
        v30[0] = arg0;
        v34 = InternalUtil.invokeSpread();
        if (self.C != 0) {
            self.C.L(v139);
        }
    }

    // native EA: 0x46ef35da9b30  ((Ljava/util/function/Consumer;La/O5;)V)
    // lift confidence: high
    private static void lambda$onPresencesChanged$0(Consumer arg0, O5 arg1) {
        if (arg0 != 0) {
            arg0.accept(g.K(arg1));
        }
    }

    // native EA: 0x46ef35da9ca0  ((Ljava/util/function/Consumer;La/O5;)V)
    // lift confidence: high
    private static void lambda$onPrivacyReset$0(Consumer arg0, O5 arg1) {
        if (arg0 != 0) {
            arg0.accept(g.F(arg1));
        }
    }

    // native EA: 0x46ef35da9e10  ((Ljava/util/function/Consumer;La/O5;)V)
    // lift confidence: high
    private static void lambda$onRemotePingRemoved$0(Consumer arg0, O5 arg1) {
        if (arg0 != 0) {
            arg0.accept(g.o(arg1));
        }
    }

    // native EA: 0x46ef35da9f80  ((Ljava/util/function/Consumer;La/O5;)V)
    // lift confidence: high
    private static void lambda$onRemotePingPlaced$0(Consumer arg0, O5 arg1) {
        if (arg0 != 0) {
            arg0.accept(g.n(arg1));
        }
    }

    // native EA: 0x46ef35daa0f0  ((Ljava/util/function/Consumer;La/O5;)V)
    // lift confidence: high
    private static void lambda$onRemoteEmote$0(Consumer arg0, O5 arg1) {
        if (arg0 != 0) {
            arg0.accept(g.u(arg1));
        }
    }

    // native EA: 0x46ef35daa260  ((La/O5;)Ljava/lang/Void;)
    // lift confidence: medium
    private static Void lambda$syncProfile$0(O5 arg0) {
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef35daa270  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xEC5;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (AH.c == 0) {
            // goto LABEL_206;
        }
        v158 = AH.c.get(v9);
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
        if (AH.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= AH.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(AH.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(AH.b, v40, 2);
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
        if (AH.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = AH.d.get(v158);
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
            if (((int)(NativeSupport.raw(96420, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 96420, v119);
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
            if (((int)(NativeSupport.raw(96421, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 96421, v125);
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
                        if (((int)(NativeSupport.raw(96422, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x480041002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 96422, v155);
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
            if (AH.class == 0) {
                // goto LABEL_185;
            }
            if (AH.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (AH.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, AH.class, AH.d);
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
        if (AH.c == 0) {
            // goto LABEL_206;
        }
        v158 = AH.c.putIfAbsent(v9);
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

    // native EA: 0x46ef35dac580  ((IJIIJ)I)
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

    // native EA: 0x46ef35dac680  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = AH.a(v73);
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

    // native EA: 0x46ef35dad280  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (AH.class == 0) {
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
        if (((int)(NativeSupport.raw(96423, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 96423, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(96424, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 96424, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(96425, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 96425, v86);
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

    // native EA: 0x46ef35dae4f0  (()V)
    // lift confidence: low
    private static void _30701eeea63e7b99829da61dd6959962() {
            long v14;
            long v22;
            long v23;
            long v28;
            long v32;
            long v34;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            int v51;
            long v58;
            long v63;
            long v65;
            long v72;
            long v73;
            long v75;
            long v79;
            long v81;
            long v83;
            long v85;
            long v87;
            long v89;
            long v91;
            long v93;
            long v95;
            int v96;
            int v103;
            int v109;
            int v111;
            int v113;
            long v115;
            int v116;
            long v118;
            int v119;
            long v121;
            int v122;
            long v124;
            int v125;
            int v127;
            int v131;
            long v132;
            int v133;
            long v134;
            int v135;
            long v136;
            int v137;
            long v138;
            int v139;
            long v140;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v154;
            long v159;
            long v161;
            long v165;
            long v166;
            long v168;
            long v171;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            int v187;
            long v191;
            long v193;
            long v199;
            long v206;
            long v207;
            long v208;
            long v209;
            long v224;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            int v262;
            Object[] v263 = new Object[2];
            Object[] v265 = new Object[2];
            Object[] v267 = new Object[4];
            Object[] v269 = new Object[4];
            Object[] v270 = new Object[23];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v206 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v206 == 0) {
            // goto LABEL_225;
        }
        v206 = v206.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Yu == 0) {
            // goto LABEL_4;
        }
        v206 = odd.Yu(v206);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (AH.class == 0) {
            // goto LABEL_4;
        }
        if (AH.a == 0) {
            // goto LABEL_4;
        }
        AH.a = v206;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v14 = new HashMap();
        if (v14 == 0) {
            // goto LABEL_4;
        }
        v208.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v14 == 0) {
            // goto LABEL_225;
        }
        super.<init>(v208);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (AH.class == 0) {
            // goto LABEL_4;
        }
        if (AH.d == 0) {
            // goto LABEL_4;
        }
        AH.d = v14;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (AH.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v22 = AH.a ^ 0x4B45D79434A3;
        if (((int)(NativeSupport.raw(96426, v232))) != 0) {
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
            v232 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v232);
            v23 = sub_46EF4360ED20(env, 96426, v43);
        }
        v206 = Cipher.getInstance(v23);
        v207 = (int)(((int)(v206 >>> 32)) >>> 32);
        v207 = 2;
        if (((int)(NativeSupport.raw(96427, v231))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v231 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v231);
            v28 = sub_46EF4360ED20(env, 96427, v46);
        }
        v208.m256i_i64[0] = v28;
        v208.m256i_i64[0] = SecretKeyFactory.getInstance(v208);
        v208.m256i_i32[2] = 8;
        v32 = new byte[8];
        v208.m256i_i64[1] = v32;
        if (v32 != 0) {
            v208.m256i_i64[2] = v32;
            v208.m256i_i32[6] = 0;
            v34 = HIBYTE(AH.a);
            v209 = (int)(((int)(v34 >>> 32)) >>> 32);
            v209 = (byte)v34;
            if ((v208.m256i_i32[6] >= v32.length) || (v208.m256i_i32[6] < 0)) {
                // label LABEL_209:
                // goto LABEL_226;
            }
            NativeSupport.setByteArrayRegion(v32, v208.m256i_u32[6], 1, v209);
            do {
                v208.m256i_i64[2] = v208.m256i_i64[1];
                v208.m256i_i32[6] = 1;
                v209 = (int)((byte)(((long)(v22 << 8)) >> 56));
                if (v208.m256i_i64[1] == 0) {
                    // goto LABEL_225;
                }
                v51 = v208.m256i_i64[1].length;
                if ((v208.m256i_i32[6] >= v51) || (v208.m256i_i32[6] < 0)) {
                    // goto LABEL_209;
                }
                NativeSupport.setByteArrayRegion(v208.m256i_i64[1], v208.m256i_u32[6], 1, v209);
                if (0 >= 0xFF) {
                    v262 = *v208.m256i_i8;
                    *v208.m256i_i8 = v262;
                } else {
                    v48 = 0 + 1;
                }
                v208.m256i_i32[4] = ++v38;
                v208.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v208.m256i_i64[2] = new DESKeySpec();
            if (v208.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v208.m256i_u64[2]) = *(v208.m256i_u64[1]);
            v208.m256i_i64[1] = v208.m256i_i64[3];
            v208.m256i_i64[2] = v208.m256i_i64[3];
            v208.m256i_i64[3] = v208.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v208.m256i_i64[2] == 0) {
                // goto LABEL_225;
            }
            super.<init>(v208.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v208.m256i_i64[0] == 0) {
                // goto LABEL_225;
            }
            v208.m256i_i64[0] = v208.m256i_i64[0].generateSecret(v208.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v58 = new IvParameterSpec();
            v208.m256i_i64[1] = v58;
            if (v58 == 0) {
                // goto LABEL_4;
            }
            v208.m256i_i64[2] = v58;
            v208.m256i_i32[6] = 8;
            v208.m256i_i64[3] = new byte[8];
            if (v208.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v208.m256i_i64[2] == 0) {
                // goto LABEL_225;
            }
            super.<init>(v208.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v206 == 0) {
                // label LABEL_225:
                // label LABEL_226:
                // goto LABEL_4;
            }
            v206.init(v207);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v206 = 9;
            v63 = new long[9];
            if (v63 == 0) {
                // goto LABEL_4;
            }
            v206 = 0;
            if (((int)(NativeSupport.raw(96428, v230))) != 0) {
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
                v191 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v230 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v230);
                v65 = sub_46EF4360ED20(env, 96428, v193);
            }
            v206 = sub_46EF4360F510(env, v65);
            v207 = 0;
            v208.m256i_i32[0] = 8;
            // label LABEL_82:
            if (v65 == 0) {
                // goto LABEL_225;
            }
            v206 = v65.substring(v207);
            if (((int)(NativeSupport.raw(96429, v229))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v73 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v229 = v73.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v75 = NewGlobalRef(v229);
                v72 = sub_46EF4360ED20(env, 96429, v75);
            }
            if (v206 != 0) {
                v206 = v206.getBytes(v72);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v207 = 0;
                v208.m256i_i64[0] = v206;
                v208.m256i_i32[2] = 0;
                if (v206 != 0) {
                    if ((v208.m256i_i32[2] < v206.length) && (v208.m256i_i32[2] >= 0)) {
                        v79 = GetPrimitiveArrayCritical(v206, 0);
                        v208.m256i_i32[0] = *(v79 + v208.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v206, v79, 2);
                        v208.m256i_i64[0] = ((long)v208.m256i_u32[0]) << 56;
                        v208.m256i_i64[1] = v206;
                        v208.m256i_i32[4] = 1;
                        if ((v208.m256i_i32[4] < v206.length) && (v208.m256i_i32[4] >= 0)) {
                            v81 = GetPrimitiveArrayCritical(v206, 0);
                            v208.m256i_i32[2] = *(v81 + v208.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v206, v81, 2);
                            v208.m256i_i64[2] = 2;
                            v208.m256i_i64[0] = ((long)v208.m256i_u8[8]) << 48;
                            v208.m256i_i64[1] = v206;
                            if ((v208.m256i_i32[4] < v206.length) && (v208.m256i_i32[4] >= 0)) {
                                v83 = GetPrimitiveArrayCritical(v206, 0);
                                v208.m256i_i32[2] = *(v83 + v208.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v206, v83, 2);
                                v208.m256i_i64[2] = 3;
                                v208.m256i_i64[0] = ((long)v208.m256i_u8[8]) << 40;
                                v208.m256i_i64[1] = v206;
                                if ((v208.m256i_i32[4] < v206.length) && (v208.m256i_i32[4] >= 0)) {
                                    v85 = GetPrimitiveArrayCritical(v206, 0);
                                    v208.m256i_i32[2] = *(v85 + v208.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v206, v85, 2);
                                    v208.m256i_i64[2] = 4;
                                    v208.m256i_i64[0] = ((long)v208.m256i_u8[8]) << 32;
                                    v208.m256i_i64[1] = v206;
                                    if ((v208.m256i_i32[4] < v206.length) && (v208.m256i_i32[4] >= 0)) {
                                        v87 = GetPrimitiveArrayCritical(v206, 0);
                                        v208.m256i_i32[2] = *(v87 + v208.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v206, v87, 2);
                                        v208.m256i_i64[2] = 5;
                                        v208.m256i_i64[0] = (int)(v208.m256i_i32[2] << 24);
                                        v208.m256i_i64[1] = v206;
                                        if ((v208.m256i_i32[4] < v206.length) && (v208.m256i_i32[4] >= 0)) {
                                            v89 = GetPrimitiveArrayCritical(v206, 0);
                                            v208.m256i_i32[2] = *(v89 + v208.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v206, v89, 2);
                                            v208.m256i_i64[2] = 6;
                                            v208.m256i_i64[0] = v208.m256i_u8[8] << 16;
                                            v208.m256i_i64[1] = v206;
                                            if ((v208.m256i_i32[4] < v206.length) && (v208.m256i_i32[4] >= 0)) {
                                                v91 = GetPrimitiveArrayCritical(v206, 0);
                                                v208.m256i_i32[2] = *(v91 + v208.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v206, v91, 2);
                                                v208.m256i_i64[2] = 7;
                                                v208.m256i_i64[0] = (int)(v208.m256i_i16[4] << 8);
                                                v208.m256i_i64[1] = v206;
                                                if ((v208.m256i_i32[4] < v206.length) && (v208.m256i_i32[4] >= 0)) {
                                                    v93 = GetPrimitiveArrayCritical(v206, 0);
                                                    v208.m256i_i32[2] = *(v93 + v208.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v206, v93, 2);
                                                    v208.m256i_i64[0] = v208.m256i_u8[8];
                                                    v208.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v208.m256i_u64[1]) = *v208.m256i_i8;
                                                    v208.m256i_i64[0] = v208.m256i_i64[2];
                                                    v208.m256i_i32[2] = 8;
                                                    v95 = new byte[8];
                                                    v208.m256i_i64[1] = v95;
                                                    if (v95 != 0) {
                                                        v96 = 0 + 1;
                                                        while (1) {
                                                            v224 = v206;
                                                            v226 = v96;
                                                            v208.m256i_i64[2] = v95;
                                                            v208.m256i_i32[6] = 0;
                                                            v209 = (int)(SHIBYTE(v208.m256i_i64[1]));
                                                            v109 = jni_558(env);
                                                            if (v208.m256i_i32[6] >= v109) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v95, v208.m256i_u32[6], 1, v209, String.class);
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v208.m256i_i32[6] = 1;
                                                            v209 = (int)(SBYTE6(v208.m256i_i64[1]));
                                                            v111 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v111) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v208.m256i_i64[1], v208.m256i_u32[6], 1, v209);
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v208.m256i_i32[6] = 2;
                                                            v209 = (int)(SBYTE5(v208.m256i_i64[1]));
                                                            v113 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v113) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v208.m256i_i64[1], v208.m256i_u32[6], 1, v209);
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v208.m256i_i32[6] = 3;
                                                            v115 = (int)(v208.m256i_i64[1] >>> 32);
                                                            v115 = SBYTE4(v208.m256i_i64[1]);
                                                            v116 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v116) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v208.m256i_i64[1], v208.m256i_u32[6], 1, v115);
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v208.m256i_i32[6] = 4;
                                                            v118 = v208.m256i_i64[1] >> 24;
                                                            v118 = SBYTE3(v208.m256i_i64[1]);
                                                            v119 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v119) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v208.m256i_i64[1], v208.m256i_u32[6], 1, v118);
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v208.m256i_i32[6] = 5;
                                                            v121 = v208.m256i_i64[1] >> 16;
                                                            v121 = SBYTE2(v208.m256i_i64[1]);
                                                            v122 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v122) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v208.m256i_i64[1], v208.m256i_u32[6], 1, v121);
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v208.m256i_i32[6] = 6;
                                                            v124 = v208.m256i_i64[1] >> 8;
                                                            v124 = SBYTE1(v208.m256i_i64[1]);
                                                            v125 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v125) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v208.m256i_i64[1], v208.m256i_u32[6], 1, v124);
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v208.m256i_i32[6] = 7;
                                                            v209 = (int)(((int)(v208.m256i_i64[1] >>> 32)) >>> 32);
                                                            v209 = (byte)v208.m256i_i64[1];
                                                            v127 = v208.m256i_i64[1].length;
                                                            if ((v208.m256i_i32[6] >= v127) || (v208.m256i_i32[6] < 0)) {
                                                                // goto LABEL_209;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v208.m256i_i64[1], v208.m256i_u32[6], 1, v209);
                                                            v208.m256i_i64[1] = v206;
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v208.m256i_i64[1] == 0) {
                                                                // goto LABEL_225;
                                                            }
                                                            v208.m256i_i64[1] = v208.m256i_i64[1].doFinal(v208.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v208.m256i_i32[4] = 0;
                                                            if (v208.m256i_i64[1] == 0) {
                                                                // goto LABEL_225;
                                                            }
                                                            v131 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[4] >= v131) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[4] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v132 = GetPrimitiveArrayCritical(v208.m256i_i64[1], 0);
                                                            v208.m256i_i32[2] = *(v132 + v208.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v208.m256i_i64[1], v132, 2);
                                                            v208.m256i_i64[1] = ((long)v208.m256i_u32[2]) << 56;
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v208.m256i_i32[6] = 1;
                                                            v133 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v133) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v134 = GetPrimitiveArrayCritical(v208.m256i_i64[1], 0);
                                                            v208.m256i_i32[4] = *(v134 + v208.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v208.m256i_i64[1], v134, 2);
                                                            v208.m256i_i64[3] = 2;
                                                            v208.m256i_i64[1] = ((long)v208.m256i_u8[16]) << 48;
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v135 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v135) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v136 = GetPrimitiveArrayCritical(v208.m256i_i64[1], 0);
                                                            v208.m256i_i32[4] = *(v136 + v208.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v208.m256i_i64[1], v136, 2);
                                                            v208.m256i_i64[3] = 3;
                                                            v208.m256i_i64[1] = ((long)v208.m256i_u8[16]) << 40;
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v137 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v137) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v138 = GetPrimitiveArrayCritical(v208.m256i_i64[1], 0);
                                                            v208.m256i_i32[4] = *(v138 + v208.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v208.m256i_i64[1], v138, 2);
                                                            v208.m256i_i64[3] = 4;
                                                            v208.m256i_i64[1] = ((long)v208.m256i_u8[16]) << 32;
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v139 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v139) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v140 = GetPrimitiveArrayCritical(v208.m256i_i64[1], 0);
                                                            v208.m256i_i32[4] = *(v140 + v208.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v208.m256i_i64[1], v140, 2);
                                                            v208.m256i_i64[3] = 5;
                                                            v208.m256i_i64[1] = (int)(v208.m256i_i32[4] << 24);
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v141 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v141) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v208.m256i_i64[1], 0);
                                                            v208.m256i_i32[4] = *(v142 + v208.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v208.m256i_i64[1], v142, 2);
                                                            v208.m256i_i64[3] = 6;
                                                            v208.m256i_i64[1] = v208.m256i_u8[16] << 16;
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v143 = v208.m256i_i64[1].length;
                                                            if (v208.m256i_i32[6] >= v143) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[6] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v208.m256i_i64[1], 0);
                                                            v208.m256i_i32[4] = *(v144 + v208.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v208.m256i_i64[1], v144, 2);
                                                            v208.m256i_i64[3] = 7;
                                                            v208.m256i_i64[1] = (int)(v208.m256i_i16[8] << 8);
                                                            v208.m256i_i64[2] = v208.m256i_i64[1];
                                                            v145 = v208.m256i_i64[1].length;
                                                            if ((v208.m256i_i32[6] >= v145) || (v208.m256i_i32[6] < 0)) {
                                                                // goto LABEL_209;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v208.m256i_i64[1], 0);
                                                            v208.m256i_i32[4] = *(v146 + v208.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v208.m256i_i64[1], v146, 2);
                                                            v208.m256i_i64[3] = 255;
                                                            v208.m256i_i64[1] = v208.m256i_u8[16];
                                                            *(v208.m256i_u64[1]) = *v208.m256i_i8;
                                                            v208.m256i_i64[0] = v208.m256i_i64[2];
                                                            if (v48 >= 0xFF) {
                                                            } else {
                                                                v147 = v48 + 1;
                                                            }
                                                            if (v208.m256i_i32[2] != 0) {
                                                                if (v63 == 0) {
                                                                    // goto LABEL_225;
                                                                }
                                                                if ((((int)v207) >= v63.length) || (((int)v207) < 0)) {
                                                                    // goto LABEL_209;
                                                                }
                                                                SetLongArrayRegion(v63, (int)v207, 1, v208.m256i_i64[0], Cipher.class);
                                                                v206 = 8;
                                                                v207 = v224;
                                                                if (8 < ((int)v224)) {
                                                                    if (v147 == 255) {
                                                                    } else {
                                                                        v48 = v147 + 1;
                                                                    }
                                                                    v207 = 8;
                                                                    v187 = 8 + 8;
                                                                    v208.m256i_i32[0] = 8 + 8;
                                                                    // goto LABEL_82;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(96430, v228))) != 0) {
                                                                } else {
                                                                    __rdtsc();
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
                                                                    v228 = v159.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v161 = NewGlobalRef(v228);
                                                                    v154 = sub_46EF4360ED20(env, 96430, v161);
                                                                }
                                                                v206 = sub_46EF4360F510(env, v154);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v206 == 0) {
                                                                    // goto LABEL_225;
                                                                }
                                                                if ((((int)v154) >= v206.length) || (((int)v154) < 0)) {
                                                                    // goto LABEL_209;
                                                                }
                                                                SetLongArrayRegion(v63, (int)v154, 1, v208.m256i_i64[0], String.class);
                                                                v206 = 8;
                                                                v207 = v224;
                                                                if (8 >= ((int)v224)) {
                                                                    AH.b = v63;
                                                                    v199 = new ConcurrentHashMap();
                                                                    if (v199 != 0) {
                                                                        if (v199 == 0) {
                                                                            // goto LABEL_225;
                                                                        }
                                                                        super.<init>();
                                                                        AH.c = v199;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v147 == 255) {
                                                                    // goto LABEL_173;
                                                                }
                                                                ++v147;
                                                            }
                                                            // label LABEL_173:
                                                            v207 = 8;
                                                            v103 = 8 + 8;
                                                            v208.m256i_i32[0] = 8 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v65 == 0) {
                                                                // goto LABEL_225;
                                                            }
                                                            v206 = v65.substring(v207);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(96431, v227))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v166 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v227 = v166.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v168 = NewGlobalRef(v227);
                                                                v165 = sub_46EF4360ED20(env, 96431, v168);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v206 == 0) {
                                                                // goto LABEL_225;
                                                            }
                                                            v206 = v206.getBytes(v165);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v207 = v226;
                                                            v208.m256i_i64[0] = v206;
                                                            v208.m256i_i32[2] = 0;
                                                            if (v206 == 0) {
                                                                // goto LABEL_225;
                                                            }
                                                            if (v208.m256i_i32[2] >= v206.length) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[2] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v171 = GetPrimitiveArrayCritical(v206, 0);
                                                            v208.m256i_i32[0] = *(v171 + v208.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v206, v171, 2);
                                                            v208.m256i_i64[0] = ((long)v208.m256i_u32[0]) << 56;
                                                            v208.m256i_i64[1] = v206;
                                                            v208.m256i_i32[4] = 1;
                                                            if (v208.m256i_i32[4] >= v206.length) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[4] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v173 = GetPrimitiveArrayCritical(v206, 0);
                                                            v208.m256i_i32[2] = *(v173 + v208.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v206, v173, 2);
                                                            v208.m256i_i64[2] = 2;
                                                            v208.m256i_i64[0] = ((long)v208.m256i_u8[8]) << 48;
                                                            v208.m256i_i64[1] = v206;
                                                            if (v208.m256i_i32[4] >= v206.length) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[4] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v175 = GetPrimitiveArrayCritical(v206, 0);
                                                            v208.m256i_i32[2] = *(v175 + v208.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v206, v175, 2);
                                                            v208.m256i_i64[2] = 3;
                                                            v208.m256i_i64[0] = ((long)v208.m256i_u8[8]) << 40;
                                                            v208.m256i_i64[1] = v206;
                                                            if (v208.m256i_i32[4] >= v206.length) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[4] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v177 = GetPrimitiveArrayCritical(v206, 0);
                                                            v208.m256i_i32[2] = *(v177 + v208.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v206, v177, 2);
                                                            v208.m256i_i64[2] = 4;
                                                            v208.m256i_i64[0] = ((long)v208.m256i_u8[8]) << 32;
                                                            v208.m256i_i64[1] = v206;
                                                            if (v208.m256i_i32[4] >= v206.length) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[4] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v179 = GetPrimitiveArrayCritical(v206, 0);
                                                            v208.m256i_i32[2] = *(v179 + v208.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v206, v179, 2);
                                                            v208.m256i_i64[2] = 5;
                                                            v208.m256i_i64[0] = (int)(v208.m256i_i32[2] << 24);
                                                            v208.m256i_i64[1] = v206;
                                                            if (v208.m256i_i32[4] >= v206.length) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[4] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v206, 0);
                                                            v208.m256i_i32[2] = *(v181 + v208.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v206, v181, 2);
                                                            v208.m256i_i64[2] = 6;
                                                            v208.m256i_i64[0] = v208.m256i_u8[8] << 16;
                                                            v208.m256i_i64[1] = v206;
                                                            if (v208.m256i_i32[4] >= v206.length) {
                                                                // goto LABEL_209;
                                                            }
                                                            if (v208.m256i_i32[4] < 0) {
                                                                // goto LABEL_209;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v206, 0);
                                                            v208.m256i_i32[2] = *(v183 + v208.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v206, v183, 2);
                                                            v208.m256i_i64[2] = 7;
                                                            v208.m256i_i64[0] = (int)(v208.m256i_i16[4] << 8);
                                                            v208.m256i_i64[1] = v206;
                                                            if ((v208.m256i_i32[4] >= v206.length) || (v208.m256i_i32[4] < 0)) {
                                                                // goto LABEL_209;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v206, 0);
                                                            v208.m256i_i32[2] = *(v185 + v208.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v206, v185, 2);
                                                            *v208.m256i_i8 = v208.m256i_u8[8] | ((int)v208.m256i_u64[0]);
                                                            *(v208.m256i_u64[1]) = *v208.m256i_i8;
                                                            v208.m256i_i64[0] = v208.m256i_i64[2];
                                                            v208.m256i_i32[2] = 8;
                                                            v208.m256i_i64[1] = new byte[8];
                                                            v96 = v226 + 1;
                                                            if (v208.m256i_i64[1] == 0) {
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
                    // goto LABEL_209;
                }
            }
            // goto LABEL_225;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
