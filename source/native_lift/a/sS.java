package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/sS
public class sS {

    private List Z; // Ljava/util/List;
    private od h; // La/od;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public sS(yp arg0, pd arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef401b5cd0  ((Ljava/util/List;)I)
    // lift confidence: low
    public int j(List arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v28;
            long v33;
            long v35;
            long v42;
            long v47;
            long v56;
            long v58;
            long v64;
            long v66;
            long v71;
            long v72;
            long v76;
            int v78;
            int v84;
            long v92;
            long v95;
            long v100;
            long v104;
            long v110;
            long v113;
            long v115;
            long v121;
            long v129;
            long v130;
            long v132;
            long v133;
            long v134;
            long v135;
            long v141;
            long v142;

        if (sS.class == 0) {
            // goto LABEL_4;
        }
        if (sS.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = sS.a ^ 0xE9DB6E7269;
        v134.m256i_i64[0] = 0x3049E3A179CC;
        if (((int)(NativeSupport.raw(20213, v129))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v130 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v92 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v95 = env;
            NativeSupport.raw(a1, v92, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v92[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v92[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v130 = v130.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v104 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v110 = GetStaticObjectField(Long.class);
            v104[0] = v110;
            v104[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v113 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v115 = new Object[3];
            v115[0] = v130;
            v115[1] = "\u00c1";
            v115[2] = v113;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v129 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v129 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v121 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(a1, 20213, v121);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (arg0 != 0) {
            v133 = arg0.iterator();
            v142 = sS.a ^ 0x30A038CF0BA5;
            while (1) {
                if (self.hasNext == 0) {
                    break;
                }
                if (v133 == 0) {
                    // goto LABEL_114;
                }
                v132 = (int)(v133.hasNext());
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v132) == 0) {
                    v132 = 0;
                    // label LABEL_118:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return 0;
                }
                if (self.next == 0) {
                    break;
                }
                if (v133 == 0) {
                    // goto LABEL_114;
                }
                v132 = v133.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (xr.class == 0) {
                    break;
                }
                if ((v132 instanceof xr) == 0) {
                    // goto LABEL_115;
                }
                v132 = 0;
                if (v22 == 0) {
                    // goto LABEL_118;
                }
                v134.m256i_i64[0] = v132;
                v134.m256i_i64[1] = 0xABAB2996D8D7A838;
                v134.m256i_i64[2] = v10;
                if (((int)(NativeSupport.raw(20214, v129))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v33 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v35 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v35[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v35[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v35[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v42 = MethodType.methodType();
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
                    v141 = v33.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v47 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v47[0] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v47[1] = Long.TYPE;
                    v47[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v56 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v58 = new Object[3];
                    v58[0] = v33;
                    v58[1] = "\u00f3";
                    v58[2] = v56;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v129 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v129 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v64 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(a1, 20214, v64);
                }
                v66 = new Object[3];
                v66[0] = v134.m256i_i64[0];
                v71 = Long.valueOf();
                v66[1] = v71;
                v72 = Long.valueOf();
                v66[2] = v72;
                v76 = InternalUtil.invokeSpread();
                v134.m256i_i64[0] = v76;
                v134.m256i_i64[1] = v142;
                *(v134.m256i_u64[1]) = *v134.m256i_i8;
                v134.m256i_i64[0] = v134.m256i_i64[2];
                v134.m256i_i32[4] = 2;
                v134.m256i_i64[2] = new Object[v134.m256i_u32[4]];
                if (v134.m256i_i64[2] != 0) {
                    *(v134.m256i_u64[2]) = *(v134.m256i_u64[1]);
                    v78 = *(v134.m256i_u64[2]);
                    v134.m256i_i64[1] = v134.m256i_i64[3];
                    v134.m256i_i64[2] = v134.m256i_i64[3];
                    v135 = 1;
                    v134.m256i_i64[3] = v135;
                    if (v134.m256i_i64[1] == 0) {
                        // goto LABEL_114;
                    }
                    *((v78) + 1)[0] = /*value unresolved*/ null;
                    *(v134.m256i_u64[1]) = *v134.m256i_i8;
                    v134.m256i_i64[0] = v134.m256i_i64[2];
                    *(v134.m256i_u64[2]) = *(v134.m256i_u64[1]);
                    v134.m256i_i64[1] = v134.m256i_i64[3];
                    v134.m256i_i64[2] = Long.valueOf(v134.m256i_u64[2]);
                    v134.m256i_i32[6] = 0;
                    v134.m256i_i64[2] = v134.m256i_i64[3];
                    v134.m256i_i64[3] = v134.m256i_i64[2];
                    v134.m256i_i64[1][0] = /*value unresolved*/ null;
                    if (self == 0) {
                        // goto LABEL_114;
                    }
                    v133 = self.i(v134);
                    v28 = v132 + v133;
                    if (0 >= 0xFF) {
                    } else {
                        v84 = 0 + 1;
                    }
                    continue;
                }
                break;
            }
        } else {
            // label LABEL_114:
            // label LABEL_115:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef401b7730  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int i(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            byte v31;
            int v34;
            int v35;
            int v40;
            byte v46;
            long v51;
            long v53;
            long v59;
            long v65;
            long v74;
            long v76;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v101;
            int v103;
            int v104;
            long v113;
            long v114;
            long v123;
            long v125;
            long v128;
            long v134;
            long v137;
            long v143;
            long v146;
            long v148;
            long v154;
            long v155;
            long v157;
            long v160;
            long v161;
            long v167;
            long v168;
            long v172;
            long v174;
            long v175;
            long v180;
            long v181;
            long v187;
            long v188;
            long v192;
            byte v193;
            long v195;
            long v196;
            byte v197;
            long v199;
            long v200;
            long v202;
            long v209;
            long v211;
            long v217;
            long v218;
            long v223;
            long v225;
            long v228;
            long v229;
            long v231;
            long v233;
            long v235;
            long v242;
            long v247;
            long v256;
            long v258;
            long v264;
            long v268;
            long v271;
            long v275;
            long v277;
            long v283;
            long v284;
            long v289;
            long v291;
            long v294;
            long v295;
            long v298;
            long v303;
            long v304;
            long v308;
            long v309;
            long v313;
            long v315;
            long v322;
            long v327;
            long v336;
            long v338;
            long v345;
            long v347;
            long v349;
            long v355;
            long v359;
            long v365;
            long v371;
            long v374;
            long v378;
            long v379;
            Object[] v380 = new Object[5];
            long v381;
            long v382;
            long v392;
            long v393;

        if (arg0 == 0) {
            // label LABEL_301:
            // label LABEL_302:
            // goto LABEL_304;
        }
        if (arg0.length <= 0) {
            // goto LABEL_128;
        }
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_129;
        }
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        if (self.longValue == 0) {
            // goto LABEL_304;
        }
        if (arg0[0] == 0) {
            // goto LABEL_301;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v11 = arg0[0].longValue();
        if (sS.class == 0) {
            // goto LABEL_304;
        }
        if (sS.a == 0) {
            // goto LABEL_304;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v15 = sS.a ^ v11;
        if (((int)(NativeSupport.raw(20215, v378))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_304;
            }
            if (lookup == 0) {
                // goto LABEL_304;
            }
            v123 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            // goto LABEL_304;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v125 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_304;
            }
            v128 = env;
            NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_304;
            }
            v125[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            v125[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_304;
            }
            v134 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_304;
            }
            if (self.findStatic == 0) {
                // goto LABEL_304;
            }
            v382 = v123.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            // goto LABEL_304;
            if (Class.class == 0) {
                // goto LABEL_304;
            }
            v137 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_304;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_304;
            }
            v143 = GetStaticObjectField(Long.class);
            v137[0] = v143;
            v137[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            if (Object.class == 0) {
                // goto LABEL_304;
            }
            v148 = new Object[3];
            v148[0] = v123;
            v148[1] = "\u00c1";
            v148[2] = v146;
            if (InternalUtil.class == 0) {
                // goto LABEL_304;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_304;
            }
            v378 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_304;
            }
            v378 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            v154 = NewGlobalRef(v378);
            v378 = sub_46EF4360ED20(a1, 20215, v154);
        }
        if (Object.class == 0) {
            // goto LABEL_304;
        }
        v17 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_304;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_304;
        }
        v22 = Long.valueOf();
        v17[0] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        v23 = Long.valueOf();
        v17[1] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_304;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_304;
        }
        v27 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_128:
            // goto LABEL_302;
        }
        if (List.class == 0) {
            // goto LABEL_304;
        }
        v31 = arg0[1] instanceof List;
        if (v31 == 0) {
            // label LABEL_129:
            // label LABEL_130:
            // goto LABEL_302;
        }
        if (List.class == 0) {
            // goto LABEL_304;
        }
        if (self.iterator == 0) {
            // goto LABEL_304;
        }
        if (arg0[1] == 0) {
            // goto LABEL_301;
        }
        v379 = arg0[1].iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_304;
        }
        if (Iterator.class == 0) {
            // goto LABEL_304;
        }
        v393 = v15 ^ 0x7E483703D9C4;
        v392 = v15 ^ 0x50F37FC539C6;
        v34 = -(v15 != 0x32DDD3A6E8313179);
        if (v15 > 0x32DDD3A6E8313179) {
        }
        v35 = -(v15 != 1);
        if (v15 <= 0) {
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_304;
            }
            if (v379 == 0) {
                // goto LABEL_301;
            }
            v379 = (int)(v379.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            if (((int)v379) == 0) {
                // goto LABEL_159;
            }
            if (self.next == 0) {
                // goto LABEL_304;
            }
            if (v379 == 0) {
                // goto LABEL_301;
            }
            v379 = v379.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            if (AY.class == 0) {
                // goto LABEL_304;
            }
            if ((v379 instanceof AY) == 0) {
                // label LABEL_157:
                // goto LABEL_130;
            }
            if ((v15 > 0) && (v27 == 0)) {
                // label LABEL_159:
                v379 = 0;
                // label LABEL_160:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return 0;
            }
            if (AG.class == 0) {
                v155 = NativeSupport.exceptionOccurred();
                v157 = env;
                if (Pl.class == 0) {
                    // label LABEL_198:
                    NativeSupport.raw(a1);
                    // label LABEL_199:
                    // goto LABEL_308;
                }
                if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
                    v197 = v155 instanceof Pl;
                    // label LABEL_287:
                    if (v197 == 0) {
                        // goto LABEL_308;
                    }
                    // goto LABEL_289;
                }
                if (((int)(NativeSupport.raw(20216, v378))) != 0) {
                    // label LABEL_165:
                    v160 = env;
                    v161 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v161[0] = v155;
                    v167 = Long.valueOf();
                    v161[1] = v167;
                    v168 = Long.valueOf();
                    v161[2] = v168;
                    v172 = InternalUtil.invokeSpread();
                    if (v172 != 0) {
                        Throw();
                    } else {
                        v347 = env;
                        if (NullPointerException.class == 0) {
                            v200 = NativeSupport.raw(a1);
                            // goto LABEL_285;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_209;
                    // goto LABEL_284;
                }
                // label LABEL_209:
                v200 = NativeSupport.exceptionOccurred();
                // label LABEL_285:
                v231 = env;
                if (Pl.class == 0) {
                    // goto LABEL_307;
                }
                v197 = NativeSupport.raw(a1, v200, Pl.class);
                // goto LABEL_287;
                v160 = env;
                if (Class.class == 0) {
                    // goto LABEL_284;
                }
                v268 = NativeSupport.raw(a1, 3, Class.class, 0);
                v160 = env;
                // label LABEL_284:
                v200 = NativeSupport.raw(a1);
                // goto LABEL_285;
                NativeSupport.raw(a1, v268, 2, v271);
                if (methodType == 0) {
                    // goto LABEL_209;
                }
                v275 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                // goto LABEL_209;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_209;
                }
                v277 = env;
                if (self.findStatic == 0) {
                    v200 = NativeSupport.raw(a1);
                    // goto LABEL_285;
                }
                v374 = NativeSupport.raw(a1, "a");
                v199.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_209;
                }
                if (Pl.class == 0) {
                    // label LABEL_343:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_199;
                }
                v283 = env;
                v284 = NativeSupport.raw(a1, 3, Class.class, 0, v374, v275, MethodHandles.Lookup.class, v378);
                v283 = env;
                NativeSupport.raw(a1, v284, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_283;
                }
                v289 = env;
                if (Long.TYPE == 0) {
                    v295 = NativeSupport.raw(a1);
                    // goto LABEL_368;
                }
                v291 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v284[1] = v291;
                v284[2] = Long.TYPE;
                // label LABEL_283:
                // label LABEL_368:
                if ((v295 instanceof Pl) == 0) {
                    // goto LABEL_370;
                }
                // label LABEL_289:
                if (((int)(NativeSupport.raw(20217, v378))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_304;
                    }
                    if (lookup == 0) {
                        // goto LABEL_304;
                    }
                    v313 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    // goto LABEL_304;
                    if (Class.class == 0) {
                        // goto LABEL_304;
                    }
                    v315 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_304;
                    }
                    v315[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_304;
                    }
                    v315[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_304;
                    }
                    v315[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_304;
                    }
                    v322 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    // goto LABEL_304;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_304;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_304;
                    }
                    v313.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    // goto LABEL_304;
                    if (Class.class == 0) {
                        // goto LABEL_304;
                    }
                    v327 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_304;
                    }
                    v327[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_304;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_304;
                    }
                    v327[1] = Long.TYPE;
                    v327[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_304;
                    }
                    v336 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_304;
                    }
                    v338 = new Object[3];
                    v338[0] = v313;
                    v338[1] = "\u00c1";
                    v338[2] = v336;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_304;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_304;
                    }
                    v378 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_304;
                    }
                    v378 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    v264 = NewGlobalRef(v378);
                    // label LABEL_338:
                    v378 = sub_46EF4360ED20(a1, 20217, v264);
                }
                // goto LABEL_290;
                v283 = env;
                v359 = NativeSupport.raw(a1, 3, Object.class, 0, v284);
                v359[0] = v199;
                v359[1] = "\u00c1";
                v359[2] = v294;
                v378 = InternalUtil.invokeMethodHandle();
                v378 = InternalUtil.spreadOf();
                v365 = NewGlobalRef(v378);
                v378 = sub_46EF4360ED20(a1, 20216, v365);
                // goto LABEL_165;
                // goto LABEL_283;
                v295 = NativeSupport.raw(a1);
                // goto LABEL_368;
            }
            if (v295 == 0) {
                v379 = 0;
                if (v27 == 0) {
                    // goto LABEL_160;
                }
                // label LABEL_56:
                v379 = 0;
                if (((int)(NativeSupport.raw(20220, v378))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_304;
                    }
                    if (lookup == 0) {
                        // goto LABEL_304;
                    }
                    v51 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    // goto LABEL_304;
                    if (Class.class == 0) {
                        // goto LABEL_304;
                    }
                    v53 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_304;
                    }
                    v53[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_304;
                    }
                    v53[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_304;
                    }
                    v53[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_304;
                    }
                    v59 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    // goto LABEL_304;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_304;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_304;
                    }
                    v51.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    // goto LABEL_304;
                    if (Class.class == 0) {
                        // goto LABEL_304;
                    }
                    v65 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_304;
                    }
                    v65[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_304;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_304;
                    }
                    v65[1] = Long.TYPE;
                    v65[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_304;
                    }
                    v74 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_304;
                    }
                    v76 = new Object[3];
                    v76[0] = v51;
                    v76[1] = "\u00f3";
                    v76[2] = v74;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_304;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_304;
                    }
                    v378 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_304;
                    }
                    v378 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_304;
                    }
                    v82 = NewGlobalRef(v378);
                    v378 = sub_46EF4360ED20(a1, 20220, v82);
                }
                if (Object.class == 0) {
                    // goto LABEL_304;
                }
                v84 = new Object[3];
                v84[0] = v379;
                if (Long.class == 0) {
                    // goto LABEL_304;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_304;
                }
                v89 = Long.valueOf();
                v84[1] = v89;
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                v90 = Long.valueOf();
                v84[2] = v90;
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_304;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_304;
                }
                v94 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                if (Object.class == 0) {
                    // goto LABEL_304;
                }
                // goto LABEL_304;
                v381 = 1;
                if (v94 == 0) {
                    // goto LABEL_301;
                }
                v94[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                if (Long.class == 0) {
                    // goto LABEL_304;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_304;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                v101 = Long.valueOf(v94);
                v94[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                if (sS.class == 0) {
                    // goto LABEL_304;
                }
                if (self.i == 0) {
                    // goto LABEL_304;
                }
                if (self == 0) {
                    // goto LABEL_301;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                v103 = v379 + ((int)(self.i(v94)));
                // label LABEL_107:
                // goto LABEL_108;
            }
            v46 = v27 instanceof AG;
            v379 = v46 != 0;
            if (v27 == 0) {
                // goto LABEL_160;
            }
            if (v46 == 0) {
                // goto LABEL_56;
            }
            if (AG.class == 0) {
                // goto LABEL_304;
            }
            if ((v379 instanceof AG) == 0) {
                // goto LABEL_157;
            }
            if (v15 <= 0x32DDD3A6E8313179) {
                break;
            }
            // label LABEL_108:
            if (0 >= 0xFF) {
            } else {
                v104 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_304;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_181;
        }
        // goto LABEL_181;
        if (v379 == 0) {
            // goto LABEL_179;
        }
        v379[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        if (Long.class == 0) {
            // goto LABEL_181;
        }
        if (Long.class == 0) {
            // goto LABEL_181;
        }
        v113 = env;
        if (Long.valueOf == 0) {
            v175 = NativeSupport.raw(a1);
            // goto LABEL_182;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        v114 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        v392[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        if (sS.class == 0) {
            // goto LABEL_181;
        }
        if (self.b == 0) {
            // goto LABEL_181;
        }
        v379 = self.b(v392);
        if (NativeSupport.hasException()) {
            // goto LABEL_181;
        }
        if (v15 > 0) {
            v40 = (((int)v379) == 0) - 1;
            // goto LABEL_56;
        }
        // goto LABEL_107;
        // label LABEL_179:
        v174 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_181:
            v175 = NativeSupport.exceptionOccurred();
        } else {
            v175 = NativeSupport.raw(a1);
        }
        // label LABEL_182:
        v157 = env;
        if (Pl.class == 0) {
            // goto LABEL_198;
        }
        if ((NativeSupport.raw(a1, v175, Pl.class)) == 0) {
            v193 = v175 instanceof Pl;
            // goto LABEL_234;
        }
        if (((int)(NativeSupport.raw(20218, v378))) != 0) {
            // goto LABEL_185;
        }
        if (Object.class == 0) {
            // goto LABEL_204;
        }
        if (lookup == 0) {
            // goto LABEL_204;
        }
        v195 = Object.lookup();
        // goto LABEL_204;
        v180 = env;
        if (Class.class == 0) {
            // goto LABEL_231;
        }
        v202 = NativeSupport.raw(a1, 3, Class.class, 0);
        v180 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
        v180 = env;
        if (String.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v202, 1, String.class);
        v180 = env;
        if (MethodType.class == 0) {
            // goto LABEL_231;
        }
        NativeSupport.raw(a1, v202, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_204;
        }
        v209 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        // goto LABEL_204;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_204;
        }
        v211 = env;
        if (self.findStatic == 0) {
            v196 = NativeSupport.raw(a1);
            // goto LABEL_232;
        }
        v371 = NativeSupport.raw(a1, "a");
        v195.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_204;
        }
        if (Pl.class == 0) {
            // goto LABEL_343;
        }
        v217 = env;
        if (Class.class == 0) {
            // goto LABEL_357;
        }
        v218 = NativeSupport.raw(a1, 3, Class.class, 0, v371, v209, MethodHandles.Lookup.class, v378);
        v217 = env;
        if (Object.class == 0) {
            // goto LABEL_357;
        }
        NativeSupport.raw(a1, v218, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        v223 = env;
        if (Long.TYPE != 0) {
            v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v218[1] = v225;
            v218[2] = Long.TYPE;
            // label LABEL_230:
            // goto LABEL_358;
            v217 = env;
            v349 = NativeSupport.raw(a1, 3, Object.class, 0, v218);
            v349[0] = v195;
            v349[1] = "\u00c1";
            v349[2] = v228;
            if (InternalUtil.class == 0) {
                // goto LABEL_230;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_230;
            }
            v378 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_230;
            }
            v378 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v355 = NewGlobalRef(v378);
            v378 = sub_46EF4360ED20(a1, 20218, v355);
            // label LABEL_185:
            v180 = env;
            v181 = NativeSupport.raw(a1, 3, Object.class, 0);
            v181[0] = v175;
            v187 = Long.valueOf();
            v181[1] = v187;
            v188 = Long.valueOf();
            v181[2] = v188;
            v192 = InternalUtil.invokeSpread();
            if (v192 != 0) {
                Throw();
                // goto LABEL_204;
            }
            v345 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_204;
            v196 = NativeSupport.raw(a1);
            // label LABEL_232:
            v231 = env;
            v193 = NativeSupport.raw(a1, v196, Pl.class);
            // label LABEL_234:
            if (v193 != 0) {
                // goto LABEL_236;
            }
            // label LABEL_308:
            v309 = env;
            // label LABEL_309:
            NativeSupport.raw(a1);
            // goto LABEL_304;
            // label LABEL_307:
            NativeSupport.raw(a1);
            // goto LABEL_308;
            // label LABEL_204:
            v196 = NativeSupport.exceptionOccurred();
            // goto LABEL_232;
            // label LABEL_231:
            v196 = NativeSupport.raw(a1);
            // goto LABEL_232;
            // label LABEL_357:
            v229 = NativeSupport.raw(a1);
        } else {
            v229 = NativeSupport.raw(a1);
        }
        // label LABEL_358:
        if ((v229 instanceof Pl) == 0) {
            // label LABEL_370:
            v309 = env;
            // goto LABEL_309;
        }
        // label LABEL_236:
        if (((int)(NativeSupport.raw(20219, v378))) != 0) {
            // label LABEL_290:
            v298 = new Object[3];
            v298[0] = v229;
            v303 = Long.valueOf();
            v298[1] = v303;
            v304 = Long.valueOf();
            v298[2] = v304;
            v308 = InternalUtil.invokeSpread();
            if (v308 == 0) {
                // goto LABEL_301;
            }
            v309 = env;
            // goto LABEL_309;
            // goto LABEL_304;
        }
        v233 = Object.lookup();
        v235 = new Class[3];
        v235[0] = MethodHandles.Lookup.class;
        v235[1] = String.class;
        v235[2] = MethodType.class;
        v242 = MethodType.methodType();
        v233.findStatic();
        v247 = new Class[3];
        v247[0] = Object.class;
        v247[1] = Long.TYPE;
        v247[2] = Long.TYPE;
        v256 = MethodType.methodType();
        v258 = new Object[3];
        v258[0] = v233;
        v258[1] = "\u00c1";
        v258[2] = v256;
        v378 = InternalUtil.invokeMethodHandle();
        v378 = InternalUtil.spreadOf();
        v264 = NewGlobalRef(v378);
        // goto LABEL_338;
        // label LABEL_304:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef401bba70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean b(Object[] arg0) {
            byte v7;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v58;
            long v60;
            long v65;
            long v66;
            long v70;
            long v76;
            long v78;
            long v84;
            long v89;
            long v98;
            long v100;
            long v106;
            long v108;
            long v113;
            long v114;
            long v118;
            int v127;
            long v132;
            long v134;
            long v141;
            long v145;
            long v154;
            long v156;
            long v162;
            long v164;
            long v169;
            long v170;
            long v174;
            int v176;
            long v184;
            long v186;
            long v188;
            long v195;
            long v202;
            long v211;
            long v213;
            long v219;
            long v221;
            long v226;
            long v227;
            long v231;
            int v237;
            long v250;
            long v252;
            long v259;
            long v264;
            long v270;
            long v273;
            long v275;
            long v281;
            long v283;
            long v285;
            long v292;
            long v300;
            long v301;
            long v307;
            long v310;
            long v311;
            long v315;
            long v317;
            long v319;
            long v326;
            long v334;
            long v341;
            long v344;
            long v346;
            long v352;
            long v354;
            long v359;
            long v360;
            long v364;
            int v366;
            long v374;
            long v376;
            long v383;
            long v388;
            long v398;
            long v400;
            long v406;
            long v408;
            long v413;
            long v414;
            long v418;
            long v420;
            long v422;
            long v429;
            long v434;
            long v444;
            long v446;
            long v450;
            long v452;
            long v457;
            long v458;
            long v462;
            long v465;
            long v467;
            long v473;
            long v478;
            long v487;
            long v489;
            long v493;
            long v495;
            long v497;
            long v503;
            long v507;
            long v516;
            long v518;
            long v524;
            long v528;
            long v530;
            long v532;
            long v539;
            long v541;
            long v545;
            long v551;
            long v553;
            long v556;
            long v558;
            long v564;
            long v566;
            long v572;
            long v573;
            long v577;
            long v579;
            long v581;
            long v588;
            long v593;
            long v600;
            long v603;
            long v605;
            long v611;
            long v613;
            long v619;
            long v620;
            long v624;
            long v627;
            long v633;
            long v635;
            long v637;
            long v644;
            long v649;
            long v658;
            long v660;
            long v666;
            long v668;
            long v673;
            long v674;
            long v678;
            long v694;
            long v696;
            long v702;
            long v703;
            long v704;
            long v705;
            long v706;
            boolean v708;
            long v709;
            long v710;
            long v715;
            long v717;
            long v720;

        v704.m256i_i64[0] = arg0;
        v704.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_421;
        }
        if (arg0.length <= 0) {
            // label LABEL_235:
            // goto LABEL_422;
        }
        v704.m256i_i64[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_424;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_237:
            // goto LABEL_422;
        }
        if (Long.class == 0) {
            // goto LABEL_424;
        }
        if (self.longValue == 0) {
            // goto LABEL_424;
        }
        if (v704.m256i_i64[0] == 0) {
            // goto LABEL_421;
        }
        v704.m256i_i64[0] = v704.m256i_i64[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v704.m256i_i64[0] = arg0;
        v704.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // label LABEL_421:
            // label LABEL_422:
            if (NullPointerException.class == 0) {
                // goto LABEL_424;
            }
            // goto LABEL_423;
        }
        if ((v704.m256i_i32[2] >= arg0.length) || (v704.m256i_i32[2] < 0)) {
            // goto LABEL_235;
        }
        v704.m256i_i64[0] = arg0[length];
        if (AG.class == 0) {
            // goto LABEL_424;
        }
        if ((v704.m256i_i64[0] instanceof AG) == 0) {
            // goto LABEL_238;
        }
        if (sS.class == 0) {
            // goto LABEL_424;
        }
        if (sS.a == 0) {
            // goto LABEL_424;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v17 = sS.a ^ v704.m256i_i64[0];
        v704.m256i_i64[1] = 0x510EA675F29E;
        v704.m256i_i64[0] = v17;
        if (((int)(NativeSupport.raw(20224, v702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            if (lookup == 0) {
                // goto LABEL_424;
            }
            v250 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v252 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            v252[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_424;
            }
            v252[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v252[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_424;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            if (self.findStatic == 0) {
                // goto LABEL_424;
            }
            v706 = v250.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v264 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_424;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_424;
            }
            v270 = GetStaticObjectField(Long.class);
            v264[0] = v270;
            v264[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v275 = new Object[3];
            v275[0] = v250;
            v275[1] = "\u00c1";
            v275[2] = v273;
            if (InternalUtil.class == 0) {
                // goto LABEL_424;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v281 = NewGlobalRef(v702);
            v702 = sub_46EF4360ED20(a1, 20224, v281);
        }
        if (Object.class == 0) {
            // goto LABEL_424;
        }
        v19 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_424;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_424;
        }
        v24 = Long.valueOf();
        v19[0] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v25 = Long.valueOf();
        v19[1] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_424;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_424;
        }
        v29 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v704.m256i_i64[0] = v704.m256i_i64[0];
        v704.m256i_i64[1] = 0xEBAFCD4AA1AB86F6;
        v704.m256i_i64[2] = v17;
        if (((int)(NativeSupport.raw(20225, v702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            if (lookup == 0) {
                // goto LABEL_424;
            }
            v283 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v285 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            v285[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_424;
            }
            v285[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v285[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_424;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (sS.class == 0) {
                // goto LABEL_424;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            if (self.findStatic == 0) {
                // goto LABEL_424;
            }
            v283.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v300 = new Class[3];
            v301 = env;
            NativeSupport.raw(a1, v300, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_424;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_424;
            }
            v307 = GetStaticObjectField(Long.class);
            v300[1] = v307;
            v300[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v310 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v311 = new Object[3];
            v311[0] = v283;
            v311[1] = "\u00f3";
            v311[2] = v310;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v315 = NewGlobalRef(v702);
            v702 = sub_46EF4360ED20(a1, 20225, v315);
        }
        if (Object.class == 0) {
            // goto LABEL_424;
        }
        v31 = new Object[3];
        v31[0] = v704.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_424;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_424;
        }
        v36 = Long.valueOf();
        v31[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v37 = Long.valueOf();
        v31[2] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_424;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_424;
        }
        v41 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v704.m256i_i64[0] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (fv.class == 0) {
            // goto LABEL_424;
        }
        if ((v704.m256i_i64[0] instanceof fv) == 0) {
            // label LABEL_238:
            // goto LABEL_237;
        }
        v704.m256i_i64[0] = 0xEBA20C30A7329AE9;
        v704.m256i_i64[1] = v17;
        if (((int)(NativeSupport.raw(20226, v702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            if (lookup == 0) {
                // goto LABEL_424;
            }
            v317 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v319 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            v319[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_424;
            }
            v319[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v319[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_424;
            }
            v326 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            if (self.findStatic == 0) {
                // goto LABEL_424;
            }
            v317.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (Boolean.class == 0) {
                // goto LABEL_424;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_424;
            }
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v334 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v334[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_424;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_424;
            }
            v341 = GetStaticObjectField(Long.class);
            v334[1] = v341;
            v334[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v344 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v346 = new Object[3];
            v346[0] = v317;
            v346[1] = "\u00f3";
            v346[2] = v344;
            if (InternalUtil.class == 0) {
                // goto LABEL_424;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v352 = NewGlobalRef(v702);
            v702 = sub_46EF4360ED20(a1, 20226, v352);
        }
        if (Object.class == 0) {
            // goto LABEL_424;
        }
        v44 = new Object[3];
        v44[0] = v704.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_424;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_424;
        }
        v49 = Long.valueOf();
        v44[1] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v50 = Long.valueOf();
        v44[2] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_424;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_424;
        }
        v54 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (Boolean.class == 0) {
            // goto LABEL_424;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_424;
        }
        v703 = (int)(v54.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v56 = v17 ^ 0x510EA675F29E;
        if (((int)v703) == 0) {
            v704.m256i_i64[0] = v704.m256i_i64[0];
            v704.m256i_i64[1] = 0xEBA01B6654D98DED;
            v704.m256i_i64[2] = v17;
            if (((int)(NativeSupport.raw(20227, v702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_424;
                }
                if (lookup == 0) {
                    // goto LABEL_424;
                }
                v465 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                // goto LABEL_424;
                if (Class.class == 0) {
                    // goto LABEL_424;
                }
                v467 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_424;
                }
                v467[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_424;
                }
                v467[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_424;
                }
                v467[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_424;
                }
                v473 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                // goto LABEL_424;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_424;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_424;
                }
                v709 = v465.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                // goto LABEL_424;
                if (Class.class == 0) {
                    // goto LABEL_424;
                }
                v478 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_424;
                }
                v478[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_424;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_424;
                }
                v478[1] = Long.TYPE;
                v478[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_424;
                }
                v487 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                if (Object.class == 0) {
                    // goto LABEL_424;
                }
                v489 = new Object[3];
                v489[0] = v465;
                v489[1] = "\u00f3";
                v489[2] = v487;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_424;
                }
                v702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_424;
                }
                v702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                v493 = NewGlobalRef(v702);
                v702 = sub_46EF4360ED20(a1, 20227, v493);
            }
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v354 = new Object[3];
            v354[0] = v704.m256i_i64[0];
            if (Long.class == 0) {
                // goto LABEL_424;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_424;
            }
            v359 = Long.valueOf();
            v354[1] = v359;
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v360 = Long.valueOf();
            v354[2] = v360;
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_424;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_424;
            }
            v364 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v704.m256i_i64[0] = v364;
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v704.m256i_i64[1] = v56;
            *(v704.m256i_u64[1]) = *v704.m256i_i8;
            v704.m256i_i64[0] = v704.m256i_i64[2];
            v704.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v704.m256i_i64[2] = new Object[v704.m256i_u32[4]];
            if (v704.m256i_i64[2] == 0) {
                // goto LABEL_424;
            }
            *(v704.m256i_u64[2]) = *(v704.m256i_u64[1]);
            v366 = *(v704.m256i_u64[2]);
            v704.m256i_i64[1] = v704.m256i_i64[3];
            v704.m256i_i64[2] = v704.m256i_i64[3];
            v705 = 1;
            v704.m256i_i64[3] = v705;
            if (v704.m256i_i64[1] != 0) {
                *((v366) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                *(v704.m256i_u64[1]) = *v704.m256i_i8;
                v704.m256i_i64[0] = v704.m256i_i64[2];
                *(v704.m256i_u64[2]) = *(v704.m256i_u64[1]);
                v704.m256i_i64[1] = v704.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_424;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_424;
                }
                v704.m256i_i64[2] = Long.valueOf(v704.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                v704.m256i_i32[6] = 0;
                v704.m256i_i64[2] = v704.m256i_i64[3];
                v704.m256i_i64[3] = v704.m256i_i64[2];
                v704.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                if (sS.class == 0) {
                    // goto LABEL_424;
                }
                if (self.T == 0) {
                    // goto LABEL_424;
                }
                v703 = self.T(v704);
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                v704.m256i_i64[0] = v17;
                if ((v17 < 0) || (, v29 != 0)) {
                    if (v703 == 0) {
                        v703 = 0;
                        if (0 == 0) {
                            return false;
                        }
                        // label LABEL_575:
                        PopLocalFrame(0);
                        return false;
                    }
                    v704.m256i_i64[0] = v704.m256i_i64[0];
                    v704.m256i_i64[1] = v703;
                    v704.m256i_i64[2] = 0xEBA0BDA40663A291;
                    v704.m256i_i64[3] = v17;
                    if (((int)(NativeSupport.raw(20233, v702))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_424;
                        }
                        if (lookup == 0) {
                            // goto LABEL_424;
                        }
                        v374 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        // goto LABEL_424;
                        if (Class.class == 0) {
                            // goto LABEL_424;
                        }
                        v376 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_424;
                        }
                        v376[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_424;
                        }
                        v376[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_424;
                        }
                        v376[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_424;
                        }
                        v383 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        // goto LABEL_424;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_424;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_424;
                        }
                        v374.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        // goto LABEL_424;
                        if (Class.class == 0) {
                            // goto LABEL_424;
                        }
                        v388 = new Class[4];
                        if (Object.class == 0) {
                            // goto LABEL_424;
                        }
                        v388[0] = Object.class;
                        v388[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_424;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_424;
                        }
                        v388[2] = Long.TYPE;
                        v388[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_424;
                        }
                        v398 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_424;
                        }
                        v400 = new Object[3];
                        v400[0] = v374;
                        v400[1] = "\u00f3";
                        v400[2] = v398;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_424;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_424;
                        }
                        v702 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_424;
                        }
                        v702 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        v406 = NewGlobalRef(v702);
                        v702 = sub_46EF4360ED20(a1, 20233, v406);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_424;
                    }
                    v408 = new Object[4];
                    v408[0] = v704.m256i_i64[0];
                    v408[1] = v704.m256i_i64[1];
                    if (Long.class == 0) {
                        // goto LABEL_424;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_424;
                    }
                    v413 = Long.valueOf();
                    v408[2] = v413;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    v414 = Long.valueOf();
                    v408[3] = v414;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_424;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_424;
                    }
                    v418 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    v704.m256i_i64[0] = v418;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    v704.m256i_i64[1] = 0xEBA2D5E35696C8CF;
                    v704.m256i_i64[2] = v17;
                    if (((int)(NativeSupport.raw(20235, v702))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_424;
                        }
                        if (lookup == 0) {
                            // goto LABEL_424;
                        }
                        v420 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        // goto LABEL_424;
                        if (Class.class == 0) {
                            // goto LABEL_424;
                        }
                        v422 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_424;
                        }
                        v422[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_424;
                        }
                        v422[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_424;
                        }
                        v422[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_424;
                        }
                        v429 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        // goto LABEL_424;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_424;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_424;
                        }
                        v709 = v420.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        // goto LABEL_424;
                        if (Class.class == 0) {
                            // goto LABEL_424;
                        }
                        v434 = new Class[4];
                        if (Object.class == 0) {
                            // goto LABEL_424;
                        }
                        v434[0] = Object.class;
                        v434[1] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_424;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_424;
                        }
                        v434[2] = Long.TYPE;
                        v434[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_424;
                        }
                        v444 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_424;
                        }
                        v446 = new Object[3];
                        v446[0] = v420;
                        v446[1] = "\u00f3";
                        v446[2] = v444;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_424;
                        }
                        v702 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_424;
                        }
                        v702 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_424;
                        }
                        v450 = NewGlobalRef(v702);
                        v702 = sub_46EF4360ED20(a1, 20235, v450);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_424;
                    }
                    v452 = new Object[4];
                    v452[0] = v704.m256i_i64[0];
                    v452[1] = v704.m256i_i64[0];
                    if (Long.class == 0) {
                        // goto LABEL_424;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_424;
                    }
                    v457 = Long.valueOf();
                    v452[2] = v457;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    v458 = Long.valueOf();
                    v452[3] = v458;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_424;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_424;
                    }
                    v462 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                }
                v703 = 1;
                if (0 == 0) {
                    return false;
                }
                // goto LABEL_575;
            }
            // goto LABEL_421;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_424;
        }
        v58 = new ArrayList();
        if (v58 == 0) {
            // goto LABEL_424;
        }
        v704.m256i_i64[0] = v58;
        v704.m256i_i64[1] = v704.m256i_i64[0];
        v704.m256i_i64[2] = 0xEBAF21BB44374733;
        v704.m256i_i64[3] = v17;
        if (((int)(NativeSupport.raw(20237, v702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            if (lookup == 0) {
                // goto LABEL_424;
            }
            v495 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v497 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            v497[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_424;
            }
            v497[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v497[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_424;
            }
            v503 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            if (self.findStatic == 0) {
                // goto LABEL_424;
            }
            v710 = v495.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v507 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v507[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_424;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_424;
            }
            v507[1] = Long.TYPE;
            v507[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v516 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v518 = new Object[3];
            v518[0] = v495;
            v518[1] = "\u00f3";
            v518[2] = v516;
            if (InternalUtil.class == 0) {
                // goto LABEL_424;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v524 = NewGlobalRef(v702);
            v702 = sub_46EF4360ED20(a1, 20237, v524);
        }
        if (Object.class == 0) {
            // goto LABEL_424;
        }
        v60 = new Object[3];
        v60[0] = v704.m256i_i64[1];
        if (Long.class == 0) {
            // goto LABEL_424;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_424;
        }
        v65 = Long.valueOf();
        v60[1] = v65;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v66 = Long.valueOf();
        v60[2] = v66;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_424;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_424;
        }
        v70 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v704.m256i_i64[1] = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (List.class == 0) {
            // goto LABEL_424;
        }
        if (self.size == 0) {
            // goto LABEL_424;
        }
        if (v704.m256i_i64[1] == 0) {
            // goto LABEL_627;
        }
        v704.m256i_i32[2] = v704.m256i_i64[1].size();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_424;
        }
        if (self. >= init>) {
            // goto LABEL_424;
        }
        if (v704.m256i_i64[0] == 0) {
            // goto LABEL_627;
        }
        super.<init>(v704.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v704.m256i_i64[0] = 0xEBAF21BB44374733;
        v704.m256i_i64[1] = v17;
        if (((int)(NativeSupport.raw(20238, v702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            if (lookup == 0) {
                // goto LABEL_424;
            }
            v76 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v78 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            v78[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_424;
            }
            v78[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v78[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_424;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            if (self.findStatic == 0) {
                // goto LABEL_424;
            }
            v715 = v76.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v89 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v89[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_424;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_424;
            }
            v89[1] = Long.TYPE;
            v89[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v98 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v100 = new Object[3];
            v100[0] = v76;
            v100[1] = "\u00f3";
            v100[2] = v98;
            if (InternalUtil.class == 0) {
                // goto LABEL_424;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v106 = NewGlobalRef(v702);
            v702 = sub_46EF4360ED20(a1, 20238, v106);
        }
        if (Object.class == 0) {
            // goto LABEL_424;
        }
        v108 = new Object[3];
        v108[0] = v704.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_424;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_424;
        }
        v113 = Long.valueOf();
        v108[1] = v113;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v114 = Long.valueOf();
        v108[2] = v114;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_424;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_424;
        }
        v118 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (List.class == 0) {
            // goto LABEL_424;
        }
        if (self.iterator == 0) {
            // goto LABEL_424;
        }
        if (v118 == 0) {
            // label LABEL_627:
            // label LABEL_628:
            if (NullPointerException.class == 0) {
                // goto LABEL_424;
            }
            // label LABEL_423:
            // goto LABEL_424;
        }
        v703 = v118.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (Iterator.class == 0) {
            // goto LABEL_424;
        }
        while (1) {
            v709 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_424;
            }
            if (v703 == 0) {
                // goto LABEL_627;
            }
            v703 = (int)(v703.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (((int)v703) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_424;
            }
            if (v703 == 0) {
                // goto LABEL_627;
            }
            v703 = v703.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (Q2.class == 0) {
                // goto LABEL_424;
            }
            if ((v703 instanceof Q2) == 0) {
                // goto LABEL_628;
            }
            if (v29 == 0) {
                // goto LABEL_570;
            }
            v704.m256i_i64[0] = v703;
            v704.m256i_i64[1] = 0xEBAE3B116150C919;
            v704.m256i_i64[2] = v17;
            if (((int)(NativeSupport.raw(20240, v702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_424;
                }
                if (lookup == 0) {
                    // goto LABEL_424;
                }
                v132 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                // goto LABEL_424;
                if (Class.class == 0) {
                    // goto LABEL_424;
                }
                v134 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_424;
                }
                v134[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_424;
                }
                v134[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_424;
                }
                v134[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_424;
                }
                v141 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                // goto LABEL_424;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_424;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_424;
                }
                v717 = v132.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                // goto LABEL_424;
                if (Class.class == 0) {
                    // goto LABEL_424;
                }
                v145 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_424;
                }
                v145[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_424;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_424;
                }
                v145[1] = Long.TYPE;
                v145[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_424;
                }
                v154 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                if (Object.class == 0) {
                    // goto LABEL_424;
                }
                v156 = new Object[3];
                v156[0] = v132;
                v156[1] = "\u00f3";
                v156[2] = v154;
                if (InternalUtil.class == 0) {
                    // goto LABEL_424;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_424;
                }
                v702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_424;
                }
                v702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                v162 = NewGlobalRef(v702);
                v702 = sub_46EF4360ED20(a1, 20240, v162);
            }
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v164 = new Object[3];
            v164[0] = v704.m256i_i64[0];
            if (Long.class == 0) {
                // goto LABEL_424;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_424;
            }
            v169 = Long.valueOf();
            v164[1] = v169;
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v170 = Long.valueOf();
            v164[2] = v170;
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_424;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_424;
            }
            v174 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v704.m256i_i64[0] = v174;
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v704.m256i_i64[1] = v56;
            *(v704.m256i_u64[1]) = *v704.m256i_i8;
            v704.m256i_i64[0] = v704.m256i_i64[2];
            v704.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v704.m256i_i64[2] = new Object[v704.m256i_u32[4]];
            if (v704.m256i_i64[2] == 0) {
                // goto LABEL_424;
            }
            *(v704.m256i_u64[2]) = *(v704.m256i_u64[1]);
            v176 = *(v704.m256i_u64[2]);
            v704.m256i_i64[1] = v704.m256i_i64[3];
            v704.m256i_i64[2] = v704.m256i_i64[3];
            v705 = 1;
            v704.m256i_i64[3] = v705;
            if (v704.m256i_i64[1] == 0) {
                // goto LABEL_627;
            }
            *((v176) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            *(v704.m256i_u64[1]) = *v704.m256i_i8;
            v704.m256i_i64[0] = v704.m256i_i64[2];
            *(v704.m256i_u64[2]) = *(v704.m256i_u64[1]);
            v704.m256i_i64[1] = v704.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_424;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_424;
            }
            v704.m256i_i64[2] = Long.valueOf(v704.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v704.m256i_i32[6] = 0;
            v704.m256i_i64[2] = v704.m256i_i64[3];
            v704.m256i_i64[3] = v704.m256i_i64[2];
            v704.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (sS.class == 0) {
                // goto LABEL_424;
            }
            if (self.T == 0) {
                // goto LABEL_424;
            }
            if (v709 == 0) {
                // goto LABEL_627;
            }
            v703 = v709.T(v704);
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v704.m256i_i64[0] = v703;
            v708 = v703 != 0;
            if (v703 != 0) {
                if (Q2.class == 0) {
                    // goto LABEL_424;
                }
                v184 = new Q2();
                v704.m256i_i64[0] = v184;
                if (v184 == 0) {
                    // goto LABEL_424;
                }
                v704.m256i_i64[1] = v184;
                v704.m256i_i64[2] = v703;
                v704.m256i_i64[3] = 0xEBA2A06664CDCF7B;
                if (((int)(NativeSupport.raw(20245, v702))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_424;
                    }
                    if (lookup == 0) {
                        // goto LABEL_424;
                    }
                    v186 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    // goto LABEL_424;
                    if (Class.class == 0) {
                        // goto LABEL_424;
                    }
                    v188 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_424;
                    }
                    v188[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_424;
                    }
                    v188[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_424;
                    }
                    v188[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_424;
                    }
                    v195 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    // goto LABEL_424;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_424;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_424;
                    }
                    v720 = v186.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    if (Float.class == 0) {
                        // goto LABEL_424;
                    }
                    if (Float.TYPE == 0) {
                        // goto LABEL_424;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_424;
                    }
                    v202 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_424;
                    }
                    v202[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_424;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_424;
                    }
                    v202[1] = Long.TYPE;
                    v202[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_424;
                    }
                    v211 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_424;
                    }
                    v213 = new Object[3];
                    v213[0] = v186;
                    v213[1] = "\u00f3";
                    v213[2] = v211;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_424;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_424;
                    }
                    v702 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_424;
                    }
                    v702 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_424;
                    }
                    v219 = NewGlobalRef(v702);
                    v702 = sub_46EF4360ED20(a1, 20245, v219);
                }
                if (Object.class == 0) {
                    // goto LABEL_424;
                }
                v221 = new Object[3];
                v221[0] = v704.m256i_i64[2];
                if (Long.class == 0) {
                    // goto LABEL_424;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_424;
                }
                v226 = Long.valueOf();
                v221[1] = v226;
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                v227 = Long.valueOf();
                v221[2] = v227;
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_424;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_424;
                }
                v231 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                if (Float.class == 0) {
                    // goto LABEL_424;
                }
                if (self.floatValue == 0) {
                    // goto LABEL_424;
                }
                v704.m256i_i32[4] = v231.floatValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
                v704.m256i_i64[3] = v703;
                if (Q2.class == 0) {
                    // goto LABEL_424;
                }
                if (self. >= init>) {
                    // goto LABEL_424;
                }
                if (v704.m256i_i64[1] == 0) {
                    // goto LABEL_627;
                }
                super.<init>(v704.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_424;
                }
            } else {
                v704.m256i_i64[0] = v703;
            }
            if (List.class == 0) {
                // goto LABEL_424;
            }
            if (self.add == 0) {
                // goto LABEL_424;
            }
            if (v58 == 0) {
                // goto LABEL_423;
                // goto LABEL_424;
            }
            v703 = v58.add(v704);
            if (0 >= 0xFF) {
            } else {
                v237 = 0 + 1;
            }
            v127 = v708 | ((int)v709);
            continue;
            // goto LABEL_424;
        }
        v704.m256i_i64[0] = 1;
        if (v17 <= 0) {
            // label LABEL_570:
            // label LABEL_578:
            v703 = v709;
            // goto LABEL_579;
        }
        v703 = v709;
        v704.m256i_i64[0] = v704.m256i_i64[0];
        if (v704.m256i_i64[0] == 0) {
            // label LABEL_579:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return false;
        }
        if (((int)v709) == 0) {
            // goto LABEL_578;
        }
        v704.m256i_i64[0] = v704.m256i_i64[0];
        v704.m256i_i64[1] = v704.m256i_i64[0];
        if (List.class == 0) {
            // goto LABEL_569;
        }
        if (List.class == 0) {
            // goto LABEL_569;
        }
        v528 = env;
        if (List.copyOf == 0) {
            // goto LABEL_584;
        }
        v704.m256i_i64[1] = NativeSupport.raw(a1, List.class, List.copyOf, v704.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        v704.m256i_i64[2] = 0xEBA0448AA8127174;
        v704.m256i_i64[3] = v17;
        if (((int)(NativeSupport.raw(20262, v702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_569;
            }
            if (lookup == 0) {
                // goto LABEL_569;
            }
            v530 = Object.lookup();
            // goto LABEL_569;
            v528 = env;
            if (Class.class == 0) {
                // goto LABEL_584;
            }
            v532 = NativeSupport.raw(a1, 3, Class.class, 0);
            v528 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_584;
            }
            NativeSupport.raw(a1, v532, 0, MethodHandles.Lookup.class);
            v528 = env;
            if (String.class == 0) {
                // goto LABEL_584;
            }
            NativeSupport.raw(a1, v532, 1, String.class);
            v528 = env;
            if (MethodType.class == 0) {
                // goto LABEL_584;
            }
            NativeSupport.raw(a1, v532, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_569;
            }
            v539 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_569;
            }
            // goto LABEL_569;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_569;
            }
            v541 = env;
            if (self.findStatic == 0) {
                // goto LABEL_582;
            }
            v694 = NativeSupport.raw(a1, "a");
            v530.findStatic();
            // goto LABEL_569;
            v528 = env;
            if (Class.class == 0) {
                // goto LABEL_584;
            }
            v545 = NativeSupport.raw(a1, 4, Class.class, 0, v694, v539, MethodHandles.Lookup.class);
            v528 = env;
            if (Object.class == 0) {
                // goto LABEL_584;
            }
            NativeSupport.raw(a1, v545, 0, Object.class);
            v545[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_569;
            }
            v551 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_583;
            }
            v553 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v545[2] = v553;
            v545[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_569;
            }
            v556 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_569;
            }
            v528 = env;
            if (Object.class == 0) {
                // goto LABEL_584;
            }
            v558 = NativeSupport.raw(a1, 3, Object.class, 0, v545);
            v558[0] = v530;
            v558[1] = "\u00f3";
            v558[2] = v556;
            if (InternalUtil.class == 0) {
                // goto LABEL_569;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_569;
            }
            v702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_569;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_569;
            }
            v702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_569;
            }
            v564 = NewGlobalRef(v702);
            v702 = sub_46EF4360ED20(a1, 20262, v564);
        }
        v528 = env;
        v566 = NativeSupport.raw(a1, 4, Object.class, 0);
        v566[0] = v704.m256i_i64[0];
        v566[1] = v704.m256i_i64[1];
        if (Long.class == 0) {
            // goto LABEL_569;
        }
        if (Long.class == 0) {
            // goto LABEL_569;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_569;
        }
        v572 = Long.valueOf();
        v566[2] = v572;
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        v573 = Long.valueOf();
        v566[3] = v573;
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_569;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_569;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_569;
        }
        v577 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        v704.m256i_i64[0] = v577;
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        v704.m256i_i64[1] = 0xEBA2D5E35696C8CF;
        v704.m256i_i64[2] = v17;
        if (((int)(NativeSupport.raw(20267, v702))) != 0) {
            // goto LABEL_558;
        }
        if (Object.class == 0) {
            // goto LABEL_569;
        }
        if (lookup == 0) {
            // goto LABEL_569;
        }
        v579 = Object.lookup();
        // goto LABEL_569;
        v528 = env;
        v581 = NativeSupport.raw(a1, 3, Class.class, 0);
        v528 = env;
        NativeSupport.raw(a1, v581, 0, MethodHandles.Lookup.class);
        v528 = env;
        NativeSupport.raw(a1, v581, 1, String.class);
        v528 = env;
        NativeSupport.raw(a1, v581, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_569;
        }
        v588 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        // goto LABEL_569;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_569;
        }
        v541 = env;
        v696 = NativeSupport.raw(a1, "a");
        v579.findStatic();
        // goto LABEL_569;
        v528 = env;
        if (Class.class == 0) {
            // goto LABEL_584;
        }
        v593 = NativeSupport.raw(a1, 4, Class.class, 0, v696, v588, MethodHandles.Lookup.class);
        v528 = env;
        if (Object.class == 0) {
            // goto LABEL_584;
        }
        NativeSupport.raw(a1, v593, 0, Object.class);
        v593[1] = Object.class;
        v551 = env;
        v600 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v593[2] = v600;
        v593[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_569;
        }
        v603 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        v528 = env;
        v605 = NativeSupport.raw(a1, 3, Object.class, 0, v593);
        v605[0] = v579;
        v605[1] = "\u00f3";
        v605[2] = v603;
        if (InternalUtil.class == 0) {
            // goto LABEL_569;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_569;
        }
        v702 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_569;
        }
        v702 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        v611 = NewGlobalRef(v702);
        v702 = sub_46EF4360ED20(a1, 20267, v611);
        // label LABEL_558:
        v528 = env;
        v613 = NativeSupport.raw(a1, 4, Object.class, 0, v566);
        v613[0] = v704.m256i_i64[0];
        v613[1] = v704.m256i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_569;
        }
        if (Long.class == 0) {
            // goto LABEL_569;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_569;
        }
        v619 = Long.valueOf();
        v613[2] = v619;
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        v620 = Long.valueOf();
        v613[3] = v620;
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_569;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_569;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_569;
        }
        v624 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_569;
        }
        // goto LABEL_578;
        // goto LABEL_584;
        // goto LABEL_584;
        // label LABEL_583:
        v627 = NativeSupport.raw(a1);
        // goto LABEL_585;
        // label LABEL_569:
        v627 = NativeSupport.exceptionOccurred();
        // goto LABEL_585;
        // label LABEL_582:
        v627 = NativeSupport.raw(a1);
        // goto LABEL_585;
        // label LABEL_584:
        v627 = NativeSupport.raw(a1);
        // label LABEL_585:
        v633 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_631;
        }
        if ((NativeSupport.raw(a1, v627, Pl.class)) == 0) {
            // label LABEL_631:
            Throw(v627);
            // goto LABEL_424;
        }
        v704.m256i_i64[0] = 0xEBA111CEF4D1E346;
        v704.m256i_i64[1] = v17;
        if (((int)(NativeSupport.raw(20272, v702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            if (lookup == 0) {
                // goto LABEL_424;
            }
            v635 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v637 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            v637[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_424;
            }
            v637[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v637[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_424;
            }
            v644 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            if (self.findStatic == 0) {
                // goto LABEL_424;
            }
            v635.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (Class.class == 0) {
                // goto LABEL_424;
            }
            v649 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v649[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_424;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_424;
            }
            v649[1] = Long.TYPE;
            v649[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v658 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            v660 = new Object[3];
            v660[0] = v635;
            v660[1] = "\u00c1";
            v660[2] = v658;
            if (InternalUtil.class == 0) {
                // goto LABEL_424;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_424;
            }
            v702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v666 = NewGlobalRef(v702);
            v702 = sub_46EF4360ED20(a1, 20272, v666);
        }
        v668 = new Object[3];
        v668[0] = v627;
        v673 = Long.valueOf();
        v668[1] = v673;
        v674 = Long.valueOf();
        v668[2] = v674;
        v678 = InternalUtil.invokeSpread();
        if (v678 == 0) {
            // goto LABEL_627;
        }
        Throw();
        // label LABEL_424:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef401c3f10  (([Ljava/lang/Object;)La/od;)
    // lift confidence: low
    private od T(Object[] arg0) {
            byte v8;
            int v11;
            long v18;
            int v20;
            long v34;
            long v35;
            long v39;
            int v51;
            long v55;
            int v61;
            long v81;
            long v83;
            long v88;
            long v90;
            long v92;
            long v94;
            long v95;
            long v99;
            long v103;
            long v104;
            long v110;
            long v111;
            long v117;
            long v119;
            long v126;
            long v128;
            long v134;
            long v135;
            long v140;
            long v142;
            long v145;
            long v147;
            long v153;
            byte v154;
            long v157;
            long v163;
            long v164;
            long v168;
            double v170;
            long v172;
            long v174;
            long v175;
            long v178;
            long v182;
            long v184;
            long v188;
            long v193;
            long v194;
            long v199;
            long v202;
            long v204;
            long v210;
            long v212;
            long v216;
            long v222;
            long v223;
            long v227;
            long v228;
            long v230;
            long v231;
            long v233;
            long v235;
            long v237;
            long v244;
            long v252;
            long v258;
            long v261;
            long v263;
            long v269;
            long v273;
            long v278;
            long v279;
            long v283;
            long v286;
            long v288;
            long v295;
            long v300;
            long v309;
            long v311;
            long v317;
            long v320;
            long v323;
            long v325;
            long v330;
            long v331;
            long v332;
            long v333;
            long v334;
            long v335;
            long v336;
            long v338;

        v330.m256i_i64[0] = arg0;
        v330.m256i_i64[1] = arg0;
        v330.m256i_i32[4] = 0;
        if (arg0 == 0) {
            // goto LABEL_295;
        }
        if (arg0.length <= 0) {
            // goto LABEL_77;
        }
        v330.m256i_i64[1] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_79:
            // goto LABEL_296;
        }
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        if (self.longValue == 0) {
            // goto LABEL_298;
        }
        if (v330.m256i_i64[1] == 0) {
            // goto LABEL_295;
        }
        v330.m256i_i64[1] = v330.m256i_i64[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v11 = *v330.m256i_i8;
        v330.m256i_i64[1] = v330.m256i_i64[0];
        v330.m256i_i32[4] = 1;
        if (v330.m256i_i64[0] == 0) {
            // goto LABEL_295;
        }
        if ((v330.m256i_i32[4] >= v11.length) || (v330.m256i_i32[4] < 0)) {
            // label LABEL_77:
            // goto LABEL_296;
        }
        v330.m256i_i64[1] = v11[0];
        if (od.class == 0) {
            // goto LABEL_298;
        }
        if ((v330.m256i_i64[1] instanceof od) == 0) {
            // label LABEL_80:
            // goto LABEL_79;
        }
        if (sS.class == 0) {
            // goto LABEL_298;
        }
        if (sS.a == 0) {
            // goto LABEL_298;
        }
        v330.m256i_i64[0] = sS.a;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v18 = v330.m256i_i64[0] ^ (*((v11) + 1));
        v330.m256i_i64[2] = 0x3B7100000002;
        v330.m256i_i64[0] = (*((v11) + 1)) ^ 0x3B718CE48A18;
        v330.m256i_i64[1] = v330.m256i_i64[1];
        if (Object.class == 0) {
            // goto LABEL_298;
        }
        v330.m256i_i64[2] = new Object[v330.m256i_u32[4]];
        if (v330.m256i_i64[2] == 0) {
            // goto LABEL_298;
        }
        *(v330.m256i_u64[2]) = *(v330.m256i_u64[1]);
        v20 = *(v330.m256i_u64[2]);
        v330.m256i_i64[1] = v330.m256i_i64[3];
        v330.m256i_i64[2] = v330.m256i_i64[3];
        v331 = 1;
        v330.m256i_i64[3] = v331;
        if (v330.m256i_i64[1] == 0) {
            // goto LABEL_295;
        }
        *((v20) + 1)[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        *(v330.m256i_u64[1]) = *v330.m256i_i8;
        v330.m256i_i64[0] = v330.m256i_i64[2];
        *(v330.m256i_u64[2]) = *(v330.m256i_u64[1]);
        v330.m256i_i64[1] = v330.m256i_i64[3];
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_298;
        }
        v330.m256i_i64[2] = Long.valueOf(v330.m256i_u64[2]);
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v330.m256i_i32[6] = 0;
        v330.m256i_i64[2] = v330.m256i_i64[3];
        v330.m256i_i64[3] = v330.m256i_i64[2];
        v330.m256i_i64[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (sS.class == 0) {
            // goto LABEL_298;
        }
        if (sS.S == 0) {
            // goto LABEL_298;
        }
        v330.m256i_i32[0] = sS.S(v330);
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v338 = v330.m256i_i32[0];
        v330.m256i_i64[0] = 0xC0F45E2D6A4500AD;
        v330.m256i_i64[1] = v18;
        if (((int)(NativeSupport.raw(20250, v332))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_298;
            }
            if (lookup == 0) {
                // goto LABEL_298;
            }
            v333 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (CallSite.class == 0) {
                // goto LABEL_298;
            }
            if (Class.class == 0) {
                // goto LABEL_298;
            }
            v335 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_298;
            }
            v335[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_298;
            }
            v335[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_298;
            }
            v335[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_298;
            }
            v334 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_298;
            }
            if (self.findStatic == 0) {
                // goto LABEL_298;
            }
            v334 = v333.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            // goto LABEL_298;
            if (Class.class == 0) {
                // goto LABEL_298;
            }
            v336 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_298;
            }
            v336[0] = Long.TYPE;
            v336[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_298;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (Object.class == 0) {
                // goto LABEL_298;
            }
            v83 = new Object[3];
            v83[0] = v333;
            v83[1] = "\u00c1";
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_298;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_298;
            }
            v332 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_298;
            }
            v332 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v88 = NewGlobalRef(v332);
            v332 = sub_46EF4360ED20(a1, 20250, v88);
        }
        if (Object.class == 0) {
            // goto LABEL_298;
        }
        v333 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_298;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_298;
        }
        v34 = Long.valueOf();
        v333[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v35 = Long.valueOf();
        v333[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_298;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_298;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v330.m256i_i64[0] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v330.m256i_i64[1] = self;
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_298;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
        }
        if (sS.class == 0) {
            // goto LABEL_298;
        }
        if (self.Z == 0) {
            // goto LABEL_298;
        }
        v330.m256i_i64[1] = v330.m256i_i64[1].Z;
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        if (List.class == 0) {
            // goto LABEL_298;
        }
        if (self.iterator == 0) {
            // goto LABEL_298;
        }
        if (v330.m256i_i64[1] == 0) {
            // goto LABEL_295;
        }
        v330.m256i_i64[1] = v330.m256i_i64[1].iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_298;
        }
        v330.m256i_i64[0] = v330.m256i_i64[1];
        if (Iterator.class == 0) {
            // goto LABEL_298;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_298;
            }
            if (v330.m256i_i64[0] == 0) {
                // goto LABEL_295;
            }
            v330.m256i_i32[0] = (int)(v330.m256i_i64[0].hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (v330.m256i_i32[0] == 0) {
                v330.m256i_i64[0] = 0;
                if (0 == 0) {
                    return null;
                }
                v95 = env;
                // label LABEL_233:
                NativeSupport.raw(a1, 0);
                return null;
            }
            v330.m256i_i64[0] = v330.m256i_i64[1];
            if (self.next == 0) {
                // goto LABEL_298;
            }
            if (v330.m256i_i64[0] == 0) {
                // goto LABEL_295;
            }
            v330.m256i_i64[0] = v330.m256i_i64[0].next();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (od.class == 0) {
                // goto LABEL_298;
            }
            if ((v330.m256i_i64[0] instanceof od) == 0) {
                // goto LABEL_80;
            }
            v330.m256i_i64[1] = v330.m256i_i64[0];
            if (v330.m256i_i64[0] == 0) {
                // goto LABEL_231;
            }
            v330.m256i_i64[1] = v18 ^ 0x3B718CE48A18;
            *(v330.m256i_u64[1]) = *v330.m256i_i8;
            v330.m256i_i64[0] = v330.m256i_i64[2];
            v330.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_119;
            }
            v330.m256i_i64[2] = new Object[v330.m256i_u32[4]];
            if (v330.m256i_i64[2] == 0) {
                // goto LABEL_119;
            }
            *(v330.m256i_u64[2]) = *(v330.m256i_u64[1]);
            v51 = *(v330.m256i_u64[2]);
            v330.m256i_i64[1] = v330.m256i_i64[3];
            v330.m256i_i64[2] = v330.m256i_i64[3];
            v331 = 1;
            v330.m256i_i64[3] = v331;
            if (v330.m256i_i64[1] == 0) {
                v99 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_119:
                    v94 = NativeSupport.exceptionOccurred();
                } else {
                    v94 = NativeSupport.raw(a1);
                }
                // label LABEL_120:
                v92 = env;
                if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                    v154 = v94 instanceof Pl;
                    // goto LABEL_281;
                }
                // goto LABEL_122;
                // label LABEL_136:
                NativeSupport.raw(a1);
                // goto LABEL_137;
            }
            *((v51) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                break;
            }
            *(v330.m256i_u64[1]) = *v330.m256i_i8;
            v330.m256i_i64[0] = v330.m256i_i64[2];
            *(v330.m256i_u64[2]) = *(v330.m256i_u64[1]);
            v330.m256i_i64[1] = v330.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            if (Long.class == 0) {
                // goto LABEL_119;
            }
            v55 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_114;
            }
            v330.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v330.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                break;
            }
            v330.m256i_i32[6] = 0;
            v330.m256i_i64[2] = v330.m256i_i64[3];
            v330.m256i_i64[3] = v330.m256i_i64[2];
            v330.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                break;
            }
            if (sS.class == 0) {
                // goto LABEL_119;
            }
            if (sS.class == 0) {
                // goto LABEL_119;
            }
            v55 = env;
            if (sS.S == 0) {
                // label LABEL_114:
                v94 = NativeSupport.raw(a1);
                // goto LABEL_120;
            }
            v330.m256i_i32[0] = NativeSupport.raw(a1, sS.class, sS.S, v330);
            if (NativeSupport.hasException()) {
                break;
            }
            v330.m256i_i32[2] = v338;
            if (v330.m256i_i32[0] == ((int)v338)) {
                v330.m256i_i64[0] = self;
                // goto LABEL_168;
                v230 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                // label LABEL_168:
                v330.m256i_i64[0] = v330.m256i_i64[0].h;
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                v330.m256i_i64[1] = v330.m256i_i64[1];
                v330.m256i_i64[2] = 0xC0F54775B4C1CC9F;
                v330.m256i_i64[3] = v18;
                if (((int)(NativeSupport.raw(20252, v332))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_239;
                    }
                    if (lookup == 0) {
                        // goto LABEL_239;
                    }
                    v235 = Object.lookup();
                    // goto LABEL_239;
                    v174 = env;
                    if (Class.class == 0) {
                        // goto LABEL_272;
                    }
                    v237 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v174 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_272;
                    }
                    NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
                    v174 = env;
                    if (String.class == 0) {
                        // goto LABEL_272;
                    }
                    NativeSupport.raw(a1, v237, 1, String.class);
                    v174 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_272;
                    }
                    NativeSupport.raw(a1, v237, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_239;
                    }
                    v244 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    // goto LABEL_239;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_239;
                    }
                    v184 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_275;
                    }
                    NativeSupport.raw(a1, "a");
                    v338 = v235.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    if (Float.class == 0) {
                        // goto LABEL_239;
                    }
                    v193 = env;
                    if (Float.TYPE == 0) {
                        // goto LABEL_273;
                    }
                    NativeSupport.raw(a1, Float.class, Float.TYPE);
                    v174 = env;
                    if (Class.class == 0) {
                        // goto LABEL_272;
                    }
                    v252 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v174 = env;
                    if (Object.class == 0) {
                        // goto LABEL_272;
                    }
                    NativeSupport.raw(a1, v252, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_239;
                    }
                    v193 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_273:
                        v231 = NativeSupport.raw(a1);
                        // goto LABEL_240;
                    }
                    v258 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v252[1] = v258;
                    v252[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_239;
                    }
                    v261 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    v174 = env;
                    if (Object.class == 0) {
                        // goto LABEL_272;
                    }
                    v263 = NativeSupport.raw(a1, 3, Object.class, 0, v252, v244);
                    v263[0] = v235;
                    v263[1] = "\u00f3";
                    v263[2] = v261;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_239;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_239;
                    }
                    v332 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_239;
                    }
                    v332 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_239;
                    }
                    v269 = NewGlobalRef(v332);
                    v332 = sub_46EF4360ED20(a1, 20252, v269);
                }
                v103 = env;
                v157 = NativeSupport.raw(a1, 3, Object.class, 0);
                v157[0] = v330.m256i_i64[1];
                v163 = Long.valueOf();
                v157[1] = v163;
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                v164 = Long.valueOf();
                v157[2] = v164;
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                v168 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                if (self.floatValue == 0) {
                    // goto LABEL_239;
                }
                v170 = v168.floatValue();
                v330.m256i_i32[2] = (int)v170;
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                v330 = v330;
                v330.m256i_i64[2] = 0xC0FBF5D105786B14;
                v330.m256i_i64[3] = v18;
                if (((int)(NativeSupport.raw(20253, v332))) != 0) {
                    // goto LABEL_216;
                }
                // label LABEL_239:
                v231 = NativeSupport.exceptionOccurred();
                // goto LABEL_240;
                v174 = env;
                if (Class.class == 0) {
                    // goto LABEL_272;
                }
                v175 = NativeSupport.raw(a1, 3, Class.class, 0);
                v174 = env;
                // label LABEL_272:
                v231 = NativeSupport.raw(a1);
                // goto LABEL_240;
                NativeSupport.raw(a1, v175, 2, v178);
                if (methodType == 0) {
                    // goto LABEL_239;
                }
                v182 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                // goto LABEL_239;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_239;
                }
                v184 = env;
                v325 = NativeSupport.raw(a1, "a");
                v338 = v172.findStatic();
                // goto LABEL_239;
                v174 = env;
                if (Class.class == 0) {
                    // goto LABEL_272;
                }
                v188 = NativeSupport.raw(a1, 4, Class.class, 0, v325, v182);
                v174 = env;
                if (Object.class == 0) {
                    // goto LABEL_272;
                }
                NativeSupport.raw(a1, v188, 0, Object.class);
                if (Double.class == 0) {
                    // goto LABEL_239;
                }
                v193 = env;
                v194 = NativeSupport.raw(a1, Double.class, Double.TYPE);
                v188[1] = v194;
                if (Long.class == 0) {
                    // goto LABEL_239;
                }
                v193 = env;
                v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v188[2] = v199;
                v188[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_239;
                }
                v202 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_239;
                }
                v174 = env;
                v204 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
                v204[0] = v172;
                v204[1] = "\u00f3";
                v204[2] = v202;
                v332 = InternalUtil.invokeMethodHandle();
                v332 = InternalUtil.spreadOf();
                v210 = NewGlobalRef(v332);
                v332 = sub_46EF4360ED20(a1, 20253, v210);
                // label LABEL_216:
                v174 = env;
                v212 = NativeSupport.raw(a1, 4, Object.class, 0);
                v212[0] = v330.m256i_i64[0];
                v216 = Double.valueOf();
                v212[1] = v216;
                v222 = Long.valueOf();
                v212[2] = v222;
                v223 = Long.valueOf();
                v212[3] = v223;
                v227 = InternalUtil.invokeSpread();
                v330.m256i_i64[0] = v227;
                // label LABEL_231:
                if (0 == 0) {
                    return null;
                }
                v95 = env;
                // goto LABEL_233;
                // goto LABEL_239;
                // goto LABEL_272;
                // goto LABEL_239;
                // goto LABEL_272;
                // goto LABEL_273;
                // label LABEL_275:
                v231 = NativeSupport.raw(a1);
                // label LABEL_240:
                v233 = env;
                if ((NativeSupport.raw(a1, v231, Pl.class)) != 0) {
                    // goto LABEL_282;
                }
                // label LABEL_302:
                Throw(v231);
                // goto LABEL_298;
                // label LABEL_301:
                NativeSupport.raw(a1);
                // goto LABEL_302;
                // goto LABEL_278;
                // label LABEL_234:
                v228 = NativeSupport.raw(a1);
                // label LABEL_279:
                v233 = env;
                if (Pl.class == 0) {
                    // goto LABEL_301;
                }
                v154 = NativeSupport.raw(a1, v228, Pl.class);
                // label LABEL_281:
                if (v154 == 0) {
                    // goto LABEL_302;
                }
                // goto LABEL_282;
                // goto LABEL_278;
                // label LABEL_331:
                v228 = NativeSupport.raw(a1);
                // goto LABEL_279;
            }
            v330.m256i_i64[0] = v330.m256i_i64[0];
            if (0 >= 0xFF) {
            } else {
                v61 = 0 + 1;
            }
            v334 = v61;
            v330.m256i_i64[0] = v330.m256i_i64[1];
            if (Iterator.class == 0) {
                // goto LABEL_298;
            }
        }
        v90 = NativeSupport.exceptionOccurred();
        v92 = env;
        if (Pl.class == 0) {
            // goto LABEL_136;
        }
        if ((NativeSupport.raw(a1, v90, Pl.class)) != 0) {
            // label LABEL_122:
            v330.m256i_i64[0] = v90;
            v330.m256i_i64[1] = 0xC0FB3E8865A7C81C;
            v330.m256i_i64[2] = v18;
            if (((int)(NativeSupport.raw(20251, v332))) != 0) {
                // label LABEL_123:
                v103 = env;
                if (Object.class == 0) {
                    // goto LABEL_234;
                }
                v104 = NativeSupport.raw(a1, 3, Object.class, 0);
                v104[0] = v330.m256i_i64[0];
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_278;
                }
                v110 = Long.valueOf();
                v104[1] = v110;
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v111 = Long.valueOf();
                v104[2] = v111;
                // label LABEL_278:
                v228 = NativeSupport.exceptionOccurred();
                // goto LABEL_279;
                if (v330.m256i_i64[0] != 0) {
                    Throw();
                    // goto LABEL_278;
                }
                v230 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_278;
                // goto LABEL_331;
            }
            if (Object.class == 0) {
                // goto LABEL_278;
            }
            if (lookup == 0) {
                // goto LABEL_278;
            }
            v117 = Object.lookup();
            // goto LABEL_278;
            v103 = env;
            if (Class.class == 0) {
                // goto LABEL_234;
            }
            v119 = NativeSupport.raw(a1, 3, Class.class, 0);
            v103 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, v119, 0, MethodHandles.Lookup.class);
            v103 = env;
            if (String.class == 0) {
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, v119, 1, String.class);
            v103 = env;
            if (MethodType.class == 0) {
                // goto LABEL_234;
            }
            NativeSupport.raw(a1, v119, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_278;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            // goto LABEL_278;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_278;
            }
            v128 = env;
            if (self.findStatic == 0) {
                v228 = NativeSupport.raw(a1);
                // goto LABEL_279;
            }
            v323 = NativeSupport.raw(a1, "a");
            v338 = v117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v134 = env;
            v135 = NativeSupport.raw(a1, 3, Class.class, 0, v323, v126);
            v134 = env;
            NativeSupport.raw(a1, v135, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_165;
            }
            v140 = env;
            if (Long.TYPE == 0) {
                v153 = NativeSupport.raw(a1);
                // goto LABEL_335;
            }
            v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v135[1] = v142;
            v135[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_165;
            }
            v145 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_165;
            }
            v134 = env;
            v147 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
            v147[0] = v117;
            v147[1] = "\u00c1";
            v147[2] = v145;
            v332 = InternalUtil.invokeMethodHandle();
            v332 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v332);
            v332 = sub_46EF4360ED20(a1, 20251, v320);
            // goto LABEL_123;
            // label LABEL_165:
            v153 = NativeSupport.exceptionOccurred();
            // label LABEL_335:
            if ((v153 instanceof Pl) != 0) {
                v330.m256i_i64[0] = v153;
                // goto LABEL_283;
            }
            Throw(v153);
            // goto LABEL_298;
            v153 = NativeSupport.raw(a1);
            // goto LABEL_335;
            v90 = NativeSupport.exceptionOccurred();
            // label LABEL_137:
            // goto LABEL_302;
        }
        if ((v90 instanceof Pl) == 0) {
            // goto LABEL_302;
        }
        // label LABEL_282:
        v330.m256i_i64[0] = v90;
        // label LABEL_283:
        v330.m256i_i64[1] = 0xC0FB3E8865A7C81C;
        v330.m256i_i64[2] = v18;
        if (((int)(NativeSupport.raw(20254, v332))) != 0) {
            // label LABEL_284:
            if (Object.class == 0) {
                // goto LABEL_298;
            }
            v273 = new Object[3];
            v273[0] = v330.m256i_i64[0];
            if (Long.class == 0) {
                // goto LABEL_298;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_298;
            }
            v278 = Long.valueOf();
            v273[1] = v278;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v279 = Long.valueOf();
            v273[2] = v279;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_298;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_298;
            }
            v283 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            v330.m256i_i64[0] = v283;
            if (NativeSupport.hasException()) {
                // goto LABEL_298;
            }
            if (v330.m256i_i64[0] != 0) {
                Throw();
                // goto LABEL_298;
            }
            // label LABEL_295:
            // label LABEL_296:
            // goto LABEL_298;
        }
        v286 = Object.lookup();
        v288 = new Class[3];
        v288[0] = MethodHandles.Lookup.class;
        v288[1] = String.class;
        v288[2] = MethodType.class;
        v295 = MethodType.methodType();
        v286.findStatic();
        v300 = new Class[3];
        v300[0] = Object.class;
        v300[1] = Long.TYPE;
        v300[2] = Long.TYPE;
        v309 = MethodType.methodType();
        v311 = new Object[3];
        v311[0] = v286;
        v311[1] = "\u00c1";
        v311[2] = v309;
        v332 = InternalUtil.invokeMethodHandle();
        v332 = InternalUtil.spreadOf();
        v317 = NewGlobalRef(v332);
        v332 = sub_46EF4360ED20(a1, 20254, v317);
        // goto LABEL_284;
        // label LABEL_298:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef401c7e30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void w(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            byte v30;
            long v33;
            int v34;
            int v37;
            long v46;
            long v47;
            long v48;
            long v52;
            long v59;
            long v60;
            long v65;
            long v73;
            long v74;
            long v79;
            long v86;
            long v88;
            long v91;
            long v97;
            long v100;
            long v106;
            long v109;
            long v111;
            long v117;
            long v118;
            long v120;
            long v121;
            long v123;
            long v124;
            long v127;
            long v130;
            long v131;
            long v137;
            long v138;
            long v142;
            long v144;
            long v145;
            byte v147;
            long v149;
            long v154;
            long v155;
            long v159;
            long v162;
            long v164;
            long v171;
            long v176;
            long v185;
            long v187;
            long v193;
            long v196;
            long v197;
            long v200;
            long v204;
            long v206;
            long v212;
            long v213;
            long v218;
            long v220;
            long v223;
            long v224;
            long v227;
            long v233;
            long v238;
            Object[] v241 = new Object[5];
            long v242;
            long v243;
            long v244;
            long v246;
            long v249;

        if (arg0 == 0) {
            // goto LABEL_187;
        }
        if (arg0.length <= 0) {
            // goto LABEL_105;
        }
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_106;
        }
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (self.longValue == 0) {
            // goto LABEL_190;
        }
        if (arg0[0] == 0) {
            // label LABEL_187:
            // label LABEL_188:
            // goto LABEL_190;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        v11 = arg0[0].longValue();
        if (sS.class == 0) {
            // goto LABEL_190;
        }
        if (sS.a == 0) {
            // goto LABEL_190;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_190;
        }
        v15 = sS.a ^ v11;
        if (((int)(NativeSupport.raw(20255, v243))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            if (lookup == 0) {
                // goto LABEL_190;
            }
            v86 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (Class.class == 0) {
                // goto LABEL_190;
            }
            v88 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_190;
            }
            v91 = env;
            NativeSupport.raw(a1, v88, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_190;
            }
            v88[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_190;
            }
            v88[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_190;
            }
            v97 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_190;
            }
            if (self.findStatic == 0) {
                // goto LABEL_190;
            }
            v244 = v86.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            // goto LABEL_190;
            if (Class.class == 0) {
                // goto LABEL_190;
            }
            v100 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_190;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_190;
            }
            v106 = GetStaticObjectField(Long.class);
            v100[0] = v106;
            v100[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_190;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            v111 = new Object[3];
            v111[0] = v86;
            v111[1] = "\u00c1";
            v111[2] = v109;
            if (InternalUtil.class == 0) {
                // goto LABEL_190;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_190;
            }
            v243 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_190;
            }
            v243 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            v117 = NewGlobalRef(v243);
            v243 = sub_46EF4360ED20(a1, 20255, v117);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if ((((int)1) < arg0.length) && (((int)1) >= 0)) {
            if (Collection.class == 0) {
                // goto LABEL_190;
            }
            v30 = arg0[1] instanceof Collection;
            if (v30 != 0) {
                if (Collection.class == 0) {
                    // goto LABEL_190;
                }
                if (self.iterator == 0) {
                    // goto LABEL_190;
                }
                if (arg0[1] != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    v33 = arg0[1].iterator();
                    if (Iterator.class == 0) {
                        // goto LABEL_190;
                    }
                    v244 = v15 ^ 0x53C494DDF7A0;
                    v246 = v15 ^ 0x357D08890A8;
                    if (v15 > 0x28C9A1C73F3F5EA7) {
                        v34 = -(v15 != 0x28C9A1C73F3F5EA8);
                    }
                    while (1) {
                        if (self.hasNext == 0) {
                            // goto LABEL_190;
                        }
                        if ((arg0[1].iterator()) == 0) {
                            // goto LABEL_187;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_190;
                        }
                        if (((int)((int)(arg0[1].iterator().hasNext()))) == 0) {
                            // goto LABEL_190;
                        }
                        if (self.next == 0) {
                            // goto LABEL_190;
                        }
                        if (v33 == 0) {
                            // goto LABEL_187;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_190;
                        }
                        if (pd.class == 0) {
                            // goto LABEL_190;
                        }
                        if ((v33.next() instanceof pd) == 0) {
                            // goto LABEL_107;
                        }
                        v249 = v33.next();
                        if (Object.class == 0) {
                            // goto LABEL_190;
                        }
                        // goto LABEL_190;
                        if (Long.class == 0) {
                            // goto LABEL_190;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_190;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_190;
                        }
                        v46 = Long.valueOf(v244);
                        v244[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_190;
                        }
                        v47 = v33.next();
                        v48 = v33.next();
                        if ((v33.next()) == 0) {
                            // goto LABEL_187;
                        }
                        v48[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_190;
                        }
                        if (sS.class == 0) {
                            // goto LABEL_190;
                        }
                        if (sS.b == 0) {
                            // goto LABEL_190;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_190;
                        }
                        v52 = sS.b(v33.next());
                        if (Object.class == 0) {
                            // goto LABEL_138;
                        }
                        // goto LABEL_138;
                        if (v52 == 0) {
                            break;
                        }
                        v52[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_138;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_138;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_138;
                        }
                        v59 = env;
                        if (Long.valueOf == 0) {
                            // goto LABEL_134;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_138;
                        }
                        v60 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                        v246[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_138;
                        }
                        if (sS.class == 0) {
                            // goto LABEL_138;
                        }
                        if (sS.class == 0) {
                            // goto LABEL_138;
                        }
                        v59 = env;
                        if (sS.S == 0) {
                            // label LABEL_134:
                            v118 = NativeSupport.raw(a1);
                            // label LABEL_139:
                            v123 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_224;
                            }
                            if ((NativeSupport.raw(a1, v118, Pl.class)) != 0) {
                                // goto LABEL_150;
                            }
                            // goto LABEL_225;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_138;
                        }
                        if (v15 <= 0x28C9A1C73F3F5EA7) {
                            if (v27 == 0) {
                                // goto LABEL_190;
                            }
                            if (self == 0) {
                                v65 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_246;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_147;
                                }
                            }
                            if (sS.class == 0) {
                                // goto LABEL_147;
                            }
                            if (self.h == 0) {
                                // goto LABEL_147;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_147;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_147;
                            }
                            // goto LABEL_147;
                            v242 = 1;
                            if (self.h == 0) {
                                v65 = env;
                                if (NullPointerException.class != 0) {
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_147:
                                    v124 = NativeSupport.exceptionOccurred();
                                } else {
                                    // label LABEL_246:
                                    v124 = NativeSupport.raw(a1);
                                }
                                // label LABEL_148:
                                v127 = env;
                                if (Pl.class != 0) {
                                    if ((NativeSupport.raw(a1, v124, Pl.class)) == 0) {
                                        v147 = v124 instanceof Pl;
                                        // label LABEL_173:
                                        if (v147 == 0) {
                                            // goto LABEL_225;
                                        }
                                        // goto LABEL_174;
                                    }
                                    // label LABEL_150:
                                    if (((int)(NativeSupport.raw(20256, v243))) != 0) {
                                        // goto LABEL_151;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_167;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_167;
                                    }
                                    v144 = Object.lookup();
                                    // goto LABEL_167;
                                    v196 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_245;
                                    }
                                    v197 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v196 = env;
                                    // label LABEL_245:
                                    v145 = NativeSupport.raw(a1);
                                    // goto LABEL_168;
                                    NativeSupport.raw(a1, v197, 2, v200);
                                    if (methodType == 0) {
                                        // goto LABEL_167;
                                    }
                                    v204 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_167;
                                    }
                                    // goto LABEL_167;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_167;
                                    }
                                    v206 = env;
                                    if (self.findStatic == 0) {
                                        v145 = NativeSupport.raw(a1);
                                        // goto LABEL_168;
                                    }
                                    v238 = NativeSupport.raw(a1, "a");
                                    v144.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_167;
                                    }
                                    v212 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_260;
                                    }
                                    v213 = NativeSupport.raw(a1, 3, Class.class, 0, v238, v204);
                                    v212 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_260;
                                    }
                                    NativeSupport.raw(a1, v213, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_244;
                                    }
                                    v218 = env;
                                    if (Long.TYPE != 0) {
                                        v220 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v213[1] = v220;
                                        v213[2] = Long.TYPE;
                                        // label LABEL_244:
                                        // goto LABEL_261;
                                        v212 = env;
                                        v227 = NativeSupport.raw(a1, 3, Object.class, 0, v213);
                                        v227[0] = v144;
                                        v227[1] = "\u00c1";
                                        v227[2] = v223;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_244;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_244;
                                        }
                                        v243 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_244;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_244;
                                        }
                                        v243 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_244;
                                        }
                                        v233 = NewGlobalRef(v243);
                                        v243 = sub_46EF4360ED20(a1, 20256, v233);
                                        // label LABEL_151:
                                        v130 = env;
                                        v131 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v131[0] = v124;
                                        v137 = Long.valueOf();
                                        v131[1] = v137;
                                        v138 = Long.valueOf();
                                        v131[2] = v138;
                                        v142 = InternalUtil.invokeSpread();
                                        if (v142 != 0) {
                                            Throw();
                                            // goto LABEL_167;
                                        }
                                        // label LABEL_247:
                                        v79 = env;
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        // goto LABEL_167;
                                        // label LABEL_249:
                                        v145 = NativeSupport.raw(a1);
                                        // label LABEL_168:
                                        v123 = env;
                                        v147 = NativeSupport.raw(a1, v145, Pl.class);
                                        // goto LABEL_173;
                                        // label LABEL_224:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_225;
                                        // label LABEL_167:
                                        v145 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_168;
                                        v121 = NativeSupport.raw(a1);
                                        v123 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_224;
                                        }
                                        if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
                                            // label LABEL_225:
                                            Throw(v121);
                                            // goto LABEL_190;
                                        }
                                        // label LABEL_174:
                                        // label LABEL_175:
                                        if (((int)(NativeSupport.raw(20257, v243))) != 0) {
                                            // label LABEL_176:
                                            v149 = new Object[3];
                                            v149[0] = v121;
                                            v154 = Long.valueOf();
                                            v149[1] = v154;
                                            v155 = Long.valueOf();
                                            v149[2] = v155;
                                            v159 = InternalUtil.invokeSpread();
                                            if (v159 == 0) {
                                                // goto LABEL_187;
                                            }
                                            Throw();
                                        } else {
                                            v162 = Object.lookup();
                                            v164 = new Class[3];
                                            v164[0] = MethodHandles.Lookup.class;
                                            v164[1] = String.class;
                                            v164[2] = MethodType.class;
                                            v171 = MethodType.methodType();
                                            v162.findStatic();
                                            v176 = new Class[3];
                                            v176[0] = Object.class;
                                            v176[1] = Long.TYPE;
                                            v176[2] = Long.TYPE;
                                            v185 = MethodType.methodType();
                                            v187 = new Object[3];
                                            v187[0] = v162;
                                            v187[1] = "\u00c1";
                                            v187[2] = v185;
                                            v243 = InternalUtil.invokeMethodHandle();
                                            v243 = InternalUtil.spreadOf();
                                            v193 = NewGlobalRef(v243);
                                            v243 = sub_46EF4360ED20(a1, 20257, v193);
                                            // goto LABEL_176;
                                        }
                                        // goto LABEL_190;
                                        // label LABEL_260:
                                        v224 = NativeSupport.raw(a1);
                                    } else {
                                        v224 = NativeSupport.raw(a1);
                                    }
                                    // label LABEL_261:
                                    if ((v224 instanceof Pl) != 0) {
                                        // goto LABEL_175;
                                    }
                                    Throw(v224);
                                    // goto LABEL_190;
                                    v121 = NativeSupport.exceptionOccurred();
                                } else {
                                    NativeSupport.raw(a1);
                                }
                                // goto LABEL_225;
                            }
                            self.h[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_147;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_147;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_147;
                            }
                            v73 = env;
                            if (Long.valueOf == 0) {
                                // goto LABEL_142;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_147;
                            }
                            v74 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                            0xDA4B06AE39CBD2AC[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_147;
                            }
                        }
                        if (sS.class == 0) {
                            // goto LABEL_147;
                        }
                        if (sS.class == 0) {
                            // goto LABEL_147;
                        }
                        v73 = env;
                        if (sS.S == 0) {
                            // label LABEL_142:
                            v124 = NativeSupport.raw(a1);
                            // goto LABEL_148;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_147;
                        }
                        if (((int)v224) != ((int)(NativeSupport.raw(a1, sS.class, sS.S, stack+1)))) {
                            if (self == 0) {
                                v79 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_249;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_167;
                                }
                            }
                            if (sS.class == 0) {
                                // goto LABEL_167;
                            }
                            if (self.Z == 0) {
                                // goto LABEL_167;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                            if (List.class == 0) {
                                // goto LABEL_167;
                            }
                            if (self.add == 0) {
                                // goto LABEL_167;
                            }
                            if (self.Z == 0) {
                                // goto LABEL_247;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_167;
                            }
                        }
                        if (v27 != 0) {
                            if (0 >= 0xFF) {
                            } else {
                                ++v37;
                            }
                            continue;
                        }
                        // goto LABEL_190;
                    }
                    v120 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_138:
                        v118 = NativeSupport.exceptionOccurred();
                    } else {
                        v118 = NativeSupport.raw(a1);
                    }
                    // goto LABEL_139;
                }
                // goto LABEL_187;
            }
            // label LABEL_106:
            // label LABEL_107:
            // goto LABEL_188;
        }
        // label LABEL_105:
        // goto LABEL_188;
        // label LABEL_190:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef401cac30  (([Ljava/lang/Object;)La/od;)
    // lift confidence: low
    private static od b(Object[] arg0) {
            byte v10;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v44;
            long v46;
            long v52;
            long v57;
            long v60;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v86;
            long v91;
            long v94;
            long v102;
            long v104;
            long v108;
            long v115;

        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_37;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_41:
            // label LABEL_37:
            return null;
        }
        if (arg0[1] == 0) {
            // label LABEL_36:
            // goto LABEL_37;
        }
        arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof pd) == 0) {
            // goto LABEL_41;
        }
        if (((int)(NativeSupport.raw(20258, v115))) == 0) {
            v44 = Object.lookup();
            return null;
            v46 = new Class[3];
            v46[0] = MethodHandles.Lookup.class;
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v52 = MethodType.methodType();
            return null;
            v44.findStatic();
            return null;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, Object.class);
            v57[1] = Long.TYPE;
            v57[2] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v44;
            v70[1] = "\u00f3";
            v70[2] = v68;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(a1, 20258, v76);
        }
        v19 = new Object[3];
        v19[0] = arg0[0];
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(20259, v115))) == 0) {
            v78 = Object.lookup();
            return null;
            v80 = new Class[3];
            v80[0] = MethodHandles.Lookup.class;
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v86 = MethodType.methodType();
            return null;
            v78.findStatic();
            return null;
            v91 = new Class[3];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, Object.class);
            v91[1] = Long.TYPE;
            v91[2] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v78;
            v104[1] = "\u00c1";
            v104[2] = v102;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(a1, 20259, v108);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef401cbfa0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private static int S(Object[] arg0) {
            byte v7;
            long v20;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v42;
            long v43;
            long v47;
            long v50;
            long v52;
            long v58;
            long v63;
            long v66;
            long v78;
            long v80;
            long v86;
            long v88;
            long v90;
            long v96;
            long v104;
            long v107;
            long v116;
            long v118;
            long v122;
            long v129;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // label LABEL_13:
            // goto LABEL_15;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_19:
            // label LABEL_15:
            return 0;
        }
        if (arg0[0] == 0) {
            // label LABEL_14:
            // goto LABEL_15;
        }
        arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_13;
        }
        if ((arg0[1] instanceof od) == 0) {
            // goto LABEL_19;
        }
        if (((int)(NativeSupport.raw(20260, v129))) == 0) {
            v50 = Object.lookup();
            return 0;
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v58 = MethodType.methodType();
            return 0;
            v50.findStatic();
            return 0;
            v63 = new Class[4];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, Object.class);
            v63[1] = Double.TYPE;
            v63[2] = Long.TYPE;
            v63[3] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v50;
            v80[1] = "\u00f3";
            v80[2] = v78;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(a1, 20260, v86);
        }
        v20 = new Object[4];
        v20[0] = arg0[1];
        v24 = Double.valueOf();
        v20[1] = v24;
        v29 = Long.valueOf();
        v20[2] = v29;
        v30 = Long.valueOf();
        v20[3] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(20261, v129))) == 0) {
            v88 = Object.lookup();
            return 0;
            v90 = new Class[3];
            v90[0] = MethodHandles.Lookup.class;
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v96 = MethodType.methodType();
            return 0;
            v88.findStatic();
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, Object.class);
            v104[1] = Long.TYPE;
            v104[2] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v88;
            v118[1] = "\u00f3";
            v118[2] = v116;
            v129 = InternalUtil.invokeMethodHandle();
            v129 = InternalUtil.spreadOf();
            v122 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(a1, 20261, v122);
        }
        v37 = new Object[3];
        v37[0] = v34;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        v47.intValue();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef401cd540  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef401cd550  ((JJ)I)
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
        if (sS.class == 0) {
            // goto LABEL_138;
        }
        if (sS.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (sS.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= sS.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (sS.c[0] != 0) {
            // goto LABEL_7;
        }
        if (sS.class == 0) {
            // goto LABEL_138;
        }
        if (sS.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (sS.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= sS.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((sS.b[0] != 0) && ((sS.b[0] instanceof String) != 0)) {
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
                    v62 = ((-56) + ((v5 >> 35) & 0x7F)) + ((((-56) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = sS.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (sS.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = sS.b[0].toCharArray();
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
                        if (sS.class == 0) {
                            break;
                        }
                        if (sS.c == 0) {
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
                        if (sS.c == 0) {
                            // goto LABEL_135;
                        }
                        sS.c[(int)v6] = v50;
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

    // native EA: 0x46ef401ce410  (()V)
    // lift confidence: low
    private static void a() {
            long v39;
            long v41;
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
            long v76;
            long v78;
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
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            Object[] v277 = new Object[3];
            Object[] v280 = new Object[4];
            Object[] v283 = new Object[3];
            Object[] v285 = new Object[4];
            Object[] v287 = new Object[4];
            Object[] v289 = new Object[6];
            Object[] v291 = new Object[6];
            Object[] v293 = new Object[6];
            Object[] v295 = new Object[6];
            Object[] v297 = new Object[6];
            Object[] v299 = new Object[8];
            Object[] v332 = new Object[8];
            Object[] v335 = new Object[4];
            Object[] v336 = new Object[4];
            Object[] v337 = new Object[8];
            Object[] v339 = new Object[6];
            Object[] v340 = new Object[6];
            Object[] v341 = new Object[6];
            Object[] v342 = new Object[6];
            Object[] v343 = new Object[6];
            Object[] v344 = new Object[6];
            Object[] v345 = new Object[11];

        if (((int)(NativeSupport.raw(20263, v224))) != 0) {
            if (sS.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x540013001C002C);
            v224 = v39.intern();
            v41 = NewGlobalRef(v224);
            v224 = sub_46EF4360ED20(env, 20263, v41);
            if (sS.b != 0) {
                // label LABEL_7:
                sS.b[0] = v224;
                if (((int)(NativeSupport.raw(20264, v223))) != 0) {
                } else {
                    __rdtsc();
                    v43 = NativeSupport.newString(&0x1C00380011003D);
                    v223 = v43.intern();
                    v45 = NewGlobalRef(v223);
                    v223 = sub_46EF4360ED20(env, 20264, v45);
                }
                sS.b[1] = v223;
                if (((int)(NativeSupport.raw(20265, v222))) != 0) {
                } else {
                    __rdtsc();
                    v46 = NativeSupport.newString(&0x7700230010002A);
                    v222 = v46.intern();
                    v48 = NewGlobalRef(v222);
                    v222 = sub_46EF4360ED20(env, 20265, v48);
                }
                sS.b[2] = v222;
                if (((int)(NativeSupport.raw(20266, v221))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v221 = v49.intern();
                    v51 = NewGlobalRef(v221);
                    v221 = sub_46EF4360ED20(env, 20266, v51);
                }
                sS.b[3] = v221;
                if (((int)(NativeSupport.raw(20268, v220))) != 0) {
                } else {
                    __rdtsc();
                    v52 = NativeSupport.newString(&0x3B00640050005E);
                    v220 = v52.intern();
                    v54 = NewGlobalRef(v220);
                    v220 = sub_46EF4360ED20(env, 20268, v54);
                }
                sS.b[4] = v220;
                sS.b[5] = Double.TYPE;
                if (((int)(NativeSupport.raw(20269, v219))) != 0) {
                    if (sS.c != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v55 = NativeSupport.newString(stack);
                    v219 = v55.intern();
                    v57 = NewGlobalRef(v219);
                    v219 = sub_46EF4360ED20(env, 20269, v57);
                    if (sS.c != 0) {
                        // label LABEL_29:
                        sS.c[5] = v219;
                        sS.b[6] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(20270, v218))) != 0) {
                            if (sS.c != 0) {
                                // goto LABEL_39;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v58 = NativeSupport.newString(stack);
                            v218 = v58.intern();
                            v60 = NewGlobalRef(v218);
                            v218 = sub_46EF4360ED20(env, 20270, v60);
                            if (sS.c != 0) {
                                // label LABEL_39:
                                sS.c[6] = v218;
                                if (((int)(NativeSupport.raw(20271, v217))) != 0) {
                                } else {
                                    __rdtsc();
                                    v61 = NativeSupport.newString(&0x1007E005A005A);
                                    v217 = v61.intern();
                                    v63 = NewGlobalRef(v217);
                                    v217 = sub_46EF4360ED20(env, 20271, v63);
                                }
                                sS.b[7] = v217;
                                if (((int)(NativeSupport.raw(20273, v216))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v64 = NativeSupport.newString(stack);
                                    v216 = v64.intern();
                                    v66 = NewGlobalRef(v216);
                                    v216 = sub_46EF4360ED20(env, 20273, v66);
                                }
                                sS.b[8] = v216;
                                if (((int)(NativeSupport.raw(20274, v215))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x50005B002C006A);
                                    v215 = v67.intern();
                                    v69 = NewGlobalRef(v215);
                                    v215 = sub_46EF4360ED20(env, 20274, v69);
                                }
                                sS.b[9] = v215;
                                if (((int)(NativeSupport.raw(20275, v214))) != 0) {
                                } else {
                                    __rdtsc();
                                    v70 = NativeSupport.newString(&0x73006F00310049);
                                    v214 = v70.intern();
                                    v72 = NewGlobalRef(v214);
                                    v214 = sub_46EF4360ED20(env, 20275, v72);
                                }
                                sS.b[10] = v214;
                                sS.b[11] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(20276, v213))) != 0) {
                                    if (sS.c != 0) {
                                        // label LABEL_61:
                                        sS.c[11] = v213;
                                        if (((int)(NativeSupport.raw(20277, v212))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x110041005C0000);
                                            v212 = v76.intern();
                                            v78 = NewGlobalRef(v212);
                                            v212 = sub_46EF4360ED20(env, 20277, v78);
                                        }
                                        sS.b[12] = v212;
                                        sS.b[13] = Float.TYPE;
                                        if (((int)(NativeSupport.raw(20278, v211))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v87 = NativeSupport.newString(stack);
                                            v211 = v87.intern();
                                            v89 = NewGlobalRef(v211);
                                            v211 = sub_46EF4360ED20(env, 20278, v89);
                                        }
                                        if (sS.c != 0) {
                                            sS.c[13] = v211;
                                            if (((int)(NativeSupport.raw(20279, v210))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x2B000B0059003A);
                                                v210 = v91.intern();
                                                v93 = NewGlobalRef(v210);
                                                v210 = sub_46EF4360ED20(env, 20279, v93);
                                            }
                                            sS.b[14] = v210;
                                            if (((int)(NativeSupport.raw(20280, v209))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v95 = NativeSupport.newString(stack);
                                                v209 = v95.intern();
                                                v97 = NewGlobalRef(v209);
                                                v209 = sub_46EF4360ED20(env, 20280, v97);
                                            }
                                            sS.b[15] = v209;
                                            if (((int)(NativeSupport.raw(20281, v208))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x1D003000300056);
                                                v208 = v99.intern();
                                                v101 = NewGlobalRef(v208);
                                                v208 = sub_46EF4360ED20(env, 20281, v101);
                                            }
                                            sS.b[16] = v208;
                                            if (((int)(NativeSupport.raw(20282, v207))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x4C003E00100022);
                                                v207 = v103.intern();
                                                v105 = NewGlobalRef(v207);
                                                v207 = sub_46EF4360ED20(env, 20282, v105);
                                            }
                                            sS.b[17] = v207;
                                            if (((int)(NativeSupport.raw(20283, v206))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v107 = NativeSupport.newString(&0x2D0014002B007F);
                                                v206 = v107.intern();
                                                v109 = NewGlobalRef(v206);
                                                v206 = sub_46EF4360ED20(env, 20283, v109);
                                            }
                                            sS.b[18] = v206;
                                            if (((int)(NativeSupport.raw(20284, v205))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x4E0039003B007F);
                                                v205 = v111.intern();
                                                v113 = NewGlobalRef(v205);
                                                v205 = sub_46EF4360ED20(env, 20284, v113);
                                            }
                                            sS.b[19] = v205;
                                            if (((int)(NativeSupport.raw(20285, v204))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v204 = v115.intern();
                                                v117 = NewGlobalRef(v204);
                                                v204 = sub_46EF4360ED20(env, 20285, v117);
                                            }
                                            sS.b[20] = v204;
                                            if (((int)(NativeSupport.raw(20286, v203))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v203 = v119.intern();
                                                v121 = NewGlobalRef(v203);
                                                v203 = sub_46EF4360ED20(env, 20286, v121);
                                            }
                                            sS.b[21] = v203;
                                            if (((int)(NativeSupport.raw(20287, v202))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v202 = v123.intern();
                                                v125 = NewGlobalRef(v202);
                                                v202 = sub_46EF4360ED20(env, 20287, v125);
                                            }
                                            sS.b[22] = v202;
                                            if (((int)(NativeSupport.raw(20288, v201))) != 0) {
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
                                                v127 = NativeSupport.newString(stack);
                                                v201 = v127.intern();
                                                v129 = NewGlobalRef(v201);
                                                v201 = sub_46EF4360ED20(env, 20288, v129);
                                            }
                                            sS.b[23] = v201;
                                            if (((int)(NativeSupport.raw(20289, v200))) != 0) {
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
                                                v200 = v131.intern();
                                                v133 = NewGlobalRef(v200);
                                                v200 = sub_46EF4360ED20(env, 20289, v133);
                                            }
                                            sS.b[24] = v200;
                                            if (((int)(NativeSupport.raw(20291, v199))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v199 = v135.intern();
                                                v137 = NewGlobalRef(v199);
                                                v199 = sub_46EF4360ED20(env, 20291, v137);
                                            }
                                            sS.b[25] = v199;
                                            if (((int)(NativeSupport.raw(20293, v198))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v198 = v139.intern();
                                                v141 = NewGlobalRef(v198);
                                                v198 = sub_46EF4360ED20(env, 20293, v141);
                                            }
                                            sS.b[26] = v198;
                                            if (((int)(NativeSupport.raw(20294, v197))) != 0) {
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
                                                v143 = NativeSupport.newString(&0x1B0013001A0058);
                                                v197 = v143.intern();
                                                v145 = NewGlobalRef(v197);
                                                v197 = sub_46EF4360ED20(env, 20294, v145);
                                            }
                                            sS.b[27] = v197;
                                            if (((int)(NativeSupport.raw(20295, v196))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v196 = v147.intern();
                                                v149 = NewGlobalRef(v196);
                                                v196 = sub_46EF4360ED20(env, 20295, v149);
                                            }
                                            sS.b[28] = v196;
                                            if (((int)(NativeSupport.raw(20296, v195))) != 0) {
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
                                                v151 = NativeSupport.newString(&0x5C006500070021);
                                                v195 = v151.intern();
                                                v153 = NewGlobalRef(v195);
                                                v195 = sub_46EF4360ED20(env, 20296, v153);
                                            }
                                            sS.b[29] = v195;
                                            if (((int)(NativeSupport.raw(20297, v194))) != 0) {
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
                                                v155 = NativeSupport.newString(&0x76004300000051);
                                                v194 = v155.intern();
                                                v157 = NewGlobalRef(v194);
                                                v194 = sub_46EF4360ED20(env, 20297, v157);
                                            }
                                            sS.b[30] = v194;
                                            if (((int)(NativeSupport.raw(20298, v193))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v193 = v159.intern();
                                                v161 = NewGlobalRef(v193);
                                                v193 = sub_46EF4360ED20(env, 20298, v161);
                                            }
                                            sS.b[31] = v193;
                                            if (((int)(NativeSupport.raw(20299, v192))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v192 = v163.intern();
                                                v165 = NewGlobalRef(v192);
                                                v192 = sub_46EF4360ED20(env, 20299, v165);
                                            }
                                            sS.b[32] = v192;
                                            if (((int)(NativeSupport.raw(20300, v191))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v191 = v167.intern();
                                                v169 = NewGlobalRef(v191);
                                                v191 = sub_46EF4360ED20(env, 20300, v169);
                                            }
                                            sS.b[33] = v191;
                                            if (((int)(NativeSupport.raw(20301, v190))) != 0) {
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
                                                v171 = NativeSupport.newString(stack);
                                                v190 = v171.intern();
                                                v173 = NewGlobalRef(v190);
                                                v190 = sub_46EF4360ED20(env, 20301, v173);
                                            }
                                            sS.b[34] = v190;
                                            if (((int)(NativeSupport.raw(20302, v189))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v175 = NativeSupport.newString(stack);
                                                v189 = v175.intern();
                                                v177 = NewGlobalRef(v189);
                                                v189 = sub_46EF4360ED20(env, 20302, v177);
                                            }
                                            sS.b[35] = v189;
                                            if (((int)(NativeSupport.raw(20303, v188))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v188 = v179.intern();
                                                v181 = NewGlobalRef(v188);
                                                v188 = sub_46EF4360ED20(env, 20303, v181);
                                            }
                                            sS.b[36] = v188;
                                            if (((int)(NativeSupport.raw(20305, v187))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v187 = v183.intern();
                                                v185 = NewGlobalRef(v187);
                                                v187 = sub_46EF4360ED20(env, 20305, v185);
                                            }
                                            sS.b[37] = v187;
                                            return;
                                        }
                                        // label LABEL_142:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v213 = v73.intern();
                                    v75 = NewGlobalRef(v213);
                                    v213 = sub_46EF4360ED20(env, 20276, v75);
                                    if (sS.c != 0) {
                                        // goto LABEL_61;
                                    }
                                }
                                // goto LABEL_142;
                            }
                        }
                        // goto LABEL_142;
                    }
                }
                // goto LABEL_142;
            }
        }
        // goto LABEL_142;
    }

    // native EA: 0x46ef401d24f0  ((JJ)Ljava/lang/Class;)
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

        v53 = sS.a(arg0);
        v54 = v53;
        if (sS.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= sS.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((sS.b[0] == 0) || (v15 = sS.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((sS.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (sS.class == 0) {
            // goto LABEL_41;
        }
        if (sS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (sS.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, sS.class, sS.c);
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
        if (sS.class == 0) {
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
        if (sS.class == 0) {
            // goto LABEL_41;
        }
        if (sS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, sS.class, sS.b);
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

    // native EA: 0x46ef401d2cd0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef401d3150  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (sS.class == 0) {
            // goto LABEL_4;
        }
        if (sS.a == 0) {
            // goto LABEL_4;
        }
        v30 = sS.a(arg0);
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
                if (sS.class == 0) {
                    // goto LABEL_4;
                }
                if (sS.b == 0) {
                    // goto LABEL_4;
                }
                v30 = sS.b(v30);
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

    // native EA: 0x46ef401d3530  ((JJ)Ljava/lang/reflect/Field;)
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

        if (sS.class == 0) {
            // goto LABEL_4;
        }
        if (sS.a == 0) {
            // goto LABEL_4;
        }
        v150 = sS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sS.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (sS.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= sS.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (sS.b[0] != 0) {
            v16 = sS.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (sS.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (sS.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < sS.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (sS.c[0] != 0) {
                        v150 = sS.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (sS.c[0] != 0) {
                            v150 = sS.c[0].substring(v151);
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
                            if (sS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (sS.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = sS.b(v150);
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
                            if (sS.c[0] != 0) {
                                v150 = sS.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (sS.c[0] != 0) {
                                    v150 = sS.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (sS.c[0] != 0) {
                                        v150 = sS.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = sS.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (sS.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = sS.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (sS.b == 0) {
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
                                                if (sS.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                sS.b[(int)v151] = v124;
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
                                                        if (sS.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (sS.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = sS.b(v150);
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
                                            if (sS.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = sS.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(20290, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 20290, v94);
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
                                                if (((int)(NativeSupport.raw(20292, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 20292, v148);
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
                                            if (sS.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = sS.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = sS.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (sS.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (sS.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = sS.b(&0x3CA17BF5BA0A4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = sS.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (sS.class == 0) {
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
        v108 = sS.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (sS.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = sS.b[0].getKey();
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

    // native EA: 0x46ef401d5540  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef401d5cc0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (sS.class == 0) {
            // goto LABEL_4;
        }
        if (sS.a == 0) {
            // goto LABEL_4;
        }
        v37 = sS.a(arg0);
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
                if (sS.class == 0) {
                    // goto LABEL_4;
                }
                if (sS.b == 0) {
                    // goto LABEL_4;
                }
                v37 = sS.b(v37);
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

    // native EA: 0x46ef401d6120  ((JJ)Ljava/lang/reflect/Method;)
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

        if (sS.class == 0) {
            // goto LABEL_4;
        }
        if (sS.a == 0) {
            // goto LABEL_4;
        }
        v315 = sS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (sS.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (sS.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= sS.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((sS.b[0] == 0) || (v16 = sS.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = sS.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (sS.b[0] != 0) {
                v315 = sS.b[0].getKey();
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
        if (sS.class == 0) {
            // goto LABEL_4;
        }
        if (sS.b == 0) {
            // goto LABEL_4;
        }
        v315 = sS.b(v315);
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
                if (sS.class == 0) {
                    // goto LABEL_4;
                }
                if (sS.b == 0) {
                    // goto LABEL_4;
                }
                v315 = sS.b(v315);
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
        if (sS.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (sS.a == 0) {
                // goto LABEL_4;
            }
            v315 = sS.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(20304, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 20304, v105);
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
                v315 = sS.b(&0x3CA17BF5BA0A4);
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
                            if (sS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (sS.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = sS.b(v315);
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
                        if (sS.b == 0) {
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
                        if (sS.b == 0) {
                            // goto LABEL_289;
                        }
                        sS.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(20312, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 20312, v172);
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
                        if (((int)(NativeSupport.raw(20313, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 20313, v197);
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
                        if (sS.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = sS.b[0].getName();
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
                        if (sS.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = sS.b[0].getName();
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
                                if (((int)(NativeSupport.raw(20314, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 20314, v223);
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
                        if (sS.class == 0) {
                            // goto LABEL_4;
                        }
                        if (sS.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = sS.b(&0x3CA17BF5BA0A4);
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
            if (sS.class == 0) {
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

    // native EA: 0x46ef401d9640  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 195)) > 0x38) || (, !(_bittest64(&0x180000000020001, (int)(v139 + 61))))) {
            if (sS.class == 0) {
                // goto LABEL_18;
            }
            if (sS.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (sS.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, sS.class, sS.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (sS.b == 0) {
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
            v139 = NativeSupport.raw(a1, sS.class, sS.b);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (sS.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, sS.class, sS.a, arg4);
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
                                if (v139 == 193) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 243) {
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
        if (sS.class == 0) {
            // goto LABEL_18;
        }
        if (sS.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, sS.class, sS.c, arg4);
        v20 = env;
        if (sS.b == 0) {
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
        v139 = NativeSupport.raw(a1, sS.class, sS.b);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (sS.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, sS.class, sS.a, arg4);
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
                            case 212:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 250:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 251:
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
        if (((int)(NativeSupport.raw(20306, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 20306, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(20307, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 20307, v111);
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
        if (((int)(NativeSupport.raw(20308, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 20308, v114);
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

    // native EA: 0x46ef401db460  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = sS.a(arg0);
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

    // native EA: 0x46ef401dbae0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (sS.class == 0) {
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
        if (sS.class == 0) {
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
        if (((int)(NativeSupport.raw(20309, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 20309, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(20310, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 20310, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(20311, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 20311, v79);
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
            super.<init>(v86, sS.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef401dcc90  (()V)
    // lift confidence: high
    private static void _375aab1ad5a34ccaa999bb977b6e762e() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            sS.a = odd.Kw(v5.lookupClass());
            sS.b = new Object[(int)38];
            sS.c = new String[(int)38];
            sS.a();
        }
    }

}
