package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hS
public abstract class hS extends xC implements F5 {

    static int c; // I
    static int V; // I
    protected bN a; // La/bN;
    protected bN A; // La/bN;
    protected AV w; // La/AV;
    protected AC G; // La/AC;
    protected AQ v; // La/AQ;
    protected AG F; // La/AG;
    protected AG U; // La/AG;
    protected AQ J; // La/AQ;
    protected bZ I; // La/bZ;
    protected ri r; // La/ri;
    protected ri f; // La/ri;
    protected bZ Z; // La/bZ;
    protected ri g; // La/ri;
    protected ri j; // La/ri;
    protected bZ l; // La/bZ;
    protected ri E; // La/ri;
    protected ri D; // La/ri;
    protected bZ z; // La/bZ;
    protected ri k; // La/ri;
    protected ri d; // La/ri;
    protected bZ u; // La/bZ;
    protected ri R; // La/ri;
    protected ri b; // La/ri;
    protected ri X; // La/ri;
    protected bu N; // La/bu;
    protected rR O; // La/rR;
    protected rR L; // La/rR;
    protected rR h; // La/rR;
    protected AQ o; // La/AQ;
    protected aZ q; // La/aZ;
    protected DJ S; // La/DJ;
    protected CEs p; // La/CEs;
    private static int M; // I
    private static long ab; // J
    private static String[] fb; // [Ljava/lang/String;
    private static ConcurrentMap gb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map hb; // Ljava/util/Map;
    private static long[] kb; // [J
    private static ConcurrentMap lb; // Ljava/util/concurrent/ConcurrentMap;
    private static Map mb; // Ljava/util/Map;
    private static Object[] qb; // [Ljava/lang/Object;
    private static String[] rb; // [Ljava/lang/String;

    public hS(int arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3aa93450  (()V)
    // lift confidence: medium
    public void W() {
            long v7;
            long v12;
            long v17;
            long v18;
            long v22;
            long v26;
            long v31;
            long v32;
            long v38;
            long v43;
            long v44;
            long v51;
            long v53;
            long v60;
            long v68;
            long v77;
            long v79;
            long v85;
            long v87;
            long v92;
            long v93;
            long v97;
            long v101;
            long v103;
            long v110;
            long v115;
            long v121;
            long v124;
            long v126;
            long v132;
            long v135;
            long v137;
            long v144;
            long v152;
            long v155;
            long v164;
            long v166;
            long v172;
            long v175;
            long v177;
            long v184;
            long v192;
            long v199;
            long v202;
            long v204;
            long v210;
            long v219;
            long v220;
            long v223;

        v7 = hS.ab ^ 0x11188733E88B;
        super.W();
        if (((int)(NativeSupport.raw(42662, v219))) == 0) {
            v101 = Object.lookup();
            return;
            v103 = new Class[3];
            v103[0] = MethodHandles.Lookup.class;
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v110 = MethodType.methodType();
            return;
            v223 = v101.findStatic();
            return;
            v115 = new Class[2];
            v121 = GetStaticObjectField(Long.class);
            v115[0] = v121;
            v115[1] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v101;
            v126[1] = "M";
            v126[2] = v124;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 42662, v132);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (v22 == 0) {
            // label LABEL_100:
            return;
        }
        v22.x(self);
        if (((int)(NativeSupport.raw(42667, v219))) == 0) {
            v135 = Object.lookup();
            return;
            v137 = new Class[3];
            v137[0] = MethodHandles.Lookup.class;
            v137[1] = String.class;
            v137[2] = MethodType.class;
            v144 = MethodType.methodType();
            return;
            v135.findStatic();
            v152 = new Class[3];
            v155 = env;
            NativeSupport.raw(a1, v152, 0, Object.class);
            v152[1] = Long.TYPE;
            v152[2] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = new Object[3];
            v166[0] = v135;
            v166[1] = "\u00db";
            v166[2] = v164;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 42667, v172);
        }
        v26 = new Object[3];
        v26[0] = self.q;
        v31 = Long.valueOf();
        v26[1] = v31;
        v32 = Long.valueOf();
        v26[2] = v32;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42668, v219))) == 0) {
            v175 = Object.lookup();
            return;
            v177 = new Class[3];
            v177[0] = MethodHandles.Lookup.class;
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v184 = MethodType.methodType();
            return;
            v175.findStatic();
            v192 = new Class[3];
            v192[0] = Object.class;
            v199 = GetStaticObjectField(Long.class);
            v192[1] = v199;
            v192[2] = Long.TYPE;
            v202 = MethodType.methodType();
            v204 = new Object[3];
            v204[0] = v175;
            v204[1] = "\u00db";
            v204[2] = v202;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 42668, v210);
        }
        v38 = new Object[3];
        v38[0] = self.S;
        v43 = Long.valueOf();
        v38[1] = v43;
        v44 = Long.valueOf();
        v38[2] = v44;
        InternalUtil.invokeSpread();
        self.p = 0;
        if (((int)(NativeSupport.raw(42669, v219))) == 0) {
            v51 = Object.lookup();
            return;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            return;
            v51.findStatic();
            v68 = new Class[3];
            v68[0] = Object.class;
            v68[1] = Long.TYPE;
            v68[2] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "\u00db";
            v79[2] = v77;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 42669, v85);
        }
        v87 = new Object[3];
        v87[0] = self.G;
        v92 = Long.valueOf();
        v87[1] = v92;
        v93 = Long.valueOf();
        v87[2] = v93;
        v97 = InternalUtil.invokeSpread();
        v220 = (int)(v97.booleanValue());
    }

    // native EA: 0x46ef3aa95db0  ((La/Y5;)V)
    // lift confidence: low
    public void L(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            boolean v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v42;
            long v43;
            long v44;
            long v45;
            long v47;
            byte v49;
            long v51;
            long v53;
            long v60;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v88;
            long v93;
            long v94;
            long v98;
            long v101;
            long v102;
            long v105;
            long v109;
            long v110;
            long v116;
            long v117;
            long v121;
            long v123;
            long v124;
            byte v125;
            long v127;
            long v128;
            long v135;
            long v137;
            long v143;
            long v145;
            long v146;
            long v151;
            long v155;
            long v157;
            long v163;
            long v165;
            long v167;
            long v174;
            long v182;
            long v191;
            long v193;
            long v199;
            long v201;
            long v204;
            long v208;
            long v210;
            long v216;
            long v217;
            long v222;
            long v224;
            long v227;
            long v228;
            long v230;
            long v232;
            long v237;
            long v238;
            long v242;
            long v244;
            long v246;
            long v253;
            long v258;
            long v267;
            long v269;
            long v275;
            long v280;
            long v284;
            long v285;
            long v291;
            long v292;
            long v296;
            long v298;
            long v299;
            long v301;
            long v308;
            long v310;
            long v316;
            long v317;
            long v322;
            long v324;
            long v327;
            long v328;
            long v331;
            long v333;
            long v340;
            long v345;
            long v354;
            long v356;
            long v363;
            long v369;
            long v375;
            long v377;
            long v379;
            long v385;
            long v389;
            long v392;
            long v399;
            long v400;
            Object[] v401 = new Object[4];
            long v403;

        v8 = hS.ab ^ 0x7B1877DCB669;
        if (((int)(NativeSupport.raw(42663, v399))) == 0) {
            v51 = Object.lookup();
            return;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v51.findStatic();
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v51;
            v79[1] = "M";
            v79[2] = v77;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 42663, v85);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v400 = v20.intValue();
        v22 = ((int)v400) == 0;
        if (v22) {
            if (self == 0) {
                // goto LABEL_345;
            }
            // goto LABEL_72;
        }
        if (((int)(NativeSupport.raw(42664, v399))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_90;
        }
        if (lookup == 0) {
            // goto LABEL_90;
        }
        v101 = Object.lookup();
        // goto LABEL_90;
        v127 = env;
        if (Class.class == 0) {
            // goto LABEL_144;
        }
        v128 = NativeSupport.raw(a1, 3, Class.class, 0);
        v127 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
        v127 = env;
        if (String.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v128, 1, String.class);
        v127 = env;
        if (MethodType.class == 0) {
            // goto LABEL_144;
        }
        NativeSupport.raw(a1, v128, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_90;
        }
        v135 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        // goto LABEL_90;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_90;
        }
        v137 = env;
        if (self.findStatic == 0) {
            v102 = NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        NativeSupport.raw(a1, "d");
        v101.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (Boolean.class == 0) {
            // goto LABEL_90;
        }
        v143 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_245;
        }
        v403 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v127 = env;
        // label LABEL_144:
        v102 = NativeSupport.raw(a1);
        // goto LABEL_91;
        NativeSupport.raw(a1, v145, 0, v146);
        if (Long.class == 0) {
            // goto LABEL_90;
        }
        v143 = env;
        if (Long.TYPE == 0) {
            // label LABEL_245:
            v102 = NativeSupport.raw(a1);
            // label LABEL_91:
            v47 = env;
            if (Pl.class == 0) {
                // goto LABEL_262;
            }
            if ((NativeSupport.raw(a1, v102, Pl.class)) == 0) {
                if ((v102 instanceof Pl) == 0) {
                    // goto LABEL_328;
                }
                // label LABEL_197:
                // goto LABEL_198;
            }
            // goto LABEL_99;
        }
        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v145[1] = v151;
        v145[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_90;
        }
        v155 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        v127 = env;
        if (Object.class == 0) {
            // goto LABEL_144;
        }
        v157 = NativeSupport.raw(a1, 3, Object.class, 0, v145, v135);
        v157[0] = v101;
        v157[1] = "\u00db";
        v157[2] = v155;
        if (InternalUtil.class == 0) {
            // goto LABEL_90;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_90;
        }
        v399 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_90;
        }
        v399 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        v163 = NewGlobalRef(v399);
        v399 = sub_46EF4360ED20(a1, 42664, v163);
        // label LABEL_19:
        v24 = env;
        if (Object.class == 0) {
            v105 = NativeSupport.raw(a1);
            // label LABEL_97:
            v47 = env;
            if (Pl.class == 0) {
                // goto LABEL_262;
            }
            if ((NativeSupport.raw(a1, v105, Pl.class)) == 0) {
                v125 = v105 instanceof Pl;
                // label LABEL_196:
                if (v125 == 0) {
                    // goto LABEL_328;
                }
                // goto LABEL_197;
            }
            // label LABEL_99:
            if (((int)(NativeSupport.raw(42665, v399))) != 0) {
                // goto LABEL_100;
            }
            // label LABEL_116:
            v124 = NativeSupport.exceptionOccurred();
            // label LABEL_194:
            v230 = env;
            if (Pl.class == 0) {
                // goto LABEL_327;
            }
            v125 = NativeSupport.raw(a1, v124, Pl.class);
            // goto LABEL_196;
            v109 = env;
            if (Class.class == 0) {
                // goto LABEL_193;
            }
            v201 = NativeSupport.raw(a1, 3, Class.class, 0);
            v109 = env;
            // label LABEL_193:
            v124 = NativeSupport.raw(a1);
            // goto LABEL_194;
            NativeSupport.raw(a1, v201, 2, v204);
            if (methodType == 0) {
                // goto LABEL_116;
            }
            v208 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            // goto LABEL_116;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v210 = env;
            if (self.findStatic == 0) {
                v124 = NativeSupport.raw(a1);
                // goto LABEL_194;
            }
            v389 = NativeSupport.raw(a1, "d");
            v123.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (Pl.class == 0) {
                // label LABEL_292:
                v45 = NativeSupport.exceptionOccurred();
                // goto LABEL_263;
            }
            v216 = env;
            v217 = NativeSupport.raw(a1, 3, Class.class, 0, v389, v208, MethodHandles.Lookup.class);
            v216 = env;
            NativeSupport.raw(a1, v217, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_192;
            }
            v222 = env;
            if (Long.TYPE == 0) {
                v228 = NativeSupport.raw(a1);
                // goto LABEL_337;
            }
            v224 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v217[1] = v224;
            v217[2] = Long.TYPE;
            // label LABEL_192:
            // label LABEL_337:
            if ((v228 instanceof Pl) == 0) {
                // goto LABEL_366;
            }
            // label LABEL_198:
            if (((int)(NativeSupport.raw(42666, v399))) != 0) {
                // label LABEL_199:
                v232 = new Object[3];
                v232[0] = v228;
                v237 = Long.valueOf();
                v232[1] = v237;
                v238 = Long.valueOf();
                v232[2] = v238;
                v242 = InternalUtil.invokeSpread();
                if (v242 != 0) {
                    Throw();
        }
                return;
            }
            v244 = Object.lookup();
            return;
            v246 = new Class[3];
            v246[0] = MethodHandles.Lookup.class;
            v246[1] = String.class;
            v246[2] = MethodType.class;
            v253 = MethodType.methodType();
            return;
            v244.findStatic();
            return;
            v258 = new Class[3];
            v258[0] = Object.class;
            v258[1] = Long.TYPE;
            v258[2] = Long.TYPE;
            v267 = MethodType.methodType();
            v269 = new Object[3];
            v269[0] = v244;
            v269[1] = "M";
            v269[2] = v267;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v275 = NewGlobalRef(v399);
            // label LABEL_238:
            v399 = sub_46EF4360ED20(a1, 42666, v275);
            // goto LABEL_199;
            v216 = env;
            v363 = NativeSupport.raw(a1, 3, Object.class, 0, v217);
            v363[0] = v123;
            v363[1] = "M";
            v363[2] = v227;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v369 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 42665, v369);
            // label LABEL_100:
            v109 = env;
            v110 = NativeSupport.raw(a1, 3, Object.class, 0);
            v110[0] = v242;
            v116 = Long.valueOf();
            v110[1] = v116;
            v117 = Long.valueOf();
            v110[2] = v117;
            v121 = InternalUtil.invokeSpread();
            if (v121 != 0) {
                Throw();
            } else {
                v280 = env;
                if (NullPointerException.class == 0) {
                    v124 = NativeSupport.raw(a1);
                    // goto LABEL_194;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_116;
            // goto LABEL_193;
            // goto LABEL_192;
            v228 = NativeSupport.raw(a1);
            // goto LABEL_337;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = v121;
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.class == 0) {
            // goto LABEL_95;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_95;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_95;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_95;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_90:
            v102 = NativeSupport.exceptionOccurred();
            // goto LABEL_91;
        }
        // label LABEL_95:
        v105 = NativeSupport.exceptionOccurred();
        // goto LABEL_97;
        v400 = (int)(v36.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_90;
        }
        if (((int)v400) == 0) {
            return;
        }
        if (Object.class == 0) {
            v45 = NativeSupport.exceptionOccurred();
            v47 = env;
            if ((NativeSupport.raw(a1, v45, Pl.class)) == 0) {
                if ((v45 instanceof Pl) != 0) {
                    // label LABEL_297:
                    // label LABEL_298:
                    if (((int)(NativeSupport.raw(42671, v399))) != 0) {
                        // goto LABEL_199;
                    }
                    v331 = Object.lookup();
                    return;
                    v333 = new Class[3];
                    v333[0] = MethodHandles.Lookup.class;
                    v333[1] = String.class;
                    v333[2] = MethodType.class;
                    v340 = MethodType.methodType();
                    return;
                    v331.findStatic();
                    return;
                    v345 = new Class[3];
                    v345[0] = Object.class;
                    v345[1] = Long.TYPE;
                    v345[2] = Long.TYPE;
                    v354 = MethodType.methodType();
                    v356 = new Object[3];
                    v356[0] = v331;
                    v356[1] = "M";
                    v356[2] = v354;
                    v399 = InternalUtil.invokeMethodHandle();
                    v399 = InternalUtil.spreadOf();
                    v275 = NewGlobalRef(v399);
                    // goto LABEL_238;
                }
                // label LABEL_328:
                Throw(v45);
                return;
            }
            // goto LABEL_248;
            // label LABEL_262:
            NativeSupport.raw(a1);
            // label LABEL_263:
            // goto LABEL_328;
        }
        // goto LABEL_40;
        if (Long.class == 0) {
            // goto LABEL_40;
        }
        if (Long.class == 0) {
            // goto LABEL_40;
        }
        v42 = env;
        if (Long.valueOf == 0) {
            v44 = NativeSupport.raw(a1);
            // goto LABEL_41;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        v43 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        0xBC455783AF755225[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_40;
        }
        if (hS.class == 0) {
            // goto LABEL_40;
        }
        if (self.S == 0) {
            // goto LABEL_40;
        }
        if (v45 == 0) {
            v375 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_40;
            v44 = NativeSupport.raw(a1);
            // label LABEL_41:
            v47 = env;
            if ((NativeSupport.raw(a1, v44, Pl.class)) == 0) {
                v49 = v44 instanceof Pl;
                // goto LABEL_296;
            }
            // label LABEL_248:
            if (((int)(NativeSupport.raw(42670, v399))) != 0) {
                // goto LABEL_249;
            }
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            if (lookup == 0) {
                // goto LABEL_268;
            }
            v298 = Object.lookup();
            // goto LABEL_268;
            v284 = env;
            if (Class.class == 0) {
                // goto LABEL_293;
            }
            v301 = NativeSupport.raw(a1, 3, Class.class, 0);
            v284 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_293;
            }
            NativeSupport.raw(a1, v301, 0, MethodHandles.Lookup.class);
            v284 = env;
            if (String.class == 0) {
                // goto LABEL_293;
            }
            NativeSupport.raw(a1, v301, 1, String.class);
            v284 = env;
            if (MethodType.class == 0) {
                // goto LABEL_293;
            }
            NativeSupport.raw(a1, v301, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_268;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            v310 = env;
            if (self.findStatic == 0) {
                v299 = NativeSupport.raw(a1);
                // goto LABEL_294;
            }
            v392 = NativeSupport.raw(a1, "d");
            v298.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v316 = env;
            v317 = NativeSupport.raw(a1, 3, Class.class, 0, v392, v308, MethodHandles.Lookup.class, v399);
            v316 = env;
            NativeSupport.raw(a1, v317, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_291:
                v328 = NativeSupport.exceptionOccurred();
                // goto LABEL_364;
            }
            v322 = env;
            if (Long.TYPE == 0) {
                v328 = NativeSupport.raw(a1);
                // goto LABEL_364;
            }
            v324 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v317[1] = v324;
            v317[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_291;
            }
            v327 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_291;
            }
            v316 = env;
            v379 = NativeSupport.raw(a1, 3, Object.class, 0, v317);
            v379[0] = v298;
            v379[1] = "M";
            v379[2] = v327;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v385 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 42670, v385);
            // label LABEL_249:
            v284 = env;
            v285 = NativeSupport.raw(a1, 3, Object.class, 0);
            v285[0] = v44;
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_268;
            }
            v291 = Long.valueOf();
            v285[1] = v291;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v292 = Long.valueOf();
            v285[2] = v292;
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_268;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_268;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_268;
            }
            v296 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (v296 != 0) {
                Throw();
                // label LABEL_268:
                v299 = NativeSupport.exceptionOccurred();
                // goto LABEL_294;
            }
            v377 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_268;
            v299 = NativeSupport.raw(a1);
            // label LABEL_294:
            v230 = env;
            v49 = NativeSupport.raw(a1, v299, Pl.class);
            // label LABEL_296:
            if (v49 != 0) {
                // goto LABEL_297;
            }
            // goto LABEL_328;
            // label LABEL_327:
            NativeSupport.raw(a1);
            // goto LABEL_328;
            // label LABEL_293:
            v299 = NativeSupport.raw(a1);
            // goto LABEL_294;
            // goto LABEL_291;
            v328 = NativeSupport.raw(a1);
            // label LABEL_364:
            if ((v328 instanceof Pl) != 0) {
                // goto LABEL_298;
            }
            // label LABEL_366:
            Throw(v328);
            return;
            // goto LABEL_292;
            // goto LABEL_262;
        }
        v400 = v328.S(0xBC455783AF755225);
        if (NativeSupport.hasException()) {
            // label LABEL_40:
            v44 = NativeSupport.exceptionOccurred();
            // goto LABEL_41;
        }
        if (((int)v400) != 0) {
            return;
        }
        if (self == 0) {
            // label LABEL_345:
        }
        // label LABEL_72:
        if (((int)(NativeSupport.raw(42674, v399))) == 0) {
            v165 = Object.lookup();
            return;
            v167 = new Class[3];
            v167[0] = MethodHandles.Lookup.class;
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v174 = MethodType.methodType();
            return;
            v165.findStatic();
            v182 = new Class[3];
            v182[0] = Object.class;
            v182[1] = Long.TYPE;
            v182[2] = Long.TYPE;
            v191 = MethodType.methodType();
            v193 = new Object[3];
            v193[0] = v165;
            v193[1] = "\u00db";
            v193[2] = v191;
            v399 = InternalUtil.invokeMethodHandle();
            v399 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v399);
            v399 = sub_46EF4360ED20(a1, 42674, v199);
        }
        v88 = new Object[3];
        v88[0] = self.G;
        v93 = Long.valueOf();
        v88[1] = v93;
        v94 = Long.valueOf();
        v88[2] = v94;
        v98 = InternalUtil.invokeSpread();
        v400 = (int)(v98.booleanValue());
    }

    // native EA: 0x46ef3aa9a4a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean S(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallObjectMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x1, CallVoidMethodA x2, ExceptionCheck x383, ExceptionClear x252, ExceptionOccurred x326, GetArrayLength x1, GetObjectArrayElement x1, GetObjectField x6, GetStaticLongField x1, GetStaticObjectField x81, IsInstanceOf x205, IsSameObject x1, NewGlobalRef x37, NewObjectArray x145, NewStringUTF x74, SetObj
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3aab5240  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void u(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v55;
            long v56;
            long v62;
            long v66;
            long v68;
            long v71;
            long v73;
            long v80;
            long v88;
            long v94;
            long v97;
            long v99;
            long v105;
            long v106;
            long v108;
            long v109;
            long v111;
            long v113;
            long v115;
            long v120;
            long v121;
            long v125;
            long v127;
            long v129;
            long v136;
            long v141;
            long v150;
            long v152;
            long v158;
            long v162;
            long v164;
            long v170;
            long v172;
            long v179;
            long v185;
            long v189;
            long v191;
            long v197;
            long v200;
            long v208;
            long v209;
            long v212;
            long v216;
            long v218;
            long v224;
            long v229;
            long v238;
            long v240;
            long v246;
            long v248;
            long v253;
            long v254;
            long v258;
            long v260;
            long v263;
            long v265;
            long v266;
            long v272;
            long v274;
            long v278;
            long v279;
            long v284;
            long v287;
            long v289;
            long v295;
            long v297;
            long v303;
            long v304;
            long v308;
            long v312;
            long v314;
            long v320;
            long v325;
            long v333;
            long v335;
            long v341;
            long v343;
            long v348;
            long v349;
            long v352;
            long v354;
            long v356;
            long v362;
            long v367;
            long v376;
            long v378;
            long v382;
            long v384;
            long v389;
            long v390;
            long v393;
            long v412;
            long v419;
            long v425;
            long v427;
            long v429;
            long v437;
            long v443;
            long v450;
            long v455;
            long v459;
            long v461;
            long v465;
            long v468;
            long v486;
            long v489;
            long v491;
            long v493;
            long v495;
            long v503;
            long v509;
            long v512;
            long v516;
            long v520;
            long v522;
            long v526;
            long v533;
            long v535;
            long v536;
            long v539;
            long v543;
            long v545;
            long v551;
            long v552;
            long v557;
            long v559;
            long v562;
            long v564;
            long v570;
            long v571;
            byte v573;
            long v574;
            long v578;
            long v580;
            long v587;
            long v592;
            long v601;
            long v603;
            long v609;
            long v611;
            long v617;
            long v618;
            long v622;
            long v625;
            long v627;
            long v634;
            long v639;
            long v648;
            long v650;
            long v656;
            long v658;
            long v663;
            long v664;
            long v668;
            long v670;
            long v678;
            long v684;
            long v687;
            long v693;
            long v694;
            long v697;
            long v698;
            long v699;
            long v700;
            long v701;
            long v702;
            long v703;
            long v705;
            long v706;
            long v707;

        v700 = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof F_) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v700 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] == 0) {
            // goto LABEL_530;
        }
        v699 = arg0[1].longValue();
        v20 = hS.ab ^ v699;
        if (((int)(NativeSupport.raw(42676, v697))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            v71.findStatic();
            v88 = new Class[2];
            v94 = GetStaticObjectField(Long.class);
            v88[0] = v94;
            v88[1] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v71;
            v99[1] = "M";
            v99[2] = v97;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v105 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 42676, v105);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v698 = v32.intValue();
        if (self == 0) {
            v108 = env;
            if (NullPointerException.class == 0) {
                v106 = NativeSupport.raw(a1);
                // goto LABEL_116;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
        }
        if (hS.class == 0) {
            // goto LABEL_108;
        }
        if (self.G == 0) {
            // goto LABEL_108;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (((int)(NativeSupport.raw(42677, v697))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_111;
            }
            if (lookup == 0) {
                // goto LABEL_111;
            }
            v162 = Object.lookup();
            // goto LABEL_111;
            v62 = env;
            if (Class.class == 0) {
                // goto LABEL_189;
            }
            v164 = NativeSupport.raw(a1, 3, Class.class, 0);
            v62 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v164, 0, MethodHandles.Lookup.class);
            v62 = env;
            if (String.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v164, 1, String.class);
            v62 = env;
            if (MethodType.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v164, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_111;
            }
            v170 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            // goto LABEL_111;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_111;
            }
            v172 = env;
            if (self.findStatic == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_112;
            }
            NativeSupport.raw(a1, "d");
            v162.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            if (Boolean.class == 0) {
                // goto LABEL_111;
            }
            v55 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_191;
            }
            v707 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v62 = env;
            if (Class.class == 0) {
                // goto LABEL_189;
            }
            v179 = NativeSupport.raw(a1, 3, Class.class, 0);
            v62 = env;
            if (Object.class == 0) {
                // goto LABEL_189;
            }
            NativeSupport.raw(a1, v179, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_111;
            }
            v55 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_191;
            }
            v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v179[1] = v185;
            v179[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_111;
            }
            v189 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v62 = env;
            if (Object.class == 0) {
                // goto LABEL_189;
            }
            v191 = NativeSupport.raw(a1, 3, Object.class, 0, v179, v170);
            v191[0] = v162;
            v191[1] = "\u00db";
            v191[2] = v189;
            // label LABEL_111:
            v109 = NativeSupport.exceptionOccurred();
            // label LABEL_112:
            v111 = env;
            if (Pl.class == 0) {
                // label LABEL_662:
                NativeSupport.raw(a1);
                // goto LABEL_677;
            }
            if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
                // goto LABEL_677;
            }
            // label LABEL_118:
            if (((int)(NativeSupport.raw(42682, v697))) != 0) {
                // goto LABEL_119;
            }
            v127 = Object.lookup();
            return;
            v129 = new Class[3];
            v129[0] = MethodHandles.Lookup.class;
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v136 = MethodType.methodType();
            return;
            v127.findStatic();
            return;
            v141 = new Class[3];
            v141[0] = Object.class;
            v141[1] = Long.TYPE;
            v141[2] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v127;
            v152[1] = "M";
            v152[2] = v150;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v158 = NewGlobalRef(v697);
            // goto LABEL_158;
            v197 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 42677, v197);
        }
        v37 = env;
        if (Object.class == 0) {
            v106 = NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        v38 = NativeSupport.raw(a1, 3, Object.class, 0);
        v38[0] = v109;
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_108;
        }
        v44 = Long.valueOf();
        v38[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v45 = Long.valueOf();
        v38[2] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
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
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        // label LABEL_108:
        v106 = NativeSupport.exceptionOccurred();
        // label LABEL_116:
        v113 = env;
        if (Pl.class == 0) {
            // goto LABEL_676;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            // goto LABEL_677;
        }
        // goto LABEL_118;
        v698 = (int)(v49.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (v698 != 0) {
            if (CEb.class == 0) {
                // goto LABEL_111;
            }
            if (CEb.class == 0) {
                // goto LABEL_111;
            }
            v55 = env;
            v698 = NativeSupport.raw(a1, CEb.class, CEb.x);
            if (NativeSupport.hasException()) {
                // goto LABEL_111;
            }
            v699 = 1;
            v56 = new CEb[1];
            if (v56 == 0) {
                // goto LABEL_111;
            }
            v701 = 0;
            v55 = env;
            v702 = NativeSupport.raw(a1, CEb.class, CEb.W);
            v56[(int)v701] = v702;
            v62 = env;
            v698 = NativeSupport.raw(a1, tY.class, tY.A, v698);
            // goto LABEL_64;
            // goto LABEL_111;
            // label LABEL_189:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_112;
            // goto LABEL_111;
            // label LABEL_191:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_112;
        }
        v699 = 2;
        v200 = new CEb[2];
        if (v200 == 0) {
            return;
        }
        v701 = 0;
        v200[(int)v701] = CEb.W;
        v701 = 1;
        v200[(int)v701] = CEb.y;
        v698 = tY.A(&CEb.x);
        // label LABEL_64:
        v699 = 2;
        if (v698 == 0) {
            // goto LABEL_530;
        }
        v698 = v698.f(v699);
        v699 = 4;
        if (v698 == 0) {
            // goto LABEL_530;
        }
        v698 = v698.J(v699);
        v699 = v698;
        if (v698 != 0) {
            // goto LABEL_216;
        }
        if (hS.class == 0) {
            // goto LABEL_208;
        }
        if (self.V == 0) {
            // goto LABEL_208;
        }
        if (self == 0) {
            v208 = env;
            if (NullPointerException.class == 0) {
                v209 = NativeSupport.raw(a1);
                // goto LABEL_213;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_208:
            v209 = NativeSupport.exceptionOccurred();
            // label LABEL_213:
            v212 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_572;
            }
            if ((NativeSupport.raw(a1, v209, Pl.class)) == 0) {
                v573 = v209 instanceof Pl;
                // goto LABEL_674;
            }
            // label LABEL_534:
            if (((int)(NativeSupport.raw(42686, v697))) != 0) {
                // goto LABEL_606;
            }
            if (Object.class == 0) {
                // goto LABEL_668;
            }
            if (lookup == 0) {
                // goto LABEL_668;
            }
            v533 = Object.lookup();
            // goto LABEL_668;
            v535 = env;
            if (Class.class == 0) {
                // goto LABEL_665;
            }
            v536 = NativeSupport.raw(a1, 3, Class.class, 0);
            v535 = env;
            // label LABEL_665:
            v574 = NativeSupport.raw(a1);
            // goto LABEL_672;
            NativeSupport.raw(a1, v536, 2, v539);
            if (methodType == 0) {
                // goto LABEL_668;
            }
            v543 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_668;
            }
            // goto LABEL_668;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_668;
            }
            v545 = env;
            if (self.findStatic == 0) {
                v574 = NativeSupport.raw(a1);
                // goto LABEL_672;
            }
            v687 = NativeSupport.raw(a1, "d");
            v533.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_668;
            }
            v551 = env;
            v552 = NativeSupport.raw(a1, 3, Class.class, 0, v687, v543);
            v551 = env;
            NativeSupport.raw(a1, v552, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_562;
            }
            v557 = env;
            if (Long.TYPE == 0) {
                v570 = NativeSupport.raw(a1);
                // goto LABEL_574;
            }
            v559 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v552[1] = v559;
            v552[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_562;
            }
            v562 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_562;
            }
            v551 = env;
            v564 = NativeSupport.raw(a1, 3, Object.class, 0, v552);
            v564[0] = v533;
            v564[1] = "M";
            v564[2] = v562;
            // label LABEL_562:
            v570 = NativeSupport.exceptionOccurred();
            // label LABEL_574:
            if ((v570 instanceof Pl) == 0) {
                Throw(v570);
                return;
            }
            // goto LABEL_576;
            v609 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 42686, v609);
            // label LABEL_606:
            v535 = env;
            v611 = NativeSupport.raw(a1, 3, Object.class, 0);
            v611[0] = v570;
            v617 = Long.valueOf();
            v611[1] = v617;
            v618 = Long.valueOf();
            v611[2] = v618;
            v622 = InternalUtil.invokeSpread();
            if (v622 != 0) {
                Throw();
            } else {
                v670 = env;
                if (NullPointerException.class == 0) {
                    v574 = NativeSupport.raw(a1);
                    // label LABEL_672:
                    v113 = env;
                    v573 = NativeSupport.raw(a1, v574, Pl.class);
                    // label LABEL_674:
                    if (v573 != 0) {
                        // label LABEL_675:
                        // label LABEL_576:
                        if (((int)(NativeSupport.raw(42688, v697))) != 0) {
                            // label LABEL_119:
                            v115 = new Object[3];
                            v115[0] = v574;
                            v120 = Long.valueOf();
                            v115[1] = v120;
                            v121 = Long.valueOf();
                            v115[2] = v121;
                            v125 = InternalUtil.invokeSpread();
                            if (v125 != 0) {
                                // label LABEL_129:
                                Throw();
                                return;
                            }
                            // label LABEL_530:
                            return;
                        }
                        v578 = Object.lookup();
                        return;
                        v580 = new Class[3];
                        v580[0] = MethodHandles.Lookup.class;
                        v580[1] = String.class;
                        v580[2] = MethodType.class;
                        v587 = MethodType.methodType();
                        return;
                        v578.findStatic();
                        return;
                        v592 = new Class[3];
                        v592[0] = Object.class;
                        v592[1] = Long.TYPE;
                        v592[2] = Long.TYPE;
                        v601 = MethodType.methodType();
                        v603 = new Object[3];
                        v603[0] = v578;
                        v603[1] = "M";
                        v603[2] = v601;
                        v697 = InternalUtil.invokeMethodHandle();
                        v697 = InternalUtil.spreadOf();
                        v158 = NewGlobalRef(v697);
                        // label LABEL_158:
                        v697 = sub_46EF4360ED20(a1, 42688, v158);
                        // goto LABEL_119;
                    }
                    // label LABEL_677:
                    Throw(v574);
                    return;
                    // label LABEL_676:
                    NativeSupport.raw(a1);
                    // goto LABEL_677;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_668:
            v574 = NativeSupport.exceptionOccurred();
            // goto LABEL_672;
            // goto LABEL_665;
            v570 = NativeSupport.raw(a1);
            // goto LABEL_574;
            v66 = NativeSupport.exceptionOccurred();
            // label LABEL_572:
            // goto LABEL_677;
        }
        v698 = (int)(v125.V());
        if (NativeSupport.hasException()) {
            v66 = NativeSupport.exceptionOccurred();
            v68 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_677;
            }
            if ((NativeSupport.raw(a1, v66, Pl.class)) == 0) {
                if ((v66 instanceof Pl) == 0) {
                    // goto LABEL_677;
                }
                // goto LABEL_675;
            }
            // goto LABEL_534;
        }
        if (((int)v698) != 0) {
            // goto LABEL_261;
        }
        // label LABEL_216:
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(42690, v697))) == 0) {
            v216 = Object.lookup();
            return;
            v218 = new Class[3];
            v218[0] = MethodHandles.Lookup.class;
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v224 = MethodType.methodType();
            return;
            v703 = v216.findStatic();
            return;
            v229 = new Class[3];
            v229[0] = Object.class;
            v229[1] = Long.TYPE;
            v229[2] = Long.TYPE;
            v238 = MethodType.methodType();
            v240 = new Object[3];
            v240[0] = v216;
            v240[1] = "\u00db";
            v240[2] = v238;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v246 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 42690, v246);
        }
        v248 = new Object[3];
        v248[0] = self.S;
        v253 = Long.valueOf();
        v248[1] = v253;
        v254 = Long.valueOf();
        v248[2] = v254;
        v258 = InternalUtil.invokeSpread();
        // label LABEL_261:
        if ((v20 > 0) && (v698 != 0)) {
            return;
        }
        if (v258 == 0) {
            // goto LABEL_318;
        }
        if (self == 0) {
            v260 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_619;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_568;
            }
        }
        if (hS.class == 0) {
            // goto LABEL_568;
        }
        if (self.w == 0) {
            // goto LABEL_568;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_568;
        }
        if (((int)(NativeSupport.raw(42693, v697))) != 0) {
            // goto LABEL_299;
        }
        if (Object.class == 0) {
            // goto LABEL_568;
        }
        if (lookup == 0) {
            // goto LABEL_568;
        }
        v263 = Object.lookup();
        // goto LABEL_568;
        v265 = env;
        if (Class.class == 0) {
            // goto LABEL_565;
        }
        v266 = NativeSupport.raw(a1, 3, Class.class, 0);
        v265 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v266, 0, MethodHandles.Lookup.class);
        v265 = env;
        if (String.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v266, 1, String.class);
        v265 = env;
        if (MethodType.class == 0) {
            // goto LABEL_565;
        }
        NativeSupport.raw(a1, v266, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_568;
        }
        v272 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_568;
        }
        // goto LABEL_568;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_568;
        }
        v274 = env;
        if (self.findStatic == 0) {
            v571 = NativeSupport.raw(a1);
            // goto LABEL_620;
        }
        v678 = NativeSupport.raw(a1, "d");
        v703 = v263.findStatic();
        // goto LABEL_568;
        v265 = env;
        // label LABEL_565:
        v571 = NativeSupport.raw(a1);
        // goto LABEL_620;
        NativeSupport.raw(a1, v278, 0, v279);
        if (Long.class == 0) {
            // label LABEL_568:
            v571 = NativeSupport.exceptionOccurred();
            // goto LABEL_620;
        }
        v260 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_619;
        }
        v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v278[1] = v284;
        v278[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_568;
        }
        v287 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_568;
        }
        v265 = env;
        if (Object.class == 0) {
            // goto LABEL_565;
        }
        v289 = NativeSupport.raw(a1, 3, Object.class, 0, v278);
        v289[0] = v263;
        v289[1] = "\u00db";
        v289[2] = v287;
        if (InternalUtil.class == 0) {
            // goto LABEL_568;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_568;
        }
        v697 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_568;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_568;
        }
        v697 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_568;
        }
        v295 = NewGlobalRef(v697);
        v697 = sub_46EF4360ED20(a1, 42693, v295);
        // label LABEL_299:
        v265 = env;
        if (Object.class == 0) {
            // goto LABEL_565;
        }
        v297 = NativeSupport.raw(a1, 3, Object.class, 0);
        v297[0] = self.w;
        if (Long.class == 0) {
            // goto LABEL_568;
        }
        if (Long.class == 0) {
            // goto LABEL_568;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_568;
        }
        v303 = Long.valueOf();
        v297[1] = v303;
        if (NativeSupport.hasException()) {
            // goto LABEL_568;
        }
        v304 = Long.valueOf();
        v297[2] = v304;
        if (NativeSupport.hasException()) {
            // goto LABEL_568;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_568;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_568;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_568;
        }
        v308 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_568;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_568;
        }
        if (DC.class == 0) {
            // goto LABEL_568;
        }
        if (self.Q == 0) {
            // goto LABEL_568;
        }
        if (v308 != 0) {
            v699 = v308.Q(v258);
            if (NativeSupport.hasException()) {
                // goto LABEL_568;
            }
            if (CFN.class == 0) {
                // goto LABEL_568;
            }
            if (self.u == 0) {
                // goto LABEL_568;
            }
            if (v698 != 0) {
                v698 = v698.u(v699);
                // label LABEL_318:
                if (((int)(NativeSupport.raw(42698, v697))) == 0) {
                    v312 = Object.lookup();
                    return;
                    v314 = new Class[3];
                    v314[0] = MethodHandles.Lookup.class;
                    v314[1] = String.class;
                    v314[2] = MethodType.class;
                    v320 = MethodType.methodType();
                    return;
                    v703 = v312.findStatic();
                    return;
                    v325 = new Class[2];
                    v325[0] = Long.TYPE;
                    v325[1] = Long.TYPE;
                    v333 = MethodType.methodType();
                    v335 = new Object[3];
                    v335[0] = v312;
                    v335[1] = "M";
                    v335[2] = v333;
                    v697 = InternalUtil.invokeMethodHandle();
                    v697 = InternalUtil.spreadOf();
                    v341 = NewGlobalRef(v697);
                    v697 = sub_46EF4360ED20(a1, 42698, v341);
                }
                v343 = new Object[2];
                v348 = Long.valueOf();
                v343[0] = v348;
                v349 = Long.valueOf();
                v343[1] = v349;
                v352 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(42700, v697))) == 0) {
                    v354 = Object.lookup();
                    return;
                    v356 = new Class[3];
                    v356[0] = MethodHandles.Lookup.class;
                    v356[1] = String.class;
                    v356[2] = MethodType.class;
                    v362 = MethodType.methodType();
                    return;
                    v705 = v354.findStatic();
                    return;
                    v367 = new Class[3];
                    v367[0] = Object.class;
                    v367[1] = Long.TYPE;
                    v367[2] = Long.TYPE;
                    v376 = MethodType.methodType();
                    v378 = new Object[3];
                    v378[0] = v354;
                    v378[1] = "M";
                    v378[2] = v376;
                    v697 = InternalUtil.invokeMethodHandle();
                    v697 = InternalUtil.spreadOf();
                    v382 = NewGlobalRef(v697);
                    v697 = sub_46EF4360ED20(a1, 42700, v382);
                }
                v384 = new Object[3];
                v384[0] = self;
                v389 = Long.valueOf();
                v384[1] = v389;
                v390 = Long.valueOf();
                v384[2] = v390;
                v393 = InternalUtil.invokeSpread();
                v700 = self.Q();
                if (v393 != 0) {
                    v699 = v393.c(v700);
                    if (v698 != 0) {
                        v700 = v698.Y();
                        if (v699 != 0) {
                            v699 = v699.A(v700);
                            v702 = v20 ^ 0x6AE89AE6B0ED;
                            if (((int)(NativeSupport.raw(42706, v697))) == 0) {
                                v706 = Object.lookup();
                                new Class[0];
                                v707 = MethodType.methodType();
                                v412 = new Class[2];
                                v412[0] = mz.class;
                                v412[1] = Long.TYPE;
                                v419 = MethodType.methodType();
                                v693 = &dbl_46EF43BC41E0[2];
                                v705 = MethodHandleNatives.linkMethodHandleConstant();
                                v425 = new Class[0];
                                v427 = MethodType.methodType();
                                return;
                                v429 = new Class[6];
                                v429[0] = MethodHandles.Lookup.class;
                                v429[1] = String.class;
                                v429[2] = MethodType.class;
                                v429[3] = MethodType.class;
                                v429[4] = MethodHandle.class;
                                v429[5] = MethodType.class;
                                v437 = MethodType.methodType();
                                return;
                                v706 = v706.findStatic();
                                return;
                                v443 = new Class[3];
                                v443[0] = hS.class;
                                v443[1] = mz.class;
                                v443[2] = Long.TYPE;
                                v450 = MethodType.methodType();
                                v455 = new Object[6];
                                v455[0] = v706;
                                v455[1] = "getAsBoolean";
                                v455[2] = v450;
                                v455[3] = v707;
                                v455[4] = v705;
                                v455[5] = v427;
                                v697 = InternalUtil.invokeMethodHandle();
                                v697 = InternalUtil.spreadOf();
                                v459 = NewGlobalRef(v697);
                                v697 = sub_46EF4360ED20(a1, 42706, v459);
                            }
                            v461 = new Object[3];
                            v461[0] = self;
                            v461[1] = v258;
                            v465 = Long.valueOf();
                            v461[2] = v465;
                            v468 = InternalUtil.invokeSpread();
                            if (v699 != 0) {
                                v699 = v699.V(v468);
                                if (((int)(NativeSupport.raw(42708, v697))) == 0) {
                                    v706 = Object.lookup();
                                    new Class[0];
                                    v707 = MethodType.methodType();
                                    v486 = new Class[1];
                                    v486[0] = F_.class;
                                    v684 = (int)(((int)(v486 >>> 32)) >>> 32);
                                    v489 = MethodType.methodType();
                                    v694 = (&dbl_46EF43BC41E0[5]) + 1;
                                    v684 = 5;
                                    v705 = MethodHandleNatives.linkMethodHandleConstant();
                                    v491 = new Class[0];
                                    v493 = MethodType.methodType();
                                    return;
                                    v495 = new Class[6];
                                    v495[0] = MethodHandles.Lookup.class;
                                    v495[1] = String.class;
                                    v495[2] = MethodType.class;
                                    v495[3] = MethodType.class;
                                    v495[4] = MethodHandle.class;
                                    v495[5] = MethodType.class;
                                    v503 = MethodType.methodType();
                                    return;
                                    v706.findStatic();
                                    return;
                                    v509 = new Class[2];
                                    v509[0] = hS.class;
                                    v509[1] = F_.class;
                                    v512 = MethodType.methodType();
                                    v516 = new Object[6];
                                    v516[0] = v706;
                                    v516[1] = "getAsBoolean";
                                    v516[2] = v512;
                                    v516[3] = v707;
                                    v516[4] = v705;
                                    v516[5] = v493;
                                    v697 = InternalUtil.invokeMethodHandle();
                                    v697 = InternalUtil.spreadOf();
                                    v520 = NewGlobalRef(v697);
                                    v697 = sub_46EF4360ED20(a1, 42708, v520);
                                }
                                v522 = new Object[2];
                                v522[0] = self;
                                v522[1] = arg0[0];
                                v526 = InternalUtil.invokeSpread();
                                if (v699 != 0) {
                                    v699 = v699.F(v526);
                                    if (v699 != 0) {
                                        v699 = v699.n();
                                        if (v352 != 0) {
                                            v698 = v352.b(v699);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                // goto LABEL_530;
                // goto LABEL_568;
            }
        }
        v260 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_568;
        // label LABEL_619:
        v571 = NativeSupport.raw(a1);
        // label LABEL_620:
        v111 = env;
        if (Pl.class == 0) {
            // goto LABEL_662;
        }
        if ((NativeSupport.raw(a1, v571, Pl.class)) == 0) {
            // goto LABEL_677;
        }
        if (((int)(NativeSupport.raw(42697, v697))) == 0) {
            v625 = Object.lookup();
            return;
            v627 = new Class[3];
            v627[0] = MethodHandles.Lookup.class;
            v627[1] = String.class;
            v627[2] = MethodType.class;
            v634 = MethodType.methodType();
            return;
            v625.findStatic();
            return;
            v639 = new Class[3];
            v639[0] = Object.class;
            v639[1] = Long.TYPE;
            v639[2] = Long.TYPE;
            v648 = MethodType.methodType();
            v650 = new Object[3];
            v650[0] = v625;
            v650[1] = "M";
            v650[2] = v648;
            v697 = InternalUtil.invokeMethodHandle();
            v697 = InternalUtil.spreadOf();
            v656 = NewGlobalRef(v697);
            v697 = sub_46EF4360ED20(a1, 42697, v656);
        }
        v658 = new Object[3];
        v658[0] = v571;
        v663 = Long.valueOf();
        v658[1] = v663;
        v664 = Long.valueOf();
        v658[2] = v664;
        v668 = InternalUtil.invokeSpread();
        if (v668 != 0) {
            // goto LABEL_129;
        }
    }

    // native EA: 0x46ef3aabd7d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean j(Object[] arg0) {
            byte v14;
            long v17;
            long v23;
            long v28;
            long v29;
            long v30;
            long v34;
            int v36;
            long v38;
            long v39;
            long v41;
            long v43;
            long v49;
            long v50;
            long v54;
            byte v56;
            long v58;
            long v59;
            long v61;
            long v63;
            long v69;
            long v70;
            long v74;
            byte v76;
            long v80;
            long v83;
            long v88;
            long v103;
            long v105;
            long v110;
            long v112;
            long v115;
            long v121;
            long v123;
            long v128;
            long v133;
            long v137;
            long v139;
            long v144;
            long v145;
            long v147;
            long v149;
            long v150;
            long v156;
            long v157;
            long v161;
            long v163;
            long v164;
            long v166;
            long v169;
            long v170;
            long v176;
            long v177;
            long v181;
            long v183;
            long v184;
            long v186;
            long v190;
            long v191;
            long v194;
            long v198;
            long v200;
            long v205;
            long v206;
            long v211;
            long v213;
            long v217;
            long v218;
            long v220;
            long v223;
            long v227;
            long v229;
            long v234;
            long v235;
            long v236;
            long v240;
            long v242;
            long v246;
            long v247;
            long v250;
            long v252;
            long v255;
            long v256;
            long v262;
            long v265;
            long v267;
            long v269;
            long v270;
            long v272;
            long v274;
            long v277;
            long v281;
            long v283;
            long v288;
            long v289;
            long v294;
            long v296;
            long v300;
            long v301;
            long v304;
            long v310;
            long v311;
            long v315;
            long v318;
            long v320;
            long v327;
            long v332;
            long v335;
            long v343;
            long v345;
            long v351;
            long v354;
            long v357;
            long v359;
            long v361;
            long v367;
            long v371;
            long v373;
            long v374;
            long v377;
            long v379;
            long v386;
            long v391;
            long v400;
            long v402;
            long v409;
            long v410;
            long v416;
            long v418;
            long v424;
            long v428;
            long v431;
            long v434;
            long v436;
            long v442;
            long v445;
            long v450;
            long v454;
            long v456;
            long v462;
            long v464;
            long v468;
            long v470;
            long v472;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v487;

        if (arg0 == 0) {
            // goto LABEL_286;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_287;
        }
        if ((arg0[0] instanceof mz) == 0) {
            // label LABEL_8:
            // goto LABEL_287;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v14 = arg0[1] instanceof Long;
        if (v14 == 0) {
            // goto LABEL_8;
        }
        if (arg0[1] == 0) {
            // label LABEL_286:
            // label LABEL_287:
            return false;
        }
        v17 = arg0[1].longValue();
        if (((int)(NativeSupport.raw(42714, v483))) == 0) {
            v484 = Object.lookup();
            return false;
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v484.findStatic();
            v486 = new Class[2];
            v486[0] = Long.TYPE;
            v486[1] = Long.TYPE;
            v103 = MethodType.methodType();
            v105 = new Object[3];
            v105[0] = v484;
            v105[1] = "M";
            v105[2] = v103;
            v483 = InternalUtil.invokeMethodHandle();
            v483 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v483);
            v483 = sub_46EF4360ED20(a1, 42714, v110);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = v17 ^ hS.ab;
        v30 = Long.valueOf();
        v23[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v36 = v34.intValue();
        if (self == 0) {
            v38 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_136;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_106;
            }
        }
        if (hS.class == 0) {
            // goto LABEL_106;
        }
        v38 = env;
        if (self.S == 0) {
            // goto LABEL_136;
        }
        v39 = NativeSupport.raw(a1, self, self.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (((int)(NativeSupport.raw(42717, v483))) != 0) {
            // goto LABEL_35;
        }
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        if (lookup == 0) {
            // goto LABEL_106;
        }
        v482 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (CallSite.class == 0) {
            // goto LABEL_106;
        }
        v41 = env;
        if (Class.class == 0) {
            // goto LABEL_197;
        }
        v115 = NativeSupport.raw(a1, 3, Class.class, 0);
        v41 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
        v41 = env;
        if (String.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v115, 1, String.class);
        v41 = env;
        if (MethodType.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v115, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_106;
        }
        v121 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (hS.class == 0) {
            // goto LABEL_106;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        v123 = env;
        if (self.findStatic == 0) {
            v112 = NativeSupport.raw(a1);
            // label LABEL_137:
            v147 = env;
            if (Pl.class == 0) {
                // goto LABEL_383;
            }
            if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                // goto LABEL_384;
            }
            if (((int)(NativeSupport.raw(42719, v483))) != 0) {
                // label LABEL_140:
                v149 = env;
                if (Object.class == 0) {
                    v145 = NativeSupport.raw(a1);
                    v147 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_383;
                    }
                    if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                        // goto LABEL_384;
                    }
                    // goto LABEL_157;
                }
                v150 = NativeSupport.raw(a1, 3, Object.class, 0);
                v150[0] = v145;
                v156 = Long.valueOf();
                v150[1] = v156;
                v157 = Long.valueOf();
                v150[2] = v157;
                v161 = InternalUtil.invokeSpread();
                v163 = env;
                if (NativeSupport.hasException()) {
                    v164 = NativeSupport.raw(a1);
                    // label LABEL_155:
                    v147 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_383;
                    }
                    if ((NativeSupport.raw(a1, v164, Pl.class)) == 0) {
                        // goto LABEL_384;
                    }
                    // label LABEL_157:
                    if (((int)(NativeSupport.raw(42721, v483))) != 0) {
                        // goto LABEL_158;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_234;
                    }
                    if (lookup == 0) {
                        // goto LABEL_234;
                    }
                    v186 = Object.lookup();
                    // goto LABEL_234;
                    v169 = env;
                    if (Class.class == 0) {
                        // goto LABEL_220;
                    }
                    v220 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v169 = env;
                    // label LABEL_220:
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_235;
                    NativeSupport.raw(a1, v220, 2, v223);
                    if (methodType == 0) {
                        // goto LABEL_234;
                    }
                    v227 = Object.methodType();
                    // goto LABEL_234;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_234;
                    }
                    v229 = env;
                    if (self.findStatic == 0) {
                        v184 = NativeSupport.raw(a1);
                        // goto LABEL_235;
                    }
                    v470 = NativeSupport.raw(a1, "d");
                    v186.findStatic();
                    if (Pl.class == 0) {
                        // goto LABEL_321;
                    }
                    v234 = env;
                    v357 = NativeSupport.raw(a1);
                    // goto LABEL_343;
                    NativeSupport.raw(a1, v235, 0, v236);
                    v240 = env;
                    if (Long.TYPE == 0) {
                        v357 = NativeSupport.raw(a1);
                        // label LABEL_343:
                        if ((v357 instanceof Pl) == 0) {
                            // goto LABEL_384;
                        }
                        // goto LABEL_237;
                    }
                    v242 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v235[1] = v242;
                    v235[2] = Long.TYPE;
                    v246 = Object.methodType();
                    v409 = env;
                    if (Object.class == 0) {
                        v247 = NativeSupport.raw(a1);
                        // label LABEL_218:
                        if ((v247 instanceof Pl) == 0) {
                            // goto LABEL_384;
                        }
                        // goto LABEL_237;
                    }
                    v410 = NativeSupport.raw(a1, 3, Object.class, 0, v235);
                    v410[0] = v186;
                    v410[1] = "M";
                    v410[2] = v246;
                    v483 = InternalUtil.invokeMethodHandle();
                    v483 = InternalUtil.spreadOf();
                    v416 = NewGlobalRef(v483);
                    v483 = sub_46EF4360ED20(a1, 42721, v416);
                    // label LABEL_158:
                    v169 = env;
                    v170 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v170[0] = v247;
                    v176 = Long.valueOf();
                    v170[1] = v176;
                    v177 = Long.valueOf();
                    v170[2] = v177;
                    v181 = InternalUtil.invokeSpread();
                    v183 = env;
                    if (NativeSupport.hasException()) {
                        v184 = NativeSupport.raw(a1);
                        // label LABEL_235:
                        v147 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_383;
                        }
                        if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
                            // goto LABEL_384;
                        }
                        // goto LABEL_237;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v181 != 0) {
                            Throw(v181);
                        } else {
                            v252 = env;
                            if (NullPointerException.class == 0) {
                                v184 = NativeSupport.raw(a1);
                                // goto LABEL_235;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_234:
                    v184 = NativeSupport.exceptionOccurred();
                    // goto LABEL_235;
                    // goto LABEL_220;
                    v247 = NativeSupport.exceptionOccurred();
                    // goto LABEL_218;
                    v357 = NativeSupport.exceptionOccurred();
                    // goto LABEL_343;
                    v145 = NativeSupport.exceptionOccurred();
                    v147 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_383;
                    }
                    if ((NativeSupport.raw(a1, v145, Pl.class)) == 0) {
                        // goto LABEL_384;
                    }
                    // goto LABEL_237;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v161 != 0) {
                        Throw(v161);
                    } else {
                        v250 = env;
                        if (NullPointerException.class == 0) {
                            v164 = NativeSupport.raw(a1);
                            // goto LABEL_155;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_154:
                v164 = NativeSupport.exceptionOccurred();
                // goto LABEL_155;
            }
            if (Object.class == 0) {
                // goto LABEL_154;
            }
            if (lookup == 0) {
                // goto LABEL_154;
            }
            v166 = Object.lookup();
            // goto LABEL_154;
            v190 = env;
            if (Class.class == 0) {
                // goto LABEL_198;
            }
            v191 = NativeSupport.raw(a1, 3, Class.class, 0);
            v190 = env;
            // label LABEL_198:
            v164 = NativeSupport.raw(a1);
            // goto LABEL_155;
            NativeSupport.raw(a1, v191, 2, v194);
            if (methodType == 0) {
                // goto LABEL_154;
            }
            v198 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            // goto LABEL_154;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_154;
            }
            v200 = env;
            if (self.findStatic == 0) {
                v164 = NativeSupport.raw(a1);
                // goto LABEL_155;
            }
            v468 = NativeSupport.raw(a1, "d");
            v166.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
            if (Pl.class == 0) {
                // goto LABEL_321;
            }
            v205 = env;
            v206 = NativeSupport.raw(a1, 3, Class.class, 0, v468, v198);
            v205 = env;
            NativeSupport.raw(a1, v206, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_196:
                v218 = NativeSupport.exceptionOccurred();
                // goto LABEL_340;
            }
            v211 = env;
            if (Long.TYPE == 0) {
                v218 = NativeSupport.raw(a1);
                // goto LABEL_340;
            }
            v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v206[1] = v213;
            v206[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_196;
            }
            v217 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            v205 = env;
            v361 = NativeSupport.raw(a1, 3, Object.class, 0, v206);
            v361[0] = v166;
            v361[1] = "M";
            v361[2] = v217;
            v483 = InternalUtil.invokeMethodHandle();
            v483 = InternalUtil.spreadOf();
            v367 = NewGlobalRef(v483);
            v483 = sub_46EF4360ED20(a1, 42719, v367);
            // goto LABEL_140;
            // goto LABEL_196;
            v218 = NativeSupport.raw(a1);
            // label LABEL_340:
            if ((v218 instanceof Pl) == 0) {
                // goto LABEL_384;
            }
            // goto LABEL_157;
        }
        NativeSupport.raw(a1, "d");
        v485 = Pl.class.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (Boolean.class == 0) {
            // goto LABEL_106;
        }
        v38 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_136:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_137;
        }
        v486 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v41 = env;
        if (Class.class == 0) {
            // goto LABEL_197;
        }
        v128 = NativeSupport.raw(a1, 3, Class.class, 0);
        v41 = env;
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v128, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_106:
            v112 = NativeSupport.exceptionOccurred();
            // goto LABEL_137;
        }
        v38 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_136;
        }
        v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v128[1] = v133;
        v128[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_106;
        }
        v137 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v41 = env;
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        v139 = NativeSupport.raw(a1, 3, Object.class, 0, v128, v121);
        v139[0] = Pl.class;
        v139[1] = "\u00db";
        v139[2] = v137;
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_106;
        }
        v483 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_106;
        }
        v483 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v144 = NewGlobalRef(v483);
        v483 = sub_46EF4360ED20(a1, 42717, v144);
        // label LABEL_35:
        v41 = env;
        if (Object.class == 0) {
            // label LABEL_197:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_137;
        }
        v43 = NativeSupport.raw(a1, 3, Object.class, 0);
        v43[0] = v39;
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        if (Long.class == 0) {
            // goto LABEL_106;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_106;
        }
        v49 = Long.valueOf();
        v43[1] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        v50 = Long.valueOf();
        v43[2] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_106;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_106;
        }
        v54 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (Boolean.class == 0) {
            // goto LABEL_106;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_106;
        }
        v56 = v54.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_106;
        }
        if (v56 == 0) {
            return false;
        }
        if (((arg0[0] == 0) || (v29 < 0)) || (v36 == 0)) {
            // goto LABEL_71;
        }
        if (self == 0) {
            v58 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_435;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_347;
            }
        }
        if (hS.class == 0) {
            // goto LABEL_347;
        }
        v58 = env;
        if (self.S == 0) {
            // label LABEL_435:
            v371 = NativeSupport.raw(a1);
            // goto LABEL_436;
        }
        v59 = NativeSupport.raw(a1, self, self.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_347;
        }
        if (((int)(NativeSupport.raw(42724, v483))) != 0) {
            // goto LABEL_57;
        }
        // label LABEL_347:
        v371 = NativeSupport.exceptionOccurred();
        // goto LABEL_436;
        v61 = env;
        if (Class.class == 0) {
            // goto LABEL_441;
        }
        v428 = NativeSupport.raw(a1, 3, Class.class, 0);
        v61 = env;
        // label LABEL_441:
        v371 = NativeSupport.raw(a1);
        // goto LABEL_436;
        NativeSupport.raw(a1, v137, 2, v431);
        if (methodType == 0) {
            // goto LABEL_347;
        }
        v434 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_347;
        }
        if (hS.class == 0) {
            // goto LABEL_347;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_347;
        }
        v436 = env;
        NativeSupport.raw(a1, "d");
        v485 = InternalUtil.class.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_347;
        }
        if (Boolean.class == 0) {
            // goto LABEL_347;
        }
        v58 = env;
        v487 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v61 = env;
        if (Class.class == 0) {
            // goto LABEL_441;
        }
        v442 = NativeSupport.raw(a1, 4, Class.class, 0);
        v61 = env;
        if (Object.class == 0) {
            // goto LABEL_441;
        }
        NativeSupport.raw(a1, v442, 0, Object.class);
        v445 = env;
        NativeSupport.raw(a1, v442, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_347;
        }
        v58 = env;
        v450 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v442[2] = v450;
        v442[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_347;
        }
        v454 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_347;
        }
        v61 = env;
        v456 = NativeSupport.raw(a1, 3, Object.class, 0, v442, v434);
        v456[0] = InternalUtil.class;
        v456[1] = "\u00db";
        v456[2] = v454;
        v483 = InternalUtil.invokeMethodHandle();
        v483 = InternalUtil.spreadOf();
        v462 = NewGlobalRef(v483);
        v483 = sub_46EF4360ED20(a1, 42724, v462);
        // label LABEL_57:
        v61 = env;
        v63 = NativeSupport.raw(a1, 4, Object.class, 0);
        v63[0] = v59;
        v63[1] = arg0[0];
        v69 = Long.valueOf();
        v63[2] = v69;
        v70 = Long.valueOf();
        v63[3] = v70;
        v74 = InternalUtil.invokeSpread();
        v76 = v74.booleanValue();
        if (v76 == 0) {
            return false;
        }
        // label LABEL_71:
        if (self != 0) {
            self.C();
            return false;
        } else {
            v373 = env;
            if (NullPointerException.class == 0) {
                v374 = NativeSupport.raw(a1);
                // label LABEL_351:
                v147 = env;
                if ((NativeSupport.raw(a1, v374, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(42733, v483))) == 0) {
                        v377 = Object.lookup();
                        return false;
                        v379 = new Class[3];
                        v379[0] = MethodHandles.Lookup.class;
                        v379[1] = String.class;
                        v379[2] = MethodType.class;
                        v386 = MethodType.methodType();
                        return false;
                        v482 = v377.findStatic();
                        v391 = new Class[3];
                        v391[0] = Object.class;
                        v391[1] = Long.TYPE;
                        v391[2] = Long.TYPE;
                        v400 = MethodType.methodType();
                        v402 = new Object[3];
                        v402[0] = v377;
                        v402[1] = "M";
                        v402[2] = v400;
                        v483 = InternalUtil.invokeMethodHandle();
                        v483 = InternalUtil.spreadOf();
                        v351 = NewGlobalRef(v483);
                        // label LABEL_382:
                        v483 = sub_46EF4360ED20(a1, 42733, v351);
                        // goto LABEL_276;
                    }
                    // goto LABEL_276;
                }
                // label LABEL_384:
                v354 = env;
                // goto LABEL_385;
                // label LABEL_383:
                NativeSupport.raw(a1);
                // goto LABEL_384;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v374 = NativeSupport.exceptionOccurred();
        // goto LABEL_351;
        // goto LABEL_347;
        // goto LABEL_441;
        // goto LABEL_347;
        // goto LABEL_441;
        // goto LABEL_435;
        v371 = NativeSupport.raw(a1);
        // label LABEL_436:
        v464 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_384;
        }
        if ((NativeSupport.raw(a1, v371, Pl.class)) == 0) {
            if ((v371 instanceof Pl) == 0) {
                // goto LABEL_384;
            }
            // goto LABEL_275;
        }
        // label LABEL_237:
        if (((int)(NativeSupport.raw(42727, v483))) != 0) {
            // goto LABEL_238;
        }
        if (Object.class == 0) {
            // goto LABEL_252;
        }
        if (lookup == 0) {
            // goto LABEL_252;
        }
        v272 = Object.lookup();
        // goto LABEL_252;
        v255 = env;
        if (Class.class == 0) {
            // goto LABEL_272;
        }
        v274 = NativeSupport.raw(a1, 3, Class.class, 0);
        v255 = env;
        // label LABEL_272:
        v270 = NativeSupport.raw(a1);
        // goto LABEL_273;
        NativeSupport.raw(a1, v274, 2, v277);
        if (methodType == 0) {
            // goto LABEL_252;
        }
        v281 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        // goto LABEL_252;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_252;
        }
        v283 = env;
        if (self.findStatic == 0) {
            v270 = NativeSupport.raw(a1);
            // goto LABEL_273;
        }
        v472 = NativeSupport.raw(a1, "d");
        v272.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_252;
        }
        if (Pl.class == 0) {
            // label LABEL_321:
            v315 = NativeSupport.exceptionOccurred();
            // label LABEL_322:
            v354 = env;
            // label LABEL_385:
            NativeSupport.raw(a1, v315);
            return false;
        }
        v288 = env;
        if (Class.class == 0) {
            // goto LABEL_402;
        }
        v289 = NativeSupport.raw(a1, 3, Class.class, 0, v472, v281);
        v288 = env;
        if (Object.class == 0) {
            // goto LABEL_402;
        }
        NativeSupport.raw(a1, v289, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_271:
            v301 = NativeSupport.exceptionOccurred();
            // goto LABEL_403;
        }
        v294 = env;
        if (Long.TYPE == 0) {
            v301 = NativeSupport.raw(a1);
            // goto LABEL_403;
        }
        v296 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v289[1] = v296;
        v289[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_271;
        }
        v300 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v288 = env;
        if (Object.class == 0) {
            // label LABEL_402:
            v301 = NativeSupport.raw(a1);
            // label LABEL_403:
            if ((v301 instanceof Pl) == 0) {
                // goto LABEL_384;
            }
            // goto LABEL_275;
        }
        v418 = NativeSupport.raw(a1, 3, Object.class, 0, v289);
        v418[0] = v272;
        v418[1] = "M";
        v418[2] = v300;
        if (InternalUtil.class == 0) {
            // goto LABEL_271;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_271;
        }
        v483 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_271;
        }
        v483 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_271;
        }
        v424 = NewGlobalRef(v483);
        v483 = sub_46EF4360ED20(a1, 42727, v424);
        // label LABEL_238:
        v255 = env;
        if (Object.class == 0) {
            // goto LABEL_272;
        }
        v256 = NativeSupport.raw(a1, 3, Object.class, 0);
        v256[0] = v301;
        if (Long.class == 0) {
            // goto LABEL_252;
        }
        if (Long.class == 0) {
            // goto LABEL_252;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_252;
        }
        v262 = Long.valueOf();
        v256[1] = v262;
        // label LABEL_252:
        v270 = NativeSupport.exceptionOccurred();
        // goto LABEL_273;
        v267 = v265.method();
        v269 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v267 != 0) {
                Throw(v267);
            } else {
                v359 = env;
                if (NullPointerException.class == 0) {
                    v270 = NativeSupport.raw(a1);
                    // goto LABEL_273;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // goto LABEL_252;
        v270 = NativeSupport.raw(a1);
        // label LABEL_273:
        v147 = env;
        if (Pl.class == 0) {
            // goto LABEL_383;
        }
        if ((NativeSupport.raw(a1, v270, Pl.class)) == 0) {
            // goto LABEL_384;
        }
        // label LABEL_275:
        if (((int)(NativeSupport.raw(42730, v483))) == 0) {
            v318 = Object.lookup();
            return false;
            v320 = new Class[3];
            v320[0] = MethodHandles.Lookup.class;
            v320[1] = String.class;
            v320[2] = MethodType.class;
            v327 = MethodType.methodType();
            return false;
            v318.findStatic();
            return false;
            v332 = new Class[3];
            v335 = env;
            NativeSupport.raw(a1, v332, 0, Object.class);
            v332[1] = Long.TYPE;
            v332[2] = Long.TYPE;
            v343 = MethodType.methodType();
            v345 = new Object[3];
            v345[0] = v318;
            v345[1] = "M";
            v345[2] = v343;
            v483 = InternalUtil.invokeMethodHandle();
            v483 = InternalUtil.spreadOf();
            v351 = NewGlobalRef(v483);
            // goto LABEL_382;
        }
        // label LABEL_276:
        v304 = new Object[3];
        v304[0] = v270;
        v310 = Long.valueOf();
        v304[1] = v310;
        v311 = Long.valueOf();
        v304[2] = v311;
        v315 = InternalUtil.invokeSpread();
        if (v315 == 0) {
            // goto LABEL_286;
        }
        // goto LABEL_322;
    }

    // native EA: 0x46ef3aac2920  ((La/cC;)La/oD;)
    // lift confidence: low
    public oD f(cC arg0) {
            long v9;
            long v10;
            long v16;
            long v17;
            long v21;
            long v23;
            long v25;
            long v27;
            long v29;
            long v36;
            long v38;
            long v42;
            long v46;
            long v49;
            long v52;
            long v54;
            long v60;
            byte v61;
            long v63;
            long v69;
            long v70;
            long v76;
            long v78;
            long v81;
            long v85;
            long v90;
            long v95;
            long v98;
            long v100;
            long v106;
            long v109;
            long v111;
            long v117;
            long v118;
            long v122;
            long v123;
            long v127;
            long v129;
            long v136;
            long v141;
            long v144;
            long v152;
            long v154;
            long v160;
            long v163;
            long v164;
            long v168;
            long v169;

        if (((int)(NativeSupport.raw(42713, v168))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v27 = Object.lookup();
            // goto LABEL_19;
            v9 = env;
            if (Class.class == 0) {
                // goto LABEL_87;
            }
            v29 = NativeSupport.raw(a1, 3, Class.class, 0);
            v9 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v29, 0, MethodHandles.Lookup.class);
            v9 = env;
            if (String.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v29, 1, String.class);
            v9 = env;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v29, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v36 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            // goto LABEL_19;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v38 = env;
            if (self.findStatic == 0) {
                // goto LABEL_134;
            }
            v163 = NativeSupport.raw(a1, "d");
            v169 = v27.findStatic();
            // goto LABEL_19;
            v9 = env;
            if (Class.class == 0) {
                // goto LABEL_87;
            }
            v42 = NativeSupport.raw(a1, 2, Class.class, 0, v163, v36);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v46 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_45;
            }
            v49 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v42[0] = v49;
            v42[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v52 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v9 = env;
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            v54 = NativeSupport.raw(a1, 3, Object.class, 0, v42);
            v54[0] = v27;
            v54[1] = "\u00e9";
            v54[2] = v52;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v168 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v168 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v60 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(a1, 42713, v60);
        }
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        v10 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v16 = Long.valueOf();
        v10[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v17 = Long.valueOf();
        v10[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_19;
        }
        v21 = InternalUtil.invokeSpread();
        v23 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_15:
            v25 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        v61 = NativeSupport.raw(a1);
        v46 = env;
        if (v61 != 0) {
            // goto LABEL_45;
        }
        if ((NativeSupport.raw(a1, arg0, v21)) == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(42715, v168))) != 0) {
            // label LABEL_48:
            v9 = env;
            v63 = NativeSupport.raw(a1, 2, Object.class, 0, v10);
            v69 = Long.valueOf();
            v63[0] = v69;
            v70 = Long.valueOf();
            v63[1] = v70;
            InternalUtil.invokeSpread();
            v23 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_15;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_19;
            // goto LABEL_87;
        }
        // label LABEL_19:
        v25 = NativeSupport.exceptionOccurred();
        // goto LABEL_88;
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_87;
        }
        v78 = NativeSupport.raw(a1, 3, Class.class, 0);
        v9 = env;
        // label LABEL_87:
        v25 = NativeSupport.raw(a1);
        // goto LABEL_88;
        NativeSupport.raw(a1, v78, 2, v81);
        if (methodType == 0) {
            // goto LABEL_19;
        }
        v85 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        // goto LABEL_19;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v38 = env;
        v164 = NativeSupport.raw(a1, "d");
        v169 = v76.findStatic();
        // goto LABEL_19;
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_87;
        }
        v90 = NativeSupport.raw(a1, 2, Class.class, 0, v164, v85);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v46 = env;
        v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v90[0] = v95;
        v90[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        v98 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v9 = env;
        v100 = NativeSupport.raw(a1, 3, Object.class, 0, v90);
        v100[0] = v76;
        v100[1] = "\u00e9";
        v100[2] = v98;
        v168 = InternalUtil.invokeMethodHandle();
        v168 = InternalUtil.spreadOf();
        v106 = NewGlobalRef(v168);
        v168 = sub_46EF4360ED20(a1, 42715, v106);
        // goto LABEL_48;
        // goto LABEL_19;
        // goto LABEL_87;
        // label LABEL_45:
        v25 = NativeSupport.raw(a1);
        // goto LABEL_88;
        // label LABEL_134:
        v25 = NativeSupport.raw(a1);
        // label LABEL_88:
        v109 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
            // label LABEL_103:
            v123 = env;
            // goto LABEL_104;
        }
        if (((int)(NativeSupport.raw(42718, v168))) == 0) {
            v127 = Object.lookup();
            return null;
            v129 = new Class[3];
            v129[0] = MethodHandles.Lookup.class;
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v136 = MethodType.methodType();
            return null;
            v127.findStatic();
            return null;
            v141 = new Class[3];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, Object.class);
            v141[1] = Long.TYPE;
            v141[2] = Long.TYPE;
            v152 = MethodType.methodType();
            v154 = new Object[3];
            v154[0] = v127;
            v154[1] = "M";
            v154[2] = v152;
            v168 = InternalUtil.invokeMethodHandle();
            v168 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(a1, 42718, v160);
        }
        v111 = new Object[3];
        v111[0] = v25;
        v117 = Long.valueOf();
        v111[1] = v117;
        v118 = Long.valueOf();
        v111[2] = v118;
        v122 = InternalUtil.invokeSpread();
        if (v122 != 0) {
            v123 = env;
            // label LABEL_104:
            NativeSupport.raw(a1, v122);
            return null;
        }
    }

    public void x(cC arg0, J arg1, Dw arg2) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3aac4400  (()Z)
    // lift confidence: medium
    protected boolean V() {
        return false;
    }

    // native EA: 0x46ef3aac4410  (()Z)
    // lift confidence: medium
    protected boolean v() {
        return true;
    }

    // native EA: 0x46ef3aac4420  (()Z)
    // lift confidence: high
    protected boolean D() {
        if (self != 0) {
            self.Z();
        }
            return (self.Z() != 0);
    }

    // native EA: 0x46ef3aac4500  ((La/F_;)Z)
    // lift confidence: medium
    protected boolean o(F_ arg0) {
            long v12;
            long v16;
            long v21;
            long v26;
            long v27;
            long v31;
            long v36;
            long v38;
            long v41;
            long v46;
            long v52;
            long v54;
            long v58;
            long v67;
            long v69;
            long v75;
            long v79;
            long v80;
            long v84;

        if (self != 0) {
            v12 = self.Y();
            self.E();
            if (((int)(NativeSupport.raw(42723, v79))) == 0) {
                v36 = Object.lookup();
                return false;
                v38 = new Class[3];
                v41 = env;
                NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
                v38[1] = String.class;
                v38[2] = MethodType.class;
                v46 = MethodType.methodType();
                return false;
                v80 = v36.findStatic();
                v52 = env;
                v84 = NativeSupport.raw(a1, Boolean.class);
                v54 = new Class[6];
                v54[0] = Object.class;
                v54[1] = Object.class;
                v54[2] = Object.class;
                v58 = env;
                NativeSupport.raw(a1, v54, 3, Boolean.TYPE);
                v54[4] = Long.TYPE;
                v54[5] = Long.TYPE;
                v67 = MethodType.methodType();
                v69 = new Object[3];
                v69[0] = v36;
                v69[1] = "\u00db";
                v69[2] = v67;
                v79 = InternalUtil.invokeMethodHandle();
                v79 = InternalUtil.spreadOf();
                v75 = NewGlobalRef(v79);
                v79 = sub_46EF4360ED20(a1, 42723, v75);
            }
            v16 = new Object[6];
            v16[0] = self.S;
            v16[1] = arg0;
            v16[2] = v12;
            v21 = Boolean.valueOf();
            v16[3] = v21;
            v26 = Long.valueOf();
            v16[4] = v26;
            v27 = Long.valueOf();
            v16[5] = v27;
            v31 = InternalUtil.invokeSpread();
            v31.booleanValue();
        }
    }

    // native EA: 0x46ef3aac5200  ((La/F_;)V)
    // lift confidence: medium
    protected void j(F_ arg0) {
            long v12;
            long v16;
            long v21;
            long v26;
            long v27;
            long v35;
            long v38;
            long v43;
            long v49;
            long v52;
            long v65;
            long v67;
            long v73;
            long v77;
            long v78;
            long v81;

        if (self != 0) {
            v12 = self.Y();
            self.E();
            if (((int)(NativeSupport.raw(42726, v77))) == 0) {
                v81 = Object.lookup();
                return;
                v35 = new Class[3];
                v38 = env;
                NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
                v35[1] = String.class;
                v35[2] = MethodType.class;
                v43 = MethodType.methodType();
                return;
                v78 = v81.findStatic();
                v49 = new Class[6];
                v49[0] = Object.class;
                v49[1] = Object.class;
                v52 = env;
                NativeSupport.raw(a1, v49, 2, Object.class);
                v49[3] = Boolean.TYPE;
                v49[4] = Long.TYPE;
                v49[5] = Long.TYPE;
                v65 = MethodType.methodType();
                v67 = new Object[3];
                v67[0] = v81;
                v67[1] = "\u00db";
                v67[2] = v65;
                v77 = InternalUtil.invokeMethodHandle();
                v77 = InternalUtil.spreadOf();
                v73 = NewGlobalRef(v77);
                v77 = sub_46EF4360ED20(a1, 42726, v73);
            }
            v16 = new Object[6];
            v16[0] = self.S;
            v16[1] = arg0;
            v16[2] = v12;
            v21 = Boolean.valueOf();
            v16[3] = v21;
            v26 = Long.valueOf();
            v16[4] = v26;
            v27 = Long.valueOf();
            v16[5] = v27;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3aac5ed0  (()La/M3;)
    // lift confidence: medium
    protected M3 g() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v23;
            long v28;
            long v29;
            long v33;
            int v35;
            long v38;
            long v40;
            long v47;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v88;
            long v91;
            long v100;
            long v102;
            long v108;
            long v117;
            long v118;

        if (((int)(NativeSupport.raw(42729, v117))) == 0) {
            v38 = Object.lookup();
            return null;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v118 = v38.findStatic();
            return null;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "M";
            v63[2] = v61;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 42729, v69);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42731, v117))) == 0) {
            v72 = Object.lookup();
            return null;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v80 = MethodType.methodType();
            return null;
            v72.findStatic();
            v88 = new Class[3];
            v91 = env;
            NativeSupport.raw(a1, v88, 0, Object.class);
            v88[1] = Long.TYPE;
            v88[2] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v72;
            v102[1] = "\u00db";
            v102[2] = v100;
            v117 = InternalUtil.invokeMethodHandle();
            v117 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v117);
            v117 = sub_46EF4360ED20(a1, 42731, v108);
        }
        v23 = new Object[3];
        v23[0] = self.I;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        v35 = v33.intValue();
        if (v18 != 0) {
            if ((v35 >= 0) && (v35 < v18.length)) {
                v18[(int)v35];
                return null;
            }
        }
    }

    // native EA: 0x46ef3aac7230  (()La/F_;)
    // lift confidence: medium
    protected F_ S() {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v34;
            long v35;
            long v41;
            long v43;
            long v50;
            long v58;
            long v61;
            long v70;
            long v72;
            long v78;
            long v80;
            long v82;
            long v88;
            long v93;
            long v98;
            long v107;
            long v109;
            long v113;
            long v119;
            long v120;

        if (((int)(NativeSupport.raw(42734, v119))) == 0) {
            v41 = Object.lookup();
            return null;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            return null;
            v41.findStatic();
            v58 = new Class[3];
            v61 = env;
            NativeSupport.raw(a1, v58, 0, Object.class);
            v58[1] = Long.TYPE;
            v58[2] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v41;
            v72[1] = "\u00db";
            v72[2] = v70;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v78 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 42734, v78);
        }
        v11 = new Object[3];
        v11[0] = self.u;
        v16 = Long.valueOf();
        v11[1] = v16;
        v17 = Long.valueOf();
        v11[2] = v17;
        v21 = InternalUtil.invokeSpread();
        v21.intValue();
        if (((int)(NativeSupport.raw(42735, v119))) == 0) {
            v80 = Object.lookup();
            return null;
            v82 = new Class[3];
            v82[0] = MethodHandles.Lookup.class;
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v88 = MethodType.methodType();
            return null;
            v120 = v80.findStatic();
            return null;
            v93 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v93, 0, Integer.TYPE);
            v93[1] = Long.TYPE;
            v93[2] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v80;
            v109[1] = "M";
            v109[2] = v107;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 42735, v113);
        }
        v24 = new Object[3];
        v29 = Integer.valueOf();
        v24[0] = v29;
        v34 = Long.valueOf();
        v24[1] = v34;
        v35 = Long.valueOf();
        v24[2] = v35;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3aac8610  (()La/He;)
    // lift confidence: low
    protected He Y() {
            long v8;
            long v9;
            long v11;
            long v13;
            long v19;
            long v20;
            long v24;
            byte v26;
            long v28;
            long v34;
            long v35;
            long v40;
            long v41;
            long v44;
            long v46;
            long v53;
            long v55;
            long v62;
            long v68;
            long v72;
            long v74;
            long v80;
            long v82;
            long v87;
            long v88;
            long v93;
            long v95;
            long v98;
            long v102;
            long v107;
            long v112;
            long v115;
            long v117;
            long v123;
            long v126;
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
            long v180;
            long v182;
            long v189;
            long v194;
            long v202;
            long v204;
            long v210;
            long v212;
            long v218;
            long v219;

        if (self == 0) {
            v8 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_104;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
        }
        if (hS.class == 0) {
            // goto LABEL_37;
        }
        v8 = env;
        if (self.d == 0) {
            // label LABEL_104:
            v41 = NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        v9 = NativeSupport.raw(a1, self, self.d);
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if (((int)(NativeSupport.raw(42737, v218))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_37;
            }
            if (lookup == 0) {
                // goto LABEL_37;
            }
            v44 = Object.lookup();
            // goto LABEL_37;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_151;
            }
            v46 = NativeSupport.raw(a1, 3, Class.class, 0);
            v11 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v11 = env;
            if (String.class == 0) {
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, v46, 1, String.class);
            v11 = env;
            if (MethodType.class == 0) {
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, v46, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_37;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            // goto LABEL_37;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_37;
            }
            v55 = env;
            if (self.findStatic == 0) {
                // goto LABEL_154;
            }
            NativeSupport.raw(a1, "d");
            v44.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            if (Boolean.class == 0) {
                // goto LABEL_37;
            }
            v8 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_104;
            }
            v219 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_151;
            }
            v62 = NativeSupport.raw(a1, 3, Class.class, 0);
            v11 = env;
            if (Object.class == 0) {
                // goto LABEL_151;
            }
            NativeSupport.raw(a1, v62, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_37;
            }
            v8 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_104;
            }
            v68 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v62[1] = v68;
            v62[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_37;
            }
            v72 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            v11 = env;
            if (Object.class == 0) {
                // goto LABEL_151;
            }
            v74 = NativeSupport.raw(a1, 3, Object.class, 0, v62, v53);
            v74[0] = v44;
            v74[1] = "\u00db";
            v74[2] = v72;
            if (InternalUtil.class == 0) {
                // goto LABEL_37;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_37;
            }
            v218 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_37;
            }
            v218 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            v80 = NewGlobalRef(v218);
            v218 = sub_46EF4360ED20(a1, 42737, v80);
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_151;
        }
        v13 = NativeSupport.raw(a1, 3, Object.class, 0);
        v13[0] = v9;
        if (Long.class == 0) {
            // goto LABEL_37;
        }
        if (Long.class == 0) {
            // goto LABEL_37;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_37;
        }
        v19 = Long.valueOf();
        v13[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        v20 = Long.valueOf();
        v13[2] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_37;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_37;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_37;
        }
        v24 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if (Boolean.class == 0) {
            // goto LABEL_37;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_37;
        }
        v26 = v24.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if (v26 != 0) {
            if (((int)(NativeSupport.raw(42741, v218))) != 0) {
                // goto LABEL_24;
            }
            // label LABEL_37:
            v41 = NativeSupport.exceptionOccurred();
            // goto LABEL_105;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_151;
            }
            v95 = NativeSupport.raw(a1, 3, Class.class, 0);
            v11 = env;
            // label LABEL_151:
            v41 = NativeSupport.raw(a1);
            // goto LABEL_105;
            NativeSupport.raw(a1, v95, 2, v98);
            if (methodType == 0) {
                // goto LABEL_37;
            }
            v102 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            // goto LABEL_37;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_37;
            }
            v55 = env;
            v212 = NativeSupport.raw(a1, "d");
            v219 = v93.findStatic();
            // goto LABEL_37;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_151;
            }
            v107 = NativeSupport.raw(a1, 2, Class.class, 0, v212, v102);
            if (Long.class == 0) {
                // goto LABEL_37;
            }
            v8 = env;
            v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v107[0] = v112;
            v107[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_37;
            }
            v115 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            v11 = env;
            v117 = NativeSupport.raw(a1, 3, Object.class, 0, v107);
            v117[0] = v93;
            v117[1] = "\u00e9";
            v117[2] = v115;
            v218 = InternalUtil.invokeMethodHandle();
            v218 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v218);
            v218 = sub_46EF4360ED20(a1, 42741, v123);
            // label LABEL_24:
            v11 = env;
            v28 = NativeSupport.raw(a1, 2, Object.class, 0);
            v34 = Long.valueOf();
            v28[0] = v34;
            v35 = Long.valueOf();
            v28[1] = v35;
            InternalUtil.invokeSpread();
            v40 = env;
            if (NativeSupport.hasException()) {
                v41 = NativeSupport.raw(a1);
                // goto LABEL_105;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_37;
            // goto LABEL_151;
            // goto LABEL_37;
            // goto LABEL_151;
            // goto LABEL_104;
            // label LABEL_154:
            v41 = NativeSupport.raw(a1);
            // label LABEL_105:
            v126 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v41, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(42744, v218))) == 0) {
                        v144 = Object.lookup();
                        return null;
                        v146 = new Class[3];
                        v146[0] = MethodHandles.Lookup.class;
                        v146[1] = String.class;
                        v146[2] = MethodType.class;
                        v153 = MethodType.methodType();
                        return null;
                        v144.findStatic();
                        return null;
                        v158 = new Class[3];
                        v161 = env;
                        NativeSupport.raw(a1, v158, 0, Object.class);
                        v158[1] = Long.TYPE;
                        v158[2] = Long.TYPE;
                        v169 = MethodType.methodType();
                        v171 = new Object[3];
                        v171[0] = v144;
                        v171[1] = "M";
                        v171[2] = v169;
                        v218 = InternalUtil.invokeMethodHandle();
                        v218 = InternalUtil.spreadOf();
                        v177 = NewGlobalRef(v218);
                        v218 = sub_46EF4360ED20(a1, 42744, v177);
                    }
                    v128 = new Object[3];
                    v128[0] = v41;
                    v134 = Long.valueOf();
                    v128[1] = v134;
                    v135 = Long.valueOf();
                    v128[2] = v135;
                    v139 = InternalUtil.invokeSpread();
                    if (v139 != 0) {
                        v140 = env;
                        // label LABEL_121:
                        NativeSupport.raw(a1, v139);
                        return null;
                    }
                    return null;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v140 = env;
            // goto LABEL_121;
        }
        if (((int)(NativeSupport.raw(42747, v218))) == 0) {
            v180 = Object.lookup();
            return null;
            v182 = new Class[3];
            v182[0] = MethodHandles.Lookup.class;
            v182[1] = String.class;
            v182[2] = MethodType.class;
            v189 = MethodType.methodType();
            return null;
            v219 = v180.findStatic();
            return null;
            v194 = new Class[2];
            v194[0] = Long.TYPE;
            v194[1] = Long.TYPE;
            v202 = MethodType.methodType();
            v204 = new Object[3];
            v204[0] = v180;
            v204[1] = "\u00e9";
            v204[2] = v202;
            v218 = InternalUtil.invokeMethodHandle();
            v218 = InternalUtil.spreadOf();
            v210 = NewGlobalRef(v218);
            v218 = sub_46EF4360ED20(a1, 42747, v210);
        }
        v82 = new Object[2];
        v87 = Long.valueOf();
        v82[0] = v87;
        v88 = Long.valueOf();
        v82[1] = v88;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3aacaaf0  ((Z)La/M3;)
    // lift confidence: low
    protected M3 X(boolean arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            double v45;
            long v48;
            long v51;
            long v59;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v90;
            long v92;
            long v93;
            long v99;
            long v100;
            long v104;
            long v106;
            long v107;
            long v109;
            long v111;
            long v114;
            long v117;
            long v121;
            long v127;
            long v132;
            long v136;
            long v138;
            long v144;
            long v146;
            long v149;
            long v153;
            long v155;
            long v160;
            long v161;
            long v166;
            long v168;
            long v171;
            long v172;
            long v176;
            long v181;
            long v182;
            long v186;
            long v187;
            long v190;
            long v192;
            long v199;
            long v204;
            long v213;
            long v215;
            long v221;
            long v226;
            long v230;
            long v231;
            long v237;
            long v238;
            long v242;
            long v245;
            long v247;
            long v250;
            long v253;
            long v255;
            long v261;
            long v263;
            long v268;
            long v273;
            long v276;
            long v278;
            long v284;
            long v286;
            long v290;
            long v296;
            long v297;
            long v301;
            long v304;
            long v310;
            long v314;
            long v318;
            long v320;
            long v327;
            long v332;
            long v341;
            long v343;
            long v351;
            long v353;
            long v360;
            long v368;
            long v374;
            long v378;
            long v380;
            long v386;
            long v388;
            long v397;
            long v398;
            Object[] v399 = new Object[4];
            long v400;
            long v401;

        v10 = hS.ab ^ 0x5BBC245ABC4;
        v399 = 0x53002067D7B2;
        v399 = v10;
        if (((int)(NativeSupport.raw(42739, v397))) == 0) {
            v48 = Object.lookup();
            v51 = new Class[3];
            v51[0] = MethodHandles.Lookup.class;
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v59 = MethodType.methodType();
            v48.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v48;
            v78[1] = "M";
            v78[2] = v76;
            v397 = InternalUtil.invokeMethodHandle();
            v397 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v397);
            v397 = sub_46EF4360ED20(a1, 42739, v84);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v398 = v22.intValue();
        if (self == 0) {
            v86 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_126;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
        }
        if (hS.class == 0) {
            // goto LABEL_76;
        }
        if (self.S == 0) {
            // goto LABEL_76;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (((int)(NativeSupport.raw(42742, v397))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_76:
        v87 = NativeSupport.exceptionOccurred();
        // goto LABEL_77;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_191;
        }
        v111 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        // label LABEL_191:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_77;
        NativeSupport.raw(a1, MethodType.methodType, 2, v114);
        if (methodType == 0) {
            // goto LABEL_76;
        }
        v117 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (hS.class == 0) {
            // goto LABEL_76;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_76;
        }
        v121 = env;
        if (self.findStatic == 0) {
            v87 = NativeSupport.raw(a1);
            // label LABEL_77:
            v90 = env;
            if (Pl.class == 0) {
                // goto LABEL_319;
            }
            if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                // goto LABEL_320;
            }
            if (((int)(NativeSupport.raw(42746, v397))) != 0) {
                // label LABEL_80:
                v92 = env;
                v93 = NativeSupport.raw(a1, 3, Object.class, 0);
                v93[0] = v87;
                v99 = Long.valueOf();
                v93[1] = v99;
                v100 = Long.valueOf();
                v93[2] = v100;
                v104 = InternalUtil.invokeSpread();
                if (v104 != 0) {
                    Throw();
                } else {
                    v226 = env;
                    if (NullPointerException.class == 0) {
                        v107 = NativeSupport.raw(a1);
                        // goto LABEL_147;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_96;
                // goto LABEL_146;
            }
            // label LABEL_96:
            v107 = NativeSupport.exceptionOccurred();
            // label LABEL_147:
            v90 = env;
            if (Pl.class == 0) {
                // goto LABEL_319;
            }
            if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
                // goto LABEL_320;
            }
            // label LABEL_150:
            if (((int)(NativeSupport.raw(42749, v397))) != 0) {
                // goto LABEL_151;
            }
            v190 = Object.lookup();
            return null;
            v192 = new Class[3];
            v192[0] = MethodHandles.Lookup.class;
            v192[1] = String.class;
            v192[2] = MethodType.class;
            v199 = MethodType.methodType();
            return null;
            v190.findStatic();
            return null;
            v204 = new Class[3];
            v204[0] = Object.class;
            v204[1] = Long.TYPE;
            v204[2] = Long.TYPE;
            v213 = MethodType.methodType();
            v215 = new Object[3];
            v215[0] = v190;
            v215[1] = "M";
            v215[2] = v213;
            v397 = InternalUtil.invokeMethodHandle();
            v397 = InternalUtil.spreadOf();
            v221 = NewGlobalRef(v397);
            // goto LABEL_190;
            v92 = env;
            if (Class.class == 0) {
                // goto LABEL_146;
            }
            v146 = NativeSupport.raw(a1, 3, Class.class, 0);
            v92 = env;
            // label LABEL_146:
            v107 = NativeSupport.raw(a1);
            // goto LABEL_147;
            NativeSupport.raw(a1, v146, 2, v149);
            if (methodType == 0) {
                // goto LABEL_96;
            }
            v153 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            // goto LABEL_96;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_96;
            }
            v155 = env;
            if (self.findStatic == 0) {
                v107 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            v388 = NativeSupport.raw(a1, "d");
            v106.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_96;
            }
            if (Pl.class == 0) {
                NativeSupport.exceptionOccurred();
                // goto LABEL_320;
            }
            v160 = env;
            v161 = NativeSupport.raw(a1, 3, Class.class, 0, v388, v153, MethodHandles.Lookup.class);
            v160 = env;
            NativeSupport.raw(a1, v161, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            v166 = env;
            if (Long.TYPE == 0) {
                v172 = NativeSupport.raw(a1);
                // goto LABEL_282;
            }
            v168 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v161[1] = v168;
            v161[2] = Long.TYPE;
            // label LABEL_145:
            // label LABEL_282:
            if ((v172 instanceof Pl) == 0) {
                v187 = env;
                // goto LABEL_321;
            }
            // goto LABEL_150;
            v160 = env;
            v304 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
            v304[0] = v106;
            v304[1] = "M";
            v304[2] = v171;
            v397 = InternalUtil.invokeMethodHandle();
            v397 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v397);
            v397 = sub_46EF4360ED20(a1, 42746, v310);
            // goto LABEL_80;
            // goto LABEL_145;
            v172 = NativeSupport.raw(a1);
            // goto LABEL_282;
        }
        NativeSupport.raw(a1, "d");
        v109.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        if (Boolean.class == 0) {
            // goto LABEL_76;
        }
        v86 = env;
        v401 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_191;
        }
        v127 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_191;
        }
        NativeSupport.raw(a1, v127, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_76;
        }
        v86 = env;
        v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v127[1] = v132;
        v127[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_76;
        }
        v136 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_76;
        }
        v27 = env;
        v138 = NativeSupport.raw(a1, 3, Object.class, 0, v127, v117);
        v138[0] = v109;
        v138[1] = "\u00db";
        v138[2] = v136;
        v397 = InternalUtil.invokeMethodHandle();
        v397 = InternalUtil.spreadOf();
        v144 = NewGlobalRef(v397);
        v397 = sub_46EF4360ED20(a1, 42742, v144);
        // label LABEL_22:
        v27 = env;
        v28 = NativeSupport.raw(a1, 3, Object.class, 0);
        v28[0] = v172;
        v34 = Long.valueOf();
        v28[1] = v34;
        v35 = Long.valueOf();
        v28[2] = v35;
        v39 = InternalUtil.invokeSpread();
        v398 = (int)(v39.booleanValue());
        if (v398 != 0) {
            // goto LABEL_36;
        }
        if (((int)v398) == 0) {
            return null;
        }
        if (arg0 == 0) {
            // goto LABEL_37;
        }
        if (self == 0) {
            v261 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
        }
        if (hS.class == 0) {
            // goto LABEL_287;
        }
        if (self.S == 0) {
            // goto LABEL_287;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v399 = self;
        if (self == 0) {
            v261 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_354;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
        }
        if (self.a == 0) {
            // goto LABEL_287;
        }
        v399 = v399.a;
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (((int)(NativeSupport.raw(42753, v397))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_287;
            }
            if (lookup == 0) {
                // goto LABEL_287;
            }
            v351 = Object.lookup();
            // goto LABEL_287;
            v230 = env;
            if (Class.class == 0) {
                // goto LABEL_355;
            }
            v353 = NativeSupport.raw(a1, 3, Class.class, 0);
            v230 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_355;
            }
            NativeSupport.raw(a1, v353, 0, MethodHandles.Lookup.class);
            v230 = env;
            if (String.class == 0) {
                // goto LABEL_355;
            }
            NativeSupport.raw(a1, v353, 1, String.class);
            v230 = env;
            if (MethodType.class == 0) {
                // goto LABEL_355;
            }
            NativeSupport.raw(a1, v353, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_287;
            }
            v360 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
            // goto LABEL_287;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_287;
            }
            v255 = env;
            if (self.findStatic == 0) {
                // goto LABEL_356;
            }
            NativeSupport.raw(a1, "d");
            v351.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
            if (Float.class == 0) {
                // goto LABEL_287;
            }
            v261 = env;
            if (Float.TYPE == 0) {
                // goto LABEL_354;
            }
            v400 = NativeSupport.raw(a1, Float.class, Float.TYPE);
            v230 = env;
            if (Class.class == 0) {
                // goto LABEL_355;
            }
            v368 = NativeSupport.raw(a1, 3, Class.class, 0);
            v230 = env;
            if (Object.class == 0) {
                // goto LABEL_355;
            }
            NativeSupport.raw(a1, v368, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_287;
            }
            v261 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_354;
            }
            v374 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v368[1] = v374;
            v368[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_287;
            }
            v378 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
            v230 = env;
            if (Object.class == 0) {
                // goto LABEL_355;
            }
            v380 = NativeSupport.raw(a1, 3, Object.class, 0, v368, v360);
            v380[0] = v351;
            v380[1] = "\u00db";
            v380[2] = v378;
            if (InternalUtil.class == 0) {
                // goto LABEL_287;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_287;
            }
            v397 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_287;
            }
            v397 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_287;
            }
            v386 = NewGlobalRef(v397);
            v397 = sub_46EF4360ED20(a1, 42753, v386);
        }
        v230 = env;
        if (Object.class == 0) {
            // goto LABEL_355;
        }
        v231 = NativeSupport.raw(a1, 3, Object.class, 0);
        v231[0] = v399;
        if (Long.class == 0) {
            // goto LABEL_287;
        }
        if (Long.class == 0) {
            // goto LABEL_287;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_287;
        }
        v237 = Long.valueOf();
        v231[1] = v237;
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v238 = Long.valueOf();
        v231[2] = v238;
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_287;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_287;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_287;
        }
        v242 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (Float.class == 0) {
            // goto LABEL_287;
        }
        if (self.floatValue == 0) {
            // goto LABEL_287;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (((int)(NativeSupport.raw(42756, v397))) != 0) {
            // goto LABEL_255;
        }
        // label LABEL_287:
        v314 = NativeSupport.exceptionOccurred();
        // goto LABEL_288;
        v230 = env;
        if (Class.class == 0) {
            // goto LABEL_355;
        }
        v247 = NativeSupport.raw(a1, 3, Class.class, 0);
        v230 = env;
        // label LABEL_355:
        v314 = NativeSupport.raw(a1);
        // goto LABEL_288;
        NativeSupport.raw(a1, v247, 2, v250);
        if (methodType == 0) {
            // goto LABEL_287;
        }
        v253 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        // goto LABEL_287;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_287;
        }
        v255 = env;
        NativeSupport.raw(a1, "d");
        v400 = v245.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        if (Boolean.class == 0) {
            // goto LABEL_287;
        }
        v261 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v230 = env;
        if (Class.class == 0) {
            // goto LABEL_355;
        }
        v263 = NativeSupport.raw(a1, 4, Class.class, 0);
        v230 = env;
        if (Object.class == 0) {
            // goto LABEL_355;
        }
        NativeSupport.raw(a1, v263, 0, Object.class);
        if (Double.class == 0) {
            // goto LABEL_287;
        }
        v261 = env;
        v268 = NativeSupport.raw(a1, Double.class, Double.TYPE);
        v263[1] = v268;
        if (Long.class == 0) {
            // goto LABEL_287;
        }
        v261 = env;
        v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v263[2] = v273;
        v263[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_287;
        }
        v276 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_287;
        }
        v230 = env;
        v278 = NativeSupport.raw(a1, 3, Object.class, 0, v263, v253);
        v278[0] = v245;
        v278[1] = "\u00db";
        v278[2] = v276;
        v397 = InternalUtil.invokeMethodHandle();
        v397 = InternalUtil.spreadOf();
        v284 = NewGlobalRef(v397);
        v397 = sub_46EF4360ED20(a1, 42756, v284);
        // label LABEL_255:
        v230 = env;
        v286 = NativeSupport.raw(a1, 4, Object.class, 0);
        v286[0] = self.S;
        v290 = Double.valueOf();
        v286[1] = v290;
        v296 = Long.valueOf();
        v286[2] = v296;
        v297 = Long.valueOf();
        v286[3] = v297;
        v301 = InternalUtil.invokeSpread();
        v398 = (int)(v301.booleanValue());
        // label LABEL_36:
        if (((int)v398) == 0) {
            return null;
        }
        // label LABEL_37:
        v399 = hS.ab ^ 0x56BBE2227C76;
        v399 = new Object[(int)1];
        if (v399 == 0) {
            return null;
        }
        v399 = Long.valueOf(v242.floatValue());
        v45 = v242.floatValue();
        v399[0] = /*value unresolved*/ null;
        v398 = self.t(v242.floatValue());
        return null;
        // goto LABEL_193;
        // goto LABEL_287;
        // goto LABEL_355;
        // goto LABEL_287;
        // goto LABEL_355;
        // label LABEL_354:
        v314 = NativeSupport.raw(a1);
        // goto LABEL_288;
        // label LABEL_356:
        v314 = NativeSupport.raw(a1);
        // label LABEL_288:
        v90 = env;
        if ((NativeSupport.raw(a1, v314, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(42757, v397))) != 0) {
                // label LABEL_151:
                v176 = new Object[3];
                v176[0] = v314;
                v181 = Long.valueOf();
                v176[1] = v181;
                v182 = Long.valueOf();
                v176[2] = v182;
                v186 = InternalUtil.invokeSpread();
                if (v186 == 0) {
                    // label LABEL_193:
                    return null;
                }
                v187 = env;
                // label LABEL_321:
                NativeSupport.raw(a1);
                return null;
            }
            v318 = Object.lookup();
            return null;
            v320 = new Class[3];
            v320[0] = MethodHandles.Lookup.class;
            v320[1] = String.class;
            v320[2] = MethodType.class;
            v327 = MethodType.methodType();
            return null;
            v318.findStatic();
            return null;
            v332 = new Class[3];
            v332[0] = Object.class;
            v332[1] = Long.TYPE;
            v332[2] = Long.TYPE;
            v341 = MethodType.methodType();
            v343 = new Object[3];
            v343[0] = v318;
            v343[1] = "M";
            v343[2] = v341;
            v397 = InternalUtil.invokeMethodHandle();
            v397 = InternalUtil.spreadOf();
            v221 = NewGlobalRef(v397);
            // label LABEL_190:
            v397 = sub_46EF4360ED20(a1, 42757, v221);
            // goto LABEL_151;
        }
        // label LABEL_320:
        v187 = env;
        // goto LABEL_321;
        // label LABEL_319:
        NativeSupport.raw(a1);
        // goto LABEL_320;
        // goto LABEL_76;
        // goto LABEL_191;
        // goto LABEL_76;
        // goto LABEL_191;
        // label LABEL_126:
        v87 = NativeSupport.raw(a1);
        // goto LABEL_77;
    }

    // native EA: 0x46ef3aacf330  ((Ljava/util/List;)Z)
    // lift confidence: low
    protected boolean k(List arg0) {
            long v10;
            long v12;
            long v18;
            long v19;
            long v23;
            long v29;
            long v36;
            int v42;
            long v53;
            long v56;
            long v64;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v92;
            long v93;
            long v99;
            long v100;
            long v105;
            long v106;
            long v108;
            long v111;
            long v113;
            long v118;
            long v119;
            long v123;
            long v124;
            long v128;
            long v130;
            long v137;
            long v142;
            long v151;
            long v153;
            long v159;
            long v163;
            long v165;
            long v168;
            long v171;
            long v173;
            long v181;
            long v189;
            long v192;
            long v194;
            long v200;
            long v202;
            long v203;
            long v209;
            long v210;
            long v214;
            long v222;
            long v225;
            long v227;
            long v228;
            long v235;
            long v237;
            long v244;
            long v250;
            long v253;
            long v255;
            long v261;
            long v263;
            long v269;
            long v270;
            long v275;
            long v276;
            long v278;
            long v279;
            long v281;
            long v289;
            long v293;
            long v296;
            long v300;
            long v302;
            long v305;
            long v307;
            long v313;
            long v317;
            long v323;
            long v324;
            long v328;
            long v330;
            long v332;
            long v339;
            long v346;
            long v347;
            long v352;
            long v354;
            long v357;
            long v359;
            long v365;
            long v369;
            long v371;
            long v378;
            long v383;
            long v392;
            long v394;
            long v404;
            long v408;
            long v410;
            long v417;
            long v418;
            Object[] v419 = new Object[7];
            long v420;
            long v422;
            long v423;
            long v424;

        v10 = hS.ab ^ 0x2305E1527ED6;
        if (((int)(NativeSupport.raw(42755, v417))) == 0) {
            v53 = Object.lookup();
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v64 = MethodType.methodType();
            v53.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v53;
            v83[1] = "M";
            v83[2] = v81;
            v417 = InternalUtil.invokeMethodHandle();
            v417 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v417);
            v417 = sub_46EF4360ED20(a1, 42755, v89);
        }
        v12 = new Object[2];
        v18 = Long.valueOf();
        v12[0] = v18;
        v19 = Long.valueOf();
        v12[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v418 = v23.intValue();
        return false;
        v29 = Long.valueOf(hS.ab ^ 0x719FB7F3CFD9);
        // [invalid target] hS.ab ^ 0x719FB7F3CFD9[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_119;
        }
        arg0[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_119;
        }
        v424 = v418;
        v420 = self.h(arg0);
        if ((self.h(arg0)) == 0) {
            // goto LABEL_85;
        }
        v36 = Long.valueOf(hS.ab ^ 0x56BBE2227C76);
        // [invalid target] hS.ab ^ 0x56BBE2227C76[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_119;
        }
        v418 = self.t(hS.ab ^ 0x56BBE2227C76);
        if (v418 != 0) {
            return false;
            v42 = hS.ab ^ 0x5D75B2B22EB4;
            v42[0] = /*value unresolved*/ null;
            if (arg0 == 0) {
                // goto LABEL_119;
            }
            arg0[0] = /*value unresolved*/ null;
            if (v418 == 0) {
                // goto LABEL_119;
            }
            v418[0] = /*value unresolved*/ null;
            if (v420 == 0) {
                // goto LABEL_119;
            }
            v420[0] = /*value unresolved*/ null;
            if (self == 0) {
                // goto LABEL_119;
            }
            v418 = self.U(v420);
        } else {
            // label LABEL_85:
        }
        if (self == 0) {
            v108 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_178;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
        }
        if (hS.class == 0) {
            // goto LABEL_104;
        }
        if (self.S == 0) {
            // goto LABEL_104;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (((int)(NativeSupport.raw(42761, v417))) != 0) {
            // goto LABEL_91;
        }
        // label LABEL_104:
        v106 = NativeSupport.exceptionOccurred();
        // goto LABEL_105;
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_179;
        }
        v165 = NativeSupport.raw(a1, 3, Class.class, 0);
        v92 = env;
        // label LABEL_179:
        v106 = NativeSupport.raw(a1);
        // goto LABEL_105;
        NativeSupport.raw(a1, v165, 2, v168);
        if (methodType == 0) {
            // goto LABEL_104;
        }
        v171 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        // goto LABEL_104;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_104;
        }
        v173 = env;
        if (self.findStatic == 0) {
            v106 = NativeSupport.raw(a1);
            // label LABEL_105:
            v111 = env;
            if ((NativeSupport.raw(a1, v106, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(42765, v417))) != 0) {
                    // label LABEL_108:
                    v113 = new Object[3];
                    v113[0] = v106;
                    v118 = Long.valueOf();
                    v113[1] = v118;
                    v119 = Long.valueOf();
                    v113[2] = v119;
                    v123 = InternalUtil.invokeSpread();
                    if (v123 != 0) {
                        v124 = env;
                        // label LABEL_369:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_119:
                    return false;
                }
                v128 = Object.lookup();
                return false;
                v130 = new Class[3];
                v130[0] = MethodHandles.Lookup.class;
                v130[1] = String.class;
                v130[2] = MethodType.class;
                v137 = MethodType.methodType();
                return false;
                v128.findStatic();
                return false;
                v142 = new Class[3];
                v142[0] = Object.class;
                v142[1] = Long.TYPE;
                v142[2] = Long.TYPE;
                v151 = MethodType.methodType();
                v153 = new Object[3];
                v153[0] = v128;
                v153[1] = "M";
                v153[2] = v151;
                v417 = InternalUtil.invokeMethodHandle();
                v417 = InternalUtil.spreadOf();
                v159 = NewGlobalRef(v417);
                // label LABEL_366:
                v417 = sub_46EF4360ED20(a1, 42765, v159);
                // goto LABEL_108;
            }
            // label LABEL_368:
            v124 = env;
            // goto LABEL_369;
            // label LABEL_367:
            NativeSupport.raw(a1);
            // goto LABEL_368;
        }
        NativeSupport.raw(a1, "d");
        v163.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        if (Void.class == 0) {
            // goto LABEL_104;
        }
        v108 = env;
        v423 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v92 = env;
        if (Class.class == 0) {
            // goto LABEL_179;
        }
        v181 = NativeSupport.raw(a1, 4, Class.class, 0);
        v92 = env;
        if (Object.class == 0) {
            // goto LABEL_179;
        }
        NativeSupport.raw(a1, v181, 0, Object.class);
        v181[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_104;
        }
        v108 = env;
        v189 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v181[2] = v189;
        v181[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_104;
        }
        v192 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_104;
        }
        v92 = env;
        v194 = NativeSupport.raw(a1, 3, Object.class, 0, v181, v171);
        v194[0] = v163;
        v194[1] = "\u00db";
        v194[2] = v192;
        v417 = InternalUtil.invokeMethodHandle();
        v417 = InternalUtil.spreadOf();
        v200 = NewGlobalRef(v417);
        v417 = sub_46EF4360ED20(a1, 42761, v200);
        // label LABEL_91:
        v92 = env;
        v93 = NativeSupport.raw(a1, 4, Object.class, 0);
        v93[0] = v123;
        v93[1] = 0x74FA0F9E39FB9A9A;
        v99 = Long.valueOf();
        v93[2] = v99;
        v100 = Long.valueOf();
        v93[3] = v100;
        InternalUtil.invokeSpread();
        v105 = env;
        if (NativeSupport.hasException()) {
            v106 = NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (0 == 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(42767, v417))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_262;
                }
                if (lookup == 0) {
                    // goto LABEL_262;
                }
                v278 = Object.lookup();
                // goto LABEL_262;
                v202 = env;
                if (Class.class == 0) {
                    // goto LABEL_287;
                }
                v281 = NativeSupport.raw(a1, 3, Class.class, 0);
                v202 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_287;
                }
                NativeSupport.raw(a1, v281, 0, MethodHandles.Lookup.class);
                v202 = env;
                if (String.class == 0) {
                    // goto LABEL_287;
                }
                NativeSupport.raw(a1, v281, 1, String.class);
                v202 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_287;
                }
                NativeSupport.raw(a1, v281, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_262;
                }
                v289 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                if (hS.class == 0) {
                    // goto LABEL_262;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_262;
                }
                v293 = env;
                if (self.findStatic == 0) {
                    v279 = NativeSupport.raw(a1);
                    // label LABEL_288:
                    v111 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_367;
                    }
                    if ((NativeSupport.raw(a1, v279, Pl.class)) == 0) {
                        // goto LABEL_368;
                    }
                    if (((int)(NativeSupport.raw(42771, v417))) != 0) {
                        // goto LABEL_291;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_307;
                    }
                    if (lookup == 0) {
                        // goto LABEL_307;
                    }
                    v330 = Object.lookup();
                    // goto LABEL_307;
                    v227 = env;
                    if (Class.class == 0) {
                        // goto LABEL_333;
                    }
                    v332 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v227 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v332, 0, MethodHandles.Lookup.class);
                    v227 = env;
                    if (String.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v332, 1, String.class);
                    v227 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_333;
                    }
                    NativeSupport.raw(a1, v332, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_307;
                    }
                    v339 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_307;
                    }
                    // goto LABEL_307;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_307;
                    }
                    v237 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_371;
                    }
                    v410 = NativeSupport.raw(a1, "d");
                    v420 = v330.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_307;
                    }
                    if (Pl.class == 0) {
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_368;
                    }
                    v346 = env;
                    v347 = NativeSupport.raw(a1, 3, Class.class, 0, v410, v339, MethodHandles.Lookup.class);
                    v346 = env;
                    NativeSupport.raw(a1, v347, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_332;
                    }
                    v352 = env;
                    if (Long.TYPE == 0) {
                        v365 = NativeSupport.raw(a1);
                        // goto LABEL_383;
                    }
                    v354 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v347[1] = v354;
                    v347[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_332;
                    }
                    v357 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_332;
                    }
                    v346 = env;
                    v359 = NativeSupport.raw(a1, 3, Object.class, 0, v347);
                    v359[0] = v330;
                    v359[1] = "M";
                    v359[2] = v357;
                    v417 = InternalUtil.invokeMethodHandle();
                    v417 = InternalUtil.spreadOf();
                    v404 = NewGlobalRef(v417);
                    v417 = sub_46EF4360ED20(a1, 42771, v404);
                    // label LABEL_291:
                    v227 = env;
                    if (Object.class == 0) {
                        // goto LABEL_333;
                    }
                    v317 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v317[0] = v279;
                    if (Long.class == 0) {
                        // goto LABEL_307;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_307;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_307;
                    }
                    v323 = Long.valueOf();
                    v317[1] = v323;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_307;
                    }
                    v324 = Long.valueOf();
                    v317[2] = v324;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_307;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_307;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_307;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_307;
                    }
                    v328 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_307;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_307;
                    }
                    if (v328 != 0) {
                        Throw();
                        // goto LABEL_307;
                    }
                    v222 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_307;
                    // goto LABEL_380;
                    // label LABEL_332:
                    v365 = NativeSupport.exceptionOccurred();
                    // label LABEL_383:
                    if ((v365 instanceof Pl) == 0) {
                        v124 = env;
                        // goto LABEL_369;
                    }
                    // goto LABEL_337;
                    v365 = NativeSupport.raw(a1);
                    // goto LABEL_383;
                }
                v408 = NativeSupport.raw(a1, "d");
                v422 = v278.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                if (L1.class == 0) {
                    // goto LABEL_262;
                }
                v202 = env;
                if (Class.class == 0) {
                    // goto LABEL_287;
                }
                v296 = NativeSupport.raw(a1, 2, Class.class, 0, v408, v289, InternalUtil.class, v417);
                if (Long.class == 0) {
                    // label LABEL_262:
                    v279 = NativeSupport.exceptionOccurred();
                    // goto LABEL_288;
                }
                v300 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_374;
                }
                v302 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v296[0] = v302;
                v296[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_262;
                }
                v305 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                v202 = env;
                if (Object.class == 0) {
                    // label LABEL_287:
                    v279 = NativeSupport.raw(a1);
                    // goto LABEL_288;
                }
                v307 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
                v307[0] = v278;
                v307[1] = "M";
                v307[2] = v305;
                if (InternalUtil.class == 0) {
                    // goto LABEL_262;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_262;
                }
                v417 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_262;
                }
                v417 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                v313 = NewGlobalRef(v417);
                v417 = sub_46EF4360ED20(a1, 42767, v313);
            }
            v202 = env;
            v203 = NativeSupport.raw(a1, 2, Object.class, 0, v93);
            if (Long.class == 0) {
                // goto LABEL_262;
            }
            if (Long.class == 0) {
                // goto LABEL_262;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_262;
            }
            v209 = Long.valueOf();
            v203[0] = v209;
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            v210 = Long.valueOf();
            v203[1] = v210;
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_262;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_262;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_262;
            }
            v214 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (Lf.class == 0) {
                // goto LABEL_262;
            }
            if (Lf.class == 0) {
                // goto LABEL_262;
            }
            v202 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (RK.class == 0) {
                // goto LABEL_262;
            }
            if (self.w == 0) {
                // goto LABEL_262;
            }
            if ((NativeSupport.raw(a1, Lf.class, Lf.s, stack)) != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                if (self.f == 0) {
                    // goto LABEL_262;
                }
                if ((NativeSupport.raw(a1, Lf.class, Lf.s, stack).w(v420)) != 0) {
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    if (L1.class == 0) {
                        // goto LABEL_262;
                    }
                    if (self.W == 0) {
                        // goto LABEL_262;
                    }
                    if (v214 != 0) {
                        v418 = v214.W(NativeSupport.raw(a1, Lf.class, Lf.s, stack).w(v420).f());
                        if ((((int)v424) != 0) || (((int)v418) == 0)) {
                            return false;
                        }
                        if (self == 0) {
                            v222 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_380;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_307;
                            }
                        }
                        if (hS.class == 0) {
                            // goto LABEL_307;
                        }
                        if (self.q == 0) {
                            // goto LABEL_307;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_307;
                        }
                        if (((int)(NativeSupport.raw(42777, v417))) != 0) {
                            // goto LABEL_247;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_307;
                        }
                        if (lookup == 0) {
                            // goto LABEL_307;
                        }
                        v225 = Object.lookup();
                        // goto LABEL_307;
                        v227 = env;
                        if (Class.class == 0) {
                            // goto LABEL_333;
                        }
                        v228 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v227 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_333;
                        }
                        NativeSupport.raw(a1, v228, 0, MethodHandles.Lookup.class);
                        v227 = env;
                        if (String.class == 0) {
                            // goto LABEL_333;
                        }
                        NativeSupport.raw(a1, v228, 1, String.class);
                        v227 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_333;
                        }
                        NativeSupport.raw(a1, v228, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_307;
                        }
                        v235 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_307;
                        }
                        // goto LABEL_307;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_307;
                        }
                        v237 = env;
                        NativeSupport.raw(a1, "d");
                        v420 = v225.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_307;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_307;
                        }
                        v222 = env;
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v227 = env;
                        if (Class.class == 0) {
                            // goto LABEL_333;
                        }
                        v244 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v227 = env;
                        if (Object.class == 0) {
                            // goto LABEL_333;
                        }
                        NativeSupport.raw(a1, v244, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_307;
                        }
                        v222 = env;
                        v250 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v244[1] = v250;
                        v244[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_307;
                        }
                        v253 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_307;
                        }
                        v227 = env;
                        if (Object.class == 0) {
                            // goto LABEL_333;
                        }
                        v255 = NativeSupport.raw(a1, 3, Object.class, 0, v244, v235);
                        v255[0] = v225;
                        v255[1] = "\u00db";
                        v255[2] = v253;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_307;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_307;
                        }
                        v417 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_307;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_307;
                        }
                        v417 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_307;
                        }
                        v261 = NewGlobalRef(v417);
                        v417 = sub_46EF4360ED20(a1, 42777, v261);
                        // label LABEL_247:
                        v227 = env;
                        v263 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v263[0] = self.q;
                        v269 = Long.valueOf();
                        v263[1] = v269;
                        v270 = Long.valueOf();
                        v263[2] = v270;
                        InternalUtil.invokeSpread();
                        v275 = env;
                        if (NativeSupport.hasException()) {
                            v276 = NativeSupport.raw(a1);
                            // label LABEL_334:
                            v111 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_367;
                            }
                            if ((NativeSupport.raw(a1, v276, Pl.class)) == 0) {
                                // goto LABEL_368;
                            }
                            // label LABEL_337:
                            if (((int)(NativeSupport.raw(42780, v417))) != 0) {
                                // goto LABEL_108;
                            }
                            v369 = Object.lookup();
                            return false;
                            v371 = new Class[3];
                            v371[0] = MethodHandles.Lookup.class;
                            v371[1] = String.class;
                            v371[2] = MethodType.class;
                            v378 = MethodType.methodType();
                            return false;
                            v369.findStatic();
                            return false;
                            v383 = new Class[3];
                            v383[0] = Object.class;
                            v383[1] = Long.TYPE;
                            v383[2] = Long.TYPE;
                            v392 = MethodType.methodType();
                            v394 = new Object[3];
                            v394[0] = v369;
                            v394[1] = "M";
                            v394[2] = v392;
                            v417 = InternalUtil.invokeMethodHandle();
                            v417 = InternalUtil.spreadOf();
                            v159 = NewGlobalRef(v417);
                            // goto LABEL_366;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            return false;
                        }
                        // label LABEL_307:
                        v276 = NativeSupport.exceptionOccurred();
                        // goto LABEL_334;
                        // label LABEL_333:
                        v276 = NativeSupport.raw(a1);
                        // goto LABEL_334;
                        // label LABEL_380:
                        v276 = NativeSupport.raw(a1);
                        // goto LABEL_334;
                        // label LABEL_371:
                        v276 = NativeSupport.raw(a1);
                        // goto LABEL_334;
                        // goto LABEL_262;
                    }
                }
            }
            v300 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_262;
            // label LABEL_374:
            v279 = NativeSupport.raw(a1);
            // goto LABEL_288;
            // goto LABEL_287;
        }
        // goto LABEL_104;
        // goto LABEL_179;
        // goto LABEL_104;
        // goto LABEL_179;
        // label LABEL_178:
        v106 = NativeSupport.raw(a1);
        // goto LABEL_105;
    }

    // native EA: 0x46ef3aad3f20  (([Ljava/lang/Object;)La/M3;)
    // lift confidence: low
    private M3 t(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v22;
            long v23;
            long v24;
            long v27;
            long v29;
            long v34;
            long v35;
            long v39;
            long v40;
            long v47;
            long v49;
            long v56;
            long v61;
            long v70;
            long v72;
            long v78;
            long v83;
            long v86;
            Object[] v87 = new Object[5];
            Object[] v88 = new Object[9];

        if (arg0 == 0) {
            // goto LABEL_37;
        }
        if (arg0.length <= 0) {
            // goto LABEL_40;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_40:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_37;
        }
        v11 = arg0[0].longValue();
        v15 = hS.ab ^ v11;
        if (self == 0) {
            // label LABEL_37:
            // goto LABEL_40;
        }
        v86 = self.g();
        if (Object.class == 0) {
            // goto LABEL_22;
        }
        // goto LABEL_22;
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        if (Long.class == 0) {
            // goto LABEL_22;
        }
        v22 = env;
        if (Long.valueOf != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            v23 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v15 ^ 0x2E5474BD3A12[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_22;
            }
            if (v86 != 0) {
                v86[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_22;
                }
                if (hS.class == 0) {
                    // goto LABEL_22;
                }
                if (self.y == 0) {
                    // goto LABEL_22;
                }
                v86 = self.y(v86);
                return null;
                // goto LABEL_22;
            }
            v83 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_22:
            v24 = NativeSupport.exceptionOccurred();
            // goto LABEL_23;
            v24 = NativeSupport.raw(a1);
        } else {
            v24 = NativeSupport.raw(a1);
        }
        // label LABEL_23:
        v27 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_44;
        }
        if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
            // label LABEL_44:
            v40 = env;
            // goto LABEL_45;
        }
        if (((int)(NativeSupport.raw(42754, stack))) == 0) {
            v47 = Object.lookup();
            return null;
            v49 = new Class[3];
            v49[0] = MethodHandles.Lookup.class;
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v56 = MethodType.methodType();
            return null;
            v47.findStatic();
            return null;
            v61 = new Class[3];
            v61[0] = Object.class;
            v61[1] = Long.TYPE;
            v61[2] = Long.TYPE;
            v70 = MethodType.methodType();
            v72 = new Object[3];
            v72[0] = v47;
            v72[1] = "M";
            v72[2] = v70;
            v78 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v29 = new Object[3];
        v29[0] = v24;
        v34 = Long.valueOf();
        v29[1] = v34;
        v35 = Long.valueOf();
        v29[2] = v35;
        v39 = InternalUtil.invokeSpread();
        if (v39 != 0) {
            v40 = env;
            // label LABEL_45:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_37;
    }

    // native EA: 0x46ef3aad4e00  (([Ljava/lang/Object;)La/lz;)
    // lift confidence: low
    private lz h(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            long v38;
            long v43;
            long v44;
            long v48;
            long v50;
            long v55;
            long v56;
            long v60;
            long v62;
            long v64;
            long v71;
            long v79;
            long v87;
            long v89;
            long v95;
            long v97;
            long v98;
            long v101;
            long v103;
            long v108;
            long v109;
            long v113;
            long v114;
            long v118;
            long v120;
            long v127;
            long v132;
            long v141;
            long v143;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v171;
            long v174;
            long v176;
            long v182;
            long v184;
            long v186;
            long v192;
            long v197;
            long v200;
            long v209;
            long v211;
            long v215;
            long v217;
            long v219;
            long v220;
            long v226;
            long v228;
            long v232;
            long v237;
            long v239;
            long v242;
            long v244;
            long v250;
            long v252;
            long v258;
            long v259;
            long v263;
            long v265;
            long v267;
            long v273;
            long v278;
            long v283;
            long v286;
            long v288;
            long v294;
            long v296;
            long v302;
            long v303;
            long v307;
            long v308;
            long v309;
            long v311;
            long v314;
            long v316;
            long v317;
            long v320;
            long v324;
            long v326;
            long v332;
            long v333;
            long v338;
            long v340;
            long v343;
            long v345;
            long v351;
            byte v354;
            long v355;
            long v359;
            long v361;
            long v368;
            long v373;
            long v382;
            long v384;
            long v390;
            long v392;
            long v397;
            long v398;
            long v402;
            long v403;
            long v405;
            long v411;
            long v412;
            long v416;
            long v419;
            long v421;
            long v427;
            long v432;
            long v441;
            long v443;
            long v449;
            long v451;
            long v456;
            long v457;
            long v461;
            long v465;
            long v467;
            long v468;
            long v475;
            long v477;
            long v481;
            long v486;
            long v488;
            long v491;
            long v493;
            long v499;
            long v501;
            long v507;
            long v508;
            long v512;
            long v514;
            long v516;
            long v523;
            long v527;
            long v534;
            long v537;
            long v539;
            long v545;
            long v547;
            long v553;
            long v554;
            long v558;
            long v560;
            long v562;
            long v567;
            long v568;
            long v573;
            long v575;
            long v582;
            long v587;
            long v596;
            long v598;
            long v604;
            long v606;
            long v611;
            long v612;
            long v616;
            long v622;
            long v624;
            long v625;
            long v628;
            long v632;
            long v634;
            long v640;
            long v641;
            long v646;
            long v648;
            long v651;
            long v653;
            long v659;
            byte v660;
            long v661;
            long v664;
            long v666;
            long v672;
            long v673;
            long v677;
            long v679;
            long v682;
            long v684;
            long v691;
            long v696;
            long v705;
            long v707;
            long v713;
            long v715;
            long v720;
            long v721;
            long v725;
            long v732;
            long v734;
            long v735;
            long v740;
            long v742;
            long v744;
            long v749;
            long v750;
            long v751;
            long v752;
            long v756;
            long v758;

        v752 = 1;
        if (arg0 == 0) {
            // goto LABEL_108;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_109;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_62:
            // goto LABEL_109;
        }
        if (arg0[1] == 0) {
            // goto LABEL_108;
        }
        v751 = arg0[1].longValue();
        v752 = 0;
        if ((((int)v752) >= arg0.length) || (((int)v752) < 0)) {
            // goto LABEL_3;
        }
        v751 = arg0[v752];
        if ((v751 instanceof List) == 0) {
            // goto LABEL_62;
        }
        v21 = hS.ab ^ v751;
        if (((int)(NativeSupport.raw(42758, v749))) == 0) {
            v62 = Object.lookup();
            return null;
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v64[2] = MethodType.class;
            v71 = MethodType.methodType();
            v62.findStatic();
            v79 = new Class[2];
            v79[0] = Long.TYPE;
            v79[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v62;
            v89[1] = "M";
            v89[2] = v87;
            v749 = InternalUtil.invokeMethodHandle();
            v749 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 42758, v95);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v750 = v33.intValue();
        v751 = v750;
        if ((v750 != 0) && (v751 == 0)) {
            return null;
        }
        if (List.class == 0) {
            // goto LABEL_93;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_93;
        }
        if (v751 == 0) {
            v97 = env;
            if (NullPointerException.class == 0) {
                v98 = NativeSupport.raw(a1);
                // goto LABEL_94;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_93:
            v98 = NativeSupport.exceptionOccurred();
            // label LABEL_94:
            v101 = env;
            if (Pl.class == 0) {
                // goto LABEL_679;
            }
            if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                // goto LABEL_680;
            }
            if (((int)(NativeSupport.raw(42762, v749))) == 0) {
                v118 = Object.lookup();
                return null;
                v120 = new Class[3];
                v120[0] = MethodHandles.Lookup.class;
                v120[1] = String.class;
                v120[2] = MethodType.class;
                v127 = MethodType.methodType();
                return null;
                v118.findStatic();
                return null;
                v132 = new Class[3];
                v132[0] = Object.class;
                v132[1] = Long.TYPE;
                v132[2] = Long.TYPE;
                v141 = MethodType.methodType();
                v143 = new Object[3];
                v143[0] = v118;
                v143[1] = "M";
                v143[2] = v141;
                v749 = InternalUtil.invokeMethodHandle();
                v749 = InternalUtil.spreadOf();
                v149 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(a1, 42762, v149);
            }
            v103 = new Object[3];
            v103[0] = v98;
            v108 = Long.valueOf();
            v103[1] = v108;
            v109 = Long.valueOf();
            v103[2] = v109;
            v113 = InternalUtil.invokeSpread();
            if (v113 != 0) {
                // label LABEL_107:
                v114 = env;
                // label LABEL_681:
                NativeSupport.raw(a1);
                return null;
            }
            // goto LABEL_108;
        }
        v750 = (int)(v113.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_93;
        }
        if (((int)v750) != 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(42763, v749))) == 0) {
            v151 = Object.lookup();
            return null;
            v153 = new Class[3];
            v153[0] = MethodHandles.Lookup.class;
            v153[1] = String.class;
            v153[2] = MethodType.class;
            v160 = MethodType.methodType();
            return null;
            v756 = v151.findStatic();
            return null;
            v165 = new Class[2];
            v171 = GetStaticObjectField(Long.class);
            v165[0] = v171;
            v165[1] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v151;
            v176[1] = "\u00e9";
            v176[2] = v174;
            v749 = InternalUtil.invokeMethodHandle();
            v749 = InternalUtil.spreadOf();
            v182 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 42763, v182);
        }
        v38 = new Object[2];
        v43 = Long.valueOf();
        v38[0] = v43;
        v44 = Long.valueOf();
        v38[1] = v44;
        v48 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42764, v749))) == 0) {
            v184 = Object.lookup();
            return null;
            v186 = new Class[3];
            v186[0] = MethodHandles.Lookup.class;
            v186[1] = String.class;
            v186[2] = MethodType.class;
            v192 = MethodType.methodType();
            return null;
            v758 = v184.findStatic();
            return null;
            v197 = new Class[3];
            v200 = env;
            NativeSupport.raw(a1, v197, 0, Object.class);
            v197[1] = Long.TYPE;
            v197[2] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v184;
            v211[1] = "\u00db";
            v211[2] = v209;
            v749 = InternalUtil.invokeMethodHandle();
            v749 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 42764, v215);
        }
        v50 = new Object[3];
        v50[0] = v48;
        v55 = Long.valueOf();
        v50[1] = v55;
        v56 = Long.valueOf();
        v50[2] = v56;
        v60 = InternalUtil.invokeSpread();
        if (v21 <= 0) {
            v751 = v750;
            if (v750 == 0) {
                // goto LABEL_377;
            }
        } else {
            if (v750 == 0) {
                v751 = 0;
                // goto LABEL_377;
            }
            if (v60 == 0) {
                return null;
            }
        }
        if (((int)(NativeSupport.raw(42768, v749))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_275;
            }
            if (lookup == 0) {
                // goto LABEL_275;
            }
            v217 = Object.lookup();
            // goto LABEL_275;
            v219 = env;
            if (Class.class == 0) {
                // goto LABEL_276;
            }
            v220 = NativeSupport.raw(a1, 3, Class.class, 0);
            v219 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_276;
            }
            NativeSupport.raw(a1, v220, 0, MethodHandles.Lookup.class);
            v219 = env;
            if (String.class == 0) {
                // goto LABEL_276;
            }
            NativeSupport.raw(a1, v220, 1, String.class);
            v219 = env;
            if (MethodType.class == 0) {
                // goto LABEL_276;
            }
            NativeSupport.raw(a1, v220, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_275;
            }
            v226 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            // goto LABEL_275;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_275;
            }
            v228 = env;
            if (self.findStatic == 0) {
                // goto LABEL_312;
            }
            v732 = NativeSupport.raw(a1, "d");
            v758 = v217.findStatic();
            // goto LABEL_275;
            v219 = env;
            if (Class.class == 0) {
                // goto LABEL_276;
            }
            v232 = NativeSupport.raw(a1, 3, Class.class, 0, v732, v226, MethodHandles.Lookup.class);
            v219 = env;
            if (Object.class == 0) {
                // goto LABEL_276;
            }
            NativeSupport.raw(a1, v232, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_275;
            }
            v237 = env;
            if (Long.TYPE == 0) {
                // label LABEL_313:
                v308 = NativeSupport.raw(a1);
                // label LABEL_277:
                v311 = env;
                if ((NativeSupport.raw(a1, v308, Pl.class)) != 0) {
                    // goto LABEL_279;
                }
                if ((v308 instanceof Pl) != 0) {
                    // goto LABEL_309;
                }
                // label LABEL_680:
                v114 = env;
                // goto LABEL_681;
                // label LABEL_574:
                NativeSupport.raw(a1);
                // label LABEL_607:
                // goto LABEL_680;
            }
            v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v232[1] = v239;
            v232[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_275;
            }
            v242 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            v219 = env;
            if (Object.class == 0) {
                // goto LABEL_276;
            }
            v244 = NativeSupport.raw(a1, 3, Object.class, 0, v232);
            v244[0] = v217;
            v244[1] = "\u00db";
            v244[2] = v242;
            if (InternalUtil.class == 0) {
                // goto LABEL_275;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_275;
            }
            v749 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_275;
            }
            v749 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            v250 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 42768, v250);
        }
        v219 = env;
        if (Object.class == 0) {
            // label LABEL_276:
            v308 = NativeSupport.raw(a1);
            // goto LABEL_277;
        }
        v252 = NativeSupport.raw(a1, 3, Object.class, 0, v50);
        v252[0] = v60;
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_275;
        }
        v258 = Long.valueOf();
        v252[1] = v258;
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        v259 = Long.valueOf();
        v252[2] = v259;
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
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
        v263 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (((int)(NativeSupport.raw(42772, v749))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_275;
            }
            if (lookup == 0) {
                // goto LABEL_275;
            }
            v265 = Object.lookup();
            // goto LABEL_275;
            v219 = env;
            if (Class.class == 0) {
                // goto LABEL_276;
            }
            v267 = NativeSupport.raw(a1, 3, Class.class, 0);
            v219 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_276;
            }
            NativeSupport.raw(a1, v267, 0, MethodHandles.Lookup.class);
            v219 = env;
            if (String.class == 0) {
                // goto LABEL_276;
            }
            NativeSupport.raw(a1, v267, 1, String.class);
            v219 = env;
            if (MethodType.class == 0) {
                // goto LABEL_276;
            }
            NativeSupport.raw(a1, v267, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_275;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            // goto LABEL_275;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_275;
            }
            v228 = env;
            v734 = NativeSupport.raw(a1, "d");
            v758 = v265.findStatic();
            // goto LABEL_275;
            v219 = env;
            if (Class.class == 0) {
                // goto LABEL_276;
            }
            v278 = NativeSupport.raw(a1, 2, Class.class, 0, v734, v273, MethodHandles.Lookup.class);
            v237 = env;
            v283 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v278[0] = v283;
            v278[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_275;
            }
            v286 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            v219 = env;
            if (Object.class == 0) {
                // goto LABEL_276;
            }
            v288 = NativeSupport.raw(a1, 3, Object.class, 0, v278);
            v288[0] = v265;
            v288[1] = "\u00e9";
            v288[2] = v286;
            if (InternalUtil.class == 0) {
                // goto LABEL_275;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_275;
            }
            v749 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_275;
            }
            v749 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_275;
            }
            v294 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 42772, v294);
            // goto LABEL_265;
            // goto LABEL_313;
            // label LABEL_275:
            v308 = NativeSupport.exceptionOccurred();
            // goto LABEL_277;
            // label LABEL_312:
            v308 = NativeSupport.raw(a1);
            // goto LABEL_277;
        }
        // label LABEL_265:
        v219 = env;
        if (Object.class == 0) {
            // goto LABEL_276;
        }
        v296 = NativeSupport.raw(a1, 2, Object.class, 0, v252);
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (Long.class == 0) {
            // goto LABEL_275;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_275;
        }
        v302 = Long.valueOf();
        v296[0] = v302;
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        v303 = Long.valueOf();
        v296[1] = v303;
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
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
        v307 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_275;
        }
        if (NativeSupport.hasException()) {
            v309 = NativeSupport.exceptionOccurred();
            v311 = env;
            if ((NativeSupport.raw(a1, v309, Pl.class)) == 0) {
                v354 = v309 instanceof Pl;
                // goto LABEL_570;
            }
            // label LABEL_279:
            if (((int)(NativeSupport.raw(42776, v749))) != 0) {
                // goto LABEL_362;
            }
            if (Object.class == 0) {
                // goto LABEL_515;
            }
            if (lookup == 0) {
                // goto LABEL_515;
            }
            v314 = Object.lookup();
            // goto LABEL_515;
            v316 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v317 = NativeSupport.raw(a1, 3, Class.class, 0);
            v316 = env;
            // label LABEL_512:
            v355 = NativeSupport.raw(a1);
            // goto LABEL_568;
            NativeSupport.raw(a1, v317, 2, v320);
            if (methodType == 0) {
                // goto LABEL_515;
            }
            v324 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_515;
            }
            // goto LABEL_515;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_515;
            }
            v326 = env;
            if (self.findStatic == 0) {
                v355 = NativeSupport.raw(a1);
                // goto LABEL_568;
            }
            v735 = NativeSupport.raw(a1, "d");
            v314.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_515;
            }
            v332 = env;
            v333 = NativeSupport.raw(a1, 3, Class.class, 0, v735, v324, MethodHandles.Lookup.class);
            v332 = env;
            NativeSupport.raw(a1, v333, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_307:
                v351 = NativeSupport.exceptionOccurred();
                // goto LABEL_320;
            }
            v338 = env;
            if (Long.TYPE == 0) {
                v351 = NativeSupport.raw(a1);
                // label LABEL_320:
                if ((v351 instanceof Pl) != 0) {
                    // goto LABEL_322;
                }
                // label LABEL_613:
                v114 = env;
                // goto LABEL_681;
            }
            v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v333[1] = v340;
            v333[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_307;
            }
            v343 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_307;
            }
            v332 = env;
            v345 = NativeSupport.raw(a1, 3, Object.class, 0, v333);
            v345[0] = v314;
            v345[1] = "M";
            v345[2] = v343;
            if (InternalUtil.class == 0) {
                // goto LABEL_307;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_307;
            }
            v749 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_307;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_307;
            }
            v749 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_307;
            }
            v403 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 42776, v403);
            // label LABEL_362:
            v316 = env;
            v405 = NativeSupport.raw(a1, 3, Object.class, 0);
            v405[0] = v351;
            v411 = Long.valueOf();
            v405[1] = v411;
            v412 = Long.valueOf();
            v405[2] = v412;
            v416 = InternalUtil.invokeSpread();
            if (v416 != 0) {
                Throw();
            } else {
                v562 = env;
                if (NullPointerException.class == 0) {
                    v355 = NativeSupport.raw(a1);
                    // label LABEL_568:
                    v101 = env;
                    v354 = NativeSupport.raw(a1, v355, Pl.class);
                    // label LABEL_570:
                    if (v354 == 0) {
                        // goto LABEL_680;
                    }
                    // label LABEL_309:
                    // label LABEL_322:
                    if (((int)(NativeSupport.raw(42781, v749))) == 0) {
                        v359 = Object.lookup();
                        return null;
                        v361 = new Class[3];
                        v361[0] = MethodHandles.Lookup.class;
                        v361[1] = String.class;
                        v361[2] = MethodType.class;
                        v368 = MethodType.methodType();
                        return null;
                        v359.findStatic();
                        return null;
                        v373 = new Class[3];
                        v373[0] = Object.class;
                        v373[1] = Long.TYPE;
                        v373[2] = Long.TYPE;
                        v382 = MethodType.methodType();
                        v384 = new Object[3];
                        v384[0] = v359;
                        v384[1] = "M";
                        v384[2] = v382;
                        v749 = InternalUtil.invokeMethodHandle();
                        v749 = InternalUtil.spreadOf();
                        v390 = NewGlobalRef(v749);
                        v749 = sub_46EF4360ED20(a1, 42781, v390);
                    }
                    v392 = new Object[3];
                    v392[0] = v355;
                    v397 = Long.valueOf();
                    v392[1] = v397;
                    v398 = Long.valueOf();
                    v392[2] = v398;
                    v402 = InternalUtil.invokeSpread();
                    // goto LABEL_675;
                    return null;
                    // goto LABEL_679;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_515:
            v355 = NativeSupport.exceptionOccurred();
            // goto LABEL_568;
            // goto LABEL_512;
            v351 = NativeSupport.raw(a1);
            // goto LABEL_320;
            // goto LABEL_606;
            // goto LABEL_574;
        }
        if (v402 != 0xCFC31F11E55021A3) {
            return null;
        }
        // label LABEL_377:
        if ((v60 instanceof lz) == 0) {
            // goto LABEL_677;
        }
        if (((int)(NativeSupport.raw(42782, v749))) == 0) {
            v419 = Object.lookup();
            return null;
            v421 = new Class[3];
            v421[0] = MethodHandles.Lookup.class;
            v421[1] = String.class;
            v421[2] = MethodType.class;
            v427 = MethodType.methodType();
            return null;
            v758 = v419.findStatic();
            return null;
            v432 = new Class[3];
            v432[0] = Object.class;
            v432[1] = Long.TYPE;
            v432[2] = Long.TYPE;
            v441 = MethodType.methodType();
            v443 = new Object[3];
            v443[0] = v419;
            v443[1] = "\u00db";
            v443[2] = v441;
            v749 = InternalUtil.invokeMethodHandle();
            v749 = InternalUtil.spreadOf();
            v449 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 42782, v449);
        }
        v451 = new Object[3];
        v451[0] = v60;
        v456 = Long.valueOf();
        v451[1] = v456;
        v457 = Long.valueOf();
        v451[2] = v457;
        v461 = InternalUtil.invokeSpread();
        if ((v21 < 2) || (v750 == 0)) {
            // label LABEL_425:
            if (((int)(NativeSupport.raw(42788, v749))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_522;
                }
                if (lookup == 0) {
                    // goto LABEL_522;
                }
                v465 = Object.lookup();
                // goto LABEL_522;
                v467 = env;
                if (Class.class == 0) {
                    // goto LABEL_511;
                }
                v468 = NativeSupport.raw(a1, 3, Class.class, 0);
                v467 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_511;
                }
                NativeSupport.raw(a1, v468, 0, MethodHandles.Lookup.class);
                v467 = env;
                if (String.class == 0) {
                    // goto LABEL_511;
                }
                NativeSupport.raw(a1, v468, 1, String.class);
                v467 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_511;
                }
                NativeSupport.raw(a1, v468, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_522;
                }
                v475 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                // goto LABEL_522;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_522;
                }
                v477 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_510;
                }
                v740 = NativeSupport.raw(a1, "d");
                v465.findStatic();
                // goto LABEL_522;
                v467 = env;
                if (Class.class == 0) {
                    // goto LABEL_511;
                }
                v481 = NativeSupport.raw(a1, 3, Class.class, 0, v740, v475, MethodHandles.Lookup.class);
                v467 = env;
                if (Object.class == 0) {
                    // goto LABEL_511;
                }
                NativeSupport.raw(a1, v481, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_522;
                }
                v486 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_523;
                }
                v488 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v481[1] = v488;
                v481[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_522;
                }
                v491 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                v467 = env;
                if (Object.class == 0) {
                    // label LABEL_511:
                    v560 = NativeSupport.raw(a1);
                    // goto LABEL_524;
                }
                v493 = NativeSupport.raw(a1, 3, Object.class, 0, v481);
                v493[0] = v465;
                v493[1] = "\u00db";
                v493[2] = v491;
                if (InternalUtil.class == 0) {
                    // goto LABEL_522;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_522;
                }
                v749 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_522;
                }
                v749 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                v499 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(a1, 42788, v499);
            }
            v467 = env;
            if (Object.class == 0) {
                // goto LABEL_511;
            }
            v501 = NativeSupport.raw(a1, 3, Object.class, 0, v451);
            v501[0] = v60;
            if (Long.class == 0) {
                // goto LABEL_522;
            }
            if (Long.class == 0) {
                // goto LABEL_522;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_522;
            }
            v507 = Long.valueOf();
            v501[1] = v507;
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            v508 = Long.valueOf();
            v501[2] = v508;
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_522;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_522;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_522;
            }
            v512 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            if (((int)(NativeSupport.raw(42790, v749))) != 0) {
                // label LABEL_494:
                v467 = env;
                v547 = NativeSupport.raw(a1, 4, Object.class, 0, v501);
                v547[0] = v461;
                v547[1] = v512;
                if (Long.class == 0) {
                    // goto LABEL_522;
                }
                if (Long.class == 0) {
                    // goto LABEL_522;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_522;
                }
                v553 = Long.valueOf();
                v547[2] = v553;
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                v554 = Long.valueOf();
                v547[3] = v554;
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_522;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_522;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_522;
                }
                v558 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_522;
                }
                if (List.class == 0) {
                    // goto LABEL_522;
                }
                if (self.contains == 0) {
                    // goto LABEL_522;
                }
                if (v751 != 0) {
                    v750 = v751.contains(v558);
                    return null;
                    // goto LABEL_522;
                }
                v486 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_522;
                // label LABEL_523:
                v560 = NativeSupport.raw(a1);
                // label LABEL_524:
                v101 = env;
                if ((NativeSupport.raw(a1, v560, Pl.class)) == 0) {
                    // goto LABEL_680;
                }
                if (((int)(NativeSupport.raw(42791, v749))) == 0) {
                    v573 = Object.lookup();
                    return null;
                    v575 = new Class[3];
                    v575[0] = MethodHandles.Lookup.class;
                    v575[1] = String.class;
                    v575[2] = MethodType.class;
                    v582 = MethodType.methodType();
                    return null;
                    v573.findStatic();
                    return null;
                    v587 = new Class[3];
                    v587[0] = Object.class;
                    v587[1] = Long.TYPE;
                    v587[2] = Long.TYPE;
                    v596 = MethodType.methodType();
                    v598 = new Object[3];
                    v598[0] = v573;
                    v598[1] = "M";
                    v598[2] = v596;
                    v749 = InternalUtil.invokeMethodHandle();
                    v749 = InternalUtil.spreadOf();
                    v604 = NewGlobalRef(v749);
                    v749 = sub_46EF4360ED20(a1, 42791, v604);
                }
                v606 = new Object[3];
                v606[0] = v560;
                v611 = Long.valueOf();
                v606[1] = v611;
                v612 = Long.valueOf();
                v606[2] = v612;
                v616 = InternalUtil.invokeSpread();
                if (v616 == 0) {
                    // goto LABEL_110;
                }
                // goto LABEL_107;
                // label LABEL_679:
                NativeSupport.raw(a1);
                // goto LABEL_680;
                // goto LABEL_511;
            }
            if (Object.class == 0) {
                // goto LABEL_522;
            }
            if (lookup == 0) {
                // goto LABEL_522;
            }
            v514 = Object.lookup();
            // goto LABEL_522;
            v467 = env;
            if (Class.class == 0) {
                // goto LABEL_511;
            }
            v516 = NativeSupport.raw(a1, 3, Class.class, 0);
            v467 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_511;
            }
            NativeSupport.raw(a1, v516, 0, MethodHandles.Lookup.class);
            v467 = env;
            if (String.class == 0) {
                // goto LABEL_511;
            }
            NativeSupport.raw(a1, v516, 1, String.class);
            v467 = env;
            if (MethodType.class == 0) {
                // goto LABEL_511;
            }
            NativeSupport.raw(a1, v516, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_522;
            }
            v523 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            // goto LABEL_522;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_522;
            }
            v477 = env;
            v742 = NativeSupport.raw(a1, "d");
            v514.findStatic();
            // goto LABEL_522;
            v467 = env;
            if (Class.class == 0) {
                // goto LABEL_511;
            }
            v527 = NativeSupport.raw(a1, 4, Class.class, 0, v742, v523, MethodHandles.Lookup.class);
            v467 = env;
            if (Object.class == 0) {
                // goto LABEL_511;
            }
            NativeSupport.raw(a1, v527, 0, Object.class);
            v527[1] = Object.class;
            v486 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_523;
            }
            v534 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v527[2] = v534;
            v527[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_522;
            }
            v537 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            v467 = env;
            if (Object.class == 0) {
                // goto LABEL_511;
            }
            v539 = NativeSupport.raw(a1, 3, Object.class, 0, v527);
            v539[0] = v514;
            v539[1] = "\u00db";
            v539[2] = v537;
            if (InternalUtil.class == 0) {
                // goto LABEL_522;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_522;
            }
            v749 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_522;
            }
            v749 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_522;
            }
            v545 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 42790, v545);
            // goto LABEL_494;
            // label LABEL_522:
            v560 = NativeSupport.exceptionOccurred();
            // goto LABEL_524;
            // label LABEL_510:
            v560 = NativeSupport.raw(a1);
            // goto LABEL_524;
        }
        if (List.class == 0) {
            // goto LABEL_519;
        }
        if (self.contains == 0) {
            // goto LABEL_519;
        }
        if (v616 != 0) {
            v750 = v616.contains(v461);
            if (((int)v750) != 0) {
                return null;
            }
            // goto LABEL_425;
            // goto LABEL_519;
        }
        v567 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_519:
        v568 = NativeSupport.exceptionOccurred();
        // goto LABEL_573;
        v568 = NativeSupport.raw(a1);
        // label LABEL_573:
        v311 = env;
        if (Pl.class == 0) {
            // goto LABEL_574;
        }
        if ((NativeSupport.raw(a1, v568, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(42785, v749))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_631;
                }
                if (lookup == 0) {
                    // goto LABEL_631;
                }
                v622 = Object.lookup();
                // goto LABEL_631;
                v624 = env;
                if (Class.class == 0) {
                    // goto LABEL_628;
                }
                v625 = NativeSupport.raw(a1, 3, Class.class, 0);
                v624 = env;
                // label LABEL_628:
                v661 = NativeSupport.raw(a1);
                // goto LABEL_633;
                NativeSupport.raw(a1, v625, 2, v628);
                if (methodType == 0) {
                    // goto LABEL_631;
                }
                v632 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_631;
                }
                // goto LABEL_631;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_631;
                }
                v634 = env;
                if (self.findStatic == 0) {
                    v661 = NativeSupport.raw(a1);
                    // label LABEL_633:
                    v101 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_679;
                    }
                    v660 = NativeSupport.raw(a1, v661, Pl.class);
                    // goto LABEL_635;
                }
                v744 = NativeSupport.raw(a1, "d");
                v622.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_631:
                    v661 = NativeSupport.exceptionOccurred();
                    // goto LABEL_633;
                }
                if (Pl.class == 0) {
                    // label LABEL_606:
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_607;
                }
                v640 = env;
                if (Class.class == 0) {
                    // goto LABEL_610;
                }
                v641 = NativeSupport.raw(a1, 3, Class.class, 0, v744, v632, MethodHandles.Lookup.class);
                v640 = env;
                if (Object.class == 0) {
                    // goto LABEL_610;
                }
                NativeSupport.raw(a1, v641, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_604;
                }
                v646 = env;
                if (Long.TYPE == 0) {
                    v659 = NativeSupport.raw(a1);
                    // goto LABEL_611;
                }
                v648 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v641[1] = v648;
                v641[2] = Long.TYPE;
                // label LABEL_604:
                // label LABEL_611:
                if ((v659 instanceof Pl) == 0) {
                    // goto LABEL_613;
                }
                // goto LABEL_637;
                v640 = env;
                if (Object.class == 0) {
                    // label LABEL_610:
                    v659 = NativeSupport.raw(a1);
                    // goto LABEL_611;
                }
                v653 = NativeSupport.raw(a1, 3, Object.class, 0, v641);
                v653[0] = v622;
                v653[1] = "M";
                v653[2] = v651;
                if (InternalUtil.class == 0) {
                    // goto LABEL_604;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_604;
                }
                v749 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_604;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_604;
                }
                v749 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_604;
                }
                v664 = NewGlobalRef(v749);
                v749 = sub_46EF4360ED20(a1, 42785, v664);
            }
            v624 = env;
            v666 = NativeSupport.raw(a1, 3, Object.class, 0, v451);
            v666[0] = v659;
            v672 = Long.valueOf();
            v666[1] = v672;
            v673 = Long.valueOf();
            v666[2] = v673;
            v677 = InternalUtil.invokeSpread();
            if (v677 != 0) {
                Throw();
            } else {
                v679 = env;
                if (NullPointerException.class == 0) {
                    v661 = NativeSupport.raw(a1);
                    // goto LABEL_633;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_631;
            // goto LABEL_628;
        }
        v660 = v661 instanceof Pl;
        // label LABEL_635:
        if (v660 == 0) {
            // goto LABEL_680;
        }
        // label LABEL_637:
        if (((int)(NativeSupport.raw(42787, v749))) == 0) {
            v682 = Object.lookup();
            return null;
            v684 = new Class[3];
            v684[0] = MethodHandles.Lookup.class;
            v684[1] = String.class;
            v684[2] = MethodType.class;
            v691 = MethodType.methodType();
            return null;
            v682.findStatic();
            return null;
            v696 = new Class[3];
            v696[0] = Object.class;
            v696[1] = Long.TYPE;
            v696[2] = Long.TYPE;
            v705 = MethodType.methodType();
            v707 = new Object[3];
            v707[0] = v682;
            v707[1] = "M";
            v707[2] = v705;
            v749 = InternalUtil.invokeMethodHandle();
            v749 = InternalUtil.spreadOf();
            v713 = NewGlobalRef(v749);
            v749 = sub_46EF4360ED20(a1, 42787, v713);
        }
        v715 = new Object[3];
        v715[0] = v661;
        v720 = Long.valueOf();
        v715[1] = v720;
        v721 = Long.valueOf();
        v715[2] = v721;
        v725 = InternalUtil.invokeSpread();
        // label LABEL_675:
        if (v725 == 0) {
            // label LABEL_677:
            // label LABEL_110:
            return null;
        }
        // goto LABEL_107;
    }

    // native EA: 0x46ef3aadd2d0  (([Ljava/lang/Object;)La/mK;)
    // lift confidence: low
    private mK U(Object[] arg0) {
            byte v10;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v49;
            long v51;
            long v56;
            long v57;
            long v61;
            long v63;
            long v68;
            long v69;
            long v73;
            long v75;
            long v77;
            long v83;
            long v88;
            long v96;
            long v98;
            long v102;
            long v104;
            long v109;
            long v110;
            long v113;
            long v115;
            long v117;
            long v124;
            long v129;
            long v138;
            long v140;
            long v144;
            long v146;
            long v151;
            long v152;
            long v155;
            long v157;
            long v159;
            long v166;
            long v171;
            long v181;
            long v183;
            long v187;
            long v189;
            long v194;
            long v195;
            long v198;
            long v201;
            long v203;
            long v210;
            long v215;
            long v224;
            long v226;
            long v230;
            long v232;
            long v237;
            long v238;
            long v242;
            long v248;
            long v249;
            long v254;
            long v256;
            long v263;
            long v268;
            long v276;
            long v278;
            long v284;
            long v286;
            long v288;
            long v295;
            long v300;
            long v303;
            long v311;
            long v313;
            long v317;
            long v319;
            long v321;
            long v327;
            long v339;
            long v341;
            long v345;
            long v347;
            long v349;
            long v355;
            long v360;
            long v369;
            long v371;
            long v375;
            long v379;
            long v381;
            long v384;
            long v386;
            long v388;
            long v395;
            long v400;
            long v409;
            long v411;
            long v417;
            long v419;
            long v424;
            long v425;
            long v429;
            long v430;
            long v451;
            long v452;
            long v453;
            long v454;
            long v455;
            long v460;
            long v461;

        v455 = 3;
        if (arg0 == 0) {
            // goto LABEL_391;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_392;
        }
        v10 = arg0[3] instanceof Long;
        if (v10 == 0) {
            // label LABEL_232:
            // goto LABEL_392;
        }
        if (arg0[3] == 0) {
            // goto LABEL_391;
        }
        v454 = arg0[3].longValue();
        v455 = 0;
        if ((((int)v455) >= arg0.length) || (((int)v455) < 0)) {
            // goto LABEL_3;
        }
        v454 = arg0[v455];
        if ((v454 instanceof lz) == 0) {
            // goto LABEL_233;
        }
        v455 = 1;
        if (arg0 == 0) {
            // goto LABEL_391;
        }
        if ((((int)v455) >= arg0.length) || (((int)v455) < 0)) {
            // goto LABEL_3;
        }
        v454 = arg0[v455];
        if ((v454 instanceof M3) == 0) {
            // label LABEL_233:
            // goto LABEL_232;
        }
        v25 = hS.ab ^ v454;
        if (((int)(NativeSupport.raw(42769, v451))) == 0) {
            v254 = Object.lookup();
            return null;
            v256 = new Class[3];
            v256[0] = MethodHandles.Lookup.class;
            v256[1] = String.class;
            v256[2] = MethodType.class;
            v263 = MethodType.methodType();
            v452 = v254.findStatic();
            return null;
            v268 = new Class[2];
            v268[0] = Long.TYPE;
            v268[1] = Long.TYPE;
            v276 = MethodType.methodType();
            v278 = new Object[3];
            v278[0] = v254;
            v278[1] = "M";
            v278[2] = v276;
            v451 = InternalUtil.invokeMethodHandle();
            v451 = InternalUtil.spreadOf();
            v284 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 42769, v284);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42770, v451))) == 0) {
            v286 = Object.lookup();
            return null;
            v288 = new Class[3];
            v288[0] = MethodHandles.Lookup.class;
            v288[1] = String.class;
            v288[2] = MethodType.class;
            v295 = MethodType.methodType();
            return null;
            v286.findStatic();
            return null;
            v300 = new Class[3];
            v303 = env;
            NativeSupport.raw(a1, v300, 0, Object.class);
            v300[1] = Long.TYPE;
            v300[2] = Long.TYPE;
            v311 = MethodType.methodType();
            v313 = new Object[3];
            v313[0] = v286;
            v313[1] = "\u00db";
            v313[2] = v311;
            v451 = InternalUtil.invokeMethodHandle();
            v451 = InternalUtil.spreadOf();
            v317 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 42770, v317);
        }
        v39 = new Object[3];
        v39[0] = v37;
        v44 = Long.valueOf();
        v39[1] = v44;
        v45 = Long.valueOf();
        v39[2] = v45;
        v49 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42773, v451))) == 0) {
            v319 = Object.lookup();
            return null;
            v321 = new Class[3];
            v321[0] = MethodHandles.Lookup.class;
            v321[1] = String.class;
            v321[2] = MethodType.class;
            v327 = MethodType.methodType();
            return null;
            v319.findStatic();
            return null;
            v460 = new Class[2];
            v460[0] = Long.TYPE;
            v460[1] = Long.TYPE;
            v339 = MethodType.methodType();
            v341 = new Object[3];
            v341[0] = v319;
            v341[1] = "\u00e9";
            v341[2] = v339;
            v451 = InternalUtil.invokeMethodHandle();
            v451 = InternalUtil.spreadOf();
            v345 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 42773, v345);
        }
        v51 = new Object[2];
        v56 = Long.valueOf();
        v51[0] = v56;
        v57 = Long.valueOf();
        v51[1] = v57;
        v61 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42774, v451))) == 0) {
            v347 = Object.lookup();
            return null;
            v349 = new Class[3];
            v349[0] = MethodHandles.Lookup.class;
            v349[1] = String.class;
            v349[2] = MethodType.class;
            v355 = MethodType.methodType();
            return null;
            v452 = v347.findStatic();
            return null;
            v360 = new Class[3];
            v360[0] = Object.class;
            v360[1] = Long.TYPE;
            v360[2] = Long.TYPE;
            v369 = MethodType.methodType();
            v371 = new Object[3];
            v371[0] = v347;
            v371[1] = "\u00db";
            v371[2] = v369;
            v451 = InternalUtil.invokeMethodHandle();
            v451 = InternalUtil.spreadOf();
            v375 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 42774, v375);
        }
        v63 = new Object[3];
        v63[0] = v61;
        v68 = Long.valueOf();
        v63[1] = v68;
        v69 = Long.valueOf();
        v63[2] = v69;
        v73 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42775, v451))) == 0) {
            v75 = Object.lookup();
            return null;
            v77 = new Class[3];
            v77[0] = MethodHandles.Lookup.class;
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v83 = MethodType.methodType();
            return null;
            v452 = v75.findStatic();
            return null;
            v88 = new Class[2];
            v88[0] = Long.TYPE;
            v88[1] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v75;
            v98[1] = "\u00e9";
            v98[2] = v96;
            v451 = InternalUtil.invokeMethodHandle();
            v451 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 42775, v102);
        }
        v104 = new Object[2];
        v109 = Long.valueOf();
        v104[0] = v109;
        v110 = Long.valueOf();
        v104[1] = v110;
        v113 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42778, v451))) == 0) {
            v115 = Object.lookup();
            return null;
            v117 = new Class[3];
            v117[0] = MethodHandles.Lookup.class;
            v117[1] = String.class;
            v117[2] = MethodType.class;
            v124 = MethodType.methodType();
            return null;
            v460 = v115.findStatic();
            return null;
            v129 = new Class[3];
            v129[0] = Object.class;
            v129[1] = Long.TYPE;
            v129[2] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v115;
            v140[1] = "\u00db";
            v140[2] = v138;
            v451 = InternalUtil.invokeMethodHandle();
            v451 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 42778, v144);
        }
        v146 = new Object[3];
        v146[0] = v113;
        v151 = Long.valueOf();
        v146[1] = v151;
        v152 = Long.valueOf();
        v146[2] = v152;
        v155 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42779, v451))) == 0) {
            v157 = Object.lookup();
            return null;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            return null;
            v461 = v157.findStatic();
            return null;
            v171 = new Class[4];
            v171[0] = Object.class;
            v171[1] = Object.class;
            v171[2] = Long.TYPE;
            v171[3] = Long.TYPE;
            v181 = MethodType.methodType();
            v183 = new Object[3];
            v183[0] = v157;
            v183[1] = "\u00db";
            v183[2] = v181;
            v451 = InternalUtil.invokeMethodHandle();
            v451 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 42779, v187);
        }
        v189 = new Object[4];
        v189[0] = v155;
        v189[1] = v454;
        v194 = Long.valueOf();
        v189[2] = v194;
        v195 = Long.valueOf();
        v189[3] = v195;
        v198 = InternalUtil.invokeSpread();
        if (v49 == 0) {
            // goto LABEL_391;
        }
        v453 = v49.Q(v73);
        if (((int)(NativeSupport.raw(42784, v451))) == 0) {
            v201 = Object.lookup();
            return null;
            v203 = new Class[3];
            v203[0] = MethodHandles.Lookup.class;
            v203[1] = String.class;
            v203[2] = MethodType.class;
            v210 = MethodType.methodType();
            return null;
            v452 = v201.findStatic();
            return null;
            v215 = new Class[3];
            v215[0] = Object.class;
            v215[1] = Long.TYPE;
            v215[2] = Long.TYPE;
            v224 = MethodType.methodType();
            v226 = new Object[3];
            v226[0] = v201;
            v226[1] = "\u00db";
            v226[2] = v224;
            v451 = InternalUtil.invokeMethodHandle();
            v451 = InternalUtil.spreadOf();
            v230 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 42784, v230);
        }
        v232 = new Object[3];
        v232[0] = v453;
        v237 = Long.valueOf();
        v232[1] = v237;
        v238 = Long.valueOf();
        v232[2] = v238;
        v242 = InternalUtil.invokeSpread();
        v454 = 2;
        if ((((int)v454) >= arg0.length) || (((int)v454) < 0)) {
        } else {
            v453 = arg0[v454];
            if (List.class == 0) {
                // label LABEL_347:
                v379 = NativeSupport.exceptionOccurred();
                // goto LABEL_349;
            }
            if ((v453 instanceof List) != 0) {
                if (List.class == 0) {
                    // goto LABEL_347;
                }
                if (self.contains == 0) {
                    // goto LABEL_347;
                }
                if (v453 != 0) {
                    v453 = v453.contains(v242);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_347;
                    }
                    if (((int)v453) == 0) {
                        return null;
                    }
                    v248 = env;
                    if (mK.class == 0) {
                        v379 = NativeSupport.raw(a1);
                        // goto LABEL_349;
                    }
                    v249 = NativeSupport.raw(a1, mK.class);
                    if (v249 == 0) {
                        // goto LABEL_347;
                    }
                    if (mK.class == 0) {
                        // goto LABEL_347;
                    }
                    if (mK.class == 0) {
                        // goto LABEL_347;
                    }
                    if (self. >= init>) {
                        // goto LABEL_347;
                    }
                    if (v249 != 0) {
                        super.<init>(v242);
                        return null;
                        // goto LABEL_347;
                    }
                }
        }
        }
        v381 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_347;
        v379 = NativeSupport.raw(a1);
        // label LABEL_349:
        v384 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_396;
        }
        if ((NativeSupport.raw(a1, v379, Pl.class)) == 0) {
            // label LABEL_396:
            v430 = env;
            // goto LABEL_397;
        }
        if (((int)(NativeSupport.raw(42805, v451))) == 0) {
            v386 = Object.lookup();
            return null;
            v388 = new Class[3];
            v388[0] = MethodHandles.Lookup.class;
            v388[1] = String.class;
            v388[2] = MethodType.class;
            v395 = MethodType.methodType();
            return null;
            v386.findStatic();
            return null;
            v400 = new Class[3];
            v400[0] = Object.class;
            v400[1] = Long.TYPE;
            v400[2] = Long.TYPE;
            v409 = MethodType.methodType();
            v411 = new Object[3];
            v411[0] = v386;
            v411[1] = "M";
            v411[2] = v409;
            v451 = InternalUtil.invokeMethodHandle();
            v451 = InternalUtil.spreadOf();
            v417 = NewGlobalRef(v451);
            v451 = sub_46EF4360ED20(a1, 42805, v417);
        }
        v419 = new Object[3];
        v419[0] = v379;
        v424 = Long.valueOf();
        v419[1] = v424;
        v425 = Long.valueOf();
        v419[2] = v425;
        v429 = InternalUtil.invokeSpread();
        if (v429 != 0) {
            v430 = env;
            // label LABEL_397:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_391;
    }

    // native EA: 0x46ef3aae25b0  (()Z)
    // lift confidence: low
    protected boolean C() {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v23;
            long v28;
            long v29;
            long v33;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v57;
            long v60;
            long v62;
            long v69;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v97;
            long v98;
            long v102;
            long v108;
            long v109;
            long v113;
            boolean v115;
            long v118;
            long v120;
            long v127;
            long v132;
            long v138;
            long v141;
            long v143;
            long v149;
            long v151;
            long v152;
            long v155;
            long v158;
            long v159;
            long v165;
            long v166;
            long v170;
            long v172;
            long v173;
            long v175;
            long v177;
            long v180;
            long v184;
            long v186;
            long v193;
            long v198;
            long v204;
            long v207;
            long v209;
            long v215;
            long v217;
            long v220;
            long v224;
            long v226;
            long v231;
            long v232;
            long v237;
            long v239;
            long v242;
            long v243;
            long v245;
            long v247;
            long v248;
            long v254;
            long v255;
            long v259;
            long v261;
            long v262;
            long v264;
            long v271;
            long v273;
            long v278;
            long v279;
            long v284;
            long v286;
            long v289;
            long v290;
            long v293;
            long v298;
            long v299;
            long v303;
            long v304;
            long v307;
            long v309;
            long v316;
            long v321;
            long v330;
            long v332;
            long v338;
            long v340;
            long v342;
            long v349;
            long v354;
            long v357;
            long v365;
            long v367;
            long v371;
            long v373;
            long v376;
            long v378;
            long v384;
            long v388;
            long v394;
            long v398;
            long v400;
            long v401;
            long v405;
            long v412;
            long v417;
            long v424;
            long v427;
            long v429;
            long v433;
            long v438;
            long v440;
            long v449;
            long v450;
            long v451;
            long v454;

        v7 = hS.ab ^ 0x5F48C733BF10;
        if (((int)(NativeSupport.raw(42783, v449))) == 0) {
            v60 = Object.lookup();
            return false;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v69 = MethodType.methodType();
            v60.findStatic();
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v60;
            v88[1] = "M";
            v88[2] = v86;
            v449 = InternalUtil.invokeMethodHandle();
            v449 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 42783, v94);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v450 = v19.intValue();
        v451 = v450;
        if (v450 == 0) {
            if (self == 0) {
                v151 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_136;
                }
            }
            if (hS.class == 0) {
                // goto LABEL_136;
            }
            if (self.I == 0) {
                // goto LABEL_136;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v451 = 0;
            if (((int)(NativeSupport.raw(42786, v449))) != 0) {
                // goto LABEL_84;
            }
            // label LABEL_136:
            v152 = NativeSupport.exceptionOccurred();
            // goto LABEL_137;
            v97 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v177 = NativeSupport.raw(a1, 3, Class.class, 0);
            v97 = env;
            // label LABEL_232:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_137;
            NativeSupport.raw(a1, v177, 2, v180);
            if (methodType == 0) {
                // goto LABEL_136;
            }
            v184 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // goto LABEL_136;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            v186 = env;
            if (self.findStatic == 0) {
                v152 = NativeSupport.raw(a1);
                // label LABEL_137:
                v155 = env;
                if (Pl.class == 0) {
                    // goto LABEL_370;
                }
                if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                    if ((v152 instanceof Pl) == 0) {
                        // goto LABEL_372;
                    }
                    // goto LABEL_213;
                }
                if (((int)(NativeSupport.raw(42789, v449))) != 0) {
                    // label LABEL_140:
                    v158 = env;
                    v159 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v159[0] = v152;
                    v165 = Long.valueOf();
                    v159[1] = v165;
                    v166 = Long.valueOf();
                    v159[2] = v166;
                    v170 = InternalUtil.invokeSpread();
                    if (v170 != 0) {
                        Throw();
                    } else {
                        v373 = env;
                        if (NullPointerException.class == 0) {
                            v173 = NativeSupport.raw(a1);
                            // goto LABEL_211;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_158;
                    // goto LABEL_210;
                }
                // label LABEL_158:
                v173 = NativeSupport.exceptionOccurred();
                // label LABEL_211:
                v245 = env;
                if (Pl.class == 0) {
                    // goto LABEL_268;
                }
                if ((NativeSupport.raw(a1, v173, Pl.class)) == 0) {
                    // goto LABEL_372;
                }
                // goto LABEL_213;
                v158 = env;
                if (Class.class == 0) {
                    // goto LABEL_210;
                }
                v217 = NativeSupport.raw(a1, 3, Class.class, 0);
                v158 = env;
                // label LABEL_210:
                v173 = NativeSupport.raw(a1);
                // goto LABEL_211;
                NativeSupport.raw(a1, v217, 2, v220);
                if (methodType == 0) {
                    // goto LABEL_158;
                }
                v224 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                // goto LABEL_158;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_158;
                }
                v226 = env;
                if (self.findStatic == 0) {
                    v173 = NativeSupport.raw(a1);
                    // goto LABEL_211;
                }
                v438 = NativeSupport.raw(a1, "d");
                v172.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                if (Pl.class == 0) {
                    // label LABEL_332:
                    NativeSupport.exceptionOccurred();
                    // label LABEL_371:
                    // goto LABEL_372;
                }
                v231 = env;
                v232 = NativeSupport.raw(a1, 3, Class.class, 0, v438, v224, MethodHandles.Lookup.class);
                v231 = env;
                NativeSupport.raw(a1, v232, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_209;
                }
                v237 = env;
                if (Long.TYPE == 0) {
                    v243 = NativeSupport.raw(a1);
                    // goto LABEL_346;
                }
                v239 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v232[1] = v239;
                v232[2] = Long.TYPE;
                // label LABEL_209:
                // label LABEL_346:
                if ((v243 instanceof Pl) == 0) {
                    // goto LABEL_358;
                }
                // label LABEL_214:
                if (((int)(NativeSupport.raw(42792, v449))) != 0) {
                    // goto LABEL_215;
                }
                if (Object.class == 0) {
                    // goto LABEL_231;
                }
                if (lookup == 0) {
                    // goto LABEL_231;
                }
                v261 = Object.lookup();
                // goto LABEL_231;
                v247 = env;
                if (Class.class == 0) {
                    // goto LABEL_252;
                }
                v264 = NativeSupport.raw(a1, 3, Class.class, 0);
                v247 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_252;
                }
                NativeSupport.raw(a1, v264, 0, MethodHandles.Lookup.class);
                v247 = env;
                if (String.class == 0) {
                    // goto LABEL_252;
                }
                NativeSupport.raw(a1, v264, 1, String.class);
                v247 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_252;
                }
                NativeSupport.raw(a1, v264, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_231;
                }
                v271 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                // goto LABEL_231;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_231;
                }
                v273 = env;
                if (self.findStatic == 0) {
                    v262 = NativeSupport.raw(a1);
                    // goto LABEL_253;
                }
                v440 = NativeSupport.raw(a1, "d");
                v261.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                v278 = env;
                v279 = NativeSupport.raw(a1, 3, Class.class, 0, v440, v271, MethodHandles.Lookup.class);
                v278 = env;
                NativeSupport.raw(a1, v279, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_251:
                    v290 = NativeSupport.exceptionOccurred();
                    // goto LABEL_356;
                }
                v284 = env;
                if (Long.TYPE == 0) {
                    v290 = NativeSupport.raw(a1);
                    // goto LABEL_356;
                }
                v286 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v279[1] = v286;
                v279[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_251;
                }
                v289 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_251;
                }
                v278 = env;
                v388 = NativeSupport.raw(a1, 3, Object.class, 0, v279);
                v388[0] = v261;
                v388[1] = "M";
                v388[2] = v289;
                v449 = InternalUtil.invokeMethodHandle();
                v449 = InternalUtil.spreadOf();
                v394 = NewGlobalRef(v449);
                v449 = sub_46EF4360ED20(a1, 42792, v394);
                // label LABEL_215:
                v247 = env;
                v248 = NativeSupport.raw(a1, 3, Object.class, 0);
                v248[0] = v243;
                if (Long.class == 0) {
                    // goto LABEL_231;
                }
                if (Long.class == 0) {
                    // goto LABEL_231;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_231;
                }
                v254 = Long.valueOf();
                v248[1] = v254;
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                v255 = Long.valueOf();
                v248[2] = v255;
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_231;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_231;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_231;
                }
                v259 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_231;
                }
                if (v259 != 0) {
                    Throw();
                    // label LABEL_231:
                    v262 = NativeSupport.exceptionOccurred();
                    // goto LABEL_253;
                }
                v376 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_231;
                v262 = NativeSupport.raw(a1);
                // label LABEL_253:
                v245 = env;
                if ((NativeSupport.raw(a1, v262, Pl.class)) != 0) {
                    // label LABEL_255:
                    // label LABEL_256:
                    if (((int)(NativeSupport.raw(42795, v449))) == 0) {
                        v307 = Object.lookup();
                        return false;
                        v309 = new Class[3];
                        v309[0] = MethodHandles.Lookup.class;
                        v309[1] = String.class;
                        v309[2] = MethodType.class;
                        v316 = MethodType.methodType();
                        return false;
                        v307.findStatic();
                        return false;
                        v321 = new Class[3];
                        v321[0] = Object.class;
                        v321[1] = Long.TYPE;
                        v321[2] = Long.TYPE;
                        v330 = MethodType.methodType();
                        v332 = new Object[3];
                        v332[0] = v307;
                        v332[1] = "M";
                        v332[2] = v330;
                        v449 = InternalUtil.invokeMethodHandle();
                        v449 = InternalUtil.spreadOf();
                        v338 = NewGlobalRef(v449);
                        v449 = sub_46EF4360ED20(a1, 42795, v338);
                    }
                    v293 = new Object[3];
                    v293[0] = v262;
                    v298 = Long.valueOf();
                    v293[1] = v298;
                    v299 = Long.valueOf();
                    v293[2] = v299;
                    v303 = InternalUtil.invokeSpread();
                    if (v303 == 0) {
                        // goto LABEL_329;
                    }
                    v304 = env;
                    // label LABEL_373:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_372:
                v304 = env;
                // goto LABEL_373;
                // label LABEL_268:
                NativeSupport.raw(a1);
                // goto LABEL_372;
                // label LABEL_252:
                v262 = NativeSupport.raw(a1);
                // goto LABEL_253;
                // goto LABEL_251;
                v290 = NativeSupport.raw(a1);
                // label LABEL_356:
                if ((v290 instanceof Pl) != 0) {
                    // goto LABEL_256;
                }
                // label LABEL_358:
                v304 = env;
                // goto LABEL_373;
                // goto LABEL_332;
                v231 = env;
                v378 = NativeSupport.raw(a1, 3, Object.class, 0, v232);
                v378[0] = v172;
                v378[1] = "M";
                v378[2] = v242;
                v449 = InternalUtil.invokeMethodHandle();
                v449 = InternalUtil.spreadOf();
                v384 = NewGlobalRef(v449);
                v449 = sub_46EF4360ED20(a1, 42789, v384);
                // goto LABEL_140;
                // goto LABEL_209;
                v243 = NativeSupport.raw(a1);
                // goto LABEL_346;
            }
            NativeSupport.raw(a1, "d");
            v175.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (Boolean.class == 0) {
                // goto LABEL_136;
            }
            v151 = env;
            v454 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v97 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v193 = NativeSupport.raw(a1, 4, Class.class, 0);
            v97 = env;
            if (Object.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v193, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_136;
            }
            v151 = env;
            v198 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v193[1] = v198;
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            v151 = env;
            v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v193[2] = v204;
            v193[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_136;
            }
            v207 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v97 = env;
            v209 = NativeSupport.raw(a1, 3, Object.class, 0, v193, v184);
            v209[0] = v175;
            v209[1] = "\u00db";
            v209[2] = v207;
            v449 = InternalUtil.invokeMethodHandle();
            v449 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 42786, v215);
            // label LABEL_84:
            v97 = env;
            v98 = NativeSupport.raw(a1, 4, Object.class, 0);
            v98[0] = v290;
            v102 = Integer.valueOf();
            v98[1] = v102;
            v108 = Long.valueOf();
            v98[2] = v108;
            v109 = Long.valueOf();
            v98[3] = v109;
            v113 = InternalUtil.invokeSpread();
            v450 = (int)(v113.booleanValue());
            v115 = ((int)v450) == 0;
            if (v115) {
                // goto LABEL_18;
            }
            if (self != 0) {
                v450 = self.D();
                return false;
            } else {
                v400 = env;
                if (NullPointerException.class == 0) {
                    v401 = NativeSupport.raw(a1);
                    // label LABEL_366:
                    v155 = env;
                    if ((NativeSupport.raw(a1, v401, Pl.class)) == 0) {
                        if ((v401 instanceof Pl) == 0) {
                            // goto LABEL_372;
                        }
                        // goto LABEL_255;
                    }
                    // label LABEL_213:
                    // goto LABEL_214;
                    // label LABEL_370:
                    NativeSupport.raw(a1);
                    // goto LABEL_371;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v401 = NativeSupport.exceptionOccurred();
            // goto LABEL_366;
            // goto LABEL_136;
            // goto LABEL_232;
            // goto LABEL_136;
            // goto LABEL_232;
            // label LABEL_190:
            v152 = NativeSupport.raw(a1);
            // goto LABEL_137;
        }
        // label LABEL_18:
        if (((int)(NativeSupport.raw(42797, v449))) == 0) {
            v118 = Object.lookup();
            return false;
            v120 = new Class[3];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v127 = MethodType.methodType();
            return false;
            v118.findStatic();
            return false;
            v132 = new Class[2];
            v138 = GetStaticObjectField(Long.class);
            v132[0] = v138;
            v132[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v118;
            v143[1] = "\u00e9";
            v143[2] = v141;
            v449 = InternalUtil.invokeMethodHandle();
            v449 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 42797, v149);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42799, v449))) == 0) {
            v340 = Object.lookup();
            return false;
            v342 = new Class[3];
            v342[0] = MethodHandles.Lookup.class;
            v342[1] = String.class;
            v342[2] = MethodType.class;
            v349 = MethodType.methodType();
            return false;
            v340.findStatic();
            return false;
            v354 = new Class[3];
            v357 = env;
            NativeSupport.raw(a1, v354, 0, Object.class);
            v354[1] = Long.TYPE;
            v354[2] = Long.TYPE;
            v365 = MethodType.methodType();
            v367 = new Object[3];
            v367[0] = v340;
            v367[1] = "\u00db";
            v367[2] = v365;
            v449 = InternalUtil.invokeMethodHandle();
            v449 = InternalUtil.spreadOf();
            v371 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 42799, v371);
        }
        v35 = new Object[3];
        v35[0] = v33;
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42801, v449))) == 0) {
            v398 = Object.lookup();
            return false;
            v405 = new Class[3];
            v405[0] = MethodHandles.Lookup.class;
            v405[1] = String.class;
            v405[2] = MethodType.class;
            v412 = MethodType.methodType();
            return false;
            v398.findStatic();
            return false;
            v417 = new Class[3];
            v417[0] = Object.class;
            v424 = GetStaticObjectField(Long.class);
            v417[1] = v424;
            v417[2] = Long.TYPE;
            v427 = MethodType.methodType();
            v429 = new Object[3];
            v429[0] = v398;
            v429[1] = "\u00db";
            v429[2] = v427;
            v449 = InternalUtil.invokeMethodHandle();
            v449 = InternalUtil.spreadOf();
            v433 = NewGlobalRef(v449);
            v449 = sub_46EF4360ED20(a1, 42801, v433);
        }
        v47 = new Object[3];
        v47[0] = v45;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        if (v401 != 0) {
            v450 = v401.W(v57);
            return false;
        }
        // label LABEL_329:
    }

    // native EA: 0x46ef3aae7380  ((La/mK;)D)
    // lift confidence: medium
    protected double E(mK arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v53;
            long v54;
            long v58;
            long v61;
            long v66;
            long v67;
            long v69;
            long v71;
            long v78;
            long v83;
            long v89;
            long v92;
            long v94;
            long v100;
            long v102;
            long v104;
            long v107;
            long v112;
            long v118;
            long v121;
            long v129;
            long v131;
            long v135;
            long v137;
            long v139;
            long v142;
            long v147;
            long v153;
            long v156;
            long v164;
            long v166;
            long v170;
            long v172;
            long v174;
            long v177;
            long v182;
            long v188;
            long v191;
            long v199;
            long v201;
            long v205;
            long v207;
            long v209;
            long v212;
            long v217;
            long v226;
            long v236;
            long v238;
            long v242;
            long v246;
            long v261;
            long v262;
            long v263;

        if (((int)(NativeSupport.raw(42793, v261))) == 0) {
            v69 = Object.lookup();
            return 0.0;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v78 = MethodType.methodType();
            v263 = v69.findStatic();
            return 0.0;
            v83 = new Class[2];
            v89 = GetStaticObjectField(Long.class);
            v83[0] = v89;
            v83[1] = Long.TYPE;
            v92 = MethodType.methodType();
            v94 = new Object[3];
            v94[0] = v69;
            v94[1] = "\u00e9";
            v94[2] = v92;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 42793, v100);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42794, v261))) == 0) {
            v102 = Object.lookup();
            return 0.0;
            v104 = new Class[3];
            v107 = env;
            NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
            v104[1] = String.class;
            v104[2] = MethodType.class;
            v112 = MethodType.methodType();
            v102.findStatic();
            return 0.0;
            v118 = new Class[3];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, Object.class);
            v118[1] = Long.TYPE;
            v118[2] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v102;
            v131[1] = "\u00db";
            v131[2] = v129;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 42794, v135);
        }
        v22 = new Object[3];
        v22[0] = v19;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42796, v261))) == 0) {
            v137 = Object.lookup();
            return 0.0;
            v139 = new Class[3];
            v142 = env;
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v139[1] = String.class;
            v139[2] = MethodType.class;
            v147 = MethodType.methodType();
            v137.findStatic();
            return 0.0;
            v153 = new Class[3];
            v156 = env;
            NativeSupport.raw(a1, v153, 0, Object.class);
            v153[1] = Long.TYPE;
            v153[2] = Long.TYPE;
            v164 = MethodType.methodType();
            v166 = new Object[3];
            v166[0] = v137;
            v166[1] = "\u00db";
            v166[2] = v164;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 42796, v170);
        }
        v35 = new Object[3];
        v35[0] = v32;
        v40 = Long.valueOf();
        v35[1] = v40;
        v41 = Long.valueOf();
        v35[2] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42798, v261))) == 0) {
            v172 = Object.lookup();
            return 0.0;
            v174 = new Class[3];
            v177 = env;
            NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
            v174[1] = String.class;
            v174[2] = MethodType.class;
            v182 = MethodType.methodType();
            v172.findStatic();
            return 0.0;
            v188 = new Class[3];
            v191 = env;
            NativeSupport.raw(a1, v188, 0, Object.class);
            v188[1] = Long.TYPE;
            v188[2] = Long.TYPE;
            v199 = MethodType.methodType();
            v201 = new Object[3];
            v201[0] = v172;
            v201[1] = "\u00db";
            v201[2] = v199;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 42798, v205);
        }
        v47 = new Object[3];
        v47[0] = arg0;
        v53 = Long.valueOf();
        v47[1] = v53;
        v54 = Long.valueOf();
        v47[2] = v54;
        v58 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42800, v261))) == 0) {
            v207 = Object.lookup();
            return 0.0;
            v209 = new Class[3];
            v212 = env;
            NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
            v209[1] = String.class;
            v209[2] = MethodType.class;
            v217 = MethodType.methodType();
            v262 = v207.findStatic();
            v226 = new Class[4];
            v226[0] = Object.class;
            v226[1] = Object.class;
            v226[2] = Long.TYPE;
            v226[3] = Long.TYPE;
            v236 = MethodType.methodType();
            v238 = new Object[3];
            v238[0] = v207;
            v238[1] = "M";
            v238[2] = v236;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v242 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 42800, v242);
        }
        v61 = new Object[4];
        v61[0] = v45;
        v61[1] = v58;
        v66 = Long.valueOf();
        v61[2] = v66;
        v67 = Long.valueOf();
        v61[3] = v67;
        v246 = InternalUtil.invokeSpread();
        v246.doubleValue();
    }

    // native EA: 0x46ef3aae9eb0  ((Ljava/util/List;)La/mK;)
    // lift confidence: low
    protected mK z(List arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            int v23;
            int v25;
            boolean v26;
            double v29;
            int v31;
            double v33;
            long v42;
            long v44;
            long v47;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v79;
            long v82;
            long v84;
            long v85;
            long v91;
            long v92;
            long v96;
            long v98;
            long v99;
            long v100;
            double v102;
            long v104;
            long v111;
            long v113;
            long v118;
            long v119;
            long v124;
            long v126;
            long v130;
            long v131;
            long v134;
            long v139;
            long v140;
            long v144;
            long v146;
            long v148;
            long v155;
            long v160;
            long v169;
            long v171;
            long v177;
            long v180;
            long v185;
            long v186;
            long v190;
            long v198;
            long v200;
            long v206;
            long v214;
            long v217;
            long v226;
            long v228;
            long v234;
            long v236;
            long v238;
            long v244;
            long v247;
            long v254;
            double v256;
            long v257;

        if (hS.class == 0) {
            // goto LABEL_4;
        }
        if (hS.ab == 0) {
            // goto LABEL_4;
        }
        v256 = COERCE_DOUBLE(hS.ab);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = v256 ^ 0x2B34B4B6E768;
        v256 = -2.565652361559406e219;
        if (((int)(NativeSupport.raw(42809, v254))) == 0) {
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
            v70[1] = "M";
            v70[2] = v68;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v254 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v254 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v76 = NewGlobalRef(v254);
            v254 = sub_46EF4360ED20(a1, 42809, v76);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Integer.class == 0) {
            // goto LABEL_4;
        }
        if (self.intValue == 0) {
            // goto LABEL_4;
        }
        v256 = v21.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = (int)v256;
        if (List.class == 0) {
            // goto LABEL_83;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_83;
        }
        if (arg0 == 0.0) {
            v78 = env;
            if (NullPointerException.class == 0) {
                v79 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // label LABEL_84:
                v82 = env;
                if (Pl.class == 0) {
                    // goto LABEL_144;
                }
                if ((NativeSupport.raw(a1, v79, Pl.class)) == 0) {
                    // goto LABEL_145;
                }
                if (((int)(NativeSupport.raw(42814, v254))) != 0) {
                    // label LABEL_87:
                    v84 = env;
                    v85 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v85[0] = COERCE_DOUBLE(v79);
                    if (Long.class == 0) {
                        // goto LABEL_103;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_103;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_103;
                    }
                    v91 = Long.valueOf();
                    v85[1] = v91;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    v92 = Long.valueOf();
                    v85[2] = v92;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_103;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_103;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_103;
                    }
                    v96 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    if (v96 != 0.0) {
                        Throw();
                        // label LABEL_103:
                        v99 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                        // goto LABEL_129;
                    }
                    v236 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_103;
                    v99 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // label LABEL_129:
                    v82 = env;
                    if ((NativeSupport.raw(a1, v99, Pl.class)) != 0) {
                        // goto LABEL_132;
                    }
                    // label LABEL_145:
                    Throw(v99);
                    // goto LABEL_4;
                    // label LABEL_144:
                    NativeSupport.raw(a1);
                    // goto LABEL_145;
                    // label LABEL_128:
                    v99 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_129;
                }
                if (Object.class == 0) {
                    // goto LABEL_103;
                }
                if (lookup == 0) {
                    // goto LABEL_103;
                }
                v98 = Object.lookup();
                // goto LABEL_103;
                v84 = env;
                if (Class.class == 0) {
                    // goto LABEL_128;
                }
                v104 = NativeSupport.raw(a1, 3, Class.class, 0);
                v84 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_128;
                }
                NativeSupport.raw(a1, v104, 0, MethodHandles.Lookup.class);
                v84 = env;
                if (String.class == 0) {
                    // goto LABEL_128;
                }
                NativeSupport.raw(a1, v104, 1, String.class);
                v84 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_128;
                }
                NativeSupport.raw(a1, v104, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_103;
                }
                v111 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                // goto LABEL_103;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_103;
                }
                v113 = env;
                if (self.findStatic == 0) {
                    v99 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_129;
                }
                v247 = NativeSupport.raw(a1, "d");
                v98.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_103;
                }
                if (Pl.class == 0) {
                    v99 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
                    // goto LABEL_145;
                }
                v118 = env;
                v119 = NativeSupport.raw(a1, 3, Class.class, 0, v247, v111);
                v118 = env;
                NativeSupport.raw(a1, v119, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_127;
                }
                v124 = env;
                if (Long.TYPE == 0) {
                    v131 = COERCE_DOUBLE(NativeSupport.raw(a1));
                    // goto LABEL_245;
                }
                v126 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v119[1] = v126;
                v119[2] = Long.TYPE;
                // label LABEL_127:
                // label LABEL_245:
                if ((v131 instanceof Pl) == 0) {
                    Throw(COERCE_DOUBLE(v131));
                    // goto LABEL_4;
                }
                // label LABEL_132:
                if (((int)(NativeSupport.raw(42818, v254))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v146 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v148 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v148[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v148[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v148[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v155 = MethodType.methodType();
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
                    v146.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v160 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v160[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v160[1] = Long.TYPE;
                    v160[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v169 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v171 = new Object[3];
                    v171[0] = v146;
                    v171[1] = "M";
                    v171[2] = v169;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v254 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v254 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v177 = NewGlobalRef(v254);
                    v254 = sub_46EF4360ED20(a1, 42818, v177);
                }
                v134 = new Object[3];
                v134[0] = COERCE_DOUBLE(v131);
                v139 = Long.valueOf();
                v134[1] = v139;
                v140 = Long.valueOf();
                v134[2] = v140;
                v144 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v144 != 0.0) {
                    Throw();
                    // goto LABEL_4;
                }
                // goto LABEL_191;
                // goto LABEL_4;
                v118 = env;
                v238 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
                v238[0] = v98;
                v238[1] = "M";
                v238[2] = v130;
                v254 = InternalUtil.invokeMethodHandle();
                v254 = InternalUtil.spreadOf();
                v244 = NewGlobalRef(v254);
                v254 = sub_46EF4360ED20(a1, 42814, v244);
                // goto LABEL_87;
                // goto LABEL_127;
                v131 = COERCE_DOUBLE(NativeSupport.raw(a1));
                // goto LABEL_245;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_83:
            v79 = COERCE_DOUBLE(NativeSupport.exceptionOccurred());
            // goto LABEL_84;
        }
        v256 = (int)(v144.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v257 = v23;
        if (v23 != 0) {
            // goto LABEL_24;
        }
        if (((int)v256) == 0) {
            if (self == 0.0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (hS.class == 0) {
                // goto LABEL_4;
            }
            if (self.D == 0) {
                // goto LABEL_4;
            }
            v256 = COERCE_DOUBLE(COERCE_DOUBLE(self).D);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(42819, v254))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v198 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v200 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v200[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v200[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v200[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v206 = MethodType.methodType();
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
                v198.findStatic();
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
                v214 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v217 = env;
                NativeSupport.raw(a1, v214, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v214[1] = Long.TYPE;
                v214[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v226 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v228 = new Object[3];
                v228[0] = v198;
                v228[1] = "\u00db";
                v228[2] = v226;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v254 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v254 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v234 = NewGlobalRef(v254);
                v254 = sub_46EF4360ED20(a1, 42819, v234);
            }
            v180 = new Object[3];
            v180[0] = COERCE_DOUBLE(v256);
            v185 = Long.valueOf();
            v180[1] = v185;
            v186 = Long.valueOf();
            v180[2] = v186;
            v190 = InternalUtil.invokeSpread();
            v256 = (int)(v190.booleanValue());
            // label LABEL_24:
            v25 = (int)v256;
            v26 = ((int)v256) == 0;
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (self.iterator == 0) {
                // goto LABEL_4;
            }
            if (arg0 != 0.0) {
                v256 = COERCE_DOUBLE(arg0.iterator());
                v29 = dbl_46EF43BC41E0[v26];
                v33 = 0.0;
                while (1) {
                    if (self.hasNext == 0) {
                        // goto LABEL_4;
                    }
                    if (v256 == 0.0) {
                        // goto LABEL_191;
                    }
                    v256 = (int)(v256.hasNext());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v256) == 0) {
                        // label LABEL_227:
                        if (0 == 0) {
                            return null;
                        }
                        v100 = env;
                        // goto LABEL_108;
                    }
                    if (self.next == 0) {
                        // goto LABEL_4;
                    }
                    if (v256 == 0.0) {
                        // goto LABEL_191;
                    }
                    v256 = COERCE_DOUBLE(v256.next());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (mK.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((COERCE_DOUBLE(v256) instanceof mK) == 0) {
                        // goto LABEL_192;
                    }
                    v257 = v23;
                    if (v23 != 0) {
                        // goto LABEL_227;
                    }
                    if (hS.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.E == 0) {
                        // goto LABEL_4;
                    }
                    if (self == 0.0) {
                        // goto LABEL_191;
                    }
                    v256 = COERCE_DOUBLE(self).E(v256);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v25 == 0) {
                        break;
                    }
                    if (v256 > v29) {
                        // goto LABEL_46;
                    }
                    // label LABEL_47:
                    v256 = 0;
                    if (0 >= 0xFF) {
                    } else {
                        ++v31;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_4;
                    }
                }
                if (v29 <= v256) {
                    // goto LABEL_47;
                }
                // label LABEL_46:
                // goto LABEL_47;
                // goto LABEL_4;
            }
            // label LABEL_191:
            // label LABEL_192:
            // label LABEL_4:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return null;
        }
        v256 = 0.0;
        if (0 != 0) {
            v100 = env;
            v102 = 0.0;
            // label LABEL_108:
            NativeSupport.raw(a1, COERCE_DOUBLE(v102));
        }
    }

    // native EA: 0x46ef3aaecb40  (()Z)
    // lift confidence: low
    public boolean M() {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v23;
            long v25;
            long v32;
            long v40;
            long v46;
            long v49;
            long v51;
            long v57;
            long v59;
            long v60;
            long v66;
            long v67;
            long v71;
            byte v73;
            long v75;
            long v76;
            long v78;
            long v80;
            long v86;
            long v87;
            long v88;
            long v90;
            long v91;
            long v94;
            long v114;
            long v115;
            byte v169;
            long v170;
            long v183;
            long v184;
            long v190;
            long v192;
            long v198;
            long v200;
            long v201;
            long v206;
            long v210;
            long v212;
            long v218;
            long v306;
            long v310;
            long v312;
            long v313;
            long v319;
            long v323;
            long v329;
            long v334;
            long v338;
            long v340;
            long v346;
            long v460;
            byte v462;
            long v489;
            long v491;

        if (((int)(NativeSupport.raw(42802, v489))) == 0) {
            v23 = Object.lookup();
            return false;
            v25 = new Class[3];
            v25[0] = MethodHandles.Lookup.class;
            v25[1] = String.class;
            v25[2] = MethodType.class;
            v32 = MethodType.methodType();
            v23.findStatic();
            v40 = new Class[2];
            v46 = GetStaticObjectField(Long.class);
            v40[0] = v46;
            v40[1] = Long.TYPE;
            v49 = MethodType.methodType();
            v51 = new Object[3];
            v51[0] = v23;
            v51[1] = "M";
            v51[2] = v49;
            v489 = InternalUtil.invokeMethodHandle();
            v489 = InternalUtil.spreadOf();
            v57 = NewGlobalRef(v489);
            v489 = sub_46EF4360ED20(a1, 42802, v57);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 != 0) {
            // label LABEL_18:
            if (self != 0) {
                self.C();
                return false;
            } else {
                v114 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v115 = NativeSupport.exceptionOccurred();
            // goto LABEL_98;
        }
        if (((int)(NativeSupport.raw(42803, v489))) != 0) {
            // goto LABEL_51;
        }
        // label LABEL_80:
        v91 = NativeSupport.exceptionOccurred();
        // goto LABEL_81;
        v183 = env;
        if (Class.class == 0) {
            // goto LABEL_180;
        }
        v184 = NativeSupport.raw(a1, 3, Class.class, 0);
        v183 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_180;
        }
        NativeSupport.raw(a1, v184, 0, MethodHandles.Lookup.class);
        v183 = env;
        if (String.class == 0) {
            // goto LABEL_180;
        }
        NativeSupport.raw(a1, v184, 1, String.class);
        v183 = env;
        if (MethodType.class == 0) {
            // goto LABEL_180;
        }
        NativeSupport.raw(a1, v184, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_80;
        }
        v190 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_80;
        }
        // goto LABEL_80;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_80;
        }
        v192 = env;
        if (self.findStatic != 0) {
            NativeSupport.raw(a1, "d");
            v90.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            if (Boolean.class == 0) {
                // goto LABEL_80;
            }
            v198 = env;
            v491 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v183 = env;
            // label LABEL_180:
            v91 = NativeSupport.raw(a1);
            // goto LABEL_81;
            NativeSupport.raw(a1, v200, 0, v201);
            if (Long.class == 0) {
                // goto LABEL_80;
            }
            v198 = env;
            v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v200[1] = v206;
            v200[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_80;
            }
            v210 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_80;
            }
            v183 = env;
            v212 = NativeSupport.raw(a1, 3, Object.class, 0, v200, v190);
            v212[0] = v90;
            v212[1] = "\u00db";
            v212[2] = v210;
            v489 = InternalUtil.invokeMethodHandle();
            v489 = InternalUtil.spreadOf();
            v218 = NewGlobalRef(v489);
            v489 = sub_46EF4360ED20(a1, 42803, v218);
            // label LABEL_51:
            v59 = env;
            v60 = NativeSupport.raw(a1, 3, Object.class, 0);
            v60[0] = self;
            v66 = Long.valueOf();
            v60[1] = v66;
            v67 = Long.valueOf();
            v60[2] = v67;
            v71 = InternalUtil.invokeSpread();
            v73 = v71.booleanValue();
            if (v73 == 0) {
                return false;
            }
            if (self == 0) {
                v75 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_300;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
            }
            if (hS.class == 0) {
                // goto LABEL_265;
            }
            v75 = env;
            v76 = NativeSupport.raw(a1, self, self.S);
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            if (((int)(NativeSupport.raw(42807, v489))) != 0) {
                // goto LABEL_70;
            }
            if (Object.class == 0) {
                // goto LABEL_265;
            }
            if (lookup == 0) {
                // goto LABEL_265;
            }
            v310 = Object.lookup();
            // goto LABEL_265;
            v312 = env;
            if (Class.class == 0) {
                // goto LABEL_401;
            }
            v313 = NativeSupport.raw(a1, 3, Class.class, 0);
            v312 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_401;
            }
            NativeSupport.raw(a1, v313, 0, MethodHandles.Lookup.class);
            v312 = env;
            if (String.class == 0) {
                // goto LABEL_401;
            }
            NativeSupport.raw(a1, v313, 1, String.class);
            v312 = env;
            if (MethodType.class == 0) {
                // goto LABEL_401;
            }
            NativeSupport.raw(a1, v313, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_265;
            }
            v319 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            if (hS.class == 0) {
                // goto LABEL_265;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_265;
            }
            v323 = env;
            if (self.findStatic == 0) {
                v306 = NativeSupport.raw(a1);
                // label LABEL_301:
                v94 = env;
                if ((NativeSupport.raw(a1, v306, Pl.class)) == 0) {
                    if ((v306 instanceof Pl) == 0) {
                        // goto LABEL_392;
                    }
                    // goto LABEL_345;
                }
                // goto LABEL_303;
                // label LABEL_391:
                NativeSupport.raw(a1);
                // goto LABEL_392;
            }
            NativeSupport.raw(a1, "d");
            v310.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            if (Boolean.class == 0) {
                // goto LABEL_265;
            }
            v75 = env;
            v491 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v312 = env;
            v329 = NativeSupport.raw(a1, 3, Class.class, 0);
            v312 = env;
            NativeSupport.raw(a1, v329, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_265;
            }
            v75 = env;
            v334 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v329[1] = v334;
            v329[2] = Long.TYPE;
            v338 = MethodType.methodType();
            v312 = env;
            v340 = NativeSupport.raw(a1, 3, Object.class, 0, v329, v319);
            v340[0] = v310;
            v340[1] = "\u00db";
            v340[2] = v338;
            if (InternalUtil.class == 0) {
                // goto LABEL_76;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_76;
            }
            v489 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_76;
            }
            v489 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_76;
            }
            v346 = NewGlobalRef(v489);
            v489 = sub_46EF4360ED20(a1, 42807, v346);
            // label LABEL_70:
            v78 = env;
            v80 = NativeSupport.raw(a1, 3, Object.class, 0);
            v80[0] = v76;
            v86 = Long.valueOf();
            v80[1] = v86;
            v87 = Long.valueOf();
            v80[2] = v87;
            v460 = InternalUtil.invokeSpread();
            v462 = v460.booleanValue();
            if (v462 == 0) {
                return false;
            }
            // goto LABEL_18;
            // label LABEL_76:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_388;
            // goto LABEL_401;
            // label LABEL_265:
            v306 = NativeSupport.exceptionOccurred();
            // goto LABEL_301;
            // goto LABEL_300;
            // label LABEL_401:
            v306 = NativeSupport.raw(a1);
            // goto LABEL_301;
            // label LABEL_300:
            v306 = NativeSupport.raw(a1);
            // goto LABEL_301;
            // goto LABEL_80;
            // goto LABEL_80;
            // goto LABEL_180;
            v91 = NativeSupport.raw(a1);
        } else {
            v91 = NativeSupport.raw(a1);
        }
        // label LABEL_81:
        v94 = env;
        if (Pl.class == 0) {
            // goto LABEL_391;
        }
        if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
            v170 = env;
            // label LABEL_145:
            v169 = NativeSupport.raw(a1, v91, Pl.class);
            // label LABEL_146:
            if (v169 == 0) {
                // goto LABEL_392;
            }
            // goto LABEL_217;
        }
        // goto LABEL_83;
    }

    // native EA: 0x46ef3aaf1b10  ((La/i9;)Z)
    // lift confidence: low
    protected boolean o(i9 arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x251, ExceptionClear x402, ExceptionOccurred x446, GetStaticLongField x1, GetStaticObjectField x55, IsInstanceOf x340, NewGlobalRef x25, NewObjectArray x100, NewStringUTF x50, SetObjectArrayElement x298, Throw x7, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3ab08990  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean y(Object[] arg0) {
            byte v11;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v54;
            long v55;
            long v59;
            long v61;
            long v66;
            long v67;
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
            long v119;
            long v125;
            long v128;
            long v130;
            long v134;
            long v136;
            long v138;
            long v144;
            long v149;
            long v152;
            long v160;
            long v162;
            long v166;
            long v168;
            long v170;
            long v176;
            long v181;
            long v191;
            long v193;
            long v197;
            long v201;
            long v205;
            long v206;
            long v209;
            long v211;
            long v213;
            long v220;
            long v225;
            long v234;
            long v236;
            long v242;
            long v246;
            long v248;
            long v249;
            long v256;
            long v258;
            long v262;
            long v266;
            long v268;
            long v271;
            long v273;
            long v279;
            long v281;
            long v287;
            long v288;
            long v292;
            long v293;
            long v297;
            long v299;
            long v306;
            long v311;
            long v320;
            long v322;
            long v329;
            long v334;
            long v335;
            long v339;
            long v340;
            long v347;
            long v349;
            long v356;
            long v364;
            long v374;
            long v376;
            long v382;
            long v384;
            long v389;
            long v390;
            long v394;
            long v405;
            long v410;
            long v411;
            long v412;
            long v413;
            long v416;
            long v418;

        v413 = 1;
        if (arg0 == 0) {
            // goto LABEL_57;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_58;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_62:
            // label LABEL_58:
            // goto LABEL_59;
        }
        if (arg0[1] == 0) {
            // goto LABEL_57;
        }
        v412 = arg0[1].longValue();
        v413 = 0;
        if (arg0 == 0) {
            // label LABEL_57:
            // goto LABEL_58;
        }
        if ((((int)v413) >= arg0.length) || (((int)v413) < 0)) {
            // goto LABEL_3;
        }
        v412 = arg0[v413];
        if ((v412 instanceof M3) == 0) {
            // goto LABEL_62;
        }
        v22 = hS.ab ^ v412;
        if (((int)(NativeSupport.raw(42820, v410))) == 0) {
            v70 = Object.lookup();
            return false;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v70.findStatic();
            v87 = new Class[2];
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v70;
            v98[1] = "M";
            v98[2] = v96;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 42820, v104);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v411 = v34.intValue();
        if (((int)(NativeSupport.raw(42823, v410))) == 0) {
            v106 = Object.lookup();
            return false;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v114 = MethodType.methodType();
            return false;
            v418 = v106.findStatic();
            return false;
            v119 = new Class[2];
            v125 = GetStaticObjectField(Long.class);
            v119[0] = v125;
            v119[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v106;
            v130[1] = "\u00e9";
            v130[2] = v128;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 42823, v134);
        }
        v37 = new Object[2];
        v42 = Long.valueOf();
        v37[0] = v42;
        v43 = Long.valueOf();
        v37[1] = v43;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42824, v410))) == 0) {
            v136 = Object.lookup();
            return false;
            v138 = new Class[3];
            v138[0] = MethodHandles.Lookup.class;
            v138[1] = String.class;
            v138[2] = MethodType.class;
            v144 = MethodType.methodType();
            return false;
            v136.findStatic();
            return false;
            v149 = new Class[3];
            v152 = env;
            NativeSupport.raw(a1, v149, 0, Object.class);
            v149[1] = Long.TYPE;
            v149[2] = Long.TYPE;
            v160 = MethodType.methodType();
            v162 = new Object[3];
            v162[0] = v136;
            v162[1] = "\u00db";
            v162[2] = v160;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 42824, v166);
        }
        v49 = new Object[3];
        v49[0] = v47;
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        v59 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42826, v410))) == 0) {
            v168 = Object.lookup();
            return false;
            v170 = new Class[3];
            v170[0] = MethodHandles.Lookup.class;
            v170[1] = String.class;
            v170[2] = MethodType.class;
            v176 = MethodType.methodType();
            return false;
            v418 = v168.findStatic();
            return false;
            v181 = new Class[4];
            v181[0] = Object.class;
            v181[1] = Object.class;
            v181[2] = Long.TYPE;
            v181[3] = Long.TYPE;
            v191 = MethodType.methodType();
            v193 = new Object[3];
            v193[0] = v168;
            v193[1] = "\u00db";
            v193[2] = v191;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v197 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 42826, v197);
        }
        v61 = new Object[4];
        v61[0] = v59;
        v61[1] = v412;
        v66 = Long.valueOf();
        v61[2] = v66;
        v67 = Long.valueOf();
        v61[3] = v67;
        v201 = InternalUtil.invokeSpread();
        if (hS.class == 0) {
            // goto LABEL_183;
        }
        if (self.W == 0) {
            // goto LABEL_183;
        }
        if (self == 0) {
            v205 = env;
            if (NullPointerException.class == 0) {
                v206 = NativeSupport.raw(a1);
                // label LABEL_187:
                v209 = env;
                if ((NativeSupport.raw(a1, v206, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(42828, v410))) == 0) {
                        v211 = Object.lookup();
                        return false;
                        v213 = new Class[3];
                        v213[0] = MethodHandles.Lookup.class;
                        v213[1] = String.class;
                        v213[2] = MethodType.class;
                        v220 = MethodType.methodType();
                        return false;
                        v211.findStatic();
                        return false;
                        v225 = new Class[3];
                        v225[0] = Object.class;
                        v225[1] = Long.TYPE;
                        v225[2] = Long.TYPE;
                        v234 = MethodType.methodType();
                        v236 = new Object[3];
                        v236[0] = v211;
                        v236[1] = "M";
                        v236[2] = v234;
                        v410 = InternalUtil.invokeMethodHandle();
                        v410 = InternalUtil.spreadOf();
                        v242 = NewGlobalRef(v410);
                        // goto LABEL_292;
                    }
                    // label LABEL_293:
                    v329 = new Object[3];
                    v329[0] = v206;
                    v334 = Long.valueOf();
                    v329[1] = v334;
                    v335 = Long.valueOf();
                    v329[2] = v335;
                    v339 = InternalUtil.invokeSpread();
                    if (v339 != 0) {
                        v340 = env;
                        // label LABEL_359:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // goto LABEL_355;
                }
                // label LABEL_358:
                v340 = env;
                // goto LABEL_359;
                // label LABEL_357:
                NativeSupport.raw(a1);
                // goto LABEL_358;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_183:
            v206 = NativeSupport.exceptionOccurred();
            // goto LABEL_187;
        }
        v411 = v339.W(&0x4C4854744E36A228);
        if (NativeSupport.hasException()) {
            // goto LABEL_183;
        }
        if ((v411 != 0) || (((int)v411) != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(42829, v410))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_257;
            }
            if (lookup == 0) {
                // goto LABEL_257;
            }
            v246 = Object.lookup();
            // goto LABEL_257;
            v248 = env;
            if (Class.class == 0) {
                // goto LABEL_260;
            }
            v249 = NativeSupport.raw(a1, 3, Class.class, 0);
            v248 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_260;
            }
            NativeSupport.raw(a1, v249, 0, MethodHandles.Lookup.class);
            v248 = env;
            if (String.class == 0) {
                // goto LABEL_260;
            }
            NativeSupport.raw(a1, v249, 1, String.class);
            v248 = env;
            if (MethodType.class == 0) {
                // goto LABEL_260;
            }
            NativeSupport.raw(a1, v249, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_257;
            }
            v256 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            // goto LABEL_257;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_257;
            }
            v258 = env;
            if (self.findStatic == 0) {
                v293 = NativeSupport.raw(a1);
                // goto LABEL_261;
            }
            v405 = NativeSupport.raw(a1, "d");
            v416 = v246.findStatic();
            // goto LABEL_257;
            v248 = env;
            if (Class.class == 0) {
                // goto LABEL_260;
            }
            v262 = NativeSupport.raw(a1, 2, Class.class, 0, v405, v256, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // label LABEL_257:
                v293 = NativeSupport.exceptionOccurred();
                // goto LABEL_261;
            }
            v266 = env;
            if (Long.TYPE == 0) {
                v293 = NativeSupport.raw(a1);
                // goto LABEL_261;
            }
            v268 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v262[0] = v268;
            v262[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_257;
            }
            v271 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            v248 = env;
            if (Object.class == 0) {
                // label LABEL_260:
                v293 = NativeSupport.raw(a1);
                // label LABEL_261:
                v209 = env;
                if ((NativeSupport.raw(a1, v293, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(42832, v410))) == 0) {
                        v297 = Object.lookup();
                        return false;
                        v299 = new Class[3];
                        v299[0] = MethodHandles.Lookup.class;
                        v299[1] = String.class;
                        v299[2] = MethodType.class;
                        v306 = MethodType.methodType();
                        return false;
                        v297.findStatic();
                        return false;
                        v311 = new Class[3];
                        v311[0] = Object.class;
                        v311[1] = Long.TYPE;
                        v311[2] = Long.TYPE;
                        v320 = MethodType.methodType();
                        v322 = new Object[3];
                        v322[0] = v297;
                        v322[1] = "M";
                        v322[2] = v320;
                        v410 = InternalUtil.invokeMethodHandle();
                        v410 = InternalUtil.spreadOf();
                        v242 = NewGlobalRef(v410);
                        // label LABEL_292:
                        v410 = sub_46EF4360ED20(a1, 42832, v242);
                        // goto LABEL_293;
                    }
                    // goto LABEL_293;
                }
                // goto LABEL_358;
                // goto LABEL_357;
            }
            v273 = NativeSupport.raw(a1, 3, Object.class, 0, v262);
            v273[0] = v246;
            v273[1] = "\u00e9";
            v273[2] = v271;
            if (InternalUtil.class == 0) {
                // goto LABEL_257;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_257;
            }
            v410 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_257;
            }
            v410 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_257;
            }
            v279 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 42829, v279);
        }
        v248 = env;
        if (Object.class == 0) {
            // goto LABEL_260;
        }
        v281 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_257;
        }
        if (Long.class == 0) {
            // goto LABEL_257;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_257;
        }
        v287 = Long.valueOf();
        v281[0] = v287;
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        v288 = Long.valueOf();
        v281[1] = v288;
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_257;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_257;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_257;
        }
        v292 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_257;
        }
        if (v293 == v292) {
            return false;
        }
        v411 = self.D();
        if (((int)(NativeSupport.raw(42836, v410))) == 0) {
            v347 = Object.lookup();
            return false;
            v349 = new Class[3];
            v349[0] = MethodHandles.Lookup.class;
            v349[1] = String.class;
            v349[2] = MethodType.class;
            v356 = MethodType.methodType();
            return false;
            v347.findStatic();
            v364 = new Class[4];
            v364[0] = Object.class;
            v364[1] = Object.class;
            v364[2] = Long.TYPE;
            v364[3] = Long.TYPE;
            v374 = MethodType.methodType();
            v376 = new Object[3];
            v376[0] = v347;
            v376[1] = "\u00db";
            v376[2] = v374;
            v410 = InternalUtil.invokeMethodHandle();
            v410 = InternalUtil.spreadOf();
            v382 = NewGlobalRef(v410);
            v410 = sub_46EF4360ED20(a1, 42836, v382);
        }
        v384 = new Object[4];
        v384[0] = self.G;
        v384[1] = v411;
        v389 = Long.valueOf();
        v384[2] = v389;
        v390 = Long.valueOf();
        v384[3] = v390;
        v394 = InternalUtil.invokeSpread();
        v411 = (int)(v394.booleanValue());
    }

    // native EA: 0x46ef3ab0d2a0  (()Z)
    // lift confidence: low
    protected boolean Z() {
            long v5;
            long v7;
            long v10;
            long v14;
            long v17;

        if (self == 0) {
            v5 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_9;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_8;
            }
        }
        if (hS.class == 0) {
            // label LABEL_8:
            v7 = NativeSupport.exceptionOccurred();
            // goto LABEL_10;
        }
        v5 = env;
        NativeSupport.raw(a1, self, self.p);
        return false;
        // goto LABEL_8;
        // label LABEL_9:
        v7 = NativeSupport.raw(a1);
        // label LABEL_10:
        v10 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_18;
        }
        if ((NativeSupport.raw(a1, v7, Pl.class)) == 0) {
            // label LABEL_18:
            v14 = env;
            // goto LABEL_19;
        }
        v17 = hS.c(v7);
        if (v17 != 0) {
            v14 = env;
            // label LABEL_19:
            NativeSupport.raw(a1);
            return false;
        }
    }

    // native EA: 0x46ef3ab0d500  (()La/eC;)
    // lift confidence: low
    protected eC j() {
            long v7;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v31;
            long v36;
            long v37;
            long v41;
            long v44;
            long v49;
            long v50;
            long v54;
            long v60;
            long v62;
            long v68;
            long v76;
            long v85;
            long v87;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v111;
            long v113;
            long v120;
            long v128;
            long v137;
            long v139;
            long v145;
            long v147;
            long v152;
            long v153;
            long v157;
            long v162;
            long v164;
            long v171;
            long v179;
            long v182;
            long v191;
            long v193;
            long v199;
            long v201;
            long v203;
            long v209;
            long v214;
            long v217;
            long v229;
            long v231;
            long v235;
            long v238;
            long v240;
            long v247;
            long v255;
            long v263;
            long v265;
            long v271;
            long v281;
            long v283;
            long v284;
            long v287;

        v7 = hS.ab ^ 0x33EF2C64C45C;
        v283 = eC.y(CEs.class);
        if (((int)(NativeSupport.raw(42839, v281))) == 0) {
            v162 = Object.lookup();
            return null;
            v164 = new Class[3];
            v164[0] = MethodHandles.Lookup.class;
            v164[1] = String.class;
            v164[2] = MethodType.class;
            v171 = MethodType.methodType();
            return null;
            v162.findStatic();
            v179 = new Class[3];
            v182 = env;
            NativeSupport.raw(a1, v179, 0, Object.class);
            v179[1] = Long.TYPE;
            v179[2] = Long.TYPE;
            v191 = MethodType.methodType();
            v193 = new Object[3];
            v193[0] = v162;
            v193[1] = "\u00db";
            v193[2] = v191;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 42839, v199);
        }
        v14 = new Object[3];
        v14[0] = self.a;
        v19 = Long.valueOf();
        v14[1] = v19;
        v20 = Long.valueOf();
        v14[2] = v20;
        v24 = InternalUtil.invokeSpread();
        v284 = v24.floatValue();
        if (((int)(NativeSupport.raw(42840, v281))) == 0) {
            v201 = Object.lookup();
            return null;
            v203 = new Class[3];
            v203[0] = MethodHandles.Lookup.class;
            v203[1] = String.class;
            v203[2] = MethodType.class;
            v209 = MethodType.methodType();
            return null;
            v201.findStatic();
            return null;
            v214 = new Class[4];
            v217 = env;
            NativeSupport.raw(a1, v214, 0, Object.class);
            v214[1] = Float.TYPE;
            v214[2] = Long.TYPE;
            v214[3] = Long.TYPE;
            v229 = MethodType.methodType();
            v231 = new Object[3];
            v231[0] = v201;
            v231[1] = "\u00db";
            v231[2] = v229;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v235 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 42840, v235);
        }
        v27 = new Object[4];
        v27[0] = v283;
        v31 = Float.valueOf();
        v27[1] = v31;
        v36 = Long.valueOf();
        v27[2] = v36;
        v37 = Long.valueOf();
        v27[3] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42842, v281))) == 0) {
            v238 = Object.lookup();
            return null;
            v240 = new Class[3];
            v240[0] = MethodHandles.Lookup.class;
            v240[1] = String.class;
            v240[2] = MethodType.class;
            v247 = MethodType.methodType();
            return null;
            v238.findStatic();
            v255 = new Class[3];
            v255[0] = Object.class;
            v255[1] = Long.TYPE;
            v255[2] = Long.TYPE;
            v263 = MethodType.methodType();
            v265 = new Object[3];
            v265[0] = v238;
            v265[1] = "\u00db";
            v265[2] = v263;
            v281 = InternalUtil.invokeMethodHandle();
            v281 = InternalUtil.spreadOf();
            v271 = NewGlobalRef(v281);
            v281 = sub_46EF4360ED20(a1, 42842, v271);
        }
        v44 = new Object[3];
        v44[0] = self.O;
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v54 = InternalUtil.invokeSpread();
        v284 = (int)(v54.booleanValue());
        if (v41 != 0) {
            v283 = v41.m(v284);
            if (((int)(NativeSupport.raw(42845, v281))) == 0) {
                v60 = Object.lookup();
                return null;
                v62 = new Class[3];
                v62[0] = MethodHandles.Lookup.class;
                v62[1] = String.class;
                v62[2] = MethodType.class;
                v68 = MethodType.methodType();
                return null;
                v287 = v60.findStatic();
                v76 = new Class[3];
                v76[0] = Object.class;
                v76[1] = Long.TYPE;
                v76[2] = Long.TYPE;
                v85 = MethodType.methodType();
                v87 = new Object[3];
                v87[0] = v60;
                v87[1] = "\u00db";
                v87[2] = v85;
                v281 = InternalUtil.invokeMethodHandle();
                v281 = InternalUtil.spreadOf();
                v93 = NewGlobalRef(v281);
                v281 = sub_46EF4360ED20(a1, 42845, v93);
            }
            v95 = new Object[3];
            v95[0] = self.L;
            v100 = Long.valueOf();
            v95[1] = v100;
            v101 = Long.valueOf();
            v95[2] = v101;
            v105 = InternalUtil.invokeSpread();
            v284 = (int)(v105.booleanValue());
            if (v283 == 0) {
                // goto LABEL_255;
            }
            v283 = v283.I(v284);
            if (((int)(NativeSupport.raw(42846, v281))) == 0) {
                v111 = Object.lookup();
                return null;
                v113 = new Class[3];
                v113[0] = MethodHandles.Lookup.class;
                v113[1] = String.class;
                v113[2] = MethodType.class;
                v120 = MethodType.methodType();
                return null;
                v111.findStatic();
                v128 = new Class[3];
                v128[0] = Object.class;
                v128[1] = Long.TYPE;
                v128[2] = Long.TYPE;
                v137 = MethodType.methodType();
                v139 = new Object[3];
                v139[0] = v111;
                v139[1] = "\u00db";
                v139[2] = v137;
                v281 = InternalUtil.invokeMethodHandle();
                v281 = InternalUtil.spreadOf();
                v145 = NewGlobalRef(v281);
                v281 = sub_46EF4360ED20(a1, 42846, v145);
            }
            v147 = new Object[3];
            v147[0] = self.h;
            v152 = Long.valueOf();
            v147[1] = v152;
            v153 = Long.valueOf();
            v147[2] = v153;
            v157 = InternalUtil.invokeSpread();
            v284 = (int)(v157.booleanValue());
            if (v283 != 0) {
                v283 = v283.a(v284);
                return null;
            }
            // label LABEL_255:
            // goto LABEL_256;
        } else {
            // label LABEL_256:
        }
    }

    protected boolean E() {
        // non-native method; body present in original jar bytecode
        return false;
    }

    protected boolean W(Pg arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    protected C01 D() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    protected Priority Q() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    protected boolean i(F_ arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    protected mK Z(F_ arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    protected List V() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3ab10b40  (()La/bN;)
    // lift confidence: high
    public bN u() {
            return self.a;
    }

    // native EA: 0x46ef3ab10c40  (()La/bN;)
    // lift confidence: high
    public bN f() {
            return self.A;
    }

    // native EA: 0x46ef3ab10d40  (()La/AV;)
    // lift confidence: high
    public AV h() {
            return self.w;
    }

    // native EA: 0x46ef3ab10e40  (()La/AC;)
    // lift confidence: high
    public AC d() {
            return self.G;
    }

    // native EA: 0x46ef3ab10f40  (()La/AQ;)
    // lift confidence: high
    public AQ t() {
            return self.v;
    }

    // native EA: 0x46ef3ab11040  (()La/AG;)
    // lift confidence: high
    public AG V() {
            return self.F;
    }

    // native EA: 0x46ef3ab11140  (()La/AG;)
    // lift confidence: high
    public AG B() {
            return self.U;
    }

    // native EA: 0x46ef3ab11240  (()La/AQ;)
    // lift confidence: high
    public AQ E() {
            return self.J;
    }

    // native EA: 0x46ef3ab11340  (()La/bZ;)
    // lift confidence: high
    public bZ S() {
            return self.I;
    }

    // native EA: 0x46ef3ab11440  (()La/ri;)
    // lift confidence: high
    public ri M() {
            return self.r;
    }

    // native EA: 0x46ef3ab11540  (()La/ri;)
    // lift confidence: high
    public ri U() {
            return self.f;
    }

    // native EA: 0x46ef3ab11640  (()La/bZ;)
    // lift confidence: high
    public bZ w() {
            return self.Z;
    }

    // native EA: 0x46ef3ab11740  (()La/ri;)
    // lift confidence: high
    public ri l() {
            return self.g;
    }

    // native EA: 0x46ef3ab11840  (()La/ri;)
    // lift confidence: high
    public ri m() {
            return self.j;
    }

    // native EA: 0x46ef3ab11940  (()La/bZ;)
    // lift confidence: high
    public bZ O() {
            return self.l;
    }

    // native EA: 0x46ef3ab11a40  (()La/ri;)
    // lift confidence: high
    public ri f() {
            return self.E;
    }

    // native EA: 0x46ef3ab11b40  (()La/ri;)
    // lift confidence: high
    public ri o() {
            return self.D;
    }

    // native EA: 0x46ef3ab11c40  (()La/bZ;)
    // lift confidence: high
    public bZ J() {
            return self.z;
    }

    // native EA: 0x46ef3ab11d40  (()La/ri;)
    // lift confidence: high
    public ri a() {
            return self.k;
    }

    // native EA: 0x46ef3ab11e40  (()La/ri;)
    // lift confidence: high
    public ri k() {
            return self.d;
    }

    // native EA: 0x46ef3ab11f40  (()La/bZ;)
    // lift confidence: high
    public bZ b() {
            return self.u;
    }

    // native EA: 0x46ef3ab12040  (()La/ri;)
    // lift confidence: high
    public ri q() {
            return self.R;
    }

    // native EA: 0x46ef3ab12140  (()La/ri;)
    // lift confidence: high
    public ri V() {
            return self.b;
    }

    // native EA: 0x46ef3ab12240  (()La/ri;)
    // lift confidence: high
    public ri p() {
            return self.X;
    }

    // native EA: 0x46ef3ab12340  (()La/bu;)
    // lift confidence: high
    public bu i() {
            return self.N;
    }

    // native EA: 0x46ef3ab12440  (()La/rR;)
    // lift confidence: high
    public rR v() {
            return self.O;
    }

    // native EA: 0x46ef3ab12540  (()La/rR;)
    // lift confidence: high
    public rR i() {
            return self.L;
    }

    // native EA: 0x46ef3ab12640  (()La/rR;)
    // lift confidence: high
    public rR m() {
            return self.h;
    }

    // native EA: 0x46ef3ab12740  (()La/AQ;)
    // lift confidence: high
    public AQ R() {
            return self.o;
    }

    // native EA: 0x46ef3ab12840  (()La/aZ;)
    // lift confidence: high
    public aZ I() {
            return self.q;
    }

    // native EA: 0x46ef3ab12940  (()La/DJ;)
    // lift confidence: high
    public DJ z() {
            return self.S;
    }

    // native EA: 0x46ef3ab12a40  (()La/CEs;)
    // lift confidence: high
    public CEs J() {
            return self.p;
    }

    // native EA: 0x46ef3ab12b40  ((La/F_;)Z)
    // lift confidence: high
    private boolean lambda$submitPlacement$1(F_ arg0) {
        if (self != 0) {
            self.i(arg0);
        }
            return (self.i(arg0) != 0);
    }

    // native EA: 0x46ef3ab12c30  ((La/mz;J)Z)
    // lift confidence: low
    private boolean lambda$submitPlacement$0(mz arg0, long arg1) {
            long v16;
            long v22;

        v16 = Long.valueOf((arg1 ^ hS.ab) ^ 0x2960FE690926);
        // [invalid target] (arg1 ^ hS.ab) ^ 0x2960FE690926[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // label LABEL_17:
            return false;
        }
        arg0[0] = /*value unresolved*/ null;
        v22 = self.j(arg0);
        return false;
        // goto LABEL_17;
    }

    public static void N(int arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int e() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    public static int n() {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3ab12f80  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl c(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3ab14c90  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3ab12f90  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6387;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (hS.class == 0) {
            // goto LABEL_186;
        }
        if (hS.gb == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (hS.gb == 0) {
            // goto LABEL_183;
        }
        v129 = hS.gb.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (hS.class == 0) {
            // goto LABEL_23;
        }
        if (hS.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (hS.hb == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, hS.class, hS.hb);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(42849, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 42849, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(42851, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 42851, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, hS.class, hS.hb);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (hS.fb == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= hS.fb.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(42854, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 42854, v112);
                                    }
                                    if (hS.fb[0] == 0) {
                                        break;
                                    }
                                    v129 = hS.fb[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = hS.a(v129);
                                    if (hS.gb == 0) {
                                        break;
                                    }
                                    v129 = hS.gb.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(42852, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x530068002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 42852, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ab17110  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3ab15420  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = hS.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef3ab15f60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (hS.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (hS.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(42859, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 42859, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(42861, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 42861, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(42863, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 42863, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, hS.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3ab171e0  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x253D;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hS.lb == 0) {
            // goto LABEL_206;
        }
        v158 = hS.lb.get(v9);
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
        if (hS.kb == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hS.kb.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hS.kb, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hS.kb, v40, 2);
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
        if (hS.mb == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hS.mb.get(v158);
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
            if (((int)(NativeSupport.raw(42860, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 42860, v119);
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
            if (((int)(NativeSupport.raw(42862, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 42862, v125);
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
                        if (((int)(NativeSupport.raw(42865, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x530068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 42865, v155);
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
            if (hS.class == 0) {
                // goto LABEL_185;
            }
            if (hS.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hS.mb == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hS.class, hS.mb);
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
        if (hS.lb == 0) {
            // goto LABEL_206;
        }
        v158 = hS.lb.putIfAbsent(v9);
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

    // native EA: 0x46ef3ab194c0  ((IJIIJ)I)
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

    // native EA: 0x46ef3ab19590  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = hS.b(v73);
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

    // native EA: 0x46ef3ab1a190  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hS.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(42868, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 42868, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(42869, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 42869, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(42870, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 42870, v86);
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

    // native EA: 0x46ef3ab1b400  ((JJ)I)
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
        if (hS.class == 0) {
            // goto LABEL_138;
        }
        if (hS.rb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hS.rb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hS.rb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hS.rb[0] != 0) {
            // goto LABEL_7;
        }
        if (hS.class == 0) {
            // goto LABEL_138;
        }
        if (hS.qb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hS.qb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hS.qb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hS.qb[0] != 0) && ((hS.qb[0] instanceof String) != 0)) {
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
                    v62 = (0 + ((v5 >> 35) & 0x7F)) + (((0 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hS.qb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hS.qb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hS.qb[0].toCharArray();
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
                        if (hS.class == 0) {
                            break;
                        }
                        if (hS.rb == 0) {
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
                        if (hS.rb == 0) {
                            // goto LABEL_135;
                        }
                        hS.rb[(int)v6] = v50;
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

    private static void x() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3ab1c2c0  ((JJ)Ljava/lang/Class;)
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

        v53 = hS.a(arg0);
        v54 = v53;
        if (hS.qb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hS.qb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hS.qb[0] == 0) || (v15 = hS.qb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hS.qb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hS.class == 0) {
            // goto LABEL_41;
        }
        if (hS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hS.rb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hS.class, hS.rb);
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
        if (hS.class == 0) {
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
        if (hS.class == 0) {
            // goto LABEL_41;
        }
        if (hS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hS.class, hS.qb);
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

    // native EA: 0x46ef3ab1caa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3ab1cf20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hS.class == 0) {
            // goto LABEL_4;
        }
        if (hS.a == 0) {
            // goto LABEL_4;
        }
        v30 = hS.a(arg0);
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
                if (hS.class == 0) {
                    // goto LABEL_4;
                }
                if (hS.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hS.b(v30);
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

    // native EA: 0x46ef3ab1d300  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hS.class == 0) {
            // goto LABEL_4;
        }
        if (hS.a == 0) {
            // goto LABEL_4;
        }
        v150 = hS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hS.qb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hS.qb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hS.qb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hS.qb[0] != 0) {
            v16 = hS.qb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hS.rb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hS.rb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hS.rb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hS.rb[0] != 0) {
                        v150 = hS.rb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hS.rb[0] != 0) {
                            v150 = hS.rb[0].substring(v151);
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
                            if (hS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hS.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hS.b(v150);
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
                            if (hS.rb[0] != 0) {
                                v150 = hS.rb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hS.rb[0] != 0) {
                                    v150 = hS.rb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hS.rb[0] != 0) {
                                        v150 = hS.rb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hS.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hS.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hS.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hS.qb == 0) {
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
                                                if (hS.qb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hS.qb[(int)v151] = v124;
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
                                                        if (hS.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hS.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hS.b(v150);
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
                                            if (hS.rb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hS.rb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(42871, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 42871, v94);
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
                                                if (((int)(NativeSupport.raw(42872, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 42872, v148);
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
                                            if (hS.rb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hS.rb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hS.rb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hS.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hS.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hS.b(&0x3294DECA3629F);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hS.rb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hS.class == 0) {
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
        v108 = hS.qb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hS.qb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hS.qb[0].getKey();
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

    // native EA: 0x46ef3ab1f2e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3ab1fa60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hS.class == 0) {
            // goto LABEL_4;
        }
        if (hS.a == 0) {
            // goto LABEL_4;
        }
        v37 = hS.a(arg0);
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
                if (hS.class == 0) {
                    // goto LABEL_4;
                }
                if (hS.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hS.b(v37);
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

    // native EA: 0x46ef3ab2a2e0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hS.class == 0) {
            // goto LABEL_4;
        }
        if (hS.a == 0) {
            // goto LABEL_4;
        }
        v315 = hS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hS.qb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hS.qb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hS.qb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hS.qb[0] == 0) || (v16 = hS.qb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hS.qb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hS.qb[0] != 0) {
                v315 = hS.qb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.rb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.rb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.rb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.rb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.rb[0].substring(v316);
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
        if (hS.class == 0) {
            // goto LABEL_4;
        }
        if (hS.b == 0) {
            // goto LABEL_4;
        }
        v315 = hS.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.rb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.rb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.rb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.rb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.rb[0].substring(v316);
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
                if (hS.class == 0) {
                    // goto LABEL_4;
                }
                if (hS.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hS.b(v315);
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
        if (hS.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hS.a == 0) {
                // goto LABEL_4;
            }
            v315 = hS.a(&AbstractMap.SimpleImmutableEntry.rb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.rb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(42894, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 42894, v105);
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
            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.rb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hS.b(&0x3294DECA3629F);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.rb[0].getInterfaces();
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
                            if (hS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hS.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hS.b(v315);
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
                        if (hS.qb == 0) {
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
                        if (hS.qb == 0) {
                            // goto LABEL_289;
                        }
                        hS.qb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(42895, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 42895, v172);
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
                        if (((int)(NativeSupport.raw(42896, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 42896, v197);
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
                        if (hS.qb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hS.qb[0].getName();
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
                        if (hS.qb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hS.qb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.rb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.rb[0][0];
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
                                if (((int)(NativeSupport.raw(42897, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 42897, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.rb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.rb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.rb[0].toString();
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
                        if (hS.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hS.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hS.b(&0x3294DECA3629F);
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
            if (hS.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.qb == 0) {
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
        if (Class.qb == 0) {
            // goto LABEL_289;
        }
        Class.qb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3ab1fec0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 200)) > 0x26) || (, !(_bittest64(&0x4600000001, (int)(v139 + 56))))) {
            if (hS.class == 0) {
                // goto LABEL_18;
            }
            if (hS.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (hS.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, hS.class, hS.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (hS.qb == 0) {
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
            v139 = NativeSupport.raw(a1, hS.class, hS.qb);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (hS.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, hS.class, hS.a, arg4);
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
                                if (v139 == 77) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 219) {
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
        if (hS.class == 0) {
            // goto LABEL_18;
        }
        if (hS.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hS.class, hS.c, arg4);
        v20 = env;
        if (hS.qb == 0) {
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
        v139 = NativeSupport.raw(a1, hS.class, hS.qb);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (hS.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, hS.class, hS.a, arg4);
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
                            case 200:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 233:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 238:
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
        if (((int)(NativeSupport.raw(42876, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 42876, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(42877, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 42877, v111);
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
        if (((int)(NativeSupport.raw(42878, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 42878, v114);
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

    // native EA: 0x46ef3ab21ce0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hS.a(arg0);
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

    // native EA: 0x46ef3ab22360  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (hS.class == 0) {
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
        if (hS.class == 0) {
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
        if (((int)(NativeSupport.raw(42873, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 42873, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(42874, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 42874, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(42875, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 42875, v79);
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
            super.<init>(v86, hS.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3ab23510  (()V)
    // lift confidence: low
    private static void _bb0fb200e10858d3099ae0d2ff1754b9() {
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
            int v108;
            long v111;
            int v112;
            long v119;
            long v126;
            long v127;
            long v129;
            int v133;
            int v136;
            long v137;
            long v140;
            long v141;
            long v143;
            int v158;
            int v163;
            long v171;
            long v178;
            long v183;
            long v184;
            long v186;
            long v191;
            long v192;
            long v194;
            long v198;
            long v201;
            int v202;
            int v203;
            long v209;
            int v211;
            long v222;
            long v227;
            long v229;
            long v230;
            long v232;
            long v246;
            long v247;
            long v249;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            int v284;
            int v286;
            long v288;
            int v289;
            long v291;
            int v292;
            long v294;
            int v295;
            long v297;
            int v298;
            int v300;
            int v304;
            long v305;
            int v306;
            long v307;
            int v308;
            long v309;
            int v310;
            long v311;
            int v312;
            long v313;
            int v314;
            long v315;
            int v316;
            long v317;
            int v318;
            long v319;
            int v320;
            long v330;
            int v337;
            long v338;
            long v340;
            long v342;
            long v343;
            long v345;
            long v348;
            long v350;
            long v352;
            long v354;
            long v356;
            long v358;
            long v360;
            long v362;
            int v369;
            int v372;
            long v381;
            long v387;
            long v389;
            long v396;
            long v405;
            long v412;
            long v414;
            long v420;
            long v422;
            long v426;
            long v430;
            long v434;
            long v440;
            long v442;
            long v449;
            long v458;
            long v465;
            long v467;
            long v473;
            long v475;
            long v479;
            long v483;
            long v487;
            long v497;
            long v498;
            long v499;
            long v500;
            long v503;
            long v504;
            long v505;
            long v506;
            long v507;
            long v508;
            long v509;
            long v523;
            long v524;
            int v525;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            int v598;
            int v601;
            Object[] v602 = new Object[2];
            Object[] v604 = new Object[2];
            Object[] v606 = new Object[2];
            Object[] v608 = new Object[4];
            Object[] v610 = new Object[4];
            Object[] v611 = new Object[8];
            Object[] v613 = new Object[6];
            Object[] v614 = new Object[123];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v497 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v497 == 0) {
            // goto LABEL_479;
        }
        v497 = v497.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Zz == 0) {
            // goto LABEL_4;
        }
        v497 = odd.Zz(v497);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hS.class == 0) {
            // goto LABEL_4;
        }
        if (hS.ab == 0) {
            // goto LABEL_4;
        }
        hS.ab = v497;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = hS.ab ^ 0x798B43452F7A;
        v497 = (int)(((hS.ab ^ 0x798B43452F7A) >> 32) >>> 32);
        v497 = 152;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v497 = new Object[(int)v497];
        if (v497 == 0) {
            // goto LABEL_4;
        }
        if (hS.qb == 0) {
            // goto LABEL_4;
        }
        hS.qb = v497;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v497 = 152;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v497 = new String[(int)v497];
        if (v497 == 0) {
            // goto LABEL_4;
        }
        if (hS.rb == 0) {
            // goto LABEL_4;
        }
        hS.rb = v497;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hS.x == 0) {
            // goto LABEL_4;
        }
        hS.x();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v497 = 59;
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v499.m256i_i64[0] = v25;
        v499.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v499.m256i_i64[0] == 0) {
            // goto LABEL_479;
        }
        super.<init>(v499.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hS.class == 0) {
            // goto LABEL_4;
        }
        if (hS.hb == 0) {
            // goto LABEL_4;
        }
        hS.hb = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v499.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(42879, v508))) == 0) {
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
            v95[1] = "M";
            v95[2] = v93;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v508 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v508 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v101 = NewGlobalRef(v508);
            v508 = sub_46EF4360ED20(a1, 42879, v101);
        }
        v31 = new Object[3];
        v35 = Integer.valueOf();
        v31[0] = v35;
        v40 = Long.valueOf();
        v31[1] = v40;
        v41 = Long.valueOf();
        v31[2] = v41;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42880, v535))) != 0) {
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
            v535 = v102.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v535);
            v45 = sub_46EF4360ED20(a1, 42880, v104);
        }
        v497 = Cipher.getInstance(v45);
        v498 = (int)(((int)(v497 >>> 32)) >>> 32);
        v498 = 2;
        if (((int)(NativeSupport.raw(42881, v534))) != 0) {
        } else {
            __rdtsc();
            v105 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v534 = v105.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v107 = NewGlobalRef(v534);
            v50 = sub_46EF4360ED20(a1, 42881, v107);
        }
        v499.m256i_i64[0] = v50;
        v499.m256i_i64[0] = SecretKeyFactory.getInstance(v499);
        v499.m256i_i32[2] = 8;
        v54 = new byte[8];
        v499.m256i_i64[1] = v54;
        if (v54 != 0) {
            v499.m256i_i64[2] = v54;
            v499.m256i_i32[6] = 0;
            v507 = HIBYTE(hS.ab);
            v506 = SHIBYTE(hS.ab);
            v500 = (int)(SHIBYTE(hS.ab));
            if ((v499.m256i_i32[6] >= v54.length) || (v499.m256i_i32[6] < 0)) {
                // label LABEL_379:
                // goto LABEL_480;
            }
            NativeSupport.setByteArrayRegion(v54, v499.m256i_u32[6], 1, v500);
            while (1) {
                v499.m256i_i64[2] = v499.m256i_i64[1];
                v499.m256i_i32[6] = 1;
                v111 = ((long)(v14 << 8)) >> 56;
                v500 = (int)(((int)(v111 >>> 32)) >>> 32);
                v500 = (byte)v111;
                if (v499.m256i_i64[1] == 0) {
                    break;
                }
                v112 = v499.m256i_i64[1].length;
                if ((v499.m256i_i32[6] >= v112) || (v499.m256i_i32[6] < 0)) {
                    // goto LABEL_379;
                }
                NativeSupport.setByteArrayRegion(v499.m256i_i64[1], v499.m256i_u32[6], 1, v500);
                if (0 < 0xFF) {
                    v108 = 0 + 1;
                } else {
                    v601 = *v499.m256i_i8;
                    *v499.m256i_i8 = v601;
                }
                v499.m256i_i32[4] = ++v59;
                v499.m256i_i32[6] = 8;
                v58 = 8 + 8;
                if (8 == 56) {
                    v499.m256i_i64[2] = new DESKeySpec();
                    if (v499.m256i_i64[2] != 0) {
                        *(v499.m256i_u64[2]) = *(v499.m256i_u64[1]);
                        v499.m256i_i64[1] = v499.m256i_i64[3];
                        v499.m256i_i64[2] = v499.m256i_i64[3];
                        v499.m256i_i64[3] = v499.m256i_i64[2];
                        if (v499.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v499.m256i_u64[3]);
                        if (v499.m256i_i64[0] == 0) {
                            break;
                        }
                        v499.m256i_i64[0] = v499.m256i_i64[0].generateSecret(v499.m256i_u64[1]);
                        v119 = new IvParameterSpec();
                        v499.m256i_i64[1] = v119;
                        if (v119 != 0) {
                            v499.m256i_i64[2] = v119;
                            v499.m256i_i32[6] = 8;
                            v499.m256i_i64[3] = new byte[8];
                            if (v499.m256i_i64[3] != 0) {
                                if (v499.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v499.m256i_u64[3]);
                                if (v497 == 0) {
                                    break;
                                }
                                v497.init(v498);
                                v497 = 2;
                                v497 = new String[(int)v497];
                                if (v497 != 0) {
                                    v497 = 0;
                                    if (((int)(NativeSupport.raw(42882, v533))) != 0) {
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
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v533 = v127.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v129 = NewGlobalRef(v533);
                                        v126 = sub_46EF4360ED20(a1, 42882, v129);
                                    }
                                    v497 = sub_46EF4360F510(a1, v126);
                                    v523 = v497;
                                    while (1) {
                                        v505 = 0;
                                        v509 = 0;
                                        v136 = (-1) + 1;
                                        v498 = (-1) + 1;
                                        v137 = (int)(((int)(v498 >>> 32)) >>> 32);
                                        v499.m256i_i32[2] = 16;
                                        v524 = 16;
                                        v137 = (16 + (-1)) + 1;
                                        v499.m256i_i64[0] = v137;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v126 == 0) {
                                            // goto LABEL_479;
                                        }
                                        v497 = v126.substring(v498);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v498 = -1;
                                        if (((int)(NativeSupport.raw(42883, v532))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v141 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v532 = v141.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v143 = NewGlobalRef(v532);
                                            v140 = sub_46EF4360ED20(a1, 42883, v143);
                                        }
                                        v499.m256i_i64[0] = v140;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v497 == 0) {
                                            // goto LABEL_479;
                                        }
                                        v498 = v497.getBytes(v499);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v499.m256i_i64[0] = v498;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v497 == 0) {
                                            // goto LABEL_479;
                                        }
                                        v498 = v497.doFinal(v499);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (hS.class == 0) {
                                            break;
                                        }
                                        if (hS.a == 0) {
                                            break;
                                        }
                                        v498 = hS.a(v498);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v498 == 0) {
                                            // goto LABEL_479;
                                        }
                                        v498 = v498.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)v505) < 0xFF) {
                                            v158 = v505 + 1;
        }
                                        v504 = 0;
                                        v499.m256i_i32[0] = v509;
                                        v499.m256i_i64[0] = v498;
                                        if (v497 == 0) {
                                            // goto LABEL_479;
                                        }
                                        v497[(int)v509] = v498;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v497 = v524 + v136;
                                        v498 = __PAIR64__((int)(v497 >>> 32), v523);
                                        if ((((int)v524) + v136) >= ((int)v523)) {
                                            if (hS.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (hS.fb == 0) {
                                                // goto LABEL_4;
                                            }
                                            hS.fb = v497;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (ConcurrentHashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v171 = new ConcurrentHashMap();
                                            if (v171 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v171 == 0) {
                                                // goto LABEL_479;
                                            }
                                            super.<init>();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (hS.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (hS.gb == 0) {
                                                // goto LABEL_4;
                                            }
                                            hS.gb = v171;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (HashMap.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v178 = new HashMap();
                                            if (v178 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v499.m256i_i32[0] = 13;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v178 == 0) {
                                                // goto LABEL_479;
                                            }
                                            super.<init>(v499);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (hS.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (hS.mb == 0) {
                                                // goto LABEL_4;
                                            }
                                            hS.mb = v178;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(42884, v531))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v184 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v531 = v184.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v186 = NewGlobalRef(v531);
                                                v183 = sub_46EF4360ED20(a1, 42884, v186);
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v497 = Cipher.getInstance(v183);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v498 = (int)(((int)(v497 >>> 32)) >>> 32);
                                            v498 = 2;
                                            if (((int)(NativeSupport.raw(42885, v530))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v192 = NativeSupport.newString(&4522052);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v530 = v192.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v194 = NewGlobalRef(v530);
                                                v191 = sub_46EF4360ED20(a1, 42885, v194);
                                            }
                                            v499.m256i_i64[0] = v191;
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.getInstance == 0) {
                                                // goto LABEL_4;
                                            }
                                            v499.m256i_i64[0] = SecretKeyFactory.getInstance(v499);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v499.m256i_i32[2] = 8;
                                            v198 = new byte[8];
                                            v499.m256i_i64[1] = v198;
                                            if (v198 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v499.m256i_i64[2] = v198;
                                            v499.m256i_i32[6] = 0;
                                            v500 = __PAIR64__((int)(v507 >>> 32), v506);
                                            if ((v499.m256i_i32[6] >= v198.length) || (v499.m256i_i32[6] < 0)) {
                                                // goto LABEL_379;
                                            }
                                            NativeSupport.setByteArrayRegion(v198, v499.m256i_u32[6], 1, v500);
                                            while (1) {
                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                v505 = 1;
                                                v499.m256i_i32[6] = 1;
                                                v209 = ((long)(v14 << 8)) >> 56;
                                                v500 = (int)(((int)(v209 >>> 32)) >>> 32);
                                                v500 = (byte)v209;
                                                if (v499.m256i_i64[1] == 0) {
                                                    // goto LABEL_479;
                                                }
                                                v211 = v499.m256i_i64[1].length;
                                                if ((v499.m256i_i32[6] >= v211) || (v499.m256i_i32[6] < 0)) {
                                                    // goto LABEL_379;
                                                }
                                                NativeSupport.setByteArrayRegion(v499.m256i_i64[1], v499.m256i_u32[6], 1, v500);
                                                if (v504 >= 0xFF) {
                                                    v598 = *v499.m256i_i8;
                                                    *v499.m256i_i8 = v598;
                                                } else {
                                                    ++v203;
                                                }
                                                v202 = v505 + 1;
                                                v499.m256i_i32[4] = v505 + 1;
                                                v499.m256i_i32[6] = 8;
                                                v201 = 8 + 8;
                                                v509 = 0;
                                                if (v201 == 64) {
                                                    if (DESKeySpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v499.m256i_i64[2] = new DESKeySpec();
                                                    if (v499.m256i_i64[2] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    *(v499.m256i_u64[2]) = *(v499.m256i_u64[1]);
                                                    v499.m256i_i64[1] = v499.m256i_i64[3];
                                                    v499.m256i_i64[2] = v499.m256i_i64[3];
                                                    v499.m256i_i64[3] = v499.m256i_i64[2];
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v499.m256i_i64[2] == 0) {
                                                        // goto LABEL_479;
                                                    }
                                                    super.<init>(v499.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (SecretKeyFactory.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.generateSecret == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v499.m256i_i64[0] == 0) {
                                                        // goto LABEL_479;
                                                    }
                                                    v499.m256i_i64[0] = v499.m256i_i64[0].generateSecret(v499.m256i_u64[1]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v222 = new IvParameterSpec();
                                                    v499.m256i_i64[1] = v222;
                                                    if (v222 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v499.m256i_i64[2] = v222;
                                                    v499.m256i_i32[6] = 8;
                                                    v499.m256i_i64[3] = new byte[8];
                                                    if (v499.m256i_i64[3] == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (IvParameterSpec.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self. >= init>) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v499.m256i_i64[2] == 0) {
                                                        // goto LABEL_479;
                                                    }
                                                    super.<init>(v499.m256i_u64[3]);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (Cipher.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.init == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v497 == 0) {
                                                        // goto LABEL_479;
                                                    }
                                                    v497.init(v498);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v497 = 59;
                                                    v227 = new long[59];
                                                    if (v227 == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v497 = 0;
                                                    if (((int)(NativeSupport.raw(42886, v529))) != 0) {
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
                                                        v230 = NativeSupport.newString(stack);
                                                        if (String.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v529 = v230.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v232 = NewGlobalRef(v529);
                                                        v229 = sub_46EF4360ED20(a1, 42886, v232);
                                                    }
                                                    v497 = sub_46EF4360F510(a1, v229);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v498 = 0;
                                                    v499.m256i_i32[0] = 8;
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    // label LABEL_253:
                                                    v503 = v497;
                                                    v504 = 8;
                                                    if (self.substring == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v229 == 0) {
                                                        // goto LABEL_479;
                                                    }
                                                    v497 = v229.substring(v498);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (((int)(NativeSupport.raw(42887, v528))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v247 = NativeSupport.newString(stack);
                                                        if (self.intern == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v528 = v247.intern();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v249 = NewGlobalRef(v528);
                                                        v246 = sub_46EF4360ED20(a1, 42887, v249);
                                                    }
                                                    if (self.getBytes == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (v497 != 0) {
                                                        v497 = v497.getBytes(v246);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v498 = 0;
                                                        v499.m256i_i64[0] = v497;
                                                        v499.m256i_i32[2] = 0;
                                                        if (v497 != 0) {
                                                            if ((v499.m256i_i32[2] < v497.length) && (v499.m256i_i32[2] >= 0)) {
                                                                v253 = GetPrimitiveArrayCritical(v497, 0);
                                                                v499.m256i_i32[0] = *(v253 + v499.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v497, v253, 2);
                                                                v499.m256i_i64[0] = ((long)v499.m256i_u32[0]) << 56;
                                                                v499.m256i_i64[1] = v497;
                                                                v499.m256i_i32[4] = 1;
                                                                if ((v499.m256i_i32[4] < v497.length) && (v499.m256i_i32[4] >= 0)) {
                                                                    v255 = GetPrimitiveArrayCritical(v497, 0);
                                                                    v499.m256i_i32[2] = *(v255 + v499.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v497, v255, 2);
                                                                    v499.m256i_i64[2] = 2;
                                                                    v499.m256i_i64[0] = ((long)v499.m256i_u8[8]) << 48;
                                                                    v499.m256i_i64[1] = v497;
                                                                    if ((v499.m256i_i32[4] < v497.length) && (v499.m256i_i32[4] >= 0)) {
                                                                        v257 = GetPrimitiveArrayCritical(v497, 0);
                                                                        v499.m256i_i32[2] = *(v257 + v499.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v497, v257, 2);
                                                                        v499.m256i_i64[2] = 3;
                                                                        v499.m256i_i64[0] = ((long)v499.m256i_u8[8]) << 40;
                                                                        v499.m256i_i64[1] = v497;
                                                                        if ((v499.m256i_i32[4] < v497.length) && (v499.m256i_i32[4] >= 0)) {
                                                                            v259 = GetPrimitiveArrayCritical(v497, 0);
                                                                            v499.m256i_i32[2] = *(v259 + v499.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v497, v259, 2);
                                                                            v499.m256i_i64[2] = 4;
                                                                            v499.m256i_i64[0] = ((long)v499.m256i_u8[8]) << 32;
                                                                            v499.m256i_i64[1] = v497;
                                                                            if ((v499.m256i_i32[4] < v497.length) && (v499.m256i_i32[4] >= 0)) {
                                                                                v261 = GetPrimitiveArrayCritical(v497, 0);
                                                                                v499.m256i_i32[2] = *(v261 + v499.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v497, v261, 2);
                                                                                v499.m256i_i64[2] = 5;
                                                                                v499.m256i_i64[0] = (int)(v499.m256i_i32[2] << 24);
                                                                                v499.m256i_i64[1] = v497;
                                                                                if ((v499.m256i_i32[4] < v497.length) && (v499.m256i_i32[4] >= 0)) {
                                                                                    v263 = GetPrimitiveArrayCritical(v497, 0);
                                                                                    v499.m256i_i32[2] = *(v263 + v499.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v497, v263, 2);
                                                                                    v499.m256i_i64[2] = 6;
                                                                                    v499.m256i_i64[0] = v499.m256i_u8[8] << 16;
                                                                                    v499.m256i_i64[1] = v497;
                                                                                    if ((v499.m256i_i32[4] < v497.length) && (v499.m256i_i32[4] >= 0)) {
                                                                                        v265 = GetPrimitiveArrayCritical(v497, 0);
                                                                                        v499.m256i_i32[2] = *(v265 + v499.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v497, v265, 2);
                                                                                        v499.m256i_i64[2] = 7;
                                                                                        v499.m256i_i64[0] = (int)(v499.m256i_i16[4] << 8);
                                                                                        v499.m256i_i64[1] = v497;
                                                                                        if ((v499.m256i_i32[4] < v497.length) && (v499.m256i_i32[4] >= 0)) {
                                                                                            v267 = GetPrimitiveArrayCritical(v497, 0);
                                                                                            v499.m256i_i32[2] = *(v267 + v499.m256i_i32[4]);
                                                                                            ReleasePrimitiveArrayCritical(v497, v267, 2);
                                                                                            v499.m256i_i64[0] = v499.m256i_u8[8];
                                                                                            v499.m256i_i64[1] = 0xFFFFFFFF;
                                                                                            *(v499.m256i_u64[1]) = *v499.m256i_i8;
                                                                                            v499.m256i_i64[0] = v499.m256i_i64[2];
                                                                                            v499.m256i_i32[2] = 8;
                                                                                            v269 = new byte[8];
                                                                                            v499.m256i_i64[1] = v269;
                                                                                            if (v269 == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v525 = 0 + 1;
                                                                                            while (1) {
                                                                                                v507 = v504;
                                                                                                v503 = v503;
                                                                                                v499.m256i_i64[2] = v269;
                                                                                                v499.m256i_i32[6] = 0;
                                                                                                v500 = (int)(SHIBYTE(v499.m256i_i64[1]));
                                                                                                if (v499.m256i_i32[6] >= v269.length) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v269, v499.m256i_u32[6], 1, v500);
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v499.m256i_i32[6] = 1;
                                                                                                v500 = (int)(SBYTE6(v499.m256i_i64[1]));
                                                                                                v284 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v284) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v499.m256i_i64[1], v499.m256i_u32[6], 1, v500);
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v499.m256i_i32[6] = 2;
                                                                                                v500 = (int)(SBYTE5(v499.m256i_i64[1]));
                                                                                                v286 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v286) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v499.m256i_i64[1], v499.m256i_u32[6], 1, v500);
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v499.m256i_i32[6] = 3;
                                                                                                v288 = (int)(v499.m256i_i64[1] >>> 32);
                                                                                                v288 = SBYTE4(v499.m256i_i64[1]);
                                                                                                v289 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v289) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v499.m256i_i64[1], v499.m256i_u32[6], 1, v288);
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v499.m256i_i32[6] = 4;
                                                                                                v291 = v499.m256i_i64[1] >> 24;
                                                                                                v291 = SBYTE3(v499.m256i_i64[1]);
                                                                                                v292 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v292) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v499.m256i_i64[1], v499.m256i_u32[6], 1, v291);
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v499.m256i_i32[6] = 5;
                                                                                                v294 = v499.m256i_i64[1] >> 16;
                                                                                                v294 = SBYTE2(v499.m256i_i64[1]);
                                                                                                v295 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v295) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v499.m256i_i64[1], v499.m256i_u32[6], 1, v294);
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v499.m256i_i32[6] = 6;
                                                                                                v297 = v499.m256i_i64[1] >> 8;
                                                                                                v297 = SBYTE1(v499.m256i_i64[1]);
                                                                                                v298 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v298) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v499.m256i_i64[1], v499.m256i_u32[6], 1, v297);
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v499.m256i_i32[6] = 7;
                                                                                                v500 = (int)(((int)(v499.m256i_i64[1] >>> 32)) >>> 32);
                                                                                                v500 = (byte)v499.m256i_i64[1];
                                                                                                v300 = v499.m256i_i64[1].length;
                                                                                                if ((v499.m256i_i32[6] >= v300) || (v499.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v499.m256i_i64[1], v499.m256i_u32[6], 1, v500);
                                                                                                v499.m256i_i64[1] = v497;
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                if (Cipher.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.doFinal == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v499.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_479;
                                                                                                }
                                                                                                v499.m256i_i64[1] = v499.m256i_i64[1].doFinal(v499.m256i_u64[2]);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v499.m256i_i32[4] = 0;
                                                                                                if (v499.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_479;
                                                                                                }
                                                                                                v304 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[4] >= v304) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[4] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v305 = GetPrimitiveArrayCritical(v499.m256i_i64[1], 0);
                                                                                                v499.m256i_i32[2] = *(v305 + v499.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v499.m256i_i64[1], v305, 2);
                                                                                                v499.m256i_i64[1] = ((long)v499.m256i_u32[2]) << 56;
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v499.m256i_i32[6] = 1;
                                                                                                v306 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v306) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v307 = GetPrimitiveArrayCritical(v499.m256i_i64[1], 0);
                                                                                                v499.m256i_i32[4] = *(v307 + v499.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v499.m256i_i64[1], v307, 2);
                                                                                                v499.m256i_i64[3] = 2;
                                                                                                v499.m256i_i64[1] = ((long)v499.m256i_u8[16]) << 48;
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v308 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v308) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v309 = GetPrimitiveArrayCritical(v499.m256i_i64[1], 0);
                                                                                                v499.m256i_i32[4] = *(v309 + v499.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v499.m256i_i64[1], v309, 2);
                                                                                                v499.m256i_i64[3] = 3;
                                                                                                v499.m256i_i64[1] = ((long)v499.m256i_u8[16]) << 40;
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v310 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v310) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v311 = GetPrimitiveArrayCritical(v499.m256i_i64[1], 0);
                                                                                                v499.m256i_i32[4] = *(v311 + v499.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v499.m256i_i64[1], v311, 2);
                                                                                                v499.m256i_i64[3] = 4;
                                                                                                v499.m256i_i64[1] = ((long)v499.m256i_u8[16]) << 32;
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v312 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v312) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v313 = GetPrimitiveArrayCritical(v499.m256i_i64[1], 0);
                                                                                                v499.m256i_i32[4] = *(v313 + v499.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v499.m256i_i64[1], v313, 2);
                                                                                                v499.m256i_i64[3] = 5;
                                                                                                v499.m256i_i64[1] = (int)(v499.m256i_i32[4] << 24);
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v314 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v314) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v315 = GetPrimitiveArrayCritical(v499.m256i_i64[1], 0);
                                                                                                v499.m256i_i32[4] = *(v315 + v499.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v499.m256i_i64[1], v315, 2);
                                                                                                v499.m256i_i64[3] = 6;
                                                                                                v499.m256i_i64[1] = v499.m256i_u8[16] << 16;
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v316 = v499.m256i_i64[1].length;
                                                                                                if (v499.m256i_i32[6] >= v316) {
                                                                                                    break;
                                                                                                }
                                                                                                if (v499.m256i_i32[6] < 0) {
                                                                                                    break;
                                                                                                }
                                                                                                v317 = GetPrimitiveArrayCritical(v499.m256i_i64[1], 0);
                                                                                                v499.m256i_i32[4] = *(v317 + v499.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v499.m256i_i64[1], v317, 2);
                                                                                                v499.m256i_i64[3] = 7;
                                                                                                v499.m256i_i64[1] = (int)(v499.m256i_i16[8] << 8);
                                                                                                v499.m256i_i64[2] = v499.m256i_i64[1];
                                                                                                v318 = v499.m256i_i64[1].length;
                                                                                                if ((v499.m256i_i32[6] >= v318) || (v499.m256i_i32[6] < 0)) {
                                                                                                    break;
                                                                                                }
                                                                                                v319 = GetPrimitiveArrayCritical(v499.m256i_i64[1], 0);
                                                                                                v499.m256i_i32[4] = *(v319 + v499.m256i_i32[6]);
                                                                                                ReleasePrimitiveArrayCritical(v499.m256i_i64[1], v319, 2);
                                                                                                v499.m256i_i64[3] = 255;
                                                                                                v499.m256i_i64[1] = v499.m256i_u8[16];
                                                                                                *(v499.m256i_u64[1]) = *v499.m256i_i8;
                                                                                                v499.m256i_i64[0] = v499.m256i_i64[2];
                                                                                                if (v509 >= 0xFF) {
                                                                                                } else {
                                                                                                    v320 = v509 + 1;
                                                                                                }
                                                                                                v524 = v320;
                                                                                                if (v499.m256i_i32[2] != 0) {
                                                                                                    if (v227 == 0) {
                                                                                                        // goto LABEL_479;
                                                                                                    }
                                                                                                    if ((((int)v498) >= v227.length) || (((int)v498) < 0)) {
                                                                                                        // goto LABEL_379;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v227, (int)v498, 1, v499.m256i_i64[0]);
                                                                                                    v497 = v507;
                                                                                                    v498 = v503;
                                                                                                    if (((int)v507) < ((int)v503)) {
                                                                                                        if (((int)v524) == 255) {
                                                                                                        } else {
                                                                                                            v369 = v524 + 1;
                                                                                                        }
                                                                                                        v498 = v507;
                                                                                                        v372 = v507 + 8;
                                                                                                        v499.m256i_i32[0] = v507 + 8;
                                                                                                        // goto LABEL_253;
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)(NativeSupport.raw(42888, v527))) != 0) {
                                                                                                    } else {
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        __rdtsc();
                                                                                                        v338 = NativeSupport.newString(stack);
                                                                                                        if (String.class == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        if (self.intern == 0) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v527 = v338.intern();
                                                                                                        if (NativeSupport.hasException()) {
                                                                                                            // goto LABEL_4;
                                                                                                        }
                                                                                                        v340 = NewGlobalRef(v527);
                                                                                                        v330 = sub_46EF4360ED20(a1, 42888, v340);
                                                                                                    }
                                                                                                    v497 = sub_46EF4360F510(a1, v330);
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                } else {
                                                                                                    if (v497 == 0) {
                                                                                                        // goto LABEL_479;
                                                                                                    }
                                                                                                    if ((((int)v330) >= v497.length) || (((int)v330) < 0)) {
                                                                                                        // goto LABEL_379;
                                                                                                    }
                                                                                                    SetLongArrayRegion(v227, (int)v330, 1, v499.m256i_i64[0]);
                                                                                                    v497 = v507;
                                                                                                    v498 = v503;
                                                                                                    if (((int)v507) >= ((int)v503)) {
                                                                                                        hS.kb = v227;
                                                                                                        v381 = new ConcurrentHashMap();
                                                                                                        if (v381 != 0) {
                                                                                                            if (v381 == 0) {
                                                                                                                // goto LABEL_479;
                                                                                                            }
                                                                                                            super.<init>();
                                                                                                            hS.lb = v381;
                                                                                                            v497 = 10651;
                                                                                                            v499.m256i_i64[0] = 0x1CC6A76A64E29E7;
                                                                                                            v498 = hS.ab ^ 0x1CC13FDE50B069D;
                                                                                                            if (((int)(NativeSupport.raw(42890, v508))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v387 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v389 = new Class[3];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v389[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v389[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v389[2] = MethodType.class;
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v396 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (self.findStatic == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v387.findStatic();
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
                                                                                                                v405 = new Class[2];
                                                                                                                v405[0] = Integer.TYPE;
                                                                                                                if (Long.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Long.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v405[1] = Long.TYPE;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v412 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v414 = new Object[3];
                                                                                                                v414[0] = v387;
                                                                                                                v414[1] = "l";
                                                                                                                v414[2] = v412;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v508 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v508 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v420 = NewGlobalRef(v508);
                                                                                                                v508 = sub_46EF4360ED20(a1, 42890, v420);
                                                                                                            }
                                                                                                            v422 = new Object[2];
                                                                                                            v426 = Integer.valueOf();
                                                                                                            v422[0] = v426;
                                                                                                            v430 = Long.valueOf();
                                                                                                            v422[1] = v430;
                                                                                                            v434 = InternalUtil.invokeSpread();
                                                                                                            v497 = v434.intValue();
                                                                                                            hS.V = (int)v497;
                                                                                                            v497 = 17033;
                                                                                                            v499.m256i_i64[0] = 0x1BDEBC12C24242F2;
                                                                                                            v498 = hS.ab ^ 0x1BDEC59981076D88;
                                                                                                            if (((int)(NativeSupport.raw(42891, v508))) == 0) {
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (lookup == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v440 = Object.lookup();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                // goto LABEL_4;
                                                                                                                if (Class.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v442 = new Class[3];
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v442[0] = MethodHandles.Lookup.class;
                                                                                                                if (String.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v442[1] = String.class;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v442[2] = MethodType.class;
                                                                                                                if (MethodType.methodType == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v449 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (self.findStatic == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v440.findStatic();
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
                                                                                                                v458 = new Class[2];
                                                                                                                v458[0] = Integer.TYPE;
                                                                                                                if (Long.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Long.TYPE == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v458[1] = Long.TYPE;
                                                                                                                if (MethodType.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v465 = MethodType.methodType();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (Object.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v467 = new Object[3];
                                                                                                                v467[0] = v440;
                                                                                                                v467[1] = "l";
                                                                                                                v467[2] = v465;
                                                                                                                if (InternalUtil.class == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v508 = InternalUtil.invokeMethodHandle();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v508 = InternalUtil.spreadOf();
                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                    // goto LABEL_4;
                                                                                                                }
                                                                                                                v473 = NewGlobalRef(v508);
                                                                                                                v508 = sub_46EF4360ED20(a1, 42891, v473);
                                                                                                            }
                                                                                                            v475 = new Object[2];
                                                                                                            v479 = Integer.valueOf();
                                                                                                            v475[0] = v479;
                                                                                                            v483 = Long.valueOf();
                                                                                                            v475[1] = v483;
                                                                                                            v487 = InternalUtil.invokeSpread();
                                                                                                            v497 = v487.intValue();
                                                                                                            hS.c = (int)v497;
                                                                                                        }
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (((int)v524) == 255) {
                                                                                                    } else {
                                                                                                        v337 = v524 + 1;
                                                                                                    }
                                                                                                }
                                                                                                v509 = v337;
                                                                                                v503 = v503;
                                                                                                v498 = v507;
                                                                                                v523 = v507 + 8;
                                                                                                v499.m256i_i32[0] = v507 + 8;
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.substring == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v229 == 0) {
                                                                                                    // goto LABEL_479;
                                                                                                }
                                                                                                v497 = v229.substring(v498);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(42889, v526))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v343 = NativeSupport.newString(stack);
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v526 = v343.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v345 = NewGlobalRef(v526);
                                                                                                    v342 = sub_46EF4360ED20(a1, 42889, v345);
                                                                                                }
                                                                                                if (self.getBytes == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v497 == 0) {
                                                                                                    // goto LABEL_479;
                                                                                                }
                                                                                                v497 = v497.getBytes(v342);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v498 = v525;
                                                                                                v499.m256i_i64[0] = v497;
                                                                                                v499.m256i_i32[2] = 0;
                                                                                                if (v497 == 0) {
                                                                                                    // goto LABEL_479;
                                                                                                }
                                                                                                if (v499.m256i_i32[2] >= v497.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v499.m256i_i32[2] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v348 = GetPrimitiveArrayCritical(v497, 0);
                                                                                                v499.m256i_i32[0] = *(v348 + v499.m256i_i32[2]);
                                                                                                ReleasePrimitiveArrayCritical(v497, v348, 2);
                                                                                                v499.m256i_i64[0] = ((long)v499.m256i_u32[0]) << 56;
                                                                                                v499.m256i_i64[1] = v497;
                                                                                                v499.m256i_i32[4] = 1;
                                                                                                if (v499.m256i_i32[4] >= v497.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v499.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v350 = GetPrimitiveArrayCritical(v497, 0);
                                                                                                v499.m256i_i32[2] = *(v350 + v499.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v497, v350, 2);
                                                                                                v499.m256i_i64[2] = 2;
                                                                                                v499.m256i_i64[0] = ((long)v499.m256i_u8[8]) << 48;
                                                                                                v499.m256i_i64[1] = v497;
                                                                                                if (v499.m256i_i32[4] >= v497.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v499.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v352 = GetPrimitiveArrayCritical(v497, 0);
                                                                                                v499.m256i_i32[2] = *(v352 + v499.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v497, v352, 2);
                                                                                                v499.m256i_i64[2] = 3;
                                                                                                v499.m256i_i64[0] = ((long)v499.m256i_u8[8]) << 40;
                                                                                                v499.m256i_i64[1] = v497;
                                                                                                if (v499.m256i_i32[4] >= v497.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v499.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v354 = GetPrimitiveArrayCritical(v497, 0);
                                                                                                v499.m256i_i32[2] = *(v354 + v499.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v497, v354, 2);
                                                                                                v499.m256i_i64[2] = 4;
                                                                                                v499.m256i_i64[0] = ((long)v499.m256i_u8[8]) << 32;
                                                                                                v499.m256i_i64[1] = v497;
                                                                                                if (v499.m256i_i32[4] >= v497.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v499.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v356 = GetPrimitiveArrayCritical(v497, 0);
                                                                                                v499.m256i_i32[2] = *(v356 + v499.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v497, v356, 2);
                                                                                                v499.m256i_i64[2] = 5;
                                                                                                v499.m256i_i64[0] = (int)(v499.m256i_i32[2] << 24);
                                                                                                v499.m256i_i64[1] = v497;
                                                                                                if (v499.m256i_i32[4] >= v497.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v499.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v358 = GetPrimitiveArrayCritical(v497, 0);
                                                                                                v499.m256i_i32[2] = *(v358 + v499.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v497, v358, 2);
                                                                                                v499.m256i_i64[2] = 6;
                                                                                                v499.m256i_i64[0] = v499.m256i_u8[8] << 16;
                                                                                                v499.m256i_i64[1] = v497;
                                                                                                if (v499.m256i_i32[4] >= v497.length) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                if (v499.m256i_i32[4] < 0) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v360 = GetPrimitiveArrayCritical(v497, 0);
                                                                                                v499.m256i_i32[2] = *(v360 + v499.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v497, v360, 2);
                                                                                                v499.m256i_i64[2] = 7;
                                                                                                v499.m256i_i64[0] = (int)(v499.m256i_i16[4] << 8);
                                                                                                v499.m256i_i64[1] = v497;
                                                                                                if ((v499.m256i_i32[4] >= v497.length) || (v499.m256i_i32[4] < 0)) {
                                                                                                    // goto LABEL_379;
                                                                                                }
                                                                                                v362 = GetPrimitiveArrayCritical(v497, 0);
                                                                                                v499.m256i_i32[2] = *(v362 + v499.m256i_i32[4]);
                                                                                                ReleasePrimitiveArrayCritical(v497, v362, 2);
                                                                                                *v499.m256i_i8 = v499.m256i_u8[8] | ((int)v499.m256i_u64[0]);
                                                                                                *(v499.m256i_u64[1]) = *v499.m256i_i8;
                                                                                                v499.m256i_i64[0] = v499.m256i_i64[2];
                                                                                                v499.m256i_i32[2] = 8;
                                                                                                v499.m256i_i64[1] = new byte[8];
                                                                                                ++v525;
                                                                                                if (v499.m256i_i64[1] == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            // goto LABEL_379;
                                                        }
                                                    }
                                                    // goto LABEL_479;
                                                }
                                            }
                                        }
                                        v498 = v524 + v136;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v126 == 0) {
                                            // goto LABEL_479;
                                        }
                                        v497 = v126.charAt(v498);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (((int)v498) == 255) {
                                        } else {
                                            v163 = v498 + 1;
                                        }
                                        v133 = v509 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_479:
            // label LABEL_480:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
