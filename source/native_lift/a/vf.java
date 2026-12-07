package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/vf
public class vf {

    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public vf() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41c968d0  (()V)
    // lift confidence: low
    public void D() {
            long v15;
            long v21;
            long v27;
            long v33;
            long v39;

        tv.z();
        v15 = Long.valueOf(vf.a ^ 0x4CA8FCD56916);
        // [invalid target] vf.a ^ 0x4CA8FCD56916[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_58;
        }
        self.j(vf.a ^ 0x4CA8FCD56916);
        return;
        v21 = Long.valueOf(vf.a ^ 0x48B249029025);
        // [invalid target] vf.a ^ 0x48B249029025[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_58;
        }
        self.H(vf.a ^ 0x48B249029025);
        return;
        v27 = Long.valueOf(vf.a ^ 0x43B9860E35AF);
        // [invalid target] vf.a ^ 0x43B9860E35AF[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_58;
        }
        self.R(vf.a ^ 0x43B9860E35AF);
        return;
        v33 = Long.valueOf(vf.a ^ 0x19D2462497E7);
        // [invalid target] vf.a ^ 0x19D2462497E7[0] = /*value unresolved*/ null;
        if (self == 0) {
            // label LABEL_58:
            return;
        }
        self.x(vf.a ^ 0x19D2462497E7);
        v39 = Long.valueOf(vf.a ^ 0x9A6EBCB5E26);
        // [invalid target] vf.a ^ 0x9A6EBCB5E26[0] = /*value unresolved*/ null;
        self.E(vf.a ^ 0x9A6EBCB5E26);
        return;
        // goto LABEL_58;
    }

    // native EA: 0x46ef41c975d0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void H(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v40;
            long v45;
            long v46;
            long v55;
            long v57;
            long v64;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v90;
            long v96;
            long v101;
            long v104;
            long v112;
            long v114;
            long v118;
            long v120;
            long v122;
            long v128;
            long v136;
            long v139;
            long v148;
            long v150;
            long v154;
            long v163;
            long v164;

        if (arg0 == 0) {
            // goto LABEL_45;
        }
        if (arg0.length <= 0) {
            // goto LABEL_45;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_45:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(9099, v163))) == 0) {
                v55 = Object.lookup();
                return;
                v57 = new Class[3];
                v57[0] = MethodHandles.Lookup.class;
                v57[1] = String.class;
                v57[2] = MethodType.class;
                v64 = MethodType.methodType();
                v164 = v55.findStatic();
                return;
                v69 = new Class[2];
                v75 = GetStaticObjectField(Long.class);
                v69[0] = v75;
                v69[1] = Long.TYPE;
                v78 = MethodType.methodType();
                v80 = new Object[3];
                v80[0] = v55;
                v80[1] = "\u00e5";
                v80[2] = v78;
                v163 = InternalUtil.invokeMethodHandle();
                v163 = InternalUtil.spreadOf();
                v86 = NewGlobalRef(v163);
                v163 = sub_46EF4360ED20(a1, 9099, v86);
            }
            v14 = new Object[2];
            v19 = Long.valueOf();
            v14[0] = v19;
            v20 = Long.valueOf();
            v14[1] = v20;
            v24 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(9100, v163))) == 0) {
                v88 = Object.lookup();
                return;
                v90 = new Class[3];
                v90[0] = MethodHandles.Lookup.class;
                v90[1] = String.class;
                v90[2] = MethodType.class;
                v96 = MethodType.methodType();
                return;
                v88.findStatic();
                return;
                v101 = new Class[3];
                v104 = env;
                NativeSupport.raw(a1, v101, 0, Object.class);
                v101[1] = Long.TYPE;
                v101[2] = Long.TYPE;
                v112 = MethodType.methodType();
                v114 = new Object[3];
                v114[0] = v88;
                v114[1] = "\u00ce";
                v114[2] = v112;
                v163 = InternalUtil.invokeMethodHandle();
                v163 = InternalUtil.spreadOf();
                v118 = NewGlobalRef(v163);
                v163 = sub_46EF4360ED20(a1, 9100, v118);
            }
            v27 = new Object[3];
            v27[0] = v24;
            v32 = Long.valueOf();
            v27[1] = v32;
            v33 = Long.valueOf();
            v27[2] = v33;
            v37 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(9101, v163))) == 0) {
                v120 = Object.lookup();
                return;
                v122 = new Class[3];
                v122[0] = MethodHandles.Lookup.class;
                v122[1] = String.class;
                v122[2] = MethodType.class;
                v128 = MethodType.methodType();
                return;
                v120.findStatic();
                v136 = new Class[3];
                v139 = env;
                NativeSupport.raw(a1, v136, 0, Object.class);
                v136[1] = Long.TYPE;
                v136[2] = Long.TYPE;
                v148 = MethodType.methodType();
                v150 = new Object[3];
                v150[0] = v120;
                v150[1] = "\u00ce";
                v150[2] = v148;
                v163 = InternalUtil.invokeMethodHandle();
                v163 = InternalUtil.spreadOf();
                v154 = NewGlobalRef(v163);
                v163 = sub_46EF4360ED20(a1, 9101, v154);
            }
            v40 = new Object[3];
            v40[0] = v37;
            v45 = Long.valueOf();
            v40[1] = v45;
            v46 = Long.valueOf();
            v40[2] = v46;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef41c99160  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void j(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v26;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v40;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v79;
            long v81;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v99;
            long v101;
            byte v103;
            long v105;
            long v111;
            long v112;
            long v116;
            long v117;
            long v122;
            long v124;
            long v126;
            long v133;
            long v138;
            long v141;
            long v149;
            long v151;
            long v157;
            long v159;
            long v160;
            long v167;
            long v169;
            long v173;
            long v177;
            long v180;
            long v183;
            long v185;
            long v191;
            long v194;
            long v195;
            long v202;
            long v204;
            long v209;
            long v210;
            long v215;
            long v217;
            long v221;
            long v222;
            long v225;
            long v231;
            long v232;
            long v236;
            long v239;
            long v244;
            long v245;
            long v250;
            long v251;
            long v253;
            long v257;
            long v258;
            long v262;
            long v264;
            long v265;
            long v267;
            long v269;
            long v276;
            long v281;
            long v284;
            long v292;
            long v294;
            long v300;
            long v302;
            long v304;
            long v307;
            long v308;
            long v311;
            long v315;
            long v317;
            long v318;
            long v324;
            long v326;
            long v330;
            long v331;
            long v335;
            long v336;
            long v340;
            long v342;
            long v348;
            long v350;
            long v356;
            long v359;
            long v365;
            long v366;
            long v372;
            long v374;
            long v380;
            long v388;
            long v397;
            long v399;
            long v403;
            long v405;
            long v407;
            long v414;
            long v419;
            long v424;
            long v427;
            long v429;
            long v435;
            long v441;
            long v442;
            long v448;
            long v451;
            long v454;
            long v455;
            long v456;

        if (arg0 == 0) {
            // goto LABEL_37;
        }
        if (arg0.length <= 0) {
            // goto LABEL_37;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_37:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_102:
            return;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(9102, v454))) == 0) {
            v45 = Object.lookup();
            return;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v455 = v45.findStatic();
            return;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "\u00e5";
            v70[2] = v68;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 9102, v76);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(9103, v454))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v78 = Object.lookup();
            // goto LABEL_68;
            v159 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v160 = NativeSupport.raw(a1, 3, Class.class, 0);
            v159 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
            v159 = env;
            if (String.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v160, 1, String.class);
            v159 = env;
            if (MethodType.class == 0) {
                // goto LABEL_168;
            }
            NativeSupport.raw(a1, v160, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v167 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            // goto LABEL_68;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v169 = env;
            if (self.findStatic == 0) {
                v40 = NativeSupport.raw(a1);
                // goto LABEL_69;
            }
            v441 = NativeSupport.raw(a1, "a");
            v455 = v78.findStatic();
            // goto LABEL_68;
            v159 = env;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v173 = NativeSupport.raw(a1, 2, Class.class, 0, v441, v167, MethodHandles.Lookup.class, v454);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v177 = env;
            if (Long.TYPE == 0) {
                v40 = NativeSupport.raw(a1);
                // goto LABEL_69;
            }
            v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v173[0] = v180;
            v173[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v183 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v159 = env;
            if (Object.class == 0) {
                // label LABEL_168:
                v40 = NativeSupport.raw(a1);
                // goto LABEL_69;
            }
            v185 = NativeSupport.raw(a1, 3, Object.class, 0, v173);
            v185[0] = v78;
            v185[1] = "R";
            v185[2] = v183;
            // label LABEL_68:
            v40 = NativeSupport.exceptionOccurred();
            // goto LABEL_69;
            v191 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 9103, v191);
        }
        v26 = env;
        if (Object.class == 0) {
            v79 = NativeSupport.raw(a1);
            v122 = env;
            if (Pl.class == 0) {
                // goto LABEL_165;
            }
            if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                // goto LABEL_166;
            }
            // goto LABEL_71;
        }
        v27 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_68;
        }
        v32 = Long.valueOf();
        v27[0] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v33 = Long.valueOf();
        v27[1] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_68;
        }
        v37 = InternalUtil.invokeSpread();
        v39 = env;
        if (NativeSupport.hasException()) {
            v40 = NativeSupport.raw(a1);
            // label LABEL_69:
            v81 = env;
            if (Pl.class == 0) {
                // goto LABEL_105;
            }
            if ((NativeSupport.raw(a1, v40, Pl.class)) == 0) {
                // goto LABEL_106;
            }
            // goto LABEL_71;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_68;
        }
        if (v24 != 0) {
            // goto LABEL_190;
        }
        if (((int)(NativeSupport.raw(9104, v454))) != 0) {
            // goto LABEL_215;
        }
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        if (lookup == 0) {
            // goto LABEL_257;
        }
        v302 = Object.lookup();
        // goto LABEL_257;
        v317 = env;
        if (Class.class == 0) {
            // goto LABEL_296;
        }
        v318 = NativeSupport.raw(a1, 3, Class.class, 0);
        v317 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, v318, 0, MethodHandles.Lookup.class);
        v317 = env;
        if (String.class == 0) {
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, v318, 1, String.class);
        v317 = env;
        if (MethodType.class == 0) {
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, v318, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_257;
        }
        v324 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        // goto LABEL_257;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_257;
        }
        v326 = env;
        if (self.findStatic == 0) {
            v265 = NativeSupport.raw(a1);
            // goto LABEL_258;
        }
        v448 = NativeSupport.raw(a1, "a");
        v302.findStatic();
        // goto LABEL_257;
        v317 = env;
        // label LABEL_296:
        v265 = NativeSupport.raw(a1);
        // goto LABEL_258;
        NativeSupport.raw(a1, v330, 0, v331);
        if (Long.class == 0) {
            // goto LABEL_257;
        }
        v335 = env;
        if (Long.TYPE == 0) {
            v265 = NativeSupport.raw(a1);
            // label LABEL_258:
            v304 = env;
            if ((NativeSupport.raw(a1, v265, Pl.class)) == 0) {
                v103 = v265 instanceof Pl;
                // goto LABEL_89;
            }
            // goto LABEL_71;
            // goto LABEL_268;
        }
        v336 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v330[1] = v336;
        v330[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_257;
        }
        v340 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        v317 = env;
        if (Object.class == 0) {
            // goto LABEL_296;
        }
        v342 = NativeSupport.raw(a1, 3, Object.class, 0, v330);
        v342[0] = v302;
        v342[1] = "\u00ce";
        v342[2] = v340;
        if (InternalUtil.class == 0) {
            // goto LABEL_257;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_257;
        }
        v454 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_257;
        }
        v454 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        v348 = NewGlobalRef(v454);
        v454 = sub_46EF4360ED20(a1, 9104, v348);
        // label LABEL_215:
        v250 = env;
        if (Object.class == 0) {
            v308 = NativeSupport.raw(a1);
            // label LABEL_265:
            v304 = env;
            if ((NativeSupport.raw(a1, v308, Pl.class)) == 0) {
                v311 = env;
                // label LABEL_307:
                v103 = NativeSupport.raw(a1, v308, Pl.class);
                // label LABEL_89:
                if (v103 != 0) {
                    // label LABEL_90:
                    if (((int)(NativeSupport.raw(9109, v454))) == 0) {
                        v124 = Object.lookup();
                        return;
                        v126 = new Class[3];
                        v126[0] = MethodHandles.Lookup.class;
                        v126[1] = String.class;
                        v126[2] = MethodType.class;
                        v133 = MethodType.methodType();
                        return;
                        v124.findStatic();
                        return;
                        v138 = new Class[3];
                        v141 = env;
                        NativeSupport.raw(a1, v138, 0, Object.class);
                        v138[1] = Long.TYPE;
                        v138[2] = Long.TYPE;
                        v149 = MethodType.methodType();
                        v151 = new Object[3];
                        v151[0] = v124;
                        v151[1] = "\u00e5";
                        v151[2] = v149;
                        v454 = InternalUtil.invokeMethodHandle();
                        v454 = InternalUtil.spreadOf();
                        v157 = NewGlobalRef(v454);
                        v454 = sub_46EF4360ED20(a1, 9109, v157);
                    }
                    v105 = new Object[3];
                    v105[0] = v308;
                    v111 = Long.valueOf();
                    v105[1] = v111;
                    v112 = Long.valueOf();
                    v105[2] = v112;
                    v116 = InternalUtil.invokeSpread();
                    if (v116 != 0) {
                        v117 = env;
                        // label LABEL_167:
                        NativeSupport.raw(a1, v116);
                        return;
                    }
                    // goto LABEL_102;
                    return;
                }
                // label LABEL_106:
                Throw(v308);
                return;
            }
            // label LABEL_71:
            if (((int)(NativeSupport.raw(9105, v454))) != 0) {
                // goto LABEL_72;
            }
            if (Object.class == 0) {
                // goto LABEL_86;
            }
            if (lookup == 0) {
                // goto LABEL_86;
            }
            v101 = Object.lookup();
            // goto LABEL_86;
            v194 = env;
            v195 = NativeSupport.raw(a1, 3, Class.class, 0);
            v194 = env;
            NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
            v194 = env;
            NativeSupport.raw(a1, v195, 1, String.class);
            v194 = env;
            NativeSupport.raw(a1, v195, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_86;
            }
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            // goto LABEL_86;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_86;
            }
            v204 = env;
            v442 = NativeSupport.raw(a1, "a");
            v101.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_86:
                v99 = NativeSupport.exceptionOccurred();
                // goto LABEL_87;
            }
            if (Pl.class == 0) {
                v315 = NativeSupport.exceptionOccurred();
                Throw(v315);
                return;
            }
            v209 = env;
            v210 = NativeSupport.raw(a1, 3, Class.class, 0, v442, v202, MethodHandles.Lookup.class);
            v209 = env;
            NativeSupport.raw(a1, v210, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            v215 = env;
            if (Long.TYPE == 0) {
                v222 = NativeSupport.raw(a1);
                // goto LABEL_306;
            }
            v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v210[1] = v217;
            v210[2] = Long.TYPE;
            // label LABEL_187:
            // label LABEL_306:
            v311 = env;
            // goto LABEL_307;
            v209 = env;
            v350 = NativeSupport.raw(a1, 3, Object.class, 0, v210);
            v350[0] = v101;
            v350[1] = "\u00e5";
            v350[2] = v221;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v356 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 9105, v356);
            // label LABEL_72:
            v83 = env;
            v84 = NativeSupport.raw(a1, 3, Object.class, 0);
            v84[0] = v222;
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_86;
            }
            v90 = Long.valueOf();
            v84[1] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v91 = Long.valueOf();
            v84[2] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_86;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_86;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_86;
            }
            v95 = InternalUtil.invokeSpread();
            v97 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_82:
                v99 = NativeSupport.raw(a1);
                // goto LABEL_87;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_86;
            }
            if (v95 != 0) {
                Throw(v95);
                // goto LABEL_86;
            }
            v307 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_86;
            // goto LABEL_381;
            v79 = NativeSupport.raw(a1);
            v122 = env;
            if ((NativeSupport.raw(a1, v79, Pl.class)) != 0) {
                // goto LABEL_90;
            }
            // label LABEL_166:
            v117 = env;
            // goto LABEL_167;
            // label LABEL_165:
            NativeSupport.raw(a1);
            // goto LABEL_166;
            // goto LABEL_187;
            v222 = NativeSupport.raw(a1);
            // goto LABEL_306;
            // label LABEL_380:
            v99 = NativeSupport.raw(a1);
            // goto LABEL_87;
            // goto LABEL_379;
            // label LABEL_268:
            NativeSupport.raw(a1);
            // goto LABEL_106;
        }
        v251 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
        v251[0] = v37;
        // label LABEL_263:
        v308 = NativeSupport.exceptionOccurred();
        // goto LABEL_265;
        v257 = v253.method();
        v251[1] = v257;
        if ((NativeSupport.hasException()) || (v258 = InternalUtil.class.method(), v251[2] = v258, NativeSupport.hasException())) {
            // label LABEL_257:
            v265 = NativeSupport.exceptionOccurred();
            // goto LABEL_258;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_263;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_263;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_263;
        }
        v262 = InternalUtil.invokeSpread();
        v264 = env;
        if (NativeSupport.hasException()) {
            v265 = NativeSupport.raw(a1);
            // goto LABEL_258;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_257;
        }
        if (v262 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(9106, v454))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_86;
            }
            if (lookup == 0) {
                // goto LABEL_86;
            }
            v405 = Object.lookup();
            // goto LABEL_86;
            v194 = env;
            if (Class.class == 0) {
                // goto LABEL_379;
            }
            v407 = NativeSupport.raw(a1, 3, Class.class, 0);
            v194 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v407, 0, MethodHandles.Lookup.class);
            v194 = env;
            if (String.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v407, 1, String.class);
            v194 = env;
            if (MethodType.class == 0) {
                // goto LABEL_379;
            }
            NativeSupport.raw(a1, v407, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_86;
            }
            v414 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            // goto LABEL_86;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_86;
            }
            v204 = env;
            if (self.findStatic == 0) {
                // goto LABEL_380;
            }
            v451 = NativeSupport.raw(a1, "a");
            v455 = v405.findStatic();
            // goto LABEL_86;
            v194 = env;
            if (Class.class == 0) {
                // goto LABEL_379;
            }
            v419 = NativeSupport.raw(a1, 2, Class.class, 0, v451, v414, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_86;
            }
            v307 = env;
            if (Long.TYPE == 0) {
                // label LABEL_381:
                v99 = NativeSupport.raw(a1);
                // label LABEL_87:
                v81 = env;
                v103 = NativeSupport.raw(a1, v99, Pl.class);
                // goto LABEL_89;
                // label LABEL_105:
                NativeSupport.raw(a1);
                // goto LABEL_106;
            }
            v424 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v419[0] = v424;
            v419[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_86;
            }
            v427 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v194 = env;
            if (Object.class == 0) {
                // label LABEL_379:
                v99 = NativeSupport.raw(a1);
                // goto LABEL_87;
            }
            v429 = NativeSupport.raw(a1, 3, Object.class, 0, v419);
            v429[0] = v405;
            v429[1] = "R";
            v429[2] = v427;
            if (InternalUtil.class == 0) {
                // goto LABEL_86;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_86;
            }
            v454 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_86;
            }
            v454 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_86;
            }
            v435 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 9106, v435);
        }
        v194 = env;
        if (Object.class == 0) {
            // goto LABEL_379;
        }
        v359 = NativeSupport.raw(a1, 2, Object.class, 0, v251);
        if (Long.class == 0) {
            // goto LABEL_86;
        }
        if (Long.class == 0) {
            // goto LABEL_86;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_86;
        }
        v365 = Long.valueOf();
        v359[0] = v365;
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        v366 = Long.valueOf();
        v359[1] = v366;
        if (NativeSupport.hasException()) {
            // goto LABEL_86;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_86;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_86;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_86;
        }
        v37 = InternalUtil.invokeSpread();
        v97 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_82;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_86;
        }
        // label LABEL_190:
        if (((int)(NativeSupport.raw(9111, v454))) == 0) {
            v267 = Object.lookup();
            return;
            v269 = new Class[3];
            v269[0] = MethodHandles.Lookup.class;
            v269[1] = String.class;
            v269[2] = MethodType.class;
            v276 = MethodType.methodType();
            return;
            v267.findStatic();
            return;
            v281 = new Class[3];
            v284 = env;
            NativeSupport.raw(a1, v281, 0, Object.class);
            v281[1] = Long.TYPE;
            v281[2] = Long.TYPE;
            v292 = MethodType.methodType();
            v294 = new Object[3];
            v294[0] = v267;
            v294[1] = "\u00ce";
            v294[2] = v292;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v300 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 9111, v300);
        }
        v225 = new Object[3];
        v225[0] = v37;
        v231 = Long.valueOf();
        v225[1] = v231;
        v232 = Long.valueOf();
        v225[2] = v232;
        v236 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(9112, v454))) == 0) {
            v372 = Object.lookup();
            return;
            v374 = new Class[3];
            v374[0] = MethodHandles.Lookup.class;
            v374[1] = String.class;
            v374[2] = MethodType.class;
            v380 = MethodType.methodType();
            return;
            v456 = v372.findStatic();
            v388 = new Class[3];
            v388[0] = Object.class;
            v388[1] = Long.TYPE;
            v388[2] = Long.TYPE;
            v397 = MethodType.methodType();
            v399 = new Object[3];
            v399[0] = v372;
            v399[1] = "\u00ce";
            v399[2] = v397;
            v454 = InternalUtil.invokeMethodHandle();
            v454 = InternalUtil.spreadOf();
            v403 = NewGlobalRef(v454);
            v454 = sub_46EF4360ED20(a1, 9112, v403);
        }
        v239 = new Object[3];
        v239[0] = v236;
        v244 = Long.valueOf();
        v239[1] = v244;
        v245 = Long.valueOf();
        v239[2] = v245;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef41c9db10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void R(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v41;
            byte v45;
            long v47;
            long v50;
            long v52;
            long v58;
            long v67;
            long v80;
            long v82;
            long v88;
            long v90;
            long v94;
            long v99;
            long v100;
            int v104;
            long v116;
            long v119;
            long v124;
            long v128;
            long v134;
            long v137;
            long v139;
            long v145;
            long v148;
            long v151;
            long v156;
            long v169;
            long v171;
            long v175;
            long v182;
            long v184;
            long v185;
            long v187;
            long v189;

        if (arg0 == 0) {
            // goto LABEL_101;
        }
        if (arg0.length <= 0) {
            // label LABEL_105:
            // goto LABEL_107;
        }
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_104:
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_107;
        }
        if (self.longValue == 0) {
            // goto LABEL_107;
        }
        if (arg0[0] == 0) {
            // label LABEL_101:
            // goto LABEL_105;
        }
        arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (vf.class == 0) {
            // goto LABEL_107;
        }
        if (vf.a == 0) {
            // goto LABEL_107;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_107;
        }
        if (((int)(NativeSupport.raw(9107, v182))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_107;
            }
            if (lookup == 0) {
                // goto LABEL_107;
            }
            v185 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            // goto LABEL_107;
            if (Class.class == 0) {
                // goto LABEL_107;
            }
            v116 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_107;
            }
            v119 = env;
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_107;
            }
            v116[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_107;
            }
            v116[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_107;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_107;
            }
            if (self.findStatic == 0) {
                // goto LABEL_107;
            }
            v185 = v185.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            // goto LABEL_107;
            if (Class.class == 0) {
                // goto LABEL_107;
            }
            v128 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_107;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_107;
            }
            v134 = GetStaticObjectField(Long.class);
            v128[0] = v134;
            v128[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_107;
            }
            v137 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (Object.class == 0) {
                // goto LABEL_107;
            }
            v139 = new Object[3];
            v139[0] = v185;
            v139[1] = "\u00e5";
            v139[2] = v137;
            if (InternalUtil.class == 0) {
                // goto LABEL_107;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_107;
            }
            v182 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_107;
            }
            v182 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v145 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 9107, v145);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(9108, v182))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_107;
            }
            if (lookup == 0) {
                // goto LABEL_107;
            }
            v185 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            // goto LABEL_107;
            if (Class.class == 0) {
                // goto LABEL_107;
            }
            v148 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_107;
            }
            v151 = env;
            NativeSupport.raw(a1, v148, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_107;
            }
            v148[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_107;
            }
            v148[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_107;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (vf.class == 0) {
                // goto LABEL_107;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_107;
            }
            if (self.findStatic == 0) {
                // goto LABEL_107;
            }
            v184 = v185.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            // goto LABEL_107;
            if (Class.class == 0) {
                // goto LABEL_107;
            }
            v187 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_107;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_107;
            }
            v187[0] = Long.TYPE;
            v187[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_107;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (Object.class == 0) {
                // goto LABEL_107;
            }
            v171 = new Object[3];
            v171[0] = v185;
            v171[1] = "\u00e5";
            v171[2] = v169;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_107;
            }
            v182 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_107;
            }
            v182 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            v175 = NewGlobalRef(v182);
            v182 = sub_46EF4360ED20(a1, 9108, v175);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v37 != 0) {
            v39 = v37.T();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (List.class == 0) {
                // goto LABEL_107;
            }
            if (self.iterator == 0) {
                // goto LABEL_107;
            }
            if (v39 != 0) {
                v41 = v39.iterator();
                while (1) {
                    v185 = 0;
                    if (self.hasNext == 0) {
                        break;
                    }
                    if (v41 == 0) {
                        // goto LABEL_101;
                    }
                    v45 = v41.hasNext();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (v45 == 0) {
                        break;
                    }
                    if (self.next == 0) {
                        break;
                    }
                    v47 = v41.next();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (UI.class == 0) {
                        break;
                    }
                    if ((v47 instanceof UI) == 0) {
                        // goto LABEL_104;
                    }
                    if (((int)(NativeSupport.raw(9113, v182))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_107;
                        }
                        if (lookup == 0) {
                            // goto LABEL_107;
                        }
                        v50 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        // goto LABEL_107;
                        if (Class.class == 0) {
                            // goto LABEL_107;
                        }
                        v52 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_107;
                        }
                        v52[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_107;
                        }
                        v52[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_107;
                        }
                        v52[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_107;
                        }
                        v58 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        // goto LABEL_107;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_107;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_107;
                        }
                        v189 = v50.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_107;
                        }
                        if (Void.TYPE == 0) {
                            // goto LABEL_107;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_107;
                        }
                        v67 = new Class[4];
                        if (Object.class == 0) {
                            // goto LABEL_107;
                        }
                        v67[0] = Object.class;
                        if (Boolean.class == 0) {
                            // goto LABEL_107;
                        }
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_107;
                        }
                        v67[1] = Boolean.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_107;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_107;
                        }
                        v67[2] = Long.TYPE;
                        v67[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_107;
                        }
                        v80 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_107;
                        }
                        v82 = new Object[3];
                        v82[0] = v50;
                        v82[1] = "\u00ce";
                        v82[2] = v80;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_107;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_107;
                        }
                        v182 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_107;
                        }
                        v182 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_107;
                        }
                        v88 = NewGlobalRef(v182);
                        v182 = sub_46EF4360ED20(a1, 9113, v88);
                    }
                    v90 = new Object[4];
                    v90[0] = v47;
                    v94 = Boolean.valueOf();
                    v90[1] = v94;
                    v99 = Long.valueOf();
                    v90[2] = v99;
                    v100 = Long.valueOf();
                    v90[3] = v100;
                    InternalUtil.invokeSpread();
                    if (((int)v185) >= 0xFF) {
                    } else {
                        v104 = v185 + 1;
                    }
                    continue;
                    // goto LABEL_107;
                }
                // goto LABEL_107;
            }
        }
        // goto LABEL_101;
        // label LABEL_107:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef41c9fb40  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void x(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            int v46;
            int v60;
            long v83;
            long v85;
            long v86;
            long v89;
            long v92;
            long v94;
            long v98;
            long v104;
            long v106;
            long v109;
            long v111;
            long v117;
            long v119;
            long v125;
            long v126;
            long v130;
            int v131;
            long v144;
            long v146;
            long v153;
            long v158;
            long v164;
            long v167;
            long v169;
            long v175;
            long v177;
            long v179;
            long v182;
            long v187;
            long v201;
            long v203;
            long v207;
            long v209;
            long v214;
            long v215;
            long v219;
            long v221;
            long v223;
            long v226;
            long v231;
            long v245;
            long v247;
            long v253;
            long v255;
            long v258;
            long v260;
            long v265;
            long v266;
            long v270;
            long v272;
            long v274;
            long v281;
            long v286;
            long v295;
            long v297;
            long v303;
            long v309;
            long v318;
            long v319;
            long v320;
            long v321;
            long v323;
            long v324;
            long v336;

        if (arg0 == 0) {
            // goto LABEL_279;
        }
        if (arg0.length <= 0) {
            // goto LABEL_280;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_127;
        }
        if (arg0[0] == 0) {
            // goto LABEL_279;
        }
        v321 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (vf.class == 0) {
            // goto LABEL_282;
        }
        if (vf.a == 0) {
            // goto LABEL_282;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        v15 = vf.a ^ v321;
        if (((int)(NativeSupport.raw(9114, v318))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_282;
            }
            if (lookup == 0) {
                // goto LABEL_282;
            }
            v144 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            // goto LABEL_282;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v146 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_282;
            }
            v146[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_282;
            }
            v146[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_282;
            }
            v146[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_282;
            }
            v153 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_282;
            }
            if (self.findStatic == 0) {
                // goto LABEL_282;
            }
            v319 = v144.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            // goto LABEL_282;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v158 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_282;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_282;
            }
            v164 = GetStaticObjectField(Long.class);
            v158[0] = v164;
            v158[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_282;
            }
            v167 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (Object.class == 0) {
                // goto LABEL_282;
            }
            v169 = new Object[3];
            v169[0] = v144;
            v169[1] = "\u00e5";
            v169[2] = v167;
            if (InternalUtil.class == 0) {
                // goto LABEL_282;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_282;
            }
            v318 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_282;
            }
            v318 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            v175 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 9114, v175);
        }
        if (Object.class == 0) {
            // goto LABEL_282;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_282;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_282;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_282;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_282;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (((int)(NativeSupport.raw(9116, v318))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_282;
            }
            if (lookup == 0) {
                // goto LABEL_282;
            }
            v177 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            // goto LABEL_282;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v179 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_282;
            }
            v182 = env;
            NativeSupport.raw(a1, v179, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_282;
            }
            v179[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_282;
            }
            v179[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_282;
            }
            v187 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (vf.class == 0) {
                // goto LABEL_282;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_282;
            }
            if (self.findStatic == 0) {
                // goto LABEL_282;
            }
            v323 = v177.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            // goto LABEL_282;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v324 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_282;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_282;
            }
            v324[0] = Long.TYPE;
            v324[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_282;
            }
            v201 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (Object.class == 0) {
                // goto LABEL_282;
            }
            v203 = new Object[3];
            v203[0] = v177;
            v203[1] = "\u00e5";
            v203[2] = v201;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_282;
            }
            v318 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_282;
            }
            v318 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            v207 = NewGlobalRef(v318);
            v318 = sub_46EF4360ED20(a1, 9116, v207);
        }
        if (Object.class == 0) {
            // goto LABEL_282;
        }
        v29 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_282;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_282;
        }
        v34 = Long.valueOf();
        v29[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        v35 = Long.valueOf();
        v29[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_282;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_282;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (v27 == 0) {
            if (v39 == 0) {
                // goto LABEL_282;
            }
            if (((int)(NativeSupport.raw(9119, v318))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_282;
                }
                if (lookup == 0) {
                    // goto LABEL_282;
                }
                v221 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_282;
                }
                // goto LABEL_282;
                if (Class.class == 0) {
                    // goto LABEL_282;
                }
                v223 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_282;
                }
                v226 = env;
                NativeSupport.raw(a1, v223, 0, MethodHandles.Lookup.class);
                if (String.class == 0) {
                    // goto LABEL_282;
                }
                v223[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_282;
                }
                v223[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_282;
                }
                v231 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_282;
                }
                if (vf.class == 0) {
                    // goto LABEL_282;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_282;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_282;
                }
                v323 = v221.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_282;
                }
                // goto LABEL_282;
                if (Class.class == 0) {
                    // goto LABEL_282;
                }
                v324 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_282;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_282;
                }
                v324[0] = Long.TYPE;
                v324[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_282;
                }
                v245 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_282;
                }
                if (Object.class == 0) {
                    // goto LABEL_282;
                }
                v247 = new Object[3];
                v247[0] = v221;
                v247[1] = "\u00e5";
                v247[2] = v245;
                if (InternalUtil.class == 0) {
                    // goto LABEL_282;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_282;
                }
                v318 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_282;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_282;
                }
                v318 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_282;
                }
                v253 = NewGlobalRef(v318);
                v318 = sub_46EF4360ED20(a1, 9119, v253);
            }
            if (Object.class == 0) {
                // goto LABEL_282;
            }
            v209 = new Object[2];
            if (Long.class == 0) {
                // goto LABEL_282;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_282;
            }
            v214 = Long.valueOf();
            v209[0] = v214;
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            v215 = Long.valueOf();
            v209[1] = v215;
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_282;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_282;
            }
            v219 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
        }
        if (gt.class == 0) {
            // goto LABEL_282;
        }
        if (self.L == 0) {
            // goto LABEL_282;
        }
        if (v219 == 0) {
            // goto LABEL_279;
        }
        v320 = v219.L();
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (Map.class == 0) {
            // goto LABEL_282;
        }
        if (self.values == 0) {
            // goto LABEL_282;
        }
        if (v320 == 0) {
            // goto LABEL_279;
        }
        v320 = v320.values();
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (Collection.class == 0) {
            // goto LABEL_282;
        }
        if (self.iterator == 0) {
            // goto LABEL_282;
        }
        if (v320 == 0) {
            // goto LABEL_279;
        }
        v320 = v320.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_282;
        }
        if (Iterator.class == 0) {
            // goto LABEL_282;
        }
        v46 = -(v15 != 0x456BF562F8AC0302);
        if (v15 <= 0x456BF562F8AC0301) {
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_282;
            }
            if (v320 == 0) {
                // goto LABEL_279;
            }
            v320 = (int)(v320.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (((int)v320) == 0) {
                // goto LABEL_271;
            }
            if (self.next == 0) {
                // goto LABEL_282;
            }
            if (v320 == 0) {
                // goto LABEL_279;
            }
            v320 = v320.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_282;
            }
            if (xC.class == 0) {
                // goto LABEL_282;
            }
            if ((v320 instanceof xC) == 0) {
                // label LABEL_127:
                // label LABEL_280:
                // goto LABEL_282;
            }
            if (v15 > 0) {
                // goto LABEL_59;
            }
            // label LABEL_64:
            v323 = 0;
            if (xC.class == 0) {
                // goto LABEL_221;
            }
            if (self.D == 0) {
                // goto LABEL_221;
            }
            if (v320 == 0) {
                // goto LABEL_219;
            }
            v320.D();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (self.D == 0) {
                // goto LABEL_221;
            }
            if (v320 == 0) {
                // label LABEL_219:
                v104 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_221:
                    v255 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_267:
                    v255 = NativeSupport.raw(a1);
                }
                // label LABEL_222:
                v258 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v255, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(9122, v318))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_282;
                            }
                            if (lookup == 0) {
                                // goto LABEL_282;
                            }
                            v272 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            // goto LABEL_282;
                            if (Class.class == 0) {
                                // goto LABEL_282;
                            }
                            v274 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_282;
                            }
                            v274[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_282;
                            }
                            v274[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_282;
                            }
                            v274[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_282;
                            }
                            v281 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            // goto LABEL_282;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_282;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_282;
                            }
                            v272.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            // goto LABEL_282;
                            if (Class.class == 0) {
                                // goto LABEL_282;
                            }
                            v286 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_282;
                            }
                            v286[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_282;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_282;
                            }
                            v286[1] = Long.TYPE;
                            v286[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_282;
                            }
                            v295 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_282;
                            }
                            v297 = new Object[3];
                            v297[0] = v272;
                            v297[1] = "\u00e5";
                            v297[2] = v295;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_282;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_282;
                            }
                            v318 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_282;
                            }
                            v318 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            v303 = NewGlobalRef(v318);
                            v318 = sub_46EF4360ED20(a1, 9122, v303);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_282;
                        }
                        v260 = new Object[3];
                        v260[0] = v255;
                        if (Long.class == 0) {
                            // goto LABEL_282;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_282;
                        }
                        v265 = Long.valueOf();
                        v260[1] = v265;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        v266 = Long.valueOf();
                        v260[2] = v266;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_282;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_282;
                        }
                        v270 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_282;
                        }
                        if (v270 != 0) {
                            Throw();
                            // goto LABEL_282;
                        }
                        // goto LABEL_279;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v255);
                // goto LABEL_282;
            }
            v321 = 0x97EF71D9F7DE24F4.D(v15);
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (List.class == 0) {
                // goto LABEL_221;
            }
            if (List.class == 0) {
                // goto LABEL_221;
            }
            if (List.of == 0) {
                // goto LABEL_221;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (((int)(NativeSupport.raw(9120, v318))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_221;
                }
                if (lookup == 0) {
                    // goto LABEL_221;
                }
                v83 = Object.lookup();
                // goto LABEL_221;
                v85 = env;
                if (Class.class == 0) {
                    // goto LABEL_266;
                }
                v86 = NativeSupport.raw(a1, 3, Class.class, 0);
                v85 = env;
                // label LABEL_266:
                v255 = NativeSupport.raw(a1);
                // goto LABEL_222;
                NativeSupport.raw(a1, v86, 2, v89);
                if (methodType == 0) {
                    // goto LABEL_221;
                }
                v92 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_221;
                }
                // goto LABEL_221;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_221;
                }
                v94 = env;
                if (self.findStatic == 0) {
                    v255 = NativeSupport.raw(a1);
                    // goto LABEL_222;
                }
                v309 = NativeSupport.raw(a1, "a");
                v336 = v83.findStatic();
                // goto LABEL_221;
                v85 = env;
                if (Class.class == 0) {
                    // goto LABEL_266;
                }
                v98 = NativeSupport.raw(a1, 4, Class.class, 0, v309, v92);
                v85 = env;
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                NativeSupport.raw(a1, v98, 0, Object.class);
                v98[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_221;
                }
                v104 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_267;
                }
                v106 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v98[2] = v106;
                v98[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_221;
                }
                v109 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_221;
                }
                v85 = env;
                if (Object.class == 0) {
                    // goto LABEL_266;
                }
                v111 = NativeSupport.raw(a1, 3, Object.class, 0, v98);
                v111[0] = v83;
                v111[1] = "\u00ce";
                v111[2] = v109;
                if (InternalUtil.class == 0) {
                    // goto LABEL_221;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_221;
                }
                v318 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_221;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_221;
                }
                v318 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_221;
                }
                v117 = NewGlobalRef(v318);
                v318 = sub_46EF4360ED20(a1, 9120, v117);
            }
            v85 = env;
            if (Object.class == 0) {
                // goto LABEL_266;
            }
            v119 = NativeSupport.raw(a1, 4, Object.class, 0);
            v119[0] = v320;
            v119[1] = List.of();
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            if (Long.class == 0) {
                // goto LABEL_221;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_221;
            }
            v125 = Long.valueOf();
            v119[2] = v125;
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            v126 = Long.valueOf();
            v119[3] = v126;
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_221;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_221;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_221;
            }
            v130 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_221;
            }
            if (v270 != 0) {
                break;
            }
            v131 = v323 + 1;
            if (((int)(v323 + 1)) >= 0x100) {
        }
            if (Iterator.class == 0) {
                // goto LABEL_282;
            }
        }
        v320 = 1 | 0x456BF56200000000;
        if (v15 <= 0x456BF562F8AC0302) {
            // label LABEL_271:
            if (gt.class == 0) {
                // goto LABEL_282;
            }
            if (self.L == 0) {
                // goto LABEL_282;
            }
            if (v39 != 0) {
                v320 = v39.L();
                if (NativeSupport.hasException()) {
                    // goto LABEL_282;
                }
                if (Map.class == 0) {
                    // goto LABEL_282;
                }
                if (self.clear == 0) {
                    // goto LABEL_282;
                }
                if (v320 != 0) {
                    v320.clear();
                    // goto LABEL_282;
                }
            }
            // label LABEL_279:
            // goto LABEL_280;
        }
        v60 = v323 + 1;
        if (((int)(v323 + 1)) >= 0x100) {
        }
        // label LABEL_59:
        if (v27 != 0) {
            // goto LABEL_282;
        }
        v321 = 0;
        if (xC.class == 0) {
            // goto LABEL_221;
        }
        if (self.m == 0) {
            // goto LABEL_221;
        }
        if (v320 == 0) {
            // goto LABEL_219;
        }
        v320.m(v321);
        if (NativeSupport.hasException()) {
            // goto LABEL_221;
        }
        // goto LABEL_64;
        // label LABEL_282:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef41ca3350  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void E(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v29;
            long v30;
            long v36;
            long v37;
            long v42;
            long v44;
            long v49;
            long v51;
            long v58;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v85;
            long v87;
            long v88;
            long v95;
            long v97;
            long v103;
            long v105;
            long v111;
            long v114;
            long v116;
            long v122;
            long v124;
            long v129;
            long v130;
            long v132;
            long v134;
            long v139;
            long v141;
            long v143;
            long v147;
            long v149;
            long v150;
            long v154;
            long v157;
            long v159;
            long v166;
            long v171;
            long v174;
            long v182;
            long v184;
            long v190;
            long v194;
            long v196;
            long v203;
            long v208;
            long v214;
            long v217;
            long v219;
            long v225;
            long v227;
            long v232;
            long v233;
            long v237;
            long v239;
            long v240;
            long v245;
            long v246;
            long v248;
            long v250;
            long v252;
            long v253;
            long v255;
            long v257;
            long v263;
            long v268;
            long v276;
            long v278;
            long v284;
            long v286;
            long v289;
            long v292;
            long v294;
            long v300;
            long v305;
            long v314;
            long v316;
            long v323;
            long v324;
            long v330;
            long v332;
            long v336;
            long v340;
            long v342;
            long v345;
            long v347;
            long v353;
            long v354;
            long v356;
            long v358;
            long v364;
            long v369;
            long v377;
            long v379;
            long v385;
            long v387;
            long v392;
            long v393;
            long v399;
            long v401;
            long v402;
            long v408;
            long v410;
            long v414;
            long v418;
            long v420;
            long v423;
            long v425;
            long v431;
            long v433;
            long v434;
            long v439;
            long v440;
            long v444;
            long v446;
            long v447;
            long v451;
            long v453;
            long v460;
            long v464;
            long v473;
            long v475;
            long v481;
            long v486;
            long v488;
            long v495;
            long v500;
            long v508;
            long v510;
            long v516;
            long v518;
            long v523;
            long v524;
            long v528;
            long v536;
            long v541;
            long v544;
            long v550;
            long v551;
            long v552;

        if (arg0 == 0) {
            // goto LABEL_40;
        }
        if (arg0.length <= 0) {
            // goto LABEL_40;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_40:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_136:
            return;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(9115, v550))) == 0) {
            v49 = Object.lookup();
            return;
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v58 = MethodType.methodType();
            v551 = v49.findStatic();
            return;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v49;
            v74[1] = "\u00e5";
            v74[2] = v72;
            v550 = InternalUtil.invokeMethodHandle();
            v550 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v550);
            v550 = sub_46EF4360ED20(a1, 9115, v80);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        oh.H();
        if (((int)(NativeSupport.raw(9117, v550))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_71;
            }
            if (lookup == 0) {
                // goto LABEL_71;
            }
            v82 = Object.lookup();
            // goto LABEL_71;
            v87 = env;
            if (Class.class == 0) {
                // goto LABEL_195;
            }
            v88 = NativeSupport.raw(a1, 3, Class.class, 0);
            v87 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
            v87 = env;
            if (String.class == 0) {
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, v88, 1, String.class);
            v87 = env;
            if (MethodType.class == 0) {
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, v88, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_71;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            // goto LABEL_71;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_71;
            }
            v97 = env;
            if (self.findStatic == 0) {
                // goto LABEL_196;
            }
            NativeSupport.raw(a1, "a");
            v82.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (Void.class == 0) {
                // goto LABEL_71;
            }
            v103 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_197;
            }
            v551 = NativeSupport.raw(a1, Void.class, Void.TYPE);
            v87 = env;
            if (Class.class == 0) {
                // goto LABEL_195;
            }
            v105 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            v103 = env;
            if (Long.TYPE == 0) {
                // label LABEL_197:
                v44 = NativeSupport.raw(a1);
                // label LABEL_72:
                v85 = env;
                if ((NativeSupport.raw(a1, v44, Pl.class)) == 0) {
                    // goto LABEL_410;
                }
                // goto LABEL_123;
                // label LABEL_448:
                NativeSupport.raw(a1);
                // goto LABEL_410;
            }
            v111 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v105[0] = v111;
            v105[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_71;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v87 = env;
            if (Object.class == 0) {
                // goto LABEL_195;
            }
            v116 = NativeSupport.raw(a1, 3, Object.class, 0, v105, v95);
            v116[0] = v82;
            v116[1] = "\u00e5";
            v116[2] = v114;
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_71;
            }
            v550 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_71;
            }
            v550 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v122 = NewGlobalRef(v550);
            v550 = sub_46EF4360ED20(a1, 9117, v122);
        }
        v29 = env;
        if (Object.class == 0) {
            // label LABEL_120:
            v139 = NativeSupport.raw(a1);
            // label LABEL_121:
            v141 = env;
            if ((NativeSupport.raw(a1, v139, Pl.class)) != 0) {
                // label LABEL_123:
                if (((int)(NativeSupport.raw(9123, v550))) != 0) {
                    // goto LABEL_124;
                }
                v157 = Object.lookup();
                return;
                v159 = new Class[3];
                v159[0] = MethodHandles.Lookup.class;
                v159[1] = String.class;
                v159[2] = MethodType.class;
                v166 = MethodType.methodType();
                return;
                v157.findStatic();
                return;
                v171 = new Class[3];
                v174 = env;
                NativeSupport.raw(a1, v171, 0, Object.class);
                v171[1] = Long.TYPE;
                v171[2] = Long.TYPE;
                v182 = MethodType.methodType();
                v184 = new Object[3];
                v184[0] = v157;
                v184[1] = "\u00e5";
                v184[2] = v182;
                v550 = InternalUtil.invokeMethodHandle();
                v550 = InternalUtil.spreadOf();
                v190 = NewGlobalRef(v550);
                // goto LABEL_167;
            }
            // goto LABEL_410;
            // label LABEL_409:
            NativeSupport.raw(a1);
            // goto LABEL_410;
        }
        v30 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_119;
        }
        v36 = Long.valueOf();
        v30[0] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
        }
        v37 = Long.valueOf();
        v30[1] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_71;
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
        InternalUtil.invokeSpread();
        v42 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_36:
            v44 = NativeSupport.raw(a1);
            // goto LABEL_72;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_71;
        }
        if (((int)(NativeSupport.raw(9121, v550))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_71;
            }
            if (lookup == 0) {
                // goto LABEL_71;
            }
            v194 = Object.lookup();
            // goto LABEL_71;
            v87 = env;
            if (Class.class == 0) {
                // goto LABEL_195;
            }
            v196 = NativeSupport.raw(a1, 3, Class.class, 0);
            v87 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, v196, 0, MethodHandles.Lookup.class);
            v87 = env;
            if (String.class == 0) {
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, v196, 1, String.class);
            v87 = env;
            if (MethodType.class == 0) {
                // goto LABEL_195;
            }
            NativeSupport.raw(a1, v196, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_71;
            }
            v203 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            // goto LABEL_71;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_71;
            }
            v97 = env;
            v536 = NativeSupport.raw(a1, "a");
            v551 = v194.findStatic();
            // goto LABEL_71;
            v87 = env;
            v208 = NativeSupport.raw(a1, 2, Class.class, 0, v536, v203, MethodHandles.Lookup.class, v550);
            if (Long.class == 0) {
                // goto LABEL_71;
            }
            v103 = env;
            v214 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v208[0] = v214;
            v208[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_71;
            }
            v217 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v87 = env;
            v219 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
            v219[0] = v194;
            v219[1] = "\u00e5";
            v219[2] = v217;
            if (InternalUtil.class == 0) {
                // goto LABEL_71;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_71;
            }
            v550 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_71;
            }
            v550 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_71;
            }
            v225 = NewGlobalRef(v550);
            v550 = sub_46EF4360ED20(a1, 9121, v225);
            // goto LABEL_102;
            // goto LABEL_195;
            // goto LABEL_197;
            // label LABEL_195:
            v44 = NativeSupport.raw(a1);
            // goto LABEL_72;
            // label LABEL_196:
            v44 = NativeSupport.raw(a1);
            // goto LABEL_72;
        }
        // label LABEL_102:
        v29 = env;
        if (Object.class == 0) {
            // goto LABEL_120;
        }
        v124 = NativeSupport.raw(a1, 2, Object.class, 0, v30);
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_119;
        }
        v129 = Long.valueOf();
        v124[0] = v129;
        if ((NativeSupport.hasException()) || (v130 = Long.valueOf(), v124[1] = v130, NativeSupport.hasException())) {
            // label LABEL_71:
            v44 = NativeSupport.exceptionOccurred();
            // goto LABEL_72;
        }
        // label LABEL_119:
        v139 = NativeSupport.exceptionOccurred();
        // goto LABEL_121;
        v134 = v132.method();
        v42 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_36;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_71;
        }
        if (v24 == 0) {
            if (v134 == 0) {
                // goto LABEL_210;
            }
            if (((int)(NativeSupport.raw(9124, v550))) == 0) {
                v255 = Object.lookup();
                return;
                v257 = new Class[3];
                v257[0] = MethodHandles.Lookup.class;
                v257[1] = String.class;
                v257[2] = MethodType.class;
                v263 = MethodType.methodType();
                return;
                v551 = v255.findStatic();
                return;
                v268 = new Class[2];
                v268[0] = Long.TYPE;
                v268[1] = Long.TYPE;
                v276 = MethodType.methodType();
                v278 = new Object[3];
                v278[0] = v255;
                v278[1] = "\u00e5";
                v278[2] = v276;
                v550 = InternalUtil.invokeMethodHandle();
                v550 = InternalUtil.spreadOf();
                v284 = NewGlobalRef(v550);
                v550 = sub_46EF4360ED20(a1, 9124, v284);
            }
            v227 = new Object[2];
            v232 = Long.valueOf();
            v227[0] = v232;
            v233 = Long.valueOf();
            v227[1] = v233;
            v237 = InternalUtil.invokeSpread();
        }
        if (v237 == 0) {
            // goto LABEL_257;
        }
        v237.Q();
        // label LABEL_210:
        if (((int)(NativeSupport.raw(9125, v550))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_252;
            }
            if (lookup == 0) {
                // goto LABEL_252;
            }
            v286 = Object.lookup();
            // goto LABEL_252;
            v323 = env;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v324 = NativeSupport.raw(a1, 3, Class.class, 0);
            v323 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_315;
            }
            NativeSupport.raw(a1, v324, 0, MethodHandles.Lookup.class);
            v323 = env;
            if (String.class == 0) {
                // goto LABEL_315;
            }
            NativeSupport.raw(a1, v324, 1, String.class);
            v323 = env;
            if (MethodType.class == 0) {
                // goto LABEL_315;
            }
            NativeSupport.raw(a1, v324, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_252;
            }
            v330 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            // goto LABEL_252;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_252;
            }
            v332 = env;
            if (self.findStatic == 0) {
                v253 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            v541 = NativeSupport.raw(a1, "a");
            v551 = v286.findStatic();
            // goto LABEL_252;
            v323 = env;
            if (Class.class == 0) {
                // goto LABEL_315;
            }
            v336 = NativeSupport.raw(a1, 2, Class.class, 0, v541, v330, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_252;
            }
            v340 = env;
            if (Long.TYPE == 0) {
                v253 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            v342 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v336[0] = v342;
            v336[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_252;
            }
            v345 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_252;
            }
            v323 = env;
            if (Object.class == 0) {
                // label LABEL_315:
                v253 = NativeSupport.raw(a1);
                // goto LABEL_253;
            }
            v347 = NativeSupport.raw(a1, 3, Object.class, 0, v336);
            v347[0] = v286;
            v347[1] = "\u00e5";
            v347[2] = v345;
            // label LABEL_252:
            v253 = NativeSupport.exceptionOccurred();
            // goto LABEL_253;
            v353 = NewGlobalRef(v550);
            v550 = sub_46EF4360ED20(a1, 9125, v353);
        }
        v239 = env;
        if (Object.class == 0) {
            v289 = NativeSupport.raw(a1);
            // label LABEL_260:
            v141 = env;
            if ((NativeSupport.raw(a1, v289, Pl.class)) != 0) {
                // goto LABEL_262;
            }
            // label LABEL_410:
            Throw(v289);
            return;
            // goto LABEL_409;
        }
        v240 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_258;
        }
        v245 = Long.valueOf();
        v240[0] = v245;
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        v246 = Long.valueOf();
        v240[1] = v246;
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        // label LABEL_258:
        v289 = NativeSupport.exceptionOccurred();
        // goto LABEL_260;
        v250 = v248.method();
        v252 = env;
        if (NativeSupport.hasException()) {
            v253 = NativeSupport.raw(a1);
            // label LABEL_253:
            v85 = env;
            if (Pl.class == 0) {
                // goto LABEL_448;
            }
            if ((NativeSupport.raw(a1, v253, Pl.class)) == 0) {
                // goto LABEL_410;
            }
            // label LABEL_262:
            if (((int)(NativeSupport.raw(9126, v550))) != 0) {
                // label LABEL_124:
                v143 = new Object[3];
                v143[0] = v253;
                // label LABEL_128:
                v149 = Long.valueOf();
                v143[1] = v149;
                v150 = Long.valueOf();
                v143[2] = v150;
                v154 = InternalUtil.invokeSpread();
                if (v154 != 0) {
                    Throw(v154);
                    return;
                }
                // goto LABEL_136;
                return;
            }
            v292 = Object.lookup();
            return;
            v294 = new Class[3];
            v294[0] = MethodHandles.Lookup.class;
            v294[1] = String.class;
            v294[2] = MethodType.class;
            v300 = MethodType.methodType();
            return;
            v551 = v292.findStatic();
            return;
            v305 = new Class[3];
            v305[0] = Object.class;
            v305[1] = Long.TYPE;
            v305[2] = Long.TYPE;
            v314 = MethodType.methodType();
            v316 = new Object[3];
            v316[0] = v292;
            v316[1] = "\u00e5";
            v316[2] = v314;
            v550 = InternalUtil.invokeMethodHandle();
            v550 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v550);
            // label LABEL_167:
            v550 = sub_46EF4360ED20(a1, 9126, v190);
            // goto LABEL_124;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_252;
        }
        if (v24 == 0) {
            if (v250 == 0) {
                // goto LABEL_360;
            }
            if (((int)(NativeSupport.raw(9127, v550))) == 0) {
                v356 = Object.lookup();
                return;
                v358 = new Class[3];
                v358[0] = MethodHandles.Lookup.class;
                v358[1] = String.class;
                v358[2] = MethodType.class;
                v364 = MethodType.methodType();
                return;
                v551 = v356.findStatic();
                return;
                v369 = new Class[2];
                v369[0] = Long.TYPE;
                v369[1] = Long.TYPE;
                v377 = MethodType.methodType();
                v379 = new Object[3];
                v379[0] = v356;
                v379[1] = "\u00e5";
                v379[2] = v377;
                v550 = InternalUtil.invokeMethodHandle();
                v550 = InternalUtil.spreadOf();
                v385 = NewGlobalRef(v550);
                v550 = sub_46EF4360ED20(a1, 9127, v385);
            }
            v387 = new Object[2];
            v392 = Long.valueOf();
            v387[0] = v392;
            v393 = Long.valueOf();
            v387[1] = v393;
            v354 = InternalUtil.invokeSpread();
        }
        if (v354 == 0) {
            // goto LABEL_257;
        }
        v354.t();
        // label LABEL_360:
        if (((int)(NativeSupport.raw(9128, v550))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_412;
            }
            if (lookup == 0) {
                // goto LABEL_412;
            }
            v399 = Object.lookup();
            // goto LABEL_412;
            v401 = env;
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v402 = NativeSupport.raw(a1, 3, Class.class, 0);
            v401 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_405;
            }
            NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
            v401 = env;
            if (String.class == 0) {
                // goto LABEL_405;
            }
            NativeSupport.raw(a1, v402, 1, String.class);
            v401 = env;
            if (MethodType.class == 0) {
                // goto LABEL_405;
            }
            NativeSupport.raw(a1, v402, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_412;
            }
            v408 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            // goto LABEL_412;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_412;
            }
            v410 = env;
            if (self.findStatic == 0) {
                v447 = NativeSupport.raw(a1);
                // goto LABEL_413;
            }
            v544 = NativeSupport.raw(a1, "a");
            v551 = v399.findStatic();
            // label LABEL_412:
            v447 = NativeSupport.exceptionOccurred();
            // goto LABEL_413;
            v401 = env;
            if (Class.class == 0) {
                // goto LABEL_405;
            }
            v414 = NativeSupport.raw(a1, 2, Class.class, 0, v544, v408, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_412;
            }
            v418 = env;
            if (Long.TYPE == 0) {
                v447 = NativeSupport.raw(a1);
                // goto LABEL_413;
            }
            v420 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v414[0] = v420;
            v414[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_412;
            }
            v423 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v401 = env;
            if (Object.class == 0) {
                // label LABEL_405:
                v447 = NativeSupport.raw(a1);
                // goto LABEL_413;
            }
            v425 = NativeSupport.raw(a1, 3, Object.class, 0, v414);
            v425[0] = v399;
            v425[1] = "\u00e5";
            v425[2] = v423;
            if (InternalUtil.class == 0) {
                // goto LABEL_412;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_412;
            }
            v550 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_412;
            }
            v550 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_412;
            }
            v431 = NewGlobalRef(v550);
            v550 = sub_46EF4360ED20(a1, 9128, v431);
        }
        v433 = env;
        if (Object.class == 0) {
            v83 = NativeSupport.raw(a1);
            v141 = env;
            if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
                // goto LABEL_410;
            }
            // goto LABEL_415;
            // goto LABEL_409;
        }
        v434 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_412;
        }
        if (Long.class == 0) {
            // goto LABEL_412;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_412;
        }
        v439 = Long.valueOf();
        v434[0] = v439;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        v440 = Long.valueOf();
        v434[1] = v440;
        if (NativeSupport.hasException()) {
            // goto LABEL_412;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_412;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_412;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_412;
        }
        v444 = InternalUtil.invokeSpread();
        v446 = env;
        if (NativeSupport.hasException()) {
            v447 = NativeSupport.raw(a1);
            // label LABEL_413:
            v85 = env;
            if (Pl.class == 0) {
                // goto LABEL_448;
            }
            if ((NativeSupport.raw(a1, v447, Pl.class)) == 0) {
                // goto LABEL_410;
            }
            // label LABEL_415:
            if (((int)(NativeSupport.raw(9129, v550))) == 0) {
                v451 = Object.lookup();
                return;
                v453 = new Class[3];
                v453[0] = MethodHandles.Lookup.class;
                v453[1] = String.class;
                v453[2] = MethodType.class;
                v460 = MethodType.methodType();
                return;
                v552 = v451.findStatic();
                return;
                v464 = new Class[3];
                v464[0] = Object.class;
                v464[1] = Long.TYPE;
                v464[2] = Long.TYPE;
                v473 = MethodType.methodType();
                v475 = new Object[3];
                v475[0] = v451;
                v475[1] = "\u00e5";
                v475[2] = v473;
                v550 = InternalUtil.invokeMethodHandle();
                v550 = InternalUtil.spreadOf();
                v481 = NewGlobalRef(v550);
                v550 = sub_46EF4360ED20(a1, 9129, v481);
            }
            v147 = new Object[3];
            v147[0] = v447;
            // goto LABEL_128;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_412;
        }
        if (v24 == 0) {
            if (v444 == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(9130, v550))) == 0) {
                v486 = Object.lookup();
                return;
                v488 = new Class[3];
                v488[0] = MethodHandles.Lookup.class;
                v488[1] = String.class;
                v488[2] = MethodType.class;
                v495 = MethodType.methodType();
                return;
                v551 = v486.findStatic();
                return;
                v500 = new Class[2];
                v500[0] = Long.TYPE;
                v500[1] = Long.TYPE;
                v508 = MethodType.methodType();
                v510 = new Object[3];
                v510[0] = v486;
                v510[1] = "\u00e5";
                v510[2] = v508;
                v550 = InternalUtil.invokeMethodHandle();
                v550 = InternalUtil.spreadOf();
                v516 = NewGlobalRef(v550);
                v550 = sub_46EF4360ED20(a1, 9130, v516);
            }
            v518 = new Object[2];
            v523 = Long.valueOf();
            v518[0] = v523;
            v524 = Long.valueOf();
            v518[1] = v524;
            v528 = InternalUtil.invokeSpread();
        }
        if (v528 != 0) {
            v528.x();
            return;
        }
        // label LABEL_257:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41ca92f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41ca9300  ((JJ)I)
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
        if (vf.class == 0) {
            // goto LABEL_138;
        }
        if (vf.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vf.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= vf.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (vf.c[0] != 0) {
            // goto LABEL_7;
        }
        if (vf.class == 0) {
            // goto LABEL_138;
        }
        if (vf.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (vf.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= vf.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((vf.b[0] != 0) && ((vf.b[0] instanceof String) != 0)) {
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
                    v62 = ((-45) + ((v5 >> 35) & 0x7F)) + ((((-45) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = vf.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (vf.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = vf.b[0].toCharArray();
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
                        if (vf.class == 0) {
                            break;
                        }
                        if (vf.c == 0) {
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
                        if (vf.c == 0) {
                            // goto LABEL_135;
                        }
                        vf.c[(int)v6] = v50;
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

    // native EA: 0x46ef41caa1c0  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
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
            long v72;
            long v74;
            long v75;
            long v77;
            long v78;
            long v80;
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
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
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
            Object[] v276 = new Object[3];
            Object[] v278 = new Object[3];
            Object[] v280 = new Object[4];
            Object[] v282 = new Object[5];
            Object[] v285 = new Object[5];
            Object[] v288 = new Object[5];
            Object[] v291 = new Object[5];
            Object[] v294 = new Object[5];
            Object[] v296 = new Object[8];
            Object[] v299 = new Object[8];
            Object[] v302 = new Object[4];
            Object[] v303 = new Object[8];
            Object[] v305 = new Object[6];
            Object[] v306 = new Object[6];
            Object[] v307 = new Object[6];
            Object[] v308 = new Object[6];
            Object[] v309 = new Object[6];
            Object[] v310 = new Object[6];
            Object[] v311 = new Object[6];
            Object[] v312 = new Object[11];

        if (((int)(NativeSupport.raw(9131, v215))) != 0) {
            if (vf.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x3400030051000C);
            v215 = v35.intern();
            v37 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(env, 9131, v37);
            if (vf.b != 0) {
                // label LABEL_7:
                vf.b[0] = v215;
                vf.b[1] = Void.TYPE;
                if (((int)(NativeSupport.raw(9132, v214))) != 0) {
                    if (vf.c != 0) {
                        // label LABEL_17:
                        vf.c[1] = v214;
                        if (((int)(NativeSupport.raw(9133, v213))) != 0) {
                        } else {
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x7B001B0016004B);
                            v213 = v42.intern();
                            v44 = NewGlobalRef(v213);
                            v213 = sub_46EF4360ED20(env, 9133, v44);
                        }
                        vf.b[2] = v213;
                        if (((int)(NativeSupport.raw(9134, v212))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x310051006D0016);
                            v212 = v45.intern();
                            v47 = NewGlobalRef(v212);
                            v212 = sub_46EF4360ED20(env, 9134, v47);
                        }
                        vf.b[3] = v212;
                        if (((int)(NativeSupport.raw(9135, v211))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(&0x1B000800390030);
                            v211 = v48.intern();
                            v50 = NewGlobalRef(v211);
                            v211 = sub_46EF4360ED20(env, 9135, v50);
                        }
                        vf.b[4] = v211;
                        if (((int)(NativeSupport.raw(9136, v210))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x1D004A00650006);
                            v210 = v51.intern();
                            v53 = NewGlobalRef(v210);
                            v210 = sub_46EF4360ED20(env, 9136, v53);
                        }
                        vf.b[5] = v210;
                        if (((int)(NativeSupport.raw(9137, v209))) != 0) {
                        } else {
                            __rdtsc();
                            v54 = NativeSupport.newString(&0x1E0043000D0040);
                            v209 = v54.intern();
                            v56 = NewGlobalRef(v209);
                            v209 = sub_46EF4360ED20(env, 9137, v56);
                        }
                        vf.b[6] = v209;
                        if (((int)(NativeSupport.raw(9138, v208))) != 0) {
                        } else {
                            __rdtsc();
                            v57 = NativeSupport.newString(&0x59002C0023005A);
                            v208 = v57.intern();
                            v59 = NewGlobalRef(v208);
                            v208 = sub_46EF4360ED20(env, 9138, v59);
                        }
                        vf.b[7] = v208;
                        if (((int)(NativeSupport.raw(9139, v207))) != 0) {
                        } else {
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x750037006E0038);
                            v207 = v60.intern();
                            v62 = NewGlobalRef(v207);
                            v207 = sub_46EF4360ED20(env, 9139, v62);
                        }
                        vf.b[8] = v207;
                        if (((int)(NativeSupport.raw(9140, v206))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x72001500570072);
                            v206 = v63.intern();
                            v65 = NewGlobalRef(v206);
                            v206 = sub_46EF4360ED20(env, 9140, v65);
                        }
                        vf.b[9] = v206;
                        vf.b[10] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(9141, v205))) != 0) {
                            if (vf.c != 0) {
                                // goto LABEL_51;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v66 = NativeSupport.newString(stack);
                            v205 = v66.intern();
                            v68 = NewGlobalRef(v205);
                            v205 = sub_46EF4360ED20(env, 9141, v68);
                            if (vf.c != 0) {
                                // label LABEL_51:
                                vf.c[10] = v205;
                                if (((int)(NativeSupport.raw(9142, v204))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0xD0043003F0005);
                                    v204 = v69.intern();
                                    v71 = NewGlobalRef(v204);
                                    v204 = sub_46EF4360ED20(env, 9142, v71);
                                }
                                vf.b[11] = v204;
                                if (((int)(NativeSupport.raw(9143, v203))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v203 = v72.intern();
                                    v74 = NewGlobalRef(v203);
                                    v203 = sub_46EF4360ED20(env, 9143, v74);
                                }
                                vf.b[12] = v203;
                                if (((int)(NativeSupport.raw(9144, v202))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x1E002300740010);
                                    v202 = v75.intern();
                                    v77 = NewGlobalRef(v202);
                                    v202 = sub_46EF4360ED20(env, 9144, v77);
                                }
                                vf.b[13] = v202;
                                if (((int)(NativeSupport.raw(9145, v201))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x160011002C000E);
                                    v201 = v78.intern();
                                    v80 = NewGlobalRef(v201);
                                    v201 = sub_46EF4360ED20(env, 9145, v80);
                                }
                                vf.b[14] = v201;
                                if (((int)(NativeSupport.raw(9146, v200))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x73007A001B001E);
                                    v200 = v81.intern();
                                    v83 = NewGlobalRef(v200);
                                    v200 = sub_46EF4360ED20(env, 9146, v83);
                                }
                                vf.b[15] = v200;
                                if (((int)(NativeSupport.raw(9147, v199))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x77006E004A006D);
                                    v199 = v85.intern();
                                    v87 = NewGlobalRef(v199);
                                    v199 = sub_46EF4360ED20(env, 9147, v87);
                                }
                                vf.b[16] = v199;
                                if (((int)(NativeSupport.raw(9148, v198))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x77005D0043006A);
                                    v198 = v89.intern();
                                    v91 = NewGlobalRef(v198);
                                    v198 = sub_46EF4360ED20(env, 9148, v91);
                                }
                                vf.b[17] = v198;
                                if (((int)(NativeSupport.raw(9149, v197))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x60005C00690072);
                                    v197 = v93.intern();
                                    v95 = NewGlobalRef(v197);
                                    v197 = sub_46EF4360ED20(env, 9149, v95);
                                }
                                vf.b[18] = v197;
                                if (((int)(NativeSupport.raw(9150, v196))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&0x2A000B00670011);
                                    v196 = v97.intern();
                                    v99 = NewGlobalRef(v196);
                                    v196 = sub_46EF4360ED20(env, 9150, v99);
                                }
                                vf.b[19] = v196;
                                if (((int)(NativeSupport.raw(9151, v195))) != 0) {
                                } else {
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x21007D00560005);
                                    v195 = v101.intern();
                                    v103 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 9151, v103);
                                }
                                vf.b[20] = v195;
                                if (((int)(NativeSupport.raw(9152, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    v105 = NativeSupport.newString(&0x2B0078003B0072);
                                    v194 = v105.intern();
                                    v107 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 9152, v107);
                                }
                                vf.b[21] = v194;
                                if (((int)(NativeSupport.raw(9153, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v109 = NativeSupport.newString(stack);
                                    v193 = v109.intern();
                                    v111 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 9153, v111);
                                }
                                vf.b[22] = v193;
                                if (((int)(NativeSupport.raw(9154, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v113 = NativeSupport.newString(stack);
                                    v192 = v113.intern();
                                    v115 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 9154, v115);
                                }
                                vf.b[23] = v192;
                                if (((int)(NativeSupport.raw(9156, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v117 = NativeSupport.newString(stack);
                                    v191 = v117.intern();
                                    v119 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 9156, v119);
                                }
                                vf.b[24] = v191;
                                if (((int)(NativeSupport.raw(9157, v190))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v121 = NativeSupport.newString(stack);
                                    v190 = v121.intern();
                                    v123 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 9157, v123);
                                }
                                vf.b[25] = v190;
                                if (((int)(NativeSupport.raw(9159, v189))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v125 = NativeSupport.newString(stack);
                                    v189 = v125.intern();
                                    v127 = NewGlobalRef(v189);
                                    v189 = sub_46EF4360ED20(env, 9159, v127);
                                }
                                vf.b[26] = v189;
                                if (((int)(NativeSupport.raw(9160, v188))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v129 = NativeSupport.newString(stack);
                                    v188 = v129.intern();
                                    v131 = NewGlobalRef(v188);
                                    v188 = sub_46EF4360ED20(env, 9160, v131);
                                }
                                vf.b[27] = v188;
                                if (((int)(NativeSupport.raw(9161, v187))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v133 = NativeSupport.newString(stack);
                                    v187 = v133.intern();
                                    v135 = NewGlobalRef(v187);
                                    v187 = sub_46EF4360ED20(env, 9161, v135);
                                }
                                vf.b[28] = v187;
                                if (((int)(NativeSupport.raw(9162, v186))) != 0) {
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
                                    v137 = NativeSupport.newString(stack);
                                    v186 = v137.intern();
                                    v139 = NewGlobalRef(v186);
                                    v186 = sub_46EF4360ED20(env, 9162, v139);
                                }
                                vf.b[29] = v186;
                                if (((int)(NativeSupport.raw(9163, v185))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v141 = NativeSupport.newString(stack);
                                    v185 = v141.intern();
                                    v143 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 9163, v143);
                                }
                                vf.b[30] = v185;
                                if (((int)(NativeSupport.raw(9164, v184))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v145 = NativeSupport.newString(stack);
                                    v184 = v145.intern();
                                    v147 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 9164, v147);
                                }
                                vf.b[31] = v184;
                                if (((int)(NativeSupport.raw(9165, v183))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v149 = NativeSupport.newString(stack);
                                    v183 = v149.intern();
                                    v151 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 9165, v151);
                                }
                                vf.b[32] = v183;
                                if (((int)(NativeSupport.raw(9166, v182))) != 0) {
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
                                    v153 = NativeSupport.newString(stack);
                                    v182 = v153.intern();
                                    v155 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 9166, v155);
                                }
                                vf.b[33] = v182;
                                if (((int)(NativeSupport.raw(9167, v181))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    v181 = v157.intern();
                                    v159 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 9167, v159);
                                }
                                vf.b[34] = v181;
                                if (((int)(NativeSupport.raw(9168, v180))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    v180 = v161.intern();
                                    v163 = NewGlobalRef(v180);
                                    v180 = sub_46EF4360ED20(env, 9168, v163);
                                }
                                vf.b[35] = v180;
                                if (((int)(NativeSupport.raw(9169, v179))) != 0) {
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
                                    v165 = NativeSupport.newString(stack);
                                    v179 = v165.intern();
                                    v167 = NewGlobalRef(v179);
                                    v179 = sub_46EF4360ED20(env, 9169, v167);
                                }
                                vf.b[36] = v179;
                                if (((int)(NativeSupport.raw(9171, v178))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v169 = NativeSupport.newString(stack);
                                    v178 = v169.intern();
                                    v171 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 9171, v171);
                                }
                                vf.b[37] = v178;
                                if (((int)(NativeSupport.raw(9172, v177))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v173 = NativeSupport.newString(stack);
                                    v177 = v173.intern();
                                    v175 = NewGlobalRef(v177);
                                    v177 = sub_46EF4360ED20(env, 9172, v175);
                                }
                                vf.b[38] = v177;
                                return;
                            }
                        }
                        // label LABEL_115:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v214 = v39.intern();
                    v41 = NewGlobalRef(v214);
                    v214 = sub_46EF4360ED20(env, 9132, v41);
                    if (vf.c != 0) {
                        // goto LABEL_17;
                    }
                }
                // goto LABEL_115;
            }
        }
        // goto LABEL_115;
    }

    // native EA: 0x46ef41cade80  ((JJ)Ljava/lang/Class;)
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

        v53 = vf.a(arg0);
        v54 = v53;
        if (vf.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= vf.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((vf.b[0] == 0) || (v15 = vf.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((vf.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (vf.class == 0) {
            // goto LABEL_41;
        }
        if (vf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (vf.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, vf.class, vf.c);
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
        if (vf.class == 0) {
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
        if (vf.class == 0) {
            // goto LABEL_41;
        }
        if (vf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, vf.class, vf.b);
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

    // native EA: 0x46ef41cae660  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41caeae0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (vf.class == 0) {
            // goto LABEL_4;
        }
        if (vf.a == 0) {
            // goto LABEL_4;
        }
        v30 = vf.a(arg0);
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
                if (vf.class == 0) {
                    // goto LABEL_4;
                }
                if (vf.b == 0) {
                    // goto LABEL_4;
                }
                v30 = vf.b(v30);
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

    // native EA: 0x46ef41caeec0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (vf.class == 0) {
            // goto LABEL_4;
        }
        if (vf.a == 0) {
            // goto LABEL_4;
        }
        v150 = vf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vf.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (vf.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= vf.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (vf.b[0] != 0) {
            v16 = vf.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (vf.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (vf.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < vf.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (vf.c[0] != 0) {
                        v150 = vf.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (vf.c[0] != 0) {
                            v150 = vf.c[0].substring(v151);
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
                            if (vf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vf.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = vf.b(v150);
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
                            if (vf.c[0] != 0) {
                                v150 = vf.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (vf.c[0] != 0) {
                                    v150 = vf.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (vf.c[0] != 0) {
                                        v150 = vf.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = vf.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (vf.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = vf.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (vf.b == 0) {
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
                                                if (vf.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                vf.b[(int)v151] = v124;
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
                                                        if (vf.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (vf.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = vf.b(v150);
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
                                            if (vf.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vf.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(9155, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 9155, v94);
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
                                                if (((int)(NativeSupport.raw(9158, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 9158, v148);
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
                                            if (vf.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = vf.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = vf.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (vf.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (vf.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = vf.b(&0x59F4336AFEC08);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = vf.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (vf.class == 0) {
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
        v108 = vf.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (vf.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = vf.b[0].getKey();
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

    // native EA: 0x46ef41cb0ed0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41cb1650  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (vf.class == 0) {
            // goto LABEL_4;
        }
        if (vf.a == 0) {
            // goto LABEL_4;
        }
        v37 = vf.a(arg0);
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
                if (vf.class == 0) {
                    // goto LABEL_4;
                }
                if (vf.b == 0) {
                    // goto LABEL_4;
                }
                v37 = vf.b(v37);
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

    // native EA: 0x46ef41cb1ab0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (vf.class == 0) {
            // goto LABEL_4;
        }
        if (vf.a == 0) {
            // goto LABEL_4;
        }
        v315 = vf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (vf.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (vf.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= vf.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((vf.b[0] == 0) || (v16 = vf.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = vf.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (vf.b[0] != 0) {
                v315 = vf.b[0].getKey();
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
        if (vf.class == 0) {
            // goto LABEL_4;
        }
        if (vf.b == 0) {
            // goto LABEL_4;
        }
        v315 = vf.b(v315);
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
                if (vf.class == 0) {
                    // goto LABEL_4;
                }
                if (vf.b == 0) {
                    // goto LABEL_4;
                }
                v315 = vf.b(v315);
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
        if (vf.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (vf.a == 0) {
                // goto LABEL_4;
            }
            v315 = vf.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(9170, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 9170, v105);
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
                v315 = vf.b(&0x59F4336AFEC08);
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
                            if (vf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (vf.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = vf.b(v315);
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
                        if (vf.b == 0) {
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
                        if (vf.b == 0) {
                            // goto LABEL_289;
                        }
                        vf.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(9173, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 9173, v172);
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
                        if (((int)(NativeSupport.raw(9174, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 9174, v197);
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
                        if (vf.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vf.b[0].getName();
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
                        if (vf.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = vf.b[0].getName();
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
                                if (((int)(NativeSupport.raw(9175, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 9175, v223);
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
                        if (vf.class == 0) {
                            // goto LABEL_4;
                        }
                        if (vf.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = vf.b(&0x59F4336AFEC08);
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
            if (vf.class == 0) {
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

    // native EA: 0x46ef41cb4fd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 234)) > 0x11) || (, !(_bittest(&135169, (int)(v139 + 22))))) {
            if (((int)v139) != 82) {
                if (vf.class == 0) {
                    // goto LABEL_19;
                }
                if (vf.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (vf.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, vf.class, vf.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (vf.b == 0) {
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
                v139 = NativeSupport.raw(a1, vf.class, vf.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (vf.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, vf.class, vf.a, arg4);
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
                                    if (v139 == 229) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 206) {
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
        if (vf.class == 0) {
            // goto LABEL_19;
        }
        if (vf.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, vf.class, vf.c, arg4);
        v20 = env;
        if (vf.b == 0) {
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
        v139 = NativeSupport.raw(a1, vf.class, vf.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (vf.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, vf.class, vf.a, arg4);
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
                            case 82:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 246:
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
        if (((int)(NativeSupport.raw(9180, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 9180, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(9181, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 9181, v111);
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
        if (((int)(NativeSupport.raw(9183, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 9183, v114);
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

    // native EA: 0x46ef41cb6e10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = vf.a(arg0);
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

    // native EA: 0x46ef41cb7490  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (vf.class == 0) {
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
        if (vf.class == 0) {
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
        if (((int)(NativeSupport.raw(9176, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 9176, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(9177, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 9177, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(9178, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 9178, v79);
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
            super.<init>(v86, vf.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41cb8640  (()V)
    // lift confidence: high
    private static void _9c058efec2b567e1705bfcaddce987fa() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            vf.a = odd.vE(v5.lookupClass());
            vf.b = new Object[(int)39];
            vf.c = new String[(int)39];
            vf.a();
        }
    }

}
