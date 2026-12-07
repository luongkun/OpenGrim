package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/gO
public class gO {

    private static boolean d; // Z
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public gO() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef392094e0  ((Ljava/util/List;)La/CJG;)
    // lift confidence: low
    public static CJG b(List arg0) {
            long v8;
            long v11;
            long v15;
            long v20;
            long v21;
            long v25;
            long v34;
            long v36;
            long v43;
            long v47;
            long v56;
            long v58;
            long v64;
            long v66;
            long v71;
            long v72;
            long v76;
            long v79;
            long v83;
            long v85;
            long v92;
            long v96;
            long v105;
            long v107;
            long v113;
            long v115;
            long v120;
            long v121;
            long v125;
            int v129;
            long v137;
            long v139;
            long v145;
            long v153;
            long v159;
            long v162;
            long v164;
            long v170;
            long v178;
            long v182;
            long v183;
            long v188;
            long v190;
            long v193;

        if (gO.class == 0) {
            // goto LABEL_4;
        }
        if (gO.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = gO.a ^ 0x77569E98DDCB;
        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        v11 = new CJG();
        if (v11 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v11 == 0) {
            // goto LABEL_139;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(50327, v178))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v137 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v139 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v139[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v139[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v139[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v145 = MethodType.methodType();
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
            v137.findStatic();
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
            v153 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v159 = GetStaticObjectField(Long.class);
            v153[0] = v159;
            v153[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v162 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v164 = new Object[3];
            v164[0] = v137;
            v164[1] = "r";
            v164[2] = v162;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v178 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v178 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v170 = NewGlobalRef(v178);
            v178 = sub_46EF4360ED20(env, 50327, v170);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v182 = (int)(v25.booleanValue());
        v183 = arg0.iterator();
        v190 = v182;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v183 == 0) {
                // goto LABEL_139;
            }
            v182 = (int)(v183.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v182) == 0) {
                // goto LABEL_170;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v183 == 0) {
                // goto LABEL_139;
            }
            v182 = v183.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (AY.class == 0) {
                // goto LABEL_4;
            }
            if ((v182 instanceof AY) == 0) {
                // goto LABEL_140;
            }
            if (((int)(NativeSupport.raw(50328, v178))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v34 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v36 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v36[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v36[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v36[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v43 = MethodType.methodType();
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
                v188 = v34.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v47 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v47[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v47[1] = Long.TYPE;
                v47[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v56 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v58 = new Object[3];
                v58[0] = v34;
                v58[1] = "\u00c0";
                v58[2] = v56;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v178 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v178 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v64 = NewGlobalRef(v178);
                v178 = sub_46EF4360ED20(env, 50328, v64);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Object[3];
            v66[0] = v182;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v71 = Long.valueOf();
            v66[1] = v71;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v72 = Long.valueOf();
            v66[2] = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v76 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if ((v76 != 0) || (v182 = v190, ((int)v190) != 0)) {
                if (C0E.class == 0) {
                    // goto LABEL_4;
                }
                v79 = new C0E();
                if (v79 == 0) {
                    // goto LABEL_4;
                }
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v79 == 0) {
                    // goto LABEL_139;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v182 = v190;
                if (((int)(NativeSupport.raw(50330, v178))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v83 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v85 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v85[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v85[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v85[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v92 = MethodType.methodType();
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
                    v193 = v83.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v96 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v96[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v96[1] = Long.TYPE;
                    v96[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v105 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v107 = new Object[3];
                    v107[0] = v83;
                    v107[1] = "\u00c0";
                    v107[2] = v105;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v178 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v178 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v113 = NewGlobalRef(v178);
                    v178 = sub_46EF4360ED20(env, 50330, v113);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v115 = new Object[3];
                v115[0] = v182;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v120 = Long.valueOf();
                v115[1] = v120;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v121 = Long.valueOf();
                v115[2] = v121;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v125 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (C0E.class == 0) {
                    // goto LABEL_4;
                }
                if (self.w == 0) {
                    // goto LABEL_4;
                }
                if (v79 == 0) {
                    // goto LABEL_139;
                }
                v79.w(v125);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CJG.class == 0) {
                    // goto LABEL_4;
                }
                if (self.e == 0) {
                    // goto LABEL_4;
                }
                if (v11 == 0) {
                    // goto LABEL_139;
                }
                v11.e(v79);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v182) != 0) {
                    // label LABEL_170:
                    if (0 != 0) {
                        PopLocalFrame(v11);
                    }
                    return null;
                }
                if (0 >= 0xFF) {
                    // label LABEL_136:
                    // goto LABEL_137;
                }
            } else {
                if (0 >= 0xFF) {
                    // goto LABEL_136;
                }
            }
            v129 = 0 + 1;
            // label LABEL_137:
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        // goto LABEL_4;
        // label LABEL_139:
        // label LABEL_140:
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3920b810  ((La/xr;La/CJG;)V)
    // lift confidence: medium
    public static void V(xr arg0, CJG arg1) {
            long v11;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v37;
            long v44;
            long v52;
            long v54;
            long v59;
            long v62;
            long v70;
            long v77;
            long v80;
            long v87;
            long v91;
            long v97;
            long v99;
            long v101;
            long v107;
            long v115;
            long v118;
            long v127;
            long v129;
            long v133;
            long v143;
            long v144;
            long v145;
            long v146;
            long v149;

        if (((int)(NativeSupport.raw(50331, v143))) == 0) {
            v145 = Object.lookup();
            v37 = env;
            NativeSupport.raw(a1, Void.class);
            v144 = new Class[0];
            v149 = MethodType.methodType();
            v44 = new Class[3];
            v44[0] = xr.class;
            v44[1] = Long.TYPE;
            v44[2] = CJG.class;
            v52 = MethodType.methodType();
            v54 = MethodHandleNatives.linkMethodHandleConstant();
            v59 = new Class[0];
            v146 = MethodType.methodType();
            return;
            v62 = new Class[6];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v62[3] = MethodType.class;
            v62[4] = MethodHandle.class;
            v62[5] = MethodType.class;
            v70 = MethodType.methodType();
            v145.findStatic();
            return;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, xr.class);
            v77[1] = Long.TYPE;
            v77[2] = CJG.class;
            v87 = MethodType.methodType();
            v91 = new Object[6];
            v91[0] = v145;
            v91[1] = "run";
            v91[2] = v87;
            v91[3] = v149;
            v91[4] = v54;
            v91[5] = v146;
            v143 = InternalUtil.invokeMethodHandle();
            v143 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(a1, 50331, v97);
        }
        v11 = new Object[3];
        v11[0] = arg0;
        v15 = Long.valueOf();
        v11[1] = v15;
        v11[2] = arg1;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(50332, v143))) == 0) {
            v99 = Object.lookup();
            return;
            v101 = new Class[3];
            v101[0] = MethodHandles.Lookup.class;
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v107 = MethodType.methodType();
            return;
            v99.findStatic();
            v115 = new Class[3];
            v118 = env;
            NativeSupport.raw(a1, v115, 0, Object.class);
            v115[1] = Long.TYPE;
            v115[2] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v99;
            v129[1] = "r";
            v129[2] = v127;
            v143 = InternalUtil.invokeMethodHandle();
            v143 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(a1, 50332, v133);
        }
        v22 = new Object[3];
        v22[0] = v19;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3920cf40  ((La/xr;JLa/CJG;)V)
    // lift confidence: low
    private static void lambda$read$0(xr arg0, long arg1, CJG arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v31;
            long v36;
            long v37;
            long v41;
            int v43;
            long v54;
            long v56;
            long v57;
            long v60;
            long v63;
            long v65;
            long v68;
            long v73;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            int v102;
            long v112;
            long v114;
            long v121;
            long v129;
            long v135;
            long v138;
            long v140;
            long v146;
            long v148;
            long v150;
            long v156;
            long v161;
            long v164;
            long v172;
            long v174;
            long v180;
            long v181;
            int v184;
            long v189;
            long v191;
            long v194;
            long v196;
            long v201;
            long v202;
            long v206;
            long v207;
            long v210;
            long v212;
            long v219;
            long v224;
            long v233;
            long v235;
            long v241;
            int v246;
            long v268;
            long v270;
            long v277;
            long v285;
            long v295;
            long v297;
            long v303;
            long v305;
            long v310;
            long v311;
            long v315;
            long v318;
            long v319;
            long v322;
            long v325;
            long v326;
            long v330;
            long v331;
            long v337;
            long v338;
            long v342;
            long v344;
            long v345;
            byte v346;
            long v348;
            long v349;
            long v353;
            long v358;
            long v359;
            long v363;
            long v365;
            long v367;
            long v374;
            long v379;
            long v388;
            long v390;
            long v396;
            long v398;
            long v405;
            long v407;
            long v413;
            long v414;
            long v419;
            long v421;
            long v424;
            long v426;
            long v432;
            long v435;
            long v440;
            long v441;
            long v445;
            long v447;
            long v449;
            long v456;
            long v461;
            long v470;
            long v472;
            long v478;
            long v480;
            long v483;
            long v484;
            long v490;
            long v496;
            long v497;
            long v498;
            long v504;
            long v506;
            long v507;
            long v508;
            long v511;
            long v528;

        if (gO.class == 0) {
            // goto LABEL_4;
        }
        if (gO.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = gO.a ^ arg1;
        if (((int)(NativeSupport.raw(50333, v496))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v112 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v114 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v114[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v114[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v114[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v121 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v112.findStatic();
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
            v129 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v135 = GetStaticObjectField(Long.class);
            v129[0] = v135;
            v129[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v140 = new Object[3];
            v140[0] = v112;
            v140[1] = "r";
            v140[2] = v138;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v496 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v496 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v146 = NewGlobalRef(v496);
            v496 = sub_46EF4360ED20(a1, 50333, v146);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v13 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v13[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v13[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v497 = (int)(v23.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v27 = new HashMap();
        if (v27 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v27 == 0) {
            // goto LABEL_221;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v504 = v497;
        if (((int)(NativeSupport.raw(50334, v496))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v148 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v150 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v150[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v150[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v150[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v156 = MethodType.methodType();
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
            v148.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v161 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v164 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v161[1] = Long.TYPE;
            v161[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v174 = new Object[3];
            v174[0] = v148;
            v174[1] = "\u00c0";
            v174[2] = v172;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v496 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v496 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v180 = NewGlobalRef(v496);
            v496 = sub_46EF4360ED20(a1, 50334, v180);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v31 = new Object[3];
        v31[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v36 = Long.valueOf();
        v31[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v37 = Long.valueOf();
        v31[2] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v41 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v41 == 0) {
            // goto LABEL_221;
        }
        v497 = v41.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v43 = -(v11 != 1);
        if (v11 <= 0) {
        }
        v508 = 1;
        while (1) {
            v506 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v497 == 0) {
                // goto LABEL_221;
            }
            v497 = (int)(v497.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v497) == 0) {
                break;
            }
            v498 = (int)v508;
            if (((int)v508) >= 0) {
                // goto LABEL_228;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v497 == 0) {
                // goto LABEL_218;
            }
            v497 = v497.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (AY.class == 0) {
                // goto LABEL_4;
            }
            if ((v497 instanceof AY) == 0) {
                // goto LABEL_219;
            }
            if (((int)v504) != 0) {
                // goto LABEL_227;
            }
            if (((int)(NativeSupport.raw(50335, v496))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_171;
                }
                if (lookup == 0) {
                    // goto LABEL_171;
                }
                v54 = Object.lookup();
                // goto LABEL_171;
                v56 = env;
                if (Class.class == 0) {
                    // goto LABEL_157;
                }
                v57 = NativeSupport.raw(a1, 3, Class.class, 0);
                v56 = env;
                // label LABEL_157:
                v181 = NativeSupport.raw(a1);
                // goto LABEL_172;
                NativeSupport.raw(a1, v57, 2, v60);
                if (methodType == 0) {
                    // goto LABEL_171;
                }
                v63 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                // goto LABEL_171;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_171;
                }
                v65 = env;
                if (self.findStatic == 0) {
                    v181 = NativeSupport.raw(a1);
                    // goto LABEL_172;
                }
                v484 = NativeSupport.raw(a1, "a");
                v528 = v54.findStatic();
                // goto LABEL_171;
                v56 = env;
                if (Class.class == 0) {
                    // goto LABEL_157;
                }
                v68 = NativeSupport.raw(a1, 3, Class.class, 0, v484, v63, MethodHandles.Lookup.class);
                v56 = env;
                if (Object.class == 0) {
                    // goto LABEL_157;
                }
                NativeSupport.raw(a1, v68, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_171;
                }
                v73 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_216;
                }
                v75 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v68[1] = v75;
                v68[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_171;
                }
                v78 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                v56 = env;
                if (Object.class == 0) {
                    // goto LABEL_157;
                }
                v80 = NativeSupport.raw(a1, 3, Object.class, 0, v68);
                v80[0] = v54;
                v80[1] = "\u00c0";
                v80[2] = v78;
                if (InternalUtil.class == 0) {
                    // goto LABEL_171;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_171;
                }
                v496 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_171;
                }
                v496 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_171;
                }
                v86 = NewGlobalRef(v496);
                v496 = sub_46EF4360ED20(a1, 50335, v86);
            }
            v88 = env;
            if (Object.class == 0) {
                v189 = NativeSupport.raw(a1);
                v191 = env;
                if (Pl.class == 0) {
                    // goto LABEL_224;
                }
                if ((NativeSupport.raw(a1, v189, Pl.class)) == 0) {
                    // goto LABEL_225;
                }
                // label LABEL_174:
                if (((int)(NativeSupport.raw(50336, v496))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v210 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v212 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v212[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v212[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v212[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v219 = MethodType.methodType();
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
                    v210.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v224 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v224[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v224[1] = Long.TYPE;
                    v224[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v233 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v235 = new Object[3];
                    v235[0] = v210;
                    v235[1] = "r";
                    v235[2] = v233;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v496 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v496 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v241 = NewGlobalRef(v496);
                    v496 = sub_46EF4360ED20(a1, 50336, v241);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v196 = new Object[3];
                v196[0] = v189;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v201 = Long.valueOf();
                v196[1] = v201;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v202 = Long.valueOf();
                v196[2] = v202;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v206 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v206 != 0) {
                    // goto LABEL_185;
                }
                // label LABEL_218:
                // label LABEL_219:
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // label LABEL_220:
                // goto LABEL_4;
            }
            v89 = NativeSupport.raw(a1, 3, Object.class, 0);
            v89[0] = 0x148ED9C7EB063C45;
            if (Long.class == 0) {
                // goto LABEL_171;
            }
            if (Long.class == 0) {
                // goto LABEL_171;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_171;
            }
            v95 = Long.valueOf();
            v89[1] = v95;
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            v96 = Long.valueOf();
            v89[2] = v96;
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_171;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_171;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_171;
            }
            v100 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            if (Map.class == 0) {
                // goto LABEL_171;
            }
            if (self.putIfAbsent == 0) {
                // goto LABEL_171;
            }
            if (v206 == 0) {
                v73 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_171:
                    v181 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_216:
                    v181 = NativeSupport.raw(a1);
                }
                // label LABEL_172:
                v194 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v181, Pl.class)) != 0) {
                        // goto LABEL_174;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v181);
                // goto LABEL_4;
            }
            v497 = v206.putIfAbsent(v100);
            if (NativeSupport.hasException()) {
                // goto LABEL_171;
            }
            v497 = 0;
            if (((int)v506) >= 0xFF) {
            } else {
                v102 = v506 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (CJG.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg2 == 0) {
            // label LABEL_221:
            // label LABEL_222:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_220;
        }
        v497 = arg2.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        while (1) {
            while (1) {
                // label LABEL_227:
                // label LABEL_228:
                v507 = v506;
                if (v11 <= 0) {
                    v246 = -(v11 != 0);
                }
                v498 = v246;
                if (v11 > 0) {
                    if (Iterator.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.hasNext == 0) {
                        // goto LABEL_4;
                    }
                    if (v497 == 0) {
                        // goto LABEL_218;
                    }
                    v497 = (int)(v497.hasNext());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v497) == 0) {
                        // goto LABEL_4;
                    }
                    if (self.next == 0) {
                        // goto LABEL_4;
                    }
                    if (v497 == 0) {
                        // goto LABEL_218;
                    }
                    v497 = v497.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                if (CJQ.class == 0) {
                    // goto LABEL_4;
                }
                if ((v497 instanceof CJQ) == 0) {
                    // goto LABEL_350;
                }
                v498 = ((int)v504) | 0x5E609AE400000000;
                if (v11 <= 0x5E609AE467E70C4F) {
                    break;
                }
                if (((int)v504) != 0) {
                    // goto LABEL_285;
                }
                // label LABEL_251:
                if (CJQ.class == 0) {
                    // goto LABEL_360;
                }
                if (self.e == 0) {
                    // goto LABEL_360;
                }
                if (v497 == 0) {
                    v325 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_360:
                        v326 = NativeSupport.exceptionOccurred();
                    } else {
                        v326 = NativeSupport.raw(a1);
                    }
                    v322 = env;
                    if ((NativeSupport.raw(a1, v326, Pl.class)) != 0) {
                        // goto LABEL_363;
                    }
                    v346 = v326 instanceof Pl;
                    // label LABEL_460:
                    if (v346 != 0) {
                        // goto LABEL_461;
                    }
                    // goto LABEL_225;
                    // goto LABEL_377;
                }
                v497 = v497.e();
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                v498 = __PAIR64__((int)(v11 >>> 32), v246);
                if (v11 <= 0) {
                    // goto LABEL_273;
                }
                if (C0E.class == 0) {
                    // goto LABEL_353;
                }
                if (self.O == 0) {
                    // goto LABEL_353;
                }
                if (v497 == 0) {
                    // goto LABEL_351;
                }
                v497 = v497.O();
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                if (Set.class == 0) {
                    // goto LABEL_353;
                }
                if (self.isEmpty == 0) {
                    // goto LABEL_353;
                }
                if (v497 == 0) {
                    // label LABEL_351:
                    v318 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_353:
                        v319 = NativeSupport.exceptionOccurred();
                    } else {
                        v319 = NativeSupport.raw(a1);
                    }
                    v322 = env;
                    if ((NativeSupport.raw(a1, v319, Pl.class)) == 0) {
                        if ((v319 instanceof Pl) == 0) {
                            // goto LABEL_225;
                        }
                        // label LABEL_461:
                        // label LABEL_462:
                        if (((int)(NativeSupport.raw(50339, v496))) != 0) {
                            // label LABEL_463:
                            v435 = new Object[3];
                            v435[0] = v319;
                            v440 = Long.valueOf();
                            v435[1] = v440;
                            v441 = Long.valueOf();
                            v435[2] = v441;
                            v445 = InternalUtil.invokeSpread();
                            if (v445 == 0) {
                                // goto LABEL_221;
                            }
                            // label LABEL_185:
                            v207 = env;
                            // label LABEL_226:
                            NativeSupport.raw(a1);
                        } else {
                            v447 = Object.lookup();
                            v449 = new Class[3];
                            v449[0] = MethodHandles.Lookup.class;
                            v449[1] = String.class;
                            v449[2] = MethodType.class;
                            v456 = MethodType.methodType();
                            v447.findStatic();
                            v461 = new Class[3];
                            v461[0] = Object.class;
                            v461[1] = Long.TYPE;
                            v461[2] = Long.TYPE;
                            v470 = MethodType.methodType();
                            v472 = new Object[3];
                            v472[0] = v447;
                            v472[1] = "r";
                            v472[2] = v470;
                            v496 = InternalUtil.invokeMethodHandle();
                            v496 = InternalUtil.spreadOf();
                            v478 = NewGlobalRef(v496);
                            v496 = sub_46EF4360ED20(a1, 50339, v478);
                            // goto LABEL_463;
                        }
                        // goto LABEL_4;
                    }
                    // label LABEL_363:
                    if (((int)(NativeSupport.raw(50338, v496))) != 0) {
                        // label LABEL_364:
                        v330 = env;
                        v331 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v331[0] = v319;
                        v337 = Long.valueOf();
                        v331[1] = v337;
                        v338 = Long.valueOf();
                        v331[2] = v338;
                        v342 = InternalUtil.invokeSpread();
                        if (v342 != 0) {
                            Throw();
                            // goto LABEL_382;
                        }
                        v480 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_382;
                        v345 = NativeSupport.raw(a1);
                        // label LABEL_458:
                        v191 = env;
                        v346 = NativeSupport.raw(a1, v345, Pl.class);
                        // goto LABEL_460;
                        // label LABEL_224:
                        NativeSupport.raw(a1);
                        // goto LABEL_225;
                        // label LABEL_382:
                        v345 = NativeSupport.exceptionOccurred();
                        // goto LABEL_458;
                        // label LABEL_457:
                        v345 = NativeSupport.raw(a1);
                        // goto LABEL_458;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_382;
                    }
                    if (lookup == 0) {
                        // goto LABEL_382;
                    }
                    v344 = Object.lookup();
                    // goto LABEL_382;
                    v330 = env;
                    if (Class.class == 0) {
                        // goto LABEL_457;
                    }
                    v398 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v330 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_457;
                    }
                    NativeSupport.raw(a1, v398, 0, MethodHandles.Lookup.class);
                    v330 = env;
                    if (String.class == 0) {
                        // goto LABEL_457;
                    }
                    NativeSupport.raw(a1, v398, 1, String.class);
                    v330 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_457;
                    }
                    NativeSupport.raw(a1, v398, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_382;
                    }
                    v405 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_382;
                    }
                    // goto LABEL_382;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_382;
                    }
                    v407 = env;
                    if (self.findStatic == 0) {
                        v345 = NativeSupport.raw(a1);
                        // goto LABEL_458;
                    }
                    v490 = NativeSupport.raw(a1, "a");
                    v504 = v344.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_382;
                    }
                    v413 = env;
                    if (Class.class == 0) {
                        // goto LABEL_502;
                    }
                    v414 = NativeSupport.raw(a1, 3, Class.class, 0, v490, v405, MethodHandles.Lookup.class);
                    v413 = env;
                    if (Object.class == 0) {
                        // goto LABEL_502;
                    }
                    NativeSupport.raw(a1, v414, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_456;
                    }
                    v419 = env;
                    if (Long.TYPE == 0) {
                        v432 = NativeSupport.raw(a1);
                        // goto LABEL_508;
                    }
                    v421 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v414[1] = v421;
                    v414[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_456;
                    }
                    v424 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_456;
                    }
                    v413 = env;
                    if (Object.class != 0) {
                        v426 = NativeSupport.raw(a1, 3, Object.class, 0, v414);
                        v426[0] = v344;
                        v426[1] = "r";
                        v426[2] = v424;
                        v496 = InternalUtil.invokeMethodHandle();
                        v496 = InternalUtil.spreadOf();
                        v483 = NewGlobalRef(v496);
                        v496 = sub_46EF4360ED20(a1, 50338, v483);
                        // goto LABEL_364;
                        // label LABEL_456:
                        v432 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_502:
                        v432 = NativeSupport.raw(a1);
                    }
                    // label LABEL_508:
                    if ((v432 instanceof Pl) != 0) {
                        // goto LABEL_462;
                    }
                    v207 = env;
                    // goto LABEL_226;
                    NativeSupport.exceptionOccurred();
                    // label LABEL_378:
                    // goto LABEL_225;
                    // label LABEL_377:
                    NativeSupport.raw(a1);
                    // goto LABEL_378;
                }
                v497 = (int)(v432.isEmpty());
                if (NativeSupport.hasException()) {
                    // goto LABEL_353;
                }
                if (((int)v497) != 0) {
                    v497 = 0;
                    v184 = v507 + 1;
                    if (((int)(v507 + 1)) < 0x100) {
                        // goto LABEL_349;
                    }
                } else {
                    if (CJQ.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.e == 0) {
                        // goto LABEL_4;
                    }
                    if (v497 == 0) {
                        // goto LABEL_400;
                    }
                    v497 = v497.e();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // label LABEL_273:
                    if (C0E.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.O == 0) {
                        // goto LABEL_4;
                    }
                    if (v497 == 0) {
                        // goto LABEL_221;
                    }
                    v497 = v497.O();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Set.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.iterator == 0) {
                        // goto LABEL_4;
                    }
                    if (v497 == 0) {
                        // goto LABEL_221;
                    }
                    v497 = v497.iterator();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.next == 0) {
                        // goto LABEL_4;
                    }
                    if (v497 == 0) {
                        // goto LABEL_221;
                    }
                    v497 = v497.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // label LABEL_285:
                    LOBYTE(arg0) = 1;
                    if (Map.Entry.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((v497 instanceof Map.Entry) == 0) {
                        // goto LABEL_350;
                    }
                    if (Map.Entry.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getKey == 0) {
                        // goto LABEL_4;
                    }
                    if (v497 == 0) {
                        // goto LABEL_221;
                    }
                    v498 = v497.getKey();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.get == 0) {
                        // goto LABEL_4;
                    }
                    if (v27 == 0) {
                        // goto LABEL_221;
                    }
                    v497 = v27.get(v498);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (AY.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((v497 instanceof AY) == 0) {
                        // goto LABEL_350;
                    }
                    v498 = v504;
                    if ((((int)arg0) & (v497 == 0)) == 1) {
                        v497 = v504;
                    } else {
                        if (Map.Entry.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getValue == 0) {
                            // goto LABEL_4;
                        }
                        if (v497 == 0) {
                            // goto LABEL_221;
                        }
                        v498 = v497.getValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (CJQ.class == 0) {
                            // goto LABEL_4;
                        }
                        if ((v498 instanceof CJQ) == 0) {
                            // label LABEL_350:
                            // goto LABEL_222;
                        }
                        if (((int)(NativeSupport.raw(50341, v496))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v268 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v270 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v270[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v270[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v270[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v277 = MethodType.methodType();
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
                            v511 = v268.findStatic();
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
                            v285 = new Class[4];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v285[0] = Object.class;
                            v285[1] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v285[2] = Long.TYPE;
                            v285[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v295 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v297 = new Object[3];
                            v297[0] = v268;
                            v297[1] = "r";
                            v297[2] = v295;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v496 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v496 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v303 = NewGlobalRef(v496);
                            v496 = sub_46EF4360ED20(a1, 50341, v303);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v305 = new Object[4];
                        v305[0] = v497;
                        v305[1] = v498;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v310 = Long.valueOf();
                        v305[2] = v310;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v311 = Long.valueOf();
                        v305[3] = v311;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v315 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.booleanValue == 0) {
                            // goto LABEL_4;
                        }
                        v497 = (int)(v315.booleanValue());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v497 = v504;
                        if (((int)arg0) == 0) {
                            // goto LABEL_4;
                        }
                    }
                    v184 = v507 + 1;
                    if (((int)(v507 + 1)) < 0x100) {
                        // label LABEL_349:
        }
                }
            }
            if (((int)v504) != 0) {
                // goto LABEL_285;
            }
            if (CJQ.class == 0) {
                // goto LABEL_386;
            }
            if (self.p == 0) {
                // goto LABEL_386;
            }
            if (v497 == 0) {
                break;
            }
            v497 = (int)(v497.p());
            if (NativeSupport.hasException()) {
                // goto LABEL_386;
            }
            if (((int)v497) != 0) {
                v498 = 0;
                // goto LABEL_251;
            }
            v184 = v507 + 1;
            if (((int)(v507 + 1)) < 0x100) {
                // goto LABEL_349;
            }
        }
        v348 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_386:
            v349 = NativeSupport.exceptionOccurred();
        } else {
            v349 = NativeSupport.raw(a1);
        }
        v191 = env;
        if (Pl.class == 0) {
            // goto LABEL_224;
        }
        if ((NativeSupport.raw(a1, v349, Pl.class)) == 0) {
            // label LABEL_225:
            v207 = env;
            // goto LABEL_226;
        }
        if (((int)(NativeSupport.raw(50337, v496))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v365 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v367 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v367[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v367[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v367[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v374 = MethodType.methodType();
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
            v365.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v379 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v379[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v379[1] = Long.TYPE;
            v379[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v388 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v390 = new Object[3];
            v390[0] = v365;
            v390[1] = "r";
            v390[2] = v388;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v496 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v496 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v396 = NewGlobalRef(v496);
            v496 = sub_46EF4360ED20(a1, 50337, v396);
        }
        v353 = new Object[3];
        v353[0] = v349;
        v358 = Long.valueOf();
        v353[1] = v358;
        v359 = Long.valueOf();
        v353[2] = v359;
        v363 = InternalUtil.invokeSpread();
        if (v363 != 0) {
            // goto LABEL_185;
        }
        // label LABEL_400:
        // goto LABEL_219;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    public static void B(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean H() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean n() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39212df0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39212e00  ((JJ)I)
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
        if (gO.class == 0) {
            // goto LABEL_138;
        }
        if (gO.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gO.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= gO.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (gO.c[0] != 0) {
            // goto LABEL_7;
        }
        if (gO.class == 0) {
            // goto LABEL_138;
        }
        if (gO.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (gO.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= gO.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((gO.b[0] != 0) && ((gO.b[0] instanceof String) != 0)) {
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
                    v62 = ((-19) + ((v5 >> 35) & 0x7F)) + ((((-19) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = gO.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (gO.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = gO.b[0].toCharArray();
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
                        if (gO.class == 0) {
                            break;
                        }
                        if (gO.c == 0) {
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
                        if (gO.c == 0) {
                            // goto LABEL_135;
                        }
                        gO.c[(int)v6] = v50;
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

    // native EA: 0x46ef39213e20  (()V)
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
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            long v111;
            long v112;
            long v113;
            long v114;
            long v115;
            long v116;
            long v117;
            long v118;
            long v119;
            long v120;
            long v121;
            long v122;
            long v123;
            long v124;
            long v125;
            Object[] v155 = new Object[3];
            Object[] v157 = new Object[3];
            Object[] v159 = new Object[4];
            Object[] v161 = new Object[4];
            Object[] v163 = new Object[5];
            Object[] v165 = new Object[8];
            Object[] v168 = new Object[4];
            Object[] v169 = new Object[4];
            Object[] v170 = new Object[8];
            Object[] v172 = new Object[8];
            Object[] v174 = new Object[6];
            Object[] v175 = new Object[6];
            Object[] v176 = new Object[6];
            Object[] v177 = new Object[11];

        if (((int)(NativeSupport.raw(50342, v125))) != 0) {
            if (gO.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x4B002A006D005A);
            v125 = v35.intern();
            v37 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(env, 50342, v37);
            if (gO.b == 0) {
                // goto LABEL_70;
            }
        }
        gO.b[0] = v125;
        gO.b[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(50343, v124))) != 0) {
            if (gO.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v124 = v39.intern();
            v41 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(env, 50343, v41);
            if (gO.c == 0) {
                // goto LABEL_70;
            }
        }
        gO.c[1] = v124;
        gO.b[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(50344, v123))) != 0) {
            if (gO.c != 0) {
                // goto LABEL_27;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v123 = v42.intern();
            v44 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(env, 50344, v44);
            if (gO.c != 0) {
                // label LABEL_27:
                gO.c[2] = v123;
                if (((int)(NativeSupport.raw(50345, v122))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0xC002B00050065);
                    v122 = v45.intern();
                    v47 = NewGlobalRef(v122);
                    v122 = sub_46EF4360ED20(env, 50345, v47);
                }
                gO.b[3] = v122;
                if (((int)(NativeSupport.raw(50346, v121))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0xD0016003A0069);
                    v121 = v48.intern();
                    v50 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 50346, v50);
                }
                gO.b[4] = v121;
                if (((int)(NativeSupport.raw(50347, v120))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x10077007C0054);
                    v120 = v51.intern();
                    v53 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 50347, v53);
                }
                gO.b[5] = v120;
                if (((int)(NativeSupport.raw(50348, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v119 = v54.intern();
                    v56 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 50348, v56);
                }
                gO.b[6] = v119;
                if (((int)(NativeSupport.raw(50349, v118))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x4C000900470074);
                    v118 = v57.intern();
                    v59 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 50349, v59);
                }
                gO.b[7] = v118;
                if (((int)(NativeSupport.raw(50350, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v60 = NativeSupport.newString(stack);
                    v117 = v60.intern();
                    v62 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 50350, v62);
                }
                gO.b[8] = v117;
                if (((int)(NativeSupport.raw(50351, v116))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x40004C0075005C);
                    v116 = v63.intern();
                    v65 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 50351, v65);
                }
                gO.b[9] = v116;
                if (((int)(NativeSupport.raw(50352, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v115 = v66.intern();
                    v68 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 50352, v68);
                }
                gO.b[10] = v115;
                if (((int)(NativeSupport.raw(50353, v114))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&0x56002E0046001D);
                    v114 = v69.intern();
                    v71 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 50353, v71);
                }
                gO.b[11] = v114;
                if (((int)(NativeSupport.raw(50354, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v113 = v72.intern();
                    v74 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 50354, v74);
                }
                gO.b[12] = v113;
                if (((int)(NativeSupport.raw(50355, v112))) != 0) {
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
                    v75 = NativeSupport.newString(stack);
                    v112 = v75.intern();
                    v77 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 50355, v77);
                }
                gO.b[13] = v112;
                if (((int)(NativeSupport.raw(50356, v111))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v111 = v78.intern();
                    v80 = NewGlobalRef(v111);
                    v111 = sub_46EF4360ED20(env, 50356, v80);
                }
                gO.b[14] = v111;
                if (((int)(NativeSupport.raw(50357, v110))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v110 = v81.intern();
                    v83 = NewGlobalRef(v110);
                    v110 = sub_46EF4360ED20(env, 50357, v83);
                }
                gO.b[15] = v110;
                if (((int)(NativeSupport.raw(50358, v109))) != 0) {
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
                    v85 = NativeSupport.newString(stack);
                    v109 = v85.intern();
                    v87 = NewGlobalRef(v109);
                    v109 = sub_46EF4360ED20(env, 50358, v87);
                }
                gO.b[16] = v109;
                if (((int)(NativeSupport.raw(50359, v108))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v108 = v89.intern();
                    v91 = NewGlobalRef(v108);
                    v108 = sub_46EF4360ED20(env, 50359, v91);
                }
                gO.b[17] = v108;
                if (((int)(NativeSupport.raw(50360, v107))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v107 = v93.intern();
                    v95 = NewGlobalRef(v107);
                    v107 = sub_46EF4360ED20(env, 50360, v95);
                }
                gO.b[18] = v107;
                if (((int)(NativeSupport.raw(50361, v106))) != 0) {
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
                    v97 = NativeSupport.newString(stack);
                    v106 = v97.intern();
                    v99 = NewGlobalRef(v106);
                    v106 = sub_46EF4360ED20(env, 50361, v99);
                }
                gO.b[19] = v106;
                if (((int)(NativeSupport.raw(50362, v105))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v105 = v101.intern();
                    v103 = NewGlobalRef(v105);
                    v105 = sub_46EF4360ED20(env, 50362, v103);
                }
                gO.b[20] = v105;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef39216180  ((JJ)Ljava/lang/Class;)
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

        v53 = gO.a(arg0);
        v54 = v53;
        if (gO.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= gO.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((gO.b[0] == 0) || (v15 = gO.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((gO.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (gO.class == 0) {
            // goto LABEL_41;
        }
        if (gO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (gO.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, gO.class, gO.c);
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
        if (gO.class == 0) {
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
        if (gO.class == 0) {
            // goto LABEL_41;
        }
        if (gO.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, gO.class, gO.b);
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

    // native EA: 0x46ef39216960  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39216de0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (gO.class == 0) {
            // goto LABEL_4;
        }
        if (gO.a == 0) {
            // goto LABEL_4;
        }
        v30 = gO.a(arg0);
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
                if (gO.class == 0) {
                    // goto LABEL_4;
                }
                if (gO.b == 0) {
                    // goto LABEL_4;
                }
                v30 = gO.b(v30);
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

    // native EA: 0x46ef392171c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (gO.class == 0) {
            // goto LABEL_4;
        }
        if (gO.a == 0) {
            // goto LABEL_4;
        }
        v150 = gO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gO.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (gO.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= gO.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (gO.b[0] != 0) {
            v16 = gO.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (gO.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (gO.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < gO.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (gO.c[0] != 0) {
                        v150 = gO.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (gO.c[0] != 0) {
                            v150 = gO.c[0].substring(v151);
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
                            if (gO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gO.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = gO.b(v150);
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
                            if (gO.c[0] != 0) {
                                v150 = gO.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (gO.c[0] != 0) {
                                    v150 = gO.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (gO.c[0] != 0) {
                                        v150 = gO.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = gO.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (gO.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = gO.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (gO.b == 0) {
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
                                                if (gO.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                gO.b[(int)v151] = v124;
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
                                                        if (gO.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (gO.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = gO.b(v150);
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
                                            if (gO.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gO.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(50363, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 50363, v94);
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
                                                if (((int)(NativeSupport.raw(50364, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 50364, v148);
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
                                            if (gO.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = gO.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = gO.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (gO.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (gO.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = gO.b(&0x328EC2C6AEE95);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = gO.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (gO.class == 0) {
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
        v108 = gO.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (gO.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = gO.b[0].getKey();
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

    // native EA: 0x46ef392191a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39219920  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (gO.class == 0) {
            // goto LABEL_4;
        }
        if (gO.a == 0) {
            // goto LABEL_4;
        }
        v37 = gO.a(arg0);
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
                if (gO.class == 0) {
                    // goto LABEL_4;
                }
                if (gO.b == 0) {
                    // goto LABEL_4;
                }
                v37 = gO.b(v37);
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

    // native EA: 0x46ef39219d80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (gO.class == 0) {
            // goto LABEL_4;
        }
        if (gO.a == 0) {
            // goto LABEL_4;
        }
        v315 = gO.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (gO.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (gO.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= gO.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((gO.b[0] == 0) || (v16 = gO.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = gO.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (gO.b[0] != 0) {
                v315 = gO.b[0].getKey();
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
        if (gO.class == 0) {
            // goto LABEL_4;
        }
        if (gO.b == 0) {
            // goto LABEL_4;
        }
        v315 = gO.b(v315);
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
                if (gO.class == 0) {
                    // goto LABEL_4;
                }
                if (gO.b == 0) {
                    // goto LABEL_4;
                }
                v315 = gO.b(v315);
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
        if (gO.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (gO.a == 0) {
                // goto LABEL_4;
            }
            v315 = gO.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(50365, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 50365, v105);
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
                v315 = gO.b(&0x328EC2C6AEE95);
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
                            if (gO.class == 0) {
                                // goto LABEL_4;
                            }
                            if (gO.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = gO.b(v315);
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
                        if (gO.b == 0) {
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
                        if (gO.b == 0) {
                            // goto LABEL_289;
                        }
                        gO.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(50366, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 50366, v172);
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
                        if (((int)(NativeSupport.raw(50367, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 50367, v197);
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
                        if (gO.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gO.b[0].getName();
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
                        if (gO.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = gO.b[0].getName();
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
                                if (((int)(NativeSupport.raw(50368, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 50368, v223);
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
                        if (gO.class == 0) {
                            // goto LABEL_4;
                        }
                        if (gO.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = gO.b(&0x328EC2C6AEE95);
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
            if (gO.class == 0) {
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

    // native EA: 0x46ef3921d2a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 215) {
            if ((((int)v138) != 108) && (((int)v138) != 120)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 250) || (((int)v138) == 216)) {
            // label LABEL_11:
            if (gO.class == 0) {
                // goto LABEL_22;
            }
            if (gO.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (gO.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, gO.class, gO.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (gO.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, gO.class, gO.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (gO.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, gO.class, gO.a, arg4);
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
                        case 108:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 120:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 250:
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
        if (gO.class == 0) {
            // goto LABEL_22;
        }
        if (gO.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, gO.class, gO.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (gO.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, gO.class, gO.b);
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
        if (gO.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, gO.class, gO.a, arg4);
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
                                if (v138 == 114) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 192) {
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
        if (((int)(NativeSupport.raw(50369, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 50369, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(50370, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 50370, v110);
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
        if (((int)(NativeSupport.raw(50371, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 50371, v113);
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

    // native EA: 0x46ef3921f0f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = gO.a(arg0);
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

    // native EA: 0x46ef3921f7a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (gO.class == 0) {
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
        if (gO.class == 0) {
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
        if (((int)(NativeSupport.raw(50372, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 50372, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(50373, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 50373, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(50374, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 50374, v79);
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
            super.<init>(v86, gO.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39220950  (()V)
    // lift confidence: medium
    private static void _2ce775cf2b8848a669a26814d58b0cb5() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v40;
            long v45;
            long v46;
            long v52;
            long v54;
            long v61;
            long v69;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v96;
            long v104;
            long v109;
            long v118;
            long v120;
            long v124;
            long v129;
            long v130;

        v130 = Object.lookup();
        if (v130 != 0) {
            v130 = v130.lookupClass();
            v130 = odd.Cv(v130);
            gO.a = v130;
            v13 = gO.a ^ 0x777E2643DAA;
            v130 = (int)(((gO.a ^ 0x777E2643DAA) >> 32) >>> 32);
            v130 = 21;
            v130 = new Object[(int)v130];
            if (v130 != 0) {
                gO.b = v130;
                v130 = 21;
                v130 = new String[(int)v130];
                if (v130 != 0) {
                    gO.c = v130;
                    gO.a();
                    if (((int)(NativeSupport.raw(50375, v129))) == 0) {
                        v52 = Object.lookup();
                        return;
                        v54 = new Class[3];
                        v54[0] = MethodHandles.Lookup.class;
                        v54[1] = String.class;
                        v54[2] = MethodType.class;
                        v61 = MethodType.methodType();
                        v52.findStatic();
                        v69 = new Class[2];
                        v69[0] = Long.TYPE;
                        v69[1] = Long.TYPE;
                        v77 = MethodType.methodType();
                        v79 = new Object[3];
                        v79[0] = v52;
                        v79[1] = "r";
                        v79[2] = v77;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v85 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 50375, v85);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v130 = (int)(v33.booleanValue());
                    v130 = 1;
                    if (((int)(NativeSupport.raw(50376, v129))) == 0) {
                        v87 = Object.lookup();
                        return;
                        v89 = new Class[3];
                        v89[0] = MethodHandles.Lookup.class;
                        v89[1] = String.class;
                        v89[2] = MethodType.class;
                        v96 = MethodType.methodType();
                        return;
                        v87.findStatic();
                        v104 = new Class[3];
                        v109 = env;
                        NativeSupport.raw(a1, v104, 0, Boolean.TYPE);
                        v104[1] = Long.TYPE;
                        v104[2] = Long.TYPE;
                        v118 = MethodType.methodType();
                        v120 = new Object[3];
                        v120[0] = v87;
                        v120[1] = "r";
                        v120[2] = v118;
                        v129 = InternalUtil.invokeMethodHandle();
                        v129 = InternalUtil.spreadOf();
                        v124 = NewGlobalRef(v129);
                        v129 = sub_46EF4360ED20(a1, 50376, v124);
                    }
                    v36 = new Object[3];
                    v40 = Boolean.valueOf();
                    v36[0] = v40;
                    v45 = Long.valueOf();
                    v36[1] = v45;
                    v46 = Long.valueOf();
                    v36[2] = v46;
                    InternalUtil.invokeSpread();
                }
            }
        }
    }

}
