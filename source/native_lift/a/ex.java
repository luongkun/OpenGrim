package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/ex
public class ex {

    private static int d; // I
    private int[] i; // [I
    private CP[] D; // [La/CP;
    private int[] C; // [I
    private int[] m; // [I
    private int S; // I
    private static int p; // I
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public ex() {
        // non-native constructor; body in original jar
    }

    public void w(Object arg0, CP arg1, boolean arg2, Priority arg3) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef38728ff0  ((Ljava/lang/Object;La/CP;ZILa/Priority;)V)
    // lift confidence: low
    public void Z(Object arg0, CP arg1, boolean arg2, int arg3, Priority arg4) {
            long v14;
            long v20;
            long v25;
            long v29;
            long v36;
            long v46;

        v14 = ex.a ^ 0x794EA9932168;
        v46 = 6;
        v20 = Integer.valueOf(arg3);
        if (arg3 == 0) {
            // goto LABEL_36;
        }
        arg3[0] = /*value unresolved*/ null;
        v25 = Boolean.valueOf(1);
        if (1 == 0) {
            // goto LABEL_36;
        }
        1[0] = /*value unresolved*/ null;
        v29 = Long.valueOf(v14);
        v14[0] = /*value unresolved*/ null;
        if (arg4 == 0) {
            // label LABEL_36:
            return;
        }
        arg4[0] = /*value unresolved*/ null;
        v36 = Boolean.valueOf(arg2);
        if (arg2 == 0) {
            // goto LABEL_36;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_36;
        }
        arg1[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_36;
        }
        arg0[0] = /*value unresolved*/ null;
        self.K(arg0);
        return;
        // goto LABEL_36;
    }

    public void c(Object arg0, CP arg1) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef387298b0  ((Ljava/lang/Object;)V)
    // lift confidence: low
    public void O(Object arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            boolean v24;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v45;
            long v48;
            long v50;
            long v53;
            long v58;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v85;
            long v88;
            long v90;
            long v95;
            long v96;
            long v100;
            long v101;
            long v104;
            long v106;
            long v113;
            long v118;
            long v127;
            long v129;
            long v135;
            long v137;
            long v139;
            long v146;
            long v148;
            long v155;
            long v163;
            long v166;
            long v168;
            long v174;
            long v181;
            long v182;
            Object[] v183 = new Object[4];
            long v184;

        v10 = ex.a ^ 0x7EA64A7E8D1B;
        if (((int)(NativeSupport.raw(53603, v181))) == 0) {
            v48 = Object.lookup();
            return;
            v50 = new Class[3];
            v53 = env;
            NativeSupport.raw(a1, v50, 0, MethodHandles.Lookup.class);
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v58 = MethodType.methodType();
            v48.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "l";
            v76[2] = v74;
            v181 = InternalUtil.invokeMethodHandle();
            v181 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v181);
            v181 = sub_46EF4360ED20(a1, 53603, v82);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v182 = v22.intValue();
        v24 = ((int)v182) == 0;
        if (self == 0) {
            v84 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_160;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_79:
                v85 = NativeSupport.exceptionOccurred();
                // goto LABEL_80;
            }
        }
        if (ex.class == 0) {
            // goto LABEL_79;
        }
        if (self.m == 0) {
            // goto LABEL_79;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (((int)(NativeSupport.raw(53608, v181))) != 0) {
            // label LABEL_24:
            v27 = env;
            v28 = NativeSupport.raw(a1, 4, Object.class, 0);
            v28[0] = arg0;
            v28[1] = self.m;
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_79;
            }
            v34 = Long.valueOf();
            v28[2] = v34;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v35 = Long.valueOf();
            v28[3] = v35;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_79;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_79;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_79;
            }
            v39 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (Boolean.class == 0) {
                // goto LABEL_79;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_79;
            }
            v182 = (int)(v39.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (((int)v182) == 0) {
                return;
            }
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            // goto LABEL_79;
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v27 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v45 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] ex.a ^ 0x1990BA8DDEFF[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (ex.class == 0) {
                // goto LABEL_79;
            }
            if (self.Y == 0) {
                // goto LABEL_79;
            }
            self.Y(ex.a ^ 0x1990BA8DDEFF);
            return;
            // goto LABEL_79;
            v84 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_79;
            // goto LABEL_160;
            // label LABEL_154:
            v85 = NativeSupport.raw(a1);
            // goto LABEL_80;
        }
        if (Object.class == 0) {
            // goto LABEL_79;
        }
        if (lookup == 0) {
            // goto LABEL_79;
        }
        v137 = Object.lookup();
        // goto LABEL_79;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_154;
        }
        v139 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_154;
        }
        NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_154;
        }
        NativeSupport.raw(a1, v139, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_154;
        }
        NativeSupport.raw(a1, v139, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_79;
        }
        v146 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        // goto LABEL_79;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_79;
        }
        v148 = env;
        if (self.findStatic == 0) {
            v85 = NativeSupport.raw(a1);
            // goto LABEL_80;
        }
        NativeSupport.raw(a1, aBxes);
        v137.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (Boolean.class == 0) {
            // goto LABEL_79;
        }
        v84 = env;
        v184 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_154;
        }
        v155 = NativeSupport.raw(a1, 4, Class.class, 0);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_154;
        }
        NativeSupport.raw(a1, v155, 0, Object.class);
        v155[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        v84 = env;
        v163 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v155[2] = v163;
        v155[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_79;
        }
        v166 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_154;
        }
        v168 = NativeSupport.raw(a1, 3, Object.class, 0, v155, v146);
        v168[0] = v137;
        v168[1] = "l";
        v168[2] = v166;
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_79;
        }
        v181 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_79;
        }
        v181 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_79;
        }
        v174 = NewGlobalRef(v181);
        v181 = sub_46EF4360ED20(a1, 53608, v174);
        // goto LABEL_24;
        // label LABEL_160:
        v85 = NativeSupport.raw(a1);
        // label LABEL_80:
        v88 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v85, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(53612, v181))) == 0) {
                    v104 = Object.lookup();
                    return;
                    v106 = new Class[3];
                    v106[0] = MethodHandles.Lookup.class;
                    v106[1] = String.class;
                    v106[2] = MethodType.class;
                    v113 = MethodType.methodType();
                    return;
                    v104.findStatic();
                    return;
                    v118 = new Class[3];
                    v118[0] = Object.class;
                    v118[1] = Long.TYPE;
                    v118[2] = Long.TYPE;
                    v127 = MethodType.methodType();
                    v129 = new Object[3];
                    v129[0] = v104;
                    v129[1] = "l";
                    v129[2] = v127;
                    v181 = InternalUtil.invokeMethodHandle();
                    v181 = InternalUtil.spreadOf();
                    v135 = NewGlobalRef(v181);
                    v181 = sub_46EF4360ED20(a1, 53612, v135);
                }
                v90 = new Object[3];
                v90[0] = v85;
                v95 = Long.valueOf();
                v90[1] = v95;
                v96 = Long.valueOf();
                v90[2] = v96;
                v100 = InternalUtil.invokeSpread();
                if (v100 == 0) {
                    return;
                }
                v101 = env;
                // label LABEL_96:
                NativeSupport.raw(a1);
                return;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v101 = env;
        // goto LABEL_96;
    }

    // native EA: 0x46ef3872b9a0  ((Ljava/lang/Object;La/CP;)Z)
    // lift confidence: low
    public boolean M(Object arg0, CP arg1) {
            long v12;
            long v17;
            long v18;
            long v22;
            int v24;
            int v28;
            long v30;
            int v31;
            long v33;
            long v34;
            long v39;
            long v45;
            long v46;
            long v50;
            long v53;
            long v56;
            long v62;
            long v64;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v93;
            long v94;
            long v96;
            long v102;
            long v104;
            long v110;
            long v112;
            long v117;
            long v123;
            long v126;
            long v128;
            long v134;
            long v137;
            long v139;
            long v145;
            long v146;
            long v150;
            long v153;
            long v155;
            long v162;
            long v167;
            long v170;
            long v178;
            long v180;
            long v186;
            long v194;
            long v195;

        if (((int)(NativeSupport.raw(53616, v194))) == 0) {
            v53 = Object.lookup();
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v62 = env;
            NativeSupport.raw(a1, v56, 2, MethodType.class);
            v64 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "l";
            v81[2] = v79;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 53616, v87);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = v22.intValue();
        if (arg1 == 0) {
            // goto LABEL_128;
        }
        v28 = arg1.ordinal();
        if (self.i == 0) {
            // label LABEL_128:
            // label LABEL_129:
            return false;
        }
        if ((v28 < 0) || (v28 >= self.i.length)) {
            // goto LABEL_129;
        }
        v30 = GetPrimitiveArrayCritical(self.i, 0);
        v31 = *(v30 + (4 * ((int)v28)));
        ReleasePrimitiveArrayCritical(self.i, v30, 2);
        if (((int)(NativeSupport.raw(53621, v194))) != 0) {
            // label LABEL_32:
            v33 = env;
            v34 = NativeSupport.raw(a1, 4, Object.class, 0);
            v34[0] = arg0;
            v39 = Integer.valueOf();
            v34[1] = v39;
            v45 = Long.valueOf();
            v34[2] = v45;
            v46 = Long.valueOf();
            v34[3] = v46;
            v50 = InternalUtil.invokeSpread();
            v50.booleanValue();
            return false;
            // goto LABEL_84;
            // goto LABEL_113;
        }
        // label LABEL_84:
        v94 = NativeSupport.exceptionOccurred();
        // goto LABEL_114;
        v33 = env;
        v96 = NativeSupport.raw(a1, 3, Class.class, 0);
        v33 = env;
        NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
        v33 = env;
        NativeSupport.raw(a1, v96, 1, String.class);
        v33 = env;
        NativeSupport.raw(a1, v96, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_84;
        }
        v102 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        // goto LABEL_84;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        v104 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v93.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (Boolean.class == 0) {
                // goto LABEL_84;
            }
            v110 = env;
            v195 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v33 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v112 = NativeSupport.raw(a1, 4, Class.class, 0);
            v33 = env;
            if (Object.class == 0) {
                // goto LABEL_113;
            }
            NativeSupport.raw(a1, v112, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_84;
            }
            v110 = env;
            v117 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v112[1] = v117;
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            v110 = env;
            v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v112[2] = v123;
            v112[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_84;
            }
            v126 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v33 = env;
            v128 = NativeSupport.raw(a1, 3, Object.class, 0, v112, v102);
            v128[0] = v93;
            v128[1] = "l";
            v128[2] = v126;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 53621, v134);
            // goto LABEL_32;
            // goto LABEL_84;
            // goto LABEL_113;
            v94 = NativeSupport.raw(a1);
        } else {
            v94 = NativeSupport.raw(a1);
        }
        // label LABEL_114:
        v137 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v94, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(53624, v194))) == 0) {
                    v153 = Object.lookup();
                    return false;
                    v155 = new Class[3];
                    v155[0] = MethodHandles.Lookup.class;
                    v155[1] = String.class;
                    v155[2] = MethodType.class;
                    v162 = MethodType.methodType();
                    return false;
                    v153.findStatic();
                    return false;
                    v167 = new Class[3];
                    v170 = env;
                    NativeSupport.raw(a1, v167, 0, Object.class);
                    v167[1] = Long.TYPE;
                    v167[2] = Long.TYPE;
                    v178 = MethodType.methodType();
                    v180 = new Object[3];
                    v180[0] = v153;
                    v180[1] = "l";
                    v180[2] = v178;
                    v194 = InternalUtil.invokeMethodHandle();
                    v194 = InternalUtil.spreadOf();
                    v186 = NewGlobalRef(v194);
                    v194 = sub_46EF4360ED20(a1, 53624, v186);
                }
                v139 = new Object[3];
                v139[0] = v94;
                v145 = Long.valueOf();
                v139[1] = v145;
                v146 = Long.valueOf();
                v139[2] = v146;
                v150 = InternalUtil.invokeSpread();
                if (v150 != 0) {
                    Throw(v150);
                    return false;
                }
                // goto LABEL_128;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v94);
        return false;
        // label LABEL_113:
        v94 = NativeSupport.raw(a1);
        // goto LABEL_114;
    }

    // native EA: 0x46ef3872d940  ((La/Y5;)V)
    // lift confidence: low
    public void E(Y5 arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            int v25;
            int v26;
            long v34;
            long v42;
            long v44;
            long v47;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v96;
            long v98;
            long v105;
            long v110;
            long v119;
            long v121;
            long v127;
            long v130;
            long v131;
            long v137;
            long v138;
            long v142;
            long v151;
            long v152;
            long v158;
            long v159;
            long v163;
            long v166;
            long v170;
            long v176;
            long v177;
            long v182;
            long v183;
            long v185;
            long v186;
            long v189;
            long v190;
            long v192;
            long v195;
            long v196;
            long v202;
            long v203;
            long v207;
            byte v208;
            long v210;
            long v211;
            long v215;
            long v216;
            long v223;
            long v225;
            long v231;
            long v233;
            long v238;
            long v241;
            long v243;
            long v249;
            long v251;
            long v253;
            long v260;
            long v262;
            long v268;
            long v270;
            long v276;
            long v280;
            long v282;
            long v288;
            long v290;
            long v293;
            long v297;
            long v299;
            long v305;
            long v306;
            long v311;
            long v313;
            long v316;
            long v317;
            long v320;
            long v325;
            long v326;
            long v330;
            long v332;
            long v334;
            long v341;
            long v346;
            long v355;
            long v357;
            long v363;
            long v366;
            long v368;
            long v370;
            long v377;
            long v385;
            long v389;
            long v394;
            long v397;
            long v399;
            long v405;
            long v407;
            long v413;
            long v417;
            long v419;
            long v424;
            long v425;
            long v429;
            long v430;
            long v433;
            long v435;
            long v442;
            long v447;
            long v456;
            long v458;
            long v464;
            long v467;
            long v475;
            long v476;
            long v477;
            long v478;
            long v479;
            long v482;

        if (ex.class == 0) {
            // goto LABEL_4;
        }
        if (ex.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = ex.a ^ 0x79508E545758;
        v477.m256i_i64[1] = 0x799611D6A5F2;
        v477.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(53628, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v42 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v44 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v47 = env;
            NativeSupport.raw(a1, v44, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v44[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v44[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v52 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v42.findStatic();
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
            v59 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v70 = new Object[3];
            v70[0] = v42;
            v70[1] = "l";
            v70[2] = v68;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v76 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 53628, v76);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v476 = v22.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v482 = ex.a ^ 0x1990BA8DDEFF;
        v479 = v476;
        while (1) {
            v476 = 0;
            v477.m256i_i64[0] = self;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (ex.class == 0) {
                // goto LABEL_4;
            }
            if (self.S == 0) {
                // goto LABEL_4;
            }
            v477.m256i_i32[0] = v477.m256i_i64[0].S;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v476) >= v477.m256i_i32[0]) {
                break;
            }
            if (((int)v479) == 0) {
                // goto LABEL_153;
            }
            v477.m256i_i64[0] = ex.a ^ 0xC69F82F2AA;
            v477.m256i_i32[2] = 0;
            v477.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_79;
            }
            v477.m256i_i64[2] = new Object[v477.m256i_u32[4]];
            if (v477.m256i_i64[2] == 0) {
                // goto LABEL_79;
            }
            *(v477.m256i_u64[2]) = *(v477.m256i_u64[1]);
            v477.m256i_i64[1] = v477.m256i_i64[3];
            v477.m256i_i64[2] = v477.m256i_i64[3];
            v477.m256i_i64[3] = v477.m256i_i64[2];
            if (Integer.class == 0) {
                // goto LABEL_79;
            }
            if (Integer.class == 0) {
                // goto LABEL_79;
            }
            v34 = env;
            if (Integer.valueOf == 0) {
                // goto LABEL_76;
            }
            v477.m256i_i64[3] = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v477.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v478 = 1;
            v477.m256i_i64[3] = v478;
            if (v477.m256i_i64[2] == 0) {
                // goto LABEL_77;
            }
            v477.m256i_i64[2][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            *(v477.m256i_u64[1]) = *v477.m256i_i8;
            v477.m256i_i64[0] = v477.m256i_i64[2];
            *(v477.m256i_u64[2]) = *(v477.m256i_u64[1]);
            v477.m256i_i64[1] = v477.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            if (Long.class == 0) {
                // goto LABEL_79;
            }
            v34 = env;
            if (Long.valueOf == 0) {
                // label LABEL_76:
                v77 = NativeSupport.raw(a1);
                // goto LABEL_80;
            }
            v477.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v477.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v477.m256i_i32[6] = 0;
            v477.m256i_i64[2] = v477.m256i_i64[3];
            v477.m256i_i64[3] = v477.m256i_i64[2];
            v477.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            if (ex.class == 0) {
                // goto LABEL_79;
            }
            if (self.B == 0) {
                // goto LABEL_79;
            }
            if (self == 0) {
                // label LABEL_77:
                v79 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_79:
                    v77 = NativeSupport.exceptionOccurred();
                } else {
                    v77 = NativeSupport.raw(a1);
                }
                // label LABEL_80:
                v82 = env;
                if ((NativeSupport.raw(a1, v77, Pl.class)) != 0) {
                    v477.m256i_i64[0] = 0x7EB7F23CE620B2B3;
                    v477.m256i_i64[1] = v10;
                    if (((int)(NativeSupport.raw(53630, v475))) != 0) {
                        // label LABEL_83:
                        v84 = new Object[3];
                        v84[0] = v77;
                        v89 = Long.valueOf();
                        v84[1] = v89;
                        v90 = Long.valueOf();
                        v84[2] = v90;
                        v94 = InternalUtil.invokeSpread();
                        // label LABEL_92:
                        if (v94 != 0) {
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_343:
                        // label LABEL_344:
                    } else {
                        v96 = Object.lookup();
                        v98 = new Class[3];
                        v98[0] = MethodHandles.Lookup.class;
                        v98[1] = String.class;
                        v98[2] = MethodType.class;
                        v105 = MethodType.methodType();
                        v96.findStatic();
                        v110 = new Class[3];
                        v110[0] = Object.class;
                        v110[1] = Long.TYPE;
                        v110[2] = Long.TYPE;
                        v119 = MethodType.methodType();
                        v121 = new Object[3];
                        v121[0] = v96;
                        v121[1] = "l";
                        v121[2] = v119;
                        v475 = InternalUtil.invokeMethodHandle();
                        v475 = InternalUtil.spreadOf();
                        v127 = NewGlobalRef(v475);
                        v475 = sub_46EF4360ED20(a1, 53630, v127);
                        // goto LABEL_83;
                    }
                    // goto LABEL_4;
                }
                // label LABEL_313:
                Throw(v77);
                // goto LABEL_4;
                // label LABEL_312:
                NativeSupport.raw(a1);
                // goto LABEL_313;
            }
            v94.B(v477);
            if (NativeSupport.hasException()) {
                // goto LABEL_79;
            }
            v476 = v479;
            if (0 >= 0xFF) {
            } else {
                ++v26;
            }
            ++v25;
        }
        v477.m256i_i32[0] = v479;
        if (((int)v479) == 0) {
            // goto LABEL_143;
        }
        if (self == 0) {
            v189 = env;
            if (NullPointerException.class == 0) {
                v80 = NativeSupport.raw(a1);
                v192 = env;
                if ((NativeSupport.raw(a1, v80, Pl.class)) == 0) {
                    if ((v80 instanceof Pl) == 0) {
                        // goto LABEL_313;
                    }
                    // label LABEL_300:
                    // label LABEL_301:
                    v477.m256i_i64[0] = 0x7EB7F23CE620B2B3;
                    v477.m256i_i64[1] = v10;
                    if (((int)(NativeSupport.raw(53638, v475))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v332 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v334 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v334[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v334[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v334[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v341 = MethodType.methodType();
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
                        v332.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v346 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v346[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v346[1] = Long.TYPE;
                        v346[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v355 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v357 = new Object[3];
                        v357[0] = v332;
                        v357[1] = "l";
                        v357[2] = v355;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v475 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v475 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v363 = NewGlobalRef(v475);
                        v475 = sub_46EF4360ED20(a1, 53638, v363);
                    }
                    v320 = new Object[3];
                    v320[0] = v80;
                    v325 = Long.valueOf();
                    v320[1] = v325;
                    v326 = Long.valueOf();
                    v320[2] = v326;
                    v330 = InternalUtil.invokeSpread();
                    // goto LABEL_92;
                    // goto LABEL_4;
                }
                // label LABEL_197:
                v477.m256i_i64[0] = 0x7EB7F23CE620B2B3;
                v477.m256i_i64[1] = v10;
                if (((int)(NativeSupport.raw(53635, v475))) != 0) {
                    // goto LABEL_198;
                }
                // label LABEL_216:
                v211 = NativeSupport.exceptionOccurred();
                // label LABEL_297:
                v82 = env;
                if (Pl.class == 0) {
                    // goto LABEL_312;
                }
                v208 = NativeSupport.raw(a1, v211, Pl.class);
                // goto LABEL_299;
                v195 = env;
                if (Class.class == 0) {
                    // goto LABEL_296;
                }
                v290 = NativeSupport.raw(a1, 3, Class.class, 0);
                v195 = env;
                // label LABEL_296:
                v211 = NativeSupport.raw(a1);
                // goto LABEL_297;
                NativeSupport.raw(a1, v290, 2, v293);
                if (methodType == 0) {
                    // goto LABEL_216;
                }
                v297 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                // goto LABEL_216;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_216;
                }
                v299 = env;
                if (self.findStatic == 0) {
                    v211 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                v467 = NativeSupport.raw(a1, aBxes);
                v210.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                v305 = env;
                v306 = NativeSupport.raw(a1, 3, Class.class, 0, v467, v297, MethodHandles.Lookup.class);
                v305 = env;
                NativeSupport.raw(a1, v306, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_295;
                }
                v311 = env;
                if (Long.TYPE == 0) {
                    v317 = NativeSupport.raw(a1);
                    // goto LABEL_394;
                }
                v313 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v306[1] = v313;
                v306[2] = Long.TYPE;
                // label LABEL_295:
                // label LABEL_394:
                if ((v317 instanceof Pl) == 0) {
                    Throw(v317);
                    // goto LABEL_4;
                }
                // goto LABEL_301;
                v305 = env;
                v407 = NativeSupport.raw(a1, 3, Object.class, 0, v306);
                v407[0] = v210;
                v407[1] = "l";
                v407[2] = v316;
                v475 = InternalUtil.invokeMethodHandle();
                v475 = InternalUtil.spreadOf();
                v413 = NewGlobalRef(v475);
                v475 = sub_46EF4360ED20(a1, 53635, v413);
                // label LABEL_198:
                v195 = env;
                v196 = NativeSupport.raw(a1, 3, Object.class, 0);
                v196[0] = v317;
                v202 = Long.valueOf();
                v196[1] = v202;
                v203 = Long.valueOf();
                v196[2] = v203;
                v207 = InternalUtil.invokeSpread();
                if (v207 != 0) {
                    Throw();
                } else {
                    v366 = env;
                    if (NullPointerException.class == 0) {
                        v211 = NativeSupport.raw(a1);
                        // goto LABEL_297;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_216;
                // goto LABEL_296;
                // goto LABEL_295;
                v317 = NativeSupport.raw(a1);
                // goto LABEL_394;
                v80 = NativeSupport.exceptionOccurred();
                // label LABEL_222:
                // goto LABEL_313;
                // label LABEL_221:
                NativeSupport.raw(a1);
                // goto LABEL_222;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_194;
            }
        }
        if (ex.class == 0) {
            // goto LABEL_194;
        }
        if (self.m == 0) {
            // goto LABEL_194;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        v477.m256i_i64[0] = 0x7EB61E1C9B86DD80;
        v477.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(53632, v475))) != 0) {
            // goto LABEL_128;
        }
        if (Object.class == 0) {
            // goto LABEL_194;
        }
        if (lookup == 0) {
            // goto LABEL_194;
        }
        v251 = Object.lookup();
        // goto LABEL_194;
        v130 = env;
        if (Class.class == 0) {
            // goto LABEL_342;
        }
        v253 = NativeSupport.raw(a1, 3, Class.class, 0);
        v130 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
        v130 = env;
        if (String.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v253, 1, String.class);
        v130 = env;
        if (MethodType.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v253, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_194;
        }
        v260 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        // goto LABEL_194;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_194;
        }
        v262 = env;
        if (self.findStatic == 0) {
            v190 = NativeSupport.raw(a1);
            // goto LABEL_195;
        }
        NativeSupport.raw(a1, aBxes);
        v251.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        if (Boolean.class == 0) {
            // goto LABEL_194;
        }
        v268 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_384;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v130 = env;
        if (Class.class == 0) {
            // goto LABEL_342;
        }
        v270 = NativeSupport.raw(a1, 3, Class.class, 0);
        v130 = env;
        if (Object.class == 0) {
            // goto LABEL_342;
        }
        NativeSupport.raw(a1, v270, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_194:
            v190 = NativeSupport.exceptionOccurred();
            // goto LABEL_195;
        }
        v268 = env;
        if (Long.TYPE == 0) {
            // label LABEL_384:
            v190 = NativeSupport.raw(a1);
            // label LABEL_195:
            v192 = env;
            if ((NativeSupport.raw(a1, v190, Pl.class)) == 0) {
                v208 = v190 instanceof Pl;
                // label LABEL_299:
                if (v208 == 0) {
                    // goto LABEL_313;
                }
                // goto LABEL_300;
            }
            // goto LABEL_197;
            // goto LABEL_221;
        }
        v276 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v270[1] = v276;
        v270[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_194;
        }
        v280 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        v130 = env;
        if (Object.class == 0) {
            // goto LABEL_342;
        }
        v282 = NativeSupport.raw(a1, 3, Object.class, 0, v270, v260);
        v282[0] = v251;
        v282[1] = "l";
        v282[2] = v280;
        if (InternalUtil.class == 0) {
            // goto LABEL_194;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_194;
        }
        v475 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_194;
        }
        v475 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        v288 = NewGlobalRef(v475);
        v475 = sub_46EF4360ED20(a1, 53632, v288);
        // label LABEL_128:
        v130 = env;
        if (Object.class == 0) {
            // label LABEL_342:
            v190 = NativeSupport.raw(a1);
            // goto LABEL_195;
        }
        v131 = NativeSupport.raw(a1, 3, Object.class, 0);
        v131[0] = v207.m;
        if (Long.class == 0) {
            // goto LABEL_194;
        }
        if (Long.class == 0) {
            // goto LABEL_194;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_194;
        }
        v137 = Long.valueOf();
        v131[1] = v137;
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        v138 = Long.valueOf();
        v131[2] = v138;
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_194;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_194;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_194;
        }
        v142 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        if (Boolean.class == 0) {
            // goto LABEL_194;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_194;
        }
        v476 = (int)(v142.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_194;
        }
        if (((int)v476) != 0) {
            // label LABEL_143:
            v477.m256i_i64[0] = v482;
            v477.m256i_i32[2] = 1;
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v477.m256i_i64[1] = new Object[v477.m256i_u32[2]];
            if (v477.m256i_i64[1] == 0) {
                // goto LABEL_4;
            }
            *(v477.m256i_u64[1]) = *v477.m256i_i8;
            v477.m256i_i64[0] = v477.m256i_i64[2];
            *(v477.m256i_u64[2]) = *(v477.m256i_u64[1]);
            v477.m256i_i64[1] = v477.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v477.m256i_i64[2] = Long.valueOf(v477.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v477.m256i_i32[6] = 0;
            v477.m256i_i64[2] = v477.m256i_i64[3];
            v477.m256i_i64[3] = v477.m256i_i64[2];
            v477.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ex.class == 0) {
                // goto LABEL_4;
            }
            if (self.Y == 0) {
                // goto LABEL_4;
            }
            if (self == 0) {
                // goto LABEL_343;
            }
            self.Y(v477);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        // label LABEL_153:
        v477.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(53640, v475))) != 0) {
            // goto LABEL_154;
        }
        if (Object.class == 0) {
            // goto LABEL_188;
        }
        if (lookup == 0) {
            // goto LABEL_188;
        }
        v185 = Object.lookup();
        // goto LABEL_188;
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_378;
        }
        v216 = NativeSupport.raw(a1, 3, Class.class, 0);
        v215 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v216, 0, MethodHandles.Lookup.class);
        v215 = env;
        if (String.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v216, 1, String.class);
        v215 = env;
        if (MethodType.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v216, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_188;
        }
        v223 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        // goto LABEL_188;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_188;
        }
        v225 = env;
        if (self.findStatic == 0) {
            // goto LABEL_379;
        }
        NativeSupport.raw(a1, aBxes);
        v185.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (Boolean.class == 0) {
            // goto LABEL_188;
        }
        v231 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_380;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_378;
        }
        v233 = NativeSupport.raw(a1, 2, Class.class, 0);
        v231 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_380;
        }
        v238 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v233[0] = v238;
        v233[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_188;
        }
        v241 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v215 = env;
        if (Object.class == 0) {
            // goto LABEL_378;
        }
        v243 = NativeSupport.raw(a1, 3, Object.class, 0, v233, v223);
        v243[0] = v185;
        v243[1] = "l";
        v243[2] = v241;
        if (InternalUtil.class == 0) {
            // goto LABEL_188;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_188;
        }
        v475 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_188;
        }
        v475 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v249 = NewGlobalRef(v475);
        v475 = sub_46EF4360ED20(a1, 53640, v249);
        // label LABEL_154:
        v151 = env;
        if (Object.class == 0) {
            // goto LABEL_211;
        }
        v152 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_398;
        }
        if (Long.class == 0) {
            // goto LABEL_398;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_398;
        }
        v158 = Long.valueOf();
        v152[0] = v158;
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v159 = Long.valueOf();
        v152[1] = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_398;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_398;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_398;
        }
        v163 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (Boolean.class == 0) {
            // goto LABEL_398;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_398;
        }
        v476 = (int)(v163.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (((int)v476) != 0) {
            // goto LABEL_4;
        }
        v476 = v479 + 1;
        v477.m256i_i64[0] = 0x7EB911FA1ADA0653;
        v477.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(53643, v475))) != 0) {
            // label LABEL_169:
            v151 = env;
            v166 = NativeSupport.raw(a1, 3, Object.class, 0);
            v170 = Integer.valueOf();
            v166[0] = v170;
            v176 = Long.valueOf();
            v166[1] = v176;
            v177 = Long.valueOf();
            v166[2] = v177;
            InternalUtil.invokeSpread();
            v182 = env;
            if (NativeSupport.hasException()) {
                v183 = NativeSupport.raw(a1);
                // goto LABEL_399;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_398;
            // label LABEL_211:
            v183 = NativeSupport.raw(a1);
            // goto LABEL_399;
        }
        if (Object.class == 0) {
            // label LABEL_398:
            v183 = NativeSupport.exceptionOccurred();
            // label LABEL_399:
            v417 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v183, Pl.class)) != 0) {
                    // goto LABEL_401;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v430 = env;
            // goto LABEL_443;
        }
        v368 = Object.lookup();
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_378;
        }
        v370 = NativeSupport.raw(a1, 3, Class.class, 0);
        v215 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v370, 0, MethodHandles.Lookup.class);
        v215 = env;
        if (String.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v370, 1, String.class);
        v215 = env;
        if (MethodType.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v370, 2, MethodType.class);
        v377 = MethodType.methodType();
        v225 = env;
        NativeSupport.raw(a1, aBxes);
        v368.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (Void.class == 0) {
            // goto LABEL_188;
        }
        v231 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v215 = env;
        if (Class.class == 0) {
            // goto LABEL_378;
        }
        v385 = NativeSupport.raw(a1, 3, Class.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_188;
        }
        v231 = env;
        v389 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v385[0] = v389;
        if (Long.class == 0) {
            // goto LABEL_188;
        }
        v231 = env;
        v394 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v385[1] = v394;
        v385[2] = Long.TYPE;
        v397 = MethodType.methodType();
        v215 = env;
        v399 = NativeSupport.raw(a1, 3, Object.class, 0, v385, v377);
        v399[0] = v368;
        v399[1] = "l";
        v399[2] = v397;
        v475 = InternalUtil.invokeMethodHandle();
        v475 = InternalUtil.spreadOf();
        v405 = NewGlobalRef(v475);
        v475 = sub_46EF4360ED20(a1, 53643, v405);
        // goto LABEL_169;
        // goto LABEL_188;
        // label LABEL_378:
        v186 = NativeSupport.raw(a1);
        // goto LABEL_189;
        // goto LABEL_188;
        // label LABEL_380:
        v186 = NativeSupport.raw(a1);
        // goto LABEL_189;
        // label LABEL_379:
        v186 = NativeSupport.raw(a1);
        // goto LABEL_189;
        // label LABEL_188:
        v186 = NativeSupport.exceptionOccurred();
        // label LABEL_189:
        v82 = env;
        if (Pl.class == 0) {
            // goto LABEL_312;
        }
        if ((NativeSupport.raw(a1, v186, Pl.class)) == 0) {
            // goto LABEL_313;
        }
        // label LABEL_401:
        v477.m256i_i64[0] = 0x7EB7F23CE620B2B3;
        v477.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(53647, v475))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v433 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v435 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v435[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v435[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v435[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v442 = MethodType.methodType();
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
            v433.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v447 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v447[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v447[1] = Long.TYPE;
            v447[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v456 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v458 = new Object[3];
            v458[0] = v433;
            v458[1] = "l";
            v458[2] = v456;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v475 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v475 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v464 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 53647, v464);
        }
        v419 = new Object[3];
        v419[0] = v186;
        v424 = Long.valueOf();
        v419[1] = v424;
        v425 = Long.valueOf();
        v419[2] = v425;
        v429 = InternalUtil.invokeSpread();
        if (v429 == 0) {
            // goto LABEL_344;
            // goto LABEL_4;
        }
        v430 = env;
        // label LABEL_443:
        NativeSupport.raw(a1);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef38732f10  ((La/Yr;)V)
    // lift confidence: low
    public void q(Yr arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v27;
            long v30;
            long v32;
            long v35;
            long v40;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            long v67;
            long v68;
            long v74;
            long v75;
            long v79;
            long v82;
            long v83;
            long v84;
            long v86;
            long v89;
            long v90;
            long v96;
            long v97;
            long v101;
            byte v102;
            long v104;
            long v105;
            long v109;
            long v111;
            long v117;
            long v119;
            long v125;
            long v127;
            long v133;
            long v137;
            long v139;
            long v145;
            long v147;
            long v150;
            long v154;
            long v156;
            long v161;
            long v162;
            long v167;
            long v169;
            long v172;
            long v173;
            long v175;
            long v177;
            long v182;
            long v183;
            long v187;
            long v188;
            long v191;
            long v193;
            long v200;
            long v205;
            long v214;
            long v216;
            long v222;
            long v225;
            long v227;
            long v233;
            long v237;
            long v243;
            long v245;
            long v247;

        v8 = ex.a ^ 0x406904C35B10;
        if (((int)(NativeSupport.raw(53650, v245))) == 0) {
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
            v58[1] = "l";
            v58[2] = v56;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 53650, v64);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v243 = v20.intValue();
        if (v243 != 0) {
            // goto LABEL_18;
        }
        if (self == 0) {
            v82 = env;
            if (NullPointerException.class == 0) {
                v84 = NativeSupport.raw(a1);
                v86 = env;
                if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
                    if ((v84 instanceof Pl) != 0) {
                        // label LABEL_157:
                        // label LABEL_158:
                        if (((int)(NativeSupport.raw(53657, v245))) == 0) {
                            v191 = Object.lookup();
                            return;
                            v193 = new Class[3];
                            v193[0] = MethodHandles.Lookup.class;
                            v193[1] = String.class;
                            v193[2] = MethodType.class;
                            v200 = MethodType.methodType();
                            return;
                            v191.findStatic();
                            return;
                            v205 = new Class[3];
                            v205[0] = Object.class;
                            v205[1] = Long.TYPE;
                            v205[2] = Long.TYPE;
                            v214 = MethodType.methodType();
                            v216 = new Object[3];
                            v216[0] = v191;
                            v216[1] = "l";
                            v216[2] = v214;
                            v245 = InternalUtil.invokeMethodHandle();
                            v245 = InternalUtil.spreadOf();
                            v222 = NewGlobalRef(v245);
                            v245 = sub_46EF4360ED20(a1, 53657, v222);
                        }
                        v177 = new Object[3];
                        v177[0] = v84;
                        v182 = Long.valueOf();
                        v177[1] = v182;
                        v183 = Long.valueOf();
                        v177[2] = v183;
                        v187 = InternalUtil.invokeSpread();
                        if (v187 == 0) {
                            // label LABEL_202:
                            return;
                        }
                        v188 = env;
                        // label LABEL_200:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_199:
                    v188 = env;
                    // goto LABEL_200;
                }
                // label LABEL_80:
                if (((int)(NativeSupport.raw(53655, v245))) != 0) {
                    // goto LABEL_81;
                }
                // label LABEL_98:
                v105 = NativeSupport.exceptionOccurred();
                // label LABEL_154:
                v175 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_199;
                }
                v102 = NativeSupport.raw(a1, v105, Pl.class);
                // goto LABEL_156;
                v89 = env;
                if (Class.class == 0) {
                    // goto LABEL_153;
                }
                v147 = NativeSupport.raw(a1, 3, Class.class, 0);
                v89 = env;
                // label LABEL_153:
                v105 = NativeSupport.raw(a1);
                // goto LABEL_154;
                NativeSupport.raw(a1, v147, 2, v150);
                if (methodType == 0) {
                    // goto LABEL_98;
                }
                v154 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                // goto LABEL_98;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_98;
                }
                v156 = env;
                if (self.findStatic == 0) {
                    v105 = NativeSupport.raw(a1);
                    // goto LABEL_154;
                }
                v237 = NativeSupport.raw(a1, aBxes);
                v104.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_98;
                }
                v161 = env;
                v162 = NativeSupport.raw(a1, 3, Class.class, 0, v237, v154);
                v161 = env;
                NativeSupport.raw(a1, v162, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_152;
                }
                v167 = env;
                if (Long.TYPE == 0) {
                    v173 = NativeSupport.raw(a1);
                    // goto LABEL_220;
                }
                v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v162[1] = v169;
                v162[2] = Long.TYPE;
                // label LABEL_152:
                // label LABEL_220:
                if ((v173 instanceof Pl) == 0) {
                    v188 = env;
                    // goto LABEL_200;
                }
                // goto LABEL_158;
                v161 = env;
                v227 = NativeSupport.raw(a1, 3, Object.class, 0, v162);
                v227[0] = v104;
                v227[1] = "l";
                v227[2] = v172;
                v245 = InternalUtil.invokeMethodHandle();
                v245 = InternalUtil.spreadOf();
                v233 = NewGlobalRef(v245);
                v245 = sub_46EF4360ED20(a1, 53655, v233);
                // label LABEL_81:
                v89 = env;
                v90 = NativeSupport.raw(a1, 3, Object.class, 0);
                v90[0] = v173;
                v96 = Long.valueOf();
                v90[1] = v96;
                v97 = Long.valueOf();
                v90[2] = v97;
                v101 = InternalUtil.invokeSpread();
                if (v101 != 0) {
                    Throw();
                } else {
                    v225 = env;
                    if (NullPointerException.class == 0) {
                        v105 = NativeSupport.raw(a1);
                        // goto LABEL_154;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_98;
                // goto LABEL_153;
                // goto LABEL_152;
                v173 = NativeSupport.raw(a1);
                // goto LABEL_220;
                NativeSupport.exceptionOccurred();
                // label LABEL_104:
                // goto LABEL_199;
                // label LABEL_103:
                NativeSupport.raw(a1);
                // goto LABEL_104;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
        }
        if (ex.class == 0) {
            // goto LABEL_77;
        }
        if (self.m == 0) {
            // goto LABEL_77;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (((int)(NativeSupport.raw(53652, v245))) != 0) {
            // label LABEL_60:
            v67 = env;
            v68 = NativeSupport.raw(a1, 3, Object.class, 0);
            v68[0] = v101.m;
            v74 = Long.valueOf();
            v68[1] = v74;
            v75 = Long.valueOf();
            v68[2] = v75;
            v79 = InternalUtil.invokeSpread();
            v243 = (int)(v79.booleanValue());
            if (((int)v243) == 0) {
                return;
            }
            // label LABEL_18:
            return;
            v27 = Long.valueOf(ex.a ^ 0x1990BA8DDEFF);
        // [invalid target] ex.a ^ 0x1990BA8DDEFF[0] = /*value unresolved*/ null;
            self.Y(ex.a ^ 0x1990BA8DDEFF);
            return;
            // goto LABEL_202;
            // goto LABEL_77;
            // goto LABEL_201;
        }
        // label LABEL_77:
        v83 = NativeSupport.exceptionOccurred();
        // goto LABEL_78;
        v67 = env;
        v111 = NativeSupport.raw(a1, 3, Class.class, 0);
        v67 = env;
        NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
        v67 = env;
        NativeSupport.raw(a1, v111, 1, String.class);
        v67 = env;
        NativeSupport.raw(a1, v111, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_77;
        }
        v117 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        // goto LABEL_77;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_77;
        }
        v119 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, aBxes);
            v109.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            if (Boolean.class == 0) {
                // goto LABEL_77;
            }
            v125 = env;
            v247 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v67 = env;
            if (Class.class == 0) {
                // goto LABEL_201;
            }
            v127 = NativeSupport.raw(a1, 3, Class.class, 0);
            v67 = env;
            if (Object.class == 0) {
                // goto LABEL_201;
            }
            NativeSupport.raw(a1, v127, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_77;
            }
            v125 = env;
            v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v127[1] = v133;
            v127[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_77;
            }
            v137 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_77;
            }
            v67 = env;
            v139 = NativeSupport.raw(a1, 3, Object.class, 0, v127, v117);
            v139[0] = v109;
            v139[1] = "l";
            v139[2] = v137;
            v245 = InternalUtil.invokeMethodHandle();
            v245 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v245);
            v245 = sub_46EF4360ED20(a1, 53652, v145);
            // goto LABEL_60;
            // goto LABEL_77;
            // goto LABEL_201;
            v83 = NativeSupport.raw(a1);
        } else {
            v83 = NativeSupport.raw(a1);
        }
        // label LABEL_78:
        v86 = env;
        if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
            v102 = v83 instanceof Pl;
            // label LABEL_156:
            if (v102 != 0) {
                // goto LABEL_157;
            }
            // goto LABEL_199;
        }
        // goto LABEL_80;
        // goto LABEL_103;
        // label LABEL_201:
        v83 = NativeSupport.raw(a1);
        // goto LABEL_78;
    }

    // native EA: 0x46ef38735990  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void K(Object[] arg0) {
            byte v13;
            long v17;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v41;
            int v45;
            long v48;
            long v49;
            long v53;
            long v57;
            long v61;
            long v71;
            long v72;
            long v76;
            long v82;
            long v84;
            long v87;
            long v92;
            long v99;
            long v105;
            long v108;
            long v110;
            long v116;
            byte v120;
            int v129;
            long v133;
            long v136;
            long v147;
            long v150;
            long v157;
            long v159;
            long v165;
            long v167;
            long v173;
            long v174;
            long v175;
            long v179;
            byte v183;
            byte v187;
            long v191;
            long v197;
            long v208;
            long v234;
            long v236;
            long v242;
            long v244;
            long v248;
            long v252;
            long v256;
            long v260;
            long v264;
            long v269;
            long v270;
            long v274;
            long v277;
            long v279;
            long v285;
            long v289;
            long v294;
            long v297;
            long v302;
            long v304;
            long v306;
            long v312;
            long v315;
            long v317;
            long v322;
            long v323;
            long v327;
            long v328;
            long v332;
            long v334;
            long v341;
            long v346;
            long v355;
            long v357;
            long v363;
            long v373;
            long v374;
            long v375;
            Object[] v376 = new Object[7];
            long v377;
            long v378;
            long v379;
            long v381;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[3] instanceof Priority) == 0) {
            // label LABEL_90:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 4) {
            // goto LABEL_3;
        }
        v13 = arg0[4] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_90;
        }
        if (arg0[4] == 0) {
            // goto LABEL_310;
        }
        v17 = arg0[4].longValue();
        if (arg0 == 0) {
            // goto LABEL_310;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_265;
        }
        if ((arg0[1] instanceof CP) == 0) {
            // label LABEL_93:
            // goto LABEL_311;
        }
        v23 = ex.a ^ v17;
        if (((int)(NativeSupport.raw(53658, v373))) == 0) {
            v82 = Object.lookup();
            return;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v82.findStatic();
            v99 = new Class[2];
            v105 = GetStaticObjectField(Long.class);
            v99[0] = v105;
            v99[1] = Long.TYPE;
            v108 = MethodType.methodType();
            v110 = new Object[3];
            v110[0] = v82;
            v110[1] = "l";
            v110[2] = v108;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 53658, v116);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        v375 = v35.intValue();
        return;
        v41 = Long.valueOf();
        // [invalid target] v23 ^ 0x5A2E08E5E2C1[0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_310;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_310;
        }
        v45 = self.G(arg0[1]);
        if (((int)v375) != 0) {
            // goto LABEL_49;
        }
        if (((int)(self.G(arg0[1]))) < 0) {
            return;
        }
        if (((int)0) >= arg0.length) {
            // goto LABEL_265;
        }
        if (((int)0) < 0) {
            // goto LABEL_265;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_265;
        }
        v120 = arg0[2] instanceof Boolean;
        if (v120 == 0) {
            // goto LABEL_345;
        }
        if (arg0[2] == 0) {
            // goto LABEL_310;
        }
        return;
        v377 = 1;
        if (arg0[3] == 0) {
            // goto LABEL_310;
        }
        arg0[3][0] = /*value unresolved*/ null;
        v129 = v23 ^ 0x596C9E207468;
        v129[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_310;
        }
        if (((int)(NativeSupport.raw(53660, v373))) == 0) {
            v378 = Object.lookup();
            v133 = new Class[3];
            v136 = env;
            NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v374 = MethodType.methodType();
            v378 = v378.findStatic();
            v147 = new Class[3];
            v150 = env;
            NativeSupport.raw(a1, v147, 0, Object.class);
            v147[1] = Long.TYPE;
            v147[2] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v378;
            v159[1] = "\u00d4";
            v159[2] = v157;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v165 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 53660, v165);
        }
        v167 = new Object[3];
        v167[0] = self.f(v23 ^ 0x596C9E207468);
        v173 = Long.valueOf();
        v174 = env;
        NativeSupport.raw(a1, v167, 1, v173);
        v175 = Long.valueOf();
        v167[2] = v175;
        v179 = InternalUtil.invokeSpread();
        if ((((int)5) >= arg0.length) || (((int)5) < 0)) {
            // goto LABEL_265;
        }
        v183 = arg0[5] instanceof Boolean;
        if (v183 == 0) {
            // label LABEL_345:
            // goto LABEL_93;
        }
        if (arg0[5] == 0) {
            // goto LABEL_310;
        }
        if ((((int)6) >= arg0.length) || (((int)6) < 0)) {
            // label LABEL_265:
            // goto LABEL_311;
        }
        v187 = arg0[6] instanceof Integer;
        if (v187 == 0) {
            // goto LABEL_345;
        }
        if (arg0[6] == 0) {
            // goto LABEL_310;
        }
        if (((int)(NativeSupport.raw(53662, v373))) == 0) {
            v374 = Object.lookup();
            return;
            v191 = new Class[3];
            v191[0] = MethodHandles.Lookup.class;
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v197 = MethodType.methodType();
            v374 = v374.findStatic();
            v208 = new Class[8];
            v208[0] = Object.class;
            v208[1] = Integer.TYPE;
            v208[2] = Boolean.TYPE;
            v208[3] = Integer.TYPE;
            v208[4] = Boolean.TYPE;
            v208[5] = Integer.TYPE;
            v208[6] = Long.TYPE;
            v208[7] = Long.TYPE;
            v234 = MethodType.methodType();
            v236 = new Object[3];
            v236[0] = v374;
            v236[1] = "l";
            v236[2] = v234;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v242 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 53662, v242);
        }
        v244 = new Object[8];
        v244[0] = arg0[0];
        v248 = Integer.valueOf();
        v244[1] = v248;
        v252 = Boolean.valueOf();
        v244[2] = v252;
        v256 = Integer.valueOf();
        v244[3] = v256;
        v260 = Boolean.valueOf();
        v244[4] = v260;
        v264 = Integer.valueOf();
        v244[5] = v264;
        v269 = Long.valueOf();
        v244[6] = v269;
        v270 = Long.valueOf();
        v244[7] = v270;
        v274 = InternalUtil.invokeSpread();
        v375 = v274.intValue();
        // label LABEL_49:
        if (v23 <= 0) {
            return;
        }
        v375 = v375;
        if (((int)(NativeSupport.raw(53664, v373))) != 0) {
            // goto LABEL_51;
        }
        if (Object.class == 0) {
            // goto LABEL_269;
        }
        if (lookup == 0) {
            // goto LABEL_269;
        }
        v374 = Object.lookup();
        // goto LABEL_269;
        v48 = env;
        if (Class.class == 0) {
            // goto LABEL_295;
        }
        v279 = NativeSupport.raw(a1, 3, Class.class, 0);
        v48 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, v279, 0, MethodHandles.Lookup.class);
        v48 = env;
        if (String.class == 0) {
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, v279, 1, String.class);
        v48 = env;
        if (MethodType.class == 0) {
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, v279, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_269;
        }
        v285 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (ex.class == 0) {
            // goto LABEL_269;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_269;
        }
        v289 = env;
        if (self.findStatic == 0) {
            v277 = NativeSupport.raw(a1);
            // goto LABEL_296;
        }
        NativeSupport.raw(a1, "a");
        v379 = v374.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (Integer.class == 0) {
            // goto LABEL_269;
        }
        v294 = env;
        v381 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v48 = env;
        if (Class.class == 0) {
            // goto LABEL_295;
        }
        v297 = NativeSupport.raw(a1, 2, Class.class, 0);
        v297[0] = Integer.TYPE;
        if (Long.class == 0) {
            // label LABEL_269:
            v277 = NativeSupport.exceptionOccurred();
            // goto LABEL_296;
        }
        v294 = env;
        v302 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v297[1] = v302;
        if (MethodType.class == 0) {
            // goto LABEL_269;
        }
        v304 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        v48 = env;
        if (Object.class == 0) {
            // goto LABEL_295;
        }
        v306 = NativeSupport.raw(a1, 3, Object.class, 0, v297, v285);
        v306[0] = v374;
        v306[1] = "c";
        v306[2] = v304;
        if (InternalUtil.class == 0) {
            // goto LABEL_269;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_269;
        }
        v373 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_269;
        }
        v373 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        v312 = NewGlobalRef(v373);
        v373 = sub_46EF4360ED20(a1, 53664, v312);
        // label LABEL_51:
        v48 = env;
        if (Object.class == 0) {
            // goto LABEL_295;
        }
        v49 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_269;
        }
        if (Integer.class == 0) {
            // goto LABEL_269;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_269;
        }
        v53 = Integer.valueOf();
        v49[0] = v53;
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (Long.class == 0) {
            // goto LABEL_269;
        }
        if (Long.class == 0) {
            // goto LABEL_269;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_269;
        }
        v57 = Long.valueOf();
        v49[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_269;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_269;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_269;
        }
        v61 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (Integer.class == 0) {
            // goto LABEL_269;
        }
        if (self.intValue == 0) {
            // goto LABEL_269;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (((int)v375) == ((int)(v61.intValue()))) {
            return;
        }
        if (Object.class == 0) {
            // goto LABEL_269;
        }
        // goto LABEL_269;
        v48 = env;
        if (Integer.valueOf == 0) {
            // goto LABEL_295;
        }
        if (v375 == 0) {
            // goto LABEL_347;
        }
        v375[0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_347;
        }
        arg0[1][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        v71 = ((int)v23) ^ 0x7D13;
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        v72 = Integer.valueOf(v71);
        // [invalid target] if ((((int)v23) ^ 0x7D13) == 0) {
            // goto LABEL_347;
        }
        // [invalid target] ((int)v23) ^ 0x7D13[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (Long.class == 0) {
            // goto LABEL_269;
        }
        if (Long.class == 0) {
            // goto LABEL_269;
        }
        v48 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        v76 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] (v23 ^ 0x1ED2FB087D13) >> 16[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_269;
        }
        if (ex.class == 0) {
            // goto LABEL_269;
        }
        if (self.E == 0) {
            // goto LABEL_269;
        }
        self.E((v23 ^ 0x1ED2FB087D13) >> 16);
        return;
        // goto LABEL_269;
        // label LABEL_347:
        v294 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_269;
        // goto LABEL_349;
        // label LABEL_295:
        v277 = NativeSupport.raw(a1);
        // goto LABEL_296;
        // goto LABEL_269;
        // label LABEL_349:
        v277 = NativeSupport.raw(a1);
        // label LABEL_296:
        v315 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_315;
        }
        if ((NativeSupport.raw(a1, v277, Pl.class)) == 0) {
            // label LABEL_315:
            v328 = env;
            // goto LABEL_316;
        }
        if (((int)(NativeSupport.raw(53665, v373))) == 0) {
            v332 = Object.lookup();
            return;
            v334 = new Class[3];
            v334[0] = MethodHandles.Lookup.class;
            v334[1] = String.class;
            v334[2] = MethodType.class;
            v341 = MethodType.methodType();
            return;
            v332.findStatic();
            return;
            v346 = new Class[3];
            v346[0] = Object.class;
            v346[1] = Long.TYPE;
            v346[2] = Long.TYPE;
            v355 = MethodType.methodType();
            v357 = new Object[3];
            v357[0] = v332;
            v357[1] = "l";
            v357[2] = v355;
            v373 = InternalUtil.invokeMethodHandle();
            v373 = InternalUtil.spreadOf();
            v363 = NewGlobalRef(v373);
            v373 = sub_46EF4360ED20(a1, 53665, v363);
        }
        v317 = new Object[3];
        v317[0] = v277;
        v322 = Long.valueOf();
        v317[1] = v322;
        v323 = Long.valueOf();
        v317[2] = v323;
        v327 = InternalUtil.invokeSpread();
        if (v327 != 0) {
            v328 = env;
            // label LABEL_316:
            NativeSupport.raw(a1);
            return;
        }
        // label LABEL_310:
        // label LABEL_311:
    }

    // native EA: 0x46ef3873a040  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void E(Object[] arg0) {
            byte v7;
            byte v13;
            int v17;
            int v23;
            long v27;
            long v28;
            long v30;
            long v35;
            long v36;
            long v40;
            int v42;
            long v48;
            long v51;
            long v52;
            long v54;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v114;
            long v118;
            long v121;
            long v122;
            long v123;
            long v124;
            long v128;
            long v129;
            long v130;
            long v135;
            long v144;
            long v147;
            long v149;
            long v151;
            long v152;
            long v156;
            long v159;
            long v160;
            long v166;
            long v168;
            long v174;
            long v176;
            long v181;
            long v185;
            long v187;
            long v193;
            long v194;
            long v196;
            long v201;
            long v202;
            long v203;
            long v208;
            long v209;
            long v213;
            long v214;
            long v216;
            long v221;
            long v222;
            long v223;
            long v228;
            long v233;
            byte v236;
            long v238;
            long v240;
            long v242;
            long v243;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            long v261;
            long v262;
            byte v263;
            long v265;
            long v268;
            long v272;
            long v274;
            long v280;
            long v281;
            long v286;
            long v288;
            long v291;
            long v293;
            long v299;
            long v302;
            long v303;
            long v309;
            long v310;
            long v314;
            long v316;
            long v317;
            long v320;
            long v325;
            long v326;
            long v330;
            long v331;
            long v335;
            long v337;
            long v344;
            long v349;
            long v358;
            long v360;
            long v366;
            long v368;
            long v370;
            long v371;
            long v374;
            long v378;
            long v380;
            long v386;
            long v387;
            long v392;
            long v394;
            long v397;
            long v399;
            long v405;
            long v407;
            long v409;
            long v413;
            long v414;
            long v416;
            long v419;
            Object[] v424 = new Object[7];
            long v425;
            long v426;
            long v427;
            long v428;

        if (arg0 == 0) {
            // goto LABEL_62;
        }
        if (arg0.length <= 0) {
            // goto LABEL_62;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_62:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_348;
        }
        if (arg0 == 0) {
            // goto LABEL_348;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_64;
        }
        v13 = arg0[1] instanceof Integer;
        if (v13 == 0) {
            // label LABEL_66:
            // goto LABEL_349;
        }
        if (arg0[1] == 0) {
            // goto LABEL_348;
        }
        v17 = LOWORD(arg0[1].intValue());
        if (arg0 == 0) {
            // goto LABEL_348;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_64;
        }
        if ((arg0[2] instanceof CP) == 0) {
            // goto LABEL_67;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // label LABEL_64:
            // goto LABEL_349;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // label LABEL_67:
            // goto LABEL_66;
        }
        if (arg0[3] == 0) {
            // goto LABEL_348;
        }
        v23 = arg0[3].intValue();
        v27 = (v17 | ((*(arg0 + 1)) << 16)) ^ ex.a;
        v28 = ((v17 | ((*(arg0 + 1)) << 16)) ^ ex.a) ^ 0xBC8E4F74A62;
        if (((int)(NativeSupport.raw(53661, v426))) == 0) {
            v63 = Object.lookup();
            return;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v73 = MethodType.methodType();
            v63.findStatic();
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v63;
            v91[1] = "l";
            v91[2] = v89;
            v426 = InternalUtil.invokeMethodHandle();
            v426 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v426);
            v426 = sub_46EF4360ED20(a1, 53661, v97);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        v427 = (int)(v28 >>> 32);
        v42 = WORD1(v28);
        v428 = v40.intValue();
        switch (v23) {
            case 0:
                if (((int)(NativeSupport.raw(53663, v426))) != 0) {
                    // goto LABEL_96;
                }
                if (Object.class == 0) {
                    // goto LABEL_154;
                }
                if (lookup == 0) {
                    // goto LABEL_154;
                }
                v151 = Object.lookup();
                // goto LABEL_154;
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v160 = NativeSupport.raw(a1, 3, Class.class, 0);
                v159 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
                v159 = env;
                if (String.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v160, 1, String.class);
                v159 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v160, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_154;
                }
                v166 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                // goto LABEL_154;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_154;
                }
                v168 = env;
                if (self.findStatic == 0) {
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                NativeSupport.raw(a1, aBxes);
                v151.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_154;
                }
                v174 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_253;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v159 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v176 = NativeSupport.raw(a1, 3, Class.class, 0);
                v159 = env;
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v176, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_154;
                }
                v174 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_253:
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v176[1] = v181;
                v176[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_154;
                }
                v185 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v159 = env;
                if (Object.class == 0) {
                    // label LABEL_190:
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_155;
                }
                v187 = NativeSupport.raw(a1, 3, Object.class, 0, v176, v166);
                v187[0] = v151;
                v187[1] = "l";
                v187[2] = v185;
                if (InternalUtil.class == 0) {
                    // goto LABEL_154;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_154;
                }
                v426 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_154;
                }
                v426 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v193 = NewGlobalRef(v426);
                v426 = sub_46EF4360ED20(a1, 53663, v193);
                // label LABEL_96:
                v99 = env;
                v100 = NativeSupport.raw(a1, 3, Object.class, 0);
                v100[0] = *(arg0 + 1);
                if (Long.class == 0) {
                    // goto LABEL_260;
                }
                if (Long.class == 0) {
                    // goto LABEL_260;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_260;
                }
                v106 = Long.valueOf();
                v100[1] = v106;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v107 = Long.valueOf();
                v100[2] = v107;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_260;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_260;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_260;
                }
                v111 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_260;
                }
                if (self.booleanValue == 0) {
                    // goto LABEL_260;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v28 = (int)v28;
                if (Object.class == 0) {
                    // goto LABEL_260;
                }
                // goto LABEL_260;
                v114 = (int)v28;
                if (Integer.class == 0) {
                    // goto LABEL_260;
                }
                if (Integer.class == 0) {
                    // goto LABEL_260;
                }
                v118 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v425 = 4;
                v121 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+6);
                if (((int)v28) == 0) {
                    // goto LABEL_258;
                }
        // [invalid target] (int)v28[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v122 = WORD1(v28);
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v123 = Integer.valueOf(v122);
                if ((WORD1(v28)) == 0) {
                    // goto LABEL_258;
                }
                WORD1(v28)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v124 = (int)(v111.booleanValue());
                if (Boolean.class == 0) {
                    // goto LABEL_260;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_260;
                }
                v118 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v128 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+4);
                if (((int)(v111.booleanValue())) == 0) {
                    // goto LABEL_258;
                }
        // [invalid target] (int)(v111.booleanValue())[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v129 = *(arg0 + 1);
                v130 = *(arg0 + 1);
                if ((*(arg0 + 1)) == 0) {
                    // goto LABEL_258;
                }
                v130[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (Integer.class == 0) {
                    // goto LABEL_260;
                }
                if (Integer.class == 0) {
                    // goto LABEL_260;
                }
                v118 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v135 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
                if (v427 != 0) {
                    v427[0] = /*value unresolved*/ null;
                    v118 = env;
                    NativeSupport.raw(a1, ex.class, ex.a, stack);
                    if (((int)v428) != 0) {
                        return;
                    }
                    // goto LABEL_48;
                    // goto LABEL_154;
                    // goto LABEL_427;
                    // label LABEL_260:
                    v243 = NativeSupport.exceptionOccurred();
                    // goto LABEL_261;
                    // label LABEL_154:
                    v152 = NativeSupport.exceptionOccurred();
                    // label LABEL_155:
                    v54 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_277;
                    }
                    if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                        if ((v152 instanceof Pl) == 0) {
                            // goto LABEL_353;
                        }
                        // label LABEL_313:
                        // goto LABEL_314;
                    }
                    // goto LABEL_263;
                }
                // label LABEL_258:
                v242 = env;
                if (NullPointerException.class == 0) {
                    v243 = NativeSupport.raw(a1);
                    // label LABEL_261:
                    v54 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_277;
                    }
                    if ((NativeSupport.raw(a1, v243, Pl.class)) == 0) {
                        v263 = v243 instanceof Pl;
                        // goto LABEL_312;
                    }
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_260;
                // label LABEL_427:
                v243 = NativeSupport.raw(a1);
                // goto LABEL_261;
                v52 = NativeSupport.raw(a1);
                v156 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_411;
                }
                if ((NativeSupport.raw(a1, v52, Pl.class)) == 0) {
                    if ((v52 instanceof Pl) == 0) {
                        // goto LABEL_411;
                    }
                    // goto LABEL_313;
                }
                // label LABEL_263:
                if (((int)(NativeSupport.raw(53666, v426))) != 0) {
                    // goto LABEL_264;
                }
                // label LABEL_282:
                v262 = NativeSupport.exceptionOccurred();
                // label LABEL_310:
                v149 = env;
                if (Pl.class == 0) {
                    // label LABEL_352:
                    NativeSupport.raw(a1);
                    // goto LABEL_353;
                }
                v263 = NativeSupport.raw(a1, v262, Pl.class);
                // label LABEL_312:
                if (v263 == 0) {
                    // goto LABEL_353;
                }
                // goto LABEL_313;
                v247 = env;
                if (Class.class == 0) {
                    // goto LABEL_309;
                }
                v265 = NativeSupport.raw(a1, 3, Class.class, 0);
                v247 = env;
                // label LABEL_309:
                v262 = NativeSupport.raw(a1);
                // goto LABEL_310;
                NativeSupport.raw(a1, v265, 2, v268);
                if (methodType == 0) {
                    // goto LABEL_282;
                }
                v272 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_282;
                }
                // goto LABEL_282;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_282;
                }
                v274 = env;
                if (self.findStatic == 0) {
                    v262 = NativeSupport.raw(a1);
                    // goto LABEL_310;
                }
                v416 = NativeSupport.raw(a1, aBxes);
                v261.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_282;
                }
                if (Pl.class == 0) {
                    // label LABEL_418:
                    v52 = NativeSupport.exceptionOccurred();
                    // goto LABEL_278;
                }
                v280 = env;
                if (Class.class == 0) {
                    // goto LABEL_425;
                }
                v281 = NativeSupport.raw(a1, 3, Class.class, 0, v416, v272);
                v280 = env;
                if (Object.class == 0) {
                    // goto LABEL_425;
                }
                NativeSupport.raw(a1, v281, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_308;
                }
                v286 = env;
                if (Long.TYPE == 0) {
                    v299 = NativeSupport.raw(a1);
                    // goto LABEL_430;
                }
                v288 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v281[1] = v288;
                v281[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_308;
                }
                v291 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_308;
                }
                v280 = env;
                if (Object.class == 0) {
                    // label LABEL_425:
                    v299 = NativeSupport.raw(a1);
                    // goto LABEL_430;
                }
                v293 = NativeSupport.raw(a1, 3, Object.class, 0, v281);
                v293[0] = v261;
                v293[1] = "l";
                v293[2] = v291;
                v426 = InternalUtil.invokeMethodHandle();
                v426 = InternalUtil.spreadOf();
                v413 = NewGlobalRef(v426);
                v426 = sub_46EF4360ED20(a1, 53666, v413);
                // label LABEL_264:
                v247 = env;
                v248 = NativeSupport.raw(a1, 3, Object.class, 0);
                v248[0] = v52;
                v254 = Long.valueOf();
                v248[1] = v254;
                v255 = Long.valueOf();
                v248[2] = v255;
                v259 = InternalUtil.invokeSpread();
                if (v259 != 0) {
                    Throw();
                } else {
                    v409 = env;
                    if (NullPointerException.class == 0) {
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_310;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_282;
                // goto LABEL_309;
                // label LABEL_308:
                v299 = NativeSupport.exceptionOccurred();
                // label LABEL_430:
                if ((v299 instanceof Pl) == 0) {
                    // goto LABEL_432;
                }
                // label LABEL_314:
                if (((int)(NativeSupport.raw(53668, v426))) != 0) {
                    // goto LABEL_315;
                }
                if (Object.class == 0) {
                    // goto LABEL_331;
                }
                if (lookup == 0) {
                    // goto LABEL_331;
                }
                v316 = Object.lookup();
                // goto LABEL_331;
                v370 = env;
                if (Class.class == 0) {
                    // goto LABEL_413;
                }
                v371 = NativeSupport.raw(a1, 3, Class.class, 0);
                v370 = env;
                // label LABEL_413:
                v317 = NativeSupport.raw(a1);
                // goto LABEL_332;
                NativeSupport.raw(a1, v371, 2, v374);
                if (methodType == 0) {
                    // goto LABEL_331;
                }
                v378 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_331;
                }
                v380 = env;
                if (self.findStatic == 0) {
                    v317 = NativeSupport.raw(a1);
                    // goto LABEL_332;
                }
                v419 = NativeSupport.raw(a1, aBxes);
                v316.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (Pl.class == 0) {
                    // goto LABEL_418;
                }
                v386 = env;
                if (Class.class == 0) {
                    // goto LABEL_421;
                }
                v387 = NativeSupport.raw(a1, 3, Class.class, 0, v419, v378);
                v386 = env;
                if (Object.class == 0) {
                    // goto LABEL_421;
                }
                NativeSupport.raw(a1, v387, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_409:
                    v405 = NativeSupport.exceptionOccurred();
                    // goto LABEL_422;
                }
                v392 = env;
                if (Long.TYPE == 0) {
                    v405 = NativeSupport.raw(a1);
                    // label LABEL_422:
                    if ((v405 instanceof Pl) != 0) {
                        // goto LABEL_336;
                    }
                    // label LABEL_432:
                    Throw(v405);
                    return;
                }
                v394 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v387[1] = v394;
                v387[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_409;
                }
                v397 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v386 = env;
                if (Object.class == 0) {
                    // label LABEL_421:
                    v405 = NativeSupport.raw(a1);
                    // goto LABEL_422;
                }
                v399 = NativeSupport.raw(a1, 3, Object.class, 0, v387);
                v399[0] = v316;
                v399[1] = "l";
                v399[2] = v397;
                if (InternalUtil.class == 0) {
                    // goto LABEL_409;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_409;
                }
                v426 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_409;
                }
                v426 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_409;
                }
                v414 = NewGlobalRef(v426);
                v426 = sub_46EF4360ED20(a1, 53668, v414);
                // label LABEL_315:
                v302 = env;
                if (Object.class == 0) {
                    v52 = NativeSupport.raw(a1);
                    v368 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v52, Pl.class)) != 0) {
                            // goto LABEL_335;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // label LABEL_411:
                    v331 = env;
                    // goto LABEL_412;
                }
                v303 = NativeSupport.raw(a1, 3, Object.class, 0);
                v303[0] = v405;
                if (Long.class == 0) {
                    // goto LABEL_331;
                }
                if (Long.class == 0) {
                    // goto LABEL_331;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_331;
                }
                v309 = Long.valueOf();
                v303[1] = v309;
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                v310 = Long.valueOf();
                v303[2] = v310;
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_331;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_331;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_331;
                }
                v314 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_331;
                }
                if (v314 != 0) {
                    Throw();
                    // label LABEL_331:
                    v317 = NativeSupport.exceptionOccurred();
                    // goto LABEL_332;
                }
                v407 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_331;
                v317 = NativeSupport.raw(a1);
                // label LABEL_332:
                v149 = env;
                if (Pl.class == 0) {
                    // goto LABEL_352;
                }
                v236 = NativeSupport.raw(a1, v317, Pl.class);
                // label LABEL_334:
                if (v236 == 0) {
                    // goto LABEL_353;
                }
                // label LABEL_335:
                // label LABEL_336:
                if (((int)(NativeSupport.raw(53670, v426))) == 0) {
                    v335 = Object.lookup();
                    return;
                    v337 = new Class[3];
                    v337[0] = MethodHandles.Lookup.class;
                    v337[1] = String.class;
                    v337[2] = MethodType.class;
                    v344 = MethodType.methodType();
                    return;
                    v335.findStatic();
                    return;
                    v349 = new Class[3];
                    v349[0] = Object.class;
                    v349[1] = Long.TYPE;
                    v349[2] = Long.TYPE;
                    v358 = MethodType.methodType();
                    v360 = new Object[3];
                    v360[0] = v335;
                    v360[1] = "l";
                    v360[2] = v358;
                    v426 = InternalUtil.invokeMethodHandle();
                    v426 = InternalUtil.spreadOf();
                    v366 = NewGlobalRef(v426);
                    v426 = sub_46EF4360ED20(a1, 53670, v366);
                }
                v320 = new Object[3];
                v320[0] = v317;
                v325 = Long.valueOf();
                v320[1] = v325;
                v326 = Long.valueOf();
                v320[2] = v326;
                v330 = InternalUtil.invokeSpread();
                if (v330 != 0) {
                    v331 = env;
                    // label LABEL_412:
                    NativeSupport.raw(a1);
                    return;
                }
                // goto LABEL_348;
                break;
            case 1:
                v28 = (int)v28;
                // label LABEL_48:
                if (Object.class == 0) {
                    // goto LABEL_244;
                }
                // goto LABEL_244;
                if (Integer.class == 0) {
                    // goto LABEL_244;
                }
                if (Integer.class == 0) {
                    // goto LABEL_244;
                }
                v48 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_54:
                    v51 = NativeSupport.exceptionOccurred();
                    // goto LABEL_55;
                }
                v425 = 4;
                v194 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+6);
                if (v28 == 0) {
                    // goto LABEL_242;
                }
                v28[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                v196 = Integer.valueOf(v42);
                if (v42 == 0) {
                    // label LABEL_242:
                    v233 = env;
                    if (NullPointerException.class == 0) {
                        v213 = NativeSupport.raw(a1);
                        // label LABEL_245:
                        v54 = env;
                        if ((NativeSupport.raw(a1, v213, Pl.class)) == 0) {
                            v236 = v213 instanceof Pl;
                            // goto LABEL_334;
                        }
                        // goto LABEL_313;
                        // goto LABEL_277;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_244:
                    v213 = NativeSupport.exceptionOccurred();
                    // goto LABEL_245;
                }
                v42[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_244;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_244;
                }
                v48 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_54;
                }
                v201 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+4);
                if (1 != 0) {
                    1[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_54;
                    }
                    v202 = *(arg0 + 1);
                    v203 = *(arg0 + 1);
                    if ((*(arg0 + 1)) != 0) {
                        v203[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_54;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_54;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_54;
                        }
                        v208 = env;
                        if (Integer.valueOf == 0) {
                            // label LABEL_256:
                            v51 = NativeSupport.raw(a1);
                            // goto LABEL_55;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_54;
                        }
                        v209 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
                        if (v427 != 0) {
                            v427[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_54;
                            }
                            if (ex.class == 0) {
                                // goto LABEL_54;
                            }
                            if (ex.class == 0) {
                                // goto LABEL_54;
                            }
                            v208 = env;
                            NativeSupport.raw(a1, ex.class, ex.a, stack);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_54;
                            }
                            if (((int)v428) != 0) {
                                return;
                            }
                            // goto LABEL_141;
                            // goto LABEL_256;
                        }
                    }
                    v240 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_54;
                    v51 = NativeSupport.raw(a1);
                    // label LABEL_55:
                    v54 = env;
                    if ((NativeSupport.raw(a1, v51, Pl.class)) == 0) {
                        if ((v51 instanceof Pl) == 0) {
                            // goto LABEL_353;
                        }
                        // goto LABEL_335;
                    }
                    // goto LABEL_313;
                    // label LABEL_277:
                    NativeSupport.raw(a1);
                    // label LABEL_278:
                    // label LABEL_353:
                    Throw(v51);
                    return;
                }
                // goto LABEL_242;
                v213 = NativeSupport.raw(a1);
                // goto LABEL_245;
            case 2:
                v28 = (int)v28;
                // label LABEL_141:
                if (Object.class == 0) {
                    // goto LABEL_147;
                }
                // goto LABEL_147;
                if (Integer.class == 0) {
                    // goto LABEL_147;
                }
                if (Integer.class == 0) {
                    // goto LABEL_147;
                }
                v144 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_147:
                    v147 = NativeSupport.exceptionOccurred();
                    // goto LABEL_148;
                }
                v425 = 4;
                v214 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+6);
                if (v28 == 0) {
                    // goto LABEL_248;
                }
                v28[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                v216 = Integer.valueOf(v42);
                if (v42 == 0) {
                    // goto LABEL_248;
                }
                v42[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_147;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_147;
                }
                v144 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                v221 = NativeSupport.raw(a1, Boolean.class, Boolean.valueOf, stack+4);
                if (0 == 0) {
                    // goto LABEL_248;
                }
                0[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                v222 = *(arg0 + 1);
                v223 = *(arg0 + 1);
                if ((*(arg0 + 1)) == 0) {
                    // goto LABEL_248;
                }
                v223[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                if (Integer.class == 0) {
                    // goto LABEL_147;
                }
                if (Integer.class == 0) {
                    // goto LABEL_147;
                }
                v144 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_147;
                }
                v228 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+2);
                if (v427 != 0) {
                    v427[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_147;
                    }
                    if (ex.class == 0) {
                        // goto LABEL_147;
                    }
                    if (ex.class == 0) {
                        // goto LABEL_147;
                    }
                    v144 = env;
                    NativeSupport.raw(a1, ex.class, ex.a, stack);
                    return;
                    // goto LABEL_147;
                    // goto LABEL_241;
                }
                // label LABEL_248:
                v238 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_147;
                v147 = NativeSupport.raw(a1);
                // label LABEL_148:
                v149 = env;
                if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                    // goto LABEL_353;
                }
                // goto LABEL_335;
                // goto LABEL_352;
                // label LABEL_241:
                v147 = NativeSupport.raw(a1);
                // goto LABEL_148;
            default:
                return;
        }
    }

    // native EA: 0x46ef3873ec00  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Y(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            int v31;
            int v36;
            long v48;
            long v50;
            long v55;
            long v59;
            long v63;
            int v66;
            int v69;
            long v76;
            long v79;
            long v84;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v112;
            long v114;
            long v116;
            long v117;
            long v118;
            long v119;
            int v120;

        if (arg0 == 0) {
            // goto LABEL_80;
        }
        if (arg0.length <= 0) {
            // goto LABEL_81;
        }
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_83:
            // goto LABEL_85;
        }
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        if (self.longValue == 0) {
            // goto LABEL_85;
        }
        if (arg0[0] == 0) {
            // goto LABEL_80;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v11 = arg0[0].longValue();
        if (ex.class == 0) {
            // goto LABEL_85;
        }
        if (ex.a == 0) {
            // goto LABEL_85;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v15 = ex.a ^ v11;
        v16 = v15 ^ 0x7E0CE8168284;
        if (((int)(NativeSupport.raw(53667, v118))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            if (lookup == 0) {
                // goto LABEL_85;
            }
            v117 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            // goto LABEL_85;
            if (Class.class == 0) {
                // goto LABEL_85;
            }
            v76 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_85;
            }
            v76[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v76[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_85;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_85;
            }
            if (self.findStatic == 0) {
                // goto LABEL_85;
            }
            v117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (Integer.class == 0) {
                // goto LABEL_85;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_85;
            }
            if (Class.class == 0) {
                // goto LABEL_85;
            }
            v91 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_85;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_85;
            }
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_85;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (Object.class == 0) {
                // goto LABEL_85;
            }
            v102 = new Object[3];
            v102[0] = v117;
            v102[1] = "l";
            v102[2] = v100;
            if (InternalUtil.class == 0) {
                // goto LABEL_85;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_85;
            }
            v118 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_85;
            }
            v118 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            v108 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 53667, v108);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v112 = v28.intValue();
        v119 = v16 >> 16;
        v120 = (int)v16;
        if (v15 < 2) {
            v31 = -(v15 != 1);
        }
        // label LABEL_27:
        // label LABEL_28:
        v116 = 0;
        v112 = 0;
        if (((int)v112) < ((int)self.S)) {
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_85;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_85;
                }
            }
            if (self.D == 0) {
                // goto LABEL_85;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_85;
            }
            if (self.D == 0) {
                // goto LABEL_80;
            }
            if ((((int)0) < self.D.length) && (((int)0) >= 0)) {
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_85;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_85;
                    }
                }
                if (self.m == 0) {
                    // goto LABEL_85;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_85;
                }
                if (self.m != 0) {
                    if ((((int)0) < self.m.length) && (((int)0) >= 0)) {
                        v48 = GetPrimitiveArrayCritical(self.m, 0);
                        ReleasePrimitiveArrayCritical(self.m, v48, 2);
                        if (Object.class == 0) {
                            // goto LABEL_85;
                        }
                        // goto LABEL_85;
                        v50 = *(v48 + (4 * ((int)0)));
                        if (Integer.class == 0) {
                            // goto LABEL_85;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_85;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_85;
                        }
                        v114 = 3;
                        v55 = Integer.valueOf(v50);
                        if ((*(v48 + (4 * ((int)0)))) != 0) {
                            *(v48 + (4 * ((int)0)))[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_85;
                            }
                            if (self.D[0] != 0) {
                                self.D[0][0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_85;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_85;
                                }
                                v59 = Integer.valueOf(v120);
                                if (v120 != 0) {
                                    v120[0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_85;
                                    }
                                    if (Long.class == 0) {
                                        // goto LABEL_85;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_85;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_85;
                                    }
                                    v63 = Long.valueOf(self.D[0]);
                                    self.D[0][0] = /*value unresolved*/ null;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_85;
                                    }
                                    if (ex.class == 0) {
                                        // goto LABEL_85;
                                    }
                                    if (self.E == 0) {
                                        // goto LABEL_85;
                                    }
                                    self.E(self.D[0]);
                                    // goto LABEL_77;
                                    // goto LABEL_85;
                                }
                            }
                        }
                        // goto LABEL_80;
                    }
                    // goto LABEL_81;
                }
                // label LABEL_80:
                // goto LABEL_83;
            }
            // label LABEL_81:
            // goto LABEL_83;
        }
        while (1) {
            v112 = __PAIR64__((int)(v15 >>> 32), v31);
            if (v15 > 1) {
                break;
            }
            if (((int)(++v66)) >= 0x100) {
        }
            // label LABEL_77:
            ++v36;
            v112 = v112;
            if (v112 == 0) {
                v69 = 0 + 1;
                if (v69 < 0x100) {
                    // goto LABEL_28;
                }
                // goto LABEL_27;
            }
        }
        // label LABEL_85:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef38740090  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int G(Object[] arg0) {
            byte v11;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v39;
            int v40;
            int v41;
            long v54;
            long v58;
            long v61;
            long v63;
            long v66;
            long v71;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v99;
            long v100;
            long v104;
            long v108;
            long v112;
            long v116;
            long v117;
            long v120;
            long v121;
            long v124;
            long v126;
            long v131;
            long v132;
            long v136;
            long v142;
            long v148;
            long v150;
            long v156;
            long v159;
            long v164;
            long v166;
            long v168;
            long v174;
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
            long v225;
            long v227;
            long v234;
            long v239;
            long v248;
            long v250;
            long v256;
            long v265;
            Object[] v266 = new Object[5];
            long v267;
            long v269;
            Object[] v270 = new Object[17];

        if (arg0 == 0) {
            // goto LABEL_206;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_207;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_81:
            // goto LABEL_207;
        }
        if (arg0[1] == 0) {
            // goto LABEL_206;
        }
        if (arg0 == 0) {
            // goto LABEL_206;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof CP) == 0) {
            // goto LABEL_81;
        }
        v21 = ex.a ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(53669, v265))) == 0) {
            v61 = Object.lookup();
            return 0;
            v63 = new Class[3];
            v66 = env;
            NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v71 = MethodType.methodType();
            v61.findStatic();
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v61;
            v89[1] = "l";
            v89[2] = v87;
            v265 = InternalUtil.invokeMethodHandle();
            v265 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v265);
            v265 = sub_46EF4360ED20(a1, 53669, v95);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (arg0[0] != 0) {
            if (self.i != 0) {
                if ((((int)(arg0[0].ordinal())) >= self.i.length) || (((int)(arg0[0].ordinal())) < 0)) {
                    // goto LABEL_3;
                }
                v39 = GetPrimitiveArrayCritical(self.i, 0);
                ReleasePrimitiveArrayCritical(self.i, v39, 2);
                v40 = v33.intValue();
                if (v40 == 0) {
                    // label LABEL_117:
                    if (((int)(NativeSupport.raw(53676, v265))) != 0) {
                        // goto LABEL_118;
                    }
                    // label LABEL_143:
                    v117 = NativeSupport.exceptionOccurred();
                    // goto LABEL_192;
                    v99 = env;
                    v142 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v99 = env;
                    NativeSupport.raw(a1, v142, 0, MethodHandles.Lookup.class);
                    v99 = env;
                    NativeSupport.raw(a1, v142, 1, String.class);
                    v99 = env;
                    NativeSupport.raw(a1, v142, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_143;
                    }
                    v148 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_143;
                    }
                    // goto LABEL_143;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_143;
                    }
                    v150 = env;
                    if (self.findStatic != 0) {
                        NativeSupport.raw(a1, "a");
                        v269 = v116.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_143;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_143;
                        }
                        v156 = env;
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v99 = env;
                        if (Class.class == 0) {
                            // goto LABEL_191;
                        }
                        v159 = NativeSupport.raw(a1, 2, Class.class, 0);
                        v159[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_143;
                        }
                        v156 = env;
                        v164 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v159[1] = v164;
                        if (MethodType.class == 0) {
                            // goto LABEL_143;
                        }
                        v166 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_143;
                        }
                        v99 = env;
                        v168 = NativeSupport.raw(a1, 3, Object.class, 0, v159, v148);
                        v168[0] = v116;
                        v168[1] = "c";
                        v168[2] = v166;
                        v265 = InternalUtil.invokeMethodHandle();
                        v265 = InternalUtil.spreadOf();
                        v174 = NewGlobalRef(v265);
                        v265 = sub_46EF4360ED20(a1, 53676, v174);
                        // label LABEL_118:
                        v99 = env;
                        v100 = NativeSupport.raw(a1, 2, Object.class, 0);
                        v104 = Integer.valueOf();
                        v100[0] = v104;
                        v108 = Long.valueOf();
                        v100[1] = v108;
                        v112 = InternalUtil.invokeSpread();
                        if (((int)(*(v39 + (4 * ((int)(arg0[0].ordinal())))))) >= ((int)(v112.intValue()))) {
                            return 0;
                        }
                        if (self == 0) {
                        }
                        // label LABEL_46:
                        ++LODWORD(v266[2]);
                        if (self == 0) {
                        }
                        self.S = (int)self;
                        if (self == 0) {
                        }
                        if (self.D != 0) {
                            self.D[self] = arg0[0];
                            if (self == 0) {
                            }
                            if (arg0[0] != 0) {
                                if (self.i != 0) {
                                    if ((((int)(arg0[0].ordinal())) >= self.i.length) || (((int)(arg0[0].ordinal())) < 0)) {
                                        // label LABEL_164:
                                        // goto LABEL_208;
                                    }
                                    NativeSupport.setIntArrayRegion(self.i, (int)(arg0[0].ordinal()), 1, stack);
                                    return 0;
                                    v267 = 1;
                                    v54 = Integer.valueOf(self);
                                    self[0] = /*value unresolved*/ null;
                                    v58 = Long.valueOf(v21 ^ 0x23A63EF43103);
        // [invalid target] v21 ^ 0x23A63EF43103[0] = /*value unresolved*/ null;
                                    self.B(v21 ^ 0x23A63EF43103);
                                    return 0;
                                }
                            }
                        }
                        // label LABEL_163:
                        // goto LABEL_164;
                        // goto LABEL_143;
                        // goto LABEL_191;
                        // goto LABEL_143;
                        // goto LABEL_191;
                        v117 = NativeSupport.raw(a1);
                    } else {
                        v117 = NativeSupport.raw(a1);
                    }
                    // label LABEL_192:
                    v124 = env;
                    if ((NativeSupport.raw(a1, v117, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(53677, v265))) == 0) {
                            v192 = Object.lookup();
                            return 0;
                            v194 = new Class[3];
                            v194[0] = MethodHandles.Lookup.class;
                            v194[1] = String.class;
                            v194[2] = MethodType.class;
                            v201 = MethodType.methodType();
                            return 0;
                            v192.findStatic();
                            return 0;
                            v206 = new Class[3];
                            v206[0] = Object.class;
                            v206[1] = Long.TYPE;
                            v206[2] = Long.TYPE;
                            v215 = MethodType.methodType();
                            v217 = new Object[3];
                            v217[0] = v192;
                            v217[1] = "l";
                            v217[2] = v215;
                            v265 = InternalUtil.invokeMethodHandle();
                            v265 = InternalUtil.spreadOf();
                            v223 = NewGlobalRef(v265);
                            v265 = sub_46EF4360ED20(a1, 53677, v223);
                        }
                        v178 = new Object[3];
                        v178[0] = v117;
                        v183 = Long.valueOf();
                        v178[1] = v183;
                        v184 = Long.valueOf();
                        v178[2] = v184;
                        v188 = InternalUtil.invokeSpread();
                        if (v188 != 0) {
                            // label LABEL_205:
                            v189 = env;
                            // label LABEL_212:
                            NativeSupport.raw(a1);
                            return 0;
                        }
                        // goto LABEL_206;
                    }
                    // label LABEL_211:
                    v189 = env;
                    // goto LABEL_212;
                    // goto LABEL_210;
                    // label LABEL_191:
                    v117 = NativeSupport.raw(a1);
                    // goto LABEL_192;
                }
                if (((int)0xEA46A80CC9022642) >= 0) {
                    return 0;
                }
                if (v21 < 0xD2A9FC59564A811D) {
                    v41 = -(v21 != 0xD2A9FC59564A811C);
                }
                if (v21 < 0xD2A9FC59564A811D) {
                    // goto LABEL_46;
                }
                // goto LABEL_114;
                v120 = env;
                if (NullPointerException.class == 0) {
                    v121 = NativeSupport.raw(a1);
                    // label LABEL_150:
                    v124 = env;
                    if ((NativeSupport.raw(a1, v121, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(53674, v265))) == 0) {
                            v225 = Object.lookup();
                            return 0;
                            v227 = new Class[3];
                            v227[0] = MethodHandles.Lookup.class;
                            v227[1] = String.class;
                            v227[2] = MethodType.class;
                            v234 = MethodType.methodType();
                            return 0;
                            v225.findStatic();
                            return 0;
                            v239 = new Class[3];
                            v239[0] = Object.class;
                            v239[1] = Long.TYPE;
                            v239[2] = Long.TYPE;
                            v248 = MethodType.methodType();
                            v250 = new Object[3];
                            v250[0] = v225;
                            v250[1] = "l";
                            v250[2] = v248;
                            v265 = InternalUtil.invokeMethodHandle();
                            v265 = InternalUtil.spreadOf();
                            v256 = NewGlobalRef(v265);
                            v265 = sub_46EF4360ED20(a1, 53674, v256);
                        }
                        v126 = new Object[3];
                        v126[0] = v121;
                        v131 = Long.valueOf();
                        v126[1] = v131;
                        v132 = Long.valueOf();
                        v126[2] = v132;
                        v136 = InternalUtil.invokeSpread();
                        if (v136 == 0) {
                            // goto LABEL_163;
                        }
                        // goto LABEL_205;
                    }
                    // goto LABEL_211;
                    // label LABEL_210:
                    NativeSupport.raw(a1);
                    // goto LABEL_211;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_114:
                // goto LABEL_117;
                v121 = NativeSupport.exceptionOccurred();
                // goto LABEL_150;
            }
        }
        // label LABEL_206:
        // label LABEL_207:
        // label LABEL_208:
    }

    // native EA: 0x46ef38743420  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void B(Object[] arg0) {
            byte v11;
            int v14;
            byte v17;
            long v20;
            long v26;
            long v31;
            long v32;
            long v33;
            long v37;
            int v39;
            long v43;
            long v44;
            long v47;
            long v52;
            long v53;
            long v57;
            long v59;
            long v65;
            long v66;
            long v70;
            int v72;
            long v78;
            long v81;
            long v86;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v114;
            long v117;
            long v122;
            long v125;
            long v128;
            long v136;
            long v138;
            long v144;
            long v146;
            long v147;
            long v153;
            long v154;
            long v156;
            long v158;
            byte v160;
            long v162;
            long v164;
            long v165;
            long v168;
            long v171;
            long v176;
            long v182;
            long v185;
            long v194;
            long v196;
            long v202;
            long v204;
            long v207;
            long v209;
            long v236;
            long v237;
            long v243;
            long v247;
            long v252;
            long v254;
            long v255;
            long v260;
            long v264;
            long v266;
            long v272;
            long v310;
            long v316;
            long v326;
            long v363;
            long v364;
            int v365;
            long v367;
            long v370;
            long v372;
            long v379;
            long v387;
            long v401;
            long v403;
            long v409;
            long v411;
            long v416;
            long v417;
            long v422;
            long v423;
            long v433;
            long v434;
            long v440;
            long v442;
            long v443;
            long v450;
            long v452;
            long v457;
            long v458;
            long v463;
            long v465;
            long v468;
            long v470;
            long v476;
            long v477;
            long v481;
            byte v483;
            long v484;
            long v486;
            long v491;
            long v492;
            long v496;
            long v498;
            long v502;
            long v504;
            long v511;
            long v515;
            long v524;
            long v526;
            long v532;
            long v547;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            Object[] v561 = new Object[17];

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
            // goto LABEL_279;
        }
        v14 = arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_67;
        }
        v17 = arg0[0] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_280;
        }
        if (arg0[0] == 0) {
            // goto LABEL_279;
        }
        v20 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(53673, v554))) == 0) {
            v558 = Object.lookup();
            return;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            v558.findStatic();
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v558;
            v104[1] = "l";
            v104[2] = v102;
            v554 = InternalUtil.invokeMethodHandle();
            v554 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 53673, v110);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = v20 ^ ex.a;
        v33 = Long.valueOf();
        v26[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v39 = v37.intValue();
        if (self.D == 0) {
            // label LABEL_279:
            // goto LABEL_280;
        }
        if ((v14 >= 0) && (v14 < self.D.length)) {
            v43 = env;
            v558 = v14;
            v44 = NativeSupport.raw(a1, self.D, (int)v14);
            if (((int)(NativeSupport.raw(53675, v554))) == 0) {
                v555 = Object.lookup();
                return;
                v114 = new Class[3];
                v117 = env;
                NativeSupport.raw(a1, v114, 0, MethodHandles.Lookup.class);
                v114[1] = String.class;
                v114[2] = MethodType.class;
                v122 = MethodType.methodType();
                return;
                v557 = v555.findStatic();
                return;
                v125 = new Class[3];
                v128 = env;
                NativeSupport.raw(a1, v125, 0, Object.class);
                v125[1] = Long.TYPE;
                v125[2] = Long.TYPE;
                v136 = MethodType.methodType();
                v138 = new Object[3];
                v138[0] = v555;
                v138[1] = "l";
                v138[2] = v136;
                v554 = InternalUtil.invokeMethodHandle();
                v554 = InternalUtil.spreadOf();
                v144 = NewGlobalRef(v554);
                v554 = sub_46EF4360ED20(a1, 53675, v144);
            }
            v47 = new Object[3];
            v47[0] = v44;
            v52 = Long.valueOf();
            v47[1] = v52;
            v53 = Long.valueOf();
            v47[2] = v53;
            v57 = InternalUtil.invokeSpread();
            if (v39 != 0) {
                // goto LABEL_53;
            }
            if (((int)(NativeSupport.raw(53696, v554))) != 0) {
                // goto LABEL_128;
            }
            if (Object.class == 0) {
                // goto LABEL_183;
            }
            if (lookup == 0) {
                // goto LABEL_183;
            }
            v555 = Object.lookup();
            // goto LABEL_183;
            v236 = env;
            if (Class.class == 0) {
                // goto LABEL_237;
            }
            v237 = NativeSupport.raw(a1, 3, Class.class, 0);
            v236 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
            v236 = env;
            if (String.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v237, 1, String.class);
            v236 = env;
            if (MethodType.class == 0) {
                // goto LABEL_237;
            }
            NativeSupport.raw(a1, v237, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_183;
            }
            v243 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_183;
            }
            if (ex.class == 0) {
                // goto LABEL_183;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_183;
            }
            v247 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v559 = v555.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_183;
                }
                v252 = env;
                v560 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v236 = env;
                // label LABEL_237:
                v204 = NativeSupport.raw(a1);
                // goto LABEL_184;
                NativeSupport.raw(a1, v254, 0, v255);
                if (Long.class == 0) {
                    // goto LABEL_183;
                }
                v252 = env;
                v260 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v254[1] = v260;
                v254[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_183;
                }
                v264 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                v236 = env;
                v266 = NativeSupport.raw(a1, 3, Object.class, 0, v254, v243);
                v266[0] = v555;
                v266[1] = "\u00d4";
                v266[2] = v264;
                if (InternalUtil.class == 0) {
                    // goto LABEL_183;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_183;
                }
                v554 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_183;
                }
                v554 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                v272 = NewGlobalRef(v554);
                v554 = sub_46EF4360ED20(a1, 53696, v272);
                // label LABEL_128:
                v146 = env;
                v147 = NativeSupport.raw(a1, 3, Object.class, 0, v47);
                v147[0] = v57;
                if (Long.class == 0) {
                    // goto LABEL_188;
                }
                if (Long.class == 0) {
                    // goto LABEL_188;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_188;
                }
                v153 = Long.valueOf();
                v147[1] = v153;
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                v154 = Long.valueOf();
                v147[2] = v154;
                if (NativeSupport.hasException()) {
                    // goto LABEL_183;
                }
                // label LABEL_188:
                v209 = NativeSupport.exceptionOccurred();
                // goto LABEL_191;
                v158 = v156.method();
                v160 = v158.booleanValue();
                if (v160 == 0) {
                    // label LABEL_143:
                    v555 = -1;
                    if (v32 < 2) {
                        // label LABEL_328:
                        if (((int)(NativeSupport.raw(53720, v554))) == 0) {
                            v370 = Object.lookup();
                            return;
                            v372 = new Class[3];
                            v372[0] = MethodHandles.Lookup.class;
                            v372[1] = String.class;
                            v372[2] = MethodType.class;
                            v379 = MethodType.methodType();
                            return;
                            v556 = v370.findStatic();
                            v387 = new Class[4];
                            v387[0] = Integer.TYPE;
                            v387[1] = Integer.TYPE;
                            v387[2] = Long.TYPE;
                            v387[3] = Long.TYPE;
                            v401 = MethodType.methodType();
                            v403 = new Object[3];
                            v403[0] = v370;
                            v403[1] = "l";
                            v403[2] = v401;
                            v554 = InternalUtil.invokeMethodHandle();
                            v554 = InternalUtil.spreadOf();
                            v409 = NewGlobalRef(v554);
                            v554 = sub_46EF4360ED20(a1, 53720, v409);
                        }
                        v411 = new Object[4];
                        v416 = Integer.valueOf();
                        v411[0] = v416;
                        v417 = Integer.valueOf();
                        v411[1] = v417;
                        v422 = Long.valueOf();
                        v411[2] = v422;
                        v423 = Long.valueOf();
                        v411[3] = v423;
                        InternalUtil.invokeSpread();
                        return;
                    }
                    // goto LABEL_147;
                    v162 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_311;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_147:
                    v162 = env;
                    v164 = NativeSupport.raw(a1, self, self.C);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_150;
                    }
                    if (v39 != 0) {
                        // label LABEL_325:
                        if (v164 != 0) {
                            if (v14 < v164.length) {
                                NativeSupport.setIntArrayRegion(v164, (int)v558, 1, stack);
                                // goto LABEL_328;
                            }
        }
                        // label LABEL_280:
                        return;
                    }
                    if (v164 != 0) {
                        if (v14 < v164.length) {
                            v364 = GetPrimitiveArrayCritical(v164, 0);
                            v365 = *(v364 + (4 * ((int)v14)));
                            ReleasePrimitiveArrayCritical(v164, v364, 2);
                            if (v365 == ((int)v555)) {
                                return;
                            }
                            if (self == 0) {
                                v367 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_451;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_450;
                                }
                            }
                            if (ex.class == 0) {
                                // goto LABEL_450;
                            }
                            v367 = env;
                            if (self.C == 0) {
                                // goto LABEL_451;
                            }
                            v363 = NativeSupport.raw(a1, self, self.C);
                            if (NativeSupport.hasException()) {
                                // label LABEL_450:
                                v481 = NativeSupport.exceptionOccurred();
                                // goto LABEL_452;
                            }
                            // goto LABEL_325;
                        }
        }
                    v433 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        v434 = NativeSupport.exceptionOccurred();
                    } else {
                        v434 = NativeSupport.raw(a1);
                    }
                    v207 = env;
                    if ((NativeSupport.raw(a1, v434, Pl.class)) == 0) {
                        v477 = env;
                        // label LABEL_431:
                        v483 = NativeSupport.raw(a1, v434, Pl.class);
                        // goto LABEL_454;
                    }
                    // label LABEL_393:
                    if (((int)(NativeSupport.raw(53716, v554))) != 0) {
                        // goto LABEL_433;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_450;
                    }
                    if (lookup == 0) {
                        // goto LABEL_450;
                    }
                    v440 = Object.lookup();
                    // goto LABEL_450;
                    v442 = env;
                    if (Class.class == 0) {
                        // goto LABEL_444;
                    }
                    v443 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v442 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_444;
                    }
                    NativeSupport.raw(a1, v443, 0, MethodHandles.Lookup.class);
                    v442 = env;
                    if (String.class == 0) {
                        // goto LABEL_444;
                    }
                    NativeSupport.raw(a1, v443, 1, String.class);
                    v442 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_444;
                    }
                    NativeSupport.raw(a1, v443, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_450;
                    }
                    v450 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_450;
                    }
                    // goto LABEL_450;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_450;
                    }
                    v452 = env;
                    if (self.findStatic == 0) {
                        v481 = NativeSupport.raw(a1);
                        // goto LABEL_452;
                    }
                    v547 = NativeSupport.raw(a1, aBxes);
                    v555 = v440.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_450;
                    }
                    v457 = env;
                    v458 = NativeSupport.raw(a1, 3, Class.class, 0, v547, v450, MethodHandles.Lookup.class);
                    v457 = env;
                    NativeSupport.raw(a1, v458, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_421;
                    }
                    v463 = env;
                    if (Long.TYPE == 0) {
                        v476 = NativeSupport.raw(a1);
                        // goto LABEL_430;
                    }
                    v465 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v458[1] = v465;
                    v458[2] = Long.TYPE;
                    // label LABEL_421:
                    v476 = NativeSupport.exceptionOccurred();
                    // label LABEL_430:
                    v477 = env;
                    // goto LABEL_431;
                    v457 = env;
                    v470 = NativeSupport.raw(a1, 3, Object.class, 0, v458);
                    v470[0] = v440;
                    v470[1] = "l";
                    v470[2] = v468;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_421;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_421;
                    }
                    v554 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_421;
                    }
                    v554 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    v484 = NewGlobalRef(v554);
                    v554 = sub_46EF4360ED20(a1, 53716, v484);
                    // label LABEL_433:
                    v442 = env;
                    v486 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v486[0] = v434;
                    if (Long.class == 0) {
                        // goto LABEL_450;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_450;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_450;
                    }
                    v491 = Long.valueOf();
                    v486[1] = v491;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_450;
                    }
                    v492 = Long.valueOf();
                    v486[2] = v492;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_450;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_450;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_450;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_450;
                    }
                    v496 = InternalUtil.invokeSpread();
                    v498 = env;
                    if (NativeSupport.hasException()) {
                        v481 = NativeSupport.raw(a1);
                        // goto LABEL_452;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_450;
                    }
                    if (v496 != 0) {
                        Throw(v496);
                        // goto LABEL_450;
                    }
                    v367 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_450;
                    // label LABEL_451:
                    v481 = NativeSupport.raw(a1);
                    // label LABEL_452:
                    v310 = env;
                    v483 = NativeSupport.raw(a1, v481, Pl.class);
                    // label LABEL_454:
                    if (v483 != 0) {
                        if (((int)(NativeSupport.raw(53719, v554))) == 0) {
                            v502 = Object.lookup();
                            return;
                            v504 = new Class[3];
                            v504[0] = MethodHandles.Lookup.class;
                            v504[1] = String.class;
                            v504[2] = MethodType.class;
                            v511 = MethodType.methodType();
                            return;
                            v555 = v502.findStatic();
                            return;
                            v515 = new Class[3];
                            v515[0] = Object.class;
                            v515[1] = Long.TYPE;
                            v515[2] = Long.TYPE;
                            v524 = MethodType.methodType();
                            v526 = new Object[3];
                            v526[0] = v502;
                            v526[1] = "l";
                            v526[2] = v524;
                            v554 = InternalUtil.invokeMethodHandle();
                            v554 = InternalUtil.spreadOf();
                            v532 = NewGlobalRef(v554);
                            v554 = sub_46EF4360ED20(a1, 53719, v532);
                        }
                        v316 = new Object[3];
                        v316[0] = v481;
                        // goto LABEL_272;
                    }
                    // label LABEL_489:
                    Throw(v481);
                    return;
                    // label LABEL_488:
                    NativeSupport.raw(a1);
                    // goto LABEL_489;
                    // label LABEL_444:
                    v481 = NativeSupport.raw(a1);
                    // goto LABEL_452;
                    v476 = NativeSupport.raw(a1);
                    // goto LABEL_430;
                    // label LABEL_423:
                    v326 = NativeSupport.exceptionOccurred();
                    // goto LABEL_424;
                    // label LABEL_189:
                    NativeSupport.raw(a1);
                    // goto LABEL_489;
                    // label LABEL_311:
                    v165 = NativeSupport.raw(a1);
                    // goto LABEL_312;
                    // label LABEL_150:
                    v165 = NativeSupport.exceptionOccurred();
                    // label LABEL_312:
                    v310 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_488;
                    }
                    if ((NativeSupport.raw(a1, v165, Pl.class)) == 0) {
                        // goto LABEL_489;
                    }
                    // goto LABEL_393;
                }
                // label LABEL_53:
                if (((int)(NativeSupport.raw(53713, v554))) == 0) {
                    v555 = Object.lookup();
                    return;
                    v168 = new Class[3];
                    v171 = env;
                    NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
                    v168[1] = String.class;
                    v168[2] = MethodType.class;
                    v176 = MethodType.methodType();
                    return;
                    v559 = v555.findStatic();
                    v182 = new Class[3];
                    v185 = env;
                    NativeSupport.raw(a1, v182, 0, Object.class);
                    v182[1] = Long.TYPE;
                    v182[2] = Long.TYPE;
                    v194 = MethodType.methodType();
                    v196 = new Object[3];
                    v196[0] = v555;
                    v196[1] = "\u00d4";
                    v196[2] = v194;
                    v554 = InternalUtil.invokeMethodHandle();
                    v554 = InternalUtil.spreadOf();
                    v202 = NewGlobalRef(v554);
                    v554 = sub_46EF4360ED20(a1, 53713, v202);
                }
                v59 = new Object[3];
                v59[0] = v57;
                v65 = Long.valueOf();
                v59[1] = v65;
                v66 = Long.valueOf();
                v59[2] = v66;
                v70 = InternalUtil.invokeSpread();
                v72 = v70.intValue();
                // goto LABEL_143;
                // goto LABEL_183;
                // goto LABEL_188;
                // label LABEL_183:
                v204 = NativeSupport.exceptionOccurred();
                // goto LABEL_184;
                // goto LABEL_237;
                v204 = NativeSupport.raw(a1);
            } else {
                v204 = NativeSupport.raw(a1);
            }
            // label LABEL_184:
            v207 = env;
            if (Pl.class == 0) {
                // goto LABEL_189;
            }
            if ((NativeSupport.raw(a1, v204, Pl.class)) == 0) {
                if ((v204 instanceof Pl) == 0) {
                    // goto LABEL_489;
                }
                // goto LABEL_267;
            }
            // goto LABEL_193;
        }
        // label LABEL_67:
        // goto LABEL_280;
    }

    // native EA: 0x46ef38748fa0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void a(Object[] arg0) {
            byte v7;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v41;
            long v42;
            long v46;
            byte v51;
            long v56;
            long v60;
            long v65;
            long v66;
            long v73;
            long v76;
            long v81;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v109;
            long v114;
            long v120;
            long v123;
            long v131;
            long v133;
            long v137;
            long v139;
            long v141;
            long v144;
            long v149;
            long v158;
            long v172;
            long v174;
            long v180;
            long v188;
            long v189;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        v7 = arg0[0] instanceof Integer;
        if (v7 == 0) {
            // label LABEL_14:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_69;
        }
        arg0[0].intValue();
        if (arg0.length <= 3) {
            // goto LABEL_10;
        }
        if ((arg0[3] instanceof Integer) == 0) {
            // goto LABEL_73;
        }
        if (arg0[3] == 0) {
            // goto LABEL_69;
        }
        arg0[3].intValue();
        if (arg0.length <= 4) {
            // goto LABEL_10;
        }
        if ((arg0[4] instanceof Integer) == 0) {
            // goto LABEL_73;
        }
        if (arg0[4] == 0) {
            // label LABEL_69:
            // goto LABEL_70;
        }
        arg0[4].intValue();
        if (((int)(NativeSupport.raw(53678, v188))) == 0) {
            v189 = Object.lookup();
            return;
            v73 = new Class[3];
            v76 = env;
            NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v81 = MethodType.methodType();
            v189 = v189.findStatic();
            return;
            v85 = new Class[2];
            v91 = GetStaticObjectField(Long.class);
            v85[0] = v91;
            v85[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v189;
            v96[1] = "l";
            v96[2] = v94;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 53678, v102);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(53679, v188))) == 0) {
            v104 = Object.lookup();
            return;
            v106 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v106, 0, MethodHandles.Lookup.class);
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v114 = MethodType.methodType();
            v104.findStatic();
            return;
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v104;
            v133[1] = "\u00d4";
            v133[2] = v131;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v137 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 53679, v137);
        }
        v36 = new Object[3];
        v36[0] = v33;
        v41 = Long.valueOf();
        v36[1] = v41;
        v42 = Long.valueOf();
        v36[2] = v42;
        v46 = InternalUtil.invokeSpread();
        if (arg0.length <= 1) {
            // label LABEL_10:
            // goto LABEL_70;
        }
        if ((arg0[1] instanceof CP) == 0) {
            // label LABEL_73:
            // label LABEL_74:
            // label LABEL_70:
            return;
        }
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        v51 = arg0[2] instanceof Boolean;
        if (v51 == 0) {
            // goto LABEL_74;
        }
        if (arg0[2] == 0) {
            // goto LABEL_69;
        }
        arg0[2].booleanValue();
        if (((int)(NativeSupport.raw(53680, v188))) == 0) {
            v139 = Object.lookup();
            return;
            v141 = new Class[3];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v149 = MethodType.methodType();
            v189 = v139.findStatic();
            v158 = new Class[5];
            v158[0] = Object.class;
            v158[1] = Object.class;
            v158[2] = Boolean.TYPE;
            v158[3] = Long.TYPE;
            v158[4] = Long.TYPE;
            v172 = MethodType.methodType();
            v174 = new Object[3];
            v174[0] = v139;
            v174[1] = "\u00d4";
            v174[2] = v172;
            v188 = InternalUtil.invokeMethodHandle();
            v188 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v188);
            v188 = sub_46EF4360ED20(a1, 53680, v180);
        }
        v56 = new Object[5];
        v56[0] = v46;
        v56[1] = arg0[1];
        v60 = Boolean.valueOf();
        v56[2] = v60;
        v65 = Long.valueOf();
        v56[3] = v65;
        v66 = Long.valueOf();
        v56[4] = v66;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3874af50  (([Ljava/lang/Object;)La/Priority;)
    // lift confidence: low
    private Priority f(Object[] arg0) {
            byte v12;
            long v19;
            long v24;
            long v25;
            long v29;
            int v31;
            long v33;
            long v38;
            long v39;
            long v46;
            long v49;
            long v54;
            long v61;
            long v67;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
            long v89;
            long v94;
            long v102;
            long v104;
            long v110;
            long v115;
            long v116;

        if (arg0 == 0) {
            // label LABEL_40:
            // goto LABEL_41;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_41;
        }
        if ((arg0[1] instanceof Priority) == 0) {
            // label LABEL_45:
            // label LABEL_41:
            return null;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_45;
        }
        if (arg0[0] == 0) {
            // goto LABEL_40;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(53681, v115))) == 0) {
            v116 = Object.lookup();
            return null;
            v46 = new Class[3];
            v49 = env;
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v46[1] = String.class;
            v46[2] = MethodType.class;
            v54 = MethodType.methodType();
            v116.findStatic();
            v61 = new Class[2];
            v67 = GetStaticObjectField(Long.class);
            v61[0] = v67;
            v61[1] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v116;
            v72[1] = "l";
            v72[2] = v70;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(a1, 53681, v78);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        v31 = v29.intValue();
        if (((int)(NativeSupport.raw(53683, v115))) == 0) {
            v80 = Object.lookup();
            return null;
            v82 = new Class[3];
            v82[0] = MethodHandles.Lookup.class;
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v89 = MethodType.methodType();
            return null;
            v116 = v80.findStatic();
            return null;
            v94 = new Class[2];
            v94[0] = Long.TYPE;
            v94[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v80;
            v104[1] = "\u00cb";
            v104[2] = v102;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(a1, 53683, v110);
        }
        v33 = new Object[2];
        v38 = Long.valueOf();
        v33[0] = v38;
        v39 = Long.valueOf();
        v33[1] = v39;
        InternalUtil.invokeSpread();
    }

    public static void i(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int k() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int J() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3874c2f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3874c300  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5961;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (ex.c == 0) {
            // goto LABEL_206;
        }
        v158 = ex.c.get(v9);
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
        if (ex.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= ex.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(ex.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(ex.b, v40, 2);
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
        if (ex.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = ex.e.get(v158);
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
            if (((int)(NativeSupport.raw(53684, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 53684, v119);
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
            if (((int)(NativeSupport.raw(53688, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 53688, v125);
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
                        if (((int)(NativeSupport.raw(53689, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x780065002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 53689, v155);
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
            if (ex.class == 0) {
                // goto LABEL_185;
            }
            if (ex.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (ex.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, ex.class, ex.e);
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
        if (ex.c == 0) {
            // goto LABEL_206;
        }
        v158 = ex.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3874e5e0  ((IJIIJ)I)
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

    // native EA: 0x46ef3874e6e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = ex.a(v73);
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

    // native EA: 0x46ef3874f2e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ex.class == 0) {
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
        if (((int)(NativeSupport.raw(53685, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 53685, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(53686, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 53686, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(53687, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 53687, v86);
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

    // native EA: 0x46ef38750550  ((JJ)I)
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
        if (ex.class == 0) {
            // goto LABEL_138;
        }
        if (ex.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ex.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= ex.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (ex.g[0] != 0) {
            // goto LABEL_7;
        }
        if (ex.class == 0) {
            // goto LABEL_138;
        }
        if (ex.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (ex.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= ex.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((ex.f[0] != 0) && ((ex.f[0] instanceof String) != 0)) {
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
                    v62 = ((-32) + ((v5 >> 35) & 0x7F)) + ((((-32) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = ex.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (ex.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = ex.f[0].toCharArray();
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
                        if (ex.class == 0) {
                            break;
                        }
                        if (ex.g == 0) {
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
                        if (ex.g == 0) {
                            // goto LABEL_135;
                        }
                        ex.g[(int)v6] = v50;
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

    // native EA: 0x46ef38751410  (()V)
    // lift confidence: low
    private static void a() {
            long v38;
            long v40;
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
            long v76;
            long v78;
            long v80;
            long v82;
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
            long v120;
            long v122;
            long v124;
            long v126;
            long v128;
            long v130;
            long v132;
            long v134;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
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
            long v170;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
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
            Object[] v308 = new Object[2];
            Object[] v310 = new Object[3];
            Object[] v312 = new Object[4];
            Object[] v314 = new Object[4];
            Object[] v316 = new Object[5];
            Object[] v319 = new Object[5];
            Object[] v321 = new Object[5];
            Object[] v323 = new Object[8];
            Object[] v326 = new Object[8];
            Object[] v329 = new Object[8];
            Object[] v332 = new Object[8];
            Object[] v335 = new Object[8];
            Object[] v338 = new Object[8];
            Object[] v341 = new Object[4];
            Object[] v342 = new Object[7];
            Object[] v344 = new Object[8];
            Object[] v346 = new Object[8];
            Object[] v348 = new Object[8];
            Object[] v350 = new Object[6];
            Object[] v351 = new Object[6];
            Object[] v352 = new Object[6];
            Object[] v353 = new Object[6];
            Object[] v354 = new Object[6];
            Object[] v355 = new Object[11];
            Object[] v357 = new Object[8];
            Object[] v358 = new Object[11];
            Object[] v360 = new Object[11];
            Object[] v362 = new Object[12];
            Object[] v363 = new Object[12];
            Object[] v364 = new Object[21];

        if (((int)(NativeSupport.raw(53690, v247))) != 0) {
            if (ex.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x4700260070007D);
            v247 = v38.intern();
            v40 = NewGlobalRef(v247);
            v247 = sub_46EF4360ED20(env, 53690, v40);
            if (ex.f != 0) {
                // label LABEL_7:
                ex.f[0] = v247;
                ex.f[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(53691, v246))) != 0) {
                    if (ex.g != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(stack);
                    v246 = v42.intern();
                    v44 = NewGlobalRef(v246);
                    v246 = sub_46EF4360ED20(env, 53691, v44);
                    if (ex.g != 0) {
                        // label LABEL_17:
                        ex.g[1] = v246;
                        if (((int)(NativeSupport.raw(53692, v245))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&0x3F00160016006E);
                            v245 = v45.intern();
                            v47 = NewGlobalRef(v245);
                            v245 = sub_46EF4360ED20(env, 53692, v47);
                        }
                        ex.f[2] = v245;
                        if (((int)(NativeSupport.raw(53693, v244))) != 0) {
                        } else {
                            __rdtsc();
                            v48 = NativeSupport.newString(&7340076);
                            v244 = v48.intern();
                            v50 = NewGlobalRef(v244);
                            v244 = sub_46EF4360ED20(env, 53693, v50);
                        }
                        ex.f[3] = v244;
                        ex.f[4] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(53694, v243))) != 0) {
                            if (ex.g != 0) {
                                // label LABEL_33:
                                ex.g[4] = v243;
                                if (((int)(NativeSupport.raw(53695, v242))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x66001800670060);
                                    v242 = v54.intern();
                                    v56 = NewGlobalRef(v242);
                                    v242 = sub_46EF4360ED20(env, 53695, v56);
                                }
                                ex.f[5] = v242;
                                ex.f[6] = Void.TYPE;
                                if (((int)(NativeSupport.raw(53697, v241))) != 0) {
                                    if (ex.g != 0) {
                                        // goto LABEL_46;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v241 = v57.intern();
                                    v59 = NewGlobalRef(v241);
                                    v241 = sub_46EF4360ED20(env, 53697, v59);
                                    if (ex.g != 0) {
                                        // label LABEL_46:
                                        ex.g[6] = v241;
                                        if (((int)(NativeSupport.raw(53698, v240))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v60 = NativeSupport.newString(&0x4F0035006B0053);
                                            v240 = v60.intern();
                                            v62 = NewGlobalRef(v240);
                                            v240 = sub_46EF4360ED20(env, 53698, v62);
                                        }
                                        ex.f[7] = v240;
                                        if (((int)(NativeSupport.raw(53699, v239))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v63 = NativeSupport.newString(&0x15004A0055006B);
                                            v239 = v63.intern();
                                            v65 = NewGlobalRef(v239);
                                            v239 = sub_46EF4360ED20(env, 53699, v65);
                                        }
                                        ex.f[8] = v239;
                                        if (((int)(NativeSupport.raw(53700, v238))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x22005A006D006D);
                                            v238 = v66.intern();
                                            v68 = NewGlobalRef(v238);
                                            v238 = sub_46EF4360ED20(env, 53700, v68);
                                        }
                                        ex.f[9] = v238;
                                        if (((int)(NativeSupport.raw(53701, v237))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x21004E006F0030);
                                            v237 = v69.intern();
                                            v71 = NewGlobalRef(v237);
                                            v237 = sub_46EF4360ED20(env, 53701, v71);
                                        }
                                        ex.f[10] = v237;
                                        if (((int)(NativeSupport.raw(53702, v236))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&6750242);
                                            v236 = v72.intern();
                                            v74 = NewGlobalRef(v236);
                                            v236 = sub_46EF4360ED20(env, 53702, v74);
                                        }
                                        ex.f[11] = v236;
                                        if (((int)(NativeSupport.raw(53703, v235))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x6D004F00020072);
                                            v235 = v76.intern();
                                            v78 = NewGlobalRef(v235);
                                            v235 = sub_46EF4360ED20(env, 53703, v78);
                                        }
                                        ex.f[12] = v235;
                                        if (((int)(NativeSupport.raw(53704, v234))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(stack);
                                            v234 = v80.intern();
                                            v82 = NewGlobalRef(v234);
                                            v234 = sub_46EF4360ED20(env, 53704, v82);
                                        }
                                        ex.f[13] = v234;
                                        if (((int)(NativeSupport.raw(53706, v233))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            v233 = v84.intern();
                                            v86 = NewGlobalRef(v233);
                                            v233 = sub_46EF4360ED20(env, 53706, v86);
                                        }
                                        ex.f[14] = v233;
                                        if (((int)(NativeSupport.raw(53707, v232))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x3F000200360034);
                                            v232 = v88.intern();
                                            v90 = NewGlobalRef(v232);
                                            v232 = sub_46EF4360ED20(env, 53707, v90);
                                        }
                                        ex.f[15] = v232;
                                        if (((int)(NativeSupport.raw(53708, v231))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x130047005F0044);
                                            v231 = v92.intern();
                                            v94 = NewGlobalRef(v231);
                                            v231 = sub_46EF4360ED20(env, 53708, v94);
                                        }
                                        ex.f[16] = v231;
                                        if (((int)(NativeSupport.raw(53709, v230))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x750035004A005C);
                                            v230 = v96.intern();
                                            v98 = NewGlobalRef(v230);
                                            v230 = sub_46EF4360ED20(env, 53709, v98);
                                        }
                                        ex.f[17] = v230;
                                        if (((int)(NativeSupport.raw(53710, v229))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&262225);
                                            v229 = v100.intern();
                                            v102 = NewGlobalRef(v229);
                                            v229 = sub_46EF4360ED20(env, 53710, v102);
                                        }
                                        ex.f[18] = v229;
                                        if (((int)(NativeSupport.raw(53711, v228))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v104 = NativeSupport.newString(stack);
                                            v228 = v104.intern();
                                            v106 = NewGlobalRef(v228);
                                            v228 = sub_46EF4360ED20(env, 53711, v106);
                                        }
                                        ex.f[19] = v228;
                                        if (((int)(NativeSupport.raw(53714, v227))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v108 = NativeSupport.newString(stack);
                                            v227 = v108.intern();
                                            v110 = NewGlobalRef(v227);
                                            v227 = sub_46EF4360ED20(env, 53714, v110);
                                        }
                                        ex.f[20] = v227;
                                        if (((int)(NativeSupport.raw(53715, v226))) != 0) {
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
                                            v112 = NativeSupport.newString(stack);
                                            v226 = v112.intern();
                                            v114 = NewGlobalRef(v226);
                                            v226 = sub_46EF4360ED20(env, 53715, v114);
                                        }
                                        ex.f[21] = v226;
                                        if (((int)(NativeSupport.raw(53717, v225))) != 0) {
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
                                            v116 = NativeSupport.newString(stack);
                                            v225 = v116.intern();
                                            v118 = NewGlobalRef(v225);
                                            v225 = sub_46EF4360ED20(env, 53717, v118);
                                        }
                                        ex.f[22] = v225;
                                        if (((int)(NativeSupport.raw(53718, v224))) != 0) {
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
                                            v120 = NativeSupport.newString(stack);
                                            v224 = v120.intern();
                                            v122 = NewGlobalRef(v224);
                                            v224 = sub_46EF4360ED20(env, 53718, v122);
                                        }
                                        ex.f[23] = v224;
                                        if (((int)(NativeSupport.raw(53721, v223))) != 0) {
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
                                            v124 = NativeSupport.newString(stack);
                                            v223 = v124.intern();
                                            v126 = NewGlobalRef(v223);
                                            v223 = sub_46EF4360ED20(env, 53721, v126);
                                        }
                                        ex.f[24] = v223;
                                        if (((int)(NativeSupport.raw(53722, v222))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v128 = NativeSupport.newString(stack);
                                            v222 = v128.intern();
                                            v130 = NewGlobalRef(v222);
                                            v222 = sub_46EF4360ED20(env, 53722, v130);
                                        }
                                        ex.f[25] = v222;
                                        if (((int)(NativeSupport.raw(53723, v221))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v132 = NativeSupport.newString(stack);
                                            v221 = v132.intern();
                                            v134 = NewGlobalRef(v221);
                                            v221 = sub_46EF4360ED20(env, 53723, v134);
                                        }
                                        ex.f[26] = v221;
                                        if (((int)(NativeSupport.raw(53724, v220))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v136 = NativeSupport.newString(stack);
                                            v220 = v136.intern();
                                            v138 = NewGlobalRef(v220);
                                            v220 = sub_46EF4360ED20(env, 53724, v138);
                                        }
                                        ex.f[27] = v220;
                                        if (((int)(NativeSupport.raw(53725, v219))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v140 = NativeSupport.newString(stack);
                                            v219 = v140.intern();
                                            v142 = NewGlobalRef(v219);
                                            v219 = sub_46EF4360ED20(env, 53725, v142);
                                        }
                                        ex.f[28] = v219;
                                        if (((int)(NativeSupport.raw(53726, v218))) != 0) {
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
                                            v144 = NativeSupport.newString(stack);
                                            v218 = v144.intern();
                                            v146 = NewGlobalRef(v218);
                                            v218 = sub_46EF4360ED20(env, 53726, v146);
                                        }
                                        ex.f[29] = v218;
                                        if (((int)(NativeSupport.raw(53727, v217))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v148 = NativeSupport.newString(stack);
                                            v217 = v148.intern();
                                            v150 = NewGlobalRef(v217);
                                            v217 = sub_46EF4360ED20(env, 53727, v150);
                                        }
                                        ex.f[30] = v217;
                                        if (((int)(NativeSupport.raw(53729, v216))) != 0) {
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
                                            v152 = NativeSupport.newString(stack);
                                            v216 = v152.intern();
                                            v154 = NewGlobalRef(v216);
                                            v216 = sub_46EF4360ED20(env, 53729, v154);
                                        }
                                        ex.f[31] = v216;
                                        if (((int)(NativeSupport.raw(53731, v215))) != 0) {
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
                                            v156 = NativeSupport.newString(stack);
                                            v215 = v156.intern();
                                            v158 = NewGlobalRef(v215);
                                            v215 = sub_46EF4360ED20(env, 53731, v158);
                                        }
                                        ex.f[32] = v215;
                                        if (((int)(NativeSupport.raw(53732, v214))) != 0) {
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
                                            v160 = NativeSupport.newString(stack);
                                            v214 = v160.intern();
                                            v162 = NewGlobalRef(v214);
                                            v214 = sub_46EF4360ED20(env, 53732, v162);
                                        }
                                        ex.f[33] = v214;
                                        if (((int)(NativeSupport.raw(53733, v213))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v164 = NativeSupport.newString(stack);
                                            v213 = v164.intern();
                                            v166 = NewGlobalRef(v213);
                                            v213 = sub_46EF4360ED20(env, 53733, v166);
                                        }
                                        ex.f[34] = v213;
                                        if (((int)(NativeSupport.raw(53734, v212))) != 0) {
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
                                            v168 = NativeSupport.newString(stack);
                                            v212 = v168.intern();
                                            v170 = NewGlobalRef(v212);
                                            v212 = sub_46EF4360ED20(env, 53734, v170);
                                        }
                                        ex.f[35] = v212;
                                        if (((int)(NativeSupport.raw(53736, v211))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v172 = NativeSupport.newString(stack);
                                            v211 = v172.intern();
                                            v174 = NewGlobalRef(v211);
                                            v211 = sub_46EF4360ED20(env, 53736, v174);
                                        }
                                        ex.f[36] = v211;
                                        if (((int)(NativeSupport.raw(53738, v210))) != 0) {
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
                                            v176 = NativeSupport.newString(stack);
                                            v210 = v176.intern();
                                            v178 = NewGlobalRef(v210);
                                            v210 = sub_46EF4360ED20(env, 53738, v178);
                                        }
                                        ex.f[37] = v210;
                                        if (((int)(NativeSupport.raw(53739, v209))) != 0) {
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
                                            v180 = NativeSupport.newString(stack);
                                            v209 = v180.intern();
                                            v182 = NewGlobalRef(v209);
                                            v209 = sub_46EF4360ED20(env, 53739, v182);
                                        }
                                        ex.f[38] = v209;
                                        if (((int)(NativeSupport.raw(53740, v208))) != 0) {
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
                                            v184 = NativeSupport.newString(stack);
                                            v208 = v184.intern();
                                            v186 = NewGlobalRef(v208);
                                            v208 = sub_46EF4360ED20(env, 53740, v186);
                                        }
                                        ex.f[39] = v208;
                                        if (((int)(NativeSupport.raw(53741, v207))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v188 = NativeSupport.newString(stack);
                                            v207 = v188.intern();
                                            v190 = NewGlobalRef(v207);
                                            v207 = sub_46EF4360ED20(env, 53741, v190);
                                        }
                                        ex.f[40] = v207;
                                        if (((int)(NativeSupport.raw(53742, v206))) != 0) {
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
                                            v192 = NativeSupport.newString(stack);
                                            v206 = v192.intern();
                                            v194 = NewGlobalRef(v206);
                                            v206 = sub_46EF4360ED20(env, 53742, v194);
                                        }
                                        ex.f[41] = v206;
                                        if (((int)(NativeSupport.raw(53743, v205))) != 0) {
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
                                            v196 = NativeSupport.newString(stack);
                                            v205 = v196.intern();
                                            v198 = NewGlobalRef(v205);
                                            v205 = sub_46EF4360ED20(env, 53743, v198);
                                        }
                                        ex.f[42] = v205;
                                        if (((int)(NativeSupport.raw(53744, v204))) != 0) {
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
                                            v200 = NativeSupport.newString(stack);
                                            v204 = v200.intern();
                                            v202 = NewGlobalRef(v204);
                                            v204 = sub_46EF4360ED20(env, 53744, v202);
                                        }
                                        ex.f[43] = v204;
                                        return;
                                    }
                                }
                                // label LABEL_96:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v243 = v51.intern();
                            v53 = NewGlobalRef(v243);
                            v243 = sub_46EF4360ED20(env, 53694, v53);
                            if (ex.g != 0) {
                                // goto LABEL_33;
                            }
                        }
                        // goto LABEL_96;
                    }
                }
                // goto LABEL_96;
            }
        }
        // goto LABEL_96;
    }

    // native EA: 0x46ef38756110  ((JJ)Ljava/lang/Class;)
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

        v53 = ex.a(arg0);
        v54 = v53;
        if (ex.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= ex.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((ex.f[0] == 0) || (v15 = ex.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((ex.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (ex.class == 0) {
            // goto LABEL_41;
        }
        if (ex.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (ex.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, ex.class, ex.g);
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
        if (ex.class == 0) {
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
        if (ex.class == 0) {
            // goto LABEL_41;
        }
        if (ex.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, ex.class, ex.f);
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

    // native EA: 0x46ef387568f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef38756d70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (ex.class == 0) {
            // goto LABEL_4;
        }
        if (ex.a == 0) {
            // goto LABEL_4;
        }
        v30 = ex.a(arg0);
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
                if (ex.class == 0) {
                    // goto LABEL_4;
                }
                if (ex.b == 0) {
                    // goto LABEL_4;
                }
                v30 = ex.b(v30);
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

    private static Field c(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef38757150  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef387578d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (ex.class == 0) {
            // goto LABEL_4;
        }
        if (ex.a == 0) {
            // goto LABEL_4;
        }
        v37 = ex.a(arg0);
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
                if (ex.class == 0) {
                    // goto LABEL_4;
                }
                if (ex.b == 0) {
                    // goto LABEL_4;
                }
                v37 = ex.b(v37);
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

    // native EA: 0x46ef38757d30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (ex.class == 0) {
            // goto LABEL_4;
        }
        if (ex.a == 0) {
            // goto LABEL_4;
        }
        v315 = ex.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ex.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (ex.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= ex.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((ex.f[0] == 0) || (v16 = ex.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = ex.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (ex.f[0] != 0) {
                v315 = ex.f[0].getKey();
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
        if (ex.class == 0) {
            // goto LABEL_4;
        }
        if (ex.b == 0) {
            // goto LABEL_4;
        }
        v315 = ex.b(v315);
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
                if (ex.class == 0) {
                    // goto LABEL_4;
                }
                if (ex.b == 0) {
                    // goto LABEL_4;
                }
                v315 = ex.b(v315);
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
        if (ex.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (ex.a == 0) {
                // goto LABEL_4;
            }
            v315 = ex.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(53728, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 53728, v105);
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
                v315 = ex.b(&0x34C0C4B1603B6);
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
                            if (ex.class == 0) {
                                // goto LABEL_4;
                            }
                            if (ex.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = ex.b(v315);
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
                        if (ex.f == 0) {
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
                        if (ex.f == 0) {
                            // goto LABEL_289;
                        }
                        ex.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(53730, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 53730, v172);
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
                        if (((int)(NativeSupport.raw(53735, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 53735, v197);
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
                        if (ex.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ex.f[0].getName();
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
                        if (ex.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = ex.f[0].getName();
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
                                if (((int)(NativeSupport.raw(53737, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 53737, v223);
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
                        if (ex.class == 0) {
                            // goto LABEL_4;
                        }
                        if (ex.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = ex.b(&0x34C0C4B1603B6);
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
            if (ex.class == 0) {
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

    // native EA: 0x46ef3875b250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 203)) > 0x20) || (, !(_bittest64(&0x100040001, (int)(v139 + 53))))) {
            if (((int)v139) != 77) {
                if (ex.class == 0) {
                    // goto LABEL_19;
                }
                if (ex.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (ex.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, ex.class, ex.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (ex.f == 0) {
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
                v139 = NativeSupport.raw(a1, ex.class, ex.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (ex.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, ex.class, ex.a, arg4);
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
                                    if (v139 == 108) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 212) {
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
        if (ex.class == 0) {
            // goto LABEL_19;
        }
        if (ex.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, ex.class, ex.c, arg4);
        v20 = env;
        if (ex.f == 0) {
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
        v139 = NativeSupport.raw(a1, ex.class, ex.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (ex.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, ex.class, ex.a, arg4);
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
                            case 221:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 203:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 77:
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
        if (((int)(NativeSupport.raw(53748, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 53748, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(53749, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 53749, v111);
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
        if (((int)(NativeSupport.raw(53750, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 53750, v114);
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

    // native EA: 0x46ef3875d060  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = ex.a(arg0);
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

    // native EA: 0x46ef3875d6e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (ex.class == 0) {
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
        if (ex.class == 0) {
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
        if (((int)(NativeSupport.raw(53745, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 53745, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(53746, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 53746, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(53747, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 53747, v79);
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
            super.<init>(v86, ex.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3875e890  (()V)
    // lift confidence: low
    private static void _78a128a9a68921d577b8e7d4c8c3569c() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v58;
            int v59;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v90;
            long v93;
            long v95;
            long v101;
            long v102;
            long v104;
            long v105;
            long v107;
            int v109;
            long v112;
            int v113;
            long v120;
            long v125;
            long v127;
            long v128;
            long v130;
            int v132;
            long v134;
            long v135;
            long v137;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            int v161;
            int v163;
            long v165;
            int v166;
            long v168;
            int v169;
            long v171;
            int v172;
            long v174;
            int v175;
            int v177;
            int v181;
            long v182;
            int v183;
            long v184;
            int v185;
            long v186;
            int v187;
            long v188;
            int v189;
            long v190;
            int v191;
            long v192;
            int v193;
            long v194;
            int v195;
            long v196;
            int v203;
            int v205;
            int v207;
            long v216;
            long v222;
            long v224;
            long v231;
            long v240;
            long v247;
            long v249;
            long v255;
            long v257;
            long v261;
            long v265;
            long v269;
            long v278;
            long v279;
            long v280;
            long v281;
            long v295;
            long v297;
            long v300;
            long v301;
            long v302;
            long v303;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[4];
            Object[] v331 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v278 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v278 == 0) {
            // goto LABEL_271;
        }
        v278 = v278.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Rh == 0) {
            // goto LABEL_4;
        }
        v278 = odd.Rh(v278);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ex.class == 0) {
            // goto LABEL_4;
        }
        if (ex.a == 0) {
            // goto LABEL_4;
        }
        ex.a = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = ex.a ^ 0x748336DCEBF6;
        v278 = (int)(((ex.a ^ 0x748336DCEBF6) >> 32) >>> 32);
        v278 = 44;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v278 = new Object[(int)v278];
        if (v278 == 0) {
            // goto LABEL_4;
        }
        if (ex.f == 0) {
            // goto LABEL_4;
        }
        ex.f = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v278 = 44;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v278 = new String[(int)v278];
        if (v278 == 0) {
            // goto LABEL_4;
        }
        if (ex.g == 0) {
            // goto LABEL_4;
        }
        ex.g = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ex.a == 0) {
            // goto LABEL_4;
        }
        ex.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v278 = 59;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v280.m256i_i64[0] = v25;
        v280.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v280.m256i_i64[0] == 0) {
            // goto LABEL_271;
        }
        super.<init>(v280.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ex.class == 0) {
            // goto LABEL_4;
        }
        if (ex.e == 0) {
            // goto LABEL_4;
        }
        ex.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v280.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(53870, v295))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v63 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v65 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v65[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v65[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v63.findStatic();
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
            v80 = new Class[3];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v90 = GetStaticObjectField(Long.class);
            v80[1] = v90;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v95 = new Object[3];
            v95[0] = v63;
            v95[1] = "l";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v295 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v295 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v295);
            v295 = sub_46EF4360ED20(a1, 53870, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(53871, v303))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v102 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v303 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v303);
            v45 = sub_46EF4360ED20(a1, 53871, v104);
        }
        v278 = Cipher.getInstance(v45);
        v279 = (int)(((int)(v278 >>> 32)) >>> 32);
        v279 = 2;
        if (((int)(NativeSupport.raw(53872, v302))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v302 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v302);
            v50 = sub_46EF4360ED20(a1, 53872, v107);
        }
        v280.m256i_i64[0] = v50;
        v280.m256i_i64[0] = SecretKeyFactory.getInstance(v280);
        v280.m256i_i32[2] = 8;
        v54 = new byte[8];
        v280.m256i_i64[1] = v54;
        if (v54 != 0) {
            v280.m256i_i64[2] = v54;
            v280.m256i_i32[6] = 0;
            v281 = (int)(SHIBYTE(ex.a));
            if ((v280.m256i_i32[6] >= v54.length) || (v280.m256i_i32[6] < 0)) {
                // label LABEL_215:
                // goto LABEL_272;
            }
            NativeSupport.setByteArrayRegion(v54, v280.m256i_u32[6], 1, v281);
            while (1) {
                v280.m256i_i64[2] = v280.m256i_i64[1];
                v280.m256i_i32[6] = 1;
                v112 = ((long)(v14 << 8)) >> 56;
                v281 = (int)(((int)(v112 >>> 32)) >>> 32);
                v281 = (byte)v112;
                if (v280.m256i_i64[1] == 0) {
                    break;
                }
                v113 = v280.m256i_i64[1].length;
                if ((v280.m256i_i32[6] >= v113) || (v280.m256i_i32[6] < 0)) {
                    // goto LABEL_215;
                }
                NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                if (0 < 0xFF) {
                    v109 = 0 + 1;
                } else {
                    v326 = *v280.m256i_i8;
                    *v280.m256i_i8 = v326;
                }
                v280.m256i_i32[4] = ++v59;
                v280.m256i_i32[6] = 8;
                v58 = 8 + 8;
                if (8 == 56) {
                    v280.m256i_i64[2] = new DESKeySpec();
                    if (v280.m256i_i64[2] != 0) {
                        *(v280.m256i_u64[2]) = *(v280.m256i_u64[1]);
                        v280.m256i_i64[1] = v280.m256i_i64[3];
                        v280.m256i_i64[2] = v280.m256i_i64[3];
                        v280.m256i_i64[3] = v280.m256i_i64[2];
                        if (v280.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v280.m256i_u64[3]);
                        if (v280.m256i_i64[0] == 0) {
                            break;
                        }
                        v280.m256i_i64[0] = v280.m256i_i64[0].generateSecret(v280.m256i_u64[1]);
                        v120 = new IvParameterSpec();
                        v280.m256i_i64[1] = v120;
                        if (v120 != 0) {
                            v280.m256i_i64[2] = v120;
                            v280.m256i_i32[6] = 8;
                            v280.m256i_i64[3] = new byte[8];
                            if (v280.m256i_i64[3] != 0) {
                                if (v280.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v280.m256i_u64[3]);
                                if (v278 == 0) {
                                    break;
                                }
                                v278.init(v279);
                                v278 = 3;
                                v125 = new long[3];
                                if (v125 != 0) {
                                    v278 = 0;
                                    if (((int)(NativeSupport.raw(53873, v301))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v301 = v128.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v130 = NewGlobalRef(v301);
                                        v127 = sub_46EF4360ED20(a1, 53873, v130);
                                    }
                                    v278 = sub_46EF4360F510(a1, v127);
                                    v279 = 0;
                                    v280.m256i_i32[0] = 8;
                                    while (1) {
                                        v297 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v127 == 0) {
                                            // goto LABEL_271;
                                        }
                                        v278 = v127.substring(v279);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(53874, v300))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v300 = v135.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v137 = NewGlobalRef(v300);
                                            v134 = sub_46EF4360ED20(a1, 53874, v137);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v278 == 0) {
                                            // goto LABEL_271;
                                        }
                                        v278 = v278.getBytes(v134);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v279 = v297;
                                        v280.m256i_i64[0] = v278;
                                        v280.m256i_i32[2] = 0;
                                        if (v278 == 0) {
                                            // goto LABEL_271;
                                        }
                                        if (v280.m256i_i32[2] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[2] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[0] = *(v141 + v280.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v278, v141, 2);
                                        v280.m256i_i64[0] = ((long)v280.m256i_u32[0]) << 56;
                                        v280.m256i_i64[1] = v278;
                                        v280.m256i_i32[4] = 1;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v143 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v143, 2);
                                        v280.m256i_i64[2] = 2;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 48;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v145 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v145, 2);
                                        v280.m256i_i64[2] = 3;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 40;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v147 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v147 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v147, 2);
                                        v280.m256i_i64[2] = 4;
                                        v280.m256i_i64[0] = ((long)v280.m256i_u8[8]) << 32;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v149 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v149 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v149, 2);
                                        v280.m256i_i64[2] = 5;
                                        v280.m256i_i64[0] = (int)(v280.m256i_i32[2] << 24);
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v151 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v151 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v151, 2);
                                        v280.m256i_i64[2] = 6;
                                        v280.m256i_i64[0] = v280.m256i_u8[8] << 16;
                                        v280.m256i_i64[1] = v278;
                                        if (v280.m256i_i32[4] >= v278.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v153 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v153 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v153, 2);
                                        v280.m256i_i64[2] = 7;
                                        v280.m256i_i64[0] = (int)(v280.m256i_i16[4] << 8);
                                        v280.m256i_i64[1] = v278;
                                        if ((v280.m256i_i32[4] >= v278.length) || (v280.m256i_i32[4] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        v155 = GetPrimitiveArrayCritical(v278, 0);
                                        v280.m256i_i32[2] = *(v155 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v278, v155, 2);
                                        v280.m256i_i64[0] = v280.m256i_u8[8];
                                        v280.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v280.m256i_u64[1]) = *v280.m256i_i8;
                                        v280.m256i_i64[0] = v280.m256i_i64[2];
                                        v280.m256i_i32[2] = 8;
                                        v157 = new byte[8];
                                        v280.m256i_i64[1] = v157;
                                        if (v157 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v280.m256i_i64[2] = v157;
                                        v280.m256i_i32[6] = 0;
                                        v281 = (int)(SHIBYTE(v280.m256i_u64[1]));
                                        if (v280.m256i_i32[6] >= v157.length) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v157, v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 1;
                                        v281 = (int)(SBYTE6(v280.m256i_u64[1]));
                                        v161 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v161) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 2;
                                        v281 = (int)(SBYTE5(v280.m256i_u64[1]));
                                        v163 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v163) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 3;
                                        v165 = (int)(v280.m256i_u64[1] >>> 32);
                                        v165 = SBYTE4(v280.m256i_u64[1]);
                                        v166 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v166) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v165);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 4;
                                        v168 = v280.m256i_u64[1] >> 24;
                                        v168 = SBYTE3(v280.m256i_u64[1]);
                                        v169 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v169) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v168);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 5;
                                        v171 = v280.m256i_u64[1] >> 16;
                                        v171 = SBYTE2(v280.m256i_u64[1]);
                                        v172 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v172) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v171);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 6;
                                        v174 = v280.m256i_u64[1] >> 8;
                                        v174 = SBYTE1(v280.m256i_u64[1]);
                                        v175 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v175) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v174);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 7;
                                        v281 = (int)(((int)(v280.m256i_u64[1] >>> 32)) >>> 32);
                                        v281 = (byte)v280.m256i_u64[1];
                                        v177 = v280.m256i_i64[1].length;
                                        if ((v280.m256i_i32[6] >= v177) || (v280.m256i_i32[6] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        NativeSupport.setByteArrayRegion(v280.m256i_i64[1], v280.m256i_u32[6], 1, v281);
                                        v280.m256i_i64[1] = v278;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v280.m256i_i64[1] == 0) {
                                            // goto LABEL_271;
                                        }
                                        v280.m256i_i64[1] = v280.m256i_i64[1].doFinal(v280.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v280.m256i_i32[4] = 0;
                                        if (v280.m256i_i64[1] == 0) {
                                            // goto LABEL_271;
                                        }
                                        v181 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[4] >= v181) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[4] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v182 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[2] = *(v182 + v280.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v182, 2);
                                        v280.m256i_i64[1] = ((long)v280.m256i_u32[2]) << 56;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v280.m256i_i32[6] = 1;
                                        v183 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v183) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v184 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v184 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v184, 2);
                                        v280.m256i_i64[3] = 2;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 48;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v185 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v185) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v186 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v186 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v186, 2);
                                        v280.m256i_i64[3] = 3;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 40;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v187 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v187) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v188 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v188 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v188, 2);
                                        v280.m256i_i64[3] = 4;
                                        v280.m256i_i64[1] = ((long)v280.m256i_u8[16]) << 32;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v189 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v189) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v190 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v190 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v190, 2);
                                        v280.m256i_i64[3] = 5;
                                        v280.m256i_i64[1] = (int)(v280.m256i_i32[4] << 24);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v191 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v191) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v192 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v192 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v192, 2);
                                        v280.m256i_i64[3] = 6;
                                        v280.m256i_i64[1] = v280.m256i_u8[16] << 16;
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v193 = v280.m256i_i64[1].length;
                                        if (v280.m256i_i32[6] >= v193) {
                                            // goto LABEL_215;
                                        }
                                        if (v280.m256i_i32[6] < 0) {
                                            // goto LABEL_215;
                                        }
                                        v194 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v194 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v194, 2);
                                        v280.m256i_i64[3] = 7;
                                        v280.m256i_i64[1] = (int)(v280.m256i_i16[8] << 8);
                                        v280.m256i_i64[2] = v280.m256i_i64[1];
                                        v195 = v280.m256i_i64[1].length;
                                        if ((v280.m256i_i32[6] >= v195) || (v280.m256i_i32[6] < 0)) {
                                            // goto LABEL_215;
                                        }
                                        v196 = GetPrimitiveArrayCritical(v280.m256i_i64[1], 0);
                                        v280.m256i_i32[4] = *(v196 + v280.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v280.m256i_i64[1], v196, 2);
                                        v280.m256i_i64[3] = 255;
                                        v280.m256i_i64[1] = v280.m256i_u8[16];
                                        *(v280.m256i_u64[1]) = *v280.m256i_i8;
                                        v280.m256i_i64[0] = v280.m256i_i64[2];
                                        if ((0 + 1) < 0x100) {
                                            v203 = 0 + 1;
        }
                                        if (v125 == 0) {
                                            // goto LABEL_271;
                                        }
                                        if ((((int)v279) >= v125.length) || (((int)v279) < 0)) {
                                            // goto LABEL_215;
                                        }
                                        SetLongArrayRegion(v125, (int)v279, 1, v280.m256i_i64[0]);
                                        v278 = 8;
                                        v279 = v278;
                                        if (8 >= v278) {
                                            ex.b = v125;
                                            v216 = new ConcurrentHashMap();
                                            if (v216 != 0) {
                                                if (v216 == 0) {
                                                    // goto LABEL_271;
                                                }
                                                super.<init>();
                                                ex.c = v216;
                                                v278 = 14898;
                                                v280.m256i_i64[0] = 0x2B971D9EAB172142;
                                                v279 = ex.a ^ 0x2B97691D9DCBCAB4;
                                                if (((int)(NativeSupport.raw(53875, v295))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    // goto LABEL_4;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v224[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v231 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222.findStatic();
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
                                                    v240 = new Class[2];
                                                    v240[0] = Integer.TYPE;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v240[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v247 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v249 = new Object[3];
                                                    v249[0] = v222;
                                                    v249[1] = "c";
                                                    v249[2] = v247;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v295 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v295 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v255 = NewGlobalRef(v295);
                                                    v295 = sub_46EF4360ED20(a1, 53875, v255);
                                                }
                                                v257 = new Object[2];
                                                v261 = Integer.valueOf();
                                                v257[0] = v261;
                                                v265 = Long.valueOf();
                                                v257[1] = v265;
                                                v269 = InternalUtil.invokeSpread();
                                                v278 = v269.intValue();
                                                ex.d = (int)v278;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v205 = 0 + 1;
                                        }
                                        v279 = 8;
                                        v207 = 8 + 8;
                                        v280.m256i_i32[0] = 8 + 8;
                                        v132 = v297 + 1;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_271:
            // label LABEL_272:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
