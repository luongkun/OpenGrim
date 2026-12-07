package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/gt
public class gt {

    private Map F; // Ljava/util/Map;
    private ClassValue p; // Ljava/lang/ClassValue;
    private static boolean x; // Z
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public gt() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef393ae2f0  (()V)
    // lift confidence: low
    public void R() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v28;
            long v29;
            long v30;
            long v38;
            long v43;
            long v44;
            long v49;
            long v54;
            long v55;
            long v60;
            long v62;
            long v65;
            long v71;
            long v74;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v95;
            long v98;
            long v100;
            long v107;
            long v115;
            long v124;
            long v126;
            long v132;
            long v134;
            long v136;
            long v137;
            long v139;
            long v141;
            long v146;
            long v147;
            long v151;
            long v154;
            long v156;
            long v163;
            long v168;
            long v177;
            long v179;
            long v185;
            long v187;
            long v189;
            long v196;
            long v204;
            long v212;
            long v214;
            long v218;
            long v225;
            long v226;
            long v227;

        v8 = gt.a ^ 0x6859C297670F;
        if (((int)(NativeSupport.raw(49713, v225))) == 0) {
            v60 = Object.lookup();
            return;
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, MethodHandles.Lookup.class);
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v71 = MethodType.methodType();
            v226 = v60.findStatic();
            return;
            v74 = new Class[2];
            v80 = GetStaticObjectField(Long.class);
            v74[0] = v80;
            v74[1] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v60;
            v85[1] = "\u00a5";
            v85[2] = v83;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 49713, v91);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        return;
        v28 = Long.valueOf(gt.a ^ 0x60027BD66512);
        // [invalid target] gt.a ^ 0x60027BD66512[0] = /*value unresolved*/ null;
        v29 = gE.W(self);
        v30 = gE.W(self);
        if ((gE.W(self)) == 0) {
            // goto LABEL_137;
        }
        v30[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_137;
        }
        self.R(gE.W(self));
        v227 = fR.B();
        if (v20 == 0) {
            return;
        }
        v227 = v227;
        if (v227 == 0) {
            v93 = env;
            v95 = NativeSupport.raw(a1, IllegalStateException.class);
            if (v95 == 0) {
                v134 = NativeSupport.exceptionOccurred();
                if ((v134 instanceof IllegalStateException) == 0) {
                    Throw(v134);
                    return;
                }
                // goto LABEL_125;
            }
            if (v95 != 0) {
                super.<init>(0);
                Throw(v134);
            } else {
                v136 = env;
                if (NullPointerException.class == 0) {
                    v137 = NativeSupport.raw(a1);
                    // label LABEL_122:
                    v139 = env;
                    if (IllegalStateException.class != 0) {
                        if ((NativeSupport.raw(a1, v137)) != 0) {
                            // label LABEL_125:
                            if (((int)(NativeSupport.raw(49719, v225))) == 0) {
                                v154 = Object.lookup();
                                return;
                                v156 = new Class[3];
                                v156[0] = MethodHandles.Lookup.class;
                                v156[1] = String.class;
                                v156[2] = MethodType.class;
                                v163 = MethodType.methodType();
                                return;
                                v154.findStatic();
                                return;
                                v168 = new Class[3];
                                v168[0] = Object.class;
                                v168[1] = Long.TYPE;
                                v168[2] = Long.TYPE;
                                v177 = MethodType.methodType();
                                v179 = new Object[3];
                                v179[0] = v154;
                                v179[1] = "\u00a5";
                                v179[2] = v177;
                                v225 = InternalUtil.invokeMethodHandle();
                                v225 = InternalUtil.spreadOf();
                                v185 = NewGlobalRef(v225);
                                v225 = sub_46EF4360ED20(a1, 49719, v185);
                            }
                            v141 = new Object[3];
                            v141[0] = v137;
                            v146 = Long.valueOf();
                            v141[1] = v146;
                            v147 = Long.valueOf();
                            v141[2] = v147;
                            v151 = InternalUtil.invokeSpread();
                            if (v151 != 0) {
                                Throw();
                                return;
                            }
                            // label LABEL_137:
                            return;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v137);
                    return;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v137 = NativeSupport.exceptionOccurred();
            // goto LABEL_122;
        }
        if (((int)(NativeSupport.raw(49721, v225))) == 0) {
            v98 = Object.lookup();
            return;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return;
            v98.findStatic();
            v115 = new Class[3];
            v115[0] = Object.class;
            v115[1] = Long.TYPE;
            v115[2] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v98;
            v126[1] = "\u00a5";
            v126[2] = v124;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 49721, v132);
        }
        v38 = new Object[3];
        v38[0] = self;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(49722, v225))) == 0) {
            v187 = Object.lookup();
            return;
            v189 = new Class[3];
            v189[0] = MethodHandles.Lookup.class;
            v189[1] = String.class;
            v189[2] = MethodType.class;
            v196 = MethodType.methodType();
            return;
            v226 = v187.findStatic();
            v204 = new Class[2];
            v204[0] = Long.TYPE;
            v204[1] = Long.TYPE;
            v212 = MethodType.methodType();
            v214 = new Object[3];
            v214[0] = v187;
            v214[1] = "\u00a5";
            v214[2] = v212;
            v225 = InternalUtil.invokeMethodHandle();
            v225 = InternalUtil.spreadOf();
            v218 = NewGlobalRef(v225);
            v225 = sub_46EF4360ED20(a1, 49722, v218);
        }
        v49 = new Object[2];
        v54 = Long.valueOf();
        v49[0] = v54;
        v55 = Long.valueOf();
        v49[1] = v55;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef393b0d10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void R(Object[] arg0) {
            byte v11;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v37;
            long v38;
            long v40;
            long v43;
            long v46;
            long v51;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v78;
            long v81;
            long v88;
            long v95;
            int v98;
            int v103;
            int v105;
            long v116;
            int v126;
            int v127;
            int v132;
            int v139;
            long v155;
            long v156;
            long v158;
            long v161;
            long v163;
            long v169;
            long v171;
            long v175;
            long v181;
            long v184;
            long v186;
            long v192;
            long v194;
            long v200;
            long v201;
            long v205;
            long v208;
            Object[] v209 = new Object[4];
            long v224;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;

        v231.m512i_i64[0] = arg0;
        v231.m512i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_72;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_73;
        }
        v231.m512i_i64[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_75;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_36:
            // goto LABEL_73;
        }
        if (Long.class == 0) {
            // goto LABEL_75;
        }
        if (self.longValue == 0) {
            // goto LABEL_75;
        }
        if (v231.m512i_i64[0] == 0) {
            // goto LABEL_72;
        }
        v231.m512i_i64[0] = v231.m512i_i64[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        v231.m512i_i64[0] = arg0;
        v231.m512i_i32[2] = 0;
        if (arg0 == 0) {
            // label LABEL_72:
            // label LABEL_73:
            // goto LABEL_75;
        }
        if (v231.m512i_i32[2] >= arg0.length) {
            // goto LABEL_3;
        }
        v231.m512i_i64[0] = arg0[length];
        if (Runnable[].class == 0) {
            // goto LABEL_75;
        }
        if ((v231.m512i_i64[0] instanceof Runnable[]) == 0) {
            // goto LABEL_36;
        }
        if (gt.class == 0) {
            // goto LABEL_75;
        }
        if (gt.a == 0) {
            // goto LABEL_75;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        v20 = gt.a ^ v231.m512i_i64[0];
        v231.m512i_i64[0] = v20;
        if (((int)(NativeSupport.raw(49715, v228))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_75;
            }
            if (lookup == 0) {
                // goto LABEL_75;
            }
            v229 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            // goto LABEL_75;
            if (Class.class == 0) {
                // goto LABEL_75;
            }
            v43 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_75;
            }
            v46 = env;
            NativeSupport.raw(a1, v43, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_75;
            }
            v43[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_75;
            }
            v43[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_75;
            }
            v51 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_75;
            }
            if (self.findStatic == 0) {
                // goto LABEL_75;
            }
            v229 = v229.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            // goto LABEL_75;
            if (Class.class == 0) {
                // goto LABEL_75;
            }
            v55 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_75;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_75;
            }
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_75;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (Object.class == 0) {
                // goto LABEL_75;
            }
            v66 = new Object[3];
            v66[0] = v229;
            v66[1] = "\u00a5";
            v66[2] = v64;
            if (InternalUtil.class == 0) {
                // goto LABEL_75;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_75;
            }
            v228 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_75;
            }
            v228 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            v72 = NewGlobalRef(v228);
            v228 = sub_46EF4360ED20(a1, 49715, v72);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if ((Object.class == 0) || (, , Object.class == 0)) {
            v74 = env;
            if (ReflectiveOperationException.class != 0) {
                if ((NativeSupport.raw(a1, v38, ReflectiveOperationException.class)) != 0) {
                    // goto LABEL_66;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v81 = env;
            // label LABEL_80:
            NativeSupport.raw(a1, v38);
            // goto LABEL_75;
        }
        if (lookup == 0) {
            // goto LABEL_31;
        }
        v230 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (Runnable.class == 0) {
            // goto LABEL_31;
        }
        v231.m512i_i64[0] = Runnable.class;
        if (gt.class == 0) {
            // goto LABEL_31;
        }
        if (gt.class == 0) {
            // goto LABEL_31;
        }
        v88 = env;
        if (gt.b == 0) {
            // goto LABEL_217;
        }
        v231.m512i_i64[1] = NativeSupport.raw(a1, gt.class, gt.b);
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (Void.class == 0) {
            // goto LABEL_31;
        }
        if (Void.class == 0) {
            // goto LABEL_31;
        }
        v88 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_217;
        }
        v231.m512i_i64[2] = NativeSupport.raw(a1, Void.class, Void.TYPE);
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (MethodType.class == 0) {
            // goto LABEL_31;
        }
        if (MethodType.class == 0) {
            // goto LABEL_31;
        }
        v95 = env;
        v231.m512i_i64[2] = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v231.m512i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v231.m512i_i64[1] = v231.m512i_i64[2];
        *(v231.m512i_u64[1]) = *v231.m512i_i8;
        v231.m512i_i64[0] = v231.m512i_i64[1];
        v231.m512i_i64[4] = v231.m512i_i64[2];
        *(v231.m512i_u64[2]) = *v231.m512i_i8;
        *v231.m512i_i8 = *(v231.m512i_u64[3]);
        v231.m512i_i64[5] = v231.m512i_i64[4];
        if (self.parameterArray == 0) {
            // goto LABEL_31;
        }
        if (v231.m512i_i64[5] == 0) {
            // goto LABEL_214;
        }
        v231.m512i_i64[5] = v231.m512i_i64[5].parameterArray();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v231.m512i_i64[6] = v231.m512i_i64[5];
        if (v231.m512i_i64[5] == 0) {
            // goto LABEL_214;
        }
        v98 = jni_558(a1);
        v231.m512i_i32[14] = 2;
        v231.m512i_i32[12] = v98 + 2;
        if (Arrays.class == 0) {
            // goto LABEL_31;
        }
        if (Arrays.class == 0) {
            // goto LABEL_31;
        }
        v95 = env;
        if (Arrays.copyOf == 0) {
            // goto LABEL_213;
        }
        v231.m512i_i64[5] = NativeSupport.raw(a1, Arrays.class, Arrays.copyOf, v231.m512i_u64[5]);
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (Class[].class == 0) {
            // goto LABEL_31;
        }
        if ((v231.m512i_i64[5] instanceof Class[]) == 0) {
            // goto LABEL_215;
        }
        v231.m512i_i64[6] = v231.m512i_i64[5];
        v231.m512i_i64[7] = v231.m512i_i64[5];
        v103 = jni_558(a1);
        v232 = 2;
        v231.m512i_i32[14] = v103 - 2;
        v88 = env;
        if (Void.class == 0) {
            // goto LABEL_217;
        }
        v232 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v231.m512i_i64[6][v231.m512i_u32[14]] = v232;
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        *(v231.m512i_u64[5]) = *(v231.m512i_u64[4]);
        v231.m512i_i64[4] = v231.m512i_i64[6];
        *(v231.m512i_u64[6]) = *(v231.m512i_u64[5]);
        v231.m512i_i64[5] = v231.m512i_i64[7];
        v105 = jni_558(a1);
        v232 = 1;
        v231.m512i_i32[14] = v105 - 1;
        v231.m512i_i64[6] = v231.m512i_i64[7];
        v231.m512i_i64[7] = v231.m512i_i64[6];
        if (MethodType.class == 0) {
            // goto LABEL_31;
        }
        if (self.returnType == 0) {
            // goto LABEL_31;
        }
        if (v231.m512i_i64[7] == 0) {
            // label LABEL_214:
            // label LABEL_215:
            v88 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_31;
            // label LABEL_217:
            v37 = NativeSupport.raw(a1);
            // goto LABEL_32;
        }
        v231.m512i_i64[7] = v231.m512i_i64[7].returnType();
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v231.m512i_i64[5][v231.m512i_u32[12]] = v231.m512i_i64[7];
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        if (jzz.class == 0) {
            // goto LABEL_31;
        }
        if (jzz.class == 0) {
            // goto LABEL_31;
        }
        v95 = env;
        v231.m512i_i64[2] = NativeSupport.raw(a1, jzz.class, jzz.b, v231.m512i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_31;
        }
        v231.m512i_i64[1] = v231.m512i_i64[2];
        v231.m512i_i64[2] = v231.m512i_i64[1];
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_31;
        }
        if (self.findVirtual == 0) {
            // goto LABEL_31;
        }
        if (v230 == 0) {
            // goto LABEL_214;
        }
        v230 = v230.findVirtual(v231);
        if (v231.m512i_i64[0] != 0) {
            v230 = v231.m512i_i64[0].length;
            if (((int)v230) < 0) {
                sub_46EF43746ED0(stack, (int)v230);
                if (v209[3] >= 0x10) {
                }
                NativeSupport.raw(stack);
            } else {
                v116 = new MethodHandle[(int)v230];
                if (v116 != 0) {
                    v230 = 0;
                    v231.m512i_i64[0] = v231.m512i_i64[0];
                    while (1) {
                        v229 = 0;
                        v231.m512i_i32[0] = v231.m512i_i64[0].length;
                        if (((int)v230) >= v231.m512i_i32[0]) {
                            if (fR.class == 0) {
                                // goto LABEL_31;
                            }
                            if (fR.class == 0) {
                                // goto LABEL_31;
                            }
                            v95 = env;
                            if (fR.T == 0) {
                                // goto LABEL_213;
                            }
                            NativeSupport.raw(a1, fR.class, fR.T, v116);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_31;
                            }
                            // goto LABEL_75;
                        }
                        v231.m512i_i32[0] = v229;
                        v231.m512i_i64[1] = v230;
                        v231.m512i_i64[2] = v231.m512i_i64[0];
                        v231.m512i_i32[6] = v229;
                        v127 = v231.m512i_i64[0].length;
                        if ((v231.m512i_i32[6] >= v127) || (v231.m512i_i32[6] < 0)) {
                            break;
                        }
                        v231.m512i_i64[2] = v231.m512i_i64[0][0];
                        if (MethodHandle.class == 0) {
                            // goto LABEL_166;
                        }
                        if (self.bindTo == 0) {
                            // goto LABEL_166;
                        }
                        if (v231.m512i_i64[1] == 0) {
                            // goto LABEL_153;
                        }
                        v231.m512i_i64[1] = v231.m512i_i64[1].bindTo(v231.m512i_u64[2]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_166;
                        }
                        if (v116 == 0) {
                            // label LABEL_153:
                            // goto LABEL_164;
                        }
                        v116[v231.m512i_u32[0]] = v231.m512i_i64[1];
                        if (NativeSupport.hasException()) {
                            // goto LABEL_166;
                        }
                        v231.m512i_i64[0] = 0;
                        if (v20 < 0) {
                            if (v32 != 0) {
                            } else {
                                do {
                                    v230 = (int)(((int)(v20 >>> 32)) >>> 32);
                                    v231.m512i_i64[0] = 1;
                                    v230 = -1;
                                    if (0 >= 0xFF) {
                                    } else {
                                        ++v126;
                                    }
                                    v231.m512i_i64[0] = 0;
                                } while (0 == 0);
                            }
                        } else {
                            if (0 == 0) {
                                // goto LABEL_75;
                            }
                            v132 = v229 + 1;
                        }
                        v139 = 0 + 1;
                        if (v139 >= 0x100) {
                        }
                        v230 = v132;
                        v231.m512i_i64[0] = v231.m512i_i64[0];
                        if (v231.m512i_i64[0] == 0) {
                            // goto LABEL_214;
                        }
                    }
                    // label LABEL_164:
                    v155 = env;
                    if (ArrayIndexOutOfBoundsException.class != 0) {
                        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
                        // label LABEL_166:
                        v156 = NativeSupport.exceptionOccurred();
                    } else {
                        v156 = NativeSupport.raw(a1);
                    }
                    v158 = env;
                    if (ReflectiveOperationException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_82;
                    }
                    if ((NativeSupport.raw(a1, v156, ReflectiveOperationException.class)) == 0) {
                        if ((v156 instanceof ReflectiveOperationException) != 0) {
                            // goto LABEL_66;
                        }
                        // goto LABEL_82;
                    }
                    v231.m512i_i64[0] = 0x651A5A07F40482DB;
                    v231.m512i_i64[1] = v20;
                    if (((int)(NativeSupport.raw(49734, v228))) != 0) {
                        // label LABEL_200:
                        v95 = env;
                        if (Object.class == 0) {
                            // goto LABEL_213;
                        }
                        v194 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v194[0] = v156;
                        v200 = Long.valueOf();
                        v194[1] = v200;
                        v201 = Long.valueOf();
                        v194[2] = v201;
                        v205 = InternalUtil.invokeSpread();
                        if (v205 == 0) {
                            // goto LABEL_214;
                        }
                        Throw();
                        // goto LABEL_31;
                    }
                    v161 = Object.lookup();
                    v95 = env;
                    if (Class.class == 0) {
                        // goto LABEL_213;
                    }
                    v163 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v95 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
                    v95 = env;
                    if (String.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v163, 1, String.class);
                    v95 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v163, 2, MethodType.class);
                    v169 = MethodType.methodType();
                    v171 = env;
                    if (self.findStatic == 0) {
                        v37 = NativeSupport.raw(a1);
                        // goto LABEL_32;
                    }
                    v208 = NativeSupport.raw(a1, "a");
                    v224 = v161.findStatic();
                    v95 = env;
                    if (Class.class == 0) {
                        // goto LABEL_213;
                    }
                    v175 = NativeSupport.raw(a1, 3, Class.class, 0, v208, v169);
                    v95 = env;
                    if (Object.class == 0) {
                        // goto LABEL_213;
                    }
                    NativeSupport.raw(a1, v175, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_31;
                    }
                    v88 = env;
                    v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v175[1] = v181;
                    v175[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_31;
                    }
                    v184 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_31;
                    }
                    v95 = env;
                    if (Object.class == 0) {
                        // goto LABEL_213;
                    }
                    v186 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
                    v186[0] = v161;
                    v186[1] = "\u00a5";
                    v186[2] = v184;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_31;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_31;
                    }
                    v228 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_31;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_31;
                    }
                    v228 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_31;
                    }
                    v192 = NewGlobalRef(v228);
                    v228 = sub_46EF4360ED20(a1, 49734, v192);
                    // goto LABEL_200;
                    // goto LABEL_217;
                }
            }
            // goto LABEL_31;
        }
        // goto LABEL_214;
        // label LABEL_31:
        v37 = NativeSupport.exceptionOccurred();
        // label LABEL_32:
        v40 = env;
        if (ReflectiveOperationException.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_82:
            Throw(v37);
            // goto LABEL_75;
        }
        if ((NativeSupport.raw(a1, v37, ReflectiveOperationException.class)) == 0) {
            // goto LABEL_82;
        }
        // label LABEL_66:
        if (IllegalStateException.class == 0) {
            // goto LABEL_75;
        }
        v78 = new IllegalStateException();
        if (v78 == 0) {
            // goto LABEL_75;
        }
        v231.m512i_i64[0] = v78;
        v231.m512i_i64[1] = v37;
        if (self. >= init>) {
            // goto LABEL_75;
        }
        if (v231.m512i_i64[0] != 0) {
            super.<init>(v231.m512i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_75;
            }
            v81 = env;
            // goto LABEL_80;
        }
        // goto LABEL_72;
        // label LABEL_213:
        v37 = NativeSupport.raw(a1);
        // goto LABEL_32;
        // label LABEL_75:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    public void S(Yh arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef393b3320  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean W(Object[] arg0) {
            byte v14;
            long v21;
            long v26;
            long v27;
            long v31;
            long v35;
            long v36;
            long v38;
            long v41;
            long v44;
            long v49;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v82;
            long v86;
            long v87;
            long v91;
            long v93;
            long v100;
            long v105;
            long v108;
            long v116;
            long v118;
            long v124;
            long v130;
            int v132;
            long v134;
            long v135;
            long v141;
            long v142;
            long v146;
            long v148;
            long v149;
            long v152;
            long v154;
            long v161;
            long v163;
            long v167;
            long v171;
            long v174;
            long v177;
            long v179;
            long v185;
            long v187;
            long v190;
            long v191;
            long v197;
            long v198;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v217;
            long v219;
            long v223;
            long v228;
            long v229;
            long v233;
            long v235;
            long v241;
            byte v242;
            long v244;
            long v250;
            long v251;
            long v257;
            long v259;
            long v266;
            long v274;
            long v279;
            long v282;
            long v284;
            long v290;
            long v293;
            long v295;
            long v302;
            long v307;
            long v310;
            long v318;
            long v320;
            long v331;
            long v332;
            long v338;
            long v339;

        if (arg0 == 0) {
            // goto LABEL_130;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_131;
        }
        if ((arg0[1] instanceof fS) == 0) {
            // goto LABEL_34;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof LD) == 0) {
            // label LABEL_34:
            // label LABEL_35:
            // goto LABEL_131;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v14 = arg0[2] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_35;
        }
        if (arg0[2] == 0) {
            // goto LABEL_130;
        }
        arg0[2].longValue();
        if (((int)(NativeSupport.raw(49725, v338))) == 0) {
            v339 = Object.lookup();
            return false;
            v41 = new Class[3];
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v49 = MethodType.methodType();
            v339 = v339.findStatic();
            return false;
            v53 = new Class[2];
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            v62 = MethodType.methodType();
            v64 = new Object[3];
            v64[0] = v339;
            v64[1] = "\u00a5";
            v64[2] = v62;
            v338 = InternalUtil.invokeMethodHandle();
            v338 = InternalUtil.spreadOf();
            v70 = NewGlobalRef(v338);
            v338 = sub_46EF4360ED20(a1, 49725, v70);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v35 = env;
        // goto LABEL_64;
        if ((NativeSupport.raw(a1, arg0[0], v36)) == 0) {
            return false;
        }
        v130 = Bm.C();
        if (v130 != 0) {
            v132 = v130.mW();
            return false;
            if (((int)(NativeSupport.raw(49733, v338))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_138;
                }
                if (lookup == 0) {
                    // goto LABEL_138;
                }
                v152 = Object.lookup();
                // goto LABEL_138;
                v134 = env;
                if (Class.class == 0) {
                    // goto LABEL_163;
                }
                v154 = NativeSupport.raw(a1, 3, Class.class, 0);
                v134 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
                v134 = env;
                if (String.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v154, 1, String.class);
                v134 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_163;
                }
                NativeSupport.raw(a1, v154, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_138;
                }
                v161 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_138;
                }
                // goto LABEL_138;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_138;
                }
                v163 = env;
                if (self.findStatic == 0) {
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_164;
                }
                v331 = NativeSupport.raw(a1, "a");
                v339 = v152.findStatic();
                // goto LABEL_138;
                v134 = env;
                if (Class.class == 0) {
                    // goto LABEL_163;
                }
                v167 = NativeSupport.raw(a1, 2, Class.class, 0, v331, v161, MethodHandles.Lookup.class, v338);
                if (Long.class == 0) {
                    // goto LABEL_138;
                }
                v171 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_211;
                }
                v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v167[0] = v174;
                v167[1] = Long.TYPE;
                // label LABEL_138:
                v149 = NativeSupport.exceptionOccurred();
                // goto LABEL_164;
                v134 = env;
                if (Object.class == 0) {
                    // label LABEL_163:
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_164;
                }
                v179 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
                v179[0] = v152;
                v179[1] = "\u00c0";
                v179[2] = v177;
                if (InternalUtil.class == 0) {
                    // goto LABEL_138;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_138;
                }
                v338 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_138;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_138;
                }
                v338 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_138;
                }
                v185 = NewGlobalRef(v338);
                v338 = sub_46EF4360ED20(a1, 49733, v185);
            }
            v134 = env;
            v135 = NativeSupport.raw(a1, 2, Object.class, 0);
            v141 = Long.valueOf();
            v135[0] = v141;
            v142 = Long.valueOf();
            v135[1] = v142;
            v146 = InternalUtil.invokeSpread();
            v148 = env;
            if (NativeSupport.hasException()) {
                v149 = NativeSupport.raw(a1);
                // label LABEL_164:
                v187 = env;
                if (IllegalStateException.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_292;
                }
                if ((NativeSupport.raw(a1, v149, IllegalStateException.class)) == 0) {
                    if ((v149 instanceof IllegalStateException) == 0) {
                        // goto LABEL_292;
                    }
                    // goto LABEL_262;
                }
                if (((int)(NativeSupport.raw(49735, v338))) != 0) {
                    // label LABEL_167:
                    v190 = env;
                    v191 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v191[0] = v149;
                    v197 = Long.valueOf();
                    v191[1] = v197;
                    v198 = Long.valueOf();
                    v191[2] = v198;
                    v202 = InternalUtil.invokeSpread();
                    v204 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_177:
                        v206 = NativeSupport.raw(a1);
                        // label LABEL_260:
                        v73 = env;
                        if (IllegalStateException.class == 0) {
                            // goto LABEL_291;
                        }
                        if ((NativeSupport.raw(a1, v206, IllegalStateException.class)) == 0) {
                            // goto LABEL_292;
                        }
                        // label LABEL_262:
                        if (((int)(NativeSupport.raw(49737, v338))) != 0) {
                            // goto LABEL_67;
                        }
                        v293 = Object.lookup();
                        return false;
                        v295 = new Class[3];
                        v295[0] = MethodHandles.Lookup.class;
                        v295[1] = String.class;
                        v295[2] = MethodType.class;
                        v302 = MethodType.methodType();
                        return false;
                        v293.findStatic();
                        return false;
                        v307 = new Class[3];
                        v310 = env;
                        NativeSupport.raw(a1, v307, 0, Object.class);
                        v307[1] = Long.TYPE;
                        v307[2] = Long.TYPE;
                        v318 = MethodType.methodType();
                        v320 = new Object[3];
                        v320[0] = v293;
                        v320[1] = "\u00a5";
                        v320[2] = v318;
                        v338 = InternalUtil.invokeMethodHandle();
                        v338 = InternalUtil.spreadOf();
                        v124 = NewGlobalRef(v338);
                        // goto LABEL_106;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v202 != 0) {
                            Throw(v202);
                            // goto LABEL_184;
                        }
                        v228 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_184;
                        // label LABEL_297:
                        v206 = NativeSupport.raw(a1);
                        // goto LABEL_260;
                    }
                    // label LABEL_184:
                    v206 = NativeSupport.exceptionOccurred();
                    // goto LABEL_260;
                    // goto LABEL_259;
                }
                if (Object.class == 0) {
                    // goto LABEL_184;
                }
                if (lookup == 0) {
                    // goto LABEL_184;
                }
                v208 = Object.lookup();
                // goto LABEL_184;
                v190 = env;
                if (Class.class == 0) {
                    // goto LABEL_259;
                }
                v210 = NativeSupport.raw(a1, 3, Class.class, 0);
                v190 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v210, 0, MethodHandles.Lookup.class);
                v190 = env;
                if (String.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v210, 1, String.class);
                v190 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v210, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_184;
                }
                v217 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_184;
                }
                // goto LABEL_184;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_184;
                }
                v219 = env;
                v332 = NativeSupport.raw(a1, "a");
                v208.findStatic();
                // goto LABEL_184;
                v190 = env;
                if (Class.class == 0) {
                    // goto LABEL_259;
                }
                v223 = NativeSupport.raw(a1, 3, Class.class, 0, v332, v217, MethodHandles.Lookup.class);
                v190 = env;
                if (Object.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v223, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_184;
                }
                v228 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_297;
                }
                v229 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v223[1] = v229;
                v223[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_184;
                }
                v233 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_184;
                }
                v190 = env;
                if (Object.class == 0) {
                    // goto LABEL_259;
                }
                v235 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
                v235[0] = v208;
                v235[1] = "\u00a5";
                v235[2] = v233;
                if (InternalUtil.class == 0) {
                    // goto LABEL_184;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_184;
                }
                v338 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_184;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_184;
                }
                v338 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_184;
                }
                v241 = NewGlobalRef(v338);
                v338 = sub_46EF4360ED20(a1, 49735, v241);
                // goto LABEL_167;
                // label LABEL_294:
                v206 = NativeSupport.raw(a1);
                // goto LABEL_260;
            }
            v242 = NativeSupport.raw(a1);
            v171 = env;
            if (v242 == 0) {
                if ((NativeSupport.raw(a1, arg0[1], v146)) == 0) {
                    return false;
                }
                if (((int)(NativeSupport.raw(49736, v338))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_184;
                    }
                    if (lookup == 0) {
                        // goto LABEL_184;
                    }
                    v257 = Object.lookup();
                    // goto LABEL_184;
                    v190 = env;
                    if (Class.class == 0) {
                        // goto LABEL_259;
                    }
                    v259 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v190 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_259;
                    }
                    NativeSupport.raw(a1, v259, 0, MethodHandles.Lookup.class);
                    v190 = env;
                    if (String.class == 0) {
                        // goto LABEL_259;
                    }
                    NativeSupport.raw(a1, v259, 1, String.class);
                    v190 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_259;
                    }
                    NativeSupport.raw(a1, v259, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_184;
                    }
                    v266 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    // goto LABEL_184;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_184;
                    }
                    v219 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_294;
                    }
                    NativeSupport.raw(a1, "a");
                    v339 = v257.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_184;
                    }
                    v228 = env;
                    if (Void.TYPE == 0) {
                        // goto LABEL_297;
                    }
                    NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v190 = env;
                    if (Class.class == 0) {
                        // goto LABEL_259;
                    }
                    v274 = NativeSupport.raw(a1, 2, Class.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_184;
                    }
                    v228 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_297;
                    }
                    v279 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v274[0] = v279;
                    v274[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_184;
                    }
                    v282 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    v190 = env;
                    if (Object.class == 0) {
                        // goto LABEL_259;
                    }
                    v284 = NativeSupport.raw(a1, 3, Object.class, 0, v274, v266);
                    v284[0] = v257;
                    v284[1] = "\u00a5";
                    v284[2] = v282;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_184;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_184;
                    }
                    v338 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_184;
                    }
                    v338 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_184;
                    }
                    v290 = NewGlobalRef(v338);
                    v338 = sub_46EF4360ED20(a1, 49736, v290);
                }
                v190 = env;
                v244 = NativeSupport.raw(a1, 2, Object.class, 0, v135);
                v250 = Long.valueOf();
                v244[0] = v250;
                v251 = Long.valueOf();
                v244[1] = v251;
                InternalUtil.invokeSpread();
                v204 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_177;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return false;
                }
                // goto LABEL_184;
                // label LABEL_259:
                v206 = NativeSupport.raw(a1);
                // goto LABEL_260;
            }
            // label LABEL_211:
            v149 = NativeSupport.raw(a1);
            // goto LABEL_164;
            // goto LABEL_138;
            // goto LABEL_163;
        }
        // label LABEL_130:
        // label LABEL_131:
        return false;
        v38 = NativeSupport.exceptionOccurred();
        // label LABEL_64:
        v73 = env;
        if (IllegalStateException.class == 0) {
            // label LABEL_291:
            NativeSupport.raw(a1);
            // goto LABEL_292;
        }
        if ((NativeSupport.raw(a1, v38, IllegalStateException.class)) == 0) {
            // label LABEL_292:
            v87 = env;
            // goto LABEL_293;
        }
        if (((int)(NativeSupport.raw(49727, v338))) == 0) {
            v91 = Object.lookup();
            return false;
            v93 = new Class[3];
            v93[0] = MethodHandles.Lookup.class;
            v93[1] = String.class;
            v93[2] = MethodType.class;
            v100 = MethodType.methodType();
            return false;
            v91.findStatic();
            return false;
            v105 = new Class[3];
            v108 = env;
            NativeSupport.raw(a1, v105, 0, Object.class);
            v105[1] = Long.TYPE;
            v105[2] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v91;
            v118[1] = "\u00a5";
            v118[2] = v116;
            v338 = InternalUtil.invokeMethodHandle();
            v338 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v338);
            // label LABEL_106:
            v338 = sub_46EF4360ED20(a1, 49727, v124);
        }
        // label LABEL_67:
        v75 = new Object[3];
        v75[0] = v38;
        v81 = Long.valueOf();
        v75[1] = v81;
        v82 = Long.valueOf();
        v75[2] = v82;
        v86 = InternalUtil.invokeSpread();
        if (v86 != 0) {
            v87 = env;
            // label LABEL_293:
            NativeSupport.raw(a1, v86);
            return false;
        }
        // goto LABEL_130;
    }

    // native EA: 0x46ef393b6b50  ((La/xC;)V)
    // lift confidence: low
    public void N(xC arg0) {
            long v10;
            long v18;
            long v23;

        v10 = sub_46EF4360F4C0(env, arg0);
        if (self.F == 0) {
            // label LABEL_26:
            return;
        }
        v23 = self.F.put(v10, arg0);
        v18 = Long.valueOf(gt.a ^ 0x7587A3A0A7D0);
        // [invalid target] gt.a ^ 0x7587A3A0A7D0[0] = /*value unresolved*/ null;
        arg0.A(gt.a ^ 0x7587A3A0A7D0);
        return;
        // goto LABEL_26;
    }

    // native EA: 0x46ef393b6fc0  ((La/xC;La/iD;)V)
    // lift confidence: medium
    public void W(xC arg0, iD arg1) {
            long v11;

        v11 = arg0.O(arg1);
        self.N(arg0);
        return;
        // goto LABEL_9;
    }

    public List e(Predicate arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public xC m(Class arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef393b7150  (()Ljava/util/Map;)
    // lift confidence: high
    public Map L() {
            return self.F;
    }

    public ClassValue m() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static void h(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean n() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean T() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef393b7250  ((Ljava/lang/Exception;)Ljava/lang/Exception;)
    // lift confidence: high
    private static Exception a(Exception arg0) {
        return arg0;
    }

    // native EA: 0x46ef393b7260  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef393b79f0  ((JJ)I)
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
        if (gt.class == 0) {
            // goto LABEL_138;
        }
        if (gt.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gt.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= gt.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (gt.d[0] != 0) {
            // goto LABEL_7;
        }
        if (gt.class == 0) {
            // goto LABEL_138;
        }
        if (gt.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gt.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= gt.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((gt.c[0] != 0) && ((gt.c[0] instanceof String) != 0)) {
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
                    v62 = ((-44) + ((v5 >> 35) & 0x7F)) + ((((-44) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = gt.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (gt.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = gt.c[0].toCharArray();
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
                        if (gt.class == 0) {
                            break;
                        }
                        if (gt.d == 0) {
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
                        if (gt.d == 0) {
                            // goto LABEL_135;
                        }
                        gt.d[(int)v6] = v50;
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

    // native EA: 0x46ef393b88b0  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
            long v42;
            long v44;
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
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
            long v88;
            long v90;
            long v91;
            long v93;
            long v94;
            long v96;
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
            long v174;
            long v175;
            long v176;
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
            Object[] v268 = new Object[4];
            Object[] v271 = new Object[3];
            Object[] v273 = new Object[4];
            Object[] v275 = new Object[5];
            Object[] v278 = new Object[5];
            Object[] v281 = new Object[8];
            Object[] v284 = new Object[8];
            Object[] v287 = new Object[8];
            Object[] v290 = new Object[4];
            Object[] v291 = new Object[6];
            Object[] v292 = new Object[6];
            Object[] v293 = new Object[6];
            Object[] v294 = new Object[6];
            Object[] v295 = new Object[6];
            Object[] v296 = new Object[6];
            Object[] v297 = new Object[6];
            Object[] v298 = new Object[6];
            Object[] v299 = new Object[6];
            Object[] v300 = new Object[6];
            Object[] v301 = new Object[6];
            Object[] v302 = new Object[11];

        if (((int)(NativeSupport.raw(49738, v210))) != 0) {
            if (gt.c != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x56002900440018);
            v210 = v42.intern();
            v44 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(env, 49738, v44);
            if (gt.c != 0) {
                // label LABEL_7:
                gt.c[0] = v210;
                if (((int)(NativeSupport.raw(49739, v209))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&3342393);
                    v209 = v46.intern();
                    v48 = NewGlobalRef(v209);
                    v209 = sub_46EF4360ED20(env, 49739, v48);
                }
                gt.c[1] = v209;
                if (((int)(NativeSupport.raw(49740, v208))) != 0) {
                } else {
                    __rdtsc();
                    v49 = NativeSupport.newString(&0x4B003400240060);
                    v208 = v49.intern();
                    v51 = NewGlobalRef(v208);
                    v208 = sub_46EF4360ED20(env, 49740, v51);
                }
                gt.c[2] = v208;
                if (((int)(NativeSupport.raw(49741, v207))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x44003B007E0070);
                    v207 = v52.intern();
                    v54 = NewGlobalRef(v207);
                    v207 = sub_46EF4360ED20(env, 49741, v54);
                }
                gt.c[3] = v207;
                if (((int)(NativeSupport.raw(49742, v206))) != 0) {
                } else {
                    __rdtsc();
                    v55 = NativeSupport.newString(&0x55002F0005003D);
                    v206 = v55.intern();
                    v57 = NewGlobalRef(v206);
                    v206 = sub_46EF4360ED20(env, 49742, v57);
                }
                gt.c[4] = v206;
                if (((int)(NativeSupport.raw(49743, v205))) != 0) {
                } else {
                    __rdtsc();
                    v58 = NativeSupport.newString(&0x58000F00460001);
                    v205 = v58.intern();
                    v60 = NewGlobalRef(v205);
                    v205 = sub_46EF4360ED20(env, 49743, v60);
                }
                gt.c[5] = v205;
                if (((int)(NativeSupport.raw(49744, v204))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v61 = NativeSupport.newString(&0x40004000520034);
                    v204 = v61.intern();
                    v63 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(env, 49744, v63);
                }
                gt.c[6] = v204;
                if (((int)(NativeSupport.raw(49745, v203))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v64 = NativeSupport.newString(stack);
                    v203 = v64.intern();
                    v66 = NewGlobalRef(v203);
                    v203 = sub_46EF4360ED20(env, 49745, v66);
                }
                gt.c[7] = v203;
                if (((int)(NativeSupport.raw(49747, v202))) != 0) {
                } else {
                    __rdtsc();
                    v67 = NativeSupport.newString(&0x3E000200460056);
                    v202 = v67.intern();
                    v69 = NewGlobalRef(v202);
                    v202 = sub_46EF4360ED20(env, 49747, v69);
                }
                gt.c[8] = v202;
                if (((int)(NativeSupport.raw(49748, v201))) != 0) {
                } else {
                    __rdtsc();
                    v70 = NativeSupport.newString(&0x6C0027004B0018);
                    v201 = v70.intern();
                    v72 = NewGlobalRef(v201);
                    v201 = sub_46EF4360ED20(env, 49748, v72);
                }
                gt.c[9] = v201;
                if (((int)(NativeSupport.raw(49749, v200))) != 0) {
                } else {
                    __rdtsc();
                    v73 = NativeSupport.newString(&0x140013000E002E);
                    v200 = v73.intern();
                    v75 = NewGlobalRef(v200);
                    v200 = sub_46EF4360ED20(env, 49749, v75);
                }
                gt.c[10] = v200;
                if (((int)(NativeSupport.raw(49750, v199))) != 0) {
                } else {
                    __rdtsc();
                    v76 = NativeSupport.newString(&0x3C003A00150021);
                    v199 = v76.intern();
                    v78 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(env, 49750, v78);
                }
                gt.c[11] = v199;
                if (((int)(NativeSupport.raw(49752, v198))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v79 = NativeSupport.newString(stack);
                    v198 = v79.intern();
                    v81 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(env, 49752, v81);
                }
                gt.c[12] = v198;
                if (((int)(NativeSupport.raw(49753, v197))) != 0) {
                } else {
                    __rdtsc();
                    v82 = NativeSupport.newString(&0x1B007D00320060);
                    v197 = v82.intern();
                    v84 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(env, 49753, v84);
                }
                gt.c[13] = v197;
                if (((int)(NativeSupport.raw(49754, v196))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(&0x6E0011006C0050);
                    v196 = v85.intern();
                    v87 = NewGlobalRef(v196);
                    v196 = sub_46EF4360ED20(env, 49754, v87);
                }
                gt.c[14] = v196;
                if (((int)(NativeSupport.raw(49755, v195))) != 0) {
                } else {
                    __rdtsc();
                    v88 = NativeSupport.newString(&0x350055002F006D);
                    v195 = v88.intern();
                    v90 = NewGlobalRef(v195);
                    v195 = sub_46EF4360ED20(env, 49755, v90);
                }
                gt.c[15] = v195;
                if (((int)(NativeSupport.raw(49756, v194))) != 0) {
                } else {
                    __rdtsc();
                    v91 = NativeSupport.newString(&0x1D0065001B0070);
                    v194 = v91.intern();
                    v93 = NewGlobalRef(v194);
                    v194 = sub_46EF4360ED20(env, 49756, v93);
                }
                gt.c[16] = v194;
                gt.c[17] = Void.TYPE;
                if (((int)(NativeSupport.raw(49757, v193))) != 0) {
                    if (gt.d != 0) {
                        // label LABEL_65:
                        gt.d[17] = v193;
                        gt.c[18] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(49758, v192))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v38 = NativeSupport.newString(stack);
                            v192 = v38.intern();
                            v40 = NewGlobalRef(v192);
                            v192 = sub_46EF4360ED20(env, 49758, v40);
                        }
                        if (gt.d != 0) {
                            gt.d[18] = v192;
                            if (((int)(NativeSupport.raw(49759, v191))) != 0) {
                            } else {
                                __rdtsc();
                                v97 = NativeSupport.newString(&0x60073003A007E);
                                v191 = v97.intern();
                                v99 = NewGlobalRef(v191);
                                v191 = sub_46EF4360ED20(env, 49759, v99);
                            }
                            gt.c[19] = v191;
                            if (((int)(NativeSupport.raw(49760, v190))) != 0) {
                            } else {
                                __rdtsc();
                                v101 = NativeSupport.newString(&0x9000E00210024);
                                v190 = v101.intern();
                                v103 = NewGlobalRef(v190);
                                v190 = sub_46EF4360ED20(env, 49760, v103);
                            }
                            gt.c[20] = v190;
                            if (((int)(NativeSupport.raw(49761, v189))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v105 = NativeSupport.newString(stack);
                                v189 = v105.intern();
                                v107 = NewGlobalRef(v189);
                                v189 = sub_46EF4360ED20(env, 49761, v107);
                            }
                            gt.c[21] = v189;
                            if (((int)(NativeSupport.raw(49762, v188))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v109 = NativeSupport.newString(stack);
                                v188 = v109.intern();
                                v111 = NewGlobalRef(v188);
                                v188 = sub_46EF4360ED20(env, 49762, v111);
                            }
                            gt.c[22] = v188;
                            if (((int)(NativeSupport.raw(49763, v187))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v113 = NativeSupport.newString(stack);
                                v187 = v113.intern();
                                v115 = NewGlobalRef(v187);
                                v187 = sub_46EF4360ED20(env, 49763, v115);
                            }
                            gt.c[23] = v187;
                            if (((int)(NativeSupport.raw(49764, v186))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v117 = NativeSupport.newString(stack);
                                v186 = v117.intern();
                                v119 = NewGlobalRef(v186);
                                v186 = sub_46EF4360ED20(env, 49764, v119);
                            }
                            gt.c[24] = v186;
                            if (((int)(NativeSupport.raw(49765, v185))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v121 = NativeSupport.newString(stack);
                                v185 = v121.intern();
                                v123 = NewGlobalRef(v185);
                                v185 = sub_46EF4360ED20(env, 49765, v123);
                            }
                            gt.c[25] = v185;
                            if (((int)(NativeSupport.raw(49766, v184))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v125 = NativeSupport.newString(stack);
                                v184 = v125.intern();
                                v127 = NewGlobalRef(v184);
                                v184 = sub_46EF4360ED20(env, 49766, v127);
                            }
                            gt.c[26] = v184;
                            if (((int)(NativeSupport.raw(49768, v183))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v129 = NativeSupport.newString(stack);
                                v183 = v129.intern();
                                v131 = NewGlobalRef(v183);
                                v183 = sub_46EF4360ED20(env, 49768, v131);
                            }
                            gt.c[27] = v183;
                            if (((int)(NativeSupport.raw(49769, v182))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v133 = NativeSupport.newString(stack);
                                v182 = v133.intern();
                                v135 = NewGlobalRef(v182);
                                v182 = sub_46EF4360ED20(env, 49769, v135);
                            }
                            gt.c[28] = v182;
                            if (((int)(NativeSupport.raw(49771, v181))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v137 = NativeSupport.newString(stack);
                                v181 = v137.intern();
                                v139 = NewGlobalRef(v181);
                                v181 = sub_46EF4360ED20(env, 49771, v139);
                            }
                            gt.c[29] = v181;
                            if (((int)(NativeSupport.raw(49772, v180))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v141 = NativeSupport.newString(stack);
                                v180 = v141.intern();
                                v143 = NewGlobalRef(v180);
                                v180 = sub_46EF4360ED20(env, 49772, v143);
                            }
                            gt.c[30] = v180;
                            if (((int)(NativeSupport.raw(49774, v179))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v145 = NativeSupport.newString(stack);
                                v179 = v145.intern();
                                v147 = NewGlobalRef(v179);
                                v179 = sub_46EF4360ED20(env, 49774, v147);
                            }
                            gt.c[31] = v179;
                            if (((int)(NativeSupport.raw(49775, v178))) != 0) {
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
                                v149 = NativeSupport.newString(stack);
                                v178 = v149.intern();
                                v151 = NewGlobalRef(v178);
                                v178 = sub_46EF4360ED20(env, 49775, v151);
                            }
                            gt.c[32] = v178;
                            if (((int)(NativeSupport.raw(49777, v177))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v153 = NativeSupport.newString(stack);
                                v177 = v153.intern();
                                v155 = NewGlobalRef(v177);
                                v177 = sub_46EF4360ED20(env, 49777, v155);
                            }
                            gt.c[33] = v177;
                            if (((int)(NativeSupport.raw(49779, v176))) != 0) {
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
                                v157 = NativeSupport.newString(stack);
                                v176 = v157.intern();
                                v159 = NewGlobalRef(v176);
                                v176 = sub_46EF4360ED20(env, 49779, v159);
                            }
                            gt.c[34] = v176;
                            if (((int)(NativeSupport.raw(49782, v175))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v161 = NativeSupport.newString(stack);
                                v175 = v161.intern();
                                v163 = NewGlobalRef(v175);
                                v175 = sub_46EF4360ED20(env, 49782, v163);
                            }
                            gt.c[35] = v175;
                            if (((int)(NativeSupport.raw(49783, v174))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v165 = NativeSupport.newString(stack);
                                v174 = v165.intern();
                                v167 = NewGlobalRef(v174);
                                v174 = sub_46EF4360ED20(env, 49783, v167);
                            }
                            gt.c[36] = v174;
                            if (((int)(NativeSupport.raw(49791, v173))) != 0) {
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
                                v169 = NativeSupport.newString(stack);
                                v173 = v169.intern();
                                v171 = NewGlobalRef(v173);
                                v173 = sub_46EF4360ED20(env, 49791, v171);
                            }
                            gt.c[37] = v173;
                            return;
                        }
                        // label LABEL_159:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v94 = NativeSupport.newString(stack);
                    v193 = v94.intern();
                    v96 = NewGlobalRef(v193);
                    v193 = sub_46EF4360ED20(env, 49757, v96);
                    if (gt.d != 0) {
                        // goto LABEL_65;
                    }
                }
                // goto LABEL_159;
            }
        }
        // goto LABEL_159;
    }

    // native EA: 0x46ef393bc4b0  ((JJ)Ljava/lang/Class;)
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

        v53 = gt.a(arg0);
        v54 = v53;
        if (gt.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= gt.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((gt.c[0] == 0) || (v15 = gt.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((gt.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (gt.class == 0) {
            // goto LABEL_41;
        }
        if (gt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (gt.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, gt.class, gt.d);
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
        if (gt.class == 0) {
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
        if (gt.class == 0) {
            // goto LABEL_41;
        }
        if (gt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, gt.class, gt.c);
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

    // native EA: 0x46ef393bf080  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef393bcc90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (gt.class == 0) {
            // goto LABEL_4;
        }
        if (gt.a == 0) {
            // goto LABEL_4;
        }
        v30 = gt.a(arg0);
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
                if (gt.class == 0) {
                    // goto LABEL_4;
                }
                if (gt.b == 0) {
                    // goto LABEL_4;
                }
                v30 = gt.b(v30);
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

    // native EA: 0x46ef393bd070  ((JJ)Ljava/lang/reflect/Field;)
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

        if (gt.class == 0) {
            // goto LABEL_4;
        }
        if (gt.a == 0) {
            // goto LABEL_4;
        }
        v150 = gt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gt.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (gt.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= gt.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (gt.c[0] != 0) {
            v16 = gt.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (gt.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (gt.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < gt.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (gt.d[0] != 0) {
                        v150 = gt.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (gt.d[0] != 0) {
                            v150 = gt.d[0].substring(v151);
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
                            if (gt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gt.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = gt.b(v150);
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
                            if (gt.d[0] != 0) {
                                v150 = gt.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (gt.d[0] != 0) {
                                    v150 = gt.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (gt.d[0] != 0) {
                                        v150 = gt.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = gt.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (gt.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = gt.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (gt.c == 0) {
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
                                                if (gt.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                gt.c[(int)v151] = v124;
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
                                                        if (gt.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (gt.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = gt.b(v150);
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
                                            if (gt.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gt.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(49746, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 49746, v94);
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
                                                if (((int)(NativeSupport.raw(49751, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 49751, v148);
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
                                            if (gt.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gt.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = gt.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (gt.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (gt.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = gt.b(&0x1DA819355F5EE);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = gt.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (gt.class == 0) {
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
        v108 = gt.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (gt.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = gt.c[0].getKey();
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

    // native EA: 0x46ef393bf500  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef393bfc80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (gt.class == 0) {
            // goto LABEL_4;
        }
        if (gt.a == 0) {
            // goto LABEL_4;
        }
        v37 = gt.a(arg0);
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
                if (gt.class == 0) {
                    // goto LABEL_4;
                }
                if (gt.b == 0) {
                    // goto LABEL_4;
                }
                v37 = gt.b(v37);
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

    // native EA: 0x46ef393c00e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (gt.class == 0) {
            // goto LABEL_4;
        }
        if (gt.a == 0) {
            // goto LABEL_4;
        }
        v315 = gt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gt.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (gt.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= gt.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((gt.c[0] == 0) || (v16 = gt.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = gt.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (gt.c[0] != 0) {
                v315 = gt.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (gt.class == 0) {
            // goto LABEL_4;
        }
        if (gt.b == 0) {
            // goto LABEL_4;
        }
        v315 = gt.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (gt.class == 0) {
                    // goto LABEL_4;
                }
                if (gt.b == 0) {
                    // goto LABEL_4;
                }
                v315 = gt.b(v315);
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
        if (gt.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (gt.a == 0) {
                // goto LABEL_4;
            }
            v315 = gt.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(49767, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 49767, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = gt.b(&0x1DA819355F5EE);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (gt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gt.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = gt.b(v315);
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
                        if (gt.c == 0) {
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
                        if (gt.c == 0) {
                            // goto LABEL_289;
                        }
                        gt.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(49770, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 49770, v172);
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
                        if (((int)(NativeSupport.raw(49773, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 49773, v197);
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
                        if (gt.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gt.c[0].getName();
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
                        if (gt.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gt.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(49776, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 49776, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (gt.class == 0) {
                            // goto LABEL_4;
                        }
                        if (gt.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = gt.b(&0x1DA819355F5EE);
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
            if (gt.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef393c3600  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 192)) > 0x26) || (, !(_bittest64(&0x5004000001, (int)(v139 + 64))))) {
            if (gt.class == 0) {
                // goto LABEL_18;
            }
            if (gt.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (gt.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, gt.class, gt.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (gt.c == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, gt.class, gt.c);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (gt.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, gt.class, gt.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 165) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 196) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (gt.class == 0) {
            // goto LABEL_18;
        }
        if (gt.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, gt.class, gt.c, arg4);
        v20 = env;
        if (gt.c == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, gt.class, gt.c);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (gt.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, gt.class, gt.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 192:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 230:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 228:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(49778, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 49778, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(49780, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 49780, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(49781, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 49781, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef393c5420  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = gt.a(arg0);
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

    // native EA: 0x46ef393c5aa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (gt.class == 0) {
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
        if (gt.class == 0) {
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
        if (((int)(NativeSupport.raw(49784, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 49784, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(49785, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 49785, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(49786, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 49786, v79);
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
            super.<init>(v86, gt.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef393c6c50  (()V)
    // lift confidence: low
    private static void _3728518d9df9ce5e89ab475f43c199ae() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v41;
            long v46;
            long v47;
            long v51;
            long v56;
            long v60;
            long v62;
            int v66;
            long v70;
            long v72;
            long v79;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v106;
            long v108;
            long v114;
            long v122;
            long v127;
            long v133;
            long v137;
            long v139;
            long v143;
            long v144;
            long v146;
            long v147;
            long v149;
            int v151;
            int v154;
            long v164;
            long v169;
            long v170;
            long v172;
            long v173;
            long v174;
            long v176;
            long v198;
            long v199;
            long v200;
            long v201;
            long v202;
            long v206;
            long v207;
            long v208;
            long v209;
            int v221;
            Object[] v224 = new Object[2];
            Object[] v226 = new Object[2];
            Object[] v227 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v199 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v199 == 0) {
            // goto LABEL_192;
        }
        v199 = v199.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.by == 0) {
            // goto LABEL_4;
        }
        v199 = odd.by(v199);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gt.class == 0) {
            // goto LABEL_4;
        }
        if (gt.a == 0) {
            // goto LABEL_4;
        }
        gt.a = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = gt.a ^ 0x2EC7BD32790E;
        v199 = (int)(((gt.a ^ 0x2EC7BD32790E) >> 32) >>> 32);
        v199 = 38;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v199 = new Object[(int)v199];
        if (v199 == 0) {
            // goto LABEL_4;
        }
        if (gt.c == 0) {
            // goto LABEL_4;
        }
        gt.c = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v199 = 38;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v199 = new String[(int)v199];
        if (v199 == 0) {
            // goto LABEL_4;
        }
        if (gt.d == 0) {
            // goto LABEL_4;
        }
        gt.d = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gt.a == 0) {
            // goto LABEL_4;
        }
        gt.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(49787, v198))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v70 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v72 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v72[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v72[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v70.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v87 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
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
            v98[0] = v70;
            v98[1] = "\u00a5";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v198 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v198 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v198);
            v198 = sub_46EF4360ED20(a1, 49787, v104);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v199 = (int)(v34.booleanValue());
        if (((int)v199) == 0) {
            // goto LABEL_54;
        }
        v199 = 1;
        v201.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(49788, v198))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v106 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v108 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v108[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v108[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v108[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v114 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v106.findStatic();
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
            v122 = new Class[3];
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v127 = env;
            NativeSupport.raw(a1, v122, 0, Boolean.TYPE);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v133 = GetStaticObjectField(Long.class);
            v122[1] = v133;
            v122[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v137 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v139 = new Object[3];
            v139[0] = v106;
            v139[1] = "\u00a5";
            v139[2] = v137;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v198 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v198 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v143 = NewGlobalRef(v198);
            v198 = sub_46EF4360ED20(a1, 49788, v143);
        }
        v37 = new Object[3];
        v41 = Boolean.valueOf();
        v37[0] = v41;
        v46 = Long.valueOf();
        v37[1] = v46;
        v47 = Long.valueOf();
        v37[2] = v47;
        InternalUtil.invokeSpread();
        // label LABEL_54:
        if (((int)(NativeSupport.raw(49789, v209))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v144 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v209 = v144.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v146 = NewGlobalRef(v209);
            v51 = sub_46EF4360ED20(a1, 49789, v146);
        }
        v199 = Cipher.getInstance(v51);
        v200 = (int)(((int)(v199 >>> 32)) >>> 32);
        v200 = 2;
        if (((int)(NativeSupport.raw(49790, v208))) != 0) {
        } else {
            __rdtsc();
            v147 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v208 = v147.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v149 = NewGlobalRef(v208);
            v56 = sub_46EF4360ED20(a1, 49790, v149);
        }
        v201.m256i_i64[0] = v56;
        v201.m256i_i64[0] = SecretKeyFactory.getInstance(v201);
        v201.m256i_i32[2] = 8;
        v60 = new byte[8];
        v201.m256i_i64[1] = v60;
        if (v60 != 0) {
            v201.m256i_i64[2] = v60;
            v201.m256i_i32[6] = 0;
            v62 = HIBYTE(gt.a);
            v202 = (int)(((int)(v62 >>> 32)) >>> 32);
            v202 = (byte)v62;
            if ((v201.m256i_i32[6] >= v60.length) || (v201.m256i_i32[6] < 0)) {
                // label LABEL_139:
                // goto LABEL_193;
            }
            NativeSupport.setByteArrayRegion(v60, v201.m256i_u32[6], 1, v202);
            while (1) {
                v201.m256i_i64[2] = v201.m256i_i64[1];
                v201.m256i_i32[6] = 1;
                v202 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v201.m256i_i64[1] == 0) {
                    break;
                }
                v154 = v201.m256i_i64[1].length;
                if ((v201.m256i_i32[6] >= v154) || (v201.m256i_i32[6] < 0)) {
                    // goto LABEL_139;
                }
                NativeSupport.setByteArrayRegion(v201.m256i_i64[1], v201.m256i_u32[6], 1, v202);
                if (0 >= 0xFF) {
                    v221 = *v201.m256i_i8;
                    *v201.m256i_i8 = v221;
                } else {
                    v151 = 0 + 1;
                }
                v201.m256i_i32[4] = ++v66;
                v201.m256i_i32[6] = 8;
                if (8 == 64) {
                    v201.m256i_i64[2] = new DESKeySpec();
                    if (v201.m256i_i64[2] != 0) {
                        *(v201.m256i_u64[2]) = *(v201.m256i_u64[1]);
                        v201.m256i_i64[1] = v201.m256i_i64[3];
                        v201.m256i_i64[2] = v201.m256i_i64[3];
                        v201.m256i_i64[3] = v201.m256i_i64[2];
                        if (v201.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v201.m256i_u64[3]);
                        if (v201.m256i_i64[0] == 0) {
                            break;
                        }
                        v201.m256i_i64[0] = v201.m256i_i64[0].generateSecret(v201.m256i_u64[1]);
                        v164 = new IvParameterSpec();
                        v201.m256i_i64[1] = v164;
                        if (v164 != 0) {
                            v201.m256i_i64[2] = v164;
                            v201.m256i_i32[6] = 8;
                            v201.m256i_i64[3] = new byte[8];
                            if (v201.m256i_i64[3] != 0) {
                                if (v201.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v201.m256i_u64[3]);
                                if (v199 == 0) {
                                    break;
                                }
                                v199.init(v200);
                                if (((int)(NativeSupport.raw(49792, v207))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v170 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v207 = v170.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v172 = NewGlobalRef(v207);
                                    v169 = sub_46EF4360ED20(a1, 49792, v172);
                                }
                                v200 = -1;
                                if (((int)(NativeSupport.raw(49793, v206))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v174 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v206 = v174.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v176 = NewGlobalRef(v206);
                                    v173 = sub_46EF4360ED20(a1, 49793, v176);
                                }
                                v201.m256i_i64[0] = v173;
                                if (v169 == 0) {
                                    break;
                                }
                                v200 = v169.getBytes(v201);
                                v201.m256i_i64[0] = v200;
                                if (v199 == 0) {
                                    break;
                                }
                                v200 = v199.doFinal(v201);
                                v200 = gt.a(v200);
                                if (v200 == 0) {
                                    break;
                                }
                                v200 = v200.intern();
                                if ((v151 - 255) <= 0xFFFFFEFF) {
                                }
                                gt.b = v200;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_192:
            // label LABEL_193:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
