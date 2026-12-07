package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/nB
public class nB {

    static int v; // I
    static int o; // I
    static int C; // I
    static int g; // I
    private int L; // I
    private x5 w; // La/x5;
    private boolean r; // Z
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public nB(int arg0, x5 arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d15acd0  (([Ljava/lang/Object;)I)
    // lift confidence: high
     int e(Object[] arg0) {
            return self.;
    }

    // native EA: 0x46ef3d15add0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: medium
     String i(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(28530, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00e1";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 28530, v66);
        }
        v18 = new Object[3];
        v18[0] = self.w;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d15b9c0  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: medium
     String u(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v34;
            long v36;
            long v42;
            long v47;
            long v50;
            long v58;
            long v60;
            long v66;
            long v70;

        if (arg0 == 0) {
            // label LABEL_25:
            // goto LABEL_28;
        }
        if (arg0.length <= 0) {
            // goto LABEL_28;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_28:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_25;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(28531, v70))) == 0) {
            v34 = Object.lookup();
            return null;
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v42 = MethodType.methodType();
            return null;
            v34.findStatic();
            return null;
            v47 = new Class[3];
            v50 = env;
            NativeSupport.raw(a1, v47, 0, Object.class);
            v47[1] = Long.TYPE;
            v47[2] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v34;
            v60[1] = "\u00e1";
            v60[2] = v58;
            v70 = InternalUtil.invokeMethodHandle();
            v70 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(a1, 28531, v66);
        }
        v18 = new Object[3];
        v18[0] = self.w;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3d15c520  (([Ljava/lang/Object;)Z)
    // lift confidence: high
     boolean Y(Object[] arg0) {
        if ((self.w != 0) && (eV.class != 0)) {
            self.w instanceof eV;
        }
            return self.w instanceof eV;
    }

     boolean t(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef3d15c660  (()I)
    // lift confidence: medium
     int w() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v39;
            long v42;
            long v50;
            long v52;
            long v58;
            long v63;

        if (((int)(NativeSupport.raw(28541, v63))) == 0) {
            v25 = Object.lookup();
            return 0;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return 0;
            v25.findStatic();
            return 0;
            v39 = new Class[3];
            v42 = env;
            NativeSupport.raw(a1, v39, 0, Object.class);
            v39[1] = Long.TYPE;
            v39[2] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "\u00e1";
            v52[2] = v50;
            v63 = InternalUtil.invokeMethodHandle();
            v63 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v63);
            v63 = sub_46EF4360ED20(a1, 28541, v58);
        }
        v11 = new Object[3];
        v11[0] = self.w;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            v21.ordinal();
        }
    }

    // native EA: 0x46ef3d15d150  (()I)
    // lift confidence: low
     int X() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v20;
            long v21;
            long v24;
            long v25;
            long v27;
            long v29;
            long v36;
            long v41;
            long v47;
            long v50;
            long v52;
            long v58;
            long v60;
            long v61;
            long v63;
            long v65;
            long v66;
            long v72;
            long v73;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v90;
            long v91;
            long v95;
            long v98;
            long v105;
            long v107;
            long v112;
            long v113;
            long v118;
            long v120;
            long v124;
            long v125;
            long v128;
            long v134;
            long v135;
            long v139;
            long v140;
            long v144;
            long v146;
            long v153;
            long v158;
            long v161;
            long v169;
            long v171;
            long v177;
            long v179;
            long v181;
            long v186;
            long v188;
            long v195;
            long v200;
            long v203;
            long v211;
            long v213;
            long v219;
            long v224;
            long v230;
            long v234;
            long v241;
            long v242;

        if (((int)(NativeSupport.raw(28542, v241))) == 0) {
            v27 = Object.lookup();
            return 0;
            v29 = new Class[3];
            v29[0] = MethodHandles.Lookup.class;
            v29[1] = String.class;
            v29[2] = MethodType.class;
            v36 = MethodType.methodType();
            v242 = v27.findStatic();
            return 0;
            v41 = new Class[2];
            v47 = GetStaticObjectField(Long.class);
            v41[0] = v47;
            v41[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v27;
            v52[1] = "Q";
            v52[2] = v50;
            v241 = InternalUtil.invokeMethodHandle();
            v241 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(a1, 28542, v58);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        // goto LABEL_16;
        v20 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_57;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_16:
        v20 = env;
        v21 = NativeSupport.raw(a1, self, self.w);
        if (v18 == 0) {
            // label LABEL_77:
            if (((int)(NativeSupport.raw(28547, v241))) == 0) {
                v186 = Object.lookup();
                return 0;
                v188 = new Class[3];
                v188[0] = MethodHandles.Lookup.class;
                v188[1] = String.class;
                v188[2] = MethodType.class;
                v195 = MethodType.methodType();
                return 0;
                v186.findStatic();
                return 0;
                v200 = new Class[3];
                v203 = env;
                NativeSupport.raw(a1, v200, 0, Object.class);
                v200[1] = Long.TYPE;
                v200[2] = Long.TYPE;
                v211 = MethodType.methodType();
                v213 = new Object[3];
                v213[0] = v186;
                v213[1] = "\u00e1";
                v213[2] = v211;
                v241 = InternalUtil.invokeMethodHandle();
                v241 = InternalUtil.spreadOf();
                v219 = NewGlobalRef(v241);
                v241 = sub_46EF4360ED20(a1, 28547, v219);
            }
            v84 = new Object[3];
            v84[0] = v21;
            v90 = Long.valueOf();
            v84[1] = v90;
            v91 = Long.valueOf();
            v84[2] = v91;
            v95 = InternalUtil.invokeSpread();
            if (v95 != 0) {
                v95.ordinal();
                return 0;
            }
            // goto LABEL_198;
        }
        if ((v21 == 0) || ((v21 instanceof C1) == 0)) {
            return 0;
        }
        // label LABEL_24:
        v24 = env;
        v25 = NativeSupport.raw(a1, self, self.w);
        // goto LABEL_77;
        // goto LABEL_75;
        // goto LABEL_202;
        // label LABEL_75:
        v80 = NativeSupport.exceptionOccurred();
        // goto LABEL_111;
        v24 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        // goto LABEL_24;
        // label LABEL_202:
        v80 = NativeSupport.raw(a1);
        // label LABEL_111:
        v63 = env;
        if ((NativeSupport.raw(a1, v80, Pl.class)) != 0) {
            // goto LABEL_113;
        }
        // goto LABEL_126;
        // label LABEL_125:
        NativeSupport.raw(a1);
        // goto LABEL_126;
        v61 = NativeSupport.exceptionOccurred();
        v179 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_126;
        }
        if ((NativeSupport.raw(a1, v61, Pl.class)) == 0) {
            v181 = env;
            // goto LABEL_159;
        }
        // label LABEL_60:
        if (((int)(NativeSupport.raw(28544, v241))) != 0) {
            // goto LABEL_61;
        }
        if (Object.class == 0) {
            // goto LABEL_75;
        }
        if (lookup == 0) {
            // goto LABEL_75;
        }
        v82 = Object.lookup();
        // goto LABEL_75;
        v65 = env;
        if (Class.class == 0) {
            // goto LABEL_110;
        }
        v98 = NativeSupport.raw(a1, 3, Class.class, 0);
        v65 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
        v65 = env;
        if (String.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v98, 1, String.class);
        v65 = env;
        if (MethodType.class == 0) {
            // goto LABEL_110;
        }
        NativeSupport.raw(a1, v98, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_75;
        }
        v105 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        // goto LABEL_75;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_75;
        }
        v107 = env;
        if (self.findStatic == 0) {
            v80 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        v234 = NativeSupport.raw(a1, "a");
        v82.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (Pl.class == 0) {
            v139 = NativeSupport.exceptionOccurred();
            // label LABEL_124:
            v140 = env;
            // label LABEL_127:
            NativeSupport.raw(a1, v139);
            return 0;
        }
        v112 = env;
        v113 = NativeSupport.raw(a1, 3, Class.class, 0, v234, v105);
        v112 = env;
        NativeSupport.raw(a1, v113, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_109;
        }
        v118 = env;
        if (Long.TYPE == 0) {
            v125 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v113[1] = v120;
        v113[2] = Long.TYPE;
        // label LABEL_109:
        // label LABEL_213:
        v181 = env;
        // label LABEL_159:
        if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
            // label LABEL_113:
            if (((int)(NativeSupport.raw(28546, v241))) == 0) {
                v144 = Object.lookup();
                return 0;
                v146 = new Class[3];
                v146[0] = MethodHandles.Lookup.class;
                v146[1] = String.class;
                v146[2] = MethodType.class;
                v153 = MethodType.methodType();
                return 0;
                v144.findStatic();
                return 0;
                v158 = new Class[3];
                v161 = env;
                NativeSupport.raw(a1, v158, 0, Object.class);
                v158[1] = Long.TYPE;
                v158[2] = Long.TYPE;
                v169 = MethodType.methodType();
                v171 = new Object[3];
                v171[0] = v144;
                v171[1] = "Q";
                v171[2] = v169;
                v241 = InternalUtil.invokeMethodHandle();
                v241 = InternalUtil.spreadOf();
                v177 = NewGlobalRef(v241);
                v241 = sub_46EF4360ED20(a1, 28546, v177);
            }
            v128 = new Object[3];
            v128[0] = v125;
            v134 = Long.valueOf();
            v128[1] = v134;
            v135 = Long.valueOf();
            v128[2] = v135;
            v139 = InternalUtil.invokeSpread();
            if (v139 == 0) {
                // label LABEL_198:
                return 0;
            }
            // goto LABEL_124;
        }
        // label LABEL_126:
        v140 = env;
        // goto LABEL_127;
        v112 = env;
        v224 = NativeSupport.raw(a1, 3, Object.class, 0, v113);
        v224[0] = v82;
        v224[1] = "Q";
        v224[2] = v124;
        v241 = InternalUtil.invokeMethodHandle();
        v241 = InternalUtil.spreadOf();
        v230 = NewGlobalRef(v241);
        v241 = sub_46EF4360ED20(a1, 28544, v230);
        // label LABEL_61:
        v65 = env;
        v66 = NativeSupport.raw(a1, 3, Object.class, 0, v8);
        v66[0] = v125;
        if (Long.class == 0) {
            // goto LABEL_75;
        }
        if (Long.class == 0) {
            // goto LABEL_75;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_75;
        }
        v72 = Long.valueOf();
        v66[1] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        v73 = Long.valueOf();
        v66[2] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_75;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_75;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_75;
        }
        v77 = InternalUtil.invokeSpread();
        v79 = env;
        if (NativeSupport.hasException()) {
            v80 = NativeSupport.raw(a1);
            // goto LABEL_111;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_75;
        }
        if (v77 != 0) {
            Throw(v77);
            // goto LABEL_75;
        }
        v24 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_75;
        // goto LABEL_202;
        // label LABEL_110:
        v80 = NativeSupport.raw(a1);
        // goto LABEL_111;
        // goto LABEL_109;
        v125 = NativeSupport.raw(a1);
        // goto LABEL_213;
        // goto LABEL_56;
        // label LABEL_57:
        v60 = NativeSupport.raw(a1);
        // goto LABEL_58;
        // label LABEL_56:
        v60 = NativeSupport.exceptionOccurred();
        // label LABEL_58:
        v63 = env;
        if (Pl.class == 0) {
            // goto LABEL_125;
        }
        if ((NativeSupport.raw(a1, v60, Pl.class)) == 0) {
            // goto LABEL_126;
        }
        // goto LABEL_60;
    }

    // native EA: 0x46ef3d15f930  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean n(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v31;
            int v32;
            long v33;
            long v36;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v54;
            long v59;
            long v61;
            long v64;
            long v70;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v91;
            byte v95;
            long v97;
            long v101;
            long v102;
            long v105;
            long v110;
            long v113;
            long v117;
            long v119;
            long v124;
            long v125;
            long v130;
            long v132;
            long v136;
            long v137;
            long v139;
            long v141;
            long v142;
            long v148;
            long v149;
            long v153;
            long v155;
            long v156;
            long v158;
            long v160;
            long v163;
            long v167;
            long v169;
            long v174;
            long v175;
            long v180;
            long v182;
            long v186;
            long v187;
            long v190;
            long v191;
            long v197;
            long v198;
            long v202;
            long v204;
            long v205;
            long v207;
            long v209;
            long v216;
            long v218;
            long v223;
            long v224;
            long v229;
            long v231;
            long v235;
            long v236;
            long v239;
            long v245;
            long v246;
            long v250;
            long v252;
            long v256;
            long v258;
            long v265;
            long v270;
            long v273;
            long v281;
            long v283;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v303;
            long v306;
            long v312;
            long v315;
            long v321;
            long v324;
            long v326;
            long v328;
            long v333;
            long v334;

        if (arg0 == 0) {
            // goto LABEL_204;
        }
        if (arg0.length <= 0) {
            // goto LABEL_205;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_205;
        }
        if (arg0[0] == 0) {
            // goto LABEL_204;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(28550, v334))) == 0) {
            v59 = Object.lookup();
            return false;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v70 = MethodType.methodType();
            v333 = v59.findStatic();
            return false;
            v73 = new Class[2];
            v79 = GetStaticObjectField(Long.class);
            v73[0] = v79;
            v73[1] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v59;
            v84[1] = "Q";
            v84[2] = v82;
            v334 = InternalUtil.invokeMethodHandle();
            v334 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(a1, 28550, v90);
        }
        v15 = new Object[2];
        v20 = Long.valueOf();
        v15[0] = v20;
        v21 = Long.valueOf();
        v15[1] = v21;
        v25 = InternalUtil.invokeSpread();
        v27 = self.w();
        return false;
        if (nB.class == 0) {
            // goto LABEL_31;
        }
        if (nB.class == 0) {
            // goto LABEL_31;
        }
        v31 = env;
        if (nB.C == 0) {
            v33 = NativeSupport.raw(a1);
            // label LABEL_32:
            v36 = env;
            if ((NativeSupport.raw(a1, v33, Pl.class)) == 0) {
                v91 = env;
                // label LABEL_76:
                v95 = NativeSupport.raw(a1, v33, Pl.class);
                // goto LABEL_116;
            }
            if (((int)(NativeSupport.raw(28551, v334))) != 0) {
                // goto LABEL_35;
            }
            if (Object.class == 0) {
                // goto LABEL_80;
            }
            if (lookup == 0) {
                // goto LABEL_80;
            }
            v97 = Object.lookup();
            // goto LABEL_80;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_113;
            }
            v110 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            // label LABEL_113:
            v54 = NativeSupport.raw(a1);
            // goto LABEL_114;
            NativeSupport.raw(a1, v110, 2, v113);
            if (methodType == 0) {
                // goto LABEL_80;
            }
            v117 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            // goto LABEL_80;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_80;
            }
            v119 = env;
            if (self.findStatic == 0) {
                v54 = NativeSupport.raw(a1);
                // goto LABEL_114;
            }
            v324 = NativeSupport.raw(a1, "a");
            v97.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (Pl.class == 0) {
                // goto LABEL_254;
            }
            v124 = env;
            v125 = NativeSupport.raw(a1, 3, Class.class, 0, v324, v117);
            v124 = env;
            NativeSupport.raw(a1, v125, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_112;
            }
            v130 = env;
            if (Long.TYPE == 0) {
                v137 = NativeSupport.raw(a1);
                // goto LABEL_274;
            }
            v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v125[1] = v132;
            v125[2] = Long.TYPE;
            // label LABEL_112:
            // label LABEL_274:
            v91 = env;
            // goto LABEL_76;
            v124 = env;
            v297 = NativeSupport.raw(a1, 3, Object.class, 0, v125);
            v297[0] = v97;
            v297[1] = "Q";
            v297[2] = v136;
            v334 = InternalUtil.invokeMethodHandle();
            v334 = InternalUtil.spreadOf();
            v303 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(a1, 28551, v303);
            // label LABEL_35:
            v39 = env;
            v40 = NativeSupport.raw(a1, 3, Object.class, 0);
            v40[0] = v137;
            v46 = Long.valueOf();
            v40[1] = v46;
            v47 = Long.valueOf();
            v40[2] = v47;
            v51 = InternalUtil.invokeSpread();
            v53 = env;
            if (NativeSupport.hasException()) {
                v54 = NativeSupport.raw(a1);
                // label LABEL_114:
                v139 = env;
                if (Pl.class == 0) {
                    // goto LABEL_208;
                }
                v95 = NativeSupport.raw(a1, v54, Pl.class);
                // label LABEL_116:
                if (v95 == 0) {
                    // goto LABEL_209;
                }
                if (((int)(NativeSupport.raw(28555, v334))) != 0) {
                    // label LABEL_118:
                    v141 = env;
                    v142 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v142[0] = v54;
                    v148 = Long.valueOf();
                    v142[1] = v148;
                    v149 = Long.valueOf();
                    v142[2] = v149;
                    v153 = InternalUtil.invokeSpread();
                    v155 = env;
                    if (NativeSupport.hasException()) {
                        v156 = NativeSupport.raw(a1);
                        // label LABEL_153:
                        v139 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_208;
                        }
                        if ((NativeSupport.raw(a1, v156, Pl.class)) == 0) {
                            // goto LABEL_209;
                        }
                        // goto LABEL_155;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v153 != 0) {
                            Throw(v153);
                        } else {
                            v293 = env;
                            if (NullPointerException.class == 0) {
                                v156 = NativeSupport.raw(a1);
                                // goto LABEL_153;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_132:
                    v156 = NativeSupport.exceptionOccurred();
                    // goto LABEL_153;
                    // goto LABEL_152;
                }
                if (Object.class == 0) {
                    // goto LABEL_132;
                }
                if (lookup == 0) {
                    // goto LABEL_132;
                }
                v158 = Object.lookup();
                // goto LABEL_132;
                v141 = env;
                if (Class.class == 0) {
                    // goto LABEL_152;
                }
                v160 = NativeSupport.raw(a1, 3, Class.class, 0);
                v141 = env;
                // label LABEL_152:
                v156 = NativeSupport.raw(a1);
                // goto LABEL_153;
                NativeSupport.raw(a1, v160, 2, v163);
                if (methodType == 0) {
                    // goto LABEL_132;
                }
                v167 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_132;
                }
                // goto LABEL_132;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_132;
                }
                v169 = env;
                if (self.findStatic == 0) {
                    v156 = NativeSupport.raw(a1);
                    // goto LABEL_153;
                }
                v326 = NativeSupport.raw(a1, "a");
                v158.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_132;
                }
                if (Pl.class == 0) {
                    // goto LABEL_254;
                }
                v174 = env;
                v175 = NativeSupport.raw(a1, 3, Class.class, 0, v326, v167);
                v174 = env;
                NativeSupport.raw(a1, v175, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_151:
                    v187 = NativeSupport.exceptionOccurred();
                    // goto LABEL_284;
                }
                v180 = env;
                if (Long.TYPE == 0) {
                    v187 = NativeSupport.raw(a1);
                    // goto LABEL_284;
                }
                v182 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v175[1] = v182;
                v175[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_151;
                }
                v186 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_151;
                }
                v174 = env;
                v306 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
                v306[0] = v158;
                v306[1] = "Q";
                v306[2] = v186;
                v334 = InternalUtil.invokeMethodHandle();
                v334 = InternalUtil.spreadOf();
                v312 = NewGlobalRef(v334);
                v334 = sub_46EF4360ED20(a1, 28555, v312);
                // goto LABEL_118;
                // goto LABEL_151;
                v187 = NativeSupport.raw(a1);
                // label LABEL_284:
                if ((v187 instanceof Pl) == 0) {
                    // goto LABEL_209;
                }
                // goto LABEL_155;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v51 != 0) {
                    Throw(v51);
                } else {
                    v291 = env;
                    if (NullPointerException.class == 0) {
                        v54 = NativeSupport.raw(a1);
                        // goto LABEL_114;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_80:
            v54 = NativeSupport.exceptionOccurred();
            // goto LABEL_114;
            // goto LABEL_113;
            // goto LABEL_112;
            v137 = NativeSupport.raw(a1);
            // goto LABEL_274;
            // label LABEL_93:
            NativeSupport.raw(a1);
            // goto LABEL_209;
        }
        v32 = NativeSupport.raw(a1, nB.class, nB.C);
        if (NativeSupport.hasException()) {
            // label LABEL_31:
            v33 = NativeSupport.exceptionOccurred();
            // goto LABEL_32;
        }
        if (v27 == v32) {
            return false;
        }
        if (nB.class == 0) {
            // goto LABEL_87;
        }
        if (nB.class == 0) {
            // goto LABEL_87;
        }
        v101 = env;
        NativeSupport.raw(a1, nB.class, nB.g);
        // label LABEL_87:
        v102 = NativeSupport.exceptionOccurred();
        // goto LABEL_88;
        v102 = NativeSupport.raw(a1);
        // label LABEL_88:
        v36 = env;
        if (Pl.class == 0) {
            // goto LABEL_93;
        }
        if ((NativeSupport.raw(a1, v102, Pl.class)) == 0) {
            v105 = env;
            // goto LABEL_91;
        }
        // label LABEL_155:
        if (((int)(NativeSupport.raw(28559, v334))) != 0) {
            // goto LABEL_156;
        }
        if (Object.class == 0) {
            // goto LABEL_170;
        }
        if (lookup == 0) {
            // goto LABEL_170;
        }
        v207 = Object.lookup();
        // goto LABEL_170;
        v190 = env;
        if (Class.class == 0) {
            // goto LABEL_190;
        }
        v209 = NativeSupport.raw(a1, 3, Class.class, 0);
        v190 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
        v190 = env;
        if (String.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v209, 1, String.class);
        v190 = env;
        if (MethodType.class == 0) {
            // goto LABEL_190;
        }
        NativeSupport.raw(a1, v209, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_170;
        }
        v216 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        // goto LABEL_170;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_170;
        }
        v218 = env;
        if (self.findStatic == 0) {
            v205 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        v328 = NativeSupport.raw(a1, "a");
        v207.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_170:
            v205 = NativeSupport.exceptionOccurred();
            // goto LABEL_191;
        }
        if (Pl.class == 0) {
            // label LABEL_254:
            v250 = NativeSupport.exceptionOccurred();
            // label LABEL_255:
            v252 = env;
            // goto LABEL_210;
        }
        v223 = env;
        if (Class.class == 0) {
            // goto LABEL_293;
        }
        v224 = NativeSupport.raw(a1, 3, Class.class, 0, v328, v216);
        v223 = env;
        if (Object.class == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, v224, 0, Object.class);
        v229 = env;
        if (Long.TYPE == 0) {
            v236 = NativeSupport.raw(a1);
            // goto LABEL_294;
        }
        v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v224[1] = v231;
        v224[2] = Long.TYPE;
        v235 = MethodType.methodType();
        v223 = env;
        v315 = NativeSupport.raw(a1, 3, Object.class, 0, v224);
        v315[0] = v207;
        v315[1] = "Q";
        v315[2] = v235;
        v334 = InternalUtil.invokeMethodHandle();
        v334 = InternalUtil.spreadOf();
        v321 = NewGlobalRef(v334);
        v334 = sub_46EF4360ED20(a1, 28559, v321);
        // label LABEL_156:
        v190 = env;
        v191 = NativeSupport.raw(a1, 3, Object.class, 0);
        v191[0] = v102;
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        if (Long.class == 0) {
            // goto LABEL_170;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_170;
        }
        v197 = Long.valueOf();
        v191[1] = v197;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        v198 = Long.valueOf();
        v191[2] = v198;
        if (NativeSupport.hasException()) {
            // goto LABEL_170;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_170;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_170;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_170;
        }
        v202 = InternalUtil.invokeSpread();
        v204 = env;
        if (NativeSupport.hasException()) {
            v205 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_170;
        }
        if (v202 != 0) {
            Throw(v202);
            // goto LABEL_170;
        }
        v295 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_170;
        v205 = NativeSupport.raw(a1);
        // label LABEL_191:
        v139 = env;
        if ((NativeSupport.raw(a1, v205, Pl.class)) != 0) {
            // goto LABEL_193;
        }
        // label LABEL_209:
        v252 = env;
        // label LABEL_210:
        NativeSupport.raw(a1, v205);
        // label LABEL_208:
        NativeSupport.raw(a1);
        // goto LABEL_209;
        // label LABEL_190:
        v205 = NativeSupport.raw(a1);
        // goto LABEL_191;
        // goto LABEL_189;
        // label LABEL_293:
        v236 = NativeSupport.raw(a1);
        // goto LABEL_294;
        // label LABEL_189:
        v236 = NativeSupport.exceptionOccurred();
        // label LABEL_294:
        v105 = env;
        // label LABEL_91:
        if ((NativeSupport.raw(a1, v236, Pl.class)) == 0) {
            // goto LABEL_209;
        }
        // label LABEL_193:
        if (((int)(NativeSupport.raw(28564, v334))) == 0) {
            v256 = Object.lookup();
            return false;
            v258 = new Class[3];
            v258[0] = MethodHandles.Lookup.class;
            v258[1] = String.class;
            v258[2] = MethodType.class;
            v265 = MethodType.methodType();
            return false;
            v256.findStatic();
            return false;
            v270 = new Class[3];
            v273 = env;
            NativeSupport.raw(a1, v270, 0, Object.class);
            v270[1] = Long.TYPE;
            v270[2] = Long.TYPE;
            v281 = MethodType.methodType();
            v283 = new Object[3];
            v283[0] = v256;
            v283[1] = "Q";
            v283[2] = v281;
            v334 = InternalUtil.invokeMethodHandle();
            v334 = InternalUtil.spreadOf();
            v289 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(a1, 28564, v289);
        }
        v239 = new Object[3];
        v239[0] = v236;
        v245 = Long.valueOf();
        v239[1] = v245;
        v246 = Long.valueOf();
        v239[2] = v246;
        v250 = InternalUtil.invokeSpread();
        if (v250 == 0) {
            // goto LABEL_204;
        }
        // goto LABEL_255;
    }

    // native EA: 0x46ef3d162cb0  (([Ljava/lang/Object;)F)
    // lift confidence: medium
     float g(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v28;
            long v36;
            long v38;
            long v44;
            long v52;
            long v55;
            long v64;
            long v66;
            long v72;
            long v76;

        if (arg0 == 0) {
            // label LABEL_27:
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_30:
            return 0.0f;
        }
        if (arg0[0] == 0) {
            // goto LABEL_27;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(28549, v76))) == 0) {
            v36 = Object.lookup();
            return 0.0f;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v44 = MethodType.methodType();
            return 0.0f;
            v36.findStatic();
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v36;
            v66[1] = "\u00e1";
            v66[2] = v64;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 28549, v72);
        }
        v18 = new Object[3];
        v18[0] = self.w;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        v28.floatValue();
    }

    // native EA: 0x46ef3d163900  (([Ljava/lang/Object;)Z)
    // lift confidence: high
     boolean q(Object[] arg0) {
            return (self.r != 0);
    }

    // native EA: 0x46ef3d163a00  (([Ljava/lang/Object;)V)
    // lift confidence: high
     void A(Object[] arg0) {
            byte v8;
            int v11;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Boolean;
                if (v8 != 0) {
                    if (arg0[0] != 0) {
                        v11 = arg0[0].booleanValue();
                        self.r = v11;
        }
                    return;
                }
            }
        }
    }

    // native EA: 0x46ef3d163ce0  (()I)
    // lift confidence: medium
     int d() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v27;
            long v34;
            long v42;
            long v45;
            long v54;
            long v56;
            long v62;
            long v66;

        if (((int)(NativeSupport.raw(28552, v66))) == 0) {
            v25 = Object.lookup();
            return 0;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            return 0;
            v25.findStatic();
            v42 = new Class[3];
            v45 = env;
            NativeSupport.raw(a1, v42, 0, Object.class);
            v42[1] = Long.TYPE;
            v42[2] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v25;
            v56[1] = "\u00e1";
            v56[2] = v54;
            v66 = InternalUtil.invokeMethodHandle();
            v66 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(a1, 28552, v62);
        }
        v11 = new Object[3];
        v11[0] = self.w;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.intValue();
    }

    // native EA: 0x46ef3d1647a0  (([Ljava/lang/Object;)Z)
    // lift confidence: medium
     boolean O(Object[] arg0) {
            byte v8;
            long v18;
            long v23;
            long v24;
            long v28;
            long v36;
            long v38;
            long v44;
            long v52;
            long v55;
            long v64;
            long v66;
            long v72;
            long v76;

        if (arg0 == 0) {
            // label LABEL_27:
            // goto LABEL_30;
        }
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_30:
            return false;
        }
        if (arg0[0] == 0) {
            // goto LABEL_27;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(28554, v76))) == 0) {
            v36 = Object.lookup();
            return false;
            v38 = new Class[3];
            v38[0] = MethodHandles.Lookup.class;
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v44 = MethodType.methodType();
            return false;
            v36.findStatic();
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v36;
            v66[1] = "\u00e1";
            v66[2] = v64;
            v76 = InternalUtil.invokeMethodHandle();
            v76 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v76);
            v76 = sub_46EF4360ED20(a1, 28554, v72);
        }
        v18 = new Object[3];
        v18[0] = self.w;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        v28.booleanValue();
    }

    // native EA: 0x46ef3d1653b0  (([Ljava/lang/Object;)La/x5;)
    // lift confidence: high
     x5 S(Object[] arg0) {
            return self.w;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d1654b0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d1654c0  ((JJ)I)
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
        if (nB.class == 0) {
            // goto LABEL_138;
        }
        if (nB.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nB.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= nB.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (nB.c[0] != 0) {
            // goto LABEL_7;
        }
        if (nB.class == 0) {
            // goto LABEL_138;
        }
        if (nB.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (nB.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= nB.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((nB.b[0] != 0) && ((nB.b[0] instanceof String) != 0)) {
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
                    v62 = ((-30) + ((v5 >> 35) & 0x7F)) + ((((-30) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = nB.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (nB.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = nB.b[0].toCharArray();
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
                        if (nB.class == 0) {
                            break;
                        }
                        if (nB.c == 0) {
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
                        if (nB.c == 0) {
                            // goto LABEL_135;
                        }
                        nB.c[(int)v6] = v50;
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

    // native EA: 0x46ef3d1664e0  (()V)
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
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            Object[] v133 = new Object[22];
            Object[] v140 = new Object[3];
            Object[] v143 = new Object[4];
            Object[] v145 = new Object[4];
            Object[] v147 = new Object[5];
            Object[] v150 = new Object[5];
            Object[] v153 = new Object[5];
            Object[] v156 = new Object[5];
            Object[] v159 = new Object[5];
            Object[] v162 = new Object[5];
            Object[] v165 = new Object[5];
            Object[] v168 = new Object[8];
            Object[] v171 = new Object[4];
            Object[] v172 = new Object[4];
            Object[] v173 = new Object[11];

        if (((int)(NativeSupport.raw(28557, v132))) != 0) {
            if (nB.b == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x53007700520022);
            v132 = v38.intern();
            v40 = NewGlobalRef(v132);
            v132 = sub_46EF4360ED20(env, 28557, v40);
            if (nB.b == 0) {
                // goto LABEL_65;
            }
        }
        nB.b[0] = v132;
        nB.b[1] = Float.TYPE;
        if (((int)(NativeSupport.raw(28558, v131))) != 0) {
            if (nB.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v131 = v42.intern();
            v44 = NewGlobalRef(v131);
            v131 = sub_46EF4360ED20(env, 28558, v44);
            if (nB.c == 0) {
                // goto LABEL_65;
            }
        }
        nB.c[1] = v131;
        if (((int)(NativeSupport.raw(28560, v130))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x70072005F006B);
            v130 = v45.intern();
            v47 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(env, 28560, v47);
        }
        nB.b[2] = v130;
        if (((int)(NativeSupport.raw(28561, v129))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v129 = v48.intern();
            v50 = NewGlobalRef(v129);
            v129 = sub_46EF4360ED20(env, 28561, v50);
        }
        nB.b[3] = v129;
        if (((int)(NativeSupport.raw(28562, v128))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&0x7003400150078);
            v128 = v51.intern();
            v53 = NewGlobalRef(v128);
            v128 = sub_46EF4360ED20(env, 28562, v53);
        }
        nB.b[4] = v128;
        if (((int)(NativeSupport.raw(28563, v127))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x6F0032003E000D);
            v127 = v54.intern();
            v56 = NewGlobalRef(v127);
            v127 = sub_46EF4360ED20(env, 28563, v56);
        }
        nB.b[5] = v127;
        if (((int)(NativeSupport.raw(28565, v126))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v126 = v57.intern();
            v59 = NewGlobalRef(v126);
            v126 = sub_46EF4360ED20(env, 28565, v59);
        }
        nB.b[6] = v126;
        if (((int)(NativeSupport.raw(28566, v125))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x26001700520030);
            v125 = v60.intern();
            v62 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(env, 28566, v62);
        }
        nB.b[7] = v125;
        nB.b[8] = Integer.TYPE;
        if (((int)(NativeSupport.raw(28567, v124))) != 0) {
            if (nB.c == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v124 = v63.intern();
            v65 = NewGlobalRef(v124);
            v124 = sub_46EF4360ED20(env, 28567, v65);
            if (nB.c == 0) {
                // goto LABEL_65;
            }
        }
        nB.c[8] = v124;
        if (((int)(NativeSupport.raw(28568, v123))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x64005E006C006B);
            v123 = v66.intern();
            v68 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(env, 28568, v68);
        }
        nB.b[9] = v123;
        nB.b[10] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(28570, v122))) != 0) {
            if (nB.c != 0) {
                // goto LABEL_58;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v69 = NativeSupport.newString(stack);
            v122 = v69.intern();
            v71 = NewGlobalRef(v122);
            v122 = sub_46EF4360ED20(env, 28570, v71);
            if (nB.c != 0) {
                // label LABEL_58:
                nB.c[10] = v122;
                if (((int)(NativeSupport.raw(28572, v121))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v121 = v72.intern();
                    v74 = NewGlobalRef(v121);
                    v121 = sub_46EF4360ED20(env, 28572, v74);
                }
                nB.b[11] = v121;
                if (((int)(NativeSupport.raw(28573, v120))) != 0) {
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
                    v76 = NativeSupport.newString(stack);
                    v120 = v76.intern();
                    v78 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(env, 28573, v78);
                }
                nB.b[12] = v120;
                if (((int)(NativeSupport.raw(28574, v119))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v119 = v80.intern();
                    v82 = NewGlobalRef(v119);
                    v119 = sub_46EF4360ED20(env, 28574, v82);
                }
                nB.b[13] = v119;
                if (((int)(NativeSupport.raw(28575, v118))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v84 = NativeSupport.newString(stack);
                    v118 = v84.intern();
                    v86 = NewGlobalRef(v118);
                    v118 = sub_46EF4360ED20(env, 28575, v86);
                }
                nB.b[14] = v118;
                if (((int)(NativeSupport.raw(28576, v117))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v117 = v88.intern();
                    v90 = NewGlobalRef(v117);
                    v117 = sub_46EF4360ED20(env, 28576, v90);
                }
                nB.b[15] = v117;
                if (((int)(NativeSupport.raw(28577, v116))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v116 = v92.intern();
                    v94 = NewGlobalRef(v116);
                    v116 = sub_46EF4360ED20(env, 28577, v94);
                }
                nB.b[16] = v116;
                if (((int)(NativeSupport.raw(28578, v115))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v96 = NativeSupport.newString(stack);
                    v115 = v96.intern();
                    v98 = NewGlobalRef(v115);
                    v115 = sub_46EF4360ED20(env, 28578, v98);
                }
                nB.b[17] = v115;
                if (((int)(NativeSupport.raw(28579, v114))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v100 = NativeSupport.newString(stack);
                    v114 = v100.intern();
                    v102 = NewGlobalRef(v114);
                    v114 = sub_46EF4360ED20(env, 28579, v102);
                }
                nB.b[18] = v114;
                if (((int)(NativeSupport.raw(28580, v113))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v104 = NativeSupport.newString(stack);
                    v113 = v104.intern();
                    v106 = NewGlobalRef(v113);
                    v113 = sub_46EF4360ED20(env, 28580, v106);
                }
                nB.b[19] = v113;
                if (((int)(NativeSupport.raw(28581, v112))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(stack);
                    v112 = v108.intern();
                    v110 = NewGlobalRef(v112);
                    v112 = sub_46EF4360ED20(env, 28581, v110);
                }
                nB.b[20] = v112;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3d1688d0  ((JJ)Ljava/lang/Class;)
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

        v53 = nB.a(arg0);
        v54 = v53;
        if (nB.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= nB.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((nB.b[0] == 0) || (v15 = nB.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((nB.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (nB.class == 0) {
            // goto LABEL_41;
        }
        if (nB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (nB.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, nB.class, nB.c);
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
        if (nB.class == 0) {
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
        if (nB.class == 0) {
            // goto LABEL_41;
        }
        if (nB.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, nB.class, nB.b);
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

    // native EA: 0x46ef3d1690b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d169530  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (nB.class == 0) {
            // goto LABEL_4;
        }
        if (nB.a == 0) {
            // goto LABEL_4;
        }
        v30 = nB.a(arg0);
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
                if (nB.class == 0) {
                    // goto LABEL_4;
                }
                if (nB.b == 0) {
                    // goto LABEL_4;
                }
                v30 = nB.b(v30);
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

    // native EA: 0x46ef3d169910  ((JJ)Ljava/lang/reflect/Field;)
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

        if (nB.class == 0) {
            // goto LABEL_4;
        }
        if (nB.a == 0) {
            // goto LABEL_4;
        }
        v150 = nB.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nB.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (nB.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= nB.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (nB.b[0] != 0) {
            v16 = nB.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (nB.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (nB.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < nB.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (nB.c[0] != 0) {
                        v150 = nB.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (nB.c[0] != 0) {
                            v150 = nB.c[0].substring(v151);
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
                            if (nB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nB.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = nB.b(v150);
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
                            if (nB.c[0] != 0) {
                                v150 = nB.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (nB.c[0] != 0) {
                                    v150 = nB.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (nB.c[0] != 0) {
                                        v150 = nB.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = nB.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (nB.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = nB.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (nB.b == 0) {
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
                                                if (nB.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                nB.b[(int)v151] = v124;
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
                                                        if (nB.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (nB.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = nB.b(v150);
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
                                            if (nB.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nB.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(28569, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 28569, v94);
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
                                                if (((int)(NativeSupport.raw(28571, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 28571, v148);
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
                                            if (nB.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = nB.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = nB.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (nB.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (nB.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = nB.b(&0x2DA87190596F6);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = nB.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (nB.class == 0) {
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
        v108 = nB.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (nB.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = nB.b[0].getKey();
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

    // native EA: 0x46ef3d16b920  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d16c0a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (nB.class == 0) {
            // goto LABEL_4;
        }
        if (nB.a == 0) {
            // goto LABEL_4;
        }
        v37 = nB.a(arg0);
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
                if (nB.class == 0) {
                    // goto LABEL_4;
                }
                if (nB.b == 0) {
                    // goto LABEL_4;
                }
                v37 = nB.b(v37);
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

    // native EA: 0x46ef3d16c500  ((JJ)Ljava/lang/reflect/Method;)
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

        if (nB.class == 0) {
            // goto LABEL_4;
        }
        if (nB.a == 0) {
            // goto LABEL_4;
        }
        v315 = nB.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (nB.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (nB.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= nB.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((nB.b[0] == 0) || (v16 = nB.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = nB.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (nB.b[0] != 0) {
                v315 = nB.b[0].getKey();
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
        if (nB.class == 0) {
            // goto LABEL_4;
        }
        if (nB.b == 0) {
            // goto LABEL_4;
        }
        v315 = nB.b(v315);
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
                if (nB.class == 0) {
                    // goto LABEL_4;
                }
                if (nB.b == 0) {
                    // goto LABEL_4;
                }
                v315 = nB.b(v315);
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
        if (nB.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (nB.a == 0) {
                // goto LABEL_4;
            }
            v315 = nB.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(28583, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 28583, v105);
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
                v315 = nB.b(&0x2DA87190596F6);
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
                            if (nB.class == 0) {
                                // goto LABEL_4;
                            }
                            if (nB.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = nB.b(v315);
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
                        if (nB.b == 0) {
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
                        if (nB.b == 0) {
                            // goto LABEL_289;
                        }
                        nB.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(28584, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 28584, v172);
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
                        if (((int)(NativeSupport.raw(28586, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 28586, v197);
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
                        if (nB.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nB.b[0].getName();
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
                        if (nB.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = nB.b[0].getName();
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
                                if (((int)(NativeSupport.raw(28587, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 28587, v223);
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
                        if (nB.class == 0) {
                            // goto LABEL_4;
                        }
                        if (nB.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = nB.b(&0x2DA87190596F6);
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
            if (nB.class == 0) {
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

    // native EA: 0x46ef3d16fa20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 89)) > 0x1D) || (, !(_bittest(&570425345, (int)(v139 - 89))))) {
            if (((int)v139) != 253) {
                if (nB.class == 0) {
                    // goto LABEL_19;
                }
                if (nB.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (nB.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, nB.class, nB.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (nB.b == 0) {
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
                v139 = NativeSupport.raw(a1, nB.class, nB.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (nB.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, nB.class, nB.a, arg4);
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
                                    if (v139 == 81) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 225) {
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
        if (nB.class == 0) {
            // goto LABEL_19;
        }
        if (nB.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, nB.class, nB.c, arg4);
        v20 = env;
        if (nB.b == 0) {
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
        v139 = NativeSupport.raw(a1, nB.class, nB.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (nB.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, nB.class, nB.a, arg4);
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
                            case 253:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 118:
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
        if (((int)(NativeSupport.raw(28589, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 28589, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(28590, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 28590, v111);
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
        if (((int)(NativeSupport.raw(28591, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 28591, v114);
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

    // native EA: 0x46ef3d171830  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = nB.a(arg0);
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

    // native EA: 0x46ef3d171eb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (nB.class == 0) {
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
        if (nB.class == 0) {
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
        if (((int)(NativeSupport.raw(28592, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 28592, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(28593, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 28593, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(28594, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 28594, v79);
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
            super.<init>(v86, nB.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d173060  (()V)
    // lift confidence: medium
    private static void _50d154d18cf1d0e4cac351b654225596() {
        if ((Object.lookup()) == 0) {
            // goto LABEL_58;
        }
        nB.a = odd.FI(Object.lookup().lookupClass());
        return;
        nB.b = new Object[(int)21];
        return;
        nB.c = new String[(int)21];
        nB.a();
        if (mJ.O == 0) {
            // goto LABEL_58;
        }
        nB.v = (int)(mJ.O.ordinal());
        if (mJ.p == 0) {
            // goto LABEL_58;
        }
        nB.o = (int)(mJ.p.ordinal());
        if (mJ.y == 0) {
            // goto LABEL_58;
        }
        nB.C = (int)(mJ.y.ordinal());
        if (mJ.S != 0) {
            nB.g = (int)(mJ.S.ordinal());
        } else {
            // label LABEL_58:
        }
    }

}
