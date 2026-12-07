package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/cH
public class cH {

     LM A; // La/LM;
     Lu t; // La/Lu;
    private List B; // Ljava/util/List;
    private List a; // Ljava/util/List;
    private Runnable u; // Ljava/lang/Runnable;
    private BiConsumer h; // Ljava/util/function/BiConsumer;
    private bg D; // La/bg;
    private int G; // I
    private static long b; // J
    private static long c; // J
    private static long d; // J
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public cH(Uj arg0, Runnable arg1, long arg2, BiConsumer arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37545cf0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void K(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v11;
            long v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v40;
            long v45;
            long v46;
            long v50;
            int v53;
            int v58;
            long v65;
            long v68;
            long v69;
            long v80;
            long v82;
            long v85;
            long v91;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v115;
            long v117;
            long v120;
            long v125;
            long v131;
            long v138;
            long v141;
            long v143;
            long v149;
            long v152;
            long v154;
            long v161;
            long v169;
            long v182;
            long v184;
            long v190;
            long v192;
            long v196;
            long v201;
            long v202;
            long v209;
            long v211;
            long v218;
            long v226;
            long v235;
            long v237;
            long v243;
            long v245;
            long v250;
            long v251;
            long v259;
            long v262;
            long v265;
            long v267;
            long v272;
            long v273;
            long v277;
            long v280;
            long v282;
            long v289;
            long v294;
            long v303;
            long v305;
            long v311;
            long v319;
            long v320;
            long v321;
            Object[] v322 = new Object[5];
            long v324;
            long v327;
            long v328;

        if (arg0 == 0) {
            // goto LABEL_280;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_281;
        }
        if (Long.class == 0) {
            // goto LABEL_283;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_97:
            // goto LABEL_281;
        }
        if (Long.class == 0) {
            // goto LABEL_283;
        }
        if (self.longValue == 0) {
            // goto LABEL_283;
        }
        if (arg0[1] == 0) {
            // goto LABEL_280;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // label LABEL_280:
            // label LABEL_281:
            // goto LABEL_283;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (bg.class == 0) {
            // goto LABEL_283;
        }
        if ((arg0[0] instanceof bg) == 0) {
            // label LABEL_98:
            // goto LABEL_97;
        }
        if (cH.class == 0) {
            // goto LABEL_283;
        }
        if (cH.b == 0) {
            // goto LABEL_283;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        v22 = cH.b ^ v15;
        if (((int)(NativeSupport.raw(56578, v319))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            if (lookup == 0) {
                // goto LABEL_283;
            }
            v80 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            // goto LABEL_283;
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v82 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            v85 = env;
            NativeSupport.raw(a1, v82, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_283;
            }
            v82[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            v82[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_283;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            if (self.findStatic == 0) {
                // goto LABEL_283;
            }
            v320 = v80.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            // goto LABEL_283;
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v94 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_283;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_283;
            }
            v100 = GetStaticObjectField(Long.class);
            v94[0] = v100;
            v94[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            v103 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            v105 = new Object[3];
            v105[0] = v80;
            v105[1] = "u";
            v105[2] = v103;
            if (InternalUtil.class == 0) {
                // goto LABEL_283;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_283;
            }
            v319 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_283;
            }
            v319 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            v111 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 56578, v111);
        }
        if (Object.class == 0) {
            // goto LABEL_283;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_283;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_283;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_283;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_283;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_283;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
        }
        if (cH.class == 0) {
            // goto LABEL_283;
        }
        if (self.D == 0) {
            // goto LABEL_283;
        }
        self.D = arg0[0];
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_283;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
        }
        if (self.B == 0) {
            // goto LABEL_283;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (List.class == 0) {
            // goto LABEL_283;
        }
        if (self.clear == 0) {
            // goto LABEL_283;
        }
        if (self.B == 0) {
            // goto LABEL_280;
        }
        self.B.clear();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (((int)(NativeSupport.raw(56579, v319))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            if (lookup == 0) {
                // goto LABEL_283;
            }
            v115 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            // goto LABEL_283;
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v117 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            v120 = env;
            NativeSupport.raw(a1, v117, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_283;
            }
            v117[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            v117[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_283;
            }
            v125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (cH.class == 0) {
                // goto LABEL_283;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            if (self.findStatic == 0) {
                // goto LABEL_283;
            }
            v324 = v115.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            // goto LABEL_283;
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v131 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            v131[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_283;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_283;
            }
            v138 = GetStaticObjectField(Long.class);
            v131[1] = v138;
            v131[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            v141 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            v143 = new Object[3];
            v143[0] = v115;
            v143[1] = "\u00c7";
            v143[2] = v141;
            if (InternalUtil.class == 0) {
                // goto LABEL_283;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_283;
            }
            v319 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_283;
            }
            v319 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            v149 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 56579, v149);
        }
        if (Object.class == 0) {
            // goto LABEL_283;
        }
        v40 = new Object[3];
        v40[0] = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_283;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_283;
        }
        v45 = Long.valueOf();
        v40[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        v46 = Long.valueOf();
        v40[2] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_283;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_283;
        }
        v50 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (List.class == 0) {
            // goto LABEL_283;
        }
        if (self.iterator == 0) {
            // goto LABEL_283;
        }
        if (v50 == 0) {
            // goto LABEL_280;
        }
        v321 = v50.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_283;
        }
        if (Iterator.class == 0) {
            // goto LABEL_283;
        }
        v328 = v22 ^ 0x793D79990990;
        v327 = v22 ^ 0x2AC12271F398;
        if (v22 >= 0) {
            v53 = -(v22 != 0);
        }
        v324 = v53;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_283;
            }
            if (v321 == 0) {
                // goto LABEL_280;
            }
            v321 = (int)(v321.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (((int)v321) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_283;
            }
            if (v321 == 0) {
                // goto LABEL_280;
            }
            v321 = v321.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (CJ0.class == 0) {
                // goto LABEL_283;
            }
            if ((v321 instanceof CJ0) == 0) {
                // goto LABEL_98;
            }
            v321 = (int)v324;
            if (((int)v324) >= 0) {
                // goto LABEL_283;
            }
            if (v34 == 0) {
                // goto LABEL_253;
            }
            if (self == 0) {
                v65 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_316;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
            }
            if (cH.class == 0) {
                // goto LABEL_265;
            }
            if (self.B == 0) {
                // goto LABEL_265;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            v68 = env;
            if (C0m.class == 0) {
                v262 = NativeSupport.raw(a1);
                // goto LABEL_266;
            }
            v69 = NativeSupport.raw(a1, C0m.class);
            if (v69 == 0) {
                // goto LABEL_265;
            }
            if (self == 0) {
                v65 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_316;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
            }
            if (self.G == 0) {
                // goto LABEL_265;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            ++LODWORD(v322[3]);
            self.G = (int)self;
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            if (C0m.class == 0) {
                // goto LABEL_265;
            }
            if (C0m.class == 0) {
                // goto LABEL_265;
            }
            if (self. >= init>) {
                // goto LABEL_265;
            }
            if (v69 == 0) {
                // goto LABEL_263;
            }
            super.<init>(self, arg0[0], v327, stack[5]);
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            if (List.class == 0) {
                // goto LABEL_265;
            }
            if (self.add == 0) {
                // goto LABEL_265;
            }
            if (self.B == 0) {
                // label LABEL_263:
                v65 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_265:
                    v262 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_316:
                    v262 = NativeSupport.raw(a1);
                }
                // label LABEL_266:
                v265 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v262, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(56583, v319))) != 0) {
                            // goto LABEL_269;
                        }
                        v280 = Object.lookup();
                        v282 = new Class[3];
                        v282[0] = MethodHandles.Lookup.class;
                        v282[1] = String.class;
                        v282[2] = MethodType.class;
                        v289 = MethodType.methodType();
                        v280.findStatic();
                        v294 = new Class[3];
                        v294[0] = Object.class;
                        v294[1] = Long.TYPE;
                        v294[2] = Long.TYPE;
                        v303 = MethodType.methodType();
                        v305 = new Object[3];
                        v305[0] = v280;
                        v305[1] = "u";
                        v305[2] = v303;
                        v319 = InternalUtil.invokeMethodHandle();
                        v319 = InternalUtil.spreadOf();
                        v311 = NewGlobalRef(v319);
                        v319 = sub_46EF4360ED20(a1, 56583, v311);
                        // label LABEL_269:
                        v267 = new Object[3];
                        v267[0] = v262;
                        v272 = Long.valueOf();
                        v267[1] = v272;
                        v273 = Long.valueOf();
                        v267[2] = v273;
                        v277 = InternalUtil.invokeSpread();
                        if (v277 == 0) {
                            // goto LABEL_280;
                        }
                        Throw();
                        // goto LABEL_283;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                Throw(v262);
                // goto LABEL_283;
            }
            v321 = v277.add(0xA160DAB5FDEA041F);
            if (NativeSupport.hasException()) {
                // goto LABEL_265;
            }
            if (0 >= 0xFF) {
            } else {
                ++v58;
            }
            if (Iterator.class == 0) {
                // goto LABEL_283;
            }
        }
        if (((int)(NativeSupport.raw(56584, v319))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            if (lookup == 0) {
                // goto LABEL_283;
            }
            v152 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            // goto LABEL_283;
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v154 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            v154[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_283;
            }
            v154[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            v154[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_283;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            // goto LABEL_283;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            if (self.findStatic == 0) {
                // goto LABEL_283;
            }
            v152.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (Void.class == 0) {
                // goto LABEL_283;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_283;
            }
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v169 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            v169[0] = Object.class;
            if (Integer.class == 0) {
                // goto LABEL_283;
            }
            if (Integer.TYPE == 0) {
                // goto LABEL_283;
            }
            v169[1] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_283;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_283;
            }
            v169[2] = Long.TYPE;
            v169[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            v182 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            v184 = new Object[3];
            v184[0] = v152;
            v184[1] = "\u00c7";
            v184[2] = v182;
            if (InternalUtil.class == 0) {
                // goto LABEL_283;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_283;
            }
            v319 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_283;
            }
            v319 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            v190 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 56584, v190);
        }
        v192 = new Object[4];
        v192[0] = self.t;
        v196 = Integer.valueOf();
        v192[1] = v196;
        v201 = Long.valueOf();
        v192[2] = v201;
        v202 = Long.valueOf();
        v192[3] = v202;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56587, v319))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            if (lookup == 0) {
                // goto LABEL_283;
            }
            v209 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            // goto LABEL_283;
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v211 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            v211[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_283;
            }
            v211[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            v211[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_283;
            }
            v218 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            // goto LABEL_283;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_283;
            }
            if (self.findStatic == 0) {
                // goto LABEL_283;
            }
            v209.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (Void.class == 0) {
                // goto LABEL_283;
            }
            if (Void.TYPE == 0) {
                // goto LABEL_283;
            }
            if (Class.class == 0) {
                // goto LABEL_283;
            }
            v226 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            v226[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_283;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_283;
            }
            v226[1] = Long.TYPE;
            v226[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_283;
            }
            v235 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (Object.class == 0) {
                // goto LABEL_283;
            }
            v237 = new Object[3];
            v237[0] = v209;
            v237[1] = "\u00c7";
            v237[2] = v235;
            if (InternalUtil.class == 0) {
                // goto LABEL_283;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_283;
            }
            v319 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_283;
            }
            v319 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_283;
            }
            v243 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 56587, v243);
        }
        v245 = new Object[3];
        v245[0] = self.A;
        v250 = Long.valueOf();
        v245[1] = v250;
        v251 = Long.valueOf();
        v245[2] = v251;
        InternalUtil.invokeSpread();
        // label LABEL_253:
        v259 = Long.valueOf(v328);
        v328[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_280;
        }
        self.V(v328);
        // label LABEL_283:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37544eb0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void P(Object[] arg0) {
            byte v8;
            long v19;
            long v23;
            long v28;
            long v29;
            long v40;
            long v42;
            long v48;
            long v56;
            long v67;
            long v70;
            long v72;
            long v78;
            Object[] v82 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_34;
        }
        if (arg0.length <= 0) {
            // goto LABEL_34;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_34:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            self.D = 0;
            if (((int)(NativeSupport.raw(56577, stack))) == 0) {
                v40 = Object.lookup();
                return;
                v42 = new Class[3];
                v42[0] = MethodHandles.Lookup.class;
                v42[1] = String.class;
                v42[2] = MethodType.class;
                v48 = MethodType.methodType();
                return;
                v40.findStatic();
                v56 = new Class[4];
                v56[0] = Object.class;
                v56[1] = Integer.TYPE;
                v67 = GetStaticObjectField(Long.class);
                v56[2] = v67;
                v56[3] = Long.TYPE;
                v70 = MethodType.methodType();
                v72 = new Object[3];
                v72[0] = v40;
                v72[1] = "\u00c7";
                v72[2] = v70;
                v78 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v19 = new Object[4];
            v19[0] = self.t;
            v23 = Integer.valueOf();
            v19[1] = v23;
            v28 = Long.valueOf();
            v19[2] = v28;
            v29 = Long.valueOf();
            v19[3] = v29;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef37549c10  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void X(Object[] arg0) {
            byte v8;
            long v18;
            long v22;
            long v27;
            long v28;
            long v38;
            long v40;
            long v46;
            long v54;
            long v65;
            long v68;
            long v70;
            long v76;
            Object[] v80 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_31;
        }
        if (arg0.length <= 0) {
            // goto LABEL_31;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_31:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(56580, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v54 = new Class[4];
                v54[0] = Object.class;
                v54[1] = Integer.TYPE;
                v65 = GetStaticObjectField(Long.class);
                v54[2] = v65;
                v54[3] = Long.TYPE;
                v68 = MethodType.methodType();
                v70 = new Object[3];
                v70[0] = v38;
                v70[1] = "\u00c7";
                v70[2] = v68;
                v76 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v18 = new Object[4];
            v18[0] = self.t;
            v22 = Integer.valueOf();
            v18[1] = v22;
            v27 = Long.valueOf();
            v18[2] = v27;
            v28 = Long.valueOf();
            v18[3] = v28;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3754a910  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void V(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v34;
            long v39;
            long v40;
            long v44;
            int v47;
            int v48;
            int v59;
            int v62;
            long v88;
            int v95;
            int v101;
            long v111;
            long v113;
            long v120;
            long v125;
            long v131;
            long v134;
            long v136;
            long v142;
            long v145;
            long v147;
            long v150;
            long v155;
            long v161;
            long v168;
            long v171;
            long v173;
            long v179;
            long v183;
            long v186;
            long v188;
            long v193;
            long v194;
            long v198;
            long v199;
            long v202;
            long v204;
            long v211;
            long v216;
            long v225;
            long v227;
            long v233;
            int v241;
            long v242;
            long v250;
            long v252;
            long v259;
            long v267;
            long v276;
            long v278;
            long v284;
            long v286;
            long v291;
            long v292;
            long v296;
            long v304;
            long v306;
            long v313;
            long v321;
            long v336;
            long v338;
            long v344;
            long v346;
            long v350;
            long v355;
            long v357;
            long v358;
            int v366;
            long v371;
            long v372;
            int v373;
            long v376;
            long v380;
            long v382;
            long v384;
            long v390;
            long v398;
            long v408;
            long v410;
            long v414;
            long v416;
            long v421;
            long v422;
            long v429;
            long v435;
            int v442;
            long v444;
            long v447;
            long v449;
            long v451;
            long v459;
            long v463;
            long v467;
            long v473;
            long v479;
            long v481;
            long v487;
            long v489;
            long v490;
            long v491;
            long v492;
            long v496;
            long v498;
            long v499;
            long v501;
            long v502;
            long v503;
            long v504;

        v492 = 0;
        if (arg0 == 0) {
            // goto LABEL_224;
        }
        if (arg0.length <= 0) {
            // goto LABEL_225;
        }
        if (Long.class == 0) {
            // goto LABEL_227;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_143:
            // goto LABEL_225;
        }
        if (Long.class == 0) {
            // goto LABEL_227;
        }
        if (self.longValue == 0) {
            // goto LABEL_227;
        }
        if (arg0[0] == 0) {
            // goto LABEL_224;
        }
        v491 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        if (cH.class == 0) {
            // goto LABEL_227;
        }
        if (cH.b == 0) {
            // goto LABEL_227;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        v15 = cH.b ^ v491;
        if (((int)(NativeSupport.raw(56581, v487))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_227;
            }
            if (lookup == 0) {
                // goto LABEL_227;
            }
            v111 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            // goto LABEL_227;
            if (Class.class == 0) {
                // goto LABEL_227;
            }
            v113 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_227;
            }
            v113[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_227;
            }
            v113[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_227;
            }
            v113[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_227;
            }
            v120 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_227;
            }
            if (self.findStatic == 0) {
                // goto LABEL_227;
            }
            v489 = v111.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            // goto LABEL_227;
            if (Class.class == 0) {
                // goto LABEL_227;
            }
            v125 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_227;
            }
            v131 = GetStaticObjectField(Long.class);
            v125[0] = v131;
            v125[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_227;
            }
            v134 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (Object.class == 0) {
                // goto LABEL_227;
            }
            v136 = new Object[3];
            v136[0] = v111;
            v136[1] = "u";
            v136[2] = v134;
            if (InternalUtil.class == 0) {
                // goto LABEL_227;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_227;
            }
            v487 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_227;
            }
            v487 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            v142 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 56581, v142);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 != 0) {
            if (self.D == 0) {
                // goto LABEL_227;
            }
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_227;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_227;
                }
            }
            if (cH.class == 0) {
                // goto LABEL_227;
            }
            if (self.a == 0) {
                // goto LABEL_227;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (List.class == 0) {
                // goto LABEL_227;
            }
            if (self.clear == 0) {
                // goto LABEL_227;
            }
            if (self.a == 0) {
                // goto LABEL_204;
            }
            self.a.clear();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
        }
        if (((int)(NativeSupport.raw(56586, v487))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_227;
            }
            if (lookup == 0) {
                // goto LABEL_227;
            }
            v145 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            // goto LABEL_227;
            if (Class.class == 0) {
                // goto LABEL_227;
            }
            v147 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_227;
            }
            v150 = env;
            NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_227;
            }
            v147[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_227;
            }
            v147[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_227;
            }
            v155 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (cH.class == 0) {
                // goto LABEL_227;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_227;
            }
            if (self.findStatic == 0) {
                // goto LABEL_227;
            }
            v496 = v145.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            // goto LABEL_227;
            if (Class.class == 0) {
                // goto LABEL_227;
            }
            v161 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_227;
            }
            v161[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_227;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_227;
            }
            v168 = GetStaticObjectField(Long.class);
            v161[1] = v168;
            v161[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_227;
            }
            v171 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (Object.class == 0) {
                // goto LABEL_227;
            }
            v173 = new Object[3];
            v173[0] = v145;
            v173[1] = "\u00c7";
            v173[2] = v171;
            if (InternalUtil.class == 0) {
                // goto LABEL_227;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_227;
            }
            v487 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_227;
            }
            v487 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            v179 = NewGlobalRef(v487);
            v487 = sub_46EF4360ED20(a1, 56586, v179);
        }
        v34 = new Object[3];
        v34[0] = self.D;
        v39 = Long.valueOf();
        v34[1] = v39;
        v40 = Long.valueOf();
        v34[2] = v40;
        v44 = InternalUtil.invokeSpread();
        if (v44 != 0) {
            v490 = v44.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_227;
            }
            if (Iterator.class == 0) {
                // goto LABEL_227;
            }
            v47 = -(v15 != 0);
            if (v15 < 0) {
            }
            v498 = 1;
            v48 = -(v15 != 1);
            if (v15 <= 0) {
            }
            v503 = 1;
            // label LABEL_56:
            if (self.hasNext == 0) {
                // goto LABEL_227;
            }
            if (v490 != 0) {
                v490 = (int)(v490.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_227;
                }
                if (((int)v490) != 0) {
                    if (self.next == 0) {
                        // goto LABEL_227;
                    }
                    if (v490 != 0) {
                        v490 = v490.next();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        // label LABEL_75:
                        if (CJ0.class == 0) {
                            // goto LABEL_227;
                        }
                        while (1) {
                            v504 = 0;
                            if ((v490 instanceof CJ0) == 0) {
                                break;
                            }
                            if (v27 == 0) {
                                // goto LABEL_262;
                            }
                            if (self == 0) {
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_227;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_227;
                                }
                            }
                            if (cH.class == 0) {
                                // goto LABEL_227;
                            }
                            if (self.B == 0) {
                                // goto LABEL_227;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_227;
                            }
                            if (List.class == 0) {
                                // goto LABEL_227;
                            }
                            if (self.iterator == 0) {
                                // goto LABEL_227;
                            }
                            if (self.B == 0) {
                                // goto LABEL_224;
                            }
                            v490 = self.B.iterator();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_227;
                            }
                            if (Iterator.class == 0) {
                                // goto LABEL_227;
                            }
                            while (1) {
                                if (self.hasNext == 0) {
                                    // goto LABEL_227;
                                }
                                if (v490 == 0) {
                                    // goto LABEL_224;
                                }
                                v490 = (int)(v490.hasNext());
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_227;
                                }
                                if (((int)v490) == 0) {
                                    v490 = (int)v498;
                                    if (v15 < 0) {
                                        v101 = v504 + 1;
                                        if (v101 >= 0x100) {
                                            // goto LABEL_138;
                                        }
                                    } else {
                                        if (v27 == 0) {
                                            // goto LABEL_65;
                                        }
                                        v101 = v504 + 1;
                                        if (v101 >= 0x100) {
                                            // goto LABEL_138;
                                        }
                                    }
                                    // label LABEL_134:
                                    // label LABEL_139:
                                    // goto LABEL_56;
                                    // goto LABEL_227;
                                }
                                if (self.next == 0) {
                                    // goto LABEL_227;
                                }
                                if (v490 == 0) {
                                    // goto LABEL_224;
                                }
                                v490 = v490.next();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_227;
                                }
                                if (C0m.class == 0) {
                                    // goto LABEL_227;
                                }
                                if ((v490 instanceof C0m) == 0) {
                                    // goto LABEL_206;
                                }
                                if (v27 == 0) {
                                    v101 = v504 + 1;
                                    if (v101 < 0x100) {
                                        // goto LABEL_134;
                                    }
                                    // label LABEL_138:
                                    // goto LABEL_139;
                                }
                                v491 = (int)v498;
                                if (v15 < 0) {
                                    break;
                                }
                                if (C0m.class == 0) {
                                    // goto LABEL_209;
                                }
                                if (self.X == 0) {
                                    // goto LABEL_209;
                                }
                                if (v490 == 0) {
                                    // goto LABEL_207;
                                }
                                v490 = v490.X();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_209;
                                }
                                if (v490 == v490) {
                                    if (self == 0) {
                                        v88 = env;
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_423;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_209;
                                        }
                                    }
                                    if (cH.class == 0) {
                                        // goto LABEL_209;
                                    }
                                    if (self.a == 0) {
                                        // goto LABEL_209;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_209;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_209;
                                    }
                                    if (self.add == 0) {
                                        // goto LABEL_209;
                                    }
                                    if (self.a == 0) {
                                        // label LABEL_207:
                                        v88 = env;
                                        if (NullPointerException.class != 0) {
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            // label LABEL_209:
                                            v183 = NativeSupport.exceptionOccurred();
                                        } else {
                                            // label LABEL_423:
                                            v183 = NativeSupport.raw(a1);
                                        }
                                        v186 = env;
                                        if (Pl.class != 0) {
                                            if ((NativeSupport.raw(a1, v183, Pl.class)) != 0) {
                                                if (((int)(NativeSupport.raw(56588, v487))) != 0) {
                                                    // label LABEL_213:
                                                    v188 = new Object[3];
                                                    v188[0] = v183;
                                                    v193 = Long.valueOf();
                                                    v188[1] = v193;
                                                    v194 = Long.valueOf();
                                                    v188[2] = v194;
                                                    v198 = InternalUtil.invokeSpread();
                                                    if (v198 == 0) {
                                                        // goto LABEL_224;
                                                    }
                                                    v199 = env;
                                                    // goto LABEL_232;
                                                } else {
                                                    v202 = Object.lookup();
                                                    v204 = new Class[3];
                                                    v204[0] = MethodHandles.Lookup.class;
                                                    v204[1] = String.class;
                                                    v204[2] = MethodType.class;
                                                    v211 = MethodType.methodType();
                                                    v202.findStatic();
                                                    v216 = new Class[3];
                                                    v216[0] = Object.class;
                                                    v216[1] = Long.TYPE;
                                                    v216[2] = Long.TYPE;
                                                    v225 = MethodType.methodType();
                                                    v227 = new Object[3];
                                                    v227[0] = v202;
                                                    v227[1] = "u";
                                                    v227[2] = v225;
                                                    v487 = InternalUtil.invokeMethodHandle();
                                                    v487 = InternalUtil.spreadOf();
                                                    v233 = NewGlobalRef(v487);
                                                    v487 = sub_46EF4360ED20(a1, 56588, v233);
                                                    // goto LABEL_213;
                                                }
                                                // goto LABEL_227;
                                            }
                                        } else {
                                            NativeSupport.raw(a1);
                                        }
                                        v199 = env;
                                        // label LABEL_232:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_227;
                                    }
                                    v490 = v198.add(&0x30C7EA61A77995B8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_209;
                                    }
                                }
                                if (((int)(++v62)) >= 0x100) {
        }
                                if (Iterator.class == 0) {
                                    // goto LABEL_227;
                                }
                            }
                            v95 = v504 + 1;
                            if (((int)(v504 + 1)) >= 0x100) {
        }
                            if (CJ0.class == 0) {
                                // goto LABEL_227;
                            }
                        }
                        // label LABEL_206:
                        // goto LABEL_143;
                    }
                    // label LABEL_204:
                    if (NullPointerException.class == 0) {
                        // goto LABEL_227;
                    }
                    // label LABEL_226:
                    // goto LABEL_227;
                }
                // label LABEL_65:
                v489 = v101;
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_227;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                }
                if (cH.class == 0) {
                    // goto LABEL_227;
                }
                if (self.A == 0) {
                    // goto LABEL_227;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_227;
                }
                v491 = (int)v503;
                if (v15 <= 0) {
                    v59 = v489 + 1;
                    if (((int)(v489 + 1)) >= 0x100) {
        }
                    // goto LABEL_75;
                }
                if (((int)(NativeSupport.raw(56589, v487))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_227;
                    }
                    if (lookup == 0) {
                        // goto LABEL_227;
                    }
                    v429 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_227;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_227;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_227;
                    }
                    v435 = new Class[1];
                    if (Object.class == 0) {
                        // goto LABEL_227;
                    }
                    v435[0] = Object.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_227;
                    }
                    if (MethodType.methodType == 0) {
                        // goto LABEL_227;
                    }
                    v503 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (C0m.class == 0) {
                        // goto LABEL_227;
                    }
                    if (MethodHandleNatives.class == 0) {
                        // goto LABEL_227;
                    }
                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                        // goto LABEL_227;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_227;
                    }
                    v442 = ((long)(new Class[0])) >> 32;
                    if (MethodType.class == 0) {
                        // goto LABEL_227;
                    }
                    v479 = (int)(v442 >>> 32);
                    v444 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    // goto LABEL_227;
                    v479 = 5;
                    v501 = MethodHandleNatives.linkMethodHandleConstant();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_227;
                    }
                    v447 = new Class[1];
                    v447[0] = C0m.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_227;
                    }
                    v449 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    // goto LABEL_227;
                    if (Class.class == 0) {
                        // goto LABEL_227;
                    }
                    v451 = new Class[6];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_227;
                    }
                    v451[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_227;
                    }
                    v451[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_227;
                    }
                    v451[2] = MethodType.class;
                    v451[3] = MethodType.class;
                    if (MethodHandle.class == 0) {
                        // goto LABEL_227;
                    }
                    v451[4] = MethodHandle.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_227;
                    }
                    v451[5] = MethodType.class;
                    v459 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    // goto LABEL_227;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_227;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_227;
                    }
                    v429.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    // goto LABEL_227;
                    if (Class.class == 0) {
                        // goto LABEL_227;
                    }
                    v481 = new Class[0];
                    v463 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_227;
                    }
                    v467 = new Object[6];
                    v467[0] = v429;
                    v467[1] = "applyAsInt";
                    v467[2] = v463;
                    v467[3] = v503;
                    v467[4] = v501;
                    v467[5] = v449;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_227;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_227;
                    }
                    v487 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_227;
                    }
                    v487 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    v473 = NewGlobalRef(v487);
                    v487 = sub_46EF4360ED20(a1, 56589, v473);
                }
                v376 = new Object[0];
                v380 = InternalUtil.invokeSpread();
                if (((int)(NativeSupport.raw(56590, v487))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_227;
                    }
                    if (lookup == 0) {
                        // goto LABEL_227;
                    }
                    v382 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    // goto LABEL_227;
                    if (Class.class == 0) {
                        // goto LABEL_227;
                    }
                    v384 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_227;
                    }
                    v384[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_227;
                    }
                    v384[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_227;
                    }
                    v384[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_227;
                    }
                    v390 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    // goto LABEL_227;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_227;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_227;
                    }
                    v498 = v382.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_227;
                    }
                    if (Void.TYPE == 0) {
                        // goto LABEL_227;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_227;
                    }
                    v398 = new Class[5];
                    if (Object.class == 0) {
                        // goto LABEL_227;
                    }
                    v398[0] = Object.class;
                    v398[1] = Object.class;
                    v398[2] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_227;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_227;
                    }
                    v398[3] = Long.TYPE;
                    v398[4] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_227;
                    }
                    v408 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_227;
                    }
                    v410 = new Object[3];
                    v410[0] = v382;
                    v410[1] = "\u00c7";
                    v410[2] = v408;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_227;
                    }
                    v487 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_227;
                    }
                    v487 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    v414 = NewGlobalRef(v487);
                    v487 = sub_46EF4360ED20(a1, 56590, v414);
                }
                v416 = new Object[5];
                v416[0] = self.A;
                v416[1] = self.a;
                v416[2] = v380;
                v421 = Long.valueOf();
                v416[3] = v421;
                v422 = Long.valueOf();
                v416[4] = v422;
                InternalUtil.invokeSpread();
                // label LABEL_262:
                v241 = -(v15 != 0x63DE7ACC2D8E4710);
                if (v15 > 0x63DE7ACC2D8E4710) {
                }
                v499 = 1;
                v242 = v490 & 0xFFFFFFFF00000000;
                // label LABEL_265:
                v498 = v489;
                v502 = v242;
                v490 = v242;
                if (((int)(NativeSupport.raw(56591, v487))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_227;
                    }
                    if (lookup == 0) {
                        // goto LABEL_227;
                    }
                    v250 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    // goto LABEL_227;
                    if (Class.class == 0) {
                        // goto LABEL_227;
                    }
                    v252 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_227;
                    }
                    v252[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_227;
                    }
                    v252[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_227;
                    }
                    v252[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_227;
                    }
                    v259 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    // goto LABEL_227;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_227;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_227;
                    }
                    v501 = v250.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_227;
                    }
                    if (Integer.TYPE == 0) {
                        // goto LABEL_227;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_227;
                    }
                    v267 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_227;
                    }
                    v267[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_227;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_227;
                    }
                    v267[1] = Long.TYPE;
                    v267[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_227;
                    }
                    v276 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_227;
                    }
                    v278 = new Object[3];
                    v278[0] = v250;
                    v278[1] = "\u00c7";
                    v278[2] = v276;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_227;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_227;
                    }
                    v487 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_227;
                    }
                    v487 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_227;
                    }
                    v284 = NewGlobalRef(v487);
                    v487 = sub_46EF4360ED20(a1, 56591, v284);
                }
                v286 = new Object[3];
                v286[0] = self.A;
                v291 = Long.valueOf();
                v286[1] = v291;
                v292 = Long.valueOf();
                v286[2] = v292;
                v296 = InternalUtil.invokeSpread();
                v491 = v296.intValue();
                if (((int)v490) >= ((int)v491)) {
                    while (1) {
                        v490 = __PAIR64__((int)(v15 >>> 32), v499);
                        if (v15 <= 0x63DE7ACC2D8E4710) {
                            break;
                        }
                        if (((int)(++v366)) >= 0x100) {
        }
                        // label LABEL_371:
                        v371 = (int)(v242 + 1);
                        v372 = v371 | (v242 & 0xFFFFFFFF00000000);
                        if (v27 != 0) {
                            v242 = v371 | (v242 & 0xFFFFFFFF00000000);
                            v373 = 0 + 1;
                            if (v373 >= 0x100) {
                            }
                            // goto LABEL_265;
                        }
                    }
                } else {
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_227;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                    }
                    v491 = v502;
                    if (((int)(NativeSupport.raw(56592, v487))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_227;
                        }
                        if (lookup == 0) {
                            // goto LABEL_227;
                        }
                        v304 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        // goto LABEL_227;
                        if (Class.class == 0) {
                            // goto LABEL_227;
                        }
                        v306 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_227;
                        }
                        v306[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_227;
                        }
                        v306[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_227;
                        }
                        v306[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_227;
                        }
                        v313 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_227;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_227;
                        }
                        v304.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        if (Void.class == 0) {
                            // goto LABEL_227;
                        }
                        if (Void.TYPE == 0) {
                            // goto LABEL_227;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_227;
                        }
                        v321 = new Class[5];
                        if (Object.class == 0) {
                            // goto LABEL_227;
                        }
                        v321[0] = Object.class;
                        if (Integer.class == 0) {
                            // goto LABEL_227;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_227;
                        }
                        v321[1] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_227;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_227;
                        }
                        v321[2] = Long.TYPE;
                        v321[3] = Long.TYPE;
                        v321[4] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_227;
                        }
                        v336 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_227;
                        }
                        v338 = new Object[3];
                        v338[0] = v304;
                        v338[1] = "\u00c7";
                        v338[2] = v336;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_227;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_227;
                        }
                        v487 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_227;
                        }
                        v487 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_227;
                        }
                        v344 = NewGlobalRef(v487);
                        v487 = sub_46EF4360ED20(a1, 56592, v344);
                    }
                    v346 = new Object[5];
                    v346[0] = self.A;
                    v350 = Integer.valueOf();
                    v346[1] = v350;
                    v355 = Long.valueOf();
                    v346[2] = v355;
                    v357 = Long.valueOf();
                    v346[3] = v357;
                    v358 = Long.valueOf();
                    v346[4] = v358;
                    InternalUtil.invokeSpread();
                    // goto LABEL_371;
                }
                // goto LABEL_227;
            }
        }
        // label LABEL_224:
        // label LABEL_225:
        if (NullPointerException.class == 0) {
            // goto LABEL_227;
        }
        // goto LABEL_226;
        // label LABEL_227:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef375505c0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void p(Object[] arg0) {
            byte v11;
            byte v18;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v56;
            long v58;
            long v65;
            long v73;
            long v87;
            long v89;
            long v95;
            long v97;
            long v101;
            long v106;
            long v107;
            long v118;
            long v120;
            long v123;
            long v129;
            long v132;
            long v138;
            long v141;
            long v143;
            long v149;
            long v151;
            long v152;
            long v154;
            long v156;
            long v157;
            long v163;
            long v164;
            long v168;
            long v170;
            long v171;
            long v174;
            long v176;
            long v183;
            long v185;
            long v191;
            long v192;
            long v197;
            long v199;
            long v202;
            long v204;
            long v210;
            long v211;
            long v213;
            long v214;
            long v216;
            long v221;
            long v224;
            long v225;
            long v231;
            long v232;
            long v236;
            long v238;
            long v239;
            long v241;
            long v248;
            long v250;
            long v256;
            long v257;
            long v262;
            long v264;
            long v267;
            long v269;
            long v275;
            long v278;
            long v283;
            long v284;
            long v288;
            long v291;
            long v293;
            long v300;
            long v305;
            long v314;
            long v316;
            long v322;
            long v325;
            long v327;
            long v329;
            long v332;
            long v334;
            long v339;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;

        v342.m256i_i32[0] = 1;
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
            // goto LABEL_288;
        }
        v341 = arg0[1].intValue();
        v342.m256i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_288;
        }
        if ((v342.m256i_i32[0] >= arg0.length) || (v342.m256i_i32[0] < 0)) {
            // goto LABEL_289;
        }
        v341 = arg0[length];
        v18 = v341 instanceof Long;
        if (v18 == 0) {
            // goto LABEL_289;
        }
        if (v341 == 0) {
            // goto LABEL_288;
        }
        v341 = v341.longValue();
        v25 = cH.b ^ v341;
        v342.m256i_i64[0] = 0x103ED1A39BA4;
        if (((int)(NativeSupport.raw(56593, v339))) == 0) {
            v118 = Object.lookup();
            return;
            v120 = new Class[3];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v129 = MethodType.methodType();
            v344 = v118.findStatic();
            return;
            v132 = new Class[2];
            v138 = GetStaticObjectField(Long.class);
            v132[0] = v138;
            v132[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v118;
            v143[1] = "u";
            v143[2] = v141;
            v339 = InternalUtil.invokeMethodHandle();
            v339 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v339);
            v339 = sub_46EF4360ED20(a1, 56593, v149);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v342.m256i_i64[0] = v25 ^ 0x103ED1A39BA4;
        v342.m256i_i32[2] = v341;
        v342.m256i_i32[4] = 2;
        v342.m256i_i64[2] = new Object[v342.m256i_u32[4]];
        if (v342.m256i_i64[2] == 0) {
            return;
        }
        *(v342.m256i_u64[2]) = *(v342.m256i_u64[1]);
        v342.m256i_i64[1] = v342.m256i_i64[3];
        v342.m256i_i64[2] = v342.m256i_i64[3];
        v342.m256i_i64[3] = v342.m256i_i64[2];
        v342.m256i_i64[3] = Integer.valueOf(v342.m256i_u64[3]);
        v343 = 1;
        v342.m256i_i64[3] = v343;
        if (v342.m256i_i64[2] == 0) {
            // goto LABEL_288;
        }
        v342.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v342.m256i_u64[1]) = *v342.m256i_i8;
        v342.m256i_i64[0] = v342.m256i_i64[2];
        *(v342.m256i_u64[2]) = *(v342.m256i_u64[1]);
        v342.m256i_i64[1] = v342.m256i_i64[3];
        v342.m256i_i64[2] = Long.valueOf(v342.m256i_u64[2]);
        v342.m256i_i32[6] = 0;
        v342.m256i_i64[2] = v342.m256i_i64[3];
        v342.m256i_i64[3] = v342.m256i_i64[2];
        v342.m256i_i64[1][0] = /*value unresolved*/ null;
        v341 = self.X(v342);
        if (self == 0) {
            v151 = env;
            if (NullPointerException.class == 0) {
                v152 = NativeSupport.raw(a1);
                v174 = env;
                if (Pl.class == 0) {
                    // goto LABEL_292;
                }
                if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                    // goto LABEL_178;
                }
                // label LABEL_156:
                v342.m256i_i64[0] = v25;
                if (((int)(NativeSupport.raw(56594, v339))) != 0) {
                    // goto LABEL_157;
                }
                if (Object.class == 0) {
                    // goto LABEL_225;
                }
                if (lookup == 0) {
                    // goto LABEL_225;
                }
                v170 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                // label LABEL_225:
                v211 = NativeSupport.exceptionOccurred();
                // goto LABEL_226;
                v156 = env;
                if (Class.class == 0) {
                    // goto LABEL_207;
                }
                v176 = NativeSupport.raw(a1, 3, Class.class, 0);
                v156 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_207;
                }
                NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
                v156 = env;
                if (String.class == 0) {
                    // goto LABEL_207;
                }
                NativeSupport.raw(a1, v176, 1, String.class);
                v156 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_207;
                }
                NativeSupport.raw(a1, v176, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_173;
                }
                v183 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                // goto LABEL_173;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_173;
                }
                v185 = env;
                if (self.findStatic == 0) {
                    v171 = NativeSupport.raw(a1);
                    // label LABEL_174:
                    v154 = env;
                    if ((NativeSupport.raw(a1, v171, Pl.class)) == 0) {
                        // goto LABEL_178;
                    }
                    // goto LABEL_228;
                    // label LABEL_177:
                    NativeSupport.raw(a1);
                    // goto LABEL_178;
                }
                v332 = NativeSupport.raw(a1, "a");
                v170.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_173:
                    v171 = NativeSupport.exceptionOccurred();
                    // goto LABEL_174;
                }
                if (Pl.class == 0) {
                    v152 = NativeSupport.exceptionOccurred();
                    // goto LABEL_216;
                }
                v191 = env;
                v192 = NativeSupport.raw(a1, 3, Class.class, 0, v332, v183, MethodHandles.Lookup.class, v339);
                v191 = env;
                NativeSupport.raw(a1, v192, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_206;
                }
                v197 = env;
                if (Long.TYPE == 0) {
                    v210 = NativeSupport.raw(a1);
                    // goto LABEL_325;
                }
                v199 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v192[1] = v199;
                v192[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_206;
                }
                v202 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_206;
                }
                v191 = env;
                v204 = NativeSupport.raw(a1, 3, Object.class, 0, v192);
                v204[0] = v170;
                v204[1] = "u";
                v204[2] = v202;
                v339 = InternalUtil.invokeMethodHandle();
                v339 = InternalUtil.spreadOf();
                v325 = NewGlobalRef(v339);
                v339 = sub_46EF4360ED20(a1, 56594, v325);
                // label LABEL_157:
                v156 = env;
                v157 = NativeSupport.raw(a1, 3, Object.class, 0);
                v157[0] = v152;
                v163 = Long.valueOf();
                v157[1] = v163;
                v164 = Long.valueOf();
                v157[2] = v164;
                v168 = InternalUtil.invokeSpread();
                if (v168 != 0) {
                    Throw();
                } else {
                    v221 = env;
                    if (NullPointerException.class == 0) {
                        v211 = NativeSupport.raw(a1);
                        // goto LABEL_226;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_225;
                // label LABEL_207:
                v211 = NativeSupport.raw(a1);
                // label LABEL_226:
                v174 = env;
                if (Pl.class == 0) {
                    // goto LABEL_292;
                }
                if ((NativeSupport.raw(a1, v211, Pl.class)) == 0) {
                    // goto LABEL_178;
                }
                // goto LABEL_228;
                // label LABEL_206:
                v210 = NativeSupport.exceptionOccurred();
                // label LABEL_325:
                if ((v210 instanceof Pl) == 0) {
                    // goto LABEL_337;
                }
                // goto LABEL_229;
                v210 = NativeSupport.raw(a1);
                // goto LABEL_325;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_154;
            }
        }
        // label LABEL_154:
        v152 = NativeSupport.exceptionOccurred();
        v154 = env;
        if (Pl.class == 0) {
            // goto LABEL_177;
        }
        if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
            // goto LABEL_178;
        }
        // goto LABEL_156;
        if ((v210 == 0) || (v341 == 0)) {
            return;
        }
        if (self == 0) {
            v213 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_219;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_210;
            }
        }
        if (cH.class == 0) {
            // goto LABEL_210;
        }
        if (self.D == 0) {
            // goto LABEL_210;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        if (C0m.class == 0) {
            // goto LABEL_210;
        }
        if (self.X == 0) {
            // goto LABEL_210;
        }
        if (v341 == 0) {
            // goto LABEL_217;
        }
        v341 = v341.X();
        if (NativeSupport.hasException()) {
            // goto LABEL_210;
        }
        v342.m256i_i64[0] = v341;
        if (self.A == 0) {
            // goto LABEL_210;
        }
        if (v342.m256i_i64[0] == 0) {
            // label LABEL_217:
            v213 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_210;
            // label LABEL_219:
            v214 = NativeSupport.raw(a1);
            // goto LABEL_211;
        }
        v342.m256i_i32[0] = (int)(v342.m256i_i64[0].A());
        if (NativeSupport.hasException()) {
            // label LABEL_210:
            v214 = NativeSupport.exceptionOccurred();
            // label LABEL_211:
            v216 = env;
            if ((NativeSupport.raw(a1, v214, Pl.class)) == 0) {
                if ((v214 instanceof Pl) == 0) {
                    // goto LABEL_178;
                }
                // goto LABEL_275;
            }
            // label LABEL_228:
            // label LABEL_229:
            v342.m256i_i64[0] = v25;
            if (((int)(NativeSupport.raw(56597, v339))) != 0) {
                // goto LABEL_230;
            }
            if (Object.class == 0) {
                // goto LABEL_246;
            }
            if (lookup == 0) {
                // goto LABEL_246;
            }
            v238 = Object.lookup();
            // goto LABEL_246;
            v224 = env;
            if (Class.class == 0) {
                // goto LABEL_272;
            }
            v241 = NativeSupport.raw(a1, 3, Class.class, 0);
            v224 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v241, 0, MethodHandles.Lookup.class);
            v224 = env;
            if (String.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v241, 1, String.class);
            v224 = env;
            if (MethodType.class == 0) {
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, v241, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_246;
            }
            v248 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            // goto LABEL_246;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_246;
            }
            v250 = env;
            if (self.findStatic == 0) {
                v239 = NativeSupport.raw(a1);
                // goto LABEL_273;
            }
            v334 = NativeSupport.raw(a1, "a");
            v238.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v256 = env;
            v257 = NativeSupport.raw(a1, 3, Class.class, 0, v334, v248, MethodHandles.Lookup.class);
            v256 = env;
            NativeSupport.raw(a1, v257, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_271;
            }
            v262 = env;
            if (Long.TYPE == 0) {
                v275 = NativeSupport.raw(a1);
                // goto LABEL_335;
            }
            v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v257[1] = v264;
            v257[2] = Long.TYPE;
            // label LABEL_271:
            // goto LABEL_335;
            v256 = env;
            v269 = NativeSupport.raw(a1, 3, Object.class, 0, v257);
            v269[0] = v238;
            v269[1] = "u";
            v269[2] = v267;
            v339 = InternalUtil.invokeMethodHandle();
            v339 = InternalUtil.spreadOf();
            v329 = NewGlobalRef(v339);
            v339 = sub_46EF4360ED20(a1, 56597, v329);
            // label LABEL_230:
            v224 = env;
            v225 = NativeSupport.raw(a1, 3, Object.class, 0);
            v225[0] = v214;
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            if (Long.class == 0) {
                // goto LABEL_246;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_246;
            }
            v231 = Long.valueOf();
            v225[1] = v231;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            v232 = Long.valueOf();
            v225[2] = v232;
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_246;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_246;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_246;
            }
            v236 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_246;
            }
            if (v236 != 0) {
                Throw();
                // label LABEL_246:
                v239 = NativeSupport.exceptionOccurred();
                // goto LABEL_273;
            }
            v327 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_246;
            v239 = NativeSupport.raw(a1);
            // label LABEL_273:
            v174 = env;
            if ((NativeSupport.raw(a1, v239, Pl.class)) == 0) {
                // goto LABEL_178;
            }
            // label LABEL_275:
            // label LABEL_276:
            v342.m256i_i64[0] = v25;
            if (((int)(NativeSupport.raw(56599, v339))) == 0) {
                v291 = Object.lookup();
                return;
                v293 = new Class[3];
                v293[0] = MethodHandles.Lookup.class;
                v293[1] = String.class;
                v293[2] = MethodType.class;
                v300 = MethodType.methodType();
                return;
                v291.findStatic();
                return;
                v305 = new Class[3];
                v305[0] = Object.class;
                v305[1] = Long.TYPE;
                v305[2] = Long.TYPE;
                v314 = MethodType.methodType();
                v316 = new Object[3];
                v316[0] = v291;
                v316[1] = "u";
                v316[2] = v314;
                v339 = InternalUtil.invokeMethodHandle();
                v339 = InternalUtil.spreadOf();
                v322 = NewGlobalRef(v339);
                v339 = sub_46EF4360ED20(a1, 56599, v322);
            }
            v278 = new Object[3];
            v278[0] = v239;
            v283 = Long.valueOf();
            v278[1] = v283;
            v284 = Long.valueOf();
            v278[2] = v284;
            v288 = InternalUtil.invokeSpread();
            if (v288 != 0) {
                Throw();
                return;
            }
            // goto LABEL_288;
            // label LABEL_292:
            NativeSupport.raw(a1);
            // goto LABEL_178;
            // label LABEL_272:
            v239 = NativeSupport.raw(a1);
            // goto LABEL_273;
            // goto LABEL_271;
            v275 = NativeSupport.raw(a1);
            // label LABEL_335:
            if ((v275 instanceof Pl) != 0) {
                // goto LABEL_276;
            }
            // label LABEL_337:
            Throw(v275);
            return;
            v152 = NativeSupport.exceptionOccurred();
            // label LABEL_178:
            Throw(v152);
            return;
            NativeSupport.raw(a1);
            // label LABEL_216:
            // goto LABEL_178;
        }
        if (v37 != 0) {
            v342.m256i_i32[0] = v342.m256i_i32[0] == 0;
        }
        v342.m256i_i64[1] = 0x6CA3396DCAE8BD25;
        v342.m256i_i64[2] = v25;
        if (((int)(NativeSupport.raw(56601, v339))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            return;
            v345 = v56.findStatic();
            v73 = new Class[5];
            v73[0] = Object.class;
            v73[1] = Object.class;
            v73[2] = Boolean.TYPE;
            v73[3] = Long.TYPE;
            v73[4] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v56;
            v89[1] = "\u00c7";
            v89[2] = v87;
            v339 = InternalUtil.invokeMethodHandle();
            v339 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v339);
            v339 = sub_46EF4360ED20(a1, 56601, v95);
        }
        v97 = new Object[5];
        v97[0] = v275;
        v97[1] = 0x6CA0AE20E452C9DF;
        v101 = Boolean.valueOf();
        v97[2] = v101;
        v106 = Long.valueOf();
        v97[3] = v106;
        v107 = Long.valueOf();
        v97[4] = v107;
        InternalUtil.invokeSpread();
        if (self.u != 0) {
            self.u.run();
        }
    }

    // native EA: 0x46ef375542a0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void n(Object[] arg0) {
            byte v8;
            long v11;
            byte v20;
            long v27;
            long v32;
            long v33;
            long v34;
            long v38;
            long v40;
            long v45;
            long v46;
            long v50;
            int v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v62;
            long v68;
            long v69;
            long v71;
            long v73;
            int v75;
            long v82;
            long v88;
            long v97;
            long v98;
            long v110;
            long v111;
            long v117;
            long v120;
            long v124;
            long v129;
            long v130;
            long v134;
            byte v136;
            long v139;
            long v141;
            long v147;
            long v156;
            long v165;
            long v167;
            long v173;
            long v175;
            long v180;
            long v181;
            long v184;
            long v187;
            long v189;
            long v195;
            long v202;
            long v216;
            long v218;
            long v222;
            long v226;
            long v230;
            long v235;
            long v236;
            long v246;
            long v249;
            long v254;
            long v258;
            long v264;
            long v267;
            long v269;
            long v275;
            long v278;
            long v281;
            long v286;
            long v292;
            long v295;
            long v304;
            long v306;
            long v310;
            long v312;
            long v314;
            long v315;
            long v317;
            long v422;
            long v426;
            long v428;
            long v431;
            long v433;
            long v440;
            long v445;
            long v448;
            long v457;
            long v459;
            long v467;
            long v468;
            long v474;
            long v476;
            long v480;
            long v482;
            long v488;
            long v492;
            long v494;
            long v500;
            long v523;
            long v524;
            long v526;
            long v527;
            long v528;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_14:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_342;
        }
        v11 = arg0[0].longValue();
        if (arg0.length <= 1) {
            // goto LABEL_343;
        }
        v20 = arg0[1] instanceof KU;
        if (v20 == 0) {
            // goto LABEL_222;
        }
        if (((int)(NativeSupport.raw(56595, v523))) == 0) {
            v524 = Object.lookup();
            return;
            v246 = new Class[3];
            v249 = env;
            NativeSupport.raw(a1, v246, 0, MethodHandles.Lookup.class);
            v246[1] = String.class;
            v246[2] = MethodType.class;
            v254 = MethodType.methodType();
            v524 = v524.findStatic();
            return;
            v258 = new Class[2];
            v264 = GetStaticObjectField(Long.class);
            v258[0] = v264;
            v258[1] = Long.TYPE;
            v267 = MethodType.methodType();
            v269 = new Object[3];
            v269[0] = v524;
            v269[1] = "u";
            v269[2] = v267;
            v523 = InternalUtil.invokeMethodHandle();
            v523 = InternalUtil.spreadOf();
            v275 = NewGlobalRef(v523);
            v523 = sub_46EF4360ED20(a1, 56595, v275);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = v11 ^ cH.b;
        v34 = Long.valueOf();
        v27[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(56596, v523))) == 0) {
            v524 = Object.lookup();
            return;
            v278 = new Class[3];
            v281 = env;
            NativeSupport.raw(a1, v278, 0, MethodHandles.Lookup.class);
            v278[1] = String.class;
            v278[2] = MethodType.class;
            v286 = MethodType.methodType();
            return;
            v526 = v524.findStatic();
            v292 = new Class[3];
            v295 = env;
            NativeSupport.raw(a1, v292, 0, Object.class);
            v292[1] = Long.TYPE;
            v292[2] = Long.TYPE;
            v304 = MethodType.methodType();
            v306 = new Object[3];
            v306[0] = v524;
            v306[1] = "\u00c7";
            v306[2] = v304;
            v523 = InternalUtil.invokeMethodHandle();
            v523 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v523);
            v523 = sub_46EF4360ED20(a1, 56596, v310);
        }
        v40 = new Object[3];
        v40[0] = arg0[1];
        v45 = Long.valueOf();
        v40[1] = v45;
        v46 = Long.valueOf();
        v40[2] = v46;
        v50 = InternalUtil.invokeSpread();
        v52 = v50.intValue();
        if (self == 0) {
            v54 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_282;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_279;
            }
        }
        if (cH.class == 0) {
            v315 = NativeSupport.exceptionOccurred();
            // goto LABEL_284;
        }
        v54 = env;
        v55 = NativeSupport.raw(a1, self, self.D);
        if (NativeSupport.hasException()) {
            // label LABEL_279:
            v312 = NativeSupport.exceptionOccurred();
            v314 = env;
            if ((NativeSupport.raw(a1, v312, Pl.class)) == 0) {
                // goto LABEL_381;
            }
            // goto LABEL_286;
        }
        if ((v55 == 0) || (((v33 >= 2) && (v38 != 0)) && (v52 < 0))) {
            return;
        }
        if (self == 0) {
            v57 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
        }
        if (cH.class == 0) {
            // goto LABEL_383;
        }
        v57 = env;
        if (self.A == 0) {
            // label LABEL_382:
            v428 = NativeSupport.raw(a1);
            // goto LABEL_384;
        }
        v58 = NativeSupport.raw(a1, self, self.A);
        if (NativeSupport.hasException()) {
            // label LABEL_376:
            v426 = NativeSupport.exceptionOccurred();
            // goto LABEL_377;
        }
        if (((int)(NativeSupport.raw(56602, v523))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_376;
            }
            if (lookup == 0) {
                // goto LABEL_376;
            }
            v524 = Object.lookup();
            // goto LABEL_376;
            v467 = env;
            v468 = NativeSupport.raw(a1, 3, Class.class, 0);
            v467 = env;
            NativeSupport.raw(a1, v468, 0, MethodHandles.Lookup.class);
            v467 = env;
            NativeSupport.raw(a1, v468, 1, String.class);
            v467 = env;
            NativeSupport.raw(a1, v468, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_376;
            }
            v474 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            // goto LABEL_376;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_376;
            }
            v476 = env;
            if (self.findStatic == 0) {
                v426 = NativeSupport.raw(a1);
                // goto LABEL_377;
            }
            NativeSupport.raw(a1, "a");
            v526 = v524.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            if (Integer.class == 0) {
                // goto LABEL_376;
            }
            v480 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_463:
                v426 = NativeSupport.raw(a1);
                // label LABEL_377:
                v314 = env;
                if ((NativeSupport.raw(a1, v426, Pl.class)) == 0) {
                    // goto LABEL_381;
                }
                // label LABEL_386:
                if (((int)(NativeSupport.raw(56604, v523))) == 0) {
                    v431 = Object.lookup();
                    return;
                    v433 = new Class[3];
                    v433[0] = MethodHandles.Lookup.class;
                    v433[1] = String.class;
                    v433[2] = MethodType.class;
                    v440 = MethodType.methodType();
                    return;
                    v524 = v431.findStatic();
                    return;
                    v445 = new Class[3];
                    v448 = env;
                    NativeSupport.raw(a1, v445, 0, Object.class);
                    v445[1] = Long.TYPE;
                    v445[2] = Long.TYPE;
                    v457 = MethodType.methodType();
                    v459 = new Object[3];
                    v459[0] = v431;
                    v459[1] = "u";
                    v459[2] = v457;
                    v523 = InternalUtil.invokeMethodHandle();
                    v523 = InternalUtil.spreadOf();
                    v422 = NewGlobalRef(v523);
                    // label LABEL_415:
                    v523 = sub_46EF4360ED20(a1, 56604, v422);
                    // goto LABEL_331;
                }
                // goto LABEL_331;
                // goto LABEL_380;
            }
            v527 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v467 = env;
            v482 = NativeSupport.raw(a1, 3, Class.class, 0);
            v467 = env;
            NativeSupport.raw(a1, v482, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_376;
            }
            v480 = env;
            v488 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v482[1] = v488;
            v482[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_376;
            }
            v492 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            v467 = env;
            v494 = NativeSupport.raw(a1, 3, Object.class, 0, v482, v474);
            v494[0] = v524;
            v494[1] = "\u00c7";
            v494[2] = v492;
            if (InternalUtil.class == 0) {
                // goto LABEL_376;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_376;
            }
            v523 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_376;
            }
            v523 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_376;
            }
            v500 = NewGlobalRef(v523);
            v523 = sub_46EF4360ED20(a1, 56602, v500);
            // goto LABEL_56;
            // goto LABEL_451;
            // goto LABEL_463;
            // label LABEL_451:
            v426 = NativeSupport.raw(a1);
            // goto LABEL_377;
        }
        // label LABEL_56:
        v60 = env;
        if (Object.class == 0) {
            v428 = NativeSupport.raw(a1);
            // label LABEL_384:
            v317 = env;
            if ((NativeSupport.raw(a1, v428, Pl.class)) == 0) {
                // goto LABEL_381;
            }
            // goto LABEL_386;
            // label LABEL_416:
            NativeSupport.raw(a1);
            // goto LABEL_381;
        }
        v62 = NativeSupport.raw(a1, 3, Object.class, 0);
        v62[0] = v58;
        if (Long.class == 0) {
            // goto LABEL_383;
        }
        if (Long.class == 0) {
            // goto LABEL_383;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_383;
        }
        v68 = Long.valueOf();
        v62[1] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_376;
        }
        v69 = Long.valueOf();
        v62[2] = v69;
        if (NativeSupport.hasException()) {
            // goto LABEL_376;
        }
        // label LABEL_383:
        v428 = NativeSupport.exceptionOccurred();
        // goto LABEL_384;
        v73 = v71.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_376;
        }
        if (Integer.class == 0) {
            // goto LABEL_383;
        }
        if (self.intValue == 0) {
            // goto LABEL_383;
        }
        v75 = v73.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_376;
        }
        if (v52 >= v75) {
            return;
        }
        if (self == 0) {
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(56606, v523))) == 0) {
            v524 = Object.lookup();
            return;
            v82 = new Class[3];
            v82[0] = MethodHandles.Lookup.class;
            v82[1] = String.class;
            v82[2] = MethodType.class;
            v88 = MethodType.methodType();
            v528 = v524.findStatic();
            v97 = new Class[4];
            v98 = env;
            NativeSupport.raw(a1, v97, 0, Object.class);
            v97[1] = Integer.TYPE;
            v97[2] = Long.TYPE;
            v97[3] = Long.TYPE;
            v110 = MethodType.methodType();
            v111 = new Object[3];
            v111[0] = v524;
            v111[1] = "\u00c7";
            v111[2] = v110;
            v523 = InternalUtil.invokeMethodHandle();
            v523 = InternalUtil.spreadOf();
            v117 = NewGlobalRef(v523);
            v523 = sub_46EF4360ED20(a1, 56606, v117);
        }
        v120 = new Object[4];
        v120[0] = self.A;
        v124 = Integer.valueOf();
        v120[1] = v124;
        v129 = Long.valueOf();
        v120[2] = v129;
        v130 = Long.valueOf();
        v120[3] = v130;
        v134 = InternalUtil.invokeSpread();
        v136 = v134 instanceof C0m;
        if (v136 == 0) {
            // label LABEL_222:
            // goto LABEL_343;
        }
        if (v134 == 0) {
            // goto LABEL_342;
        }
        v526 = v134.X();
        if (((int)(NativeSupport.raw(56607, v523))) == 0) {
            v139 = Object.lookup();
            return;
            v141 = new Class[3];
            v141[0] = MethodHandles.Lookup.class;
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v147 = MethodType.methodType();
            return;
            v524 = v139.findStatic();
            v156 = new Class[3];
            v156[0] = Object.class;
            v156[1] = Long.TYPE;
            v156[2] = Long.TYPE;
            v165 = MethodType.methodType();
            v167 = new Object[3];
            v167[0] = v139;
            v167[1] = "\u00c7";
            v167[2] = v165;
            v523 = InternalUtil.invokeMethodHandle();
            v523 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v523);
            v523 = sub_46EF4360ED20(a1, 56607, v173);
        }
        v175 = new Object[3];
        v175[0] = arg0[1];
        v180 = Long.valueOf();
        v175[1] = v180;
        v181 = Long.valueOf();
        v175[2] = v181;
        v184 = InternalUtil.invokeSpread();
        v528 = v184.intValue();
        if (((int)(NativeSupport.raw(56609, v523))) == 0) {
            v187 = Object.lookup();
            return;
            v189 = new Class[3];
            v189[0] = MethodHandles.Lookup.class;
            v189[1] = String.class;
            v189[2] = MethodType.class;
            v195 = MethodType.methodType();
            return;
            v527 = v187.findStatic();
            v202 = new Class[5];
            v202[0] = Object.class;
            v202[1] = Object.class;
            v202[2] = Integer.TYPE;
            v202[3] = Long.TYPE;
            v202[4] = Long.TYPE;
            v216 = MethodType.methodType();
            v218 = new Object[3];
            v218[0] = v187;
            v218[1] = "\u00c7";
            v218[2] = v216;
            v523 = InternalUtil.invokeMethodHandle();
            v523 = InternalUtil.spreadOf();
            v222 = NewGlobalRef(v523);
            v523 = sub_46EF4360ED20(a1, 56609, v222);
        }
        v226 = new Object[5];
        v226[0] = self.D;
        v226[1] = v526;
        v230 = Integer.valueOf();
        v226[2] = v230;
        v235 = Long.valueOf();
        v226[3] = v235;
        v236 = Long.valueOf();
        v226[4] = v236;
        InternalUtil.invokeSpread();
        if (self.u != 0) {
            self.u.run();
            return;
        }
        // goto LABEL_342;
    }

    // native EA: 0x46ef37559d20  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void b(Object[] arg0) {
            byte v8;
            byte v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v49;
            long v50;
            long v54;
            long v60;
            long v61;
            long v66;
            long v67;
            long v75;
            long v77;
            long v80;
            long v86;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v108;
            long v111;
            long v113;
            long v118;
            long v119;
            long v123;
            long v125;
            long v127;
            long v134;
            long v139;
            long v148;
            long v150;
            long v156;
            long v158;
            long v160;
            long v163;
            long v167;
            long v169;
            long v176;
            long v181;
            long v186;
            long v189;
            long v191;
            long v197;
            long v202;
            long v207;
            long v208;
            long v212;
            long v217;
            long v219;
            long v226;
            long v231;
            long v240;
            long v242;
            long v248;
            long v256;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;

        v259.m256i_i32[0] = 0;
        if (arg0 == 0) {
            // goto LABEL_71;
        }
        if (arg0.length <= 0) {
            // goto LABEL_71;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_71:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_207;
        }
        v258 = arg0[0].longValue();
        v259.m256i_i32[0] = 1;
        if (arg0 == 0) {
            // goto LABEL_207;
        }
        if ((v259.m256i_i32[0] >= arg0.length) || (v259.m256i_i32[0] < 0)) {
            // goto LABEL_208;
        }
        v258 = arg0[length];
        v15 = v258 instanceof Integer;
        if (v15 == 0) {
            // goto LABEL_208;
        }
        if (v258 == 0) {
            // goto LABEL_207;
        }
        v258 = v258.intValue();
        v22 = cH.b ^ v258;
        v259.m256i_i64[0] = 0x4018E93F75DC;
        if (((int)(NativeSupport.raw(56603, v256))) == 0) {
            v75 = Object.lookup();
            return;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v86 = MethodType.methodType();
            v261 = v75.findStatic();
            return;
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v75;
            v100[1] = "u";
            v100[2] = v98;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 56603, v106);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v259.m256i_i64[0] = v22 ^ 0x4018E93F75DC;
        v259.m256i_i32[2] = v258;
        v259.m256i_i32[4] = 2;
        v259.m256i_i64[2] = new Object[v259.m256i_u32[4]];
        if (v259.m256i_i64[2] == 0) {
            return;
        }
        *(v259.m256i_u64[2]) = *(v259.m256i_u64[1]);
        v259.m256i_i64[1] = v259.m256i_i64[3];
        v259.m256i_i64[2] = v259.m256i_i64[3];
        v259.m256i_i64[3] = v259.m256i_i64[2];
        v259.m256i_i64[3] = Integer.valueOf(v259.m256i_u64[3]);
        v260 = 1;
        v259.m256i_i64[3] = v260;
        if (v259.m256i_i64[2] == 0) {
            // goto LABEL_207;
        }
        v259.m256i_i64[2][0] = /*value unresolved*/ null;
        *(v259.m256i_u64[1]) = *v259.m256i_i8;
        v259.m256i_i64[0] = v259.m256i_i64[2];
        *(v259.m256i_u64[2]) = *(v259.m256i_u64[1]);
        v259.m256i_i64[1] = v259.m256i_i64[3];
        v259.m256i_i64[2] = Long.valueOf(v259.m256i_u64[2]);
        v259.m256i_i32[6] = 0;
        v259.m256i_i64[2] = v259.m256i_i64[3];
        v259.m256i_i64[3] = v259.m256i_i64[2];
        v259.m256i_i64[1][0] = /*value unresolved*/ null;
        v258 = self.X(v259);
        if (v34 == 0) {
            // label LABEL_182:
            if (self == 0) {
            }
            if (v258 != 0) {
                v258 = v258.o();
                v259.m256i_i64[0] = v258;
                if (v259.m256i_i64[0] != 0) {
                    v259.m256i_i64[0] = v259.m256i_i64[0].X();
                    v259.m256i_i64[1] = 0x82D9B873F7CCBF8B;
                    v259.m256i_i64[2] = v22;
                    if (((int)(NativeSupport.raw(56612, v256))) == 0) {
                        v217 = Object.lookup();
                        return;
                        v219 = new Class[3];
                        v219[0] = MethodHandles.Lookup.class;
                        v219[1] = String.class;
                        v219[2] = MethodType.class;
                        v226 = MethodType.methodType();
                        return;
                        v217.findStatic();
                        return;
                        v231 = new Class[3];
                        v231[0] = Object.class;
                        v231[1] = Long.TYPE;
                        v231[2] = Long.TYPE;
                        v240 = MethodType.methodType();
                        v242 = new Object[3];
                        v242[0] = v217;
                        v242[1] = "\u00c7";
                        v242[2] = v240;
                        v256 = InternalUtil.invokeMethodHandle();
                        v256 = InternalUtil.spreadOf();
                        v248 = NewGlobalRef(v256);
                        v256 = sub_46EF4360ED20(a1, 56612, v248);
                    }
                    v202 = new Object[3];
                    v202[0] = v259.m256i_i64[0];
                    v207 = Long.valueOf();
                    v202[1] = v207;
                    v208 = Long.valueOf();
                    v202[2] = v208;
                    v212 = InternalUtil.invokeSpread();
                    v259.m256i_i64[0] = v212;
                    if (self.h != 0) {
                        self.h.accept(v258);
                        return;
                    }
                }
            }
            // goto LABEL_207;
        }
        if (v258 == 0) {
            return;
        }
        if (self == 0) {
            v108 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_179;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
        }
        if (cH.class == 0) {
            // goto LABEL_103;
        }
        if (self.t == 0) {
            // goto LABEL_103;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v258 = v258;
        v259.m256i_i64[0] = 0x82D73173A9C85406;
        v259.m256i_i64[1] = v22;
        if (((int)(NativeSupport.raw(56608, v256))) != 0) {
            // goto LABEL_53;
        }
        // label LABEL_103:
        v67 = NativeSupport.exceptionOccurred();
        // goto LABEL_104;
        v49 = env;
        if (Class.class == 0) {
            // goto LABEL_180;
        }
        v160 = NativeSupport.raw(a1, 3, Class.class, 0);
        v49 = env;
        // label LABEL_180:
        v67 = NativeSupport.raw(a1);
        // goto LABEL_104;
        NativeSupport.raw(a1, v160, 2, v163);
        if (methodType == 0) {
            // goto LABEL_103;
        }
        v167 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        // goto LABEL_103;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_103;
        }
        v169 = env;
        NativeSupport.raw(a1, "a");
        v158.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        if (Void.class == 0) {
            // goto LABEL_103;
        }
        v108 = env;
        v262 = NativeSupport.raw(a1, Void.class, Void.TYPE);
        v49 = env;
        if (Class.class == 0) {
            // goto LABEL_180;
        }
        v176 = NativeSupport.raw(a1, 4, Class.class, 0);
        v49 = env;
        if (Object.class == 0) {
            // goto LABEL_180;
        }
        NativeSupport.raw(a1, v176, 0, Object.class);
        if (Integer.class == 0) {
            // goto LABEL_103;
        }
        v108 = env;
        v181 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v176[1] = v181;
        if (Long.class == 0) {
            // goto LABEL_103;
        }
        v108 = env;
        v186 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v176[2] = v186;
        v176[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_103;
        }
        v189 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_103;
        }
        v49 = env;
        v191 = NativeSupport.raw(a1, 3, Object.class, 0, v176, v167);
        v191[0] = v158;
        v191[1] = "\u00c7";
        v191[2] = v189;
        v256 = InternalUtil.invokeMethodHandle();
        v256 = InternalUtil.spreadOf();
        v197 = NewGlobalRef(v256);
        v256 = sub_46EF4360ED20(a1, 56608, v197);
        // label LABEL_53:
        v49 = env;
        v50 = NativeSupport.raw(a1, 4, Object.class, 0);
        v50[0] = self.t;
        v54 = Integer.valueOf();
        v50[1] = v54;
        v60 = Long.valueOf();
        v50[2] = v60;
        v61 = Long.valueOf();
        v50[3] = v61;
        InternalUtil.invokeSpread();
        v66 = env;
        if (NativeSupport.hasException()) {
            v67 = NativeSupport.raw(a1);
            // goto LABEL_104;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            // goto LABEL_182;
        }
        // goto LABEL_103;
        // goto LABEL_180;
        // goto LABEL_103;
        // goto LABEL_180;
        // label LABEL_179:
        v67 = NativeSupport.raw(a1);
        // goto LABEL_104;
        v67 = NativeSupport.raw(a1);
        // label LABEL_104:
        v111 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1, v67, Pl.class)) == 0) {
            // label LABEL_119:
            Throw(v67);
            return;
        }
        v259.m256i_i64[0] = v22;
        if (((int)(NativeSupport.raw(56610, v256))) == 0) {
            v125 = Object.lookup();
            return;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v134 = MethodType.methodType();
            return;
            v125.findStatic();
            return;
            v139 = new Class[3];
            v139[0] = Object.class;
            v139[1] = Long.TYPE;
            v139[2] = Long.TYPE;
            v148 = MethodType.methodType();
            v150 = new Object[3];
            v150[0] = v125;
            v150[1] = "u";
            v150[2] = v148;
            v256 = InternalUtil.invokeMethodHandle();
            v256 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 56610, v156);
        }
        v113 = new Object[3];
        v113[0] = v67;
        v118 = Long.valueOf();
        v113[1] = v118;
        v119 = Long.valueOf();
        v113[2] = v119;
        v123 = InternalUtil.invokeSpread();
        if (v123 != 0) {
            Throw();
            return;
        }
        // label LABEL_209:
    }

    // native EA: 0x46ef3755cc40  (([Ljava/lang/Object;)La/C0m;)
    // lift confidence: low
    private C0m X(Object[] arg0) {
            byte v11;
            int v14;
            byte v17;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            byte v42;
            long v44;
            int v48;
            int v49;
            long v57;
            long v60;
            long v65;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v92;
            long v93;
            long v96;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v114;
            long v115;
            byte v119;
            long v121;
            long v123;
            long v130;
            long v132;
            long v137;
            long v138;
            long v143;
            long v146;
            long v149;
            long v151;
            long v157;
            long v159;
            long v161;
            long v167;
            long v168;
            long v172;
            long v175;
            long v177;
            long v184;
            long v189;
            long v192;
            long v200;
            long v202;
            long v208;
            long v210;
            long v212;
            long v215;
            long v221;
            long v222;

        if (arg0 == 0) {
            // goto LABEL_163;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if (Integer.class == 0) {
            // goto LABEL_166;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_59;
        }
        if (Integer.class == 0) {
            // goto LABEL_166;
        }
        if (self.intValue == 0) {
            // goto LABEL_166;
        }
        if (arg0[1] == 0) {
            // goto LABEL_163;
        }
        v14 = arg0[1].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        if (arg0.length <= 0) {
            // label LABEL_3:
            // goto LABEL_164;
        }
        if (Long.class == 0) {
            // goto LABEL_166;
        }
        v17 = arg0[0] instanceof Long;
        if (v17 == 0) {
            // label LABEL_59:
            // goto LABEL_60;
        }
        if (arg0[0] == 0) {
            // goto LABEL_163;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(56611, v221))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            if (lookup == 0) {
                // goto LABEL_166;
            }
            v222 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            // goto LABEL_166;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v57 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_166;
            }
            v57[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_166;
            }
            v57[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_166;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            if (self.findStatic == 0) {
                // goto LABEL_166;
            }
            v222 = v222.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            // goto LABEL_166;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v69 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_166;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_166;
            }
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_166;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            v80 = new Object[3];
            v80[0] = v222;
            v80[1] = "u";
            v80[2] = v78;
            if (InternalUtil.class == 0) {
                // goto LABEL_166;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_166;
            }
            v221 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_166;
            }
            v221 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            v86 = NewGlobalRef(v221);
            v221 = sub_46EF4360ED20(a1, 56611, v86);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (self.B == 0) {
            // goto LABEL_163;
        }
        v37 = self.B.iterator();
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_166;
            }
            if (v37 == 0) {
                // goto LABEL_163;
            }
            v42 = v37.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (v42 == 0) {
                if (0 == 0) {
                    return null;
                }
                v88 = env;
                // goto LABEL_94;
            }
            if (self.next == 0) {
                // goto LABEL_166;
            }
            v44 = v37.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_166;
            }
            if (C0m.class == 0) {
                // goto LABEL_166;
            }
            if ((v44 instanceof C0m) == 0) {
                break;
            }
            if (v33 == 0) {
                // goto LABEL_90;
            }
            if (C0m.class == 0) {
                // goto LABEL_98;
            }
            if (self.V == 0) {
                // goto LABEL_98;
            }
            if (v44 == 0) {
                v92 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_98:
                    v93 = NativeSupport.exceptionOccurred();
                } else {
                    v93 = NativeSupport.raw(a1);
                }
                v96 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_198;
                }
                if ((NativeSupport.raw(a1, v93, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(56613, v221))) != 0) {
                        // goto LABEL_102;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_119;
                    }
                    if (lookup == 0) {
                        // goto LABEL_119;
                    }
                    v121 = Object.lookup();
                    // goto LABEL_119;
                    v99 = env;
                    if (Class.class == 0) {
                        // goto LABEL_147;
                    }
                    v123 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v99 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_147;
                    }
                    NativeSupport.raw(a1, v123, 0, MethodHandles.Lookup.class);
                    v99 = env;
                    if (String.class == 0) {
                        // goto LABEL_147;
                    }
                    NativeSupport.raw(a1, v123, 1, String.class);
                    v99 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_147;
                    }
                    NativeSupport.raw(a1, v123, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_119;
                    }
                    v130 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    // goto LABEL_119;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_119;
                    }
                    v132 = env;
                    if (self.findStatic == 0) {
                        v114 = NativeSupport.raw(a1);
                        // goto LABEL_148;
                    }
                    v215 = NativeSupport.raw(a1, "a");
                    v121.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    if (Pl.class == 0) {
                        v172 = NativeSupport.exceptionOccurred();
                        // label LABEL_162:
                        Throw(v172);
                        // goto LABEL_166;
                    }
                    v137 = env;
                    if (Class.class == 0) {
                        // goto LABEL_205;
                    }
                    v138 = NativeSupport.raw(a1, 3, Class.class, 0, v215, v130);
                    v137 = env;
                    if (Object.class == 0) {
                        // goto LABEL_205;
                    }
                    NativeSupport.raw(a1, v138, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_146;
                    }
                    v143 = env;
                    if (Long.TYPE != 0) {
                        v146 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v138[1] = v146;
                        v138[2] = Long.TYPE;
                        if ((MethodType.class == 0) || (, v149 = MethodType.methodType(), NativeSupport.hasException())) {
                            // label LABEL_146:
                        } else {
                            v137 = env;
                            v151 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
                            v151[0] = v121;
                            v151[1] = "u";
                            v151[2] = v149;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_146;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_146;
                            }
                            v221 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_146;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_146;
                            }
                            v221 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_146;
                            }
                            v212 = NewGlobalRef(v221);
                            v221 = sub_46EF4360ED20(a1, 56613, v212);
                            // label LABEL_102:
                            v99 = env;
                            v100 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v100[0] = v93;
                            v106 = Long.valueOf();
                            v100[1] = v106;
                            v107 = Long.valueOf();
                            v100[2] = v107;
                            v111 = InternalUtil.invokeSpread();
                            v113 = env;
                            if (NativeSupport.hasException()) {
                                v114 = NativeSupport.raw(a1);
                                // goto LABEL_148;
                            }
                            if ((NativeSupport.raw(a1)) == 0) {
                                if (v111 != 0) {
                                    Throw(v111);
                                    // goto LABEL_119;
                                }
                                v210 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_119;
                                v114 = NativeSupport.raw(a1);
                                // label LABEL_148:
                                v159 = env;
                                if (Pl.class != 0) {
                                    v119 = NativeSupport.raw(a1, v114, Pl.class);
                                    // label LABEL_150:
                                    if (v119 != 0) {
                                        if (((int)(NativeSupport.raw(56614, v221))) != 0) {
                                            // label LABEL_152:
                                            v161 = new Object[3];
                                            v161[0] = v114;
                                            v167 = Long.valueOf();
                                            v161[1] = v167;
                                            v168 = Long.valueOf();
                                            v161[2] = v168;
                                            v172 = InternalUtil.invokeSpread();
                                            if (v172 != 0) {
                                                // goto LABEL_162;
                                            }
                                            // label LABEL_163:
                                            // label LABEL_164:
                                        } else {
                                            v175 = Object.lookup();
                                            v177 = new Class[3];
                                            v177[0] = MethodHandles.Lookup.class;
                                            v177[1] = String.class;
                                            v177[2] = MethodType.class;
                                            v184 = MethodType.methodType();
                                            v175.findStatic();
                                            v189 = new Class[3];
                                            v192 = env;
                                            NativeSupport.raw(a1, v189, 0, Object.class);
                                            v189[1] = Long.TYPE;
                                            v189[2] = Long.TYPE;
                                            v200 = MethodType.methodType();
                                            v202 = new Object[3];
                                            v202[0] = v175;
                                            v202[1] = "u";
                                            v202[2] = v200;
                                            v221 = InternalUtil.invokeMethodHandle();
                                            v221 = InternalUtil.spreadOf();
                                            v208 = NewGlobalRef(v221);
                                            v221 = sub_46EF4360ED20(a1, 56614, v208);
                                            // goto LABEL_152;
                                        }
                                        // goto LABEL_166;
                                    }
                                } else {
                                    NativeSupport.raw(a1);
                                }
                                // label LABEL_198:
                                Throw(v114);
                                // goto LABEL_166;
                            }
                            // label LABEL_119:
                            v114 = NativeSupport.exceptionOccurred();
                            // goto LABEL_148;
                            // label LABEL_147:
                            v114 = NativeSupport.raw(a1);
                            // goto LABEL_148;
                            // label LABEL_205:
                            v157 = NativeSupport.raw(a1);
                        }
                    } else {
                        v157 = NativeSupport.raw(a1);
                    }
                    v115 = env;
                } else {
                    v115 = env;
                }
                v119 = NativeSupport.raw(a1, v157, Pl.class);
                // goto LABEL_150;
            }
            v48 = v44.V();
            if (NativeSupport.hasException()) {
                // goto LABEL_98;
            }
            if (v48 == v14) {
                // label LABEL_90:
                if (0 == 0) {
                    return null;
                }
                v88 = env;
                // label LABEL_94:
                NativeSupport.raw(a1, v44);
                return null;
            }
            if (0 >= 0xFF) {
            } else {
                v49 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_166;
            }
        }
        // label LABEL_60:
        // goto LABEL_164;
        // label LABEL_166:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3755ef50  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3755ef60  ((JJ)I)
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
        if (cH.class == 0) {
            // goto LABEL_138;
        }
        if (cH.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (cH.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= cH.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (cH.f[0] != 0) {
            // goto LABEL_7;
        }
        if (cH.class == 0) {
            // goto LABEL_138;
        }
        if (cH.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (cH.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= cH.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((cH.e[0] != 0) && ((cH.e[0] instanceof String) != 0)) {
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
                    v62 = ((-63) + ((v5 >> 35) & 0x7F)) + ((((-63) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = cH.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (cH.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = cH.e[0].toCharArray();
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
                        if (cH.class == 0) {
                            break;
                        }
                        if (cH.f == 0) {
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
                        if (cH.f == 0) {
                            // goto LABEL_135;
                        }
                        cH.f[(int)v6] = v50;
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

    // native EA: 0x46ef3755fe20  (()V)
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
            long v168;
            long v169;
            long v170;
            long v171;
            long v172;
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
            Object[] v246 = new Object[3];
            Object[] v248 = new Object[3];
            Object[] v250 = new Object[3];
            Object[] v252 = new Object[4];
            Object[] v254 = new Object[4];
            Object[] v256 = new Object[5];
            Object[] v259 = new Object[6];
            Object[] v261 = new Object[6];
            Object[] v263 = new Object[8];
            Object[] v266 = new Object[8];
            Object[] v269 = new Object[8];
            Object[] v272 = new Object[8];
            Object[] v275 = new Object[8];
            Object[] v278 = new Object[4];
            Object[] v279 = new Object[6];
            Object[] v280 = new Object[6];
            Object[] v281 = new Object[6];
            Object[] v282 = new Object[6];
            Object[] v283 = new Object[11];
            Object[] v285 = new Object[11];
            Object[] v287 = new Object[11];
            Object[] v289 = new Object[11];
            Object[] v291 = new Object[13];

        if (((int)(NativeSupport.raw(56615, v199))) != 0) {
            if (cH.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x1B00100029007F);
            v199 = v38.intern();
            v40 = NewGlobalRef(v199);
            v199 = sub_46EF4360ED20(env, 56615, v40);
            if (cH.e != 0) {
                // label LABEL_7:
                cH.e[0] = v199;
                if (((int)(NativeSupport.raw(56616, v198))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x5700350010007B);
                    v198 = v42.intern();
                    v44 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(env, 56616, v44);
                }
                cH.e[1] = v198;
                cH.e[2] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(56617, v197))) != 0) {
                    if (cH.f != 0) {
                        // goto LABEL_20;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v45 = NativeSupport.newString(stack);
                    v197 = v45.intern();
                    v47 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(env, 56617, v47);
                    if (cH.f != 0) {
                        // label LABEL_20:
                        cH.f[2] = v197;
                        cH.e[3] = Void.TYPE;
                        if (((int)(NativeSupport.raw(56618, v196))) != 0) {
                            if (cH.f != 0) {
                                // goto LABEL_30;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v196 = v48.intern();
                            v50 = NewGlobalRef(v196);
                            v196 = sub_46EF4360ED20(env, 56618, v50);
                            if (cH.f != 0) {
                                // label LABEL_30:
                                cH.f[3] = v196;
                                if (((int)(NativeSupport.raw(56619, v195))) != 0) {
                                } else {
                                    __rdtsc();
                                    v51 = NativeSupport.newString(&0x5F007A0004002C);
                                    v195 = v51.intern();
                                    v53 = NewGlobalRef(v195);
                                    v195 = sub_46EF4360ED20(env, 56619, v53);
                                }
                                cH.e[4] = v195;
                                if (((int)(NativeSupport.raw(56620, v194))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x4003F0002006D);
                                    v194 = v54.intern();
                                    v56 = NewGlobalRef(v194);
                                    v194 = sub_46EF4360ED20(env, 56620, v56);
                                }
                                cH.e[5] = v194;
                                if (((int)(NativeSupport.raw(56621, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x430053002D0056);
                                    v193 = v57.intern();
                                    v59 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 56621, v59);
                                }
                                cH.e[6] = v193;
                                if (((int)(NativeSupport.raw(56622, v192))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x3E004C005C0001);
                                    v192 = v60.intern();
                                    v62 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 56622, v62);
                                }
                                cH.e[7] = v192;
                                if (((int)(NativeSupport.raw(56623, v191))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x510005004C001A);
                                    v191 = v63.intern();
                                    v65 = NewGlobalRef(v191);
                                    v191 = sub_46EF4360ED20(env, 56623, v65);
                                }
                                cH.e[8] = v191;
                                cH.e[9] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(56624, v190))) != 0) {
                                    if (cH.f != 0) {
                                        // label LABEL_55:
                                        cH.f[9] = v190;
                                        if (((int)(NativeSupport.raw(56625, v189))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v69 = NativeSupport.newString(stack);
                                            v189 = v69.intern();
                                            v71 = NewGlobalRef(v189);
                                            v189 = sub_46EF4360ED20(env, 56625, v71);
                                        }
                                        cH.e[10] = v189;
                                        if (((int)(NativeSupport.raw(56626, v188))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x2D001300490062);
                                            v188 = v72.intern();
                                            v74 = NewGlobalRef(v188);
                                            v188 = sub_46EF4360ED20(env, 56626, v74);
                                        }
                                        cH.e[11] = v188;
                                        if (((int)(NativeSupport.raw(56627, v187))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v76 = NativeSupport.newString(stack);
                                            v187 = v76.intern();
                                            v78 = NewGlobalRef(v187);
                                            v187 = sub_46EF4360ED20(env, 56627, v78);
                                        }
                                        cH.e[12] = v187;
                                        cH.e[13] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(56628, v186))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v87 = NativeSupport.newString(stack);
                                            v186 = v87.intern();
                                            v89 = NewGlobalRef(v186);
                                            v186 = sub_46EF4360ED20(env, 56628, v89);
                                        }
                                        if (cH.f != 0) {
                                            cH.f[13] = v186;
                                            if (((int)(NativeSupport.raw(56629, v185))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v91 = NativeSupport.newString(stack);
                                                v185 = v91.intern();
                                                v93 = NewGlobalRef(v185);
                                                v185 = sub_46EF4360ED20(env, 56629, v93);
                                            }
                                            cH.e[14] = v185;
                                            if (((int)(NativeSupport.raw(56630, v184))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x60056006D0030);
                                                v184 = v95.intern();
                                                v97 = NewGlobalRef(v184);
                                                v184 = sub_46EF4360ED20(env, 56630, v97);
                                            }
                                            cH.e[15] = v184;
                                            if (((int)(NativeSupport.raw(56631, v183))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x30005300360020);
                                                v183 = v99.intern();
                                                v101 = NewGlobalRef(v183);
                                                v183 = sub_46EF4360ED20(env, 56631, v101);
                                            }
                                            cH.e[16] = v183;
                                            if (((int)(NativeSupport.raw(56632, v182))) != 0) {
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
                                                v103 = NativeSupport.newString(stack);
                                                v182 = v103.intern();
                                                v105 = NewGlobalRef(v182);
                                                v182 = sub_46EF4360ED20(env, 56632, v105);
                                            }
                                            cH.e[17] = v182;
                                            if (((int)(NativeSupport.raw(56634, v181))) != 0) {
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
                                                v107 = NativeSupport.newString(stack);
                                                v181 = v107.intern();
                                                v109 = NewGlobalRef(v181);
                                                v181 = sub_46EF4360ED20(env, 56634, v109);
                                            }
                                            cH.e[18] = v181;
                                            if (((int)(NativeSupport.raw(56635, v180))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v111 = NativeSupport.newString(stack);
                                                v180 = v111.intern();
                                                v113 = NewGlobalRef(v180);
                                                v180 = sub_46EF4360ED20(env, 56635, v113);
                                            }
                                            cH.e[19] = v180;
                                            if (((int)(NativeSupport.raw(56637, v179))) != 0) {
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
                                                v115 = NativeSupport.newString(stack);
                                                v179 = v115.intern();
                                                v117 = NewGlobalRef(v179);
                                                v179 = sub_46EF4360ED20(env, 56637, v117);
                                            }
                                            cH.e[20] = v179;
                                            if (((int)(NativeSupport.raw(56638, v178))) != 0) {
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
                                                v119 = NativeSupport.newString(stack);
                                                v178 = v119.intern();
                                                v121 = NewGlobalRef(v178);
                                                v178 = sub_46EF4360ED20(env, 56638, v121);
                                            }
                                            cH.e[21] = v178;
                                            if (((int)(NativeSupport.raw(56639, v177))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v177 = v123.intern();
                                                v125 = NewGlobalRef(v177);
                                                v177 = sub_46EF4360ED20(env, 56639, v125);
                                            }
                                            cH.e[22] = v177;
                                            if (((int)(NativeSupport.raw(56640, v176))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v176 = v127.intern();
                                                v129 = NewGlobalRef(v176);
                                                v176 = sub_46EF4360ED20(env, 56640, v129);
                                            }
                                            cH.e[23] = v176;
                                            if (((int)(NativeSupport.raw(56641, v175))) != 0) {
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
                                                v131 = NativeSupport.newString(stack);
                                                v175 = v131.intern();
                                                v133 = NewGlobalRef(v175);
                                                v175 = sub_46EF4360ED20(env, 56641, v133);
                                            }
                                            cH.e[24] = v175;
                                            if (((int)(NativeSupport.raw(56642, v174))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v135 = NativeSupport.newString(stack);
                                                v174 = v135.intern();
                                                v137 = NewGlobalRef(v174);
                                                v174 = sub_46EF4360ED20(env, 56642, v137);
                                            }
                                            cH.e[25] = v174;
                                            if (((int)(NativeSupport.raw(56643, v173))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v173 = v139.intern();
                                                v141 = NewGlobalRef(v173);
                                                v173 = sub_46EF4360ED20(env, 56643, v141);
                                            }
                                            cH.e[26] = v173;
                                            if (((int)(NativeSupport.raw(56644, v172))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v143 = NativeSupport.newString(stack);
                                                v172 = v143.intern();
                                                v145 = NewGlobalRef(v172);
                                                v172 = sub_46EF4360ED20(env, 56644, v145);
                                            }
                                            cH.e[27] = v172;
                                            if (((int)(NativeSupport.raw(56645, v171))) != 0) {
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
                                                v147 = NativeSupport.newString(stack);
                                                v171 = v147.intern();
                                                v149 = NewGlobalRef(v171);
                                                v171 = sub_46EF4360ED20(env, 56645, v149);
                                            }
                                            cH.e[28] = v171;
                                            if (((int)(NativeSupport.raw(56647, v170))) != 0) {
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
                                                v151 = NativeSupport.newString(stack);
                                                v170 = v151.intern();
                                                v153 = NewGlobalRef(v170);
                                                v170 = sub_46EF4360ED20(env, 56647, v153);
                                            }
                                            cH.e[29] = v170;
                                            if (((int)(NativeSupport.raw(56649, v169))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v169 = v155.intern();
                                                v157 = NewGlobalRef(v169);
                                                v169 = sub_46EF4360ED20(env, 56649, v157);
                                            }
                                            cH.e[30] = v169;
                                            if (((int)(NativeSupport.raw(56651, v168))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v168 = v159.intern();
                                                v161 = NewGlobalRef(v168);
                                                v168 = sub_46EF4360ED20(env, 56651, v161);
                                            }
                                            cH.e[31] = v168;
                                            if (((int)(NativeSupport.raw(56652, v167))) != 0) {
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
                                                v167 = v163.intern();
                                                v165 = NewGlobalRef(v167);
                                                v167 = sub_46EF4360ED20(env, 56652, v165);
                                            }
                                            cH.e[32] = v167;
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
                                    v66 = NativeSupport.newString(stack);
                                    v190 = v66.intern();
                                    v68 = NewGlobalRef(v190);
                                    v190 = sub_46EF4360ED20(env, 56624, v68);
                                    if (cH.f != 0) {
                                        // goto LABEL_55;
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

    // native EA: 0x46ef375639d0  ((JJ)Ljava/lang/Class;)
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

        v53 = cH.a(arg0);
        v54 = v53;
        if (cH.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= cH.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((cH.e[0] == 0) || (v15 = cH.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((cH.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (cH.class == 0) {
            // goto LABEL_41;
        }
        if (cH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (cH.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, cH.class, cH.f);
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
        if (cH.class == 0) {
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
        if (cH.class == 0) {
            // goto LABEL_41;
        }
        if (cH.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, cH.class, cH.e);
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

    // native EA: 0x46ef375641b0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37564630  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (cH.class == 0) {
            // goto LABEL_4;
        }
        if (cH.a == 0) {
            // goto LABEL_4;
        }
        v30 = cH.a(arg0);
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
                if (cH.class == 0) {
                    // goto LABEL_4;
                }
                if (cH.b == 0) {
                    // goto LABEL_4;
                }
                v30 = cH.b(v30);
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

    // native EA: 0x46ef37564a10  ((JJ)Ljava/lang/reflect/Field;)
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

        if (cH.class == 0) {
            // goto LABEL_4;
        }
        if (cH.a == 0) {
            // goto LABEL_4;
        }
        v150 = cH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cH.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (cH.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= cH.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (cH.e[0] != 0) {
            v16 = cH.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (cH.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (cH.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < cH.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (cH.f[0] != 0) {
                        v150 = cH.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (cH.f[0] != 0) {
                            v150 = cH.f[0].substring(v151);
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
                            if (cH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cH.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = cH.b(v150);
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
                            if (cH.f[0] != 0) {
                                v150 = cH.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (cH.f[0] != 0) {
                                    v150 = cH.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (cH.f[0] != 0) {
                                        v150 = cH.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = cH.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (cH.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = cH.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (cH.e == 0) {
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
                                                if (cH.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                cH.e[(int)v151] = v124;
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
                                                        if (cH.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (cH.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = cH.b(v150);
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
                                            if (cH.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cH.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56633, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 56633, v94);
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
                                                if (((int)(NativeSupport.raw(56636, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 56636, v148);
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
                                            if (cH.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cH.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = cH.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (cH.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (cH.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = cH.b(&0x282425B367626);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = cH.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (cH.class == 0) {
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
        v108 = cH.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (cH.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = cH.e[0].getKey();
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

    // native EA: 0x46ef37566a20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef375671a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (cH.class == 0) {
            // goto LABEL_4;
        }
        if (cH.a == 0) {
            // goto LABEL_4;
        }
        v37 = cH.a(arg0);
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
                if (cH.class == 0) {
                    // goto LABEL_4;
                }
                if (cH.b == 0) {
                    // goto LABEL_4;
                }
                v37 = cH.b(v37);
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

    // native EA: 0x46ef37567600  ((JJ)Ljava/lang/reflect/Method;)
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

        if (cH.class == 0) {
            // goto LABEL_4;
        }
        if (cH.a == 0) {
            // goto LABEL_4;
        }
        v315 = cH.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cH.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (cH.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= cH.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((cH.e[0] == 0) || (v16 = cH.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = cH.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (cH.e[0] != 0) {
                v315 = cH.e[0].getKey();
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
        if (cH.class == 0) {
            // goto LABEL_4;
        }
        if (cH.b == 0) {
            // goto LABEL_4;
        }
        v315 = cH.b(v315);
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
                if (cH.class == 0) {
                    // goto LABEL_4;
                }
                if (cH.b == 0) {
                    // goto LABEL_4;
                }
                v315 = cH.b(v315);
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
        if (cH.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (cH.a == 0) {
                // goto LABEL_4;
            }
            v315 = cH.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(56646, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 56646, v105);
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
                v315 = cH.b(&0x282425B367626);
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
                            if (cH.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cH.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = cH.b(v315);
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
                        if (cH.e == 0) {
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
                        if (cH.e == 0) {
                            // goto LABEL_289;
                        }
                        cH.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(56648, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 56648, v172);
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
                        if (((int)(NativeSupport.raw(56650, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 56650, v197);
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
                        if (cH.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cH.e[0].getName();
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
                        if (cH.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cH.e[0].getName();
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
                                if (((int)(NativeSupport.raw(56653, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 56653, v223);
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
                        if (cH.class == 0) {
                            // goto LABEL_4;
                        }
                        if (cH.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = cH.b(&0x282425B367626);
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
            if (cH.class == 0) {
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

    // native EA: 0x46ef3756ab20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 191) {
            if ((((int)v138) != 115) && (((int)v138) != 163)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 236) || (((int)v138) == 192)) {
            // label LABEL_11:
            if (cH.class == 0) {
                // goto LABEL_22;
            }
            if (cH.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (cH.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, cH.class, cH.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (cH.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, cH.class, cH.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (cH.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, cH.class, cH.a, arg4);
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
                        case 115:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 192:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 163:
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
        if (cH.class == 0) {
            // goto LABEL_22;
        }
        if (cH.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, cH.class, cH.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (cH.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, cH.class, cH.e);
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
        if (cH.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, cH.class, cH.a, arg4);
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
                                if (v138 == 117) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 199) {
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
        if (((int)(NativeSupport.raw(56662, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 56662, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(56663, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 56663, v110);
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
        if (((int)(NativeSupport.raw(56664, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 56664, v113);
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

    // native EA: 0x46ef3756c940  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = cH.a(arg0);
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

    // native EA: 0x46ef3756cfc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (cH.class == 0) {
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
        if (cH.class == 0) {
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
        if (((int)(NativeSupport.raw(56654, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 56654, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(56655, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 56655, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(56656, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 56656, v79);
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
            super.<init>(v86, cH.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3756e170  (()V)
    // lift confidence: low
    private static void _96aa749d76d88c4cca9541a3f86c332c() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            long v59;
            long v65;
            long v73;
            long v76;
            long v79;
            long v82;
            long v88;
            int v89;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            long v110;
            long v111;
            long v113;
            long v117;
            long v118;
            long v119;
            long v121;
            long v125;
            long v128;
            long v132;
            long v141;
            long v147;
            long v155;
            long v158;
            long v161;
            long v164;
            long v170;
            int v171;
            long v172;
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v196;
            byte v204;
            byte v205;
            byte v206;
            byte v214;
            byte v215;
            byte v216;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v240;
            int v241;
            long v243;
            int v244;
            Object[] v245 = new Object[4];
            Object[] v247 = new Object[4];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if ((Object.lookup()) == 0) {
            // goto LABEL_214;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.UK == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cH.class == 0) {
            // goto LABEL_4;
        }
        if (cH.b == 0) {
            // goto LABEL_4;
        }
        cH.b = odd.UK(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (cH.e == 0) {
            // goto LABEL_4;
        }
        cH.e = new Object[(int)33];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (cH.f == 0) {
            // goto LABEL_4;
        }
        cH.f = new String[(int)33];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cH.a == 0) {
            // goto LABEL_4;
        }
        cH.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cH.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = cH.b ^ 0x2B5E534BB6FB;
        if (((int)(NativeSupport.raw(56660, v224))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v224 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v224);
            v24 = sub_46EF4360ED20(env, 56660, v44);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(56661, v223))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v223 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v223);
            v29 = sub_46EF4360ED20(env, 56661, v47);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(cH.b);
            v196 = (int)(((int)(v35 >>> 32)) >>> 32);
            v226 = (byte)v35;
            v196 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_217:
                // label LABEL_215:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v196);
            while (1) {
                v196 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_217;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v196);
                if (0 >= 0xFF) {
                    v243 = Cipher.getInstance(v24);
                    v244 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v244;
                } else {
                    v49 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v59 = new IvParameterSpec();
                    if (v59 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v59 == 0) {
                        break;
                    }
                    super.<init>(new byte[8]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v243 == 0) {
                        break;
                    }
                    v243.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v59);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v65 = new byte[8];
                    if (v65 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_217;
                    }
                    v216 = (int)(SHIBYTE(0xC44925048DA4319B));
                    NativeSupport.setByteArrayRegion(v65, (int)0, 1, v216, Cipher.class);
                    if (((int)1) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_217;
                    }
                    v215 = (int)(SBYTE6(0xC44925048DA4319B));
                    NativeSupport.setByteArrayRegion(v65, (int)1, 1, v215);
                    if (((int)2) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_217;
                    }
                    v214 = (int)(SBYTE5(0xC44925048DA4319B));
                    NativeSupport.setByteArrayRegion(v65, (int)2, 1, v214);
                    v73 = (int)(0xC44925048DA4319B >>> 32);
                    v73 = SBYTE4(0xC44925048DA4319B);
                    if (((int)3) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)3, 1, v73);
                    v76 = 0xC44925048DA4319B >> 24;
                    v76 = SBYTE3(0xC44925048DA4319B);
                    if (((int)4) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)4, 1, v76);
                    v79 = 0xC44925048DA4319B >> 16;
                    v79 = SBYTE2(0xC44925048DA4319B);
                    if (((int)5) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)5, 1, v79);
                    v82 = 0xC44925048DA4319B >> 8;
                    v82 = SBYTE1(0xC44925048DA4319B);
                    if (((int)6) >= v65.length) {
                        // goto LABEL_217;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)6, 1, v82);
                    if ((((int)7) >= v65.length) || (((int)7) < 0)) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v65, (int)7, 1, &0xC44925048DA4319B);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v28 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v88 = v28.doFinal(v65);
                    if ((v28.doFinal(v65)) == 0) {
                        break;
                    }
                    v89 = v28.doFinal(v65).length;
                    if (((int)0) >= v89) {
                        // goto LABEL_217;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_217;
                    }
                    v90 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v90, 2);
                    if (((int)1) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_217;
                    }
                    v92 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v92, 2);
                    if (((int)2) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_217;
                    }
                    v94 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v94, 2);
                    if (((int)3) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_217;
                    }
                    v96 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v96, 2);
                    if (((int)4) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_217;
                    }
                    v98 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v98, 2);
                    if (((int)5) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_217;
                    }
                    v100 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v100, 2);
                    if (((int)6) >= v88.length) {
                        // goto LABEL_217;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_217;
                    }
                    v102 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v102, 2);
                    if ((((int)7) >= v88.length) || (((int)7) < 0)) {
                        // goto LABEL_217;
                    }
                    v104 = GetPrimitiveArrayCritical(v88, 0);
                    ReleasePrimitiveArrayCritical(v88, v104, 2);
                    if (v49 == 255) {
                    } else {
                        v105 = v49 + 1;
                    }
                    if (cH.class == 0) {
                        // goto LABEL_4;
                    }
                    if (cH.c == 0) {
                        // goto LABEL_4;
                    }
                    cH.c = 0xC44925048DA4319B;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(56665, v222))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v111 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v222 = v111.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v113 = NewGlobalRef(v222);
                        v110 = sub_46EF4360ED20(env, 56665, v113);
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Cipher.getInstance == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v117 = Cipher.getInstance(v110);
                    if (((int)(NativeSupport.raw(56666, v221))) != 0) {
                    } else {
                        __rdtsc();
                        v119 = NativeSupport.newString(&4522052);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v221 = v119.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v121 = NewGlobalRef(v221);
                        v118 = sub_46EF4360ED20(env, 56666, v121);
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.getInstance == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v125 = new byte[8];
                    if (v125 == 0) {
                        // goto LABEL_4;
                    }
                    v196 = __PAIR64__((int)(v35 >>> 32), v226);
                    if ((((int)0) >= v125.length) || (((int)0) < 0)) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v125, (int)0, 1, v196);
                    while (1) {
                        v132 = ((long)(v23 << 8)) >> 56;
                        v196 = (int)(((int)(v132 >>> 32)) >>> 32);
                        v196 = (byte)v132;
                        if (v125 == 0) {
                            // goto LABEL_214;
                        }
                        if ((((int)1) >= v125.length) || (((int)1) < 0)) {
                            // goto LABEL_217;
                        }
                        NativeSupport.setByteArrayRegion(v125, (int)1, 1, v196);
                        if (v105 >= 0xFF) {
                            v240 = Cipher.getInstance(v110);
                            v241 = SecretKeyFactory.getInstance(v118);
                            SecretKeyFactory.getInstance(v118) = v241;
                        } else {
                            ++v105;
                        }
                        v128 = 8 + 8;
                        v225 = 0;
                        if (v128 == 64) {
                            if (DESKeySpec.class == 0) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v125 == 0) {
                                // goto LABEL_214;
                            }
                            super.<init>(v125);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (SecretKeyFactory.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.generateSecret == 0) {
                                // goto LABEL_4;
                            }
                            if ((SecretKeyFactory.getInstance(v118)) == 0) {
                                // goto LABEL_214;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            v141 = new IvParameterSpec();
                            if (v141 == 0) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (IvParameterSpec.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self. >= init>) {
                                // goto LABEL_4;
                            }
                            if (v141 == 0) {
                                // goto LABEL_214;
                            }
                            super.<init>(new byte[8]);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Cipher.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.init == 0) {
                                // goto LABEL_4;
                            }
                            if (v240 == 0) {
                                // goto LABEL_214;
                            }
                            v240.init(2, SecretKeyFactory.getInstance(v118).generateSecret(v125), v141);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v147 = new byte[8];
                            if (v147 == 0) {
                                // goto LABEL_4;
                            }
                            if (((int)0) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_217;
                            }
                            v206 = (int)(SHIBYTE(0x4F63E9AEB822118D));
                            NativeSupport.setByteArrayRegion(v147, (int)0, 1, v206, Cipher.class);
                            if (((int)1) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_217;
                            }
                            v205 = (int)(SBYTE6(0x4F63E9AEB822118D));
                            NativeSupport.setByteArrayRegion(v147, (int)1, 1, v205);
                            if (((int)2) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_217;
                            }
                            v204 = (int)(SBYTE5(0x4F63E9AEB822118D));
                            NativeSupport.setByteArrayRegion(v147, (int)2, 1, v204);
                            v155 = (int)(0x4F63E9AEB822118D >>> 32);
                            v155 = SBYTE4(0x4F63E9AEB822118D);
                            if (((int)3) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)3, 1, v155);
                            v158 = 0x4F63E9AEB822118D >> 24;
                            v158 = SBYTE3(0x4F63E9AEB822118D);
                            if (((int)4) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)4, 1, v158);
                            v161 = 0x4F63E9AEB822118D >> 16;
                            v161 = SBYTE2(0x4F63E9AEB822118D);
                            if (((int)5) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)5, 1, v161);
                            v164 = 0x4F63E9AEB822118D >> 8;
                            v164 = SBYTE1(0x4F63E9AEB822118D);
                            if (((int)6) >= v147.length) {
                                // goto LABEL_217;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)6, 1, v164);
                            if ((((int)7) >= v147.length) || (((int)7) < 0)) {
                                // goto LABEL_217;
                            }
                            NativeSupport.setByteArrayRegion(v147, (int)7, 1, &0x4F63E9AEB822118D);
                            if (Cipher.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.doFinal == 0) {
                                // goto LABEL_4;
                            }
                            if (v117 == 0) {
                                // goto LABEL_214;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v170 = v117.doFinal(v147);
                            if ((v117.doFinal(v147)) == 0) {
                                // goto LABEL_214;
                            }
                            v171 = v117.doFinal(v147).length;
                            if ((((int)0) < v171) && (((int)0) >= 0)) {
                                v172 = GetPrimitiveArrayCritical(v170, 0);
                                ReleasePrimitiveArrayCritical(v170, v172, 2);
                                if ((((int)1) < v170.length) && (((int)1) >= 0)) {
                                    v174 = GetPrimitiveArrayCritical(v170, 0);
                                    ReleasePrimitiveArrayCritical(v170, v174, 2);
                                    if ((((int)2) < v170.length) && (((int)2) >= 0)) {
                                        v176 = GetPrimitiveArrayCritical(v170, 0);
                                        ReleasePrimitiveArrayCritical(v170, v176, 2);
                                        if ((((int)3) < v170.length) && (((int)3) >= 0)) {
                                            v178 = GetPrimitiveArrayCritical(v170, 0);
                                            ReleasePrimitiveArrayCritical(v170, v178, 2);
                                            if ((((int)4) < v170.length) && (((int)4) >= 0)) {
                                                v180 = GetPrimitiveArrayCritical(v170, 0);
                                                ReleasePrimitiveArrayCritical(v170, v180, 2);
                                                if ((((int)5) < v170.length) && (((int)5) >= 0)) {
                                                    v182 = GetPrimitiveArrayCritical(v170, 0);
                                                    ReleasePrimitiveArrayCritical(v170, v182, 2);
                                                    if ((((int)6) < v170.length) && (((int)6) >= 0)) {
                                                        v184 = GetPrimitiveArrayCritical(v170, 0);
                                                        ReleasePrimitiveArrayCritical(v170, v184, 2);
                                                        if ((((int)7) < v170.length) && (((int)7) >= 0)) {
                                                            v186 = GetPrimitiveArrayCritical(v170, 0);
                                                            ReleasePrimitiveArrayCritical(v170, v186, 2);
                                                            if (((int)(v225 - 255)) <= 0xFFFFFEFF) {
                                                            }
                                                            cH.d = 0x4F63E9AEB822118D;
                                                            // goto LABEL_4;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_217;
                        }
                    }
                }
            }
            // label LABEL_214:
            // goto LABEL_215;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
