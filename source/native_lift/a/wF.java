package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/wF
public class wF implements oE {

    private static int d; // I
    private static double W; // D
    private static double G; // D
    private static double w; // D
    private static DC H; // La/DC;
    private DJ t; // La/DJ;
    private wH I; // La/wH;
    private pc j; // La/pc;
    private boolean M; // Z
    private Object U; // Ljava/lang/Object;
    private kQ a; // La/kQ;
    private bx g; // La/bx;
    private Object D; // Ljava/lang/Object;
    private int A; // I
    private boolean Y; // Z
    private Predicate o; // Ljava/util/function/Predicate;
    private zD P; // La/zD;
    private List h; // Ljava/util/List;
    private List p; // Ljava/util/List;
    private List r; // Ljava/util/List;
    private static long b; // J
    private static long[] c; // [J
    private static ConcurrentMap e; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static Object[] i; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public wF() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41f844c0  ((La/Y5;)V)
    // lift confidence: low
    public void F(Y5 arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x1, CallStaticVoidMethodA x2, CallVoidMethodA x1, ExceptionCheck x920, ExceptionClear x2464, ExceptionOccurred x2482, GetArrayLength x35, GetIntField x1, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x254, IsInstanceOf x2682, IsSameObject x3, NewGlobalRef x91, NewIntArray x2, NewObjectArray x363, NewStringUTF x182, PopLocalFrame x1, Se
        return;
    }

    // native EA: 0x46ef420033c0  ((La/YC;)V)
    // lift confidence: low
    public void Q(YC arg0) {
            long v10;
            long v11;
            long v13;
            long v17;
            long v22;
            long v23;
            long v28;
            long v34;
            long v35;
            long v40;
            long v41;
            long v46;
            long v48;
            long v51;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v97;
            long v101;
            long v102;
            long v106;
            long v108;
            long v115;
            long v120;
            long v123;
            long v131;
            long v133;
            long v139;
            long v146;
            long v148;

        if (self == 0) {
            v10 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_76;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
        }
        if (wF.class == 0) {
            // goto LABEL_39;
        }
        v10 = env;
        if (self.a == 0) {
            // goto LABEL_76;
        }
        v11 = NativeSupport.raw(a1, self, self.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (kQ.class == 0) {
            // goto LABEL_39;
        }
        if (self.W == 0) {
            // goto LABEL_39;
        }
        if (v11 == 0) {
            v10 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_39;
            // goto LABEL_76;
        }
        v13 = v11.W();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (bx.class == 0) {
            // goto LABEL_39;
        }
        if (bx.class == 0) {
            // goto LABEL_39;
        }
        v10 = env;
        if (bx.Z == 0) {
            // label LABEL_76:
            // goto LABEL_77;
        }
        v17 = NativeSupport.raw(a1, bx.class, bx.Z);
        v10 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_77:
            v41 = NativeSupport.raw(a1);
            // goto LABEL_78;
        }
        if ((NativeSupport.raw(a1, v13, v17)) == 0) {
            return;
        }
        if (self == 0) {
            v10 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            // goto LABEL_18;
            // goto LABEL_76;
        }
        // label LABEL_18:
        if (wF.class == 0) {
            // goto LABEL_39;
        }
        v10 = env;
        if (self.M == 0) {
            // goto LABEL_76;
        }
        NativeSupport.raw(a1, self, self.M);
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (((int)(NativeSupport.raw(8383, v146))) != 0) {
            // goto LABEL_22;
        }
        // label LABEL_39:
        v41 = NativeSupport.exceptionOccurred();
        // goto LABEL_78;
        v22 = env;
        if (Class.class == 0) {
            // goto LABEL_126;
        }
        v48 = NativeSupport.raw(a1, 3, Class.class, 0);
        v22 = env;
        // label LABEL_126:
        v41 = NativeSupport.raw(a1);
        // goto LABEL_78;
        NativeSupport.raw(a1, v48, 2, v51);
        if (methodType == 0) {
            // goto LABEL_39;
        }
        v54 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        // goto LABEL_39;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_39;
        }
        v56 = env;
        NativeSupport.raw(a1, aBxes);
        v46.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        if (Void.class == 0) {
            // goto LABEL_39;
        }
        v10 = env;
        v148 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v22 = env;
        if (Class.class == 0) {
            // goto LABEL_126;
        }
        v63 = NativeSupport.raw(a1, 4, Class.class, 0);
        v22 = env;
        if (Object.class == 0) {
            // goto LABEL_126;
        }
        NativeSupport.raw(a1, v63, 0, Object.class);
        if (Boolean.class == 0) {
            // goto LABEL_39;
        }
        v10 = env;
        v68 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v63[1] = v68;
        if (Long.class == 0) {
            // goto LABEL_39;
        }
        v10 = env;
        v74 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v63[2] = v74;
        v63[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_39;
        }
        v77 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_39;
        }
        v22 = env;
        v79 = NativeSupport.raw(a1, 3, Object.class, 0, v63, v54);
        v79[0] = v46;
        v79[1] = "t";
        v79[2] = v77;
        v146 = InternalUtil.invokeMethodHandle();
        v146 = InternalUtil.spreadOf();
        v85 = NewGlobalRef(v146);
        v146 = sub_46EF4360ED20(a1, 8383, v85);
        // label LABEL_22:
        v22 = env;
        v23 = NativeSupport.raw(a1, 4, Object.class, 0);
        v23[0] = arg0;
        v28 = Boolean.valueOf();
        v23[1] = v28;
        v34 = Long.valueOf();
        v23[2] = v34;
        v35 = Long.valueOf();
        v23[3] = v35;
        InternalUtil.invokeSpread();
        v40 = env;
        if (NativeSupport.hasException()) {
            v41 = NativeSupport.raw(a1);
            // goto LABEL_78;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return;
        }
        // goto LABEL_39;
        // goto LABEL_126;
        // goto LABEL_39;
        // goto LABEL_126;
        // goto LABEL_76;
        v41 = NativeSupport.raw(a1);
        // label LABEL_78:
        v88 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_93;
        }
        if ((NativeSupport.raw(a1, v41, Pl.class)) == 0) {
            // label LABEL_93:
            v102 = env;
            // goto LABEL_94;
        }
        if (((int)(NativeSupport.raw(8386, v146))) == 0) {
            v106 = Object.lookup();
            return;
            v108 = new Class[3];
            v108[0] = MethodHandles.Lookup.class;
            v108[1] = String.class;
            v108[2] = MethodType.class;
            v115 = MethodType.methodType();
            return;
            v106.findStatic();
            return;
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, Object.class);
            v120[1] = Long.TYPE;
            v120[2] = Long.TYPE;
            v131 = MethodType.methodType();
            v133 = new Object[3];
            v133[0] = v106;
            v133[1] = "\u00d6";
            v133[2] = v131;
            v146 = InternalUtil.invokeMethodHandle();
            v146 = InternalUtil.spreadOf();
            v139 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(a1, 8386, v139);
        }
        v90 = new Object[3];
        v90[0] = v41;
        v96 = Long.valueOf();
        v90[1] = v96;
        v97 = Long.valueOf();
        v90[2] = v97;
        v101 = InternalUtil.invokeSpread();
        if (v101 != 0) {
            v102 = env;
            // label LABEL_94:
            NativeSupport.raw(a1, v101);
            return;
        }
    }

    // native EA: 0x46ef42004b80  ((La/Yr;)V)
    // lift confidence: medium
    public void f(Yr arg0) {
            long v12;
            long v17;
            long v18;
            long v24;
            long v26;
            long v33;
            long v41;
            long v44;
            long v53;
            long v55;
            long v61;
            long v65;

        if (self != 0) {
            self.K();
            if (((int)(NativeSupport.raw(8389, v65))) == 0) {
                v24 = Object.lookup();
                return;
                v26 = new Class[3];
                v26[0] = MethodHandles.Lookup.class;
                v26[1] = String.class;
                v26[2] = MethodType.class;
                v33 = MethodType.methodType();
                return;
                v24.findStatic();
                v41 = new Class[3];
                v44 = env;
                NativeSupport.raw(a1, v41, 0, Object.class);
                v41[1] = Long.TYPE;
                v41[2] = Long.TYPE;
                v53 = MethodType.methodType();
                v55 = new Object[3];
                v55[0] = v24;
                v55[1] = "t";
                v55[2] = v53;
                v65 = InternalUtil.invokeMethodHandle();
                v65 = InternalUtil.spreadOf();
                v61 = NewGlobalRef(v65);
                v65 = sub_46EF4360ED20(a1, 8389, v61);
            }
            v12 = new Object[3];
            v12[0] = self.j;
            v17 = Long.valueOf();
            v12[1] = v17;
            v18 = Long.valueOf();
            v12[2] = v18;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef420055e0  ((La/Ya;)V)
    // lift confidence: medium
    public void x(Ya arg0) {
            long v12;
            long v17;
            long v18;
            long v24;
            long v26;
            long v33;
            long v41;
            long v44;
            long v53;
            long v55;
            long v61;
            long v65;

        if (self != 0) {
            self.K();
            if (((int)(NativeSupport.raw(8390, v65))) == 0) {
                v24 = Object.lookup();
                return;
                v26 = new Class[3];
                v26[0] = MethodHandles.Lookup.class;
                v26[1] = String.class;
                v26[2] = MethodType.class;
                v33 = MethodType.methodType();
                return;
                v24.findStatic();
                v41 = new Class[3];
                v44 = env;
                NativeSupport.raw(a1, v41, 0, Object.class);
                v41[1] = Long.TYPE;
                v41[2] = Long.TYPE;
                v53 = MethodType.methodType();
                v55 = new Object[3];
                v55[0] = v24;
                v55[1] = "t";
                v55[2] = v53;
                v65 = InternalUtil.invokeMethodHandle();
                v65 = InternalUtil.spreadOf();
                v61 = NewGlobalRef(v65);
                v65 = sub_46EF4360ED20(a1, 8390, v61);
            }
            v12 = new Object[3];
            v12[0] = self.j;
            v17 = Long.valueOf();
            v12[1] = v17;
            v18 = Long.valueOf();
            v12[2] = v18;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef42006040  ((La/Yt;)V)
    // lift confidence: low
    public void l(Yt arg0) {
            long v10;
            long v11;
            long v17;
            long v18;
            long v22;
            long v24;
            long v26;
            long v28;
            long v30;
            long v37;
            long v41;
            long v44;
            long v48;
            long v51;
            long v54;
            long v56;
            long v62;
            long v65;
            long v71;
            long v72;
            long v76;
            long v80;
            long v86;
            long v87;
            long v91;
            byte v93;
            long v95;
            long v97;
            long v102;
            long v103;
            long v110;
            long v116;
            long v126;
            long v132;
            long v135;
            long v137;
            long v143;
            long v146;
            long v152;
            long v153;
            long v157;
            long v161;
            long v167;
            long v174;
            long v180;
            long v183;
            long v185;
            long v191;
            long v193;
            long v199;
            long v200;
            long v206;
            long v208;
            long v214;
            long v222;
            long v228;
            long v231;
            long v233;
            long v239;
            long v242;
            long v248;
            long v249;
            long v253;
            long v256;
            long v258;
            long v261;
            long v264;
            long v272;
            long v278;
            long v284;
            long v287;
            long v289;
            long v295;
            long v298;
            long v304;
            long v305;
            long v311;
            long v312;
            long v318;
            long v320;
            long v326;
            long v332;
            long v337;
            long v341;
            long v343;
            long v349;
            long v351;
            long v353;
            long v359;
            long v368;
            long v373;
            long v377;
            long v379;
            long v385;
            long v388;
            long v390;
            long v396;
            long v401;
            long v407;
            long v410;
            long v412;
            long v418;
            long v421;
            long v423;
            long v429;
            long v430;
            long v434;
            long v435;
            long v439;
            long v441;
            long v448;
            long v453;
            long v456;
            long v464;
            long v466;
            long v472;
            long v475;
            long v478;
            long v481;
            long v484;
            long v491;
            long v492;
            long v493;
            long v494;
            long v496;

        if (((int)(NativeSupport.raw(8391, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v28 = Object.lookup();
            // goto LABEL_19;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v30 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v30, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v30, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v37 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (wF.class == 0) {
                // goto LABEL_19;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v41 = env;
            if (self.findStatic == 0) {
                // goto LABEL_398;
            }
            v475 = NativeSupport.raw(a1, aBxes);
            v493 = v28.findStatic();
            // goto LABEL_19;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v44 = NativeSupport.raw(a1, 2, Class.class, 0, v475, v37, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v48 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_401;
            }
            v51 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v44[0] = v51;
            v44[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v54 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            v56 = NativeSupport.raw(a1, 3, Object.class, 0, v44);
            v56[0] = v28;
            v56[1] = "\u00d6";
            v56[2] = v54;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v62 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 8391, v62);
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        v11 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v17 = Long.valueOf();
        v11[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v18 = Long.valueOf();
        v11[1] = v18;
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
        v22 = InternalUtil.invokeSpread();
        v24 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_15:
            v26 = NativeSupport.raw(a1);
            // goto LABEL_352;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_19;
        }
        if (((int)(NativeSupport.raw(8394, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v318 = Object.lookup();
            // goto LABEL_19;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v320 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v320, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v320, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v320, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v326 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (wF.class == 0) {
                // goto LABEL_19;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v41 = env;
            if (self.findStatic == 0) {
                // goto LABEL_398;
            }
            v481 = NativeSupport.raw(a1, aBxes);
            v318.findStatic();
            // goto LABEL_19;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v332 = NativeSupport.raw(a1, 3, Class.class, 0, v481, v326, MethodHandles.Lookup.class, v491);
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v332, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v48 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_401;
            }
            v337 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v332[1] = v337;
            v332[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v341 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            v343 = NativeSupport.raw(a1, 3, Object.class, 0, v332);
            v343[0] = v318;
            v343[1] = "t";
            v343[2] = v341;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v349 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 8394, v349);
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        v65 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
        v65[0] = v22;
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v71 = Long.valueOf();
        v65[1] = v71;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v72 = Long.valueOf();
        v65[2] = v72;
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
        v76 = InternalUtil.invokeSpread();
        v24 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_15;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_19;
        }
        if (((int)(NativeSupport.raw(8397, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v351 = Object.lookup();
            // goto LABEL_19;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v353 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v353, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v353, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v353, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v359 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (wF.class == 0) {
                // goto LABEL_19;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v41 = env;
            if (self.findStatic == 0) {
                // goto LABEL_398;
            }
            NativeSupport.raw(a1, aBxes);
            v351.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (Boolean.class == 0) {
                // goto LABEL_19;
            }
            v48 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_401;
            }
            v492 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v368 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v368, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v48 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_401;
            }
            v373 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v368[1] = v373;
            v368[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v377 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            v379 = NativeSupport.raw(a1, 3, Object.class, 0, v368, v359);
            v379[0] = v351;
            v379[1] = "t";
            v379[2] = v377;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v385 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 8397, v385);
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        v80 = NativeSupport.raw(a1, 3, Object.class, 0, v65);
        v80[0] = v76;
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v86 = Long.valueOf();
        v80[1] = v86;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v87 = Long.valueOf();
        v80[2] = v87;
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
        v91 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Boolean.class == 0) {
            // goto LABEL_19;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_19;
        }
        v93 = v91.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (v93 == 0) {
            return;
        }
        if (self == 0) {
            v48 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_401;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
        }
        if (wF.class == 0) {
            // goto LABEL_19;
        }
        v48 = env;
        if (self.j == 0) {
            // goto LABEL_401;
        }
        v95 = NativeSupport.raw(a1, self, self.j);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (((int)(NativeSupport.raw(8400, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v388 = Object.lookup();
            // goto LABEL_19;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v390 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v390, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v390, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v390, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v396 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            // goto LABEL_19;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v41 = env;
            if (self.findStatic == 0) {
                // goto LABEL_398;
            }
            v484 = NativeSupport.raw(a1, aBxes);
            v492 = v388.findStatic();
            // goto LABEL_19;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v401 = NativeSupport.raw(a1, 3, Class.class, 0, v484, v396, MethodHandles.Lookup.class);
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v401, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v48 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_401;
            }
            v407 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v401[1] = v407;
            v401[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v410 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            v412 = NativeSupport.raw(a1, 3, Object.class, 0, v401);
            v412[0] = v388;
            v412[1] = "t";
            v412[2] = v410;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v418 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 8400, v418);
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        v97 = NativeSupport.raw(a1, 3, Object.class, 0);
        v97[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v102 = Long.valueOf();
        v97[1] = v102;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v103 = Long.valueOf();
        v97[2] = v103;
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
        v493 = InternalUtil.invokeSpread();
        v24 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_15;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_19;
        }
        if (((int)(NativeSupport.raw(8401, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v492 = Object.lookup();
            // goto LABEL_19;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v110 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v110, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v110, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v110, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (wF.class == 0) {
                // goto LABEL_19;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v41 = env;
            if (self.findStatic == 0) {
                // goto LABEL_398;
            }
            NativeSupport.raw(a1, aBxes);
            v492 = v492.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (Integer.class == 0) {
                // goto LABEL_19;
            }
            v48 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_401;
            }
            v496 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v126 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v126, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v48 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_401;
            }
            v132 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v126[1] = v132;
            v126[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v135 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            v137 = NativeSupport.raw(a1, 3, Object.class, 0, v126, v116);
            v137[0] = v492;
            v137[1] = "t";
            v137[2] = v135;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v143 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 8401, v143);
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        v146 = NativeSupport.raw(a1, 3, Object.class, 0, v97);
        v146[0] = v493;
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v152 = Long.valueOf();
        v146[1] = v152;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v153 = Long.valueOf();
        v146[2] = v153;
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
        v157 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Integer.class == 0) {
            // goto LABEL_19;
        }
        if (self.intValue == 0) {
            // goto LABEL_19;
        }
        v493 = v157.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (((int)(NativeSupport.raw(8403, v491))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v492 = Object.lookup();
            // goto LABEL_19;
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v161 = NativeSupport.raw(a1, 3, Class.class, 0);
            v10 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
            v10 = env;
            if (String.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v161, 1, String.class);
            v10 = env;
            if (MethodType.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v161, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v167 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (wF.class == 0) {
                // goto LABEL_19;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v41 = env;
            if (self.findStatic == 0) {
                // goto LABEL_398;
            }
            v478 = NativeSupport.raw(a1, aBxes);
            v492 = v492.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (wX.class == 0) {
                // goto LABEL_19;
            }
            v10 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v174 = NativeSupport.raw(a1, 3, Class.class, 0, v478, v167, MethodHandles.Lookup.class);
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v174, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v48 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_401;
            }
            v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v174[1] = v180;
            v174[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v183 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v10 = env;
            if (Object.class == 0) {
                // goto LABEL_351;
            }
            v185 = NativeSupport.raw(a1, 3, Object.class, 0, v174);
            v185[0] = v492;
            v185[1] = "t";
            v185[2] = v183;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v491 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v191 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 8403, v191);
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        v193 = NativeSupport.raw(a1, 3, Object.class, 0);
        v193[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v199 = Long.valueOf();
        v193[1] = v199;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v200 = Long.valueOf();
        v193[2] = v200;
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
        v492 = InternalUtil.invokeSpread();
        v24 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_15;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_19;
        }
        if (((int)(NativeSupport.raw(8405, v491))) != 0) {
            // goto LABEL_201;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (lookup == 0) {
            // goto LABEL_19;
        }
        v206 = Object.lookup();
        // goto LABEL_19;
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_351;
        }
        v208 = NativeSupport.raw(a1, 3, Class.class, 0);
        v10 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, v208, 0, MethodHandles.Lookup.class);
        v10 = env;
        if (String.class == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, v208, 1, String.class);
        v10 = env;
        if (MethodType.class == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, v208, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v214 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        // goto LABEL_19;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v41 = env;
        if (self.findStatic == 0) {
            // goto LABEL_398;
        }
        NativeSupport.raw(a1, aBxes);
        v494 = v206.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Integer.class == 0) {
            // goto LABEL_19;
        }
        v48 = env;
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_351;
        }
        v222 = NativeSupport.raw(a1, 3, Class.class, 0);
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, v222, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v48 = env;
        v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v222[1] = v228;
        v222[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        v231 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        v233 = NativeSupport.raw(a1, 3, Object.class, 0, v222, v214);
        v233[0] = v206;
        v233[1] = "t";
        v233[2] = v231;
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_19;
        }
        v491 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_19;
        }
        v491 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v239 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 8405, v239);
        // label LABEL_201:
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        v242 = NativeSupport.raw(a1, 3, Object.class, 0, v193);
        v242[0] = v492;
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v248 = Long.valueOf();
        v242[1] = v248;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v249 = Long.valueOf();
        v242[2] = v249;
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
        v253 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Integer.class == 0) {
            // goto LABEL_19;
        }
        if (self.intValue == 0) {
            // goto LABEL_19;
        }
        v492 = v253.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (((int)(NativeSupport.raw(8407, v491))) != 0) {
            // goto LABEL_246;
        }
        // label LABEL_19:
        v26 = NativeSupport.exceptionOccurred();
        // goto LABEL_352;
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_351;
        }
        v258 = NativeSupport.raw(a1, 3, Class.class, 0);
        v10 = env;
        // label LABEL_351:
        v26 = NativeSupport.raw(a1);
        // goto LABEL_352;
        NativeSupport.raw(a1, v258, 2, v261);
        if (methodType == 0) {
            // goto LABEL_19;
        }
        v264 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        // goto LABEL_19;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v41 = env;
        NativeSupport.raw(a1, aBxes);
        v494 = v256.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Void.class == 0) {
            // goto LABEL_19;
        }
        v48 = env;
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v10 = env;
        if (Class.class == 0) {
            // goto LABEL_351;
        }
        v272 = NativeSupport.raw(a1, 5, Class.class, 0);
        v10 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, v272, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_19;
        }
        v48 = env;
        v278 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v272[1] = v278;
        v272[2] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v48 = env;
        v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v272[3] = v284;
        v272[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        v287 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v10 = env;
        v289 = NativeSupport.raw(a1, 3, Object.class, 0, v272, v264);
        v289[0] = v256;
        v289[1] = "t";
        v289[2] = v287;
        v491 = InternalUtil.invokeMethodHandle();
        v491 = InternalUtil.spreadOf();
        v295 = NewGlobalRef(v491);
        v491 = sub_46EF4360ED20(a1, 8407, v295);
        // label LABEL_246:
        v10 = env;
        v298 = NativeSupport.raw(a1, 5, Object.class, 0);
        v298[0] = v95;
        v304 = Integer.valueOf();
        v298[1] = v304;
        v305 = Integer.valueOf();
        v298[2] = v305;
        v311 = Long.valueOf();
        v298[3] = v311;
        v312 = Long.valueOf();
        v298[4] = v312;
        InternalUtil.invokeSpread();
        v24 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_15;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            return;
        }
        // goto LABEL_19;
        // goto LABEL_351;
        // goto LABEL_19;
        // goto LABEL_351;
        // goto LABEL_401;
        // label LABEL_398:
        v26 = NativeSupport.raw(a1);
        // goto LABEL_352;
        // label LABEL_401:
        v26 = NativeSupport.raw(a1);
        // label LABEL_352:
        v421 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_367;
        }
        if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
            // label LABEL_367:
            v435 = env;
            // goto LABEL_368;
        }
        if (((int)(NativeSupport.raw(8410, v491))) == 0) {
            v439 = Object.lookup();
            return;
            v441 = new Class[3];
            v441[0] = MethodHandles.Lookup.class;
            v441[1] = String.class;
            v441[2] = MethodType.class;
            v448 = MethodType.methodType();
            return;
            v439.findStatic();
            return;
            v453 = new Class[3];
            v456 = env;
            NativeSupport.raw(a1, v453, 0, Object.class);
            v453[1] = Long.TYPE;
            v453[2] = Long.TYPE;
            v464 = MethodType.methodType();
            v466 = new Object[3];
            v466[0] = v439;
            v466[1] = "\u00d6";
            v466[2] = v464;
            v491 = InternalUtil.invokeMethodHandle();
            v491 = InternalUtil.spreadOf();
            v472 = NewGlobalRef(v491);
            v491 = sub_46EF4360ED20(a1, 8410, v472);
        }
        v423 = new Object[3];
        v423[0] = v26;
        v429 = Long.valueOf();
        v423[1] = v429;
        v430 = Long.valueOf();
        v423[2] = v430;
        v434 = InternalUtil.invokeSpread();
        if (v434 != 0) {
            v435 = env;
            // label LABEL_368:
            NativeSupport.raw(a1, v434);
            return;
        }
    }

    // native EA: 0x46ef4200b560  ((La/Yv;)V)
    // lift confidence: medium
    public void Z(Yv arg0) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v43;
            long v44;
            long v48;
            long v51;
            long v56;
            long v57;
            long v61;
            long v65;
            long v70;
            long v71;
            long v76;
            long v77;
            long v83;
            long v85;
            long v91;
            long v96;
            long v99;
            long v107;
            long v109;
            long v115;
            long v118;
            long v121;
            long v126;
            long v132;
            long v135;
            long v143;
            long v145;
            long v149;
            long v152;
            long v155;
            long v160;
            long v163;
            long v166;
            long v174;
            long v176;
            long v180;
            long v183;
            long v186;
            long v191;
            long v197;
            long v200;
            long v209;
            long v211;
            long v215;
            long v218;
            long v221;
            long v226;
            long v233;
            long v236;
            long v252;
            long v254;
            long v258;
            long v272;
            long v273;
            long v274;
            long v275;

        if (((int)(NativeSupport.raw(8392, v272))) == 0) {
            v83 = Object.lookup();
            return;
            v85 = new Class[3];
            v85[0] = MethodHandles.Lookup.class;
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v91 = MethodType.methodType();
            return;
            v83.findStatic();
            return;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, Object.class);
            v96[1] = Long.TYPE;
            v96[2] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v83;
            v109[1] = "t";
            v109[2] = v107;
            v272 = InternalUtil.invokeMethodHandle();
            v272 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v272);
            v272 = sub_46EF4360ED20(a1, 8392, v115);
        }
        v12 = new Object[3];
        v12[0] = arg0;
        v17 = Long.valueOf();
        v12[1] = v17;
        v18 = Long.valueOf();
        v12[2] = v18;
        v22 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8393, v272))) == 0) {
            v275 = Object.lookup();
            v118 = new Class[3];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v126 = MethodType.methodType();
            v274 = v275.findStatic();
            v132 = new Class[3];
            v135 = env;
            NativeSupport.raw(a1, v132, 0, Object.class);
            v132[1] = Long.TYPE;
            v132[2] = Long.TYPE;
            v143 = MethodType.methodType();
            v145 = new Object[3];
            v145[0] = v275;
            v145[1] = "t";
            v145[2] = v143;
            v272 = InternalUtil.invokeMethodHandle();
            v272 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v272);
            v272 = sub_46EF4360ED20(a1, 8393, v149);
        }
        v24 = new Object[3];
        v24[0] = v22;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        v34.intValue();
        if (((int)(NativeSupport.raw(8395, v272))) == 0) {
            v275 = Object.lookup();
            v152 = new Class[3];
            v155 = env;
            NativeSupport.raw(a1, v152, 0, MethodHandles.Lookup.class);
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v160 = MethodType.methodType();
            v274 = v275.findStatic();
            v163 = new Class[3];
            v166 = env;
            NativeSupport.raw(a1, v163, 0, Object.class);
            v163[1] = Long.TYPE;
            v163[2] = Long.TYPE;
            v174 = MethodType.methodType();
            v176 = new Object[3];
            v176[0] = v275;
            v176[1] = "t";
            v176[2] = v174;
            v272 = InternalUtil.invokeMethodHandle();
            v272 = InternalUtil.spreadOf();
            v180 = NewGlobalRef(v272);
            v272 = sub_46EF4360ED20(a1, 8395, v180);
        }
        v37 = new Object[3];
        v37[0] = arg0;
        v43 = Long.valueOf();
        v37[1] = v43;
        v44 = Long.valueOf();
        v37[2] = v44;
        v48 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8396, v272))) == 0) {
            v275 = Object.lookup();
            return;
            v183 = new Class[3];
            v186 = env;
            NativeSupport.raw(a1, v183, 0, MethodHandles.Lookup.class);
            v183[1] = String.class;
            v183[2] = MethodType.class;
            v191 = MethodType.methodType();
            return;
            v274 = v275.findStatic();
            v197 = new Class[3];
            v200 = env;
            NativeSupport.raw(a1, v197, 0, Object.class);
            v197[1] = Long.TYPE;
            v197[2] = Long.TYPE;
            v209 = MethodType.methodType();
            v211 = new Object[3];
            v211[0] = v275;
            v211[1] = "t";
            v211[2] = v209;
            v272 = InternalUtil.invokeMethodHandle();
            v272 = InternalUtil.spreadOf();
            v215 = NewGlobalRef(v272);
            v272 = sub_46EF4360ED20(a1, 8396, v215);
        }
        v51 = new Object[3];
        v51[0] = v48;
        v56 = Long.valueOf();
        v51[1] = v56;
        v57 = Long.valueOf();
        v51[2] = v57;
        v61 = InternalUtil.invokeSpread();
        v61.intValue();
        if (((int)(NativeSupport.raw(8398, v272))) == 0) {
            v275 = Object.lookup();
            return;
            v218 = new Class[3];
            v221 = env;
            NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
            v218[1] = String.class;
            v218[2] = MethodType.class;
            v226 = MethodType.methodType();
            v273 = v275.findStatic();
            v233 = new Class[5];
            v236 = env;
            NativeSupport.raw(a1, v233, 0, Object.class);
            v233[1] = Integer.TYPE;
            v233[2] = Integer.TYPE;
            v233[3] = Long.TYPE;
            v233[4] = Long.TYPE;
            v252 = MethodType.methodType();
            v254 = new Object[3];
            v254[0] = v275;
            v254[1] = "t";
            v254[2] = v252;
            v272 = InternalUtil.invokeMethodHandle();
            v272 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v272);
            v272 = sub_46EF4360ED20(a1, 8398, v258);
        }
        v65 = new Object[5];
        v65[0] = self.j;
        v70 = Integer.valueOf();
        v65[1] = v70;
        v71 = Integer.valueOf();
        v65[2] = v71;
        v76 = Long.valueOf();
        v65[3] = v76;
        v77 = Long.valueOf();
        v65[4] = v77;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef4200e450  ((La/C0U;La/jn;)V)
    // lift confidence: low
    public void p(C0U arg0, jn arg1) {
            long v16;
            long v20;
            int v26;
            long v35;
            long v39;
            long v43;
            long v47;
            long v61;
            long v63;
            long v72;
            long v75;
            long v77;
            long v80;
            long v83;
            long v91;
            long v98;
            long v100;
            long v104;
            long v110;
            long v117;
            long v119;
            long v126;
            long v135;
            long v142;
            long v144;
            long v150;
            long v151;
            long v157;
            long v159;
            long v160;
            long v161;
            long v162;
            long v164;
            long v166;
            long v169;

        v159.m256i_i64[0] = arg1;
        v159.m256i_i64[1] = arg1;
        v159.m256i_i64[1] = Objects.requireNonNull(v159.m256i_u64[1]);
        if (((int)(NativeSupport.raw(8399, v157))) == 0) {
            v164 = Object.lookup();
            v61 = env;
            v161 = NativeSupport.raw(a1, Boolean.class);
            v63 = new Class[1];
            v63[0] = Object.class;
            v169 = MethodType.methodType();
            v72 = new Class[1];
            v75 = env;
            NativeSupport.raw(a1, v72, 0);
            v151 = (int)(((int)(v72 >>> 32)) >>> 32);
            v77 = MethodType.methodType();
            v151 = 5;
            v166 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = new Class[1];
            v80[0] = Pg.class;
            v162 = MethodType.methodType();
            return;
            v83 = new Class[6];
            v83[0] = MethodHandles.Lookup.class;
            v83[1] = String.class;
            v83[2] = MethodType.class;
            v83[3] = MethodType.class;
            v83[4] = MethodHandle.class;
            v83[5] = MethodType.class;
            v91 = MethodType.methodType();
            v164 = v164.findStatic();
            return;
            v98 = new Class[1];
            v98[0] = jn.class;
            v100 = MethodType.methodType();
            v104 = new Object[6];
            v104[0] = v164;
            v104[1] = "test";
            v104[2] = v100;
            v104[3] = v169;
            v104[4] = v166;
            v104[5] = v162;
            v157 = InternalUtil.invokeMethodHandle();
            v157 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v157);
            v157 = sub_46EF4360ED20(a1, 8399, v110);
        }
        v16 = new Object[1];
        v16[0] = v159.m256i_i64[0];
        v20 = InternalUtil.invokeSpread();
        v159.m256i_i64[0] = v20;
        self.o = v159.m256i_i64[0];
        v159.m256i_i64[0] = arg0;
        v159.m256i_i64[1] = arg1;
        if (self.a == 0) {
            // goto LABEL_128;
        }
        self.a.c(v159);
        v159.m256i_i64[0] = self;
        if (self == 0) {
        }
        v159.m256i_i64[0] = v159.m256i_i64[0].D;
        v159.m256i_i64[1] = wF.b ^ 0x13B7A35A60E3;
        *(v159.m256i_u64[1]) = *v159.m256i_i8;
        v159.m256i_i64[0] = v159.m256i_i64[2];
        v159.m256i_i32[4] = 2;
        v159.m256i_i64[2] = new Object[v159.m256i_u32[4]];
        if (v159.m256i_i64[2] == 0) {
            return;
        }
        *(v159.m256i_u64[2]) = *(v159.m256i_u64[1]);
        v26 = *(v159.m256i_u64[2]);
        v159.m256i_i64[1] = v159.m256i_i64[3];
        v159.m256i_i64[2] = v159.m256i_i64[3];
        v160 = 1;
        v159.m256i_i64[3] = v160;
        if (v159.m256i_i64[1] == 0) {
            // goto LABEL_128;
        }
        *((v26) + 1)[0] = /*value unresolved*/ null;
        *(v159.m256i_u64[1]) = *v159.m256i_i8;
        v159.m256i_i64[0] = v159.m256i_i64[2];
        *(v159.m256i_u64[2]) = *(v159.m256i_u64[1]);
        v159.m256i_i64[1] = v159.m256i_i64[3];
        v159.m256i_i64[2] = Long.valueOf(v159.m256i_u64[2]);
        v159.m256i_i32[6] = 0;
        v159.m256i_i64[2] = v159.m256i_i64[3];
        v159.m256i_i64[3] = v159.m256i_i64[2];
        v159.m256i_i64[1][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_128;
        }
        self.t(v159);
        if (self == 0) {
        }
        if (self.h != 0) {
            self.h.clear();
            v159.m256i_i32[0] = 2976;
            v159.m256i_i64[2] = wF.b ^ 0x2075CFF13F82;
            v159.m256i_i64[1] = wF.b ^ 0x3B9FA821B4735E1A;
            if (((int)(NativeSupport.raw(8402, v157))) == 0) {
                v117 = Object.lookup();
                return;
                v119 = new Class[3];
                v119[0] = MethodHandles.Lookup.class;
                v119[1] = String.class;
                v119[2] = MethodType.class;
                v126 = MethodType.methodType();
                return;
                v117.findStatic();
                v135 = new Class[2];
                v135[0] = Integer.TYPE;
                v135[1] = Long.TYPE;
                v142 = MethodType.methodType();
                v144 = new Object[3];
                v144[0] = v117;
                v144[1] = "t";
                v144[2] = v142;
                v157 = InternalUtil.invokeMethodHandle();
                v157 = InternalUtil.spreadOf();
                v150 = NewGlobalRef(v157);
                v157 = sub_46EF4360ED20(a1, 8402, v150);
            }
            v35 = new Object[2];
            v39 = Integer.valueOf();
            v35[0] = v39;
            v43 = Long.valueOf();
            v35[1] = v43;
            v47 = InternalUtil.invokeSpread();
            v159.m256i_i32[0] = v47.intValue();
            self.Y = v159.m256i_u8[0];
            v159.m256i_i64[0] = bx.H;
            self.g = v159.m256i_i64[0];
        } else {
            // label LABEL_128:
        }
    }

    // native EA: 0x46ef420104e0  ((Ljava/util/Collection;)V)
    // lift confidence: medium
    public void X(Collection arg0) {
            long v15;

        v15 = arg0.addAll(self.h);
        if (self == 0) {
        }
        if (self.h != 0) {
            self.h.clear();
            return;
        }
        // goto LABEL_18;
    }

    // native EA: 0x46ef420107d0  (()V)
    // lift confidence: low
    public void D() {
            long v8;
            long v9;
            long v11;
            long v12;
            long v16;
            long v20;
            long v24;
            int v29;
            long v41;
            long v43;
            long v44;
            long v46;
            long v53;
            long v57;
            long v64;
            long v69;
            long v71;
            long v73;
            long v79;
            long v82;
            long v84;
            long v89;
            long v90;
            long v94;
            long v95;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v129;
            long v143;
            long v144;
            long v145;
            long v146;

        v8 = wF.b ^ 0x6875F165182B;
        v9 = wF.b ^ 0x13B7A35A60E3;
        v143.m256i_i32[1] = (wF.b ^ 0x13B7A35A60E3) >> 32;
        v143.m256i_i32[0] = 11484;
        v143.m256i_i64[2] = v8;
        v143.m256i_i64[1] = wF.b ^ 0x1F43B0482F38F95F;
        if (((int)(NativeSupport.raw(8404, v145))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_57;
            }
            if (lookup == 0) {
                // goto LABEL_57;
            }
            v43 = Object.lookup();
            // goto LABEL_57;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_83;
            }
            v46 = NativeSupport.raw(a1, 3, Class.class, 0);
            v11 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_83;
            }
            NativeSupport.raw(a1, v46, 0, MethodHandles.Lookup.class);
            v11 = env;
            if (String.class == 0) {
                // goto LABEL_83;
            }
            NativeSupport.raw(a1, v46, 1, String.class);
            v11 = env;
            if (MethodType.class == 0) {
                // goto LABEL_83;
            }
            NativeSupport.raw(a1, v46, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_57;
            }
            v53 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            if (wF.class == 0) {
                // goto LABEL_57;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_57;
            }
            v57 = env;
            if (self.findStatic == 0) {
                v44 = NativeSupport.raw(a1);
                // goto LABEL_84;
            }
            NativeSupport.raw(a1, "a");
            v146 = v43.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            if (Integer.class == 0) {
                // goto LABEL_57;
            }
            v41 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_83;
            }
            v64 = NativeSupport.raw(a1, 2, Class.class, 0);
            v64[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_57;
            }
            v41 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_144;
            }
            v69 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v64[1] = v69;
            if (MethodType.class == 0) {
                // goto LABEL_57;
            }
            v71 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            v11 = env;
            if (Object.class == 0) {
                // goto LABEL_83;
            }
            v73 = NativeSupport.raw(a1, 3, Object.class, 0, v64, v53);
            v73[0] = v43;
            v73[1] = "t";
            v73[2] = v71;
            if (InternalUtil.class == 0) {
                // goto LABEL_57;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_57;
            }
            v145 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_57;
            }
            v145 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            v79 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(a1, 8404, v79);
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_83;
        }
        v12 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_57;
        }
        if (Integer.class == 0) {
            // goto LABEL_57;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_57;
        }
        v16 = Integer.valueOf();
        v12[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (Long.class == 0) {
            // goto LABEL_57;
        }
        if (Long.class == 0) {
            // goto LABEL_57;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_57;
        }
        v20 = Long.valueOf();
        v12[1] = v20;
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_57;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_57;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_57;
        }
        v24 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (Integer.class == 0) {
            // goto LABEL_57;
        }
        if (self.intValue == 0) {
            // goto LABEL_57;
        }
        v143.m256i_i32[0] = v24.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        if (self == 0) {
            v41 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
        }
        if (wF.class == 0) {
            // goto LABEL_57;
        }
        if (self.Y == 0) {
            // goto LABEL_57;
        }
        self.Y = v143.m256i_u8[0];
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        v143.m256i_i64[0] = self;
        if (self == 0) {
            v41 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_144;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
        }
        if (self.D == 0) {
            // goto LABEL_57;
        }
        v143.m256i_i64[0] = v143.m256i_i64[0].D;
        if (NativeSupport.hasException()) {
            // goto LABEL_57;
        }
        v143.m256i_i64[1] = v9;
        *(v143.m256i_u64[1]) = *v143.m256i_i8;
        v143.m256i_i64[0] = v143.m256i_i64[2];
        v143.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_57;
        }
        v143.m256i_i64[2] = new Object[v143.m256i_u32[4]];
        if (v143.m256i_i64[2] == 0) {
            // goto LABEL_57;
        }
        v29 = *(v143.m256i_u64[1]);
        v143.m256i_i64[1] = v143.m256i_i64[2];
        v143.m256i_i64[2] = *((v29) + 1);
        v144 = 1;
        v143.m256i_i64[3] = v144;
        if ((*((v29) + 1)) != 0) {
            *((v29) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            *(v143.m256i_u64[1]) = *v143.m256i_i8;
            v143.m256i_i64[0] = v143.m256i_i64[2];
            *(v143.m256i_u64[2]) = *(v143.m256i_u64[1]);
            v143.m256i_i64[1] = v143.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_57;
            }
            if (Long.class == 0) {
                // goto LABEL_57;
            }
            v11 = env;
            v143.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v143.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            v143.m256i_i32[6] = 0;
            v143.m256i_i64[2] = v143.m256i_i64[3];
            v143.m256i_i64[3] = v143.m256i_i64[2];
            v143.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            if (wF.class == 0) {
                // goto LABEL_57;
            }
            if (self.t == 0) {
                // goto LABEL_57;
            }
            self.t(v143);
            v143.m256i_i64[0] = self;
            if (self == 0) {
                v41 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_144;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_57;
                }
            }
            if (self.a == 0) {
                // goto LABEL_57;
            }
            v143.m256i_i64[0] = v143.m256i_i64[0].a;
            if (NativeSupport.hasException()) {
                // goto LABEL_57;
            }
            if (kQ.class == 0) {
                // goto LABEL_57;
            }
            if (self.y == 0) {
                // goto LABEL_57;
            }
            if (v143.m256i_i64[0] != 0) {
                v143.m256i_i32[0] = (int)(v143.m256i_i64[0].y());
                if (NativeSupport.hasException()) {
                    // goto LABEL_57;
                }
                if (v143.m256i_i32[0] == 0) {
                    v143.m256i_i64[0] = bx.Y;
                    // goto LABEL_148;
                }
                if (bx.class == 0) {
                    // goto LABEL_57;
                }
                if (bx.class == 0) {
                    // goto LABEL_57;
                }
                v41 = env;
                v143.m256i_i64[0] = NativeSupport.raw(a1, bx.class, bx.U);
                // label LABEL_148:
                self.g = v143.m256i_i64[0];
                return;
                // goto LABEL_57;
                // goto LABEL_144;
            }
            // goto LABEL_139;
            // label LABEL_57:
            v44 = NativeSupport.exceptionOccurred();
            // goto LABEL_84;
            // goto LABEL_139;
            // label LABEL_83:
            v44 = NativeSupport.raw(a1);
            // goto LABEL_84;
        }
        // label LABEL_139:
        v41 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_57;
        // label LABEL_144:
        v44 = NativeSupport.raw(a1);
        // label LABEL_84:
        v82 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        if ((NativeSupport.raw(a1, v44, Pl.class)) == 0) {
            // label LABEL_99:
            v95 = env;
            // goto LABEL_100;
        }
        v143.m256i_i64[0] = 0x817D0B0234A8A5CC;
        v143.m256i_i64[1] = v8;
        if (((int)(NativeSupport.raw(8409, v145))) == 0) {
            v98 = Object.lookup();
            return;
            v100 = new Class[3];
            v100[0] = MethodHandles.Lookup.class;
            v100[1] = String.class;
            v100[2] = MethodType.class;
            v107 = MethodType.methodType();
            return;
            v98.findStatic();
            return;
            v112 = new Class[3];
            v112[0] = Object.class;
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v98;
            v123[1] = "\u00d6";
            v123[2] = v121;
            v145 = InternalUtil.invokeMethodHandle();
            v145 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(a1, 8409, v129);
        }
        v84 = new Object[3];
        v84[0] = v44;
        v89 = Long.valueOf();
        v84[1] = v89;
        v90 = Long.valueOf();
        v84[2] = v90;
        v94 = InternalUtil.invokeSpread();
        if (v94 != 0) {
            v95 = env;
            // label LABEL_100:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef420123e0  (()V)
    // lift confidence: high
    public void x() {
            long v8;
            long v12;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v34;
            long v43;
            long v50;
            long v52;
            long v58;
            Object[] v62 = new Object[10];

        if (((int)(NativeSupport.raw(8411, stack))) == 0) {
            v25 = Object.lookup();
            return;
            v27 = new Class[3];
            v27[0] = MethodHandles.Lookup.class;
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v34 = MethodType.methodType();
            v25.findStatic();
            v43 = new Class[2];
            v43[0] = Integer.TYPE;
            v43[1] = Long.TYPE;
            v50 = MethodType.methodType();
            v52 = new Object[3];
            v52[0] = v25;
            v52[1] = "t";
            v52[2] = v50;
            v58 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v8 = new Object[2];
        v12 = Integer.valueOf();
        v8[0] = v12;
        v16 = Long.valueOf();
        v8[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        self.Y = v22;
    }

    // native EA: 0x46ef42012e60  (()Z)
    // lift confidence: high
    public boolean w() {
            return (self.Y != 0);
    }

    // native EA: 0x46ef42012f60  ((F)Ljava/util/List;)
    // lift confidence: low
    public List W(float arg0) {
            long v16;
            long v17;
            long v23;
            long v24;
            long v26;
            long v31;
            long v39;
            long v40;
            long v42;
            long v44;
            long v46;
            long v50;
            long v53;
            long v61;
            long v63;
            long v77;
            long v88;
            long v94;
            long v97;
            long v101;
            long v105;
            long v106;
            long v110;
            long v113;
            long v116;
            long v128;
            long v129;
            long v131;
            long v133;
            long v135;
            long v138;
            long v145;
            long v155;
            long v156;
            long v168;
            long v172;
            long v175;
            long v176;
            long v182;
            long v183;
            long v187;
            long v189;
            long v190;
            long v192;
            long v199;
            long v201;
            long v207;
            long v208;
            long v213;
            long v215;
            long v218;
            long v219;
            long v227;
            long v233;
            long v236;
            long v246;
            long v263;
            long v269;
            long v271;
            long v272;
            long v276;
            long v277;
            long v279;
            long v283;
            long v284;
            long v288;
            long v292;
            long v303;
            long v304;
            long v306;
            long v308;
            long v310;
            long v314;
            long v320;
            long v327;
            long v328;
            long v339;
            long v351;
            long v364;
            long v366;
            long v369;
            long v370;
            long v374;
            long v376;
            long v379;
            long v384;
            long v385;
            long v387;
            long v389;
            long v391;
            long v394;
            long v402;
            long v403;
            long v416;
            long v429;
            long v430;
            long v432;
            long v436;
            long v438;
            long v441;
            long v444;
            long v452;
            long v453;
            long v465;
            long v467;
            long v473;
            long v475;
            long v480;
            long v484;
            long v488;
            long v489;
            long v491;
            long v493;
            long v495;
            long v498;
            long v507;
            long v515;
            long v516;
            long v518;
            long v522;
            long v523;
            long v527;
            long v529;
            long v532;
            long v543;
            long v544;
            long v554;
            long v556;
            long v560;
            long v566;
            long v567;
            long v571;
            long v573;
            long v576;
            long v578;
            long v585;
            long v594;
            long v599;
            long v601;
            long v603;
            long v609;
            long v611;
            long v615;
            long v619;
            long v623;
            long v630;
            long v635;
            long v636;
            long v640;
            long v643;
            long v645;
            long v652;
            long v657;
            long v666;
            long v668;
            long v674;
            long v677;
            long v679;
            long v681;
            long v684;
            long v685;
            long v687;
            long v691;
            long v692;
            long v693;
            long v695;
            long v696;
            long v698;
            long v700;

        if (self == 0) {
        }
        if (self.p == 0) {
            // goto LABEL_875;
        }
        self.p.clear();
        if (self == 0) {
        }
        if (self.a == 0) {
            // label LABEL_875:
            return null;
        }
        v692 = self.a.h();
        if (v692 == 0) {
            // goto LABEL_852;
        }
        v700 = wF.b ^ 0x3590FEF8DE79;
        v693 = wF.b ^ 0x3590FEF8DE79;
        if (((int)(NativeSupport.raw(8413, v691))) != 0) {
            // label LABEL_22:
            v16 = env;
            v17 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            if (Long.class == 0) {
                // goto LABEL_225;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_225;
            }
            v23 = Long.valueOf();
            v17[0] = v23;
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                // label LABEL_228:
                if (((int)(NativeSupport.raw(8422, v691))) != 0) {
                    // goto LABEL_229;
                }
                if (Object.class == 0) {
                    // goto LABEL_245;
                }
                if (lookup == 0) {
                    // goto LABEL_245;
                }
                v189 = Object.lookup();
                // goto LABEL_245;
                v175 = env;
                if (Class.class == 0) {
                    // goto LABEL_859;
                }
                v192 = NativeSupport.raw(a1, 3, Class.class, 0);
                v175 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_859;
                }
                NativeSupport.raw(a1, v192, 0, MethodHandles.Lookup.class);
                v175 = env;
                if (String.class == 0) {
                    // goto LABEL_859;
                }
                NativeSupport.raw(a1, v192, 1, String.class);
                v175 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_859;
                }
                NativeSupport.raw(a1, v192, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_245;
                }
                v199 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                // goto LABEL_245;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_245;
                }
                v201 = env;
                v679 = NativeSupport.raw(a1, aBxes);
                v189.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                v207 = env;
                v208 = NativeSupport.raw(a1, 3, Class.class, 0, v679, v199, MethodHandles.Lookup.class);
                v207 = env;
                NativeSupport.raw(a1, v208, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_268;
                }
                v213 = env;
                if (Long.TYPE == 0) {
                    v219 = NativeSupport.raw(a1);
                    // goto LABEL_291;
                }
                v215 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v208[1] = v215;
                v208[2] = Long.TYPE;
                // label LABEL_268:
                // label LABEL_291:
                if ((v219 instanceof Pl) == 0) {
                    v236 = env;
                    // label LABEL_907:
                    NativeSupport.raw(a1, v219);
                    return null;
                }
                // goto LABEL_863;
                v207 = env;
                v227 = NativeSupport.raw(a1, 3, Object.class, 0, v208);
                v227[0] = v189;
                v227[1] = "\u00d6";
                v227[2] = v218;
                v691 = InternalUtil.invokeMethodHandle();
                v691 = InternalUtil.spreadOf();
                v233 = NewGlobalRef(v691);
                v691 = sub_46EF4360ED20(a1, 8422, v233);
                // label LABEL_229:
                v175 = env;
                v176 = NativeSupport.raw(a1, 3, Object.class, 0);
                v176[0] = v219;
                if (Long.class == 0) {
                    // goto LABEL_245;
                }
                if (Long.class == 0) {
                    // goto LABEL_245;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_245;
                }
                v182 = Long.valueOf();
                v176[1] = v182;
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                v183 = Long.valueOf();
                v176[2] = v183;
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_245;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_245;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_245;
                }
                v187 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                if (v187 != 0) {
                    Throw();
                    // label LABEL_245:
                    v190 = NativeSupport.exceptionOccurred();
                    // goto LABEL_860;
                }
                // goto LABEL_909;
                // label LABEL_859:
                v190 = NativeSupport.raw(a1);
                // goto LABEL_860;
                // goto LABEL_268;
                v219 = NativeSupport.raw(a1);
                // goto LABEL_291;
                v24 = NativeSupport.exceptionOccurred();
                // label LABEL_247:
                // goto LABEL_906;
                // label LABEL_908:
                v190 = NativeSupport.raw(a1);
                // goto LABEL_860;
                // label LABEL_482:
                NativeSupport.raw(a1);
                // goto LABEL_906;
            }
            v53 = Long.valueOf();
            v17[1] = v53;
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            // label LABEL_225:
            v97 = NativeSupport.exceptionOccurred();
            // goto LABEL_226;
            v63 = v61.method();
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            if (((int)(NativeSupport.raw(8418, v691))) == 0) {
                if (Object.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (lookup == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v101 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                v128 = env;
                if (Class.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v129 = NativeSupport.raw(a1, 3, Class.class, 0);
                v131 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v129, 0, MethodHandles.Lookup.class);
                v133 = env;
                if (String.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v129, 1, String.class);
                v135 = env;
                if (MethodType.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v129, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v138 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                if (MethodHandles.Lookup.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v246 = env;
                if (self.findStatic == 0) {
                    v24 = NativeSupport.raw(a1);
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v681 = NativeSupport.raw(a1, aBxes);
                v101.findStatic();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                v276 = env;
                if (Class.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v277 = NativeSupport.raw(a1, 3, Class.class, 0, v681, v138, MethodHandles.Lookup.class, v691);
                v279 = env;
                if (Object.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v277, 0, Object.class);
                if (Long.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v283 = env;
                if (Long.TYPE == 0) {
                    v24 = NativeSupport.raw(a1);
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v277[1] = v284;
                v277[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v288 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v327 = env;
                if (Object.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v328 = NativeSupport.raw(a1, 3, Object.class, 0, v277);
                v328[0] = v101;
                v328[1] = "t";
                v328[2] = v288;
                if (InternalUtil.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v691 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (InternalUtil.spreadOf == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v691 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v366 = NewGlobalRef(v691);
                v691 = sub_46EF4360ED20(a1, 8418, v366);
            }
            v16 = env;
            v88 = NativeSupport.raw(a1, 3, Object.class, 0, v17);
            v88[0] = v63;
            v94 = Long.valueOf();
            v88[1] = v94;
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            v145 = Long.valueOf();
            v88[2] = v145;
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            v168 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            if (v168 == 0) {
                // label LABEL_852:
                return null;
            }
            if (((int)(NativeSupport.raw(8425, v691))) == 0) {
                if (Object.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (lookup == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v292 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                v303 = env;
                if (Class.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v304 = NativeSupport.raw(a1, 3, Class.class, 0);
                v306 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
                v308 = env;
                if (String.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v304, 1, String.class);
                v310 = env;
                if (MethodType.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v304, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v314 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                if (MethodHandles.Lookup.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v351 = env;
                if (self.findStatic == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v684 = NativeSupport.raw(a1, aBxes);
                v698 = v292.findStatic();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (mx.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v369 = env;
                if (Class.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v370 = NativeSupport.raw(a1, 2, Class.class, 0, v684, v314, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v374 = env;
                if (Long.TYPE == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v376 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v370[0] = v376;
                v370[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v379 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v402 = env;
                if (Object.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v403 = NativeSupport.raw(a1, 3, Object.class, 0, v370);
                v403[0] = v292;
                v403[1] = "f";
                v403[2] = v379;
                if (InternalUtil.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v691 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (InternalUtil.spreadOf == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v691 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v444 = NewGlobalRef(v691);
                v691 = sub_46EF4360ED20(a1, 8425, v444);
            }
            v175 = env;
            if (Object.class == 0) {
                // goto LABEL_859;
            }
            v263 = NativeSupport.raw(a1, 2, Object.class, 0, v88);
            if (Long.class == 0) {
                // goto LABEL_245;
            }
            if (Long.class == 0) {
                // goto LABEL_245;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_245;
            }
            v269 = Long.valueOf();
            v263[0] = v269;
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            v320 = Long.valueOf();
            v263[1] = v320;
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_245;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_245;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_245;
            }
            v339 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            if (((int)(NativeSupport.raw(8426, v691))) == 0) {
                if (Object.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (lookup == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v364 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                v384 = env;
                if (Class.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v385 = NativeSupport.raw(a1, 3, Class.class, 0);
                v387 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v385, 0, MethodHandles.Lookup.class);
                v389 = env;
                if (String.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v385, 1, String.class);
                v391 = env;
                if (MethodType.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v385, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v394 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                if (MethodHandles.Lookup.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v416 = env;
                if (self.findStatic == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v685 = NativeSupport.raw(a1, aBxes);
                v698 = v364.findStatic();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                v429 = env;
                if (Class.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v430 = NativeSupport.raw(a1, 3, Class.class, 0, v685, v394, MethodHandles.Lookup.class);
                v432 = env;
                if (Object.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v430, 0, Object.class);
                if (Long.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v436 = env;
                if (Long.TYPE == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v438 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v430[1] = v438;
                v430[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v441 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v452 = env;
                if (Object.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v453 = NativeSupport.raw(a1, 3, Object.class, 0, v430);
                v453[0] = v364;
                v453[1] = "t";
                v453[2] = v441;
                if (InternalUtil.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v691 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (InternalUtil.spreadOf == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v691 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v465 = NewGlobalRef(v691);
                v691 = sub_46EF4360ED20(a1, 8426, v465);
            }
            v175 = env;
            if (Object.class == 0) {
                // goto LABEL_859;
            }
            v467 = NativeSupport.raw(a1, 3, Object.class, 0, v263);
            v467[0] = v339;
            if (Long.class == 0) {
                // goto LABEL_245;
            }
            if (Long.class == 0) {
                // goto LABEL_245;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_245;
            }
            v473 = Long.valueOf();
            v467[1] = v473;
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            v475 = Long.valueOf();
            v467[2] = v475;
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_245;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_245;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_245;
            }
            v480 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            if (NativeSupport.hasException()) {
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
            }
            0x4719012E5316B14F = arg0;
            if (((int)(NativeSupport.raw(8429, v691))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_245;
                }
                if (lookup == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v484 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                v488 = env;
                if (Class.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v489 = NativeSupport.raw(a1, 3, Class.class, 0);
                v491 = env;
                if (MethodHandles.Lookup.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v489, 0, MethodHandles.Lookup.class);
                v493 = env;
                if (String.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v489, 1, String.class);
                v495 = env;
                if (MethodType.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v489, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v498 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                if (MethodHandles.Lookup.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v507 = env;
                if (self.findStatic == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v687 = NativeSupport.raw(a1, aBxes);
                v698 = v484.findStatic();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                v515 = env;
                if (Class.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v516 = NativeSupport.raw(a1, 4, Class.class, 0, v687, v498, MethodHandles.Lookup.class);
                v518 = env;
                if (Object.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                NativeSupport.raw(a1, v516, 0, Object.class);
                if (Float.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v522 = env;
                if (Float.TYPE == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v523 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                v516[1] = v523;
                if (Long.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v527 = env;
                if (Long.TYPE == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v529 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v516[2] = v529;
                v516[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v532 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v543 = env;
                if (Object.class == 0) {
                    v24 = NativeSupport.raw(a1);
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v544 = NativeSupport.raw(a1, 3, Object.class, 0, v516);
                v544[0] = v484;
                v544[1] = "t";
                v544[2] = v532;
                if (InternalUtil.class == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    v24 = NativeSupport.exceptionOccurred();
                    v271 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_905;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                }
                v691 = InternalUtil.invokeMethodHandle();
                v24 = NativeSupport.exceptionOccurred();
                v271 = env;
                if (Pl.class == 0) {
                    // goto LABEL_905;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_51;
                v554 = NewGlobalRef(v691);
                v691 = sub_46EF4360ED20(a1, 8429, v554);
            }
            v175 = env;
            if (Object.class == 0) {
                // goto LABEL_859;
            }
            v556 = NativeSupport.raw(a1, 4, Object.class, 0, v467);
            v556[0] = v480;
            if (Float.class == 0) {
                // goto LABEL_245;
            }
            if (Float.class == 0) {
                // goto LABEL_245;
            }
            if (Float.valueOf == 0) {
                // goto LABEL_245;
            }
            v560 = Float.valueOf();
            v556[1] = v560;
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            if (Long.class == 0) {
                // goto LABEL_245;
            }
            if (Long.class == 0) {
                // goto LABEL_245;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_245;
            }
            v566 = Long.valueOf();
            v556[2] = v566;
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            v567 = Long.valueOf();
            v556[3] = v567;
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_245;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_245;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_245;
            }
            v571 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            if (self == 0) {
                v573 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_911;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
            }
            if (wF.class == 0) {
                // goto LABEL_245;
            }
            if (self.p == 0) {
                // goto LABEL_245;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            v695 = 11235;
            v696 = wF.b ^ 0x1D42BF2FF62BFE44;
            if (((int)(NativeSupport.raw(8432, v691))) != 0) {
                // label LABEL_832:
                v175 = env;
                if (Object.class == 0) {
                    // goto LABEL_859;
                }
                v611 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_245;
                }
                if (Integer.class == 0) {
                    // goto LABEL_245;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_245;
                }
                v615 = Integer.valueOf();
                v611[0] = v615;
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                if (Long.class == 0) {
                    // goto LABEL_245;
                }
                if (Long.class == 0) {
                    // goto LABEL_245;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_245;
                }
                v619 = Long.valueOf();
                v611[1] = v619;
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_245;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_245;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_245;
                }
                v623 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                if (Integer.class == 0) {
                    // goto LABEL_245;
                }
                if (self.intValue == 0) {
                    // goto LABEL_245;
                }
                v695 = v623.intValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                if (MK.class == 0) {
                    // goto LABEL_245;
                }
                if (self.b == 0) {
                    // goto LABEL_245;
                }
                if (v692 == 0) {
                    // label LABEL_909:
                    v573 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_245;
                    // goto LABEL_911;
                }
                v692.b(v571);
                if (NativeSupport.hasException()) {
                    // goto LABEL_245;
                }
                // goto LABEL_852;
            }
            if (Object.class == 0) {
                // goto LABEL_245;
            }
            if (lookup == 0) {
                // goto LABEL_245;
            }
            v576 = Object.lookup();
            // goto LABEL_245;
            v175 = env;
            if (Class.class == 0) {
                // goto LABEL_859;
            }
            v578 = NativeSupport.raw(a1, 3, Class.class, 0);
            v175 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_859;
            }
            NativeSupport.raw(a1, v578, 0, MethodHandles.Lookup.class);
            v175 = env;
            if (String.class == 0) {
                // goto LABEL_859;
            }
            NativeSupport.raw(a1, v578, 1, String.class);
            v175 = env;
            if (MethodType.class == 0) {
                // goto LABEL_859;
            }
            NativeSupport.raw(a1, v578, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_245;
            }
            v585 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            // goto LABEL_245;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_245;
            }
            v201 = env;
            if (self.findStatic == 0) {
                // goto LABEL_908;
            }
            NativeSupport.raw(a1, "a");
            v576.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            if (Integer.class == 0) {
                // goto LABEL_245;
            }
            v573 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v175 = env;
            if (Class.class == 0) {
                // goto LABEL_859;
            }
            v594 = NativeSupport.raw(a1, 2, Class.class, 0);
            v594[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_245;
            }
            v573 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_911;
            }
            v599 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v594[1] = v599;
            if (MethodType.class == 0) {
                // goto LABEL_245;
            }
            v601 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            v175 = env;
            if (Object.class == 0) {
                // goto LABEL_859;
            }
            v603 = NativeSupport.raw(a1, 3, Object.class, 0, v594, v585);
            v603[0] = v576;
            v603[1] = "t";
            v603[2] = v601;
            if (InternalUtil.class == 0) {
                // goto LABEL_245;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_245;
            }
            v691 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_245;
            }
            v691 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_245;
            }
            v609 = NewGlobalRef(v691);
            v691 = sub_46EF4360ED20(a1, 8432, v609);
            // goto LABEL_832;
            // label LABEL_911:
            v190 = NativeSupport.raw(a1);
            // label LABEL_860:
            v271 = env;
            if ((NativeSupport.raw(a1, v190, Pl.class)) != 0) {
                // label LABEL_862:
                // goto LABEL_863;
            }
            // label LABEL_906:
            v236 = env;
            // goto LABEL_907;
            // label LABEL_905:
            NativeSupport.raw(a1);
            // goto LABEL_906;
            // goto LABEL_225;
            v97 = NativeSupport.raw(a1);
            // label LABEL_226:
            v172 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_247;
            }
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                if ((v97 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
                // goto LABEL_862;
            }
            // goto LABEL_228;
        }
        if (Object.class != 0) {
            if (lookup != 0) {
                v31 = Object.lookup();
                if (NativeSupport.hasException()) {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                } else {
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                    v39 = env;
                    if (Class.class == 0) {
                        v24 = NativeSupport.raw(a1);
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v40 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v42 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        v24 = NativeSupport.raw(a1);
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
                    v44 = env;
                    if (String.class == 0) {
                        v24 = NativeSupport.raw(a1);
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    NativeSupport.raw(a1, v40, 1, String.class);
                    v46 = env;
                    if (MethodType.class == 0) {
                        v24 = NativeSupport.raw(a1);
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    NativeSupport.raw(a1, v40, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v50 = MethodType.methodType();
                    if (wF.class == 0) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v77 = env;
                    if (self.findStatic == 0) {
                        v24 = NativeSupport.raw(a1);
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v677 = NativeSupport.raw(a1, aBxes);
                    v698 = v31.findStatic();
                    if (NativeSupport.hasException()) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                    // goto LABEL_51;
                    v105 = env;
                    if (Class.class == 0) {
                        v24 = NativeSupport.raw(a1);
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v106 = NativeSupport.raw(a1, 2, Class.class, 0, v677, v50, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v110 = env;
                    if (Long.TYPE == 0) {
                        v24 = NativeSupport.raw(a1);
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v106[0] = v113;
                    v106[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v116 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v155 = env;
                    if (Object.class == 0) {
                        v24 = NativeSupport.raw(a1);
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v156 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                    v156[0] = v31;
                    v156[1] = "f";
                    v156[2] = v116;
                    if (InternalUtil.class == 0) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v691 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v691 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        v24 = NativeSupport.exceptionOccurred();
                        v26 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_482;
                        }
                        if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                            // goto LABEL_228;
                        }
                        if ((v24 instanceof Pl) == 0) {
                            // goto LABEL_906;
                        }
                        // goto LABEL_51;
                    }
                    v272 = NewGlobalRef(v691);
                    v691 = sub_46EF4360ED20(a1, 8413, v272);
                    // goto LABEL_22;
                    v24 = NativeSupport.exceptionOccurred();
                    v26 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_482;
                    }
                    if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                        // goto LABEL_228;
                    }
                    if ((v24 instanceof Pl) == 0) {
                        // goto LABEL_906;
                    }
                }
            } else {
                v24 = NativeSupport.exceptionOccurred();
                v26 = env;
                if (Pl.class == 0) {
                    // goto LABEL_482;
                }
                if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                    // goto LABEL_228;
                }
                if ((v24 instanceof Pl) == 0) {
                    // goto LABEL_906;
                }
            }
        } else {
            v24 = NativeSupport.exceptionOccurred();
            v26 = env;
            if (Pl.class == 0) {
                // goto LABEL_482;
            }
            if ((NativeSupport.raw(a1, v24, Pl.class)) != 0) {
                // goto LABEL_228;
            }
            if ((v24 instanceof Pl) == 0) {
                // goto LABEL_906;
            }
        }
        // label LABEL_51:
        // label LABEL_863:
        if (((int)(NativeSupport.raw(8435, v691))) == 0) {
            v643 = Object.lookup();
            return null;
            v645 = new Class[3];
            v645[0] = MethodHandles.Lookup.class;
            v645[1] = String.class;
            v645[2] = MethodType.class;
            v652 = MethodType.methodType();
            return null;
            v643.findStatic();
            return null;
            v657 = new Class[3];
            v657[0] = Object.class;
            v657[1] = Long.TYPE;
            v657[2] = Long.TYPE;
            v666 = MethodType.methodType();
            v668 = new Object[3];
            v668[0] = v643;
            v668[1] = "\u00d6";
            v668[2] = v666;
            v691 = InternalUtil.invokeMethodHandle();
            v691 = InternalUtil.spreadOf();
            v674 = NewGlobalRef(v691);
            v691 = sub_46EF4360ED20(a1, 8435, v674);
        }
        v630 = new Object[3];
        v630[0] = v24;
        v635 = Long.valueOf();
        v630[1] = v635;
        v636 = Long.valueOf();
        v630[2] = v636;
        v640 = InternalUtil.invokeSpread();
        if (v640 != 0) {
            v236 = env;
            // goto LABEL_907;
        }
        // goto LABEL_875;
    }

    // native EA: 0x46ef4201bd20  (()V)
    // lift confidence: low
    public void K() {
            int v10;
            long v19;
            long v23;
            long v27;
            long v31;
            long v39;
            long v43;
            long v47;
            long v51;
            long v59;
            long v61;
            long v67;
            long v76;
            long v83;
            long v85;
            long v91;
            long v95;
            long v97;
            long v104;
            long v113;
            long v120;
            long v122;
            long v128;
            long v132;
            long v134;
            long v135;
            long v136;

        v134.m256i_i64[1] = 0x2638FD1A2B47;
        v134.m256i_i64[0] = self;
        v134.m256i_i64[0] = v134.m256i_i64[0].D;
        v134.m256i_i64[1] = wF.b ^ 0x13B7A35A60E3;
        *(v134.m256i_u64[1]) = *v134.m256i_i8;
        v134.m256i_i64[0] = v134.m256i_i64[2];
        v134.m256i_i32[4] = 2;
        v134.m256i_i64[2] = new Object[v134.m256i_u32[4]];
        if (v134.m256i_i64[2] != 0) {
            v10 = *(v134.m256i_u64[1]);
            v134.m256i_i64[1] = v134.m256i_i64[2];
            v134.m256i_i64[2] = *((v10) + 1);
            v135 = 1;
            v134.m256i_i64[3] = v135;
            if ((*((v10) + 1)) == 0) {
                // goto LABEL_75;
            }
            *((v10) + 1)[0] = /*value unresolved*/ null;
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
                // goto LABEL_75;
            }
            self.t(v134);
            if (self == 0) {
            }
            if (self.a != 0) {
                self.a.L();
                v134.m256i_i32[0] = 2976;
                v134.m256i_i64[2] = wF.b ^ 0x358F5E404BA4;
                v134.m256i_i64[1] = wF.b ^ 0x3B9FA821B4735E1A;
                if (((int)(NativeSupport.raw(8414, v132))) == 0) {
                    v59 = Object.lookup();
                    return;
                    v61 = new Class[3];
                    v61[0] = MethodHandles.Lookup.class;
                    v61[1] = String.class;
                    v61[2] = MethodType.class;
                    v67 = MethodType.methodType();
                    return;
                    v136 = v59.findStatic();
                    v76 = new Class[2];
                    v76[0] = Integer.TYPE;
                    v76[1] = Long.TYPE;
                    v83 = MethodType.methodType();
                    v85 = new Object[3];
                    v85[0] = v59;
                    v85[1] = "t";
                    v85[2] = v83;
                    v132 = InternalUtil.invokeMethodHandle();
                    v132 = InternalUtil.spreadOf();
                    v91 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 8414, v91);
                }
                v19 = new Object[2];
                v23 = Integer.valueOf();
                v19[0] = v23;
                v27 = Long.valueOf();
                v19[1] = v27;
                v31 = InternalUtil.invokeSpread();
                v134.m256i_i32[0] = v31.intValue();
                self.Y = v134.m256i_u8[0];
                v134.m256i_i64[0] = bx.U;
                self.g = v134.m256i_i64[0];
                v134.m256i_i32[0] = 599;
                v134.m256i_i64[2] = wF.b ^ 0x358F5E404BA4;
                v134.m256i_i64[1] = wF.b ^ 0x369E09FB223F57D3;
                if (((int)(NativeSupport.raw(8416, v132))) == 0) {
                    v95 = Object.lookup();
                    return;
                    v97 = new Class[3];
                    v97[0] = MethodHandles.Lookup.class;
                    v97[1] = String.class;
                    v97[2] = MethodType.class;
                    v104 = MethodType.methodType();
                    return;
                    v95.findStatic();
                    v113 = new Class[2];
                    v113[0] = Integer.TYPE;
                    v113[1] = Long.TYPE;
                    v120 = MethodType.methodType();
                    v122 = new Object[3];
                    v122[0] = v95;
                    v122[1] = "t";
                    v122[2] = v120;
                    v132 = InternalUtil.invokeMethodHandle();
                    v132 = InternalUtil.spreadOf();
                    v128 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 8416, v128);
                }
                v39 = new Object[2];
                v43 = Integer.valueOf();
                v39[0] = v43;
                v47 = Long.valueOf();
                v39[1] = v47;
                v51 = InternalUtil.invokeSpread();
                v134.m256i_i32[0] = v51.intValue();
                self.A = v134.m256i_u32[0];
            } else {
                // label LABEL_75:
            }
        }
    }

    // native EA: 0x46ef4201d880  (()La/bx;)
    // lift confidence: high
    public bx C() {
            return self.g;
    }

    // native EA: 0x46ef4201d980  (()Z)
    // lift confidence: high
    public boolean Z() {
        if (self.a != 0) {
            self.a.y();
        }
            return (self.a.y() != 0);
    }

    // native EA: 0x46ef4201db40  (()La/C0U;)
    // lift confidence: high
    public C0U s() {
        if (self.a != 0) {
            self.a.Y();
        }
            return self.a.Y();
    }

    // native EA: 0x46ef4201dd00  ((Ljava/lang/Object;)La/bx;)
    // lift confidence: low
    public bx x(Object arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x6, CallVoidMethodA x5, ExceptionCheck x671, ExceptionClear x78, ExceptionOccurred x124, GetBooleanField x1, GetIntField x1, GetObjectField x8, GetStaticLongField x1, GetStaticObjectField x145, IsInstanceOf x58, IsSameObject x2, NewGlobalRef x61, NewObjectArray x248, NewStringUTF x122, PopLocalFrame x2, Set
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef42043350  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void l(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x18, CallVoidMethodA x12, ExceptionCheck x437, ExceptionClear x229, ExceptionOccurred x292, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x76, IsInstanceOf x221, IsSameObject x1, NewGlobalRef x34, NewObjectArray x147, NewStringUTF x68, SetBooleanField x1, SetObjectArrayElement x423, SetObjectField x1, Throw x17, 
        return;
    }

    // native EA: 0x46ef4205f940  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void x(Object[] arg0) {
            byte v10;
            byte v18;
            byte v21;
            long v29;
            long v34;
            long v35;
            long v39;
            int v41;
            long v43;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v58;
            long v61;
            long v64;
            long v69;
            long v84;
            long v86;
            long v91;
            long v93;
            long v95;
            long v101;
            long v103;
            long v106;
            long v110;
            long v113;
            long v116;
            long v118;
            long v124;
            long v126;
            long v131;
            long v132;
            long v139;
            long v145;
            long v155;
            long v161;
            long v167;
            long v170;
            long v172;
            long v178;
            long v181;
            long v185;
            long v191;
            long v192;
            long v198;
            long v199;
            long v204;
            long v205;
            long v209;
            long v211;
            long v215;
            long v221;
            long v222;
            long v228;
            long v230;
            long v237;
            long v239;
            long v242;
            long v246;
            long v249;
            long v252;
            long v254;
            long v260;
            long v262;
            long v264;
            long v270;
            long v276;
            long v281;
            long v284;
            long v286;
            long v292;
            long v295;
            long v298;
            long v304;
            long v305;
            long v309;
            long v311;
            long v312;
            long v317;
            long v319;
            long v326;
            long v332;
            long v333;
            long v338;
            long v340;
            long v344;
            long v345;
            long v347;
            long v349;
            long v355;
            long v362;
            long v369;
            long v372;
            long v374;
            long v380;
            long v382;
            long v384;
            long v390;
            long v391;
            long v395;
            long v398;
            long v400;
            long v407;
            long v412;
            long v415;
            long v423;
            long v425;
            long v431;
            long v434;
            long v440;
            long v442;
            long v445;
            long v450;
            long v451;
            long v453;
            long v461;
            long v462;
            long v464;
            long v465;
            long v467;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 3) {
            // goto LABEL_5;
        }
        v10 = arg0[3] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[3] != 0) {
            arg0[3].longValue();
            if (arg0.length <= 2) {
                // goto LABEL_14;
            }
            v18 = arg0[2] instanceof Boolean;
            if (v18 == 0) {
                // goto LABEL_55;
            }
            if (arg0[2] != 0) {
                v21 = arg0[2].booleanValue();
                if (arg0.length <= 1) {
                    // goto LABEL_14;
                }
                if ((arg0[1] instanceof CP) != 0) {
                    if (arg0.length <= 0) {
                        // label LABEL_14:
                        // goto LABEL_344;
                    }
                    if (((int)(NativeSupport.raw(8518, v461))) == 0) {
                        v462 = Object.lookup();
                        return;
                        v61 = new Class[3];
                        v64 = env;
                        NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
                        v61[1] = String.class;
                        v61[2] = MethodType.class;
                        v69 = MethodType.methodType();
                        v462.findStatic();
                        v465 = new Class[2];
                        v465[0] = Long.TYPE;
                        v465[1] = Long.TYPE;
                        v84 = MethodType.methodType();
                        v86 = new Object[3];
                        v86[0] = v462;
                        v86[1] = "\u00d6";
                        v86[2] = v84;
                        v461 = InternalUtil.invokeMethodHandle();
                        v461 = InternalUtil.spreadOf();
                        v91 = NewGlobalRef(v461);
                        v461 = sub_46EF4360ED20(a1, 8518, v91);
                    }
                    v29 = new Object[2];
                    v34 = Long.valueOf();
                    v29[0] = v34;
                    v35 = Long.valueOf();
                    v29[1] = v35;
                    v39 = InternalUtil.invokeSpread();
                    v41 = v39.intValue();
                    if (v21 == 0) {
                        // label LABEL_174:
                        if (((int)(NativeSupport.raw(8534, v461))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_275;
                            }
                            if (lookup == 0) {
                                // goto LABEL_275;
                            }
                            v228 = Object.lookup();
                            // goto LABEL_275;
                            v198 = env;
                            if (Class.class == 0) {
                                // goto LABEL_328;
                            }
                            v230 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v198 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_328;
                            }
                            NativeSupport.raw(a1, v230, 0, MethodHandles.Lookup.class);
                            v198 = env;
                            if (String.class == 0) {
                                // goto LABEL_328;
                            }
                            NativeSupport.raw(a1, v230, 1, String.class);
                            v198 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_328;
                            }
                            NativeSupport.raw(a1, v230, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_275;
                            }
                            v237 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_275;
                            }
                            // goto LABEL_275;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_275;
                            }
                            v239 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_377;
                            }
                            v450 = NativeSupport.raw(a1, aBxes);
                            v462 = v228.findStatic();
                            // goto LABEL_275;
                            v198 = env;
                            if (Class.class == 0) {
                                // goto LABEL_328;
                            }
                            v242 = NativeSupport.raw(a1, 2, Class.class, 0, v450, v237);
                            if (Long.class == 0) {
                                // goto LABEL_275;
                            }
                            v246 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_380;
                            }
                            v249 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v242[0] = v249;
                            v242[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_275;
                            }
                            v252 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_275;
                            }
                            v198 = env;
                            if (Object.class == 0) {
                                // goto LABEL_328;
                            }
                            v254 = NativeSupport.raw(a1, 3, Object.class, 0, v242);
                            v254[0] = v228;
                            v254[1] = "\u00d6";
                            v254[2] = v252;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_275;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_275;
                            }
                            v461 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_275;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_275;
                            }
                            v461 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_275;
                            }
                            v260 = NewGlobalRef(v461);
                            v461 = sub_46EF4360ED20(a1, 8534, v260);
                        }
                        v198 = env;
                        if (Object.class == 0) {
                            // goto LABEL_328;
                        }
                        v199 = NativeSupport.raw(a1, 2, Object.class, 0, v442);
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_275;
                        }
                        v204 = Long.valueOf();
                        v199[0] = v204;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v205 = Long.valueOf();
                        v199[1] = v205;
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
                        v209 = InternalUtil.invokeSpread();
                        v211 = env;
                        if (NativeSupport.hasException()) {
                            // label LABEL_267:
                            v311 = NativeSupport.raw(a1);
                            // goto LABEL_329;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_275;
                        }
                        if (((int)(NativeSupport.raw(8536, v461))) != 0) {
                            // label LABEL_187:
                            v198 = env;
                            if (Object.class == 0) {
                                // goto LABEL_328;
                            }
                            v215 = NativeSupport.raw(a1, 5, Object.class, 0, v199);
                            v215[0] = v209;
                            v215[1] = arg0[0];
                            v215[2] = arg0[1];
                            if (Long.class == 0) {
                                // goto LABEL_275;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_275;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_275;
                            }
                            v221 = Long.valueOf();
                            v215[3] = v221;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_275;
                            }
                            v222 = Long.valueOf();
                            v215[4] = v222;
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
                            InternalUtil.invokeSpread();
                            v211 = env;
                            if ((NativeSupport.raw(a1)) == 0) {
                                return;
                            }
                            // goto LABEL_275;
                            // goto LABEL_267;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_275;
                        }
                        if (lookup == 0) {
                            // goto LABEL_275;
                        }
                        v347 = Object.lookup();
                        // goto LABEL_275;
                        v198 = env;
                        if (Class.class == 0) {
                            // goto LABEL_328;
                        }
                        v349 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v198 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_328;
                        }
                        NativeSupport.raw(a1, v349, 0, MethodHandles.Lookup.class);
                        v198 = env;
                        if (String.class == 0) {
                            // goto LABEL_328;
                        }
                        NativeSupport.raw(a1, v349, 1, String.class);
                        v198 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_328;
                        }
                        NativeSupport.raw(a1, v349, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_275;
                        }
                        v355 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        // goto LABEL_275;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_275;
                        }
                        v239 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_377;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v464 = v347.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_275;
                        }
                        v246 = env;
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v198 = env;
                        if (Class.class == 0) {
                            // goto LABEL_328;
                        }
                        v362 = NativeSupport.raw(a1, 5, Class.class, 0);
                        v198 = env;
                        if (Object.class == 0) {
                            // goto LABEL_328;
                        }
                        NativeSupport.raw(a1, v362, 0, Object.class);
                        v362[1] = Object.class;
                        v362[2] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        v246 = env;
                        v369 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v362[3] = v369;
                        v362[4] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_275;
                        }
                        v372 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v198 = env;
                        if (Object.class == 0) {
                            // goto LABEL_328;
                        }
                        v374 = NativeSupport.raw(a1, 3, Object.class, 0, v362, v355);
                        v374[0] = v347;
                        v374[1] = "t";
                        v374[2] = v372;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_275;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_275;
                        }
                        v461 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_275;
                        }
                        v461 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v380 = NewGlobalRef(v461);
                        v461 = sub_46EF4360ED20(a1, 8536, v380);
                        // goto LABEL_187;
                        // label LABEL_380:
                        v311 = NativeSupport.raw(a1);
                        // label LABEL_329:
                        v382 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v311, Pl.class)) != 0) {
                                // label LABEL_331:
                                if (((int)(NativeSupport.raw(8540, v461))) == 0) {
                                    v398 = Object.lookup();
                                    return;
                                    v400 = new Class[3];
                                    v400[0] = MethodHandles.Lookup.class;
                                    v400[1] = String.class;
                                    v400[2] = MethodType.class;
                                    v407 = MethodType.methodType();
                                    return;
                                    v398.findStatic();
                                    return;
                                    v412 = new Class[3];
                                    v415 = env;
                                    NativeSupport.raw(a1, v412, 0, Object.class);
                                    v412[1] = Long.TYPE;
                                    v412[2] = Long.TYPE;
                                    v423 = MethodType.methodType();
                                    v425 = new Object[3];
                                    v425[0] = v398;
                                    v425[1] = "\u00d6";
                                    v425[2] = v423;
                                    v461 = InternalUtil.invokeMethodHandle();
                                    v461 = InternalUtil.spreadOf();
                                    v431 = NewGlobalRef(v461);
                                    v461 = sub_46EF4360ED20(a1, 8540, v431);
                                }
                                v384 = new Object[3];
                                v384[0] = v311;
                                v390 = Long.valueOf();
                                v384[1] = v390;
                                v391 = Long.valueOf();
                                v384[2] = v391;
                                v395 = InternalUtil.invokeSpread();
                                if (v395 != 0) {
                                    // label LABEL_342:
                                    Throw(v395);
                                    return;
                                }
                                // goto LABEL_343;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        // label LABEL_348:
                        Throw(v311);
                        return;
                    }
                    if (((int)(NativeSupport.raw(8519, v461))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_87;
                        }
                        if (lookup == 0) {
                            // goto LABEL_87;
                        }
                        v93 = Object.lookup();
                        // goto LABEL_87;
                        v43 = env;
                        if (Class.class == 0) {
                            // goto LABEL_253;
                        }
                        v95 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v43 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_253;
                        }
                        NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
                        v43 = env;
                        if (String.class == 0) {
                            // goto LABEL_253;
                        }
                        NativeSupport.raw(a1, v95, 1, String.class);
                        v43 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_253;
                        }
                        NativeSupport.raw(a1, v95, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_87;
                        }
                        v101 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_87;
                        }
                        // goto LABEL_87;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_87;
                        }
                        v103 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_298;
                        }
                        v445 = NativeSupport.raw(a1, aBxes);
                        v464 = v93.findStatic();
                        // goto LABEL_87;
                        v43 = env;
                        if (Class.class == 0) {
                            // goto LABEL_253;
                        }
                        v106 = NativeSupport.raw(a1, 2, Class.class, 0, v445, v101);
                        if (Long.class == 0) {
                            // goto LABEL_87;
                        }
                        v110 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_382;
                        }
                        v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v106[0] = v113;
                        v106[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_87;
                        }
                        v116 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_87;
                        }
                        v43 = env;
                        if (Object.class == 0) {
                            // goto LABEL_253;
                        }
                        v118 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                        v118[0] = v93;
                        v118[1] = "\u00d6";
                        v118[2] = v116;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_87;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_87;
                        }
                        v461 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_87;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_87;
                        }
                        v461 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_87;
                        }
                        v124 = NewGlobalRef(v461);
                        v461 = sub_46EF4360ED20(a1, 8519, v124);
                    }
                    v43 = env;
                    if (Object.class == 0) {
                        // goto LABEL_253;
                    }
                    v44 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_87;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_87;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_87;
                    }
                    v49 = Long.valueOf();
                    v44[0] = v49;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    v50 = Long.valueOf();
                    v44[1] = v50;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_87;
                    }
                    v54 = InternalUtil.invokeSpread();
                    v56 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_53:
                        v58 = NativeSupport.raw(a1);
                        // goto LABEL_254;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_87;
                    }
                    if (((int)(NativeSupport.raw(8522, v461))) != 0) {
                        // goto LABEL_114;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_87;
                    }
                    if (lookup == 0) {
                        // goto LABEL_87;
                    }
                    v262 = Object.lookup();
                    // goto LABEL_87;
                    v43 = env;
                    if (Class.class == 0) {
                        // goto LABEL_253;
                    }
                    v264 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v43 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_253;
                    }
                    NativeSupport.raw(a1, v264, 0, MethodHandles.Lookup.class);
                    v43 = env;
                    if (String.class == 0) {
                        // goto LABEL_253;
                    }
                    NativeSupport.raw(a1, v264, 1, String.class);
                    v43 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_253;
                    }
                    NativeSupport.raw(a1, v264, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_87;
                    }
                    v270 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    if (wF.class == 0) {
                        // goto LABEL_87;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_87;
                    }
                    v103 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_298;
                    }
                    v451 = NativeSupport.raw(a1, aBxes);
                    v464 = v262.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    if (Priority.class == 0) {
                        // goto LABEL_87;
                    }
                    v43 = env;
                    if (Class.class == 0) {
                        // goto LABEL_253;
                    }
                    v276 = NativeSupport.raw(a1, 2, Class.class, 0, v451, v270);
                    if (Long.class == 0) {
                        // goto LABEL_87;
                    }
                    v110 = env;
                    v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v276[0] = v281;
                    v276[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_87;
                    }
                    v284 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    v43 = env;
                    if (Object.class == 0) {
                        // goto LABEL_253;
                    }
                    v286 = NativeSupport.raw(a1, 3, Object.class, 0, v276);
                    v286[0] = v262;
                    v286[1] = "f";
                    v286[2] = v284;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_87;
                    }
                    v461 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_87;
                    }
                    v461 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    v292 = NewGlobalRef(v461);
                    v461 = sub_46EF4360ED20(a1, 8522, v292);
                    // label LABEL_114:
                    v43 = env;
                    if (Object.class == 0) {
                        // goto LABEL_253;
                    }
                    v126 = NativeSupport.raw(a1, 2, Object.class, 0, v44);
                    if (Long.class == 0) {
                        // goto LABEL_87;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_87;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_87;
                    }
                    v131 = Long.valueOf();
                    v126[0] = v131;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    v132 = Long.valueOf();
                    v126[1] = v132;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_87;
                    }
                    v462 = InternalUtil.invokeSpread();
                    v56 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_53;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_87;
                    }
                    if (((int)(NativeSupport.raw(8524, v461))) != 0) {
                        // goto LABEL_158;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_87;
                    }
                    if (lookup == 0) {
                        // goto LABEL_87;
                    }
                    v464 = Object.lookup();
                    // goto LABEL_87;
                    v43 = env;
                    if (Class.class == 0) {
                        // goto LABEL_253;
                    }
                    v139 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v43 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_253;
                    }
                    NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
                    v43 = env;
                    if (String.class == 0) {
                        // goto LABEL_253;
                    }
                    NativeSupport.raw(a1, v139, 1, String.class);
                    v43 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_253;
                    }
                    NativeSupport.raw(a1, v139, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_87;
                    }
                    v145 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    if (wF.class == 0) {
                        // goto LABEL_87;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_87;
                    }
                    v103 = env;
                    NativeSupport.raw(a1, aBxes);
                    v464 = v464.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_87;
                    }
                    v110 = env;
                    v467 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v43 = env;
                    if (Class.class == 0) {
                        // goto LABEL_253;
                    }
                    v155 = NativeSupport.raw(a1, 7, Class.class, 0);
                    v43 = env;
                    if (Object.class == 0) {
                        // goto LABEL_253;
                    }
                    NativeSupport.raw(a1, v155, 0, Object.class);
                    v155[1] = Object.class;
                    v155[2] = Object.class;
                    if (Boolean.class == 0) {
                        // goto LABEL_87;
                    }
                    v110 = env;
                    v161 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v155[3] = v161;
                    v43 = env;
                    if (Object.class == 0) {
                        // goto LABEL_253;
                    }
                    NativeSupport.raw(a1, v155, 4, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_87;
                    }
                    v110 = env;
                    v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v155[5] = v167;
                    v155[6] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_87;
                    }
                    v170 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    v43 = env;
                    if (Object.class == 0) {
                        // goto LABEL_253;
                    }
                    v172 = NativeSupport.raw(a1, 3, Object.class, 0, v155, v145);
                    v172[0] = v464;
                    v172[1] = "t";
                    v172[2] = v170;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_87;
                    }
                    v461 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_87;
                    }
                    v461 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_87;
                    }
                    v178 = NewGlobalRef(v461);
                    v461 = sub_46EF4360ED20(a1, 8524, v178);
                    // label LABEL_158:
                    v43 = env;
                    v181 = NativeSupport.raw(a1, 7, Object.class, 0, v126);
                    v181[0] = v54;
                    v181[1] = v412;
                    v181[2] = arg0[1];
                    v185 = Boolean.valueOf();
                    v181[3] = v185;
                    v43 = env;
                    NativeSupport.raw(a1, v181, 4, v462);
                    v191 = Long.valueOf();
                    v181[5] = v191;
                    v192 = Long.valueOf();
                    v181[6] = v192;
                    InternalUtil.invokeSpread();
                    v56 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_53;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v41 == 0) {
                            return;
                        }
                        // goto LABEL_174;
                    }
                    // goto LABEL_87;
                    // goto LABEL_253;
                    // label LABEL_87:
                    v58 = NativeSupport.exceptionOccurred();
                    // goto LABEL_254;
                    // label LABEL_253:
                    v58 = NativeSupport.raw(a1);
                    // goto LABEL_254;
                    // goto LABEL_382;
                    // label LABEL_298:
                    v58 = NativeSupport.raw(a1);
                    // goto LABEL_254;
                    // label LABEL_382:
                    v58 = NativeSupport.raw(a1);
                    // label LABEL_254:
                    v295 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_348;
                    }
                    if ((NativeSupport.raw(a1, v58, Pl.class)) == 0) {
                        v312 = env;
                        // goto LABEL_270;
                    }
                    if (((int)(NativeSupport.raw(8532, v461))) != 0) {
                        // goto LABEL_257;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_275;
                    }
                    if (lookup == 0) {
                        // goto LABEL_275;
                    }
                    v317 = Object.lookup();
                    // goto LABEL_275;
                    v198 = env;
                    if (Class.class == 0) {
                        // goto LABEL_328;
                    }
                    v319 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v198 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_328;
                    }
                    NativeSupport.raw(a1, v319, 0, MethodHandles.Lookup.class);
                    v198 = env;
                    if (String.class == 0) {
                        // goto LABEL_328;
                    }
                    NativeSupport.raw(a1, v319, 1, String.class);
                    v198 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_328;
                    }
                    NativeSupport.raw(a1, v319, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_275;
                    }
                    v326 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    // goto LABEL_275;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_275;
                    }
                    v239 = env;
                    v453 = NativeSupport.raw(a1, aBxes);
                    v317.findStatic();
                    if (Pl.class == 0) {
                        v395 = NativeSupport.exceptionOccurred();
                        // goto LABEL_342;
                    }
                    v332 = env;
                    v333 = NativeSupport.raw(a1, 3, Class.class, 0, v453, v326);
                    v332 = env;
                    NativeSupport.raw(a1, v333, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_294;
                    }
                    v338 = env;
                    if (Long.TYPE == 0) {
                        v345 = NativeSupport.raw(a1);
                        // goto LABEL_392;
                    }
                    v340 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v333[1] = v340;
                    v333[2] = Long.TYPE;
                    // label LABEL_294:
                    // label LABEL_392:
                    v312 = env;
                    // label LABEL_270:
                    if ((NativeSupport.raw(a1, v345, Pl.class)) != 0) {
                        // goto LABEL_331;
                    }
                    // goto LABEL_348;
                    v332 = env;
                    v434 = NativeSupport.raw(a1, 3, Object.class, 0, v333);
                    v434[0] = v317;
                    v434[1] = "\u00d6";
                    v434[2] = v344;
                    v461 = InternalUtil.invokeMethodHandle();
                    v461 = InternalUtil.spreadOf();
                    v440 = NewGlobalRef(v461);
                    v461 = sub_46EF4360ED20(a1, 8532, v440);
                    // label LABEL_257:
                    v198 = env;
                    v298 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v298[0] = v345;
                    if (Long.class == 0) {
                        // goto LABEL_275;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_275;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_275;
                    }
                    v304 = Long.valueOf();
                    v298[1] = v304;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    v305 = Long.valueOf();
                    v298[2] = v305;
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
                    v309 = InternalUtil.invokeSpread();
                    v211 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_267;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_275;
                    }
                    if (v309 != 0) {
                        Throw(v309);
                        // goto LABEL_275;
                    }
                    v246 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_275;
                    // goto LABEL_380;
                    // label LABEL_328:
                    v311 = NativeSupport.raw(a1);
                    // goto LABEL_329;
                    // goto LABEL_294;
                    v345 = NativeSupport.raw(a1);
                    // goto LABEL_392;
                    // label LABEL_275:
                    v311 = NativeSupport.exceptionOccurred();
                    // goto LABEL_329;
                    // label LABEL_377:
                    v311 = NativeSupport.raw(a1);
                    // goto LABEL_329;
                }
                // label LABEL_55:
                // goto LABEL_344;
            }
        }
        // label LABEL_343:
        // label LABEL_344:
    }

    // native EA: 0x46ef42064770  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void H(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v12;
            long v15;
            long v19;
            long v24;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v45;
            long v49;
            long v54;
            long v55;
            long v59;
            long v64;
            long v69;
            long v70;
            long v74;
            long v83;
            long v85;
            long v88;
            long v93;
            long v99;
            long v106;
            long v109;
            long v111;
            long v117;
            long v120;
            long v123;
            long v128;
            long v134;
            long v137;
            long v150;
            long v152;
            long v156;
            long v158;
            long v160;
            long v166;
            long v171;
            long v179;
            long v181;
            long v187;
            long v194;
            long v195;
            long v196;
            long v198;
            long v200;
            long v201;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_84:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_84;
        }
        if (arg0[0] == 0) {
            // goto LABEL_86;
        }
        v15 = arg0[0].longValue();
        v19 = wF.b ^ v15;
        return;
        v24 = Long.valueOf(v19 ^ 0xEA6E1E15912);
        // [invalid target] v19 ^ 0xEA6E1E15912[0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // goto LABEL_86;
        }
        arg0[1][0] = /*value unresolved*/ null;
        v201 = wF.Q(arg0[1]);
        v31 = new lz();
        if (v31 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(8543, v194))) == 0) {
            v83 = Object.lookup();
            return;
            v85 = new Class[3];
            v88 = env;
            NativeSupport.raw(a1, v85, 0, MethodHandles.Lookup.class);
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v93 = MethodType.methodType();
            v195 = v83.findStatic();
            return;
            v99 = new Class[3];
            v99[0] = Object.class;
            v106 = GetStaticObjectField(Long.class);
            v99[1] = v106;
            v99[2] = Long.TYPE;
            v109 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v83;
            v111[1] = "\u00d6";
            v111[2] = v109;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 8543, v117);
        }
        v33 = new Object[3];
        v33[0] = arg0[1];
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8545, v194))) == 0) {
            v196 = Object.lookup();
            return;
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v128 = MethodType.methodType();
            v200 = v196.findStatic();
            v134 = new Class[5];
            v134[0] = Object.class;
            v137 = env;
            NativeSupport.raw(a1, v134, 1, Object.class);
            v134[2] = Double.TYPE;
            v134[3] = Long.TYPE;
            v134[4] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v196;
            v152[1] = "t";
            v152[2] = v150;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 8545, v156);
        }
        v45 = new Object[5];
        v45[0] = v43;
        v45[1] = v201;
        v49 = Double.valueOf();
        v45[2] = v49;
        v54 = Long.valueOf();
        v45[3] = v54;
        v55 = Long.valueOf();
        v45[4] = v55;
        v59 = InternalUtil.invokeSpread();
        v198 = 0;
        if (v31 == 0) {
            // goto LABEL_86;
        }
        super.<init>(v59, v201, arg0[1], stack[5]);
        if (((int)(NativeSupport.raw(8546, v194))) == 0) {
            v158 = Object.lookup();
            return;
            v160 = new Class[3];
            v160[0] = MethodHandles.Lookup.class;
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v166 = MethodType.methodType();
            return;
            v196 = v158.findStatic();
            return;
            v171 = new Class[2];
            v171[0] = Long.TYPE;
            v171[1] = Long.TYPE;
            v179 = MethodType.methodType();
            v181 = new Object[3];
            v181[0] = v158;
            v181[1] = "\u00d6";
            v181[2] = v179;
            v194 = InternalUtil.invokeMethodHandle();
            v194 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v194);
            v194 = sub_46EF4360ED20(a1, 8546, v187);
        }
        v64 = new Object[2];
        v69 = Long.valueOf();
        v64[0] = v69;
        v70 = Long.valueOf();
        v64[1] = v70;
        v74 = InternalUtil.invokeSpread();
        if ((Lf.S()) == 0) {
            // label LABEL_86:
            // goto LABEL_87;
        }
        if ((Lf.S().O(v31)) == 0) {
            // goto LABEL_173;
        }
        if (v74 != 0) {
            return;
        }
        // label LABEL_173:
        // label LABEL_87:
    }

    // native EA: 0x46ef42066b50  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void U(Object[] arg0) {
            byte v7;
            long v10;
            byte v19;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v42;
            long v54;
            long v56;
            long v59;
            long v65;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v89;
            long v90;
            long v91;
            long v92;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_14:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_49;
        }
        v10 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_50;
        }
        v19 = arg0[1] instanceof wX;
        if (v19 == 0) {
            // label LABEL_50:
            return;
        }
        v25 = v10 ^ wF.b;
        if (((int)(NativeSupport.raw(8550, v90))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v59 = env;
            NativeSupport.raw(a1, v56, 0, MethodHandles.Lookup.class);
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v65 = MethodType.methodType();
            v89 = v54.findStatic();
            return;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00d6";
            v79[2] = v77;
            v90 = InternalUtil.invokeMethodHandle();
            v90 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(a1, 8550, v85);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        return;
        v42 = Long.valueOf(v25 ^ 0x166901100027);
        // [invalid target] v25 ^ 0x166901100027[0] = /*value unresolved*/ null;
        if (arg0[1] == 0) {
            // label LABEL_49:
            // goto LABEL_50;
        }
        arg0[1][0] = /*value unresolved*/ null;
        v92 = eK.i(arg0[1]);
        if (v37 != 0) {
            v91 = v37.j(v92);
            return;
        }
        // goto LABEL_49;
    }

    // native EA: 0x46ef42067a20  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void y(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallObjectMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x1, CallVoidMethodA x1, ExceptionCheck x196, ExceptionClear x16, ExceptionOccurred x30, GetArrayLength x3, GetObjectArrayElement x3, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x39, IsInstanceOf x13, NewGlobalRef x18, NewObjectArray x72, NewStringUTF x36, SetObjectArrayElement x211,
        return;
    }

    // native EA: 0x46ef420726d0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean j(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v44;
            long v50;
            long v51;
            long v55;
            long v57;
            long v63;
            long v64;
            long v68;
            long v74;
            long v76;
            long v83;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v110;
            long v111;
            long v114;
            long v115;
            long v117;
            long v118;
            long v125;
            long v127;
            long v131;
            long v135;
            long v138;
            long v141;
            long v143;
            long v149;
            long v151;
            long v153;
            long v160;
            long v165;
            long v170;
            long v174;
            long v176;
            long v182;
            long v184;
            long v186;
            long v189;
            long v193;
            long v199;
            long v205;
            long v208;
            long v210;
            long v216;
            long v218;
            long v220;
            long v222;
            long v227;
            long v228;
            long v232;
            long v233;
            long v237;
            long v239;
            long v246;
            long v251;
            long v260;
            long v262;
            long v268;
            long v270;
            long v272;
            long v278;
            long v283;
            long v291;
            long v293;
            long v299;
            long v301;
            long v306;
            long v307;
            long v310;
            long v317;
            long v329;
            long v337;
            long v343;
            long v345;
            long v347;
            long v355;
            long v361;
            long v367;
            long v371;
            long v375;
            long v377;
            long v381;
            long v384;
            long v386;
            long v388;
            long v395;
            long v400;
            long v410;
            long v412;
            long v416;
            long v418;
            long v423;
            long v424;
            long v428;
            long v431;
            long v433;
            long v434;
            long v441;
            long v443;
            long v447;
            long v451;
            long v453;
            long v456;
            long v458;
            long v464;
            long v466;
            long v467;
            long v473;
            long v474;
            long v478;
            long v481;
            long v483;
            long v490;
            long v498;
            long v504;
            long v507;
            long v509;
            long v515;
            long v523;
            long v525;
            long v527;
            long v533;
            long v534;
            long v538;
            long v546;
            long v548;
            long v550;
            long v553;
            long v555;
            long v556;
            long v559;
            long v563;
            long v565;
            long v571;
            long v572;
            long v577;
            long v579;
            long v582;
            long v584;
            long v590;
            byte v591;
            long v592;
            long v596;
            long v598;
            long v605;
            long v610;
            long v619;
            long v621;
            long v627;
            long v629;
            long v634;
            long v635;
            long v639;
            long v640;
            long v642;
            long v648;
            long v649;
            long v653;
            long v655;
            long v660;
            long v661;
            long v663;
            long v672;
            long v674;
            long v682;
            long v683;
            Object[] v684 = new Object[3];
            long v686;
            long v687;
            long v689;
            long v690;
            long v691;

        if (arg0 == 0) {
            // goto LABEL_205;
        }
        if (arg0.length <= 0) {
            // goto LABEL_206;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_206;
        }
        if (arg0[0] == 0) {
            // label LABEL_205:
            // label LABEL_206:
            // goto LABEL_207;
        }
        v11 = arg0[0].longValue();
        v15 = wF.b ^ v11;
        if (((int)(NativeSupport.raw(8590, v682))) == 0) {
            v74 = Object.lookup();
            return false;
            v76 = new Class[3];
            v76[0] = MethodHandles.Lookup.class;
            v76[1] = String.class;
            v76[2] = MethodType.class;
            v83 = MethodType.methodType();
            v74.findStatic();
            v91 = new Class[2];
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v74;
            v102[1] = "\u00d6";
            v102[2] = v100;
            v682 = InternalUtil.invokeMethodHandle();
            v682 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v682);
            v682 = sub_46EF4360ED20(a1, 8590, v108);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v683 = v27.intValue();
        v687 = v683;
        if (((int)(NativeSupport.raw(8592, v682))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_98;
            }
            if (lookup == 0) {
                // goto LABEL_98;
            }
            v110 = Object.lookup();
            // goto LABEL_98;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_185;
            }
            v118 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v118, 0, MethodHandles.Lookup.class);
            v117 = env;
            if (String.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v118, 1, String.class);
            v117 = env;
            if (MethodType.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v118, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_98;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            // goto LABEL_98;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_98;
            }
            v127 = env;
            if (self.findStatic == 0) {
                // goto LABEL_186;
            }
            v660 = NativeSupport.raw(a1, aBxes);
            v686 = v110.findStatic();
            // goto LABEL_98;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_185;
            }
            v131 = NativeSupport.raw(a1, 2, Class.class, 0, v660, v125);
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            v135 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_187;
            }
            v138 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v131[0] = v138;
            v131[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_98;
            }
            v141 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            v143 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
            v143[0] = v110;
            v143[1] = "f";
            v143[2] = v141;
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_98;
            }
            v682 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_98;
            }
            v682 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v149 = NewGlobalRef(v682);
            v682 = sub_46EF4360ED20(a1, 8592, v149);
        }
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_104;
        }
        v31 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_190;
        }
        v37 = Long.valueOf();
        v31[0] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        v38 = Long.valueOf();
        v31[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_190;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_190;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_190;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (((int)(NativeSupport.raw(8594, v682))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_98;
            }
            if (lookup == 0) {
                // goto LABEL_98;
            }
            v151 = Object.lookup();
            // goto LABEL_98;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_185;
            }
            v153 = NativeSupport.raw(a1, 3, Class.class, 0);
            v117 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v153, 0, MethodHandles.Lookup.class);
            v117 = env;
            if (String.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v153, 1, String.class);
            v117 = env;
            if (MethodType.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v153, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_98;
            }
            v160 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            // goto LABEL_98;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_98;
            }
            v127 = env;
            if (self.findStatic == 0) {
                // goto LABEL_186;
            }
            v661 = NativeSupport.raw(a1, aBxes);
            v151.findStatic();
            // goto LABEL_98;
            v117 = env;
            if (Class.class == 0) {
                // goto LABEL_185;
            }
            v165 = NativeSupport.raw(a1, 3, Class.class, 0, v661, v160);
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            NativeSupport.raw(a1, v165, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_98;
            }
            v135 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_187;
            }
            v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v165[1] = v170;
            v165[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_98;
            }
            v174 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v117 = env;
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            v176 = NativeSupport.raw(a1, 3, Object.class, 0, v165);
            v176[0] = v151;
            v176[1] = "t";
            v176[2] = v174;
            if (InternalUtil.class == 0) {
                // goto LABEL_98;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_98;
            }
            v682 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_98;
            }
            v682 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            v182 = NewGlobalRef(v682);
            v682 = sub_46EF4360ED20(a1, 8594, v182);
        }
        v30 = env;
        if (Object.class == 0) {
            // goto LABEL_104;
        }
        v44 = NativeSupport.raw(a1, 3, Object.class, 0, v31);
        v44[0] = v42;
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.class == 0) {
            // goto LABEL_190;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_190;
        }
        v50 = Long.valueOf();
        v44[1] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        v51 = Long.valueOf();
        v44[2] = v51;
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_190;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_190;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_190;
        }
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (((int)(NativeSupport.raw(8597, v682))) != 0) {
            // goto LABEL_49;
        }
        if (Object.class == 0) {
            // goto LABEL_98;
        }
        if (lookup == 0) {
            // goto LABEL_98;
        }
        v184 = Object.lookup();
        // goto LABEL_98;
        v117 = env;
        if (Class.class == 0) {
            // goto LABEL_185;
        }
        v186 = NativeSupport.raw(a1, 3, Class.class, 0);
        v117 = env;
        // label LABEL_185:
        v111 = NativeSupport.raw(a1);
        // goto LABEL_99;
        NativeSupport.raw(a1, v186, 2, v189);
        if (methodType == 0) {
            // goto LABEL_98;
        }
        v193 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        // goto LABEL_98;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_98;
        }
        v127 = env;
        if (self.findStatic == 0) {
            // label LABEL_186:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v663 = NativeSupport.raw(a1, aBxes);
        v686 = v184.findStatic();
        // goto LABEL_98;
        v117 = env;
        if (Class.class == 0) {
            // goto LABEL_185;
        }
        v199 = NativeSupport.raw(a1, 3, Class.class, 0, v663, v193);
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_185;
        }
        NativeSupport.raw(a1, v199, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_98;
        }
        v135 = env;
        if (Long.TYPE == 0) {
            // label LABEL_187:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v199[1] = v205;
        v199[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_98;
        }
        v208 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        v117 = env;
        if (Object.class == 0) {
            // goto LABEL_185;
        }
        v210 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
        v210[0] = v184;
        v210[1] = "t";
        v210[2] = v208;
        if (InternalUtil.class == 0) {
            // goto LABEL_98;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_98;
        }
        v682 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_98;
        }
        v682 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        v216 = NewGlobalRef(v682);
        v682 = sub_46EF4360ED20(a1, 8597, v216);
        // label LABEL_49:
        v30 = env;
        v57 = NativeSupport.raw(a1, 3, Object.class, 0, v44);
        v57[0] = v55;
        v63 = Long.valueOf();
        v57[1] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        v64 = Long.valueOf();
        v57[2] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_98;
        }
        v68 = InternalUtil.invokeSpread();
        v686 = v15 ^ 0x40C090BF4CBE;
        v683 = self.G(v68, v68);
        if ((((int)v687) != 0) || (((int)v683) != 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(8600, v682))) == 0) {
            v270 = Object.lookup();
            return false;
            v272 = new Class[3];
            v272[0] = MethodHandles.Lookup.class;
            v272[1] = String.class;
            v272[2] = MethodType.class;
            v278 = MethodType.methodType();
            return false;
            v687 = v270.findStatic();
            return false;
            v283 = new Class[2];
            v283[0] = Long.TYPE;
            v283[1] = Long.TYPE;
            v291 = MethodType.methodType();
            v293 = new Object[3];
            v293[0] = v270;
            v293[1] = "\u00d6";
            v293[2] = v291;
            v682 = InternalUtil.invokeMethodHandle();
            v682 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v682);
            v682 = sub_46EF4360ED20(a1, 8600, v299);
        }
        v301 = new Object[2];
        v306 = Long.valueOf();
        v301[0] = v306;
        v307 = Long.valueOf();
        v301[1] = v307;
        v310 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8602, v682))) == 0) {
            v690 = Object.lookup();
            v317 = new Class[1];
            v317[0] = Object.class;
            v689 = MethodType.methodType();
            v329 = new Class[2];
            v329[0] = Long.TYPE;
            v329[1] = Pg.class;
            v337 = MethodType.methodType();
            v691 = MethodHandleNatives.linkMethodHandleConstant();
            v343 = new Class[1];
            v343[0] = Pg.class;
            v345 = MethodType.methodType();
            return false;
            v347 = new Class[6];
            v347[0] = MethodHandles.Lookup.class;
            v347[1] = String.class;
            v347[2] = MethodType.class;
            v347[3] = MethodType.class;
            v347[4] = MethodHandle.class;
            v347[5] = MethodType.class;
            v355 = MethodType.methodType();
            return false;
            v690 = v690.findStatic();
            return false;
            v361 = new Class[2];
            v361[0] = wF.class;
            v361[1] = Long.TYPE;
            v367 = MethodType.methodType();
            v371 = new Object[6];
            v371[0] = v690;
            v371[1] = "test";
            v371[2] = v367;
            v371[3] = v689;
            v371[4] = v691;
            v371[5] = v345;
            v682 = InternalUtil.invokeMethodHandle();
            v682 = InternalUtil.spreadOf();
            v375 = NewGlobalRef(v682);
            v682 = sub_46EF4360ED20(a1, 8602, v375);
        }
        v377 = new Object[2];
        v377[0] = self;
        v381 = Long.valueOf();
        v377[1] = v381;
        v384 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8603, v682))) == 0) {
            v386 = Object.lookup();
            return false;
            v388 = new Class[3];
            v388[0] = MethodHandles.Lookup.class;
            v388[1] = String.class;
            v388[2] = MethodType.class;
            v395 = MethodType.methodType();
            return false;
            v686 = v386.findStatic();
            return false;
            v400 = new Class[4];
            v400[0] = Object.class;
            v400[1] = Object.class;
            v400[2] = Long.TYPE;
            v400[3] = Long.TYPE;
            v410 = MethodType.methodType();
            v412 = new Object[3];
            v412[0] = v386;
            v412[1] = "t";
            v412[2] = v410;
            v682 = InternalUtil.invokeMethodHandle();
            v682 = InternalUtil.spreadOf();
            v416 = NewGlobalRef(v682);
            v682 = sub_46EF4360ED20(a1, 8603, v416);
        }
        v418 = new Object[4];
        v418[0] = v310;
        v418[1] = v384;
        v423 = Long.valueOf();
        v418[2] = v423;
        v424 = Long.valueOf();
        v418[3] = v424;
        v428 = InternalUtil.invokeSpread();
        if ((v428 instanceof C01) == 0) {
            // goto LABEL_572;
        }
        if (v428 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(8605, v682))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_445;
            }
            if (lookup == 0) {
                // goto LABEL_445;
            }
            v431 = Object.lookup();
            // goto LABEL_445;
            v433 = env;
            if (Class.class == 0) {
                // goto LABEL_450;
            }
            v434 = NativeSupport.raw(a1, 3, Class.class, 0);
            v433 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_450;
            }
            NativeSupport.raw(a1, v434, 0, MethodHandles.Lookup.class);
            v433 = env;
            if (String.class == 0) {
                // goto LABEL_450;
            }
            NativeSupport.raw(a1, v434, 1, String.class);
            v433 = env;
            if (MethodType.class == 0) {
                // goto LABEL_450;
            }
            NativeSupport.raw(a1, v434, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_445;
            }
            v441 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_445;
            }
            // goto LABEL_445;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_445;
            }
            v443 = env;
            if (self.findStatic == 0) {
                // goto LABEL_448;
            }
            v672 = NativeSupport.raw(a1, aBxes);
            v686 = v431.findStatic();
            // goto LABEL_445;
            v433 = env;
            if (Class.class == 0) {
                // goto LABEL_450;
            }
            v447 = NativeSupport.raw(a1, 2, Class.class, 0, v672, v441);
            if (Long.class == 0) {
                // goto LABEL_445;
            }
            v451 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_449;
            }
            v453 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v447[0] = v453;
            v447[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_445;
            }
            v456 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_445;
            }
            v433 = env;
            if (Object.class == 0) {
                // goto LABEL_450;
            }
            v458 = NativeSupport.raw(a1, 3, Object.class, 0, v447);
            v458[0] = v431;
            v458[1] = "\u00d6";
            v458[2] = v456;
            if (InternalUtil.class == 0) {
                // goto LABEL_445;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_445;
            }
            v682 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_445;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_445;
            }
            v682 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_445;
            }
            v464 = NewGlobalRef(v682);
            v682 = sub_46EF4360ED20(a1, 8605, v464);
        }
        v466 = env;
        if (Object.class == 0) {
            // goto LABEL_486;
        }
        v467 = NativeSupport.raw(a1, 2, Object.class, 0, v418);
        if (Long.class == 0) {
            // goto LABEL_491;
        }
        if (Long.class == 0) {
            // goto LABEL_491;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_491;
        }
        v473 = Long.valueOf();
        v467[0] = v473;
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        v474 = Long.valueOf();
        v467[1] = v474;
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_491;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_491;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_491;
        }
        v478 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_488:
            v548 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v546 = NativeSupport.raw(a1);
                // goto LABEL_492;
            }
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_491:
            v546 = NativeSupport.exceptionOccurred();
            // goto LABEL_492;
        }
        if (((int)(NativeSupport.raw(8608, v682))) != 0) {
            // goto LABEL_456;
        }
        if (Object.class == 0) {
            // goto LABEL_491;
        }
        if (lookup == 0) {
            // goto LABEL_491;
        }
        v481 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        // goto LABEL_491;
        v466 = env;
        if (Class.class == 0) {
            // goto LABEL_486;
        }
        v483 = NativeSupport.raw(a1, 3, Class.class, 0);
        v433 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_450;
        }
        NativeSupport.raw(a1, v483, 0, MethodHandles.Lookup.class);
        v433 = env;
        if (String.class == 0) {
            // goto LABEL_450;
        }
        NativeSupport.raw(a1, v483, 1, String.class);
        v433 = env;
        if (MethodType.class == 0) {
            // goto LABEL_450;
        }
        NativeSupport.raw(a1, v483, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_445;
        }
        v490 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        // goto LABEL_445;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_445;
        }
        v443 = env;
        NativeSupport.raw(a1, aBxes);
        v481.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        if (Integer.class == 0) {
            // goto LABEL_445;
        }
        v451 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_449;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v433 = env;
        if (Class.class == 0) {
            // goto LABEL_450;
        }
        v498 = NativeSupport.raw(a1, 3, Class.class, 0);
        v433 = env;
        if (Object.class == 0) {
            // goto LABEL_450;
        }
        NativeSupport.raw(a1, v498, 0, Object.class);
        v451 = env;
        v504 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v498[1] = v504;
        v498[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_445;
        }
        v507 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        v433 = env;
        v509 = NativeSupport.raw(a1, 3, Object.class, 0, v498, v490);
        v509[0] = v481;
        v509[1] = "t";
        v509[2] = v507;
        if (InternalUtil.class == 0) {
            // goto LABEL_445;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_445;
        }
        v682 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_445;
        }
        v682 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_445;
        }
        v525 = NewGlobalRef(v682);
        v682 = sub_46EF4360ED20(a1, 8608, v525);
        // label LABEL_456:
        v466 = env;
        v527 = NativeSupport.raw(a1, 3, Object.class, 0, v467);
        v527[0] = v428;
        if (Long.class == 0) {
            // goto LABEL_491;
        }
        if (Long.class == 0) {
            // goto LABEL_491;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_491;
        }
        v533 = Long.valueOf();
        v527[1] = v533;
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        v534 = Long.valueOf();
        v527[2] = v534;
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_491;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_491;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_491;
        }
        v538 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (Integer.class == 0) {
            // goto LABEL_491;
        }
        if (self.intValue == 0) {
            // goto LABEL_491;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (CFG.class == 0) {
            // goto LABEL_491;
        }
        if (CFG.class == 0) {
            // goto LABEL_491;
        }
        v466 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_491;
        }
        if (NR.class == 0) {
            // goto LABEL_491;
        }
        if (self.w == 0) {
            // goto LABEL_491;
        }
        if ((NativeSupport.raw(a1, CFG.class, CFG.Q, stack)) != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_491;
            }
            if (self.d == 0) {
                // goto LABEL_491;
            }
            if ((NativeSupport.raw(a1, CFG.class, CFG.Q, stack).w(0)) != 0) {
                if (NativeSupport.hasException()) {
                    // goto LABEL_491;
                }
                if (jE.class == 0) {
                    // goto LABEL_491;
                }
                if (self.W == 0) {
                    // goto LABEL_491;
                }
                if (v478 != 0) {
                    v683 = v478.W(NativeSupport.raw(a1, CFG.class, CFG.Q, stack).w(0).d());
                    return false;
                    // goto LABEL_491;
                }
            }
        }
        // goto LABEL_488;
        // label LABEL_486:
        v546 = NativeSupport.raw(a1);
        // label LABEL_492:
        v550 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_528;
        }
        if ((NativeSupport.raw(a1, v546, Pl.class)) == 0) {
            v591 = v546 instanceof Pl;
            // goto LABEL_596;
        }
        // label LABEL_494:
        if (((int)(NativeSupport.raw(8611, v682))) != 0) {
            // goto LABEL_575;
        }
        if (Object.class == 0) {
            // goto LABEL_592;
        }
        if (lookup == 0) {
            // goto LABEL_592;
        }
        v553 = Object.lookup();
        // goto LABEL_592;
        v555 = env;
        if (Class.class == 0) {
            // goto LABEL_589;
        }
        v556 = NativeSupport.raw(a1, 3, Class.class, 0);
        v555 = env;
        // label LABEL_589:
        v592 = NativeSupport.raw(a1);
        // goto LABEL_594;
        NativeSupport.raw(a1, v556, 2, v559);
        if (methodType == 0) {
            // goto LABEL_592;
        }
        v563 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_592;
        }
        // goto LABEL_592;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_592;
        }
        v565 = env;
        if (self.findStatic == 0) {
            v592 = NativeSupport.raw(a1);
            // goto LABEL_594;
        }
        v674 = NativeSupport.raw(a1, aBxes);
        v553.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_592;
        }
        v571 = env;
        v572 = NativeSupport.raw(a1, 3, Class.class, 0, v674, v563);
        v571 = env;
        NativeSupport.raw(a1, v572, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_522;
        }
        v577 = env;
        if (Long.TYPE == 0) {
            v590 = NativeSupport.raw(a1);
            // goto LABEL_530;
        }
        v579 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v572[1] = v579;
        v572[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_522;
        }
        v582 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_522;
        }
        v571 = env;
        v584 = NativeSupport.raw(a1, 3, Object.class, 0, v572);
        v584[0] = v553;
        v584[1] = "\u00d6";
        v584[2] = v582;
        // label LABEL_522:
        v590 = NativeSupport.exceptionOccurred();
        // label LABEL_530:
        if ((v590 instanceof Pl) == 0) {
            v233 = env;
            // goto LABEL_600;
        }
        // goto LABEL_532;
        v640 = NewGlobalRef(v682);
        v682 = sub_46EF4360ED20(a1, 8611, v640);
        // label LABEL_575:
        v555 = env;
        v642 = NativeSupport.raw(a1, 3, Object.class, 0);
        v642[0] = v590;
        v648 = Long.valueOf();
        v642[1] = v648;
        v649 = Long.valueOf();
        v642[2] = v649;
        v653 = InternalUtil.invokeSpread();
        if (v653 != 0) {
            Throw();
        } else {
            v655 = env;
            if (NullPointerException.class == 0) {
                v592 = NativeSupport.raw(a1);
                // label LABEL_594:
                v220 = env;
                v591 = NativeSupport.raw(a1, v592, Pl.class);
                // label LABEL_596:
                if (v591 != 0) {
                    // label LABEL_597:
                    // label LABEL_532:
                    if (((int)(NativeSupport.raw(8613, v682))) == 0) {
                        v596 = Object.lookup();
                        return false;
                        v598 = new Class[3];
                        v598[0] = MethodHandles.Lookup.class;
                        v598[1] = String.class;
                        v598[2] = MethodType.class;
                        v605 = MethodType.methodType();
                        return false;
                        v596.findStatic();
                        return false;
                        v610 = new Class[3];
                        v610[0] = Object.class;
                        v610[1] = Long.TYPE;
                        v610[2] = Long.TYPE;
                        v619 = MethodType.methodType();
                        v621 = new Object[3];
                        v621[0] = v596;
                        v621[1] = "\u00d6";
                        v621[2] = v619;
                        v682 = InternalUtil.invokeMethodHandle();
                        v682 = InternalUtil.spreadOf();
                        v627 = NewGlobalRef(v682);
                        v682 = sub_46EF4360ED20(a1, 8613, v627);
                    }
                    v629 = new Object[3];
                    v629[0] = v592;
                    v634 = Long.valueOf();
                    v629[1] = v634;
                    v635 = Long.valueOf();
                    v629[2] = v635;
                    v639 = InternalUtil.invokeSpread();
                    if (v639 == 0) {
                        // label LABEL_572:
                        // label LABEL_207:
                        return false;
                    }
                    // goto LABEL_204;
                }
                // label LABEL_599:
                v233 = env;
                // goto LABEL_600;
                // label LABEL_598:
                NativeSupport.raw(a1);
                // goto LABEL_599;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_592:
        v592 = NativeSupport.exceptionOccurred();
        // goto LABEL_594;
        // goto LABEL_589;
        v590 = NativeSupport.raw(a1);
        // goto LABEL_530;
        NativeSupport.exceptionOccurred();
        // label LABEL_528:
        // goto LABEL_599;
        // label LABEL_450:
        v515 = NativeSupport.raw(a1);
        // goto LABEL_451;
        // label LABEL_449:
        v515 = NativeSupport.raw(a1);
        // goto LABEL_451;
        // label LABEL_445:
        v515 = NativeSupport.exceptionOccurred();
        // label LABEL_451:
        v523 = env;
        if ((NativeSupport.raw(a1, v515, Pl.class)) == 0) {
            if ((v515 instanceof Pl) == 0) {
                // goto LABEL_103;
            }
            // goto LABEL_597;
        }
        // goto LABEL_494;
        NativeSupport.raw(a1);
        // label LABEL_103:
        Throw(v515);
        return false;
        // label LABEL_448:
        v515 = NativeSupport.raw(a1);
        // goto LABEL_451;
        // goto LABEL_98;
        v218 = env;
        if (NullPointerException.class == 0) {
            v115 = NativeSupport.raw(a1);
            // goto LABEL_191;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_190;
        // label LABEL_98:
        v111 = NativeSupport.exceptionOccurred();
        // label LABEL_99:
        v114 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
            // goto LABEL_103;
        }
        // goto LABEL_193;
        // label LABEL_190:
        v115 = NativeSupport.exceptionOccurred();
        // goto LABEL_191;
        // label LABEL_104:
        v115 = NativeSupport.raw(a1);
        // label LABEL_191:
        v220 = env;
        if (Pl.class == 0) {
            // goto LABEL_598;
        }
        if ((NativeSupport.raw(a1, v115, Pl.class)) == 0) {
            // goto LABEL_599;
        }
        // label LABEL_193:
        if (((int)(NativeSupport.raw(8599, v682))) == 0) {
            v237 = Object.lookup();
            return false;
            v239 = new Class[3];
            v239[0] = MethodHandles.Lookup.class;
            v239[1] = String.class;
            v239[2] = MethodType.class;
            v246 = MethodType.methodType();
            return false;
            v237.findStatic();
            return false;
            v251 = new Class[3];
            v251[0] = Object.class;
            v251[1] = Long.TYPE;
            v251[2] = Long.TYPE;
            v260 = MethodType.methodType();
            v262 = new Object[3];
            v262[0] = v237;
            v262[1] = "\u00d6";
            v262[2] = v260;
            v682 = InternalUtil.invokeMethodHandle();
            v682 = InternalUtil.spreadOf();
            v268 = NewGlobalRef(v682);
            v682 = sub_46EF4360ED20(a1, 8599, v268);
        }
        v222 = new Object[3];
        v222[0] = v115;
        v227 = Long.valueOf();
        v222[1] = v227;
        v228 = Long.valueOf();
        v222[2] = v228;
        v232 = InternalUtil.invokeSpread();
        if (v232 != 0) {
            // label LABEL_204:
            v233 = env;
            // label LABEL_600:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_205;
    }

    // native EA: 0x46ef42079ee0  ((JLa/Pg;)Z)
    // lift confidence: low
    private boolean G(long arg0, Pg arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v27;
            long v33;
            long v34;
            long v36;
            long v38;
            long v40;
            long v47;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v79;
            long v80;
            long v82;
            long v84;
            long v86;
            long v90;
            long v92;
            long v99;
            long v108;
            long v115;
            long v121;
            long v125;
            long v128;
            long v129;
            long v133;
            long v136;
            long v139;
            long v146;
            long v147;
            long v149;
            long v151;
            long v153;
            long v156;
            long v160;
            long v166;
            long v167;
            long v177;
            long v186;
            long v197;
            long v203;
            long v205;
            long v208;
            long v211;
            long v212;
            long v214;
            long v218;
            long v219;
            long v223;
            long v230;
            long v231;
            long v233;
            long v235;
            long v237;
            long v241;
            long v245;
            long v255;
            long v258;
            long v259;
            long v271;
            long v282;
            long v288;
            long v292;
            long v294;
            long v297;
            long v298;
            long v302;
            long v305;
            long v308;
            long v315;
            long v316;
            long v318;
            long v320;
            long v322;
            long v325;
            long v328;
            long v333;
            long v334;
            long v347;
            long v354;
            long v365;
            long v366;
            long v368;
            long v372;
            long v374;
            long v377;
            long v381;
            long v389;
            long v390;
            long v397;
            long v407;
            long v408;
            long v410;
            long v412;
            long v414;
            long v417;
            long v420;
            long v428;
            long v438;
            long v440;
            long v441;
            long v443;
            long v448;
            long v450;
            long v453;
            long v463;
            long v464;
            long v475;
            long v477;
            long v483;
            long v484;
            long v488;
            long v490;
            long v494;
            long v495;
            long v501;
            long v502;
            long v506;
            long v508;
            long v509;
            long v511;
            long v518;
            long v520;
            long v526;
            long v527;
            long v532;
            long v534;
            long v537;
            long v538;
            long v542;
            long v547;
            long v548;
            long v552;
            long v553;
            long v556;
            long v558;
            long v565;
            long v570;
            long v579;
            long v581;
            long v587;
            long v590;
            long v596;
            long v600;
            long v605;
            long v607;
            long v610;
            long v611;
            long v613;
            long v619;
            long v620;
            long v621;
            long v625;
            long v628;

        v11 = wF.b ^ arg0;
        if (((int)(NativeSupport.raw(8604, v619))) == 0) {
            v38 = Object.lookup();
            return false;
            v40 = new Class[3];
            v40[0] = MethodHandles.Lookup.class;
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v47 = MethodType.methodType();
            v38.findStatic();
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v38;
            v66[1] = "\u00d6";
            v66[2] = v64;
            v619 = InternalUtil.invokeMethodHandle();
            v619 = InternalUtil.spreadOf();
            v72 = NewGlobalRef(v619);
            v619 = sub_46EF4360ED20(a1, 8604, v72);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v620 = v23.intValue();
        v628 = v620;
        if (((int)(NativeSupport.raw(8606, v619))) == 0) {
            if (Object.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (lookup == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v74 = Object.lookup();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            v79 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v80 = NativeSupport.raw(a1, 3, Class.class, 0);
            v82 = env;
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v84 = env;
            if (String.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v80, 1, String.class);
            v86 = env;
            if (MethodType.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v80, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v90 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (wF.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v108 = env;
            if (self.findStatic == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v605 = NativeSupport.raw(a1, aBxes);
            v625 = v74.findStatic();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            v128 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v129 = NativeSupport.raw(a1, 2, Class.class, 0, v605, v90, MethodHandles.Lookup.class, v619);
            if (Long.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v133 = env;
            if (Long.TYPE == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v136 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v129[0] = v136;
            v129[1] = Long.TYPE;
            if (MethodType.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v139 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v166 = env;
            if (Object.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v167 = NativeSupport.raw(a1, 3, Object.class, 0, v129);
            v167[0] = v74;
            v167[1] = "f";
            v167[2] = v139;
            if (InternalUtil.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v205 = NewGlobalRef(v619);
            v619 = sub_46EF4360ED20(a1, 8606, v205);
        }
        v26 = env;
        v27 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_695;
        }
        if (Long.class == 0) {
            // goto LABEL_695;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_695;
        }
        v33 = Long.valueOf();
        v27[0] = v33;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        v92 = Long.valueOf();
        v27[1] = v92;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_695;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_695;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_695;
        }
        v99 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(8607, v619))) == 0) {
            if (Object.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (lookup == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v125 = Object.lookup();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            v146 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v147 = NativeSupport.raw(a1, 3, Class.class, 0);
            v149 = env;
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
            v151 = env;
            if (String.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v147, 1, String.class);
            v153 = env;
            if (MethodType.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v147, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v156 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v186 = env;
            if (self.findStatic == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v607 = NativeSupport.raw(a1, aBxes);
            v125.findStatic();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            v211 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v212 = NativeSupport.raw(a1, 3, Class.class, 0, v607, v156, MethodHandles.Lookup.class);
            v214 = env;
            if (Object.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v212, 0, Object.class);
            if (Long.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v218 = env;
            if (Long.TYPE == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v219 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v212[1] = v219;
            v212[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v258 = env;
            if (Object.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v259 = NativeSupport.raw(a1, 3, Object.class, 0, v212);
            v259[0] = v125;
            v259[1] = "t";
            v259[2] = v223;
            if (InternalUtil.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v292 = NewGlobalRef(v619);
            v619 = sub_46EF4360ED20(a1, 8607, v292);
        }
        v26 = env;
        v115 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
        v115[0] = v99;
        if (Long.class == 0) {
            // goto LABEL_695;
        }
        if (Long.class == 0) {
            // goto LABEL_695;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_695;
        }
        v121 = Long.valueOf();
        v115[1] = v121;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        v160 = Long.valueOf();
        v115[2] = v160;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_695;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_695;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_695;
        }
        v177 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(8609, v619))) == 0) {
            if (Object.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (lookup == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v208 = Object.lookup();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            v230 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v231 = NativeSupport.raw(a1, 3, Class.class, 0);
            v233 = env;
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v231, 0, MethodHandles.Lookup.class);
            v235 = env;
            if (String.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v231, 1, String.class);
            v237 = env;
            if (MethodType.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v231, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v241 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v271 = env;
            if (self.findStatic == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v610 = NativeSupport.raw(a1, aBxes);
            v625 = v208.findStatic();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            v297 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v298 = NativeSupport.raw(a1, 2, Class.class, 0, v610, v241, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v302 = env;
            if (Long.TYPE == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v305 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v298[0] = v305;
            v298[1] = Long.TYPE;
            if (MethodType.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v308 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v333 = env;
            if (Object.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v334 = NativeSupport.raw(a1, 3, Object.class, 0, v298);
            v334[0] = v208;
            v334[1] = "f";
            v334[2] = v308;
            if (InternalUtil.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v381 = NewGlobalRef(v619);
            v619 = sub_46EF4360ED20(a1, 8609, v381);
        }
        v26 = env;
        v197 = NativeSupport.raw(a1, 2, Object.class, 0, v115);
        if (Long.class == 0) {
            // goto LABEL_695;
        }
        if (Long.class == 0) {
            // goto LABEL_695;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_695;
        }
        v203 = Long.valueOf();
        v197[0] = v203;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        v245 = Long.valueOf();
        v197[1] = v245;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_695;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_695;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_695;
        }
        v255 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(8610, v619))) == 0) {
            if (Object.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (lookup == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v294 = Object.lookup();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            v315 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v316 = NativeSupport.raw(a1, 3, Class.class, 0);
            v318 = env;
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v316, 0, MethodHandles.Lookup.class);
            v320 = env;
            if (String.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v316, 1, String.class);
            v322 = env;
            if (MethodType.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v316, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v325 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v347 = env;
            if (self.findStatic == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v611 = NativeSupport.raw(a1, aBxes);
            v625 = v294.findStatic();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            v365 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v366 = NativeSupport.raw(a1, 3, Class.class, 0, v611, v325, MethodHandles.Lookup.class);
            v368 = env;
            if (Object.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v366, 0, Object.class);
            if (Long.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v372 = env;
            if (Long.TYPE == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v374 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v366[1] = v374;
            v366[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v377 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v389 = env;
            if (Object.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v390 = NativeSupport.raw(a1, 3, Object.class, 0, v366);
            v390[0] = v294;
            v390[1] = "t";
            v390[2] = v377;
            if (InternalUtil.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v420 = NewGlobalRef(v619);
            v619 = sub_46EF4360ED20(a1, 8610, v420);
        }
        v26 = env;
        v282 = NativeSupport.raw(a1, 3, Object.class, 0, v197);
        v282[0] = v255;
        if (Long.class == 0) {
            // goto LABEL_695;
        }
        if (Long.class == 0) {
            // goto LABEL_695;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_695;
        }
        v288 = Long.valueOf();
        v282[1] = v288;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        v328 = Long.valueOf();
        v282[2] = v328;
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_695;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_695;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_695;
        }
        v354 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
        }
        if (((int)(NativeSupport.raw(8612, v619))) == 0) {
            if (Object.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                // goto LABEL_675;
            }
            if (lookup == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v397 = Object.lookup();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            v407 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v408 = NativeSupport.raw(a1, 3, Class.class, 0);
            v410 = env;
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v408, 0, MethodHandles.Lookup.class);
            v412 = env;
            if (String.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v408, 1, String.class);
            v414 = env;
            if (MethodType.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v408, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v417 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v34 = NativeSupport.exceptionOccurred();
            v36 = env;
            if (Pl.class == 0) {
                // goto LABEL_753;
            }
            if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                // goto LABEL_754;
            }
            // goto LABEL_64;
            if (MethodHandles.Lookup.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v428 = env;
            if (self.findStatic == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, aBxes);
            v625 = v397.findStatic();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (Boolean.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v438 = env;
            if (Boolean.TYPE == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v440 = env;
            if (Class.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v441 = NativeSupport.raw(a1, 5, Class.class, 0);
            v443 = env;
            if (Object.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            NativeSupport.raw(a1, v441, 0, Object.class);
            v441[1] = Object.class;
            v441[2] = Object.class;
            if (Long.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v448 = env;
            if (Long.TYPE == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v450 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v441[3] = v450;
            v441[4] = Long.TYPE;
            if (MethodType.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v453 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v463 = env;
            if (Object.class == 0) {
                v34 = NativeSupport.raw(a1);
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v464 = NativeSupport.raw(a1, 3, Object.class, 0, v441, v417);
            v464[0] = v397;
            v464[1] = "\u00d6";
            v464[2] = v453;
            if (InternalUtil.class == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // goto LABEL_64;
            }
            v619 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v34 = NativeSupport.exceptionOccurred();
                v36 = env;
                if (Pl.class == 0) {
                    // goto LABEL_753;
                }
                // label LABEL_675:
                if ((NativeSupport.raw(a1, v34, Pl.class)) == 0) {
                    // goto LABEL_754;
                }
                // label LABEL_64:
                // goto LABEL_700;
            }
            v475 = NewGlobalRef(v619);
            v619 = sub_46EF4360ED20(a1, 8612, v475);
        }
        v26 = env;
        v477 = NativeSupport.raw(a1, 5, Object.class, 0, v282);
        v477[0] = v34;
        v477[1] = v177;
        v477[2] = v354;
        v483 = Long.valueOf();
        v477[3] = v483;
        v484 = Long.valueOf();
        v477[4] = v484;
        v488 = InternalUtil.invokeSpread();
        v620 = (int)(v488.booleanValue());
        v621 = v628;
        if ((((int)v628) != 0) || (((int)v620) == 0)) {
            return false;
        }
        if (self == 0) {
            v600 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_815:
                v509 = NativeSupport.raw(a1);
                // label LABEL_738:
                v36 = env;
                if ((NativeSupport.raw(a1, v509, Pl.class)) != 0) {
                    // label LABEL_741:
                    if (((int)(NativeSupport.raw(8617, v619))) == 0) {
                        v556 = Object.lookup();
                        return false;
                        v558 = new Class[3];
                        v558[0] = MethodHandles.Lookup.class;
                        v558[1] = String.class;
                        v558[2] = MethodType.class;
                        v565 = MethodType.methodType();
                        return false;
                        v556.findStatic();
                        return false;
                        v570 = new Class[3];
                        v570[0] = Object.class;
                        v570[1] = Long.TYPE;
                        v570[2] = Long.TYPE;
                        v579 = MethodType.methodType();
                        v581 = new Object[3];
                        v581[0] = v556;
                        v581[1] = "\u00d6";
                        v581[2] = v579;
                        v619 = InternalUtil.invokeMethodHandle();
                        v619 = InternalUtil.spreadOf();
                        v587 = NewGlobalRef(v619);
                        v619 = sub_46EF4360ED20(a1, 8617, v587);
                    }
                    v542 = new Object[3];
                    v542[0] = v509;
                    v547 = Long.valueOf();
                    v542[1] = v547;
                    v548 = Long.valueOf();
                    v542[2] = v548;
                    v552 = InternalUtil.invokeSpread();
                    if (v552 == 0) {
                        return false;
                    }
                    v553 = env;
                    // label LABEL_755:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_754:
                v553 = env;
                // goto LABEL_755;
                // label LABEL_753:
                NativeSupport.raw(a1);
                // goto LABEL_754;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_717;
            }
        }
        if (wF.class == 0) {
            // goto LABEL_717;
        }
        if (self.o == 0) {
            // goto LABEL_717;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        if (Predicate.class == 0) {
            // goto LABEL_717;
        }
        if (self.test == 0) {
            // goto LABEL_717;
        }
        if (v552.o != 0) {
            v620 = v552.o.test(arg1);
            return false;
            // goto LABEL_717;
        }
        // label LABEL_813:
        v600 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_717;
        // goto LABEL_815;
        // label LABEL_695:
        v490 = NativeSupport.exceptionOccurred();
        // label LABEL_697:
        v36 = env;
        if (Pl.class == 0) {
            // goto LABEL_753;
        }
        if ((NativeSupport.raw(a1, v490, Pl.class)) == 0) {
            // goto LABEL_754;
        }
        // label LABEL_700:
        if (((int)(NativeSupport.raw(8614, v619))) != 0) {
            // goto LABEL_701;
        }
        if (Object.class == 0) {
            // goto LABEL_717;
        }
        if (lookup == 0) {
            // goto LABEL_717;
        }
        v508 = Object.lookup();
        // goto LABEL_717;
        v494 = env;
        if (Class.class == 0) {
            // goto LABEL_737;
        }
        v511 = NativeSupport.raw(a1, 3, Class.class, 0);
        v494 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_737;
        }
        NativeSupport.raw(a1, v511, 0, MethodHandles.Lookup.class);
        v494 = env;
        if (String.class == 0) {
            // goto LABEL_737;
        }
        NativeSupport.raw(a1, v511, 1, String.class);
        v494 = env;
        if (MethodType.class == 0) {
            // goto LABEL_737;
        }
        NativeSupport.raw(a1, v511, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_717;
        }
        v518 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        // goto LABEL_717;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_717;
        }
        v520 = env;
        if (self.findStatic == 0) {
            v509 = NativeSupport.raw(a1);
            // goto LABEL_738;
        }
        v613 = NativeSupport.raw(a1, aBxes);
        v508.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_754;
        }
        v526 = env;
        v527 = NativeSupport.raw(a1, 3, Class.class, 0, v613, v518, MethodHandles.Lookup.class);
        v526 = env;
        NativeSupport.raw(a1, v527, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_736;
        }
        v532 = env;
        if (Long.TYPE == 0) {
            v538 = NativeSupport.raw(a1);
            // goto LABEL_797;
        }
        v534 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v527[1] = v534;
        v527[2] = Long.TYPE;
        // label LABEL_736:
        // label LABEL_797:
        if ((v538 instanceof Pl) == 0) {
            v553 = env;
            // goto LABEL_755;
        }
        // goto LABEL_741;
        v526 = env;
        v590 = NativeSupport.raw(a1, 3, Object.class, 0, v527);
        v590[0] = v508;
        v590[1] = "\u00d6";
        v590[2] = v537;
        v619 = InternalUtil.invokeMethodHandle();
        v619 = InternalUtil.spreadOf();
        v596 = NewGlobalRef(v619);
        v619 = sub_46EF4360ED20(a1, 8614, v596);
        // label LABEL_701:
        v494 = env;
        v495 = NativeSupport.raw(a1, 3, Object.class, 0);
        v495[0] = v538;
        if (Long.class == 0) {
            // goto LABEL_717;
        }
        if (Long.class == 0) {
            // goto LABEL_717;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_717;
        }
        v501 = Long.valueOf();
        v495[1] = v501;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        v502 = Long.valueOf();
        v495[2] = v502;
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_717;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_717;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_717;
        }
        v506 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_717;
        }
        if (v506 != 0) {
            Throw();
            // label LABEL_717:
            v509 = NativeSupport.exceptionOccurred();
            // goto LABEL_738;
        }
        // goto LABEL_813;
        // label LABEL_737:
        v509 = NativeSupport.raw(a1);
        // goto LABEL_738;
        // goto LABEL_736;
        v538 = NativeSupport.raw(a1);
        // goto LABEL_797;
        v490 = NativeSupport.raw(a1);
        // goto LABEL_697;
    }

    // native EA: 0x46ef42082100  (([Ljava/lang/Object;)La/iq;)
    // lift confidence: low
    private static iq Q(Object[] arg0) {
            byte v10;
            long v17;
            long v22;
            long v23;
            long v27;
            long v30;
            long v35;
            long v36;
            long v40;
            long v43;
            long v48;
            long v49;
            long v53;
            long v57;
            long v63;
            long v64;
            long v67;
            long v69;
            long v72;
            long v78;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v100;
            long v102;
            long v105;
            long v110;
            long v116;
            long v119;
            long v127;
            long v129;
            long v133;
            long v135;
            long v137;
            long v140;
            long v145;
            long v151;
            long v154;
            long v162;
            long v164;
            long v168;
            long v170;
            long v172;
            long v178;
            long v183;
            long v192;
            long v194;
            long v200;
            long v204;
            long v207;
            long v213;
            long v220;
            long v230;
            long v232;
            long v236;
            long v239;
            long v244;
            long v245;
            long v249;
            long v251;
            long v258;
            long v266;
            long v275;
            long v277;
            long v281;
            long v284;
            long v285;
            long v290;
            long v291;
            long v294;
            long v297;
            long v299;
            long v306;
            long v314;
            long v323;
            long v325;
            long v329;
            long v331;
            long v336;
            long v337;
            long v340;
            long v343;
            long v345;
            long v352;
            long v360;
            long v369;
            long v371;
            long v375;
            long v377;
            long v382;
            long v383;
            long v386;
            long v389;
            long v391;
            long v398;
            long v402;
            long v418;
            long v420;
            long v424;
            long v426;
            long v431;
            long v433;
            long v434;
            long v439;
            long v440;
            long v462;
            long v463;
            long v464;
            long v465;

        if (arg0 == 0) {
            // goto LABEL_53;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_54;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_58:
            // label LABEL_54:
            return null;
        }
        if (arg0[1] == 0) {
            // label LABEL_53:
            // goto LABEL_54;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(8615, v462))) == 0) {
            v67 = Object.lookup();
            return null;
            v69 = new Class[3];
            v72 = env;
            NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v78 = MethodType.methodType();
            v463 = v67.findStatic();
            return null;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v67;
            v92[1] = "f";
            v92[2] = v90;
            v462 = InternalUtil.invokeMethodHandle();
            v462 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v462);
            v462 = sub_46EF4360ED20(a1, 8615, v98);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8616, v462))) == 0) {
            v100 = Object.lookup();
            return null;
            v102 = new Class[3];
            v105 = env;
            NativeSupport.raw(a1, v102, 0, MethodHandles.Lookup.class);
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v110 = MethodType.methodType();
            v100.findStatic();
            return null;
            v116 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v116, 0, Object.class);
            v116[1] = Long.TYPE;
            v116[2] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v100;
            v129[1] = "t";
            v129[2] = v127;
            v462 = InternalUtil.invokeMethodHandle();
            v462 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v462);
            v462 = sub_46EF4360ED20(a1, 8616, v133);
        }
        v30 = new Object[3];
        v30[0] = v27;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        v40 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8618, v462))) == 0) {
            v135 = Object.lookup();
            return null;
            v137 = new Class[3];
            v140 = env;
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v137[1] = String.class;
            v137[2] = MethodType.class;
            v145 = MethodType.methodType();
            v135.findStatic();
            return null;
            v151 = new Class[3];
            v154 = env;
            NativeSupport.raw(a1, v151, 0, Object.class);
            v151[1] = Long.TYPE;
            v151[2] = Long.TYPE;
            v162 = MethodType.methodType();
            v164 = new Object[3];
            v164[0] = v135;
            v164[1] = "t";
            v164[2] = v162;
            v462 = InternalUtil.invokeMethodHandle();
            v462 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v462);
            v462 = sub_46EF4360ED20(a1, 8618, v168);
        }
        v43 = new Object[3];
        v43[0] = v40;
        v48 = Long.valueOf();
        v43[1] = v48;
        v49 = Long.valueOf();
        v43[2] = v49;
        v53 = InternalUtil.invokeSpread();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // goto LABEL_58;
        }
        if (((int)(NativeSupport.raw(8620, v462))) == 0) {
            v170 = Object.lookup();
            return null;
            v172 = new Class[3];
            v172[0] = MethodHandles.Lookup.class;
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v178 = MethodType.methodType();
            return null;
            v464 = v170.findStatic();
            v183 = new Class[3];
            v183[0] = Object.class;
            v183[1] = Long.TYPE;
            v183[2] = Long.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[3];
            v194[0] = v170;
            v194[1] = "\u00d6";
            v194[2] = v192;
            v462 = InternalUtil.invokeMethodHandle();
            v462 = InternalUtil.spreadOf();
            v200 = NewGlobalRef(v462);
            v462 = sub_46EF4360ED20(a1, 8620, v200);
        }
        v57 = new Object[3];
        v57[0] = arg0[0];
        v63 = Long.valueOf();
        v57[1] = v63;
        v64 = Long.valueOf();
        v57[2] = v64;
        v204 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8621, v462))) == 0) {
            v463 = Object.lookup();
            return null;
            v207 = new Class[3];
            v207[0] = MethodHandles.Lookup.class;
            v207[1] = String.class;
            v207[2] = MethodType.class;
            v213 = MethodType.methodType();
            v463 = v463.findStatic();
            v220 = new Class[4];
            v220[0] = Object.class;
            v220[1] = Object.class;
            v220[2] = Long.TYPE;
            v220[3] = Long.TYPE;
            v230 = MethodType.methodType();
            v232 = new Object[3];
            v232[0] = v463;
            v232[1] = "t";
            v232[2] = v230;
            v462 = InternalUtil.invokeMethodHandle();
            v462 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v462);
            v462 = sub_46EF4360ED20(a1, 8621, v236);
        }
        v239 = new Object[4];
        v239[0] = v53;
        v239[1] = v204;
        v244 = Long.valueOf();
        v239[2] = v244;
        v245 = Long.valueOf();
        v239[3] = v245;
        v464 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8622, v462))) == 0) {
            v249 = Object.lookup();
            return null;
            v251 = new Class[3];
            v251[0] = MethodHandles.Lookup.class;
            v251[1] = String.class;
            v251[2] = MethodType.class;
            v258 = MethodType.methodType();
            return null;
            v465 = v249.findStatic();
            v266 = new Class[3];
            v266[0] = Object.class;
            v266[1] = Long.TYPE;
            v266[2] = Long.TYPE;
            v275 = MethodType.methodType();
            v277 = new Object[3];
            v277[0] = v249;
            v277[1] = "u";
            v277[2] = v275;
            v462 = InternalUtil.invokeMethodHandle();
            v462 = InternalUtil.spreadOf();
            v281 = NewGlobalRef(v462);
            v462 = sub_46EF4360ED20(a1, 8622, v281);
        }
        v284 = new Object[3];
        v285 = env;
        NativeSupport.raw(a1, v284, 0, v464);
        v290 = Long.valueOf();
        v284[1] = v290;
        v291 = Long.valueOf();
        v284[2] = v291;
        v294 = InternalUtil.invokeSpread();
        v294.doubleValue();
        if (((int)(NativeSupport.raw(8624, v462))) == 0) {
            v297 = Object.lookup();
            return null;
            v299 = new Class[3];
            v299[0] = MethodHandles.Lookup.class;
            v299[1] = String.class;
            v299[2] = MethodType.class;
            v306 = MethodType.methodType();
            return null;
            v465 = v297.findStatic();
            v314 = new Class[3];
            v314[0] = Object.class;
            v314[1] = Long.TYPE;
            v314[2] = Long.TYPE;
            v323 = MethodType.methodType();
            v325 = new Object[3];
            v325[0] = v297;
            v325[1] = "u";
            v325[2] = v323;
            v462 = InternalUtil.invokeMethodHandle();
            v462 = InternalUtil.spreadOf();
            v329 = NewGlobalRef(v462);
            v462 = sub_46EF4360ED20(a1, 8624, v329);
        }
        v331 = new Object[3];
        v331[0] = v464;
        v336 = Long.valueOf();
        v331[1] = v336;
        v337 = Long.valueOf();
        v331[2] = v337;
        v340 = InternalUtil.invokeSpread();
        v340.doubleValue();
        if (((int)(NativeSupport.raw(8625, v462))) == 0) {
            v343 = Object.lookup();
            return null;
            v345 = new Class[3];
            v345[0] = MethodHandles.Lookup.class;
            v345[1] = String.class;
            v345[2] = MethodType.class;
            v352 = MethodType.methodType();
            return null;
            v465 = v343.findStatic();
            v360 = new Class[3];
            v360[0] = Object.class;
            v360[1] = Long.TYPE;
            v360[2] = Long.TYPE;
            v369 = MethodType.methodType();
            v371 = new Object[3];
            v371[0] = v343;
            v371[1] = "u";
            v371[2] = v369;
            v462 = InternalUtil.invokeMethodHandle();
            v462 = InternalUtil.spreadOf();
            v375 = NewGlobalRef(v462);
            v462 = sub_46EF4360ED20(a1, 8625, v375);
        }
        v377 = new Object[3];
        v377[0] = v464;
        v382 = Long.valueOf();
        v377[1] = v382;
        v383 = Long.valueOf();
        v377[2] = v383;
        v386 = InternalUtil.invokeSpread();
        v386.doubleValue();
        if (((int)(NativeSupport.raw(8627, v462))) == 0) {
            v389 = Object.lookup();
            return null;
            v391 = new Class[3];
            v391[0] = MethodHandles.Lookup.class;
            v391[1] = String.class;
            v391[2] = MethodType.class;
            v398 = MethodType.methodType();
            return null;
            v464 = v389.findStatic();
            return null;
            v402 = new Class[5];
            v402[0] = Double.TYPE;
            v402[1] = Double.TYPE;
            v402[2] = Double.TYPE;
            v402[3] = Long.TYPE;
            v402[4] = Long.TYPE;
            v418 = MethodType.methodType();
            v420 = new Object[3];
            v420[0] = v389;
            v420[1] = "\u00d6";
            v420[2] = v418;
            v462 = InternalUtil.invokeMethodHandle();
            v462 = InternalUtil.spreadOf();
            v424 = NewGlobalRef(v462);
            v462 = sub_46EF4360ED20(a1, 8627, v424);
        }
        v426 = new Object[5];
        v431 = Double.valueOf();
        v426[0] = v431;
        v433 = Double.valueOf();
        v426[1] = v433;
        v434 = Double.valueOf();
        v426[2] = v434;
        v439 = Long.valueOf();
        v426[3] = v439;
        v440 = Long.valueOf();
        v426[4] = v440;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef42087320  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void s(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v52;
            long v53;
            long v57;
            long v64;
            long v66;
            long v73;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v103;
            long v105;
            long v112;
            long v117;
            long v125;
            long v127;
            long v133;
            long v135;
            long v136;
            long v138;
            long v141;
            long v142;
            long v148;
            long v149;
            long v153;
            byte v154;
            long v156;
            long v158;
            long v160;
            long v163;
            long v166;
            long v170;
            long v172;
            long v178;
            long v179;
            long v184;
            long v186;
            long v189;
            long v190;
            long v191;
            long v193;
            long v194;
            long v203;
            long v205;
            long v212;
            long v217;
            long v225;
            long v227;
            long v233;
            long v235;
            long v238;
            long v239;
            long v245;
            long v246;
            long v250;
            long v252;
            long v253;
            long v256;
            long v257;
            long v263;
            long v264;
            long v268;
            long v270;
            long v271;
            long v274;
            long v279;
            long v280;
            long v284;
            long v287;
            long v289;
            long v291;
            long v298;
            long v303;
            long v312;
            long v314;
            long v320;
            long v323;
            long v324;
            long v327;
            long v331;
            long v333;
            long v339;
            long v340;
            long v345;
            long v347;
            long v350;
            long v351;
            long v353;
            long v354;
            long v361;
            long v363;
            long v369;
            long v370;
            long v375;
            long v377;
            long v380;
            long v381;
            long v383;
            long v385;
            long v387;
            long v393;
            long v397;
            long v403;
            long v406;
            long v412;
            long v418;
            long v422;
            long v424;
            long v428;
            long v429;
            long v430;
            long v431;
            long v432;
            long v434;
            long v436;

        v431 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_287;
        }
        v430 = arg0[1].longValue();
        v18 = wF.b ^ v430;
        if (((int)(NativeSupport.raw(8623, v428))) == 0) {
            v64 = Object.lookup();
            return;
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v73 = MethodType.methodType();
            v64.findStatic();
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v64;
            v92[1] = "\u00d6";
            v92[2] = v90;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 8623, v98);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v429 = v30.intValue();
        v430 = v429;
        if (v429 != 0) {
            // goto LABEL_29;
        }
        if (self == 0) {
            v135 = env;
            if (NullPointerException.class == 0) {
                v136 = NativeSupport.raw(a1);
                v160 = env;
                if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
                    if ((v136 instanceof Pl) == 0) {
                        // goto LABEL_327;
                    }
                    // goto LABEL_232;
                }
                // label LABEL_137:
                if (((int)(NativeSupport.raw(8626, v428))) != 0) {
                    // goto LABEL_138;
                }
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                if (lookup == 0) {
                    // goto LABEL_229;
                }
                v156 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // label LABEL_157:
                    v136 = NativeSupport.exceptionOccurred();
                    v158 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_290;
                    }
                    v154 = NativeSupport.raw(a1, v136, Pl.class);
                    // label LABEL_152:
                    if (v154 == 0) {
                        // goto LABEL_327;
                    }
                    // goto LABEL_232;
                }
                // goto LABEL_229;
                v141 = env;
                if (Class.class == 0) {
                    // goto LABEL_183;
                }
                v163 = NativeSupport.raw(a1, 3, Class.class, 0);
                v141 = env;
                // label LABEL_183:
                v191 = NativeSupport.raw(a1);
                // label LABEL_230:
                v158 = env;
                if (Pl.class == 0) {
                    // goto LABEL_290;
                }
                if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
                    // goto LABEL_327;
                }
                // label LABEL_232:
                // goto LABEL_233;
                NativeSupport.raw(a1, v163, 2, v166);
                if (methodType == 0) {
                    // goto LABEL_229;
                }
                v170 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_157;
                }
                // label LABEL_229:
                v191 = NativeSupport.exceptionOccurred();
                // goto LABEL_230;
                v172 = env;
                if (self.findStatic == 0) {
                    v191 = NativeSupport.raw(a1);
                    // goto LABEL_230;
                }
                v418 = NativeSupport.raw(a1, aBxes);
                v156.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_157;
                }
                if (Pl.class == 0) {
                    // goto LABEL_369;
                }
                v178 = env;
                v179 = NativeSupport.raw(a1, 3, Class.class, 0, v418, v170, v166, v428);
                v178 = env;
                NativeSupport.raw(a1, v179, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_182;
                }
                v184 = env;
                if (Long.TYPE == 0) {
                    v190 = NativeSupport.raw(a1);
                    // goto LABEL_388;
                }
                v186 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v179[1] = v186;
                v179[2] = Long.TYPE;
                // label LABEL_182:
                // label LABEL_388:
                if ((v190 instanceof Pl) == 0) {
                    // goto LABEL_411;
                }
                // label LABEL_233:
                if (((int)(NativeSupport.raw(8628, v428))) != 0) {
                    // goto LABEL_234;
                }
                if (Object.class == 0) {
                    // goto LABEL_250;
                }
                if (lookup == 0) {
                    // goto LABEL_250;
                }
                v252 = Object.lookup();
                // goto LABEL_250;
                v323 = env;
                if (Class.class == 0) {
                    // goto LABEL_347;
                }
                v324 = NativeSupport.raw(a1, 3, Class.class, 0);
                v323 = env;
                // label LABEL_347:
                v253 = NativeSupport.raw(a1);
                // goto LABEL_251;
                NativeSupport.raw(a1, v324, 2, v327);
                if (methodType == 0) {
                    // goto LABEL_250;
                }
                v331 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_250;
                }
                // goto LABEL_250;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_250;
                }
                v333 = env;
                if (self.findStatic == 0) {
                    v253 = NativeSupport.raw(a1);
                    // goto LABEL_251;
                }
                v422 = NativeSupport.raw(a1, aBxes);
                v252.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_250:
                    v253 = NativeSupport.exceptionOccurred();
                    // label LABEL_251:
                    v158 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_290;
                    }
                    if ((NativeSupport.raw(a1, v253, Pl.class)) == 0) {
                        // goto LABEL_327;
                    }
                    // goto LABEL_253;
                }
                v339 = env;
                v340 = NativeSupport.raw(a1, 3, Class.class, 0, v422, v331, MethodHandles.Lookup.class);
                v339 = env;
                NativeSupport.raw(a1, v340, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_346;
                }
                v345 = env;
                if (Long.TYPE == 0) {
                    v351 = NativeSupport.raw(a1);
                    // goto LABEL_399;
                }
                v347 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v340[1] = v347;
                v340[2] = Long.TYPE;
                // label LABEL_346:
                // label LABEL_399:
                if ((v351 instanceof Pl) == 0) {
                    // goto LABEL_411;
                }
                // label LABEL_254:
                if (((int)(NativeSupport.raw(8629, v428))) != 0) {
                    // label LABEL_255:
                    v256 = env;
                    v257 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v257[0] = v351;
                    if (Long.class == 0) {
                        // goto LABEL_271;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_271;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_271;
                    }
                    v263 = Long.valueOf();
                    v257[1] = v263;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    v264 = Long.valueOf();
                    v257[2] = v264;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_271;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_271;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_271;
                    }
                    v268 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (v268 != 0) {
                        Throw();
                        // label LABEL_271:
                        v271 = NativeSupport.exceptionOccurred();
                        // goto LABEL_272;
                    }
                    v385 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_271;
                    v271 = NativeSupport.raw(a1);
                    // label LABEL_272:
                    v158 = env;
                    if ((NativeSupport.raw(a1, v271, Pl.class)) == 0) {
                        // goto LABEL_327;
                    }
                    // goto LABEL_274;
                    // label LABEL_290:
                    NativeSupport.raw(a1);
                    // goto LABEL_327;
                    v136 = NativeSupport.raw(a1);
                    v287 = env;
                    if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
                        // goto LABEL_327;
                    }
                    // label LABEL_274:
                    // label LABEL_275:
                    if (((int)(NativeSupport.raw(8631, v428))) == 0) {
                        v289 = Object.lookup();
                        return;
                        v291 = new Class[3];
                        v291[0] = MethodHandles.Lookup.class;
                        v291[1] = String.class;
                        v291[2] = MethodType.class;
                        v298 = MethodType.methodType();
                        return;
                        v289.findStatic();
                        return;
                        v303 = new Class[3];
                        v303[0] = Object.class;
                        v303[1] = Long.TYPE;
                        v303[2] = Long.TYPE;
                        v312 = MethodType.methodType();
                        v314 = new Object[3];
                        v314[0] = v289;
                        v314[1] = "\u00d6";
                        v314[2] = v312;
                        v428 = InternalUtil.invokeMethodHandle();
                        v428 = InternalUtil.spreadOf();
                        v320 = NewGlobalRef(v428);
                        v428 = sub_46EF4360ED20(a1, 8631, v320);
                    }
                    v274 = new Object[3];
                    v274[0] = v136;
                    v279 = Long.valueOf();
                    v274[1] = v279;
                    v280 = Long.valueOf();
                    v274[2] = v280;
                    v284 = InternalUtil.invokeSpread();
                    if (v284 != 0) {
                        Throw();
                        return;
                    }
                    // label LABEL_287:
                    return;
                    // goto LABEL_326;
                }
                if (Object.class == 0) {
                    // goto LABEL_271;
                }
                if (lookup == 0) {
                    // goto LABEL_271;
                }
                v270 = Object.lookup();
                // goto LABEL_271;
                v353 = env;
                v354 = NativeSupport.raw(a1, 3, Class.class, 0);
                v353 = env;
                NativeSupport.raw(a1, v354, 0, MethodHandles.Lookup.class);
                v353 = env;
                NativeSupport.raw(a1, v354, 1, String.class);
                v353 = env;
                NativeSupport.raw(a1, v354, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_271;
                }
                v361 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_271;
                }
                // goto LABEL_271;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_271;
                }
                v363 = env;
                if (self.findStatic == 0) {
                    v271 = NativeSupport.raw(a1);
                    // goto LABEL_272;
                }
                v424 = NativeSupport.raw(a1, aBxes);
                v270.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_271;
                }
                v369 = env;
                v370 = NativeSupport.raw(a1, 3, Class.class, 0, v424, v361, MethodHandles.Lookup.class);
                v369 = env;
                NativeSupport.raw(a1, v370, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_366:
                    v381 = NativeSupport.exceptionOccurred();
                    // goto LABEL_409;
                }
                v375 = env;
                if (Long.TYPE == 0) {
                    v381 = NativeSupport.raw(a1);
                    // goto LABEL_409;
                }
                v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v370[1] = v377;
                v370[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_366;
                }
                v380 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_366;
                }
                v369 = env;
                v406 = NativeSupport.raw(a1, 3, Object.class, 0, v370);
                v406[0] = v270;
                v406[1] = "\u00d6";
                v406[2] = v380;
                v428 = InternalUtil.invokeMethodHandle();
                v428 = InternalUtil.spreadOf();
                v412 = NewGlobalRef(v428);
                v428 = sub_46EF4360ED20(a1, 8629, v412);
                // goto LABEL_255;
                // goto LABEL_366;
                v381 = NativeSupport.raw(a1);
                // label LABEL_409:
                if ((v381 instanceof Pl) != 0) {
                    // goto LABEL_275;
                }
                // label LABEL_411:
                Throw(v381);
                return;
                // goto LABEL_369;
                v271 = NativeSupport.raw(a1);
                // goto LABEL_272;
                v339 = env;
                v397 = NativeSupport.raw(a1, 3, Object.class, 0, v340);
                v397[0] = v252;
                v397[1] = "\u00d6";
                v397[2] = v350;
                v428 = InternalUtil.invokeMethodHandle();
                v428 = InternalUtil.spreadOf();
                v403 = NewGlobalRef(v428);
                v428 = sub_46EF4360ED20(a1, 8628, v403);
                // label LABEL_234:
                v238 = env;
                if (Object.class == 0) {
                    v136 = NativeSupport.raw(a1);
                    v287 = env;
                    if (Pl.class == 0) {
                        // label LABEL_326:
                        NativeSupport.raw(a1);
                        // goto LABEL_327;
                    }
                    if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
                        // goto LABEL_327;
                    }
                    // goto LABEL_253;
                }
                v239 = NativeSupport.raw(a1, 3, Object.class, 0);
                v239[0] = v381;
                v245 = Long.valueOf();
                v239[1] = v245;
                v246 = Long.valueOf();
                v239[2] = v246;
                v250 = InternalUtil.invokeSpread();
                if (v250 != 0) {
                    Throw();
                } else {
                    v383 = env;
                    if (NullPointerException.class == 0) {
                        v253 = NativeSupport.raw(a1);
                        // goto LABEL_251;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_250;
                // goto LABEL_346;
                v351 = NativeSupport.raw(a1);
                // goto LABEL_399;
                // label LABEL_369:
                v136 = NativeSupport.exceptionOccurred();
                // goto LABEL_192;
                v178 = env;
                v387 = NativeSupport.raw(a1, 3, Object.class, 0, v179);
                v387[0] = v156;
                v387[1] = "\u00d6";
                v387[2] = v189;
                v428 = InternalUtil.invokeMethodHandle();
                v428 = InternalUtil.spreadOf();
                v393 = NewGlobalRef(v428);
                v428 = sub_46EF4360ED20(a1, 8626, v393);
                // label LABEL_138:
                v141 = env;
                v142 = NativeSupport.raw(a1, 3, Object.class, 0);
                v142[0] = v250;
                v148 = Long.valueOf();
                v142[1] = v148;
                v149 = Long.valueOf();
                v142[2] = v149;
                v153 = InternalUtil.invokeSpread();
                if (v153 != 0) {
                    Throw();
                } else {
                    v235 = env;
                    if (NullPointerException.class == 0) {
                        v191 = NativeSupport.raw(a1);
                        // goto LABEL_230;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_229;
                // goto LABEL_183;
                // goto LABEL_182;
                v190 = NativeSupport.raw(a1);
                // goto LABEL_388;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_135;
            }
        }
        // label LABEL_135:
        v136 = NativeSupport.exceptionOccurred();
        v138 = env;
        if (Pl.class == 0) {
            // goto LABEL_191;
        }
        if ((NativeSupport.raw(a1, v136, Pl.class)) == 0) {
            v154 = v136 instanceof Pl;
            // goto LABEL_152;
        }
        // goto LABEL_137;
        if (v153 != 0) {
            v430 = 0;
            if (self == 0) {
                v193 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_195;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_186:
                    v194 = NativeSupport.exceptionOccurred();
                    // goto LABEL_187;
                }
            }
            if (wF.class == 0) {
                // goto LABEL_186;
            }
            if (self.P == 0) {
                // goto LABEL_186;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_186;
            }
            if (zD.class == 0) {
                // goto LABEL_186;
            }
            if (self.k == 0) {
                // goto LABEL_186;
            }
            if (self.P != 0) {
                v429 = (int)(self.P.k());
                if (((int)v429) != 0) {
                    return;
                }
                // goto LABEL_105;
                // goto LABEL_186;
            }
            v193 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_186;
            // label LABEL_195:
            v194 = NativeSupport.raw(a1);
            // label LABEL_187:
            v138 = env;
            if ((NativeSupport.raw(a1, v194, Pl.class)) == 0) {
                if ((v194 instanceof Pl) == 0) {
                    // goto LABEL_327;
                }
                // goto LABEL_274;
            }
            // label LABEL_253:
            // goto LABEL_254;
            // label LABEL_191:
            NativeSupport.raw(a1);
            // label LABEL_192:
            // goto LABEL_327;
        }
        // label LABEL_105:
        // label LABEL_29:
        if (((int)(NativeSupport.raw(8632, v428))) == 0) {
            v103 = Object.lookup();
            return;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v112 = MethodType.methodType();
            return;
            v436 = v103.findStatic();
            return;
            v117 = new Class[2];
            v117[0] = Long.TYPE;
            v117[1] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v103;
            v127[1] = "\u00d6";
            v127[2] = v125;
            v428 = InternalUtil.invokeMethodHandle();
            v428 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v428);
            v428 = sub_46EF4360ED20(a1, 8632, v133);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        v432 = 0;
        if ((((int)v432) >= arg0.length) || ((v432 & 0x80000000) != 0)) {
        } else {
            v431 = arg0[v432];
            if (((int)(NativeSupport.raw(8634, v428))) == 0) {
                v203 = Object.lookup();
                return;
                v205 = new Class[3];
                v205[0] = MethodHandles.Lookup.class;
                v205[1] = String.class;
                v205[2] = MethodType.class;
                v212 = MethodType.methodType();
                return;
                v203.findStatic();
                return;
                v217 = new Class[2];
                v217[0] = Long.TYPE;
                v217[1] = Long.TYPE;
                v225 = MethodType.methodType();
                v227 = new Object[3];
                v227[0] = v203;
                v227[1] = "f";
                v227[2] = v225;
                v428 = InternalUtil.invokeMethodHandle();
                v428 = InternalUtil.spreadOf();
                v233 = NewGlobalRef(v428);
                v428 = sub_46EF4360ED20(a1, 8634, v233);
            }
            v47 = new Object[2];
            v52 = Long.valueOf();
            v47[0] = v52;
            v53 = Long.valueOf();
            v47[1] = v53;
            v57 = InternalUtil.invokeSpread();
            v434 = 0;
            v434 = new CEb[0];
            if (v434 == 0) {
                return;
            }
            if (v44 != 0) {
                v430 = v44.M(v431);
                self.P = v430;
                return;
            }
        }
    }

    // native EA: 0x46ef4208bdb0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void t(Object[] arg0) {
            byte v9;
            long v12;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v33;
            long v34;
            long v38;
            long v42;
            long v46;
            long v53;
            long v54;
            long v55;
            long v57;
            long v62;
            long v64;
            long v67;
            long v72;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v99;
            long v101;
            long v104;
            long v105;
            long v111;
            long v112;
            long v116;
            long v118;
            long v119;
            byte v120;
            long v124;
            long v125;
            long v131;
            long v135;
            long v140;
            long v143;
            long v148;
            long v150;
            long v152;
            long v158;
            long v159;
            long v161;
            long v164;
            long v168;
            long v170;
            long v176;
            long v177;
            long v182;
            long v184;
            long v187;
            long v188;
            long v191;
            long v196;
            long v197;
            long v201;
            long v203;
            long v205;
            long v212;
            long v217;
            long v226;
            long v228;
            long v234;
            long v238;
            long v240;
            long v242;
            long v247;
            long v248;
            long v252;
            long v254;
            long v256;
            long v263;
            long v268;
            long v277;
            long v279;
            long v285;
            int v294;
            long v298;
            long v300;
            long v301;
            long v304;
            long v308;
            long v310;
            long v314;
            long v318;
            long v320;
            long v323;
            long v325;
            long v331;
            long v333;
            long v339;
            long v340;
            long v346;
            long v348;
            long v349;
            long v356;
            long v358;
            long v362;
            long v366;
            long v368;
            long v371;
            long v373;
            long v379;
            long v381;
            long v382;
            long v388;
            long v389;
            long v393;
            long v395;
            long v397;
            long v398;
            long v401;
            long v405;
            long v407;
            long v412;
            long v414;
            long v421;
            long v424;
            long v426;
            long v432;
            long v434;
            long v440;
            long v443;
            long v446;
            int v447;
            long v453;
            long v456;
            long v460;
            long v466;
            long v467;
            long v471;
            long v472;
            long v475;
            long v476;
            long v479;
            long v484;
            long v485;
            long v489;
            long v491;
            long v492;
            long v494;
            long v496;
            long v503;
            long v508;
            long v517;
            long v519;
            long v525;
            long v534;
            long v535;
            long v539;
            long v540;
            long v546;
            long v547;
            long v551;
            byte v552;
            long v554;
            long v555;
            long v558;
            long v560;
            long v567;
            long v572;
            long v581;
            long v583;
            long v591;
            long v596;
            long v597;
            long v603;
            long v609;
            long v612;
            long v615;
            long v622;
            long v629;
            long v630;
            long v635;
            long v637;
            long v640;
            long v642;
            long v648;
            long v651;
            long v653;
            long v660;
            long v665;
            long v674;
            long v676;
            long v683;
            long v685;
            long v692;
            long v700;
            long v709;
            long v711;
            long v717;
            long v719;
            long v726;
            long v728;
            long v734;
            long v735;
            long v740;
            long v742;
            long v745;
            long v747;
            long v753;
            long v755;
            long v760;
            long v762;
            long v763;
            long v767;
            long v768;
            long v770;
            long v775;
            long v778;
            long v783;
            long v784;
            Object[] v785 = new Object[4];
            long v787;
            long v788;
            long v789;
            long v791;
            long v793;

        if (arg0 == 0) {
            // goto LABEL_401;
        }
        if ((arg0.length <= 1) || (, , , arg0.length <= 0)) {
            // label LABEL_400:
            // goto LABEL_402;
        }
        if (Long.class == 0) {
            // goto LABEL_404;
        }
        v9 = arg0[0] instanceof Long;
        if (v9 == 0) {
            // goto LABEL_402;
        }
        if (Long.class == 0) {
            // goto LABEL_404;
        }
        if (self.longValue == 0) {
            // goto LABEL_404;
        }
        if (arg0[0] == 0) {
            // label LABEL_401:
            // label LABEL_402:
            if (NullPointerException.class == 0) {
                // goto LABEL_404;
            }
            // goto LABEL_403;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        v12 = arg0[0].longValue();
        if (wF.class == 0) {
            // goto LABEL_404;
        }
        if (wF.b == 0) {
            // goto LABEL_404;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        v16 = wF.b ^ v12;
        if (((int)(NativeSupport.raw(8630, v783))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_404;
            }
            if (lookup == 0) {
                // goto LABEL_404;
            }
            v62 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            // goto LABEL_404;
            if (Class.class == 0) {
                // goto LABEL_404;
            }
            v64 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_404;
            }
            v67 = env;
            NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_404;
            }
            v64[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_404;
            }
            v64[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_404;
            }
            v72 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_404;
            }
            if (self.findStatic == 0) {
                // goto LABEL_404;
            }
            v62.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (Integer.class == 0) {
                // goto LABEL_404;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_404;
            }
            if (Class.class == 0) {
                // goto LABEL_404;
            }
            v79 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_404;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_404;
            }
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_404;
            }
            v88 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (Object.class == 0) {
                // goto LABEL_404;
            }
            v90 = new Object[3];
            v90[0] = v62;
            v90[1] = "\u00d6";
            v90[2] = v88;
            if (InternalUtil.class == 0) {
                // goto LABEL_404;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_404;
            }
            v783 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_404;
            }
            v783 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            v96 = NewGlobalRef(v783);
            v783 = sub_46EF4360ED20(a1, 8630, v96);
        }
        if (Object.class == 0) {
            // goto LABEL_404;
        }
        v18 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_404;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_404;
        }
        v23 = Long.valueOf();
        v18[0] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        v24 = Long.valueOf();
        v18[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_404;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_404;
        }
        v28 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        if (Integer.class == 0) {
            // goto LABEL_404;
        }
        if (self.intValue == 0) {
            // goto LABEL_404;
        }
        v784 = v28.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        v789 = v784;
        if (v784 != 0) {
            if (((int)(NativeSupport.raw(8633, v783))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_90;
                }
                if (lookup == 0) {
                    // goto LABEL_90;
                }
                v98 = Object.lookup();
                // goto LABEL_90;
                v124 = env;
                if (Class.class == 0) {
                    // goto LABEL_141;
                }
                v125 = NativeSupport.raw(a1, 3, Class.class, 0);
                v124 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, v125, 0, MethodHandles.Lookup.class);
                v124 = env;
                if (String.class == 0) {
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, v125, 1, String.class);
                v124 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_141;
                }
                NativeSupport.raw(a1, v125, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_90;
                }
                v131 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                if (wF.class == 0) {
                    // goto LABEL_90;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_90;
                }
                v135 = env;
                if (self.findStatic == 0) {
                    v99 = NativeSupport.raw(a1);
                    // goto LABEL_91;
                }
                NativeSupport.raw(a1, "a");
                v98.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                if (Integer.class == 0) {
                    // goto LABEL_90;
                }
                v140 = env;
                if (Integer.TYPE == 0) {
                    // label LABEL_424:
                    v99 = NativeSupport.raw(a1);
                    // label LABEL_91:
                    v101 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_540;
                    }
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        v120 = v99 instanceof Pl;
                        // label LABEL_165:
                        if (v120 == 0) {
                            // goto LABEL_616;
                        }
                        // label LABEL_166:
                        // goto LABEL_167;
                    }
                    // label LABEL_93:
                    if (((int)(NativeSupport.raw(8635, v783))) != 0) {
                        // goto LABEL_94;
                    }
                    // label LABEL_110:
                    v119 = NativeSupport.exceptionOccurred();
                    // label LABEL_163:
                    v57 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_676;
                    }
                    v120 = NativeSupport.raw(a1, v119, Pl.class);
                    // goto LABEL_165;
                    v104 = env;
                    if (Class.class == 0) {
                        // goto LABEL_162;
                    }
                    v161 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v104 = env;
                    // label LABEL_162:
                    v119 = NativeSupport.raw(a1);
                    // goto LABEL_163;
                    NativeSupport.raw(a1, v161, 2, v164);
                    if (methodType == 0) {
                        // goto LABEL_110;
                    }
                    v168 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    // goto LABEL_110;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_110;
                    }
                    v170 = env;
                    if (self.findStatic == 0) {
                        v119 = NativeSupport.raw(a1);
                        // goto LABEL_163;
                    }
                    v763 = NativeSupport.raw(a1, aBxes);
                    v118.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    if (Pl.class == 0) {
                        // label LABEL_759:
                        v55 = NativeSupport.exceptionOccurred();
                        // goto LABEL_541;
                    }
                    v176 = env;
                    v177 = NativeSupport.raw(a1, 3, Class.class, 0, v763, v168, MethodHandles.Lookup.class);
                    v176 = env;
                    NativeSupport.raw(a1, v177, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_161;
                    }
                    v182 = env;
                    if (Long.TYPE == 0) {
                        v188 = NativeSupport.raw(a1);
                        // goto LABEL_607;
                    }
                    v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v177[1] = v184;
                    v177[2] = Long.TYPE;
                    // label LABEL_161:
                    // label LABEL_607:
                    if ((v188 instanceof Pl) == 0) {
                        // goto LABEL_764;
                    }
                    // label LABEL_167:
                    if (((int)(NativeSupport.raw(8637, v783))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_404;
                        }
                        if (lookup == 0) {
                            // goto LABEL_404;
                        }
                        v203 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        // goto LABEL_404;
                        if (Class.class == 0) {
                            // goto LABEL_404;
                        }
                        v205 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_404;
                        }
                        v205[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_404;
                        }
                        v205[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_404;
                        }
                        v205[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_404;
                        }
                        v212 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        // goto LABEL_404;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_404;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_404;
                        }
                        v203.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        // goto LABEL_404;
                        if (Class.class == 0) {
                            // goto LABEL_404;
                        }
                        v217 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_404;
                        }
                        v217[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_404;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_404;
                        }
                        v217[1] = Long.TYPE;
                        v217[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_404;
                        }
                        v226 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_404;
                        }
                        v228 = new Object[3];
                        v228[0] = v203;
                        v228[1] = "\u00d6";
                        v228[2] = v226;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_404;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_404;
                        }
                        v783 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_404;
                        }
                        v783 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        v234 = NewGlobalRef(v783);
                        v783 = sub_46EF4360ED20(a1, 8637, v234);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_404;
                    }
                    v191 = new Object[3];
                    v191[0] = v188;
                    if (Long.class == 0) {
                        // goto LABEL_404;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_404;
                    }
                    v196 = Long.valueOf();
                    v191[1] = v196;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    v197 = Long.valueOf();
                    v191[2] = v197;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_404;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_404;
                    }
                    v201 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    if (v201 == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_404;
                        }
                        // goto LABEL_403;
                    }
                    // label LABEL_178:
                    Throw();
                    // goto LABEL_404;
                    v176 = env;
                    v603 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
                    v603[0] = v118;
                    v603[1] = "\u00d6";
                    v603[2] = v187;
                    v783 = InternalUtil.invokeMethodHandle();
                    v783 = InternalUtil.spreadOf();
                    v609 = NewGlobalRef(v783);
                    v783 = sub_46EF4360ED20(a1, 8635, v609);
                    // label LABEL_94:
                    v104 = env;
                    v105 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v105[0] = v201;
                    v111 = Long.valueOf();
                    v105[1] = v111;
                    v112 = Long.valueOf();
                    v105[2] = v112;
                    v116 = InternalUtil.invokeSpread();
                    if (v116 != 0) {
                        Throw();
                    } else {
                        v453 = env;
                        if (NullPointerException.class == 0) {
                            v119 = NativeSupport.raw(a1);
                            // goto LABEL_163;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_110;
                    // goto LABEL_162;
                    // goto LABEL_161;
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_607;
                }
                v788 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v124 = env;
                if (Class.class == 0) {
                    // goto LABEL_141;
                }
                v143 = NativeSupport.raw(a1, 2, Class.class, 0);
                v143[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_90;
                }
                v140 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_424;
                }
                v148 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v143[1] = v148;
                if (MethodType.class == 0) {
                    // goto LABEL_90;
                }
                v150 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                v124 = env;
                if (Object.class == 0) {
                    // label LABEL_141:
                    v99 = NativeSupport.raw(a1);
                    // goto LABEL_91;
                }
                v152 = NativeSupport.raw(a1, 3, Object.class, 0, v143, v131);
                v152[0] = v98;
                v152[1] = "t";
                v152[2] = v150;
                if (InternalUtil.class == 0) {
                    // goto LABEL_90;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_90;
                }
                v783 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_90;
                }
                v783 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_90;
                }
                v158 = NewGlobalRef(v783);
                v783 = sub_46EF4360ED20(a1, 8633, v158);
            }
            v33 = env;
            if (Object.class == 0) {
                v55 = NativeSupport.raw(a1);
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_540;
                }
                if ((NativeSupport.raw(a1, v55, Pl.class)) == 0) {
                    if ((v55 instanceof Pl) == 0) {
                        // goto LABEL_616;
                    }
                    // goto LABEL_166;
                }
                // goto LABEL_93;
            }
            v34 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_90;
            }
            if (Integer.class == 0) {
                // goto LABEL_90;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_90;
            }
            v38 = Integer.valueOf();
            v34[0] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (Long.class == 0) {
                // goto LABEL_90;
            }
            if (Long.class == 0) {
                // goto LABEL_90;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_90;
            }
            v42 = Long.valueOf();
            v34[1] = v42;
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_90;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_90;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_90;
            }
            v46 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (Integer.class == 0) {
                // goto LABEL_90;
            }
            if (self.intValue == 0) {
                // goto LABEL_90;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_90;
            }
            if (v116 != 0) {
                // goto LABEL_44;
            }
            v140 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_44:
            v116.M = LOBYTE(v46.intValue());
            if (arg0[1] == 0) {
                // goto LABEL_262;
            }
            // goto LABEL_49;
            // label LABEL_90:
            v99 = NativeSupport.exceptionOccurred();
            // goto LABEL_91;
            // goto LABEL_424;
        }
        // label LABEL_49:
        if (Object.class == 0) {
            // goto LABEL_216;
        }
        // goto LABEL_216;
        if (Long.class == 0) {
            // goto LABEL_216;
        }
        if (Long.class == 0) {
            // goto LABEL_216;
        }
        v53 = env;
        if (Long.valueOf == 0) {
            v159 = NativeSupport.raw(a1);
            // goto LABEL_217;
        }
        if ((NativeSupport.hasException()) || (, v54 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , v16 ^ 0x1CCAB92CC7E7[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_56:
            v57 = env;
            if ((NativeSupport.raw(a1, v55, Pl.class)) == 0) {
                // goto LABEL_616;
            }
            // goto LABEL_219;
            // label LABEL_676:
            NativeSupport.raw(a1);
            // goto LABEL_616;
        }
        if (wF.class == 0) {
            // goto LABEL_216;
        }
        if (self.J == 0) {
            // goto LABEL_216;
        }
        if (self == 0) {
            v238 = env;
            if (NullPointerException.class == 0) {
                v159 = NativeSupport.raw(a1);
                // label LABEL_217:
                v240 = env;
                if ((NativeSupport.raw(a1, v159, Pl.class)) != 0) {
                    // label LABEL_219:
                    if (((int)(NativeSupport.raw(8640, v783))) != 0) {
                        // label LABEL_220:
                        if (Object.class == 0) {
                            // goto LABEL_404;
                        }
                        v242 = new Object[3];
                        v242[0] = v159;
                        if (Long.class == 0) {
                            // goto LABEL_404;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_404;
                        }
                        v247 = Long.valueOf();
                        v242[1] = v247;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        v248 = Long.valueOf();
                        v242[2] = v248;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_404;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_404;
                        }
                        v252 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        if (v252 != 0) {
                            // goto LABEL_178;
                        }
                        // goto LABEL_401;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_404;
                    }
                    if (lookup == 0) {
                        // goto LABEL_404;
                    }
                    v254 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    // goto LABEL_404;
                    if (Class.class == 0) {
                        // goto LABEL_404;
                    }
                    v256 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_404;
                    }
                    v256[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_404;
                    }
                    v256[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_404;
                    }
                    v256[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_404;
                    }
                    v263 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    // goto LABEL_404;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_404;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_404;
                    }
                    v254.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    // goto LABEL_404;
                    if (Class.class == 0) {
                        // goto LABEL_404;
                    }
                    v268 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_404;
                    }
                    v268[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_404;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_404;
                    }
                    v268[1] = Long.TYPE;
                    v268[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_404;
                    }
                    v277 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_404;
                    }
                    v279 = new Object[3];
                    v279[0] = v254;
                    v279[1] = "\u00d6";
                    v279[2] = v277;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_404;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_404;
                    }
                    v783 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_404;
                    }
                    v783 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    v285 = NewGlobalRef(v783);
                    // label LABEL_259:
                    v783 = sub_46EF4360ED20(a1, 8640, v285);
                    // goto LABEL_220;
                }
                // goto LABEL_616;
                // goto LABEL_615;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_216:
            v159 = NativeSupport.exceptionOccurred();
            // goto LABEL_217;
        }
        v784 = v252.J(0x60C32791D53A4472);
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (((int)v789) != 0) {
            if (((int)v784) != 0) {
                v784 = 1;
                // goto LABEL_263;
            }
            // label LABEL_262:
            v784 = 0;
        }
        // label LABEL_263:
        v787 = 0;
        if (yt.class == 0) {
            // goto LABEL_404;
        }
        if (yt.j == 0) {
            // goto LABEL_404;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_404;
        }
        if (yt.j == 0) {
            // goto LABEL_401;
        }
        v793 = yt.j.length;
        if (((int)v793) > 0) {
            while (1) {
                if (yt.j == 0) {
                    // goto LABEL_401;
                }
                if ((((int)0) >= yt.j.length) || (((int)0) < 0)) {
                    // goto LABEL_400;
                }
                if (v16 <= 0) {
                    // goto LABEL_503;
                }
                if (((int)v789) == 0) {
                    // goto LABEL_581;
                }
                if (((int)v787) == 0) {
                    // goto LABEL_315;
                }
                if (((int)(NativeSupport.raw(8643, v783))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_425;
                    }
                    if (lookup == 0) {
                        // goto LABEL_425;
                    }
                    v298 = Object.lookup();
                    // goto LABEL_425;
                    v300 = env;
                    if (Class.class == 0) {
                        // goto LABEL_472;
                    }
                    v301 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v300 = env;
                    // label LABEL_472:
                    v456 = NativeSupport.raw(a1);
                    // goto LABEL_426;
                    NativeSupport.raw(a1, v301, 2, v304);
                    if (methodType == 0) {
                        // goto LABEL_425;
                    }
                    v308 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    // goto LABEL_425;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_425;
                    }
                    v310 = env;
                    if (self.findStatic == 0) {
                        v456 = NativeSupport.raw(a1);
                        // goto LABEL_426;
                    }
                    v768 = NativeSupport.raw(a1, aBxes);
                    v791 = v298.findStatic();
                    // goto LABEL_425;
                    v300 = env;
                    if (Class.class == 0) {
                        // goto LABEL_472;
                    }
                    v314 = NativeSupport.raw(a1, 2, Class.class, 0, v768, v308, MethodHandles.Lookup.class, v783);
                    if (Long.class == 0) {
                        // goto LABEL_425;
                    }
                    v318 = env;
                    if (Long.TYPE == 0) {
                        v456 = NativeSupport.raw(a1);
                        // label LABEL_426:
                        v101 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_540;
                        }
                        if ((NativeSupport.raw(a1, v456, Pl.class)) == 0) {
                            if ((v456 instanceof Pl) == 0) {
                                // goto LABEL_616;
                            }
                            // goto LABEL_646;
                        }
                        if (((int)(NativeSupport.raw(8644, v783))) != 0) {
                            // label LABEL_429:
                            v348 = env;
                            v460 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v460[0] = v456;
                            v466 = Long.valueOf();
                            v460[1] = v466;
                            v467 = Long.valueOf();
                            v460[2] = v467;
                            v471 = InternalUtil.invokeSpread();
                            if (v471 != 0) {
                                Throw();
                                // goto LABEL_471;
                            }
                            v366 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_471;
                            // label LABEL_750:
                            v492 = NativeSupport.raw(a1);
                            // label LABEL_644:
                            v57 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_676;
                            }
                            if ((NativeSupport.raw(a1, v492, Pl.class)) == 0) {
                                // goto LABEL_616;
                            }
                            // goto LABEL_646;
                            // label LABEL_471:
                            v492 = NativeSupport.exceptionOccurred();
                            // goto LABEL_644;
                            // label LABEL_643:
                            v492 = NativeSupport.raw(a1);
                            // goto LABEL_644;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_471;
                        }
                        if (lookup == 0) {
                            // goto LABEL_471;
                        }
                        v491 = Object.lookup();
                        // goto LABEL_471;
                        v348 = env;
                        if (Class.class == 0) {
                            // goto LABEL_643;
                        }
                        v615 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v348 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v615, 0, MethodHandles.Lookup.class);
                        v348 = env;
                        if (String.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v615, 1, String.class);
                        v348 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v615, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_471;
                        }
                        v622 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        // goto LABEL_471;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_471;
                        }
                        v358 = env;
                        if (self.findStatic == 0) {
                            // label LABEL_709:
                            v492 = NativeSupport.raw(a1);
                            // goto LABEL_644;
                        }
                        v775 = NativeSupport.raw(a1, aBxes);
                        v491.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_759;
                        }
                        v629 = env;
                        if (Class.class == 0) {
                            // goto LABEL_751;
                        }
                        v630 = NativeSupport.raw(a1, 3, Class.class, 0, v775, v622, MethodHandles.Lookup.class);
                        v629 = env;
                        if (Object.class == 0) {
                            // goto LABEL_751;
                        }
                        NativeSupport.raw(a1, v630, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_641;
                        }
                        v635 = env;
                        if (Long.TYPE == 0) {
                            v648 = NativeSupport.raw(a1);
                            // goto LABEL_755;
                        }
                        v637 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v630[1] = v637;
                        v630[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_641;
                        }
                        v640 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_641;
                        }
                        v629 = env;
                        if (Object.class != 0) {
                            v642 = NativeSupport.raw(a1, 3, Object.class, 0, v630);
                            v642[0] = v491;
                            v642[1] = "\u00d6";
                            v642[2] = v640;
                            v783 = InternalUtil.invokeMethodHandle();
                            v783 = InternalUtil.spreadOf();
                            v760 = NewGlobalRef(v783);
                            v783 = sub_46EF4360ED20(a1, 8644, v760);
                            // goto LABEL_429;
                            // label LABEL_641:
                            v648 = NativeSupport.exceptionOccurred();
                        } else {
                            // label LABEL_751:
                            v648 = NativeSupport.raw(a1);
                        }
                        // label LABEL_755:
                        if ((v648 instanceof Pl) == 0) {
                            // goto LABEL_764;
                        }
                        // goto LABEL_647;
                    }
                    v320 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v314[0] = v320;
                    v314[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_425;
                    }
                    v323 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    v300 = env;
                    if (Object.class == 0) {
                        // goto LABEL_472;
                    }
                    v325 = NativeSupport.raw(a1, 3, Object.class, 0, v314);
                    v325[0] = v298;
                    v325[1] = "f";
                    v325[2] = v323;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_425;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_425;
                    }
                    v783 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_425;
                    }
                    v783 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_425;
                    }
                    v331 = NewGlobalRef(v783);
                    v783 = sub_46EF4360ED20(a1, 8643, v331);
                }
                v300 = env;
                if (Object.class == 0) {
                    // goto LABEL_472;
                }
                v333 = NativeSupport.raw(a1, 2, Object.class, 0, v767);
                if (Long.class == 0) {
                    // goto LABEL_425;
                }
                if (Long.class == 0) {
                    // goto LABEL_425;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_425;
                }
                v339 = Long.valueOf();
                v333[0] = v339;
                if (NativeSupport.hasException()) {
                    // goto LABEL_425;
                }
                v340 = Long.valueOf();
                v333[1] = v340;
                // label LABEL_425:
                v456 = NativeSupport.exceptionOccurred();
                // goto LABEL_426;
                if (v648 != 0x60C32791D53A4472) {
                    // label LABEL_315:
                    if (((int)(NativeSupport.raw(8645, v783))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_471;
                        }
                        if (lookup == 0) {
                            // goto LABEL_471;
                        }
                        v346 = Object.lookup();
                        // goto LABEL_471;
                        v348 = env;
                        if (Class.class == 0) {
                            // goto LABEL_643;
                        }
                        v349 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v348 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v349, 0, MethodHandles.Lookup.class);
                        v348 = env;
                        if (String.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v349, 1, String.class);
                        v348 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v349, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_471;
                        }
                        v356 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        // goto LABEL_471;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_471;
                        }
                        v358 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_709;
                        }
                        v770 = NativeSupport.raw(a1, aBxes);
                        v791 = v346.findStatic();
                        // goto LABEL_471;
                        v348 = env;
                        if (Class.class == 0) {
                            // goto LABEL_643;
                        }
                        v362 = NativeSupport.raw(a1, 2, Class.class, 0, v770, v356, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // goto LABEL_471;
                        }
                        v366 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_750;
                        }
                        v368 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v362[0] = v368;
                        v362[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_471;
                        }
                        v371 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        v348 = env;
                        if (Object.class == 0) {
                            // goto LABEL_643;
                        }
                        v373 = NativeSupport.raw(a1, 3, Object.class, 0, v362);
                        v373[0] = v346;
                        v373[1] = "\u00d6";
                        v373[2] = v371;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_471;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_471;
                        }
                        v783 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_471;
                        }
                        v783 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        v379 = NewGlobalRef(v783);
                        v783 = sub_46EF4360ED20(a1, 8645, v379);
                    }
                    v381 = env;
                    if (Object.class == 0) {
                        v612 = NativeSupport.raw(a1);
                        // goto LABEL_612;
                    }
                    v382 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        v612 = NativeSupport.exceptionOccurred();
                        // label LABEL_612:
                        v240 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_615;
                        }
                        if ((NativeSupport.raw(a1, v612, Pl.class)) == 0) {
                            // goto LABEL_616;
                        }
                        // label LABEL_647:
                        if (((int)(NativeSupport.raw(8649, v783))) != 0) {
                            // goto LABEL_220;
                        }
                        v651 = Object.lookup();
                        v653 = new Class[3];
                        v653[0] = MethodHandles.Lookup.class;
                        v653[1] = String.class;
                        v653[2] = MethodType.class;
                        v660 = MethodType.methodType();
                        v651.findStatic();
                        v665 = new Class[3];
                        v665[0] = Object.class;
                        v665[1] = Long.TYPE;
                        v665[2] = Long.TYPE;
                        v674 = MethodType.methodType();
                        v676 = new Object[3];
                        v676[0] = v651;
                        v676[1] = "\u00d6";
                        v676[2] = v674;
                        v783 = InternalUtil.invokeMethodHandle();
                        v783 = InternalUtil.spreadOf();
                        v285 = NewGlobalRef(v783);
                        // goto LABEL_259;
                        // goto LABEL_404;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_443;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_443;
                    }
                    v388 = Long.valueOf();
                    v382[0] = v388;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    v389 = Long.valueOf();
                    v382[1] = v389;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_443;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_443;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_443;
                    }
                    v393 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_471;
                    }
                    if (((int)(NativeSupport.raw(8647, v783))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_443;
                        }
                        if (lookup == 0) {
                            // goto LABEL_443;
                        }
                        v395 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        // goto LABEL_443;
                        v397 = env;
                        if (Class.class == 0) {
                            // goto LABEL_609;
                        }
                        v398 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v397 = env;
                        // label LABEL_609:
                        v472 = NativeSupport.raw(a1);
                        // goto LABEL_444;
                        NativeSupport.raw(a1, v398, 2, v401);
                        if (methodType == 0) {
                            // goto LABEL_443;
                        }
                        v405 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        // goto LABEL_443;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_443;
                        }
                        v407 = env;
                        if (self.findStatic == 0) {
                            v472 = NativeSupport.raw(a1);
                            // goto LABEL_444;
                        }
                        NativeSupport.raw(a1, aBxes);
                        v791 = v395.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_443;
                        }
                        v412 = env;
                        if (Void.TYPE == 0) {
                            v472 = NativeSupport.raw(a1);
                            // goto LABEL_444;
                        }
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v348 = env;
                        if (Class.class == 0) {
                            // goto LABEL_643;
                        }
                        v414 = NativeSupport.raw(a1, 5, Class.class, 0);
                        v348 = env;
                        if (Object.class == 0) {
                            // goto LABEL_643;
                        }
                        NativeSupport.raw(a1, v414, 0, Object.class);
                        v414[1] = Object.class;
                        v414[2] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_471;
                        }
                        v366 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_750;
                        }
                        v421 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v414[3] = v421;
                        v414[4] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_471;
                        }
                        v424 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        v348 = env;
                        if (Object.class == 0) {
                            // goto LABEL_643;
                        }
                        v426 = NativeSupport.raw(a1, 3, Object.class, 0, v414, v405);
                        v426[0] = v395;
                        v426[1] = "t";
                        v426[2] = v424;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_471;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_471;
                        }
                        v783 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_471;
                        }
                        v783 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_471;
                        }
                        v432 = NewGlobalRef(v783);
                        v783 = sub_46EF4360ED20(a1, 8647, v432);
                    }
                    v397 = env;
                    if (Object.class == 0) {
                        // goto LABEL_609;
                    }
                    v434 = NativeSupport.raw(a1, 5, Object.class, 0, v382);
                    v434[0] = v393;
                    v434[1] = arg0[1];
                    v434[2] = yt.j[0];
                    if (Long.class == 0) {
                        // goto LABEL_443;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_443;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_443;
                    }
                    v440 = Long.valueOf();
                    v434[3] = v440;
                    // label LABEL_443:
                    v472 = NativeSupport.exceptionOccurred();
                    // label LABEL_444:
                    v240 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_615;
                    }
                    if ((NativeSupport.raw(a1, v472, Pl.class)) == 0) {
                        // goto LABEL_616;
                    }
                    // label LABEL_646:
                    // goto LABEL_647;
                    v443.method();
                    v446 = env;
                    if (NativeSupport.hasException()) {
                        v472 = NativeSupport.raw(a1);
                        // goto LABEL_444;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_443;
                    }
                }
                v784 = v789;
                if (0 >= 0xFF) {
                } else {
                    v447 = 0 + 1;
                }
                v784 = 0 + 1;
                v294 = 0 + 1;
                if (((int)v793) == (0 + 1)) {
                    // goto LABEL_413;
                }
            }
        }
        // label LABEL_413:
        if ((v16 > 0) && (((int)v787) != 0)) {
            // goto LABEL_416;
            v475 = env;
            if (NullPointerException.class == 0) {
                v476 = NativeSupport.raw(a1);
                // label LABEL_450:
                v240 = env;
                if (Pl.class == 0) {
                    // goto LABEL_615;
                }
                if ((NativeSupport.raw(a1, v476, Pl.class)) == 0) {
                    // goto LABEL_616;
                }
                if (((int)(NativeSupport.raw(8650, v783))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_404;
                    }
                    if (lookup == 0) {
                        // goto LABEL_404;
                    }
                    v494 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    // goto LABEL_404;
                    if (Class.class == 0) {
                        // goto LABEL_404;
                    }
                    v496 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_404;
                    }
                    v496[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_404;
                    }
                    v496[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_404;
                    }
                    v496[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_404;
                    }
                    v503 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    // goto LABEL_404;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_404;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_404;
                    }
                    v494.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    // goto LABEL_404;
                    if (Class.class == 0) {
                        // goto LABEL_404;
                    }
                    v508 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_404;
                    }
                    v508[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_404;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_404;
                    }
                    v508[1] = Long.TYPE;
                    v508[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_404;
                    }
                    v517 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_404;
                    }
                    v519 = new Object[3];
                    v519[0] = v494;
                    v519[1] = "\u00d6";
                    v519[2] = v517;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_404;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_404;
                    }
                    v783 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_404;
                    }
                    v783 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_404;
                    }
                    v525 = NewGlobalRef(v783);
                    v783 = sub_46EF4360ED20(a1, 8650, v525);
                }
                if (Object.class == 0) {
                    // goto LABEL_404;
                }
                v479 = new Object[3];
                v479[0] = v476;
                if (Long.class == 0) {
                    // goto LABEL_404;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_404;
                }
                v484 = Long.valueOf();
                v479[1] = v484;
                if (NativeSupport.hasException()) {
                    // goto LABEL_404;
                }
                v485 = Long.valueOf();
                v479[2] = v485;
                if (NativeSupport.hasException()) {
                    // goto LABEL_404;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_404;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_404;
                }
                v489 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_404;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_404;
                }
                if (v489 == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_404;
                    }
                    // label LABEL_403:
                    // goto LABEL_404;
                }
                // goto LABEL_178;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_416:
            v489.U = 0x60C32791D53A4472;
            // goto LABEL_503;
            v476 = NativeSupport.exceptionOccurred();
            // goto LABEL_450;
        }
        // label LABEL_503:
        if (((int)v789) == 0) {
            // goto LABEL_581;
        }
        if (self == 0) {
            v534 = env;
            if (NullPointerException.class == 0) {
                v535 = NativeSupport.raw(a1);
                // label LABEL_524:
                v101 = env;
                if ((NativeSupport.raw(a1, v535, Pl.class)) == 0) {
                    v552 = v535 instanceof Pl;
                    // goto LABEL_549;
                }
                if (((int)(NativeSupport.raw(8653, v783))) != 0) {
                    // label LABEL_527:
                    v539 = env;
                    v540 = NativeSupport.raw(a1, 3, Object.class, 0, v434);
                    v540[0] = v535;
                    if (Long.class == 0) {
                        // goto LABEL_546;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_546;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_546;
                    }
                    v546 = Long.valueOf();
                    v540[1] = v546;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_546;
                    }
                    v547 = Long.valueOf();
                    v540[2] = v547;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_546;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_546;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_546;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_546;
                    }
                    v551 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_546;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_546;
                    }
                    if (v551 != 0) {
                        Throw();
                        // goto LABEL_546;
                    }
                    // goto LABEL_742;
                    // label LABEL_735:
                    v555 = NativeSupport.raw(a1);
                    // goto LABEL_547;
                }
                if (Object.class == 0) {
                    // goto LABEL_546;
                }
                if (lookup == 0) {
                    // goto LABEL_546;
                }
                v554 = Object.lookup();
                // goto LABEL_546;
                v539 = env;
                if (Class.class == 0) {
                    // goto LABEL_735;
                }
                v719 = NativeSupport.raw(a1, 3, Class.class, 0);
                v539 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_735;
                }
                NativeSupport.raw(a1, v719, 0, MethodHandles.Lookup.class);
                v539 = env;
                if (String.class == 0) {
                    // goto LABEL_735;
                }
                NativeSupport.raw(a1, v719, 1, String.class);
                v539 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_735;
                }
                NativeSupport.raw(a1, v719, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_546;
                }
                v726 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_546;
                }
                // goto LABEL_546;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_546;
                }
                v728 = env;
                if (self.findStatic == 0) {
                    v555 = NativeSupport.raw(a1);
                    // label LABEL_547:
                    v240 = env;
                    v552 = NativeSupport.raw(a1, v555, Pl.class);
                    // label LABEL_549:
                    if (v552 != 0) {
                        // label LABEL_551:
                        if (((int)(NativeSupport.raw(8655, v783))) != 0) {
                            // goto LABEL_220;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_404;
                        }
                        if (lookup == 0) {
                            // goto LABEL_404;
                        }
                        v558 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        // goto LABEL_404;
                        if (Class.class == 0) {
                            // goto LABEL_404;
                        }
                        v560 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_404;
                        }
                        v560[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_404;
                        }
                        v560[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_404;
                        }
                        v560[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_404;
                        }
                        v567 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        // goto LABEL_404;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_404;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_404;
                        }
                        v558.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        // goto LABEL_404;
                        if (Class.class == 0) {
                            // goto LABEL_404;
                        }
                        v572 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_404;
                        }
                        v572[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_404;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_404;
                        }
                        v572[1] = Long.TYPE;
                        v572[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_404;
                        }
                        v581 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_404;
                        }
                        v583 = new Object[3];
                        v583[0] = v558;
                        v583[1] = "\u00d6";
                        v583[2] = v581;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_404;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_404;
                        }
                        v783 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_404;
                        }
                        v783 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_404;
                        }
                        v285 = NewGlobalRef(v783);
                        // goto LABEL_259;
                    }
                    // label LABEL_616:
                    Throw(v555);
                    // goto LABEL_404;
                    // label LABEL_615:
                    NativeSupport.raw(a1);
                    // goto LABEL_616;
                }
                v778 = NativeSupport.raw(a1, aBxes);
                v554.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_546;
                }
                v734 = env;
                v735 = NativeSupport.raw(a1, 3, Class.class, 0, v778, v726, InternalUtil.class);
                v734 = env;
                NativeSupport.raw(a1, v735, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_734;
                }
                v740 = env;
                if (Long.TYPE == 0) {
                    v753 = NativeSupport.raw(a1);
                    // label LABEL_761:
                    if ((v753 instanceof Pl) != 0) {
                        // goto LABEL_551;
                    }
                    // label LABEL_764:
                    Throw(v753);
                    // goto LABEL_404;
                }
                v742 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v735[1] = v742;
                v735[2] = Long.TYPE;
                // label LABEL_734:
                // goto LABEL_761;
                v734 = env;
                v747 = NativeSupport.raw(a1, 3, Object.class, 0, v735);
                v747[0] = v554;
                v747[1] = "\u00d6";
                v747[2] = v745;
                v783 = InternalUtil.invokeMethodHandle();
                v783 = InternalUtil.spreadOf();
                v762 = NewGlobalRef(v783);
                v783 = sub_46EF4360ED20(a1, 8653, v762);
                // goto LABEL_527;
                // goto LABEL_734;
                v753 = NativeSupport.raw(a1);
                // goto LABEL_761;
                // goto LABEL_759;
                // label LABEL_540:
                NativeSupport.raw(a1);
                // label LABEL_541:
                // goto LABEL_616;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_523;
            }
        }
        // label LABEL_523:
        v535 = NativeSupport.exceptionOccurred();
        // goto LABEL_524;
        if (v753 != 0) {
            if (self == 0) {
                v755 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_747:
                    v555 = NativeSupport.raw(a1);
                    // goto LABEL_547;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_546;
                }
            }
            if (wF.class == 0) {
                // goto LABEL_546;
            }
            if (self.P == 0) {
                // goto LABEL_546;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_546;
            }
            if (zD.class == 0) {
                // goto LABEL_546;
            }
            if (self.G == 0) {
                // goto LABEL_546;
            }
            if (self.P != 0) {
                self.P.G();
                if (NativeSupport.hasException()) {
                    // goto LABEL_546;
                }
                // goto LABEL_519;
                v755 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_519:
                self.P = 0;
                // goto LABEL_520;
                // label LABEL_546:
                v555 = NativeSupport.exceptionOccurred();
                // goto LABEL_547;
                // goto LABEL_747;
            }
            // label LABEL_742:
            v755 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_546;
            // goto LABEL_747;
        }
        // label LABEL_520:
        // label LABEL_581:
        if (((int)(NativeSupport.raw(8656, v783))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_404;
            }
            if (lookup == 0) {
                // goto LABEL_404;
            }
            v683 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            // goto LABEL_404;
            if (Class.class == 0) {
                // goto LABEL_404;
            }
            v685 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_404;
            }
            v685[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_404;
            }
            v685[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_404;
            }
            v685[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_404;
            }
            v692 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            // goto LABEL_404;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_404;
            }
            if (self.findStatic == 0) {
                // goto LABEL_404;
            }
            v683.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (Void.class == 0) {
                // goto LABEL_404;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_404;
            }
            if (Class.class == 0) {
                // goto LABEL_404;
            }
            v700 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_404;
            }
            v700[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_404;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_404;
            }
            v700[1] = Long.TYPE;
            v700[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_404;
            }
            v709 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (Object.class == 0) {
                // goto LABEL_404;
            }
            v711 = new Object[3];
            v711[0] = v683;
            v711[1] = "t";
            v711[2] = v709;
            if (InternalUtil.class == 0) {
                // goto LABEL_404;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_404;
            }
            v783 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_404;
            }
            v783 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_404;
            }
            v717 = NewGlobalRef(v783);
            v783 = sub_46EF4360ED20(a1, 8656, v717);
        }
        v591 = new Object[3];
        v591[0] = self.t;
        v596 = Long.valueOf();
        v591[1] = v596;
        v597 = Long.valueOf();
        v591[2] = v597;
        InternalUtil.invokeSpread();
        // label LABEL_404:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef42094c70  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void u(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallStaticObjectMethodA x1, ExceptionCheck x217, ExceptionClear x30, ExceptionOccurred x65, GetArrayLength x1, GetObjectArrayElement x1, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x46, IsInstanceOf x25, NewGlobalRef x21, NewObjectArray x84, NewStringUTF x42, SetObjectArrayElement x242, SetObjectField x1, Throw x11, ThrowNew x9
        return;
    }

    // native EA: 0x46ef420a1480  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean J(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x361, ExceptionClear x37, ExceptionOccurred x98, GetArrayLength x1, GetObjectArrayElement x1, GetStaticLongField x1, GetStaticObjectField x82, IsInstanceOf x35, NewGlobalRef x36, NewObjectArray x144, NewStringUTF x72, SetObjectArrayElement x420, Throw x7, ThrowNew x6
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef420b5a40  ((La/Pg;)Z)
    // lift confidence: medium
    private static boolean lambda$new$1(Pg arg0) {
        return true;
    }

    // native EA: 0x46ef420b5a50  ((JLa/wX;)La/dw;)
    // lift confidence: medium
    private dw lambda$new$0(long arg0, wX arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v40;
            long v44;
            long v48;
            long v54;
            long v59;
            long v61;
            long v64;
            long v70;
            long v72;
            long v75;
            long v81;
            long v84;
            long v86;
            long v92;
            long v95;
            long v98;
            long v103;
            long v106;
            long v109;
            long v117;
            long v119;
            long v123;
            long v126;
            long v129;
            long v134;
            long v141;
            long v143;
            long v150;
            long v152;
            long v156;
            long v160;
            long v163;
            long v168;
            long v171;
            long v174;
            long v188;
            long v190;
            long v196;
            long v201;
            long v202;
            long v215;
            long v216;
            long v217;
            long v218;
            long v220;

        if (((int)(NativeSupport.raw(8679, v215))) == 0) {
            v61 = Object.lookup();
            v64 = new Class[3];
            v64[0] = MethodHandles.Lookup.class;
            v64[1] = String.class;
            v70 = env;
            NativeSupport.raw(a1, v64, 2, MethodType.class);
            v72 = MethodType.methodType();
            v216 = v61.findStatic();
            return null;
            v75 = new Class[2];
            v81 = GetStaticObjectField(Long.class);
            v75[0] = v81;
            v75[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v61;
            v86[1] = "f";
            v86[2] = v84;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 8679, v92);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8681, v215))) == 0) {
            v218 = Object.lookup();
            return null;
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v103 = MethodType.methodType();
            return null;
            v217 = v218.findStatic();
            return null;
            v106 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            v106[1] = Long.TYPE;
            v106[2] = Long.TYPE;
            v117 = MethodType.methodType();
            v119 = new Object[3];
            v119[0] = v218;
            v119[1] = "t";
            v119[2] = v117;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 8681, v123);
        }
        v24 = new Object[3];
        v24[0] = v21;
        v29 = Long.valueOf();
        v24[1] = v29;
        v30 = Long.valueOf();
        v24[2] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(8682, v215))) == 0) {
            v218 = Object.lookup();
            return null;
            v126 = new Class[3];
            v129 = env;
            NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
            v126[1] = String.class;
            v126[2] = MethodType.class;
            v134 = MethodType.methodType();
            return null;
            v217 = v218.findStatic();
            v220 = GetStaticObjectField(Integer.class);
            v141 = new Class[2];
            v143 = env;
            NativeSupport.raw(a1, v141, 0, Integer.TYPE);
            v141[1] = Long.TYPE;
            v150 = MethodType.methodType();
            v152 = new Object[3];
            v152[0] = v218;
            v152[1] = "t";
            v152[2] = v150;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 8682, v156);
        }
        v36 = new Object[2];
        v40 = Integer.valueOf();
        v36[0] = v40;
        v44 = Long.valueOf();
        v36[1] = v44;
        v48 = InternalUtil.invokeSpread();
        v48.intValue();
        if (((int)(NativeSupport.raw(8683, v215))) == 0) {
            v218 = Object.lookup();
            return null;
            v160 = new Class[3];
            v163 = env;
            NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v168 = MethodType.methodType();
            return null;
            v217 = v218.findStatic();
            v171 = new Class[6];
            v171[0] = Object.class;
            v174 = env;
            NativeSupport.raw(a1, v171, 1, Object.class);
            v171[2] = Integer.TYPE;
            v171[3] = Object.class;
            v171[4] = Long.TYPE;
            v171[5] = Long.TYPE;
            v188 = MethodType.methodType();
            v190 = new Object[3];
            v190[0] = v218;
            v190[1] = "\u00d6";
            v190[2] = v188;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v196 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 8683, v196);
        }
        v54 = new Object[6];
        v54[0] = v34;
        v54[1] = arg1;
        v59 = Integer.valueOf();
        v54[2] = v59;
        v54[3] = self.j;
        v201 = Long.valueOf();
        v54[4] = v201;
        v202 = Long.valueOf();
        v54[5] = v202;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef420b8010  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef420b8020  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x4CD1;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (wF.e == 0) {
            // goto LABEL_206;
        }
        v158 = wF.e.get(v9);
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
        if (wF.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= wF.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(wF.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(wF.c, v40, 2);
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
        if (wF.f == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = wF.f.get(v158);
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
            if (((int)(NativeSupport.raw(8688, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 8688, v119);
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
            if (((int)(NativeSupport.raw(8690, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 8690, v125);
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
                        if (((int)(NativeSupport.raw(8692, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460077002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 8692, v155);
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
            if (wF.class == 0) {
                // goto LABEL_185;
            }
            if (wF.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (wF.f == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, wF.class, wF.f);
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
        if (wF.e == 0) {
            // goto LABEL_206;
        }
        v158 = wF.e.putIfAbsent(v9);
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

    // native EA: 0x46ef420ba300  ((IJIIJ)I)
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

    // native EA: 0x46ef420ba400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = wF.a(v73);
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

    // native EA: 0x46ef420bb000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (wF.class == 0) {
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
        if (((int)(NativeSupport.raw(8712, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 8712, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(8713, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 8713, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(8714, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 8714, v86);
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

    // native EA: 0x46ef420bc270  ((JJ)I)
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
        if (wF.class == 0) {
            // goto LABEL_138;
        }
        if (wF.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (wF.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= wF.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (wF.k[0] != 0) {
            // goto LABEL_7;
        }
        if (wF.class == 0) {
            // goto LABEL_138;
        }
        if (wF.i == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (wF.i == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= wF.i.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((wF.i[0] != 0) && ((wF.i[0] instanceof String) != 0)) {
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
                    v62 = ((-9) + ((v5 >> 35) & 0x7F)) + ((((-9) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = wF.i[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (wF.i[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = wF.i[0].toCharArray();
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
                        if (wF.class == 0) {
                            break;
                        }
                        if (wF.k == 0) {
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
                        if (wF.k == 0) {
                            // goto LABEL_135;
                        }
                        wF.k[(int)v6] = v50;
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

    // native EA: 0x46ef420bd130  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x308, GetStaticObjectField x11, NewGlobalRef x146, NewString x146, SetObjectArrayElement x151, ThrowNew x6
        return;
    }

    // native EA: 0x46ef420cc130  ((JJ)Ljava/lang/Class;)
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

        v53 = wF.a(arg0);
        v54 = v53;
        if (wF.i == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= wF.i.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((wF.i[0] == 0) || (v15 = wF.i[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((wF.i[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (wF.class == 0) {
            // goto LABEL_41;
        }
        if (wF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (wF.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, wF.class, wF.k);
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
        if (wF.class == 0) {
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
        if (wF.class == 0) {
            // goto LABEL_41;
        }
        if (wF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, wF.class, wF.i);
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

    // native EA: 0x46ef420cc910  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef420ccd90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (wF.class == 0) {
            // goto LABEL_4;
        }
        if (wF.a == 0) {
            // goto LABEL_4;
        }
        v30 = wF.a(arg0);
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
                if (wF.class == 0) {
                    // goto LABEL_4;
                }
                if (wF.b == 0) {
                    // goto LABEL_4;
                }
                v30 = wF.b(v30);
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

    // native EA: 0x46ef420cd170  ((JJ)Ljava/lang/reflect/Field;)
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

        if (wF.class == 0) {
            // goto LABEL_4;
        }
        if (wF.a == 0) {
            // goto LABEL_4;
        }
        v150 = wF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wF.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (wF.i == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= wF.i.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (wF.i[0] != 0) {
            v16 = wF.i[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (wF.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (wF.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < wF.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (wF.k[0] != 0) {
                        v150 = wF.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (wF.k[0] != 0) {
                            v150 = wF.k[0].substring(v151);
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
                            if (wF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (wF.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = wF.b(v150);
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
                            if (wF.k[0] != 0) {
                                v150 = wF.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (wF.k[0] != 0) {
                                    v150 = wF.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (wF.k[0] != 0) {
                                        v150 = wF.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = wF.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (wF.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = wF.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (wF.i == 0) {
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
                                                if (wF.i == 0) {
                                                    // goto LABEL_182;
                                                }
                                                wF.i[(int)v151] = v124;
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
                                                        if (wF.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (wF.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = wF.b(v150);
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
                                            if (wF.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = wF.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(8743, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 8743, v94);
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
                                                if (((int)(NativeSupport.raw(8747, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 8747, v148);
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
                                            if (wF.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = wF.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = wF.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (wF.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (wF.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = wF.b(&0x660DE2107C4AE);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = wF.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (wF.class == 0) {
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
        v108 = wF.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (wF.i[0] == 0) {
            // goto LABEL_182;
        }
        v150 = wF.i[0].getKey();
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

    // native EA: 0x46ef420cf150  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef420cf8d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (wF.class == 0) {
            // goto LABEL_4;
        }
        if (wF.a == 0) {
            // goto LABEL_4;
        }
        v37 = wF.a(arg0);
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
                if (wF.class == 0) {
                    // goto LABEL_4;
                }
                if (wF.b == 0) {
                    // goto LABEL_4;
                }
                v37 = wF.b(v37);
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

    // native EA: 0x46ef420cfd30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (wF.class == 0) {
            // goto LABEL_4;
        }
        if (wF.a == 0) {
            // goto LABEL_4;
        }
        v315 = wF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wF.i == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (wF.i == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= wF.i.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((wF.i[0] == 0) || (v16 = wF.i[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = wF.i[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (wF.i[0] != 0) {
                v315 = wF.i[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (wF.class == 0) {
            // goto LABEL_4;
        }
        if (wF.b == 0) {
            // goto LABEL_4;
        }
        v315 = wF.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (wF.class == 0) {
                    // goto LABEL_4;
                }
                if (wF.b == 0) {
                    // goto LABEL_4;
                }
                v315 = wF.b(v315);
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
        if (wF.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (wF.a == 0) {
                // goto LABEL_4;
            }
            v315 = wF.a(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(8777, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 8777, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = wF.b(&0x660DE2107C4AE);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (wF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (wF.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = wF.b(v315);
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
                        if (wF.i == 0) {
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
                        if (wF.i == 0) {
                            // goto LABEL_289;
                        }
                        wF.i[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(8779, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 8779, v172);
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
                        if (((int)(NativeSupport.raw(8780, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 8780, v197);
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
                        if (wF.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = wF.i[0].getName();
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
                        if (wF.i[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = wF.i[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(8783, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 8783, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (wF.class == 0) {
                            // goto LABEL_4;
                        }
                        if (wF.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = wF.b(&0x660DE2107C4AE);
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
            if (wF.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.i == 0) {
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
        if (Class.i == 0) {
            // goto LABEL_289;
        }
        Class.i[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef420d3250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 225) {
            if ((((int)v138) != 102) && (((int)v138) != 117)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 229) || (((int)v138) == 226)) {
            // label LABEL_11:
            if (wF.class == 0) {
                // goto LABEL_22;
            }
            if (wF.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (wF.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, wF.class, wF.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (wF.i == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, wF.class, wF.i);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (wF.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, wF.class, wF.a, arg4);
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
                        case 102:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 229:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 117:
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
        if (wF.class == 0) {
            // goto LABEL_22;
        }
        if (wF.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, wF.class, wF.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (wF.i == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, wF.class, wF.i);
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
        if (wF.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, wF.class, wF.a, arg4);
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
                                if (v138 == 214) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 116) {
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
        if (((int)(NativeSupport.raw(8797, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 8797, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(8798, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 8798, v110);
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
        if (((int)(NativeSupport.raw(8800, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 8800, v113);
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

    // native EA: 0x46ef420d5070  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = wF.a(arg0);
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

    // native EA: 0x46ef420d56f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (wF.class == 0) {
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
        if (wF.class == 0) {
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
        if (((int)(NativeSupport.raw(8806, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 8806, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(8807, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 8807, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(8809, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 8809, v79);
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
            super.<init>(v86, wF.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef420d68a0  (()V)
    // lift confidence: low
    private static void _3ed5a60acaae1c73d13c2854602c9b9b() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v114;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v165;
            int v170;
            long v171;
            long v173;
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v198;
            int v201;
            long v210;
            long v216;
            long v218;
            long v225;
            long v234;
            long v241;
            long v243;
            long v249;
            long v251;
            long v255;
            long v259;
            long v263;
            long v270;
            long v285;
            long v286;
            long v287;
            long v288;
            long v303;
            long v304;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            int v343;
            Object[] v344 = new Object[2];
            Object[] v346 = new Object[2];
            Object[] v348 = new Object[4];
            Object[] v350 = new Object[4];
            Object[] v351 = new Object[121];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v285 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v285 == 0) {
            // goto LABEL_299;
        }
        v285 = v285.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.cj == 0) {
            // goto LABEL_4;
        }
        v285 = odd.cj(v285);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wF.class == 0) {
            // goto LABEL_4;
        }
        if (wF.b == 0) {
            // goto LABEL_4;
        }
        wF.b = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 146;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v285 = new Object[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (wF.i == 0) {
            // goto LABEL_4;
        }
        wF.i = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = 146;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v285 = new String[(int)v285];
        if (v285 == 0) {
            // goto LABEL_4;
        }
        if (wF.k == 0) {
            // goto LABEL_4;
        }
        wF.k = v285;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wF.a == 0) {
            // goto LABEL_4;
        }
        wF.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v22 = new HashMap();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        v287.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_299;
        }
        super.<init>(v287);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wF.class == 0) {
            // goto LABEL_4;
        }
        if (wF.f == 0) {
            // goto LABEL_4;
        }
        wF.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (wF.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = wF.b ^ 0x6874AE993F7B;
        if (((int)(NativeSupport.raw(8817, v312))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v312 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v312);
            v30 = sub_46EF4360ED20(env, 8817, v49);
        }
        v285 = Cipher.getInstance(v30);
        v286 = (int)(((int)(v285 >>> 32)) >>> 32);
        v286 = 2;
        if (((int)(NativeSupport.raw(8818, v311))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v311 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v311);
            v35 = sub_46EF4360ED20(env, 8818, v52);
        }
        v287.m256i_i64[0] = v35;
        v287.m256i_i64[0] = SecretKeyFactory.getInstance(v287);
        v287.m256i_i32[2] = 8;
        v39 = new byte[8];
        v287.m256i_i64[1] = v39;
        if (v39 != 0) {
            v287.m256i_i64[2] = v39;
            v287.m256i_i32[6] = 0;
            v288 = (int)(SHIBYTE(wF.b));
            if ((v287.m256i_i32[6] >= v39.length) || (v287.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_300;
            }
            NativeSupport.setByteArrayRegion(v39, v287.m256i_u32[6], 1, v288);
            while (1) {
                v287.m256i_i64[2] = v287.m256i_i64[1];
                v287.m256i_i32[6] = 1;
                v288 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v287.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v287.m256i_i64[1].length;
                if ((v287.m256i_i32[6] >= v57) || (v287.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                if (0 >= 0xFF) {
                    v343 = *v287.m256i_i8;
                    *v287.m256i_i8 = v343;
                } else {
                    v54 = 0 + 1;
                }
                v287.m256i_i32[4] = ++v44;
                v287.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v287.m256i_i64[2] = new DESKeySpec();
                    if (v287.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v287.m256i_u64[2]) = *(v287.m256i_u64[1]);
                    v287.m256i_i64[1] = v287.m256i_i64[3];
                    v287.m256i_i64[2] = v287.m256i_i64[3];
                    v287.m256i_i64[3] = v287.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v287.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v287.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v287.m256i_i64[0] == 0) {
                        break;
                    }
                    v287.m256i_i64[0] = v287.m256i_i64[0].generateSecret(v287.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v287.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v287.m256i_i64[2] = v64;
                    v287.m256i_i32[6] = 8;
                    v287.m256i_i64[3] = new byte[8];
                    if (v287.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v287.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v287.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v285 == 0) {
                        break;
                    }
                    v285.init(v286);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v285 = 58;
                    v69 = new long[58];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v285 = 0;
                    if (((int)(NativeSupport.raw(8820, v310))) != 0) {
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
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v310 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v310);
                        v71 = sub_46EF4360ED20(env, 8820, v74);
                    }
                    v285 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v286 = 0;
                    v287.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v285 = v71.substring(v286);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(8832, v309))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v84 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v309 = v84.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v86 = NewGlobalRef(v309);
                        v83 = sub_46EF4360ED20(env, 8832, v86);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v285 != 0) {
                        v285 = v285.getBytes(v83);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v286 = 0;
                        v287.m256i_i64[0] = v285;
                        v287.m256i_i32[2] = 0;
                        if (v285 != 0) {
                            if ((v287.m256i_i32[2] < v285.length) && (v287.m256i_i32[2] >= 0)) {
                                v90 = GetPrimitiveArrayCritical(v285, 0);
                                v287.m256i_i32[0] = *(v90 + v287.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v285, v90, 2);
                                v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                                v287.m256i_i64[1] = v285;
                                v287.m256i_i32[4] = 1;
                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                    v92 = GetPrimitiveArrayCritical(v285, 0);
                                    v287.m256i_i32[2] = *(v92 + v287.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v285, v92, 2);
                                    v287.m256i_i64[2] = 2;
                                    v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                                    v287.m256i_i64[1] = v285;
                                    if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                        v94 = GetPrimitiveArrayCritical(v285, 0);
                                        v287.m256i_i32[2] = *(v94 + v287.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v285, v94, 2);
                                        v287.m256i_i64[2] = 3;
                                        v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                        v287.m256i_i64[1] = v285;
                                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                            v96 = GetPrimitiveArrayCritical(v285, 0);
                                            v287.m256i_i32[2] = *(v96 + v287.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v285, v96, 2);
                                            v287.m256i_i64[2] = 4;
                                            v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                            v287.m256i_i64[1] = v285;
                                            if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                v98 = GetPrimitiveArrayCritical(v285, 0);
                                                v287.m256i_i32[2] = *(v98 + v287.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v285, v98, 2);
                                                v287.m256i_i64[2] = 5;
                                                v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                                v287.m256i_i64[1] = v285;
                                                if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                    v100 = GetPrimitiveArrayCritical(v285, 0);
                                                    v287.m256i_i32[2] = *(v100 + v287.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v285, v100, 2);
                                                    v287.m256i_i64[2] = 6;
                                                    v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                                    v287.m256i_i64[1] = v285;
                                                    if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                        v102 = GetPrimitiveArrayCritical(v285, 0);
                                                        v287.m256i_i32[2] = *(v102 + v287.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v285, v102, 2);
                                                        v287.m256i_i64[2] = 7;
                                                        v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                        v287.m256i_i64[1] = v285;
                                                        if ((v287.m256i_i32[4] < v285.length) && (v287.m256i_i32[4] >= 0)) {
                                                            v104 = GetPrimitiveArrayCritical(v285, 0);
                                                            v287.m256i_i32[2] = *(v104 + v287.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v285, v104, 2);
                                                            v287.m256i_i64[0] = v287.m256i_u8[8];
                                                            v287.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                            v287.m256i_i64[0] = v287.m256i_i64[2];
                                                            v287.m256i_i32[2] = 8;
                                                            v106 = new byte[8];
                                                            v287.m256i_i64[1] = v106;
                                                            if (v106 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v107 = 0 + 1;
                                                            while (1) {
                                                                v304 = v285;
                                                                v287.m256i_i64[2] = v106;
                                                                v287.m256i_i32[6] = 0;
                                                                v288 = (int)(SHIBYTE(v287.m256i_u64[1]));
                                                                v119 = jni_558(env);
                                                                if (v287.m256i_i32[6] >= v119) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v106, v287.m256i_u32[6], 1, v288);
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v287.m256i_i32[6] = 1;
                                                                v288 = (int)(SBYTE6(v287.m256i_u64[1]));
                                                                v121 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v121) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v287.m256i_i32[6] = 2;
                                                                v288 = (int)(SBYTE5(v287.m256i_u64[1]));
                                                                v123 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v123) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v287.m256i_i32[6] = 3;
                                                                v125 = (int)(v287.m256i_u64[1] >>> 32);
                                                                v125 = SBYTE4(v287.m256i_u64[1]);
                                                                v126 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v126) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v125);
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v287.m256i_i32[6] = 4;
                                                                v128 = v287.m256i_u64[1] >> 24;
                                                                v128 = SBYTE3(v287.m256i_u64[1]);
                                                                v129 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v129) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v128);
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v287.m256i_i32[6] = 5;
                                                                v131 = v287.m256i_u64[1] >> 16;
                                                                v131 = SBYTE2(v287.m256i_u64[1]);
                                                                v132 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v132) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v131);
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v287.m256i_i32[6] = 6;
                                                                v134 = v287.m256i_u64[1] >> 8;
                                                                v134 = SBYTE1(v287.m256i_u64[1]);
                                                                v135 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v135) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v134);
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v287.m256i_i32[6] = 7;
                                                                v288 = (int)(((int)(v287.m256i_u64[1] >>> 32)) >>> 32);
                                                                v288 = (byte)v287.m256i_u64[1];
                                                                v137 = v287.m256i_i64[1].length;
                                                                if ((v287.m256i_i32[6] >= v137) || (v287.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v287.m256i_i64[1], v287.m256i_u32[6], 1, v288);
                                                                v287.m256i_i64[1] = v285;
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v287.m256i_i64[1] == 0) {
                                                                    // goto LABEL_299;
                                                                }
                                                                v287.m256i_i64[1] = v287.m256i_i64[1].doFinal(v287.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v287.m256i_i32[4] = 0;
                                                                if (v287.m256i_i64[1] == 0) {
                                                                    // goto LABEL_299;
                                                                }
                                                                v141 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[4] >= v141) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v142 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                                v287.m256i_i32[2] = *(v142 + v287.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v142, 2);
                                                                v287.m256i_i64[1] = ((long)v287.m256i_u32[2]) << 56;
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v287.m256i_i32[6] = 1;
                                                                v143 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v143) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v144 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                                v287.m256i_i32[4] = *(v144 + v287.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v144, 2);
                                                                v287.m256i_i64[3] = 2;
                                                                v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 48;
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v145 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v145) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v146 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                                v287.m256i_i32[4] = *(v146 + v287.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v146, 2);
                                                                v287.m256i_i64[3] = 3;
                                                                v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 40;
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v147 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v147) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v148 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                                v287.m256i_i32[4] = *(v148 + v287.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v148, 2);
                                                                v287.m256i_i64[3] = 4;
                                                                v287.m256i_i64[1] = ((long)v287.m256i_u8[16]) << 32;
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v149 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v149) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v150 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                                v287.m256i_i32[4] = *(v150 + v287.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v150, 2);
                                                                v287.m256i_i64[3] = 5;
                                                                v287.m256i_i64[1] = (int)(v287.m256i_i32[4] << 24);
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v151 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v151) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v152 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                                v287.m256i_i32[4] = *(v152 + v287.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v152, 2);
                                                                v287.m256i_i64[3] = 6;
                                                                v287.m256i_i64[1] = v287.m256i_u8[16] << 16;
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v153 = v287.m256i_i64[1].length;
                                                                if (v287.m256i_i32[6] >= v153) {
                                                                    break;
                                                                }
                                                                if (v287.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v154 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                                v287.m256i_i32[4] = *(v154 + v287.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v154, 2);
                                                                v287.m256i_i64[3] = 7;
                                                                v287.m256i_i64[1] = (int)(v287.m256i_i16[8] << 8);
                                                                v287.m256i_i64[2] = v287.m256i_i64[1];
                                                                v155 = v287.m256i_i64[1].length;
                                                                if ((v287.m256i_i32[6] >= v155) || (v287.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v156 = GetPrimitiveArrayCritical(v287.m256i_i64[1], 0);
                                                                v287.m256i_i32[4] = *(v156 + v287.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v287.m256i_i64[1], v156, 2);
                                                                v287.m256i_i64[3] = 255;
                                                                v287.m256i_i64[1] = v287.m256i_u8[16];
                                                                *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                                v287.m256i_i64[0] = v287.m256i_i64[2];
                                                                if (v54 >= 0xFF) {
                                                                } else {
                                                                    v157 = v54 + 1;
                                                                }
                                                                v303 = v157;
                                                                if (v287.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_299;
                                                                    }
                                                                    if ((((int)v286) >= v69.length) || (((int)v286) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v286, 1, v287.m256i_i64[0]);
                                                                    v285 = 8;
                                                                    v286 = v304;
                                                                    if (8 < ((int)v304)) {
                                                                        if (((int)v303) == 255) {
                                                                        } else {
                                                                            v198 = v303 + 1;
                                                                        }
                                                                        v286 = 8;
                                                                        v201 = 8 + 8;
                                                                        v287.m256i_i32[0] = 8 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(8834, v308))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v171 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v308 = v171.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v173 = NewGlobalRef(v308);
                                                                        v165 = sub_46EF4360ED20(env, 8834, v173);
                                                                    }
                                                                    v285 = sub_46EF4360F510(env, v165);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v285 == 0) {
                                                                        // goto LABEL_299;
                                                                    }
                                                                    if ((((int)v165) >= v285.length) || (((int)v165) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v165, 1, v287.m256i_i64[0]);
                                                                    v285 = 8;
                                                                    v286 = v304;
                                                                    if (8 >= ((int)v304)) {
                                                                        wF.c = v69;
                                                                        v210 = new ConcurrentHashMap();
                                                                        if (v210 != 0) {
                                                                            if (v210 == 0) {
                                                                                // goto LABEL_299;
                                                                            }
                                                                            super.<init>();
                                                                            wF.e = v210;
                                                                            v285 = 10890;
                                                                            v287.m256i_i64[0] = 0x21542E22B8D0C07C;
                                                                            v286 = wF.b ^ 0x215446561649FF07;
                                                                            if (((int)(NativeSupport.raw(8838, v306))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v218[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v225 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216.findStatic();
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
                                                                                v234 = new Class[2];
                                                                                v234[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v234[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v241 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v243 = new Object[3];
                                                                                v243[0] = v216;
                                                                                v243[1] = "t";
                                                                                v243[2] = v241;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v306 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v306 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v249 = NewGlobalRef(v306);
                                                                                v306 = sub_46EF4360ED20(env, 8838, v249);
                                                                            }
                                                                            v251 = new Object[2];
                                                                            v255 = Integer.valueOf();
                                                                            v251[0] = v255;
                                                                            v259 = Long.valueOf();
                                                                            v251[1] = v259;
                                                                            v263 = InternalUtil.invokeSpread();
                                                                            v285 = v263.intValue();
                                                                            wF.d = (int)v285;
                                                                            v270 = new Wm();
                                                                            if (v270 != 0) {
                                                                                v287.m256i_i32[0] = 0;
                                                                                v287.m256i_i64[1] = 0x4086800000000000;
                                                                                if (v270 == 0) {
                                                                                    // goto LABEL_299;
                                                                                }
                                                                                super.<init>(v287);
                                                                                v285 = DC.E(v270);
                                                                                if (v285 == 0) {
                                                                                    // goto LABEL_299;
                                                                                }
                                                                                v285 = v285.T(&RT.j);
                                                                                if (v285 == 0) {
                                                                                    // goto LABEL_299;
                                                                                }
                                                                                v285 = v285.K();
                                                                                wF.H = v285;
                                                                            }
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v303) == 255) {
                                                                    } else {
                                                                        v170 = v303 + 1;
                                                                    }
                                                                }
                                                                v286 = 8;
                                                                v114 = 8 + 8;
                                                                v287.m256i_i32[0] = v114;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_299;
                                                                }
                                                                v285 = v71.substring(v286);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(8836, v307))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v307 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v307);
                                                                    v176 = sub_46EF4360ED20(env, 8836, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v285 == 0) {
                                                                    // goto LABEL_299;
                                                                }
                                                                v285 = v285.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v286 = v107;
                                                                v287.m256i_i64[0] = v285;
                                                                v287.m256i_i32[2] = 0;
                                                                if (v285 == 0) {
                                                                    // goto LABEL_299;
                                                                }
                                                                if (v287.m256i_i32[2] >= v285.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v287.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v285, 0);
                                                                v287.m256i_i32[0] = *(v182 + v287.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v285, v182, 2);
                                                                v287.m256i_i64[0] = ((long)v287.m256i_u32[0]) << 56;
                                                                v287.m256i_i64[1] = v285;
                                                                v287.m256i_i32[4] = 1;
                                                                if (v287.m256i_i32[4] >= v285.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v287.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v285, 0);
                                                                v287.m256i_i32[2] = *(v184 + v287.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v285, v184, 2);
                                                                v287.m256i_i64[2] = 2;
                                                                v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 48;
                                                                v287.m256i_i64[1] = v285;
                                                                if (v287.m256i_i32[4] >= v285.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v287.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v285, 0);
                                                                v287.m256i_i32[2] = *(v186 + v287.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v285, v186, 2);
                                                                v287.m256i_i64[2] = 3;
                                                                v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 40;
                                                                v287.m256i_i64[1] = v285;
                                                                if (v287.m256i_i32[4] >= v285.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v287.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v285, 0);
                                                                v287.m256i_i32[2] = *(v188 + v287.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v285, v188, 2);
                                                                v287.m256i_i64[2] = 4;
                                                                v287.m256i_i64[0] = ((long)v287.m256i_u8[8]) << 32;
                                                                v287.m256i_i64[1] = v285;
                                                                if (v287.m256i_i32[4] >= v285.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v287.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v285, 0);
                                                                v287.m256i_i32[2] = *(v190 + v287.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v285, v190, 2);
                                                                v287.m256i_i64[2] = 5;
                                                                v287.m256i_i64[0] = (int)(v287.m256i_i32[2] << 24);
                                                                v287.m256i_i64[1] = v285;
                                                                if (v287.m256i_i32[4] >= v285.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v287.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v285, 0);
                                                                v287.m256i_i32[2] = *(v192 + v287.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v285, v192, 2);
                                                                v287.m256i_i64[2] = 6;
                                                                v287.m256i_i64[0] = v287.m256i_u8[8] << 16;
                                                                v287.m256i_i64[1] = v285;
                                                                if (v287.m256i_i32[4] >= v285.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v287.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v285, 0);
                                                                v287.m256i_i32[2] = *(v194 + v287.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v285, v194, 2);
                                                                v287.m256i_i64[2] = 7;
                                                                v287.m256i_i64[0] = (int)(v287.m256i_i16[4] << 8);
                                                                v287.m256i_i64[1] = v285;
                                                                if ((v287.m256i_i32[4] >= v285.length) || (v287.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v285, 0);
                                                                v287.m256i_i32[2] = *(v196 + v287.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v285, v196, 2);
                                                                *v287.m256i_i8 = v287.m256i_u8[8] | ((int)v287.m256i_u64[0]);
                                                                *(v287.m256i_u64[1]) = *v287.m256i_i8;
                                                                v287.m256i_i64[0] = v287.m256i_i64[2];
                                                                v287.m256i_i32[2] = 8;
                                                                v287.m256i_i64[1] = new byte[8];
                                                                v107 = v107 + 1;
                                                                if (v287.m256i_i64[1] == 0) {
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
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_299:
            // label LABEL_300:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
