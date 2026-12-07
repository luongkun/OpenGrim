package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/db
public class db {

    private Map K; // Ljava/util/Map;
    private static String z; // Ljava/lang/String;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public db() {
        // non-native constructor; body in original jar
    }

    public List n(nx arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37f23e30  (()La/tR;)
    // lift confidence: low
    public tR m() {
            long v6;
            long v19;
            long v20;

        v6 = new tR();
        if (v6 != 0) {
            super.<init>();
            if (self == 0) {
                // goto LABEL_27;
            }
            v20 = self.o(nx.j);
            if (v6 == 0) {
                // goto LABEL_27;
            }
            v19 = v6.E(v20);
            if (self == 0) {
                // label LABEL_27:
                return null;
            }
            v20 = self.o(nx.W);
            if (v19 != 0) {
                v19 = v19.S(v20);
                return null;
            }
            // goto LABEL_27;
        }
    }

    // native EA: 0x46ef37f242c0  ((La/nx;)La/OL;)
    // lift confidence: low
    public OL o(nx arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v25;
            long v28;
            long v33;
            long v34;
            long v38;
            long v49;
            long v52;
            long v54;
            long v61;
            long v66;
            long v75;
            long v77;
            long v83;
            long v85;
            long v90;
            long v91;
            long v95;
            long v98;
            long v100;
            long v107;
            long v115;
            long v124;
            long v126;
            long v130;
            long v132;
            long v137;
            long v138;
            long v142;
            long v151;
            long v157;
            long v159;
            long v166;
            long v174;
            long v183;
            long v185;
            long v191;
            long v193;
            long v198;
            long v199;
            long v203;
            long v210;
            long v212;
            long v219;
            long v224;
            long v233;
            long v235;
            long v241;
            long v243;
            long v248;
            long v249;
            long v253;
            long v256;
            long v258;
            long v265;
            long v274;
            long v283;
            long v285;
            long v289;
            long v291;
            long v296;
            long v297;
            long v301;
            byte v307;
            long v311;
            long v313;
            long v320;
            long v325;
            long v334;
            long v336;
            long v342;
            long v344;
            long v349;
            long v350;
            long v354;
            int v357;
            long v366;
            long v368;
            long v371;
            long v377;
            long v380;
            long v386;
            long v389;
            long v391;
            long v397;
            long v399;
            long v401;
            long v407;
            long v412;
            long v415;
            long v421;
            long v425;
            long v427;
            long v433;
            long v437;
            long v439;
            long v441;
            long v446;
            long v447;
            long v451;
            long v454;
            long v463;
            long v465;
            long v470;
            long v471;
            long v475;
            long v477;
            long v479;
            long v486;
            long v491;
            long v500;
            long v502;
            long v508;
            long v510;
            long v512;
            long v519;
            long v524;
            long v533;
            long v535;
            long v541;
            long v554;
            long v555;
            long v556;
            long v558;
            long v562;
            long v569;

        if (db.class == 0) {
            // goto LABEL_4;
        }
        if (db.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = db.a ^ 0x4230A4257A04;
        if (((int)(NativeSupport.raw(55398, v554))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v366 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v368 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v371 = env;
            NativeSupport.raw(a1, v368, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v368[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v368[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v377 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v558 = v366.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v380 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v386 = GetStaticObjectField(Long.class);
            v380[0] = v386;
            v380[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v389 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v391 = new Object[3];
            v391[0] = v366;
            v391[1] = "\u00e9";
            v391[2] = v389;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v554 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v554 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v397 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 55398, v397);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v25 = new ArrayList();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v25 == 0) {
            // goto LABEL_449;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(55400, v554))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v399 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v401 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v401[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v401[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v401[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v407 = MethodType.methodType();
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
            v569 = v399.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v412 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v412[0] = Object.class;
            v415 = env;
            NativeSupport.raw(a1, v412, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v421 = GetStaticObjectField(Long.class);
            v412[2] = v421;
            v412[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v425 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v427 = new Object[3];
            v427[0] = v399;
            v427[1] = "\u00a5";
            v427[2] = v425;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v554 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v554 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v433 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 55400, v433);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v28 = new Object[4];
        v28[0] = self;
        v28[1] = arg0;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v33 = Long.valueOf();
        v28[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v34 = Long.valueOf();
        v28[3] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v38 = InternalUtil.invokeSpread();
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
        if (v38 == 0) {
            // goto LABEL_449;
        }
        v555 = v38.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v569 = db.a ^ 0x5B96CB0C1A38;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v555 == 0) {
                // goto LABEL_449;
            }
            v555 = (int)(v555.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v555) == 0) {
                // goto LABEL_425;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v555 == 0) {
                // goto LABEL_449;
            }
            v555 = v555.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (x5.class == 0) {
                // goto LABEL_4;
            }
            if ((v555 instanceof x5) == 0) {
                // goto LABEL_450;
            }
            if (a3.class == 0) {
                // goto LABEL_4;
            }
            v49 = new a3();
            if (v49 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v49 == 0) {
                // goto LABEL_449;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(55405, v554))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v52 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v54 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v54[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v54[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v54[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v61 = MethodType.methodType();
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
                v52.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v66 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v66[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v66[1] = Long.TYPE;
                v66[2] = Long.TYPE;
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
                v77[0] = v52;
                v77[1] = "\u00a5";
                v77[2] = v75;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v554 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v554 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v83 = NewGlobalRef(v554);
                v554 = sub_46EF4360ED20(a1, 55405, v83);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v85 = new Object[3];
            v85[0] = v555;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v90 = Long.valueOf();
            v85[1] = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v91 = Long.valueOf();
            v85[2] = v91;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v95 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (a3.class == 0) {
                // goto LABEL_4;
            }
            if (self.X == 0) {
                // goto LABEL_4;
            }
            if (v49 == 0) {
                // goto LABEL_449;
            }
            v555 = v49.X(v95);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(55407, v554))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v98 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v100 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v100[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v100[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v100[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v107 = MethodType.methodType();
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
                v562 = v98.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Float.class == 0) {
                    // goto LABEL_4;
                }
                if (Float.TYPE == 0) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v115 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v115[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v115[1] = Long.TYPE;
                v115[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v124 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v126 = new Object[3];
                v126[0] = v98;
                v126[1] = "\u00a5";
                v126[2] = v124;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v554 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v554 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v130 = NewGlobalRef(v554);
                v554 = sub_46EF4360ED20(a1, 55407, v130);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v132 = new Object[3];
            v132[0] = v555;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v137 = Long.valueOf();
            v132[1] = v137;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v138 = Long.valueOf();
            v132[2] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v142 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Float.class == 0) {
                // goto LABEL_4;
            }
            if (self.floatValue == 0) {
                // goto LABEL_4;
            }
            v556 = v142.floatValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Float.valueOf == 0) {
                // goto LABEL_4;
            }
            v556 = Float.valueOf(v556);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (a3.class == 0) {
                // goto LABEL_4;
            }
            if (self.e == 0) {
                // goto LABEL_4;
            }
            if (v555 == 0) {
                // goto LABEL_449;
            }
            v555 = v555.e(v556);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v151 = Long.valueOf(v569);
            v569[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v555 == 0) {
                // goto LABEL_449;
            }
            v555[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (db.class == 0) {
                // goto LABEL_4;
            }
            if (self.R == 0) {
                // goto LABEL_4;
            }
            if (self == 0) {
                // goto LABEL_449;
            }
            v556 = self.R(v555);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (a3.class == 0) {
                // goto LABEL_4;
            }
            if (self.a == 0) {
                // goto LABEL_4;
            }
            if (v555 == 0) {
                // goto LABEL_449;
            }
            v555 = v555.a(v556);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(55409, v554))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v157 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v159 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v159[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v159[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v159[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v166 = MethodType.methodType();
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
                v157.findStatic();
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
                v174 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v174[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v174[1] = Long.TYPE;
                v174[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v183 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v185 = new Object[3];
                v185[0] = v157;
                v185[1] = "\u00a5";
                v185[2] = v183;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v554 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v554 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v191 = NewGlobalRef(v554);
                v554 = sub_46EF4360ED20(a1, 55409, v191);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v193 = new Object[3];
            v193[0] = v555;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v198 = Long.valueOf();
            v193[1] = v198;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v199 = Long.valueOf();
            v193[2] = v199;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v203 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_4;
            }
            v556 = (int)(v203.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (a3.class == 0) {
                // goto LABEL_4;
            }
            if (self.N == 0) {
                // goto LABEL_4;
            }
            if (v555 == 0) {
                // goto LABEL_449;
            }
            v555 = v555.N(v556);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v22 != 0) {
                break;
            }
            // label LABEL_296:
            if (C1.class == 0) {
                v437 = NativeSupport.exceptionOccurred();
                v439 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v437, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(55420, v554))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v477 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v479 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v479[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v479[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v479[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v486 = MethodType.methodType();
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
                            v477.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v491 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v491[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v491[1] = Long.TYPE;
                            v491[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v500 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v502 = new Object[3];
                            v502[0] = v477;
                            v502[1] = "\u00e9";
                            v502[2] = v500;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v554 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v554 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v508 = NewGlobalRef(v554);
                            v554 = sub_46EF4360ED20(a1, 55420, v508);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v441 = new Object[3];
                        v441[0] = v437;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v446 = Long.valueOf();
                        v441[1] = v446;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v447 = Long.valueOf();
                        v441[2] = v447;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v451 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v451 == 0) {
                            // goto LABEL_449;
                        }
                        // goto LABEL_423;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_469;
            }
            if (v451 == 0) {
                if (v22 != 0) {
                    // goto LABEL_346;
                }
                // label LABEL_424:
                // label LABEL_425:
                if (OL.class == 0) {
                    // goto LABEL_4;
                }
                v454 = new OL();
                if (v454 == 0) {
                    // goto LABEL_4;
                }
                if (self. >= init>) {
                    // goto LABEL_4;
                }
                if (v454 != 0) {
                    super.<init>();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (self.R == 0) {
                        // goto LABEL_4;
                    }
                    if (v454 != 0) {
                        v555 = v454.R(v25);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (db.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.j == 0) {
                            // goto LABEL_4;
                        }
                        v556 = self.j(arg0);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.v == 0) {
                            // goto LABEL_4;
                        }
                        if (v555 != 0) {
                            v555 = v555.v(v556);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (db.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.R == 0) {
                                // goto LABEL_4;
                            }
                            v556 = self.R(arg0);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (self.f == 0) {
                                // goto LABEL_4;
                            }
                            if (v555 != 0) {
                                v555 = v555.f(v556);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (0 != 0) {
                                    PopLocalFrame(v555);
                                }
                                return null;
                            }
                        }
                    }
                }
                // label LABEL_449:
                // label LABEL_450:
                // goto LABEL_451;
                // goto LABEL_4;
            }
            v307 = v555 instanceof C1;
            if (v22 == 0) {
                // goto LABEL_424;
            }
            if (v307 != 0) {
                if (C1.class == 0) {
                    // goto LABEL_4;
                }
                if ((v555 instanceof C1) == 0) {
                    // goto LABEL_451;
                    // goto LABEL_4;
                }
                if (((int)(NativeSupport.raw(55421, v554))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v311 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v313 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v313[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v313[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v313[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v320 = MethodType.methodType();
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
                    v311.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v325 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v325[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v325[1] = Long.TYPE;
                    v325[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v334 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v336 = new Object[3];
                    v336[0] = v311;
                    v336[1] = "\u00a5";
                    v336[2] = v334;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v554 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v554 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v342 = NewGlobalRef(v554);
                    v554 = sub_46EF4360ED20(a1, 55421, v342);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v344 = new Object[3];
                v344[0] = v555;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v349 = Long.valueOf();
                v344[1] = v349;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v350 = Long.valueOf();
                v344[2] = v350;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v354 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (a3.class == 0) {
                    // goto LABEL_4;
                }
                if (self.p == 0) {
                    // goto LABEL_4;
                }
                if (v555 == 0) {
                    // goto LABEL_451;
                    // goto LABEL_4;
                }
                v555 = v555.p(v354);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            // label LABEL_346:
            if (List.class == 0) {
                // goto LABEL_4;
            }
            if (self.add == 0) {
                // goto LABEL_4;
            }
            if (v25 == 0) {
                // goto LABEL_451;
                // goto LABEL_4;
            }
            v555 = v25.add(v555);
            if (0 >= 0xFF) {
            } else {
                v357 = 0 + 1;
            }
            continue;
            // goto LABEL_4;
        }
        if (ou.class == 0) {
            v437 = NativeSupport.exceptionOccurred();
            v463 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v437, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(55414, v554))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v510 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v512 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v512[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v512[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v512[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v519 = MethodType.methodType();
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
                        v510.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v524 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v524[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v524[1] = Long.TYPE;
                        v524[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v533 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v535 = new Object[3];
                        v535[0] = v510;
                        v535[1] = "\u00e9";
                        v535[2] = v533;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v554 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v554 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v541 = NewGlobalRef(v554);
                        v554 = sub_46EF4360ED20(a1, 55414, v541);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v465 = new Object[3];
                    v465[0] = v437;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v470 = Long.valueOf();
                    v465[1] = v470;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v471 = Long.valueOf();
                    v465[2] = v471;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v475 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v475 == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_451;
                    }
                    // label LABEL_423:
                    Throw();
                    // goto LABEL_4;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_469:
            Throw(v437);
            // goto LABEL_4;
        }
        if ((v475 == 0) || ((v475 instanceof ou) == 0)) {
            // label LABEL_295:
            // goto LABEL_296;
        }
        if (ou.class == 0) {
            // goto LABEL_4;
        }
        if ((v555 instanceof ou) == 0) {
            // goto LABEL_451;
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(55415, v554))) == 0) {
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
            v235[1] = "\u00a5";
            v235[2] = v233;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v554 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v554 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v241 = NewGlobalRef(v554);
            v554 = sub_46EF4360ED20(a1, 55415, v241);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v243 = new Object[3];
        v243[0] = v555;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v248 = Long.valueOf();
        v243[1] = v248;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v249 = Long.valueOf();
        v243[2] = v249;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v253 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (a3.class == 0) {
            // goto LABEL_4;
        }
        if (self.O == 0) {
            // goto LABEL_4;
        }
        if (v555 != 0) {
            v555 = v555.O(v253);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(55417, v554))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v256 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v258 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v258[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v258[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v258[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v265 = MethodType.methodType();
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
                v256.findStatic();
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
                v274 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v274[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v274[1] = Long.TYPE;
                v274[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v283 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v285 = new Object[3];
                v285[0] = v256;
                v285[1] = "\u00a5";
                v285[2] = v283;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v554 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v554 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v289 = NewGlobalRef(v554);
                v554 = sub_46EF4360ED20(a1, 55417, v289);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v291 = new Object[3];
            v291[0] = v555;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v296 = Long.valueOf();
            v291[1] = v296;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v297 = Long.valueOf();
            v291[2] = v297;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v301 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v556 = v301.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v556 = Integer.valueOf(v556);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (a3.class == 0) {
                // goto LABEL_4;
            }
            if (self.d == 0) {
                // goto LABEL_4;
            }
            if (v555 == 0) {
                // goto LABEL_451;
                // goto LABEL_4;
            }
            v555 = v555.d(v556);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_295;
        }
        // label LABEL_451:
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37f2b3f0  ((La/tR;)V)
    // lift confidence: medium
    public void N(tR arg0) {
            long v21;

        v21 = arg0.N(nx.j);
        if (self == 0) {
            // goto LABEL_25;
        }
        self.C(&nx.j);
        if (arg0 == 0) {
            // label LABEL_25:
            return;
        }
        v21 = arg0.N(nx.W);
        self.C(&nx.W);
        return;
        // goto LABEL_25;
    }

    // native EA: 0x46ef37f2b810  ((La/nx;La/OL;)V)
    // lift confidence: low
    public void C(nx arg0, OL arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x1, CallFloatMethodA x1, CallObjectMethodA x2, CallStaticObjectMethodA x6, CallVoidMethodA x4, ExceptionCheck x272, ExceptionClear x36, ExceptionOccurred x68, GetStaticLongField x1, GetStaticObjectField x49, IsInstanceOf x37, NewGlobalRef x23, NewObjectArray x95, NewStringUTF x46, PopLocalFrame x1, SetObjectArrayElement x292, Throw x13, ThrowNew x17
        return;
    }

    // native EA: 0x46ef37f3b8f0  ((La/nx;)Z)
    // lift confidence: low
    public boolean j(nx arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v32;
            long v35;
            long v36;
            long v40;
            long v44;
            long v47;
            long v53;
            long v55;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v86;
            long v91;
            long v94;
            long v100;
            long v104;
            long v106;
            long v112;
            long v115;
            long v116;
            long v119;
            long v121;
            long v126;
            long v127;
            long v131;
            long v132;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v167;
            long v175;
            long v176;
            long v177;
            long v180;

        v10 = db.a ^ 0xF256D17C698;
        if (((int)(NativeSupport.raw(55408, v175))) == 0) {
            v44 = Object.lookup();
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v53 = env;
            NativeSupport.raw(a1, v47, 2, MethodType.class);
            v55 = MethodType.methodType();
            v176 = v44.findStatic();
            return false;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "\u00e9";
            v69[2] = v67;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 55408, v75);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        return false;
        v28 = Long.valueOf(db.a ^ 0x76293FB65F66);
        // [invalid target] db.a ^ 0x76293FB65F66[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_111;
        }
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(55411, v175))) == 0) {
            v77 = Object.lookup();
            return false;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v86 = MethodType.methodType();
            return false;
            v180 = v77.findStatic();
            return false;
            v91 = new Class[4];
            v91[0] = Object.class;
            v94 = env;
            NativeSupport.raw(a1, v91, 1, Object.class);
            v100 = GetStaticObjectField(Long.class);
            v91[2] = v100;
            v91[3] = Long.TYPE;
            v104 = MethodType.methodType();
            v106 = new Object[3];
            v106[0] = v77;
            v106[1] = "\u00a5";
            v106[2] = v104;
            v175 = InternalUtil.invokeMethodHandle();
            v175 = InternalUtil.spreadOf();
            v112 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(a1, 55411, v112);
        }
        v32 = new Object[4];
        v32[0] = self;
        v32[1] = arg0;
        v35 = Long.valueOf();
        v32[2] = v35;
        v36 = Long.valueOf();
        v32[3] = v36;
        v40 = InternalUtil.invokeSpread();
        if ((v22 != 0) && (v40 == 0)) {
            return false;
        }
        if (v40 != 0) {
            v177 = (int)(v40.a());
            return false;
        } else {
            v115 = env;
            if (NullPointerException.class == 0) {
                v116 = NativeSupport.raw(a1);
                // label LABEL_97:
                v119 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v116, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(55419, v175))) == 0) {
                            v136 = Object.lookup();
                            return false;
                            v138 = new Class[3];
                            v138[0] = MethodHandles.Lookup.class;
                            v138[1] = String.class;
                            v138[2] = MethodType.class;
                            v145 = MethodType.methodType();
                            return false;
                            v136.findStatic();
                            return false;
                            v150 = new Class[3];
                            v150[0] = Object.class;
                            v150[1] = Long.TYPE;
                            v150[2] = Long.TYPE;
                            v159 = MethodType.methodType();
                            v161 = new Object[3];
                            v161[0] = v136;
                            v161[1] = "\u00e9";
                            v161[2] = v159;
                            v175 = InternalUtil.invokeMethodHandle();
                            v175 = InternalUtil.spreadOf();
                            v167 = NewGlobalRef(v175);
                            v175 = sub_46EF4360ED20(a1, 55419, v167);
                        }
                        v121 = new Object[3];
                        v121[0] = v116;
                        v126 = Long.valueOf();
                        v121[1] = v126;
                        v127 = Long.valueOf();
                        v121[2] = v127;
                        v131 = InternalUtil.invokeSpread();
                        if (v131 != 0) {
                            v132 = env;
                            // label LABEL_115:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_111:
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v132 = env;
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v116 = NativeSupport.exceptionOccurred();
        // goto LABEL_97;
    }

    // native EA: 0x46ef37f3d6a0  ((La/nx;)F)
    // lift confidence: low
    public float R(nx arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v28;
            long v32;
            long v35;
            long v36;
            long v40;
            long v44;
            long v47;
            long v53;
            long v55;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v79;
            long v86;
            long v91;
            long v99;
            long v102;
            long v104;
            long v110;
            double v112;
            long v118;
            long v119;
            long v122;

        v10 = db.a ^ 0x6CFD75912FE9;
        if (((int)(NativeSupport.raw(55423, v118))) == 0) {
            v44 = Object.lookup();
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v53 = env;
            NativeSupport.raw(a1, v47, 2, MethodType.class);
            v55 = MethodType.methodType();
            v122 = v44.findStatic();
            return 0.0f;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v44;
            v69[1] = "\u00e9";
            v69[2] = v67;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 55423, v75);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        return 0.0f;
        v28 = Long.valueOf(db.a ^ 0x76293FB65F66);
        // [invalid target] db.a ^ 0x76293FB65F66[0] = /*value unresolved*/ null;
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(55424, v118))) == 0) {
            v77 = Object.lookup();
            return 0.0f;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v86 = MethodType.methodType();
            return 0.0f;
            v77.findStatic();
            return 0.0f;
            v91 = new Class[4];
            v91[0] = Object.class;
            v91[1] = Object.class;
            v99 = GetStaticObjectField(Long.class);
            v91[2] = v99;
            v91[3] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v77;
            v104[1] = "\u00a5";
            v104[2] = v102;
            v118 = InternalUtil.invokeMethodHandle();
            v118 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v118);
            v118 = sub_46EF4360ED20(a1, 55424, v110);
        }
        v32 = new Object[4];
        v32[0] = self;
        v32[1] = arg0;
        v35 = Long.valueOf();
        v32[2] = v35;
        v36 = Long.valueOf();
        v32[3] = v36;
        v40 = InternalUtil.invokeSpread();
        if ((v22 == 0) || (v40 != 0)) {
            if (v40 != 0) {
                v112 = v40.X();
                v119 = (int)v112;
                return 0.0f;
            }
            // goto LABEL_93;
        }
    }

    // native EA: 0x46ef37f3eaf0  ((La/nx;Z)V)
    // lift confidence: low
    public void x(nx arg0, boolean arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v29;
            long v33;
            long v36;
            long v37;
            long v41;
            long v48;
            long v56;
            long v64;
            int v71;
            long v75;
            long v81;
            long v84;
            long v89;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v113;
            long v115;
            long v118;
            long v123;
            long v126;
            long v129;
            long v138;
            long v140;
            long v146;
            long v152;
            long v154;
            long v155;
            long v157;

        v11 = db.a ^ 0x4A92C469723B;
        if (((int)(NativeSupport.raw(55426, v155))) == 0) {
            v157 = Object.lookup();
            return;
            v81 = new Class[3];
            v84 = env;
            NativeSupport.raw(a1, v81, 0, MethodHandles.Lookup.class);
            v81[1] = String.class;
            v81[2] = MethodType.class;
            v89 = MethodType.methodType();
            v157 = v157.findStatic();
            return;
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v157;
            v104[1] = "\u00e9";
            v104[2] = v102;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 55426, v110);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        return;
        v29 = Long.valueOf(db.a ^ 0x76293FB65F66);
        // [invalid target] db.a ^ 0x76293FB65F66[0] = /*value unresolved*/ null;
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(55428, v155))) == 0) {
            v113 = Object.lookup();
            v115 = new Class[3];
            v118 = env;
            NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v123 = MethodType.methodType();
            v154 = v113.findStatic();
            v126 = new Class[4];
            v126[0] = Object.class;
            v129 = env;
            NativeSupport.raw(a1, v126, 1, Object.class);
            v126[2] = Long.TYPE;
            v126[3] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v113;
            v140[1] = "\u00a5";
            v140[2] = v138;
            v155 = InternalUtil.invokeMethodHandle();
            v155 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v155);
            v155 = sub_46EF4360ED20(a1, 55428, v146);
        }
        v33 = new Object[4];
        v33[0] = self;
        v33[1] = arg0;
        v36 = Long.valueOf();
        v33[2] = v36;
        v37 = Long.valueOf();
        v33[3] = v37;
        v41 = InternalUtil.invokeSpread();
        if (v23 == 0) {
            // goto LABEL_45;
        }
        if (v41 == 0) {
            return;
        }
        return;
        v48 = Boolean.valueOf(arg1);
        arg1[0] = /*value unresolved*/ null;
        if (v41 != 0) {
            v41.D(arg1);
            // label LABEL_45:
            return;
            arg0[0] = /*value unresolved*/ null;
            v56 = Long.valueOf(db.a ^ 0x3BE9EB90D27D);
        // [invalid target] db.a ^ 0x3BE9EB90D27D[0] = /*value unresolved*/ null;
            v152 = self.z(db.a ^ 0x3BE9EB90D27D);
            return;
            v64 = Float.valueOf(v152);
            if (v152 != 0) {
                v152[0] = /*value unresolved*/ null;
                if (v41 != 0) {
                    v41.k(v152);
                    return;
                    v71 = Float.valueOf(v152);
                    if (v152 != 0) {
                        v152[0] = /*value unresolved*/ null;
                        v75 = Long.valueOf(db.a ^ 0x7C720A8A074C);
        // [invalid target] db.a ^ 0x7C720A8A074C[0] = /*value unresolved*/ null;
                        arg0[0] = /*value unresolved*/ null;
                        self.c(arg0);
                        return;
                    }
                }
            }
        }
    }

    // native EA: 0x46ef37f40960  ((La/nx;F)V)
    // lift confidence: low
    public void Y(nx arg0, float arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v30;
            long v34;
            long v36;
            long v37;
            long v38;
            long v42;
            long v48;
            int v56;
            long v60;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v99;
            long v102;
            long v107;
            long v110;
            long v112;
            long v120;
            long v122;
            long v127;
            long v128;
            long v130;
            long v133;
            long v134;
            long v138;
            long v139;
            long v145;
            long v146;
            long v150;
            long v152;
            long v153;
            byte v154;
            long v156;
            long v159;
            long v163;
            long v165;
            long v171;
            long v172;
            long v177;
            long v179;
            long v182;
            long v183;
            long v185;
            long v187;
            long v192;
            long v193;
            long v197;
            long v198;
            long v202;
            long v204;
            long v211;
            long v216;
            long v225;
            long v227;
            long v233;
            long v235;
            long v237;
            long v243;
            long v251;
            long v255;
            long v256;
            Object[] v257 = new Object[6];
            long v258;
            long v259;

        v11 = db.a ^ 0x3019CCC4C953;
        if (((int)(NativeSupport.raw(55435, v255))) == 0) {
            v65 = Object.lookup();
            return;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v258 = v65.findStatic();
            return;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "\u00e9";
            v90[2] = v88;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 55435, v96);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        return;
        v30 = Long.valueOf(db.a ^ 0x76293FB65F66);
        // [invalid target] db.a ^ 0x76293FB65F66[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_190;
        }
        arg0[0] = /*value unresolved*/ null;
        if (((int)(NativeSupport.raw(55436, v255))) == 0) {
            v258 = Object.lookup();
            v99 = new Class[3];
            v102 = env;
            NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v107 = MethodType.methodType();
            v259 = v258.findStatic();
            v110 = new Class[4];
            v110[0] = Object.class;
            v112 = env;
            NativeSupport.raw(a1, v110, 1, Object.class);
            v110[2] = Long.TYPE;
            v110[3] = Long.TYPE;
            v120 = MethodType.methodType();
            v122 = new Object[3];
            v122[0] = v258;
            v122[1] = "\u00a5";
            v122[2] = v120;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 55436, v127);
        }
        v34 = new Object[4];
        v34[0] = self;
        v34[1] = arg0;
        v36 = Long.valueOf();
        v37 = env;
        NativeSupport.raw(a1, v34, 2, v36);
        v38 = Long.valueOf();
        v34[3] = v38;
        v42 = InternalUtil.invokeSpread();
        if (v23 != 0) {
            if (v42 == 0) {
                return;
            }
            v42 = arg1;
            return;
            v48 = Float.valueOf(v42);
            if (v42 == 0) {
                // goto LABEL_190;
            }
            v42[0] = /*value unresolved*/ null;
            if (v42 == 0) {
                // goto LABEL_190;
            }
            v42.k(v42);
        }
        if (v23 == 0) {
            // label LABEL_52:
            v257 = arg1;
            return;
            v56 = Float.valueOf(0);
            if (0 != 0) {
                0[0] = /*value unresolved*/ null;
                v60 = Long.valueOf(db.a ^ 0x7C720A8A074C);
        // [invalid target] db.a ^ 0x7C720A8A074C[0] = /*value unresolved*/ null;
                arg0[0] = /*value unresolved*/ null;
                self.c(arg0);
                return;
            }
            // goto LABEL_190;
        }
        if (db.class == 0) {
            v128 = NativeSupport.exceptionOccurred();
            v130 = env;
            if ((NativeSupport.raw(a1, v128, Pl.class)) == 0) {
                if ((v128 instanceof Pl) != 0) {
                    // label LABEL_177:
                    // goto LABEL_178;
                }
                // label LABEL_221:
                v198 = env;
                // goto LABEL_222;
            }
            // label LABEL_132:
            if (((int)(NativeSupport.raw(55445, v255))) != 0) {
                // goto LABEL_133;
            }
            // label LABEL_151:
            v153 = NativeSupport.exceptionOccurred();
            // label LABEL_174:
            v185 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_221;
            }
            v154 = NativeSupport.raw(a1, v153, Pl.class);
            // goto LABEL_176;
            v138 = env;
            if (Class.class == 0) {
                // goto LABEL_173;
            }
            v156 = NativeSupport.raw(a1, 3, Class.class, 0);
            v138 = env;
            // label LABEL_173:
            v153 = NativeSupport.raw(a1);
            // goto LABEL_174;
            NativeSupport.raw(a1, v156, 2, v159);
            if (methodType == 0) {
                // goto LABEL_151;
            }
            v163 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            // goto LABEL_151;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_151;
            }
            v165 = env;
            if (self.findStatic == 0) {
                v153 = NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            v251 = NativeSupport.raw(a1, "a");
            v152.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_151;
            }
            v171 = env;
            v172 = NativeSupport.raw(a1, 3, Class.class, 0, v251, v163, MethodHandles.Lookup.class);
            v171 = env;
            NativeSupport.raw(a1, v172, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_172;
            }
            v177 = env;
            if (Long.TYPE == 0) {
                v183 = NativeSupport.raw(a1);
                // goto LABEL_237;
            }
            v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v172[1] = v179;
            v172[2] = Long.TYPE;
            // label LABEL_172:
            // label LABEL_237:
            if ((v183 instanceof Pl) == 0) {
                v198 = env;
                // goto LABEL_222;
            }
            // label LABEL_178:
            if (((int)(NativeSupport.raw(55447, v255))) == 0) {
                v202 = Object.lookup();
                return;
                v204 = new Class[3];
                v204[0] = MethodHandles.Lookup.class;
                v204[1] = String.class;
                v204[2] = MethodType.class;
                v211 = MethodType.methodType();
                return;
                v202.findStatic();
                return;
                v216 = new Class[3];
                v216[0] = Object.class;
                v216[1] = Long.TYPE;
                v216[2] = Long.TYPE;
                v225 = MethodType.methodType();
                v227 = new Object[3];
                v227[0] = v202;
                v227[1] = "\u00e9";
                v227[2] = v225;
                v255 = InternalUtil.invokeMethodHandle();
                v255 = InternalUtil.spreadOf();
                v233 = NewGlobalRef(v255);
                v255 = sub_46EF4360ED20(a1, 55447, v233);
            }
            v187 = new Object[3];
            v187[0] = v183;
            v192 = Long.valueOf();
            v187[1] = v192;
            v193 = Long.valueOf();
            v187[2] = v193;
            v197 = InternalUtil.invokeSpread();
            if (v197 != 0) {
                v198 = env;
                // label LABEL_222:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_190:
            return;
            v171 = env;
            v237 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
            v237[0] = v152;
            v237[1] = "\u00e9";
            v237[2] = v182;
            v255 = InternalUtil.invokeMethodHandle();
            v255 = InternalUtil.spreadOf();
            v243 = NewGlobalRef(v255);
            v255 = sub_46EF4360ED20(a1, 55445, v243);
            // label LABEL_133:
            v138 = env;
            v139 = NativeSupport.raw(a1, 3, Object.class, 0);
            v139[0] = v197;
            v145 = Long.valueOf();
            v139[1] = v145;
            v146 = Long.valueOf();
            v139[2] = v146;
            v150 = InternalUtil.invokeSpread();
            if (v150 != 0) {
                Throw();
            } else {
                v235 = env;
                if (NullPointerException.class == 0) {
                    v153 = NativeSupport.raw(a1);
                    // goto LABEL_174;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_151;
            // goto LABEL_173;
            // goto LABEL_172;
            v183 = NativeSupport.raw(a1);
            // goto LABEL_237;
            NativeSupport.exceptionOccurred();
            // label LABEL_147:
            // goto LABEL_221;
            // label LABEL_146:
            NativeSupport.raw(a1);
            // goto LABEL_147;
        }
        if (v150 != 0) {
            v256 = v150.j(0xF5E71A12DD3BDBEB);
            if (((int)v256) == 0) {
                return;
            }
            // goto LABEL_52;
        } else {
            v133 = env;
            if (NullPointerException.class == 0) {
                v134 = NativeSupport.raw(a1);
                // label LABEL_130:
                v130 = env;
                if ((NativeSupport.raw(a1, v134, Pl.class)) == 0) {
                    v154 = v134 instanceof Pl;
                    // label LABEL_176:
                    if (v154 != 0) {
                        // goto LABEL_177;
                    }
                    // goto LABEL_221;
                }
                // goto LABEL_132;
                // goto LABEL_146;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v134 = NativeSupport.exceptionOccurred();
        // goto LABEL_130;
    }

    // native EA: 0x46ef37f437e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void c(Object[] arg0) {
            byte v11;
            long v18;
            long v23;
            long v24;
            long v28;
            long v32;
            long v38;
            long v39;
            long v43;
            long v45;
            byte v49;
            long v51;
            long v54;
            byte v57;
            long v60;
            long v62;
            long v68;
            long v72;
            long v85;
            long v87;
            long v93;
            long v95;
            long v99;
            long v104;
            long v105;
            int v109;
            long v117;
            long v120;
            long v125;
            long v129;
            long v135;
            long v138;
            long v140;
            long v146;
            long v149;
            long v152;
            long v157;
            long v160;
            long v163;
            long v172;
            long v174;
            long v180;
            long v187;
            long v188;
            long v189;
            long v190;
            long v194;

        if (arg0 == 0) {
            // goto LABEL_107;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_113:
            // label LABEL_114:
            // label LABEL_108:
            // goto LABEL_110;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (self.longValue == 0) {
            // goto LABEL_110;
        }
        if (arg0[1] == 0) {
            // label LABEL_107:
            // goto LABEL_108;
        }
        arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (db.class == 0) {
            // goto LABEL_110;
        }
        if (db.a == 0) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (((int)(NativeSupport.raw(55439, v187))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v190 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v117 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v120 = env;
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_110;
            }
            v117[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v117[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            if (self.findStatic == 0) {
                // goto LABEL_110;
            }
            v190 = v190.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v129 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_110;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_110;
            }
            v135 = GetStaticObjectField(Long.class);
            v129[0] = v135;
            v129[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            v140 = new Object[3];
            v140[0] = v190;
            v140[1] = "\u00e9";
            v140[2] = v138;
            if (InternalUtil.class == 0) {
                // goto LABEL_110;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_110;
            }
            v187 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_110;
            }
            v187 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v146 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 55439, v146);
        }
        if (Object.class == 0) {
            // goto LABEL_110;
        }
        v18 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v23 = Long.valueOf();
        v18[0] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v24 = Long.valueOf();
        v18[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_110;
        }
        v28 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_110;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (nx.class == 0) {
            // goto LABEL_110;
        }
        if ((arg0[0] instanceof nx) == 0) {
            // label LABEL_141:
            // goto LABEL_114;
        }
        if (((int)(NativeSupport.raw(55441, v187))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v190 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v149 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v152 = env;
            NativeSupport.raw(a1, v149, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_110;
            }
            v149[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v149[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v157 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            if (self.findStatic == 0) {
                // goto LABEL_110;
            }
            v189 = v190.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (List.class == 0) {
                // goto LABEL_110;
            }
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v160 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            v160[0] = Object.class;
            v163 = env;
            NativeSupport.raw(a1, v160, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_110;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_110;
            }
            v160[2] = Long.TYPE;
            v160[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v172 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            v174 = new Object[3];
            v174[0] = v190;
            v174[1] = "\u00a5";
            v174[2] = v172;
            if (InternalUtil.class == 0) {
                // goto LABEL_110;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_110;
            }
            v187 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_110;
            }
            v187 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v180 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 55441, v180);
        }
        v32 = new Object[4];
        v32[0] = self;
        v32[1] = arg0[0];
        v38 = Long.valueOf();
        v32[2] = v38;
        v39 = Long.valueOf();
        v32[3] = v39;
        v43 = InternalUtil.invokeSpread();
        if (v43 != 0) {
            v45 = v43.iterator();
            do {
                v188 = 0;
                if (self.hasNext == 0) {
                    break;
                }
                if (v45 == 0) {
                    // goto LABEL_107;
                }
                v49 = v45.hasNext();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (v49 == 0) {
                    break;
                }
                if (self.next == 0) {
                    break;
                }
                v51 = v45.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (x5.class == 0) {
                    break;
                }
                v54 = env;
                if ((NativeSupport.raw(a1, v51, x5.class)) == 0) {
                    // goto LABEL_141;
                }
                if (arg0 == 0) {
                    // goto LABEL_107;
                }
                if (arg0.length <= 2) {
                    // goto LABEL_3;
                }
                if (Float.class == 0) {
                    break;
                }
                v57 = arg0[2] instanceof Float;
                if (v57 == 0) {
                    // goto LABEL_113;
                }
                if (Float.class == 0) {
                    break;
                }
                if (self.floatValue == 0) {
                    break;
                }
                if (arg0[2] == 0) {
                    // goto LABEL_107;
                }
                arg0[2].floatValue();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)(NativeSupport.raw(55443, v187))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_110;
                    }
                    if (lookup == 0) {
                        // goto LABEL_110;
                    }
                    v60 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    // goto LABEL_110;
                    if (Class.class == 0) {
                        // goto LABEL_110;
                    }
                    v62 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_110;
                    }
                    v62[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_110;
                    }
                    v62[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_110;
                    }
                    v62[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_110;
                    }
                    v68 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    // goto LABEL_110;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_110;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_110;
                    }
                    v194 = v60.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    // goto LABEL_110;
                    if (Class.class == 0) {
                        // goto LABEL_110;
                    }
                    v72 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_110;
                    }
                    v72[0] = Object.class;
                    if (Float.class == 0) {
                        // goto LABEL_110;
                    }
                    if (Float.TYPE == 0) {
                        // goto LABEL_110;
                    }
                    v72[1] = Float.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_110;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_110;
                    }
                    v72[2] = Long.TYPE;
                    v72[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_110;
                    }
                    v85 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_110;
                    }
                    v87 = new Object[3];
                    v87[0] = v60;
                    v87[1] = "\u00a5";
                    v87[2] = v85;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_110;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_110;
                    }
                    v187 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_110;
                    }
                    v187 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_110;
                    }
                    v93 = NewGlobalRef(v187);
                    v187 = sub_46EF4360ED20(a1, 55443, v93);
                }
                if (Object.class == 0) {
                    break;
                }
                v95 = new Object[4];
                v95[0] = v51;
                if (Float.class == 0) {
                    break;
                }
                if (Float.valueOf == 0) {
                    break;
                }
                v99 = Float.valueOf();
                v95[1] = v99;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v104 = Long.valueOf();
                v95[2] = v104;
                if (NativeSupport.hasException()) {
                    break;
                }
                v105 = Long.valueOf();
                v95[3] = v105;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                InternalUtil.invokeSpread();
                break;
                if (((int)v188) >= 0xFF) {
                } else {
                    v109 = v188 + 1;
                }
            } while (Iterator.class != 0);
            // goto LABEL_110;
        }
        // goto LABEL_107;
        // label LABEL_110:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37f45940  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private float z(Object[] arg0) {
            byte v13;
            long v16;
            long v21;
            long v26;
            long v27;
            long v28;
            long v32;
            long v34;
            long v40;
            long v41;
            long v42;
            long v46;
            long v48;
            float v49;
            byte v53;
            long v55;
            long v58;
            long v60;
            long v62;
            long v63;
            long v70;
            long v72;
            long v77;
            long v79;
            long v80;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v103;
            long v104;
            byte v110;
            long v112;
            long v114;
            long v121;
            long v128;
            long v137;
            long v139;
            long v145;
            long v147;
            long v152;
            long v153;
            long v157;
            double v159;
            int v160;
            long v170;
            long v173;
            long v178;
            long v182;
            long v188;
            long v191;
            long v193;
            long v199;
            long v202;
            long v205;
            long v210;
            long v213;
            long v215;
            long v223;
            long v225;
            long v229;
            long v230;
            long v231;
            long v233;
            long v235;
            long v241;
            long v242;
            long v246;
            long v248;
            long v250;
            long v257;
            long v262;
            long v265;
            long v273;
            long v275;
            long v281;
            long v288;
            long v293;
            long v294;
            long v298;
            long v299;
            byte v301;
            long v303;
            long v305;
            long v312;
            long v316;
            long v326;
            long v328;
            long v334;
            long v336;
            long v339;
            long v340;
            long v343;
            long v347;
            long v349;
            long v350;
            long v357;
            long v359;
            long v364;
            long v365;
            long v370;
            long v372;
            long v375;
            long v377;
            long v383;
            long v387;
            long v389;
            long v395;
            long v403;
            long v412;
            long v414;
            long v420;
            long v422;
            long v428;
            long v429;
            long v433;
            long v435;
            byte v437;
            long v438;
            long v440;
            long v445;
            long v446;
            long v450;
            long v452;
            long v454;
            long v457;
            long v459;
            long v466;
            long v470;
            long v479;
            long v481;
            long v487;
            long v489;
            long v494;
            long v495;
            long v509;
            long v516;
            long v517;
            long v518;
            long v519;
            long v520;
            long v524;

        if (arg0 == 0) {
            // goto LABEL_460;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_461;
        }
        if (nx.class == 0) {
            // goto LABEL_463;
        }
        if ((arg0[1] instanceof nx) == 0) {
            // label LABEL_385:
            // goto LABEL_386;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_463;
        }
        v13 = arg0[0] instanceof Long;
        if (v13 == 0) {
            // label LABEL_386:
            // goto LABEL_461;
        }
        if (Long.class == 0) {
            // goto LABEL_463;
        }
        if (self.longValue == 0) {
            // goto LABEL_463;
        }
        if (arg0[0] == 0) {
            // goto LABEL_460;
        }
        v16 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_463;
        }
        if (db.class == 0) {
            // goto LABEL_463;
        }
        if (db.a == 0) {
            // goto LABEL_463;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_463;
        }
        if (((int)(NativeSupport.raw(55449, v516))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            if (lookup == 0) {
                // goto LABEL_463;
            }
            v517 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            // goto LABEL_463;
            if (Class.class == 0) {
                // goto LABEL_463;
            }
            v170 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_463;
            }
            v173 = env;
            NativeSupport.raw(a1, v170, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_463;
            }
            v170[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_463;
            }
            v170[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_463;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_463;
            }
            if (self.findStatic == 0) {
                // goto LABEL_463;
            }
            v517 = v517.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            // goto LABEL_463;
            if (Class.class == 0) {
                // goto LABEL_463;
            }
            v182 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_463;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_463;
            }
            v188 = GetStaticObjectField(Long.class);
            v182[0] = v188;
            v182[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_463;
            }
            v191 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            v193 = new Object[3];
            v193[0] = v517;
            v193[1] = "\u00e9";
            v193[2] = v191;
            if (InternalUtil.class == 0) {
                // goto LABEL_463;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_463;
            }
            v516 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_463;
            }
            v516 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            v199 = NewGlobalRef(v516);
            v516 = sub_46EF4360ED20(a1, 55449, v199);
        }
        if (Object.class == 0) {
            // goto LABEL_463;
        }
        v21 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_463;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_463;
        }
        v26 = Long.valueOf();
        v21[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_463;
        }
        v27 = v16 ^ db.a;
        v28 = Long.valueOf();
        v21[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_463;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_463;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_463;
        }
        v32 = InternalUtil.invokeSpread();
        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
            // goto LABEL_463;
        }
        if (((int)(NativeSupport.raw(55451, v516))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            if (lookup == 0) {
                // goto LABEL_463;
            }
            v518 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (CallSite.class == 0) {
                // goto LABEL_463;
            }
            if (Class.class == 0) {
                // goto LABEL_463;
            }
            v202 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_463;
            }
            v205 = env;
            NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_463;
            }
            v202[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_463;
            }
            v202[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_463;
            }
            v210 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (db.class == 0) {
                // goto LABEL_463;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_463;
            }
            if (self.findStatic == 0) {
                // goto LABEL_463;
            }
            v519 = v518.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (List.class == 0) {
                // goto LABEL_463;
            }
            if (Class.class == 0) {
                // goto LABEL_463;
            }
            v213 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            v213[0] = Object.class;
            v215 = env;
            NativeSupport.raw(a1, v213, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_463;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_463;
            }
            v213[2] = Long.TYPE;
            v213[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_463;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            v225 = new Object[3];
            v225[0] = v518;
            v225[1] = "\u00a5";
            v225[2] = v223;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_463;
            }
            v516 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_463;
            }
            v516 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            v229 = NewGlobalRef(v516);
            v516 = sub_46EF4360ED20(a1, 55451, v229);
        }
        if (Object.class == 0) {
            // goto LABEL_463;
        }
        v34 = new Object[4];
        v34[0] = self;
        v34[1] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_463;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_463;
        }
        v40 = Long.valueOf();
        v41 = env;
        NativeSupport.raw(a1, v34, 2, v40);
        if (NativeSupport.hasException()) {
            // goto LABEL_463;
        }
        v42 = Long.valueOf();
        v34[3] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_463;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_463;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_463;
        }
        v46 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_463;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_463;
        }
        if (List.class == 0) {
            // goto LABEL_463;
        }
        if (self.iterator == 0) {
            // goto LABEL_463;
        }
        if (v46 == 0) {
            // label LABEL_460:
            // label LABEL_461:
            if (NullPointerException.class == 0) {
                // goto LABEL_463;
            }
            // goto LABEL_462;
        }
        v48 = v46.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_463;
        }
        if (Iterator.class == 0) {
            // goto LABEL_463;
        }
        v49 = 3.4028235e38;
        while (1) {
            v520 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_463;
            }
            if (v48 == 0) {
                // goto LABEL_460;
            }
            v53 = v48.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (v53 == 0) {
                if (v27 > 0x28EF786D5619DB8A) {
                    // goto LABEL_248;
                }
                if ((v32 == 0) || (, v49 != 3.4028235e38)) {
                    if (0 != 0) {
                        // goto LABEL_464;
                    }
                    return 0.0f;
                }
                // label LABEL_248:
                if (((int)(NativeSupport.raw(55460, v516))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_463;
                    }
                    if (lookup == 0) {
                        // goto LABEL_463;
                    }
                    v303 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    // goto LABEL_463;
                    if (Class.class == 0) {
                        // goto LABEL_463;
                    }
                    v305 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_463;
                    }
                    v305[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_463;
                    }
                    v305[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_463;
                    }
                    v305[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_463;
                    }
                    v312 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    // goto LABEL_463;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_463;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_463;
                    }
                    v518 = v303.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    if (List.class == 0) {
                        // goto LABEL_463;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_463;
                    }
                    v316 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_463;
                    }
                    v316[0] = Object.class;
                    v316[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_463;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_463;
                    }
                    v316[2] = Long.TYPE;
                    v316[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_463;
                    }
                    v326 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_463;
                    }
                    v328 = new Object[3];
                    v328[0] = v303;
                    v328[1] = "\u00a5";
                    v328[2] = v326;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_463;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_463;
                    }
                    v516 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_463;
                    }
                    v516 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    v334 = NewGlobalRef(v516);
                    v516 = sub_46EF4360ED20(a1, 55460, v334);
                }
                if (Object.class == 0) {
                    // goto LABEL_463;
                }
                v288 = new Object[4];
                v288[0] = self;
                v288[1] = arg0[1];
                if (Long.class == 0) {
                    // goto LABEL_463;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_463;
                }
                v293 = Long.valueOf();
                v288[2] = v293;
                if (NativeSupport.hasException()) {
                    // goto LABEL_463;
                }
                v294 = Long.valueOf();
                v288[3] = v294;
                if (NativeSupport.hasException()) {
                    // goto LABEL_463;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_463;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_463;
                }
                v298 = InternalUtil.invokeSpread();
                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                    // goto LABEL_463;
                }
                if (v32 == 0) {
                    // label LABEL_340:
                    if (x5.class == 0) {
                        // goto LABEL_463;
                    }
                    if ((v298 instanceof x5) != 0) {
                        if (((int)(NativeSupport.raw(55465, v516))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_463;
                            }
                            if (lookup == 0) {
                                // goto LABEL_463;
                            }
                            v387 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            // goto LABEL_463;
                            if (Class.class == 0) {
                                // goto LABEL_463;
                            }
                            v389 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_463;
                            }
                            v389[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_463;
                            }
                            v389[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_463;
                            }
                            v389[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_463;
                            }
                            v395 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            // goto LABEL_463;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_463;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_463;
                            }
                            v518 = v387.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            if (Float.class == 0) {
                                // goto LABEL_463;
                            }
                            if (Float.TYPE == 0) {
                                // goto LABEL_463;
                            }
                            if (Class.class == 0) {
                                // goto LABEL_463;
                            }
                            v403 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_463;
                            }
                            v403[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_463;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_463;
                            }
                            v403[1] = Long.TYPE;
                            v403[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_463;
                            }
                            v412 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_463;
                            }
                            v414 = new Object[3];
                            v414[0] = v387;
                            v414[1] = "\u00a5";
                            v414[2] = v412;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_463;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_463;
                            }
                            v516 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_463;
                            }
                            v516 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            v420 = NewGlobalRef(v516);
                            v516 = sub_46EF4360ED20(a1, 55465, v420);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_463;
                        }
                        v422 = new Object[3];
                        v422[0] = v298;
                        if (Long.class == 0) {
                            // goto LABEL_463;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_463;
                        }
                        v428 = Long.valueOf();
                        v422[1] = v428;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_463;
                        }
                        v429 = Long.valueOf();
                        v422[2] = v429;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_463;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_463;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_463;
                        }
                        v433 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_463;
                        }
                        if (Float.class == 0) {
                            // goto LABEL_463;
                        }
                        if (self.floatValue == 0) {
                            // goto LABEL_463;
                        }
                        v433.floatValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_463;
                        }
                        // goto LABEL_383;
                    }
                    // goto LABEL_385;
                }
                if (List.class == 0) {
                    v231 = NativeSupport.exceptionOccurred();
                    v336 = env;
                    if ((NativeSupport.raw(a1, v231, Pl.class)) != 0) {
                        // goto LABEL_308;
                    }
                    if ((v231 instanceof Pl) != 0) {
                        // label LABEL_420:
                        if (((int)(NativeSupport.raw(55464, v516))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_463;
                            }
                            if (lookup == 0) {
                                // goto LABEL_463;
                            }
                            v457 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            // goto LABEL_463;
                            if (Class.class == 0) {
                                // goto LABEL_463;
                            }
                            v459 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_463;
                            }
                            v459[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_463;
                            }
                            v459[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_463;
                            }
                            v459[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_463;
                            }
                            v466 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            // goto LABEL_463;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_463;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_463;
                            }
                            v517 = v457.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            // goto LABEL_463;
                            if (Class.class == 0) {
                                // goto LABEL_463;
                            }
                            v470 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_463;
                            }
                            v470[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_463;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_463;
                            }
                            v470[1] = Long.TYPE;
                            v470[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_463;
                            }
                            v479 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_463;
                            }
                            v481 = new Object[3];
                            v481[0] = v457;
                            v481[1] = "\u00e9";
                            v481[2] = v479;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_463;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_463;
                            }
                            v516 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_463;
                            }
                            v516 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_463;
                            }
                            v487 = NewGlobalRef(v516);
                            v516 = sub_46EF4360ED20(a1, 55464, v487);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_463;
                        }
                        v489 = new Object[3];
                        v489[0] = v231;
                        if (Long.class == 0) {
                            // goto LABEL_463;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_463;
                        }
                        v494 = Long.valueOf();
                        v489[1] = v494;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_463;
                        }
                        v495 = Long.valueOf();
                        v489[2] = v495;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_463;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_463;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_463;
                        }
                        v246 = InternalUtil.invokeSpread();
                        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                            // goto LABEL_463;
                        }
                        if (v246 != 0) {
                            // goto LABEL_459;
                        }
                        // goto LABEL_460;
                    }
                    // label LABEL_388:
                    Throw(v231);
                    // goto LABEL_463;
                    // label LABEL_387:
                    NativeSupport.raw(a1);
                    // goto LABEL_388;
                }
                if (v298 != 0) {
                    v301 = v298.isEmpty();
                    if (v301 != 0) {
                        // label LABEL_383:
                        if (0 != 0) {
                            // goto LABEL_464;
                        }
                        return 0.0f;
                    }
                    if (List.class == 0) {
                        // goto LABEL_463;
                    }
                    if (self.getFirst == 0) {
                        // goto LABEL_463;
                    }
                    v299 = v298.getFirst();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    // goto LABEL_340;
                } else {
                    v339 = env;
                    if (NullPointerException.class == 0) {
                        v340 = NativeSupport.raw(a1);
                        // label LABEL_305:
                        v336 = env;
                        if ((NativeSupport.raw(a1, v340, Pl.class)) == 0) {
                            v343 = env;
                            // label LABEL_396:
                            v437 = NativeSupport.raw(a1, v340, Pl.class);
                            // label LABEL_419:
                            if (v437 == 0) {
                                // goto LABEL_388;
                            }
                            // goto LABEL_420;
                        }
                        // label LABEL_308:
                        if (((int)(NativeSupport.raw(55462, v516))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_415;
                            }
                            if (lookup == 0) {
                                // goto LABEL_415;
                            }
                            v347 = Object.lookup();
                            // goto LABEL_415;
                            v349 = env;
                            if (Class.class == 0) {
                                // goto LABEL_409;
                            }
                            v350 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v349 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_409;
                            }
                            NativeSupport.raw(a1, v350, 0, MethodHandles.Lookup.class);
                            v349 = env;
                            if (String.class == 0) {
                                // goto LABEL_409;
                            }
                            NativeSupport.raw(a1, v350, 1, String.class);
                            v349 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_409;
                            }
                            NativeSupport.raw(a1, v350, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_415;
                            }
                            v357 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_415;
                            }
                            // goto LABEL_415;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_415;
                            }
                            v359 = env;
                            if (self.findStatic == 0) {
                                v435 = NativeSupport.raw(a1);
                                // label LABEL_417:
                                v233 = env;
                                if (Pl.class == 0) {
                                    // label LABEL_466:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_388;
                                }
                                v437 = NativeSupport.raw(a1, v435, Pl.class);
                                // goto LABEL_419;
                            }
                            v509 = NativeSupport.raw(a1, "a");
                            v517 = v347.findStatic();
                            if (NativeSupport.hasException()) {
                                // label LABEL_415:
                                v435 = NativeSupport.exceptionOccurred();
                                // goto LABEL_417;
                            }
                            if (Pl.class == 0) {
                                v246 = NativeSupport.exceptionOccurred();
                                // goto LABEL_459;
                            }
                            v364 = env;
                            if (Class.class == 0) {
                                // goto LABEL_394;
                            }
                            v365 = NativeSupport.raw(a1, 3, Class.class, 0, v509, v357);
                            v364 = env;
                            if (Object.class == 0) {
                                // goto LABEL_394;
                            }
                            NativeSupport.raw(a1, v365, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_336;
                            }
                            v370 = env;
                            if (Long.TYPE == 0) {
                                v383 = NativeSupport.raw(a1);
                                // goto LABEL_395;
                            }
                            v372 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v365[1] = v372;
                            v365[2] = Long.TYPE;
                            // label LABEL_336:
                            // label LABEL_395:
                            v343 = env;
                            // goto LABEL_396;
                            v364 = env;
                            if (Object.class == 0) {
                                // label LABEL_394:
                                v383 = NativeSupport.raw(a1);
                                // goto LABEL_395;
                            }
                            v377 = NativeSupport.raw(a1, 3, Object.class, 0, v365);
                            v377[0] = v347;
                            v377[1] = "\u00e9";
                            v377[2] = v375;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_336;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_336;
                            }
                            v516 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_336;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_336;
                            }
                            v516 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_336;
                            }
                            v438 = NewGlobalRef(v516);
                            v516 = sub_46EF4360ED20(a1, 55462, v438);
                        }
                        v349 = env;
                        v440 = NativeSupport.raw(a1, 3, Object.class, 0, v288);
                        v440[0] = v340;
                        v445 = Long.valueOf();
                        v440[1] = v445;
                        v446 = Long.valueOf();
                        v440[2] = v446;
                        v450 = InternalUtil.invokeSpread();
                        v452 = env;
                        if (NativeSupport.hasException()) {
                            v435 = NativeSupport.raw(a1);
                            // goto LABEL_417;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v450 != 0) {
                                Throw(v450);
                            } else {
                                v454 = env;
                                if (NullPointerException.class == 0) {
                                    v435 = NativeSupport.raw(a1);
                                    // goto LABEL_417;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // goto LABEL_415;
                        // label LABEL_409:
                        v435 = NativeSupport.raw(a1);
                        // goto LABEL_417;
                        // goto LABEL_387;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v340 = NativeSupport.exceptionOccurred();
                // goto LABEL_305;
            }
            if (self.next == 0) {
                // goto LABEL_463;
            }
            v55 = v340.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (x5.class == 0) {
                // goto LABEL_463;
            }
            v58 = env;
            if ((NativeSupport.raw(a1, v55, x5.class)) == 0) {
                // goto LABEL_243;
            }
            if (v517 == 0) {
                // goto LABEL_248;
            }
            if (((int)(NativeSupport.raw(55452, v516))) == 0) {
                break;
            }
            // label LABEL_81:
            v62 = env;
            if (Object.class == 0) {
                // goto LABEL_197;
            }
            v98 = NativeSupport.raw(a1, 3, Object.class, 0);
            v98[0] = v55;
            if (Long.class == 0) {
                // goto LABEL_196;
            }
            if (Long.class == 0) {
                // goto LABEL_196;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_196;
            }
            v103 = Long.valueOf();
            v98[1] = v103;
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            v104 = Long.valueOf();
            v98[2] = v104;
            if (NativeSupport.hasException()) {
                // goto LABEL_196;
            }
            // label LABEL_196:
            v230 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
            if (v110 != 0) {
                if (((int)(NativeSupport.raw(55456, v516))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_463;
                    }
                    if (lookup == 0) {
                        // goto LABEL_463;
                    }
                    v112 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    // goto LABEL_463;
                    if (Class.class == 0) {
                        // goto LABEL_463;
                    }
                    v114 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_463;
                    }
                    v114[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_463;
                    }
                    v114[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_463;
                    }
                    v114[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_463;
                    }
                    v121 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    // goto LABEL_463;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_463;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_463;
                    }
                    v524 = v112.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    if (Float.class == 0) {
                        // goto LABEL_463;
                    }
                    if (Float.TYPE == 0) {
                        // goto LABEL_463;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_463;
                    }
                    v128 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_463;
                    }
                    v128[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_463;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_463;
                    }
                    v128[1] = Long.TYPE;
                    v128[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_463;
                    }
                    v137 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_463;
                    }
                    v139 = new Object[3];
                    v139[0] = v112;
                    v139[1] = "\u00a5";
                    v139[2] = v137;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_463;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_463;
                    }
                    v516 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_463;
                    }
                    v516 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_463;
                    }
                    v145 = NewGlobalRef(v516);
                    v516 = sub_46EF4360ED20(a1, 55456, v145);
                }
                if (Object.class == 0) {
                    // goto LABEL_463;
                }
                v147 = new Object[3];
                v147[0] = v55;
                if (Long.class == 0) {
                    // goto LABEL_463;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_463;
                }
                v152 = Long.valueOf();
                v147[1] = v152;
                if (NativeSupport.hasException()) {
                    // goto LABEL_463;
                }
                v153 = Long.valueOf();
                v147[2] = v153;
                if (NativeSupport.hasException()) {
                    // goto LABEL_463;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_463;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_463;
                }
                v157 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_463;
                }
                if (Float.class == 0) {
                    // goto LABEL_463;
                }
                if (self.floatValue == 0) {
                    // goto LABEL_463;
                }
                v157.floatValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_463;
                }
                v159 = sub_46EF4360F650(a1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_463;
                }
            }
            if (((int)v520) >= 0xFF) {
            } else {
                v160 = v520 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_463;
            }
        }
        if (Object.class == 0) {
            // goto LABEL_196;
        }
        if (lookup == 0) {
            // goto LABEL_196;
        }
        v60 = Object.lookup();
        // goto LABEL_196;
        v62 = env;
        if (Class.class == 0) {
            // goto LABEL_197;
        }
        v63 = NativeSupport.raw(a1, 3, Class.class, 0);
        v62 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v63, 0, MethodHandles.Lookup.class);
        v62 = env;
        if (String.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v63, 1, String.class);
        v62 = env;
        if (MethodType.class == 0) {
            // goto LABEL_197;
        }
        NativeSupport.raw(a1, v63, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_196;
        }
        v70 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        // goto LABEL_196;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_196;
        }
        v72 = env;
        NativeSupport.raw(a1, "a");
        v524 = v60.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        if (Boolean.class == 0) {
            // goto LABEL_196;
        }
        v77 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_293;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v62 = env;
        // label LABEL_197:
        v230 = NativeSupport.raw(a1);
        // goto LABEL_198;
        NativeSupport.raw(a1, v79, 0, v80);
        if (Long.class == 0) {
            // goto LABEL_196;
        }
        v77 = env;
        if (Long.TYPE == 0) {
            // label LABEL_293:
            v230 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v85 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v79[1] = v85;
        v79[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_196;
        }
        v88 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        v62 = env;
        if (Object.class == 0) {
            // goto LABEL_197;
        }
        v90 = NativeSupport.raw(a1, 3, Object.class, 0, v79, v70);
        v90[0] = v60;
        v90[1] = "\u00a5";
        v90[2] = v88;
        if (InternalUtil.class == 0) {
            // goto LABEL_196;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_196;
        }
        v516 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_196;
        }
        v516 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_196;
        }
        v96 = NewGlobalRef(v516);
        v516 = sub_46EF4360ED20(a1, 55452, v96);
        // goto LABEL_81;
        v230 = NativeSupport.raw(a1);
        // label LABEL_198:
        v233 = env;
        if (Pl.class == 0) {
            // goto LABEL_466;
        }
        if ((NativeSupport.raw(a1, v230, Pl.class)) == 0) {
            // goto LABEL_388;
        }
        if (((int)(NativeSupport.raw(55454, v516))) != 0) {
            // label LABEL_201:
            if (Object.class == 0) {
                // goto LABEL_463;
            }
            v235 = new Object[3];
            v235[0] = v230;
            if (Long.class == 0) {
                // goto LABEL_463;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_463;
            }
            v241 = Long.valueOf();
            v235[1] = v241;
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            v242 = Long.valueOf();
            v235[2] = v242;
            if (NativeSupport.hasException()) {
                // goto LABEL_463;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_463;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_463;
            }
            v246 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                // goto LABEL_463;
            }
            if (v246 != 0) {
                // label LABEL_459:
                Throw(v246);
                // goto LABEL_463;
            }
            // label LABEL_243:
            if (NullPointerException.class == 0) {
                // goto LABEL_463;
            }
            // label LABEL_462:
            // goto LABEL_463;
        }
        v248 = Object.lookup();
        v250 = new Class[3];
        v250[0] = MethodHandles.Lookup.class;
        v250[1] = String.class;
        v250[2] = MethodType.class;
        v257 = MethodType.methodType();
        v248.findStatic();
        v262 = new Class[3];
        v265 = env;
        NativeSupport.raw(a1, v262, 0, Object.class);
        v262[1] = Long.TYPE;
        v262[2] = Long.TYPE;
        v273 = MethodType.methodType();
        v275 = new Object[3];
        v275[0] = v248;
        v275[1] = "\u00e9";
        v275[2] = v273;
        v516 = InternalUtil.invokeMethodHandle();
        v516 = InternalUtil.spreadOf();
        v281 = NewGlobalRef(v516);
        v516 = sub_46EF4360ED20(a1, 55454, v281);
        // goto LABEL_201;
        // label LABEL_463:
        if (0 != 0) {
            // label LABEL_464:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37f4b3b0  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private List X(Object[] arg0) {
            byte v7;
            long v16;
            long v20;
            long v25;
            long v30;
            long v35;
            long v38;
            long v42;
            long v47;
            long v48;
            long v52;
            long v56;
            long v62;
            long v67;
            long v75;
            long v77;
            long v81;
            long v83;
            long v88;
            long v89;
            long v93;
            long v96;
            long v99;
            long v101;
            long v107;
            long v112;
            long v125;
            long v127;
            long v133;
            long v135;
            long v139;
            long v144;
            long v145;
            long v149;
            long v153;
            long v156;
            long v158;
            long v164;
            long v169;
            long v182;
            long v184;
            long v190;
            long v192;
            long v196;
            long v201;
            long v202;
            long v206;
            long v210;
            long v213;
            long v215;
            long v221;
            long v226;
            long v239;
            long v241;
            long v247;
            long v249;
            long v253;
            long v258;
            long v259;
            long v263;
            long v267;
            long v270;
            long v272;
            long v278;
            long v283;
            long v296;
            long v298;
            long v304;
            long v306;
            long v310;
            long v315;
            long v316;
            long v320;
            long v324;
            long v327;
            long v329;
            long v335;
            long v340;
            long v353;
            long v355;
            long v361;
            long v363;
            long v367;
            long v372;
            long v373;
            long v377;
            long v381;
            long v384;
            long v386;
            long v392;
            long v397;
            long v410;
            long v412;
            long v418;
            long v420;
            long v424;
            long v429;
            long v430;
            long v434;
            int v438;
            int v443;
            long v455;
            long v457;
            long v464;
            long v468;
            long v481;
            long v483;
            long v489;
            long v491;
            long v495;
            long v500;
            long v501;
            long v505;
            int v506;
            long v519;
            long v521;
            long v528;
            long v533;
            long v546;
            long v548;
            long v554;
            long v556;
            long v558;
            long v561;
            long v563;
            long v564;
            long v567;
            long v571;
            long v573;
            long v579;
            long v580;
            long v585;
            long v587;
            long v590;
            long v592;
            long v598;
            byte v599;
            long v600;
            long v604;
            long v606;
            long v613;
            long v618;
            long v627;
            long v629;
            long v635;
            long v637;
            long v642;
            long v643;
            long v647;
            long v648;
            long v651;
            long v653;
            long v654;
            long v660;
            long v661;
            long v665;
            long v666;
            long v668;
            long v670;
            long v683;
            long v687;
            long v688;
            long v689;
            long v690;
            long v691;
            long v694;
            long v695;
            long v697;
            int v701;

        v690 = 0;
        if (arg0 == 0) {
            // goto LABEL_612;
        }
        if (arg0.length <= 0) {
            // goto LABEL_613;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_494:
            // goto LABEL_613;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (self.longValue == 0) {
            // goto LABEL_615;
        }
        if (arg0[0] == 0) {
            // goto LABEL_612;
        }
        v689 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (db.class == 0) {
            // goto LABEL_615;
        }
        if (db.a == 0) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v697 = db.a ^ v689;
        if (ArrayList.class == 0) {
            // goto LABEL_615;
        }
        v16 = new ArrayList();
        if (v16 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (xT.class == 0) {
            // goto LABEL_615;
        }
        v20 = new xT();
        if (v20 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v20 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v688 = v16.add(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (xV.class == 0) {
            // goto LABEL_615;
        }
        v25 = new xV();
        if (v25 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v25 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v688 = v16.add(v25);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (xz.class == 0) {
            // goto LABEL_615;
        }
        v30 = new xz();
        if (v30 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v30 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v688 = v16.add(v30);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (xL.class == 0) {
            // goto LABEL_615;
        }
        v35 = new xL();
        if (v35 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v35 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v690 = 0;
        if (((int)(NativeSupport.raw(55484, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            if (lookup == 0) {
                // goto LABEL_615;
            }
            v519 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v521 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            v521[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_615;
            }
            v521[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v521[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_615;
            }
            v528 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            if (self.findStatic == 0) {
                // goto LABEL_615;
            }
            v695 = v519.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (x5.class == 0) {
                // goto LABEL_615;
            }
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v533 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v533[0] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_615;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_615;
            }
            v533[1] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_615;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_615;
            }
            v533[2] = Long.TYPE;
            v533[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v546 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v548 = new Object[3];
            v548[0] = v519;
            v548[1] = "\u00a5";
            v548[2] = v546;
            if (InternalUtil.class == 0) {
                // goto LABEL_615;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            v554 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 55484, v554);
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v38 = new Object[4];
        v38[0] = v35;
        if (Boolean.class == 0) {
            // goto LABEL_615;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_615;
        }
        v42 = Boolean.valueOf();
        v38[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_615;
        }
        v47 = Long.valueOf();
        v38[2] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v48 = Long.valueOf();
        v38[3] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_615;
        }
        v52 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v688 = v16.add(v52);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (((int)(NativeSupport.raw(55486, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            if (lookup == 0) {
                // goto LABEL_615;
            }
            v695 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v56 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            v56[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_615;
            }
            v56[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v56[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_615;
            }
            v62 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            if (self.findStatic == 0) {
                // goto LABEL_615;
            }
            v695 = v695.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v67 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_615;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_615;
            }
            v67[0] = Long.TYPE;
            v67[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v75 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v77 = new Object[3];
            v77[0] = v695;
            v77[1] = "\u00e9";
            v77[2] = v75;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            v81 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 55486, v81);
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v83 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_615;
        }
        v88 = Long.valueOf();
        v83[0] = v88;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v89 = Long.valueOf();
        v83[1] = v89;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_615;
        }
        v93 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (x3.class == 0) {
            // goto LABEL_615;
        }
        v96 = new x3();
        if (v96 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v96 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v691 = 0;
        if (((int)(NativeSupport.raw(55496, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            if (lookup == 0) {
                // goto LABEL_615;
            }
            v99 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v101 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            v101[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_615;
            }
            v101[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v101[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_615;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            if (self.findStatic == 0) {
                // goto LABEL_615;
            }
            v695 = v99.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v112 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v112[0] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_615;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_615;
            }
            v112[1] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_615;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_615;
            }
            v112[2] = Long.TYPE;
            v112[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v127 = new Object[3];
            v127[0] = v99;
            v127[1] = "\u00a5";
            v127[2] = v125;
            if (InternalUtil.class == 0) {
                // goto LABEL_615;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            v133 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 55496, v133);
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v135 = new Object[4];
        v135[0] = v96;
        if (Boolean.class == 0) {
            // goto LABEL_615;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_615;
        }
        v139 = Boolean.valueOf();
        v135[1] = v139;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_615;
        }
        v144 = Long.valueOf();
        v135[2] = v144;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v145 = Long.valueOf();
        v135[3] = v145;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_615;
        }
        v149 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v689 = v16.add(v149);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (xa.class == 0) {
            // goto LABEL_615;
        }
        v153 = new xa();
        if (v153 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v153 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v691 = 0;
        if (((int)(NativeSupport.raw(55507, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            if (lookup == 0) {
                // goto LABEL_615;
            }
            v156 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v158 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            v158[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_615;
            }
            v158[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v158[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_615;
            }
            v164 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            if (self.findStatic == 0) {
                // goto LABEL_615;
            }
            v695 = v156.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v169 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v169[0] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_615;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_615;
            }
            v169[1] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_615;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_615;
            }
            v169[2] = Long.TYPE;
            v169[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v182 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v184 = new Object[3];
            v184[0] = v156;
            v184[1] = "\u00a5";
            v184[2] = v182;
            if (InternalUtil.class == 0) {
                // goto LABEL_615;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            v190 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 55507, v190);
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v192 = new Object[4];
        v192[0] = v153;
        if (Boolean.class == 0) {
            // goto LABEL_615;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_615;
        }
        v196 = Boolean.valueOf();
        v192[1] = v196;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_615;
        }
        v201 = Long.valueOf();
        v192[2] = v201;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v202 = Long.valueOf();
        v192[3] = v202;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_615;
        }
        v206 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v689 = v16.add(v206);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (xh.class == 0) {
            // goto LABEL_615;
        }
        v210 = new xh();
        if (v210 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v210 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v691 = 0;
        if (((int)(NativeSupport.raw(55518, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            if (lookup == 0) {
                // goto LABEL_615;
            }
            v213 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v215 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            v215[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_615;
            }
            v215[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v215[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_615;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            if (self.findStatic == 0) {
                // goto LABEL_615;
            }
            v695 = v213.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v226 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v226[0] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_615;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_615;
            }
            v226[1] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_615;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_615;
            }
            v226[2] = Long.TYPE;
            v226[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v239 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v241 = new Object[3];
            v241[0] = v213;
            v241[1] = "\u00a5";
            v241[2] = v239;
            if (InternalUtil.class == 0) {
                // goto LABEL_615;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            v247 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 55518, v247);
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v249 = new Object[4];
        v249[0] = v210;
        if (Boolean.class == 0) {
            // goto LABEL_615;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_615;
        }
        v253 = Boolean.valueOf();
        v249[1] = v253;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_615;
        }
        v258 = Long.valueOf();
        v249[2] = v258;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v259 = Long.valueOf();
        v249[3] = v259;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_615;
        }
        v263 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v689 = v16.add(v263);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (xb.class == 0) {
            // goto LABEL_615;
        }
        v267 = new xb();
        if (v267 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v267 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v691 = 0;
        if (((int)(NativeSupport.raw(55523, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            if (lookup == 0) {
                // goto LABEL_615;
            }
            v270 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v272 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            v272[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_615;
            }
            v272[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v272[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_615;
            }
            v278 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            if (self.findStatic == 0) {
                // goto LABEL_615;
            }
            v695 = v270.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v283 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v283[0] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_615;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_615;
            }
            v283[1] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_615;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_615;
            }
            v283[2] = Long.TYPE;
            v283[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v296 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v298 = new Object[3];
            v298[0] = v270;
            v298[1] = "\u00a5";
            v298[2] = v296;
            if (InternalUtil.class == 0) {
                // goto LABEL_615;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            v304 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 55523, v304);
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v306 = new Object[4];
        v306[0] = v267;
        if (Boolean.class == 0) {
            // goto LABEL_615;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_615;
        }
        v310 = Boolean.valueOf();
        v306[1] = v310;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_615;
        }
        v315 = Long.valueOf();
        v306[2] = v315;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v316 = Long.valueOf();
        v306[3] = v316;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_615;
        }
        v320 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v689 = v16.add(v320);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (x9.class == 0) {
            // goto LABEL_615;
        }
        v324 = new x9();
        if (v324 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v324 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v690 = 0;
        if (((int)(NativeSupport.raw(55534, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            if (lookup == 0) {
                // goto LABEL_615;
            }
            v327 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v329 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            v329[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_615;
            }
            v329[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v329[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_615;
            }
            v335 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            if (self.findStatic == 0) {
                // goto LABEL_615;
            }
            v694 = v327.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v340 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v340[0] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_615;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_615;
            }
            v340[1] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_615;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_615;
            }
            v340[2] = Long.TYPE;
            v340[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v353 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v355 = new Object[3];
            v355[0] = v327;
            v355[1] = "\u00a5";
            v355[2] = v353;
            if (InternalUtil.class == 0) {
                // goto LABEL_615;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            v361 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 55534, v361);
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v363 = new Object[4];
        v363[0] = v324;
        if (Boolean.class == 0) {
            // goto LABEL_615;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_615;
        }
        v367 = Boolean.valueOf();
        v363[1] = v367;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_615;
        }
        v372 = Long.valueOf();
        v363[2] = v372;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v373 = Long.valueOf();
        v363[3] = v373;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_615;
        }
        v377 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v688 = v16.add(v377);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (xe.class == 0) {
            // goto LABEL_615;
        }
        v381 = new xe();
        if (v381 == 0) {
            // goto LABEL_615;
        }
        if (self. >= init>) {
            // goto LABEL_615;
        }
        if (v381 == 0) {
            // goto LABEL_612;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v690 = 0;
        if (((int)(NativeSupport.raw(55542, v687))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            if (lookup == 0) {
                // goto LABEL_615;
            }
            v384 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v386 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            v386[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_615;
            }
            v386[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v386[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_615;
            }
            v392 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_615;
            }
            if (self.findStatic == 0) {
                // goto LABEL_615;
            }
            v694 = v384.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            // goto LABEL_615;
            if (Class.class == 0) {
                // goto LABEL_615;
            }
            v397 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v397[0] = Object.class;
            if (Boolean.class == 0) {
                // goto LABEL_615;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_615;
            }
            v397[1] = Boolean.TYPE;
            if (Long.class == 0) {
                // goto LABEL_615;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_615;
            }
            v397[2] = Long.TYPE;
            v397[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_615;
            }
            v410 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (Object.class == 0) {
                // goto LABEL_615;
            }
            v412 = new Object[3];
            v412[0] = v384;
            v412[1] = "\u00a5";
            v412[2] = v410;
            if (InternalUtil.class == 0) {
                // goto LABEL_615;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_615;
            }
            v687 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_615;
            }
            v418 = NewGlobalRef(v687);
            v687 = sub_46EF4360ED20(a1, 55542, v418);
        }
        if (Object.class == 0) {
            // goto LABEL_615;
        }
        v420 = new Object[4];
        v420[0] = v381;
        if (Boolean.class == 0) {
            // goto LABEL_615;
        }
        if (Boolean.valueOf == 0) {
            // goto LABEL_615;
        }
        v424 = Boolean.valueOf();
        v420[1] = v424;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (Long.class == 0) {
            // goto LABEL_615;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_615;
        }
        v429 = Long.valueOf();
        v420[2] = v429;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v430 = Long.valueOf();
        v420[3] = v430;
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_615;
        }
        v434 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (List.class == 0) {
            // goto LABEL_615;
        }
        if (self.add == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v688 = v16.add(v434);
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (self.iterator == 0) {
            // goto LABEL_615;
        }
        if (v16 == 0) {
            // goto LABEL_612;
        }
        v688 = v16.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (Iterator.class == 0) {
            // goto LABEL_615;
        }
        v438 = -(v697 != 0x3902E9E23747372C);
        if (v697 > 0x3902E9E23747372C) {
        }
        while (2) {
            if (self.hasNext == 0) {
                break;
            }
            if (v688 == 0) {
                // label LABEL_612:
                // label LABEL_613:
                break;
            }
            v688 = (int)(v688.hasNext());
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v688) != 0) {
                if (self.next == 0) {
                    break;
                }
                if (v688 != 0) {
                    v688 = v688.next();
                    // goto LABEL_428;
                    break;
                }
                if (NullPointerException.class == 0) {
                    break;
                }
                if (0 != 0) {
                    // goto LABEL_616;
                }
                return null;
            }
            while (1) {
                v689 = __PAIR64__((int)(v697 >>> 32), 1);
                if (v697 <= 0x3902E9E23747372C) {
                    if (0 != 0) {
                        PopLocalFrame(v16, self);
                    }
                    return null;
                }
                if ((0 + 1) >= 0x100) {
                } else {
                    ++v443;
                }
                // label LABEL_428:
                if (x5.class == 0) {
                    // goto LABEL_615;
                }
                if ((v16 instanceof x5) == 0) {
                    // label LABEL_560:
                    // goto LABEL_494;
                }
                if (v93 != 0) {
                    break;
                }
                // label LABEL_435:
                if (ou.class == 0) {
                    // goto LABEL_615;
                }
                if ((v16 instanceof ou) == 0) {
                    // goto LABEL_560;
                }
                v689 = 0;
                v701 = 0 + 1;
                if (((int)(NativeSupport.raw(55549, v687))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_615;
                    }
                    if (lookup == 0) {
                        // goto LABEL_615;
                    }
                    v455 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_615;
                    }
                    // goto LABEL_615;
                    if (Class.class == 0) {
                        // goto LABEL_615;
                    }
                    v457 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_615;
                    }
                    v457[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_615;
                    }
                    v457[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_615;
                    }
                    v457[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_615;
                    }
                    v464 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_615;
                    }
                    // goto LABEL_615;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_615;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_615;
                    }
                    v455.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_615;
                    }
                    // goto LABEL_615;
                    if (Class.class == 0) {
                        // goto LABEL_615;
                    }
                    v468 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_615;
                    }
                    v468[0] = Object.class;
                    if (Integer.class == 0) {
                        // goto LABEL_615;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_615;
                    }
                    v468[1] = Integer.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_615;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_615;
                    }
                    v468[2] = Long.TYPE;
                    v468[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_615;
                    }
                    v481 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_615;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_615;
                    }
                    v483 = new Object[3];
                    v483[0] = v455;
                    v483[1] = "\u00a5";
                    v483[2] = v481;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_615;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_615;
                    }
                    v687 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_615;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_615;
                    }
                    v687 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_615;
                    }
                    v489 = NewGlobalRef(v687);
                    v687 = sub_46EF4360ED20(a1, 55549, v489);
                }
                if (Object.class == 0) {
                    // goto LABEL_615;
                }
                v491 = new Object[4];
                v491[0] = v16;
                if (Integer.class == 0) {
                    // goto LABEL_615;
                }
                if (Integer.valueOf == 0) {
                    // goto LABEL_615;
                }
                v495 = Integer.valueOf();
                v491[1] = v495;
                if (NativeSupport.hasException()) {
                    // goto LABEL_615;
                }
                if (Long.class == 0) {
                    // goto LABEL_615;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_615;
                }
                v500 = Long.valueOf();
                v491[2] = v500;
                if (NativeSupport.hasException()) {
                    // goto LABEL_615;
                }
                v501 = Long.valueOf();
                v491[3] = v501;
                if (NativeSupport.hasException()) {
                    // goto LABEL_615;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_615;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_615;
                }
                v505 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_615;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_615;
                }
                if (v93 != 0) {
                    // goto LABEL_486;
                }
            }
            if (ou.class == 0) {
                v556 = NativeSupport.exceptionOccurred();
                v558 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v556, Pl.class)) == 0) {
                        v599 = v556 instanceof Pl;
                        // goto LABEL_638;
                    }
                    if (((int)(NativeSupport.raw(55545, v687))) != 0) {
                        // label LABEL_619:
                        v653 = env;
                        if (Object.class != 0) {
                            v654 = NativeSupport.raw(a1, 3, Object.class, 0, v491);
                            v654[0] = v556;
                            v660 = Long.valueOf();
                            v654[1] = v660;
                            v661 = Long.valueOf();
                            v654[2] = v661;
                            v665 = InternalUtil.invokeSpread();
                            if (v665 != 0) {
                                Throw();
                            } else {
                                v670 = env;
                                if (NullPointerException.class == 0) {
                                    v600 = NativeSupport.raw(a1);
                                    // label LABEL_644:
                                    v668 = env;
                                    if ((NativeSupport.raw(a1, v600, Pl.class)) != 0) {
                                        // goto LABEL_646;
                                    }
                                    // goto LABEL_648;
                                    // label LABEL_647:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_648;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                            // label LABEL_642:
                            v600 = NativeSupport.exceptionOccurred();
                            // goto LABEL_644;
                            v666 = NativeSupport.exceptionOccurred();
                        } else {
                            v666 = NativeSupport.raw(a1);
                        }
                        v668 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_647;
                        }
                        v599 = NativeSupport.raw(a1, v666, Pl.class);
                        // label LABEL_638:
                        if (v599 != 0) {
                            // label LABEL_646:
                            // goto LABEL_572;
                        }
                        // label LABEL_648:
                        v648 = env;
                        // goto LABEL_649;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_642;
                    }
                    if (lookup == 0) {
                        // goto LABEL_642;
                    }
                    v561 = Object.lookup();
                    // goto LABEL_642;
                    v563 = env;
                    if (Class.class == 0) {
                        // goto LABEL_565;
                    }
                    v564 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v563 = env;
                    // label LABEL_565:
                    v600 = NativeSupport.raw(a1);
                    // goto LABEL_644;
                    NativeSupport.raw(a1, v564, 2, v567);
                    if (methodType == 0) {
                        // goto LABEL_642;
                    }
                    v571 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_642;
                    }
                    // goto LABEL_642;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_642;
                    }
                    v573 = env;
                    if (self.findStatic == 0) {
                        v600 = NativeSupport.raw(a1);
                        // goto LABEL_644;
                    }
                    v683 = NativeSupport.raw(a1, "a");
                    v561.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_642;
                    }
                    v579 = env;
                    v580 = NativeSupport.raw(a1, 3, Class.class, 0, v683, v571, MethodHandles.Lookup.class);
                    v579 = env;
                    NativeSupport.raw(a1, v580, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_558;
                    }
                    v585 = env;
                    if (Long.TYPE == 0) {
                        v598 = NativeSupport.raw(a1);
                        // goto LABEL_570;
                    }
                    v587 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v580[1] = v587;
                    v580[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_558;
                    }
                    v590 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_558;
                    }
                    v579 = env;
                    v592 = NativeSupport.raw(a1, 3, Object.class, 0, v580);
                    v592[0] = v561;
                    v592[1] = "\u00e9";
                    v592[2] = v590;
                    // label LABEL_558:
                    v598 = NativeSupport.exceptionOccurred();
                    // label LABEL_570:
                    if ((v598 instanceof Pl) != 0) {
                        // label LABEL_572:
                        if (((int)(NativeSupport.raw(55547, v687))) == 0) {
                            if (Object.class == 0) {
                                break;
                            }
                            if (lookup == 0) {
                                break;
                            }
                            v604 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v606 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                break;
                            }
                            v606[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                break;
                            }
                            v606[1] = String.class;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v606[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                break;
                            }
                            v613 = MethodType.methodType();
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
                            v604.findStatic();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            break;
                            if (Class.class == 0) {
                                break;
                            }
                            v618 = new Class[3];
                            if (Object.class == 0) {
                                break;
                            }
                            v618[0] = Object.class;
                            if (Long.class == 0) {
                                break;
                            }
                            if (Long.TYPE == 0) {
                                break;
                            }
                            v618[1] = Long.TYPE;
                            v618[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                break;
                            }
                            v627 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (Object.class == 0) {
                                break;
                            }
                            v629 = new Object[3];
                            v629[0] = v604;
                            v629[1] = "\u00e9";
                            v629[2] = v627;
                            if (InternalUtil.class == 0) {
                                break;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                break;
                            }
                            v687 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                break;
                            }
                            v687 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v635 = NewGlobalRef(v687);
                            v687 = sub_46EF4360ED20(a1, 55547, v635);
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v637 = new Object[3];
                        v637[0] = v598;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.valueOf == 0) {
                            break;
                        }
                        v642 = Long.valueOf();
                        v637[1] = v642;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v643 = Long.valueOf();
                        v637[2] = v643;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            break;
                        }
                        v647 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v647 == 0) {
                            // goto LABEL_612;
                        }
                        v648 = env;
                        // goto LABEL_649;
                    }
                    v648 = env;
                    // label LABEL_649:
                    NativeSupport.raw(a1);
                    if (0 != 0) {
                        // goto LABEL_616;
                    }
                    return null;
                    v651 = NewGlobalRef(v687);
                    v687 = sub_46EF4360ED20(a1, 55545, v651);
                    // goto LABEL_619;
                    v598 = NativeSupport.raw(a1);
                    // goto LABEL_570;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_648;
            }
            if ((v647 != 0) && ((v647 instanceof ou) != 0)) {
                // goto LABEL_435;
            }
            // label LABEL_486:
            v506 = 0 + 1;
            if ((0 + 1) >= 0x100) {
        }
            continue;
            break;
        }
        // label LABEL_615:
        if (0 != 0) {
            // label LABEL_616:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37f53490  (([Ljava/lang/Object;)La/C0E;)
    // lift confidence: low
    private C0E R(Object[] arg0) {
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
        if ((arg0[0] instanceof x5) == 0) {
            // goto LABEL_41;
        }
        if (((int)(NativeSupport.raw(55467, v115))) == 0) {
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
            v70[1] = "\u00a5";
            v70[2] = v68;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(a1, 55467, v76);
        }
        v19 = new Object[3];
        v19[0] = arg0[0];
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(55469, v115))) == 0) {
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
            v104[1] = "\u00e9";
            v104[2] = v102;
            v115 = InternalUtil.invokeMethodHandle();
            v115 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(a1, 55469, v108);
        }
        v32 = new Object[3];
        v32[0] = v29;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37f54800  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void E(Object[] arg0) {
            byte v10;
            long v19;
            long v25;
            long v26;
            long v30;
            long v36;
            long v38;
            long v41;
            long v46;
            long v52;
            long v55;
            long v63;
            long v65;
            long v71;
            long v76;
            long v82;
            long v83;
            long v88;
            long v90;
            long v96;
            long v104;
            long v112;
            long v115;
            long v117;
            long v123;
            long v130;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // goto LABEL_5;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[2] == 0) {
            // goto LABEL_33;
        }
        arg0[2].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_30;
        }
        if ((arg0[0] instanceof x5) == 0) {
            // goto LABEL_76;
        }
        if (((int)(NativeSupport.raw(55471, v130))) == 0) {
            v36 = Object.lookup();
            return;
            v38 = new Class[3];
            v41 = env;
            NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
            v38[1] = String.class;
            v38[2] = MethodType.class;
            v46 = MethodType.methodType();
            v36.findStatic();
            return;
            v52 = new Class[3];
            v55 = env;
            NativeSupport.raw(a1, v52, 0, Object.class);
            v52[1] = Long.TYPE;
            v52[2] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v36;
            v65[1] = "\u00a5";
            v65[2] = v63;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 55471, v71);
        }
        v19 = new Object[3];
        v19[0] = arg0[0];
        v25 = Long.valueOf();
        v19[1] = v25;
        v26 = Long.valueOf();
        v19[2] = v26;
        v30 = InternalUtil.invokeSpread();
        if (arg0.length <= 1) {
            // label LABEL_30:
            // goto LABEL_33;
        }
        if ((arg0[1] instanceof C0E) == 0) {
            // label LABEL_76:
            // label LABEL_33:
            return;
        }
        if (((int)(NativeSupport.raw(55472, v130))) == 0) {
            v88 = Object.lookup();
            return;
            v90 = new Class[3];
            v90[0] = MethodHandles.Lookup.class;
            v90[1] = String.class;
            v90[2] = MethodType.class;
            v96 = MethodType.methodType();
            return;
            v88.findStatic();
            v104 = new Class[4];
            v104[0] = Object.class;
            v104[1] = Object.class;
            v112 = GetStaticObjectField(Long.class);
            v104[2] = v112;
            v104[3] = Long.TYPE;
            v115 = MethodType.methodType();
            v117 = new Object[3];
            v117[0] = v88;
            v117[1] = "\u00e9";
            v117[2] = v115;
            v130 = InternalUtil.invokeMethodHandle();
            v130 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v130);
            v130 = sub_46EF4360ED20(a1, 55472, v123);
        }
        v76 = new Object[4];
        v76[0] = v30;
        v76[1] = arg0[1];
        v82 = Long.valueOf();
        v76[2] = v82;
        v83 = Long.valueOf();
        v76[3] = v83;
        InternalUtil.invokeSpread();
    }

    private aY q(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef37f55ce0  (()Ljava/util/Map;)
    // lift confidence: high
    public Map A() {
            return self.K;
    }

    public static void g(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String s() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37f55de0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37f55df0  ((JJ)I)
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
        if (db.class == 0) {
            // goto LABEL_138;
        }
        if (db.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (db.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= db.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (db.c[0] != 0) {
            // goto LABEL_7;
        }
        if (db.class == 0) {
            // goto LABEL_138;
        }
        if (db.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (db.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= db.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((db.b[0] != 0) && ((db.b[0] instanceof String) != 0)) {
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
                        v26 = db.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (db.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = db.b[0].toCharArray();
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
                        if (db.class == 0) {
                            break;
                        }
                        if (db.c == 0) {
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
                        if (db.c == 0) {
                            // goto LABEL_135;
                        }
                        db.c[(int)v6] = v50;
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

    // native EA: 0x46ef37f56cb0  (()V)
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
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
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
            Object[] v380 = new Object[3];
            Object[] v383 = new Object[4];
            Object[] v386 = new Object[3];
            Object[] v388 = new Object[3];
            Object[] v390 = new Object[4];
            Object[] v392 = new Object[4];
            Object[] v394 = new Object[4];
            Object[] v396 = new Object[5];
            Object[] v398 = new Object[5];
            Object[] v400 = new Object[8];
            Object[] v403 = new Object[8];
            Object[] v406 = new Object[8];
            Object[] v409 = new Object[8];
            Object[] v412 = new Object[8];
            Object[] v415 = new Object[8];
            Object[] v418 = new Object[8];
            Object[] v421 = new Object[8];
            Object[] v424 = new Object[8];
            Object[] v437 = new Object[8];
            Object[] v440 = new Object[8];
            Object[] v443 = new Object[8];
            Object[] v456 = new Object[8];
            Object[] v459 = new Object[4];
            Object[] v460 = new Object[4];
            Object[] v461 = new Object[8];
            Object[] v463 = new Object[8];
            Object[] v465 = new Object[6];
            Object[] v466 = new Object[6];
            Object[] v467 = new Object[6];
            Object[] v468 = new Object[6];
            Object[] v469 = new Object[6];
            Object[] v470 = new Object[6];
            Object[] v471 = new Object[11];

        if (((int)(NativeSupport.raw(55478, v304))) != 0) {
            if (db.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0xA0057006D0019);
            v304 = v39.intern();
            v41 = NewGlobalRef(v304);
            v304 = sub_46EF4360ED20(env, 55478, v41);
            if (db.b != 0) {
                // label LABEL_7:
                db.b[0] = v304;
                db.b[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(55480, v303))) != 0) {
                    if (db.c != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v43 = NativeSupport.newString(stack);
                    v303 = v43.intern();
                    v45 = NewGlobalRef(v303);
                    v303 = sub_46EF4360ED20(env, 55480, v45);
                    if (db.c != 0) {
                        // label LABEL_17:
                        db.c[1] = v303;
                        if (((int)(NativeSupport.raw(55481, v302))) != 0) {
                        } else {
                            __rdtsc();
                            v46 = NativeSupport.newString(&0x4D003B00680016);
                            v302 = v46.intern();
                            v48 = NewGlobalRef(v302);
                            v302 = sub_46EF4360ED20(env, 55481, v48);
                        }
                        db.b[2] = v302;
                        if (((int)(NativeSupport.raw(55483, v301))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v49 = NativeSupport.newString(stack);
                            v301 = v49.intern();
                            v51 = NewGlobalRef(v301);
                            v301 = sub_46EF4360ED20(env, 55483, v51);
                        }
                        db.b[3] = v301;
                        if (((int)(NativeSupport.raw(55485, v300))) != 0) {
                        } else {
                            __rdtsc();
                            v52 = NativeSupport.newString(&0x6200640074003D);
                            v300 = v52.intern();
                            v54 = NewGlobalRef(v300);
                            v300 = sub_46EF4360ED20(env, 55485, v54);
                        }
                        db.b[4] = v300;
                        if (((int)(NativeSupport.raw(55487, v299))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x72000A0061007D);
                            v299 = v55.intern();
                            v57 = NewGlobalRef(v299);
                            v299 = sub_46EF4360ED20(env, 55487, v57);
                        }
                        db.b[5] = v299;
                        if (((int)(NativeSupport.raw(55488, v298))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x5E0002005E0055);
                            v298 = v58.intern();
                            v60 = NewGlobalRef(v298);
                            v298 = sub_46EF4360ED20(env, 55488, v60);
                        }
                        db.b[6] = v298;
                        if (((int)(NativeSupport.raw(55489, v297))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0x6E005B00630053);
                            v297 = v61.intern();
                            v63 = NewGlobalRef(v297);
                            v297 = sub_46EF4360ED20(env, 55489, v63);
                        }
                        db.b[7] = v297;
                        db.b[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(55490, v296))) != 0) {
                            if (db.c != 0) {
                                // goto LABEL_45;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v64 = NativeSupport.newString(stack);
                            v296 = v64.intern();
                            v66 = NewGlobalRef(v296);
                            v296 = sub_46EF4360ED20(env, 55490, v66);
                            if (db.c != 0) {
                                // label LABEL_45:
                                db.c[8] = v296;
                                if (((int)(NativeSupport.raw(55491, v295))) != 0) {
                                } else {
                                    __rdtsc();
                                    v67 = NativeSupport.newString(&0x42006700210017);
                                    v295 = v67.intern();
                                    v69 = NewGlobalRef(v295);
                                    v295 = sub_46EF4360ED20(env, 55491, v69);
                                }
                                db.b[9] = v295;
                                if (((int)(NativeSupport.raw(55492, v294))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v70 = NativeSupport.newString(stack);
                                    v294 = v70.intern();
                                    v72 = NewGlobalRef(v294);
                                    v294 = sub_46EF4360ED20(env, 55492, v72);
                                }
                                db.b[10] = v294;
                                db.b[11] = Float.TYPE;
                                if (((int)(NativeSupport.raw(55493, v293))) != 0) {
                                    if (db.c != 0) {
                                        // label LABEL_61:
                                        db.c[11] = v293;
                                        if (((int)(NativeSupport.raw(55494, v292))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x6D0064003A001C);
                                            v292 = v76.intern();
                                            v78 = NewGlobalRef(v292);
                                            v292 = sub_46EF4360ED20(env, 55494, v78);
                                        }
                                        db.b[12] = v292;
                                        if (((int)(NativeSupport.raw(55495, v291))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x4F00450072007A);
                                            v291 = v80.intern();
                                            v82 = NewGlobalRef(v291);
                                            v291 = sub_46EF4360ED20(env, 55495, v82);
                                        }
                                        db.b[13] = v291;
                                        if (((int)(NativeSupport.raw(55497, v290))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x19004B0015002E);
                                            v290 = v84.intern();
                                            v86 = NewGlobalRef(v290);
                                            v290 = sub_46EF4360ED20(env, 55497, v86);
                                        }
                                        db.b[14] = v290;
                                        if (((int)(NativeSupport.raw(55498, v289))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v88 = NativeSupport.newString(&0x420015002F0049);
                                            v289 = v88.intern();
                                            v90 = NewGlobalRef(v289);
                                            v289 = sub_46EF4360ED20(env, 55498, v90);
                                        }
                                        db.b[15] = v289;
                                        if (((int)(NativeSupport.raw(55499, v288))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v92 = NativeSupport.newString(&0x1900490062007A);
                                            v288 = v92.intern();
                                            v94 = NewGlobalRef(v288);
                                            v288 = sub_46EF4360ED20(env, 55499, v94);
                                        }
                                        db.b[16] = v288;
                                        if (((int)(NativeSupport.raw(55500, v287))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v96 = NativeSupport.newString(&0x65001500280012);
                                            v287 = v96.intern();
                                            v98 = NewGlobalRef(v287);
                                            v287 = sub_46EF4360ED20(env, 55500, v98);
                                        }
                                        db.b[17] = v287;
                                        if (((int)(NativeSupport.raw(55501, v286))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v100 = NativeSupport.newString(&0x360005005D0000);
                                            v286 = v100.intern();
                                            v102 = NewGlobalRef(v286);
                                            v286 = sub_46EF4360ED20(env, 55501, v102);
                                        }
                                        db.b[18] = v286;
                                        if (((int)(NativeSupport.raw(55502, v285))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v104 = NativeSupport.newString(&0x15001800460071);
                                            v285 = v104.intern();
                                            v106 = NewGlobalRef(v285);
                                            v285 = sub_46EF4360ED20(env, 55502, v106);
                                        }
                                        db.b[19] = v285;
                                        if (((int)(NativeSupport.raw(55503, v284))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v108 = NativeSupport.newString(stack);
                                            v284 = v108.intern();
                                            v110 = NewGlobalRef(v284);
                                            v284 = sub_46EF4360ED20(env, 55503, v110);
                                        }
                                        db.b[20] = v284;
                                        if (((int)(NativeSupport.raw(55504, v283))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v112 = NativeSupport.newString(&0x1F00120076004A);
                                            v283 = v112.intern();
                                            v114 = NewGlobalRef(v283);
                                            v283 = sub_46EF4360ED20(env, 55504, v114);
                                        }
                                        db.b[21] = v283;
                                        if (((int)(NativeSupport.raw(55505, v282))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v116 = NativeSupport.newString(&0x5F001200470006);
                                            v282 = v116.intern();
                                            v118 = NewGlobalRef(v282);
                                            v282 = sub_46EF4360ED20(env, 55505, v118);
                                        }
                                        db.b[22] = v282;
                                        if (((int)(NativeSupport.raw(55506, v281))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v120 = NativeSupport.newString(stack);
                                            v281 = v120.intern();
                                            v122 = NewGlobalRef(v281);
                                            v281 = sub_46EF4360ED20(env, 55506, v122);
                                        }
                                        db.b[23] = v281;
                                        if (((int)(NativeSupport.raw(55508, v280))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v124 = NativeSupport.newString(&0x2F000C00670029);
                                            v280 = v124.intern();
                                            v126 = NewGlobalRef(v280);
                                            v280 = sub_46EF4360ED20(env, 55508, v126);
                                        }
                                        db.b[24] = v280;
                                        db.b[25] = Void.TYPE;
                                        if (((int)(NativeSupport.raw(55509, v279))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v279 = v135.intern();
                                            v137 = NewGlobalRef(v279);
                                            v279 = sub_46EF4360ED20(env, 55509, v137);
                                        }
                                        if (db.c != 0) {
                                            db.c[25] = v279;
                                            if (((int)(NativeSupport.raw(55510, v278))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(&0x56004C001D004D);
                                                v278 = v139.intern();
                                                v141 = NewGlobalRef(v278);
                                                v278 = sub_46EF4360ED20(env, 55510, v141);
                                            }
                                            db.b[26] = v278;
                                            if (((int)(NativeSupport.raw(55511, v277))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v143 = NativeSupport.newString(stack);
                                                v277 = v143.intern();
                                                v145 = NewGlobalRef(v277);
                                                v277 = sub_46EF4360ED20(env, 55511, v145);
                                            }
                                            db.b[27] = v277;
                                            if (((int)(NativeSupport.raw(55512, v276))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v276 = v147.intern();
                                                v149 = NewGlobalRef(v276);
                                                v276 = sub_46EF4360ED20(env, 55512, v149);
                                            }
                                            db.b[28] = v276;
                                            if (((int)(NativeSupport.raw(55513, v275))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v275 = v151.intern();
                                                v153 = NewGlobalRef(v275);
                                                v275 = sub_46EF4360ED20(env, 55513, v153);
                                            }
                                            db.b[29] = v275;
                                            if (((int)(NativeSupport.raw(55514, v274))) != 0) {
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
                                                v155 = NativeSupport.newString(stack);
                                                v274 = v155.intern();
                                                v157 = NewGlobalRef(v274);
                                                v274 = sub_46EF4360ED20(env, 55514, v157);
                                            }
                                            db.b[30] = v274;
                                            if (((int)(NativeSupport.raw(55515, v273))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v159 = NativeSupport.newString(stack);
                                                v273 = v159.intern();
                                                v161 = NewGlobalRef(v273);
                                                v273 = sub_46EF4360ED20(env, 55515, v161);
                                            }
                                            db.b[31] = v273;
                                            if (((int)(NativeSupport.raw(55516, v272))) != 0) {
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
                                                v163 = NativeSupport.newString(stack);
                                                v272 = v163.intern();
                                                v165 = NewGlobalRef(v272);
                                                v272 = sub_46EF4360ED20(env, 55516, v165);
                                            }
                                            db.b[32] = v272;
                                            if (((int)(NativeSupport.raw(55517, v271))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v271 = v167.intern();
                                                v169 = NewGlobalRef(v271);
                                                v271 = sub_46EF4360ED20(env, 55517, v169);
                                            }
                                            db.b[33] = v271;
                                            if (((int)(NativeSupport.raw(55519, v270))) != 0) {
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
                                                v270 = v171.intern();
                                                v173 = NewGlobalRef(v270);
                                                v270 = sub_46EF4360ED20(env, 55519, v173);
                                            }
                                            db.b[34] = v270;
                                            if (((int)(NativeSupport.raw(55520, v269))) != 0) {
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
                                                v175 = NativeSupport.newString(&0x18007C00750026);
                                                v269 = v175.intern();
                                                v177 = NewGlobalRef(v269);
                                                v269 = sub_46EF4360ED20(env, 55520, v177);
                                            }
                                            db.b[35] = v269;
                                            if (((int)(NativeSupport.raw(55521, v268))) != 0) {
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
                                                v179 = NativeSupport.newString(stack);
                                                v268 = v179.intern();
                                                v181 = NewGlobalRef(v268);
                                                v268 = sub_46EF4360ED20(env, 55521, v181);
                                            }
                                            db.b[36] = v268;
                                            if (((int)(NativeSupport.raw(55522, v267))) != 0) {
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
                                                v183 = NativeSupport.newString(stack);
                                                v267 = v183.intern();
                                                v185 = NewGlobalRef(v267);
                                                v267 = sub_46EF4360ED20(env, 55522, v185);
                                            }
                                            db.b[37] = v267;
                                            if (((int)(NativeSupport.raw(55524, v266))) != 0) {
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
                                                v187 = NativeSupport.newString(stack);
                                                v266 = v187.intern();
                                                v189 = NewGlobalRef(v266);
                                                v266 = sub_46EF4360ED20(env, 55524, v189);
                                            }
                                            db.b[38] = v266;
                                            if (((int)(NativeSupport.raw(55525, v265))) != 0) {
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
                                                v191 = NativeSupport.newString(&0x50006A00080063);
                                                v265 = v191.intern();
                                                v193 = NewGlobalRef(v265);
                                                v265 = sub_46EF4360ED20(env, 55525, v193);
                                            }
                                            db.b[39] = v265;
                                            if (((int)(NativeSupport.raw(55526, v264))) != 0) {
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
                                                v195 = NativeSupport.newString(stack);
                                                v264 = v195.intern();
                                                v197 = NewGlobalRef(v264);
                                                v264 = sub_46EF4360ED20(env, 55526, v197);
                                            }
                                            db.b[40] = v264;
                                            if (((int)(NativeSupport.raw(55527, v263))) != 0) {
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
                                                v199 = NativeSupport.newString(stack);
                                                v263 = v199.intern();
                                                v201 = NewGlobalRef(v263);
                                                v263 = sub_46EF4360ED20(env, 55527, v201);
                                            }
                                            db.b[41] = v263;
                                            if (((int)(NativeSupport.raw(55528, v262))) != 0) {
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
                                                v203 = NativeSupport.newString(stack);
                                                v262 = v203.intern();
                                                v205 = NewGlobalRef(v262);
                                                v262 = sub_46EF4360ED20(env, 55528, v205);
                                            }
                                            db.b[42] = v262;
                                            if (((int)(NativeSupport.raw(55529, v261))) != 0) {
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
                                                v207 = NativeSupport.newString(stack);
                                                v261 = v207.intern();
                                                v209 = NewGlobalRef(v261);
                                                v261 = sub_46EF4360ED20(env, 55529, v209);
                                            }
                                            db.b[43] = v261;
                                            if (((int)(NativeSupport.raw(55531, v260))) != 0) {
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
                                                v211 = NativeSupport.newString(stack);
                                                v260 = v211.intern();
                                                v213 = NewGlobalRef(v260);
                                                v260 = sub_46EF4360ED20(env, 55531, v213);
                                            }
                                            db.b[44] = v260;
                                            if (((int)(NativeSupport.raw(55533, v259))) != 0) {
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
                                                v215 = NativeSupport.newString(stack);
                                                v259 = v215.intern();
                                                v217 = NewGlobalRef(v259);
                                                v259 = sub_46EF4360ED20(env, 55533, v217);
                                            }
                                            db.b[45] = v259;
                                            if (((int)(NativeSupport.raw(55535, v258))) != 0) {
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
                                                v219 = NativeSupport.newString(stack);
                                                v258 = v219.intern();
                                                v221 = NewGlobalRef(v258);
                                                v258 = sub_46EF4360ED20(env, 55535, v221);
                                            }
                                            db.b[46] = v258;
                                            if (((int)(NativeSupport.raw(55536, v257))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v223 = NativeSupport.newString(stack);
                                                v257 = v223.intern();
                                                v225 = NewGlobalRef(v257);
                                                v257 = sub_46EF4360ED20(env, 55536, v225);
                                            }
                                            db.b[47] = v257;
                                            if (((int)(NativeSupport.raw(55537, v256))) != 0) {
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
                                                v227 = NativeSupport.newString(stack);
                                                v256 = v227.intern();
                                                v229 = NewGlobalRef(v256);
                                                v256 = sub_46EF4360ED20(env, 55537, v229);
                                            }
                                            db.b[48] = v256;
                                            if (((int)(NativeSupport.raw(55538, v255))) != 0) {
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
                                                v231 = NativeSupport.newString(stack);
                                                v255 = v231.intern();
                                                v233 = NewGlobalRef(v255);
                                                v255 = sub_46EF4360ED20(env, 55538, v233);
                                            }
                                            db.b[49] = v255;
                                            if (((int)(NativeSupport.raw(55539, v254))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v235 = NativeSupport.newString(stack);
                                                v254 = v235.intern();
                                                v237 = NewGlobalRef(v254);
                                                v254 = sub_46EF4360ED20(env, 55539, v237);
                                            }
                                            db.b[50] = v254;
                                            if (((int)(NativeSupport.raw(55540, v253))) != 0) {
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
                                                v239 = NativeSupport.newString(stack);
                                                v253 = v239.intern();
                                                v241 = NewGlobalRef(v253);
                                                v253 = sub_46EF4360ED20(env, 55540, v241);
                                            }
                                            db.b[51] = v253;
                                            if (((int)(NativeSupport.raw(55541, v252))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v243 = NativeSupport.newString(stack);
                                                v252 = v243.intern();
                                                v245 = NewGlobalRef(v252);
                                                v252 = sub_46EF4360ED20(env, 55541, v245);
                                            }
                                            db.b[52] = v252;
                                            if (((int)(NativeSupport.raw(55543, v251))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v247 = NativeSupport.newString(stack);
                                                v251 = v247.intern();
                                                v249 = NewGlobalRef(v251);
                                                v251 = sub_46EF4360ED20(env, 55543, v249);
                                            }
                                            db.b[53] = v251;
                                            return;
                                        }
                                        // label LABEL_226:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v73 = NativeSupport.newString(stack);
                                    v293 = v73.intern();
                                    v75 = NewGlobalRef(v293);
                                    v293 = sub_46EF4360ED20(env, 55493, v75);
                                    if (db.c != 0) {
                                        // goto LABEL_61;
                                    }
                                }
                                // goto LABEL_226;
                            }
                        }
                        // goto LABEL_226;
                    }
                }
                // goto LABEL_226;
            }
        }
        // goto LABEL_226;
    }

    // native EA: 0x46ef37f5c840  ((JJ)Ljava/lang/Class;)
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

        v53 = db.a(arg0);
        v54 = v53;
        if (db.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= db.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((db.b[0] == 0) || (v15 = db.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((db.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (db.class == 0) {
            // goto LABEL_41;
        }
        if (db.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (db.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, db.class, db.c);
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
        if (db.class == 0) {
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
        if (db.class == 0) {
            // goto LABEL_41;
        }
        if (db.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, db.class, db.b);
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

    // native EA: 0x46ef37f5d020  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37f5d4a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (db.class == 0) {
            // goto LABEL_4;
        }
        if (db.a == 0) {
            // goto LABEL_4;
        }
        v30 = db.a(arg0);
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
                if (db.class == 0) {
                    // goto LABEL_4;
                }
                if (db.b == 0) {
                    // goto LABEL_4;
                }
                v30 = db.b(v30);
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

    // native EA: 0x46ef37f5d880  ((JJ)Ljava/lang/reflect/Field;)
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

        if (db.class == 0) {
            // goto LABEL_4;
        }
        if (db.a == 0) {
            // goto LABEL_4;
        }
        v150 = db.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (db.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (db.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= db.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (db.b[0] != 0) {
            v16 = db.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (db.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (db.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < db.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (db.c[0] != 0) {
                        v150 = db.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (db.c[0] != 0) {
                            v150 = db.c[0].substring(v151);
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
                            if (db.class == 0) {
                                // goto LABEL_4;
                            }
                            if (db.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = db.b(v150);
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
                            if (db.c[0] != 0) {
                                v150 = db.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (db.c[0] != 0) {
                                    v150 = db.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (db.c[0] != 0) {
                                        v150 = db.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = db.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (db.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = db.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (db.b == 0) {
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
                                                if (db.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                db.b[(int)v151] = v124;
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
                                                        if (db.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (db.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = db.b(v150);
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
                                            if (db.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = db.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(55530, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 55530, v94);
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
                                                if (((int)(NativeSupport.raw(55532, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 55532, v148);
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
                                            if (db.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = db.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = db.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (db.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (db.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = db.b(&0x6E33E5C5600CF);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = db.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (db.class == 0) {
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
        v108 = db.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (db.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = db.b[0].getKey();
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

    // native EA: 0x46ef37f5f860  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37f5ffe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (db.class == 0) {
            // goto LABEL_4;
        }
        if (db.a == 0) {
            // goto LABEL_4;
        }
        v37 = db.a(arg0);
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
                if (db.class == 0) {
                    // goto LABEL_4;
                }
                if (db.b == 0) {
                    // goto LABEL_4;
                }
                v37 = db.b(v37);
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

    // native EA: 0x46ef37f60440  ((JJ)Ljava/lang/reflect/Method;)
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

        if (db.class == 0) {
            // goto LABEL_4;
        }
        if (db.a == 0) {
            // goto LABEL_4;
        }
        v315 = db.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (db.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (db.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= db.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((db.b[0] == 0) || (v16 = db.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = db.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (db.b[0] != 0) {
                v315 = db.b[0].getKey();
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
        if (db.class == 0) {
            // goto LABEL_4;
        }
        if (db.b == 0) {
            // goto LABEL_4;
        }
        v315 = db.b(v315);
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
                if (db.class == 0) {
                    // goto LABEL_4;
                }
                if (db.b == 0) {
                    // goto LABEL_4;
                }
                v315 = db.b(v315);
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
        if (db.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (db.a == 0) {
                // goto LABEL_4;
            }
            v315 = db.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(55544, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 55544, v105);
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
                v315 = db.b(&0x6E33E5C5600CF);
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
                            if (db.class == 0) {
                                // goto LABEL_4;
                            }
                            if (db.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = db.b(v315);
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
                        if (db.b == 0) {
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
                        if (db.b == 0) {
                            // goto LABEL_289;
                        }
                        db.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(55546, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 55546, v172);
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
                        if (((int)(NativeSupport.raw(55548, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 55548, v197);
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
                        if (db.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = db.b[0].getName();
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
                        if (db.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = db.b[0].getName();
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
                                if (((int)(NativeSupport.raw(55550, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 55550, v223);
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
                        if (db.class == 0) {
                            // goto LABEL_4;
                        }
                        if (db.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = db.b(&0x6E33E5C5600CF);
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
            if (db.class == 0) {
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

    // native EA: 0x46ef37f63960  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 202)) > 0x1B) || (, !(_bittest(&135266305, (int)(v139 + 54))))) {
            if (((int)v139) != 119) {
                if (db.class == 0) {
                    // goto LABEL_19;
                }
                if (db.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (db.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, db.class, db.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (db.b == 0) {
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
                v139 = NativeSupport.raw(a1, db.class, db.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (db.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, db.class, db.a, arg4);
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
                                    if (v139 == 233) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 165) {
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
        if (db.class == 0) {
            // goto LABEL_19;
        }
        if (db.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, db.class, db.c, arg4);
        v20 = env;
        if (db.b == 0) {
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
        v139 = NativeSupport.raw(a1, db.class, db.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (db.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, db.class, db.a, arg4);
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
                            case 202:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 229:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 222:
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
        if (((int)(NativeSupport.raw(55557, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 55557, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(55558, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 55558, v111);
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
        if (((int)(NativeSupport.raw(55559, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 55559, v114);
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

    // native EA: 0x46ef37f65770  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = db.a(arg0);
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

    // native EA: 0x46ef37f65df0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (db.class == 0) {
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
        if (db.class == 0) {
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
        if (((int)(NativeSupport.raw(55554, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 55554, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(55555, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 55555, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(55556, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 55556, v79);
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
            super.<init>(v86, db.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37f66fa0  (()V)
    // lift confidence: medium
    private static void _8f2ae44b3ed634b86132e656e4395b2c() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v34;
            long v36;
            long v41;
            long v42;
            long v48;
            long v50;
            long v57;
            long v62;
            long v70;
            long v72;
            long v78;
            long v79;
            long v81;
            long v83;
            long v85;
            long v92;
            long v100;
            long v109;
            long v111;
            long v115;
            long v120;
            long v121;
            long v124;
            long v125;

        v121 = Object.lookup();
        if (v121 != 0) {
            v121 = v121.lookupClass();
            v121 = odd.Xd(v121);
            db.a = v121;
            v13 = db.a ^ 0x680BB2EC31EF;
            v121 = (int)(((db.a ^ 0x680BB2EC31EF) >> 32) >>> 32);
            v121 = 54;
            v121 = new Object[(int)v121];
            if (v121 != 0) {
                db.b = v121;
                v121 = 54;
                v121 = new String[(int)v121];
                if (v121 != 0) {
                    db.c = v121;
                    db.a();
                    if (((int)(NativeSupport.raw(55551, v120))) == 0) {
                        v48 = Object.lookup();
                        return;
                        v50 = new Class[3];
                        v50[0] = MethodHandles.Lookup.class;
                        v50[1] = String.class;
                        v50[2] = MethodType.class;
                        v57 = MethodType.methodType();
                        v125 = v48.findStatic();
                        return;
                        v62 = new Class[2];
                        v62[0] = Long.TYPE;
                        v62[1] = Long.TYPE;
                        v70 = MethodType.methodType();
                        v72 = new Object[3];
                        v72[0] = v48;
                        v72[1] = "\u00e9";
                        v72[2] = v70;
                        v120 = InternalUtil.invokeMethodHandle();
                        v120 = InternalUtil.spreadOf();
                        v78 = NewGlobalRef(v120);
                        v120 = sub_46EF4360ED20(env, 55551, v78);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    if (((int)(NativeSupport.raw(55552, v124))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        v79 = NativeSupport.newString(&0x5A00510079006B);
                        v124 = v79.intern();
                        v81 = NewGlobalRef(v124);
                        v34 = sub_46EF4360ED20(env, 55552, v81);
                    }
                    if (((int)(NativeSupport.raw(55553, v120))) == 0) {
                        v83 = Object.lookup();
                        return;
                        v85 = new Class[3];
                        v85[0] = MethodHandles.Lookup.class;
                        v85[1] = String.class;
                        v85[2] = MethodType.class;
                        v92 = MethodType.methodType();
                        return;
                        v83.findStatic();
                        v100 = new Class[3];
                        v100[0] = Object.class;
                        v100[1] = Long.TYPE;
                        v100[2] = Long.TYPE;
                        v109 = MethodType.methodType();
                        v111 = new Object[3];
                        v111[0] = v83;
                        v111[1] = "\u00e9";
                        v111[2] = v109;
                        v120 = InternalUtil.invokeMethodHandle();
                        v120 = InternalUtil.spreadOf();
                        v115 = NewGlobalRef(v120);
                        v120 = sub_46EF4360ED20(env, 55553, v115);
                    }
                    v36 = new Object[3];
                    v36[0] = v34;
                    v41 = Long.valueOf();
                    v36[1] = v41;
                    v42 = Long.valueOf();
                    v36[2] = v42;
                    InternalUtil.invokeSpread();
                }
            }
        }
    }

}
