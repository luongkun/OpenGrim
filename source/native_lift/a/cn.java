package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/cn
public class cn implements tb {

    private static int Z; // I
    private WJ U; // La/WJ;
    private Re I; // La/Re;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public cn(WJ arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef377eb0e0  ((La/Re;)V)
    // lift confidence: high
    public void t(Re arg0) {
        self.I = arg0;
    }

    // native EA: 0x46ef377eb1d0  ((La/y8;)La/CFv;)
    // lift confidence: low
    public CFv T(y8 arg0) {
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v30;
            long v34;
            long v39;
            long v46;
            long v48;
            long v51;
            long v56;
            long v66;
            long v72;
            long v75;
            long v77;
            long v83;
            long v90;
            long v96;
            long v98;
            long v102;
            long v104;
            long v109;
            long v110;
            long v132;
            long v137;
            long v138;
            long v142;
            int v147;
            long v160;
            long v162;
            long v171;
            long v174;
            long v176;
            long v178;
            long v181;
            long v189;
            long v196;
            long v198;
            long v204;
            long v210;
            long v216;
            long v228;
            long v231;
            long v242;
            long v247;
            long v252;
            long v258;
            long v264;
            long v272;
            long v276;
            long v284;
            long v286;
            long v290;
            long v293;
            long v299;
            long v309;
            long v319;
            long v321;
            long v325;
            long v340;
            long v342;
            long v343;
            long v353;
            long v356;
            long v361;
            long v363;
            long v364;
            long v366;
            long v367;
            long v369;
            long v371;
            long v375;
            long v377;
            long v378;
            long v381;
            long v385;
            long v392;
            long v393;
            long v398;
            long v400;
            long v403;
            long v405;
            long v411;
            long v413;
            long v415;
            long v417;
            long v419;
            long v427;
            long v433;
            long v436;
            long v439;
            long v445;
            long v447;
            long v448;
            long v452;
            byte v456;
            long v457;
            long v461;
            long v463;
            long v470;
            long v475;
            long v484;
            long v486;
            long v492;
            long v494;
            long v499;
            long v500;
            long v504;
            long v505;
            long v507;
            long v513;
            long v514;
            long v518;
            long v519;
            long v521;
            long v523;
            long v525;
            long v527;
            long v528;
            long v535;
            long v537;
            long v543;
            long v544;
            long v549;
            long v551;
            long v554;
            long v556;
            long v562;
            long v567;
            long v570;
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
            long v617;
            long v619;
            long v625;
            long v626;
            long v630;
            long v654;
            int v662;
            long v678;
            long v681;
            long v691;
            long v693;
            long v697;
            long v698;
            long v700;
            long v703;
            long v712;
            Object[] v714 = new Object[4];
            Object[] v715 = new Object[4];
            long v737;
            long v738;
            long v739;
            long v741;
            long v743;
            long v744;
            long v745;
            long v746;
            long v747;
            long v748;
            long v749;
            long v750;
            long v751;
            long v752;
            long v753;
            long v754;
            long v755;
            long v756;
            long v757;
            long v758;
            long v759;
            long v760;
            long v763;

        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (cn.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v747 = cn.a ^ 0x6540F1A39DF9;
        if (cn.Z == 0) {
            // goto LABEL_4;
        }
        v755 = cn.Z;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)v755) < 0) {
            sub_46EF43746ED0(stack, (int)v755);
            if (v714[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        v755 = new int[0];
        if (v755 == 0) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(56068, v763))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v46 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v48 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v51 = env;
            NativeSupport.raw(a1, v48, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v48[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v48[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v56 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (cn.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v749 = v46.findStatic();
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
            v66 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v72 = GetStaticObjectField(Long.class);
            v66[0] = v72;
            v66[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v77 = new Object[3];
            v77[0] = v46;
            v77[1] = "\u00e5";
            v77[2] = v75;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v763 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v763 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v83 = NewGlobalRef(v763);
            v763 = sub_46EF4360ED20(a1, 56068, v83);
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
        v755 = (int)(v23.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cn.class == 0) {
            // goto LABEL_4;
        }
        v756 = cn.Z;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)v756) < 0) {
            sub_46EF43746ED0(stack, (int)v756);
            if (v715[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        v26 = new int[0];
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v741 = v755;
        if (PZ.class == 0) {
            // goto LABEL_4;
        }
        v30 = new PZ();
        if (v30 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v34 = new ArrayList();
        if (v34 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (self.I == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.I != 0) {
            if (CPW.class == 0) {
                // goto LABEL_4;
            }
            v39 = new CPW();
            if (v39 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            super.<init>(self.I);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (y8.class == 0) {
            // goto LABEL_4;
        }
        if (self.d == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_661;
        }
        v755 = arg0.d();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(56082, v763))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v744 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            v160 = env;
            v754 = NativeSupport.raw(a1, Boolean.class);
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v162 = new Class[1];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v162[0] = Object.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v751 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (cn.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v171 = new Class[1];
            if (i9.class == 0) {
                // goto LABEL_4;
            }
            v174 = env;
            NativeSupport.raw(a1, v171, 0);
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v691 = (int)(((int)(v171 >>> 32)) >>> 32);
            v176 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v691 = 6;
            v746 = MethodHandleNatives.linkMethodHandleConstant();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v178 = new Class[1];
            v178[0] = i9.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v753 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CallSite.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v181 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v181[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v181[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v181[2] = MethodType.class;
            v181[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v181[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v181[5] = MethodType.class;
            v189 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v744 = v744.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v693 = new Class[0];
            v196 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v198 = new Object[6];
            v198[0] = v744;
            v198[1] = "test";
            v198[2] = v196;
            v198[3] = v751;
            v198[4] = v746;
            v198[5] = v753;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v763 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v763 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v204 = NewGlobalRef(v763);
            v763 = sub_46EF4360ED20(a1, 56082, v204);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v90 = new Object[0];
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v96 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(56084, v763))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v754 = Object.lookup();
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
            v210 = new Class[4];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v216 = GetStaticObjectField(Integer.class);
            v210[0] = v216;
            v210[1] = Integer.TYPE;
            v210[2] = Integer.TYPE;
            if (i9.class == 0) {
                // goto LABEL_4;
            }
            v210[3] = i9.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v746 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (cn.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandleNatives.linkMethodHandleConstant == 0) {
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
            v228 = new Class[10];
            if (y8.class == 0) {
                // goto LABEL_4;
            }
            v231 = env;
            NativeSupport.raw(a1, v228, 0, y8.class);
            if (int[].class == 0) {
                // goto LABEL_4;
            }
            v228[1] = int[].class;
            v228[2] = int[].class;
            if (PZ.class == 0) {
                // goto LABEL_4;
            }
            v228[3] = PZ.class;
            if (List.class == 0) {
                // goto LABEL_4;
            }
            v228[4] = List.class;
            if (CPW.class == 0) {
                // goto LABEL_4;
            }
            v228[5] = CPW.class;
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v242 = GetStaticObjectField(Integer.class);
            v228[6] = v242;
            v228[7] = Integer.TYPE;
            v228[8] = Integer.TYPE;
            if (i9.class == 0) {
                // goto LABEL_4;
            }
            v228[9] = i9.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v247 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v753 = MethodHandleNatives.linkMethodHandleConstant();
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
            v252 = new Class[4];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_4;
            }
            v258 = GetStaticObjectField(Integer.class);
            v252[0] = v258;
            v252[1] = Integer.TYPE;
            v252[2] = Integer.TYPE;
            if (i9.class == 0) {
                // goto LABEL_4;
            }
            v252[3] = i9.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v750 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CallSite.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v264 = new Class[6];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v264[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v264[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v264[2] = MethodType.class;
            v264[3] = MethodType.class;
            if (MethodHandle.class == 0) {
                // goto LABEL_4;
            }
            v264[4] = MethodHandle.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v264[5] = MethodType.class;
            v272 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (LambdaMetafactory.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v754 = v754.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0G.class == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v276 = new Class[6];
            if (y8.class == 0) {
                // goto LABEL_4;
            }
            v276[0] = y8.class;
            if (int[].class == 0) {
                // goto LABEL_4;
            }
            v276[1] = int[].class;
            v276[2] = int[].class;
            if (PZ.class == 0) {
                // goto LABEL_4;
            }
            v276[3] = PZ.class;
            if (List.class == 0) {
                // goto LABEL_4;
            }
            v276[4] = List.class;
            if (CPW.class == 0) {
                // goto LABEL_4;
            }
            v276[5] = CPW.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v284 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v286 = new Object[6];
            v286[0] = v754;
            v286[1] = "T";
            v286[2] = v284;
            v286[3] = v746;
            v286[4] = v753;
            v286[5] = v750;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v763 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v763 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v290 = NewGlobalRef(v763);
            v763 = sub_46EF4360ED20(a1, 56084, v290);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v98 = new Object[6];
        v98[0] = arg0;
        v98[1] = v755;
        v98[2] = v26;
        v98[3] = v30;
        v98[4] = v34;
        v98[5] = 0;
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        v102 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(56087, v763))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v754 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v293 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v293[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v293[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v293[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v299 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (cn.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v754 = v754.findStatic();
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
            v309 = new Class[5];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v309[0] = Object.class;
            v309[1] = Object.class;
            v309[2] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v309[3] = Long.TYPE;
            v309[4] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v319 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v321 = new Object[3];
            v321[0] = v754;
            v321[1] = "\u00e5";
            v321[2] = v319;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v763 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v763 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v325 = NewGlobalRef(v763);
            v763 = sub_46EF4360ED20(a1, 56087, v325);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v104 = new Object[5];
        v104[0] = v755;
        v104[1] = v96;
        v104[2] = v102;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v109 = Long.valueOf();
        v104[3] = v109;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v110 = Long.valueOf();
        v104[4] = v110;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        InternalUtil.invokeSpread();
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
        if (v34 == 0) {
            // goto LABEL_661;
        }
        v755 = v34.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v739 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v755 == 0) {
                // goto LABEL_661;
            }
            v755 = (int)(v755.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v755) == 0) {
                // goto LABEL_292;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v755 == 0) {
                // goto LABEL_625;
            }
            v755 = v755.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (wX.class == 0) {
                // goto LABEL_4;
            }
            if ((v755 instanceof wX) == 0) {
                break;
            }
            v756 = v741;
            if (((int)v741) == 0) {
                // label LABEL_292:
                v752 = 0;
                if (y8.class == 0) {
                    // goto LABEL_4;
                }
                if (self.d == 0) {
                    // goto LABEL_4;
                }
                if (arg0 == 0) {
                    // goto LABEL_661;
                }
                v755 = arg0.d();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (cn.class == 0) {
                    // goto LABEL_4;
                }
                if (cn.l == 0) {
                    // goto LABEL_4;
                }
                v755 = cn.l(v755);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v738 = v755;
                v755 = arg0.d();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                v756 = v738;
                if (((int)(NativeSupport.raw(56103, v763))) != 0) {
                    // label LABEL_393:
                    v447 = env;
                    if (Object.class == 0) {
                        // label LABEL_473:
                        v519 = NativeSupport.raw(a1);
                        // goto LABEL_474;
                    }
                    v448 = NativeSupport.raw(a1, 1, Object.class, 0);
                    v448[0] = v30;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_472;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_472;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_472;
                    }
                    v452 = InternalUtil.invokeSpread();
                    v447 = env;
                    NativeSupport.raw(a1, m7.class, m7.r, v755);
                    v756 = v741;
                    if ((((int)v741) == 0) || (0 != 0)) {
                        if (CPW.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.E == 0) {
                            // goto LABEL_4;
                        }
                        if (0 == 0) {
                            // goto LABEL_625;
                        }
                        v755 = 0.E();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                    } else {
                        if (wV.class == 0) {
                            // goto LABEL_639;
                        }
                        if (wV.class == 0) {
                            // goto LABEL_639;
                        }
                        v567 = env;
                        if (wV.M == 0) {
                            // goto LABEL_663;
                        }
                        v755 = NativeSupport.raw(a1, wV.class, wV.M);
                        if (NativeSupport.hasException()) {
                            v367 = NativeSupport.exceptionOccurred();
                            v521 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_634;
                            }
                            if ((NativeSupport.raw(a1, v367, Pl.class)) == 0) {
                                // goto LABEL_669;
                            }
                            // goto LABEL_666;
                        }
                    }
                    if (wV.class == 0) {
                        // goto LABEL_4;
                    }
                    if (wV.V == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v755 == wV.V) {
                        if (CPW.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.w == 0) {
                            // goto LABEL_4;
                        }
                        if (0 != 0) {
                            v755 = 0.w();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (List.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.iterator == 0) {
                                // goto LABEL_4;
                            }
                            if (v755 != 0) {
                                v755 = v755.iterator();
                                do {
                                    v754 = v752;
                                    if (self.hasNext == 0) {
                                        break;
                                    }
                                    if (v755 == 0) {
                                        // goto LABEL_625;
                                    }
                                    v755 = (int)(v755.hasNext());
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (((int)v755) == 0) {
                                        // goto LABEL_641;
                                    }
                                    if (self.next == 0) {
                                        break;
                                    }
                                    if (v755 == 0) {
                                        // goto LABEL_625;
                                    }
                                    v755 = v755.next();
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (wX.class == 0) {
                                        break;
                                    }
                                    if ((v755 instanceof wX) == 0) {
                                        // goto LABEL_626;
                                    }
                                    v755 = v741;
                                    if (pr.class == 0) {
                                        break;
                                    }
                                    v654 = new pr();
                                    if (v654 == 0) {
                                        break;
                                    }
                                    if (Sm.class == 0) {
                                        break;
                                    }
                                    if (Sm.n == 0) {
                                        break;
                                    }
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (pr.class == 0) {
                                        break;
                                    }
                                    if (self. >= init>) {
                                        break;
                                    }
                                    if (v654 == 0) {
                                        // goto LABEL_625;
                                    }
                                    super.<init>(v755);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (PZ.class == 0) {
                                        break;
                                    }
                                    if (self.g == 0) {
                                        break;
                                    }
                                    if (v30 == 0) {
                                        // goto LABEL_625;
                                    }
                                    v30.g(v654);
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (((int)v755) == 0) {
                                        // goto LABEL_641;
                                    }
                                    if (((int)v754) >= 0xFF) {
                                    } else {
                                        v662 = v754 + 1;
                                    }
                                    v745 = v662;
                                } while (Iterator.class != 0);
                                // goto LABEL_4;
                            }
                        }
                        // goto LABEL_625;
                    }
                    // label LABEL_641:
                    if (CFv.class == 0) {
                        // goto LABEL_4;
                    }
                    v678 = new CFv();
                    if (v678 == 0) {
                        // goto LABEL_4;
                    }
                    if (Wp.class == 0) {
                        // goto LABEL_4;
                    }
                    v681 = new Wp();
                    if (v681 == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v681 != 0) {
                        super.<init>(self);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (PZ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.q == 0) {
                            // goto LABEL_4;
                        }
                        if (v745 != 0) {
                            v758 = v745.q();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (self.U == 0) {
                                // goto LABEL_4;
                            }
                            if (v745 != 0) {
                                v759 = v745.U();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v760 = v738;
                                if (CFv.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self. >= init>) {
                                    // goto LABEL_4;
                                }
                                if (v678 != 0) {
                                    super.<init>(v681);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (0 != 0) {
                                        PopLocalFrame(v678);
                                    }
                                    return null;
                                }
                            }
                        }
                    }
                    // label LABEL_661:
                    // goto LABEL_662;
                    // goto LABEL_4;
                    // goto LABEL_403;
                    // goto LABEL_473;
                    // goto LABEL_472;
                    // label LABEL_403:
                    v353 = env;
                    // goto LABEL_404;
                }
                if (Object.class == 0) {
                    // goto LABEL_403;
                }
                if (lookup == 0) {
                    // goto LABEL_403;
                }
                v739 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                if (Void.class == 0) {
                    // goto LABEL_403;
                }
                v340 = env;
                if (Void.TYPE == 0) {
                    // goto LABEL_323;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v342 = env;
                v343 = NativeSupport.raw(a1, 1, Class.class, 0);
                v342 = env;
                NativeSupport.raw(a1, v343, 0, Object.class);
                if (MethodType.class == 0) {
                    // goto LABEL_403;
                }
                if (MethodType.methodType == 0) {
                    // goto LABEL_403;
                }
                v737 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                if (cn.class == 0) {
                    // goto LABEL_403;
                }
                if (MethodHandleNatives.class == 0) {
                    // goto LABEL_403;
                }
                v353 = env;
                if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                    // label LABEL_404:
                    v366 = NativeSupport.raw(a1);
                    // goto LABEL_469;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v342 = env;
                v356 = NativeSupport.raw(a1, 2, Class.class, 0);
                v342 = env;
                NativeSupport.raw(a1, v356, 0, PZ.class);
                v342 = env;
                NativeSupport.raw(a1, v356, 1, wX.class);
                if (MethodType.class == 0) {
                    // goto LABEL_403;
                }
                v697 = (int)(((int)(v356 >>> 32)) >>> 32);
                v361 = MethodType.methodType();
                v363 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_467;
                }
                v712 = NativeSupport.raw(a1, "lambda$read$1");
                v697 = 6;
                v364 = MethodHandleNatives.linkMethodHandleConstant();
                v340 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_323:
                    v366 = NativeSupport.raw(a1);
                    // label LABEL_469:
                    v521 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_634;
                    }
                    if ((NativeSupport.raw(a1, v366, Pl.class)) == 0) {
                        // goto LABEL_669;
                    }
                    // goto LABEL_476;
                }
                NativeSupport.raw(a1, Void.class, Void.TYPE);
                v342 = env;
                if (Class.class == 0) {
                    // goto LABEL_468;
                }
                v415 = NativeSupport.raw(a1, 1, Class.class, 0, v697, cn.class, v712, v361);
                v415[0] = wX.class;
                if (MethodType.class == 0) {
                    // goto LABEL_403;
                }
                v417 = MethodType.methodType();
                // goto LABEL_403;
                v342 = env;
                if (Class.class == 0) {
                    // goto LABEL_468;
                }
                v419 = NativeSupport.raw(a1, 6, Class.class, 0, v415);
                v342 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_468;
                }
                NativeSupport.raw(a1, v419, 0, MethodHandles.Lookup.class);
                v342 = env;
                if (String.class == 0) {
                    // goto LABEL_468;
                }
                NativeSupport.raw(a1, v419, 1, String.class);
                v342 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_468;
                }
                NativeSupport.raw(a1, v419, 2, MethodType.class);
                v419[3] = MethodType.class;
                v342 = env;
                if (MethodHandle.class == 0) {
                    // goto LABEL_468;
                }
                NativeSupport.raw(a1, v419, 4, MethodHandle.class);
                v342 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_468;
                }
                NativeSupport.raw(a1, v419, 5, MethodType.class);
                v427 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                // goto LABEL_403;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_403;
                }
                v363 = env;
                if (self.findStatic == 0) {
                    // label LABEL_467:
                    v366 = NativeSupport.raw(a1);
                    // goto LABEL_469;
                }
                v700 = NativeSupport.raw(a1, "metafactory");
                v743 = v739.findStatic();
                // goto LABEL_403;
                v342 = env;
                v433 = NativeSupport.raw(a1, 1, Class.class, 0, v700, v427);
                v342 = env;
                NativeSupport.raw(a1, v433, 0, PZ.class);
                if (MethodType.class == 0) {
                    // goto LABEL_403;
                }
                v436 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                v342 = env;
                v439 = NativeSupport.raw(a1, 6, Object.class, 0, v433);
                v439[0] = v739;
                v439[1] = "accept";
                v439[2] = v436;
                v439[3] = v737;
                v439[4] = v364;
                v439[5] = v417;
                if (InternalUtil.class == 0) {
                    // goto LABEL_403;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_403;
                }
                v763 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_403;
                }
                v763 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                v445 = NewGlobalRef(v763);
                v763 = sub_46EF4360ED20(a1, 56103, v445);
                // goto LABEL_393;
                // label LABEL_468:
                v366 = NativeSupport.raw(a1);
                // goto LABEL_469;
                v413 = env;
                if (NullPointerException.class == 0) {
                    v519 = NativeSupport.raw(a1);
                    // label LABEL_474:
                    v523 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_668;
                    }
                    if ((NativeSupport.raw(a1, v519, Pl.class)) == 0) {
                        // goto LABEL_669;
                    }
                    // label LABEL_476:
                    if (((int)(NativeSupport.raw(56105, v763))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_639;
                        }
                        if (lookup == 0) {
                            // goto LABEL_639;
                        }
                        v525 = Object.lookup();
                        // goto LABEL_639;
                        v527 = env;
                        if (Class.class == 0) {
                            // goto LABEL_636;
                        }
                        v528 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v527 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_636;
                        }
                        NativeSupport.raw(a1, v528, 0, MethodHandles.Lookup.class);
                        v527 = env;
                        if (String.class == 0) {
                            // goto LABEL_636;
                        }
                        NativeSupport.raw(a1, v528, 1, String.class);
                        v527 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_636;
                        }
                        NativeSupport.raw(a1, v528, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_639;
                        }
                        v535 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_639;
                        }
                        // goto LABEL_639;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_639;
                        }
                        v537 = env;
                        if (self.findStatic == 0) {
                            v570 = NativeSupport.raw(a1);
                            // goto LABEL_664;
                        }
                        v703 = NativeSupport.raw(a1, aBxes);
                        v748 = v525.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_639;
                        }
                        if (Pl.class == 0) {
                            v367 = NativeSupport.exceptionOccurred();
                            // goto LABEL_669;
                        }
                        v543 = env;
                        if (Class.class == 0) {
                            // goto LABEL_505;
                        }
                        v544 = NativeSupport.raw(a1, 3, Class.class, 0, v703, v535);
                        v543 = env;
                        if (Object.class == 0) {
                            // goto LABEL_505;
                        }
                        NativeSupport.raw(a1, v544, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_504;
                        }
                        v549 = env;
                        if (Long.TYPE == 0) {
                            v562 = NativeSupport.raw(a1);
                            // goto LABEL_522;
                        }
                        v551 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v544[1] = v551;
                        v544[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_504;
                        }
                        v554 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_504;
                        }
                        v543 = env;
                        if (Object.class == 0) {
                            // label LABEL_505:
                            v562 = NativeSupport.raw(a1);
                            // goto LABEL_522;
                        }
                        v556 = NativeSupport.raw(a1, 3, Object.class, 0, v544);
                        v556[0] = v525;
                        v556[1] = "\u00e5";
                        v556[2] = v554;
                        // label LABEL_504:
                        v562 = NativeSupport.exceptionOccurred();
                        // label LABEL_522:
                        if ((v562 instanceof Pl) == 0) {
                            // goto LABEL_564;
                        }
                        // goto LABEL_524;
                        v617 = NewGlobalRef(v763);
                        v763 = sub_46EF4360ED20(a1, 56105, v617);
                    }
                    v527 = env;
                    v619 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v619[0] = v562;
                    if (Long.class == 0) {
                        // goto LABEL_639;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_639;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_639;
                    }
                    v625 = Long.valueOf();
                    v619[1] = v625;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_639;
                    }
                    v626 = Long.valueOf();
                    v619[2] = v626;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_639;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_639;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_639;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_639;
                    }
                    v630 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_639;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_639;
                    }
                    if (v630 != 0) {
                        Throw();
                        // label LABEL_639:
                        v570 = NativeSupport.exceptionOccurred();
                        // goto LABEL_664;
                    }
                    v567 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_639;
                    // label LABEL_663:
                    v570 = NativeSupport.raw(a1);
                    // label LABEL_664:
                    v523 = env;
                    if ((NativeSupport.raw(a1, v570, Pl.class)) == 0) {
                        // goto LABEL_669;
                    }
                    // label LABEL_666:
                    // label LABEL_524:
                    if (((int)(NativeSupport.raw(56106, v763))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v573 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v575 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v575[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v575[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v575[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v582 = MethodType.methodType();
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
                        v747 = v573.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v587 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v587[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v587[1] = Long.TYPE;
                        v587[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v596 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v598 = new Object[3];
                        v598[0] = v573;
                        v598[1] = "\u00e5";
                        v598[2] = v596;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v763 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v763 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v604 = NewGlobalRef(v763);
                        v763 = sub_46EF4360ED20(a1, 56106, v604);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v606 = new Object[3];
                    v606[0] = v570;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v611 = Long.valueOf();
                    v606[1] = v611;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v612 = Long.valueOf();
                    v606[2] = v612;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v616 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v616 != 0) {
                        // label LABEL_451:
                        Throw();
                        // goto LABEL_4;
                    }
                    // goto LABEL_661;
                    // label LABEL_668:
                    NativeSupport.raw(a1);
                    // goto LABEL_669;
                    // label LABEL_636:
                    v570 = NativeSupport.raw(a1);
                    // goto LABEL_664;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_472:
                v519 = NativeSupport.exceptionOccurred();
                // goto LABEL_474;
            }
            if (cn.class == 0) {
                v367 = NativeSupport.exceptionOccurred();
                v369 = env;
                if ((NativeSupport.raw(a1, v367, Pl.class)) == 0) {
                    if ((v367 instanceof Pl) != 0) {
                        // label LABEL_633:
                        // label LABEL_412:
                        if (((int)(NativeSupport.raw(56099, v763))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v461 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v463 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v463[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v463[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v463[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v470 = MethodType.methodType();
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
                            v747 = v461.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v475 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v475[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v475[1] = Long.TYPE;
                            v475[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v484 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v486 = new Object[3];
                            v486[0] = v461;
                            v486[1] = "\u00e5";
                            v486[2] = v484;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v763 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v763 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v492 = NewGlobalRef(v763);
                            v763 = sub_46EF4360ED20(a1, 56099, v492);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v494 = new Object[3];
                        v494[0] = v367;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v499 = Long.valueOf();
                        v494[1] = v499;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v500 = Long.valueOf();
                        v494[2] = v500;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v504 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v504 != 0) {
                            // goto LABEL_451;
                        }
                        // label LABEL_625:
                        // goto LABEL_627;
                    }
                    // label LABEL_669:
                    Throw(v367);
                    // goto LABEL_4;
                }
                // label LABEL_332:
                if (((int)(NativeSupport.raw(56091, v763))) != 0) {
                    // goto LABEL_453;
                }
                if (Object.class == 0) {
                    // goto LABEL_518;
                }
                if (lookup == 0) {
                    // goto LABEL_518;
                }
                v375 = Object.lookup();
                // goto LABEL_518;
                v377 = env;
                if (Class.class == 0) {
                    // goto LABEL_515;
                }
                v378 = NativeSupport.raw(a1, 3, Class.class, 0);
                v377 = env;
                // label LABEL_515:
                v457 = NativeSupport.raw(a1);
                // goto LABEL_630;
                NativeSupport.raw(a1, v378, 2, v381);
                if (methodType == 0) {
                    // goto LABEL_518;
                }
                v385 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                // goto LABEL_518;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_518;
                }
                v137 = env;
                if (self.findStatic == 0) {
                    // label LABEL_406:
                    v457 = NativeSupport.raw(a1);
                    // goto LABEL_630;
                }
                v698 = NativeSupport.raw(a1, aBxes);
                v748 = v375.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                v392 = env;
                v393 = NativeSupport.raw(a1, 3, Class.class, 0, v698, v385);
                v392 = env;
                NativeSupport.raw(a1, v393, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_360:
                    v411 = NativeSupport.exceptionOccurred();
                    // goto LABEL_410;
                }
                v398 = env;
                if (Long.TYPE == 0) {
                    v411 = NativeSupport.raw(a1);
                    // label LABEL_410:
                    if ((v411 instanceof Pl) != 0) {
                        // goto LABEL_412;
                    }
                    // label LABEL_564:
                    Throw(v411);
                    // goto LABEL_4;
                }
                v400 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v393[1] = v400;
                v393[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_360;
                }
                v403 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                v392 = env;
                v405 = NativeSupport.raw(a1, 3, Object.class, 0, v393);
                v405[0] = v375;
                v405[1] = "\u00e5";
                v405[2] = v403;
                if (InternalUtil.class == 0) {
                    // goto LABEL_360;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_360;
                }
                v763 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_360;
                }
                v763 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                v505 = NewGlobalRef(v763);
                v763 = sub_46EF4360ED20(a1, 56091, v505);
                // label LABEL_453:
                v377 = env;
                v507 = NativeSupport.raw(a1, 3, Object.class, 0);
                v507[0] = v411;
                v513 = Long.valueOf();
                v507[1] = v513;
                v514 = Long.valueOf();
                v507[2] = v514;
                v518 = InternalUtil.invokeSpread();
                if (v518 != 0) {
                    Throw();
                } else {
                    // label LABEL_516:
                    v142 = env;
                    if (NullPointerException.class == 0) {
                        // label LABEL_629:
                        v457 = NativeSupport.raw(a1);
                        // label LABEL_630:
                        v521 = env;
                        v456 = NativeSupport.raw(a1, v457, Pl.class);
                        // label LABEL_632:
                        if (v456 != 0) {
                            // goto LABEL_633;
                        }
                        // goto LABEL_669;
                        // label LABEL_634:
                        NativeSupport.raw(a1);
                        // goto LABEL_669;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_518:
                v457 = NativeSupport.exceptionOccurred();
                // goto LABEL_630;
                // goto LABEL_515;
                v411 = NativeSupport.raw(a1);
                // goto LABEL_410;
                v367 = NativeSupport.exceptionOccurred();
                // label LABEL_408:
                // goto LABEL_669;
                // label LABEL_362:
                NativeSupport.raw(a1);
                // goto LABEL_408;
            }
            if (cn.class == 0) {
                // goto LABEL_329;
            }
            v132 = env;
            if (cn.w == 0) {
                // label LABEL_328:
                v371 = NativeSupport.raw(a1);
                // goto LABEL_330;
            }
            v757 = NativeSupport.raw(a1, cn.class, cn.w, v747);
            if (NativeSupport.hasException()) {
                // goto LABEL_329;
            }
            if (ej.class == 0) {
                // goto LABEL_329;
            }
            if (ej.class == 0) {
                // goto LABEL_329;
            }
            v132 = env;
            if (ej.D == 0) {
                // goto LABEL_328;
            }
            v755 = NativeSupport.raw(a1, ej.class, ej.D, v518);
            if (NativeSupport.hasException()) {
                // label LABEL_329:
                v371 = NativeSupport.exceptionOccurred();
                // label LABEL_330:
                v369 = env;
                if ((NativeSupport.raw(a1, v371, Pl.class)) == 0) {
                    v456 = v371 instanceof Pl;
                    // goto LABEL_632;
                }
                // goto LABEL_332;
                // goto LABEL_362;
            }
            if (((int)v755) != 0) {
                v137 = env;
                if (pr.class == 0) {
                    // goto LABEL_406;
                }
                v138 = NativeSupport.raw(a1, pr.class);
                if (v138 == 0) {
                    // goto LABEL_518;
                }
                if (Sm.class == 0) {
                    // goto LABEL_518;
                }
                if (Sm.class == 0) {
                    // goto LABEL_518;
                }
                v142 = env;
                if (Sm.d == 0) {
                    // goto LABEL_629;
                }
                v759 = NativeSupport.raw(a1, Sm.class, Sm.d);
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                if (pr.class == 0) {
                    // goto LABEL_518;
                }
                if (pr.class == 0) {
                    // goto LABEL_518;
                }
                if (self. >= init>) {
                    // goto LABEL_518;
                }
                if (v138 == 0) {
                    // goto LABEL_516;
                }
                super.<init>(v755);
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
                if (PZ.class == 0) {
                    // goto LABEL_518;
                }
                if (self.g == 0) {
                    // goto LABEL_518;
                }
                if (v30 == 0) {
                    // goto LABEL_516;
                }
                v30.g(v138);
                if (NativeSupport.hasException()) {
                    // goto LABEL_518;
                }
            }
            v755 = v741;
            if (((int)v739) >= 0xFF) {
            } else {
                v147 = v739 + 1;
            }
            v752 = v147;
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        // label LABEL_626:
        // label LABEL_627:
        // label LABEL_662:
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef377f3c80  ((La/M;La/CFv;)V)
    // lift confidence: high
    public void e(M arg0, CFv arg1) {
        if (self.U != 0) {
            self.U.d(arg0, arg1);
        }
    }

    // native EA: 0x46ef377f3e50  (()V)
    // lift confidence: high
    public void X() {
        if (self.U != 0) {
            self.U.M();
        }
    }

    // native EA: 0x46ef377f4030  (()Z)
    // lift confidence: medium
    public boolean d() {
        return true;
    }

    // native EA: 0x46ef377f4040  ((La/yV;)I)
    // lift confidence: low
    private static int l(yV arg0) {
        // assembly fallback; JNI calls observed: CallStaticVoidMethodA x1, ExceptionCheck x162, GetArrayLength x6, GetPrimitiveArrayCritical x1, GetStaticLongField x1, GetStaticObjectField x53, NewGlobalRef x15, NewIntArray x1, NewObjectArray x60, NewStringUTF x30, ReleasePrimitiveArrayCritical x1, SetIntArrayRegion x5, SetObjectArrayElement x188, ThrowNew x1
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef377fd630  ((La/y8;La/wX;)La/sG;)
    // lift confidence: low
    private static sG w(y8 arg0, wX arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            byte v23;
            long v25;
            long v27;
            byte v30;
            long v32;
            long v35;
            long v37;
            long v39;
            long v40;
            long v43;
            long v47;
            long v49;
            long v54;
            long v59;
            long v61;
            long v64;
            long v66;
            long v72;
            long v74;
            long v75;
            long v77;
            long v81;
            long v82;
            long v87;
            long v90;
            long v92;
            long v99;
            long v104;
            long v109;
            long v112;
            long v114;
            long v120;
            long v122;
            long v123;
            long v129;
            long v130;
            long v134;
            byte v136;
            long v138;
            long v140;
            long v141;
            long v144;
            long v148;
            long v150;
            long v155;
            long v160;
            long v162;
            long v165;
            long v167;
            long v173;
            long v175;
            long v176;
            long v182;
            long v183;
            long v188;
            long v190;
            long v192;
            long v199;
            long v201;
            long v207;
            long v209;
            long v210;
            long v216;
            long v219;
            long v221;
            long v227;
            long v230;
            long v236;
            long v237;
            long v241;
            byte v243;
            int v244;
            long v249;
            long v251;
            long v254;
            long v259;
            long v266;
            long v272;
            long v275;
            long v277;
            long v283;
            long v284;
            long v285;
            long v286;
            long v288;
            long v290;
            byte v294;
            long v298;
            long v299;
            long v305;
            long v306;
            long v310;
            long v312;
            long v313;
            long v315;
            long v316;
            long v317;
            long v318;
            long v322;
            long v327;
            long v328;
            long v332;
            long v339;
            long v342;
            long v346;
            long v348;
            long v353;
            long v354;
            long v359;
            long v361;
            long v365;
            long v366;
            long v368;
            long v370;
            long v376;
            long v377;
            long v381;
            long v384;
            long v386;
            long v393;
            long v398;
            long v401;
            long v409;
            long v411;
            long v417;
            long v419;
            long v421;
            long v428;
            long v433;
            long v436;
            long v445;
            long v447;
            long v453;
            long v459;
            long v460;
            long v466;
            long v467;
            long v471;
            long v473;
            long v474;
            long v476;
            long v477;
            byte v481;
            long v483;
            long v490;
            long v492;
            long v497;
            long v498;
            long v503;
            long v505;
            long v509;
            long v510;
            long v513;
            long v519;
            long v520;
            long v525;
            long v527;
            long v534;
            long v539;
            long v542;
            long v550;
            long v552;
            long v558;
            long v560;
            long v562;
            long v564;
            long v570;
            long v573;
            long v579;
            long v581;
            long v583;
            long v585;
            long v588;
            long v594;
            long v601;
            long v605;
            long v606;
            long v608;

        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (cn.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(56088, v601))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v249 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v251 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v254 = env;
            NativeSupport.raw(a1, v251, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v251[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v251[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v249.findStatic();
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
            v266 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v272 = GetStaticObjectField(Long.class);
            v266[0] = v272;
            v266[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v275 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v277 = new Object[3];
            v277[0] = v249;
            v277[1] = "\u00e5";
            v277[2] = v275;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v601 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v601 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v283 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 56088, v283);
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
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v23 = v21.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (y8.class == 0) {
            // goto LABEL_4;
        }
        if (self.D == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_319;
        }
        v25 = arg0.D();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // label LABEL_319:
            // label LABEL_320:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_321;
        }
        v27 = v25.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v27 == 0) {
                // goto LABEL_319;
            }
            v30 = v27.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v30 == 0) {
                if (0 == 0) {
                    return null;
                }
                v318 = env;
                // goto LABEL_265;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v32 = v27.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (CJw.class == 0) {
                // goto LABEL_4;
            }
            v35 = env;
            if ((NativeSupport.raw(a1, v32, CJw.class)) == 0) {
                // goto LABEL_320;
            }
            if (v23 == 0) {
                break;
            }
            if (((int)(NativeSupport.raw(56089, v601))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_234;
                }
                if (lookup == 0) {
                    // goto LABEL_234;
                }
                v37 = Object.lookup();
                // goto LABEL_234;
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v40 = NativeSupport.raw(a1, 3, Class.class, 0);
                v39 = env;
                // label LABEL_240:
                v284 = NativeSupport.raw(a1);
                // goto LABEL_241;
                NativeSupport.raw(a1, v40, 2, v43);
                if (methodType == 0) {
                    // goto LABEL_234;
                }
                v47 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                // goto LABEL_234;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_234;
                }
                v49 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_378;
                }
                v581 = NativeSupport.raw(a1, aBxes);
                v605 = v37.findStatic();
                // goto LABEL_234;
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v54 = NativeSupport.raw(a1, 3, Class.class, 0, v581, v47);
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                NativeSupport.raw(a1, v54, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_234;
                }
                v59 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_283:
                    v284 = NativeSupport.raw(a1);
                    // goto LABEL_241;
                }
                v61 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v54[1] = v61;
                v54[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_234;
                }
                v64 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                v66 = NativeSupport.raw(a1, 3, Object.class, 0, v54);
                v66[0] = v37;
                v66[1] = "\u00ed";
                v66[2] = v64;
                if (InternalUtil.class == 0) {
                    // goto LABEL_234;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_234;
                }
                v601 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_234;
                }
                v601 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                v72 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 56089, v72);
            }
            v74 = env;
            if (Object.class == 0) {
                v286 = NativeSupport.raw(a1);
                v288 = env;
                if (Pl.class == 0) {
                    // goto LABEL_399;
                }
                if ((NativeSupport.raw(a1, v286, Pl.class)) == 0) {
                    v294 = v286 instanceof Pl;
                    // label LABEL_306:
                    if (v294 == 0) {
                        // goto LABEL_444;
                    }
                    // label LABEL_307:
                    if (((int)(NativeSupport.raw(56093, v601))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v384 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v386 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v386[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v386[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v386[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v393 = MethodType.methodType();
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
                        v384.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v398 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v401 = env;
                        NativeSupport.raw(a1, v398, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v398[1] = Long.TYPE;
                        v398[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v409 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v411 = new Object[3];
                        v411[0] = v384;
                        v411[1] = "\u00e5";
                        v411[2] = v409;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v601 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v601 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v417 = NewGlobalRef(v601);
                        v601 = sub_46EF4360ED20(a1, 56093, v417);
                    }
                    v370 = new Object[3];
                    v370[0] = v286;
                    v376 = Long.valueOf();
                    v370[1] = v376;
                    v377 = Long.valueOf();
                    v370[2] = v377;
                    v381 = InternalUtil.invokeSpread();
                    if (v381 == 0) {
                        // goto LABEL_319;
                    }
                    // goto LABEL_318;
                    // goto LABEL_4;
                }
                // goto LABEL_243;
            }
            v75 = NativeSupport.raw(a1, 3, Object.class, 0);
            v75[0] = Long.TYPE;
            // label LABEL_235:
            v285 = NativeSupport.exceptionOccurred();
            // goto LABEL_236;
            v81 = v77.method();
            v75[1] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            v82 = InternalUtil.class.method();
            v75[2] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_235;
            }
            v606 = InternalUtil.invokeSpread();
            v87 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // label LABEL_234:
                v284 = NativeSupport.exceptionOccurred();
                // goto LABEL_241;
            }
            if (((int)(NativeSupport.raw(56090, v601))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_234;
                }
                if (lookup == 0) {
                    // goto LABEL_234;
                }
                v90 = Object.lookup();
                // goto LABEL_234;
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v92 = NativeSupport.raw(a1, 3, Class.class, 0);
                v39 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_240;
                }
                NativeSupport.raw(a1, v92, 0, MethodHandles.Lookup.class);
                v39 = env;
                if (String.class == 0) {
                    // goto LABEL_240;
                }
                NativeSupport.raw(a1, v92, 1, String.class);
                v39 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_240;
                }
                NativeSupport.raw(a1, v92, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_234;
                }
                v99 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                // goto LABEL_234;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_234;
                }
                v49 = env;
                v583 = NativeSupport.raw(a1, aBxes);
                v608 = v90.findStatic();
                // goto LABEL_234;
                v39 = env;
                if (Class.class == 0) {
                    // goto LABEL_240;
                }
                v104 = NativeSupport.raw(a1, 2, Class.class, 0, v583, v99);
                if (Long.class == 0) {
                    // goto LABEL_234;
                }
                v59 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_283;
                }
                v109 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v104[0] = v109;
                v104[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_234;
                }
                v112 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                v39 = env;
                if (Object.class == 0) {
                    // goto LABEL_240;
                }
                v114 = NativeSupport.raw(a1, 3, Object.class, 0, v104);
                v114[0] = v90;
                v114[1] = "\u00f5";
                v114[2] = v112;
                if (InternalUtil.class == 0) {
                    // goto LABEL_234;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_234;
                }
                v601 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_234;
                }
                v601 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_234;
                }
                v120 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 56090, v120);
                // goto LABEL_106;
                // label LABEL_378:
                v284 = NativeSupport.raw(a1);
                // label LABEL_241:
                v288 = env;
                if (Pl.class == 0) {
                    // goto LABEL_399;
                }
                if ((NativeSupport.raw(a1, v284, Pl.class)) == 0) {
                    if ((v284 instanceof Pl) == 0) {
                        // goto LABEL_444;
                    }
                    // goto LABEL_307;
                }
                // goto LABEL_243;
            }
            // label LABEL_106:
            v122 = env;
            if (Object.class == 0) {
                v285 = NativeSupport.raw(a1);
                // label LABEL_236:
                v288 = env;
                if (Pl.class == 0) {
                    // goto LABEL_399;
                }
                if ((NativeSupport.raw(a1, v285, Pl.class)) == 0) {
                    v290 = env;
                    // label LABEL_239:
                    v294 = NativeSupport.raw(a1, v285, Pl.class);
                    // goto LABEL_306;
                }
                // label LABEL_243:
                if (((int)(NativeSupport.raw(56092, v601))) != 0) {
                    // goto LABEL_244;
                }
                if (Object.class == 0) {
                    // goto LABEL_258;
                }
                if (lookup == 0) {
                    // goto LABEL_258;
                }
                v315 = Object.lookup();
                // goto LABEL_258;
                v298 = env;
                if (Class.class == 0) {
                    // goto LABEL_303;
                }
                v339 = NativeSupport.raw(a1, 3, Class.class, 0);
                v298 = env;
                // label LABEL_303:
                v313 = NativeSupport.raw(a1);
                // goto LABEL_304;
                NativeSupport.raw(a1, v339, 2, v342);
                if (methodType == 0) {
                    // goto LABEL_258;
                }
                v346 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_258;
                }
                // goto LABEL_258;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_258;
                }
                v348 = env;
                if (self.findStatic == 0) {
                    v313 = NativeSupport.raw(a1);
                    // goto LABEL_304;
                }
                v588 = NativeSupport.raw(a1, aBxes);
                v315.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_258;
                }
                if (Pl.class == 0) {
                    // goto LABEL_487;
                }
                v353 = env;
                v354 = NativeSupport.raw(a1, 3, Class.class, 0, v588, v346);
                v353 = env;
                NativeSupport.raw(a1, v354, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_302;
                }
                v359 = env;
                if (Long.TYPE == 0) {
                    v366 = NativeSupport.raw(a1);
                    // goto LABEL_503;
                }
                v361 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v354[1] = v361;
                v354[2] = Long.TYPE;
                // label LABEL_302:
                // label LABEL_503:
                v290 = env;
                // goto LABEL_239;
                v353 = env;
                v564 = NativeSupport.raw(a1, 3, Object.class, 0, v354);
                v564[0] = v315;
                v564[1] = "\u00e5";
                v564[2] = v365;
                v601 = InternalUtil.invokeMethodHandle();
                v601 = InternalUtil.spreadOf();
                v570 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 56092, v570);
                // label LABEL_244:
                v298 = env;
                v299 = NativeSupport.raw(a1, 3, Object.class, 0);
                v299[0] = v366;
                v305 = Long.valueOf();
                v299[1] = v305;
                v306 = Long.valueOf();
                v299[2] = v306;
                v310 = InternalUtil.invokeSpread();
                v312 = env;
                if (NativeSupport.hasException()) {
                    v313 = NativeSupport.raw(a1);
                    // label LABEL_304:
                    v368 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_443;
                    }
                    v294 = NativeSupport.raw(a1, v313, Pl.class);
                    // goto LABEL_306;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v310 != 0) {
                        Throw(v310);
                    } else {
                        v560 = env;
                        if (NullPointerException.class == 0) {
                            v313 = NativeSupport.raw(a1);
                            // goto LABEL_304;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_258:
                v313 = NativeSupport.exceptionOccurred();
                // goto LABEL_304;
                // goto LABEL_303;
                // goto LABEL_302;
                v366 = NativeSupport.raw(a1);
                // goto LABEL_503;
            }
            v123 = NativeSupport.raw(a1, 2, Object.class, 0, v75);
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            if (Long.class == 0) {
                // goto LABEL_235;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_235;
            }
            v129 = Long.valueOf();
            v123[0] = v129;
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            v130 = Long.valueOf();
            v123[1] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_235;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_235;
            }
            v134 = InternalUtil.invokeSpread();
            v87 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_279:
                v284 = NativeSupport.raw(a1);
                // goto LABEL_241;
            }
            v136 = NativeSupport.raw(a1);
            v59 = env;
            if (v136 != 0) {
                // goto LABEL_283;
            }
            if ((NativeSupport.raw(a1, v606, v134)) == 0) {
                // goto LABEL_202;
            }
            if (((int)(NativeSupport.raw(56094, v601))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_262;
                }
                if (lookup == 0) {
                    // goto LABEL_262;
                }
                v138 = Object.lookup();
                // goto LABEL_262;
                v140 = env;
                if (Class.class == 0) {
                    // goto LABEL_379;
                }
                v141 = NativeSupport.raw(a1, 3, Class.class, 0);
                v140 = env;
                // label LABEL_379:
                v317 = NativeSupport.raw(a1);
                // goto LABEL_380;
                NativeSupport.raw(a1, v141, 2, v144);
                if (methodType == 0) {
                    // goto LABEL_262;
                }
                v148 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_262;
                }
                // goto LABEL_262;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_262;
                }
                v150 = env;
                if (self.findStatic != 0) {
                    v585 = NativeSupport.raw(a1, aBxes);
                    v605 = v138.findStatic();
                    // goto LABEL_262;
                    v140 = env;
                    if (Class.class == 0) {
                        // goto LABEL_379;
                    }
                    v155 = NativeSupport.raw(a1, 3, Class.class, 0, v585, v148);
                    v140 = env;
                    if (Object.class == 0) {
                        // goto LABEL_379;
                    }
                    NativeSupport.raw(a1, v155, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_262;
                    }
                    v160 = env;
                    v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v155[1] = v162;
                    v155[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_262;
                    }
                    v165 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    v140 = env;
                    if (Object.class == 0) {
                        // goto LABEL_379;
                    }
                    v167 = NativeSupport.raw(a1, 3, Object.class, 0, v155);
                    v167[0] = v138;
                    v167[1] = "\u00ed";
                    v167[2] = v165;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_262;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_262;
                    }
                    v601 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_262;
                    }
                    v601 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_262;
                    }
                    v173 = NewGlobalRef(v601);
                    v601 = sub_46EF4360ED20(a1, 56094, v173);
                    // goto LABEL_147;
                    v317 = NativeSupport.raw(a1);
                } else {
                    v317 = NativeSupport.raw(a1);
                }
                // label LABEL_380:
                v288 = env;
                if ((NativeSupport.raw(a1, v317, Pl.class)) == 0) {
                    if ((v317 instanceof Pl) != 0) {
                        // goto LABEL_430;
                    }
                    // goto LABEL_444;
                }
                // goto LABEL_387;
                // label LABEL_399:
                NativeSupport.raw(a1);
                // goto LABEL_444;
            }
            // label LABEL_147:
            v175 = env;
            if (Object.class == 0) {
                // goto LABEL_384;
            }
            v176 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
            v176[0] = v354;
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_261;
            }
            v182 = Long.valueOf();
            v176[1] = v182;
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            v183 = Long.valueOf();
            v176[2] = v183;
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_261;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_261;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_261;
            }
            v606 = InternalUtil.invokeSpread();
            v188 = env;
            if (NativeSupport.hasException()) {
                v317 = NativeSupport.raw(a1);
                // goto LABEL_380;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_262;
            }
            if (((int)(NativeSupport.raw(56095, v601))) != 0) {
                // goto LABEL_188;
            }
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            if (lookup == 0) {
                // goto LABEL_261;
            }
            v190 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            // goto LABEL_261;
            v175 = env;
            if (Class.class == 0) {
                // goto LABEL_384;
            }
            v192 = NativeSupport.raw(a1, 3, Class.class, 0);
            v175 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_384;
            }
            NativeSupport.raw(a1, v192, 0, MethodHandles.Lookup.class);
            v175 = env;
            if (String.class == 0) {
                // goto LABEL_384;
            }
            NativeSupport.raw(a1, v192, 1, String.class);
            v175 = env;
            if (MethodType.class == 0) {
                // goto LABEL_384;
            }
            NativeSupport.raw(a1, v192, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_261;
            }
            v199 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // label LABEL_262:
                v317 = NativeSupport.exceptionOccurred();
                // goto LABEL_380;
            }
            // goto LABEL_261;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            v201 = env;
            if (self.findStatic == 0) {
                v316 = NativeSupport.raw(a1);
                // label LABEL_385:
                v288 = env;
                if ((NativeSupport.raw(a1, v316, Pl.class)) == 0) {
                    v477 = env;
                    // label LABEL_405:
                    v481 = NativeSupport.raw(a1, v316, Pl.class);
                    // goto LABEL_429;
                }
                // label LABEL_387:
                if (((int)(NativeSupport.raw(56096, v601))) != 0) {
                    // goto LABEL_388;
                }
                if (Object.class == 0) {
                    // goto LABEL_403;
                }
                if (lookup == 0) {
                    // goto LABEL_403;
                }
                v476 = Object.lookup();
                // goto LABEL_403;
                v459 = env;
                if (Class.class == 0) {
                    // goto LABEL_426;
                }
                v483 = NativeSupport.raw(a1, 3, Class.class, 0);
                v459 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_426;
                }
                NativeSupport.raw(a1, v483, 0, MethodHandles.Lookup.class);
                v459 = env;
                if (String.class == 0) {
                    // goto LABEL_426;
                }
                NativeSupport.raw(a1, v483, 1, String.class);
                v459 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_426;
                }
                NativeSupport.raw(a1, v483, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_403;
                }
                v490 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                // goto LABEL_403;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_403;
                }
                v492 = env;
                if (self.findStatic == 0) {
                    v474 = NativeSupport.raw(a1);
                    // goto LABEL_427;
                }
                v594 = NativeSupport.raw(a1, aBxes);
                v476.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_403:
                    v474 = NativeSupport.exceptionOccurred();
                    // goto LABEL_427;
                }
                v497 = env;
                v498 = NativeSupport.raw(a1, 3, Class.class, 0, v594, v490);
                v497 = env;
                NativeSupport.raw(a1, v498, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_425;
                }
                v503 = env;
                if (Long.TYPE == 0) {
                    v510 = NativeSupport.raw(a1);
                    // goto LABEL_513;
                }
                v505 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v498[1] = v505;
                v498[2] = Long.TYPE;
                // label LABEL_425:
                // label LABEL_513:
                v477 = env;
                // goto LABEL_405;
                v497 = env;
                v573 = NativeSupport.raw(a1, 3, Object.class, 0, v498);
                v573[0] = v476;
                v573[1] = "\u00e5";
                v573[2] = v509;
                v601 = InternalUtil.invokeMethodHandle();
                v601 = InternalUtil.spreadOf();
                v579 = NewGlobalRef(v601);
                v601 = sub_46EF4360ED20(a1, 56096, v579);
                // label LABEL_388:
                v459 = env;
                v460 = NativeSupport.raw(a1, 3, Object.class, 0);
                v460[0] = v510;
                if (Long.class == 0) {
                    // goto LABEL_403;
                }
                if (Long.class == 0) {
                    // goto LABEL_403;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_403;
                }
                v466 = Long.valueOf();
                v460[1] = v466;
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                v467 = Long.valueOf();
                v460[2] = v467;
                if (NativeSupport.hasException()) {
                    // goto LABEL_403;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_403;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_403;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_403;
                }
                v471 = InternalUtil.invokeSpread();
                v473 = env;
                if (NativeSupport.hasException()) {
                    v474 = NativeSupport.raw(a1);
                    // goto LABEL_427;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_403;
                }
                if (v471 != 0) {
                    Throw(v471);
                    // goto LABEL_403;
                }
                v562 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_403;
                v474 = NativeSupport.raw(a1);
                // label LABEL_427:
                v368 = env;
                v481 = NativeSupport.raw(a1, v474, Pl.class);
                // label LABEL_429:
                if (v481 != 0) {
                    // label LABEL_430:
                    if (((int)(NativeSupport.raw(56097, v601))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v525 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v527 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v527[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v527[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v527[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v534 = MethodType.methodType();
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
                        v525.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v539 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v542 = env;
                        NativeSupport.raw(a1, v539, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v539[1] = Long.TYPE;
                        v539[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v550 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v552 = new Object[3];
                        v552[0] = v525;
                        v552[1] = "\u00e5";
                        v552[2] = v550;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v601 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v601 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v558 = NewGlobalRef(v601);
                        v601 = sub_46EF4360ED20(a1, 56097, v558);
                    }
                    v513 = new Object[3];
                    v513[0] = v474;
                    v519 = Long.valueOf();
                    v513[1] = v519;
                    v520 = Long.valueOf();
                    v513[2] = v520;
                    v381 = InternalUtil.invokeSpread();
                    if (v381 == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                        // label LABEL_321:
                        // goto LABEL_4;
                    }
                    // label LABEL_318:
                    Throw(v381);
                    // label LABEL_4:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return null;
                }
                // label LABEL_444:
                Throw(v474);
                // goto LABEL_4;
                // label LABEL_443:
                NativeSupport.raw(a1);
                // goto LABEL_444;
                // label LABEL_426:
                v474 = NativeSupport.raw(a1);
                // goto LABEL_427;
                // goto LABEL_425;
                v510 = NativeSupport.raw(a1);
                // goto LABEL_513;
                // label LABEL_487:
                v381 = NativeSupport.exceptionOccurred();
                // goto LABEL_318;
                // goto LABEL_399;
            }
            NativeSupport.raw(a1, aBxes);
            v608 = v190.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (Boolean.class == 0) {
                // goto LABEL_261;
            }
            v207 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_475;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v175 = env;
            // label LABEL_384:
            v316 = NativeSupport.raw(a1);
            // goto LABEL_385;
            NativeSupport.raw(a1, v209, 0, v210);
            v209[1] = v210;
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            v207 = env;
            if (Long.TYPE == 0) {
                // label LABEL_475:
                v316 = NativeSupport.raw(a1);
                // goto LABEL_385;
            }
            v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v209[2] = v216;
            v209[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v219 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            v175 = env;
            if (Object.class == 0) {
                // goto LABEL_384;
            }
            v221 = NativeSupport.raw(a1, 3, Object.class, 0, v209, v199);
            v221[0] = v190;
            v221[1] = "\u00ed";
            v221[2] = v219;
            if (InternalUtil.class == 0) {
                // goto LABEL_261;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_261;
            }
            v601 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            if (InternalUtil.spreadOf == 0) {
                // label LABEL_261:
                v316 = NativeSupport.exceptionOccurred();
                // goto LABEL_385;
            }
            v601 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_262;
            }
            v227 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 56095, v227);
            // label LABEL_188:
            v175 = env;
            if (Object.class == 0) {
                // goto LABEL_384;
            }
            v230 = NativeSupport.raw(a1, 4, Object.class, 0, v176);
            v230[0] = v606;
            v230[1] = arg1;
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_261;
            }
            v236 = Long.valueOf();
            v230[2] = v236;
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v237 = Long.valueOf();
            v230[3] = v237;
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_261;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_261;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_261;
            }
            v241 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (Boolean.class == 0) {
                // goto LABEL_261;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_261;
            }
            v243 = v241.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (v243 != 0) {
                break;
            }
            // label LABEL_202:
            if (0 >= 0xFF) {
            } else {
                v244 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (((int)(NativeSupport.raw(56098, v601))) == 0) {
            v419 = Object.lookup();
            v421 = new Class[3];
            v421[0] = MethodHandles.Lookup.class;
            v421[1] = String.class;
            v421[2] = MethodType.class;
            v428 = MethodType.methodType();
            v419.findStatic();
            v433 = new Class[3];
            v436 = env;
            NativeSupport.raw(a1, v433, 0, Object.class);
            v433[1] = Long.TYPE;
            v433[2] = Long.TYPE;
            v445 = MethodType.methodType();
            v447 = new Object[3];
            v447[0] = v419;
            v447[1] = "\u00ed";
            v447[2] = v445;
            v601 = InternalUtil.invokeMethodHandle();
            v601 = InternalUtil.spreadOf();
            v453 = NewGlobalRef(v601);
            v601 = sub_46EF4360ED20(a1, 56098, v453);
            // goto LABEL_267;
            // goto LABEL_4;
        }
        // label LABEL_267:
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v322 = new Object[3];
        v322[0] = Long.TYPE;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v327 = Long.valueOf();
        v322[1] = v327;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v328 = Long.valueOf();
        v322[2] = v328;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v332 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v318 = env;
            // label LABEL_265:
            NativeSupport.raw(a1, v332);
        }
    }

    private static boolean a(i9 arg0) {
        // non-native method; body present in original jar bytecode
        return false;
    }

    // native EA: 0x46ef37803850  ((La/M;Ljava/lang/Object;)V)
    // lift confidence: high
    public void B(M arg0, Object arg1) {
            byte v8;

        v8 = arg1 instanceof CFv;
        if (v8 != 0) {
            if (self != 0) {
                self.e(arg0, arg1);
        }
        }
    }

    // native EA: 0x46ef378039b0  ((La/y8;)Ljava/lang/Object;)
    // lift confidence: high
    public Object v(y8 arg0) {
        if (self != 0) {
            self.T(arg0);
        }
            return self.T(arg0);
    }

    // native EA: 0x46ef37803aa0  ((La/PZ;La/wX;)V)
    // lift confidence: low
    private static void lambda$read$1(PZ arg0, wX arg1) {
            long v7;

        v7 = new pr();
        if (v7 != 0) {
            super.<init>(arg1, Sm.t);
            if (arg0 != 0) {
                arg0.g(v7);
        }
        }
    }

    // native EA: 0x46ef37803cf0  ((La/y8;[I[ILa/PZ;Ljava/util/List;La/CPW;IIILa/i9;)V)
    // lift confidence: low
    private static void lambda$read$0(y8 arg0, int[] arg1, int[] arg2, PZ arg3, List arg4, CPW arg5, int arg6, int arg7, int arg8, i9 arg9) {
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v41;
            long v46;
            long v51;
            long v52;
            long v58;
            long v59;
            long v63;
            long v65;
            long v71;
            long v72;
            long v76;
            long v79;
            long v80;
            long v86;
            long v88;
            long v95;
            long v103;
            long v109;
            long v112;
            long v114;
            long v120;
            long v122;
            long v123;
            long v125;
            long v126;
            long v128;
            long v131;
            long v132;
            long v138;
            long v139;
            long v143;
            byte v144;
            long v146;
            long v147;
            long v149;
            long v156;
            long v160;
            long v163;
            long v167;
            long v170;
            long v173;
            long v175;
            long v181;
            long v183;
            long v186;
            long v190;
            long v192;
            long v198;
            long v199;
            long v204;
            long v206;
            long v209;
            long v210;
            long v212;
            long v214;
            long v216;
            long v223;
            long v228;
            long v237;
            long v239;
            long v245;
            long v249;
            long v251;
            long v254;
            long v257;
            long v265;
            long v273;
            long v276;
            long v278;
            long v284;
            long v287;
            long v288;
            long v294;
            long v295;
            long v299;
            long v301;
            long v302;
            long v304;
            long v311;
            long v318;
            long v319;
            long v324;
            long v326;
            long v329;
            long v330;
            long v333;
            long v338;
            long v339;
            long v343;
            long v345;
            long v347;
            long v354;
            long v359;
            long v368;
            long v370;
            long v377;
            long v379;
            long v384;
            long v390;
            long v394;
            long v400;
            long v405;
            long v406;
            long v409;
            long v415;
            long v416;
            long v417;
            long v418;
            long v419;
            long v420;
            long v421;
            long v422;
            long v424;
            Object[] v425 = new Object[17];

        v18 = cn.a ^ 0x2C7C1E66F64A;
        if (((int)(NativeSupport.raw(56104, v421))) == 0) {
            v86 = Object.lookup();
            return;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v95 = MethodType.methodType();
            v86.findStatic();
            v103 = new Class[2];
            v109 = GetStaticObjectField(Long.class);
            v103[0] = v109;
            v103[1] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v86;
            v114[1] = "\u00e5";
            v114[2] = v112;
            v421 = InternalUtil.invokeMethodHandle();
            v421 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v421);
            v421 = sub_46EF4360ED20(a1, 56104, v120);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v415 = (int)(v30.booleanValue());
        v417 = arg6;
        v418 = arg7;
        v419 = arg8;
        v416 = jw.J(arg0);
        if (((int)v415) == 0) {
            // goto LABEL_51;
        }
        if (v416 == 0) {
            // label LABEL_47:
            v417 = arg6;
            v418 = arg7;
            v419 = arg8;
            if (arg3 == 0) {
                // goto LABEL_384;
            }
            arg3.l(arg0);
            // label LABEL_51:
            if (((int)(NativeSupport.raw(56110, v421))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_121;
                }
                if (lookup == 0) {
                    // goto LABEL_121;
                }
                v122 = Object.lookup();
                // goto LABEL_121;
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_255;
                }
                v149 = NativeSupport.raw(a1, 3, Class.class, 0);
                v51 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
                v51 = env;
                if (String.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v149, 1, String.class);
                v51 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_255;
                }
                NativeSupport.raw(a1, v149, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_121;
                }
                v156 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (cn.class == 0) {
                    // goto LABEL_121;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_121;
                }
                v160 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_342;
                }
                v405 = NativeSupport.raw(a1, aBxes);
                v422 = v122.findStatic();
                // goto LABEL_121;
                v51 = env;
                if (Class.class == 0) {
                    // goto LABEL_255;
                }
                v163 = NativeSupport.raw(a1, 2, Class.class, 0, v405, v156);
                if (Long.class == 0) {
                    // goto LABEL_121;
                }
                v167 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_353:
                    v123 = NativeSupport.raw(a1);
                    // label LABEL_256:
                    v212 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_311;
                    }
                    if ((NativeSupport.raw(a1, v123, Pl.class)) == 0) {
                        // goto LABEL_312;
                    }
                    if (((int)(NativeSupport.raw(56112, v421))) != 0) {
                        // label LABEL_259:
                        v287 = env;
                        v288 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v288[0] = v123;
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_275;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_275;
                        }
                        v294 = Long.valueOf();
                        v288[1] = v294;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        v295 = Long.valueOf();
                        v288[2] = v295;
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
                        v299 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_275;
                        }
                        if (v299 == 0) {
                            // label LABEL_345:
                            v377 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_275;
                            v302 = NativeSupport.raw(a1);
                            // label LABEL_296:
                            v212 = env;
                            if ((NativeSupport.raw(a1, v302, Pl.class)) != 0) {
                                // label LABEL_299:
                                if (((int)(NativeSupport.raw(56113, v421))) == 0) {
                                    v345 = Object.lookup();
                                    return;
                                    v347 = new Class[3];
                                    v347[0] = MethodHandles.Lookup.class;
                                    v347[1] = String.class;
                                    v347[2] = MethodType.class;
                                    v354 = MethodType.methodType();
                                    return;
                                    v345.findStatic();
                                    return;
                                    v359 = new Class[3];
                                    v359[0] = Object.class;
                                    v359[1] = Long.TYPE;
                                    v359[2] = Long.TYPE;
                                    v368 = MethodType.methodType();
                                    v370 = new Object[3];
                                    v370[0] = v345;
                                    v370[1] = "\u00e5";
                                    v370[2] = v368;
                                    v421 = InternalUtil.invokeMethodHandle();
                                    v421 = InternalUtil.spreadOf();
                                    v245 = NewGlobalRef(v421);
                                    // label LABEL_341:
                                    v421 = sub_46EF4360ED20(a1, 56113, v245);
                                }
                                // label LABEL_300:
                                v333 = new Object[3];
                                v333[0] = v302;
                                v338 = Long.valueOf();
                                v333[1] = v338;
                                v339 = Long.valueOf();
                                v333[2] = v339;
                                v343 = InternalUtil.invokeSpread();
                                if (v343 != 0) {
                                    Throw();
                                    return;
                                }
                                // goto LABEL_384;
                            }
                            // label LABEL_312:
                            Throw(v302);
                            return;
                            // label LABEL_311:
                            NativeSupport.raw(a1);
                            // goto LABEL_312;
                        }
                        Throw();
                        // goto LABEL_275;
                        // label LABEL_295:
                        v302 = NativeSupport.raw(a1);
                        // goto LABEL_296;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_275;
                    }
                    if (lookup == 0) {
                        // goto LABEL_275;
                    }
                    v301 = Object.lookup();
                    // goto LABEL_275;
                    v287 = env;
                    if (Class.class == 0) {
                        // goto LABEL_295;
                    }
                    v304 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v287 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_295;
                    }
                    NativeSupport.raw(a1, v304, 0, MethodHandles.Lookup.class);
                    v287 = env;
                    if (String.class == 0) {
                        // goto LABEL_295;
                    }
                    NativeSupport.raw(a1, v304, 1, String.class);
                    v287 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_295;
                    }
                    NativeSupport.raw(a1, v304, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_275;
                    }
                    v311 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_275;
                    }
                    // goto LABEL_275;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_275;
                    }
                    v79 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_343;
                    }
                    v409 = NativeSupport.raw(a1, aBxes);
                    v301.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_275:
                        v302 = NativeSupport.exceptionOccurred();
                        // goto LABEL_296;
                    }
                    v318 = env;
                    v319 = NativeSupport.raw(a1, 3, Class.class, 0, v409, v311);
                    v318 = env;
                    NativeSupport.raw(a1, v319, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_294:
                        v330 = NativeSupport.exceptionOccurred();
                        // goto LABEL_364;
                    }
                    v324 = env;
                    if (Long.TYPE == 0) {
                        v330 = NativeSupport.raw(a1);
                        // goto LABEL_364;
                    }
                    v326 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v319[1] = v326;
                    v319[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_294;
                    }
                    v329 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_294;
                    }
                    v318 = env;
                    v384 = NativeSupport.raw(a1, 3, Object.class, 0, v319);
                    v384[0] = v301;
                    v384[1] = "\u00e5";
                    v384[2] = v329;
                    v421 = InternalUtil.invokeMethodHandle();
                    v421 = InternalUtil.spreadOf();
                    v390 = NewGlobalRef(v421);
                    v421 = sub_46EF4360ED20(a1, 56112, v390);
                    // goto LABEL_259;
                    // goto LABEL_294;
                    v330 = NativeSupport.raw(a1);
                    // label LABEL_364:
                    if ((v330 instanceof Pl) != 0) {
                        // goto LABEL_299;
                    }
                    // label LABEL_376:
                    Throw(v330);
                    return;
                    // goto LABEL_349;
                }
                v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v163[0] = v170;
                v163[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_121;
                }
                v173 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v51 = env;
                if (Object.class == 0) {
                    // goto LABEL_255;
                }
                v175 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
                v175[0] = v122;
                v175[1] = "\u00f5";
                v175[2] = v173;
                if (InternalUtil.class == 0) {
                    // goto LABEL_121;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_121;
                }
                v421 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_121;
                }
                v421 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v181 = NewGlobalRef(v421);
                v421 = sub_46EF4360ED20(a1, 56110, v181);
            }
            v51 = env;
            if (Object.class == 0) {
                // goto LABEL_255;
            }
            v52 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_121;
            }
            v58 = Long.valueOf();
            v52[0] = v58;
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v59 = Long.valueOf();
            v52[1] = v59;
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_121;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_121;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_121;
            }
            v63 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (((int)(NativeSupport.raw(56111, v421))) != 0) {
                // goto LABEL_64;
            }
            // label LABEL_121:
            v123 = NativeSupport.exceptionOccurred();
            // goto LABEL_256;
            v51 = env;
            if (Class.class == 0) {
                // goto LABEL_255;
            }
            v251 = NativeSupport.raw(a1, 3, Class.class, 0);
            v51 = env;
            // label LABEL_255:
            v123 = NativeSupport.raw(a1);
            // goto LABEL_256;
            NativeSupport.raw(a1, v251, 2, v254);
            if (methodType == 0) {
                // goto LABEL_121;
            }
            v257 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            // goto LABEL_121;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_121;
            }
            v160 = env;
            NativeSupport.raw(a1, aBxes);
            v249.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            if (Boolean.class == 0) {
                // goto LABEL_121;
            }
            v167 = env;
            v424 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v51 = env;
            if (Class.class == 0) {
                // goto LABEL_255;
            }
            v265 = NativeSupport.raw(a1, 4, Class.class, 0);
            v51 = env;
            if (Object.class == 0) {
                // goto LABEL_255;
            }
            NativeSupport.raw(a1, v265, 0, Object.class);
            v265[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_121;
            }
            v167 = env;
            v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v265[2] = v273;
            v265[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_121;
            }
            v276 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_121;
            }
            v51 = env;
            v278 = NativeSupport.raw(a1, 3, Object.class, 0, v265, v257);
            v278[0] = v249;
            v278[1] = "\u00ed";
            v278[2] = v276;
            v421 = InternalUtil.invokeMethodHandle();
            v421 = InternalUtil.spreadOf();
            v284 = NewGlobalRef(v421);
            v421 = sub_46EF4360ED20(a1, 56111, v284);
            // label LABEL_64:
            v51 = env;
            v65 = NativeSupport.raw(a1, 4, Object.class, 0, v52);
            v65[0] = v330;
            v65[1] = v63;
            v71 = Long.valueOf();
            v65[2] = v71;
            v72 = Long.valueOf();
            v65[3] = v72;
            v76 = InternalUtil.invokeSpread();
            v415 = (int)(v76.booleanValue());
            v416 = v415;
            if ((v415 == 0) || (((int)v415) == 0)) {
                if (v415 == 0) {
                    // label LABEL_380:
                    v416 = arg6;
                    v417 = arg7;
                    v418 = arg8;
                    arg5.w(v416);
                    return;
                    // goto LABEL_384;
                }
                // label LABEL_378:
                // goto LABEL_380;
            }
            v79 = env;
            v80 = NativeSupport.raw(a1, wX.class);
            if (v80 == 0) {
                // goto LABEL_275;
            }
            v418 = arg6;
            v419 = arg7;
            v420 = arg8;
            if (wX.class == 0) {
                // goto LABEL_275;
            }
            if (wX.class == 0) {
                // goto LABEL_275;
            }
            if (self. >= init>) {
                // goto LABEL_275;
            }
            if (v80 != 0) {
                super.<init>(v418);
                if (NativeSupport.hasException()) {
                    // goto LABEL_275;
                }
                if (List.class == 0) {
                    // goto LABEL_275;
                }
                if (self.add == 0) {
                    // goto LABEL_275;
                }
                v415 = arg4.add(v80);
                // goto LABEL_378;
                // goto LABEL_275;
            }
            // goto LABEL_345;
            // label LABEL_343:
            v302 = NativeSupport.raw(a1);
            // goto LABEL_296;
            // goto LABEL_121;
            // goto LABEL_255;
            // goto LABEL_121;
            // goto LABEL_255;
            // goto LABEL_353;
            // label LABEL_342:
            v123 = NativeSupport.raw(a1);
            // goto LABEL_256;
        }
        if (NK.class == 0) {
            // goto LABEL_124;
        }
        if (self.W1 == 0) {
            // goto LABEL_124;
        }
        if (v80 == 0) {
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_124;
            // label LABEL_172:
            v125 = NativeSupport.raw(a1);
            // label LABEL_125:
            v128 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_142:
                // goto LABEL_312;
            }
            if ((NativeSupport.raw(a1, v125, Pl.class)) == 0) {
                v144 = v125 instanceof Pl;
                // label LABEL_195:
                if (v144 == 0) {
                    // goto LABEL_312;
                }
                // goto LABEL_197;
            }
            if (((int)(NativeSupport.raw(56108, v421))) != 0) {
                // label LABEL_128:
                v131 = env;
                v132 = NativeSupport.raw(a1, 3, Object.class, 0);
                v132[0] = v125;
                v138 = Long.valueOf();
                v132[1] = v138;
                v139 = Long.valueOf();
                v132[2] = v139;
                v143 = InternalUtil.invokeSpread();
                if (v143 != 0) {
                    Throw();
                } else {
                    v379 = env;
                    if (NullPointerException.class == 0) {
                        v147 = NativeSupport.raw(a1);
                        // goto LABEL_193;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_147;
                // goto LABEL_192;
            }
            // label LABEL_147:
            v147 = NativeSupport.exceptionOccurred();
            // label LABEL_193:
            v212 = env;
            if (Pl.class == 0) {
                // goto LABEL_311;
            }
            v144 = NativeSupport.raw(a1, v147, Pl.class);
            // goto LABEL_195;
            v131 = env;
            if (Class.class == 0) {
                // goto LABEL_192;
            }
            v183 = NativeSupport.raw(a1, 3, Class.class, 0);
            v131 = env;
            // label LABEL_192:
            v147 = NativeSupport.raw(a1);
            // goto LABEL_193;
            NativeSupport.raw(a1, v183, 2, v186);
            if (methodType == 0) {
                // goto LABEL_147;
            }
            v190 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            // goto LABEL_147;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_147;
            }
            v192 = env;
            if (self.findStatic == 0) {
                v147 = NativeSupport.raw(a1);
                // goto LABEL_193;
            }
            v406 = NativeSupport.raw(a1, aBxes);
            v146.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_147;
            }
            if (Pl.class == 0) {
                // label LABEL_349:
                v126 = NativeSupport.exceptionOccurred();
                // goto LABEL_142;
            }
            v198 = env;
            v199 = NativeSupport.raw(a1, 3, Class.class, 0, v406, v190);
            v198 = env;
            NativeSupport.raw(a1, v199, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_191;
            }
            v204 = env;
            if (Long.TYPE == 0) {
                v210 = NativeSupport.raw(a1);
                // goto LABEL_374;
            }
            v206 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v199[1] = v206;
            v199[2] = Long.TYPE;
            // label LABEL_191:
            // label LABEL_374:
            if ((v210 instanceof Pl) == 0) {
                // goto LABEL_376;
            }
            // label LABEL_197:
            if (((int)(NativeSupport.raw(56109, v421))) != 0) {
                // goto LABEL_300;
            }
            v214 = Object.lookup();
            return;
            v216 = new Class[3];
            v216[0] = MethodHandles.Lookup.class;
            v216[1] = String.class;
            v216[2] = MethodType.class;
            v223 = MethodType.methodType();
            return;
            v214.findStatic();
            return;
            v228 = new Class[3];
            v228[0] = Object.class;
            v228[1] = Long.TYPE;
            v228[2] = Long.TYPE;
            v237 = MethodType.methodType();
            v239 = new Object[3];
            v239[0] = v214;
            v239[1] = "\u00e5";
            v239[2] = v237;
            v421 = InternalUtil.invokeMethodHandle();
            v421 = InternalUtil.spreadOf();
            v245 = NewGlobalRef(v421);
            // goto LABEL_341;
            v198 = env;
            v394 = NativeSupport.raw(a1, 3, Object.class, 0, v199);
            v394[0] = v146;
            v394[1] = "\u00e5";
            v394[2] = v209;
            v421 = InternalUtil.invokeMethodHandle();
            v421 = InternalUtil.spreadOf();
            v400 = NewGlobalRef(v421);
            v421 = sub_46EF4360ED20(a1, 56108, v400);
            // goto LABEL_128;
            // goto LABEL_191;
            v210 = NativeSupport.raw(a1);
            // goto LABEL_374;
        }
        v415 = v210.W1();
        if (NativeSupport.hasException()) {
            // goto LABEL_124;
        }
        if (ZJ.class == 0) {
            // goto LABEL_124;
        }
        if (ZJ.class == 0) {
            // goto LABEL_124;
        }
        v41 = env;
        if (ZJ.f == 0) {
            // goto LABEL_172;
        }
        v416 = NativeSupport.raw(a1, ZJ.class, ZJ.f);
        if (NativeSupport.hasException()) {
            // label LABEL_124:
            v125 = NativeSupport.exceptionOccurred();
            // goto LABEL_125;
        }
        if (v415 != v416) {
        }
        if (v416 == 0) {
            // goto LABEL_384;
        }
        v416 = v416.p2();
        if (v416 == 0) {
            // goto LABEL_384;
        }
        v416 = v416.ordinal();
        v418 = v416;
        if (arg2 == 0) {
            // goto LABEL_384;
        }
        if ((((int)v418) < arg2.length) && ((v418 & 0x80000000) == 0)) {
            v46 = GetPrimitiveArrayCritical(arg2, 0);
            v417 = *(v46 + (4 * ((int)v418)));
            ReleasePrimitiveArrayCritical(arg2, v46, 2);
            v418 = 1;
            v417 = v417 + 1;
            if (arg2 == 0) {
                // label LABEL_384:
                // label LABEL_385:
                return;
            }
            if ((((int)v416) < arg2.length) && (((int)v416) >= 0)) {
                NativeSupport.setIntArrayRegion(arg2, (int)v416, 1, stack);
                // goto LABEL_47;
            }
        }
        // goto LABEL_385;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    private static Pl a(Pl arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static int a(int arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static int a(int arg0, long arg1, int arg2, int arg3, long arg4) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static int a(long arg0, long arg1) {
        // non-native method; body present in original jar bytecode
        return 0;
    }

    private static void a() {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef37808580  ((JJ)Ljava/lang/Class;)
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

        v53 = cn.a(arg0);
        v54 = v53;
        if (cn.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= cn.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((cn.e[0] == 0) || (v15 = cn.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((cn.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (cn.class == 0) {
            // goto LABEL_41;
        }
        if (cn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (cn.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, cn.class, cn.f);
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
        if (cn.class == 0) {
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
        if (cn.class == 0) {
            // goto LABEL_41;
        }
        if (cn.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, cn.class, cn.e);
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

    private static Field a(Class arg0, String arg1, Class arg2) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37808d60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (cn.a == 0) {
            // goto LABEL_4;
        }
        v30 = cn.a(arg0);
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
                if (cn.class == 0) {
                    // goto LABEL_4;
                }
                if (cn.b == 0) {
                    // goto LABEL_4;
                }
                v30 = cn.b(v30);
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

    // native EA: 0x46ef37809140  ((JJ)Ljava/lang/reflect/Field;)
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

        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (cn.a == 0) {
            // goto LABEL_4;
        }
        v150 = cn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cn.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (cn.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= cn.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (cn.e[0] != 0) {
            v16 = cn.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (cn.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (cn.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < cn.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (cn.f[0] != 0) {
                        v150 = cn.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (cn.f[0] != 0) {
                            v150 = cn.f[0].substring(v151);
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
                            if (cn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cn.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = cn.b(v150);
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
                            if (cn.f[0] != 0) {
                                v150 = cn.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (cn.f[0] != 0) {
                                    v150 = cn.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (cn.f[0] != 0) {
                                        v150 = cn.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = cn.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (cn.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = cn.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (cn.e == 0) {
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
                                                if (cn.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                cn.e[(int)v151] = v124;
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
                                                        if (cn.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (cn.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = cn.b(v150);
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
                                            if (cn.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cn.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56115, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 56115, v94);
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
                                                if (((int)(NativeSupport.raw(56116, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 56116, v148);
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
                                            if (cn.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cn.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = cn.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (cn.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (cn.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = cn.b(&0x347E76FC7BC26);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = cn.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (cn.class == 0) {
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
        v108 = cn.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (cn.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = cn.e[0].getKey();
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

    private static Method a(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3780b120  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (cn.a == 0) {
            // goto LABEL_4;
        }
        v37 = cn.a(arg0);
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
                if (cn.class == 0) {
                    // goto LABEL_4;
                }
                if (cn.b == 0) {
                    // goto LABEL_4;
                }
                v37 = cn.b(v37);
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

    // native EA: 0x46ef3780b580  ((JJ)Ljava/lang/reflect/Method;)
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

        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (cn.a == 0) {
            // goto LABEL_4;
        }
        v315 = cn.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cn.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (cn.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= cn.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((cn.e[0] == 0) || (v16 = cn.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = cn.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (cn.e[0] != 0) {
                v315 = cn.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (cn.b == 0) {
            // goto LABEL_4;
        }
        v315 = cn.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (cn.class == 0) {
                    // goto LABEL_4;
                }
                if (cn.b == 0) {
                    // goto LABEL_4;
                }
                v315 = cn.b(v315);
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
        if (cn.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (cn.a == 0) {
                // goto LABEL_4;
            }
            v315 = cn.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(56118, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 56118, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = cn.b(&0x347E76FC7BC26);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (cn.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cn.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = cn.b(v315);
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
                        if (cn.e == 0) {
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
                        if (cn.e == 0) {
                            // goto LABEL_289;
                        }
                        cn.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(56121, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 56121, v172);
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
                        if (((int)(NativeSupport.raw(56122, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 56122, v197);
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
                        if (cn.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cn.e[0].getName();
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
                        if (cn.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cn.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(56123, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 56123, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (cn.class == 0) {
                            // goto LABEL_4;
                        }
                        if (cn.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = cn.b(&0x347E76FC7BC26);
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
            if (cn.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.e == 0) {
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
        if (Class.e == 0) {
            // goto LABEL_289;
        }
        Class.e[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3780eaa0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (cn.class == 0) {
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
        if (cn.class == 0) {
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
        if (((int)(NativeSupport.raw(56117, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 56117, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(56119, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 56119, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(56120, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 56120, v79);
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
            super.<init>(v86, cn.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3780fc50  (()V)
    // lift confidence: low
    private static void _f32d569bec8e9e704a9ec6512a440fd2() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            int v78;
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
            int v110;
            int v112;
            long v114;
            int v115;
            long v117;
            int v118;
            long v120;
            int v121;
            long v123;
            int v124;
            int v126;
            int v130;
            long v131;
            int v132;
            long v133;
            int v134;
            long v135;
            int v136;
            long v137;
            int v138;
            long v139;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            int v154;
            int v156;
            long v165;
            long v178;
            long v179;
            long v180;
            long v181;
            long v198;
            long v199;
            long v200;
            long v201;
            int v223;
            Object[] v224 = new Object[2];
            Object[] v226 = new Object[4];
            Object[] v228 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v178 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v178 == 0) {
            // goto LABEL_193;
        }
        v178 = v178.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Fg == 0) {
            // goto LABEL_4;
        }
        v178 = odd.Fg(v178);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (cn.a == 0) {
            // goto LABEL_4;
        }
        cn.a = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v178 = 38;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v178 = new Object[(int)v178];
        if (v178 == 0) {
            // goto LABEL_4;
        }
        if (cn.e == 0) {
            // goto LABEL_4;
        }
        cn.e = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v178 = 38;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v178 = new String[(int)v178];
        if (v178 == 0) {
            // goto LABEL_4;
        }
        if (cn.f == 0) {
            // goto LABEL_4;
        }
        cn.f = v178;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cn.a == 0) {
            // goto LABEL_4;
        }
        cn.a();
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
        v180.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_193;
        }
        super.<init>(v180);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cn.class == 0) {
            // goto LABEL_4;
        }
        if (cn.d == 0) {
            // goto LABEL_4;
        }
        cn.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cn.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = cn.a ^ 0xF681FDF6CCE;
        if (((int)(NativeSupport.raw(56124, v201))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v201 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v201);
            v31 = sub_46EF4360ED20(env, 56124, v51);
        }
        v178 = Cipher.getInstance(v31);
        v179 = (int)(((int)(v178 >>> 32)) >>> 32);
        v179 = 2;
        if (((int)(NativeSupport.raw(56125, v200))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v200 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v200);
            v36 = sub_46EF4360ED20(env, 56125, v54);
        }
        v180.m256i_i64[0] = v36;
        v180.m256i_i64[0] = SecretKeyFactory.getInstance(v180);
        v180.m256i_i32[2] = 8;
        v40 = new byte[8];
        v180.m256i_i64[1] = v40;
        if (v40 != 0) {
            v180.m256i_i64[2] = v40;
            v180.m256i_i32[6] = 0;
            v42 = HIBYTE(cn.a);
            v181 = (int)(((int)(v42 >>> 32)) >>> 32);
            v181 = (byte)v42;
            if ((v180.m256i_i32[6] >= v40.length) || (v180.m256i_i32[6] < 0)) {
                // label LABEL_174:
                // goto LABEL_194;
            }
            NativeSupport.setByteArrayRegion(v40, v180.m256i_u32[6], 1, v181);
            while (1) {
                v180.m256i_i64[2] = v180.m256i_i64[1];
                v180.m256i_i32[6] = 1;
                v181 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v180.m256i_i64[1] == 0) {
                    break;
                }
                v59 = v180.m256i_i64[1].length;
                if ((v180.m256i_i32[6] >= v59) || (v180.m256i_i32[6] < 0)) {
                    // goto LABEL_174;
                }
                NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v181);
                if (0 >= 0xFF) {
                    v223 = *v180.m256i_i8;
                    *v180.m256i_i8 = v223;
                } else {
                    v56 = 0 + 1;
                }
                v180.m256i_i32[4] = ++v46;
                v180.m256i_i32[6] = 8;
                if (8 == 64) {
                    v180.m256i_i64[2] = new DESKeySpec();
                    if (v180.m256i_i64[2] != 0) {
                        *(v180.m256i_u64[2]) = *(v180.m256i_u64[1]);
                        v180.m256i_i64[1] = v180.m256i_i64[3];
                        v180.m256i_i64[2] = v180.m256i_i64[3];
                        v180.m256i_i64[3] = v180.m256i_i64[2];
                        if (v180.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v180.m256i_u64[3]);
                        if (v180.m256i_i64[0] == 0) {
                            break;
                        }
                        v180.m256i_i64[0] = v180.m256i_i64[0].generateSecret(v180.m256i_u64[1]);
                        v66 = new IvParameterSpec();
                        v180.m256i_i64[1] = v66;
                        if (v66 != 0) {
                            v180.m256i_i64[2] = v66;
                            v180.m256i_i32[6] = 8;
                            v180.m256i_i64[3] = new byte[8];
                            if (v180.m256i_i64[3] != 0) {
                                if (v180.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v180.m256i_u64[3]);
                                if (v178 == 0) {
                                    break;
                                }
                                v178.init(v179);
                                v178 = 2;
                                v71 = new long[2];
                                if (v71 != 0) {
                                    v178 = 0;
                                    if (((int)(NativeSupport.raw(56126, v199))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v74 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v199 = v74.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v76 = NewGlobalRef(v199);
                                        v73 = sub_46EF4360ED20(env, 56126, v76);
                                    }
                                    v178 = sub_46EF4360F510(env, v73);
                                    v179 = 0;
                                    v180.m256i_i32[0] = 8;
                                    while (1) {
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v73 == 0) {
                                            // goto LABEL_193;
                                        }
                                        v178 = v73.substring(v179);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(56127, v198))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v84 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v198 = v84.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v86 = NewGlobalRef(v198);
                                            v83 = sub_46EF4360ED20(env, 56127, v86);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v178 == 0) {
                                            // goto LABEL_193;
                                        }
                                        v178 = v178.getBytes(v83);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v179 = 0;
                                        v180.m256i_i64[0] = v178;
                                        v180.m256i_i32[2] = 0;
                                        if (v178 == 0) {
                                            // goto LABEL_193;
                                        }
                                        if (v180.m256i_i32[2] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[2] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v90 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[0] = *(v90 + v180.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v178, v90, 2);
                                        v180.m256i_i64[0] = ((long)v180.m256i_u32[0]) << 56;
                                        v180.m256i_i64[1] = v178;
                                        v180.m256i_i32[4] = 1;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v92 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v92 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v92, 2);
                                        v180.m256i_i64[2] = 2;
                                        v180.m256i_i64[0] = ((long)v180.m256i_u8[8]) << 48;
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v94 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v94 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v94, 2);
                                        v180.m256i_i64[2] = 3;
                                        v180.m256i_i64[0] = ((long)v180.m256i_u8[8]) << 40;
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v96 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v96 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v96, 2);
                                        v180.m256i_i64[2] = 4;
                                        v180.m256i_i64[0] = ((long)v180.m256i_u8[8]) << 32;
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v98 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v98 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v98, 2);
                                        v180.m256i_i64[2] = 5;
                                        v180.m256i_i64[0] = (int)(v180.m256i_i32[2] << 24);
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v100 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v100 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v100, 2);
                                        v180.m256i_i64[2] = 6;
                                        v180.m256i_i64[0] = v180.m256i_u8[8] << 16;
                                        v180.m256i_i64[1] = v178;
                                        if (v180.m256i_i32[4] >= v178.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v102 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v102 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v102, 2);
                                        v180.m256i_i64[2] = 7;
                                        v180.m256i_i64[0] = (int)(v180.m256i_i16[4] << 8);
                                        v180.m256i_i64[1] = v178;
                                        if ((v180.m256i_i32[4] >= v178.length) || (v180.m256i_i32[4] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v104 = GetPrimitiveArrayCritical(v178, 0);
                                        v180.m256i_i32[2] = *(v104 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v178, v104, 2);
                                        v180.m256i_i64[0] = v180.m256i_u8[8];
                                        v180.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v180.m256i_u64[1]) = *v180.m256i_i8;
                                        v180.m256i_i64[0] = v180.m256i_i64[2];
                                        v180.m256i_i32[2] = 8;
                                        v106 = new byte[8];
                                        v180.m256i_i64[1] = v106;
                                        if (v106 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v180.m256i_i64[2] = v106;
                                        v180.m256i_i32[6] = 0;
                                        v181 = (int)(SHIBYTE(v180.m256i_u64[1]));
                                        if (v180.m256i_i32[6] >= v106.length) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v106, v180.m256i_u32[6], 1, v181, String.class);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 1;
                                        v181 = (int)(SBYTE6(v180.m256i_u64[1]));
                                        v110 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v110) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v181);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 2;
                                        v181 = (int)(SBYTE5(v180.m256i_u64[1]));
                                        v112 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v112) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v181);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 3;
                                        v114 = (int)(v180.m256i_u64[1] >>> 32);
                                        v114 = SBYTE4(v180.m256i_u64[1]);
                                        v115 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v115) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v114);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 4;
                                        v117 = v180.m256i_u64[1] >> 24;
                                        v117 = SBYTE3(v180.m256i_u64[1]);
                                        v118 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v118) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v117);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 5;
                                        v120 = v180.m256i_u64[1] >> 16;
                                        v120 = SBYTE2(v180.m256i_u64[1]);
                                        v121 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v121) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v120);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 6;
                                        v123 = v180.m256i_u64[1] >> 8;
                                        v123 = SBYTE1(v180.m256i_u64[1]);
                                        v124 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v124) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v123);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 7;
                                        v181 = (int)(((int)(v180.m256i_u64[1] >>> 32)) >>> 32);
                                        v181 = (byte)v180.m256i_u64[1];
                                        v126 = v180.m256i_i64[1].length;
                                        if ((v180.m256i_i32[6] >= v126) || (v180.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        NativeSupport.setByteArrayRegion(v180.m256i_i64[1], v180.m256i_u32[6], 1, v181);
                                        v180.m256i_i64[1] = v178;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v180.m256i_i64[1] == 0) {
                                            // goto LABEL_193;
                                        }
                                        v180.m256i_i64[1] = v180.m256i_i64[1].doFinal(v180.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v180.m256i_i32[4] = 0;
                                        if (v180.m256i_i64[1] == 0) {
                                            // goto LABEL_193;
                                        }
                                        v130 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[4] >= v130) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[4] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v131 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[2] = *(v131 + v180.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v131, 2);
                                        v180.m256i_i64[1] = ((long)v180.m256i_u32[2]) << 56;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v180.m256i_i32[6] = 1;
                                        v132 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v132) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v133 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v133 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v133, 2);
                                        v180.m256i_i64[3] = 2;
                                        v180.m256i_i64[1] = ((long)v180.m256i_u8[16]) << 48;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v134 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v134) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v135 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v135 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v135, 2);
                                        v180.m256i_i64[3] = 3;
                                        v180.m256i_i64[1] = ((long)v180.m256i_u8[16]) << 40;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v136 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v136) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v137 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v137 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v137, 2);
                                        v180.m256i_i64[3] = 4;
                                        v180.m256i_i64[1] = ((long)v180.m256i_u8[16]) << 32;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v138 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v138) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v139 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v139 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v139, 2);
                                        v180.m256i_i64[3] = 5;
                                        v180.m256i_i64[1] = (int)(v180.m256i_i32[4] << 24);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v140 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v140) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v141 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v141 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v141, 2);
                                        v180.m256i_i64[3] = 6;
                                        v180.m256i_i64[1] = v180.m256i_u8[16] << 16;
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v142 = v180.m256i_i64[1].length;
                                        if (v180.m256i_i32[6] >= v142) {
                                            // goto LABEL_174;
                                        }
                                        if (v180.m256i_i32[6] < 0) {
                                            // goto LABEL_174;
                                        }
                                        v143 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v143 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v143, 2);
                                        v180.m256i_i64[3] = 7;
                                        v180.m256i_i64[1] = (int)(v180.m256i_i16[8] << 8);
                                        v180.m256i_i64[2] = v180.m256i_i64[1];
                                        v144 = v180.m256i_i64[1].length;
                                        if ((v180.m256i_i32[6] >= v144) || (v180.m256i_i32[6] < 0)) {
                                            // goto LABEL_174;
                                        }
                                        v145 = GetPrimitiveArrayCritical(v180.m256i_i64[1], 0);
                                        v180.m256i_i32[4] = *(v145 + v180.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v180.m256i_i64[1], v145, 2);
                                        v180.m256i_i64[3] = 255;
                                        v180.m256i_i64[1] = v180.m256i_u8[16];
                                        *(v180.m256i_u64[1]) = *v180.m256i_i8;
                                        v180.m256i_i64[0] = v180.m256i_i64[2];
                                        v146 = v56 + 1;
                                        if ((v56 + 1) < 0x100) {
        }
                                        if (v71 == 0) {
                                            // goto LABEL_193;
                                        }
                                        if ((((int)v179) >= v71.length) || (((int)v179) < 0)) {
                                            // goto LABEL_174;
                                        }
                                        SetLongArrayRegion(v71, (int)v179, 1, v180.m256i_i64[0], Cipher.class);
                                        v178 = 8;
                                        v179 = v178;
                                        if (8 >= v178) {
                                            cn.b = v71;
                                            v165 = new ConcurrentHashMap();
                                            if (v165 != 0) {
                                                if (v165 == 0) {
                                                    // goto LABEL_193;
                                                }
                                                super.<init>();
                                                cn.c = v165;
                                                v178 = jw.values();
                                                if (v178 == 0) {
                                                    // goto LABEL_193;
                                                }
                                                v178 = jni_558(env);
                                                cn.Z = (int)v178;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v154 = 0 + 1;
                                        }
                                        v179 = 8;
                                        v156 = 8 + 8;
                                        v180.m256i_i32[0] = 8 + 8;
                                        v78 = 0 + 1;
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
            // label LABEL_193:
            // label LABEL_194:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
