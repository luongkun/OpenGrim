package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/k7
public class k7 extends Record {

    private List wH; // Ljava/util/List;
    private CharSequence B2; // Ljava/lang/CharSequence;
    private xC S1; // La/xC;
    private AY Qi; // La/AY;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public k7(List arg0, CharSequence arg1, xC arg2, AY arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b93ae60  ((Ljava/util/List;Ljava/lang/CharSequence;La/xC;)La/k7;)
    // lift confidence: low
    public static k7 Z(List arg0, CharSequence arg1, xC arg2) {
        Object[] stack = new Object[256];
            long v9;
            long v24;

        v9 = new k7();
        if (v9 != 0) {
            v24 = Objects.requireNonNull(arg2);
            if ((v24 instanceof xC) == 0) {
                // label LABEL_14:
                return null;
            }
            if (v9 != 0) {
                super.<init>(arg0, arg1, stack[2], stack[3]);
                return null;
            }
            // goto LABEL_14;
        }
    }

    // native EA: 0x46ef3b93b0b0  ((Ljava/util/List;Ljava/lang/CharSequence;La/AY;)La/k7;)
    // lift confidence: low
    public static k7 z(List arg0, CharSequence arg1, AY arg2) {
        Object[] stack = new Object[256];
            long v9;
            byte v14;

        v9 = new k7();
        if (v9 != 0) {
            v14 = Objects.requireNonNull(arg2, 0) instanceof AY;
            if (v14 == 0) {
                // label LABEL_14:
                return null;
            }
            if (v9 != 0) {
                super.<init>(arg0, arg1, 0, stack[3]);
                return null;
            }
            // goto LABEL_14;
        }
    }

    // native EA: 0x46ef3b93b300  ((Ljava/util/Collection;)Ljava/util/List;)
    // lift confidence: low
    public static List A(Collection arg0) {
            long v8;
            long v11;
            long v21;
            long v23;
            long v30;
            long v34;
            long v43;
            long v45;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v65;
            long v67;
            long v74;
            long v78;
            long v87;
            long v89;
            long v95;
            long v97;
            long v102;
            long v103;
            long v107;
            long v123;
            long v125;
            long v132;
            long v136;
            long v145;
            long v147;
            long v153;
            long v155;
            long v160;
            long v161;
            long v165;
            int v169;
            long v184;
            long v185;
            long v186;
            long v191;
            long v197;

        if (k7.class == 0) {
            // goto LABEL_4;
        }
        if (k7.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = k7.a ^ 0x952ED5257E7;
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v11 = new ArrayList();
        if (v11 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v11 == 0) {
            // goto LABEL_175;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_175:
            // label LABEL_176:
            // goto LABEL_4;
        }
        v185 = arg0.iterator();
        do {
            if (self.hasNext == 0) {
                break;
            }
            if (v185 == 0) {
                // goto LABEL_175;
            }
            v185 = (int)(v185.hasNext());
            if (NativeSupport.hasException()) {
                break;
            }
            if (((int)v185) == 0) {
                if (0 != 0) {
                    PopLocalFrame(v11);
                }
                return null;
            }
            if (self.next == 0) {
                break;
            }
            if (v185 == 0) {
                // goto LABEL_175;
            }
            v185 = v185.next();
            if (NativeSupport.hasException()) {
                break;
            }
            if (xC.class == 0) {
                break;
            }
            if ((v185 instanceof xC) == 0) {
                // goto LABEL_176;
            }
            if (((int)(NativeSupport.raw(32315, v184))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v21 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v23 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v23[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v23[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v23[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v30 = MethodType.methodType();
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
                v191 = v21.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v34 = new Class[3];
                if (Object.class == 0) {
                    break;
                }
                v34[0] = Object.class;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v34[1] = Long.TYPE;
                v34[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v43 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v45 = new Object[3];
                v45[0] = v21;
                v45[1] = "\u00fb";
                v45[2] = v43;
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v184 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v184 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v51 = NewGlobalRef(v184);
                v184 = sub_46EF4360ED20(env, 32315, v51);
            }
            if (Object.class == 0) {
                break;
            }
            v53 = new Object[3];
            v53[0] = v185;
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v58 = Long.valueOf();
            v53[1] = v58;
            if (NativeSupport.hasException()) {
                break;
            }
            v59 = Long.valueOf();
            v53[2] = v59;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v63 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (v63 != 0) {
                if (((int)(NativeSupport.raw(32316, v184))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v65 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v67 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v67[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v67[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v67[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v74 = MethodType.methodType();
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
                    v191 = v65.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v78 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v78[0] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v78[1] = Long.TYPE;
                    v78[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v87 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v89 = new Object[3];
                    v89[0] = v65;
                    v89[1] = "\u00d8";
                    v89[2] = v87;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v184 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v184 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v95 = NewGlobalRef(v184);
                    v184 = sub_46EF4360ED20(env, 32316, v95);
                }
                if (Object.class == 0) {
                    break;
                }
                v97 = new Object[3];
                v97[0] = v63;
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v102 = Long.valueOf();
                v97[1] = v102;
                if (NativeSupport.hasException()) {
                    break;
                }
                v103 = Long.valueOf();
                v97[2] = v103;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v107 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                if (xC.class == 0) {
                    break;
                }
                if (self.s == 0) {
                    break;
                }
                if (v185 == 0) {
                    // goto LABEL_175;
                }
                v185 = v185.s();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (v185 != 0) {
                    if (zO.class == 0) {
                        break;
                    }
                    if (self.I == 0) {
                        break;
                    }
                    if (v185 == 0) {
                        // goto LABEL_175;
                    }
                    v185 = v185.I();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (List.class == 0) {
                        break;
                    }
                } else {
                    if (List.class == 0) {
                        break;
                    }
                }
                if (List.of == 0) {
                    break;
                }
                v185 = List.of(v107);
                if (NativeSupport.hasException()) {
                    break;
                }
                if (k7.class == 0) {
                    break;
                }
                if (k7.Z == 0) {
                    break;
                }
                v186 = k7.Z(v185);
                if (NativeSupport.hasException()) {
                    break;
                }
                if (List.class == 0) {
                    break;
                }
                if (self.add == 0) {
                    break;
                }
                if (v11 == 0) {
                    // goto LABEL_175;
                }
                v185 = v11.add(v186);
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)(NativeSupport.raw(32318, v184))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v123 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v125 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v125[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v125[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v125[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v132 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    if (self.findStatic == 0) {
                        break;
                    }
                    v197 = v123.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v136 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v136[0] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v136[1] = Long.TYPE;
                    v136[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v145 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v147 = new Object[3];
                    v147[0] = v123;
                    v147[1] = "\u00fb";
                    v147[2] = v145;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v184 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v184 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v153 = NewGlobalRef(v184);
                    v184 = sub_46EF4360ED20(env, 32318, v153);
                }
                if (Object.class == 0) {
                    break;
                }
                v155 = new Object[3];
                v155[0] = v185;
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v160 = Long.valueOf();
                v155[1] = v160;
                if (NativeSupport.hasException()) {
                    break;
                }
                v161 = Long.valueOf();
                v155[2] = v161;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v165 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                if (k7.class == 0) {
                    break;
                }
                if (k7.n == 0) {
                    break;
                }
                k7.n(v185);
                if (NativeSupport.hasException()) {
                    break;
                }
                if (0 >= 0xFF) {
                    // goto LABEL_172;
                }
            } else {
                if (0 >= 0xFF) {
                    // label LABEL_172:
                    // goto LABEL_173;
                }
            }
            v169 = 0 + 1;
            // label LABEL_173:
        } while (Iterator.class != 0);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b93d820  ((Ljava/util/List;Ljava/util/List;Ljava/util/List;)V)
    // lift confidence: low
    private static void n(List arg0, List arg1, List arg2) {
            long v19;
            long v21;
            long v28;
            long v32;
            long v41;
            long v43;
            long v49;
            long v51;
            long v56;
            long v57;
            long v61;
            long v63;
            long v65;
            long v72;
            long v76;
            long v85;
            long v87;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v106;
            long v107;
            long v109;
            long v115;
            long v120;
            long v122;
            long v129;
            long v133;
            long v142;
            long v144;
            long v150;
            long v152;
            long v157;
            long v158;
            long v162;
            long v170;
            long v172;
            long v179;
            long v183;
            long v192;
            long v194;
            long v200;
            long v202;
            long v207;
            long v208;
            long v212;
            long v214;
            long v216;
            long v224;
            long v231;
            long v240;
            long v242;
            long v246;
            long v248;
            long v253;
            long v254;
            long v258;
            int v264;
            long v284;
            long v285;
            long v286;
            long v291;
            long v294;
            long v299;

        v291 = k7.a ^ 0x424CAB932810;
        if (arg1 != 0) {
            v285 = arg1.iterator();
            do {
                if (self.hasNext == 0) {
                    break;
                }
                if (v285 == 0) {
                    // goto LABEL_256;
                }
                v285 = (int)(v285.hasNext());
                if (NativeSupport.hasException()) {
                    break;
                }
                if (((int)v285) == 0) {
                    break;
                }
                if (self.next == 0) {
                    break;
                }
                if (v285 == 0) {
                    // goto LABEL_256;
                }
                v285 = v285.next();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (AY.class == 0) {
                    break;
                }
                if ((v285 instanceof AY) == 0) {
                    // goto LABEL_259;
                }
                if (((int)(NativeSupport.raw(32320, v284))) == 0) {
                    if (Object.class == 0) {
                        break;
                    }
                    if (lookup == 0) {
                        break;
                    }
                    v19 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v21 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        break;
                    }
                    v21[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        break;
                    }
                    v21[1] = String.class;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v21[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        break;
                    }
                    v28 = MethodType.methodType();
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
                    v19.findStatic();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    break;
                    if (Class.class == 0) {
                        break;
                    }
                    v32 = new Class[3];
                    if (Object.class == 0) {
                        break;
                    }
                    v32[0] = Object.class;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.TYPE == 0) {
                        break;
                    }
                    v32[1] = Long.TYPE;
                    v32[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        break;
                    }
                    v41 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v43 = new Object[3];
                    v43[0] = v19;
                    v43[1] = "\u00fb";
                    v43[2] = v41;
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        break;
                    }
                    v284 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        break;
                    }
                    v284 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v49 = NewGlobalRef(v284);
                    v284 = sub_46EF4360ED20(env, 32320, v49);
                }
                if (Object.class == 0) {
                    break;
                }
                v51 = new Object[3];
                v51[0] = v285;
                if (Long.class == 0) {
                    break;
                }
                if (Long.valueOf == 0) {
                    break;
                }
                v56 = Long.valueOf();
                v51[1] = v56;
                if (NativeSupport.hasException()) {
                    break;
                }
                v57 = Long.valueOf();
                v51[2] = v57;
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeSpread == 0) {
                    break;
                }
                v61 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                if (v61 != 0) {
                    if (((int)(NativeSupport.raw(32322, v284))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v63 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v65 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v65[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v65[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v65[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v72 = MethodType.methodType();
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
                        v63.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v76 = new Class[3];
                        if (Object.class == 0) {
                            break;
                        }
                        v76[0] = Object.class;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v76[1] = Long.TYPE;
                        v76[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v85 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v87 = new Object[3];
                        v87[0] = v63;
                        v87[1] = "\u00d8";
                        v87[2] = v85;
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v284 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v284 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v93 = NewGlobalRef(v284);
                        v284 = sub_46EF4360ED20(env, 32322, v93);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v95 = new Object[3];
                    v95[0] = v61;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v100 = Long.valueOf();
                    v95[1] = v100;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v101 = Long.valueOf();
                    v95[2] = v101;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v105 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                } else {
                    if (((int)(NativeSupport.raw(32321, v294))) != 0) {
                    } else {
                        v107 = NativeSupport.newString(0);
                        if (String.class == 0) {
                            break;
                        }
                        if (self.intern == 0) {
                            break;
                        }
                        v294 = v107.intern();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v109 = NewGlobalRef(v294);
                        v106 = sub_46EF4360ED20(env, 32321, v109);
                    }
                }
                if (AI.class == 0) {
                    break;
                }
                if ((v285 != 0) && (, (v285 instanceof AI) != 0)) {
                    if ((v285 instanceof AI) == 0) {
                        // label LABEL_259:
                        // goto LABEL_257;
                    }
                    if (ArrayList.class == 0) {
                        break;
                    }
                    v115 = new ArrayList();
                    if (v115 == 0) {
                        break;
                    }
                    if (self. >= init>) {
                        break;
                    }
                    if (v115 == 0) {
                        // goto LABEL_256;
                    }
                    super.<init>(arg0);
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (List.class == 0) {
                        break;
                    }
                    if (self.add == 0) {
                        break;
                    }
                    if (v115 == 0) {
                        // goto LABEL_256;
                    }
                    v285 = v115.add(v106);
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (((int)(NativeSupport.raw(32324, v284))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v120 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v122 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v122[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v122[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v122[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v129 = MethodType.methodType();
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
                        v120.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v133 = new Class[3];
                        if (Object.class == 0) {
                            break;
                        }
                        v133[0] = Object.class;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v133[1] = Long.TYPE;
                        v133[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v142 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v144 = new Object[3];
                        v144[0] = v120;
                        v144[1] = "\u00fb";
                        v144[2] = v142;
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v284 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v284 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v150 = NewGlobalRef(v284);
                        v284 = sub_46EF4360ED20(env, 32324, v150);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v152 = new Object[3];
                    v152[0] = v285;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v157 = Long.valueOf();
                    v152[1] = v157;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v158 = Long.valueOf();
                    v152[2] = v158;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v162 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (k7.class == 0) {
                        break;
                    }
                    if (k7.n == 0) {
                        break;
                    }
                    k7.n(v115);
                } else {
                    if (Gs.class == 0) {
                        break;
                    }
                    if (Gs.i == 0) {
                        break;
                    }
                    v285 = Gs.i(v285);
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (v285 == 0) {
                        // goto LABEL_251;
                    }
                    if (((int)(NativeSupport.raw(32326, v284))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v170 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v172 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v172[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v172[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v172[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v179 = MethodType.methodType();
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
                        v170.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v183 = new Class[3];
                        if (Object.class == 0) {
                            break;
                        }
                        v183[0] = Object.class;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v183[1] = Long.TYPE;
                        v183[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v192 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v194 = new Object[3];
                        v194[0] = v170;
                        v194[1] = "\u00fb";
                        v194[2] = v192;
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v284 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v284 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v200 = NewGlobalRef(v284);
                        v284 = sub_46EF4360ED20(env, 32326, v200);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v202 = new Object[3];
                    v202[0] = v285;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v207 = Long.valueOf();
                    v202[1] = v207;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v208 = Long.valueOf();
                    v202[2] = v208;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v212 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (((int)(NativeSupport.raw(32328, v284))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v214 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v216 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v216[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v216[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v216[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v224 = MethodType.methodType();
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
                        v299 = v214.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Boolean.class == 0) {
                            break;
                        }
                        if (Boolean.TYPE == 0) {
                            break;
                        }
                        if (Class.class == 0) {
                            break;
                        }
                        v231 = new Class[3];
                        if (Object.class == 0) {
                            break;
                        }
                        v231[0] = Object.class;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v231[1] = Long.TYPE;
                        v231[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v240 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v242 = new Object[3];
                        v242[0] = v214;
                        v242[1] = "\u00fb";
                        v242[2] = v240;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v284 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v284 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v246 = NewGlobalRef(v284);
                        v284 = sub_46EF4360ED20(env, 32328, v246);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v248 = new Object[3];
                    v248[0] = v212;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v253 = Long.valueOf();
                    v248[1] = v253;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v254 = Long.valueOf();
                    v248[2] = v254;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v258 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Boolean.class == 0) {
                        break;
                    }
                    if (self.booleanValue == 0) {
                        break;
                    }
                    v285 = (int)(v258.booleanValue());
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (((int)v285) == 0) {
                        // goto LABEL_251;
                    }
                    if (k7.class == 0) {
                        break;
                    }
                    if (k7.z == 0) {
                        break;
                    }
                    v286 = k7.z(arg0);
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (List.class == 0) {
                        break;
                    }
                    if (self.add == 0) {
                        break;
                    }
                    if (arg2 == 0) {
                        // goto LABEL_256;
                    }
                    v285 = arg2.add(v286);
                }
                if (NativeSupport.hasException()) {
                    break;
                }
                // label LABEL_251:
                if (0 >= 0xFF) {
                } else {
                    v264 = 0 + 1;
                }
            } while (Iterator.class != 0);
        } else {
            // label LABEL_256:
            // label LABEL_257:
        }
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b940e60  (()Ljava/util/List;)
    // lift confidence: medium
     List wf() {
            long v7;
            boolean v10;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v50;
            long v52;
            long v59;
            long v64;
            long v67;
            long v76;
            long v78;
            long v84;
            long v86;
            long v88;
            long v95;
            long v100;
            long v103;
            long v112;
            long v114;
            long v118;
            long v125;
            long v126;

        v7 = k7.a ^ 0x47751929B1CB;
        v10 = self.S1 == 0;
        if (v10) {
            v126 = Objects.requireNonNull(self.Qi);
            if ((v126 instanceof AY) == 0) {
                // label LABEL_55:
                return null;
            }
            if (((int)(NativeSupport.raw(32331, v125))) == 0) {
                v50 = Object.lookup();
                return null;
                v52 = new Class[3];
                v52[0] = MethodHandles.Lookup.class;
                v52[1] = String.class;
                v52[2] = MethodType.class;
                v59 = MethodType.methodType();
                return null;
                v50.findStatic();
                return null;
                v64 = new Class[3];
                v67 = env;
                NativeSupport.raw(a1, v64, 0, Object.class);
                v64[1] = Long.TYPE;
                v64[2] = Long.TYPE;
                v76 = MethodType.methodType();
                v78 = new Object[3];
                v78[0] = v50;
                v78[1] = "\u00fb";
                v78[2] = v76;
                v125 = InternalUtil.invokeMethodHandle();
                v125 = InternalUtil.spreadOf();
                v84 = NewGlobalRef(v125);
                v125 = sub_46EF4360ED20(a1, 32331, v84);
            }
            v20 = new Object[3];
            v20[0] = v126;
            v25 = Long.valueOf();
            v20[1] = v25;
            v26 = Long.valueOf();
            v20[2] = v26;
            v30 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(32332, v125))) == 0) {
                v86 = Object.lookup();
                return null;
                v88 = new Class[3];
                v88[0] = MethodHandles.Lookup.class;
                v88[1] = String.class;
                v88[2] = MethodType.class;
                v95 = MethodType.methodType();
                return null;
                v86.findStatic();
                return null;
                v100 = new Class[3];
                v103 = env;
                NativeSupport.raw(a1, v100, 0, Object.class);
                v100[1] = Long.TYPE;
                v100[2] = Long.TYPE;
                v112 = MethodType.methodType();
                v114 = new Object[3];
                v114[0] = v86;
                v114[1] = "\u00fb";
                v114[2] = v112;
                v125 = InternalUtil.invokeMethodHandle();
                v125 = InternalUtil.spreadOf();
                v118 = NewGlobalRef(v125);
                v125 = sub_46EF4360ED20(a1, 32332, v118);
            }
            v32 = new Object[3];
            v32[0] = v30;
            v37 = Long.valueOf();
            v32[1] = v37;
            v38 = Long.valueOf();
            v32[2] = v38;
            v42 = InternalUtil.invokeSpread();
            // goto LABEL_15;
        } else {
            if (self == 0) {
            }
            if (v42.S1 != 0) {
                v126 = v42.S1.A();
                // label LABEL_15:
                return null;
            }
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3b942410  ((La/cS;)La/v4;)
    // lift confidence: low
     v4 m(cS arg0) {
            long v9;
            boolean v12;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v52;
            long v53;
            long v57;
            long v59;
            long v64;
            long v65;
            long v73;
            long v75;
            long v82;
            long v87;
            long v90;
            long v98;
            long v100;
            long v106;
            long v108;
            long v110;
            long v116;
            long v124;
            long v127;
            long v136;
            long v138;
            long v142;
            long v144;
            long v146;
            long v152;
            long v157;
            long v160;
            long v168;
            long v170;
            long v174;
            long v176;
            long v178;
            long v185;
            long v190;
            long v200;
            long v202;
            long v206;
            long v210;
            long v221;
            long v222;
            long v228;

        v9 = k7.a ^ 0x5C5506500274;
        v12 = self.S1 == 0;
        if (v12) {
            v222 = Objects.requireNonNull(self.Qi);
            if ((v222 instanceof AY) == 0) {
                // label LABEL_75:
                return null;
            }
            if (((int)(NativeSupport.raw(32333, v221))) == 0) {
                v73 = Object.lookup();
                return null;
                v75 = new Class[3];
                v75[0] = MethodHandles.Lookup.class;
                v75[1] = String.class;
                v75[2] = MethodType.class;
                v82 = MethodType.methodType();
                return null;
                v73.findStatic();
                return null;
                v87 = new Class[3];
                v90 = env;
                NativeSupport.raw(a1, v87, 0, Object.class);
                v87[1] = Long.TYPE;
                v87[2] = Long.TYPE;
                v98 = MethodType.methodType();
                v100 = new Object[3];
                v100[0] = v73;
                v100[1] = "\u00fb";
                v100[2] = v98;
                v221 = InternalUtil.invokeMethodHandle();
                v221 = InternalUtil.spreadOf();
                v106 = NewGlobalRef(v221);
                v221 = sub_46EF4360ED20(a1, 32333, v106);
            }
            v22 = new Object[3];
            v22[0] = v222;
            v27 = Long.valueOf();
            v22[1] = v27;
            v28 = Long.valueOf();
            v22[2] = v28;
            v32 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(32334, v221))) == 0) {
                v108 = Object.lookup();
                return null;
                v110 = new Class[3];
                v110[0] = MethodHandles.Lookup.class;
                v110[1] = String.class;
                v110[2] = MethodType.class;
                v116 = MethodType.methodType();
                return null;
                v108.findStatic();
                v124 = new Class[3];
                v127 = env;
                NativeSupport.raw(a1, v124, 0, Object.class);
                v124[1] = Long.TYPE;
                v124[2] = Long.TYPE;
                v136 = MethodType.methodType();
                v138 = new Object[3];
                v138[0] = v108;
                v138[1] = "\u00fb";
                v138[2] = v136;
                v221 = InternalUtil.invokeMethodHandle();
                v221 = InternalUtil.spreadOf();
                v142 = NewGlobalRef(v221);
                v221 = sub_46EF4360ED20(a1, 32334, v142);
            }
            v34 = new Object[3];
            v34[0] = v32;
            v39 = Long.valueOf();
            v34[1] = v39;
            v40 = Long.valueOf();
            v34[2] = v40;
            v44 = InternalUtil.invokeSpread();
            v222 = (int)(v44.booleanValue());
            if (((int)(NativeSupport.raw(32335, v221))) == 0) {
                v144 = Object.lookup();
                return null;
                v146 = new Class[3];
                v146[0] = MethodHandles.Lookup.class;
                v146[1] = String.class;
                v146[2] = MethodType.class;
                v152 = MethodType.methodType();
                return null;
                v144.findStatic();
                return null;
                v157 = new Class[3];
                v160 = env;
                NativeSupport.raw(a1, v157, 0, Object.class);
                v157[1] = Long.TYPE;
                v157[2] = Long.TYPE;
                v168 = MethodType.methodType();
                v170 = new Object[3];
                v170[0] = v144;
                v170[1] = "\u00fb";
                v170[2] = v168;
                v221 = InternalUtil.invokeMethodHandle();
                v221 = InternalUtil.spreadOf();
                v174 = NewGlobalRef(v221);
                v221 = sub_46EF4360ED20(a1, 32335, v174);
            }
            v47 = new Object[3];
            v47[0] = v222;
            v52 = Long.valueOf();
            v47[1] = v52;
            v53 = Long.valueOf();
            v47[2] = v53;
            v57 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(32337, v221))) == 0) {
                v176 = Object.lookup();
                return null;
                v178 = new Class[3];
                v178[0] = MethodHandles.Lookup.class;
                v178[1] = String.class;
                v178[2] = MethodType.class;
                v185 = MethodType.methodType();
                return null;
                v228 = v176.findStatic();
                return null;
                v190 = new Class[4];
                v190[0] = Object.class;
                v190[1] = Object.class;
                v190[2] = Long.TYPE;
                v190[3] = Long.TYPE;
                v200 = MethodType.methodType();
                v202 = new Object[3];
                v202[0] = v176;
                v202[1] = "\u00fb";
                v202[2] = v200;
                v221 = InternalUtil.invokeMethodHandle();
                v221 = InternalUtil.spreadOf();
                v206 = NewGlobalRef(v221);
                v221 = sub_46EF4360ED20(a1, 32337, v206);
            }
            v59 = new Object[4];
            v59[0] = v57;
            v59[1] = arg0;
            v64 = Long.valueOf();
            v59[2] = v64;
            v65 = Long.valueOf();
            v59[3] = v65;
            v210 = InternalUtil.invokeSpread();
            // goto LABEL_15;
        } else {
            if (self == 0) {
            }
            if (v210.S1 != 0) {
                v222 = v210.S1.E();
                // label LABEL_15:
                return null;
            }
            // goto LABEL_75;
        }
    }

    // native EA: 0x46ef3b944bf0  ((La/v4;)V)
    // lift confidence: low
     void A(v4 arg0) {
            long v10;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v44;
            long v45;
            long v57;
            long v59;
            long v62;
            long v67;
            long v73;
            long v76;
            long v84;
            long v86;
            long v92;
            long v95;
            long v98;
            long v103;
            long v109;
            long v112;
            long v121;
            long v123;
            long v127;
            long v134;
            long v136;
            long v137;

        v10 = k7.a ^ 0x487CB435666;
        if (self == 0) {
        }
        if (self.S1 != 0) {
            if ((arg0 instanceof vS) != 0) {
                if ((arg0 instanceof vS) != 0) {
                    if (self.S1 != 0) {
                        self.S1.D(arg0);
                        // label LABEL_19:
                        return;
                    }
                    // goto LABEL_58;
                    return;
                }
                // label LABEL_57:
                // label LABEL_58:
                return;
            }
        }
        if (self == 0) {
        }
        if (self.Qi == 0) {
            return;
        }
        if ((arg0 instanceof vB) == 0) {
            return;
        }
        if ((arg0 instanceof vB) == 0) {
            // goto LABEL_57;
        }
        if (((int)(NativeSupport.raw(32336, v134))) == 0) {
            v57 = Object.lookup();
            return;
            v59 = new Class[3];
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v67 = MethodType.methodType();
            v57.findStatic();
            return;
            v73 = new Class[3];
            v76 = env;
            NativeSupport.raw(a1, v73, 0, Object.class);
            v73[1] = Long.TYPE;
            v73[2] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v57;
            v86[1] = "\u00fb";
            v86[2] = v84;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 32336, v92);
        }
        v27 = new Object[3];
        v27[0] = self.Qi;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(32338, v134))) == 0) {
            v136 = Object.lookup();
            return;
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v103 = MethodType.methodType();
            return;
            v137 = v136.findStatic();
            v109 = new Class[4];
            v109[0] = Object.class;
            v112 = env;
            NativeSupport.raw(a1, v109, 1, Object.class);
            v109[2] = Long.TYPE;
            v109[3] = Long.TYPE;
            v121 = MethodType.methodType();
            v123 = new Object[3];
            v123[0] = v136;
            v123[1] = "\u00fb";
            v123[2] = v121;
            v134 = InternalUtil.invokeMethodHandle();
            v134 = InternalUtil.spreadOf();
            v127 = NewGlobalRef(v134);
            v134 = sub_46EF4360ED20(a1, 32338, v127);
        }
        v39 = new Object[4];
        v39[0] = v37;
        v39[1] = arg0;
        v44 = Long.valueOf();
        v39[2] = v44;
        v45 = Long.valueOf();
        v39[3] = v45;
        InternalUtil.invokeSpread();
        // goto LABEL_19;
    }

    // native EA: 0x46ef3b9462c0  (()V)
    // lift confidence: medium
     void U() {
            long v7;
            boolean v10;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v49;
            long v51;
            long v58;
            long v63;
            long v66;
            long v75;
            long v77;
            long v83;
            long v85;
            long v87;
            long v94;
            long v102;
            long v111;
            long v113;
            long v117;
            long v123;
            long v124;

        v7 = k7.a ^ 0x415BC973AAAD;
        v10 = self.S1 == 0;
        if (v10) {
            v124 = Objects.requireNonNull(self.Qi);
            if ((v124 instanceof AY) == 0) {
                // label LABEL_55:
                return;
            }
            if (((int)(NativeSupport.raw(32340, v123))) == 0) {
                v49 = Object.lookup();
                return;
                v51 = new Class[3];
                v51[0] = MethodHandles.Lookup.class;
                v51[1] = String.class;
                v51[2] = MethodType.class;
                v58 = MethodType.methodType();
                return;
                v49.findStatic();
                return;
                v63 = new Class[3];
                v66 = env;
                NativeSupport.raw(a1, v63, 0, Object.class);
                v63[1] = Long.TYPE;
                v63[2] = Long.TYPE;
                v75 = MethodType.methodType();
                v77 = new Object[3];
                v77[0] = v49;
                v77[1] = "\u00fb";
                v77[2] = v75;
                v123 = InternalUtil.invokeMethodHandle();
                v123 = InternalUtil.spreadOf();
                v83 = NewGlobalRef(v123);
                v123 = sub_46EF4360ED20(a1, 32340, v83);
            }
            v20 = new Object[3];
            v20[0] = v124;
            v25 = Long.valueOf();
            v20[1] = v25;
            v26 = Long.valueOf();
            v20[2] = v26;
            v30 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(32341, v123))) == 0) {
                v85 = Object.lookup();
                return;
                v87 = new Class[3];
                v87[0] = MethodHandles.Lookup.class;
                v87[1] = String.class;
                v87[2] = MethodType.class;
                v94 = MethodType.methodType();
                return;
                v85.findStatic();
                v102 = new Class[3];
                v102[0] = Object.class;
                v102[1] = Long.TYPE;
                v102[2] = Long.TYPE;
                v111 = MethodType.methodType();
                v113 = new Object[3];
                v113[0] = v85;
                v113[1] = "\u00fb";
                v113[2] = v111;
                v123 = InternalUtil.invokeMethodHandle();
                v123 = InternalUtil.spreadOf();
                v117 = NewGlobalRef(v123);
                v123 = sub_46EF4360ED20(a1, 32341, v117);
            }
            v32 = new Object[3];
            v32[0] = v30;
            v37 = Long.valueOf();
            v32[1] = v37;
            v38 = Long.valueOf();
            v32[2] = v38;
            InternalUtil.invokeSpread();
            // goto LABEL_15;
        } else {
            if (self == 0) {
            }
            if (v30.S1 != 0) {
                v30.S1.D();
                // label LABEL_15:
                return;
            }
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3b9478a0  ((La/k7;)Z)
    // lift confidence: high
     boolean A(k7 arg0) {
            return self.Qi == arg0.Qi;
    }

    // native EA: 0x46ef3b947b90  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v20;
            long v21;
            long v23;
            long v26;
            long v36;
            long v42;
            long v44;
            long v48;
            long v54;
            long v60;

        if (((int)(NativeSupport.raw(32339, v60))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v21 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v26 = new Class[6];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = TypeDescriptor.class;
            v26[3] = Class.class;
            v26[4] = String.class;
            v26[5] = MethodHandle[].class;
            v36 = MethodType.methodType();
            v10.findStatic();
            return null;
            v42 = new Class[1];
            v42[0] = k7.class;
            v44 = MethodType.methodType();
            v48 = new Object[9];
            v48[0] = v10;
            v48[1] = "toString";
            v48[2] = v44;
            v48[3] = k7.class;
            v48[4] = "wH;B2;S1;Qi";
            v48[5] = v18;
            v48[6] = v20;
            v48[7] = v21;
            v48[8] = v23;
            v60 = InternalUtil.invokeMethodHandle();
            v60 = InternalUtil.spreadOf();
            v54 = NewGlobalRef(v60);
            v60 = sub_46EF4360ED20(env, 32339, v54);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b948680  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v22;
            long v23;
            long v25;
            long v28;
            long v37;
            long v45;
            long v47;
            long v50;
            long v56;
            long v62;

        if (((int)(NativeSupport.raw(32342, v62))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v28 = new Class[6];
            v28[0] = MethodHandles.Lookup.class;
            v28[1] = String.class;
            v28[2] = TypeDescriptor.class;
            v28[3] = Class.class;
            v28[4] = String.class;
            v28[5] = MethodHandle[].class;
            v37 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v45 = new Class[1];
            v45[0] = k7.class;
            v47 = MethodType.methodType();
            v50 = new Object[9];
            v50[0] = v12;
            v50[1] = "hashCode";
            v50[2] = v47;
            v50[3] = k7.class;
            v50[4] = "wH;B2;S1;Qi";
            v50[5] = v20;
            v50[6] = v22;
            v50[7] = v23;
            v50[8] = v25;
            v62 = InternalUtil.invokeMethodHandle();
            v62 = InternalUtil.spreadOf();
            v56 = NewGlobalRef(v62);
            v62 = sub_46EF4360ED20(env, 32342, v56);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef3b949270  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v24;
            long v25;
            long v27;
            long v30;
            long v39;
            long v46;
            long v50;
            long v52;
            long v58;
            long v65;

        if (((int)(NativeSupport.raw(32343, v65))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v30 = new Class[6];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = TypeDescriptor.class;
            v30[3] = Class.class;
            v30[4] = String.class;
            v30[5] = MethodHandle[].class;
            v39 = MethodType.methodType();
            return false;
            v14.findStatic();
            v46 = new Class[2];
            v46[0] = k7.class;
            v46[0] = /*value unresolved*/ null;
            v50 = MethodType.methodType();
            v52 = new Object[9];
            v52[0] = v14;
            v52[1] = "equals";
            v52[2] = v50;
            v52[3] = k7.class;
            v52[4] = "wH;B2;S1;Qi";
            v52[5] = v22;
            v52[6] = v24;
            v52[7] = v25;
            v52[8] = v27;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v58 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 32343, v58);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef3b949e60  (()Ljava/util/List;)
    // lift confidence: high
    public List wH() {
            return self.wH;
    }

    // native EA: 0x46ef3b949f60  (()Ljava/lang/CharSequence;)
    // lift confidence: high
    public CharSequence B2() {
            return self.B2;
    }

    // native EA: 0x46ef3b94a060  (()La/xC;)
    // lift confidence: high
    public xC S1() {
            return self.S1;
    }

    // native EA: 0x46ef3b94a160  (()La/AY;)
    // lift confidence: high
    public AY Qi() {
            return self.Qi;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b94a260  ((JJ)I)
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
        if (k7.class == 0) {
            // goto LABEL_138;
        }
        if (k7.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (k7.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= k7.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (k7.c[0] != 0) {
            // goto LABEL_7;
        }
        if (k7.class == 0) {
            // goto LABEL_138;
        }
        if (k7.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (k7.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= k7.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((k7.b[0] != 0) && ((k7.b[0] instanceof String) != 0)) {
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
                    v62 = ((-57) + ((v5 >> 35) & 0x7F)) + ((((-57) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = k7.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (k7.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = k7.b[0].toCharArray();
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
                        if (k7.class == 0) {
                            break;
                        }
                        if (k7.c == 0) {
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
                        if (k7.c == 0) {
                            // goto LABEL_135;
                        }
                        k7.c[(int)v6] = v50;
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

    // native EA: 0x46ef3b94b280  (()V)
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
            long v126;
            long v127;
            long v128;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v134;
            long v135;
            long v136;
            long v137;
            long v138;
            long v139;
            long v140;
            long v141;
            long v142;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            Object[] v153 = new Object[27];
            Object[] v161 = new Object[3];
            Object[] v163 = new Object[3];
            Object[] v165 = new Object[4];
            Object[] v167 = new Object[5];
            Object[] v170 = new Object[5];
            Object[] v173 = new Object[5];
            Object[] v176 = new Object[5];
            Object[] v179 = new Object[5];
            Object[] v192 = new Object[4];
            Object[] v193 = new Object[8];
            Object[] v195 = new Object[8];
            Object[] v197 = new Object[6];
            Object[] v198 = new Object[6];
            Object[] v199 = new Object[6];
            Object[] v200 = new Object[11];

        if (((int)(NativeSupport.raw(32344, v150))) != 0) {
            if (k7.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x57005100310065);
            v150 = v35.intern();
            v37 = NewGlobalRef(v150);
            v150 = sub_46EF4360ED20(env, 32344, v37);
            if (k7.b == 0) {
                // goto LABEL_70;
            }
        }
        k7.b[0] = v150;
        if (((int)(NativeSupport.raw(32345, v149))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v39 = NativeSupport.newString(stack);
            v149 = v39.intern();
            v41 = NewGlobalRef(v149);
            v149 = sub_46EF4360ED20(env, 32345, v41);
        }
        k7.b[1] = v149;
        if (((int)(NativeSupport.raw(32346, v148))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x55005A006D0039);
            v148 = v42.intern();
            v44 = NewGlobalRef(v148);
            v148 = sub_46EF4360ED20(env, 32346, v44);
        }
        k7.b[2] = v148;
        k7.b[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(32347, v147))) != 0) {
            if (k7.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v147 = v45.intern();
            v47 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(env, 32347, v47);
            if (k7.c == 0) {
                // goto LABEL_70;
            }
        }
        k7.c[3] = v147;
        if (((int)(NativeSupport.raw(32348, v146))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x57006D00150034);
            v146 = v48.intern();
            v50 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(env, 32348, v50);
        }
        k7.b[4] = v146;
        if (((int)(NativeSupport.raw(32349, v145))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v145 = v51.intern();
            v53 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(env, 32349, v53);
        }
        k7.b[5] = v145;
        if (((int)(NativeSupport.raw(32350, v144))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x6D000A00400032);
            v144 = v54.intern();
            v56 = NewGlobalRef(v144);
            v144 = sub_46EF4360ED20(env, 32350, v56);
        }
        k7.b[6] = v144;
        if (((int)(NativeSupport.raw(32351, v143))) != 0) {
        } else {
            __rdtsc();
            v57 = NativeSupport.newString(&2621527);
            v143 = v57.intern();
            v59 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(env, 32351, v59);
        }
        k7.b[7] = v143;
        if (((int)(NativeSupport.raw(32352, v142))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x4E002800140016);
            v142 = v60.intern();
            v62 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(env, 32352, v62);
        }
        k7.b[8] = v142;
        k7.b[9] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(32353, v141))) != 0) {
            if (k7.c != 0) {
                // goto LABEL_48;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v141 = v63.intern();
            v65 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(env, 32353, v65);
            if (k7.c != 0) {
                // label LABEL_48:
                k7.c[9] = v141;
                if (((int)(NativeSupport.raw(32354, v140))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x4D003600500077);
                    v140 = v66.intern();
                    v68 = NewGlobalRef(v140);
                    v140 = sub_46EF4360ED20(env, 32354, v68);
                }
                k7.b[10] = v140;
                if (((int)(NativeSupport.raw(32355, v139))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&0x39005400110045);
                    v139 = v69.intern();
                    v71 = NewGlobalRef(v139);
                    v139 = sub_46EF4360ED20(env, 32355, v71);
                }
                k7.b[11] = v139;
                if (((int)(NativeSupport.raw(32356, v138))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&2883615);
                    v138 = v72.intern();
                    v74 = NewGlobalRef(v138);
                    v138 = sub_46EF4360ED20(env, 32356, v74);
                }
                k7.b[12] = v138;
                if (((int)(NativeSupport.raw(32357, v137))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v137 = v75.intern();
                    v77 = NewGlobalRef(v137);
                    v137 = sub_46EF4360ED20(env, 32357, v77);
                }
                k7.b[13] = v137;
                if (((int)(NativeSupport.raw(32358, v136))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v136 = v78.intern();
                    v80 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 32358, v80);
                }
                k7.b[14] = v136;
                if (((int)(NativeSupport.raw(32359, v135))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v135 = v81.intern();
                    v83 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 32359, v83);
                }
                k7.b[15] = v135;
                if (((int)(NativeSupport.raw(32360, v134))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v134 = v85.intern();
                    v87 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 32360, v87);
                }
                k7.b[16] = v134;
                if (((int)(NativeSupport.raw(32361, v133))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v133 = v89.intern();
                    v91 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 32361, v91);
                }
                k7.b[17] = v133;
                if (((int)(NativeSupport.raw(32362, v132))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v132 = v93.intern();
                    v95 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 32362, v95);
                }
                k7.b[18] = v132;
                if (((int)(NativeSupport.raw(32363, v131))) != 0) {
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
                    v97 = NativeSupport.newString(stack);
                    v131 = v97.intern();
                    v99 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 32363, v99);
                }
                k7.b[19] = v131;
                if (((int)(NativeSupport.raw(32364, v130))) != 0) {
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
                    v101 = NativeSupport.newString(stack);
                    v130 = v101.intern();
                    v103 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 32364, v103);
                }
                k7.b[20] = v130;
                if (((int)(NativeSupport.raw(32365, v129))) != 0) {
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
                    v105 = NativeSupport.newString(&0x16007A0025001B);
                    v129 = v105.intern();
                    v107 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 32365, v107);
                }
                k7.b[21] = v129;
                if (((int)(NativeSupport.raw(32366, v128))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v128 = v109.intern();
                    v111 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 32366, v111);
                }
                k7.b[22] = v128;
                if (((int)(NativeSupport.raw(32367, v127))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v127 = v113.intern();
                    v115 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 32367, v115);
                }
                k7.b[23] = v127;
                if (((int)(NativeSupport.raw(32368, v126))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v117 = NativeSupport.newString(stack);
                    v126 = v117.intern();
                    v119 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 32368, v119);
                }
                k7.b[24] = v126;
                if (((int)(NativeSupport.raw(32370, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v121 = NativeSupport.newString(stack);
                    v125 = v121.intern();
                    v123 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 32370, v123);
                }
                k7.b[25] = v125;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3b94dc90  ((JJ)Ljava/lang/Class;)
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

        v53 = k7.a(arg0);
        v54 = v53;
        if (k7.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= k7.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((k7.b[0] == 0) || (v15 = k7.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((k7.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (k7.class == 0) {
            // goto LABEL_41;
        }
        if (k7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (k7.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, k7.class, k7.c);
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
        if (k7.class == 0) {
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
        if (k7.class == 0) {
            // goto LABEL_41;
        }
        if (k7.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, k7.class, k7.b);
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

    // native EA: 0x46ef3b94e470  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b94e8f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (k7.class == 0) {
            // goto LABEL_4;
        }
        if (k7.a == 0) {
            // goto LABEL_4;
        }
        v30 = k7.a(arg0);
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
                if (k7.class == 0) {
                    // goto LABEL_4;
                }
                if (k7.b == 0) {
                    // goto LABEL_4;
                }
                v30 = k7.b(v30);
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

    // native EA: 0x46ef3b94ecd0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (k7.class == 0) {
            // goto LABEL_4;
        }
        if (k7.a == 0) {
            // goto LABEL_4;
        }
        v150 = k7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (k7.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (k7.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= k7.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (k7.b[0] != 0) {
            v16 = k7.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (k7.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (k7.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < k7.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (k7.c[0] != 0) {
                        v150 = k7.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (k7.c[0] != 0) {
                            v150 = k7.c[0].substring(v151);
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
                            if (k7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (k7.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = k7.b(v150);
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
                            if (k7.c[0] != 0) {
                                v150 = k7.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (k7.c[0] != 0) {
                                    v150 = k7.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (k7.c[0] != 0) {
                                        v150 = k7.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = k7.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (k7.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = k7.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (k7.b == 0) {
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
                                                if (k7.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                k7.b[(int)v151] = v124;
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
                                                        if (k7.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (k7.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = k7.b(v150);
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
                                            if (k7.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = k7.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(32369, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 32369, v94);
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
                                                if (((int)(NativeSupport.raw(32371, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 32371, v148);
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
                                            if (k7.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = k7.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = k7.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (k7.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (k7.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = k7.b(&0x36650EC5D6725);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = k7.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (k7.class == 0) {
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
        v108 = k7.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (k7.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = k7.b[0].getKey();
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

    // native EA: 0x46ef3b950cb0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b951430  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (k7.class == 0) {
            // goto LABEL_4;
        }
        if (k7.a == 0) {
            // goto LABEL_4;
        }
        v37 = k7.a(arg0);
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
                if (k7.class == 0) {
                    // goto LABEL_4;
                }
                if (k7.b == 0) {
                    // goto LABEL_4;
                }
                v37 = k7.b(v37);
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

    // native EA: 0x46ef3b951890  ((JJ)Ljava/lang/reflect/Method;)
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

        if (k7.class == 0) {
            // goto LABEL_4;
        }
        if (k7.a == 0) {
            // goto LABEL_4;
        }
        v315 = k7.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (k7.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (k7.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= k7.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((k7.b[0] == 0) || (v16 = k7.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = k7.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (k7.b[0] != 0) {
                v315 = k7.b[0].getKey();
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
        if (k7.class == 0) {
            // goto LABEL_4;
        }
        if (k7.b == 0) {
            // goto LABEL_4;
        }
        v315 = k7.b(v315);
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
                if (k7.class == 0) {
                    // goto LABEL_4;
                }
                if (k7.b == 0) {
                    // goto LABEL_4;
                }
                v315 = k7.b(v315);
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
        if (k7.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (k7.a == 0) {
                // goto LABEL_4;
            }
            v315 = k7.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(32372, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 32372, v105);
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
                v315 = k7.b(&0x36650EC5D6725);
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
                            if (k7.class == 0) {
                                // goto LABEL_4;
                            }
                            if (k7.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = k7.b(v315);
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
                        if (k7.b == 0) {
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
                        if (k7.b == 0) {
                            // goto LABEL_289;
                        }
                        k7.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(32373, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 32373, v172);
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
                        if (((int)(NativeSupport.raw(32374, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 32374, v197);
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
                        if (k7.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = k7.b[0].getName();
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
                        if (k7.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = k7.b[0].getName();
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
                                if (((int)(NativeSupport.raw(32375, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 32375, v223);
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
                        if (k7.class == 0) {
                            // goto LABEL_4;
                        }
                        if (k7.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = k7.b(&0x36650EC5D6725);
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
            if (k7.class == 0) {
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

    // native EA: 0x46ef3b954db0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 241) {
            if ((((int)v138) != 77) && (((int)v138) != 79)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 245) || (((int)v138) == 242)) {
            // label LABEL_11:
            if (k7.class == 0) {
                // goto LABEL_22;
            }
            if (k7.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (k7.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, k7.class, k7.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (k7.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, k7.class, k7.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (k7.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, k7.class, k7.a, arg4);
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
                        case 79:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 245:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 242:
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
        if (k7.class == 0) {
            // goto LABEL_22;
        }
        if (k7.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, k7.class, k7.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (k7.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, k7.class, k7.b);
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
        if (k7.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, k7.class, k7.a, arg4);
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
                                if (v138 == 216) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 251) {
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
        if (((int)(NativeSupport.raw(32376, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 32376, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(32377, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 32377, v110);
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
        if (((int)(NativeSupport.raw(32378, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 32378, v113);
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

    // native EA: 0x46ef3b956bd0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = k7.a(arg0);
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

    // native EA: 0x46ef3b957280  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (k7.class == 0) {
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
        if (k7.class == 0) {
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
        if (((int)(NativeSupport.raw(32379, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 32379, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(32380, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 32380, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(32381, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 32381, v79);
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
            super.<init>(v86, k7.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b958430  (()V)
    // lift confidence: high
    private static void _c7ff5348903054282a6049f0e7177aa8() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            k7.a = odd.pL(v5.lookupClass());
            k7.b = new Object[(int)26];
            k7.c = new String[(int)26];
            k7.a();
        }
    }

}
