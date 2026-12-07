package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Nt
public class Nt {

    protected List E; // Ljava/util/List;
    private static String[] x; // [Ljava/lang/String;
    private static long b; // J
    private static Object[] d; // [Ljava/lang/Object;
    private static String[] e; // [Ljava/lang/String;

    public C0c y(CNH arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public C0c F(Predicate arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public C0c M(ToDoubleFunction arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public C0c X(Predicate arg0, ToDoubleFunction arg1) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d4e01b0  ((La/CNH;)Ljava/util/List;)
    // lift confidence: low
    public List T(CNH arg0) {
            long v9;
            long v12;
            long v16;
            long v21;
            long v22;
            long v26;
            long v36;
            long v38;
            long v39;
            long v46;
            long v48;
            long v53;
            long v55;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v81;
            long v82;
            int v89;
            long v95;
            long v97;
            long v100;
            long v105;
            long v119;
            long v121;
            long v127;
            long v129;
            long v130;
            long v132;
            long v134;
            long v135;
            long v141;
            long v142;
            long v146;
            long v148;
            long v149;
            long v154;
            long v161;
            long v163;
            long v168;
            long v169;
            long v174;
            long v176;
            long v179;
            long v180;
            long v183;
            long v188;
            long v189;
            long v193;
            long v196;
            long v198;
            long v205;
            long v210;
            long v219;
            long v221;
            long v227;
            long v229;
            long v231;
            long v237;
            long v242;
            long v248;
            long v249;
            long v250;
            long v254;
            long v255;
            long v261;

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = Nt.b ^ 0xE786BD04575;
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v12 = new ArrayList();
        if (v12 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v12 == 0) {
            // goto LABEL_189;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(72920, v248))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v95 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v97[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v97[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Nt.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v255 = v95.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v254 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v254[0] = Long.TYPE;
            v254[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v119 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v121 = new Object[3];
            v121[0] = v95;
            v121[1] = "X";
            v121[2] = v119;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v127 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 72920, v127);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (self.E == 0) {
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
        if (self.E == 0) {
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_4;
        }
        v250 = self.E.iterator();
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
            if (v250 == 0) {
                // goto LABEL_189;
            }
            v249 = (int)(v250.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v249) == 0) {
                // goto LABEL_149;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v250 == 0) {
                // goto LABEL_189;
            }
            v249 = v250.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0c.class == 0) {
                // goto LABEL_4;
            }
            if ((v249 instanceof C0c) == 0) {
                // goto LABEL_190;
            }
            if (((int)(NativeSupport.raw(72923, v248))) != 0) {
                // goto LABEL_71;
            }
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            if (lookup == 0) {
                // goto LABEL_127;
            }
            v36 = Object.lookup();
            // goto LABEL_127;
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v39 = NativeSupport.raw(a1, 3, Class.class, 0);
            v38 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
            v38 = env;
            if (String.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v39, 1, String.class);
            v38 = env;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v39, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_127;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // goto LABEL_127;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            v48 = env;
            if (self.findStatic == 0) {
                break;
            }
            NativeSupport.raw(a1, "a");
            v261 = v36.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (Boolean.class == 0) {
                // goto LABEL_127;
            }
            v53 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v38 = env;
            // label LABEL_128:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_129;
            NativeSupport.raw(a1, v55, 0, v56);
            v55[1] = v56;
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            v53 = env;
            if (Long.TYPE == 0) {
                // label LABEL_152:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_129;
            }
            v62 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v55[2] = v62;
            v55[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_127;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            v67 = NativeSupport.raw(a1, 3, Object.class, 0, v55, v46);
            v67[0] = v36;
            v67[1] = "Y";
            v67[2] = v65;
            if (InternalUtil.class == 0) {
                // goto LABEL_127;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_127;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_127;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v73 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 72923, v73);
            // label LABEL_71:
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            v75 = NativeSupport.raw(a1, 4, Object.class, 0);
            v75[0] = v249;
            v75[1] = arg0;
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_127;
            }
            v81 = Long.valueOf();
            v75[2] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v82 = Long.valueOf();
            v75[3] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // label LABEL_127:
            v129 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
            if ((v26 != 0) && (((int)v249) != 0)) {
                if (ArrayList.class == 0) {
                    // goto LABEL_148;
                }
                if (self.add == 0) {
                    // goto LABEL_148;
                }
                if (v12 == 0) {
                    // goto LABEL_223;
                }
                v249 = v12.add(v249);
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
            } else {
                if (v26 == 0) {
                    // label LABEL_149:
                    if (0 != 0) {
                        PopLocalFrame(v12);
                    }
                    return null;
                }
            }
            if (0 >= 0xFF) {
            } else {
                v89 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v129 = NativeSupport.raw(a1);
        // label LABEL_129:
        v132 = env;
        if (Pl.class == 0) {
            // goto LABEL_192;
        }
        if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
            // goto LABEL_193;
        }
        if (((int)(NativeSupport.raw(72927, v248))) != 0) {
            // goto LABEL_132;
        }
        if (Object.class == 0) {
            // goto LABEL_148;
        }
        if (lookup == 0) {
            // goto LABEL_148;
        }
        v148 = Object.lookup();
        // goto LABEL_148;
        v134 = env;
        if (Class.class == 0) {
            // goto LABEL_173;
        }
        v154 = NativeSupport.raw(a1, 3, Class.class, 0);
        v134 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_173;
        }
        NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
        v134 = env;
        if (String.class == 0) {
            // goto LABEL_173;
        }
        NativeSupport.raw(a1, v154, 1, String.class);
        v134 = env;
        if (MethodType.class == 0) {
            // goto LABEL_173;
        }
        NativeSupport.raw(a1, v154, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_148;
        }
        v161 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        // goto LABEL_148;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_148;
        }
        v163 = env;
        if (self.findStatic == 0) {
            v149 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        v242 = NativeSupport.raw(a1, "a");
        v148.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        if (Pl.class == 0) {
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_193;
        }
        v168 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v169 = NativeSupport.raw(a1, 3, Class.class, 0, v242, v161, MethodHandles.Lookup.class);
        v168 = env;
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v169, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_172;
        }
        v174 = env;
        if (Long.TYPE != 0) {
            v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v169[1] = v176;
            v169[2] = Long.TYPE;
            // label LABEL_172:
            // goto LABEL_237;
            v168 = env;
            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
            v231[0] = v148;
            v231[1] = "X";
            v231[2] = v179;
            if (InternalUtil.class == 0) {
                // goto LABEL_172;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_172;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_172;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            v237 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 72927, v237);
            // label LABEL_132:
            v134 = env;
            v135 = NativeSupport.raw(a1, 3, Object.class, 0);
            v135[0] = v129;
            v141 = Long.valueOf();
            v135[1] = v141;
            v142 = Long.valueOf();
            v135[2] = v142;
            v146 = InternalUtil.invokeSpread();
            if (v146 != 0) {
                Throw();
                // goto LABEL_148;
            }
            // label LABEL_223:
            v229 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_148;
            v149 = NativeSupport.raw(a1);
            // label LABEL_174:
            v132 = env;
            if ((NativeSupport.raw(a1, v149, Pl.class)) != 0) {
                // goto LABEL_177;
            }
            // label LABEL_193:
            Throw(v149);
            // goto LABEL_4;
            // label LABEL_192:
            NativeSupport.raw(a1);
            // goto LABEL_193;
            // label LABEL_148:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_174;
            // label LABEL_173:
            v149 = NativeSupport.raw(a1);
            // goto LABEL_174;
            // label LABEL_236:
            v180 = NativeSupport.raw(a1);
        } else {
            v180 = NativeSupport.raw(a1);
        }
        // label LABEL_237:
        if ((v180 instanceof Pl) == 0) {
            Throw(v180);
            // goto LABEL_4;
        }
        // label LABEL_177:
        if (((int)(NativeSupport.raw(72931, v248))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v196 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v198 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v198[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v198[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v198[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v205 = MethodType.methodType();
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
            v196.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v210 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v210[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v210[1] = Long.TYPE;
            v210[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v219 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v221 = new Object[3];
            v221[0] = v196;
            v221[1] = "X";
            v221[2] = v219;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v227 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 72931, v227);
        }
        v183 = new Object[3];
        v183[0] = v180;
        v188 = Long.valueOf();
        v183[1] = v188;
        v189 = Long.valueOf();
        v183[2] = v189;
        v193 = InternalUtil.invokeSpread();
        if (v193 == 0) {
            // goto LABEL_189;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d4e2f90  (()Ljava/util/List;)
    // lift confidence: low
    public List Q() {
            long v5;

        v5 = new ArrayList();
        if (v5 != 0) {
            super.<init>(self.E);
        }
            return v5 = new ArrayList();
    }

    // native EA: 0x46ef3d4e3170  ((Ljava/util/function/Predicate;)Ljava/util/List;)
    // lift confidence: low
    public List Y(Predicate arg0) {
            long v9;
            long v12;
            long v16;
            long v21;
            long v22;
            long v26;
            long v36;
            long v38;
            long v39;
            long v46;
            long v48;
            long v53;
            long v55;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v81;
            long v82;
            int v89;
            long v95;
            long v97;
            long v100;
            long v105;
            long v119;
            long v121;
            long v127;
            long v129;
            long v130;
            long v132;
            long v134;
            long v135;
            long v141;
            long v142;
            long v146;
            long v148;
            long v149;
            long v154;
            long v161;
            long v163;
            long v168;
            long v169;
            long v174;
            long v176;
            long v179;
            long v180;
            long v183;
            long v188;
            long v189;
            long v193;
            long v196;
            long v198;
            long v205;
            long v210;
            long v219;
            long v221;
            long v227;
            long v229;
            long v231;
            long v237;
            long v242;
            long v248;
            long v249;
            long v250;
            long v254;
            long v255;
            long v261;

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = Nt.b ^ 0xD3C09D2B6C;
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v12 = new ArrayList();
        if (v12 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v12 == 0) {
            // goto LABEL_189;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(72922, v248))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v95 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v97[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v97[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Nt.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v255 = v95.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v254 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v254[0] = Long.TYPE;
            v254[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v119 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v121 = new Object[3];
            v121[0] = v95;
            v121[1] = "X";
            v121[2] = v119;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v127 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 72922, v127);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v16 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v21 = Long.valueOf();
        v16[0] = v21;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v22 = Long.valueOf();
        v16[1] = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v26 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (self.E == 0) {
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
        if (self.E == 0) {
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_4;
        }
        v250 = self.E.iterator();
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
            if (v250 == 0) {
                // goto LABEL_189;
            }
            v249 = (int)(v250.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v249) == 0) {
                // goto LABEL_149;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v250 == 0) {
                // goto LABEL_189;
            }
            v249 = v250.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0c.class == 0) {
                // goto LABEL_4;
            }
            if ((v249 instanceof C0c) == 0) {
                // goto LABEL_190;
            }
            if (((int)(NativeSupport.raw(72924, v248))) != 0) {
                // goto LABEL_71;
            }
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            if (lookup == 0) {
                // goto LABEL_127;
            }
            v36 = Object.lookup();
            // goto LABEL_127;
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_128;
            }
            v39 = NativeSupport.raw(a1, 3, Class.class, 0);
            v38 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
            v38 = env;
            if (String.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v39, 1, String.class);
            v38 = env;
            if (MethodType.class == 0) {
                // goto LABEL_128;
            }
            NativeSupport.raw(a1, v39, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_127;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // goto LABEL_127;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            v48 = env;
            if (self.findStatic == 0) {
                break;
            }
            NativeSupport.raw(a1, "a");
            v261 = v36.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (Boolean.class == 0) {
                // goto LABEL_127;
            }
            v53 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_152;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v38 = env;
            // label LABEL_128:
            v129 = NativeSupport.raw(a1);
            // goto LABEL_129;
            NativeSupport.raw(a1, v55, 0, v56);
            v55[1] = v56;
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            v53 = env;
            if (Long.TYPE == 0) {
                // label LABEL_152:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_129;
            }
            v62 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v55[2] = v62;
            v55[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_127;
            }
            v65 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            v67 = NativeSupport.raw(a1, 3, Object.class, 0, v55, v46);
            v67[0] = v36;
            v67[1] = "Y";
            v67[2] = v65;
            if (InternalUtil.class == 0) {
                // goto LABEL_127;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_127;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_127;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v73 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 72924, v73);
            // label LABEL_71:
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_128;
            }
            v75 = NativeSupport.raw(a1, 4, Object.class, 0);
            v75[0] = v249;
            v75[1] = arg0;
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_127;
            }
            v81 = Long.valueOf();
            v75[2] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v82 = Long.valueOf();
            v75[3] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // label LABEL_127:
            v129 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
            if ((v26 != 0) && (((int)v249) != 0)) {
                if (ArrayList.class == 0) {
                    // goto LABEL_148;
                }
                if (self.add == 0) {
                    // goto LABEL_148;
                }
                if (v12 == 0) {
                    // goto LABEL_223;
                }
                v249 = v12.add(v249);
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
            } else {
                if (v26 == 0) {
                    // label LABEL_149:
                    if (0 != 0) {
                        PopLocalFrame(v12);
                    }
                    return null;
                }
            }
            if (0 >= 0xFF) {
            } else {
                v89 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v129 = NativeSupport.raw(a1);
        // label LABEL_129:
        v132 = env;
        if (Pl.class == 0) {
            // goto LABEL_192;
        }
        if ((NativeSupport.raw(a1, v129, Pl.class)) == 0) {
            // goto LABEL_193;
        }
        if (((int)(NativeSupport.raw(72926, v248))) != 0) {
            // goto LABEL_132;
        }
        if (Object.class == 0) {
            // goto LABEL_148;
        }
        if (lookup == 0) {
            // goto LABEL_148;
        }
        v148 = Object.lookup();
        // goto LABEL_148;
        v134 = env;
        if (Class.class == 0) {
            // goto LABEL_173;
        }
        v154 = NativeSupport.raw(a1, 3, Class.class, 0);
        v134 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_173;
        }
        NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
        v134 = env;
        if (String.class == 0) {
            // goto LABEL_173;
        }
        NativeSupport.raw(a1, v154, 1, String.class);
        v134 = env;
        if (MethodType.class == 0) {
            // goto LABEL_173;
        }
        NativeSupport.raw(a1, v154, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_148;
        }
        v161 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        // goto LABEL_148;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_148;
        }
        v163 = env;
        if (self.findStatic == 0) {
            v149 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        v242 = NativeSupport.raw(a1, "a");
        v148.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_148;
        }
        if (Pl.class == 0) {
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_193;
        }
        v168 = env;
        if (Class.class == 0) {
            // goto LABEL_236;
        }
        v169 = NativeSupport.raw(a1, 3, Class.class, 0, v242, v161, MethodHandles.Lookup.class);
        v168 = env;
        if (Object.class == 0) {
            // goto LABEL_236;
        }
        NativeSupport.raw(a1, v169, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_172;
        }
        v174 = env;
        if (Long.TYPE != 0) {
            v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v169[1] = v176;
            v169[2] = Long.TYPE;
            // label LABEL_172:
            // goto LABEL_237;
            v168 = env;
            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v169);
            v231[0] = v148;
            v231[1] = "X";
            v231[2] = v179;
            if (InternalUtil.class == 0) {
                // goto LABEL_172;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_172;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_172;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            v237 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 72926, v237);
            // label LABEL_132:
            v134 = env;
            v135 = NativeSupport.raw(a1, 3, Object.class, 0);
            v135[0] = v129;
            v141 = Long.valueOf();
            v135[1] = v141;
            v142 = Long.valueOf();
            v135[2] = v142;
            v146 = InternalUtil.invokeSpread();
            if (v146 != 0) {
                Throw();
                // goto LABEL_148;
            }
            // label LABEL_223:
            v229 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_148;
            v149 = NativeSupport.raw(a1);
            // label LABEL_174:
            v132 = env;
            if ((NativeSupport.raw(a1, v149, Pl.class)) != 0) {
                // goto LABEL_177;
            }
            // label LABEL_193:
            Throw(v149);
            // goto LABEL_4;
            // label LABEL_192:
            NativeSupport.raw(a1);
            // goto LABEL_193;
            // label LABEL_148:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_174;
            // label LABEL_173:
            v149 = NativeSupport.raw(a1);
            // goto LABEL_174;
            // label LABEL_236:
            v180 = NativeSupport.raw(a1);
        } else {
            v180 = NativeSupport.raw(a1);
        }
        // label LABEL_237:
        if ((v180 instanceof Pl) == 0) {
            Throw(v180);
            // goto LABEL_4;
        }
        // label LABEL_177:
        if (((int)(NativeSupport.raw(72930, v248))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v196 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v198 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v198[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v198[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v198[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v205 = MethodType.methodType();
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
            v196.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v210 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v210[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v210[1] = Long.TYPE;
            v210[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v219 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v221 = new Object[3];
            v221[0] = v196;
            v221[1] = "X";
            v221[2] = v219;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v248 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v227 = NewGlobalRef(v248);
            v248 = sub_46EF4360ED20(a1, 72930, v227);
        }
        v183 = new Object[3];
        v183[0] = v180;
        v188 = Long.valueOf();
        v183[1] = v188;
        v189 = Long.valueOf();
        v183[2] = v189;
        v193 = InternalUtil.invokeSpread();
        if (v193 == 0) {
            // goto LABEL_189;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d4e5e90  (()La/C0c;)
    // lift confidence: low
    public C0c s() {
            long v8;
            long v13;
            long v14;
            long v18;
            long v22;
            byte v25;
            long v27;
            long v30;
            long v32;
            long v34;
            long v35;
            long v42;
            long v44;
            long v51;
            long v53;
            long v54;
            long v59;
            long v62;
            long v64;
            long v70;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            byte v86;
            int v87;
            long v92;
            long v94;
            long v101;
            long v106;
            long v112;
            long v115;
            long v117;
            long v123;
            long v125;
            long v126;
            long v128;
            long v131;
            long v132;
            long v138;
            long v139;
            long v143;
            long v145;
            long v146;
            long v147;
            byte v151;
            long v153;
            long v154;
            long v163;
            long v170;
            long v172;
            long v177;
            long v178;
            long v183;
            long v185;
            long v189;
            long v190;
            long v192;
            long v194;
            long v200;
            long v201;
            long v205;
            long v208;
            long v210;
            long v217;
            long v222;
            long v225;
            long v233;
            long v235;
            long v241;
            long v243;
            long v245;
            long v251;
            long v254;
            long v260;
            long v261;
            long v263;
            long v266;

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(72932, v260))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v92 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v94 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v94[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v94[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v94[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v101 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v261 = v92.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v106 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v112 = GetStaticObjectField(Long.class);
            v106[0] = v112;
            v106[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v117 = new Object[3];
            v117[0] = v92;
            v117[1] = "X";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v260 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v260 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v123 = NewGlobalRef(v260);
            v260 = sub_46EF4360ED20(a1, 72932, v123);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (self.E == 0) {
            // goto LABEL_184;
        }
        v22 = self.E.iterator();
        while (1) {
            v263 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v22 == 0) {
                // goto LABEL_184;
            }
            v25 = v22.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v25 == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v27 = v22.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0c.class == 0) {
                // goto LABEL_4;
            }
            v30 = env;
            if ((NativeSupport.raw(a1, v27, C0c.class)) == 0) {
                // goto LABEL_185;
            }
            if (v18 == 0) {
                // goto LABEL_136;
            }
            if (((int)(NativeSupport.raw(72933, v260))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_114;
                }
                if (lookup == 0) {
                    // goto LABEL_114;
                }
                v32 = Object.lookup();
                // goto LABEL_114;
                v34 = env;
                if (Class.class == 0) {
                    // goto LABEL_135;
                }
                v35 = NativeSupport.raw(a1, 3, Class.class, 0);
                v34 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
                v34 = env;
                if (String.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v35, 1, String.class);
                v34 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_135;
                }
                NativeSupport.raw(a1, v35, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_114;
                }
                v42 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                // goto LABEL_114;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_114;
                }
                v44 = env;
                if (self.findStatic == 0) {
                    v125 = NativeSupport.raw(a1);
                    // label LABEL_115:
                    v128 = env;
                    if ((NativeSupport.raw(a1, v125, Pl.class)) != 0) {
                        // goto LABEL_117;
                    }
                    v147 = env;
                    // label LABEL_130:
                    v151 = NativeSupport.raw(a1, v125, Pl.class);
                    // label LABEL_171:
                    if (v151 != 0) {
                        // label LABEL_172:
                        if (((int)(NativeSupport.raw(72940, v260))) != 0) {
                            // label LABEL_173:
                            v194 = new Object[3];
                            v194[0] = v125;
                            v200 = Long.valueOf();
                            v194[1] = v200;
                            v201 = Long.valueOf();
                            v194[2] = v201;
                            v205 = InternalUtil.invokeSpread();
                            if (v205 != 0) {
                                // goto LABEL_183;
                            }
                            // label LABEL_184:
                            // label LABEL_185:
                        } else {
                            v208 = Object.lookup();
                            v210 = new Class[3];
                            v210[0] = MethodHandles.Lookup.class;
                            v210[1] = String.class;
                            v210[2] = MethodType.class;
                            v217 = MethodType.methodType();
                            v208.findStatic();
                            v222 = new Class[3];
                            v225 = env;
                            NativeSupport.raw(a1, v222, 0, Object.class);
                            v222[1] = Long.TYPE;
                            v222[2] = Long.TYPE;
                            v233 = MethodType.methodType();
                            v235 = new Object[3];
                            v235[0] = v208;
                            v235[1] = "X";
                            v235[2] = v233;
                            v260 = InternalUtil.invokeMethodHandle();
                            v260 = InternalUtil.spreadOf();
                            v241 = NewGlobalRef(v260);
                            v260 = sub_46EF4360ED20(a1, 72940, v241);
                            // goto LABEL_173;
                        }
                        // goto LABEL_4;
                    }
                    // label LABEL_216:
                    Throw(v125);
                    // goto LABEL_4;
                    // label LABEL_146:
                    NativeSupport.raw(a1);
                    // goto LABEL_216;
                }
                NativeSupport.raw(a1, "a");
                v266 = v32.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_114;
                }
                v51 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_147;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v34 = env;
                // label LABEL_135:
                v125 = NativeSupport.raw(a1);
                // goto LABEL_115;
                NativeSupport.raw(a1, v53, 0, v54);
                if (Long.class == 0) {
                    // goto LABEL_114;
                }
                v51 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_147:
                    v125 = NativeSupport.raw(a1);
                    // goto LABEL_115;
                }
                v59 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v53[1] = v59;
                v53[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_114;
                }
                v62 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_114;
                }
                v34 = env;
                if (Object.class == 0) {
                    // goto LABEL_135;
                }
                v64 = NativeSupport.raw(a1, 3, Object.class, 0, v53, v42);
                v64[0] = v32;
                v64[1] = "Y";
                v64[2] = v62;
                // label LABEL_114:
                v125 = NativeSupport.exceptionOccurred();
                // goto LABEL_115;
                v70 = NewGlobalRef(v260);
                v260 = sub_46EF4360ED20(a1, 72933, v70);
            }
            v72 = env;
            if (Object.class == 0) {
                v126 = NativeSupport.raw(a1);
                v128 = env;
                if (Pl.class == 0) {
                    // goto LABEL_146;
                }
                if ((NativeSupport.raw(a1, v126, Pl.class)) == 0) {
                    if ((v126 instanceof Pl) != 0) {
                        // goto LABEL_172;
                    }
                    // goto LABEL_216;
                }
                // label LABEL_117:
                if (((int)(NativeSupport.raw(72936, v260))) != 0) {
                    // label LABEL_118:
                    v131 = env;
                    v132 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v132[0] = v126;
                    v138 = Long.valueOf();
                    v132[1] = v138;
                    v139 = Long.valueOf();
                    v132[2] = v139;
                    v143 = InternalUtil.invokeSpread();
                    v145 = env;
                    if (NativeSupport.hasException()) {
                        v146 = NativeSupport.raw(a1);
                        // label LABEL_169:
                        v192 = env;
                        v151 = NativeSupport.raw(a1, v146, Pl.class);
                        // goto LABEL_171;
                        NativeSupport.raw(a1);
                        // goto LABEL_216;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v143 != 0) {
                            Throw(v143);
                        } else {
                            v243 = env;
                            if (NullPointerException.class == 0) {
                                v146 = NativeSupport.raw(a1);
                                // goto LABEL_169;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_134:
                    v146 = NativeSupport.exceptionOccurred();
                    // goto LABEL_169;
                    // label LABEL_168:
                    v146 = NativeSupport.raw(a1);
                    // goto LABEL_169;
                }
                if (Object.class == 0) {
                    // goto LABEL_134;
                }
                if (lookup == 0) {
                    // goto LABEL_134;
                }
                v153 = Object.lookup();
                // goto LABEL_134;
                v131 = env;
                if (Class.class == 0) {
                    // goto LABEL_168;
                }
                v163 = NativeSupport.raw(a1, 3, Class.class, 0);
                v131 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_168;
                }
                NativeSupport.raw(a1, v163, 0, MethodHandles.Lookup.class);
                v131 = env;
                if (String.class == 0) {
                    // goto LABEL_168;
                }
                NativeSupport.raw(a1, v163, 1, String.class);
                v131 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_168;
                }
                NativeSupport.raw(a1, v163, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_134;
                }
                v170 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                // goto LABEL_134;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_134;
                }
                v172 = env;
                if (self.findStatic == 0) {
                    v146 = NativeSupport.raw(a1);
                    // goto LABEL_169;
                }
                v254 = NativeSupport.raw(a1, "a");
                v153.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_134;
                }
                if (Pl.class == 0) {
                    v205 = NativeSupport.exceptionOccurred();
                    // label LABEL_183:
                    Throw(v205);
                    // goto LABEL_4;
                }
                v177 = env;
                v178 = NativeSupport.raw(a1, 3, Class.class, 0, v254, v170);
                v177 = env;
                NativeSupport.raw(a1, v178, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_167;
                }
                v183 = env;
                if (Long.TYPE == 0) {
                    v190 = NativeSupport.raw(a1);
                    // goto LABEL_235;
                }
                v185 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v178[1] = v185;
                v178[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_167;
                }
                v189 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_167;
                }
                v177 = env;
                v245 = NativeSupport.raw(a1, 3, Object.class, 0, v178);
                v245[0] = v153;
                v245[1] = "X";
                v245[2] = v189;
                v260 = InternalUtil.invokeMethodHandle();
                v260 = InternalUtil.spreadOf();
                v251 = NewGlobalRef(v260);
                v260 = sub_46EF4360ED20(a1, 72936, v251);
                // goto LABEL_118;
                // label LABEL_167:
                v190 = NativeSupport.exceptionOccurred();
                // label LABEL_235:
                v147 = env;
                // goto LABEL_130;
                v190 = NativeSupport.raw(a1);
                // goto LABEL_235;
            }
            v73 = NativeSupport.raw(a1, 3, Object.class, 0);
            v73[0] = v27;
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_114;
            }
            v79 = Long.valueOf();
            v73[1] = v79;
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v80 = Long.valueOf();
            v73[2] = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_114;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_114;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_114;
            }
            v84 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (Boolean.class == 0) {
                // goto LABEL_114;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_114;
            }
            v86 = v84.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (v86 != 0) {
                // label LABEL_136:
                if (0 == 0) {
                    return null;
                }
                v154 = env;
                // label LABEL_140:
                NativeSupport.raw(a1, v27);
                return null;
            }
            if (((int)v178) >= 0xFF) {
            } else {
                v87 = v178 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (0 == 0) {
            return null;
        }
        v154 = env;
        // goto LABEL_140;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d4e88d0  ((La/CNH;)Z)
    // lift confidence: low
    public boolean n(CNH arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v24;
            byte v29;
            long v31;
            long v34;
            long v36;
            long v38;
            long v39;
            long v46;
            long v48;
            long v54;
            long v56;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v82;
            long v83;
            byte v89;
            int v90;
            long v97;
            long v99;
            long v102;
            long v108;
            long v111;
            long v117;
            long v120;
            long v122;
            long v128;
            long v130;
            long v131;
            long v133;
            long v135;
            long v136;
            long v142;
            long v143;
            long v147;
            long v149;
            long v150;
            long v152;
            long v155;
            long v161;
            long v162;
            long v166;
            long v172;
            long v174;
            long v181;
            long v186;
            long v189;
            long v197;
            long v199;
            long v205;
            long v208;
            long v209;
            long v216;
            long v218;
            long v223;
            long v224;
            long v229;
            long v231;
            long v235;
            long v236;
            long v238;
            long v240;
            long v246;
            long v251;
            long v255;
            long v256;
            long v262;

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(72934, v256))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v97 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v99 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v102 = env;
            NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v99[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v99[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v108 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v255 = v97.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v111 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v117 = GetStaticObjectField(Long.class);
            v111[0] = v117;
            v111[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v120 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v122 = new Object[3];
            v122[0] = v97;
            v122[1] = "X";
            v122[2] = v120;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v256 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v256 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v128 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 72934, v128);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v10 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v10[0] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v20 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
        // label LABEL_4:
        if (0 == 0) {
            return false;
        }
        // goto LABEL_5;
        if (v22 == 0) {
            // label LABEL_148:
            // goto LABEL_149;
        }
        v24 = v22.method();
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
            if (v24 == 0) {
                // goto LABEL_148;
            }
            v29 = v24.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v29 == 0) {
                // goto LABEL_206;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v31 = v24.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0c.class == 0) {
                // goto LABEL_4;
            }
            v34 = env;
            if ((NativeSupport.raw(a1, v31, C0c.class)) == 0) {
                // label LABEL_149:
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(72935, v256))) != 0) {
                // goto LABEL_65;
            }
            if (Object.class == 0) {
                // goto LABEL_114;
            }
            if (lookup == 0) {
                // goto LABEL_114;
            }
            v36 = Object.lookup();
            // goto LABEL_114;
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_115;
            }
            v39 = NativeSupport.raw(a1, 3, Class.class, 0);
            v38 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
            v38 = env;
            if (String.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v39, 1, String.class);
            v38 = env;
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v39, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_114;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            // goto LABEL_114;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            v48 = env;
            if (self.findStatic == 0) {
                v130 = NativeSupport.raw(a1);
                // label LABEL_116:
                v133 = env;
                if (Pl.class == 0) {
                    // goto LABEL_182;
                }
                if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                    // goto LABEL_183;
                }
                if (((int)(NativeSupport.raw(72939, v256))) != 0) {
                    // label LABEL_119:
                    v135 = env;
                    if (Object.class == 0) {
                        v131 = NativeSupport.raw(a1);
                        v133 = env;
                        if ((NativeSupport.raw(a1, v131, Pl.class)) != 0) {
                            // goto LABEL_136;
                        }
                        // goto LABEL_183;
                        // label LABEL_182:
                        NativeSupport.raw(a1);
                        // goto LABEL_183;
                    }
                    v136 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v136[0] = v131;
                    if (Long.class == 0) {
                        // goto LABEL_133;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_133;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_133;
                    }
                    v142 = Long.valueOf();
                    v136[1] = v142;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    v143 = Long.valueOf();
                    v136[2] = v143;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_133;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_133;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_133;
                    }
                    v147 = InternalUtil.invokeSpread();
                    v149 = env;
                    if (NativeSupport.hasException()) {
                        v150 = NativeSupport.raw(a1);
                        // goto LABEL_134;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_133;
                    }
                    if (v147 != 0) {
                        Throw(v147);
                        // goto LABEL_133;
                    }
                    v238 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_133;
                    v150 = NativeSupport.raw(a1);
                    // label LABEL_134:
                    v133 = env;
                    if ((NativeSupport.raw(a1, v150, Pl.class)) != 0) {
                        // label LABEL_136:
                        if (((int)(NativeSupport.raw(72941, v256))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v172 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v174 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v174[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v174[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v174[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v181 = MethodType.methodType();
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
                            v172.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v186 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v189 = env;
                            NativeSupport.raw(a1, v186, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v186[1] = Long.TYPE;
                            v186[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v197 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v199 = new Object[3];
                            v199[0] = v172;
                            v199[1] = "X";
                            v199[2] = v197;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v256 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v256 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v205 = NewGlobalRef(v256);
                            v256 = sub_46EF4360ED20(a1, 72941, v205);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v155 = new Object[3];
                        v155[0] = v150;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v161 = Long.valueOf();
                        v155[1] = v161;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v162 = Long.valueOf();
                        v155[2] = v162;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v166 = InternalUtil.invokeSpread();
                        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                            // goto LABEL_4;
                        }
                        if (v166 == 0) {
                            // goto LABEL_148;
                        }
                        // label LABEL_147:
                        Throw(v166);
                        // goto LABEL_4;
                    }
                    // label LABEL_183:
                    Throw(v150);
                    // goto LABEL_4;
                    // goto LABEL_182;
                }
                if (Object.class == 0) {
                    // goto LABEL_133;
                }
                if (lookup == 0) {
                    // goto LABEL_133;
                }
                v152 = Object.lookup();
                // goto LABEL_133;
                v208 = env;
                v209 = NativeSupport.raw(a1, 3, Class.class, 0);
                v208 = env;
                NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
                v208 = env;
                NativeSupport.raw(a1, v209, 1, String.class);
                v208 = env;
                NativeSupport.raw(a1, v209, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_133;
                }
                v216 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                // goto LABEL_133;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_133;
                }
                v218 = env;
                if (self.findStatic == 0) {
                    v150 = NativeSupport.raw(a1);
                    // goto LABEL_134;
                }
                v251 = NativeSupport.raw(a1, "a");
                v152.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_133:
                    v150 = NativeSupport.exceptionOccurred();
                    // goto LABEL_134;
                }
                if (Pl.class == 0) {
                    v166 = NativeSupport.exceptionOccurred();
                    // goto LABEL_147;
                }
                v223 = env;
                v224 = NativeSupport.raw(a1, 3, Class.class, 0, v251, v216);
                v223 = env;
                NativeSupport.raw(a1, v224, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_205:
                    v236 = NativeSupport.exceptionOccurred();
                    // goto LABEL_229;
                }
                v229 = env;
                if (Long.TYPE == 0) {
                    v236 = NativeSupport.raw(a1);
                    // goto LABEL_229;
                }
                v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v224[1] = v231;
                v224[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_205;
                }
                v235 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                v223 = env;
                v240 = NativeSupport.raw(a1, 3, Object.class, 0, v224);
                v240[0] = v152;
                v240[1] = "X";
                v240[2] = v235;
                v256 = InternalUtil.invokeMethodHandle();
                v256 = InternalUtil.spreadOf();
                v246 = NewGlobalRef(v256);
                v256 = sub_46EF4360ED20(a1, 72939, v246);
                // goto LABEL_119;
                // goto LABEL_205;
                v236 = NativeSupport.raw(a1);
                // label LABEL_229:
                if ((v236 instanceof Pl) != 0) {
                    // goto LABEL_136;
                }
                // goto LABEL_183;
                v150 = NativeSupport.raw(a1);
                // goto LABEL_134;
            }
            NativeSupport.raw(a1, "a");
            v262 = v36.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (Boolean.class == 0) {
                // goto LABEL_114;
            }
            v54 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v38 = env;
            // label LABEL_115:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_116;
            NativeSupport.raw(a1, v56, 0, v57);
            v56[1] = v57;
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            v54 = env;
            if (Long.TYPE == 0) {
                // label LABEL_186:
                v130 = NativeSupport.raw(a1);
                // goto LABEL_116;
            }
            v63 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v56[2] = v63;
            v56[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_114;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            v68 = NativeSupport.raw(a1, 3, Object.class, 0, v56, v46);
            v68[0] = v36;
            v68[1] = "Y";
            v68[2] = v66;
            if (InternalUtil.class == 0) {
                // goto LABEL_114;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_114;
            }
            v256 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_114;
            }
            v256 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v74 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 72935, v74);
            // label LABEL_65:
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            v76 = NativeSupport.raw(a1, 4, Object.class, 0);
            v76[0] = v31;
            v76[1] = Pl.class;
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_114;
            }
            v82 = Long.valueOf();
            v76[2] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v83 = Long.valueOf();
            v76[3] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            // label LABEL_114:
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_116;
            if (v224 == 0) {
                // label LABEL_206:
                if (0 == 0) {
                    return false;
                }
                // label LABEL_5:
                PopLocalFrame(0);
                return false;
            }
            if (v89 != 0) {
                break;
            }
            if (0 >= 0xFF) {
            } else {
                v90 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (0 != 0) {
            // goto LABEL_5;
        }
    }

    // native EA: 0x46ef3d4eb340  ((Ljava/util/function/Predicate;)Z)
    // lift confidence: low
    public boolean c(Predicate arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v24;
            byte v29;
            long v31;
            long v34;
            long v36;
            long v38;
            long v39;
            long v46;
            long v48;
            long v54;
            long v56;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v82;
            long v83;
            byte v89;
            int v90;
            long v97;
            long v99;
            long v102;
            long v108;
            long v111;
            long v117;
            long v120;
            long v122;
            long v128;
            long v130;
            long v131;
            long v133;
            long v135;
            long v136;
            long v142;
            long v143;
            long v147;
            long v149;
            long v150;
            long v152;
            long v155;
            long v161;
            long v162;
            long v166;
            long v172;
            long v174;
            long v181;
            long v186;
            long v189;
            long v197;
            long v199;
            long v205;
            long v208;
            long v209;
            long v216;
            long v218;
            long v223;
            long v224;
            long v229;
            long v231;
            long v235;
            long v236;
            long v238;
            long v240;
            long v246;
            long v251;
            long v255;
            long v256;
            long v262;

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(72937, v256))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v97 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v99 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v102 = env;
            NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v99[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v99[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v108 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v255 = v97.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v111 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v117 = GetStaticObjectField(Long.class);
            v111[0] = v117;
            v111[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v120 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v122 = new Object[3];
            v122[0] = v97;
            v122[1] = "X";
            v122[2] = v120;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v256 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v256 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v128 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 72937, v128);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v10 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v15 = Long.valueOf();
        v10[0] = v15;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v10[1] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v20 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
        // label LABEL_4:
        if (0 == 0) {
            return false;
        }
        // goto LABEL_5;
        if (v22 == 0) {
            // label LABEL_148:
            // goto LABEL_149;
        }
        v24 = v22.method();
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
            if (v24 == 0) {
                // goto LABEL_148;
            }
            v29 = v24.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v29 == 0) {
                // goto LABEL_206;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            v31 = v24.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0c.class == 0) {
                // goto LABEL_4;
            }
            v34 = env;
            if ((NativeSupport.raw(a1, v31, C0c.class)) == 0) {
                // label LABEL_149:
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(72938, v256))) != 0) {
                // goto LABEL_65;
            }
            if (Object.class == 0) {
                // goto LABEL_114;
            }
            if (lookup == 0) {
                // goto LABEL_114;
            }
            v36 = Object.lookup();
            // goto LABEL_114;
            v38 = env;
            if (Class.class == 0) {
                // goto LABEL_115;
            }
            v39 = NativeSupport.raw(a1, 3, Class.class, 0);
            v38 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
            v38 = env;
            if (String.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v39, 1, String.class);
            v38 = env;
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v39, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_114;
            }
            v46 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            // goto LABEL_114;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_114;
            }
            v48 = env;
            if (self.findStatic == 0) {
                v130 = NativeSupport.raw(a1);
                // label LABEL_116:
                v133 = env;
                if (Pl.class == 0) {
                    // goto LABEL_182;
                }
                if ((NativeSupport.raw(a1, v130, Pl.class)) == 0) {
                    // goto LABEL_183;
                }
                if (((int)(NativeSupport.raw(72942, v256))) != 0) {
                    // label LABEL_119:
                    v135 = env;
                    if (Object.class == 0) {
                        v131 = NativeSupport.raw(a1);
                        v133 = env;
                        if ((NativeSupport.raw(a1, v131, Pl.class)) != 0) {
                            // goto LABEL_136;
                        }
                        // goto LABEL_183;
                        // label LABEL_182:
                        NativeSupport.raw(a1);
                        // goto LABEL_183;
                    }
                    v136 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v136[0] = v131;
                    if (Long.class == 0) {
                        // goto LABEL_133;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_133;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_133;
                    }
                    v142 = Long.valueOf();
                    v136[1] = v142;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    v143 = Long.valueOf();
                    v136[2] = v143;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_133;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_133;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_133;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_133;
                    }
                    v147 = InternalUtil.invokeSpread();
                    v149 = env;
                    if (NativeSupport.hasException()) {
                        v150 = NativeSupport.raw(a1);
                        // goto LABEL_134;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_133;
                    }
                    if (v147 != 0) {
                        Throw(v147);
                        // goto LABEL_133;
                    }
                    v238 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_133;
                    v150 = NativeSupport.raw(a1);
                    // label LABEL_134:
                    v133 = env;
                    if ((NativeSupport.raw(a1, v150, Pl.class)) != 0) {
                        // label LABEL_136:
                        if (((int)(NativeSupport.raw(72945, v256))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v172 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v174 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v174[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v174[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v174[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v181 = MethodType.methodType();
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
                            v172.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v186 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v189 = env;
                            NativeSupport.raw(a1, v186, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v186[1] = Long.TYPE;
                            v186[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v197 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v199 = new Object[3];
                            v199[0] = v172;
                            v199[1] = "X";
                            v199[2] = v197;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v256 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v256 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v205 = NewGlobalRef(v256);
                            v256 = sub_46EF4360ED20(a1, 72945, v205);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v155 = new Object[3];
                        v155[0] = v150;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v161 = Long.valueOf();
                        v155[1] = v161;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v162 = Long.valueOf();
                        v155[2] = v162;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v166 = InternalUtil.invokeSpread();
                        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                            // goto LABEL_4;
                        }
                        if (v166 == 0) {
                            // goto LABEL_148;
                        }
                        // label LABEL_147:
                        Throw(v166);
                        // goto LABEL_4;
                    }
                    // label LABEL_183:
                    Throw(v150);
                    // goto LABEL_4;
                    // goto LABEL_182;
                }
                if (Object.class == 0) {
                    // goto LABEL_133;
                }
                if (lookup == 0) {
                    // goto LABEL_133;
                }
                v152 = Object.lookup();
                // goto LABEL_133;
                v208 = env;
                v209 = NativeSupport.raw(a1, 3, Class.class, 0);
                v208 = env;
                NativeSupport.raw(a1, v209, 0, MethodHandles.Lookup.class);
                v208 = env;
                NativeSupport.raw(a1, v209, 1, String.class);
                v208 = env;
                NativeSupport.raw(a1, v209, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_133;
                }
                v216 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_133;
                }
                // goto LABEL_133;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_133;
                }
                v218 = env;
                if (self.findStatic == 0) {
                    v150 = NativeSupport.raw(a1);
                    // goto LABEL_134;
                }
                v251 = NativeSupport.raw(a1, "a");
                v152.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_133:
                    v150 = NativeSupport.exceptionOccurred();
                    // goto LABEL_134;
                }
                if (Pl.class == 0) {
                    v166 = NativeSupport.exceptionOccurred();
                    // goto LABEL_147;
                }
                v223 = env;
                v224 = NativeSupport.raw(a1, 3, Class.class, 0, v251, v216);
                v223 = env;
                NativeSupport.raw(a1, v224, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_205:
                    v236 = NativeSupport.exceptionOccurred();
                    // goto LABEL_229;
                }
                v229 = env;
                if (Long.TYPE == 0) {
                    v236 = NativeSupport.raw(a1);
                    // goto LABEL_229;
                }
                v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v224[1] = v231;
                v224[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_205;
                }
                v235 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_205;
                }
                v223 = env;
                v240 = NativeSupport.raw(a1, 3, Object.class, 0, v224);
                v240[0] = v152;
                v240[1] = "X";
                v240[2] = v235;
                v256 = InternalUtil.invokeMethodHandle();
                v256 = InternalUtil.spreadOf();
                v246 = NewGlobalRef(v256);
                v256 = sub_46EF4360ED20(a1, 72942, v246);
                // goto LABEL_119;
                // goto LABEL_205;
                v236 = NativeSupport.raw(a1);
                // label LABEL_229:
                if ((v236 instanceof Pl) != 0) {
                    // goto LABEL_136;
                }
                // goto LABEL_183;
                v150 = NativeSupport.raw(a1);
                // goto LABEL_134;
            }
            NativeSupport.raw(a1, "a");
            v262 = v36.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (Boolean.class == 0) {
                // goto LABEL_114;
            }
            v54 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v38 = env;
            // label LABEL_115:
            v130 = NativeSupport.raw(a1);
            // goto LABEL_116;
            NativeSupport.raw(a1, v56, 0, v57);
            v56[1] = v57;
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            v54 = env;
            if (Long.TYPE == 0) {
                // label LABEL_186:
                v130 = NativeSupport.raw(a1);
                // goto LABEL_116;
            }
            v63 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v56[2] = v63;
            v56[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_114;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            v68 = NativeSupport.raw(a1, 3, Object.class, 0, v56, v46);
            v68[0] = v36;
            v68[1] = "Y";
            v68[2] = v66;
            if (InternalUtil.class == 0) {
                // goto LABEL_114;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_114;
            }
            v256 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_114;
            }
            v256 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v74 = NewGlobalRef(v256);
            v256 = sub_46EF4360ED20(a1, 72938, v74);
            // label LABEL_65:
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            v76 = NativeSupport.raw(a1, 4, Object.class, 0);
            v76[0] = v31;
            v76[1] = Pl.class;
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            if (Long.class == 0) {
                // goto LABEL_114;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_114;
            }
            v82 = Long.valueOf();
            v76[2] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            v83 = Long.valueOf();
            v76[3] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_114;
            }
            // label LABEL_114:
            v130 = NativeSupport.exceptionOccurred();
            // goto LABEL_116;
            if (v224 == 0) {
                // label LABEL_206:
                if (0 == 0) {
                    return false;
                }
                // label LABEL_5:
                PopLocalFrame(0);
                return false;
            }
            if (v89 != 0) {
                break;
            }
            if (0 >= 0xFF) {
            } else {
                v90 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        if (0 != 0) {
            // goto LABEL_5;
        }
    }

    // native EA: 0x46ef3d4eddb0  ((La/CNH;)I)
    // lift confidence: low
    public int L(CNH arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            int v27;
            byte v29;
            long v31;
            long v34;
            long v36;
            long v38;
            long v39;
            long v46;
            long v48;
            long v54;
            long v56;
            long v57;
            long v63;
            long v66;
            long v68;
            long v74;
            long v76;
            long v82;
            long v83;
            byte v89;
            long v91;
            long v93;
            long v94;
            long v101;
            long v103;
            long v107;
            long v112;
            long v114;
            long v117;
            long v119;
            long v125;
            long v127;
            long v128;
            long v134;
            long v135;
            long v140;
            long v142;
            long v144;
            long v151;
            long v159;
            long v160;
            long v165;
            long v168;
            long v170;
            long v176;
            long v179;
            long v185;
            long v186;
            int v192;
            int v193;
            long v200;
            long v202;
            long v205;
            long v211;
            long v214;
            long v220;
            long v223;
            long v225;
            long v231;
            long v233;
            long v234;
            long v237;
            long v239;
            long v240;
            long v246;
            long v247;
            long v251;
            long v253;
            long v254;
            long v256;
            long v262;
            long v269;
            long v271;
            long v276;
            long v277;
            long v282;
            long v284;
            long v288;
            long v289;
            long v292;
            long v298;
            long v299;
            long v303;
            long v305;
            long v306;
            long v308;
            long v310;
            long v317;
            long v319;
            long v324;
            long v325;
            long v330;
            long v332;
            long v336;
            long v337;
            long v340;
            long v346;
            long v347;
            long v351;
            long v354;
            long v356;
            long v363;
            long v368;
            long v371;
            long v379;
            long v381;
            long v387;
            long v389;
            long v391;
            long v393;
            long v399;
            long v402;
            long v408;
            long v410;
            long v413;
            long v415;
            long v422;
            long v423;
            long v427;
            long v432;

        if (((int)(NativeSupport.raw(72943, v422))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v200 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v202 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v205 = env;
            NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v202[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v202[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v211 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v423 = v200.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v214 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v220 = GetStaticObjectField(Long.class);
            v214[0] = v220;
            v214[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v223 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v225 = new Object[3];
            v225[0] = v200;
            v225[1] = "X";
            v225[2] = v223;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v422 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v422 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v231 = NewGlobalRef(v422);
            v422 = sub_46EF4360ED20(a1, 72943, v231);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self.E == 0) {
            // label LABEL_302:
            // label LABEL_303:
            // goto LABEL_4;
        }
        v24 = self.E.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        do {
            if (self.hasNext == 0) {
                break;
            }
            if (v24 == 0) {
                // goto LABEL_302;
            }
            v29 = v24.hasNext();
            if (NativeSupport.hasException()) {
                break;
            }
            if (v29 == 0) {
                // goto LABEL_265;
            }
            if (self.next == 0) {
                break;
            }
            v31 = v24.next();
            if (NativeSupport.hasException()) {
                break;
            }
            if (C0c.class == 0) {
                break;
            }
            v34 = env;
            if ((NativeSupport.raw(a1, v31, C0c.class)) == 0) {
                // goto LABEL_303;
            }
            if (((int)(NativeSupport.raw(72944, v422))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_199;
                }
                if (lookup == 0) {
                    // goto LABEL_199;
                }
                v36 = Object.lookup();
                // goto LABEL_199;
                v38 = env;
                if (Class.class == 0) {
                    // goto LABEL_201;
                }
                v39 = NativeSupport.raw(a1, 3, Class.class, 0);
                v38 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, v39, 0, MethodHandles.Lookup.class);
                v38 = env;
                if (String.class == 0) {
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, v39, 1, String.class);
                v38 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_201;
                }
                NativeSupport.raw(a1, v39, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_199;
                }
                v46 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                // goto LABEL_199;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_199;
                }
                v48 = env;
                if (self.findStatic == 0) {
                    v233 = NativeSupport.raw(a1);
                    // label LABEL_202:
                    v237 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_305;
                    }
                    if ((NativeSupport.raw(a1, v233, Pl.class)) == 0) {
                        // goto LABEL_306;
                    }
                    if (((int)(NativeSupport.raw(72948, v422))) != 0) {
                        // goto LABEL_205;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_219;
                    }
                    if (lookup == 0) {
                        // goto LABEL_219;
                    }
                    v256 = Object.lookup();
                    // goto LABEL_219;
                    v239 = env;
                    if (Class.class == 0) {
                        // goto LABEL_246;
                    }
                    v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v239 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_246;
                    }
                    NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
                    v239 = env;
                    if (String.class == 0) {
                        // goto LABEL_246;
                    }
                    NativeSupport.raw(a1, v262, 1, String.class);
                    v239 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_246;
                    }
                    NativeSupport.raw(a1, v262, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_219;
                    }
                    v269 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_219;
                    }
                    // goto LABEL_219;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_219;
                    }
                    v271 = env;
                    if (self.findStatic == 0) {
                        v254 = NativeSupport.raw(a1);
                        // goto LABEL_247;
                    }
                    v413 = NativeSupport.raw(a1, "a");
                    v256.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_219;
                    }
                    v276 = env;
                    if (Class.class == 0) {
                        // goto LABEL_361;
                    }
                    v277 = NativeSupport.raw(a1, 3, Class.class, 0, v413, v269);
                    v276 = env;
                    if (Object.class == 0) {
                        // goto LABEL_361;
                    }
                    NativeSupport.raw(a1, v277, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_245;
                    }
                    v282 = env;
                    if (Long.TYPE != 0) {
                        v284 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v277[1] = v284;
                        v277[2] = Long.TYPE;
                        // label LABEL_245:
                        // goto LABEL_362;
                        v276 = env;
                        v393 = NativeSupport.raw(a1, 3, Object.class, 0, v277);
                        v393[0] = v256;
                        v393[1] = "X";
                        v393[2] = v288;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_245;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_245;
                        }
                        v422 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_245;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_245;
                        }
                        v422 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_245;
                        }
                        v399 = NewGlobalRef(v422);
                        v422 = sub_46EF4360ED20(a1, 72948, v399);
                        // label LABEL_205:
                        v239 = env;
                        v240 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v240[0] = v233;
                        v246 = Long.valueOf();
                        v240[1] = v246;
                        v247 = Long.valueOf();
                        v240[2] = v247;
                        v251 = InternalUtil.invokeSpread();
                        v253 = env;
                        if (NativeSupport.hasException()) {
                            v254 = NativeSupport.raw(a1);
                            // goto LABEL_247;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v251 != 0) {
                                Throw(v251);
                                // goto LABEL_219;
                            }
                            v389 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_219;
                            v254 = NativeSupport.raw(a1);
                            // label LABEL_247:
                            v237 = env;
                            if ((NativeSupport.raw(a1, v254, Pl.class)) != 0) {
                                // goto LABEL_249;
                            }
                            // label LABEL_306:
                            Throw(v254);
                            break;
                            // label LABEL_305:
                            NativeSupport.raw(a1);
                            // goto LABEL_306;
                        }
                        // label LABEL_219:
                        v254 = NativeSupport.exceptionOccurred();
                        // goto LABEL_247;
                        // label LABEL_246:
                        v254 = NativeSupport.raw(a1);
                        // goto LABEL_247;
                        // label LABEL_361:
                        v289 = NativeSupport.raw(a1);
                    } else {
                        v289 = NativeSupport.raw(a1);
                    }
                    // label LABEL_362:
                    if ((v289 instanceof Pl) == 0) {
                        // goto LABEL_306;
                    }
                    // label LABEL_249:
                    if (((int)(NativeSupport.raw(72950, v422))) != 0) {
                        // label LABEL_250:
                        v127 = env;
                        v292 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v292[0] = v289;
                        v298 = Long.valueOf();
                        v292[1] = v298;
                        v299 = Long.valueOf();
                        v292[2] = v299;
                        v303 = InternalUtil.invokeSpread();
                        v305 = env;
                        if (NativeSupport.hasException()) {
                            v306 = NativeSupport.raw(a1);
                            // goto LABEL_288;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v303 != 0) {
                                Throw(v303);
                                // goto LABEL_264;
                            }
                            v391 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_264;
                            v306 = NativeSupport.raw(a1);
                            // label LABEL_288:
                            v237 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_305;
                            }
                            if ((NativeSupport.raw(a1, v306, Pl.class)) == 0) {
                                // goto LABEL_306;
                            }
                            // label LABEL_290:
                            if (((int)(NativeSupport.raw(72956, v422))) == 0) {
                                if (Object.class == 0) {
                                    break;
                                }
                                if (lookup == 0) {
                                    break;
                                }
                                v354 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                break;
                                if (Class.class == 0) {
                                    break;
                                }
                                v356 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    break;
                                }
                                v356[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    break;
                                }
                                v356[1] = String.class;
                                if (MethodType.class == 0) {
                                    break;
                                }
                                v356[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    break;
                                }
                                v363 = MethodType.methodType();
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
                                v354.findStatic();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                break;
                                if (Class.class == 0) {
                                    break;
                                }
                                v368 = new Class[3];
                                if (Object.class == 0) {
                                    break;
                                }
                                v371 = env;
                                NativeSupport.raw(a1, v368, 0, Object.class);
                                if (Long.class == 0) {
                                    break;
                                }
                                if (Long.TYPE == 0) {
                                    break;
                                }
                                v368[1] = Long.TYPE;
                                v368[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    break;
                                }
                                v379 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (Object.class == 0) {
                                    break;
                                }
                                v381 = new Object[3];
                                v381[0] = v354;
                                v381[1] = "X";
                                v381[2] = v379;
                                if (InternalUtil.class == 0) {
                                    break;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    break;
                                }
                                v422 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    break;
                                }
                                v422 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v387 = NewGlobalRef(v422);
                                v422 = sub_46EF4360ED20(a1, 72956, v387);
                            }
                            if (Object.class == 0) {
                                break;
                            }
                            v340 = new Object[3];
                            v340[0] = v306;
                            if (Long.class == 0) {
                                break;
                            }
                            if (Long.valueOf == 0) {
                                break;
                            }
                            v346 = Long.valueOf();
                            v340[1] = v346;
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            v347 = Long.valueOf();
                            v340[2] = v347;
                            if (NativeSupport.hasException()) {
                                break;
                            }
                            if (InternalUtil.class == 0) {
                                break;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                break;
                            }
                            v351 = InternalUtil.invokeSpread();
                            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                                break;
                            }
                            if (v351 == 0) {
                                // goto LABEL_302;
                            }
                            // label LABEL_301:
                            Throw(v351);
                            break;
                        }
                        // label LABEL_264:
                        v306 = NativeSupport.exceptionOccurred();
                        // goto LABEL_288;
                        // label LABEL_287:
                        v306 = NativeSupport.raw(a1);
                        // goto LABEL_288;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_264;
                    }
                    if (lookup == 0) {
                        // goto LABEL_264;
                    }
                    v308 = Object.lookup();
                    // goto LABEL_264;
                    v127 = env;
                    if (Class.class == 0) {
                        // goto LABEL_287;
                    }
                    v310 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v127 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_287;
                    }
                    NativeSupport.raw(a1, v310, 0, MethodHandles.Lookup.class);
                    v127 = env;
                    if (String.class == 0) {
                        // goto LABEL_287;
                    }
                    NativeSupport.raw(a1, v310, 1, String.class);
                    v127 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_287;
                    }
                    NativeSupport.raw(a1, v310, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_264;
                    }
                    v317 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    // goto LABEL_264;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_264;
                    }
                    v319 = env;
                    if (self.findStatic == 0) {
                        v306 = NativeSupport.raw(a1);
                        // goto LABEL_288;
                    }
                    v415 = NativeSupport.raw(a1, "a");
                    v308.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    v324 = env;
                    if (Class.class == 0) {
                        // goto LABEL_372;
                    }
                    v325 = NativeSupport.raw(a1, 3, Class.class, 0, v415, v317);
                    v324 = env;
                    if (Object.class == 0) {
                        // goto LABEL_372;
                    }
                    NativeSupport.raw(a1, v325, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_286;
                    }
                    v330 = env;
                    if (Long.TYPE == 0) {
                        v337 = NativeSupport.raw(a1);
                        // goto LABEL_373;
                    }
                    v332 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v325[1] = v332;
                    v325[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_286;
                    }
                    v336 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_286;
                    }
                    v324 = env;
                    if (Object.class != 0) {
                        v402 = NativeSupport.raw(a1, 3, Object.class, 0, v325);
                        v402[0] = v308;
                        v402[1] = "X";
                        v402[2] = v336;
                        v422 = InternalUtil.invokeMethodHandle();
                        v422 = InternalUtil.spreadOf();
                        v408 = NewGlobalRef(v422);
                        v422 = sub_46EF4360ED20(a1, 72950, v408);
                        // goto LABEL_250;
                        // label LABEL_286:
                        v337 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_372:
                        v337 = NativeSupport.raw(a1);
                    }
                    // label LABEL_373:
                    if ((v337 instanceof Pl) == 0) {
                        // goto LABEL_306;
                    }
                    // goto LABEL_290;
                    v351 = NativeSupport.exceptionOccurred();
                    // goto LABEL_301;
                }
                NativeSupport.raw(a1, "a");
                v427 = v36.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_199;
                }
                v54 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_226;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v38 = env;
                // label LABEL_201:
                v233 = NativeSupport.raw(a1);
                // goto LABEL_202;
                NativeSupport.raw(a1, v56, 0, v57);
                v56[1] = v57;
                if (Long.class == 0) {
                    // goto LABEL_199;
                }
                v54 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_226:
                    v233 = NativeSupport.raw(a1);
                    // goto LABEL_202;
                }
                v63 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v56[2] = v63;
                v56[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_199;
                }
                v66 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v38 = env;
                if (Object.class == 0) {
                    // goto LABEL_201;
                }
                v68 = NativeSupport.raw(a1, 3, Object.class, 0, v56, v46);
                v68[0] = v36;
                v68[1] = "Y";
                v68[2] = v66;
                if (InternalUtil.class == 0) {
                    // goto LABEL_199;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_199;
                }
                v422 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_199;
                }
                v422 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_199;
                }
                v74 = NewGlobalRef(v422);
                v422 = sub_46EF4360ED20(a1, 72944, v74);
            }
            v38 = env;
            if (Object.class == 0) {
                // goto LABEL_201;
            }
            v76 = NativeSupport.raw(a1, 4, Object.class, 0);
            v76[0] = v31;
            v76[1] = v325;
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            if (Long.class == 0) {
                // goto LABEL_199;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_199;
            }
            v82 = Long.valueOf();
            v76[2] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            v83 = Long.valueOf();
            v76[3] = v83;
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            // label LABEL_199:
            v233 = NativeSupport.exceptionOccurred();
            // goto LABEL_202;
            if (v20 == 0) {
                // label LABEL_265:
                if (0 != 0) {
                    // goto LABEL_5;
                }
                return 0;
            }
            if (v89 != 0) {
                if (((int)(NativeSupport.raw(72952, v422))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_200;
                    }
                    if (lookup == 0) {
                        // goto LABEL_200;
                    }
                    v91 = Object.lookup();
                    // goto LABEL_200;
                    v93 = env;
                    if (Class.class == 0) {
                        // goto LABEL_221;
                    }
                    v94 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v93 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_221;
                    }
                    NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
                    v93 = env;
                    if (String.class == 0) {
                        // goto LABEL_221;
                    }
                    NativeSupport.raw(a1, v94, 1, String.class);
                    v93 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_221;
                    }
                    NativeSupport.raw(a1, v94, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_200;
                    }
                    v101 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_200;
                    }
                    // goto LABEL_200;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_200;
                    }
                    v103 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_337;
                    }
                    v410 = NativeSupport.raw(a1, "a");
                    v427 = v91.findStatic();
                    // goto LABEL_200;
                    v93 = env;
                    if (Class.class == 0) {
                        // goto LABEL_221;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0, v410, v101);
                    v93 = env;
                    if (Object.class == 0) {
                        // goto LABEL_221;
                    }
                    NativeSupport.raw(a1, v107, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_200;
                    }
                    v112 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_335:
                        v234 = NativeSupport.raw(a1);
                        // goto LABEL_222;
                    }
                    v114 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v107[1] = v114;
                    v107[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_200;
                    }
                    v117 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_200;
                    }
                    v93 = env;
                    if (Object.class == 0) {
                        // goto LABEL_221;
                    }
                    v119 = NativeSupport.raw(a1, 3, Object.class, 0, v107);
                    v119[0] = v91;
                    v119[1] = "Y";
                    v119[2] = v117;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_200;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_200;
                    }
                    v422 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_200;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_200;
                    }
                    v422 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_200;
                    }
                    v125 = NewGlobalRef(v422);
                    v422 = sub_46EF4360ED20(a1, 72952, v125);
                }
                v127 = env;
                if (Object.class == 0) {
                    // goto LABEL_287;
                }
                v128 = NativeSupport.raw(a1, 3, Object.class, 0);
                v128[0] = v31;
                if (Long.class == 0) {
                    // goto LABEL_264;
                }
                if (Long.class == 0) {
                    // goto LABEL_264;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_264;
                }
                v134 = Long.valueOf();
                v128[1] = v134;
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                v135 = Long.valueOf();
                v128[2] = v135;
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_264;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_264;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_264;
                }
                v427 = InternalUtil.invokeSpread();
                v140 = env;
                if (NativeSupport.hasException()) {
                    v234 = NativeSupport.raw(a1);
                    // goto LABEL_222;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_200;
                }
                if (((int)(NativeSupport.raw(72954, v422))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_200;
                    }
                    if (lookup == 0) {
                        // goto LABEL_200;
                    }
                    v142 = Object.lookup();
                    // goto LABEL_200;
                    v93 = env;
                    if (Class.class == 0) {
                        // goto LABEL_221;
                    }
                    v144 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v93 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_221;
                    }
                    NativeSupport.raw(a1, v144, 0, MethodHandles.Lookup.class);
                    v93 = env;
                    if (String.class == 0) {
                        // goto LABEL_221;
                    }
                    NativeSupport.raw(a1, v144, 1, String.class);
                    v93 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_221;
                    }
                    NativeSupport.raw(a1, v144, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_200;
                    }
                    v151 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_200;
                    }
                    // goto LABEL_200;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_200;
                    }
                    v103 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_337:
                        v234 = NativeSupport.raw(a1);
                        // label LABEL_222:
                        v237 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_305;
                        }
                        if ((NativeSupport.raw(a1, v234, Pl.class)) == 0) {
                            // goto LABEL_306;
                        }
                        // goto LABEL_290;
                    }
                    NativeSupport.raw(a1, "a");
                    v432 = v142.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_200;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_200;
                    }
                    v112 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_335;
                    }
                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v93 = env;
                    // label LABEL_221:
                    v234 = NativeSupport.raw(a1);
                    // goto LABEL_222;
                    NativeSupport.raw(a1, v159, 0, v160);
                    if (Long.class == 0) {
                        // goto LABEL_200;
                    }
                    v112 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_335;
                    }
                    v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v159[1] = v165;
                    v159[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_200;
                    }
                    v168 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_200;
                    }
                    v93 = env;
                    if (Object.class == 0) {
                        // goto LABEL_221;
                    }
                    v170 = NativeSupport.raw(a1, 3, Object.class, 0, v159, v151);
                    v170[0] = v142;
                    v170[1] = "Y";
                    v170[2] = v168;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_200;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_200;
                    }
                    v422 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_200;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_200;
                    }
                    v422 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_200;
                    }
                    v176 = NewGlobalRef(v422);
                    v422 = sub_46EF4360ED20(a1, 72954, v176);
                }
                v127 = env;
                if (Object.class == 0) {
                    // goto LABEL_287;
                }
                v179 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
                v179[0] = v427;
                if (Long.class == 0) {
                    // goto LABEL_264;
                }
                if (Long.class == 0) {
                    // goto LABEL_264;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_264;
                }
                v185 = Long.valueOf();
                v179[1] = v185;
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                v186 = Long.valueOf();
                v179[2] = v186;
                if (NativeSupport.hasException()) {
                    // goto LABEL_200;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_264;
                }
                // label LABEL_200:
                v234 = NativeSupport.exceptionOccurred();
                // goto LABEL_222;
                v27 = 0 + v192;
        }
            if (0 >= 0xFF) {
            } else {
                v193 = 0 + 1;
            }
        } while (Iterator.class != 0);
        // label LABEL_4:
        if (0 != 0) {
            // label LABEL_5:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d4f2500  (()Ljava/util/List;)
    // lift confidence: low
    public List A() {
            long v7;
            long v9;
            long v18;
            long v23;
            long v24;
            long v28;
            long v38;
            long v40;
            long v41;
            long v44;
            long v48;
            long v50;
            long v55;
            long v60;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v81;
            long v82;
            long v86;
            int v88;
            long v95;
            long v97;
            long v100;
            long v105;
            long v119;
            long v121;
            long v127;
            long v129;
            long v131;
            long v132;
            long v138;
            long v139;
            long v143;
            long v146;
            long v147;
            long v154;
            long v156;
            long v161;
            long v162;
            long v166;
            long v169;
            long v171;
            long v178;
            long v183;
            long v192;
            long v194;
            long v200;
            long v204;
            long v211;
            long v213;
            long v219;
            long v221;
            long v226;
            long v229;
            long v231;
            long v237;
            long v240;
            long v246;
            long v247;
            long v252;
            long v254;
            long v256;
            long v259;
            long v263;
            long v271;
            long v277;
            long v280;
            long v282;
            long v288;
            long v291;
            long v293;
            long v300;
            long v305;
            long v314;
            long v316;
            long v322;
            long v331;
            long v332;
            long v333;
            long v334;
            long v336;
            long v337;
            long v338;
            long v343;

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v7 = Nt.b ^ 0x5CBC361F1F32;
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        v9 = new ArrayList();
        if (v9 == 0) {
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
        if (self.E == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.size == 0) {
            // goto LABEL_4;
        }
        if (self.E == 0) {
            // goto LABEL_171;
        }
        v334 = self.E.size();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v9 == 0) {
            // goto LABEL_171;
        }
        super.<init>(v334);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(72946, v331))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v95 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v97 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v100 = env;
            NativeSupport.raw(a1, v97, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v97[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v97[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v105 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Nt.class == 0) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v337 = v95.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v338 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v338[0] = Long.TYPE;
            v338[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v119 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v121 = new Object[3];
            v121[0] = v95;
            v121[1] = "X";
            v121[2] = v119;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v331 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v331 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v127 = NewGlobalRef(v331);
            v331 = sub_46EF4360ED20(a1, 72946, v127);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v18 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v23 = Long.valueOf();
        v18[0] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v24 = Long.valueOf();
        v18[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v28 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (self.E == 0) {
            // label LABEL_171:
            // label LABEL_172:
            // goto LABEL_4;
        }
        v333 = self.E.iterator();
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
            if (v333 == 0) {
                // goto LABEL_171;
            }
            v332 = (int)(v333.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v332) == 0) {
                break;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v333 == 0) {
                // goto LABEL_171;
            }
            v332 = v333.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (C0c.class == 0) {
                // goto LABEL_4;
            }
            if ((v332 instanceof C0c) == 0) {
                // goto LABEL_172;
            }
            if (v28 == 0) {
                // goto LABEL_132;
            }
            if (((int)(NativeSupport.raw(72947, v331))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_156;
                }
                if (lookup == 0) {
                    // goto LABEL_156;
                }
                v38 = Object.lookup();
                // goto LABEL_156;
                v40 = env;
                if (Class.class == 0) {
                    // goto LABEL_130;
                }
                v41 = NativeSupport.raw(a1, 3, Class.class, 0);
                v40 = env;
                // label LABEL_130:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_157;
                NativeSupport.raw(a1, v41, 2, v44);
                if (methodType == 0) {
                    // goto LABEL_156;
                }
                v48 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
                // goto LABEL_156;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_156;
                }
                v50 = env;
                if (self.findStatic == 0) {
                    v129 = NativeSupport.raw(a1);
                    // goto LABEL_157;
                }
                v322 = NativeSupport.raw(a1, "a");
                v343 = v38.findStatic();
                // goto LABEL_156;
                v40 = env;
                if (Class.class == 0) {
                    // goto LABEL_130;
                }
                v55 = NativeSupport.raw(a1, 3, Class.class, 0, v322, v48, MethodHandles.Lookup.class, v331);
                v40 = env;
                if (Object.class == 0) {
                    // goto LABEL_130;
                }
                NativeSupport.raw(a1, v55, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_156;
                }
                v60 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_202;
                }
                v62 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v55[1] = v62;
                v55[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_156;
                }
                v65 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
                v40 = env;
                if (Object.class == 0) {
                    // goto LABEL_130;
                }
                v67 = NativeSupport.raw(a1, 3, Object.class, 0, v55);
                v67[0] = v38;
                v67[1] = "Y";
                v67[2] = v65;
                if (InternalUtil.class == 0) {
                    // goto LABEL_156;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_156;
                }
                v331 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_156;
                }
                v331 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_156;
                }
                v73 = NewGlobalRef(v331);
                v331 = sub_46EF4360ED20(a1, 72947, v73);
            }
            v40 = env;
            if (Object.class == 0) {
                // goto LABEL_130;
            }
            v75 = NativeSupport.raw(a1, 3, Object.class, 0);
            v75[0] = v332;
            if (Long.class == 0) {
                // goto LABEL_156;
            }
            if (Long.class == 0) {
                // goto LABEL_156;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_156;
            }
            v81 = Long.valueOf();
            v75[1] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            v82 = Long.valueOf();
            v75[2] = v82;
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_156;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_156;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_156;
            }
            v86 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (ArrayList.class == 0) {
                // goto LABEL_156;
            }
            if (self.add == 0) {
                // goto LABEL_156;
            }
            if (v9 == 0) {
                v60 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_156:
                    v129 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_202:
                    v129 = NativeSupport.raw(a1);
                }
                // label LABEL_157:
                v154 = env;
                if ((NativeSupport.raw(a1, v129, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(72949, v331))) != 0) {
                        // goto LABEL_160;
                    }
                    v169 = Object.lookup();
                    v171 = new Class[3];
                    v171[0] = MethodHandles.Lookup.class;
                    v171[1] = String.class;
                    v171[2] = MethodType.class;
                    v178 = MethodType.methodType();
                    v169.findStatic();
                    v183 = new Class[3];
                    v183[0] = Object.class;
                    v183[1] = Long.TYPE;
                    v183[2] = Long.TYPE;
                    v192 = MethodType.methodType();
                    v194 = new Object[3];
                    v194[0] = v169;
                    v194[1] = "X";
                    v194[2] = v192;
                    v331 = InternalUtil.invokeMethodHandle();
                    v331 = InternalUtil.spreadOf();
                    v200 = NewGlobalRef(v331);
                    // goto LABEL_305;
                    // goto LABEL_4;
                }
                // label LABEL_307:
                Throw(v129);
                // goto LABEL_4;
                // label LABEL_306:
                NativeSupport.raw(a1);
                // goto LABEL_307;
            }
            v332 = v129.add(&0x52DB3258EED48C7A);
            if (NativeSupport.hasException()) {
                // goto LABEL_156;
            }
            if (0 >= 0xFF) {
            } else {
                v88 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        // label LABEL_132:
        if (((int)(NativeSupport.raw(72951, v331))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_152;
            }
            if (lookup == 0) {
                // goto LABEL_152;
            }
            v146 = Object.lookup();
            // goto LABEL_152;
            v131 = env;
            if (Class.class == 0) {
                // goto LABEL_273;
            }
            v204 = NativeSupport.raw(a1, 3, Class.class, 0);
            v131 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v204, 0, MethodHandles.Lookup.class);
            v131 = env;
            if (String.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v204, 1, String.class);
            v131 = env;
            if (MethodType.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v204, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_152;
            }
            v211 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            // goto LABEL_152;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_152;
            }
            v213 = env;
            if (self.findStatic == 0) {
                // goto LABEL_308;
            }
            NativeSupport.raw(a1, "a");
            v146.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (Boolean.class == 0) {
                // goto LABEL_152;
            }
            v219 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_309;
            }
            v336 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v131 = env;
            if (Class.class == 0) {
                // goto LABEL_273;
            }
            v221 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_152;
            }
            v219 = env;
            if (Long.TYPE == 0) {
                // label LABEL_309:
                v147 = NativeSupport.raw(a1);
                // goto LABEL_274;
            }
            v226 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v221[0] = v226;
            v221[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_152;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            v131 = env;
            if (Object.class == 0) {
                // goto LABEL_273;
            }
            v231 = NativeSupport.raw(a1, 3, Object.class, 0, v221, v211);
            v231[0] = v146;
            v231[1] = "X";
            v231[2] = v229;
            if (InternalUtil.class == 0) {
                // goto LABEL_152;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_152;
            }
            v331 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_152;
            }
            v331 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_152;
            }
            v237 = NewGlobalRef(v331);
            v331 = sub_46EF4360ED20(a1, 72951, v237);
        }
        v131 = env;
        if (Object.class == 0) {
            // goto LABEL_273;
        }
        v132 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_152;
        }
        if (Long.class == 0) {
            // goto LABEL_152;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_152;
        }
        v138 = Long.valueOf();
        v132[0] = v138;
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        v139 = Long.valueOf();
        v132[1] = v139;
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_152;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_152;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_152;
        }
        v143 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        if (Boolean.class == 0) {
            // goto LABEL_152;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_152;
        }
        v333 = (int)(v143.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        if (((int)v333) != 0) {
            // goto LABEL_147;
        }
        v333 = 1;
        if (String.class == 0) {
            // goto LABEL_152;
        }
        v333 = new String[(int)v333];
        if (v333 == 0) {
            // goto LABEL_152;
        }
        if (((int)(NativeSupport.raw(72953, v331))) != 0) {
            // goto LABEL_232;
        }
        if (Object.class == 0) {
            // goto LABEL_152;
        }
        if (lookup == 0) {
            // goto LABEL_152;
        }
        v254 = Object.lookup();
        // goto LABEL_152;
        v131 = env;
        if (Class.class == 0) {
            // goto LABEL_273;
        }
        v256 = NativeSupport.raw(a1, 3, Class.class, 0);
        v131 = env;
        // label LABEL_273:
        v147 = NativeSupport.raw(a1);
        // goto LABEL_274;
        NativeSupport.raw(a1, v256, 2, v259);
        if (methodType == 0) {
            // goto LABEL_152;
        }
        v263 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        // goto LABEL_152;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_152;
        }
        v213 = env;
        if (self.findStatic == 0) {
            // label LABEL_308:
            v147 = NativeSupport.raw(a1);
            // goto LABEL_274;
        }
        NativeSupport.raw(a1, "a");
        v336 = v254.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        if (Void.class == 0) {
            // goto LABEL_152;
        }
        v219 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_309;
        }
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v131 = env;
        if (Class.class == 0) {
            // goto LABEL_273;
        }
        v271 = NativeSupport.raw(a1, 3, Class.class, 0);
        v131 = env;
        if (Object.class == 0) {
            // goto LABEL_273;
        }
        NativeSupport.raw(a1, v271, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_152;
        }
        v219 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_309;
        }
        v277 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v271[1] = v277;
        v271[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_152;
        }
        v280 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        v131 = env;
        if (Object.class == 0) {
            // goto LABEL_273;
        }
        v282 = NativeSupport.raw(a1, 3, Object.class, 0, v271, v263);
        v282[0] = v254;
        v282[1] = "X";
        v282[2] = v280;
        if (InternalUtil.class == 0) {
            // goto LABEL_152;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_152;
        }
        v331 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_152;
        }
        v331 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        v288 = NewGlobalRef(v331);
        v331 = sub_46EF4360ED20(a1, 72953, v288);
        // label LABEL_232:
        v131 = env;
        if (Object.class == 0) {
            // goto LABEL_273;
        }
        v240 = NativeSupport.raw(a1, 3, Object.class, 0);
        v240[0] = v333;
        v246 = Long.valueOf();
        v240[1] = v246;
        v247 = Long.valueOf();
        v240[2] = v247;
        InternalUtil.invokeSpread();
        v252 = env;
        if (NativeSupport.hasException()) {
            v147 = NativeSupport.raw(a1);
            // goto LABEL_274;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            // label LABEL_147:
            if (0 != 0) {
                PopLocalFrame(v9);
            }
            return null;
        }
        // label LABEL_152:
        v147 = NativeSupport.exceptionOccurred();
        // label LABEL_274:
        v154 = env;
        if (Pl.class == 0) {
            // goto LABEL_306;
        }
        if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
            // goto LABEL_307;
        }
        if (((int)(NativeSupport.raw(72955, v331))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v291 = Object.lookup();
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
            v300 = MethodType.methodType();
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
            v291.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v305 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v305[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v305[1] = Long.TYPE;
            v305[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v314 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v316 = new Object[3];
            v316[0] = v291;
            v316[1] = "X";
            v316[2] = v314;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v331 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v331 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v200 = NewGlobalRef(v331);
            // label LABEL_305:
            v331 = sub_46EF4360ED20(a1, 72955, v200);
        }
        // label LABEL_160:
        v156 = new Object[3];
        v156[0] = v147;
        v161 = Long.valueOf();
        v156[1] = v161;
        v162 = Long.valueOf();
        v156[2] = v162;
        v166 = InternalUtil.invokeSpread();
        if (v166 == 0) {
            // goto LABEL_171;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    public Nt M(Nt arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d4f6310  ((La/C0c;)La/Nt;)
    // lift confidence: low
    public Nt e(C0c arg0) {
            long v7;
            long v17;
            long v22;

        v7 = new ArrayList();
        if (v7 != 0) {
            super.<init>(self.E);
            if (v7 == 0) {
                // label LABEL_21:
                return null;
            }
            v22 = v7.add(arg0);
            v17 = new Nt();
            if (v17 != 0) {
                if (v17 != 0) {
                    super.<init>(v7);
                    return null;
                }
                // goto LABEL_21;
            }
        }
    }

    public Nt(List arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3d4f6670  (([Ljava/lang/String;)V)
    // lift confidence: high
    public static void d(String[] arg0) {
        Nt.x = arg0;
    }

    public static String[] o() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d4f6700  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d4f9170  ((JJ)I)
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
        if (Nt.class == 0) {
            // goto LABEL_138;
        }
        if (Nt.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Nt.e == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Nt.e.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Nt.e[0] != 0) {
            // goto LABEL_7;
        }
        if (Nt.class == 0) {
            // goto LABEL_138;
        }
        if (Nt.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Nt.d == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Nt.d.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Nt.d[0] != 0) && ((Nt.d[0] instanceof String) != 0)) {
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
                    v62 = ((-39) + ((v5 >> 35) & 0x7F)) + ((((-39) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Nt.d[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Nt.d[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Nt.d[0].toCharArray();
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
                        if (Nt.class == 0) {
                            break;
                        }
                        if (Nt.e == 0) {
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
                        if (Nt.e == 0) {
                            // goto LABEL_135;
                        }
                        Nt.e[(int)v6] = v50;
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

    // native EA: 0x46ef3d4f6710  (()V)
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
            Object[] v180 = new Object[4];
            Object[] v183 = new Object[4];
            Object[] v186 = new Object[3];
            Object[] v188 = new Object[4];
            Object[] v190 = new Object[4];
            Object[] v192 = new Object[5];
            Object[] v195 = new Object[8];
            Object[] v198 = new Object[8];
            Object[] v201 = new Object[8];
            Object[] v204 = new Object[4];
            Object[] v205 = new Object[8];
            Object[] v207 = new Object[8];
            Object[] v209 = new Object[6];
            Object[] v210 = new Object[6];
            Object[] v211 = new Object[6];
            Object[] v212 = new Object[6];
            Object[] v213 = new Object[6];
            Object[] v214 = new Object[11];

        if (((int)(NativeSupport.raw(72957, v147))) != 0) {
            if (Nt.d == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x2C005A002A0011);
            v147 = v38.intern();
            v40 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(env, 72957, v40);
            if (Nt.d == 0) {
                // goto LABEL_65;
            }
        }
        Nt.d[0] = v147;
        if (((int)(NativeSupport.raw(72958, v146))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            v146 = v42.intern();
            v44 = NewGlobalRef(v146);
            v146 = sub_46EF4360ED20(env, 72958, v44);
        }
        Nt.d[1] = v146;
        if (((int)(NativeSupport.raw(72959, v145))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v145 = v45.intern();
            v47 = NewGlobalRef(v145);
            v145 = sub_46EF4360ED20(env, 72959, v47);
        }
        Nt.d[2] = v145;
        Nt.d[3] = Void.TYPE;
        if (((int)(NativeSupport.raw(72960, v144))) != 0) {
            if (Nt.e == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v144 = v48.intern();
            v50 = NewGlobalRef(v144);
            v144 = sub_46EF4360ED20(env, 72960, v50);
            if (Nt.e == 0) {
                // goto LABEL_65;
            }
        }
        Nt.e[3] = v144;
        if (((int)(NativeSupport.raw(72961, v143))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(&0x1D001000050054);
            v143 = v51.intern();
            v53 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(env, 72961, v53);
        }
        Nt.d[4] = v143;
        if (((int)(NativeSupport.raw(72962, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v54 = NativeSupport.newString(&0x12005D00060040);
            v142 = v54.intern();
            v56 = NewGlobalRef(v142);
            v142 = sub_46EF4360ED20(env, 72962, v56);
        }
        Nt.d[5] = v142;
        Nt.d[6] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(72963, v141))) != 0) {
            if (Nt.e == 0) {
                // goto LABEL_65;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(stack);
            v141 = v57.intern();
            v59 = NewGlobalRef(v141);
            v141 = sub_46EF4360ED20(env, 72963, v59);
            if (Nt.e == 0) {
                // goto LABEL_65;
            }
        }
        Nt.e[6] = v141;
        if (((int)(NativeSupport.raw(72964, v140))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(&0x64006A0029001F);
            v140 = v60.intern();
            v62 = NewGlobalRef(v140);
            v140 = sub_46EF4360ED20(env, 72964, v62);
        }
        Nt.d[7] = v140;
        if (((int)(NativeSupport.raw(72965, v139))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v139 = v63.intern();
            v65 = NewGlobalRef(v139);
            v139 = sub_46EF4360ED20(env, 72965, v65);
        }
        Nt.d[8] = v139;
        if (((int)(NativeSupport.raw(72966, v138))) != 0) {
        } else {
            __rdtsc();
            v66 = NativeSupport.newString(&0x1F0062007B000C);
            v138 = v66.intern();
            v68 = NewGlobalRef(v138);
            v138 = sub_46EF4360ED20(env, 72966, v68);
        }
        Nt.d[9] = v138;
        Nt.d[10] = Integer.TYPE;
        if (((int)(NativeSupport.raw(72967, v137))) != 0) {
            if (Nt.e != 0) {
                // goto LABEL_58;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v69 = NativeSupport.newString(stack);
            v137 = v69.intern();
            v71 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(env, 72967, v71);
            if (Nt.e != 0) {
                // label LABEL_58:
                Nt.e[10] = v137;
                if (((int)(NativeSupport.raw(72968, v136))) != 0) {
                } else {
                    __rdtsc();
                    v72 = NativeSupport.newString(&0x67000D0077004B);
                    v136 = v72.intern();
                    v74 = NewGlobalRef(v136);
                    v136 = sub_46EF4360ED20(env, 72968, v74);
                }
                Nt.d[11] = v136;
                if (((int)(NativeSupport.raw(72969, v135))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v76 = NativeSupport.newString(stack);
                    v135 = v76.intern();
                    v78 = NewGlobalRef(v135);
                    v135 = sub_46EF4360ED20(env, 72969, v78);
                }
                Nt.d[12] = v135;
                if (((int)(NativeSupport.raw(72970, v134))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v80 = NativeSupport.newString(stack);
                    v134 = v80.intern();
                    v82 = NewGlobalRef(v134);
                    v134 = sub_46EF4360ED20(env, 72970, v82);
                }
                Nt.d[13] = v134;
                if (((int)(NativeSupport.raw(72971, v133))) != 0) {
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
                    v84 = NativeSupport.newString(stack);
                    v133 = v84.intern();
                    v86 = NewGlobalRef(v133);
                    v133 = sub_46EF4360ED20(env, 72971, v86);
                }
                Nt.d[14] = v133;
                if (((int)(NativeSupport.raw(72972, v132))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    v132 = v88.intern();
                    v90 = NewGlobalRef(v132);
                    v132 = sub_46EF4360ED20(env, 72972, v90);
                }
                Nt.d[15] = v132;
                if (((int)(NativeSupport.raw(72974, v131))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v92 = NativeSupport.newString(stack);
                    v131 = v92.intern();
                    v94 = NewGlobalRef(v131);
                    v131 = sub_46EF4360ED20(env, 72974, v94);
                }
                Nt.d[16] = v131;
                if (((int)(NativeSupport.raw(72976, v130))) != 0) {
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
                    v96 = NativeSupport.newString(stack);
                    v130 = v96.intern();
                    v98 = NewGlobalRef(v130);
                    v130 = sub_46EF4360ED20(env, 72976, v98);
                }
                Nt.d[17] = v130;
                if (((int)(NativeSupport.raw(72977, v129))) != 0) {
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
                    v100 = NativeSupport.newString(stack);
                    v129 = v100.intern();
                    v102 = NewGlobalRef(v129);
                    v129 = sub_46EF4360ED20(env, 72977, v102);
                }
                Nt.d[18] = v129;
                if (((int)(NativeSupport.raw(72978, v128))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v104 = NativeSupport.newString(stack);
                    v128 = v104.intern();
                    v106 = NewGlobalRef(v128);
                    v128 = sub_46EF4360ED20(env, 72978, v106);
                }
                Nt.d[19] = v128;
                if (((int)(NativeSupport.raw(72979, v127))) != 0) {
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
                    v108 = NativeSupport.newString(stack);
                    v127 = v108.intern();
                    v110 = NewGlobalRef(v127);
                    v127 = sub_46EF4360ED20(env, 72979, v110);
                }
                Nt.d[20] = v127;
                if (((int)(NativeSupport.raw(72981, v126))) != 0) {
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
                    v126 = v112.intern();
                    v114 = NewGlobalRef(v126);
                    v126 = sub_46EF4360ED20(env, 72981, v114);
                }
                Nt.d[21] = v126;
                if (((int)(NativeSupport.raw(72982, v125))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v116 = NativeSupport.newString(stack);
                    v125 = v116.intern();
                    v118 = NewGlobalRef(v125);
                    v125 = sub_46EF4360ED20(env, 72982, v118);
                }
                Nt.d[22] = v125;
                if (((int)(NativeSupport.raw(72984, v124))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v120 = NativeSupport.newString(stack);
                    v124 = v120.intern();
                    v122 = NewGlobalRef(v124);
                    v124 = sub_46EF4360ED20(env, 72984, v122);
                }
                Nt.d[23] = v124;
                return;
            }
        }
        // label LABEL_65:
    }

    // native EA: 0x46ef3d4fa030  ((JJ)Ljava/lang/Class;)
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

        v53 = Nt.a(arg0);
        v54 = v53;
        if (Nt.d == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Nt.d.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Nt.d[0] == 0) || (v15 = Nt.d[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Nt.d[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Nt.class == 0) {
            // goto LABEL_41;
        }
        if (Nt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Nt.e == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Nt.class, Nt.e);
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
        if (Nt.class == 0) {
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
        if (Nt.class == 0) {
            // goto LABEL_41;
        }
        if (Nt.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Nt.class, Nt.d);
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

    // native EA: 0x46ef3d4fa810  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d4fac90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.a == 0) {
            // goto LABEL_4;
        }
        v30 = Nt.a(arg0);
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
                if (Nt.class == 0) {
                    // goto LABEL_4;
                }
                if (Nt.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Nt.b(v30);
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

    // native EA: 0x46ef3d4fb070  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.a == 0) {
            // goto LABEL_4;
        }
        v150 = Nt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nt.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Nt.d == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Nt.d.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.d[0] != 0) {
            v16 = Nt.d[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Nt.e == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Nt.e == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Nt.e.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Nt.e[0] != 0) {
                        v150 = Nt.e[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Nt.e[0] != 0) {
                            v150 = Nt.e[0].substring(v151);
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
                            if (Nt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Nt.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Nt.b(v150);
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
                            if (Nt.e[0] != 0) {
                                v150 = Nt.e[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Nt.e[0] != 0) {
                                    v150 = Nt.e[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Nt.e[0] != 0) {
                                        v150 = Nt.e[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Nt.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Nt.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Nt.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Nt.d == 0) {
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
                                                if (Nt.d == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Nt.d[(int)v151] = v124;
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
                                                        if (Nt.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Nt.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Nt.b(v150);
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
                                            if (Nt.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Nt.e[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(72973, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 72973, v94);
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
                                                if (((int)(NativeSupport.raw(72975, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 72975, v148);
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
                                            if (Nt.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Nt.e[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Nt.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Nt.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Nt.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Nt.b(&0x32D5349782987);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Nt.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Nt.class == 0) {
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
        v108 = Nt.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Nt.d[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Nt.d[0].getKey();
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

    // native EA: 0x46ef3d4fd050  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d4fd7d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.a == 0) {
            // goto LABEL_4;
        }
        v37 = Nt.a(arg0);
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
                if (Nt.class == 0) {
                    // goto LABEL_4;
                }
                if (Nt.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Nt.b(v37);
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

    // native EA: 0x46ef3d4fdc30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.a == 0) {
            // goto LABEL_4;
        }
        v315 = Nt.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Nt.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Nt.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Nt.d.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Nt.d[0] == 0) || (v16 = Nt.d[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Nt.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Nt.d[0] != 0) {
                v315 = Nt.d[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.e.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        if (Nt.b == 0) {
            // goto LABEL_4;
        }
        v315 = Nt.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
                if (Nt.class == 0) {
                    // goto LABEL_4;
                }
                if (Nt.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Nt.b(v315);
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
        if (Nt.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Nt.a == 0) {
                // goto LABEL_4;
            }
            v315 = Nt.a(&AbstractMap.SimpleImmutableEntry.e[0]);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(72980, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 72980, v105);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Nt.b(&0x32D5349782987);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.e[0].getInterfaces();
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
                            if (Nt.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Nt.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Nt.b(v315);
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
                        if (Nt.d == 0) {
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
                        if (Nt.d == 0) {
                            // goto LABEL_289;
                        }
                        Nt.d[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(72983, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 72983, v172);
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
                        if (((int)(NativeSupport.raw(72985, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 72985, v197);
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
                        if (Nt.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Nt.d[0].getName();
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
                        if (Nt.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Nt.d[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.e[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.e[0][0];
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
                                if (((int)(NativeSupport.raw(72986, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 72986, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.e[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.e[0].toString();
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
                        if (Nt.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Nt.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Nt.b(&0x32D5349782987);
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
            if (Nt.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.d == 0) {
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
        if (Class.d == 0) {
            // goto LABEL_289;
        }
        Class.d[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3d501150  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 65)) > 0x27) || (, !(_bittest64(&0x8002008001, (int)(v139 - 65))))) {
            if (Nt.class == 0) {
                // goto LABEL_18;
            }
            if (Nt.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (Nt.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, Nt.class, Nt.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (Nt.d == 0) {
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
            v139 = NativeSupport.raw(a1, Nt.class, Nt.d);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (Nt.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, Nt.class, Nt.a, arg4);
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
                                if (v139 == 88) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 89) {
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
        if (Nt.class == 0) {
            // goto LABEL_18;
        }
        if (Nt.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Nt.class, Nt.c, arg4);
        v20 = env;
        if (Nt.d == 0) {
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
        v139 = NativeSupport.raw(a1, Nt.class, Nt.d);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (Nt.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, Nt.class, Nt.a, arg4);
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
                            case 'h':
                                // [stmt char_literal] 'h'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'P':
                                // [stmt char_literal] 'P'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'A':
                                // [stmt char_literal] 'A'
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
        if (((int)(NativeSupport.raw(72992, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 72992, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(72993, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 72993, v111);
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
        if (((int)(NativeSupport.raw(72994, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 72994, v114);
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

    // native EA: 0x46ef3d502f60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Nt.a(arg0);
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

    // native EA: 0x46ef3d503610  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Nt.class == 0) {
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
        if (Nt.class == 0) {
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
        if (((int)(NativeSupport.raw(72988, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 72988, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(72989, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 72989, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(72991, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 72991, v79);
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
            super.<init>(v86, Nt.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d5047c0  (()V)
    // lift confidence: medium
    private static void _5cd618fbfb4f8f0335ff84cf5bc1cb5c() {
            long v13;
            long v23;
            long v28;
            long v29;
            long v33;
            long v37;
            long v42;
            long v43;
            long v49;
            long v51;
            long v58;
            long v63;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v89;
            long v97;
            long v106;
            long v108;
            long v114;
            long v119;
            long v120;
            long v123;

        v120 = Object.lookup();
        if (v120 != 0) {
            v120 = v120.lookupClass();
            v120 = odd.Gi(v120);
            Nt.b = v120;
            v13 = Nt.b ^ 0x5F9D36F5CB82;
            v120 = (int)(((Nt.b ^ 0x5F9D36F5CB82) >> 32) >>> 32);
            v120 = 24;
            v120 = new Object[(int)v120];
            if (v120 != 0) {
                Nt.d = v120;
                v120 = 24;
                v120 = new String[(int)v120];
                if (v120 != 0) {
                    Nt.e = v120;
                    Nt.a();
                    if (((int)(NativeSupport.raw(72987, v119))) == 0) {
                        v49 = Object.lookup();
                        return;
                        v51 = new Class[3];
                        v51[0] = MethodHandles.Lookup.class;
                        v51[1] = String.class;
                        v51[2] = MethodType.class;
                        v58 = MethodType.methodType();
                        v123 = v49.findStatic();
                        return;
                        v63 = new Class[2];
                        v63[0] = Long.TYPE;
                        v63[1] = Long.TYPE;
                        v71 = MethodType.methodType();
                        v73 = new Object[3];
                        v73[0] = v49;
                        v73[1] = "X";
                        v73[2] = v71;
                        v119 = InternalUtil.invokeMethodHandle();
                        v119 = InternalUtil.spreadOf();
                        v79 = NewGlobalRef(v119);
                        v119 = sub_46EF4360ED20(env, 72987, v79);
                    }
                    v23 = new Object[2];
                    v28 = Long.valueOf();
                    v23[0] = v28;
                    v29 = Long.valueOf();
                    v23[1] = v29;
                    v33 = InternalUtil.invokeSpread();
                    v120 = 1;
                    v120 = new String[(int)v120];
                    if (v120 != 0) {
                        if (((int)(NativeSupport.raw(72990, v119))) == 0) {
                            v81 = Object.lookup();
                            return;
                            v83 = new Class[3];
                            v83[0] = MethodHandles.Lookup.class;
                            v83[1] = String.class;
                            v83[2] = MethodType.class;
                            v89 = MethodType.methodType();
                            return;
                            v81.findStatic();
                            v97 = new Class[3];
                            v97[0] = Object.class;
                            v97[1] = Long.TYPE;
                            v97[2] = Long.TYPE;
                            v106 = MethodType.methodType();
                            v108 = new Object[3];
                            v108[0] = v81;
                            v108[1] = "X";
                            v108[2] = v106;
                            v119 = InternalUtil.invokeMethodHandle();
                            v119 = InternalUtil.spreadOf();
                            v114 = NewGlobalRef(v119);
                            v119 = sub_46EF4360ED20(env, 72990, v114);
                        }
                        v37 = new Object[3];
                        v37[0] = v120;
                        v42 = Long.valueOf();
                        v37[1] = v42;
                        v43 = Long.valueOf();
                        v37[2] = v43;
                        InternalUtil.invokeSpread();
                    }
                }
            }
        }
    }

}
