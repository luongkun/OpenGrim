package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ce
public class ce implements DR {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public ce() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36ded740  (()La/VM;)
    // lift confidence: low
    public VM c() {
            long v8;
            long v13;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v42;
            long v44;
            long v51;
            long v56;
            long v59;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v85;
            long v90;
            long v93;
            long v102;
            long v104;
            long v105;
            long v108;
            long v115;
            long v116;

        v8 = ce.a ^ 0x1AA9971D1DAA;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self != 0) {
            v116 = self.o(v8);
            v15 = ce.a ^ 0x45297F76B0C6;
            if (((int)(NativeSupport.raw(56268, v115))) == 0) {
                v42 = Object.lookup();
                return null;
                v44 = new Class[3];
                v44[0] = MethodHandles.Lookup.class;
                v44[1] = String.class;
                v44[2] = MethodType.class;
                v51 = MethodType.methodType();
                return null;
                v42.findStatic();
                return null;
                v56 = new Class[3];
                v59 = env;
                NativeSupport.raw(a1, v56, 0, Object.class);
                v56[1] = Long.TYPE;
                v56[2] = Long.TYPE;
                v66 = MethodType.methodType();
                v68 = new Object[3];
                v68[0] = v42;
                v68[1] = "\u00ed";
                v68[2] = v66;
                v115 = InternalUtil.invokeMethodHandle();
                v115 = InternalUtil.spreadOf();
                v74 = NewGlobalRef(v115);
                v115 = sub_46EF4360ED20(a1, 56268, v74);
            }
            v17 = new Object[3];
            v17[0] = v116;
            v22 = Long.valueOf();
            v17[1] = v22;
            v23 = Long.valueOf();
            v17[2] = v23;
            v27 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(56269, v115))) == 0) {
                v76 = Object.lookup();
                return null;
                v78 = new Class[3];
                v78[0] = MethodHandles.Lookup.class;
                v78[1] = String.class;
                v78[2] = MethodType.class;
                v85 = MethodType.methodType();
                return null;
                v76.findStatic();
                return null;
                v90 = new Class[3];
                v93 = env;
                NativeSupport.raw(a1, v90, 0, Object.class);
                v90[1] = Long.TYPE;
                v90[2] = Long.TYPE;
                v102 = MethodType.methodType();
                v104 = new Object[3];
                v104[0] = v76;
                v105 = &aWd[2];
                v104[1] = v105;
                v104[2] = v102;
                v115 = InternalUtil.invokeMethodHandle();
                v115 = InternalUtil.spreadOf();
                v108 = NewGlobalRef(v115);
                v115 = sub_46EF4360ED20(a1, 56269, v108);
            }
            v29 = new Object[3];
            v29[0] = v27;
            v34 = Long.valueOf();
            v29[1] = v34;
            v35 = Long.valueOf();
            v29[2] = v35;
            v39 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36deece0  (()La/VM;)
    // lift confidence: low
    public VM a() {
            long v8;
            long v13;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v42;
            long v44;
            long v51;
            long v56;
            long v59;
            long v66;
            long v68;
            long v74;
            long v76;
            long v78;
            long v85;
            long v90;
            long v93;
            long v102;
            long v104;
            long v105;
            long v108;
            long v115;
            long v116;

        v8 = ce.a ^ 0x1AA9971D1DAA;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self != 0) {
            v116 = self.o(v8);
            v15 = ce.a ^ 0x21EDEFAD2E7C;
            if (((int)(NativeSupport.raw(56267, v115))) == 0) {
                v42 = Object.lookup();
                return null;
                v44 = new Class[3];
                v44[0] = MethodHandles.Lookup.class;
                v44[1] = String.class;
                v44[2] = MethodType.class;
                v51 = MethodType.methodType();
                return null;
                v42.findStatic();
                return null;
                v56 = new Class[3];
                v59 = env;
                NativeSupport.raw(a1, v56, 0, Object.class);
                v56[1] = Long.TYPE;
                v56[2] = Long.TYPE;
                v66 = MethodType.methodType();
                v68 = new Object[3];
                v68[0] = v42;
                v68[1] = "\u00ed";
                v68[2] = v66;
                v115 = InternalUtil.invokeMethodHandle();
                v115 = InternalUtil.spreadOf();
                v74 = NewGlobalRef(v115);
                v115 = sub_46EF4360ED20(a1, 56267, v74);
            }
            v17 = new Object[3];
            v17[0] = v116;
            v22 = Long.valueOf();
            v17[1] = v22;
            v23 = Long.valueOf();
            v17[2] = v23;
            v27 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(56270, v115))) == 0) {
                v76 = Object.lookup();
                return null;
                v78 = new Class[3];
                v78[0] = MethodHandles.Lookup.class;
                v78[1] = String.class;
                v78[2] = MethodType.class;
                v85 = MethodType.methodType();
                return null;
                v76.findStatic();
                return null;
                v90 = new Class[3];
                v93 = env;
                NativeSupport.raw(a1, v90, 0, Object.class);
                v90[1] = Long.TYPE;
                v90[2] = Long.TYPE;
                v102 = MethodType.methodType();
                v104 = new Object[3];
                v104[0] = v76;
                v105 = &aWd[2];
                v104[1] = v105;
                v104[2] = v102;
                v115 = InternalUtil.invokeMethodHandle();
                v115 = InternalUtil.spreadOf();
                v108 = NewGlobalRef(v115);
                v115 = sub_46EF4360ED20(a1, 56270, v108);
            }
            v29 = new Object[3];
            v29[0] = v27;
            v34 = Long.valueOf();
            v29[1] = v34;
            v35 = Long.valueOf();
            v29[2] = v35;
            v39 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36df00c0  (()La/LG;)
    // lift confidence: low
    public LG W() {
            long v8;
            long v13;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v33;
            long v38;
            long v39;
            long v43;
            long v45;
            long v50;
            long v51;
            long v55;
            long v57;
            long v62;
            long v63;
            long v66;
            long v68;
            long v75;
            long v80;
            long v83;
            long v90;
            long v92;
            long v98;
            long v100;
            long v102;
            long v109;
            long v114;
            long v117;
            long v129;
            long v131;
            long v132;
            long v135;
            long v137;
            long v139;
            long v146;
            long v151;
            long v157;
            long v160;
            long v162;
            long v166;
            long v168;
            long v170;
            long v177;
            long v182;
            long v192;
            long v194;
            long v198;
            long v202;
            long v213;
            long v214;
            long v215;

        v8 = ce.a ^ 0x1AA9971D1DAA;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self != 0) {
            v215 = self.o(v8);
            v15 = ce.a ^ 0x324280D29C83;
            if (((int)(NativeSupport.raw(56271, v213))) == 0) {
                v66 = Object.lookup();
                return null;
                v68 = new Class[3];
                v68[0] = MethodHandles.Lookup.class;
                v68[1] = String.class;
                v68[2] = MethodType.class;
                v75 = MethodType.methodType();
                return null;
                v66.findStatic();
                return null;
                v80 = new Class[3];
                v83 = env;
                NativeSupport.raw(a1, v80, 0, Object.class);
                v80[1] = Long.TYPE;
                v80[2] = Long.TYPE;
                v90 = MethodType.methodType();
                v92 = new Object[3];
                v92[0] = v66;
                v92[1] = "\u00ed";
                v92[2] = v90;
                v213 = InternalUtil.invokeMethodHandle();
                v213 = InternalUtil.spreadOf();
                v98 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 56271, v98);
            }
            v17 = new Object[3];
            v17[0] = v215;
            v22 = Long.valueOf();
            v17[1] = v22;
            v23 = Long.valueOf();
            v17[2] = v23;
            v27 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(56273, v213))) == 0) {
                v100 = Object.lookup();
                return null;
                v102 = new Class[3];
                v102[0] = MethodHandles.Lookup.class;
                v102[1] = String.class;
                v102[2] = MethodType.class;
                v109 = MethodType.methodType();
                return null;
                v100.findStatic();
                return null;
                v114 = new Class[4];
                v117 = env;
                NativeSupport.raw(a1, v114, 0, Object.class);
                v114[1] = Double.TYPE;
                v114[2] = Long.TYPE;
                v114[3] = Long.TYPE;
                v129 = MethodType.methodType();
                v131 = new Object[3];
                v131[0] = v100;
                v132 = &aWd[2];
                v131[1] = v132;
                v131[2] = v129;
                v213 = InternalUtil.invokeMethodHandle();
                v213 = InternalUtil.spreadOf();
                v135 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 56273, v135);
            }
            v29 = new Object[4];
            v29[0] = v27;
            v33 = Double.valueOf();
            v29[1] = v33;
            v38 = Long.valueOf();
            v29[2] = v38;
            v39 = Long.valueOf();
            v29[3] = v39;
            v43 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(56275, v213))) == 0) {
                v137 = Object.lookup();
                return null;
                v139 = new Class[3];
                v139[0] = MethodHandles.Lookup.class;
                v139[1] = String.class;
                v139[2] = MethodType.class;
                v146 = MethodType.methodType();
                return null;
                v214 = v137.findStatic();
                return null;
                v151 = new Class[2];
                v157 = GetStaticObjectField(Long.class);
                v151[0] = v157;
                v151[1] = Long.TYPE;
                v160 = MethodType.methodType();
                v162 = new Object[3];
                v162[0] = v137;
                v162[1] = "v";
                v162[2] = v160;
                v213 = InternalUtil.invokeMethodHandle();
                v213 = InternalUtil.spreadOf();
                v166 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 56275, v166);
            }
            v45 = new Object[2];
            v50 = Long.valueOf();
            v45[0] = v50;
            v51 = Long.valueOf();
            v45[1] = v51;
            v55 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(56278, v213))) == 0) {
                v168 = Object.lookup();
                return null;
                v170 = new Class[3];
                v170[0] = MethodHandles.Lookup.class;
                v170[1] = String.class;
                v170[2] = MethodType.class;
                v177 = MethodType.methodType();
                return null;
                v214 = v168.findStatic();
                return null;
                v182 = new Class[4];
                v182[0] = Object.class;
                v182[1] = Object.class;
                v182[2] = Long.TYPE;
                v182[3] = Long.TYPE;
                v192 = MethodType.methodType();
                v194 = new Object[3];
                v194[0] = v168;
                v194[1] = "\u00ed";
                v194[2] = v192;
                v213 = InternalUtil.invokeMethodHandle();
                v213 = InternalUtil.spreadOf();
                v198 = NewGlobalRef(v213);
                v213 = sub_46EF4360ED20(a1, 56278, v198);
            }
            v57 = new Object[4];
            v57[0] = v43;
            v57[1] = v55;
            v62 = Long.valueOf();
            v57[2] = v62;
            v63 = Long.valueOf();
            v57[3] = v63;
            v202 = InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef36df2670  (()La/aN;)
    // lift confidence: low
    public aN g() {
            long v8;
            long v13;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v49;
            long v56;
            long v64;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v90;
            long v95;
            long v100;
            long v109;
            long v111;
            long v112;
            long v115;
            long v120;
            double v121;

        v121 = COERCE_DOUBLE(ce.a);
        v8 = v121 ^ 0x1AA9971D1DAA;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self == 0.0) {
        } else {
            v121 = COERCE_DOUBLE(COERCE_DOUBLE(self).o(v8));
            v15 = v121 ^ 0x14884E6DF464;
            if (((int)(NativeSupport.raw(56272, v120))) == 0) {
                v47 = Object.lookup();
                return null;
                v49 = new Class[3];
                v49[0] = MethodHandles.Lookup.class;
                v49[1] = String.class;
                v49[2] = MethodType.class;
                v56 = MethodType.methodType();
                return null;
                v47.findStatic();
                v64 = new Class[3];
                v64[0] = Object.class;
                v64[1] = Long.TYPE;
                v64[2] = Long.TYPE;
                v71 = MethodType.methodType();
                v73 = new Object[3];
                v73[0] = v47;
                v73[1] = "\u00ed";
                v73[2] = v71;
                v120 = InternalUtil.invokeMethodHandle();
                v120 = InternalUtil.spreadOf();
                v79 = NewGlobalRef(v120);
                v120 = sub_46EF4360ED20(a1, 56272, v79);
            }
            v17 = new Object[3];
            v17[0] = COERCE_DOUBLE(v121);
            v22 = Long.valueOf();
            v17[1] = v22;
            v23 = Long.valueOf();
            v17[2] = v23;
            v27 = InternalUtil.invokeSpread();
            v121 = v27.floatValue();
            if (((int)(NativeSupport.raw(56274, v120))) == 0) {
                v81 = Object.lookup();
                return null;
                v83 = new Class[3];
                v83[0] = MethodHandles.Lookup.class;
                v83[1] = String.class;
                v83[2] = MethodType.class;
                v90 = MethodType.methodType();
                return null;
                v81.findStatic();
                return null;
                v95 = new Class[3];
                v100 = env;
                NativeSupport.raw(a1, v95, 0, Double.TYPE);
                v95[1] = Long.TYPE;
                v95[2] = Long.TYPE;
                v109 = MethodType.methodType();
                v111 = new Object[3];
                v111[0] = v81;
                v112 = &aWd[2];
                v111[1] = v112;
                v111[2] = v109;
                v120 = InternalUtil.invokeMethodHandle();
                v120 = InternalUtil.spreadOf();
                v115 = NewGlobalRef(v120);
                v120 = sub_46EF4360ED20(a1, 56274, v115);
            }
            v30 = new Object[3];
            v34 = Double.valueOf();
            v30[0] = v34;
            v39 = Long.valueOf();
            v30[1] = v39;
            v40 = Long.valueOf();
            v30[2] = v40;
            v44 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        }
    }

    // native EA: 0x46ef36df3c20  (()La/FD;)
    // lift confidence: low
    public FD f() {
            long v8;
            long v13;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v49;
            long v56;
            long v64;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v90;
            long v95;
            long v100;
            long v109;
            long v111;
            long v112;
            long v115;
            long v120;
            double v121;

        v121 = COERCE_DOUBLE(ce.a);
        v8 = v121 ^ 0x1AA9971D1DAA;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self == 0.0) {
        } else {
            v121 = COERCE_DOUBLE(COERCE_DOUBLE(self).o(v8));
            v15 = v121 ^ 0x531F59B46ECB;
            if (((int)(NativeSupport.raw(56276, v120))) == 0) {
                v47 = Object.lookup();
                return null;
                v49 = new Class[3];
                v49[0] = MethodHandles.Lookup.class;
                v49[1] = String.class;
                v49[2] = MethodType.class;
                v56 = MethodType.methodType();
                return null;
                v47.findStatic();
                v64 = new Class[3];
                v64[0] = Object.class;
                v64[1] = Long.TYPE;
                v64[2] = Long.TYPE;
                v71 = MethodType.methodType();
                v73 = new Object[3];
                v73[0] = v47;
                v73[1] = "\u00ed";
                v73[2] = v71;
                v120 = InternalUtil.invokeMethodHandle();
                v120 = InternalUtil.spreadOf();
                v79 = NewGlobalRef(v120);
                v120 = sub_46EF4360ED20(a1, 56276, v79);
            }
            v17 = new Object[3];
            v17[0] = COERCE_DOUBLE(v121);
            v22 = Long.valueOf();
            v17[1] = v22;
            v23 = Long.valueOf();
            v17[2] = v23;
            v27 = InternalUtil.invokeSpread();
            v121 = v27.floatValue();
            if (((int)(NativeSupport.raw(56277, v120))) == 0) {
                v81 = Object.lookup();
                return null;
                v83 = new Class[3];
                v83[0] = MethodHandles.Lookup.class;
                v83[1] = String.class;
                v83[2] = MethodType.class;
                v90 = MethodType.methodType();
                return null;
                v81.findStatic();
                return null;
                v95 = new Class[3];
                v100 = env;
                NativeSupport.raw(a1, v95, 0, Double.TYPE);
                v95[1] = Long.TYPE;
                v95[2] = Long.TYPE;
                v109 = MethodType.methodType();
                v111 = new Object[3];
                v111[0] = v81;
                v112 = &aWd[2];
                v111[1] = v112;
                v111[2] = v109;
                v120 = InternalUtil.invokeMethodHandle();
                v120 = InternalUtil.spreadOf();
                v115 = NewGlobalRef(v120);
                v120 = sub_46EF4360ED20(a1, 56277, v115);
            }
            v30 = new Object[3];
            v34 = Double.valueOf();
            v30[0] = v34;
            v39 = Long.valueOf();
            v30[1] = v39;
            v40 = Long.valueOf();
            v30[2] = v40;
            v44 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        }
    }

    // native EA: 0x46ef36df51a0  (()La/QF;)
    // lift confidence: low
    public QF m() {
            long v8;
            long v13;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v46;
            long v51;
            long v52;
            long v56;
            long v58;
            long v62;
            long v67;
            long v68;
            long v72;
            long v75;
            long v77;
            long v84;
            long v92;
            long v99;
            long v101;
            long v107;
            long v109;
            long v111;
            long v118;
            long v123;
            long v129;
            long v132;
            long v134;
            long v138;
            long v140;
            long v142;
            long v149;
            long v154;
            long v157;
            long v169;
            long v171;
            long v175;
            long v177;
            long v179;
            long v186;
            long v191;
            long v204;
            long v206;
            long v207;
            long v210;
            long v219;
            long v220;
            double v221;

        v221 = COERCE_DOUBLE(ce.a);
        v8 = v221 ^ 0x1AA9971D1DAA;
        v13 = Long.valueOf(v8);
        v8[0] = /*value unresolved*/ null;
        if (self == 0.0) {
        } else {
            v221 = COERCE_DOUBLE(COERCE_DOUBLE(self).o(v8));
            v15 = v221 ^ 0x2DFFE0C382B5;
            if (((int)(NativeSupport.raw(56279, v219))) == 0) {
                v75 = Object.lookup();
                return null;
                v77 = new Class[3];
                v77[0] = MethodHandles.Lookup.class;
                v77[1] = String.class;
                v77[2] = MethodType.class;
                v84 = MethodType.methodType();
                return null;
                v75.findStatic();
                v92 = new Class[3];
                v92[0] = Object.class;
                v92[1] = Long.TYPE;
                v92[2] = Long.TYPE;
                v99 = MethodType.methodType();
                v101 = new Object[3];
                v101[0] = v75;
                v101[1] = "\u00ed";
                v101[2] = v99;
                v219 = InternalUtil.invokeMethodHandle();
                v219 = InternalUtil.spreadOf();
                v107 = NewGlobalRef(v219);
                v219 = sub_46EF4360ED20(a1, 56279, v107);
            }
            v17 = new Object[3];
            v17[0] = COERCE_DOUBLE(v221);
            v22 = Long.valueOf();
            v17[1] = v22;
            v23 = Long.valueOf();
            v17[2] = v23;
            v27 = InternalUtil.invokeSpread();
            v221 = v27.floatValue();
            if (((int)(NativeSupport.raw(56280, v219))) == 0) {
                v109 = Object.lookup();
                return null;
                v111 = new Class[3];
                v111[0] = MethodHandles.Lookup.class;
                v111[1] = String.class;
                v111[2] = MethodType.class;
                v118 = MethodType.methodType();
                return null;
                v220 = v109.findStatic();
                return null;
                v123 = new Class[2];
                v129 = GetStaticObjectField(Long.class);
                v123[0] = v129;
                v123[1] = Long.TYPE;
                v132 = MethodType.methodType();
                v134 = new Object[3];
                v134[0] = v109;
                v134[1] = "v";
                v134[2] = v132;
                v219 = InternalUtil.invokeMethodHandle();
                v219 = InternalUtil.spreadOf();
                v138 = NewGlobalRef(v219);
                v219 = sub_46EF4360ED20(a1, 56280, v138);
            }
            v30 = new Object[2];
            v35 = Long.valueOf();
            v30[0] = v35;
            v36 = Long.valueOf();
            v30[1] = v36;
            v40 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(56282, v219))) == 0) {
                v140 = Object.lookup();
                return null;
                v142 = new Class[3];
                v142[0] = MethodHandles.Lookup.class;
                v142[1] = String.class;
                v142[2] = MethodType.class;
                v149 = MethodType.methodType();
                return null;
                v140.findStatic();
                return null;
                v154 = new Class[4];
                v157 = env;
                NativeSupport.raw(a1, v154, 0, Object.class);
                v154[1] = Double.TYPE;
                v154[2] = Long.TYPE;
                v154[3] = Long.TYPE;
                v169 = MethodType.methodType();
                v171 = new Object[3];
                v171[0] = v140;
                v171[1] = "\u00ed";
                v171[2] = v169;
                v219 = InternalUtil.invokeMethodHandle();
                v219 = InternalUtil.spreadOf();
                v175 = NewGlobalRef(v219);
                v219 = sub_46EF4360ED20(a1, 56282, v175);
            }
            v42 = new Object[4];
            v42[0] = v40;
            v46 = Double.valueOf();
            v42[1] = v46;
            v51 = Long.valueOf();
            v42[2] = v51;
            v52 = Long.valueOf();
            v42[3] = v52;
            v56 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(56283, v219))) == 0) {
                v177 = Object.lookup();
                return null;
                v179 = new Class[3];
                v179[0] = MethodHandles.Lookup.class;
                v179[1] = String.class;
                v179[2] = MethodType.class;
                v186 = MethodType.methodType();
                return null;
                v220 = v177.findStatic();
                return null;
                v191 = new Class[4];
                v191[0] = Double.TYPE;
                v191[1] = Object.class;
                v191[2] = Long.TYPE;
                v191[3] = Long.TYPE;
                v204 = MethodType.methodType();
                v206 = new Object[3];
                v206[0] = v177;
                v207 = &aWd[2];
                v206[1] = v207;
                v206[2] = v204;
                v219 = InternalUtil.invokeMethodHandle();
                v219 = InternalUtil.spreadOf();
                v210 = NewGlobalRef(v219);
                v219 = sub_46EF4360ED20(a1, 56283, v210);
            }
            v58 = new Object[4];
            v62 = Double.valueOf();
            v58[0] = v62;
            v58[1] = v56;
            v67 = Long.valueOf();
            v58[2] = v67;
            v68 = Long.valueOf();
            v58[3] = v68;
            v72 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        }
    }

    // native EA: 0x46ef36df7920  (()La/D;)
    // lift confidence: low
    public D X() {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x242, ExceptionClear x751, ExceptionOccurred x753, GetStaticLongField x1, GetStaticObjectField x63, IsInstanceOf x740, NewGlobalRef x23, NewObjectArray x93, NewStringUTF x46, SetObjectArrayElement x287, Throw x2, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef36e16510  (([Ljava/lang/Object;)La/Wf;)
    // lift confidence: medium
    private Wf o(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v29;
            long v31;
            long v38;
            long v43;
            long v49;
            long v52;
            long v54;
            long v55;
            long v60;
            Object[] v63 = new Object[10];

        if (arg0 == 0) {
            // label LABEL_22:
            // goto LABEL_25;
        }
        if (arg0.length <= 0) {
            // goto LABEL_25;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_25:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_22;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(56281, stack))) == 0) {
            v29 = Object.lookup();
            return null;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            return null;
            v43 = new Class[2];
            v49 = GetStaticObjectField(Long.class);
            v43[0] = v49;
            v43[1] = Long.TYPE;
            v52 = MethodType.methodType();
            v54 = new Object[3];
            v54[0] = v29;
            v55 = &aWd[2];
            v54[1] = v55;
            v54[2] = v52;
            v60 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef36e16f50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef36e16f60  ((JJ)I)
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
        if (ce.class == 0) {
            // goto LABEL_138;
        }
        if (ce.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ce.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ce.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ce.c[0] != 0) {
            // goto LABEL_7;
        }
        if (ce.class == 0) {
            // goto LABEL_138;
        }
        if (ce.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ce.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ce.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ce.b[0] != 0) && ((ce.b[0] instanceof String) != 0)) {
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
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ce.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ce.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ce.b[0].toCharArray();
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
                        if (ce.class == 0) {
                            break;
                        }
                        if (ce.c == 0) {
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
                        if (ce.c == 0) {
                            // goto LABEL_135;
                        }
                        ce.c[(int)v6] = v50;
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

    // native EA: 0x46ef36e17e20  (()V)
    // lift confidence: low
    private static void b() {
            long v45;
            long v47;
            long v49;
            long v51;
            long v53;
            long v55;
            long v56;
            long v58;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v67;
            long v68;
            long v70;
            long v71;
            long v73;
            long v74;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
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
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            Object[] v394 = new Object[3];
            Object[] v397 = new Object[4];
            Object[] v400 = new Object[3];
            Object[] v402 = new Object[4];
            Object[] v404 = new Object[5];
            Object[] v407 = new Object[5];
            Object[] v450 = new Object[8];
            Object[] v473 = new Object[8];
            Object[] v526 = new Object[8];
            Object[] v549 = new Object[4];
            Object[] v550 = new Object[4];
            Object[] v551 = new Object[6];
            Object[] v552 = new Object[6];
            Object[] v553 = new Object[6];
            Object[] v554 = new Object[6];
            Object[] v555 = new Object[6];
            Object[] v556 = new Object[6];
            Object[] v557 = new Object[6];
            Object[] v558 = new Object[6];
            Object[] v559 = new Object[6];
            Object[] v560 = new Object[6];
            Object[] v561 = new Object[6];
            Object[] v562 = new Object[6];
            Object[] v563 = new Object[6];
            Object[] v564 = new Object[6];
            Object[] v565 = new Object[6];
            Object[] v566 = new Object[6];
            Object[] v567 = new Object[11];
            Object[] v569 = new Object[15];

        if (((int)(NativeSupport.raw(56284, v319))) != 0) {
            if (ce.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x7B0077006B0045);
            v319 = v49.intern();
            v51 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(env, 56284, v51);
            if (ce.b != 0) {
                // label LABEL_7:
                ce.b[0] = v319;
                ce.b[1] = Double.TYPE;
                if (((int)(NativeSupport.raw(56286, v318))) != 0) {
                    if (ce.c != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v318 = v53.intern();
                    v55 = NewGlobalRef(v318);
                    v318 = sub_46EF4360ED20(env, 56286, v55);
                    if (ce.c != 0) {
                        // label LABEL_17:
                        ce.c[1] = v318;
                        if (((int)(NativeSupport.raw(56288, v317))) != 0) {
                        } else {
                            __rdtsc();
                            v56 = NativeSupport.newString(&0x200023005A000A);
                            v317 = v56.intern();
                            v58 = NewGlobalRef(v317);
                            v317 = sub_46EF4360ED20(env, 56288, v58);
                        }
                        ce.b[2] = v317;
                        if (((int)(NativeSupport.raw(56289, v316))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x75000E00410020);
                            v316 = v59.intern();
                            v61 = NewGlobalRef(v316);
                            v316 = sub_46EF4360ED20(env, 56289, v61);
                        }
                        ce.b[3] = v316;
                        ce.b[4] = Float.TYPE;
                        if (((int)(NativeSupport.raw(56290, v315))) != 0) {
                            if (ce.c != 0) {
                                // goto LABEL_33;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v62 = NativeSupport.newString(stack);
                            v315 = v62.intern();
                            v64 = NewGlobalRef(v315);
                            v315 = sub_46EF4360ED20(env, 56290, v64);
                            if (ce.c != 0) {
                                // label LABEL_33:
                                ce.c[4] = v315;
                                if (((int)(NativeSupport.raw(56292, v314))) != 0) {
                                } else {
                                    __rdtsc();
                                    v65 = NativeSupport.newString(&0x720067004C004D);
                                    v314 = v65.intern();
                                    v67 = NewGlobalRef(v314);
                                    v314 = sub_46EF4360ED20(env, 56292, v67);
                                }
                                ce.b[5] = v314;
                                if (((int)(NativeSupport.raw(56293, v313))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v68 = NativeSupport.newString(&0x3D005700640022);
                                    v313 = v68.intern();
                                    v70 = NewGlobalRef(v313);
                                    v313 = sub_46EF4360ED20(env, 56293, v70);
                                }
                                ce.b[6] = v313;
                                if (((int)(NativeSupport.raw(56294, v312))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&0x70000B00420068);
                                    v312 = v71.intern();
                                    v73 = NewGlobalRef(v312);
                                    v312 = sub_46EF4360ED20(env, 56294, v73);
                                }
                                ce.b[7] = v312;
                                if (((int)(NativeSupport.raw(56295, v311))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&1441836);
                                    v311 = v74.intern();
                                    v76 = NewGlobalRef(v311);
                                    v311 = sub_46EF4360ED20(env, 56295, v76);
                                }
                                ce.b[8] = v311;
                                if (((int)(NativeSupport.raw(56296, v310))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x46003F004F0027);
                                    v310 = v77.intern();
                                    v79 = NewGlobalRef(v310);
                                    v310 = sub_46EF4360ED20(env, 56296, v79);
                                }
                                ce.b[9] = v310;
                                ce.b[10] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(56298, v309))) != 0) {
                                    if (ce.c != 0) {
                                        // label LABEL_58:
                                        ce.c[10] = v309;
                                        ce.b[11] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(56299, v308))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v45 = NativeSupport.newString(stack);
                                            v308 = v45.intern();
                                            v47 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 56299, v47);
                                        }
                                        if (ce.c != 0) {
                                            ce.c[11] = v308;
                                            if (((int)(NativeSupport.raw(56301, v307))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x370062003A0019);
                                                v307 = v83.intern();
                                                v85 = NewGlobalRef(v307);
                                                v307 = sub_46EF4360ED20(env, 56301, v85);
                                            }
                                            ce.b[12] = v307;
                                            if (((int)(NativeSupport.raw(56302, v306))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v87 = NativeSupport.newString(&0x53002900320052);
                                                v306 = v87.intern();
                                                v89 = NewGlobalRef(v306);
                                                v306 = sub_46EF4360ED20(env, 56302, v89);
                                            }
                                            ce.b[13] = v306;
                                            if (((int)(NativeSupport.raw(56303, v305))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x60001C000E0016);
                                                v305 = v91.intern();
                                                v93 = NewGlobalRef(v305);
                                                v305 = sub_46EF4360ED20(env, 56303, v93);
                                            }
                                            ce.b[14] = v305;
                                            if (((int)(NativeSupport.raw(56304, v304))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x7C0050002B0001);
                                                v304 = v95.intern();
                                                v97 = NewGlobalRef(v304);
                                                v304 = sub_46EF4360ED20(env, 56304, v97);
                                            }
                                            ce.b[15] = v304;
                                            if (((int)(NativeSupport.raw(56305, v303))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v99 = NativeSupport.newString(stack);
                                                v303 = v99.intern();
                                                v101 = NewGlobalRef(v303);
                                                v303 = sub_46EF4360ED20(env, 56305, v101);
                                            }
                                            ce.b[16] = v303;
                                            if (((int)(NativeSupport.raw(56307, v302))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x73002400080004);
                                                v302 = v103.intern();
                                                v105 = NewGlobalRef(v302);
                                                v302 = sub_46EF4360ED20(env, 56307, v105);
                                            }
                                            ce.b[17] = v302;
                                            if (((int)(NativeSupport.raw(56308, v301))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x10004E00260019);
                                                v301 = v107.intern();
                                                v109 = NewGlobalRef(v301);
                                                v301 = sub_46EF4360ED20(env, 56308, v109);
                                            }
                                            ce.b[18] = v301;
                                            if (((int)(NativeSupport.raw(56309, v300))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x440045002D0005);
                                                v300 = v111.intern();
                                                v113 = NewGlobalRef(v300);
                                                v300 = sub_46EF4360ED20(env, 56309, v113);
                                            }
                                            ce.b[19] = v300;
                                            if (((int)(NativeSupport.raw(56310, v299))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v299 = v115.intern();
                                                v117 = NewGlobalRef(v299);
                                                v299 = sub_46EF4360ED20(env, 56310, v117);
                                            }
                                            ce.b[20] = v299;
                                            if (((int)(NativeSupport.raw(56312, v298))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v298 = v119.intern();
                                                v121 = NewGlobalRef(v298);
                                                v298 = sub_46EF4360ED20(env, 56312, v121);
                                            }
                                            ce.b[21] = v298;
                                            if (((int)(NativeSupport.raw(56313, v297))) != 0) {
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
                                                v123 = NativeSupport.newString(&0x3400250001002D);
                                                v297 = v123.intern();
                                                v125 = NewGlobalRef(v297);
                                                v297 = sub_46EF4360ED20(env, 56313, v125);
                                            }
                                            ce.b[22] = v297;
                                            if (((int)(NativeSupport.raw(56315, v296))) != 0) {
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
                                                v127 = NativeSupport.newString(&0x2F002300780015);
                                                v296 = v127.intern();
                                                v129 = NewGlobalRef(v296);
                                                v296 = sub_46EF4360ED20(env, 56315, v129);
                                            }
                                            ce.b[23] = v296;
                                            if (((int)(NativeSupport.raw(56317, v295))) != 0) {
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
                                                v295 = v131.intern();
                                                v133 = NewGlobalRef(v295);
                                                v295 = sub_46EF4360ED20(env, 56317, v133);
                                            }
                                            ce.b[24] = v295;
                                            if (((int)(NativeSupport.raw(56318, v294))) != 0) {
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
                                                v135 = NativeSupport.newString(stack);
                                                v294 = v135.intern();
                                                v137 = NewGlobalRef(v294);
                                                v294 = sub_46EF4360ED20(env, 56318, v137);
                                            }
                                            ce.b[25] = v294;
                                            if (((int)(NativeSupport.raw(56320, v293))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v293 = v139.intern();
                                                v141 = NewGlobalRef(v293);
                                                v293 = sub_46EF4360ED20(env, 56320, v141);
                                            }
                                            ce.b[26] = v293;
                                            if (((int)(NativeSupport.raw(56322, v292))) != 0) {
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
                                                v143 = NativeSupport.newString(&0x3B0020003E007B);
                                                v292 = v143.intern();
                                                v145 = NewGlobalRef(v292);
                                                v292 = sub_46EF4360ED20(env, 56322, v145);
                                            }
                                            ce.b[27] = v292;
                                            if (((int)(NativeSupport.raw(56324, v291))) != 0) {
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
                                                v147 = NativeSupport.newString(&0x41002100440031);
                                                v291 = v147.intern();
                                                v149 = NewGlobalRef(v291);
                                                v291 = sub_46EF4360ED20(env, 56324, v149);
                                            }
                                            ce.b[28] = v291;
                                            if (((int)(NativeSupport.raw(56325, v290))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v290 = v151.intern();
                                                v153 = NewGlobalRef(v290);
                                                v290 = sub_46EF4360ED20(env, 56325, v153);
                                            }
                                            ce.b[29] = v290;
                                            if (((int)(NativeSupport.raw(56327, v289))) != 0) {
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
                                                v155 = NativeSupport.newString(&0x7E004F00480008);
                                                v289 = v155.intern();
                                                v157 = NewGlobalRef(v289);
                                                v289 = sub_46EF4360ED20(env, 56327, v157);
                                            }
                                            ce.b[30] = v289;
                                            if (((int)(NativeSupport.raw(56329, v288))) != 0) {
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
                                                v159 = NativeSupport.newString(&0x4D00380002003E);
                                                v288 = v159.intern();
                                                v161 = NewGlobalRef(v288);
                                                v288 = sub_46EF4360ED20(env, 56329, v161);
                                            }
                                            ce.b[31] = v288;
                                            if (((int)(NativeSupport.raw(56331, v287))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v287 = v163.intern();
                                                v165 = NewGlobalRef(v287);
                                                v287 = sub_46EF4360ED20(env, 56331, v165);
                                            }
                                            ce.b[32] = v287;
                                            if (((int)(NativeSupport.raw(56334, v286))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v286 = v167.intern();
                                                v169 = NewGlobalRef(v286);
                                                v286 = sub_46EF4360ED20(env, 56334, v169);
                                            }
                                            ce.b[33] = v286;
                                            if (((int)(NativeSupport.raw(56335, v285))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v285 = v171.intern();
                                                v173 = NewGlobalRef(v285);
                                                v285 = sub_46EF4360ED20(env, 56335, v173);
                                            }
                                            ce.b[34] = v285;
                                            if (((int)(NativeSupport.raw(56337, v284))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v175 = NativeSupport.newString(stack);
                                                v284 = v175.intern();
                                                v177 = NewGlobalRef(v284);
                                                v284 = sub_46EF4360ED20(env, 56337, v177);
                                            }
                                            ce.b[35] = v284;
                                            if (((int)(NativeSupport.raw(56338, v283))) != 0) {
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
                                                v179 = NativeSupport.newString(stack);
                                                v283 = v179.intern();
                                                v181 = NewGlobalRef(v283);
                                                v283 = sub_46EF4360ED20(env, 56338, v181);
                                            }
                                            ce.b[36] = v283;
                                            if (((int)(NativeSupport.raw(56340, v282))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v282 = v183.intern();
                                                v185 = NewGlobalRef(v282);
                                                v282 = sub_46EF4360ED20(env, 56340, v185);
                                            }
                                            ce.b[37] = v282;
                                            if (((int)(NativeSupport.raw(56342, v281))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v281 = v187.intern();
                                                v189 = NewGlobalRef(v281);
                                                v281 = sub_46EF4360ED20(env, 56342, v189);
                                            }
                                            ce.b[38] = v281;
                                            if (((int)(NativeSupport.raw(56344, v280))) != 0) {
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
                                                v191 = NativeSupport.newString(&0x15007F00440040);
                                                v280 = v191.intern();
                                                v193 = NewGlobalRef(v280);
                                                v280 = sub_46EF4360ED20(env, 56344, v193);
                                            }
                                            ce.b[39] = v280;
                                            if (((int)(NativeSupport.raw(56345, v279))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v195 = NativeSupport.newString(stack);
                                                v279 = v195.intern();
                                                v197 = NewGlobalRef(v279);
                                                v279 = sub_46EF4360ED20(env, 56345, v197);
                                            }
                                            ce.b[40] = v279;
                                            if (((int)(NativeSupport.raw(56347, v278))) != 0) {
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
                                                v199 = NativeSupport.newString(stack);
                                                v278 = v199.intern();
                                                v201 = NewGlobalRef(v278);
                                                v278 = sub_46EF4360ED20(env, 56347, v201);
                                            }
                                            ce.b[41] = v278;
                                            if (((int)(NativeSupport.raw(56348, v277))) != 0) {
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
                                                v203 = NativeSupport.newString(&0x490076002C0019);
                                                v277 = v203.intern();
                                                v205 = NewGlobalRef(v277);
                                                v277 = sub_46EF4360ED20(env, 56348, v205);
                                            }
                                            ce.b[42] = v277;
                                            if (((int)(NativeSupport.raw(56350, v276))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v276 = v207.intern();
                                                v209 = NewGlobalRef(v276);
                                                v276 = sub_46EF4360ED20(env, 56350, v209);
                                            }
                                            ce.b[43] = v276;
                                            if (((int)(NativeSupport.raw(56352, v275))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v211 = NativeSupport.newString(stack);
                                                v275 = v211.intern();
                                                v213 = NewGlobalRef(v275);
                                                v275 = sub_46EF4360ED20(env, 56352, v213);
                                            }
                                            ce.b[44] = v275;
                                            if (((int)(NativeSupport.raw(56355, v274))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v215 = NativeSupport.newString(stack);
                                                v274 = v215.intern();
                                                v217 = NewGlobalRef(v274);
                                                v274 = sub_46EF4360ED20(env, 56355, v217);
                                            }
                                            ce.b[45] = v274;
                                            if (((int)(NativeSupport.raw(56356, v273))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v219 = NativeSupport.newString(stack);
                                                v273 = v219.intern();
                                                v221 = NewGlobalRef(v273);
                                                v273 = sub_46EF4360ED20(env, 56356, v221);
                                            }
                                            ce.b[46] = v273;
                                            if (((int)(NativeSupport.raw(56358, v272))) != 0) {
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
                                                v223 = NativeSupport.newString(&0x7E000D00520031);
                                                v272 = v223.intern();
                                                v225 = NewGlobalRef(v272);
                                                v272 = sub_46EF4360ED20(env, 56358, v225);
                                            }
                                            ce.b[47] = v272;
                                            if (((int)(NativeSupport.raw(56360, v271))) != 0) {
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
                                                v227 = NativeSupport.newString(stack);
                                                v271 = v227.intern();
                                                v229 = NewGlobalRef(v271);
                                                v271 = sub_46EF4360ED20(env, 56360, v229);
                                            }
                                            ce.b[48] = v271;
                                            if (((int)(NativeSupport.raw(56362, v270))) != 0) {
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
                                                v231 = NativeSupport.newString(&0x3B007C001C0027);
                                                v270 = v231.intern();
                                                v233 = NewGlobalRef(v270);
                                                v270 = sub_46EF4360ED20(env, 56362, v233);
                                            }
                                            ce.b[49] = v270;
                                            if (((int)(NativeSupport.raw(56363, v269))) != 0) {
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
                                                v235 = NativeSupport.newString(&0x5F005F00070050);
                                                v269 = v235.intern();
                                                v237 = NewGlobalRef(v269);
                                                v269 = sub_46EF4360ED20(env, 56363, v237);
                                            }
                                            ce.b[50] = v269;
                                            if (((int)(NativeSupport.raw(56364, v268))) != 0) {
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
                                                v239 = NativeSupport.newString(&0x77004400760033);
                                                v268 = v239.intern();
                                                v241 = NewGlobalRef(v268);
                                                v268 = sub_46EF4360ED20(env, 56364, v241);
                                            }
                                            ce.b[51] = v268;
                                            if (((int)(NativeSupport.raw(56365, v267))) != 0) {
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
                                                v243 = NativeSupport.newString(&0x450058003F0004);
                                                v267 = v243.intern();
                                                v245 = NewGlobalRef(v267);
                                                v267 = sub_46EF4360ED20(env, 56365, v245);
                                            }
                                            ce.b[52] = v267;
                                            if (((int)(NativeSupport.raw(56369, v266))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v247 = NativeSupport.newString(stack);
                                                v266 = v247.intern();
                                                v249 = NewGlobalRef(v266);
                                                v266 = sub_46EF4360ED20(env, 56369, v249);
                                            }
                                            ce.b[53] = v266;
                                            if (((int)(NativeSupport.raw(56370, v265))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v251 = NativeSupport.newString(stack);
                                                v265 = v251.intern();
                                                v253 = NewGlobalRef(v265);
                                                v265 = sub_46EF4360ED20(env, 56370, v253);
                                            }
                                            ce.b[54] = v265;
                                            if (((int)(NativeSupport.raw(56371, v264))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v255 = NativeSupport.newString(stack);
                                                v264 = v255.intern();
                                                v257 = NewGlobalRef(v264);
                                                v264 = sub_46EF4360ED20(env, 56371, v257);
                                            }
                                            ce.b[55] = v264;
                                            if (((int)(NativeSupport.raw(56373, v263))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v259 = NativeSupport.newString(stack);
                                                v263 = v259.intern();
                                                v261 = NewGlobalRef(v263);
                                                v263 = sub_46EF4360ED20(env, 56373, v261);
                                            }
                                            ce.b[56] = v263;
                                            return;
                                        }
                                        // label LABEL_128:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v80 = NativeSupport.newString(stack);
                                    v309 = v80.intern();
                                    v82 = NewGlobalRef(v309);
                                    v309 = sub_46EF4360ED20(env, 56298, v82);
                                    if (ce.c != 0) {
                                        // goto LABEL_58;
                                    }
                                }
                                // goto LABEL_128;
                            }
                        }
                        // goto LABEL_128;
                    }
                }
                // goto LABEL_128;
            }
        }
        // goto LABEL_128;
    }

    // native EA: 0x46ef36e1e000  ((JJ)Ljava/lang/Class;)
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

        v53 = ce.a(arg0);
        v54 = v53;
        if (ce.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ce.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ce.b[0] == 0) || (v15 = ce.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ce.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ce.class == 0) {
            // goto LABEL_41;
        }
        if (ce.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ce.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ce.class, ce.c);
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
        if (ce.class == 0) {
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
        if (ce.class == 0) {
            // goto LABEL_41;
        }
        if (ce.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ce.class, ce.b);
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

    // native EA: 0x46ef36e1e7e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef36e1ec60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ce.class == 0) {
            // goto LABEL_4;
        }
        if (ce.a == 0) {
            // goto LABEL_4;
        }
        v30 = ce.a(arg0);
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
                if (ce.class == 0) {
                    // goto LABEL_4;
                }
                if (ce.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ce.b(v30);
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

    // native EA: 0x46ef36e1f040  ((JJ)Ljava/lang/reflect/Field;)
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

        if (ce.class == 0) {
            // goto LABEL_4;
        }
        if (ce.a == 0) {
            // goto LABEL_4;
        }
        v150 = ce.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ce.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (ce.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= ce.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (ce.b[0] != 0) {
            v16 = ce.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (ce.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (ce.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < ce.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (ce.c[0] != 0) {
                        v150 = ce.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (ce.c[0] != 0) {
                            v150 = ce.c[0].substring(v151);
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
                            if (ce.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ce.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = ce.b(v150);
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
                            if (ce.c[0] != 0) {
                                v150 = ce.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (ce.c[0] != 0) {
                                    v150 = ce.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (ce.c[0] != 0) {
                                        v150 = ce.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = ce.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (ce.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = ce.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (ce.b == 0) {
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
                                                if (ce.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                ce.b[(int)v151] = v124;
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
                                                        if (ce.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (ce.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = ce.b(v150);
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
                                            if (ce.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ce.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56328, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 56328, v94);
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
                                                if (((int)(NativeSupport.raw(56332, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 56332, v148);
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
                                            if (ce.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = ce.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = ce.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (ce.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (ce.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = ce.b(&0x53E9EAEB593A7);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = ce.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (ce.class == 0) {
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
        v108 = ce.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (ce.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = ce.b[0].getKey();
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

    // native EA: 0x46ef36e21050  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef36e217d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ce.class == 0) {
            // goto LABEL_4;
        }
        if (ce.a == 0) {
            // goto LABEL_4;
        }
        v37 = ce.a(arg0);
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
                if (ce.class == 0) {
                    // goto LABEL_4;
                }
                if (ce.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ce.b(v37);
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

    // native EA: 0x46ef36e21c30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ce.class == 0) {
            // goto LABEL_4;
        }
        if (ce.a == 0) {
            // goto LABEL_4;
        }
        v315 = ce.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ce.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ce.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ce.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ce.b[0] == 0) || (v16 = ce.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ce.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ce.b[0] != 0) {
                v315 = ce.b[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.c.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
        if (ce.class == 0) {
            // goto LABEL_4;
        }
        if (ce.b == 0) {
            // goto LABEL_4;
        }
        v315 = ce.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.c[0].substring(v316);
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
                if (ce.class == 0) {
                    // goto LABEL_4;
                }
                if (ce.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ce.b(v315);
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
        if (ce.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ce.a == 0) {
                // goto LABEL_4;
            }
            v315 = ce.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(56354, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 56354, v105);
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
            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.c[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = ce.b(&0x53E9EAEB593A7);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.c[0].getInterfaces();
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
                            if (ce.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ce.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ce.b(v315);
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
                        if (ce.b == 0) {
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
                        if (ce.b == 0) {
                            // goto LABEL_289;
                        }
                        ce.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(56357, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 56357, v172);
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
                        if (((int)(NativeSupport.raw(56359, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 56359, v197);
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
                        if (ce.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ce.b[0].getName();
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
                        if (ce.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ce.b[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.c[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.c[0][0];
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
                                if (((int)(NativeSupport.raw(56361, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 56361, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.c[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.c[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.c[0].toString();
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
                        if (ce.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ce.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ce.b(&0x53E9EAEB593A7);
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
            if (ce.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.b == 0) {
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
        if (Class.b == 0) {
            // goto LABEL_289;
        }
        Class.b[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef36e25150  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 81)) > 0x25) || (, !(_bittest64(&0x2000000041, (int)(v139 - 81))))) {
            if (((int)v139) != 192) {
                if (ce.class == 0) {
                    // goto LABEL_19;
                }
                if (ce.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (ce.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, ce.class, ce.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (ce.b == 0) {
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
                v139 = NativeSupport.raw(a1, ce.class, ce.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (ce.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, ce.class, ce.a, arg4);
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
                                    if (v139 == 36) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 237) {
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
        if (ce.class == 0) {
            // goto LABEL_19;
        }
        if (ce.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, ce.class, ce.c, arg4);
        v20 = env;
        if (ce.b == 0) {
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
        v139 = NativeSupport.raw(a1, ce.class, ce.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (ce.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, ce.class, ce.a, arg4);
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
                            case 'Q':
                                // [stmt char_literal] 'Q'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'v':
                                // [stmt char_literal] 'v'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'W':
                                // [stmt char_literal] 'W'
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
        if (((int)(NativeSupport.raw(56372, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 56372, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(56374, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 56374, v111);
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
        if (((int)(NativeSupport.raw(56375, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 56375, v114);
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

    // native EA: 0x46ef36e26f90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ce.a(arg0);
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

    // native EA: 0x46ef36e27610  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ce.class == 0) {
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
        if (ce.class == 0) {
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
        if (((int)(NativeSupport.raw(56366, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 56366, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(56367, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 56367, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(56368, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 56368, v79);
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
            super.<init>(v86, ce.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef36e287c0  (()V)
    // lift confidence: high
    private static void _41c5edf36abb92c41b914f0db7a63fac() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            ce.a = odd.Lw(v5.lookupClass());
            ce.b = new Object[(int)57];
            ce.c = new String[(int)57];
            ce.b();
        }
    }

}
