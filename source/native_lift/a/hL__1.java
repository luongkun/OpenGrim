package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hL  (readable: MaceSwap)
// module: Mace Swap
public class hL extends xC {

    private bc J; // La/bc;
    private bA o; // La/bA;
    private AC I; // La/AC;
    private NJ p; // La/NJ;
    private static boolean A; // Z
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public hL() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a476390  (()V)
    // lift confidence: medium
    public void W() {
            long v17;
            long v22;
            long v23;
            long v27;
            long v31;
            long v33;
            long v40;
            long v48;
            long v51;
            long v60;
            long v62;
            long v68;
            long v72;

        if (self == 0) {
            // goto LABEL_31;
        }
        super.W();
        if (self.p != 0) {
            self.p.a();
            if (((int)(NativeSupport.raw(44530, v72))) == 0) {
                v31 = Object.lookup();
                return;
                v33 = new Class[3];
                v33[0] = MethodHandles.Lookup.class;
                v33[1] = String.class;
                v33[2] = MethodType.class;
                v40 = MethodType.methodType();
                return;
                v31.findStatic();
                v48 = new Class[3];
                v51 = env;
                NativeSupport.raw(a1, v48, 0, Object.class);
                v48[1] = Long.TYPE;
                v48[2] = Long.TYPE;
                v60 = MethodType.methodType();
                v62 = new Object[3];
                v62[0] = v31;
                v62[1] = "\u00e2";
                v62[2] = v60;
                v72 = InternalUtil.invokeMethodHandle();
                v72 = InternalUtil.spreadOf();
                v68 = NewGlobalRef(v72);
                v72 = sub_46EF4360ED20(a1, 44530, v68);
            }
            v17 = new Object[3];
            v17[0] = self.I;
            v22 = Long.valueOf();
            v17[1] = v22;
            v23 = Long.valueOf();
            v17[2] = v23;
            v27 = InternalUtil.invokeSpread();
            v27.booleanValue();
        } else {
            // label LABEL_31:
        }
    }

    // native EA: 0x46ef3a4770c0  ((La/Y4;)V)
    // lift confidence: low
    public void j(Y4 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v64;
            long v65;
            long v67;
            long v70;
            long v72;
            long v79;
            long v84;
            long v93;
            long v95;
            long v101;
            long v103;
            long v108;
            long v109;
            long v113;
            long v116;
            long v118;
            long v125;
            long v133;
            long v141;
            long v143;
            long v149;
            long v151;
            long v152;
            long v154;
            long v155;
            long v157;
            long v159;
            long v164;
            long v165;
            long v169;
            long v171;
            long v173;
            long v180;
            long v185;
            long v194;
            long v196;
            long v202;
            long v204;
            long v205;
            long v212;
            long v214;
            long v220;
            long v222;
            long v228;
            long v232;
            long v234;
            long v240;
            boolean v242;
            long v246;
            long v251;
            long v252;
            long v256;
            long v260;
            long v262;
            long v269;
            long v274;
            long v280;
            long v283;
            long v285;
            long v291;
            long v293;
            long v294;
            long v297;
            long v302;
            long v303;
            long v307;
            long v309;
            long v311;
            long v318;
            long v323;
            long v332;
            long v334;
            long v340;
            long v343;
            long v345;
            long v352;
            long v360;
            long v369;
            long v371;
            long v377;
            long v379;
            long v381;
            long v384;
            long v388;
            long v393;
            long v399;
            long v403;
            long v405;
            long v411;
            long v413;
            long v419;
            long v424;
            long v425;
            long v427;
            long v429;
            long v431;
            long v435;
            long v444;
            long v452;
            long v453;
            long v457;
            long v459;
            long v462;
            long v470;
            long v471;
            long v483;
            long v485;
            long v486;
            long v492;
            long v494;
            long v499;
            byte v504;
            long v506;
            long v511;
            long v512;
            long v514;
            long v516;
            long v518;
            long v522;
            long v531;
            long v539;
            long v540;
            long v542;
            long v546;
            long v548;
            long v551;
            long v560;
            long v561;
            long v573;
            long v575;
            long v576;
            long v582;
            long v588;
            long v593;
            long v600;
            long v605;
            long v606;
            long v608;
            long v610;
            long v612;
            long v616;
            long v625;
            long v633;
            long v634;
            long v636;
            long v640;
            long v642;
            long v645;
            long v654;
            long v655;
            long v667;
            long v669;
            long v670;
            long v676;
            long v682;
            long v687;
            long v694;
            long v699;
            long v700;
            long v702;
            long v704;
            long v706;
            long v710;
            long v719;
            long v729;
            long v731;
            long v732;
            long v734;
            long v739;
            long v741;
            long v744;
            long v754;
            long v755;
            long v767;
            long v769;
            long v770;
            long v776;
            long v782;
            long v787;
            long v797;
            long v799;
            long v800;
            long v803;
            long v807;
            long v809;
            long v815;
            long v816;
            long v821;
            long v823;
            long v826;
            long v828;
            long v834;
            long v836;
            long v839;
            long v841;
            long v842;
            long v849;
            long v851;
            long v855;
            long v856;
            long v861;
            long v864;
            long v866;
            long v872;
            long v874;
            long v880;
            long v881;
            long v885;
            long v886;
            long v887;
            long v890;
            long v892;
            long v898;
            long v899;
            long v903;
            long v906;
            long v908;
            long v915;
            long v920;
            long v929;
            long v931;
            long v937;
            long v939;
            long v944;
            long v945;
            long v949;
            long v951;
            long v958;
            long v960;
            long v962;
            long v964;
            long v966;
            long v968;
            long v970;
            long v977;
            long v978;
            long v979;
            long v980;
            long v983;
            long v985;

        v7 = hL.a ^ 0x18A696CA122B;
        if (((int)(NativeSupport.raw(44532, v977))) == 0) {
            v116 = Object.lookup();
            return;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v125 = MethodType.methodType();
            v116.findStatic();
            v133 = new Class[2];
            v133[0] = Long.TYPE;
            v133[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v116;
            v143[1] = "a";
            v143[2] = v141;
            v977 = InternalUtil.invokeMethodHandle();
            v977 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v977);
            v977 = sub_46EF4360ED20(a1, 44532, v149);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v978 = (int)(v19.booleanValue());
        if (((int)(NativeSupport.raw(44533, v977))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_136;
            }
            if (lookup == 0) {
                // goto LABEL_136;
            }
            v151 = Object.lookup();
            // goto LABEL_136;
            v204 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v205 = NativeSupport.raw(a1, 3, Class.class, 0);
            v204 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v205, 0, MethodHandles.Lookup.class);
            v204 = env;
            if (String.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v205, 1, String.class);
            v204 = env;
            if (MethodType.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v205, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_136;
            }
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // goto LABEL_136;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            v214 = env;
            if (self.findStatic == 0) {
                // goto LABEL_377;
            }
            NativeSupport.raw(a1, aBxes);
            v151.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (Boolean.class == 0) {
                // goto LABEL_136;
            }
            v220 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_378;
            }
            v985 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v204 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v222 = NativeSupport.raw(a1, 3, Class.class, 0);
            v204 = env;
            if (Object.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v222, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            v220 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_378;
            }
            v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v222[1] = v228;
            v222[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_136;
            }
            v232 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v204 = env;
            if (Object.class == 0) {
                // goto LABEL_376;
            }
            v234 = NativeSupport.raw(a1, 3, Object.class, 0, v222, v212);
            v234[0] = v151;
            v234[1] = "\u00e2";
            v234[2] = v232;
            if (InternalUtil.class == 0) {
                // goto LABEL_136;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_136;
            }
            v977 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_136;
            }
            v977 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v240 = NewGlobalRef(v977);
            v977 = sub_46EF4360ED20(a1, 44533, v240);
        }
        v23 = env;
        if (Object.class == 0) {
            // label LABEL_141:
            v155 = NativeSupport.raw(a1);
            // goto LABEL_142;
        }
        v24 = NativeSupport.raw(a1, 3, Object.class, 0);
        v24[0] = self;
        if (Long.class == 0) {
            // goto LABEL_140;
        }
        if (Long.class == 0) {
            // goto LABEL_140;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_140;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v31 = Long.valueOf();
        v24[2] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_140;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_140;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_140;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        // label LABEL_140:
        v155 = NativeSupport.exceptionOccurred();
        // label LABEL_142:
        v157 = env;
        if (Pl.class == 0) {
            // goto LABEL_285;
        }
        if ((NativeSupport.raw(a1, v155, Pl.class)) == 0) {
            // goto LABEL_1174;
        }
        // label LABEL_144:
        if (((int)(NativeSupport.raw(44548, v977))) == 0) {
            v171 = Object.lookup();
            return;
            v173 = new Class[3];
            v173[0] = MethodHandles.Lookup.class;
            v173[1] = String.class;
            v173[2] = MethodType.class;
            v180 = MethodType.methodType();
            return;
            v171.findStatic();
            return;
            v185 = new Class[3];
            v185[0] = Object.class;
            v185[1] = Long.TYPE;
            v185[2] = Long.TYPE;
            v194 = MethodType.methodType();
            v196 = new Object[3];
            v196[0] = v171;
            v196[1] = "a";
            v196[2] = v194;
            v977 = InternalUtil.invokeMethodHandle();
            v977 = InternalUtil.spreadOf();
            v202 = NewGlobalRef(v977);
            v977 = sub_46EF4360ED20(a1, 44548, v202);
        }
        v159 = new Object[3];
        v159[0] = v155;
        v164 = Long.valueOf();
        v159[1] = v164;
        v165 = Long.valueOf();
        v159[2] = v165;
        v169 = InternalUtil.invokeSpread();
        if (v169 == 0) {
            // goto LABEL_211;
        }
        // goto LABEL_155;
        v978 = (int)(v35.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (((int)v978) == 0) {
            // label LABEL_212:
            // label LABEL_213:
            // goto LABEL_214;
        }
        if (((int)(NativeSupport.raw(44539, v977))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_136;
            }
            if (lookup == 0) {
                // goto LABEL_136;
            }
            v260 = Object.lookup();
            // goto LABEL_136;
            v204 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v262 = NativeSupport.raw(a1, 3, Class.class, 0);
            v204 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
            v204 = env;
            if (String.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v262, 1, String.class);
            v204 = env;
            if (MethodType.class == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, v262, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_136;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // goto LABEL_136;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            v214 = env;
            if (self.findStatic == 0) {
                // goto LABEL_377;
            }
            v958 = NativeSupport.raw(a1, aBxes);
            v985 = v260.findStatic();
            // goto LABEL_136;
            v204 = env;
            if (Class.class == 0) {
                // goto LABEL_376;
            }
            v274 = NativeSupport.raw(a1, 2, Class.class, 0, v958, v269, MethodHandles.Lookup.class, v977);
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            v220 = env;
            v280 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v274[0] = v280;
            v274[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_136;
            }
            v283 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v204 = env;
            if (Object.class == 0) {
                // goto LABEL_376;
            }
            v285 = NativeSupport.raw(a1, 3, Object.class, 0, v274);
            v285[0] = v260;
            v285[1] = "a";
            v285[2] = v283;
            if (InternalUtil.class == 0) {
                // goto LABEL_136;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_136;
            }
            v977 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_136;
            }
            v977 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v291 = NewGlobalRef(v977);
            v977 = sub_46EF4360ED20(a1, 44539, v291);
            // goto LABEL_33;
            // label LABEL_378:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_137;
        }
        // label LABEL_33:
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        v38 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_140;
        }
        if (Long.class == 0) {
            // goto LABEL_140;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_140;
        }
        v44 = Long.valueOf();
        v38[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v45 = Long.valueOf();
        v38[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_140;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_140;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_140;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (((int)(NativeSupport.raw(44544, v977))) != 0) {
            // goto LABEL_45;
        }
        if (Object.class == 0) {
            // goto LABEL_136;
        }
        if (lookup == 0) {
            // goto LABEL_136;
        }
        v379 = Object.lookup();
        // goto LABEL_136;
        v204 = env;
        if (Class.class == 0) {
            // goto LABEL_376;
        }
        v381 = NativeSupport.raw(a1, 3, Class.class, 0);
        v204 = env;
        // label LABEL_376:
        v152 = NativeSupport.raw(a1);
        // goto LABEL_137;
        NativeSupport.raw(a1, v381, 2, v384);
        if (methodType == 0) {
            // goto LABEL_136;
        }
        v388 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        // goto LABEL_136;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_136;
        }
        v214 = env;
        if (self.findStatic == 0) {
            // label LABEL_377:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_137;
        }
        v960 = NativeSupport.raw(a1, aBxes);
        v985 = v379.findStatic();
        // goto LABEL_136;
        v204 = env;
        if (Class.class == 0) {
            // goto LABEL_376;
        }
        v393 = NativeSupport.raw(a1, 3, Class.class, 0, v960, v388, MethodHandles.Lookup.class);
        v204 = env;
        if (Object.class == 0) {
            // goto LABEL_376;
        }
        NativeSupport.raw(a1, v393, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_136:
            v152 = NativeSupport.exceptionOccurred();
            // label LABEL_137:
            v154 = env;
            if (Pl.class == 0) {
                // goto LABEL_1173;
            }
            if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                // goto LABEL_1174;
            }
            // goto LABEL_144;
        }
        v220 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_378;
        }
        v399 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v393[1] = v399;
        v393[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_136;
        }
        v403 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v204 = env;
        if (Object.class == 0) {
            // goto LABEL_376;
        }
        v405 = NativeSupport.raw(a1, 3, Object.class, 0, v393);
        v405[0] = v379;
        v405[1] = "\u00e2";
        v405[2] = v403;
        if (InternalUtil.class == 0) {
            // goto LABEL_136;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_136;
        }
        v977 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_136;
        }
        v977 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v411 = NewGlobalRef(v977);
        v977 = sub_46EF4360ED20(a1, 44544, v411);
        // label LABEL_45:
        v23 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        v51 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
        v51[0] = v49;
        if (Long.class == 0) {
            // goto LABEL_140;
        }
        if (Long.class == 0) {
            // goto LABEL_140;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_140;
        }
        v57 = Long.valueOf();
        v51[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v58 = Long.valueOf();
        v51[2] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_140;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_140;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_140;
        }
        v62 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (v62 == 0) {
            // goto LABEL_212;
        }
        v979 = v978;
        if (v978 != 0) {
            // goto LABEL_1047;
        }
        if (self == 0) {
            v64 = env;
            if (NullPointerException.class == 0) {
                v65 = NativeSupport.raw(a1);
                v413 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_1174;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    if ((v65 instanceof Pl) == 0) {
                        // goto LABEL_1174;
                    }
                    // label LABEL_1172:
                    // goto LABEL_65;
                }
                // label LABEL_531:
                // label LABEL_1014:
                if (((int)(NativeSupport.raw(44572, v977))) != 0) {
                    // goto LABEL_1102;
                }
                if (Object.class == 0) {
                    // goto LABEL_1165;
                }
                if (lookup == 0) {
                    // goto LABEL_1165;
                }
                v797 = Object.lookup();
                // goto LABEL_1165;
                v799 = env;
                if (Class.class == 0) {
                    // goto LABEL_1162;
                }
                v800 = NativeSupport.raw(a1, 3, Class.class, 0);
                v799 = env;
                // label LABEL_1162:
                v887 = NativeSupport.raw(a1);
                // goto LABEL_1169;
                NativeSupport.raw(a1, v800, 2, v803);
                if (methodType == 0) {
                    // goto LABEL_1165;
                }
                v807 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1165;
                }
                // goto LABEL_1165;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_1165;
                }
                v809 = env;
                if (self.findStatic == 0) {
                    v887 = NativeSupport.raw(a1);
                    // goto LABEL_1169;
                }
                v968 = NativeSupport.raw(a1, aBxes);
                v797.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1165;
                }
                v815 = env;
                v816 = NativeSupport.raw(a1, 3, Class.class, 0, v968, v807, MethodHandles.Lookup.class);
                v815 = env;
                NativeSupport.raw(a1, v816, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_1042;
                }
                v821 = env;
                if (Long.TYPE == 0) {
                    v834 = NativeSupport.raw(a1);
                    // goto LABEL_1099;
                }
                v823 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v816[1] = v823;
                v816[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_1042;
                }
                v826 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_1042;
                }
                v815 = env;
                v828 = NativeSupport.raw(a1, 3, Object.class, 0, v816);
                v828[0] = v797;
                v828[1] = "a";
                v828[2] = v826;
                // label LABEL_1042:
                v834 = NativeSupport.exceptionOccurred();
                // label LABEL_1099:
                if ((v834 instanceof Pl) == 0) {
                    Throw(v834);
                    return;
                }
                // label LABEL_65:
                if (((int)(NativeSupport.raw(44578, v977))) == 0) {
                    v70 = Object.lookup();
                    return;
                    v72 = new Class[3];
                    v72[0] = MethodHandles.Lookup.class;
                    v72[1] = String.class;
                    v72[2] = MethodType.class;
                    v79 = MethodType.methodType();
                    return;
                    v70.findStatic();
                    return;
                    v84 = new Class[3];
                    v84[0] = Object.class;
                    v84[1] = Long.TYPE;
                    v84[2] = Long.TYPE;
                    v93 = MethodType.methodType();
                    v95 = new Object[3];
                    v95[0] = v70;
                    v95[1] = "a";
                    v95[2] = v93;
                    v977 = InternalUtil.invokeMethodHandle();
                    v977 = InternalUtil.spreadOf();
                    v101 = NewGlobalRef(v977);
                    v977 = sub_46EF4360ED20(a1, 44578, v101);
                }
                v103 = new Object[3];
                v103[0] = v834;
                v108 = Long.valueOf();
                v103[1] = v108;
                v109 = Long.valueOf();
                v103[2] = v109;
                v113 = InternalUtil.invokeSpread();
                if (v113 == 0) {
                    // goto LABEL_211;
                }
                // goto LABEL_155;
                v890 = NewGlobalRef(v977);
                v977 = sub_46EF4360ED20(a1, 44572, v890);
                // label LABEL_1102:
                v799 = env;
                v892 = NativeSupport.raw(a1, 3, Object.class, 0);
                v892[0] = v113;
                v898 = Long.valueOf();
                v892[1] = v898;
                v899 = Long.valueOf();
                v892[2] = v899;
                v903 = InternalUtil.invokeSpread();
                if (v903 != 0) {
                    Throw();
                } else {
                    v951 = env;
                    if (NullPointerException.class == 0) {
                        v887 = NativeSupport.raw(a1);
                        // label LABEL_1169:
                        v154 = env;
                        v504 = NativeSupport.raw(a1, v887, Pl.class);
                        // label LABEL_1171:
                        if (v504 == 0) {
                            // goto LABEL_1174;
                        }
                        // goto LABEL_1172;
                        // label LABEL_1173:
                        NativeSupport.raw(a1);
                        // goto LABEL_1174;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_1165:
                v887 = NativeSupport.exceptionOccurred();
                // goto LABEL_1169;
                // goto LABEL_1162;
                v834 = NativeSupport.raw(a1);
                // goto LABEL_1099;
                v65 = NativeSupport.exceptionOccurred();
                // label LABEL_1097:
                // goto LABEL_1174;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
                // label LABEL_1043:
                NativeSupport.raw(a1);
                // goto LABEL_1097;
            }
        }
        if (hL.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            // goto LABEL_530;
        }
        if (self.o == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            // goto LABEL_530;
        }
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // label LABEL_63:
                if ((v65 instanceof Pl) != 0) {
                    // goto LABEL_65;
                }
                // label LABEL_1174:
                Throw(v65);
                return;
            }
            // label LABEL_1013:
            // goto LABEL_1014;
        }
        if (((int)(NativeSupport.raw(44553, v977))) == 0) {
            if (Object.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (lookup == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v419 = Object.lookup();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            v424 = env;
            if (Class.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v425 = NativeSupport.raw(a1, 3, Class.class, 0);
            v427 = env;
            if (MethodHandles.Lookup.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v425, 0, MethodHandles.Lookup.class);
            v429 = env;
            if (String.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v425, 1, String.class);
            v431 = env;
            if (MethodType.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v425, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v435 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            if (MethodHandles.Lookup.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v444 = env;
            if (self.findStatic == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v962 = NativeSupport.raw(a1, aBxes);
            v983 = v419.findStatic();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            v452 = env;
            if (Class.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v453 = NativeSupport.raw(a1, 2, Class.class, 0, v962, v435, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v457 = env;
            if (Long.TYPE == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v459 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v453[0] = v459;
            v453[1] = Long.TYPE;
            if (MethodType.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v462 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v470 = env;
            if (Object.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v471 = NativeSupport.raw(a1, 3, Object.class, 0, v453);
            v471[0] = v419;
            v471[1] = "\u00f2";
            v471[2] = v462;
            if (InternalUtil.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v977 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (InternalUtil.spreadOf == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v977 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v483 = NewGlobalRef(v977);
            v977 = sub_46EF4360ED20(a1, 44553, v483);
        }
        v485 = env;
        if (Object.class == 0) {
            v65 = NativeSupport.raw(a1);
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            // goto LABEL_530;
        }
        v486 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            // goto LABEL_530;
        }
        if (Long.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            // goto LABEL_530;
        }
        if (Long.valueOf == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            // goto LABEL_530;
        }
        v492 = Long.valueOf();
        v486[0] = v492;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v494 = Long.valueOf();
        v486[1] = v494;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            // label LABEL_530:
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                v504 = v65 instanceof Pl;
                // goto LABEL_1171;
            }
            // goto LABEL_531;
        }
        if (InternalUtil.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            // goto LABEL_530;
        }
        if (InternalUtil.invokeSpread == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v499 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (((int)(NativeSupport.raw(44557, v977))) == 0) {
            if (Object.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (lookup == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v506 = Object.lookup();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            v511 = env;
            if (Class.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v512 = NativeSupport.raw(a1, 3, Class.class, 0);
            v514 = env;
            if (MethodHandles.Lookup.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v512, 0, MethodHandles.Lookup.class);
            v516 = env;
            if (String.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v512, 1, String.class);
            v518 = env;
            if (MethodType.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v512, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v522 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            if (MethodHandles.Lookup.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v531 = env;
            if (self.findStatic == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v964 = NativeSupport.raw(a1, aBxes);
            v983 = v506.findStatic();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            v539 = env;
            if (Class.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v540 = NativeSupport.raw(a1, 3, Class.class, 0, v964, v522, MethodHandles.Lookup.class);
            v542 = env;
            if (Object.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v540, 0, Object.class);
            if (Long.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v546 = env;
            if (Long.TYPE == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v548 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v540[1] = v548;
            v540[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v551 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v560 = env;
            if (Object.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v561 = NativeSupport.raw(a1, 3, Object.class, 0, v540);
            v561[0] = v506;
            v561[1] = "\u00e2";
            v561[2] = v551;
            if (InternalUtil.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v977 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (InternalUtil.spreadOf == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v977 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v573 = NewGlobalRef(v977);
            v977 = sub_46EF4360ED20(a1, 44557, v573);
        }
        v575 = env;
        if (Object.class == 0) {
            v65 = NativeSupport.raw(a1);
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v576 = NativeSupport.raw(a1, 3, Object.class, 0, v486);
        v576[0] = v499;
        if (Long.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (Long.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (Long.valueOf == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v582 = Long.valueOf();
        v576[1] = v582;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v588 = Long.valueOf();
        v576[2] = v588;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.invokeSpread == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v593 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (((int)(NativeSupport.raw(44564, v977))) == 0) {
            if (Object.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (lookup == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v600 = Object.lookup();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            v605 = env;
            if (Class.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v606 = NativeSupport.raw(a1, 3, Class.class, 0);
            v608 = env;
            if (MethodHandles.Lookup.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v606, 0, MethodHandles.Lookup.class);
            v610 = env;
            if (String.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v606, 1, String.class);
            v612 = env;
            if (MethodType.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v606, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v616 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            if (MethodHandles.Lookup.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v625 = env;
            if (self.findStatic == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v966 = NativeSupport.raw(a1, aBxes);
            v983 = v600.findStatic();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            v633 = env;
            if (Class.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v634 = NativeSupport.raw(a1, 3, Class.class, 0, v966, v616, MethodHandles.Lookup.class);
            v636 = env;
            if (Object.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v634, 0, Object.class);
            if (Long.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v640 = env;
            if (Long.TYPE == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v642 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v634[1] = v642;
            v634[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v645 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v654 = env;
            if (Object.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v655 = NativeSupport.raw(a1, 3, Object.class, 0, v634);
            v655[0] = v600;
            v655[1] = "\u00e2";
            v655[2] = v645;
            if (InternalUtil.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v977 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (InternalUtil.spreadOf == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v977 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v667 = NewGlobalRef(v977);
            v977 = sub_46EF4360ED20(a1, 44564, v667);
        }
        v669 = env;
        if (Object.class == 0) {
            v65 = NativeSupport.raw(a1);
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v670 = NativeSupport.raw(a1, 3, Object.class, 0, v576);
        v670[0] = v593;
        if (Long.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (Long.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (Long.valueOf == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v676 = Long.valueOf();
        v670[1] = v676;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v682 = Long.valueOf();
        v670[2] = v682;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.invokeSpread == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v687 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (((int)(NativeSupport.raw(44565, v977))) == 0) {
            if (Object.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (lookup == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v694 = Object.lookup();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            v699 = env;
            if (Class.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v700 = NativeSupport.raw(a1, 3, Class.class, 0);
            v702 = env;
            if (MethodHandles.Lookup.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v700, 0, MethodHandles.Lookup.class);
            v704 = env;
            if (String.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v700, 1, String.class);
            v706 = env;
            if (MethodType.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v700, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v710 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
            if (MethodHandles.Lookup.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v719 = env;
            if (self.findStatic == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, aBxes);
            v983 = v694.findStatic();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (Boolean.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v729 = env;
            if (Boolean.TYPE == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v731 = env;
            if (Class.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v732 = NativeSupport.raw(a1, 4, Class.class, 0);
            v734 = env;
            if (Object.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            NativeSupport.raw(a1, v732, 0, Object.class);
            v732[1] = Object.class;
            if (Long.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v739 = env;
            if (Long.TYPE == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v741 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v732[2] = v741;
            v732[3] = Long.TYPE;
            if (MethodType.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v744 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v754 = env;
            if (Object.class == 0) {
                v65 = NativeSupport.raw(a1);
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v755 = NativeSupport.raw(a1, 3, Object.class, 0, v732, v710);
            v755[0] = v694;
            v755[1] = "\u00e2";
            v755[2] = v744;
            if (InternalUtil.class == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v977 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            if (InternalUtil.spreadOf == 0) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v977 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v65 = NativeSupport.exceptionOccurred();
                v67 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1043;
                }
                if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                    // goto LABEL_63;
                }
                // goto LABEL_1013;
            }
            v767 = NewGlobalRef(v977);
            v977 = sub_46EF4360ED20(a1, 44565, v767);
        }
        v769 = env;
        if (Object.class == 0) {
            v65 = NativeSupport.raw(a1);
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v770 = NativeSupport.raw(a1, 4, Object.class, 0, v670);
        v770[0] = v65;
        v770[1] = v687;
        if (Long.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (Long.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (Long.valueOf == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v776 = Long.valueOf();
        v770[2] = v776;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v782 = Long.valueOf();
        v770[3] = v782;
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (InternalUtil.invokeSpread == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v787 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (Boolean.class == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (self.booleanValue == 0) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        v978 = (int)(v787.booleanValue());
        if (NativeSupport.hasException()) {
            v65 = NativeSupport.exceptionOccurred();
            v67 = env;
            if (Pl.class == 0) {
                // goto LABEL_1043;
            }
            if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
                // goto LABEL_63;
            }
            // goto LABEL_1013;
        }
        if (((int)v978) == 0) {
            // goto LABEL_213;
        }
        // label LABEL_1047:
        if (self == 0) {
            v836 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_1094:
                v886 = NativeSupport.raw(a1);
                // goto LABEL_1118;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_1093;
            }
        }
        if (hL.class == 0) {
            // goto LABEL_1093;
        }
        if (self.J == 0) {
            // goto LABEL_1093;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_1093;
        }
        if (((int)(NativeSupport.raw(44582, v977))) != 0) {
            // goto LABEL_1082;
        }
        if (Object.class == 0) {
            // goto LABEL_1093;
        }
        if (lookup == 0) {
            // goto LABEL_1093;
        }
        v839 = Object.lookup();
        // goto LABEL_1093;
        v841 = env;
        if (Class.class == 0) {
            // goto LABEL_1117;
        }
        v842 = NativeSupport.raw(a1, 3, Class.class, 0);
        v841 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_1117;
        }
        NativeSupport.raw(a1, v842, 0, MethodHandles.Lookup.class);
        v841 = env;
        if (String.class == 0) {
            // goto LABEL_1117;
        }
        NativeSupport.raw(a1, v842, 1, String.class);
        v841 = env;
        if (MethodType.class == 0) {
            // goto LABEL_1117;
        }
        NativeSupport.raw(a1, v842, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_1093;
        }
        v849 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_1093;
        }
        // goto LABEL_1093;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_1093;
        }
        v851 = env;
        if (self.findStatic == 0) {
            v886 = NativeSupport.raw(a1);
            // goto LABEL_1118;
        }
        v970 = NativeSupport.raw(a1, aBxes);
        v983 = v839.findStatic();
        // goto LABEL_1093;
        v841 = env;
        // label LABEL_1117:
        v886 = NativeSupport.raw(a1);
        // label LABEL_1118:
        v154 = env;
        if ((NativeSupport.raw(a1, v886, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(44584, v977))) == 0) {
                v906 = Object.lookup();
                return;
                v908 = new Class[3];
                v908[0] = MethodHandles.Lookup.class;
                v908[1] = String.class;
                v908[2] = MethodType.class;
                v915 = MethodType.methodType();
                return;
                v906.findStatic();
                return;
                v920 = new Class[3];
                v920[0] = Object.class;
                v920[1] = Long.TYPE;
                v920[2] = Long.TYPE;
                v929 = MethodType.methodType();
                v931 = new Object[3];
                v931[0] = v906;
                v931[1] = "a";
                v931[2] = v929;
                v977 = InternalUtil.invokeMethodHandle();
                v977 = InternalUtil.spreadOf();
                v937 = NewGlobalRef(v977);
                v977 = sub_46EF4360ED20(a1, 44584, v937);
            }
            v939 = new Object[3];
            v939[0] = v886;
            v944 = Long.valueOf();
            v939[1] = v944;
            v945 = Long.valueOf();
            v939[2] = v945;
            v949 = InternalUtil.invokeSpread();
            if (v949 == 0) {
                // label LABEL_211:
                return;
            }
            // label LABEL_155:
            Throw();
            return;
        }
        // goto LABEL_1174;
        // goto LABEL_1173;
        NativeSupport.raw(a1, v855, 0, v856);
        if (Long.class == 0) {
            // label LABEL_1093:
            v886 = NativeSupport.exceptionOccurred();
            // goto LABEL_1118;
        }
        v836 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_1094;
        }
        v861 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v855[1] = v861;
        v855[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_1093;
        }
        v864 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_1093;
        }
        v841 = env;
        if (Object.class == 0) {
            // goto LABEL_1117;
        }
        v866 = NativeSupport.raw(a1, 3, Object.class, 0, v855);
        v866[0] = v839;
        v866[1] = "\u00e2";
        v866[2] = v864;
        if (InternalUtil.class == 0) {
            // goto LABEL_1093;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_1093;
        }
        v977 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_1093;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_1093;
        }
        v977 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_1093;
        }
        v872 = NewGlobalRef(v977);
        v977 = sub_46EF4360ED20(a1, 44582, v872);
        // label LABEL_1082:
        v841 = env;
        if (Object.class == 0) {
            // goto LABEL_1117;
        }
        v874 = NativeSupport.raw(a1, 3, Object.class, 0);
        v874[0] = v949;
        if (Long.class == 0) {
            // goto LABEL_1093;
        }
        if (Long.class == 0) {
            // goto LABEL_1093;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1093;
        }
        v880 = Long.valueOf();
        v874[1] = v880;
        if (NativeSupport.hasException()) {
            // goto LABEL_1093;
        }
        v881 = Long.valueOf();
        v874[2] = v881;
        if (NativeSupport.hasException()) {
            // goto LABEL_1093;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1093;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1093;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1093;
        }
        v885 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_1093;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_1093;
        }
        v242 = v885 == 0;
        // label LABEL_214:
        if (self == 0) {
            v293 = env;
            if (NullPointerException.class == 0) {
                v294 = NativeSupport.raw(a1);
                // label LABEL_270:
                v157 = env;
                if ((NativeSupport.raw(a1, v294, Pl.class)) == 0) {
                    // goto LABEL_1174;
                }
                if (((int)(NativeSupport.raw(44604, v977))) == 0) {
                    v309 = Object.lookup();
                    return;
                    v311 = new Class[3];
                    v311[0] = MethodHandles.Lookup.class;
                    v311[1] = String.class;
                    v311[2] = MethodType.class;
                    v318 = MethodType.methodType();
                    return;
                    v309.findStatic();
                    return;
                    v323 = new Class[3];
                    v323[0] = Object.class;
                    v323[1] = Long.TYPE;
                    v323[2] = Long.TYPE;
                    v332 = MethodType.methodType();
                    v334 = new Object[3];
                    v334[0] = v309;
                    v334[1] = "a";
                    v334[2] = v332;
                    v977 = InternalUtil.invokeMethodHandle();
                    v977 = InternalUtil.spreadOf();
                    v340 = NewGlobalRef(v977);
                    v977 = sub_46EF4360ED20(a1, 44604, v340);
                }
                v297 = new Object[3];
                v297[0] = v294;
                v302 = Long.valueOf();
                v297[1] = v302;
                v303 = Long.valueOf();
                v297[2] = v303;
                v307 = InternalUtil.invokeSpread();
                if (v307 != 0) {
                    // goto LABEL_155;
                }
                // label LABEL_283:
                // goto LABEL_211;
                // label LABEL_285:
                NativeSupport.raw(a1);
                // goto LABEL_1174;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_269;
            }
        }
        // label LABEL_269:
        v294 = NativeSupport.exceptionOccurred();
        // goto LABEL_270;
        if (v242) {
        }
        if (((int)(NativeSupport.raw(44606, v977))) == 0) {
            v343 = Object.lookup();
            return;
            v345 = new Class[3];
            v345[0] = MethodHandles.Lookup.class;
            v345[1] = String.class;
            v345[2] = MethodType.class;
            v352 = MethodType.methodType();
            return;
            v343.findStatic();
            v360 = new Class[3];
            v360[0] = Object.class;
            v360[1] = Long.TYPE;
            v360[2] = Long.TYPE;
            v369 = MethodType.methodType();
            v371 = new Object[3];
            v371[0] = v343;
            v371[1] = "\u00e2";
            v371[2] = v369;
            v977 = InternalUtil.invokeMethodHandle();
            v977 = InternalUtil.spreadOf();
            v377 = NewGlobalRef(v977);
            v977 = sub_46EF4360ED20(a1, 44606, v377);
        }
        v246 = new Object[3];
        v246[0] = self.I;
        v251 = Long.valueOf();
        v246[1] = v251;
        v252 = Long.valueOf();
        v246[2] = v252;
        v256 = InternalUtil.invokeSpread();
        v980 = v256.intValue();
        if (v307 != 0) {
            v307.T(&0);
            return;
        }
        // goto LABEL_283;
    }

    // native EA: 0x46ef3a483a50  ((La/JT;)V)
    // lift confidence: low
    public void F(JT arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v39;
            long v44;
            long v45;
            long v49;
            long v54;
            long v55;
            long v61;
            long v62;
            long v66;
            long v69;
            long v71;
            long v72;
            long v78;
            long v80;
            long v84;
            long v88;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v109;
            long v110;
            long v114;
            long v118;
            long v120;
            long v122;
            long v129;
            long v137;
            long v143;
            long v146;
            long v148;
            long v154;
            long v156;
            long v157;
            long v158;
            long v160;
            long v161;
            long v163;
            long v165;
            long v170;
            long v171;
            long v175;
            long v177;
            long v179;
            long v186;
            long v191;
            long v200;
            long v202;
            long v208;
            long v212;
            long v213;
            long v220;
            long v222;
            long v228;
            long v230;
            long v231;
            long v236;
            long v240;
            long v242;
            long v248;
            long v254;
            long v256;
            long v263;
            long v268;
            long v271;
            long v279;
            long v281;
            long v287;
            long v289;
            long v292;
            long v293;
            long v299;
            long v300;
            long v304;
            long v306;
            long v307;
            long v310;
            long v312;
            long v313;
            long v316;
            long v317;
            long v323;
            long v324;
            long v328;
            long v330;
            long v331;
            long v334;
            long v336;
            long v343;
            long v348;
            long v357;
            long v359;
            long v366;
            long v367;
            long v374;
            long v376;
            long v382;
            long v384;
            long v385;
            long v390;
            long v393;
            long v395;
            long v401;
            long v404;
            long v407;
            long v411;
            long v413;
            long v419;
            long v420;
            long v425;
            long v427;
            long v430;
            long v432;
            long v438;
            long v441;
            long v446;
            long v447;
            long v451;
            long v453;
            long v455;
            long v462;
            long v467;
            long v476;
            long v478;
            long v484;
            long v486;
            long v487;
            long v494;
            long v496;
            long v502;
            long v503;
            long v508;
            long v510;
            long v513;
            long v515;
            long v521;
            long v524;
            long v529;
            long v530;
            long v534;
            long v536;
            long v541;
            long v542;
            long v545;
            long v547;
            long v549;
            long v555;
            long v560;
            long v569;
            long v571;
            long v575;
            long v577;
            long v582;
            long v583;
            long v587;
            long v590;
            long v593;
            long v595;
            long v596;
            long v602;
            long v604;
            long v611;
            long v618;
            long v621;
            long v623;
            long v629;
            long v631;
            long v637;
            long v638;
            long v642;
            long v644;
            long v646;
            long v648;
            long v655;
            long v660;
            long v668;
            long v670;
            long v676;
            long v678;
            long v680;
            long v686;
            long v691;
            long v700;
            long v702;
            long v706;
            long v708;
            long v710;
            long v713;
            long v715;
            long v719;
            long v721;
            long v722;
            long v725;
            long v729;
            long v731;
            long v737;
            long v738;
            long v743;
            long v745;
            long v748;
            long v750;
            long v756;
            byte v757;
            long v761;
            long v763;
            long v769;
            long v774;
            long v783;
            long v785;
            long v791;
            long v793;
            long v798;
            long v799;
            long v803;
            long v805;
            long v807;
            long v814;
            long v819;
            long v827;
            long v829;
            long v835;
            long v837;
            long v842;
            long v843;
            long v847;
            long v858;
            long v860;
            long v872;
            long v876;
            long v877;
            long v879;
            long v881;
            long v883;
            long v891;
            long v897;
            long v899;
            long v902;
            long v908;
            long v910;
            long v914;
            long v916;
            long v918;
            long v925;
            long v933;
            long v943;
            long v945;
            long v949;
            long v951;
            long v956;
            long v957;
            long v961;
            long v963;
            long v965;
            long v971;
            long v972;
            long v976;
            long v978;
            long v980;
            long v982;
            long v984;
            long v991;
            long v996;
            long v1005;
            long v1007;
            long v1013;
            long v1015;
            long v1020;
            long v1021;
            long v1025;
            long v1027;
            long v1033;
            long v1036;
            long v1043;
            long v1048;
            long v1060;
            long v1061;
            long v1062;
            long v1066;
            long v1067;
            long v1068;
            long v1069;
            long v1070;

        v9 = hL.a ^ 0x5C68130327E7;
        if (((int)(NativeSupport.raw(44531, v1060))) == 0) {
            v120 = Object.lookup();
            return;
            v122 = new Class[3];
            v122[0] = MethodHandles.Lookup.class;
            v122[1] = String.class;
            v122[2] = MethodType.class;
            v129 = MethodType.methodType();
            v120.findStatic();
            v137 = new Class[2];
            v143 = GetStaticObjectField(Long.class);
            v137[0] = v143;
            v137[1] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v120;
            v148[1] = "a";
            v148[2] = v146;
            v1060 = InternalUtil.invokeMethodHandle();
            v1060 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v1060);
            v1060 = sub_46EF4360ED20(a1, 44531, v154);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v1061 = (int)(v21.booleanValue());
        v1069 = v1061;
        if (((int)(NativeSupport.raw(44535, v1060))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_139;
        }
        if (lookup == 0) {
            // goto LABEL_139;
        }
        v156 = Object.lookup();
        // goto LABEL_139;
        v212 = env;
        if (Class.class == 0) {
            // goto LABEL_214;
        }
        v213 = NativeSupport.raw(a1, 3, Class.class, 0);
        v212 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_214;
        }
        NativeSupport.raw(a1, v213, 0, MethodHandles.Lookup.class);
        v212 = env;
        if (String.class == 0) {
            // goto LABEL_214;
        }
        NativeSupport.raw(a1, v213, 1, String.class);
        v212 = env;
        if (MethodType.class == 0) {
            // goto LABEL_214;
        }
        NativeSupport.raw(a1, v213, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_139;
        }
        v220 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        // goto LABEL_139;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_139;
        }
        v222 = env;
        if (self.findStatic == 0) {
            v157 = NativeSupport.raw(a1);
            // goto LABEL_140;
        }
        NativeSupport.raw(a1, aBxes);
        v156.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (Boolean.class == 0) {
            // goto LABEL_139;
        }
        v228 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_247;
        }
        v1066 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v212 = env;
        // label LABEL_214:
        v157 = NativeSupport.raw(a1);
        // goto LABEL_140;
        NativeSupport.raw(a1, v230, 0, v231);
        if (Long.class == 0) {
            // goto LABEL_139;
        }
        v228 = env;
        if (Long.TYPE == 0) {
            // label LABEL_247:
            v157 = NativeSupport.raw(a1);
            // label LABEL_140:
            v160 = env;
            if (Pl.class == 0) {
                // goto LABEL_474;
            }
            if ((NativeSupport.raw(a1, v157, Pl.class)) == 0) {
                // goto LABEL_951;
            }
            // goto LABEL_147;
        }
        v236 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v230[1] = v236;
        v230[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_139;
        }
        v240 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v212 = env;
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        v242 = NativeSupport.raw(a1, 3, Object.class, 0, v230, v220);
        v242[0] = v156;
        v242[1] = "\u00e2";
        v242[2] = v240;
        if (InternalUtil.class == 0) {
            // goto LABEL_139;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_139;
        }
        v1060 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_139;
        }
        v1060 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v248 = NewGlobalRef(v1060);
        v1060 = sub_46EF4360ED20(a1, 44535, v248);
        // label LABEL_18:
        v24 = env;
        if (Object.class == 0) {
            v161 = NativeSupport.raw(a1);
            // goto LABEL_145;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = self;
        if (Long.class == 0) {
            // goto LABEL_143;
        }
        if (Long.class == 0) {
            // goto LABEL_143;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_143;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_143;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_143;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_143;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_139:
            v157 = NativeSupport.exceptionOccurred();
            // goto LABEL_140;
        }
        // label LABEL_143:
        v161 = NativeSupport.exceptionOccurred();
        // label LABEL_145:
        v163 = env;
        if (Pl.class == 0) {
            // goto LABEL_365;
        }
        if ((NativeSupport.raw(a1, v161, Pl.class)) == 0) {
            // goto LABEL_951;
        }
        // label LABEL_147:
        if (((int)(NativeSupport.raw(44538, v1060))) != 0) {
            // goto LABEL_148;
        }
        v177 = Object.lookup();
        return;
        v179 = new Class[3];
        v179[0] = MethodHandles.Lookup.class;
        v179[1] = String.class;
        v179[2] = MethodType.class;
        v186 = MethodType.methodType();
        return;
        v177.findStatic();
        return;
        v191 = new Class[3];
        v191[0] = Object.class;
        v191[1] = Long.TYPE;
        v191[2] = Long.TYPE;
        v200 = MethodType.methodType();
        v202 = new Object[3];
        v202[0] = v177;
        v202[1] = "a";
        v202[2] = v200;
        v1060 = InternalUtil.invokeMethodHandle();
        v1060 = InternalUtil.spreadOf();
        v208 = NewGlobalRef(v1060);
        // goto LABEL_187;
        v1061 = (int)(v36.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_139;
        }
        if (((int)v1061) == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(44540, v1060))) == 0) {
            v254 = Object.lookup();
            return;
            v256 = new Class[3];
            v256[0] = MethodHandles.Lookup.class;
            v256[1] = String.class;
            v256[2] = MethodType.class;
            v263 = MethodType.methodType();
            return;
            v254.findStatic();
            return;
            v268 = new Class[3];
            v271 = env;
            NativeSupport.raw(a1, v268, 0, Object.class);
            v268[1] = Long.TYPE;
            v268[2] = Long.TYPE;
            v279 = MethodType.methodType();
            v281 = new Object[3];
            v281[0] = v254;
            v281[1] = "\u00e2";
            v281[2] = v279;
            v1060 = InternalUtil.invokeMethodHandle();
            v1060 = InternalUtil.spreadOf();
            v287 = NewGlobalRef(v1060);
            v1060 = sub_46EF4360ED20(a1, 44540, v287);
        }
        v39 = new Object[3];
        v39[0] = arg0;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        v1062 = v1069;
        if (((int)v1069) == 0) {
            // goto LABEL_47;
        }
        if (CEs.class == 0) {
            v158 = NativeSupport.exceptionOccurred();
            v289 = env;
            if (Pl.class == 0) {
                // goto LABEL_690;
            }
            if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                if ((v158 instanceof Pl) == 0) {
                    // goto LABEL_951;
                }
                // goto LABEL_396;
            }
            if (((int)(NativeSupport.raw(44542, v1060))) != 0) {
                // label LABEL_251:
                v292 = env;
                v293 = NativeSupport.raw(a1, 3, Object.class, 0, v39);
                v293[0] = v158;
                v299 = Long.valueOf();
                v293[1] = v299;
                v300 = Long.valueOf();
                v293[2] = v300;
                v304 = InternalUtil.invokeSpread();
                if (v304 != 0) {
                    Throw();
                } else {
                    v708 = env;
                    if (NullPointerException.class == 0) {
                        v313 = NativeSupport.raw(a1);
                        // goto LABEL_394;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_281;
                // goto LABEL_393;
            }
            // label LABEL_281:
            v313 = NativeSupport.exceptionOccurred();
            // label LABEL_394:
            v160 = env;
            if (Pl.class == 0) {
                // goto LABEL_474;
            }
            if ((NativeSupport.raw(a1, v313, Pl.class)) == 0) {
                // goto LABEL_951;
            }
            // label LABEL_396:
            // goto LABEL_397;
            v292 = env;
            if (Class.class == 0) {
                // goto LABEL_393;
            }
            v404 = NativeSupport.raw(a1, 3, Class.class, 0);
            v292 = env;
            // label LABEL_393:
            v313 = NativeSupport.raw(a1);
            // goto LABEL_394;
            NativeSupport.raw(a1, v404, 2, v407);
            if (methodType == 0) {
                // goto LABEL_281;
            }
            v411 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_281;
            }
            // goto LABEL_281;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_281;
            }
            v413 = env;
            if (self.findStatic == 0) {
                v313 = NativeSupport.raw(a1);
                // goto LABEL_394;
            }
            v1033 = NativeSupport.raw(a1, aBxes);
            v1069 = v312.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_281;
            }
            if (Pl.class == 0) {
                // label LABEL_880:
                v158 = NativeSupport.exceptionOccurred();
                // goto LABEL_881;
            }
            v419 = env;
            v420 = NativeSupport.raw(a1, 3, Class.class, 0, v1033, v411);
            v419 = env;
            NativeSupport.raw(a1, v420, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_392;
            }
            v425 = env;
            if (Long.TYPE == 0) {
                v438 = NativeSupport.raw(a1);
                // goto LABEL_648;
            }
            v427 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v420[1] = v427;
            v420[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_392;
            }
            v430 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_392;
            }
            v419 = env;
            v432 = NativeSupport.raw(a1, 3, Object.class, 0, v420);
            v432[0] = v312;
            v432[1] = "a";
            v432[2] = v430;
            v1060 = InternalUtil.invokeMethodHandle();
            v1060 = InternalUtil.spreadOf();
            v713 = NewGlobalRef(v1060);
            v1060 = sub_46EF4360ED20(a1, 44542, v713);
            // goto LABEL_251;
            // label LABEL_392:
            v438 = NativeSupport.exceptionOccurred();
            // label LABEL_648:
            if ((v438 instanceof Pl) == 0) {
                // goto LABEL_901;
            }
            // label LABEL_397:
            if (((int)(NativeSupport.raw(44545, v1060))) == 0) {
                v453 = Object.lookup();
                return;
                v455 = new Class[3];
                v455[0] = MethodHandles.Lookup.class;
                v455[1] = String.class;
                v455[2] = MethodType.class;
                v462 = MethodType.methodType();
                return;
                v453.findStatic();
                return;
                v467 = new Class[3];
                v467[0] = Object.class;
                v467[1] = Long.TYPE;
                v467[2] = Long.TYPE;
                v476 = MethodType.methodType();
                v478 = new Object[3];
                v478[0] = v453;
                v478[1] = "a";
                v478[2] = v476;
                v1060 = InternalUtil.invokeMethodHandle();
                v1060 = InternalUtil.spreadOf();
                v484 = NewGlobalRef(v1060);
                v1060 = sub_46EF4360ED20(a1, 44545, v484);
            }
            v441 = new Object[3];
            v441[0] = v438;
            v446 = Long.valueOf();
            v441[1] = v446;
            v447 = Long.valueOf();
            v441[2] = v447;
            v451 = InternalUtil.invokeSpread();
            if (v451 != 0) {
                // label LABEL_949:
                Throw();
                return;
            }
            // label LABEL_953:
            return;
            v438 = NativeSupport.raw(a1);
            // goto LABEL_648;
        }
        if ((v451 == 0) || ((v451 instanceof CEs) == 0)) {
            // goto LABEL_477;
        }
        // label LABEL_47:
        if ((v49 instanceof CEs) == 0) {
            // label LABEL_217:
            // goto LABEL_953;
        }
        if (((int)(NativeSupport.raw(44546, v1060))) != 0) {
            // goto LABEL_50;
        }
        if (Object.class == 0) {
            // goto LABEL_268;
        }
        if (lookup == 0) {
            // goto LABEL_268;
        }
        v306 = Object.lookup();
        // goto LABEL_268;
        v366 = env;
        if (Class.class == 0) {
            // goto LABEL_367;
        }
        v367 = NativeSupport.raw(a1, 3, Class.class, 0);
        v366 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_367;
        }
        NativeSupport.raw(a1, v367, 0, MethodHandles.Lookup.class);
        v366 = env;
        if (String.class == 0) {
            // goto LABEL_367;
        }
        NativeSupport.raw(a1, v367, 1, String.class);
        v366 = env;
        if (MethodType.class == 0) {
            // goto LABEL_367;
        }
        NativeSupport.raw(a1, v367, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_268;
        }
        v374 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        // goto LABEL_268;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_268;
        }
        v376 = env;
        if (self.findStatic == 0) {
            v307 = NativeSupport.raw(a1);
            // goto LABEL_269;
        }
        NativeSupport.raw(a1, aBxes);
        v1066 = v306.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (Boolean.class == 0) {
            // goto LABEL_268;
        }
        v382 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_644;
        }
        v1067 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v366 = env;
        // label LABEL_367:
        v307 = NativeSupport.raw(a1);
        // goto LABEL_269;
        NativeSupport.raw(a1, v384, 0, v385);
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        v382 = env;
        if (Long.TYPE == 0) {
            // label LABEL_644:
            v307 = NativeSupport.raw(a1);
            // label LABEL_269:
            v160 = env;
            if (Pl.class == 0) {
                // goto LABEL_474;
            }
            if ((NativeSupport.raw(a1, v307, Pl.class)) == 0) {
                // goto LABEL_951;
            }
            // goto LABEL_284;
        }
        v390 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v384[1] = v390;
        v384[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_268;
        }
        v393 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v366 = env;
        if (Object.class == 0) {
            // goto LABEL_367;
        }
        v395 = NativeSupport.raw(a1, 3, Object.class, 0, v384, v374);
        v395[0] = v306;
        v395[1] = "a";
        v395[2] = v393;
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_268;
        }
        v1060 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_268;
        }
        v1060 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v401 = NewGlobalRef(v1060);
        v1060 = sub_46EF4360ED20(a1, 44546, v401);
        // label LABEL_50:
        v54 = env;
        if (Object.class == 0) {
            v158 = NativeSupport.raw(a1);
            v163 = env;
            if (Pl.class == 0) {
                // goto LABEL_365;
            }
            if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                // goto LABEL_951;
            }
            // label LABEL_284:
            if (((int)(NativeSupport.raw(44551, v1060))) != 0) {
                // label LABEL_285:
                v316 = env;
                v317 = NativeSupport.raw(a1, 3, Object.class, 0);
                v317[0] = v158;
                if (Long.class == 0) {
                    // goto LABEL_301;
                }
                if (Long.class == 0) {
                    // goto LABEL_301;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_301;
                }
                v323 = Long.valueOf();
                v317[1] = v323;
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                v324 = Long.valueOf();
                v317[2] = v324;
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_301;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_301;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_301;
                }
                v328 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_301;
                }
                if (v328 != 0) {
                    Throw();
                    // label LABEL_301:
                    v331 = NativeSupport.exceptionOccurred();
                    // goto LABEL_302;
                }
                v710 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_301;
                v331 = NativeSupport.raw(a1);
                // label LABEL_302:
                v310 = env;
                if ((NativeSupport.raw(a1, v331, Pl.class)) == 0) {
                    // goto LABEL_951;
                }
                // label LABEL_304:
                // label LABEL_305:
                if (((int)(NativeSupport.raw(44558, v1060))) != 0) {
                    // label LABEL_148:
                    v165 = new Object[3];
                    v165[0] = v331;
                    v170 = Long.valueOf();
                    v165[1] = v170;
                    v171 = Long.valueOf();
                    v165[2] = v171;
                    v175 = InternalUtil.invokeSpread();
                    if (v175 != 0) {
                        // goto LABEL_949;
                    }
                    // goto LABEL_217;
                }
                v334 = Object.lookup();
                return;
                v336 = new Class[3];
                v336[0] = MethodHandles.Lookup.class;
                v336[1] = String.class;
                v336[2] = MethodType.class;
                v343 = MethodType.methodType();
                return;
                v334.findStatic();
                return;
                v348 = new Class[3];
                v348[0] = Object.class;
                v348[1] = Long.TYPE;
                v348[2] = Long.TYPE;
                v357 = MethodType.methodType();
                v359 = new Object[3];
                v359[0] = v334;
                v359[1] = "a";
                v359[2] = v357;
                v1060 = InternalUtil.invokeMethodHandle();
                v1060 = InternalUtil.spreadOf();
                v208 = NewGlobalRef(v1060);
                // label LABEL_187:
                v1060 = sub_46EF4360ED20(a1, 44558, v208);
                // goto LABEL_148;
                // label LABEL_334:
                NativeSupport.raw(a1);
                // goto LABEL_951;
                v158 = NativeSupport.raw(a1);
                v163 = env;
                if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
                    // goto LABEL_951;
                }
                // goto LABEL_304;
                // label LABEL_365:
                NativeSupport.raw(a1);
                // goto LABEL_951;
            }
            if (Object.class == 0) {
                // goto LABEL_301;
            }
            if (lookup == 0) {
                // goto LABEL_301;
            }
            v330 = Object.lookup();
            // goto LABEL_301;
            v486 = env;
            v487 = NativeSupport.raw(a1, 3, Class.class, 0);
            v486 = env;
            NativeSupport.raw(a1, v487, 0, MethodHandles.Lookup.class);
            v486 = env;
            NativeSupport.raw(a1, v487, 1, String.class);
            v486 = env;
            NativeSupport.raw(a1, v487, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_301;
            }
            v494 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            // goto LABEL_301;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_301;
            }
            v496 = env;
            if (self.findStatic == 0) {
                v331 = NativeSupport.raw(a1);
                // goto LABEL_302;
            }
            v1036 = NativeSupport.raw(a1, aBxes);
            v330.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_301;
            }
            if (Pl.class == 0) {
                v158 = NativeSupport.exceptionOccurred();
                // goto LABEL_951;
            }
            v502 = env;
            v503 = NativeSupport.raw(a1, 3, Class.class, 0, v1036, v494);
            v502 = env;
            NativeSupport.raw(a1, v503, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_461;
            }
            v508 = env;
            if (Long.TYPE == 0) {
                v521 = NativeSupport.raw(a1);
                // label LABEL_654:
                if ((v521 instanceof Pl) != 0) {
                    // goto LABEL_305;
                }
                // goto LABEL_901;
            }
            v510 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v503[1] = v510;
            v503[2] = Long.TYPE;
            // label LABEL_461:
            // goto LABEL_654;
            v502 = env;
            v515 = NativeSupport.raw(a1, 3, Object.class, 0, v503);
            v515[0] = v330;
            v515[1] = "a";
            v515[2] = v513;
            v1060 = InternalUtil.invokeMethodHandle();
            v1060 = InternalUtil.spreadOf();
            v715 = NewGlobalRef(v1060);
            v1060 = sub_46EF4360ED20(a1, 44551, v715);
            // goto LABEL_285;
            // goto LABEL_461;
            v521 = NativeSupport.raw(a1);
            // goto LABEL_654;
            v331 = NativeSupport.raw(a1);
            // goto LABEL_302;
        }
        v55 = NativeSupport.raw(a1, 3, Object.class, 0, v39);
        v55[0] = v521;
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_275;
        }
        v61 = Long.valueOf();
        v55[1] = v61;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v62 = Long.valueOf();
        v55[2] = v62;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_275;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_275;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_275;
        }
        v66 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_268:
            v307 = NativeSupport.exceptionOccurred();
            // goto LABEL_269;
        }
        // label LABEL_275:
        v158 = NativeSupport.exceptionOccurred();
        v310 = env;
        if (Pl.class == 0) {
            // goto LABEL_334;
        }
        if ((NativeSupport.raw(a1, v158, Pl.class)) == 0) {
            // goto LABEL_951;
        }
        // goto LABEL_284;
        v1061 = (int)(v66.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (((int)v1069) != 0) {
            if (((int)v1061) == 0) {
                // goto LABEL_477;
            }
            if (((int)(NativeSupport.raw(44555, v1060))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_108;
                }
                if (lookup == 0) {
                    // goto LABEL_108;
                }
                v69 = Object.lookup();
                // goto LABEL_108;
                v71 = env;
                if (Class.class == 0) {
                    // goto LABEL_470;
                }
                v72 = NativeSupport.raw(a1, 3, Class.class, 0);
                v71 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
                v71 = env;
                if (String.class == 0) {
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, v72, 1, String.class);
                v71 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_470;
                }
                NativeSupport.raw(a1, v72, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_108;
                }
                v78 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                // goto LABEL_108;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_108;
                }
                v80 = env;
                if (self.findStatic == 0) {
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_471;
                }
                v1027 = NativeSupport.raw(a1, aBxes);
                v1066 = v69.findStatic();
                // goto LABEL_108;
                v71 = env;
                if (Class.class == 0) {
                    // goto LABEL_470;
                }
                v84 = NativeSupport.raw(a1, 2, Class.class, 0, v1027, v78);
                if (Long.class == 0) {
                    // label LABEL_108:
                    v118 = NativeSupport.exceptionOccurred();
                    // goto LABEL_471;
                }
                v88 = env;
                if (Long.TYPE == 0) {
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_471;
                }
                v90 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v84[0] = v90;
                v84[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_108;
                }
                v93 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                v71 = env;
                if (Object.class == 0) {
                    // label LABEL_470:
                    v118 = NativeSupport.raw(a1);
                    // label LABEL_471:
                    v160 = env;
                    if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                        // goto LABEL_951;
                    }
                    // goto LABEL_304;
                    // label LABEL_474:
                    NativeSupport.raw(a1);
                    // goto LABEL_951;
                }
                v95 = NativeSupport.raw(a1, 3, Object.class, 0, v84);
                v95[0] = v69;
                v95[1] = "\u00f2";
                v95[2] = v93;
                if (InternalUtil.class == 0) {
                    // goto LABEL_108;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_108;
                }
                v1060 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_108;
                }
                v1060 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_108;
                }
                v101 = NewGlobalRef(v1060);
                v1060 = sub_46EF4360ED20(a1, 44555, v101);
            }
            v71 = env;
            v103 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            if (Long.class == 0) {
                // goto LABEL_108;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_108;
            }
            v109 = Long.valueOf();
            v103[0] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            v110 = Long.valueOf();
            v103[1] = v110;
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_108;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_108;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_108;
            }
            v114 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            if (H5.class == 0) {
                // goto LABEL_108;
            }
            if (H5.class == 0) {
                // goto LABEL_108;
            }
            v71 = env;
            v1061 = NativeSupport.raw(a1, H5.class, H5.t, v114);
            if (NativeSupport.hasException()) {
                // goto LABEL_108;
            }
            // goto LABEL_476;
            // goto LABEL_470;
        }
        // label LABEL_476:
        if (((int)v1061) != 0) {
            return;
        }
        // label LABEL_477:
        if (((int)(NativeSupport.raw(44559, v1060))) == 0) {
            v646 = Object.lookup();
            return;
            v648 = new Class[3];
            v648[0] = MethodHandles.Lookup.class;
            v648[1] = String.class;
            v648[2] = MethodType.class;
            v655 = MethodType.methodType();
            return;
            v1066 = v646.findStatic();
            v660 = new Class[2];
            v660[0] = Long.TYPE;
            v660[1] = Long.TYPE;
            v668 = MethodType.methodType();
            v670 = new Object[3];
            v670[0] = v646;
            v670[1] = "\u00f2";
            v670[2] = v668;
            v1060 = InternalUtil.invokeMethodHandle();
            v1060 = InternalUtil.spreadOf();
            v676 = NewGlobalRef(v1060);
            v1060 = sub_46EF4360ED20(a1, 44559, v676);
        }
        v524 = new Object[2];
        v529 = Long.valueOf();
        v524[0] = v529;
        v530 = Long.valueOf();
        v524[1] = v530;
        v534 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44561, v1060))) == 0) {
            v678 = Object.lookup();
            return;
            v680 = new Class[3];
            v680[0] = MethodHandles.Lookup.class;
            v680[1] = String.class;
            v680[2] = MethodType.class;
            v686 = MethodType.methodType();
            return;
            v1066 = v678.findStatic();
            return;
            v691 = new Class[3];
            v691[0] = Object.class;
            v691[1] = Long.TYPE;
            v691[2] = Long.TYPE;
            v700 = MethodType.methodType();
            v702 = new Object[3];
            v702[0] = v678;
            v702[1] = "\u00e2";
            v702[2] = v700;
            v1060 = InternalUtil.invokeMethodHandle();
            v1060 = InternalUtil.spreadOf();
            v706 = NewGlobalRef(v1060);
            v1060 = sub_46EF4360ED20(a1, 44561, v706);
        }
        v536 = new Object[3];
        v536[0] = v534;
        v541 = Long.valueOf();
        v536[1] = v541;
        v542 = Long.valueOf();
        v536[2] = v542;
        v545 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44562, v1060))) == 0) {
            v547 = Object.lookup();
            return;
            v549 = new Class[3];
            v549[0] = MethodHandles.Lookup.class;
            v549[1] = String.class;
            v549[2] = MethodType.class;
            v555 = MethodType.methodType();
            return;
            v1067 = v547.findStatic();
            return;
            v560 = new Class[3];
            v560[0] = Object.class;
            v560[1] = Long.TYPE;
            v560[2] = Long.TYPE;
            v569 = MethodType.methodType();
            v571 = new Object[3];
            v571[0] = v547;
            v571[1] = "\u00e2";
            v571[2] = v569;
            v1060 = InternalUtil.invokeMethodHandle();
            v1060 = InternalUtil.spreadOf();
            v575 = NewGlobalRef(v1060);
            v1060 = sub_46EF4360ED20(a1, 44562, v575);
        }
        v577 = new Object[3];
        v577[0] = v545;
        v582 = Long.valueOf();
        v577[1] = v582;
        v583 = Long.valueOf();
        v577[2] = v583;
        v587 = InternalUtil.invokeSpread();
        v1062 = v1069;
        if (((int)v1069) == 0) {
            // goto LABEL_694;
        }
        if (self == 0) {
            v590 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_639;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_584;
            }
        }
        if (hL.class == 0) {
            // goto LABEL_584;
        }
        if (self.o == 0) {
            // goto LABEL_584;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        if (((int)(NativeSupport.raw(44566, v1060))) != 0) {
            // goto LABEL_571;
        }
        if (Object.class == 0) {
            // goto LABEL_584;
        }
        if (lookup == 0) {
            // goto LABEL_584;
        }
        v593 = Object.lookup();
        // goto LABEL_584;
        v595 = env;
        if (Class.class == 0) {
            // goto LABEL_658;
        }
        v596 = NativeSupport.raw(a1, 3, Class.class, 0);
        v595 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_658;
        }
        NativeSupport.raw(a1, v596, 0, MethodHandles.Lookup.class);
        v595 = env;
        if (String.class == 0) {
            // goto LABEL_658;
        }
        NativeSupport.raw(a1, v596, 1, String.class);
        v595 = env;
        if (MethodType.class == 0) {
            // goto LABEL_658;
        }
        NativeSupport.raw(a1, v596, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_584;
        }
        v602 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        // goto LABEL_584;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_584;
        }
        v604 = env;
        if (self.findStatic == 0) {
            v644 = NativeSupport.raw(a1);
            // goto LABEL_659;
        }
        NativeSupport.raw(a1, aBxes);
        v1066 = v593.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        if (Boolean.class == 0) {
            // goto LABEL_584;
        }
        v590 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_639:
            v644 = NativeSupport.raw(a1);
            // goto LABEL_659;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v595 = env;
        if (Class.class == 0) {
            // goto LABEL_658;
        }
        v611 = NativeSupport.raw(a1, 4, Class.class, 0);
        v595 = env;
        if (Object.class == 0) {
            // goto LABEL_658;
        }
        NativeSupport.raw(a1, v611, 0, Object.class);
        v611[1] = Object.class;
        if (Long.class == 0) {
            // label LABEL_584:
            v644 = NativeSupport.exceptionOccurred();
            // goto LABEL_659;
        }
        v590 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_639;
        }
        v618 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v611[2] = v618;
        v611[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_584;
        }
        v621 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        v595 = env;
        if (Object.class == 0) {
            // goto LABEL_658;
        }
        v623 = NativeSupport.raw(a1, 3, Object.class, 0, v611, v602);
        v623[0] = v593;
        v623[1] = "\u00e2";
        v623[2] = v621;
        if (InternalUtil.class == 0) {
            // goto LABEL_584;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_584;
        }
        v1060 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_584;
        }
        v1060 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        v629 = NewGlobalRef(v1060);
        v1060 = sub_46EF4360ED20(a1, 44566, v629);
        // label LABEL_571:
        v595 = env;
        if (Object.class == 0) {
            // label LABEL_658:
            v644 = NativeSupport.raw(a1);
            // label LABEL_659:
            v289 = env;
            if ((NativeSupport.raw(a1, v644, Pl.class)) == 0) {
                v757 = v644 instanceof Pl;
                // label LABEL_908:
                if (v757 != 0) {
                    // goto LABEL_910;
                }
                // label LABEL_951:
                Throw(v644);
                return;
            }
            if (((int)(NativeSupport.raw(44570, v1060))) != 0) {
                // label LABEL_887:
                v721 = env;
                v965 = NativeSupport.raw(a1, 3, Object.class, 0);
                v965[0] = v644;
                v971 = Long.valueOf();
                v965[1] = v971;
                v972 = Long.valueOf();
                v965[2] = v972;
                v976 = InternalUtil.invokeSpread();
                if (v976 != 0) {
                    Throw();
                } else {
                    v978 = env;
                    if (NullPointerException.class == 0) {
                        v961 = NativeSupport.raw(a1);
                        // goto LABEL_906;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_904;
                // goto LABEL_900;
            }
            if (Object.class == 0) {
                // goto LABEL_904;
            }
            if (lookup == 0) {
                // goto LABEL_904;
            }
            v719 = Object.lookup();
            // goto LABEL_904;
            v721 = env;
            if (Class.class == 0) {
                // goto LABEL_900;
            }
            v722 = NativeSupport.raw(a1, 3, Class.class, 0);
            v721 = env;
            // label LABEL_900:
            v961 = NativeSupport.raw(a1);
            // goto LABEL_906;
            NativeSupport.raw(a1, v722, 2, v725);
            if (methodType == 0) {
                // goto LABEL_904;
            }
            v729 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_904;
            }
            // goto LABEL_904;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_904;
            }
            v731 = env;
            if (self.findStatic == 0) {
                v961 = NativeSupport.raw(a1);
                // label LABEL_906:
                v980 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_951;
                }
                v757 = NativeSupport.raw(a1, v961, Pl.class);
                // goto LABEL_908;
            }
            v1043 = NativeSupport.raw(a1, aBxes);
            v719.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_904:
                v961 = NativeSupport.exceptionOccurred();
                // goto LABEL_906;
            }
            v737 = env;
            v738 = NativeSupport.raw(a1, 3, Class.class, 0, v1043, v729);
            v737 = env;
            NativeSupport.raw(a1, v738, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_689:
                v756 = NativeSupport.exceptionOccurred();
                // goto LABEL_884;
            }
            v743 = env;
            if (Long.TYPE == 0) {
                v756 = NativeSupport.raw(a1);
                // goto LABEL_884;
            }
            v745 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v738[1] = v745;
            v738[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_689;
            }
            v748 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_689;
            }
            v737 = env;
            v750 = NativeSupport.raw(a1, 3, Object.class, 0, v738);
            v750[0] = v719;
            v750[1] = "a";
            v750[2] = v748;
            if (InternalUtil.class == 0) {
                // goto LABEL_689;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_689;
            }
            v1060 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_689;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_689;
            }
            v1060 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_689;
            }
            v963 = NewGlobalRef(v1060);
            v1060 = sub_46EF4360ED20(a1, 44570, v963);
            // goto LABEL_887;
            v756 = NativeSupport.raw(a1);
            // label LABEL_884:
            if ((v756 instanceof Pl) != 0) {
                // label LABEL_910:
                if (((int)(NativeSupport.raw(44573, v1060))) == 0) {
                    v982 = Object.lookup();
                    return;
                    v984 = new Class[3];
                    v984[0] = MethodHandles.Lookup.class;
                    v984[1] = String.class;
                    v984[2] = MethodType.class;
                    v991 = MethodType.methodType();
                    return;
                    v982.findStatic();
                    return;
                    v996 = new Class[3];
                    v996[0] = Object.class;
                    v996[1] = Long.TYPE;
                    v996[2] = Long.TYPE;
                    v1005 = MethodType.methodType();
                    v1007 = new Object[3];
                    v1007[0] = v982;
                    v1007[1] = "a";
                    v1007[2] = v1005;
                    v1060 = InternalUtil.invokeMethodHandle();
                    v1060 = InternalUtil.spreadOf();
                    v1013 = NewGlobalRef(v1060);
                    v1060 = sub_46EF4360ED20(a1, 44573, v1013);
                }
                v1015 = new Object[3];
                v1015[0] = v756;
                v1020 = Long.valueOf();
                v1015[1] = v1020;
                v1021 = Long.valueOf();
                v1015[2] = v1021;
                v1025 = InternalUtil.invokeSpread();
                if (v1025 != 0) {
                    // goto LABEL_949;
                }
                // goto LABEL_953;
            }
            // label LABEL_901:
            Throw(v756);
            return;
            // goto LABEL_880;
            // label LABEL_690:
            NativeSupport.raw(a1);
            // label LABEL_881:
            // goto LABEL_951;
        }
        v631 = NativeSupport.raw(a1, 4, Object.class, 0);
        v631[0] = v1025;
        v631[1] = 0x569051472014418A;
        if (Long.class == 0) {
            // goto LABEL_584;
        }
        if (Long.class == 0) {
            // goto LABEL_584;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_584;
        }
        v637 = Long.valueOf();
        v631[2] = v637;
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        v638 = Long.valueOf();
        v631[3] = v638;
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_584;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_584;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_584;
        }
        v642 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        if (Boolean.class == 0) {
            // goto LABEL_584;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_584;
        }
        v1061 = (int)(v642.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_584;
        }
        if (((int)v1061) == 0) {
            return;
        }
        // label LABEL_694:
        if (((int)(NativeSupport.raw(44575, v1060))) == 0) {
            v761 = Object.lookup();
            return;
            v763 = new Class[3];
            v763[0] = MethodHandles.Lookup.class;
            v763[1] = String.class;
            v763[2] = MethodType.class;
            v769 = MethodType.methodType();
            return;
            v1066 = v761.findStatic();
            return;
            v774 = new Class[3];
            v774[0] = Object.class;
            v774[1] = Long.TYPE;
            v774[2] = Long.TYPE;
            v783 = MethodType.methodType();
            v785 = new Object[3];
            v785[0] = v761;
            v785[1] = "\u00e2";
            v785[2] = v783;
            v1060 = InternalUtil.invokeMethodHandle();
            v1060 = InternalUtil.spreadOf();
            v791 = NewGlobalRef(v1060);
            v1060 = sub_46EF4360ED20(a1, 44575, v791);
        }
        v793 = new Object[3];
        v793[0] = self.J;
        v798 = Long.valueOf();
        v793[1] = v798;
        v799 = Long.valueOf();
        v793[2] = v799;
        v803 = InternalUtil.invokeSpread();
        if (v803 != 0) {
            if (((int)(NativeSupport.raw(44581, v1060))) == 0) {
                v805 = Object.lookup();
                return;
                v807 = new Class[3];
                v807[0] = MethodHandles.Lookup.class;
                v807[1] = String.class;
                v807[2] = MethodType.class;
                v814 = MethodType.methodType();
                return;
                v1066 = v805.findStatic();
                return;
                v819 = new Class[2];
                v819[0] = Long.TYPE;
                v819[1] = Long.TYPE;
                v827 = MethodType.methodType();
                v829 = new Object[3];
                v829[0] = v805;
                v829[1] = "\u00f2";
                v829[2] = v827;
                v1060 = InternalUtil.invokeMethodHandle();
                v1060 = InternalUtil.spreadOf();
                v835 = NewGlobalRef(v1060);
                v1060 = sub_46EF4360ED20(a1, 44581, v835);
            }
            v837 = new Object[2];
            v842 = Long.valueOf();
            v837[0] = v842;
            v843 = Long.valueOf();
            v837[1] = v843;
            v847 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(44583, v1060))) == 0) {
                v1067 = Object.lookup();
                v858 = env;
                NativeSupport.raw(a1, Boolean.class);
                v860 = new Class[1];
                v860[0] = Object.class;
                v1070 = MethodType.methodType();
                v872 = new Class[1];
                v872[0] = C01.class;
                v1048 = (int)(((int)(v872 >>> 32)) >>> 32);
                v876 = MethodType.methodType();
                return;
                v1048 = 5;
                v877 = MethodHandleNatives.linkMethodHandleConstant();
                v879 = new Class[1];
                v879[0] = C01.class;
                v881 = MethodType.methodType();
                return;
                v883 = new Class[6];
                v883[0] = MethodHandles.Lookup.class;
                v883[1] = String.class;
                v883[2] = MethodType.class;
                v883[3] = MethodType.class;
                v883[4] = MethodHandle.class;
                v883[5] = MethodType.class;
                v891 = MethodType.methodType();
                return;
                v1067.findStatic();
                return;
                v897 = new Class[1];
                v897[0] = AC.class;
                v899 = MethodType.methodType();
                v902 = new Object[6];
                v902[0] = v1067;
                v902[1] = "test";
                v902[2] = v899;
                v902[3] = v1070;
                v902[4] = v877;
                v902[5] = v881;
                v1060 = InternalUtil.invokeMethodHandle();
                v1060 = InternalUtil.spreadOf();
                v908 = NewGlobalRef(v1060);
                v1060 = sub_46EF4360ED20(a1, 44583, v908);
            }
            v910 = new Object[1];
            v910[0] = self.I;
            v914 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(44585, v1060))) == 0) {
                v916 = Object.lookup();
                return;
                v918 = new Class[3];
                v918[0] = MethodHandles.Lookup.class;
                v918[1] = String.class;
                v918[2] = MethodType.class;
                v925 = MethodType.methodType();
                return;
                v1068 = v916.findStatic();
                v933 = new Class[6];
                v933[0] = Object.class;
                v933[1] = Object.class;
                v933[2] = Object.class;
                v933[3] = Object.class;
                v933[4] = Long.TYPE;
                v933[5] = Long.TYPE;
                v943 = MethodType.methodType();
                v945 = new Object[3];
                v945[0] = v916;
                v945[1] = "\u00e2";
                v945[2] = v943;
                v1060 = InternalUtil.invokeMethodHandle();
                v1060 = InternalUtil.spreadOf();
                v949 = NewGlobalRef(v1060);
                v1060 = sub_46EF4360ED20(a1, 44585, v949);
            }
            v951 = new Object[6];
            v951[0] = arg0;
            v951[1] = v847;
            v951[2] = v803;
            v951[3] = v914;
            v956 = Long.valueOf();
            v951[4] = v956;
            v957 = Long.valueOf();
            v951[5] = v957;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3a48f920  ((La/Pg;)Z)
    // lift confidence: low
    public boolean v(Pg arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v34;
            long v36;
            long v38;
            long v39;
            long v41;
            long v44;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v79;
            long v81;
            long v83;
            long v85;
            long v86;
            long v92;
            long v96;
            long v99;
            long v103;
            long v106;
            long v109;
            long v111;
            long v117;
            long v119;
            long v121;
            long v127;
            long v128;
            long v132;
            byte v134;
            long v135;
            long v137;
            long v139;
            long v140;
            long v146;
            long v147;
            long v151;
            long v153;
            long v154;
            long v156;
            long v159;
            long v160;
            long v166;
            long v167;
            long v171;
            long v173;
            long v174;
            long v176;
            byte v178;
            long v181;
            long v182;
            long v185;
            long v189;
            long v191;
            long v196;
            long v197;
            long v202;
            long v204;
            long v208;
            long v209;
            long v211;
            long v214;
            long v218;
            long v220;
            long v225;
            long v226;
            long v231;
            long v233;
            long v237;
            long v240;
            long v246;
            long v252;
            long v255;
            long v260;
            long v264;
            long v266;
            long v272;
            long v274;
            long v276;
            long v279;
            long v280;
            long v286;
            long v287;
            long v291;
            long v293;
            long v294;
            long v296;
            long v298;
            long v305;
            long v307;
            long v312;
            long v313;
            long v318;
            long v320;
            long v324;
            long v325;
            long v328;
            long v334;
            long v335;
            long v339;
            long v341;
            long v345;
            long v347;
            long v354;
            long v359;
            long v362;
            long v370;
            long v372;
            long v378;
            long v380;
            long v382;
            long v388;
            long v390;
            long v392;
            long v398;
            long v401;
            long v407;
            long v410;
            long v411;
            long v417;
            long v418;
            long v420;
            long v422;
            byte v424;
            long v426;
            long v429;
            long v431;
            long v432;
            long v438;
            long v440;
            long v446;
            long v448;
            long v449;
            long v455;
            long v458;
            long v460;
            long v466;
            long v468;
            long v470;
            long v476;
            long v477;
            long v481;
            byte v483;
            long v484;
            long v486;
            long v487;
            long v489;
            long v491;
            long v493;
            long v496;
            long v497;
            long v503;
            long v505;
            long v511;
            long v513;
            long v514;
            long v519;
            long v522;
            long v524;
            long v530;
            long v531;
            long v537;
            long v539;
            long v540;
            long v547;
            long v549;
            long v554;
            long v555;
            long v560;
            long v562;
            long v565;
            long v567;
            long v573;
            long v574;
            long v576;
            long v579;
            long v581;
            long v582;
            long v589;
            long v591;
            long v594;
            long v595;
            long v600;
            long v602;
            long v605;
            long v607;
            long v613;
            byte v614;
            long v615;
            long v617;
            long v619;
            long v625;
            long v626;
            long v630;
            long v632;
            long v633;
            long v635;
            long v638;
            long v644;
            long v645;
            long v650;
            long v653;
            long v655;
            long v662;
            long v667;
            long v676;
            long v678;
            long v684;
            long v686;
            long v691;
            long v692;
            long v697;
            long v700;
            long v702;
            long v709;
            long v714;
            long v723;
            long v725;
            long v731;
            long v733;
            long v738;
            long v739;
            long v745;
            long v746;
            long v748;
            long v751;
            long v756;
            long v758;
            long v767;
            long v768;
            long v769;
            long v770;
            long v771;

        if (((int)(NativeSupport.raw(44586, v767))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v41.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v41;
            v70[1] = "a";
            v70[2] = v68;
            v767 = InternalUtil.invokeMethodHandle();
            v767 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v767);
            v767 = sub_46EF4360ED20(a1, 44586, v76);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (((int)(NativeSupport.raw(44587, v767))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v78 = Object.lookup();
            // goto LABEL_59;
            v85 = env;
            if (Class.class == 0) {
                // goto LABEL_223;
            }
            v86 = NativeSupport.raw(a1, 3, Class.class, 0);
            v85 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v85 = env;
            if (String.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, v86, 1, String.class);
            v85 = env;
            if (MethodType.class == 0) {
                // goto LABEL_223;
            }
            NativeSupport.raw(a1, v86, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v92 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (hL.class == 0) {
                // goto LABEL_59;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v96 = env;
            if (self.findStatic == 0) {
                // goto LABEL_224;
            }
            v745 = NativeSupport.raw(a1, aBxes);
            v769 = v78.findStatic();
            // goto LABEL_59;
            v85 = env;
            if (Class.class == 0) {
                // goto LABEL_223;
            }
            v99 = NativeSupport.raw(a1, 2, Class.class, 0, v745, v92, MethodHandles.Lookup.class, v767);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v103 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_324;
            }
            v106 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v99[0] = v106;
            v99[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v85 = env;
            if (Object.class == 0) {
                // goto LABEL_223;
            }
            v111 = NativeSupport.raw(a1, 3, Object.class, 0, v99);
            v111[0] = v78;
            v111[1] = "\u00f2";
            v111[2] = v109;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v767 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v767 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v117 = NewGlobalRef(v767);
            v767 = sub_46EF4360ED20(a1, 44587, v117);
        }
        v24 = env;
        if (Object.class == 0) {
            v79 = NativeSupport.raw(a1);
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_289;
            }
            if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                // goto LABEL_290;
            }
            // goto LABEL_111;
        }
        v25 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_108;
        }
        v31 = Long.valueOf();
        v25[0] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v32 = Long.valueOf();
        v25[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        // label LABEL_108:
        v135 = NativeSupport.exceptionOccurred();
        // label LABEL_109:
        v137 = env;
        if (Pl.class == 0) {
            // goto LABEL_691;
        }
        if ((NativeSupport.raw(a1, v135, Pl.class)) == 0) {
            // goto LABEL_692;
        }
        // label LABEL_111:
        if (((int)(NativeSupport.raw(44592, v767))) != 0) {
            // label LABEL_112:
            v139 = env;
            v140 = NativeSupport.raw(a1, 3, Object.class, 0);
            v140[0] = v135;
            v146 = Long.valueOf();
            v140[1] = v146;
            v147 = Long.valueOf();
            v140[2] = v147;
            v151 = InternalUtil.invokeSpread();
            v153 = env;
            if (NativeSupport.hasException()) {
                v154 = NativeSupport.raw(a1);
                // label LABEL_127:
                v137 = env;
                if (Pl.class == 0) {
                    // goto LABEL_691;
                }
                if ((NativeSupport.raw(a1, v154, Pl.class)) == 0) {
                    // goto LABEL_692;
                }
                // goto LABEL_129;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v151 != 0) {
                    Throw(v151);
                } else {
                    v274 = env;
                    if (NullPointerException.class == 0) {
                        v154 = NativeSupport.raw(a1);
                        // goto LABEL_127;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_126:
            v154 = NativeSupport.exceptionOccurred();
            // goto LABEL_127;
            v79 = NativeSupport.raw(a1);
            v83 = env;
            if (Pl.class == 0) {
                // goto LABEL_289;
            }
            if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                // goto LABEL_290;
            }
            // label LABEL_129:
            if (((int)(NativeSupport.raw(44595, v767))) != 0) {
                // goto LABEL_130;
            }
            if (Object.class == 0) {
                // goto LABEL_235;
            }
            if (lookup == 0) {
                // goto LABEL_235;
            }
            v176 = Object.lookup();
            // goto LABEL_235;
            v159 = env;
            if (Class.class == 0) {
                // goto LABEL_190;
            }
            v211 = NativeSupport.raw(a1, 3, Class.class, 0);
            v159 = env;
            // label LABEL_190:
            v174 = NativeSupport.raw(a1);
            // goto LABEL_236;
            NativeSupport.raw(a1, v211, 2, v214);
            if (methodType == 0) {
                // goto LABEL_235;
            }
            v218 = Object.methodType();
            // goto LABEL_235;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_235;
            }
            v220 = env;
            if (self.findStatic == 0) {
                v174 = NativeSupport.raw(a1);
                // goto LABEL_236;
            }
            v748 = NativeSupport.raw(a1, aBxes);
            v176.findStatic();
            if (Pl.class == 0) {
                // goto LABEL_325;
            }
            v225 = env;
            v226 = NativeSupport.raw(a1, 3, Class.class, 0, v748, v218, MethodHandles.Lookup.class);
            v225 = env;
            NativeSupport.raw(a1, v226, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_351;
            }
            v231 = env;
            if (Long.TYPE == 0) {
                v390 = NativeSupport.raw(a1);
                // goto LABEL_352;
            }
            v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v226[1] = v233;
            v226[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_351;
            }
            v237 = Object.methodType();
            if (NativeSupport.hasException()) {
                // label LABEL_189:
                v79 = NativeSupport.exceptionOccurred();
                v178 = v79 instanceof Pl;
                // label LABEL_146:
                if (v178 != 0) {
                    // goto LABEL_238;
                }
                // goto LABEL_692;
            }
            v225 = env;
            v392 = NativeSupport.raw(a1, 3, Object.class, 0, v226);
            v392[0] = v176;
            v392[1] = "a";
            v392[2] = v237;
            v767 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_189;
            }
            v767 = InternalUtil.spreadOf();
            v398 = NewGlobalRef(v767);
            v767 = sub_46EF4360ED20(a1, 44595, v398);
            // label LABEL_130:
            v159 = env;
            v160 = NativeSupport.raw(a1, 3, Object.class, 0);
            v160[0] = v79;
            v166 = Long.valueOf();
            v160[1] = v166;
            v167 = Long.valueOf();
            v160[2] = v167;
            v171 = InternalUtil.invokeSpread();
            v173 = env;
            if (NativeSupport.hasException()) {
                v174 = NativeSupport.raw(a1);
                // label LABEL_236:
                v83 = env;
                if (Pl.class == 0) {
                    // goto LABEL_289;
                }
                if ((NativeSupport.raw(a1, v174, Pl.class)) == 0) {
                    // goto LABEL_290;
                }
                // goto LABEL_238;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v171 != 0) {
                    Throw(v171);
                } else {
                    v276 = env;
                    if (NullPointerException.class == 0) {
                        v174 = NativeSupport.raw(a1);
                        // goto LABEL_236;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_235:
            v174 = NativeSupport.exceptionOccurred();
            // goto LABEL_236;
            // goto LABEL_190;
            // goto LABEL_189;
            // label LABEL_351:
            v390 = NativeSupport.exceptionOccurred();
            // label LABEL_352:
            if ((v390 instanceof Pl) == 0) {
                // goto LABEL_290;
            }
            // goto LABEL_238;
            v390 = NativeSupport.raw(a1);
            // goto LABEL_352;
            v79 = NativeSupport.exceptionOccurred();
            v137 = env;
            v178 = NativeSupport.raw(a1, v79, Pl.class);
            // goto LABEL_146;
            // label LABEL_691:
            NativeSupport.raw(a1);
            // goto LABEL_692;
        }
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        if (lookup == 0) {
            // goto LABEL_126;
        }
        v156 = Object.lookup();
        // goto LABEL_126;
        v181 = env;
        if (Class.class == 0) {
            // goto LABEL_170;
        }
        v182 = NativeSupport.raw(a1, 3, Class.class, 0);
        v181 = env;
        // label LABEL_170:
        v154 = NativeSupport.raw(a1);
        // goto LABEL_127;
        NativeSupport.raw(a1, v182, 2, v185);
        if (methodType == 0) {
            // goto LABEL_126;
        }
        v189 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        // goto LABEL_126;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_126;
        }
        v191 = env;
        if (self.findStatic == 0) {
            v154 = NativeSupport.raw(a1);
            // goto LABEL_127;
        }
        v746 = NativeSupport.raw(a1, aBxes);
        v156.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_126;
        }
        v196 = env;
        v197 = NativeSupport.raw(a1, 3, Class.class, 0, v746, v189, MethodHandles.Lookup.class);
        v196 = env;
        NativeSupport.raw(a1, v197, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_169:
            v209 = NativeSupport.exceptionOccurred();
            // goto LABEL_340;
        }
        v202 = env;
        if (Long.TYPE == 0) {
            v209 = NativeSupport.raw(a1);
            // goto LABEL_340;
        }
        v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v197[1] = v204;
        v197[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_169;
        }
        v208 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_169;
        }
        v196 = env;
        v382 = NativeSupport.raw(a1, 3, Object.class, 0, v197);
        v382[0] = v156;
        v382[1] = "a";
        v382[2] = v208;
        v767 = InternalUtil.invokeMethodHandle();
        v767 = InternalUtil.spreadOf();
        v388 = NewGlobalRef(v767);
        v767 = sub_46EF4360ED20(a1, 44592, v388);
        // goto LABEL_112;
        // goto LABEL_169;
        v209 = NativeSupport.raw(a1);
        // label LABEL_340:
        if ((v209 instanceof Pl) == 0) {
            // goto LABEL_692;
        }
        // goto LABEL_129;
        // goto LABEL_513;
        v36 = v34.method();
        v38 = env;
        if (NativeSupport.hasException()) {
            v39 = NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (((int)(NativeSupport.raw(44590, v767))) != 0) {
            // label LABEL_92:
            v119 = env;
            if (Object.class == 0) {
                v135 = NativeSupport.raw(a1);
                // goto LABEL_109;
            }
            v121 = NativeSupport.raw(a1, 4, Object.class, 0, v25);
            v121[0] = arg0;
            v121[1] = v36;
            v127 = Long.valueOf();
            v121[2] = v127;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v128 = Long.valueOf();
            v121[3] = v128;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v132 = InternalUtil.invokeSpread();
            v134 = v132.booleanValue();
            if ((v22 != 0) || (v134 != 0)) {
                return false;
            }
            if (((int)(NativeSupport.raw(44597, v767))) != 0) {
                // goto LABEL_366;
            }
            if (Object.class == 0) {
                // goto LABEL_433;
            }
            if (lookup == 0) {
                // goto LABEL_433;
            }
            v486 = Object.lookup();
            // goto LABEL_433;
            v496 = env;
            if (Class.class == 0) {
                // goto LABEL_470;
            }
            v497 = NativeSupport.raw(a1, 3, Class.class, 0);
            v496 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, v497, 0, MethodHandles.Lookup.class);
            v496 = env;
            if (String.class == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, v497, 1, String.class);
            v496 = env;
            if (MethodType.class == 0) {
                // goto LABEL_470;
            }
            NativeSupport.raw(a1, v497, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_433;
            }
            v503 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_433;
            }
            // goto LABEL_433;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_433;
            }
            v505 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v769 = v486.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_433;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_433;
                }
                v511 = env;
                v770 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v496 = env;
                // label LABEL_470:
                v487 = NativeSupport.raw(a1);
                // goto LABEL_434;
                NativeSupport.raw(a1, v513, 0, v514);
                if (Long.class == 0) {
                    // goto LABEL_433;
                }
                v511 = env;
                v519 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v513[1] = v519;
                v513[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_433;
                }
                v522 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_433;
                }
                v496 = env;
                v524 = NativeSupport.raw(a1, 3, Object.class, 0, v513, v503);
                v524[0] = v486;
                v524[1] = "\u00e2";
                v524[2] = v522;
                if (InternalUtil.class == 0) {
                    // goto LABEL_433;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_433;
                }
                v767 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_433;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_433;
                }
                v767 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_433;
                }
                v530 = NewGlobalRef(v767);
                v767 = sub_46EF4360ED20(a1, 44597, v530);
                // label LABEL_366:
                v410 = env;
                if (Object.class == 0) {
                    v491 = NativeSupport.raw(a1);
                    // label LABEL_440:
                    v493 = env;
                    if ((NativeSupport.raw(a1, v491, Pl.class)) != 0) {
                        // goto LABEL_238;
                    }
                    if ((v491 instanceof Pl) != 0) {
                        // goto LABEL_276;
                    }
                    // label LABEL_692:
                    v341 = env;
                    // goto LABEL_693;
                    // goto LABEL_515;
                }
                v411 = NativeSupport.raw(a1, 3, Object.class, 0);
                v411[0] = self;
                if (Long.class == 0) {
                    // goto LABEL_438;
                }
                if (Long.class == 0) {
                    // goto LABEL_438;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_438;
                }
                v417 = Long.valueOf();
                v411[1] = v417;
                if (NativeSupport.hasException()) {
                    // goto LABEL_433;
                }
                v418 = Long.valueOf();
                v411[2] = v418;
                if (NativeSupport.hasException()) {
                    // goto LABEL_433;
                }
                // label LABEL_438:
                v491 = NativeSupport.exceptionOccurred();
                // goto LABEL_440;
                v422 = v420.method();
                v424 = v422.booleanValue();
                if (v424 == 0) {
                    return false;
                }
                if (self == 0) {
                    v426 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_471;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_429;
                    }
                }
                if (hL.class == 0) {
                    // goto LABEL_481;
                }
                v426 = env;
                v768 = NativeSupport.raw(a1, self, self.o);
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                if (((int)(NativeSupport.raw(44603, v767))) != 0) {
                    // label LABEL_416:
                    v468 = env;
                    if (Object.class == 0) {
                        v531 = NativeSupport.raw(a1);
                        // goto LABEL_482;
                    }
                    v470 = NativeSupport.raw(a1, 4, Object.class, 0);
                    v470[0] = v768;
                    v470[1] = arg0;
                    v476 = Long.valueOf();
                    v470[2] = v476;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_429;
                    }
                    v477 = Long.valueOf();
                    v470[3] = v477;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_429;
                    }
                    v481 = InternalUtil.invokeSpread();
                    v483 = v481.booleanValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_429;
                    }
                    if (v483 == 0) {
                        return false;
                    }
                    if (self == 0) {
                        v576 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_572;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_551;
                        }
                    }
                    if (hL.class == 0) {
                        // goto LABEL_598;
                    }
                    v576 = env;
                    v768 = NativeSupport.raw(a1, self, self.J);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_551;
                    }
                    if (((int)(NativeSupport.raw(44609, v767))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_598;
                        }
                        if (lookup == 0) {
                            // goto LABEL_598;
                        }
                        v579 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_551;
                        }
                        // goto LABEL_598;
                        v581 = env;
                        if (Class.class == 0) {
                            // goto LABEL_596;
                        }
                        v582 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v581 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_596;
                        }
                        NativeSupport.raw(a1, v582, 0, MethodHandles.Lookup.class);
                        v581 = env;
                        if (String.class == 0) {
                            // goto LABEL_596;
                        }
                        NativeSupport.raw(a1, v582, 1, String.class);
                        v581 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_596;
                        }
                        NativeSupport.raw(a1, v582, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_598;
                        }
                        v589 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_551;
                        }
                        // goto LABEL_598;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_551;
                        }
                        v591 = env;
                        if (self.findStatic == 0) {
                            v613 = NativeSupport.raw(a1);
                            // goto LABEL_576;
                        }
                        v758 = NativeSupport.raw(a1, aBxes);
                        v769 = v579.findStatic();
                        // goto LABEL_551;
                        v594 = env;
                        if (Class.class == 0) {
                            // goto LABEL_575;
                        }
                        v595 = NativeSupport.raw(a1, 3, Class.class, 0, v758, v589, MethodHandles.Lookup.class);
                        v594 = env;
                        if (Object.class == 0) {
                            // goto LABEL_575;
                        }
                        NativeSupport.raw(a1, v595, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_551;
                        }
                        v600 = env;
                        if (Long.TYPE == 0) {
                            v613 = NativeSupport.raw(a1);
                            // goto LABEL_576;
                        }
                        v602 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v595[1] = v602;
                        v595[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_551;
                        }
                        v605 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_551;
                        }
                        v594 = env;
                        if (Object.class == 0) {
                            // label LABEL_575:
                            v613 = NativeSupport.raw(a1);
                            // goto LABEL_576;
                        }
                        v607 = NativeSupport.raw(a1, 3, Object.class, 0, v595);
                        v607[0] = v579;
                        v607[1] = "\u00e2";
                        v607[2] = v605;
                        // label LABEL_551:
                        v613 = NativeSupport.exceptionOccurred();
                        // label LABEL_576:
                        v81 = env;
                        if (Pl.class == 0) {
                            // label LABEL_579:
                            NativeSupport.raw(a1);
                            // goto LABEL_580;
                        }
                        if ((NativeSupport.raw(a1, v613, Pl.class)) == 0) {
                            // goto LABEL_580;
                        }
                        // goto LABEL_601;
                        v635 = NewGlobalRef(v767);
                        v767 = sub_46EF4360ED20(a1, 44609, v635);
                    }
                    v581 = env;
                    v638 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v638[0] = v768;
                    v644 = Long.valueOf();
                    v638[1] = v644;
                    v645 = Long.valueOf();
                    v638[2] = v645;
                    InternalUtil.invokeSpread();
                    v650 = env;
                    if (NativeSupport.hasException()) {
                        v633 = NativeSupport.raw(a1);
                        // goto LABEL_599;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        return false;
                    }
                    // label LABEL_598:
                    v633 = NativeSupport.exceptionOccurred();
                    // goto LABEL_599;
                    // label LABEL_596:
                    v633 = NativeSupport.raw(a1);
                    // goto LABEL_599;
                    // label LABEL_572:
                    v633 = NativeSupport.raw(a1);
                    // label LABEL_599:
                    v137 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_691;
                    }
                    if ((NativeSupport.raw(a1, v633, Pl.class)) == 0) {
                        // goto LABEL_692;
                    }
                    // label LABEL_601:
                    if (((int)(NativeSupport.raw(44613, v767))) == 0) {
                        v653 = Object.lookup();
                        return false;
                        v655 = new Class[3];
                        v655[0] = MethodHandles.Lookup.class;
                        v655[1] = String.class;
                        v655[2] = MethodType.class;
                        v662 = MethodType.methodType();
                        return false;
                        v769 = v653.findStatic();
                        return false;
                        v667 = new Class[3];
                        v667[0] = Object.class;
                        v667[1] = Long.TYPE;
                        v667[2] = Long.TYPE;
                        v676 = MethodType.methodType();
                        v678 = new Object[3];
                        v678[0] = v653;
                        v678[1] = "a";
                        v678[2] = v676;
                        v767 = InternalUtil.invokeMethodHandle();
                        v767 = InternalUtil.spreadOf();
                        v684 = NewGlobalRef(v767);
                        v767 = sub_46EF4360ED20(a1, 44613, v684);
                    }
                    v686 = new Object[3];
                    v686[0] = v633;
                    v691 = Long.valueOf();
                    v686[1] = v691;
                    v692 = Long.valueOf();
                    v686[2] = v692;
                    v574 = InternalUtil.invokeSpread();
                    if (v574 != 0) {
                        // goto LABEL_514;
                    }
                    // goto LABEL_288;
                    // goto LABEL_481;
                    // label LABEL_429:
                    v484 = NativeSupport.exceptionOccurred();
                    // goto LABEL_475;
                    // label LABEL_481:
                    v531 = NativeSupport.exceptionOccurred();
                    // label LABEL_482:
                    v493 = env;
                    if ((NativeSupport.raw(a1, v531, Pl.class)) == 0) {
                        v614 = v531 instanceof Pl;
                        // goto LABEL_649;
                    }
                    // label LABEL_484:
                    if (((int)(NativeSupport.raw(44605, v767))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_644;
                        }
                        if (lookup == 0) {
                            // goto LABEL_644;
                        }
                        v537 = Object.lookup();
                        // goto LABEL_644;
                        v539 = env;
                        if (Class.class == 0) {
                            // goto LABEL_571;
                        }
                        v540 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v539 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_571;
                        }
                        NativeSupport.raw(a1, v540, 0, MethodHandles.Lookup.class);
                        v539 = env;
                        if (String.class == 0) {
                            // goto LABEL_571;
                        }
                        NativeSupport.raw(a1, v540, 1, String.class);
                        v539 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_571;
                        }
                        NativeSupport.raw(a1, v540, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_644;
                        }
                        v547 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_644;
                        }
                        // goto LABEL_644;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_644;
                        }
                        v549 = env;
                        if (self.findStatic == 0) {
                            v615 = NativeSupport.raw(a1);
                            // label LABEL_647:
                            v137 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_691;
                            }
                            v614 = NativeSupport.raw(a1, v615, Pl.class);
                            // goto LABEL_649;
                        }
                        v756 = NativeSupport.raw(a1, aBxes);
                        v769 = v537.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_644:
                            v615 = NativeSupport.exceptionOccurred();
                            // goto LABEL_647;
                        }
                        if (Pl.class == 0) {
                            // label LABEL_513:
                            v574 = NativeSupport.exceptionOccurred();
                            // label LABEL_514:
                            v341 = env;
                            // goto LABEL_693;
                        }
                        v554 = env;
                        if (Class.class == 0) {
                            // goto LABEL_557;
                        }
                        v555 = NativeSupport.raw(a1, 3, Class.class, 0, v756, v547, MethodHandles.Lookup.class);
                        v554 = env;
                        if (Object.class == 0) {
                            // goto LABEL_557;
                        }
                        NativeSupport.raw(a1, v555, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_512;
                        }
                        v560 = env;
                        if (Long.TYPE == 0) {
                            v573 = NativeSupport.raw(a1);
                            // goto LABEL_558;
                        }
                        v562 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v555[1] = v562;
                        v555[2] = Long.TYPE;
                        // label LABEL_512:
                        // label LABEL_558:
                        v614 = v573 instanceof Pl;
                        // label LABEL_649:
                        if (v614 == 0) {
                            // goto LABEL_692;
                        }
                        // goto LABEL_650;
                        v554 = env;
                        if (Object.class == 0) {
                            // label LABEL_557:
                            v573 = NativeSupport.raw(a1);
                            // goto LABEL_558;
                        }
                        v567 = NativeSupport.raw(a1, 3, Object.class, 0, v555);
                        v567[0] = v537;
                        v567[1] = "a";
                        v567[2] = v565;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_512;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_512;
                        }
                        v767 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_512;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_512;
                        }
                        v767 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_512;
                        }
                        v617 = NewGlobalRef(v767);
                        v767 = sub_46EF4360ED20(a1, 44605, v617);
                    }
                    v539 = env;
                    v619 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v619[0] = v531;
                    v625 = Long.valueOf();
                    v619[1] = v625;
                    v626 = Long.valueOf();
                    v619[2] = v626;
                    v630 = InternalUtil.invokeSpread();
                    v632 = env;
                    if (NativeSupport.hasException()) {
                        v615 = NativeSupport.raw(a1);
                        // goto LABEL_647;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v630 != 0) {
                            Throw(v630);
                        } else {
                            v697 = env;
                            if (NullPointerException.class == 0) {
                                v615 = NativeSupport.raw(a1);
                                // goto LABEL_647;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // goto LABEL_644;
                    // label LABEL_571:
                    v615 = NativeSupport.raw(a1);
                    // goto LABEL_647;
                    // label LABEL_515:
                    NativeSupport.raw(a1);
                    // goto LABEL_692;
                }
                if (Object.class == 0) {
                    // goto LABEL_429;
                }
                if (lookup == 0) {
                    // goto LABEL_429;
                }
                v429 = Object.lookup();
                // goto LABEL_429;
                v431 = env;
                if (Class.class == 0) {
                    // goto LABEL_474;
                }
                v432 = NativeSupport.raw(a1, 3, Class.class, 0);
                v431 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_474;
                }
                NativeSupport.raw(a1, v432, 0, MethodHandles.Lookup.class);
                v431 = env;
                if (String.class == 0) {
                    // goto LABEL_474;
                }
                NativeSupport.raw(a1, v432, 1, String.class);
                v431 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_474;
                }
                NativeSupport.raw(a1, v432, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_429;
                }
                v438 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                // goto LABEL_429;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_429;
                }
                v440 = env;
                if (self.findStatic == 0) {
                    v484 = NativeSupport.raw(a1);
                    // goto LABEL_475;
                }
                NativeSupport.raw(a1, aBxes);
                v769 = v429.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_429;
                }
                v446 = env;
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v431 = env;
                // label LABEL_474:
                v484 = NativeSupport.raw(a1);
                // label LABEL_475:
                v489 = env;
                if ((NativeSupport.raw(a1, v484, Pl.class)) == 0) {
                    if ((v484 instanceof Pl) == 0) {
                        // goto LABEL_580;
                    }
                    // label LABEL_650:
                    if (((int)(NativeSupport.raw(44608, v767))) == 0) {
                        v700 = Object.lookup();
                        return false;
                        v702 = new Class[3];
                        v702[0] = MethodHandles.Lookup.class;
                        v702[1] = String.class;
                        v702[2] = MethodType.class;
                        v709 = MethodType.methodType();
                        return false;
                        v769 = v700.findStatic();
                        return false;
                        v714 = new Class[3];
                        v714[0] = Object.class;
                        v714[1] = Long.TYPE;
                        v714[2] = Long.TYPE;
                        v723 = MethodType.methodType();
                        v725 = new Object[3];
                        v725[0] = v700;
                        v725[1] = "a";
                        v725[2] = v723;
                        v767 = InternalUtil.invokeMethodHandle();
                        v767 = InternalUtil.spreadOf();
                        v731 = NewGlobalRef(v767);
                        v767 = sub_46EF4360ED20(a1, 44608, v731);
                    }
                    v733 = new Object[3];
                    v733[0] = v484;
                    v738 = Long.valueOf();
                    v733[1] = v738;
                    v739 = Long.valueOf();
                    v733[2] = v739;
                    v574 = InternalUtil.invokeSpread();
                    if (v574 != 0) {
                        // goto LABEL_514;
                    }
                    // label LABEL_288:
                    return false;
                }
                // goto LABEL_484;
                // label LABEL_479:
                NativeSupport.raw(a1);
                // label LABEL_580:
                Throw(v484);
                return false;
                NativeSupport.raw(a1, v448, 0, v449);
                v448[1] = v449;
                if (Long.class == 0) {
                    // goto LABEL_429;
                }
                v446 = env;
                v455 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v448[2] = v455;
                v448[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_429;
                }
                v458 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                v431 = env;
                v460 = NativeSupport.raw(a1, 3, Object.class, 0, v448, v438);
                v460[0] = v429;
                v460[1] = "\u00e2";
                v460[2] = v458;
                if (InternalUtil.class == 0) {
                    // goto LABEL_429;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_429;
                }
                v767 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_429;
                }
                v767 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_429;
                }
                v466 = NewGlobalRef(v767);
                v767 = sub_46EF4360ED20(a1, 44603, v466);
                // goto LABEL_416;
                // goto LABEL_474;
                v484 = NativeSupport.raw(a1);
                // goto LABEL_475;
                // label LABEL_471:
                v531 = NativeSupport.raw(a1);
                // goto LABEL_482;
                // goto LABEL_433;
                // goto LABEL_438;
                // label LABEL_433:
                v487 = NativeSupport.exceptionOccurred();
                // goto LABEL_434;
                // goto LABEL_470;
                v487 = NativeSupport.raw(a1);
            } else {
                v487 = NativeSupport.raw(a1);
            }
            // label LABEL_434:
            v489 = env;
            if ((NativeSupport.raw(a1, v487, Pl.class)) == 0) {
                if ((v487 instanceof Pl) == 0) {
                    // goto LABEL_580;
                }
                // goto LABEL_276;
            }
            // label LABEL_238:
            if (((int)(NativeSupport.raw(44600, v767))) != 0) {
                // goto LABEL_239;
            }
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            if (lookup == 0) {
                // goto LABEL_253;
            }
            v296 = Object.lookup();
            // goto LABEL_253;
            v279 = env;
            if (Class.class == 0) {
                // goto LABEL_273;
            }
            v298 = NativeSupport.raw(a1, 3, Class.class, 0);
            v279 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v298, 0, MethodHandles.Lookup.class);
            v279 = env;
            if (String.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v298, 1, String.class);
            v279 = env;
            if (MethodType.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v298, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_253;
            }
            v305 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            // goto LABEL_253;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            v307 = env;
            if (self.findStatic == 0) {
                v294 = NativeSupport.raw(a1);
                // goto LABEL_274;
            }
            v751 = NativeSupport.raw(a1, aBxes);
            v296.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_253:
                v294 = NativeSupport.exceptionOccurred();
                // goto LABEL_274;
            }
            v312 = env;
            v313 = NativeSupport.raw(a1, 3, Class.class, 0, v751, v305, MethodHandles.Lookup.class);
            v312 = env;
            NativeSupport.raw(a1, v313, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_272:
                v325 = NativeSupport.exceptionOccurred();
                // goto LABEL_363;
            }
            v318 = env;
            if (Long.TYPE == 0) {
                v325 = NativeSupport.raw(a1);
                // goto LABEL_363;
            }
            v320 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v313[1] = v320;
            v313[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_272;
            }
            v324 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_272;
            }
            v312 = env;
            v401 = NativeSupport.raw(a1, 3, Object.class, 0, v313);
            v401[0] = v296;
            v401[1] = "a";
            v401[2] = v324;
            v767 = InternalUtil.invokeMethodHandle();
            v767 = InternalUtil.spreadOf();
            v407 = NewGlobalRef(v767);
            v767 = sub_46EF4360ED20(a1, 44600, v407);
            // label LABEL_239:
            v279 = env;
            v280 = NativeSupport.raw(a1, 3, Object.class, 0);
            v280[0] = v487;
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_253;
            }
            v286 = Long.valueOf();
            v280[1] = v286;
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v287 = Long.valueOf();
            v280[2] = v287;
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_253;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_253;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_253;
            }
            v291 = InternalUtil.invokeSpread();
            v293 = env;
            if (NativeSupport.hasException()) {
                v294 = NativeSupport.raw(a1);
                // goto LABEL_274;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_253;
            }
            if (v291 != 0) {
                Throw(v291);
                // goto LABEL_253;
            }
            v380 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_253;
            v294 = NativeSupport.raw(a1);
            // label LABEL_274:
            v83 = env;
            if ((NativeSupport.raw(a1, v294, Pl.class)) != 0) {
                // goto LABEL_276;
            }
            // label LABEL_290:
            v341 = env;
            // label LABEL_693:
            NativeSupport.raw(a1, v294);
            return false;
            // label LABEL_289:
            NativeSupport.raw(a1);
            // goto LABEL_290;
            // label LABEL_273:
            v294 = NativeSupport.raw(a1);
            // goto LABEL_274;
            // goto LABEL_272;
            v325 = NativeSupport.raw(a1);
            // label LABEL_363:
            if ((v325 instanceof Pl) == 0) {
                // goto LABEL_290;
            }
            // label LABEL_276:
            if (((int)(NativeSupport.raw(44602, v767))) == 0) {
                v345 = Object.lookup();
                return false;
                v347 = new Class[3];
                v347[0] = MethodHandles.Lookup.class;
                v347[1] = String.class;
                v347[2] = MethodType.class;
                v354 = MethodType.methodType();
                return false;
                v345.findStatic();
                return false;
                v359 = new Class[3];
                v362 = env;
                NativeSupport.raw(a1, v359, 0, Object.class);
                v359[1] = Long.TYPE;
                v359[2] = Long.TYPE;
                v370 = MethodType.methodType();
                v372 = new Object[3];
                v372[0] = v345;
                v372[1] = "a";
                v372[2] = v370;
                v767 = InternalUtil.invokeMethodHandle();
                v767 = InternalUtil.spreadOf();
                v378 = NewGlobalRef(v767);
                v767 = sub_46EF4360ED20(a1, 44602, v378);
            }
            v328 = new Object[3];
            v328[0] = v325;
            v334 = Long.valueOf();
            v328[1] = v334;
            v335 = Long.valueOf();
            v328[2] = v335;
            v339 = InternalUtil.invokeSpread();
            if (v339 == 0) {
                // goto LABEL_288;
            }
            // goto LABEL_326;
            // label LABEL_325:
            v339 = NativeSupport.exceptionOccurred();
            // label LABEL_326:
            v341 = env;
            // goto LABEL_693;
            // goto LABEL_479;
            // goto LABEL_59;
            // goto LABEL_108;
            // label LABEL_59:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_60;
            // goto LABEL_108;
        }
        if (Object.class == 0) {
            // goto LABEL_59;
        }
        if (lookup == 0) {
            // goto LABEL_59;
        }
        v768 = Object.lookup();
        // goto LABEL_59;
        v85 = env;
        if (Class.class == 0) {
            // goto LABEL_223;
        }
        v240 = NativeSupport.raw(a1, 3, Class.class, 0);
        v85 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v240, 0, MethodHandles.Lookup.class);
        v85 = env;
        if (String.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v240, 1, String.class);
        v85 = env;
        if (MethodType.class == 0) {
            // goto LABEL_223;
        }
        NativeSupport.raw(a1, v240, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_59;
        }
        v246 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        // goto LABEL_59;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_59;
        }
        v96 = env;
        NativeSupport.raw(a1, aBxes);
        v770 = v768.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (Boolean.class == 0) {
            // goto LABEL_59;
        }
        v103 = env;
        v771 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v85 = env;
        v252 = NativeSupport.raw(a1, 4, Class.class, 0);
        v85 = env;
        NativeSupport.raw(a1, v252, 0, Object.class);
        v255 = env;
        NativeSupport.raw(a1, v252, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        v103 = env;
        v260 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v252[2] = v260;
        v252[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_59;
        }
        v264 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v85 = env;
        v266 = NativeSupport.raw(a1, 3, Object.class, 0, v252, v246);
        v266[0] = v768;
        v266[1] = "\u00e2";
        v266[2] = v264;
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_59;
        }
        v767 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_59;
        }
        v767 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v272 = NewGlobalRef(v767);
        v767 = sub_46EF4360ED20(a1, 44590, v272);
        // goto LABEL_92;
        // goto LABEL_223;
        // goto LABEL_324;
        // label LABEL_223:
        v39 = NativeSupport.raw(a1);
        // goto LABEL_60;
        // label LABEL_324:
        v39 = NativeSupport.raw(a1);
        // label LABEL_60:
        v81 = env;
        if ((NativeSupport.raw(a1, v39, Pl.class)) == 0) {
            // goto LABEL_580;
        }
        // goto LABEL_111;
        // goto LABEL_579;
        // label LABEL_224:
        v39 = NativeSupport.raw(a1);
        // goto LABEL_60;
    }

    // native EA: 0x46ef3a4979c0  (()La/bc;)
    // lift confidence: high
    public bc B() {
            return self.J;
    }

    // native EA: 0x46ef3a497ac0  (()La/bA;)
    // lift confidence: high
    public bA z() {
            return self.o;
    }

    // native EA: 0x46ef3a497bc0  (()La/AC;)
    // lift confidence: high
    public AC H() {
            return self.I;
    }

    // native EA: 0x46ef3a497cc0  (()La/NJ;)
    // lift confidence: high
    public NJ O() {
            return self.p;
    }

    public static void o(boolean arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static boolean N() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    public static boolean M() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a497dc0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a497dd0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3E83;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hL.c == 0) {
            // goto LABEL_206;
        }
        v158 = hL.c.get(v9);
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
        if (hL.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hL.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hL.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hL.b, v40, 2);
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
        if (hL.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hL.d.get(v158);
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
            if (((int)(NativeSupport.raw(44607, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 44607, v119);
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
            if (((int)(NativeSupport.raw(44610, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 44610, v125);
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
                        if (((int)(NativeSupport.raw(44615, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x4C0068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 44615, v155);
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
            if (hL.class == 0) {
                // goto LABEL_185;
            }
            if (hL.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hL.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hL.class, hL.d);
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
        if (hL.c == 0) {
            // goto LABEL_206;
        }
        v158 = hL.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3a49a240  ((IJIIJ)I)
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

    // native EA: 0x46ef3a49a310  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hL.a(v73);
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

    // native EA: 0x46ef3a49af10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hL.class == 0) {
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
        if (((int)(NativeSupport.raw(44611, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 44611, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(44612, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 44612, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(44614, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 44614, v86);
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

    // native EA: 0x46ef3a49c180  ((JJ)I)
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
        if (hL.class == 0) {
            // goto LABEL_138;
        }
        if (hL.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hL.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hL.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hL.g[0] != 0) {
            // goto LABEL_7;
        }
        if (hL.class == 0) {
            // goto LABEL_138;
        }
        if (hL.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hL.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hL.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hL.f[0] != 0) && ((hL.f[0] instanceof String) != 0)) {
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
                    v62 = ((-40) + ((v5 >> 35) & 0x7F)) + ((((-40) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hL.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hL.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hL.f[0].toCharArray();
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
                        if (hL.class == 0) {
                            break;
                        }
                        if (hL.g == 0) {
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
                        if (hL.g == 0) {
                            // goto LABEL_135;
                        }
                        hL.g[(int)v6] = v50;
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

    // native EA: 0x46ef3a49d040  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v47;
            long v49;
            long v50;
            long v52;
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
            long v86;
            long v88;
            long v90;
            long v92;
            long v101;
            long v103;
            long v105;
            long v107;
            long v109;
            long v111;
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
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
            long v232;
            long v234;
            long v236;
            long v238;
            long v240;
            long v242;
            long v244;
            long v246;
            long v248;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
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
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            long v327;
            Object[] v416 = new Object[2];
            Object[] v418 = new Object[3];
            Object[] v420 = new Object[2];
            Object[] v421 = new Object[3];
            Object[] v423 = new Object[4];
            Object[] v425 = new Object[4];
            Object[] v427 = new Object[5];
            Object[] v430 = new Object[5];
            Object[] v433 = new Object[5];
            Object[] v436 = new Object[5];
            Object[] v439 = new Object[5];
            Object[] v442 = new Object[5];
            Object[] v445 = new Object[5];
            Object[] v448 = new Object[5];
            Object[] v451 = new Object[5];
            Object[] v454 = new Object[5];
            Object[] v457 = new Object[5];
            Object[] v460 = new Object[6];
            Object[] v462 = new Object[5];
            Object[] v464 = new Object[8];
            Object[] v497 = new Object[4];
            Object[] v498 = new Object[8];
            Object[] v500 = new Object[8];
            Object[] v502 = new Object[8];
            Object[] v504 = new Object[8];
            Object[] v506 = new Object[6];
            Object[] v507 = new Object[6];
            Object[] v508 = new Object[6];
            Object[] v509 = new Object[6];
            Object[] v510 = new Object[6];
            Object[] v511 = new Object[6];
            Object[] v512 = new Object[8];
            Object[] v513 = new Object[14];

        if (((int)(NativeSupport.raw(44616, v327))) != 0) {
            if (hL.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x7F007E004B0001);
            v327 = v31.intern();
            v33 = NewGlobalRef(v327);
            v327 = sub_46EF4360ED20(env, 44616, v33);
            if (hL.f != 0) {
                // label LABEL_7:
                hL.f[0] = v327;
                hL.f[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(44617, v326))) != 0) {
                    if (hL.g != 0) {
                        // label LABEL_17:
                        hL.g[1] = v326;
                        if (((int)(NativeSupport.raw(44618, v325))) != 0) {
                        } else {
                            __rdtsc();
                            v38 = NativeSupport.newString(&0x14000800270064);
                            v325 = v38.intern();
                            v40 = NewGlobalRef(v325);
                            v325 = sub_46EF4360ED20(env, 44618, v40);
                        }
                        hL.f[2] = v325;
                        if (((int)(NativeSupport.raw(44619, v324))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v41 = NativeSupport.newString(&0x5C003E005C0027);
                            v324 = v41.intern();
                            v43 = NewGlobalRef(v324);
                            v324 = sub_46EF4360ED20(env, 44619, v43);
                        }
                        hL.f[3] = v324;
                        if (((int)(NativeSupport.raw(44620, v323))) != 0) {
                        } else {
                            __rdtsc();
                            v44 = NativeSupport.newString(&0x10006300230028);
                            v323 = v44.intern();
                            v46 = NewGlobalRef(v323);
                            v323 = sub_46EF4360ED20(env, 44620, v46);
                        }
                        hL.f[4] = v323;
                        if (((int)(NativeSupport.raw(44621, v322))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v47 = NativeSupport.newString(stack);
                            v322 = v47.intern();
                            v49 = NewGlobalRef(v322);
                            v322 = sub_46EF4360ED20(env, 44621, v49);
                        }
                        hL.f[5] = v322;
                        if (((int)(NativeSupport.raw(44623, v321))) != 0) {
                        } else {
                            __rdtsc();
                            v50 = NativeSupport.newString(&0x2D002E00350028);
                            v321 = v50.intern();
                            v52 = NewGlobalRef(v321);
                            v321 = sub_46EF4360ED20(env, 44623, v52);
                        }
                        hL.f[6] = v321;
                        if (((int)(NativeSupport.raw(44624, v320))) != 0) {
                        } else {
                            __rdtsc();
                            v53 = NativeSupport.newString(&458809);
                            v320 = v53.intern();
                            v55 = NewGlobalRef(v320);
                            v320 = sub_46EF4360ED20(env, 44624, v55);
                        }
                        hL.f[7] = v320;
                        if (((int)(NativeSupport.raw(44625, v319))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v56 = NativeSupport.newString(stack);
                            v319 = v56.intern();
                            v58 = NewGlobalRef(v319);
                            v319 = sub_46EF4360ED20(env, 44625, v58);
                        }
                        hL.f[8] = v319;
                        if (((int)(NativeSupport.raw(44626, v318))) != 0) {
                        } else {
                            __rdtsc();
                            v59 = NativeSupport.newString(&0x21004100790017);
                            v318 = v59.intern();
                            v61 = NewGlobalRef(v318);
                            v318 = sub_46EF4360ED20(env, 44626, v61);
                        }
                        hL.f[9] = v318;
                        if (((int)(NativeSupport.raw(44628, v317))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x4C0059006B007A);
                            v317 = v62.intern();
                            v64 = NewGlobalRef(v317);
                            v317 = sub_46EF4360ED20(env, 44628, v64);
                        }
                        hL.f[10] = v317;
                        if (((int)(NativeSupport.raw(44629, v316))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x210063007B0047);
                            v316 = v65.intern();
                            v67 = NewGlobalRef(v316);
                            v316 = sub_46EF4360ED20(env, 44629, v67);
                        }
                        hL.f[11] = v316;
                        if (((int)(NativeSupport.raw(44635, v315))) != 0) {
                        } else {
                            __rdtsc();
                            v68 = NativeSupport.newString(&0x7700270020000D);
                            v315 = v68.intern();
                            v70 = NewGlobalRef(v315);
                            v315 = sub_46EF4360ED20(env, 44635, v70);
                        }
                        hL.f[12] = v315;
                        if (((int)(NativeSupport.raw(44636, v314))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&0x27000B00420056);
                            v314 = v71.intern();
                            v73 = NewGlobalRef(v314);
                            v314 = sub_46EF4360ED20(env, 44636, v73);
                        }
                        hL.f[13] = v314;
                        if (((int)(NativeSupport.raw(44637, v313))) != 0) {
                        } else {
                            __rdtsc();
                            v74 = NativeSupport.newString(&0x76003600210017);
                            v313 = v74.intern();
                            v76 = NewGlobalRef(v313);
                            v313 = sub_46EF4360ED20(env, 44637, v76);
                        }
                        hL.f[14] = v313;
                        if (((int)(NativeSupport.raw(44638, v312))) != 0) {
                        } else {
                            __rdtsc();
                            v77 = NativeSupport.newString(&0x340047006B0060);
                            v312 = v77.intern();
                            v79 = NewGlobalRef(v312);
                            v312 = sub_46EF4360ED20(env, 44638, v79);
                        }
                        hL.f[15] = v312;
                        if (((int)(NativeSupport.raw(44639, v311))) != 0) {
                        } else {
                            __rdtsc();
                            v80 = NativeSupport.newString(&0x5700640037004F);
                            v311 = v80.intern();
                            v82 = NewGlobalRef(v311);
                            v311 = sub_46EF4360ED20(env, 44639, v82);
                        }
                        hL.f[16] = v311;
                        if (((int)(NativeSupport.raw(44640, v310))) != 0) {
                        } else {
                            __rdtsc();
                            v83 = NativeSupport.newString(&0x22005000380043);
                            v310 = v83.intern();
                            v85 = NewGlobalRef(v310);
                            v310 = sub_46EF4360ED20(env, 44640, v85);
                        }
                        hL.f[17] = v310;
                        if (((int)(NativeSupport.raw(44643, v309))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v86 = NativeSupport.newString(&0x2A002C00460016);
                            v309 = v86.intern();
                            v88 = NewGlobalRef(v309);
                            v309 = sub_46EF4360ED20(env, 44643, v88);
                        }
                        hL.f[18] = v309;
                        if (((int)(NativeSupport.raw(44644, v308))) != 0) {
                        } else {
                            __rdtsc();
                            v90 = NativeSupport.newString(&0x610033006D0008);
                            v308 = v90.intern();
                            v92 = NewGlobalRef(v308);
                            v308 = sub_46EF4360ED20(env, 44644, v92);
                        }
                        hL.f[19] = v308;
                        hL.f[20] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(44645, v307))) == 0) {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v101 = NativeSupport.newString(stack);
                            v307 = v101.intern();
                            v103 = NewGlobalRef(v307);
                            v307 = sub_46EF4360ED20(env, 44645, v103);
                        }
                        if (hL.g != 0) {
                            hL.g[20] = v307;
                            if (((int)(NativeSupport.raw(44646, v306))) != 0) {
                            } else {
                                __rdtsc();
                                v105 = NativeSupport.newString(&0xC002800230011);
                                v306 = v105.intern();
                                v107 = NewGlobalRef(v306);
                                v306 = sub_46EF4360ED20(env, 44646, v107);
                            }
                            hL.f[21] = v306;
                            if (((int)(NativeSupport.raw(44650, v305))) != 0) {
                            } else {
                                __rdtsc();
                                __rdtsc();
                                v109 = NativeSupport.newString(&0xB007D005F0066);
                                v305 = v109.intern();
                                v111 = NewGlobalRef(v305);
                                v305 = sub_46EF4360ED20(env, 44650, v111);
                            }
                            hL.f[22] = v305;
                            hL.f[23] = Void.TYPE;
                            if (((int)(NativeSupport.raw(44652, v304))) == 0) {
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                __rdtsc();
                                v120 = NativeSupport.newString(stack);
                                v304 = v120.intern();
                                v122 = NewGlobalRef(v304);
                                v304 = sub_46EF4360ED20(env, 44652, v122);
                            }
                            if (hL.g != 0) {
                                hL.g[23] = v304;
                                if (((int)(NativeSupport.raw(44655, v303))) != 0) {
                                } else {
                                    __rdtsc();
                                    v124 = NativeSupport.newString(&5242987);
                                    v303 = v124.intern();
                                    v126 = NewGlobalRef(v303);
                                    v303 = sub_46EF4360ED20(env, 44655, v126);
                                }
                                hL.f[24] = v303;
                                if (((int)(NativeSupport.raw(44656, v302))) != 0) {
                                } else {
                                    __rdtsc();
                                    v128 = NativeSupport.newString(&0x460012001F0036);
                                    v302 = v128.intern();
                                    v130 = NewGlobalRef(v302);
                                    v302 = sub_46EF4360ED20(env, 44656, v130);
                                }
                                hL.f[25] = v302;
                                if (((int)(NativeSupport.raw(44660, v301))) != 0) {
                                } else {
                                    __rdtsc();
                                    v132 = NativeSupport.newString(&0x75003A0054004A);
                                    v301 = v132.intern();
                                    v134 = NewGlobalRef(v301);
                                    v301 = sub_46EF4360ED20(env, 44660, v134);
                                }
                                hL.f[26] = v301;
                                if (((int)(NativeSupport.raw(44661, v300))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v136 = NativeSupport.newString(stack);
                                    v300 = v136.intern();
                                    v138 = NewGlobalRef(v300);
                                    v300 = sub_46EF4360ED20(env, 44661, v138);
                                }
                                hL.f[27] = v300;
                                if (((int)(NativeSupport.raw(44664, v299))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v140 = NativeSupport.newString(stack);
                                    v299 = v140.intern();
                                    v142 = NewGlobalRef(v299);
                                    v299 = sub_46EF4360ED20(env, 44664, v142);
                                }
                                hL.f[28] = v299;
                                if (((int)(NativeSupport.raw(44665, v298))) != 0) {
                                } else {
                                    __rdtsc();
                                    v144 = NativeSupport.newString(&0x6C006C00130016);
                                    v298 = v144.intern();
                                    v146 = NewGlobalRef(v298);
                                    v298 = sub_46EF4360ED20(env, 44665, v146);
                                }
                                hL.f[29] = v298;
                                if (((int)(NativeSupport.raw(44667, v297))) != 0) {
                                } else {
                                    __rdtsc();
                                    v148 = NativeSupport.newString(&0x2F004500630060);
                                    v297 = v148.intern();
                                    v150 = NewGlobalRef(v297);
                                    v297 = sub_46EF4360ED20(env, 44667, v150);
                                }
                                hL.f[30] = v297;
                                if (((int)(NativeSupport.raw(44668, v296))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v152 = NativeSupport.newString(stack);
                                    v296 = v152.intern();
                                    v154 = NewGlobalRef(v296);
                                    v296 = sub_46EF4360ED20(env, 44668, v154);
                                }
                                hL.f[31] = v296;
                                if (((int)(NativeSupport.raw(44669, v295))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v156 = NativeSupport.newString(stack);
                                    v295 = v156.intern();
                                    v158 = NewGlobalRef(v295);
                                    v295 = sub_46EF4360ED20(env, 44669, v158);
                                }
                                hL.f[32] = v295;
                                if (((int)(NativeSupport.raw(44670, v294))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v160 = NativeSupport.newString(stack);
                                    v294 = v160.intern();
                                    v162 = NewGlobalRef(v294);
                                    v294 = sub_46EF4360ED20(env, 44670, v162);
                                }
                                hL.f[33] = v294;
                                if (((int)(NativeSupport.raw(44671, v293))) != 0) {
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
                                    v164 = NativeSupport.newString(stack);
                                    v293 = v164.intern();
                                    v166 = NewGlobalRef(v293);
                                    v293 = sub_46EF4360ED20(env, 44671, v166);
                                }
                                hL.f[34] = v293;
                                if (((int)(NativeSupport.raw(44672, v292))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v168 = NativeSupport.newString(stack);
                                    v292 = v168.intern();
                                    v170 = NewGlobalRef(v292);
                                    v292 = sub_46EF4360ED20(env, 44672, v170);
                                }
                                hL.f[35] = v292;
                                if (((int)(NativeSupport.raw(44673, v291))) != 0) {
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
                                    v172 = NativeSupport.newString(stack);
                                    v291 = v172.intern();
                                    v174 = NewGlobalRef(v291);
                                    v291 = sub_46EF4360ED20(env, 44673, v174);
                                }
                                hL.f[36] = v291;
                                if (((int)(NativeSupport.raw(44674, v290))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v176 = NativeSupport.newString(stack);
                                    v290 = v176.intern();
                                    v178 = NewGlobalRef(v290);
                                    v290 = sub_46EF4360ED20(env, 44674, v178);
                                }
                                hL.f[37] = v290;
                                if (((int)(NativeSupport.raw(44675, v289))) != 0) {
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
                                    v180 = NativeSupport.newString(&0x70022001D003E);
                                    v289 = v180.intern();
                                    v182 = NewGlobalRef(v289);
                                    v289 = sub_46EF4360ED20(env, 44675, v182);
                                }
                                hL.f[38] = v289;
                                if (((int)(NativeSupport.raw(44676, v288))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v184 = NativeSupport.newString(stack);
                                    v288 = v184.intern();
                                    v186 = NewGlobalRef(v288);
                                    v288 = sub_46EF4360ED20(env, 44676, v186);
                                }
                                hL.f[39] = v288;
                                if (((int)(NativeSupport.raw(44677, v287))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v188 = NativeSupport.newString(stack);
                                    v287 = v188.intern();
                                    v190 = NewGlobalRef(v287);
                                    v287 = sub_46EF4360ED20(env, 44677, v190);
                                }
                                hL.f[40] = v287;
                                if (((int)(NativeSupport.raw(44678, v286))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v192 = NativeSupport.newString(stack);
                                    v286 = v192.intern();
                                    v194 = NewGlobalRef(v286);
                                    v286 = sub_46EF4360ED20(env, 44678, v194);
                                }
                                hL.f[41] = v286;
                                if (((int)(NativeSupport.raw(44679, v285))) != 0) {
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
                                    v196 = NativeSupport.newString(&0x400017007F007F);
                                    v285 = v196.intern();
                                    v198 = NewGlobalRef(v285);
                                    v285 = sub_46EF4360ED20(env, 44679, v198);
                                }
                                hL.f[42] = v285;
                                if (((int)(NativeSupport.raw(44681, v284))) != 0) {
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
                                    v200 = NativeSupport.newString(&0x35003000110016);
                                    v284 = v200.intern();
                                    v202 = NewGlobalRef(v284);
                                    v284 = sub_46EF4360ED20(env, 44681, v202);
                                }
                                hL.f[43] = v284;
                                if (((int)(NativeSupport.raw(44682, v283))) != 0) {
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
                                    v204 = NativeSupport.newString(stack);
                                    v283 = v204.intern();
                                    v206 = NewGlobalRef(v283);
                                    v283 = sub_46EF4360ED20(env, 44682, v206);
                                }
                                hL.f[44] = v283;
                                if (((int)(NativeSupport.raw(44684, v282))) != 0) {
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
                                    v208 = NativeSupport.newString(stack);
                                    v282 = v208.intern();
                                    v210 = NewGlobalRef(v282);
                                    v282 = sub_46EF4360ED20(env, 44684, v210);
                                }
                                hL.f[45] = v282;
                                if (((int)(NativeSupport.raw(44686, v281))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v212 = NativeSupport.newString(stack);
                                    v281 = v212.intern();
                                    v214 = NewGlobalRef(v281);
                                    v281 = sub_46EF4360ED20(env, 44686, v214);
                                }
                                hL.f[46] = v281;
                                if (((int)(NativeSupport.raw(44687, v280))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v216 = NativeSupport.newString(stack);
                                    v280 = v216.intern();
                                    v218 = NewGlobalRef(v280);
                                    v280 = sub_46EF4360ED20(env, 44687, v218);
                                }
                                hL.f[47] = v280;
                                if (((int)(NativeSupport.raw(44688, v279))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v220 = NativeSupport.newString(stack);
                                    v279 = v220.intern();
                                    v222 = NewGlobalRef(v279);
                                    v279 = sub_46EF4360ED20(env, 44688, v222);
                                }
                                hL.f[48] = v279;
                                if (((int)(NativeSupport.raw(44689, v278))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v224 = NativeSupport.newString(stack);
                                    v278 = v224.intern();
                                    v226 = NewGlobalRef(v278);
                                    v278 = sub_46EF4360ED20(env, 44689, v226);
                                }
                                hL.f[49] = v278;
                                if (((int)(NativeSupport.raw(44690, v277))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v228 = NativeSupport.newString(stack);
                                    v277 = v228.intern();
                                    v230 = NewGlobalRef(v277);
                                    v277 = sub_46EF4360ED20(env, 44690, v230);
                                }
                                hL.f[50] = v277;
                                if (((int)(NativeSupport.raw(44692, v276))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v232 = NativeSupport.newString(stack);
                                    v276 = v232.intern();
                                    v234 = NewGlobalRef(v276);
                                    v276 = sub_46EF4360ED20(env, 44692, v234);
                                }
                                hL.f[51] = v276;
                                if (((int)(NativeSupport.raw(44693, v275))) != 0) {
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
                                    v236 = NativeSupport.newString(stack);
                                    v275 = v236.intern();
                                    v238 = NewGlobalRef(v275);
                                    v275 = sub_46EF4360ED20(env, 44693, v238);
                                }
                                hL.f[52] = v275;
                                if (((int)(NativeSupport.raw(44696, v274))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v240 = NativeSupport.newString(stack);
                                    v274 = v240.intern();
                                    v242 = NewGlobalRef(v274);
                                    v274 = sub_46EF4360ED20(env, 44696, v242);
                                }
                                hL.f[53] = v274;
                                if (((int)(NativeSupport.raw(44699, v273))) != 0) {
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
                                    v244 = NativeSupport.newString(stack);
                                    v273 = v244.intern();
                                    v246 = NewGlobalRef(v273);
                                    v273 = sub_46EF4360ED20(env, 44699, v246);
                                }
                                hL.f[54] = v273;
                                if (((int)(NativeSupport.raw(44705, v272))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v248 = NativeSupport.newString(stack);
                                    v272 = v248.intern();
                                    v250 = NewGlobalRef(v272);
                                    v272 = sub_46EF4360ED20(env, 44705, v250);
                                }
                                hL.f[55] = v272;
                                if (((int)(NativeSupport.raw(44707, v271))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v252 = NativeSupport.newString(stack);
                                    v271 = v252.intern();
                                    v254 = NewGlobalRef(v271);
                                    v271 = sub_46EF4360ED20(env, 44707, v254);
                                }
                                hL.f[56] = v271;
                                if (((int)(NativeSupport.raw(44709, v270))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v256 = NativeSupport.newString(stack);
                                    v270 = v256.intern();
                                    v258 = NewGlobalRef(v270);
                                    v270 = sub_46EF4360ED20(env, 44709, v258);
                                }
                                hL.f[57] = v270;
                                if (((int)(NativeSupport.raw(44714, v269))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v260 = NativeSupport.newString(stack);
                                    v269 = v260.intern();
                                    v262 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(env, 44714, v262);
                                }
                                hL.f[58] = v269;
                                if (((int)(NativeSupport.raw(44715, v268))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v264 = NativeSupport.newString(stack);
                                    v268 = v264.intern();
                                    v266 = NewGlobalRef(v268);
                                    v268 = sub_46EF4360ED20(env, 44715, v266);
                                }
                                hL.f[59] = v268;
                                return;
                            }
        }
                        // label LABEL_203:
                        return;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v35 = NativeSupport.newString(stack);
                    v326 = v35.intern();
                    v37 = NewGlobalRef(v326);
                    v326 = sub_46EF4360ED20(env, 44617, v37);
                    if (hL.g != 0) {
                        // goto LABEL_17;
                    }
                }
                // goto LABEL_203;
            }
        }
        // goto LABEL_203;
    }

    // native EA: 0x46ef3a4a3040  ((JJ)Ljava/lang/Class;)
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

        v53 = hL.a(arg0);
        v54 = v53;
        if (hL.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hL.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hL.f[0] == 0) || (v15 = hL.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hL.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hL.class == 0) {
            // goto LABEL_41;
        }
        if (hL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hL.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hL.class, hL.g);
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
        if (hL.class == 0) {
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
        if (hL.class == 0) {
            // goto LABEL_41;
        }
        if (hL.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hL.class, hL.f);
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

    // native EA: 0x46ef3a4a3820  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3a4a3ca0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hL.class == 0) {
            // goto LABEL_4;
        }
        if (hL.a == 0) {
            // goto LABEL_4;
        }
        v30 = hL.a(arg0);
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
                if (hL.class == 0) {
                    // goto LABEL_4;
                }
                if (hL.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hL.b(v30);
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

    // native EA: 0x46ef3a4a4080  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hL.class == 0) {
            // goto LABEL_4;
        }
        if (hL.a == 0) {
            // goto LABEL_4;
        }
        v150 = hL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hL.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hL.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hL.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hL.f[0] != 0) {
            v16 = hL.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hL.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hL.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hL.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hL.g[0] != 0) {
                        v150 = hL.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hL.g[0] != 0) {
                            v150 = hL.g[0].substring(v151);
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
                            if (hL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hL.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hL.b(v150);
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
                            if (hL.g[0] != 0) {
                                v150 = hL.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hL.g[0] != 0) {
                                    v150 = hL.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hL.g[0] != 0) {
                                        v150 = hL.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hL.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hL.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hL.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hL.f == 0) {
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
                                                if (hL.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hL.f[(int)v151] = v124;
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
                                                        if (hL.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hL.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hL.b(v150);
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
                                            if (hL.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hL.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(44622, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 44622, v94);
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
                                                if (((int)(NativeSupport.raw(44627, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 44627, v148);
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
                                            if (hL.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hL.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hL.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hL.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hL.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hL.b(&0x7FA3D503ADB2B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hL.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hL.class == 0) {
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
        v108 = hL.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hL.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hL.f[0].getKey();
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

    // native EA: 0x46ef3a4a6060  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3a4a67e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hL.class == 0) {
            // goto LABEL_4;
        }
        if (hL.a == 0) {
            // goto LABEL_4;
        }
        v37 = hL.a(arg0);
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
                if (hL.class == 0) {
                    // goto LABEL_4;
                }
                if (hL.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hL.b(v37);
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

    // native EA: 0x46ef3a4a6c40  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hL.class == 0) {
            // goto LABEL_4;
        }
        if (hL.a == 0) {
            // goto LABEL_4;
        }
        v315 = hL.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hL.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hL.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hL.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hL.f[0] == 0) || (v16 = hL.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hL.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hL.f[0] != 0) {
                v315 = hL.f[0].getKey();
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
        if (hL.class == 0) {
            // goto LABEL_4;
        }
        if (hL.b == 0) {
            // goto LABEL_4;
        }
        v315 = hL.b(v315);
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
                if (hL.class == 0) {
                    // goto LABEL_4;
                }
                if (hL.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hL.b(v315);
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
        if (hL.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hL.a == 0) {
                // goto LABEL_4;
            }
            v315 = hL.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(44630, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 44630, v105);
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
                v315 = hL.b(&0x7FA3D503ADB2B);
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
                            if (hL.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hL.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hL.b(v315);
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
                        if (hL.f == 0) {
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
                        if (hL.f == 0) {
                            // goto LABEL_289;
                        }
                        hL.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(44631, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 44631, v172);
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
                        if (((int)(NativeSupport.raw(44632, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 44632, v197);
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
                        if (hL.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hL.f[0].getName();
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
                        if (hL.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hL.f[0].getName();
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
                                if (((int)(NativeSupport.raw(44634, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 44634, v223);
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
                        if (hL.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hL.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hL.b(&0x7FA3D503ADB2B);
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
            if (hL.class == 0) {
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

    // native EA: 0x46ef3a4aa160  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 225)) > 0x1E) || (, !(_bittest(&1073872961, (int)(v139 + 31))))) {
            if (hL.class == 0) {
                // goto LABEL_18;
            }
            if (hL.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (hL.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, hL.class, hL.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (hL.f == 0) {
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
            v139 = NativeSupport.raw(a1, hL.class, hL.f);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (hL.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, hL.class, hL.a, arg4);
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
                                if (v139 == 97) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 226) {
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
        if (hL.class == 0) {
            // goto LABEL_18;
        }
        if (hL.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hL.class, hL.c, arg4);
        v20 = env;
        if (hL.f == 0) {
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
        v139 = NativeSupport.raw(a1, hL.class, hL.f);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (hL.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, hL.class, hL.a, arg4);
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
                            case 255:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 242:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 225:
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
        if (((int)(NativeSupport.raw(44633, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 44633, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(44641, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 44641, v111);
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
        if (((int)(NativeSupport.raw(44642, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 44642, v114);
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

    // native EA: 0x46ef3a4abf70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hL.a(arg0);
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

    // native EA: 0x46ef3a4ac5f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hL.class == 0) {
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
        if (hL.class == 0) {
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
        if (((int)(NativeSupport.raw(44647, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 44647, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(44648, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 44648, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(44649, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 44649, v79);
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
            super.<init>(v86, hL.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a4ad7a0  (()V)
    // lift confidence: low
    private static void _4bd82fd72e6de7d6292de188c9e0e2db() {
            long v14;
            long v25;
            long v31;
            long v35;
            long v40;
            long v41;
            long v45;
            long v50;
            long v54;
            long v56;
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
            int v108;
            int v111;
            long v118;
            long v123;
            long v125;
            long v126;
            long v128;
            long v136;
            long v137;
            long v139;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            int v160;
            int v168;
            int v174;
            int v176;
            int v178;
            long v180;
            int v181;
            long v183;
            int v184;
            long v186;
            int v187;
            long v189;
            int v190;
            int v192;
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
            long v207;
            int v208;
            long v209;
            int v210;
            long v211;
            int v212;
            long v219;
            long v224;
            long v226;
            long v229;
            long v230;
            long v232;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            int v252;
            int v253;
            long v262;
            long v270;
            long v271;
            long v272;
            long v273;
            long v276;
            long v287;
            long v289;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[2];
            Object[] v331 = new Object[4];
            Object[] v333 = new Object[4];
            Object[] v334 = new Object[43];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v270 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v270 == 0) {
            // goto LABEL_276;
        }
        v270 = v270.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Lz == 0) {
            // goto LABEL_4;
        }
        v270 = odd.Lz(v270);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hL.class == 0) {
            // goto LABEL_4;
        }
        if (hL.a == 0) {
            // goto LABEL_4;
        }
        hL.a = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = hL.a ^ 0x5AED42BC5440;
        v270 = (int)(((hL.a ^ 0x5AED42BC5440) >> 32) >>> 32);
        v270 = 60;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v270 = new Object[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (hL.f == 0) {
            // goto LABEL_4;
        }
        hL.f = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 60;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v270 = new String[(int)v270];
        if (v270 == 0) {
            // goto LABEL_4;
        }
        if (hL.g == 0) {
            // goto LABEL_4;
        }
        hL.g = v270;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hL.a == 0) {
            // goto LABEL_4;
        }
        hL.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v270 = 1;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v272.m256i_i64[0] = v25;
        v272.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v272.m256i_i64[0] == 0) {
            // goto LABEL_276;
        }
        super.<init>(v272.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hL.class == 0) {
            // goto LABEL_4;
        }
        if (hL.d == 0) {
            // goto LABEL_4;
        }
        hL.d = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v272.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(44653, v291))) == 0) {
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
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v80[0] = Boolean.TYPE;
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
            v95[1] = "a";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v291 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v291 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v291);
            v291 = sub_46EF4360ED20(a1, 44653, v101);
        }
        v31 = new Object[3];
        v35 = Boolean.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(44654, v297))) != 0) {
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
            v297 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v297);
            v45 = sub_46EF4360ED20(a1, 44654, v104);
        }
        v270 = Cipher.getInstance(v45);
        v271 = (int)(((int)(v270 >>> 32)) >>> 32);
        v271 = 2;
        if (((int)(NativeSupport.raw(44662, v296))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v296 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v296);
            v50 = sub_46EF4360ED20(a1, 44662, v107);
        }
        v272.m256i_i64[0] = v50;
        v272.m256i_i64[0] = SecretKeyFactory.getInstance(v272);
        v272.m256i_i32[2] = 8;
        v54 = new byte[8];
        v272.m256i_i64[1] = v54;
        if (v54 != 0) {
            v272.m256i_i64[2] = v54;
            v272.m256i_i32[6] = 0;
            v56 = HIBYTE(hL.a);
            v273 = (int)(((int)(v56 >>> 32)) >>> 32);
            v273 = (byte)v56;
            if ((v272.m256i_i32[6] >= v54.length) || (v272.m256i_i32[6] < 0)) {
                // label LABEL_264:
                // goto LABEL_277;
            }
            NativeSupport.setByteArrayRegion(v54, v272.m256i_u32[6], 1, v273);
            do {
                v272.m256i_i64[2] = v272.m256i_i64[1];
                v272.m256i_i32[6] = 1;
                v273 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v272.m256i_i64[1] == 0) {
                    // goto LABEL_276;
                }
                v111 = v272.m256i_i64[1].length;
                if ((v272.m256i_i32[6] >= v111) || (v272.m256i_i32[6] < 0)) {
                    // goto LABEL_264;
                }
                NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v326 = *v272.m256i_i8;
                    *v272.m256i_i8 = v326;
                }
                v272.m256i_i32[4] = ++v59;
                v272.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v272.m256i_i64[2] = new DESKeySpec();
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v272.m256i_u64[2]) = *(v272.m256i_u64[1]);
            v272.m256i_i64[1] = v272.m256i_i64[3];
            v272.m256i_i64[2] = v272.m256i_i64[3];
            v272.m256i_i64[3] = v272.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v272.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[0] == 0) {
                // goto LABEL_276;
            }
            v272.m256i_i64[0] = v272.m256i_i64[0].generateSecret(v272.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v118 = new IvParameterSpec();
            v272.m256i_i64[1] = v118;
            if (v118 == 0) {
                // goto LABEL_4;
            }
            v272.m256i_i64[2] = v118;
            v272.m256i_i32[6] = 8;
            v272.m256i_i64[3] = new byte[8];
            if (v272.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v272.m256i_i64[2] == 0) {
                // goto LABEL_276;
            }
            super.<init>(v272.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v270 == 0) {
                // label LABEL_276:
                // label LABEL_277:
                // goto LABEL_4;
            }
            v270.init(v271);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v270 = 19;
            v123 = new long[19];
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v270 = 0;
            if (((int)(NativeSupport.raw(44666, v295))) != 0) {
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
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v126 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v295 = v126.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v128 = NewGlobalRef(v295);
                v125 = sub_46EF4360ED20(a1, 44666, v128);
            }
            v270 = sub_46EF4360F510(a1, v125);
            v271 = 0;
            v272.m256i_i32[0] = 8;
            // label LABEL_137:
            v276 = v270;
            v289 = 8;
            if (v125 == 0) {
                // goto LABEL_276;
            }
            v270 = v125.substring(v271);
            if (((int)(NativeSupport.raw(44680, v294))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v137 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v294 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v294);
                v136 = sub_46EF4360ED20(a1, 44680, v139);
            }
            if (v270 != 0) {
                v270 = v270.getBytes(v136);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v271 = 0;
                v272.m256i_i64[0] = v270;
                v272.m256i_i32[2] = 0;
                if (v270 != 0) {
                    if ((v272.m256i_i32[2] < v270.length) && (v272.m256i_i32[2] >= 0)) {
                        v143 = GetPrimitiveArrayCritical(v270, 0);
                        v272.m256i_i32[0] = *(v143 + v272.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v270, v143, 2);
                        v272.m256i_i64[0] = ((long)v272.m256i_u32[0]) << 56;
                        v272.m256i_i64[1] = v270;
                        v272.m256i_i32[4] = 1;
                        if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                            v145 = GetPrimitiveArrayCritical(v270, 0);
                            v272.m256i_i32[2] = *(v145 + v272.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v270, v145, 2);
                            v272.m256i_i64[2] = 2;
                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 48;
                            v272.m256i_i64[1] = v270;
                            if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                v147 = GetPrimitiveArrayCritical(v270, 0);
                                v272.m256i_i32[2] = *(v147 + v272.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v270, v147, 2);
                                v272.m256i_i64[2] = 3;
                                v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 40;
                                v272.m256i_i64[1] = v270;
                                if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                    v149 = GetPrimitiveArrayCritical(v270, 0);
                                    v272.m256i_i32[2] = *(v149 + v272.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v270, v149, 2);
                                    v272.m256i_i64[2] = 4;
                                    v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 32;
                                    v272.m256i_i64[1] = v270;
                                    if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                        v151 = GetPrimitiveArrayCritical(v270, 0);
                                        v272.m256i_i32[2] = *(v151 + v272.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v270, v151, 2);
                                        v272.m256i_i64[2] = 5;
                                        v272.m256i_i64[0] = (int)(v272.m256i_i32[2] << 24);
                                        v272.m256i_i64[1] = v270;
                                        if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                            v153 = GetPrimitiveArrayCritical(v270, 0);
                                            v272.m256i_i32[2] = *(v153 + v272.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v270, v153, 2);
                                            v272.m256i_i64[2] = 6;
                                            v272.m256i_i64[0] = v272.m256i_u8[8] << 16;
                                            v272.m256i_i64[1] = v270;
                                            if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                                v155 = GetPrimitiveArrayCritical(v270, 0);
                                                v272.m256i_i32[2] = *(v155 + v272.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v270, v155, 2);
                                                v272.m256i_i64[2] = 7;
                                                v272.m256i_i64[0] = (int)(v272.m256i_i16[4] << 8);
                                                v272.m256i_i64[1] = v270;
                                                if ((v272.m256i_i32[4] < v270.length) && (v272.m256i_i32[4] >= 0)) {
                                                    v157 = GetPrimitiveArrayCritical(v270, 0);
                                                    v272.m256i_i32[2] = *(v157 + v272.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v270, v157, 2);
                                                    v272.m256i_i64[0] = v272.m256i_u8[8];
                                                    v272.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                    v272.m256i_i64[0] = v272.m256i_i64[2];
                                                    v272.m256i_i32[2] = 8;
                                                    v159 = new byte[8];
                                                    v272.m256i_i64[1] = v159;
                                                    if (v159 != 0) {
                                                        v160 = 0 + 1;
                                                        while (1) {
                                                            v287 = v289;
                                                            v276 = v276;
                                                            v272.m256i_i64[2] = v159;
                                                            v272.m256i_i32[6] = 0;
                                                            v273 = (int)(SHIBYTE(v272.m256i_i64[1]));
                                                            v174 = jni_558(a1);
                                                            if (v272.m256i_i32[6] >= v174) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v159, v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 1;
                                                            v273 = (int)(SBYTE6(v272.m256i_i64[1]));
                                                            v176 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v176) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 2;
                                                            v273 = (int)(SBYTE5(v272.m256i_i64[1]));
                                                            v178 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v178) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 3;
                                                            v180 = (int)(v272.m256i_i64[1] >>> 32);
                                                            v180 = SBYTE4(v272.m256i_i64[1]);
                                                            v181 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v181) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v180);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 4;
                                                            v183 = v272.m256i_i64[1] >> 24;
                                                            v183 = SBYTE3(v272.m256i_i64[1]);
                                                            v184 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v184) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v183);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 5;
                                                            v186 = v272.m256i_i64[1] >> 16;
                                                            v186 = SBYTE2(v272.m256i_i64[1]);
                                                            v187 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v187) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v186);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 6;
                                                            v189 = v272.m256i_i64[1] >> 8;
                                                            v189 = SBYTE1(v272.m256i_i64[1]);
                                                            v190 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v190) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v189);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 7;
                                                            v273 = (int)(((int)(v272.m256i_i64[1] >>> 32)) >>> 32);
                                                            v273 = (byte)v272.m256i_i64[1];
                                                            v192 = v272.m256i_i64[1].length;
                                                            if ((v272.m256i_i32[6] >= v192) || (v272.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v272.m256i_i64[1], v272.m256i_u32[6], 1, v273);
                                                            v272.m256i_i64[1] = v270;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v272.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v272.m256i_i64[1] = v272.m256i_i64[1].doFinal(v272.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v272.m256i_i32[4] = 0;
                                                            if (v272.m256i_i64[1] == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v196 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[4] >= v196) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v197 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[2] = *(v197 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v197, 2);
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u32[2]) << 56;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v272.m256i_i32[6] = 1;
                                                            v198 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v198) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v199 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v199 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v199, 2);
                                                            v272.m256i_i64[3] = 2;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 48;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v200 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v200) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v201 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v201 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v201, 2);
                                                            v272.m256i_i64[3] = 3;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 40;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v202 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v202) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v203 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v203 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v203, 2);
                                                            v272.m256i_i64[3] = 4;
                                                            v272.m256i_i64[1] = ((long)v272.m256i_u8[16]) << 32;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v204 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v204) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v205 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v205 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v205, 2);
                                                            v272.m256i_i64[3] = 5;
                                                            v272.m256i_i64[1] = (int)(v272.m256i_i32[4] << 24);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v206 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v206) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v207 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v207 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v207, 2);
                                                            v272.m256i_i64[3] = 6;
                                                            v272.m256i_i64[1] = v272.m256i_u8[16] << 16;
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v208 = v272.m256i_i64[1].length;
                                                            if (v272.m256i_i32[6] >= v208) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[6] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v209 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v209 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v209, 2);
                                                            v272.m256i_i64[3] = 7;
                                                            v272.m256i_i64[1] = (int)(v272.m256i_i16[8] << 8);
                                                            v272.m256i_i64[2] = v272.m256i_i64[1];
                                                            v210 = v272.m256i_i64[1].length;
                                                            if ((v272.m256i_i32[6] >= v210) || (v272.m256i_i32[6] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v211 = GetPrimitiveArrayCritical(v272.m256i_i64[1], 0);
                                                            v272.m256i_i32[4] = *(v211 + v272.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v272.m256i_i64[1], v211, 2);
                                                            v272.m256i_i64[3] = 255;
                                                            v272.m256i_i64[1] = v272.m256i_u8[16];
                                                            *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                            v272.m256i_i64[0] = v272.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v212 = 0 + 1;
                                                            }
                                                            if (v272.m256i_i32[2] != 0) {
                                                                if (v123 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v271) >= v123.length) || (((int)v271) < 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v123, (int)v271, 1, v272.m256i_i64[0]);
                                                                v270 = v287;
                                                                v271 = v276;
                                                                if (((int)v287) < ((int)v276)) {
                                                                    if (v212 == 255) {
                                                                    } else {
                                                                        v252 = v212 + 1;
                                                                    }
                                                                    v271 = v287;
                                                                    v253 = v287 + 8;
                                                                    v272.m256i_i32[0] = v287 + 8;
                                                                    // goto LABEL_137;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(44683, v293))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v224 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v293 = v224.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v226 = NewGlobalRef(v293);
                                                                    v219 = sub_46EF4360ED20(a1, 44683, v226);
                                                                }
                                                                v270 = sub_46EF4360F510(a1, v219);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v270 == 0) {
                                                                    // goto LABEL_276;
                                                                }
                                                                if ((((int)v219) >= v270.length) || (((int)v219) < 0)) {
                                                                    // goto LABEL_264;
                                                                }
                                                                SetLongArrayRegion(v123, (int)v219, 1, v272.m256i_i64[0]);
                                                                v270 = v287;
                                                                v271 = v276;
                                                                if (((int)v287) >= ((int)v276)) {
                                                                    hL.b = v123;
                                                                    v262 = new ConcurrentHashMap();
                                                                    if (v262 != 0) {
                                                                        if (v262 == 0) {
                                                                            // goto LABEL_276;
                                                                        }
                                                                        super.<init>();
                                                                        hL.c = v262;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v212 == 255) {
                                                                    // goto LABEL_228;
                                                                }
                                                                ++v212;
                                                            }
                                                            // label LABEL_228:
                                                            v287 = 0;
                                                            v276 = v276;
                                                            v271 = v287;
                                                            v168 = v287 + 8;
                                                            v272.m256i_i32[0] = v287 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v125 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v270 = v125.substring(v271);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(44685, v292))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v230 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = v230.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v232 = NewGlobalRef(v292);
                                                                v229 = sub_46EF4360ED20(a1, 44685, v232);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v270 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            v270 = v270.getBytes(v229);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v271 = v160;
                                                            v272.m256i_i64[0] = v270;
                                                            v272.m256i_i32[2] = 0;
                                                            if (v270 == 0) {
                                                                // goto LABEL_276;
                                                            }
                                                            if (v272.m256i_i32[2] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[2] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v235 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[0] = *(v235 + v272.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v270, v235, 2);
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u32[0]) << 56;
                                                            v272.m256i_i64[1] = v270;
                                                            v272.m256i_i32[4] = 1;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v237 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v237 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v237, 2);
                                                            v272.m256i_i64[2] = 2;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 48;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v239 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v239 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v239, 2);
                                                            v272.m256i_i64[2] = 3;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 40;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v241 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v241 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v241, 2);
                                                            v272.m256i_i64[2] = 4;
                                                            v272.m256i_i64[0] = ((long)v272.m256i_u8[8]) << 32;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v243 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v243 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v243, 2);
                                                            v272.m256i_i64[2] = 5;
                                                            v272.m256i_i64[0] = (int)(v272.m256i_i32[2] << 24);
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v245 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v245 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v245, 2);
                                                            v272.m256i_i64[2] = 6;
                                                            v272.m256i_i64[0] = v272.m256i_u8[8] << 16;
                                                            v272.m256i_i64[1] = v270;
                                                            if (v272.m256i_i32[4] >= v270.length) {
                                                                // goto LABEL_264;
                                                            }
                                                            if (v272.m256i_i32[4] < 0) {
                                                                // goto LABEL_264;
                                                            }
                                                            v247 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v247 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v247, 2);
                                                            v272.m256i_i64[2] = 7;
                                                            v272.m256i_i64[0] = (int)(v272.m256i_i16[4] << 8);
                                                            v272.m256i_i64[1] = v270;
                                                            if ((v272.m256i_i32[4] >= v270.length) || (v272.m256i_i32[4] < 0)) {
                                                                // goto LABEL_264;
                                                            }
                                                            v249 = GetPrimitiveArrayCritical(v270, 0);
                                                            v272.m256i_i32[2] = *(v249 + v272.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v270, v249, 2);
                                                            *v272.m256i_i8 = v272.m256i_u8[8] | ((int)v272.m256i_u64[0]);
                                                            *(v272.m256i_u64[1]) = *v272.m256i_i8;
                                                            v272.m256i_i64[0] = v272.m256i_i64[2];
                                                            v272.m256i_i32[2] = 8;
                                                            v272.m256i_i64[1] = new byte[8];
                                                            v160 = v160 + 1;
                                                            if (v272.m256i_i64[1] == 0) {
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
                    // goto LABEL_264;
                }
            }
            // goto LABEL_276;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
